package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/P5
public class P5 {

    private static int f; // I
    public LA t; // La/LA;
    public LA H; // La/LA;
    public LM G; // La/LM;
    public HO T; // La/HO;
    private boolean Y; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public P5(Uj arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e74c180  ((Ljava/lang/String;)V)
    // lift confidence: low
    public void c(String arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v30;
            long v33;
            long v35;
            long v42;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v67;
            long v69;
            long v73;
            long v75;
            long v76;
            long v77;

        v10 = P5.a ^ 0x24575A8705CB;
        if (((int)(NativeSupport.raw(70469, v76))) == 0) {
            v33 = Object.lookup();
            return;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v75 = v33.findStatic();
            return;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v33;
            v56[1] = "\u00e3";
            v56[2] = v54;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(env, 70469, v62);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if ((v22 == 0) || (arg0 != 0)) {
            v73 = r.m(arg0);
            if ((v22 == 0) || (v73 != 0)) {
                // goto LABEL_21;
            }
        }
        if (((int)(NativeSupport.raw(70481, v77))) != 0) {
        } else {
            v67 = NativeSupport.newString(0);
            v77 = v67.intern();
            v69 = NewGlobalRef(v77);
            v24 = sub_46EF4360ED20(env, 70481, v69);
        }
        // label LABEL_21:
        self.i(v24);
        return;
        v30 = Long.valueOf(P5.a ^ 0x3589FF8FACFE);
        // [invalid target] P5.a ^ 0x3589FF8FACFE[0] = /*value unresolved*/ null;
        self.v(P5.a ^ 0x3589FF8FACFE);
        return;
    }

    // native EA: 0x46ef3e74d0f0  (()Ljava/lang/String;)
    // lift confidence: low
    public String k() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            int v56;
            long v58;
            long v60;
            long v67;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v92;
            long v94;
            long v101;
            long v106;
            long v109;
            long v117;
            long v119;
            long v125;
            long v126;
            long v132;
            long v134;
            long v137;
            long v138;
            long v140;
            byte v142;
            long v146;
            long v147;
            long v153;
            long v154;
            long v158;
            long v160;
            long v161;
            long v165;
            long v166;
            long v170;
            long v171;
            long v177;
            long v178;
            long v182;
            long v184;
            long v185;
            byte v186;
            long v188;
            long v195;
            long v197;
            long v203;
            long v204;
            long v209;
            long v211;
            long v214;
            long v216;
            long v222;
            long v224;
            long v226;
            long v227;
            long v233;
            long v234;
            long v238;
            long v240;
            long v241;
            long v244;
            long v249;
            long v250;
            long v254;
            long v257;
            long v259;
            long v266;
            long v271;
            long v280;
            long v282;
            long v288;
            long v290;
            long v292;
            long v293;
            long v296;
            long v300;
            long v302;
            long v309;
            long v310;
            long v315;
            long v317;
            long v320;
            long v322;
            long v328;
            long v330;
            long v337;
            long v339;
            long v345;
            long v346;
            long v351;
            long v353;
            long v356;
            long v358;
            long v364;
            long v367;
            long v372;
            long v373;
            long v377;
            long v379;
            long v381;
            long v388;
            long v393;
            long v402;
            long v404;
            long v410;
            long v412;
            long v414;
            long v417;
            long v419;
            long v421;
            long v423;
            long v427;
            long v430;
            long v432;
            long v436;
            long v437;
            long v438;
            long v441;

        if (P5.class == 0) {
            // goto LABEL_4;
        }
        if (P5.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = P5.a ^ 0x33AEA541A6C3;
        if (((int)(NativeSupport.raw(70487, v436))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v58 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v60 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v60[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v60[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v60[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v67 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v441 = v58.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v72 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v83 = new Object[3];
            v83[0] = v58;
            v83[1] = "\u00e3";
            v83[2] = v81;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v436 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v436 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v89 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 70487, v89);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v9 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v14 = Long.valueOf();
        v9[0] = v14;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v9[1] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v19 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (P5.class == 0) {
            // goto LABEL_4;
        }
        if (self.t == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(70489, v436))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v92 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v94 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v94[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v94[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v94[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v101 = MethodType.methodType();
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
            v92.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v106 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v109 = env;
            NativeSupport.raw(a1, v106, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v106[1] = Long.TYPE;
            v106[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v117 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v119 = new Object[3];
            v119[0] = v92;
            v119[1] = "\u00ea";
            v119[2] = v117;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v436 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v436 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v125 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 70489, v125);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v22 = new Object[3];
        v22[0] = self.t;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v27 = Long.valueOf();
        v22[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v28 = Long.valueOf();
        v22[2] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CharSequence.class == 0) {
            // goto LABEL_4;
        }
        if (self.toString == 0) {
            // goto LABEL_4;
        }
        if (v32 == 0) {
            // goto LABEL_271;
        }
        v438 = v32.toString();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.trim == 0) {
            // goto LABEL_4;
        }
        if (v438 == 0) {
            // goto LABEL_271;
        }
        v438 = v438.trim();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (r.class == 0) {
            // goto LABEL_4;
        }
        if (r.s == 0) {
            // goto LABEL_4;
        }
        v437 = r.s();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v437 == 0) {
            // goto LABEL_271;
        }
        v437 = v437.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v437 == 0) {
                // goto LABEL_271;
            }
            v437 = (int)(v437.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v437) == 0) {
                if (0 == 0) {
                    return null;
                }
                v126 = env;
                // goto LABEL_139;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v437 == 0) {
                // goto LABEL_271;
            }
            v437 = v437.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if ((v437 instanceof String) == 0) {
                // goto LABEL_272;
            }
            if (r.class == 0) {
                // goto LABEL_4;
            }
            if (r.m == 0) {
                // goto LABEL_4;
            }
            v437 = r.m(v437);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v19 == 0) {
                // goto LABEL_137;
            }
            if (String.class == 0) {
                break;
            }
            if (self.equalsIgnoreCase == 0) {
                // goto LABEL_147;
            }
            if (v437 == 0) {
                v137 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_147:
                    v138 = NativeSupport.exceptionOccurred();
                } else {
                    v138 = NativeSupport.raw(a1);
                }
                v140 = env;
                if (Pl.class == 0) {
                    // goto LABEL_195;
                }
                if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
                    v142 = v138 instanceof Pl;
                    // goto LABEL_236;
                }
                // label LABEL_153:
                if (((int)(NativeSupport.raw(70493, v436))) != 0) {
                    // label LABEL_154:
                    v146 = env;
                    v147 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v147[0] = v138;
                    v153 = Long.valueOf();
                    v147[1] = v153;
                    v154 = Long.valueOf();
                    v147[2] = v154;
                    v158 = InternalUtil.invokeSpread();
                    if (v158 != 0) {
                        Throw();
                        // goto LABEL_171;
                    }
                    v412 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_171;
                    v161 = NativeSupport.raw(a1);
                    // label LABEL_234:
                    v224 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_373;
                    }
                    v142 = NativeSupport.raw(a1, v161, Pl.class);
                    // label LABEL_236:
                    if (v142 != 0) {
                        // goto LABEL_237;
                    }
                    // goto LABEL_202;
                    // label LABEL_171:
                    v161 = NativeSupport.exceptionOccurred();
                    // goto LABEL_234;
                    // label LABEL_233:
                    v161 = NativeSupport.raw(a1);
                    // goto LABEL_234;
                }
                if (Object.class == 0) {
                    // goto LABEL_171;
                }
                if (lookup == 0) {
                    // goto LABEL_171;
                }
                v160 = Object.lookup();
                // goto LABEL_171;
                v146 = env;
                if (Class.class == 0) {
                    // goto LABEL_233;
                }
                v188 = NativeSupport.raw(a1, 3, Class.class, 0);
                v146 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_233;
                }
                NativeSupport.raw(a1, v188, 0, MethodHandles.Lookup.class);
                v146 = env;
                if (String.class == 0) {
                    // goto LABEL_233;
                }
                NativeSupport.raw(a1, v188, 1, String.class);
                v146 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_233;
                }
                NativeSupport.raw(a1, v188, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_171;
                }
                v195 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                // goto LABEL_171;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_171;
                }
                v197 = env;
                if (self.findStatic == 0) {
                    v161 = NativeSupport.raw(a1);
                    // goto LABEL_234;
                }
                v427 = NativeSupport.raw(a1, aBxes);
                v441 = v160.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                if (Pl.class == 0) {
                    // goto LABEL_407;
                }
                v203 = env;
                v204 = NativeSupport.raw(a1, 3, Class.class, 0, v427, v195, MethodHandles.Lookup.class);
                v203 = env;
                NativeSupport.raw(a1, v204, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_232;
                }
                v209 = env;
                if (Long.TYPE == 0) {
                    v222 = NativeSupport.raw(a1);
                    // goto LABEL_414;
                }
                v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v204[1] = v211;
                v204[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_232;
                }
                v214 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                v203 = env;
                v216 = NativeSupport.raw(a1, 3, Object.class, 0, v204);
                v216[0] = v160;
                v216[1] = "\u00e3";
                v216[2] = v214;
                v436 = InternalUtil.invokeMethodHandle();
                v436 = InternalUtil.spreadOf();
                v417 = NewGlobalRef(v436);
                v436 = sub_46EF4360ED20(a1, 70493, v417);
                // goto LABEL_154;
                // label LABEL_232:
                v222 = NativeSupport.exceptionOccurred();
                // label LABEL_414:
                if ((v222 instanceof Pl) != 0) {
                    // goto LABEL_238;
                }
                // goto LABEL_428;
                v222 = NativeSupport.raw(a1);
                // goto LABEL_414;
            }
            v437 = v222.equalsIgnoreCase(&0x7830581FDF167185);
            if (NativeSupport.hasException()) {
                v132 = NativeSupport.exceptionOccurred();
                v140 = env;
                if (Pl.class == 0) {
                    // goto LABEL_195;
                }
                if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                    if ((v132 instanceof Pl) != 0) {
                        // goto LABEL_237;
                    }
                    // goto LABEL_202;
                }
                // goto LABEL_153;
            }
            if (((int)v437) != 0) {
                // goto LABEL_136;
            }
            if (v437 == 0) {
                // goto LABEL_72;
            }
            if (String.class == 0) {
                v132 = NativeSupport.exceptionOccurred();
                v140 = env;
                if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                    if ((v132 instanceof Pl) == 0) {
                        // goto LABEL_202;
                    }
                    // goto LABEL_360;
                }
                // label LABEL_181:
                if (((int)(NativeSupport.raw(70499, v436))) != 0) {
                    // label LABEL_182:
                    v170 = env;
                    v171 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v171[0] = v132;
                    v177 = Long.valueOf();
                    v171[1] = v177;
                    v178 = Long.valueOf();
                    v171[2] = v178;
                    v182 = InternalUtil.invokeSpread();
                    if (v182 != 0) {
                        Throw();
                        // goto LABEL_200;
                    }
                    v414 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_200;
                    v185 = NativeSupport.raw(a1);
                    // label LABEL_357:
                    v224 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_373;
                    }
                    v186 = NativeSupport.raw(a1, v185, Pl.class);
                    // label LABEL_359:
                    if (v186 == 0) {
                        // goto LABEL_202;
                    }
                    // label LABEL_360:
                    // label LABEL_361:
                    if (((int)(NativeSupport.raw(70501, v436))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v379 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v381 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v381[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v381[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v381[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v388 = MethodType.methodType();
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
                        v379.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v393 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v393[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v393[1] = Long.TYPE;
                        v393[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v402 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v404 = new Object[3];
                        v404[0] = v379;
                        v404[1] = "\u00e3";
                        v404[2] = v402;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v436 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v436 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v410 = NewGlobalRef(v436);
                        v436 = sub_46EF4360ED20(a1, 70501, v410);
                    }
                    v367 = new Object[3];
                    v367[0] = v185;
                    v372 = Long.valueOf();
                    v367[1] = v372;
                    v373 = Long.valueOf();
                    v367[2] = v373;
                    v377 = InternalUtil.invokeSpread();
                    if (v377 != 0) {
                        // goto LABEL_270;
                    }
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_273;
                    // goto LABEL_4;
                    // label LABEL_200:
                    v185 = NativeSupport.exceptionOccurred();
                    // goto LABEL_357;
                    // label LABEL_356:
                    v185 = NativeSupport.raw(a1);
                    // goto LABEL_357;
                }
                if (Object.class == 0) {
                    // goto LABEL_200;
                }
                if (lookup == 0) {
                    // goto LABEL_200;
                }
                v184 = Object.lookup();
                // goto LABEL_200;
                v170 = env;
                if (Class.class == 0) {
                    // goto LABEL_356;
                }
                v330 = NativeSupport.raw(a1, 3, Class.class, 0);
                v170 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_356;
                }
                NativeSupport.raw(a1, v330, 0, MethodHandles.Lookup.class);
                v170 = env;
                if (String.class == 0) {
                    // goto LABEL_356;
                }
                NativeSupport.raw(a1, v330, 1, String.class);
                v170 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_356;
                }
                NativeSupport.raw(a1, v330, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_200;
                }
                v337 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                // goto LABEL_200;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_200;
                }
                v339 = env;
                if (self.findStatic == 0) {
                    v185 = NativeSupport.raw(a1);
                    // goto LABEL_357;
                }
                v432 = NativeSupport.raw(a1, aBxes);
                v441 = v184.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                v345 = env;
                if (Class.class == 0) {
                    // goto LABEL_406;
                }
                v346 = NativeSupport.raw(a1, 3, Class.class, 0, v432, v337, MethodHandles.Lookup.class);
                v345 = env;
                if (Object.class == 0) {
                    // goto LABEL_406;
                }
                NativeSupport.raw(a1, v346, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_355;
                }
                v351 = env;
                if (Long.TYPE == 0) {
                    v364 = NativeSupport.raw(a1);
                    // goto LABEL_426;
                }
                v353 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v346[1] = v353;
                v346[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_355;
                }
                v356 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_355;
                }
                v345 = env;
                if (Object.class != 0) {
                    v358 = NativeSupport.raw(a1, 3, Object.class, 0, v346);
                    v358[0] = v184;
                    v358[1] = "\u00e3";
                    v358[2] = v356;
                    v436 = InternalUtil.invokeMethodHandle();
                    v436 = InternalUtil.spreadOf();
                    v423 = NewGlobalRef(v436);
                    v436 = sub_46EF4360ED20(a1, 70499, v423);
                    // goto LABEL_182;
                    // label LABEL_355:
                    v364 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_406:
                    v364 = NativeSupport.raw(a1);
                }
                // label LABEL_426:
                if ((v364 instanceof Pl) != 0) {
                    // goto LABEL_361;
                }
                // label LABEL_428:
                Throw(v364);
                // goto LABEL_4;
                // label LABEL_407:
                v132 = NativeSupport.exceptionOccurred();
                // label LABEL_196:
                // goto LABEL_202;
                // label LABEL_195:
                NativeSupport.raw(a1);
                // goto LABEL_196;
            }
            if (self.equalsIgnoreCase == 0) {
                // goto LABEL_178;
            }
            if (v364 == 0) {
                v165 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_178:
                    v166 = NativeSupport.exceptionOccurred();
                } else {
                    v166 = NativeSupport.raw(a1);
                }
                v140 = env;
                if ((NativeSupport.raw(a1, v166, Pl.class)) != 0) {
                    // goto LABEL_181;
                }
                v186 = v166 instanceof Pl;
                // goto LABEL_359;
                // goto LABEL_195;
            }
            v437 = v364.equalsIgnoreCase(&0x7830581FDF167185);
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            if (((int)v437) != 0) {
                // label LABEL_136:
                // label LABEL_137:
                if (0 == 0) {
                    return null;
                }
                v126 = env;
                // label LABEL_139:
                NativeSupport.raw(a1, v437);
                return null;
            }
            // label LABEL_72:
            if (0 >= 0xFF) {
            } else {
                v56 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v132 = NativeSupport.exceptionOccurred();
        v134 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_202;
        }
        if ((NativeSupport.raw(a1, v132, Pl.class)) != 0) {
            // goto LABEL_153;
        }
        if ((v132 instanceof Pl) == 0) {
            // goto LABEL_202;
        }
        // label LABEL_237:
        // label LABEL_238:
        if (((int)(NativeSupport.raw(70494, v436))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_255;
            }
            if (lookup == 0) {
                // goto LABEL_255;
            }
            v240 = Object.lookup();
            // goto LABEL_255;
            v292 = env;
            if (Class.class == 0) {
                // goto LABEL_403;
            }
            v293 = NativeSupport.raw(a1, 3, Class.class, 0);
            v292 = env;
            // label LABEL_403:
            v241 = NativeSupport.raw(a1);
            // goto LABEL_256;
            NativeSupport.raw(a1, v293, 2, v296);
            if (methodType == 0) {
                // goto LABEL_255;
            }
            v300 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_255;
            }
            // goto LABEL_255;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_255;
            }
            v302 = env;
            if (self.findStatic == 0) {
                v241 = NativeSupport.raw(a1);
                // goto LABEL_256;
            }
            v430 = NativeSupport.raw(a1, aBxes);
            v441 = v240.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_255;
            }
            if (Pl.class == 0) {
                // goto LABEL_407;
            }
            v309 = env;
            v310 = NativeSupport.raw(a1, 3, Class.class, 0, v430, v300, MethodHandles.Lookup.class);
            v309 = env;
            NativeSupport.raw(a1, v310, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_329;
            }
            v315 = env;
            if (Long.TYPE == 0) {
                v328 = NativeSupport.raw(a1);
                // label LABEL_421:
                if ((v328 instanceof Pl) != 0) {
                    // goto LABEL_259;
                }
                // goto LABEL_428;
            }
            v317 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v310[1] = v317;
            v310[2] = Long.TYPE;
            // label LABEL_329:
            // goto LABEL_421;
            v309 = env;
            v322 = NativeSupport.raw(a1, 3, Object.class, 0, v310);
            v322[0] = v240;
            v322[1] = "\u00e3";
            v322[2] = v320;
            v436 = InternalUtil.invokeMethodHandle();
            v436 = InternalUtil.spreadOf();
            v421 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 70494, v421);
            // goto LABEL_239;
            // goto LABEL_329;
            v328 = NativeSupport.raw(a1);
            // goto LABEL_421;
        }
        // label LABEL_239:
        v226 = env;
        v227 = NativeSupport.raw(a1, 3, Object.class, 0);
        v227[0] = v328;
        v233 = Long.valueOf();
        v227[1] = v233;
        v234 = Long.valueOf();
        v227[2] = v234;
        v238 = InternalUtil.invokeSpread();
        if (v238 != 0) {
            Throw();
            // goto LABEL_255;
        }
        v419 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_255;
        v241 = NativeSupport.raw(a1);
        // label LABEL_256:
        v224 = env;
        if ((NativeSupport.raw(a1, v241, Pl.class)) != 0) {
            // goto LABEL_258;
        }
        // label LABEL_202:
        Throw(v241);
        // goto LABEL_4;
        // label LABEL_373:
        NativeSupport.raw(a1);
        // goto LABEL_202;
        // label LABEL_255:
        v241 = NativeSupport.exceptionOccurred();
        // goto LABEL_256;
        v132 = NativeSupport.raw(a1);
        v290 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_202;
        }
        if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
            // goto LABEL_202;
        }
        // label LABEL_258:
        // label LABEL_259:
        if (((int)(NativeSupport.raw(70497, v436))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v257 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v259 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v259[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v259[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v259[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v266 = MethodType.methodType();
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
            v257.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v271 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v271[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v271[1] = Long.TYPE;
            v271[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v280 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v282 = new Object[3];
            v282[0] = v257;
            v282[1] = "\u00e3";
            v282[2] = v280;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v436 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v436 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v288 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 70497, v288);
        }
        v244 = new Object[3];
        v244[0] = v132;
        v249 = Long.valueOf();
        v244[1] = v249;
        v250 = Long.valueOf();
        v244[2] = v250;
        v254 = InternalUtil.invokeSpread();
        if (v254 != 0) {
            // label LABEL_270:
            Throw();
            // goto LABEL_4;
        }
        // label LABEL_271:
        // label LABEL_272:
        if (NullPointerException.class == 0) {
            // goto LABEL_4;
        }
        // label LABEL_273:
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3e751d80  ((Ljava/lang/CharSequence;)V)
    // lift confidence: low
    public void i(CharSequence arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x2, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x2, CallVoidMethodA x1, ExceptionCheck x199, ExceptionClear x30, ExceptionOccurred x57, GetBooleanField x1, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x36, IsInstanceOf x25, NewGlobalRef x17, NewObjectArray x72, NewString x1, NewStringU
        return;
    }

    // native EA: 0x46ef3e75d570  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void e(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v31;
            long v35;
            long v39;
            int v41;
            long v44;
            long v45;
            long v47;
            long v49;
            long v51;
            long v57;
            long v58;
            long v62;
            int v64;
            int v65;
            long v67;
            long v69;
            long v75;
            long v83;
            long v96;
            long v98;
            long v104;
            long v106;
            long v110;
            long v115;
            long v116;
            long v124;
            long v126;
            long v129;
            long v135;
            long v138;
            long v144;
            long v147;
            long v149;
            long v155;
            long v157;
            long v159;
            long v162;
            long v167;
            long v177;
            long v179;
            long v186;
            long v188;
            long v192;
            long v195;
            long v198;
            long v199;
            long v202;
            long v204;
            long v210;
            long v211;
            long v215;
            long v218;
            long v220;
            long v227;
            long v232;
            long v235;
            long v243;
            long v245;
            long v251;
            long v253;
            long v255;
            long v256;
            long v262;
            long v266;
            long v271;
            long v273;
            long v279;
            long v282;
            long v284;
            long v290;
            long v301;
            long v302;
            long v303;
            long v305;

        if (arg0 == 0) {
            // goto LABEL_110;
        }
        if (arg0.length <= 0) {
            // goto LABEL_110;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_110:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_195;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(70504, v301))) == 0) {
            v124 = Object.lookup();
            return;
            v126 = new Class[3];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
            v126[1] = String.class;
            v126[2] = MethodType.class;
            v135 = MethodType.methodType();
            v302 = v124.findStatic();
            return;
            v138 = new Class[2];
            v144 = GetStaticObjectField(Long.class);
            v138[0] = v144;
            v138[1] = Long.TYPE;
            v147 = MethodType.methodType();
            v149 = new Object[3];
            v149[0] = v124;
            v149[1] = "\u00e3";
            v149[2] = v147;
            v301 = InternalUtil.invokeMethodHandle();
            v301 = InternalUtil.spreadOf();
            v155 = NewGlobalRef(v301);
            v301 = sub_46EF4360ED20(a1, 70504, v155);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(70507, v301))) == 0) {
            v157 = Object.lookup();
            return;
            v159 = new Class[3];
            v162 = env;
            NativeSupport.raw(a1, v159, 0, MethodHandles.Lookup.class);
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v167 = MethodType.methodType();
            v157.findStatic();
            v177 = new Class[2];
            v179 = env;
            NativeSupport.raw(a1, v177, 0, Integer.TYPE);
            v177[1] = Long.TYPE;
            v186 = MethodType.methodType();
            v188 = new Object[3];
            v188[0] = v157;
            v188[1] = "f";
            v188[2] = v186;
            v301 = InternalUtil.invokeMethodHandle();
            v301 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v301);
            v301 = sub_46EF4360ED20(a1, 70507, v192);
        }
        v27 = new Object[2];
        v31 = Integer.valueOf();
        v27[0] = v31;
        v35 = Long.valueOf();
        v27[1] = v35;
        v39 = InternalUtil.invokeSpread();
        v41 = v39.intValue();
        self.Y = v41;
        if (self == 0) {
            v44 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_180;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
        }
        if (P5.class == 0) {
            // goto LABEL_174;
        }
        v44 = env;
        if (self.T == 0) {
            // goto LABEL_180;
        }
        v45 = NativeSupport.raw(a1, self, self.T);
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (self == 0) {
            v44 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_180;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
        }
        v44 = env;
        v47 = NativeSupport.raw(a1, self, self.G);
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (((int)(NativeSupport.raw(70510, v301))) != 0) {
            // goto LABEL_48;
        }
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        if (lookup == 0) {
            // goto LABEL_170;
        }
        v253 = Object.lookup();
        // goto LABEL_170;
        v255 = env;
        v256 = NativeSupport.raw(a1, 3, Class.class, 0);
        v255 = env;
        NativeSupport.raw(a1, v256, 0, MethodHandles.Lookup.class);
        v255 = env;
        NativeSupport.raw(a1, v256, 1, String.class);
        v255 = env;
        NativeSupport.raw(a1, v256, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_170;
        }
        v262 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (P5.class == 0) {
            // goto LABEL_170;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_170;
        }
        v266 = env;
        if (self.findStatic == 0) {
            v195 = NativeSupport.raw(a1);
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, aBxes);
        v303 = v253.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (Boolean.class == 0) {
            // goto LABEL_170;
        }
        v271 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_260;
        }
        v305 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v255 = env;
        if (Class.class == 0) {
            // goto LABEL_258;
        }
        v273 = NativeSupport.raw(a1, 3, Class.class, 0);
        v255 = env;
        if (Object.class == 0) {
            // goto LABEL_258;
        }
        NativeSupport.raw(a1, v273, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        v271 = env;
        if (Long.TYPE == 0) {
            // label LABEL_260:
            v195 = NativeSupport.raw(a1);
            // goto LABEL_171;
        }
        v279 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v273[1] = v279;
        v273[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_170;
        }
        v282 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v255 = env;
        v284 = NativeSupport.raw(a1, 3, Object.class, 0, v273, v262);
        v284[0] = v253;
        v284[1] = "\u00ea";
        v284[2] = v282;
        if (InternalUtil.class == 0) {
            // goto LABEL_170;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_170;
        }
        v301 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_170;
        }
        v301 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v290 = NewGlobalRef(v301);
        v301 = sub_46EF4360ED20(a1, 70510, v290);
        // label LABEL_48:
        v49 = env;
        v51 = NativeSupport.raw(a1, 3, Object.class, 0);
        v51[0] = v47;
        v57 = Long.valueOf();
        v51[1] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v58 = Long.valueOf();
        v51[2] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v62 = InternalUtil.invokeSpread();
        v64 = v62.booleanValue();
        v65 = v64 == 0;
        if (v25 == 0) {
        }
        v302 = v64;
        if (((int)(NativeSupport.raw(70513, v301))) == 0) {
            v67 = Object.lookup();
            return;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v75 = MethodType.methodType();
            return;
            v303 = v67.findStatic();
            v83 = new Class[4];
            v83[0] = Object.class;
            v83[1] = Boolean.TYPE;
            v83[2] = Long.TYPE;
            v83[3] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v67;
            v98[1] = "\u00ea";
            v98[2] = v96;
            v301 = InternalUtil.invokeMethodHandle();
            v301 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v301);
            v301 = sub_46EF4360ED20(a1, 70513, v104);
        }
        v106 = new Object[4];
        v106[0] = v45;
        v110 = Boolean.valueOf();
        v106[1] = v110;
        v115 = Long.valueOf();
        v106[2] = v115;
        v116 = Long.valueOf();
        v106[3] = v116;
        InternalUtil.invokeSpread();
        return;
        // goto LABEL_170;
        // goto LABEL_174;
        // label LABEL_170:
        v195 = NativeSupport.exceptionOccurred();
        // label LABEL_171:
        v198 = env;
        if ((NativeSupport.raw(a1, v195, Pl.class)) == 0) {
            // goto LABEL_176;
        }
        // goto LABEL_183;
        NativeSupport.raw(a1);
        // goto LABEL_176;
        // label LABEL_174:
        v199 = NativeSupport.exceptionOccurred();
        // goto LABEL_181;
        v199 = NativeSupport.raw(a1);
        // label LABEL_181:
        v202 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_176;
        }
        if ((NativeSupport.raw(a1, v199, Pl.class)) != 0) {
            // label LABEL_183:
            if (((int)(NativeSupport.raw(70512, v301))) == 0) {
                v218 = Object.lookup();
                return;
                v220 = new Class[3];
                v220[0] = MethodHandles.Lookup.class;
                v220[1] = String.class;
                v220[2] = MethodType.class;
                v227 = MethodType.methodType();
                return;
                v218.findStatic();
                return;
                v232 = new Class[3];
                v235 = env;
                NativeSupport.raw(a1, v232, 0, Object.class);
                v232[1] = Long.TYPE;
                v232[2] = Long.TYPE;
                v243 = MethodType.methodType();
                v245 = new Object[3];
                v245[0] = v218;
                v245[1] = "\u00e3";
                v245[2] = v243;
                v301 = InternalUtil.invokeMethodHandle();
                v301 = InternalUtil.spreadOf();
                v251 = NewGlobalRef(v301);
                v301 = sub_46EF4360ED20(a1, 70512, v251);
            }
            v204 = new Object[3];
            v204[0] = v199;
            v210 = Long.valueOf();
            v204[1] = v210;
            v211 = Long.valueOf();
            v204[2] = v211;
            v215 = InternalUtil.invokeSpread();
            if (v215 != 0) {
                Throw(v215);
                return;
            }
            // label LABEL_195:
            return;
        }
        // label LABEL_176:
        Throw(v199);
        return;
        // label LABEL_258:
        v195 = NativeSupport.raw(a1);
        // goto LABEL_171;
        // label LABEL_180:
        v199 = NativeSupport.raw(a1);
        // goto LABEL_181;
    }

    // native EA: 0x46ef3e7608b0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void v(Object[] arg0) {
            byte v8;
            long v15;
            long v19;
            long v23;
            long v27;
            int v29;
            long v35;
            long v39;
            long v44;
            long v45;
            long v54;
            long v56;
            long v59;
            long v64;
            long v72;
            long v79;
            long v81;
            long v87;
            long v91;
            long v93;
            long v100;
            long v108;
            long v119;
            long v122;
            long v124;
            long v130;
            long v134;
            long v137;

        if (arg0 == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 0) {
            // goto LABEL_49;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_49:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(70514, v134))) == 0) {
                v54 = Object.lookup();
                return;
                v56 = new Class[3];
                v59 = env;
                NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
                v56[1] = String.class;
                v56[2] = MethodType.class;
                v64 = MethodType.methodType();
                v137 = v54.findStatic();
                v72 = new Class[2];
                v72[0] = Integer.TYPE;
                v72[1] = Long.TYPE;
                v79 = MethodType.methodType();
                v81 = new Object[3];
                v81[0] = v54;
                v81[1] = "f";
                v81[2] = v79;
                v134 = InternalUtil.invokeMethodHandle();
                v134 = InternalUtil.spreadOf();
                v87 = NewGlobalRef(v134);
                v134 = sub_46EF4360ED20(a1, 70514, v87);
            }
            v15 = new Object[2];
            v19 = Integer.valueOf();
            v15[0] = v19;
            v23 = Long.valueOf();
            v15[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v29 = v27.intValue();
            self.Y = v29;
            if (((int)(NativeSupport.raw(70515, v134))) == 0) {
                v91 = Object.lookup();
                return;
                v93 = new Class[3];
                v93[0] = MethodHandles.Lookup.class;
                v93[1] = String.class;
                v93[2] = MethodType.class;
                v100 = MethodType.methodType();
                return;
                v91.findStatic();
                v108 = new Class[4];
                v108[0] = Object.class;
                v108[1] = Boolean.TYPE;
                v119 = GetStaticObjectField(Long.class);
                v108[2] = v119;
                v108[3] = Long.TYPE;
                v122 = MethodType.methodType();
                v124 = new Object[3];
                v124[0] = v91;
                v124[1] = "\u00ea";
                v124[2] = v122;
                v134 = InternalUtil.invokeMethodHandle();
                v134 = InternalUtil.spreadOf();
                v130 = NewGlobalRef(v134);
                v134 = sub_46EF4360ED20(a1, 70515, v130);
            }
            v35 = new Object[4];
            v35[0] = self.T;
            v39 = Boolean.valueOf();
            v35[1] = v39;
            v44 = Long.valueOf();
            v35[2] = v44;
            v45 = Long.valueOf();
            v35[3] = v45;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3e761fa0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void s(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            byte v25;
            long v36;

        if (arg0 == 0) {
            // goto LABEL_17;
        }
        if (arg0.length <= 0) {
            // goto LABEL_17;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_17:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_42;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ P5.a;
        if (arg0.length <= 1) {
            // goto LABEL_43;
        }
        v25 = arg0[1] instanceof CharSequence;
        if (v25 == 0) {
            // label LABEL_43:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_42;
        }
        if (self == 0) {
            // label LABEL_42:
            // goto LABEL_43;
        }
        self.i(r.m(arg0[1].toString()));
        v36 = Long.valueOf(v16 ^ 0x332E23A1AA8C);
        // [invalid target] v16 ^ 0x332E23A1AA8C[0] = /*value unresolved*/ null;
        self.v(v16 ^ 0x332E23A1AA8C);
        return;
        // goto LABEL_42;
    }

    // native EA: 0x46ef3e762680  ((La/C0O;)Ljava/lang/String;)
    // lift confidence: medium
    private static String lambda$suggest$1(C0O arg0) {
            long v6;
            long v13;

        v6 = arg0.Mc();
        if (v6 != 0) {
            v13 = v6.toLowerCase(Locale.ROOT);
            return null;
        }
        // goto LABEL_12;
    }

    // native EA: 0x46ef3e762890  ((Ljava/lang/String;JLa/C0O;)I)
    // lift confidence: low
    private static int lambda$suggest$0(String arg0, long arg1, C0O arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v32;
            long v33;
            long v37;
            long v40;
            long v45;
            long v46;
            long v50;
            long v55;
            long v57;
            long v64;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v90;
            long v97;
            long v102;
            long v105;
            long v113;
            long v115;
            long v121;
            long v123;
            long v124;
            long v127;
            long v130;
            long v131;
            long v137;
            long v138;
            long v142;
            byte v143;
            long v145;
            long v146;
            long v148;
            long v151;
            long v155;
            long v157;
            long v162;
            long v163;
            long v168;
            long v170;
            long v173;
            long v174;
            long v176;
            long v178;
            long v183;
            long v184;
            long v188;
            long v189;
            long v192;
            long v194;
            long v201;
            long v206;
            long v215;
            long v217;
            long v223;
            long v226;
            long v228;
            long v230;
            long v237;
            long v242;
            long v245;
            long v254;
            long v256;
            long v260;
            long v262;
            long v268;
            long v275;
            long v281;
            long v282;
            long v283;
            long v284;

        v11 = P5.a ^ arg1;
        if (((int)(NativeSupport.raw(70516, v281))) == 0) {
            v55 = Object.lookup();
            return 0;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v282 = v55.findStatic();
            return 0;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "\u00e3";
            v80[2] = v78;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 70516, v86);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (v23 != 0) {
            if (arg0 != 0) {
                v283 = (int)(arg0.isBlank());
                if (((int)v283) != 0) {
                    return 0;
                }
                // goto LABEL_22;
            } else {
                v123 = env;
                if (NullPointerException.class == 0) {
                    v124 = NativeSupport.raw(a1);
                    // label LABEL_106:
                    v127 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v124, Pl.class)) == 0) {
                            v143 = v124 instanceof Pl;
                            // label LABEL_152:
                            if (v143 != 0) {
                                // label LABEL_154:
                                if (((int)(NativeSupport.raw(70520, v281))) == 0) {
                                    v192 = Object.lookup();
                                    return 0;
                                    v194 = new Class[3];
                                    v194[0] = MethodHandles.Lookup.class;
                                    v194[1] = String.class;
                                    v194[2] = MethodType.class;
                                    v201 = MethodType.methodType();
                                    return 0;
                                    v192.findStatic();
                                    return 0;
                                    v206 = new Class[3];
                                    v206[0] = Object.class;
                                    v206[1] = Long.TYPE;
                                    v206[2] = Long.TYPE;
                                    v215 = MethodType.methodType();
                                    v217 = new Object[3];
                                    v217[0] = v192;
                                    v217[1] = "\u00e3";
                                    v217[2] = v215;
                                    v281 = InternalUtil.invokeMethodHandle();
                                    v281 = InternalUtil.spreadOf();
                                    v223 = NewGlobalRef(v281);
                                    v281 = sub_46EF4360ED20(a1, 70520, v223);
                                }
                                v178 = new Object[3];
                                v178[0] = v124;
                                v183 = Long.valueOf();
                                v178[1] = v183;
                                v184 = Long.valueOf();
                                v178[2] = v184;
                                v188 = InternalUtil.invokeSpread();
                                if (v188 == 0) {
                                    // goto LABEL_200;
                                }
                                v189 = env;
                                // label LABEL_196:
                                NativeSupport.raw(a1);
                                return 0;
                            }
                            // label LABEL_195:
                            v189 = env;
                            // goto LABEL_196;
                        }
                        if (((int)(NativeSupport.raw(70518, v281))) != 0) {
                            // label LABEL_109:
                            v130 = env;
                            v131 = NativeSupport.raw(a1, 3, Object.class, 0, v13);
                            v131[0] = v124;
                            v137 = Long.valueOf();
                            v131[1] = v137;
                            v138 = Long.valueOf();
                            v131[2] = v138;
                            v142 = InternalUtil.invokeSpread();
                            if (v142 != 0) {
                                Throw();
                            } else {
                                v226 = env;
                                if (NullPointerException.class == 0) {
                                    v146 = NativeSupport.raw(a1);
                                    // goto LABEL_150;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_128;
                            // goto LABEL_149;
                        }
                        // label LABEL_128:
                        v146 = NativeSupport.exceptionOccurred();
                        // label LABEL_150:
                        v176 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_195;
                        }
                        v143 = NativeSupport.raw(a1, v146, Pl.class);
                        // goto LABEL_152;
                        v130 = env;
                        if (Class.class == 0) {
                            // goto LABEL_149;
                        }
                        v148 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v130 = env;
                        // label LABEL_149:
                        v146 = NativeSupport.raw(a1);
                        // goto LABEL_150;
                        NativeSupport.raw(a1, v148, 2, v151);
                        if (methodType == 0) {
                            // goto LABEL_128;
                        }
                        v155 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_128;
                        }
                        // goto LABEL_128;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_128;
                        }
                        v157 = env;
                        if (self.findStatic == 0) {
                            v146 = NativeSupport.raw(a1);
                            // goto LABEL_150;
                        }
                        v275 = NativeSupport.raw(a1, aBxes);
                        v145.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_128;
                        }
                        v162 = env;
                        v163 = NativeSupport.raw(a1, 3, Class.class, 0, v275, v155);
                        v162 = env;
                        NativeSupport.raw(a1, v163, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_148;
                        }
                        v168 = env;
                        if (Long.TYPE == 0) {
                            v174 = NativeSupport.raw(a1);
                            // goto LABEL_243;
                        }
                        v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v163[1] = v170;
                        v163[2] = Long.TYPE;
                        // label LABEL_148:
                        // label LABEL_243:
                        if ((v174 instanceof Pl) == 0) {
                            v189 = env;
                            // goto LABEL_196;
                        }
                        // goto LABEL_154;
                        v162 = env;
                        v262 = NativeSupport.raw(a1, 3, Object.class, 0, v163);
                        v262[0] = v145;
                        v262[1] = "\u00e3";
                        v262[2] = v173;
                        v281 = InternalUtil.invokeMethodHandle();
                        v281 = InternalUtil.spreadOf();
                        v268 = NewGlobalRef(v281);
                        v281 = sub_46EF4360ED20(a1, 70518, v268);
                        // goto LABEL_109;
                        // goto LABEL_148;
                        v174 = NativeSupport.raw(a1);
                        // goto LABEL_243;
                        NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_195;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v124 = NativeSupport.exceptionOccurred();
            // goto LABEL_106;
        }
        // label LABEL_22:
        if (((int)(NativeSupport.raw(70521, v281))) == 0) {
            v88 = Object.lookup();
            return 0;
            v90 = new Class[3];
            v90[0] = MethodHandles.Lookup.class;
            v90[1] = String.class;
            v90[2] = MethodType.class;
            v97 = MethodType.methodType();
            return 0;
            v88.findStatic();
            return 0;
            v102 = new Class[3];
            v105 = env;
            NativeSupport.raw(a1, v102, 0, Object.class);
            v102[1] = Long.TYPE;
            v102[2] = Long.TYPE;
            v113 = MethodType.methodType();
            v115 = new Object[3];
            v115[0] = v88;
            v115[1] = "\u00e3";
            v115[2] = v113;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v121 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 70521, v121);
        }
        v27 = new Object[3];
        v27[0] = v174;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v284 = arg2.Mc();
        if (((int)(NativeSupport.raw(70522, v281))) == 0) {
            v228 = Object.lookup();
            return 0;
            v230 = new Class[3];
            v230[0] = MethodHandles.Lookup.class;
            v230[1] = String.class;
            v230[2] = MethodType.class;
            v237 = MethodType.methodType();
            return 0;
            v228.findStatic();
            return 0;
            v242 = new Class[3];
            v245 = env;
            NativeSupport.raw(a1, v242, 0, Object.class);
            v242[1] = Long.TYPE;
            v242[2] = Long.TYPE;
            v254 = MethodType.methodType();
            v256 = new Object[3];
            v256[0] = v228;
            v256[1] = "\u00e3";
            v256[2] = v254;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v260 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 70522, v260);
        }
        v40 = new Object[3];
        v40[0] = v284;
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v50 = InternalUtil.invokeSpread();
        v283 = pt.H(v37);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e765870  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e765880  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x72F2;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (P5.c == 0) {
            // goto LABEL_206;
        }
        v158 = P5.c.get(v9);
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
        if (P5.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= P5.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(P5.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(P5.b, v40, 2);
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
        if (P5.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = P5.d.get(v158);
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
            if (((int)(NativeSupport.raw(70529, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 70529, v119);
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
            if (((int)(NativeSupport.raw(70530, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 70530, v125);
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
                        if (((int)(NativeSupport.raw(70535, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x350050002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 70535, v155);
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
            if (P5.class == 0) {
                // goto LABEL_185;
            }
            if (P5.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (P5.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, P5.class, P5.d);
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
        if (P5.c == 0) {
            // goto LABEL_206;
        }
        v158 = P5.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3e767b60  ((IJIIJ)I)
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

    // native EA: 0x46ef3e767c30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = P5.a(v73);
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

    // native EA: 0x46ef3e768830  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (P5.class == 0) {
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
        if (((int)(NativeSupport.raw(70536, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 70536, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(70537, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 70537, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(70538, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 70538, v86);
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

    // native EA: 0x46ef3e769aa0  ((JJ)I)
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
        if (P5.class == 0) {
            // goto LABEL_138;
        }
        if (P5.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (P5.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= P5.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (P5.g[0] != 0) {
            // goto LABEL_7;
        }
        if (P5.class == 0) {
            // goto LABEL_138;
        }
        if (P5.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (P5.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= P5.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((P5.e[0] != 0) && ((P5.e[0] instanceof String) != 0)) {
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
                    v62 = ((-57) + ((v5 >> 35) & 0x7F)) + ((((-57) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = P5.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (P5.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = P5.e[0].toCharArray();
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
                        if (P5.class == 0) {
                            break;
                        }
                        if (P5.g == 0) {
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
                        if (P5.g == 0) {
                            // goto LABEL_135;
                        }
                        P5.g[(int)v6] = v50;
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

    // native EA: 0x46ef3e76a960  (()V)
    // lift confidence: low
    private static void a() {
            long v41;
            long v43;
            long v45;
            long v47;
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
            long v79;
            long v81;
            long v82;
            long v84;
            long v85;
            long v87;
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
            long v145;
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            Object[] v214 = new Object[3];
            Object[] v216 = new Object[3];
            Object[] v218 = new Object[4];
            Object[] v220 = new Object[4];
            Object[] v222 = new Object[6];
            Object[] v225 = new Object[5];
            Object[] v227 = new Object[8];
            Object[] v230 = new Object[8];
            Object[] v233 = new Object[8];
            Object[] v236 = new Object[8];
            Object[] v239 = new Object[8];
            Object[] v242 = new Object[4];
            Object[] v243 = new Object[4];
            Object[] v244 = new Object[8];
            Object[] v246 = new Object[8];
            Object[] v248 = new Object[6];
            Object[] v249 = new Object[6];
            Object[] v250 = new Object[6];
            Object[] v251 = new Object[11];

        if (((int)(NativeSupport.raw(70539, v172))) != 0) {
            if (P5.e == 0) {
                // goto LABEL_81;
            }
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x2D001900210011);
            v172 = v45.intern();
            v47 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(env, 70539, v47);
            if (P5.e == 0) {
                // goto LABEL_81;
            }
        }
        P5.e[0] = v172;
        P5.e[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(70540, v171))) != 0) {
            if (P5.g == 0) {
                // goto LABEL_81;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            v171 = v49.intern();
            v51 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(env, 70540, v51);
            if (P5.g == 0) {
                // goto LABEL_81;
            }
        }
        P5.g[1] = v171;
        P5.e[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(70541, v170))) == 0) {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v52 = NativeSupport.newString(stack);
            v170 = v52.intern();
            v54 = NewGlobalRef(v170);
            v170 = sub_46EF4360ED20(env, 70541, v54);
            if (P5.g == 0) {
                // goto LABEL_81;
            }
            // goto LABEL_27;
        }
        if (P5.g != 0) {
            // label LABEL_27:
            P5.g[2] = v170;
            if (((int)(NativeSupport.raw(70542, v169))) != 0) {
            } else {
                __rdtsc();
                v55 = NativeSupport.newString(&0x4F000000310066);
                v169 = v55.intern();
                v57 = NewGlobalRef(v169);
                v169 = sub_46EF4360ED20(env, 70542, v57);
            }
            P5.e[3] = v169;
            if (((int)(NativeSupport.raw(70543, v168))) != 0) {
            } else {
                __rdtsc();
                v58 = NativeSupport.newString(&0x37002F007A000C);
                v168 = v58.intern();
                v60 = NewGlobalRef(v168);
                v168 = sub_46EF4360ED20(env, 70543, v60);
            }
            P5.e[4] = v168;
            if (((int)(NativeSupport.raw(70544, v167))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v61 = NativeSupport.newString(&0x1A003700250011);
                v167 = v61.intern();
                v63 = NewGlobalRef(v167);
                v167 = sub_46EF4360ED20(env, 70544, v63);
            }
            P5.e[5] = v167;
            if (((int)(NativeSupport.raw(70545, v166))) != 0) {
            } else {
                __rdtsc();
                v64 = NativeSupport.newString(&0x200470071005E);
                v166 = v64.intern();
                v66 = NewGlobalRef(v166);
                v166 = sub_46EF4360ED20(env, 70545, v66);
            }
            P5.e[6] = v166;
            if (((int)(NativeSupport.raw(70546, v165))) != 0) {
            } else {
                __rdtsc();
                v67 = NativeSupport.newString(&0x79000900490020);
                v165 = v67.intern();
                v69 = NewGlobalRef(v165);
                v165 = sub_46EF4360ED20(env, 70546, v69);
            }
            P5.e[7] = v165;
            if (((int)(NativeSupport.raw(70547, v164))) != 0) {
            } else {
                __rdtsc();
                v70 = NativeSupport.newString(&0x39004100620034);
                v164 = v70.intern();
                v72 = NewGlobalRef(v164);
                v164 = sub_46EF4360ED20(env, 70547, v72);
            }
            P5.e[8] = v164;
            if (((int)(NativeSupport.raw(70548, v163))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v73 = NativeSupport.newString(stack);
                v163 = v73.intern();
                v75 = NewGlobalRef(v163);
                v163 = sub_46EF4360ED20(env, 70548, v75);
            }
            P5.e[9] = v163;
            if (((int)(NativeSupport.raw(70549, v162))) != 0) {
            } else {
                __rdtsc();
                v76 = NativeSupport.newString(&0x6C003700350038);
                v162 = v76.intern();
                v78 = NewGlobalRef(v162);
                v162 = sub_46EF4360ED20(env, 70549, v78);
            }
            P5.e[10] = v162;
            if (((int)(NativeSupport.raw(70550, v161))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v79 = NativeSupport.newString(stack);
                v161 = v79.intern();
                v81 = NewGlobalRef(v161);
                v161 = sub_46EF4360ED20(env, 70550, v81);
            }
            P5.e[11] = v161;
            if (((int)(NativeSupport.raw(70552, v160))) != 0) {
            } else {
                __rdtsc();
                v82 = NativeSupport.newString(&6881389);
                v160 = v82.intern();
                v84 = NewGlobalRef(v160);
                v160 = sub_46EF4360ED20(env, 70552, v84);
            }
            P5.e[12] = v160;
            if (((int)(NativeSupport.raw(70553, v159))) != 0) {
            } else {
                __rdtsc();
                v85 = NativeSupport.newString(&0x19002100570060);
                v159 = v85.intern();
                v87 = NewGlobalRef(v159);
                v159 = sub_46EF4360ED20(env, 70553, v87);
            }
            P5.e[13] = v159;
            P5.e[14] = Integer.TYPE;
            if (((int)(NativeSupport.raw(70554, v158))) == 0) {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v41 = NativeSupport.newString(stack);
                v158 = v41.intern();
                v43 = NewGlobalRef(v158);
                v158 = sub_46EF4360ED20(env, 70554, v43);
            }
            if (P5.g != 0) {
                P5.g[14] = v158;
                if (((int)(NativeSupport.raw(70555, v157))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v157 = v88.intern();
                    v90 = NewGlobalRef(v157);
                    v157 = sub_46EF4360ED20(env, 70555, v90);
                }
                P5.e[15] = v157;
                if (((int)(NativeSupport.raw(70557, v156))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(stack);
                    v156 = v92.intern();
                    v94 = NewGlobalRef(v156);
                    v156 = sub_46EF4360ED20(env, 70557, v94);
                }
                P5.e[16] = v156;
                if (((int)(NativeSupport.raw(70558, v155))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v155 = v96.intern();
                    v98 = NewGlobalRef(v155);
                    v155 = sub_46EF4360ED20(env, 70558, v98);
                }
                P5.e[17] = v155;
                if (((int)(NativeSupport.raw(70560, v154))) != 0) {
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
                    v100 = NativeSupport.newString(stack);
                    v154 = v100.intern();
                    v102 = NewGlobalRef(v154);
                    v154 = sub_46EF4360ED20(env, 70560, v102);
                }
                P5.e[18] = v154;
                if (((int)(NativeSupport.raw(70561, v153))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v104 = NativeSupport.newString(stack);
                    v153 = v104.intern();
                    v106 = NewGlobalRef(v153);
                    v153 = sub_46EF4360ED20(env, 70561, v106);
                }
                P5.e[19] = v153;
                if (((int)(NativeSupport.raw(70563, v152))) != 0) {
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
                    v108 = NativeSupport.newString(stack);
                    v152 = v108.intern();
                    v110 = NewGlobalRef(v152);
                    v152 = sub_46EF4360ED20(env, 70563, v110);
                }
                P5.e[20] = v152;
                if (((int)(NativeSupport.raw(70566, v151))) != 0) {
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
                    v112 = NativeSupport.newString(stack);
                    v151 = v112.intern();
                    v114 = NewGlobalRef(v151);
                    v151 = sub_46EF4360ED20(env, 70566, v114);
                }
                P5.e[21] = v151;
                if (((int)(NativeSupport.raw(70569, v150))) != 0) {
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
                    v116 = NativeSupport.newString(stack);
                    v150 = v116.intern();
                    v118 = NewGlobalRef(v150);
                    v150 = sub_46EF4360ED20(env, 70569, v118);
                }
                P5.e[22] = v150;
                if (((int)(NativeSupport.raw(70570, v149))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v120 = NativeSupport.newString(stack);
                    v149 = v120.intern();
                    v122 = NewGlobalRef(v149);
                    v149 = sub_46EF4360ED20(env, 70570, v122);
                }
                P5.e[23] = v149;
                if (((int)(NativeSupport.raw(70571, v148))) != 0) {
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
                    v124 = NativeSupport.newString(stack);
                    v148 = v124.intern();
                    v126 = NewGlobalRef(v148);
                    v148 = sub_46EF4360ED20(env, 70571, v126);
                }
                P5.e[24] = v148;
                if (((int)(NativeSupport.raw(70572, v147))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v128 = NativeSupport.newString(stack);
                    v147 = v128.intern();
                    v130 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 70572, v130);
                }
                P5.e[25] = v147;
                if (((int)(NativeSupport.raw(70573, v146))) != 0) {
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
                    v132 = NativeSupport.newString(stack);
                    v146 = v132.intern();
                    v134 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 70573, v134);
                }
                P5.e[26] = v146;
                if (((int)(NativeSupport.raw(70574, v145))) != 0) {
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
                    v136 = NativeSupport.newString(stack);
                    v145 = v136.intern();
                    v138 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 70574, v138);
                }
                P5.e[27] = v145;
                if (((int)(NativeSupport.raw(70576, v144))) != 0) {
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
                    v140 = NativeSupport.newString(stack);
                    v144 = v140.intern();
                    v142 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 70576, v142);
                }
                P5.e[28] = v144;
                return;
            }
        }
        // label LABEL_81:
    }

    // native EA: 0x46ef3e76db10  ((JJ)Ljava/lang/Class;)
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

        v53 = P5.a(arg0);
        v54 = v53;
        if (P5.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= P5.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((P5.e[0] == 0) || (v15 = P5.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((P5.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (P5.class == 0) {
            // goto LABEL_41;
        }
        if (P5.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (P5.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, P5.class, P5.g);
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
        if (P5.class == 0) {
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
        if (P5.class == 0) {
            // goto LABEL_41;
        }
        if (P5.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, P5.class, P5.e);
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

    // native EA: 0x46ef3e76e2f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e76e770  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (P5.class == 0) {
            // goto LABEL_4;
        }
        if (P5.a == 0) {
            // goto LABEL_4;
        }
        v30 = P5.a(arg0);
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
                if (P5.class == 0) {
                    // goto LABEL_4;
                }
                if (P5.b == 0) {
                    // goto LABEL_4;
                }
                v30 = P5.b(v30);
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

    // native EA: 0x46ef3e76eb50  ((JJ)Ljava/lang/reflect/Field;)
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

        if (P5.class == 0) {
            // goto LABEL_4;
        }
        if (P5.a == 0) {
            // goto LABEL_4;
        }
        v150 = P5.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P5.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (P5.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= P5.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (P5.e[0] != 0) {
            v16 = P5.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (P5.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (P5.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < P5.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (P5.g[0] != 0) {
                        v150 = P5.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (P5.g[0] != 0) {
                            v150 = P5.g[0].substring(v151);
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
                            if (P5.class == 0) {
                                // goto LABEL_4;
                            }
                            if (P5.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = P5.b(v150);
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
                            if (P5.g[0] != 0) {
                                v150 = P5.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (P5.g[0] != 0) {
                                    v150 = P5.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (P5.g[0] != 0) {
                                        v150 = P5.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = P5.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (P5.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = P5.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (P5.e == 0) {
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
                                                if (P5.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                P5.e[(int)v151] = v124;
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
                                                        if (P5.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (P5.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = P5.b(v150);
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
                                            if (P5.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = P5.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(70567, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 70567, v94);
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
                                                if (((int)(NativeSupport.raw(70568, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 70568, v148);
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
                                            if (P5.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = P5.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = P5.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (P5.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (P5.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = P5.b(&0x47C245F698BFB);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = P5.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (P5.class == 0) {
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
        v108 = P5.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (P5.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = P5.e[0].getKey();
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

    // native EA: 0x46ef3e770b30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e7712b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (P5.class == 0) {
            // goto LABEL_4;
        }
        if (P5.a == 0) {
            // goto LABEL_4;
        }
        v37 = P5.a(arg0);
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
                if (P5.class == 0) {
                    // goto LABEL_4;
                }
                if (P5.b == 0) {
                    // goto LABEL_4;
                }
                v37 = P5.b(v37);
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

    // native EA: 0x46ef3e771710  ((JJ)Ljava/lang/reflect/Method;)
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

        if (P5.class == 0) {
            // goto LABEL_4;
        }
        if (P5.a == 0) {
            // goto LABEL_4;
        }
        v315 = P5.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P5.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (P5.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= P5.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((P5.e[0] == 0) || (v16 = P5.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = P5.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (P5.e[0] != 0) {
                v315 = P5.e[0].getKey();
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
        if (P5.class == 0) {
            // goto LABEL_4;
        }
        if (P5.b == 0) {
            // goto LABEL_4;
        }
        v315 = P5.b(v315);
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
                if (P5.class == 0) {
                    // goto LABEL_4;
                }
                if (P5.b == 0) {
                    // goto LABEL_4;
                }
                v315 = P5.b(v315);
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
        if (P5.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (P5.a == 0) {
                // goto LABEL_4;
            }
            v315 = P5.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(70575, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 70575, v105);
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
                v315 = P5.b(&0x47C245F698BFB);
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
                            if (P5.class == 0) {
                                // goto LABEL_4;
                            }
                            if (P5.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = P5.b(v315);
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
                        if (P5.e == 0) {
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
                        if (P5.e == 0) {
                            // goto LABEL_289;
                        }
                        P5.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(70577, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 70577, v172);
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
                        if (((int)(NativeSupport.raw(70578, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 70578, v197);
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
                        if (P5.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = P5.e[0].getName();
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
                        if (P5.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = P5.e[0].getName();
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
                                if (((int)(NativeSupport.raw(70579, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 70579, v223);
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
                        if (P5.class == 0) {
                            // goto LABEL_4;
                        }
                        if (P5.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = P5.b(&0x47C245F698BFB);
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
            if (P5.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3e774c30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 211) {
            if ((((int)v138) != 82) && (((int)v138) != 103)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 223) || (((int)v138) == 212)) {
            // label LABEL_11:
            if (P5.class == 0) {
                // goto LABEL_22;
            }
            if (P5.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (P5.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, P5.class, P5.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (P5.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, P5.class, P5.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (P5.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, P5.class, P5.a, arg4);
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
                        case 223:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 212:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 103:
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
        if (P5.class == 0) {
            // goto LABEL_22;
        }
        if (P5.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, P5.class, P5.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (P5.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, P5.class, P5.e);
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
        if (P5.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, P5.class, P5.a, arg4);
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
                                if (v138 == 227) {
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
        if (((int)(NativeSupport.raw(70582, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 70582, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(70584, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 70584, v110);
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
        if (((int)(NativeSupport.raw(70585, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 70585, v113);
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

    // native EA: 0x46ef3e776a50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = P5.a(arg0);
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

    // native EA: 0x46ef3e7770d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (P5.class == 0) {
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
        if (P5.class == 0) {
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
        if (((int)(NativeSupport.raw(70580, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 70580, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(70581, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 70581, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(70583, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 70583, v79);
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
            super.<init>(v86, P5.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e778280  (()V)
    // lift confidence: low
    private static void _aa6bfaa15f9f62e7fb5d32b094dc6871() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            long v81;
            long v82;
            long v84;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v105;
            int v112;
            int v118;
            int v120;
            int v122;
            long v124;
            int v125;
            long v127;
            int v128;
            long v130;
            int v131;
            long v133;
            int v134;
            int v136;
            int v140;
            long v141;
            int v142;
            long v143;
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
            long v164;
            int v169;
            long v170;
            long v172;
            long v176;
            long v177;
            long v179;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            int v199;
            long v208;
            long v214;
            long v216;
            long v223;
            long v232;
            long v239;
            long v241;
            long v247;
            long v249;
            long v253;
            long v257;
            long v261;
            long v269;
            long v270;
            long v271;
            long v272;
            long v286;
            long v287;
            long v288;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            int v326;
            Object[] v327 = new Object[2];
            Object[] v329 = new Object[2];
            Object[] v331 = new Object[4];
            Object[] v333 = new Object[4];
            Object[] v334 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v269 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v269 == 0) {
            // goto LABEL_278;
        }
        v269 = v269.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.GK == 0) {
            // goto LABEL_4;
        }
        v269 = odd.GK(v269);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P5.class == 0) {
            // goto LABEL_4;
        }
        if (P5.a == 0) {
            // goto LABEL_4;
        }
        P5.a = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v269 = 29;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v269 = new Object[(int)v269];
        if (v269 == 0) {
            // goto LABEL_4;
        }
        if (P5.e == 0) {
            // goto LABEL_4;
        }
        P5.e = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v269 = 29;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v269 = new String[(int)v269];
        if (v269 == 0) {
            // goto LABEL_4;
        }
        if (P5.g == 0) {
            // goto LABEL_4;
        }
        P5.g = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P5.a == 0) {
            // goto LABEL_4;
        }
        P5.a();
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
        v271.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_278;
        }
        super.<init>(v271);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P5.class == 0) {
            // goto LABEL_4;
        }
        if (P5.d == 0) {
            // goto LABEL_4;
        }
        P5.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P5.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = P5.a ^ 0x18BB2284519C;
        if (((int)(NativeSupport.raw(70588, v296))) != 0) {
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
            v296 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v296);
            v30 = sub_46EF4360ED20(env, 70588, v49);
        }
        v269 = Cipher.getInstance(v30);
        v270 = (int)(((int)(v269 >>> 32)) >>> 32);
        v270 = 2;
        if (((int)(NativeSupport.raw(70589, v295))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v295 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v295);
            v35 = sub_46EF4360ED20(env, 70589, v52);
        }
        v271.m256i_i64[0] = v35;
        v271.m256i_i64[0] = SecretKeyFactory.getInstance(v271);
        v271.m256i_i32[2] = 8;
        v39 = new byte[8];
        v271.m256i_i64[1] = v39;
        if (v39 != 0) {
            v271.m256i_i64[2] = v39;
            v271.m256i_i32[6] = 0;
            v272 = (int)(SHIBYTE(P5.a));
            if ((v271.m256i_i32[6] >= v39.length) || (v271.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_279;
            }
            NativeSupport.setByteArrayRegion(v39, v271.m256i_u32[6], 1, v272);
            while (1) {
                v271.m256i_i64[2] = v271.m256i_i64[1];
                v271.m256i_i32[6] = 1;
                v272 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v271.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v271.m256i_i64[1].length;
                if ((v271.m256i_i32[6] >= v57) || (v271.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                if (0 >= 0xFF) {
                    v326 = *v271.m256i_i8;
                    *v271.m256i_i8 = v326;
                } else {
                    v54 = 0 + 1;
                }
                v271.m256i_i32[4] = ++v44;
                v271.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v271.m256i_i64[2] = new DESKeySpec();
                    if (v271.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v271.m256i_u64[2]) = *(v271.m256i_u64[1]);
                    v271.m256i_i64[1] = v271.m256i_i64[3];
                    v271.m256i_i64[2] = v271.m256i_i64[3];
                    v271.m256i_i64[3] = v271.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v271.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[0] == 0) {
                        break;
                    }
                    v271.m256i_i64[0] = v271.m256i_i64[0].generateSecret(v271.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v271.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v271.m256i_i64[2] = v64;
                    v271.m256i_i32[6] = 8;
                    v271.m256i_i64[3] = new byte[8];
                    if (v271.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v271.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v269 == 0) {
                        break;
                    }
                    v269.init(v270);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v269 = 4;
                    v69 = new long[4];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v269 = 0;
                    if (((int)(NativeSupport.raw(70591, v294))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v294 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v294);
                        v71 = sub_46EF4360ED20(env, 70591, v74);
                    }
                    v269 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v270 = 0;
                    v271.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    v286 = v54;
                    v288 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v269 = v71.substring(v270);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(70592, v293))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v82 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v293 = v82.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v84 = NewGlobalRef(v293);
                        v81 = sub_46EF4360ED20(env, 70592, v84);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v269 != 0) {
                        v269 = v269.getBytes(v81);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v270 = 0;
                        v271.m256i_i64[0] = v269;
                        v271.m256i_i32[2] = 0;
                        if (v269 != 0) {
                            if ((v271.m256i_i32[2] < v269.length) && (v271.m256i_i32[2] >= 0)) {
                                v88 = GetPrimitiveArrayCritical(v269, 0);
                                v271.m256i_i32[0] = *(v88 + v271.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v269, v88, 2);
                                v271.m256i_i64[0] = ((long)v271.m256i_u32[0]) << 56;
                                v271.m256i_i64[1] = v269;
                                v271.m256i_i32[4] = 1;
                                if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                    v90 = GetPrimitiveArrayCritical(v269, 0);
                                    v271.m256i_i32[2] = *(v90 + v271.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v269, v90, 2);
                                    v271.m256i_i64[2] = 2;
                                    v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 48;
                                    v271.m256i_i64[1] = v269;
                                    if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                        v92 = GetPrimitiveArrayCritical(v269, 0);
                                        v271.m256i_i32[2] = *(v92 + v271.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v269, v92, 2);
                                        v271.m256i_i64[2] = 3;
                                        v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 40;
                                        v271.m256i_i64[1] = v269;
                                        if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                            v94 = GetPrimitiveArrayCritical(v269, 0);
                                            v271.m256i_i32[2] = *(v94 + v271.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v269, v94, 2);
                                            v271.m256i_i64[2] = 4;
                                            v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 32;
                                            v271.m256i_i64[1] = v269;
                                            if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                v96 = GetPrimitiveArrayCritical(v269, 0);
                                                v271.m256i_i32[2] = *(v96 + v271.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v269, v96, 2);
                                                v271.m256i_i64[2] = 5;
                                                v271.m256i_i64[0] = (int)(v271.m256i_i32[2] << 24);
                                                v271.m256i_i64[1] = v269;
                                                if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                    v98 = GetPrimitiveArrayCritical(v269, 0);
                                                    v271.m256i_i32[2] = *(v98 + v271.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v269, v98, 2);
                                                    v271.m256i_i64[2] = 6;
                                                    v271.m256i_i64[0] = v271.m256i_u8[8] << 16;
                                                    v271.m256i_i64[1] = v269;
                                                    if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                        v100 = GetPrimitiveArrayCritical(v269, 0);
                                                        v271.m256i_i32[2] = *(v100 + v271.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v269, v100, 2);
                                                        v271.m256i_i64[2] = 7;
                                                        v271.m256i_i64[0] = (int)(v271.m256i_i16[4] << 8);
                                                        v271.m256i_i64[1] = v269;
                                                        if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                            v102 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[2] = *(v102 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v269, v102, 2);
                                                            v271.m256i_i64[0] = v271.m256i_u8[8];
                                                            v271.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                            v271.m256i_i64[0] = v271.m256i_i64[2];
                                                            v271.m256i_i32[2] = 8;
                                                            v104 = new byte[8];
                                                            v271.m256i_i64[1] = v104;
                                                            if (v104 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v105 = 0 + 1;
                                                            while (1) {
                                                                v287 = v288;
                                                                v288 = v269;
                                                                v271.m256i_i64[2] = v104;
                                                                v271.m256i_i32[6] = 0;
                                                                v272 = (int)(SHIBYTE(v271.m256i_u64[1]));
                                                                v118 = jni_558(env);
                                                                if (v271.m256i_i32[6] >= v118) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v104, v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 1;
                                                                v272 = (int)(SBYTE6(v271.m256i_u64[1]));
                                                                v120 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v120) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 2;
                                                                v272 = (int)(SBYTE5(v271.m256i_u64[1]));
                                                                v122 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v122) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 3;
                                                                v124 = (int)(v271.m256i_u64[1] >>> 32);
                                                                v124 = SBYTE4(v271.m256i_u64[1]);
                                                                v125 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v124);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 4;
                                                                v127 = v271.m256i_u64[1] >> 24;
                                                                v127 = SBYTE3(v271.m256i_u64[1]);
                                                                v128 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v127);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 5;
                                                                v130 = v271.m256i_u64[1] >> 16;
                                                                v130 = SBYTE2(v271.m256i_u64[1]);
                                                                v131 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v130);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 6;
                                                                v133 = v271.m256i_u64[1] >> 8;
                                                                v133 = SBYTE1(v271.m256i_u64[1]);
                                                                v134 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v134) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v133);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 7;
                                                                v272 = (int)(((int)(v271.m256i_u64[1] >>> 32)) >>> 32);
                                                                v272 = (byte)v271.m256i_u64[1];
                                                                v136 = v271.m256i_i64[1].length;
                                                                if ((v271.m256i_i32[6] >= v136) || (v271.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[1] = v269;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v271.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v271.m256i_i64[1] = v271.m256i_i64[1].doFinal(v271.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v271.m256i_i32[4] = 0;
                                                                if (v271.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v140 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[4] >= v140) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v141 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[2] = *(v141 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v141, 2);
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u32[2]) << 56;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 1;
                                                                v142 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v142) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v143 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v143 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v143, 2);
                                                                v271.m256i_i64[3] = 2;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 48;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v144 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v144) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v145 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v145 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v145, 2);
                                                                v271.m256i_i64[3] = 3;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 40;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v146 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v146) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v147 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v147 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v147, 2);
                                                                v271.m256i_i64[3] = 4;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 32;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v148 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v148) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v149 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v149 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v149, 2);
                                                                v271.m256i_i64[3] = 5;
                                                                v271.m256i_i64[1] = (int)(v271.m256i_i32[4] << 24);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v150 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v150) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v151 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v151 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v151, 2);
                                                                v271.m256i_i64[3] = 6;
                                                                v271.m256i_i64[1] = v271.m256i_u8[16] << 16;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v152 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v152) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v153 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v153 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v153, 2);
                                                                v271.m256i_i64[3] = 7;
                                                                v271.m256i_i64[1] = (int)(v271.m256i_i16[8] << 8);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v154 = v271.m256i_i64[1].length;
                                                                if ((v271.m256i_i32[6] >= v154) || (v271.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v155 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v155 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v155, 2);
                                                                v271.m256i_i64[3] = 255;
                                                                v271.m256i_i64[1] = v271.m256i_u8[16];
                                                                *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                                v271.m256i_i64[0] = v271.m256i_i64[2];
                                                                if (v286 >= 0xFF) {
                                                                } else {
                                                                    v156 = v286 + 1;
                                                                }
                                                                v286 = v156;
                                                                if (v271.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v270) >= v69.length) || (((int)v270) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v270, 1, v271.m256i_i64[0]);
                                                                    v269 = v287;
                                                                    v270 = v288;
                                                                    if (((int)v287) < ((int)v288)) {
                                                                        if (((int)v286) == 255) {
                                                                        } else {
                                                                            v54 = v286 + 1;
                                                                        }
                                                                        v270 = v287;
                                                                        v199 = v287 + 8;
                                                                        v271.m256i_i32[0] = v287 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(70593, v292))) != 0) {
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
                                                                        v292 = v170.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v172 = NewGlobalRef(v292);
                                                                        v164 = sub_46EF4360ED20(env, 70593, v172);
                                                                    }
                                                                    v269 = sub_46EF4360F510(env, v164);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v269 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v164) >= v269.length) || (((int)v164) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v164, 1, v271.m256i_i64[0]);
                                                                    v269 = v287;
                                                                    v270 = v288;
                                                                    if (((int)v287) >= ((int)v288)) {
                                                                        P5.b = v69;
                                                                        v208 = new ConcurrentHashMap();
                                                                        if (v208 != 0) {
                                                                            if (v208 == 0) {
                                                                                // goto LABEL_278;
                                                                            }
                                                                            super.<init>();
                                                                            P5.c = v208;
                                                                            v269 = 12552;
                                                                            v271.m256i_i64[0] = 0x3994AF08AB544C90;
                                                                            v270 = P5.a ^ 0x3994B7B389D01D0C;
                                                                            if (((int)(NativeSupport.raw(70595, v290))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v223 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214.findStatic();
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
                                                                                v232 = new Class[2];
                                                                                v232[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v232[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v239 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v241 = new Object[3];
                                                                                v241[0] = v214;
                                                                                v241[1] = "f";
                                                                                v241[2] = v239;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v290 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v290 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v247 = NewGlobalRef(v290);
                                                                                v290 = sub_46EF4360ED20(env, 70595, v247);
                                                                            }
                                                                            v249 = new Object[2];
                                                                            v253 = Integer.valueOf();
                                                                            v249[0] = v253;
                                                                            v257 = Long.valueOf();
                                                                            v249[1] = v257;
                                                                            v261 = InternalUtil.invokeSpread();
                                                                            v269 = v261.intValue();
                                                                            P5.f = (int)v269;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v286) == 255) {
                                                                    } else {
                                                                        v169 = v286 + 1;
                                                                    }
                                                                }
                                                                v287 = v169;
                                                                v270 = v287;
                                                                v112 = v287 + 8;
                                                                v271.m256i_i32[0] = v287 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v269 = v71.substring(v270);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(70594, v291))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v177 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v291 = v177.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v179 = NewGlobalRef(v291);
                                                                    v176 = sub_46EF4360ED20(env, 70594, v179);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v269 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v269 = v269.getBytes(v176);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v270 = v105;
                                                                v271.m256i_i64[0] = v269;
                                                                v271.m256i_i32[2] = 0;
                                                                if (v269 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                if (v271.m256i_i32[2] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v182 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[0] = *(v182 + v271.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v269, v182, 2);
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u32[0]) << 56;
                                                                v271.m256i_i64[1] = v269;
                                                                v271.m256i_i32[4] = 1;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v184 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v184, 2);
                                                                v271.m256i_i64[2] = 2;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 48;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v186 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v186, 2);
                                                                v271.m256i_i64[2] = 3;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 40;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v188 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v188, 2);
                                                                v271.m256i_i64[2] = 4;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 32;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v190 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v190, 2);
                                                                v271.m256i_i64[2] = 5;
                                                                v271.m256i_i64[0] = (int)(v271.m256i_i32[2] << 24);
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v192 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v192, 2);
                                                                v271.m256i_i64[2] = 6;
                                                                v271.m256i_i64[0] = v271.m256i_u8[8] << 16;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v194 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v194, 2);
                                                                v271.m256i_i64[2] = 7;
                                                                v271.m256i_i64[0] = (int)(v271.m256i_i16[4] << 8);
                                                                v271.m256i_i64[1] = v269;
                                                                if ((v271.m256i_i32[4] >= v269.length) || (v271.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v196 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v196, 2);
                                                                *v271.m256i_i8 = v271.m256i_u8[8] | ((int)v271.m256i_u64[0]);
                                                                *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                                v271.m256i_i64[0] = v271.m256i_i64[2];
                                                                v271.m256i_i32[2] = 8;
                                                                v271.m256i_i64[1] = new byte[8];
                                                                v105 = v105 + 1;
                                                                if (v271.m256i_i64[1] == 0) {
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
                            // goto LABEL_222;
                        }
                    }
                    break;
                }
            }
            // label LABEL_278:
            // label LABEL_279:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
