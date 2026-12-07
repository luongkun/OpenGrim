package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/h1  (readable: AutoXBow)
// module: Auto X-Bow
public class h1 extends xC {

    private bE w; // La/bE;
    private bE D; // La/bE;
    private bu z; // La/bu;
    private rR r; // La/rR;
    private rR j; // La/rR;
    private rR J; // La/rR;
    private AV g; // La/AV;
    private C0Y q; // La/C0Y;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public h1() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39592640  (()V)
    // lift confidence: medium
    public void W() {
            long v14;
            long v19;
            long v20;
            long v26;
            long v28;
            long v35;
            long v43;
            long v46;
            long v55;
            long v57;
            long v63;
            long v67;

        if (self != 0) {
            super.W();
            if (((int)(NativeSupport.raw(49046, v67))) == 0) {
                v26 = Object.lookup();
                return;
                v28 = new Class[3];
                v28[0] = MethodHandles.Lookup.class;
                v28[1] = String.class;
                v28[2] = MethodType.class;
                v35 = MethodType.methodType();
                return;
                v26.findStatic();
                v43 = new Class[3];
                v46 = env;
                NativeSupport.raw(a1, v43, 0, Object.class);
                v43[1] = Long.TYPE;
                v43[2] = Long.TYPE;
                v55 = MethodType.methodType();
                v57 = new Object[3];
                v57[0] = v26;
                v57[1] = "\u00d0";
                v57[2] = v55;
                v67 = InternalUtil.invokeMethodHandle();
                v67 = InternalUtil.spreadOf();
                v63 = NewGlobalRef(v67);
                v67 = sub_46EF4360ED20(a1, 49046, v63);
            }
            v14 = new Object[3];
            v14[0] = self.q;
            v19 = Long.valueOf();
            v14[1] = v19;
            v20 = Long.valueOf();
            v14[2] = v20;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef39593180  ((La/Yr;)V)
    // lift confidence: medium
    public void j(Yr arg0) {
            long v11;
            long v16;
            long v17;
            long v23;
            long v25;
            long v32;
            long v40;
            long v43;
            long v52;
            long v54;
            long v60;
            long v64;

        if (((int)(NativeSupport.raw(49050, v64))) == 0) {
            v23 = Object.lookup();
            return;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            return;
            v23.findStatic();
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, Object.class);
            v40[1] = Long.TYPE;
            v40[2] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v23;
            v54[1] = "\u00d0";
            v54[2] = v52;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 49050, v60);
        }
        v11 = new Object[3];
        v11[0] = self.q;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef39593b90  ((La/Ya;)V)
    // lift confidence: medium
    public void c(Ya arg0) {
            long v11;
            long v16;
            long v17;
            long v23;
            long v25;
            long v32;
            long v40;
            long v43;
            long v52;
            long v54;
            long v60;
            long v64;

        if (((int)(NativeSupport.raw(49051, v64))) == 0) {
            v23 = Object.lookup();
            return;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            return;
            v23.findStatic();
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, Object.class);
            v40[1] = Long.TYPE;
            v40[2] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v23;
            v54[1] = "\u00d0";
            v54[2] = v52;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 49051, v60);
        }
        v11 = new Object[3];
        v11[0] = self.q;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef395945a0  ((La/Yh;)V)
    // lift confidence: low
    public void f(Yh arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement
        return;
    }

    // native EA: 0x46ef395aad20  ((La/Y4;)V)
    // lift confidence: low
    public void R(Y4 arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v23;
            long v29;
            long v30;
            long v34;
            long v38;
            long v43;
            long v44;
            long v48;
            long v51;
            long v52;
            long v58;
            long v59;
            long v63;
            long v66;
            long v72;
            long v73;
            long v77;
            long v79;
            long v81;
            long v82;
            long v85;
            long v89;
            long v91;
            long v95;
            long v99;
            long v101;
            long v104;
            long v106;
            long v112;
            long v114;
            long v120;
            long v121;
            long v125;
            long v128;
            long v130;
            long v137;
            long v142;
            long v148;
            long v151;
            long v153;
            long v159;
            long v161;
            long v162;
            long v163;
            long v165;
            long v168;
            long v169;
            long v175;
            long v176;
            long v180;
            long v183;
            long v184;
            byte v185;
            long v189;
            long v190;
            long v197;
            long v199;
            long v205;
            long v207;
            long v208;
            long v213;
            long v217;
            long v219;
            long v225;
            long v227;
            long v229;
            long v236;
            long v241;
            long v244;
            long v252;
            long v254;
            long v260;
            long v262;
            long v265;
            long v269;
            long v271;
            long v276;
            long v277;
            long v282;
            long v284;
            long v287;
            long v288;
            long v290;
            long v292;
            long v297;
            long v298;
            long v302;
            long v304;
            long v306;
            long v313;
            long v318;
            long v327;
            long v329;
            long v335;
            long v338;
            long v340;
            long v341;
            long v343;
            long v345;
            long v347;
            long v352;
            long v353;
            long v357;
            long v358;
            long v361;
            long v363;
            long v370;
            long v375;
            long v384;
            long v386;
            long v392;
            long v394;
            long v401;
            long v407;
            long v413;
            long v416;
            long v418;
            long v424;
            long v426;
            long v432;
            long v436;
            long v438;
            long v440;
            long v447;
            long v452;
            long v458;
            long v461;
            long v463;
            long v469;
            long v474;
            long v479;
            long v483;
            long v484;
            long v487;
            long v488;
            long v494;

        v7 = h1.a ^ 0x3AEC121900FB;
        if (((int)(NativeSupport.raw(49067, v487))) == 0) {
            v128 = Object.lookup();
            return;
            v130 = new Class[3];
            v130[0] = MethodHandles.Lookup.class;
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v137 = MethodType.methodType();
            v494 = v128.findStatic();
            return;
            v142 = new Class[2];
            v148 = GetStaticObjectField(Long.class);
            v142[0] = v148;
            v142[1] = Long.TYPE;
            v151 = MethodType.methodType();
            v153 = new Object[3];
            v153[0] = v128;
            v153[1] = "\u00d8";
            v153[2] = v151;
            v487 = InternalUtil.invokeMethodHandle();
            v487 = InternalUtil.spreadOf();
            v159 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 49067, v159);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 != 0) {
            if (((int)(NativeSupport.raw(49068, v487))) != 0) {
                // label LABEL_17:
                v22 = env;
                if (Object.class == 0) {
                    v163 = NativeSupport.raw(a1);
                    v165 = env;
                    if ((NativeSupport.raw(a1, v163, Pl.class)) == 0) {
                        if ((v163 instanceof Pl) == 0) {
                            // goto LABEL_315;
                        }
                        // goto LABEL_257;
                    }
                    // label LABEL_151:
                    if (((int)(NativeSupport.raw(49073, v487))) != 0) {
                        // goto LABEL_152;
                    }
                    // label LABEL_171:
                    v184 = NativeSupport.exceptionOccurred();
                    // label LABEL_254:
                    v290 = env;
                    if (Pl.class == 0) {
                        // label LABEL_314:
                        NativeSupport.raw(a1);
                        // goto LABEL_315;
                    }
                    v185 = NativeSupport.raw(a1, v184, Pl.class);
                    // label LABEL_256:
                    if (v185 != 0) {
                        // label LABEL_257:
                        // goto LABEL_258;
                    }
                    // label LABEL_315:
                    Throw(v184);
                    return;
                    v168 = env;
                    if (Class.class == 0) {
                        // goto LABEL_253;
                    }
                    v262 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v168 = env;
                    // label LABEL_253:
                    v184 = NativeSupport.raw(a1);
                    // goto LABEL_254;
                    NativeSupport.raw(a1, v262, 2, v265);
                    if (methodType == 0) {
                        // goto LABEL_171;
                    }
                    v269 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_171;
                    }
                    // goto LABEL_171;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_171;
                    }
                    v271 = env;
                    if (self.findStatic == 0) {
                        v184 = NativeSupport.raw(a1);
                        // goto LABEL_254;
                    }
                    v479 = NativeSupport.raw(a1, aBxes);
                    v183.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_171;
                    }
                    v276 = env;
                    v277 = NativeSupport.raw(a1, 3, Class.class, 0, v479, v269, MethodHandles.Lookup.class);
                    v276 = env;
                    NativeSupport.raw(a1, v277, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_252;
                    }
                    v282 = env;
                    if (Long.TYPE == 0) {
                        v288 = NativeSupport.raw(a1);
                        // goto LABEL_396;
                    }
                    v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v277[1] = v284;
                    v277[2] = Long.TYPE;
                    // label LABEL_252:
                    // label LABEL_396:
                    if ((v288 instanceof Pl) == 0) {
                        Throw(v288);
                        return;
                    }
                    // label LABEL_258:
                    if (((int)(NativeSupport.raw(49075, v487))) == 0) {
                        v304 = Object.lookup();
                        return;
                        v306 = new Class[3];
                        v306[0] = MethodHandles.Lookup.class;
                        v306[1] = String.class;
                        v306[2] = MethodType.class;
                        v313 = MethodType.methodType();
                        return;
                        v304.findStatic();
                        return;
                        v318 = new Class[3];
                        v318[0] = Object.class;
                        v318[1] = Long.TYPE;
                        v318[2] = Long.TYPE;
                        v327 = MethodType.methodType();
                        v329 = new Object[3];
                        v329[0] = v304;
                        v329[1] = "\u00d8";
                        v329[2] = v327;
                        v487 = InternalUtil.invokeMethodHandle();
                        v487 = InternalUtil.spreadOf();
                        v335 = NewGlobalRef(v487);
                        v487 = sub_46EF4360ED20(a1, 49075, v335);
                    }
                    v292 = new Object[3];
                    v292[0] = v288;
                    v297 = Long.valueOf();
                    v292[1] = v297;
                    v298 = Long.valueOf();
                    v292[2] = v298;
                    v302 = InternalUtil.invokeSpread();
                    if (v302 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_300;
                    return;
                    v276 = env;
                    v426 = NativeSupport.raw(a1, 3, Object.class, 0, v277);
                    v426[0] = v183;
                    v426[1] = "\u00d8";
                    v426[2] = v287;
                    v487 = InternalUtil.invokeMethodHandle();
                    v487 = InternalUtil.spreadOf();
                    v432 = NewGlobalRef(v487);
                    v487 = sub_46EF4360ED20(a1, 49073, v432);
                    // label LABEL_152:
                    v168 = env;
                    v169 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v169[0] = v302;
                    v175 = Long.valueOf();
                    v169[1] = v175;
                    v176 = Long.valueOf();
                    v169[2] = v176;
                    v180 = InternalUtil.invokeSpread();
                    if (v180 != 0) {
                        Throw();
                    } else {
                        v338 = env;
                        if (NullPointerException.class == 0) {
                            v184 = NativeSupport.raw(a1);
                            // goto LABEL_254;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_171;
                    // goto LABEL_253;
                    // goto LABEL_252;
                    v288 = NativeSupport.raw(a1);
                    // goto LABEL_396;
                    v163 = NativeSupport.exceptionOccurred();
                    // label LABEL_178:
                    // goto LABEL_315;
                    // label LABEL_177:
                    NativeSupport.raw(a1);
                    // goto LABEL_178;
                }
                v23 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                v23[0] = v180;
                v29 = Long.valueOf();
                v23[1] = v29;
                v30 = Long.valueOf();
                v23[2] = v30;
                v34 = InternalUtil.invokeSpread();
                v488 = (int)(v34.booleanValue());
                if (((int)v488) == 0) {
                    return;
                }
                // goto LABEL_32;
                // goto LABEL_148;
            }
            // label LABEL_148:
            v162 = NativeSupport.exceptionOccurred();
            // goto LABEL_149;
            v189 = env;
            if (Class.class == 0) {
                // goto LABEL_205;
            }
            v190 = NativeSupport.raw(a1, 3, Class.class, 0);
            v189 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_205;
            }
            NativeSupport.raw(a1, v190, 0, MethodHandles.Lookup.class);
            v189 = env;
            if (String.class == 0) {
                // goto LABEL_205;
            }
            NativeSupport.raw(a1, v190, 1, String.class);
            v189 = env;
            if (MethodType.class == 0) {
                // goto LABEL_205;
            }
            NativeSupport.raw(a1, v190, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_148;
            }
            v197 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            // goto LABEL_148;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_148;
            }
            v199 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v161.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_148;
                }
                v205 = env;
                v494 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v189 = env;
                // label LABEL_205:
                v162 = NativeSupport.raw(a1);
                // goto LABEL_149;
                NativeSupport.raw(a1, v207, 0, v208);
                if (Long.class == 0) {
                    // goto LABEL_148;
                }
                v205 = env;
                v213 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v207[1] = v213;
                v207[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_148;
                }
                v217 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                v189 = env;
                v219 = NativeSupport.raw(a1, 3, Object.class, 0, v207, v197);
                v219[0] = v161;
                v219[1] = "\u00d0";
                v219[2] = v217;
                v487 = InternalUtil.invokeMethodHandle();
                v487 = InternalUtil.spreadOf();
                v225 = NewGlobalRef(v487);
                v487 = sub_46EF4360ED20(a1, 49068, v225);
                // goto LABEL_17;
                // goto LABEL_148;
                // goto LABEL_205;
                v162 = NativeSupport.raw(a1);
            } else {
                v162 = NativeSupport.raw(a1);
            }
            // label LABEL_149:
            v165 = env;
            if ((NativeSupport.raw(a1, v162, Pl.class)) == 0) {
                v185 = v162 instanceof Pl;
                // goto LABEL_256;
            }
            // goto LABEL_151;
            // goto LABEL_177;
        }
        // label LABEL_32:
        if (((int)(NativeSupport.raw(49078, v487))) == 0) {
            v227 = Object.lookup();
            return;
            v229 = new Class[3];
            v229[0] = MethodHandles.Lookup.class;
            v229[1] = String.class;
            v229[2] = MethodType.class;
            v236 = MethodType.methodType();
            return;
            v227.findStatic();
            return;
            v241 = new Class[3];
            v244 = env;
            NativeSupport.raw(a1, v241, 0, Object.class);
            v241[1] = Long.TYPE;
            v241[2] = Long.TYPE;
            v252 = MethodType.methodType();
            v254 = new Object[3];
            v254[0] = v227;
            v254[1] = "\u00d0";
            v254[2] = v252;
            v487 = InternalUtil.invokeMethodHandle();
            v487 = InternalUtil.spreadOf();
            v260 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 49078, v260);
        }
        v38 = new Object[3];
        v38[0] = self.q;
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        v48 = InternalUtil.invokeSpread();
        if (v48 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(49079, v487))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_310;
            }
            if (lookup == 0) {
                // goto LABEL_310;
            }
            v340 = Object.lookup();
            // goto LABEL_310;
            v81 = env;
            if (Class.class == 0) {
                // goto LABEL_433;
            }
            v394 = NativeSupport.raw(a1, 3, Class.class, 0);
            v81 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_433;
            }
            NativeSupport.raw(a1, v394, 0, MethodHandles.Lookup.class);
            v81 = env;
            if (String.class == 0) {
                // goto LABEL_433;
            }
            NativeSupport.raw(a1, v394, 1, String.class);
            v81 = env;
            if (MethodType.class == 0) {
                // goto LABEL_433;
            }
            NativeSupport.raw(a1, v394, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_310;
            }
            v401 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            if (h1.class == 0) {
                // goto LABEL_310;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_310;
            }
            v91 = env;
            if (self.findStatic == 0) {
                // goto LABEL_434;
            }
            v483 = NativeSupport.raw(a1, aBxes);
            v494 = v340.findStatic();
            // goto LABEL_310;
            v81 = env;
            if (Class.class == 0) {
                // goto LABEL_433;
            }
            v407 = NativeSupport.raw(a1, 2, Class.class, 0, v483, v401, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_310;
            }
            v99 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_437;
            }
            v413 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v407[0] = v413;
            v407[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_310;
            }
            v416 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            v81 = env;
            if (Object.class == 0) {
                // goto LABEL_433;
            }
            v418 = NativeSupport.raw(a1, 3, Object.class, 0, v407);
            v418[0] = v340;
            v418[1] = "\u00d8";
            v418[2] = v416;
            if (InternalUtil.class == 0) {
                // goto LABEL_310;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_310;
            }
            v487 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_310;
            }
            v487 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            v424 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 49079, v424);
        }
        v51 = env;
        v52 = NativeSupport.raw(a1, 2, Object.class, 0, v38);
        if (Long.class == 0) {
            // goto LABEL_316;
        }
        if (Long.class == 0) {
            // goto LABEL_316;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_316;
        }
        v58 = Long.valueOf();
        v52[0] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        v59 = Long.valueOf();
        v52[1] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_316;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_316;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_316;
        }
        v63 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (self == 0) {
            v436 = env;
            if (NullPointerException.class == 0) {
                v343 = NativeSupport.raw(a1);
                // label LABEL_318:
                v345 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v343, Pl.class)) != 0) {
                        // label LABEL_320:
                        if (((int)(NativeSupport.raw(49089, v487))) == 0) {
                            v361 = Object.lookup();
                            return;
                            v363 = new Class[3];
                            v363[0] = MethodHandles.Lookup.class;
                            v363[1] = String.class;
                            v363[2] = MethodType.class;
                            v370 = MethodType.methodType();
                            return;
                            v361.findStatic();
                            return;
                            v375 = new Class[3];
                            v375[0] = Object.class;
                            v375[1] = Long.TYPE;
                            v375[2] = Long.TYPE;
                            v384 = MethodType.methodType();
                            v386 = new Object[3];
                            v386[0] = v361;
                            v386[1] = "\u00d8";
                            v386[2] = v384;
                            v487 = InternalUtil.invokeMethodHandle();
                            v487 = InternalUtil.spreadOf();
                            v392 = NewGlobalRef(v487);
                            v487 = sub_46EF4360ED20(a1, 49089, v392);
                        }
                        v347 = new Object[3];
                        v347[0] = v343;
                        v352 = Long.valueOf();
                        v347[1] = v352;
                        v353 = Long.valueOf();
                        v347[2] = v353;
                        v357 = InternalUtil.invokeSpread();
                        if (v357 != 0) {
                            v358 = env;
                            // label LABEL_362:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_300:
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v358 = env;
                // goto LABEL_362;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
        }
        if (h1.class == 0) {
            // goto LABEL_316;
        }
        if (self.g == 0) {
            // goto LABEL_316;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (((int)(NativeSupport.raw(49083, v487))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_310;
            }
            if (lookup == 0) {
                // goto LABEL_310;
            }
            v438 = Object.lookup();
            // goto LABEL_310;
            v81 = env;
            if (Class.class == 0) {
                // goto LABEL_433;
            }
            v440 = NativeSupport.raw(a1, 3, Class.class, 0);
            v81 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_433;
            }
            NativeSupport.raw(a1, v440, 0, MethodHandles.Lookup.class);
            v81 = env;
            if (String.class == 0) {
                // goto LABEL_433;
            }
            NativeSupport.raw(a1, v440, 1, String.class);
            v81 = env;
            if (MethodType.class == 0) {
                // goto LABEL_433;
            }
            NativeSupport.raw(a1, v440, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_310;
            }
            v447 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            // goto LABEL_310;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_310;
            }
            v91 = env;
            if (self.findStatic == 0) {
                // goto LABEL_434;
            }
            v484 = NativeSupport.raw(a1, aBxes);
            v494 = v438.findStatic();
            // goto LABEL_310;
            v81 = env;
            if (Class.class == 0) {
                // goto LABEL_433;
            }
            v452 = NativeSupport.raw(a1, 3, Class.class, 0, v484, v447, MethodHandles.Lookup.class);
            v81 = env;
            if (Object.class == 0) {
                // goto LABEL_433;
            }
            NativeSupport.raw(a1, v452, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_310;
            }
            v99 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_437;
            }
            v458 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v452[1] = v458;
            v452[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_310;
            }
            v461 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            v81 = env;
            if (Object.class == 0) {
                // goto LABEL_433;
            }
            v463 = NativeSupport.raw(a1, 3, Object.class, 0, v452);
            v463[0] = v438;
            v463[1] = "\u00d0";
            v463[2] = v461;
            if (InternalUtil.class == 0) {
                // goto LABEL_310;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_310;
            }
            v487 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_310;
            }
            v487 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_310;
            }
            v469 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 49083, v469);
        }
        v51 = env;
        v66 = NativeSupport.raw(a1, 3, Object.class, 0);
        v66[0] = self.g;
        v72 = Long.valueOf();
        v66[1] = v72;
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        v73 = Long.valueOf();
        v66[2] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        v77 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (((int)(NativeSupport.raw(49086, v487))) != 0) {
            // goto LABEL_103;
        }
        if (Object.class == 0) {
            // goto LABEL_310;
        }
        if (lookup == 0) {
            // goto LABEL_310;
        }
        v79 = Object.lookup();
        // goto LABEL_310;
        v81 = env;
        if (Class.class == 0) {
            // goto LABEL_433;
        }
        v82 = NativeSupport.raw(a1, 3, Class.class, 0);
        v81 = env;
        // label LABEL_433:
        v341 = NativeSupport.raw(a1);
        // goto LABEL_311;
        NativeSupport.raw(a1, v82, 2, v85);
        if (methodType == 0) {
            // goto LABEL_310;
        }
        v89 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        // goto LABEL_310;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_310;
        }
        v91 = env;
        v474 = NativeSupport.raw(a1, aBxes);
        v494 = v79.findStatic();
        // goto LABEL_310;
        v81 = env;
        if (Class.class == 0) {
            // goto LABEL_433;
        }
        v95 = NativeSupport.raw(a1, 2, Class.class, 0, v474, v89, MethodHandles.Lookup.class);
        v99 = env;
        v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v95[0] = v101;
        v95[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_310;
        }
        v104 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        v81 = env;
        v106 = NativeSupport.raw(a1, 3, Object.class, 0, v95);
        v106[0] = v79;
        v106[1] = "\u00da";
        v106[2] = v104;
        if (InternalUtil.class == 0) {
            // goto LABEL_310;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_310;
        }
        v487 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_310;
        }
        v487 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        v112 = NewGlobalRef(v487);
        v487 = sub_46EF4360ED20(a1, 49086, v112);
        // label LABEL_103:
        v51 = env;
        v114 = NativeSupport.raw(a1, 2, Object.class, 0, v66);
        v120 = Long.valueOf();
        v114[0] = v120;
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        v121 = Long.valueOf();
        v114[1] = v121;
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_310;
        }
        v125 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        if (ER.class == 0) {
            // goto LABEL_310;
        }
        if (self.S == 0) {
            // goto LABEL_310;
        }
        if (v357 != 0) {
            v357.S(&0x702957A471DDCEAC);
            return;
            // goto LABEL_310;
        }
        v99 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_310;
        // goto LABEL_437;
        // goto LABEL_316;
        // goto LABEL_317;
        // goto LABEL_433;
        // label LABEL_437:
        v341 = NativeSupport.raw(a1);
        // label LABEL_311:
        v290 = env;
        if ((NativeSupport.raw(a1, v341, Pl.class)) == 0) {
            // goto LABEL_315;
        }
        // goto LABEL_320;
        // goto LABEL_314;
        // label LABEL_310:
        v341 = NativeSupport.exceptionOccurred();
        // goto LABEL_311;
        // label LABEL_434:
        v341 = NativeSupport.raw(a1);
        // goto LABEL_311;
        // label LABEL_316:
        v343 = NativeSupport.exceptionOccurred();
        // goto LABEL_318;
        // label LABEL_317:
        v343 = NativeSupport.raw(a1);
        // goto LABEL_318;
    }

    // native EA: 0x46ef395b0270  ((La/Y5;)V)
    // lift confidence: low
    public void z(Y5 arg0) {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v21;
            long v27;
            long v28;
            long v32;
            byte v34;
            long v39;
            long v44;
            long v45;
            long v50;
            long v52;
            long v59;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            long v104;
            long v105;
            long v108;
            long v109;
            byte v113;
            long v118;
            long v119;
            long v126;
            long v128;
            long v134;
            long v136;
            long v142;
            long v146;
            long v148;
            long v154;
            long v159;
            long v161;
            long v168;
            long v176;
            long v179;
            long v188;
            long v190;
            long v196;
            long v198;
            long v201;
            long v205;
            long v207;
            long v212;
            long v213;
            long v218;
            long v220;
            long v224;
            long v225;
            long v227;
            long v278;
            long v279;
            long v281;
            long v287;
            long v293;
            long v300;
            long v301;

        if (((int)(NativeSupport.raw(49091, v300))) == 0) {
            v50 = Object.lookup();
            return;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v301 = v50.findStatic();
            return;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "\u00d8";
            v75[2] = v73;
            v300 = InternalUtil.invokeMethodHandle();
            v300 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v300);
            v300 = sub_46EF4360ED20(a1, 49091, v81);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // goto LABEL_31;
        }
        if (((int)(NativeSupport.raw(49094, v300))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_74;
            }
            if (lookup == 0) {
                // goto LABEL_74;
            }
            v83 = Object.lookup();
            // goto LABEL_74;
            v118 = env;
            v119 = NativeSupport.raw(a1, 3, Class.class, 0);
            v118 = env;
            NativeSupport.raw(a1, v119, 0, MethodHandles.Lookup.class);
            v118 = env;
            NativeSupport.raw(a1, v119, 1, String.class);
            v118 = env;
            NativeSupport.raw(a1, v119, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_74;
            }
            v126 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            // goto LABEL_74;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_74;
            }
            v128 = env;
            if (self.findStatic == 0) {
                v84 = NativeSupport.raw(a1);
                // goto LABEL_75;
            }
            NativeSupport.raw(a1, aBxes);
            v83.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (Boolean.class == 0) {
                // goto LABEL_74;
            }
            v134 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_236:
                v84 = NativeSupport.raw(a1);
                // label LABEL_75:
                v87 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_226;
                }
                if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                    v109 = env;
                    // label LABEL_98:
                    v113 = NativeSupport.raw(a1, v84, Pl.class);
                    // label LABEL_184:
                    if (v113 != 0) {
                        // goto LABEL_185;
                    }
                    // label LABEL_226:
                    Throw(v84);
                    return;
                }
                // label LABEL_77:
                if (((int)(NativeSupport.raw(49098, v300))) != 0) {
                    // goto LABEL_78;
                }
                if (Object.class == 0) {
                    // goto LABEL_96;
                }
                if (lookup == 0) {
                    // goto LABEL_96;
                }
                v108 = Object.lookup();
                // goto LABEL_96;
                v90 = env;
                if (Class.class == 0) {
                    // goto LABEL_181;
                }
                v198 = NativeSupport.raw(a1, 3, Class.class, 0);
                v90 = env;
                // label LABEL_181:
                v105 = NativeSupport.raw(a1);
                // goto LABEL_182;
                NativeSupport.raw(a1, v198, 2, v201);
                if (methodType == 0) {
                    // goto LABEL_96;
                }
                v205 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                // goto LABEL_96;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_96;
                }
                v207 = env;
                if (self.findStatic == 0) {
                    v105 = NativeSupport.raw(a1);
                    // goto LABEL_182;
                }
                v293 = NativeSupport.raw(a1, aBxes);
                v108.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_96;
                }
                if (Pl.class == 0) {
                    v279 = NativeSupport.exceptionOccurred();
                    Throw(v279);
                    return;
                }
                v212 = env;
                v213 = NativeSupport.raw(a1, 3, Class.class, 0, v293, v205);
                v212 = env;
                NativeSupport.raw(a1, v213, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_180;
                }
                v218 = env;
                if (Long.TYPE == 0) {
                    v225 = NativeSupport.raw(a1);
                    // goto LABEL_248;
                }
                v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v213[1] = v220;
                v213[2] = Long.TYPE;
                // label LABEL_180:
                // label LABEL_248:
                v109 = env;
                // goto LABEL_98;
                v212 = env;
                v281 = NativeSupport.raw(a1, 3, Object.class, 0, v213);
                v281[0] = v108;
                v281[1] = "\u00d8";
                v281[2] = v224;
                v300 = InternalUtil.invokeMethodHandle();
                v300 = InternalUtil.spreadOf();
                v287 = NewGlobalRef(v300);
                v300 = sub_46EF4360ED20(a1, 49098, v287);
                // label LABEL_78:
                v90 = env;
                v91 = NativeSupport.raw(a1, 3, Object.class, 0);
                v91[0] = v225;
                v97 = Long.valueOf();
                v91[1] = v97;
                v98 = Long.valueOf();
                v91[2] = v98;
                v102 = InternalUtil.invokeSpread();
                v104 = env;
                if (NativeSupport.hasException()) {
                    v105 = NativeSupport.raw(a1);
                    // label LABEL_182:
                    v227 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_226;
                    }
                    v113 = NativeSupport.raw(a1, v105, Pl.class);
                    // goto LABEL_184;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v102 != 0) {
                        Throw(v102);
                    } else {
                        v278 = env;
                        if (NullPointerException.class == 0) {
                            v105 = NativeSupport.raw(a1);
                            // goto LABEL_182;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_96:
                v105 = NativeSupport.exceptionOccurred();
                // goto LABEL_182;
                // goto LABEL_181;
                // goto LABEL_180;
                v225 = NativeSupport.raw(a1);
                // goto LABEL_248;
            }
            v301 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v118 = env;
            v136 = NativeSupport.raw(a1, 3, Class.class, 0);
            v118 = env;
            NativeSupport.raw(a1, v136, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_74;
            }
            v134 = env;
            v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v136[1] = v142;
            v136[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_74;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v118 = env;
            v148 = NativeSupport.raw(a1, 3, Object.class, 0, v136, v126);
            v148[0] = v83;
            v148[1] = "\u00d0";
            v148[2] = v146;
            v300 = InternalUtil.invokeMethodHandle();
            v300 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v300);
            v300 = sub_46EF4360ED20(a1, 49094, v154);
            // goto LABEL_17;
            // label LABEL_74:
            v84 = NativeSupport.exceptionOccurred();
            // goto LABEL_75;
            // goto LABEL_132;
            // goto LABEL_236;
            // label LABEL_132:
            v84 = NativeSupport.raw(a1);
            // goto LABEL_75;
        }
        // label LABEL_17:
        v20 = env;
        v21 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
        v21[0] = self;
        if (Long.class == 0) {
            // goto LABEL_74;
        }
        if (Long.class == 0) {
            // goto LABEL_74;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_74;
        }
        v27 = Long.valueOf();
        v21[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        v28 = Long.valueOf();
        v21[2] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_74;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_74;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_74;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (Boolean.class == 0) {
            // goto LABEL_74;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_74;
        }
        v34 = v32.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (v34 == 0) {
            return;
        }
        // label LABEL_31:
        if (((int)(NativeSupport.raw(49104, v300))) == 0) {
            v159 = Object.lookup();
            return;
            v161 = new Class[3];
            v161[0] = MethodHandles.Lookup.class;
            v161[1] = String.class;
            v161[2] = MethodType.class;
            v168 = MethodType.methodType();
            return;
            v159.findStatic();
            v176 = new Class[3];
            v179 = env;
            NativeSupport.raw(a1, v176, 0, Object.class);
            v176[1] = Long.TYPE;
            v176[2] = Long.TYPE;
            v188 = MethodType.methodType();
            v190 = new Object[3];
            v190[0] = v159;
            v190[1] = "\u00d0";
            v190[2] = v188;
            v300 = InternalUtil.invokeMethodHandle();
            v300 = InternalUtil.spreadOf();
            v196 = NewGlobalRef(v300);
            v300 = sub_46EF4360ED20(a1, 49104, v196);
        }
        v39 = new Object[3];
        v39[0] = self.q;
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef395b3240  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void r(Object[] arg0) {
            byte v10;
            byte v17;
            long v24;
            long v27;
            long v32;
            long v33;
            long v37;
            long v41;
            long v46;
            long v47;
            long v51;
            long v55;
            long v60;
            long v61;
            long v65;
            long v71;
            long v73;
            long v80;
            long v85;
            long v93;
            long v95;
            long v101;
            long v103;
            long v108;
            long v109;
            long v113;
            long v116;
            long v118;
            long v125;
            long v130;
            long v138;
            long v140;
            long v144;
            long v146;
            long v151;
            long v152;
            long v156;
            long v158;
            long v160;
            long v167;
            long v172;
            long v180;
            long v182;
            long v186;
            long v188;
            long v193;
            long v194;
            long v198;
            long v200;
            long v202;
            long v209;
            long v214;
            long v223;
            long v225;
            long v229;
            long v231;
            long v236;
            long v237;
            long v241;
            long v243;
            long v245;
            long v252;
            long v257;
            long v266;
            long v268;
            long v272;
            long v274;
            long v279;
            long v280;
            long v284;
            long v286;
            long v288;
            long v295;
            long v300;
            long v309;
            long v311;
            long v315;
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
            long v358;
            long v360;
            long v365;
            long v366;
            long v370;
            long v372;
            long v374;
            long v381;
            long v386;
            long v396;
            long v398;
            long v402;
            long v404;
            long v409;
            long v410;
            long v414;
            long v417;
            long v418;
            long v419;
            long v421;
            long v428;
            long v430;
            long v437;
            long v445;
            long v454;
            long v456;
            long v462;
            long v465;
            long v467;
            long v474;
            long v482;
            long v491;
            long v493;
            long v499;
            long v502;
            long v504;
            long v511;
            long v519;
            long v528;
            long v530;
            long v536;
            long v538;
            byte v540;
            long v542;
            long v545;
            long v547;
            long v548;
            long v551;
            long v555;
            long v557;
            long v563;
            long v564;
            long v569;
            long v571;
            long v574;
            long v576;
            long v582;
            long v584;
            long v586;
            long v587;
            long v594;
            long v596;
            long v602;
            long v604;
            long v605;
            long v606;
            long v611;
            long v616;
            long v619;
            long v621;
            long v627;
            byte v628;
            long v629;
            long v633;
            long v635;
            long v636;
            long v639;
            long v643;
            long v645;
            long v651;
            long v652;
            long v657;
            long v659;
            long v662;
            long v664;
            long v670;
            long v671;
            long v673;
            long v674;
            long v680;
            long v681;
            long v685;
            long v687;
            long v688;
            long v691;
            long v693;
            long v697;
            long v703;
            long v704;
            long v708;
            long v710;
            long v714;
            long v716;
            long v723;
            long v728;
            long v737;
            long v739;
            long v745;
            long v747;
            long v752;
            long v753;
            long v757;
            long v758;
            long v761;
            long v763;
            long v769;
            long v770;
            long v774;
            long v775;
            long v781;
            long v783;
            long v790;
            long v799;
            long v806;
            long v808;
            long v814;
            long v816;
            long v820;
            long v824;
            long v828;
            long v831;
            long v833;
            long v840;
            long v848;
            long v865;
            long v867;
            long v871;
            long v873;
            long v878;
            long v879;
            long v884;
            long v885;
            long v890;
            long v892;
            long v894;
            long v911;
            long v913;
            long v923;
            long v924;
            long v925;
            long v926;
            long v927;
            long v928;
            long v929;
            long v931;
            long v932;
            long v933;
            long v934;

        v926 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_682;
        }
        v925 = arg0[1].longValue();
        v926 = 0;
        if (arg0 == 0) {
            // goto LABEL_682;
        }
        if ((((int)v926) >= arg0.length) || (((int)v926) < 0)) {
            // goto LABEL_683;
        }
        v925 = arg0[v926];
        v17 = v925 instanceof Integer;
        if (v17 == 0) {
            // goto LABEL_683;
        }
        if (v925 == 0) {
            // label LABEL_682:
            // label LABEL_683:
            return;
        }
        v925 = v925.intValue();
        v931 = h1.a ^ v925;
        v24 = new EG();
        if (v24 == 0) {
            return;
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(49109, v923))) == 0) {
            v428 = Object.lookup();
            return;
            v430 = new Class[3];
            v430[0] = MethodHandles.Lookup.class;
            v430[1] = String.class;
            v430[2] = MethodType.class;
            v437 = MethodType.methodType();
            return;
            v428.findStatic();
            v445 = new Class[3];
            v445[0] = Object.class;
            v445[1] = Long.TYPE;
            v445[2] = Long.TYPE;
            v454 = MethodType.methodType();
            v456 = new Object[3];
            v456[0] = v428;
            v456[1] = "\u00d0";
            v456[2] = v454;
            v923 = InternalUtil.invokeMethodHandle();
            v923 = InternalUtil.spreadOf();
            v462 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49109, v462);
        }
        v27 = new Object[3];
        v27[0] = self.r;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v926 = (int)(v37.booleanValue());
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(49112, v923))) == 0) {
            v465 = Object.lookup();
            return;
            v467 = new Class[3];
            v467[0] = MethodHandles.Lookup.class;
            v467[1] = String.class;
            v467[2] = MethodType.class;
            v474 = MethodType.methodType();
            return;
            v465.findStatic();
            v482 = new Class[3];
            v482[0] = Object.class;
            v482[1] = Long.TYPE;
            v482[2] = Long.TYPE;
            v491 = MethodType.methodType();
            v493 = new Object[3];
            v493[0] = v465;
            v493[1] = "\u00d0";
            v493[2] = v491;
            v923 = InternalUtil.invokeMethodHandle();
            v923 = InternalUtil.spreadOf();
            v499 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49112, v499);
        }
        v41 = new Object[3];
        v41[0] = self.j;
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        v51 = InternalUtil.invokeSpread();
        v927 = (int)(v51.booleanValue());
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(49114, v923))) == 0) {
            v502 = Object.lookup();
            return;
            v504 = new Class[3];
            v504[0] = MethodHandles.Lookup.class;
            v504[1] = String.class;
            v504[2] = MethodType.class;
            v511 = MethodType.methodType();
            return;
            v502.findStatic();
            v519 = new Class[3];
            v519[0] = Object.class;
            v519[1] = Long.TYPE;
            v519[2] = Long.TYPE;
            v528 = MethodType.methodType();
            v530 = new Object[3];
            v530[0] = v502;
            v530[1] = "\u00d0";
            v530[2] = v528;
            v923 = InternalUtil.invokeMethodHandle();
            v923 = InternalUtil.spreadOf();
            v536 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49114, v536);
        }
        v55 = new Object[3];
        v55[0] = self.J;
        v60 = Long.valueOf();
        v55[1] = v60;
        v61 = Long.valueOf();
        v55[2] = v61;
        v65 = InternalUtil.invokeSpread();
        v928 = (int)(v65.booleanValue());
        if (v24 == 0) {
            // goto LABEL_682;
        }
        super.<init>(v926);
        if (((int)(NativeSupport.raw(49118, v923))) == 0) {
            v71 = Object.lookup();
            return;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            return;
            v71.findStatic();
            return;
            v85 = new Class[2];
            v85[0] = Long.TYPE;
            v85[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v71;
            v95[1] = "\u00d8";
            v95[2] = v93;
            v923 = InternalUtil.invokeMethodHandle();
            v923 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49118, v101);
        }
        v103 = new Object[2];
        v108 = Long.valueOf();
        v103[0] = v108;
        v109 = Long.valueOf();
        v103[1] = v109;
        v113 = InternalUtil.invokeSpread();
        if (v113 == 0) {
            // goto LABEL_682;
        }
        v924 = v113.y();
        if (((int)(NativeSupport.raw(49119, v923))) == 0) {
            v116 = Object.lookup();
            return;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v125 = MethodType.methodType();
            return;
            v933 = v116.findStatic();
            return;
            v130 = new Class[2];
            v130[0] = Long.TYPE;
            v130[1] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v116;
            v140[1] = "\u00d8";
            v140[2] = v138;
            v923 = InternalUtil.invokeMethodHandle();
            v923 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49119, v144);
        }
        v146 = new Object[2];
        v151 = Long.valueOf();
        v146[0] = v151;
        v152 = Long.valueOf();
        v146[1] = v152;
        v156 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49121, v923))) == 0) {
            v158 = Object.lookup();
            return;
            v160 = new Class[3];
            v160[0] = MethodHandles.Lookup.class;
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v167 = MethodType.methodType();
            return;
            v933 = v158.findStatic();
            return;
            v172 = new Class[2];
            v172[0] = Long.TYPE;
            v172[1] = Long.TYPE;
            v180 = MethodType.methodType();
            v182 = new Object[3];
            v182[0] = v158;
            v182[1] = "\u00da";
            v182[2] = v180;
            v923 = InternalUtil.invokeMethodHandle();
            v923 = InternalUtil.spreadOf();
            v186 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49121, v186);
        }
        v188 = new Object[2];
        v193 = Long.valueOf();
        v188[0] = v193;
        v194 = Long.valueOf();
        v188[1] = v194;
        v198 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49124, v923))) == 0) {
            v200 = Object.lookup();
            return;
            v202 = new Class[3];
            v202[0] = MethodHandles.Lookup.class;
            v202[1] = String.class;
            v202[2] = MethodType.class;
            v209 = MethodType.methodType();
            return;
            v933 = v200.findStatic();
            return;
            v214 = new Class[3];
            v214[0] = Object.class;
            v214[1] = Long.TYPE;
            v214[2] = Long.TYPE;
            v223 = MethodType.methodType();
            v225 = new Object[3];
            v225[0] = v200;
            v225[1] = "\u00d0";
            v225[2] = v223;
            v923 = InternalUtil.invokeMethodHandle();
            v923 = InternalUtil.spreadOf();
            v229 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49124, v229);
        }
        v231 = new Object[3];
        v231[0] = v198;
        v236 = Long.valueOf();
        v231[1] = v236;
        v237 = Long.valueOf();
        v231[2] = v237;
        v241 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49126, v923))) == 0) {
            v243 = Object.lookup();
            return;
            v245 = new Class[3];
            v245[0] = MethodHandles.Lookup.class;
            v245[1] = String.class;
            v245[2] = MethodType.class;
            v252 = MethodType.methodType();
            return;
            v933 = v243.findStatic();
            return;
            v257 = new Class[3];
            v257[0] = Object.class;
            v257[1] = Long.TYPE;
            v257[2] = Long.TYPE;
            v266 = MethodType.methodType();
            v268 = new Object[3];
            v268[0] = v243;
            v268[1] = "\u00d0";
            v268[2] = v266;
            v923 = InternalUtil.invokeMethodHandle();
            v923 = InternalUtil.spreadOf();
            v272 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49126, v272);
        }
        v274 = new Object[3];
        v274[0] = v241;
        v279 = Long.valueOf();
        v274[1] = v279;
        v280 = Long.valueOf();
        v274[2] = v280;
        v284 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49129, v923))) == 0) {
            v286 = Object.lookup();
            return;
            v288 = new Class[3];
            v288[0] = MethodHandles.Lookup.class;
            v288[1] = String.class;
            v288[2] = MethodType.class;
            v295 = MethodType.methodType();
            return;
            v932 = v286.findStatic();
            return;
            v300 = new Class[3];
            v300[0] = Object.class;
            v300[1] = Long.TYPE;
            v300[2] = Long.TYPE;
            v309 = MethodType.methodType();
            v311 = new Object[3];
            v311[0] = v286;
            v311[1] = "\u00d0";
            v311[2] = v309;
            v923 = InternalUtil.invokeMethodHandle();
            v923 = InternalUtil.spreadOf();
            v315 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49129, v315);
        }
        v317 = new Object[3];
        v317[0] = v924;
        v322 = Long.valueOf();
        v317[1] = v322;
        v323 = Long.valueOf();
        v317[2] = v323;
        v327 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49130, v923))) == 0) {
            v329 = Object.lookup();
            return;
            v331 = new Class[3];
            v331[0] = MethodHandles.Lookup.class;
            v331[1] = String.class;
            v331[2] = MethodType.class;
            v338 = MethodType.methodType();
            return;
            v932 = v329.findStatic();
            return;
            v343 = new Class[3];
            v343[0] = Object.class;
            v343[1] = Long.TYPE;
            v343[2] = Long.TYPE;
            v352 = MethodType.methodType();
            v354 = new Object[3];
            v354[0] = v329;
            v354[1] = "\u00d0";
            v354[2] = v352;
            v923 = InternalUtil.invokeMethodHandle();
            v923 = InternalUtil.spreadOf();
            v358 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49130, v358);
        }
        v360 = new Object[3];
        v360[0] = v327;
        v365 = Long.valueOf();
        v360[1] = v365;
        v366 = Long.valueOf();
        v360[2] = v366;
        v370 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49132, v923))) == 0) {
            v372 = Object.lookup();
            return;
            v374 = new Class[3];
            v374[0] = MethodHandles.Lookup.class;
            v374[1] = String.class;
            v374[2] = MethodType.class;
            v381 = MethodType.methodType();
            return;
            v932 = v372.findStatic();
            return;
            v386 = new Class[5];
            v386[0] = Object.class;
            v386[1] = Object.class;
            v386[2] = Object.class;
            v386[3] = Long.TYPE;
            v386[4] = Long.TYPE;
            v396 = MethodType.methodType();
            v398 = new Object[3];
            v398[0] = v372;
            v398[1] = "\u00d8";
            v398[2] = v396;
            v923 = InternalUtil.invokeMethodHandle();
            v923 = InternalUtil.spreadOf();
            v402 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49132, v402);
        }
        v404 = new Object[5];
        v404[0] = v284;
        v404[1] = v370;
        v404[2] = v24;
        v409 = Long.valueOf();
        v404[3] = v409;
        v410 = Long.valueOf();
        v404[4] = v410;
        v414 = InternalUtil.invokeSpread();
        if (v414 == 0) {
            return;
        }
        if (self == 0) {
            v417 = env;
            if (NullPointerException.class == 0) {
                v419 = NativeSupport.raw(a1);
                v538 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_638;
                }
                if ((NativeSupport.raw(a1, v419, Pl.class)) == 0) {
                    v540 = v419 instanceof Pl;
                    // label LABEL_822:
                    if (v540 == 0) {
                        // goto LABEL_825;
                    }
                    // goto LABEL_823;
                }
                // goto LABEL_491;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_383;
            }
        }
        v419 = NativeSupport.exceptionOccurred();
        v542 = env;
        if (Pl.class == 0) {
            // label LABEL_813:
            NativeSupport.raw(a1);
            // goto LABEL_814;
        }
        if ((NativeSupport.raw(a1, v419, Pl.class)) == 0) {
            v628 = v419 instanceof Pl;
            // goto LABEL_607;
        }
        // label LABEL_491:
        if (((int)(NativeSupport.raw(49135, v923))) != 0) {
            // goto LABEL_593;
        }
        if (Object.class == 0) {
            // goto LABEL_604;
        }
        if (lookup == 0) {
            // goto LABEL_604;
        }
        v545 = Object.lookup();
        // goto LABEL_604;
        v547 = env;
        if (Class.class == 0) {
            // goto LABEL_556;
        }
        v548 = NativeSupport.raw(a1, 3, Class.class, 0);
        v547 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_556;
        }
        NativeSupport.raw(a1, v548, 0, MethodHandles.Lookup.class);
        v547 = env;
        NativeSupport.raw(a1, v548, 2, v551);
        if (methodType == 0) {
            // goto LABEL_604;
        }
        v555 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_604;
        }
        // goto LABEL_604;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_604;
        }
        v557 = env;
        v911 = NativeSupport.raw(a1, aBxes);
        v545.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_604:
            v629 = NativeSupport.exceptionOccurred();
            // goto LABEL_605;
        }
        v563 = env;
        v564 = NativeSupport.raw(a1, 3, Class.class, 0, v911, v555, MethodHandles.Lookup.class);
        v563 = env;
        NativeSupport.raw(a1, v564, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_519;
        }
        v569 = env;
        if (Long.TYPE == 0) {
            v582 = NativeSupport.raw(a1);
            // goto LABEL_560;
        }
        v571 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v564[1] = v571;
        v564[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_519;
        }
        v574 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_519;
        }
        v563 = env;
        v576 = NativeSupport.raw(a1, 3, Object.class, 0, v564);
        v576[0] = v545;
        v576[1] = "\u00d8";
        v576[2] = v574;
        // label LABEL_519:
        v582 = NativeSupport.exceptionOccurred();
        // label LABEL_560:
        if ((v582 instanceof Pl) == 0) {
            Throw(v582);
            return;
        }
        // goto LABEL_562;
        v671 = NewGlobalRef(v923);
        v923 = sub_46EF4360ED20(a1, 49135, v671);
        // label LABEL_593:
        v673 = env;
        if (Object.class != 0) {
            v674 = NativeSupport.raw(a1, 3, Object.class, 0, v404);
            v674[0] = v582;
            v680 = Long.valueOf();
            v674[1] = v680;
            if (NativeSupport.hasException()) {
                // goto LABEL_604;
            }
            v681 = Long.valueOf();
            v674[2] = v681;
            if (NativeSupport.hasException()) {
                // goto LABEL_604;
            }
            v685 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_604;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_604;
            }
            if (v685 != 0) {
                Throw();
            } else {
                v892 = env;
                if (NullPointerException.class == 0) {
                    v775 = NativeSupport.raw(a1);
                    // goto LABEL_820;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v775 = NativeSupport.exceptionOccurred();
        } else {
            v775 = NativeSupport.raw(a1);
        }
        // label LABEL_820:
        v894 = env;
        if (Pl.class == 0) {
            // goto LABEL_824;
        }
        v540 = NativeSupport.raw(a1, v775, Pl.class);
        // goto LABEL_822;
        v582 = NativeSupport.raw(a1);
        // goto LABEL_560;
        v419 = NativeSupport.exceptionOccurred();
        // label LABEL_814:
        // goto LABEL_705;
        v629 = NativeSupport.raw(a1);
        // label LABEL_605:
        v687 = env;
        v628 = NativeSupport.raw(a1, v629, Pl.class);
        // label LABEL_607:
        if (v628 == 0) {
            // goto LABEL_705;
        }
        // label LABEL_823:
        // label LABEL_562:
        if (((int)(NativeSupport.raw(49141, v923))) != 0) {
            // goto LABEL_687;
        }
        if (Object.class == 0) {
            // goto LABEL_809;
        }
        if (lookup == 0) {
            // goto LABEL_809;
        }
        v633 = Object.lookup();
        // goto LABEL_809;
        v635 = env;
        if (Class.class == 0) {
            // goto LABEL_806;
        }
        v636 = NativeSupport.raw(a1, 3, Class.class, 0);
        v635 = env;
        // label LABEL_806:
        v710 = NativeSupport.raw(a1);
        // goto LABEL_816;
        NativeSupport.raw(a1, v636, 2, v639);
        if (methodType == 0) {
            // goto LABEL_809;
        }
        v643 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_809;
        }
        // goto LABEL_809;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_809;
        }
        v645 = env;
        if (self.findStatic == 0) {
            v710 = NativeSupport.raw(a1);
            // goto LABEL_816;
        }
        v913 = NativeSupport.raw(a1, aBxes);
        v633.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_809;
        }
        v651 = env;
        v652 = NativeSupport.raw(a1, 3, Class.class, 0, v913, v643, MethodHandles.Lookup.class);
        v651 = env;
        NativeSupport.raw(a1, v652, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_590;
        }
        v657 = env;
        if (Long.TYPE == 0) {
            v670 = NativeSupport.raw(a1);
            // goto LABEL_640;
        }
        v659 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v652[1] = v659;
        v652[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_590;
        }
        v662 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_590;
        }
        v651 = env;
        v664 = NativeSupport.raw(a1, 3, Object.class, 0, v652);
        v664[0] = v633;
        v664[1] = "\u00d8";
        v664[2] = v662;
        // label LABEL_590:
        v670 = NativeSupport.exceptionOccurred();
        // label LABEL_640:
        if ((v670 instanceof Pl) == 0) {
            v758 = env;
            // goto LABEL_826;
        }
        // goto LABEL_642;
        v761 = NewGlobalRef(v923);
        v923 = sub_46EF4360ED20(a1, 49141, v761);
        // label LABEL_687:
        v635 = env;
        v763 = NativeSupport.raw(a1, 3, Object.class, 0);
        v763[0] = v670;
        v769 = Long.valueOf();
        v763[1] = v769;
        v770 = Long.valueOf();
        v763[2] = v770;
        v774 = InternalUtil.invokeSpread();
        if (v774 != 0) {
            Throw();
        } else {
            v890 = env;
            if (NullPointerException.class == 0) {
                v710 = NativeSupport.raw(a1);
                // label LABEL_816:
                v894 = env;
                if ((NativeSupport.raw(a1, v710, Pl.class)) != 0) {
                    // label LABEL_818:
                    // label LABEL_642:
                    if (((int)(NativeSupport.raw(49145, v923))) == 0) {
                        v714 = Object.lookup();
                        return;
                        v716 = new Class[3];
                        v716[0] = MethodHandles.Lookup.class;
                        v716[1] = String.class;
                        v716[2] = MethodType.class;
                        v723 = MethodType.methodType();
                        return;
                        v714.findStatic();
                        return;
                        v728 = new Class[3];
                        v728[0] = Object.class;
                        v728[1] = Long.TYPE;
                        v728[2] = Long.TYPE;
                        v737 = MethodType.methodType();
                        v739 = new Object[3];
                        v739[0] = v714;
                        v739[1] = "\u00d8";
                        v739[2] = v737;
                        v923 = InternalUtil.invokeMethodHandle();
                        v923 = InternalUtil.spreadOf();
                        v745 = NewGlobalRef(v923);
                        v923 = sub_46EF4360ED20(a1, 49145, v745);
                    }
                    v747 = new Object[3];
                    v747[0] = v710;
                    v752 = Long.valueOf();
                    v747[1] = v752;
                    v753 = Long.valueOf();
                    v747[2] = v753;
                    v757 = InternalUtil.invokeSpread();
                    if (v757 != 0) {
                        v758 = env;
                        // label LABEL_826:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // goto LABEL_682;
                }
                // label LABEL_825:
                v758 = env;
                // goto LABEL_826;
                // label LABEL_824:
                NativeSupport.raw(a1);
                // goto LABEL_825;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_809:
        v710 = NativeSupport.exceptionOccurred();
        // goto LABEL_816;
        // goto LABEL_806;
        v670 = NativeSupport.raw(a1);
        // goto LABEL_640;
        NativeSupport.exceptionOccurred();
        // label LABEL_638:
        // goto LABEL_825;
        NativeSupport.raw(a1);
        // label LABEL_705:
        Throw(v710);
        return;
        v924 = NativeSupport.getField(v757, v418);
        if (NativeSupport.hasException()) {
            // label LABEL_383:
            v419 = NativeSupport.exceptionOccurred();
            v421 = env;
            if ((NativeSupport.raw(a1, v419, Pl.class)) == 0) {
                if ((v419 instanceof Pl) == 0) {
                    // goto LABEL_705;
                }
                // goto LABEL_823;
            }
            // goto LABEL_491;
            // label LABEL_704:
            NativeSupport.raw(a1);
            // goto LABEL_705;
        }
        if (v156 == 0) {
            // label LABEL_718:
            v926 = v925;
            v928 = 3638;
            v929 = v931 ^ 0x3B670E814B67C9D7;
            if (((int)(NativeSupport.raw(49147, v923))) == 0) {
                v781 = Object.lookup();
                return;
                v783 = new Class[3];
                v783[0] = MethodHandles.Lookup.class;
                v783[1] = String.class;
                v783[2] = MethodType.class;
                v790 = MethodType.methodType();
                return;
                v781.findStatic();
                v799 = new Class[2];
                v799[0] = Integer.TYPE;
                v799[1] = Long.TYPE;
                v806 = MethodType.methodType();
                v808 = new Object[3];
                v808[0] = v781;
                v808[1] = "t";
                v808[2] = v806;
                v923 = InternalUtil.invokeMethodHandle();
                v923 = InternalUtil.spreadOf();
                v814 = NewGlobalRef(v923);
                v923 = sub_46EF4360ED20(a1, 49147, v814);
            }
            v816 = new Object[2];
            v820 = Integer.valueOf();
            v816[0] = v820;
            v824 = Long.valueOf();
            v816[1] = v824;
            v828 = InternalUtil.invokeSpread();
            v928 = v828.intValue();
            if (((int)(NativeSupport.raw(49149, v923))) == 0) {
                v831 = Object.lookup();
                return;
                v833 = new Class[3];
                v833[0] = MethodHandles.Lookup.class;
                v833[1] = String.class;
                v833[2] = MethodType.class;
                v840 = MethodType.methodType();
                return;
                v934 = v831.findStatic();
                v848 = new Class[7];
                v848[0] = Object.class;
                v848[1] = Object.class;
                v848[2] = Integer.TYPE;
                v848[3] = Object.class;
                v848[4] = Integer.TYPE;
                v848[5] = Long.TYPE;
                v848[6] = Long.TYPE;
                v865 = MethodType.methodType();
                v867 = new Object[3];
                v867[0] = v831;
                v867[1] = "\u00d0";
                v867[2] = v865;
                v923 = InternalUtil.invokeMethodHandle();
                v923 = InternalUtil.spreadOf();
                v871 = NewGlobalRef(v923);
                v923 = sub_46EF4360ED20(a1, 49149, v871);
            }
            v873 = new Object[7];
            v873[0] = v924;
            v873[1] = v414;
            v878 = Integer.valueOf();
            v873[2] = v878;
            v873[3] = v24;
            v879 = Integer.valueOf();
            v873[4] = v879;
            v884 = Long.valueOf();
            v873[5] = v884;
            v885 = Long.valueOf();
            v873[6] = v885;
            InternalUtil.invokeSpread();
            return;
        }
        v926 = v925;
        if (((int)(NativeSupport.raw(49138, v923))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_634;
            }
            if (lookup == 0) {
                // goto LABEL_634;
            }
            v584 = Object.lookup();
            // goto LABEL_634;
            v586 = env;
            if (Class.class == 0) {
                // goto LABEL_706;
            }
            v587 = NativeSupport.raw(a1, 3, Class.class, 0);
            v586 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_706;
            }
            NativeSupport.raw(a1, v587, 0, MethodHandles.Lookup.class);
            v586 = env;
            if (String.class == 0) {
                // goto LABEL_706;
            }
            NativeSupport.raw(a1, v587, 1, String.class);
            v586 = env;
            if (MethodType.class == 0) {
                // goto LABEL_706;
            }
            NativeSupport.raw(a1, v587, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // label LABEL_634:
                v688 = NativeSupport.exceptionOccurred();
                // goto LABEL_707;
            }
            v594 = MethodType.methodType();
            // goto LABEL_634;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_634;
            }
            v596 = env;
            if (self.findStatic == 0) {
                v688 = NativeSupport.raw(a1);
                // goto LABEL_707;
            }
            NativeSupport.raw(a1, aBxes);
            v584.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_553;
            }
            if (Boolean.class == 0) {
                // goto LABEL_553;
            }
            v602 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_610;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v604 = env;
            // label LABEL_611:
            v627 = NativeSupport.raw(a1);
            // label LABEL_612:
            v421 = env;
            if ((NativeSupport.raw(a1, v627, Pl.class)) == 0) {
                if ((v627 instanceof Pl) == 0) {
                    // goto LABEL_705;
                }
                // goto LABEL_818;
            }
            // goto LABEL_823;
            // goto LABEL_704;
            NativeSupport.raw(a1, v605, 0, v606);
            v605[1] = v606;
            v602 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_610;
            }
            v611 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v605[2] = v611;
            v602 = env;
            v616 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v605[3] = v616;
            v605[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_553;
            }
            v619 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_553;
            }
            v604 = env;
            v621 = NativeSupport.raw(a1, 3, Object.class, 0, v605, v594);
            v621[0] = v584;
            v621[1] = "\u00d0";
            v621[2] = v619;
            if (InternalUtil.class == 0) {
                // goto LABEL_553;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_553;
            }
            v923 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_553;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_553;
            }
            v923 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_553;
            }
            v691 = NewGlobalRef(v923);
            v923 = sub_46EF4360ED20(a1, 49138, v691);
            // goto LABEL_617;
            // goto LABEL_611;
            // label LABEL_610:
            v627 = NativeSupport.raw(a1);
            // goto LABEL_612;
            // label LABEL_553:
            v627 = NativeSupport.exceptionOccurred();
            // goto LABEL_612;
        }
        // label LABEL_617:
        v586 = env;
        if (Object.class == 0) {
            // label LABEL_706:
            v688 = NativeSupport.raw(a1);
            // label LABEL_707:
            v542 = env;
            if ((NativeSupport.raw(a1, v688, Pl.class)) == 0) {
                if ((v688 instanceof Pl) == 0) {
                    // goto LABEL_705;
                }
                // goto LABEL_818;
            }
            // goto LABEL_823;
            // goto LABEL_813;
        }
        v693 = NativeSupport.raw(a1, 5, Object.class, 0);
        v693[0] = v924;
        v693[1] = v414;
        if (Integer.class == 0) {
            // goto LABEL_634;
        }
        if (Integer.class == 0) {
            // goto LABEL_634;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_634;
        }
        v697 = Integer.valueOf();
        v693[2] = v697;
        if (NativeSupport.hasException()) {
            // goto LABEL_634;
        }
        if (Long.class == 0) {
            // goto LABEL_634;
        }
        if (Long.class == 0) {
            // goto LABEL_634;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_634;
        }
        v703 = Long.valueOf();
        v693[3] = v703;
        if (NativeSupport.hasException()) {
            // goto LABEL_634;
        }
        v704 = Long.valueOf();
        v693[4] = v704;
        if (NativeSupport.hasException()) {
            // goto LABEL_634;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_634;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_634;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_634;
        }
        v708 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_634;
        }
        if (Boolean.class == 0) {
            // goto LABEL_634;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_634;
        }
        v924 = (int)(v708.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_634;
        }
        if (((int)v924) != 0) {
            // goto LABEL_718;
        }
    }

    // native EA: 0x46ef395bd9b0  (()Z)
    // lift confidence: medium
    private static boolean lambda$new$0() {
        return true;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef395bd9c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef395bd9d0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xC57;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (h1.c == 0) {
            // goto LABEL_206;
        }
        v158 = h1.c.get(v9);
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
        if (h1.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= h1.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(h1.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(h1.b, v40, 2);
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
        if (h1.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = h1.d.get(v158);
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
            if (((int)(NativeSupport.raw(49154, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 49154, v119);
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
            if (((int)(NativeSupport.raw(49156, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 49156, v125);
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
                        if (((int)(NativeSupport.raw(49161, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x310068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 49161, v155);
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
            if (h1.class == 0) {
                // goto LABEL_185;
            }
            if (h1.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (h1.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, h1.class, h1.d);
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
        if (h1.c == 0) {
            // goto LABEL_206;
        }
        v158 = h1.c.putIfAbsent(v9);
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

    // native EA: 0x46ef395bfcb0  ((IJIIJ)I)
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

    // native EA: 0x46ef395bfd80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = h1.a(v73);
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

    // native EA: 0x46ef395c0980  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (h1.class == 0) {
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
        if (((int)(NativeSupport.raw(49166, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 49166, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(49167, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 49167, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(49169, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 49169, v86);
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

    // native EA: 0x46ef395c1bf0  ((JJ)I)
    // lift confidence: low
    private static int a(long arg0, long arg1) {
            long v5;
            int v6;
            long v15;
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
        if (h1.class == 0) {
            // goto LABEL_137;
        }
        if (h1.h == 0) {
            // goto LABEL_137;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (h1.h == 0) {
            // goto LABEL_134;
        }
        if (v6 >= h1.h.length) {
            // label LABEL_121:
            // goto LABEL_135;
        }
        if (h1.h[0] != 0) {
            // goto LABEL_7;
        }
        if (h1.class == 0) {
            // goto LABEL_137;
        }
        if (h1.f == 0) {
            // goto LABEL_137;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (h1.f == 0) {
            // label LABEL_134:
            // label LABEL_135:
            // goto LABEL_137;
        }
        if (v6 >= h1.f.length) {
            // goto LABEL_121;
        }
        if (String.class == 0) {
            // goto LABEL_137;
        }
        if ((h1.f[0] != 0) && ((h1.f[0] instanceof String) != 0)) {
            if (((v5 >> 42) & 0x3F) == 0x3F) {
                v15 = -32;
            } else {
                v15 = (v5 >> 42) & 0x3F;
                switch (v15) {
                    case 0:
                        break;
                    case 1:
                        v15 = -59;
                        break;
                    case 2:
                        v15 = -14;
                        break;
                    case 3:
                        v15 = -27;
                        break;
                    case 4:
                        v15 = -62;
                        break;
                    case 5:
                        v15 = -58;
                        break;
                    case 6:
                        v15 = -56;
                        break;
                    case 7:
                        v15 = -39;
                        break;
                    case 8:
                        v15 = -1;
                        break;
                    case 9:
                        v15 = -51;
                        break;
                    case 10:
                        v15 = -55;
                        break;
                    case 11:
                        v15 = -11;
                        break;
                    case 12:
                        v15 = -44;
                        break;
                    case 13:
                        v15 = -41;
                        break;
                    case 14:
                        v15 = -4;
                        break;
                    case 15:
                        v15 = -22;
                        break;
                    case 16:
                        v15 = -12;
                        break;
                    case 17:
                        v15 = -17;
                        break;
                    case 18:
                        v15 = -48;
                        break;
                    case 19:
                        v15 = -46;
                        break;
                    case 20:
                        v15 = -60;
                        break;
                    case 21:
                        v15 = -63;
                        break;
                    case 22:
                        v15 = -47;
                        break;
                    case 23:
                        v15 = -61;
                        break;
                    case 24:
                        v15 = -15;
                        break;
                    case 25:
                        v15 = -30;
                        break;
                    case 26:
                        v15 = -3;
                        break;
                    case 27:
                        v15 = -29;
                        break;
                    case 28:
                        v15 = -37;
                        break;
                    case 29:
                        v15 = -33;
                        break;
                    case 30:
                        v15 = -50;
                        break;
                    case 31:
                        v15 = -16;
                        break;
                    case 32:
                        v15 = -57;
                        break;
                    case 33:
                        v15 = -52;
                        break;
                    case 34:
                        v15 = -21;
                        break;
                    case 35:
                        v15 = -10;
                        break;
                    case 36:
                        v15 = -2;
                        break;
                    case 37:
                        v15 = -5;
                        break;
                    case 38:
                        v15 = -20;
                        break;
                    case 39:
                        v15 = -49;
                        break;
                    case 40:
                        v15 = -53;
                        break;
                    case 41:
                        v15 = -35;
                        break;
                    case 42:
                        v15 = -26;
                        break;
                    case 43:
                        v15 = -25;
                        break;
                    case 44:
                        v15 = -13;
                        break;
                    case 45:
                        v15 = -23;
                        break;
                    case 46:
                        v15 = -18;
                        break;
                    case 47:
                        v15 = -24;
                        break;
                    case 48:
                        v15 = -6;
                        break;
                    case 49:
                        v15 = -43;
                        break;
                    case 50:
                        v15 = -54;
                        break;
                    case 51:
                        v15 = -38;
                        break;
                    case 52:
                        v15 = -19;
                        break;
                    case 53:
                        v15 = -34;
                        break;
                    case 54:
                        v15 = -36;
                        break;
                    case 55:
                        v15 = -7;
                        break;
                    case 56:
                        v15 = -40;
                        break;
                    case 57:
                        v15 = -31;
                        break;
                    case 58:
                        v15 = -28;
                        break;
                    case 59:
                        v15 = -45;
                        break;
                    case 60:
                        v15 = -42;
                        break;
                    case 61:
                        v15 = -8;
                        break;
                    case 62:
                        v15 = -9;
                        break;
                    default:
                        abort();
                }
            }
            v16 = new int[6];
            if (v16 != 0) {
                while (1) {
                    if (0 >= 0xFF) {
                    } else {
                        v22 = 0 + 1;
                    }
                    v62 = (v15 + ((v5 >> 35) & 0x7F)) + (((v15 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
                    if (v16 == 0) {
                        // goto LABEL_134;
                    }
                    if ((0 >= v16.length) || (0 < 0)) {
                        // goto LABEL_121;
                    }
                    NativeSupport.setIntArrayRegion(v16, (int)(v19++), 1, v62);
                    if (7 == (-7)) {
                        if (String.class == 0) {
                            break;
                        }
                        v26 = h1.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_135;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (h1.f[0] == 0) {
                            // goto LABEL_134;
                        }
                        v55 = h1.f[0].toCharArray();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (v55 == 0) {
                            // goto LABEL_134;
                        }
                        if (v55.length > 0) {
                            while (1) {
                                if ((++v33) > 0xFF) {
                                    if (v16 == 0) {
                                        // goto LABEL_134;
                                    }
        }
                                if (v16.length == 0) {
                                    if (ArithmeticException.class == 0) {
                                        // goto LABEL_137;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_137;
                                    }
                                }
                                v38 = 0 == (-1) ? 0 : 0 % 0;
                                if (v16 == 0) {
                                    // goto LABEL_134;
                                }
                                if ((v38 >= v16.length) || (v38 < 0)) {
                                    // goto LABEL_121;
                                }
                                v40 = GetPrimitiveArrayCritical(v16, 0);
                                v57 = *(v40 + (4 * v38));
                                ReleasePrimitiveArrayCritical(v16, v40, 2);
                                if (v57 == 0) {
                                    // goto LABEL_124;
                                }
                                if (v55 == 0) {
                                    // goto LABEL_134;
                                }
                                if (0 >= v55.length) {
                                    // goto LABEL_121;
                                }
                                if (0 < 0) {
                                    // goto LABEL_121;
                                }
                                v41 = GetPrimitiveArrayCritical(v55, 0);
                                v63 = *(v41 + (2 * 0));
                                ReleasePrimitiveArrayCritical(v55, v41, 2);
                                v64 = v63 ^ v57;
                                if (0 >= v55.length) {
                                    // goto LABEL_121;
                                }
                                NativeSupport.setCharArrayRegion(v55, (int)(v32++), 1, v64);
                                if (0 >= v55.length) {
                                    // goto LABEL_124;
                                }
                            }
                        }
                        // label LABEL_124:
                        if (h1.class == 0) {
                            break;
                        }
                        if (h1.h == 0) {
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
                        if (h1.h == 0) {
                            // goto LABEL_134;
                        }
                        h1.h[(int)v6] = v50;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        // goto LABEL_7;
                    }
                }
            }
            // label LABEL_137:
            if (0 == 0) {
                return 0;
            }
            // goto LABEL_138;
        }
        // label LABEL_7:
        if (0 == 0) {
            return 0;
        }
        // label LABEL_138:
        PopLocalFrame(0);
    }

    // native EA: 0x46ef395c2aa0  (()V)
    // lift confidence: low
    private static void a() {
            long v42;
            long v44;
            long v46;
            long v48;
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
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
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
            Object[] v452 = new Object[2];
            Object[] v454 = new Object[3];
            Object[] v456 = new Object[4];
            Object[] v458 = new Object[4];
            Object[] v460 = new Object[5];
            Object[] v463 = new Object[5];
            Object[] v466 = new Object[5];
            Object[] v469 = new Object[5];
            Object[] v472 = new Object[5];
            Object[] v475 = new Object[5];
            Object[] v478 = new Object[8];
            Object[] v501 = new Object[4];
            Object[] v502 = new Object[4];
            Object[] v503 = new Object[6];
            Object[] v505 = new Object[7];
            Object[] v507 = new Object[6];
            Object[] v508 = new Object[6];
            Object[] v509 = new Object[6];
            Object[] v510 = new Object[6];
            Object[] v511 = new Object[6];
            Object[] v512 = new Object[6];
            Object[] v513 = new Object[6];
            Object[] v514 = new Object[6];
            Object[] v515 = new Object[6];
            Object[] v516 = new Object[6];
            Object[] v517 = new Object[6];
            Object[] v518 = new Object[6];
            Object[] v519 = new Object[6];
            Object[] v520 = new Object[6];
            Object[] v521 = new Object[6];
            Object[] v522 = new Object[6];
            Object[] v523 = new Object[6];
            Object[] v524 = new Object[6];
            Object[] v525 = new Object[6];
            Object[] v526 = new Object[16];
            Object[] v528 = new Object[12];
            Object[] v529 = new Object[19];

        if (((int)(NativeSupport.raw(49171, v357))) != 0) {
            if (h1.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(&0x75004000140020);
            v357 = v46.intern();
            v48 = NewGlobalRef(v357);
            v357 = sub_46EF4360ED20(env, 49171, v48);
            if (h1.f != 0) {
                // label LABEL_7:
                h1.f[0] = v357;
                if (((int)(NativeSupport.raw(49172, v356))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0xF006E00170078);
                    v356 = v50.intern();
                    v52 = NewGlobalRef(v356);
                    v356 = sub_46EF4360ED20(env, 49172, v52);
                }
                h1.f[1] = v356;
                h1.f[2] = Integer.TYPE;
                if (((int)(NativeSupport.raw(49173, v355))) != 0) {
                    if (h1.h != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v355 = v53.intern();
                    v55 = NewGlobalRef(v355);
                    v355 = sub_46EF4360ED20(env, 49173, v55);
                    if (h1.h != 0) {
                        // label LABEL_20:
                        h1.h[2] = v355;
                        h1.f[3] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(49175, v354))) != 0) {
                            if (h1.h != 0) {
                                // label LABEL_30:
                                h1.h[3] = v354;
                                if (((int)(NativeSupport.raw(49176, v353))) != 0) {
                                } else {
                                    __rdtsc();
                                    v59 = NativeSupport.newString(&0x33000500630040);
                                    v353 = v59.intern();
                                    v61 = NewGlobalRef(v353);
                                    v353 = sub_46EF4360ED20(env, 49176, v61);
                                }
                                h1.f[4] = v353;
                                if (((int)(NativeSupport.raw(49177, v352))) != 0) {
                                } else {
                                    __rdtsc();
                                    v62 = NativeSupport.newString(&0x3F0031006A0028);
                                    v352 = v62.intern();
                                    v64 = NewGlobalRef(v352);
                                    v352 = sub_46EF4360ED20(env, 49177, v64);
                                }
                                h1.f[5] = v352;
                                if (((int)(NativeSupport.raw(49178, v351))) != 0) {
                                } else {
                                    __rdtsc();
                                    v65 = NativeSupport.newString(&0x4700680026002C);
                                    v351 = v65.intern();
                                    v67 = NewGlobalRef(v351);
                                    v351 = sub_46EF4360ED20(env, 49178, v67);
                                }
                                h1.f[6] = v351;
                                if (((int)(NativeSupport.raw(49179, v350))) != 0) {
                                } else {
                                    __rdtsc();
                                    v68 = NativeSupport.newString(&0x20003100510028);
                                    v350 = v68.intern();
                                    v70 = NewGlobalRef(v350);
                                    v350 = sub_46EF4360ED20(env, 49179, v70);
                                }
                                h1.f[7] = v350;
                                if (((int)(NativeSupport.raw(49180, v349))) != 0) {
                                } else {
                                    __rdtsc();
                                    v71 = NativeSupport.newString(&0x17001B00080031);
                                    v349 = v71.intern();
                                    v73 = NewGlobalRef(v349);
                                    v349 = sub_46EF4360ED20(env, 49180, v73);
                                }
                                h1.f[8] = v349;
                                if (((int)(NativeSupport.raw(49182, v348))) != 0) {
                                } else {
                                    __rdtsc();
                                    v74 = NativeSupport.newString(&0x370067007E0041);
                                    v348 = v74.intern();
                                    v76 = NewGlobalRef(v348);
                                    v348 = sub_46EF4360ED20(env, 49182, v76);
                                }
                                h1.f[9] = v348;
                                if (((int)(NativeSupport.raw(49183, v347))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x1C002000760024);
                                    v347 = v77.intern();
                                    v79 = NewGlobalRef(v347);
                                    v347 = sub_46EF4360ED20(env, 49183, v79);
                                }
                                h1.f[10] = v347;
                                if (((int)(NativeSupport.raw(49184, v346))) != 0) {
                                } else {
                                    __rdtsc();
                                    v80 = NativeSupport.newString(&0x73007200680028);
                                    v346 = v80.intern();
                                    v82 = NewGlobalRef(v346);
                                    v346 = sub_46EF4360ED20(env, 49184, v82);
                                }
                                h1.f[11] = v346;
                                if (((int)(NativeSupport.raw(49185, v345))) != 0) {
                                } else {
                                    __rdtsc();
                                    v83 = NativeSupport.newString(&0x11003E00180001);
                                    v345 = v83.intern();
                                    v85 = NewGlobalRef(v345);
                                    v345 = sub_46EF4360ED20(env, 49185, v85);
                                }
                                h1.f[12] = v345;
                                if (((int)(NativeSupport.raw(49187, v344))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v86 = NativeSupport.newString(stack);
                                    v344 = v86.intern();
                                    v88 = NewGlobalRef(v344);
                                    v344 = sub_46EF4360ED20(env, 49187, v88);
                                }
                                h1.f[13] = v344;
                                if (((int)(NativeSupport.raw(49188, v343))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x210036002D0023);
                                    v343 = v89.intern();
                                    v91 = NewGlobalRef(v343);
                                    v343 = sub_46EF4360ED20(env, 49188, v91);
                                }
                                h1.f[14] = v343;
                                h1.f[15] = Void.TYPE;
                                if (((int)(NativeSupport.raw(49189, v342))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v42 = NativeSupport.newString(stack);
                                    v342 = v42.intern();
                                    v44 = NewGlobalRef(v342);
                                    v342 = sub_46EF4360ED20(env, 49189, v44);
                                }
                                if (h1.h != 0) {
                                    h1.h[15] = v342;
                                    if (((int)(NativeSupport.raw(49190, v341))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x31006A00450019);
                                        v341 = v92.intern();
                                        v94 = NewGlobalRef(v341);
                                        v341 = sub_46EF4360ED20(env, 49190, v94);
                                    }
                                    h1.f[16] = v341;
                                    if (((int)(NativeSupport.raw(49191, v340))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x5D005500750040);
                                        v340 = v96.intern();
                                        v98 = NewGlobalRef(v340);
                                        v340 = sub_46EF4360ED20(env, 49191, v98);
                                    }
                                    h1.f[17] = v340;
                                    if (((int)(NativeSupport.raw(49192, v339))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x57004A007B000A);
                                        v339 = v100.intern();
                                        v102 = NewGlobalRef(v339);
                                        v339 = sub_46EF4360ED20(env, 49192, v102);
                                    }
                                    h1.f[18] = v339;
                                    if (((int)(NativeSupport.raw(49193, v338))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x39001B0064005B);
                                        v338 = v104.intern();
                                        v106 = NewGlobalRef(v338);
                                        v338 = sub_46EF4360ED20(env, 49193, v106);
                                    }
                                    h1.f[19] = v338;
                                    if (((int)(NativeSupport.raw(49194, v337))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x190048001E0001);
                                        v337 = v108.intern();
                                        v110 = NewGlobalRef(v337);
                                        v337 = sub_46EF4360ED20(env, 49194, v110);
                                    }
                                    h1.f[20] = v337;
                                    if (((int)(NativeSupport.raw(49195, v336))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0xA003400280064);
                                        v336 = v112.intern();
                                        v114 = NewGlobalRef(v336);
                                        v336 = sub_46EF4360ED20(env, 49195, v114);
                                    }
                                    h1.f[21] = v336;
                                    if (((int)(NativeSupport.raw(49196, v335))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x620035000C0018);
                                        v335 = v116.intern();
                                        v118 = NewGlobalRef(v335);
                                        v335 = sub_46EF4360ED20(env, 49196, v118);
                                    }
                                    h1.f[22] = v335;
                                    if (((int)(NativeSupport.raw(49197, v334))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x69007C00740006);
                                        v334 = v120.intern();
                                        v122 = NewGlobalRef(v334);
                                        v334 = sub_46EF4360ED20(env, 49197, v122);
                                    }
                                    h1.f[23] = v334;
                                    if (((int)(NativeSupport.raw(49198, v333))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x760059006A0059);
                                        v333 = v124.intern();
                                        v126 = NewGlobalRef(v333);
                                        v333 = sub_46EF4360ED20(env, 49198, v126);
                                    }
                                    h1.f[24] = v333;
                                    if (((int)(NativeSupport.raw(49199, v332))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x660037005A000E);
                                        v332 = v128.intern();
                                        v130 = NewGlobalRef(v332);
                                        v332 = sub_46EF4360ED20(env, 49199, v130);
                                    }
                                    h1.f[25] = v332;
                                    if (((int)(NativeSupport.raw(49200, v331))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&0x550014007F0031);
                                        v331 = v132.intern();
                                        v134 = NewGlobalRef(v331);
                                        v331 = sub_46EF4360ED20(env, 49200, v134);
                                    }
                                    h1.f[26] = v331;
                                    if (((int)(NativeSupport.raw(49202, v330))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v136 = NativeSupport.newString(&0x6A001C0072003A);
                                        v330 = v136.intern();
                                        v138 = NewGlobalRef(v330);
                                        v330 = sub_46EF4360ED20(env, 49202, v138);
                                    }
                                    h1.f[27] = v330;
                                    if (((int)(NativeSupport.raw(49203, v329))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v140 = NativeSupport.newString(&4325419);
                                        v329 = v140.intern();
                                        v142 = NewGlobalRef(v329);
                                        v329 = sub_46EF4360ED20(env, 49203, v142);
                                    }
                                    h1.f[28] = v329;
                                    if (((int)(NativeSupport.raw(49204, v328))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v144 = NativeSupport.newString(&0x23006500100057);
                                        v328 = v144.intern();
                                        v146 = NewGlobalRef(v328);
                                        v328 = sub_46EF4360ED20(env, 49204, v146);
                                    }
                                    h1.f[29] = v328;
                                    if (((int)(NativeSupport.raw(49205, v327))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v148 = NativeSupport.newString(&0x36005A00040011);
                                        v327 = v148.intern();
                                        v150 = NewGlobalRef(v327);
                                        v327 = sub_46EF4360ED20(env, 49205, v150);
                                    }
                                    h1.f[30] = v327;
                                    if (((int)(NativeSupport.raw(49207, v326))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v326 = v152.intern();
                                        v154 = NewGlobalRef(v326);
                                        v326 = sub_46EF4360ED20(env, 49207, v154);
                                    }
                                    h1.f[31] = v326;
                                    if (((int)(NativeSupport.raw(49208, v325))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v325 = v156.intern();
                                        v158 = NewGlobalRef(v325);
                                        v325 = sub_46EF4360ED20(env, 49208, v158);
                                    }
                                    h1.f[32] = v325;
                                    if (((int)(NativeSupport.raw(49209, v324))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v324 = v160.intern();
                                        v162 = NewGlobalRef(v324);
                                        v324 = sub_46EF4360ED20(env, 49209, v162);
                                    }
                                    h1.f[33] = v324;
                                    if (((int)(NativeSupport.raw(49210, v323))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v323 = v164.intern();
                                        v166 = NewGlobalRef(v323);
                                        v323 = sub_46EF4360ED20(env, 49210, v166);
                                    }
                                    h1.f[34] = v323;
                                    if (((int)(NativeSupport.raw(49212, v322))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v168 = NativeSupport.newString(stack);
                                        v322 = v168.intern();
                                        v170 = NewGlobalRef(v322);
                                        v322 = sub_46EF4360ED20(env, 49212, v170);
                                    }
                                    h1.f[35] = v322;
                                    if (((int)(NativeSupport.raw(49213, v321))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v321 = v172.intern();
                                        v174 = NewGlobalRef(v321);
                                        v321 = sub_46EF4360ED20(env, 49213, v174);
                                    }
                                    h1.f[36] = v321;
                                    if (((int)(NativeSupport.raw(49215, v320))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v320 = v176.intern();
                                        v178 = NewGlobalRef(v320);
                                        v320 = sub_46EF4360ED20(env, 49215, v178);
                                    }
                                    h1.f[37] = v320;
                                    if (((int)(NativeSupport.raw(49217, v319))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v180 = NativeSupport.newString(stack);
                                        v319 = v180.intern();
                                        v182 = NewGlobalRef(v319);
                                        v319 = sub_46EF4360ED20(env, 49217, v182);
                                    }
                                    h1.f[38] = v319;
                                    if (((int)(NativeSupport.raw(49218, v318))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v184 = NativeSupport.newString(stack);
                                        v318 = v184.intern();
                                        v186 = NewGlobalRef(v318);
                                        v318 = sub_46EF4360ED20(env, 49218, v186);
                                    }
                                    h1.f[39] = v318;
                                    if (((int)(NativeSupport.raw(49220, v317))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v188 = NativeSupport.newString(stack);
                                        v317 = v188.intern();
                                        v190 = NewGlobalRef(v317);
                                        v317 = sub_46EF4360ED20(env, 49220, v190);
                                    }
                                    h1.f[40] = v317;
                                    if (((int)(NativeSupport.raw(49221, v316))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v192 = NativeSupport.newString(stack);
                                        v316 = v192.intern();
                                        v194 = NewGlobalRef(v316);
                                        v316 = sub_46EF4360ED20(env, 49221, v194);
                                    }
                                    h1.f[41] = v316;
                                    if (((int)(NativeSupport.raw(49222, v315))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v196 = NativeSupport.newString(stack);
                                        v315 = v196.intern();
                                        v198 = NewGlobalRef(v315);
                                        v315 = sub_46EF4360ED20(env, 49222, v198);
                                    }
                                    h1.f[42] = v315;
                                    if (((int)(NativeSupport.raw(49223, v314))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v200 = NativeSupport.newString(stack);
                                        v314 = v200.intern();
                                        v202 = NewGlobalRef(v314);
                                        v314 = sub_46EF4360ED20(env, 49223, v202);
                                    }
                                    h1.f[43] = v314;
                                    if (((int)(NativeSupport.raw(49224, v313))) != 0) {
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
                                        v204 = NativeSupport.newString(stack);
                                        v313 = v204.intern();
                                        v206 = NewGlobalRef(v313);
                                        v313 = sub_46EF4360ED20(env, 49224, v206);
                                    }
                                    h1.f[44] = v313;
                                    if (((int)(NativeSupport.raw(49229, v312))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v208 = NativeSupport.newString(stack);
                                        v312 = v208.intern();
                                        v210 = NewGlobalRef(v312);
                                        v312 = sub_46EF4360ED20(env, 49229, v210);
                                    }
                                    h1.f[45] = v312;
                                    if (((int)(NativeSupport.raw(49232, v311))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v212 = NativeSupport.newString(stack);
                                        v311 = v212.intern();
                                        v214 = NewGlobalRef(v311);
                                        v311 = sub_46EF4360ED20(env, 49232, v214);
                                    }
                                    h1.f[46] = v311;
                                    if (((int)(NativeSupport.raw(49233, v310))) != 0) {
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
                                        v216 = NativeSupport.newString(&0x45007A00540008);
                                        v310 = v216.intern();
                                        v218 = NewGlobalRef(v310);
                                        v310 = sub_46EF4360ED20(env, 49233, v218);
                                    }
                                    h1.f[47] = v310;
                                    if (((int)(NativeSupport.raw(49234, v309))) != 0) {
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
                                        v220 = NativeSupport.newString(&0x26002F0064003B);
                                        v309 = v220.intern();
                                        v222 = NewGlobalRef(v309);
                                        v309 = sub_46EF4360ED20(env, 49234, v222);
                                    }
                                    h1.f[48] = v309;
                                    if (((int)(NativeSupport.raw(49235, v308))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v224 = NativeSupport.newString(stack);
                                        v308 = v224.intern();
                                        v226 = NewGlobalRef(v308);
                                        v308 = sub_46EF4360ED20(env, 49235, v226);
                                    }
                                    h1.f[49] = v308;
                                    if (((int)(NativeSupport.raw(49236, v307))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v228 = NativeSupport.newString(stack);
                                        v307 = v228.intern();
                                        v230 = NewGlobalRef(v307);
                                        v307 = sub_46EF4360ED20(env, 49236, v230);
                                    }
                                    h1.f[50] = v307;
                                    if (((int)(NativeSupport.raw(49237, v306))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v232 = NativeSupport.newString(stack);
                                        v306 = v232.intern();
                                        v234 = NewGlobalRef(v306);
                                        v306 = sub_46EF4360ED20(env, 49237, v234);
                                    }
                                    h1.f[51] = v306;
                                    if (((int)(NativeSupport.raw(49238, v305))) != 0) {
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
                                        v236 = NativeSupport.newString(stack);
                                        v305 = v236.intern();
                                        v238 = NewGlobalRef(v305);
                                        v305 = sub_46EF4360ED20(env, 49238, v238);
                                    }
                                    h1.f[52] = v305;
                                    if (((int)(NativeSupport.raw(49241, v304))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v240 = NativeSupport.newString(stack);
                                        v304 = v240.intern();
                                        v242 = NewGlobalRef(v304);
                                        v304 = sub_46EF4360ED20(env, 49241, v242);
                                    }
                                    h1.f[53] = v304;
                                    if (((int)(NativeSupport.raw(49244, v303))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v244 = NativeSupport.newString(stack);
                                        v303 = v244.intern();
                                        v246 = NewGlobalRef(v303);
                                        v303 = sub_46EF4360ED20(env, 49244, v246);
                                    }
                                    h1.f[54] = v303;
                                    if (((int)(NativeSupport.raw(49245, v302))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v248 = NativeSupport.newString(stack);
                                        v302 = v248.intern();
                                        v250 = NewGlobalRef(v302);
                                        v302 = sub_46EF4360ED20(env, 49245, v250);
                                    }
                                    h1.f[55] = v302;
                                    if (((int)(NativeSupport.raw(49247, v301))) != 0) {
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
                                        v252 = NativeSupport.newString(stack);
                                        v301 = v252.intern();
                                        v254 = NewGlobalRef(v301);
                                        v301 = sub_46EF4360ED20(env, 49247, v254);
                                    }
                                    h1.f[56] = v301;
                                    if (((int)(NativeSupport.raw(49248, v300))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v256 = NativeSupport.newString(stack);
                                        v300 = v256.intern();
                                        v258 = NewGlobalRef(v300);
                                        v300 = sub_46EF4360ED20(env, 49248, v258);
                                    }
                                    h1.f[57] = v300;
                                    if (((int)(NativeSupport.raw(49251, v299))) != 0) {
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
                                        v260 = NativeSupport.newString(stack);
                                        v299 = v260.intern();
                                        v262 = NewGlobalRef(v299);
                                        v299 = sub_46EF4360ED20(env, 49251, v262);
                                    }
                                    h1.f[58] = v299;
                                    if (((int)(NativeSupport.raw(49253, v298))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v264 = NativeSupport.newString(stack);
                                        v298 = v264.intern();
                                        v266 = NewGlobalRef(v298);
                                        v298 = sub_46EF4360ED20(env, 49253, v266);
                                    }
                                    h1.f[59] = v298;
                                    if (((int)(NativeSupport.raw(49254, v297))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v268 = NativeSupport.newString(stack);
                                        v297 = v268.intern();
                                        v270 = NewGlobalRef(v297);
                                        v297 = sub_46EF4360ED20(env, 49254, v270);
                                    }
                                    h1.f[60] = v297;
                                    if (((int)(NativeSupport.raw(49256, v296))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v272 = NativeSupport.newString(stack);
                                        v296 = v272.intern();
                                        v274 = NewGlobalRef(v296);
                                        v296 = sub_46EF4360ED20(env, 49256, v274);
                                    }
                                    h1.f[61] = v296;
                                    if (((int)(NativeSupport.raw(49258, v295))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v276 = NativeSupport.newString(stack);
                                        v295 = v276.intern();
                                        v278 = NewGlobalRef(v295);
                                        v295 = sub_46EF4360ED20(env, 49258, v278);
                                    }
                                    h1.f[62] = v295;
                                    if (((int)(NativeSupport.raw(49259, v294))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v280 = NativeSupport.newString(stack);
                                        v294 = v280.intern();
                                        v282 = NewGlobalRef(v294);
                                        v294 = sub_46EF4360ED20(env, 49259, v282);
                                    }
                                    h1.f[63] = v294;
                                    if (((int)(NativeSupport.raw(49260, v293))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v284 = NativeSupport.newString(stack);
                                        v293 = v284.intern();
                                        v286 = NewGlobalRef(v293);
                                        v293 = sub_46EF4360ED20(env, 49260, v286);
                                    }
                                    h1.f[64] = v293;
                                    if (((int)(NativeSupport.raw(49262, v292))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v288 = NativeSupport.newString(stack);
                                        v292 = v288.intern();
                                        v290 = NewGlobalRef(v292);
                                        v292 = sub_46EF4360ED20(env, 49262, v290);
                                    }
                                    h1.f[65] = v292;
                                    return;
                                }
                                // label LABEL_147:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v56 = NativeSupport.newString(stack);
                            v354 = v56.intern();
                            v58 = NewGlobalRef(v354);
                            v354 = sub_46EF4360ED20(env, 49175, v58);
                            if (h1.h != 0) {
                                // goto LABEL_30;
                            }
                        }
                        // goto LABEL_147;
                    }
                }
                // goto LABEL_147;
            }
        }
        // goto LABEL_147;
    }

    // native EA: 0x46ef395c93d0  ((JJ)Ljava/lang/Class;)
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

        v53 = h1.a(arg0);
        v54 = v53;
        if (h1.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= h1.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((h1.f[0] == 0) || (v15 = h1.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((h1.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (h1.class == 0) {
            // goto LABEL_41;
        }
        if (h1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (h1.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, h1.class, h1.h);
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
        if (h1.class == 0) {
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
        if (h1.class == 0) {
            // goto LABEL_41;
        }
        if (h1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, h1.class, h1.f);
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

    // native EA: 0x46ef395c9bb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef395ca030  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (h1.class == 0) {
            // goto LABEL_4;
        }
        if (h1.a == 0) {
            // goto LABEL_4;
        }
        v30 = h1.a(arg0);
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
                if (h1.class == 0) {
                    // goto LABEL_4;
                }
                if (h1.b == 0) {
                    // goto LABEL_4;
                }
                v30 = h1.b(v30);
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

    // native EA: 0x46ef395ca410  ((JJ)Ljava/lang/reflect/Field;)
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

        if (h1.class == 0) {
            // goto LABEL_4;
        }
        if (h1.a == 0) {
            // goto LABEL_4;
        }
        v150 = h1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h1.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (h1.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= h1.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (h1.f[0] != 0) {
            v16 = h1.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (h1.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (h1.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < h1.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (h1.h[0] != 0) {
                        v150 = h1.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (h1.h[0] != 0) {
                            v150 = h1.h[0].substring(v151);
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
                            if (h1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (h1.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = h1.b(v150);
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
                            if (h1.h[0] != 0) {
                                v150 = h1.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (h1.h[0] != 0) {
                                    v150 = h1.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (h1.h[0] != 0) {
                                        v150 = h1.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = h1.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (h1.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = h1.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (h1.f == 0) {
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
                                                if (h1.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                h1.f[(int)v151] = v124;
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
                                                        if (h1.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (h1.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = h1.b(v150);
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
                                            if (h1.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = h1.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(49201, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 49201, v94);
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
                                                if (((int)(NativeSupport.raw(49206, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 49206, v148);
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
                                            if (h1.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = h1.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = h1.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (h1.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (h1.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = h1.b(&0x81C610712BB33);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = h1.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (h1.class == 0) {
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
        v108 = h1.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (h1.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = h1.f[0].getKey();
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

    // native EA: 0x46ef395cc3f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef395ccb70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (h1.class == 0) {
            // goto LABEL_4;
        }
        if (h1.a == 0) {
            // goto LABEL_4;
        }
        v37 = h1.a(arg0);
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
                if (h1.class == 0) {
                    // goto LABEL_4;
                }
                if (h1.b == 0) {
                    // goto LABEL_4;
                }
                v37 = h1.b(v37);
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

    // native EA: 0x46ef395ccfd0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (h1.class == 0) {
            // goto LABEL_4;
        }
        if (h1.a == 0) {
            // goto LABEL_4;
        }
        v315 = h1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h1.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (h1.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= h1.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((h1.f[0] == 0) || (v16 = h1.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = h1.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (h1.f[0] != 0) {
                v315 = h1.f[0].getKey();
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
        if (h1.class == 0) {
            // goto LABEL_4;
        }
        if (h1.b == 0) {
            // goto LABEL_4;
        }
        v315 = h1.b(v315);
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
                if (h1.class == 0) {
                    // goto LABEL_4;
                }
                if (h1.b == 0) {
                    // goto LABEL_4;
                }
                v315 = h1.b(v315);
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
        if (h1.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (h1.a == 0) {
                // goto LABEL_4;
            }
            v315 = h1.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (((int)(NativeSupport.raw(49211, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 49211, v105);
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
                v315 = h1.b(&0x81C610712BB33);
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
                            if (h1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (h1.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = h1.b(v315);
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
                        if (h1.f == 0) {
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
                        if (h1.f == 0) {
                            // goto LABEL_289;
                        }
                        h1.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(49214, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 49214, v172);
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
                        if (((int)(NativeSupport.raw(49216, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 49216, v197);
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
                        if (h1.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = h1.f[0].getName();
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
                        if (h1.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = h1.f[0].getName();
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
                                if (((int)(NativeSupport.raw(49219, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 49219, v223);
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
                        if (h1.class == 0) {
                            // goto LABEL_4;
                        }
                        if (h1.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = h1.b(&0x81C610712BB33);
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
            if (h1.class == 0) {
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

    // native EA: 0x46ef395d04f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
            if ((((int)v138) != 85) && (((int)v138) != 103)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 218) || (((int)v138) == 193)) {
            // label LABEL_11:
            if (h1.class == 0) {
                // goto LABEL_22;
            }
            if (h1.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (h1.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, h1.class, h1.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (h1.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, h1.class, h1.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (h1.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, h1.class, h1.a, arg4);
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
                        case 103:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 218:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 193:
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
        if (h1.class == 0) {
            // goto LABEL_22;
        }
        if (h1.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, h1.class, h1.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (h1.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, h1.class, h1.f);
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
        if (h1.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, h1.class, h1.a, arg4);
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
                                if (v138 == 216) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 208) {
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
        if (((int)(NativeSupport.raw(49227, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 49227, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(49230, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 49230, v110);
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
        if (((int)(NativeSupport.raw(49231, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 49231, v113);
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

    // native EA: 0x46ef395d2310  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = h1.a(arg0);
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

    // native EA: 0x46ef395d2990  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (h1.class == 0) {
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
        if (h1.class == 0) {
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
        if (((int)(NativeSupport.raw(49225, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 49225, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(49226, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 49226, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(49228, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 49228, v79);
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
            super.<init>(v86, h1.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef395d3b40  (()V)
    // lift confidence: low
    private static void _1abb28f6d0715a0768579053479e72d0() {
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
            Object[] v281 = new Object[73];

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
        if (odd.bz == 0) {
            // goto LABEL_4;
        }
        v218 = odd.bz(v218);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h1.class == 0) {
            // goto LABEL_4;
        }
        if (h1.a == 0) {
            // goto LABEL_4;
        }
        h1.a = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 66;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v218 = new Object[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (h1.f == 0) {
            // goto LABEL_4;
        }
        h1.f = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v218 = 66;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v218 = new String[(int)v218];
        if (v218 == 0) {
            // goto LABEL_4;
        }
        if (h1.h == 0) {
            // goto LABEL_4;
        }
        h1.h = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h1.a == 0) {
            // goto LABEL_4;
        }
        h1.a();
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
        if (h1.class == 0) {
            // goto LABEL_4;
        }
        if (h1.d == 0) {
            // goto LABEL_4;
        }
        h1.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (h1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = h1.a ^ 0x2D986BA1E9B0;
        if (((int)(NativeSupport.raw(49239, v244))) != 0) {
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
            v31 = sub_46EF4360ED20(env, 49239, v51);
        }
        v218 = Cipher.getInstance(v31);
        v219 = (int)(((int)(v218 >>> 32)) >>> 32);
        v219 = 2;
        if (((int)(NativeSupport.raw(49240, v243))) != 0) {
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
            v36 = sub_46EF4360ED20(env, 49240, v54);
        }
        v220.m256i_i64[0] = v36;
        v220.m256i_i64[0] = SecretKeyFactory.getInstance(v220);
        v220.m256i_i32[2] = 8;
        v40 = new byte[8];
        v220.m256i_i64[1] = v40;
        if (v40 != 0) {
            v220.m256i_i64[2] = v40;
            v220.m256i_i32[6] = 0;
            v42 = HIBYTE(h1.a);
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
            v218 = 34;
            v71 = new long[34];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v218 = 0;
            if (((int)(NativeSupport.raw(49243, v242))) != 0) {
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
                v73 = sub_46EF4360ED20(env, 49243, v76);
            }
            v218 = sub_46EF4360F510(env, v73);
            v219 = 0;
            v220.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v218 = v73.substring(v219);
            if (((int)(NativeSupport.raw(49294, v241))) != 0) {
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
                v85 = sub_46EF4360ED20(env, 49294, v88);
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
                                                                if (((int)(NativeSupport.raw(49297, v240))) != 0) {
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
                                                                    v167 = sub_46EF4360ED20(env, 49297, v174);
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
                                                                    h1.b = v71;
                                                                    v211 = new ConcurrentHashMap();
                                                                    if (v211 != 0) {
                                                                        if (v211 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        h1.c = v211;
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
                                                            if (((int)(NativeSupport.raw(49299, v239))) != 0) {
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
                                                                v177 = sub_46EF4360ED20(env, 49299, v180);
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
