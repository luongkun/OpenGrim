package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Xf
public class Xf {

    private static String o; // Ljava/lang/String;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public Xf() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4283a6e0  ((Ljava/util/List;)La/CJG;)
    // lift confidence: low
    public static CJG d(List arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v29;
            long v40;
            int v43;
            long v46;
            long v48;
            long v55;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v85;
            long v87;
            long v90;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            byte v107;
            long v109;
            long v110;
            long v112;
            long v115;
            long v119;
            long v121;
            long v126;
            long v127;
            long v132;
            long v134;
            long v137;
            long v138;
            long v140;
            long v142;
            long v143;
            long v149;
            long v150;
            long v154;
            long v156;
            long v158;
            long v159;
            long v162;
            long v167;
            long v168;
            long v172;
            long v175;
            long v177;
            long v184;
            long v189;
            long v198;
            long v200;
            long v206;
            long v208;
            long v215;
            long v217;
            long v222;
            long v223;
            long v228;
            long v230;
            long v233;
            long v234;
            long v236;
            long v238;
            long v244;
            long v248;
            long v254;
            long v257;
            long v260;
            long v264;
            long v265;
            long v267;
            long v268;

        if (Xf.class == 0) {
            // goto LABEL_4;
        }
        if (Xf.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = Xf.a ^ 0x4714B16D629F;
        if (((int)(NativeSupport.raw(59969, v268))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v46 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v48 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v48[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v48[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v48[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v55 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v46.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v63 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v72 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v74 = new Object[3];
            v74[0] = v46;
            v74[1] = "\u00ea";
            v74[2] = v72;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v268 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v268 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v80 = NewGlobalRef(v268);
            v268 = sub_46EF4360ED20(a1, 59969, v80);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v10 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v10[0] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v10[1] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v20 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v264 = (int)(v20.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        v24 = new CJG();
        if (v24 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v24 == 0) {
            // goto LABEL_185;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_185:
            // label LABEL_186:
            // goto LABEL_4;
        }
        v264 = arg0.iterator();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        while (1) {
            v267 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v264 == 0) {
                // goto LABEL_185;
            }
            v264 = (int)(v264.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v264) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v29 == 0) {
                // goto LABEL_185;
            }
            v264 = v29.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (vS.class == 0) {
                // goto LABEL_4;
            }
            if ((v264 instanceof vS) == 0) {
                // goto LABEL_186;
            }
            if (v264 == 0) {
                // goto LABEL_92;
            }
            v265 = v264;
            if (CJG.class == 0) {
                v85 = NativeSupport.exceptionOccurred();
                v87 = env;
                if ((NativeSupport.raw(a1, v85, RuntimeException.class)) == 0) {
                    if ((v85 instanceof RuntimeException) == 0) {
                        // goto LABEL_189;
                    }
                    // label LABEL_149:
                    // goto LABEL_150;
                }
                // goto LABEL_104;
                // label LABEL_118:
                NativeSupport.raw(a1);
                // label LABEL_119:
                // goto LABEL_189;
            }
            if (self.G == 0) {
                // goto LABEL_101;
            }
            if (v85 == 0) {
                v40 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_101:
                    v90 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_125:
                    v90 = NativeSupport.raw(a1);
                }
                v87 = env;
                if ((NativeSupport.raw(a1, v90, RuntimeException.class)) == 0) {
                    v107 = v90 instanceof RuntimeException;
                    // label LABEL_148:
                    if (v107 == 0) {
                        // goto LABEL_189;
                    }
                    // goto LABEL_149;
                }
                // label LABEL_104:
                if (((int)(NativeSupport.raw(59973, v268))) != 0) {
                    // goto LABEL_105;
                }
                // label LABEL_124:
                v110 = NativeSupport.exceptionOccurred();
                // label LABEL_146:
                v140 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_188;
                }
                v107 = NativeSupport.raw(a1, v110, RuntimeException.class);
                // goto LABEL_148;
                v94 = env;
                if (Class.class == 0) {
                    // goto LABEL_145;
                }
                v112 = NativeSupport.raw(a1, 3, Class.class, 0);
                v94 = env;
                // label LABEL_145:
                v110 = NativeSupport.raw(a1);
                // goto LABEL_146;
                NativeSupport.raw(a1, v112, 2, v115);
                if (methodType == 0) {
                    // goto LABEL_124;
                }
                v119 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_124;
                }
                // goto LABEL_124;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_124;
                }
                v121 = env;
                if (self.findStatic == 0) {
                    v110 = NativeSupport.raw(a1);
                    // goto LABEL_146;
                }
                v257 = NativeSupport.raw(a1, aBxes);
                v109.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_124;
                }
                if (RuntimeException.class == 0) {
                    // label LABEL_243:
                    v85 = NativeSupport.exceptionOccurred();
                    // goto LABEL_119;
                }
                v126 = env;
                v127 = NativeSupport.raw(a1, 3, Class.class, 0, v257, v119);
                v126 = env;
                NativeSupport.raw(a1, v127, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_144;
                }
                v132 = env;
                if (Long.TYPE == 0) {
                    v138 = NativeSupport.raw(a1);
                    // goto LABEL_255;
                }
                v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v127[1] = v134;
                v127[2] = Long.TYPE;
                // label LABEL_144:
                // label LABEL_255:
                if ((v138 instanceof RuntimeException) == 0) {
                    // goto LABEL_267;
                }
                // label LABEL_150:
                if (((int)(NativeSupport.raw(59974, v268))) != 0) {
                    // goto LABEL_151;
                }
                if (Object.class == 0) {
                    // goto LABEL_169;
                }
                if (lookup == 0) {
                    // goto LABEL_169;
                }
                v158 = Object.lookup();
                // goto LABEL_169;
                v142 = env;
                if (Class.class == 0) {
                    // goto LABEL_238;
                }
                v208 = NativeSupport.raw(a1, 3, Class.class, 0);
                v142 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_238;
                }
                NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
                v142 = env;
                if (String.class == 0) {
                    // goto LABEL_238;
                }
                NativeSupport.raw(a1, v208, 1, String.class);
                v142 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_238;
                }
                NativeSupport.raw(a1, v208, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_169;
                }
                v215 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_169;
                }
                // goto LABEL_169;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_169;
                }
                v217 = env;
                if (self.findStatic == 0) {
                    v159 = NativeSupport.raw(a1);
                    // goto LABEL_170;
                }
                v260 = NativeSupport.raw(a1, aBxes);
                v158.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_169;
                }
                v222 = env;
                v223 = NativeSupport.raw(a1, 3, Class.class, 0, v260, v215);
                v222 = env;
                NativeSupport.raw(a1, v223, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_237:
                    v234 = NativeSupport.exceptionOccurred();
                    // goto LABEL_265;
                }
                v228 = env;
                if (Long.TYPE == 0) {
                    v234 = NativeSupport.raw(a1);
                    // goto LABEL_265;
                }
                v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v223[1] = v230;
                v223[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_237;
                }
                v233 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_237;
                }
                v222 = env;
                v248 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
                v248[0] = v158;
                v248[1] = "\u00ea";
                v248[2] = v233;
                v268 = InternalUtil.invokeMethodHandle();
                v268 = InternalUtil.spreadOf();
                v254 = NewGlobalRef(v268);
                v268 = sub_46EF4360ED20(a1, 59974, v254);
                // label LABEL_151:
                v142 = env;
                v143 = NativeSupport.raw(a1, 3, Object.class, 0);
                v143[0] = v138;
                if (Long.class == 0) {
                    // goto LABEL_169;
                }
                if (Long.class == 0) {
                    // goto LABEL_169;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_169;
                }
                v149 = Long.valueOf();
                v143[1] = v149;
                if (NativeSupport.hasException()) {
                    // goto LABEL_169;
                }
                v150 = Long.valueOf();
                v143[2] = v150;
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
                v154 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_169;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_169;
                }
                if (v154 != 0) {
                    Throw();
                    // label LABEL_169:
                    v159 = NativeSupport.exceptionOccurred();
                    // goto LABEL_170;
                }
                // label LABEL_164:
                v156 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_169;
                v159 = NativeSupport.raw(a1);
                // label LABEL_170:
                v140 = env;
                if ((NativeSupport.raw(a1, v159, RuntimeException.class)) != 0) {
                    // label LABEL_173:
                    if (((int)(NativeSupport.raw(59978, v268))) != 0) {
                        // label LABEL_174:
                        v162 = new Object[3];
                        v162[0] = v159;
                        v167 = Long.valueOf();
                        v162[1] = v167;
                        v168 = Long.valueOf();
                        v162[2] = v168;
                        v172 = InternalUtil.invokeSpread();
                        if (v172 == 0) {
                            // goto LABEL_185;
                        }
                        Throw();
                        // goto LABEL_4;
                    }
                    v175 = Object.lookup();
                    v177 = new Class[3];
                    v177[0] = MethodHandles.Lookup.class;
                    v177[1] = String.class;
                    v177[2] = MethodType.class;
                    v184 = MethodType.methodType();
                    v175.findStatic();
                    v189 = new Class[3];
                    v189[0] = Object.class;
                    v189[1] = Long.TYPE;
                    v189[2] = Long.TYPE;
                    v198 = MethodType.methodType();
                    v200 = new Object[3];
                    v200[0] = v175;
                    v200[1] = "\u00ea";
                    v200[2] = v198;
                    v268 = InternalUtil.invokeMethodHandle();
                    v268 = InternalUtil.spreadOf();
                    v206 = NewGlobalRef(v268);
                    v268 = sub_46EF4360ED20(a1, 59978, v206);
                    // goto LABEL_174;
                    // goto LABEL_4;
                }
                // label LABEL_189:
                Throw(v159);
                // goto LABEL_4;
                // label LABEL_188:
                NativeSupport.raw(a1);
                // goto LABEL_189;
                // label LABEL_238:
                v159 = NativeSupport.raw(a1);
                // goto LABEL_170;
                // goto LABEL_237;
                v234 = NativeSupport.raw(a1);
                // label LABEL_265:
                if ((v234 instanceof RuntimeException) != 0) {
                    // goto LABEL_173;
                }
                // label LABEL_267:
                Throw(v234);
                // goto LABEL_4;
                // goto LABEL_243;
                v126 = env;
                v238 = NativeSupport.raw(a1, 3, Object.class, 0, v127);
                v238[0] = v109;
                v238[1] = "\u00ea";
                v238[2] = v137;
                v268 = InternalUtil.invokeMethodHandle();
                v268 = InternalUtil.spreadOf();
                v244 = NewGlobalRef(v268);
                v268 = sub_46EF4360ED20(a1, 59973, v244);
                // label LABEL_105:
                v94 = env;
                v95 = NativeSupport.raw(a1, 3, Object.class, 0);
                v95[0] = v234;
                v101 = Long.valueOf();
                v95[1] = v101;
                v102 = Long.valueOf();
                v95[2] = v102;
                v106 = InternalUtil.invokeSpread();
                if (v106 != 0) {
                    Throw();
                } else {
                    v236 = env;
                    if (NullPointerException.class == 0) {
                        v110 = NativeSupport.raw(a1);
                        // goto LABEL_146;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_124;
                // goto LABEL_145;
                // goto LABEL_144;
                v138 = NativeSupport.raw(a1);
                // goto LABEL_255;
                // goto LABEL_118;
            }
            v264 = v106.G();
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (Xf.class == 0) {
                // goto LABEL_101;
            }
            if (Xf.class == 0) {
                // goto LABEL_101;
            }
            v40 = env;
            if (Xf.e == 0) {
                // goto LABEL_125;
            }
            v265 = NativeSupport.raw(a1, Xf.class, Xf.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (((int)v264) >= ((int)v265)) {
                break;
            }
            if (vS.class == 0) {
                // goto LABEL_169;
            }
            if (self.r == 0) {
                // goto LABEL_169;
            }
            if (v264 == 0) {
                // goto LABEL_164;
            }
            v265 = v264.r();
            if (NativeSupport.hasException()) {
                // goto LABEL_169;
            }
            if (CJG.class == 0) {
                // goto LABEL_169;
            }
            if (self.e == 0) {
                // goto LABEL_169;
            }
            if (v24 == 0) {
                // goto LABEL_164;
            }
            v24.e(v265);
            if (NativeSupport.hasException()) {
                // goto LABEL_169;
            }
            v264 = v264;
            if (RuntimeException.class >= 0xFF) {
            } else {
                v43 = RuntimeException.class + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        // label LABEL_92:
        if (0 != 0) {
            PopLocalFrame();
        }
    }

    // native EA: 0x46ef4283d600  ((La/xC;La/C0E;)V)
    // lift confidence: low
    public static void j(xC arg0, C0E arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v30;
            long v34;
            long v38;
            long v45;
            long v47;
            long v50;
            long v55;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v89;
            long v94;
            long v99;
            long v105;
            long v107;
            long v111;
            int v118;
            long v129;
            long v133;
            long v134;
            long v135;
            long v139;
            long v140;
            long v142;
            long v145;
            long v150;
            long v151;
            long v155;
            long v157;
            long v158;
            long v164;
            long v165;
            long v169;
            long v171;
            long v173;
            long v180;
            long v185;
            long v194;
            long v196;
            long v202;
            long v204;
            long v205;
            long v207;
            long v214;
            long v216;
            long v222;
            long v223;
            long v228;
            long v230;
            long v233;
            long v234;
            long v236;
            long v243;
            long v244;
            long v247;
            long v248;
            long v254;
            long v255;
            long v259;
            long v261;
            long v262;
            long v265;
            long v266;
            long v272;
            long v273;
            long v277;
            long v279;
            long v280;
            long v283;
            long v288;
            long v289;
            long v293;
            long v295;
            long v297;
            long v304;
            long v309;
            long v318;
            long v320;
            long v326;
            long v328;
            long v330;
            long v331;
            long v334;
            long v338;
            long v340;
            long v346;
            long v347;
            long v352;
            long v354;
            long v357;
            long v359;
            long v365;
            long v369;
            long v370;
            long v373;
            long v377;
            long v379;
            long v385;
            long v386;
            long v391;
            long v393;
            long v396;
            long v398;
            long v404;
            long v406;
            long v408;
            long v414;
            long v418;
            long v420;
            long v422;
            long v426;
            long v429;
            long v431;
            long v435;
            long v436;
            long v437;
            long v439;
            long v442;

        if (Xf.class == 0) {
            // goto LABEL_4;
        }
        if (Xf.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v11 = Xf.a ^ 0x61989696CC21;
        if (((int)(NativeSupport.raw(59971, v435))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v45 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v47 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v47[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v47[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v55 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v45.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v62 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v71 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v73 = new Object[3];
            v73[0] = v45;
            v73[1] = "\u00ea";
            v73[2] = v71;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v435 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v435 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v79 = NewGlobalRef(v435);
            v435 = sub_46EF4360ED20(a1, 59971, v79);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v13 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v13[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v13[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v436 = (int)(v23.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(59972, v435))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v81 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v83 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v83[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v83[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v83[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v89 = MethodType.methodType();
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
            v442 = v81.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v94 = new Class[2];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v99 = env;
            NativeSupport.raw(a1, v94, 0, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v94[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v105 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v107 = new Object[3];
            v107[0] = v81;
            v107[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v107[2] = v105;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v435 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v435 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v111 = NewGlobalRef(v435);
            v435 = sub_46EF4360ED20(a1, 59972, v111);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v26 = new Object[2];
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_4;
        }
        v30 = Integer.valueOf();
        v26[0] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v34 = Long.valueOf();
        v26[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0E.class == 0) {
            // goto LABEL_4;
        }
        if (self.k == 0) {
            // goto LABEL_4;
        }
        if (arg1 == 0) {
            // label LABEL_319:
            // label LABEL_320:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // label LABEL_321:
            // goto LABEL_4;
        }
        v437 = arg1.k(v38);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v437 = v436;
        if (v436 == 0) {
            v437 = 0;
            // label LABEL_103:
            if (CJQ.class == 0) {
                // goto LABEL_4;
            }
            if (self.n == 0) {
                // goto LABEL_4;
            }
            if (v437 != 0) {
                v436 = v437.n();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CJG.class == 0) {
                    // goto LABEL_4;
                }
                if (self.iterator == 0) {
                    // goto LABEL_4;
                }
                if (v436 != 0) {
                    v436 = v436.iterator();
                    while (1) {
                        if (self.hasNext == 0) {
                            // goto LABEL_4;
                        }
                        if (v436 == 0) {
                            // goto LABEL_319;
                        }
                        v436 = (int)(v436.hasNext());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (((int)v436) == 0) {
                            // goto LABEL_4;
                        }
                        if (self.next == 0) {
                            // goto LABEL_4;
                        }
                        if (v436 == 0) {
                            // goto LABEL_319;
                        }
                        v436 = v436.next();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (CJQ.class == 0) {
                            // goto LABEL_4;
                        }
                        if ((v436 instanceof CJQ) == 0) {
                            // goto LABEL_320;
                        }
                        if (xC.class == 0) {
                            v135 = NativeSupport.exceptionOccurred();
                            v236 = env;
                            if (RuntimeException.class == 0) {
                                // goto LABEL_390;
                            }
                            if ((NativeSupport.raw(a1, v135, RuntimeException.class)) == 0) {
                                // goto LABEL_391;
                            }
                            // goto LABEL_265;
                        }
                        if (self.K == 0) {
                            // goto LABEL_262;
                        }
                        if (arg0 == 0) {
                            v243 = env;
                            if (NullPointerException.class != 0) {
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_262:
                                v244 = NativeSupport.exceptionOccurred();
                            } else {
                                v244 = NativeSupport.raw(a1);
                            }
                            v236 = env;
                            if (RuntimeException.class == 0) {
                                // goto LABEL_390;
                            }
                            if ((NativeSupport.raw(a1, v244, RuntimeException.class)) == 0) {
                                // goto LABEL_391;
                            }
                            // label LABEL_265:
                            if (((int)(NativeSupport.raw(59981, v435))) != 0) {
                                // label LABEL_266:
                                v247 = env;
                                if (Object.class == 0) {
                                    v135 = NativeSupport.raw(a1);
                                    v236 = env;
                                    if (RuntimeException.class == 0) {
                                        // goto LABEL_390;
                                    }
                                    if ((NativeSupport.raw(a1, v135, RuntimeException.class)) == 0) {
                                        // goto LABEL_391;
                                    }
                                    // goto LABEL_287;
                                }
                                v248 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v248[0] = v244;
                                v254 = Long.valueOf();
                                v248[1] = v254;
                                v255 = Long.valueOf();
                                v248[2] = v255;
                                v259 = InternalUtil.invokeSpread();
                                if (v259 != 0) {
                                    Throw();
                                    // goto LABEL_284;
                                }
                                v418 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_284;
                                v262 = NativeSupport.raw(a1);
                                // label LABEL_285:
                                v236 = env;
                                if (RuntimeException.class == 0) {
                                    // goto LABEL_390;
                                }
                                if ((NativeSupport.raw(a1, v262, RuntimeException.class)) == 0) {
                                    // goto LABEL_391;
                                }
                                // label LABEL_287:
                                // label LABEL_288:
                                if (((int)(NativeSupport.raw(59984, v435))) != 0) {
                                    // label LABEL_289:
                                    v265 = env;
                                    if (Object.class == 0) {
                                        v135 = NativeSupport.raw(a1);
                                        v236 = env;
                                        if (RuntimeException.class == 0) {
                                            // goto LABEL_390;
                                        }
                                        if ((NativeSupport.raw(a1, v135, RuntimeException.class)) == 0) {
                                            // goto LABEL_391;
                                        }
                                        // goto LABEL_307;
                                    }
                                    v266 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v266[0] = v262;
                                    v272 = Long.valueOf();
                                    v266[1] = v272;
                                    v273 = Long.valueOf();
                                    v266[2] = v273;
                                    v277 = InternalUtil.invokeSpread();
                                    if (v277 != 0) {
                                        Throw();
                                        // goto LABEL_304;
                                    }
                                    // label LABEL_302:
                                    v279 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_304;
                                    v280 = NativeSupport.raw(a1);
                                    // label LABEL_305:
                                    v236 = env;
                                    if (RuntimeException.class == 0) {
                                        // goto LABEL_390;
                                    }
                                    if ((NativeSupport.raw(a1, v280, RuntimeException.class)) == 0) {
                                        // goto LABEL_391;
                                    }
                                    // label LABEL_307:
                                    // label LABEL_308:
                                    if (((int)(NativeSupport.raw(59986, v435))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v295 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v297 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v297[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v297[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v297[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v304 = MethodType.methodType();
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
                                        v295.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v309 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v309[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v309[1] = Long.TYPE;
                                        v309[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v318 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v320 = new Object[3];
                                        v320[0] = v295;
                                        v320[1] = "\u00ea";
                                        v320[2] = v318;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v435 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v435 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v326 = NewGlobalRef(v435);
                                        v435 = sub_46EF4360ED20(a1, 59986, v326);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v283 = new Object[3];
                                    v283[0] = v280;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v288 = Long.valueOf();
                                    v283[1] = v288;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v289 = Long.valueOf();
                                    v283[2] = v289;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_4;
                                    }
                                    v293 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (v293 != 0) {
                                        // goto LABEL_179;
                                    }
                                    // goto LABEL_319;
                                    // label LABEL_304:
                                    v280 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_305;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_304;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_304;
                                }
                                v328 = Object.lookup();
                                // goto LABEL_304;
                                v330 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_422;
                                }
                                v331 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v330 = env;
                                // label LABEL_422:
                                v280 = NativeSupport.raw(a1);
                                // goto LABEL_305;
                                NativeSupport.raw(a1, v331, 2, v334);
                                if (methodType == 0) {
                                    // goto LABEL_304;
                                }
                                v338 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_304;
                                }
                                // goto LABEL_304;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_304;
                                }
                                v340 = env;
                                if (self.findStatic == 0) {
                                    v280 = NativeSupport.raw(a1);
                                    // goto LABEL_305;
                                }
                                v429 = NativeSupport.raw(a1, aBxes);
                                v328.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_304;
                                }
                                if (RuntimeException.class == 0) {
                                    // goto LABEL_420;
                                }
                                v346 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_434;
                                }
                                v347 = NativeSupport.raw(a1, 3, Class.class, 0, v429, v338, MethodHandles.Lookup.class);
                                v346 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_434;
                                }
                                NativeSupport.raw(a1, v347, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_381;
                                }
                                v352 = env;
                                if (Long.TYPE == 0) {
                                    v365 = NativeSupport.raw(a1);
                                    // goto LABEL_439;
                                }
                                v354 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v347[1] = v354;
                                v347[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_381;
                                }
                                v357 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_381;
                                }
                                v346 = env;
                                if (Object.class != 0) {
                                    v359 = NativeSupport.raw(a1, 3, Object.class, 0, v347);
                                    v359[0] = v328;
                                    v359[1] = "\u00ea";
                                    v359[2] = v357;
                                    v435 = InternalUtil.invokeMethodHandle();
                                    v435 = InternalUtil.spreadOf();
                                    v420 = NewGlobalRef(v435);
                                    v435 = sub_46EF4360ED20(a1, 59984, v420);
                                    // goto LABEL_289;
                                    // label LABEL_381:
                                    v365 = NativeSupport.exceptionOccurred();
                                } else {
                                    // label LABEL_434:
                                    v365 = NativeSupport.raw(a1);
                                }
                                // label LABEL_439:
                                if ((v365 instanceof RuntimeException) == 0) {
                                    // goto LABEL_447;
                                }
                                // goto LABEL_308;
                                // label LABEL_284:
                                v262 = NativeSupport.exceptionOccurred();
                                // goto LABEL_285;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_284;
                            }
                            if (lookup == 0) {
                                // goto LABEL_284;
                            }
                            v261 = Object.lookup();
                            // goto LABEL_284;
                            v369 = env;
                            if (Class.class == 0) {
                                // goto LABEL_419;
                            }
                            v370 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v369 = env;
                            // label LABEL_419:
                            v262 = NativeSupport.raw(a1);
                            // goto LABEL_285;
                            NativeSupport.raw(a1, v370, 2, v373);
                            if (methodType == 0) {
                                // goto LABEL_284;
                            }
                            v377 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_284;
                            }
                            // goto LABEL_284;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_284;
                            }
                            v379 = env;
                            if (self.findStatic == 0) {
                                v262 = NativeSupport.raw(a1);
                                // goto LABEL_285;
                            }
                            v431 = NativeSupport.raw(a1, aBxes);
                            v439 = v261.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_284;
                            }
                            if (RuntimeException.class == 0) {
                                // goto LABEL_420;
                            }
                            v385 = env;
                            v386 = NativeSupport.raw(a1, 3, Class.class, 0, v431, v377, MethodHandles.Lookup.class);
                            v385 = env;
                            NativeSupport.raw(a1, v386, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_416;
                            }
                            v391 = env;
                            if (Long.TYPE == 0) {
                                v404 = NativeSupport.raw(a1);
                                // goto LABEL_445;
                            }
                            v393 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v386[1] = v393;
                            v386[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_416;
                            }
                            v396 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_416;
                            }
                            v385 = env;
                            v398 = NativeSupport.raw(a1, 3, Object.class, 0, v386);
                            v398[0] = v261;
                            v398[1] = "\u00ea";
                            v398[2] = v396;
                            v435 = InternalUtil.invokeMethodHandle();
                            v435 = InternalUtil.spreadOf();
                            v422 = NewGlobalRef(v435);
                            v435 = sub_46EF4360ED20(a1, 59981, v422);
                            // goto LABEL_266;
                            // label LABEL_416:
                            v404 = NativeSupport.exceptionOccurred();
                            // label LABEL_445:
                            if ((v404 instanceof RuntimeException) == 0) {
                                // goto LABEL_447;
                            }
                            // goto LABEL_288;
                            v404 = NativeSupport.raw(a1);
                            // goto LABEL_445;
                        }
                        v436 = (int)(v404.K());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_262;
                        }
                        v437 = v436;
                        if (v436 == 0) {
                            v437 = 0;
                            v436 = 0;
                            // goto LABEL_4;
                        }
                        if (((int)v436) == 0) {
                            v436 = v436;
                            // goto LABEL_4;
                        }
                        if (CJQ.class == 0) {
                            // goto LABEL_304;
                        }
                        if (self.p == 0) {
                            // goto LABEL_304;
                        }
                        if (v436 == 0) {
                            // goto LABEL_302;
                        }
                        v436 = (int)(v436.p());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_304;
                        }
                        v437 = v436;
                        if (((int)v436) != 0) {
                            break;
                        }
                        v436 = v436;
                        if (0 >= 0xFF) {
                            // label LABEL_157:
                            // goto LABEL_158;
                        }
                        // label LABEL_155:
                        ++v118;
                        // label LABEL_158:
                        if (Iterator.class == 0) {
                            // goto LABEL_4;
                        }
                    }
                    if (v436 == 0) {
                        // goto LABEL_148;
                    }
                    v437 = v436.e();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_150;
                    }
                    if (vS.class == 0) {
                        // goto LABEL_150;
                    }
                    if (vS.class == 0) {
                        // goto LABEL_150;
                    }
                    v129 = env;
                    if (vS.d == 0) {
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_151;
                    }
                    v437 = NativeSupport.raw(a1, vS.class, vS.d, v437);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_150;
                    }
                    if (xC.class == 0) {
                        // goto LABEL_150;
                    }
                    if (self.W == 0) {
                        // goto LABEL_150;
                    }
                    if (arg0 != 0) {
                        v436 = arg0.W(v437);
                        // goto LABEL_154;
                    } else {
                        // label LABEL_148:
                        v133 = env;
                        if (NullPointerException.class == 0) {
                            v134 = NativeSupport.raw(a1);
                            // goto LABEL_151;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_150:
                    v134 = NativeSupport.exceptionOccurred();
                    // label LABEL_151:
                    if (RuntimeException.class == 0) {
                        // goto LABEL_181;
                    }
                    if ((v134 instanceof RuntimeException) == 0) {
                        // goto LABEL_391;
                    }
                    // label LABEL_154:
                    v436 = v436;
                    if (0 >= 0xFF) {
                        // goto LABEL_157;
                    }
                    // goto LABEL_155;
                    // goto LABEL_4;
                }
            }
            // goto LABEL_319;
        }
        if (v437 == 0) {
            // goto LABEL_4;
        }
        if (CJQ.class == 0) {
            // goto LABEL_164;
        }
        if (self.G == 0) {
            // goto LABEL_164;
        }
        if (v436 != 0) {
            v436 = (int)(v436.G());
            if (((int)v436) == 0) {
                // goto LABEL_4;
            }
            if (xC.class == 0) {
                // goto LABEL_4;
            }
            if (self.D == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_321;
            }
            arg0.D();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_103;
            // goto LABEL_164;
        }
        v139 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_164:
        v140 = NativeSupport.exceptionOccurred();
        // goto LABEL_165;
        v140 = NativeSupport.raw(a1);
        // label LABEL_165:
        v142 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_181:
            // goto LABEL_391;
        }
        if ((NativeSupport.raw(a1, v140, RuntimeException.class)) != 0) {
            // label LABEL_167:
            // goto LABEL_168;
        }
        if ((v140 instanceof RuntimeException) == 0) {
            // label LABEL_391:
            Throw(v140);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(59976, v435))) != 0) {
            // label LABEL_185:
            v157 = env;
            v158 = NativeSupport.raw(a1, 3, Object.class, 0);
            v158[0] = v140;
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_229;
            }
            v164 = Long.valueOf();
            v158[1] = v164;
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v165 = Long.valueOf();
            v158[2] = v165;
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_229;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_229;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_229;
            }
            v169 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (v169 != 0) {
                Throw();
                // label LABEL_229:
                v205 = NativeSupport.exceptionOccurred();
                // goto LABEL_251;
            }
            v406 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_229;
            v205 = NativeSupport.raw(a1);
            // label LABEL_251:
            v236 = env;
            if (RuntimeException.class != 0) {
                if ((NativeSupport.raw(a1, v205, RuntimeException.class)) != 0) {
                    // goto LABEL_167;
                }
            } else {
                // label LABEL_390:
                NativeSupport.raw(a1);
            }
            // goto LABEL_391;
            // label LABEL_250:
            v205 = NativeSupport.raw(a1);
            // goto LABEL_251;
        }
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        if (lookup == 0) {
            // goto LABEL_229;
        }
        v204 = Object.lookup();
        // goto LABEL_229;
        v157 = env;
        if (Class.class == 0) {
            // goto LABEL_250;
        }
        v207 = NativeSupport.raw(a1, 3, Class.class, 0);
        v157 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, v207, 0, MethodHandles.Lookup.class);
        v157 = env;
        if (String.class == 0) {
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, v207, 1, String.class);
        v157 = env;
        if (MethodType.class == 0) {
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, v207, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_229;
        }
        v214 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        // goto LABEL_229;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_229;
        }
        v216 = env;
        if (self.findStatic == 0) {
            v205 = NativeSupport.raw(a1);
            // goto LABEL_251;
        }
        v426 = NativeSupport.raw(a1, aBxes);
        v204.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (RuntimeException.class == 0) {
            // label LABEL_420:
            v135 = NativeSupport.exceptionOccurred();
            // goto LABEL_181;
        }
        v222 = env;
        if (Class.class == 0) {
            // goto LABEL_431;
        }
        v223 = NativeSupport.raw(a1, 3, Class.class, 0, v426, v214, MethodHandles.Lookup.class);
        v222 = env;
        if (Object.class == 0) {
            // goto LABEL_431;
        }
        NativeSupport.raw(a1, v223, 0, Object.class);
        v228 = env;
        if (Long.TYPE == 0) {
            v234 = NativeSupport.raw(a1);
            // goto LABEL_432;
        }
        v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v223[1] = v230;
        v223[2] = Long.TYPE;
        v233 = MethodType.methodType();
        v222 = env;
        v408 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
        v408[0] = v204;
        v408[1] = "\u00ea";
        v408[2] = v233;
        v435 = InternalUtil.invokeMethodHandle();
        v435 = InternalUtil.spreadOf();
        v414 = NewGlobalRef(v435);
        v435 = sub_46EF4360ED20(a1, 59976, v414);
        // goto LABEL_185;
        // goto LABEL_249;
        // label LABEL_431:
        v234 = NativeSupport.raw(a1);
        // goto LABEL_432;
        // label LABEL_249:
        v234 = NativeSupport.exceptionOccurred();
        // label LABEL_432:
        if ((v234 instanceof RuntimeException) == 0) {
            // label LABEL_447:
            Throw(v234);
            // goto LABEL_4;
        }
        // label LABEL_168:
        if (((int)(NativeSupport.raw(59977, v435))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v171 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v173 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v173[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v173[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v173[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v180 = MethodType.methodType();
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
            v171.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v185 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v185[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v185[1] = Long.TYPE;
            v185[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v194 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v196 = new Object[3];
            v196[0] = v171;
            v196[1] = "\u00ea";
            v196[2] = v194;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v435 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v435 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v202 = NewGlobalRef(v435);
            v435 = sub_46EF4360ED20(a1, 59977, v202);
        }
        v145 = new Object[3];
        v145[0] = v234;
        v150 = Long.valueOf();
        v145[1] = v150;
        v151 = Long.valueOf();
        v145[2] = v151;
        v155 = InternalUtil.invokeSpread();
        if (v155 != 0) {
            // label LABEL_179:
            Throw();
            // goto LABEL_4;
        }
        // goto LABEL_321;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42842550  ((La/C0E;)La/fS;)
    // lift confidence: low
    public static fS S(C0E arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x2, ExceptionCheck x156, ExceptionClear x25, ExceptionOccurred x46, GetStaticLongField x1, GetStaticObjectField x32, IsInstanceOf x24, IsSameObject x1, NewGlobalRef x15, NewObjectArray x58, NewStringUTF x30, PopLocalFrame x2, SetObjectArrayElement x160, Throw x8, ThrowNew x8
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4284bad0  ((Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;)
    // lift confidence: high
    private static RuntimeException a(RuntimeException arg0) {
        return arg0;
    }

    // native EA: 0x46ef4284bae0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef4284c3d0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x78A3;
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
        if (Xf.class == 0) {
            // goto LABEL_186;
        }
        if (Xf.c == 0) {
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
        if (Xf.c == 0) {
            // goto LABEL_183;
        }
        v129 = Xf.c.get(v9);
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
        if (Xf.class == 0) {
            // goto LABEL_23;
        }
        if (Xf.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Xf.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Xf.class, Xf.d);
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
        if (((int)(NativeSupport.raw(60000, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 60000, v84);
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
        if (((int)(NativeSupport.raw(60001, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 60001, v108);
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
                    v129 = NativeSupport.raw(a1, Xf.class, Xf.d);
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
                                    if (Xf.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Xf.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(60003, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 60003, v112);
                                    }
                                    if (Xf.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Xf.b[0].getBytes(v106);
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
                                    v129 = Xf.a(v129);
                                    if (Xf.c == 0) {
                                        break;
                                    }
                                    v129 = Xf.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(60002, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x660058002F0061);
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
                v30 = sub_46EF4360ED20(a1, 60002, v58);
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

    // native EA: 0x46ef4284e100  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef4284e1d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Xf.a(v67);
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

    // native EA: 0x46ef4284ed10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Xf.class == 0) {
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
        if (Xf.class == 0) {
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
        if (((int)(NativeSupport.raw(60004, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 60004, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(60005, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 60005, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(60006, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 60006, v82);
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
            super.<init>(v89, Xf.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef4284fec0  ((JJ)I)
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
        if (Xf.class == 0) {
            // goto LABEL_138;
        }
        if (Xf.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Xf.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Xf.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Xf.g[0] != 0) {
            // goto LABEL_7;
        }
        if (Xf.class == 0) {
            // goto LABEL_138;
        }
        if (Xf.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Xf.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Xf.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Xf.f[0] != 0) && ((Xf.f[0] instanceof String) != 0)) {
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
                    v62 = ((-34) + ((v5 >> 35) & 0x7F)) + ((((-34) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Xf.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Xf.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Xf.f[0].toCharArray();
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
                        if (Xf.class == 0) {
                            break;
                        }
                        if (Xf.g == 0) {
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
                        if (Xf.g == 0) {
                            // goto LABEL_135;
                        }
                        Xf.g[(int)v6] = v50;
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

    // native EA: 0x46ef42850d80  (()V)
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
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            Object[] v96 = new Object[4];
            Object[] v98 = new Object[4];
            Object[] v100 = new Object[5];
            Object[] v102 = new Object[5];
            Object[] v104 = new Object[8];
            Object[] v117 = new Object[4];
            Object[] v118 = new Object[6];
            Object[] v120 = new Object[6];

        if (((int)(NativeSupport.raw(60007, v80))) != 0) {
            if (Xf.f == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x5300060011007B);
            v80 = v31.intern();
            v33 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 60007, v33);
            if (Xf.f == 0) {
                // goto LABEL_59;
            }
        }
        Xf.f[0] = v80;
        Xf.f[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(60008, v79))) != 0) {
            if (Xf.g == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(stack);
            v79 = v35.intern();
            v37 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 60008, v37);
            if (Xf.g == 0) {
                // goto LABEL_59;
            }
        }
        Xf.g[1] = v79;
        if (((int)(NativeSupport.raw(60009, v78))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x14007C001D006F);
            v78 = v38.intern();
            v40 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 60009, v40);
        }
        Xf.f[2] = v78;
        if (((int)(NativeSupport.raw(60010, v77))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            v77 = v41.intern();
            v43 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 60010, v43);
        }
        Xf.f[3] = v77;
        if (((int)(NativeSupport.raw(60011, v76))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x28007200250044);
            v76 = v44.intern();
            v46 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(env, 60011, v46);
        }
        Xf.f[4] = v76;
        Xf.f[5] = Integer.TYPE;
        if (((int)(NativeSupport.raw(60012, v75))) != 0) {
            if (Xf.g != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            v75 = v47.intern();
            v49 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(env, 60012, v49);
            if (Xf.g != 0) {
                // label LABEL_36:
                Xf.g[5] = v75;
                if (((int)(NativeSupport.raw(60013, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v74 = v50.intern();
                    v52 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 60013, v52);
                }
                Xf.f[6] = v74;
                if (((int)(NativeSupport.raw(60014, v73))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v73 = v53.intern();
                    v55 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 60014, v55);
                }
                Xf.f[7] = v73;
                if (((int)(NativeSupport.raw(60015, v72))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v72 = v56.intern();
                    v58 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 60015, v58);
                }
                Xf.f[8] = v72;
                if (((int)(NativeSupport.raw(60016, v71))) != 0) {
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
                    v59 = NativeSupport.newString(&0x1B003200380038);
                    v71 = v59.intern();
                    v61 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 60016, v61);
                }
                Xf.f[9] = v71;
                if (((int)(NativeSupport.raw(60017, v70))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v70 = v62.intern();
                    v64 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 60017, v64);
                }
                Xf.f[10] = v70;
                if (((int)(NativeSupport.raw(60018, v69))) != 0) {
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
                    v65 = NativeSupport.newString(stack);
                    v69 = v65.intern();
                    v67 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 60018, v67);
                }
                Xf.f[11] = v69;
                return;
            }
        }
        // label LABEL_59:
    }

    // native EA: 0x46ef42852360  ((JJ)Ljava/lang/Class;)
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

        v53 = Xf.a(arg0);
        v54 = v53;
        if (Xf.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Xf.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Xf.f[0] == 0) || (v15 = Xf.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Xf.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Xf.class == 0) {
            // goto LABEL_41;
        }
        if (Xf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Xf.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Xf.class, Xf.g);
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
        if (Xf.class == 0) {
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
        if (Xf.class == 0) {
            // goto LABEL_41;
        }
        if (Xf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Xf.class, Xf.f);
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

    // native EA: 0x46ef42852b40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42852fc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Xf.class == 0) {
            // goto LABEL_4;
        }
        if (Xf.a == 0) {
            // goto LABEL_4;
        }
        v30 = Xf.a(arg0);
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
                if (Xf.class == 0) {
                    // goto LABEL_4;
                }
                if (Xf.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Xf.b(v30);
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

    // native EA: 0x46ef4285e3d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Xf.class == 0) {
            // goto LABEL_4;
        }
        if (Xf.a == 0) {
            // goto LABEL_4;
        }
        v150 = Xf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Xf.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Xf.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Xf.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Xf.f[0] != 0) {
            v16 = Xf.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Xf.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Xf.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Xf.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Xf.g[0] != 0) {
                        v150 = Xf.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Xf.g[0] != 0) {
                            v150 = Xf.g[0].substring(v151);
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
                            if (Xf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Xf.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Xf.b(v150);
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
                            if (Xf.g[0] != 0) {
                                v150 = Xf.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Xf.g[0] != 0) {
                                    v150 = Xf.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Xf.g[0] != 0) {
                                        v150 = Xf.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Xf.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Xf.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Xf.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Xf.f == 0) {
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
                                                if (Xf.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Xf.f[(int)v151] = v124;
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
                                                        if (Xf.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Xf.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Xf.b(v150);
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
                                            if (Xf.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Xf.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(60066, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 60066, v94);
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
                                                if (((int)(NativeSupport.raw(60067, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 60067, v148);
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
                                            if (Xf.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Xf.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Xf.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Xf.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Xf.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Xf.b(&0x182FE9BE5CEF3);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Xf.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Xf.class == 0) {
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
        v108 = Xf.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Xf.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Xf.f[0].getKey();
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

    // native EA: 0x46ef428533a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42853b20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Xf.class == 0) {
            // goto LABEL_4;
        }
        if (Xf.a == 0) {
            // goto LABEL_4;
        }
        v37 = Xf.a(arg0);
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
                if (Xf.class == 0) {
                    // goto LABEL_4;
                }
                if (Xf.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Xf.b(v37);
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

    // native EA: 0x46ef42853f80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Xf.class == 0) {
            // goto LABEL_4;
        }
        if (Xf.a == 0) {
            // goto LABEL_4;
        }
        v315 = Xf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Xf.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Xf.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Xf.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Xf.f[0] == 0) || (v16 = Xf.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Xf.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Xf.f[0] != 0) {
                v315 = Xf.f[0].getKey();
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
        if (Xf.class == 0) {
            // goto LABEL_4;
        }
        if (Xf.b == 0) {
            // goto LABEL_4;
        }
        v315 = Xf.b(v315);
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
                if (Xf.class == 0) {
                    // goto LABEL_4;
                }
                if (Xf.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Xf.b(v315);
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
        if (Xf.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Xf.a == 0) {
                // goto LABEL_4;
            }
            v315 = Xf.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(60019, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 60019, v105);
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
                v315 = Xf.b(&0x182FE9BE5CEF3);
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
                            if (Xf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Xf.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Xf.b(v315);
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
                        if (Xf.f == 0) {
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
                        if (Xf.f == 0) {
                            // goto LABEL_289;
                        }
                        Xf.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(60020, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 60020, v172);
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
                        if (((int)(NativeSupport.raw(60021, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 60021, v197);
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
                        if (Xf.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Xf.f[0].getName();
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
                        if (Xf.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Xf.f[0].getName();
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
                                if (((int)(NativeSupport.raw(60022, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 60022, v223);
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
                        if (Xf.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Xf.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Xf.b(&0x182FE9BE5CEF3);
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
            if (Xf.class == 0) {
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

    // native EA: 0x46ef428574a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 203) {
            if ((((int)v138) != 36) && (((int)v138) != 76)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 224) || (((int)v138) == 204)) {
            // label LABEL_11:
            if (Xf.class == 0) {
                // goto LABEL_22;
            }
            if (Xf.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Xf.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Xf.class, Xf.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Xf.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Xf.class, Xf.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Xf.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Xf.class, Xf.a, arg4);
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
                        case 36:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 76:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 224:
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
        if (Xf.class == 0) {
            // goto LABEL_22;
        }
        if (Xf.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Xf.class, Xf.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Xf.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Xf.class, Xf.f);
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
        if (Xf.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Xf.class, Xf.a, arg4);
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
                                if (v138 == 234) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 237) {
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
        if (((int)(NativeSupport.raw(60023, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 60023, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(60024, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 60024, v110);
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
        if (((int)(NativeSupport.raw(60025, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 60025, v113);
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

    // native EA: 0x46ef428592c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Xf.a(arg0);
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

    // native EA: 0x46ef42859940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Xf.class == 0) {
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
        if (Xf.class == 0) {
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
        if (((int)(NativeSupport.raw(60026, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 60026, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(60027, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 60027, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(60028, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 60028, v79);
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
            super.<init>(v86, Xf.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef4285aaf0  (()V)
    // lift confidence: low
    private static void _4c7cdd4d1e154bad5d17c452ed7edaee() {
            long v22;
            long v29;
            long v30;
            long v34;
            long v35;
            long v39;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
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
            long v113;
            long v119;
            long v121;
            long v127;
            long v134;
            long v144;
            long v146;
            long v152;
            long v154;
            long v158;
            long v162;
            long v166;
            long v170;
            long v171;
            long v173;
            long v177;
            long v178;
            long v179;
            long v181;
            long v185;
            long v189;
            int v190;
            int v191;
            long v198;
            long v208;
            long v214;
            long v222;
            long v225;
            long v228;
            long v231;
            long v237;
            int v238;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v266;
            byte v275;
            byte v276;
            byte v277;
            long v282;
            long v283;
            long v286;
            long v287;
            long v288;
            long v289;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            int v297;
            long v323;
            int v324;
            long v326;
            int v327;
            Object[] v328 = new Object[2];
            Object[] v330 = new Object[4];
            Object[] v332 = new Object[6];
            Object[] v334 = new Object[12];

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
            // goto LABEL_280;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.zv == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Xf.class == 0) {
            // goto LABEL_4;
        }
        if (Xf.a == 0) {
            // goto LABEL_4;
        }
        Xf.a = odd.zv(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Xf.f == 0) {
            // goto LABEL_4;
        }
        Xf.f = new Object[(int)12];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Xf.g == 0) {
            // goto LABEL_4;
        }
        Xf.g = new String[(int)12];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Xf.a == 0) {
            // goto LABEL_4;
        }
        Xf.a();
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
            // goto LABEL_280;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Xf.class == 0) {
            // goto LABEL_4;
        }
        if (Xf.d == 0) {
            // goto LABEL_4;
        }
        Xf.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Xf.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = Xf.a ^ 0x59151B871A59;
        if (((int)(NativeSupport.raw(60029, v296))) != 0) {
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
            v30 = sub_46EF4360ED20(env, 60029, v49);
        }
        v34 = Cipher.getInstance(v30);
        if (((int)(NativeSupport.raw(60030, v295))) != 0) {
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
            v35 = sub_46EF4360ED20(env, 60030, v52);
        }
        v39 = new byte[8];
        if (v39 != 0) {
            v287 = HIBYTE(Xf.a);
            v289 = SHIBYTE(Xf.a);
            v266 = (int)(SHIBYTE(Xf.a));
            if ((((int)0) >= v39.length) || (((int)0) < 0)) {
                // label LABEL_283:
                // label LABEL_281:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v39, (int)0, 1, v266);
            while (1) {
                v266 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v39 == 0) {
                    break;
                }
                if ((((int)1) >= v39.length) || (((int)1) < 0)) {
                    // goto LABEL_283;
                }
                NativeSupport.setByteArrayRegion(v39, (int)1, 1, v266);
                if (0 >= 0xFF) {
                    v326 = Cipher.getInstance(v30);
                    v327 = SecretKeyFactory.getInstance(v35);
                    SecretKeyFactory.getInstance(v35) = v327;
                } else {
                    v54 = 0 + 1;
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
                        if (v326 == 0) {
                            break;
                        }
                        v326.init(2, SecretKeyFactory.getInstance(v35).generateSecret(v39), v63);
                        v70 = new String[(int)3];
                        if (v70 != 0) {
                            if (((int)(NativeSupport.raw(60031, v294))) != 0) {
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
                                v73 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v294 = v73.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v75 = NewGlobalRef(v294);
                                v72 = sub_46EF4360ED20(env, 60031, v75);
                            }
                            v297 = sub_46EF4360F510(env, v72);
                            while (1) {
                                v286 = v54;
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
                                    // goto LABEL_280;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v84 = v72.substring((-1) + 1, v82);
                                if (((int)(NativeSupport.raw(60033, v293))) != 0) {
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
                                    v293 = v86.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v88 = NewGlobalRef(v293);
                                    v85 = sub_46EF4360ED20(env, 60033, v88);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v84 == 0) {
                                    // goto LABEL_280;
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
                                    // goto LABEL_280;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v92 = v34.doFinal(v90);
                                if (Xf.class == 0) {
                                    break;
                                }
                                if (Xf.a == 0) {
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
                                if ((Xf.a(v34.doFinal(v90))) == 0) {
                                    // goto LABEL_280;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v97 = Xf.a(v34.doFinal(v90)).intern();
                                v98 = (-1) >> 64;
                                if (((int)v286) < 0xFF) {
                                    v103 = v286 + 1;
        }
                                if (v70 == 0) {
                                    // goto LABEL_280;
                                }
                                v70[0] = v98;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if ((16 + v81) >= v297) {
                                    if (Xf.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Xf.b == 0) {
                                        // goto LABEL_4;
                                    }
                                    Xf.b = v70;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (ConcurrentHashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v113 = new ConcurrentHashMap();
                                    if (v113 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v113 == 0) {
                                        // goto LABEL_280;
                                    }
                                    super.<init>();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Xf.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Xf.c == 0) {
                                        // goto LABEL_4;
                                    }
                                    Xf.c = v113;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(60032, v288))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v119 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v121 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v121[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v121[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v121[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v127 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_4;
                                        }
                                        v119.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v134 = new Class[2];
                                        if (Integer.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Integer.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v134[0] = Integer.TYPE;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v134[1] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v144 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v146 = new Object[3];
                                        v146[0] = v119;
                                        v146[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                        v146[2] = v144;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v288 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v288 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v152 = NewGlobalRef(v288);
                                        v288 = sub_46EF4360ED20(env, 60032, v152);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v154 = new Object[2];
                                    if (Integer.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Integer.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v158 = Integer.valueOf();
                                    v154[0] = v158;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v162 = Long.valueOf();
                                    v154[1] = v162;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_4;
                                    }
                                    v166 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Xf.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Xf.o == 0) {
                                        // goto LABEL_4;
                                    }
                                    Xf.o = v166;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(60034, v292))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v171 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v292 = v171.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v173 = NewGlobalRef(v292);
                                        v170 = sub_46EF4360ED20(env, 60034, v173);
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
                                    v177 = Cipher.getInstance(v170);
                                    if (((int)(NativeSupport.raw(60035, v291))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v179 = NativeSupport.newString(&4522052);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v291 = v179.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v181 = NewGlobalRef(v291);
                                        v178 = sub_46EF4360ED20(env, 60035, v181);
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
                                    v185 = new byte[8];
                                    if (v185 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v266 = __PAIR64__((int)(v287 >>> 32), v289);
                                    if ((((int)0) >= v185.length) || (((int)0) < 0)) {
                                        // goto LABEL_283;
                                    }
                                    NativeSupport.setByteArrayRegion(v185, (int)0, 1, v266);
                                    while (1) {
                                        v282 = 1;
                                        v198 = ((long)(v29 << 8)) >> 56;
                                        v266 = (int)(((int)(v198 >>> 32)) >>> 32);
                                        v266 = (byte)v198;
                                        if (v185 == 0) {
                                            // goto LABEL_280;
                                        }
                                        if ((((int)1) >= v185.length) || (((int)1) < 0)) {
                                            // goto LABEL_283;
                                        }
                                        NativeSupport.setByteArrayRegion(v185, (int)1, 1, v266);
                                        if (0 >= 0xFF) {
                                            v323 = Cipher.getInstance(v170);
                                            v324 = SecretKeyFactory.getInstance(v178);
                                            SecretKeyFactory.getInstance(v178) = v324;
                                        } else {
                                            ++v191;
                                        }
                                        v190 = v282 + 1;
                                        v189 = 8 + 8;
                                        v283 = 0;
                                        if (v189 == 64) {
                                            if (DESKeySpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v185 == 0) {
                                                // goto LABEL_280;
                                            }
                                            super.<init>(v185);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.generateSecret == 0) {
                                                // goto LABEL_4;
                                            }
                                            if ((SecretKeyFactory.getInstance(v178)) == 0) {
                                                // goto LABEL_280;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v208 = new IvParameterSpec();
                                            if (v208 == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v208 == 0) {
                                                // goto LABEL_280;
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
                                            if (v323 == 0) {
                                                // goto LABEL_280;
                                            }
                                            v323.init(2, SecretKeyFactory.getInstance(v178).generateSecret(v185), v208);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v214 = new byte[8];
                                            if (v214 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)0) >= v214.length) {
                                                // goto LABEL_283;
                                            }
                                            if (((int)0) < 0) {
                                                // goto LABEL_283;
                                            }
                                            v277 = (int)(SHIBYTE(0x548EA37505C988A));
                                            NativeSupport.setByteArrayRegion(v214, (int)0, 1, v277);
                                            if (((int)1) >= v214.length) {
                                                // goto LABEL_283;
                                            }
                                            if (((int)1) < 0) {
                                                // goto LABEL_283;
                                            }
                                            v276 = (int)(SBYTE6(0x548EA37505C988A));
                                            NativeSupport.setByteArrayRegion(v214, (int)1, 1, v276);
                                            if (((int)2) >= v214.length) {
                                                // goto LABEL_283;
                                            }
                                            if (((int)2) < 0) {
                                                // goto LABEL_283;
                                            }
                                            v275 = (int)(SBYTE5(0x548EA37505C988A));
                                            NativeSupport.setByteArrayRegion(v214, (int)2, 1, v275);
                                            v222 = (int)(0x548EA37505C988A >>> 32);
                                            v222 = SBYTE4(0x548EA37505C988A);
                                            if (((int)3) >= v214.length) {
                                                // goto LABEL_283;
                                            }
                                            if (((int)3) < 0) {
                                                // goto LABEL_283;
                                            }
                                            NativeSupport.setByteArrayRegion(v214, (int)3, 1, v222);
                                            v225 = 0x548EA37505C988A >> 24;
                                            v225 = SBYTE3(0x548EA37505C988A);
                                            if (((int)4) >= v214.length) {
                                                // goto LABEL_283;
                                            }
                                            if (((int)4) < 0) {
                                                // goto LABEL_283;
                                            }
                                            NativeSupport.setByteArrayRegion(v214, (int)4, 1, v225);
                                            v228 = 0x548EA37505C988A >> 16;
                                            v228 = SBYTE2(0x548EA37505C988A);
                                            if (((int)5) >= v214.length) {
                                                // goto LABEL_283;
                                            }
                                            if (((int)5) < 0) {
                                                // goto LABEL_283;
                                            }
                                            NativeSupport.setByteArrayRegion(v214, (int)5, 1, v228);
                                            v231 = 0x548EA37505C988A >> 8;
                                            v231 = SBYTE1(0x548EA37505C988A);
                                            if (((int)6) >= v214.length) {
                                                // goto LABEL_283;
                                            }
                                            if (((int)6) < 0) {
                                                // goto LABEL_283;
                                            }
                                            NativeSupport.setByteArrayRegion(v214, (int)6, 1, v231);
                                            if ((((int)7) >= v214.length) || (((int)7) < 0)) {
                                                // goto LABEL_283;
                                            }
                                            NativeSupport.setByteArrayRegion(v214, (int)7, 1, &0x548EA37505C988A);
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.doFinal == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v177 == 0) {
                                                // goto LABEL_280;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v237 = v177.doFinal(v214);
                                            if ((v177.doFinal(v214)) == 0) {
                                                // goto LABEL_280;
                                            }
                                            v238 = v177.doFinal(v214).length;
                                            if ((((int)0) < v238) && (((int)0) >= 0)) {
                                                v239 = GetPrimitiveArrayCritical(v237, 0);
                                                ReleasePrimitiveArrayCritical(v237, v239, 2);
                                                if ((((int)1) < v237.length) && (((int)1) >= 0)) {
                                                    v241 = GetPrimitiveArrayCritical(v237, 0);
                                                    ReleasePrimitiveArrayCritical(v237, v241, 2);
                                                    if ((((int)2) < v237.length) && (((int)2) >= 0)) {
                                                        v243 = GetPrimitiveArrayCritical(v237, 0);
                                                        ReleasePrimitiveArrayCritical(v237, v243, 2);
                                                        if ((((int)3) < v237.length) && (((int)3) >= 0)) {
                                                            v245 = GetPrimitiveArrayCritical(v237, 0);
                                                            ReleasePrimitiveArrayCritical(v237, v245, 2);
                                                            if ((((int)4) < v237.length) && (((int)4) >= 0)) {
                                                                v247 = GetPrimitiveArrayCritical(v237, 0);
                                                                ReleasePrimitiveArrayCritical(v237, v247, 2);
                                                                if ((((int)5) < v237.length) && (((int)5) >= 0)) {
                                                                    v249 = GetPrimitiveArrayCritical(v237, 0);
                                                                    ReleasePrimitiveArrayCritical(v237, v249, 2);
                                                                    if ((((int)6) < v237.length) && (((int)6) >= 0)) {
                                                                        v251 = GetPrimitiveArrayCritical(v237, 0);
                                                                        ReleasePrimitiveArrayCritical(v237, v251, 2);
                                                                        if ((((int)7) < v237.length) && (((int)7) >= 0)) {
                                                                            v253 = GetPrimitiveArrayCritical(v237, 0);
                                                                            ReleasePrimitiveArrayCritical(v237, v253, 2);
                                                                            if (((int)(v283 - 255)) <= 0xFFFFFEFF) {
                                                                            }
                                                                            Xf.e = 0x548EA37505C988A;
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_283;
                                        }
                                    }
                                }
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.charAt == 0) {
                                    // goto LABEL_4;
                                }
                                if (v283 == 0) {
                                    // goto LABEL_280;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v78 = v283.charAt(16 + v81);
                                if (0 == 255) {
                                } else {
                                    v54 = 0 + 1;
                                }
                                v79 = 0 + 1;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_280:
            // goto LABEL_281;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
