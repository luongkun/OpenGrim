package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hX  (readable: TriggerBot)
// module: Trigger Bot
public class hX extends xC implements zC {

    private bv n; // La/bv;
    private AL O; // La/AL;
    private bZ f; // La/bZ;
    private ri S; // La/ri;
    private ri G; // La/ri;
    private bJ o; // La/bJ;
    private bJ Z; // La/bJ;
    private bu M; // La/bu;
    private rR h; // La/rR;
    private rR p; // La/rR;
    private bu s; // La/bu;
    private rR q; // La/rR;
    private rR u; // La/rR;
    private rR l; // La/rR;
    private rR c; // La/rR;
    private rR R; // La/rR;
    private bZ d; // La/bZ;
    private ri D; // La/ri;
    private ri k; // La/ri;
    private ri U; // La/ri;
    private AQ I; // La/AQ;
    private Aw E; // La/Aw;
    private A3 N; // La/A3;
    private AQ w; // La/AQ;
    private bE a; // La/bE;
    private AQ v; // La/AQ;
    private zr A; // La/zr;
    private static long b; // J
    private static String g; // Ljava/lang/String;
    private static long[] j; // [J
    private static ConcurrentMap r; // Ljava/util/concurrent/ConcurrentMap;
    private static Map z; // Ljava/util/Map;
    private static Object[] F; // [Ljava/lang/Object;
    private static String[] J; // [Ljava/lang/String;

    public hX() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3aefec00  (()V)
    // lift confidence: high
    public void W() {
        if (self != 0) {
            super.W();
            self.A = 0;
        }
    }

    // native EA: 0x46ef3aefed90  ((La/Y5;)V)
    // lift confidence: low
    public void E(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, SetObjectField, ExceptionCheck, GetObjectField, ExceptionCheck, GetObjectField, ExceptionCheck, ExceptionCheck, NewObjectArray, CallStaticObjectMethodA, ExceptionCheck, SetObjectArrayElement
        return;
    }

    // native EA: 0x46ef3af11600  (()Z)
    // lift confidence: medium
    public boolean n() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v42;
            long v45;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(41642, v66))) == 0) {
            v25 = Object.lookup();
            return false;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            return false;
            v25.findStatic();
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v42[1] = Long.TYPE;
            v42[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v25;
            v56[1] = "\u00c8";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 41642, v62);
        }
        v11 = new Object[3];
        v11[0] = self.q;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.booleanValue();
    }

    // native EA: 0x46ef3af120a0  (()La/zr;)
    // lift confidence: high
    public zr N() {
            return self.A;
    }

    // native EA: 0x46ef3af121a0  (()La/dy;)
    // lift confidence: low
    public dy l() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v27;
            double v31;
            long v36;
            long v37;
            long v41;
            long v49;
            long v52;
            long v60;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v91;
            long v92;
            long v93;
            long v96;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v114;
            long v119;
            long v120;
            long v126;
            long v127;
            long v131;
            byte v132;
            long v134;
            long v135;
            long v137;
            long v140;
            long v144;
            long v146;
            long v151;
            long v152;
            long v157;
            long v159;
            long v162;
            long v163;
            long v165;
            long v167;
            long v172;
            long v173;
            long v177;
            long v178;
            long v181;
            long v183;
            long v190;
            long v195;
            long v204;
            long v206;
            long v212;
            byte v213;
            long v215;
            long v216;
            long v219;
            long v226;
            long v228;
            long v233;
            long v234;
            long v239;
            long v241;
            long v244;
            long v245;
            long v249;
            long v251;
            long v258;
            long v263;
            long v272;
            long v274;
            long v280;
            long v284;
            long v286;
            long v288;
            long v290;
            long v296;
            long v300;
            long v306;
            long v310;
            long v313;
            long v318;
            long v320;
            Object[] v321 = new Object[7];

        v8 = hX.b ^ 0x4FAA8FB02F8B;
        if (((int)(NativeSupport.raw(41647, v318))) == 0) {
            v49 = Object.lookup();
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v49.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v49;
            v79[1] = "\u00de";
            v79[2] = v77;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 41647, v85);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v320 = v20.intValue();
        if (v320 == 0) {
            // goto LABEL_86;
            v113 = env;
            if (NullPointerException.class == 0) {
                v114 = NativeSupport.raw(a1);
                // label LABEL_117:
                v96 = env;
                if (Pl.class == 0) {
                    // goto LABEL_133;
                }
                if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
                    v132 = v114 instanceof Pl;
                    // label LABEL_163:
                    if (v132 == 0) {
                        // goto LABEL_242;
                    }
                    // goto LABEL_165;
                }
                if (((int)(NativeSupport.raw(41649, v318))) != 0) {
                    // label LABEL_120:
                    v119 = env;
                    v120 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v120[0] = v114;
                    v126 = Long.valueOf();
                    v120[1] = v126;
                    v127 = Long.valueOf();
                    v120[2] = v127;
                    v131 = InternalUtil.invokeSpread();
                    if (v131 != 0) {
                        Throw();
                    } else {
                        v286 = env;
                        if (NullPointerException.class == 0) {
                            v135 = NativeSupport.raw(a1);
                            // goto LABEL_161;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_139;
                    // goto LABEL_160;
                }
                // label LABEL_139:
                v135 = NativeSupport.exceptionOccurred();
                // label LABEL_161:
                v165 = env;
                if (Pl.class == 0) {
                    // goto LABEL_241;
                }
                v132 = NativeSupport.raw(a1, v135, Pl.class);
                // goto LABEL_163;
                v119 = env;
                if (Class.class == 0) {
                    // goto LABEL_160;
                }
                v137 = NativeSupport.raw(a1, 3, Class.class, 0);
                v119 = env;
                // label LABEL_160:
                v135 = NativeSupport.raw(a1);
                // goto LABEL_161;
                NativeSupport.raw(a1, v137, 2, v140);
                if (methodType == 0) {
                    // goto LABEL_139;
                }
                v144 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_139;
                }
                // goto LABEL_139;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_139;
                }
                v146 = env;
                if (self.findStatic == 0) {
                    v135 = NativeSupport.raw(a1);
                    // goto LABEL_161;
                }
                v310 = NativeSupport.raw(a1, aBxes);
                v134.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_139;
                }
                if (Pl.class == 0) {
                    // label LABEL_287:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_134;
                }
                v151 = env;
                v152 = NativeSupport.raw(a1, 3, Class.class, 0, v310, v144);
                v151 = env;
                NativeSupport.raw(a1, v152, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_159;
                }
                v157 = env;
                if (Long.TYPE == 0) {
                    v163 = NativeSupport.raw(a1);
                    // goto LABEL_302;
                }
                v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v152[1] = v159;
                v152[2] = Long.TYPE;
                // label LABEL_159:
                // label LABEL_302:
                if ((v163 instanceof Pl) == 0) {
                    // goto LABEL_315;
                }
                // label LABEL_165:
                if (((int)(NativeSupport.raw(41651, v318))) == 0) {
                    v181 = Object.lookup();
                    return null;
                    v183 = new Class[3];
                    v183[0] = MethodHandles.Lookup.class;
                    v183[1] = String.class;
                    v183[2] = MethodType.class;
                    v190 = MethodType.methodType();
                    return null;
                    v181.findStatic();
                    return null;
                    v195 = new Class[3];
                    v195[0] = Object.class;
                    v195[1] = Long.TYPE;
                    v195[2] = Long.TYPE;
                    v204 = MethodType.methodType();
                    v206 = new Object[3];
                    v206[0] = v181;
                    v206[1] = "\u00de";
                    v206[2] = v204;
                    v318 = InternalUtil.invokeMethodHandle();
                    v318 = InternalUtil.spreadOf();
                    v212 = NewGlobalRef(v318);
                    v318 = sub_46EF4360ED20(a1, 41651, v212);
                }
                v167 = new Object[3];
                v167[0] = v163;
                // goto LABEL_168;
                v151 = env;
                v290 = NativeSupport.raw(a1, 3, Object.class, 0, v152);
                v290[0] = v134;
                v290[1] = "\u00de";
                v290[2] = v162;
                v318 = InternalUtil.invokeMethodHandle();
                v318 = InternalUtil.spreadOf();
                v296 = NewGlobalRef(v318);
                v318 = sub_46EF4360ED20(a1, 41649, v296);
                // goto LABEL_120;
                // goto LABEL_159;
                v163 = NativeSupport.raw(a1);
                // goto LABEL_302;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_86:
            if (v163.A == 0) {
                return null;
            }
            if (Object.class == 0) {
                // goto LABEL_97;
            }
            // goto LABEL_97;
            if (Long.class == 0) {
                // goto LABEL_97;
            }
            if (Long.class == 0) {
                // goto LABEL_97;
            }
            v91 = env;
            if (Long.valueOf != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_97;
                }
                v92 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hX.b ^ 0x4FCC59F7BDD[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_97;
                }
                if (hX.class == 0) {
                    // goto LABEL_97;
                }
                if (self.X == 0) {
                    // goto LABEL_97;
                }
                v320 = self.X(hX.b ^ 0x4FCC59F7BDD);
                if (((int)v320) == 0) {
                    return null;
                }
                // goto LABEL_18;
                // goto LABEL_97;
                v284 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_97:
                v93 = NativeSupport.exceptionOccurred();
                // goto LABEL_98;
                v93 = NativeSupport.raw(a1);
            } else {
                v93 = NativeSupport.raw(a1);
            }
            // label LABEL_98:
            v96 = env;
            if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                v213 = v93 instanceof Pl;
                // goto LABEL_235;
            }
            if (((int)(NativeSupport.raw(41653, v318))) != 0) {
                // label LABEL_101:
                v99 = env;
                v100 = NativeSupport.raw(a1, 3, Object.class, 0);
                v100[0] = v93;
                if (Long.class == 0) {
                    // goto LABEL_209;
                }
                if (Long.class == 0) {
                    // goto LABEL_209;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_209;
                }
                v106 = Long.valueOf();
                v100[1] = v106;
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                v107 = Long.valueOf();
                v100[2] = v107;
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_209;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_209;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_209;
                }
                v111 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                if (v111 != 0) {
                    Throw();
                    // label LABEL_209:
                    v216 = NativeSupport.exceptionOccurred();
                    // goto LABEL_233;
                }
                v288 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_209;
                v216 = NativeSupport.raw(a1);
                // label LABEL_233:
                v165 = env;
                v213 = NativeSupport.raw(a1, v216, Pl.class);
                // label LABEL_235:
                if (v213 != 0) {
                    // label LABEL_237:
                    if (((int)(NativeSupport.raw(41654, v318))) == 0) {
                        v249 = Object.lookup();
                        return null;
                        v251 = new Class[3];
                        v251[0] = MethodHandles.Lookup.class;
                        v251[1] = String.class;
                        v251[2] = MethodType.class;
                        v258 = MethodType.methodType();
                        return null;
                        v249.findStatic();
                        return null;
                        v263 = new Class[3];
                        v263[0] = Object.class;
                        v263[1] = Long.TYPE;
                        v263[2] = Long.TYPE;
                        v272 = MethodType.methodType();
                        v274 = new Object[3];
                        v274[0] = v249;
                        v274[1] = "\u00de";
                        v274[2] = v272;
                        v318 = InternalUtil.invokeMethodHandle();
                        v318 = InternalUtil.spreadOf();
                        v280 = NewGlobalRef(v318);
                        v318 = sub_46EF4360ED20(a1, 41654, v280);
                    }
                    v167 = new Object[3];
                    v167[0] = v216;
                    // label LABEL_168:
                    v172 = Long.valueOf();
                    v167[1] = v172;
                    v173 = Long.valueOf();
                    v167[2] = v173;
                    v177 = InternalUtil.invokeSpread();
                    if (v177 == 0) {
                        // goto LABEL_210;
                    }
                    v178 = env;
                    // label LABEL_243:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_242:
                v178 = env;
                // goto LABEL_243;
                // label LABEL_241:
                NativeSupport.raw(a1);
                // goto LABEL_242;
                // label LABEL_232:
                v216 = NativeSupport.raw(a1);
                // goto LABEL_233;
            }
            if (Object.class == 0) {
                // goto LABEL_209;
            }
            if (lookup == 0) {
                // goto LABEL_209;
            }
            v215 = Object.lookup();
            // goto LABEL_209;
            v99 = env;
            if (Class.class == 0) {
                // goto LABEL_232;
            }
            v219 = NativeSupport.raw(a1, 3, Class.class, 0);
            v99 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
            v99 = env;
            if (String.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v219, 1, String.class);
            v99 = env;
            if (MethodType.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v219, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_209;
            }
            v226 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            // goto LABEL_209;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            v228 = env;
            if (self.findStatic == 0) {
                v216 = NativeSupport.raw(a1);
                // goto LABEL_233;
            }
            v313 = NativeSupport.raw(a1, aBxes);
            v215.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            v233 = env;
            v234 = NativeSupport.raw(a1, 3, Class.class, 0, v313, v226);
            v233 = env;
            NativeSupport.raw(a1, v234, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_231:
                v245 = NativeSupport.exceptionOccurred();
                // goto LABEL_313;
            }
            v239 = env;
            if (Long.TYPE == 0) {
                v245 = NativeSupport.raw(a1);
                // goto LABEL_313;
            }
            v241 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v234[1] = v241;
            v234[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_231;
            }
            v244 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_231;
            }
            v233 = env;
            v300 = NativeSupport.raw(a1, 3, Object.class, 0, v234);
            v300[0] = v215;
            v300[1] = "\u00de";
            v300[2] = v244;
            v318 = InternalUtil.invokeMethodHandle();
            v318 = InternalUtil.spreadOf();
            v306 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 41653, v306);
            // goto LABEL_101;
            // goto LABEL_231;
            v245 = NativeSupport.raw(a1);
            // label LABEL_313:
            if ((v245 instanceof Pl) != 0) {
                // goto LABEL_237;
            }
            // label LABEL_315:
            v178 = env;
            // goto LABEL_243;
            // goto LABEL_287;
            // label LABEL_133:
            NativeSupport.raw(a1);
            // label LABEL_134:
            // goto LABEL_242;
            v114 = NativeSupport.exceptionOccurred();
            // goto LABEL_117;
        }
        // label LABEL_18:
        return null;
        v27 = Long.valueOf(hX.b ^ 0xE3D28962A2F);
        // [invalid target] hX.b ^ 0xE3D28962A2F[0] = /*value unresolved*/ null;
        if (v245 == 0) {
            // goto LABEL_210;
        }
        v320 = v245.N(hX.b ^ 0xE3D28962A2F);
        v31 = self.J();
        v36 = Long.valueOf(hX.b ^ 0x2BFAB23FA84E);
        // [invalid target] hX.b ^ 0x2BFAB23FA84E[0] = /*value unresolved*/ null;
        v37 = (int)v31;
        v41 = Float.valueOf(v37);
        if (((int)v31) != 0) {
        // [invalid target] (int)v31[0] = /*value unresolved*/ null;
            if (self.A != 0) {
                *((self.A) + 1)[0] = /*value unresolved*/ null;
                if (v320 != 0) {
                    v320 = v320.E(self.J(self.A));
                    v320 = Qh.w(v320);
                    return null;
                }
                // label LABEL_211:
                return null;
            }
        }
        // label LABEL_210:
        // goto LABEL_211;
    }

    // native EA: 0x46ef3af15c30  (()Z)
    // lift confidence: low
    public boolean O() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v28;
            long v29;
            long v30;
            long v31;
            long v33;
            long v36;
            long v37;
            long v43;
            long v44;
            long v48;
            long v50;
            long v52;
            long v59;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v87;
            long v91;
            long v92;
            long v98;
            long v99;
            long v103;
            long v105;
            long v106;
            long v108;
            long v111;
            long v115;
            long v117;
            long v122;
            long v123;
            long v128;
            long v130;
            long v133;
            long v134;
            long v136;
            long v138;
            long v143;
            long v144;
            long v148;
            long v152;
            long v154;
            long v161;
            long v166;
            long v175;
            long v177;
            long v183;
            long v187;
            long v188;
            long v190;
            long v197;
            long v199;
            long v204;
            long v205;
            long v210;
            long v212;
            long v215;
            long v216;
            long v219;
            long v221;
            long v228;
            long v233;
            long v242;
            long v244;
            long v255;
            long v256;
            long v257;
            long v259;
            long v262;
            long v264;
            long v269;
            long v270;
            long v274;
            long v276;
            long v278;
            long v285;
            long v290;
            long v299;
            long v301;
            long v307;
            long v315;
            long v316;
            long v320;
            long v325;
            long v328;
            long v330;
            long v332;
            long v334;
            long v340;
            long v344;
            long v350;
            long v353;
            long v356;
            long v362;
            long v363;
            Object[] v364 = new Object[7];

        v8 = hX.b ^ 0x34009A9823E4;
        if (((int)(NativeSupport.raw(41667, v362))) == 0) {
            v50 = Object.lookup();
            return false;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v50.findStatic();
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v50;
            v78[1] = "\u00de";
            v78[2] = v76;
            v362 = InternalUtil.invokeMethodHandle();
            v362 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v362);
            v362 = sub_46EF4360ED20(a1, 41667, v84);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v363 = v20.intValue();
        if (v363 == 0) {
            // label LABEL_232:
            if (Object.class == 0) {
                v31 = NativeSupport.exceptionOccurred();
                v262 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v31, Pl.class)) != 0) {
                        // label LABEL_248:
                        if (((int)(NativeSupport.raw(41674, v362))) == 0) {
                            v276 = Object.lookup();
                            return false;
                            v278 = new Class[3];
                            v278[0] = MethodHandles.Lookup.class;
                            v278[1] = String.class;
                            v278[2] = MethodType.class;
                            v285 = MethodType.methodType();
                            return false;
                            v276.findStatic();
                            return false;
                            v290 = new Class[3];
                            v290[0] = Object.class;
                            v290[1] = Long.TYPE;
                            v290[2] = Long.TYPE;
                            v299 = MethodType.methodType();
                            v301 = new Object[3];
                            v301[0] = v276;
                            v301[1] = "\u00de";
                            v301[2] = v299;
                            v362 = InternalUtil.invokeMethodHandle();
                            v362 = InternalUtil.spreadOf();
                            v307 = NewGlobalRef(v362);
                            v362 = sub_46EF4360ED20(a1, 41674, v307);
                        }
                        v264 = new Object[3];
                        v264[0] = v31;
                        v269 = Long.valueOf();
                        v264[1] = v269;
                        v270 = Long.valueOf();
                        v264[2] = v270;
                        v274 = InternalUtil.invokeSpread();
                        if (v274 != 0) {
                            // goto LABEL_331;
                        }
                        // goto LABEL_336;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v31);
                return false;
            }
            // goto LABEL_239;
            if (Long.class == 0) {
                // goto LABEL_239;
            }
            if (Long.class == 0) {
                // goto LABEL_239;
            }
            v255 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            v256 = NativeSupport.raw(a1, Long.class, Long.valueOf);
            0x917C269D44FF3F0F[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            if (hX.class == 0) {
                // goto LABEL_239;
            }
            if (self.N == 0) {
                // goto LABEL_239;
            }
            if (v274 == 0) {
                // goto LABEL_324;
            }
            v363 = v274.N(0x917C269D44FF3F0F);
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            if (self == 0) {
                v325 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_329:
                    v257 = NativeSupport.raw(a1);
                    // label LABEL_240:
                    v136 = env;
                    if ((NativeSupport.raw(a1, v257, Pl.class)) == 0) {
                        // goto LABEL_244;
                    }
                    // goto LABEL_248;
                    // goto LABEL_243;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
            }
            if (self.A == 0) {
                // goto LABEL_239;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            if (self.J == 0) {
                // goto LABEL_239;
            }
            if (self == 0) {
                // label LABEL_324:
                v325 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_239;
                // goto LABEL_329;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            if (Object.class == 0) {
                // goto LABEL_239;
            }
            // goto LABEL_239;
            if (Long.class == 0) {
                // goto LABEL_239;
            }
            if (Long.class == 0) {
                // goto LABEL_239;
            }
            v255 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            v315 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
        // [invalid target] hX.b ^ 0x2BFAB23FA84E[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            v316 = self.J();
            if (Float.class == 0) {
                // goto LABEL_239;
            }
            if (Float.class == 0) {
                // goto LABEL_239;
            }
            v255 = env;
            v320 = NativeSupport.raw(a1, Float.class, Float.valueOf, stack+4);
            if ((self.J()) == 0) {
                // goto LABEL_324;
            }
            self.J()[0] = /*value unresolved*/ null;
            if (self.A != 0) {
                *((self.A) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                if (hX.class == 0) {
                    // goto LABEL_239;
                }
                if (self.J == 0) {
                    // goto LABEL_239;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                if (CEp.class == 0) {
                    // goto LABEL_239;
                }
                if (self.e == 0) {
                    // goto LABEL_239;
                }
                if (v363 != 0) {
                    v363 = v363.e(self.J(self.A));
                    return false;
                    // goto LABEL_239;
                }
            }
            // goto LABEL_324;
            // label LABEL_239:
            v257 = NativeSupport.exceptionOccurred();
            // goto LABEL_240;
            v257 = NativeSupport.raw(a1);
            // goto LABEL_240;
        }
        // goto LABEL_19;
        v86 = env;
        if (NullPointerException.class == 0) {
            v87 = NativeSupport.raw(a1);
            // label LABEL_77:
            v33 = env;
            if (Pl.class == 0) {
                // goto LABEL_93;
            }
            if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                if ((v87 instanceof Pl) == 0) {
                    // goto LABEL_244;
                }
                // label LABEL_124:
                // goto LABEL_125;
            }
            if (((int)(NativeSupport.raw(41668, v362))) != 0) {
                // label LABEL_80:
                v91 = env;
                v92 = NativeSupport.raw(a1, 3, Object.class, 0);
                v92[0] = v87;
                v98 = Long.valueOf();
                v92[1] = v98;
                v99 = Long.valueOf();
                v92[2] = v99;
                v103 = InternalUtil.invokeSpread();
                if (v103 != 0) {
                    Throw();
                } else {
                    v330 = env;
                    if (NullPointerException.class == 0) {
                        v106 = NativeSupport.raw(a1);
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_100;
                // goto LABEL_121;
            }
            // label LABEL_100:
            v106 = NativeSupport.exceptionOccurred();
            // label LABEL_122:
            v136 = env;
            if (Pl.class == 0) {
                // goto LABEL_243;
            }
            if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
                // goto LABEL_244;
            }
            // goto LABEL_124;
            v91 = env;
            if (Class.class == 0) {
                // goto LABEL_121;
            }
            v108 = NativeSupport.raw(a1, 3, Class.class, 0);
            v91 = env;
            // label LABEL_121:
            v106 = NativeSupport.raw(a1);
            // goto LABEL_122;
            NativeSupport.raw(a1, v108, 2, v111);
            if (methodType == 0) {
                // goto LABEL_100;
            }
            v115 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            // goto LABEL_100;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_100;
            }
            v117 = env;
            if (self.findStatic == 0) {
                v106 = NativeSupport.raw(a1);
                // goto LABEL_122;
            }
            v353 = NativeSupport.raw(a1, aBxes);
            v105.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (Pl.class == 0) {
                // label LABEL_340:
                v31 = NativeSupport.exceptionOccurred();
                // goto LABEL_94;
            }
            v122 = env;
            v123 = NativeSupport.raw(a1, 3, Class.class, 0, v353, v115, MethodHandles.Lookup.class, v362);
            v122 = env;
            NativeSupport.raw(a1, v123, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_120;
            }
            v128 = env;
            if (Long.TYPE == 0) {
                v134 = NativeSupport.raw(a1);
                // goto LABEL_355;
            }
            v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v123[1] = v130;
            v123[2] = Long.TYPE;
            // label LABEL_120:
            // label LABEL_355:
            if ((v134 instanceof Pl) == 0) {
                // goto LABEL_368;
            }
            // label LABEL_125:
            if (((int)(NativeSupport.raw(41669, v362))) != 0) {
                // goto LABEL_126;
            }
            v152 = Object.lookup();
            return false;
            v154 = new Class[3];
            v154[0] = MethodHandles.Lookup.class;
            v154[1] = String.class;
            v154[2] = MethodType.class;
            v161 = MethodType.methodType();
            return false;
            v152.findStatic();
            return false;
            v166 = new Class[3];
            v166[0] = Object.class;
            v166[1] = Long.TYPE;
            v166[2] = Long.TYPE;
            v175 = MethodType.methodType();
            v177 = new Object[3];
            v177[0] = v152;
            v177[1] = "\u00de";
            v177[2] = v175;
            v362 = InternalUtil.invokeMethodHandle();
            v362 = InternalUtil.spreadOf();
            v183 = NewGlobalRef(v362);
            // goto LABEL_166;
            v122 = env;
            v334 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
            v334[0] = v105;
            v334[1] = "\u00de";
            v334[2] = v133;
            v362 = InternalUtil.invokeMethodHandle();
            v362 = InternalUtil.spreadOf();
            v340 = NewGlobalRef(v362);
            v362 = sub_46EF4360ED20(a1, 41668, v340);
            // goto LABEL_80;
            // goto LABEL_120;
            v134 = NativeSupport.raw(a1);
            // goto LABEL_355;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        if (v134.A == 0) {
            return false;
        }
        if (Object.class == 0) {
            // goto LABEL_30;
        }
        // goto LABEL_30;
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        if (Long.class == 0) {
            // goto LABEL_30;
        }
        v28 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_30;
            }
            v29 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hX.b ^ 0x4FCC59F7BDD[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_30;
            }
            if (hX.class == 0) {
                // goto LABEL_30;
            }
            if (self.X == 0) {
                // goto LABEL_30;
            }
            v363 = self.X(hX.b ^ 0x4FCC59F7BDD);
            if (((int)v363) == 0) {
                return false;
            }
            // goto LABEL_232;
            // goto LABEL_30;
            v328 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_30:
            v30 = NativeSupport.exceptionOccurred();
            // goto LABEL_31;
            v30 = NativeSupport.raw(a1);
        } else {
            v30 = NativeSupport.raw(a1);
        }
        // label LABEL_31:
        v33 = env;
        if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
            if ((v30 instanceof Pl) == 0) {
                // goto LABEL_244;
            }
            // goto LABEL_196;
        }
        if (((int)(NativeSupport.raw(41670, v362))) != 0) {
            // label LABEL_34:
            v36 = env;
            v37 = NativeSupport.raw(a1, 3, Object.class, 0);
            v37[0] = v30;
            if (Long.class == 0) {
                // goto LABEL_172;
            }
            if (Long.class == 0) {
                // goto LABEL_172;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_172;
            }
            v43 = Long.valueOf();
            v37[1] = v43;
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            v44 = Long.valueOf();
            v37[2] = v44;
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_172;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_172;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_172;
            }
            v48 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (v48 != 0) {
                Throw();
                // label LABEL_172:
                v188 = NativeSupport.exceptionOccurred();
                // goto LABEL_194;
            }
            v332 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_172;
            v188 = NativeSupport.raw(a1);
            // label LABEL_194:
            v136 = env;
            if ((NativeSupport.raw(a1, v188, Pl.class)) != 0) {
                // label LABEL_196:
                // label LABEL_197:
                if (((int)(NativeSupport.raw(41671, v362))) != 0) {
                    // label LABEL_126:
                    v138 = new Object[3];
                    v138[0] = v188;
                    v143 = Long.valueOf();
                    v138[1] = v143;
                    v144 = Long.valueOf();
                    v138[2] = v144;
                    v148 = InternalUtil.invokeSpread();
                    if (v148 != 0) {
                        // label LABEL_331:
                        v259 = env;
                        // goto LABEL_245;
                    }
                    // label LABEL_336:
                    return false;
                }
                v219 = Object.lookup();
                return false;
                v221 = new Class[3];
                v221[0] = MethodHandles.Lookup.class;
                v221[1] = String.class;
                v221[2] = MethodType.class;
                v228 = MethodType.methodType();
                return false;
                v219.findStatic();
                return false;
                v233 = new Class[3];
                v233[0] = Object.class;
                v233[1] = Long.TYPE;
                v233[2] = Long.TYPE;
                v242 = MethodType.methodType();
                v244 = new Object[3];
                v244[0] = v219;
                v244[1] = "\u00de";
                v244[2] = v242;
                v362 = InternalUtil.invokeMethodHandle();
                v362 = InternalUtil.spreadOf();
                v183 = NewGlobalRef(v362);
                // label LABEL_166:
                v362 = sub_46EF4360ED20(a1, 41671, v183);
                // goto LABEL_126;
            }
            // label LABEL_244:
            v259 = env;
            // label LABEL_245:
            NativeSupport.raw(a1, v188);
            return false;
            // label LABEL_243:
            NativeSupport.raw(a1);
            // goto LABEL_244;
            // label LABEL_193:
            v188 = NativeSupport.raw(a1);
            // goto LABEL_194;
        }
        if (Object.class == 0) {
            // goto LABEL_172;
        }
        if (lookup == 0) {
            // goto LABEL_172;
        }
        v187 = Object.lookup();
        // goto LABEL_172;
        v36 = env;
        if (Class.class == 0) {
            // goto LABEL_193;
        }
        v190 = NativeSupport.raw(a1, 3, Class.class, 0);
        v36 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, v190, 0, MethodHandles.Lookup.class);
        v36 = env;
        if (String.class == 0) {
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, v190, 1, String.class);
        v36 = env;
        if (MethodType.class == 0) {
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, v190, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_172;
        }
        v197 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        // goto LABEL_172;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_172;
        }
        v199 = env;
        if (self.findStatic == 0) {
            v188 = NativeSupport.raw(a1);
            // goto LABEL_194;
        }
        v356 = NativeSupport.raw(a1, aBxes);
        v187.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        v204 = env;
        v205 = NativeSupport.raw(a1, 3, Class.class, 0, v356, v197, MethodHandles.Lookup.class, v362);
        v204 = env;
        NativeSupport.raw(a1, v205, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_192:
            v216 = NativeSupport.exceptionOccurred();
            // goto LABEL_366;
        }
        v210 = env;
        if (Long.TYPE == 0) {
            v216 = NativeSupport.raw(a1);
            // goto LABEL_366;
        }
        v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v205[1] = v212;
        v205[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_192;
        }
        v215 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        v204 = env;
        v344 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
        v344[0] = v187;
        v344[1] = "\u00de";
        v344[2] = v215;
        v362 = InternalUtil.invokeMethodHandle();
        v362 = InternalUtil.spreadOf();
        v350 = NewGlobalRef(v362);
        v362 = sub_46EF4360ED20(a1, 41670, v350);
        // goto LABEL_34;
        // goto LABEL_192;
        v216 = NativeSupport.raw(a1);
        // label LABEL_366:
        if ((v216 instanceof Pl) != 0) {
            // goto LABEL_197;
        }
        // label LABEL_368:
        v259 = env;
        // goto LABEL_245;
        // goto LABEL_340;
        // label LABEL_93:
        NativeSupport.raw(a1);
        // label LABEL_94:
        // goto LABEL_244;
        v87 = NativeSupport.exceptionOccurred();
        // goto LABEL_77;
    }

    // native EA: 0x46ef3af19f60  (()F)
    // lift confidence: low
    public float J() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v39;
            long v45;
            long v46;
            long v49;
            byte v51;
            long v53;
            long v55;
            long v62;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v90;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v108;
            long v109;
            long v111;
            long v113;
            long v120;
            long v122;
            long v126;
            long v131;
            long v135;
            long v137;
            long v143;
            long v145;
            long v148;
            long v152;
            long v154;
            long v160;
            long v161;
            long v166;
            long v168;
            long v171;
            long v172;
            long v174;
            long v176;
            long v181;
            long v182;
            long v186;
            long v187;
            long v190;
            long v192;
            long v199;
            long v204;
            long v213;
            long v215;
            long v221;
            long v223;
            long v225;
            long v227;
            long v234;
            long v242;
            long v248;
            long v252;
            long v254;
            long v260;
            long v262;
            long v268;
            long v280;
            long v283;
            long v287;
            long v292;
            long v293;
            long v297;
            double v299;
            long v302;
            long v304;
            long v311;
            long v320;
            long v331;
            long v333;
            long v339;
            long v341;
            long v346;
            long v347;
            long v351;
            long v353;
            long v355;
            long v362;
            long v367;
            long v376;
            long v378;
            long v382;
            long v384;
            long v389;
            long v390;
            long v394;
            long v396;
            long v398;
            long v405;
            long v413;
            long v422;
            long v424;
            long v428;
            long v430;
            long v435;
            long v436;
            long v440;
            long v444;
            long v446;
            long v453;
            long v458;
            long v466;
            long v468;
            long v474;
            long v477;
            long v479;
            long v492;
            double v493;
            long v495;

        v493 = COERCE_DOUBLE(hX.b);
        v8 = v493 ^ 0x31F1EF17D0C4;
        v493 = 6.702467972870399e165;
        if (((int)(NativeSupport.raw(41679, v492))) == 0) {
            v53 = Object.lookup();
            return 0.0f;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v53.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "\u00de";
            v81[2] = v79;
            v492 = InternalUtil.invokeMethodHandle();
            v492 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v492);
            v492 = sub_46EF4360ED20(a1, 41679, v87);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v493 = v20.intValue();
        v22 = (int)v493;
        if (v22 == 0) {
            // goto LABEL_251;
        }
        if (self == 0.0) {
            v89 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_73:
                v90 = NativeSupport.exceptionOccurred();
                // goto LABEL_74;
            }
        }
        if (hX.class == 0) {
            // goto LABEL_73;
        }
        if (self.N == 0) {
            // goto LABEL_73;
        }
        v493 = COERCE_DOUBLE(COERCE_DOUBLE(self).N);
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (((int)(NativeSupport.raw(41681, v492))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            if (lookup == 0) {
                // goto LABEL_73;
            }
            v111 = Object.lookup();
            // goto LABEL_73;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v113 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v113, 0, MethodHandles.Lookup.class);
            v25 = env;
            if (String.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v113, 1, String.class);
            v25 = env;
            if (MethodType.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v113, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_73;
            }
            v120 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            // goto LABEL_73;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            v122 = env;
            if (self.findStatic == 0) {
                // goto LABEL_229;
            }
            v477 = NativeSupport.raw(a1, aBxes);
            v111.findStatic();
            // goto LABEL_73;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v126 = NativeSupport.raw(a1, 3, Class.class, 0, v477, v120, MethodHandles.Lookup.class, v492);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v126, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_73;
            }
            v89 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_227;
            }
            v131 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v126[1] = v131;
            v126[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v135 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_228;
            }
            v137 = NativeSupport.raw(a1, 3, Object.class, 0, v126);
            v137[0] = v111;
            v137[1] = "\u00c8";
            v137[2] = v135;
            if (InternalUtil.class == 0) {
                // goto LABEL_73;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_73;
            }
            v492 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_73;
            }
            v492 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v143 = NewGlobalRef(v492);
            v492 = sub_46EF4360ED20(a1, 41681, v143);
        }
        v25 = env;
        if (Object.class == 0) {
            // label LABEL_228:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_74;
        }
        v26 = NativeSupport.raw(a1, 3, Object.class, 0);
        v26[0] = COERCE_DOUBLE(v493);
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_73;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v33 = Long.valueOf();
        v26[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_73;
        }
        v37 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (((int)(NativeSupport.raw(41686, v492))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            if (lookup == 0) {
                // goto LABEL_73;
            }
            v225 = Object.lookup();
            // goto LABEL_73;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v227 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
            v25 = env;
            if (String.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v227, 1, String.class);
            v25 = env;
            if (MethodType.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v227, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_73;
            }
            v234 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            // goto LABEL_73;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            v122 = env;
            NativeSupport.raw(a1, aBxes);
            v225.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (Boolean.class == 0) {
                // goto LABEL_73;
            }
            v89 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_227;
            }
            v495 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_228;
            }
            v242 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, v242, 0, Object.class);
            v89 = env;
            v248 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v242[1] = v248;
            v242[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v252 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_228;
            }
            v254 = NativeSupport.raw(a1, 3, Object.class, 0, v242, v234);
            v254[0] = v225;
            v254[1] = "\u00c8";
            v254[2] = v252;
            if (InternalUtil.class == 0) {
                // goto LABEL_73;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_73;
            }
            v492 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_73;
            }
            v492 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v260 = NewGlobalRef(v492);
            v492 = sub_46EF4360ED20(a1, 41686, v260);
            // goto LABEL_35;
            // label LABEL_227:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_74;
            // goto LABEL_73;
            // label LABEL_229:
            v90 = NativeSupport.raw(a1);
            // label LABEL_74:
            v49 = env;
            if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                if ((v90 instanceof Pl) != 0) {
                    // label LABEL_149:
                    // label LABEL_150:
                    if (((int)(NativeSupport.raw(41691, v492))) == 0) {
                        v190 = Object.lookup();
                        return 0.0f;
                        v192 = new Class[3];
                        v192[0] = MethodHandles.Lookup.class;
                        v192[1] = String.class;
                        v192[2] = MethodType.class;
                        v199 = MethodType.methodType();
                        return 0.0f;
                        v190.findStatic();
                        return 0.0f;
                        v204 = new Class[3];
                        v204[0] = Object.class;
                        v204[1] = Long.TYPE;
                        v204[2] = Long.TYPE;
                        v213 = MethodType.methodType();
                        v215 = new Object[3];
                        v215[0] = v190;
                        v215[1] = "\u00de";
                        v215[2] = v213;
                        v492 = InternalUtil.invokeMethodHandle();
                        v492 = InternalUtil.spreadOf();
                        v221 = NewGlobalRef(v492);
                        v492 = sub_46EF4360ED20(a1, 41691, v221);
                    }
                    v176 = new Object[3];
                    v176[0] = COERCE_DOUBLE(v90);
                    v181 = Long.valueOf();
                    v176[1] = v181;
                    v182 = Long.valueOf();
                    v176[2] = v182;
                    v186 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v186 == 0.0) {
                        // goto LABEL_277;
                    }
                    v187 = env;
                    // label LABEL_192:
                    NativeSupport.raw(a1);
                    return 0.0f;
                }
                // label LABEL_191:
                v187 = env;
                // goto LABEL_192;
            }
            // label LABEL_76:
            if (((int)(NativeSupport.raw(41689, v492))) != 0) {
                // goto LABEL_77;
            }
            // label LABEL_97:
            v109 = NativeSupport.exceptionOccurred();
            // label LABEL_146:
            v174 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            v51 = NativeSupport.raw(a1, v109, Pl.class);
            // goto LABEL_148;
            v94 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v145 = NativeSupport.raw(a1, 3, Class.class, 0);
            v94 = env;
            // label LABEL_145:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_146;
            NativeSupport.raw(a1, v145, 2, v148);
            if (methodType == 0) {
                // goto LABEL_97;
            }
            v152 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            // goto LABEL_97;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_97;
            }
            v154 = env;
            if (self.findStatic == 0) {
                v109 = NativeSupport.raw(a1);
                // goto LABEL_146;
            }
            v479 = NativeSupport.raw(a1, aBxes);
            v108.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            v160 = env;
            v161 = NativeSupport.raw(a1, 3, Class.class, 0, v479, v152, MethodHandles.Lookup.class);
            v160 = env;
            NativeSupport.raw(a1, v161, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_144;
            }
            v166 = env;
            if (Long.TYPE == 0) {
                v172 = NativeSupport.raw(a1);
                // goto LABEL_239;
            }
            v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v161[1] = v168;
            v161[2] = Long.TYPE;
            // label LABEL_144:
            // label LABEL_239:
            if ((v172 instanceof Pl) == 0) {
                v187 = env;
                // goto LABEL_192;
            }
            // goto LABEL_150;
            v160 = env;
            v262 = NativeSupport.raw(a1, 3, Object.class, 0, v161);
            v262[0] = v108;
            v262[1] = "\u00de";
            v262[2] = v171;
            v492 = InternalUtil.invokeMethodHandle();
            v492 = InternalUtil.spreadOf();
            v268 = NewGlobalRef(v492);
            v492 = sub_46EF4360ED20(a1, 41689, v268);
            // label LABEL_77:
            v94 = env;
            v95 = NativeSupport.raw(a1, 3, Object.class, 0);
            v95[0] = COERCE_DOUBLE(v172);
            v101 = Long.valueOf();
            v95[1] = v101;
            v102 = Long.valueOf();
            v95[2] = v102;
            v106 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v106 == 0.0) {
                v223 = env;
                if (NullPointerException.class == 0) {
                    v109 = NativeSupport.raw(a1);
                    // goto LABEL_146;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            } else {
                Throw();
            }
            // goto LABEL_97;
            // goto LABEL_145;
            // goto LABEL_144;
            v172 = NativeSupport.raw(a1);
            // goto LABEL_239;
            NativeSupport.exceptionOccurred();
            // label LABEL_91:
            // goto LABEL_191;
            // label LABEL_90:
            NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        // label LABEL_35:
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_228;
        }
        v39 = NativeSupport.raw(a1, 3, Object.class, 0, v26);
        v39[0] = COERCE_DOUBLE(v106);
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_73;
        }
        v45 = Long.valueOf();
        v39[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        v46 = Long.valueOf();
        v39[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        // label LABEL_41:
        v109 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        v49 = env;
        if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
            v51 = v109 instanceof Pl;
            // label LABEL_148:
            if (v51 != 0) {
                // goto LABEL_149;
            }
            // goto LABEL_191;
        }
        // goto LABEL_76;
        // goto LABEL_90;
        if (((int)v106) == 0) {
            v493 = 2.600047085958068e165;
            if (((int)(NativeSupport.raw(41693, v492))) == 0) {
                v444 = Object.lookup();
                return 0.0f;
                v446 = new Class[3];
                v446[0] = MethodHandles.Lookup.class;
                v446[1] = String.class;
                v446[2] = MethodType.class;
                v453 = MethodType.methodType();
                return 0.0f;
                v444.findStatic();
                return 0.0f;
                v458 = new Class[2];
                v458[0] = Long.TYPE;
                v458[1] = Long.TYPE;
                v466 = MethodType.methodType();
                v468 = new Object[3];
                v468[0] = v444;
                v468[1] = "\u00eb";
                v468[2] = v466;
                v492 = InternalUtil.invokeMethodHandle();
                v492 = InternalUtil.spreadOf();
                v474 = NewGlobalRef(v492);
                v492 = sub_46EF4360ED20(a1, 41693, v474);
            }
            v341 = new Object[2];
            v346 = Long.valueOf();
            v341[0] = v346;
            v347 = Long.valueOf();
            v341[1] = v347;
            v351 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (((int)(NativeSupport.raw(41696, v492))) == 0) {
                v353 = Object.lookup();
                return 0.0f;
                v355 = new Class[3];
                v355[0] = MethodHandles.Lookup.class;
                v355[1] = String.class;
                v355[2] = MethodType.class;
                v362 = MethodType.methodType();
                return 0.0f;
                v495 = v353.findStatic();
                return 0.0f;
                v367 = new Class[3];
                v367[0] = Object.class;
                v367[1] = Long.TYPE;
                v367[2] = Long.TYPE;
                v376 = MethodType.methodType();
                v378 = new Object[3];
                v378[0] = v353;
                v378[1] = "\u00c8";
                v378[2] = v376;
                v492 = InternalUtil.invokeMethodHandle();
                v492 = InternalUtil.spreadOf();
                v382 = NewGlobalRef(v492);
                v492 = sub_46EF4360ED20(a1, 41696, v382);
            }
            v384 = new Object[3];
            v384[0] = COERCE_DOUBLE(v351);
            v389 = Long.valueOf();
            v384[1] = v389;
            v390 = Long.valueOf();
            v384[2] = v390;
            v394 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (((int)(NativeSupport.raw(41698, v492))) == 0) {
                v396 = Object.lookup();
                return 0.0f;
                v398 = new Class[3];
                v398[0] = MethodHandles.Lookup.class;
                v398[1] = String.class;
                v398[2] = MethodType.class;
                v405 = MethodType.methodType();
                return 0.0f;
                v495 = v396.findStatic();
                v413 = new Class[3];
                v413[0] = Object.class;
                v413[1] = Long.TYPE;
                v413[2] = Long.TYPE;
                v422 = MethodType.methodType();
                v424 = new Object[3];
                v424[0] = v396;
                v424[1] = "\u00c8";
                v424[2] = v422;
                v492 = InternalUtil.invokeMethodHandle();
                v492 = InternalUtil.spreadOf();
                v428 = NewGlobalRef(v492);
                v492 = sub_46EF4360ED20(a1, 41698, v428);
            }
            v430 = new Object[3];
            v430[0] = COERCE_DOUBLE(v394);
            v435 = Long.valueOf();
            v430[1] = v435;
            v436 = Long.valueOf();
            v430[2] = v436;
            v440 = InternalUtil.invokeSpread();
            v493 = v440.doubleValue();
            v493 = v493;
            // goto LABEL_262;
        }
        // label LABEL_251:
        return 0.0f;
        v280 = Long.valueOf(v493 ^ 0x2FDA26FB2601);
        // [invalid target] v493 ^ 0x2FDA26FB2601[0] = /*value unresolved*/ null;
        v493 = COERCE_DOUBLE(self).L(v493 ^ 0x2FDA26FB2601);
        // label LABEL_262:
        if (((int)(NativeSupport.raw(41703, v492))) == 0) {
            v302 = Object.lookup();
            return 0.0f;
            v304 = new Class[3];
            v304[0] = MethodHandles.Lookup.class;
            v304[1] = String.class;
            v304[2] = MethodType.class;
            v311 = MethodType.methodType();
            return 0.0f;
            v302.findStatic();
            v320 = new Class[4];
            v320[0] = Float.TYPE;
            v320[1] = Object.class;
            v320[2] = Long.TYPE;
            v320[3] = Long.TYPE;
            v331 = MethodType.methodType();
            v333 = new Object[3];
            v333[0] = v302;
            v333[1] = "\u00de";
            v333[2] = v331;
            v492 = InternalUtil.invokeMethodHandle();
            v492 = InternalUtil.spreadOf();
            v339 = NewGlobalRef(v492);
            v492 = sub_46EF4360ED20(a1, 41703, v339);
        }
        v283 = new Object[4];
        v287 = Float.valueOf();
        v283[0] = v287;
        v283[1] = 0;
        v292 = Long.valueOf();
        v283[2] = v292;
        v293 = Long.valueOf();
        v283[3] = v293;
        v297 = InternalUtil.invokeSpread();
        v299 = v297.floatValue();
        v493 = (int)v299;
    }

    // native EA: 0x46ef3af1f610  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float L(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v20;
            long v24;
            long v29;
            long v30;
            long v34;
            long v42;
            long v44;
            long v51;
            long v56;
            long v59;
            long v68;
            long v70;
            long v76;
            long v80;
            long v82;

        if (arg0 == 0) {
            // goto LABEL_39;
        }
        if (arg0.length <= 0) {
            // goto LABEL_42;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_42:
            return 0.0f;
        }
        if (arg0[0] == 0) {
            // goto LABEL_39;
        }
        v11 = arg0[0].longValue();
        v15 = hX.b ^ v11;
        return 0.0f;
        v20 = Long.valueOf(v15 ^ 0x324E04B609A5);
        // [invalid target] v15 ^ 0x324E04B609A5[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_39:
            // goto LABEL_42;
        }
        v80 = self.r(v15 ^ 0x324E04B609A5);
        if (((int)(NativeSupport.raw(41751, v82))) == 0) {
            v42 = Object.lookup();
            return 0.0f;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v51 = MethodType.methodType();
            return 0.0f;
            v42.findStatic();
            return 0.0f;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, Object.class);
            v56[1] = Long.TYPE;
            v56[2] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v42;
            v70[1] = "\u00c8";
            v70[2] = v68;
            v82 = InternalUtil.invokeMethodHandle();
            v82 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(a1, 41751, v76);
        }
        v24 = new Object[3];
        v24[0] = self.N;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v80 != 0) {
            v80 = v80.P(v34);
            return 0.0f;
        }
        // goto LABEL_39;
    }

    // native EA: 0x46ef3af20480  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean X(Object[] arg0) {
        // assembly fallback; JNI calls observed: GetArrayLength, GetObjectArrayElement, IsInstanceOf, ExceptionCheck, GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, IsInstanceOf, ExceptionCheck, ExceptionOccurred, ExceptionClear, IsInstanceOf, ExceptionCheck, NewObjectArray
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3af3b4a0  (([Ljava/lang/Object;)La/zr;)
    // lift confidence: low
    private zr Z(Object[] arg0) {
            long v5;
            byte v7;
            byte v14;
            double v20;
            long v23;
            long v28;
            long v29;
            long v33;
            long v43;
            long v48;
            long v49;
            long v54;
            long v56;
            long v63;
            long v71;
            long v79;
            long v81;
            long v87;
            long v91;
            long v93;
            long v100;
            long v109;
            long v118;
            long v120;
            long v126;
            long v130;
            long v136;
            long v138;
            long v144;
            long v152;
            long v161;
            long v163;
            long v169;
            long v171;
            long v176;
            long v177;
            long v181;
            long v187;
            long v189;
            long v195;
            long v203;
            long v212;
            long v214;
            long v220;
            long v222;
            long v227;
            long v228;
            long v231;
            long v236;
            long v238;
            long v245;
            long v250;
            long v258;
            long v260;
            long v264;
            long v266;
            long v271;
            long v272;
            long v275;
            long v277;
            long v279;
            long v286;
            long v291;
            long v299;
            long v301;
            long v305;
            long v307;
            long v312;
            long v313;
            long v316;
            long v319;
            long v321;
            long v328;
            long v333;
            long v343;
            long v345;
            long v349;
            long v351;
            long v356;
            long v357;
            long v360;
            long v362;
            long v364;
            long v371;
            long v376;
            long v389;
            long v391;
            long v395;
            long v397;
            long v401;
            long v406;
            long v407;
            long v411;
            long v415;
            long v417;
            long v424;
            long v432;
            long v441;
            long v443;
            long v449;
            long v451;
            long v456;
            long v457;
            long v461;
            long v467;
            long v469;
            long v476;
            long v481;
            long v490;
            long v492;
            long v498;
            long v500;
            long v505;
            long v506;
            long v510;
            long v526;
            long v527;
            long v528;
            double v529;
            long v530;
            long v533;
            long v534;

        v530 = 0;
        if (arg0 == 0.0) {
            // goto LABEL_493;
        }
        if (arg0.length <= 0) {
            // goto LABEL_58;
        }
        v5 = COERCE_DOUBLE(arg0[0]);
        v7 = v5 instanceof Long;
        if (v7 == 0) {
            // label LABEL_59:
            // label LABEL_60:
            // goto LABEL_494;
        }
        if (v5 == 0.0) {
            // goto LABEL_493;
        }
        v529 = COERCE_DOUBLE(v5.longValue());
        v530 = 1;
        if (arg0 == 0.0) {
            // goto LABEL_493;
        }
        if ((((int)v530) >= arg0.length) || (((int)v530) < 0)) {
            // label LABEL_58:
            // goto LABEL_494;
        }
        v529 = COERCE_DOUBLE(arg0[v530]);
        v14 = COERCE_DOUBLE(v529) instanceof Float;
        if (v14 == 0) {
            // goto LABEL_59;
        }
        if (v529 == 0.0) {
            // goto LABEL_493;
        }
        v529 = v529.floatValue();
        arg0 = COERCE_DOUBLE(hX.b);
        v20 = arg0 ^ v529;
        arg0 = 2.1528678572719443e99;
        if (((int)(NativeSupport.raw(41762, v526))) == 0) {
            v54 = Object.lookup();
            return null;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v54.findStatic();
            v71 = new Class[2];
            v71[0] = Long.TYPE;
            v71[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v54;
            v81[1] = "\u00de";
            v81[2] = v79;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(env, 41762, v87);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v528 = v33.intValue();
        v529 = COERCE_DOUBLE(NY.F());
        if (self == 0.0) {
        }
        if (v529 == 0.0) {
            // goto LABEL_493;
        }
        v529 = COERCE_DOUBLE(COERCE_DOUBLE(v529).C(self.n));
        v530 = 1;
        if (v529 == 0.0) {
            // goto LABEL_493;
        }
        v529 = COERCE_DOUBLE(COERCE_DOUBLE(v529).x(v530));
        if (self == 0.0) {
        }
        if (((int)(NativeSupport.raw(41767, v526))) == 0) {
            v91 = Object.lookup();
            return null;
            v93 = new Class[3];
            v93[0] = MethodHandles.Lookup.class;
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v100 = MethodType.methodType();
            return null;
            v527 = v91.findStatic();
            v109 = new Class[3];
            v109[0] = Object.class;
            v109[1] = Long.TYPE;
            v109[2] = Long.TYPE;
            v118 = MethodType.methodType();
            v120 = new Object[3];
            v120[0] = v91;
            v120[1] = "\u00c8";
            v120[2] = v118;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(env, 41767, v126);
        }
        v43 = new Object[3];
        v43[0] = self.u;
        v48 = Long.valueOf();
        v43[1] = v48;
        v49 = Long.valueOf();
        v43[2] = v49;
        v130 = InternalUtil.invokeSpread();
        v530 = (int)(v130.booleanValue());
        if (v529 == 0.0) {
            // goto LABEL_497;
        }
        v529 = COERCE_DOUBLE(COERCE_DOUBLE(v529).h(v530));
        if (self == 0.0) {
        }
        if (((int)(NativeSupport.raw(41769, v526))) == 0) {
            v136 = Object.lookup();
            return null;
            v138 = new Class[3];
            v138[0] = MethodHandles.Lookup.class;
            v138[1] = String.class;
            v138[2] = MethodType.class;
            v144 = MethodType.methodType();
            return null;
            v527 = v136.findStatic();
            v152 = new Class[3];
            v152[0] = Object.class;
            v152[1] = Long.TYPE;
            v152[2] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v136;
            v163[1] = "\u00c8";
            v163[2] = v161;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(env, 41769, v169);
        }
        v171 = new Object[3];
        v171[0] = self.l;
        v176 = Long.valueOf();
        v171[1] = v176;
        v177 = Long.valueOf();
        v171[2] = v177;
        v181 = InternalUtil.invokeSpread();
        v530 = (int)(v181.booleanValue());
        if (v529 == 0.0) {
            // goto LABEL_497;
        }
        v529 = COERCE_DOUBLE(COERCE_DOUBLE(v529).J(v530));
        if (self == 0.0) {
        }
        if (((int)(NativeSupport.raw(41772, v526))) == 0) {
            v187 = Object.lookup();
            return null;
            v189 = new Class[3];
            v189[0] = MethodHandles.Lookup.class;
            v189[1] = String.class;
            v189[2] = MethodType.class;
            v195 = MethodType.methodType();
            return null;
            v527 = v187.findStatic();
            v203 = new Class[3];
            v203[0] = Object.class;
            v203[1] = Long.TYPE;
            v203[2] = Long.TYPE;
            v212 = MethodType.methodType();
            v214 = new Object[3];
            v214[0] = v187;
            v214[1] = "\u00c8";
            v214[2] = v212;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v220 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(env, 41772, v220);
        }
        v222 = new Object[3];
        v222[0] = self.R;
        v227 = Long.valueOf();
        v222[1] = v227;
        v228 = Long.valueOf();
        v222[2] = v228;
        v231 = InternalUtil.invokeSpread();
        v530 = (int)(v231.booleanValue());
        if (v529 == 0.0) {
            // label LABEL_497:
            // goto LABEL_495;
        }
        v529 = COERCE_DOUBLE(COERCE_DOUBLE(v529).l(v530));
        if (v529 == 0.0) {
            // goto LABEL_499;
        }
        v529 = COERCE_DOUBLE(v529.W());
        v534 = v528;
        v528 = 2.9495412786656056e99;
        if (((int)(NativeSupport.raw(41773, v526))) == 0) {
            v236 = Object.lookup();
            return null;
            v238 = new Class[3];
            v238[0] = MethodHandles.Lookup.class;
            v238[1] = String.class;
            v238[2] = MethodType.class;
            v245 = MethodType.methodType();
            return null;
            v533 = v236.findStatic();
            return null;
            v250 = new Class[2];
            v250[0] = Long.TYPE;
            v250[1] = Long.TYPE;
            v258 = MethodType.methodType();
            v260 = new Object[3];
            v260[0] = v236;
            v260[1] = "\u00de";
            v260[2] = v258;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v264 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(env, 41773, v264);
        }
        v266 = new Object[2];
        v271 = Long.valueOf();
        v266[0] = v271;
        v272 = Long.valueOf();
        v266[1] = v272;
        v275 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v529 = 2.1070403872728106e99;
        if (((int)(NativeSupport.raw(41774, v526))) == 0) {
            v277 = Object.lookup();
            return null;
            v279 = new Class[3];
            v279[0] = MethodHandles.Lookup.class;
            v279[1] = String.class;
            v279[2] = MethodType.class;
            v286 = MethodType.methodType();
            return null;
            v533 = v277.findStatic();
            return null;
            v291 = new Class[2];
            v291[0] = Long.TYPE;
            v291[1] = Long.TYPE;
            v299 = MethodType.methodType();
            v301 = new Object[3];
            v301[0] = v277;
            v301[1] = "\u00de";
            v301[2] = v299;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v305 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(env, 41774, v305);
        }
        v307 = new Object[2];
        v312 = Long.valueOf();
        v307[0] = v312;
        v313 = Long.valueOf();
        v307[1] = v313;
        v316 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (v316 == 0.0) {
            // label LABEL_499:
            // label LABEL_495:
            return null;
        }
        v529 = COERCE_DOUBLE(v316.y());
        if (((int)(NativeSupport.raw(41786, v526))) == 0) {
            v319 = Object.lookup();
            return null;
            v321 = new Class[3];
            v321[0] = MethodHandles.Lookup.class;
            v321[1] = String.class;
            v321[2] = MethodType.class;
            v328 = MethodType.methodType();
            return null;
            v533 = v319.findStatic();
            return null;
            v333 = new Class[4];
            v333[0] = Object.class;
            v333[1] = Object.class;
            v333[2] = Long.TYPE;
            v333[3] = Long.TYPE;
            v343 = MethodType.methodType();
            v345 = new Object[3];
            v345[0] = v319;
            v345[1] = "\u00c8";
            v345[2] = v343;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v349 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(env, 41786, v349);
        }
        v351 = new Object[4];
        v351[0] = v275;
        v351[1] = COERCE_DOUBLE(v529);
        v356 = Long.valueOf();
        v351[2] = v356;
        v357 = Long.valueOf();
        v351[3] = v357;
        v360 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (((int)(NativeSupport.raw(41788, v526))) == 0) {
            v362 = Object.lookup();
            return null;
            v364 = new Class[3];
            v364[0] = MethodHandles.Lookup.class;
            v364[1] = String.class;
            v364[2] = MethodType.class;
            v371 = MethodType.methodType();
            return null;
            v533 = v362.findStatic();
            return null;
            v376 = new Class[4];
            v376[0] = Object.class;
            v376[1] = Double.TYPE;
            v376[2] = Long.TYPE;
            v376[3] = Long.TYPE;
            v389 = MethodType.methodType();
            v391 = new Object[3];
            v391[0] = v362;
            v391[1] = "\u00c8";
            v391[2] = v389;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v395 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(env, 41788, v395);
        }
        v397 = new Object[4];
        v397[0] = v360;
        v401 = Double.valueOf();
        v397[1] = v401;
        v406 = Long.valueOf();
        v397[2] = v406;
        v407 = Long.valueOf();
        v397[3] = v407;
        v411 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v529 = COERCE_DOUBLE(COERCE_DOUBLE(self).q);
        if (((int)(NativeSupport.raw(41789, v526))) == 0) {
            v415 = Object.lookup();
            return null;
            v417 = new Class[3];
            v417[0] = MethodHandles.Lookup.class;
            v417[1] = String.class;
            v417[2] = MethodType.class;
            v424 = MethodType.methodType();
            return null;
            self = COERCE_DOUBLE(v415.findStatic());
            v432 = new Class[3];
            v432[0] = Object.class;
            v432[1] = Long.TYPE;
            v432[2] = Long.TYPE;
            v441 = MethodType.methodType();
            v443 = new Object[3];
            v443[0] = v415;
            v443[1] = "\u00c8";
            v443[2] = v441;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v449 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(env, 41789, v449);
        }
        v451 = new Object[3];
        v451[0] = COERCE_DOUBLE(v529);
        v456 = Long.valueOf();
        v451[1] = v456;
        v457 = Long.valueOf();
        v451[2] = v457;
        v461 = InternalUtil.invokeSpread();
        v529 = (int)(v461.booleanValue());
        if (v411 != 0.0) {
            v411 = COERCE_DOUBLE(v411.A(v529));
            if (v411 != 0.0) {
                v411 = COERCE_DOUBLE(v411.F(v529));
                if (v411 != 0.0) {
                    v411 = COERCE_DOUBLE(v411.z());
                    v529 = 2.402972776592122e99;
                    if (((int)(NativeSupport.raw(41794, v526))) != 0) {
                        // goto LABEL_481;
                    }
                    v467 = Object.lookup();
                    v469 = new Class[3];
                    v469[0] = MethodHandles.Lookup.class;
                    v469[1] = String.class;
                    v469[2] = MethodType.class;
                    v476 = MethodType.methodType();
                    v467.findStatic();
                    v481 = new Class[3];
                    v481[0] = Object.class;
                    v481[1] = Long.TYPE;
                    v481[2] = Long.TYPE;
                    v490 = MethodType.methodType();
                    v492 = new Object[3];
                    v492[0] = v467;
                    v492[1] = "\u00c8";
                    v492[2] = v490;
                    v526 = InternalUtil.invokeMethodHandle();
                    v526 = InternalUtil.spreadOf();
                    v498 = NewGlobalRef(v526);
                    v526 = sub_46EF4360ED20(env, 41794, v498);
                    // label LABEL_481:
                    v500 = new Object[3];
                    v500[0] = v411;
                    v505 = Long.valueOf();
                    v500[1] = v505;
                    v506 = Long.valueOf();
                    v500[2] = v506;
                    v510 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if ((zr.class == 0) || ((v510 instanceof zr) != 0)) {
                        return null;
                    }
                    // goto LABEL_60;
                    return null;
                }
            }
        }
        // label LABEL_493:
        // label LABEL_494:
        // goto LABEL_495;
    }

    // native EA: 0x46ef3af41c40  (([Ljava/lang/Object;)La/CJA;)
    // lift confidence: low
    private CJA J(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            long v44;
            long v49;
            long v50;
            long v52;
            long v54;
            long v61;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            byte v104;
            long v110;
            long v111;
            long v114;
            byte v116;
            long v118;
            long v119;
            long v124;
            long v125;
            long v131;
            long v132;
            long v136;
            long v138;
            long v139;
            long v141;
            long v143;
            long v149;
            long v153;
            long v159;
            long v160;
            long v166;
            long v169;
            long v172;
            long v178;
            long v180;
            long v183;
            long v187;
            long v189;
            long v195;
            long v196;
            long v201;
            long v203;
            long v206;
            long v207;
            long v209;
            long v211;
            long v212;
            long v218;
            long v219;
            long v223;
            long v225;
            long v226;
            long v228;
            long v231;
            long v235;
            long v237;
            long v243;
            long v244;
            long v249;
            long v251;
            long v254;
            long v255;
            long v258;
            long v259;
            long v265;
            long v266;
            long v270;
            long v272;
            long v273;
            long v275;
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
            long v320;
            long v322;
            long v329;
            long v334;
            long v343;
            long v345;
            long v351;
            long v353;
            long v355;
            long v358;
            long v363;
            long v369;
            long v375;
            long v378;
            long v380;
            long v386;
            long v390;
            byte v399;
            double v402;
            long v408;
            long v415;
            long v421;
            long v423;
            long v430;
            long v438;
            long v447;
            long v449;
            long v455;
            long v457;
            long v462;
            long v463;
            long v467;
            long v473;
            long v475;
            long v482;
            long v490;
            long v499;
            long v501;
            long v507;
            long v509;
            long v514;
            long v515;
            long v519;
            long v525;
            long v527;
            long v534;
            long v542;
            long v551;
            long v553;
            long v559;
            long v561;
            long v566;
            long v567;
            long v571;
            long v577;
            long v579;
            long v581;
            long v587;
            long v593;
            long v597;
            long v603;
            long v610;
            long v616;
            long v622;
            long v623;
            long v627;
            long v629;
            long v631;
            long v633;
            long v643;
            long v644;
            long v645;
            long v647;
            long v649;
            long v650;
            long v651;

        if (arg0 == 0) {
            // goto LABEL_288;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_289;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // label LABEL_52:
            // goto LABEL_289;
        }
        if (arg0[2] == 0) {
            // goto LABEL_288;
        }
        v645 = arg0[2].longValue();
        v17 = hX.b ^ v645;
        if (((int)(NativeSupport.raw(41764, v643))) == 0) {
            v52 = Object.lookup();
            return null;
            v54 = new Class[3];
            v54[0] = MethodHandles.Lookup.class;
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v61 = MethodType.methodType();
            v52.findStatic();
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v52;
            v80[1] = "\u00de";
            v80[2] = v78;
            v643 = InternalUtil.invokeMethodHandle();
            v643 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v643);
            v643 = sub_46EF4360ED20(a1, 41764, v86);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v644 = v29.intValue();
        v645 = CNI.t(self.d);
        v645 = v644;
        if (v644 != 0) {
            // goto LABEL_34;
            // goto LABEL_639;
        }
        if (self == 0) {
            v118 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_581;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
        }
        if (hX.class == 0) {
            // goto LABEL_118;
        }
        if (self.v == 0) {
            // goto LABEL_118;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (((int)(NativeSupport.raw(41770, v643))) != 0) {
            // label LABEL_88:
            v90 = env;
            v91 = NativeSupport.raw(a1, 3, Object.class, 0);
            v91[0] = self.v;
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_118;
            }
            v97 = Long.valueOf();
            v91[1] = v97;
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            v98 = Long.valueOf();
            v91[2] = v98;
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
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
            v102 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (Boolean.class == 0) {
                // goto LABEL_118;
            }
            v104 = v102 instanceof Boolean;
            if (v104 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_118;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_118;
                }
                if (v102 != 0) {
                    v644 = (int)(v102.booleanValue());
                    if (((int)v644) != 0) {
                        v645 = 0;
                        if (RM.class == 0) {
                            // goto LABEL_110;
                        }
                        if (RM.class == 0) {
                            // goto LABEL_110;
                        }
                        v110 = env;
                        if (RM.B == 0) {
                            v111 = NativeSupport.raw(a1);
                            // label LABEL_111:
                            v114 = env;
                            if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                                v116 = v111 instanceof Pl;
                                // goto LABEL_114;
                            }
                            // label LABEL_234:
                            // goto LABEL_235;
                            // label LABEL_135:
                            NativeSupport.raw(a1);
                            // label LABEL_136:
                            // goto LABEL_635;
                        }
                        v645 = NativeSupport.raw(a1, RM.class, RM.B);
                        if (NativeSupport.hasException()) {
                            // label LABEL_110:
                            v111 = NativeSupport.exceptionOccurred();
                            // goto LABEL_111;
                        }
                        if (v111 == v645) {
                            if (RM.class == 0) {
                                // goto LABEL_627;
                            }
                            if (RM.class == 0) {
                                // goto LABEL_627;
                            }
                            v622 = env;
                            if (RM.u == 0) {
                                v623 = NativeSupport.raw(a1);
                                // label LABEL_633:
                                v209 = env;
                                v116 = NativeSupport.raw(a1, v623, Pl.class);
                                // label LABEL_114:
                                if (v116 == 0) {
                                    // goto LABEL_635;
                                }
                                // goto LABEL_275;
                                // goto LABEL_634;
                            }
                            v644 = NativeSupport.raw(a1, RM.class, RM.u);
                            if (NativeSupport.hasException()) {
                                // label LABEL_627:
                                v623 = NativeSupport.exceptionOccurred();
                                // goto LABEL_633;
                            }
                        }
                    }
                    // label LABEL_34:
                    v644 = lQ.Y(self.f);
                    if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
                        // goto LABEL_3;
                    }
                    if ((arg0[0] instanceof zr) != 0) {
                        if (((int)(NativeSupport.raw(41785, v643))) == 0) {
                            v353 = Object.lookup();
                            return null;
                            v355 = new Class[3];
                            v358 = env;
                            NativeSupport.raw(a1, v355, 0, MethodHandles.Lookup.class);
                            v355[1] = String.class;
                            v355[2] = MethodType.class;
                            v363 = MethodType.methodType();
                            v651 = v353.findStatic();
                            return null;
                            v369 = new Class[2];
                            v375 = GetStaticObjectField(Long.class);
                            v369[0] = v375;
                            v369[1] = Long.TYPE;
                            v378 = MethodType.methodType();
                            v380 = new Object[3];
                            v380[0] = v353;
                            v380[1] = "\u00de";
                            v380[2] = v378;
                            v643 = InternalUtil.invokeMethodHandle();
                            v643 = InternalUtil.spreadOf();
                            v386 = NewGlobalRef(v643);
                            v643 = sub_46EF4360ED20(a1, 41785, v386);
                        }
                        v44 = new Object[2];
                        v49 = Long.valueOf();
                        v44[0] = v49;
                        v50 = Long.valueOf();
                        v44[1] = v50;
                        v390 = InternalUtil.invokeSpread();
                        if (v390 != 0) {
                            v644 = CJA.W(self);
                            if (v644 != 0) {
                                v644 = v644.U(v644);
                                if (v644 != 0) {
                                    v644 = v644.o(v644);
                                    if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
                                    } else {
                                        v399 = arg0[1] instanceof Float;
                                        if (v399 != 0) {
                                            if (arg0[1] != 0) {
                                                v402 = arg0[1].floatValue();
                                                v645 = (int)v402;
                                                if (v644 != 0) {
                                                    v644 = v644.q(v645);
                                                    return null;
                                                    v408 = Long.valueOf(v17 ^ 0x33283284C234);
        // [invalid target] v17 ^ 0x33283284C234[0] = /*value unresolved*/ null;
                                                    v645 = self.t(v17 ^ 0x33283284C234);
                                                    if (v644 != 0) {
                                                        v644 = v644.K(v645);
                                                        return null;
                                                        v415 = Long.valueOf(v17 ^ 0x6CB4B77C6C7D);
        // [invalid target] v17 ^ 0x6CB4B77C6C7D[0] = /*value unresolved*/ null;
                                                        v645 = self.X(v17 ^ 0x6CB4B77C6C7D);
                                                        if (v644 != 0) {
                                                            v644 = v644.C(v645);
                                                            if (self == 0) {
                                                            }
                                                            if (((int)(NativeSupport.raw(41796, v643))) == 0) {
                                                                v421 = Object.lookup();
                                                                return null;
                                                                v423 = new Class[3];
                                                                v423[0] = MethodHandles.Lookup.class;
                                                                v423[1] = String.class;
                                                                v423[2] = MethodType.class;
                                                                v430 = MethodType.methodType();
                                                                return null;
                                                                v647 = v421.findStatic();
                                                                v438 = new Class[3];
                                                                v438[0] = Object.class;
                                                                v438[1] = Long.TYPE;
                                                                v438[2] = Long.TYPE;
                                                                v447 = MethodType.methodType();
                                                                v449 = new Object[3];
                                                                v449[0] = v421;
                                                                v449[1] = "\u00c8";
                                                                v449[2] = v447;
                                                                v643 = InternalUtil.invokeMethodHandle();
                                                                v643 = InternalUtil.spreadOf();
                                                                v455 = NewGlobalRef(v643);
                                                                v643 = sub_46EF4360ED20(a1, 41796, v455);
                                                            }
                                                            v457 = new Object[3];
                                                            v457[0] = self.h;
                                                            v462 = Long.valueOf();
                                                            v457[1] = v462;
                                                            v463 = Long.valueOf();
                                                            v457[2] = v463;
                                                            v467 = InternalUtil.invokeSpread();
                                                            v645 = (int)(v467.booleanValue());
                                                            if (v644 != 0) {
                                                                v644 = v644.r(v645);
                                                                if (self == 0) {
                                                                }
                                                                if (((int)(NativeSupport.raw(41797, v643))) == 0) {
                                                                    v473 = Object.lookup();
                                                                    return null;
                                                                    v475 = new Class[3];
                                                                    v475[0] = MethodHandles.Lookup.class;
                                                                    v475[1] = String.class;
                                                                    v475[2] = MethodType.class;
                                                                    v482 = MethodType.methodType();
                                                                    return null;
                                                                    v647 = v473.findStatic();
                                                                    v490 = new Class[3];
                                                                    v490[0] = Object.class;
                                                                    v490[1] = Long.TYPE;
                                                                    v490[2] = Long.TYPE;
                                                                    v499 = MethodType.methodType();
                                                                    v501 = new Object[3];
                                                                    v501[0] = v473;
                                                                    v501[1] = "\u00c8";
                                                                    v501[2] = v499;
                                                                    v643 = InternalUtil.invokeMethodHandle();
                                                                    v643 = InternalUtil.spreadOf();
                                                                    v507 = NewGlobalRef(v643);
                                                                    v643 = sub_46EF4360ED20(a1, 41797, v507);
                                                                }
                                                                v509 = new Object[3];
                                                                v509[0] = self.p;
                                                                v514 = Long.valueOf();
                                                                v509[1] = v514;
                                                                v515 = Long.valueOf();
                                                                v509[2] = v515;
                                                                v519 = InternalUtil.invokeSpread();
                                                                v645 = (int)(v519.booleanValue());
                                                                if (v644 != 0) {
                                                                    v644 = v644.C(v645);
                                                                    if (((int)(NativeSupport.raw(41798, v643))) == 0) {
                                                                        v525 = Object.lookup();
                                                                        return null;
                                                                        v527 = new Class[3];
                                                                        v527[0] = MethodHandles.Lookup.class;
                                                                        v527[1] = String.class;
                                                                        v527[2] = MethodType.class;
                                                                        v534 = MethodType.methodType();
                                                                        return null;
                                                                        v649 = v525.findStatic();
                                                                        v542 = new Class[3];
                                                                        v542[0] = Object.class;
                                                                        v542[1] = Long.TYPE;
                                                                        v542[2] = Long.TYPE;
                                                                        v551 = MethodType.methodType();
                                                                        v553 = new Object[3];
                                                                        v553[0] = v525;
                                                                        v553[1] = "\u00c8";
                                                                        v553[2] = v551;
                                                                        v643 = InternalUtil.invokeMethodHandle();
                                                                        v643 = InternalUtil.spreadOf();
                                                                        v559 = NewGlobalRef(v643);
                                                                        v643 = sub_46EF4360ED20(a1, 41798, v559);
                                                                    }
                                                                    v561 = new Object[3];
                                                                    v561[0] = self.c;
                                                                    v566 = Long.valueOf();
                                                                    v561[1] = v566;
                                                                    v567 = Long.valueOf();
                                                                    v561[2] = v567;
                                                                    v571 = InternalUtil.invokeSpread();
                                                                    v645 = (int)(v571.booleanValue());
                                                                    if (v644 == 0) {
                                                                        // goto LABEL_628;
                                                                    }
                                                                    v644 = v644.P(v645);
                                                                    v645 = 1;
                                                                    if (v644 == 0) {
                                                                        // goto LABEL_628;
                                                                    }
                                                                    v644 = v644.J(v645);
                                                                    if (v644 != 0) {
                                                                        v644 = v644.J();
                                                                        return null;
                                                                    }
                                                                    // label LABEL_628:
                                                                    // label LABEL_290:
                                                                    return null;
                                                                    return null;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_607;
                                        }
                                    }
                                    // label LABEL_608:
                                    // goto LABEL_290;
                                }
                            }
                        }
                        // label LABEL_607:
                        // goto LABEL_608;
                    }
                    // goto LABEL_52;
                    // label LABEL_639:
                    // goto LABEL_34;
                    // goto LABEL_118;
                }
        }
            v118 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_118;
            // goto LABEL_581;
            // goto LABEL_210;
        }
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        if (lookup == 0) {
            // goto LABEL_118;
        }
        v141 = Object.lookup();
        // goto LABEL_118;
        v90 = env;
        if (Class.class == 0) {
            // goto LABEL_210;
        }
        v143 = NativeSupport.raw(a1, 3, Class.class, 0);
        v90 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_210;
        }
        NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
        v90 = env;
        if (String.class == 0) {
            // goto LABEL_210;
        }
        NativeSupport.raw(a1, v143, 1, String.class);
        v90 = env;
        if (MethodType.class == 0) {
            // goto LABEL_210;
        }
        NativeSupport.raw(a1, v143, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_118;
        }
        v149 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (hX.class == 0) {
            // goto LABEL_118;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_118;
        }
        v153 = env;
        if (self.findStatic == 0) {
            v119 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        v627 = NativeSupport.raw(a1, aBxes);
        v650 = v141.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        v90 = env;
        if (Class.class == 0) {
            // label LABEL_210:
            // goto LABEL_211;
        }
        v159 = NativeSupport.raw(a1, 3, Class.class, 0, v627, v149, MethodHandles.Lookup.class, v643);
        v160 = env;
        NativeSupport.raw(a1, v159, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_118:
            v119 = NativeSupport.exceptionOccurred();
            // goto LABEL_119;
        }
        v118 = env;
        v166 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v159[1] = v166;
        v159[2] = Long.TYPE;
        v169 = MethodType.methodType();
        v90 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_211:
            v119 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        v172 = NativeSupport.raw(a1, 3, Object.class, 0, v159);
        v172[0] = v141;
        v172[1] = "\u00c8";
        v172[2] = v169;
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_118;
        }
        v643 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_118;
        }
        v643 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v178 = NewGlobalRef(v643);
        v643 = sub_46EF4360ED20(a1, 41770, v178);
        // goto LABEL_88;
        // goto LABEL_118;
        // label LABEL_581:
        v119 = NativeSupport.raw(a1);
        // label LABEL_119:
        v114 = env;
        if (Pl.class == 0) {
            // goto LABEL_135;
        }
        if ((NativeSupport.raw(a1, v119, Pl.class)) == 0) {
            if ((v119 instanceof Pl) == 0) {
                // goto LABEL_635;
            }
            // label LABEL_191:
            // goto LABEL_192;
        }
        if (((int)(NativeSupport.raw(41776, v643))) != 0) {
            // label LABEL_122:
            v124 = env;
            v125 = NativeSupport.raw(a1, 3, Object.class, 0);
            v125[0] = v119;
            v131 = Long.valueOf();
            v125[1] = v131;
            v132 = Long.valueOf();
            v125[2] = v132;
            v136 = InternalUtil.invokeSpread();
            if (v136 != 0) {
                Throw();
            } else {
                v577 = env;
                if (NullPointerException.class == 0) {
                    v139 = NativeSupport.raw(a1);
                    // goto LABEL_189;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_142;
            // goto LABEL_188;
        }
        // label LABEL_142:
        v139 = NativeSupport.exceptionOccurred();
        // label LABEL_189:
        v209 = env;
        if (Pl.class == 0) {
            // goto LABEL_634;
        }
        if ((NativeSupport.raw(a1, v139, Pl.class)) == 0) {
            // goto LABEL_635;
        }
        // goto LABEL_191;
        v124 = env;
        if (Class.class == 0) {
            // goto LABEL_188;
        }
        v180 = NativeSupport.raw(a1, 3, Class.class, 0);
        v124 = env;
        // label LABEL_188:
        v139 = NativeSupport.raw(a1);
        // goto LABEL_189;
        NativeSupport.raw(a1, v180, 2, v183);
        if (methodType == 0) {
            // goto LABEL_142;
        }
        v187 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        // goto LABEL_142;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_142;
        }
        v189 = env;
        if (self.findStatic == 0) {
            v139 = NativeSupport.raw(a1);
            // goto LABEL_189;
        }
        v629 = NativeSupport.raw(a1, aBxes);
        v138.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (Pl.class == 0) {
            // goto LABEL_569;
        }
        v195 = env;
        v196 = NativeSupport.raw(a1, 3, Class.class, 0, v629, v187, MethodHandles.Lookup.class);
        v195 = env;
        NativeSupport.raw(a1, v196, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_187;
        }
        v201 = env;
        if (Long.TYPE == 0) {
            v207 = NativeSupport.raw(a1);
            // goto LABEL_594;
        }
        v203 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v196[1] = v203;
        v196[2] = Long.TYPE;
        // label LABEL_187:
        // label LABEL_594:
        if ((v207 instanceof Pl) == 0) {
            // goto LABEL_620;
        }
        // label LABEL_192:
        if (((int)(NativeSupport.raw(41778, v643))) != 0) {
            // goto LABEL_193;
        }
        // label LABEL_209:
        v226 = NativeSupport.exceptionOccurred();
        // label LABEL_232:
        v209 = env;
        if (Pl.class == 0) {
            // goto LABEL_634;
        }
        if ((NativeSupport.raw(a1, v226, Pl.class)) == 0) {
            // goto LABEL_635;
        }
        // goto LABEL_234;
        v211 = env;
        if (Class.class == 0) {
            // goto LABEL_231;
        }
        v228 = NativeSupport.raw(a1, 3, Class.class, 0);
        v211 = env;
        // label LABEL_231:
        v226 = NativeSupport.raw(a1);
        // goto LABEL_232;
        NativeSupport.raw(a1, v228, 2, v231);
        if (methodType == 0) {
            // goto LABEL_209;
        }
        v235 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        // goto LABEL_209;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_209;
        }
        v237 = env;
        if (self.findStatic == 0) {
            v226 = NativeSupport.raw(a1);
            // goto LABEL_232;
        }
        v631 = NativeSupport.raw(a1, aBxes);
        v225.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        v243 = env;
        v244 = NativeSupport.raw(a1, 3, Class.class, 0, v631, v235, MethodHandles.Lookup.class);
        v243 = env;
        NativeSupport.raw(a1, v244, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        v249 = env;
        if (Long.TYPE == 0) {
            v255 = NativeSupport.raw(a1);
            // goto LABEL_604;
        }
        v251 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v244[1] = v251;
        v244[2] = Long.TYPE;
        // label LABEL_230:
        // label LABEL_604:
        if ((v255 instanceof Pl) == 0) {
            // goto LABEL_620;
        }
        // label LABEL_235:
        if (((int)(NativeSupport.raw(41780, v643))) != 0) {
            // goto LABEL_236;
        }
        if (Object.class == 0) {
            // goto LABEL_252;
        }
        if (lookup == 0) {
            // goto LABEL_252;
        }
        v272 = Object.lookup();
        // goto LABEL_252;
        v258 = env;
        if (Class.class == 0) {
            // goto LABEL_272;
        }
        v275 = NativeSupport.raw(a1, 3, Class.class, 0);
        v258 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, v275, 0, MethodHandles.Lookup.class);
        v258 = env;
        if (String.class == 0) {
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, v275, 1, String.class);
        v258 = env;
        if (MethodType.class == 0) {
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, v275, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_252;
        }
        v282 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        // goto LABEL_252;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_252;
        }
        v284 = env;
        if (self.findStatic == 0) {
            v273 = NativeSupport.raw(a1);
            // goto LABEL_273;
        }
        v633 = NativeSupport.raw(a1, aBxes);
        v272.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        v290 = env;
        v291 = NativeSupport.raw(a1, 3, Class.class, 0, v633, v282, MethodHandles.Lookup.class);
        v290 = env;
        NativeSupport.raw(a1, v291, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_271:
            v302 = NativeSupport.exceptionOccurred();
            // goto LABEL_618;
        }
        v296 = env;
        if (Long.TYPE == 0) {
            v302 = NativeSupport.raw(a1);
            // goto LABEL_618;
        }
        v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v291[1] = v298;
        v291[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_271;
        }
        v301 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v290 = env;
        v610 = NativeSupport.raw(a1, 3, Object.class, 0, v291);
        v610[0] = v272;
        v610[1] = "\u00de";
        v610[2] = v301;
        v643 = InternalUtil.invokeMethodHandle();
        v643 = InternalUtil.spreadOf();
        v616 = NewGlobalRef(v643);
        v643 = sub_46EF4360ED20(a1, 41780, v616);
        // label LABEL_236:
        v258 = env;
        v259 = NativeSupport.raw(a1, 3, Object.class, 0);
        v259[0] = v255;
        if (Long.class == 0) {
            // goto LABEL_252;
        }
        if (Long.class == 0) {
            // goto LABEL_252;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_252;
        }
        v265 = Long.valueOf();
        v259[1] = v265;
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        v266 = Long.valueOf();
        v259[2] = v266;
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_252;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_252;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_252;
        }
        v270 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        if (v270 != 0) {
            Throw();
            // label LABEL_252:
            v273 = NativeSupport.exceptionOccurred();
            // goto LABEL_273;
        }
        v581 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_252;
        v273 = NativeSupport.raw(a1);
        // label LABEL_273:
        v209 = env;
        if ((NativeSupport.raw(a1, v273, Pl.class)) != 0) {
            // label LABEL_275:
            // goto LABEL_276;
        }
        // label LABEL_635:
        v316 = env;
        // goto LABEL_636;
        // label LABEL_634:
        NativeSupport.raw(a1);
        // goto LABEL_635;
        // label LABEL_272:
        v273 = NativeSupport.raw(a1);
        // goto LABEL_273;
        // goto LABEL_271;
        v302 = NativeSupport.raw(a1);
        // label LABEL_618:
        if ((v302 instanceof Pl) != 0) {
            // label LABEL_276:
            if (((int)(NativeSupport.raw(41783, v643))) == 0) {
                v320 = Object.lookup();
                return null;
                v322 = new Class[3];
                v322[0] = MethodHandles.Lookup.class;
                v322[1] = String.class;
                v322[2] = MethodType.class;
                v329 = MethodType.methodType();
                return null;
                v320.findStatic();
                return null;
                v334 = new Class[3];
                v334[0] = Object.class;
                v334[1] = Long.TYPE;
                v334[2] = Long.TYPE;
                v343 = MethodType.methodType();
                v345 = new Object[3];
                v345[0] = v320;
                v345[1] = "\u00de";
                v345[2] = v343;
                v643 = InternalUtil.invokeMethodHandle();
                v643 = InternalUtil.spreadOf();
                v351 = NewGlobalRef(v643);
                v643 = sub_46EF4360ED20(a1, 41783, v351);
            }
            v305 = new Object[3];
            v305[0] = v302;
            v310 = Long.valueOf();
            v305[1] = v310;
            v311 = Long.valueOf();
            v305[2] = v311;
            v315 = InternalUtil.invokeSpread();
            if (v315 != 0) {
                v316 = env;
                // label LABEL_636:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_288:
            // label LABEL_289:
            // goto LABEL_290;
        }
        // label LABEL_620:
        v316 = env;
        // goto LABEL_636;
        // goto LABEL_569;
        v243 = env;
        v597 = NativeSupport.raw(a1, 3, Object.class, 0, v244);
        v597[0] = v225;
        v597[1] = "\u00de";
        v597[2] = v254;
        v643 = InternalUtil.invokeMethodHandle();
        v643 = InternalUtil.spreadOf();
        v603 = NewGlobalRef(v643);
        v643 = sub_46EF4360ED20(a1, 41778, v603);
        // label LABEL_193:
        v211 = env;
        v212 = NativeSupport.raw(a1, 3, Object.class, 0);
        v212[0] = v315;
        v218 = Long.valueOf();
        v212[1] = v218;
        v219 = Long.valueOf();
        v212[2] = v219;
        v223 = InternalUtil.invokeSpread();
        if (v223 != 0) {
            Throw();
        } else {
            v579 = env;
            if (NullPointerException.class == 0) {
                v226 = NativeSupport.raw(a1);
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_209;
        // goto LABEL_231;
        // goto LABEL_230;
        v255 = NativeSupport.raw(a1);
        // goto LABEL_604;
        // label LABEL_569:
        NativeSupport.exceptionOccurred();
        // goto LABEL_136;
        v195 = env;
        v587 = NativeSupport.raw(a1, 3, Object.class, 0, v196);
        v587[0] = v138;
        v587[1] = "\u00de";
        v587[2] = v206;
        v643 = InternalUtil.invokeMethodHandle();
        v643 = InternalUtil.spreadOf();
        v593 = NewGlobalRef(v643);
        v643 = sub_46EF4360ED20(a1, 41776, v593);
        // goto LABEL_122;
        // goto LABEL_187;
        v207 = NativeSupport.raw(a1);
        // goto LABEL_594;
    }

    // native EA: 0x46ef3af493c0  (([Ljava/lang/Object;)La/CEp;)
    // lift confidence: medium
    private CEp N(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v31;
            long v33;
            long v40;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            Object[] v65 = new Object[10];

        if (arg0 == 0) {
            // goto LABEL_26;
        }
        if (arg0.length <= 0) {
            // goto LABEL_29;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_29:
            return null;
        }
        if (arg0[0] == 0) {
            // label LABEL_26:
            // goto LABEL_29;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(41799, stack))) == 0) {
            v31 = Object.lookup();
            return null;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            return null;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v31;
            v56[1] = "\u00de";
            v56[2] = v54;
            v62 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 != 0) {
            v24.f();
            return null;
        }
        // goto LABEL_26;
    }

    // native EA: 0x46ef3af49e60  (([Ljava/lang/Object;)La/lQ;)
    // lift confidence: low
    private lQ r(Object[] arg0) {
            byte v8;
            long v11;
            long v20;
            long v28;

        if (arg0 == 0) {
            // goto LABEL_26;
        }
        if (arg0.length <= 0) {
            // goto LABEL_29;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_29:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_26;
        }
        v11 = arg0[0].longValue();
        return null;
        v20 = Long.valueOf((v11 ^ hX.b) ^ 0x13A90ADB058B);
        // [invalid target] (v11 ^ hX.b) ^ 0x13A90ADB058B[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_26:
            // goto LABEL_29;
        }
        v28 = self.N((v11 ^ hX.b) ^ 0x13A90ADB058B);
        if (v28 != 0) {
            v28 = v28.M();
            return null;
        }
        // goto LABEL_26;
    }

    // native EA: 0x46ef3af4a320  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float t(Object[] arg0) {
            byte v8;
            long v11;
            long v20;
            long v30;

        if (arg0 == 0) {
            // goto LABEL_29;
        }
        if (arg0.length <= 0) {
            // goto LABEL_32;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_32:
            return 0.0f;
        }
        if (arg0[0] == 0) {
            // goto LABEL_29;
        }
        v11 = arg0[0].longValue();
        return 0.0f;
        v20 = Long.valueOf((v11 ^ hX.b) ^ 0x541AF904F756);
        // [invalid target] (v11 ^ hX.b) ^ 0x541AF904F756[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_29:
            // goto LABEL_32;
        }
        v30 = self.r((v11 ^ hX.b) ^ 0x541AF904F756);
        if (v30 != 0) {
            v30 = v30.P(self.o);
            return 0.0f;
        }
        // goto LABEL_29;
    }

    // native EA: 0x46ef3af4a8b0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int X(Object[] arg0) {
            byte v8;
            long v11;
            long v20;
            long v30;

        if (arg0 == 0) {
            // goto LABEL_29;
        }
        if (arg0.length <= 0) {
            // goto LABEL_32;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_32:
            return 0;
        }
        if (arg0[0] == 0) {
            // goto LABEL_29;
        }
        v11 = arg0[0].longValue();
        return 0;
        v20 = Long.valueOf((v11 ^ hX.b) ^ 0xB867CFC591F);
        // [invalid target] (v11 ^ hX.b) ^ 0xB867CFC591F[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_29:
            // goto LABEL_32;
        }
        v30 = self.r((v11 ^ hX.b) ^ 0xB867CFC591F);
        if (v30 != 0) {
            v30 = v30.P(self.Z);
            return 0;
        }
        // goto LABEL_29;
    }

    // native EA: 0x46ef3af4ae70  ((J)Ljava/lang/Boolean;)
    // lift confidence: medium
    private Boolean lambda$new$1(long arg0) {
            long v14;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            long v36;
            long v43;
            long v52;
            long v55;
            long v67;
            long v69;
            long v75;
            long v78;
            long v82;
            long v83;
            long v85;

        v83 = 1;
        v85 = arg0 ^ hX.b;
        if (((int)(NativeSupport.raw(41800, v78))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v34.findStatic();
            v52 = new Class[4];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Integer.TYPE;
            v52[2] = Long.TYPE;
            v52[3] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v34;
            v69[1] = "\u00c8";
            v69[2] = v67;
            v78 = InternalUtil.invokeMethodHandle();
            v78 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(a1, 41800, v75);
        }
        v14 = new Object[4];
        v14[0] = self.f;
        v18 = Integer.valueOf();
        v14[1] = v18;
        v23 = Long.valueOf();
        v14[2] = v23;
        v24 = Long.valueOf();
        v14[3] = v24;
        v28 = InternalUtil.invokeSpread();
        v82 = (int)(v28.booleanValue());
        v82 = Boolean.valueOf(v82);
    }

    // native EA: 0x46ef3af4bb00  ((J)Ljava/lang/Boolean;)
    // lift confidence: medium
    private Boolean lambda$new$0(long arg0) {
            long v14;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            long v36;
            long v43;
            long v52;
            long v55;
            long v67;
            long v69;
            long v75;
            long v78;
            long v82;
            long v83;
            long v85;

        v83 = 0;
        v85 = arg0 ^ hX.b;
        if (((int)(NativeSupport.raw(41801, v78))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v34.findStatic();
            v52 = new Class[4];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Integer.TYPE;
            v52[2] = Long.TYPE;
            v52[3] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v34;
            v69[1] = "\u00c8";
            v69[2] = v67;
            v78 = InternalUtil.invokeMethodHandle();
            v78 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(a1, 41801, v75);
        }
        v14 = new Object[4];
        v14[0] = self.f;
        v18 = Integer.valueOf();
        v14[1] = v18;
        v23 = Long.valueOf();
        v14[2] = v23;
        v24 = Long.valueOf();
        v14[3] = v24;
        v28 = InternalUtil.invokeSpread();
        v82 = (int)(v28.booleanValue());
        v82 = Boolean.valueOf(v82);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3af4c790  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl c(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3af4c7a0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3af4cf30  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xBBE;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hX.r == 0) {
            // goto LABEL_206;
        }
        v158 = hX.r.get(v9);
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
        if (hX.j == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hX.j.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hX.j, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hX.j, v40, 2);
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
        if (hX.z == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hX.z.get(v158);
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
            if (((int)(NativeSupport.raw(41802, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 41802, v119);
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
            if (((int)(NativeSupport.raw(41803, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 41803, v125);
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
                        if (((int)(NativeSupport.raw(41804, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x580068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 41804, v155);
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
            if (hX.class == 0) {
                // goto LABEL_185;
            }
            if (hX.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hX.z == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hX.class, hX.z);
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
        if (hX.r == 0) {
            // goto LABEL_206;
        }
        v158 = hX.r.putIfAbsent(v9);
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

    // native EA: 0x46ef3af4f210  ((IJIIJ)I)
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

    // native EA: 0x46ef3af4f2e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hX.a(v73);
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

    // native EA: 0x46ef3af4fee0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hX.class == 0) {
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
        if (((int)(NativeSupport.raw(41805, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 41805, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(41806, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 41806, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(41807, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 41807, v86);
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

    // native EA: 0x46ef3af51150  ((JJ)I)
    // lift confidence: low
    private static int m(long arg0, long arg1) {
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
        if (hX.class == 0) {
            // goto LABEL_138;
        }
        if (hX.J == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hX.J == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hX.J.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hX.J[0] != 0) {
            // goto LABEL_7;
        }
        if (hX.class == 0) {
            // goto LABEL_138;
        }
        if (hX.F == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hX.F == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hX.F.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hX.F[0] != 0) && ((hX.F[0] instanceof String) != 0)) {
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
                    v62 = ((-21) + ((v5 >> 35) & 0x7F)) + ((((-21) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hX.F[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hX.F[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hX.F[0].toCharArray();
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
                        if (hX.class == 0) {
                            break;
                        }
                        if (hX.J == 0) {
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
                        if (hX.J == 0) {
                            // goto LABEL_135;
                        }
                        hX.J[(int)v6] = v50;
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

    // native EA: 0x46ef3af52010  (()V)
    // lift confidence: low
    private static void d() {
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
            long v96;
            long v98;
            long v100;
            long v102;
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
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            long v315;
            long v317;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            long v355;
            long v357;
            long v359;
            long v361;
            long v363;
            long v365;
            long v367;
            long v369;
            long v371;
            long v373;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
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
            long v457;
            long v458;
            long v459;
            long v460;
            long v461;
            long v462;
            long v463;
            long v464;
            long v465;
            long v466;
            long v467;
            long v468;
            long v469;
            long v470;
            long v471;
            long v472;
            long v473;
            long v474;
            long v475;
            long v476;
            long v477;
            long v478;
            long v479;
            Object[] v606 = new Object[3];
            Object[] v609 = new Object[4];
            Object[] v611 = new Object[4];
            Object[] v613 = new Object[5];
            Object[] v616 = new Object[5];
            Object[] v619 = new Object[5];
            Object[] v622 = new Object[5];
            Object[] v625 = new Object[5];
            Object[] v628 = new Object[6];
            Object[] v631 = new Object[8];
            Object[] v634 = new Object[8];
            Object[] v657 = new Object[8];
            Object[] v660 = new Object[8];
            Object[] v693 = new Object[8];
            Object[] v706 = new Object[8];
            Object[] v709 = new Object[8];
            Object[] v742 = new Object[4];
            Object[] v743 = new Object[4];
            Object[] v744 = new Object[4];
            Object[] v745 = new Object[6];
            Object[] v746 = new Object[6];
            Object[] v747 = new Object[6];
            Object[] v748 = new Object[6];
            Object[] v749 = new Object[6];
            Object[] v750 = new Object[6];
            Object[] v751 = new Object[6];
            Object[] v752 = new Object[6];
            Object[] v753 = new Object[6];
            Object[] v754 = new Object[6];
            Object[] v755 = new Object[6];
            Object[] v756 = new Object[6];
            Object[] v757 = new Object[6];
            Object[] v758 = new Object[6];
            Object[] v759 = new Object[6];
            Object[] v760 = new Object[6];
            Object[] v761 = new Object[6];
            Object[] v762 = new Object[6];
            Object[] v763 = new Object[6];
            Object[] v764 = new Object[6];
            Object[] v765 = new Object[6];
            Object[] v766 = new Object[6];
            Object[] v767 = new Object[11];
            Object[] v769 = new Object[11];
            Object[] v771 = new Object[13];

        if (((int)(NativeSupport.raw(41808, v479))) != 0) {
            if (hX.F != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x7D007B00030038);
            v479 = v35.intern();
            v37 = NewGlobalRef(v479);
            v479 = sub_46EF4360ED20(env, 41808, v37);
            if (hX.F != 0) {
                // label LABEL_7:
                hX.F[0] = v479;
                if (((int)(NativeSupport.raw(41809, v478))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x7E00540073002E);
                    v478 = v39.intern();
                    v41 = NewGlobalRef(v478);
                    v478 = sub_46EF4360ED20(env, 41809, v41);
                }
                hX.F[1] = v478;
                if (((int)(NativeSupport.raw(41810, v477))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x9006000740077);
                    v477 = v42.intern();
                    v44 = NewGlobalRef(v477);
                    v477 = sub_46EF4360ED20(env, 41810, v44);
                }
                hX.F[2] = v477;
                if (((int)(NativeSupport.raw(41811, v476))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v476 = v45.intern();
                    v47 = NewGlobalRef(v476);
                    v476 = sub_46EF4360ED20(env, 41811, v47);
                }
                hX.F[3] = v476;
                if (((int)(NativeSupport.raw(41812, v475))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x380035003F0006);
                    v475 = v48.intern();
                    v50 = NewGlobalRef(v475);
                    v475 = sub_46EF4360ED20(env, 41812, v50);
                }
                hX.F[4] = v475;
                hX.F[5] = Integer.TYPE;
                if (((int)(NativeSupport.raw(41813, v474))) != 0) {
                    if (hX.J != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v474 = v51.intern();
                    v53 = NewGlobalRef(v474);
                    v474 = sub_46EF4360ED20(env, 41813, v53);
                    if (hX.J != 0) {
                        // label LABEL_29:
                        hX.J[5] = v474;
                        if (((int)(NativeSupport.raw(41814, v473))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x1E005800130011);
                            v473 = v54.intern();
                            v56 = NewGlobalRef(v473);
                            v473 = sub_46EF4360ED20(env, 41814, v56);
                        }
                        hX.F[6] = v473;
                        if (((int)(NativeSupport.raw(41815, v472))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x35004F0075002B);
                            v472 = v57.intern();
                            v59 = NewGlobalRef(v472);
                            v472 = sub_46EF4360ED20(env, 41815, v59);
                        }
                        hX.F[7] = v472;
                        if (((int)(NativeSupport.raw(41816, v471))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x23006A0073007E);
                            v471 = v60.intern();
                            v62 = NewGlobalRef(v471);
                            v471 = sub_46EF4360ED20(env, 41816, v62);
                        }
                        hX.F[8] = v471;
                        hX.F[9] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(41817, v470))) != 0) {
                            if (hX.J != 0) {
                                // label LABEL_48:
                                hX.J[9] = v470;
                                if (((int)(NativeSupport.raw(41818, v469))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x7100260054003B);
                                    v469 = v66.intern();
                                    v68 = NewGlobalRef(v469);
                                    v469 = sub_46EF4360ED20(env, 41818, v68);
                                }
                                hX.F[10] = v469;
                                if (((int)(NativeSupport.raw(41819, v468))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x110020001C0054);
                                    v468 = v69.intern();
                                    v71 = NewGlobalRef(v468);
                                    v468 = sub_46EF4360ED20(env, 41819, v71);
                                }
                                hX.F[11] = v468;
                                if (((int)(NativeSupport.raw(41820, v467))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x56001C00040055);
                                    v467 = v72.intern();
                                    v74 = NewGlobalRef(v467);
                                    v467 = sub_46EF4360ED20(env, 41820, v74);
                                }
                                hX.F[12] = v467;
                                if (((int)(NativeSupport.raw(41821, v466))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x2005C00420055);
                                    v466 = v75.intern();
                                    v77 = NewGlobalRef(v466);
                                    v466 = sub_46EF4360ED20(env, 41821, v77);
                                }
                                hX.F[13] = v466;
                                if (((int)(NativeSupport.raw(41822, v465))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x29005800220050);
                                    v465 = v78.intern();
                                    v80 = NewGlobalRef(v465);
                                    v465 = sub_46EF4360ED20(env, 41822, v80);
                                }
                                hX.F[14] = v465;
                                if (((int)(NativeSupport.raw(41823, v464))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x56002400630006);
                                    v464 = v81.intern();
                                    v83 = NewGlobalRef(v464);
                                    v464 = sub_46EF4360ED20(env, 41823, v83);
                                }
                                hX.F[15] = v464;
                                if (((int)(NativeSupport.raw(41824, v463))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x3C000E004E0063);
                                    v463 = v85.intern();
                                    v87 = NewGlobalRef(v463);
                                    v463 = sub_46EF4360ED20(env, 41824, v87);
                                }
                                hX.F[16] = v463;
                                hX.F[17] = Double.TYPE;
                                if (((int)(NativeSupport.raw(41825, v462))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v96 = NativeSupport.newString(stack);
                                    v462 = v96.intern();
                                    v98 = NewGlobalRef(v462);
                                    v462 = sub_46EF4360ED20(env, 41825, v98);
                                }
                                if (hX.J != 0) {
                                    hX.J[17] = v462;
                                    if (((int)(NativeSupport.raw(41826, v461))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x3C003800410050);
                                        v461 = v100.intern();
                                        v102 = NewGlobalRef(v461);
                                        v461 = sub_46EF4360ED20(env, 41826, v102);
                                    }
                                    hX.F[18] = v461;
                                    hX.F[19] = Float.TYPE;
                                    if (((int)(NativeSupport.raw(41827, v460))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v111 = NativeSupport.newString(stack);
                                        v460 = v111.intern();
                                        v113 = NewGlobalRef(v460);
                                        v460 = sub_46EF4360ED20(env, 41827, v113);
                                    }
                                    if (hX.J != 0) {
                                        hX.J[19] = v460;
                                        if (((int)(NativeSupport.raw(41828, v459))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&0x20001500480072);
                                            v459 = v115.intern();
                                            v117 = NewGlobalRef(v459);
                                            v459 = sub_46EF4360ED20(env, 41828, v117);
                                        }
                                        hX.F[20] = v459;
                                        if (((int)(NativeSupport.raw(41829, v458))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x4600140045004B);
                                            v458 = v119.intern();
                                            v121 = NewGlobalRef(v458);
                                            v458 = sub_46EF4360ED20(env, 41829, v121);
                                        }
                                        hX.F[21] = v458;
                                        if (((int)(NativeSupport.raw(41830, v457))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&0xB004400500004);
                                            v457 = v123.intern();
                                            v125 = NewGlobalRef(v457);
                                            v457 = sub_46EF4360ED20(env, 41830, v125);
                                        }
                                        hX.F[22] = v457;
                                        if (((int)(NativeSupport.raw(41831, v456))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x570009000B006E);
                                            v456 = v127.intern();
                                            v129 = NewGlobalRef(v456);
                                            v456 = sub_46EF4360ED20(env, 41831, v129);
                                        }
                                        hX.F[23] = v456;
                                        if (((int)(NativeSupport.raw(41832, v455))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0x5E006D001A0049);
                                            v455 = v131.intern();
                                            v133 = NewGlobalRef(v455);
                                            v455 = sub_46EF4360ED20(env, 41832, v133);
                                        }
                                        hX.F[24] = v455;
                                        if (((int)(NativeSupport.raw(41833, v454))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&0x4A000A00600004);
                                            v454 = v135.intern();
                                            v137 = NewGlobalRef(v454);
                                            v454 = sub_46EF4360ED20(env, 41833, v137);
                                        }
                                        hX.F[25] = v454;
                                        if (((int)(NativeSupport.raw(41834, v453))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&3473522);
                                            v453 = v139.intern();
                                            v141 = NewGlobalRef(v453);
                                            v453 = sub_46EF4360ED20(env, 41834, v141);
                                        }
                                        hX.F[26] = v453;
                                        if (((int)(NativeSupport.raw(41835, v452))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&0x65000700180009);
                                            v452 = v143.intern();
                                            v145 = NewGlobalRef(v452);
                                            v452 = sub_46EF4360ED20(env, 41835, v145);
                                        }
                                        hX.F[27] = v452;
                                        if (((int)(NativeSupport.raw(41836, v451))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v451 = v147.intern();
                                            v149 = NewGlobalRef(v451);
                                            v451 = sub_46EF4360ED20(env, 41836, v149);
                                        }
                                        hX.F[28] = v451;
                                        if (((int)(NativeSupport.raw(41837, v450))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v450 = v151.intern();
                                            v153 = NewGlobalRef(v450);
                                            v450 = sub_46EF4360ED20(env, 41837, v153);
                                        }
                                        hX.F[29] = v450;
                                        if (((int)(NativeSupport.raw(41838, v449))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v155 = NativeSupport.newString(&0x800280027006B);
                                            v449 = v155.intern();
                                            v157 = NewGlobalRef(v449);
                                            v449 = sub_46EF4360ED20(env, 41838, v157);
                                        }
                                        hX.F[30] = v449;
                                        if (((int)(NativeSupport.raw(41839, v448))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&0x5A00280012001C);
                                            v448 = v159.intern();
                                            v161 = NewGlobalRef(v448);
                                            v448 = sub_46EF4360ED20(env, 41839, v161);
                                        }
                                        hX.F[31] = v448;
                                        if (((int)(NativeSupport.raw(41840, v447))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v163 = NativeSupport.newString(&0x760047005A000B);
                                            v447 = v163.intern();
                                            v165 = NewGlobalRef(v447);
                                            v447 = sub_46EF4360ED20(env, 41840, v165);
                                        }
                                        hX.F[32] = v447;
                                        if (((int)(NativeSupport.raw(41841, v446))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v167 = NativeSupport.newString(&0x2F003C0051002F);
                                            v446 = v167.intern();
                                            v169 = NewGlobalRef(v446);
                                            v446 = sub_46EF4360ED20(env, 41841, v169);
                                        }
                                        hX.F[33] = v446;
                                        if (((int)(NativeSupport.raw(41842, v445))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v171 = NativeSupport.newString(&0xB007D000D001D);
                                            v445 = v171.intern();
                                            v173 = NewGlobalRef(v445);
                                            v445 = sub_46EF4360ED20(env, 41842, v173);
                                        }
                                        hX.F[34] = v445;
                                        if (((int)(NativeSupport.raw(41843, v444))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v175 = NativeSupport.newString(&0x40001B00370062);
                                            v444 = v175.intern();
                                            v177 = NewGlobalRef(v444);
                                            v444 = sub_46EF4360ED20(env, 41843, v177);
                                        }
                                        hX.F[35] = v444;
                                        if (((int)(NativeSupport.raw(41844, v443))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v179 = NativeSupport.newString(&0x1E006B002F005F);
                                            v443 = v179.intern();
                                            v181 = NewGlobalRef(v443);
                                            v443 = sub_46EF4360ED20(env, 41844, v181);
                                        }
                                        hX.F[36] = v443;
                                        if (((int)(NativeSupport.raw(41845, v442))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v183 = NativeSupport.newString(&0x4D003F004C0069);
                                            v442 = v183.intern();
                                            v185 = NewGlobalRef(v442);
                                            v442 = sub_46EF4360ED20(env, 41845, v185);
                                        }
                                        hX.F[37] = v442;
                                        if (((int)(NativeSupport.raw(41846, v441))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v187 = NativeSupport.newString(&0x550069003E0059);
                                            v441 = v187.intern();
                                            v189 = NewGlobalRef(v441);
                                            v441 = sub_46EF4360ED20(env, 41846, v189);
                                        }
                                        hX.F[38] = v441;
                                        if (((int)(NativeSupport.raw(41847, v440))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v191 = NativeSupport.newString(&0x4F0045006C003E);
                                            v440 = v191.intern();
                                            v193 = NewGlobalRef(v440);
                                            v440 = sub_46EF4360ED20(env, 41847, v193);
                                        }
                                        hX.F[39] = v440;
                                        if (((int)(NativeSupport.raw(41848, v439))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(&0x71007800490059);
                                            v439 = v195.intern();
                                            v197 = NewGlobalRef(v439);
                                            v439 = sub_46EF4360ED20(env, 41848, v197);
                                        }
                                        hX.F[40] = v439;
                                        if (((int)(NativeSupport.raw(41849, v438))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v199 = NativeSupport.newString(&0x6A007000630056);
                                            v438 = v199.intern();
                                            v201 = NewGlobalRef(v438);
                                            v438 = sub_46EF4360ED20(env, 41849, v201);
                                        }
                                        hX.F[41] = v438;
                                        if (((int)(NativeSupport.raw(41850, v437))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v203 = NativeSupport.newString(&0x5A0065001F0074);
                                            v437 = v203.intern();
                                            v205 = NewGlobalRef(v437);
                                            v437 = sub_46EF4360ED20(env, 41850, v205);
                                        }
                                        hX.F[42] = v437;
                                        if (((int)(NativeSupport.raw(41851, v436))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v436 = v207.intern();
                                            v209 = NewGlobalRef(v436);
                                            v436 = sub_46EF4360ED20(env, 41851, v209);
                                        }
                                        hX.F[43] = v436;
                                        if (((int)(NativeSupport.raw(41852, v435))) != 0) {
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
                                            v211 = NativeSupport.newString(&0x75003500180054);
                                            v435 = v211.intern();
                                            v213 = NewGlobalRef(v435);
                                            v435 = sub_46EF4360ED20(env, 41852, v213);
                                        }
                                        hX.F[44] = v435;
                                        if (((int)(NativeSupport.raw(41853, v434))) != 0) {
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
                                            v215 = NativeSupport.newString(&0x17006500740014);
                                            v434 = v215.intern();
                                            v217 = NewGlobalRef(v434);
                                            v434 = sub_46EF4360ED20(env, 41853, v217);
                                        }
                                        hX.F[45] = v434;
                                        if (((int)(NativeSupport.raw(41854, v433))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v219 = NativeSupport.newString(stack);
                                            v433 = v219.intern();
                                            v221 = NewGlobalRef(v433);
                                            v433 = sub_46EF4360ED20(env, 41854, v221);
                                        }
                                        hX.F[46] = v433;
                                        if (((int)(NativeSupport.raw(41855, v432))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v223 = NativeSupport.newString(stack);
                                            v432 = v223.intern();
                                            v225 = NewGlobalRef(v432);
                                            v432 = sub_46EF4360ED20(env, 41855, v225);
                                        }
                                        hX.F[47] = v432;
                                        if (((int)(NativeSupport.raw(41856, v431))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v227 = NativeSupport.newString(stack);
                                            v431 = v227.intern();
                                            v229 = NewGlobalRef(v431);
                                            v431 = sub_46EF4360ED20(env, 41856, v229);
                                        }
                                        hX.F[48] = v431;
                                        if (((int)(NativeSupport.raw(41857, v430))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v231 = NativeSupport.newString(stack);
                                            v430 = v231.intern();
                                            v233 = NewGlobalRef(v430);
                                            v430 = sub_46EF4360ED20(env, 41857, v233);
                                        }
                                        hX.F[49] = v430;
                                        if (((int)(NativeSupport.raw(41858, v429))) != 0) {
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
                                            v235 = NativeSupport.newString(&0x7003F00160048);
                                            v429 = v235.intern();
                                            v237 = NewGlobalRef(v429);
                                            v429 = sub_46EF4360ED20(env, 41858, v237);
                                        }
                                        hX.F[50] = v429;
                                        if (((int)(NativeSupport.raw(41859, v428))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v239 = NativeSupport.newString(stack);
                                            v428 = v239.intern();
                                            v241 = NewGlobalRef(v428);
                                            v428 = sub_46EF4360ED20(env, 41859, v241);
                                        }
                                        hX.F[51] = v428;
                                        if (((int)(NativeSupport.raw(41860, v427))) != 0) {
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
                                            v243 = NativeSupport.newString(stack);
                                            v427 = v243.intern();
                                            v245 = NewGlobalRef(v427);
                                            v427 = sub_46EF4360ED20(env, 41860, v245);
                                        }
                                        hX.F[52] = v427;
                                        if (((int)(NativeSupport.raw(41861, v426))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v247 = NativeSupport.newString(stack);
                                            v426 = v247.intern();
                                            v249 = NewGlobalRef(v426);
                                            v426 = sub_46EF4360ED20(env, 41861, v249);
                                        }
                                        hX.F[53] = v426;
                                        if (((int)(NativeSupport.raw(41862, v425))) != 0) {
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
                                            v251 = NativeSupport.newString(stack);
                                            v425 = v251.intern();
                                            v253 = NewGlobalRef(v425);
                                            v425 = sub_46EF4360ED20(env, 41862, v253);
                                        }
                                        hX.F[54] = v425;
                                        if (((int)(NativeSupport.raw(41863, v424))) != 0) {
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
                                            v255 = NativeSupport.newString(stack);
                                            v424 = v255.intern();
                                            v257 = NewGlobalRef(v424);
                                            v424 = sub_46EF4360ED20(env, 41863, v257);
                                        }
                                        hX.F[55] = v424;
                                        if (((int)(NativeSupport.raw(41864, v423))) != 0) {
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
                                            v259 = NativeSupport.newString(&0x7000190060002F);
                                            v423 = v259.intern();
                                            v261 = NewGlobalRef(v423);
                                            v423 = sub_46EF4360ED20(env, 41864, v261);
                                        }
                                        hX.F[56] = v423;
                                        if (((int)(NativeSupport.raw(41865, v422))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v263 = NativeSupport.newString(stack);
                                            v422 = v263.intern();
                                            v265 = NewGlobalRef(v422);
                                            v422 = sub_46EF4360ED20(env, 41865, v265);
                                        }
                                        hX.F[57] = v422;
                                        if (((int)(NativeSupport.raw(41866, v421))) != 0) {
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
                                            v267 = NativeSupport.newString(stack);
                                            v421 = v267.intern();
                                            v269 = NewGlobalRef(v421);
                                            v421 = sub_46EF4360ED20(env, 41866, v269);
                                        }
                                        hX.F[58] = v421;
                                        if (((int)(NativeSupport.raw(41867, v420))) != 0) {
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
                                            v271 = NativeSupport.newString(stack);
                                            v420 = v271.intern();
                                            v273 = NewGlobalRef(v420);
                                            v420 = sub_46EF4360ED20(env, 41867, v273);
                                        }
                                        hX.F[59] = v420;
                                        if (((int)(NativeSupport.raw(41868, v419))) != 0) {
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
                                            v275 = NativeSupport.newString(&0xB00310002005F);
                                            v419 = v275.intern();
                                            v277 = NewGlobalRef(v419);
                                            v419 = sub_46EF4360ED20(env, 41868, v277);
                                        }
                                        hX.F[60] = v419;
                                        if (((int)(NativeSupport.raw(41869, v418))) != 0) {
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
                                            v279 = NativeSupport.newString(&0x48007F0053004C);
                                            v418 = v279.intern();
                                            v281 = NewGlobalRef(v418);
                                            v418 = sub_46EF4360ED20(env, 41869, v281);
                                        }
                                        hX.F[61] = v418;
                                        if (((int)(NativeSupport.raw(41870, v417))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v283 = NativeSupport.newString(stack);
                                            v417 = v283.intern();
                                            v285 = NewGlobalRef(v417);
                                            v417 = sub_46EF4360ED20(env, 41870, v285);
                                        }
                                        hX.F[62] = v417;
                                        if (((int)(NativeSupport.raw(41871, v416))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v287 = NativeSupport.newString(stack);
                                            v416 = v287.intern();
                                            v289 = NewGlobalRef(v416);
                                            v416 = sub_46EF4360ED20(env, 41871, v289);
                                        }
                                        hX.F[63] = v416;
                                        if (((int)(NativeSupport.raw(41872, v415))) != 0) {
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
                                            v291 = NativeSupport.newString(&0x2B0073007E004D);
                                            v415 = v291.intern();
                                            v293 = NewGlobalRef(v415);
                                            v415 = sub_46EF4360ED20(env, 41872, v293);
                                        }
                                        hX.F[64] = v415;
                                        if (((int)(NativeSupport.raw(41873, v414))) != 0) {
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
                                            v295 = NativeSupport.newString(stack);
                                            v414 = v295.intern();
                                            v297 = NewGlobalRef(v414);
                                            v414 = sub_46EF4360ED20(env, 41873, v297);
                                        }
                                        hX.F[65] = v414;
                                        if (((int)(NativeSupport.raw(41874, v413))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v299 = NativeSupport.newString(stack);
                                            v413 = v299.intern();
                                            v301 = NewGlobalRef(v413);
                                            v413 = sub_46EF4360ED20(env, 41874, v301);
                                        }
                                        hX.F[66] = v413;
                                        if (((int)(NativeSupport.raw(41875, v412))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v303 = NativeSupport.newString(stack);
                                            v412 = v303.intern();
                                            v305 = NewGlobalRef(v412);
                                            v412 = sub_46EF4360ED20(env, 41875, v305);
                                        }
                                        hX.F[67] = v412;
                                        if (((int)(NativeSupport.raw(41876, v411))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v307 = NativeSupport.newString(stack);
                                            v411 = v307.intern();
                                            v309 = NewGlobalRef(v411);
                                            v411 = sub_46EF4360ED20(env, 41876, v309);
                                        }
                                        hX.F[68] = v411;
                                        if (((int)(NativeSupport.raw(41877, v410))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v311 = NativeSupport.newString(stack);
                                            v410 = v311.intern();
                                            v313 = NewGlobalRef(v410);
                                            v410 = sub_46EF4360ED20(env, 41877, v313);
                                        }
                                        hX.F[69] = v410;
                                        if (((int)(NativeSupport.raw(41878, v409))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v315 = NativeSupport.newString(stack);
                                            v409 = v315.intern();
                                            v317 = NewGlobalRef(v409);
                                            v409 = sub_46EF4360ED20(env, 41878, v317);
                                        }
                                        hX.F[70] = v409;
                                        if (((int)(NativeSupport.raw(41879, v408))) != 0) {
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
                                            v319 = NativeSupport.newString(stack);
                                            v408 = v319.intern();
                                            v321 = NewGlobalRef(v408);
                                            v408 = sub_46EF4360ED20(env, 41879, v321);
                                        }
                                        hX.F[71] = v408;
                                        if (((int)(NativeSupport.raw(41880, v407))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v323 = NativeSupport.newString(stack);
                                            v407 = v323.intern();
                                            v325 = NewGlobalRef(v407);
                                            v407 = sub_46EF4360ED20(env, 41880, v325);
                                        }
                                        hX.F[72] = v407;
                                        if (((int)(NativeSupport.raw(41881, v406))) != 0) {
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
                                            v327 = NativeSupport.newString(&0x57001D001B0018);
                                            v406 = v327.intern();
                                            v329 = NewGlobalRef(v406);
                                            v406 = sub_46EF4360ED20(env, 41881, v329);
                                        }
                                        hX.F[73] = v406;
                                        if (((int)(NativeSupport.raw(41882, v405))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v331 = NativeSupport.newString(stack);
                                            v405 = v331.intern();
                                            v333 = NewGlobalRef(v405);
                                            v405 = sub_46EF4360ED20(env, 41882, v333);
                                        }
                                        hX.F[74] = v405;
                                        if (((int)(NativeSupport.raw(41883, v404))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v335 = NativeSupport.newString(stack);
                                            v404 = v335.intern();
                                            v337 = NewGlobalRef(v404);
                                            v404 = sub_46EF4360ED20(env, 41883, v337);
                                        }
                                        hX.F[75] = v404;
                                        if (((int)(NativeSupport.raw(41884, v403))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v339 = NativeSupport.newString(stack);
                                            v403 = v339.intern();
                                            v341 = NewGlobalRef(v403);
                                            v403 = sub_46EF4360ED20(env, 41884, v341);
                                        }
                                        hX.F[76] = v403;
                                        if (((int)(NativeSupport.raw(41885, v402))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v343 = NativeSupport.newString(stack);
                                            v402 = v343.intern();
                                            v345 = NewGlobalRef(v402);
                                            v402 = sub_46EF4360ED20(env, 41885, v345);
                                        }
                                        hX.F[77] = v402;
                                        if (((int)(NativeSupport.raw(41886, v401))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v347 = NativeSupport.newString(stack);
                                            v401 = v347.intern();
                                            v349 = NewGlobalRef(v401);
                                            v401 = sub_46EF4360ED20(env, 41886, v349);
                                        }
                                        hX.F[78] = v401;
                                        if (((int)(NativeSupport.raw(41887, v400))) != 0) {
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
                                            v351 = NativeSupport.newString(&0xD00150062006A);
                                            v400 = v351.intern();
                                            v353 = NewGlobalRef(v400);
                                            v400 = sub_46EF4360ED20(env, 41887, v353);
                                        }
                                        hX.F[79] = v400;
                                        if (((int)(NativeSupport.raw(41888, v399))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v355 = NativeSupport.newString(stack);
                                            v399 = v355.intern();
                                            v357 = NewGlobalRef(v399);
                                            v399 = sub_46EF4360ED20(env, 41888, v357);
                                        }
                                        hX.F[80] = v399;
                                        if (((int)(NativeSupport.raw(41889, v398))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v359 = NativeSupport.newString(stack);
                                            v398 = v359.intern();
                                            v361 = NewGlobalRef(v398);
                                            v398 = sub_46EF4360ED20(env, 41889, v361);
                                        }
                                        hX.F[81] = v398;
                                        if (((int)(NativeSupport.raw(41890, v397))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v363 = NativeSupport.newString(stack);
                                            v397 = v363.intern();
                                            v365 = NewGlobalRef(v397);
                                            v397 = sub_46EF4360ED20(env, 41890, v365);
                                        }
                                        hX.F[82] = v397;
                                        if (((int)(NativeSupport.raw(41891, v396))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v367 = NativeSupport.newString(stack);
                                            v396 = v367.intern();
                                            v369 = NewGlobalRef(v396);
                                            v396 = sub_46EF4360ED20(env, 41891, v369);
                                        }
                                        hX.F[83] = v396;
                                        if (((int)(NativeSupport.raw(41892, v395))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v371 = NativeSupport.newString(stack);
                                            v395 = v371.intern();
                                            v373 = NewGlobalRef(v395);
                                            v395 = sub_46EF4360ED20(env, 41892, v373);
                                        }
                                        hX.F[84] = v395;
                                        if (((int)(NativeSupport.raw(41893, v394))) != 0) {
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
                                            v375 = NativeSupport.newString(stack);
                                            v394 = v375.intern();
                                            v377 = NewGlobalRef(v394);
                                            v394 = sub_46EF4360ED20(env, 41893, v377);
                                        }
                                        hX.F[85] = v394;
                                        if (((int)(NativeSupport.raw(41894, v393))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v379 = NativeSupport.newString(stack);
                                            v393 = v379.intern();
                                            v381 = NewGlobalRef(v393);
                                            v393 = sub_46EF4360ED20(env, 41894, v381);
                                        }
                                        hX.F[86] = v393;
                                        if (((int)(NativeSupport.raw(41895, v392))) != 0) {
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
                                            v383 = NativeSupport.newString(stack);
                                            v392 = v383.intern();
                                            v385 = NewGlobalRef(v392);
                                            v392 = sub_46EF4360ED20(env, 41895, v385);
                                        }
                                        hX.F[87] = v392;
                                        if (((int)(NativeSupport.raw(41896, v391))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v387 = NativeSupport.newString(stack);
                                            v391 = v387.intern();
                                            v389 = NewGlobalRef(v391);
                                            v391 = sub_46EF4360ED20(env, 41896, v389);
                                        }
                                        hX.F[88] = v391;
                                        return;
                                    }
        }
                                // label LABEL_184:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v470 = v63.intern();
                            v65 = NewGlobalRef(v470);
                            v470 = sub_46EF4360ED20(env, 41817, v65);
                            if (hX.J != 0) {
                                // goto LABEL_48;
                            }
                        }
                        // goto LABEL_184;
                    }
                }
                // goto LABEL_184;
            }
        }
        // goto LABEL_184;
    }

    // native EA: 0x46ef3af5af10  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class n(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = hX.m(arg0);
        v54 = v53;
        if (hX.F == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hX.F.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hX.F[0] == 0) || (v15 = hX.F[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hX.F[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hX.class == 0) {
            // goto LABEL_41;
        }
        if (hX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hX.J == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hX.class, hX.J);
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
        if (hX.class == 0) {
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
        if (hX.class == 0) {
            // goto LABEL_41;
        }
        if (hX.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hX.class, hX.F);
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

    // native EA: 0x46ef3af5b6f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef3af5bb70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field h(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hX.class == 0) {
            // goto LABEL_4;
        }
        if (hX.g == 0) {
            // goto LABEL_4;
        }
        v30 = hX.g(arg0);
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
                if (hX.class == 0) {
                    // goto LABEL_4;
                }
                if (hX.h == 0) {
                    // goto LABEL_4;
                }
                v30 = hX.h(v30);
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

    // native EA: 0x46ef3af5bf50  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field o(long arg0, long arg1) {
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

        if (hX.class == 0) {
            // goto LABEL_4;
        }
        if (hX.m == 0) {
            // goto LABEL_4;
        }
        v150 = hX.m(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hX.F == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hX.F == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hX.F.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hX.F[0] != 0) {
            v16 = hX.F[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hX.J == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hX.J == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hX.J.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hX.J[0] != 0) {
                        v150 = hX.J[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hX.J[0] != 0) {
                            v150 = hX.J[0].substring(v151);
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
                            if (hX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hX.n == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hX.n(v150);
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
                            if (hX.J[0] != 0) {
                                v150 = hX.J[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hX.J[0] != 0) {
                                    v150 = hX.J[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hX.J[0] != 0) {
                                        v150 = hX.J[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hX.n(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hX.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hX.g(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hX.F == 0) {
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
                                                if (hX.F == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hX.F[(int)v151] = v124;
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
                                                        if (hX.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hX.h == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hX.h(v150);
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
                                            if (hX.J[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hX.J[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(41897, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 41897, v94);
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
                                                if (((int)(NativeSupport.raw(41898, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 41898, v148);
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
                                            if (hX.J[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hX.J[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hX.J[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hX.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hX.n == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hX.n(&0xC254CA66A314);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hX.J[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hX.class == 0) {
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
        v108 = hX.F[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hX.F[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hX.F[0].getKey();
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

    // native EA: 0x46ef3af5df30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method g(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef3af5e6b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hX.class == 0) {
            // goto LABEL_4;
        }
        if (hX.g == 0) {
            // goto LABEL_4;
        }
        v37 = hX.g(arg0);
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
                if (hX.class == 0) {
                    // goto LABEL_4;
                }
                if (hX.h == 0) {
                    // goto LABEL_4;
                }
                v37 = hX.h(v37);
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

    // native EA: 0x46ef3af5eb10  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method p(long arg0, long arg1) {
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

        if (hX.class == 0) {
            // goto LABEL_4;
        }
        if (hX.m == 0) {
            // goto LABEL_4;
        }
        v315 = hX.m(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hX.F == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hX.F == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hX.F.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hX.F[0] == 0) || (v16 = hX.F[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hX.F[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hX.F[0] != 0) {
                v315 = hX.F[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.J == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.J == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.J.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.J[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.J[0].substring(v316);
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
        if (hX.class == 0) {
            // goto LABEL_4;
        }
        if (hX.n == 0) {
            // goto LABEL_4;
        }
        v315 = hX.n(v315);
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
        if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.J[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.J[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.J[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.J[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.J[0].substring(v316);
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
                if (hX.class == 0) {
                    // goto LABEL_4;
                }
                if (hX.n == 0) {
                    // goto LABEL_4;
                }
                v315 = hX.n(v315);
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
        if (hX.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hX.g == 0) {
                // goto LABEL_4;
            }
            v315 = hX.g(&AbstractMap.SimpleImmutableEntry.J[0]);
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
            if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.J[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(41899, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 41899, v105);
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
            if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.J[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hX.n(&0xC254CA66A314);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.J[0].getInterfaces();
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
                            if (hX.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hX.h == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hX.h(v315);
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
                        if (hX.F == 0) {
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
                        if (hX.F == 0) {
                            // goto LABEL_289;
                        }
                        hX.F[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(41900, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 41900, v172);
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
                        if (((int)(NativeSupport.raw(41901, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 41901, v197);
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
                        if (hX.F[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hX.F[0].getName();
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
                        if (hX.F[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hX.F[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.J[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.J[0][0];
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
                                if (((int)(NativeSupport.raw(41902, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 41902, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.J[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.J[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.J[0].toString();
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
                        if (hX.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hX.n == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hX.n(&0xC254CA66A314);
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
            if (hX.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.F == 0) {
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
        if (Class.F == 0) {
            // goto LABEL_289;
        }
        Class.F[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3af62030  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle d(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 212)) > 0x25) || (, !(_bittest64(&0x2000800041, (int)(v139 + 44))))) {
            if (hX.class == 0) {
                // goto LABEL_18;
            }
            if (hX.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (hX.p == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, hX.class, hX.p, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (hX.F == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, hX.class, hX.F);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (hX.m == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, hX.class, hX.m, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 222) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 200) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (hX.class == 0) {
            // goto LABEL_18;
        }
        if (hX.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hX.class, hX.o, arg4);
        v20 = env;
        if (hX.F == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, hX.class, hX.F);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (hX.m == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, hX.class, hX.m, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 235:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 218:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 212:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(41903, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 41903, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(41904, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 41904, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(41905, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 41905, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef3af63e50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object d(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = hX.d(arg0);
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

    // native EA: 0x46ef3af644d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hX.class == 0) {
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
        if (hX.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "d");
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
        if (((int)(NativeSupport.raw(41906, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 41906, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(41907, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 41907, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(41908, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 41908, v79);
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
            super.<init>(v86, hX.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3af65680  (()V)
    // lift confidence: low
    private static void _66cd9ebade905c638123dae8dc3c7231() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v65;
            int v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v88;
            long v93;
            long v94;
            long v96;
            long v101;
            long v102;
            long v104;
            long v108;
            long v111;
            int v112;
            long v116;
            int v117;
            long v125;
            long v130;
            long v132;
            long v133;
            long v135;
            long v146;
            long v147;
            long v149;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            int v170;
            int v179;
            int v184;
            int v186;
            int v188;
            long v190;
            int v191;
            long v193;
            int v194;
            long v196;
            int v197;
            long v199;
            int v200;
            int v202;
            int v206;
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v213;
            int v214;
            long v215;
            int v216;
            long v217;
            int v218;
            long v219;
            int v220;
            long v221;
            int v226;
            long v233;
            long v238;
            long v240;
            long v242;
            long v243;
            long v245;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            int v266;
            int v269;
            long v278;
            long v285;
            long v286;
            long v287;
            long v288;
            long v292;
            long v293;
            long v306;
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
            int v365;
            int v368;
            Object[] v369 = new Object[2];
            Object[] v371 = new Object[2];
            Object[] v373 = new Object[2];
            Object[] v375 = new Object[2];
            Object[] v376 = new Object[4];
            Object[] v378 = new Object[4];
            Object[] v379 = new Object[6];
            Object[] v380 = new Object[109];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v285 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v285 == 0) {
            // goto LABEL_317;
        }
        v285 = v285.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Xy == 0) {
            // goto LABEL_4;
        }
        v285 = odd.Xy(v285);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hX.class == 0) {
            // goto LABEL_4;
        }
        if (hX.b == 0) {
            // goto LABEL_4;
        }
        hX.b = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v285 = 89;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v285 = new Object[(int)v285];
        if (v285 == 0) {
            // goto LABEL_4;
        }
        if (hX.F == 0) {
            // goto LABEL_4;
        }
        hX.F = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v285 = 89;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v285 = new String[(int)v285];
        if (v285 == 0) {
            // goto LABEL_4;
        }
        if (hX.J == 0) {
            // goto LABEL_4;
        }
        hX.J = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hX.d == 0) {
            // goto LABEL_4;
        }
        hX.d();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hX.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = hX.b ^ 0x5872685B76AD;
        if (((int)(NativeSupport.raw(41909, v318))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v318 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v318);
            v24 = sub_46EF4360ED20(env, 41909, v44);
        }
        v285 = Cipher.getInstance(v24);
        v286 = (int)(((int)(v285 >>> 32)) >>> 32);
        v286 = 2;
        if (((int)(NativeSupport.raw(41910, v317))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v317 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v317);
            v29 = sub_46EF4360ED20(env, 41910, v47);
        }
        v287.m256i_i64[0] = v29;
        v287.m256i_i64[0] = SecretKeyFactory.getInstance(v287);
        v287.m256i_i32[2] = 8;
        v33 = new byte[8];
        v287.m256i_i64[1] = v33;
        if (v33 != 0) {
            v287.m256i_i64[2] = v33;
            v287.m256i_i32[6] = 0;
            v35 = HIBYTE(hX.b);
            v288 = (int)(((int)(v35 >>> 32)) >>> 32);
            v306 = (byte)v35;
            v288 = (byte)v35;
            if ((v287.m256i_i32[6] >= v33.length) || (v287.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v287.m256i_u32[6], 1, v288);
            do {
                v287.m256i_i64[2] = v287.m256i_i64[1];
                v287.m256i_i32[6] = 1;
                v288 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v287.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v52 = v287.m256i_i64[1].length;
                if ((v287.m256i_i32[6] >= v52) || (v287.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                if (0 >= 0xFF) {
                    v368 = *v287.m256i_i8;
                    *v287.m256i_i8 = v368;
                } else {
                    v49 = 0 + 1;
                }
                v287.m256i_i32[4] = ++v39;
                v287.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = new DESKeySpec();
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v287.m256i_u64[2]) = *(v287.m256i_u64[1]);
            v287.m256i_i64[1] = v287.m256i_i64[3];
            v287.m256i_i64[2] = v287.m256i_i64[3];
            v287.m256i_i64[3] = v287.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v287.m256i_i64[0] = v287.m256i_i64[0].generateSecret(v287.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v287.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v59;
            v287.m256i_i32[6] = 8;
            v287.m256i_i64[3] = new byte[8];
            if (v287.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v285.init(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(41911, v316))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v77 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v316 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v316);
                v64 = sub_46EF4360ED20(env, 41911, v79);
            }
            v286 = -1;
            if (((int)(NativeSupport.raw(41913, v315))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v80 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v315 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v315);
                v65 = sub_46EF4360ED20(env, 41913, v82);
            }
            v287.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_317;
            }
            v286 = v64.getBytes(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v287.m256i_i64[0] = v286;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v286 = v285.doFinal(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hX.class == 0) {
                // goto LABEL_4;
            }
            if (hX.a == 0) {
                // goto LABEL_4;
            }
            v286 = hX.a(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v286 == 0) {
                // goto LABEL_317;
            }
            v286 = v286.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (hX.class == 0) {
                // goto LABEL_4;
            }
            if (hX.g == 0) {
                // goto LABEL_4;
            }
            hX.g = v286;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v88 = new HashMap();
            if (v88 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hX.class == 0) {
                // goto LABEL_4;
            }
            if (hX.z == 0) {
                // goto LABEL_4;
            }
            hX.z = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(41914, v314))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v94 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v314 = v94.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v96 = NewGlobalRef(v314);
                v93 = sub_46EF4360ED20(env, 41914, v96);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v285 = Cipher.getInstance(v93);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v286 = (int)(((int)(v285 >>> 32)) >>> 32);
            v286 = 2;
            if (((int)(NativeSupport.raw(41916, v313))) != 0) {
            } else {
                __rdtsc();
                v102 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v313 = v102.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v104 = NewGlobalRef(v313);
                v101 = sub_46EF4360ED20(env, 41916, v104);
            }
            v287.m256i_i64[0] = v101;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[0] = SecretKeyFactory.getInstance(v287);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v287.m256i_i32[2] = 8;
            v108 = new byte[8];
            v287.m256i_i64[1] = v108;
            if (v108 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v108;
            v287.m256i_i32[6] = 0;
            v288 = __PAIR64__((int)(v35 >>> 32), v306);
            if ((v287.m256i_i32[6] >= v108.length) || (v287.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_318;
            }
            NativeSupport.setByteArrayRegion(v108, v287.m256i_u32[6], 1, v288);
            do {
                v287.m256i_i64[2] = v287.m256i_i64[1];
                v287.m256i_i32[6] = 1;
                v116 = ((long)(v23 << 8)) >> 56;
                v288 = (int)(((int)(v116 >>> 32)) >>> 32);
                v288 = (byte)v116;
                if (v287.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v117 = v287.m256i_i64[1].length;
                if ((v287.m256i_i32[6] >= v117) || (v287.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                if (v76 >= 0xFF) {
                    v365 = *v287.m256i_i8;
                    *v287.m256i_i8 = v365;
                } else {
                    ++v76;
                }
                v287.m256i_i32[4] = ++v112;
                v287.m256i_i32[6] = 8;
                v111 = 8 + 8;
                v292 = 0;
            } while (v111 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = new DESKeySpec();
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v287.m256i_u64[2]) = *(v287.m256i_u64[1]);
            v287.m256i_i64[1] = v287.m256i_i64[3];
            v287.m256i_i64[2] = v287.m256i_i64[3];
            v287.m256i_i64[3] = v287.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v287.m256i_i64[0] = v287.m256i_i64[0].generateSecret(v287.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v125 = new IvParameterSpec();
            v287.m256i_i64[1] = v125;
            if (v125 == 0) {
                // goto LABEL_4;
            }
            v287.m256i_i64[2] = v125;
            v287.m256i_i32[6] = 8;
            v287.m256i_i64[3] = new byte[8];
            if (v287.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v287.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v287.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v285 == 0) {
                // goto LABEL_317;
            }
            v285.init(v286);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v285 = 52;
            v130 = new long[52];
            if (v130 == 0) {
                // goto LABEL_4;
            }
            v285 = 0;
            if (((int)(NativeSupport.raw(41917, v312))) != 0) {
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
                v133 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v312 = v133.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v135 = NewGlobalRef(v312);
                v132 = sub_46EF4360ED20(env, 41917, v135);
            }
            v285 = sub_46EF4360F510(env, v132);
            v286 = 0;
            v287.m256i_i32[0] = 8;
            // label LABEL_178:
            v293 = v285;
            v292 = 8;
            if (v132 == 0) {
                // goto LABEL_317;
            }
            v285 = v132.substring(v286);
            if (((int)(NativeSupport.raw(41925, v311))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v147 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v311 = v147.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v149 = NewGlobalRef(v311);
                v146 = sub_46EF4360ED20(env, 41925, v149);
            }
            if (v285 != 0) {
                v285 = v285.getBytes(v146);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v286 = 0;
                v287.m256i_i64[0] = v285;
                v287.m256i_i32[2] = 0;
                if (v285 != 0) {
                    if ((v287.m256i_i32[2] < v285.length) && (v287.m256i_i32[2] >= 0)) {
                        v153 = GetPrimitiveArrayCritical(v285, 0);
                        v287.m256i_i32[0] = *(v153 + v287.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v285, v153, 2);
                        v287.m256i_i64[0] = ((long)v287.m256i_u32[0]) << 56;
                        v287.m256i_i64[1] = v285;
                        v287.m256i_i32[4] = 1;
                        if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                            v155 = GetPrimitiveArrayCritical(v285, 0);
                            v287.m256i_i32[2] = *(v155 + v287.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v285, v155, 2);
                            v287.m256i_i64[2] = 2;
                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 48;
                            v287.m256i_i64[1] = v285;
                            if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                v157 = GetPrimitiveArrayCritical(v285, 0);
                                v287.m256i_i32[2] = *(v157 + v287.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v285, v157, 2);
                                v287.m256i_i64[2] = 3;
                                v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 40;
                                v287.m256i_i64[1] = v285;
                                if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                    v159 = GetPrimitiveArrayCritical(v285, 0);
                                    v287.m256i_i32[2] = *(v159 + v287.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v285, v159, 2);
                                    v287.m256i_i64[2] = 4;
                                    v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 32;
                                    v287.m256i_i64[1] = v285;
                                    if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                        v161 = GetPrimitiveArrayCritical(v285, 0);
                                        v287.m256i_i32[2] = *(v161 + v287.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v285, v161, 2);
                                        v287.m256i_i64[2] = 5;
                                        v287.m256i_i64[0] = (int)(v287.m256i_i32[2] << 24);
                                        v287.m256i_i64[1] = v285;
                                        if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                            v163 = GetPrimitiveArrayCritical(v285, 0);
                                            v287.m256i_i32[2] = *(v163 + v287.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v285, v163, 2);
                                            v287.m256i_i64[2] = 6;
                                            v287.m256i_i64[0] = v287.m256i_u8[8] << 16;
                                            v287.m256i_i64[1] = v285;
                                            if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                v165 = GetPrimitiveArrayCritical(v285, 0);
                                                v287.m256i_i32[2] = *(v165 + v287.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v285, v165, 2);
                                                v287.m256i_i64[2] = 7;
                                                v287.m256i_i64[0] = (int)(v287.m256i_i16[4] << 8);
                                                v287.m256i_i64[1] = v285;
                                                if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                    v167 = GetPrimitiveArrayCritical(v285, 0);
                                                    v287.m256i_i32[2] = *(v167 + v287.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v285, v167, 2);
                                                    v287.m256i_i64[0] = v287.m256i_u8[8];
                                                    v287.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                    v287.m256i_i64[0] = v287.m256i_i64[2];
                                                    v287.m256i_i32[2] = 8;
                                                    v169 = new byte[8];
                                                    v287.m256i_i64[1] = v169;
                                                    if (v169 != 0) {
                                                        v170 = 0 + 1;
                                                        while (1) {
                                                            v306 = v292;
                                                            v293 = v293;
                                                            v287.m256i_i64[2] = v169;
                                                            v287.m256i_i32[6] = 0;
                                                            v288 = (int)(SHIBYTE(v287.m256i_i64[1]));
                                                            v184 = jni_558(env);
                                                            if (v287.m256i_i32[6] >= v184) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v169, v287.m256i_u32[6], 1, v288, String.class);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 1;
                                                            v288 = (int)(SBYTE6(v287.m256i_i64[1]));
                                                            v186 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v186) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 2;
                                                            v288 = (int)(SBYTE5(v287.m256i_i64[1]));
                                                            v188 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v188) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 3;
                                                            v190 = (int)(v287.m256i_i64[1] >>> 32);
                                                            v190 = SBYTE4(v287.m256i_i64[1]);
                                                            v191 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v190);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 4;
                                                            v193 = v287.m256i_i64[1] >> 24;
                                                            v193 = SBYTE3(v287.m256i_i64[1]);
                                                            v194 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v194) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v193);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 5;
                                                            v196 = v287.m256i_i64[1] >> 16;
                                                            v196 = SBYTE2(v287.m256i_i64[1]);
                                                            v197 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v197) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v196);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 6;
                                                            v199 = v287.m256i_i64[1] >> 8;
                                                            v199 = SBYTE1(v287.m256i_i64[1]);
                                                            v200 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v200) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v199);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 7;
                                                            v288 = (int)(((int)(v287.m256i_i64[1] >>> 32)) >>> 32);
                                                            v288 = (byte)v287.m256i_i64[1];
                                                            v202 = v287.m256i_i64[1].length;
                                                            if ((v287.m256i_i32[6] >= v202) || (v287.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                            v287.m256i_i64[1] = v285;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v287.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v287.m256i_i64[1] = v287.m256i_i64[1].doFinal(v287.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v287.m256i_i32[4] = 0;
                                                            if (v287.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v206 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[4] >= v206) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v207 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[2] = *(v207 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v207, 2);
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u32[2]) << 56;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v287.m256i_i32[6] = 1;
                                                            v208 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v208) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v209 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v209 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v209, 2);
                                                            v287.m256i_i64[3] = 2;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 48;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v210 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v210) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v211 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v211 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v211, 2);
                                                            v287.m256i_i64[3] = 3;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 40;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v212 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v212) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v213 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v213 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v213, 2);
                                                            v287.m256i_i64[3] = 4;
                                                            v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 32;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v214 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v214) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v215 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v215 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v215, 2);
                                                            v287.m256i_i64[3] = 5;
                                                            v287.m256i_i64[1] = (int)(v287.m256i_i32[4] << 24);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v216 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v216) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v217 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v217 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v217, 2);
                                                            v287.m256i_i64[3] = 6;
                                                            v287.m256i_i64[1] = v287.m256i_u8[16] << 16;
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v218 = v287.m256i_i64[1].length;
                                                            if (v287.m256i_i32[6] >= v218) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v219 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v219 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v219, 2);
                                                            v287.m256i_i64[3] = 7;
                                                            v287.m256i_i64[1] = (int)(v287.m256i_i16[8] << 8);
                                                            v287.m256i_i64[2] = v287.m256i_i64[1];
                                                            v220 = v287.m256i_i64[1].length;
                                                            if ((v287.m256i_i32[6] >= v220) || (v287.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v221 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                            v287.m256i_i32[4] = *(v221 + v287.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v221, 2);
                                                            v287.m256i_i64[3] = 255;
                                                            v287.m256i_i64[1] = v287.m256i_u8[16];
                                                            *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                            v287.m256i_i64[0] = v287.m256i_i64[2];
                                                            if (v292 >= 0xFF) {
                                                            } else {
                                                                v226 = v292 + 1;
                                                            }
                                                            if (v287.m256i_i32[2] != 0) {
                                                                if (v130 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v286) >= v130.length) || (((int)v286) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v130, (int)v286, 1, v287.m256i_i64[0], Cipher.class);
                                                                v285 = v306;
                                                                v286 = v293;
                                                                if (((int)v306) < ((int)v293)) {
                                                                    if (v226 == 255) {
                                                                    } else {
                                                                        v266 = v226 + 1;
                                                                    }
                                                                    v286 = v306;
                                                                    v269 = v306 + 8;
                                                                    v287.m256i_i32[0] = v306 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(41929, v310))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v238 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v310 = v238.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v240 = NewGlobalRef(v310);
                                                                    v233 = sub_46EF4360ED20(env, 41929, v240);
                                                                }
                                                                v285 = sub_46EF4360F510(env, v233);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v285 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v233) >= v285.length) || (((int)v233) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v130, (int)v233, 1, v287.m256i_i64[0], String.class);
                                                                v285 = v306;
                                                                v286 = v293;
                                                                if (((int)v306) >= ((int)v293)) {
                                                                    hX.j = v130;
                                                                    v278 = new ConcurrentHashMap();
                                                                    if (v278 != 0) {
                                                                        if (v278 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        hX.r = v278;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v226 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v226;
                                                            }
                                                            // label LABEL_269:
                                                            v292 = 0;
                                                            v293 = v293;
                                                            v286 = v306;
                                                            v179 = v306 + 8;
                                                            v287.m256i_i32[0] = v179;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v132 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v285 = v132.substring(v286);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(41933, v309))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v243 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v309 = v243.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v245 = NewGlobalRef(v309);
                                                                v242 = sub_46EF4360ED20(env, 41933, v245);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v285 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v285 = v285.getBytes(v242);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v286 = v170;
                                                            v287.m256i_i64[0] = v285;
                                                            v287.m256i_i32[2] = 0;
                                                            if (v285 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            if (v287.m256i_i32[2] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v248 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[0] = *(v248 + v287.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v285, v248, 2);
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u32[0]) << 56;
                                                            v287.m256i_i64[1] = v285;
                                                            v287.m256i_i32[4] = 1;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v250 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v250, 2);
                                                            v287.m256i_i64[2] = 2;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 48;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v252 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v252, 2);
                                                            v287.m256i_i64[2] = 3;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 40;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v254 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v254, 2);
                                                            v287.m256i_i64[2] = 4;
                                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 32;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v256 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v256, 2);
                                                            v287.m256i_i64[2] = 5;
                                                            v287.m256i_i64[0] = (int)(v287.m256i_i32[2] << 24);
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v258 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v258, 2);
                                                            v287.m256i_i64[2] = 6;
                                                            v287.m256i_i64[0] = v287.m256i_u8[8] << 16;
                                                            v287.m256i_i64[1] = v285;
                                                            if (v287.m256i_i32[4] >= v285.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v287.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v260 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v260, 2);
                                                            v287.m256i_i64[2] = 7;
                                                            v287.m256i_i64[0] = (int)(v287.m256i_i16[4] << 8);
                                                            v287.m256i_i64[1] = v285;
                                                            if ((v287.m256i_i32[4] >= v285.length) || (v287.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v262 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v262, 2);
                                                            *v287.m256i_i8 = v287.m256i_u8[8] | ((int)v287.m256i_u64[0]);
                                                            *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                            v287.m256i_i64[0] = v287.m256i_i64[2];
                                                            v287.m256i_i32[2] = 8;
                                                            v287.m256i_i64[1] = new byte[8];
                                                            v170 = v170 + 1;
                                                            if (v287.m256i_i64[1] == 0) {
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
                    // goto LABEL_305;
                }
            }
            // label LABEL_317:
            // label LABEL_318:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
