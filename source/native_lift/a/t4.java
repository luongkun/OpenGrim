package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/t4
public class t4 {

    private Supplier W; // Ljava/util/function/Supplier;
    private Supplier p; // Ljava/util/function/Supplier;
    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public t4(Supplier arg0, Supplier arg1) {
        // non-native constructor; body in original jar
    }

    public boolean J(CNH arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef404c16e0  ((La/CNH;)Z)
    // lift confidence: low
    public boolean V(CNH arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v39;
            long v45;
            long v48;
            long v50;
            long v56;
            long v58;
            long v59;
            long v62;
            long v64;
            long v65;
            long v71;
            long v72;
            long v76;
            long v78;
            long v79;
            long v81;
            long v84;
            long v88;
            long v90;
            long v95;
            long v96;
            long v101;
            long v103;
            long v107;
            long v108;
            long v112;
            long v113;
            long v119;
            long v120;
            long v124;
            long v126;
            long v127;
            long v129;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v146;
            long v150;
            long v152;
            long v157;
            long v158;
            long v163;
            long v165;
            long v168;
            long v169;
            long v173;
            long v174;
            long v180;
            long v181;
            long v185;
            long v187;
            long v188;
            long v190;
            long v191;
            long v193;
            long v200;
            long v202;
            long v207;
            long v208;
            long v213;
            long v215;
            long v218;
            long v219;
            long v222;
            long v227;
            long v228;
            long v232;
            long v233;
            long v236;
            long v238;
            long v245;
            long v250;
            long v259;
            long v261;
            long v267;
            long v271;
            long v278;
            long v282;
            long v285;
            long v289;
            long v292;
            long v295;
            long v297;
            long v303;
            long v305;
            long v308;
            long v310;
            byte v315;
            long v320;
            long v322;
            long v328;
            long v329;
            long v333;
            long v335;
            long v337;
            long v343;
            long v348;
            long v354;
            long v358;
            long v364;
            long v368;
            long v369;
            long v373;
            long v375;
            long v382;
            long v387;
            long v396;
            long v398;
            long v405;
            long v407;
            long v414;
            long v416;
            long v420;
            long v421;
            long v427;
            long v430;
            long v432;
            long v438;
            long v441;
            long v443;
            long v445;
            long v448;
            long v450;
            long v452;
            long v453;
            long v457;
            long v458;

        v9 = t4.a ^ 0x297208CD61BE;
        if (((int)(NativeSupport.raw(19607, v452))) == 0) {
            v25 = Object.lookup();
            return false;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v458 = v25.findStatic();
            return false;
            v39 = new Class[2];
            v45 = GetStaticObjectField(Long.class);
            v39[0] = v45;
            v39[1] = Long.TYPE;
            v48 = MethodType.methodType();
            v50 = new Object[3];
            v50[0] = v25;
            v50[1] = "\u00f1";
            v50[2] = v48;
            v452 = InternalUtil.invokeMethodHandle();
            v452 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 19607, v56);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self != 0) {
            v453 = self.J(arg0);
            if ((v21 != 0) || (((int)v453) != 0)) {
                return false;
            }
            if (((int)(NativeSupport.raw(19616, v452))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_172;
                }
                if (lookup == 0) {
                    // goto LABEL_172;
                }
                v190 = Object.lookup();
                // goto LABEL_172;
                v129 = env;
                if (Class.class == 0) {
                    // goto LABEL_261;
                }
                v271 = NativeSupport.raw(a1, 3, Class.class, 0);
                v129 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_261;
                }
                NativeSupport.raw(a1, v271, 0, MethodHandles.Lookup.class);
                v129 = env;
                if (String.class == 0) {
                    // goto LABEL_261;
                }
                NativeSupport.raw(a1, v271, 1, String.class);
                v129 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_261;
                }
                NativeSupport.raw(a1, v271, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_172;
                }
                v278 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_172;
                }
                if (t4.class == 0) {
                    // goto LABEL_172;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_172;
                }
                v282 = env;
                if (self.findStatic == 0) {
                    v191 = NativeSupport.raw(a1);
                    // goto LABEL_262;
                }
                v448 = NativeSupport.raw(a1, "a");
                v457 = v190.findStatic();
                // goto LABEL_172;
                v129 = env;
                if (Class.class == 0) {
                    // goto LABEL_261;
                }
                v285 = NativeSupport.raw(a1, 2, Class.class, 0, v448, v278, MethodHandles.Lookup.class, v452);
                if (Long.class == 0) {
                    // goto LABEL_172;
                }
                v289 = env;
                if (Long.TYPE == 0) {
                    v191 = NativeSupport.raw(a1);
                    // goto LABEL_262;
                }
                v292 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v285[0] = v292;
                v285[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_172;
                }
                v295 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_172;
                }
                v129 = env;
                if (Object.class == 0) {
                    // goto LABEL_261;
                }
                v297 = NativeSupport.raw(a1, 3, Object.class, 0, v285);
                v297[0] = v190;
                v297[1] = "K";
                v297[2] = v295;
                // label LABEL_172:
                v191 = NativeSupport.exceptionOccurred();
                // label LABEL_262:
                v305 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_267:
                    // goto LABEL_384;
                }
                if ((NativeSupport.raw(a1, v191, Pl.class)) == 0) {
                    if ((v191 instanceof Pl) == 0) {
                        // goto LABEL_384;
                    }
                    // label LABEL_195:
                    // label LABEL_196:
                    if (((int)(NativeSupport.raw(19622, v452))) != 0) {
                        // goto LABEL_197;
                    }
                    v236 = Object.lookup();
                    return false;
                    v238 = new Class[3];
                    v238[0] = MethodHandles.Lookup.class;
                    v238[1] = String.class;
                    v238[2] = MethodType.class;
                    v245 = MethodType.methodType();
                    return false;
                    v236.findStatic();
                    return false;
                    v250 = new Class[3];
                    v250[0] = Object.class;
                    v250[1] = Long.TYPE;
                    v250[2] = Long.TYPE;
                    v259 = MethodType.methodType();
                    v261 = new Object[3];
                    v261[0] = v236;
                    v261[1] = "\u00f1";
                    v261[2] = v259;
                    v452 = InternalUtil.invokeMethodHandle();
                    v452 = InternalUtil.spreadOf();
                    v267 = NewGlobalRef(v452);
                    // goto LABEL_236;
                }
                // goto LABEL_150;
                v303 = NewGlobalRef(v452);
                v452 = sub_46EF4360ED20(a1, 19616, v303);
            }
            v129 = env;
            v130 = NativeSupport.raw(a1, 2, Object.class, 0);
            v136 = Long.valueOf();
            v130[0] = v136;
            v137 = Long.valueOf();
            v130[1] = v137;
            v141 = InternalUtil.invokeSpread();
            if (v191 == v141) {
                return false;
            }
            if (self == 0) {
                v335 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_325;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
            }
            if (t4.class == 0) {
                // goto LABEL_168;
            }
            if (self.W == 0) {
                // goto LABEL_168;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (Supplier.class == 0) {
                // goto LABEL_168;
            }
            if (self.get == 0) {
                // goto LABEL_168;
            }
            if (self.W != 0) {
                v453 = self.W.get();
                if (CEs.class == 0) {
                    // goto LABEL_351;
                }
                v315 = v453 instanceof CEs;
                if (v315 != 0) {
                    if (zP.class == 0) {
                        // goto LABEL_351;
                    }
                    if (zP.class == 0) {
                        // goto LABEL_351;
                    }
                    v320 = env;
                    if (zP.j == 0) {
                        // goto LABEL_415;
                    }
                    v453 = NativeSupport.raw(a1, zP.class, zP.j, v453);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    if (((int)(NativeSupport.raw(19623, v452))) != 0) {
                        // goto LABEL_297;
                    }
                    // label LABEL_351:
                    v369 = NativeSupport.exceptionOccurred();
                    // goto LABEL_352;
                    v320 = env;
                    if (Class.class == 0) {
                        // goto LABEL_415;
                    }
                    v407 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v320 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_415;
                    }
                    NativeSupport.raw(a1, v407, 0, MethodHandles.Lookup.class);
                    v320 = env;
                    if (String.class == 0) {
                        // goto LABEL_415;
                    }
                    NativeSupport.raw(a1, v407, 1, String.class);
                    v320 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_415;
                    }
                    NativeSupport.raw(a1, v407, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_351;
                    }
                    v414 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    // goto LABEL_351;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_351;
                    }
                    v416 = env;
                    if (self.findStatic == 0) {
                        v369 = NativeSupport.raw(a1);
                        // label LABEL_352:
                        v62 = env;
                        if ((NativeSupport.raw(a1, v369, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(19625, v452))) != 0) {
                                // label LABEL_197:
                                v222 = new Object[3];
                                v222[0] = v369;
                                v227 = Long.valueOf();
                                v222[1] = v227;
                                v228 = Long.valueOf();
                                v222[2] = v228;
                                v232 = InternalUtil.invokeSpread();
                                if (v232 == 0) {
                                    return false;
                                }
                                v233 = env;
                                // label LABEL_385:
                                NativeSupport.raw(a1);
                                return false;
                            }
                            v373 = Object.lookup();
                            return false;
                            v375 = new Class[3];
                            v375[0] = MethodHandles.Lookup.class;
                            v375[1] = String.class;
                            v375[2] = MethodType.class;
                            v382 = MethodType.methodType();
                            return false;
                            v373.findStatic();
                            return false;
                            v387 = new Class[3];
                            v387[0] = Object.class;
                            v387[1] = Long.TYPE;
                            v387[2] = Long.TYPE;
                            v396 = MethodType.methodType();
                            v398 = new Object[3];
                            v398[0] = v373;
                            v398[1] = "\u00f1";
                            v398[2] = v396;
                            v452 = InternalUtil.invokeMethodHandle();
                            v452 = InternalUtil.spreadOf();
                            v267 = NewGlobalRef(v452);
                            // label LABEL_236:
                            v452 = sub_46EF4360ED20(a1, 19625, v267);
                            // goto LABEL_197;
                        }
                        // label LABEL_384:
                        v233 = env;
                        // goto LABEL_385;
                        // label LABEL_383:
                        NativeSupport.raw(a1);
                        // goto LABEL_384;
                    }
                    v450 = NativeSupport.raw(a1, "a");
                    v457 = v405.findStatic();
                    // goto LABEL_351;
                    v320 = env;
                    // label LABEL_415:
                    v369 = NativeSupport.raw(a1);
                    // goto LABEL_352;
                    NativeSupport.raw(a1, v420, 0, v421);
                    v420[1] = v421;
                    if (Long.class == 0) {
                        // goto LABEL_351;
                    }
                    v368 = env;
                    v427 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v420[2] = v427;
                    v420[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_351;
                    }
                    v430 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_351;
                    }
                    v320 = env;
                    v432 = NativeSupport.raw(a1, 3, Object.class, 0, v420);
                    v432[0] = v405;
                    v432[1] = "\u00c4";
                    v432[2] = v430;
                    v452 = InternalUtil.invokeMethodHandle();
                    v452 = InternalUtil.spreadOf();
                    v438 = NewGlobalRef(v452);
                    v452 = sub_46EF4360ED20(a1, 19623, v438);
                    // label LABEL_297:
                    v320 = env;
                    v322 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v322[0] = v232;
                    v322[1] = 0xB7279C3DEA4D9602;
                    v328 = Long.valueOf();
                    v322[2] = v328;
                    v329 = Long.valueOf();
                    v322[3] = v329;
                    v333 = InternalUtil.invokeSpread();
                    return false;
                    // goto LABEL_351;
                    // goto LABEL_415;
                    // goto LABEL_351;
                    // goto LABEL_415;
                } else {
                    v368 = env;
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // goto LABEL_351;
                }
                v369 = NativeSupport.raw(a1);
                // goto LABEL_352;
                // goto LABEL_168;
            }
            // label LABEL_309:
            v335 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_168;
            // label LABEL_325:
            v188 = NativeSupport.raw(a1);
            // goto LABEL_193;
            // goto LABEL_172;
            // label LABEL_261:
            v191 = NativeSupport.raw(a1);
            // goto LABEL_262;
        } else {
            v58 = env;
            if (NullPointerException.class == 0) {
                v59 = NativeSupport.raw(a1);
                // label LABEL_50:
                v62 = env;
                if (Pl.class == 0) {
                    // goto LABEL_383;
                }
                if ((NativeSupport.raw(a1, v59, Pl.class)) == 0) {
                    // goto LABEL_384;
                }
                if (((int)(NativeSupport.raw(19609, v452))) != 0) {
                    // label LABEL_53:
                    v64 = env;
                    v65 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                    v65[0] = v59;
                    v71 = Long.valueOf();
                    v65[1] = v71;
                    v72 = Long.valueOf();
                    v65[2] = v72;
                    v76 = InternalUtil.invokeSpread();
                    if (v76 != 0) {
                        Throw();
                    } else {
                        v308 = env;
                        if (NullPointerException.class == 0) {
                            v79 = NativeSupport.raw(a1);
                            // goto LABEL_93;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_69;
                    // goto LABEL_92;
                }
                // label LABEL_69:
                v79 = NativeSupport.exceptionOccurred();
                // label LABEL_93:
                v62 = env;
                if (Pl.class == 0) {
                    // goto LABEL_383;
                }
                if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
                    // goto LABEL_384;
                }
                // goto LABEL_96;
                v64 = env;
                if (Class.class == 0) {
                    // goto LABEL_92;
                }
                v81 = NativeSupport.raw(a1, 3, Class.class, 0);
                v64 = env;
                // label LABEL_92:
                v79 = NativeSupport.raw(a1);
                // goto LABEL_93;
                NativeSupport.raw(a1, v81, 2, v84);
                if (methodType == 0) {
                    // goto LABEL_69;
                }
                v88 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_69;
                }
                // goto LABEL_69;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_69;
                }
                v90 = env;
                if (self.findStatic == 0) {
                    v79 = NativeSupport.raw(a1);
                    // goto LABEL_93;
                }
                v441 = NativeSupport.raw(a1, "a");
                v78.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_69;
                }
                if (Pl.class == 0) {
                    // goto LABEL_272;
                }
                v95 = env;
                v96 = NativeSupport.raw(a1, 3, Class.class, 0, v441, v88, MethodHandles.Lookup.class, v452);
                v95 = env;
                NativeSupport.raw(a1, v96, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_91;
                }
                v101 = env;
                if (Long.TYPE == 0) {
                    v108 = NativeSupport.raw(a1);
                    // goto LABEL_319;
                }
                v103 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v96[1] = v103;
                v96[2] = Long.TYPE;
                // label LABEL_91:
                // label LABEL_319:
                if ((v108 instanceof Pl) == 0) {
                    // goto LABEL_347;
                }
                // label LABEL_96:
                if (((int)(NativeSupport.raw(19613, v452))) != 0) {
                    // goto LABEL_97;
                }
                // label LABEL_113:
                v127 = NativeSupport.exceptionOccurred();
                // label LABEL_148:
                v62 = env;
                if (Pl.class == 0) {
                    // goto LABEL_383;
                }
                if ((NativeSupport.raw(a1, v127, Pl.class)) == 0) {
                    // goto LABEL_384;
                }
                // label LABEL_150:
                // goto LABEL_151;
                v112 = env;
                if (Class.class == 0) {
                    // goto LABEL_147;
                }
                v143 = NativeSupport.raw(a1, 3, Class.class, 0);
                v112 = env;
                // label LABEL_147:
                v127 = NativeSupport.raw(a1);
                // goto LABEL_148;
                NativeSupport.raw(a1, v143, 2, v146);
                if (methodType == 0) {
                    // goto LABEL_113;
                }
                v150 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                // goto LABEL_113;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_113;
                }
                v152 = env;
                if (self.findStatic == 0) {
                    v127 = NativeSupport.raw(a1);
                    // goto LABEL_148;
                }
                v443 = NativeSupport.raw(a1, "a");
                v126.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                v157 = env;
                v158 = NativeSupport.raw(a1, 3, Class.class, 0, v443, v150, MethodHandles.Lookup.class);
                v157 = env;
                NativeSupport.raw(a1, v158, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_146;
                }
                v163 = env;
                if (Long.TYPE == 0) {
                    v169 = NativeSupport.raw(a1);
                    // goto LABEL_335;
                }
                v165 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v158[1] = v165;
                v158[2] = Long.TYPE;
                // label LABEL_146:
                // label LABEL_335:
                if ((v169 instanceof Pl) == 0) {
                    // goto LABEL_347;
                }
                // label LABEL_151:
                if (((int)(NativeSupport.raw(19618, v452))) != 0) {
                    // goto LABEL_152;
                }
                if (Object.class == 0) {
                    // goto LABEL_168;
                }
                if (lookup == 0) {
                    // goto LABEL_168;
                }
                v187 = Object.lookup();
                // goto LABEL_168;
                v173 = env;
                if (Class.class == 0) {
                    // goto LABEL_192;
                }
                v193 = NativeSupport.raw(a1, 3, Class.class, 0);
                v173 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_192;
                }
                NativeSupport.raw(a1, v193, 0, MethodHandles.Lookup.class);
                v173 = env;
                if (String.class == 0) {
                    // goto LABEL_192;
                }
                NativeSupport.raw(a1, v193, 1, String.class);
                v173 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_192;
                }
                NativeSupport.raw(a1, v193, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_168;
                }
                v200 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                // goto LABEL_168;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_168;
                }
                v202 = env;
                if (self.findStatic == 0) {
                    v188 = NativeSupport.raw(a1);
                    // goto LABEL_193;
                }
                v445 = NativeSupport.raw(a1, "a");
                v187.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                v207 = env;
                v208 = NativeSupport.raw(a1, 3, Class.class, 0, v445, v200, MethodHandles.Lookup.class);
                v207 = env;
                NativeSupport.raw(a1, v208, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_191:
                    v219 = NativeSupport.exceptionOccurred();
                    // goto LABEL_345;
                }
                v213 = env;
                if (Long.TYPE == 0) {
                    v219 = NativeSupport.raw(a1);
                    // goto LABEL_345;
                }
                v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v208[1] = v215;
                v208[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_191;
                }
                v218 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_191;
                }
                v207 = env;
                v358 = NativeSupport.raw(a1, 3, Object.class, 0, v208);
                v358[0] = v187;
                v358[1] = "\u00f1";
                v358[2] = v218;
                v452 = InternalUtil.invokeMethodHandle();
                v452 = InternalUtil.spreadOf();
                v364 = NewGlobalRef(v452);
                v452 = sub_46EF4360ED20(a1, 19618, v364);
                // label LABEL_152:
                v173 = env;
                v174 = NativeSupport.raw(a1, 3, Object.class, 0);
                v174[0] = v169;
                if (Long.class == 0) {
                    // goto LABEL_168;
                }
                if (Long.class == 0) {
                    // goto LABEL_168;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_168;
                }
                v180 = Long.valueOf();
                v174[1] = v180;
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                v181 = Long.valueOf();
                v174[2] = v181;
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_168;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_168;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_168;
                }
                v185 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                if (v185 != 0) {
                    Throw();
                    // label LABEL_168:
                    v188 = NativeSupport.exceptionOccurred();
                    // label LABEL_193:
                    v62 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_383;
                    }
                    if ((NativeSupport.raw(a1, v188, Pl.class)) == 0) {
                        // goto LABEL_384;
                    }
                    // goto LABEL_195;
                }
                // goto LABEL_309;
                // label LABEL_192:
                v188 = NativeSupport.raw(a1);
                // goto LABEL_193;
                // goto LABEL_191;
                v219 = NativeSupport.raw(a1);
                // label LABEL_345:
                if ((v219 instanceof Pl) != 0) {
                    // goto LABEL_196;
                }
                // label LABEL_347:
                v233 = env;
                // goto LABEL_385;
                // goto LABEL_272;
                v157 = env;
                v348 = NativeSupport.raw(a1, 3, Object.class, 0, v158);
                v348[0] = v126;
                v348[1] = "\u00f1";
                v348[2] = v168;
                v452 = InternalUtil.invokeMethodHandle();
                v452 = InternalUtil.spreadOf();
                v354 = NewGlobalRef(v452);
                v452 = sub_46EF4360ED20(a1, 19613, v354);
                // label LABEL_97:
                v112 = env;
                v113 = NativeSupport.raw(a1, 3, Object.class, 0);
                v113[0] = v219;
                v119 = Long.valueOf();
                v113[1] = v119;
                v120 = Long.valueOf();
                v113[2] = v120;
                v124 = InternalUtil.invokeSpread();
                if (v124 != 0) {
                    Throw();
                } else {
                    v310 = env;
                    if (NullPointerException.class == 0) {
                        v127 = NativeSupport.raw(a1);
                        // goto LABEL_148;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_113;
                // goto LABEL_147;
                // goto LABEL_146;
                v169 = NativeSupport.raw(a1);
                // goto LABEL_335;
                // label LABEL_272:
                NativeSupport.exceptionOccurred();
                // goto LABEL_267;
                v95 = env;
                v337 = NativeSupport.raw(a1, 3, Object.class, 0, v96);
                v337[0] = v78;
                v337[1] = "\u00f1";
                v337[2] = v107;
                v452 = InternalUtil.invokeMethodHandle();
                v452 = InternalUtil.spreadOf();
                v343 = NewGlobalRef(v452);
                v452 = sub_46EF4360ED20(a1, 19609, v343);
                // goto LABEL_53;
                // goto LABEL_91;
                v108 = NativeSupport.raw(a1);
                // goto LABEL_319;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v59 = NativeSupport.exceptionOccurred();
        // goto LABEL_50;
    }

    // native EA: 0x46ef404c6440  ((La/CNH;)I)
    // lift confidence: low
    public int w(CNH arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v30;
            long v31;
            long v35;
            byte v40;
            long v47;
            long v50;
            long v58;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            long v98;
            long v99;
            long v105;
            long v107;
            long v114;
            long v119;
            long v122;
            long v130;
            long v132;
            long v138;
            long v140;
            long v147;
            long v151;
            long v154;
            long v158;
            long v161;
            long v164;
            long v166;
            long v172;
            long v175;
            long v178;
            long v179;
            long v185;
            long v186;
            long v190;
            byte v191;
            long v193;
            long v194;
            long v196;
            long v199;
            long v203;
            long v205;
            long v210;
            long v211;
            long v216;
            long v218;
            long v221;
            long v222;
            long v224;
            long v226;
            long v231;
            long v232;
            long v236;
            long v237;
            long v240;
            long v242;
            long v249;
            long v254;
            long v263;
            long v265;
            long v271;
            long v273;
            long v277;
            long v283;
            long v290;
            long v291;
            long v295;
            long v296;
            long v297;
            long v299;
            long v300;

        v9 = t4.a ^ 0x449174FD99C4;
        if (((int)(NativeSupport.raw(19608, v295))) == 0) {
            v47 = Object.lookup();
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v300 = v47.findStatic();
            return 0;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v47;
            v74[1] = "\u00f1";
            v74[2] = v72;
            v295 = InternalUtil.invokeMethodHandle();
            v295 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v295);
            v295 = sub_46EF4360ED20(a1, 19608, v80);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_16;
        }
        if (((int)(NativeSupport.raw(19610, v295))) != 0) {
            // goto LABEL_76;
        }
        if (Object.class == 0) {
            // goto LABEL_100;
        }
        if (lookup == 0) {
            // goto LABEL_100;
        }
        v98 = Object.lookup();
        // goto LABEL_100;
        v82 = env;
        if (Class.class == 0) {
            // goto LABEL_157;
        }
        v140 = NativeSupport.raw(a1, 3, Class.class, 0);
        v82 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_157;
        }
        NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
        v82 = env;
        if (String.class == 0) {
            // goto LABEL_157;
        }
        NativeSupport.raw(a1, v140, 1, String.class);
        v82 = env;
        if (MethodType.class == 0) {
            // goto LABEL_157;
        }
        NativeSupport.raw(a1, v140, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_100;
        }
        v147 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (t4.class == 0) {
            // goto LABEL_100;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_100;
        }
        v151 = env;
        if (self.findStatic == 0) {
            v99 = NativeSupport.raw(a1);
            // goto LABEL_158;
        }
        v290 = NativeSupport.raw(a1, "a");
        v299 = v98.findStatic();
        // goto LABEL_100;
        v82 = env;
        if (Class.class == 0) {
            // goto LABEL_157;
        }
        v154 = NativeSupport.raw(a1, 2, Class.class, 0, v290, v147, MethodHandles.Lookup.class, v295);
        if (Long.class == 0) {
            // label LABEL_100:
            v99 = NativeSupport.exceptionOccurred();
            // goto LABEL_158;
        }
        v158 = env;
        if (Long.TYPE == 0) {
            v99 = NativeSupport.raw(a1);
            // label LABEL_158:
            v175 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                    v191 = v99 instanceof Pl;
                    // label LABEL_203:
                    if (v191 != 0) {
                        // label LABEL_205:
                        if (((int)(NativeSupport.raw(19617, v295))) == 0) {
                            v240 = Object.lookup();
                            return 0;
                            v242 = new Class[3];
                            v242[0] = MethodHandles.Lookup.class;
                            v242[1] = String.class;
                            v242[2] = MethodType.class;
                            v249 = MethodType.methodType();
                            return 0;
                            v240.findStatic();
                            return 0;
                            v254 = new Class[3];
                            v254[0] = Object.class;
                            v254[1] = Long.TYPE;
                            v254[2] = Long.TYPE;
                            v263 = MethodType.methodType();
                            v265 = new Object[3];
                            v265[0] = v240;
                            v265[1] = "\u00f1";
                            v265[2] = v263;
                            v295 = InternalUtil.invokeMethodHandle();
                            v295 = InternalUtil.spreadOf();
                            v271 = NewGlobalRef(v295);
                            v295 = sub_46EF4360ED20(a1, 19617, v271);
                        }
                        v226 = new Object[3];
                        v226[0] = v99;
                        v231 = Long.valueOf();
                        v226[1] = v231;
                        v232 = Long.valueOf();
                        v226[2] = v232;
                        v236 = InternalUtil.invokeSpread();
                        if (v236 == 0) {
                            // goto LABEL_249;
                        }
                        v237 = env;
                        // label LABEL_247:
                        NativeSupport.raw(a1);
                        return 0;
                    }
                    // label LABEL_246:
                    v237 = env;
                    // goto LABEL_247;
                }
                if (((int)(NativeSupport.raw(19615, v295))) != 0) {
                    // label LABEL_161:
                    v178 = env;
                    v179 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v179[0] = v99;
                    v185 = Long.valueOf();
                    v179[1] = v185;
                    v186 = Long.valueOf();
                    v179[2] = v186;
                    v190 = InternalUtil.invokeSpread();
                    if (v190 != 0) {
                        Throw();
                    } else {
                        v273 = env;
                        if (NullPointerException.class == 0) {
                            v194 = NativeSupport.raw(a1);
                            // goto LABEL_201;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_180;
                    // goto LABEL_200;
                }
                // label LABEL_180:
                v194 = NativeSupport.exceptionOccurred();
                // label LABEL_201:
                v224 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_246;
                }
                v191 = NativeSupport.raw(a1, v194, Pl.class);
                // goto LABEL_203;
                v178 = env;
                if (Class.class == 0) {
                    // goto LABEL_200;
                }
                v196 = NativeSupport.raw(a1, 3, Class.class, 0);
                v178 = env;
                // label LABEL_200:
                v194 = NativeSupport.raw(a1);
                // goto LABEL_201;
                NativeSupport.raw(a1, v196, 2, v199);
                if (methodType == 0) {
                    // goto LABEL_180;
                }
                v203 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_180;
                }
                // goto LABEL_180;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_180;
                }
                v205 = env;
                if (self.findStatic == 0) {
                    v194 = NativeSupport.raw(a1);
                    // goto LABEL_201;
                }
                v291 = NativeSupport.raw(a1, "a");
                v193.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_180;
                }
                v210 = env;
                v211 = NativeSupport.raw(a1, 3, Class.class, 0, v291, v203, MethodHandles.Lookup.class);
                v210 = env;
                NativeSupport.raw(a1, v211, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_199;
                }
                v216 = env;
                if (Long.TYPE == 0) {
                    v222 = NativeSupport.raw(a1);
                    // goto LABEL_271;
                }
                v218 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v211[1] = v218;
                v211[2] = Long.TYPE;
                // label LABEL_199:
                // label LABEL_271:
                if ((v222 instanceof Pl) == 0) {
                    v237 = env;
                    // goto LABEL_247;
                }
                // goto LABEL_205;
                v210 = env;
                v277 = NativeSupport.raw(a1, 3, Object.class, 0, v211);
                v277[0] = v193;
                v277[1] = "\u00f1";
                v277[2] = v221;
                v295 = InternalUtil.invokeMethodHandle();
                v295 = InternalUtil.spreadOf();
                v283 = NewGlobalRef(v295);
                v295 = sub_46EF4360ED20(a1, 19615, v283);
                // goto LABEL_161;
                // goto LABEL_199;
                v222 = NativeSupport.raw(a1);
                // goto LABEL_271;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_246;
        }
        v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v154[0] = v161;
        v154[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_100;
        }
        v164 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v82 = env;
        if (Object.class == 0) {
            // goto LABEL_157;
        }
        v166 = NativeSupport.raw(a1, 3, Object.class, 0, v154);
        v166[0] = v98;
        v166[1] = "K";
        v166[2] = v164;
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_100;
        }
        v295 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_100;
        }
        v295 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v172 = NewGlobalRef(v295);
        v295 = sub_46EF4360ED20(a1, 19610, v172);
        // label LABEL_76:
        v82 = env;
        if (Object.class == 0) {
            // label LABEL_157:
            v99 = NativeSupport.raw(a1);
            // goto LABEL_158;
        }
        v83 = NativeSupport.raw(a1, 2, Object.class, 0, v11);
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_100;
        }
        v89 = Long.valueOf();
        v83[0] = v89;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v90 = Long.valueOf();
        v83[1] = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_100;
        }
        v94 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (v222 == v94) {
            return 0;
        }
        if (self == 0) {
        }
        if (self.W == 0) {
            // goto LABEL_249;
        }
        v296 = self.W.get();
        // label LABEL_16:
        if ((v296 instanceof CEs) == 0) {
            // goto LABEL_102;
        }
        if (((int)(NativeSupport.raw(19620, v295))) == 0) {
            v105 = Object.lookup();
            return 0;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v114 = MethodType.methodType();
            return 0;
            v105.findStatic();
            return 0;
            v119 = new Class[3];
            v122 = env;
            NativeSupport.raw(a1, v119, 0, Object.class);
            v119[1] = Long.TYPE;
            v119[2] = Long.TYPE;
            v130 = MethodType.methodType();
            v132 = new Object[3];
            v132[0] = v105;
            v132[1] = "\u00f1";
            v132[2] = v130;
            v295 = InternalUtil.invokeMethodHandle();
            v295 = InternalUtil.spreadOf();
            v138 = NewGlobalRef(v295);
            v295 = sub_46EF4360ED20(a1, 19620, v138);
        }
        v25 = new Object[3];
        v25[0] = v296;
        v30 = Long.valueOf();
        v25[1] = v30;
        v31 = Long.valueOf();
        v25[2] = v31;
        v35 = InternalUtil.invokeSpread();
        if (v35 == 0) {
            // goto LABEL_249;
        }
        v296 = v35.L(arg0);
        if (self.W != 0) {
            v297 = self.W.get();
            v40 = v297 instanceof CEs;
            if (v40 != 0) {
                v297 = zP.j(v297);
                if (v297 != 0) {
                    v297 = v297.L(arg0);
                    return 0;
                }
                // goto LABEL_249;
            }
            // label LABEL_102:
            // goto LABEL_103;
        }
        // label LABEL_249:
        // label LABEL_103:
    }

    // native EA: 0x46ef404c97c0  (()La/Ow;)
    // lift confidence: high
    public Ow h() {
            long v7;
            byte v9;

        if (self.W != 0) {
            v7 = self.W.get();
            v9 = v7 instanceof CEs;
            if (v9 != 0) {
                return null;
            }
        }
    }

    public int J() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef404c9a70  ((La/Pg;)Z)
    // lift confidence: low
    public boolean G(Pg arg0) {
            long v10;
            long v12;
            long v18;
            long v19;
            long v23;
            long v31;
            long v32;
            long v38;
            long v39;
            long v40;
            long v43;
            long v46;
            long v49;
            long v57;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v84;
            long v85;
            long v86;
            long v87;
            long v93;
            long v94;
            long v100;
            long v101;
            long v105;
            long v107;
            long v108;
            long v111;
            long v113;
            long v114;
            long v120;
            long v121;
            long v125;
            long v127;
            long v128;
            long v130;
            long v131;
            byte v133;
            long v134;
            long v136;
            long v139;
            long v143;
            long v145;
            long v150;
            long v151;
            long v156;
            long v158;
            long v161;
            long v162;
            long v165;
            long v166;
            long v172;
            long v173;
            long v177;
            long v179;
            long v180;
            long v182;
            long v183;
            long v186;
            long v190;
            long v192;
            long v197;
            long v198;
            long v203;
            long v205;
            long v208;
            long v209;
            long v211;
            long v218;
            long v220;
            long v225;
            long v226;
            long v231;
            long v233;
            long v236;
            long v237;
            long v240;
            long v242;
            long v249;
            long v254;
            long v263;
            long v265;
            long v271;
            long v278;
            long v280;
            long v282;
            long v285;
            long v290;
            long v291;
            long v295;
            long v296;
            long v299;
            long v301;
            long v308;
            long v313;
            long v322;
            long v324;
            long v332;
            long v334;
            long v340;
            long v345;
            long v351;
            long v355;
            long v361;
            long v365;
            long v366;
            long v371;
            long v373;
            long v375;
            long v381;
            Object[] v382 = new Object[5];
            Object[] v383 = new Object[2];

        v10 = t4.a ^ 0x3220885456A3;
        if (((int)(NativeSupport.raw(19619, stack))) == 0) {
            v46 = Object.lookup();
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            return false;
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v46;
            v73[1] = "\u00f1";
            v73[2] = v71;
            v79 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v12 = new Object[2];
        v18 = Long.valueOf();
        v12[0] = v18;
        v19 = Long.valueOf();
        v12[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (v23 != 0) {
            // label LABEL_16:
            if (Object.class == 0) {
                // goto LABEL_99;
            }
            // goto LABEL_99;
            arg0[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_99;
            }
            if (Long.class == 0) {
                // goto LABEL_99;
            }
            if (Long.class == 0) {
                // goto LABEL_99;
            }
            v31 = env;
            if (Long.valueOf == 0) {
                v108 = NativeSupport.raw(a1);
                // goto LABEL_100;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_99;
            }
            v32 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] t4.a ^ 0x4D8C679246D1[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_99;
            }
            if (t4.class == 0) {
                // goto LABEL_99;
            }
            if (self.B == 0) {
                // goto LABEL_99;
            }
            v381 = self.B(t4.a ^ 0x4D8C679246D1);
            if ((v23 != 0) || (((int)v381) == 0)) {
                return false;
            }
            v38 = env;
            if (Long.valueOf == 0) {
                v40 = NativeSupport.raw(a1);
                // label LABEL_39:
                v43 = env;
                if ((NativeSupport.raw(a1, v40, Pl.class)) == 0) {
                    if ((v40 instanceof Pl) == 0) {
                        // goto LABEL_368;
                    }
                    // goto LABEL_214;
                }
                // label LABEL_153:
                // goto LABEL_154;
                // goto LABEL_366;
            }
            v39 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] t4.a ^ 0x2B97A2CA3DB2[0] = /*value unresolved*/ null;
            if (v40 != 0) {
                v381 = v40.M(t4.a ^ 0x2B97A2CA3DB2);
                return false;
            } else {
                v365 = env;
                if (NullPointerException.class == 0) {
                    v366 = NativeSupport.raw(a1);
                    // label LABEL_362:
                    v43 = env;
                    if ((NativeSupport.raw(a1, v366, Pl.class)) == 0) {
                        if ((v366 instanceof Pl) == 0) {
                            // goto LABEL_368;
                        }
                        // goto LABEL_214;
                    }
                    // goto LABEL_153;
                    // label LABEL_366:
                    NativeSupport.raw(a1);
                    // goto LABEL_367;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v366 = NativeSupport.exceptionOccurred();
            // goto LABEL_362;
            v40 = NativeSupport.exceptionOccurred();
            // goto LABEL_39;
            // goto LABEL_99;
            v107 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_99:
            v108 = NativeSupport.exceptionOccurred();
            // goto LABEL_100;
            v108 = NativeSupport.raw(a1);
            // label LABEL_100:
            v111 = env;
            if (Pl.class == 0) {
                // goto LABEL_282;
            }
            if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                // goto LABEL_368;
            }
            if (((int)(NativeSupport.raw(19627, stack))) != 0) {
                // label LABEL_103:
                v113 = env;
                v114 = NativeSupport.raw(a1, 3, Object.class, 0);
                v114[0] = v108;
                v120 = Long.valueOf();
                v114[1] = v120;
                v121 = Long.valueOf();
                v114[2] = v121;
                v125 = InternalUtil.invokeSpread();
                if (v125 != 0) {
                    Throw();
                } else {
                    v280 = env;
                    if (NullPointerException.class == 0) {
                        v128 = NativeSupport.raw(a1);
                        // goto LABEL_151;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_119;
                // goto LABEL_150;
            }
            // label LABEL_119:
            v128 = NativeSupport.exceptionOccurred();
            // label LABEL_151:
            v111 = env;
            if (Pl.class == 0) {
                // goto LABEL_282;
            }
            if ((NativeSupport.raw(a1, v128, Pl.class)) == 0) {
                // goto LABEL_368;
            }
            // goto LABEL_153;
            v113 = env;
            if (Class.class == 0) {
                // goto LABEL_150;
            }
            v136 = NativeSupport.raw(a1, 3, Class.class, 0);
            v113 = env;
            // label LABEL_150:
            v128 = NativeSupport.raw(a1);
            // goto LABEL_151;
            NativeSupport.raw(a1, v136, 2, v139);
            if (methodType == 0) {
                // goto LABEL_119;
            }
            v143 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            // goto LABEL_119;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_119;
            }
            v145 = env;
            if (self.findStatic == 0) {
                v128 = NativeSupport.raw(a1);
                // goto LABEL_151;
            }
            v371 = NativeSupport.raw(a1, "a");
            v127.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v150 = env;
            v151 = NativeSupport.raw(a1, 3, Class.class, 0, v371, v143, MethodHandles.Lookup.class);
            v150 = env;
            NativeSupport.raw(a1, v151, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_149;
            }
            v156 = env;
            if (Long.TYPE == 0) {
                v162 = NativeSupport.raw(a1);
                // goto LABEL_331;
            }
            v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v151[1] = v158;
            v151[2] = Long.TYPE;
            // label LABEL_149:
            // label LABEL_331:
            if ((v162 instanceof Pl) == 0) {
                // goto LABEL_358;
            }
            // label LABEL_154:
            if (((int)(NativeSupport.raw(19631, stack))) != 0) {
                // goto LABEL_155;
            }
            if (Object.class == 0) {
                // goto LABEL_171;
            }
            if (lookup == 0) {
                // goto LABEL_171;
            }
            v179 = Object.lookup();
            // goto LABEL_171;
            v165 = env;
            if (Class.class == 0) {
                // goto LABEL_211;
            }
            v211 = NativeSupport.raw(a1, 3, Class.class, 0);
            v165 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_211;
            }
            NativeSupport.raw(a1, v211, 0, MethodHandles.Lookup.class);
            v165 = env;
            if (String.class == 0) {
                // goto LABEL_211;
            }
            NativeSupport.raw(a1, v211, 1, String.class);
            v165 = env;
            if (MethodType.class == 0) {
                // goto LABEL_211;
            }
            NativeSupport.raw(a1, v211, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_171;
            }
            v218 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            // goto LABEL_171;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_171;
            }
            v220 = env;
            if (self.findStatic == 0) {
                v180 = NativeSupport.raw(a1);
                // goto LABEL_212;
            }
            v375 = NativeSupport.raw(a1, "a");
            v179.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            v225 = env;
            v226 = NativeSupport.raw(a1, 3, Class.class, 0, v375, v218, MethodHandles.Lookup.class);
            v225 = env;
            NativeSupport.raw(a1, v226, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_210:
                v237 = NativeSupport.exceptionOccurred();
                // goto LABEL_356;
            }
            v231 = env;
            if (Long.TYPE == 0) {
                v237 = NativeSupport.raw(a1);
                // goto LABEL_356;
            }
            v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v226[1] = v233;
            v226[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_210;
            }
            v236 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_210;
            }
            v225 = env;
            v355 = NativeSupport.raw(a1, 3, Object.class, 0, v226);
            v355[0] = v179;
            v355[1] = "\u00f1";
            v355[2] = v236;
            v361 = NewGlobalRef(InternalUtil.spreadOf());
            // label LABEL_155:
            v165 = env;
            v166 = NativeSupport.raw(a1, 3, Object.class, 0);
            v166[0] = v162;
            if (Long.class == 0) {
                // goto LABEL_171;
            }
            if (Long.class == 0) {
                // goto LABEL_171;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_171;
            }
            v172 = Long.valueOf();
            v166[1] = v172;
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            v173 = Long.valueOf();
            v166[2] = v173;
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_171;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_171;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_171;
            }
            v177 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (v177 != 0) {
                Throw();
                // label LABEL_171:
                v180 = NativeSupport.exceptionOccurred();
                // goto LABEL_212;
            }
            v332 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_171;
            v180 = NativeSupport.raw(a1);
            // label LABEL_212:
            v111 = env;
            if ((NativeSupport.raw(a1, v180, Pl.class)) != 0) {
                // label LABEL_214:
                // label LABEL_215:
                if (((int)(NativeSupport.raw(19634, stack))) != 0) {
                    // goto LABEL_271;
                }
                v240 = Object.lookup();
                return false;
                v242 = new Class[3];
                v242[0] = MethodHandles.Lookup.class;
                v242[1] = String.class;
                v242[2] = MethodType.class;
                v249 = MethodType.methodType();
                return false;
                v240.findStatic();
                return false;
                v254 = new Class[3];
                v254[0] = Object.class;
                v254[1] = Long.TYPE;
                v254[2] = Long.TYPE;
                v263 = MethodType.methodType();
                v265 = new Object[3];
                v265[0] = v240;
                v265[1] = "\u00f1";
                v265[2] = v263;
                v271 = NewGlobalRef(InternalUtil.spreadOf());
                // goto LABEL_311;
            }
            // label LABEL_368:
            v296 = env;
            // goto LABEL_369;
            // label LABEL_282:
            NativeSupport.raw(a1);
            // goto LABEL_368;
            // label LABEL_211:
            v180 = NativeSupport.raw(a1);
            // goto LABEL_212;
            // goto LABEL_210;
            v237 = NativeSupport.raw(a1);
            // label LABEL_356:
            if ((v237 instanceof Pl) != 0) {
                // goto LABEL_215;
            }
            // label LABEL_358:
            v296 = env;
            // goto LABEL_369;
            // goto LABEL_260;
            v150 = env;
            v334 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
            v334[0] = v127;
            v334[1] = "\u00f1";
            v334[2] = v161;
            v340 = NewGlobalRef(InternalUtil.spreadOf());
            // goto LABEL_103;
            // goto LABEL_149;
            v162 = NativeSupport.raw(a1);
            // goto LABEL_331;
            // label LABEL_260:
            NativeSupport.exceptionOccurred();
            // label LABEL_367:
            // goto LABEL_368;
        }
        if (Object.class == 0) {
            v87 = NativeSupport.exceptionOccurred();
            v43 = env;
            if (Pl.class == 0) {
                // goto LABEL_366;
            }
            if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                v133 = v87 instanceof Pl;
                // label LABEL_268:
                if (v133 == 0) {
                    // goto LABEL_368;
                }
                // goto LABEL_269;
            }
            // label LABEL_83:
            if (((int)(NativeSupport.raw(19621, stack))) != 0) {
                // label LABEL_84:
                v93 = env;
                if (Object.class == 0) {
                    v134 = NativeSupport.raw(a1);
                    // label LABEL_266:
                    v111 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_282;
                    }
                    v133 = NativeSupport.raw(a1, v134, Pl.class);
                    // goto LABEL_268;
                }
                v94 = NativeSupport.raw(a1, 3, Object.class, 0);
                v94[0] = v87;
                v100 = Long.valueOf();
                v94[1] = v100;
                v101 = Long.valueOf();
                v94[2] = v101;
                v105 = InternalUtil.invokeSpread();
                if (v105 != 0) {
                    Throw();
                } else {
                    v282 = env;
                    if (NullPointerException.class == 0) {
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_266;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_265:
                v134 = NativeSupport.exceptionOccurred();
                // goto LABEL_266;
            }
            if (Object.class == 0) {
                // goto LABEL_265;
            }
            if (lookup == 0) {
                // goto LABEL_265;
            }
            v130 = Object.lookup();
            v182 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v183 = NativeSupport.raw(a1, 3, Class.class, 0);
            v182 = env;
            // label LABEL_244:
            v131 = NativeSupport.raw(a1);
            // goto LABEL_124;
            NativeSupport.raw(a1, v183, 2, v186);
            v190 = Object.methodType();
            v192 = env;
            if (self.findStatic == 0) {
                v131 = NativeSupport.raw(a1);
                // goto LABEL_124;
            }
            v373 = NativeSupport.raw(a1, "a");
            v130.findStatic();
            if (Pl.class == 0) {
                // goto LABEL_260;
            }
            v197 = env;
            v198 = NativeSupport.raw(a1, 3, Class.class, 0, v373, v190, MethodHandles.Lookup.class);
            v197 = env;
            NativeSupport.raw(a1, v198, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v203 = env;
            if (Long.TYPE == 0) {
                v209 = NativeSupport.raw(a1);
                // goto LABEL_346;
            }
            v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v198[1] = v205;
            v198[2] = Long.TYPE;
            // label LABEL_190:
            // label LABEL_346:
            if ((v209 instanceof Pl) == 0) {
                // goto LABEL_358;
            }
            // label LABEL_270:
            if (((int)(NativeSupport.raw(19624, stack))) == 0) {
                v299 = Object.lookup();
                return false;
                v301 = new Class[3];
                v301[0] = MethodHandles.Lookup.class;
                v301[1] = String.class;
                v301[2] = MethodType.class;
                v308 = MethodType.methodType();
                return false;
                v299.findStatic();
                return false;
                v313 = new Class[3];
                v313[0] = Object.class;
                v313[1] = Long.TYPE;
                v313[2] = Long.TYPE;
                v322 = MethodType.methodType();
                v324 = new Object[3];
                v324[0] = v299;
                v324[1] = "\u00f1";
                v324[2] = v322;
                v271 = NewGlobalRef(InternalUtil.spreadOf());
                // label LABEL_311:
            }
            // label LABEL_271:
            v285 = new Object[3];
            v285[0] = v209;
            v290 = Long.valueOf();
            v285[1] = v290;
            v291 = Long.valueOf();
            v285[2] = v291;
            v295 = InternalUtil.invokeSpread();
            if (v295 == 0) {
                return false;
            }
            v296 = env;
            // label LABEL_369:
            NativeSupport.raw(a1);
            return false;
            v197 = env;
            v345 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
            v345[0] = v130;
            v345[1] = "\u00f1";
            v345[2] = v208;
            v351 = NewGlobalRef(InternalUtil.spreadOf());
            // goto LABEL_84;
            // goto LABEL_190;
            v209 = NativeSupport.raw(a1);
            // goto LABEL_346;
            v131 = NativeSupport.exceptionOccurred();
            // label LABEL_124:
            v111 = env;
            if (Pl.class == 0) {
                // goto LABEL_282;
            }
            if ((NativeSupport.raw(a1, v131, Pl.class)) == 0) {
                // goto LABEL_368;
            }
            // goto LABEL_269;
        }
        // goto LABEL_76;
        if (Long.class == 0) {
            // goto LABEL_76;
        }
        if (Long.class == 0) {
            // goto LABEL_76;
        }
        v84 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            v85 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v10[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            if (0x803A876F6AD4A11F != 0) {
                0x803A876F6AD4A11F[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_76;
                }
                if (t4.class == 0) {
                    // goto LABEL_76;
                }
                if (self.C == 0) {
                    // goto LABEL_76;
                }
                if (v295 != 0) {
                    v381 = v295.C(0x803A876F6AD4A11F);
                    if (((int)v381) == 0) {
                        return false;
                    }
                    // goto LABEL_16;
                    // goto LABEL_76;
                }
            }
            v278 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_76:
            v86 = NativeSupport.exceptionOccurred();
            // goto LABEL_77;
            v86 = NativeSupport.raw(a1);
        } else {
            v86 = NativeSupport.raw(a1);
        }
        // label LABEL_77:
        v43 = env;
        if (Pl.class == 0) {
            // goto LABEL_366;
        }
        if ((NativeSupport.raw(a1, v86, Pl.class)) == 0) {
            if ((v86 instanceof Pl) == 0) {
                // goto LABEL_368;
            }
            // label LABEL_269:
            // goto LABEL_270;
        }
        // goto LABEL_83;
    }

    // native EA: 0x46ef404cddd0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean C(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x208, ExceptionClear x13, ExceptionOccurred x36, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x13, NewGlobalRef x20, NewObjectArray x80, NewStringUTF x40, SetObjectArrayElement x248, Throw x3, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef404d9a30  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean B(Object[] arg0) {
            byte v8;
            long v15;
            long v16;
            long v18;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v35;
            long v37;
            long v47;
            long v49;
            long v55;
            long v57;
            long v61;
            long v66;
            long v70;
            long v72;
            long v78;
            byte v79;
            long v83;
            long v89;
            long v90;
            long v94;
            long v98;
            long v104;
            long v105;
            long v111;
            long v113;
            long v119;
            long v124;
            long v129;
            long v133;
            long v135;
            long v141;
            long v143;
            long v145;
            long v151;
            long v156;
            long v163;
            long v166;
            long v168;
            long v174;
            long v177;
            long v179;
            long v185;
            long v186;
            long v190;
            long v191;
            long v196;
            long v198;
            long v205;
            long v210;
            long v213;
            long v221;
            long v223;
            long v229;
            long v231;
            long v234;
            long v236;
            long v240;
            long v241;

        if (arg0 == 0) {
            // goto LABEL_173;
        }
        if (arg0.length <= 0) {
            // goto LABEL_174;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_174;
        }
        if (arg0[0] == 0) {
            // label LABEL_173:
            // label LABEL_174:
            return false;
        }
        arg0[0].longValue();
        if (self == 0) {
            v15 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
        }
        if (t4.class == 0) {
            // goto LABEL_38;
        }
        v15 = env;
        if (self.p == 0) {
            // goto LABEL_158;
        }
        v16 = NativeSupport.raw(a1, self, self.p);
        if (NativeSupport.hasException()) {
            // goto LABEL_38;
        }
        if (Supplier.class == 0) {
            // goto LABEL_38;
        }
        if (self.get == 0) {
            // goto LABEL_38;
        }
        if (v16 == 0) {
            // goto LABEL_40;
        }
        v18 = v16.get();
        if (NativeSupport.hasException()) {
            // label LABEL_38:
            v37 = NativeSupport.exceptionOccurred();
            // goto LABEL_159;
        }
        v15 = env;
        if (C0i.class == 0) {
            // goto LABEL_158;
        }
        if ((NativeSupport.raw(a1, v18, C0i.class)) == 0) {
            // goto LABEL_101;
        }
        if (((int)(NativeSupport.raw(19629, v240))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_38;
            }
            if (lookup == 0) {
                // goto LABEL_38;
            }
            v47 = Object.lookup();
            // goto LABEL_38;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_208;
            }
            v49 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, v49, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, v49, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_38;
            }
            v55 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
            // goto LABEL_38;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_38;
            }
            v57 = env;
            if (self.findStatic == 0) {
                // goto LABEL_71;
            }
            v231 = NativeSupport.raw(a1, "a");
            v47.findStatic();
            // goto LABEL_38;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_208;
            }
            v61 = NativeSupport.raw(a1, 3, Class.class, 0, v231, v55, MethodHandles.Lookup.class);
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, v61, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_38;
            }
            v15 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_158;
            }
            v66 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v61[1] = v66;
            v61[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_38;
            }
            v70 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_208;
            }
            v72 = NativeSupport.raw(a1, 3, Object.class, 0, v61);
            v72[0] = v47;
            v72[1] = "\u00c4";
            v72[2] = v70;
            if (InternalUtil.class == 0) {
                // goto LABEL_38;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_38;
            }
            v240 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_38;
            }
            v240 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
            v78 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 19629, v78);
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 3, Object.class, 0);
        v22[0] = v18;
        if (Long.class == 0) {
            // goto LABEL_38;
        }
        if (Long.class == 0) {
            // goto LABEL_38;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_38;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_38;
        }
        v29 = Long.valueOf();
        v22[2] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_38;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_38;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_38;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_38;
        }
        v33 = InternalUtil.invokeSpread();
        v35 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_33:
            v37 = NativeSupport.raw(a1);
            // goto LABEL_159;
        }
        v79 = NativeSupport.raw(a1);
        v57 = env;
        if (v79 != 0) {
            // goto LABEL_71;
        }
        if ((NativeSupport.raw(a1, arg0)) <= 1) {
            // goto LABEL_40;
        }
        v15 = env;
        if (Pg.class == 0) {
            // goto LABEL_158;
        }
        if ((NativeSupport.raw(a1, arg0[1], Pg.class)) != 0) {
            if (((int)(NativeSupport.raw(19632, v240))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_38;
                }
                if (lookup == 0) {
                    // goto LABEL_38;
                }
                v111 = Object.lookup();
                // goto LABEL_38;
                v21 = env;
                if (Class.class == 0) {
                    // goto LABEL_208;
                }
                v113 = NativeSupport.raw(a1, 3, Class.class, 0);
                v21 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_208;
                }
                NativeSupport.raw(a1, v113, 0, MethodHandles.Lookup.class);
                v21 = env;
                if (String.class == 0) {
                    // goto LABEL_208;
                }
                NativeSupport.raw(a1, v113, 1, String.class);
                v21 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_208;
                }
                NativeSupport.raw(a1, v113, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_38;
                }
                v119 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_38;
                }
                // goto LABEL_38;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_38;
                }
                v57 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_71;
                }
                v234 = NativeSupport.raw(a1, "a");
                v111.findStatic();
                // goto LABEL_38;
                v21 = env;
                if (Class.class == 0) {
                    // goto LABEL_208;
                }
                v124 = NativeSupport.raw(a1, 3, Class.class, 0, v234, v119, MethodHandles.Lookup.class, v240);
                v21 = env;
                if (Object.class == 0) {
                    // goto LABEL_208;
                }
                NativeSupport.raw(a1, v124, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_38;
                }
                v15 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_158;
                }
                v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v124[1] = v129;
                v124[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_38;
                }
                v133 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_38;
                }
                v21 = env;
                if (Object.class == 0) {
                    // goto LABEL_208;
                }
                v135 = NativeSupport.raw(a1, 3, Object.class, 0, v124);
                v135[0] = v111;
                v135[1] = "\u00c4";
                v135[2] = v133;
                if (InternalUtil.class == 0) {
                    // goto LABEL_38;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_38;
                }
                v240 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_38;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_38;
                }
                v240 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_38;
                }
                v141 = NewGlobalRef(v240);
                v240 = sub_46EF4360ED20(a1, 19632, v141);
            }
            v21 = env;
            v83 = NativeSupport.raw(a1, 3, Object.class, 0, v22);
            v83[0] = arg0[1];
            if (Long.class == 0) {
                // goto LABEL_38;
            }
            if (Long.class == 0) {
                // goto LABEL_38;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_38;
            }
            v89 = Long.valueOf();
            v83[1] = v89;
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
            v90 = Long.valueOf();
            v83[2] = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_38;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_38;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_38;
            }
            v94 = InternalUtil.invokeSpread();
            v35 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_33;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_38;
            }
            if (((int)(NativeSupport.raw(19635, v240))) != 0) {
                // label LABEL_89:
                v21 = env;
                v98 = NativeSupport.raw(a1, 4, Object.class, 0, v83);
                v98[0] = v33;
                v98[1] = v94;
                v104 = Long.valueOf();
                v98[2] = v104;
                v105 = Long.valueOf();
                v98[3] = v105;
                InternalUtil.invokeSpread();
                v35 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_33;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return false;
                }
                // goto LABEL_38;
                // goto LABEL_208;
            }
            if (Object.class == 0) {
                // goto LABEL_38;
            }
            if (lookup == 0) {
                // goto LABEL_38;
            }
            v143 = Object.lookup();
            // goto LABEL_38;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_208;
            }
            v145 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, v145, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, v145, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_38;
            }
            v151 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
            // goto LABEL_38;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_38;
            }
            v57 = env;
            v236 = NativeSupport.raw(a1, "a");
            v241 = v143.findStatic();
            // goto LABEL_38;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_208;
            }
            v156 = NativeSupport.raw(a1, 4, Class.class, 0, v236, v151, MethodHandles.Lookup.class);
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, v156, 0, Object.class);
            v156[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_38;
            }
            v15 = env;
            v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v156[2] = v163;
            v156[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_38;
            }
            v166 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_208;
            }
            v168 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
            v168[0] = v143;
            v168[1] = "\u00c4";
            v168[2] = v166;
            if (InternalUtil.class == 0) {
                // goto LABEL_38;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_38;
            }
            v240 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_38;
            }
            v240 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_38;
            }
            v174 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 19635, v174);
            // goto LABEL_89;
            // label LABEL_158:
            v37 = NativeSupport.raw(a1);
            // goto LABEL_159;
            // label LABEL_71:
            v37 = NativeSupport.raw(a1);
            // goto LABEL_159;
            // goto LABEL_208;
        }
        // label LABEL_101:
        // label LABEL_40:
        v15 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_38;
        // goto LABEL_158;
        // label LABEL_208:
        v37 = NativeSupport.raw(a1);
        // label LABEL_159:
        v177 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_178;
        }
        if ((NativeSupport.raw(a1, v37, Pl.class)) == 0) {
            // label LABEL_178:
            v191 = env;
            // goto LABEL_179;
        }
        if (((int)(NativeSupport.raw(19637, v240))) == 0) {
            v196 = Object.lookup();
            return false;
            v198 = new Class[3];
            v198[0] = MethodHandles.Lookup.class;
            v198[1] = String.class;
            v198[2] = MethodType.class;
            v205 = MethodType.methodType();
            return false;
            v196.findStatic();
            return false;
            v210 = new Class[3];
            v213 = env;
            NativeSupport.raw(a1, v210, 0, Object.class);
            v210[1] = Long.TYPE;
            v210[2] = Long.TYPE;
            v221 = MethodType.methodType();
            v223 = new Object[3];
            v223[0] = v196;
            v223[1] = "\u00f1";
            v223[2] = v221;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v229 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 19637, v229);
        }
        v179 = new Object[3];
        v179[0] = v37;
        v185 = Long.valueOf();
        v179[1] = v185;
        v186 = Long.valueOf();
        v179[2] = v186;
        v190 = InternalUtil.invokeSpread();
        if (v190 != 0) {
            v191 = env;
            // label LABEL_179:
            NativeSupport.raw(a1, v190);
            return false;
        }
        // goto LABEL_173;
    }

    // native EA: 0x46ef404dc280  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean M(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v37;
            long v38;
            long v42;
            int v46;
            long v54;
            long v56;
            long v63;
            long v68;
            long v81;
            long v83;
            long v89;
            long v91;
            long v95;
            long v100;
            long v101;
            long v105;
            int v106;
            int v108;
            long v117;
            long v119;
            long v120;
            long v127;
            long v129;
            long v135;
            long v137;
            long v138;
            long v139;
            long v144;
            long v147;
            long v149;
            long v155;
            long v157;
            long v158;
            long v164;
            long v165;
            long v169;
            long v177;
            long v178;
            long v184;
            long v185;
            long v193;
            long v195;
            long v202;
            long v206;
            long v214;
            long v216;
            long v222;
            long v225;
            long v227;
            long v233;
            long v238;
            long v241;
            long v250;
            long v252;
            long v258;
            long v259;
            long v260;
            long v262;
            byte v264;
            long v265;
            long v269;
            long v270;
            long v276;
            long v277;
            long v281;
            long v283;
            long v284;
            long v288;
            long v291;
            long v295;
            long v297;
            long v303;
            long v304;
            long v309;
            long v311;
            long v314;
            long v316;
            long v322;
            long v324;
            long v326;
            long v327;
            long v333;
            long v334;
            long v338;
            long v340;
            long v341;
            long v344;
            long v347;
            long v348;
            long v352;
            long v354;
            long v360;
            long v361;
            long v366;
            long v368;
            long v371;
            long v373;
            long v379;
            long v380;
            long v382;
            long v383;
            long v387;
            long v388;
            long v391;
            long v396;
            long v397;
            long v401;
            long v403;
            long v405;
            long v412;
            long v417;
            long v426;
            long v428;
            long v434;
            long v436;
            long v439;
            long v441;
            long v443;
            long v445;
            long v446;
            long v452;
            long v453;
            long v457;
            long v459;
            long v460;
            long v462;
            long v469;
            long v471;
            long v477;
            long v478;
            long v483;
            long v485;
            long v488;
            long v490;
            long v496;
            long v499;
            long v500;
            long v506;
            long v507;
            long v513;
            long v514;
            long v516;
            long v519;
            long v523;
            long v525;
            long v531;
            long v532;
            long v537;
            long v539;
            long v542;
            long v544;
            long v550;
            long v553;
            long v558;
            long v559;
            long v563;
            long v566;
            long v568;
            long v575;
            long v580;
            long v589;
            long v591;
            long v597;
            long v599;
            long v601;
            long v603;
            long v605;
            long v607;
            long v615;
            long v617;
            long v620;
            long v622;
            long v627;
            long v628;
            Object[] v629 = new Object[5];
            long v630;
            long v632;
            long v646;
            long v647;

        if (arg0 == 0) {
            // goto LABEL_533;
        }
        if (arg0.length <= 0) {
            // goto LABEL_534;
        }
        if (Long.class == 0) {
            // goto LABEL_536;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_179:
            // goto LABEL_534;
        }
        if (Long.class == 0) {
            // goto LABEL_536;
        }
        if (self.longValue == 0) {
            // goto LABEL_536;
        }
        if (arg0[0] == 0) {
            // goto LABEL_533;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        v11 = arg0[0].longValue();
        if (t4.class == 0) {
            // goto LABEL_536;
        }
        if (t4.a == 0) {
            // goto LABEL_536;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        v15 = t4.a ^ v11;
        if (((int)(NativeSupport.raw(19640, v627))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_536;
            }
            if (lookup == 0) {
                // goto LABEL_536;
            }
            v193 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            // goto LABEL_536;
            if (Class.class == 0) {
                // goto LABEL_536;
            }
            v195 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_536;
            }
            v195[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_536;
            }
            v195[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_536;
            }
            v195[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_536;
            }
            v202 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_536;
            }
            if (self.findStatic == 0) {
                // goto LABEL_536;
            }
            v632 = v193.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            // goto LABEL_536;
            if (Class.class == 0) {
                // goto LABEL_536;
            }
            v206 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_536;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_536;
            }
            v206[0] = Long.TYPE;
            v206[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_536;
            }
            v214 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (Object.class == 0) {
                // goto LABEL_536;
            }
            v216 = new Object[3];
            v216[0] = v193;
            v216[1] = "\u00f1";
            v216[2] = v214;
            if (InternalUtil.class == 0) {
                // goto LABEL_536;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_536;
            }
            v627 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_536;
            }
            v627 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            v222 = NewGlobalRef(v627);
            v627 = sub_46EF4360ED20(a1, 19640, v222);
        }
        if (Object.class == 0) {
            // goto LABEL_536;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_536;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_536;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_536;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_536;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_536;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
        }
        if (t4.class == 0) {
            // goto LABEL_536;
        }
        if (self.W == 0) {
            // goto LABEL_536;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        if (Supplier.class == 0) {
            // goto LABEL_536;
        }
        if (self.get == 0) {
            // goto LABEL_536;
        }
        if (self.W == 0) {
            // goto LABEL_533;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        if (CEs.class == 0) {
            // goto LABEL_536;
        }
        if ((self.W.get() instanceof CEs) == 0) {
            // goto LABEL_179;
        }
        if (((int)(NativeSupport.raw(19641, v627))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_536;
            }
            if (lookup == 0) {
                // goto LABEL_536;
            }
            v225 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            // goto LABEL_536;
            if (Class.class == 0) {
                // goto LABEL_536;
            }
            v227 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_536;
            }
            v227[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_536;
            }
            v227[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_536;
            }
            v227[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_536;
            }
            v233 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            // goto LABEL_536;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_536;
            }
            if (self.findStatic == 0) {
                // goto LABEL_536;
            }
            v225.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            // goto LABEL_536;
            if (Class.class == 0) {
                // goto LABEL_536;
            }
            v238 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_536;
            }
            v241 = env;
            NativeSupport.raw(a1, v238, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_536;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_536;
            }
            v238[1] = Long.TYPE;
            v238[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_536;
            }
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (Object.class == 0) {
                // goto LABEL_536;
            }
            v252 = new Object[3];
            v252[0] = v225;
            v252[1] = "\u00c4";
            v252[2] = v250;
            if (InternalUtil.class == 0) {
                // goto LABEL_536;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_536;
            }
            v627 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_536;
            }
            v627 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            v258 = NewGlobalRef(v627);
            v627 = sub_46EF4360ED20(a1, 19641, v258);
        }
        if (Object.class == 0) {
            // goto LABEL_536;
        }
        v32 = new Object[3];
        v32[0] = self.W.get();
        if (Long.class == 0) {
            // goto LABEL_536;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_536;
        }
        v37 = Long.valueOf();
        v32[1] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        v38 = Long.valueOf();
        v32[2] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_536;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_536;
        }
        v42 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        v628 = 0;
        if (t4.class == 0) {
            // goto LABEL_536;
        }
        v646 = v15 ^ 0x1AD96038BD2A;
        v647 = v15 ^ 0x78C38491ADFD;
        v46 = -(v15 != 0);
        if (v15 > 0) {
        }
        while (1) {
            v632 = 0;
            if (t4.b == 0) {
                // goto LABEL_536;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (((int)v628) >= ((int)t4.b)) {
                // goto LABEL_238;
            }
            if (((int)(NativeSupport.raw(19643, v627))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_536;
                }
                if (lookup == 0) {
                    // goto LABEL_536;
                }
                v54 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                // goto LABEL_536;
                if (Class.class == 0) {
                    // goto LABEL_536;
                }
                v56 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_536;
                }
                v56[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_536;
                }
                v56[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_536;
                }
                v56[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_536;
                }
                v63 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_536;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_536;
                }
                v54.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                // goto LABEL_536;
                if (Class.class == 0) {
                    // goto LABEL_536;
                }
                v68 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_536;
                }
                v68[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_536;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_536;
                }
                v68[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_536;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_536;
                }
                v68[2] = Long.TYPE;
                v68[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_536;
                }
                v81 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                if (Object.class == 0) {
                    // goto LABEL_536;
                }
                v83 = new Object[3];
                v83[0] = v54;
                v83[1] = "\u00c4";
                v83[2] = v81;
                if (InternalUtil.class == 0) {
                    // goto LABEL_536;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_536;
                }
                v627 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_536;
                }
                v627 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_536;
                }
                v89 = NewGlobalRef(v627);
                v627 = sub_46EF4360ED20(a1, 19643, v89);
            }
            if (Object.class == 0) {
                // goto LABEL_536;
            }
            v91 = new Object[4];
            v91[0] = v42;
            if (Integer.class == 0) {
                // goto LABEL_536;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_536;
            }
            v95 = Integer.valueOf();
            v91[1] = v95;
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (Long.class == 0) {
                // goto LABEL_536;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_536;
            }
            v100 = Long.valueOf();
            v91[2] = v100;
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            v101 = Long.valueOf();
            v91[3] = v101;
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_536;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_536;
            }
            v105 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (v15 > 0) {
                break;
            }
            // label LABEL_96:
            if (v27 != 0) {
                // label LABEL_238:
                v628 = 0;
                if (0 == 0) {
                    return false;
                }
                // goto LABEL_239;
            }
            if (0 >= 0xFF) {
            } else {
                v108 = 0 + 1;
            }
            v628 = v632;
            if (t4.class == 0) {
                // goto LABEL_536;
            }
        }
        if (v27 != 0) {
            // label LABEL_94:
            // goto LABEL_96;
        }
        if (((int)(NativeSupport.raw(19644, v627))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            if (lookup == 0) {
                // goto LABEL_240;
            }
            v117 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_244;
            }
            v119 = env;
            v120 = NativeSupport.raw(a1, 3, Class.class, 0);
            v119 = env;
            NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
            v119 = env;
            NativeSupport.raw(a1, v120, 1, String.class);
            v119 = env;
            NativeSupport.raw(a1, v120, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_244;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_244;
            }
            // goto LABEL_244;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_244;
            }
            v129 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "a");
                v117.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_244;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_244;
                }
                v135 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_273;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v137 = env;
                NativeSupport.raw(a1, v138, 0, v139);
                if (Long.class == 0) {
                    // goto LABEL_244;
                }
                v135 = env;
                if (Long.TYPE != 0) {
                    v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v138[1] = v144;
                    v138[2] = Long.TYPE;
                    v147 = MethodType.methodType();
                    v137 = env;
                    if (Object.class == 0) {
                        // goto LABEL_268;
                    }
                    v149 = NativeSupport.raw(a1, 3, Object.class, 0, v138, v127);
                    v149[0] = v117;
                    v149[1] = "\u00c4";
                    v149[2] = v147;
                    v627 = InternalUtil.invokeMethodHandle();
                    v627 = InternalUtil.spreadOf();
                    v155 = NewGlobalRef(v627);
                    v627 = sub_46EF4360ED20(a1, 19644, v155);
                    // goto LABEL_132;
                    // label LABEL_244:
                    v265 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_273:
                    v265 = NativeSupport.raw(a1);
                }
            } else {
                v265 = NativeSupport.raw(a1);
            }
            v262 = env;
            if ((NativeSupport.raw(a1, v265, Pl.class)) == 0) {
                if ((v265 instanceof Pl) == 0) {
                    // goto LABEL_540;
                }
                // goto LABEL_303;
            }
            // goto LABEL_247;
            // goto LABEL_359;
            v259 = NativeSupport.raw(a1);
            v262 = env;
            if ((NativeSupport.raw(a1, v259, Pl.class)) == 0) {
                v264 = v259 instanceof Pl;
                // label LABEL_302:
                if (v264 == 0) {
                    // goto LABEL_540;
                }
                // label LABEL_303:
                // label LABEL_304:
                if (((int)(NativeSupport.raw(19653, v627))) != 0) {
                    // goto LABEL_305;
                }
                if (Object.class == 0) {
                    // goto LABEL_424;
                }
                if (lookup == 0) {
                    // goto LABEL_424;
                }
                v340 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                // label LABEL_424:
                v380 = NativeSupport.exceptionOccurred();
                // goto LABEL_425;
                v326 = env;
                if (Class.class == 0) {
                    // goto LABEL_350;
                }
                v344 = NativeSupport.raw(a1, 3, Class.class, 0);
                v326 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_350;
                }
                NativeSupport.raw(a1, v344, 0, MethodHandles.Lookup.class);
                v347 = env;
                v341 = NativeSupport.raw(a1);
                // goto LABEL_322;
                NativeSupport.raw(a1, v344, 2, v348);
                if (methodType == 0) {
                    // goto LABEL_321;
                }
                v352 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                // goto LABEL_321;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_321;
                }
                v354 = env;
                if (self.findStatic == 0) {
                    v341 = NativeSupport.raw(a1);
                    // goto LABEL_322;
                }
                v617 = NativeSupport.raw(a1, "a");
                v630 = v340.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_321:
                    v341 = NativeSupport.exceptionOccurred();
                    // label LABEL_322:
                    v324 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_380;
                    }
                    if ((NativeSupport.raw(a1, v341, Pl.class)) == 0) {
                        // goto LABEL_540;
                    }
                    // label LABEL_427:
                    // goto LABEL_428;
                }
                if (Pl.class == 0) {
                    // goto LABEL_590;
                }
                v360 = env;
                v361 = NativeSupport.raw(a1, 3, Class.class, 0, v617, v352, MethodHandles.Lookup.class);
                v360 = env;
                NativeSupport.raw(a1, v361, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_349;
                }
                v366 = env;
                if (Long.TYPE == 0) {
                    v379 = NativeSupport.raw(a1);
                    // goto LABEL_573;
                }
                v368 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v361[1] = v368;
                v361[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_349;
                }
                v371 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_349;
                }
                v360 = env;
                v373 = NativeSupport.raw(a1, 3, Object.class, 0, v361);
                v373[0] = v340;
                v373[1] = "\u00f1";
                v373[2] = v371;
                v627 = InternalUtil.invokeMethodHandle();
                v627 = InternalUtil.spreadOf();
                v599 = NewGlobalRef(v627);
                v627 = sub_46EF4360ED20(a1, 19653, v599);
                // label LABEL_305:
                v326 = env;
                v327 = NativeSupport.raw(a1, 3, Object.class, 0);
                v327[0] = v341;
                v333 = Long.valueOf();
                v327[1] = v333;
                v334 = Long.valueOf();
                v327[2] = v334;
                v338 = InternalUtil.invokeSpread();
                if (v338 != 0) {
                    Throw();
                } else {
                    v441 = env;
                    if (NullPointerException.class == 0) {
                        v380 = NativeSupport.raw(a1);
                        // goto LABEL_425;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_424;
                // label LABEL_350:
                v380 = NativeSupport.raw(a1);
                // label LABEL_425:
                v443 = env;
                if (Pl.class == 0) {
                    // goto LABEL_539;
                }
                if ((NativeSupport.raw(a1, v380, Pl.class)) == 0) {
                    // goto LABEL_540;
                }
                // goto LABEL_427;
                // label LABEL_349:
                v379 = NativeSupport.exceptionOccurred();
                // label LABEL_573:
                if ((v379 instanceof Pl) == 0) {
                    // goto LABEL_595;
                }
                // label LABEL_428:
                if (((int)(NativeSupport.raw(19655, v627))) != 0) {
                    // goto LABEL_429;
                }
                if (Object.class == 0) {
                    // goto LABEL_445;
                }
                if (lookup == 0) {
                    // goto LABEL_445;
                }
                v459 = Object.lookup();
                // goto LABEL_445;
                v445 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v462 = NativeSupport.raw(a1, 3, Class.class, 0);
                v445 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v462, 0, MethodHandles.Lookup.class);
                v445 = env;
                if (String.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v462, 1, String.class);
                v445 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v462, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_445;
                }
                v469 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_445;
                }
                // goto LABEL_445;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_445;
                }
                v471 = env;
                if (self.findStatic == 0) {
                    v460 = NativeSupport.raw(a1);
                    // goto LABEL_472;
                }
                v620 = NativeSupport.raw(a1, "a");
                v459.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_445;
                }
                v477 = env;
                v478 = NativeSupport.raw(a1, 3, Class.class, 0, v620, v469, MethodHandles.Lookup.class);
                v477 = env;
                NativeSupport.raw(a1, v478, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_470;
                }
                v483 = env;
                if (Long.TYPE == 0) {
                    v496 = NativeSupport.raw(a1);
                    // label LABEL_584:
                    if ((v496 instanceof Pl) != 0) {
                        // goto LABEL_475;
                    }
                    // goto LABEL_595;
                }
                v485 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v478[1] = v485;
                v478[2] = Long.TYPE;
                // label LABEL_470:
                // goto LABEL_584;
                v477 = env;
                v490 = NativeSupport.raw(a1, 3, Object.class, 0, v478);
                v490[0] = v459;
                v490[1] = "\u00f1";
                v490[2] = v488;
                v627 = InternalUtil.invokeMethodHandle();
                v627 = InternalUtil.spreadOf();
                v603 = NewGlobalRef(v627);
                v627 = sub_46EF4360ED20(a1, 19655, v603);
                // label LABEL_429:
                v445 = env;
                v446 = NativeSupport.raw(a1, 3, Object.class, 0);
                v446[0] = v496;
                if (Long.class == 0) {
                    // goto LABEL_445;
                }
                if (Long.class == 0) {
                    // goto LABEL_445;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_445;
                }
                v452 = Long.valueOf();
                v446[1] = v452;
                if (NativeSupport.hasException()) {
                    // goto LABEL_445;
                }
                v453 = Long.valueOf();
                v446[2] = v453;
                if (NativeSupport.hasException()) {
                    // goto LABEL_445;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_445;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_445;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_445;
                }
                v457 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_445;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_445;
                }
                if (v457 != 0) {
                    Throw();
                    // label LABEL_445:
                    v460 = NativeSupport.exceptionOccurred();
                    // goto LABEL_472;
                }
                v601 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_445;
                v460 = NativeSupport.raw(a1);
                // label LABEL_472:
                v443 = env;
                if ((NativeSupport.raw(a1, v460, Pl.class)) == 0) {
                    // goto LABEL_540;
                }
                // goto LABEL_474;
                // goto LABEL_539;
                // label LABEL_471:
                v460 = NativeSupport.raw(a1);
                // goto LABEL_472;
                // goto LABEL_470;
                v496 = NativeSupport.raw(a1);
                // goto LABEL_584;
                // label LABEL_590:
                v260 = NativeSupport.exceptionOccurred();
                // goto LABEL_360;
                v379 = NativeSupport.raw(a1);
                // goto LABEL_573;
            }
            // label LABEL_247:
            if (((int)(NativeSupport.raw(19648, v627))) != 0) {
                // goto LABEL_248;
            }
            // label LABEL_264:
            v284 = NativeSupport.exceptionOccurred();
            // label LABEL_300:
            v324 = env;
            if (Pl.class == 0) {
                // goto LABEL_380;
            }
            v264 = NativeSupport.raw(a1, v284, Pl.class);
            // goto LABEL_302;
            v269 = env;
            if (Class.class == 0) {
                // goto LABEL_299;
            }
            v288 = NativeSupport.raw(a1, 3, Class.class, 0);
            v269 = env;
            // label LABEL_299:
            v284 = NativeSupport.raw(a1);
            // goto LABEL_300;
            NativeSupport.raw(a1, v288, 2, v291);
            if (methodType == 0) {
                // goto LABEL_264;
            }
            v295 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_264;
            }
            // goto LABEL_264;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_264;
            }
            v297 = env;
            if (self.findStatic == 0) {
                v284 = NativeSupport.raw(a1);
                // goto LABEL_300;
            }
            v615 = NativeSupport.raw(a1, "a");
            v283.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_264;
            }
            if (Pl.class == 0) {
                // goto LABEL_590;
            }
            v303 = env;
            v304 = NativeSupport.raw(a1, 3, Class.class, 0, v615, v295, MethodHandles.Lookup.class);
            v303 = env;
            NativeSupport.raw(a1, v304, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_298;
            }
            v309 = env;
            if (Long.TYPE == 0) {
                v322 = NativeSupport.raw(a1);
                // goto LABEL_419;
            }
            v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v304[1] = v311;
            v304[2] = Long.TYPE;
            // label LABEL_298:
            // label LABEL_419:
            if ((v322 instanceof Pl) == 0) {
                // goto LABEL_595;
            }
            // goto LABEL_304;
            v303 = env;
            v316 = NativeSupport.raw(a1, 3, Object.class, 0, v304);
            v316[0] = v283;
            v316[1] = "\u00f1";
            v316[2] = v314;
            v627 = InternalUtil.invokeMethodHandle();
            v627 = InternalUtil.spreadOf();
            v439 = NewGlobalRef(v627);
            v627 = sub_46EF4360ED20(a1, 19648, v439);
            // label LABEL_248:
            v269 = env;
            v270 = NativeSupport.raw(a1, 3, Object.class, 0);
            v270[0] = v322;
            v276 = Long.valueOf();
            v270[1] = v276;
            v277 = Long.valueOf();
            v270[2] = v277;
            v281 = InternalUtil.invokeSpread();
            if (v281 != 0) {
                Throw();
            } else {
                v436 = env;
                if (NullPointerException.class == 0) {
                    v284 = NativeSupport.raw(a1);
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_264;
            // goto LABEL_299;
            // goto LABEL_298;
            v322 = NativeSupport.raw(a1);
            // goto LABEL_419;
            // label LABEL_359:
            NativeSupport.raw(a1);
            // label LABEL_360:
            // goto LABEL_540;
        }
        // label LABEL_132:
        v157 = env;
        if (Object.class == 0) {
            v260 = NativeSupport.raw(a1);
            v262 = env;
            if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                if ((v260 instanceof Pl) == 0) {
                    // goto LABEL_540;
                }
                // goto LABEL_303;
            }
            // goto LABEL_247;
            // goto LABEL_359;
        }
        v158 = NativeSupport.raw(a1, 3, Object.class, 0, v91);
        v158[0] = v281;
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_240;
        }
        v164 = Long.valueOf();
        v158[1] = v164;
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        v165 = Long.valueOf();
        v158[2] = v165;
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_240;
        }
        v169 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (Boolean.class == 0) {
            // goto LABEL_240;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_240;
        }
        v628 = (int)(v169.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (((int)v628) != 0) {
            // label LABEL_146:
            v106 = v632 + 1;
            // goto LABEL_94;
        }
        if (Object.class == 0) {
            // goto LABEL_354;
        }
        // goto LABEL_354;
        if (v105 == 0) {
            // goto LABEL_352;
        }
        v105[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_354;
        }
        if (Long.class == 0) {
            // goto LABEL_354;
        }
        if (Long.class == 0) {
            // goto LABEL_354;
        }
        v177 = env;
        if (Long.valueOf == 0) {
            v383 = NativeSupport.raw(a1);
            // goto LABEL_355;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_354;
        }
        v178 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        v647[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_354;
        }
        if (t4.class == 0) {
            // goto LABEL_354;
        }
        if (self.B == 0) {
            // goto LABEL_354;
        }
        v628 = self.B(v647);
        if (NativeSupport.hasException()) {
            // goto LABEL_354;
        }
        if (((int)v628) == 0) {
            if (Object.class == 0) {
                // goto LABEL_365;
            }
            // goto LABEL_365;
            if (Long.class == 0) {
                // goto LABEL_365;
            }
            if (Long.class == 0) {
                // goto LABEL_365;
            }
            v184 = env;
            if (Long.valueOf == 0) {
                v388 = NativeSupport.raw(a1);
                // goto LABEL_366;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            v185 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v646[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            if (v105 == 0) {
                // goto LABEL_363;
            }
            v105[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            if (t4.class == 0) {
                // goto LABEL_365;
            }
            if (self.C == 0) {
                // goto LABEL_365;
            }
            if (self == 0) {
                // label LABEL_363:
                v387 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_365:
                    v388 = NativeSupport.exceptionOccurred();
                } else {
                    v388 = NativeSupport.raw(a1);
                }
                // label LABEL_366:
                v324 = env;
                if ((NativeSupport.raw(a1, v388, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(19665, v627))) != 0) {
                        // label LABEL_369:
                        v391 = new Object[3];
                        v391[0] = v388;
                        v396 = Long.valueOf();
                        v391[1] = v396;
                        v397 = Long.valueOf();
                        v391[2] = v397;
                        v401 = InternalUtil.invokeSpread();
                        if (v401 != 0) {
                            // goto LABEL_379;
                        }
                        // label LABEL_535:
                    } else {
                        v403 = Object.lookup();
                        v405 = new Class[3];
                        v405[0] = MethodHandles.Lookup.class;
                        v405[1] = String.class;
                        v405[2] = MethodType.class;
                        v412 = MethodType.methodType();
                        v403.findStatic();
                        v417 = new Class[3];
                        v417[0] = Object.class;
                        v417[1] = Long.TYPE;
                        v417[2] = Long.TYPE;
                        v426 = MethodType.methodType();
                        v428 = new Object[3];
                        v428[0] = v403;
                        v428[1] = "\u00f1";
                        v428[2] = v426;
                        v627 = InternalUtil.invokeMethodHandle();
                        v627 = InternalUtil.spreadOf();
                        v434 = NewGlobalRef(v627);
                        v627 = sub_46EF4360ED20(a1, 19665, v434);
                        // goto LABEL_369;
                    }
                    // goto LABEL_536;
                }
                // label LABEL_540:
                Throw(v388);
                // goto LABEL_536;
                // label LABEL_380:
                NativeSupport.raw(a1);
                // goto LABEL_540;
            }
            v628 = v401.C(0x3DB5800001831C90);
            if (NativeSupport.hasException()) {
                // goto LABEL_365;
            }
            if (((int)v628) != 0) {
                v628 = 1;
                if (0 == 0) {
                    return false;
                }
                // label LABEL_239:
                PopLocalFrame(0);
                return false;
            }
        }
        // goto LABEL_146;
        // label LABEL_352:
        v382 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_354:
            v383 = NativeSupport.exceptionOccurred();
        } else {
            v383 = NativeSupport.raw(a1);
        }
        // label LABEL_355:
        v262 = env;
        if (Pl.class == 0) {
            // goto LABEL_359;
        }
        if ((NativeSupport.raw(a1, v383, Pl.class)) == 0) {
            if ((v383 instanceof Pl) == 0) {
                // goto LABEL_540;
            }
            // goto LABEL_521;
        }
        // label LABEL_474:
        // label LABEL_475:
        if (((int)(NativeSupport.raw(19659, v627))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_492;
            }
            if (lookup == 0) {
                // goto LABEL_492;
            }
            v513 = Object.lookup();
            // goto LABEL_492;
            v499 = env;
            if (Class.class == 0) {
                // goto LABEL_518;
            }
            v516 = NativeSupport.raw(a1, 3, Class.class, 0);
            v499 = env;
            // label LABEL_518:
            v514 = NativeSupport.raw(a1);
            // goto LABEL_519;
            NativeSupport.raw(a1, v516, 2, v519);
            if (methodType == 0) {
                // goto LABEL_492;
            }
            v523 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            // goto LABEL_492;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_492;
            }
            v525 = env;
            if (self.findStatic == 0) {
                v514 = NativeSupport.raw(a1);
                // goto LABEL_519;
            }
            v622 = NativeSupport.raw(a1, "a");
            v513.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            v531 = env;
            v532 = NativeSupport.raw(a1, 3, Class.class, 0, v622, v523, MethodHandles.Lookup.class);
            v531 = env;
            NativeSupport.raw(a1, v532, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_517;
            }
            v537 = env;
            if (Long.TYPE == 0) {
                v550 = NativeSupport.raw(a1);
                // goto LABEL_593;
            }
            v539 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v532[1] = v539;
            v532[2] = Long.TYPE;
            // label LABEL_517:
            // goto LABEL_593;
            v531 = env;
            v544 = NativeSupport.raw(a1, 3, Object.class, 0, v532);
            v544[0] = v513;
            v544[1] = "\u00f1";
            v544[2] = v542;
            v627 = InternalUtil.invokeMethodHandle();
            v627 = InternalUtil.spreadOf();
            v607 = NewGlobalRef(v627);
            v627 = sub_46EF4360ED20(a1, 19659, v607);
            // goto LABEL_476;
            // goto LABEL_517;
            v550 = NativeSupport.raw(a1);
            // label LABEL_593:
            if ((v550 instanceof Pl) != 0) {
                // goto LABEL_522;
            }
            // label LABEL_595:
            Throw(v550);
            // goto LABEL_536;
            // goto LABEL_590;
        }
        // label LABEL_476:
        v499 = env;
        if (Object.class == 0) {
            // goto LABEL_518;
        }
        v500 = NativeSupport.raw(a1, 3, Object.class, 0);
        v500[0] = v550;
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_492;
        }
        v506 = Long.valueOf();
        v500[1] = v506;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v507 = Long.valueOf();
        v500[2] = v507;
        // label LABEL_492:
        v514 = NativeSupport.exceptionOccurred();
        // goto LABEL_519;
        if (v550 != 0) {
            Throw();
            // goto LABEL_492;
        }
        v605 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_492;
        v514 = NativeSupport.raw(a1);
        // label LABEL_519:
        v443 = env;
        if (Pl.class == 0) {
            // label LABEL_539:
            NativeSupport.raw(a1);
            // goto LABEL_540;
        }
        if ((NativeSupport.raw(a1, v514, Pl.class)) == 0) {
            // goto LABEL_540;
        }
        // label LABEL_521:
        // label LABEL_522:
        if (((int)(NativeSupport.raw(19662, v627))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_536;
            }
            if (lookup == 0) {
                // goto LABEL_536;
            }
            v566 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            // goto LABEL_536;
            if (Class.class == 0) {
                // goto LABEL_536;
            }
            v568 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_536;
            }
            v568[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_536;
            }
            v568[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_536;
            }
            v568[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_536;
            }
            v575 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            // goto LABEL_536;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_536;
            }
            if (self.findStatic == 0) {
                // goto LABEL_536;
            }
            v566.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            // goto LABEL_536;
            if (Class.class == 0) {
                // goto LABEL_536;
            }
            v580 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_536;
            }
            v580[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_536;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_536;
            }
            v580[1] = Long.TYPE;
            v580[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_536;
            }
            v589 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (Object.class == 0) {
                // goto LABEL_536;
            }
            v591 = new Object[3];
            v591[0] = v566;
            v591[1] = "\u00f1";
            v591[2] = v589;
            if (InternalUtil.class == 0) {
                // goto LABEL_536;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_536;
            }
            v627 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_536;
            }
            v627 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            v597 = NewGlobalRef(v627);
            v627 = sub_46EF4360ED20(a1, 19662, v597);
        }
        v553 = new Object[3];
        v553[0] = v514;
        v558 = Long.valueOf();
        v553[1] = v558;
        v559 = Long.valueOf();
        v553[2] = v559;
        v563 = InternalUtil.invokeSpread();
        if (v563 != 0) {
            // label LABEL_379:
            Throw();
            // goto LABEL_536;
        }
        // label LABEL_533:
        // label LABEL_534:
        // goto LABEL_535;
        // label LABEL_536:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef404e30b0  ((Ljava/util/function/Predicate;)La/C01;)
    // lift confidence: low
    public C01 E(Predicate arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallIntMethodA x1, CallStaticObjectMethodA x3, ExceptionCheck x191, ExceptionClear x21, ExceptionOccurred x44, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x20, NewGlobalRef x17, NewObjectArray x70, NewStringUTF x34, PopLocalFrame x2, SetObjectArrayElement x208, Throw x7, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef404ee3e0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean v(Object[] arg0) {
            byte v13;
            byte v19;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v59;
            long v60;
            long v64;
            long v67;
            long v69;
            long v72;
            long v78;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v100;
            long v101;
            long v103;
            long v110;
            long v114;
            long v117;
            long v121;
            long v124;
            long v127;
            long v129;
            long v135;
            long v137;
            long v139;
            long v142;
            long v145;
            long v153;
            long v161;
            long v164;
            long v166;
            long v172;
            long v175;
            long v177;
            long v178;
            long v184;
            long v185;
            long v189;
            long v191;
            long v192;
            long v194;
            long v201;
            long v203;
            long v209;
            long v210;
            long v215;
            long v217;
            long v220;
            long v221;
            long v225;
            long v226;
            long v232;
            long v233;
            long v237;
            long v239;
            long v240;
            long v242;
            long v249;
            long v251;
            long v257;
            long v258;
            long v263;
            long v265;
            long v268;
            long v269;
            long v272;
            long v277;
            long v278;
            long v282;
            long v283;
            long v286;
            long v288;
            long v295;
            long v300;
            long v309;
            long v311;
            long v317;
            long v319;
            long v321;
            long v323;
            long v329;
            long v333;
            long v339;
            long v343;
            long v345;
            long v346;
            long v352;
            long v354;
            long v358;
            long v362;
            long v364;
            long v367;
            long v369;
            long v375;
            long v377;
            long v383;
            long v384;
            long v388;
            long v390;
            long v392;
            long v398;
            long v406;
            long v413;
            long v416;
            long v418;
            long v424;
            long v426;
            long v432;
            long v433;
            long v437;
            long v439;
            long v441;
            long v448;
            long v449;
            long v451;
            long v454;
            long v459;
            long v460;
            long v461;
            long v463;
            long v464;
            long v465;
            long v467;
            long v468;

        v461 = 0;
        if (arg0 == 0) {
            // goto LABEL_412;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_413;
        }
        if ((arg0[0] instanceof Pg) == 0) {
            // label LABEL_8:
            // goto LABEL_413;
        }
        v461 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v13 = arg0[2] instanceof Integer;
        if (v13 == 0) {
            // goto LABEL_65;
        }
        if (arg0[2] == 0) {
            // goto LABEL_412;
        }
        v460 = arg0[2].intValue();
        v461 = 1;
        if (arg0 == 0) {
            // goto LABEL_412;
        }
        if ((((int)v461) >= arg0.length) || ((v461 & 0x80000000) != 0)) {
            // goto LABEL_6;
        }
        v460 = arg0[v461];
        v19 = v460 instanceof Long;
        if (v19 == 0) {
            // label LABEL_65:
            // goto LABEL_8;
        }
        if (v460 == 0) {
            // goto LABEL_412;
        }
        v460 = v460.longValue();
        v25 = t4.a ^ v460;
        if (((int)(NativeSupport.raw(19672, v463))) == 0) {
            v67 = Object.lookup();
            return false;
            v69 = new Class[3];
            v72 = env;
            NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v78 = MethodType.methodType();
            v465 = v67.findStatic();
            return false;
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v67;
            v92[1] = "\u00f1";
            v92[2] = v90;
            v463 = InternalUtil.invokeMethodHandle();
            v463 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v463);
            v463 = sub_46EF4360ED20(a1, 19672, v98);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(19673, v463))) != 0) {
            // goto LABEL_38;
        }
        if (Object.class == 0) {
            // goto LABEL_95;
        }
        if (lookup == 0) {
            // goto LABEL_95;
        }
        v100 = Object.lookup();
        // goto LABEL_95;
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_149;
        }
        v103 = NativeSupport.raw(a1, 3, Class.class, 0);
        v39 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_149;
        }
        NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
        v39 = env;
        if (String.class == 0) {
            // goto LABEL_149;
        }
        NativeSupport.raw(a1, v103, 1, String.class);
        v39 = env;
        if (MethodType.class == 0) {
            // goto LABEL_149;
        }
        NativeSupport.raw(a1, v103, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_95;
        }
        v110 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (t4.class == 0) {
            // goto LABEL_95;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_95;
        }
        v114 = env;
        if (self.findStatic == 0) {
            // goto LABEL_277;
        }
        v448 = NativeSupport.raw(a1, "a");
        v464 = v100.findStatic();
        // goto LABEL_95;
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_149;
        }
        v117 = NativeSupport.raw(a1, 2, Class.class, 0, v448, v110);
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        v121 = env;
        v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v117[0] = v124;
        v117[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_95;
        }
        v127 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_149;
        }
        v129 = NativeSupport.raw(a1, 3, Object.class, 0, v117);
        v129[0] = v100;
        v129[1] = "K";
        v129[2] = v127;
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_95;
        }
        v463 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_95;
        }
        v463 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v135 = NewGlobalRef(v463);
        v463 = sub_46EF4360ED20(a1, 19673, v135);
        // label LABEL_38:
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_149;
        }
        v40 = NativeSupport.raw(a1, 2, Object.class, 0, v27);
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_95;
        }
        v46 = Long.valueOf();
        v40[0] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v47 = Long.valueOf();
        v40[1] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_95;
        }
        v51 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (((int)(NativeSupport.raw(19676, v463))) != 0) {
            // goto LABEL_50;
        }
        // label LABEL_95:
        v101 = NativeSupport.exceptionOccurred();
        // goto LABEL_150;
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_149;
        }
        v139 = NativeSupport.raw(a1, 3, Class.class, 0);
        v39 = env;
        // label LABEL_149:
        v101 = NativeSupport.raw(a1);
        // goto LABEL_150;
        NativeSupport.raw(a1, v139, 2, v142);
        if (methodType == 0) {
            // goto LABEL_95;
        }
        v145 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        // goto LABEL_95;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_95;
        }
        v114 = env;
        NativeSupport.raw(a1, "a");
        v467 = v137.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (Boolean.class == 0) {
            // goto LABEL_95;
        }
        v121 = env;
        v468 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_149;
        }
        v153 = NativeSupport.raw(a1, 4, Class.class, 0);
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_149;
        }
        NativeSupport.raw(a1, v153, 0, Object.class);
        v153[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        v121 = env;
        v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v153[2] = v161;
        v153[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_95;
        }
        v164 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v39 = env;
        v166 = NativeSupport.raw(a1, 3, Object.class, 0, v153, v145);
        v166[0] = v137;
        v166[1] = "\u00c4";
        v166[2] = v164;
        v463 = InternalUtil.invokeMethodHandle();
        v463 = InternalUtil.spreadOf();
        v172 = NewGlobalRef(v463);
        v463 = sub_46EF4360ED20(a1, 19676, v172);
        // label LABEL_50:
        v39 = env;
        v53 = NativeSupport.raw(a1, 4, Object.class, 0, v40);
        v53[0] = arg0[0];
        v53[1] = v51;
        v59 = Long.valueOf();
        v53[2] = v59;
        v60 = Long.valueOf();
        v53[3] = v60;
        v64 = InternalUtil.invokeSpread();
        v459 = (int)(v64.booleanValue());
        if ((v37 != 0) || (((int)v459) != 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(19683, v463))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_395;
            }
            if (lookup == 0) {
                // goto LABEL_395;
            }
            v343 = Object.lookup();
            // goto LABEL_395;
            v345 = env;
            if (Class.class == 0) {
                // goto LABEL_396;
            }
            v346 = NativeSupport.raw(a1, 3, Class.class, 0);
            v345 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_396;
            }
            NativeSupport.raw(a1, v346, 0, MethodHandles.Lookup.class);
            v345 = env;
            if (String.class == 0) {
                // goto LABEL_396;
            }
            NativeSupport.raw(a1, v346, 1, String.class);
            v345 = env;
            if (MethodType.class == 0) {
                // goto LABEL_396;
            }
            NativeSupport.raw(a1, v346, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_395;
            }
            v352 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_395;
            }
            // goto LABEL_395;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_395;
            }
            v354 = env;
            if (self.findStatic == 0) {
                // goto LABEL_397;
            }
            v454 = NativeSupport.raw(a1, "a");
            v465 = v343.findStatic();
            // goto LABEL_395;
            v345 = env;
            if (Class.class == 0) {
                // goto LABEL_396;
            }
            v358 = NativeSupport.raw(a1, 2, Class.class, 0, v454, v352);
            if (Long.class == 0) {
                // goto LABEL_395;
            }
            v362 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_398;
            }
            v364 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v358[0] = v364;
            v358[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_395;
            }
            v367 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_395;
            }
            v345 = env;
            if (Object.class == 0) {
                // goto LABEL_396;
            }
            v369 = NativeSupport.raw(a1, 3, Object.class, 0, v358);
            v369[0] = v343;
            v369[1] = "K";
            v369[2] = v367;
            if (InternalUtil.class == 0) {
                // goto LABEL_395;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_395;
            }
            v463 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_395;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_395;
            }
            v463 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_395;
            }
            v375 = NewGlobalRef(v463);
            v463 = sub_46EF4360ED20(a1, 19683, v375);
        }
        v345 = env;
        if (Object.class == 0) {
            // goto LABEL_396;
        }
        v377 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_395;
        }
        if (Long.class == 0) {
            // goto LABEL_395;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_395;
        }
        v383 = Long.valueOf();
        v377[0] = v383;
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        v384 = Long.valueOf();
        v377[1] = v384;
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_395;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_395;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_395;
        }
        v388 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        if (((int)(NativeSupport.raw(19688, v463))) != 0) {
            // goto LABEL_382;
        }
        if (Object.class == 0) {
            // goto LABEL_395;
        }
        if (lookup == 0) {
            // goto LABEL_395;
        }
        v390 = Object.lookup();
        // goto LABEL_395;
        v345 = env;
        if (Class.class == 0) {
            // goto LABEL_396;
        }
        v392 = NativeSupport.raw(a1, 3, Class.class, 0);
        v345 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_396;
        }
        NativeSupport.raw(a1, v392, 0, MethodHandles.Lookup.class);
        v345 = env;
        if (String.class == 0) {
            // goto LABEL_396;
        }
        NativeSupport.raw(a1, v392, 1, String.class);
        v345 = env;
        if (MethodType.class == 0) {
            // goto LABEL_396;
        }
        NativeSupport.raw(a1, v392, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_395;
        }
        v398 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        // goto LABEL_395;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_395;
        }
        v354 = env;
        NativeSupport.raw(a1, "a");
        v465 = v390.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        if (Boolean.class == 0) {
            // goto LABEL_395;
        }
        v362 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_398;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v345 = env;
        if (Class.class == 0) {
            // goto LABEL_396;
        }
        v406 = NativeSupport.raw(a1, 4, Class.class, 0);
        v345 = env;
        if (Object.class == 0) {
            // goto LABEL_396;
        }
        NativeSupport.raw(a1, v406, 0, Object.class);
        v406[1] = Object.class;
        v362 = env;
        v413 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v406[2] = v413;
        v406[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_395;
        }
        v416 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        v345 = env;
        if (Object.class == 0) {
            // goto LABEL_396;
        }
        v418 = NativeSupport.raw(a1, 3, Object.class, 0, v406, v398);
        v418[0] = v390;
        v418[1] = "\u00c4";
        v418[2] = v416;
        if (InternalUtil.class == 0) {
            // goto LABEL_395;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_395;
        }
        v463 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_395;
        }
        v463 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        v424 = NewGlobalRef(v463);
        v463 = sub_46EF4360ED20(a1, 19688, v424);
        // label LABEL_382:
        v345 = env;
        v426 = NativeSupport.raw(a1, 4, Object.class, 0, v377);
        v426[0] = arg0[0];
        v426[1] = v388;
        if (Long.class == 0) {
            // goto LABEL_395;
        }
        if (Long.class == 0) {
            // goto LABEL_395;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_395;
        }
        v432 = Long.valueOf();
        v426[2] = v432;
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        v433 = Long.valueOf();
        v426[3] = v433;
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_395;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_395;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_395;
        }
        v437 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        if (Boolean.class == 0) {
            // goto LABEL_395;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_395;
        }
        v459 = (int)(v437.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_395;
        }
        if (v25 < 0) {
            return false;
        }
        if (((int)v459) != 0) {
            return false;
        }
        v459 = self.G(arg0[0]);
        return false;
        // label LABEL_412:
        // label LABEL_413:
        // label LABEL_396:
        v439 = NativeSupport.raw(a1);
        // goto LABEL_399;
        // label LABEL_398:
        v439 = NativeSupport.raw(a1);
        // goto LABEL_399;
        // label LABEL_395:
        v439 = NativeSupport.exceptionOccurred();
        // label LABEL_399:
        v441 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_283;
        }
        if ((NativeSupport.raw(a1, v439, Pl.class)) == 0) {
            if ((v439 instanceof Pl) == 0) {
                // goto LABEL_247;
            }
            // goto LABEL_233;
        }
        // goto LABEL_192;
        // label LABEL_397:
        v439 = NativeSupport.raw(a1);
        // goto LABEL_399;
        // goto LABEL_95;
        // goto LABEL_149;
        // goto LABEL_95;
        // goto LABEL_149;
        // goto LABEL_287;
        // label LABEL_277:
        v101 = NativeSupport.raw(a1);
        // goto LABEL_150;
        // label LABEL_287:
        v101 = NativeSupport.raw(a1);
        // label LABEL_150:
        v175 = env;
        if (Pl.class == 0) {
            // goto LABEL_246;
        }
        if ((NativeSupport.raw(a1, v101, Pl.class)) == 0) {
            // goto LABEL_247;
        }
        if (((int)(NativeSupport.raw(19680, v463))) != 0) {
            // label LABEL_153:
            v177 = env;
            v178 = NativeSupport.raw(a1, 3, Object.class, 0);
            v178[0] = v101;
            if (Long.class == 0) {
                // goto LABEL_169;
            }
            if (Long.class == 0) {
                // goto LABEL_169;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_169;
            }
            v184 = Long.valueOf();
            v178[1] = v184;
            if (NativeSupport.hasException()) {
                // goto LABEL_169;
            }
            v185 = Long.valueOf();
            v178[2] = v185;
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
            v189 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_169;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_169;
            }
            if (v189 != 0) {
                Throw();
                // label LABEL_169:
                v192 = NativeSupport.exceptionOccurred();
                // goto LABEL_190;
            }
            v319 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_169;
            v192 = NativeSupport.raw(a1);
            // label LABEL_190:
            v175 = env;
            if ((NativeSupport.raw(a1, v192, Pl.class)) != 0) {
                // label LABEL_192:
                // goto LABEL_193;
            }
            // label LABEL_247:
            v283 = env;
            // goto LABEL_248;
            // label LABEL_246:
            NativeSupport.raw(a1);
            // goto LABEL_247;
            // label LABEL_189:
            v192 = NativeSupport.raw(a1);
            // goto LABEL_190;
        }
        if (Object.class == 0) {
            // goto LABEL_169;
        }
        if (lookup == 0) {
            // goto LABEL_169;
        }
        v191 = Object.lookup();
        // goto LABEL_169;
        v177 = env;
        if (Class.class == 0) {
            // goto LABEL_189;
        }
        v194 = NativeSupport.raw(a1, 3, Class.class, 0);
        v177 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_189;
        }
        NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
        v177 = env;
        if (String.class == 0) {
            // goto LABEL_189;
        }
        NativeSupport.raw(a1, v194, 1, String.class);
        v177 = env;
        if (MethodType.class == 0) {
            // goto LABEL_189;
        }
        NativeSupport.raw(a1, v194, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_169;
        }
        v201 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_169;
        }
        // goto LABEL_169;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_169;
        }
        v203 = env;
        if (self.findStatic == 0) {
            v192 = NativeSupport.raw(a1);
            // goto LABEL_190;
        }
        v449 = NativeSupport.raw(a1, "a");
        v191.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_169;
        }
        if (Pl.class == 0) {
            // label LABEL_282:
            NativeSupport.exceptionOccurred();
            // label LABEL_283:
            // goto LABEL_247;
        }
        v209 = env;
        if (Class.class == 0) {
            // goto LABEL_297;
        }
        v210 = NativeSupport.raw(a1, 3, Class.class, 0, v449, v201);
        v209 = env;
        if (Object.class == 0) {
            // goto LABEL_297;
        }
        NativeSupport.raw(a1, v210, 0, Object.class);
        v215 = env;
        if (Long.TYPE == 0) {
            v221 = NativeSupport.raw(a1);
            // goto LABEL_298;
        }
        v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v210[1] = v217;
        v210[2] = Long.TYPE;
        v220 = MethodType.methodType();
        v209 = env;
        v323 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
        v323[0] = v191;
        v323[1] = "\u00f1";
        v323[2] = v220;
        v463 = InternalUtil.invokeMethodHandle();
        v463 = InternalUtil.spreadOf();
        v329 = NewGlobalRef(v463);
        v463 = sub_46EF4360ED20(a1, 19680, v329);
        // goto LABEL_153;
        // goto LABEL_188;
        // label LABEL_297:
        v221 = NativeSupport.raw(a1);
        // goto LABEL_298;
        // label LABEL_188:
        v221 = NativeSupport.exceptionOccurred();
        // label LABEL_298:
        if ((v221 instanceof Pl) == 0) {
            // goto LABEL_311;
        }
        // label LABEL_193:
        if (((int)(NativeSupport.raw(19692, v463))) != 0) {
            // goto LABEL_194;
        }
        if (Object.class == 0) {
            // goto LABEL_210;
        }
        if (lookup == 0) {
            // goto LABEL_210;
        }
        v239 = Object.lookup();
        // goto LABEL_210;
        v225 = env;
        if (Class.class == 0) {
            // goto LABEL_230;
        }
        v242 = NativeSupport.raw(a1, 3, Class.class, 0);
        v225 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_230;
        }
        NativeSupport.raw(a1, v242, 0, MethodHandles.Lookup.class);
        v225 = env;
        if (String.class == 0) {
            // goto LABEL_230;
        }
        NativeSupport.raw(a1, v242, 1, String.class);
        v225 = env;
        if (MethodType.class == 0) {
            // goto LABEL_230;
        }
        NativeSupport.raw(a1, v242, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_210;
        }
        v249 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        // goto LABEL_210;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_210;
        }
        v251 = env;
        if (self.findStatic == 0) {
            v240 = NativeSupport.raw(a1);
            // goto LABEL_231;
        }
        v451 = NativeSupport.raw(a1, "a");
        v239.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (Pl.class == 0) {
            // goto LABEL_282;
        }
        v257 = env;
        if (Class.class == 0) {
            // goto LABEL_308;
        }
        v258 = NativeSupport.raw(a1, 3, Class.class, 0, v451, v249);
        v257 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        NativeSupport.raw(a1, v258, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_229:
            v269 = NativeSupport.exceptionOccurred();
            // goto LABEL_309;
        }
        v263 = env;
        if (Long.TYPE == 0) {
            v269 = NativeSupport.raw(a1);
            // goto LABEL_309;
        }
        v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v258[1] = v265;
        v258[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_229;
        }
        v268 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v257 = env;
        if (Object.class == 0) {
            // label LABEL_308:
            v269 = NativeSupport.raw(a1);
            // label LABEL_309:
            if ((v269 instanceof Pl) != 0) {
                // goto LABEL_234;
            }
            // label LABEL_311:
            v283 = env;
            // goto LABEL_248;
        }
        v333 = NativeSupport.raw(a1, 3, Object.class, 0, v258);
        v333[0] = v239;
        v333[1] = "\u00f1";
        v333[2] = v268;
        if (InternalUtil.class == 0) {
            // goto LABEL_229;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_229;
        }
        v463 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_229;
        }
        v463 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v339 = NewGlobalRef(v463);
        v463 = sub_46EF4360ED20(a1, 19692, v339);
        // label LABEL_194:
        v225 = env;
        if (Object.class == 0) {
            // label LABEL_230:
            v240 = NativeSupport.raw(a1);
            // goto LABEL_231;
        }
        v226 = NativeSupport.raw(a1, 3, Object.class, 0);
        v226[0] = v269;
        if (Long.class == 0) {
            // goto LABEL_210;
        }
        if (Long.class == 0) {
            // goto LABEL_210;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_210;
        }
        v232 = Long.valueOf();
        v226[1] = v232;
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        v233 = Long.valueOf();
        v226[2] = v233;
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_210;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_210;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_210;
        }
        v237 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (v237 != 0) {
            Throw();
            // label LABEL_210:
            v240 = NativeSupport.exceptionOccurred();
            // goto LABEL_231;
        }
        v321 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_210;
        v240 = NativeSupport.raw(a1);
        // label LABEL_231:
        v175 = env;
        if (Pl.class == 0) {
            // goto LABEL_246;
        }
        if ((NativeSupport.raw(a1, v240, Pl.class)) == 0) {
            // goto LABEL_247;
        }
        // label LABEL_233:
        // label LABEL_234:
        if (((int)(NativeSupport.raw(19696, v463))) == 0) {
            v286 = Object.lookup();
            return false;
            v288 = new Class[3];
            v288[0] = MethodHandles.Lookup.class;
            v288[1] = String.class;
            v288[2] = MethodType.class;
            v295 = MethodType.methodType();
            return false;
            v286.findStatic();
            return false;
            v300 = new Class[3];
            v300[0] = Object.class;
            v300[1] = Long.TYPE;
            v300[2] = Long.TYPE;
            v309 = MethodType.methodType();
            v311 = new Object[3];
            v311[0] = v286;
            v311[1] = "\u00f1";
            v311[2] = v309;
            v463 = InternalUtil.invokeMethodHandle();
            v463 = InternalUtil.spreadOf();
            v317 = NewGlobalRef(v463);
            v463 = sub_46EF4360ED20(a1, 19696, v317);
        }
        v272 = new Object[3];
        v272[0] = v240;
        v277 = Long.valueOf();
        v272[1] = v277;
        v278 = Long.valueOf();
        v272[2] = v278;
        v282 = InternalUtil.invokeSpread();
        if (v282 != 0) {
            v283 = env;
            // label LABEL_248:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_412;
    }

    // native EA: 0x46ef404f33c0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int j(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v38;
            long v39;
            long v43;
            int v47;
            int v52;
            long v57;
            long v59;
            long v66;
            long v71;
            long v80;
            long v82;
            long v88;
            long v90;
            long v95;
            long v96;
            long v100;
            long v102;
            long v104;
            long v105;
            long v112;
            long v114;
            long v120;
            long v122;
            long v123;
            long v128;
            long v131;
            long v133;
            long v139;
            long v141;
            long v147;
            long v148;
            int v155;
            long v165;
            long v167;
            long v174;
            long v179;
            long v185;
            long v188;
            long v190;
            long v196;
            long v199;
            long v201;
            long v207;
            long v212;
            long v215;
            long v223;
            long v225;
            long v231;
            long v232;
            long v233;
            long v235;
            long v237;
            long v238;
            long v244;
            long v245;
            long v249;
            long v251;
            long v252;
            long v254;
            long v261;
            long v263;
            long v269;
            long v270;
            long v275;
            long v277;
            long v280;
            long v282;
            long v288;
            int v290;
            long v292;
            long v296;
            long v297;
            long v303;
            long v304;
            long v308;
            long v310;
            long v312;
            long v319;
            long v321;
            long v327;
            long v328;
            long v333;
            long v335;
            long v338;
            long v340;
            long v346;
            long v347;
            long v348;
            long v350;
            long v354;
            long v359;
            long v360;
            long v364;
            long v367;
            long v369;
            long v376;
            long v381;
            long v390;
            long v392;
            long v398;
            long v399;
            long v407;
            long v409;
            long v414;
            long v415;
            long v416;
            long v417;
            long v419;
            long v424;
            long v425;
            long v428;

        v417 = 0;
        if (arg0 == 0) {
            // goto LABEL_358;
        }
        if (arg0.length <= 0) {
            // goto LABEL_359;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_163:
            // goto LABEL_359;
        }
        if (Long.class == 0) {
            // goto LABEL_361;
        }
        if (self.longValue == 0) {
            // goto LABEL_361;
        }
        if (arg0[0] == 0) {
            // goto LABEL_358;
        }
        v416 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (t4.class == 0) {
            // goto LABEL_361;
        }
        if (t4.a == 0) {
            // goto LABEL_361;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        v15 = t4.a ^ v416;
        if (((int)(NativeSupport.raw(19691, v414))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_361;
            }
            if (lookup == 0) {
                // goto LABEL_361;
            }
            v165 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            // goto LABEL_361;
            if (Class.class == 0) {
                // goto LABEL_361;
            }
            v167 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_361;
            }
            v167[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_361;
            }
            v167[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_361;
            }
            v167[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_361;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_361;
            }
            if (self.findStatic == 0) {
                // goto LABEL_361;
            }
            v419 = v165.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            // goto LABEL_361;
            if (Class.class == 0) {
                // goto LABEL_361;
            }
            v179 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_361;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_361;
            }
            v185 = GetStaticObjectField(Long.class);
            v179[0] = v185;
            v179[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_361;
            }
            v188 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            if (Object.class == 0) {
                // goto LABEL_361;
            }
            v190 = new Object[3];
            v190[0] = v165;
            v190[1] = "\u00f1";
            v190[2] = v188;
            if (InternalUtil.class == 0) {
                // goto LABEL_361;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_361;
            }
            v414 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_361;
            }
            v414 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            v196 = NewGlobalRef(v414);
            v414 = sub_46EF4360ED20(a1, 19691, v196);
        }
        if (Object.class == 0) {
            // goto LABEL_361;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_361;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_361;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_361;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_361;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        v416 = 0;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_361;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
        }
        if (t4.class == 0) {
            // goto LABEL_361;
        }
        if (self.W == 0) {
            // goto LABEL_361;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (Supplier.class == 0) {
            // goto LABEL_361;
        }
        if (self.get == 0) {
            // goto LABEL_361;
        }
        if (self.W == 0) {
            // goto LABEL_358;
        }
        v415 = self.W.get();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (CEs.class == 0) {
            // goto LABEL_361;
        }
        if ((v415 instanceof CEs) == 0) {
            // label LABEL_193:
            // goto LABEL_163;
        }
        if (((int)(NativeSupport.raw(19693, v414))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_361;
            }
            if (lookup == 0) {
                // goto LABEL_361;
            }
            v199 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            // goto LABEL_361;
            if (Class.class == 0) {
                // goto LABEL_361;
            }
            v201 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_361;
            }
            v201[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_361;
            }
            v201[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_361;
            }
            v201[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_361;
            }
            v207 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            // goto LABEL_361;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_361;
            }
            if (self.findStatic == 0) {
                // goto LABEL_361;
            }
            v199.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            // goto LABEL_361;
            if (Class.class == 0) {
                // goto LABEL_361;
            }
            v212 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_361;
            }
            v215 = env;
            NativeSupport.raw(a1, v212, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_361;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_361;
            }
            v212[1] = Long.TYPE;
            v212[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_361;
            }
            v223 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            if (Object.class == 0) {
                // goto LABEL_361;
            }
            v225 = new Object[3];
            v225[0] = v199;
            v225[1] = "\u00f1";
            v225[2] = v223;
            if (InternalUtil.class == 0) {
                // goto LABEL_361;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_361;
            }
            v414 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_361;
            }
            v414 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            v231 = NewGlobalRef(v414);
            v414 = sub_46EF4360ED20(a1, 19693, v231);
        }
        if (Object.class == 0) {
            // goto LABEL_361;
        }
        v33 = new Object[3];
        v33[0] = v415;
        if (Long.class == 0) {
            // goto LABEL_361;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_361;
        }
        v38 = Long.valueOf();
        v33[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        v39 = Long.valueOf();
        v33[2] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_361;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_361;
        }
        v43 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (Nt.class == 0) {
            // goto LABEL_361;
        }
        if (self.Q == 0) {
            // goto LABEL_361;
        }
        if (v43 == 0) {
            // goto LABEL_358;
        }
        v415 = v43.Q();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (List.class == 0) {
            // goto LABEL_361;
        }
        if (self.iterator == 0) {
            // goto LABEL_361;
        }
        if (v415 == 0) {
            // goto LABEL_358;
        }
        v415 = v415.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_361;
        }
        if (Iterator.class == 0) {
            // goto LABEL_361;
        }
        v47 = -(v15 != 0x3A5CD3E453C6079A);
        if (v15 <= 0x3A5CD3E453C60799) {
        }
        while (1) {
            v424 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_361;
            }
            if (v415 == 0) {
                // goto LABEL_358;
            }
            v415 = (int)(v415.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            if (((int)v415) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_361;
            }
            if (v415 == 0) {
                // goto LABEL_358;
            }
            v415 = v415.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            if (C01.class == 0) {
                // goto LABEL_361;
            }
            if ((v415 instanceof C01) == 0) {
                // goto LABEL_193;
            }
            if (((int)(NativeSupport.raw(19695, v414))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_361;
                }
                if (lookup == 0) {
                    // goto LABEL_361;
                }
                v57 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                // goto LABEL_361;
                if (Class.class == 0) {
                    // goto LABEL_361;
                }
                v59 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_361;
                }
                v59[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_361;
                }
                v59[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_361;
                }
                v59[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_361;
                }
                v66 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                // goto LABEL_361;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_361;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_361;
                }
                v425 = v57.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                // goto LABEL_361;
                if (Class.class == 0) {
                    // goto LABEL_361;
                }
                v71 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_361;
                }
                v71[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_361;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_361;
                }
                v71[1] = Long.TYPE;
                v71[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_361;
                }
                v80 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                if (Object.class == 0) {
                    // goto LABEL_361;
                }
                v82 = new Object[3];
                v82[0] = v57;
                v82[1] = "\u00c4";
                v82[2] = v80;
                if (InternalUtil.class == 0) {
                    // goto LABEL_361;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_361;
                }
                v414 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_361;
                }
                v414 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_361;
                }
                v88 = NewGlobalRef(v414);
                v414 = sub_46EF4360ED20(a1, 19695, v88);
            }
            if (Object.class == 0) {
                // goto LABEL_361;
            }
            v90 = new Object[3];
            v90[0] = v415;
            if (Long.class == 0) {
                // goto LABEL_361;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_361;
            }
            v95 = Long.valueOf();
            v90[1] = v95;
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            v96 = Long.valueOf();
            v90[2] = v96;
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_361;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_361;
            }
            v100 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_361;
            }
            if (((int)(NativeSupport.raw(19697, v414))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_222;
                }
                if (lookup == 0) {
                    // goto LABEL_222;
                }
                v102 = Object.lookup();
                // goto LABEL_222;
                v104 = env;
                if (Class.class == 0) {
                    // goto LABEL_223;
                }
                v105 = NativeSupport.raw(a1, 3, Class.class, 0);
                v104 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_223;
                }
                NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
                v104 = env;
                if (String.class == 0) {
                    // goto LABEL_223;
                }
                NativeSupport.raw(a1, v105, 1, String.class);
                v104 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_223;
                }
                NativeSupport.raw(a1, v105, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_222;
                }
                v112 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_222;
                }
                // goto LABEL_222;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_222;
                }
                v114 = env;
                if (self.findStatic == 0) {
                    v232 = NativeSupport.raw(a1);
                    // label LABEL_224:
                    v235 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_339;
                    }
                    if ((NativeSupport.raw(a1, v232, Pl.class)) == 0) {
                        // goto LABEL_340;
                    }
                    if (((int)(NativeSupport.raw(19700, v414))) != 0) {
                        // goto LABEL_227;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_243;
                    }
                    if (lookup == 0) {
                        // goto LABEL_243;
                    }
                    v251 = Object.lookup();
                    // goto LABEL_243;
                    v237 = env;
                    if (Class.class == 0) {
                        // goto LABEL_274;
                    }
                    v254 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v237 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_274;
                    }
                    NativeSupport.raw(a1, v254, 0, MethodHandles.Lookup.class);
                    v237 = env;
                    if (String.class == 0) {
                        // goto LABEL_274;
                    }
                    NativeSupport.raw(a1, v254, 1, String.class);
                    v237 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_274;
                    }
                    NativeSupport.raw(a1, v254, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_243;
                    }
                    v261 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_243;
                    }
                    // goto LABEL_243;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_243;
                    }
                    v263 = env;
                    if (self.findStatic == 0) {
                        v252 = NativeSupport.raw(a1);
                        // goto LABEL_275;
                    }
                    v407 = NativeSupport.raw(a1, "a");
                    v419 = v251.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_243;
                    }
                    v269 = env;
                    if (Class.class == 0) {
                        // goto LABEL_280;
                    }
                    v270 = NativeSupport.raw(a1, 3, Class.class, 0, v407, v261, MethodHandles.Lookup.class);
                    v269 = env;
                    if (Object.class == 0) {
                        // goto LABEL_280;
                    }
                    NativeSupport.raw(a1, v270, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_273;
                    }
                    v275 = env;
                    if (Long.TYPE != 0) {
                        v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v270[1] = v277;
                        v270[2] = Long.TYPE;
                        if ((MethodType.class == 0) || (, v280 = MethodType.methodType(), NativeSupport.hasException())) {
                            // label LABEL_273:
                        } else {
                            v269 = env;
                            v282 = NativeSupport.raw(a1, 3, Object.class, 0, v270);
                            v282[0] = v251;
                            v282[1] = "\u00f1";
                            v282[2] = v280;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_273;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_273;
                            }
                            v414 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_273;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_273;
                            }
                            v414 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_273;
                            }
                            v348 = NewGlobalRef(v414);
                            v414 = sub_46EF4360ED20(a1, 19700, v348);
                            // label LABEL_227:
                            v237 = env;
                            v238 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v238[0] = v232;
                            v244 = Long.valueOf();
                            v238[1] = v244;
                            v245 = Long.valueOf();
                            v238[2] = v245;
                            v249 = InternalUtil.invokeSpread();
                            if (v249 != 0) {
                                Throw();
                                // goto LABEL_243;
                            }
                            v292 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_243;
                            v252 = NativeSupport.raw(a1);
                            // label LABEL_275:
                            v235 = env;
                            if ((NativeSupport.raw(a1, v252, Pl.class)) != 0) {
                                // goto LABEL_287;
                            }
                            // label LABEL_340:
                            Throw(v252);
                            // goto LABEL_361;
                            // label LABEL_339:
                            NativeSupport.raw(a1);
                            // goto LABEL_340;
                            // label LABEL_243:
                            v252 = NativeSupport.exceptionOccurred();
                            // goto LABEL_275;
                            // label LABEL_274:
                            v252 = NativeSupport.raw(a1);
                            // goto LABEL_275;
                            // label LABEL_280:
                            v288 = NativeSupport.raw(a1);
                        }
                    } else {
                        v288 = NativeSupport.raw(a1);
                    }
                    if ((v288 instanceof Pl) == 0) {
                        // goto LABEL_394;
                    }
                    // label LABEL_287:
                    if (((int)(NativeSupport.raw(19704, v414))) != 0) {
                        // label LABEL_288:
                        v296 = env;
                        v297 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v297[0] = v288;
                        v303 = Long.valueOf();
                        v297[1] = v303;
                        v304 = Long.valueOf();
                        v297[2] = v304;
                        v308 = InternalUtil.invokeSpread();
                        if (v308 != 0) {
                            Throw();
                            // goto LABEL_335;
                        }
                        // label LABEL_333:
                        v350 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_335;
                        v347 = NativeSupport.raw(a1);
                        // label LABEL_336:
                        v235 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_339;
                        }
                        if ((NativeSupport.raw(a1, v347, Pl.class)) == 0) {
                            // goto LABEL_340;
                        }
                        // label LABEL_346:
                        if (((int)(NativeSupport.raw(19706, v414))) != 0) {
                            // label LABEL_347:
                            if (Object.class == 0) {
                                // goto LABEL_361;
                            }
                            v354 = new Object[3];
                            v354[0] = v347;
                            if (Long.class == 0) {
                                // goto LABEL_361;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_361;
                            }
                            v359 = Long.valueOf();
                            v354[1] = v359;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_361;
                            }
                            v360 = Long.valueOf();
                            v354[2] = v360;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_361;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_361;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_361;
                            }
                            v364 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_361;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_361;
                            }
                            if (v364 != 0) {
                                Throw();
                                // goto LABEL_361;
                            }
                            // label LABEL_358:
                            // label LABEL_359:
                        } else {
                            v367 = Object.lookup();
                            v369 = new Class[3];
                            v369[0] = MethodHandles.Lookup.class;
                            v369[1] = String.class;
                            v369[2] = MethodType.class;
                            v376 = MethodType.methodType();
                            v367.findStatic();
                            v381 = new Class[3];
                            v381[0] = Object.class;
                            v381[1] = Long.TYPE;
                            v381[2] = Long.TYPE;
                            v390 = MethodType.methodType();
                            v392 = new Object[3];
                            v392[0] = v367;
                            v392[1] = "\u00f1";
                            v392[2] = v390;
                            v414 = InternalUtil.invokeMethodHandle();
                            v414 = InternalUtil.spreadOf();
                            v398 = NewGlobalRef(v414);
                            v414 = sub_46EF4360ED20(a1, 19706, v398);
                            // goto LABEL_347;
                        }
                        // goto LABEL_361;
                        // label LABEL_335:
                        v347 = NativeSupport.exceptionOccurred();
                        // goto LABEL_336;
                        // label LABEL_329:
                        v347 = NativeSupport.raw(a1);
                        // goto LABEL_336;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_335;
                    }
                    if (lookup == 0) {
                        // goto LABEL_335;
                    }
                    v310 = Object.lookup();
                    // goto LABEL_335;
                    v296 = env;
                    if (Class.class == 0) {
                        // goto LABEL_329;
                    }
                    v312 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v296 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_329;
                    }
                    NativeSupport.raw(a1, v312, 0, MethodHandles.Lookup.class);
                    v296 = env;
                    if (String.class == 0) {
                        // goto LABEL_329;
                    }
                    NativeSupport.raw(a1, v312, 1, String.class);
                    v296 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_329;
                    }
                    NativeSupport.raw(a1, v312, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_335;
                    }
                    v319 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_335;
                    }
                    // goto LABEL_335;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_335;
                    }
                    v321 = env;
                    if (self.findStatic == 0) {
                        v347 = NativeSupport.raw(a1);
                        // goto LABEL_336;
                    }
                    v409 = NativeSupport.raw(a1, "a");
                    v310.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_335;
                    }
                    v327 = env;
                    if (Class.class == 0) {
                        // goto LABEL_330;
                    }
                    v328 = NativeSupport.raw(a1, 3, Class.class, 0, v409, v319, MethodHandles.Lookup.class);
                    v327 = env;
                    if (Object.class == 0) {
                        // goto LABEL_330;
                    }
                    NativeSupport.raw(a1, v328, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_328;
                    }
                    v333 = env;
                    if (Long.TYPE == 0) {
                        v346 = NativeSupport.raw(a1);
                        // goto LABEL_344;
                    }
                    v335 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v328[1] = v335;
                    v328[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_328;
                    }
                    v338 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_328;
                    }
                    v327 = env;
                    if (Object.class != 0) {
                        v340 = NativeSupport.raw(a1, 3, Object.class, 0, v328);
                        v340[0] = v310;
                        v340[1] = "\u00f1";
                        v340[2] = v338;
                        v414 = InternalUtil.invokeMethodHandle();
                        v414 = InternalUtil.spreadOf();
                        v399 = NewGlobalRef(v414);
                        v414 = sub_46EF4360ED20(a1, 19704, v399);
                        // goto LABEL_288;
                        // label LABEL_328:
                        v346 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_330:
                        v346 = NativeSupport.raw(a1);
                    }
                    // label LABEL_344:
                    if ((v346 instanceof Pl) != 0) {
                        // goto LABEL_346;
                    }
                    // label LABEL_394:
                    Throw(v346);
                    // goto LABEL_361;
                    v233 = NativeSupport.exceptionOccurred();
                    // goto LABEL_340;
                }
                NativeSupport.raw(a1, "a");
                v428 = v102.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_222;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_222;
                }
                v120 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_278;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v104 = env;
                // label LABEL_223:
                v232 = NativeSupport.raw(a1);
                // goto LABEL_224;
                NativeSupport.raw(a1, v122, 0, v123);
                if (Long.class == 0) {
                    // goto LABEL_222;
                }
                v120 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_278:
                    v232 = NativeSupport.raw(a1);
                    // goto LABEL_224;
                }
                v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v122[1] = v128;
                v122[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_222;
                }
                v131 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_222;
                }
                v104 = env;
                if (Object.class == 0) {
                    // goto LABEL_223;
                }
                v133 = NativeSupport.raw(a1, 3, Object.class, 0, v122, v112);
                v133[0] = v102;
                v133[1] = "\u00c4";
                v133[2] = v131;
                if (InternalUtil.class == 0) {
                    // goto LABEL_222;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_222;
                }
                v414 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_222;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_222;
                }
                v414 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_222;
                }
                v139 = NewGlobalRef(v414);
                v414 = sub_46EF4360ED20(a1, 19697, v139);
            }
            v104 = env;
            if (Object.class == 0) {
                // goto LABEL_223;
            }
            v141 = NativeSupport.raw(a1, 3, Object.class, 0, v90);
            v141[0] = v346;
            if (Long.class == 0) {
                // goto LABEL_222;
            }
            if (Long.class == 0) {
                // goto LABEL_222;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_222;
            }
            v147 = Long.valueOf();
            v141[1] = v147;
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            v148 = Long.valueOf();
            v141[2] = v148;
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            // label LABEL_222:
            v232 = NativeSupport.exceptionOccurred();
            // goto LABEL_224;
            v417 = 1 | 0x3A5CD3E400000000;
            if (v15 <= 0x3A5CD3E453C6079A) {
                if (v419 != 0) {
                    // goto LABEL_246;
                }
            } else {
                if (v419 != 0) {
                    v290 = 0 - ((((int)v346) == 0) - 1);
                    // goto LABEL_245;
                }
            }
            if (((int)v419) != 0) {
            } else {
                if (t4.class == 0) {
                    // goto LABEL_335;
                }
                if (self.G == 0) {
                    // goto LABEL_335;
                }
                if (self == 0) {
                    // goto LABEL_333;
                }
                v415 = self.G(v100);
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
                v52 = 0 - ((((int)v415) == 0) - 1);
            }
            if (((int)v424) >= 0xFF) {
            } else {
                v155 = v424 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_361;
            }
        }
        // label LABEL_245:
        v415 = 0;
        // label LABEL_246:
        if (0 != 0) {
            PopLocalFrame(0);
        }
            return PopLocalFrame(0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef404f7db0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef404f7dc0  ((JJ)I)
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
        if (t4.class == 0) {
            // goto LABEL_138;
        }
        if (t4.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (t4.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= t4.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (t4.d[0] != 0) {
            // goto LABEL_7;
        }
        if (t4.class == 0) {
            // goto LABEL_138;
        }
        if (t4.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (t4.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= t4.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((t4.c[0] != 0) && ((t4.c[0] instanceof String) != 0)) {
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
                    v62 = ((-18) + ((v5 >> 35) & 0x7F)) + ((((-18) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = t4.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (t4.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = t4.c[0].toCharArray();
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
                        if (t4.class == 0) {
                            break;
                        }
                        if (t4.d == 0) {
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
                        if (t4.d == 0) {
                            // goto LABEL_135;
                        }
                        t4.d[(int)v6] = v50;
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

    // native EA: 0x46ef404f8c80  (()V)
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
            long v241;
            long v243;
            long v245;
            long v247;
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
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            Object[] v398 = new Object[4];
            Object[] v401 = new Object[4];
            Object[] v403 = new Object[4];
            Object[] v405 = new Object[5];
            Object[] v408 = new Object[5];
            Object[] v411 = new Object[5];
            Object[] v414 = new Object[8];
            Object[] v417 = new Object[8];
            Object[] v420 = new Object[8];
            Object[] v423 = new Object[8];
            Object[] v426 = new Object[8];
            Object[] v429 = new Object[8];
            Object[] v432 = new Object[8];
            Object[] v435 = new Object[8];
            Object[] v438 = new Object[4];
            Object[] v439 = new Object[8];
            Object[] v441 = new Object[6];
            Object[] v442 = new Object[6];
            Object[] v443 = new Object[6];
            Object[] v444 = new Object[6];
            Object[] v445 = new Object[6];
            Object[] v446 = new Object[6];
            Object[] v447 = new Object[6];
            Object[] v448 = new Object[6];
            Object[] v449 = new Object[6];
            Object[] v450 = new Object[6];
            Object[] v451 = new Object[6];
            Object[] v452 = new Object[6];
            Object[] v453 = new Object[11];
            Object[] v455 = new Object[11];
            Object[] v457 = new Object[14];

        if (((int)(NativeSupport.raw(19708, v305))) != 0) {
            if (t4.c != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x3E0033000C0025);
            v305 = v35.intern();
            v37 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(env, 19708, v37);
            if (t4.c != 0) {
                // label LABEL_7:
                t4.c[0] = v305;
                if (((int)(NativeSupport.raw(19709, v304))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x2D0042003E0059);
                    v304 = v39.intern();
                    v41 = NewGlobalRef(v304);
                    v304 = sub_46EF4360ED20(env, 19709, v41);
                }
                t4.c[1] = v304;
                if (((int)(NativeSupport.raw(19710, v303))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x21007B005E003B);
                    v303 = v42.intern();
                    v44 = NewGlobalRef(v303);
                    v303 = sub_46EF4360ED20(env, 19710, v44);
                }
                t4.c[2] = v303;
                if (((int)(NativeSupport.raw(19711, v302))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x10002001D006E);
                    v302 = v45.intern();
                    v47 = NewGlobalRef(v302);
                    v302 = sub_46EF4360ED20(env, 19711, v47);
                }
                t4.c[3] = v302;
                if (((int)(NativeSupport.raw(19712, v301))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x1C006F002B0054);
                    v301 = v48.intern();
                    v50 = NewGlobalRef(v301);
                    v301 = sub_46EF4360ED20(env, 19712, v50);
                }
                t4.c[4] = v301;
                if (((int)(NativeSupport.raw(19713, v300))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x54006000730040);
                    v300 = v51.intern();
                    v53 = NewGlobalRef(v300);
                    v300 = sub_46EF4360ED20(env, 19713, v53);
                }
                t4.c[5] = v300;
                if (((int)(NativeSupport.raw(19714, v299))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x3F007F005C007D);
                    v299 = v54.intern();
                    v56 = NewGlobalRef(v299);
                    v299 = sub_46EF4360ED20(env, 19714, v56);
                }
                t4.c[6] = v299;
                if (((int)(NativeSupport.raw(19715, v298))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v298 = v57.intern();
                    v59 = NewGlobalRef(v298);
                    v298 = sub_46EF4360ED20(env, 19715, v59);
                }
                t4.c[7] = v298;
                if (((int)(NativeSupport.raw(19716, v297))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x49001600400013);
                    v297 = v60.intern();
                    v62 = NewGlobalRef(v297);
                    v297 = sub_46EF4360ED20(env, 19716, v62);
                }
                t4.c[8] = v297;
                if (((int)(NativeSupport.raw(19717, v296))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x1B006F00310020);
                    v296 = v63.intern();
                    v65 = NewGlobalRef(v296);
                    v296 = sub_46EF4360ED20(env, 19717, v65);
                }
                t4.c[9] = v296;
                t4.c[10] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(19718, v295))) != 0) {
                    if (t4.d != 0) {
                        // label LABEL_44:
                        t4.d[10] = v295;
                        if (((int)(NativeSupport.raw(19719, v294))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x12001900790009);
                            v294 = v69.intern();
                            v71 = NewGlobalRef(v294);
                            v294 = sub_46EF4360ED20(env, 19719, v71);
                        }
                        t4.c[11] = v294;
                        if (((int)(NativeSupport.raw(19720, v293))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x3A00290049002D);
                            v293 = v72.intern();
                            v74 = NewGlobalRef(v293);
                            v293 = sub_46EF4360ED20(env, 19720, v74);
                        }
                        t4.c[12] = v293;
                        t4.c[13] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(19721, v292))) != 0) {
                            if (t4.d != 0) {
                                // goto LABEL_60;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v75 = NativeSupport.newString(stack);
                            v292 = v75.intern();
                            v77 = NewGlobalRef(v292);
                            v292 = sub_46EF4360ED20(env, 19721, v77);
                            if (t4.d != 0) {
                                // label LABEL_60:
                                t4.d[13] = v292;
                                if (((int)(NativeSupport.raw(19723, v291))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x3B000A004E0024);
                                    v291 = v78.intern();
                                    v80 = NewGlobalRef(v291);
                                    v291 = sub_46EF4360ED20(env, 19723, v80);
                                }
                                t4.c[14] = v291;
                                if (((int)(NativeSupport.raw(19724, v290))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x4A0043000E0025);
                                    v290 = v81.intern();
                                    v83 = NewGlobalRef(v290);
                                    v290 = sub_46EF4360ED20(env, 19724, v83);
                                }
                                t4.c[15] = v290;
                                if (((int)(NativeSupport.raw(19725, v289))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x240073004B0013);
                                    v289 = v85.intern();
                                    v87 = NewGlobalRef(v289);
                                    v289 = sub_46EF4360ED20(env, 19725, v87);
                                }
                                t4.c[16] = v289;
                                if (((int)(NativeSupport.raw(19726, v288))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x70004A001A0030);
                                    v288 = v89.intern();
                                    v91 = NewGlobalRef(v288);
                                    v288 = sub_46EF4360ED20(env, 19726, v91);
                                }
                                t4.c[17] = v288;
                                if (((int)(NativeSupport.raw(19728, v287))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x790056000D003D);
                                    v287 = v93.intern();
                                    v95 = NewGlobalRef(v287);
                                    v287 = sub_46EF4360ED20(env, 19728, v95);
                                }
                                t4.c[18] = v287;
                                if (((int)(NativeSupport.raw(19729, v286))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x510017001B0003);
                                    v286 = v97.intern();
                                    v99 = NewGlobalRef(v286);
                                    v286 = sub_46EF4360ED20(env, 19729, v99);
                                }
                                t4.c[19] = v286;
                                if (((int)(NativeSupport.raw(19730, v285))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x56007300280044);
                                    v285 = v101.intern();
                                    v103 = NewGlobalRef(v285);
                                    v285 = sub_46EF4360ED20(env, 19730, v103);
                                }
                                t4.c[20] = v285;
                                if (((int)(NativeSupport.raw(19731, v284))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x7D005F00130071);
                                    v284 = v105.intern();
                                    v107 = NewGlobalRef(v284);
                                    v284 = sub_46EF4360ED20(env, 19731, v107);
                                }
                                t4.c[21] = v284;
                                if (((int)(NativeSupport.raw(19732, v283))) != 0) {
                                } else {
                                    __rdtsc();
                                    v109 = NativeSupport.newString(&0x72005B007A0003);
                                    v283 = v109.intern();
                                    v111 = NewGlobalRef(v283);
                                    v283 = sub_46EF4360ED20(env, 19732, v111);
                                }
                                t4.c[22] = v283;
                                if (((int)(NativeSupport.raw(19733, v282))) != 0) {
                                } else {
                                    __rdtsc();
                                    v113 = NativeSupport.newString(&0x17005E0035001C);
                                    v282 = v113.intern();
                                    v115 = NewGlobalRef(v282);
                                    v282 = sub_46EF4360ED20(env, 19733, v115);
                                }
                                t4.c[23] = v282;
                                if (((int)(NativeSupport.raw(19734, v281))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(&0x2D006C00450056);
                                    v281 = v117.intern();
                                    v119 = NewGlobalRef(v281);
                                    v281 = sub_46EF4360ED20(env, 19734, v119);
                                }
                                t4.c[24] = v281;
                                if (((int)(NativeSupport.raw(19735, v280))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(&0x22003F00530034);
                                    v280 = v121.intern();
                                    v123 = NewGlobalRef(v280);
                                    v280 = sub_46EF4360ED20(env, 19735, v123);
                                }
                                t4.c[25] = v280;
                                if (((int)(NativeSupport.raw(19736, v279))) != 0) {
                                } else {
                                    __rdtsc();
                                    v125 = NativeSupport.newString(&0x7300210010007B);
                                    v279 = v125.intern();
                                    v127 = NewGlobalRef(v279);
                                    v279 = sub_46EF4360ED20(env, 19736, v127);
                                }
                                t4.c[26] = v279;
                                if (((int)(NativeSupport.raw(19737, v278))) != 0) {
                                } else {
                                    __rdtsc();
                                    v129 = NativeSupport.newString(&0x77006D00170031);
                                    v278 = v129.intern();
                                    v131 = NewGlobalRef(v278);
                                    v278 = sub_46EF4360ED20(env, 19737, v131);
                                }
                                t4.c[27] = v278;
                                if (((int)(NativeSupport.raw(19738, v277))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(&0x4C0034006A0058);
                                    v277 = v133.intern();
                                    v135 = NewGlobalRef(v277);
                                    v277 = sub_46EF4360ED20(env, 19738, v135);
                                }
                                t4.c[28] = v277;
                                if (((int)(NativeSupport.raw(19740, v276))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v276 = v137.intern();
                                    v139 = NewGlobalRef(v276);
                                    v276 = sub_46EF4360ED20(env, 19740, v139);
                                }
                                t4.c[29] = v276;
                                if (((int)(NativeSupport.raw(19741, v275))) != 0) {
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
                                    v141 = NativeSupport.newString(stack);
                                    v275 = v141.intern();
                                    v143 = NewGlobalRef(v275);
                                    v275 = sub_46EF4360ED20(env, 19741, v143);
                                }
                                t4.c[30] = v275;
                                if (((int)(NativeSupport.raw(19743, v274))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v274 = v145.intern();
                                    v147 = NewGlobalRef(v274);
                                    v274 = sub_46EF4360ED20(env, 19743, v147);
                                }
                                t4.c[31] = v274;
                                if (((int)(NativeSupport.raw(19745, v273))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v273 = v149.intern();
                                    v151 = NewGlobalRef(v273);
                                    v273 = sub_46EF4360ED20(env, 19745, v151);
                                }
                                t4.c[32] = v273;
                                if (((int)(NativeSupport.raw(19746, v272))) != 0) {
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
                                    v153 = NativeSupport.newString(stack);
                                    v272 = v153.intern();
                                    v155 = NewGlobalRef(v272);
                                    v272 = sub_46EF4360ED20(env, 19746, v155);
                                }
                                t4.c[33] = v272;
                                if (((int)(NativeSupport.raw(19748, v271))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    v271 = v157.intern();
                                    v159 = NewGlobalRef(v271);
                                    v271 = sub_46EF4360ED20(env, 19748, v159);
                                }
                                t4.c[34] = v271;
                                if (((int)(NativeSupport.raw(19749, v270))) != 0) {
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
                                    v161 = NativeSupport.newString(stack);
                                    v270 = v161.intern();
                                    v163 = NewGlobalRef(v270);
                                    v270 = sub_46EF4360ED20(env, 19749, v163);
                                }
                                t4.c[35] = v270;
                                if (((int)(NativeSupport.raw(19750, v269))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v165 = NativeSupport.newString(stack);
                                    v269 = v165.intern();
                                    v167 = NewGlobalRef(v269);
                                    v269 = sub_46EF4360ED20(env, 19750, v167);
                                }
                                t4.c[36] = v269;
                                if (((int)(NativeSupport.raw(19751, v268))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v169 = NativeSupport.newString(stack);
                                    v268 = v169.intern();
                                    v171 = NewGlobalRef(v268);
                                    v268 = sub_46EF4360ED20(env, 19751, v171);
                                }
                                t4.c[37] = v268;
                                if (((int)(NativeSupport.raw(19752, v267))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v173 = NativeSupport.newString(stack);
                                    v267 = v173.intern();
                                    v175 = NewGlobalRef(v267);
                                    v267 = sub_46EF4360ED20(env, 19752, v175);
                                }
                                t4.c[38] = v267;
                                if (((int)(NativeSupport.raw(19755, v266))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v177 = NativeSupport.newString(stack);
                                    v266 = v177.intern();
                                    v179 = NewGlobalRef(v266);
                                    v266 = sub_46EF4360ED20(env, 19755, v179);
                                }
                                t4.c[39] = v266;
                                if (((int)(NativeSupport.raw(19760, v265))) != 0) {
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
                                    v181 = NativeSupport.newString(stack);
                                    v265 = v181.intern();
                                    v183 = NewGlobalRef(v265);
                                    v265 = sub_46EF4360ED20(env, 19760, v183);
                                }
                                t4.c[40] = v265;
                                if (((int)(NativeSupport.raw(19761, v264))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v185 = NativeSupport.newString(stack);
                                    v264 = v185.intern();
                                    v187 = NewGlobalRef(v264);
                                    v264 = sub_46EF4360ED20(env, 19761, v187);
                                }
                                t4.c[41] = v264;
                                if (((int)(NativeSupport.raw(19762, v263))) != 0) {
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
                                    v189 = NativeSupport.newString(stack);
                                    v263 = v189.intern();
                                    v191 = NewGlobalRef(v263);
                                    v263 = sub_46EF4360ED20(env, 19762, v191);
                                }
                                t4.c[42] = v263;
                                if (((int)(NativeSupport.raw(19764, v262))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v193 = NativeSupport.newString(stack);
                                    v262 = v193.intern();
                                    v195 = NewGlobalRef(v262);
                                    v262 = sub_46EF4360ED20(env, 19764, v195);
                                }
                                t4.c[43] = v262;
                                if (((int)(NativeSupport.raw(19766, v261))) != 0) {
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
                                    v197 = NativeSupport.newString(stack);
                                    v261 = v197.intern();
                                    v199 = NewGlobalRef(v261);
                                    v261 = sub_46EF4360ED20(env, 19766, v199);
                                }
                                t4.c[44] = v261;
                                if (((int)(NativeSupport.raw(19767, v260))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v201 = NativeSupport.newString(stack);
                                    v260 = v201.intern();
                                    v203 = NewGlobalRef(v260);
                                    v260 = sub_46EF4360ED20(env, 19767, v203);
                                }
                                t4.c[45] = v260;
                                if (((int)(NativeSupport.raw(19768, v259))) != 0) {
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
                                    v205 = NativeSupport.newString(stack);
                                    v259 = v205.intern();
                                    v207 = NewGlobalRef(v259);
                                    v259 = sub_46EF4360ED20(env, 19768, v207);
                                }
                                t4.c[46] = v259;
                                if (((int)(NativeSupport.raw(19769, v258))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v209 = NativeSupport.newString(stack);
                                    v258 = v209.intern();
                                    v211 = NewGlobalRef(v258);
                                    v258 = sub_46EF4360ED20(env, 19769, v211);
                                }
                                t4.c[47] = v258;
                                if (((int)(NativeSupport.raw(19770, v257))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v213 = NativeSupport.newString(stack);
                                    v257 = v213.intern();
                                    v215 = NewGlobalRef(v257);
                                    v257 = sub_46EF4360ED20(env, 19770, v215);
                                }
                                t4.c[48] = v257;
                                if (((int)(NativeSupport.raw(19771, v256))) != 0) {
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
                                    v217 = NativeSupport.newString(stack);
                                    v256 = v217.intern();
                                    v219 = NewGlobalRef(v256);
                                    v256 = sub_46EF4360ED20(env, 19771, v219);
                                }
                                t4.c[49] = v256;
                                if (((int)(NativeSupport.raw(19772, v255))) != 0) {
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
                                    v221 = NativeSupport.newString(stack);
                                    v255 = v221.intern();
                                    v223 = NewGlobalRef(v255);
                                    v255 = sub_46EF4360ED20(env, 19772, v223);
                                }
                                t4.c[50] = v255;
                                if (((int)(NativeSupport.raw(19773, v254))) != 0) {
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
                                    v225 = NativeSupport.newString(stack);
                                    v254 = v225.intern();
                                    v227 = NewGlobalRef(v254);
                                    v254 = sub_46EF4360ED20(env, 19773, v227);
                                }
                                t4.c[51] = v254;
                                if (((int)(NativeSupport.raw(19774, v253))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v229 = NativeSupport.newString(stack);
                                    v253 = v229.intern();
                                    v231 = NewGlobalRef(v253);
                                    v253 = sub_46EF4360ED20(env, 19774, v231);
                                }
                                t4.c[52] = v253;
                                if (((int)(NativeSupport.raw(19775, v252))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v233 = NativeSupport.newString(stack);
                                    v252 = v233.intern();
                                    v235 = NewGlobalRef(v252);
                                    v252 = sub_46EF4360ED20(env, 19775, v235);
                                }
                                t4.c[53] = v252;
                                if (((int)(NativeSupport.raw(19776, v251))) != 0) {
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
                                    v237 = NativeSupport.newString(stack);
                                    v251 = v237.intern();
                                    v239 = NewGlobalRef(v251);
                                    v251 = sub_46EF4360ED20(env, 19776, v239);
                                }
                                t4.c[54] = v251;
                                if (((int)(NativeSupport.raw(19777, v250))) != 0) {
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
                                    v241 = NativeSupport.newString(stack);
                                    v250 = v241.intern();
                                    v243 = NewGlobalRef(v250);
                                    v250 = sub_46EF4360ED20(env, 19777, v243);
                                }
                                t4.c[55] = v250;
                                if (((int)(NativeSupport.raw(19778, v249))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v245 = NativeSupport.newString(stack);
                                    v249 = v245.intern();
                                    v247 = NewGlobalRef(v249);
                                    v249 = sub_46EF4360ED20(env, 19778, v247);
                                }
                                t4.c[56] = v249;
                                return;
                            }
                        }
                        // label LABEL_127:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v295 = v66.intern();
                    v68 = NewGlobalRef(v295);
                    v295 = sub_46EF4360ED20(env, 19718, v68);
                    if (t4.d != 0) {
                        // goto LABEL_44;
                    }
                }
                // goto LABEL_127;
            }
        }
        // goto LABEL_127;
    }

    // native EA: 0x46ef404fe7c0  ((JJ)Ljava/lang/Class;)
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

        v53 = t4.a(arg0);
        v54 = v53;
        if (t4.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= t4.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((t4.c[0] == 0) || (v15 = t4.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((t4.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (t4.class == 0) {
            // goto LABEL_41;
        }
        if (t4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (t4.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, t4.class, t4.d);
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
        if (t4.class == 0) {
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
        if (t4.class == 0) {
            // goto LABEL_41;
        }
        if (t4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, t4.class, t4.c);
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

    // native EA: 0x46ef404fefa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef404ff420  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (t4.class == 0) {
            // goto LABEL_4;
        }
        if (t4.a == 0) {
            // goto LABEL_4;
        }
        v30 = t4.a(arg0);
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
                if (t4.class == 0) {
                    // goto LABEL_4;
                }
                if (t4.b == 0) {
                    // goto LABEL_4;
                }
                v30 = t4.b(v30);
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

    // native EA: 0x46ef404ff800  ((JJ)Ljava/lang/reflect/Field;)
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

        if (t4.class == 0) {
            // goto LABEL_4;
        }
        if (t4.a == 0) {
            // goto LABEL_4;
        }
        v150 = t4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (t4.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (t4.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= t4.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (t4.c[0] != 0) {
            v16 = t4.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (t4.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (t4.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < t4.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (t4.d[0] != 0) {
                        v150 = t4.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (t4.d[0] != 0) {
                            v150 = t4.d[0].substring(v151);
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
                            if (t4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (t4.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = t4.b(v150);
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
                            if (t4.d[0] != 0) {
                                v150 = t4.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (t4.d[0] != 0) {
                                    v150 = t4.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (t4.d[0] != 0) {
                                        v150 = t4.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = t4.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (t4.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = t4.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (t4.c == 0) {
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
                                                if (t4.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                t4.c[(int)v151] = v124;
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
                                                        if (t4.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (t4.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = t4.b(v150);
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
                                            if (t4.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = t4.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(19722, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 19722, v94);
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
                                                if (((int)(NativeSupport.raw(19727, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 19727, v148);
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
                                            if (t4.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = t4.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = t4.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (t4.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (t4.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = t4.b(&0x76ED1DF9545A8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = t4.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (t4.class == 0) {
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
        v108 = t4.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (t4.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = t4.c[0].getKey();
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

    // native EA: 0x46ef40501810  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef40501f90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (t4.class == 0) {
            // goto LABEL_4;
        }
        if (t4.a == 0) {
            // goto LABEL_4;
        }
        v37 = t4.a(arg0);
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
                if (t4.class == 0) {
                    // goto LABEL_4;
                }
                if (t4.b == 0) {
                    // goto LABEL_4;
                }
                v37 = t4.b(v37);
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

    // native EA: 0x46ef405023f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (t4.class == 0) {
            // goto LABEL_4;
        }
        if (t4.a == 0) {
            // goto LABEL_4;
        }
        v315 = t4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (t4.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (t4.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= t4.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((t4.c[0] == 0) || (v16 = t4.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = t4.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (t4.c[0] != 0) {
                v315 = t4.c[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (t4.class == 0) {
            // goto LABEL_4;
        }
        if (t4.b == 0) {
            // goto LABEL_4;
        }
        v315 = t4.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (t4.class == 0) {
                    // goto LABEL_4;
                }
                if (t4.b == 0) {
                    // goto LABEL_4;
                }
                v315 = t4.b(v315);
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
        if (t4.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (t4.a == 0) {
                // goto LABEL_4;
            }
            v315 = t4.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(19739, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 19739, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = t4.b(&0x76ED1DF9545A8);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (t4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (t4.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = t4.b(v315);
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
                        if (t4.c == 0) {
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
                        if (t4.c == 0) {
                            // goto LABEL_289;
                        }
                        t4.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(19742, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 19742, v172);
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
                        if (((int)(NativeSupport.raw(19744, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 19744, v197);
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
                        if (t4.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = t4.c[0].getName();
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
                        if (t4.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = t4.c[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(19747, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 19747, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (t4.class == 0) {
                            // goto LABEL_4;
                        }
                        if (t4.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = t4.b(&0x76ED1DF9545A8);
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
            if (t4.class == 0) {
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

    // native EA: 0x46ef40505910  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 209) {
            if ((((int)v138) != 73) && (((int)v138) != 75)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 231) || (((int)v138) == 210)) {
            // label LABEL_11:
            if (t4.class == 0) {
                // goto LABEL_22;
            }
            if (t4.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (t4.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, t4.class, t4.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (t4.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, t4.class, t4.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (t4.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, t4.class, t4.a, arg4);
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
                        case 210:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 75:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 73:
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
        if (t4.class == 0) {
            // goto LABEL_22;
        }
        if (t4.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, t4.class, t4.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (t4.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, t4.class, t4.c);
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
        if (t4.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, t4.class, t4.a, arg4);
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
                                if (v138 == 241) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 196) {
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
        if (((int)(NativeSupport.raw(19754, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 19754, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(19757, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 19757, v110);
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
        if (((int)(NativeSupport.raw(19759, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 19759, v113);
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

    // native EA: 0x46ef40507730  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = t4.a(arg0);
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

    // native EA: 0x46ef40507db0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (t4.class == 0) {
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
        if (t4.class == 0) {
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
        if (((int)(NativeSupport.raw(19753, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 19753, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(19756, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 19756, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(19758, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 19758, v79);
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
            super.<init>(v86, t4.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40508f60  (()V)
    // lift confidence: low
    private static void _9a9f8d7b4448dbc5597e36ae96b8d99f() {
            long v23;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            long v58;
            long v64;
            long v72;
            long v75;
            long v78;
            long v81;
            long v87;
            int v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v113;
            byte v121;
            byte v122;
            byte v123;
            long v127;
            long v128;
            long v134;
            int v135;
            Object[] v137 = new Object[4];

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
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.cl == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (t4.class == 0) {
            // goto LABEL_4;
        }
        if (t4.a == 0) {
            // goto LABEL_4;
        }
        t4.a = odd.cl(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (t4.c == 0) {
            // goto LABEL_4;
        }
        t4.c = new Object[(int)57];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (t4.d == 0) {
            // goto LABEL_4;
        }
        t4.d = new String[(int)57];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (t4.a == 0) {
            // goto LABEL_4;
        }
        t4.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (t4.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = t4.a ^ 0x19F85A435D22;
        if (((int)(NativeSupport.raw(19763, v128))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v128 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v128);
            v24 = sub_46EF4360ED20(env, 19763, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(19765, v127))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v127 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v127);
            v29 = sub_46EF4360ED20(env, 19765, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(t4.a);
            v113 = (int)(((int)(v35 >>> 32)) >>> 32);
            v113 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_124:
                // label LABEL_122:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v113);
            while (1) {
                v113 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_124;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v113);
                if (0 >= 0xFF) {
                    v134 = Cipher.getInstance(v24);
                    v135 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v135;
                } else {
                    v48 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v58 == 0) {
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
                    if (v134 == 0) {
                        break;
                    }
                    v134.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v58);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v64 = new byte[8];
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_124;
                    }
                    v123 = (int)(SHIBYTE(0xF630A2E788CAD0AE));
                    NativeSupport.setByteArrayRegion(v64, (int)0, 1, v123, Cipher.class);
                    if (((int)1) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_124;
                    }
                    v122 = (int)(SBYTE6(0xF630A2E788CAD0AE));
                    NativeSupport.setByteArrayRegion(v64, (int)1, 1, v122);
                    if (((int)2) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_124;
                    }
                    v121 = (int)(SBYTE5(0xF630A2E788CAD0AE));
                    NativeSupport.setByteArrayRegion(v64, (int)2, 1, v121);
                    v72 = (int)(0xF630A2E788CAD0AE >>> 32);
                    v72 = SBYTE4(0xF630A2E788CAD0AE);
                    if (((int)3) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                    v75 = 0xF630A2E788CAD0AE >> 24;
                    v75 = SBYTE3(0xF630A2E788CAD0AE);
                    if (((int)4) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                    v78 = 0xF630A2E788CAD0AE >> 16;
                    v78 = SBYTE2(0xF630A2E788CAD0AE);
                    if (((int)5) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                    v81 = 0xF630A2E788CAD0AE >> 8;
                    v81 = SBYTE1(0xF630A2E788CAD0AE);
                    if (((int)6) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                    if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0xF630A2E788CAD0AE);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v28 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v87 = v28.doFinal(v64);
                    if ((v28.doFinal(v64)) == 0) {
                        break;
                    }
                    v88 = v28.doFinal(v64).length;
                    if ((((int)0) < v88) && (((int)0) >= 0)) {
                        v89 = GetPrimitiveArrayCritical(v87, 0);
                        ReleasePrimitiveArrayCritical(v87, v89, 2);
                        if ((((int)1) < v87.length) && (((int)1) >= 0)) {
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if ((((int)2) < v87.length) && (((int)2) >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v87, 0);
                                ReleasePrimitiveArrayCritical(v87, v93, 2);
                                if ((((int)3) < v87.length) && (((int)3) >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v87, 0);
                                    ReleasePrimitiveArrayCritical(v87, v95, 2);
                                    if ((((int)4) < v87.length) && (((int)4) >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v87, 0);
                                        ReleasePrimitiveArrayCritical(v87, v97, 2);
                                        if ((((int)5) < v87.length) && (((int)5) >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v87, 0);
                                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                                            if ((((int)6) < v87.length) && (((int)6) >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v87, 0);
                                                ReleasePrimitiveArrayCritical(v87, v101, 2);
                                                if ((((int)7) < v87.length) && (((int)7) >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v87, 0);
                                                    ReleasePrimitiveArrayCritical(v87, v103, 2);
                                                    if ((v48 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    t4.b = 0xF630A2E788CAD0AE;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_124;
                }
            }
            // label LABEL_121:
            // goto LABEL_122;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
