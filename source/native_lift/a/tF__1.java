package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/tF
public class tF implements CJf {

    private String w; // Ljava/lang/String;
    private int T; // I
    private boolean n; // Z
    private boolean r; // Z
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    // native EA: 0x46ef406a3970  ((La/C0E;)V)
    // lift confidence: medium
    public void f(C0E arg0) {
            long v10;
            long v12;
            long v16;
            long v20;
            long v24;
            long v30;
            long v34;
            long v38;
            long v42;
            long v48;
            long v52;
            long v56;
            long v60;
            long v67;
            long v69;
            long v76;
            long v81;
            long v91;
            long v93;
            long v99;
            long v101;
            long v105;
            long v109;
            long v113;
            long v120;
            long v122;
            long v129;
            long v134;
            long v144;
            long v146;
            long v152;
            long v155;
            long v157;
            long v163;
            long v168;
            long v179;
            long v181;
            long v187;
            long v190;
            long v192;
            long v198;
            long v212;
            long v214;
            long v220;
            long v227;
            long v229;
            long v230;
            long v231;
            long v233;
            long v234;

        v10 = tF.a ^ 0x20E8C05EE2CF;
        v230 = 14347;
        v231 = tF.a ^ 0x2E67FFA77914AAAC;
        if (((int)(NativeSupport.raw(19396, v227))) == 0) {
            v120 = Object.lookup();
            return;
            v122 = new Class[3];
            v122[0] = MethodHandles.Lookup.class;
            v122[1] = String.class;
            v122[2] = MethodType.class;
            v129 = MethodType.methodType();
            v234 = v120.findStatic();
            return;
            v134 = new Class[2];
            v134[0] = Integer.TYPE;
            v134[1] = Long.TYPE;
            v144 = MethodType.methodType();
            v146 = new Object[3];
            v146[0] = v120;
            v146[1] = "n";
            v146[2] = v144;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v152 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(env, 19396, v152);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v229 = kd.q(arg0);
        self.w = v229;
        v230 = 18636;
        v231 = tF.a ^ 0x26FC119D785F5A6A;
        if (((int)(NativeSupport.raw(19399, v227))) == 0) {
            v155 = Object.lookup();
            return;
            v157 = new Class[3];
            v157[0] = MethodHandles.Lookup.class;
            v157[1] = String.class;
            v157[2] = MethodType.class;
            v163 = MethodType.methodType();
            return;
            v233 = v155.findStatic();
            return;
            v168 = new Class[2];
            v168[0] = Integer.TYPE;
            v168[1] = Long.TYPE;
            v179 = MethodType.methodType();
            v181 = new Object[3];
            v181[0] = v155;
            v181[1] = "n";
            v181[2] = v179;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(env, 19399, v187);
        }
        v30 = new Object[2];
        v34 = Integer.valueOf();
        v30[0] = v34;
        v38 = Long.valueOf();
        v30[1] = v38;
        v42 = InternalUtil.invokeSpread();
        v231 = 0;
        v229 = kd.q(arg0);
        self.T = (int)v229;
        v230 = 20971;
        v231 = tF.a ^ 0x5502F67ACE0DC348;
        if (((int)(NativeSupport.raw(19402, v227))) == 0) {
            v190 = Object.lookup();
            return;
            v192 = new Class[3];
            v192[0] = MethodHandles.Lookup.class;
            v192[1] = String.class;
            v192[2] = MethodType.class;
            v198 = MethodType.methodType();
            return;
            v190.findStatic();
            return;
            v233 = new Class[2];
            v233[0] = Integer.TYPE;
            v233[1] = Long.TYPE;
            v212 = MethodType.methodType();
            v214 = new Object[3];
            v214[0] = v190;
            v214[1] = "n";
            v214[2] = v212;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v220 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(env, 19402, v220);
        }
        v48 = new Object[2];
        v52 = Integer.valueOf();
        v48[0] = v52;
        v56 = Long.valueOf();
        v48[1] = v56;
        v60 = InternalUtil.invokeSpread();
        v231 = 0;
        v229 = kd.y(arg0);
        self.n = (int)v229;
        v230 = 3605;
        v231 = tF.a ^ 0x7B15EEE1C5669CB7;
        if (((int)(NativeSupport.raw(19405, v227))) == 0) {
            v67 = Object.lookup();
            return;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v76 = MethodType.methodType();
            return;
            v67.findStatic();
            return;
            v81 = new Class[2];
            v81[0] = Integer.TYPE;
            v81[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v67;
            v93[1] = "n";
            v93[2] = v91;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(env, 19405, v99);
        }
        v101 = new Object[2];
        v105 = Integer.valueOf();
        v101[0] = v105;
        v109 = Long.valueOf();
        v101[1] = v109;
        v113 = InternalUtil.invokeSpread();
        v231 = 0;
        v229 = kd.y(arg0);
        self.r = (int)v229;
    }

    // native EA: 0x46ef406a6460  (()La/C0E;)
    // lift confidence: low
    public C0E Z() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v28;
            long v30;
            long v37;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v65;
            long v66;
            long v70;
            long v74;
            long v78;
            long v82;
            long v86;
            long v90;
            long v94;
            long v101;
            long v105;
            long v107;
            long v108;
            long v111;
            long v114;
            long v120;
            long v121;
            long v125;
            long v127;
            long v129;
            long v136;
            long v138;
            long v144;
            long v145;
            long v150;
            long v152;
            long v155;
            long v156;
            long v158;
            long v159;
            long v161;
            long v163;
            long v169;
            long v174;
            long v184;
            long v186;
            long v192;
            long v194;
            long v200;
            long v205;
            long v209;
            long v210;
            long v214;
            long v216;
            long v218;
            long v224;
            long v226;
            long v228;
            long v233;
            long v234;
            long v238;
            long v239;
            long v243;
            long v245;
            long v252;
            long v257;
            long v266;
            long v268;
            long v274;
            long v279;
            long v285;
            long v290;
            long v293;
            long v298;
            long v302;
            long v310;
            long v312;
            long v318;
            long v322;
            long v326;
            long v334;
            long v336;
            long v342;
            long v348;
            long v358;
            long v360;
            long v366;
            long v368;
            long v372;
            long v376;
            long v380;
            long v388;
            long v391;
            long v397;
            long v398;
            long v399;
            long v400;
            long v402;
            long v403;
            long v404;

        v8 = tF.a ^ 0x277E8F81DE17;
        if (((int)(NativeSupport.raw(19400, v397))) == 0) {
            v28 = Object.lookup();
            return null;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            v28.findStatic();
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v28;
            v56[1] = "a";
            v56[2] = v54;
            v397 = InternalUtil.invokeMethodHandle();
            v397 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v397);
            v397 = sub_46EF4360ED20(a1, 19400, v62);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v398 = (int)(v20.booleanValue());
        v24 = new C0E();
        if (v24 == 0) {
            return null;
        }
        if (v24 == 0) {
            // goto LABEL_229;
        }
        super.<init>();
        if (((int)v398) != 0) {
            return null;
        }
        if (self == 0) {
            v107 = env;
            if (NullPointerException.class == 0) {
                v108 = NativeSupport.raw(a1);
                // label LABEL_111:
                v111 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                        if ((v108 instanceof Pl) != 0) {
                            // label LABEL_216:
                            // label LABEL_217:
                            if (((int)(NativeSupport.raw(19408, v397))) == 0) {
                                v243 = Object.lookup();
                                return null;
                                v245 = new Class[3];
                                v245[0] = MethodHandles.Lookup.class;
                                v245[1] = String.class;
                                v245[2] = MethodType.class;
                                v252 = MethodType.methodType();
                                return null;
                                v243.findStatic();
                                return null;
                                v257 = new Class[3];
                                v257[0] = Object.class;
                                v257[1] = Long.TYPE;
                                v257[2] = Long.TYPE;
                                v266 = MethodType.methodType();
                                v268 = new Object[3];
                                v268[0] = v243;
                                v268[1] = "a";
                                v268[2] = v266;
                                v397 = InternalUtil.invokeMethodHandle();
                                v397 = InternalUtil.spreadOf();
                                v274 = NewGlobalRef(v397);
                                v397 = sub_46EF4360ED20(a1, 19408, v274);
                            }
                            v228 = new Object[3];
                            v228[0] = v108;
                            v233 = Long.valueOf();
                            v228[1] = v233;
                            v234 = Long.valueOf();
                            v228[2] = v234;
                            v238 = InternalUtil.invokeSpread();
                            if (v238 == 0) {
                                // goto LABEL_229;
                            }
                            v239 = env;
                            // label LABEL_233:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_232:
                        v239 = env;
                        // goto LABEL_233;
                    }
                    if (((int)(NativeSupport.raw(19404, v397))) != 0) {
                        // label LABEL_114:
                        v65 = env;
                        v114 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v114[0] = v108;
                        if (Long.class == 0) {
                            // goto LABEL_157;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_157;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_157;
                        }
                        v120 = Long.valueOf();
                        v114[1] = v120;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_157;
                        }
                        v121 = Long.valueOf();
                        v114[2] = v121;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_157;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_157;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_157;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_157;
                        }
                        v125 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_157;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_157;
                        }
                        if (v125 != 0) {
                            Throw();
                            // goto LABEL_157;
                        }
                        // goto LABEL_263;
                        // label LABEL_213:
                        v159 = NativeSupport.raw(a1);
                        // goto LABEL_214;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_157;
                    }
                    if (lookup == 0) {
                        // goto LABEL_157;
                    }
                    v127 = Object.lookup();
                    // goto LABEL_157;
                    v65 = env;
                    if (Class.class == 0) {
                        // goto LABEL_213;
                    }
                    v129 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v65 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_213;
                    }
                    NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
                    v65 = env;
                    if (String.class == 0) {
                        // goto LABEL_213;
                    }
                    NativeSupport.raw(a1, v129, 1, String.class);
                    v65 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_213;
                    }
                    NativeSupport.raw(a1, v129, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_157;
                    }
                    v136 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_157;
                    }
                    // goto LABEL_157;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_157;
                    }
                    v138 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_262;
                    }
                    v388 = NativeSupport.raw(a1, "d");
                    v127.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_157;
                    }
                    v144 = env;
                    v145 = NativeSupport.raw(a1, 3, Class.class, 0, v388, v136, MethodHandles.Lookup.class, v397);
                    v144 = env;
                    NativeSupport.raw(a1, v145, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_152;
                    }
                    v150 = env;
                    if (Long.TYPE == 0) {
                        v156 = NativeSupport.raw(a1);
                        // goto LABEL_282;
                    }
                    v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v145[1] = v152;
                    v145[2] = Long.TYPE;
                    // label LABEL_152:
                    // label LABEL_282:
                    if ((v156 instanceof Pl) == 0) {
                        v239 = env;
                        // goto LABEL_233;
                    }
                    // goto LABEL_217;
                    v144 = env;
                    v279 = NativeSupport.raw(a1, 3, Object.class, 0, v145);
                    v279[0] = v127;
                    v279[1] = "a";
                    v279[2] = v155;
                    v397 = InternalUtil.invokeMethodHandle();
                    v397 = InternalUtil.spreadOf();
                    v285 = NewGlobalRef(v397);
                    v397 = sub_46EF4360ED20(a1, 19404, v285);
                    // goto LABEL_114;
                    // goto LABEL_152;
                    v156 = NativeSupport.raw(a1);
                    // goto LABEL_282;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
        }
        // label LABEL_110:
        v108 = NativeSupport.exceptionOccurred();
        // goto LABEL_111;
        if (v156 == 0) {
            // goto LABEL_79;
        }
        v399 = 14347;
        v400 = tF.a ^ 0x2E67FFA77914AAAC;
        if (((int)(NativeSupport.raw(19407, v397))) != 0) {
            // goto LABEL_57;
        }
        if (Object.class == 0) {
            // goto LABEL_157;
        }
        if (lookup == 0) {
            // goto LABEL_157;
        }
        v158 = Object.lookup();
        // goto LABEL_157;
        v65 = env;
        if (Class.class == 0) {
            // goto LABEL_213;
        }
        v194 = NativeSupport.raw(a1, 3, Class.class, 0);
        v65 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
        v65 = env;
        if (String.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v194, 1, String.class);
        v65 = env;
        if (MethodType.class == 0) {
            // goto LABEL_213;
        }
        NativeSupport.raw(a1, v194, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_157;
        }
        v200 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        // goto LABEL_157;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_157;
        }
        v138 = env;
        if (self.findStatic == 0) {
            // label LABEL_262:
            v159 = NativeSupport.raw(a1);
            // goto LABEL_214;
        }
        v391 = NativeSupport.raw(a1, "a");
        v404 = v158.findStatic();
        // goto LABEL_157;
        v65 = env;
        if (Class.class == 0) {
            // goto LABEL_213;
        }
        v205 = NativeSupport.raw(a1, 2, Class.class, 0, v391, v200, MethodHandles.Lookup.class, v397);
        if (Integer.class == 0) {
            // goto LABEL_157;
        }
        v209 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_273;
        }
        v210 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v205[0] = v210;
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        v209 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_273;
        }
        v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v205[1] = v214;
        if (MethodType.class == 0) {
            // goto LABEL_157;
        }
        v216 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        v65 = env;
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        v218 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
        v218[0] = v158;
        v218[1] = "n";
        v218[2] = v216;
        if (InternalUtil.class == 0) {
            // goto LABEL_157;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_157;
        }
        v397 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_157;
        }
        v397 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        v224 = NewGlobalRef(v397);
        v397 = sub_46EF4360ED20(a1, 19407, v224);
        // label LABEL_57:
        v65 = env;
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        v66 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_157;
        }
        if (Integer.class == 0) {
            // goto LABEL_157;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_157;
        }
        v70 = Integer.valueOf();
        v66[0] = v70;
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        if (Long.class == 0) {
            // goto LABEL_157;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_157;
        }
        v74 = Long.valueOf();
        v66[1] = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_157;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_157;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_157;
        }
        v78 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (self == 0) {
            v209 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_273:
                v159 = NativeSupport.raw(a1);
                // label LABEL_214:
                v226 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v159, Pl.class)) != 0) {
                        // goto LABEL_216;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
        }
        if (tF.class == 0) {
            // goto LABEL_157;
        }
        if (self.w == 0) {
            // goto LABEL_157;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_157;
        }
        if (C0E.class == 0) {
            // goto LABEL_157;
        }
        if (self.R == 0) {
            // goto LABEL_157;
        }
        if (v24 == 0) {
            // label LABEL_263:
            v209 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_157;
            // goto LABEL_273;
        }
        v24.R(v78);
        if (NativeSupport.hasException()) {
            // label LABEL_157:
            v159 = NativeSupport.exceptionOccurred();
            // goto LABEL_214;
        }
        // label LABEL_79:
        v399 = 18636;
        v400 = tF.a ^ 0x26FC119D785F5A6A;
        if (((int)(NativeSupport.raw(19409, v397))) == 0) {
            v161 = Object.lookup();
            return null;
            v163 = new Class[3];
            v163[0] = MethodHandles.Lookup.class;
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v169 = MethodType.methodType();
            return null;
            v404 = v161.findStatic();
            return null;
            v174 = new Class[2];
            v174[0] = Integer.TYPE;
            v174[1] = Long.TYPE;
            v184 = MethodType.methodType();
            v186 = new Object[3];
            v186[0] = v161;
            v186[1] = "n";
            v186[2] = v184;
            v397 = InternalUtil.invokeMethodHandle();
            v397 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v397);
            v397 = sub_46EF4360ED20(a1, 19409, v192);
        }
        v82 = new Object[2];
        v86 = Integer.valueOf();
        v82[0] = v86;
        v90 = Long.valueOf();
        v82[1] = v90;
        v94 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        v400 = self.T;
        v400 = Integer.valueOf(v400);
        if (v24 == 0) {
            // label LABEL_229:
            // label LABEL_230:
            return null;
        }
        v24.n(v94);
        v399 = 20971;
        v400 = tF.a ^ 0x5502F67ACE0DC348;
        if (((int)(NativeSupport.raw(19410, v397))) == 0) {
            v402 = Object.lookup();
            return null;
            v290 = new Class[3];
            v293 = env;
            NativeSupport.raw(a1, v290, 0, MethodHandles.Lookup.class);
            v290[1] = String.class;
            v290[2] = MethodType.class;
            v298 = MethodType.methodType();
            v402 = v402.findStatic();
            return null;
            v302 = new Class[2];
            v302[0] = Integer.TYPE;
            v302[1] = Long.TYPE;
            v310 = MethodType.methodType();
            v312 = new Object[3];
            v312[0] = v402;
            v312[1] = "n";
            v312[2] = v310;
            v397 = InternalUtil.invokeMethodHandle();
            v397 = InternalUtil.spreadOf();
            v318 = NewGlobalRef(v397);
            v397 = sub_46EF4360ED20(a1, 19410, v318);
        }
        v101 = new Object[2];
        v105 = Integer.valueOf();
        v101[0] = v105;
        v322 = Long.valueOf();
        v101[1] = v322;
        v326 = InternalUtil.invokeSpread();
        v400 = self.n;
        v400 = Boolean.valueOf(v400);
        if (v24 == 0) {
            // goto LABEL_387;
        }
        v24.z(v326);
        v399 = 3605;
        v400 = tF.a ^ 0x7B15EEE1C5669CB7;
        if (((int)(NativeSupport.raw(19411, v397))) == 0) {
            v334 = Object.lookup();
            return null;
            v336 = new Class[3];
            v336[0] = MethodHandles.Lookup.class;
            v336[1] = String.class;
            v336[2] = MethodType.class;
            v342 = MethodType.methodType();
            return null;
            v403 = v334.findStatic();
            return null;
            v348 = new Class[2];
            v348[0] = Integer.TYPE;
            v348[1] = Long.TYPE;
            v358 = MethodType.methodType();
            v360 = new Object[3];
            v360[0] = v334;
            v360[1] = "n";
            v360[2] = v358;
            v397 = InternalUtil.invokeMethodHandle();
            v397 = InternalUtil.spreadOf();
            v366 = NewGlobalRef(v397);
            v397 = sub_46EF4360ED20(a1, 19411, v366);
        }
        v368 = new Object[2];
        v372 = Integer.valueOf();
        v368[0] = v372;
        v376 = Long.valueOf();
        v368[1] = v376;
        v380 = InternalUtil.invokeSpread();
        v400 = self.r;
        v400 = Boolean.valueOf(v400);
        if (v24 != 0) {
            v24.z(v380);
            return null;
        }
        // label LABEL_387:
        // goto LABEL_230;
    }

    public tF(String arg0, int arg1, boolean arg2) {
        // non-native constructor; body in original jar
    }

    public tF(String arg0, int arg1, boolean arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    public tF(CNg arg0, int arg1, boolean arg2) {
        // non-native constructor; body in original jar
    }

    public tF(CNg arg0, int arg1, boolean arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef406ab040  ((La/Pg;)Z)
    // lift confidence: low
    public boolean H(Pg arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x2, ExceptionCheck x351, ExceptionClear x61, ExceptionOccurred x115, GetBooleanField x4, GetIntField x4, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x76, IsInstanceOf x55, IsSameObject x1, NewGlobalRef x33, NewObjectArray x131, NewStringUTF x66, PopLocalFrame x5, SetObjectArrayElement x377, Throw x23, ThrowNew x26
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef406bffe0  (()Ljava/lang/String;)
    // lift confidence: high
    public String d() {
            return self.w;
    }

    // native EA: 0x46ef406c00e0  (()I)
    // lift confidence: high
    public int w() {
            return self.T;
    }

    // native EA: 0x46ef406c01e0  (()Z)
    // lift confidence: high
    public boolean E() {
            return (self.n != 0);
    }

    // native EA: 0x46ef406c02e0  (()Z)
    // lift confidence: high
    public boolean M() {
            return (self.r != 0);
    }

    // native EA: 0x46ef406c03e0  ((Ljava/lang/String;)V)
    // lift confidence: high
    public void c(String arg0) {
        self.w = arg0;
    }

    // native EA: 0x46ef406c04d0  ((I)V)
    // lift confidence: high
    public void Z(int arg0) {
        self.T = arg0;
    }

    // native EA: 0x46ef406c05c0  ((Z)V)
    // lift confidence: high
    public void R(boolean arg0) {
        self.n = arg0;
    }

    // native EA: 0x46ef406c06b0  ((Z)V)
    // lift confidence: high
    public void A(boolean arg0) {
        self.r = arg0;
    }

    // native EA: 0x46ef406c07a0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v28;
            long v35;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            long v64;
            long v66;
            long v72;
            long v76;
            long v77;
            long v83;
            long v84;
            long v88;
            byte v97;
            long v99;
            long v100;
            long v102;
            long v103;
            long v107;
            long v108;
            long v114;
            long v115;
            long v119;
            long v121;
            long v122;
            byte v123;
            long v127;
            long v128;
            long v131;
            long v133;
            long v134;
            long v140;
            long v141;
            long v145;
            long v147;
            long v148;
            long v150;
            long v157;
            long v159;
            long v164;
            long v165;
            long v170;
            long v172;
            long v175;
            long v176;
            long v179;
            long v181;
            long v188;
            long v193;
            long v202;
            long v204;
            long v210;
            long v214;
            long v217;
            long v221;
            long v223;
            long v228;
            long v229;
            long v234;
            long v236;
            long v240;
            long v241;
            long v244;
            long v249;
            long v250;
            long v254;
            long v255;
            long v258;
            long v260;
            long v267;
            long v272;
            long v281;
            long v283;
            long v290;
            long v293;
            long v297;
            long v299;
            long v304;
            long v305;
            long v310;
            long v312;
            long v315;
            long v316;
            long v319;
            long v324;
            long v325;
            long v329;
            long v331;
            long v333;
            long v334;
            long v339;
            long v340;
            long v346;
            long v347;
            long v351;
            long v353;
            long v354;
            long v356;
            long v363;
            long v368;
            long v377;
            long v379;
            long v385;
            long v389;
            long v390;
            long v394;
            long v395;
            long v399;
            long v401;
            long v408;
            long v413;
            long v422;
            long v424;
            long v431;
            long v434;
            long v438;
            long v440;
            long v445;
            long v446;
            long v451;
            long v453;
            long v456;
            long v457;
            long v460;
            long v462;
            long v469;
            long v474;
            long v483;
            long v485;
            long v492;
            long v493;
            long v497;
            long v499;
            long v506;
            long v511;
            long v520;
            long v522;
            long v529;
            long v531;
            long v533;
            long v536;
            long v538;
            long v539;
            long v543;
            long v544;
            long v550;
            long v551;
            long v555;
            long v557;
            long v558;
            long v560;
            long v566;
            long v570;
            long v576;
            long v580;
            long v586;
            long v590;
            long v593;
            long v597;
            long v599;
            long v604;
            long v605;
            long v610;
            long v612;
            long v616;
            long v618;
            long v624;
            long v628;
            long v633;
            long v634;
            long v636;
            long v638;
            long v645;
            long v650;
            long v659;
            long v661;
            long v667;
            long v669;
            long v675;
            long v681;
            long v683;
            long v686;
            long v687;
            long v690;
            long v693;
            long v697;
            long v701;
            long v706;
            long v707;
            long v708;
            long v709;

        v9 = tF.a ^ 0x394BEDE56D94;
        if (((int)(NativeSupport.raw(19412, v706))) == 0) {
            v26 = Object.lookup();
            return false;
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v35 = MethodType.methodType();
            v26.findStatic();
            v43 = new Class[2];
            v49 = GetStaticObjectField(Long.class);
            v43[0] = v49;
            v43[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v26;
            v54[1] = "a";
            v54[2] = v52;
            v706 = InternalUtil.invokeMethodHandle();
            v706 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v706);
            v706 = sub_46EF4360ED20(a1, 19412, v60);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v707 = (int)(v21.booleanValue());
        if (v707 == 0) {
            v708 = 0;
            // goto LABEL_51;
        }
        if (arg0 == self) {
            return false;
        }
        v708 = v707;
        // label LABEL_51:
        if ((arg0 instanceof tF) == 0) {
            // label LABEL_63:
            // goto LABEL_64;
        }
        if (v707 == 0) {
            v708 = 0;
            // goto LABEL_82;
        }
        v707 = arg0.B(self);
        if (NativeSupport.hasException()) {
            v64 = NativeSupport.exceptionOccurred();
            v66 = env;
            if ((NativeSupport.raw(a1, v64, Pl.class)) == 0) {
                if ((v64 instanceof Pl) == 0) {
                    // goto LABEL_633;
                }
                // goto LABEL_197;
            }
            // goto LABEL_121;
            // goto LABEL_390;
        }
        if (((int)v707) == 0) {
            return false;
        }
        v708 = v707;
        if (tF.class == 0) {
            // goto LABEL_334;
        }
        if (self.w == 0) {
            // goto LABEL_334;
        }
        v707 = self.w();
        if (NativeSupport.hasException()) {
            // goto LABEL_334;
        }
        v708 = arg0.w();
        if (((int)v707) != ((int)v708)) {
            return false;
        }
        // label LABEL_82:
        if (self != 0) {
            v707 = (int)(self.E());
            v709 = v707;
            if (v707 == 0) {
                // label LABEL_97:
                if (arg0 != 0) {
                    v708 = (int)(arg0.M());
                    if (((int)v707) != ((int)v708)) {
                        return false;
                    }
                    v707 = self.d();
                    v707 = arg0.d();
                    if ((v707 != 0) && (v707 == 0)) {
                        return false;
                    }
                    if (v707 != 0) {
                        v707 = v707.equals(v707);
                        return false;
                    } else {
                        v538 = env;
                        if (NullPointerException.class == 0) {
                            v539 = NativeSupport.raw(a1);
                            // label LABEL_543:
                            v131 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_632;
                            }
                            if ((NativeSupport.raw(a1, v539, Pl.class)) == 0) {
                                // goto LABEL_633;
                            }
                            if (((int)(NativeSupport.raw(19461, v706))) != 0) {
                                // label LABEL_546:
                                v543 = env;
                                v544 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v544[0] = v539;
                                v550 = Long.valueOf();
                                v544[1] = v550;
                                v551 = Long.valueOf();
                                v544[2] = v551;
                                v555 = InternalUtil.invokeSpread();
                                if (v555 != 0) {
                                    Throw();
                                } else {
                                    v683 = env;
                                    if (NullPointerException.class == 0) {
                                        v558 = NativeSupport.raw(a1);
                                        // goto LABEL_622;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // goto LABEL_562;
                                // goto LABEL_621;
                            }
                            // label LABEL_562:
                            v558 = NativeSupport.exceptionOccurred();
                            // label LABEL_622:
                            v131 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_632;
                            }
                            if ((NativeSupport.raw(a1, v558, Pl.class)) == 0) {
                                // goto LABEL_633;
                            }
                            // label LABEL_625:
                            if (((int)(NativeSupport.raw(19466, v706))) == 0) {
                                v636 = Object.lookup();
                                return false;
                                v638 = new Class[3];
                                v638[0] = MethodHandles.Lookup.class;
                                v638[1] = String.class;
                                v638[2] = MethodType.class;
                                v645 = MethodType.methodType();
                                return false;
                                v636.findStatic();
                                return false;
                                v650 = new Class[3];
                                v650[0] = Object.class;
                                v650[1] = Long.TYPE;
                                v650[2] = Long.TYPE;
                                v659 = MethodType.methodType();
                                v661 = new Object[3];
                                v661[0] = v636;
                                v661[1] = "a";
                                v661[2] = v659;
                                v706 = InternalUtil.invokeMethodHandle();
                                v706 = InternalUtil.spreadOf();
                                v667 = NewGlobalRef(v706);
                                v706 = sub_46EF4360ED20(a1, 19466, v667);
                            }
                            v628 = new Object[3];
                            v628[0] = v558;
                            v633 = Long.valueOf();
                            v628[1] = v633;
                            v634 = Long.valueOf();
                            v628[2] = v634;
                            v681 = InternalUtil.invokeSpread();
                            if (v681 != 0) {
                                // goto LABEL_262;
                            }
                            // label LABEL_64:
                            return false;
                            v543 = env;
                            if (Class.class == 0) {
                                // goto LABEL_621;
                            }
                            v590 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v543 = env;
                            // label LABEL_621:
                            v558 = NativeSupport.raw(a1);
                            // goto LABEL_622;
                            NativeSupport.raw(a1, v590, 2, v593);
                            if (methodType == 0) {
                                // goto LABEL_562;
                            }
                            v597 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_562;
                            }
                            // goto LABEL_562;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_562;
                            }
                            v599 = env;
                            if (self.findStatic == 0) {
                                v558 = NativeSupport.raw(a1);
                                // goto LABEL_622;
                            }
                            v701 = NativeSupport.raw(a1, "d");
                            v557.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_562;
                            }
                            v604 = env;
                            v605 = NativeSupport.raw(a1, 3, Class.class, 0, v701, v597, MethodHandles.Lookup.class, v706);
                            v604 = env;
                            NativeSupport.raw(a1, v605, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_619;
                            }
                            v610 = env;
                            if (Long.TYPE == 0) {
                                v624 = NativeSupport.raw(a1);
                                // goto LABEL_685;
                            }
                            v612 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v605[1] = v612;
                            v605[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_619;
                            }
                            v616 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_619;
                            }
                            v604 = env;
                            v618 = NativeSupport.raw(a1, 3, Object.class, 0, v605);
                            v618[0] = v557;
                            v618[1] = "a";
                            v618[2] = v616;
                            v706 = InternalUtil.invokeMethodHandle();
                            v706 = InternalUtil.spreadOf();
                            v686 = NewGlobalRef(v706);
                            v706 = sub_46EF4360ED20(a1, 19461, v686);
                            // goto LABEL_546;
                            // label LABEL_619:
                            v624 = NativeSupport.exceptionOccurred();
                            // label LABEL_685:
                            if ((v624 instanceof Pl) == 0) {
                                // goto LABEL_687;
                            }
                            // goto LABEL_625;
                            v624 = NativeSupport.raw(a1);
                            // goto LABEL_685;
                            // label LABEL_620:
                            NativeSupport.exceptionOccurred();
                            // goto LABEL_391;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v539 = NativeSupport.exceptionOccurred();
                    // goto LABEL_543;
                    // label LABEL_326:
                    // goto LABEL_64;
                } else {
                    v394 = env;
                    if (NullPointerException.class == 0) {
                        v395 = NativeSupport.raw(a1);
                        // goto LABEL_396;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v395 = NativeSupport.exceptionOccurred();
                // label LABEL_396:
                v131 = env;
                if (Pl.class == 0) {
                    // goto LABEL_632;
                }
                if ((NativeSupport.raw(a1, v395, Pl.class)) == 0) {
                    // goto LABEL_633;
                }
                if (((int)(NativeSupport.raw(19450, v706))) != 0) {
                    // goto LABEL_316;
                }
                v399 = Object.lookup();
                return false;
                v401 = new Class[3];
                v401[0] = MethodHandles.Lookup.class;
                v401[1] = String.class;
                v401[2] = MethodType.class;
                v408 = MethodType.methodType();
                return false;
                v399.findStatic();
                return false;
                v413 = new Class[3];
                v413[0] = Object.class;
                v413[1] = Long.TYPE;
                v413[2] = Long.TYPE;
                v422 = MethodType.methodType();
                v424 = new Object[3];
                v424[0] = v399;
                v424[1] = "a";
                v424[2] = v422;
                v706 = InternalUtil.invokeMethodHandle();
                v706 = InternalUtil.spreadOf();
                v385 = NewGlobalRef(v706);
                // goto LABEL_382;
            }
            if (0xCBEA451898907333 != 0) {
                v708 = 0xCBEA451898907333.E();
                if (((int)v395) != ((int)v708)) {
                    return false;
                }
                v708 = v707;
                if (self != 0) {
                    v707 = (int)(self.M());
                    // goto LABEL_97;
                } else {
                    v492 = env;
                    if (NullPointerException.class == 0) {
                        v493 = NativeSupport.raw(a1);
                        // goto LABEL_484;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v493 = NativeSupport.exceptionOccurred();
                // label LABEL_484:
                v131 = env;
                if (Pl.class == 0) {
                    // goto LABEL_632;
                }
                if ((NativeSupport.raw(a1, v493, Pl.class)) == 0) {
                    // goto LABEL_633;
                }
                if (((int)(NativeSupport.raw(19447, v706))) != 0) {
                    // goto LABEL_316;
                }
                v497 = Object.lookup();
                return false;
                v499 = new Class[3];
                v499[0] = MethodHandles.Lookup.class;
                v499[1] = String.class;
                v499[2] = MethodType.class;
                v506 = MethodType.methodType();
                return false;
                v497.findStatic();
                return false;
                v511 = new Class[3];
                v511[0] = Object.class;
                v511[1] = Long.TYPE;
                v511[2] = Long.TYPE;
                v520 = MethodType.methodType();
                v522 = new Object[3];
                v522[0] = v497;
                v522[1] = "a";
                v522[2] = v520;
                v706 = InternalUtil.invokeMethodHandle();
                v706 = InternalUtil.spreadOf();
                v385 = NewGlobalRef(v706);
                // goto LABEL_382;
            } else {
                v389 = env;
                if (NullPointerException.class == 0) {
                    v390 = NativeSupport.raw(a1);
                    // label LABEL_386:
                    v66 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_390;
                    }
                    if ((NativeSupport.raw(a1, v390, Pl.class)) == 0) {
                        if ((v390 instanceof Pl) == 0) {
                            // goto LABEL_633;
                        }
                        // label LABEL_314:
                        // label LABEL_315:
                        if (((int)(NativeSupport.raw(19441, v706))) != 0) {
                            // label LABEL_316:
                            v319 = new Object[3];
                            v319[0] = v390;
                            v324 = Long.valueOf();
                            v319[1] = v324;
                            v325 = Long.valueOf();
                            v319[2] = v325;
                            v329 = InternalUtil.invokeSpread();
                            if (v329 != 0) {
                                // goto LABEL_262;
                            }
                            // goto LABEL_326;
                        }
                        v331 = Object.lookup();
                        return false;
                        v356 = new Class[3];
                        v356[0] = MethodHandles.Lookup.class;
                        v356[1] = String.class;
                        v356[2] = MethodType.class;
                        v363 = MethodType.methodType();
                        return false;
                        v331.findStatic();
                        return false;
                        v368 = new Class[3];
                        v368[0] = Object.class;
                        v368[1] = Long.TYPE;
                        v368[2] = Long.TYPE;
                        v377 = MethodType.methodType();
                        v379 = new Object[3];
                        v379[0] = v331;
                        v379[1] = "a";
                        v379[2] = v377;
                        v706 = InternalUtil.invokeMethodHandle();
                        v706 = InternalUtil.spreadOf();
                        v385 = NewGlobalRef(v706);
                        // label LABEL_382:
                        v706 = sub_46EF4360ED20(a1, 19441, v385);
                        // goto LABEL_316;
                    }
                    // label LABEL_154:
                    if (((int)(NativeSupport.raw(19436, v706))) != 0) {
                        // goto LABEL_155;
                    }
                    // label LABEL_171:
                    v148 = NativeSupport.exceptionOccurred();
                    // label LABEL_312:
                    v131 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_632;
                    }
                    if ((NativeSupport.raw(a1, v148, Pl.class)) == 0) {
                        // goto LABEL_633;
                    }
                    // goto LABEL_314;
                    v133 = env;
                    if (Class.class == 0) {
                        // goto LABEL_311;
                    }
                    v290 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v133 = env;
                    // label LABEL_311:
                    v148 = NativeSupport.raw(a1);
                    // goto LABEL_312;
                    NativeSupport.raw(a1, v290, 2, v293);
                    if (methodType == 0) {
                        // goto LABEL_171;
                    }
                    v297 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_171;
                    }
                    // goto LABEL_171;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_171;
                    }
                    v299 = env;
                    if (self.findStatic == 0) {
                        v148 = NativeSupport.raw(a1);
                        // goto LABEL_312;
                    }
                    v693 = NativeSupport.raw(a1, "d");
                    v147.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_171;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_620;
                    }
                    v304 = env;
                    v305 = NativeSupport.raw(a1, 3, Class.class, 0, v693, v297, MethodHandles.Lookup.class, v706);
                    v304 = env;
                    NativeSupport.raw(a1, v305, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_310;
                    }
                    v310 = env;
                    if (Long.TYPE == 0) {
                        v316 = NativeSupport.raw(a1);
                        // goto LABEL_592;
                    }
                    v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v305[1] = v312;
                    v305[2] = Long.TYPE;
                    // label LABEL_310:
                    // label LABEL_592:
                    if ((v316 instanceof Pl) == 0) {
                        // goto LABEL_687;
                    }
                    // goto LABEL_315;
                    v304 = env;
                    v580 = NativeSupport.raw(a1, 3, Object.class, 0, v305);
                    v580[0] = v147;
                    v580[1] = "a";
                    v580[2] = v315;
                    v706 = InternalUtil.invokeMethodHandle();
                    v706 = InternalUtil.spreadOf();
                    v586 = NewGlobalRef(v706);
                    v706 = sub_46EF4360ED20(a1, 19436, v586);
                    // label LABEL_155:
                    v133 = env;
                    v134 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v134[0] = v316;
                    v140 = Long.valueOf();
                    v134[1] = v140;
                    v141 = Long.valueOf();
                    v134[2] = v141;
                    v145 = InternalUtil.invokeSpread();
                    if (v145 != 0) {
                        Throw();
                    } else {
                        v533 = env;
                        if (NullPointerException.class == 0) {
                            v148 = NativeSupport.raw(a1);
                            // goto LABEL_312;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_171;
                    // goto LABEL_311;
                    // goto LABEL_310;
                    v316 = NativeSupport.raw(a1);
                    // goto LABEL_592;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v390 = NativeSupport.exceptionOccurred();
            // goto LABEL_386;
        } else {
            v127 = env;
            if (NullPointerException.class == 0) {
                v128 = NativeSupport.raw(a1);
                // goto LABEL_152;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v128 = NativeSupport.exceptionOccurred();
        // label LABEL_152:
        v131 = env;
        if (Pl.class == 0) {
            // goto LABEL_632;
        }
        if ((NativeSupport.raw(a1, v128, Pl.class)) == 0) {
            // goto LABEL_633;
        }
        // goto LABEL_154;
        // goto LABEL_334;
        v333 = env;
        if (NullPointerException.class == 0) {
            v334 = NativeSupport.raw(a1);
            // label LABEL_335:
            v66 = env;
            if (Pl.class == 0) {
                // goto LABEL_390;
            }
            if ((NativeSupport.raw(a1, v334, Pl.class)) == 0) {
                if ((v334 instanceof Pl) == 0) {
                    // goto LABEL_633;
                }
                // label LABEL_450:
                // label LABEL_451:
                if (((int)(NativeSupport.raw(19433, v706))) != 0) {
                    // goto LABEL_316;
                }
                v460 = Object.lookup();
                return false;
                v462 = new Class[3];
                v462[0] = MethodHandles.Lookup.class;
                v462[1] = String.class;
                v462[2] = MethodType.class;
                v469 = MethodType.methodType();
                return false;
                v460.findStatic();
                return false;
                v474 = new Class[3];
                v474[0] = Object.class;
                v474[1] = Long.TYPE;
                v474[2] = Long.TYPE;
                v483 = MethodType.methodType();
                v485 = new Object[3];
                v485[0] = v460;
                v485[1] = "a";
                v485[2] = v483;
                v706 = InternalUtil.invokeMethodHandle();
                v706 = InternalUtil.spreadOf();
                v385 = NewGlobalRef(v706);
                // goto LABEL_382;
            }
            if (((int)(NativeSupport.raw(19430, v706))) != 0) {
                // label LABEL_338:
                v339 = env;
                v340 = NativeSupport.raw(a1, 3, Object.class, 0);
                v340[0] = v334;
                v346 = Long.valueOf();
                v340[1] = v346;
                v347 = Long.valueOf();
                v340[2] = v347;
                v351 = InternalUtil.invokeSpread();
                if (v351 != 0) {
                    Throw();
                } else {
                    v536 = env;
                    if (NullPointerException.class == 0) {
                        v354 = NativeSupport.raw(a1);
                        // goto LABEL_448;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_356;
                // goto LABEL_447;
            }
            // label LABEL_356:
            v354 = NativeSupport.exceptionOccurred();
            // label LABEL_448:
            v131 = env;
            if (Pl.class == 0) {
                // goto LABEL_632;
            }
            if ((NativeSupport.raw(a1, v354, Pl.class)) == 0) {
                // goto LABEL_633;
            }
            // goto LABEL_450;
            v339 = env;
            if (Class.class == 0) {
                // goto LABEL_447;
            }
            v431 = NativeSupport.raw(a1, 3, Class.class, 0);
            v339 = env;
            // label LABEL_447:
            v354 = NativeSupport.raw(a1);
            // goto LABEL_448;
            NativeSupport.raw(a1, v431, 2, v434);
            if (methodType == 0) {
                // goto LABEL_356;
            }
            v438 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            // goto LABEL_356;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_356;
            }
            v440 = env;
            if (self.findStatic == 0) {
                v354 = NativeSupport.raw(a1);
                // goto LABEL_448;
            }
            v697 = NativeSupport.raw(a1, "d");
            v353.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            if (Pl.class == 0) {
                // goto LABEL_620;
            }
            v445 = env;
            v446 = NativeSupport.raw(a1, 3, Class.class, 0, v697, v438, MethodHandles.Lookup.class, v706);
            v445 = env;
            NativeSupport.raw(a1, v446, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_446;
            }
            v451 = env;
            if (Long.TYPE == 0) {
                v457 = NativeSupport.raw(a1);
                // goto LABEL_672;
            }
            v453 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v446[1] = v453;
            v446[2] = Long.TYPE;
            // label LABEL_446:
            // label LABEL_672:
            if ((v457 instanceof Pl) == 0) {
                // goto LABEL_687;
            }
            // goto LABEL_451;
            v445 = env;
            v669 = NativeSupport.raw(a1, 3, Object.class, 0, v446);
            v669[0] = v353;
            v669[1] = "a";
            v669[2] = v456;
            v706 = InternalUtil.invokeMethodHandle();
            v706 = InternalUtil.spreadOf();
            v675 = NewGlobalRef(v706);
            v706 = sub_46EF4360ED20(a1, 19430, v675);
            // goto LABEL_338;
            // goto LABEL_446;
            v457 = NativeSupport.raw(a1);
            // goto LABEL_672;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_334:
        v334 = NativeSupport.exceptionOccurred();
        // goto LABEL_335;
        v102 = env;
        if (NullPointerException.class == 0) {
            v103 = NativeSupport.raw(a1);
            // label LABEL_119:
            v66 = env;
            if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
                v123 = v103 instanceof Pl;
                // goto LABEL_196;
            }
            // label LABEL_121:
            if (((int)(NativeSupport.raw(19422, v706))) != 0) {
                // goto LABEL_122;
            }
            if (Object.class == 0) {
                // goto LABEL_138;
            }
            if (lookup == 0) {
                // goto LABEL_138;
            }
            v121 = Object.lookup();
            // goto LABEL_138;
            v107 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v150 = NativeSupport.raw(a1, 3, Class.class, 0);
            v107 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
            v107 = env;
            if (String.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v150, 1, String.class);
            v107 = env;
            if (MethodType.class == 0) {
                // goto LABEL_193;
            }
            NativeSupport.raw(a1, v150, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_138;
            }
            v157 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            // goto LABEL_138;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_138;
            }
            v159 = env;
            if (self.findStatic == 0) {
                v122 = NativeSupport.raw(a1);
                // goto LABEL_194;
            }
            v687 = NativeSupport.raw(a1, "d");
            v121.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            v164 = env;
            v165 = NativeSupport.raw(a1, 3, Class.class, 0, v687, v157, MethodHandles.Lookup.class, v706);
            v164 = env;
            NativeSupport.raw(a1, v165, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_192:
                v176 = NativeSupport.exceptionOccurred();
                // goto LABEL_571;
            }
            v170 = env;
            if (Long.TYPE == 0) {
                v176 = NativeSupport.raw(a1);
                // goto LABEL_571;
            }
            v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v165[1] = v172;
            v165[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_192;
            }
            v175 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            v164 = env;
            v560 = NativeSupport.raw(a1, 3, Object.class, 0, v165);
            v560[0] = v121;
            v560[1] = "a";
            v560[2] = v175;
            v706 = InternalUtil.invokeMethodHandle();
            v706 = InternalUtil.spreadOf();
            v566 = NewGlobalRef(v706);
            v706 = sub_46EF4360ED20(a1, 19422, v566);
            // label LABEL_122:
            v107 = env;
            v108 = NativeSupport.raw(a1, 3, Object.class, 0);
            v108[0] = v103;
            if (Long.class == 0) {
                // goto LABEL_138;
            }
            if (Long.class == 0) {
                // goto LABEL_138;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_138;
            }
            v114 = Long.valueOf();
            v108[1] = v114;
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            v115 = Long.valueOf();
            v108[2] = v115;
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_138;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_138;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_138;
            }
            v119 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (v119 != 0) {
                Throw();
                // label LABEL_138:
                v122 = NativeSupport.exceptionOccurred();
                // goto LABEL_194;
            }
            v529 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_138;
            v122 = NativeSupport.raw(a1);
            // label LABEL_194:
            v131 = env;
            v123 = NativeSupport.raw(a1, v122, Pl.class);
            // label LABEL_196:
            if (v123 != 0) {
                // label LABEL_197:
                // label LABEL_198:
                if (((int)(NativeSupport.raw(19426, v706))) != 0) {
                    // goto LABEL_252;
                }
                v179 = Object.lookup();
                return false;
                v181 = new Class[3];
                v181[0] = MethodHandles.Lookup.class;
                v181[1] = String.class;
                v181[2] = MethodType.class;
                v188 = MethodType.methodType();
                return false;
                v179.findStatic();
                return false;
                v193 = new Class[3];
                v193[0] = Object.class;
                v193[1] = Long.TYPE;
                v193[2] = Long.TYPE;
                v202 = MethodType.methodType();
                v204 = new Object[3];
                v204[0] = v179;
                v204[1] = "a";
                v204[2] = v202;
                v706 = InternalUtil.invokeMethodHandle();
                v706 = InternalUtil.spreadOf();
                v210 = NewGlobalRef(v706);
                // goto LABEL_291;
            }
            // label LABEL_633:
            v255 = env;
            // goto LABEL_634;
            // label LABEL_632:
            NativeSupport.raw(a1);
            // goto LABEL_633;
            // label LABEL_193:
            v122 = NativeSupport.raw(a1);
            // goto LABEL_194;
            // goto LABEL_192;
            v176 = NativeSupport.raw(a1);
            // label LABEL_571:
            if ((v176 instanceof Pl) != 0) {
                // goto LABEL_198;
            }
            // label LABEL_687:
            v255 = env;
            // goto LABEL_634;
            // goto LABEL_620;
            // label LABEL_390:
            NativeSupport.raw(a1);
            // label LABEL_391:
            // goto LABEL_633;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v103 = NativeSupport.exceptionOccurred();
        // goto LABEL_119;
        v72 = NativeSupport.exceptionOccurred();
        v66 = env;
        if (Pl.class == 0) {
            // goto LABEL_390;
        }
        if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
            v97 = v72 instanceof Pl;
            // label LABEL_249:
            if (v97 == 0) {
                // goto LABEL_633;
            }
            // goto LABEL_251;
        }
        if (((int)(NativeSupport.raw(19417, v706))) != 0) {
            // label LABEL_68:
            v76 = env;
            v77 = NativeSupport.raw(a1, 3, Object.class, 0);
            v77[0] = v72;
            v83 = Long.valueOf();
            v77[1] = v83;
            v84 = Long.valueOf();
            v77[2] = v84;
            v88 = InternalUtil.invokeSpread();
            if (v88 != 0) {
                Throw();
            } else {
                v531 = env;
                if (NullPointerException.class == 0) {
                    v100 = NativeSupport.raw(a1);
                    // goto LABEL_247;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_115;
            // goto LABEL_246;
        }
        // label LABEL_115:
        v100 = NativeSupport.exceptionOccurred();
        // label LABEL_247:
        v131 = env;
        if (Pl.class == 0) {
            // goto LABEL_632;
        }
        v97 = NativeSupport.raw(a1, v100, Pl.class);
        // goto LABEL_249;
        v76 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v214 = NativeSupport.raw(a1, 3, Class.class, 0);
        v76 = env;
        // label LABEL_246:
        v100 = NativeSupport.raw(a1);
        // goto LABEL_247;
        NativeSupport.raw(a1, v214, 2, v217);
        if (methodType == 0) {
            // goto LABEL_115;
        }
        v221 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        // goto LABEL_115;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_115;
        }
        v223 = env;
        if (self.findStatic == 0) {
            v100 = NativeSupport.raw(a1);
            // goto LABEL_247;
        }
        v690 = NativeSupport.raw(a1, "d");
        v99.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (Pl.class == 0) {
            // goto LABEL_620;
        }
        v228 = env;
        v229 = NativeSupport.raw(a1, 3, Class.class, 0, v690, v221, MethodHandles.Lookup.class, v706);
        v228 = env;
        NativeSupport.raw(a1, v229, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_245;
        }
        v234 = env;
        if (Long.TYPE == 0) {
            v241 = NativeSupport.raw(a1);
            // goto LABEL_582;
        }
        v236 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v229[1] = v236;
        v229[2] = Long.TYPE;
        // label LABEL_245:
        // label LABEL_582:
        if ((v241 instanceof Pl) == 0) {
            // goto LABEL_687;
        }
        // label LABEL_251:
        if (((int)(NativeSupport.raw(19420, v706))) == 0) {
            v258 = Object.lookup();
            return false;
            v260 = new Class[3];
            v260[0] = MethodHandles.Lookup.class;
            v260[1] = String.class;
            v260[2] = MethodType.class;
            v267 = MethodType.methodType();
            return false;
            v258.findStatic();
            return false;
            v272 = new Class[3];
            v272[0] = Object.class;
            v272[1] = Long.TYPE;
            v272[2] = Long.TYPE;
            v281 = MethodType.methodType();
            v283 = new Object[3];
            v283[0] = v258;
            v283[1] = "a";
            v283[2] = v281;
            v706 = InternalUtil.invokeMethodHandle();
            v706 = InternalUtil.spreadOf();
            v210 = NewGlobalRef(v706);
            // label LABEL_291:
            v706 = sub_46EF4360ED20(a1, 19420, v210);
        }
        // label LABEL_252:
        v244 = new Object[3];
        v244[0] = v241;
        v249 = Long.valueOf();
        v244[1] = v249;
        v250 = Long.valueOf();
        v244[2] = v250;
        v254 = InternalUtil.invokeSpread();
        if (v254 != 0) {
            // label LABEL_262:
            v255 = env;
            // label LABEL_634:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_63;
        v228 = env;
        v570 = NativeSupport.raw(a1, 3, Object.class, 0, v229);
        v570[0] = v99;
        v570[1] = "a";
        v570[2] = v240;
        v706 = InternalUtil.invokeMethodHandle();
        v706 = InternalUtil.spreadOf();
        v576 = NewGlobalRef(v706);
        v706 = sub_46EF4360ED20(a1, 19417, v576);
        // goto LABEL_68;
        // goto LABEL_245;
        v241 = NativeSupport.raw(a1);
        // goto LABEL_582;
    }

    // native EA: 0x46ef406c8380  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean B(Object arg0) {
        if ((arg0 != 0) && (tF.class != 0)) {
            arg0 instanceof tF;
        }
            return arg0 instanceof tF;
    }

    // native EA: 0x46ef406c83e0  (()I)
    // lift confidence: low
    public int hashCode() {
        // assembly fallback; JNI calls observed: ExceptionCheck x166, ExceptionClear x22, ExceptionOccurred x45, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x15, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetObjectArrayElement x170, Throw x4, ThrowNew x3
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef406d22a0  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v8;
            byte v12;
            long v14;
            long v18;
            long v22;
            long v26;
            long v28;
            long v32;
            long v36;
            long v41;
            long v45;
            long v49;
            long v54;
            long v58;
            long v62;
            long v65;
            long v69;
            long v72;
            long v77;
            long v81;
            long v91;
            long v93;
            long v99;
            long v102;
            long v105;
            long v110;
            long v122;
            long v124;
            long v128;
            long v131;
            long v134;
            long v139;
            long v151;
            long v153;
            long v157;
            long v160;
            long v163;
            long v172;
            long v176;
            long v182;
            long v184;
            long v188;
            long v189;
            long v191;
            long v194;
            long v203;
            long v212;
            long v213;
            long v226;
            long v229;
            long v233;
            long v237;
            long v241;
            long v246;
            long v247;
            long v267;
            long v268;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v277;
            long v280;

        if (self != 0) {
            v8 = self.d();
            self.w();
            self.E();
            v12 = self.M();
            if (((int)(NativeSupport.raw(19456, v267))) == 0) {
                v274 = Object.lookup();
                return null;
                v69 = new Class[3];
                v72 = env;
                NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
                v69[1] = String.class;
                v69[2] = MethodType.class;
                v77 = MethodType.methodType();
                v274 = v274.findStatic();
                return null;
                v81 = new Class[2];
                v81[0] = Integer.TYPE;
                v81[1] = Long.TYPE;
                v91 = MethodType.methodType();
                v93 = new Object[3];
                v93[0] = v274;
                v93[1] = "n";
                v93[2] = v91;
                v267 = InternalUtil.invokeMethodHandle();
                v267 = InternalUtil.spreadOf();
                v99 = NewGlobalRef(v267);
                v267 = sub_46EF4360ED20(a1, 19456, v99);
            }
            v14 = new Object[2];
            v18 = Integer.valueOf();
            v14[0] = v18;
            v22 = Long.valueOf();
            v14[1] = v22;
            v26 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(19459, v267))) == 0) {
                v274 = Object.lookup();
                v102 = new Class[3];
                v105 = env;
                NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
                v102[1] = String.class;
                v102[2] = MethodType.class;
                v110 = MethodType.methodType();
                v268 = v274.findStatic();
                v271 = new Class[2];
                v271[0] = Integer.TYPE;
                v271[1] = Long.TYPE;
                v122 = MethodType.methodType();
                v124 = new Object[3];
                v124[0] = v274;
                v124[1] = "n";
                v124[2] = v122;
                v267 = InternalUtil.invokeMethodHandle();
                v267 = InternalUtil.spreadOf();
                v128 = NewGlobalRef(v267);
                v267 = sub_46EF4360ED20(a1, 19459, v128);
            }
            v28 = new Object[2];
            v32 = Integer.valueOf();
            v28[0] = v32;
            v36 = Long.valueOf();
            v28[1] = v36;
            v274 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(19460, v267))) == 0) {
                v272 = Object.lookup();
                v131 = new Class[3];
                v134 = env;
                NativeSupport.raw(a1, v131, 0, MethodHandles.Lookup.class);
                v131[1] = String.class;
                v131[2] = MethodType.class;
                v139 = MethodType.methodType();
                v270 = v272.findStatic();
                v273 = new Class[2];
                v273[0] = Integer.TYPE;
                v273[1] = Long.TYPE;
                v151 = MethodType.methodType();
                v153 = new Object[3];
                v153[0] = v272;
                v153[1] = "n";
                v153[2] = v151;
                v267 = InternalUtil.invokeMethodHandle();
                v267 = InternalUtil.spreadOf();
                v157 = NewGlobalRef(v267);
                v267 = sub_46EF4360ED20(a1, 19460, v157);
            }
            v41 = new Object[2];
            v45 = Integer.valueOf();
            v41[0] = v45;
            v49 = Long.valueOf();
            v41[1] = v49;
            v272 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(19462, v267))) == 0) {
                v268 = Object.lookup();
                v160 = new Class[3];
                v163 = env;
                NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
                v160[1] = String.class;
                v160[2] = MethodType.class;
                v270 = MethodType.methodType();
                v270 = v268.findStatic();
                v172 = new Class[2];
                v176 = env;
                NativeSupport.raw(a1, v172, 0, Integer.TYPE);
                v172[1] = Long.TYPE;
                v182 = MethodType.methodType();
                v184 = new Object[3];
                v184[0] = v268;
                v184[1] = "n";
                v184[2] = v182;
                v267 = InternalUtil.invokeMethodHandle();
                v267 = InternalUtil.spreadOf();
                v188 = NewGlobalRef(v267);
                v267 = sub_46EF4360ED20(a1, 19462, v188);
            }
            v54 = new Object[2];
            v58 = Integer.valueOf();
            v54[0] = v58;
            v62 = Long.valueOf();
            v54[1] = v62;
            v271 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(19464, v277))) != 0) {
            } else {
                __rdtsc();
                v189 = NativeSupport.newString(&41);
                v277 = v189.intern();
                v191 = NewGlobalRef(v277);
                v65 = sub_46EF4360ED20(a1, 19464, v191);
            }
            if (((int)(NativeSupport.raw(19465, v267))) == 0) {
                v270 = Object.lookup();
                return null;
                v194 = new Class[5];
                v194[0] = MethodHandles.Lookup.class;
                v194[1] = String.class;
                v194[2] = MethodType.class;
                v194[3] = String.class;
                v194[4] = Object[].class;
                v203 = MethodType.methodType();
                v280 = v270.findStatic();
                v212 = new Class[9];
                v212[0] = String.class;
                v212[1] = String.class;
                v213 = env;
                NativeSupport.raw(a1, v212, 2, String.class);
                v212[3] = Integer.TYPE;
                v212[4] = String.class;
                v212[5] = Boolean.TYPE;
                v212[6] = String.class;
                v212[7] = Boolean.TYPE;
                v212[8] = String.class;
                v226 = MethodType.methodType();
                v229 = new Object[4];
                v229[0] = v270;
                v229[1] = "makeConcatWithConstants";
                v229[2] = v226;
                v229[3] = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001";
                v267 = InternalUtil.invokeMethodHandle();
                v267 = InternalUtil.spreadOf();
                v233 = NewGlobalRef(v267);
                v267 = sub_46EF4360ED20(a1, 19465, v233);
            }
            v237 = new Object[9];
            v237[0] = v26;
            v237[1] = v8;
            v237[2] = v274;
            v241 = Integer.valueOf();
            v237[3] = v241;
            v237[4] = v272;
            v246 = Boolean.valueOf();
            v237[5] = v246;
            v237[6] = v271;
            v247 = Boolean.valueOf();
            v237[7] = v247;
            v237[8] = v65;
            InternalUtil.invokeSpread();
        }
    }

    public tF() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef406d5550  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef406d5560  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef406d5e50  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x34DF;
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
        if (tF.class == 0) {
            // goto LABEL_186;
        }
        if (tF.c == 0) {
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
        if (tF.c == 0) {
            // goto LABEL_183;
        }
        v129 = tF.c.get(v9);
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
        if (tF.class == 0) {
            // goto LABEL_23;
        }
        if (tF.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (tF.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, tF.class, tF.d);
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
        if (((int)(NativeSupport.raw(19472, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 19472, v84);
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
        if (((int)(NativeSupport.raw(19474, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 19474, v108);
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
                    v129 = NativeSupport.raw(a1, tF.class, tF.d);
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
                                    if (tF.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= tF.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(19480, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 19480, v112);
                                    }
                                    if (tF.b[0] == 0) {
                                        break;
                                    }
                                    v129 = tF.b[0].getBytes(v106);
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
                                    v129 = tF.a(v129);
                                    if (tF.c == 0) {
                                        break;
                                    }
                                    v129 = tF.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(19478, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x460074002F0061);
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
                v30 = sub_46EF4360ED20(a1, 19478, v58);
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

    // native EA: 0x46ef406d7b80  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef406d7c50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = tF.a(v67);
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

    // native EA: 0x46ef406d8790  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (tF.class == 0) {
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
        if (tF.class == 0) {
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
        if (((int)(NativeSupport.raw(19482, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 19482, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(19484, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 19484, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(19485, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 19485, v82);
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
            super.<init>(v89, tF.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef406d9940  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1908;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (tF.f == 0) {
            // goto LABEL_206;
        }
        v158 = tF.f.get(v9);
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
        if (tF.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= tF.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(tF.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(tF.e, v40, 2);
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
        if (tF.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = tF.g.get(v158);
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
            if (((int)(NativeSupport.raw(19491, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 19491, v119);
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
            if (((int)(NativeSupport.raw(19493, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 19493, v125);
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
                        if (((int)(NativeSupport.raw(19499, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460074002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 19499, v155);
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
            if (tF.class == 0) {
                // goto LABEL_185;
            }
            if (tF.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (tF.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, tF.class, tF.g);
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
        if (tF.f == 0) {
            // goto LABEL_206;
        }
        v158 = tF.f.putIfAbsent(v9);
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

    // native EA: 0x46ef406dbc20  ((IJIIJ)I)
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

    // native EA: 0x46ef406dbcf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = tF.b(v73);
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

    // native EA: 0x46ef406dc8f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (tF.class == 0) {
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
        if (((int)(NativeSupport.raw(19495, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 19495, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(19496, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 19496, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(19497, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 19497, v86);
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

    // native EA: 0x46ef406ddb60  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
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
        if (tF.class == 0) {
            // goto LABEL_138;
        }
        if (tF.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (tF.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= tF.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (tF.i[0] != 0) {
            // goto LABEL_7;
        }
        if (tF.class == 0) {
            // goto LABEL_138;
        }
        if (tF.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (tF.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= tF.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((tF.h[0] != 0) && ((tF.h[0] instanceof String) != 0)) {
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
                    v62 = ((-23) + ((v5 >> 35) & 0x7F)) + ((((-23) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = tF.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (tF.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = tF.h[0].toCharArray();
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
                        if (tF.class == 0) {
                            break;
                        }
                        if (tF.i == 0) {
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
                        if (tF.i == 0) {
                            // goto LABEL_135;
                        }
                        tF.i[(int)v6] = v50;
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

    // native EA: 0x46ef406dea20  (()V)
    // lift confidence: low
    private static void a() {
            long v34;
            long v36;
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
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            Object[] v119 = new Object[4];
            Object[] v121 = new Object[4];
            Object[] v123 = new Object[5];
            Object[] v126 = new Object[6];
            Object[] v128 = new Object[6];
            Object[] v130 = new Object[5];
            Object[] v132 = new Object[5];
            Object[] v134 = new Object[8];
            Object[] v137 = new Object[9];

        if (((int)(NativeSupport.raw(19502, v95))) != 0) {
            if (tF.h == 0) {
                // goto LABEL_68;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v34 = NativeSupport.newString(&0x78004900590003);
            v95 = v34.intern();
            v36 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(env, 19502, v36);
            if (tF.h == 0) {
                // goto LABEL_68;
            }
        }
        tF.h[0] = v95;
        tF.h[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(19503, v94))) != 0) {
            if (tF.i == 0) {
                // goto LABEL_68;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(stack);
            v94 = v38.intern();
            v40 = NewGlobalRef(v94);
            v94 = sub_46EF4360ED20(env, 19503, v40);
            if (tF.i == 0) {
                // goto LABEL_68;
            }
        }
        tF.i[1] = v94;
        if (((int)(NativeSupport.raw(19504, v93))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&0x55006B00650025);
            v93 = v41.intern();
            v43 = NewGlobalRef(v93);
            v93 = sub_46EF4360ED20(env, 19504, v43);
        }
        tF.h[2] = v93;
        if (((int)(NativeSupport.raw(19506, v92))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x30019001C0053);
            v92 = v44.intern();
            v46 = NewGlobalRef(v92);
            v92 = sub_46EF4360ED20(env, 19506, v46);
        }
        tF.h[3] = v92;
        if (((int)(NativeSupport.raw(19507, v91))) != 0) {
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0xD00520068003F);
            v91 = v47.intern();
            v49 = NewGlobalRef(v91);
            v91 = sub_46EF4360ED20(env, 19507, v49);
        }
        tF.h[4] = v91;
        if (((int)(NativeSupport.raw(19508, v90))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v50 = NativeSupport.newString(&0x53002900660011);
            v90 = v50.intern();
            v52 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(env, 19508, v52);
        }
        tF.h[5] = v90;
        if (((int)(NativeSupport.raw(19510, v89))) != 0) {
        } else {
            __rdtsc();
            v53 = NativeSupport.newString(&0x65003D005E0068);
            v89 = v53.intern();
            v55 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(env, 19510, v55);
        }
        tF.h[6] = v89;
        tF.h[7] = Integer.TYPE;
        if (((int)(NativeSupport.raw(19511, v88))) != 0) {
            if (tF.i != 0) {
                // goto LABEL_42;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v56 = NativeSupport.newString(stack);
            v88 = v56.intern();
            v58 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(env, 19511, v58);
            if (tF.i != 0) {
                // label LABEL_42:
                tF.i[7] = v88;
                if (((int)(NativeSupport.raw(19512, v87))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v87 = v59.intern();
                    v61 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 19512, v61);
                }
                tF.h[8] = v87;
                if (((int)(NativeSupport.raw(19514, v86))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v86 = v62.intern();
                    v64 = NewGlobalRef(v86);
                    v86 = sub_46EF4360ED20(env, 19514, v64);
                }
                tF.h[9] = v86;
                if (((int)(NativeSupport.raw(19515, v85))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v85 = v65.intern();
                    v67 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 19515, v67);
                }
                tF.h[10] = v85;
                if (((int)(NativeSupport.raw(19517, v84))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v84 = v68.intern();
                    v70 = NewGlobalRef(v84);
                    v84 = sub_46EF4360ED20(env, 19517, v70);
                }
                tF.h[11] = v84;
                if (((int)(NativeSupport.raw(19519, v83))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v83 = v71.intern();
                    v73 = NewGlobalRef(v83);
                    v83 = sub_46EF4360ED20(env, 19519, v73);
                }
                tF.h[12] = v83;
                if (((int)(NativeSupport.raw(19520, v82))) != 0) {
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
                    v82 = v74.intern();
                    v76 = NewGlobalRef(v82);
                    v82 = sub_46EF4360ED20(env, 19520, v76);
                }
                tF.h[13] = v82;
                if (((int)(NativeSupport.raw(19521, v81))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(stack);
                    v81 = v77.intern();
                    v79 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 19521, v79);
                }
                tF.h[14] = v81;
                return;
            }
        }
        // label LABEL_68:
    }

    // native EA: 0x46ef406e03c0  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = tF.e(arg0);
        v54 = v53;
        if (tF.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= tF.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((tF.h[0] == 0) || (v15 = tF.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((tF.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (tF.class == 0) {
            // goto LABEL_41;
        }
        if (tF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (tF.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, tF.class, tF.i);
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
        if (tF.class == 0) {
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
        if (tF.class == 0) {
            // goto LABEL_41;
        }
        if (tF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, tF.class, tF.h);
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

    // native EA: 0x46ef406e0ba0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef406e1020  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (tF.class == 0) {
            // goto LABEL_4;
        }
        if (tF.c == 0) {
            // goto LABEL_4;
        }
        v30 = tF.c(arg0);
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
                if (tF.class == 0) {
                    // goto LABEL_4;
                }
                if (tF.d == 0) {
                    // goto LABEL_4;
                }
                v30 = tF.d(v30);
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

    // native EA: 0x46ef406e1400  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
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

        if (tF.class == 0) {
            // goto LABEL_4;
        }
        if (tF.e == 0) {
            // goto LABEL_4;
        }
        v150 = tF.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tF.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (tF.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= tF.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (tF.h[0] != 0) {
            v16 = tF.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (tF.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (tF.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < tF.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (tF.i[0] != 0) {
                        v150 = tF.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (tF.i[0] != 0) {
                            v150 = tF.i[0].substring(v151);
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
                            if (tF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (tF.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = tF.f(v150);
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
                            if (tF.i[0] != 0) {
                                v150 = tF.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (tF.i[0] != 0) {
                                    v150 = tF.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (tF.i[0] != 0) {
                                        v150 = tF.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = tF.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (tF.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = tF.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (tF.h == 0) {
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
                                                if (tF.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                tF.h[(int)v151] = v124;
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
                                                        if (tF.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (tF.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = tF.d(v150);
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
                                            if (tF.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = tF.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(19522, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 19522, v94);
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
                                                if (((int)(NativeSupport.raw(19523, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 19523, v148);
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
                                            if (tF.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = tF.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = tF.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (tF.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (tF.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = tF.f(&0x213B948A79E32);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = tF.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (tF.class == 0) {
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
        v108 = tF.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (tF.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = tF.h[0].getKey();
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

    // native EA: 0x46ef406e33e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef406e3b60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (tF.class == 0) {
            // goto LABEL_4;
        }
        if (tF.c == 0) {
            // goto LABEL_4;
        }
        v37 = tF.c(arg0);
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
                if (tF.class == 0) {
                    // goto LABEL_4;
                }
                if (tF.d == 0) {
                    // goto LABEL_4;
                }
                v37 = tF.d(v37);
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

    // native EA: 0x46ef406e3fc0  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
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

        if (tF.class == 0) {
            // goto LABEL_4;
        }
        if (tF.e == 0) {
            // goto LABEL_4;
        }
        v315 = tF.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tF.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (tF.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= tF.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((tF.h[0] == 0) || (v16 = tF.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = tF.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (tF.h[0] != 0) {
                v315 = tF.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (tF.class == 0) {
            // goto LABEL_4;
        }
        if (tF.f == 0) {
            // goto LABEL_4;
        }
        v315 = tF.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (tF.class == 0) {
                    // goto LABEL_4;
                }
                if (tF.f == 0) {
                    // goto LABEL_4;
                }
                v315 = tF.f(v315);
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
        if (tF.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (tF.c == 0) {
                // goto LABEL_4;
            }
            v315 = tF.c(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(19524, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 19524, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = tF.f(&0x213B948A79E32);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (tF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (tF.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = tF.d(v315);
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
                        if (tF.h == 0) {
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
                        if (tF.h == 0) {
                            // goto LABEL_289;
                        }
                        tF.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(19525, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 19525, v172);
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
                        if (((int)(NativeSupport.raw(19527, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 19527, v197);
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
                        if (tF.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = tF.h[0].getName();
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
                        if (tF.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = tF.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(19530, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 19530, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (tF.class == 0) {
                            // goto LABEL_4;
                        }
                        if (tF.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = tF.f(&0x213B948A79E32);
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
            if (tF.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef406e74e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 191) {
            if ((((int)v138) != 70) && (((int)v138) != 162)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 234) || (((int)v138) == 192)) {
            // label LABEL_11:
            if (tF.class == 0) {
                // goto LABEL_22;
            }
            if (tF.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (tF.g == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, tF.class, tF.g, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (tF.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, tF.class, tF.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (tF.e == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, tF.class, tF.e, arg4);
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
                        case 234:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 192:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 162:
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
        if (tF.class == 0) {
            // goto LABEL_22;
        }
        if (tF.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, tF.class, tF.h, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (tF.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, tF.class, tF.h);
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
        if (tF.e == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, tF.class, tF.e, arg4);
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
                                if (v138 == 97) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 82) {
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
        if (((int)(NativeSupport.raw(19531, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 19531, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(19532, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 19532, v110);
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
        if (((int)(NativeSupport.raw(19534, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 19534, v113);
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

    // native EA: 0x46ef406e9300  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = tF.b(arg0);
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

    // native EA: 0x46ef406e9980  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (tF.class == 0) {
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
        if (tF.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(19526, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 19526, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(19528, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 19528, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(19529, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 19529, v79);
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
            super.<init>(v86, tF.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef406eab30  (()V)
    // lift confidence: low
    private static void _d8ae9cf14a2051446c70f4b6cc79855b() {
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
            int v82;
            int v85;
            int v90;
            long v91;
            int v95;
            long v102;
            long v103;
            long v105;
            long v114;
            int v116;
            long v119;
            int v120;
            int v127;
            long v128;
            long v130;
            int v132;
            long v133;
            int v138;
            long v145;
            long v152;
            long v157;
            long v158;
            long v160;
            long v165;
            long v166;
            long v168;
            long v172;
            long v176;
            int v177;
            long v185;
            int v188;
            int v189;
            long v199;
            long v204;
            long v206;
            long v207;
            long v209;
            long v223;
            long v224;
            long v226;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            int v262;
            int v264;
            long v266;
            int v267;
            long v269;
            int v270;
            long v272;
            int v273;
            long v275;
            int v276;
            int v278;
            int v282;
            long v283;
            int v284;
            long v285;
            int v286;
            long v287;
            int v288;
            long v289;
            int v290;
            long v291;
            int v292;
            long v293;
            int v294;
            long v295;
            int v296;
            long v297;
            int v298;
            long v310;
            long v317;
            long v319;
            long v321;
            long v322;
            long v324;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            int v348;
            int v352;
            long v361;
            long v368;
            long v369;
            long v370;
            long v371;
            long v374;
            long v375;
            long v376;
            long v378;
            long v379;
            long v380;
            long v381;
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
            int v472;
            int v475;
            Object[] v476 = new Object[2];
            Object[] v478 = new Object[2];
            Object[] v480 = new Object[2];
            Object[] v482 = new Object[4];
            Object[] v484 = new Object[4];
            Object[] v485 = new Object[6];
            Object[] v486 = new Object[14];
            Object[] v488 = new Object[16];
            Object[] v489 = new Object[45];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v368 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v368 == 0) {
            // goto LABEL_374;
        }
        v368 = v368.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.bf == 0) {
            // goto LABEL_4;
        }
        v368 = odd.bf(v368);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tF.class == 0) {
            // goto LABEL_4;
        }
        if (tF.a == 0) {
            // goto LABEL_4;
        }
        tF.a = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 15;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v368 = new Object[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (tF.h == 0) {
            // goto LABEL_4;
        }
        tF.h = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 15;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v368 = new String[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (tF.i == 0) {
            // goto LABEL_4;
        }
        tF.i = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tF.a == 0) {
            // goto LABEL_4;
        }
        tF.a();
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
        v370.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_374;
        }
        super.<init>(v370);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tF.class == 0) {
            // goto LABEL_4;
        }
        if (tF.d == 0) {
            // goto LABEL_4;
        }
        tF.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (tF.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = tF.a ^ 0x20A69D11C436;
        if (((int)(NativeSupport.raw(19550, v406))) != 0) {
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
            v406 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v406);
            v31 = sub_46EF4360ED20(env, 19550, v51);
        }
        v368 = Cipher.getInstance(v31);
        v369 = (int)(((int)(v368 >>> 32)) >>> 32);
        v369 = 2;
        if (((int)(NativeSupport.raw(19553, v405))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v405 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v405);
            v36 = sub_46EF4360ED20(env, 19553, v54);
        }
        v370.m256i_i64[0] = v36;
        v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
        v370.m256i_i32[2] = 8;
        v40 = new byte[8];
        v370.m256i_i64[1] = v40;
        if (v40 != 0) {
            v370.m256i_i64[2] = v40;
            v370.m256i_i32[6] = 0;
            v42 = HIBYTE(tF.a);
            v371 = (int)(((int)(v42 >>> 32)) >>> 32);
            v380 = (byte)v42;
            v371 = (byte)v42;
            if ((v370.m256i_i32[6] >= v40.length) || (v370.m256i_i32[6] < 0)) {
                // goto LABEL_362;
            }
            NativeSupport.setByteArrayRegion(v40, v370.m256i_u32[6], 1, v371);
            do {
                v370.m256i_i64[2] = v370.m256i_i64[1];
                v370.m256i_i32[6] = 1;
                v371 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v370.m256i_i64[1] == 0) {
                    // goto LABEL_374;
                }
                v58 = v370.m256i_i64[1].length;
                if ((v370.m256i_i32[6] >= v58) || (v370.m256i_i32[6] < 0)) {
                    // goto LABEL_362;
                }
                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                if (0 >= 0xFF) {
                    v475 = *v370.m256i_i8;
                    *v370.m256i_i8 = v475;
                } else {
                    v56 = 0 + 1;
                }
                v370.m256i_i32[4] = ++v46;
                v370.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v370.m256i_i64[2] = new DESKeySpec();
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v370.m256i_u64[2]) = *(v370.m256i_u64[1]);
            v370.m256i_i64[1] = v370.m256i_i64[3];
            v370.m256i_i64[2] = v370.m256i_i64[3];
            v370.m256i_i64[3] = v370.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v370.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[0] == 0) {
                // goto LABEL_374;
            }
            v370.m256i_i64[0] = v370.m256i_i64[0].generateSecret(v370.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v370.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v370.m256i_i64[2] = v65;
            v370.m256i_i32[6] = 8;
            v370.m256i_i64[3] = new byte[8];
            if (v370.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v370.m256i_i64[2] == 0) {
                // goto LABEL_374;
            }
            super.<init>(v370.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v368 == 0) {
                // goto LABEL_374;
            }
            v368.init(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v368 = 8;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v368];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v368 = 0;
            if (((int)(NativeSupport.raw(19555, v404))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v404 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v404);
                v74 = sub_46EF4360ED20(env, 19555, v77);
            }
            v368 = sub_46EF4360F510(env, v74);
            // label LABEL_95:
            v374 = v56;
            v90 = (-1) + 1;
            v369 = (-1) + 1;
            v91 = (int)(((int)(v369 >>> 32)) >>> 32);
            v370.m256i_i32[2] = 32;
            v91 = (32 + (-1)) + 1;
            v370.m256i_i64[0] = v91;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_374;
            }
            v368 = v74.substring(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v376 = v374;
                v395 = 0;
                v378 = v368;
                v369 = -1;
                if (((int)(NativeSupport.raw(19567, v402))) != 0) {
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
                    v402 = v103.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v105 = NewGlobalRef(v402);
                    v102 = sub_46EF4360ED20(env, 19567, v105);
                }
                v370.m256i_i64[0] = v102;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v369 = v368.getBytes(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[0] = v369;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v369 = v368.doFinal(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (tF.class == 0) {
                    // goto LABEL_4;
                }
                if (tF.a == 0) {
                    // goto LABEL_4;
                }
                v369 = tF.a(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v369 == 0) {
                    // goto LABEL_374;
                }
                v369 = v369.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v376) >= 0xFF) {
                    v114 = v369;
                } else {
                    v116 = v376 + 1;
                }
                v379 = v116;
                v370.m256i_i32[0] = v395;
                v370.m256i_i64[0] = v369;
                if (((int)v114) == 0) {
                    break;
                }
                if (v72 == 0) {
                    // goto LABEL_374;
                }
                v72[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v368 = v90 + 32;
                v369 = __PAIR64__((int)(v368 >>> 32), v378);
                if ((v90 + 32) < ((int)v378)) {
                    v369 = v90 + 32;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v74 == 0) {
                        // goto LABEL_374;
                    }
                    v368 = v74.charAt(v369);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v138 = v395 + 1;
                    v82 = v379 + 1;
                    v85 = v395 + 1;
                    if (((int)v379) == 255) {
                    }
                    // goto LABEL_95;
                }
                if (((int)(NativeSupport.raw(19564, v403))) != 0) {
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
                    v128 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v403 = v128.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v130 = NewGlobalRef(v403);
                    v119 = sub_46EF4360ED20(env, 19564, v130);
                }
                v368 = sub_46EF4360F510(env, v119);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_146:
                v374 = v379;
                v132 = (-1) + 1;
                v369 = v132;
                v133 = (int)(((int)(v369 >>> 32)) >>> 32);
                v370.m256i_i32[2] = 32;
                v133 = 32 + v132;
                v370.m256i_i64[0] = v133;
                if (v119 == 0) {
                    // goto LABEL_374;
                }
                v368 = v119.substring(v369);
                v95 = v395 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v374 == 0) {
                // goto LABEL_374;
            }
            v374[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v368 = v90 + 32;
            v120 = v90 + 32;
            v369 = __PAIR64__((int)(v368 >>> 32), v378);
            if ((v90 + 32) < ((int)v378)) {
                v369 = v120;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_374;
                }
                v368 = v368.charAt(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v379) == 255) {
                } else {
                    v127 = v379 + 1;
                }
                // goto LABEL_146;
            }
            tF.b = v374;
            v145 = new ConcurrentHashMap();
            if (v145 != 0) {
                if (v145 == 0) {
                    // goto LABEL_374;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (tF.class == 0) {
                    // goto LABEL_4;
                }
                if (tF.c == 0) {
                    // goto LABEL_4;
                }
                tF.c = v145;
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
                v370.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v152 == 0) {
                    // goto LABEL_374;
                }
                super.<init>(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (tF.class == 0) {
                    // goto LABEL_4;
                }
                if (tF.g == 0) {
                    // goto LABEL_4;
                }
                tF.g = v152;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(19570, v401))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v158 = NativeSupport.newString(stack);
                    v401 = v158.intern();
                    v160 = NewGlobalRef(v401);
                    v157 = sub_46EF4360ED20(env, 19570, v160);
                    // goto LABEL_182;
                    // goto LABEL_4;
                }
                // label LABEL_182:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v368 = Cipher.getInstance(v157);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v369 = (int)(((int)(v368 >>> 32)) >>> 32);
                v369 = 2;
                if (((int)(NativeSupport.raw(19573, v400))) == 0) {
                    __rdtsc();
                    v166 = NativeSupport.newString(&4522052);
                    v400 = v166.intern();
                    v168 = NewGlobalRef(v400);
                    v165 = sub_46EF4360ED20(env, 19573, v168);
                    // goto LABEL_191;
                    // goto LABEL_4;
                }
                // label LABEL_191:
                v370.m256i_i64[0] = v165;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v370.m256i_i32[2] = 8;
                v172 = new byte[8];
                v370.m256i_i64[1] = v172;
                if (v172 == 0) {
                    // goto LABEL_4;
                }
                v370.m256i_i64[2] = v172;
                v370.m256i_i32[6] = 0;
                v371 = __PAIR64__((int)(v42 >>> 32), v380);
                if ((v370.m256i_i32[6] < v172.length) && (v370.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v172, v370.m256i_u32[6], 1, v371);
                    do {
                        v370.m256i_i64[2] = v370.m256i_i64[1];
                        v375 = 1;
                        v370.m256i_i32[6] = 1;
                        v185 = ((long)(v30 << 8)) >> 56;
                        v371 = (int)(((int)(v185 >>> 32)) >>> 32);
                        v371 = (byte)v185;
                        if (v370.m256i_i64[1] == 0) {
                            // goto LABEL_374;
                        }
                        v188 = v370.m256i_i64[1].length;
                        if ((v370.m256i_i32[6] >= v188) || (v370.m256i_i32[6] < 0)) {
                            // goto LABEL_362;
                        }
                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                        if (v379 >= 0xFF) {
                            v472 = *v370.m256i_i8;
                            *v370.m256i_i8 = v472;
                        } else {
                            v189 = v379 + 1;
                        }
                        v177 = v375 + 1;
                        v370.m256i_i32[4] = v375 + 1;
                        v370.m256i_i32[6] = 8;
                        v176 = 8 + 8;
                        v375 = v189;
                    } while (v176 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v370.m256i_i64[2] = new DESKeySpec();
                    if (v370.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v370.m256i_u64[2]) = *(v370.m256i_u64[1]);
                    v370.m256i_i64[1] = v370.m256i_i64[3];
                    v370.m256i_i64[2] = v370.m256i_i64[3];
                    v370.m256i_i64[3] = v370.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v370.m256i_i64[2] != 0) {
                        super.<init>(v370.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v370.m256i_i64[0] != 0) {
                            v370.m256i_i64[0] = v370.m256i_i64[0].generateSecret(v370.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v199 = new IvParameterSpec();
                            v370.m256i_i64[1] = v199;
                            if (v199 == 0) {
                                // goto LABEL_4;
                            }
                            v370.m256i_i64[2] = v199;
                            v370.m256i_i32[6] = 8;
                            v370.m256i_i64[3] = new byte[8];
                            if (v370.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v370.m256i_i64[2] != 0) {
                                super.<init>(v370.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v368 != 0) {
                                    v368.init(v369);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v368 = 10;
                                    v204 = new long[10];
                                    if (v204 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v368 = 0;
                                    if (((int)(NativeSupport.raw(19576, v399))) != 0) {
                                        // goto LABEL_232;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v207 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v399 = v207.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v209 = NewGlobalRef(v399);
                                    v206 = sub_46EF4360ED20(env, 19576, v209);
                                    // label LABEL_232:
                                    v368 = sub_46EF4360F510(env, v206);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v369 = 0;
                                    v370.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_235:
                                    v381 = v368;
                                    v375 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v206 != 0) {
                                        v368 = v206.substring(v369);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(19581, v398))) != 0) {
                                            // goto LABEL_243;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v224 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v398 = v224.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v226 = NewGlobalRef(v398);
                                        v223 = sub_46EF4360ED20(env, 19581, v226);
                                        // label LABEL_243:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v368 != 0) {
                                            v368 = v368.getBytes(v223);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v369 = 0;
                                            v370.m256i_i64[0] = v368;
                                            v370.m256i_i32[2] = 0;
                                            if (v368 != 0) {
                                                if ((v370.m256i_i32[2] < v368.length) && (v370.m256i_i32[2] >= 0)) {
                                                    v230 = GetPrimitiveArrayCritical(v368, 0);
                                                    v370.m256i_i32[0] = *(v230 + v370.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v368, v230, 2);
                                                    v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                                    v370.m256i_i64[1] = v368;
                                                    v370.m256i_i32[4] = 1;
                                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                        v232 = GetPrimitiveArrayCritical(v368, 0);
                                                        v370.m256i_i32[2] = *(v232 + v370.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v368, v232, 2);
                                                        v370.m256i_i64[2] = 2;
                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                                        v370.m256i_i64[1] = v368;
                                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                            v234 = GetPrimitiveArrayCritical(v368, 0);
                                                            v370.m256i_i32[2] = *(v234 + v370.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v368, v234, 2);
                                                            v370.m256i_i64[2] = 3;
                                                            v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                                            v370.m256i_i64[1] = v368;
                                                            if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                v236 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v236 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v236, 2);
                                                                v370.m256i_i64[2] = 4;
                                                                v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                                                v370.m256i_i64[1] = v368;
                                                                if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                    v238 = GetPrimitiveArrayCritical(v368, 0);
                                                                    v370.m256i_i32[2] = *(v238 + v370.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v368, v238, 2);
                                                                    v370.m256i_i64[2] = 5;
                                                                    v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                                    v370.m256i_i64[1] = v368;
                                                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                        v240 = GetPrimitiveArrayCritical(v368, 0);
                                                                        v370.m256i_i32[2] = *(v240 + v370.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v368, v240, 2);
                                                                        v370.m256i_i64[2] = 6;
                                                                        v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                                        v370.m256i_i64[1] = v368;
                                                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                            v242 = GetPrimitiveArrayCritical(v368, 0);
                                                                            v370.m256i_i32[2] = *(v242 + v370.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v368, v242, 2);
                                                                            v370.m256i_i64[2] = 7;
                                                                            v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                                            v370.m256i_i64[1] = v368;
                                                                            if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                                                v244 = GetPrimitiveArrayCritical(v368, 0);
                                                                                v370.m256i_i32[2] = *(v244 + v370.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v368, v244, 2);
                                                                                v370.m256i_i64[0] = v370.m256i_u8[8];
                                                                                v370.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                v370.m256i_i32[2] = 8;
                                                                                v246 = new byte[8];
                                                                                v370.m256i_i64[1] = v246;
                                                                                if (v246 != 0) {
                                                                                    v394 = 0 + 1;
                                                                                    while (1) {
                                                                                        v380 = v375;
                                                                                        v381 = v381;
                                                                                        v370.m256i_i64[2] = v246;
                                                                                        v370.m256i_i32[6] = 0;
                                                                                        v371 = (int)(SHIBYTE(v370.m256i_i64[1]));
                                                                                        if (v370.m256i_i32[6] >= v246.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v246, v370.m256i_u32[6], 1, v371, String.class);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 1;
                                                                                        v371 = (int)(SBYTE6(v370.m256i_i64[1]));
                                                                                        v262 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v262) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 2;
                                                                                        v371 = (int)(SBYTE5(v370.m256i_i64[1]));
                                                                                        v264 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v264) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 3;
                                                                                        v266 = (int)(v370.m256i_i64[1] >>> 32);
                                                                                        v266 = SBYTE4(v370.m256i_i64[1]);
                                                                                        v267 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v267) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v266);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 4;
                                                                                        v269 = v370.m256i_i64[1] >> 24;
                                                                                        v269 = SBYTE3(v370.m256i_i64[1]);
                                                                                        v270 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v270) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v269);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 5;
                                                                                        v272 = v370.m256i_i64[1] >> 16;
                                                                                        v272 = SBYTE2(v370.m256i_i64[1]);
                                                                                        v273 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v273) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v272);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 6;
                                                                                        v275 = v370.m256i_i64[1] >> 8;
                                                                                        v275 = SBYTE1(v370.m256i_i64[1]);
                                                                                        v276 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v276) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v275);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 7;
                                                                                        v371 = (int)(((int)(v370.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v371 = (byte)v370.m256i_i64[1];
                                                                                        v278 = v370.m256i_i64[1].length;
                                                                                        if ((v370.m256i_i32[6] >= v278) || (v370.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v370.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v370.m256i_i64[1] = v370.m256i_i64[1].doFinal(v370.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v370.m256i_i32[4] = 0;
                                                                                        if (v370.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v282 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[4] >= v282) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v283 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[2] = *(v283 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v283, 2);
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u32[2]) << 56;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v370.m256i_i32[6] = 1;
                                                                                        v284 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v284) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v285 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v285 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v285, 2);
                                                                                        v370.m256i_i64[3] = 2;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 48;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v286 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v286) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v287 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v287 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v287, 2);
                                                                                        v370.m256i_i64[3] = 3;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 40;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v288 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v288) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v289 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v289 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v289, 2);
                                                                                        v370.m256i_i64[3] = 4;
                                                                                        v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 32;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v290 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v290) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v291 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v291 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v291, 2);
                                                                                        v370.m256i_i64[3] = 5;
                                                                                        v370.m256i_i64[1] = (int)(v370.m256i_i32[4] << 24);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v292 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v292) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v293 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v293 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v293, 2);
                                                                                        v370.m256i_i64[3] = 6;
                                                                                        v370.m256i_i64[1] = v370.m256i_u8[16] << 16;
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v294 = v370.m256i_i64[1].length;
                                                                                        if (v370.m256i_i32[6] >= v294) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v295 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v295 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v295, 2);
                                                                                        v370.m256i_i64[3] = 7;
                                                                                        v370.m256i_i64[1] = (int)(v370.m256i_i16[8] << 8);
                                                                                        v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                                        v296 = v370.m256i_i64[1].length;
                                                                                        if ((v370.m256i_i32[6] >= v296) || (v370.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v297 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                                        v370.m256i_i32[4] = *(v297 + v370.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v297, 2);
                                                                                        v370.m256i_i64[3] = 255;
                                                                                        v370.m256i_i64[1] = v370.m256i_u8[16];
                                                                                        *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                        v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                        if (v375 >= 0xFF) {
                                                                                        } else {
                                                                                            v298 = v375 + 1;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] != 0) {
                                                                                            if (v204 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v369) >= v204.length) || (((int)v369) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v204, (int)v369, 1, v370.m256i_i64[0], Cipher.class);
                                                                                            v368 = v380;
                                                                                            v369 = v381;
                                                                                            if (((int)v380) < ((int)v381)) {
                                                                                                if (v298 == 255) {
                                                                                                } else {
                                                                                                    v348 = v298 + 1;
                                                                                                }
                                                                                                v369 = v380;
                                                                                                v352 = v380 + 8;
                                                                                                v370.m256i_i32[0] = v380 + 8;
                                                                                                // goto LABEL_235;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(19585, v397))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v317 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v397 = v317.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v319 = NewGlobalRef(v397);
                                                                                                v310 = sub_46EF4360ED20(env, 19585, v319);
                                                                                            }
                                                                                            v368 = sub_46EF4360F510(env, v310);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v368 == 0) {
                                                                                                // goto LABEL_374;
                                                                                            }
                                                                                            if ((((int)v310) >= v368.length) || (((int)v310) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v204, (int)v310, 1, v370.m256i_i64[0], String.class);
                                                                                            v368 = v380;
                                                                                            v369 = v381;
                                                                                            if (((int)v380) >= ((int)v381)) {
                                                                                                tF.e = v204;
                                                                                                v361 = new ConcurrentHashMap();
                                                                                                if (v361 != 0) {
                                                                                                    if (v361 == 0) {
                                                                                                        // goto LABEL_374;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    tF.f = v361;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v298 == 255) {
                                                                                                // goto LABEL_326;
                                                                                            }
                                                                                            ++v298;
                                                                                        }
                                                                                        // label LABEL_326:
                                                                                        v376 = 0;
                                                                                        v381 = v381;
                                                                                        v369 = v380;
                                                                                        v378 = v380 + 8;
                                                                                        v370.m256i_i32[0] = v380 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v206 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v368 = v206.substring(v369);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(19588, v396))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v322 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v396 = v322.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v324 = NewGlobalRef(v396);
                                                                                            v321 = sub_46EF4360ED20(env, 19588, v324);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v368 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v368 = v368.getBytes(v321);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v369 = v394;
                                                                                        v370.m256i_i64[0] = v368;
                                                                                        v370.m256i_i32[2] = 0;
                                                                                        if (v368 == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v327 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[0] = *(v327 + v370.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v327, 2);
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        v370.m256i_i32[4] = 1;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v329 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v329 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v329, 2);
                                                                                        v370.m256i_i64[2] = 2;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v331 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v331 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v331, 2);
                                                                                        v370.m256i_i64[2] = 3;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v333 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v333 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v333, 2);
                                                                                        v370.m256i_i64[2] = 4;
                                                                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v335 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v335 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v335, 2);
                                                                                        v370.m256i_i64[2] = 5;
                                                                                        v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v337 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v337 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v337, 2);
                                                                                        v370.m256i_i64[2] = 6;
                                                                                        v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if (v370.m256i_i32[4] >= v368.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v370.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v339 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v339 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v339, 2);
                                                                                        v370.m256i_i64[2] = 7;
                                                                                        v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                                                        v370.m256i_i64[1] = v368;
                                                                                        if ((v370.m256i_i32[4] >= v368.length) || (v370.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v341 = GetPrimitiveArrayCritical(v368, 0);
                                                                                        v370.m256i_i32[2] = *(v341 + v370.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v368, v341, 2);
                                                                                        *v370.m256i_i8 = v370.m256i_u8[8] | ((int)v370.m256i_u64[0]);
                                                                                        *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                                        v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                                        v370.m256i_i32[2] = 8;
                                                                                        v370.m256i_i64[1] = new byte[8];
                                                                                        v394 = v394 + 1;
                                                                                        if (v370.m256i_i64[1] == 0) {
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
                                                // goto LABEL_362;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_374:
                    // label LABEL_375:
                    // goto LABEL_4;
                }
                // label LABEL_362:
                // goto LABEL_375;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
