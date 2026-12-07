package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/xm  (readable: ResourcePackBypass)
// module: Resource Pack Bypass
public class xm extends xC {

    private bZ o; // La/bZ;
    private ri I; // La/ri;
    private ri l; // La/ri;
    private bF F; // La/bF;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static long j; // J
    private static Object[] k; // [Ljava/lang/Object;
    private static String[] n; // [Ljava/lang/String;

    public xm() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4296b3b0  (()V)
    // lift confidence: medium
    public void W() {
            long v9;
            long v14;
            long v15;
            long v19;
            long v25;
            long v27;
            long v34;
            long v37;
            long v43;
            long v46;
            long v48;
            long v54;
            long v58;
            long v59;

        if (((int)(NativeSupport.raw(3970, v59))) == 0) {
            v25 = Object.lookup();
            return;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v58 = v25.findStatic();
            return;
            v37 = new Class[2];
            v43 = GetStaticObjectField(Long.class);
            v37[0] = v43;
            v37[1] = Long.TYPE;
            v46 = MethodType.methodType();
            v48 = new Object[3];
            v48[0] = v25;
            v48[1] = "\u00e7";
            v48[2] = v46;
            v59 = InternalUtil.invokeMethodHandle();
            v59 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v59);
            v59 = sub_46EF4360ED20(env, 3970, v54);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 != 0) {
            v19.x(self);
            super.W();
            return;
        }
    }

    public void m(Yo arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef4296be60  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void F(Object[] arg0) {
            byte v10;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v42;
            long v47;
            long v48;
            long v52;
            long v54;
            long v55;
            long v61;
            long v62;
            long v66;
            byte v68;
            long v72;
            long v78;
            long v79;
            long v83;
            long v89;
            long v91;
            long v94;
            long v100;
            long v103;
            long v109;
            long v112;
            long v114;
            long v120;
            long v122;
            long v124;
            long v127;
            long v132;
            long v138;
            long v144;
            long v147;
            long v149;
            long v153;
            long v156;
            long v159;
            long v164;
            long v167;
            long v170;
            long v178;
            long v180;
            long v184;
            long v186;
            long v187;
            long v190;
            long v192;
            long v196;
            long v197;
            long v203;
            long v204;
            long v208;
            long v210;
            long v211;
            long v213;
            long v215;
            long v217;
            long v220;
            long v225;
            long v231;
            long v240;
            long v242;
            long v248;
            long v250;
            long v251;
            long v257;
            long v259;
            long v265;
            long v267;
            long v268;
            long v273;
            long v276;
            long v278;
            long v284;
            long v285;
            byte v288;
            long v290;
            long v293;
            long v297;
            long v299;
            long v305;
            long v306;
            long v311;
            long v313;
            long v316;
            long v318;
            long v324;
            long v339;
            long v377;
            long v379;
            long v381;
            long v387;
            long v393;
            long v403;
            long v405;
            long v411;
            long v413;
            long v418;
            long v419;
            long v423;
            long v425;
            long v431;
            long v440;
            long v450;
            long v452;
            long v456;
            long v459;
            long v464;
            long v465;
            long v470;
            long v472;
            long v483;
            long v493;
            long v494;
            long v495;
            long v496;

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
            // goto LABEL_79;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(3971, v493))) == 0) {
            v89 = Object.lookup();
            return;
            v91 = new Class[3];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
            v91[1] = String.class;
            v91[2] = MethodType.class;
            v100 = MethodType.methodType();
            v494 = v89.findStatic();
            return;
            v103 = new Class[2];
            v109 = GetStaticObjectField(Long.class);
            v103[0] = v109;
            v103[1] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v89;
            v114[1] = "\u00e7";
            v114[2] = v112;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 3971, v120);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(3972, v493))) == 0) {
            v122 = Object.lookup();
            return;
            v124 = new Class[3];
            v127 = env;
            NativeSupport.raw(a1, v124, 0, MethodHandles.Lookup.class);
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v132 = MethodType.methodType();
            v495 = v122.findStatic();
            return;
            v138 = new Class[2];
            v144 = GetStaticObjectField(Long.class);
            v138[0] = v144;
            v138[1] = Long.TYPE;
            v147 = MethodType.methodType();
            v149 = new Object[3];
            v149[0] = v122;
            v149[1] = "\u00e7";
            v149[2] = v147;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v153 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 3972, v153);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(3973, v493))) == 0) {
            v494 = Object.lookup();
            return;
            v156 = new Class[3];
            v159 = env;
            NativeSupport.raw(a1, v156, 0, MethodHandles.Lookup.class);
            v156[1] = String.class;
            v156[2] = MethodType.class;
            v164 = MethodType.methodType();
            return;
            v496 = v494.findStatic();
            return;
            v167 = new Class[3];
            v170 = env;
            NativeSupport.raw(a1, v167, 0, Object.class);
            v167[1] = Long.TYPE;
            v167[2] = Long.TYPE;
            v178 = MethodType.methodType();
            v180 = new Object[3];
            v180[0] = v494;
            v180[1] = "G";
            v180[2] = v178;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v184 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 3973, v184);
        }
        v42 = new Object[3];
        v42[0] = v39;
        v47 = Long.valueOf();
        v42[1] = v47;
        v48 = Long.valueOf();
        v42[2] = v48;
        v52 = InternalUtil.invokeSpread();
        if (v27 != 0) {
            if (((int)(NativeSupport.raw(3974, v493))) != 0) {
                // goto LABEL_48;
            }
            // label LABEL_164:
            v187 = NativeSupport.exceptionOccurred();
            // goto LABEL_165;
            v250 = env;
            if (Class.class == 0) {
                // goto LABEL_248;
            }
            v251 = NativeSupport.raw(a1, 3, Class.class, 0);
            v250 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v251, 0, MethodHandles.Lookup.class);
            v250 = env;
            if (String.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v251, 1, String.class);
            v250 = env;
            if (MethodType.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v251, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_164;
            }
            v257 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            // goto LABEL_164;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_164;
            }
            v259 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v495 = v186.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_164;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_164;
                }
                v265 = env;
                v496 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v250 = env;
                // label LABEL_248:
                v187 = NativeSupport.raw(a1);
                // goto LABEL_165;
                NativeSupport.raw(a1, v267, 0, v268);
                if (Long.class == 0) {
                    // goto LABEL_164;
                }
                v265 = env;
                v273 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v267[1] = v273;
                v267[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_164;
                }
                v276 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_164;
                }
                v250 = env;
                v278 = NativeSupport.raw(a1, 3, Object.class, 0, v267, v257);
                v278[0] = v186;
                v278[1] = "G";
                v278[2] = v276;
                v493 = InternalUtil.invokeMethodHandle();
                v493 = InternalUtil.spreadOf();
                v284 = NewGlobalRef(v493);
                v493 = sub_46EF4360ED20(a1, 3974, v284);
                // label LABEL_48:
                v54 = env;
                if (Object.class != 0) {
                    v55 = NativeSupport.raw(a1, 3, Object.class, 0, v42);
                    v55[0] = v52;
                    v61 = Long.valueOf();
                    v55[1] = v61;
                    v62 = Long.valueOf();
                    v55[2] = v62;
                    v66 = InternalUtil.invokeSpread();
                    v68 = v66.booleanValue();
                    if (v68 == 0) {
                        return;
                    }
                    // goto LABEL_62;
                    // goto LABEL_164;
                    v192 = NativeSupport.exceptionOccurred();
                } else {
                    v192 = NativeSupport.raw(a1);
                }
                v190 = env;
                if ((NativeSupport.raw(a1, v192, Pl.class)) == 0) {
                    v285 = env;
                    // label LABEL_247:
                    v288 = NativeSupport.raw(a1, v192, Pl.class);
                    // goto LABEL_277;
                }
                // label LABEL_175:
                if (((int)(NativeSupport.raw(3975, v493))) != 0) {
                    // goto LABEL_176;
                }
                if (Object.class == 0) {
                    // goto LABEL_190;
                }
                if (lookup == 0) {
                    // goto LABEL_190;
                }
                v213 = Object.lookup();
                // goto LABEL_190;
                v196 = env;
                if (Class.class == 0) {
                    // goto LABEL_274;
                }
                v290 = NativeSupport.raw(a1, 3, Class.class, 0);
                v196 = env;
                // label LABEL_274:
                v211 = NativeSupport.raw(a1);
                // goto LABEL_275;
                NativeSupport.raw(a1, v290, 2, v293);
                if (methodType == 0) {
                    // goto LABEL_190;
                }
                v297 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                // goto LABEL_190;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_190;
                }
                v299 = env;
                if (self.findStatic == 0) {
                    v211 = NativeSupport.raw(a1);
                    // goto LABEL_275;
                }
                v483 = NativeSupport.raw(a1, "c");
                v494 = v213.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                if (Pl.class == 0) {
                    v339 = NativeSupport.exceptionOccurred();
                    // goto LABEL_407;
                }
                v305 = env;
                v306 = NativeSupport.raw(a1, 3, Class.class, 0, v483, v297, MethodHandles.Lookup.class);
                v305 = env;
                NativeSupport.raw(a1, v306, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_273;
                }
                v311 = env;
                if (Long.TYPE == 0) {
                    v324 = NativeSupport.raw(a1);
                    // goto LABEL_410;
                }
                v313 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v306[1] = v313;
                v306[2] = Long.TYPE;
                // label LABEL_273:
                // label LABEL_410:
                v285 = env;
                // goto LABEL_247;
                v305 = env;
                v318 = NativeSupport.raw(a1, 3, Object.class, 0, v306);
                v318[0] = v213;
                v318[1] = "\u00e7";
                v318[2] = v316;
                v493 = InternalUtil.invokeMethodHandle();
                v493 = InternalUtil.spreadOf();
                v470 = NewGlobalRef(v493);
                v493 = sub_46EF4360ED20(a1, 3975, v470);
                // label LABEL_176:
                v196 = env;
                v197 = NativeSupport.raw(a1, 3, Object.class, 0);
                v197[0] = v324;
                v203 = Long.valueOf();
                v197[1] = v203;
                v204 = Long.valueOf();
                v197[2] = v204;
                v208 = InternalUtil.invokeSpread();
                v210 = env;
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v208 != 0) {
                        Throw(v208);
                    } else {
                        v472 = env;
                        if (NullPointerException.class == 0) {
                            v211 = NativeSupport.raw(a1);
                            // goto LABEL_275;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_190:
                v211 = NativeSupport.exceptionOccurred();
                // goto LABEL_275;
                // goto LABEL_274;
                // goto LABEL_273;
                v324 = NativeSupport.raw(a1);
                // goto LABEL_410;
                // label LABEL_169:
                NativeSupport.raw(a1);
                // label LABEL_170:
                Throw(v324);
                return;
                // goto LABEL_164;
                // goto LABEL_248;
                v187 = NativeSupport.raw(a1);
            } else {
                v187 = NativeSupport.raw(a1);
            }
            // label LABEL_165:
            v190 = env;
            if ((NativeSupport.raw(a1, v187, Pl.class)) == 0) {
                if ((v187 instanceof Pl) == 0) {
                    // goto LABEL_170;
                }
                // goto LABEL_278;
            }
            // goto LABEL_175;
            // goto LABEL_169;
        }
        // label LABEL_62:
        if (arg0.length <= 0) {
            // label LABEL_76:
            // goto LABEL_79;
        }
        if ((arg0[0] instanceof yA) == 0) {
            // goto LABEL_403;
        }
        if (((int)(NativeSupport.raw(3977, v493))) == 0) {
            v215 = Object.lookup();
            return;
            v217 = new Class[3];
            v220 = env;
            NativeSupport.raw(a1, v217, 0, MethodHandles.Lookup.class);
            v217[1] = String.class;
            v217[2] = MethodType.class;
            v225 = MethodType.methodType();
            v495 = v215.findStatic();
            v231 = new Class[3];
            v231[0] = Object.class;
            v231[1] = Long.TYPE;
            v231[2] = Long.TYPE;
            v240 = MethodType.methodType();
            v242 = new Object[3];
            v242[0] = v215;
            v242[1] = "G";
            v242[2] = v240;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v248 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 3977, v248);
        }
        v72 = new Object[3];
        v72[0] = arg0[0];
        v78 = Long.valueOf();
        v72[1] = v78;
        v79 = Long.valueOf();
        v72[2] = v79;
        v83 = InternalUtil.invokeSpread();
        if (arg0.length <= 2) {
            // goto LABEL_76;
        }
        v377 = env;
        if ((NativeSupport.raw(a1, arg0[2], CPs.class)) == 0) {
            // label LABEL_403:
            // label LABEL_79:
            // goto LABEL_80;
        }
        if (((int)(NativeSupport.raw(3978, v493))) == 0) {
            v379 = Object.lookup();
            return;
            v381 = new Class[3];
            v381[0] = MethodHandles.Lookup.class;
            v381[1] = String.class;
            v381[2] = MethodType.class;
            v387 = MethodType.methodType();
            return;
            v495 = v379.findStatic();
            return;
            v393 = new Class[5];
            v393[0] = Object.class;
            v393[1] = Object.class;
            v393[2] = Object.class;
            v393[3] = Long.TYPE;
            v393[4] = Long.TYPE;
            v403 = MethodType.methodType();
            v405 = new Object[3];
            v405[0] = v379;
            v405[1] = "G";
            v405[2] = v403;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v411 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 3978, v411);
        }
        v413 = new Object[5];
        v413[0] = v52;
        v413[1] = v83;
        v413[2] = arg0[2];
        v418 = Long.valueOf();
        v413[3] = v418;
        v419 = Long.valueOf();
        v413[4] = v419;
        v495 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(3979, v493))) == 0) {
            v423 = Object.lookup();
            return;
            v425 = new Class[3];
            v425[0] = MethodHandles.Lookup.class;
            v425[1] = String.class;
            v425[2] = MethodType.class;
            v431 = MethodType.methodType();
            return;
            v496 = v423.findStatic();
            v440 = new Class[4];
            v440[0] = Object.class;
            v440[1] = Object.class;
            v440[2] = Long.TYPE;
            v440[3] = Long.TYPE;
            v450 = MethodType.methodType();
            v452 = new Object[3];
            v452[0] = v423;
            v452[1] = "G";
            v452[2] = v450;
            v493 = InternalUtil.invokeMethodHandle();
            v493 = InternalUtil.spreadOf();
            v456 = NewGlobalRef(v493);
            v493 = sub_46EF4360ED20(a1, 3979, v456);
        }
        v459 = new Object[4];
        v459[0] = v52;
        v459[1] = v495;
        v464 = Long.valueOf();
        v459[2] = v464;
        v465 = Long.valueOf();
        v459[3] = v465;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef429711f0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean l(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v32;
            long v38;
            long v39;
            long v43;
            long v49;
            long v50;
            long v51;
            long v52;
            long v54;
            byte v56;
            long v61;
            long v63;
            long v70;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v94;
            long v95;
            long v98;
            long v100;
            long v101;
            long v107;
            long v108;
            long v112;
            long v114;
            long v115;
            long v117;
            long v119;
            long v122;
            long v125;
            long v127;
            long v134;
            long v140;
            long v144;
            long v146;
            long v152;
            long v154;
            long v161;
            long v163;
            long v169;
            long v170;
            long v175;
            long v177;
            long v180;
            long v181;
            long v184;
            long v185;
            long v191;
            long v192;
            long v196;
            long v198;
            long v199;
            long v201;
            long v208;
            long v210;
            long v216;
            long v217;
            long v222;
            long v224;
            long v227;
            long v228;
            long v231;
            long v236;
            long v237;
            long v241;
            long v242;
            long v246;
            long v248;
            long v255;
            long v260;
            long v269;
            long v271;
            long v277;
            long v279;
            long v281;
            long v285;
            long v291;
            long v295;
            long v301;
            long v306;
            long v309;
            long v311;
            long v316;
            Object[] v317 = new Object[4];
            long v318;
            long v320;
            long v322;

        if (arg0 == 0) {
            // goto LABEL_212;
        }
        if (arg0.length <= 0) {
            // goto LABEL_213;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_213;
        }
        if (arg0[0] == 0) {
            // label LABEL_212:
            // label LABEL_213:
            return false;
        }
        v11 = arg0[0].longValue();
        v15 = xm.a ^ v11;
        if (((int)(NativeSupport.raw(3980, v318))) == 0) {
            v61 = Object.lookup();
            return false;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            v320 = v61.findStatic();
            return false;
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v61;
            v86[1] = "\u00e7";
            v86[2] = v84;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 3980, v92);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (self == 0) {
            v94 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
        }
        if (xm.class == 0) {
            // goto LABEL_83;
        }
        if (self.I == 0) {
            // goto LABEL_83;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (((int)(NativeSupport.raw(3981, v318))) != 0) {
            // goto LABEL_27;
        }
        // label LABEL_83:
        v95 = NativeSupport.exceptionOccurred();
        // goto LABEL_84;
        v31 = env;
        if (Class.class == 0) {
            // goto LABEL_175;
        }
        v119 = NativeSupport.raw(a1, 3, Class.class, 0);
        v31 = env;
        // label LABEL_175:
        v95 = NativeSupport.raw(a1);
        // goto LABEL_84;
        NativeSupport.raw(a1, v119, 2, v122);
        if (methodType == 0) {
            // goto LABEL_83;
        }
        v125 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        // goto LABEL_83;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_83;
        }
        v127 = env;
        NativeSupport.raw(a1, "c");
        v117.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (Boolean.class == 0) {
            // goto LABEL_83;
        }
        v94 = env;
        v322 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v31 = env;
        if (Class.class == 0) {
            // goto LABEL_175;
        }
        v134 = NativeSupport.raw(a1, 3, Class.class, 0);
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        NativeSupport.raw(a1, v134, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_83;
        }
        v94 = env;
        v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v134[1] = v140;
        v134[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_83;
        }
        v144 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v31 = env;
        v146 = NativeSupport.raw(a1, 3, Object.class, 0, v134, v125);
        v146[0] = v117;
        v146[1] = "G";
        v146[2] = v144;
        v318 = InternalUtil.invokeMethodHandle();
        v318 = InternalUtil.spreadOf();
        v152 = NewGlobalRef(v318);
        v318 = sub_46EF4360ED20(a1, 3981, v152);
        // label LABEL_27:
        v31 = env;
        v32 = NativeSupport.raw(a1, 3, Object.class, 0);
        v32[0] = self.I;
        v38 = Long.valueOf();
        v32[1] = v38;
        v39 = Long.valueOf();
        v32[2] = v39;
        v43 = InternalUtil.invokeSpread();
        v316 = (int)(v43.booleanValue());
        if ((v27 == 0) || (((int)v316) != 0)) {
            return false;
        }
        if (Long.class == 0) {
            // goto LABEL_49;
        }
        if (Long.class == 0) {
            // goto LABEL_49;
        }
        v49 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_49;
            }
            v50 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x203A58FFE57D[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_49;
            }
            if (xm.class == 0) {
                // goto LABEL_49;
            }
            if (self.P == 0) {
                // goto LABEL_49;
            }
            v316 = self.P(v15 ^ 0x203A58FFE57D);
            return false;
            // goto LABEL_49;
            v306 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_49:
            v51 = NativeSupport.exceptionOccurred();
            // goto LABEL_50;
            v51 = NativeSupport.raw(a1);
        } else {
            v51 = NativeSupport.raw(a1);
        }
        // label LABEL_50:
        v54 = env;
        if ((NativeSupport.raw(a1, v51, Pl.class)) == 0) {
            v56 = v51 instanceof Pl;
            // goto LABEL_198;
        }
        // goto LABEL_156;
        // label LABEL_263:
        NativeSupport.raw(a1);
        // goto LABEL_252;
        v52 = NativeSupport.exceptionOccurred();
        v54 = env;
        if (Pl.class == 0) {
            // goto LABEL_263;
        }
        if ((NativeSupport.raw(a1, v52, Pl.class)) == 0) {
            if ((v52 instanceof Pl) != 0) {
                // goto LABEL_199;
            }
            // label LABEL_217:
            v242 = env;
            // goto LABEL_218;
        }
        // label LABEL_156:
        // goto LABEL_157;
        // goto LABEL_83;
        // goto LABEL_175;
        // goto LABEL_83;
        // goto LABEL_175;
        // label LABEL_133:
        v95 = NativeSupport.raw(a1);
        // goto LABEL_84;
        v95 = NativeSupport.raw(a1);
        // label LABEL_84:
        v98 = env;
        if (Pl.class == 0) {
            // goto LABEL_216;
        }
        if ((NativeSupport.raw(a1, v95, Pl.class)) == 0) {
            // goto LABEL_217;
        }
        if (((int)(NativeSupport.raw(3982, v318))) != 0) {
            // label LABEL_87:
            v100 = env;
            v101 = NativeSupport.raw(a1, 3, Object.class, 0);
            v101[0] = v95;
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_103;
            }
            v107 = Long.valueOf();
            v101[1] = v107;
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            v108 = Long.valueOf();
            v101[2] = v108;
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
            v112 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (v112 != 0) {
                Throw();
                // label LABEL_103:
                v115 = NativeSupport.exceptionOccurred();
                // goto LABEL_154;
            }
            v279 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_103;
            v115 = NativeSupport.raw(a1);
            // label LABEL_154:
            v98 = env;
            if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                // goto LABEL_217;
            }
            // goto LABEL_156;
            // label LABEL_216:
            NativeSupport.raw(a1);
            // goto LABEL_217;
            // label LABEL_153:
            v115 = NativeSupport.raw(a1);
            // goto LABEL_154;
        }
        if (Object.class == 0) {
            // goto LABEL_103;
        }
        if (lookup == 0) {
            // goto LABEL_103;
        }
        v114 = Object.lookup();
        // goto LABEL_103;
        v100 = env;
        if (Class.class == 0) {
            // goto LABEL_153;
        }
        v154 = NativeSupport.raw(a1, 3, Class.class, 0);
        v100 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_153;
        }
        NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
        v100 = env;
        if (String.class == 0) {
            // goto LABEL_153;
        }
        NativeSupport.raw(a1, v154, 1, String.class);
        v100 = env;
        if (MethodType.class == 0) {
            // goto LABEL_153;
        }
        NativeSupport.raw(a1, v154, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_103;
        }
        v161 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        // goto LABEL_103;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_103;
        }
        v163 = env;
        if (self.findStatic == 0) {
            v115 = NativeSupport.raw(a1);
            // goto LABEL_154;
        }
        v309 = NativeSupport.raw(a1, "c");
        v114.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (Pl.class == 0) {
            // label LABEL_251:
            NativeSupport.exceptionOccurred();
            // label LABEL_252:
            // goto LABEL_217;
        }
        v169 = env;
        if (Class.class == 0) {
            // goto LABEL_271;
        }
        v170 = NativeSupport.raw(a1, 3, Class.class, 0, v309, v161);
        v169 = env;
        if (Object.class == 0) {
            // goto LABEL_271;
        }
        NativeSupport.raw(a1, v170, 0, Object.class);
        v175 = env;
        if (Long.TYPE == 0) {
            v181 = NativeSupport.raw(a1);
            // goto LABEL_272;
        }
        v177 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v170[1] = v177;
        v170[2] = Long.TYPE;
        v180 = MethodType.methodType();
        v169 = env;
        v285 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
        v285[0] = v114;
        v285[1] = "\u00e7";
        v285[2] = v180;
        v318 = InternalUtil.invokeMethodHandle();
        v318 = InternalUtil.spreadOf();
        v291 = NewGlobalRef(v318);
        v318 = sub_46EF4360ED20(a1, 3982, v291);
        // goto LABEL_87;
        // goto LABEL_152;
        // label LABEL_271:
        v181 = NativeSupport.raw(a1);
        // goto LABEL_272;
        // label LABEL_152:
        v181 = NativeSupport.exceptionOccurred();
        // label LABEL_272:
        if ((v181 instanceof Pl) == 0) {
            // goto LABEL_285;
        }
        // label LABEL_157:
        if (((int)(NativeSupport.raw(3983, v318))) != 0) {
            // goto LABEL_158;
        }
        if (Object.class == 0) {
            // goto LABEL_174;
        }
        if (lookup == 0) {
            // goto LABEL_174;
        }
        v198 = Object.lookup();
        // goto LABEL_174;
        v184 = env;
        if (Class.class == 0) {
            // goto LABEL_195;
        }
        v201 = NativeSupport.raw(a1, 3, Class.class, 0);
        v184 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v201, 0, MethodHandles.Lookup.class);
        v184 = env;
        if (String.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v201, 1, String.class);
        v184 = env;
        if (MethodType.class == 0) {
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, v201, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_174;
        }
        v208 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        // goto LABEL_174;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_174;
        }
        v210 = env;
        if (self.findStatic == 0) {
            v199 = NativeSupport.raw(a1);
            // goto LABEL_196;
        }
        v311 = NativeSupport.raw(a1, "c");
        v198.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        if (Pl.class == 0) {
            // goto LABEL_251;
        }
        v216 = env;
        if (Class.class == 0) {
            // goto LABEL_282;
        }
        v217 = NativeSupport.raw(a1, 3, Class.class, 0, v311, v208);
        v216 = env;
        if (Object.class == 0) {
            // goto LABEL_282;
        }
        NativeSupport.raw(a1, v217, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_194:
            v228 = NativeSupport.exceptionOccurred();
            // goto LABEL_283;
        }
        v222 = env;
        if (Long.TYPE == 0) {
            v228 = NativeSupport.raw(a1);
            // goto LABEL_283;
        }
        v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v217[1] = v224;
        v217[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_194;
        }
        v227 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        v216 = env;
        if (Object.class == 0) {
            // label LABEL_282:
            v228 = NativeSupport.raw(a1);
            // label LABEL_283:
            if ((v228 instanceof Pl) != 0) {
                // goto LABEL_200;
            }
            // label LABEL_285:
            v242 = env;
            // goto LABEL_218;
        }
        v295 = NativeSupport.raw(a1, 3, Object.class, 0, v217);
        v295[0] = v198;
        v295[1] = "\u00e7";
        v295[2] = v227;
        if (InternalUtil.class == 0) {
            // goto LABEL_194;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_194;
        }
        v318 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_194;
        }
        v318 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        v301 = NewGlobalRef(v318);
        v318 = sub_46EF4360ED20(a1, 3983, v301);
        // label LABEL_158:
        v184 = env;
        if (Object.class == 0) {
            // label LABEL_195:
            v199 = NativeSupport.raw(a1);
            // goto LABEL_196;
        }
        v185 = NativeSupport.raw(a1, 3, Object.class, 0);
        v185[0] = v228;
        if (Long.class == 0) {
            // goto LABEL_174;
        }
        if (Long.class == 0) {
            // goto LABEL_174;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_174;
        }
        v191 = Long.valueOf();
        v185[1] = v191;
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        v192 = Long.valueOf();
        v185[2] = v192;
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_174;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_174;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_174;
        }
        v196 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_174;
        }
        if (v196 != 0) {
            Throw();
            // label LABEL_174:
            v199 = NativeSupport.exceptionOccurred();
            // goto LABEL_196;
        }
        v281 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_174;
        v199 = NativeSupport.raw(a1);
        // label LABEL_196:
        v98 = env;
        if (Pl.class == 0) {
            // goto LABEL_216;
        }
        v56 = NativeSupport.raw(a1, v199, Pl.class);
        // label LABEL_198:
        if (v56 == 0) {
            // goto LABEL_217;
        }
        // label LABEL_199:
        // label LABEL_200:
        if (((int)(NativeSupport.raw(3984, v318))) == 0) {
            v246 = Object.lookup();
            return false;
            v248 = new Class[3];
            v248[0] = MethodHandles.Lookup.class;
            v248[1] = String.class;
            v248[2] = MethodType.class;
            v255 = MethodType.methodType();
            return false;
            v246.findStatic();
            return false;
            v260 = new Class[3];
            v260[0] = Object.class;
            v260[1] = Long.TYPE;
            v260[2] = Long.TYPE;
            v269 = MethodType.methodType();
            v271 = new Object[3];
            v271[0] = v246;
            v271[1] = "\u00e7";
            v271[2] = v269;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v277 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 3984, v277);
        }
        v231 = new Object[3];
        v231[0] = v199;
        v236 = Long.valueOf();
        v231[1] = v236;
        v237 = Long.valueOf();
        v231[2] = v237;
        v241 = InternalUtil.invokeSpread();
        if (v241 != 0) {
            v242 = env;
            // label LABEL_218:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_212;
    }

    // native EA: 0x46ef42974900  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean P(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v33;
            int v37;
            long v40;
            long v42;
            long v45;
            long v46;
            long v52;
            long v53;
            long v57;
            long v62;
            long v64;
            long v67;
            long v73;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            byte v94;
            long v97;
            long v102;
            long v103;
            long v107;
            long v110;
            long v114;
            long v118;
            long v122;
            int v125;
            int v131;
            int v132;
            long v134;
            long v136;
            long v139;
            long v144;
            long v150;
            long v155;
            long v161;
            long v163;
            long v169;
            long v171;
            long v172;
            long v175;
            long v178;
            long v182;
            long v184;
            long v189;
            long v190;
            long v195;
            long v197;
            long v200;
            long v202;
            long v208;
            long v210;
            long v212;
            long v217;
            long v218;
            long v222;
            long v223;
            long v226;
            long v228;
            long v235;
            long v240;
            long v249;
            long v251;
            long v257;
            long v259;
            long v261;
            long v264;
            long v269;
            long v277;
            long v278;
            long v286;
            long v287;
            long v293;
            long v296;
            long v308;
            long v313;
            long v314;
            long v317;
            long v319;
            long v323;
            long v325;
            long v326;
            long v333;
            long v335;
            long v341;
            long v342;
            long v347;
            long v349;
            long v352;
            long v354;
            long v360;
            byte v361;
            long v362;
            long v365;
            long v367;
            long v373;
            long v374;
            long v378;
            long v380;
            long v383;
            long v385;
            long v386;
            long v393;
            long v395;
            long v401;
            long v402;
            long v407;
            long v409;
            long v412;
            long v414;
            long v420;
            long v421;
            long v425;
            long v427;
            long v434;
            long v439;
            long v448;
            long v450;
            long v456;
            long v458;
            long v463;
            long v464;
            long v468;
            long v470;
            long v472;
            long v478;
            long v479;
            long v483;
            long v485;
            long v492;
            long v497;
            long v499;
            long v503;
            long v504;
            long v506;
            long v507;
            long v509;
            long v512;
            long v513;
            long v522;

        if (arg0 == 0) {
            // goto LABEL_445;
        }
        if (arg0.length <= 0) {
            // label LABEL_293:
            // goto LABEL_446;
        }
        if (Long.class == 0) {
            // goto LABEL_448;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_446;
        }
        if (Long.class == 0) {
            // goto LABEL_448;
        }
        if (self.longValue == 0) {
            // goto LABEL_448;
        }
        if (arg0[0] == 0) {
            // goto LABEL_445;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_448;
        }
        v11 = arg0[0].longValue();
        if (xm.class == 0) {
            // goto LABEL_448;
        }
        if (xm.a == 0) {
            // goto LABEL_448;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_448;
        }
        v15 = xm.a ^ v11;
        if (((int)(NativeSupport.raw(3985, v503))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_448;
            }
            if (lookup == 0) {
                // goto LABEL_448;
            }
            v62 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            // goto LABEL_448;
            if (Class.class == 0) {
                // goto LABEL_448;
            }
            v64 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_448;
            }
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_448;
            }
            v64[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_448;
            }
            v64[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_448;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_448;
            }
            if (self.findStatic == 0) {
                // goto LABEL_448;
            }
            v507 = v62.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            // goto LABEL_448;
            if (Class.class == 0) {
                // goto LABEL_448;
            }
            v76 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_448;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_448;
            }
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_448;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (Object.class == 0) {
                // goto LABEL_448;
            }
            v87 = new Object[3];
            v87[0] = v62;
            v87[1] = "\u00e7";
            v87[2] = v85;
            if (InternalUtil.class == 0) {
                // goto LABEL_448;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_448;
            }
            v503 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_448;
            }
            v503 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            v93 = NewGlobalRef(v503);
            v503 = sub_46EF4360ED20(a1, 3985, v93);
        }
        if (Object.class == 0) {
            // goto LABEL_448;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_448;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_448;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_448;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_448;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_448;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_448;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_448;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_448;
        }
        if (Qo.class == 0) {
            // goto LABEL_448;
        }
        if (Qo.K == 0) {
            // goto LABEL_448;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_448;
        }
        if (Object.class == 0) {
            // goto LABEL_448;
        }
        // goto LABEL_448;
        v32 = Qo.K();
        v33 = Qo.K();
        v506 = 1;
        if ((Qo.K()) == 0) {
            // goto LABEL_445;
        }
        v33[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_448;
        }
        if (Long.class == 0) {
            // goto LABEL_448;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_448;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_448;
        }
        v37 = Qo.K();
        v37[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_448;
        }
        if (xm.class == 0) {
            // goto LABEL_448;
        }
        if (self.k == 0) {
            // goto LABEL_448;
        }
        if (self == 0) {
            // label LABEL_445:
            // label LABEL_446:
            // goto LABEL_448;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_448;
        }
        v507 = self.k(Qo.K());
        v504 = self.k(Qo.K());
        if (v27 == 0) {
            // label LABEL_102:
            if (((int)(NativeSupport.raw(3989, v503))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_448;
                }
                if (lookup == 0) {
                    // goto LABEL_448;
                }
                v134 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                // goto LABEL_448;
                if (Class.class == 0) {
                    // goto LABEL_448;
                }
                v136 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_448;
                }
                v139 = env;
                NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
                if (String.class == 0) {
                    // goto LABEL_448;
                }
                v136[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_448;
                }
                v136[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_448;
                }
                v144 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (xm.class == 0) {
                    // goto LABEL_448;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_448;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_448;
                }
                v509 = v134.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                // goto LABEL_448;
                if (Class.class == 0) {
                    // goto LABEL_448;
                }
                v150 = new Class[2];
                if (Integer.class == 0) {
                    // goto LABEL_448;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_448;
                }
                v155 = env;
                NativeSupport.raw(a1, v150, 0, Integer.TYPE);
                if (Long.class == 0) {
                    // goto LABEL_448;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_448;
                }
                v150[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_448;
                }
                v161 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (Object.class == 0) {
                    // goto LABEL_448;
                }
                v163 = new Object[3];
                v163[0] = v134;
                v163[1] = "n";
                v163[2] = v161;
                if (InternalUtil.class == 0) {
                    // goto LABEL_448;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_448;
                }
                v503 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_448;
                }
                v503 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                v169 = NewGlobalRef(v503);
                v503 = sub_46EF4360ED20(a1, 3989, v169);
            }
            if (Object.class == 0) {
                // goto LABEL_448;
            }
            v110 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_448;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_448;
            }
            v114 = Integer.valueOf();
            v110[0] = v114;
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (Long.class == 0) {
                // goto LABEL_448;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_448;
            }
            v118 = Long.valueOf();
            v110[1] = v118;
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_448;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_448;
            }
            v122 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (String.class == 0) {
                // goto LABEL_448;
            }
            if (self.split == 0) {
                // goto LABEL_448;
            }
            if (v504 != 0) {
                v504 = v504.split(v122);
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (v504 != 0) {
                    v513 = v504.length;
                    if (((int)v504.length) > 0) {
                        v522 = v15 ^ 0x31B605688;
                        if (v15 <= 0x67240F735C52C8DA) {
                            v125 = -(v15 != 0x67240F735C52C8DA);
                        }
                        v512 = v125;
                        while (1) {
                            if (v504 == 0) {
                                // goto LABEL_445;
                            }
                            if ((((int)0) >= v504.length) || (((int)0) < 0)) {
                                // goto LABEL_293;
                            }
                            if (((int)v512) < 0) {
                                if (v27 != 0) {
                                    if (Object.class == 0) {
                                        v314 = NativeSupport.exceptionOccurred();
                                        v42 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_310;
                                        }
                                        if ((NativeSupport.raw(a1, v314, Pl.class)) != 0) {
                                            // goto LABEL_313;
                                        }
                                        if ((v314 instanceof Pl) == 0) {
                                            // goto LABEL_475;
                                        }
                                        // goto LABEL_370;
                                    }
                                    // goto LABEL_305;
                                    v506 = 2;
                                    if (v504[0] == 0) {
                                        // label LABEL_303:
                                        v319 = env;
                                        if (NullPointerException.class != 0) {
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            // label LABEL_305:
                                            v317 = NativeSupport.exceptionOccurred();
                                        } else {
                                            v317 = NativeSupport.raw(a1);
                                        }
                                        // label LABEL_309:
                                        v42 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_310;
                                        }
                                        if ((NativeSupport.raw(a1, v317, Pl.class)) == 0) {
                                            v361 = v317 instanceof Pl;
                                            // goto LABEL_369;
                                        }
                                        // label LABEL_313:
                                        if (((int)(NativeSupport.raw(3990, v503))) != 0) {
                                            // goto LABEL_349;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_365;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_365;
                                        }
                                        v323 = Object.lookup();
                                        // goto LABEL_365;
                                        v325 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_362;
                                        }
                                        v326 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v325 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_362;
                                        }
                                        NativeSupport.raw(a1, v326, 0, MethodHandles.Lookup.class);
                                        v325 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_362;
                                        }
                                        NativeSupport.raw(a1, v326, 1, String.class);
                                        v325 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_362;
                                        }
                                        NativeSupport.raw(a1, v326, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_365;
                                        }
                                        v333 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_365;
                                        }
                                        // goto LABEL_365;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_365;
                                        }
                                        v335 = env;
                                        if (self.findStatic == 0) {
                                            v362 = NativeSupport.raw(a1);
                                            // goto LABEL_367;
                                        }
                                        v497 = NativeSupport.raw(a1, "c");
                                        v323.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_365;
                                        }
                                        if (Pl.class == 0) {
                                            // goto LABEL_400;
                                        }
                                        v341 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_345;
                                        }
                                        v342 = NativeSupport.raw(a1, 3, Class.class, 0, v497, v333, MethodHandles.Lookup.class);
                                        v341 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_345;
                                        }
                                        NativeSupport.raw(a1, v342, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_341;
                                        }
                                        v347 = env;
                                        if (Long.TYPE != 0) {
                                            v349 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v342[1] = v349;
                                            v342[2] = Long.TYPE;
                                            if ((MethodType.class == 0) || (, v352 = MethodType.methodType(), NativeSupport.hasException())) {
                                                // label LABEL_341:
                                            } else {
                                                v341 = env;
                                                v354 = NativeSupport.raw(a1, 3, Object.class, 0, v342);
                                                v354[0] = v323;
                                                v354[1] = "\u00e7";
                                                v354[2] = v352;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_341;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_341;
                                                }
                                                v503 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_341;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_341;
                                                }
                                                v503 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_341;
                                                }
                                                v365 = NewGlobalRef(v503);
                                                v503 = sub_46EF4360ED20(a1, 3990, v365);
                                                // label LABEL_349:
                                                v325 = env;
                                                v367 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                v367[0] = v317;
                                                v373 = Long.valueOf();
                                                v367[1] = v373;
                                                v374 = Long.valueOf();
                                                v367[2] = v374;
                                                v378 = InternalUtil.invokeSpread();
                                                if (v378 != 0) {
                                                    Throw();
                                                    // goto LABEL_365;
                                                }
                                                v380 = env;
                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                // goto LABEL_365;
                                                v362 = NativeSupport.raw(a1);
                                                // label LABEL_367:
                                                v210 = env;
                                                if (Pl.class == 0) {
                                                    // goto LABEL_474;
                                                }
                                                v361 = NativeSupport.raw(a1, v362, Pl.class);
                                                // label LABEL_369:
                                                if (v361 == 0) {
                                                    // goto LABEL_475;
                                                }
                                                // label LABEL_370:
                                                // label LABEL_371:
                                                if (((int)(NativeSupport.raw(3991, v503))) != 0) {
                                                    // goto LABEL_453;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_469;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_469;
                                                }
                                                v383 = Object.lookup();
                                                // goto LABEL_469;
                                                v385 = env;
                                                if (Class.class == 0) {
                                                    // goto LABEL_466;
                                                }
                                                v386 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                v385 = env;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_466;
                                                }
                                                NativeSupport.raw(a1, v386, 0, MethodHandles.Lookup.class);
                                                v385 = env;
                                                if (String.class == 0) {
                                                    // goto LABEL_466;
                                                }
                                                NativeSupport.raw(a1, v386, 1, String.class);
                                                v385 = env;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_466;
                                                }
                                                NativeSupport.raw(a1, v386, 2, MethodType.class);
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_469;
                                                }
                                                v393 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_469;
                                                }
                                                // goto LABEL_469;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_469;
                                                }
                                                v395 = env;
                                                if (self.findStatic == 0) {
                                                    v421 = NativeSupport.raw(a1);
                                                    // goto LABEL_471;
                                                }
                                                v499 = NativeSupport.raw(a1, "c");
                                                v383.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_469;
                                                }
                                                if (Pl.class == 0) {
                                                    // goto LABEL_400;
                                                }
                                                v401 = env;
                                                if (Class.class == 0) {
                                                    // goto LABEL_401;
                                                }
                                                v402 = NativeSupport.raw(a1, 3, Class.class, 0, v499, v393, MethodHandles.Lookup.class);
                                                v401 = env;
                                                if (Object.class == 0) {
                                                    // goto LABEL_401;
                                                }
                                                NativeSupport.raw(a1, v402, 0, Object.class);
                                                if (Long.class == 0) {
                                                    // goto LABEL_399;
                                                }
                                                v407 = env;
                                                if (Long.TYPE != 0) {
                                                    v409 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                    v402[1] = v409;
                                                    v402[2] = Long.TYPE;
                                                    if ((MethodType.class == 0) || (, v412 = MethodType.methodType(), NativeSupport.hasException())) {
                                                        // label LABEL_399:
                                                    } else {
                                                        v401 = env;
                                                        v414 = NativeSupport.raw(a1, 3, Object.class, 0, v402);
                                                        v414[0] = v383;
                                                        v414[1] = "\u00e7";
                                                        v414[2] = v412;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_399;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_399;
                                                        }
                                                        v503 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_399;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_399;
                                                        }
                                                        v503 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_399;
                                                        }
                                                        v470 = NewGlobalRef(v503);
                                                        v503 = sub_46EF4360ED20(a1, 3991, v470);
                                                        // label LABEL_453:
                                                        v385 = env;
                                                        v472 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                        v472[0] = v362;
                                                        v478 = Long.valueOf();
                                                        v472[1] = v478;
                                                        v479 = Long.valueOf();
                                                        v472[2] = v479;
                                                        v483 = InternalUtil.invokeSpread();
                                                        if (v483 != 0) {
                                                            Throw();
                                                            // goto LABEL_469;
                                                        }
                                                        v485 = env;
                                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                        // goto LABEL_469;
                                                        v421 = NativeSupport.raw(a1);
                                                        // label LABEL_471:
                                                        v210 = env;
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_474;
                                                        }
                                                        if ((NativeSupport.raw(a1, v421, Pl.class)) == 0) {
                                                            // goto LABEL_475;
                                                        }
                                                        // label LABEL_406:
                                                        if (((int)(NativeSupport.raw(3992, v503))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v425 = Object.lookup();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_448;
                                                            }
                                                            // goto LABEL_448;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v427 = new Class[3];
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v427[0] = MethodHandles.Lookup.class;
                                                            if (String.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v427[1] = String.class;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v427[2] = MethodType.class;
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v434 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_448;
                                                            }
                                                            // goto LABEL_448;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            if (self.findStatic == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v425.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_448;
                                                            }
                                                            // goto LABEL_448;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v439 = new Class[3];
                                                            if (Object.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v439[0] = Object.class;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v439[1] = Long.TYPE;
                                                            v439[2] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v448 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_448;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v450 = new Object[3];
                                                            v450[0] = v425;
                                                            v450[1] = "\u00e7";
                                                            v450[2] = v448;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v503 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_448;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_448;
                                                            }
                                                            v503 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_448;
                                                            }
                                                            v456 = NewGlobalRef(v503);
                                                            v503 = sub_46EF4360ED20(a1, 3992, v456);
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_448;
                                                        }
                                                        v458 = new Object[3];
                                                        v458[0] = v421;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_448;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_448;
                                                        }
                                                        v463 = Long.valueOf();
                                                        v458[1] = v463;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_448;
                                                        }
                                                        v464 = Long.valueOf();
                                                        v458[2] = v464;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_448;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_448;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_448;
                                                        }
                                                        v468 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_448;
                                                        }
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_448;
                                                        }
                                                        if (v468 != 0) {
                                                            // goto LABEL_200;
                                                        }
                                                        // goto LABEL_445;
                                                        // label LABEL_469:
                                                        v421 = NativeSupport.exceptionOccurred();
                                                        // goto LABEL_471;
                                                        // label LABEL_466:
                                                        v421 = NativeSupport.raw(a1);
                                                        // goto LABEL_471;
                                                        // label LABEL_401:
                                                        v420 = NativeSupport.raw(a1);
                                                    }
                                                } else {
                                                    v420 = NativeSupport.raw(a1);
                                                }
                                                if ((v420 instanceof Pl) == 0) {
                                                    // goto LABEL_451;
                                                }
                                                // goto LABEL_406;
                                                // label LABEL_365:
                                                v362 = NativeSupport.exceptionOccurred();
                                                // goto LABEL_367;
                                                // label LABEL_362:
                                                v362 = NativeSupport.raw(a1);
                                                // goto LABEL_367;
                                                // label LABEL_345:
                                                v360 = NativeSupport.raw(a1);
                                            }
                                        } else {
                                            v360 = NativeSupport.raw(a1);
                                        }
                                        if ((v360 instanceof Pl) == 0) {
                                            // goto LABEL_451;
                                        }
                                        // goto LABEL_371;
                                    }
                                    v504[0][0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_305;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_305;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_305;
                                    }
                                    v308 = env;
                                    if (Long.valueOf == 0) {
                                        v317 = NativeSupport.raw(a1);
                                        // goto LABEL_309;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_305;
                                    }
                                    v15[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_305;
                                    }
                                    if (0xEFBE564519A2A263 == 0) {
                                        // goto LABEL_303;
                                    }
                                    0xEFBE564519A2A263[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_305;
                                    }
                                    if (xm.class == 0) {
                                        // goto LABEL_305;
                                    }
                                    if (self.x == 0) {
                                        // goto LABEL_305;
                                    }
                                    if (v360 == 0) {
                                        // goto LABEL_303;
                                    }
                                    v504 = v360.x(0xEFBE564519A2A263);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_305;
                                    }
                                    if (((int)v504) != 0) {
                                        v504 = 1;
                                        if (0 != 0) {
                                            // goto LABEL_84;
                                        }
                                        return false;
                                    }
                                    ++v132;
                                }
                            }
                            if (v27 != 0) {
                                if (0 >= 0xFF) {
                                } else {
                                    ++v131;
                                }
                                v504 = 0;
                                if (0 < ((int)v513)) {
                                    continue;
                                }
                            }
                            // goto LABEL_83;
                        }
                    }
                    // goto LABEL_83;
                }
            }
            // goto LABEL_445;
        }
        v504 = (int)(sub_46EF4360F560(a1, v507));
        if (NativeSupport.hasException()) {
            v40 = NativeSupport.exceptionOccurred();
            v42 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v40, Pl.class)) == 0) {
                    v94 = v40 instanceof Pl;
                    // goto LABEL_187;
                }
                if (((int)(NativeSupport.raw(3986, v503))) != 0) {
                    // label LABEL_42:
                    v45 = env;
                    v46 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v46[0] = v40;
                    v52 = Long.valueOf();
                    v46[1] = v52;
                    v53 = Long.valueOf();
                    v46[2] = v53;
                    v57 = InternalUtil.invokeSpread();
                    if (v57 != 0) {
                        Throw();
                    } else {
                        v296 = env;
                        if (NullPointerException.class == 0) {
                            v172 = NativeSupport.raw(a1);
                            // goto LABEL_185;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_155;
                    // goto LABEL_184;
                }
                // label LABEL_155:
                v172 = NativeSupport.exceptionOccurred();
                // label LABEL_185:
                v210 = env;
                v94 = NativeSupport.raw(a1, v172, Pl.class);
                // label LABEL_187:
                if (v94 != 0) {
                    // label LABEL_189:
                    if (((int)(NativeSupport.raw(3987, v503))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_448;
                        }
                        if (lookup == 0) {
                            // goto LABEL_448;
                        }
                        v226 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_448;
                        }
                        // goto LABEL_448;
                        if (Class.class == 0) {
                            // goto LABEL_448;
                        }
                        v228 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_448;
                        }
                        v228[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_448;
                        }
                        v228[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_448;
                        }
                        v228[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_448;
                        }
                        v235 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_448;
                        }
                        // goto LABEL_448;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_448;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_448;
                        }
                        v226.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_448;
                        }
                        // goto LABEL_448;
                        if (Class.class == 0) {
                            // goto LABEL_448;
                        }
                        v240 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_448;
                        }
                        v240[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_448;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_448;
                        }
                        v240[1] = Long.TYPE;
                        v240[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_448;
                        }
                        v249 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_448;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_448;
                        }
                        v251 = new Object[3];
                        v251[0] = v226;
                        v251[1] = "\u00e7";
                        v251[2] = v249;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_448;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_448;
                        }
                        v503 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_448;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_448;
                        }
                        v503 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_448;
                        }
                        v257 = NewGlobalRef(v503);
                        v503 = sub_46EF4360ED20(a1, 3987, v257);
                    }
                    v212 = new Object[3];
                    v212[0] = v172;
                    v217 = Long.valueOf();
                    v212[1] = v217;
                    v218 = Long.valueOf();
                    v212[2] = v218;
                    v222 = InternalUtil.invokeSpread();
                    if (v222 != 0) {
                        // label LABEL_200:
                        v223 = env;
                        // goto LABEL_476;
                    }
                    // label LABEL_256:
                    if (0 == 0) {
                        return false;
                    }
                    // goto LABEL_449;
                    // label LABEL_448:
                    if (0 == 0) {
                        return false;
                    }
                    // goto LABEL_449;
                }
                // goto LABEL_475;
                // label LABEL_474:
                NativeSupport.raw(a1);
                // label LABEL_475:
                v223 = env;
                // goto LABEL_476;
                v45 = env;
                if (Class.class == 0) {
                    // goto LABEL_184;
                }
                v175 = NativeSupport.raw(a1, 3, Class.class, 0);
                v45 = env;
                // label LABEL_184:
                v172 = NativeSupport.raw(a1);
                // goto LABEL_185;
                NativeSupport.raw(a1, v175, 2, v178);
                if (methodType == 0) {
                    // goto LABEL_155;
                }
                v182 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                // goto LABEL_155;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_155;
                }
                v184 = env;
                if (self.findStatic == 0) {
                    v172 = NativeSupport.raw(a1);
                    // goto LABEL_185;
                }
                v492 = NativeSupport.raw(a1, "c");
                v171.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                v189 = env;
                v190 = NativeSupport.raw(a1, 3, Class.class, 0, v492, v182, MethodHandles.Lookup.class, v503);
                v189 = env;
                NativeSupport.raw(a1, v190, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_183;
                }
                v195 = env;
                if (Long.TYPE == 0) {
                    v208 = NativeSupport.raw(a1);
                    // goto LABEL_262;
                }
                v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v190[1] = v197;
                v190[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_183;
                }
                v200 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_183;
                }
                v189 = env;
                v202 = NativeSupport.raw(a1, 3, Object.class, 0, v190);
                v202[0] = v171;
                v202[1] = "\u00e7";
                v202[2] = v200;
                v503 = InternalUtil.invokeMethodHandle();
                v503 = InternalUtil.spreadOf();
                v313 = NewGlobalRef(v503);
                v503 = sub_46EF4360ED20(a1, 3986, v313);
                // goto LABEL_42;
                // label LABEL_183:
                v208 = NativeSupport.exceptionOccurred();
                // label LABEL_262:
                if ((v208 instanceof Pl) != 0) {
                    // goto LABEL_189;
                }
                // label LABEL_451:
                v223 = env;
                // label LABEL_476:
                NativeSupport.raw(a1);
                if (0 == 0) {
                    return false;
                }
                // label LABEL_449:
                PopLocalFrame(0);
                return false;
                v208 = NativeSupport.raw(a1);
                // goto LABEL_262;
                // label LABEL_400:
                NativeSupport.exceptionOccurred();
            } else {
                // label LABEL_310:
                NativeSupport.raw(a1);
            }
            // goto LABEL_475;
        }
        if (((int)v208) == 0) {
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_448;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
            }
            if (xm.class == 0) {
                // goto LABEL_448;
            }
            if (self.F == 0) {
                // goto LABEL_448;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (((int)(NativeSupport.raw(3988, v503))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_448;
                }
                if (lookup == 0) {
                    // goto LABEL_448;
                }
                v259 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                // goto LABEL_448;
                if (Class.class == 0) {
                    // goto LABEL_448;
                }
                v261 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_448;
                }
                v264 = env;
                NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
                if (String.class == 0) {
                    // goto LABEL_448;
                }
                v261[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_448;
                }
                v261[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_448;
                }
                v269 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (xm.class == 0) {
                    // goto LABEL_448;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_448;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_448;
                }
                v509 = v259.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (Object.class == 0) {
                    // goto LABEL_448;
                }
                if (Class.class == 0) {
                    // goto LABEL_448;
                }
                v277 = new Class[3];
                v278 = env;
                NativeSupport.raw(a1, v277, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_448;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_448;
                }
                v277[1] = Long.TYPE;
                v277[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_448;
                }
                v286 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                v287 = new Object[3];
                v287[0] = v259;
                v287[1] = "G";
                v287[2] = v286;
                if (InternalUtil.class == 0) {
                    // goto LABEL_448;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_448;
                }
                v503 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_448;
                }
                v503 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                v293 = NewGlobalRef(v503);
                v503 = sub_46EF4360ED20(a1, 3988, v293);
            }
            if (Object.class == 0) {
                // goto LABEL_448;
            }
            v97 = new Object[3];
            v97[0] = self.F;
            if (Long.class == 0) {
                // goto LABEL_448;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_448;
            }
            v102 = Long.valueOf();
            v97[1] = v102;
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            v103 = Long.valueOf();
            v97[2] = v103;
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_448;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_448;
            }
            v107 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (String.class == 0) {
                // goto LABEL_448;
            }
            if ((v107 instanceof String) == 0) {
                // goto LABEL_256;
                // goto LABEL_448;
            }
            // goto LABEL_102;
        }
        // label LABEL_83:
        v504 = 0;
        if (0 != 0) {
            // label LABEL_84:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef4297a160  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean x(Object[] arg0) {
            byte v11;
            long v15;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v45;
            long v48;
            long v50;
            long v53;
            long v54;
            long v60;
            long v61;
            long v65;
            long v67;
            long v69;
            long v72;
            long v78;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            int v99;
            long v101;
            long v102;
            long v106;
            long v110;
            long v114;
            long v121;
            long v125;
            long v130;
            long v131;
            long v141;
            long v142;
            long v149;
            long v150;
            long v152;
            long v154;
            long v161;
            long v163;
            long v168;
            long v169;
            long v174;
            long v176;
            long v179;
            long v181;
            long v187;
            long v189;
            long v191;
            long v193;
            long v200;
            long v205;
            long v214;
            long v216;
            long v222;
            long v226;
            long v232;
            long v236;
            long v241;
            long v244;
            long v250;
            long v252;
            long v254;
            long v260;
            long v264;
            long v269;
            long v270;
            long v274;
            long v275;
            long v279;
            long v281;
            long v288;
            long v293;
            long v302;
            long v304;
            long v311;
            long v313;
            long v314;
            long v321;
            long v322;
            long v323;
            long v327;
            long v332;
            long v333;
            long v337;
            long v339;
            long v340;
            long v344;
            long v345;
            long v351;
            long v352;
            long v356;
            long v358;
            long v359;
            long v361;
            long v364;
            long v368;
            long v370;
            long v375;
            long v376;
            long v381;
            long v383;
            long v386;
            long v388;
            long v394;
            long v398;
            long v403;
            long v404;
            long v408;
            long v410;
            long v412;
            long v419;
            long v424;
            long v433;
            long v435;
            long v441;
            long v443;
            long v445;
            long v452;
            long v457;
            long v466;
            long v468;
            long v474;
            long v482;
            long v483;
            long v484;
            long v488;
            long v493;
            long v494;
            long v498;
            long v500;
            long v502;
            long v509;
            long v514;
            long v523;
            long v525;
            long v531;
            long v537;
            long v539;
            long v541;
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
            long v583;
            long v585;
            long v588;
            long v591;
            long v592;
            long v596;
            long v598;
            long v599;
            long v602;
            long v606;
            long v608;
            long v614;
            long v615;
            long v620;
            long v622;
            long v625;
            long v627;
            long v633;
            long v634;
            long v636;
            long v642;
            long v643;
            long v647;
            long v650;
            long v653;
            long v655;
            long v661;
            long v662;
            long v666;
            long v668;
            long v671;
            long v675;
            long v677;
            long v684;
            long v689;
            long v698;
            long v700;
            long v706;
            long v708;
            long v713;
            long v714;
            long v718;
            long v721;
            long v725;
            long v730;
            long v732;
            long v737;
            long v738;
            Object[] v739 = new Object[6];
            long v740;
            long v742;
            long v743;
            long v745;
            long v746;

        if (arg0 == 0) {
            // goto LABEL_272;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_273;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_64:
            // goto LABEL_273;
        }
        if (arg0[1] == 0) {
            // goto LABEL_272;
        }
        v15 = arg0[1].longValue();
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof String) == 0) {
            // goto LABEL_65;
        }
        if (arg0 == 0) {
            // goto LABEL_272;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_65:
            // goto LABEL_64;
        }
        v26 = xm.a ^ v15;
        if (((int)(NativeSupport.raw(3993, v737))) == 0) {
            v67 = Object.lookup();
            return false;
            v69 = new Class[3];
            v72 = env;
            NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v78 = MethodType.methodType();
            v740 = v67.findStatic();
            return false;
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v67;
            v92[1] = "\u00e7";
            v92[2] = v90;
            v737 = InternalUtil.invokeMethodHandle();
            v737 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v737);
            v737 = sub_46EF4360ED20(a1, 3993, v98);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        return false;
        if (arg0[2] == 0) {
            // goto LABEL_272;
        }
        arg0[2][0] = /*value unresolved*/ null;
        v45 = Long.valueOf(v26 ^ 0xBD619CDB990);
        // [invalid target] v26 ^ 0xBD619CDB990[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_272;
        }
        v740 = self.k(v26 ^ 0xBD619CDB990);
        v738 = self.k(v26 ^ 0xBD619CDB990);
        if (v38 != 0) {
            v738 = (int)(sub_46EF4360F560(a1, v740));
            if (NativeSupport.hasException()) {
                v48 = NativeSupport.exceptionOccurred();
                v50 = env;
                if ((NativeSupport.raw(a1, v48, Pl.class)) == 0) {
                    if ((v48 instanceof Pl) != 0) {
                        // label LABEL_202:
                        // goto LABEL_203;
                    }
                    // label LABEL_730:
                    v275 = env;
                    // goto LABEL_731;
                }
                if (((int)(NativeSupport.raw(3994, v737))) != 0) {
                    // label LABEL_50:
                    v53 = env;
                    v54 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v54[0] = v48;
                    if (Long.class == 0) {
                        // goto LABEL_169;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_169;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_169;
                    }
                    v60 = Long.valueOf();
                    v54[1] = v60;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_169;
                    }
                    v61 = Long.valueOf();
                    v54[2] = v61;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_169;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_169;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_169;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_169;
                    }
                    v65 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_169;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_169;
                    }
                    if (v65 != 0) {
                        Throw();
                        // label LABEL_169:
                        v150 = NativeSupport.exceptionOccurred();
                        // goto LABEL_200;
                    }
                    v311 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_169;
                    v150 = NativeSupport.raw(a1);
                    // label LABEL_200:
                    v189 = env;
                    if ((NativeSupport.raw(a1, v150, Pl.class)) != 0) {
                        // goto LABEL_202;
                    }
                    // goto LABEL_730;
                    // label LABEL_729:
                    NativeSupport.raw(a1);
                    // goto LABEL_730;
                    // label LABEL_199:
                    v150 = NativeSupport.raw(a1);
                    // goto LABEL_200;
                }
                if (Object.class == 0) {
                    // goto LABEL_169;
                }
                if (lookup == 0) {
                    // goto LABEL_169;
                }
                v149 = Object.lookup();
                // goto LABEL_169;
                v53 = env;
                if (Class.class == 0) {
                    // goto LABEL_199;
                }
                v154 = NativeSupport.raw(a1, 3, Class.class, 0);
                v53 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_199;
                }
                NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
                v53 = env;
                if (String.class == 0) {
                    // goto LABEL_199;
                }
                NativeSupport.raw(a1, v154, 1, String.class);
                v53 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_199;
                }
                NativeSupport.raw(a1, v154, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_169;
                }
                v161 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_169;
                }
                // goto LABEL_169;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_169;
                }
                v163 = env;
                if (self.findStatic == 0) {
                    v150 = NativeSupport.raw(a1);
                    // goto LABEL_200;
                }
                v721 = NativeSupport.raw(a1, "c");
                v149.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_169;
                }
                v168 = env;
                v169 = NativeSupport.raw(a1, 3, Class.class, 0, v721, v161, MethodHandles.Lookup.class, v737);
                v168 = env;
                NativeSupport.raw(a1, v169, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_198;
                }
                v174 = env;
                if (Long.TYPE == 0) {
                    v187 = NativeSupport.raw(a1);
                    // label LABEL_589:
                    if ((v187 instanceof Pl) != 0) {
                        // label LABEL_203:
                        if (((int)(NativeSupport.raw(3995, v737))) == 0) {
                            v191 = Object.lookup();
                            return false;
                            v193 = new Class[3];
                            v193[0] = MethodHandles.Lookup.class;
                            v193[1] = String.class;
                            v193[2] = MethodType.class;
                            v200 = MethodType.methodType();
                            return false;
                            v191.findStatic();
                            return false;
                            v205 = new Class[3];
                            v205[0] = Object.class;
                            v205[1] = Long.TYPE;
                            v205[2] = Long.TYPE;
                            v214 = MethodType.methodType();
                            v216 = new Object[3];
                            v216[0] = v191;
                            v216[1] = "\u00e7";
                            v216[2] = v214;
                            v737 = InternalUtil.invokeMethodHandle();
                            v737 = InternalUtil.spreadOf();
                            v222 = NewGlobalRef(v737);
                            // label LABEL_304:
                            v737 = sub_46EF4360ED20(a1, 3995, v222);
                            // goto LABEL_261;
                        }
                        // goto LABEL_261;
                    }
                    // label LABEL_657:
                    v275 = env;
                    // goto LABEL_731;
                }
                v176 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v169[1] = v176;
                v169[2] = Long.TYPE;
                // label LABEL_198:
                // goto LABEL_589;
                v168 = env;
                v181 = NativeSupport.raw(a1, 3, Object.class, 0, v169);
                v181[0] = v149;
                v181[1] = "\u00e7";
                v181[2] = v179;
                v737 = InternalUtil.invokeMethodHandle();
                v737 = InternalUtil.spreadOf();
                v588 = NewGlobalRef(v737);
                v737 = sub_46EF4360ED20(a1, 3994, v588);
                // goto LABEL_50;
                // goto LABEL_198;
                v187 = NativeSupport.raw(a1);
                // goto LABEL_589;
                // goto LABEL_632;
                // label LABEL_650:
                NativeSupport.raw(a1);
                // goto LABEL_651;
            }
            if (((int)v187) != 0) {
                return false;
            }
        }
        v742 = v26 ^ 0x74499898C05D;
        if (v26 < 0xDE96CCE6C19F67EB) {
            v99 = -(v26 != 0xDE96CCE6C19F67EA);
        }
        if (v26 >= 0xDE96CCE6C19F67EB) {
            if (v38 == 0) {
                // label LABEL_318:
                // goto LABEL_319;
            }
            if (((int)(NativeSupport.raw(3996, v737))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_173;
                }
                if (lookup == 0) {
                    // goto LABEL_173;
                }
                v745 = Object.lookup();
                // goto LABEL_173;
                v101 = env;
                if (Class.class == 0) {
                    // goto LABEL_257;
                }
                v226 = NativeSupport.raw(a1, 3, Class.class, 0);
                v101 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_257;
                }
                NativeSupport.raw(a1, v226, 0, MethodHandles.Lookup.class);
                v101 = env;
                if (String.class == 0) {
                    // goto LABEL_257;
                }
                NativeSupport.raw(a1, v226, 1, String.class);
                v101 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_257;
                }
                NativeSupport.raw(a1, v226, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_173;
                }
                v232 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (xm.class == 0) {
                    // goto LABEL_173;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_173;
                }
                v236 = env;
                if (self.findStatic == 0) {
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_258;
                }
                NativeSupport.raw(a1, aBxes);
                v743 = v745.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (Integer.class == 0) {
                    // goto LABEL_173;
                }
                v241 = env;
                if (Integer.TYPE == 0) {
                    // label LABEL_316:
                    v152 = NativeSupport.raw(a1);
                    // label LABEL_258:
                    v189 = env;
                    if ((NativeSupport.raw(a1, v152, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(3997, v737))) == 0) {
                            v279 = Object.lookup();
                            return false;
                            v281 = new Class[3];
                            v281[0] = MethodHandles.Lookup.class;
                            v281[1] = String.class;
                            v281[2] = MethodType.class;
                            v288 = MethodType.methodType();
                            return false;
                            v279.findStatic();
                            return false;
                            v293 = new Class[3];
                            v293[0] = Object.class;
                            v293[1] = Long.TYPE;
                            v293[2] = Long.TYPE;
                            v302 = MethodType.methodType();
                            v304 = new Object[3];
                            v304[0] = v279;
                            v304[1] = "\u00e7";
                            v304[2] = v302;
                            v737 = InternalUtil.invokeMethodHandle();
                            v737 = InternalUtil.spreadOf();
                            v222 = NewGlobalRef(v737);
                            // goto LABEL_304;
                        }
                        // label LABEL_261:
                        v264 = new Object[3];
                        v264[0] = v152;
                        v269 = Long.valueOf();
                        v264[1] = v269;
                        v270 = Long.valueOf();
                        v264[2] = v270;
                        v274 = InternalUtil.invokeSpread();
                        if (v274 != 0) {
                            // label LABEL_271:
                            v275 = env;
                            // label LABEL_731:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // goto LABEL_272;
                        return false;
                    }
                    // goto LABEL_730;
                    // goto LABEL_729;
                }
                v746 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v101 = env;
                if (Class.class == 0) {
                    // goto LABEL_257;
                }
                v244 = NativeSupport.raw(a1, 2, Class.class, 0);
                v244[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // label LABEL_173:
                    v152 = NativeSupport.exceptionOccurred();
                    // goto LABEL_258;
                }
                v241 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_316;
                }
                v250 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v244[1] = v250;
                if (MethodType.class == 0) {
                    // goto LABEL_173;
                }
                v252 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                v101 = env;
                if (Object.class == 0) {
                    // label LABEL_257:
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_258;
                }
                v254 = NativeSupport.raw(a1, 3, Object.class, 0, v244, v232);
                v254[0] = v745;
                v254[1] = "l";
                v254[2] = v252;
                if (InternalUtil.class == 0) {
                    // goto LABEL_173;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_173;
                }
                v737 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_173;
                }
                v737 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                v260 = NewGlobalRef(v737);
                v737 = sub_46EF4360ED20(a1, 3996, v260);
            }
            v101 = env;
            v102 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_173;
            }
            if (Integer.class == 0) {
                // goto LABEL_173;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_173;
            }
            v106 = Integer.valueOf();
            v102[0] = v106;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_173;
            }
            v110 = Long.valueOf();
            v102[1] = v110;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_173;
            }
            v114 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Integer.class == 0) {
                // goto LABEL_173;
            }
            if (self.intValue == 0) {
                // goto LABEL_173;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (String.class == 0) {
                // goto LABEL_173;
            }
            if (self.indexOf == 0) {
                // goto LABEL_173;
            }
            if (v274 != 0) {
                v738 = v274.indexOf(v114.intValue());
                if (((int)v738) >= 0) {
                    return false;
                    v121 = Long.valueOf(v742);
                    v742[0] = /*value unresolved*/ null;
                    if (arg0[0] == 0) {
                        // goto LABEL_411;
                    }
                    arg0[0][0] = /*value unresolved*/ null;
                    if (self == 0) {
                        // goto LABEL_411;
                    }
                    v738 = self.s(arg0[0]);
                    v125 = v26 ^ 0x59DF5569F11;
                    if (Object.class == 0) {
                        // goto LABEL_311;
                    }
                    // goto LABEL_311;
                    if (Long.class == 0) {
                        // goto LABEL_311;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_311;
                    }
                    v130 = env;
                    if (Long.valueOf != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_311;
                        }
                        v131 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v26 ^ 0x59DF5569F11[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_311;
                        }
                        Pl.class[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // label LABEL_311:
                            v314 = NativeSupport.exceptionOccurred();
                            // goto LABEL_552;
                        }
                        if (arg0[0] != 0) {
                            arg0[0][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_311;
                            }
                            if (xm.class == 0) {
                                // goto LABEL_311;
                            }
                            if (self.Q == 0) {
                                // goto LABEL_311;
                            }
                            v738 = self.Q(arg0[0]);
                            if (((int)v738) != 0) {
                                return false;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_587;
                            }
                            // goto LABEL_587;
                            if (Long.class == 0) {
                                // goto LABEL_587;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_587;
                            }
                            v141 = env;
                            if (Long.valueOf == 0) {
                                v583 = NativeSupport.raw(a1);
                                // goto LABEL_649;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_587;
                            }
                            v142 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
                            v125[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_587;
                            }
                            Pl.class[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_587;
                            }
                            if (v738 != 0) {
                                v738[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_587;
                                }
                                if (xm.class == 0) {
                                    // goto LABEL_587;
                                }
                                if (self.Q == 0) {
                                    // goto LABEL_587;
                                }
                                v738 = self.Q(v738);
                                return false;
                                // goto LABEL_587;
                            }
                            v585 = env;
                            if (NullPointerException.class == 0) {
                                v583 = NativeSupport.raw(a1);
                                // label LABEL_649:
                                v50 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_650;
                                }
                                if ((NativeSupport.raw(a1, v583, Pl.class)) == 0) {
                                    if ((v583 instanceof Pl) == 0) {
                                        // goto LABEL_730;
                                    }
                                    // label LABEL_689:
                                    // label LABEL_690:
                                    if (((int)(NativeSupport.raw(4085, v737))) == 0) {
                                        v675 = Object.lookup();
                                        return false;
                                        v677 = new Class[3];
                                        v677[0] = MethodHandles.Lookup.class;
                                        v677[1] = String.class;
                                        v677[2] = MethodType.class;
                                        v684 = MethodType.methodType();
                                        return false;
                                        v675.findStatic();
                                        return false;
                                        v689 = new Class[3];
                                        v689[0] = Object.class;
                                        v689[1] = Long.TYPE;
                                        v689[2] = Long.TYPE;
                                        v698 = MethodType.methodType();
                                        v700 = new Object[3];
                                        v700[0] = v675;
                                        v700[1] = "\u00e7";
                                        v700[2] = v698;
                                        v737 = InternalUtil.invokeMethodHandle();
                                        v737 = InternalUtil.spreadOf();
                                        v706 = NewGlobalRef(v737);
                                        v737 = sub_46EF4360ED20(a1, 4085, v706);
                                    }
                                    v708 = new Object[3];
                                    v708[0] = v583;
                                    v713 = Long.valueOf();
                                    v708[1] = v713;
                                    v714 = Long.valueOf();
                                    v708[2] = v714;
                                    v718 = InternalUtil.invokeSpread();
                                    // label LABEL_410:
                                    if (v718 != 0) {
                                        // goto LABEL_271;
                                    }
                                    // label LABEL_411:
                                    // goto LABEL_274;
                                }
                                // goto LABEL_685;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_587:
                            v583 = NativeSupport.exceptionOccurred();
                            // goto LABEL_649;
                            // goto LABEL_311;
                        }
                        v313 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_311;
                        v314 = NativeSupport.raw(a1);
                    } else {
                        v314 = NativeSupport.raw(a1);
                    }
                    // label LABEL_552:
                    v189 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_729;
                    }
                    if ((NativeSupport.raw(a1, v314, Pl.class)) == 0) {
                        // goto LABEL_730;
                    }
                    if (((int)(NativeSupport.raw(4076, v737))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_674;
                        }
                        if (lookup == 0) {
                            // goto LABEL_674;
                        }
                        v545 = Object.lookup();
                        // goto LABEL_674;
                        v547 = env;
                        if (Class.class == 0) {
                            // goto LABEL_647;
                        }
                        v548 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v547 = env;
                        // label LABEL_647:
                        v592 = NativeSupport.raw(a1);
                        // goto LABEL_683;
                        NativeSupport.raw(a1, v548, 2, v551);
                        if (methodType == 0) {
                            // goto LABEL_674;
                        }
                        v555 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_674;
                        }
                        // goto LABEL_674;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_674;
                        }
                        v557 = env;
                        if (self.findStatic == 0) {
                            v592 = NativeSupport.raw(a1);
                            // label LABEL_683:
                            v189 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_729;
                            }
                            if ((NativeSupport.raw(a1, v592, Pl.class)) == 0) {
                                // goto LABEL_730;
                            }
                            // label LABEL_685:
                            // label LABEL_603:
                            if (((int)(NativeSupport.raw(4083, v737))) != 0) {
                                // goto LABEL_659;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_681;
                            }
                            if (lookup == 0) {
                                // goto LABEL_681;
                            }
                            v596 = Object.lookup();
                            // goto LABEL_681;
                            v598 = env;
                            if (Class.class == 0) {
                                // goto LABEL_678;
                            }
                            v599 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v598 = env;
                            // label LABEL_678:
                            v650 = NativeSupport.raw(a1);
                            // goto LABEL_687;
                            NativeSupport.raw(a1, v599, 2, v602);
                            if (methodType == 0) {
                                // goto LABEL_681;
                            }
                            v606 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_681;
                            }
                            // goto LABEL_681;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_681;
                            }
                            v608 = env;
                            if (self.findStatic == 0) {
                                v650 = NativeSupport.raw(a1);
                                // label LABEL_687:
                                v189 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_729;
                                }
                                if ((NativeSupport.raw(a1, v650, Pl.class)) == 0) {
                                    // goto LABEL_730;
                                }
                                // goto LABEL_689;
                            }
                            v732 = NativeSupport.raw(a1, "c");
                            v596.findStatic();
                            if (NativeSupport.hasException()) {
                                // label LABEL_681:
                                v650 = NativeSupport.exceptionOccurred();
                                // goto LABEL_687;
                            }
                            v614 = env;
                            v615 = NativeSupport.raw(a1, 3, Class.class, 0, v732, v606, MethodHandles.Lookup.class);
                            v614 = env;
                            NativeSupport.raw(a1, v615, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_631;
                            }
                            v620 = env;
                            if (Long.TYPE == 0) {
                                v633 = NativeSupport.raw(a1);
                                // goto LABEL_655;
                            }
                            v622 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v615[1] = v622;
                            v615[2] = Long.TYPE;
                            // label LABEL_631:
                            // label LABEL_655:
                            if ((v633 instanceof Pl) == 0) {
                                // goto LABEL_657;
                            }
                            // goto LABEL_690;
                            v614 = env;
                            v627 = NativeSupport.raw(a1, 3, Object.class, 0, v615);
                            v627[0] = v596;
                            v627[1] = "\u00e7";
                            v627[2] = v625;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_631;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_631;
                            }
                            v737 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_631;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_631;
                            }
                            v737 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_631;
                            }
                            v653 = NewGlobalRef(v737);
                            v737 = sub_46EF4360ED20(a1, 4083, v653);
                            // label LABEL_659:
                            v598 = env;
                            v655 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v655[0] = v633;
                            v661 = Long.valueOf();
                            v655[1] = v661;
                            v662 = Long.valueOf();
                            v655[2] = v662;
                            v666 = InternalUtil.invokeSpread();
                            if (v666 != 0) {
                                Throw();
                            } else {
                                v671 = env;
                                if (NullPointerException.class == 0) {
                                    v650 = NativeSupport.raw(a1);
                                    // goto LABEL_687;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_681;
                            // goto LABEL_678;
                            v633 = NativeSupport.raw(a1);
                            // goto LABEL_655;
                            // label LABEL_632:
                            NativeSupport.exceptionOccurred();
                            // label LABEL_651:
                            // goto LABEL_730;
                        }
                        v730 = NativeSupport.raw(a1, "c");
                        v545.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_674:
                            v592 = NativeSupport.exceptionOccurred();
                            // goto LABEL_683;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_632;
                        }
                        v563 = env;
                        if (Class.class == 0) {
                            // goto LABEL_583;
                        }
                        v564 = NativeSupport.raw(a1, 3, Class.class, 0, v730, v555, InternalUtil.class, v737);
                        v563 = env;
                        if (Object.class == 0) {
                            // goto LABEL_583;
                        }
                        NativeSupport.raw(a1, v564, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_582;
                        }
                        v569 = env;
                        if (Long.TYPE == 0) {
                            v582 = NativeSupport.raw(a1);
                            // goto LABEL_601;
                        }
                        v571 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v564[1] = v571;
                        v564[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_582;
                        }
                        v574 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_582;
                        }
                        v563 = env;
                        if (Object.class == 0) {
                            // label LABEL_583:
                            v582 = NativeSupport.raw(a1);
                            // goto LABEL_601;
                        }
                        v576 = NativeSupport.raw(a1, 3, Object.class, 0, v564);
                        v576[0] = v545;
                        v576[1] = "\u00e7";
                        v576[2] = v574;
                        // label LABEL_582:
                        v582 = NativeSupport.exceptionOccurred();
                        // label LABEL_601:
                        if ((v582 instanceof Pl) == 0) {
                            // goto LABEL_657;
                        }
                        // goto LABEL_603;
                        v634 = NewGlobalRef(v737);
                        v737 = sub_46EF4360ED20(a1, 4076, v634);
                    }
                    v547 = env;
                    v636 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v636[0] = v582;
                    v642 = Long.valueOf();
                    v636[1] = v642;
                    v643 = Long.valueOf();
                    v636[2] = v643;
                    v647 = InternalUtil.invokeSpread();
                    if (v647 != 0) {
                        Throw();
                    } else {
                        v668 = env;
                        if (NullPointerException.class == 0) {
                            v592 = NativeSupport.raw(a1);
                            // goto LABEL_683;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_674;
                    // goto LABEL_647;
                }
                // goto LABEL_318;
                // goto LABEL_173;
            }
            v241 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_173;
            // goto LABEL_316;
            // goto LABEL_257;
        }
        // label LABEL_319:
        if (String.class == 0) {
            // goto LABEL_349;
        }
        if (self.equals == 0) {
            // goto LABEL_349;
        }
        if (arg0[0] == 0) {
            v339 = env;
            if (NullPointerException.class == 0) {
                v340 = NativeSupport.raw(a1);
                // label LABEL_350:
                v189 = env;
                if (Pl.class == 0) {
                    // goto LABEL_729;
                }
                if ((NativeSupport.raw(a1, v340, Pl.class)) == 0) {
                    // goto LABEL_730;
                }
                if (((int)(NativeSupport.raw(4087, v737))) != 0) {
                    // label LABEL_353:
                    v344 = env;
                    v345 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v345[0] = v340;
                    v351 = Long.valueOf();
                    v345[1] = v351;
                    v352 = Long.valueOf();
                    v345[2] = v352;
                    v356 = InternalUtil.invokeSpread();
                    if (v356 != 0) {
                        Throw();
                    } else {
                        v541 = env;
                        if (NullPointerException.class == 0) {
                            v359 = NativeSupport.raw(a1);
                            // goto LABEL_397;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_369;
                    // goto LABEL_396;
                }
                // label LABEL_369:
                v359 = NativeSupport.exceptionOccurred();
                // label LABEL_397:
                v189 = env;
                if (Pl.class == 0) {
                    // goto LABEL_729;
                }
                if ((NativeSupport.raw(a1, v359, Pl.class)) == 0) {
                    // goto LABEL_730;
                }
                // label LABEL_400:
                if (((int)(NativeSupport.raw(4090, v737))) == 0) {
                    v410 = Object.lookup();
                    return false;
                    v412 = new Class[3];
                    v412[0] = MethodHandles.Lookup.class;
                    v412[1] = String.class;
                    v412[2] = MethodType.class;
                    v419 = MethodType.methodType();
                    return false;
                    v410.findStatic();
                    return false;
                    v424 = new Class[3];
                    v424[0] = Object.class;
                    v424[1] = Long.TYPE;
                    v424[2] = Long.TYPE;
                    v433 = MethodType.methodType();
                    v435 = new Object[3];
                    v435[0] = v410;
                    v435[1] = "\u00e7";
                    v435[2] = v433;
                    v737 = InternalUtil.invokeMethodHandle();
                    v737 = InternalUtil.spreadOf();
                    v441 = NewGlobalRef(v737);
                    v737 = sub_46EF4360ED20(a1, 4090, v441);
                }
                v398 = new Object[3];
                v398[0] = v359;
                v403 = Long.valueOf();
                v398[1] = v403;
                v404 = Long.valueOf();
                v398[2] = v404;
                v408 = InternalUtil.invokeSpread();
                // goto LABEL_410;
                v344 = env;
                if (Class.class == 0) {
                    // goto LABEL_396;
                }
                v361 = NativeSupport.raw(a1, 3, Class.class, 0);
                v344 = env;
                // label LABEL_396:
                v359 = NativeSupport.raw(a1);
                // goto LABEL_397;
                NativeSupport.raw(a1, v361, 2, v364);
                if (methodType == 0) {
                    // goto LABEL_369;
                }
                v368 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
                // goto LABEL_369;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_369;
                }
                v370 = env;
                if (self.findStatic == 0) {
                    v359 = NativeSupport.raw(a1);
                    // goto LABEL_397;
                }
                v725 = NativeSupport.raw(a1, "c");
                v358.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
                if (Pl.class == 0) {
                    // goto LABEL_632;
                }
                v375 = env;
                v376 = NativeSupport.raw(a1, 3, Class.class, 0, v725, v368, MethodHandles.Lookup.class, v737);
                v375 = env;
                NativeSupport.raw(a1, v376, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_395;
                }
                v381 = env;
                if (Long.TYPE == 0) {
                    v394 = NativeSupport.raw(a1);
                    // goto LABEL_594;
                }
                v383 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v376[1] = v383;
                v376[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_395;
                }
                v386 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_395;
                }
                v375 = env;
                v388 = NativeSupport.raw(a1, 3, Object.class, 0, v376);
                v388[0] = v358;
                v388[1] = "\u00e7";
                v388[2] = v386;
                v737 = InternalUtil.invokeMethodHandle();
                v737 = InternalUtil.spreadOf();
                v591 = NewGlobalRef(v737);
                v737 = sub_46EF4360ED20(a1, 4087, v591);
                // goto LABEL_353;
                // label LABEL_395:
                v394 = NativeSupport.exceptionOccurred();
                // label LABEL_594:
                if ((v394 instanceof Pl) == 0) {
                    // goto LABEL_657;
                }
                // goto LABEL_400;
                v394 = NativeSupport.raw(a1);
                // goto LABEL_594;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_349:
            v340 = NativeSupport.exceptionOccurred();
            // goto LABEL_350;
        }
        v738 = v394.equals(0x25BA37DE49DD6867);
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        if (v38 == 0) {
            // label LABEL_477:
            if (((int)v738) != 0) {
                return false;
            }
            // goto LABEL_479;
        }
        if (((int)self) != 0) {
            return false;
        }
        if (v26 > 0) {
            if (Object.class == 0) {
                // goto LABEL_333;
            }
            // goto LABEL_333;
            if (Long.class == 0) {
                // goto LABEL_333;
            }
            if (Long.class == 0) {
                // goto LABEL_333;
            }
            v321 = env;
            if (Long.valueOf == 0) {
                v323 = NativeSupport.raw(a1);
                // goto LABEL_334;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            v322 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v26 ^ 0x292C0E25EE2F[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            if (Pl.class == 0) {
                // goto LABEL_545;
            }
            Pl.class[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            if (xm.class == 0) {
                // goto LABEL_333;
            }
            if (self.H == 0) {
                // goto LABEL_333;
            }
            if (self == 0) {
                // label LABEL_545:
                v539 = env;
                if (NullPointerException.class == 0) {
                    v323 = NativeSupport.raw(a1);
                    // goto LABEL_334;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_333;
            }
            v738 = self.H(Pl.class);
            if (NativeSupport.hasException()) {
                // label LABEL_333:
                v323 = NativeSupport.exceptionOccurred();
                // label LABEL_334:
                v189 = env;
                if (Pl.class == 0) {
                    // goto LABEL_729;
                }
                if ((NativeSupport.raw(a1, v323, Pl.class)) == 0) {
                    // goto LABEL_730;
                }
                if (((int)(NativeSupport.raw(4093, v737))) == 0) {
                    v443 = Object.lookup();
                    return false;
                    v445 = new Class[3];
                    v445[0] = MethodHandles.Lookup.class;
                    v445[1] = String.class;
                    v445[2] = MethodType.class;
                    v452 = MethodType.methodType();
                    return false;
                    v443.findStatic();
                    return false;
                    v457 = new Class[3];
                    v457[0] = Object.class;
                    v457[1] = Long.TYPE;
                    v457[2] = Long.TYPE;
                    v466 = MethodType.methodType();
                    v468 = new Object[3];
                    v468[0] = v443;
                    v468[1] = "\u00e7";
                    v468[2] = v466;
                    v737 = InternalUtil.invokeMethodHandle();
                    v737 = InternalUtil.spreadOf();
                    v474 = NewGlobalRef(v737);
                    v737 = sub_46EF4360ED20(a1, 4093, v474);
                }
                v327 = new Object[3];
                v327[0] = v323;
                v332 = Long.valueOf();
                v327[1] = v332;
                v333 = Long.valueOf();
                v327[2] = v333;
                v337 = InternalUtil.invokeSpread();
                // goto LABEL_410;
            }
            // goto LABEL_477;
        }
        // label LABEL_479:
        if (Object.class == 0) {
            // goto LABEL_486;
        }
        // goto LABEL_486;
        if (Long.class == 0) {
            // goto LABEL_486;
        }
        if (Long.class == 0) {
            // goto LABEL_486;
        }
        v482 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_486;
            }
            v483 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v738[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_486;
            }
            if (arg0[0] != 0) {
                arg0[0][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_486;
                }
                if (xm.class == 0) {
                    // goto LABEL_486;
                }
                if (self.s == 0) {
                    // goto LABEL_486;
                }
                if (v337 != 0) {
                    v738 = v337.s(arg0[0]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_486;
                    }
                    if (String.class == 0) {
                        // goto LABEL_486;
                    }
                    if (self.equals == 0) {
                        // goto LABEL_486;
                    }
                    if (v738 != 0) {
                        v738 = v738.equals(Pl.class);
                        return false;
                        // goto LABEL_486;
                    }
                }
            }
            v537 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_486:
            v484 = NativeSupport.exceptionOccurred();
            // goto LABEL_487;
            v484 = NativeSupport.raw(a1);
        } else {
            v484 = NativeSupport.raw(a1);
        }
        // label LABEL_487:
        v189 = env;
        if (Pl.class == 0) {
            // goto LABEL_729;
        }
        if ((NativeSupport.raw(a1, v484, Pl.class)) == 0) {
            // goto LABEL_730;
        }
        if (((int)(NativeSupport.raw(4095, v737))) == 0) {
            v500 = Object.lookup();
            return false;
            v502 = new Class[3];
            v502[0] = MethodHandles.Lookup.class;
            v502[1] = String.class;
            v502[2] = MethodType.class;
            v509 = MethodType.methodType();
            return false;
            v500.findStatic();
            return false;
            v514 = new Class[3];
            v514[0] = Object.class;
            v514[1] = Long.TYPE;
            v514[2] = Long.TYPE;
            v523 = MethodType.methodType();
            v525 = new Object[3];
            v525[0] = v500;
            v525[1] = "\u00e7";
            v525[2] = v523;
            v737 = InternalUtil.invokeMethodHandle();
            v737 = InternalUtil.spreadOf();
            v531 = NewGlobalRef(v737);
            v737 = sub_46EF4360ED20(a1, 4095, v531);
        }
        v488 = new Object[3];
        v488[0] = v484;
        v493 = Long.valueOf();
        v488[1] = v493;
        v494 = Long.valueOf();
        v488[2] = v494;
        v498 = InternalUtil.invokeSpread();
        if (v498 != 0) {
            // goto LABEL_271;
        }
        // label LABEL_274:
    }

    // native EA: 0x46ef429828b0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String k(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v41;
            long v45;
            long v49;
            long v53;
            long v58;
            long v62;
            long v66;
            long v70;
            long v75;
            long v77;
            long v80;
            long v86;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v109;
            long v111;
            long v114;
            long v119;
            long v125;
            long v135;
            long v137;
            long v143;
            long v144;
            long v146;
            long v148;
            long v150;
            long v155;
            long v156;
            long v160;
            long v163;
            long v165;
            long v172;
            long v177;
            long v186;
            long v188;
            long v194;
            long v195;
            long v203;
            long v205;
            long v208;
            long v213;
            long v223;
            long v230;
            long v232;
            long v238;
            long v246;
            long v247;
            long v249;
            int v253;
            int v256;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v275;
            long v276;

        v268 = 1;
        if (arg0 == 0) {
            // goto LABEL_265;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_266;
        }
        if (String.class == 0) {
            // goto LABEL_268;
        }
        if ((arg0[1] instanceof String) == 0) {
            // label LABEL_83:
            // goto LABEL_266;
        }
        v268 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_83;
        }
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        if (self.longValue == 0) {
            // goto LABEL_268;
        }
        if (arg0[0] == 0) {
            // goto LABEL_265;
        }
        v267 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (xm.class == 0) {
            // goto LABEL_268;
        }
        if (xm.a == 0) {
            // goto LABEL_268;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v20 = xm.a ^ v267;
        if (((int)(NativeSupport.raw(3998, v264))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            if (lookup == 0) {
                // goto LABEL_268;
            }
            v75 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            if (Class.class == 0) {
                // goto LABEL_268;
            }
            v77 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_268;
            }
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_268;
            }
            v77[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v77[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_268;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_268;
            }
            if (self.findStatic == 0) {
                // goto LABEL_268;
            }
            v265 = v75.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            if (Class.class == 0) {
                // goto LABEL_268;
            }
            v89 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_268;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_268;
            }
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v98 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            v100 = new Object[3];
            v100[0] = v75;
            v100[1] = "\u00e7";
            v100[2] = v98;
            if (InternalUtil.class == 0) {
                // goto LABEL_268;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_268;
            }
            v264 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_268;
            }
            v264 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v106 = NewGlobalRef(v264);
            v264 = sub_46EF4360ED20(a1, 3998, v106);
        }
        if (Object.class == 0) {
            // goto LABEL_268;
        }
        v22 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_268;
        }
        v27 = Long.valueOf();
        v22[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_268;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_268;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (v32 == 0) {
            // label LABEL_40:
            v267 = 15444;
            v268 = v20 ^ 0x44FB50E5A225BE34;
            if (((int)(NativeSupport.raw(4002, v264))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_268;
                }
                if (lookup == 0) {
                    // goto LABEL_268;
                }
                v109 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                // goto LABEL_268;
                if (Class.class == 0) {
                    // goto LABEL_268;
                }
                v111 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_268;
                }
                v114 = env;
                NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
                if (String.class == 0) {
                    // goto LABEL_268;
                }
                v111[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_268;
                }
                v111[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_268;
                }
                v119 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (xm.class == 0) {
                    // goto LABEL_268;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_268;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_268;
                }
                v270 = v109.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                // goto LABEL_268;
                if (Class.class == 0) {
                    // goto LABEL_268;
                }
                v125 = new Class[2];
                if (Integer.class == 0) {
                    // goto LABEL_268;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_268;
                }
                v125[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_268;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_268;
                }
                v125[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_268;
                }
                v135 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (Object.class == 0) {
                    // goto LABEL_268;
                }
                v137 = new Object[3];
                v137[0] = v109;
                v137[1] = "n";
                v137[2] = v135;
                if (InternalUtil.class == 0) {
                    // goto LABEL_268;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_268;
                }
                v264 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_268;
                }
                v264 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                v143 = NewGlobalRef(v264);
                v264 = sub_46EF4360ED20(a1, 4002, v143);
            }
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            v41 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_268;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_268;
            }
            v45 = Integer.valueOf();
            v41[0] = v45;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (Long.class == 0) {
                // goto LABEL_268;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_268;
            }
            v49 = Long.valueOf();
            v41[1] = v49;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_268;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_268;
            }
            v53 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (String.class == 0) {
                // goto LABEL_268;
            }
            if (self.indexOf == 0) {
                // goto LABEL_268;
            }
            if (arg0[1] == 0) {
                // goto LABEL_265;
            }
            v266 = arg0[1].indexOf(v53);
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (v32 == 0) {
                // goto LABEL_195;
            }
            if (((int)v266) < 0) {
                // goto LABEL_63;
            }
            v268 = 3;
            v267 = v266 + 3;
            if (String.class == 0) {
                // goto LABEL_268;
            }
            if (self.substring == 0) {
                // goto LABEL_268;
            }
            if (arg0[1] != 0) {
                v266 = arg0[1].substring(v267);
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
                // label LABEL_63:
                v267 = 24944;
                v268 = v20 ^ 0x37E08D48EEAE9B96;
                if (((int)(NativeSupport.raw(4004, v264))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_268;
                    }
                    if (lookup == 0) {
                        // goto LABEL_268;
                    }
                    v203 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    // goto LABEL_268;
                    if (Class.class == 0) {
                        // goto LABEL_268;
                    }
                    v205 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_268;
                    }
                    v208 = env;
                    NativeSupport.raw(a1, v205, 0, MethodHandles.Lookup.class);
                    if (String.class == 0) {
                        // goto LABEL_268;
                    }
                    v205[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_268;
                    }
                    v205[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_268;
                    }
                    v213 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (xm.class == 0) {
                        // goto LABEL_268;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_268;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_268;
                    }
                    v270 = v203.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_268;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_268;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_268;
                    }
                    v223 = new Class[2];
                    v223[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_268;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_268;
                    }
                    v223[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_268;
                    }
                    v230 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_268;
                    }
                    v232 = new Object[3];
                    v232[0] = v203;
                    v232[1] = "l";
                    v232[2] = v230;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_268;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_268;
                    }
                    v264 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_268;
                    }
                    v264 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    v238 = NewGlobalRef(v264);
                    v264 = sub_46EF4360ED20(a1, 4004, v238);
                }
                v58 = new Object[2];
                v62 = Integer.valueOf();
                v58[0] = v62;
                v66 = Long.valueOf();
                v58[1] = v66;
                v70 = InternalUtil.invokeSpread();
                v267 = v70.intValue();
                if (v266 != 0) {
                    v266 = v266.indexOf(v267);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    // label LABEL_195:
                    v265 = -(v20 != 0);
                    if (v20 < 0) {
                    } else {
                        if (v32 != 0) {
                            if (v266 < 0) {
                                // label LABEL_235:
                                // label LABEL_236:
                                while (1) {
                                    if (((int)(NativeSupport.raw(4006, v275))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v247 = NativeSupport.newString(&46);
                                        if (String.class == 0) {
                                            // goto LABEL_268;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_268;
                                        }
                                        v275 = v247.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_268;
                                        }
                                        v249 = NewGlobalRef(v275);
                                        v246 = sub_46EF4360ED20(a1, 4006, v249);
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_268;
                                    }
                                    if (self.endsWith == 0) {
                                        // goto LABEL_268;
                                    }
                                    if (v266 == 0) {
                                        // goto LABEL_265;
                                    }
                                    v266 = v266.endsWith(v246);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_268;
                                    }
                                    // label LABEL_248:
                                    if (v266 != 0) {
                                    } else {
                                        if (v20 >= 0) {
                                        }
                                        v266 = v265;
                                        if (v265 < 0) {
                                            // label LABEL_273:
                                            if (0 != 0) {
                                                // goto LABEL_114;
                                            }
                                            return null;
                                        }
                                        if (0 >= 0xFF) {
                                            // goto LABEL_257;
                                        }
                                        v253 = 0 + 1;
                                    }
                                    // label LABEL_257:
                                    if (v32 == 0) {
                                        // goto LABEL_273;
                                    }
                                    v267 = 0;
                                    v268 = sub_46EF4360F510(a1, v266);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_268;
                                    }
                                    v269 = 1;
                                    v268 = v268 - 1;
                                    if (String.class == 0) {
                                        // goto LABEL_268;
                                    }
                                    if (self.substring == 0) {
                                        // goto LABEL_268;
                                    }
                                    if (v266 == 0) {
                                        // goto LABEL_265;
                                    }
                                    v266 = v266.substring(v267);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_268;
                                    }
                                    v256 = v253 + 1;
                                    if ((v253 + 1) < 0x100) {
                                        // goto LABEL_236;
                                    }
                                }
                            }
                            v267 = 0;
                            v268 = v266;
                            if (String.class == 0) {
                                // goto LABEL_268;
                            }
                            if (self.substring == 0) {
                                // goto LABEL_268;
                            }
                            if (v266 != 0) {
                                v266 = v266.substring(v267);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_268;
                                }
                                // goto LABEL_235;
                            }
                            // goto LABEL_265;
                        }
                    }
                    // goto LABEL_248;
                }
                // label LABEL_265:
                // label LABEL_266:
                if (NullPointerException.class == 0) {
                    // goto LABEL_268;
                }
                // goto LABEL_267;
                // label LABEL_268:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return null;
            }
            // label LABEL_161:
            if (NullPointerException.class == 0) {
                // goto LABEL_268;
            }
            // label LABEL_267:
            // goto LABEL_268;
        }
        if (arg0[1] != 0) {
            if (String.class == 0) {
                // goto LABEL_268;
            }
            if (self.trim == 0) {
                // goto LABEL_268;
            }
            if (v266 == 0) {
                // goto LABEL_161;
            }
            v266 = v266.trim();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (Locale.class == 0) {
                // goto LABEL_268;
            }
            if (Locale.ROOT == 0) {
                // goto LABEL_268;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (String.class == 0) {
                // goto LABEL_268;
            }
            if (self.toLowerCase == 0) {
                // goto LABEL_268;
            }
            if (v266 == 0) {
                // goto LABEL_161;
            }
            v266 = v266.toLowerCase(&Locale.ROOT);
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_40;
        }
        if (((int)(NativeSupport.raw(4000, v276))) != 0) {
        } else {
            v144 = NativeSupport.newString(0);
            v146 = NativeSupport.exceptionOccurred();
            v148 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v146, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(4001, v264))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_268;
                        }
                        if (lookup == 0) {
                            // goto LABEL_268;
                        }
                        v163 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_268;
                        }
                        // goto LABEL_268;
                        if (Class.class == 0) {
                            // goto LABEL_268;
                        }
                        v165 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_268;
                        }
                        v165[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_268;
                        }
                        v165[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_268;
                        }
                        v165[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_268;
                        }
                        v172 = MethodType.methodType();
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
                        v163.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_268;
                        }
                        // goto LABEL_268;
                        if (Class.class == 0) {
                            // goto LABEL_268;
                        }
                        v177 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_268;
                        }
                        v177[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_268;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_268;
                        }
                        v177[1] = Long.TYPE;
                        v177[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_268;
                        }
                        v186 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_268;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_268;
                        }
                        v188 = new Object[3];
                        v188[0] = v163;
                        v188[1] = "\u00e7";
                        v188[2] = v186;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_268;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_268;
                        }
                        v264 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_268;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_268;
                        }
                        v264 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_268;
                        }
                        v194 = NewGlobalRef(v264);
                        v264 = sub_46EF4360ED20(a1, 4001, v194);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_268;
                    }
                    v150 = new Object[3];
                    v150[0] = v146;
                    if (Long.class == 0) {
                        // goto LABEL_268;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_268;
                    }
                    v155 = Long.valueOf();
                    v150[1] = v155;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    v156 = Long.valueOf();
                    v150[2] = v156;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_268;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_268;
                    }
                    v160 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_268;
                    }
                    if (v160 != 0) {
                        Throw();
                        // goto LABEL_268;
                    }
                    // goto LABEL_161;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v146);
            // goto LABEL_268;
            v195 = NewGlobalRef(v276);
            v276 = sub_46EF4360ED20(a1, 4000, v195);
        }
        if (0 != 0) {
            // label LABEL_114:
            PopLocalFrame();
        }
    }

    // native EA: 0x46ef42985a70  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String s(Object[] arg0) {
            byte v12;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            boolean v36;
            long v38;
            long v42;
            long v46;
            long v50;
            long v57;
            long v59;
            long v66;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v90;
            long v94;
            long v98;
            long v102;
            long v106;
            long v108;
            long v110;
            long v112;
            long v115;
            long v120;
            long v130;
            long v132;
            long v139;
            long v141;
            long v147;
            long v149;
            long v150;
            long v153;
            long v155;
            long v160;
            long v161;
            long v165;
            long v166;
            long v169;
            long v171;
            long v178;
            long v183;
            long v192;
            long v194;
            long v200;
            long v202;
            long v204;
            long v211;
            long v222;
            long v229;
            long v231;
            long v237;
            long v240;
            long v241;
            long v245;
            long v249;
            long v253;
            long v258;
            long v259;
            long v261;
            long v267;
            long v269;
            long v275;
            long v278;
            long v283;
            long v285;
            long v287;
            long v293;
            long v297;
            long v302;
            long v303;
            long v307;
            long v309;
            long v311;
            long v318;
            long v323;
            long v332;
            long v334;
            long v340;
            long v342;
            long v343;
            long v348;
            long v350;
            long v357;
            long v362;
            long v371;
            long v373;
            long v379;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v396;
            long v397;
            long v399;

        v393 = 0;
        if (arg0 == 0) {
            // goto LABEL_287;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_288;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_8:
            // goto LABEL_288;
        }
        v393 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_287;
        }
        v392 = arg0[1].longValue();
        v19 = xm.a ^ v392;
        if (((int)(NativeSupport.raw(4008, v390))) == 0) {
            v57 = Object.lookup();
            return null;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            v396 = v57.findStatic();
            return null;
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v57;
            v82[1] = "\u00e7";
            v82[2] = v80;
            v390 = InternalUtil.invokeMethodHandle();
            v390 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v390);
            v390 = sub_46EF4360ED20(a1, 4008, v88);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 == 0) {
            // goto LABEL_87;
        }
        if (((int)(NativeSupport.raw(4009, v399))) != 0) {
        } else {
            __rdtsc();
            v106 = NativeSupport.newString(&91);
            if (String.class == 0) {
                // goto LABEL_143;
            }
            if (self.intern == 0) {
                // goto LABEL_143;
            }
            v399 = v106.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v108 = NewGlobalRef(v399);
            v34 = sub_46EF4360ED20(a1, 4009, v108);
        }
        // label LABEL_143:
        v150 = NativeSupport.exceptionOccurred();
        // label LABEL_144:
        v153 = env;
        if (Pl.class == 0) {
            // goto LABEL_328;
        }
        if ((NativeSupport.raw(a1, v150, Pl.class)) == 0) {
            // goto LABEL_329;
        }
        if (((int)(NativeSupport.raw(4010, v390))) == 0) {
            v169 = Object.lookup();
            return null;
            v171 = new Class[3];
            v171[0] = MethodHandles.Lookup.class;
            v171[1] = String.class;
            v171[2] = MethodType.class;
            v178 = MethodType.methodType();
            return null;
            v169.findStatic();
            return null;
            v183 = new Class[3];
            v183[0] = Object.class;
            v183[1] = Long.TYPE;
            v183[2] = Long.TYPE;
            v192 = MethodType.methodType();
            v194 = new Object[3];
            v194[0] = v169;
            v194[1] = "\u00e7";
            v194[2] = v192;
            v390 = InternalUtil.invokeMethodHandle();
            v390 = InternalUtil.spreadOf();
            v200 = NewGlobalRef(v390);
            v390 = sub_46EF4360ED20(a1, 4010, v200);
        }
        v155 = new Object[3];
        v155[0] = v150;
        // goto LABEL_149;
        return null;
        if (v150 == 0) {
            v149 = env;
            if (NullPointerException.class == 0) {
                v150 = NativeSupport.raw(a1);
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_143;
        }
        v391 = v150.method(&0x796B220F9A5A34B6);
        if (NativeSupport.hasException()) {
            // goto LABEL_143;
        }
        v36 = ((int)v391) == 0;
        if (v36) {
            // label LABEL_87:
            v392 = 2991;
            v393 = v19 ^ 0xCD26FAF7C648889;
            if (((int)(NativeSupport.raw(4013, v390))) == 0) {
                v110 = Object.lookup();
                return null;
                v112 = new Class[3];
                v115 = env;
                NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
                v112[1] = String.class;
                v112[2] = MethodType.class;
                v120 = MethodType.methodType();
                v110.findStatic();
                v130 = new Class[2];
                v132 = env;
                NativeSupport.raw(a1, v130, 0, Integer.TYPE);
                v130[1] = Long.TYPE;
                v139 = MethodType.methodType();
                v141 = new Object[3];
                v141[0] = v110;
                v141[1] = "l";
                v141[2] = v139;
                v390 = InternalUtil.invokeMethodHandle();
                v390 = InternalUtil.spreadOf();
                v147 = NewGlobalRef(v390);
                v390 = sub_46EF4360ED20(a1, 4013, v147);
            }
            v90 = new Object[2];
            v94 = Integer.valueOf();
            v90[0] = v94;
            v98 = Long.valueOf();
            v90[1] = v98;
            v102 = InternalUtil.invokeSpread();
            v392 = v102.intValue();
            if (arg0[0] != 0) {
                v391 = arg0[0].indexOf(v392);
                if (((v19 > 0) && (v32 != 0)) && (((int)v391) < 0)) {
                    return null;
                }
                v393 = 2991;
                v394 = v19 ^ 0xCD26FAF7C648889;
                if (((int)(NativeSupport.raw(4015, v390))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_247;
                    }
                    if (lookup == 0) {
                        // goto LABEL_247;
                    }
                    v258 = Object.lookup();
                    // goto LABEL_247;
                    v240 = env;
                    if (Class.class == 0) {
                        // goto LABEL_273;
                    }
                    v261 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v240 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_273;
                    }
                    NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
                    v240 = env;
                    if (String.class == 0) {
                        // goto LABEL_273;
                    }
                    NativeSupport.raw(a1, v261, 1, String.class);
                    v240 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_273;
                    }
                    NativeSupport.raw(a1, v261, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_247;
                    }
                    v267 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_247;
                    }
                    // goto LABEL_247;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_247;
                    }
                    v269 = env;
                    if (self.findStatic == 0) {
                        v259 = NativeSupport.raw(a1);
                        // goto LABEL_274;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v258.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_247;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_247;
                    }
                    v275 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_363;
                    }
                    v397 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v240 = env;
                    if (Class.class == 0) {
                        // goto LABEL_273;
                    }
                    v278 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v278[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // label LABEL_247:
                        v259 = NativeSupport.exceptionOccurred();
                        // label LABEL_274:
                        v153 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_328;
                        }
                        if ((NativeSupport.raw(a1, v259, Pl.class)) == 0) {
                            // goto LABEL_329;
                        }
                        if (((int)(NativeSupport.raw(4016, v390))) == 0) {
                            v309 = Object.lookup();
                            return null;
                            v311 = new Class[3];
                            v311[0] = MethodHandles.Lookup.class;
                            v311[1] = String.class;
                            v311[2] = MethodType.class;
                            v318 = MethodType.methodType();
                            return null;
                            v309.findStatic();
                            return null;
                            v323 = new Class[3];
                            v323[0] = Object.class;
                            v323[1] = Long.TYPE;
                            v323[2] = Long.TYPE;
                            v332 = MethodType.methodType();
                            v334 = new Object[3];
                            v334[0] = v309;
                            v334[1] = "\u00e7";
                            v334[2] = v332;
                            v390 = InternalUtil.invokeMethodHandle();
                            v390 = InternalUtil.spreadOf();
                            v340 = NewGlobalRef(v390);
                            v390 = sub_46EF4360ED20(a1, 4016, v340);
                        }
                        v297 = new Object[3];
                        v297[0] = v259;
                        v302 = Long.valueOf();
                        v297[1] = v302;
                        v303 = Long.valueOf();
                        v297[2] = v303;
                        v307 = InternalUtil.invokeSpread();
                        if (v307 != 0) {
                            // label LABEL_157:
                            v166 = env;
                            // label LABEL_330:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // goto LABEL_287;
                    }
                    v275 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_363:
                        v259 = NativeSupport.raw(a1);
                        // goto LABEL_274;
                    }
                    v283 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v278[1] = v283;
                    if (MethodType.class == 0) {
                        // goto LABEL_247;
                    }
                    v285 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_247;
                    }
                    v240 = env;
                    if (Object.class == 0) {
                        // label LABEL_273:
                        v259 = NativeSupport.raw(a1);
                        // goto LABEL_274;
                    }
                    v287 = NativeSupport.raw(a1, 3, Object.class, 0, v278, v267);
                    v287[0] = v258;
                    v287[1] = "l";
                    v287[2] = v285;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_247;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_247;
                    }
                    v390 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_247;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_247;
                    }
                    v390 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_247;
                    }
                    v293 = NewGlobalRef(v390);
                    v390 = sub_46EF4360ED20(a1, 4015, v293);
                }
                v240 = env;
                v241 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_247;
                }
                if (Integer.class == 0) {
                    // goto LABEL_247;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_247;
                }
                v245 = Integer.valueOf();
                v241[0] = v245;
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                if (Long.class == 0) {
                    // goto LABEL_247;
                }
                if (Long.class == 0) {
                    // goto LABEL_247;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_247;
                }
                v249 = Long.valueOf();
                v241[1] = v249;
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_247;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_247;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_247;
                }
                v253 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                if (Integer.class == 0) {
                    // goto LABEL_247;
                }
                if (self.intValue == 0) {
                    // goto LABEL_247;
                }
                v393 = v253.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
                if (String.class == 0) {
                    // goto LABEL_247;
                }
                if (self.lastIndexOf == 0) {
                    // goto LABEL_247;
                }
                if (0x796B220F9A5A34B6 != 0) {
                    v392 = 0x796B220F9A5A34B6.lastIndexOf(v393);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_247;
                    }
                    if (((int)v307) != ((int)v392)) {
                        return null;
                    }
                    v392 = 0;
                    v393 = v391;
                    if (self.substring == 0) {
                        // goto LABEL_247;
                    }
                    if (arg0[0] != 0) {
                        v391 = arg0[0].substring(v392);
                        return null;
                        // goto LABEL_247;
                    }
                }
                v275 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_247;
                // goto LABEL_363;
                // goto LABEL_273;
            }
            // label LABEL_287:
            // label LABEL_288:
            // goto LABEL_289;
        }
        v392 = 2634;
        v393 = v19 ^ 0x226B6C3395CE8964;
        if (((int)(NativeSupport.raw(4011, v390))) == 0) {
            v202 = Object.lookup();
            return null;
            v204 = new Class[3];
            v204[0] = MethodHandles.Lookup.class;
            v204[1] = String.class;
            v204[2] = MethodType.class;
            v211 = MethodType.methodType();
            return null;
            v202.findStatic();
            v222 = new Class[2];
            v222[0] = Integer.TYPE;
            v222[1] = Long.TYPE;
            v229 = MethodType.methodType();
            v231 = new Object[3];
            v231[0] = v202;
            v231[1] = "l";
            v231[2] = v229;
            v390 = InternalUtil.invokeMethodHandle();
            v390 = InternalUtil.spreadOf();
            v237 = NewGlobalRef(v390);
            v390 = sub_46EF4360ED20(a1, 4011, v237);
        }
        v38 = new Object[2];
        v42 = Integer.valueOf();
        v38[0] = v42;
        v46 = Long.valueOf();
        v38[1] = v46;
        v50 = InternalUtil.invokeSpread();
        v392 = v50.intValue();
        if (v391 == 0) {
            // goto LABEL_216;
        }
        v391 = v391.indexOf(v392);
        if (((int)v391) >= 0) {
            v392 = 1;
            v393 = v391;
            if (arg0[0] != 0) {
                v391 = arg0[0].substring(v392);
                return null;
            } else {
                v342 = env;
                if (NullPointerException.class == 0) {
                    v343 = NativeSupport.raw(a1);
                    // label LABEL_322:
                    v153 = env;
                    if ((NativeSupport.raw(a1, v343, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(4012, v390))) != 0) {
                            // label LABEL_325:
                            v155 = new Object[3];
                            v155[0] = v343;
                            // label LABEL_149:
                            v160 = Long.valueOf();
                            v155[1] = v160;
                            v161 = Long.valueOf();
                            v155[2] = v161;
                            v165 = InternalUtil.invokeSpread();
                            if (v165 != 0) {
                                // goto LABEL_157;
                            }
                            // label LABEL_216:
                            // label LABEL_289:
                            return null;
                        }
                        v348 = Object.lookup();
                        v350 = new Class[3];
                        v350[0] = MethodHandles.Lookup.class;
                        v350[1] = String.class;
                        v350[2] = MethodType.class;
                        v357 = MethodType.methodType();
                        v348.findStatic();
                        v362 = new Class[3];
                        v362[0] = Object.class;
                        v362[1] = Long.TYPE;
                        v362[2] = Long.TYPE;
                        v371 = MethodType.methodType();
                        v373 = new Object[3];
                        v373[0] = v348;
                        v373[1] = "\u00e7";
                        v373[2] = v371;
                        v390 = InternalUtil.invokeMethodHandle();
                        v390 = InternalUtil.spreadOf();
                        v379 = NewGlobalRef(v390);
                        v390 = sub_46EF4360ED20(a1, 4012, v379);
                        // goto LABEL_325;
                        return null;
                    }
                    // label LABEL_329:
                    v166 = env;
                    // goto LABEL_330;
                    // label LABEL_328:
                    NativeSupport.raw(a1);
                    // goto LABEL_329;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v343 = NativeSupport.exceptionOccurred();
            // goto LABEL_322;
        }
    }

    // native EA: 0x46ef4298a1a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean H(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            boolean v37;
            long v39;
            long v40;
            long v44;
            long v48;
            long v52;
            long v55;
            long v57;
            long v64;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v87;
            long v89;
            long v93;
            long v97;
            long v101;
            int v105;
            long v107;
            long v108;
            long v112;
            long v113;
            long v116;
            byte v118;
            long v119;
            long v121;
            long v125;
            long v127;
            long v133;
            long v142;
            long v144;
            long v151;
            long v153;
            long v159;
            long v161;
            long v162;
            long v166;
            long v167;
            long v173;
            long v174;
            long v178;
            long v180;
            long v181;
            byte v182;
            long v183;
            long v185;
            long v188;
            long v192;
            long v194;
            long v200;
            long v201;
            long v206;
            long v208;
            long v211;
            long v212;
            long v214;
            long v216;
            long v221;
            long v222;
            long v226;
            long v227;
            long v231;
            long v233;
            long v240;
            long v245;
            long v254;
            long v256;
            long v262;
            long v266;
            long v267;
            long v269;
            long v276;
            long v278;
            long v282;
            long v286;
            long v287;
            long v291;
            long v293;
            long v295;
            long v301;
            long v304;
            long v306;
            long v312;
            long v316;
            long v317;
            long v320;
            long v327;
            long v329;
            long v335;
            long v338;
            long v343;
            long v345;
            long v347;
            long v353;
            long v357;
            long v358;
            long v364;
            long v365;
            long v369;
            long v371;
            long v372;
            long v376;
            long v380;
            long v383;
            long v386;
            long v388;
            long v395;
            long v400;
            long v409;
            long v411;
            long v418;
            long v421;
            long v425;
            long v427;
            long v433;
            long v434;
            long v439;
            long v441;
            long v444;
            long v446;
            long v452;
            long v455;
            long v456;
            long v462;
            long v463;
            long v467;
            long v469;
            long v470;
            long v472;
            long v475;
            long v479;
            long v481;
            long v487;
            long v488;
            long v493;
            long v495;
            long v498;
            long v500;
            long v506;
            long v510;
            long v512;
            long v519;
            long v524;
            long v533;
            long v535;
            long v542;
            long v544;
            long v547;
            long v549;
            long v552;
            long v555;
            long v558;
            long v560;
            long v562;
            long v568;
            long v569;
            long v570;
            long v571;
            long v576;
            long v577;

        v571 = 1;
        if (arg0 == 0) {
            // goto LABEL_217;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_218;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_57:
            // goto LABEL_218;
        }
        if (arg0[1] == 0) {
            // goto LABEL_217;
        }
        v570 = arg0[1].longValue();
        v571 = 0;
        if (arg0 == 0) {
            // goto LABEL_217;
        }
        if ((((int)v571) >= arg0.length) || (((int)v571) < 0)) {
            // goto LABEL_3;
        }
        v570 = arg0[v571];
        if ((v570 instanceof String) == 0) {
            // goto LABEL_57;
        }
        v21 = xm.a ^ v570;
        if (((int)(NativeSupport.raw(4017, v568))) == 0) {
            v55 = Object.lookup();
            return false;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v55.findStatic();
            return false;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "\u00e7";
            v80[2] = v78;
            v568 = InternalUtil.invokeMethodHandle();
            v568 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v568);
            v568 = sub_46EF4360ED20(a1, 4017, v86);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v33 == 0) {
            // goto LABEL_85;
        }
        if (((int)(NativeSupport.raw(4018, v577))) != 0) {
        } else {
            __rdtsc();
            v119 = NativeSupport.newString(&91);
            if (String.class == 0) {
                // goto LABEL_123;
            }
            if (self.intern == 0) {
                // goto LABEL_123;
            }
            v577 = v119.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_123;
            }
            v183 = NewGlobalRef(v577);
            v35 = sub_46EF4360ED20(a1, 4018, v183);
        }
        if (String.class == 0) {
            // goto LABEL_157;
        }
        if (self.startsWith == 0) {
            // goto LABEL_157;
        }
        if (v570 != 0) {
            v569 = v570.startsWith(v35);
            v37 = ((int)v569) == 0;
            if (!v37) {
                v570 = 8368;
                v571 = v21 ^ 0xF9870EA0B1CF568;
                if (((int)(NativeSupport.raw(4020, v568))) != 0) {
                    // label LABEL_37:
                    v39 = env;
                    v40 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Integer.class == 0) {
                        // goto LABEL_253;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_253;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_253;
                    }
                    v44 = Integer.valueOf();
                    v40[0] = v44;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_253;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_253;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_253;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_253;
                    }
                    v48 = Long.valueOf();
                    v40[1] = v48;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_253;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_253;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_253;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_253;
                    }
                    v52 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_253;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_253;
                    }
                    if (String.class == 0) {
                        // goto LABEL_253;
                    }
                    if (self.contains == 0) {
                        // goto LABEL_253;
                    }
                    if (v570 != 0) {
                        v569 = v570.contains(v52);
                        return false;
                        // goto LABEL_253;
                    }
                    v286 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_253;
                    // goto LABEL_306;
                    // label LABEL_280:
                    v267 = NativeSupport.raw(a1);
                    // goto LABEL_281;
                }
                if (Object.class == 0) {
                    // goto LABEL_253;
                }
                if (lookup == 0) {
                    // goto LABEL_253;
                }
                v266 = Object.lookup();
                // goto LABEL_253;
                v39 = env;
                if (Class.class == 0) {
                    // goto LABEL_280;
                }
                v269 = NativeSupport.raw(a1, 3, Class.class, 0);
                v39 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_280;
                }
                NativeSupport.raw(a1, v269, 0, MethodHandles.Lookup.class);
                v39 = env;
                if (String.class == 0) {
                    // goto LABEL_280;
                }
                NativeSupport.raw(a1, v269, 1, String.class);
                v39 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_280;
                }
                NativeSupport.raw(a1, v269, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_253;
                }
                v276 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_253;
                }
                // goto LABEL_253;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_253;
                }
                v278 = env;
                if (self.findStatic == 0) {
                    v267 = NativeSupport.raw(a1);
                    // goto LABEL_281;
                }
                v558 = NativeSupport.raw(a1, "a");
                v266.findStatic();
                // goto LABEL_253;
                v39 = env;
                if (Class.class == 0) {
                    // goto LABEL_280;
                }
                v282 = NativeSupport.raw(a1, 2, Class.class, 0, v558, v276, MethodHandles.Lookup.class, v568);
                v286 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_306;
                }
                v287 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v282[0] = v287;
                v286 = env;
                v291 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v282[1] = v291;
                if (MethodType.class == 0) {
                    // goto LABEL_253;
                }
                v293 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_253;
                }
                v39 = env;
                if (Object.class == 0) {
                    // goto LABEL_280;
                }
                v295 = NativeSupport.raw(a1, 3, Object.class, 0, v282);
                v295[0] = v266;
                v295[1] = "n";
                v295[2] = v293;
                if (InternalUtil.class == 0) {
                    // goto LABEL_253;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_253;
                }
                v568 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_253;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_253;
                }
                v568 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_253;
                }
                v301 = NewGlobalRef(v568);
                v568 = sub_46EF4360ED20(a1, 4020, v301);
                // goto LABEL_37;
                // label LABEL_306:
                v267 = NativeSupport.raw(a1);
                // label LABEL_281:
                v214 = env;
                if ((NativeSupport.raw(a1, v267, Pl.class)) == 0) {
                    // goto LABEL_515;
                }
                // goto LABEL_204;
                // goto LABEL_514;
                // label LABEL_253:
                v267 = NativeSupport.exceptionOccurred();
                // goto LABEL_281;
            }
            // label LABEL_85:
            v570 = 2991;
            v87 = v21 ^ 0xCD232CAEAD9A6FB;
            v571 = v21 ^ 0xCD232CAEAD9A6FB;
            if (((int)(NativeSupport.raw(4022, v568))) == 0) {
                v125 = Object.lookup();
                return false;
                v127 = new Class[3];
                v127[0] = MethodHandles.Lookup.class;
                v127[1] = String.class;
                v127[2] = MethodType.class;
                v133 = MethodType.methodType();
                return false;
                v125.findStatic();
                v142 = new Class[2];
                v144 = env;
                NativeSupport.raw(a1, v142, 0, Integer.TYPE);
                v142[1] = Long.TYPE;
                v151 = MethodType.methodType();
                v153 = new Object[3];
                v153[0] = v125;
                v153[1] = "l";
                v153[2] = v151;
                v568 = InternalUtil.invokeMethodHandle();
                v568 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v568);
                v568 = sub_46EF4360ED20(a1, 4022, v159);
            }
            v89 = new Object[2];
            v93 = Integer.valueOf();
            v89[0] = v93;
            v97 = Long.valueOf();
            v89[1] = v97;
            v101 = InternalUtil.invokeSpread();
            v570 = v101.intValue();
            if (v569 != 0) {
                v569 = v569.indexOf(v570);
                if (((v21 >= 0xAAC47AADCA3A03A0) && (v33 != 0)) && (((int)v569) < 0)) {
                    return false;
                }
                if (v21 < 2) {
                    v105 = -(v21 != 1);
                }
                v571 = v105;
                if ((v21 <= 0) || (, v33 == 0)) {
                    // label LABEL_374:
                    return false;
                    v383 = NativeSupport.exceptionOccurred();
                    v214 = env;
                    if ((NativeSupport.raw(a1, v383, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(4028, v568))) != 0) {
                            // goto LABEL_206;
                        }
                        v386 = Object.lookup();
                        return false;
                        v388 = new Class[3];
                        v388[0] = MethodHandles.Lookup.class;
                        v388[1] = String.class;
                        v388[2] = MethodType.class;
                        v395 = MethodType.methodType();
                        return false;
                        v386.findStatic();
                        return false;
                        v400 = new Class[3];
                        v400[0] = Object.class;
                        v400[1] = Long.TYPE;
                        v400[2] = Long.TYPE;
                        v409 = MethodType.methodType();
                        v411 = new Object[3];
                        v411[0] = v386;
                        v411[1] = "\u00e7";
                        v411[2] = v409;
                        v568 = InternalUtil.invokeMethodHandle();
                        v568 = InternalUtil.spreadOf();
                        v262 = NewGlobalRef(v568);
                        // goto LABEL_249;
                    }
                    // label LABEL_515:
                    v227 = env;
                    // goto LABEL_516;
                    // label LABEL_514:
                    NativeSupport.raw(a1);
                    // goto LABEL_515;
                }
                v571 = 2991;
                if (((int)(NativeSupport.raw(4024, v568))) != 0) {
                    // goto LABEL_111;
                }
                // label LABEL_303:
                v317 = NativeSupport.exceptionOccurred();
                // goto LABEL_333;
                v107 = env;
                v320 = NativeSupport.raw(a1, 3, Class.class, 0);
                v107 = env;
                NativeSupport.raw(a1, v320, 0, MethodHandles.Lookup.class);
                v107 = env;
                NativeSupport.raw(a1, v320, 1, String.class);
                v107 = env;
                NativeSupport.raw(a1, v320, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_303;
                }
                v327 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                // goto LABEL_303;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_303;
                }
                v329 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, aBxes);
                    v576 = v316.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_303;
                    }
                    v335 = env;
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v107 = env;
                    if (Class.class == 0) {
                        // goto LABEL_332;
                    }
                    v338 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v338[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_303;
                    }
                    v335 = env;
                    v343 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v338[1] = v343;
                    if (MethodType.class == 0) {
                        // goto LABEL_303;
                    }
                    v345 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    v107 = env;
                    v347 = NativeSupport.raw(a1, 3, Object.class, 0, v338, v327);
                    v347[0] = v316;
                    v347[1] = "l";
                    v347[2] = v345;
                    v568 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_116;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_116;
                    }
                    v568 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_116;
                    }
                    v353 = NewGlobalRef(v568);
                    v568 = sub_46EF4360ED20(a1, 4024, v353);
                    // label LABEL_111:
                    v107 = env;
                    v108 = NativeSupport.raw(a1, 2, Object.class, 0);
                    v112 = Integer.valueOf();
                    v108[0] = v112;
                    v376 = Long.valueOf();
                    v108[1] = v376;
                    v380 = InternalUtil.invokeSpread();
                    v571 = v380.intValue();
                    if (0x57197F6A0CE71AC4 != 0) {
                        v570 = 0x57197F6A0CE71AC4.lastIndexOf(v571);
                        if (((int)v383) != ((int)v570)) {
                            return false;
                        }
                        v569 = v569;
                        // goto LABEL_374;
                    } else {
                        v544 = env;
                        if (NullPointerException.class == 0) {
                            v113 = NativeSupport.raw(a1);
                            // label LABEL_117:
                            v116 = env;
                            if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                                v118 = v113 instanceof Pl;
                                // label LABEL_435:
                                if (v118 == 0) {
                                    // goto LABEL_515;
                                }
                                // goto LABEL_436;
                            }
                            // label LABEL_335:
                            if (((int)(NativeSupport.raw(4025, v568))) != 0) {
                                // goto LABEL_336;
                            }
                            // label LABEL_354:
                            v372 = NativeSupport.exceptionOccurred();
                            // label LABEL_433:
                            v214 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_514;
                            }
                            v118 = NativeSupport.raw(a1, v372, Pl.class);
                            // goto LABEL_435;
                            v357 = env;
                            if (Class.class == 0) {
                                // goto LABEL_432;
                            }
                            v418 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v357 = env;
                            // label LABEL_432:
                            v372 = NativeSupport.raw(a1);
                            // goto LABEL_433;
                            NativeSupport.raw(a1, v418, 2, v421);
                            if (methodType == 0) {
                                // goto LABEL_354;
                            }
                            v425 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_354;
                            }
                            // goto LABEL_354;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_354;
                            }
                            v427 = env;
                            if (self.findStatic == 0) {
                                v372 = NativeSupport.raw(a1);
                                // goto LABEL_433;
                            }
                            v560 = NativeSupport.raw(a1, "c");
                            v371.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_354;
                            }
                            v433 = env;
                            v434 = NativeSupport.raw(a1, 3, Class.class, 0, v560, v425, MethodHandles.Lookup.class);
                            v433 = env;
                            NativeSupport.raw(a1, v434, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_431;
                            }
                            v439 = env;
                            if (Long.TYPE == 0) {
                                v452 = NativeSupport.raw(a1);
                                // goto LABEL_526;
                            }
                            v441 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v434[1] = v441;
                            v434[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_431;
                            }
                            v444 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_431;
                            }
                            v433 = env;
                            v446 = NativeSupport.raw(a1, 3, Object.class, 0, v434);
                            v446[0] = v371;
                            v446[1] = "\u00e7";
                            v446[2] = v444;
                            v568 = InternalUtil.invokeMethodHandle();
                            v568 = InternalUtil.spreadOf();
                            v547 = NewGlobalRef(v568);
                            v568 = sub_46EF4360ED20(a1, 4025, v547);
                            // label LABEL_336:
                            v357 = env;
                            v358 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v358[0] = v113;
                            v364 = Long.valueOf();
                            v358[1] = v364;
                            v365 = Long.valueOf();
                            v358[2] = v365;
                            v369 = InternalUtil.invokeSpread();
                            if (v369 != 0) {
                                Throw();
                            } else {
                                v542 = env;
                                if (NullPointerException.class == 0) {
                                    v372 = NativeSupport.raw(a1);
                                    // goto LABEL_433;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_354;
                            // goto LABEL_432;
                            // label LABEL_431:
                            v452 = NativeSupport.exceptionOccurred();
                            // label LABEL_526:
                            if ((v452 instanceof Pl) == 0) {
                                // goto LABEL_536;
                            }
                            // label LABEL_437:
                            if (((int)(NativeSupport.raw(4026, v568))) != 0) {
                                // goto LABEL_438;
                            }
                            // label LABEL_454:
                            v470 = NativeSupport.exceptionOccurred();
                            // label LABEL_482:
                            v214 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_514;
                            }
                            if ((NativeSupport.raw(a1, v470, Pl.class)) == 0) {
                                // goto LABEL_515;
                            }
                            // label LABEL_485:
                            if (((int)(NativeSupport.raw(4027, v568))) != 0) {
                                // goto LABEL_206;
                            }
                            v510 = Object.lookup();
                            return false;
                            v512 = new Class[3];
                            v512[0] = MethodHandles.Lookup.class;
                            v512[1] = String.class;
                            v512[2] = MethodType.class;
                            v519 = MethodType.methodType();
                            return false;
                            v510.findStatic();
                            return false;
                            v524 = new Class[3];
                            v524[0] = Object.class;
                            v524[1] = Long.TYPE;
                            v524[2] = Long.TYPE;
                            v533 = MethodType.methodType();
                            v535 = new Object[3];
                            v535[0] = v510;
                            v535[1] = "\u00e7";
                            v535[2] = v533;
                            v568 = InternalUtil.invokeMethodHandle();
                            v568 = InternalUtil.spreadOf();
                            v262 = NewGlobalRef(v568);
                            // goto LABEL_249;
                            v455 = env;
                            if (Class.class == 0) {
                                // goto LABEL_481;
                            }
                            v472 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v455 = env;
                            // label LABEL_481:
                            v470 = NativeSupport.raw(a1);
                            // goto LABEL_482;
                            NativeSupport.raw(a1, v472, 2, v475);
                            if (methodType == 0) {
                                // goto LABEL_454;
                            }
                            v479 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_454;
                            }
                            // goto LABEL_454;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_454;
                            }
                            v481 = env;
                            if (self.findStatic == 0) {
                                v470 = NativeSupport.raw(a1);
                                // goto LABEL_482;
                            }
                            v562 = NativeSupport.raw(a1, "c");
                            v576 = v469.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_454;
                            }
                            v487 = env;
                            v488 = NativeSupport.raw(a1, 3, Class.class, 0, v562, v479, MethodHandles.Lookup.class);
                            v487 = env;
                            NativeSupport.raw(a1, v488, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_479;
                            }
                            v493 = env;
                            if (Long.TYPE == 0) {
                                v506 = NativeSupport.raw(a1);
                                // goto LABEL_534;
                            }
                            v495 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v488[1] = v495;
                            v488[2] = Long.TYPE;
                            // label LABEL_479:
                            // goto LABEL_534;
                            v487 = env;
                            v500 = NativeSupport.raw(a1, 3, Object.class, 0, v488);
                            v500[0] = v469;
                            v500[1] = "\u00e7";
                            v500[2] = v498;
                            v568 = InternalUtil.invokeMethodHandle();
                            v568 = InternalUtil.spreadOf();
                            v552 = NewGlobalRef(v568);
                            v568 = sub_46EF4360ED20(a1, 4026, v552);
                            // label LABEL_438:
                            v455 = env;
                            v456 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v456[0] = v470;
                            v462 = Long.valueOf();
                            v456[1] = v462;
                            v463 = Long.valueOf();
                            v456[2] = v463;
                            v467 = InternalUtil.invokeSpread();
                            if (v467 != 0) {
                                Throw();
                            } else {
                                v549 = env;
                                if (NullPointerException.class == 0) {
                                    v470 = NativeSupport.raw(a1);
                                    // goto LABEL_482;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_454;
                            // goto LABEL_481;
                            // goto LABEL_479;
                            v506 = NativeSupport.raw(a1);
                            // label LABEL_534:
                            if ((v506 instanceof Pl) != 0) {
                                // goto LABEL_485;
                            }
                            // label LABEL_536:
                            v227 = env;
                            // goto LABEL_516;
                            // goto LABEL_480;
                            v452 = NativeSupport.raw(a1);
                            // goto LABEL_526;
                            // label LABEL_480:
                            NativeSupport.exceptionOccurred();
                            // goto LABEL_350;
                            // goto LABEL_349;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_116:
                    v113 = NativeSupport.exceptionOccurred();
                    // goto LABEL_117;
                    // goto LABEL_332;
                    // goto LABEL_303;
                    // goto LABEL_332;
                    v317 = NativeSupport.raw(a1);
                } else {
                    v317 = NativeSupport.raw(a1);
                }
                // label LABEL_333:
                v116 = env;
                if ((NativeSupport.raw(a1, v317, Pl.class)) == 0) {
                    if ((v317 instanceof Pl) == 0) {
                        // goto LABEL_515;
                    }
                    // label LABEL_436:
                    // goto LABEL_437;
                }
                // goto LABEL_335;
                // label LABEL_349:
                NativeSupport.raw(a1);
                // label LABEL_350:
                // goto LABEL_515;
                // label LABEL_332:
                v317 = NativeSupport.raw(a1);
                // goto LABEL_333;
            }
            // label LABEL_217:
            // label LABEL_218:
            return false;
            // label LABEL_123:
            v121 = NativeSupport.exceptionOccurred();
            v116 = env;
            if (Pl.class == 0) {
                // goto LABEL_349;
            }
            if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
                if ((v121 instanceof Pl) == 0) {
                    // goto LABEL_515;
                }
                // goto LABEL_204;
            }
            // goto LABEL_160;
        }
        v161 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_157:
        v162 = NativeSupport.exceptionOccurred();
        // goto LABEL_158;
        v162 = NativeSupport.raw(a1);
        // label LABEL_158:
        v116 = env;
        if (Pl.class == 0) {
            // goto LABEL_349;
        }
        if ((NativeSupport.raw(a1, v162, Pl.class)) == 0) {
            v182 = v162 instanceof Pl;
            // label LABEL_203:
            if (v182 == 0) {
                // goto LABEL_515;
            }
            // label LABEL_204:
            // goto LABEL_205;
        }
        // label LABEL_160:
        if (((int)(NativeSupport.raw(4019, v568))) != 0) {
            // goto LABEL_161;
        }
        // label LABEL_177:
        v181 = NativeSupport.exceptionOccurred();
        // label LABEL_201:
        v214 = env;
        if (Pl.class == 0) {
            // goto LABEL_514;
        }
        v182 = NativeSupport.raw(a1, v181, Pl.class);
        // goto LABEL_203;
        v166 = env;
        if (Class.class == 0) {
            // goto LABEL_200;
        }
        v185 = NativeSupport.raw(a1, 3, Class.class, 0);
        v166 = env;
        // label LABEL_200:
        v181 = NativeSupport.raw(a1);
        // goto LABEL_201;
        NativeSupport.raw(a1, v185, 2, v188);
        if (methodType == 0) {
            // goto LABEL_177;
        }
        v192 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        // goto LABEL_177;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_177;
        }
        v194 = env;
        if (self.findStatic == 0) {
            v181 = NativeSupport.raw(a1);
            // goto LABEL_201;
        }
        v555 = NativeSupport.raw(a1, "c");
        v180.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        if (Pl.class == 0) {
            // goto LABEL_480;
        }
        v200 = env;
        v201 = NativeSupport.raw(a1, 3, Class.class, 0, v555, v192, MethodHandles.Lookup.class, v568);
        v200 = env;
        NativeSupport.raw(a1, v201, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_199:
            v212 = NativeSupport.exceptionOccurred();
            // goto LABEL_298;
        }
        v206 = env;
        if (Long.TYPE == 0) {
            v212 = NativeSupport.raw(a1);
            // goto LABEL_298;
        }
        v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v201[1] = v208;
        v201[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_199;
        }
        v211 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        v200 = env;
        v306 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
        v306[0] = v180;
        v306[1] = "\u00e7";
        v306[2] = v211;
        v568 = InternalUtil.invokeMethodHandle();
        v568 = InternalUtil.spreadOf();
        v312 = NewGlobalRef(v568);
        v568 = sub_46EF4360ED20(a1, 4019, v312);
        // label LABEL_161:
        v166 = env;
        v167 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
        v167[0] = v162;
        v173 = Long.valueOf();
        v167[1] = v173;
        v174 = Long.valueOf();
        v167[2] = v174;
        v178 = InternalUtil.invokeSpread();
        if (v178 != 0) {
            Throw();
        } else {
            v304 = env;
            if (NullPointerException.class == 0) {
                v181 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_177;
        // goto LABEL_200;
        // goto LABEL_199;
        v212 = NativeSupport.raw(a1);
        // label LABEL_298:
        if ((v212 instanceof Pl) == 0) {
            // goto LABEL_536;
        }
        // label LABEL_205:
        if (((int)(NativeSupport.raw(4021, v568))) == 0) {
            v231 = Object.lookup();
            return false;
            v233 = new Class[3];
            v233[0] = MethodHandles.Lookup.class;
            v233[1] = String.class;
            v233[2] = MethodType.class;
            v240 = MethodType.methodType();
            return false;
            v231.findStatic();
            return false;
            v245 = new Class[3];
            v245[0] = Object.class;
            v245[1] = Long.TYPE;
            v245[2] = Long.TYPE;
            v254 = MethodType.methodType();
            v256 = new Object[3];
            v256[0] = v231;
            v256[1] = "\u00e7";
            v256[2] = v254;
            v568 = InternalUtil.invokeMethodHandle();
            v568 = InternalUtil.spreadOf();
            v262 = NewGlobalRef(v568);
            // label LABEL_249:
            v568 = sub_46EF4360ED20(a1, 4021, v262);
        }
        // label LABEL_206:
        v216 = new Object[3];
        v216[0] = v212;
        v221 = Long.valueOf();
        v216[1] = v221;
        v222 = Long.valueOf();
        v216[2] = v222;
        v226 = InternalUtil.invokeSpread();
        if (v226 != 0) {
            v227 = env;
            // label LABEL_516:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_217;
    }

    // native EA: 0x46ef42990490  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean Q(Object[] arg0) {
            byte v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            int v41;
            long v48;
            long v50;
            long v51;
            long v58;
            long v60;
            long v66;
            long v69;
            long v74;
            long v76;
            long v78;
            long v84;
            long v86;
            long v87;
            long v91;
            long v95;
            long v99;
            long v102;
            long v104;
            long v105;
            long v108;
            long v112;
            long v114;
            long v118;
            long v122;
            long v123;
            long v127;
            long v129;
            long v131;
            long v137;
            long v139;
            long v143;
            long v147;
            long v151;
            long v154;
            long v156;
            long v157;
            long v164;
            long v166;
            long v170;
            long v174;
            long v175;
            long v179;
            long v181;
            long v183;
            long v189;
            long v191;
            long v192;
            long v196;
            long v200;
            long v204;
            long v207;
            long v209;
            long v210;
            long v217;
            long v219;
            long v225;
            long v228;
            long v233;
            long v235;
            long v237;
            long v243;
            long v245;
            long v249;
            long v253;
            long v257;
            int v261;
            int v267;
            long v271;
            long v274;
            long v279;
            long v283;
            long v289;
            long v292;
            long v294;
            long v300;
            long v301;
            long v302;
            long v305;
            byte v307;
            long v310;
            long v314;
            long v315;
            long v321;
            long v322;
            long v326;
            long v328;
            long v329;
            long v331;
            long v338;
            long v340;
            long v346;
            long v347;
            long v352;
            long v354;
            long v357;
            long v358;
            long v360;
            long v361;
            long v362;
            long v367;
            long v373;
            long v374;
            long v378;
            long v380;
            long v381;
            byte v382;
            long v384;
            long v391;
            long v398;
            long v399;
            long v404;
            long v406;
            long v409;
            long v410;
            long v413;
            long v416;
            long v421;
            long v422;
            long v426;
            long v427;
            long v431;
            long v433;
            long v440;
            long v445;
            long v454;
            long v456;
            long v462;
            long v469;
            long v471;
            long v478;
            long v483;
            long v492;
            long v494;
            long v501;
            long v504;
            long v510;
            long v514;
            long v520;
            long v523;
            long v524;
            long v526;
            long v528;
            long v535;
            long v536;
            long v537;
            long v539;
            long v540;
            long v542;
            long v545;
            long v558;
            long v559;
            long v560;
            long v561;

        v537 = 1;
        if (arg0 == 0) {
            // label LABEL_417:
            // label LABEL_418:
            // goto LABEL_420;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_418;
        }
        if (String.class == 0) {
            // goto LABEL_420;
        }
        if ((arg0[1] instanceof String) == 0) {
            // goto LABEL_248;
        }
        v537 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (String.class == 0) {
            // goto LABEL_420;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_248:
            // label LABEL_249:
            // goto LABEL_418;
        }
        v537 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        v15 = arg0[2] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_249;
        }
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (self.longValue == 0) {
            // goto LABEL_420;
        }
        if (arg0[2] == 0) {
            // goto LABEL_417;
        }
        v536 = arg0[2].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (xm.class == 0) {
            // goto LABEL_420;
        }
        if (xm.a == 0) {
            // goto LABEL_420;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v22 = xm.a ^ v536;
        if (((int)(NativeSupport.raw(4029, v539))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_420;
            }
            if (lookup == 0) {
                // goto LABEL_420;
            }
            v540 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            // goto LABEL_420;
            if (Class.class == 0) {
                // goto LABEL_420;
            }
            v271 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_420;
            }
            v274 = env;
            NativeSupport.raw(a1, v271, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_420;
            }
            v271[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_420;
            }
            v271[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_420;
            }
            v279 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_420;
            }
            if (self.findStatic == 0) {
                // goto LABEL_420;
            }
            v540 = v540.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            // goto LABEL_420;
            if (Class.class == 0) {
                // goto LABEL_420;
            }
            v283 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_420;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_420;
            }
            v289 = GetStaticObjectField(Long.class);
            v283[0] = v289;
            v283[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_420;
            }
            v292 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            if (Object.class == 0) {
                // goto LABEL_420;
            }
            v294 = new Object[3];
            v294[0] = v540;
            v294[1] = "\u00e7";
            v294[2] = v292;
            if (InternalUtil.class == 0) {
                // goto LABEL_420;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_420;
            }
            v539 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_420;
            }
            v539 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            v300 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 4029, v300);
        }
        if (Object.class == 0) {
            // goto LABEL_420;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_420;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_420;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_420;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_420;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (StringBuilder.class == 0) {
            // goto LABEL_420;
        }
        v37 = new StringBuilder();
        if (v37 == 0) {
            // goto LABEL_420;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        if (self. >= init>) {
            // goto LABEL_420;
        }
        if (v37 == 0) {
            // goto LABEL_417;
        }
        super.<init>(sub_46EF4360F510(a1, arg0[1]));
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v535 = 0;
        v536 = sub_46EF4360F510(a1, arg0[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_420;
        }
        v41 = -(v22 != 0);
        if (v22 > 0) {
        }
        v545 = 1;
        v561 = v22 ^ 0x6AB0958DCF5350DF;
        v560 = v22 ^ 0x796C43D43322A718;
        v558 = v22 ^ 0x9BD801ED0D00B9D;
        v559 = v22 ^ 0x18D607CBEBD275F5;
        while (1) {
            v542 = 0;
            if (((int)v535) >= ((int)v536)) {
                // label LABEL_284:
                if (StringBuilder.class == 0) {
                    // goto LABEL_420;
                }
                if (self.toString == 0) {
                    // goto LABEL_420;
                }
                if (v37 == 0) {
                    // goto LABEL_417;
                }
                v536 = v37.toString();
                if (NativeSupport.hasException()) {
                    // goto LABEL_420;
                }
                // label LABEL_288:
                if (String.class == 0) {
                    // goto LABEL_420;
                }
                if (self.matches == 0) {
                    // goto LABEL_420;
                }
                if (arg0[0] == 0) {
                    // goto LABEL_417;
                }
                v535 = arg0[0].matches(v536);
                if (NativeSupport.hasException()) {
                    // goto LABEL_420;
                }
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return false;
            }
            v537 = __PAIR64__((int)(v22 >>> 32), v545);
            if (v22 <= 0) {
                // goto LABEL_288;
            }
            if (v34 == 0) {
                // goto LABEL_284;
            }
            v536 = v542;
            if (String.class == 0) {
                // goto LABEL_420;
            }
            if (self.charAt == 0) {
                // goto LABEL_420;
            }
            if (arg0[1] == 0) {
                // goto LABEL_417;
            }
            v535 = arg0[1].charAt(v536);
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            v536 = (int)(((int)(v34 >>> 32)) >>> 32);
            v536 = 3242;
            if (((int)(NativeSupport.raw(4030, v539))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_277;
                }
                if (lookup == 0) {
                    // goto LABEL_277;
                }
                v48 = Object.lookup();
                // goto LABEL_277;
                v50 = env;
                if (Class.class == 0) {
                    // goto LABEL_282;
                }
                v51 = NativeSupport.raw(a1, 3, Class.class, 0);
                v50 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_282;
                }
                NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
                v50 = env;
                if (String.class == 0) {
                    // goto LABEL_282;
                }
                NativeSupport.raw(a1, v51, 1, String.class);
                v50 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_282;
                }
                NativeSupport.raw(a1, v51, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_277;
                }
                v58 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_277;
                }
                // goto LABEL_277;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_277;
                }
                v60 = env;
                if (self.findStatic == 0) {
                    v301 = NativeSupport.raw(a1);
                    // label LABEL_299:
                    v305 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_367;
                    }
                    if ((NativeSupport.raw(a1, v301, Pl.class)) == 0) {
                        if ((v301 instanceof Pl) == 0) {
                            // goto LABEL_490;
                        }
                        // goto LABEL_352;
                    }
                    // label LABEL_301:
                    if (((int)(NativeSupport.raw(4031, v539))) != 0) {
                        // goto LABEL_302;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_318;
                    }
                    if (lookup == 0) {
                        // goto LABEL_318;
                    }
                    v328 = Object.lookup();
                    // goto LABEL_318;
                    v314 = env;
                    if (Class.class == 0) {
                        // goto LABEL_340;
                    }
                    v331 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v314 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_340;
                    }
                    NativeSupport.raw(a1, v331, 0, MethodHandles.Lookup.class);
                    v314 = env;
                    if (String.class == 0) {
                        // goto LABEL_340;
                    }
                    NativeSupport.raw(a1, v331, 1, String.class);
                    v314 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_340;
                    }
                    NativeSupport.raw(a1, v331, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_318;
                    }
                    v338 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_318;
                    }
                    // goto LABEL_318;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_318;
                    }
                    v340 = env;
                    if (self.findStatic == 0) {
                        v329 = NativeSupport.raw(a1);
                        // goto LABEL_341;
                    }
                    v526 = NativeSupport.raw(a1, "c");
                    v328.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_318;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_500;
                    }
                    v346 = env;
                    if (Class.class == 0) {
                        // goto LABEL_511;
                    }
                    v347 = NativeSupport.raw(a1, 3, Class.class, 0, v526, v338);
                    v346 = env;
                    if (Object.class == 0) {
                        // goto LABEL_511;
                    }
                    NativeSupport.raw(a1, v347, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_339;
                    }
                    v352 = env;
                    if (Long.TYPE != 0) {
                        v354 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v347[1] = v354;
                        v347[2] = Long.TYPE;
                        // label LABEL_339:
                        // goto LABEL_512;
                        v346 = env;
                        v504 = NativeSupport.raw(a1, 3, Object.class, 0, v347);
                        v504[0] = v328;
                        v504[1] = "\u00e7";
                        v504[2] = v357;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_339;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_339;
                        }
                        v539 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_339;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_339;
                        }
                        v539 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_339;
                        }
                        v510 = NewGlobalRef(v539);
                        v539 = sub_46EF4360ED20(a1, 4031, v510);
                        // label LABEL_302:
                        v314 = env;
                        v315 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v315[0] = v301;
                        v321 = Long.valueOf();
                        v315[1] = v321;
                        v322 = Long.valueOf();
                        v315[2] = v322;
                        v326 = InternalUtil.invokeSpread();
                        if (v326 != 0) {
                            Throw();
                            // goto LABEL_318;
                        }
                        v501 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_318;
                        v329 = NativeSupport.raw(a1);
                        // label LABEL_341:
                        v360 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_489;
                        }
                        v307 = NativeSupport.raw(a1, v329, Pl.class);
                        // label LABEL_343:
                        if (v307 == 0) {
                            // goto LABEL_490;
                        }
                        // label LABEL_352:
                        // label LABEL_353:
                        if (((int)(NativeSupport.raw(4033, v539))) != 0) {
                            // label LABEL_354:
                            v156 = env;
                            v367 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v367[0] = v329;
                            v373 = Long.valueOf();
                            v367[1] = v373;
                            v374 = Long.valueOf();
                            v367[2] = v374;
                            v378 = InternalUtil.invokeSpread();
                            if (v378 != 0) {
                                Throw();
                                // goto LABEL_372;
                            }
                            v174 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_372;
                            // label LABEL_499:
                            v381 = NativeSupport.raw(a1);
                            // label LABEL_394:
                            v360 = env;
                            if ((NativeSupport.raw(a1, v381, Pl.class)) != 0) {
                                // goto LABEL_404;
                            }
                            // goto LABEL_490;
                            // goto LABEL_489;
                            // label LABEL_372:
                            v381 = NativeSupport.exceptionOccurred();
                            // goto LABEL_394;
                            // label LABEL_393:
                            v381 = NativeSupport.raw(a1);
                            // goto LABEL_394;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_372;
                        }
                        if (lookup == 0) {
                            // goto LABEL_372;
                        }
                        v380 = Object.lookup();
                        // goto LABEL_372;
                        v156 = env;
                        if (Class.class == 0) {
                            // goto LABEL_393;
                        }
                        v384 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v156 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_393;
                        }
                        NativeSupport.raw(a1, v384, 0, MethodHandles.Lookup.class);
                        v156 = env;
                        if (String.class == 0) {
                            // goto LABEL_393;
                        }
                        NativeSupport.raw(a1, v384, 1, String.class);
                        v156 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_393;
                        }
                        NativeSupport.raw(a1, v384, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_372;
                        }
                        v391 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_372;
                        }
                        // goto LABEL_372;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_372;
                        }
                        v166 = env;
                        if (self.findStatic == 0) {
                            // label LABEL_451:
                            v381 = NativeSupport.raw(a1);
                            // goto LABEL_394;
                        }
                        v528 = NativeSupport.raw(a1, "c");
                        v380.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_372;
                        }
                        v398 = env;
                        v399 = NativeSupport.raw(a1, 3, Class.class, 0, v528, v391);
                        v398 = env;
                        NativeSupport.raw(a1, v399, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_392;
                        }
                        v404 = env;
                        if (Long.TYPE == 0) {
                            v410 = NativeSupport.raw(a1);
                            // goto LABEL_522;
                        }
                        v406 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v399[1] = v406;
                        v399[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_392;
                        }
                        v409 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_392;
                        }
                        v398 = env;
                        v514 = NativeSupport.raw(a1, 3, Object.class, 0, v399);
                        v514[0] = v380;
                        v514[1] = "\u00e7";
                        v514[2] = v409;
                        v539 = InternalUtil.invokeMethodHandle();
                        v539 = InternalUtil.spreadOf();
                        v520 = NewGlobalRef(v539);
                        v539 = sub_46EF4360ED20(a1, 4033, v520);
                        // goto LABEL_354;
                        // label LABEL_392:
                        v410 = NativeSupport.exceptionOccurred();
                        // label LABEL_522:
                        if ((v410 instanceof Pl) != 0) {
                            // label LABEL_405:
                            if (((int)(NativeSupport.raw(4035, v539))) != 0) {
                                // goto LABEL_406;
                            }
                            v431 = Object.lookup();
                            v433 = new Class[3];
                            v433[0] = MethodHandles.Lookup.class;
                            v433[1] = String.class;
                            v433[2] = MethodType.class;
                            v440 = MethodType.methodType();
                            v431.findStatic();
                            v445 = new Class[3];
                            v445[0] = Object.class;
                            v445[1] = Long.TYPE;
                            v445[2] = Long.TYPE;
                            v454 = MethodType.methodType();
                            v456 = new Object[3];
                            v456[0] = v431;
                            v456[1] = "\u00e7";
                            v456[2] = v454;
                            v539 = InternalUtil.invokeMethodHandle();
                            v539 = InternalUtil.spreadOf();
                            v462 = NewGlobalRef(v539);
                            // goto LABEL_488;
                            // goto LABEL_420;
                        }
                        // label LABEL_524:
                        v427 = env;
                        // goto LABEL_491;
                        v410 = NativeSupport.raw(a1);
                        // goto LABEL_522;
                        // label LABEL_500:
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_368;
                        // label LABEL_318:
                        v329 = NativeSupport.exceptionOccurred();
                        // goto LABEL_341;
                        // label LABEL_340:
                        v329 = NativeSupport.raw(a1);
                        // goto LABEL_341;
                        // label LABEL_511:
                        v358 = NativeSupport.raw(a1);
                    } else {
                        v358 = NativeSupport.raw(a1);
                    }
                    // label LABEL_512:
                    if ((v358 instanceof Pl) != 0) {
                        // goto LABEL_353;
                    }
                    // goto LABEL_524;
                }
                NativeSupport.raw(a1, aBxes);
                v48.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_277;
                }
                if (Integer.class == 0) {
                    // goto LABEL_277;
                }
                v66 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_297;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v50 = env;
                if (Class.class == 0) {
                    // label LABEL_282:
                    v301 = NativeSupport.raw(a1);
                    // goto LABEL_299;
                }
                v69 = NativeSupport.raw(a1, 2, Class.class, 0);
                v69[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_277;
                }
                v66 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_297:
                    v301 = NativeSupport.raw(a1);
                    // goto LABEL_299;
                }
                v74 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v69[1] = v74;
                if (MethodType.class == 0) {
                    // goto LABEL_277;
                }
                v76 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_277;
                }
                v50 = env;
                if (Object.class == 0) {
                    // goto LABEL_282;
                }
                v78 = NativeSupport.raw(a1, 3, Object.class, 0, v69, v58);
                v78[0] = v48;
                v78[1] = "l";
                v78[2] = v76;
                // label LABEL_277:
                v301 = NativeSupport.exceptionOccurred();
                // goto LABEL_299;
                v84 = NewGlobalRef(v539);
                v539 = sub_46EF4360ED20(a1, 4030, v84);
            }
            v86 = env;
            if (Object.class == 0) {
                v302 = NativeSupport.raw(a1);
                // goto LABEL_279;
            }
            v87 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_278;
            }
            if (Integer.class == 0) {
                // goto LABEL_278;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_278;
            }
            v91 = Integer.valueOf();
            v87[0] = v91;
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_278;
            }
            v95 = Long.valueOf();
            v87[1] = v95;
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_278;
            }
            v99 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            // label LABEL_278:
            v302 = NativeSupport.exceptionOccurred();
            // label LABEL_279:
            v305 = env;
            if (Pl.class == 0) {
                // goto LABEL_367;
            }
            if ((NativeSupport.raw(a1, v302, Pl.class)) != 0) {
                // goto LABEL_301;
            }
            v307 = v302 instanceof Pl;
            // goto LABEL_343;
            v536 = v99.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_277;
            }
            if (((int)v358) != ((int)v536)) {
                break;
            }
            v536 = 20753;
            if (((int)(NativeSupport.raw(4032, v539))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_349;
                }
                if (lookup == 0) {
                    // goto LABEL_349;
                }
                v102 = Object.lookup();
                // goto LABEL_349;
                v104 = env;
                if (Class.class == 0) {
                    // goto LABEL_296;
                }
                v105 = NativeSupport.raw(a1, 3, Class.class, 0);
                v104 = env;
                // label LABEL_296:
                v310 = NativeSupport.raw(a1);
                // goto LABEL_350;
                NativeSupport.raw(a1, v105, 2, v108);
                if (methodType == 0) {
                    // goto LABEL_349;
                }
                v112 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                // goto LABEL_349;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_349;
                }
                v114 = env;
                if (self.findStatic == 0) {
                    v310 = NativeSupport.raw(a1);
                    // goto LABEL_350;
                }
                v523 = NativeSupport.raw(a1, "a");
                v102.findStatic();
                // goto LABEL_349;
                v104 = env;
                if (Class.class == 0) {
                    // goto LABEL_296;
                }
                v118 = NativeSupport.raw(a1, 2, Class.class, 0, v523, v112);
                if (Integer.class == 0) {
                    // goto LABEL_349;
                }
                v122 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_397;
                }
                v123 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v118[0] = v123;
                if (Long.class == 0) {
                    // goto LABEL_349;
                }
                v122 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_397;
                }
                v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v118[1] = v127;
                if (MethodType.class == 0) {
                    // goto LABEL_349;
                }
                v129 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                v104 = env;
                if (Object.class == 0) {
                    // goto LABEL_296;
                }
                v131 = NativeSupport.raw(a1, 3, Object.class, 0, v118);
                v131[0] = v102;
                v131[1] = "n";
                v131[2] = v129;
                if (InternalUtil.class == 0) {
                    // goto LABEL_349;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_349;
                }
                v539 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_349;
                }
                v539 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                v137 = NewGlobalRef(v539);
                v539 = sub_46EF4360ED20(a1, 4032, v137);
            }
            v104 = env;
            if (Object.class == 0) {
                // goto LABEL_296;
            }
            v139 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_349;
            }
            if (Integer.class == 0) {
                // goto LABEL_349;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_349;
            }
            v143 = Integer.valueOf();
            v139[0] = v143;
            if (NativeSupport.hasException()) {
                // goto LABEL_349;
            }
            if (Long.class == 0) {
                // goto LABEL_349;
            }
            if (Long.class == 0) {
                // goto LABEL_349;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_349;
            }
            v147 = Long.valueOf();
            v139[1] = v147;
            if (NativeSupport.hasException()) {
                // goto LABEL_349;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_349;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_349;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_349;
            }
            v151 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_349;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_349;
            }
            if (StringBuilder.class == 0) {
                // goto LABEL_349;
            }
            if (self.append == 0) {
                // goto LABEL_349;
            }
            if (v37 == 0) {
                v122 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_349:
                    v310 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_397:
                    v310 = NativeSupport.raw(a1);
                }
                // label LABEL_350:
                v305 = env;
                if ((NativeSupport.raw(a1, v310, Pl.class)) == 0) {
                    v382 = v310 instanceof Pl;
                    // goto LABEL_403;
                }
                // goto LABEL_352;
                // label LABEL_367:
                NativeSupport.raw(a1);
                // label LABEL_368:
                // goto LABEL_490;
            }
            v535 = v37.append(v151);
            if (NativeSupport.hasException()) {
                // goto LABEL_349;
            }
            // label LABEL_243:
            if (0 >= 0xFF) {
            } else {
                v261 = 0 + 1;
            }
            v267 = v542 + 1;
            v535 = v542 + 1;
            v536 = sub_46EF4360F510(a1, arg0[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
        }
        v535 = 1016;
        if (((int)(NativeSupport.raw(4034, v539))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_372;
            }
            if (lookup == 0) {
                // goto LABEL_372;
            }
            v154 = Object.lookup();
            // goto LABEL_372;
            v156 = env;
            if (Class.class == 0) {
                // goto LABEL_393;
            }
            v157 = NativeSupport.raw(a1, 3, Class.class, 0);
            v156 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_393;
            }
            NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
            v156 = env;
            if (String.class == 0) {
                // goto LABEL_393;
            }
            NativeSupport.raw(a1, v157, 1, String.class);
            v156 = env;
            if (MethodType.class == 0) {
                // goto LABEL_393;
            }
            NativeSupport.raw(a1, v157, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_372;
            }
            v164 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            // goto LABEL_372;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_372;
            }
            v166 = env;
            if (self.findStatic == 0) {
                // goto LABEL_451;
            }
            v524 = NativeSupport.raw(a1, "a");
            v154.findStatic();
            // goto LABEL_372;
            v156 = env;
            if (Class.class == 0) {
                // goto LABEL_393;
            }
            v170 = NativeSupport.raw(a1, 2, Class.class, 0, v524, v164);
            if (Integer.class == 0) {
                // goto LABEL_372;
            }
            v174 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_499;
            }
            v175 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v170[0] = v175;
            if (Long.class == 0) {
                // goto LABEL_372;
            }
            v174 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_499;
            }
            v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v170[1] = v179;
            if (MethodType.class == 0) {
                // goto LABEL_372;
            }
            v181 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            v156 = env;
            if (Object.class == 0) {
                // goto LABEL_393;
            }
            v183 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
            v183[0] = v154;
            v183[1] = "n";
            v183[2] = v181;
            if (InternalUtil.class == 0) {
                // goto LABEL_372;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_372;
            }
            v539 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_372;
            }
            v539 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_372;
            }
            v189 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 4034, v189);
        }
        v191 = env;
        if (Object.class == 0) {
            v362 = NativeSupport.raw(a1);
            // goto LABEL_401;
        }
        v192 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_400;
        }
        if (Integer.class == 0) {
            // goto LABEL_400;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_400;
        }
        v196 = Integer.valueOf();
        v192[0] = v196;
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
        }
        if (Long.class == 0) {
            // goto LABEL_400;
        }
        if (Long.class == 0) {
            // goto LABEL_400;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_400;
        }
        v200 = Long.valueOf();
        v192[1] = v200;
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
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
        v204 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
        }
        v536 = v535;
        if (String.class == 0) {
            // goto LABEL_400;
        }
        if (self.indexOf == 0) {
            // goto LABEL_400;
        }
        if (v204 == 0) {
            v413 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_400:
                v362 = NativeSupport.exceptionOccurred();
            } else {
                v362 = NativeSupport.raw(a1);
            }
            // label LABEL_401:
            v360 = env;
            v382 = NativeSupport.raw(a1, v362, Pl.class);
            // label LABEL_403:
            if (v382 != 0) {
                // label LABEL_404:
                // goto LABEL_405;
            }
            // label LABEL_490:
            v427 = env;
            // label LABEL_491:
            NativeSupport.raw(a1);
            // goto LABEL_420;
            // label LABEL_489:
            NativeSupport.raw(a1);
            // goto LABEL_490;
        }
        v535 = v362.indexOf(v536);
        if (NativeSupport.hasException()) {
            // goto LABEL_372;
        }
        if (((int)v535) < 0) {
            // goto LABEL_239;
        }
        v536 = 22490;
        if (((int)(NativeSupport.raw(4036, v539))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_456;
            }
            if (lookup == 0) {
                // goto LABEL_456;
            }
            v207 = Object.lookup();
            // goto LABEL_456;
            v209 = env;
            if (Class.class == 0) {
                // goto LABEL_345;
            }
            v210 = NativeSupport.raw(a1, 3, Class.class, 0);
            v209 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, v210, 0, MethodHandles.Lookup.class);
            v209 = env;
            if (String.class == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, v210, 1, String.class);
            v209 = env;
            if (MethodType.class == 0) {
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, v210, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_456;
            }
            v217 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_456;
            }
            // goto LABEL_456;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_456;
            }
            v219 = env;
            if (self.findStatic == 0) {
                v361 = NativeSupport.raw(a1);
                // goto LABEL_457;
            }
            NativeSupport.raw(a1, aBxes);
            v207.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_456;
            }
            if (Integer.class == 0) {
                // goto LABEL_456;
            }
            v225 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_492;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v209 = env;
            if (Class.class == 0) {
                // label LABEL_345:
                v361 = NativeSupport.raw(a1);
                // goto LABEL_457;
            }
            v228 = NativeSupport.raw(a1, 2, Class.class, 0);
            v228[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_456;
            }
            v225 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_492;
            }
            v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v228[1] = v233;
            if (MethodType.class == 0) {
                // goto LABEL_456;
            }
            v235 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_456;
            }
            v209 = env;
            if (Object.class == 0) {
                // goto LABEL_345;
            }
            v237 = NativeSupport.raw(a1, 3, Object.class, 0, v228, v217);
            v237[0] = v207;
            v237[1] = "l";
            v237[2] = v235;
            if (InternalUtil.class == 0) {
                // goto LABEL_456;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_456;
            }
            v539 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_456;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_456;
            }
            v539 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_456;
            }
            v243 = NewGlobalRef(v539);
            v539 = sub_46EF4360ED20(a1, 4036, v243);
        }
        v209 = env;
        if (Object.class == 0) {
            // goto LABEL_345;
        }
        v245 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_456;
        }
        if (Integer.class == 0) {
            // goto LABEL_456;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_456;
        }
        v249 = Integer.valueOf();
        v245[0] = v249;
        if (NativeSupport.hasException()) {
            // goto LABEL_456;
        }
        if (Long.class == 0) {
            // goto LABEL_456;
        }
        if (Long.class == 0) {
            // goto LABEL_456;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_456;
        }
        v253 = Long.valueOf();
        v245[1] = v253;
        if (NativeSupport.hasException()) {
            // goto LABEL_456;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_456;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_456;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_456;
        }
        v257 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_456;
        }
        if (Integer.class == 0) {
            // goto LABEL_456;
        }
        if (self.intValue == 0) {
            // goto LABEL_456;
        }
        v536 = v257.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_456;
        }
        if (StringBuilder.class == 0) {
            // goto LABEL_456;
        }
        if (self.append == 0) {
            // goto LABEL_456;
        }
        if (v37 != 0) {
            v535 = v37.append(v536);
            if (NativeSupport.hasException()) {
                // goto LABEL_456;
            }
            // label LABEL_239:
            v536 = v535;
            if (StringBuilder.class == 0) {
                // goto LABEL_420;
            }
            if (self.append == 0) {
                // goto LABEL_420;
            }
            if (v37 == 0) {
                // goto LABEL_417;
            }
            v535 = v37.append(v536);
            if (NativeSupport.hasException()) {
                // goto LABEL_420;
            }
            // goto LABEL_243;
        }
        v225 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_456:
            v361 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_492:
            v361 = NativeSupport.raw(a1);
        }
        // label LABEL_457:
        v360 = env;
        if (Pl.class == 0) {
            // goto LABEL_489;
        }
        if ((NativeSupport.raw(a1, v361, Pl.class)) == 0) {
            // goto LABEL_490;
        }
        if (((int)(NativeSupport.raw(4037, v539))) != 0) {
            // goto LABEL_406;
        }
        v469 = Object.lookup();
        v471 = new Class[3];
        v471[0] = MethodHandles.Lookup.class;
        v471[1] = String.class;
        v471[2] = MethodType.class;
        v478 = MethodType.methodType();
        v469.findStatic();
        v483 = new Class[3];
        v483[0] = Object.class;
        v483[1] = Long.TYPE;
        v483[2] = Long.TYPE;
        v492 = MethodType.methodType();
        v494 = new Object[3];
        v494[0] = v469;
        v494[1] = "\u00e7";
        v494[2] = v492;
        v539 = InternalUtil.invokeMethodHandle();
        v539 = InternalUtil.spreadOf();
        v462 = NewGlobalRef(v539);
        // label LABEL_488:
        v539 = sub_46EF4360ED20(a1, 4037, v462);
        // label LABEL_406:
        v416 = new Object[3];
        v416[0] = v361;
        v421 = Long.valueOf();
        v416[1] = v421;
        v422 = Long.valueOf();
        v416[2] = v422;
        v426 = InternalUtil.invokeSpread();
        if (v426 == 0) {
            // goto LABEL_417;
        }
        v427 = env;
        // goto LABEL_491;
        // label LABEL_420:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42996670  (()La/bZ;)
    // lift confidence: high
    public bZ D() {
            return self.o;
    }

    // native EA: 0x46ef42996770  (()La/ri;)
    // lift confidence: high
    public ri u() {
            return self.I;
    }

    // native EA: 0x46ef42996870  (()La/ri;)
    // lift confidence: high
    public ri b() {
            return self.l;
    }

    // native EA: 0x46ef42996970  (()La/bF;)
    // lift confidence: high
    public bF p() {
            return self.F;
    }

    private static void lambda$onPacket$2(long arg0, Wc arg1) {
        // non-native method; body present in original jar bytecode
    }

    private void lambda$onPacket$1(yA arg0, short arg1, int arg2, char arg3) {
        // non-native method; body present in original jar bytecode
    }

    private void lambda$onPacket$0(short arg0, int arg1, char arg2, yA arg3) {
        // non-native method; body present in original jar bytecode
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42996a70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42996a80  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef42997210  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2CB;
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
        if (xm.class == 0) {
            // goto LABEL_186;
        }
        if (xm.c == 0) {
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
        if (xm.c == 0) {
            // goto LABEL_183;
        }
        v129 = xm.c.get(v9);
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
        if (xm.class == 0) {
            // goto LABEL_23;
        }
        if (xm.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (xm.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, xm.class, xm.d);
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
        if (((int)(NativeSupport.raw(4038, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 4038, v84);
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
        if (((int)(NativeSupport.raw(4039, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 4039, v108);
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
                    v129 = NativeSupport.raw(a1, xm.class, xm.d);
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
                                    if (xm.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= xm.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(4041, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 4041, v112);
                                    }
                                    if (xm.b[0] == 0) {
                                        break;
                                    }
                                    v129 = xm.b[0].getBytes(v106);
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
                                    v129 = xm.a(v129);
                                    if (xm.c == 0) {
                                        break;
                                    }
                                    v129 = xm.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(4040, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x6D0078002F0061);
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
                v30 = sub_46EF4360ED20(a1, 4040, v58);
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

    // native EA: 0x46ef42998f10  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef42998fe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = xm.a(v67);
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

    // native EA: 0x46ef42999b20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xm.class == 0) {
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
        if (xm.class == 0) {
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
        if (((int)(NativeSupport.raw(4042, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 4042, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(4043, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 4043, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(4044, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 4044, v82);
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
            super.<init>(v89, xm.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef4299acd0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7A4C;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (xm.g == 0) {
            // goto LABEL_206;
        }
        v158 = xm.g.get(v9);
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
        if (xm.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= xm.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(xm.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(xm.f, v40, 2);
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
        if (xm.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = xm.h.get(v158);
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
            if (((int)(NativeSupport.raw(4045, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 4045, v119);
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
            if (((int)(NativeSupport.raw(4046, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 4046, v125);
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
                        if (((int)(NativeSupport.raw(4047, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6D0078002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 4047, v155);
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
            if (xm.class == 0) {
                // goto LABEL_185;
            }
            if (xm.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (xm.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, xm.class, xm.h);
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
        if (xm.g == 0) {
            // goto LABEL_206;
        }
        v158 = xm.g.putIfAbsent(v9);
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

    // native EA: 0x46ef4299cfb0  ((IJIIJ)I)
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

    // native EA: 0x46ef4299d080  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = xm.b(v73);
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

    // native EA: 0x46ef4299dc80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xm.class == 0) {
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
        if (((int)(NativeSupport.raw(4048, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 4048, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(4049, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 4049, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(4050, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 4050, v86);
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

    // native EA: 0x46ef4299eef0  ((JJ)I)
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
        if (xm.class == 0) {
            // goto LABEL_138;
        }
        if (xm.n == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xm.n == 0) {
            // goto LABEL_135;
        }
        if (v6 >= xm.n.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (xm.n[0] != 0) {
            // goto LABEL_7;
        }
        if (xm.class == 0) {
            // goto LABEL_138;
        }
        if (xm.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xm.k == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= xm.k.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((xm.k[0] != 0) && ((xm.k[0] instanceof String) != 0)) {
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
                        v26 = xm.k[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (xm.k[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = xm.k[0].toCharArray();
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
                        if (xm.class == 0) {
                            break;
                        }
                        if (xm.n == 0) {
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
                        if (xm.n == 0) {
                            // goto LABEL_135;
                        }
                        xm.n[(int)v6] = v50;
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

    // native EA: 0x46ef4299fdb0  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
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
            long v80;
            long v82;
            long v84;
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
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            Object[] v378 = new Object[3];
            Object[] v380 = new Object[3];
            Object[] v382 = new Object[4];
            Object[] v384 = new Object[4];
            Object[] v398 = new Object[6];
            Object[] v401 = new Object[8];
            Object[] v404 = new Object[8];
            Object[] v407 = new Object[8];
            Object[] v410 = new Object[8];
            Object[] v413 = new Object[8];
            Object[] v426 = new Object[8];
            Object[] v449 = new Object[8];
            Object[] v452 = new Object[4];
            Object[] v453 = new Object[4];
            Object[] v454 = new Object[6];
            Object[] v455 = new Object[6];
            Object[] v456 = new Object[6];
            Object[] v457 = new Object[6];
            Object[] v458 = new Object[6];
            Object[] v459 = new Object[6];
            Object[] v460 = new Object[6];
            Object[] v461 = new Object[6];
            Object[] v462 = new Object[6];
            Object[] v463 = new Object[6];
            Object[] v464 = new Object[6];
            Object[] v465 = new Object[6];
            Object[] v466 = new Object[11];

        if (((int)(NativeSupport.raw(4051, v297))) != 0) {
            if (xm.k != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(&0x3007700240018);
            v297 = v39.intern();
            v41 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(env, 4051, v41);
            if (xm.k != 0) {
                // label LABEL_7:
                xm.k[0] = v297;
                if (((int)(NativeSupport.raw(4052, v296))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x3B00170069);
                    v296 = v43.intern();
                    v45 = NewGlobalRef(v296);
                    v296 = sub_46EF4360ED20(env, 4052, v45);
                }
                xm.k[1] = v296;
                xm.k[2] = Integer.TYPE;
                if (((int)(NativeSupport.raw(4053, v295))) != 0) {
                    if (xm.n != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v46 = NativeSupport.newString(stack);
                    v295 = v46.intern();
                    v48 = NewGlobalRef(v295);
                    v295 = sub_46EF4360ED20(env, 4053, v48);
                    if (xm.n != 0) {
                        // label LABEL_20:
                        xm.n[2] = v295;
                        if (((int)(NativeSupport.raw(4054, v294))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v49 = NativeSupport.newString(stack);
                            v294 = v49.intern();
                            v51 = NewGlobalRef(v294);
                            v294 = sub_46EF4360ED20(env, 4054, v51);
                        }
                        xm.k[3] = v294;
                        if (((int)(NativeSupport.raw(4055, v293))) != 0) {
                        } else {
                            __rdtsc();
                            v52 = NativeSupport.newString(&0x2B000B0034000D);
                            v293 = v52.intern();
                            v54 = NewGlobalRef(v293);
                            v293 = sub_46EF4360ED20(env, 4055, v54);
                        }
                        xm.k[4] = v293;
                        if (((int)(NativeSupport.raw(4056, v292))) != 0) {
                        } else {
                            __rdtsc();
                            v55 = NativeSupport.newString(&0x32005B0009005E);
                            v292 = v55.intern();
                            v57 = NewGlobalRef(v292);
                            v292 = sub_46EF4360ED20(env, 4056, v57);
                        }
                        xm.k[5] = v292;
                        if (((int)(NativeSupport.raw(4057, v291))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v58 = NativeSupport.newString(stack);
                            v291 = v58.intern();
                            v60 = NewGlobalRef(v291);
                            v291 = sub_46EF4360ED20(env, 4057, v60);
                        }
                        xm.k[6] = v291;
                        xm.k[7] = Void.TYPE;
                        if (((int)(NativeSupport.raw(4058, v290))) != 0) {
                            if (xm.n != 0) {
                                // label LABEL_42:
                                xm.n[7] = v290;
                                if (((int)(NativeSupport.raw(4059, v289))) != 0) {
                                } else {
                                    __rdtsc();
                                    v64 = NativeSupport.newString(&0x7D006300110065);
                                    v289 = v64.intern();
                                    v66 = NewGlobalRef(v289);
                                    v289 = sub_46EF4360ED20(env, 4059, v66);
                                }
                                xm.k[8] = v289;
                                if (((int)(NativeSupport.raw(4060, v288))) != 0) {
                                } else {
                                    __rdtsc();
                                    v67 = NativeSupport.newString(&0x4500100010007B);
                                    v288 = v67.intern();
                                    v69 = NewGlobalRef(v288);
                                    v288 = sub_46EF4360ED20(env, 4060, v69);
                                }
                                xm.k[9] = v288;
                                if (((int)(NativeSupport.raw(4061, v287))) != 0) {
                                } else {
                                    __rdtsc();
                                    v70 = NativeSupport.newString(&0x620051001E0031);
                                    v287 = v70.intern();
                                    v72 = NewGlobalRef(v287);
                                    v287 = sub_46EF4360ED20(env, 4061, v72);
                                }
                                xm.k[10] = v287;
                                xm.k[11] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(4062, v286))) != 0) {
                                    if (xm.n != 0) {
                                        // goto LABEL_61;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v286 = v73.intern();
                                    v75 = NewGlobalRef(v286);
                                    v286 = sub_46EF4360ED20(env, 4062, v75);
                                    if (xm.n != 0) {
                                        // label LABEL_61:
                                        xm.n[11] = v286;
                                        if (((int)(NativeSupport.raw(4063, v285))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x540004004F0048);
                                            v285 = v76.intern();
                                            v78 = NewGlobalRef(v285);
                                            v285 = sub_46EF4360ED20(env, 4063, v78);
                                        }
                                        xm.k[12] = v285;
                                        if (((int)(NativeSupport.raw(4064, v284))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&7798874);
                                            v284 = v80.intern();
                                            v82 = NewGlobalRef(v284);
                                            v284 = sub_46EF4360ED20(env, 4064, v82);
                                        }
                                        xm.k[13] = v284;
                                        if (((int)(NativeSupport.raw(4065, v283))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            v283 = v84.intern();
                                            v86 = NewGlobalRef(v283);
                                            v283 = sub_46EF4360ED20(env, 4065, v86);
                                        }
                                        xm.k[14] = v283;
                                        if (((int)(NativeSupport.raw(4066, v282))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x2C0066005F0029);
                                            v282 = v88.intern();
                                            v90 = NewGlobalRef(v282);
                                            v282 = sub_46EF4360ED20(env, 4066, v90);
                                        }
                                        xm.k[15] = v282;
                                        if (((int)(NativeSupport.raw(4067, v281))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x31007100490025);
                                            v281 = v92.intern();
                                            v94 = NewGlobalRef(v281);
                                            v281 = sub_46EF4360ED20(env, 4067, v94);
                                        }
                                        xm.k[16] = v281;
                                        if (((int)(NativeSupport.raw(4068, v280))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x67004B004F0008);
                                            v280 = v96.intern();
                                            v98 = NewGlobalRef(v280);
                                            v280 = sub_46EF4360ED20(env, 4068, v98);
                                        }
                                        xm.k[17] = v280;
                                        if (((int)(NativeSupport.raw(4069, v279))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&0x37005B0014005F);
                                            v279 = v100.intern();
                                            v102 = NewGlobalRef(v279);
                                            v279 = sub_46EF4360ED20(env, 4069, v102);
                                        }
                                        xm.k[18] = v279;
                                        if (((int)(NativeSupport.raw(4070, v278))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v104 = NativeSupport.newString(&0x23005D00650053);
                                            v278 = v104.intern();
                                            v106 = NewGlobalRef(v278);
                                            v278 = sub_46EF4360ED20(env, 4070, v106);
                                        }
                                        xm.k[19] = v278;
                                        if (((int)(NativeSupport.raw(4071, v277))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v108 = NativeSupport.newString(&0x2B005D001C0025);
                                            v277 = v108.intern();
                                            v110 = NewGlobalRef(v277);
                                            v277 = sub_46EF4360ED20(env, 4071, v110);
                                        }
                                        xm.k[20] = v277;
                                        if (((int)(NativeSupport.raw(4072, v276))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v112 = NativeSupport.newString(&0x7000230027007A);
                                            v276 = v112.intern();
                                            v114 = NewGlobalRef(v276);
                                            v276 = sub_46EF4360ED20(env, 4072, v114);
                                        }
                                        xm.k[21] = v276;
                                        if (((int)(NativeSupport.raw(4073, v275))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v116 = NativeSupport.newString(stack);
                                            v275 = v116.intern();
                                            v118 = NewGlobalRef(v275);
                                            v275 = sub_46EF4360ED20(env, 4073, v118);
                                        }
                                        xm.k[22] = v275;
                                        if (((int)(NativeSupport.raw(4074, v274))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v120 = NativeSupport.newString(&0x38001E00750073);
                                            v274 = v120.intern();
                                            v122 = NewGlobalRef(v274);
                                            v274 = sub_46EF4360ED20(env, 4074, v122);
                                        }
                                        xm.k[23] = v274;
                                        if (((int)(NativeSupport.raw(4075, v273))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v124 = NativeSupport.newString(&0x41003100080002);
                                            v273 = v124.intern();
                                            v126 = NewGlobalRef(v273);
                                            v273 = sub_46EF4360ED20(env, 4075, v126);
                                        }
                                        xm.k[24] = v273;
                                        if (((int)(NativeSupport.raw(4077, v272))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v128 = NativeSupport.newString(&0x12007600170078);
                                            v272 = v128.intern();
                                            v130 = NewGlobalRef(v272);
                                            v272 = sub_46EF4360ED20(env, 4077, v130);
                                        }
                                        xm.k[25] = v272;
                                        if (((int)(NativeSupport.raw(4078, v271))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v132 = NativeSupport.newString(&0x2F007600750022);
                                            v271 = v132.intern();
                                            v134 = NewGlobalRef(v271);
                                            v271 = sub_46EF4360ED20(env, 4078, v134);
                                        }
                                        xm.k[26] = v271;
                                        if (((int)(NativeSupport.raw(4079, v270))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v136 = NativeSupport.newString(&0x7C002C005F0069);
                                            v270 = v136.intern();
                                            v138 = NewGlobalRef(v270);
                                            v270 = sub_46EF4360ED20(env, 4079, v138);
                                        }
                                        xm.k[27] = v270;
                                        if (((int)(NativeSupport.raw(4080, v269))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v140 = NativeSupport.newString(&0x4D002500590026);
                                            v269 = v140.intern();
                                            v142 = NewGlobalRef(v269);
                                            v269 = sub_46EF4360ED20(env, 4080, v142);
                                        }
                                        xm.k[28] = v269;
                                        if (((int)(NativeSupport.raw(4081, v268))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v144 = NativeSupport.newString(stack);
                                            v268 = v144.intern();
                                            v146 = NewGlobalRef(v268);
                                            v268 = sub_46EF4360ED20(env, 4081, v146);
                                        }
                                        xm.k[29] = v268;
                                        if (((int)(NativeSupport.raw(4082, v267))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v148 = NativeSupport.newString(&0x3D0026005A005B);
                                            v267 = v148.intern();
                                            v150 = NewGlobalRef(v267);
                                            v267 = sub_46EF4360ED20(env, 4082, v150);
                                        }
                                        xm.k[30] = v267;
                                        if (((int)(NativeSupport.raw(4084, v266))) != 0) {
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
                                            v152 = NativeSupport.newString(stack);
                                            v266 = v152.intern();
                                            v154 = NewGlobalRef(v266);
                                            v266 = sub_46EF4360ED20(env, 4084, v154);
                                        }
                                        xm.k[31] = v266;
                                        if (((int)(NativeSupport.raw(4086, v265))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v156 = NativeSupport.newString(&0x7000790019005B);
                                            v265 = v156.intern();
                                            v158 = NewGlobalRef(v265);
                                            v265 = sub_46EF4360ED20(env, 4086, v158);
                                        }
                                        xm.k[32] = v265;
                                        if (((int)(NativeSupport.raw(4088, v264))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v160 = NativeSupport.newString(stack);
                                            v264 = v160.intern();
                                            v162 = NewGlobalRef(v264);
                                            v264 = sub_46EF4360ED20(env, 4088, v162);
                                        }
                                        xm.k[33] = v264;
                                        if (((int)(NativeSupport.raw(4089, v263))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v164 = NativeSupport.newString(stack);
                                            v263 = v164.intern();
                                            v166 = NewGlobalRef(v263);
                                            v263 = sub_46EF4360ED20(env, 4089, v166);
                                        }
                                        xm.k[34] = v263;
                                        if (((int)(NativeSupport.raw(4091, v262))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v168 = NativeSupport.newString(stack);
                                            v262 = v168.intern();
                                            v170 = NewGlobalRef(v262);
                                            v262 = sub_46EF4360ED20(env, 4091, v170);
                                        }
                                        xm.k[35] = v262;
                                        if (((int)(NativeSupport.raw(4092, v261))) != 0) {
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
                                            v172 = NativeSupport.newString(&0x7100350016002D);
                                            v261 = v172.intern();
                                            v174 = NewGlobalRef(v261);
                                            v261 = sub_46EF4360ED20(env, 4092, v174);
                                        }
                                        xm.k[36] = v261;
                                        if (((int)(NativeSupport.raw(4094, v260))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v176 = NativeSupport.newString(stack);
                                            v260 = v176.intern();
                                            v178 = NewGlobalRef(v260);
                                            v260 = sub_46EF4360ED20(env, 4094, v178);
                                        }
                                        xm.k[37] = v260;
                                        if (((int)(NativeSupport.raw(4096, v259))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v180 = NativeSupport.newString(stack);
                                            v259 = v180.intern();
                                            v182 = NewGlobalRef(v259);
                                            v259 = sub_46EF4360ED20(env, 4096, v182);
                                        }
                                        xm.k[38] = v259;
                                        if (((int)(NativeSupport.raw(4097, v258))) != 0) {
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
                                            v184 = NativeSupport.newString(stack);
                                            v258 = v184.intern();
                                            v186 = NewGlobalRef(v258);
                                            v258 = sub_46EF4360ED20(env, 4097, v186);
                                        }
                                        xm.k[39] = v258;
                                        if (((int)(NativeSupport.raw(4098, v257))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v188 = NativeSupport.newString(stack);
                                            v257 = v188.intern();
                                            v190 = NewGlobalRef(v257);
                                            v257 = sub_46EF4360ED20(env, 4098, v190);
                                        }
                                        xm.k[40] = v257;
                                        if (((int)(NativeSupport.raw(4099, v256))) != 0) {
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
                                            v192 = NativeSupport.newString(&0x250065007F0010);
                                            v256 = v192.intern();
                                            v194 = NewGlobalRef(v256);
                                            v256 = sub_46EF4360ED20(env, 4099, v194);
                                        }
                                        xm.k[41] = v256;
                                        if (((int)(NativeSupport.raw(4100, v255))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v196 = NativeSupport.newString(stack);
                                            v255 = v196.intern();
                                            v198 = NewGlobalRef(v255);
                                            v255 = sub_46EF4360ED20(env, 4100, v198);
                                        }
                                        xm.k[42] = v255;
                                        if (((int)(NativeSupport.raw(4101, v254))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v200 = NativeSupport.newString(stack);
                                            v254 = v200.intern();
                                            v202 = NewGlobalRef(v254);
                                            v254 = sub_46EF4360ED20(env, 4101, v202);
                                        }
                                        xm.k[43] = v254;
                                        if (((int)(NativeSupport.raw(4102, v253))) != 0) {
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
                                            v204 = NativeSupport.newString(stack);
                                            v253 = v204.intern();
                                            v206 = NewGlobalRef(v253);
                                            v253 = sub_46EF4360ED20(env, 4102, v206);
                                        }
                                        xm.k[44] = v253;
                                        if (((int)(NativeSupport.raw(4104, v252))) != 0) {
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
                                            v208 = NativeSupport.newString(&0x31001500050076);
                                            v252 = v208.intern();
                                            v210 = NewGlobalRef(v252);
                                            v252 = sub_46EF4360ED20(env, 4104, v210);
                                        }
                                        xm.k[45] = v252;
                                        if (((int)(NativeSupport.raw(4105, v251))) != 0) {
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
                                            v212 = NativeSupport.newString(stack);
                                            v251 = v212.intern();
                                            v214 = NewGlobalRef(v251);
                                            v251 = sub_46EF4360ED20(env, 4105, v214);
                                        }
                                        xm.k[46] = v251;
                                        if (((int)(NativeSupport.raw(4107, v250))) != 0) {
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
                                            v216 = NativeSupport.newString(stack);
                                            v250 = v216.intern();
                                            v218 = NewGlobalRef(v250);
                                            v250 = sub_46EF4360ED20(env, 4107, v218);
                                        }
                                        xm.k[47] = v250;
                                        if (((int)(NativeSupport.raw(4108, v249))) != 0) {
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
                                            v220 = NativeSupport.newString(stack);
                                            v249 = v220.intern();
                                            v222 = NewGlobalRef(v249);
                                            v249 = sub_46EF4360ED20(env, 4108, v222);
                                        }
                                        xm.k[48] = v249;
                                        if (((int)(NativeSupport.raw(4109, v248))) != 0) {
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
                                            v224 = NativeSupport.newString(stack);
                                            v248 = v224.intern();
                                            v226 = NewGlobalRef(v248);
                                            v248 = sub_46EF4360ED20(env, 4109, v226);
                                        }
                                        xm.k[49] = v248;
                                        if (((int)(NativeSupport.raw(4110, v247))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v228 = NativeSupport.newString(stack);
                                            v247 = v228.intern();
                                            v230 = NewGlobalRef(v247);
                                            v247 = sub_46EF4360ED20(env, 4110, v230);
                                        }
                                        xm.k[50] = v247;
                                        if (((int)(NativeSupport.raw(4111, v246))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v232 = NativeSupport.newString(stack);
                                            v246 = v232.intern();
                                            v234 = NewGlobalRef(v246);
                                            v246 = sub_46EF4360ED20(env, 4111, v234);
                                        }
                                        xm.k[51] = v246;
                                        if (((int)(NativeSupport.raw(4112, v245))) != 0) {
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
                                            v236 = NativeSupport.newString(stack);
                                            v245 = v236.intern();
                                            v238 = NewGlobalRef(v245);
                                            v245 = sub_46EF4360ED20(env, 4112, v238);
                                        }
                                        xm.k[52] = v245;
                                        if (((int)(NativeSupport.raw(4113, v244))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v240 = NativeSupport.newString(stack);
                                            v244 = v240.intern();
                                            v242 = NewGlobalRef(v244);
                                            v244 = sub_46EF4360ED20(env, 4113, v242);
                                        }
                                        xm.k[53] = v244;
                                        return;
                                    }
                                }
                                // label LABEL_119:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v61 = NativeSupport.newString(stack);
                            v290 = v61.intern();
                            v63 = NewGlobalRef(v290);
                            v290 = sub_46EF4360ED20(env, 4058, v63);
                            if (xm.n != 0) {
                                // goto LABEL_42;
                            }
                        }
                        // goto LABEL_119;
                    }
                }
                // goto LABEL_119;
            }
        }
        // goto LABEL_119;
    }

    // native EA: 0x46ef429a5520  ((JJ)Ljava/lang/Class;)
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

        v53 = xm.a(arg0);
        v54 = v53;
        if (xm.k == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= xm.k.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((xm.k[0] == 0) || (v15 = xm.k[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((xm.k[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (xm.class == 0) {
            // goto LABEL_41;
        }
        if (xm.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (xm.n == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, xm.class, xm.n);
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
        if (xm.class == 0) {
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
        if (xm.class == 0) {
            // goto LABEL_41;
        }
        if (xm.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, xm.class, xm.k);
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

    // native EA: 0x46ef429a5d00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef429a6180  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (xm.class == 0) {
            // goto LABEL_4;
        }
        if (xm.a == 0) {
            // goto LABEL_4;
        }
        v30 = xm.a(arg0);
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
                if (xm.class == 0) {
                    // goto LABEL_4;
                }
                if (xm.b == 0) {
                    // goto LABEL_4;
                }
                v30 = xm.b(v30);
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

    // native EA: 0x46ef429a6560  ((JJ)Ljava/lang/reflect/Field;)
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

        if (xm.class == 0) {
            // goto LABEL_4;
        }
        if (xm.a == 0) {
            // goto LABEL_4;
        }
        v150 = xm.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xm.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (xm.k == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= xm.k.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (xm.k[0] != 0) {
            v16 = xm.k[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (xm.n == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (xm.n == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < xm.n.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (xm.n[0] != 0) {
                        v150 = xm.n[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (xm.n[0] != 0) {
                            v150 = xm.n[0].substring(v151);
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
                            if (xm.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xm.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = xm.b(v150);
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
                            if (xm.n[0] != 0) {
                                v150 = xm.n[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (xm.n[0] != 0) {
                                    v150 = xm.n[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (xm.n[0] != 0) {
                                        v150 = xm.n[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = xm.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (xm.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = xm.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (xm.k == 0) {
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
                                                if (xm.k == 0) {
                                                    // goto LABEL_182;
                                                }
                                                xm.k[(int)v151] = v124;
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
                                                        if (xm.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (xm.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = xm.b(v150);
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
                                            if (xm.n[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xm.n[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(4103, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 4103, v94);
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
                                                if (((int)(NativeSupport.raw(4106, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 4106, v148);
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
                                            if (xm.n[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xm.n[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = xm.n[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (xm.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (xm.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = xm.b(&0xF61F0B2561D2);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = xm.n[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (xm.class == 0) {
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
        v108 = xm.k[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (xm.k[0] == 0) {
            // goto LABEL_182;
        }
        v150 = xm.k[0].getKey();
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

    // native EA: 0x46ef429a8540  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef429a8cc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (xm.class == 0) {
            // goto LABEL_4;
        }
        if (xm.a == 0) {
            // goto LABEL_4;
        }
        v37 = xm.a(arg0);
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
                if (xm.class == 0) {
                    // goto LABEL_4;
                }
                if (xm.b == 0) {
                    // goto LABEL_4;
                }
                v37 = xm.b(v37);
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

    // native EA: 0x46ef429a9120  ((JJ)Ljava/lang/reflect/Method;)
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

        if (xm.class == 0) {
            // goto LABEL_4;
        }
        if (xm.a == 0) {
            // goto LABEL_4;
        }
        v315 = xm.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xm.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (xm.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= xm.k.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((xm.k[0] == 0) || (v16 = xm.k[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = xm.k[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (xm.k[0] != 0) {
                v315 = xm.k[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.n == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.n.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
        if (xm.class == 0) {
            // goto LABEL_4;
        }
        if (xm.b == 0) {
            // goto LABEL_4;
        }
        v315 = xm.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
                if (xm.class == 0) {
                    // goto LABEL_4;
                }
                if (xm.b == 0) {
                    // goto LABEL_4;
                }
                v315 = xm.b(v315);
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
        if (xm.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (xm.a == 0) {
                // goto LABEL_4;
            }
            v315 = xm.a(&AbstractMap.SimpleImmutableEntry.n[0]);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(4114, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 4114, v105);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = xm.b(&0xF61F0B2561D2);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.n[0].getInterfaces();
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
                            if (xm.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xm.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = xm.b(v315);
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
                        if (xm.k == 0) {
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
                        if (xm.k == 0) {
                            // goto LABEL_289;
                        }
                        xm.k[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(4115, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 4115, v172);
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
                        if (((int)(NativeSupport.raw(4116, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 4116, v197);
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
                        if (xm.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xm.k[0].getName();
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
                        if (xm.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xm.k[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.n[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.n[0][0];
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
                                if (((int)(NativeSupport.raw(4117, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 4117, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.n[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.n[0].toString();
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
                        if (xm.class == 0) {
                            // goto LABEL_4;
                        }
                        if (xm.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = xm.b(&0xF61F0B2561D2);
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
            if (xm.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.k == 0) {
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
        if (Class.k == 0) {
            // goto LABEL_289;
        }
        Class.k[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef429ac640  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 89)) > 0x18) || (, !(_bittest(&16777473, (int)(v139 - 89))))) {
            if (((int)v139) != 186) {
                if (xm.class == 0) {
                    // goto LABEL_19;
                }
                if (xm.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (xm.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, xm.class, xm.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (xm.k == 0) {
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
                v139 = NativeSupport.raw(a1, xm.class, xm.k);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (xm.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, xm.class, xm.a, arg4);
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
                                    if (v139 == 231) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 71) {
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
        if (xm.class == 0) {
            // goto LABEL_19;
        }
        if (xm.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, xm.class, xm.c, arg4);
        v20 = env;
        if (xm.k == 0) {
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
        v139 = NativeSupport.raw(a1, xm.class, xm.k);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (xm.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, xm.class, xm.a, arg4);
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
                            case 186:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 97:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 89:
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
        if (((int)(NativeSupport.raw(4118, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 4118, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(4120, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 4120, v111);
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
        if (((int)(NativeSupport.raw(4122, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 4122, v114);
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

    // native EA: 0x46ef429ae450  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = xm.a(arg0);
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

    // native EA: 0x46ef429aead0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xm.class == 0) {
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
        if (xm.class == 0) {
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
        if (((int)(NativeSupport.raw(4119, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 4119, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(4121, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 4121, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(4123, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 4123, v79);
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
            super.<init>(v86, xm.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef429afc80  (()V)
    // lift confidence: low
    private static void _82fbe61c423e0e48f6f6d904565f9fc7() {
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
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v78;
            int v82;
            int v84;
            int v85;
            int v90;
            long v91;
            int v95;
            long v101;
            long v102;
            long v103;
            long v105;
            long v107;
            long v109;
            long v114;
            long v115;
            int v116;
            int v119;
            long v120;
            int v123;
            int v125;
            int v126;
            int v127;
            long v128;
            long v130;
            int v132;
            long v133;
            int v136;
            int v138;
            int v139;
            long v145;
            long v152;
            long v157;
            long v158;
            long v160;
            long v164;
            long v165;
            long v166;
            long v168;
            long v172;
            long v176;
            int v177;
            int v178;
            long v185;
            long v197;
            long v202;
            long v204;
            long v205;
            long v207;
            int v208;
            int v209;
            int v217;
            long v221;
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
            long v243;
            long v244;
            long v263;
            long v266;
            long v269;
            long v272;
            long v278;
            int v279;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            int v295;
            long v306;
            int v307;
            int v313;
            int v314;
            long v315;
            long v317;
            long v319;
            long v320;
            long v322;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v340;
            long v354;
            long v359;
            long v360;
            long v362;
            long v366;
            long v367;
            long v368;
            long v370;
            long v374;
            long v378;
            int v386;
            int v396;
            long v406;
            long v412;
            long v420;
            long v423;
            long v426;
            long v429;
            long v435;
            int v436;
            long v437;
            long v439;
            long v441;
            long v443;
            long v445;
            long v447;
            long v449;
            long v451;
            long v461;
            long v464;
            long v466;
            long v467;
            long v468;
            long v471;
            byte v477;
            byte v478;
            byte v479;
            long v494;
            long v495;
            long v496;
            long v497;
            long v498;
            long v500;
            long v501;
            long v502;
            long v503;
            long v504;
            long v505;
            long v506;
            long v507;
            long v508;
            long v509;
            long v510;
            long v511;
            long v512;
            long v543;
            long v544;
            long v568;
            int v569;
            long v593;
            int v594;
            long v596;
            int v597;
            Object[] v598 = new Object[2];
            Object[] v600 = new Object[2];
            Object[] v602 = new Object[2];
            Object[] v604 = new Object[4];
            Object[] v606 = new Object[4];
            Object[] v608 = new Object[4];
            Object[] v609 = new Object[6];
            Object[] v610 = new Object[10];
            Object[] v613 = new Object[36];
            Object[] v614 = new Object[81];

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
            // goto LABEL_464;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.uy == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xm.class == 0) {
            // goto LABEL_4;
        }
        if (xm.a == 0) {
            // goto LABEL_4;
        }
        xm.a = odd.uy(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (xm.k == 0) {
            // goto LABEL_4;
        }
        xm.k = new Object[(int)54];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (xm.n == 0) {
            // goto LABEL_4;
        }
        xm.n = new String[(int)54];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xm.a == 0) {
            // goto LABEL_4;
        }
        xm.a();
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
            // goto LABEL_464;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xm.class == 0) {
            // goto LABEL_4;
        }
        if (xm.d == 0) {
            // goto LABEL_4;
        }
        xm.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xm.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = xm.a ^ 0x26C7BDDE49A9;
        if (((int)(NativeSupport.raw(4147, v512))) != 0) {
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
            v512 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v512);
            v31 = sub_46EF4360ED20(env, 4147, v51);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(4149, v511))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v511 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v511);
            v36 = sub_46EF4360ED20(env, 4149, v54);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v42 = HIBYTE(xm.a);
            v461 = (int)(((int)(v42 >>> 32)) >>> 32);
            v498 = (byte)v42;
            v461 = (byte)v42;
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_467:
                // label LABEL_465:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v461);
            while (1) {
                v461 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v40 == 0) {
                    break;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_467;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v461);
                if (0 >= 0xFF) {
                    v596 = Cipher.getInstance(v31);
                    v597 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v597;
                } else {
                    v56 = 0 + 1;
                }
                if (8 == 64) {
                    if (v40 == 0) {
                        break;
                    }
                    super.<init>(v40);
                    if ((SecretKeyFactory.getInstance(v36)) == 0) {
                        break;
                    }
                    v65 = new IvParameterSpec();
                    if (v65 != 0) {
                        if (v65 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v596 == 0) {
                            break;
                        }
                        v596.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v65);
                        v72 = new String[(int)7];
                        if (v72 != 0) {
                            if (((int)(NativeSupport.raw(4151, v510))) != 0) {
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
                                v75 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v510 = v75.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v77 = NewGlobalRef(v510);
                                v74 = sub_46EF4360ED20(env, 4151, v77);
                            }
                            v78 = sub_46EF4360F510(env, v74);
                            // label LABEL_95:
                            v464 = v56;
                            v90 = (-1) + 1;
                            v91 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v91 = (32 + (-1)) + 1;
                            if (v74 == 0) {
                                break;
                            }
                            while (1) {
                                v466 = v464;
                                v471 = 0;
                                v467 = v78;
                                v101 = v74.substring((-1) + 1, v91);
                                if (((int)(NativeSupport.raw(4266, v508))) != 0) {
                                } else {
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
                                    v508 = v103.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v105 = NewGlobalRef(v508);
                                    v102 = sub_46EF4360ED20(env, 4266, v105);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v101 == 0) {
                                    // goto LABEL_464;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v107 = v101.getBytes(v102);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v35 == 0) {
                                    // goto LABEL_464;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v109 = v35.doFinal(v107);
                                if (xm.class == 0) {
                                    break;
                                }
                                if (xm.a == 0) {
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
                                if ((xm.a(v35.doFinal(v107))) == 0) {
                                    // goto LABEL_464;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v115 = xm.a(v35.doFinal(v107)).intern();
                                if (((int)v466) >= 0xFF) {
                                    v114 = -1;
                                } else {
                                    v116 = v466 + 1;
                                }
                                v468 = v116;
                                if (((int)v114) != 0) {
                                    if (v72 == 0) {
                                        // goto LABEL_464;
                                    }
                                    v72[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v119 = v90 + 32;
                                    if ((v90 + 32) < ((int)v467)) {
                                        v136 = v90 + 32;
                                        if (v74 == 0) {
                                            // goto LABEL_464;
                                        }
                                        v138 = v471 + 1;
                                        v139 = v74.charAt(v119);
                                        v82 = v468 + 1;
                                        v84 = v74.charAt(v119);
                                        v85 = v471 + 1;
                                        if (((int)v468) == 255) {
                                        }
                                        // goto LABEL_95;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(4265, v509))) != 0) {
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
                                        v128 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v509 = v128.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v130 = NewGlobalRef(v509);
                                        v120 = sub_46EF4360ED20(env, 4265, v130);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v126 = sub_46EF4360F510(env, v120);
                                } else {
                                    if (v72 == 0) {
                                        // goto LABEL_464;
                                    }
                                    v72[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v90 + 32) >= ((int)v467)) {
                                        if (xm.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (xm.b == 0) {
                                            // goto LABEL_4;
                                        }
                                        xm.b = v72;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (ConcurrentHashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v145 = new ConcurrentHashMap();
                                        if (v145 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v145 == 0) {
                                            // goto LABEL_464;
                                        }
                                        super.<init>();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (xm.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (xm.c == 0) {
                                            // goto LABEL_4;
                                        }
                                        xm.c = v145;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (HashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v152 = new HashMap();
                                        if (v152 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v152 == 0) {
                                            // goto LABEL_464;
                                        }
                                        super.<init>(13);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (xm.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (xm.h == 0) {
                                            // goto LABEL_4;
                                        }
                                        xm.h = v152;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(4267, v507))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v158 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v507 = v158.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v160 = NewGlobalRef(v507);
                                            v157 = sub_46EF4360ED20(env, 4267, v160);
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
                                        v164 = Cipher.getInstance(v157);
                                        if (((int)(NativeSupport.raw(4268, v506))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v166 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v506 = v166.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v168 = NewGlobalRef(v506);
                                            v165 = sub_46EF4360ED20(env, 4268, v168);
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
                                        v172 = new byte[8];
                                        if (v172 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v461 = __PAIR64__((int)(v42 >>> 32), v498);
                                        if ((((int)0) >= v172.length) || (((int)0) < 0)) {
                                            // goto LABEL_467;
                                        }
                                        NativeSupport.setByteArrayRegion(v172, (int)0, 1, v461);
                                        while (1) {
                                            v467 = 1;
                                            v185 = ((long)(v30 << 8)) >> 56;
                                            v461 = (int)(((int)(v185 >>> 32)) >>> 32);
                                            v461 = (byte)v185;
                                            if (v172 == 0) {
                                                // goto LABEL_464;
                                            }
                                            if ((((int)1) >= v172.length) || (((int)1) < 0)) {
                                                // goto LABEL_467;
                                            }
                                            NativeSupport.setByteArrayRegion(v172, (int)1, 1, v461);
                                            if (v468 >= 0xFF) {
                                                v593 = Cipher.getInstance(v157);
                                                v594 = SecretKeyFactory.getInstance(v165);
                                                SecretKeyFactory.getInstance(v165) = v594;
                                            } else {
                                                ++v178;
                                            }
                                            v177 = v467 + 1;
                                            v176 = 8 + 8;
                                            v468 = 0;
                                            if (v176 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v172 == 0) {
                                                    // goto LABEL_464;
                                                }
                                                super.<init>(v172);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v165)) == 0) {
                                                    // goto LABEL_464;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v197 = new IvParameterSpec();
                                                if (v197 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v197 == 0) {
                                                    // goto LABEL_464;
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
                                                if (v593 == 0) {
                                                    // goto LABEL_464;
                                                }
                                                v593.init(2, SecretKeyFactory.getInstance(v165).generateSecret(v172), v197);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v202 = new long[38];
                                                if (v202 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(4269, v505))) != 0) {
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
                                                    v205 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v505 = v205.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v207 = NewGlobalRef(v505);
                                                    v204 = sub_46EF4360ED20(env, 4269, v207);
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v208 = sub_46EF4360F510(env, v204);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // label LABEL_235:
                                                v464 = v208;
                                                v467 = 8;
                                                if (self.substring == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v204 == 0) {
                                                    // goto LABEL_464;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(4270, v504))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v222 = NativeSupport.newString(stack);
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v504 = v222.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224 = NewGlobalRef(v504);
                                                    v221 = sub_46EF4360ED20(env, 4270, v224);
                                                }
                                                if (self.getBytes == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((v204.substring(0, 8)) != 0) {
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v226 = v204.substring(0, 8).getBytes(v221);
                                                    if (v226 != 0) {
                                                        if ((((int)0) < v226.length) && (((int)0) >= 0)) {
                                                            v228 = GetPrimitiveArrayCritical(v226, 0);
                                                            ReleasePrimitiveArrayCritical(v226, v228, 2);
                                                            if ((((int)1) < v226.length) && (((int)1) >= 0)) {
                                                                v230 = GetPrimitiveArrayCritical(v226, 0);
                                                                ReleasePrimitiveArrayCritical(v226, v230, 2);
                                                                if ((((int)2) < v226.length) && (((int)2) >= 0)) {
                                                                    v232 = GetPrimitiveArrayCritical(v226, 0);
                                                                    ReleasePrimitiveArrayCritical(v226, v232, 2);
                                                                    if ((((int)3) < v226.length) && (((int)3) >= 0)) {
                                                                        v234 = GetPrimitiveArrayCritical(v226, 0);
                                                                        ReleasePrimitiveArrayCritical(v226, v234, 2);
                                                                        if ((((int)4) < v226.length) && (((int)4) >= 0)) {
                                                                            v236 = GetPrimitiveArrayCritical(v226, 0);
                                                                            ReleasePrimitiveArrayCritical(v226, v236, 2);
                                                                            if ((((int)5) < v226.length) && (((int)5) >= 0)) {
                                                                                v238 = GetPrimitiveArrayCritical(v226, 0);
                                                                                ReleasePrimitiveArrayCritical(v226, v238, 2);
                                                                                if ((((int)6) < v226.length) && (((int)6) >= 0)) {
                                                                                    v240 = GetPrimitiveArrayCritical(v226, 0);
                                                                                    ReleasePrimitiveArrayCritical(v226, v240, 2);
                                                                                    if ((((int)7) < v226.length) && (((int)7) >= 0)) {
                                                                                        v242 = GetPrimitiveArrayCritical(v226, 0);
                                                                                        ReleasePrimitiveArrayCritical(v226, v242, 2);
                                                                                        v243 = LOBYTE(*(v242 + ((int)7)));
                                                                                        v244 = new byte[8];
                                                                                        if (v244 == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v471 = 0 + 1;
                                                                                        while (1) {
                                                                                            v495 = v467;
                                                                                            v494 = v464;
                                                                                            v497 = v471;
                                                                                            v461 = (int)(SHIBYTE(v243));
                                                                                            if (((int)0) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)0, 1, v461, String.class);
                                                                                            v461 = (int)(SBYTE6(v243));
                                                                                            if (((int)1) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)1, 1, v461);
                                                                                            v461 = (int)(SBYTE5(v243));
                                                                                            if (((int)2) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)2, 1, v461);
                                                                                            v263 = (int)(v243 >>> 32);
                                                                                            v263 = SBYTE4(v243);
                                                                                            if (((int)3) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)3, 1, v263);
                                                                                            v266 = v243 >> 24;
                                                                                            v266 = SBYTE3(v243);
                                                                                            if (((int)4) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)4, 1, v266);
                                                                                            v269 = v243 >> 16;
                                                                                            v269 = SBYTE2(v243);
                                                                                            if (((int)5) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)5, 1, v269);
                                                                                            v272 = v243 >> 8;
                                                                                            v272 = SBYTE1(v243);
                                                                                            if (((int)6) >= v244.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)6, 1, v272);
                                                                                            v461 = (int)(((int)(v243 >>> 32)) >>> 32);
                                                                                            v461 = (byte)v243;
                                                                                            if ((((int)7) >= v244.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v244, (int)7, 1, v461);
                                                                                            if (Cipher.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.doFinal == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v164 == 0) {
                                                                                                // goto LABEL_464;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v278 = v164.doFinal(v244);
                                                                                            if ((v164.doFinal(v244)) == 0) {
                                                                                                // goto LABEL_464;
                                                                                            }
                                                                                            v279 = v164.doFinal(v244).length;
                                                                                            if (((int)0) >= v279) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v280 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v280, 2);
                                                                                            if (((int)1) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v282 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v282, 2);
                                                                                            if (((int)2) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v284 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v284, 2);
                                                                                            if (((int)3) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v286 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v286, 2);
                                                                                            if (((int)4) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v288 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v288, 2);
                                                                                            if (((int)5) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v290 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v290, 2);
                                                                                            if (((int)6) >= v278.length) {
                                                                                                break;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                break;
                                                                                            }
                                                                                            v292 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v292, 2);
                                                                                            if ((((int)7) >= v278.length) || (((int)7) < 0)) {
                                                                                                break;
                                                                                            }
                                                                                            v294 = GetPrimitiveArrayCritical(v278, 0);
                                                                                            ReleasePrimitiveArrayCritical(v278, v294, 2);
                                                                                            if (v468 >= 0xFF) {
                                                                                            } else {
                                                                                                v295 = v468 + 1;
                                                                                            }
                                                                                            v471 = v295;
                                                                                            if (((int)(LOBYTE(*(v242 + ((int)7))))) != 0) {
                                                                                                if (v202 == 0) {
                                                                                                    // goto LABEL_464;
                                                                                                }
                                                                                                if ((((int)0) >= v202.length) || (((int)0) < 0)) {
                                                                                                    // goto LABEL_467;
                                                                                                }
                                                                                                v544 = LOBYTE(*(v242 + ((int)7)));
                                                                                                SetLongArrayRegion(v202, (int)0, 1, v544, Cipher.class);
                                                                                                if (((int)v495) < ((int)v494)) {
                                                                                                    if (((int)v471) == 255) {
                                                                                                    } else {
                                                                                                        v209 = v471 + 1;
                                                                                                    }
                                                                                                    v217 = v495 + 8;
                                                                                                    // goto LABEL_235;
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(4271, v503))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v315 = NativeSupport.newString(stack);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v503 = v315.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v317 = NewGlobalRef(v503);
                                                                                                    v306 = sub_46EF4360ED20(env, 4271, v317);
                                                                                                }
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v313 = sub_46EF4360F510(env, v306);
                                                                                            } else {
                                                                                                if ((sub_46EF4360F510(env, v306)) == 0) {
                                                                                                    // goto LABEL_464;
                                                                                                }
                                                                                                v307 = sub_46EF4360F510(env, v306).length;
                                                                                                if ((((int)v306) >= v307) || (((int)v306) < 0)) {
                                                                                                    // goto LABEL_467;
                                                                                                }
                                                                                                v543 = v495 + 8;
                                                                                                SetLongArrayRegion(v202, (int)v306, 1, v543, String.class);
                                                                                                if (((int)v495) >= ((int)v494)) {
                                                                                                    if (xm.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (xm.f == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    xm.f = v202;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (ConcurrentHashMap.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v354 = new ConcurrentHashMap();
                                                                                                    if (v354 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self. >= init>) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v354 == 0) {
                                                                                                        // goto LABEL_464;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (xm.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (xm.g == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    xm.g = v354;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(4276, v501))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v360 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v501 = v360.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v362 = NewGlobalRef(v501);
                                                                                                        v359 = sub_46EF4360ED20(env, 4276, v362);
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
                                                                                                    v366 = Cipher.getInstance(v359);
                                                                                                    if (((int)(NativeSupport.raw(4278, v500))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        v368 = NativeSupport.newString(&4522052);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v500 = v368.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v370 = NewGlobalRef(v500);
                                                                                                        v367 = sub_46EF4360ED20(env, 4278, v370);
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
                                                                                                    v374 = new byte[8];
                                                                                                    if (v374 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v461 = __PAIR64__((int)(v42 >>> 32), v498);
                                                                                                    if ((((int)0) >= v374.length) || (((int)0) < 0)) {
                                                                                                        // goto LABEL_467;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v374, (int)0, 1, v461);
                                                                                                    v498 = v471;
                                                                                                    while (1) {
                                                                                                        v496 = 1;
                                                                                                        v461 = (int)((byte)(((long)(v30 << 8)) >> 56));
                                                                                                        if (v374 == 0) {
                                                                                                            // goto LABEL_464;
                                                                                                        }
                                                                                                        if ((((int)1) >= v374.length) || (((int)1) < 0)) {
                                                                                                            // goto LABEL_467;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v374, (int)1, 1, v461);
                                                                                                        if (v498 >= 0xFF) {
                                                                                                            v568 = Cipher.getInstance(v359);
                                                                                                            v569 = SecretKeyFactory.getInstance(v367);
                                                                                                            SecretKeyFactory.getInstance(v367) = v569;
                                                                                                        } else {
                                                                                                            v396 = v498 + 1;
                                                                                                        }
                                                                                                        v386 = v496 + 1;
                                                                                                        v378 = 8 + 8;
                                                                                                        v497 = v396;
                                                                                                        v498 = v396;
                                                                                                        if (v378 == 64) {
                                                                                                            if (DESKeySpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v374 == 0) {
                                                                                                                // goto LABEL_464;
                                                                                                            }
                                                                                                            super.<init>(v374);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (SecretKeyFactory.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.generateSecret == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if ((SecretKeyFactory.getInstance(v367)) == 0) {
                                                                                                                // goto LABEL_464;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v406 = new IvParameterSpec();
                                                                                                            if (v406 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                            if (IvParameterSpec.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self. >= init>) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v406 == 0) {
                                                                                                                // goto LABEL_464;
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
                                                                                                            if (v568 == 0) {
                                                                                                                // goto LABEL_464;
                                                                                                            }
                                                                                                            v568.init(2, SecretKeyFactory.getInstance(v367).generateSecret(v374), v406);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v412 = new byte[8];
                                                                                                            if (v412 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)0) >= v412.length) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            if (((int)0) < 0) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            v479 = (int)(SHIBYTE(0x15D4A100630C5D8D));
                                                                                                            NativeSupport.setByteArrayRegion(v412, (int)0, 1, v479, Cipher.class);
                                                                                                            if (((int)1) >= v412.length) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            if (((int)1) < 0) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            v478 = (int)(SBYTE6(0x15D4A100630C5D8D));
                                                                                                            NativeSupport.setByteArrayRegion(v412, (int)1, 1, v478);
                                                                                                            if (((int)2) >= v412.length) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            if (((int)2) < 0) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            v477 = (int)(SBYTE5(0x15D4A100630C5D8D));
                                                                                                            NativeSupport.setByteArrayRegion(v412, (int)2, 1, v477);
                                                                                                            v420 = (int)(0x15D4A100630C5D8D >>> 32);
                                                                                                            v420 = SBYTE4(0x15D4A100630C5D8D);
                                                                                                            if (((int)3) >= v412.length) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            if (((int)3) < 0) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v412, (int)3, 1, v420);
                                                                                                            v423 = 0x15D4A100630C5D8D >> 24;
                                                                                                            v423 = SBYTE3(0x15D4A100630C5D8D);
                                                                                                            if (((int)4) >= v412.length) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            if (((int)4) < 0) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v412, (int)4, 1, v423);
                                                                                                            v426 = 0x15D4A100630C5D8D >> 16;
                                                                                                            v426 = SBYTE2(0x15D4A100630C5D8D);
                                                                                                            if (((int)5) >= v412.length) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            if (((int)5) < 0) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v412, (int)5, 1, v426);
                                                                                                            v429 = 0x15D4A100630C5D8D >> 8;
                                                                                                            v429 = SBYTE1(0x15D4A100630C5D8D);
                                                                                                            if (((int)6) >= v412.length) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            if (((int)6) < 0) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v412, (int)6, 1, v429);
                                                                                                            if ((((int)7) >= v412.length) || (((int)7) < 0)) {
                                                                                                                // goto LABEL_467;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v412, (int)7, 1, &0x15D4A100630C5D8D);
                                                                                                            if (Cipher.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v366 == 0) {
                                                                                                                // goto LABEL_464;
                                                                                                            }
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v435 = v366.doFinal(v412);
                                                                                                            if ((v366.doFinal(v412)) == 0) {
                                                                                                                // goto LABEL_464;
                                                                                                            }
                                                                                                            v436 = v366.doFinal(v412).length;
                                                                                                            if ((((int)0) < v436) && (((int)0) >= 0)) {
                                                                                                                v437 = GetPrimitiveArrayCritical(v435, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v435, v437, 2);
                                                                                                                if ((((int)1) < v435.length) && (((int)1) >= 0)) {
                                                                                                                    v439 = GetPrimitiveArrayCritical(v435, 0);
                                                                                                                    ReleasePrimitiveArrayCritical(v435, v439, 2);
                                                                                                                    if ((((int)2) < v435.length) && (((int)2) >= 0)) {
                                                                                                                        v441 = GetPrimitiveArrayCritical(v435, 0);
                                                                                                                        ReleasePrimitiveArrayCritical(v435, v441, 2);
                                                                                                                        if ((((int)3) < v435.length) && (((int)3) >= 0)) {
                                                                                                                            v443 = GetPrimitiveArrayCritical(v435, 0);
                                                                                                                            ReleasePrimitiveArrayCritical(v435, v443, 2);
                                                                                                                            if ((((int)4) < v435.length) && (((int)4) >= 0)) {
                                                                                                                                v445 = GetPrimitiveArrayCritical(v435, 0);
                                                                                                                                ReleasePrimitiveArrayCritical(v435, v445, 2);
                                                                                                                                if ((((int)5) < v435.length) && (((int)5) >= 0)) {
                                                                                                                                    v447 = GetPrimitiveArrayCritical(v435, 0);
                                                                                                                                    ReleasePrimitiveArrayCritical(v435, v447, 2);
                                                                                                                                    if ((((int)6) < v435.length) && (((int)6) >= 0)) {
                                                                                                                                        v449 = GetPrimitiveArrayCritical(v435, 0);
                                                                                                                                        ReleasePrimitiveArrayCritical(v435, v449, 2);
                                                                                                                                        if ((((int)7) < v435.length) && (((int)7) >= 0)) {
                                                                                                                                            v451 = GetPrimitiveArrayCritical(v435, 0);
                                                                                                                                            ReleasePrimitiveArrayCritical(v435, v451, 2);
                                                                                                                                            if (((int)(v497 - 255)) <= 0xFFFFFEFF) {
                                                                                                                                            }
                                                                                                                                            xm.j = 0x15D4A100630C5D8D;
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            // goto LABEL_467;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (((int)v164) == 255) {
                                                                                                } else {
                                                                                                    v314 = v164 + 1;
                                                                                                }
                                                                                            }
                                                                                            v494 = v314;
                                                                                            v464 = v109;
                                                                                            v495 = v109 + 8;
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.substring == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v164 == 0) {
                                                                                                // goto LABEL_464;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(4272, v502))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v320 = NativeSupport.newString(stack);
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v502 = v320.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v322 = NewGlobalRef(v502);
                                                                                                v319 = sub_46EF4360ED20(env, 4272, v322);
                                                                                            }
                                                                                            if (self.getBytes == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if ((v164.substring(v109, v109 + 8)) == 0) {
                                                                                                // goto LABEL_464;
                                                                                            }
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v226 = v164.substring(v109, v109 + 8).getBytes(v319);
                                                                                            if (v226 == 0) {
                                                                                                // goto LABEL_464;
                                                                                            }
                                                                                            if (((int)0) >= v226.length) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            if (((int)0) < 0) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            v325 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v325, 2);
                                                                                            if (((int)1) >= v226.length) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            if (((int)1) < 0) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            v327 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v327, 2);
                                                                                            if (((int)2) >= v226.length) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            if (((int)2) < 0) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            v329 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v329, 2);
                                                                                            if (((int)3) >= v226.length) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            if (((int)3) < 0) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            v331 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v331, 2);
                                                                                            if (((int)4) >= v226.length) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            if (((int)4) < 0) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            v333 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v333, 2);
                                                                                            if (((int)5) >= v226.length) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            if (((int)5) < 0) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            v335 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v335, 2);
                                                                                            if (((int)6) >= v226.length) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            if (((int)6) < 0) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            v337 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v337, 2);
                                                                                            if ((((int)7) >= v226.length) || (((int)7) < 0)) {
                                                                                                // goto LABEL_467;
                                                                                            }
                                                                                            v339 = GetPrimitiveArrayCritical(v226, 0);
                                                                                            ReleasePrimitiveArrayCritical(v226, v339, 2);
        // [invalid target] (int)((LOWORD(*(v337 + ((int)6)))) << 8) = (LOBYTE(*(v339 + ((int)7)))) | ((int)((int)((LOWORD(*(v337 + ((int)6)))) << 8)));
                                                                                            v340 = (int)((LOWORD(*(v337 + ((int)6)))) << 8);
                                                                                            v471 = v497 + 1;
                                                                                            v496 = new byte[8];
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
                                                        // goto LABEL_467;
                                                    }
                                                }
                                                // goto LABEL_464;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v164 == 0) {
                                        // goto LABEL_464;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v123 = v164.charAt(v90 + 32);
                                    if (((int)v109) == 255) {
                                    } else {
                                        v127 = v109 + 1;
                                        v125 = v164.charAt(v90 + 32);
                                    }
                                }
                                v464 = v127;
                                v132 = v278 + 1;
                                v133 = (int)(((int)(v132 >>> 32)) >>> 32);
                                v133 = v125 + v132;
                                if (v164 == 0) {
                                    // goto LABEL_464;
                                }
                                v95 = v471 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_464:
            // goto LABEL_465;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
