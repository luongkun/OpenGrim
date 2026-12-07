package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/jP
public class jP {

    private Supplier U; // Ljava/util/function/Supplier;
    private Consumer G; // Ljava/util/function/Consumer;
     L2 d; // La/L2;
    public HO Y; // La/HO;
    private int H; // I
    private Runnable T; // Ljava/lang/Runnable;
    private static String[] v; // [Ljava/lang/String;
    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] e; // [Ljava/lang/String;

    public jP(Uj arg0, Supplier arg1, Consumer arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b80d240  ((Ljava/lang/Runnable;)V)
    // lift confidence: high
    public void h(Runnable arg0) {
        self.T = arg0;
    }

    // native EA: 0x46ef3b811660  (()V)
    // lift confidence: low
    public void l() {
            long v7;
            long v10;
            byte v14;
            long v20;
            long v25;
            long v26;
            long v41;
            long v43;
            long v50;
            long v58;
            long v68;
            long v70;
            long v76;
            long v80;

        v7 = jP.a ^ 0x1EA2313E0DE7;
        if (self == 0) {
        }
        v10 = new CFf();
        if (v10 == 0) {
            return;
        }
        if (self == 0) {
        }
        if (self.U == 0) {
            // goto LABEL_45;
        }
        v14 = self.U.get() instanceof List;
        if (v14 == 0) {
            // label LABEL_46:
            return;
        }
        if (v10 == 0) {
            // label LABEL_45:
            // goto LABEL_46;
        }
        super.<init>(self.U.get());
        if (((int)(NativeSupport.raw(33185, v80))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            return;
            v41.findStatic();
            v58 = new Class[4];
            v58[0] = Object.class;
            v58[1] = Object.class;
            v58[2] = Long.TYPE;
            v58[3] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v41;
            v70[1] = "\u00d6";
            v70[2] = v68;
            v80 = InternalUtil.invokeMethodHandle();
            v80 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 33185, v76);
        }
        v20 = new Object[4];
        v20[0] = self.d;
        v20[1] = v10;
        v25 = Long.valueOf();
        v20[2] = v25;
        v26 = Long.valueOf();
        v20[3] = v26;
        InternalUtil.invokeSpread();
        self.H = (int)jP.b;
    }

    // native EA: 0x46ef3b80d330  (()V)
    // lift confidence: low
    public void P() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v28;
            long v29;
            long v33;
            byte v35;
            long v39;
            long v47;
            long v53;
            long v55;
            long v62;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v87;
            long v89;
            long v96;
            long v104;
            long v105;
            long v113;
            long v114;
            long v120;
            long v125;
            long v127;
            long v128;
            long v130;
            long v133;
            long v136;
            long v137;
            long v143;
            long v144;
            long v148;
            long v150;
            long v151;
            byte v152;
            long v155;
            long v158;
            long v162;
            long v164;
            long v169;
            long v170;
            long v175;
            long v177;
            long v180;
            long v181;
            long v183;
            long v185;
            long v186;
            long v192;
            long v193;
            long v197;
            long v199;
            long v200;
            long v202;
            long v205;
            long v209;
            long v211;
            long v216;
            long v217;
            long v222;
            long v224;
            long v227;
            long v229;
            long v235;
            long v238;
            long v243;
            long v244;
            long v248;
            long v250;
            long v252;
            long v259;
            long v264;
            long v273;
            long v275;
            long v281;
            long v283;
            long v284;
            long v287;
            long v289;
            long v295;
            long v301;
            long v307;
            long v308;
            long v311;
            long v313;
            long v320;
            long v325;
            long v334;
            long v336;
            long v342;
            long v344;
            long v349;
            long v350;
            long v354;
            long v357;
            long v359;
            long v364;
            long v365;
            long v366;
            long v367;

        v7 = jP.a ^ 0x65877C5522DE;
        if (((int)(NativeSupport.raw(33186, v364))) == 0) {
            v53 = Object.lookup();
            return;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v365 = v53.findStatic();
            return;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "E";
            v78[2] = v76;
            v364 = InternalUtil.invokeMethodHandle();
            v364 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v364);
            v364 = sub_46EF4360ED20(a1, 33186, v84);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(33187, v364))) == 0) {
            v87 = Object.lookup();
            return;
            v89 = new Class[3];
            v89[0] = MethodHandles.Lookup.class;
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v96 = MethodType.methodType();
            v365 = v87.findStatic();
            v104 = new Class[3];
            v105 = env;
            NativeSupport.raw(a1, v104, 0, Object.class);
            v104[1] = Long.TYPE;
            v104[2] = Long.TYPE;
            v113 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v87;
            v114[1] = "\u00d6";
            v114[2] = v113;
            v364 = InternalUtil.invokeMethodHandle();
            v364 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v364);
            v364 = sub_46EF4360ED20(a1, 33187, v120);
        }
        v23 = new Object[3];
        v23[0] = self.d;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = v33 instanceof CFf;
        if (v35 == 0) {
            // goto LABEL_137;
        }
        if (v33 == 0) {
            // label LABEL_258:
            // label LABEL_137:
            // goto LABEL_377;
        }
        v367 = v33.aS();
        if (self == 0) {
            v127 = env;
            if (NullPointerException.class == 0) {
                v125 = NativeSupport.raw(a1);
                // label LABEL_147:
                v133 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_164:
                    // goto LABEL_260;
                }
                if ((NativeSupport.raw(a1, v125, Pl.class)) == 0) {
                    v152 = v125 instanceof Pl;
                    // label LABEL_197:
                    if (v152 == 0) {
                        // goto LABEL_260;
                    }
                    // goto LABEL_198;
                }
                // label LABEL_149:
                if (((int)(NativeSupport.raw(33188, v364))) != 0) {
                    // goto LABEL_150;
                }
                // label LABEL_168:
                v151 = NativeSupport.exceptionOccurred();
                // label LABEL_195:
                v183 = env;
                if (Pl.class == 0) {
                    // goto LABEL_259;
                }
                v152 = NativeSupport.raw(a1, v151, Pl.class);
                // goto LABEL_197;
                v136 = env;
                if (Class.class == 0) {
                    // goto LABEL_194;
                }
                v155 = NativeSupport.raw(a1, 3, Class.class, 0);
                v136 = env;
                // label LABEL_194:
                v151 = NativeSupport.raw(a1);
                // goto LABEL_195;
                NativeSupport.raw(a1, v155, 2, v158);
                if (methodType == 0) {
                    // goto LABEL_168;
                }
                v162 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                // goto LABEL_168;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_168;
                }
                v164 = env;
                if (self.findStatic == 0) {
                    v151 = NativeSupport.raw(a1);
                    // goto LABEL_195;
                }
                v357 = NativeSupport.raw(a1, "a");
                v150.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                if (Pl.class == 0) {
                    // label LABEL_308:
                    v128 = NativeSupport.exceptionOccurred();
                    // goto LABEL_164;
                }
                v169 = env;
                v170 = NativeSupport.raw(a1, 3, Class.class, 0, v357, v162);
                v169 = env;
                NativeSupport.raw(a1, v170, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_193;
                }
                v175 = env;
                if (Long.TYPE == 0) {
                    v181 = NativeSupport.raw(a1);
                    // goto LABEL_323;
                }
                v177 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v170[1] = v177;
                v170[2] = Long.TYPE;
                // label LABEL_193:
                // label LABEL_323:
                if ((v181 instanceof Pl) == 0) {
                    // goto LABEL_325;
                }
                // label LABEL_199:
                if (((int)(NativeSupport.raw(33189, v364))) != 0) {
                    // goto LABEL_200;
                }
                if (Object.class == 0) {
                    // goto LABEL_216;
                }
                if (lookup == 0) {
                    // goto LABEL_216;
                }
                v199 = Object.lookup();
                // goto LABEL_216;
                v185 = env;
                if (Class.class == 0) {
                    // goto LABEL_242;
                }
                v202 = NativeSupport.raw(a1, 3, Class.class, 0);
                v185 = env;
                // label LABEL_242:
                v200 = NativeSupport.raw(a1);
                // goto LABEL_243;
                NativeSupport.raw(a1, v202, 2, v205);
                if (methodType == 0) {
                    // goto LABEL_216;
                }
                v209 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                // goto LABEL_216;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_216;
                }
                v211 = env;
                if (self.findStatic == 0) {
                    v200 = NativeSupport.raw(a1);
                    // goto LABEL_243;
                }
                v359 = NativeSupport.raw(a1, "a");
                v199.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                v216 = env;
                v217 = NativeSupport.raw(a1, 3, Class.class, 0, v359, v209);
                v216 = env;
                NativeSupport.raw(a1, v217, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_241;
                }
                v222 = env;
                if (Long.TYPE == 0) {
                    v235 = NativeSupport.raw(a1);
                    // label LABEL_311:
                    if ((v235 instanceof Pl) != 0) {
                        // label LABEL_246:
                        if (((int)(NativeSupport.raw(33190, v364))) == 0) {
                            v250 = Object.lookup();
                            return;
                            v252 = new Class[3];
                            v252[0] = MethodHandles.Lookup.class;
                            v252[1] = String.class;
                            v252[2] = MethodType.class;
                            v259 = MethodType.methodType();
                            return;
                            v250.findStatic();
                            return;
                            v264 = new Class[3];
                            v264[0] = Object.class;
                            v264[1] = Long.TYPE;
                            v264[2] = Long.TYPE;
                            v273 = MethodType.methodType();
                            v275 = new Object[3];
                            v275[0] = v250;
                            v275[1] = "E";
                            v275[2] = v273;
                            v364 = InternalUtil.invokeMethodHandle();
                            v364 = InternalUtil.spreadOf();
                            v281 = NewGlobalRef(v364);
                            v364 = sub_46EF4360ED20(a1, 33190, v281);
                        }
                        v238 = new Object[3];
                        v238[0] = v235;
                        v243 = Long.valueOf();
                        v238[1] = v243;
                        v244 = Long.valueOf();
                        v238[2] = v244;
                        v248 = InternalUtil.invokeSpread();
                        if (v248 == 0) {
                            // goto LABEL_258;
                        }
                        // label LABEL_257:
                        Throw();
                        return;
                    }
                    // label LABEL_325:
                    Throw(v235);
                    return;
                }
                v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v217[1] = v224;
                v217[2] = Long.TYPE;
                // label LABEL_241:
                // goto LABEL_311;
                v216 = env;
                v229 = NativeSupport.raw(a1, 3, Object.class, 0, v217);
                v229[0] = v199;
                v229[1] = "E";
                v229[2] = v227;
                v364 = InternalUtil.invokeMethodHandle();
                v364 = InternalUtil.spreadOf();
                v308 = NewGlobalRef(v364);
                v364 = sub_46EF4360ED20(a1, 33189, v308);
                // label LABEL_200:
                v185 = env;
                v186 = NativeSupport.raw(a1, 3, Object.class, 0);
                v186[0] = v248;
                v192 = Long.valueOf();
                v186[1] = v192;
                v193 = Long.valueOf();
                v186[2] = v193;
                v197 = InternalUtil.invokeSpread();
                if (v197 != 0) {
                    Throw();
                } else {
                    v283 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_307;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_216:
                v200 = NativeSupport.exceptionOccurred();
                // label LABEL_243:
                v183 = env;
                if (Pl.class == 0) {
                    // goto LABEL_259;
                }
                if ((NativeSupport.raw(a1, v200, Pl.class)) == 0) {
                    // goto LABEL_260;
                }
                // goto LABEL_245;
                // goto LABEL_242;
                // goto LABEL_241;
                v235 = NativeSupport.raw(a1);
                // goto LABEL_311;
                // goto LABEL_308;
                v169 = env;
                v295 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
                v295[0] = v150;
                v295[1] = "E";
                v295[2] = v180;
                v364 = InternalUtil.invokeMethodHandle();
                v364 = InternalUtil.spreadOf();
                v301 = NewGlobalRef(v364);
                v364 = sub_46EF4360ED20(a1, 33188, v301);
                // label LABEL_150:
                v136 = env;
                v137 = NativeSupport.raw(a1, 3, Object.class, 0);
                v137[0] = v197;
                v143 = Long.valueOf();
                v137[1] = v143;
                v144 = Long.valueOf();
                v137[2] = v144;
                v148 = InternalUtil.invokeSpread();
                if (v148 != 0) {
                    Throw();
                } else {
                    v289 = env;
                    if (NullPointerException.class == 0) {
                        v151 = NativeSupport.raw(a1);
                        // goto LABEL_195;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_168;
                // goto LABEL_194;
                // goto LABEL_193;
                v181 = NativeSupport.raw(a1);
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_142:
                v128 = NativeSupport.exceptionOccurred();
                v130 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_260;
                }
                if ((NativeSupport.raw(a1, v128, Pl.class)) == 0) {
                    if ((v128 instanceof Pl) == 0) {
                        // goto LABEL_260;
                    }
                    // label LABEL_198:
                    // goto LABEL_199;
                }
                // goto LABEL_149;
            }
        }
        v125 = NativeSupport.exceptionOccurred();
        // goto LABEL_147;
        v366 = NativeSupport.getField(v128, v39);
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (((int)v366) < 0) {
            // goto LABEL_72;
        }
        if (v19 != 0) {
            // goto LABEL_73;
        }
        if (self == 0) {
            v283 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            // goto LABEL_43;
            // label LABEL_307:
            v200 = NativeSupport.raw(a1);
            // goto LABEL_243;
        }
        // label LABEL_43:
        if (jP.class == 0) {
            // goto LABEL_216;
        }
        if (self.H == 0) {
            // goto LABEL_216;
        }
        v366 = self.H;
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        if (List.class == 0) {
            // goto LABEL_216;
        }
        if (self.size == 0) {
            // goto LABEL_216;
        }
        if (v367 == 0) {
            v287 = env;
            if (NullPointerException.class == 0) {
                v284 = NativeSupport.raw(a1);
                // goto LABEL_292;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_291:
            v284 = NativeSupport.exceptionOccurred();
            // label LABEL_292:
            v183 = env;
            if (Pl.class == 0) {
                // goto LABEL_259;
            }
            if ((NativeSupport.raw(a1, v284, Pl.class)) == 0) {
                // goto LABEL_260;
            }
            // label LABEL_245:
            // goto LABEL_246;
        }
        v367 = v367.size();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        if (((int)v284) < ((int)v367)) {
            if (self == 0) {
            }
            v367 = self.H;
            if (v367 == 0) {
                // label LABEL_375:
                // label LABEL_376:
                // label LABEL_377:
                return;
            }
            v366 = v367.get(v367);
            if ((v366 instanceof WN) == 0) {
                // goto LABEL_376;
            }
            if (v366 != 0) {
                if (self == 0) {
                    v47 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_331;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // label LABEL_329:
                        v307 = NativeSupport.exceptionOccurred();
                        // goto LABEL_332;
                    }
                }
                if (jP.class == 0) {
                    // goto LABEL_329;
                }
                if (self.G == 0) {
                    // goto LABEL_329;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_329;
                }
                if (Consumer.class == 0) {
                    // goto LABEL_329;
                }
                if (self.accept == 0) {
                    // goto LABEL_329;
                }
                if (self.G != 0) {
                    self.G.accept(v366);
                    // goto LABEL_72;
                    // goto LABEL_329;
                }
                v47 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_329;
                // label LABEL_331:
                v307 = NativeSupport.raw(a1);
                // label LABEL_332:
                v183 = env;
                if ((NativeSupport.raw(a1, v307, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(33192, v364))) == 0) {
                        v311 = Object.lookup();
                        return;
                        v313 = new Class[3];
                        v313[0] = MethodHandles.Lookup.class;
                        v313[1] = String.class;
                        v313[2] = MethodType.class;
                        v320 = MethodType.methodType();
                        return;
                        v311.findStatic();
                        return;
                        v325 = new Class[3];
                        v325[0] = Object.class;
                        v325[1] = Long.TYPE;
                        v325[2] = Long.TYPE;
                        v334 = MethodType.methodType();
                        v336 = new Object[3];
                        v336[0] = v311;
                        v336[1] = "E";
                        v336[2] = v334;
                        v364 = InternalUtil.invokeMethodHandle();
                        v364 = InternalUtil.spreadOf();
                        v342 = NewGlobalRef(v364);
                        v364 = sub_46EF4360ED20(a1, 33192, v342);
                    }
                    v344 = new Object[3];
                    v344[0] = v307;
                    v349 = Long.valueOf();
                    v344[1] = v349;
                    v350 = Long.valueOf();
                    v344[2] = v350;
                    v354 = InternalUtil.invokeSpread();
                    if (v354 != 0) {
                        // goto LABEL_257;
                    }
                    // goto LABEL_375;
                }
                // label LABEL_260:
                Throw(v307);
                return;
                // label LABEL_259:
                NativeSupport.raw(a1);
                // goto LABEL_260;
            }
        }
        // label LABEL_72:
        // label LABEL_73:
        if (self.T != 0) {
            self.T.run();
            return;
        }
        // goto LABEL_258;
    }

    // native EA: 0x46ef3b8124f0  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void g(Object[] arg0) {
            byte v8;
            int v11;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Integer;
                if (v8 != 0) {
                    if (arg0[0] != 0) {
                        v11 = arg0[0].intValue();
                        self.H = v11;
        }
                    return;
                }
            }
        }
    }

    // native EA: 0x46ef3b8127a0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void f(Object[] arg0) {
            byte v8;
            int v11;

        if (arg0 == 0) {
            // goto LABEL_19;
        }
        if (arg0.length <= 0) {
            // goto LABEL_19;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // label LABEL_19:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_21:
            return;
        }
        v11 = arg0[0].intValue();
        self.H = v11;
        self.P();
        return;
        // goto LABEL_21;
    }

    // native EA: 0x46ef3b812ab0  (()V)
    // lift confidence: medium
    private static void lambda$new$0() {
        return;
    }

    public static void Q(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String[] u() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b812ac0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b812ad0  ((JJ)I)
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
        if (jP.class == 0) {
            // goto LABEL_138;
        }
        if (jP.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jP.e == 0) {
            // goto LABEL_135;
        }
        if (v6 >= jP.e.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (jP.e[0] != 0) {
            // goto LABEL_7;
        }
        if (jP.class == 0) {
            // goto LABEL_138;
        }
        if (jP.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jP.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= jP.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((jP.c[0] != 0) && ((jP.c[0] instanceof String) != 0)) {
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
                    v62 = ((-49) + ((v5 >> 35) & 0x7F)) + ((((-49) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = jP.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (jP.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = jP.c[0].toCharArray();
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
                        if (jP.class == 0) {
                            break;
                        }
                        if (jP.e == 0) {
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
                        if (jP.e == 0) {
                            // goto LABEL_135;
                        }
                        jP.e[(int)v6] = v50;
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

    // native EA: 0x46ef3b813af0  (()V)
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
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            Object[] v128 = new Object[4];
            Object[] v131 = new Object[4];
            Object[] v134 = new Object[3];
            Object[] v136 = new Object[4];
            Object[] v138 = new Object[5];
            Object[] v140 = new Object[8];
            Object[] v143 = new Object[8];
            Object[] v146 = new Object[8];
            Object[] v149 = new Object[4];
            Object[] v150 = new Object[8];
            Object[] v152 = new Object[8];
            Object[] v154 = new Object[11];

        if (((int)(NativeSupport.raw(33205, v105))) != 0) {
            if (jP.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x13005200560007);
            v105 = v35.intern();
            v37 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 33205, v37);
            if (jP.c == 0) {
                // goto LABEL_70;
            }
        }
        jP.c[0] = v105;
        if (((int)(NativeSupport.raw(33210, v104))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v104 = v39.intern();
            v41 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 33210, v41);
        }
        jP.c[1] = v104;
        if (((int)(NativeSupport.raw(33211, v103))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x2300690064001D);
            v103 = v42.intern();
            v44 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 33211, v44);
        }
        jP.c[2] = v103;
        if (((int)(NativeSupport.raw(33212, v102))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v102 = v45.intern();
            v47 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 33212, v47);
        }
        jP.c[3] = v102;
        if (((int)(NativeSupport.raw(33213, v101))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0xD001D00150023);
            v101 = v48.intern();
            v50 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 33213, v50);
        }
        jP.c[4] = v101;
        if (((int)(NativeSupport.raw(33214, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v100 = v51.intern();
            v53 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 33214, v53);
        }
        jP.c[5] = v100;
        jP.c[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(33215, v99))) != 0) {
            if (jP.e == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v99 = v54.intern();
            v56 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 33215, v56);
            if (jP.e == 0) {
                // goto LABEL_70;
            }
        }
        jP.e[6] = v99;
        if (((int)(NativeSupport.raw(33216, v98))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x6C006C00320051);
            v98 = v57.intern();
            v59 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 33216, v59);
        }
        jP.c[7] = v98;
        jP.c[8] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(33217, v97))) != 0) {
            if (jP.e != 0) {
                // goto LABEL_45;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v97 = v60.intern();
            v62 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(env, 33217, v62);
            if (jP.e != 0) {
                // label LABEL_45:
                jP.e[8] = v97;
                if (((int)(NativeSupport.raw(33218, v96))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x5200450051006C);
                    v96 = v63.intern();
                    v65 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 33218, v65);
                }
                jP.c[9] = v96;
                if (((int)(NativeSupport.raw(33219, v95))) != 0) {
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
                    v95 = v66.intern();
                    v68 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 33219, v68);
                }
                jP.c[10] = v95;
                if (((int)(NativeSupport.raw(33220, v94))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v94 = v69.intern();
                    v71 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 33220, v71);
                }
                jP.c[11] = v94;
                if (((int)(NativeSupport.raw(33222, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v93 = v72.intern();
                    v74 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 33222, v74);
                }
                jP.c[12] = v93;
                if (((int)(NativeSupport.raw(33223, v92))) != 0) {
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
                    v75 = NativeSupport.newString(stack);
                    v92 = v75.intern();
                    v77 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 33223, v77);
                }
                jP.c[13] = v92;
                if (((int)(NativeSupport.raw(33225, v91))) != 0) {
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
                    v78 = NativeSupport.newString(stack);
                    v91 = v78.intern();
                    v80 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 33225, v80);
                }
                jP.c[14] = v91;
                if (((int)(NativeSupport.raw(33226, v90))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v90 = v81.intern();
                    v83 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 33226, v83);
                }
                jP.c[15] = v90;
                if (((int)(NativeSupport.raw(33228, v89))) != 0) {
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
                    v85 = NativeSupport.newString(stack);
                    v89 = v85.intern();
                    v87 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 33228, v87);
                }
                jP.c[16] = v89;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3b8158d0  ((JJ)Ljava/lang/Class;)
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

        v53 = jP.a(arg0);
        v54 = v53;
        if (jP.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= jP.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((jP.c[0] == 0) || (v15 = jP.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((jP.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (jP.class == 0) {
            // goto LABEL_41;
        }
        if (jP.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (jP.e == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, jP.class, jP.e);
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
        if (jP.class == 0) {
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
        if (jP.class == 0) {
            // goto LABEL_41;
        }
        if (jP.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, jP.class, jP.c);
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

    // native EA: 0x46ef3b8160b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b816530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (jP.class == 0) {
            // goto LABEL_4;
        }
        if (jP.a == 0) {
            // goto LABEL_4;
        }
        v30 = jP.a(arg0);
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
                if (jP.class == 0) {
                    // goto LABEL_4;
                }
                if (jP.b == 0) {
                    // goto LABEL_4;
                }
                v30 = jP.b(v30);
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

    // native EA: 0x46ef3b816910  ((JJ)Ljava/lang/reflect/Field;)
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

        if (jP.class == 0) {
            // goto LABEL_4;
        }
        if (jP.a == 0) {
            // goto LABEL_4;
        }
        v150 = jP.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jP.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (jP.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= jP.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (jP.c[0] != 0) {
            v16 = jP.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (jP.e == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (jP.e == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < jP.e.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (jP.e[0] != 0) {
                        v150 = jP.e[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (jP.e[0] != 0) {
                            v150 = jP.e[0].substring(v151);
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
                            if (jP.class == 0) {
                                // goto LABEL_4;
                            }
                            if (jP.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = jP.b(v150);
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
                            if (jP.e[0] != 0) {
                                v150 = jP.e[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (jP.e[0] != 0) {
                                    v150 = jP.e[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (jP.e[0] != 0) {
                                        v150 = jP.e[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = jP.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (jP.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = jP.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (jP.c == 0) {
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
                                                if (jP.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                jP.c[(int)v151] = v124;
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
                                                        if (jP.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (jP.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = jP.b(v150);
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
                                            if (jP.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = jP.e[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(33193, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 33193, v94);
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
                                                if (((int)(NativeSupport.raw(33194, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 33194, v148);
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
                                            if (jP.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = jP.e[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = jP.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (jP.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (jP.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = jP.b(&0x4186A1E70520);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = jP.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (jP.class == 0) {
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
        v108 = jP.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (jP.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = jP.c[0].getKey();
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

    // native EA: 0x46ef3b818920  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b8190a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (jP.class == 0) {
            // goto LABEL_4;
        }
        if (jP.a == 0) {
            // goto LABEL_4;
        }
        v37 = jP.a(arg0);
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
                if (jP.class == 0) {
                    // goto LABEL_4;
                }
                if (jP.b == 0) {
                    // goto LABEL_4;
                }
                v37 = jP.b(v37);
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

    // native EA: 0x46ef3b819500  ((JJ)Ljava/lang/reflect/Method;)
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

        if (jP.class == 0) {
            // goto LABEL_4;
        }
        if (jP.a == 0) {
            // goto LABEL_4;
        }
        v315 = jP.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jP.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (jP.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= jP.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((jP.c[0] == 0) || (v16 = jP.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = jP.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (jP.c[0] != 0) {
                v315 = jP.c[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.e.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
        if (jP.class == 0) {
            // goto LABEL_4;
        }
        if (jP.b == 0) {
            // goto LABEL_4;
        }
        v315 = jP.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
                if (jP.class == 0) {
                    // goto LABEL_4;
                }
                if (jP.b == 0) {
                    // goto LABEL_4;
                }
                v315 = jP.b(v315);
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
        if (jP.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (jP.a == 0) {
                // goto LABEL_4;
            }
            v315 = jP.a(&AbstractMap.SimpleImmutableEntry.e[0]);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(33195, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 33195, v105);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = jP.b(&0x4186A1E70520);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.e[0].getInterfaces();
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
                            if (jP.class == 0) {
                                // goto LABEL_4;
                            }
                            if (jP.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = jP.b(v315);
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
                        if (jP.c == 0) {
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
                        if (jP.c == 0) {
                            // goto LABEL_289;
                        }
                        jP.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(33196, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 33196, v172);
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
                        if (((int)(NativeSupport.raw(33197, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 33197, v197);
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
                        if (jP.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jP.c[0].getName();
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
                        if (jP.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jP.c[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.e[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.e[0][0];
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
                                if (((int)(NativeSupport.raw(33198, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 33198, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.e[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.e[0].toString();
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
                        if (jP.class == 0) {
                            // goto LABEL_4;
                        }
                        if (jP.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = jP.b(&0x4186A1E70520);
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
            if (jP.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3b81ca20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 163) {
            if ((((int)v138) != 72) && (((int)v138) != 97)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 243) || (((int)v138) == 164)) {
            // label LABEL_11:
            if (jP.class == 0) {
                // goto LABEL_22;
            }
            if (jP.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (jP.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, jP.class, jP.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (jP.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, jP.class, jP.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (jP.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, jP.class, jP.a, arg4);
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
                        case 72:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 243:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 97:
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
        if (jP.class == 0) {
            // goto LABEL_22;
        }
        if (jP.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, jP.class, jP.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (jP.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, jP.class, jP.c);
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
        if (jP.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, jP.class, jP.a, arg4);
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
                                if (v138 == 69) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 214) {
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
        if (((int)(NativeSupport.raw(33199, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 33199, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(33200, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 33200, v110);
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
        if (((int)(NativeSupport.raw(33201, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 33201, v113);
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

    // native EA: 0x46ef3b81e840  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = jP.a(arg0);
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

    // native EA: 0x46ef3b81eef0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (jP.class == 0) {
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
        if (jP.class == 0) {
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
        if (((int)(NativeSupport.raw(33202, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 33202, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(33203, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 33203, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(33204, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 33204, v79);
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
            super.<init>(v86, jP.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b8200a0  (()V)
    // lift confidence: low
    private static void _5acb156d89e32d2420e92ed2a3b6d53e() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v38;
            long v43;
            long v44;
            long v48;
            long v52;
            long v53;
            long v57;
            long v59;
            long v67;
            long v69;
            long v76;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v99;
            long v101;
            long v103;
            long v105;
            long v111;
            long v119;
            long v122;
            long v131;
            long v133;
            long v139;
            long v140;
            long v142;
            int v144;
            long v154;
            long v160;
            long v168;
            long v171;
            long v174;
            long v177;
            long v183;
            int v184;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v213;
            byte v221;
            byte v222;
            byte v223;
            long v226;
            long v228;
            long v229;
            long v230;
            long v237;
            int v238;
            Object[] v240 = new Object[4];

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
            // goto LABEL_197;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.IJ == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jP.class == 0) {
            // goto LABEL_4;
        }
        if (jP.a == 0) {
            // goto LABEL_4;
        }
        jP.a = odd.IJ(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = jP.a ^ 0x7A05F7CDF1F2;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (jP.c == 0) {
            // goto LABEL_4;
        }
        jP.c = new Object[(int)17];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (jP.e == 0) {
            // goto LABEL_4;
        }
        jP.e = new String[(int)17];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jP.a == 0) {
            // goto LABEL_4;
        }
        jP.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(33206, v226))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v67 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v69 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v69[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v69[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v69[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v230 = v67.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v81 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v90 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v92 = new Object[3];
            v92[0] = v67;
            v92[1] = "E";
            v92[2] = v90;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v226 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v226 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v98 = NewGlobalRef(v226);
            v226 = sub_46EF4360ED20(a1, 33206, v98);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 == 0) {
            // goto LABEL_51;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (((int)(NativeSupport.raw(33207, v226))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v103 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v105 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v105[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v111 = MethodType.methodType();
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
            v103.findStatic();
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
            v119 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v122 = env;
            NativeSupport.raw(a1, v119, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v119[1] = Long.TYPE;
            v119[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v131 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v133 = new Object[3];
            v133[0] = v103;
            v133[1] = "E";
            v133[2] = v131;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v226 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v226 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v139 = NewGlobalRef(v226);
            v226 = sub_46EF4360ED20(a1, 33207, v139);
        }
        v38 = new Object[3];
        v38[0] = new String[(int)4];
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        InternalUtil.invokeSpread();
        // label LABEL_51:
        if (((int)(NativeSupport.raw(33208, v229))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v99 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v229 = v99.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v229);
            v48 = sub_46EF4360ED20(a1, 33208, v101);
        }
        v52 = Cipher.getInstance(v48);
        if (((int)(NativeSupport.raw(33209, v228))) != 0) {
        } else {
            __rdtsc();
            v140 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v228 = v140.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v142 = NewGlobalRef(v228);
            v53 = sub_46EF4360ED20(a1, 33209, v142);
        }
        v57 = new byte[8];
        if (v57 != 0) {
            v59 = HIBYTE(jP.a);
            v213 = (int)(((int)(v59 >>> 32)) >>> 32);
            v213 = (byte)v59;
            if ((((int)0) >= v57.length) || (((int)0) < 0)) {
                // label LABEL_200:
                // label LABEL_198:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v57, (int)0, 1, v213);
            while (1) {
                v213 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v57 == 0) {
                    break;
                }
                if ((((int)1) >= v57.length) || (((int)1) < 0)) {
                    // goto LABEL_200;
                }
                NativeSupport.setByteArrayRegion(v57, (int)1, 1, v213);
                if (0 >= 0xFF) {
                    v237 = Cipher.getInstance(v48);
                    v238 = SecretKeyFactory.getInstance(v53);
                    SecretKeyFactory.getInstance(v53) = v238;
                } else {
                    v144 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v57 == 0) {
                        break;
                    }
                    super.<init>(v57);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v53)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v154 = new IvParameterSpec();
                    if (v154 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v154 == 0) {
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
                    if (v237 == 0) {
                        break;
                    }
                    v237.init(2, SecretKeyFactory.getInstance(v53).generateSecret(v57), v154);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v160 = new byte[8];
                    if (v160 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v160.length) {
                        // goto LABEL_200;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_200;
                    }
                    v223 = (int)(SHIBYTE(0xBBD4727B7A6D76C4));
                    NativeSupport.setByteArrayRegion(v160, (int)0, 1, v223);
                    if (((int)1) >= v160.length) {
                        // goto LABEL_200;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_200;
                    }
                    v222 = (int)(SBYTE6(0xBBD4727B7A6D76C4));
                    NativeSupport.setByteArrayRegion(v160, (int)1, 1, v222);
                    if (((int)2) >= v160.length) {
                        // goto LABEL_200;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_200;
                    }
                    v221 = (int)(SBYTE5(0xBBD4727B7A6D76C4));
                    NativeSupport.setByteArrayRegion(v160, (int)2, 1, v221);
                    v168 = (int)(0xBBD4727B7A6D76C4 >>> 32);
                    v168 = SBYTE4(0xBBD4727B7A6D76C4);
                    if (((int)3) >= v160.length) {
                        // goto LABEL_200;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_200;
                    }
                    NativeSupport.setByteArrayRegion(v160, (int)3, 1, v168);
                    v171 = 0xBBD4727B7A6D76C4 >> 24;
                    v171 = SBYTE3(0xBBD4727B7A6D76C4);
                    if (((int)4) >= v160.length) {
                        // goto LABEL_200;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_200;
                    }
                    NativeSupport.setByteArrayRegion(v160, (int)4, 1, v171);
                    v174 = 0xBBD4727B7A6D76C4 >> 16;
                    v174 = SBYTE2(0xBBD4727B7A6D76C4);
                    if (((int)5) >= v160.length) {
                        // goto LABEL_200;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_200;
                    }
                    NativeSupport.setByteArrayRegion(v160, (int)5, 1, v174);
                    v177 = 0xBBD4727B7A6D76C4 >> 8;
                    v177 = SBYTE1(0xBBD4727B7A6D76C4);
                    if (((int)6) >= v160.length) {
                        // goto LABEL_200;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_200;
                    }
                    NativeSupport.setByteArrayRegion(v160, (int)6, 1, v177);
                    if ((((int)7) >= v160.length) || (((int)7) < 0)) {
                        // goto LABEL_200;
                    }
                    NativeSupport.setByteArrayRegion(v160, (int)7, 1, &0xBBD4727B7A6D76C4);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v52 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v183 = v52.doFinal(v160);
                    if ((v52.doFinal(v160)) == 0) {
                        break;
                    }
                    v184 = v52.doFinal(v160).length;
                    if ((((int)0) < v184) && (((int)0) >= 0)) {
                        v185 = GetPrimitiveArrayCritical(v183, 0);
                        ReleasePrimitiveArrayCritical(v183, v185, 2);
                        if ((((int)1) < v183.length) && (((int)1) >= 0)) {
                            v187 = GetPrimitiveArrayCritical(v183, 0);
                            ReleasePrimitiveArrayCritical(v183, v187, 2);
                            if ((((int)2) < v183.length) && (((int)2) >= 0)) {
                                v189 = GetPrimitiveArrayCritical(v183, 0);
                                ReleasePrimitiveArrayCritical(v183, v189, 2);
                                if ((((int)3) < v183.length) && (((int)3) >= 0)) {
                                    v191 = GetPrimitiveArrayCritical(v183, 0);
                                    ReleasePrimitiveArrayCritical(v183, v191, 2);
                                    if ((((int)4) < v183.length) && (((int)4) >= 0)) {
                                        v193 = GetPrimitiveArrayCritical(v183, 0);
                                        ReleasePrimitiveArrayCritical(v183, v193, 2);
                                        if ((((int)5) < v183.length) && (((int)5) >= 0)) {
                                            v195 = GetPrimitiveArrayCritical(v183, 0);
                                            ReleasePrimitiveArrayCritical(v183, v195, 2);
                                            if ((((int)6) < v183.length) && (((int)6) >= 0)) {
                                                v197 = GetPrimitiveArrayCritical(v183, 0);
                                                ReleasePrimitiveArrayCritical(v183, v197, 2);
                                                if ((((int)7) < v183.length) && (((int)7) >= 0)) {
                                                    v199 = GetPrimitiveArrayCritical(v183, 0);
                                                    ReleasePrimitiveArrayCritical(v183, v199, 2);
                                                    if ((v144 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    jP.b = 0xBBD4727B7A6D76C4;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_200;
                }
            }
            // label LABEL_197:
            // goto LABEL_198;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
