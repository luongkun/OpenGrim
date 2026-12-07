package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ox
public class ox {

    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public ox() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3e63e960  ((La/bf;La/tt;La/wX;La/i9;)Z)
    // lift confidence: low
    public static boolean W(bf arg0, tt arg1, wX arg2, i9 arg3) {
            long v13;
            long v15;
            long v21;
            long v22;
            long v26;
            long v34;
            long v35;
            long v44;
            long v47;
            long v55;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v80;
            long v83;
            long v85;
            long v86;
            long v92;
            long v93;
            long v97;
            long v99;
            long v100;
            long v102;
            long v105;
            long v109;
            long v111;
            long v116;
            long v117;
            long v122;
            long v124;
            long v127;
            long v128;
            long v132;
            long v133;
            long v139;
            long v140;
            long v144;
            long v146;
            long v147;
            long v149;
            long v152;
            long v156;
            long v158;
            long v163;
            long v164;
            long v169;
            long v171;
            long v174;
            long v175;
            long v178;
            long v179;
            long v185;
            long v186;
            long v190;
            long v192;
            long v193;
            long v195;
            long v198;
            long v202;
            long v204;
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
            long v256;
            long v257;
            long v262;
            long v264;
            long v267;
            long v268;
            long v271;
            long v276;
            long v277;
            long v281;
            long v282;
            long v285;
            long v287;
            long v294;
            long v299;
            long v308;
            long v310;
            long v316;
            long v318;
            long v320;
            long v322;
            long v324;
            long v336;
            long v337;
            long v351;
            long v352;
            long v361;
            long v367;
            long v371;
            long v377;
            long v381;
            long v382;
            long v384;
            long v387;
            long v393;
            long v397;
            long v403;
            long v407;
            long v408;
            long v413;
            long v415;
            long v417;
            long v419;
            Object[] v424 = new Object[7];
            long v425;
            Object[] v426 = new Object[2];

        v13 = ox.a ^ 0x79B1E320F38;
        if (((int)(NativeSupport.raw(24269, stack))) == 0) {
            v44 = Object.lookup();
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v55 = MethodType.methodType();
            return false;
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v44;
            v71[1] = "\u00cb";
            v71[2] = v69;
            v77 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v15 = new Object[2];
        v21 = Long.valueOf();
        v15[0] = v21;
        v22 = Long.valueOf();
        v15[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if (Object.class == 0) {
            // goto LABEL_63;
        }
        // goto LABEL_63;
        arg3[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_63;
        }
        if (Long.class == 0) {
            // goto LABEL_63;
        }
        if (Long.class == 0) {
            // goto LABEL_63;
        }
        v34 = env;
        if (Long.valueOf == 0) {
            // label LABEL_126:
            v80 = NativeSupport.raw(a1);
            // label LABEL_64:
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_244;
            }
            if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
                // goto LABEL_245;
            }
            if (((int)(NativeSupport.raw(24272, stack))) != 0) {
                // label LABEL_67:
                v85 = env;
                v86 = NativeSupport.raw(a1, 3, Object.class, 0);
                v86[0] = v80;
                v92 = Long.valueOf();
                v86[1] = v92;
                v93 = Long.valueOf();
                v86[2] = v93;
                v97 = InternalUtil.invokeSpread();
                if (v97 != 0) {
                    Throw();
                } else {
                    v318 = env;
                    if (NullPointerException.class == 0) {
                        v100 = NativeSupport.raw(a1);
                        // goto LABEL_105;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_83;
                // goto LABEL_104;
            }
            // label LABEL_83:
            v100 = NativeSupport.exceptionOccurred();
            // label LABEL_105:
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_244;
            }
            if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
                // goto LABEL_245;
            }
            // label LABEL_107:
            // goto LABEL_108;
            v85 = env;
            if (Class.class == 0) {
                // goto LABEL_104;
            }
            v102 = NativeSupport.raw(a1, 3, Class.class, 0);
            v85 = env;
            // label LABEL_104:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_105;
            NativeSupport.raw(a1, v102, 2, v105);
            if (methodType == 0) {
                // goto LABEL_83;
            }
            v109 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            // goto LABEL_83;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_83;
            }
            v111 = env;
            if (self.findStatic == 0) {
                v100 = NativeSupport.raw(a1);
                // goto LABEL_105;
            }
            v413 = NativeSupport.raw(a1, "a");
            v99.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_83;
            }
            if (Pl.class == 0) {
                // goto LABEL_279;
            }
            v116 = env;
            v117 = NativeSupport.raw(a1, 3, Class.class, 0, v413, v109, MethodHandles.Lookup.class);
            v116 = env;
            NativeSupport.raw(a1, v117, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_103;
            }
            v122 = env;
            if (Long.TYPE == 0) {
                v128 = NativeSupport.raw(a1);
                // goto LABEL_344;
            }
            v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v117[1] = v124;
            v117[2] = Long.TYPE;
            // label LABEL_103:
            // label LABEL_344:
            if ((v128 instanceof Pl) == 0) {
                // goto LABEL_387;
            }
            // label LABEL_108:
            if (((int)(NativeSupport.raw(24275, stack))) != 0) {
                // goto LABEL_109;
            }
            // label LABEL_125:
            v147 = NativeSupport.exceptionOccurred();
            // label LABEL_147:
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_244;
            }
            if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                // goto LABEL_245;
            }
            // goto LABEL_149;
            v132 = env;
            if (Class.class == 0) {
                // goto LABEL_146;
            }
            v149 = NativeSupport.raw(a1, 3, Class.class, 0);
            v132 = env;
            // label LABEL_146:
            v147 = NativeSupport.raw(a1);
            // goto LABEL_147;
            NativeSupport.raw(a1, v149, 2, v152);
            if (methodType == 0) {
                // goto LABEL_125;
            }
            v156 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            // goto LABEL_125;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_125;
            }
            v158 = env;
            if (self.findStatic == 0) {
                v147 = NativeSupport.raw(a1);
                // goto LABEL_147;
            }
            v415 = NativeSupport.raw(a1, "a");
            v146.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (Pl.class == 0) {
                // goto LABEL_279;
            }
            v163 = env;
            v164 = NativeSupport.raw(a1, 3, Class.class, 0, v415, v156, MethodHandles.Lookup.class);
            v163 = env;
            NativeSupport.raw(a1, v164, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_145;
            }
            v169 = env;
            if (Long.TYPE == 0) {
                v175 = NativeSupport.raw(a1);
                // goto LABEL_356;
            }
            v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[1] = v171;
            v164[2] = Long.TYPE;
            // label LABEL_145:
            // label LABEL_356:
            if ((v175 instanceof Pl) == 0) {
                // goto LABEL_387;
            }
            // label LABEL_150:
            if (((int)(NativeSupport.raw(24277, stack))) != 0) {
                // goto LABEL_151;
            }
            // label LABEL_167:
            v193 = NativeSupport.exceptionOccurred();
            // label LABEL_188:
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_244;
            }
            if ((NativeSupport.raw(a1, v193, Pl.class)) == 0) {
                // goto LABEL_245;
            }
            // goto LABEL_190;
            v178 = env;
            if (Class.class == 0) {
                // goto LABEL_187;
            }
            v195 = NativeSupport.raw(a1, 3, Class.class, 0);
            v178 = env;
            // label LABEL_187:
            v193 = NativeSupport.raw(a1);
            // goto LABEL_188;
            NativeSupport.raw(a1, v195, 2, v198);
            if (methodType == 0) {
                // goto LABEL_167;
            }
            v202 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            // goto LABEL_167;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_167;
            }
            v204 = env;
            if (self.findStatic == 0) {
                v193 = NativeSupport.raw(a1);
                // goto LABEL_188;
            }
            v417 = NativeSupport.raw(a1, "a");
            v192.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v209 = env;
            v210 = NativeSupport.raw(a1, 3, Class.class, 0, v417, v202, MethodHandles.Lookup.class);
            v209 = env;
            NativeSupport.raw(a1, v210, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_186;
            }
            v215 = env;
            if (Long.TYPE == 0) {
                v221 = NativeSupport.raw(a1);
                // goto LABEL_373;
            }
            v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v210[1] = v217;
            v210[2] = Long.TYPE;
            // label LABEL_186:
            // label LABEL_373:
            if ((v221 instanceof Pl) == 0) {
                // goto LABEL_387;
            }
            // label LABEL_191:
            if (((int)(NativeSupport.raw(24282, stack))) != 0) {
                // goto LABEL_192;
            }
            if (Object.class == 0) {
                // goto LABEL_208;
            }
            if (lookup == 0) {
                // goto LABEL_208;
            }
            v239 = Object.lookup();
            // goto LABEL_208;
            v225 = env;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v242 = NativeSupport.raw(a1, 3, Class.class, 0);
            v225 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v242, 0, MethodHandles.Lookup.class);
            v225 = env;
            if (String.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v242, 1, String.class);
            v225 = env;
            if (MethodType.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v242, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_208;
            }
            v249 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            // goto LABEL_208;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_208;
            }
            v251 = env;
            if (self.findStatic == 0) {
                v240 = NativeSupport.raw(a1);
                // goto LABEL_229;
            }
            v419 = NativeSupport.raw(a1, "a");
            v239.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            v256 = env;
            v257 = NativeSupport.raw(a1, 3, Class.class, 0, v419, v249, MethodHandles.Lookup.class);
            v256 = env;
            NativeSupport.raw(a1, v257, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_227:
                v268 = NativeSupport.exceptionOccurred();
                // goto LABEL_385;
            }
            v262 = env;
            if (Long.TYPE == 0) {
                v268 = NativeSupport.raw(a1);
                // goto LABEL_385;
            }
            v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v257[1] = v264;
            v257[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_227;
            }
            v267 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            v256 = env;
            v397 = NativeSupport.raw(a1, 3, Object.class, 0, v257);
            v397[0] = v239;
            v397[1] = "\u00cb";
            v397[2] = v267;
            v403 = NewGlobalRef(InternalUtil.spreadOf());
            // label LABEL_192:
            v225 = env;
            v226 = NativeSupport.raw(a1, 3, Object.class, 0);
            v226[0] = v221;
            if (Long.class == 0) {
                // goto LABEL_208;
            }
            if (Long.class == 0) {
                // goto LABEL_208;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_208;
            }
            v232 = Long.valueOf();
            v226[1] = v232;
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            v233 = Long.valueOf();
            v226[2] = v233;
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_208;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_208;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_208;
            }
            v237 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            if (v237 != 0) {
                Throw();
                // label LABEL_208:
                v240 = NativeSupport.exceptionOccurred();
                // goto LABEL_229;
            }
            v324 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_208;
            v240 = NativeSupport.raw(a1);
            // label LABEL_229:
            v83 = env;
            if ((NativeSupport.raw(a1, v240, Pl.class)) != 0) {
                // label LABEL_231:
                // label LABEL_232:
                if (((int)(NativeSupport.raw(24285, stack))) == 0) {
                    v285 = Object.lookup();
                    return false;
                    v287 = new Class[3];
                    v287[0] = MethodHandles.Lookup.class;
                    v287[1] = String.class;
                    v287[2] = MethodType.class;
                    v294 = MethodType.methodType();
                    return false;
                    v285.findStatic();
                    return false;
                    v299 = new Class[3];
                    v299[0] = Object.class;
                    v299[1] = Long.TYPE;
                    v299[2] = Long.TYPE;
                    v308 = MethodType.methodType();
                    v310 = new Object[3];
                    v310[0] = v285;
                    v310[1] = "\u00cb";
                    v310[2] = v308;
                    v316 = NewGlobalRef(InternalUtil.spreadOf());
                }
                v271 = new Object[3];
                v271[0] = v240;
                v276 = Long.valueOf();
                v271[1] = v276;
                v277 = Long.valueOf();
                v271[2] = v277;
                v281 = InternalUtil.invokeSpread();
                if (v281 == 0) {
                    return false;
                }
                v282 = env;
                // label LABEL_246:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_245:
            v282 = env;
            // goto LABEL_246;
            // label LABEL_244:
            NativeSupport.raw(a1);
            // goto LABEL_245;
            // label LABEL_228:
            v240 = NativeSupport.raw(a1);
            // goto LABEL_229;
            // goto LABEL_227;
            v268 = NativeSupport.raw(a1);
            // label LABEL_385:
            if ((v268 instanceof Pl) != 0) {
                // goto LABEL_232;
            }
            // label LABEL_387:
            v282 = env;
            // goto LABEL_246;
            // goto LABEL_279;
            v209 = env;
            v387 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
            v387[0] = v192;
            v387[1] = "\u00cb";
            v387[2] = v220;
            v393 = NewGlobalRef(InternalUtil.spreadOf());
            // label LABEL_151:
            v178 = env;
            v179 = NativeSupport.raw(a1, 3, Object.class, 0);
            v179[0] = v268;
            v185 = Long.valueOf();
            v179[1] = v185;
            v186 = Long.valueOf();
            v179[2] = v186;
            v190 = InternalUtil.invokeSpread();
            if (v190 != 0) {
                Throw();
            } else {
                v322 = env;
                if (NullPointerException.class == 0) {
                    v193 = NativeSupport.raw(a1);
                    // goto LABEL_188;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_167;
            // goto LABEL_187;
            // goto LABEL_186;
            v221 = NativeSupport.raw(a1);
            // goto LABEL_373;
            // label LABEL_279:
            NativeSupport.exceptionOccurred();
            // label LABEL_280:
            // goto LABEL_245;
            v163 = env;
            v371 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
            v371[0] = v146;
            v371[1] = "\u00cb";
            v371[2] = v174;
            v377 = NewGlobalRef(InternalUtil.spreadOf());
            // label LABEL_109:
            v132 = env;
            v133 = NativeSupport.raw(a1, 3, Object.class, 0);
            v133[0] = v190;
            v139 = Long.valueOf();
            v133[1] = v139;
            v140 = Long.valueOf();
            v133[2] = v140;
            v144 = InternalUtil.invokeSpread();
            if (v144 != 0) {
                Throw();
            } else {
                v320 = env;
                if (NullPointerException.class == 0) {
                    v147 = NativeSupport.raw(a1);
                    // goto LABEL_147;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_125;
            // goto LABEL_146;
            // goto LABEL_145;
            v175 = NativeSupport.raw(a1);
            // goto LABEL_356;
            v116 = env;
            v361 = NativeSupport.raw(a1, 3, Object.class, 0, v117);
            v361[0] = v99;
            v361[1] = "\u00cb";
            v361[2] = v127;
            v367 = NewGlobalRef(InternalUtil.spreadOf());
            // goto LABEL_67;
            // goto LABEL_103;
            v128 = NativeSupport.raw(a1);
            // goto LABEL_344;
        }
        if ((NativeSupport.hasException()) || (, v35 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4), , , ox.a ^ 0x50BE610113D7[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_63:
            // goto LABEL_64;
        }
        if (0x7C185CA704BBADAE != 0) {
            0x7C185CA704BBADAE[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_63;
            }
            if (v144 != 0) {
                v144[0] = /*value unresolved*/ null;
                v34 = env;
                if ((v26 != 0) || (((int)(NativeSupport.raw(a1, FS.class, FS.q, stack))) != 0)) {
                    return false;
                }
                if (Object.class == 0) {
                    // goto LABEL_360;
                }
                // goto LABEL_360;
                v425 = 4;
                arg3[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_360;
                }
                arg2[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_360;
                }
                arg1[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_360;
                }
                if (Long.class == 0) {
                    // goto LABEL_360;
                }
                if (Long.class == 0) {
                    // goto LABEL_360;
                }
                v336 = env;
                if (Long.valueOf == 0) {
                    // label LABEL_388:
                    v382 = NativeSupport.raw(a1);
                    // label LABEL_361:
                    v384 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_396;
                    }
                    if ((NativeSupport.raw(a1, v382, Pl.class)) == 0) {
                        if ((v382 instanceof Pl) == 0) {
                            // goto LABEL_245;
                        }
                        // label LABEL_149:
                        // goto LABEL_150;
                    }
                    // goto LABEL_107;
                }
                if ((NativeSupport.hasException()) || (, v337 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3), , , ox.a ^ 0x24AEB1890454[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
                    // label LABEL_360:
                    // goto LABEL_361;
                }
                if (v382 != 0) {
                    v382[0] = /*value unresolved*/ null;
                    v336 = env;
                    if (((int)(NativeSupport.raw(a1, ox.class, ox.q, stack))) != 0) {
                        return false;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_391;
                    }
                    // goto LABEL_391;
                    v425 = 3;
                    arg2[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    arg1[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_391;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_391;
                    }
                    v351 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_397;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    v352 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] ox.a ^ 0x2BA533AEB23E[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    arg0[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    if (ox.class == 0) {
                        // goto LABEL_391;
                    }
                    if (ox.class == 0) {
                        // goto LABEL_391;
                    }
                    v351 = env;
                    v351 = env;
                    return false;
                    // goto LABEL_391;
                    // goto LABEL_397;
                    // label LABEL_391:
                    v408 = NativeSupport.exceptionOccurred();
                    // goto LABEL_392;
                    // label LABEL_397:
                    v408 = NativeSupport.raw(a1);
                    // goto LABEL_392;
                    v407 = env;
                    if (NullPointerException.class == 0) {
                        v408 = NativeSupport.raw(a1);
                        // label LABEL_392:
                        v384 = env;
                        if ((NativeSupport.raw(a1, v408, Pl.class)) == 0) {
                            if ((v408 instanceof Pl) == 0) {
                                // goto LABEL_245;
                            }
                            // goto LABEL_231;
                        }
                        // label LABEL_190:
                        // goto LABEL_191;
                        // label LABEL_396:
                        NativeSupport.raw(a1);
                        // goto LABEL_280;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_391;
                    // goto LABEL_360;
                    // goto LABEL_388;
                    // goto LABEL_360;
                }
                v381 = env;
                if (NullPointerException.class == 0) {
                    v382 = NativeSupport.raw(a1);
                    // goto LABEL_361;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_360;
                // goto LABEL_63;
                // goto LABEL_126;
                // goto LABEL_63;
            }
        }
        v79 = env;
        if (NullPointerException.class == 0) {
            v80 = NativeSupport.raw(a1);
            // goto LABEL_64;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_63;
    }

    // native EA: 0x46ef3e643370  ((La/i9;La/i9;)Z)
    // lift confidence: low
    public static boolean Y(i9 arg0, i9 arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v39;
            long v45;
            long v46;
            long v50;
            long v53;
            long v55;
            long v62;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v89;
            long v91;
            long v94;
            long v95;
            long v96;
            long v100;
            long v101;
            long v107;
            long v108;
            long v112;
            long v114;
            long v115;
            byte v116;
            long v118;
            long v125;
            long v127;
            long v131;
            long v135;
            long v138;
            long v141;
            long v143;
            long v149;
            long v151;
            long v152;
            long v158;
            long v159;
            long v163;
            long v166;
            long v167;
            long v168;
            long v172;
            long v173;
            long v175;
            long v179;
            long v180;
            long v181;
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
            long v213;
            long v218;
            long v219;
            long v223;
            long v226;
            long v228;
            long v235;
            long v240;
            long v249;
            long v251;
            long v257;
            long v261;
            long v262;
            byte v266;
            long v268;
            long v269;
            long v275;
            long v277;
            long v283;
            long v285;
            long v286;
            long v291;
            long v295;
            long v297;
            long v303;
            long v306;
            long v308;
            long v315;
            long v320;
            long v329;
            long v331;
            long v338;
            long v339;
            long v342;
            long v346;
            long v348;
            long v353;
            long v354;
            long v359;
            long v361;
            long v364;
            long v365;
            long v367;
            long v369;
            long v372;
            long v376;
            long v384;
            long v392;
            long v395;
            long v397;
            long v403;
            long v407;
            long v412;
            long v413;
            long v417;
            long v418;
            long v421;
            long v423;
            long v430;
            long v435;
            long v444;
            long v446;
            long v452;
            long v456;
            long v458;
            long v460;
            long v462;
            long v468;
            long v472;
            long v478;
            long v484;
            long v485;
            long v490;
            long v496;
            long v497;
            long v501;
            long v502;

        v10 = ox.a ^ 0x4FD83634B8B5;
        if (((int)(NativeSupport.raw(24270, v496))) == 0) {
            v53 = Object.lookup();
            return false;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v502 = v53.findStatic();
            return false;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "\u00cb";
            v78[2] = v76;
            v496 = InternalUtil.invokeMethodHandle();
            v496 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v496);
            v496 = sub_46EF4360ED20(a1, 24270, v84);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (v22 != 0) {
            // label LABEL_16:
            if (((int)(NativeSupport.raw(24279, v496))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_80;
                }
                if (lookup == 0) {
                    // goto LABEL_80;
                }
                v94 = Object.lookup();
                // goto LABEL_80;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_350;
                }
                v118 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_350;
                }
                NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
                v25 = env;
                if (String.class == 0) {
                    // goto LABEL_350;
                }
                NativeSupport.raw(a1, v118, 1, String.class);
                v25 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_350;
                }
                NativeSupport.raw(a1, v118, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_80;
                }
                v125 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_80;
                }
                // goto LABEL_80;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_80;
                }
                v127 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_396;
                }
                v484 = NativeSupport.raw(a1, "a");
                v501 = v94.findStatic();
                // goto LABEL_80;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_350;
                }
                v131 = NativeSupport.raw(a1, 2, Class.class, 0, v484, v125, MethodHandles.Lookup.class, v496);
                if (Long.class == 0) {
                    // goto LABEL_80;
                }
                v135 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_410:
                    v95 = NativeSupport.raw(a1);
                    // label LABEL_351:
                    v211 = env;
                    if ((NativeSupport.raw(a1, v95, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(24286, v496))) == 0) {
                            v421 = Object.lookup();
                            return false;
                            v423 = new Class[3];
                            v423[0] = MethodHandles.Lookup.class;
                            v423[1] = String.class;
                            v423[2] = MethodType.class;
                            v430 = MethodType.methodType();
                            return false;
                            v421.findStatic();
                            return false;
                            v435 = new Class[3];
                            v435[0] = Object.class;
                            v435[1] = Long.TYPE;
                            v435[2] = Long.TYPE;
                            v444 = MethodType.methodType();
                            v446 = new Object[3];
                            v446[0] = v421;
                            v446[1] = "\u00cb";
                            v446[2] = v444;
                            v496 = InternalUtil.invokeMethodHandle();
                            v496 = InternalUtil.spreadOf();
                            v452 = NewGlobalRef(v496);
                            v496 = sub_46EF4360ED20(a1, 24286, v452);
                        }
                        v407 = new Object[3];
                        v407[0] = v95;
                        v412 = Long.valueOf();
                        v407[1] = v412;
                        v413 = Long.valueOf();
                        v407[2] = v413;
                        v417 = InternalUtil.invokeSpread();
                        if (v417 != 0) {
                            // label LABEL_364:
                            v418 = env;
                            // label LABEL_367:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // label LABEL_405:
                        return false;
                    }
                    // label LABEL_366:
                    v418 = env;
                    // goto LABEL_367;
                    // label LABEL_365:
                    NativeSupport.raw(a1);
                    // goto LABEL_366;
                }
                v138 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v131[0] = v138;
                v131[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_80;
                }
                v141 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_80;
                }
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_350;
                }
                v143 = NativeSupport.raw(a1, 3, Object.class, 0, v131);
                v143[0] = v94;
                v143[1] = "\u00ce";
                v143[2] = v141;
                if (InternalUtil.class == 0) {
                    // goto LABEL_80;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_80;
                }
                v496 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_80;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_80;
                }
                v496 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_80;
                }
                v149 = NewGlobalRef(v496);
                v496 = sub_46EF4360ED20(a1, 24279, v149);
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_350;
            }
            v26 = NativeSupport.raw(a1, 2, Object.class, 0, v12);
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_80;
            }
            v32 = Long.valueOf();
            v26[0] = v32;
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v33 = Long.valueOf();
            v26[1] = v33;
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_80;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_80;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_80;
            }
            v37 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (((int)(NativeSupport.raw(24283, v496))) != 0) {
                // goto LABEL_29;
            }
            // label LABEL_80:
            v95 = NativeSupport.exceptionOccurred();
            // goto LABEL_351;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_350;
            }
            v369 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            // label LABEL_350:
            v95 = NativeSupport.raw(a1);
            // goto LABEL_351;
            NativeSupport.raw(a1, v369, 2, v372);
            if (methodType == 0) {
                // goto LABEL_80;
            }
            v376 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            // goto LABEL_80;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_80;
            }
            v127 = env;
            NativeSupport.raw(a1, "a");
            v367.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (Boolean.class == 0) {
                // goto LABEL_80;
            }
            v135 = env;
            v501 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_350;
            }
            v384 = NativeSupport.raw(a1, 4, Class.class, 0);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_350;
            }
            NativeSupport.raw(a1, v384, 0, Object.class);
            v384[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            v135 = env;
            v392 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v384[2] = v392;
            v384[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_80;
            }
            v395 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v25 = env;
            v397 = NativeSupport.raw(a1, 3, Object.class, 0, v384, v376);
            v397[0] = v367;
            v397[1] = "g";
            v397[2] = v395;
            v496 = InternalUtil.invokeMethodHandle();
            v496 = InternalUtil.spreadOf();
            v403 = NewGlobalRef(v496);
            v496 = sub_46EF4360ED20(a1, 24283, v403);
            // label LABEL_29:
            v25 = env;
            v39 = NativeSupport.raw(a1, 4, Object.class, 0, v26);
            v39[0] = v417;
            v39[1] = v37;
            v45 = Long.valueOf();
            v39[2] = v45;
            v46 = Long.valueOf();
            v39[3] = v46;
            v50 = InternalUtil.invokeSpread();
            v497 = (int)(v50.booleanValue());
            return false;
            // goto LABEL_80;
            // goto LABEL_350;
            // goto LABEL_80;
            // goto LABEL_350;
            // goto LABEL_410;
            // label LABEL_396:
            v95 = NativeSupport.raw(a1);
            // goto LABEL_351;
        }
        v88 = env;
        v497 = NativeSupport.raw(a1, v86, Boolean.q, v497);
        if (NativeSupport.hasException()) {
            v89 = NativeSupport.exceptionOccurred();
            v91 = env;
            if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                if ((v89 instanceof Pl) == 0) {
                    // goto LABEL_366;
                }
                // label LABEL_183:
                // label LABEL_184:
                if (((int)(NativeSupport.raw(24273, v496))) != 0) {
                    // goto LABEL_185;
                }
                v226 = Object.lookup();
                return false;
                v228 = new Class[3];
                v228[0] = MethodHandles.Lookup.class;
                v228[1] = String.class;
                v228[2] = MethodType.class;
                v235 = MethodType.methodType();
                return false;
                v226.findStatic();
                return false;
                v240 = new Class[3];
                v240[0] = Object.class;
                v240[1] = Long.TYPE;
                v240[2] = Long.TYPE;
                v249 = MethodType.methodType();
                v251 = new Object[3];
                v251[0] = v226;
                v251[1] = "\u00cb";
                v251[2] = v249;
                v496 = InternalUtil.invokeMethodHandle();
                v496 = InternalUtil.spreadOf();
                v257 = NewGlobalRef(v496);
                // goto LABEL_225;
            }
            // goto LABEL_84;
            // goto LABEL_238;
        }
        if (((int)v89) == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(24274, v496))) != 0) {
            // goto LABEL_130;
        }
        // label LABEL_149:
        v167 = NativeSupport.exceptionOccurred();
        // goto LABEL_150;
        v268 = env;
        if (Class.class == 0) {
            // goto LABEL_300;
        }
        v269 = NativeSupport.raw(a1, 3, Class.class, 0);
        v268 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_300;
        }
        NativeSupport.raw(a1, v269, 0, MethodHandles.Lookup.class);
        v268 = env;
        if (String.class == 0) {
            // goto LABEL_300;
        }
        NativeSupport.raw(a1, v269, 1, String.class);
        v268 = env;
        if (MethodType.class == 0) {
            // goto LABEL_300;
        }
        NativeSupport.raw(a1, v269, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_149;
        }
        v275 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        // goto LABEL_149;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_149;
        }
        v277 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "a");
            v166.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_149;
            }
            if (Boolean.class == 0) {
                // goto LABEL_149;
            }
            v283 = env;
            v502 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v268 = env;
            // label LABEL_300:
            v167 = NativeSupport.raw(a1);
            // goto LABEL_150;
            NativeSupport.raw(a1, v285, 0, v286);
            if (Long.class == 0) {
                // goto LABEL_149;
            }
            v283 = env;
            v291 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v285[1] = v291;
            v285[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_149;
            }
            v295 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_149;
            }
            v268 = env;
            v297 = NativeSupport.raw(a1, 3, Object.class, 0, v285, v275);
            v297[0] = v166;
            v297[1] = "g";
            v297[2] = v295;
            v496 = InternalUtil.invokeMethodHandle();
            v496 = InternalUtil.spreadOf();
            v303 = NewGlobalRef(v496);
            v496 = sub_46EF4360ED20(a1, 24274, v303);
            // label LABEL_130:
            v151 = env;
            if (Object.class == 0) {
                v168 = NativeSupport.raw(a1);
                v91 = env;
                if (Pl.class == 0) {
                    // goto LABEL_238;
                }
                if ((NativeSupport.raw(a1, v168, Pl.class)) == 0) {
                    v266 = v168 instanceof Pl;
                    // label LABEL_269:
                    if (v266 == 0) {
                        // goto LABEL_366;
                    }
                    // goto LABEL_270;
                }
                // label LABEL_152:
                if (((int)(NativeSupport.raw(24276, v496))) != 0) {
                    // label LABEL_153:
                    v172 = env;
                    if (Object.class == 0) {
                        v181 = NativeSupport.raw(a1);
                        // goto LABEL_267;
                    }
                    v173 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v173[0] = v168;
                    // label LABEL_159:
                    v181 = NativeSupport.exceptionOccurred();
                    // label LABEL_267:
                    v211 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_365;
                    }
                    v266 = NativeSupport.raw(a1, v181, Pl.class);
                    // goto LABEL_269;
                    v179 = v175.method();
                    v173[1] = v179;
                    v180 = InternalUtil.class.method();
                    v173[2] = v180;
                    v456 = InternalUtil.invokeSpread();
                    if (v456 != 0) {
                        Throw();
                    } else {
                        v460 = env;
                        if (NullPointerException.class == 0) {
                            v181 = NativeSupport.raw(a1);
                            // goto LABEL_267;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_159;
                    // goto LABEL_229;
                }
                if (Object.class == 0) {
                    // goto LABEL_229;
                }
                if (lookup == 0) {
                    // goto LABEL_229;
                }
                v261 = Object.lookup();
                // goto LABEL_229;
                v338 = env;
                if (Class.class == 0) {
                    // goto LABEL_320;
                }
                v339 = NativeSupport.raw(a1, 3, Class.class, 0);
                v338 = env;
                // label LABEL_320:
                v262 = NativeSupport.raw(a1);
                // goto LABEL_230;
                NativeSupport.raw(a1, v339, 2, v342);
                if (methodType == 0) {
                    // goto LABEL_229;
                }
                v346 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                // goto LABEL_229;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_229;
                }
                v348 = env;
                if (self.findStatic == 0) {
                    v262 = NativeSupport.raw(a1);
                    // goto LABEL_230;
                }
                v490 = NativeSupport.raw(a1, "a");
                v261.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_229:
                    v262 = NativeSupport.exceptionOccurred();
                    // label LABEL_230:
                    v211 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_365;
                    }
                    if ((NativeSupport.raw(a1, v262, Pl.class)) == 0) {
                        // goto LABEL_366;
                    }
                    // goto LABEL_270;
                }
                if (Pl.class == 0) {
                    // label LABEL_411:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_239;
                }
                v353 = env;
                v354 = NativeSupport.raw(a1, 3, Class.class, 0, v490, v346, MethodHandles.Lookup.class);
                v353 = env;
                NativeSupport.raw(a1, v354, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_319;
                }
                v359 = env;
                if (Long.TYPE == 0) {
                    v365 = NativeSupport.raw(a1);
                    // goto LABEL_439;
                }
                v361 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v354[1] = v361;
                v354[2] = Long.TYPE;
                // label LABEL_319:
                // label LABEL_439:
                if ((v365 instanceof Pl) == 0) {
                    // goto LABEL_441;
                }
                // label LABEL_271:
                if (((int)(NativeSupport.raw(24278, v496))) != 0) {
                    // label LABEL_185:
                    v213 = new Object[3];
                    v213[0] = v365;
                    v218 = Long.valueOf();
                    v213[1] = v218;
                    v219 = Long.valueOf();
                    v213[2] = v219;
                    v223 = InternalUtil.invokeSpread();
                    if (v223 != 0) {
                        // goto LABEL_364;
                    }
                    // goto LABEL_405;
                }
                v306 = Object.lookup();
                return false;
                v308 = new Class[3];
                v308[0] = MethodHandles.Lookup.class;
                v308[1] = String.class;
                v308[2] = MethodType.class;
                v315 = MethodType.methodType();
                return false;
                v306.findStatic();
                return false;
                v320 = new Class[3];
                v320[0] = Object.class;
                v320[1] = Long.TYPE;
                v320[2] = Long.TYPE;
                v329 = MethodType.methodType();
                v331 = new Object[3];
                v331[0] = v306;
                v331[1] = "\u00cb";
                v331[2] = v329;
                v496 = InternalUtil.invokeMethodHandle();
                v496 = InternalUtil.spreadOf();
                v257 = NewGlobalRef(v496);
                // label LABEL_225:
                v496 = sub_46EF4360ED20(a1, 24278, v257);
                // goto LABEL_185;
                v353 = env;
                v472 = NativeSupport.raw(a1, 3, Object.class, 0, v354);
                v472[0] = v261;
                v472[1] = "\u00cb";
                v472[2] = v364;
                v496 = InternalUtil.invokeMethodHandle();
                v496 = InternalUtil.spreadOf();
                v478 = NewGlobalRef(v496);
                v496 = sub_46EF4360ED20(a1, 24276, v478);
                // goto LABEL_153;
                // goto LABEL_319;
                v365 = NativeSupport.raw(a1);
                // goto LABEL_439;
            }
            v152 = NativeSupport.raw(a1, 3, Object.class, 0);
            v152[0] = v223;
            v158 = Long.valueOf();
            v152[1] = v158;
            v159 = Long.valueOf();
            v152[2] = v159;
            v163 = InternalUtil.invokeSpread();
            v497 = (int)(v163.booleanValue());
            if (((int)v497) == 0) {
                return false;
            }
            // goto LABEL_16;
            // goto LABEL_149;
            // goto LABEL_149;
            // goto LABEL_300;
            v167 = NativeSupport.raw(a1);
        } else {
            v167 = NativeSupport.raw(a1);
        }
        // label LABEL_150:
        v91 = env;
        if (Pl.class == 0) {
            // goto LABEL_238;
        }
        if ((NativeSupport.raw(a1, v167, Pl.class)) == 0) {
            if ((v167 instanceof Pl) == 0) {
                // goto LABEL_366;
            }
            // label LABEL_270:
            // goto LABEL_271;
        }
        // goto LABEL_152;
        v96 = NativeSupport.raw(a1);
        v91 = env;
        if ((NativeSupport.raw(a1, v96, Pl.class)) == 0) {
            v116 = v96 instanceof Pl;
            // label LABEL_182:
            if (v116 == 0) {
                // goto LABEL_366;
            }
            // goto LABEL_183;
        }
        // label LABEL_84:
        if (((int)(NativeSupport.raw(24271, v496))) != 0) {
            // goto LABEL_85;
        }
        // label LABEL_101:
        v115 = NativeSupport.exceptionOccurred();
        // label LABEL_180:
        v211 = env;
        if (Pl.class == 0) {
            // goto LABEL_365;
        }
        v116 = NativeSupport.raw(a1, v115, Pl.class);
        // goto LABEL_182;
        v100 = env;
        if (Class.class == 0) {
            // goto LABEL_179;
        }
        v183 = NativeSupport.raw(a1, 3, Class.class, 0);
        v100 = env;
        // label LABEL_179:
        v115 = NativeSupport.raw(a1);
        // goto LABEL_180;
        NativeSupport.raw(a1, v183, 2, v186);
        if (methodType == 0) {
            // goto LABEL_101;
        }
        v190 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        // goto LABEL_101;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_101;
        }
        v192 = env;
        if (self.findStatic == 0) {
            v115 = NativeSupport.raw(a1);
            // goto LABEL_180;
        }
        v485 = NativeSupport.raw(a1, "a");
        v114.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v197 = env;
        v198 = NativeSupport.raw(a1, 3, Class.class, 0, v485, v190, MethodHandles.Lookup.class, v496);
        v197 = env;
        NativeSupport.raw(a1, v198, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_178:
            v209 = NativeSupport.exceptionOccurred();
            // goto LABEL_427;
        }
        v203 = env;
        if (Long.TYPE == 0) {
            v209 = NativeSupport.raw(a1);
            // goto LABEL_427;
        }
        v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v198[1] = v205;
        v198[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_178;
        }
        v208 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        v197 = env;
        v462 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
        v462[0] = v114;
        v462[1] = "\u00cb";
        v462[2] = v208;
        v496 = InternalUtil.invokeMethodHandle();
        v496 = InternalUtil.spreadOf();
        v468 = NewGlobalRef(v496);
        v496 = sub_46EF4360ED20(a1, 24271, v468);
        // label LABEL_85:
        v100 = env;
        v101 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
        v101[0] = v96;
        v107 = Long.valueOf();
        v101[1] = v107;
        v108 = Long.valueOf();
        v101[2] = v108;
        v112 = InternalUtil.invokeSpread();
        if (v112 != 0) {
            Throw();
        } else {
            v458 = env;
            if (NullPointerException.class == 0) {
                v115 = NativeSupport.raw(a1);
                // goto LABEL_180;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_101;
        // goto LABEL_179;
        // goto LABEL_178;
        v209 = NativeSupport.raw(a1);
        // label LABEL_427:
        if ((v209 instanceof Pl) != 0) {
            // goto LABEL_184;
        }
        // label LABEL_441:
        v418 = env;
        // goto LABEL_367;
        // goto LABEL_411;
        // label LABEL_238:
        NativeSupport.raw(a1);
        // label LABEL_239:
        // goto LABEL_366;
    }

    // native EA: 0x46ef3e648830  ((La/i9;)Z)
    // lift confidence: low
    public static boolean q(i9 arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v35;
            long v36;
            long v38;
            long v40;
            long v47;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v80;
            long v84;
            long v87;
            long v91;
            long v94;
            long v97;
            long v99;
            long v105;
            long v107;
            long v112;
            long v113;
            long v117;
            byte v119;
            long v121;
            long v123;
            long v126;
            long v129;
            long v139;
            long v142;
            long v147;
            long v151;
            long v153;
            long v159;
            long v336;
            long v337;
            long v343;
            long v344;
            long v348;
            long v350;
            long v351;
            long v353;
            long v355;
            long v362;
            long v366;
            long v369;
            long v373;
            long v375;
            long v378;
            long v380;
            long v386;
            long v389;
            long v392;
            long v395;
            long v405;
            long v412;
            long v415;
            long v417;
            long v423;
            long v426;
            long v432;
            long v433;
            long v437;
            long v440;
            long v445;
            long v454;
            long v460;
            long v461;
            long v462;
            long v463;
            long v464;

        if (((int)(NativeSupport.raw(24287, v460))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v461 = v38.findStatic();
            return false;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "\u00cb";
            v63[2] = v61;
            v460 = InternalUtil.invokeMethodHandle();
            v460 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v460);
            v460 = sub_46EF4360ED20(a1, 24287, v69);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24288, v460))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_56;
            }
            if (lookup == 0) {
                // goto LABEL_56;
            }
            v71 = Object.lookup();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_128;
            }
            v73 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v73, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v73, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_56;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (ox.class == 0) {
                // goto LABEL_56;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_56;
            }
            v84 = env;
            if (self.findStatic == 0) {
                // goto LABEL_254;
            }
            v445 = NativeSupport.raw(a1, "a");
            v461 = v71.findStatic();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_128;
            }
            v87 = NativeSupport.raw(a1, 2, Class.class, 0, v445, v80);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v91 = env;
            v94 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v87[0] = v94;
            v87[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_56;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            v99 = NativeSupport.raw(a1, 3, Object.class, 0, v87);
            v99[0] = v71;
            v99[1] = "\u00ce";
            v99[2] = v97;
            if (InternalUtil.class == 0) {
                // goto LABEL_56;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_56;
            }
            v460 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_56;
            }
            v460 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v105 = NewGlobalRef(v460);
            v460 = sub_46EF4360ED20(a1, 24288, v105);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_128;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0, v9);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v28 = Long.valueOf();
        v22[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v29 = Long.valueOf();
        v22[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v33 = InternalUtil.invokeSpread();
        v35 = env;
        if (NativeSupport.hasException()) {
            v36 = NativeSupport.raw(a1);
            // goto LABEL_129;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_56;
        }
        if (((int)(NativeSupport.raw(24289, v460))) != 0) {
            // goto LABEL_83;
        }
        // label LABEL_56:
        v36 = NativeSupport.exceptionOccurred();
        // goto LABEL_129;
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_128;
        }
        v123 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        // label LABEL_128:
        v36 = NativeSupport.raw(a1);
        // goto LABEL_129;
        NativeSupport.raw(a1, v461, 2, v126);
        if (methodType == 0) {
            // goto LABEL_56;
        }
        v129 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (ox.class == 0) {
            // goto LABEL_56;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_56;
        }
        v84 = env;
        NativeSupport.raw(a1, "a");
        v462 = v121.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (Boolean.class == 0) {
            // goto LABEL_56;
        }
        v91 = env;
        v463 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_128;
        }
        v139 = NativeSupport.raw(a1, 4, Class.class, 0);
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_128;
        }
        NativeSupport.raw(a1, v139, 0, Object.class);
        v142 = env;
        NativeSupport.raw(a1, v139, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        v91 = env;
        v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v139[2] = v147;
        v139[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_56;
        }
        v151 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v21 = env;
        v153 = NativeSupport.raw(a1, 3, Object.class, 0, v139, v129);
        v153[0] = v121;
        v153[1] = "g";
        v153[2] = v151;
        v460 = InternalUtil.invokeMethodHandle();
        v460 = InternalUtil.spreadOf();
        v159 = NewGlobalRef(v460);
        v460 = sub_46EF4360ED20(a1, 24289, v159);
        // label LABEL_83:
        v21 = env;
        v107 = NativeSupport.raw(a1, 4, Object.class, 0, v22);
        v107[0] = arg0;
        v107[1] = v33;
        v112 = Long.valueOf();
        v107[2] = v112;
        v113 = Long.valueOf();
        v107[3] = v113;
        v117 = InternalUtil.invokeSpread();
        v119 = v117.booleanValue();
        if ((v19 != 0) || (v119 != 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(24295, v460))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_306;
            }
            if (lookup == 0) {
                // goto LABEL_306;
            }
            v353 = Object.lookup();
            // goto LABEL_306;
            v336 = env;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v355 = NativeSupport.raw(a1, 3, Class.class, 0);
            v336 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v355, 0, MethodHandles.Lookup.class);
            v336 = env;
            if (String.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v355, 1, String.class);
            v336 = env;
            if (MethodType.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v355, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_306;
            }
            v362 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            if (ox.class == 0) {
                // goto LABEL_306;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_306;
            }
            v366 = env;
            if (self.findStatic == 0) {
                // goto LABEL_382;
            }
            v454 = NativeSupport.raw(a1, "a");
            v461 = v353.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            if (CNM.class == 0) {
                // goto LABEL_306;
            }
            v336 = env;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v369 = NativeSupport.raw(a1, 2, Class.class, 0, v454, v362);
            if (Long.class == 0) {
                // goto LABEL_306;
            }
            v373 = env;
            if (Long.TYPE == 0) {
                // label LABEL_383:
                v351 = NativeSupport.raw(a1);
                // label LABEL_377:
                v440 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_221;
                }
                if ((NativeSupport.raw(a1, v351, Pl.class)) == 0) {
                    if ((v351 instanceof Pl) != 0) {
                        // goto LABEL_207;
                    }
                    // goto LABEL_221;
                }
                // goto LABEL_169;
            }
            v375 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v369[0] = v375;
            v369[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_306;
            }
            v378 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            v336 = env;
            if (Object.class == 0) {
                // goto LABEL_376;
            }
            v380 = NativeSupport.raw(a1, 3, Object.class, 0, v369);
            v380[0] = v353;
            v380[1] = "\u00ce";
            v380[2] = v378;
            if (InternalUtil.class == 0) {
                // goto LABEL_306;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_306;
            }
            v460 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_306;
            }
            v460 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_306;
            }
            v386 = NewGlobalRef(v460);
            v460 = sub_46EF4360ED20(a1, 24295, v386);
        }
        v336 = env;
        if (Object.class == 0) {
            // goto LABEL_376;
        }
        v337 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_306;
        }
        if (Long.class == 0) {
            // goto LABEL_306;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_306;
        }
        v343 = Long.valueOf();
        v337[0] = v343;
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        v344 = Long.valueOf();
        v337[1] = v344;
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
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
        v348 = InternalUtil.invokeSpread();
        v350 = env;
        if (NativeSupport.hasException()) {
            v351 = NativeSupport.raw(a1);
            // goto LABEL_377;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_306;
        }
        if (((int)(NativeSupport.raw(24298, v460))) != 0) {
            // label LABEL_362:
            v336 = env;
            v426 = NativeSupport.raw(a1, 4, Object.class, 0, v337);
            v426[0] = arg0;
            v426[1] = v348;
            v432 = Long.valueOf();
            v426[2] = v432;
            v433 = Long.valueOf();
            v426[3] = v433;
            v437 = InternalUtil.invokeSpread();
            v437.booleanValue();
            return false;
            // goto LABEL_306;
            // goto LABEL_376;
        }
        // label LABEL_306:
        v351 = NativeSupport.exceptionOccurred();
        // goto LABEL_377;
        v336 = env;
        if (Class.class == 0) {
            // goto LABEL_376;
        }
        v389 = NativeSupport.raw(a1, 3, Class.class, 0);
        v336 = env;
        // label LABEL_376:
        v351 = NativeSupport.raw(a1);
        // goto LABEL_377;
        NativeSupport.raw(a1, v389, 2, v392);
        if (methodType == 0) {
            // goto LABEL_306;
        }
        v395 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        if (ox.class == 0) {
            // goto LABEL_306;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_306;
        }
        v366 = env;
        NativeSupport.raw(a1, "a");
        v461 = v461.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        if (Boolean.class == 0) {
            // goto LABEL_306;
        }
        v373 = env;
        v464 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v336 = env;
        if (Class.class == 0) {
            // goto LABEL_376;
        }
        v405 = NativeSupport.raw(a1, 4, Class.class, 0);
        v336 = env;
        if (Object.class == 0) {
            // goto LABEL_376;
        }
        NativeSupport.raw(a1, v405, 0, Object.class);
        v405[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_306;
        }
        v373 = env;
        v412 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v405[2] = v412;
        v405[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_306;
        }
        v415 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_306;
        }
        v336 = env;
        v417 = NativeSupport.raw(a1, 3, Object.class, 0, v405, v395);
        v417[0] = v461;
        v417[1] = "g";
        v417[2] = v415;
        v460 = InternalUtil.invokeMethodHandle();
        v460 = InternalUtil.spreadOf();
        v423 = NewGlobalRef(v460);
        v460 = sub_46EF4360ED20(a1, 24298, v423);
        // goto LABEL_362;
        // goto LABEL_306;
        // goto LABEL_376;
        // goto LABEL_383;
        // label LABEL_382:
        v351 = NativeSupport.raw(a1);
        // goto LABEL_377;
        // goto LABEL_56;
        // goto LABEL_128;
        // goto LABEL_56;
        // goto LABEL_128;
        // goto LABEL_267;
        // label LABEL_254:
        v36 = NativeSupport.raw(a1);
        // goto LABEL_129;
    }

    // native EA: 0x46ef3e64d310  (([Ljava/lang/Object;)La/i9;)
    // lift confidence: low
    private static i9 C(Object[] arg0) {
            byte v10;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v45;
            long v51;
            long v52;
            long v56;
            long v59;
            long v61;
            long v62;
            long v68;
            long v69;
            long v74;
            long v75;
            long v77;
            long v79;
            long v82;
            long v87;
            long v93;
            long v96;
            long v104;
            long v106;
            long v112;
            long v114;
            long v116;
            long v119;
            long v124;
            long v130;
            long v136;
            long v139;
            long v141;
            long v145;
            long v148;
            long v151;
            long v156;
            long v159;
            long v162;
            long v171;
            long v173;
            long v179;
            long v185;
            long v187;
            long v190;
            long v193;
            long v195;
            long v199;
            long v206;
            long v209;
            long v211;
            long v217;
            long v220;
            long v222;
            long v228;
            long v229;
            long v233;
            long v234;
            long v239;
            long v241;
            long v247;
            long v252;
            long v261;
            long v263;
            long v269;
            long v278;
            long v281;
            long v282;
            long v283;
            long v284;

        if (arg0 == 0) {
            // goto LABEL_198;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_199;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_66:
            // goto LABEL_199;
        }
        if (arg0[1] == 0) {
            // label LABEL_198:
            // label LABEL_199:
            return null;
        }
        arg0[1].longValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // goto LABEL_67;
        }
        if (((int)(NativeSupport.raw(24290, v281))) == 0) {
            v77 = Object.lookup();
            return null;
            v79 = new Class[3];
            v82 = env;
            NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v87 = MethodType.methodType();
            v77.findStatic();
            return null;
            v93 = new Class[3];
            v96 = env;
            NativeSupport.raw(a1, v93, 0, Object.class);
            v93[1] = Long.TYPE;
            v93[2] = Long.TYPE;
            v104 = MethodType.methodType();
            v106 = new Object[3];
            v106[0] = v77;
            v106[1] = "g";
            v106[2] = v104;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 24290, v112);
        }
        v19 = new Object[3];
        v19[0] = arg0[3];
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24291, v281))) == 0) {
            v114 = Object.lookup();
            return null;
            v116 = new Class[3];
            v119 = env;
            NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
            v116[1] = String.class;
            v116[2] = MethodType.class;
            v124 = MethodType.methodType();
            v282 = v114.findStatic();
            return null;
            v130 = new Class[2];
            v136 = GetStaticObjectField(Long.class);
            v130[0] = v136;
            v130[1] = Long.TYPE;
            v139 = MethodType.methodType();
            v141 = new Object[3];
            v141[0] = v114;
            v141[1] = "\u00cb";
            v141[2] = v139;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 24291, v145);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        v41 = InternalUtil.invokeSpread();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof tt) == 0) {
            // label LABEL_67:
            // goto LABEL_66;
        }
        if (((int)(NativeSupport.raw(24292, v281))) == 0) {
            v283 = Object.lookup();
            return null;
            v148 = new Class[3];
            v151 = env;
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            v148[1] = String.class;
            v148[2] = MethodType.class;
            v156 = MethodType.methodType();
            return null;
            v284 = v283.findStatic();
            v159 = new Class[4];
            v159[0] = Object.class;
            v162 = env;
            NativeSupport.raw(a1, v159, 1, Object.class);
            v159[2] = Long.TYPE;
            v159[3] = Long.TYPE;
            v171 = MethodType.methodType();
            v173 = new Object[3];
            v173[0] = v283;
            v173[1] = "g";
            v173[2] = v171;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v179 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 24292, v179);
        }
        v45 = new Object[4];
        v45[0] = arg0[2];
        v45[1] = v29;
        v51 = Long.valueOf();
        v45[2] = v51;
        v52 = Long.valueOf();
        v45[3] = v52;
        v56 = InternalUtil.invokeSpread();
        if (arg0.length <= 0) {
            // goto LABEL_152;
        }
        v59 = env;
        if (bf.class == 0) {
            // goto LABEL_183;
        }
        if ((NativeSupport.raw(a1, arg0[0], bf.class)) == 0) {
            // label LABEL_152:
            v59 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_154;
            // goto LABEL_183;
        }
        if (((int)(NativeSupport.raw(24296, v281))) != 0) {
            // goto LABEL_54;
        }
        // label LABEL_154:
        v75 = NativeSupport.exceptionOccurred();
        // goto LABEL_184;
        v61 = env;
        if (Class.class == 0) {
            // goto LABEL_233;
        }
        v187 = NativeSupport.raw(a1, 3, Class.class, 0);
        v61 = env;
        // label LABEL_233:
        v75 = NativeSupport.raw(a1);
        // goto LABEL_184;
        NativeSupport.raw(a1, v187, 2, v190);
        if (methodType == 0) {
            // goto LABEL_154;
        }
        v193 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_154;
        }
        // goto LABEL_154;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_154;
        }
        v195 = env;
        v278 = NativeSupport.raw(a1, "a");
        v283 = v185.findStatic();
        // goto LABEL_154;
        v61 = env;
        if (Class.class == 0) {
            // goto LABEL_233;
        }
        v199 = NativeSupport.raw(a1, 4, Class.class, 0, v278, v193, MethodHandles.Lookup.class);
        v61 = env;
        if (Object.class == 0) {
            // goto LABEL_233;
        }
        NativeSupport.raw(a1, v199, 0, Object.class);
        v199[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_154;
        }
        v59 = env;
        v206 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v199[2] = v206;
        v199[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_154;
        }
        v209 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_154;
        }
        v61 = env;
        v211 = NativeSupport.raw(a1, 3, Object.class, 0, v199);
        v211[0] = v185;
        v211[1] = "g";
        v211[2] = v209;
        v281 = InternalUtil.invokeMethodHandle();
        v281 = InternalUtil.spreadOf();
        v217 = NewGlobalRef(v281);
        v281 = sub_46EF4360ED20(a1, 24296, v217);
        // label LABEL_54:
        v61 = env;
        v62 = NativeSupport.raw(a1, 4, Object.class, 0, v45);
        v62[0] = arg0[0];
        v62[1] = v29;
        v68 = Long.valueOf();
        v62[2] = v68;
        v69 = Long.valueOf();
        v62[3] = v69;
        InternalUtil.invokeSpread();
        v74 = env;
        if (NativeSupport.hasException()) {
            v75 = NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return null;
        }
        // goto LABEL_154;
        // goto LABEL_233;
        // goto LABEL_154;
        // goto LABEL_233;
        // label LABEL_183:
        v75 = NativeSupport.raw(a1);
        // goto LABEL_184;
        v75 = NativeSupport.raw(a1);
        // label LABEL_184:
        v220 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
            // label LABEL_203:
            v234 = env;
            // goto LABEL_204;
        }
        if (((int)(NativeSupport.raw(24299, v281))) == 0) {
            v239 = Object.lookup();
            return null;
            v241 = new Class[3];
            v241[0] = MethodHandles.Lookup.class;
            v241[1] = String.class;
            v241[2] = MethodType.class;
            v247 = MethodType.methodType();
            return null;
            v283 = v239.findStatic();
            return null;
            v252 = new Class[3];
            v252[0] = Object.class;
            v252[1] = Long.TYPE;
            v252[2] = Long.TYPE;
            v261 = MethodType.methodType();
            v263 = new Object[3];
            v263[0] = v239;
            v263[1] = "\u00cb";
            v263[2] = v261;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v269 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 24299, v269);
        }
        v222 = new Object[3];
        v222[0] = v75;
        v228 = Long.valueOf();
        v222[1] = v228;
        v229 = Long.valueOf();
        v222[2] = v229;
        v233 = InternalUtil.invokeSpread();
        if (v233 != 0) {
            v234 = env;
            // label LABEL_204:
            NativeSupport.raw(a1, v233);
            return null;
        }
        // goto LABEL_198;
    }

    // native EA: 0x46ef3e650290  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean q(Object[] arg0) {
            byte v12;
            long v15;
            long v21;
            long v26;
            long v27;
            long v28;
            long v32;
            long v37;
            long v38;
            long v41;
            long v44;
            long v49;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v74;
            long v75;
            long v81;
            long v82;
            long v86;
            long v88;
            long v89;
            long v90;
            long v92;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v108;
            long v109;
            long v111;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            long v128;
            long v129;
            long v132;
            long v134;
            long v137;
            long v138;
            long v141;
            long v145;
            long v147;
            long v152;
            long v153;
            long v158;
            long v160;
            long v164;
            long v165;
            long v167;
            long v168;
            long v174;
            long v176;
            long v178;
            long v182;
            long v185;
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
            long v231;
            long v232;
            long v238;
            long v239;
            long v243;
            long v245;
            long v246;
            long v248;
            long v250;
            long v257;
            long v259;
            long v264;
            long v265;
            long v270;
            long v272;
            long v276;
            long v277;
            long v280;
            long v286;
            long v287;
            long v291;
            long v294;
            long v296;
            long v303;
            long v308;
            long v311;
            long v319;
            long v321;
            long v327;
            long v330;
            long v336;
            long v337;
            long v341;
            byte v343;
            long v346;
            long v348;
            long v350;
            long v351;
            long v357;
            long v359;
            long v364;
            long v369;
            long v371;
            long v374;
            long v376;
            long v382;
            long v384;
            long v385;
            long v391;
            long v392;
            long v397;
            long v400;
            long v402;
            long v408;
            long v412;
            long v419;
            long v422;
            long v424;
            long v430;
            long v433;
            long v439;
            long v440;
            long v445;
            long v447;
            long v450;
            long v456;
            long v462;
            long v464;
            long v468;
            long v472;
            long v474;
            long v479;
            long v480;
            long v484;
            long v486;
            long v488;
            long v494;
            long v496;
            long v498;
            long v504;
            long v507;
            long v513;
            long v519;
            long v521;
            long v524;
            long v527;
            long v529;
            long v530;
            long v532;
            long v537;
            long v539;
            long v545;
            long v547;
            long v548;
            long v553;
            long v556;
            long v558;
            long v564;
            long v567;
            long v570;
            long v576;
            long v577;
            long v581;
            byte v583;
            long v584;
            long v590;
            long v592;
            long v594;
            long v600;
            long v605;
            long v614;
            long v616;
            long v622;
            long v624;
            long v630;
            long v631;
            long v635;
            long v637;
            long v644;
            long v649;
            long v659;
            long v661;
            long v665;
            long v668;
            long v673;
            long v674;
            long v679;
            long v681;
            long v682;
            long v689;
            long v691;
            long v696;
            long v698;
            long v704;
            long v707;
            long v709;
            long v715;
            long v718;
            long v724;
            long v725;
            long v729;
            long v731;
            long v734;
            long v736;
            long v743;
            long v747;
            long v756;
            long v758;
            long v764;
            long v766;
            long v771;
            long v772;
            long v779;
            long v781;
            long v783;
            long v785;
            long v789;
            long v792;
            long v806;
            long v807;
            long v808;
            long v809;
            long v810;

        if (arg0 == 0) {
            // goto LABEL_239;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_240;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // label LABEL_664:
            // goto LABEL_665;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // label LABEL_665:
            // label LABEL_240:
            return false;
        }
        if (arg0[1] == 0) {
            // label LABEL_239:
            // goto LABEL_240;
        }
        v15 = arg0[1].longValue();
        if (((int)(NativeSupport.raw(24302, v806))) == 0) {
            v807 = Object.lookup();
            return false;
            v41 = new Class[3];
            v44 = env;
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v49 = MethodType.methodType();
            v807 = v807.findStatic();
            return false;
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v807;
            v64[1] = "\u00cb";
            v64[2] = v62;
            v806 = InternalUtil.invokeMethodHandle();
            v806 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v806);
            v806 = sub_46EF4360ED20(a1, 24302, v70);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = v15 ^ ox.a;
        v28 = Long.valueOf();
        v21[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (arg0.length <= 4) {
            // goto LABEL_28;
        }
        v37 = env;
        if (i9.class == 0) {
            // goto LABEL_72;
        }
        if ((NativeSupport.raw(a1, arg0[4], i9.class)) == 0) {
            // label LABEL_28:
            v37 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_30:
            v38 = NativeSupport.exceptionOccurred();
            // label LABEL_73:
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_710;
            }
            if ((NativeSupport.raw(a1, v38, Pl.class)) == 0) {
                // goto LABEL_711;
            }
            // label LABEL_75:
            if (((int)(NativeSupport.raw(24310, v806))) != 0) {
                // goto LABEL_76;
            }
            if (Object.class == 0) {
                // goto LABEL_90;
            }
            if (lookup == 0) {
                // goto LABEL_90;
            }
            v111 = Object.lookup();
            // goto LABEL_90;
            v137 = env;
            if (Class.class == 0) {
                // goto LABEL_141;
            }
            v138 = NativeSupport.raw(a1, 3, Class.class, 0);
            v137 = env;
            // label LABEL_141:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_91;
            NativeSupport.raw(a1, v138, 2, v141);
            if (methodType == 0) {
                // goto LABEL_90;
            }
            v145 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            // goto LABEL_90;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_90;
            }
            v147 = env;
            if (self.findStatic == 0) {
                v109 = NativeSupport.raw(a1);
                // goto LABEL_91;
            }
            v779 = NativeSupport.raw(a1, "a");
            v111.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            if (Pl.class == 0) {
                // goto LABEL_416;
            }
            v152 = env;
            v153 = NativeSupport.raw(a1, 3, Class.class, 0, v779, v145);
            v152 = env;
            NativeSupport.raw(a1, v153, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_140:
                v165 = NativeSupport.exceptionOccurred();
                // goto LABEL_436;
            }
            v158 = env;
            if (Long.TYPE == 0) {
                v165 = NativeSupport.raw(a1);
                // goto LABEL_436;
            }
            v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v153[1] = v160;
            v153[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_140;
            }
            v164 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_140;
            }
            v152 = env;
            v488 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
            v488[0] = v111;
            v488[1] = "\u00cb";
            v488[2] = v164;
            v806 = InternalUtil.invokeMethodHandle();
            v806 = InternalUtil.spreadOf();
            v494 = NewGlobalRef(v806);
            v806 = sub_46EF4360ED20(a1, 24310, v494);
            // label LABEL_76:
            v94 = env;
            if (Object.class == 0) {
                v90 = NativeSupport.raw(a1);
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_710;
                }
                if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                    // goto LABEL_711;
                }
                // goto LABEL_93;
            }
            v95 = NativeSupport.raw(a1, 3, Object.class, 0);
            v95[0] = v90;
            v101 = Long.valueOf();
            v95[1] = v101;
            v102 = Long.valueOf();
            v95[2] = v102;
            v106 = InternalUtil.invokeSpread();
            v108 = env;
            if (NativeSupport.hasException()) {
                v109 = NativeSupport.raw(a1);
                // label LABEL_91:
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_710;
                }
                if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                    // goto LABEL_711;
                }
                // goto LABEL_93;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v106 != 0) {
                    Throw(v106);
                } else {
                    v447 = env;
                    if (NullPointerException.class == 0) {
                        v109 = NativeSupport.raw(a1);
                        // goto LABEL_91;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_90:
            v109 = NativeSupport.exceptionOccurred();
            // goto LABEL_91;
            // goto LABEL_140;
            v165 = NativeSupport.raw(a1);
            // label LABEL_436:
            if ((v165 instanceof Pl) == 0) {
                // goto LABEL_711;
            }
            // goto LABEL_93;
            // label LABEL_72:
            v38 = NativeSupport.raw(a1);
            // goto LABEL_73;
        }
        if (((int)(NativeSupport.raw(24303, v806))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            if (lookup == 0) {
                // goto LABEL_109;
            }
            v807 = Object.lookup();
            // goto LABEL_109;
            v167 = env;
            if (Class.class == 0) {
                // goto LABEL_414;
            }
            v168 = NativeSupport.raw(a1, 3, Class.class, 0);
            v167 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_414;
            }
            NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
            v167 = env;
            if (String.class == 0) {
                // goto LABEL_414;
            }
            NativeSupport.raw(a1, v168, 1, String.class);
            v167 = env;
            if (MethodType.class == 0) {
                // goto LABEL_414;
            }
            NativeSupport.raw(a1, v168, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_109;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v176 = env;
            if (self.findStatic == 0) {
                // goto LABEL_415;
            }
            v781 = NativeSupport.raw(a1, "a");
            v809 = v807.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (CPl.class == 0) {
                // goto LABEL_109;
            }
            v167 = env;
            if (Class.class == 0) {
                // goto LABEL_414;
            }
            v178 = NativeSupport.raw(a1, 2, Class.class, 0, v781, v174);
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            v182 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_427;
            }
            v185 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v178[0] = v185;
            v178[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v188 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v167 = env;
            if (Object.class == 0) {
                // goto LABEL_414;
            }
            v190 = NativeSupport.raw(a1, 3, Object.class, 0, v178);
            v190[0] = v807;
            v190[1] = "\u00ce";
            v190[2] = v188;
            if (InternalUtil.class == 0) {
                // goto LABEL_109;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_109;
            }
            v806 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_109;
            }
            v806 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v196 = NewGlobalRef(v806);
            v806 = sub_46EF4360ED20(a1, 24303, v196);
        }
        v74 = env;
        if (Object.class == 0) {
            // label LABEL_374:
            v38 = NativeSupport.raw(a1);
            // goto LABEL_73;
        }
        v75 = NativeSupport.raw(a1, 2, Object.class, 0, v21);
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_30;
        }
        v81 = Long.valueOf();
        v75[0] = v81;
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        v82 = Long.valueOf();
        v75[1] = v82;
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_30;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_30;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_30;
        }
        v86 = InternalUtil.invokeSpread();
        v88 = env;
        if (NativeSupport.hasException()) {
            v89 = NativeSupport.raw(a1);
            // goto LABEL_110;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_109;
        }
        if (((int)(NativeSupport.raw(24307, v806))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            if (lookup == 0) {
                // goto LABEL_109;
            }
            v807 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (CallSite.class == 0) {
                // goto LABEL_109;
            }
            v167 = env;
            if (Class.class == 0) {
                // goto LABEL_414;
            }
            v450 = NativeSupport.raw(a1, 3, Class.class, 0);
            v167 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_414;
            }
            NativeSupport.raw(a1, v450, 0, MethodHandles.Lookup.class);
            v167 = env;
            if (String.class == 0) {
                // goto LABEL_414;
            }
            NativeSupport.raw(a1, v450, 1, String.class);
            v167 = env;
            if (MethodType.class == 0) {
                // goto LABEL_414;
            }
            NativeSupport.raw(a1, v450, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_109;
            }
            v456 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (ox.class == 0) {
                // goto LABEL_109;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v176 = env;
            NativeSupport.raw(a1, "a");
            v809 = v807.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (Boolean.class == 0) {
                // goto LABEL_109;
            }
            v182 = env;
            v810 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v167 = env;
            v462 = NativeSupport.raw(a1, 4, Class.class, 0);
            v167 = env;
            NativeSupport.raw(a1, v462, 0, Object.class);
            v464 = env;
            NativeSupport.raw(a1, v462, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            v182 = env;
            v468 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v462[2] = v468;
            v462[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v472 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v167 = env;
            v474 = NativeSupport.raw(a1, 3, Object.class, 0, v462, v456);
            v474[0] = v807;
            v474[1] = "g";
            v474[2] = v472;
            v806 = InternalUtil.invokeMethodHandle();
            v806 = InternalUtil.spreadOf();
            v479 = NewGlobalRef(v806);
            v806 = sub_46EF4360ED20(a1, 24307, v479);
            // goto LABEL_276;
            // label LABEL_109:
            v89 = NativeSupport.exceptionOccurred();
            // goto LABEL_110;
            // goto LABEL_414;
            // goto LABEL_427;
            // label LABEL_414:
            v89 = NativeSupport.raw(a1);
            // goto LABEL_110;
            // label LABEL_427:
            v89 = NativeSupport.raw(a1);
            // label LABEL_110:
            v132 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v89, Pl.class)) != 0) {
                    // goto LABEL_75;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_121:
            Throw(v89);
            return false;
            // label LABEL_415:
            v89 = NativeSupport.raw(a1);
            // goto LABEL_110;
        }
        // label LABEL_276:
        v74 = env;
        if (Object.class == 0) {
            // goto LABEL_374;
        }
        v330 = NativeSupport.raw(a1, 4, Object.class, 0, v75);
        v330[0] = arg0[4];
        v330[1] = v86;
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_30;
        }
        v336 = Long.valueOf();
        v330[2] = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        v337 = Long.valueOf();
        v330[3] = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_30;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_30;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_30;
        }
        v341 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if (Boolean.class == 0) {
            // goto LABEL_30;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_30;
        }
        v343 = v341.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if ((v32 != 0) || (v343 == 0)) {
            return false;
        }
        if (arg0.length <= 0) {
            // goto LABEL_465;
        }
        v346 = env;
        if (bf.class == 0) {
            // label LABEL_468:
            v519 = NativeSupport.raw(a1);
            // goto LABEL_469;
        }
        if ((NativeSupport.raw(a1, arg0[0], bf.class)) == 0) {
            // label LABEL_465:
            v346 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_467:
            v519 = NativeSupport.exceptionOccurred();
            // goto LABEL_469;
            // goto LABEL_468;
        }
        if (((int)(NativeSupport.raw(24311, v806))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            if (lookup == 0) {
                // goto LABEL_475;
            }
            v348 = Object.lookup();
            // goto LABEL_475;
            v350 = env;
            if (Class.class == 0) {
                // goto LABEL_463;
            }
            v351 = NativeSupport.raw(a1, 3, Class.class, 0);
            v350 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_463;
            }
            NativeSupport.raw(a1, v351, 0, MethodHandles.Lookup.class);
            v350 = env;
            if (String.class == 0) {
                // goto LABEL_463;
            }
            NativeSupport.raw(a1, v351, 1, String.class);
            v350 = env;
            if (MethodType.class == 0) {
                // goto LABEL_463;
            }
            NativeSupport.raw(a1, v351, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_475;
            }
            v357 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            // goto LABEL_475;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_475;
            }
            v359 = env;
            if (self.findStatic == 0) {
                // goto LABEL_462;
            }
            v789 = NativeSupport.raw(a1, "a");
            v808 = v348.findStatic();
            // goto LABEL_475;
            v350 = env;
            if (Class.class == 0) {
                // goto LABEL_463;
            }
            v364 = NativeSupport.raw(a1, 3, Class.class, 0, v789, v357);
            v350 = env;
            if (Object.class == 0) {
                // goto LABEL_463;
            }
            NativeSupport.raw(a1, v364, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_475;
            }
            v369 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_472;
            }
            v371 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v364[1] = v371;
            v364[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_475;
            }
            v374 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            v350 = env;
            if (Object.class == 0) {
                // goto LABEL_463;
            }
            v376 = NativeSupport.raw(a1, 3, Object.class, 0, v364);
            v376[0] = v348;
            v376[1] = "g";
            v376[2] = v374;
            if (InternalUtil.class == 0) {
                // goto LABEL_475;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_475;
            }
            v806 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_475;
            }
            v806 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            v382 = NewGlobalRef(v806);
            v806 = sub_46EF4360ED20(a1, 24311, v382);
        }
        v384 = env;
        if (Object.class == 0) {
            // label LABEL_473:
            v519 = NativeSupport.raw(a1);
            // label LABEL_469:
            v521 = env;
            if ((NativeSupport.raw(a1, v519, Pl.class)) == 0) {
                v225 = env;
                // label LABEL_185:
                if ((NativeSupport.raw(a1, v519, Pl.class)) == 0) {
                    // goto LABEL_711;
                }
                // goto LABEL_190;
            }
            // label LABEL_93:
            if (((int)(NativeSupport.raw(24321, v806))) != 0) {
                // goto LABEL_94;
            }
            if (Object.class == 0) {
                // goto LABEL_116;
            }
            if (lookup == 0) {
                // goto LABEL_116;
            }
            v134 = Object.lookup();
            // goto LABEL_116;
            v114 = env;
            if (Class.class == 0) {
                // goto LABEL_187;
            }
            v198 = NativeSupport.raw(a1, 3, Class.class, 0);
            v114 = env;
            // label LABEL_187:
            v129 = NativeSupport.raw(a1);
            // goto LABEL_188;
            NativeSupport.raw(a1, v198, 2, v201);
            if (methodType == 0) {
                // goto LABEL_116;
            }
            v205 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            // goto LABEL_116;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_116;
            }
            v207 = env;
            if (self.findStatic == 0) {
                v129 = NativeSupport.raw(a1);
                // goto LABEL_188;
            }
            v783 = NativeSupport.raw(a1, "a");
            v134.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (Pl.class == 0) {
                // goto LABEL_416;
            }
            v212 = env;
            v213 = NativeSupport.raw(a1, 3, Class.class, 0, v783, v205);
            v212 = env;
            NativeSupport.raw(a1, v213, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_447;
            }
            v218 = env;
            if (Long.TYPE == 0) {
                v496 = NativeSupport.raw(a1);
                // goto LABEL_448;
            }
            v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v213[1] = v220;
            v213[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_447;
            }
            v224 = Object.methodType();
            if (NativeSupport.hasException()) {
                // label LABEL_184:
                v90 = NativeSupport.exceptionOccurred();
                v225 = env;
                // goto LABEL_185;
            }
            v212 = env;
            v498 = NativeSupport.raw(a1, 3, Object.class, 0, v213);
            v498[0] = v134;
            v498[1] = "\u00cb";
            v498[2] = v224;
            v806 = InternalUtil.invokeMethodHandle();
            v806 = InternalUtil.spreadOf();
            v504 = NewGlobalRef(v806);
            v806 = sub_46EF4360ED20(a1, 24321, v504);
            // label LABEL_94:
            v114 = env;
            v115 = NativeSupport.raw(a1, 3, Object.class, 0);
            v115[0] = v90;
            v121 = Long.valueOf();
            v115[1] = v121;
            v122 = Long.valueOf();
            v115[2] = v122;
            v126 = InternalUtil.invokeSpread();
            v128 = env;
            if (NativeSupport.hasException()) {
                v129 = NativeSupport.raw(a1);
                // label LABEL_188:
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_710;
                }
                if ((NativeSupport.raw(a1, v129, Pl.class)) == 0) {
                    // goto LABEL_711;
                }
                // label LABEL_190:
                if (((int)(NativeSupport.raw(24330, v806))) != 0) {
                    // goto LABEL_191;
                }
                if (Object.class == 0) {
                    // goto LABEL_205;
                }
                if (lookup == 0) {
                    // goto LABEL_205;
                }
                v248 = Object.lookup();
                // goto LABEL_205;
                v231 = env;
                if (Class.class == 0) {
                    // goto LABEL_225;
                }
                v250 = NativeSupport.raw(a1, 3, Class.class, 0);
                v231 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v250, 0, MethodHandles.Lookup.class);
                v231 = env;
                if (String.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v250, 1, String.class);
                v231 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, v250, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_205;
                }
                v257 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                // goto LABEL_205;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_205;
                }
                v259 = env;
                if (self.findStatic == 0) {
                    v246 = NativeSupport.raw(a1);
                    // goto LABEL_226;
                }
                v785 = NativeSupport.raw(a1, "a");
                v248.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_205:
                    v246 = NativeSupport.exceptionOccurred();
                    // goto LABEL_226;
                }
                v264 = env;
                v265 = NativeSupport.raw(a1, 3, Class.class, 0, v785, v257);
                v264 = env;
                NativeSupport.raw(a1, v265, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_224:
                    v277 = NativeSupport.exceptionOccurred();
                    // goto LABEL_459;
                }
                v270 = env;
                if (Long.TYPE == 0) {
                    v277 = NativeSupport.raw(a1);
                    // goto LABEL_459;
                }
                v272 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v265[1] = v272;
                v265[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_224;
                }
                v276 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                v264 = env;
                v507 = NativeSupport.raw(a1, 3, Object.class, 0, v265);
                v507[0] = v248;
                v507[1] = "\u00cb";
                v507[2] = v276;
                v806 = InternalUtil.invokeMethodHandle();
                v806 = InternalUtil.spreadOf();
                v513 = NewGlobalRef(v806);
                v806 = sub_46EF4360ED20(a1, 24330, v513);
                // label LABEL_191:
                v231 = env;
                v232 = NativeSupport.raw(a1, 3, Object.class, 0);
                v232[0] = v129;
                if (Long.class == 0) {
                    // goto LABEL_205;
                }
                if (Long.class == 0) {
                    // goto LABEL_205;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_205;
                }
                v238 = Long.valueOf();
                v232[1] = v238;
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                v239 = Long.valueOf();
                v232[2] = v239;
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
                v243 = InternalUtil.invokeSpread();
                v245 = env;
                if (NativeSupport.hasException()) {
                    v246 = NativeSupport.raw(a1);
                    // goto LABEL_226;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_205;
                }
                if (v243 != 0) {
                    Throw(v243);
                    // goto LABEL_205;
                }
                v486 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_205;
                v246 = NativeSupport.raw(a1);
                // label LABEL_226:
                v92 = env;
                if ((NativeSupport.raw(a1, v246, Pl.class)) != 0) {
                    // label LABEL_228:
                    if (((int)(NativeSupport.raw(24334, v806))) == 0) {
                        v294 = Object.lookup();
                        return false;
                        v296 = new Class[3];
                        v296[0] = MethodHandles.Lookup.class;
                        v296[1] = String.class;
                        v296[2] = MethodType.class;
                        v303 = MethodType.methodType();
                        return false;
                        v294.findStatic();
                        return false;
                        v308 = new Class[3];
                        v311 = env;
                        NativeSupport.raw(a1, v308, 0, Object.class);
                        v308[1] = Long.TYPE;
                        v308[2] = Long.TYPE;
                        v319 = MethodType.methodType();
                        v321 = new Object[3];
                        v321[0] = v294;
                        v321[1] = "\u00cb";
                        v321[2] = v319;
                        v806 = InternalUtil.invokeMethodHandle();
                        v806 = InternalUtil.spreadOf();
                        v327 = NewGlobalRef(v806);
                        v806 = sub_46EF4360ED20(a1, 24334, v327);
                    }
                    v280 = new Object[3];
                    v280[0] = v246;
                    v286 = Long.valueOf();
                    v280[1] = v286;
                    v287 = Long.valueOf();
                    v280[2] = v287;
                    v291 = InternalUtil.invokeSpread();
                    // goto LABEL_238;
                    return false;
                }
                // label LABEL_711:
                v480 = env;
                // goto LABEL_712;
                // label LABEL_710:
                NativeSupport.raw(a1);
                // goto LABEL_711;
                // label LABEL_225:
                v246 = NativeSupport.raw(a1);
                // goto LABEL_226;
                // goto LABEL_224;
                v277 = NativeSupport.raw(a1);
                // label LABEL_459:
                if ((v277 instanceof v308) != 0) {
                    // goto LABEL_228;
                }
                // goto LABEL_711;
                // label LABEL_416:
                v291 = NativeSupport.exceptionOccurred();
                // label LABEL_417:
                v480 = env;
                // label LABEL_712:
                NativeSupport.raw(a1, v291);
                return false;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v126 != 0) {
                    Throw(v126);
                } else {
                    v484 = env;
                    if (NullPointerException.class == 0) {
                        v129 = NativeSupport.raw(a1);
                        // goto LABEL_188;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_116:
            v129 = NativeSupport.exceptionOccurred();
            // goto LABEL_188;
            // goto LABEL_187;
            // goto LABEL_184;
            // label LABEL_447:
            v496 = NativeSupport.exceptionOccurred();
            // label LABEL_448:
            if ((v496 instanceof v308) == 0) {
                // goto LABEL_711;
            }
            // goto LABEL_190;
            v496 = NativeSupport.raw(a1);
            // goto LABEL_448;
            // label LABEL_538:
            NativeSupport.raw(a1);
            // goto LABEL_711;
        }
        v385 = NativeSupport.raw(a1, 3, Object.class, 0);
        v385[0] = arg0[3];
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_467;
        }
        v391 = Long.valueOf();
        v385[1] = v391;
        if (NativeSupport.hasException()) {
            // goto LABEL_475;
        }
        v392 = Long.valueOf();
        v385[2] = v392;
        if (NativeSupport.hasException()) {
            // goto LABEL_475;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_467;
        }
        v808 = InternalUtil.invokeSpread();
        v397 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_373:
            v445 = NativeSupport.raw(a1);
            // goto LABEL_476;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_475;
        }
        if (((int)(NativeSupport.raw(24314, v806))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            if (lookup == 0) {
                // goto LABEL_475;
            }
            v400 = Object.lookup();
            // goto LABEL_475;
            v350 = env;
            if (Class.class == 0) {
                // goto LABEL_463;
            }
            v402 = NativeSupport.raw(a1, 3, Class.class, 0);
            v350 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_463;
            }
            NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
            v350 = env;
            if (String.class == 0) {
                // goto LABEL_463;
            }
            NativeSupport.raw(a1, v402, 1, String.class);
            v350 = env;
            if (MethodType.class == 0) {
                // goto LABEL_463;
            }
            NativeSupport.raw(a1, v402, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_475;
            }
            v408 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            // goto LABEL_475;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_475;
            }
            v359 = env;
            v792 = NativeSupport.raw(a1, "a");
            v809 = v400.findStatic();
            // goto LABEL_475;
            v350 = env;
            if (Class.class == 0) {
                // goto LABEL_463;
            }
            v412 = NativeSupport.raw(a1, 4, Class.class, 0, v792, v408);
            v350 = env;
            if (Object.class == 0) {
                // goto LABEL_463;
            }
            NativeSupport.raw(a1, v412, 0, Object.class);
            v412[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_475;
            }
            v369 = env;
            v419 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v412[2] = v419;
            v412[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_475;
            }
            v422 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            v350 = env;
            v424 = NativeSupport.raw(a1, 3, Object.class, 0, v412);
            v424[0] = v400;
            v424[1] = "g";
            v424[2] = v422;
            if (InternalUtil.class == 0) {
                // goto LABEL_475;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_475;
            }
            v806 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_475;
            }
            v806 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_475;
            }
            v430 = NewGlobalRef(v806);
            v806 = sub_46EF4360ED20(a1, 24314, v430);
            // goto LABEL_363;
            // label LABEL_463:
            v445 = NativeSupport.raw(a1);
            // goto LABEL_476;
            // label LABEL_472:
            v445 = NativeSupport.raw(a1);
            // goto LABEL_476;
            // label LABEL_462:
            v445 = NativeSupport.raw(a1);
            // goto LABEL_476;
        }
        // label LABEL_363:
        v384 = env;
        if (Object.class == 0) {
            // goto LABEL_473;
        }
        v433 = NativeSupport.raw(a1, 4, Object.class, 0, v385);
        v433[0] = v308;
        v433[1] = v808;
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_467;
        }
        v439 = Long.valueOf();
        v433[2] = v439;
        if ((NativeSupport.hasException()) || (v440 = Long.valueOf(), v433[3] = v440, NativeSupport.hasException())) {
            // label LABEL_475:
            v445 = NativeSupport.exceptionOccurred();
            // label LABEL_476:
            v524 = env;
            if ((NativeSupport.raw(a1, v445, Pl.class)) != 0) {
                // goto LABEL_93;
            }
            if ((v445 instanceof Pl) != 0) {
                // goto LABEL_190;
            }
            // goto LABEL_121;
            // label LABEL_517:
            NativeSupport.raw(a1);
            // goto LABEL_121;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_467;
        }
        v807 = InternalUtil.invokeSpread();
        v397 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_475;
        }
        if (((int)(NativeSupport.raw(24327, v806))) != 0) {
            // goto LABEL_519;
        }
        if (Object.class == 0) {
            // goto LABEL_532;
        }
        if (lookup == 0) {
            // goto LABEL_532;
        }
        v527 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_509;
        }
        // label LABEL_532:
        v584 = NativeSupport.exceptionOccurred();
        // goto LABEL_534;
        v529 = env;
        if (Class.class == 0) {
            // label LABEL_533:
            v584 = NativeSupport.raw(a1);
            // label LABEL_534:
            v521 = env;
            if ((NativeSupport.raw(a1, v584, Pl.class)) == 0) {
                if ((v584 instanceof Pl) != 0) {
                    // goto LABEL_228;
                }
                // goto LABEL_711;
            }
            // goto LABEL_190;
            // goto LABEL_538;
        }
        v530 = NativeSupport.raw(a1, 3, Class.class, 0);
        v532 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_512;
        }
        NativeSupport.raw(a1, v530, 0, MethodHandles.Lookup.class);
        v532 = env;
        if (String.class == 0) {
            // goto LABEL_512;
        }
        NativeSupport.raw(a1, v530, 1, String.class);
        v532 = env;
        if (MethodType.class == 0) {
            // goto LABEL_512;
        }
        NativeSupport.raw(a1, v530, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_509;
        }
        v537 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_509;
        }
        // goto LABEL_509;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_509;
        }
        v539 = env;
        if (self.findStatic == 0) {
            v564 = NativeSupport.raw(a1);
            // goto LABEL_513;
        }
        NativeSupport.raw(a1, "a");
        v808 = v527.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_509;
        }
        if (Boolean.class == 0) {
            // goto LABEL_509;
        }
        v545 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_511:
            v564 = NativeSupport.raw(a1);
            // goto LABEL_513;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v532 = env;
        // label LABEL_512:
        v564 = NativeSupport.raw(a1);
        // label LABEL_513:
        v524 = env;
        if ((NativeSupport.raw(a1, v564, Pl.class)) != 0) {
            // goto LABEL_190;
        }
        if ((v564 instanceof Pl) != 0) {
            // goto LABEL_228;
        }
        // goto LABEL_121;
        // goto LABEL_517;
        NativeSupport.raw(a1, v547, 0, v548);
        if (Long.class == 0) {
            // label LABEL_509:
            v564 = NativeSupport.exceptionOccurred();
            // goto LABEL_513;
        }
        v545 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_511;
        }
        v553 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v547[1] = v553;
        v547[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_509;
        }
        v556 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_509;
        }
        v532 = env;
        if (Object.class == 0) {
            // goto LABEL_512;
        }
        v558 = NativeSupport.raw(a1, 3, Object.class, 0, v547, v537);
        v558[0] = v527;
        v558[1] = "g";
        v558[2] = v556;
        if (InternalUtil.class == 0) {
            // goto LABEL_509;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_509;
        }
        v806 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_509;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_509;
        }
        v806 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_509;
        }
        v567 = NewGlobalRef(v806);
        v806 = sub_46EF4360ED20(a1, 24327, v567);
        // label LABEL_519:
        v529 = env;
        if (Object.class == 0) {
            // goto LABEL_533;
        }
        v570 = NativeSupport.raw(a1, 3, Object.class, 0, v433);
        v570[0] = v807;
        if (Long.class == 0) {
            // goto LABEL_532;
        }
        if (Long.class == 0) {
            // goto LABEL_532;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_532;
        }
        v576 = Long.valueOf();
        v570[1] = v576;
        if (NativeSupport.hasException()) {
            // goto LABEL_532;
        }
        v577 = Long.valueOf();
        v570[2] = v577;
        if (NativeSupport.hasException()) {
            // goto LABEL_532;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_532;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_532;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_532;
        }
        v581 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_532;
        }
        if (Boolean.class == 0) {
            // goto LABEL_532;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_532;
        }
        v583 = v581.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_532;
        }
        if (v583 == 0) {
            return false;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v590 = env;
        if ((NativeSupport.raw(a1, arg0[2], tt.class)) == 0) {
            // goto LABEL_664;
        }
        if (((int)(NativeSupport.raw(24337, v806))) == 0) {
            v592 = Object.lookup();
            return false;
            v594 = new Class[3];
            v594[0] = MethodHandles.Lookup.class;
            v594[1] = String.class;
            v594[2] = MethodType.class;
            v600 = MethodType.methodType();
            return false;
            v807 = v592.findStatic();
            return false;
            v605 = new Class[3];
            v605[0] = Object.class;
            v605[1] = Long.TYPE;
            v605[2] = Long.TYPE;
            v614 = MethodType.methodType();
            v616 = new Object[3];
            v616[0] = v592;
            v616[1] = "g";
            v616[2] = v614;
            v806 = InternalUtil.invokeMethodHandle();
            v806 = InternalUtil.spreadOf();
            v622 = NewGlobalRef(v806);
            v806 = sub_46EF4360ED20(a1, 24337, v622);
        }
        v624 = new Object[3];
        v624[0] = arg0[3];
        v630 = Long.valueOf();
        v624[1] = v630;
        v631 = Long.valueOf();
        v624[2] = v631;
        v809 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(24339, v806))) == 0) {
            v635 = Object.lookup();
            return false;
            v637 = new Class[3];
            v637[0] = MethodHandles.Lookup.class;
            v637[1] = String.class;
            v637[2] = MethodType.class;
            v644 = MethodType.methodType();
            return false;
            v810 = v635.findStatic();
            return false;
            v649 = new Class[4];
            v649[0] = Object.class;
            v649[1] = Object.class;
            v649[2] = Long.TYPE;
            v649[3] = Long.TYPE;
            v659 = MethodType.methodType();
            v661 = new Object[3];
            v661[0] = v635;
            v661[1] = "g";
            v661[2] = v659;
            v806 = InternalUtil.invokeMethodHandle();
            v806 = InternalUtil.spreadOf();
            v665 = NewGlobalRef(v806);
            v806 = sub_46EF4360ED20(a1, 24339, v665);
        }
        v668 = new Object[4];
        v668[0] = arg0[2];
        v668[1] = v809;
        v673 = Long.valueOf();
        v668[2] = v673;
        v674 = Long.valueOf();
        v668[3] = v674;
        v807 = InternalUtil.invokeSpread();
        return false;
        if (((int)(NativeSupport.raw(24342, v806))) != 0) {
            // label LABEL_650:
            v681 = env;
            v718 = NativeSupport.raw(a1, 3, Object.class, 0, v668);
            v718[0] = v807;
            v724 = Long.valueOf();
            v718[1] = v724;
            v725 = Long.valueOf();
            v718[2] = v725;
            v729 = InternalUtil.invokeSpread();
            v729.booleanValue();
            return false;
            // goto LABEL_663;
            // goto LABEL_668;
        }
        // label LABEL_663:
        v731 = NativeSupport.exceptionOccurred();
        // goto LABEL_669;
        v681 = env;
        v682 = NativeSupport.raw(a1, 3, Class.class, 0);
        v681 = env;
        NativeSupport.raw(a1, v682, 0, MethodHandles.Lookup.class);
        v681 = env;
        NativeSupport.raw(a1, v682, 1, String.class);
        v681 = env;
        NativeSupport.raw(a1, v682, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_663;
        }
        v689 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_663;
        }
        // goto LABEL_663;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_663;
        }
        v691 = env;
        if (self.findStatic == 0) {
            v731 = NativeSupport.raw(a1);
            // goto LABEL_669;
        }
        NativeSupport.raw(a1, "a");
        v808 = v679.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_663;
        }
        if (Boolean.class == 0) {
            // goto LABEL_663;
        }
        v696 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_667;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v681 = env;
        if (Class.class == 0) {
            // goto LABEL_668;
        }
        v698 = NativeSupport.raw(a1, 3, Class.class, 0);
        v681 = env;
        if (Object.class == 0) {
            // goto LABEL_668;
        }
        NativeSupport.raw(a1, v698, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_663;
        }
        v696 = env;
        if (Long.TYPE == 0) {
            // label LABEL_667:
            v731 = NativeSupport.raw(a1);
            // goto LABEL_669;
        }
        v704 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v698[1] = v704;
        v698[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_663;
        }
        v707 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_663;
        }
        v681 = env;
        v709 = NativeSupport.raw(a1, 3, Object.class, 0, v698, v689);
        v709[0] = v679;
        v709[1] = "g";
        v709[2] = v707;
        v806 = InternalUtil.invokeMethodHandle();
        v806 = InternalUtil.spreadOf();
        v715 = NewGlobalRef(v806);
        v806 = sub_46EF4360ED20(a1, 24342, v715);
        // goto LABEL_650;
        // goto LABEL_663;
        // label LABEL_668:
        v731 = NativeSupport.raw(a1);
        // label LABEL_669:
        v92 = env;
        if (Pl.class == 0) {
            // goto LABEL_710;
        }
        if ((NativeSupport.raw(a1, v731, Pl.class)) == 0) {
            // goto LABEL_711;
        }
        if (((int)(NativeSupport.raw(24345, v806))) == 0) {
            v734 = Object.lookup();
            return false;
            v736 = new Class[3];
            v736[0] = MethodHandles.Lookup.class;
            v736[1] = String.class;
            v736[2] = MethodType.class;
            v743 = MethodType.methodType();
            return false;
            v808 = v734.findStatic();
            return false;
            v747 = new Class[3];
            v747[0] = Object.class;
            v747[1] = Long.TYPE;
            v747[2] = Long.TYPE;
            v756 = MethodType.methodType();
            v758 = new Object[3];
            v758[0] = v734;
            v758[1] = "\u00cb";
            v758[2] = v756;
            v806 = InternalUtil.invokeMethodHandle();
            v806 = InternalUtil.spreadOf();
            v764 = NewGlobalRef(v806);
            v806 = sub_46EF4360ED20(a1, 24345, v764);
        }
        v766 = new Object[3];
        v766[0] = v731;
        v771 = Long.valueOf();
        v766[1] = v771;
        v772 = Long.valueOf();
        v766[2] = v772;
        v291 = InternalUtil.invokeSpread();
        // label LABEL_238:
        if (v291 == 0) {
            // goto LABEL_239;
        }
        // goto LABEL_417;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3e658a20  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3e658a30  ((JJ)I)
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
        if (ox.class == 0) {
            // goto LABEL_138;
        }
        if (ox.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ox.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ox.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ox.c[0] != 0) {
            // goto LABEL_7;
        }
        if (ox.class == 0) {
            // goto LABEL_138;
        }
        if (ox.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ox.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ox.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ox.b[0] != 0) && ((ox.b[0] instanceof String) != 0)) {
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
                    v62 = ((-24) + ((v5 >> 35) & 0x7F)) + ((((-24) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ox.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ox.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ox.b[0].toCharArray();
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
                        if (ox.class == 0) {
                            break;
                        }
                        if (ox.c == 0) {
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
                        if (ox.c == 0) {
                            // goto LABEL_135;
                        }
                        ox.c[(int)v6] = v50;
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

    // native EA: 0x46ef3e6598f0  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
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
            long v123;
            long v124;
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
            Object[] v188 = new Object[4];
            Object[] v191 = new Object[4];
            Object[] v193 = new Object[5];
            Object[] v196 = new Object[5];
            Object[] v198 = new Object[5];
            Object[] v200 = new Object[8];
            Object[] v203 = new Object[8];
            Object[] v206 = new Object[8];
            Object[] v209 = new Object[8];
            Object[] v212 = new Object[4];
            Object[] v213 = new Object[8];
            Object[] v215 = new Object[6];
            Object[] v216 = new Object[6];
            Object[] v217 = new Object[6];
            Object[] v218 = new Object[6];
            Object[] v219 = new Object[6];
            Object[] v220 = new Object[11];

        if (((int)(NativeSupport.raw(24312, v148))) != 0) {
            if (ox.b == 0) {
                // goto LABEL_72;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x71006C00790041);
            v148 = v31.intern();
            v33 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(env, 24312, v33);
            if (ox.b == 0) {
                // goto LABEL_72;
            }
        }
        ox.b[0] = v148;
        if (((int)(NativeSupport.raw(24313, v147))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(&0x71000800430021);
            v147 = v35.intern();
            v37 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(env, 24313, v37);
        }
        ox.b[1] = v147;
        if (((int)(NativeSupport.raw(24315, v146))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x12006300150011);
            v146 = v38.intern();
            v40 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(env, 24315, v40);
        }
        ox.b[2] = v146;
        ox.b[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(24316, v145))) != 0) {
            if (ox.c != 0) {
                // goto LABEL_23;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            v145 = v41.intern();
            v43 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(env, 24316, v43);
            if (ox.c != 0) {
                // label LABEL_23:
                ox.c[3] = v145;
                if (((int)(NativeSupport.raw(24317, v144))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x7D00760044005D);
                    v144 = v44.intern();
                    v46 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 24317, v46);
                }
                ox.b[4] = v144;
                if (((int)(NativeSupport.raw(24318, v143))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x690053007F0028);
                    v143 = v47.intern();
                    v49 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 24318, v49);
                }
                ox.b[5] = v143;
                if (((int)(NativeSupport.raw(24319, v142))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x5E00630021006D);
                    v142 = v50.intern();
                    v52 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 24319, v52);
                }
                ox.b[6] = v142;
                if (((int)(NativeSupport.raw(24320, v141))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v141 = v53.intern();
                    v55 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 24320, v55);
                }
                ox.b[7] = v141;
                if (((int)(NativeSupport.raw(24322, v140))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x4F002D00170037);
                    v140 = v56.intern();
                    v58 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 24322, v58);
                }
                ox.b[8] = v140;
                if (((int)(NativeSupport.raw(24323, v139))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x60000004F0025);
                    v139 = v59.intern();
                    v61 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 24323, v61);
                }
                ox.b[9] = v139;
                if (((int)(NativeSupport.raw(24324, v138))) != 0) {
                } else {
                    __rdtsc();
                    v62 = NativeSupport.newString(&0x33004E007E0043);
                    v138 = v62.intern();
                    v64 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(env, 24324, v64);
                }
                ox.b[10] = v138;
                if (((int)(NativeSupport.raw(24325, v137))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x4B000800270019);
                    v137 = v65.intern();
                    v67 = NewGlobalRef(v137);
                    v137 = sub_46EF4360ED20(env, 24325, v67);
                }
                ox.b[11] = v137;
                if (((int)(NativeSupport.raw(24326, v136))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v136 = v68.intern();
                    v70 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 24326, v70);
                }
                ox.b[12] = v136;
                if (((int)(NativeSupport.raw(24328, v135))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v135 = v71.intern();
                    v73 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 24328, v73);
                }
                ox.b[13] = v135;
                if (((int)(NativeSupport.raw(24329, v134))) != 0) {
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
                    v74 = NativeSupport.newString(stack);
                    v134 = v74.intern();
                    v76 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 24329, v76);
                }
                ox.b[14] = v134;
                if (((int)(NativeSupport.raw(24331, v133))) != 0) {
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
                    v77 = NativeSupport.newString(stack);
                    v133 = v77.intern();
                    v79 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 24331, v79);
                }
                ox.b[15] = v133;
                if (((int)(NativeSupport.raw(24333, v132))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v132 = v80.intern();
                    v82 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 24333, v82);
                }
                ox.b[16] = v132;
                if (((int)(NativeSupport.raw(24335, v131))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v131 = v83.intern();
                    v85 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 24335, v85);
                }
                ox.b[17] = v131;
                if (((int)(NativeSupport.raw(24338, v130))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v86 = NativeSupport.newString(stack);
                    v130 = v86.intern();
                    v88 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 24338, v88);
                }
                ox.b[18] = v130;
                if (((int)(NativeSupport.raw(24341, v129))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v90 = NativeSupport.newString(stack);
                    v129 = v90.intern();
                    v92 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 24341, v92);
                }
                ox.b[19] = v129;
                if (((int)(NativeSupport.raw(24343, v128))) != 0) {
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
                    v94 = NativeSupport.newString(stack);
                    v128 = v94.intern();
                    v96 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 24343, v96);
                }
                ox.b[20] = v128;
                if (((int)(NativeSupport.raw(24344, v127))) != 0) {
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
                    v98 = NativeSupport.newString(stack);
                    v127 = v98.intern();
                    v100 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 24344, v100);
                }
                ox.b[21] = v127;
                if (((int)(NativeSupport.raw(24346, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v102 = NativeSupport.newString(stack);
                    v126 = v102.intern();
                    v104 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 24346, v104);
                }
                ox.b[22] = v126;
                if (((int)(NativeSupport.raw(24347, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v106 = NativeSupport.newString(stack);
                    v125 = v106.intern();
                    v108 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 24347, v108);
                }
                ox.b[23] = v125;
                if (((int)(NativeSupport.raw(24348, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v110 = NativeSupport.newString(stack);
                    v124 = v110.intern();
                    v112 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 24348, v112);
                }
                ox.b[24] = v124;
                if (((int)(NativeSupport.raw(24349, v123))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v114 = NativeSupport.newString(stack);
                    v123 = v114.intern();
                    v116 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 24349, v116);
                }
                ox.b[25] = v123;
                if (((int)(NativeSupport.raw(24350, v122))) != 0) {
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
                    v118 = NativeSupport.newString(stack);
                    v122 = v118.intern();
                    v120 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 24350, v120);
                }
                ox.b[26] = v122;
                return;
            }
        }
        // label LABEL_72:
    }

    // native EA: 0x46ef3e65c470  ((JJ)Ljava/lang/Class;)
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

        v53 = ox.a(arg0);
        v54 = v53;
        if (ox.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ox.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ox.b[0] == 0) || (v15 = ox.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ox.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ox.class == 0) {
            // goto LABEL_41;
        }
        if (ox.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ox.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ox.class, ox.c);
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
        if (ox.class == 0) {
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
        if (ox.class == 0) {
            // goto LABEL_41;
        }
        if (ox.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ox.class, ox.b);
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

    // native EA: 0x46ef3e65cc50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3e65d0d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ox.class == 0) {
            // goto LABEL_4;
        }
        if (ox.a == 0) {
            // goto LABEL_4;
        }
        v30 = ox.a(arg0);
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
                if (ox.class == 0) {
                    // goto LABEL_4;
                }
                if (ox.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ox.b(v30);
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

    // native EA: 0x46ef3e65d4b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (ox.class == 0) {
            // goto LABEL_4;
        }
        if (ox.a == 0) {
            // goto LABEL_4;
        }
        v150 = ox.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ox.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (ox.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= ox.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (ox.b[0] != 0) {
            v16 = ox.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (ox.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (ox.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < ox.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (ox.c[0] != 0) {
                        v150 = ox.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (ox.c[0] != 0) {
                            v150 = ox.c[0].substring(v151);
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
                            if (ox.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ox.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = ox.b(v150);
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
                            if (ox.c[0] != 0) {
                                v150 = ox.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (ox.c[0] != 0) {
                                    v150 = ox.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (ox.c[0] != 0) {
                                        v150 = ox.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = ox.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (ox.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = ox.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (ox.b == 0) {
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
                                                if (ox.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                ox.b[(int)v151] = v124;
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
                                                        if (ox.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (ox.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = ox.b(v150);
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
                                            if (ox.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ox.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(24332, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 24332, v94);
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
                                                if (((int)(NativeSupport.raw(24336, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 24336, v148);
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
                                            if (ox.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ox.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = ox.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (ox.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (ox.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = ox.b(&0x338408DFE306A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = ox.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (ox.class == 0) {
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
        v108 = ox.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (ox.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = ox.b[0].getKey();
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

    // native EA: 0x46ef3e65f4c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3e65fc40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ox.class == 0) {
            // goto LABEL_4;
        }
        if (ox.a == 0) {
            // goto LABEL_4;
        }
        v37 = ox.a(arg0);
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
                if (ox.class == 0) {
                    // goto LABEL_4;
                }
                if (ox.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ox.b(v37);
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

    // native EA: 0x46ef3e6600a0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ox.class == 0) {
            // goto LABEL_4;
        }
        if (ox.a == 0) {
            // goto LABEL_4;
        }
        v315 = ox.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ox.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ox.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ox.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ox.b[0] == 0) || (v16 = ox.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ox.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ox.b[0] != 0) {
                v315 = ox.b[0].getKey();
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
        if (ox.class == 0) {
            // goto LABEL_4;
        }
        if (ox.b == 0) {
            // goto LABEL_4;
        }
        v315 = ox.b(v315);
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
                if (ox.class == 0) {
                    // goto LABEL_4;
                }
                if (ox.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ox.b(v315);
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
        if (ox.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ox.a == 0) {
                // goto LABEL_4;
            }
            v315 = ox.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(24351, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 24351, v105);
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
                v315 = ox.b(&0x338408DFE306A);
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
                            if (ox.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ox.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ox.b(v315);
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
                        if (ox.b == 0) {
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
                        if (ox.b == 0) {
                            // goto LABEL_289;
                        }
                        ox.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(24352, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 24352, v172);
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
                        if (((int)(NativeSupport.raw(24353, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 24353, v197);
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
                        if (ox.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ox.b[0].getName();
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
                        if (ox.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ox.b[0].getName();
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
                                if (((int)(NativeSupport.raw(24355, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 24355, v223);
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
                        if (ox.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ox.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ox.b(&0x338408DFE306A);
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
            if (ox.class == 0) {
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

    // native EA: 0x46ef3e6635c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 205) {
            if ((((int)v138) != 73) && (((int)v138) != 78)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 217) || (((int)v138) == 206)) {
            // label LABEL_11:
            if (ox.class == 0) {
                // goto LABEL_22;
            }
            if (ox.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (ox.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, ox.class, ox.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (ox.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, ox.class, ox.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (ox.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, ox.class, ox.a, arg4);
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
                        case 73:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 206:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 78:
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
        if (ox.class == 0) {
            // goto LABEL_22;
        }
        if (ox.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, ox.class, ox.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (ox.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, ox.class, ox.b);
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
        if (ox.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, ox.class, ox.a, arg4);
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
                                if (v138 == 203) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 103) {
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
        if (((int)(NativeSupport.raw(24358, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 24358, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(24359, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 24359, v110);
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
        if (((int)(NativeSupport.raw(24360, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 24360, v113);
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

    // native EA: 0x46ef3e665410  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ox.a(arg0);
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

    // native EA: 0x46ef3e665a90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ox.class == 0) {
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
        if (ox.class == 0) {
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
        if (((int)(NativeSupport.raw(24354, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 24354, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(24356, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 24356, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(24357, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 24357, v79);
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
            super.<init>(v86, ox.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3e666c40  (()V)
    // lift confidence: high
    private static void _09ecac59ba9988d2d2deeb2fb2203cdb() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            ox.a = odd.Bl(v5.lookupClass());
            ox.b = new Object[(int)27];
            ox.c = new String[(int)27];
            ox.a();
        }
    }

}
