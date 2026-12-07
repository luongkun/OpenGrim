package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/HA
public class HA {

    private ExecutorService b; // Ljava/util/concurrent/ExecutorService;
    private Object I; // Ljava/lang/Object;
    private Future m; // Ljava/util/concurrent/Future;
    private static int M; // I
    private static long a; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public HA(ExecutorService arg0, Object arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39af53b0  (()Ljava/util/concurrent/ExecutorService;)
    // lift confidence: medium
    public static ExecutorService r() {
            long v6;
            long v11;
            long v13;
            long v20;
            long v27;
            long v29;
            long v30;
            long v32;
            long v34;
            long v36;
            long v44;
            long v50;
            long v53;
            long v59;
            long v60;
            long v62;
            long v65;
            long v67;

        if (((int)(NativeSupport.raw(81234, v65))) == 0) {
            v11 = Object.lookup();
            return null;
            v13 = new Class[1];
            v13[0] = Runnable.class;
            v20 = MethodType.methodType();
            v27 = new Class[1];
            v27[0] = Runnable.class;
            v60 = (int)(((int)(v27 >>> 32)) >>> 32);
            v29 = MethodType.methodType();
            v60 = 6;
            v30 = MethodHandleNatives.linkMethodHandleConstant();
            v32 = new Class[1];
            v32[0] = Runnable.class;
            v34 = MethodType.methodType();
            return null;
            v36 = new Class[6];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v36[3] = MethodType.class;
            v36[4] = MethodHandle.class;
            v36[5] = MethodType.class;
            v44 = MethodType.methodType();
            v11.findStatic();
            return null;
            v62 = new Class[0];
            v50 = MethodType.methodType();
            v53 = new Object[6];
            v53[0] = v11;
            v53[1] = "newThread";
            v53[2] = v50;
            v53[3] = v20;
            v53[4] = v30;
            v53[5] = v34;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 81234, v59);
        }
        new Object[0];
        v6 = InternalUtil.invokeSpread();
        v67 = Executors.newSingleThreadExecutor(v6);
    }

    public boolean f() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef39af5f50  ((Ljava/util/concurrent/Callable;)V)
    // lift confidence: low
    public void v(Callable arg0) {
            long v9;
            long v15;
            long v20;
            long v21;
            long v25;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            long v47;
            long v48;
            long v52;
            long v58;
            long v59;
            long v64;
            long v65;
            long v67;
            long v69;
            long v75;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v104;
            long v105;
            long v107;
            long v109;
            long v114;
            long v115;
            long v119;
            long v120;
            long v124;
            long v126;
            long v133;
            long v138;
            long v147;
            long v149;
            long v155;
            long v157;
            long v159;
            long v166;
            long v168;
            long v174;
            long v176;
            long v182;
            long v185;
            long v187;
            long v193;
            long v195;
            long v197;
            long v200;
            long v204;
            long v212;
            long v216;
            long v221;
            long v224;
            long v226;
            long v232;
            long v239;
            long v240;
            long v242;
            long v244;

        v9 = HA.a ^ 0x54944874669;
        v240 = Objects.requireNonNull(arg0);
        if (self == 0) {
            // goto LABEL_119;
        }
        self.v();
        if (((int)(NativeSupport.raw(81235, v239))) == 0) {
            v67 = Object.lookup();
            return;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v75 = MethodType.methodType();
            return;
            v67.findStatic();
            v83 = new Class[2];
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v67;
            v94[1] = "\u00ca";
            v94[2] = v92;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 81235, v100);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v240 = v25.intValue();
        if (self.b != 0) {
            v242 = self.b.submit(arg0);
            if (self == 0) {
            }
            self.m = v242;
            if (((int)(NativeSupport.raw(81236, v239))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_104;
                }
                if (lookup == 0) {
                    // goto LABEL_104;
                }
                v104 = Object.lookup();
                // goto LABEL_104;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_212;
                }
                v159 = NativeSupport.raw(a1, 3, Class.class, 0);
                v47 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, v159, 0, MethodHandles.Lookup.class);
                v47 = env;
                if (String.class == 0) {
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, v159, 1, String.class);
                v47 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_212;
                }
                NativeSupport.raw(a1, v159, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_104;
                }
                v166 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                // goto LABEL_104;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_104;
                }
                v168 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_213;
                }
                NativeSupport.raw(a1, "a");
                v104.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_104;
                }
                v174 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_214;
                }
                v244 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_212;
                }
                v176 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_104;
                }
                v174 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_214:
                    v65 = NativeSupport.raw(a1);
                    // label LABEL_105:
                    v107 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v65, Pl.class)) != 0) {
                            // label LABEL_107:
                            if (((int)(NativeSupport.raw(81238, v239))) == 0) {
                                v124 = Object.lookup();
                                return;
                                v126 = new Class[3];
                                v126[0] = MethodHandles.Lookup.class;
                                v126[1] = String.class;
                                v126[2] = MethodType.class;
                                v133 = MethodType.methodType();
                                return;
                                v124.findStatic();
                                return;
                                v138 = new Class[3];
                                v138[0] = Object.class;
                                v138[1] = Long.TYPE;
                                v138[2] = Long.TYPE;
                                v147 = MethodType.methodType();
                                v149 = new Object[3];
                                v149[0] = v124;
                                v149[1] = "\u00ca";
                                v149[2] = v147;
                                v239 = InternalUtil.invokeMethodHandle();
                                v239 = InternalUtil.spreadOf();
                                v155 = NewGlobalRef(v239);
                                v239 = sub_46EF4360ED20(a1, 81238, v155);
                            }
                            v109 = new Object[3];
                            v109[0] = v65;
                            v114 = Long.valueOf();
                            v109[1] = v114;
                            v115 = Long.valueOf();
                            v109[2] = v115;
                            v119 = InternalUtil.invokeSpread();
                            if (v119 != 0) {
                                v120 = env;
                                // label LABEL_181:
                                NativeSupport.raw(a1);
                                return;
                            }
                            // goto LABEL_119;
                            return;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v65);
                    return;
                }
                v182 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v176[0] = v182;
                v176[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_104;
                }
                v185 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_212;
                }
                v187 = NativeSupport.raw(a1, 3, Object.class, 0, v176, v166);
                v187[0] = v104;
                v187[1] = "\u00ca";
                v187[2] = v185;
                if (InternalUtil.class == 0) {
                    // goto LABEL_104;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_104;
                }
                v239 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_104;
                }
                v239 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                v193 = NewGlobalRef(v239);
                v239 = sub_46EF4360ED20(a1, 81236, v193);
            }
            v32 = env;
            if (Object.class == 0) {
                v105 = NativeSupport.raw(a1);
                v157 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v105, Pl.class)) != 0) {
                        // goto LABEL_107;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v120 = env;
                // goto LABEL_181;
            }
            v33 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_104;
            }
            if (Long.class == 0) {
                // goto LABEL_104;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_104;
            }
            v39 = Long.valueOf();
            v33[0] = v39;
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            v40 = Long.valueOf();
            v33[1] = v40;
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_104;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_104;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_104;
            }
            v44 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (Boolean.class == 0) {
                // goto LABEL_104;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_104;
            }
            v240 = (int)(v44.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (((int)v240) == 0) {
                return;
            }
            v240 = v240 + 1;
            if (((int)(NativeSupport.raw(81237, v239))) != 0) {
                // label LABEL_52:
                v47 = env;
                v48 = NativeSupport.raw(a1, 3, Object.class, 0);
                v52 = Integer.valueOf();
                v48[0] = v52;
                v58 = Long.valueOf();
                v48[1] = v58;
                v59 = Long.valueOf();
                v48[2] = v59;
                InternalUtil.invokeSpread();
                v64 = env;
                if (NativeSupport.hasException()) {
                    v65 = NativeSupport.raw(a1);
                    // goto LABEL_105;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return;
                }
                // goto LABEL_104;
                // goto LABEL_212;
            }
            // label LABEL_104:
            v65 = NativeSupport.exceptionOccurred();
            // goto LABEL_105;
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v197 = NativeSupport.raw(a1, 3, Class.class, 0);
            v47 = env;
            // label LABEL_212:
            v65 = NativeSupport.raw(a1);
            // goto LABEL_105;
            NativeSupport.raw(a1, v197, 2, v200);
            if (methodType == 0) {
                // goto LABEL_104;
            }
            v204 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            // goto LABEL_104;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_104;
            }
            v168 = env;
            NativeSupport.raw(a1, "a");
            v244 = v195.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (Void.class == 0) {
                // goto LABEL_104;
            }
            v174 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v47 = env;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v212 = NativeSupport.raw(a1, 3, Class.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_104;
            }
            v174 = env;
            v216 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v212[0] = v216;
            if (Long.class == 0) {
                // goto LABEL_104;
            }
            v174 = env;
            v221 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v212[1] = v221;
            v212[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_104;
            }
            v224 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            v47 = env;
            v226 = NativeSupport.raw(a1, 3, Object.class, 0, v212, v204);
            v226[0] = v195;
            v226[1] = "\u00ca";
            v226[2] = v224;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v232 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 81237, v232);
            // goto LABEL_52;
            // goto LABEL_104;
            // goto LABEL_212;
            // goto LABEL_214;
            // label LABEL_213:
            v65 = NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        // label LABEL_119:
    }

    // native EA: 0x46ef39af8a50  (()Ljava/lang/Object;)
    // lift confidence: low
    public Object s() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v26;
            long v28;
            long v35;
            long v43;
            long v49;
            long v52;
            long v54;
            long v60;
            long v68;
            long v69;
            long v72;
            long v75;
            long v80;
            long v81;
            long v85;
            long v86;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            long v104;
            long v106;
            long v113;
            long v118;
            long v127;
            long v129;
            long v135;
            long v139;
            long v140;
            long v142;
            long v143;
            long v148;
            long v150;
            long v157;
            long v162;
            long v171;
            long v173;
            long v181;
            long v182;
            long v188;
            long v189;
            long v193;
            long v195;
            long v202;
            long v204;
            long v208;
            long v213;
            long v215;
            long v219;
            long v221;
            long v227;
            long v229;
            long v231;
            long v232;
            long v234;
            long v235;
            long v238;
            long v244;
            long v253;
            long v260;
            long v262;
            long v266;
            long v271;
            long v273;
            long v277;
            long v279;
            long v285;
            long v293;
            long v295;
            long v299;
            long v300;
            long v302;

        v7 = HA.a ^ 0x411AF140A39C;
        if (((int)(NativeSupport.raw(81239, v302))) == 0) {
            v26 = Object.lookup();
            return null;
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
            v54[1] = "\u00ca";
            v54[2] = v52;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 81239, v60);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v299 = v19.intValue();
        v300 = v299;
        if (v299 != 0) {
            // goto LABEL_19;
            v68 = env;
            if (NullPointerException.class == 0) {
                v69 = NativeSupport.raw(a1);
                // label LABEL_76:
                v72 = env;
                if (InterruptedException.class == 0) {
                    // goto LABEL_176;
                }
                if ((NativeSupport.raw(a1, v69, InterruptedException.class)) != 0) {
                    // label LABEL_78:
                    if (((int)(NativeSupport.raw(81241, v302))) != 0) {
                        // goto LABEL_79;
                    }
                    v104 = Object.lookup();
                    return null;
                    v106 = new Class[3];
                    v106[0] = MethodHandles.Lookup.class;
                    v106[1] = String.class;
                    v106[2] = MethodType.class;
                    v113 = MethodType.methodType();
                    return null;
                    v104.findStatic();
                    return null;
                    v118 = new Class[3];
                    v118[0] = Object.class;
                    v118[1] = Long.TYPE;
                    v118[2] = Long.TYPE;
                    v127 = MethodType.methodType();
                    v129 = new Object[3];
                    v129[0] = v104;
                    v129[1] = "\u00ca";
                    v129[2] = v127;
                    v302 = InternalUtil.invokeMethodHandle();
                    v302 = InternalUtil.spreadOf();
                    v135 = NewGlobalRef(v302);
                    // goto LABEL_136;
                }
                if ((v69 instanceof InterruptedException) == 0) {
                    // goto LABEL_177;
                }
                if (((int)(NativeSupport.raw(81240, v302))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_141;
                    }
                    if (lookup == 0) {
                        // goto LABEL_141;
                    }
                    v139 = Object.lookup();
                    // goto LABEL_141;
                    v90 = env;
                    if (Class.class == 0) {
                        // goto LABEL_222;
                    }
                    v195 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v90 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_222;
                    }
                    NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
                    v90 = env;
                    if (String.class == 0) {
                        // goto LABEL_222;
                    }
                    NativeSupport.raw(a1, v195, 1, String.class);
                    v90 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_222;
                    }
                    NativeSupport.raw(a1, v195, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_141;
                    }
                    v202 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_141;
                    }
                    // goto LABEL_141;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_141;
                    }
                    v204 = env;
                    if (self.findStatic == 0) {
                        v140 = NativeSupport.raw(a1);
                        // goto LABEL_223;
                    }
                    v293 = NativeSupport.raw(a1, "a");
                    v139.findStatic();
                    // goto LABEL_141;
                    v90 = env;
                    if (Class.class == 0) {
                        // goto LABEL_222;
                    }
                    v208 = NativeSupport.raw(a1, 3, Class.class, 0, v293, v202);
                    v90 = env;
                    if (Object.class == 0) {
                        // goto LABEL_222;
                    }
                    NativeSupport.raw(a1, v208, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_141;
                    }
                    v213 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_300;
                    }
                    v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v208[1] = v215;
                    v208[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_141;
                    }
                    v219 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_141;
                    }
                    v90 = env;
                    if (Object.class == 0) {
                        // label LABEL_222:
                        v140 = NativeSupport.raw(a1);
                        // goto LABEL_223;
                    }
                    v221 = NativeSupport.raw(a1, 3, Object.class, 0, v208);
                    v221[0] = v139;
                    v221[1] = "\u00ca";
                    v221[2] = v219;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_141;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_141;
                    }
                    v302 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_141;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_141;
                    }
                    v302 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_141;
                    }
                    v227 = NewGlobalRef(v302);
                    v302 = sub_46EF4360ED20(a1, 81240, v227);
                }
                v90 = env;
                v91 = NativeSupport.raw(a1, 3, Object.class, 0);
                v91[0] = v69;
                if (Long.class == 0) {
                    // goto LABEL_141;
                }
                if (Long.class == 0) {
                    // goto LABEL_141;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_141;
                }
                v97 = Long.valueOf();
                v91[1] = v97;
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                v98 = Long.valueOf();
                v91[2] = v98;
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_141;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_141;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_141;
                }
                v102 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                if (v102 != 0) {
                    Throw();
                    // label LABEL_141:
                    v140 = NativeSupport.exceptionOccurred();
                    // label LABEL_223:
                    v229 = env;
                    if (InterruptedException.class == 0) {
                        // goto LABEL_293;
                    }
                    if ((NativeSupport.raw(a1, v140, InterruptedException.class)) == 0) {
                        // goto LABEL_177;
                    }
                    // goto LABEL_78;
                }
                v213 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_141;
                // label LABEL_300:
                v140 = NativeSupport.raw(a1);
                // goto LABEL_223;
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_19:
            if (v102.m == 0) {
                return null;
            }
            v300 = v299;
            if (self == 0) {
                v142 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_260;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_144:
                    v143 = NativeSupport.exceptionOccurred();
                    // goto LABEL_145;
                }
            }
            if (HA.class == 0) {
                // goto LABEL_144;
            }
            if (self.m == 0) {
                // goto LABEL_144;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_144;
            }
            if (Future.class == 0) {
                // goto LABEL_144;
            }
            if (self.isDone == 0) {
                // goto LABEL_144;
            }
            if (self.m != 0) {
                v299 = (int)(self.m.isDone());
                if (((int)v299) == 0) {
                    return null;
                }
                // goto LABEL_62;
                // goto LABEL_90;
                // goto LABEL_144;
            }
            v142 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_144;
            // label LABEL_260:
            v143 = NativeSupport.raw(a1);
            // label LABEL_145:
            v72 = env;
            if ((NativeSupport.raw(a1, v143, InterruptedException.class)) != 0) {
                // label LABEL_147:
                if (((int)(NativeSupport.raw(81243, v302))) != 0) {
                    // label LABEL_79:
                    v75 = new Object[3];
                    v75[0] = v143;
                    v80 = Long.valueOf();
                    v75[1] = v80;
                    v81 = Long.valueOf();
                    v75[2] = v81;
                    v85 = InternalUtil.invokeSpread();
                    if (v85 == 0) {
                        // goto LABEL_262;
                    }
                    v86 = env;
                    // label LABEL_178:
                    NativeSupport.raw(a1);
                    return null;
                }
                v148 = Object.lookup();
                return null;
                v150 = new Class[3];
                v150[0] = MethodHandles.Lookup.class;
                v150[1] = String.class;
                v150[2] = MethodType.class;
                v157 = MethodType.methodType();
                return null;
                v148.findStatic();
                return null;
                v162 = new Class[3];
                v162[0] = Object.class;
                v162[1] = Long.TYPE;
                v162[2] = Long.TYPE;
                v171 = MethodType.methodType();
                v173 = new Object[3];
                v173[0] = v148;
                v173[1] = "\u00ca";
                v173[2] = v171;
                v302 = InternalUtil.invokeMethodHandle();
                v302 = InternalUtil.spreadOf();
                v135 = NewGlobalRef(v302);
                // label LABEL_136:
                v302 = sub_46EF4360ED20(a1, 81243, v135);
                // goto LABEL_79;
            }
            if ((v143 instanceof InterruptedException) == 0) {
                // label LABEL_177:
                v86 = env;
                // goto LABEL_178;
            }
            if (((int)(NativeSupport.raw(81242, v302))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_229;
                }
                if (lookup == 0) {
                    // goto LABEL_229;
                }
                v231 = Object.lookup();
                // goto LABEL_229;
                v181 = env;
                if (Class.class == 0) {
                    // goto LABEL_289;
                }
                v253 = NativeSupport.raw(a1, 3, Class.class, 0);
                v181 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_289;
                }
                NativeSupport.raw(a1, v253, 0, MethodHandles.Lookup.class);
                v181 = env;
                if (String.class == 0) {
                    // goto LABEL_289;
                }
                NativeSupport.raw(a1, v253, 1, String.class);
                v181 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_289;
                }
                NativeSupport.raw(a1, v253, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_229;
                }
                v260 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                // goto LABEL_229;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_229;
                }
                v262 = env;
                if (self.findStatic == 0) {
                    v232 = NativeSupport.raw(a1);
                    // goto LABEL_290;
                }
                v295 = NativeSupport.raw(a1, "a");
                v231.findStatic();
                // goto LABEL_229;
                v181 = env;
                if (Class.class == 0) {
                    // goto LABEL_289;
                }
                v266 = NativeSupport.raw(a1, 3, Class.class, 0, v295, v260);
                v181 = env;
                if (Object.class == 0) {
                    // goto LABEL_289;
                }
                NativeSupport.raw(a1, v266, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_229;
                }
                v271 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_304:
                    v232 = NativeSupport.raw(a1);
                    // label LABEL_290:
                    v229 = env;
                    if ((NativeSupport.raw(a1, v232, InterruptedException.class)) != 0) {
                        // goto LABEL_147;
                    }
                    // goto LABEL_177;
                    // label LABEL_293:
                    NativeSupport.raw(a1);
                    // goto LABEL_177;
                }
                v273 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v266[1] = v273;
                v266[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_229;
                }
                v277 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                v181 = env;
                if (Object.class == 0) {
                    // label LABEL_289:
                    v232 = NativeSupport.raw(a1);
                    // goto LABEL_290;
                }
                v279 = NativeSupport.raw(a1, 3, Object.class, 0, v266);
                v279[0] = v231;
                v279[1] = "\u00ca";
                v279[2] = v277;
                if (InternalUtil.class == 0) {
                    // goto LABEL_229;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_229;
                }
                v302 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_229;
                }
                v302 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                v285 = NewGlobalRef(v302);
                v302 = sub_46EF4360ED20(a1, 81242, v285);
            }
            v181 = env;
            v182 = NativeSupport.raw(a1, 3, Object.class, 0);
            v182[0] = v143;
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_229;
            }
            v188 = Long.valueOf();
            v182[1] = v188;
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v189 = Long.valueOf();
            v182[2] = v189;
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
            v193 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (v193 != 0) {
                Throw();
                // label LABEL_229:
                v232 = NativeSupport.exceptionOccurred();
                // goto LABEL_290;
            }
            v271 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_229;
            // goto LABEL_304;
            // goto LABEL_289;
            // label LABEL_176:
            NativeSupport.raw(a1);
            // goto LABEL_177;
            v69 = NativeSupport.exceptionOccurred();
            // goto LABEL_76;
        }
        v300 = 0;
        if (self == 0) {
            // label LABEL_90:
        }
        // label LABEL_62:
        if (self != 0) {
        }
        self.m = 0;
        if (Future.class == 0) {
            // goto LABEL_232;
        }
        if (self.get == 0) {
            // goto LABEL_232;
        }
        if (v193.m != 0) {
            v299 = v193.m.get();
            return null;
            // goto LABEL_232;
        }
        v234 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_232:
        v235 = NativeSupport.exceptionOccurred();
        // goto LABEL_233;
        v235 = NativeSupport.raw(a1);
        // label LABEL_233:
        v238 = env;
        if (InterruptedException.class != 0) {
            if ((NativeSupport.raw(a1, v235, InterruptedException.class)) != 0) {
                v299 = Thread.currentThread();
                if (v299 != 0) {
                    v299.interrupt();
                    // label LABEL_251:
                    return null;
                }
                // goto LABEL_262;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v244 = env;
        if (ExecutionException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_257;
        }
        if ((NativeSupport.raw(a1, v235, ExecutionException.class)) == 0) {
            // label LABEL_257:
            v86 = env;
            // goto LABEL_178;
        }
        if (v235 != 0) {
            v299 = v235.getCause();
            H9.y(v299);
            // goto LABEL_251;
        }
        // label LABEL_262:
    }

    // native EA: 0x46ef39afc0d0  (()V)
    // lift confidence: low
    public void v() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v24;
            long v26;
            long v33;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v64;
            long v65;
            long v68;
            long v71;
            long v72;
            long v78;
            long v79;
            long v83;
            byte v84;
            long v86;
            long v87;
            long v89;
            long v91;
            long v96;
            long v97;
            long v101;
            long v102;
            long v105;
            long v107;
            long v114;
            long v119;
            long v128;
            long v130;
            long v136;
            long v138;
            long v145;
            long v147;
            long v151;
            long v156;
            long v158;
            long v162;
            long v164;
            long v170;
            long v176;
            long v180;
            long v181;
            long v182;

        v7 = HA.a ^ 0x5970B693C534;
        if (((int)(NativeSupport.raw(81244, v180))) == 0) {
            v24 = Object.lookup();
            return;
            v26 = new Class[3];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = MethodType.class;
            v33 = MethodType.methodType();
            v24.findStatic();
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v24;
            v52[1] = "\u00ca";
            v52[2] = v50;
            v180 = InternalUtil.invokeMethodHandle();
            v180 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v180);
            v180 = sub_46EF4360ED20(a1, 81244, v58);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v181 = v19.intValue();
        v182 = v181;
        if (v181 != 0) {
            // goto LABEL_18;
        }
        if (self == 0) {
            v64 = env;
            if (NullPointerException.class == 0) {
                v65 = NativeSupport.raw(a1);
                // label LABEL_69:
                v68 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_107:
                    v102 = env;
                    // goto LABEL_108;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    v84 = v65 instanceof Pl;
                    // goto LABEL_93;
                }
                if (((int)(NativeSupport.raw(81245, v180))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_90;
                    }
                    if (lookup == 0) {
                        // goto LABEL_90;
                    }
                    v86 = Object.lookup();
                    // goto LABEL_90;
                    v71 = env;
                    if (Class.class == 0) {
                        // goto LABEL_163;
                    }
                    v138 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v71 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_163;
                    }
                    NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
                    v71 = env;
                    if (String.class == 0) {
                        // goto LABEL_163;
                    }
                    NativeSupport.raw(a1, v138, 1, String.class);
                    v71 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_163;
                    }
                    NativeSupport.raw(a1, v138, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_90;
                    }
                    v145 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_90;
                    }
                    // goto LABEL_90;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_90;
                    }
                    v147 = env;
                    if (self.findStatic == 0) {
                        v87 = NativeSupport.raw(a1);
                        // goto LABEL_91;
                    }
                    v176 = NativeSupport.raw(a1, "a");
                    v86.findStatic();
                    // goto LABEL_90;
                    v71 = env;
                    if (Class.class == 0) {
                        // goto LABEL_163;
                    }
                    v151 = NativeSupport.raw(a1, 3, Class.class, 0, v176, v145, MethodHandles.Lookup.class, v180);
                    v71 = env;
                    if (Object.class == 0) {
                        // goto LABEL_163;
                    }
                    NativeSupport.raw(a1, v151, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_90;
                    }
                    v156 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_169;
                    }
                    v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v151[1] = v158;
                    v151[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_90;
                    }
                    v162 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_90;
                    }
                    v71 = env;
                    if (Object.class == 0) {
                        // goto LABEL_163;
                    }
                    v164 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
                    v164[0] = v86;
                    v164[1] = "\u00ca";
                    v164[2] = v162;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_90;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_90;
                    }
                    v180 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_90;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_90;
                    }
                    v180 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_90;
                    }
                    v170 = NewGlobalRef(v180);
                    v180 = sub_46EF4360ED20(a1, 81245, v170);
                }
                v71 = env;
                v72 = NativeSupport.raw(a1, 3, Object.class, 0);
                v72[0] = v65;
                if (Long.class == 0) {
                    // goto LABEL_90;
                }
                if (Long.class == 0) {
                    // goto LABEL_90;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_90;
                }
                v78 = Long.valueOf();
                v72[1] = v78;
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                v79 = Long.valueOf();
                v72[2] = v79;
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_90;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_90;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_90;
                }
                v83 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                if (v83 == 0) {
                    // goto LABEL_167;
                }
                Throw();
                // goto LABEL_90;
                // label LABEL_163:
                v87 = NativeSupport.raw(a1);
                // goto LABEL_91;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
        }
        // label LABEL_68:
        v65 = NativeSupport.exceptionOccurred();
        // goto LABEL_69;
        if (v83 == 0) {
            // label LABEL_62:
            // label LABEL_18:
            self.m = 0;
            return;
        }
        // goto LABEL_55;
        v156 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_169;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_55:
        if (HA.class == 0) {
            // goto LABEL_90;
        }
        if (self.m == 0) {
            // goto LABEL_90;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        v182 = 0;
        if (Future.class == 0) {
            // goto LABEL_90;
        }
        if (self.cancel == 0) {
            // goto LABEL_90;
        }
        if (self.m != 0) {
            v181 = self.m.cancel(v182);
            // goto LABEL_62;
            // goto LABEL_90;
        }
        // label LABEL_167:
        v156 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_90;
        // label LABEL_169:
        v87 = NativeSupport.raw(a1);
        // goto LABEL_91;
        // label LABEL_90:
        v87 = NativeSupport.exceptionOccurred();
        // label LABEL_91:
        v89 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v84 = NativeSupport.raw(a1, v87, Pl.class);
        // label LABEL_93:
        if (v84 == 0) {
            // goto LABEL_107;
        }
        if (((int)(NativeSupport.raw(81246, v180))) == 0) {
            v105 = Object.lookup();
            return;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v114 = MethodType.methodType();
            return;
            v105.findStatic();
            return;
            v119 = new Class[3];
            v119[0] = Object.class;
            v119[1] = Long.TYPE;
            v119[2] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v105;
            v130[1] = "\u00ca";
            v130[2] = v128;
            v180 = InternalUtil.invokeMethodHandle();
            v180 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v180);
            v180 = sub_46EF4360ED20(a1, 81246, v136);
        }
        v91 = new Object[3];
        v91[0] = v87;
        v96 = Long.valueOf();
        v91[1] = v96;
        v97 = Long.valueOf();
        v91[2] = v97;
        v101 = InternalUtil.invokeSpread();
        if (v101 != 0) {
            v102 = env;
            // label LABEL_108:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef39afe0d0  ((Ljava/lang/Runnable;)Ljava/lang/Thread;)
    // lift confidence: low
    private static Thread lambda$newThread$0(Runnable arg0) {
            long v7;
            long v14;

        v7 = new Thread();
        if (v7 != 0) {
            super.<init>(arg0);
            v14 = 1;
            if (v7 != 0) {
                v7.setDaemon(v14);
        }
        }
            return v14 = 1;
    }

    public static void N(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int Y() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int L() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39afe260  ((Ljava/lang/Exception;)Ljava/lang/Exception;)
    // lift confidence: high
    private static Exception a(Exception arg0) {
        return arg0;
    }

    // native EA: 0x46ef39afe270  ((JJ)I)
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
        if (HA.class == 0) {
            // goto LABEL_138;
        }
        if (HA.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (HA.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= HA.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (HA.d[0] != 0) {
            // goto LABEL_7;
        }
        if (HA.class == 0) {
            // goto LABEL_138;
        }
        if (HA.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (HA.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= HA.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((HA.c[0] != 0) && ((HA.c[0] instanceof String) != 0)) {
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
                    v62 = ((-16) + ((v5 >> 35) & 0x7F)) + ((((-16) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = HA.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (HA.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = HA.c[0].toCharArray();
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
                        if (HA.class == 0) {
                            break;
                        }
                        if (HA.d == 0) {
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
                        if (HA.d == 0) {
                            // goto LABEL_135;
                        }
                        HA.d[(int)v6] = v50;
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

    // native EA: 0x46ef39aff290  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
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
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;
            Object[] v102 = new Object[4];
            Object[] v105 = new Object[3];
            Object[] v107 = new Object[4];
            Object[] v109 = new Object[4];
            Object[] v111 = new Object[5];
            Object[] v114 = new Object[5];
            Object[] v117 = new Object[4];
            Object[] v118 = new Object[8];
            Object[] v120 = new Object[8];
            Object[] v122 = new Object[11];

        if (((int)(NativeSupport.raw(81247, v87))) != 0) {
            if (HA.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x200056004F0055);
            v87 = v38.intern();
            v40 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(env, 81247, v40);
            if (HA.c == 0) {
                // goto LABEL_65;
            }
        }
        HA.c[0] = v87;
        HA.c[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(81248, v86))) != 0) {
            if (HA.d == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v86 = v42.intern();
            v44 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(env, 81248, v44);
            if (HA.d == 0) {
                // goto LABEL_65;
            }
        }
        HA.d[1] = v86;
        HA.c[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(81249, v85))) != 0) {
            if (HA.d == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v85 = v45.intern();
            v47 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 81249, v47);
            if (HA.d == 0) {
                // goto LABEL_65;
            }
        }
        HA.d[2] = v85;
        if (((int)(NativeSupport.raw(81250, v84))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v84 = v48.intern();
            v50 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(env, 81250, v50);
        }
        HA.c[3] = v84;
        if (((int)(NativeSupport.raw(81251, v83))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0xB004E00780057);
            v83 = v51.intern();
            v53 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(env, 81251, v53);
        }
        HA.c[4] = v83;
        HA.c[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(81252, v82))) != 0) {
            if (HA.d != 0) {
                // goto LABEL_43;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v82 = v54.intern();
            v56 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(env, 81252, v56);
            if (HA.d != 0) {
                // label LABEL_43:
                HA.d[5] = v82;
                if (((int)(NativeSupport.raw(81253, v81))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v81 = v57.intern();
                    v59 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 81253, v59);
                }
                HA.c[6] = v81;
                if (((int)(NativeSupport.raw(81254, v80))) != 0) {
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
                    v60 = NativeSupport.newString(stack);
                    v80 = v60.intern();
                    v62 = NewGlobalRef(v80);
                    v80 = sub_46EF4360ED20(env, 81254, v62);
                }
                HA.c[7] = v80;
                if (((int)(NativeSupport.raw(81255, v79))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v79 = v63.intern();
                    v65 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 81255, v65);
                }
                HA.c[8] = v79;
                if (((int)(NativeSupport.raw(81256, v78))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v78 = v66.intern();
                    v68 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 81256, v68);
                }
                HA.c[9] = v78;
                if (((int)(NativeSupport.raw(81257, v77))) != 0) {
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
                    v77 = v69.intern();
                    v71 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 81257, v71);
                }
                HA.c[10] = v77;
                if (((int)(NativeSupport.raw(81258, v76))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v76 = v72.intern();
                    v74 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 81258, v74);
                }
                HA.c[11] = v76;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef39b009d0  ((JJ)Ljava/lang/Class;)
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

        v53 = HA.a(arg0);
        v54 = v53;
        if (HA.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= HA.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((HA.c[0] == 0) || (v15 = HA.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((HA.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (HA.class == 0) {
            // goto LABEL_41;
        }
        if (HA.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (HA.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, HA.class, HA.d);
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
        if (HA.class == 0) {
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
        if (HA.class == 0) {
            // goto LABEL_41;
        }
        if (HA.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, HA.class, HA.c);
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

    // native EA: 0x46ef39b011b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39b01630  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (HA.class == 0) {
            // goto LABEL_4;
        }
        if (HA.a == 0) {
            // goto LABEL_4;
        }
        v30 = HA.a(arg0);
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
                if (HA.class == 0) {
                    // goto LABEL_4;
                }
                if (HA.b == 0) {
                    // goto LABEL_4;
                }
                v30 = HA.b(v30);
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

    // native EA: 0x46ef39b01a10  ((JJ)Ljava/lang/reflect/Field;)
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

        if (HA.class == 0) {
            // goto LABEL_4;
        }
        if (HA.a == 0) {
            // goto LABEL_4;
        }
        v150 = HA.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HA.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (HA.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= HA.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (HA.c[0] != 0) {
            v16 = HA.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (HA.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (HA.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < HA.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (HA.d[0] != 0) {
                        v150 = HA.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (HA.d[0] != 0) {
                            v150 = HA.d[0].substring(v151);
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
                            if (HA.class == 0) {
                                // goto LABEL_4;
                            }
                            if (HA.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = HA.b(v150);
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
                            if (HA.d[0] != 0) {
                                v150 = HA.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (HA.d[0] != 0) {
                                    v150 = HA.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (HA.d[0] != 0) {
                                        v150 = HA.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = HA.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (HA.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = HA.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (HA.c == 0) {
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
                                                if (HA.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                HA.c[(int)v151] = v124;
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
                                                        if (HA.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (HA.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = HA.b(v150);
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
                                            if (HA.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = HA.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(81259, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 81259, v94);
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
                                                if (((int)(NativeSupport.raw(81260, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 81260, v148);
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
                                            if (HA.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = HA.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = HA.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (HA.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (HA.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = HA.b(&0x19085B990E8F2);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = HA.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (HA.class == 0) {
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
        v108 = HA.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (HA.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = HA.c[0].getKey();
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

    // native EA: 0x46ef39b03a20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39b041a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (HA.class == 0) {
            // goto LABEL_4;
        }
        if (HA.a == 0) {
            // goto LABEL_4;
        }
        v37 = HA.a(arg0);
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
                if (HA.class == 0) {
                    // goto LABEL_4;
                }
                if (HA.b == 0) {
                    // goto LABEL_4;
                }
                v37 = HA.b(v37);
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

    // native EA: 0x46ef39b04600  ((JJ)Ljava/lang/reflect/Method;)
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

        if (HA.class == 0) {
            // goto LABEL_4;
        }
        if (HA.a == 0) {
            // goto LABEL_4;
        }
        v315 = HA.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HA.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (HA.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= HA.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((HA.c[0] == 0) || (v16 = HA.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = HA.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (HA.c[0] != 0) {
                v315 = HA.c[0].getKey();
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
        if (HA.class == 0) {
            // goto LABEL_4;
        }
        if (HA.b == 0) {
            // goto LABEL_4;
        }
        v315 = HA.b(v315);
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
                if (HA.class == 0) {
                    // goto LABEL_4;
                }
                if (HA.b == 0) {
                    // goto LABEL_4;
                }
                v315 = HA.b(v315);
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
        if (HA.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (HA.a == 0) {
                // goto LABEL_4;
            }
            v315 = HA.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(81261, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 81261, v105);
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
                v315 = HA.b(&0x19085B990E8F2);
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
                            if (HA.class == 0) {
                                // goto LABEL_4;
                            }
                            if (HA.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = HA.b(v315);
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
                        if (HA.c == 0) {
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
                        if (HA.c == 0) {
                            // goto LABEL_289;
                        }
                        HA.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(81262, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 81262, v172);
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
                        if (((int)(NativeSupport.raw(81263, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 81263, v197);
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
                        if (HA.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = HA.c[0].getName();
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
                        if (HA.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = HA.c[0].getName();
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
                                if (((int)(NativeSupport.raw(81264, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 81264, v223);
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
                        if (HA.class == 0) {
                            // goto LABEL_4;
                        }
                        if (HA.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = HA.b(&0x19085B990E8F2);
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
            if (HA.class == 0) {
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

    // native EA: 0x46ef39b07b20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 195)) > 0x25) || (, !(_bittest64(&0x2000800001, (int)(v139 + 61))))) {
            if (((int)v139) != 119) {
                if (HA.class == 0) {
                    // goto LABEL_19;
                }
                if (HA.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (HA.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, HA.class, HA.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (HA.c == 0) {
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
                v139 = NativeSupport.raw(a1, HA.class, HA.c);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (HA.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, HA.class, HA.a, arg4);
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
                                    if (v139 == 202) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 109) {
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
        if (HA.class == 0) {
            // goto LABEL_19;
        }
        if (HA.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, HA.class, HA.c, arg4);
        v20 = env;
        if (HA.c == 0) {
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
        v139 = NativeSupport.raw(a1, HA.class, HA.c);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (HA.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, HA.class, HA.a, arg4);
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
                            case 119:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 218:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 232:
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
        if (((int)(NativeSupport.raw(81265, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 81265, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(81266, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 81266, v111);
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
        if (((int)(NativeSupport.raw(81267, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 81267, v114);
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

    // native EA: 0x46ef39b09930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = HA.a(arg0);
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

    // native EA: 0x46ef39b09fe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (HA.class == 0) {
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
        if (HA.class == 0) {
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
        if (((int)(NativeSupport.raw(81268, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 81268, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(81269, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 81269, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(81270, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 81270, v79);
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
            super.<init>(v86, HA.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39b0b190  (()V)
    // lift confidence: medium
    private static void _c9939a8a3995239082323ef1fb0155cb() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v40;
            long v45;
            long v46;
            long v52;
            long v54;
            long v61;
            long v69;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v96;
            long v104;
            long v109;
            long v118;
            long v120;
            long v124;
            long v129;
            long v130;

        v130 = Object.lookup();
        if (v130 != 0) {
            v130 = v130.lookupClass();
            v130 = odd.Qc(v130);
            HA.a = v130;
            v13 = HA.a ^ 0x73B0B0EE2795;
            v130 = (int)(((HA.a ^ 0x73B0B0EE2795) >> 32) >>> 32);
            v130 = 12;
            v130 = new Object[(int)v130];
            if (v130 != 0) {
                HA.c = v130;
                v130 = 12;
                v130 = new String[(int)v130];
                if (v130 != 0) {
                    HA.d = v130;
                    HA.a();
                    if (((int)(NativeSupport.raw(81271, v129))) == 0) {
                        v52 = Object.lookup();
                        return;
                        v54 = new Class[3];
                        v54[0] = MethodHandles.Lookup.class;
                        v54[1] = String.class;
                        v54[2] = MethodType.class;
                        v61 = MethodType.methodType();
                        v52.findStatic();
                        v69 = new Class[2];
                        v69[0] = Long.TYPE;
                        v69[1] = Long.TYPE;
                        v77 = MethodType.methodType();
                        v79 = new Object[3];
                        v79[0] = v52;
                        v79[1] = "\u00ca";
                        v79[2] = v77;
                        v129 = InternalUtil.invokeMethodHandle();
                        v129 = InternalUtil.spreadOf();
                        v85 = NewGlobalRef(v129);
                        v129 = sub_46EF4360ED20(a1, 81271, v85);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v130 = v33.intValue();
                    v130 = 37;
                    if (((int)(NativeSupport.raw(81272, v129))) == 0) {
                        v87 = Object.lookup();
                        return;
                        v89 = new Class[3];
                        v89[0] = MethodHandles.Lookup.class;
                        v89[1] = String.class;
                        v89[2] = MethodType.class;
                        v96 = MethodType.methodType();
                        return;
                        v87.findStatic();
                        v104 = new Class[3];
                        v109 = env;
                        NativeSupport.raw(a1, v104, 0, Integer.TYPE);
                        v104[1] = Long.TYPE;
                        v104[2] = Long.TYPE;
                        v118 = MethodType.methodType();
                        v120 = new Object[3];
                        v120[0] = v87;
                        v120[1] = "\u00ca";
                        v120[2] = v118;
                        v129 = InternalUtil.invokeMethodHandle();
                        v129 = InternalUtil.spreadOf();
                        v124 = NewGlobalRef(v129);
                        v129 = sub_46EF4360ED20(a1, 81272, v124);
                    }
                    v36 = new Object[3];
                    v40 = Integer.valueOf();
                    v36[0] = v40;
                    v45 = Long.valueOf();
                    v36[1] = v45;
                    v46 = Long.valueOf();
                    v36[2] = v46;
                    InternalUtil.invokeSpread();
                }
            }
        }
    }

}
