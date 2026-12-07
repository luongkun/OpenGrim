package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/dh
public class dh {

    private ER t; // La/ER;
    private List f; // Ljava/util/List;
    private List L; // Ljava/util/List;
    private int[] v; // [I
    private long R; // J
    private static int[] k; // [I
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public dh(ER arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3802ba60  ((La/Y5;)V)
    // lift confidence: low
    public void n(Y5 arg0) {
            long v8;
            long v15;
            long v25;
            long v27;
            long v30;
            long v31;
            long v39;
            long v41;
            long v48;
            long v56;
            long v64;
            long v66;
            long v72;
            long v75;

        v8 = dh.a ^ 0x7BC82EBB839B;
        v15 = Long.valueOf(dh.a ^ 0xDFE57CCE2C3);
        // [invalid target] dh.a ^ 0xDFE57CCE2C3[0] = /*value unresolved*/ null;
        if (self != 0) {
            G1.P(self.R);
            v25 = Long.valueOf(v8);
            v8[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(55145, v75))) == 0) {
                v39 = Object.lookup();
                return;
                v41 = new Class[3];
                v41[0] = MethodHandles.Lookup.class;
                v41[1] = String.class;
                v41[2] = MethodType.class;
                v48 = MethodType.methodType();
                return;
                v39.findStatic();
                v56 = new Class[4];
                v56[0] = Object.class;
                v56[1] = Object.class;
                v56[2] = Long.TYPE;
                v56[3] = Long.TYPE;
                v64 = MethodType.methodType();
                v66 = new Object[3];
                v66[0] = v39;
                v66[1] = "\u00f6";
                v66[2] = v64;
                v75 = InternalUtil.invokeMethodHandle();
                v75 = InternalUtil.spreadOf();
                v72 = NewGlobalRef(v75);
                v75 = sub_46EF4360ED20(env, 55145, v72);
            }
            v27 = new Object[4];
            v27[0] = self;
            v27[1] = v8;
            v30 = Long.valueOf();
            v27[2] = v30;
            v31 = Long.valueOf();
            v27[3] = v31;
            InternalUtil.invokeSpread();
        }
    }

    private void g(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3802cb30  ((La/Yr;)V)
    // lift confidence: high
    public void e(Yr arg0) {
        if (self != 0) {
            self.c(new Object[0]);
        }
    }

    // native EA: 0x46ef3802cc50  ((La/Ya;)V)
    // lift confidence: high
    public void B(Ya arg0) {
        if (self != 0) {
            self.c(new Object[0]);
        }
    }

    // native EA: 0x46ef3802d9b0  ((Ljava/lang/Object;La/tY;La/Priority;)La/zD;)
    // lift confidence: low
    public zD p(Object arg0, tY arg1, Priority arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v44;
            long v50;
            long v51;
            long v55;
            long v61;
            long v64;
            long v72;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v96;
            long v99;
            long v101;
            long v102;
            long v108;
            long v109;
            long v113;
            long v115;
            long v116;
            long v118;
            long v123;
            long v124;
            long v128;
            long v139;
            long v144;
            long v145;
            long v147;
            long v150;
            long v154;
            long v156;
            long v162;
            long v163;
            long v168;
            long v170;
            long v173;
            long v174;
            long v177;
            long v182;
            long v183;
            long v187;
            long v188;
            long v191;
            long v193;
            long v200;
            long v205;
            long v214;
            long v216;
            long v222;
            long v226;
            long v228;
            long v234;
            long v242;
            long v245;
            long v254;
            long v256;
            long v262;
            long v264;
            long v271;
            long v275;
            long v278;
            long v282;
            long v285;
            long v288;
            long v290;
            long v296;
            long v299;
            long v301;
            long v303;
            long v309;
            long v314;
            long v319;
            long v323;
            long v325;
            long v331;
            long v333;
            long v336;
            long v342;
            long v352;
            long v353;
            long v358;
            long v359;
            long v365;
            long v366;
            long v370;
            byte v371;
            long v373;
            long v374;
            long v376;
            long v379;
            long v383;
            long v385;
            long v391;
            long v392;
            long v397;
            long v399;
            long v402;
            long v404;
            long v410;
            long v413;
            long v415;
            long v422;
            long v427;
            long v436;
            long v438;
            long v444;
            long v448;
            long v449;
            long v455;
            long v456;
            long v460;
            byte v461;
            long v463;
            long v464;
            long v467;
            long v474;
            long v476;
            long v482;
            long v483;
            long v488;
            long v490;
            long v493;
            long v495;
            long v501;
            long v504;
            long v509;
            long v510;
            long v514;
            long v516;
            long v518;
            long v525;
            long v530;
            long v539;
            long v541;
            long v547;
            long v549;
            long v552;
            long v554;
            long v557;
            long v561;
            long v565;
            long v566;
            long v568;
            long v571;
            long v576;
            long v577;
            long v578;
            long v579;
            long v580;
            long v582;
            long v585;
            long v586;
            long v589;

        v12 = dh.a ^ 0x54BDAD9F2E59;
        if (((int)(NativeSupport.raw(55147, v576))) == 0) {
            v61 = Object.lookup();
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            v589 = v61.findStatic();
            return null;
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v61;
            v87[1] = "\u00c7";
            v87[2] = v85;
            v576 = InternalUtil.invokeMethodHandle();
            v576 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 55147, v93);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v578 = G1.J(arg0);
        if (tY.class == 0) {
            // goto LABEL_89;
        }
        if (self.b1 == 0) {
            // goto LABEL_89;
        }
        if (arg1 == 0) {
            v95 = env;
            if (NullPointerException.class == 0) {
                v96 = NativeSupport.raw(a1);
                // goto LABEL_90;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_89:
            v96 = NativeSupport.exceptionOccurred();
            // label LABEL_90:
            v99 = env;
            if (Pl.class == 0) {
                // goto LABEL_489;
            }
            if ((NativeSupport.raw(a1, v96, Pl.class)) == 0) {
                // goto LABEL_490;
            }
            // goto LABEL_92;
        }
        v577 = arg1.b1();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (v577 == 0) {
            // label LABEL_111:
            // goto LABEL_112;
        }
        if (((int)(NativeSupport.raw(55153, v576))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_150;
            }
            if (lookup == 0) {
                // goto LABEL_150;
            }
            v144 = Object.lookup();
            // goto LABEL_150;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_302;
            }
            v264 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, v264, 0, MethodHandles.Lookup.class);
            v30 = env;
            if (String.class == 0) {
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, v264, 1, String.class);
            v30 = env;
            if (MethodType.class == 0) {
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, v264, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_150;
            }
            v271 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (dh.class == 0) {
                // goto LABEL_150;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_150;
            }
            v275 = env;
            if (self.findStatic == 0) {
                // goto LABEL_307;
            }
            v565 = NativeSupport.raw(a1, "a");
            v586 = v144.findStatic();
            // goto LABEL_150;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_302;
            }
            v278 = NativeSupport.raw(a1, 2, Class.class, 0, v565, v271, MethodHandles.Lookup.class, v576);
            if (Long.class == 0) {
                // goto LABEL_150;
            }
            v282 = env;
            if (Long.TYPE == 0) {
                // label LABEL_319:
                v145 = NativeSupport.raw(a1);
                // label LABEL_303:
                v333 = env;
                if (Pl.class == 0) {
                    // goto LABEL_436;
                }
                if ((NativeSupport.raw(a1, v145, Pl.class)) == 0) {
                    if ((v145 instanceof Pl) == 0) {
                        // goto LABEL_490;
                    }
                    // label LABEL_173:
                    // label LABEL_174:
                    if (((int)(NativeSupport.raw(55157, v576))) != 0) {
                        // label LABEL_175:
                        v177 = new Object[3];
                        v177[0] = v145;
                        v182 = Long.valueOf();
                        v177[1] = v182;
                        v183 = Long.valueOf();
                        v177[2] = v183;
                        v187 = InternalUtil.invokeSpread();
                        if (v187 == 0) {
                            // goto LABEL_270;
                        }
                        // label LABEL_185:
                        v188 = env;
                        // label LABEL_491:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    v191 = Object.lookup();
                    return null;
                    v193 = new Class[3];
                    v193[0] = MethodHandles.Lookup.class;
                    v193[1] = String.class;
                    v193[2] = MethodType.class;
                    v200 = MethodType.methodType();
                    return null;
                    v191.findStatic();
                    return null;
                    v205 = new Class[3];
                    v205[0] = Object.class;
                    v205[1] = Long.TYPE;
                    v205[2] = Long.TYPE;
                    v214 = MethodType.methodType();
                    v216 = new Object[3];
                    v216[0] = v191;
                    v216[1] = "\u00c7";
                    v216[2] = v214;
                    v576 = InternalUtil.invokeMethodHandle();
                    v576 = InternalUtil.spreadOf();
                    v222 = NewGlobalRef(v576);
                    // label LABEL_214:
                    v576 = sub_46EF4360ED20(a1, 55157, v222);
                    // goto LABEL_175;
                }
                // label LABEL_92:
                if (((int)(NativeSupport.raw(55156, v576))) != 0) {
                    // goto LABEL_93;
                }
                // label LABEL_109:
                v116 = NativeSupport.exceptionOccurred();
                // label LABEL_171:
                v99 = env;
                if (Pl.class == 0) {
                    // goto LABEL_489;
                }
                if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
                    // goto LABEL_490;
                }
                // goto LABEL_173;
                v101 = env;
                if (Class.class == 0) {
                    // goto LABEL_170;
                }
                v147 = NativeSupport.raw(a1, 3, Class.class, 0);
                v101 = env;
                // label LABEL_170:
                v116 = NativeSupport.raw(a1);
                // goto LABEL_171;
                NativeSupport.raw(a1, v147, 2, v150);
                if (methodType == 0) {
                    // goto LABEL_109;
                }
                v154 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                // goto LABEL_109;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_109;
                }
                v156 = env;
                if (self.findStatic == 0) {
                    v116 = NativeSupport.raw(a1);
                    // goto LABEL_171;
                }
                v561 = NativeSupport.raw(a1, "a");
                v115.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                if (Pl.class == 0) {
                    // goto LABEL_471;
                }
                v162 = env;
                v163 = NativeSupport.raw(a1, 3, Class.class, 0, v561, v154, MethodHandles.Lookup.class);
                v162 = env;
                NativeSupport.raw(a1, v163, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_169;
                }
                v168 = env;
                if (Long.TYPE == 0) {
                    v174 = NativeSupport.raw(a1);
                    // goto LABEL_317;
                }
                v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v163[1] = v170;
                v163[2] = Long.TYPE;
                // label LABEL_169:
                // label LABEL_317:
                if ((v174 instanceof Pl) == 0) {
                    // goto LABEL_536;
                }
                // goto LABEL_174;
                v162 = env;
                v336 = NativeSupport.raw(a1, 3, Object.class, 0, v163);
                v336[0] = v115;
                v336[1] = "\u00c7";
                v336[2] = v173;
                v576 = InternalUtil.invokeMethodHandle();
                v576 = InternalUtil.spreadOf();
                v342 = NewGlobalRef(v576);
                v576 = sub_46EF4360ED20(a1, 55156, v342);
                // label LABEL_93:
                v101 = env;
                v102 = NativeSupport.raw(a1, 3, Object.class, 0);
                v102[0] = v174;
                v108 = Long.valueOf();
                v102[1] = v108;
                v109 = Long.valueOf();
                v102[2] = v109;
                v113 = InternalUtil.invokeSpread();
                if (v113 != 0) {
                    Throw();
                } else {
                    v299 = env;
                    if (NullPointerException.class == 0) {
                        v116 = NativeSupport.raw(a1);
                        // goto LABEL_171;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_109;
                // goto LABEL_170;
                // goto LABEL_169;
                v174 = NativeSupport.raw(a1);
                // goto LABEL_317;
            }
            v285 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v278[0] = v285;
            v278[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_150;
            }
            v288 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_302;
            }
            v290 = NativeSupport.raw(a1, 3, Object.class, 0, v278);
            v290[0] = v144;
            v290[1] = "\u00dc";
            v290[2] = v288;
            if (InternalUtil.class == 0) {
                // goto LABEL_150;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_150;
            }
            v576 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_150;
            }
            v576 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            v296 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 55153, v296);
        }
        v30 = env;
        if (Object.class == 0) {
            // label LABEL_302:
            v145 = NativeSupport.raw(a1);
            // goto LABEL_303;
        }
        v31 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_150;
        }
        v37 = Long.valueOf();
        v31[0] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        v38 = Long.valueOf();
        v31[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_150;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_150;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_150;
        }
        v42 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (((int)(NativeSupport.raw(55154, v576))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_150;
            }
            if (lookup == 0) {
                // goto LABEL_150;
            }
            v301 = Object.lookup();
            // goto LABEL_150;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_302;
            }
            v303 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, v303, 0, MethodHandles.Lookup.class);
            v30 = env;
            if (String.class == 0) {
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, v303, 1, String.class);
            v30 = env;
            if (MethodType.class == 0) {
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, v303, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_150;
            }
            v309 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            // goto LABEL_150;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_150;
            }
            v275 = env;
            v566 = NativeSupport.raw(a1, "a");
            v301.findStatic();
            // goto LABEL_150;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_302;
            }
            v314 = NativeSupport.raw(a1, 3, Class.class, 0, v566, v309, MethodHandles.Lookup.class);
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, v314, 0, Object.class);
            v282 = env;
            v319 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v314[1] = v319;
            v314[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_150;
            }
            v323 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_302;
            }
            v325 = NativeSupport.raw(a1, 3, Object.class, 0, v314);
            v325[0] = v301;
            v325[1] = "\u00f6";
            v325[2] = v323;
            if (InternalUtil.class == 0) {
                // goto LABEL_150;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_150;
            }
            v576 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_150;
            }
            v576 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_150;
            }
            v331 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 55154, v331);
            // goto LABEL_36;
            // goto LABEL_319;
            // label LABEL_150:
            v145 = NativeSupport.exceptionOccurred();
            // goto LABEL_303;
            // label LABEL_307:
            v145 = NativeSupport.raw(a1);
            // goto LABEL_303;
        }
        // label LABEL_36:
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_302;
        }
        v44 = NativeSupport.raw(a1, 3, Object.class, 0, v31);
        v44[0] = v42;
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        if (Long.class == 0) {
            // goto LABEL_150;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_150;
        }
        v50 = Long.valueOf();
        v44[1] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        v51 = Long.valueOf();
        v44[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_150;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_150;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_150;
        }
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (v55 == 0) {
            // goto LABEL_111;
        }
        if (self == 0) {
        }
        if (arg1 == 0) {
            // goto LABEL_488;
        }
        v578 = arg1.b1();
        if (self.t == 0) {
            // goto LABEL_488;
        }
        v577 = self.t.B(v578);
        // label LABEL_112:
        v586 = v577;
        if (((int)(NativeSupport.raw(55158, v576))) == 0) {
            v226 = Object.lookup();
            return null;
            v228 = new Class[3];
            v228[0] = MethodHandles.Lookup.class;
            v228[1] = String.class;
            v228[2] = MethodType.class;
            v234 = MethodType.methodType();
            return null;
            v226.findStatic();
            v242 = new Class[3];
            v245 = env;
            NativeSupport.raw(a1, v242, 0, Object.class);
            v242[1] = Long.TYPE;
            v242[2] = Long.TYPE;
            v254 = MethodType.methodType();
            v256 = new Object[3];
            v256[0] = v226;
            v256[1] = "\u00f6";
            v256[2] = v254;
            v576 = InternalUtil.invokeMethodHandle();
            v576 = InternalUtil.spreadOf();
            v262 = NewGlobalRef(v576);
            v576 = sub_46EF4360ED20(a1, 55158, v262);
        }
        v118 = new Object[3];
        v118[0] = arg2;
        v123 = Long.valueOf();
        v118[1] = v123;
        v124 = Long.valueOf();
        v118[2] = v124;
        v128 = InternalUtil.invokeSpread();
        v579 = v128.intValue();
        v580 = v586;
        v577 = G1.o(v578);
        if (v24 == 0) {
            if (arg1 != 0) {
                v577 = arg1.b1();
                if (v577 == 0) {
                    return null;
                }
                if ((v578 == 0) || ((v578 instanceof xC) == 0)) {
                    return null;
                }
                // goto LABEL_128;
                v444 = NativeSupport.exceptionOccurred();
                v333 = env;
                if ((NativeSupport.raw(a1, v444, Pl.class)) == 0) {
                    v461 = v444 instanceof Pl;
                    // goto LABEL_475;
                }
                if (((int)(NativeSupport.raw(55161, v576))) != 0) {
                    // label LABEL_423:
                    v448 = env;
                    v449 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v449[0] = v444;
                    if (Long.class == 0) {
                        // goto LABEL_442;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_442;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_442;
                    }
                    v455 = Long.valueOf();
                    v449[1] = v455;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_442;
                    }
                    v456 = Long.valueOf();
                    v449[2] = v456;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_442;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_442;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_442;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_442;
                    }
                    v460 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_442;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_442;
                    }
                    if (v460 != 0) {
                        Throw();
                        // label LABEL_442:
                        v464 = NativeSupport.exceptionOccurred();
                        // goto LABEL_473;
                    }
                    v554 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_442;
                    v464 = NativeSupport.raw(a1);
                    // label LABEL_473:
                    v99 = env;
                    v461 = NativeSupport.raw(a1, v464, Pl.class);
                    // label LABEL_475:
                    if (v461 != 0) {
                        // goto LABEL_477;
                    }
                    // label LABEL_490:
                    v188 = env;
                    // goto LABEL_491;
                    // label LABEL_489:
                    NativeSupport.raw(a1);
                    // goto LABEL_490;
                    // label LABEL_472:
                    v464 = NativeSupport.raw(a1);
                    // goto LABEL_473;
                }
                if (Object.class == 0) {
                    // goto LABEL_442;
                }
                if (lookup == 0) {
                    // goto LABEL_442;
                }
                v463 = Object.lookup();
                // goto LABEL_442;
                v448 = env;
                if (Class.class == 0) {
                    // goto LABEL_472;
                }
                v467 = NativeSupport.raw(a1, 3, Class.class, 0);
                v448 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_472;
                }
                NativeSupport.raw(a1, v467, 0, MethodHandles.Lookup.class);
                v448 = env;
                if (String.class == 0) {
                    // goto LABEL_472;
                }
                NativeSupport.raw(a1, v467, 1, String.class);
                v448 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_472;
                }
                NativeSupport.raw(a1, v467, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_442;
                }
                v474 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_442;
                }
                // goto LABEL_442;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_442;
                }
                v476 = env;
                if (self.findStatic == 0) {
                    v464 = NativeSupport.raw(a1);
                    // goto LABEL_473;
                }
                v571 = NativeSupport.raw(a1, "a");
                v585 = v463.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_442;
                }
                v482 = env;
                v483 = NativeSupport.raw(a1, 3, Class.class, 0, v571, v474, MethodHandles.Lookup.class);
                v482 = env;
                NativeSupport.raw(a1, v483, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_470;
                }
                v488 = env;
                if (Long.TYPE == 0) {
                    v501 = NativeSupport.raw(a1);
                    // goto LABEL_534;
                }
                v490 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v483[1] = v490;
                v483[2] = Long.TYPE;
                // label LABEL_470:
                // goto LABEL_534;
                v482 = env;
                v495 = NativeSupport.raw(a1, 3, Object.class, 0, v483);
                v495[0] = v463;
                v495[1] = "\u00c7";
                v495[2] = v493;
                v576 = InternalUtil.invokeMethodHandle();
                v576 = InternalUtil.spreadOf();
                v557 = NewGlobalRef(v576);
                v576 = sub_46EF4360ED20(a1, 55161, v557);
                // goto LABEL_423;
                // goto LABEL_470;
                v501 = NativeSupport.raw(a1);
                // label LABEL_534:
                if ((v501 instanceof Pl) != 0) {
                    // label LABEL_477:
                    if (((int)(NativeSupport.raw(55162, v576))) == 0) {
                        v516 = Object.lookup();
                        return null;
                        v518 = new Class[3];
                        v518[0] = MethodHandles.Lookup.class;
                        v518[1] = String.class;
                        v518[2] = MethodType.class;
                        v525 = MethodType.methodType();
                        return null;
                        v516.findStatic();
                        return null;
                        v530 = new Class[3];
                        v530[0] = Object.class;
                        v530[1] = Long.TYPE;
                        v530[2] = Long.TYPE;
                        v539 = MethodType.methodType();
                        v541 = new Object[3];
                        v541[0] = v516;
                        v541[1] = "\u00c7";
                        v541[2] = v539;
                        v576 = InternalUtil.invokeMethodHandle();
                        v576 = InternalUtil.spreadOf();
                        v547 = NewGlobalRef(v576);
                        v576 = sub_46EF4360ED20(a1, 55162, v547);
                    }
                    v504 = new Object[3];
                    v504[0] = v501;
                    v509 = Long.valueOf();
                    v504[1] = v509;
                    v510 = Long.valueOf();
                    v504[2] = v510;
                    v514 = InternalUtil.invokeSpread();
                    if (v514 == 0) {
                        // goto LABEL_488;
                    }
                    // goto LABEL_185;
                }
                // label LABEL_536:
                v188 = env;
                // goto LABEL_491;
                // goto LABEL_471;
                // label LABEL_436:
                NativeSupport.raw(a1);
                // label LABEL_437:
                // goto LABEL_490;
            } else {
                v352 = env;
                if (NullPointerException.class == 0) {
                    v353 = NativeSupport.raw(a1);
                    // label LABEL_338:
                    v333 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_436;
                    }
                    if ((NativeSupport.raw(a1, v353, Pl.class)) == 0) {
                        v371 = v353 instanceof Pl;
                        // label LABEL_389:
                        if (v371 == 0) {
                            // goto LABEL_490;
                        }
                        // label LABEL_391:
                        if (((int)(NativeSupport.raw(55160, v576))) != 0) {
                            // goto LABEL_175;
                        }
                        v413 = Object.lookup();
                        return null;
                        v415 = new Class[3];
                        v415[0] = MethodHandles.Lookup.class;
                        v415[1] = String.class;
                        v415[2] = MethodType.class;
                        v422 = MethodType.methodType();
                        return null;
                        v413.findStatic();
                        return null;
                        v427 = new Class[3];
                        v427[0] = Object.class;
                        v427[1] = Long.TYPE;
                        v427[2] = Long.TYPE;
                        v436 = MethodType.methodType();
                        v438 = new Object[3];
                        v438[0] = v413;
                        v438[1] = "\u00c7";
                        v438[2] = v436;
                        v576 = InternalUtil.invokeMethodHandle();
                        v576 = InternalUtil.spreadOf();
                        v222 = NewGlobalRef(v576);
                        // goto LABEL_214;
                    }
                    if (((int)(NativeSupport.raw(55159, v576))) != 0) {
                        // label LABEL_341:
                        v358 = env;
                        v359 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v359[0] = v353;
                        v365 = Long.valueOf();
                        v359[1] = v365;
                        v366 = Long.valueOf();
                        v359[2] = v366;
                        v370 = InternalUtil.invokeSpread();
                        if (v370 != 0) {
                            Throw();
                        } else {
                            v549 = env;
                            if (NullPointerException.class == 0) {
                                v374 = NativeSupport.raw(a1);
                                // goto LABEL_387;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_358;
                        // goto LABEL_386;
                    }
                    // label LABEL_358:
                    v374 = NativeSupport.exceptionOccurred();
                    // label LABEL_387:
                    v99 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_489;
                    }
                    v371 = NativeSupport.raw(a1, v374, Pl.class);
                    // goto LABEL_389;
                    v358 = env;
                    if (Class.class == 0) {
                        // goto LABEL_386;
                    }
                    v376 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v358 = env;
                    // label LABEL_386:
                    v374 = NativeSupport.raw(a1);
                    // goto LABEL_387;
                    NativeSupport.raw(a1, v376, 2, v379);
                    if (methodType == 0) {
                        // goto LABEL_358;
                    }
                    v383 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    // goto LABEL_358;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_358;
                    }
                    v385 = env;
                    if (self.findStatic == 0) {
                        v374 = NativeSupport.raw(a1);
                        // goto LABEL_387;
                    }
                    v568 = NativeSupport.raw(a1, "a");
                    v373.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    v391 = env;
                    v392 = NativeSupport.raw(a1, 3, Class.class, 0, v568, v383, MethodHandles.Lookup.class);
                    v391 = env;
                    NativeSupport.raw(a1, v392, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_385;
                    }
                    v397 = env;
                    if (Long.TYPE == 0) {
                        v410 = NativeSupport.raw(a1);
                        // goto LABEL_524;
                    }
                    v399 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v392[1] = v399;
                    v392[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_385;
                    }
                    v402 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_385;
                    }
                    v391 = env;
                    v404 = NativeSupport.raw(a1, 3, Object.class, 0, v392);
                    v404[0] = v373;
                    v404[1] = "\u00c7";
                    v404[2] = v402;
                    v576 = InternalUtil.invokeMethodHandle();
                    v576 = InternalUtil.spreadOf();
                    v552 = NewGlobalRef(v576);
                    v576 = sub_46EF4360ED20(a1, 55159, v552);
                    // goto LABEL_341;
                    // label LABEL_385:
                    v410 = NativeSupport.exceptionOccurred();
                    // label LABEL_524:
                    if ((v410 instanceof Pl) == 0) {
                        // goto LABEL_536;
                    }
                    // goto LABEL_391;
                    v410 = NativeSupport.raw(a1);
                    // goto LABEL_524;
                    // label LABEL_471:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_437;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v353 = NativeSupport.exceptionOccurred();
            // goto LABEL_338;
        }
        // label LABEL_128:
        if ((v410 instanceof xC) == 0) {
            // goto LABEL_330;
        }
        v139 = new a();
        if (v139 != 0) {
            v582 = arg1.b1();
            if (v139 != 0) {
                super.<init>(v577);
                if (self.f != 0) {
                    v577 = self.f.add(v139);
                    return null;
                }
            }
            // label LABEL_488:
            // label LABEL_330:
            // label LABEL_270:
        }
    }

    // native EA: 0x46ef3802cd70  ((Ljava/lang/Object;La/Priority;La/CEb;[La/CEb;)La/zD;)
    // lift confidence: medium
    public zD M(Object arg0, Priority arg1, CEb arg2, CEb[] arg3) {
            long v12;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v35;
            long v42;
            long v50;
            long v59;
            long v61;
            long v67;
            long v70;
            long v71;
            long v72;

        v12 = dh.a ^ 0x31C75B1A51A4;
        v71 = G1.J(arg0);
        if (((int)(NativeSupport.raw(55146, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v33.findStatic();
            v50 = new Class[3];
            v50[0] = Object.class;
            v50[1] = Long.TYPE;
            v50[2] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v33;
            v61[1] = "\u00f6";
            v61[2] = v59;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 55146, v67);
        }
        v17 = new Object[3];
        v17[0] = arg1;
        v22 = Long.valueOf();
        v17[1] = v22;
        v23 = Long.valueOf();
        v17[2] = v23;
        v27 = InternalUtil.invokeSpread();
        v72 = v27.intValue();
        v71 = G1.Z(v71);
    }

    public boolean w(Object arg0, CEb arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3802d900  ((La/CEb;)Ljava/lang/Object;)
    // lift confidence: high
    public Object Y(CEb arg0) {
            long v7;

            return v7 = G1.l(arg0);
    }

    // native EA: 0x46ef38033f10  ((Ljava/lang/Object;La/CEb;)V)
    // lift confidence: high
    public void y(Object arg0, CEb arg1) {
        G1.Y(arg0, arg1);
    }

    // native EA: 0x46ef38033fb0  (()J)
    // lift confidence: high
    public long m() {
            return self.R;
    }

    public zC h() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef380340b0  (()La/zr;)
    // lift confidence: medium
    public zr N() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v26;
            long v27;
            long v31;
            long v34;
            long v39;
            long v40;
            long v45;
            long v47;
            long v54;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v83;
            long v88;
            long v94;
            long v97;
            long v105;
            long v107;
            long v111;
            long v113;
            long v115;
            long v122;
            long v127;
            long v130;
            long v138;
            long v140;
            long v146;
            long v155;
            long v156;

        if (((int)(NativeSupport.raw(55148, v155))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v156 = v45.findStatic();
            return null;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "\u00c7";
            v70[2] = v68;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 55148, v76);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(55149, v155))) == 0) {
            v78 = Object.lookup();
            return null;
            v80 = new Class[3];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v88 = MethodType.methodType();
            v78.findStatic();
            return null;
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, Object.class);
            v94[1] = Long.TYPE;
            v94[2] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v78;
            v107[1] = "\u00f6";
            v107[2] = v105;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 55149, v111);
        }
        v20 = new Object[3];
        v20[0] = self;
        v26 = Long.valueOf();
        v20[1] = v26;
        v27 = Long.valueOf();
        v20[2] = v27;
        v31 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(55152, v155))) == 0) {
            v113 = Object.lookup();
            return null;
            v115 = new Class[3];
            v115[0] = MethodHandles.Lookup.class;
            v115[1] = String.class;
            v115[2] = MethodType.class;
            v122 = MethodType.methodType();
            return null;
            v113.findStatic();
            return null;
            v127 = new Class[3];
            v130 = env;
            NativeSupport.raw(a1, v127, 0, Object.class);
            v127[1] = Long.TYPE;
            v127[2] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v113;
            v140[1] = "\u00f6";
            v140[2] = v138;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v146 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 55152, v146);
        }
        v34 = new Object[3];
        v34[0] = v31;
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        InternalUtil.invokeSpread();
    }

    public boolean w() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef38035a40  ((D)La/dy;)
    // lift confidence: low
    public dy y(double arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v41;
            long v43;
            long v44;
            long v51;
            long v53;
            long v58;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v94;
            long v96;
            long v103;
            long v110;
            long v111;
            long v116;
            long v119;
            long v121;
            long v127;
            long v129;
            long v135;
            long v136;
            long v140;
            int v142;
            long v145;
            long v147;
            long v148;
            long v155;
            long v157;
            long v163;
            long v165;
            long v166;
            long v171;
            long v174;
            long v176;
            long v182;
            long v184;
            long v185;
            long v191;
            long v192;
            long v196;
            long v202;
            long v204;
            long v211;
            long v216;
            long v222;
            long v225;
            long v227;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v239;
            byte v241;
            long v242;
            byte v245;
            long v253;
            long v254;
            long v260;
            long v261;
            long v265;
            long v267;
            long v268;
            long v272;
            long v273;
            long v279;
            long v280;
            long v284;
            long v286;
            long v287;
            long v289;
            long v292;
            long v296;
            long v298;
            long v304;
            long v305;
            long v306;
            long v310;
            long v312;
            long v315;
            long v316;
            long v318;
            long v320;
            long v322;
            long v329;
            long v334;
            long v343;
            long v345;
            long v351;
            long v355;
            long v362;
            long v364;
            long v370;
            long v371;
            long v376;
            long v378;
            long v381;
            long v382;
            long v385;
            long v390;
            long v391;
            long v395;
            long v398;
            long v400;
            long v407;
            long v412;
            long v421;
            long v423;
            long v430;
            long v432;
            long v434;
            long v440;
            long v444;
            long v450;
            long v454;
            long v457;
            long v464;
            long v466;
            long v470;
            long v473;

        if (dh.class == 0) {
            // goto LABEL_4;
        }
        if (dh.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = dh.a ^ 0x24E8B92DCAF2;
        if (((int)(NativeSupport.raw(55155, v466))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v202 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v204 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v204[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v204[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v204[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v211 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v470 = v202.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v216 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v222 = GetStaticObjectField(Long.class);
            v216[0] = v222;
            v216[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v225 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v227 = new Object[3];
            v227[0] = v202;
            v227[1] = "\u00c7";
            v227[2] = v225;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v466 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v466 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v233 = NewGlobalRef(v466);
            v466 = sub_46EF4360ED20(a1, 55155, v233);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v28 = Long.valueOf(dh.a ^ 0x7CA21F5994D7);
        // [invalid target] dh.a ^ 0x7CA21F5994D7[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dh.class == 0) {
            // goto LABEL_4;
        }
        if (self.W == 0) {
            // goto LABEL_4;
        }
        if (self == 0) {
            // goto LABEL_378;
        }
        v464 = self.W(dh.a ^ 0x7CA21F5994D7);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v464 == 0) {
            // label LABEL_378:
            // label LABEL_379:
            // goto LABEL_4;
        }
        v464 = v464.iterator();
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
            if (v464 == 0) {
                // goto LABEL_378;
            }
            v464 = (int)(v464.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v464) == 0) {
                // goto LABEL_282;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v464 == 0) {
                // goto LABEL_378;
            }
            v464 = v464.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (xC.class == 0) {
                // goto LABEL_4;
            }
            if ((v464 instanceof xC) == 0) {
                // label LABEL_231:
                // goto LABEL_379;
            }
            if (v22 != 0) {
                // goto LABEL_43;
            }
            if (((int)(NativeSupport.raw(55163, v466))) == 0) {
                break;
            }
            // label LABEL_173:
            v184 = env;
            if (Object.class == 0) {
                v242 = NativeSupport.raw(a1);
                // goto LABEL_228;
            }
            v185 = NativeSupport.raw(a1, 3, Object.class, 0);
            v185[0] = v464;
            if (Long.class == 0) {
                // goto LABEL_227;
            }
            if (Long.class == 0) {
                // goto LABEL_227;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_227;
            }
            v191 = Long.valueOf();
            v185[1] = v191;
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            v192 = Long.valueOf();
            v185[2] = v192;
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_227;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_227;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_227;
            }
            v196 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            // label LABEL_227:
            v242 = NativeSupport.exceptionOccurred();
            // label LABEL_228:
            v239 = env;
            if (Pl.class == 0) {
                // goto LABEL_273;
            }
            if ((NativeSupport.raw(a1, v242, Pl.class)) != 0) {
                // goto LABEL_236;
            }
            v245 = v242 instanceof Pl;
            // goto LABEL_311;
            v464 = (int)(v196.method());
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (((int)v464) != 0) {
                // label LABEL_43:
                if (zC.class == 0) {
                    // goto LABEL_4;
                }
                if ((v464 instanceof zC) == 0) {
                    // goto LABEL_231;
                }
                0x777315FE684D08D4 = arg0;
                if (zC.class == 0) {
                    // goto LABEL_4;
                }
                if (self.V == 0) {
                    // goto LABEL_4;
                }
                if (v464 == 0) {
                    // goto LABEL_378;
                }
                v464 = v464.V(0x777315FE684D08D4);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v22 != 0) {
                    // label LABEL_282:
                    if (0 != 0) {
                        PopLocalFrame();
                    }
                    return null;
                }
                if (v464 == 0) {
                    // goto LABEL_139;
                }
                if (0 != 0) {
                    if (((int)(NativeSupport.raw(55177, v466))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_222;
                        }
                        if (lookup == 0) {
                            // goto LABEL_222;
                        }
                        v41 = Object.lookup();
                        // goto LABEL_222;
                        v43 = env;
                        if (Class.class == 0) {
                            // goto LABEL_256;
                        }
                        v44 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v43 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_256;
                        }
                        NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
                        v43 = env;
                        if (String.class == 0) {
                            // goto LABEL_256;
                        }
                        NativeSupport.raw(a1, v44, 1, String.class);
                        v43 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_256;
                        }
                        NativeSupport.raw(a1, v44, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_222;
                        }
                        v51 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_222;
                        }
                        // goto LABEL_222;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_222;
                        }
                        v53 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_413;
                        }
                        NativeSupport.raw(a1, "a");
                        v473 = v41.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_222;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_222;
                        }
                        v58 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_288;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v43 = env;
                        if (Class.class == 0) {
                            // goto LABEL_256;
                        }
                        v60 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v43 = env;
                        if (Object.class == 0) {
                            // goto LABEL_256;
                        }
                        NativeSupport.raw(a1, v60, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_222;
                        }
                        v58 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_288:
                            v235 = NativeSupport.raw(a1);
                            // goto LABEL_257;
                        }
                        v66 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v60[1] = v66;
                        v60[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_222;
                        }
                        v69 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_222;
                        }
                        v43 = env;
                        if (Object.class == 0) {
                            // goto LABEL_256;
                        }
                        v71 = NativeSupport.raw(a1, 3, Object.class, 0, v60, v51);
                        v71[0] = v41;
                        v71[1] = "\u00f6";
                        v71[2] = v69;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_222;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_222;
                        }
                        v466 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_222;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_222;
                        }
                        v466 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_222;
                        }
                        v77 = NewGlobalRef(v466);
                        v466 = sub_46EF4360ED20(a1, 55177, v77);
                    }
                    v79 = env;
                    if (Object.class == 0) {
                        // goto LABEL_286;
                    }
                    v80 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v80[0] = v464;
                    if (Long.class == 0) {
                        // goto LABEL_223;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_223;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_223;
                    }
                    v86 = Long.valueOf();
                    v80[1] = v86;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_222;
                    }
                    v87 = Long.valueOf();
                    v80[2] = v87;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_222;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_223;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_223;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_223;
                    }
                    v91 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_222;
                    }
                    // label LABEL_223:
                    v236 = NativeSupport.exceptionOccurred();
                    // goto LABEL_224;
                    v464 = v91.method();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_222;
                    }
                    if (((int)(NativeSupport.raw(55179, v466))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_223;
                        }
                        if (lookup == 0) {
                            // goto LABEL_222;
                        }
                        v94 = Object.lookup();
                        // goto LABEL_222;
                        v43 = env;
                        if (Class.class == 0) {
                            // goto LABEL_256;
                        }
                        v96 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v43 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_256;
                        }
                        NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
                        v43 = env;
                        if (String.class == 0) {
                            // goto LABEL_256;
                        }
                        NativeSupport.raw(a1, v96, 1, String.class);
                        v43 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_256;
                        }
                        NativeSupport.raw(a1, v96, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_222;
                        }
                        v103 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_222;
                        }
                        // goto LABEL_222;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_222;
                        }
                        v53 = env;
                        if (self.findStatic == 0) {
                            // label LABEL_413:
                            v235 = NativeSupport.raw(a1);
                            // label LABEL_257:
                            v239 = env;
                            if ((NativeSupport.raw(a1, v235, Pl.class)) != 0) {
                                // label LABEL_259:
                                if (((int)(NativeSupport.raw(55180, v466))) != 0) {
                                    // goto LABEL_260;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_278;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_278;
                                }
                                v286 = Object.lookup();
                                // goto LABEL_278;
                                v272 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_361;
                                }
                                v355 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v272 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_361;
                                }
                                NativeSupport.raw(a1, v355, 0, MethodHandles.Lookup.class);
                                v272 = env;
                                if (String.class == 0) {
                                    // goto LABEL_361;
                                }
                                NativeSupport.raw(a1, v355, 1, String.class);
                                v272 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_361;
                                }
                                NativeSupport.raw(a1, v355, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_278;
                                }
                                v362 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_278;
                                }
                                // goto LABEL_278;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_278;
                                }
                                v364 = env;
                                if (self.findStatic == 0) {
                                    v287 = NativeSupport.raw(a1);
                                    // goto LABEL_362;
                                }
                                v457 = NativeSupport.raw(a1, "a");
                                v286.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_278;
                                }
                                v370 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_442;
                                }
                                v371 = NativeSupport.raw(a1, 3, Class.class, 0, v457, v362);
                                v370 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_442;
                                }
                                NativeSupport.raw(a1, v371, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_360;
                                }
                                v376 = env;
                                if (Long.TYPE != 0) {
                                    v378 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v371[1] = v378;
                                    v371[2] = Long.TYPE;
                                    // label LABEL_360:
                                    // goto LABEL_443;
                                    v370 = env;
                                    v444 = NativeSupport.raw(a1, 3, Object.class, 0, v371);
                                    v444[0] = v286;
                                    v444[1] = "\u00c7";
                                    v444[2] = v381;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_360;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_360;
                                    }
                                    v466 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_360;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_360;
                                    }
                                    v466 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_360;
                                    }
                                    v450 = NewGlobalRef(v466);
                                    v466 = sub_46EF4360ED20(a1, 55180, v450);
                                    // label LABEL_260:
                                    v272 = env;
                                    v273 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v273[0] = v235;
                                    v279 = Long.valueOf();
                                    v273[1] = v279;
                                    v280 = Long.valueOf();
                                    v273[2] = v280;
                                    v284 = InternalUtil.invokeSpread();
                                    if (v284 != 0) {
                                        Throw();
                                        // goto LABEL_278;
                                    }
                                    v432 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_278;
                                    v287 = NativeSupport.raw(a1);
                                    // label LABEL_362:
                                    v318 = env;
                                    v241 = NativeSupport.raw(a1, v287, Pl.class);
                                    // goto LABEL_364;
                                    // label LABEL_381:
                                    NativeSupport.raw(a1);
                                    // label LABEL_382:
                                    Throw(v287);
                                    // goto LABEL_4;
                                    // label LABEL_278:
                                    v287 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_362;
                                    // label LABEL_361:
                                    v287 = NativeSupport.raw(a1);
                                    // goto LABEL_362;
                                    // label LABEL_442:
                                    v382 = NativeSupport.raw(a1);
                                } else {
                                    v382 = NativeSupport.raw(a1);
                                }
                                // label LABEL_443:
                                if ((v382 instanceof Pl) != 0) {
                                    // label LABEL_366:
                                    if (((int)(NativeSupport.raw(55183, v466))) != 0) {
                                        // label LABEL_367:
                                        v385 = new Object[3];
                                        v385[0] = v382;
                                        v390 = Long.valueOf();
                                        v385[1] = v390;
                                        v391 = Long.valueOf();
                                        v385[2] = v391;
                                        v395 = InternalUtil.invokeSpread();
                                        if (v395 == 0) {
                                            // goto LABEL_378;
                                        }
                                        Throw();
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v398 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v400 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v400[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v400[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v400[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v407 = MethodType.methodType();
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
                                    v398.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v412 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v412[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v412[1] = Long.TYPE;
                                    v412[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v421 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v423 = new Object[3];
                                    v423[0] = v398;
                                    v423[1] = "\u00c7";
                                    v423[2] = v421;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v466 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v466 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v351 = NewGlobalRef(v466);
                                    // label LABEL_411:
                                    v466 = sub_46EF4360ED20(a1, 55183, v351);
                                    // goto LABEL_367;
                                }
                                // label LABEL_445:
                                Throw(v382);
                                // goto LABEL_4;
                                // label LABEL_420:
                                v237 = NativeSupport.exceptionOccurred();
                                // label LABEL_274:
                                // goto LABEL_382;
                            }
                            if ((v237 instanceof Pl) == 0) {
                                // goto LABEL_382;
                            }
                            // label LABEL_365:
                            // goto LABEL_366;
                            // label LABEL_273:
                            NativeSupport.raw(a1);
                            // goto LABEL_274;
                        }
                        NativeSupport.raw(a1, "a");
                        v473 = v94.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_222;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_222;
                        }
                        v58 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_288;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v43 = env;
                        // label LABEL_256:
                        v235 = NativeSupport.raw(a1);
                        // goto LABEL_257;
                        NativeSupport.raw(a1, v110, 0, v111);
                        if (Long.class == 0) {
                            // goto LABEL_222;
                        }
                        v58 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_288;
                        }
                        v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v110[1] = v116;
                        v110[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_222;
                        }
                        v119 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_222;
                        }
                        v43 = env;
                        if (Object.class == 0) {
                            // goto LABEL_256;
                        }
                        v121 = NativeSupport.raw(a1, 3, Object.class, 0, v110, v103);
                        v121[0] = v94;
                        v121[1] = "\u00f6";
                        v121[2] = v119;
                        // label LABEL_222:
                        v235 = NativeSupport.exceptionOccurred();
                        // goto LABEL_257;
                        v127 = NewGlobalRef(v466);
                        v466 = sub_46EF4360ED20(a1, 55179, v127);
                    }
                    v79 = env;
                    if (Object.class == 0) {
                        // label LABEL_286:
                        v236 = NativeSupport.raw(a1);
                        // label LABEL_224:
                        v239 = env;
                        if ((NativeSupport.raw(a1, v236, Pl.class)) != 0) {
                            // goto LABEL_259;
                        }
                        v241 = v236 instanceof Pl;
                        // label LABEL_364:
                        if (v241 == 0) {
                            // goto LABEL_382;
                        }
                        // goto LABEL_365;
                        // goto LABEL_273;
                    }
                    v129 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v129[0] = 0x7773FFCD197FB7FC;
                    if (Long.class == 0) {
                        // goto LABEL_223;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_223;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_223;
                    }
                    v135 = Long.valueOf();
                    v129[1] = v135;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_223;
                    }
                    v136 = Long.valueOf();
                    v129[2] = v136;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_223;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_223;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_223;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_223;
                    }
                    v140 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_223;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_223;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_223;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_223;
                    }
                    if (((int)v237) >= ((int)(v140.intValue()))) {
                        // label LABEL_139:
                    }
                }
                if (0 >= 0xFF) {
                    // label LABEL_189:
                    // goto LABEL_190;
                }
                v142 = 0 + 1;
                // goto LABEL_142;
            }
            if (0 >= 0xFF) {
                // goto LABEL_189;
            }
            v142 = 0 + 1;
            // label LABEL_142:
            // label LABEL_190:
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_221;
        }
        if (lookup == 0) {
            // goto LABEL_221;
        }
        v145 = Object.lookup();
        // goto LABEL_221;
        v147 = env;
        if (Class.class == 0) {
            // goto LABEL_233;
        }
        v148 = NativeSupport.raw(a1, 3, Class.class, 0);
        v147 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_233;
        }
        NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
        v147 = env;
        if (String.class == 0) {
            // goto LABEL_233;
        }
        NativeSupport.raw(a1, v148, 1, String.class);
        v147 = env;
        if (MethodType.class == 0) {
            // goto LABEL_233;
        }
        NativeSupport.raw(a1, v148, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_221;
        }
        v155 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        // goto LABEL_221;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_221;
        }
        v157 = env;
        NativeSupport.raw(a1, "a");
        v473 = v145.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        if (Boolean.class == 0) {
            // goto LABEL_221;
        }
        v163 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v147 = env;
        // label LABEL_233:
        v234 = NativeSupport.raw(a1);
        // goto LABEL_234;
        NativeSupport.raw(a1, v165, 0, v166);
        if (Long.class == 0) {
            // goto LABEL_221;
        }
        v163 = env;
        if (Long.TYPE == 0) {
            // label LABEL_287:
            v234 = NativeSupport.raw(a1);
            // goto LABEL_234;
        }
        v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v165[1] = v171;
        v165[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_221;
        }
        v174 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        v147 = env;
        if (Object.class == 0) {
            // goto LABEL_233;
        }
        v176 = NativeSupport.raw(a1, 3, Object.class, 0, v165, v155);
        v176[0] = v145;
        v176[1] = "\u00f6";
        v176[2] = v174;
        // label LABEL_221:
        v234 = NativeSupport.exceptionOccurred();
        // goto LABEL_234;
        v182 = NewGlobalRef(v466);
        v466 = sub_46EF4360ED20(a1, 55163, v182);
        // goto LABEL_173;
        v234 = NativeSupport.raw(a1);
        // label LABEL_234:
        v239 = env;
        if (Pl.class == 0) {
            // goto LABEL_273;
        }
        if ((NativeSupport.raw(a1, v234, Pl.class)) == 0) {
            if ((v234 instanceof Pl) == 0) {
                // goto LABEL_382;
            }
            // label LABEL_312:
            // goto LABEL_313;
        }
        // label LABEL_236:
        if (((int)(NativeSupport.raw(55164, v466))) != 0) {
            // goto LABEL_237;
        }
        // label LABEL_253:
        v268 = NativeSupport.exceptionOccurred();
        // label LABEL_309:
        v318 = env;
        if (Pl.class == 0) {
            // goto LABEL_381;
        }
        v245 = NativeSupport.raw(a1, v268, Pl.class);
        // label LABEL_311:
        if (v245 == 0) {
            // goto LABEL_382;
        }
        // goto LABEL_312;
        v253 = env;
        if (Class.class == 0) {
            // goto LABEL_308;
        }
        v289 = NativeSupport.raw(a1, 3, Class.class, 0);
        v253 = env;
        // label LABEL_308:
        v268 = NativeSupport.raw(a1);
        // goto LABEL_309;
        NativeSupport.raw(a1, v289, 2, v292);
        if (methodType == 0) {
            // goto LABEL_253;
        }
        v296 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        // goto LABEL_253;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_253;
        }
        v298 = env;
        if (self.findStatic == 0) {
            v268 = NativeSupport.raw(a1);
            // goto LABEL_309;
        }
        v454 = NativeSupport.raw(a1, "a");
        v267.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (Pl.class == 0) {
            // goto LABEL_420;
        }
        v304 = env;
        // label LABEL_432:
        v316 = NativeSupport.raw(a1);
        // goto LABEL_433;
        NativeSupport.raw(a1, v305, 0, v306);
        if (Long.class == 0) {
            // goto LABEL_307;
        }
        v310 = env;
        if (Long.TYPE == 0) {
            v316 = NativeSupport.raw(a1);
            // goto LABEL_433;
        }
        v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v305[1] = v312;
        v305[2] = Long.TYPE;
        v315 = Object.methodType();
        v304 = env;
        v434 = NativeSupport.raw(a1, 3, Object.class, 0, v305);
        v434[0] = v267;
        v434[1] = "\u00c7";
        v434[2] = v315;
        if (InternalUtil.class == 0) {
            // goto LABEL_307;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_307;
        }
        v466 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_307;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_307;
        }
        v466 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_307;
        }
        v440 = NewGlobalRef(v466);
        v466 = sub_46EF4360ED20(a1, 55164, v440);
        // label LABEL_237:
        v253 = env;
        v254 = NativeSupport.raw(a1, 3, Object.class, 0);
        v254[0] = v234;
        v260 = Long.valueOf();
        v254[1] = v260;
        v261 = Long.valueOf();
        v254[2] = v261;
        v265 = InternalUtil.invokeSpread();
        if (v265 != 0) {
            Throw();
        } else {
            v430 = env;
            if (NullPointerException.class == 0) {
                v268 = NativeSupport.raw(a1);
                // goto LABEL_309;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_253;
        // goto LABEL_308;
        // goto LABEL_432;
        // label LABEL_307:
        v316 = NativeSupport.exceptionOccurred();
        // label LABEL_433:
        if ((v316 instanceof Pl) == 0) {
            // goto LABEL_445;
        }
        // label LABEL_313:
        if (((int)(NativeSupport.raw(55165, v466))) != 0) {
            // goto LABEL_367;
        }
        v320 = Object.lookup();
        v322 = new Class[3];
        v322[0] = MethodHandles.Lookup.class;
        v322[1] = String.class;
        v322[2] = MethodType.class;
        v329 = MethodType.methodType();
        v320.findStatic();
        v334 = new Class[3];
        v334[0] = Object.class;
        v334[1] = Long.TYPE;
        v334[2] = Long.TYPE;
        v343 = MethodType.methodType();
        v345 = new Object[3];
        v345[0] = v320;
        v345[1] = "\u00c7";
        v345[2] = v343;
        v466 = InternalUtil.invokeMethodHandle();
        v466 = InternalUtil.spreadOf();
        v351 = NewGlobalRef(v466);
        // goto LABEL_411;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3803ae70  (([Ljava/lang/Object;)V)
    // lift confidence: high
    private void c(Object[] arg0) {
        G1.a();
        if (self.f != 0) {
            self.f.clear();
        }
    }

    private void w(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3803b100  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private List W(Object[] arg0) {
            byte v8;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v33;
            long v35;
            long v42;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v68;
            long v69;
            long v72;
            long v75;
            long v76;
            long v82;
            long v83;
            long v87;
            byte v88;
            long v90;
            long v91;
            long v93;
            long v98;
            long v99;
            long v103;
            long v106;
            long v110;
            long v112;
            long v117;
            long v118;
            long v122;
            long v128;
            long v130;
            int v141;
            long v143;
            long v145;
            long v148;
            long v156;
            long v161;
            long v163;
            long v167;
            long v172;
            long v187;
            long v190;
            long v194;
            long v196;
            long v201;
            long v202;
            long v203;
            long v208;
            long v210;
            long v213;
            long v214;
            long v217;
            long v221;
            long v223;
            long v228;
            long v229;
            long v233;
            long v234;
            long v238;
            long v240;
            long v247;
            long v252;
            long v255;
            long v263;
            long v265;
            long v271;
            long v273;
            long v275;
            long v282;
            long v287;
            long v293;
            long v296;
            long v298;
            long v304;
            long v306;
            long v307;
            long v312;
            long v315;
            long v320;
            long v321;
            long v325;
            long v327;
            long v329;
            long v331;
            long v338;
            long v343;
            long v346;
            long v354;
            long v356;
            long v362;
            long v367;
            long v369;
            long v380;
            long v383;
            long v385;
            long v386;
            long v388;
            long v391;
            long v399;
            long v404;
            long v406;
            long v412;
            long v414;
            long v415;
            long v421;
            long v423;
            long v425;
            long v431;
            long v436;
            long v446;
            long v448;
            long v452;
            long v460;
            long v462;
            long v463;
            long v467;
            long v469;
            Object[] v473 = new Object[4];
            long v474;
            long v475;
            long v477;
            long v478;
            long v479;
            long v480;
            long v483;
            long v484;

        if (arg0 == 0) {
            // goto LABEL_241;
        }
        if (arg0.length <= 0) {
            // goto LABEL_242;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_242;
        }
        if (arg0[0] == 0) {
            // goto LABEL_241;
        }
        v480 = arg0[0].longValue();
        v14 = dh.a ^ v480;
        if (((int)(NativeSupport.raw(55166, v484))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v483 = v33.findStatic();
            return null;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v58[1] = "\u00c7";
            v58[2] = v56;
            v484 = InternalUtil.invokeMethodHandle();
            v484 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v484);
            v484 = sub_46EF4360ED20(a1, 55166, v64);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if (v26 != 0) {
            // goto LABEL_24;
            // goto LABEL_61;
        }
        if (self == 0) {
            v68 = env;
            if (NullPointerException.class == 0) {
                v69 = NativeSupport.raw(a1);
                // label LABEL_67:
                v72 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
                        v88 = v69 instanceof Pl;
                        // label LABEL_227:
                        if (v88 == 0) {
                            // goto LABEL_329;
                        }
                        // goto LABEL_229;
                    }
                    if (((int)(NativeSupport.raw(55167, v484))) != 0) {
                        // label LABEL_70:
                        v75 = env;
                        v76 = NativeSupport.raw(a1, 3, Object.class, 0, v16);
                        v76[0] = v69;
                        v82 = Long.valueOf();
                        v76[1] = v82;
                        v83 = Long.valueOf();
                        v76[2] = v83;
                        v87 = InternalUtil.invokeSpread();
                        if (v87 != 0) {
                            Throw();
                        } else {
                            v306 = env;
                            if (NullPointerException.class == 0) {
                                v91 = NativeSupport.raw(a1);
                                // goto LABEL_225;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_89;
                        // goto LABEL_224;
                    }
                    // label LABEL_89:
                    v91 = NativeSupport.exceptionOccurred();
                    // label LABEL_225:
                    v221 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_328;
                    }
                    v88 = NativeSupport.raw(a1, v91, Pl.class);
                    // goto LABEL_227;
                    v75 = env;
                    if (Class.class == 0) {
                        // goto LABEL_224;
                    }
                    v187 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v75 = env;
                    // label LABEL_224:
                    v91 = NativeSupport.raw(a1);
                    // goto LABEL_225;
                    NativeSupport.raw(a1, v187, 2, v190);
                    if (methodType == 0) {
                        // goto LABEL_89;
                    }
                    v194 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_89;
                    }
                    // goto LABEL_89;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_89;
                    }
                    v196 = env;
                    if (self.findStatic == 0) {
                        v91 = NativeSupport.raw(a1);
                        // goto LABEL_225;
                    }
                    v463 = NativeSupport.raw(a1, "a");
                    v90.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_89;
                    }
                    v201 = env;
                    NativeSupport.raw(a1, v202, 0, v203);
                    if (Long.class != 0) {
                        v208 = env;
                        v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v202[1] = v210;
                        v202[2] = Long.TYPE;
                        v213 = Object.methodType();
                        v414 = env;
                        if (Object.class == 0) {
                            v214 = NativeSupport.raw(a1);
                            // goto LABEL_223;
                        }
                        v415 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
                        v415[0] = v90;
                        v415[1] = "\u00c7";
                        v415[2] = v213;
                        v484 = InternalUtil.invokeMethodHandle();
                        v484 = InternalUtil.spreadOf();
                        v421 = NewGlobalRef(v484);
                        v484 = sub_46EF4360ED20(a1, 55167, v421);
                        // goto LABEL_70;
                        v214 = NativeSupport.exceptionOccurred();
                        // label LABEL_223:
                        v217 = env;
                        // label LABEL_305:
                        if ((NativeSupport.raw(a1, v214, Pl.class)) == 0) {
                            v234 = env;
                            // goto LABEL_330;
                        }
                        // label LABEL_229:
                        if (((int)(NativeSupport.raw(55168, v484))) == 0) {
                            v238 = Object.lookup();
                            return null;
                            v240 = new Class[3];
                            v240[0] = MethodHandles.Lookup.class;
                            v240[1] = String.class;
                            v240[2] = MethodType.class;
                            v247 = MethodType.methodType();
                            return null;
                            v238.findStatic();
                            return null;
                            v252 = new Class[3];
                            v255 = env;
                            NativeSupport.raw(a1, v252, 0, Object.class);
                            v252[1] = Long.TYPE;
                            v252[2] = Long.TYPE;
                            v263 = MethodType.methodType();
                            v265 = new Object[3];
                            v265[0] = v238;
                            v265[1] = "\u00c7";
                            v265[2] = v263;
                            v484 = InternalUtil.invokeMethodHandle();
                            v484 = InternalUtil.spreadOf();
                            v271 = NewGlobalRef(v484);
                            v484 = sub_46EF4360ED20(a1, 55168, v271);
                        }
                        v223 = new Object[3];
                        v223[0] = v214;
                        v228 = Long.valueOf();
                        v223[1] = v228;
                        v229 = Long.valueOf();
                        v223[2] = v229;
                        v233 = InternalUtil.invokeSpread();
                        if (v233 != 0) {
                            // label LABEL_240:
                            v234 = env;
                            // label LABEL_330:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_241:
                        // label LABEL_242:
                        // goto LABEL_243;
                        v307 = NativeSupport.raw(a1);
                    } else {
                        v307 = NativeSupport.exceptionOccurred();
                    }
                    v217 = env;
                    // goto LABEL_305;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
        }
        // label LABEL_66:
        v69 = NativeSupport.exceptionOccurred();
        // goto LABEL_67;
        if (v233 != 0) {
            // goto LABEL_60;
        }
        if (((int)(NativeSupport.raw(55169, v484))) == 0) {
            v273 = Object.lookup();
            return null;
            v275 = new Class[3];
            v275[0] = MethodHandles.Lookup.class;
            v275[1] = String.class;
            v275[2] = MethodType.class;
            v282 = MethodType.methodType();
            return null;
            v483 = v273.findStatic();
            return null;
            v287 = new Class[2];
            v293 = GetStaticObjectField(Long.class);
            v287[0] = v293;
            v287[1] = Long.TYPE;
            v296 = MethodType.methodType();
            v298 = new Object[3];
            v298[0] = v273;
            v298[1] = "\u00c7";
            v298[2] = v296;
            v484 = InternalUtil.invokeMethodHandle();
            v484 = InternalUtil.spreadOf();
            v304 = NewGlobalRef(v484);
            v484 = sub_46EF4360ED20(a1, 55169, v304);
        }
        v93 = new Object[2];
        v98 = Long.valueOf();
        v93[0] = v98;
        v99 = Long.valueOf();
        v93[1] = v99;
        v103 = InternalUtil.invokeSpread();
        if (v103 == 0) {
            v479 = List.of();
            return null;
            v312 = NativeSupport.exceptionOccurred();
            v221 = env;
            if ((NativeSupport.raw(a1, v312, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(55173, v484))) == 0) {
                    v329 = Object.lookup();
                    return null;
                    v331 = new Class[3];
                    v331[0] = MethodHandles.Lookup.class;
                    v331[1] = String.class;
                    v331[2] = MethodType.class;
                    v338 = MethodType.methodType();
                    return null;
                    v329.findStatic();
                    return null;
                    v343 = new Class[3];
                    v346 = env;
                    NativeSupport.raw(a1, v343, 0, Object.class);
                    v343[1] = Long.TYPE;
                    v343[2] = Long.TYPE;
                    v354 = MethodType.methodType();
                    v356 = new Object[3];
                    v356[0] = v329;
                    v356[1] = "\u00c7";
                    v356[2] = v354;
                    v484 = InternalUtil.invokeMethodHandle();
                    v484 = InternalUtil.spreadOf();
                    v362 = NewGlobalRef(v484);
                    v484 = sub_46EF4360ED20(a1, 55173, v362);
                }
                v315 = new Object[3];
                v315[0] = v312;
                v320 = Long.valueOf();
                v315[1] = v320;
                v321 = Long.valueOf();
                v315[2] = v321;
                v325 = InternalUtil.invokeSpread();
                if (v325 == 0) {
                    // goto LABEL_326;
                }
                // goto LABEL_240;
            }
            // label LABEL_329:
            v234 = env;
            // goto LABEL_330;
            // label LABEL_328:
            NativeSupport.raw(a1);
            // goto LABEL_329;
        }
        if (((int)(NativeSupport.raw(55175, v484))) == 0) {
            v327 = Object.lookup();
            v367 = env;
            NativeSupport.raw(a1, Boolean.class);
            v369 = new Class[1];
            v369[0] = Object.class;
            v474 = MethodType.methodType();
            v380 = new Class[1];
            v383 = env;
            NativeSupport.raw(a1, v380, 0);
            v467 = (int)(((int)(v380 >>> 32)) >>> 32);
            v385 = MethodType.methodType();
            v467 = 6;
            v386 = MethodHandleNatives.linkMethodHandleConstant();
            v388 = new Class[1];
            v388[0] = xC.class;
            v483 = MethodType.methodType();
            return null;
            v391 = new Class[6];
            v391[0] = MethodHandles.Lookup.class;
            v391[1] = String.class;
            v391[2] = MethodType.class;
            v391[3] = MethodType.class;
            v391[4] = MethodHandle.class;
            v391[5] = MethodType.class;
            v399 = MethodType.methodType();
            return null;
            v475 = v327.findStatic();
            return null;
            v469 = new Class[0];
            v404 = MethodType.methodType();
            v406 = new Object[6];
            v406[0] = v327;
            v406[1] = "test";
            v406[2] = v404;
            v406[3] = v474;
            v406[4] = v386;
            v406[5] = v483;
            v484 = InternalUtil.invokeMethodHandle();
            v484 = InternalUtil.spreadOf();
            v412 = NewGlobalRef(v484);
            v484 = sub_46EF4360ED20(a1, 55175, v412);
        }
        v106 = new Object[0];
        v110 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(55176, v484))) == 0) {
            v423 = Object.lookup();
            return null;
            v425 = new Class[3];
            v425[0] = MethodHandles.Lookup.class;
            v425[1] = String.class;
            v425[2] = MethodType.class;
            v431 = MethodType.methodType();
            return null;
            v483 = v423.findStatic();
            return null;
            v436 = new Class[4];
            v436[0] = Object.class;
            v436[1] = Object.class;
            v436[2] = Long.TYPE;
            v436[3] = Long.TYPE;
            v446 = MethodType.methodType();
            v448 = new Object[3];
            v448[0] = v423;
            v448[1] = "\u00f6";
            v448[2] = v446;
            v484 = InternalUtil.invokeMethodHandle();
            v484 = InternalUtil.spreadOf();
            v452 = NewGlobalRef(v484);
            v484 = sub_46EF4360ED20(a1, 55176, v452);
        }
        v112 = new Object[4];
        v112[0] = v103;
        v112[1] = v110;
        v117 = Long.valueOf();
        v112[2] = v117;
        v118 = Long.valueOf();
        v112[3] = v118;
        v122 = InternalUtil.invokeSpread();
        if (v122 == 0) {
            // goto LABEL_326;
        }
        v480 = v122.stream();
        if (((int)(NativeSupport.raw(55178, v484))) == 0) {
            v474 = Object.lookup();
            v128 = env;
            NativeSupport.raw(a1, Integer.class);
            v130 = new Class[1];
            v130[0] = Object.class;
            v475 = MethodType.methodType();
            v141 = ((long)(new Class[0])) >> 32;
            v460 = (int)(v141 >>> 32);
            v143 = MethodType.methodType();
            return null;
            v460 = 5;
            v477 = MethodHandleNatives.linkMethodHandleConstant();
            v145 = new Class[1];
            v145[0] = xC.class;
            v483 = MethodType.methodType();
            return null;
            v148 = new Class[6];
            v148[0] = MethodHandles.Lookup.class;
            v148[1] = String.class;
            v148[2] = MethodType.class;
            v148[3] = MethodType.class;
            v148[4] = MethodHandle.class;
            v148[5] = MethodType.class;
            v156 = MethodType.methodType();
            return null;
            v478 = v474.findStatic();
            return null;
            v462 = new Class[0];
            v161 = MethodType.methodType();
            v163 = new Object[6];
            v163[0] = v474;
            v163[1] = "applyAsInt";
            v163[2] = v161;
            v163[3] = v475;
            v163[4] = v477;
            v163[5] = v483;
            v484 = InternalUtil.invokeMethodHandle();
            v484 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v484);
            v484 = sub_46EF4360ED20(a1, 55178, v167);
        }
        new Object[0];
        v172 = InternalUtil.invokeSpread();
        if (v480 == 0) {
            // label LABEL_326:
            // label LABEL_243:
            return null;
        }
        v480 = v480.sorted(Comparator.comparingInt(v172));
        if (v480 == 0) {
            // goto LABEL_241;
        }
        v480 = v480.toList();
        if (self == 0) {
        }
        self.L = v480;
        if (self == 0) {
        }
        if (self.L == 0) {
            // goto LABEL_241;
        }
        v480 = self.L.size();
        v480 = 3 * v480;
        if (((int)v480) < 0) {
            sub_46EF43746ED0(stack, (int)v480);
            if (v473[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            v480 = new int[0];
            if (v480 != 0) {
                self.v = v480;
                // label LABEL_60:
                // label LABEL_24:
                return null;
                // label LABEL_61:
                // goto LABEL_24;
            }
        }
    }

    // native EA: 0x46ef380406c0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int m(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            int v37;
            int v38;
            long v52;
            long v54;
            long v61;
            long v65;
            long v74;
            long v76;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            int v96;
            long v102;
            long v104;
            long v105;
            long v112;
            long v114;
            long v119;
            long v121;
            long v122;
            long v127;
            long v130;
            long v132;
            long v138;
            long v140;
            long v146;
            long v147;
            long v151;
            int v159;
            int v160;
            long v171;
            int v172;
            long v181;
            long v183;
            long v189;
            long v196;
            long v205;
            long v207;
            long v213;
            long v215;
            long v220;
            long v221;
            long v225;
            long v232;
            long v234;
            long v240;
            long v247;
            long v256;
            long v258;
            long v264;
            long v266;
            long v271;
            long v272;
            long v276;
            long v284;
            long v286;
            long v289;
            long v295;
            long v298;
            long v304;
            long v307;
            long v309;
            long v315;
            long v316;
            long v317;
            long v319;
            byte v321;
            long v325;
            long v326;
            long v332;
            long v333;
            long v337;
            long v339;
            long v340;
            long v342;
            long v345;
            long v349;
            long v351;
            long v357;
            long v358;
            long v363;
            long v365;
            long v368;
            long v370;
            long v376;
            long v378;
            long v380;
            long v381;
            long v387;
            long v388;
            long v392;
            long v394;
            long v395;
            long v397;
            long v404;
            long v406;
            long v412;
            long v413;
            long v418;
            long v421;
            long v424;
            long v426;
            long v432;
            long v435;
            long v440;
            long v441;
            long v445;
            long v448;
            long v450;
            long v457;
            long v462;
            long v471;
            long v473;
            long v479;
            long v481;
            long v483;
            long v487;
            long v488;
            long v496;
            long v498;
            long v505;
            long v506;
            long v508;
            long v515;
            long v518;
            int v521;
            int v522;
            int v523;
            long v528;

        if (arg0 == 0) {
            // goto LABEL_425;
        }
        if (arg0.length <= 0) {
            // goto LABEL_276;
        }
        if (Long.class == 0) {
            // goto LABEL_428;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_278:
            // goto LABEL_426;
        }
        if (Long.class == 0) {
            // goto LABEL_428;
        }
        if (self.longValue == 0) {
            // goto LABEL_428;
        }
        if (arg0[0] == 0) {
            // goto LABEL_425;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        v11 = arg0[0].longValue();
        if (dh.class == 0) {
            // goto LABEL_428;
        }
        if (dh.a == 0) {
            // goto LABEL_428;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        v15 = dh.a ^ v11;
        if (((int)(NativeSupport.raw(55181, v505))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_428;
            }
            if (lookup == 0) {
                // goto LABEL_428;
            }
            v284 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_428;
            }
            // goto LABEL_428;
            if (Class.class == 0) {
                // goto LABEL_428;
            }
            v286 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_428;
            }
            v289 = env;
            NativeSupport.raw(a1, v286, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_428;
            }
            v286[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_428;
            }
            v286[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_428;
            }
            v295 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_428;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_428;
            }
            if (self.findStatic == 0) {
                // goto LABEL_428;
            }
            v508 = v284.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_428;
            }
            // goto LABEL_428;
            if (Class.class == 0) {
                // goto LABEL_428;
            }
            v298 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_428;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_428;
            }
            v304 = GetStaticObjectField(Long.class);
            v298[0] = v304;
            v298[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_428;
            }
            v307 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_428;
            }
            if (Object.class == 0) {
                // goto LABEL_428;
            }
            v309 = new Object[3];
            v309[0] = v284;
            v309[1] = "\u00c7";
            v309[2] = v307;
            if (InternalUtil.class == 0) {
                // goto LABEL_428;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_428;
            }
            v505 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_428;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_428;
            }
            v505 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_428;
            }
            v315 = NewGlobalRef(v505);
            v505 = sub_46EF4360ED20(a1, 55181, v315);
        }
        if (Object.class == 0) {
            // goto LABEL_428;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_428;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_428;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_428;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_428;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        if (Object.class == 0) {
            // goto LABEL_428;
        }
        // goto LABEL_428;
        if (Long.class == 0) {
            // goto LABEL_428;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_428;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        v33 = Long.valueOf(v15 ^ 0x5B79D51CCB92);
        // [invalid target] v15 ^ 0x5B79D51CCB92[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        if (dh.class == 0) {
            // goto LABEL_428;
        }
        if (self.W == 0) {
            // goto LABEL_428;
        }
        if (self == 0) {
            // goto LABEL_425;
        }
        v506 = self.W(v15 ^ 0x5B79D51CCB92);
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        if (List.class == 0) {
            // goto LABEL_428;
        }
        if (self.iterator == 0) {
            // goto LABEL_428;
        }
        if (v506 == 0) {
            // label LABEL_425:
            // label LABEL_426:
            // goto LABEL_428;
        }
        v506 = v506.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_428;
        }
        if (Iterator.class == 0) {
            // goto LABEL_428;
        }
        v37 = -(v15 != 0);
        if (v15 > 0) {
        }
        v38 = -(v15 != 1);
        if (v15 >= 2) {
        }
        while (2) {
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_428;
                }
                if (v506 == 0) {
                    // goto LABEL_425;
                }
                v506 = (int)(v506.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                if (((int)v506) == 0) {
                    // goto LABEL_154;
                }
                if (self.next == 0) {
                    // goto LABEL_428;
                }
                if (v506 == 0) {
                    // goto LABEL_425;
                }
                v506 = v506.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                if (xC.class == 0) {
                    // goto LABEL_428;
                }
                if ((v506 instanceof xC) == 0) {
                    // label LABEL_309:
                    // goto LABEL_278;
                }
                if (v27 != 0) {
                    // goto LABEL_53;
                }
                if (((int)(NativeSupport.raw(55182, v505))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_305;
                    }
                    if (lookup == 0) {
                        // goto LABEL_305;
                    }
                    v102 = Object.lookup();
                    // goto LABEL_305;
                    v104 = env;
                    if (Class.class == 0) {
                        // goto LABEL_310;
                    }
                    v105 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v104 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_310;
                    }
                    NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
                    v104 = env;
                    if (String.class == 0) {
                        // goto LABEL_310;
                    }
                    NativeSupport.raw(a1, v105, 1, String.class);
                    v104 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_310;
                    }
                    NativeSupport.raw(a1, v105, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_305;
                    }
                    v112 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_305;
                    }
                    // goto LABEL_305;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_305;
                    }
                    v114 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, "a");
                        v515 = v102.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_305;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_305;
                        }
                        v119 = env;
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_335;
                        }
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v104 = env;
                        NativeSupport.raw(a1, v121, 0, v122);
                        if (Long.class == 0) {
                            // goto LABEL_305;
                        }
                        v119 = env;
                        if (Long.TYPE != 0) {
                            v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v121[1] = v127;
                            v121[2] = Long.TYPE;
                            v130 = MethodType.methodType();
                            v104 = env;
                            if (Object.class == 0) {
                                // goto LABEL_310;
                            }
                            v132 = NativeSupport.raw(a1, 3, Object.class, 0, v121, v112);
                            v132[0] = v102;
                            v132[1] = "\u00f6";
                            v132[2] = v130;
                            v505 = InternalUtil.invokeMethodHandle();
                            v505 = InternalUtil.spreadOf();
                            v138 = NewGlobalRef(v505);
                            v505 = sub_46EF4360ED20(a1, 55182, v138);
                            // goto LABEL_128;
                            // label LABEL_305:
                            v316 = NativeSupport.exceptionOccurred();
                        } else {
                            // label LABEL_335:
                            v316 = NativeSupport.raw(a1);
                        }
                    } else {
                        v316 = NativeSupport.raw(a1);
                    }
                    v319 = env;
                    if ((NativeSupport.raw(a1, v316, Pl.class)) == 0) {
                        if ((v316 instanceof Pl) == 0) {
                            // goto LABEL_432;
                        }
                        // label LABEL_365:
                        // goto LABEL_366;
                    }
                    // goto LABEL_313;
                    // label LABEL_327:
                    NativeSupport.raw(a1);
                    // label LABEL_328:
                    // goto LABEL_432;
                }
                // label LABEL_128:
                v104 = env;
                if (Object.class == 0) {
                    // goto LABEL_310;
                }
                v140 = NativeSupport.raw(a1, 3, Object.class, 0);
                v140[0] = v316;
                if (Long.class == 0) {
                    // goto LABEL_306;
                }
                if (Long.class == 0) {
                    // goto LABEL_306;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_306;
                }
                v146 = Long.valueOf();
                v140[1] = v146;
                if (NativeSupport.hasException()) {
                    // goto LABEL_305;
                }
                v147 = Long.valueOf();
                v140[2] = v147;
                if (NativeSupport.hasException()) {
                    // goto LABEL_305;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_306;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_306;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_306;
                }
                v151 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_305;
                }
                // label LABEL_306:
                v317 = NativeSupport.exceptionOccurred();
                v319 = env;
                if ((NativeSupport.raw(a1, v317, Pl.class)) == 0) {
                    v321 = v317 instanceof Pl;
                    // label LABEL_364:
                    if (v321 == 0) {
                        // goto LABEL_432;
                    }
                    // goto LABEL_365;
                }
                // label LABEL_313:
                if (((int)(NativeSupport.raw(55184, v505))) != 0) {
                    // goto LABEL_314;
                }
                // label LABEL_332:
                v340 = NativeSupport.exceptionOccurred();
                // label LABEL_362:
                v378 = env;
                if (Pl.class == 0) {
                    // goto LABEL_431;
                }
                v321 = NativeSupport.raw(a1, v340, Pl.class);
                // goto LABEL_364;
                v325 = env;
                if (Class.class == 0) {
                    // goto LABEL_361;
                }
                v342 = NativeSupport.raw(a1, 3, Class.class, 0);
                v325 = env;
                // label LABEL_361:
                v340 = NativeSupport.raw(a1);
                // goto LABEL_362;
                NativeSupport.raw(a1, v342, 2, v345);
                if (methodType == 0) {
                    // goto LABEL_332;
                }
                v349 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                // goto LABEL_332;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_332;
                }
                v351 = env;
                if (self.findStatic == 0) {
                    v340 = NativeSupport.raw(a1);
                    // goto LABEL_362;
                }
                v496 = NativeSupport.raw(a1, "a");
                v339.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                if (Pl.class == 0) {
                    // label LABEL_470:
                    v317 = NativeSupport.exceptionOccurred();
                    // goto LABEL_328;
                }
                v357 = env;
                v358 = NativeSupport.raw(a1, 3, Class.class, 0, v496, v349, MethodHandles.Lookup.class);
                v357 = env;
                NativeSupport.raw(a1, v358, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_360;
                }
                v363 = env;
                if (Long.TYPE == 0) {
                    v376 = NativeSupport.raw(a1);
                    // goto LABEL_472;
                }
                v365 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v358[1] = v365;
                v358[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_360;
                }
                v368 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_360;
                }
                v357 = env;
                v370 = NativeSupport.raw(a1, 3, Object.class, 0, v358);
                v370[0] = v339;
                v370[1] = "\u00c7";
                v370[2] = v368;
                v505 = InternalUtil.invokeMethodHandle();
                v505 = InternalUtil.spreadOf();
                v487 = NewGlobalRef(v505);
                v505 = sub_46EF4360ED20(a1, 55184, v487);
                // label LABEL_314:
                v325 = env;
                v326 = NativeSupport.raw(a1, 3, Object.class, 0);
                v326[0] = v317;
                v332 = Long.valueOf();
                v326[1] = v332;
                v333 = Long.valueOf();
                v326[2] = v333;
                v337 = InternalUtil.invokeSpread();
                if (v337 != 0) {
                    Throw();
                } else {
                    v481 = env;
                    if (NullPointerException.class == 0) {
                        v340 = NativeSupport.raw(a1);
                        // goto LABEL_362;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_332;
                // goto LABEL_361;
                // label LABEL_360:
                v376 = NativeSupport.exceptionOccurred();
                // label LABEL_472:
                if ((v376 instanceof Pl) == 0) {
                    // goto LABEL_478;
                }
                // label LABEL_366:
                if (((int)(NativeSupport.raw(55185, v505))) != 0) {
                    // goto LABEL_367;
                }
                if (Object.class == 0) {
                    // goto LABEL_383;
                }
                if (lookup == 0) {
                    // goto LABEL_383;
                }
                v394 = Object.lookup();
                // goto LABEL_383;
                v380 = env;
                if (Class.class == 0) {
                    // goto LABEL_409;
                }
                v397 = NativeSupport.raw(a1, 3, Class.class, 0);
                v380 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_409;
                }
                NativeSupport.raw(a1, v397, 0, MethodHandles.Lookup.class);
                v380 = env;
                if (String.class == 0) {
                    // goto LABEL_409;
                }
                NativeSupport.raw(a1, v397, 1, String.class);
                v380 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_409;
                }
                NativeSupport.raw(a1, v397, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_383;
                }
                v404 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                // goto LABEL_383;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_383;
                }
                v406 = env;
                if (self.findStatic == 0) {
                    v395 = NativeSupport.raw(a1);
                    // goto LABEL_410;
                }
                v498 = NativeSupport.raw(a1, "a");
                v394.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                v412 = env;
                v413 = NativeSupport.raw(a1, 3, Class.class, 0, v498, v404, MethodHandles.Lookup.class);
                v412 = env;
                NativeSupport.raw(a1, v413, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_408;
                }
                v418 = env;
                if (Long.TYPE == 0) {
                    v432 = NativeSupport.raw(a1);
                    // label LABEL_476:
                    if ((v432 instanceof Pl) != 0) {
                        // label LABEL_413:
                        if (((int)(NativeSupport.raw(55186, v505))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_428;
                            }
                            if (lookup == 0) {
                                // goto LABEL_428;
                            }
                            v448 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            // goto LABEL_428;
                            if (Class.class == 0) {
                                // goto LABEL_428;
                            }
                            v450 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_428;
                            }
                            v450[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_428;
                            }
                            v450[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_428;
                            }
                            v450[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_428;
                            }
                            v457 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            // goto LABEL_428;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_428;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_428;
                            }
                            v448.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            // goto LABEL_428;
                            if (Class.class == 0) {
                                // goto LABEL_428;
                            }
                            v462 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_428;
                            }
                            v462[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_428;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_428;
                            }
                            v462[1] = Long.TYPE;
                            v462[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_428;
                            }
                            v471 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_428;
                            }
                            v473 = new Object[3];
                            v473[0] = v448;
                            v473[1] = "\u00c7";
                            v473[2] = v471;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_428;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_428;
                            }
                            v505 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_428;
                            }
                            v505 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            v479 = NewGlobalRef(v505);
                            v505 = sub_46EF4360ED20(a1, 55186, v479);
                        }
                        v435 = new Object[3];
                        v435[0] = v432;
                        v440 = Long.valueOf();
                        v435[1] = v440;
                        v441 = Long.valueOf();
                        v435[2] = v441;
                        v445 = InternalUtil.invokeSpread();
                        if (v445 == 0) {
                            // goto LABEL_425;
                        }
                        Throw();
                        // goto LABEL_428;
                    }
                    // label LABEL_478:
                    Throw(v432);
                    // goto LABEL_428;
                }
                v421 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v413[1] = v421;
                v413[2] = Long.TYPE;
                // label LABEL_408:
                // goto LABEL_476;
                v412 = env;
                v426 = NativeSupport.raw(a1, 3, Object.class, 0, v413);
                v426[0] = v394;
                v426[1] = "\u00c7";
                v426[2] = v424;
                v505 = InternalUtil.invokeMethodHandle();
                v505 = InternalUtil.spreadOf();
                v488 = NewGlobalRef(v505);
                v505 = sub_46EF4360ED20(a1, 55185, v488);
                // label LABEL_367:
                v380 = env;
                v381 = NativeSupport.raw(a1, 3, Object.class, 0);
                v381[0] = v445;
                if (Long.class == 0) {
                    // goto LABEL_383;
                }
                if (Long.class == 0) {
                    // goto LABEL_383;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_383;
                }
                v387 = Long.valueOf();
                v381[1] = v387;
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                v388 = Long.valueOf();
                v381[2] = v388;
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_383;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_383;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_383;
                }
                v392 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_383;
                }
                if (v392 != 0) {
                    Throw();
                    // label LABEL_383:
                    v395 = NativeSupport.exceptionOccurred();
                    // goto LABEL_410;
                }
                v483 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_383;
                v395 = NativeSupport.raw(a1);
                // label LABEL_410:
                v378 = env;
                if ((NativeSupport.raw(a1, v395, Pl.class)) != 0) {
                    // goto LABEL_413;
                }
                // label LABEL_432:
                Throw(v395);
                // goto LABEL_428;
                // label LABEL_431:
                NativeSupport.raw(a1);
                // goto LABEL_432;
                // label LABEL_409:
                v395 = NativeSupport.raw(a1);
                // goto LABEL_410;
                // goto LABEL_408;
                v432 = NativeSupport.raw(a1);
                // goto LABEL_476;
                // goto LABEL_470;
                v376 = NativeSupport.raw(a1);
                // goto LABEL_472;
                // goto LABEL_327;
                v506 = (int)(v151.method());
                if (NativeSupport.hasException()) {
                    // goto LABEL_305;
                }
                if (((int)v506) == 0) {
                    if (0 < 0xFF) {
                        // goto LABEL_97;
                    }
                    // label LABEL_144:
                    // goto LABEL_145;
                }
                // label LABEL_53:
                if (zC.class == 0) {
                    // goto LABEL_428;
                }
                if ((v506 instanceof zC) == 0) {
                    // goto LABEL_309;
                }
                if (((int)(NativeSupport.raw(55187, v505))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_428;
                    }
                    if (lookup == 0) {
                        // goto LABEL_428;
                    }
                    v52 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_428;
                    }
                    // goto LABEL_428;
                    if (Class.class == 0) {
                        // goto LABEL_428;
                    }
                    v54 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_428;
                    }
                    v54[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_428;
                    }
                    v54[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_428;
                    }
                    v54[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_428;
                    }
                    v61 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_428;
                    }
                    // goto LABEL_428;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_428;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_428;
                    }
                    v515 = v52.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_428;
                    }
                    // goto LABEL_428;
                    if (Class.class == 0) {
                        // goto LABEL_428;
                    }
                    v65 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_428;
                    }
                    v65[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_428;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_428;
                    }
                    v65[1] = Long.TYPE;
                    v65[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_428;
                    }
                    v74 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_428;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_428;
                    }
                    v76 = new Object[3];
                    v76[0] = v52;
                    v76[1] = "\u00f6";
                    v76[2] = v74;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_428;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_428;
                    }
                    v505 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_428;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_428;
                    }
                    v505 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_428;
                    }
                    v82 = NewGlobalRef(v505);
                    v505 = sub_46EF4360ED20(a1, 55187, v82);
                }
                if (Object.class == 0) {
                    // goto LABEL_428;
                }
                v84 = new Object[3];
                v84[0] = v506;
                if (Long.class == 0) {
                    // goto LABEL_428;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_428;
                }
                v89 = Long.valueOf();
                v84[1] = v89;
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                v90 = Long.valueOf();
                v84[2] = v90;
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_428;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_428;
                }
                v94 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_428;
                }
                if (v15 < 2) {
                    // goto LABEL_153;
                }
                if (v27 != 0) {
                    break;
                }
                if (v94 != 0) {
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_428;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_428;
                        }
                    }
                    if (dh.class == 0) {
                        // goto LABEL_428;
                    }
                    if (self.v == 0) {
                        // goto LABEL_428;
                    }
                    v171 = env;
                    v506 = NativeSupport.raw(a1, self);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_428;
                    }
                    v172 = 3 * 0;
                    if (G1.class == 0) {
                        // goto LABEL_428;
                    }
                    if (G1.J == 0) {
                        // goto LABEL_428;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_428;
                    }
                    if (v506 == 0) {
                        // goto LABEL_425;
                    }
                    if ((((int)(3 * 0)) < v506.length) && (((int)(3 * 0)) >= 0)) {
                        v523 = G1.J(v506);
                        NativeSupport.setIntArrayRegion(v506, (int)(3 * 0), 1, v523);
                        if (self == 0) {
                            if (NullPointerException.class == 0) {
                                // goto LABEL_428;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_428;
                        }
                        if (((int)(NativeSupport.raw(55191, v505))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_428;
                            }
                            if (lookup == 0) {
                                // goto LABEL_428;
                            }
                            v181 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            // goto LABEL_428;
                            if (Class.class == 0) {
                                // goto LABEL_428;
                            }
                            v183 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_428;
                            }
                            v183[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_428;
                            }
                            v183[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_428;
                            }
                            v183[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_428;
                            }
                            v189 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            // goto LABEL_428;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_428;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_428;
                            }
                            v528 = v181.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_428;
                            }
                            if (Integer.TYPE == 0) {
                                // goto LABEL_428;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_428;
                            }
                            v196 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_428;
                            }
                            v196[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_428;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_428;
                            }
                            v196[1] = Long.TYPE;
                            v196[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_428;
                            }
                            v205 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_428;
                            }
                            v207 = new Object[3];
                            v207[0] = v181;
                            v207[1] = "\u00f6";
                            v207[2] = v205;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_428;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_428;
                            }
                            v505 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_428;
                            }
                            v505 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            v213 = NewGlobalRef(v505);
                            v505 = sub_46EF4360ED20(a1, 55191, v213);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_428;
                        }
                        v215 = new Object[3];
                        v215[0] = v94;
                        if (Long.class == 0) {
                            // goto LABEL_428;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_428;
                        }
                        v220 = Long.valueOf();
                        v215[1] = v220;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_428;
                        }
                        v221 = Long.valueOf();
                        v215[2] = v221;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_428;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_428;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_428;
                        }
                        v225 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_428;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_428;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_428;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_428;
                        }
                        if (self.v == 0) {
                            // goto LABEL_425;
                        }
                        if ((((int)(v172 + 1)) < self.v.length) && (((int)(v172 + 1)) >= 0)) {
                            v522 = v225.intValue();
                            NativeSupport.setIntArrayRegion(self.v, (int)(v172 + 1), 1, v522);
                            if (self == 0) {
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_428;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_428;
                                }
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_428;
                            }
                            if (((int)(NativeSupport.raw(55193, v505))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_428;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_428;
                                }
                                v232 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_428;
                                }
                                // goto LABEL_428;
                                if (Class.class == 0) {
                                    // goto LABEL_428;
                                }
                                v234 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_428;
                                }
                                v234[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_428;
                                }
                                v234[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_428;
                                }
                                v234[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_428;
                                }
                                v240 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_428;
                                }
                                // goto LABEL_428;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_428;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_428;
                                }
                                v518 = v232.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_428;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_428;
                                }
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_428;
                                }
                                if (Class.class == 0) {
                                    // goto LABEL_428;
                                }
                                v247 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_428;
                                }
                                v247[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_428;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_428;
                                }
                                v247[1] = Long.TYPE;
                                v247[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_428;
                                }
                                v256 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_428;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_428;
                                }
                                v258 = new Object[3];
                                v258[0] = v232;
                                v258[1] = "\u00f6";
                                v258[2] = v256;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_428;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_428;
                                }
                                v505 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_428;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_428;
                                }
                                v505 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_428;
                                }
                                v264 = NewGlobalRef(v505);
                                v505 = sub_46EF4360ED20(a1, 55193, v264);
                            }
                            v266 = new Object[3];
                            v266[0] = v94;
                            v271 = Long.valueOf();
                            v266[1] = v271;
                            v272 = Long.valueOf();
                            v266[2] = v272;
                            v276 = InternalUtil.invokeSpread();
                            if (self.v == 0) {
                                // goto LABEL_425;
                            }
                            if ((((int)(v172 + 2)) < self.v.length) && (((int)(v172 + 2)) >= 0)) {
                                v521 = v276.intValue();
                                NativeSupport.setIntArrayRegion(self.v, (int)(v172 + 2), 1, v521);
                                v159 = 0 + 1;
                                // goto LABEL_152;
                            }
                            // goto LABEL_276;
                            // label LABEL_428:
                            if (0 != 0) {
                                PopLocalFrame(0);
                            }
                            return 0;
                        }
                    }
                    // label LABEL_276:
                    // goto LABEL_426;
                }
                if (0 >= 0xFF) {
                    // goto LABEL_144;
                }
                // label LABEL_97:
                v96 = 0 + 1;
                // label LABEL_145:
                if (Iterator.class == 0) {
                    // goto LABEL_428;
                }
            }
            // label LABEL_152:
            // label LABEL_153:
            if (v27 == 0) {
                v160 = 0 + 1;
                if ((0 + 1) >= 0x100) {
                    // goto LABEL_159;
                }
                // label LABEL_157:
                // label LABEL_160:
                v508 = 0;
                continue;
                // goto LABEL_428;
            }
            break;
        }
        // label LABEL_154:
        v506 = __PAIR64__((int)(v15 >>> 32), 1);
        if (v15 < 0) {
            v160 = 0 + 1;
            if ((0 + 1) < 0x100) {
                // goto LABEL_157;
            }
            // label LABEL_159:
            // goto LABEL_160;
        }
        v506 = 0;
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef38046230  ((La/xC;)Z)
    // lift confidence: high
    private static boolean lambda$intents$0(xC arg0) {
        if ((arg0 != 0) && (zC.class != 0)) {
            arg0 instanceof zC;
        }
            return arg0 instanceof zC;
    }

    private static boolean lambda$scheduleAims$0(long arg0, short arg1, a arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static void K(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] F() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38046290  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef380462a0  ((JJ)I)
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
        if (dh.class == 0) {
            // goto LABEL_138;
        }
        if (dh.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (dh.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= dh.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (dh.c[0] != 0) {
            // goto LABEL_7;
        }
        if (dh.class == 0) {
            // goto LABEL_138;
        }
        if (dh.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (dh.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= dh.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((dh.b[0] != 0) && ((dh.b[0] instanceof String) != 0)) {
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
                    v62 = ((-48) + ((v5 >> 35) & 0x7F)) + ((((-48) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = dh.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (dh.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = dh.b[0].toCharArray();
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
                        if (dh.class == 0) {
                            break;
                        }
                        if (dh.c == 0) {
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
                        if (dh.c == 0) {
                            // goto LABEL_135;
                        }
                        dh.c[(int)v6] = v50;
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

    // native EA: 0x46ef38047160  (()V)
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
            Object[] v281 = new Object[51];
            Object[] v297 = new Object[2];
            Object[] v299 = new Object[4];
            Object[] v302 = new Object[4];
            Object[] v305 = new Object[3];
            Object[] v307 = new Object[3];
            Object[] v309 = new Object[4];
            Object[] v311 = new Object[4];
            Object[] v313 = new Object[5];
            Object[] v316 = new Object[5];
            Object[] v319 = new Object[6];
            Object[] v321 = new Object[6];
            Object[] v323 = new Object[6];
            Object[] v325 = new Object[6];
            Object[] v327 = new Object[6];
            Object[] v329 = new Object[8];
            Object[] v332 = new Object[8];
            Object[] v335 = new Object[8];
            Object[] v338 = new Object[8];
            Object[] v341 = new Object[8];
            Object[] v344 = new Object[8];
            Object[] v347 = new Object[4];
            Object[] v348 = new Object[8];
            Object[] v350 = new Object[6];
            Object[] v351 = new Object[6];
            Object[] v352 = new Object[6];
            Object[] v353 = new Object[6];
            Object[] v354 = new Object[6];
            Object[] v355 = new Object[6];
            Object[] v356 = new Object[6];
            Object[] v357 = new Object[6];
            Object[] v358 = new Object[6];
            Object[] v359 = new Object[11];

        if (((int)(NativeSupport.raw(55190, v277))) != 0) {
            if (dh.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v46 = NativeSupport.newString(&0x3B00080072007B);
            v277 = v46.intern();
            v48 = NewGlobalRef(v277);
            v277 = sub_46EF4360ED20(env, 55190, v48);
            if (dh.b != 0) {
                // label LABEL_7:
                dh.b[0] = v277;
                dh.b[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(55192, v276))) != 0) {
                    if (dh.c != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v276 = v50.intern();
                    v52 = NewGlobalRef(v276);
                    v276 = sub_46EF4360ED20(env, 55192, v52);
                    if (dh.c != 0) {
                        // label LABEL_17:
                        dh.c[1] = v276;
                        if (((int)(NativeSupport.raw(55194, v275))) != 0) {
                        } else {
                            __rdtsc();
                            v53 = NativeSupport.newString(&0x390076000D0054);
                            v275 = v53.intern();
                            v55 = NewGlobalRef(v275);
                            v275 = sub_46EF4360ED20(env, 55194, v55);
                        }
                        dh.b[2] = v275;
                        if (((int)(NativeSupport.raw(55195, v274))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x47006B00330033);
                            v274 = v56.intern();
                            v58 = NewGlobalRef(v274);
                            v274 = sub_46EF4360ED20(env, 55195, v58);
                        }
                        dh.b[3] = v274;
                        if (((int)(NativeSupport.raw(55196, v273))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(stack);
                            v273 = v59.intern();
                            v61 = NewGlobalRef(v273);
                            v273 = sub_46EF4360ED20(env, 55196, v61);
                        }
                        dh.b[4] = v273;
                        if (((int)(NativeSupport.raw(55197, v272))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x2D000E000E0031);
                            v272 = v62.intern();
                            v64 = NewGlobalRef(v272);
                            v272 = sub_46EF4360ED20(env, 55197, v64);
                        }
                        dh.b[5] = v272;
                        if (((int)(NativeSupport.raw(55198, v271))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x6B0002007F0056);
                            v271 = v65.intern();
                            v67 = NewGlobalRef(v271);
                            v271 = sub_46EF4360ED20(env, 55198, v67);
                        }
                        dh.b[6] = v271;
                        if (((int)(NativeSupport.raw(55199, v270))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(&1703947);
                            v270 = v68.intern();
                            v70 = NewGlobalRef(v270);
                            v270 = sub_46EF4360ED20(env, 55199, v70);
                        }
                        dh.b[7] = v270;
                        if (((int)(NativeSupport.raw(55200, v269))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x58000F00360003);
                            v269 = v71.intern();
                            v73 = NewGlobalRef(v269);
                            v269 = sub_46EF4360ED20(env, 55200, v73);
                        }
                        dh.b[8] = v269;
                        if (((int)(NativeSupport.raw(55201, v268))) != 0) {
                        } else {
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x5F006E0027002C);
                            v268 = v74.intern();
                            v76 = NewGlobalRef(v268);
                            v268 = sub_46EF4360ED20(env, 55201, v76);
                        }
                        dh.b[9] = v268;
                        if (((int)(NativeSupport.raw(55202, v267))) != 0) {
                        } else {
                            __rdtsc();
                            v77 = NativeSupport.newString(&0x13000D00530036);
                            v267 = v77.intern();
                            v79 = NewGlobalRef(v267);
                            v267 = sub_46EF4360ED20(env, 55202, v79);
                        }
                        dh.b[10] = v267;
                        if (((int)(NativeSupport.raw(55203, v266))) != 0) {
                        } else {
                            __rdtsc();
                            v80 = NativeSupport.newString(&0xA0068004E0063);
                            v266 = v80.intern();
                            v82 = NewGlobalRef(v266);
                            v266 = sub_46EF4360ED20(env, 55203, v82);
                        }
                        dh.b[11] = v266;
                        if (((int)(NativeSupport.raw(55204, v265))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v83 = NativeSupport.newString(stack);
                            v265 = v83.intern();
                            v85 = NewGlobalRef(v265);
                            v265 = sub_46EF4360ED20(env, 55204, v85);
                        }
                        dh.b[12] = v265;
                        dh.b[13] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(55205, v264))) != 0) {
                            if (dh.c != 0) {
                                // label LABEL_60:
                                dh.c[13] = v264;
                                if (((int)(NativeSupport.raw(55206, v263))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(stack);
                                    v263 = v89.intern();
                                    v91 = NewGlobalRef(v263);
                                    v263 = sub_46EF4360ED20(env, 55206, v91);
                                }
                                dh.b[14] = v263;
                                dh.b[15] = Void.TYPE;
                                if (((int)(NativeSupport.raw(55207, v262))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v42 = NativeSupport.newString(stack);
                                    v262 = v42.intern();
                                    v44 = NewGlobalRef(v262);
                                    v262 = sub_46EF4360ED20(env, 55207, v44);
                                }
                                if (dh.c != 0) {
                                    dh.c[15] = v262;
                                    if (((int)(NativeSupport.raw(55208, v261))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x13006800740074);
                                        v261 = v92.intern();
                                        v94 = NewGlobalRef(v261);
                                        v261 = sub_46EF4360ED20(env, 55208, v94);
                                    }
                                    dh.b[16] = v261;
                                    if (((int)(NativeSupport.raw(55209, v260))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v96 = NativeSupport.newString(stack);
                                        v260 = v96.intern();
                                        v98 = NewGlobalRef(v260);
                                        v260 = sub_46EF4360ED20(env, 55209, v98);
                                    }
                                    dh.b[17] = v260;
                                    if (((int)(NativeSupport.raw(55210, v259))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x17002E004F002C);
                                        v259 = v100.intern();
                                        v102 = NewGlobalRef(v259);
                                        v259 = sub_46EF4360ED20(env, 55210, v102);
                                    }
                                    dh.b[18] = v259;
                                    if (((int)(NativeSupport.raw(55211, v258))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x100050003B000E);
                                        v258 = v104.intern();
                                        v106 = NewGlobalRef(v258);
                                        v258 = sub_46EF4360ED20(env, 55211, v106);
                                    }
                                    dh.b[19] = v258;
                                    if (((int)(NativeSupport.raw(55212, v257))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x27000C0072006F);
                                        v257 = v108.intern();
                                        v110 = NewGlobalRef(v257);
                                        v257 = sub_46EF4360ED20(env, 55212, v110);
                                    }
                                    dh.b[20] = v257;
                                    if (((int)(NativeSupport.raw(55213, v256))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v256 = v112.intern();
                                        v114 = NewGlobalRef(v256);
                                        v256 = sub_46EF4360ED20(env, 55213, v114);
                                    }
                                    dh.b[21] = v256;
                                    if (((int)(NativeSupport.raw(55214, v255))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x64002F004D0046);
                                        v255 = v116.intern();
                                        v118 = NewGlobalRef(v255);
                                        v255 = sub_46EF4360ED20(env, 55214, v118);
                                    }
                                    dh.b[22] = v255;
                                    if (((int)(NativeSupport.raw(55215, v254))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v254 = v120.intern();
                                        v122 = NewGlobalRef(v254);
                                        v254 = sub_46EF4360ED20(env, 55215, v122);
                                    }
                                    dh.b[23] = v254;
                                    if (((int)(NativeSupport.raw(55217, v253))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v253 = v124.intern();
                                        v126 = NewGlobalRef(v253);
                                        v253 = sub_46EF4360ED20(env, 55217, v126);
                                    }
                                    dh.b[24] = v253;
                                    if (((int)(NativeSupport.raw(55218, v252))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x62005C00480063);
                                        v252 = v128.intern();
                                        v130 = NewGlobalRef(v252);
                                        v252 = sub_46EF4360ED20(env, 55218, v130);
                                    }
                                    dh.b[25] = v252;
                                    if (((int)(NativeSupport.raw(55219, v251))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&6160384);
                                        v251 = v132.intern();
                                        v134 = NewGlobalRef(v251);
                                        v251 = sub_46EF4360ED20(env, 55219, v134);
                                    }
                                    dh.b[26] = v251;
                                    if (((int)(NativeSupport.raw(55221, v250))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v250 = v136.intern();
                                        v138 = NewGlobalRef(v250);
                                        v250 = sub_46EF4360ED20(env, 55221, v138);
                                    }
                                    dh.b[27] = v250;
                                    if (((int)(NativeSupport.raw(55222, v249))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v249 = v140.intern();
                                        v142 = NewGlobalRef(v249);
                                        v249 = sub_46EF4360ED20(env, 55222, v142);
                                    }
                                    dh.b[28] = v249;
                                    if (((int)(NativeSupport.raw(55223, v248))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(stack);
                                        v248 = v144.intern();
                                        v146 = NewGlobalRef(v248);
                                        v248 = sub_46EF4360ED20(env, 55223, v146);
                                    }
                                    dh.b[29] = v248;
                                    if (((int)(NativeSupport.raw(55224, v247))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v247 = v148.intern();
                                        v150 = NewGlobalRef(v247);
                                        v247 = sub_46EF4360ED20(env, 55224, v150);
                                    }
                                    dh.b[30] = v247;
                                    if (((int)(NativeSupport.raw(55225, v246))) != 0) {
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
                                        v246 = v152.intern();
                                        v154 = NewGlobalRef(v246);
                                        v246 = sub_46EF4360ED20(env, 55225, v154);
                                    }
                                    dh.b[31] = v246;
                                    if (((int)(NativeSupport.raw(55226, v245))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v245 = v156.intern();
                                        v158 = NewGlobalRef(v245);
                                        v245 = sub_46EF4360ED20(env, 55226, v158);
                                    }
                                    dh.b[32] = v245;
                                    if (((int)(NativeSupport.raw(55227, v244))) != 0) {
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
                                        v160 = NativeSupport.newString(stack);
                                        v244 = v160.intern();
                                        v162 = NewGlobalRef(v244);
                                        v244 = sub_46EF4360ED20(env, 55227, v162);
                                    }
                                    dh.b[33] = v244;
                                    if (((int)(NativeSupport.raw(55228, v243))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v243 = v164.intern();
                                        v166 = NewGlobalRef(v243);
                                        v243 = sub_46EF4360ED20(env, 55228, v166);
                                    }
                                    dh.b[34] = v243;
                                    if (((int)(NativeSupport.raw(55229, v242))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v168 = NativeSupport.newString(stack);
                                        v242 = v168.intern();
                                        v170 = NewGlobalRef(v242);
                                        v242 = sub_46EF4360ED20(env, 55229, v170);
                                    }
                                    dh.b[35] = v242;
                                    if (((int)(NativeSupport.raw(55230, v241))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v241 = v172.intern();
                                        v174 = NewGlobalRef(v241);
                                        v241 = sub_46EF4360ED20(env, 55230, v174);
                                    }
                                    dh.b[36] = v241;
                                    if (((int)(NativeSupport.raw(55232, v240))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v240 = v176.intern();
                                        v178 = NewGlobalRef(v240);
                                        v240 = sub_46EF4360ED20(env, 55232, v178);
                                    }
                                    dh.b[37] = v240;
                                    if (((int)(NativeSupport.raw(55233, v239))) != 0) {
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
                                        v180 = NativeSupport.newString(stack);
                                        v239 = v180.intern();
                                        v182 = NewGlobalRef(v239);
                                        v239 = sub_46EF4360ED20(env, 55233, v182);
                                    }
                                    dh.b[38] = v239;
                                    if (((int)(NativeSupport.raw(55235, v238))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v184 = NativeSupport.newString(stack);
                                        v238 = v184.intern();
                                        v186 = NewGlobalRef(v238);
                                        v238 = sub_46EF4360ED20(env, 55235, v186);
                                    }
                                    dh.b[39] = v238;
                                    if (((int)(NativeSupport.raw(55237, v237))) != 0) {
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
                                        v188 = NativeSupport.newString(stack);
                                        v237 = v188.intern();
                                        v190 = NewGlobalRef(v237);
                                        v237 = sub_46EF4360ED20(env, 55237, v190);
                                    }
                                    dh.b[40] = v237;
                                    if (((int)(NativeSupport.raw(55238, v236))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v192 = NativeSupport.newString(stack);
                                        v236 = v192.intern();
                                        v194 = NewGlobalRef(v236);
                                        v236 = sub_46EF4360ED20(env, 55238, v194);
                                    }
                                    dh.b[41] = v236;
                                    if (((int)(NativeSupport.raw(55240, v235))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v196 = NativeSupport.newString(stack);
                                        v235 = v196.intern();
                                        v198 = NewGlobalRef(v235);
                                        v235 = sub_46EF4360ED20(env, 55240, v198);
                                    }
                                    dh.b[42] = v235;
                                    if (((int)(NativeSupport.raw(55241, v234))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v200 = NativeSupport.newString(stack);
                                        v234 = v200.intern();
                                        v202 = NewGlobalRef(v234);
                                        v234 = sub_46EF4360ED20(env, 55241, v202);
                                    }
                                    dh.b[43] = v234;
                                    if (((int)(NativeSupport.raw(55242, v233))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v204 = NativeSupport.newString(stack);
                                        v233 = v204.intern();
                                        v206 = NewGlobalRef(v233);
                                        v233 = sub_46EF4360ED20(env, 55242, v206);
                                    }
                                    dh.b[44] = v233;
                                    if (((int)(NativeSupport.raw(55243, v232))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v208 = NativeSupport.newString(stack);
                                        v232 = v208.intern();
                                        v210 = NewGlobalRef(v232);
                                        v232 = sub_46EF4360ED20(env, 55243, v210);
                                    }
                                    dh.b[45] = v232;
                                    if (((int)(NativeSupport.raw(55245, v231))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v212 = NativeSupport.newString(stack);
                                        v231 = v212.intern();
                                        v214 = NewGlobalRef(v231);
                                        v231 = sub_46EF4360ED20(env, 55245, v214);
                                    }
                                    dh.b[46] = v231;
                                    if (((int)(NativeSupport.raw(55248, v230))) != 0) {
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
                                        v230 = v216.intern();
                                        v218 = NewGlobalRef(v230);
                                        v230 = sub_46EF4360ED20(env, 55248, v218);
                                    }
                                    dh.b[47] = v230;
                                    if (((int)(NativeSupport.raw(55249, v229))) != 0) {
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
                                        v229 = v220.intern();
                                        v222 = NewGlobalRef(v229);
                                        v229 = sub_46EF4360ED20(env, 55249, v222);
                                    }
                                    dh.b[48] = v229;
                                    if (((int)(NativeSupport.raw(55251, v228))) != 0) {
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
                                        v228 = v224.intern();
                                        v226 = NewGlobalRef(v228);
                                        v228 = sub_46EF4360ED20(env, 55251, v226);
                                    }
                                    dh.b[49] = v228;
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
                            v86 = NativeSupport.newString(stack);
                            v264 = v86.intern();
                            v88 = NewGlobalRef(v264);
                            v264 = sub_46EF4360ED20(env, 55205, v88);
                            if (dh.c != 0) {
                                // goto LABEL_60;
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

    // native EA: 0x46ef3804c2d0  ((JJ)Ljava/lang/Class;)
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

        v53 = dh.a(arg0);
        v54 = v53;
        if (dh.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= dh.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((dh.b[0] == 0) || (v15 = dh.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((dh.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (dh.class == 0) {
            // goto LABEL_41;
        }
        if (dh.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (dh.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, dh.class, dh.c);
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
        if (dh.class == 0) {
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
        if (dh.class == 0) {
            // goto LABEL_41;
        }
        if (dh.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, dh.class, dh.b);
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

    // native EA: 0x46ef3804cab0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3804cf30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (dh.class == 0) {
            // goto LABEL_4;
        }
        if (dh.a == 0) {
            // goto LABEL_4;
        }
        v30 = dh.a(arg0);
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
                if (dh.class == 0) {
                    // goto LABEL_4;
                }
                if (dh.b == 0) {
                    // goto LABEL_4;
                }
                v30 = dh.b(v30);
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

    // native EA: 0x46ef3804d310  ((JJ)Ljava/lang/reflect/Field;)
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

        if (dh.class == 0) {
            // goto LABEL_4;
        }
        if (dh.a == 0) {
            // goto LABEL_4;
        }
        v150 = dh.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dh.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (dh.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= dh.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (dh.b[0] != 0) {
            v16 = dh.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (dh.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (dh.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < dh.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (dh.c[0] != 0) {
                        v150 = dh.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (dh.c[0] != 0) {
                            v150 = dh.c[0].substring(v151);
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
                            if (dh.class == 0) {
                                // goto LABEL_4;
                            }
                            if (dh.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = dh.b(v150);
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
                            if (dh.c[0] != 0) {
                                v150 = dh.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (dh.c[0] != 0) {
                                    v150 = dh.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (dh.c[0] != 0) {
                                        v150 = dh.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = dh.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (dh.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = dh.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (dh.b == 0) {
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
                                                if (dh.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                dh.b[(int)v151] = v124;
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
                                                        if (dh.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (dh.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = dh.b(v150);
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
                                            if (dh.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = dh.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(55216, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 55216, v94);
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
                                                if (((int)(NativeSupport.raw(55220, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 55220, v148);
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
                                            if (dh.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = dh.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = dh.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (dh.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (dh.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = dh.b(&0x5559FFD46BD56);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = dh.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (dh.class == 0) {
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
        v108 = dh.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (dh.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = dh.b[0].getKey();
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

    // native EA: 0x46ef38052ca0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3804f320  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (dh.class == 0) {
            // goto LABEL_4;
        }
        if (dh.a == 0) {
            // goto LABEL_4;
        }
        v37 = dh.a(arg0);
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
                if (dh.class == 0) {
                    // goto LABEL_4;
                }
                if (dh.b == 0) {
                    // goto LABEL_4;
                }
                v37 = dh.b(v37);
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

    // native EA: 0x46ef3804f780  ((JJ)Ljava/lang/reflect/Method;)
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

        if (dh.class == 0) {
            // goto LABEL_4;
        }
        if (dh.a == 0) {
            // goto LABEL_4;
        }
        v315 = dh.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (dh.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (dh.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= dh.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((dh.b[0] == 0) || (v16 = dh.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = dh.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (dh.b[0] != 0) {
                v315 = dh.b[0].getKey();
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
        if (dh.class == 0) {
            // goto LABEL_4;
        }
        if (dh.b == 0) {
            // goto LABEL_4;
        }
        v315 = dh.b(v315);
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
                if (dh.class == 0) {
                    // goto LABEL_4;
                }
                if (dh.b == 0) {
                    // goto LABEL_4;
                }
                v315 = dh.b(v315);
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
        if (dh.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (dh.a == 0) {
                // goto LABEL_4;
            }
            v315 = dh.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(55231, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 55231, v105);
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
                v315 = dh.b(&0x5559FFD46BD56);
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
                            if (dh.class == 0) {
                                // goto LABEL_4;
                            }
                            if (dh.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = dh.b(v315);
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
                        if (dh.b == 0) {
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
                        if (dh.b == 0) {
                            // goto LABEL_289;
                        }
                        dh.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(55234, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 55234, v172);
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
                        if (((int)(NativeSupport.raw(55236, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 55236, v197);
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
                        if (dh.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = dh.b[0].getName();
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
                        if (dh.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = dh.b[0].getName();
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
                                if (((int)(NativeSupport.raw(55239, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 55239, v223);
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
                        if (dh.class == 0) {
                            // goto LABEL_4;
                        }
                        if (dh.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = dh.b(&0x5559FFD46BD56);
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
            if (dh.class == 0) {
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

    // native EA: 0x46ef38053420  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 219) {
            if ((((int)v138) != 81) && (((int)v138) != 89)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 230) || (((int)v138) == 220)) {
            // label LABEL_11:
            if (dh.class == 0) {
                // goto LABEL_22;
            }
            if (dh.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (dh.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, dh.class, dh.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (dh.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, dh.class, dh.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (dh.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, dh.class, dh.a, arg4);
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
                        case 220:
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
        if (dh.class == 0) {
            // goto LABEL_22;
        }
        if (dh.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, dh.class, dh.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (dh.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, dh.class, dh.b);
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
        if (dh.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, dh.class, dh.a, arg4);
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
                                    if (v138 == 246) {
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
        if (((int)(NativeSupport.raw(55250, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 55250, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(55253, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 55253, v110);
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
        if (((int)(NativeSupport.raw(55254, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 55254, v113);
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

    // native EA: 0x46ef38055240  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = dh.a(arg0);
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

    // native EA: 0x46ef380558c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (dh.class == 0) {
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
        if (dh.class == 0) {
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
        if (((int)(NativeSupport.raw(55244, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 55244, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(55246, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 55246, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(55247, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 55247, v79);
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
            super.<init>(v86, dh.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38056a70  (()V)
    // lift confidence: medium
    private static void _afcab02b19108e7ed0c67a0cf04de19f() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v47;
            long v49;
            long v56;
            long v61;
            long v69;
            long v71;
            long v77;
            long v79;
            long v81;
            long v88;
            long v96;
            long v105;
            long v107;
            long v113;
            long v118;
            long v119;
            long v122;

        v119 = Object.lookup();
        if (v119 != 0) {
            v119 = v119.lookupClass();
            v119 = odd.lf(v119);
            dh.a = v119;
            v13 = dh.a ^ 0x78F2795881E4;
            v119 = (int)(((dh.a ^ 0x78F2795881E4) >> 32) >>> 32);
            v119 = 50;
            v119 = new Object[(int)v119];
            if (v119 != 0) {
                dh.b = v119;
                v119 = 50;
                v119 = new String[(int)v119];
                if (v119 != 0) {
                    dh.c = v119;
                    dh.a();
                    if (((int)(NativeSupport.raw(55252, v118))) == 0) {
                        v47 = Object.lookup();
                        return;
                        v49 = new Class[3];
                        v49[0] = MethodHandles.Lookup.class;
                        v49[1] = String.class;
                        v49[2] = MethodType.class;
                        v56 = MethodType.methodType();
                        v122 = v47.findStatic();
                        return;
                        v61 = new Class[2];
                        v61[0] = Long.TYPE;
                        v61[1] = Long.TYPE;
                        v69 = MethodType.methodType();
                        v71 = new Object[3];
                        v71[0] = v47;
                        v71[1] = "\u00c7";
                        v71[2] = v69;
                        v118 = InternalUtil.invokeMethodHandle();
                        v118 = InternalUtil.spreadOf();
                        v77 = NewGlobalRef(v118);
                        v118 = sub_46EF4360ED20(env, 55252, v77);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v119 = 2;
                    v119 = new int[2];
                    if (v119 != 0) {
                        if (((int)(NativeSupport.raw(55255, v118))) == 0) {
                            v79 = Object.lookup();
                            return;
                            v81 = new Class[3];
                            v81[0] = MethodHandles.Lookup.class;
                            v81[1] = String.class;
                            v81[2] = MethodType.class;
                            v88 = MethodType.methodType();
                            return;
                            v79.findStatic();
                            v96 = new Class[3];
                            v96[0] = Object.class;
                            v96[1] = Long.TYPE;
                            v96[2] = Long.TYPE;
                            v105 = MethodType.methodType();
                            v107 = new Object[3];
                            v107[0] = v79;
                            v107[1] = "\u00c7";
                            v107[2] = v105;
                            v118 = InternalUtil.invokeMethodHandle();
                            v118 = InternalUtil.spreadOf();
                            v113 = NewGlobalRef(v118);
                            v118 = sub_46EF4360ED20(env, 55255, v113);
                        }
                        v35 = new Object[3];
                        v35[0] = v119;
                        v40 = Long.valueOf();
                        v35[1] = v40;
                        v41 = Long.valueOf();
                        v35[2] = v41;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
