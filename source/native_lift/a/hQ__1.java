package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hQ  (readable: BridgeAssist)
// module: Bridge Assist
public class hQ extends xC {

    private bJ c; // La/bJ;
    private bJ o; // La/bJ;
    private A4 n; // La/A4;
    private AQ a; // La/AQ;
    private AQ k; // La/AQ;
    private bu h; // La/bu;
    private rR p; // La/rR;
    private rR d; // La/rR;
    private rR N; // La/rR;
    private rR S; // La/rR;
    private aZ E; // La/aZ;
    private boolean j; // Z
    private boolean X; // Z
    private static long b; // J
    private static String[] f; // [Ljava/lang/String;
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map l; // Ljava/util/Map;
    private static long[] q; // [J
    private static ConcurrentMap r; // Ljava/util/concurrent/ConcurrentMap;
    private static Map s; // Ljava/util/Map;
    private static Object[] u; // [Ljava/lang/Object;
    private static String[] v; // [Ljava/lang/String;

    public hQ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a7f0610  (()V)
    // lift confidence: low
    public void W() {
            long v15;

        super.W();
        v15 = Long.valueOf(hQ.b ^ 0x4CC112E7AF6B);
        // [invalid target] hQ.b ^ 0x4CC112E7AF6B[0] = /*value unresolved*/ null;
        self.M(hQ.b ^ 0x4CC112E7AF6B);
        return;
        // goto LABEL_19;
    }

    // native EA: 0x46ef3a7f0af0  ((La/Y5;)V)
    // lift confidence: low
    public void r(Y5 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v29;
            long v30;
            long v35;
            long v37;
            long v44;
            long v48;
            long v56;
            long v58;
            long v64;
            long v66;
            long v67;
            long v73;
            long v74;
            long v78;
            boolean v80;
            long v85;
            long v86;
            long v90;
            long v91;
            long v92;
            long v94;
            long v97;
            long v98;
            long v104;
            long v105;
            long v109;
            long v111;
            long v112;
            long v114;
            byte v115;
            byte v118;
            long v120;
            long v122;
            long v129;
            long v137;
            long v146;
            long v148;
            long v154;
            long v156;
            long v157;
            long v163;
            long v165;
            long v171;
            long v173;
            long v179;
            long v183;
            long v185;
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
            long v220;
            long v222;
            long v225;
            long v230;
            long v231;
            long v235;
            long v236;
            long v239;
            long v241;
            long v248;
            long v253;
            long v262;
            long v264;
            long v270;
            long v273;
            long v279;
            long v283;
            long v287;
            long v293;
            long v294;
            Object[] v295 = new Object[4];
            long v298;

        v8 = hQ.b ^ 0x7D2ABEA52F3F;
        if (((int)(NativeSupport.raw(43377, v293))) == 0) {
            v35 = Object.lookup();
            return;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v44 = MethodType.methodType();
            v298 = v35.findStatic();
            return;
            v48 = new Class[2];
            v48[0] = Long.TYPE;
            v48[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v35;
            v58[1] = "\u00c2";
            v58[2] = v56;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 43377, v64);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 != 0) {
            // goto LABEL_16;
        }
        if (((int)(NativeSupport.raw(43379, v293))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            if (lookup == 0) {
                // goto LABEL_89;
            }
            v90 = Object.lookup();
            // goto LABEL_89;
            v156 = env;
            v157 = NativeSupport.raw(a1, 3, Class.class, 0);
            v156 = env;
            NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
            v156 = env;
            NativeSupport.raw(a1, v157, 1, String.class);
            v156 = env;
            NativeSupport.raw(a1, v157, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_89;
            }
            v163 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            // goto LABEL_89;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            v165 = env;
            if (self.findStatic == 0) {
                v91 = NativeSupport.raw(a1);
                // goto LABEL_90;
            }
            NativeSupport.raw(a1, "c");
            v90.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (Boolean.class == 0) {
                // goto LABEL_89;
            }
            v171 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_250:
                v91 = NativeSupport.raw(a1);
                // label LABEL_90:
                v94 = env;
                if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                    v115 = v91 instanceof Pl;
                    // label LABEL_113:
                    if (v115 == 0) {
                        // goto LABEL_246;
                    }
                    // goto LABEL_204;
                }
                // goto LABEL_92;
                // goto LABEL_118;
            }
            v298 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v156 = env;
            v173 = NativeSupport.raw(a1, 3, Class.class, 0);
            v156 = env;
            NativeSupport.raw(a1, v173, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_89;
            }
            v171 = env;
            v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v173[1] = v179;
            v173[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            v183 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v156 = env;
            v185 = NativeSupport.raw(a1, 3, Object.class, 0, v173, v163);
            v185[0] = v90;
            v185[1] = "Y";
            v185[2] = v183;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v191 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 43379, v191);
            // goto LABEL_57;
            // label LABEL_89:
            v91 = NativeSupport.exceptionOccurred();
            // goto LABEL_90;
            // goto LABEL_175;
            // goto LABEL_250;
            // label LABEL_175:
            v91 = NativeSupport.raw(a1);
            // goto LABEL_90;
        }
        // label LABEL_57:
        v66 = env;
        if (Object.class == 0) {
            v92 = NativeSupport.raw(a1);
            v94 = env;
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                v118 = v92 instanceof Pl;
                // label LABEL_203:
                if (v118 != 0) {
                    // label LABEL_204:
                    // label LABEL_205:
                    if (((int)(NativeSupport.raw(43386, v293))) == 0) {
                        v239 = Object.lookup();
                        return;
                        v241 = new Class[3];
                        v241[0] = MethodHandles.Lookup.class;
                        v241[1] = String.class;
                        v241[2] = MethodType.class;
                        v248 = MethodType.methodType();
                        return;
                        v239.findStatic();
                        return;
                        v253 = new Class[3];
                        v253[0] = Object.class;
                        v253[1] = Long.TYPE;
                        v253[2] = Long.TYPE;
                        v262 = MethodType.methodType();
                        v264 = new Object[3];
                        v264[0] = v239;
                        v264[1] = "\u00c2";
                        v264[2] = v262;
                        v293 = InternalUtil.invokeMethodHandle();
                        v293 = InternalUtil.spreadOf();
                        v270 = NewGlobalRef(v293);
                        v293 = sub_46EF4360ED20(a1, 43386, v270);
                    }
                    v225 = new Object[3];
                    v225[0] = v92;
                    v230 = Long.valueOf();
                    v225[1] = v230;
                    v231 = Long.valueOf();
                    v225[2] = v231;
                    v235 = InternalUtil.invokeSpread();
                    if (v235 == 0) {
                        return;
                    }
                    v236 = env;
                    // label LABEL_247:
                    NativeSupport.raw(a1);
                    return;
                }
                // label LABEL_246:
                v236 = env;
                // goto LABEL_247;
            }
            // label LABEL_92:
            if (((int)(NativeSupport.raw(43382, v293))) != 0) {
                // goto LABEL_93;
            }
            if (Object.class == 0) {
                // goto LABEL_200;
            }
            if (lookup == 0) {
                // goto LABEL_200;
            }
            v111 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_200;
            v97 = env;
            if (Class.class == 0) {
                // goto LABEL_195;
            }
            v193 = NativeSupport.raw(a1, 3, Class.class, 0);
            v97 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_195;
            }
            NativeSupport.raw(a1, v193, 0, MethodHandles.Lookup.class);
            v97 = env;
            if (String.class == 0) {
                // goto LABEL_195;
            }
            NativeSupport.raw(a1, v193, 1, String.class);
            v97 = env;
            if (MethodType.class == 0) {
                // goto LABEL_195;
            }
            NativeSupport.raw(a1, v193, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_200;
            }
            v200 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // label LABEL_200:
            v220 = NativeSupport.exceptionOccurred();
            // goto LABEL_201;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v202 = env;
            if (self.findStatic == 0) {
                v112 = NativeSupport.raw(a1);
                // goto LABEL_110;
            }
            v287 = NativeSupport.raw(a1, "c");
            v111.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_109:
                v112 = NativeSupport.exceptionOccurred();
                // goto LABEL_110;
            }
            v207 = env;
            v208 = NativeSupport.raw(a1, 3, Class.class, 0, v287, v200, MethodHandles.Lookup.class);
            v207 = env;
            NativeSupport.raw(a1, v208, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_194;
            }
            v213 = env;
            if (Long.TYPE == 0) {
                v219 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v208[1] = v215;
            v208[2] = Long.TYPE;
            // label LABEL_194:
            // label LABEL_263:
            if ((v219 instanceof Pl) == 0) {
                v236 = env;
                // goto LABEL_247;
            }
            // goto LABEL_205;
            v207 = env;
            v273 = NativeSupport.raw(a1, 3, Object.class, 0, v208);
            v273[0] = v111;
            v273[1] = "\u00c2";
            v273[2] = v218;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v279 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 43382, v279);
            // label LABEL_93:
            v97 = env;
            v98 = NativeSupport.raw(a1, 3, Object.class, 0);
            v98[0] = v219;
            v104 = Long.valueOf();
            v98[1] = v104;
            v105 = Long.valueOf();
            v98[2] = v105;
            v109 = InternalUtil.invokeSpread();
            if (v109 != 0) {
                Throw();
            } else {
                v222 = env;
                if (NullPointerException.class == 0) {
                    v220 = NativeSupport.raw(a1);
                    // goto LABEL_201;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_200;
            // label LABEL_195:
            v220 = NativeSupport.raw(a1);
            // label LABEL_201:
            v114 = env;
            if (Pl.class == 0) {
                // label LABEL_245:
                NativeSupport.raw(a1);
                // goto LABEL_246;
            }
            v118 = NativeSupport.raw(a1, v220, Pl.class);
            // goto LABEL_203;
            // goto LABEL_194;
            v219 = NativeSupport.raw(a1);
            // goto LABEL_263;
            NativeSupport.exceptionOccurred();
            // label LABEL_119:
            // goto LABEL_246;
            // label LABEL_118:
            NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        v67 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
        v67[0] = v109;
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v73 = Long.valueOf();
        v67[1] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v74 = Long.valueOf();
        v67[2] = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_89;
        }
        v78 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (Boolean.class == 0) {
            // goto LABEL_89;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_89;
        }
        v294 = (int)(v78.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v80 = ((int)v294) == 0;
        if (v80) {
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            v85 = env;
            if (Long.valueOf != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                v86 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hQ.b ^ 0x4CC112E7AF6B[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                if (hQ.class == 0) {
                    // goto LABEL_109;
                }
                if (self.M == 0) {
                    // goto LABEL_109;
                }
                self.M(hQ.b ^ 0x4CC112E7AF6B);
                return;
                // goto LABEL_109;
                v283 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_109;
                v112 = NativeSupport.raw(a1);
            } else {
                v112 = NativeSupport.raw(a1);
            }
            // label LABEL_110:
            v114 = env;
            v115 = NativeSupport.raw(a1, v112, Pl.class);
            // goto LABEL_113;
            // goto LABEL_245;
        }
        // label LABEL_16:
        if (((int)(NativeSupport.raw(43387, v293))) == 0) {
            v120 = Object.lookup();
            return;
            v122 = new Class[3];
            v122[0] = MethodHandles.Lookup.class;
            v122[1] = String.class;
            v122[2] = MethodType.class;
            v129 = MethodType.methodType();
            return;
            v120.findStatic();
            v137 = new Class[3];
            v137[0] = Object.class;
            v137[1] = Long.TYPE;
            v137[2] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v120;
            v148[1] = "Y";
            v148[2] = v146;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 43387, v154);
        }
        v24 = new Object[3];
        v24[0] = self.n;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3a7f3ec0  ((La/YZ;)V)
    // lift confidence: low
    public void k(YZ arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v26;
            long v30;
            long v36;
            long v37;
            long v42;
            long v43;
            long v45;
            long v47;
            long v54;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v79;
            long v85;
            long v86;
            long v90;
            long v94;
            long v99;
            long v100;
            long v105;
            long v110;
            long v111;
            long v115;
            long v120;
            long v127;
            long v130;
            long v132;
            long v134;
            long v141;
            long v146;
            long v155;
            long v157;
            long v163;
            long v167;
            long v168;
            long v171;
            long v173;
            long v175;
            long v178;
            long v179;
            long v185;
            long v186;
            long v190;
            long v192;
            long v193;
            byte v194;
            long v196;
            long v197;
            long v204;
            long v206;
            long v212;
            long v214;
            long v215;
            long v220;
            long v224;
            long v226;
            long v232;
            long v234;
            long v236;
            long v239;
            long v243;
            long v245;
            long v252;
            long v257;
            long v262;
            long v265;
            long v267;
            long v273;
            long v275;
            long v278;
            long v282;
            long v284;
            long v290;
            long v291;
            long v296;
            long v298;
            long v301;
            long v302;
            long v305;
            long v310;
            long v311;
            long v315;
            long v316;
            long v319;
            long v321;
            long v328;
            long v333;
            long v342;
            long v344;
            long v352;
            long v355;
            long v357;
            long v364;
            long v372;
            long v380;
            long v383;
            long v385;
            long v391;
            long v393;
            long v399;
            long v403;
            long v405;
            long v411;
            long v416;
            long v425;
            long v427;
            long v431;
            long v438;
            long v446;
            long v447;
            long v448;
            long v450;
            long v452;

        v9 = hQ.b ^ 0x53BCFCF041ED;
        if (((int)(NativeSupport.raw(43378, v446))) == 0) {
            v45 = Object.lookup();
            return;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v450 = v45.findStatic();
            return;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "\u00c2";
            v70[2] = v68;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 43378, v76);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_17;
            // goto LABEL_120;
        }
        if (((int)(NativeSupport.raw(43380, v446))) != 0) {
            // goto LABEL_64;
        }
        if (Object.class == 0) {
            // goto LABEL_157;
        }
        if (lookup == 0) {
            // goto LABEL_157;
        }
        v167 = Object.lookup();
        // goto LABEL_157;
        v196 = env;
        if (Class.class == 0) {
            // goto LABEL_247;
        }
        v197 = NativeSupport.raw(a1, 3, Class.class, 0);
        v196 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v197, 0, MethodHandles.Lookup.class);
        v196 = env;
        if (String.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v197, 1, String.class);
        v196 = env;
        if (MethodType.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v197, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_157;
        }
        v204 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        // goto LABEL_157;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_157;
        }
        v206 = env;
        if (self.findStatic == 0) {
            v168 = NativeSupport.raw(a1);
            // goto LABEL_158;
        }
        NativeSupport.raw(a1, "c");
        v167.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (Boolean.class == 0) {
            // goto LABEL_157;
        }
        v212 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_323;
        }
        v450 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v196 = env;
        // label LABEL_247:
        v168 = NativeSupport.raw(a1);
        // goto LABEL_158;
        NativeSupport.raw(a1, v214, 0, v215);
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        v212 = env;
        if (Long.TYPE == 0) {
            // label LABEL_323:
            v168 = NativeSupport.raw(a1);
            // label LABEL_158:
            v171 = env;
            if ((NativeSupport.raw(a1, v168, Pl.class)) == 0) {
                if ((v168 instanceof Pl) == 0) {
                    // goto LABEL_164;
                }
                // goto LABEL_271;
            }
            // goto LABEL_168;
        }
        v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v214[1] = v220;
        v214[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_157;
        }
        v224 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        v196 = env;
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        v226 = NativeSupport.raw(a1, 3, Object.class, 0, v214, v204);
        v226[0] = v167;
        v226[1] = "Y";
        v226[2] = v224;
        if (InternalUtil.class == 0) {
            // goto LABEL_157;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_157;
        }
        v446 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_157;
        }
        v446 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        v232 = NewGlobalRef(v446);
        v446 = sub_46EF4360ED20(a1, 43380, v232);
        // label LABEL_64:
        v78 = env;
        if (Object.class == 0) {
            v173 = NativeSupport.raw(a1);
            // goto LABEL_166;
        }
        v79 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
        v79[0] = self;
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_162;
        }
        v85 = Long.valueOf();
        v79[1] = v85;
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        v86 = Long.valueOf();
        v79[2] = v86;
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_162;
        }
        v90 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_157:
            v168 = NativeSupport.exceptionOccurred();
            // goto LABEL_158;
        }
        // label LABEL_162:
        v173 = NativeSupport.exceptionOccurred();
        // label LABEL_166:
        v175 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_187;
        }
        if ((NativeSupport.raw(a1, v173, Pl.class)) == 0) {
            v194 = v173 instanceof Pl;
            // label LABEL_270:
            if (v194 == 0) {
                // goto LABEL_285;
            }
            // label LABEL_271:
            // goto LABEL_272;
        }
        // label LABEL_168:
        if (((int)(NativeSupport.raw(43381, v446))) != 0) {
            // goto LABEL_169;
        }
        // label LABEL_185:
        v193 = NativeSupport.exceptionOccurred();
        // label LABEL_268:
        v130 = env;
        if (Pl.class == 0) {
            // goto LABEL_284;
        }
        v194 = NativeSupport.raw(a1, v193, Pl.class);
        // goto LABEL_270;
        v178 = env;
        if (Class.class == 0) {
            // goto LABEL_267;
        }
        v275 = NativeSupport.raw(a1, 3, Class.class, 0);
        v178 = env;
        // label LABEL_267:
        v193 = NativeSupport.raw(a1);
        // goto LABEL_268;
        NativeSupport.raw(a1, v275, 2, v278);
        if (methodType == 0) {
            // goto LABEL_185;
        }
        v282 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        // goto LABEL_185;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_185;
        }
        v284 = env;
        if (self.findStatic == 0) {
            v193 = NativeSupport.raw(a1);
            // goto LABEL_268;
        }
        v438 = NativeSupport.raw(a1, "c");
        v192.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v290 = env;
        v291 = NativeSupport.raw(a1, 3, Class.class, 0, v438, v282, MethodHandles.Lookup.class);
        v290 = env;
        NativeSupport.raw(a1, v291, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_266;
        }
        v296 = env;
        if (Long.TYPE == 0) {
            v302 = NativeSupport.raw(a1);
            // goto LABEL_370;
        }
        v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v291[1] = v298;
        v291[2] = Long.TYPE;
        // label LABEL_266:
        // label LABEL_370:
        if ((v302 instanceof Pl) == 0) {
            v316 = env;
            // goto LABEL_286;
        }
        // label LABEL_272:
        if (((int)(NativeSupport.raw(43383, v446))) == 0) {
            v319 = Object.lookup();
            return;
            v321 = new Class[3];
            v321[0] = MethodHandles.Lookup.class;
            v321[1] = String.class;
            v321[2] = MethodType.class;
            v328 = MethodType.methodType();
            return;
            v319.findStatic();
            return;
            v333 = new Class[3];
            v333[0] = Object.class;
            v333[1] = Long.TYPE;
            v333[2] = Long.TYPE;
            v342 = MethodType.methodType();
            v344 = new Object[3];
            v344[0] = v319;
            v344[1] = "\u00c2";
            v344[2] = v342;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v163 = NewGlobalRef(v446);
            // goto LABEL_315;
        }
        // label LABEL_273:
        v305 = new Object[3];
        v305[0] = v302;
        v310 = Long.valueOf();
        v305[1] = v310;
        v311 = Long.valueOf();
        v305[2] = v311;
        v315 = InternalUtil.invokeSpread();
        if (v315 != 0) {
            v316 = env;
            // label LABEL_286:
            NativeSupport.raw(a1);
            return;
        }
        // label LABEL_317:
        return;
        v290 = env;
        v393 = NativeSupport.raw(a1, 3, Object.class, 0, v291);
        v393[0] = v192;
        v393[1] = "\u00c2";
        v393[2] = v301;
        v446 = InternalUtil.invokeMethodHandle();
        v446 = InternalUtil.spreadOf();
        v399 = NewGlobalRef(v446);
        v446 = sub_46EF4360ED20(a1, 43381, v399);
        // label LABEL_169:
        v178 = env;
        v179 = NativeSupport.raw(a1, 3, Object.class, 0);
        v179[0] = v315;
        v185 = Long.valueOf();
        v179[1] = v185;
        v186 = Long.valueOf();
        v179[2] = v186;
        v190 = InternalUtil.invokeSpread();
        if (v190 != 0) {
            Throw();
        } else {
            v352 = env;
            if (NullPointerException.class == 0) {
                v193 = NativeSupport.raw(a1);
                // goto LABEL_268;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_185;
        // goto LABEL_267;
        // goto LABEL_266;
        v302 = NativeSupport.raw(a1);
        // goto LABEL_370;
        NativeSupport.exceptionOccurred();
        // label LABEL_187:
        // goto LABEL_285;
        v447 = (int)(v90.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (((int)v447) != 0) {
            if (((int)(NativeSupport.raw(43384, v446))) == 0) {
                v355 = Object.lookup();
                return;
                v357 = new Class[3];
                v357[0] = MethodHandles.Lookup.class;
                v357[1] = String.class;
                v357[2] = MethodType.class;
                v364 = MethodType.methodType();
                return;
                v355.findStatic();
                v372 = new Class[4];
                v372[0] = Object.class;
                v372[1] = Object.class;
                v380 = GetStaticObjectField(Long.class);
                v372[2] = v380;
                v372[3] = Long.TYPE;
                v383 = MethodType.methodType();
                v385 = new Object[3];
                v385[0] = v355;
                v385[1] = "Y";
                v385[2] = v383;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v391 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 43384, v391);
            }
            v94 = new Object[4];
            v94[0] = self.n;
            v94[1] = arg0;
            v99 = Long.valueOf();
            v94[2] = v99;
            v100 = Long.valueOf();
            v94[3] = v100;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(43385, v446))) == 0) {
                v403 = Object.lookup();
                return;
                v405 = new Class[3];
                v405[0] = MethodHandles.Lookup.class;
                v405[1] = String.class;
                v405[2] = MethodType.class;
                v411 = MethodType.methodType();
                return;
                v452 = v403.findStatic();
                v416 = new Class[3];
                v416[0] = Object.class;
                v416[1] = Long.TYPE;
                v416[2] = Long.TYPE;
                v425 = MethodType.methodType();
                v427 = new Object[3];
                v427[0] = v403;
                v427[1] = "Y";
                v427[2] = v425;
                v446 = InternalUtil.invokeMethodHandle();
                v446 = InternalUtil.spreadOf();
                v431 = NewGlobalRef(v446);
                v446 = sub_46EF4360ED20(a1, 43385, v431);
            }
            v105 = new Object[3];
            v105[0] = arg0;
            v110 = Long.valueOf();
            v105[1] = v110;
            v111 = Long.valueOf();
            v105[2] = v111;
            v115 = InternalUtil.invokeSpread();
            return;
            v120 = Long.valueOf(hQ.b ^ 0x492A23D708B6);
        // [invalid target] hQ.b ^ 0x492A23D708B6[0] = /*value unresolved*/ null;
            if (v115 == 0) {
                // goto LABEL_317;
            }
            v115[0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_317;
            }
            v448 = self.S(v115);
            self.X = (int)v448;
            if (self == 0) {
                // label LABEL_120:
                v127 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_246;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_122;
                }
            }
            // label LABEL_17:
            if (hQ.class == 0) {
                // goto LABEL_122;
            }
            if (self.X == 0) {
                // goto LABEL_122;
            }
            v447 = self.X;
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            if (((int)v447) == 0) {
                return;
            }
            v448 = 1;
            if (((int)(NativeSupport.raw(43388, v446))) != 0) {
                // label LABEL_22:
                v25 = env;
                v26 = NativeSupport.raw(a1, 4, Object.class, 0);
                v26[0] = arg0;
                v30 = Boolean.valueOf();
                v26[1] = v30;
                v36 = Long.valueOf();
                v26[2] = v36;
                v37 = Long.valueOf();
                v26[3] = v37;
                InternalUtil.invokeSpread();
                v42 = env;
                if (NativeSupport.hasException()) {
                    v43 = NativeSupport.raw(a1);
                    // goto LABEL_123;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return;
                }
                // goto LABEL_122;
                // goto LABEL_316;
            }
            // label LABEL_122:
            v43 = NativeSupport.exceptionOccurred();
            // goto LABEL_123;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_316;
            }
            v236 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            // label LABEL_316:
            v43 = NativeSupport.raw(a1);
            // goto LABEL_123;
            NativeSupport.raw(a1, v236, 2, v239);
            if (methodType == 0) {
                // goto LABEL_122;
            }
            v243 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            // goto LABEL_122;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_122;
            }
            v245 = env;
            if (self.findStatic == 0) {
                v43 = NativeSupport.raw(a1);
                // label LABEL_123:
                v130 = env;
                if ((NativeSupport.raw(a1, v43, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(43390, v446))) == 0) {
                        v132 = Object.lookup();
                        return;
                        v134 = new Class[3];
                        v134[0] = MethodHandles.Lookup.class;
                        v134[1] = String.class;
                        v134[2] = MethodType.class;
                        v141 = MethodType.methodType();
                        return;
                        v132.findStatic();
                        return;
                        v146 = new Class[3];
                        v146[0] = Object.class;
                        v146[1] = Long.TYPE;
                        v146[2] = Long.TYPE;
                        v155 = MethodType.methodType();
                        v157 = new Object[3];
                        v157[0] = v132;
                        v157[1] = "\u00c2";
                        v157[2] = v155;
                        v446 = InternalUtil.invokeMethodHandle();
                        v446 = InternalUtil.spreadOf();
                        v163 = NewGlobalRef(v446);
                        // label LABEL_315:
                        v446 = sub_46EF4360ED20(a1, 43390, v163);
                        // goto LABEL_273;
                    }
                    // goto LABEL_273;
                }
                // label LABEL_285:
                v316 = env;
                // goto LABEL_286;
                // label LABEL_284:
                NativeSupport.raw(a1);
                // goto LABEL_285;
            }
            NativeSupport.raw(a1, "c");
            v234.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            if (Void.class == 0) {
                // goto LABEL_122;
            }
            v127 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_316;
            }
            v252 = NativeSupport.raw(a1, 4, Class.class, 0);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v252, 0, Object.class);
            if (Boolean.class == 0) {
                // goto LABEL_122;
            }
            v127 = env;
            v257 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v252[1] = v257;
            if (Long.class == 0) {
                // goto LABEL_122;
            }
            v127 = env;
            v262 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v252[2] = v262;
            v252[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_122;
            }
            v265 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            v25 = env;
            v267 = NativeSupport.raw(a1, 3, Object.class, 0, v252, v243);
            v267[0] = v234;
            v267[1] = "Y";
            v267[2] = v265;
            v446 = InternalUtil.invokeMethodHandle();
            v446 = InternalUtil.spreadOf();
            v273 = NewGlobalRef(v446);
            v446 = sub_46EF4360ED20(a1, 43388, v273);
            // goto LABEL_22;
            // goto LABEL_122;
            // goto LABEL_316;
            // label LABEL_246:
            v43 = NativeSupport.raw(a1);
            // goto LABEL_123;
        }
    }

    // native EA: 0x46ef3a7f8da0  ((La/YM;)V)
    // lift confidence: low
    public void t(YM arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v27;
            long v32;
            long v33;
            long v37;
            long v41;
            long v47;
            long v49;
            long v50;
            long v55;
            long v57;
            long v60;
            long v66;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            byte v102;
            long v104;
            long v105;
            long v107;
            long v109;
            long v115;
            long v116;
            long v120;
            byte v122;
            long v124;
            byte v125;
            long v128;
            long v129;
            long v130;
            long v132;
            long v136;
            byte v140;
            long v144;
            long v145;
            long v151;
            long v152;
            long v156;
            long v158;
            long v159;
            long v161;
            long v163;
            long v164;
            long v170;
            long v172;
            long v178;
            long v180;
            long v181;
            long v186;
            long v190;
            long v192;
            long v198;
            long v201;
            long v204;
            long v208;
            long v210;
            long v215;
            long v216;
            long v221;
            long v223;
            long v227;
            long v228;
            long v230;
            long v243;
            long v278;
            long v282;
            long v284;
            long v290;
            long v299;
            long v305;
            long v307;
            long v313;
            long v316;
            long v318;
            long v319;
            long v322;
            long v325;
            byte v329;
            long v333;
            long v334;
            long v340;
            long v341;
            long v345;
            long v347;
            long v348;
            long v350;
            long v352;
            long v354;
            long v357;
            long v362;
            long v371;
            long v374;
            long v379;
            long v382;
            long v387;
            long v389;
            long v393;
            long v395;
            long v397;
            long v398;
            long v404;
            long v408;
            long v414;
            long v416;
            long v419;
            long v424;
            long v428;
            long v430;
            long v436;
            long v438;
            long v441;
            long v445;
            long v447;
            long v452;
            long v453;
            long v458;
            long v460;
            long v464;
            long v465;
            long v468;
            long v470;
            long v477;
            long v482;
            long v485;
            long v493;
            long v495;
            long v502;
            long v508;
            long v511;
            long v515;
            long v519;
            long v520;
            long v526;
            long v527;
            long v531;
            long v533;
            long v534;
            long v536;
            long v538;
            long v544;
            long v546;
            byte v549;
            long v551;
            long v557;
            long v559;
            long v564;
            long v565;
            long v570;
            long v572;
            long v575;
            long v577;
            long v583;
            long v586;
            long v588;
            long v594;
            long v599;
            long v608;
            long v610;
            long v617;
            long v619;
            long v623;
            long v629;
            long v633;
            long v640;
            long v641;
            long v642;
            long v643;

        if (((int)(NativeSupport.raw(43389, v640))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v66 = MethodType.methodType();
            v641 = v55.findStatic();
            return;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "\u00c2";
            v80[2] = v78;
            v640 = InternalUtil.invokeMethodHandle();
            v640 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v640);
            v640 = sub_46EF4360ED20(a1, 43389, v86);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 != 0) {
            // goto LABEL_16;
        }
        if (((int)(NativeSupport.raw(43391, v640))) != 0) {
            // goto LABEL_73;
        }
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        if (lookup == 0) {
            // goto LABEL_118;
        }
        v128 = Object.lookup();
        // goto LABEL_118;
        v163 = env;
        if (Class.class == 0) {
            // goto LABEL_176;
        }
        v164 = NativeSupport.raw(a1, 3, Class.class, 0);
        v163 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_176;
        }
        NativeSupport.raw(a1, v164, 0, MethodHandles.Lookup.class);
        v163 = env;
        if (String.class == 0) {
            // goto LABEL_176;
        }
        NativeSupport.raw(a1, v164, 1, String.class);
        v163 = env;
        if (MethodType.class == 0) {
            // goto LABEL_176;
        }
        NativeSupport.raw(a1, v164, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_118;
        }
        v170 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        // goto LABEL_118;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_118;
        }
        v172 = env;
        if (self.findStatic == 0) {
            v129 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, "c");
        v128.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (Boolean.class == 0) {
            // goto LABEL_118;
        }
        v178 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_277;
        }
        v642 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v163 = env;
        // label LABEL_176:
        v129 = NativeSupport.raw(a1);
        // goto LABEL_119;
        NativeSupport.raw(a1, v180, 0, v181);
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        v178 = env;
        v186 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v180[1] = v186;
        v180[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_118;
        }
        v190 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v163 = env;
        if (Object.class == 0) {
            // goto LABEL_176;
        }
        v192 = NativeSupport.raw(a1, 3, Object.class, 0, v180, v170);
        v192[0] = v128;
        v192[1] = "Y";
        v192[2] = v190;
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_118;
        }
        v640 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_118;
        }
        v640 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v198 = NewGlobalRef(v640);
        v640 = sub_46EF4360ED20(a1, 43391, v198);
        // label LABEL_73:
        v88 = env;
        if (Object.class == 0) {
            v130 = NativeSupport.raw(a1);
            v132 = env;
            if (Pl.class == 0) {
                // goto LABEL_447;
            }
            if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                if ((v130 instanceof Pl) == 0) {
                    // goto LABEL_448;
                }
                // goto LABEL_200;
            }
            // goto LABEL_129;
        }
        v89 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
        v89[0] = self;
        if (Long.class == 0) {
            // goto LABEL_123;
        }
        if (Long.class == 0) {
            // goto LABEL_123;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_123;
        }
        v95 = Long.valueOf();
        v89[1] = v95;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v96 = Long.valueOf();
        v89[2] = v96;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_123;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_123;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_123;
        }
        v100 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_118:
            v129 = NativeSupport.exceptionOccurred();
            // goto LABEL_119;
        }
        // label LABEL_123:
        v130 = NativeSupport.exceptionOccurred();
        v132 = env;
        if (Pl.class == 0) {
            // goto LABEL_447;
        }
        if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
            v136 = env;
            // label LABEL_126:
            v140 = NativeSupport.raw(a1, v130, Pl.class);
            // label LABEL_199:
            if (v140 == 0) {
                // goto LABEL_448;
            }
            // goto LABEL_200;
        }
        // label LABEL_129:
        if (((int)(NativeSupport.raw(43394, v640))) != 0) {
            // goto LABEL_130;
        }
        if (Object.class == 0) {
            // goto LABEL_144;
        }
        if (lookup == 0) {
            // goto LABEL_144;
        }
        v161 = Object.lookup();
        // goto LABEL_144;
        v144 = env;
        if (Class.class == 0) {
            // goto LABEL_196;
        }
        v201 = NativeSupport.raw(a1, 3, Class.class, 0);
        v144 = env;
        // label LABEL_196:
        v159 = NativeSupport.raw(a1);
        // goto LABEL_197;
        NativeSupport.raw(a1, v201, 2, v204);
        if (methodType == 0) {
            // goto LABEL_144;
        }
        v208 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        // goto LABEL_144;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_144;
        }
        v210 = env;
        if (self.findStatic == 0) {
            v159 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v623 = NativeSupport.raw(a1, "c");
        v161.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_144;
        }
        if (Pl.class == 0) {
            // goto LABEL_507;
        }
        v215 = env;
        v216 = NativeSupport.raw(a1, 3, Class.class, 0, v623, v208, MethodHandles.Lookup.class);
        v215 = env;
        NativeSupport.raw(a1, v216, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        v221 = env;
        if (Long.TYPE == 0) {
            v228 = NativeSupport.raw(a1);
            // goto LABEL_430;
        }
        v223 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v216[1] = v223;
        v216[2] = Long.TYPE;
        // label LABEL_195:
        // label LABEL_430:
        v136 = env;
        // goto LABEL_126;
        v215 = env;
        v502 = NativeSupport.raw(a1, 3, Object.class, 0, v216);
        v502[0] = v161;
        v502[1] = "\u00c2";
        v502[2] = v227;
        v640 = InternalUtil.invokeMethodHandle();
        v640 = InternalUtil.spreadOf();
        v508 = NewGlobalRef(v640);
        v640 = sub_46EF4360ED20(a1, 43394, v508);
        // label LABEL_130:
        v144 = env;
        v145 = NativeSupport.raw(a1, 3, Object.class, 0);
        v145[0] = v228;
        v151 = Long.valueOf();
        v145[1] = v151;
        v152 = Long.valueOf();
        v145[2] = v152;
        v156 = InternalUtil.invokeSpread();
        v158 = env;
        if (NativeSupport.hasException()) {
            v159 = NativeSupport.raw(a1);
            // label LABEL_197:
            v230 = env;
            if (Pl.class == 0) {
                // goto LABEL_541;
            }
            v140 = NativeSupport.raw(a1, v159, Pl.class);
            // goto LABEL_199;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v156 != 0) {
                Throw(v156);
            } else {
                v316 = env;
                if (NullPointerException.class == 0) {
                    v159 = NativeSupport.raw(a1);
                    // goto LABEL_197;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_144:
        v159 = NativeSupport.exceptionOccurred();
        // goto LABEL_197;
        // goto LABEL_196;
        // goto LABEL_195;
        v228 = NativeSupport.raw(a1);
        // goto LABEL_430;
        v102 = v100.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (v102 == 0) {
            return;
        }
        if (self == 0) {
            v318 = env;
            if (NullPointerException.class == 0) {
                v130 = NativeSupport.raw(a1);
                v132 = env;
                if (Pl.class == 0) {
                    // goto LABEL_447;
                }
                if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                    v329 = v130 instanceof Pl;
                    // label LABEL_391:
                    if (v329 == 0) {
                        // goto LABEL_448;
                    }
                    // goto LABEL_392;
                }
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
        }
        if (hQ.class == 0) {
            // goto LABEL_285;
        }
        v104 = env;
        if (self.n == 0) {
            v322 = NativeSupport.raw(a1);
            // goto LABEL_288;
        }
        v105 = NativeSupport.raw(a1, self, self.n);
        if (NativeSupport.hasException()) {
            // label LABEL_280:
            v319 = NativeSupport.exceptionOccurred();
            // goto LABEL_281;
        }
        if (((int)(NativeSupport.raw(43397, v640))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_280;
            }
            if (lookup == 0) {
                // goto LABEL_280;
            }
            v395 = Object.lookup();
            // goto LABEL_280;
            v397 = env;
            v398 = NativeSupport.raw(a1, 3, Class.class, 0);
            v397 = env;
            NativeSupport.raw(a1, v398, 0, MethodHandles.Lookup.class);
            v397 = env;
            NativeSupport.raw(a1, v398, 1, String.class);
            v397 = env;
            NativeSupport.raw(a1, v398, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_280;
            }
            v404 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            if (hQ.class == 0) {
                // goto LABEL_280;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_280;
            }
            v408 = env;
            if (self.findStatic == 0) {
                v319 = NativeSupport.raw(a1);
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, "c");
            v642 = v395.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            if (Boolean.class == 0) {
                // goto LABEL_280;
            }
            v414 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_440:
                v319 = NativeSupport.raw(a1);
                // label LABEL_281:
                v132 = env;
                if ((NativeSupport.raw(a1, v319, Pl.class)) == 0) {
                    if ((v319 instanceof Pl) == 0) {
                        // goto LABEL_448;
                    }
                    // label LABEL_392:
                    if (((int)(NativeSupport.raw(43403, v640))) != 0) {
                        // goto LABEL_201;
                    }
                    v468 = Object.lookup();
                    return;
                    v470 = new Class[3];
                    v470[0] = MethodHandles.Lookup.class;
                    v470[1] = String.class;
                    v470[2] = MethodType.class;
                    v477 = MethodType.methodType();
                    return;
                    v468.findStatic();
                    return;
                    v482 = new Class[3];
                    v485 = env;
                    NativeSupport.raw(a1, v482, 0, Object.class);
                    v482[1] = Long.TYPE;
                    v482[2] = Long.TYPE;
                    v493 = MethodType.methodType();
                    v495 = new Object[3];
                    v495[0] = v468;
                    v495[1] = "\u00c2";
                    v495[2] = v493;
                    v640 = InternalUtil.invokeMethodHandle();
                    v640 = InternalUtil.spreadOf();
                    v278 = NewGlobalRef(v640);
                    // goto LABEL_240;
                }
                // goto LABEL_294;
                // label LABEL_447:
                NativeSupport.raw(a1);
                // label LABEL_448:
                Throw(v319);
                return;
            }
            v643 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v397 = env;
            v416 = NativeSupport.raw(a1, 4, Class.class, 0);
            v397 = env;
            NativeSupport.raw(a1, v416, 0, Object.class);
            v419 = env;
            NativeSupport.raw(a1, v416, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_280;
            }
            v414 = env;
            v424 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v416[2] = v424;
            v416[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_280;
            }
            v428 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            v397 = env;
            v430 = NativeSupport.raw(a1, 3, Object.class, 0, v416, v404);
            v430[0] = v395;
            v430[1] = "Y";
            v430[2] = v428;
            if (InternalUtil.class == 0) {
                // goto LABEL_280;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_280;
            }
            v640 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_280;
            }
            v640 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_280;
            }
            v436 = NewGlobalRef(v640);
            v640 = sub_46EF4360ED20(a1, 43397, v436);
            // goto LABEL_92;
            // goto LABEL_431;
            // goto LABEL_440;
            // label LABEL_431:
            v319 = NativeSupport.raw(a1);
            // goto LABEL_281;
        }
        // label LABEL_92:
        v107 = env;
        if (Object.class == 0) {
            v322 = NativeSupport.raw(a1);
            // goto LABEL_288;
        }
        v109 = NativeSupport.raw(a1, 4, Object.class, 0);
        v109[0] = v105;
        v109[1] = arg0;
        if (Long.class == 0) {
            // goto LABEL_285;
        }
        if (Long.class == 0) {
            // goto LABEL_285;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_285;
        }
        v115 = Long.valueOf();
        v109[2] = v115;
        if (NativeSupport.hasException()) {
            // goto LABEL_280;
        }
        v116 = Long.valueOf();
        v109[3] = v116;
        if (NativeSupport.hasException()) {
            // goto LABEL_280;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_285;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_285;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_285;
        }
        v120 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_280;
        }
        // label LABEL_285:
        v322 = NativeSupport.exceptionOccurred();
        // label LABEL_288:
        v132 = env;
        if (Pl.class == 0) {
            // goto LABEL_447;
        }
        if ((NativeSupport.raw(a1, v322, Pl.class)) == 0) {
            v325 = env;
            // label LABEL_291:
            v329 = NativeSupport.raw(a1, v322, Pl.class);
            // goto LABEL_391;
        }
        // label LABEL_294:
        if (((int)(NativeSupport.raw(43400, v640))) != 0) {
            // goto LABEL_295;
        }
        if (Object.class == 0) {
            // goto LABEL_309;
        }
        if (lookup == 0) {
            // goto LABEL_309;
        }
        v350 = Object.lookup();
        // goto LABEL_309;
        v333 = env;
        if (Class.class == 0) {
            // goto LABEL_388;
        }
        v438 = NativeSupport.raw(a1, 3, Class.class, 0);
        v333 = env;
        // label LABEL_388:
        v348 = NativeSupport.raw(a1);
        // goto LABEL_389;
        NativeSupport.raw(a1, v438, 2, v441);
        if (methodType == 0) {
            // goto LABEL_309;
        }
        v445 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        // goto LABEL_309;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_309;
        }
        v447 = env;
        if (self.findStatic == 0) {
            v348 = NativeSupport.raw(a1);
            // goto LABEL_389;
        }
        v629 = NativeSupport.raw(a1, "c");
        v350.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_309;
        }
        if (Pl.class == 0) {
            // goto LABEL_507;
        }
        v452 = env;
        v453 = NativeSupport.raw(a1, 3, Class.class, 0, v629, v445, MethodHandles.Lookup.class);
        v452 = env;
        NativeSupport.raw(a1, v453, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_387;
        }
        v458 = env;
        if (Long.TYPE == 0) {
            v465 = NativeSupport.raw(a1);
            // goto LABEL_479;
        }
        v460 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v453[1] = v460;
        v453[2] = Long.TYPE;
        // label LABEL_387:
        // label LABEL_479:
        v325 = env;
        // goto LABEL_291;
        v452 = env;
        v538 = NativeSupport.raw(a1, 3, Object.class, 0, v453);
        v538[0] = v350;
        v538[1] = "\u00c2";
        v538[2] = v464;
        v640 = InternalUtil.invokeMethodHandle();
        v640 = InternalUtil.spreadOf();
        v544 = NewGlobalRef(v640);
        v640 = sub_46EF4360ED20(a1, 43400, v544);
        // label LABEL_295:
        v333 = env;
        v334 = NativeSupport.raw(a1, 3, Object.class, 0);
        v334[0] = v465;
        v340 = Long.valueOf();
        v334[1] = v340;
        v341 = Long.valueOf();
        v334[2] = v341;
        v345 = InternalUtil.invokeSpread();
        v347 = env;
        if (NativeSupport.hasException()) {
            v348 = NativeSupport.raw(a1);
            // label LABEL_389:
            v230 = env;
            if (Pl.class == 0) {
                // goto LABEL_541;
            }
            v329 = NativeSupport.raw(a1, v348, Pl.class);
            // goto LABEL_391;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v345 != 0) {
                Throw(v345);
            } else {
                v511 = env;
                if (NullPointerException.class == 0) {
                    v348 = NativeSupport.raw(a1);
                    // goto LABEL_389;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_309:
        v348 = NativeSupport.exceptionOccurred();
        // goto LABEL_389;
        // goto LABEL_388;
        // goto LABEL_387;
        v465 = NativeSupport.raw(a1);
        // goto LABEL_479;
        v122 = v120.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_280;
        }
        if (v122 == 0) {
            return;
        }
        if (self == 0) {
            v124 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_450;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_443:
                v130 = NativeSupport.exceptionOccurred();
                v132 = env;
                if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                    if ((v130 instanceof Pl) == 0) {
                        // goto LABEL_448;
                    }
                    // goto LABEL_512;
                }
                // goto LABEL_454;
                // goto LABEL_447;
            }
        }
        if (hQ.class == 0) {
            v515 = NativeSupport.exceptionOccurred();
            // label LABEL_452:
            v132 = env;
            if ((NativeSupport.raw(a1, v515, Pl.class)) == 0) {
                v546 = env;
                // label LABEL_481:
                v549 = NativeSupport.raw(a1, v515, Pl.class);
                // goto LABEL_511;
            }
            // label LABEL_454:
            if (((int)(NativeSupport.raw(43404, v640))) != 0) {
                // goto LABEL_455;
            }
            if (Object.class == 0) {
                // goto LABEL_470;
            }
            if (lookup == 0) {
                // goto LABEL_470;
            }
            v536 = Object.lookup();
            // goto LABEL_470;
            v519 = env;
            if (Class.class == 0) {
                // goto LABEL_508;
            }
            v551 = NativeSupport.raw(a1, 3, Class.class, 0);
            v519 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_508;
            }
            NativeSupport.raw(a1, v551, 0, MethodHandles.Lookup.class);
            v519 = env;
            if (String.class == 0) {
                // goto LABEL_508;
            }
            NativeSupport.raw(a1, v551, 1, String.class);
            v519 = env;
            if (MethodType.class == 0) {
                // goto LABEL_508;
            }
            NativeSupport.raw(a1, v551, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_470;
            }
            v557 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_470;
            }
            // goto LABEL_470;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_470;
            }
            v559 = env;
            if (self.findStatic == 0) {
                v534 = NativeSupport.raw(a1);
                // goto LABEL_509;
            }
            v633 = NativeSupport.raw(a1, "c");
            v641 = v536.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_470:
                v534 = NativeSupport.exceptionOccurred();
                // goto LABEL_509;
            }
            v564 = env;
            v565 = NativeSupport.raw(a1, 3, Class.class, 0, v633, v557, MethodHandles.Lookup.class, v640);
            v564 = env;
            NativeSupport.raw(a1, v565, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_506;
            }
            v570 = env;
            if (Long.TYPE == 0) {
                v583 = NativeSupport.raw(a1);
                // goto LABEL_549;
            }
            v572 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v565[1] = v572;
            v565[2] = Long.TYPE;
            // label LABEL_506:
            // label LABEL_549:
            v546 = env;
            // goto LABEL_481;
            v564 = env;
            v577 = NativeSupport.raw(a1, 3, Object.class, 0, v565);
            v577[0] = v536;
            v577[1] = "\u00c2";
            v577[2] = v575;
            v640 = InternalUtil.invokeMethodHandle();
            v640 = InternalUtil.spreadOf();
            v617 = NewGlobalRef(v640);
            v640 = sub_46EF4360ED20(a1, 43404, v617);
            // label LABEL_455:
            v519 = env;
            v520 = NativeSupport.raw(a1, 3, Object.class, 0);
            v520[0] = v583;
            if (Long.class == 0) {
                // goto LABEL_470;
            }
            if (Long.class == 0) {
                // goto LABEL_470;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_470;
            }
            v526 = Long.valueOf();
            v520[1] = v526;
            if (NativeSupport.hasException()) {
                // goto LABEL_470;
            }
            v527 = Long.valueOf();
            v520[2] = v527;
            if (NativeSupport.hasException()) {
                // goto LABEL_470;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_470;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_470;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_470;
            }
            v531 = InternalUtil.invokeSpread();
            v533 = env;
            if (NativeSupport.hasException()) {
                v534 = NativeSupport.raw(a1);
                // goto LABEL_509;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_470;
            }
            if (v531 != 0) {
                Throw(v531);
                // goto LABEL_470;
            }
            v619 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_470;
            v534 = NativeSupport.raw(a1);
            // label LABEL_509:
            v230 = env;
            v549 = NativeSupport.raw(a1, v534, Pl.class);
            // label LABEL_511:
            if (v549 == 0) {
                // goto LABEL_448;
            }
            // label LABEL_512:
            if (((int)(NativeSupport.raw(43407, v640))) != 0) {
                // goto LABEL_201;
            }
            v586 = Object.lookup();
            return;
            v588 = new Class[3];
            v588[0] = MethodHandles.Lookup.class;
            v588[1] = String.class;
            v588[2] = MethodType.class;
            v594 = MethodType.methodType();
            return;
            v641 = v586.findStatic();
            return;
            v599 = new Class[3];
            v599[0] = Object.class;
            v599[1] = Long.TYPE;
            v599[2] = Long.TYPE;
            v608 = MethodType.methodType();
            v610 = new Object[3];
            v610[0] = v586;
            v610[1] = "\u00c2";
            v610[2] = v608;
            v640 = InternalUtil.invokeMethodHandle();
            v640 = InternalUtil.spreadOf();
            v278 = NewGlobalRef(v640);
            // goto LABEL_240;
            // label LABEL_541:
            NativeSupport.raw(a1);
            // goto LABEL_448;
            // label LABEL_508:
            v534 = NativeSupport.raw(a1);
            // goto LABEL_509;
            // goto LABEL_506;
            v583 = NativeSupport.raw(a1);
            // goto LABEL_549;
            // label LABEL_507:
            v243 = NativeSupport.exceptionOccurred();
            // goto LABEL_211;
            // goto LABEL_447;
        }
        v124 = env;
        if (self.j == 0) {
            // label LABEL_450:
            v515 = NativeSupport.raw(a1);
            // goto LABEL_452;
        }
        v125 = NativeSupport.raw(a1, self, self.j);
        if (NativeSupport.hasException()) {
            // goto LABEL_443;
        }
        if (v125 == 0) {
            return;
        }
        // label LABEL_16:
        if (((int)(NativeSupport.raw(43409, v640))) == 0) {
            v282 = Object.lookup();
            return;
            v284 = new Class[3];
            v284[0] = MethodHandles.Lookup.class;
            v284[1] = String.class;
            v284[2] = MethodType.class;
            v290 = MethodType.methodType();
            return;
            v642 = v282.findStatic();
            v299 = new Class[3];
            v299[0] = Object.class;
            v299[1] = Long.TYPE;
            v299[2] = Long.TYPE;
            v305 = MethodType.methodType();
            v307 = new Object[3];
            v307[0] = v282;
            v307[1] = "Y";
            v307[2] = v305;
            v640 = InternalUtil.invokeMethodHandle();
            v640 = InternalUtil.spreadOf();
            v313 = NewGlobalRef(v640);
            v640 = sub_46EF4360ED20(a1, 43409, v313);
        }
        v27 = new Object[3];
        v27[0] = self.o;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v37.longValue();
        if (((int)(NativeSupport.raw(43410, v640))) == 0) {
            v352 = Object.lookup();
            return;
            v354 = new Class[3];
            v357 = env;
            NativeSupport.raw(a1, v354, 0, MethodHandles.Lookup.class);
            v354[1] = String.class;
            v354[2] = MethodType.class;
            v362 = MethodType.methodType();
            v352.findStatic();
            v371 = new Class[4];
            v374 = env;
            NativeSupport.raw(a1, v371, 0, Object.class);
            v379 = env;
            v382 = NativeSupport.raw(a1, Long.class);
            v371[1] = v382;
            v371[2] = Long.TYPE;
            v371[3] = Long.TYPE;
            v387 = MethodType.methodType();
            v389 = new Object[3];
            v389[0] = v352;
            v389[1] = "Y";
            v389[2] = v387;
            v640 = InternalUtil.invokeMethodHandle();
            v640 = InternalUtil.spreadOf();
            v393 = NewGlobalRef(v640);
            v640 = sub_46EF4360ED20(a1, 43410, v393);
        }
        v41 = new Object[4];
        v41[0] = self.E;
        v47 = Long.valueOf();
        v41[1] = v47;
        v49 = Long.valueOf();
        v41[2] = v49;
        v50 = Long.valueOf();
        v41[3] = v50;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3a7ff6a0  ((La/YW;)V)
    // lift confidence: low
    public void Z(YW arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            byte v23;
            long v25;
            long v29;
            long v33;
            long v37;
            int v39;
            long v42;
            long v47;
            long v52;
            long v53;
            long v58;
            long v60;
            long v63;
            long v69;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v93;
            long v94;
            long v117;
            long v118;
            long v124;
            long v125;
            long v129;
            long v131;
            long v132;
            long v178;
            long v182;
            long v184;
            long v187;
            long v192;
            long v202;
            long v209;
            long v211;
            long v217;
            long v219;
            long v301;
            long v302;
            long v308;
            long v312;
            long v315;
            long v316;
            long v320;
            long v321;
            long v325;
            long v327;
            long v333;
            long v360;
            long v362;
            long v369;
            long v377;
            long v388;
            long v391;
            long v393;
            long v399;
            long v408;
            long v413;
            long v414;
            long v415;

        if (((int)(NativeSupport.raw(43392, v414))) == 0) {
            v58 = Object.lookup();
            return;
            v60 = new Class[3];
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v69 = MethodType.methodType();
            v413 = v58.findStatic();
            return;
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v58;
            v83[1] = "\u00c2";
            v83[2] = v81;
            v414 = InternalUtil.invokeMethodHandle();
            v414 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v414);
            v414 = sub_46EF4360ED20(a1, 43392, v89);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_83;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
        }
        if (hQ.class == 0) {
            v94 = NativeSupport.exceptionOccurred();
            // goto LABEL_85;
        }
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.X);
        if (NativeSupport.hasException()) {
            // label LABEL_80:
            v91 = NativeSupport.exceptionOccurred();
            v93 = env;
            if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                // goto LABEL_190;
            }
            // goto LABEL_87;
        }
        if (v20 == 0) {
            if (v23 == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(43398, v414))) != 0) {
                // goto LABEL_105;
            }
            if (Object.class == 0) {
                // goto LABEL_185;
            }
            if (lookup == 0) {
                // goto LABEL_185;
            }
            v219 = Object.lookup();
            // goto LABEL_185;
            v301 = env;
            if (Class.class == 0) {
                // goto LABEL_281;
            }
            v302 = NativeSupport.raw(a1, 3, Class.class, 0);
            v301 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, v302, 0, MethodHandles.Lookup.class);
            v301 = env;
            if (String.class == 0) {
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, v302, 1, String.class);
            v301 = env;
            if (MethodType.class == 0) {
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, v302, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_185;
            }
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (hQ.class == 0) {
                // goto LABEL_185;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_185;
            }
            v312 = env;
            if (self.findStatic != 0) {
                v408 = NativeSupport.raw(a1, "c");
                v219.findStatic();
                // goto LABEL_185;
                v301 = env;
                // label LABEL_281:
                v132 = NativeSupport.raw(a1);
                // goto LABEL_186;
                NativeSupport.raw(a1, v315, 0, v316);
                if (Long.class == 0) {
                    // goto LABEL_185;
                }
                v320 = env;
                v321 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v315[1] = v321;
                v315[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_185;
                }
                v325 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v301 = env;
                v327 = NativeSupport.raw(a1, 3, Object.class, 0, v315);
                v327[0] = v219;
                v327[1] = "Y";
                v327[2] = v325;
                if (InternalUtil.class == 0) {
                    // goto LABEL_185;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_185;
                }
                v414 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_185;
                }
                v414 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v333 = NewGlobalRef(v414);
                v414 = sub_46EF4360ED20(a1, 43398, v333);
                // label LABEL_105:
                v117 = env;
                v118 = NativeSupport.raw(a1, 3, Object.class, 0);
                v118[0] = arg0;
                if (Long.class == 0) {
                    // goto LABEL_153;
                }
                if (Long.class == 0) {
                    // goto LABEL_153;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_153;
                }
                v124 = Long.valueOf();
                v118[1] = v124;
                v125 = Long.valueOf();
                v118[2] = v125;
                v129 = InternalUtil.invokeSpread();
                v131 = env;
                if (NativeSupport.hasException()) {
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_186;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if ((v129 == 0) || ((v129 instanceof j1) == 0)) {
                        return;
                    }
                    // goto LABEL_21;
                    // goto LABEL_153;
                }
                // goto LABEL_185;
                // label LABEL_153:
                v178 = NativeSupport.exceptionOccurred();
                // goto LABEL_211;
                // label LABEL_185:
                v132 = NativeSupport.exceptionOccurred();
                // goto LABEL_186;
                // goto LABEL_210;
                // goto LABEL_281;
                v132 = NativeSupport.raw(a1);
            } else {
                v132 = NativeSupport.raw(a1);
            }
            // label LABEL_186:
            v93 = env;
            if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                // goto LABEL_190;
            }
            // goto LABEL_213;
            // goto LABEL_189;
        }
        if (v23 == 0) {
            return;
        }
        // label LABEL_21:
        if (((int)(NativeSupport.raw(43401, v414))) == 0) {
            v182 = Object.lookup();
            return;
            v184 = new Class[3];
            v187 = env;
            NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
            v184[1] = String.class;
            v184[2] = MethodType.class;
            v192 = MethodType.methodType();
            v415 = v182.findStatic();
            v202 = new Class[2];
            v202[0] = Integer.TYPE;
            v202[1] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v182;
            v211[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v211[2] = v209;
            v414 = InternalUtil.invokeMethodHandle();
            v414 = InternalUtil.spreadOf();
            v217 = NewGlobalRef(v414);
            v414 = sub_46EF4360ED20(a1, 43401, v217);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v39 = v37.intValue();
        self.X = v39;
        if (((int)(NativeSupport.raw(43402, v414))) == 0) {
            v360 = Object.lookup();
            return;
            v362 = new Class[3];
            v362[0] = MethodHandles.Lookup.class;
            v362[1] = String.class;
            v362[2] = MethodType.class;
            v369 = MethodType.methodType();
            return;
            v360.findStatic();
            v377 = new Class[4];
            v377[0] = Object.class;
            v377[1] = Boolean.TYPE;
            v388 = GetStaticObjectField(Long.class);
            v377[2] = v388;
            v377[3] = Long.TYPE;
            v391 = MethodType.methodType();
            v393 = new Object[3];
            v393[0] = v360;
            v393[1] = "Y";
            v393[2] = v391;
            v414 = InternalUtil.invokeMethodHandle();
            v414 = InternalUtil.spreadOf();
            v399 = NewGlobalRef(v414);
            v414 = sub_46EF4360ED20(a1, 43402, v399);
        }
        v42 = new Object[4];
        v42[0] = arg0;
        v47 = Boolean.valueOf();
        v42[1] = v47;
        v52 = Long.valueOf();
        v42[2] = v52;
        v53 = Long.valueOf();
        v42[3] = v53;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3a803bc0  ((La/YV;)V)
    // lift confidence: low
    public void O(YV arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v40;
            long v46;
            long v47;
            long v51;
            long v57;
            long v58;
            long v63;
            long v64;
            long v66;
            long v68;
            long v75;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v100;
            long v102;
            long v109;
            long v113;
            long v116;
            long v122;
            long v125;
            long v127;
            long v133;
            long v136;
            long v138;
            long v139;
            long v145;
            long v146;
            long v150;
            long v152;
            long v153;
            long v155;
            long v162;
            long v164;
            long v170;
            long v171;
            long v176;
            long v178;
            long v181;
            long v182;
            long v185;
            long v191;
            long v198;
            long v202;
            long v203;
            long v209;
            long v210;
            long v212;
            long v214;
            long v217;
            long v218;
            long v224;
            long v226;
            long v231;
            long v233;
            long v239;
            long v243;
            long v245;
            long v251;
            long v253;
            long v259;
            long v260;
            long v264;
            long v270;
            long v271;
            int v275;
            long v280;
            long v284;
            long v286;
            long v293;
            long v298;
            long v307;
            long v309;
            long v315;
            long v321;
            long v326;
            long v327;
            long v331;
            long v332;
            long v335;
            long v337;
            long v344;
            long v349;
            long v358;
            long v360;
            long v367;
            long v371;
            long v373;
            long v376;
            long v380;
            long v382;
            long v389;
            long v394;
            long v399;
            long v402;
            long v404;
            long v410;
            long v412;
            long v415;
            long v417;
            long v421;
            long v422;
            long v428;
            long v429;
            long v433;
            long v435;
            long v436;
            byte v437;
            long v439;
            long v445;
            long v449;
            long v455;
            long v459;
            long v461;
            long v467;
            long v469;
            long v472;
            long v476;
            long v478;
            long v484;
            long v485;
            long v490;
            long v492;
            long v495;
            long v497;
            long v503;
            long v506;
            long v508;
            long v515;
            long v520;
            long v529;
            long v531;
            long v539;
            long v542;
            long v545;
            long v546;
            long v552;
            long v554;
            long v560;
            long v561;
            long v562;
            Object[] v563 = new Object[6];
            long v564;
            long v565;
            long v566;
            long v568;

        v9 = hQ.b ^ 0x71D039DE2F4C;
        if (((int)(NativeSupport.raw(43405, v560))) == 0) {
            v66 = Object.lookup();
            return;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v75 = MethodType.methodType();
            v564 = v66.findStatic();
            return;
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v66;
            v91[1] = "\u00c2";
            v91[2] = v89;
            v560 = InternalUtil.invokeMethodHandle();
            v560 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v560);
            v560 = sub_46EF4360ED20(a1, 43405, v97);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(43406, v560))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_88;
            }
            if (lookup == 0) {
                // goto LABEL_88;
            }
            v99 = Object.lookup();
            // goto LABEL_88;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_113;
            }
            v102 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
            v24 = env;
            if (String.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v102, 1, String.class);
            v24 = env;
            if (MethodType.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v102, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_88;
            }
            v109 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            if (hQ.class == 0) {
                // goto LABEL_88;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_88;
            }
            v113 = env;
            if (self.findStatic == 0) {
                v100 = NativeSupport.raw(a1);
                // goto LABEL_114;
            }
            v545 = NativeSupport.raw(a1, "c");
            v564 = v99.findStatic();
            // goto LABEL_88;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_113;
            }
            v116 = NativeSupport.raw(a1, 2, Class.class, 0, v545, v109, MethodHandles.Lookup.class, v560);
            if (Long.class == 0) {
                // label LABEL_88:
                v100 = NativeSupport.exceptionOccurred();
                // goto LABEL_114;
            }
            v40 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_157;
            }
            v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v116[0] = v122;
            v116[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_88;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            v24 = env;
            if (Object.class == 0) {
                // label LABEL_113:
                v100 = NativeSupport.raw(a1);
                // goto LABEL_114;
            }
            v127 = NativeSupport.raw(a1, 3, Object.class, 0, v116);
            v127[0] = v99;
            v127[1] = "\u00c2";
            v127[2] = v125;
            if (InternalUtil.class == 0) {
                // goto LABEL_88;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_88;
            }
            v560 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_88;
            }
            v560 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            v133 = NewGlobalRef(v560);
            v560 = sub_46EF4360ED20(a1, 43406, v133);
        }
        v24 = env;
        v25 = NativeSupport.raw(a1, 2, Object.class, 0, v11);
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_88;
        }
        v31 = Long.valueOf();
        v25[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v32 = Long.valueOf();
        v25[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_88;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (CEb.class == 0) {
            // goto LABEL_88;
        }
        if (CEb.class == 0) {
            // goto LABEL_88;
        }
        v40 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (dh.class == 0) {
            // goto LABEL_88;
        }
        if (self.w == 0) {
            // goto LABEL_88;
        }
        if (v36 != 0) {
            v562 = v36.w(self, NativeSupport.raw(a1, CEb.class, CEb.I));
            if (v21 != 0) {
                if (self == 0) {
                    // label LABEL_259:
                    v280 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_377;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                }
                // label LABEL_37:
                if (hQ.class == 0) {
                    // goto LABEL_261;
                }
                if (self.j == 0) {
                    // goto LABEL_261;
                }
                self.j = (int)v562;
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (self == 0) {
                    v280 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_377;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                }
                v561 = self.j;
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (((int)v561) == 0) {
                    return;
                }
                v562 = 1;
                if (((int)(NativeSupport.raw(43422, v560))) != 0) {
                    // label LABEL_44:
                    v46 = env;
                    v47 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v47[0] = arg0;
                    v51 = Boolean.valueOf();
                    v47[1] = v51;
                    v57 = Long.valueOf();
                    v47[2] = v57;
                    v58 = Long.valueOf();
                    v47[3] = v58;
                    InternalUtil.invokeSpread();
                    v63 = env;
                    if (NativeSupport.hasException()) {
                        v64 = NativeSupport.raw(a1);
                        // goto LABEL_262;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        return;
                    }
                    // goto LABEL_261;
                    // goto LABEL_378;
                }
                // label LABEL_261:
                v64 = NativeSupport.exceptionOccurred();
                // goto LABEL_262;
                v46 = env;
                if (Class.class == 0) {
                    // goto LABEL_378;
                }
                v373 = NativeSupport.raw(a1, 3, Class.class, 0);
                v46 = env;
                // label LABEL_378:
                v64 = NativeSupport.raw(a1);
                // goto LABEL_262;
                NativeSupport.raw(a1, v373, 2, v376);
                if (methodType == 0) {
                    // goto LABEL_261;
                }
                v380 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                // goto LABEL_261;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_261;
                }
                v382 = env;
                if (self.findStatic == 0) {
                    v64 = NativeSupport.raw(a1);
                    // label LABEL_262:
                    v136 = env;
                    if ((NativeSupport.raw(a1, v64, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(43424, v560))) != 0) {
                            // goto LABEL_298;
                        }
                        v284 = Object.lookup();
                        return;
                        v286 = new Class[3];
                        v286[0] = MethodHandles.Lookup.class;
                        v286[1] = String.class;
                        v286[2] = MethodType.class;
                        v293 = MethodType.methodType();
                        return;
                        v284.findStatic();
                        return;
                        v298 = new Class[3];
                        v298[0] = Object.class;
                        v298[1] = Long.TYPE;
                        v298[2] = Long.TYPE;
                        v307 = MethodType.methodType();
                        v309 = new Object[3];
                        v309[0] = v284;
                        v309[1] = "\u00c2";
                        v309[2] = v307;
                        v560 = InternalUtil.invokeMethodHandle();
                        v560 = InternalUtil.spreadOf();
                        v315 = NewGlobalRef(v560);
                        // goto LABEL_337;
                    }
                    // label LABEL_500:
                    v332 = env;
                    // goto LABEL_501;
                    // label LABEL_499:
                    NativeSupport.raw(a1);
                    // goto LABEL_500;
                }
                NativeSupport.raw(a1, "c");
                v371.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (Void.class == 0) {
                    // goto LABEL_261;
                }
                v280 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v46 = env;
                if (Class.class == 0) {
                    // goto LABEL_378;
                }
                v389 = NativeSupport.raw(a1, 4, Class.class, 0);
                v46 = env;
                if (Object.class == 0) {
                    // goto LABEL_378;
                }
                NativeSupport.raw(a1, v389, 0, Object.class);
                if (Boolean.class == 0) {
                    // goto LABEL_261;
                }
                v280 = env;
                v394 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v389[1] = v394;
                if (Long.class == 0) {
                    // goto LABEL_261;
                }
                v280 = env;
                v399 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v389[2] = v399;
                v389[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_261;
                }
                v402 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                v46 = env;
                v404 = NativeSupport.raw(a1, 3, Object.class, 0, v389, v380);
                v404[0] = v371;
                v404[1] = "Y";
                v404[2] = v402;
                v560 = InternalUtil.invokeMethodHandle();
                v560 = InternalUtil.spreadOf();
                v410 = NewGlobalRef(v560);
                v560 = sub_46EF4360ED20(a1, 43422, v410);
                // goto LABEL_44;
                // goto LABEL_261;
                // goto LABEL_378;
                // label LABEL_377:
                v64 = NativeSupport.raw(a1);
                // goto LABEL_262;
            }
            if (0x5168D6422E699658 == 0) {
                // label LABEL_257:
                // label LABEL_258:
                v562 = 0;
                if (v64 != 0) {
                    // goto LABEL_37;
                }
                // goto LABEL_259;
            }
            if (Object.class == 0) {
                // goto LABEL_133;
            }
            // goto LABEL_133;
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            v138 = env;
            v198 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hQ.b ^ 0x4C08A6078576[0] = /*value unresolved*/ null;
            v562 = self.l(hQ.b ^ 0x4C08A6078576);
            if (((int)v562) != 0) {
                // goto LABEL_258;
            }
            if (((int)(NativeSupport.raw(43413, v560))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_382;
                }
                if (lookup == 0) {
                    // goto LABEL_382;
                }
                v564 = Object.lookup();
                // goto LABEL_382;
                v217 = env;
                if (Class.class == 0) {
                    // goto LABEL_436;
                }
                v439 = NativeSupport.raw(a1, 3, Class.class, 0);
                v217 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_436;
                }
                NativeSupport.raw(a1, v439, 0, MethodHandles.Lookup.class);
                v217 = env;
                if (String.class == 0) {
                    // goto LABEL_436;
                }
                NativeSupport.raw(a1, v439, 1, String.class);
                v217 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_436;
                }
                NativeSupport.raw(a1, v439, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_382;
                }
                v445 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                if (hQ.class == 0) {
                    // goto LABEL_382;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_382;
                }
                v226 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_505;
                }
                v552 = NativeSupport.raw(a1, "c");
                v566 = v564.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                if (tS.class == 0) {
                    // goto LABEL_382;
                }
                v217 = env;
                if (Class.class == 0) {
                    // goto LABEL_436;
                }
                v449 = NativeSupport.raw(a1, 3, Class.class, 0, v552, v445, MethodHandles.Lookup.class);
                v217 = env;
                if (Object.class == 0) {
                    // goto LABEL_436;
                }
                NativeSupport.raw(a1, v449, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_382;
                }
                v231 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_508;
                }
                v455 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v449[1] = v455;
                v449[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_382;
                }
                v459 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                v217 = env;
                if (Object.class == 0) {
                    // goto LABEL_436;
                }
                v461 = NativeSupport.raw(a1, 3, Object.class, 0, v449);
                v461[0] = v564;
                v461[1] = "Y";
                v461[2] = v459;
                if (InternalUtil.class == 0) {
                    // goto LABEL_382;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_382;
                }
                v560 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_382;
                }
                v560 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                v467 = NewGlobalRef(v560);
                v560 = sub_46EF4360ED20(a1, 43413, v467);
            }
            v202 = env;
            if (Object.class == 0) {
                // goto LABEL_388;
            }
            v203 = NativeSupport.raw(a1, 3, Object.class, 0);
            v203[0] = arg0;
            if (Long.class == 0) {
                // goto LABEL_387;
            }
            if (Long.class == 0) {
                // goto LABEL_387;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_387;
            }
            v209 = Long.valueOf();
            v203[1] = v209;
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            v210 = Long.valueOf();
            v203[2] = v210;
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            // label LABEL_387:
            v417 = NativeSupport.exceptionOccurred();
            // goto LABEL_389;
            v214 = v212.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            if (((int)(NativeSupport.raw(43414, v560))) != 0) {
                // label LABEL_224:
                v202 = env;
                if (Object.class == 0) {
                    // goto LABEL_388;
                }
                v253 = NativeSupport.raw(a1, 3, Object.class, 0, v203);
                v253[0] = arg0;
                v259 = Long.valueOf();
                v253[1] = v259;
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                v260 = Long.valueOf();
                v253[2] = v260;
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                v264 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                v202 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                v270 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] hQ.b ^ 0x43FEED9EEEFA[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_382;
                }
                v271 = (int)(v264.booleanValue());
                v217 = env;
                v275 = (int)(v264.booleanValue());
                if (((int)(v264.booleanValue())) == 0) {
                    // goto LABEL_506;
                }
                v275[0] = /*value unresolved*/ null;
                if (v214 != 0) {
                    v214[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_382;
                    }
                    if (hQ.class == 0) {
                        // goto LABEL_382;
                    }
                    if (self.K == 0) {
                        // goto LABEL_382;
                    }
                    v562 = self.K(v214);
                    if (((int)v562) != 0) {
                        // goto LABEL_258;
                    }
                    // goto LABEL_257;
                    // goto LABEL_382;
                }
                // label LABEL_506:
                v231 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_382;
                // goto LABEL_508;
                // label LABEL_382:
                v412 = NativeSupport.exceptionOccurred();
                // goto LABEL_383;
                // label LABEL_436:
                v412 = NativeSupport.raw(a1);
                // goto LABEL_383;
                // goto LABEL_387;
                // label LABEL_388:
                v417 = NativeSupport.raw(a1);
                // label LABEL_389:
                v415 = env;
                if ((NativeSupport.raw(a1, v417, Pl.class)) == 0) {
                    v437 = v417 instanceof Pl;
                    // label LABEL_468:
                    if (v437 == 0) {
                        // goto LABEL_500;
                    }
                    // goto LABEL_469;
                }
                // label LABEL_391:
                if (((int)(NativeSupport.raw(43417, v560))) != 0) {
                    // goto LABEL_392;
                }
                // label LABEL_409:
                v436 = NativeSupport.exceptionOccurred();
                // label LABEL_466:
                v136 = env;
                if (Pl.class == 0) {
                    // goto LABEL_499;
                }
                v437 = NativeSupport.raw(a1, v436, Pl.class);
                // goto LABEL_468;
                v421 = env;
                if (Class.class == 0) {
                    // goto LABEL_465;
                }
                v469 = NativeSupport.raw(a1, 3, Class.class, 0);
                v421 = env;
                // label LABEL_465:
                v436 = NativeSupport.raw(a1);
                // goto LABEL_466;
                NativeSupport.raw(a1, v469, 2, v472);
                if (methodType == 0) {
                    // goto LABEL_409;
                }
                v476 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                // goto LABEL_409;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_409;
                }
                v478 = env;
                if (self.findStatic == 0) {
                    v436 = NativeSupport.raw(a1);
                    // goto LABEL_466;
                }
                v554 = NativeSupport.raw(a1, "c");
                v435.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v484 = env;
                v485 = NativeSupport.raw(a1, 3, Class.class, 0, v554, v476, MethodHandles.Lookup.class);
                v484 = env;
                NativeSupport.raw(a1, v485, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_462;
                }
                v490 = env;
                if (Long.TYPE == 0) {
                    v503 = NativeSupport.raw(a1);
                    // label LABEL_513:
                    if ((v503 instanceof Pl) != 0) {
                        // goto LABEL_470;
                    }
                    // label LABEL_515:
                    v332 = env;
                    // goto LABEL_501;
                }
                v492 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v485[1] = v492;
                v485[2] = Long.TYPE;
                // label LABEL_462:
                // goto LABEL_513;
                v484 = env;
                v497 = NativeSupport.raw(a1, 3, Object.class, 0, v485);
                v497[0] = v435;
                v497[1] = "\u00c2";
                v497[2] = v495;
                v560 = InternalUtil.invokeMethodHandle();
                v560 = InternalUtil.spreadOf();
                v542 = NewGlobalRef(v560);
                v560 = sub_46EF4360ED20(a1, 43417, v542);
                // label LABEL_392:
                v421 = env;
                v422 = NativeSupport.raw(a1, 3, Object.class, 0);
                v422[0] = v503;
                v428 = Long.valueOf();
                v422[1] = v428;
                v429 = Long.valueOf();
                v422[2] = v429;
                v433 = InternalUtil.invokeSpread();
                if (v433 != 0) {
                    Throw();
                } else {
                    v539 = env;
                    if (NullPointerException.class == 0) {
                        v436 = NativeSupport.raw(a1);
                        // goto LABEL_466;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_409;
                // goto LABEL_465;
                // goto LABEL_462;
                v503 = NativeSupport.raw(a1);
                // goto LABEL_513;
                // goto LABEL_463;
                // label LABEL_405:
                NativeSupport.raw(a1);
                // label LABEL_464:
                // goto LABEL_500;
                // goto LABEL_387;
            }
            if (Object.class == 0) {
                // goto LABEL_382;
            }
            if (lookup == 0) {
                // goto LABEL_382;
            }
            v564 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            if (CallSite.class == 0) {
                // goto LABEL_382;
            }
            v217 = env;
            if (Class.class == 0) {
                // goto LABEL_436;
            }
            v218 = NativeSupport.raw(a1, 3, Class.class, 0);
            v217 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_436;
            }
            NativeSupport.raw(a1, v218, 0, MethodHandles.Lookup.class);
            v217 = env;
            if (String.class == 0) {
                // goto LABEL_436;
            }
            NativeSupport.raw(a1, v218, 1, String.class);
            v217 = env;
            if (MethodType.class == 0) {
                // goto LABEL_436;
            }
            NativeSupport.raw(a1, v218, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_382;
            }
            v224 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            if (hQ.class == 0) {
                // goto LABEL_382;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_382;
            }
            v226 = env;
            NativeSupport.raw(a1, "c");
            v565 = v564.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            if (Boolean.class == 0) {
                // goto LABEL_382;
            }
            v231 = env;
            v568 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v217 = env;
            if (Class.class == 0) {
                // goto LABEL_436;
            }
            v233 = NativeSupport.raw(a1, 3, Class.class, 0);
            v217 = env;
            if (Object.class == 0) {
                // goto LABEL_436;
            }
            NativeSupport.raw(a1, v233, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_382;
            }
            v231 = env;
            v239 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v233[1] = v239;
            v233[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_382;
            }
            v243 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            v217 = env;
            if (Object.class == 0) {
                // goto LABEL_436;
            }
            v245 = NativeSupport.raw(a1, 3, Object.class, 0, v233, v224);
            v245[0] = v564;
            v245[1] = "Y";
            v245[2] = v243;
            if (InternalUtil.class == 0) {
                // goto LABEL_382;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_382;
            }
            v560 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_382;
            }
            v560 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_382;
            }
            v251 = NewGlobalRef(v560);
            v560 = sub_46EF4360ED20(a1, 43414, v251);
            // goto LABEL_224;
            // label LABEL_508:
            v412 = NativeSupport.raw(a1);
            // label LABEL_383:
            v415 = env;
            if ((NativeSupport.raw(a1, v412, Pl.class)) == 0) {
                if ((v412 instanceof Pl) == 0) {
                    // goto LABEL_500;
                }
                // label LABEL_469:
                // label LABEL_470:
                if (((int)(NativeSupport.raw(43420, v560))) != 0) {
                    // label LABEL_298:
                    v321 = new Object[3];
                    v321[0] = v412;
                    v326 = Long.valueOf();
                    v321[1] = v326;
                    v327 = Long.valueOf();
                    v321[2] = v327;
                    v331 = InternalUtil.invokeSpread();
                    if (v331 == 0) {
                        return;
                    }
                    v332 = env;
                    // label LABEL_501:
                    NativeSupport.raw(a1);
                    return;
                }
                v506 = Object.lookup();
                return;
                v508 = new Class[3];
                v508[0] = MethodHandles.Lookup.class;
                v508[1] = String.class;
                v508[2] = MethodType.class;
                v515 = MethodType.methodType();
                return;
                v506.findStatic();
                return;
                v520 = new Class[3];
                v520[0] = Object.class;
                v520[1] = Long.TYPE;
                v520[2] = Long.TYPE;
                v529 = MethodType.methodType();
                v531 = new Object[3];
                v531[0] = v506;
                v531[1] = "\u00c2";
                v531[2] = v529;
                v560 = InternalUtil.invokeMethodHandle();
                v560 = InternalUtil.spreadOf();
                v315 = NewGlobalRef(v560);
                // label LABEL_337:
                v560 = sub_46EF4360ED20(a1, 43420, v315);
                // goto LABEL_298;
            }
            // goto LABEL_391;
            // goto LABEL_405;
            // label LABEL_505:
            v412 = NativeSupport.raw(a1);
            // goto LABEL_383;
            // goto LABEL_133;
            // label LABEL_338:
            v367 = env;
            if (NullPointerException.class == 0) {
                v153 = NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_133;
            // goto LABEL_133;
            // goto LABEL_293;
            // goto LABEL_88;
        }
        v40 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_88;
        // label LABEL_157:
        v100 = NativeSupport.raw(a1);
        // label LABEL_114:
        v136 = env;
        if (Pl.class == 0) {
            // goto LABEL_499;
        }
        if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
            // goto LABEL_500;
        }
        if (((int)(NativeSupport.raw(43408, v560))) != 0) {
            // label LABEL_117:
            v138 = env;
            v139 = NativeSupport.raw(a1, 3, Object.class, 0);
            v139[0] = v100;
            v145 = Long.valueOf();
            v139[1] = v145;
            v146 = Long.valueOf();
            v139[2] = v146;
            v150 = InternalUtil.invokeSpread();
            if (v150 == 0) {
                // goto LABEL_338;
            }
            Throw();
            // label LABEL_133:
            v153 = NativeSupport.exceptionOccurred();
            // label LABEL_294:
            v136 = env;
            if (Pl.class == 0) {
                // goto LABEL_499;
            }
            if ((NativeSupport.raw(a1, v153, Pl.class)) == 0) {
                // goto LABEL_500;
            }
            // goto LABEL_297;
            // label LABEL_293:
            v153 = NativeSupport.raw(a1);
            // goto LABEL_294;
        }
        if (Object.class == 0) {
            // goto LABEL_133;
        }
        if (lookup == 0) {
            // goto LABEL_133;
        }
        v152 = Object.lookup();
        // goto LABEL_133;
        v138 = env;
        if (Class.class == 0) {
            // goto LABEL_293;
        }
        v155 = NativeSupport.raw(a1, 3, Class.class, 0);
        v138 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_293;
        }
        NativeSupport.raw(a1, v155, 0, MethodHandles.Lookup.class);
        v138 = env;
        if (String.class == 0) {
            // goto LABEL_293;
        }
        NativeSupport.raw(a1, v155, 1, String.class);
        v138 = env;
        if (MethodType.class == 0) {
            // goto LABEL_293;
        }
        NativeSupport.raw(a1, v155, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_133;
        }
        v162 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        // goto LABEL_133;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_133;
        }
        v164 = env;
        if (self.findStatic == 0) {
            v153 = NativeSupport.raw(a1);
            // goto LABEL_294;
        }
        v546 = NativeSupport.raw(a1, "c");
        v152.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        if (Pl.class == 0) {
            // label LABEL_463:
            NativeSupport.exceptionOccurred();
            // goto LABEL_464;
        }
        v170 = env;
        v171 = NativeSupport.raw(a1, 3, Class.class, 0, v546, v162, MethodHandles.Lookup.class);
        v170 = env;
        NativeSupport.raw(a1, v171, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_152;
        }
        v176 = env;
        if (Long.TYPE == 0) {
            v182 = NativeSupport.raw(a1);
            // goto LABEL_167;
        }
        v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v171[1] = v178;
        v171[2] = Long.TYPE;
        // label LABEL_152:
        // label LABEL_167:
        if ((v182 instanceof Pl) == 0) {
            // goto LABEL_515;
        }
        // label LABEL_297:
        if (((int)(NativeSupport.raw(43411, v560))) != 0) {
            // goto LABEL_298;
        }
        v335 = Object.lookup();
        return;
        v337 = new Class[3];
        v337[0] = MethodHandles.Lookup.class;
        v337[1] = String.class;
        v337[2] = MethodType.class;
        v344 = MethodType.methodType();
        return;
        v335.findStatic();
        return;
        v349 = new Class[3];
        v349[0] = Object.class;
        v349[1] = Long.TYPE;
        v349[2] = Long.TYPE;
        v358 = MethodType.methodType();
        v360 = new Object[3];
        v360[0] = v335;
        v360[1] = "\u00c2";
        v360[2] = v358;
        v560 = InternalUtil.invokeMethodHandle();
        v560 = InternalUtil.spreadOf();
        v315 = NewGlobalRef(v560);
        // goto LABEL_337;
        v170 = env;
        v185 = NativeSupport.raw(a1, 3, Object.class, 0, v171);
        v185[0] = v152;
        v185[1] = "\u00c2";
        v185[2] = v181;
        v560 = InternalUtil.invokeMethodHandle();
        v560 = InternalUtil.spreadOf();
        v191 = NewGlobalRef(v560);
        v560 = sub_46EF4360ED20(a1, 43408, v191);
        // goto LABEL_117;
        // goto LABEL_152;
        v182 = NativeSupport.raw(a1);
        // goto LABEL_167;
        // goto LABEL_113;
    }

    // native EA: 0x46ef3a80a0b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean K(Object[] arg0) {
            byte v12;
            long v16;
            byte v19;
            int v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            byte v40;
            long v43;
            long v45;
            long v47;
            long v49;
            long v56;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v83;
            long v89;
            long v90;
            long v92;
            long v94;
            long v99;
            long v100;
            long v104;
            long v106;
            long v108;
            long v115;
            long v120;
            long v129;
            long v131;
            long v137;
            long v141;
            long v142;
            long v146;
            long v151;
            long v152;
            long v156;
            long v158;
            long v159;
            long v161;
            long v164;
            long v165;
            long v171;
            long v172;
            long v176;
            long v178;
            long v179;
            byte v180;
            long v182;
            long v185;
            long v189;
            long v191;
            long v197;
            long v198;
            long v203;
            long v205;
            long v208;
            long v209;
            long v212;
            long v217;
            long v218;
            long v222;
            long v223;
            long v227;
            long v229;
            long v236;
            long v241;
            long v250;
            long v252;
            long v258;
            long v260;
            long v261;
            long v267;
            long v268;
            long v270;
            long v272;
            long v274;
            long v275;
            long v281;
            long v282;
            long v286;
            long v288;
            long v290;
            long v291;
            long v297;
            long v299;
            long v305;
            long v307;
            long v313;
            long v316;
            long v318;
            long v324;
            long v326;
            long v332;
            long v333;
            long v337;
            long v343;
            long v344;
            long v347;
            long v349;
            long v350;
            long v357;
            long v359;
            long v365;
            long v367;
            long v372;
            long v377;
            long v380;
            long v382;
            long v388;
            long v390;
            long v394;
            long v400;
            long v401;
            long v405;
            long v408;
            long v409;
            long v412;
            long v418;
            long v419;
            long v425;
            long v426;
            long v430;
            long v432;
            long v433;
            long v435;
            long v437;
            long v444;
            long v449;
            long v455;
            long v458;
            long v460;
            long v466;
            long v469;
            long v475;
            long v476;
            long v480;
            long v482;
            long v483;
            long v485;
            long v486;
            long v489;
            long v493;
            long v495;
            long v501;
            long v502;
            long v507;
            long v509;
            long v512;
            long v514;
            long v520;
            long v522;
            long v529;
            long v531;
            long v537;
            long v538;
            long v543;
            long v545;
            long v548;
            long v550;
            long v556;
            long v559;
            long v564;
            long v565;
            long v569;
            long v571;
            long v573;
            long v580;
            long v585;
            long v594;
            long v596;
            long v602;
            long v605;
            long v607;
            long v609;
            long v612;
            long v617;
            long v625;
            long v626;
            long v634;
            long v635;
            long v641;
            long v643;
            long v645;
            long v651;
            long v656;
            long v662;
            long v665;
            long v667;
            long v673;
            long v675;
            long v681;
            long v685;
            long v687;
            long v693;
            long v695;
            long v696;
            long v700;
            long v705;
            long v706;
            long v708;
            long v712;
            long v716;
            Object[] v717 = new Object[5];
            long v718;
            long v720;
            long v724;

        if (arg0 == 0) {
            // goto LABEL_219;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_220;
        }
        if ((arg0[0] instanceof tS) == 0) {
            // label LABEL_8:
            // goto LABEL_220;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v12 = arg0[2] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_47;
        }
        if (arg0[2] == 0) {
            // goto LABEL_219;
        }
        v16 = arg0[2].longValue();
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_6;
        }
        v19 = arg0[1] instanceof Boolean;
        if (v19 == 0) {
            // label LABEL_47:
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_219;
        }
        v21 = (int)(arg0[1].booleanValue());
        v25 = hQ.b ^ v16;
        if (((int)(NativeSupport.raw(43415, v718))) == 0) {
            v47 = Object.lookup();
            return false;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            v720 = v47.findStatic();
            return false;
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v47;
            v72[1] = "\u00c2";
            v72[2] = v70;
            v718 = InternalUtil.invokeMethodHandle();
            v718 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v718);
            v718 = sub_46EF4360ED20(a1, 43415, v78);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            // goto LABEL_38;
        }
        if (Object.class == 0) {
            // goto LABEL_156;
        }
        // goto LABEL_156;
        if (arg0[0] == 0) {
            // goto LABEL_154;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (Long.class == 0) {
            // goto LABEL_156;
        }
        if (Long.class == 0) {
            // goto LABEL_156;
        }
        v141 = env;
        if (Long.valueOf == 0) {
            v159 = NativeSupport.raw(a1);
            // goto LABEL_157;
        }
        if ((NativeSupport.hasException()) || (, v142 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , v25 ^ 0xE3C5B8AC7E[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_78:
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_396;
            }
            if ((NativeSupport.raw(a1, v43, Pl.class)) == 0) {
                if ((v43 instanceof Pl) == 0) {
                    // goto LABEL_675;
                }
                // label LABEL_206:
                // goto LABEL_207;
            }
            // goto LABEL_159;
        }
        if (hQ.class == 0) {
            // goto LABEL_156;
        }
        if (self.H == 0) {
            // goto LABEL_156;
        }
        if (v43 == 0) {
            // label LABEL_154:
            v158 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_156:
            v159 = NativeSupport.exceptionOccurred();
            // goto LABEL_157;
            v159 = NativeSupport.raw(a1);
            // label LABEL_157:
            v161 = env;
            if (Pl.class == 0) {
                // goto LABEL_418;
            }
            if ((NativeSupport.raw(a1, v159, Pl.class)) == 0) {
                v180 = v159 instanceof Pl;
                // label LABEL_205:
                if (v180 == 0) {
                    // goto LABEL_542;
                }
                // goto LABEL_206;
            }
            // label LABEL_159:
            if (((int)(NativeSupport.raw(43416, v718))) != 0) {
                // goto LABEL_160;
            }
            // label LABEL_176:
            v179 = NativeSupport.exceptionOccurred();
            // label LABEL_203:
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_541;
            }
            v180 = NativeSupport.raw(a1, v179, Pl.class);
            // goto LABEL_205;
            v164 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v182 = NativeSupport.raw(a1, 3, Class.class, 0);
            v164 = env;
            // label LABEL_202:
            v179 = NativeSupport.raw(a1);
            // goto LABEL_203;
            NativeSupport.raw(a1, v182, 2, v185);
            if (methodType == 0) {
                // goto LABEL_176;
            }
            v189 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            // goto LABEL_176;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_176;
            }
            v191 = env;
            if (self.findStatic == 0) {
                v179 = NativeSupport.raw(a1);
                // goto LABEL_203;
            }
            v700 = NativeSupport.raw(a1, "c");
            v178.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_176;
            }
            if (Pl.class == 0) {
                // goto LABEL_579;
            }
            v197 = env;
            v198 = NativeSupport.raw(a1, 3, Class.class, 0, v700, v189);
            v197 = env;
            NativeSupport.raw(a1, v198, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_201;
            }
            v203 = env;
            if (Long.TYPE == 0) {
                v209 = NativeSupport.raw(a1);
                // goto LABEL_646;
            }
            v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v198[1] = v205;
            v198[2] = Long.TYPE;
            // label LABEL_201:
            // label LABEL_646:
            if ((v209 instanceof Pl) == 0) {
                // goto LABEL_662;
            }
            // label LABEL_207:
            if (((int)(NativeSupport.raw(43418, v718))) == 0) {
                v227 = Object.lookup();
                return false;
                v229 = new Class[3];
                v229[0] = MethodHandles.Lookup.class;
                v229[1] = String.class;
                v229[2] = MethodType.class;
                v236 = MethodType.methodType();
                return false;
                v227.findStatic();
                return false;
                v241 = new Class[3];
                v241[0] = Object.class;
                v241[1] = Long.TYPE;
                v241[2] = Long.TYPE;
                v250 = MethodType.methodType();
                v252 = new Object[3];
                v252[0] = v227;
                v252[1] = "\u00c2";
                v252[2] = v250;
                v718 = InternalUtil.invokeMethodHandle();
                v718 = InternalUtil.spreadOf();
                v258 = NewGlobalRef(v718);
                v718 = sub_46EF4360ED20(a1, 43418, v258);
            }
            v212 = new Object[3];
            v212[0] = v209;
            v217 = Long.valueOf();
            v212[1] = v217;
            v218 = Long.valueOf();
            v212[2] = v218;
            v222 = InternalUtil.invokeSpread();
            // label LABEL_217:
            if (v222 != 0) {
                v223 = env;
                // label LABEL_543:
                NativeSupport.raw(a1);
                return false;
            }
            // goto LABEL_219;
            v197 = env;
            v675 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
            v675[0] = v178;
            v675[1] = "\u00c2";
            v675[2] = v208;
            v718 = InternalUtil.invokeMethodHandle();
            v718 = InternalUtil.spreadOf();
            v681 = NewGlobalRef(v718);
            v718 = sub_46EF4360ED20(a1, 43416, v681);
            // label LABEL_160:
            v164 = env;
            v165 = NativeSupport.raw(a1, 3, Object.class, 0);
            v165[0] = v222;
            v171 = Long.valueOf();
            v165[1] = v171;
            v172 = Long.valueOf();
            v165[2] = v172;
            v176 = InternalUtil.invokeSpread();
            if (v176 != 0) {
                Throw();
            } else {
                v605 = env;
                if (NullPointerException.class == 0) {
                    v179 = NativeSupport.raw(a1);
                    // goto LABEL_203;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_176;
            // goto LABEL_202;
            // goto LABEL_201;
            v209 = NativeSupport.raw(a1);
            // goto LABEL_646;
        }
        v716 = v176.H(0xEEF0CE2AD31329C0);
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (((int)v716) == 0) {
            return false;
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(43419, v718))) == 0) {
            v607 = Object.lookup();
            return false;
            v609 = new Class[3];
            v612 = env;
            NativeSupport.raw(a1, v609, 0, MethodHandles.Lookup.class);
            v609[1] = String.class;
            v609[2] = MethodType.class;
            v617 = MethodType.methodType();
            v724 = v607.findStatic();
            v625 = new Class[3];
            v626 = env;
            NativeSupport.raw(a1, v625, 0, Object.class);
            v625[1] = Long.TYPE;
            v625[2] = Long.TYPE;
            v634 = MethodType.methodType();
            v635 = new Object[3];
            v635[0] = v607;
            v635[1] = "Y";
            v635[2] = v634;
            v718 = InternalUtil.invokeMethodHandle();
            v718 = InternalUtil.spreadOf();
            v641 = NewGlobalRef(v718);
            v718 = sub_46EF4360ED20(a1, 43419, v641);
        }
        v146 = new Object[3];
        v146[0] = self.a;
        v151 = Long.valueOf();
        v146[1] = v151;
        v152 = Long.valueOf();
        v146[2] = v152;
        v156 = InternalUtil.invokeSpread();
        // label LABEL_38:
        if (Boolean.class == 0) {
            // label LABEL_85:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_86;
        }
        v40 = v156 instanceof Boolean;
        if (v40 != 0) {
            if (Boolean.class == 0) {
                // goto LABEL_85;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_85;
            }
            if (v156 != 0) {
                v716 = (int)(v156.booleanValue());
                if (NativeSupport.hasException()) {
                    v43 = NativeSupport.exceptionOccurred();
                    v45 = env;
                    if ((NativeSupport.raw(a1, v43, Pl.class)) == 0) {
                        // goto LABEL_675;
                    }
                    // goto LABEL_88;
                    // goto LABEL_674;
                }
                if (v25 <= 0) {
                    if (v37 != 0) {
                        return false;
                    }
                } else {
                    if (v37 != 0) {
                        return false;
                    }
                    if (((int)v716) == 0) {
                        // goto LABEL_257;
                    }
                }
                if (v716 != 0) {
                    // goto LABEL_254;
                }
                // label LABEL_257:
                if (((int)(NativeSupport.raw(43426, v718))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_391;
                    }
                    if (lookup == 0) {
                        // goto LABEL_391;
                    }
                    v408 = Object.lookup();
                    // goto LABEL_391;
                    v290 = env;
                    if (Class.class == 0) {
                        // goto LABEL_636;
                    }
                    v437 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v290 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_636;
                    }
                    NativeSupport.raw(a1, v437, 0, MethodHandles.Lookup.class);
                    v290 = env;
                    if (String.class == 0) {
                        // goto LABEL_636;
                    }
                    NativeSupport.raw(a1, v437, 1, String.class);
                    v290 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_636;
                    }
                    NativeSupport.raw(a1, v437, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_391;
                    }
                    v444 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    // goto LABEL_391;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_391;
                    }
                    v299 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_637;
                    }
                    v705 = NativeSupport.raw(a1, "c");
                    v720 = v408.findStatic();
                    // goto LABEL_391;
                    v290 = env;
                    if (Class.class == 0) {
                        // goto LABEL_636;
                    }
                    v449 = NativeSupport.raw(a1, 2, Class.class, 0, v705, v444);
                    if (Long.class == 0) {
                        // goto LABEL_391;
                    }
                    v305 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_658;
                    }
                    v455 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v449[0] = v455;
                    v449[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_391;
                    }
                    v458 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    v290 = env;
                    if (Object.class == 0) {
                        // goto LABEL_636;
                    }
                    v460 = NativeSupport.raw(a1, 3, Object.class, 0, v449);
                    v460[0] = v408;
                    v460[1] = "W";
                    v460[2] = v458;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_391;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_391;
                    }
                    v718 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_391;
                    }
                    v718 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    v466 = NewGlobalRef(v718);
                    v718 = sub_46EF4360ED20(a1, 43426, v466);
                }
                v260 = env;
                if (Object.class == 0) {
                    v43 = NativeSupport.raw(a1);
                    v161 = env;
                    if ((NativeSupport.raw(a1, v43, Pl.class)) == 0) {
                        if ((v43 instanceof Pl) == 0) {
                            // goto LABEL_542;
                        }
                        // label LABEL_457:
                        // goto LABEL_458;
                    }
                    // label LABEL_404:
                    if (((int)(NativeSupport.raw(43433, v718))) != 0) {
                        // label LABEL_405:
                        v418 = env;
                        if (Object.class != 0) {
                            v419 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v419[0] = v43;
                            v425 = Long.valueOf();
                            v419[1] = v425;
                            v426 = Long.valueOf();
                            v419[2] = v426;
                            v430 = InternalUtil.invokeSpread();
                            if (v430 != 0) {
                                Throw();
                            } else {
                                v685 = env;
                                if (NullPointerException.class == 0) {
                                    v433 = NativeSupport.raw(a1);
                                    // goto LABEL_424;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_423;
                            v435 = NativeSupport.exceptionOccurred();
                        } else {
                            v435 = NativeSupport.raw(a1);
                        }
                        v92 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_541;
                        }
                        if ((NativeSupport.raw(a1, v435, Pl.class)) == 0) {
                            // goto LABEL_542;
                        }
                        // goto LABEL_457;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_423;
                    }
                    if (lookup == 0) {
                        // goto LABEL_423;
                    }
                    v432 = Object.lookup();
                    // goto LABEL_423;
                    v485 = env;
                    if (Class.class == 0) {
                        // goto LABEL_572;
                    }
                    v486 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v485 = env;
                    // label LABEL_572:
                    v433 = NativeSupport.raw(a1);
                    // goto LABEL_424;
                    NativeSupport.raw(a1, v486, 2, v489);
                    if (methodType == 0) {
                        // goto LABEL_423;
                    }
                    v493 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_423;
                    }
                    // goto LABEL_423;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_423;
                    }
                    v495 = env;
                    if (self.findStatic == 0) {
                        v433 = NativeSupport.raw(a1);
                        // goto LABEL_424;
                    }
                    v706 = NativeSupport.raw(a1, "c");
                    v432.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_423:
                        v433 = NativeSupport.exceptionOccurred();
                        // label LABEL_424:
                        v92 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_541;
                        }
                        if ((NativeSupport.raw(a1, v433, Pl.class)) == 0) {
                            // goto LABEL_542;
                        }
                        // goto LABEL_426;
                    }
                    v501 = env;
                    v502 = NativeSupport.raw(a1, 3, Class.class, 0, v706, v493);
                    v501 = env;
                    NativeSupport.raw(a1, v502, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_500;
                    }
                    v507 = env;
                    if (Long.TYPE == 0) {
                        v520 = NativeSupport.raw(a1);
                        // goto LABEL_656;
                    }
                    v509 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v502[1] = v509;
                    v502[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_500;
                    }
                    v512 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_500;
                    }
                    v501 = env;
                    v514 = NativeSupport.raw(a1, 3, Object.class, 0, v502);
                    v514[0] = v432;
                    v514[1] = "\u00c2";
                    v514[2] = v512;
                    v718 = InternalUtil.invokeMethodHandle();
                    v718 = InternalUtil.spreadOf();
                    v695 = NewGlobalRef(v718);
                    v718 = sub_46EF4360ED20(a1, 43433, v695);
                    // goto LABEL_405;
                    // label LABEL_500:
                    v520 = NativeSupport.exceptionOccurred();
                    // label LABEL_656:
                    if ((v520 instanceof Pl) == 0) {
                        // goto LABEL_662;
                    }
                    // label LABEL_458:
                    if (((int)(NativeSupport.raw(43436, v718))) != 0) {
                        // goto LABEL_459;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_475;
                    }
                    if (lookup == 0) {
                        // goto LABEL_475;
                    }
                    v482 = Object.lookup();
                    // goto LABEL_475;
                    v343 = env;
                    if (Class.class == 0) {
                        // goto LABEL_526;
                    }
                    v522 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v343 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_526;
                    }
                    NativeSupport.raw(a1, v522, 0, MethodHandles.Lookup.class);
                    v343 = env;
                    if (String.class == 0) {
                        // goto LABEL_526;
                    }
                    NativeSupport.raw(a1, v522, 1, String.class);
                    v343 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_526;
                    }
                    NativeSupport.raw(a1, v522, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_475;
                    }
                    v529 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    // goto LABEL_475;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_475;
                    }
                    v531 = env;
                    if (self.findStatic == 0) {
                        v483 = NativeSupport.raw(a1);
                        // goto LABEL_527;
                    }
                    v708 = NativeSupport.raw(a1, "c");
                    v482.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_475;
                    }
                    v537 = env;
                    v538 = NativeSupport.raw(a1, 3, Class.class, 0, v708, v529);
                    v537 = env;
                    NativeSupport.raw(a1, v538, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_525;
                    }
                    v543 = env;
                    if (Long.TYPE == 0) {
                        v556 = NativeSupport.raw(a1);
                        // label LABEL_660:
                        if ((v556 instanceof Pl) != 0) {
                            // goto LABEL_530;
                        }
                        // label LABEL_662:
                        v223 = env;
                        // goto LABEL_543;
                    }
                    v545 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v538[1] = v545;
                    v538[2] = Long.TYPE;
                    // label LABEL_525:
                    // goto LABEL_660;
                    v537 = env;
                    v550 = NativeSupport.raw(a1, 3, Object.class, 0, v538);
                    v550[0] = v482;
                    v550[1] = "\u00c2";
                    v550[2] = v548;
                    v718 = InternalUtil.invokeMethodHandle();
                    v718 = InternalUtil.spreadOf();
                    v696 = NewGlobalRef(v718);
                    v718 = sub_46EF4360ED20(a1, 43436, v696);
                    // label LABEL_459:
                    v343 = env;
                    v469 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v469[0] = v556;
                    v475 = Long.valueOf();
                    v469[1] = v475;
                    v476 = Long.valueOf();
                    v469[2] = v476;
                    v480 = InternalUtil.invokeSpread();
                    if (v480 != 0) {
                        Throw();
                    } else {
                        v687 = env;
                        if (NullPointerException.class == 0) {
                            // label LABEL_667:
                            v483 = NativeSupport.raw(a1);
                            // label LABEL_527:
                            v92 = env;
                            if ((NativeSupport.raw(a1, v483, Pl.class)) != 0) {
                                // label LABEL_529:
                                // label LABEL_530:
                                if (((int)(NativeSupport.raw(43441, v718))) == 0) {
                                    v571 = Object.lookup();
                                    return false;
                                    v573 = new Class[3];
                                    v573[0] = MethodHandles.Lookup.class;
                                    v573[1] = String.class;
                                    v573[2] = MethodType.class;
                                    v580 = MethodType.methodType();
                                    return false;
                                    v571.findStatic();
                                    return false;
                                    v585 = new Class[3];
                                    v585[0] = Object.class;
                                    v585[1] = Long.TYPE;
                                    v585[2] = Long.TYPE;
                                    v594 = MethodType.methodType();
                                    v596 = new Object[3];
                                    v596[0] = v571;
                                    v596[1] = "\u00c2";
                                    v596[2] = v594;
                                    v718 = InternalUtil.invokeMethodHandle();
                                    v718 = InternalUtil.spreadOf();
                                    v602 = NewGlobalRef(v718);
                                    v718 = sub_46EF4360ED20(a1, 43441, v602);
                                }
                                v559 = new Object[3];
                                v559[0] = v483;
                                v564 = Long.valueOf();
                                v559[1] = v564;
                                v565 = Long.valueOf();
                                v559[2] = v565;
                                v569 = InternalUtil.invokeSpread();
                                // goto LABEL_217;
                            }
                            // label LABEL_542:
                            v223 = env;
                            // goto LABEL_543;
                            // label LABEL_541:
                            NativeSupport.raw(a1);
                            // goto LABEL_542;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_475:
                    v483 = NativeSupport.exceptionOccurred();
                    // goto LABEL_527;
                    // label LABEL_526:
                    v483 = NativeSupport.raw(a1);
                    // goto LABEL_527;
                    // goto LABEL_525;
                    v556 = NativeSupport.raw(a1);
                    // goto LABEL_660;
                    // goto LABEL_579;
                    v520 = NativeSupport.raw(a1);
                    // goto LABEL_656;
                    // label LABEL_579:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_419;
                    // label LABEL_418:
                    NativeSupport.raw(a1);
                    // label LABEL_419:
                    // goto LABEL_542;
                }
                v261 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_397;
                }
                if (Long.class == 0) {
                    // goto LABEL_397;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_397;
                }
                v267 = Long.valueOf();
                v261[0] = v267;
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                v268 = Long.valueOf();
                v261[1] = v268;
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                // label LABEL_397:
                v412 = NativeSupport.exceptionOccurred();
                // goto LABEL_398;
                v272 = v270.method();
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                if (((int)(NativeSupport.raw(43428, v718))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_391;
                    }
                    if (lookup == 0) {
                        // goto LABEL_391;
                    }
                    v643 = Object.lookup();
                    // goto LABEL_391;
                    v290 = env;
                    if (Class.class == 0) {
                        // goto LABEL_636;
                    }
                    v645 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v290 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_636;
                    }
                    NativeSupport.raw(a1, v645, 0, MethodHandles.Lookup.class);
                    v290 = env;
                    if (String.class == 0) {
                        // goto LABEL_636;
                    }
                    NativeSupport.raw(a1, v645, 1, String.class);
                    v290 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_636;
                    }
                    NativeSupport.raw(a1, v645, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_391;
                    }
                    v651 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    // goto LABEL_391;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_391;
                    }
                    v299 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_637;
                    }
                    v712 = NativeSupport.raw(a1, "c");
                    v720 = v643.findStatic();
                    // goto LABEL_391;
                    v290 = env;
                    if (Class.class == 0) {
                        // goto LABEL_636;
                    }
                    v656 = NativeSupport.raw(a1, 3, Class.class, 0, v712, v651);
                    v290 = env;
                    if (Object.class == 0) {
                        // goto LABEL_636;
                    }
                    NativeSupport.raw(a1, v656, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_391;
                    }
                    v305 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_658;
                    }
                    v662 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v656[1] = v662;
                    v656[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_391;
                    }
                    v665 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    v290 = env;
                    if (Object.class == 0) {
                        // goto LABEL_636;
                    }
                    v667 = NativeSupport.raw(a1, 3, Object.class, 0, v656);
                    v667[0] = v643;
                    v667[1] = "Y";
                    v667[2] = v665;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_391;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_391;
                    }
                    v718 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_391;
                    }
                    v718 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    v673 = NewGlobalRef(v718);
                    v718 = sub_46EF4360ED20(a1, 43428, v673);
                }
                v274 = env;
                if (Object.class == 0) {
                    // goto LABEL_649;
                }
                v275 = NativeSupport.raw(a1, 3, Object.class, 0, v261);
                v275[0] = v272;
                if (Long.class == 0) {
                    // goto LABEL_397;
                }
                if (Long.class == 0) {
                    // goto LABEL_397;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_397;
                }
                v281 = Long.valueOf();
                v275[1] = v281;
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                v282 = Long.valueOf();
                v275[2] = v282;
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_397;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_397;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_397;
                }
                v286 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                if (((int)(NativeSupport.raw(43430, v718))) != 0) {
                    // label LABEL_311:
                    v274 = env;
                    v326 = NativeSupport.raw(a1, 3, Object.class, 0, v275);
                    v326[0] = v286;
                    v332 = Long.valueOf();
                    v326[1] = v332;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    v333 = Long.valueOf();
                    v326[2] = v333;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_391;
                    }
                    v337 = InternalUtil.invokeSpread();
                    v716 = (int)(v337.booleanValue());
                    if (v25 <= 0) {
                        // goto LABEL_386;
                    }
                    if (((int)v716) == 0) {
                        // label LABEL_387:
                        v716 = 0;
                        return false;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_475;
                    }
                    // goto LABEL_475;
                    if (Long.class == 0) {
                        // goto LABEL_475;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_475;
                    }
                    v343 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_666;
                    }
                    v344 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v25 ^ 0x6EC451936AEA[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_666;
                    }
                    if (((int)(NativeSupport.raw(43439, v718))) != 0) {
                        // goto LABEL_369;
                    }
                    v347 = Object.lookup();
                    v349 = env;
                    if (Class.class == 0) {
                        // goto LABEL_670;
                    }
                    v350 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v349 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_670;
                    }
                    NativeSupport.raw(a1, v350, 0, MethodHandles.Lookup.class);
                    v349 = env;
                    if (String.class == 0) {
                        // goto LABEL_670;
                    }
                    NativeSupport.raw(a1, v350, 1, String.class);
                    v349 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_670;
                    }
                    NativeSupport.raw(a1, v350, 2, MethodType.class);
                    v357 = MethodType.methodType();
                    v359 = env;
                    if (self.findStatic == 0) {
                        v693 = NativeSupport.raw(a1);
                        // goto LABEL_671;
                    }
                    NativeSupport.raw(a1, "c");
                    v347.findStatic();
                    v365 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_669;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v349 = env;
                    if (Class.class == 0) {
                        // goto LABEL_670;
                    }
                    v367 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v349 = env;
                    if (Object.class == 0) {
                        // goto LABEL_670;
                    }
                    NativeSupport.raw(a1, v367, 0, Object.class);
                    if (Double.class == 0) {
                        // goto LABEL_666;
                    }
                    v365 = env;
                    if (Double.TYPE == 0) {
                        // goto LABEL_669;
                    }
                    v372 = NativeSupport.raw(a1, Double.class, Double.TYPE);
                    v367[1] = v372;
                    if (Long.class == 0) {
                        // goto LABEL_666;
                    }
                    v365 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_669:
                        v693 = NativeSupport.raw(a1);
                        // goto LABEL_671;
                    }
                    v377 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v367[2] = v377;
                    v367[3] = Long.TYPE;
                    v380 = MethodType.methodType();
                    v349 = env;
                    if (Object.class == 0) {
                        // goto LABEL_670;
                    }
                    v382 = NativeSupport.raw(a1, 3, Object.class, 0, v367, v357);
                    v382[0] = v347;
                    v382[1] = "\u00c2";
                    v382[2] = v380;
                    v718 = InternalUtil.invokeMethodHandle();
                    v718 = InternalUtil.spreadOf();
                    v388 = NewGlobalRef(v718);
                    v718 = sub_46EF4360ED20(a1, 43439, v388);
                    // label LABEL_369:
                    v349 = env;
                    v390 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v390[0] = arg0[0];
                    v394 = Double.valueOf();
                    v390[1] = v394;
                    v400 = Long.valueOf();
                    v390[2] = v400;
                    v401 = Long.valueOf();
                    v390[3] = v401;
                    v405 = InternalUtil.invokeSpread();
                    v716 = (int)(v405.booleanValue());
                    // label LABEL_386:
                    if (((int)v716) == 0) {
                        // goto LABEL_387;
                    }
                    // label LABEL_254:
                    v716 = 1;
                    return false;
                    // goto LABEL_666;
                    // label LABEL_670:
                    v693 = NativeSupport.raw(a1);
                    // goto LABEL_671;
                    // label LABEL_666:
                    v693 = NativeSupport.exceptionOccurred();
                    // label LABEL_671:
                    v45 = env;
                    if (Pl.class == 0) {
                        // label LABEL_674:
                        NativeSupport.raw(a1);
                        // goto LABEL_675;
                    }
                    if ((NativeSupport.raw(a1, v693, Pl.class)) == 0) {
                        // goto LABEL_675;
                    }
                    // goto LABEL_529;
                    v687 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_666;
                    // goto LABEL_667;
                    // goto LABEL_475;
                    // goto LABEL_526;
                    // goto LABEL_391;
                    // goto LABEL_397;
                    // label LABEL_391:
                    v409 = NativeSupport.exceptionOccurred();
                    // goto LABEL_392;
                    // goto LABEL_397;
                    // label LABEL_649:
                    v412 = NativeSupport.raw(a1);
                    // label LABEL_398:
                    v161 = env;
                    if ((NativeSupport.raw(a1, v412, Pl.class)) == 0) {
                        if ((v412 instanceof Pl) == 0) {
                            // goto LABEL_542;
                        }
                        // goto LABEL_426;
                    }
                    // goto LABEL_404;
                    // goto LABEL_418;
                }
                if (Object.class == 0) {
                    // goto LABEL_391;
                }
                if (lookup == 0) {
                    // goto LABEL_391;
                }
                v288 = Object.lookup();
                // goto LABEL_391;
                v290 = env;
                if (Class.class == 0) {
                    // goto LABEL_636;
                }
                v291 = NativeSupport.raw(a1, 3, Class.class, 0);
                v290 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_636;
                }
                NativeSupport.raw(a1, v291, 0, MethodHandles.Lookup.class);
                v290 = env;
                if (String.class == 0) {
                    // goto LABEL_636;
                }
                NativeSupport.raw(a1, v291, 1, String.class);
                v290 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_636;
                }
                NativeSupport.raw(a1, v291, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_391;
                }
                v297 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                // goto LABEL_391;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_391;
                }
                v299 = env;
                NativeSupport.raw(a1, "c");
                v720 = v288.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_391;
                }
                v305 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v290 = env;
                v307 = NativeSupport.raw(a1, 3, Class.class, 0);
                v290 = env;
                NativeSupport.raw(a1, v307, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_391;
                }
                v305 = env;
                v313 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v307[1] = v313;
                v307[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_391;
                }
                v316 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                v290 = env;
                v318 = NativeSupport.raw(a1, 3, Object.class, 0, v307, v297);
                v318[0] = v288;
                v318[1] = "Y";
                v318[2] = v316;
                if (InternalUtil.class == 0) {
                    // goto LABEL_391;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_391;
                }
                v718 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_391;
                }
                v718 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_391;
                }
                v324 = NewGlobalRef(v718);
                v718 = sub_46EF4360ED20(a1, 43430, v324);
                // goto LABEL_311;
                // goto LABEL_636;
                // goto LABEL_658;
                // label LABEL_636:
                v409 = NativeSupport.raw(a1);
                // goto LABEL_392;
                // label LABEL_658:
                v409 = NativeSupport.raw(a1);
                // label LABEL_392:
                v83 = env;
                if ((NativeSupport.raw(a1, v409, Pl.class)) == 0) {
                    if ((v409 instanceof Pl) == 0) {
                        // goto LABEL_675;
                    }
                    // label LABEL_426:
                    // goto LABEL_458;
                }
                // goto LABEL_404;
                // label LABEL_396:
                NativeSupport.raw(a1);
                // label LABEL_675:
                Throw(v409);
                return false;
                // label LABEL_637:
                v409 = NativeSupport.raw(a1);
                // goto LABEL_392;
            }
        }
        v89 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_85;
        v90 = NativeSupport.raw(a1);
        // label LABEL_86:
        v92 = env;
        if (Pl.class == 0) {
            // goto LABEL_541;
        }
        if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
            // goto LABEL_542;
        }
        // label LABEL_88:
        if (((int)(NativeSupport.raw(43421, v718))) == 0) {
            v106 = Object.lookup();
            return false;
            v108 = new Class[3];
            v108[0] = MethodHandles.Lookup.class;
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v115 = MethodType.methodType();
            return false;
            v106.findStatic();
            return false;
            v120 = new Class[3];
            v120[0] = Object.class;
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v106;
            v131[1] = "\u00c2";
            v131[2] = v129;
            v718 = InternalUtil.invokeMethodHandle();
            v718 = InternalUtil.spreadOf();
            v137 = NewGlobalRef(v718);
            v718 = sub_46EF4360ED20(a1, 43421, v137);
        }
        v94 = new Object[3];
        v94[0] = v90;
        v99 = Long.valueOf();
        v94[1] = v99;
        v100 = Long.valueOf();
        v94[2] = v100;
        v104 = InternalUtil.invokeSpread();
        // goto LABEL_217;
    }

    // native EA: 0x46ef3a812030  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean S(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v36;
            long v37;
            long v43;
            long v44;
            long v48;
            byte v50;
            long v54;
            long v56;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v96;
            long v103;
            long v107;
            long v112;
            long v113;
            long v117;
            long v119;
            long v122;
            long v125;
            long v131;
            long v132;
            long v138;
            long v140;
            long v141;
            long v147;
            long v148;
            long v152;
            long v154;
            long v155;
            long v157;
            long v160;
            long v164;
            long v166;
            long v171;
            long v172;
            long v177;
            long v179;
            long v182;
            long v183;
            long v187;
            long v188;
            long v194;
            long v195;
            long v199;
            long v201;
            long v202;
            long v204;
            long v207;
            long v211;
            long v213;
            long v218;
            long v219;
            long v224;
            long v226;
            long v229;
            long v230;
            long v234;
            long v239;
            long v240;
            long v244;
            long v245;
            long v249;
            long v251;
            long v258;
            long v263;
            long v272;
            long v274;
            long v280;
            long v282;
            long v284;
            long v286;
            long v292;
            long v296;
            long v297;
            long v303;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v313;
            long v320;
            long v322;
            long v326;
            long v330;
            long v332;
            long v335;
            long v337;
            long v343;
            long v345;
            long v351;
            long v352;
            long v356;
            long v358;
            long v360;
            long v367;
            long v372;
            long v378;
            long v381;
            long v383;
            long v389;
            long v391;
            long v397;
            long v398;
            long v402;
            long v404;
            long v407;
            long v409;
            long v410;
            long v412;
            long v418;
            long v420;
            long v424;
            long v425;
            long v429;
            long v431;
            long v434;
            long v436;
            long v442;
            long v444;
            long v450;
            long v454;
            long v455;
            long v457;
            long v460;
            long v461;
            long v467;
            long v468;
            long v472;
            long v474;
            long v475;
            long v478;
            long v479;
            long v481;
            long v485;
            long v486;
            long v490;
            long v492;
            long v493;
            long v496;
            long v503;
            long v508;
            long v514;
            long v517;
            long v519;
            long v525;
            long v527;
            long v529;
            long v530;
            long v533;
            long v537;
            long v539;
            long v545;
            long v546;
            long v551;
            long v553;
            long v556;
            long v558;
            long v564;
            long v568;
            long v569;
            long v572;
            long v576;
            long v578;
            long v584;
            long v585;
            long v590;
            long v592;
            long v595;
            long v597;
            long v603;
            long v605;
            long v607;
            long v608;
            long v610;
            long v611;
            long v617;
            long v618;
            long v622;
            long v624;
            long v626;
            long v633;
            long v635;
            long v641;
            long v643;
            long v650;
            long v653;
            long v655;
            long v661;
            long v663;
            long v665;
            long v668;
            long v671;
            long v673;
            long v675;
            long v681;
            long v682;
            long v686;
            long v690;
            long v693;
            long v695;
            long v696;
            long v703;
            long v705;
            long v709;
            long v713;
            long v715;
            long v718;
            long v720;
            long v726;
            long v728;
            long v729;
            long v735;
            long v736;
            long v740;
            long v742;
            long v744;
            long v751;
            long v756;
            long v762;
            long v765;
            long v767;
            long v773;
            long v775;
            long v781;
            long v782;
            long v786;
            long v788;
            long v790;
            long v797;
            long v805;
            long v806;
            long v811;
            long v814;
            long v816;
            long v822;
            long v824;
            long v830;
            long v831;
            long v835;
            long v837;
            long v840;
            long v844;
            long v845;
            long v851;
            long v852;
            long v856;
            long v858;
            long v859;
            long v862;
            long v867;
            long v868;
            long v872;
            long v873;
            long v877;
            long v879;
            long v886;
            long v891;
            long v900;
            long v902;
            long v908;
            long v910;
            long v911;
            long v918;
            long v920;
            long v926;
            long v927;
            long v932;
            long v934;
            long v937;
            long v939;
            long v945;
            long v947;
            long v949;
            long v956;
            long v961;
            long v969;
            long v971;
            long v977;
            long v979;
            long v984;
            long v985;
            long v989;
            int v992;
            long v996;
            long v1002;
            long v1005;
            byte v1008;
            long v1009;
            long v1011;
            long v1020;
            long v1022;
            long v1023;
            long v1030;
            long v1032;
            long v1038;
            long v1040;
            long v1045;
            long v1049;
            long v1051;
            long v1054;
            long v1056;
            long v1057;
            long v1063;
            long v1065;
            long v1068;
            long v1070;
            long v1071;
            long v1074;
            long v1078;
            long v1080;
            long v1084;
            byte v1085;
            long v1086;
            long v1089;
            long v1091;
            long v1095;
            long v1101;
            long v1102;
            long v1106;
            long v1108;
            long v1112;
            long v1113;
            long v1114;
            long v1118;
            long v1120;
            long v1123;
            long v1125;
            long v1126;
            long v1132;
            long v1135;
            long v1139;
            long v1141;
            long v1142;
            long v1145;
            long v1149;
            long v1151;
            long v1157;
            long v1158;
            long v1163;
            long v1165;
            long v1168;
            long v1170;
            long v1176;
            long v1178;
            long v1180;
            long v1181;
            long v1188;
            long v1190;
            long v1196;
            long v1198;
            long v1203;
            long v1208;
            long v1211;
            long v1213;
            long v1219;
            long v1221;
            long v1225;
            long v1231;
            long v1232;
            long v1236;
            long v1238;
            long v1241;
            long v1243;
            long v1250;
            long v1255;
            long v1264;
            long v1266;
            long v1272;
            long v1274;
            long v1279;
            long v1280;
            long v1284;
            long v1285;
            long v1287;
            long v1293;
            long v1294;
            long v1298;
            byte v1299;
            long v1300;
            long v1303;
            long v1305;
            long v1312;
            long v1317;
            long v1326;
            long v1328;
            long v1334;
            long v1337;
            long v1339;
            long v1345;
            long v1346;
            long v1350;
            long v1353;
            long v1355;
            long v1362;
            long v1367;
            long v1376;
            long v1378;
            long v1385;
            long v1390;
            long v1391;
            long v1395;
            long v1397;
            long v1399;
            long v1403;
            long v1405;
            long v1407;
            long v1411;
            long v1413;
            long v1414;
            long v1415;
            long v1416;
            long v1418;
            long v1421;
            long v1423;
            long v1426;
            long v1430;
            long v1432;
            long v1443;
            long v1444;
            long v1445;
            long v1446;
            long v1449;

        v1444.m256i_i64[0] = arg0;
        v1444.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_216;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_217;
        }
        v1444.m256i_i64[0] = arg0[0];
        if ((arg0[0] instanceof HN) == 0) {
            // label LABEL_8:
            // goto LABEL_217;
        }
        v1444.m256i_i64[0] = arg0;
        v1444.m256i_i32[2] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v1444.m256i_i64[0] = arg0[1];
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_8;
        }
        if (v1444.m256i_i64[0] == 0) {
            // label LABEL_216:
            // label LABEL_217:
            // goto LABEL_218;
        }
        v1444.m256i_i64[0] = v1444.m256i_i64[0].longValue();
        v20 = hQ.b ^ v1444.m256i_i64[0];
        v1444.m256i_i64[1] = 0x64109FDA8CA6;
        v1444.m256i_i64[0] = v20;
        if (((int)(NativeSupport.raw(43427, v1446))) == 0) {
            v54 = Object.lookup();
            return false;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v1449 = v54.findStatic();
            return false;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "\u00c2";
            v79[2] = v77;
            v1446 = InternalUtil.invokeMethodHandle();
            v1446 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43427, v85);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (self == 0) {
            v87 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_119;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
        }
        if (hQ.class == 0) {
            // goto LABEL_118;
        }
        if (self.k == 0) {
            // goto LABEL_118;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_81:
            v88 = NativeSupport.exceptionOccurred();
            // label LABEL_82:
            v91 = env;
            if (Pl.class == 0) {
                // goto LABEL_417;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                // goto LABEL_1335;
            }
            // label LABEL_122:
            v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
            v1444.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(43431, v1446))) != 0) {
                // goto LABEL_123;
            }
            // label LABEL_139:
            v155 = NativeSupport.exceptionOccurred();
            // label LABEL_160:
            v138 = env;
            if (Pl.class == 0) {
                // goto LABEL_1326;
            }
            if ((NativeSupport.raw(a1, v155, Pl.class)) == 0) {
                // goto LABEL_1327;
            }
            // goto LABEL_163;
            v140 = env;
            if (Class.class == 0) {
                // goto LABEL_159;
            }
            v157 = NativeSupport.raw(a1, 3, Class.class, 0);
            v140 = env;
            // label LABEL_159:
            v155 = NativeSupport.raw(a1);
            // goto LABEL_160;
            NativeSupport.raw(a1, v157, 2, v160);
            if (methodType == 0) {
                // goto LABEL_139;
            }
            v164 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            // goto LABEL_139;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_139;
            }
            v166 = env;
            if (self.findStatic == 0) {
                v155 = NativeSupport.raw(a1);
                // goto LABEL_160;
            }
            v1405 = NativeSupport.raw(a1, "c");
            v154.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_139;
            }
            if (Pl.class == 0) {
                // goto LABEL_1065;
            }
            v171 = env;
            v172 = NativeSupport.raw(a1, 3, Class.class, 0, v1405, v164);
            v171 = env;
            NativeSupport.raw(a1, v172, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            v177 = env;
            if (Long.TYPE == 0) {
                v183 = NativeSupport.raw(a1);
                // goto LABEL_267;
            }
            v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v172[1] = v179;
            v172[2] = Long.TYPE;
            // label LABEL_158:
            // label LABEL_267:
            if ((v183 instanceof Pl) == 0) {
                // goto LABEL_1195;
            }
            // label LABEL_163:
            v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
            v1444.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(43432, v1446))) != 0) {
                // goto LABEL_164;
            }
            // label LABEL_180:
            v202 = NativeSupport.exceptionOccurred();
            // label LABEL_201:
            v138 = env;
            if (Pl.class == 0) {
                // goto LABEL_1326;
            }
            if ((NativeSupport.raw(a1, v202, Pl.class)) == 0) {
                // goto LABEL_1327;
            }
            // label LABEL_204:
            v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
            v1444.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(43434, v1446))) == 0) {
                v249 = Object.lookup();
                return false;
                v251 = new Class[3];
                v251[0] = MethodHandles.Lookup.class;
                v251[1] = String.class;
                v251[2] = MethodType.class;
                v258 = MethodType.methodType();
                return false;
                v249.findStatic();
                return false;
                v263 = new Class[3];
                v263[0] = Object.class;
                v263[1] = Long.TYPE;
                v263[2] = Long.TYPE;
                v272 = MethodType.methodType();
                v274 = new Object[3];
                v274[0] = v249;
                v274[1] = "\u00c2";
                v274[2] = v272;
                v1446 = InternalUtil.invokeMethodHandle();
                v1446 = InternalUtil.spreadOf();
                v280 = NewGlobalRef(v1446);
                v1446 = sub_46EF4360ED20(a1, 43434, v280);
            }
            v234 = new Object[3];
            v234[0] = v202;
            v239 = Long.valueOf();
            v234[1] = v239;
            v240 = Long.valueOf();
            v234[2] = v240;
            v244 = InternalUtil.invokeSpread();
            // label LABEL_214:
            if (v244 != 0) {
                v245 = env;
                // label LABEL_1328:
                NativeSupport.raw(a1);
                return false;
            }
            // goto LABEL_216;
            v187 = env;
            if (Class.class == 0) {
                // goto LABEL_200;
            }
            v204 = NativeSupport.raw(a1, 3, Class.class, 0);
            v187 = env;
            // label LABEL_200:
            v202 = NativeSupport.raw(a1);
            // goto LABEL_201;
            NativeSupport.raw(a1, v204, 2, v207);
            if (methodType == 0) {
                // goto LABEL_180;
            }
            v211 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            // goto LABEL_180;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_180;
            }
            v213 = env;
            if (self.findStatic == 0) {
                v202 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v1407 = NativeSupport.raw(a1, "c");
            v201.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (Pl.class == 0) {
                // goto LABEL_1065;
            }
            v218 = env;
            v219 = NativeSupport.raw(a1, 3, Class.class, 0, v1407, v211);
            v218 = env;
            NativeSupport.raw(a1, v219, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            v224 = env;
            if (Long.TYPE == 0) {
                v230 = NativeSupport.raw(a1);
                // goto LABEL_408;
            }
            v226 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v219[1] = v226;
            v219[2] = Long.TYPE;
            // label LABEL_199:
            // label LABEL_408:
            if ((v230 instanceof Pl) == 0) {
                // goto LABEL_1195;
            }
            // goto LABEL_204;
            v218 = env;
            v444 = NativeSupport.raw(a1, 3, Object.class, 0, v219);
            v444[0] = v201;
            v444[1] = "\u00c2";
            v444[2] = v229;
            v1446 = InternalUtil.invokeMethodHandle();
            v1446 = InternalUtil.spreadOf();
            v450 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43432, v450);
            // label LABEL_164:
            v187 = env;
            v188 = NativeSupport.raw(a1, 3, Object.class, 0);
            v188[0] = v230;
            v194 = Long.valueOf();
            v188[1] = v194;
            v195 = Long.valueOf();
            v188[2] = v195;
            v199 = InternalUtil.invokeSpread();
            if (v199 != 0) {
                Throw();
            } else {
                v284 = env;
                if (NullPointerException.class == 0) {
                    v202 = NativeSupport.raw(a1);
                    // goto LABEL_201;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_180;
            // goto LABEL_200;
            // goto LABEL_199;
            v230 = NativeSupport.raw(a1);
            // goto LABEL_408;
            v171 = env;
            v286 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
            v286[0] = v154;
            v286[1] = "\u00c2";
            v286[2] = v182;
            v1446 = InternalUtil.invokeMethodHandle();
            v1446 = InternalUtil.spreadOf();
            v292 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43431, v292);
            // label LABEL_123:
            v140 = env;
            v141 = NativeSupport.raw(a1, 3, Object.class, 0);
            v141[0] = v199;
            v147 = Long.valueOf();
            v141[1] = v147;
            v148 = Long.valueOf();
            v141[2] = v148;
            v152 = InternalUtil.invokeSpread();
            if (v152 != 0) {
                Throw();
            } else {
                v282 = env;
                if (NullPointerException.class == 0) {
                    v155 = NativeSupport.raw(a1);
                    // goto LABEL_160;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_139;
            // goto LABEL_159;
            // goto LABEL_158;
            v183 = NativeSupport.raw(a1);
            // goto LABEL_267;
        }
        v1444.m256i_i64[0] = 0x8BD2FF73DFEA79F;
        v1444.m256i_i64[1] = v20;
        if (((int)(NativeSupport.raw(43429, v1446))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_81;
            }
            if (lookup == 0) {
                // goto LABEL_81;
            }
            v93 = Object.lookup();
            // goto LABEL_81;
            v95 = env;
            if (Class.class == 0) {
                // goto LABEL_112;
            }
            v96 = NativeSupport.raw(a1, 3, Class.class, 0);
            v95 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
            v95 = env;
            if (String.class == 0) {
                // goto LABEL_112;
            }
            NativeSupport.raw(a1, v96, 1, String.class);
            v95 = env;
            if (MethodType.class == 0) {
                // goto LABEL_112;
            }
            NativeSupport.raw(a1, v96, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_81;
            }
            v103 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (hQ.class == 0) {
                // goto LABEL_81;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            v107 = env;
            if (self.findStatic == 0) {
                v88 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v1403 = NativeSupport.raw(a1, "c");
            v1449 = v93.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (Object.class == 0) {
                // goto LABEL_81;
            }
            v95 = env;
            if (Class.class != 0) {
                v112 = NativeSupport.raw(a1, 3, Class.class, 0, v1403, v103);
                v113 = env;
                NativeSupport.raw(a1, v112, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                v117 = env;
                if (Long.TYPE == 0) {
                    v88 = NativeSupport.raw(a1);
                    // goto LABEL_82;
                }
                v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v112[1] = v119;
                v112[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_81;
                }
                v122 = MethodType.methodType();
                v95 = env;
                v125 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
                v125[0] = v93;
                v125[1] = "Y";
                v125[2] = v122;
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_81;
                }
                v1446 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_81;
                }
                v1446 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v131 = NewGlobalRef(v1446);
                v1446 = sub_46EF4360ED20(a1, 43429, v131);
                // goto LABEL_33;
            } else {
                // label LABEL_112:
            }
            v88 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        // label LABEL_33:
        v36 = env;
        if (Object.class == 0) {
            v132 = NativeSupport.raw(a1);
            // label LABEL_120:
            v138 = env;
            if (Pl.class == 0) {
                // goto LABEL_1326;
            }
            if ((NativeSupport.raw(a1, v132, Pl.class)) == 0) {
                // goto LABEL_1327;
            }
            // goto LABEL_122;
        }
        v37 = NativeSupport.raw(a1, 3, Object.class, 0);
        v37[0] = v152;
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_118;
        }
        v43 = Long.valueOf();
        v37[1] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v44 = Long.valueOf();
        v37[2] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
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
        v48 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (Boolean.class == 0) {
            // label LABEL_118:
            v132 = NativeSupport.exceptionOccurred();
            // goto LABEL_120;
        }
        v50 = v48 instanceof Boolean;
        if (v50 == 0) {
            // goto LABEL_116;
        }
        if (Boolean.class == 0) {
            // goto LABEL_118;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_118;
        }
        if (v48 == 0) {
            // label LABEL_116:
            v87 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_118;
            // label LABEL_119:
            v132 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        v1443 = (int)(v48.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (v32 != 0) {
            return false;
        }
        if (((int)v1443) == 0) {
            return false;
        }
        if ((v20 >= 0) && (arg0[0] == 0)) {
            return false;
        }
        v1444.m256i_i64[0] = 0x8A26B6EE0E32AE9;
        v1444.m256i_i64[1] = v20;
        if (((int)(NativeSupport.raw(43435, v1446))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_413;
            }
            if (lookup == 0) {
                // goto LABEL_413;
            }
            v454 = Object.lookup();
            // goto LABEL_413;
            v312 = env;
            if (Class.class == 0) {
                // goto LABEL_494;
            }
            v496 = NativeSupport.raw(a1, 3, Class.class, 0);
            v312 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, v496, 0, MethodHandles.Lookup.class);
            v312 = env;
            if (String.class == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, v496, 1, String.class);
            v312 = env;
            if (MethodType.class == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, v496, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_413;
            }
            v503 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            // goto LABEL_413;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_413;
            }
            v322 = env;
            if (self.findStatic == 0) {
                // goto LABEL_556;
            }
            v1415 = NativeSupport.raw(a1, "c");
            v1449 = v454.findStatic();
            // goto LABEL_413;
            v312 = env;
            if (Class.class == 0) {
                // goto LABEL_494;
            }
            v508 = NativeSupport.raw(a1, 3, Class.class, 0, v1415, v503);
            v312 = env;
            if (Object.class == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, v508, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_413;
            }
            v330 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_557;
            }
            v514 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v508[1] = v514;
            v508[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_413;
            }
            v517 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            v312 = env;
            if (Object.class == 0) {
                // goto LABEL_494;
            }
            v519 = NativeSupport.raw(a1, 3, Object.class, 0, v508);
            v519[0] = v454;
            v519[1] = "Y";
            v519[2] = v517;
            if (InternalUtil.class == 0) {
                // goto LABEL_413;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_413;
            }
            v1446 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_413;
            }
            v1446 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            v525 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43435, v525);
        }
        v296 = env;
        if (Object.class == 0) {
            // label LABEL_420:
            v457 = NativeSupport.raw(a1);
            // goto LABEL_421;
        }
        v297 = NativeSupport.raw(a1, 3, Object.class, 0);
        v297[0] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_419;
        }
        v303 = Long.valueOf();
        v297[1] = v303;
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        v304 = Long.valueOf();
        v297[2] = v304;
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        // label LABEL_419:
        v457 = NativeSupport.exceptionOccurred();
        // label LABEL_421:
        v138 = env;
        if (Pl.class == 0) {
            // goto LABEL_1326;
        }
        if ((NativeSupport.raw(a1, v457, Pl.class)) == 0) {
            // goto LABEL_1327;
        }
        // goto LABEL_423;
        v308 = v306.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        v1444.m256i_i64[0] = 0x8BF40E370314CE9;
        v1444.m256i_i64[1] = v20;
        if (((int)(NativeSupport.raw(43437, v1446))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_413;
            }
            if (lookup == 0) {
                // goto LABEL_413;
            }
            v310 = Object.lookup();
            // goto LABEL_413;
            v312 = env;
            if (Class.class == 0) {
                // goto LABEL_494;
            }
            v313 = NativeSupport.raw(a1, 3, Class.class, 0);
            v312 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, v313, 0, MethodHandles.Lookup.class);
            v312 = env;
            if (String.class == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, v313, 1, String.class);
            v312 = env;
            if (MethodType.class == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, v313, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_413;
            }
            v320 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            // goto LABEL_413;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_413;
            }
            v322 = env;
            v1411 = NativeSupport.raw(a1, "c");
            v1449 = v310.findStatic();
            // goto LABEL_413;
            v312 = env;
            v326 = NativeSupport.raw(a1, 2, Class.class, 0, v1411, v320);
            if (Long.class == 0) {
                // label LABEL_413:
                v455 = NativeSupport.exceptionOccurred();
                // goto LABEL_414;
            }
            v330 = env;
            if (Long.TYPE == 0) {
                // label LABEL_557:
                v455 = NativeSupport.raw(a1);
                // label LABEL_414:
                v91 = env;
                if ((NativeSupport.raw(a1, v455, Pl.class)) == 0) {
                    // goto LABEL_1335;
                }
                // label LABEL_416:
                // goto LABEL_424;
                // label LABEL_417:
                NativeSupport.raw(a1);
                // goto LABEL_1335;
            }
            v332 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v326[0] = v332;
            v326[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_413;
            }
            v335 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            v312 = env;
            v337 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
            v337[0] = v310;
            v337[1] = "W";
            v337[2] = v335;
            if (InternalUtil.class == 0) {
                // goto LABEL_413;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_413;
            }
            v1446 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_413;
            }
            v1446 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_413;
            }
            v343 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43437, v343);
            // goto LABEL_313;
            // label LABEL_494:
            v455 = NativeSupport.raw(a1);
            // goto LABEL_414;
            // label LABEL_556:
            v455 = NativeSupport.raw(a1);
            // goto LABEL_414;
        }
        // label LABEL_313:
        v296 = env;
        if (Object.class == 0) {
            // goto LABEL_420;
        }
        v345 = NativeSupport.raw(a1, 2, Object.class, 0, v297);
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_419;
        }
        v351 = Long.valueOf();
        v345[0] = v351;
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        v352 = Long.valueOf();
        v345[1] = v352;
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_419;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_419;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_419;
        }
        v356 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        v1444.m256i_i64[0] = v356;
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        v1444.m256i_i64[1] = 0x8B9A6077EF17132;
        v1444.m256i_i64[2] = v20;
        if (((int)(NativeSupport.raw(43438, v1446))) != 0) {
            // goto LABEL_353;
        }
        if (Object.class == 0) {
            // goto LABEL_413;
        }
        if (lookup == 0) {
            // goto LABEL_413;
        }
        v358 = Object.lookup();
        // goto LABEL_413;
        v312 = env;
        if (Class.class == 0) {
            // goto LABEL_494;
        }
        v360 = NativeSupport.raw(a1, 3, Class.class, 0);
        v312 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_494;
        }
        NativeSupport.raw(a1, v360, 0, MethodHandles.Lookup.class);
        v312 = env;
        if (String.class == 0) {
            // goto LABEL_494;
        }
        NativeSupport.raw(a1, v360, 1, String.class);
        v312 = env;
        if (MethodType.class == 0) {
            // goto LABEL_494;
        }
        NativeSupport.raw(a1, v360, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_413;
        }
        v367 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        // goto LABEL_413;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_413;
        }
        v322 = env;
        if (self.findStatic == 0) {
            // goto LABEL_556;
        }
        v1413 = NativeSupport.raw(a1, "c");
        v1449 = v358.findStatic();
        // goto LABEL_413;
        v312 = env;
        if (Class.class == 0) {
            // goto LABEL_494;
        }
        v372 = NativeSupport.raw(a1, 3, Class.class, 0, v1413, v367);
        v312 = env;
        if (Object.class == 0) {
            // goto LABEL_494;
        }
        NativeSupport.raw(a1, v372, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_413;
        }
        v330 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_557;
        }
        v378 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v372[1] = v378;
        v372[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_413;
        }
        v381 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        v312 = env;
        if (Object.class == 0) {
            // goto LABEL_494;
        }
        v383 = NativeSupport.raw(a1, 3, Object.class, 0, v372);
        v383[0] = v358;
        v383[1] = "Y";
        v383[2] = v381;
        if (InternalUtil.class == 0) {
            // goto LABEL_413;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_413;
        }
        v1446 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_413;
        }
        v1446 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        v389 = NewGlobalRef(v1446);
        v1446 = sub_46EF4360ED20(a1, 43438, v389);
        // label LABEL_353:
        v296 = env;
        if (Object.class == 0) {
            // goto LABEL_420;
        }
        v391 = NativeSupport.raw(a1, 3, Object.class, 0, v345);
        v391[0] = v1444.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        if (Long.class == 0) {
            // goto LABEL_419;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_419;
        }
        v397 = Long.valueOf();
        v391[1] = v397;
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        v398 = Long.valueOf();
        v391[2] = v398;
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_419;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_419;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_419;
        }
        v402 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        v1444.m256i_i64[0] = v402;
        if (NativeSupport.hasException()) {
            // goto LABEL_413;
        }
        if (v455 != v1444.m256i_i64[0]) {
            return false;
        }
        if (Pl.class == 0) {
            v404 = env;
            if (NullPointerException.class == 0) {
                v607 = NativeSupport.raw(a1);
                // goto LABEL_644;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_399;
            }
        }
        if (hQ.class == 0) {
            // goto LABEL_643;
        }
        if (self.n == 0) {
            // goto LABEL_643;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_399;
        }
        v1444.m256i_i64[0] = arg0[0];
        v1444.m256i_i64[1] = 0x8A51BE037CF16B0;
        v1444.m256i_i64[2] = v20;
        if (((int)(NativeSupport.raw(43440, v1446))) != 0) {
            // goto LABEL_564;
        }
        if (Object.class == 0) {
            // goto LABEL_604;
        }
        if (lookup == 0) {
            // goto LABEL_604;
        }
        v407 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_399;
        }
        // goto LABEL_604;
        v409 = env;
        if (Class.class == 0) {
            // goto LABEL_605;
        }
        v410 = NativeSupport.raw(a1, 3, Class.class, 0);
        v412 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_551;
        }
        NativeSupport.raw(a1, v410, 0, MethodHandles.Lookup.class);
        v412 = env;
        if (String.class == 0) {
            // goto LABEL_551;
        }
        NativeSupport.raw(a1, v410, 1, String.class);
        v412 = env;
        if (MethodType.class == 0) {
            // goto LABEL_551;
        }
        NativeSupport.raw(a1, v410, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_399;
        }
        v418 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_399;
        }
        // goto LABEL_399;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_399;
        }
        v420 = env;
        if (self.findStatic == 0) {
            v442 = NativeSupport.raw(a1);
            // goto LABEL_552;
        }
        v1414 = NativeSupport.raw(a1, "c");
        v407.findStatic();
        // goto LABEL_399;
        v412 = env;
        // label LABEL_551:
        v442 = NativeSupport.raw(a1);
        // goto LABEL_552;
        NativeSupport.raw(a1, v424, 0, v425);
        if (Long.class == 0) {
            // label LABEL_399:
            v442 = NativeSupport.exceptionOccurred();
            // goto LABEL_552;
        }
        v429 = env;
        if (Long.TYPE == 0) {
            v442 = NativeSupport.raw(a1);
            // label LABEL_552:
            v605 = env;
            if ((NativeSupport.raw(a1, v442, Pl.class)) == 0) {
                // goto LABEL_624;
            }
            // goto LABEL_416;
            // goto LABEL_1025;
        }
        v431 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v424[1] = v431;
        v424[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_399;
        }
        v434 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_399;
        }
        v412 = env;
        if (Object.class == 0) {
            // goto LABEL_551;
        }
        v436 = NativeSupport.raw(a1, 3, Object.class, 0, v424);
        v436[0] = v407;
        v436[1] = "Y";
        v436[2] = v434;
        if (InternalUtil.class == 0) {
            // goto LABEL_399;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_399;
        }
        v1446 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_399;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_399;
        }
        v1446 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_399;
        }
        v608 = NewGlobalRef(v1446);
        v1446 = sub_46EF4360ED20(a1, 43440, v608);
        // label LABEL_564:
        v610 = env;
        if (Object.class == 0) {
            // label LABEL_648:
            v607 = NativeSupport.raw(a1);
            // label LABEL_644:
            v690 = env;
            if ((NativeSupport.raw(a1, v607, Pl.class)) == 0) {
                if ((v607 instanceof Pl) == 0) {
                    // goto LABEL_1327;
                }
                // goto LABEL_444;
            }
            // goto LABEL_423;
            // goto LABEL_947;
        }
        v611 = NativeSupport.raw(a1, 3, Object.class, 0);
        v611[0] = v1444.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_643;
        }
        if (Long.class == 0) {
            // goto LABEL_643;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_643;
        }
        v617 = Long.valueOf();
        v611[1] = v617;
        if (NativeSupport.hasException()) {
            // goto LABEL_604;
        }
        v618 = Long.valueOf();
        v611[2] = v618;
        if (NativeSupport.hasException()) {
            // goto LABEL_604;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_643;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_643;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_643;
        }
        v622 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_604;
        }
        v1444.m256i_i64[0] = v622;
        if (NativeSupport.hasException()) {
            // goto LABEL_604;
        }
        v1444.m256i_i64[1] = 0x8A59C296830098E;
        v1444.m256i_i64[2] = v20;
        if (((int)(NativeSupport.raw(43442, v1446))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_640;
            }
            if (lookup == 0) {
                // goto LABEL_640;
            }
            v624 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_604;
            }
            // goto LABEL_640;
            v409 = env;
            v626 = NativeSupport.raw(a1, 3, Class.class, 0);
            v409 = env;
            NativeSupport.raw(a1, v626, 0, MethodHandles.Lookup.class);
            v409 = env;
            NativeSupport.raw(a1, v626, 1, String.class);
            v409 = env;
            NativeSupport.raw(a1, v626, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_604;
            }
            v633 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_604;
            }
            // goto LABEL_604;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_604;
            }
            v635 = env;
            if (self.findStatic == 0) {
                v661 = NativeSupport.raw(a1);
                // label LABEL_622:
                v605 = env;
                if ((NativeSupport.raw(a1, v661, Pl.class)) == 0) {
                    // goto LABEL_624;
                }
                // goto LABEL_416;
                // label LABEL_1025:
                NativeSupport.raw(a1);
                // label LABEL_1335:
                Throw(v661);
                return false;
            }
            NativeSupport.raw(a1, "c");
            v624.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_604;
            }
            if (Boolean.class == 0) {
                // goto LABEL_604;
            }
            v641 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_606:
                v661 = NativeSupport.raw(a1);
                // goto LABEL_622;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v409 = env;
            v643 = NativeSupport.raw(a1, 4, Class.class, 0);
            v409 = env;
            NativeSupport.raw(a1, v643, 0, Object.class);
            v643[1] = Object.class;
            v641 = env;
            v650 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v643[2] = v650;
            v643[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_604;
            }
            v653 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_604;
            }
            v409 = env;
            v655 = NativeSupport.raw(a1, 3, Object.class, 0, v643, v633);
            v655[0] = v624;
            v655[1] = "Y";
            v655[2] = v653;
            if (InternalUtil.class == 0) {
                // goto LABEL_604;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_604;
            }
            v1446 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_604;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_604;
            }
            v1446 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_604;
            }
            v673 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43442, v673);
            // goto LABEL_627;
            // goto LABEL_605;
            // goto LABEL_606;
            // label LABEL_604:
            v661 = NativeSupport.exceptionOccurred();
            // goto LABEL_622;
            // label LABEL_605:
            v661 = NativeSupport.raw(a1);
            // goto LABEL_622;
        }
        // label LABEL_627:
        v610 = env;
        if (Object.class == 0) {
            // goto LABEL_648;
        }
        v675 = NativeSupport.raw(a1, 4, Object.class, 0, v611);
        v675[0] = Pl.class.n;
        v675[1] = v1444.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_643;
        }
        if (Long.class == 0) {
            // goto LABEL_643;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_643;
        }
        v681 = Long.valueOf();
        v675[2] = v681;
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        v682 = Long.valueOf();
        v675[3] = v682;
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_643;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_643;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_643;
        }
        v686 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_640:
            v89 = NativeSupport.exceptionOccurred();
            v605 = env;
            if (Pl.class == 0) {
                // goto LABEL_1025;
            }
            if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                // label LABEL_624:
                if ((v89 instanceof Pl) == 0) {
                    // goto LABEL_1335;
                }
                // label LABEL_444:
                // goto LABEL_445;
            }
            // label LABEL_423:
            // label LABEL_424:
            v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
            v1444.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(43444, v1446))) != 0) {
                // goto LABEL_425;
            }
            if (Object.class == 0) {
                // goto LABEL_441;
            }
            if (lookup == 0) {
                // goto LABEL_441;
            }
            v474 = Object.lookup();
            // goto LABEL_441;
            v529 = env;
            if (Class.class == 0) {
                // goto LABEL_525;
            }
            v530 = NativeSupport.raw(a1, 3, Class.class, 0);
            v529 = env;
            // label LABEL_525:
            v475 = NativeSupport.raw(a1);
            // goto LABEL_442;
            NativeSupport.raw(a1, v530, 2, v533);
            if (methodType == 0) {
                // goto LABEL_441;
            }
            v537 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_441;
            }
            // goto LABEL_441;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_441;
            }
            v539 = env;
            if (self.findStatic == 0) {
                v475 = NativeSupport.raw(a1);
                // goto LABEL_442;
            }
            v1416 = NativeSupport.raw(a1, "c");
            v474.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_441:
                v475 = NativeSupport.exceptionOccurred();
                // label LABEL_442:
                v138 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1326;
                }
                if ((NativeSupport.raw(a1, v475, Pl.class)) == 0) {
                    // goto LABEL_1327;
                }
                // goto LABEL_444;
            }
            if (Pl.class == 0) {
                // goto LABEL_1065;
            }
            v545 = env;
            v546 = NativeSupport.raw(a1, 3, Class.class, 0, v1416, v537);
            v545 = env;
            NativeSupport.raw(a1, v546, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_520;
            }
            v551 = env;
            if (Long.TYPE == 0) {
                v564 = NativeSupport.raw(a1);
                // goto LABEL_613;
            }
            v553 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v546[1] = v553;
            v546[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_520;
            }
            v556 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_520;
            }
            v545 = env;
            v558 = NativeSupport.raw(a1, 3, Object.class, 0, v546);
            v558[0] = v474;
            v558[1] = "\u00c2";
            v558[2] = v556;
            v1446 = InternalUtil.invokeMethodHandle();
            v1446 = InternalUtil.spreadOf();
            v668 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43444, v668);
            // label LABEL_425:
            v460 = env;
            if (Object.class == 0) {
                v89 = NativeSupport.raw(a1);
                v138 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1326;
                }
                if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                    // goto LABEL_1327;
                }
                // goto LABEL_444;
            }
            v461 = NativeSupport.raw(a1, 3, Object.class, 0);
            v461[0] = v89;
            v467 = Long.valueOf();
            v461[1] = v467;
            v468 = Long.valueOf();
            v461[2] = v468;
            v472 = InternalUtil.invokeSpread();
            if (v472 != 0) {
                Throw();
            } else {
                v663 = env;
                if (NullPointerException.class == 0) {
                    v475 = NativeSupport.raw(a1);
                    // goto LABEL_442;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_441;
            // label LABEL_520:
            v564 = NativeSupport.exceptionOccurred();
            // label LABEL_613:
            if ((v564 instanceof Pl) == 0) {
                // goto LABEL_1195;
            }
            // label LABEL_445:
            v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
            v1444.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(43445, v1446))) != 0) {
                // label LABEL_446:
                v478 = env;
                if (Object.class == 0) {
                    v527 = NativeSupport.raw(a1);
                    // goto LABEL_522;
                }
                v479 = NativeSupport.raw(a1, 3, Object.class, 0);
                v479[0] = v564;
                // label LABEL_495:
                v527 = NativeSupport.exceptionOccurred();
                // label LABEL_522:
                v138 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1326;
                }
                if ((NativeSupport.raw(a1, v527, Pl.class)) == 0) {
                    // goto LABEL_1327;
                }
                // goto LABEL_784;
                v485 = v481.method();
                v479[1] = v485;
                v486 = InternalUtil.class.method();
                v479[2] = v486;
                v490 = InternalUtil.invokeSpread();
                if (v490 != 0) {
                    Throw();
                } else {
                    v665 = env;
                    if (NullPointerException.class == 0) {
                        v493 = NativeSupport.raw(a1);
                        // goto LABEL_463;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_462;
                // goto LABEL_495;
                // label LABEL_462:
                v493 = NativeSupport.exceptionOccurred();
                // label LABEL_463:
                v138 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1326;
                }
                if ((NativeSupport.raw(a1, v493, Pl.class)) == 0) {
                    // goto LABEL_1327;
                }
                // goto LABEL_783;
            }
            if (Object.class == 0) {
                // goto LABEL_462;
            }
            if (lookup == 0) {
                // goto LABEL_462;
            }
            v492 = Object.lookup();
            // goto LABEL_462;
            v568 = env;
            if (Class.class == 0) {
                // goto LABEL_555;
            }
            v569 = NativeSupport.raw(a1, 3, Class.class, 0);
            v568 = env;
            // label LABEL_555:
            v493 = NativeSupport.raw(a1);
            // goto LABEL_463;
            NativeSupport.raw(a1, v569, 2, v572);
            if (methodType == 0) {
                // goto LABEL_462;
            }
            v576 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_462;
            }
            // goto LABEL_462;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_462;
            }
            v578 = env;
            if (self.findStatic == 0) {
                v493 = NativeSupport.raw(a1);
                // goto LABEL_463;
            }
            v1418 = NativeSupport.raw(a1, "c");
            v492.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_462;
            }
            v584 = env;
            v585 = NativeSupport.raw(a1, 3, Class.class, 0, v1418, v576);
            v584 = env;
            NativeSupport.raw(a1, v585, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_550;
            }
            v590 = env;
            if (Long.TYPE == 0) {
                v603 = NativeSupport.raw(a1);
                // goto LABEL_618;
            }
            v592 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v585[1] = v592;
            v585[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_550;
            }
            v595 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_550;
            }
            v584 = env;
            v597 = NativeSupport.raw(a1, 3, Object.class, 0, v585);
            v597[0] = v492;
            v597[1] = "\u00c2";
            v597[2] = v595;
            v1446 = InternalUtil.invokeMethodHandle();
            v1446 = InternalUtil.spreadOf();
            v671 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43445, v671);
            // goto LABEL_446;
            // label LABEL_550:
            v603 = NativeSupport.exceptionOccurred();
            // label LABEL_618:
            if ((v603 instanceof Pl) == 0) {
                // goto LABEL_1195;
            }
            // label LABEL_784:
            v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
            v1444.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(43452, v1446))) != 0) {
                // goto LABEL_785;
            }
            if (Object.class == 0) {
                // goto LABEL_801;
            }
            if (lookup == 0) {
                // goto LABEL_801;
            }
            v858 = Object.lookup();
            // goto LABEL_801;
            v910 = env;
            v911 = NativeSupport.raw(a1, 3, Class.class, 0);
            v910 = env;
            NativeSupport.raw(a1, v911, 0, MethodHandles.Lookup.class);
            v910 = env;
            NativeSupport.raw(a1, v911, 1, String.class);
            v910 = env;
            NativeSupport.raw(a1, v911, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_801;
            }
            v918 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_801;
            }
            // goto LABEL_801;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_801;
            }
            v920 = env;
            if (self.findStatic == 0) {
                v859 = NativeSupport.raw(a1);
                // goto LABEL_802;
            }
            v1426 = NativeSupport.raw(a1, "c");
            v858.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_801;
            }
            v926 = env;
            v927 = NativeSupport.raw(a1, 3, Class.class, 0, v1426, v918);
            v926 = env;
            NativeSupport.raw(a1, v927, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_876;
            }
            v932 = env;
            if (Long.TYPE == 0) {
                v945 = NativeSupport.raw(a1);
                // label LABEL_941:
                if ((v945 instanceof Pl) != 0) {
                    // goto LABEL_807;
                }
                // label LABEL_1195:
                v245 = env;
                // goto LABEL_1328;
            }
            v934 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v927[1] = v934;
            v927[2] = Long.TYPE;
            // label LABEL_876:
            // goto LABEL_941;
            v926 = env;
            v939 = NativeSupport.raw(a1, 3, Object.class, 0, v927);
            v939[0] = v858;
            v939[1] = "\u00c2";
            v939[2] = v937;
            v1446 = InternalUtil.invokeMethodHandle();
            v1446 = InternalUtil.spreadOf();
            v1005 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43452, v1005);
            // label LABEL_785:
            v844 = env;
            if (Object.class != 0) {
                v845 = NativeSupport.raw(a1, 3, Object.class, 0);
                v845[0] = v945;
                v851 = Long.valueOf();
                v845[1] = v851;
                if (NativeSupport.hasException()) {
                    // goto LABEL_801;
                }
                v852 = Long.valueOf();
                v845[2] = v852;
                if (NativeSupport.hasException()) {
                    // goto LABEL_801;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_801;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_801;
                }
                v856 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_801;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_801;
                }
                if (v856 != 0) {
                    Throw();
                    // label LABEL_801:
                    v859 = NativeSupport.exceptionOccurred();
                    // goto LABEL_802;
                }
                v1002 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_801;
                v859 = NativeSupport.raw(a1);
                // label LABEL_802:
                v138 = env;
                if ((NativeSupport.raw(a1, v859, Pl.class)) == 0) {
                    // goto LABEL_1327;
                }
                // goto LABEL_806;
                // goto LABEL_1326;
                v873 = NativeSupport.exceptionOccurred();
            } else {
                v873 = NativeSupport.raw(a1);
            }
            v138 = env;
            if ((NativeSupport.raw(a1, v873, Pl.class)) != 0) {
                // goto LABEL_807;
            }
            // label LABEL_1327:
            v245 = env;
            // goto LABEL_1328;
            // label LABEL_1326:
            NativeSupport.raw(a1);
            // goto LABEL_1327;
            // goto LABEL_876;
            v945 = NativeSupport.raw(a1);
            // goto LABEL_941;
            // goto LABEL_1065;
            v859 = NativeSupport.raw(a1);
            // goto LABEL_802;
            v603 = NativeSupport.raw(a1);
            // goto LABEL_618;
            // label LABEL_1065:
            NativeSupport.exceptionOccurred();
            // goto LABEL_1066;
            v564 = NativeSupport.raw(a1);
            // goto LABEL_613;
        }
        // label LABEL_643:
        v607 = NativeSupport.exceptionOccurred();
        // goto LABEL_644;
        v1443 = (int)(v686.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_640;
        }
        if (((int)v1443) == 0) {
            return false;
        }
        v1444.m256i_i64[0] = v20;
        if (((int)(NativeSupport.raw(43446, v1446))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_774;
            }
            if (lookup == 0) {
                // goto LABEL_774;
            }
            v693 = Object.lookup();
            // goto LABEL_774;
            v695 = env;
            if (Class.class == 0) {
                // goto LABEL_775;
            }
            v696 = NativeSupport.raw(a1, 3, Class.class, 0);
            v695 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_775;
            }
            NativeSupport.raw(a1, v696, 0, MethodHandles.Lookup.class);
            v695 = env;
            if (String.class == 0) {
                // goto LABEL_775;
            }
            NativeSupport.raw(a1, v696, 1, String.class);
            v695 = env;
            if (MethodType.class == 0) {
                // goto LABEL_775;
            }
            NativeSupport.raw(a1, v696, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_774;
            }
            v703 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_774;
            }
            // goto LABEL_774;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_774;
            }
            v705 = env;
            if (self.findStatic == 0) {
                // goto LABEL_878;
            }
            v1421 = NativeSupport.raw(a1, "c");
            v693.findStatic();
            // goto LABEL_774;
            v695 = env;
            if (Class.class == 0) {
                // goto LABEL_775;
            }
            v709 = NativeSupport.raw(a1, 2, Class.class, 0, v1421, v703);
            if (Long.class == 0) {
                // goto LABEL_774;
            }
            v713 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_851;
            }
            v715 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v709[0] = v715;
            v709[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_774;
            }
            v718 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_774;
            }
            v695 = env;
            if (Object.class == 0) {
                // goto LABEL_775;
            }
            v720 = NativeSupport.raw(a1, 3, Object.class, 0, v709);
            v720[0] = v693;
            v720[1] = "W";
            v720[2] = v718;
            if (InternalUtil.class == 0) {
                // goto LABEL_774;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_774;
            }
            v1446 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_774;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_774;
            }
            v1446 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_774;
            }
            v726 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43446, v726);
        }
        v728 = env;
        if (Object.class == 0) {
            // goto LABEL_879;
        }
        v729 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_780;
        }
        if (Long.class == 0) {
            // goto LABEL_780;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_780;
        }
        v735 = Long.valueOf();
        v729[0] = v735;
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        v736 = Long.valueOf();
        v729[1] = v736;
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_780;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_780;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_780;
        }
        v740 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        v1444.m256i_i64[0] = 0x8B9A6077EF17132;
        v1444.m256i_i64[1] = v20;
        if (((int)(NativeSupport.raw(43448, v1446))) != 0) {
            // goto LABEL_720;
        }
        if (Object.class == 0) {
            // goto LABEL_774;
        }
        if (lookup == 0) {
            // goto LABEL_774;
        }
        v742 = Object.lookup();
        // goto LABEL_774;
        v695 = env;
        if (Class.class == 0) {
            // goto LABEL_775;
        }
        v744 = NativeSupport.raw(a1, 3, Class.class, 0);
        v695 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_775;
        }
        NativeSupport.raw(a1, v744, 0, MethodHandles.Lookup.class);
        v695 = env;
        if (String.class == 0) {
            // goto LABEL_775;
        }
        NativeSupport.raw(a1, v744, 1, String.class);
        v695 = env;
        if (MethodType.class == 0) {
            // goto LABEL_775;
        }
        NativeSupport.raw(a1, v744, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_774;
        }
        v751 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        // goto LABEL_774;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_774;
        }
        v705 = env;
        if (self.findStatic == 0) {
            // label LABEL_878:
            v837 = NativeSupport.raw(a1);
            // label LABEL_776:
            v605 = env;
            if (Pl.class == 0) {
                // goto LABEL_1025;
            }
            if ((NativeSupport.raw(a1, v837, Pl.class)) == 0) {
                if ((v837 instanceof Pl) == 0) {
                    // goto LABEL_1335;
                }
                // goto LABEL_806;
            }
            // label LABEL_783:
            // goto LABEL_784;
        }
        v1423 = NativeSupport.raw(a1, "c");
        v742.findStatic();
        // goto LABEL_774;
        v695 = env;
        if (Class.class == 0) {
            // goto LABEL_775;
        }
        v756 = NativeSupport.raw(a1, 3, Class.class, 0, v1423, v751);
        v695 = env;
        if (Object.class == 0) {
            // goto LABEL_775;
        }
        NativeSupport.raw(a1, v756, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_774;
        }
        v713 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_851;
        }
        v762 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v756[1] = v762;
        v756[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_774;
        }
        v765 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        v695 = env;
        if (Object.class == 0) {
            // goto LABEL_775;
        }
        v767 = NativeSupport.raw(a1, 3, Object.class, 0, v756);
        v767[0] = v742;
        v767[1] = "Y";
        v767[2] = v765;
        if (InternalUtil.class == 0) {
            // goto LABEL_774;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_774;
        }
        v1446 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_774;
        }
        v1446 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        v773 = NewGlobalRef(v1446);
        v1446 = sub_46EF4360ED20(a1, 43448, v773);
        // label LABEL_720:
        v728 = env;
        if (Object.class == 0) {
            // goto LABEL_879;
        }
        v775 = NativeSupport.raw(a1, 3, Object.class, 0, v729);
        v775[0] = v837;
        if (Long.class == 0) {
            // goto LABEL_780;
        }
        if (Long.class == 0) {
            // goto LABEL_780;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_780;
        }
        v781 = Long.valueOf();
        v775[1] = v781;
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        v782 = Long.valueOf();
        v775[2] = v782;
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_780;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_780;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_780;
        }
        v786 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        v1444.m256i_i64[0] = 0x8A4401051C49652;
        v1444.m256i_i64[1] = v20;
        if (((int)(NativeSupport.raw(43450, v1446))) != 0) {
            // goto LABEL_761;
        }
        if (Object.class == 0) {
            // goto LABEL_774;
        }
        if (lookup == 0) {
            // goto LABEL_774;
        }
        v788 = Object.lookup();
        // goto LABEL_774;
        v695 = env;
        if (Class.class == 0) {
            // goto LABEL_775;
        }
        v790 = NativeSupport.raw(a1, 3, Class.class, 0);
        v695 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_775;
        }
        NativeSupport.raw(a1, v790, 0, MethodHandles.Lookup.class);
        v695 = env;
        if (String.class == 0) {
            // goto LABEL_775;
        }
        NativeSupport.raw(a1, v790, 1, String.class);
        v695 = env;
        if (MethodType.class == 0) {
            // goto LABEL_775;
        }
        NativeSupport.raw(a1, v790, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_774;
        }
        v797 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        // goto LABEL_774;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_774;
        }
        v705 = env;
        if (self.findStatic == 0) {
            // goto LABEL_878;
        }
        NativeSupport.raw(a1, "c");
        v788.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        if (Boolean.class == 0) {
            // goto LABEL_774;
        }
        v713 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_851:
            v837 = NativeSupport.raw(a1);
            // goto LABEL_776;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v695 = env;
        // label LABEL_775:
        v837 = NativeSupport.raw(a1);
        // goto LABEL_776;
        NativeSupport.raw(a1, v805, 0, v806);
        if (Long.class == 0) {
            // goto LABEL_774;
        }
        v713 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_851;
        }
        v811 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v805[1] = v811;
        v805[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_774;
        }
        v814 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        v695 = env;
        if (Object.class == 0) {
            // goto LABEL_775;
        }
        v816 = NativeSupport.raw(a1, 3, Object.class, 0, v805, v797);
        v816[0] = v788;
        v816[1] = "Y";
        v816[2] = v814;
        if (InternalUtil.class == 0) {
            // goto LABEL_774;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_774;
        }
        v1446 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_774;
        }
        v1446 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        v822 = NewGlobalRef(v1446);
        v1446 = sub_46EF4360ED20(a1, 43450, v822);
        // label LABEL_761:
        v728 = env;
        v824 = NativeSupport.raw(a1, 3, Object.class, 0, v775);
        v824[0] = v786;
        v830 = Long.valueOf();
        v824[1] = v830;
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        v831 = Long.valueOf();
        v824[2] = v831;
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        v835 = InternalUtil.invokeSpread();
        v1443 = (int)(v835.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_774;
        }
        if (((int)v1443) == 0) {
            return false;
        }
        v1444.m256i_i64[0] = v20;
        if (((int)(NativeSupport.raw(43455, v1446))) == 0) {
            v947 = Object.lookup();
            return false;
            v949 = new Class[3];
            v949[0] = MethodHandles.Lookup.class;
            v949[1] = String.class;
            v949[2] = MethodType.class;
            v956 = MethodType.methodType();
            return false;
            v947.findStatic();
            return false;
            v961 = new Class[2];
            v961[0] = Long.TYPE;
            v961[1] = Long.TYPE;
            v969 = MethodType.methodType();
            v971 = new Object[3];
            v971[0] = v947;
            v971[1] = "\u00c2";
            v971[2] = v969;
            v1446 = InternalUtil.invokeMethodHandle();
            v1446 = InternalUtil.spreadOf();
            v977 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43455, v977);
        }
        v979 = new Object[2];
        v984 = Long.valueOf();
        v979[0] = v984;
        v985 = Long.valueOf();
        v979[1] = v985;
        v989 = InternalUtil.invokeSpread();
        v1444.m256i_i64[0] = v20 ^ 0xA370BF14A32;
        v1444.m256i_i64[1] = v989;
        v1444.m256i_i32[4] = 2;
        v1444.m256i_i64[2] = new Object[v1444.m256i_u32[4]];
        if (v1444.m256i_i64[2] != 0) {
            *(v1444.m256i_u64[2]) = *(v1444.m256i_u64[1]);
            v992 = *(v1444.m256i_u64[2]);
            v1444.m256i_i64[1] = v1444.m256i_i64[3];
            v1444.m256i_i64[2] = v1444.m256i_i64[3];
            v1445 = 1;
            v1444.m256i_i64[3] = v1445;
            if (v1444.m256i_i64[1] == 0) {
                // label LABEL_949:
                v1011 = env;
                if (NullPointerException.class == 0) {
                    v1009 = NativeSupport.raw(a1);
                    // goto LABEL_998;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_951;
            }
            *((v992) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_932;
            }
            *(v1444.m256i_u64[1]) = *v1444.m256i_i8;
            v1444.m256i_i64[0] = v1444.m256i_i64[2];
            *(v1444.m256i_u64[2]) = *(v1444.m256i_u64[1]);
            v1444.m256i_i64[1] = v1444.m256i_i64[3];
            v996 = env;
            if (Long.valueOf == 0) {
                v1009 = NativeSupport.raw(a1);
                // label LABEL_998:
                v1065 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1212;
                }
                if ((NativeSupport.raw(a1, v1009, Pl.class)) == 0) {
                    v1085 = v1009 instanceof Pl;
                    // label LABEL_1046:
                    if (v1085 == 0) {
                        // goto LABEL_1335;
                    }
                    // label LABEL_1325:
                    // goto LABEL_1156;
                }
                // label LABEL_1000:
                v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
                v1444.m256i_i64[1] = v20;
                if (((int)(NativeSupport.raw(43457, v1446))) != 0) {
                    // goto LABEL_1199;
                }
                if (Object.class == 0) {
                    // goto LABEL_1315;
                }
                if (lookup == 0) {
                    // goto LABEL_1315;
                }
                v1068 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1015;
                }
                // goto LABEL_1315;
                v1070 = env;
                if (Class.class == 0) {
                    // goto LABEL_1312;
                }
                v1071 = NativeSupport.raw(a1, 3, Class.class, 0);
                v1070 = env;
                // label LABEL_1312:
                v1108 = NativeSupport.raw(a1);
                // goto LABEL_1322;
                NativeSupport.raw(a1, v1071, 2, v1074);
                if (methodType == 0) {
                    // goto LABEL_1315;
                }
                v1078 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1015;
                }
                // label LABEL_1315:
                v1108 = NativeSupport.exceptionOccurred();
                // goto LABEL_1322;
                v1080 = env;
                if (self.findStatic == 0) {
                    v1108 = NativeSupport.raw(a1);
                    // label LABEL_1322:
                    v138 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1326;
                    }
                    v1008 = NativeSupport.raw(a1, v1108, Pl.class);
                    // goto LABEL_1324;
                }
                v1430 = NativeSupport.raw(a1, "c");
                v1068.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_1015:
                    v89 = NativeSupport.exceptionOccurred();
                    v1084 = env;
                    v1085 = NativeSupport.raw(a1, v89, Pl.class);
                    // goto LABEL_1046;
                    // label LABEL_1334:
                    NativeSupport.raw(a1);
                    // goto LABEL_1335;
                }
                if (Pl.class == 0) {
                    // goto LABEL_1065;
                }
                v1112 = env;
                NativeSupport.raw(a1, v1113, 0, v1114);
                v1118 = env;
                if (Long.TYPE != 0) {
                    v1120 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1113[1] = v1120;
                    v1113[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_1062;
                    }
                    v1123 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1062;
                    }
                    v1125 = env;
                    v1126 = NativeSupport.raw(a1, 3, Object.class, 0, v1113);
                    v1126[0] = v1068;
                    v1126[1] = "\u00c2";
                    v1126[2] = v1123;
                    // label LABEL_1062:
                    v1132 = NativeSupport.exceptionOccurred();
                    // goto LABEL_1063;
                    v1285 = NewGlobalRef(v1446);
                    v1446 = sub_46EF4360ED20(a1, 43457, v1285);
                    // label LABEL_1199:
                    v1070 = env;
                    v1287 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v1287[0] = v1009;
                    v1293 = Long.valueOf();
                    v1287[1] = v1293;
                    v1294 = Long.valueOf();
                    v1287[2] = v1294;
                    v1298 = InternalUtil.invokeSpread();
                    if (v1298 != 0) {
                        Throw();
                    } else {
                        v1397 = env;
                        if (NullPointerException.class == 0) {
                            v1108 = NativeSupport.raw(a1);
                            // goto LABEL_1322;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_1315;
                    // goto LABEL_1312;
                    v1132 = NativeSupport.raw(a1);
                } else {
                    v1132 = NativeSupport.raw(a1);
                }
                // label LABEL_1063:
                if ((v1132 instanceof Pl) == 0) {
                    // goto LABEL_1316;
                }
                // label LABEL_1155:
                // label LABEL_1156:
                v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
                v1444.m256i_i64[1] = v20;
                if (((int)(NativeSupport.raw(43459, v1446))) == 0) {
                    v1241 = Object.lookup();
                    return false;
                    v1243 = new Class[3];
                    v1243[0] = MethodHandles.Lookup.class;
                    v1243[1] = String.class;
                    v1243[2] = MethodType.class;
                    v1250 = MethodType.methodType();
                    return false;
                    v1241.findStatic();
                    return false;
                    v1255 = new Class[3];
                    v1255[0] = Object.class;
                    v1255[1] = Long.TYPE;
                    v1255[2] = Long.TYPE;
                    v1264 = MethodType.methodType();
                    v1266 = new Object[3];
                    v1266[0] = v1241;
                    v1266[1] = "\u00c2";
                    v1266[2] = v1264;
                    v1446 = InternalUtil.invokeMethodHandle();
                    v1446 = InternalUtil.spreadOf();
                    v1272 = NewGlobalRef(v1446);
                    v1446 = sub_46EF4360ED20(a1, 43459, v1272);
                }
                v1274 = new Object[3];
                v1274[0] = v1132;
                v1279 = Long.valueOf();
                v1274[1] = v1279;
                v1280 = Long.valueOf();
                v1274[2] = v1280;
                v1284 = InternalUtil.invokeSpread();
                // goto LABEL_214;
                v1135 = NativeSupport.exceptionOccurred();
                if ((v1135 instanceof Pl) == 0) {
                    // goto LABEL_1195;
                }
                // goto LABEL_1155;
            }
            v1444.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v1444.m256i_u64[2]);
            if ((NativeSupport.hasException()) || (v1444.m256i_i32[6] = 0, , v1444.m256i_i64[2] = v1444.m256i_i64[3], v1444.m256i_i64[3] = v1444.m256i_i64[2], v1444.m256i_i64[1][0] = /*value unresolved*/ null, NativeSupport.hasException())) {
                // label LABEL_932:
                v605 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1025;
                }
                if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                    if ((v89 instanceof Pl) == 0) {
                        // goto LABEL_1335;
                    }
                    // goto LABEL_1325;
                }
                // goto LABEL_1000;
            }
            if (v1284 != 0) {
                v1443 = v1284.H(v1444);
                if (NativeSupport.hasException()) {
                    // goto LABEL_932;
                }
                if (((int)v1443) == 0) {
                    return false;
                }
                v1444.m256i_i64[0] = v20 ^ 0x64109FDA8CA6;
                v1444.m256i_i32[2] = 1;
                v1444.m256i_i64[1] = new Object[v1444.m256i_u32[2]];
                if (v1444.m256i_i64[1] == 0) {
                    return false;
                }
                *(v1444.m256i_u64[1]) = *v1444.m256i_i8;
                v1444.m256i_i64[0] = v1444.m256i_i64[2];
                *(v1444.m256i_u64[2]) = *(v1444.m256i_u64[1]);
                v1444.m256i_i64[1] = v1444.m256i_i64[3];
                v1444.m256i_i64[2] = Long.valueOf(v1444.m256i_u64[2]);
                v1444.m256i_i32[6] = 0;
                v1444.m256i_i64[2] = v1444.m256i_i64[3];
                v1444.m256i_i64[3] = v1444.m256i_i64[2];
                v1444.m256i_i64[1][0] = /*value unresolved*/ null;
                if (Pl.class == 0) {
                    // label LABEL_1309:
                    // label LABEL_218:
                    return false;
                    return false;
                }
                v1443 = Pl.class.u(v1444);
                v1444.m256i_i64[0] = v1443;
                if (v20 > 0xA71332B0FC97569) {
                    // goto LABEL_1103;
                }
                v1444.m256i_i64[1] = 0x8BA9F5B5C8F53A5;
                v1444.m256i_i64[2] = v20;
                if (((int)(NativeSupport.raw(43460, v1446))) != 0) {
                    // goto LABEL_1027;
                }
                if (Object.class == 0) {
                    // goto LABEL_1044;
                }
                if (lookup == 0) {
                    // goto LABEL_1044;
                }
                v1020 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_995;
                }
                // goto LABEL_1044;
                v1022 = env;
                if (Class.class == 0) {
                    // goto LABEL_1068;
                }
                v1023 = NativeSupport.raw(a1, 3, Class.class, 0);
                v1022 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1068;
                }
                NativeSupport.raw(a1, v1023, 0, MethodHandles.Lookup.class);
                v1022 = env;
                if (String.class == 0) {
                    // goto LABEL_1068;
                }
                NativeSupport.raw(a1, v1023, 1, String.class);
                v1022 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_1068;
                }
                NativeSupport.raw(a1, v1023, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_1044;
                }
                v1030 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_995;
                }
                // goto LABEL_1044;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1044;
                }
                v1032 = env;
                if (self.findStatic == 0) {
                    v1086 = NativeSupport.raw(a1);
                    // goto LABEL_1069;
                }
                NativeSupport.raw(a1, "c");
                v1020.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_995:
                    v1063 = NativeSupport.exceptionOccurred();
                    // goto LABEL_1021;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_1044;
                }
                v1038 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v1022 = env;
                if (Class.class == 0) {
                    // goto LABEL_1068;
                }
                v1040 = NativeSupport.raw(a1, 4, Class.class, 0);
                v1022 = env;
                if (Object.class == 0) {
                    // goto LABEL_1068;
                }
                NativeSupport.raw(a1, v1040, 0, Object.class);
                if (Double.class == 0) {
                    // goto LABEL_1044;
                }
                v1038 = env;
                v1045 = NativeSupport.raw(a1, Double.class, Double.TYPE);
                v1040[1] = v1045;
                v1049 = env;
                if (Long.TYPE != 0) {
                    v1051 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1040[2] = v1051;
                    v1040[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_995;
                    }
                    v1054 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_995;
                    }
                    v1056 = env;
                    v1057 = NativeSupport.raw(a1, 3, Object.class, 0, v1040, v1030);
                    v1057[0] = v1020;
                    v1057[1] = "\u00c2";
                    v1057[2] = v1054;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_995;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_995;
                    }
                    v1446 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_995;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_995;
                    }
                    v1446 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_995;
                    }
                    v1089 = NewGlobalRef(v1446);
                    v1446 = sub_46EF4360ED20(a1, 43460, v1089);
                    // label LABEL_1027:
                    v1022 = env;
                    v1091 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v1091[0] = v989;
                    if (Double.class == 0) {
                        // goto LABEL_1044;
                    }
                    if (Double.class == 0) {
                        // goto LABEL_1044;
                    }
                    if (Double.valueOf == 0) {
                        // goto LABEL_1044;
                    }
                    v1095 = Double.valueOf();
                    v1091[1] = v1095;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1044;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_1044;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_1044;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_1044;
                    }
                    v1101 = Long.valueOf();
                    v1091[2] = v1101;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1044;
                    }
                    v1102 = Long.valueOf();
                    v1091[3] = v1102;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1044;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1044;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_1044;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_1044;
                    }
                    v1106 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1044;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_1044;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_1044;
                    }
                    v1443 = (int)(v1106.booleanValue());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1044;
                    }
                    if (((int)v1443) == 0) {
                        return false;
                    }
                    v1444.m256i_i64[0] = v1443;
                    // label LABEL_1103:
                    v1444.m256i_i64[1] = 0x8BB3D3A487A7EB3;
                    v1444.m256i_i64[2] = v20;
                    if (((int)(NativeSupport.raw(43466, v1446))) != 0) {
                        // goto LABEL_1135;
                    }
                    v1178 = Object.lookup();
                    v1180 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1265;
                    }
                    v1181 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v1180 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1265;
                    }
                    NativeSupport.raw(a1, v1181, 0, MethodHandles.Lookup.class);
                    v1180 = env;
                    if (String.class == 0) {
                        // goto LABEL_1265;
                    }
                    NativeSupport.raw(a1, v1181, 1, String.class);
                    v1180 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_1265;
                    }
                    NativeSupport.raw(a1, v1181, 2, MethodType.class);
                    v1188 = MethodType.methodType();
                    v1190 = env;
                    if (self.findStatic == 0) {
                        v1238 = NativeSupport.raw(a1);
                        // goto LABEL_1266;
                    }
                    NativeSupport.raw(a1, "c");
                    v1178.findStatic();
                    v1196 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_1264;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v1180 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1265;
                    }
                    v1198 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v1180 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1265;
                    }
                    NativeSupport.raw(a1, v1198, 0, Object.class);
                    if (Double.class == 0) {
                        // goto LABEL_1152;
                    }
                    v1196 = env;
                    if (Double.TYPE == 0) {
                        // goto LABEL_1264;
                    }
                    v1203 = NativeSupport.raw(a1, Double.class, Double.TYPE);
                    v1198[1] = v1203;
                    if (Long.class == 0) {
                        // goto LABEL_1152;
                    }
                    v1196 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_1264:
                        v1238 = NativeSupport.raw(a1);
                        // goto LABEL_1266;
                    }
                    v1208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1198[2] = v1208;
                    v1198[3] = Long.TYPE;
                    v1211 = MethodType.methodType();
                    v1180 = env;
                    if (Object.class == 0) {
                        // goto LABEL_1265;
                    }
                    v1213 = NativeSupport.raw(a1, 3, Object.class, 0, v1198, v1188);
                    v1213[0] = v1178;
                    v1213[1] = "\u00c2";
                    v1213[2] = v1211;
                    v1446 = InternalUtil.invokeMethodHandle();
                    v1446 = InternalUtil.spreadOf();
                    v1219 = NewGlobalRef(v1446);
                    v1446 = sub_46EF4360ED20(a1, 43466, v1219);
                    // label LABEL_1135:
                    v1180 = env;
                    v1221 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v1221[0] = v989;
                    v1225 = Double.valueOf();
                    v1221[1] = v1225;
                    v1231 = Long.valueOf();
                    v1221[2] = v1231;
                    v1232 = Long.valueOf();
                    v1221[3] = v1232;
                    v1236 = InternalUtil.invokeSpread();
                    v1443 = (int)(v1236.booleanValue());
                    return false;
                    // goto LABEL_1152;
                    // label LABEL_1265:
                    v1238 = NativeSupport.raw(a1);
                    // goto LABEL_1266;
                    // label LABEL_1152:
                    v1238 = NativeSupport.exceptionOccurred();
                    // label LABEL_1266:
                    v1084 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1334;
                    }
                    if ((NativeSupport.raw(a1, v1238, Pl.class)) == 0) {
                        // goto LABEL_1335;
                    }
                    v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
                    v1444.m256i_i64[1] = v20;
                    if (((int)(NativeSupport.raw(43469, v1446))) != 0) {
                        // goto LABEL_1298;
                    }
                    v1353 = Object.lookup();
                    return false;
                    v1355 = new Class[3];
                    v1355[0] = MethodHandles.Lookup.class;
                    v1355[1] = String.class;
                    v1355[2] = MethodType.class;
                    v1362 = MethodType.methodType();
                    return false;
                    v1353.findStatic();
                    return false;
                    v1367 = new Class[3];
                    v1367[0] = Object.class;
                    v1367[1] = Long.TYPE;
                    v1367[2] = Long.TYPE;
                    v1376 = MethodType.methodType();
                    v1378 = new Object[3];
                    v1378[0] = v1353;
                    v1378[1] = "\u00c2";
                    v1378[2] = v1376;
                    v1446 = InternalUtil.invokeMethodHandle();
                    v1446 = InternalUtil.spreadOf();
                    v1334 = NewGlobalRef(v1446);
                    // goto LABEL_1297;
                    // label LABEL_1068:
                    v1086 = NativeSupport.raw(a1);
                    // label LABEL_1069:
                    v1065 = env;
                    if ((NativeSupport.raw(a1, v1086, Pl.class)) == 0) {
                        v1299 = v1086 instanceof Pl;
                        // label LABEL_1332:
                        if (v1299 == 0) {
                            // goto LABEL_1335;
                        }
                        // goto LABEL_1333;
                    }
                    // goto LABEL_1071;
                    // label LABEL_1212:
                    NativeSupport.raw(a1);
                    // goto LABEL_1216;
                    v1063 = NativeSupport.raw(a1);
                } else {
                    v1063 = NativeSupport.raw(a1);
                }
                // label LABEL_1021:
                v605 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1025;
                }
                if ((NativeSupport.raw(a1, v1063, Pl.class)) == 0) {
                    if ((v1063 instanceof Pl) == 0) {
                        // goto LABEL_1335;
                    }
                    // label LABEL_1333:
                    // label LABEL_1220:
                    v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
                    v1444.m256i_i64[1] = v20;
                    if (((int)(NativeSupport.raw(43465, v1446))) == 0) {
                        v1303 = Object.lookup();
                        return false;
                        v1305 = new Class[3];
                        v1305[0] = MethodHandles.Lookup.class;
                        v1305[1] = String.class;
                        v1305[2] = MethodType.class;
                        v1312 = MethodType.methodType();
                        return false;
                        v1303.findStatic();
                        return false;
                        v1317 = new Class[3];
                        v1317[0] = Object.class;
                        v1317[1] = Long.TYPE;
                        v1317[2] = Long.TYPE;
                        v1326 = MethodType.methodType();
                        v1328 = new Object[3];
                        v1328[0] = v1303;
                        v1328[1] = "\u00c2";
                        v1328[2] = v1326;
                        v1446 = InternalUtil.invokeMethodHandle();
                        v1446 = InternalUtil.spreadOf();
                        v1334 = NewGlobalRef(v1446);
                        // label LABEL_1297:
                        v1446 = sub_46EF4360ED20(a1, 43465, v1334);
                    }
                    // label LABEL_1298:
                    v1385 = new Object[3];
                    v1385[0] = v1063;
                    v1390 = Long.valueOf();
                    v1385[1] = v1390;
                    v1391 = Long.valueOf();
                    v1385[2] = v1391;
                    v1395 = InternalUtil.invokeSpread();
                    if (v1395 != 0) {
                        Throw();
                        return false;
                    }
                    // goto LABEL_1309;
                }
                // label LABEL_1071:
                v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
                v1444.m256i_i64[1] = v20;
                if (((int)(NativeSupport.raw(43463, v1446))) != 0) {
                    // goto LABEL_1250;
                }
                if (Object.class == 0) {
                    // goto LABEL_1320;
                }
                if (lookup == 0) {
                    // goto LABEL_1320;
                }
                v1139 = Object.lookup();
                // goto LABEL_1320;
                v1141 = env;
                if (Class.class == 0) {
                    // goto LABEL_1317;
                }
                v1142 = NativeSupport.raw(a1, 3, Class.class, 0);
                v1141 = env;
                // label LABEL_1317:
                v1300 = NativeSupport.raw(a1);
                // goto LABEL_1330;
                NativeSupport.raw(a1, v1142, 2, v1145);
                if (methodType == 0) {
                    // goto LABEL_1320;
                }
                v1149 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1320;
                }
                // goto LABEL_1320;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1320;
                }
                v1151 = env;
                if (self.findStatic == 0) {
                    v1300 = NativeSupport.raw(a1);
                    // label LABEL_1330:
                    v1084 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1334;
                    }
                    v1299 = NativeSupport.raw(a1, v1300, Pl.class);
                    // goto LABEL_1332;
                }
                v1432 = NativeSupport.raw(a1, "c");
                v1139.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_1320:
                    v1300 = NativeSupport.exceptionOccurred();
                    // goto LABEL_1330;
                }
                v1157 = env;
                v1158 = NativeSupport.raw(a1, 3, Class.class, 0, v1432, v1149);
                v1157 = env;
                NativeSupport.raw(a1, v1158, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_1099;
                }
                v1163 = env;
                if (Long.TYPE == 0) {
                    v1176 = NativeSupport.raw(a1);
                    // goto LABEL_1218;
                }
                v1165 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v1158[1] = v1165;
                v1158[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_1099;
                }
                v1168 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1099;
                }
                v1157 = env;
                v1170 = NativeSupport.raw(a1, 3, Object.class, 0, v1158);
                v1170[0] = v1139;
                v1170[1] = "\u00c2";
                v1170[2] = v1168;
                // label LABEL_1099:
                v1176 = NativeSupport.exceptionOccurred();
                // label LABEL_1218:
                if ((v1176 instanceof Pl) == 0) {
                    // label LABEL_1316:
                    Throw(v1176);
                    return false;
                }
                // goto LABEL_1220;
                v1337 = NewGlobalRef(v1446);
                v1446 = sub_46EF4360ED20(a1, 43463, v1337);
                // label LABEL_1250:
                v1141 = env;
                v1339 = NativeSupport.raw(a1, 3, Object.class, 0);
                v1339[0] = v1176;
                v1345 = Long.valueOf();
                v1339[1] = v1345;
                v1346 = Long.valueOf();
                v1339[2] = v1346;
                v1350 = InternalUtil.invokeSpread();
                if (v1350 != 0) {
                    Throw();
                } else {
                    v1399 = env;
                    if (NullPointerException.class == 0) {
                        v1300 = NativeSupport.raw(a1);
                        // goto LABEL_1330;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_1320;
                // goto LABEL_1317;
                v1176 = NativeSupport.raw(a1);
                // goto LABEL_1218;
                v89 = NativeSupport.exceptionOccurred();
                // label LABEL_1216:
                // goto LABEL_1335;
                // label LABEL_1044:
                v1086 = NativeSupport.exceptionOccurred();
                // goto LABEL_1069;
                v1086 = NativeSupport.raw(a1);
                // goto LABEL_1069;
            }
            // goto LABEL_949;
        }
        // label LABEL_951:
        v1009 = NativeSupport.exceptionOccurred();
        // goto LABEL_998;
        v89 = NativeSupport.exceptionOccurred();
        v690 = env;
        if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
            v1008 = v89 instanceof Pl;
            // label LABEL_1324:
            if (v1008 == 0) {
                // goto LABEL_1327;
            }
            // goto LABEL_1325;
        }
        // goto LABEL_1000;
        // label LABEL_947:
        NativeSupport.raw(a1);
        // label LABEL_1066:
        // goto LABEL_1327;
        // goto LABEL_780;
        // label LABEL_774:
        v837 = NativeSupport.exceptionOccurred();
        // goto LABEL_776;
        // label LABEL_780:
        v840 = NativeSupport.exceptionOccurred();
        // goto LABEL_781;
        // label LABEL_879:
        v840 = NativeSupport.raw(a1);
        // label LABEL_781:
        v690 = env;
        if (Pl.class == 0) {
            // goto LABEL_947;
        }
        if ((NativeSupport.raw(a1, v840, Pl.class)) != 0) {
            // goto LABEL_783;
        }
        if ((v840 instanceof Pl) == 0) {
            // goto LABEL_1327;
        }
        // label LABEL_806:
        // label LABEL_807:
        v1444.m256i_i64[0] = 0x8BCC4FE1D5ACF8C;
        v1444.m256i_i64[1] = v20;
        if (((int)(NativeSupport.raw(43454, v1446))) == 0) {
            v877 = Object.lookup();
            return false;
            v879 = new Class[3];
            v879[0] = MethodHandles.Lookup.class;
            v879[1] = String.class;
            v879[2] = MethodType.class;
            v886 = MethodType.methodType();
            return false;
            v877.findStatic();
            return false;
            v891 = new Class[3];
            v891[0] = Object.class;
            v891[1] = Long.TYPE;
            v891[2] = Long.TYPE;
            v900 = MethodType.methodType();
            v902 = new Object[3];
            v902[0] = v877;
            v902[1] = "\u00c2";
            v902[2] = v900;
            v1446 = InternalUtil.invokeMethodHandle();
            v1446 = InternalUtil.spreadOf();
            v908 = NewGlobalRef(v1446);
            v1446 = sub_46EF4360ED20(a1, 43454, v908);
        }
        v862 = new Object[3];
        v862[0] = v840;
        v867 = Long.valueOf();
        v862[1] = v867;
        v868 = Long.valueOf();
        v862[2] = v868;
        v872 = InternalUtil.invokeSpread();
        // goto LABEL_214;
    }

    // native EA: 0x46ef3a821c80  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean H(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetObjectField, ExceptionCheck, NewObjectArray, SetObjectArrayElement
        return false;
    }

    // native EA: 0x46ef3a83fb60  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private double u(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v28;
            long v33;
            long v34;
            long v38;
            long v41;
            long v46;
            long v47;
            long v51;
            long v57;
            long v62;
            long v63;
            long v67;
            long v74;
            long v76;
            long v79;
            long v85;
            long v88;
            long v94;
            long v97;
            long v99;
            long v105;
            long v107;
            long v109;
            long v112;
            long v117;
            long v123;
            long v126;
            long v134;
            long v136;
            long v140;
            long v142;
            long v144;
            long v147;
            long v152;
            long v161;
            long v164;
            long v172;
            long v174;
            long v178;
            long v181;
            long v183;
            long v190;
            long v199;
            long v208;
            long v210;
            long v216;
            long v225;
            long v226;

        if (arg0 == 0) {
            // label LABEL_61:
            // goto LABEL_64;
        }
        if (arg0.length <= 0) {
            // goto LABEL_64;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_64:
            return 0.0;
        }
        if (arg0[0] == 0) {
            // goto LABEL_61;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(43471, v225))) == 0) {
            v74 = Object.lookup();
            return 0.0;
            v76 = new Class[3];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v85 = MethodType.methodType();
            v226 = v74.findStatic();
            return 0.0;
            v88 = new Class[2];
            v94 = GetStaticObjectField(Long.class);
            v88[0] = v94;
            v88[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v74;
            v99[1] = "W";
            v99[2] = v97;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 43471, v105);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(43472, v225))) == 0) {
            v107 = Object.lookup();
            return 0.0;
            v109 = new Class[3];
            v112 = env;
            NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v117 = MethodType.methodType();
            v107.findStatic();
            return 0.0;
            v123 = new Class[3];
            v126 = env;
            NativeSupport.raw(a1, v123, 0, Object.class);
            v123[1] = Long.TYPE;
            v123[2] = Long.TYPE;
            v134 = MethodType.methodType();
            v136 = new Object[3];
            v136[0] = v107;
            v136[1] = "Y";
            v136[2] = v134;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v140 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 43472, v140);
        }
        v28 = new Object[3];
        v28[0] = v25;
        v33 = Long.valueOf();
        v28[1] = v33;
        v34 = Long.valueOf();
        v28[2] = v34;
        v38 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(43473, v225))) == 0) {
            v142 = Object.lookup();
            return 0.0;
            v144 = new Class[3];
            v147 = env;
            NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
            v144[1] = String.class;
            v144[2] = MethodType.class;
            v152 = MethodType.methodType();
            v142.findStatic();
            v161 = new Class[3];
            v164 = env;
            NativeSupport.raw(a1, v161, 0, Object.class);
            v161[1] = Long.TYPE;
            v161[2] = Long.TYPE;
            v172 = MethodType.methodType();
            v174 = new Object[3];
            v174[0] = v142;
            v174[1] = "Y";
            v174[2] = v172;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v178 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 43473, v178);
        }
        v41 = new Object[3];
        v41[0] = v38;
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        v51 = InternalUtil.invokeSpread();
        v51.floatValue();
        if (((int)(NativeSupport.raw(43475, v225))) == 0) {
            v181 = Object.lookup();
            return 0.0;
            v183 = new Class[3];
            v183[0] = MethodHandles.Lookup.class;
            v183[1] = String.class;
            v183[2] = MethodType.class;
            v190 = MethodType.methodType();
            return 0.0;
            v226 = v181.findStatic();
            v199 = new Class[3];
            v199[0] = Object.class;
            v199[1] = Long.TYPE;
            v199[2] = Long.TYPE;
            v208 = MethodType.methodType();
            v210 = new Object[3];
            v210[0] = v181;
            v210[1] = "Y";
            v210[2] = v208;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v216 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 43475, v216);
        }
        v57 = new Object[3];
        v57[0] = self.c;
        v62 = Long.valueOf();
        v57[1] = v62;
        v63 = Long.valueOf();
        v57[2] = v63;
        v67 = InternalUtil.invokeSpread();
        v67.doubleValue();
        sub_46EF4360F7D0(a1);
    }

    // native EA: 0x46ef3a842190  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean l(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v30;
            long v35;
            long v36;
            long v44;
            long v46;
            long v49;
            long v55;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v78;
            long v80;
            long v82;
            long v88;
            long v89;
            long v93;
            byte v95;
            long v97;
            long v98;
            long v100;
            long v102;
            long v108;
            long v109;
            long v110;
            long v113;
            long v114;
            long v115;
            long v117;
            byte v146;
            long v148;
            long v150;
            long v157;
            long v165;
            long v168;
            long v177;
            long v179;
            long v185;
            long v187;
            long v189;
            long v195;
            long v197;
            long v204;
            long v210;
            long v214;
            long v216;
            long v222;
            long v308;
            long v319;
            long v321;
            long v322;
            long v325;
            long v328;
            long v330;
            long v337;
            long v342;
            long v344;
            long v347;
            long v349;
            long v355;
            long v468;
            byte v470;
            long v491;
            long v492;
            long v493;
            long v494;

        if (arg0 == 0) {
            // goto LABEL_230;
        }
        if (arg0.length <= 0) {
            // goto LABEL_231;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_231;
        }
        if (arg0[0] == 0) {
            // label LABEL_230:
            // label LABEL_231:
            // goto LABEL_232;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(43478, v491))) == 0) {
            v44 = Object.lookup();
            return false;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v55 = MethodType.methodType();
            v492 = v44.findStatic();
            return false;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "\u00c2";
            v69[2] = v67;
            v491 = InternalUtil.invokeMethodHandle();
            v491 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 43478, v75);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (v25 != 0) {
            // goto LABEL_23;
        }
        if (self == 0) {
            v113 = env;
            if (NullPointerException.class == 0) {
                v115 = NativeSupport.raw(a1);
                v117 = env;
                if (Pl.class == 0) {
                    // goto LABEL_403;
                }
                if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                    v146 = v115 instanceof Pl;
                    // label LABEL_217:
                    if (v146 == 0) {
                        // goto LABEL_404;
                    }
                    // goto LABEL_218;
                }
                // goto LABEL_104;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
        }
        if (hQ.class == 0) {
            // goto LABEL_101;
        }
        v77 = env;
        if (self.E == 0) {
            // goto LABEL_186;
        }
        v78 = NativeSupport.raw(a1, self, self.E);
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (((int)(NativeSupport.raw(43479, v491))) != 0) {
            // goto LABEL_70;
        }
        if (Object.class == 0) {
            // goto LABEL_101;
        }
        if (lookup == 0) {
            // goto LABEL_101;
        }
        v187 = Object.lookup();
        // goto LABEL_101;
        v80 = env;
        if (Class.class == 0) {
            // goto LABEL_207;
        }
        v189 = NativeSupport.raw(a1, 3, Class.class, 0);
        v80 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_207;
        }
        NativeSupport.raw(a1, v189, 0, MethodHandles.Lookup.class);
        v80 = env;
        if (String.class == 0) {
            // goto LABEL_207;
        }
        NativeSupport.raw(a1, v189, 1, String.class);
        v80 = env;
        if (MethodType.class == 0) {
            // goto LABEL_207;
        }
        NativeSupport.raw(a1, v189, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_101;
        }
        v195 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        // goto LABEL_101;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_101;
        }
        v197 = env;
        NativeSupport.raw(a1, "c");
        v187.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (Boolean.class == 0) {
            // goto LABEL_101;
        }
        v77 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_186:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_102;
        }
        v493 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v80 = env;
        if (Class.class == 0) {
            // goto LABEL_207;
        }
        v204 = NativeSupport.raw(a1, 3, Class.class, 0);
        v80 = env;
        if (Object.class == 0) {
            // goto LABEL_207;
        }
        NativeSupport.raw(a1, v204, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_101:
            v114 = NativeSupport.exceptionOccurred();
            // goto LABEL_102;
        }
        v77 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_186;
        }
        v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v204[1] = v210;
        v204[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_101;
        }
        v214 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v80 = env;
        if (Object.class == 0) {
            // goto LABEL_207;
        }
        v216 = NativeSupport.raw(a1, 3, Object.class, 0, v204, v195);
        v216[0] = v187;
        v216[1] = "Y";
        v216[2] = v214;
        if (InternalUtil.class == 0) {
            // goto LABEL_101;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_101;
        }
        v491 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_101;
        }
        v491 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v222 = NewGlobalRef(v491);
        v491 = sub_46EF4360ED20(a1, 43479, v222);
        // label LABEL_70:
        v80 = env;
        if (Object.class == 0) {
            // label LABEL_207:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_102;
        }
        v82 = NativeSupport.raw(a1, 3, Object.class, 0);
        v82[0] = v78;
        if (Long.class == 0) {
            // goto LABEL_101;
        }
        if (Long.class == 0) {
            // goto LABEL_101;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_101;
        }
        v88 = Long.valueOf();
        v82[1] = v88;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        v89 = Long.valueOf();
        v82[2] = v89;
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_101;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_101;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_101;
        }
        v93 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (Boolean.class == 0) {
            // goto LABEL_101;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_101;
        }
        v95 = v93.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (v95 == 0) {
            return false;
        }
        if (self == 0) {
            v97 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_306;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_266;
            }
        }
        if (hQ.class == 0) {
            // label LABEL_266:
            v308 = NativeSupport.exceptionOccurred();
            // goto LABEL_307;
        }
        v97 = env;
        if (self.E == 0) {
            // label LABEL_306:
            v308 = NativeSupport.raw(a1);
            // goto LABEL_307;
        }
        v98 = NativeSupport.raw(a1, self, self.E);
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (((int)(NativeSupport.raw(43485, v491))) != 0) {
            // goto LABEL_89;
        }
        if (Object.class == 0) {
            // goto LABEL_266;
        }
        if (lookup == 0) {
            // goto LABEL_266;
        }
        v319 = Object.lookup();
        // goto LABEL_266;
        v321 = env;
        if (Class.class == 0) {
            // goto LABEL_406;
        }
        v322 = NativeSupport.raw(a1, 3, Class.class, 0);
        v321 = env;
        // label LABEL_406:
        v308 = NativeSupport.raw(a1);
        // goto LABEL_307;
        NativeSupport.raw(a1, v322, 2, v325);
        if (methodType == 0) {
            // goto LABEL_266;
        }
        v328 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        // goto LABEL_266;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_266;
        }
        v330 = env;
        if (self.findStatic == 0) {
            v308 = NativeSupport.raw(a1);
            // label LABEL_307:
            v117 = env;
            if ((NativeSupport.raw(a1, v308, Pl.class)) == 0) {
                if ((v308 instanceof Pl) != 0) {
                    // goto LABEL_357;
                }
                // goto LABEL_404;
            }
            // goto LABEL_309;
            // label LABEL_403:
            NativeSupport.raw(a1);
            // goto LABEL_404;
        }
        NativeSupport.raw(a1, "c");
        v493 = v319.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_266;
        }
        if (Boolean.class == 0) {
            // goto LABEL_266;
        }
        v97 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_306;
        }
        v494 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v100 = env;
        if (Class.class == 0) {
            // goto LABEL_399;
        }
        v337 = NativeSupport.raw(a1, 3, Class.class, 0);
        v100 = env;
        if (Object.class == 0) {
            // goto LABEL_399;
        }
        NativeSupport.raw(a1, v337, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_95:
            v110 = NativeSupport.exceptionOccurred();
            // goto LABEL_400;
        }
        v342 = env;
        v344 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v337[1] = v344;
        v337[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_95;
        }
        v347 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v100 = env;
        if (Object.class == 0) {
            // label LABEL_399:
            v110 = NativeSupport.raw(a1);
            // goto LABEL_400;
        }
        v349 = NativeSupport.raw(a1, 3, Object.class, 0, v337, v328);
        v349[0] = v319;
        v349[1] = "Y";
        v349[2] = v347;
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_95;
        }
        v491 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_95;
        }
        v491 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v355 = NewGlobalRef(v491);
        v491 = sub_46EF4360ED20(a1, 43485, v355);
        // label LABEL_89:
        v100 = env;
        if (Object.class == 0) {
            // goto LABEL_399;
        }
        v102 = NativeSupport.raw(a1, 3, Object.class, 0);
        v102[0] = v98;
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_95;
        }
        v108 = Long.valueOf();
        v102[1] = v108;
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v109 = Long.valueOf();
        v102[2] = v109;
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
        v468 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (Boolean.class == 0) {
            // goto LABEL_95;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_95;
        }
        v470 = v468.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (v470 == 0) {
            return false;
        }
        // label LABEL_23:
        if (((int)(NativeSupport.raw(43490, v491))) == 0) {
            v148 = Object.lookup();
            return false;
            v150 = new Class[3];
            v150[0] = MethodHandles.Lookup.class;
            v150[1] = String.class;
            v150[2] = MethodType.class;
            v157 = MethodType.methodType();
            return false;
            v148.findStatic();
            v165 = new Class[3];
            v168 = env;
            NativeSupport.raw(a1, v165, 0, Object.class);
            v165[1] = Long.TYPE;
            v165[2] = Long.TYPE;
            v177 = MethodType.methodType();
            v179 = new Object[3];
            v179[0] = v148;
            v179[1] = "Y";
            v179[2] = v177;
            v491 = InternalUtil.invokeMethodHandle();
            v491 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 43490, v185);
        }
        v30 = new Object[3];
        v30[0] = self.E;
        v35 = Long.valueOf();
        v30[1] = v35;
        v36 = Long.valueOf();
        v30[2] = v36;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3a8471a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void M(Object[] arg0) {
            byte v8;
            long v15;
            long v19;
            long v23;
            long v27;
            int v29;
            long v32;
            long v36;
            long v40;
            long v44;
            int v46;
            long v52;
            long v57;
            long v58;
            long v65;
            long v67;
            long v74;
            long v81;
            long v90;
            long v92;
            long v98;
            long v101;
            long v106;
            long v107;
            long v111;
            long v118;
            long v120;
            long v123;
            long v128;
            long v136;
            long v143;
            long v145;
            long v151;
            long v154;
            long v156;
            long v162;
            long v171;
            long v179;
            long v181;
            long v187;
            long v191;
            long v193;
            long v199;
            long v207;
            long v216;
            long v218;
            long v224;
            long v231;
            long v233;
            long v234;

        if (arg0 == 0) {
            // goto LABEL_111;
        }
        if (arg0.length <= 0) {
            // goto LABEL_111;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_111:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(43492, v231))) == 0) {
                v118 = Object.lookup();
                return;
                v120 = new Class[3];
                v123 = env;
                NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
                v120[1] = String.class;
                v120[2] = MethodType.class;
                v128 = MethodType.methodType();
                v234 = v118.findStatic();
                v136 = new Class[2];
                v136[0] = Integer.TYPE;
                v136[1] = Long.TYPE;
                v143 = MethodType.methodType();
                v145 = new Object[3];
                v145[0] = v118;
                v145[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v145[2] = v143;
                v231 = InternalUtil.invokeMethodHandle();
                v231 = InternalUtil.spreadOf();
                v151 = NewGlobalRef(v231);
                v231 = sub_46EF4360ED20(a1, 43492, v151);
            }
            v15 = new Object[2];
            v19 = Integer.valueOf();
            v15[0] = v19;
            v23 = Long.valueOf();
            v15[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v29 = v27.intValue();
            self.j = v29;
            if (((int)(NativeSupport.raw(43493, v231))) == 0) {
                v154 = Object.lookup();
                return;
                v156 = new Class[3];
                v156[0] = MethodHandles.Lookup.class;
                v156[1] = String.class;
                v156[2] = MethodType.class;
                v162 = MethodType.methodType();
                return;
                v154.findStatic();
                v171 = new Class[2];
                v171[0] = Integer.TYPE;
                v171[1] = Long.TYPE;
                v179 = MethodType.methodType();
                v181 = new Object[3];
                v181[0] = v154;
                v181[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v181[2] = v179;
                v231 = InternalUtil.invokeMethodHandle();
                v231 = InternalUtil.spreadOf();
                v187 = NewGlobalRef(v231);
                v231 = sub_46EF4360ED20(a1, 43493, v187);
            }
            v32 = new Object[2];
            v36 = Integer.valueOf();
            v32[0] = v36;
            v40 = Long.valueOf();
            v32[1] = v40;
            v44 = InternalUtil.invokeSpread();
            v46 = v44.intValue();
            self.X = v46;
            if (((int)(NativeSupport.raw(43495, v231))) == 0) {
                v191 = Object.lookup();
                return;
                v193 = new Class[3];
                v193[0] = MethodHandles.Lookup.class;
                v193[1] = String.class;
                v193[2] = MethodType.class;
                v199 = MethodType.methodType();
                return;
                v233 = v191.findStatic();
                v207 = new Class[3];
                v207[0] = Object.class;
                v207[1] = Long.TYPE;
                v207[2] = Long.TYPE;
                v216 = MethodType.methodType();
                v218 = new Object[3];
                v218[0] = v191;
                v218[1] = "Y";
                v218[2] = v216;
                v231 = InternalUtil.invokeMethodHandle();
                v231 = InternalUtil.spreadOf();
                v224 = NewGlobalRef(v231);
                v231 = sub_46EF4360ED20(a1, 43495, v224);
            }
            v52 = new Object[3];
            v52[0] = self.E;
            v57 = Long.valueOf();
            v52[1] = v57;
            v58 = Long.valueOf();
            v52[2] = v58;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(43497, v231))) == 0) {
                v65 = Object.lookup();
                return;
                v67 = new Class[3];
                v67[0] = MethodHandles.Lookup.class;
                v67[1] = String.class;
                v67[2] = MethodType.class;
                v74 = MethodType.methodType();
                return;
                v233 = v65.findStatic();
                v81 = new Class[3];
                v81[0] = Object.class;
                v81[1] = Long.TYPE;
                v81[2] = Long.TYPE;
                v90 = MethodType.methodType();
                v92 = new Object[3];
                v92[0] = v65;
                v92[1] = "Y";
                v92[2] = v90;
                v231 = InternalUtil.invokeMethodHandle();
                v231 = InternalUtil.spreadOf();
                v98 = NewGlobalRef(v231);
                v231 = sub_46EF4360ED20(a1, 43497, v98);
            }
            v101 = new Object[3];
            v101[0] = self.n;
            v106 = Long.valueOf();
            v101[1] = v106;
            v107 = Long.valueOf();
            v101[2] = v107;
            v111 = InternalUtil.invokeSpread();
            v111.booleanValue();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a849b60  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a849b70  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3a84a300  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5BE2;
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
        if (hQ.class == 0) {
            // goto LABEL_186;
        }
        if (hQ.g == 0) {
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
        if (hQ.g == 0) {
            // goto LABEL_183;
        }
        v129 = hQ.g.get(v9);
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
        if (hQ.class == 0) {
            // goto LABEL_23;
        }
        if (hQ.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (hQ.l == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, hQ.class, hQ.l);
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
        if (((int)(NativeSupport.raw(43500, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 43500, v84);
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
        if (((int)(NativeSupport.raw(43501, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 43501, v108);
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
                    v129 = NativeSupport.raw(a1, hQ.class, hQ.l);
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
                                    if (hQ.f == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= hQ.f.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(43503, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 43503, v112);
                                    }
                                    if (hQ.f[0] == 0) {
                                        break;
                                    }
                                    v129 = hQ.f[0].getBytes(v106);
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
                                    v129 = hQ.a(v129);
                                    if (hQ.g == 0) {
                                        break;
                                    }
                                    v129 = hQ.g.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(43502, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x510068002F0061);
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
                v30 = sub_46EF4360ED20(a1, 43502, v58);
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

    // native EA: 0x46ef3a84c000  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3a84c0d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = hQ.a(v67);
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

    // native EA: 0x46ef3a84cc10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hQ.class == 0) {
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
        if (hQ.class == 0) {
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
        if (((int)(NativeSupport.raw(43504, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 43504, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(43505, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 43505, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(43506, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 43506, v82);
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
            super.<init>(v89, hQ.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3a84ddc0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xE17;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hQ.r == 0) {
            // goto LABEL_206;
        }
        v158 = hQ.r.get(v9);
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
        if (hQ.q == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hQ.q.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hQ.q, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hQ.q, v40, 2);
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
        if (hQ.s == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hQ.s.get(v158);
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
            if (((int)(NativeSupport.raw(43507, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 43507, v119);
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
            if (((int)(NativeSupport.raw(43508, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 43508, v125);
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
                        if (((int)(NativeSupport.raw(43510, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x510068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 43510, v155);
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
            if (hQ.class == 0) {
                // goto LABEL_185;
            }
            if (hQ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hQ.s == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hQ.class, hQ.s);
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
        if (hQ.r == 0) {
            // goto LABEL_206;
        }
        v158 = hQ.r.putIfAbsent(v9);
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

    // native EA: 0x46ef3a8500a0  ((IJIIJ)I)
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

    // native EA: 0x46ef3a850170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hQ.b(v73);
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

    // native EA: 0x46ef3a850d70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hQ.class == 0) {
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
        if (((int)(NativeSupport.raw(43512, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 43512, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(43513, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 43513, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(43514, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 43514, v86);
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

    // native EA: 0x46ef3a851fe0  ((JJ)I)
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
        if (hQ.class == 0) {
            // goto LABEL_138;
        }
        if (hQ.v == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hQ.v == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hQ.v.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hQ.v[0] != 0) {
            // goto LABEL_7;
        }
        if (hQ.class == 0) {
            // goto LABEL_138;
        }
        if (hQ.u == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hQ.u == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hQ.u.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hQ.u[0] != 0) && ((hQ.u[0] instanceof String) != 0)) {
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
                    v62 = ((-2) + ((v5 >> 35) & 0x7F)) + ((((-2) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hQ.u[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hQ.u[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hQ.u[0].toCharArray();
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
                        if (hQ.class == 0) {
                            break;
                        }
                        if (hQ.v == 0) {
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
                        if (hQ.v == 0) {
                            // goto LABEL_135;
                        }
                        hQ.v[(int)v6] = v50;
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

    // native EA: 0x46ef3a852ea0  (()V)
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
            long v314;
            long v316;
            long v318;
            long v320;
            long v322;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v360;
            long v362;
            long v364;
            long v366;
            long v368;
            long v370;
            long v372;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            long v407;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;
            long v413;
            long v414;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            long v429;
            long v430;
            long v431;
            long v432;
            long v433;
            long v434;
            long v435;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            long v442;
            long v443;
            long v444;
            long v445;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v456;
            Object[] v570 = new Object[3];
            Object[] v573 = new Object[3];
            Object[] v575 = new Object[3];
            Object[] v577 = new Object[4];
            Object[] v579 = new Object[5];
            Object[] v582 = new Object[6];
            Object[] v585 = new Object[5];
            Object[] v587 = new Object[6];
            Object[] v589 = new Object[8];
            Object[] v592 = new Object[8];
            Object[] v615 = new Object[8];
            Object[] v618 = new Object[8];
            Object[] v641 = new Object[8];
            Object[] v644 = new Object[8];
            Object[] v647 = new Object[8];
            Object[] v650 = new Object[8];
            Object[] v653 = new Object[8];
            Object[] v666 = new Object[4];
            Object[] v667 = new Object[4];
            Object[] v668 = new Object[4];
            Object[] v669 = new Object[6];
            Object[] v670 = new Object[6];
            Object[] v671 = new Object[6];
            Object[] v672 = new Object[6];
            Object[] v673 = new Object[6];
            Object[] v674 = new Object[6];
            Object[] v675 = new Object[6];
            Object[] v676 = new Object[6];
            Object[] v677 = new Object[6];
            Object[] v678 = new Object[6];
            Object[] v679 = new Object[6];
            Object[] v680 = new Object[6];
            Object[] v681 = new Object[6];
            Object[] v682 = new Object[6];
            Object[] v683 = new Object[6];
            Object[] v684 = new Object[6];
            Object[] v685 = new Object[6];
            Object[] v686 = new Object[6];
            Object[] v687 = new Object[6];
            Object[] v688 = new Object[6];
            Object[] v689 = new Object[6];
            Object[] v690 = new Object[6];
            Object[] v691 = new Object[6];
            Object[] v692 = new Object[6];
            Object[] v693 = new Object[6];
            Object[] v694 = new Object[6];
            Object[] v695 = new Object[11];
            Object[] v697 = new Object[11];
            Object[] v699 = new Object[11];

        if (((int)(NativeSupport.raw(43516, v456))) != 0) {
            if (hQ.u != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x7C002900660032);
            v456 = v45.intern();
            v47 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(env, 43516, v47);
            if (hQ.u != 0) {
                // label LABEL_7:
                hQ.u[0] = v456;
                if (((int)(NativeSupport.raw(43517, v455))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x2C006200490039);
                    v455 = v49.intern();
                    v51 = NewGlobalRef(v455);
                    v455 = sub_46EF4360ED20(env, 43517, v51);
                }
                hQ.u[1] = v455;
                if (((int)(NativeSupport.raw(43518, v454))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x4F0005001F001F);
                    v454 = v52.intern();
                    v54 = NewGlobalRef(v454);
                    v454 = sub_46EF4360ED20(env, 43518, v54);
                }
                hQ.u[2] = v454;
                if (((int)(NativeSupport.raw(43519, v453))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x2400700029007E);
                    v453 = v55.intern();
                    v57 = NewGlobalRef(v453);
                    v453 = sub_46EF4360ED20(env, 43519, v57);
                }
                hQ.u[3] = v453;
                if (((int)(NativeSupport.raw(43520, v452))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x70001004E0055);
                    v452 = v58.intern();
                    v60 = NewGlobalRef(v452);
                    v452 = sub_46EF4360ED20(env, 43520, v60);
                }
                hQ.u[4] = v452;
                if (((int)(NativeSupport.raw(43521, v451))) != 0) {
                } else {
                    __rdtsc();
                    v61 = NativeSupport.newString(&0x4300540009006F);
                    v451 = v61.intern();
                    v63 = NewGlobalRef(v451);
                    v451 = sub_46EF4360ED20(env, 43521, v63);
                }
                hQ.u[5] = v451;
                if (((int)(NativeSupport.raw(43522, v450))) != 0) {
                } else {
                    __rdtsc();
                    v64 = NativeSupport.newString(&5570602);
                    v450 = v64.intern();
                    v66 = NewGlobalRef(v450);
                    v450 = sub_46EF4360ED20(env, 43522, v66);
                }
                hQ.u[6] = v450;
                if (((int)(NativeSupport.raw(43523, v449))) != 0) {
                } else {
                    __rdtsc();
                    v67 = NativeSupport.newString(&0x47007F00480068);
                    v449 = v67.intern();
                    v69 = NewGlobalRef(v449);
                    v449 = sub_46EF4360ED20(env, 43523, v69);
                }
                hQ.u[7] = v449;
                if (((int)(NativeSupport.raw(43524, v448))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v70 = NativeSupport.newString(stack);
                    v448 = v70.intern();
                    v72 = NewGlobalRef(v448);
                    v448 = sub_46EF4360ED20(env, 43524, v72);
                }
                hQ.u[8] = v448;
                hQ.u[9] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(43525, v447))) != 0) {
                    if (hQ.v != 0) {
                        // goto LABEL_41;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v73 = NativeSupport.newString(stack);
                    v447 = v73.intern();
                    v75 = NewGlobalRef(v447);
                    v447 = sub_46EF4360ED20(env, 43525, v75);
                    if (hQ.v != 0) {
                        // label LABEL_41:
                        hQ.v[9] = v447;
                        if (((int)(NativeSupport.raw(43526, v446))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0x5100050003000A);
                            v446 = v76.intern();
                            v78 = NewGlobalRef(v446);
                            v446 = sub_46EF4360ED20(env, 43526, v78);
                        }
                        hQ.u[10] = v446;
                        if (((int)(NativeSupport.raw(43527, v445))) != 0) {
                        } else {
                            __rdtsc();
                            v79 = NativeSupport.newString(&0x2500580042001C);
                            v445 = v79.intern();
                            v81 = NewGlobalRef(v445);
                            v445 = sub_46EF4360ED20(env, 43527, v81);
                        }
                        hQ.u[11] = v445;
                        hQ.u[12] = Double.TYPE;
                        if (((int)(NativeSupport.raw(43528, v444))) != 0) {
                            if (hQ.v != 0) {
                                // label LABEL_57:
                                hQ.v[12] = v444;
                                if (((int)(NativeSupport.raw(43529, v443))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x6500790064007A);
                                    v443 = v85.intern();
                                    v87 = NewGlobalRef(v443);
                                    v443 = sub_46EF4360ED20(env, 43529, v87);
                                }
                                hQ.u[13] = v443;
                                hQ.u[14] = Void.TYPE;
                                if (((int)(NativeSupport.raw(43530, v442))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v41 = NativeSupport.newString(stack);
                                    v442 = v41.intern();
                                    v43 = NewGlobalRef(v442);
                                    v442 = sub_46EF4360ED20(env, 43530, v43);
                                }
                                if (hQ.v != 0) {
                                    hQ.v[14] = v442;
                                    if (((int)(NativeSupport.raw(43531, v441))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x4700790073000F);
                                        v441 = v88.intern();
                                        v90 = NewGlobalRef(v441);
                                        v441 = sub_46EF4360ED20(env, 43531, v90);
                                    }
                                    hQ.u[15] = v441;
                                    if (((int)(NativeSupport.raw(43532, v440))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x68004D003B0039);
                                        v440 = v92.intern();
                                        v94 = NewGlobalRef(v440);
                                        v440 = sub_46EF4360ED20(env, 43532, v94);
                                    }
                                    hQ.u[16] = v440;
                                    if (((int)(NativeSupport.raw(43533, v439))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x15003A00380044);
                                        v439 = v96.intern();
                                        v98 = NewGlobalRef(v439);
                                        v439 = sub_46EF4360ED20(env, 43533, v98);
                                    }
                                    hQ.u[17] = v439;
                                    if (((int)(NativeSupport.raw(43534, v438))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x4A007500000031);
                                        v438 = v100.intern();
                                        v102 = NewGlobalRef(v438);
                                        v438 = sub_46EF4360ED20(env, 43534, v102);
                                    }
                                    hQ.u[18] = v438;
                                    if (((int)(NativeSupport.raw(43535, v437))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x2B000100200067);
                                        v437 = v104.intern();
                                        v106 = NewGlobalRef(v437);
                                        v437 = sub_46EF4360ED20(env, 43535, v106);
                                    }
                                    hQ.u[19] = v437;
                                    hQ.u[20] = Long.TYPE;
                                    if (((int)(NativeSupport.raw(43536, v436))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v115 = NativeSupport.newString(stack);
                                        v436 = v115.intern();
                                        v117 = NewGlobalRef(v436);
                                        v436 = sub_46EF4360ED20(env, 43536, v117);
                                    }
                                    if (hQ.v != 0) {
                                        hQ.v[20] = v436;
                                        if (((int)(NativeSupport.raw(43538, v435))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x40004E00290054);
                                            v435 = v119.intern();
                                            v121 = NewGlobalRef(v435);
                                            v435 = sub_46EF4360ED20(env, 43538, v121);
                                        }
                                        hQ.u[21] = v435;
                                        if (((int)(NativeSupport.raw(43539, v434))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&0x75004C006F0009);
                                            v434 = v123.intern();
                                            v125 = NewGlobalRef(v434);
                                            v434 = sub_46EF4360ED20(env, 43539, v125);
                                        }
                                        hQ.u[22] = v434;
                                        if (((int)(NativeSupport.raw(43540, v433))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x72001200730007);
                                            v433 = v127.intern();
                                            v129 = NewGlobalRef(v433);
                                            v433 = sub_46EF4360ED20(env, 43540, v129);
                                        }
                                        hQ.u[23] = v433;
                                        if (((int)(NativeSupport.raw(43541, v432))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&393339);
                                            v432 = v131.intern();
                                            v133 = NewGlobalRef(v432);
                                            v432 = sub_46EF4360ED20(env, 43541, v133);
                                        }
                                        hQ.u[24] = v432;
                                        if (((int)(NativeSupport.raw(43542, v431))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v431 = v135.intern();
                                            v137 = NewGlobalRef(v431);
                                            v431 = sub_46EF4360ED20(env, 43542, v137);
                                        }
                                        hQ.u[25] = v431;
                                        if (((int)(NativeSupport.raw(43543, v430))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x28005F00220052);
                                            v430 = v139.intern();
                                            v141 = NewGlobalRef(v430);
                                            v430 = sub_46EF4360ED20(env, 43543, v141);
                                        }
                                        hQ.u[26] = v430;
                                        if (((int)(NativeSupport.raw(43545, v429))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&0x400063005C005D);
                                            v429 = v143.intern();
                                            v145 = NewGlobalRef(v429);
                                            v429 = sub_46EF4360ED20(env, 43545, v145);
                                        }
                                        hQ.u[27] = v429;
                                        if (((int)(NativeSupport.raw(43546, v428))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v147 = NativeSupport.newString(&0x5300610021000B);
                                            v428 = v147.intern();
                                            v149 = NewGlobalRef(v428);
                                            v428 = sub_46EF4360ED20(env, 43546, v149);
                                        }
                                        hQ.u[28] = v428;
                                        hQ.u[29] = Float.TYPE;
                                        if (((int)(NativeSupport.raw(43547, v427))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v158 = NativeSupport.newString(stack);
                                            v427 = v158.intern();
                                            v160 = NewGlobalRef(v427);
                                            v427 = sub_46EF4360ED20(env, 43547, v160);
                                        }
                                        if (hQ.v != 0) {
                                            hQ.v[29] = v427;
                                            if (((int)(NativeSupport.raw(43549, v426))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v162 = NativeSupport.newString(&0xE0048001F0027);
                                                v426 = v162.intern();
                                                v164 = NewGlobalRef(v426);
                                                v426 = sub_46EF4360ED20(env, 43549, v164);
                                            }
                                            hQ.u[30] = v426;
                                            if (((int)(NativeSupport.raw(43550, v425))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v166 = NativeSupport.newString(&0x7800040037007C);
                                                v425 = v166.intern();
                                                v168 = NewGlobalRef(v425);
                                                v425 = sub_46EF4360ED20(env, 43550, v168);
                                            }
                                            hQ.u[31] = v425;
                                            if (((int)(NativeSupport.raw(43552, v424))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v170 = NativeSupport.newString(&0x4A004A0031002D);
                                                v424 = v170.intern();
                                                v172 = NewGlobalRef(v424);
                                                v424 = sub_46EF4360ED20(env, 43552, v172);
                                            }
                                            hQ.u[32] = v424;
                                            if (((int)(NativeSupport.raw(43553, v423))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v174 = NativeSupport.newString(&0x7E007900340012);
                                                v423 = v174.intern();
                                                v176 = NewGlobalRef(v423);
                                                v423 = sub_46EF4360ED20(env, 43553, v176);
                                            }
                                            hQ.u[33] = v423;
                                            if (((int)(NativeSupport.raw(43554, v422))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v178 = NativeSupport.newString(&0x430050004C0047);
                                                v422 = v178.intern();
                                                v180 = NewGlobalRef(v422);
                                                v422 = sub_46EF4360ED20(env, 43554, v180);
                                            }
                                            hQ.u[34] = v422;
                                            if (((int)(NativeSupport.raw(43555, v421))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v182 = NativeSupport.newString(&0x300008001A0019);
                                                v421 = v182.intern();
                                                v184 = NewGlobalRef(v421);
                                                v421 = sub_46EF4360ED20(env, 43555, v184);
                                            }
                                            hQ.u[35] = v421;
                                            if (((int)(NativeSupport.raw(43556, v420))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v186 = NativeSupport.newString(stack);
                                                v420 = v186.intern();
                                                v188 = NewGlobalRef(v420);
                                                v420 = sub_46EF4360ED20(env, 43556, v188);
                                            }
                                            hQ.u[36] = v420;
                                            if (((int)(NativeSupport.raw(43558, v419))) != 0) {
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
                                                v190 = NativeSupport.newString(&0x62001A0028005B);
                                                v419 = v190.intern();
                                                v192 = NewGlobalRef(v419);
                                                v419 = sub_46EF4360ED20(env, 43558, v192);
                                            }
                                            hQ.u[37] = v419;
                                            if (((int)(NativeSupport.raw(43559, v418))) != 0) {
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
                                                v194 = NativeSupport.newString(stack);
                                                v418 = v194.intern();
                                                v196 = NewGlobalRef(v418);
                                                v418 = sub_46EF4360ED20(env, 43559, v196);
                                            }
                                            hQ.u[38] = v418;
                                            if (((int)(NativeSupport.raw(43561, v417))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v198 = NativeSupport.newString(stack);
                                                v417 = v198.intern();
                                                v200 = NewGlobalRef(v417);
                                                v417 = sub_46EF4360ED20(env, 43561, v200);
                                            }
                                            hQ.u[39] = v417;
                                            if (((int)(NativeSupport.raw(43562, v416))) != 0) {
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
                                                v202 = NativeSupport.newString(stack);
                                                v416 = v202.intern();
                                                v204 = NewGlobalRef(v416);
                                                v416 = sub_46EF4360ED20(env, 43562, v204);
                                            }
                                            hQ.u[40] = v416;
                                            if (((int)(NativeSupport.raw(43564, v415))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v206 = NativeSupport.newString(stack);
                                                v415 = v206.intern();
                                                v208 = NewGlobalRef(v415);
                                                v415 = sub_46EF4360ED20(env, 43564, v208);
                                            }
                                            hQ.u[41] = v415;
                                            if (((int)(NativeSupport.raw(43565, v414))) != 0) {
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
                                                v210 = NativeSupport.newString(stack);
                                                v414 = v210.intern();
                                                v212 = NewGlobalRef(v414);
                                                v414 = sub_46EF4360ED20(env, 43565, v212);
                                            }
                                            hQ.u[42] = v414;
                                            if (((int)(NativeSupport.raw(43567, v413))) != 0) {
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
                                                v214 = NativeSupport.newString(stack);
                                                v413 = v214.intern();
                                                v216 = NewGlobalRef(v413);
                                                v413 = sub_46EF4360ED20(env, 43567, v216);
                                            }
                                            hQ.u[43] = v413;
                                            if (((int)(NativeSupport.raw(43569, v412))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v218 = NativeSupport.newString(stack);
                                                v412 = v218.intern();
                                                v220 = NewGlobalRef(v412);
                                                v412 = sub_46EF4360ED20(env, 43569, v220);
                                            }
                                            hQ.u[44] = v412;
                                            if (((int)(NativeSupport.raw(43570, v411))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v222 = NativeSupport.newString(stack);
                                                v411 = v222.intern();
                                                v224 = NewGlobalRef(v411);
                                                v411 = sub_46EF4360ED20(env, 43570, v224);
                                            }
                                            hQ.u[45] = v411;
                                            if (((int)(NativeSupport.raw(43571, v410))) != 0) {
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
                                                v226 = NativeSupport.newString(stack);
                                                v410 = v226.intern();
                                                v228 = NewGlobalRef(v410);
                                                v410 = sub_46EF4360ED20(env, 43571, v228);
                                            }
                                            hQ.u[46] = v410;
                                            if (((int)(NativeSupport.raw(43573, v409))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v230 = NativeSupport.newString(stack);
                                                v409 = v230.intern();
                                                v232 = NewGlobalRef(v409);
                                                v409 = sub_46EF4360ED20(env, 43573, v232);
                                            }
                                            hQ.u[47] = v409;
                                            if (((int)(NativeSupport.raw(43574, v408))) != 0) {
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
                                                v234 = NativeSupport.newString(stack);
                                                v408 = v234.intern();
                                                v236 = NewGlobalRef(v408);
                                                v408 = sub_46EF4360ED20(env, 43574, v236);
                                            }
                                            hQ.u[48] = v408;
                                            if (((int)(NativeSupport.raw(43575, v407))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v238 = NativeSupport.newString(stack);
                                                v407 = v238.intern();
                                                v240 = NewGlobalRef(v407);
                                                v407 = sub_46EF4360ED20(env, 43575, v240);
                                            }
                                            hQ.u[49] = v407;
                                            if (((int)(NativeSupport.raw(43576, v406))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v242 = NativeSupport.newString(stack);
                                                v406 = v242.intern();
                                                v244 = NewGlobalRef(v406);
                                                v406 = sub_46EF4360ED20(env, 43576, v244);
                                            }
                                            hQ.u[50] = v406;
                                            if (((int)(NativeSupport.raw(43577, v405))) != 0) {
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
                                                v246 = NativeSupport.newString(stack);
                                                v405 = v246.intern();
                                                v248 = NewGlobalRef(v405);
                                                v405 = sub_46EF4360ED20(env, 43577, v248);
                                            }
                                            hQ.u[51] = v405;
                                            if (((int)(NativeSupport.raw(43578, v404))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v250 = NativeSupport.newString(stack);
                                                v404 = v250.intern();
                                                v252 = NewGlobalRef(v404);
                                                v404 = sub_46EF4360ED20(env, 43578, v252);
                                            }
                                            hQ.u[52] = v404;
                                            if (((int)(NativeSupport.raw(43579, v403))) != 0) {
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
                                                v254 = NativeSupport.newString(stack);
                                                v403 = v254.intern();
                                                v256 = NewGlobalRef(v403);
                                                v403 = sub_46EF4360ED20(env, 43579, v256);
                                            }
                                            hQ.u[53] = v403;
                                            if (((int)(NativeSupport.raw(43580, v402))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v258 = NativeSupport.newString(stack);
                                                v402 = v258.intern();
                                                v260 = NewGlobalRef(v402);
                                                v402 = sub_46EF4360ED20(env, 43580, v260);
                                            }
                                            hQ.u[54] = v402;
                                            if (((int)(NativeSupport.raw(43581, v401))) != 0) {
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
                                                v262 = NativeSupport.newString(&0x66000F00020078);
                                                v401 = v262.intern();
                                                v264 = NewGlobalRef(v401);
                                                v401 = sub_46EF4360ED20(env, 43581, v264);
                                            }
                                            hQ.u[55] = v401;
                                            if (((int)(NativeSupport.raw(43582, v400))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v266 = NativeSupport.newString(stack);
                                                v400 = v266.intern();
                                                v268 = NewGlobalRef(v400);
                                                v400 = sub_46EF4360ED20(env, 43582, v268);
                                            }
                                            hQ.u[56] = v400;
                                            if (((int)(NativeSupport.raw(43583, v399))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v270 = NativeSupport.newString(stack);
                                                v399 = v270.intern();
                                                v272 = NewGlobalRef(v399);
                                                v399 = sub_46EF4360ED20(env, 43583, v272);
                                            }
                                            hQ.u[57] = v399;
                                            if (((int)(NativeSupport.raw(43585, v398))) != 0) {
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
                                                v274 = NativeSupport.newString(&0x1700020042005E);
                                                v398 = v274.intern();
                                                v276 = NewGlobalRef(v398);
                                                v398 = sub_46EF4360ED20(env, 43585, v276);
                                            }
                                            hQ.u[58] = v398;
                                            if (((int)(NativeSupport.raw(43587, v397))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v278 = NativeSupport.newString(stack);
                                                v397 = v278.intern();
                                                v280 = NewGlobalRef(v397);
                                                v397 = sub_46EF4360ED20(env, 43587, v280);
                                            }
                                            hQ.u[59] = v397;
                                            if (((int)(NativeSupport.raw(43588, v396))) != 0) {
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
                                                v282 = NativeSupport.newString(stack);
                                                v396 = v282.intern();
                                                v284 = NewGlobalRef(v396);
                                                v396 = sub_46EF4360ED20(env, 43588, v284);
                                            }
                                            hQ.u[60] = v396;
                                            if (((int)(NativeSupport.raw(43589, v395))) != 0) {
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
                                                v286 = NativeSupport.newString(stack);
                                                v395 = v286.intern();
                                                v288 = NewGlobalRef(v395);
                                                v395 = sub_46EF4360ED20(env, 43589, v288);
                                            }
                                            hQ.u[61] = v395;
                                            if (((int)(NativeSupport.raw(43590, v394))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v290 = NativeSupport.newString(stack);
                                                v394 = v290.intern();
                                                v292 = NewGlobalRef(v394);
                                                v394 = sub_46EF4360ED20(env, 43590, v292);
                                            }
                                            hQ.u[62] = v394;
                                            if (((int)(NativeSupport.raw(43591, v393))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v294 = NativeSupport.newString(stack);
                                                v393 = v294.intern();
                                                v296 = NewGlobalRef(v393);
                                                v393 = sub_46EF4360ED20(env, 43591, v296);
                                            }
                                            hQ.u[63] = v393;
                                            if (((int)(NativeSupport.raw(43592, v392))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v298 = NativeSupport.newString(stack);
                                                v392 = v298.intern();
                                                v300 = NewGlobalRef(v392);
                                                v392 = sub_46EF4360ED20(env, 43592, v300);
                                            }
                                            hQ.u[64] = v392;
                                            if (((int)(NativeSupport.raw(43593, v391))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v302 = NativeSupport.newString(stack);
                                                v391 = v302.intern();
                                                v304 = NewGlobalRef(v391);
                                                v391 = sub_46EF4360ED20(env, 43593, v304);
                                            }
                                            hQ.u[65] = v391;
                                            if (((int)(NativeSupport.raw(43594, v390))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v306 = NativeSupport.newString(stack);
                                                v390 = v306.intern();
                                                v308 = NewGlobalRef(v390);
                                                v390 = sub_46EF4360ED20(env, 43594, v308);
                                            }
                                            hQ.u[66] = v390;
                                            if (((int)(NativeSupport.raw(43595, v389))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v310 = NativeSupport.newString(stack);
                                                v389 = v310.intern();
                                                v312 = NewGlobalRef(v389);
                                                v389 = sub_46EF4360ED20(env, 43595, v312);
                                            }
                                            hQ.u[67] = v389;
                                            if (((int)(NativeSupport.raw(43596, v388))) != 0) {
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
                                                v314 = NativeSupport.newString(&0x5F00720003000A);
                                                v388 = v314.intern();
                                                v316 = NewGlobalRef(v388);
                                                v388 = sub_46EF4360ED20(env, 43596, v316);
                                            }
                                            hQ.u[68] = v388;
                                            if (((int)(NativeSupport.raw(43597, v387))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v318 = NativeSupport.newString(stack);
                                                v387 = v318.intern();
                                                v320 = NewGlobalRef(v387);
                                                v387 = sub_46EF4360ED20(env, 43597, v320);
                                            }
                                            hQ.u[69] = v387;
                                            if (((int)(NativeSupport.raw(43599, v386))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v322 = NativeSupport.newString(stack);
                                                v386 = v322.intern();
                                                v324 = NewGlobalRef(v386);
                                                v386 = sub_46EF4360ED20(env, 43599, v324);
                                            }
                                            hQ.u[70] = v386;
                                            if (((int)(NativeSupport.raw(43600, v385))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v326 = NativeSupport.newString(stack);
                                                v385 = v326.intern();
                                                v328 = NewGlobalRef(v385);
                                                v385 = sub_46EF4360ED20(env, 43600, v328);
                                            }
                                            hQ.u[71] = v385;
                                            if (((int)(NativeSupport.raw(43602, v384))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v330 = NativeSupport.newString(stack);
                                                v384 = v330.intern();
                                                v332 = NewGlobalRef(v384);
                                                v384 = sub_46EF4360ED20(env, 43602, v332);
                                            }
                                            hQ.u[72] = v384;
                                            if (((int)(NativeSupport.raw(43604, v383))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v334 = NativeSupport.newString(stack);
                                                v383 = v334.intern();
                                                v336 = NewGlobalRef(v383);
                                                v383 = sub_46EF4360ED20(env, 43604, v336);
                                            }
                                            hQ.u[73] = v383;
                                            if (((int)(NativeSupport.raw(43605, v382))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v338 = NativeSupport.newString(stack);
                                                v382 = v338.intern();
                                                v340 = NewGlobalRef(v382);
                                                v382 = sub_46EF4360ED20(env, 43605, v340);
                                            }
                                            hQ.u[74] = v382;
                                            if (((int)(NativeSupport.raw(43607, v381))) != 0) {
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
                                                v342 = NativeSupport.newString(&0x15000800250023);
                                                v381 = v342.intern();
                                                v344 = NewGlobalRef(v381);
                                                v381 = sub_46EF4360ED20(env, 43607, v344);
                                            }
                                            hQ.u[75] = v381;
                                            if (((int)(NativeSupport.raw(43608, v380))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v346 = NativeSupport.newString(stack);
                                                v380 = v346.intern();
                                                v348 = NewGlobalRef(v380);
                                                v380 = sub_46EF4360ED20(env, 43608, v348);
                                            }
                                            hQ.u[76] = v380;
                                            if (((int)(NativeSupport.raw(43609, v379))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v350 = NativeSupport.newString(stack);
                                                v379 = v350.intern();
                                                v352 = NewGlobalRef(v379);
                                                v379 = sub_46EF4360ED20(env, 43609, v352);
                                            }
                                            hQ.u[77] = v379;
                                            if (((int)(NativeSupport.raw(43610, v378))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v354 = NativeSupport.newString(stack);
                                                v378 = v354.intern();
                                                v356 = NewGlobalRef(v378);
                                                v378 = sub_46EF4360ED20(env, 43610, v356);
                                            }
                                            hQ.u[78] = v378;
                                            if (((int)(NativeSupport.raw(43611, v377))) != 0) {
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
                                                v358 = NativeSupport.newString(stack);
                                                v377 = v358.intern();
                                                v360 = NewGlobalRef(v377);
                                                v377 = sub_46EF4360ED20(env, 43611, v360);
                                            }
                                            hQ.u[79] = v377;
                                            if (((int)(NativeSupport.raw(43612, v376))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v362 = NativeSupport.newString(stack);
                                                v376 = v362.intern();
                                                v364 = NewGlobalRef(v376);
                                                v376 = sub_46EF4360ED20(env, 43612, v364);
                                            }
                                            hQ.u[80] = v376;
                                            if (((int)(NativeSupport.raw(43613, v375))) != 0) {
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
                                                v366 = NativeSupport.newString(stack);
                                                v375 = v366.intern();
                                                v368 = NewGlobalRef(v375);
                                                v375 = sub_46EF4360ED20(env, 43613, v368);
                                            }
                                            hQ.u[81] = v375;
                                            if (((int)(NativeSupport.raw(43614, v374))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v370 = NativeSupport.newString(stack);
                                                v374 = v370.intern();
                                                v372 = NewGlobalRef(v374);
                                                v374 = sub_46EF4360ED20(env, 43614, v372);
                                            }
                                            hQ.u[82] = v374;
                                            return;
                                        }
        }
        }
                                // label LABEL_263:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v82 = NativeSupport.newString(stack);
                            v444 = v82.intern();
                            v84 = NewGlobalRef(v444);
                            v444 = sub_46EF4360ED20(env, 43528, v84);
                            if (hQ.v != 0) {
                                // goto LABEL_57;
                            }
                        }
                        // goto LABEL_263;
                    }
                }
                // goto LABEL_263;
            }
        }
        // goto LABEL_263;
    }

    // native EA: 0x46ef3a85b7d0  ((JJ)Ljava/lang/Class;)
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

        v53 = hQ.a(arg0);
        v54 = v53;
        if (hQ.u == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hQ.u.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hQ.u[0] == 0) || (v15 = hQ.u[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hQ.u[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hQ.class == 0) {
            // goto LABEL_41;
        }
        if (hQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hQ.v == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hQ.class, hQ.v);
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
        if (hQ.class == 0) {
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
        if (hQ.class == 0) {
            // goto LABEL_41;
        }
        if (hQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hQ.class, hQ.u);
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

    // native EA: 0x46ef3a85bfb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3a85c430  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hQ.class == 0) {
            // goto LABEL_4;
        }
        if (hQ.a == 0) {
            // goto LABEL_4;
        }
        v30 = hQ.a(arg0);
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
                if (hQ.class == 0) {
                    // goto LABEL_4;
                }
                if (hQ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hQ.b(v30);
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

    // native EA: 0x46ef3a85c810  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hQ.class == 0) {
            // goto LABEL_4;
        }
        if (hQ.a == 0) {
            // goto LABEL_4;
        }
        v150 = hQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hQ.u == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hQ.u == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hQ.u.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hQ.u[0] != 0) {
            v16 = hQ.u[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hQ.v == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hQ.v == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hQ.v.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hQ.v[0] != 0) {
                        v150 = hQ.v[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hQ.v[0] != 0) {
                            v150 = hQ.v[0].substring(v151);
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
                            if (hQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hQ.b(v150);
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
                            if (hQ.v[0] != 0) {
                                v150 = hQ.v[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hQ.v[0] != 0) {
                                    v150 = hQ.v[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hQ.v[0] != 0) {
                                        v150 = hQ.v[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hQ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hQ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hQ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hQ.u == 0) {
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
                                                if (hQ.u == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hQ.u[(int)v151] = v124;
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
                                                        if (hQ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hQ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hQ.b(v150);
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
                                            if (hQ.v[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hQ.v[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(43584, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 43584, v94);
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
                                                if (((int)(NativeSupport.raw(43586, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 43586, v148);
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
                                            if (hQ.v[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hQ.v[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hQ.v[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hQ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hQ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hQ.b(&0x207DBB906DAB8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hQ.v[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hQ.class == 0) {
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
        v108 = hQ.u[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hQ.u[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hQ.u[0].getKey();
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

    // native EA: 0x46ef3a85e7f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3a85ef70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hQ.class == 0) {
            // goto LABEL_4;
        }
        if (hQ.a == 0) {
            // goto LABEL_4;
        }
        v37 = hQ.a(arg0);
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
                if (hQ.class == 0) {
                    // goto LABEL_4;
                }
                if (hQ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hQ.b(v37);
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

    // native EA: 0x46ef3a85f3d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hQ.class == 0) {
            // goto LABEL_4;
        }
        if (hQ.a == 0) {
            // goto LABEL_4;
        }
        v315 = hQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hQ.u == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hQ.u == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hQ.u.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hQ.u[0] == 0) || (v16 = hQ.u[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hQ.u[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hQ.u[0] != 0) {
                v315 = hQ.u[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.v == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.v == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.v.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].substring(v316);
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
        if (hQ.class == 0) {
            // goto LABEL_4;
        }
        if (hQ.b == 0) {
            // goto LABEL_4;
        }
        v315 = hQ.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.v[0].substring(v316);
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
                if (hQ.class == 0) {
                    // goto LABEL_4;
                }
                if (hQ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hQ.b(v315);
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
        if (hQ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hQ.a == 0) {
                // goto LABEL_4;
            }
            v315 = hQ.a(&AbstractMap.SimpleImmutableEntry.v[0]);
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
            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.v[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(43598, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 43598, v105);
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
            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.v[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hQ.b(&0x207DBB906DAB8);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.v[0].getInterfaces();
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
                            if (hQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hQ.b(v315);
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
                        if (hQ.u == 0) {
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
                        if (hQ.u == 0) {
                            // goto LABEL_289;
                        }
                        hQ.u[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(43601, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 43601, v172);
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
                        if (((int)(NativeSupport.raw(43603, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 43603, v197);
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
                        if (hQ.u[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hQ.u[0].getName();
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
                        if (hQ.u[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hQ.u[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.v[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.v[0][0];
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
                                if (((int)(NativeSupport.raw(43606, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 43606, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.v[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.v[0].toString();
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
                        if (hQ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hQ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hQ.b(&0x207DBB906DAB8);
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
            if (hQ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.u == 0) {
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
        if (Class.u == 0) {
            // goto LABEL_289;
        }
        Class.u[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3a8628f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 77)) > 0xA) || (, !(_bittest(&1041, (int)(v139 - 77))))) {
            if (((int)v139) != 186) {
                if (hQ.class == 0) {
                    // goto LABEL_19;
                }
                if (hQ.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hQ.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hQ.class, hQ.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hQ.u == 0) {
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
                v139 = NativeSupport.raw(a1, hQ.class, hQ.u);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hQ.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hQ.class, hQ.a, arg4);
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
                                    if (v139 == 194) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 89) {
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
        if (hQ.class == 0) {
            // goto LABEL_19;
        }
        if (hQ.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hQ.class, hQ.c, arg4);
        v20 = env;
        if (hQ.u == 0) {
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
        v139 = NativeSupport.raw(a1, hQ.class, hQ.u);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hQ.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hQ.class, hQ.a, arg4);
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
                            case 77:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 87:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 186:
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
        if (((int)(NativeSupport.raw(43615, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 43615, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(43616, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 43616, v111);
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
        if (((int)(NativeSupport.raw(43617, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 43617, v114);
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

    // native EA: 0x46ef3a864700  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hQ.a(arg0);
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

    // native EA: 0x46ef3a864d80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hQ.class == 0) {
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
        if (hQ.class == 0) {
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
        if (((int)(NativeSupport.raw(43618, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 43618, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(43619, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 43619, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(43620, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 43620, v79);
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
            super.<init>(v86, hQ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a865f30  (()V)
    // lift confidence: low
    private static void _4e769e2f1203907a2a96247622ef7198() {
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
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v147;
            int v148;
            int v149;
            long v155;
            int v156;
            long v166;
            long v171;
            long v173;
            long v174;
            long v176;
            long v190;
            long v191;
            long v193;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            int v229;
            int v231;
            long v233;
            int v234;
            long v236;
            int v237;
            long v239;
            int v240;
            long v242;
            int v243;
            int v245;
            int v249;
            long v250;
            int v251;
            long v252;
            int v253;
            long v254;
            int v255;
            long v256;
            int v257;
            long v258;
            int v259;
            long v260;
            int v261;
            long v262;
            int v263;
            long v264;
            int v265;
            int v274;
            long v278;
            long v285;
            long v287;
            long v289;
            long v290;
            long v292;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            int v316;
            int v320;
            long v329;
            long v336;
            long v337;
            long v338;
            long v339;
            long v343;
            long v344;
            long v346;
            long v347;
            long v348;
            long v361;
            int v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            int v434;
            int v437;
            Object[] v438 = new Object[2];
            Object[] v440 = new Object[2];
            Object[] v442 = new Object[2];
            Object[] v444 = new Object[4];
            Object[] v446 = new Object[4];
            Object[] v447 = new Object[8];
            Object[] v449 = new Object[6];
            Object[] v450 = new Object[117];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v336 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v336 == 0) {
            // goto LABEL_351;
        }
        v336 = v336.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.oA == 0) {
            // goto LABEL_4;
        }
        v336 = odd.oA(v336);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hQ.class == 0) {
            // goto LABEL_4;
        }
        if (hQ.b == 0) {
            // goto LABEL_4;
        }
        hQ.b = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 83;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v336 = new Object[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (hQ.u == 0) {
            // goto LABEL_4;
        }
        hQ.u = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 83;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v336 = new String[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (hQ.v == 0) {
            // goto LABEL_4;
        }
        hQ.v = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hQ.a == 0) {
            // goto LABEL_4;
        }
        hQ.a();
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
        v338.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v338);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hQ.class == 0) {
            // goto LABEL_4;
        }
        if (hQ.l == 0) {
            // goto LABEL_4;
        }
        hQ.l = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hQ.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hQ.b ^ 0x242A32616729;
        if (((int)(NativeSupport.raw(43621, v372))) != 0) {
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
            v372 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v372);
            v31 = sub_46EF4360ED20(env, 43621, v51);
        }
        v336 = Cipher.getInstance(v31);
        v337 = (int)(((int)(v336 >>> 32)) >>> 32);
        v337 = 2;
        if (((int)(NativeSupport.raw(43622, v371))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v371 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v371);
            v36 = sub_46EF4360ED20(env, 43622, v54);
        }
        v338.m256i_i64[0] = v36;
        v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
        v338.m256i_i32[2] = 8;
        v40 = new byte[8];
        v338.m256i_i64[1] = v40;
        if (v40 != 0) {
            v338.m256i_i64[2] = v40;
            v338.m256i_i32[6] = 0;
            v42 = HIBYTE(hQ.b);
            v339 = (int)(((int)(v42 >>> 32)) >>> 32);
            v348 = (byte)v42;
            v339 = (byte)v42;
            if ((v338.m256i_i32[6] >= v40.length) || (v338.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v338.m256i_i32[6] = 1;
                v339 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v58) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (0 >= 0xFF) {
                    v437 = *v338.m256i_i8;
                    *v338.m256i_i8 = v437;
                } else {
                    v56 = 0 + 1;
                }
                v338.m256i_i32[4] = ++v46;
                v338.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v338.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v65;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v336];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(43623, v370))) != 0) {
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
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v370 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v370);
                v74 = sub_46EF4360ED20(env, 43623, v77);
            }
            v336 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v361 = v336;
            while (1) {
                v344 = v56;
                v346 = 0;
                v83 = (-1) + 1;
                v337 = (-1) + 1;
                v84 = (int)(((int)(v337 >>> 32)) >>> 32);
                v338.m256i_i32[2] = 16;
                v84 = (16 + (-1)) + 1;
                v338.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.substring(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = -1;
                if (((int)(NativeSupport.raw(43624, v369))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v369 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v369);
                    v87 = sub_46EF4360ED20(env, 43624, v90);
                }
                v338.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.getBytes(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338.m256i_i64[0] = v337;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.doFinal(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (hQ.class == 0) {
                    // goto LABEL_4;
                }
                if (hQ.a == 0) {
                    // goto LABEL_4;
                }
                v337 = hQ.a(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v337 = v337.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v344) < 0xFF) {
                    v104 = v344 + 1;
        }
                v343 = 0;
                v338.m256i_i32[0] = v346;
                v338.m256i_i64[0] = v337;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v346] = v337;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v336 = 16 + v83;
                v337 = __PAIR64__((int)(v336 >>> 32), v361);
                if ((16 + v83) >= ((int)v361)) {
                    break;
                }
                v337 = 16 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.charAt(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v343) == 255) {
                } else {
                    v109 = v343 + 1;
                }
                v81 = v346 + 1;
            }
            if (hQ.class == 0) {
                // goto LABEL_4;
            }
            if (hQ.f == 0) {
                // goto LABEL_4;
            }
            hQ.f = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v116 = new ConcurrentHashMap();
            if (v116 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v116 == 0) {
                // goto LABEL_351;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hQ.class == 0) {
                // goto LABEL_4;
            }
            if (hQ.g == 0) {
                // goto LABEL_4;
            }
            hQ.g = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v123 = new HashMap();
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hQ.class == 0) {
                // goto LABEL_4;
            }
            if (hQ.s == 0) {
                // goto LABEL_4;
            }
            hQ.s = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(43625, v368))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v129 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v368 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v368);
                v128 = sub_46EF4360ED20(env, 43625, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v336 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = (int)(((int)(v336 >>> 32)) >>> 32);
            v337 = 2;
            if (((int)(NativeSupport.raw(43626, v367))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v367 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v367);
                v136 = sub_46EF4360ED20(env, 43626, v139);
            }
            v338.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v338.m256i_i32[2] = 8;
            v143 = new byte[8];
            v338.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v143;
            v338.m256i_i32[6] = 0;
            v339 = __PAIR64__((int)(v42 >>> 32), v348);
            if ((v338.m256i_i32[6] >= v143.length) || (v338.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v343 = 1;
                v338.m256i_i32[6] = 1;
                v155 = ((long)(v30 << 8)) >> 56;
                v339 = (int)(((int)(v155 >>> 32)) >>> 32);
                v339 = (byte)v155;
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v156 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v156) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (v343 >= 0xFF) {
                    v434 = *v338.m256i_i8;
                    *v338.m256i_i8 = v434;
                } else {
                    ++v149;
                }
                v148 = v343 + 1;
                v338.m256i_i32[4] = v343 + 1;
                v338.m256i_i32[6] = 8;
                v147 = 8 + 8;
            } while (v147 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v166 = new IvParameterSpec();
            v338.m256i_i64[1] = v166;
            if (v166 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v166;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 56;
            v171 = new long[56];
            if (v171 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(43627, v366))) != 0) {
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
                v174 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v366 = v174.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v176 = NewGlobalRef(v366);
                v173 = sub_46EF4360ED20(env, 43627, v176);
            }
            v336 = sub_46EF4360F510(env, v173);
            v337 = 0;
            v338.m256i_i32[0] = 8;
            // label LABEL_212:
            v347 = v336;
            v343 = 8;
            if (v173 == 0) {
                // goto LABEL_351;
            }
            v336 = v173.substring(v337);
            if (((int)(NativeSupport.raw(43628, v365))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v191 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v365 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v365);
                v190 = sub_46EF4360ED20(env, 43628, v193);
            }
            if (v336 != 0) {
                v336 = v336.getBytes(v190);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = 0;
                v338.m256i_i64[0] = v336;
                v338.m256i_i32[2] = 0;
                if (v336 != 0) {
                    if ((v338.m256i_i32[2] < v336.length) && (v338.m256i_i32[2] >= 0)) {
                        v197 = GetPrimitiveArrayCritical(v336, 0);
                        v338.m256i_i32[0] = *(v197 + v338.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v336, v197, 2);
                        v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                        v338.m256i_i64[1] = v336;
                        v338.m256i_i32[4] = 1;
                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                            v199 = GetPrimitiveArrayCritical(v336, 0);
                            v338.m256i_i32[2] = *(v199 + v338.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v336, v199, 2);
                            v338.m256i_i64[2] = 2;
                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                            v338.m256i_i64[1] = v336;
                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                v201 = GetPrimitiveArrayCritical(v336, 0);
                                v338.m256i_i32[2] = *(v201 + v338.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v336, v201, 2);
                                v338.m256i_i64[2] = 3;
                                v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                v338.m256i_i64[1] = v336;
                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                    v203 = GetPrimitiveArrayCritical(v336, 0);
                                    v338.m256i_i32[2] = *(v203 + v338.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v336, v203, 2);
                                    v338.m256i_i64[2] = 4;
                                    v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                    v338.m256i_i64[1] = v336;
                                    if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                        v205 = GetPrimitiveArrayCritical(v336, 0);
                                        v338.m256i_i32[2] = *(v205 + v338.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v336, v205, 2);
                                        v338.m256i_i64[2] = 5;
                                        v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                        v338.m256i_i64[1] = v336;
                                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                            v207 = GetPrimitiveArrayCritical(v336, 0);
                                            v338.m256i_i32[2] = *(v207 + v338.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v336, v207, 2);
                                            v338.m256i_i64[2] = 6;
                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                            v338.m256i_i64[1] = v336;
                                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                v209 = GetPrimitiveArrayCritical(v336, 0);
                                                v338.m256i_i32[2] = *(v209 + v338.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v336, v209, 2);
                                                v338.m256i_i64[2] = 7;
                                                v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                v338.m256i_i64[1] = v336;
                                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                    v211 = GetPrimitiveArrayCritical(v336, 0);
                                                    v338.m256i_i32[2] = *(v211 + v338.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v336, v211, 2);
                                                    v338.m256i_i64[0] = v338.m256i_u8[8];
                                                    v338.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                    v338.m256i_i64[0] = v338.m256i_i64[2];
                                                    v338.m256i_i32[2] = 8;
                                                    v213 = new byte[8];
                                                    v338.m256i_i64[1] = v213;
                                                    if (v213 != 0) {
                                                        v362 = 0 + 1;
                                                        while (1) {
                                                            v348 = v343;
                                                            v347 = v347;
                                                            v338.m256i_i64[2] = v213;
                                                            v338.m256i_i32[6] = 0;
                                                            v339 = (int)(SHIBYTE(v338.m256i_i64[1]));
                                                            if (v338.m256i_i32[6] >= v213.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v213, v338.m256i_u32[6], 1, v339, String.class);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v339 = (int)(SBYTE6(v338.m256i_i64[1]));
                                                            v229 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v229) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 2;
                                                            v339 = (int)(SBYTE5(v338.m256i_i64[1]));
                                                            v231 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v231) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 3;
                                                            v233 = (int)(v338.m256i_i64[1] >>> 32);
                                                            v233 = SBYTE4(v338.m256i_i64[1]);
                                                            v234 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v234) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v233);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 4;
                                                            v236 = v338.m256i_i64[1] >> 24;
                                                            v236 = SBYTE3(v338.m256i_i64[1]);
                                                            v237 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v237) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v236);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 5;
                                                            v239 = v338.m256i_i64[1] >> 16;
                                                            v239 = SBYTE2(v338.m256i_i64[1]);
                                                            v240 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v240) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v239);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 6;
                                                            v242 = v338.m256i_i64[1] >> 8;
                                                            v242 = SBYTE1(v338.m256i_i64[1]);
                                                            v243 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v243) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v242);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 7;
                                                            v339 = (int)(((int)(v338.m256i_i64[1] >>> 32)) >>> 32);
                                                            v339 = (byte)v338.m256i_i64[1];
                                                            v245 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v245) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v338.m256i_i64[1] = v338.m256i_i64[1].doFinal(v338.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v338.m256i_i32[4] = 0;
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v249 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[4] >= v249) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[2] = *(v250 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v250, 2);
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u32[2]) << 56;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v251 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v251) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v252 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v252, 2);
                                                            v338.m256i_i64[3] = 2;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 48;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v253 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v253) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v254 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v254, 2);
                                                            v338.m256i_i64[3] = 3;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 40;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v255 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v255) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v256 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v256, 2);
                                                            v338.m256i_i64[3] = 4;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 32;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v257 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v257) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v258 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v258, 2);
                                                            v338.m256i_i64[3] = 5;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i32[4] << 24);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v259 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v259) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v260 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v260, 2);
                                                            v338.m256i_i64[3] = 6;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16] << 16;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v261 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v261) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v262 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v262, 2);
                                                            v338.m256i_i64[3] = 7;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i16[8] << 8);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v263 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v263) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v264 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v264 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v264, 2);
                                                            v338.m256i_i64[3] = 255;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16];
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v265 = 0 + 1;
                                                            }
                                                            if (v338.m256i_i32[2] != 0) {
                                                                if (v171 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v337) >= v171.length) || (((int)v337) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v337, 1, v338.m256i_i64[0], Cipher.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) < ((int)v347)) {
                                                                    if (v265 == 255) {
                                                                    } else {
                                                                        v316 = v265 + 1;
                                                                    }
                                                                    v337 = v348;
                                                                    v320 = v348 + 8;
                                                                    v338.m256i_i32[0] = v348 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(43629, v364))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v285 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v364 = v285.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v287 = NewGlobalRef(v364);
                                                                    v278 = sub_46EF4360ED20(env, 43629, v287);
                                                                }
                                                                v336 = sub_46EF4360F510(env, v278);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v336 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v278) >= v336.length) || (((int)v278) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v278, 1, v338.m256i_i64[0], String.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) >= ((int)v347)) {
                                                                    hQ.q = v171;
                                                                    v329 = new ConcurrentHashMap();
                                                                    if (v329 != 0) {
                                                                        if (v329 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        hQ.r = v329;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v265 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v274;
                                                            }
                                                            // label LABEL_303:
                                                            v344 = 0;
                                                            v348 = v347;
                                                            v337 = v348;
                                                            v346 = v348 + 8;
                                                            v338.m256i_i32[0] = v348 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v173 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v173.substring(v337);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(43630, v363))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v290 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v363 = v290.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v292 = NewGlobalRef(v363);
                                                                v289 = sub_46EF4360ED20(env, 43630, v292);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v336.getBytes(v289);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v337 = v362;
                                                            v338.m256i_i64[0] = v336;
                                                            v338.m256i_i32[2] = 0;
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v338.m256i_i32[2] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v295 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[0] = *(v295 + v338.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v336, v295, 2);
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i32[4] = 1;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v297 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v297 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v297, 2);
                                                            v338.m256i_i64[2] = 2;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v299 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v299 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v299, 2);
                                                            v338.m256i_i64[2] = 3;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v301 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v301 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v301, 2);
                                                            v338.m256i_i64[2] = 4;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v303 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v303 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v303, 2);
                                                            v338.m256i_i64[2] = 5;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v305 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v305 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v305, 2);
                                                            v338.m256i_i64[2] = 6;
                                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v307 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v307 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v307, 2);
                                                            v338.m256i_i64[2] = 7;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                            v338.m256i_i64[1] = v336;
                                                            if ((v338.m256i_i32[4] >= v336.length) || (v338.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v309 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v309 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v309, 2);
                                                            *v338.m256i_i8 = v338.m256i_u8[8] | ((int)v338.m256i_u64[0]);
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            v338.m256i_i32[2] = 8;
                                                            v338.m256i_i64[1] = new byte[8];
                                                            ++v362;
                                                            if (v338.m256i_i64[1] == 0) {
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
                    // goto LABEL_339;
                }
            }
            // label LABEL_351:
            // label LABEL_352:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
