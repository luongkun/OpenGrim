package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Nu
public class Nu implements th {

    public static mb g; // La/mb;
    public static mb K; // La/mb;
    public static mb D; // La/mb;
    protected p_ i; // La/p_;
    protected Function Y; // Ljava/util/function/Function;
    private mb z; // La/mb;
    private static long a; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public Nu(p_ arg0, mb arg1, Supplier arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d51fbe0  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture I() {
            long v9;
            long v16;
            long v22;
            long v26;
            long v42;
            long v44;
            long v45;
            long v47;
            long v50;
            long v53;
            long v61;
            long v64;
            long v68;
            long v74;
            long v75;
            long v77;
            long v80;
            long v81;
            long v82;
            long v83;
            long v87;

        if (self.z == 0) {
            // goto LABEL_37;
        }
        v9 = new yH();
        if (v9 == 0) {
            return null;
        }
        if (v9 == 0) {
            // goto LABEL_37;
        }
        super.<init>();
        if (self.i == 0) {
            // label LABEL_37:
            return null;
        }
        v83 = self.i.K(self.z.DZ(), v9);
        if (((int)(NativeSupport.raw(72882, v82))) == 0) {
            v22 = Object.lookup();
            v26 = new Class[1];
            v26[0] = Object.class;
            v87 = MethodType.methodType();
            v81 = new Class[1];
            v42 = env;
            NativeSupport.raw(a1, v81, 0);
            v75 = (int)(((int)(v81 >>> 32)) >>> 32);
            v44 = MethodType.methodType();
            v75 = 6;
            v45 = MethodHandleNatives.linkMethodHandleConstant();
            v47 = new Class[1];
            v47[0] = O5.class;
            v81 = MethodType.methodType();
            return null;
            v50 = new Class[6];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v50[3] = MethodType.class;
            v50[4] = MethodHandle.class;
            v50[5] = MethodType.class;
            v61 = MethodType.methodType();
            return null;
            v80 = v22.findStatic();
            return null;
            v77 = new Class[0];
            v64 = MethodType.methodType();
            v68 = new Object[6];
            v68[0] = v22;
            v68[1] = "apply";
            v68[2] = v64;
            v68[3] = v87;
            v68[4] = v45;
            v68[5] = v81;
            v82 = InternalUtil.invokeMethodHandle();
            v82 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(a1, 72882, v74);
        }
        new Object[0];
        v16 = InternalUtil.invokeSpread();
        if (v83 != 0) {
            v83 = v83.thenApply(v16);
            return null;
        }
        // goto LABEL_37;
    }

    // native EA: 0x46ef3d520c30  ((La/C0E;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture p(C0E arg0) {
            long v17;
            long v18;

        if (self.z == 0) {
            // goto LABEL_23;
        }
        v18 = self.z.DF();
        v17 = self.o(v18);
        return null;
        // goto LABEL_23;
    }

    // native EA: 0x46ef3d520fc0  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture t(int[] arg0) {
            long v15;
            long v20;
            long v24;
            int v39;
            long v41;
            long v43;
            long v45;
            long v47;
            long v55;
            long v61;
            long v65;
            long v71;
            long v72;
            long v74;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v84;

        if (self.z == 0) {
            // goto LABEL_29;
        }
        v81 = self.z.D2();
        v82 = CO.C(arg0);
        v80 = self.o(v81);
        if (((int)(NativeSupport.raw(72884, v77))) == 0) {
            v20 = Object.lookup();
            v24 = new Class[1];
            v24[0] = Object.class;
            v84 = MethodType.methodType();
            v39 = ((long)(new Class[0])) >> 32;
            v72 = (int)(v39 >>> 32);
            v41 = MethodType.methodType();
            return null;
            v72 = 5;
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v43 = new Class[1];
            v43[0] = L6.class;
            v45 = MethodType.methodType();
            return null;
            v47 = new Class[6];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v47[3] = MethodType.class;
            v47[4] = MethodHandle.class;
            v47[5] = MethodType.class;
            v55 = MethodType.methodType();
            v78 = v20.findStatic();
            return null;
            v74 = new Class[0];
            v61 = MethodType.methodType();
            v65 = new Object[6];
            v65[0] = v20;
            v65[1] = "apply";
            v65[2] = v61;
            v65[3] = v84;
            v65[4] = v79;
            v65[5] = v45;
            v77 = InternalUtil.invokeMethodHandle();
            v77 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 72884, v71);
        }
        new Object[0];
        v15 = InternalUtil.invokeSpread();
        if (v80 != 0) {
            v80 = v80.thenApply(v15);
            return null;
        }
        // goto LABEL_29;
    }

    // native EA: 0x46ef3d521e90  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture T(int[] arg0) {
            long v16;
            long v17;

        if (self.z == 0) {
            // label LABEL_19:
            return null;
        }
        v17 = self.z.Dx();
        v16 = self.o(v17);
        return null;
        // goto LABEL_19;
    }

    // native EA: 0x46ef3d522190  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture C(int[] arg0) {
            long v15;
            long v20;
            long v24;
            int v39;
            long v41;
            long v43;
            long v45;
            long v47;
            long v55;
            long v61;
            long v65;
            long v71;
            long v72;
            long v74;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v84;

        if (self.z == 0) {
            // goto LABEL_29;
        }
        v81 = self.z.Dw();
        v82 = CO.C(arg0);
        v80 = self.o(v81);
        if (((int)(NativeSupport.raw(72883, v77))) == 0) {
            v20 = Object.lookup();
            v24 = new Class[1];
            v24[0] = Object.class;
            v84 = MethodType.methodType();
            v39 = ((long)(new Class[0])) >> 32;
            v72 = (int)(v39 >>> 32);
            v41 = MethodType.methodType();
            return null;
            v72 = 5;
            v79 = MethodHandleNatives.linkMethodHandleConstant();
            v43 = new Class[1];
            v43[0] = L6.class;
            v45 = MethodType.methodType();
            return null;
            v47 = new Class[6];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v47[3] = MethodType.class;
            v47[4] = MethodHandle.class;
            v47[5] = MethodType.class;
            v55 = MethodType.methodType();
            v78 = v20.findStatic();
            return null;
            v74 = new Class[0];
            v61 = MethodType.methodType();
            v65 = new Object[6];
            v65[0] = v20;
            v65[1] = "apply";
            v65[2] = v61;
            v65[3] = v84;
            v65[4] = v79;
            v65[5] = v45;
            v77 = InternalUtil.invokeMethodHandle();
            v77 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v77);
            v77 = sub_46EF4360ED20(env, 72883, v71);
        }
        new Object[0];
        v15 = InternalUtil.invokeSpread();
        if (v80 != 0) {
            v80 = v80.thenApply(v15);
            return null;
        }
        // goto LABEL_29;
    }

    // native EA: 0x46ef3d523060  ((Ljava/util/function/Consumer;)V)
    // lift confidence: low
    public void B(Consumer arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v29;
            long v33;
            long v36;
            long v37;
            long v43;
            long v44;
            long v48;
            long v52;
            long v58;
            long v59;
            long v64;
            long v65;
            long v67;
            long v69;
            long v76;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v102;
            long v108;
            long v120;
            long v124;
            long v126;
            long v127;
            long v129;
            long v132;
            long v140;
            long v147;
            long v149;
            long v153;
            long v159;
            long v161;
            long v162;
            long v165;
            long v167;
            long v168;
            long v175;
            long v177;
            long v183;
            long v185;
            long v190;
            long v193;
            long v195;
            long v201;
            long v203;
            long v205;
            long v212;
            long v214;
            long v220;
            long v222;
            long v228;
            long v231;
            long v233;
            long v239;
            long v241;
            long v243;
            long v248;
            long v249;
            long v253;
            long v254;
            long v258;
            long v260;
            long v267;
            long v272;
            long v281;
            long v283;
            long v289;
            long v291;
            long v299;
            long v300;
            long v301;
            long v302;
            long v305;
            long v306;
            long v307;

        v9 = Nu.a ^ 0x493F2B33F691;
        if (((int)(NativeSupport.raw(72886, v299))) == 0) {
            v67 = Object.lookup();
            return;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v76 = MethodType.methodType();
            v307 = v67.findStatic();
            return;
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v67;
            v92[1] = "v";
            v92[2] = v90;
            v299 = InternalUtil.invokeMethodHandle();
            v299 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v299);
            v299 = sub_46EF4360ED20(a1, 72886, v98);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v301 = Objects.requireNonNull(arg0);
        if (self.z == 0) {
            // goto LABEL_228;
        }
        v302 = self.z.Db();
        if (((int)(NativeSupport.raw(72887, v299))) == 0) {
            v102 = Object.lookup();
            v108 = new Class[1];
            v108[0] = Object.class;
            v307 = MethodType.methodType();
            v120 = new Class[2];
            v120[0] = Consumer.class;
            v124 = env;
            NativeSupport.raw(a1, v120, 1);
            v291 = (int)(((int)(v120 >>> 32)) >>> 32);
            v126 = MethodType.methodType();
            v291 = 5;
            v127 = MethodHandleNatives.linkMethodHandleConstant();
            v129 = new Class[1];
            v129[0] = O5.class;
            v306 = MethodType.methodType();
            return;
            v132 = new Class[6];
            v132[0] = MethodHandles.Lookup.class;
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v132[3] = MethodType.class;
            v132[4] = MethodHandle.class;
            v132[5] = MethodType.class;
            v140 = MethodType.methodType();
            return;
            v305 = v102.findStatic();
            v147 = new Class[2];
            v147[0] = Nu.class;
            v147[1] = Consumer.class;
            v149 = MethodType.methodType();
            v153 = new Object[6];
            v153[0] = v102;
            v153[1] = "accept";
            v153[2] = v149;
            v153[3] = v307;
            v153[4] = v127;
            v153[5] = v306;
            v299 = InternalUtil.invokeMethodHandle();
            v299 = InternalUtil.spreadOf();
            v159 = NewGlobalRef(v299);
            v299 = sub_46EF4360ED20(a1, 72887, v159);
        }
        v29 = new Object[2];
        v29[0] = self;
        v29[1] = arg0;
        v33 = InternalUtil.invokeSpread();
        if (self.i == 0) {
            // goto LABEL_228;
        }
        self.i.L(v302);
        if (((int)(NativeSupport.raw(72888, v299))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_148;
            }
            if (lookup == 0) {
                // goto LABEL_148;
            }
            v161 = Object.lookup();
            // goto LABEL_148;
            v167 = env;
            if (Class.class == 0) {
                // goto LABEL_210;
            }
            v168 = NativeSupport.raw(a1, 3, Class.class, 0);
            v167 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
            v167 = env;
            if (String.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, v168, 1, String.class);
            v167 = env;
            if (MethodType.class == 0) {
                // goto LABEL_210;
            }
            NativeSupport.raw(a1, v168, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_148;
            }
            v175 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            // goto LABEL_148;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_148;
            }
            v177 = env;
            if (self.findStatic == 0) {
                v162 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            NativeSupport.raw(a1, aBxes);
            v161.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            if (Boolean.class == 0) {
                // goto LABEL_148;
            }
            v183 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_211:
                v162 = NativeSupport.raw(a1);
                // label LABEL_149:
                v165 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v162, Pl.class)) != 0) {
                        // goto LABEL_216;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v162);
                return;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v167 = env;
            if (Class.class == 0) {
                // goto LABEL_210;
            }
            v185 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_148;
            }
            v183 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_211;
            }
            v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v185[0] = v190;
            v185[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_148;
            }
            v193 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            v167 = env;
            if (Object.class == 0) {
                // label LABEL_210:
                v162 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            v195 = NativeSupport.raw(a1, 3, Object.class, 0, v185, v175);
            v195[0] = v161;
            v195[1] = "v";
            v195[2] = v193;
            if (InternalUtil.class == 0) {
                // goto LABEL_148;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_148;
            }
            v299 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_148;
            }
            v299 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            v201 = NewGlobalRef(v299);
            v299 = sub_46EF4360ED20(a1, 72888, v201);
        }
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_209;
        }
        v37 = NativeSupport.raw(a1, 2, Object.class, 0);
        v43 = Long.valueOf();
        v37[0] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        v44 = Long.valueOf();
        v37[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        v48 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        v300 = (int)(v48.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        if (((int)v300) != 0) {
            return;
        }
        v300 = 4;
        v300 = new String[(int)v300];
        if (v300 != 0) {
            if (((int)(NativeSupport.raw(72889, v299))) != 0) {
                // goto LABEL_57;
            }
            v203 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_209;
            }
            v205 = NativeSupport.raw(a1, 3, Class.class, 0);
            v36 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v205, 0, MethodHandles.Lookup.class);
            v36 = env;
            if (String.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v205, 1, String.class);
            v36 = env;
            if (MethodType.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v205, 2, MethodType.class);
            v212 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            v214 = env;
            if (self.findStatic == 0) {
                v65 = NativeSupport.raw(a1);
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, aBxes);
            v203.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            v220 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_209;
            }
            v222 = NativeSupport.raw(a1, 3, Class.class, 0);
            v167 = env;
            NativeSupport.raw(a1, v222, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_148;
            }
            v183 = env;
            v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v222[1] = v228;
            v222[2] = Long.TYPE;
            v231 = MethodType.methodType();
            v167 = env;
            v233 = NativeSupport.raw(a1, 3, Object.class, 0, v222, v212);
            v233[0] = v203;
            v233[1] = "v";
            v233[2] = v231;
            v299 = InternalUtil.invokeMethodHandle();
            v299 = InternalUtil.spreadOf();
            v239 = NewGlobalRef(v299);
            v299 = sub_46EF4360ED20(a1, 72889, v239);
            // label LABEL_57:
            v36 = env;
            v52 = NativeSupport.raw(a1, 3, Object.class, 0);
            v52[0] = v300;
            v58 = Long.valueOf();
            v52[1] = v58;
            v59 = Long.valueOf();
            v52[2] = v59;
            InternalUtil.invokeSpread();
            v64 = env;
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.raw(a1);
                // goto LABEL_214;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return;
            }
            // goto LABEL_213;
            // label LABEL_209:
            v65 = NativeSupport.raw(a1);
            // goto LABEL_214;
            // goto LABEL_148;
            // goto LABEL_210;
            // label LABEL_148:
            v162 = NativeSupport.exceptionOccurred();
            // goto LABEL_149;
            // goto LABEL_211;
            // goto LABEL_210;
            v65 = NativeSupport.raw(a1);
            // label LABEL_214:
            v241 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v65, Pl.class)) != 0) {
                    // label LABEL_216:
                    if (((int)(NativeSupport.raw(72890, v299))) == 0) {
                        v258 = Object.lookup();
                        return;
                        v260 = new Class[3];
                        v260[0] = MethodHandles.Lookup.class;
                        v260[1] = String.class;
                        v260[2] = MethodType.class;
                        v267 = MethodType.methodType();
                        return;
                        v258.findStatic();
                        return;
                        v272 = new Class[3];
                        v272[0] = Object.class;
                        v272[1] = Long.TYPE;
                        v272[2] = Long.TYPE;
                        v281 = MethodType.methodType();
                        v283 = new Object[3];
                        v283[0] = v258;
                        v283[1] = "v";
                        v283[2] = v281;
                        v299 = InternalUtil.invokeMethodHandle();
                        v299 = InternalUtil.spreadOf();
                        v289 = NewGlobalRef(v299);
                        v299 = sub_46EF4360ED20(a1, 72890, v289);
                    }
                    v243 = new Object[3];
                    v243[0] = v65;
                    v248 = Long.valueOf();
                    v243[1] = v248;
                    v249 = Long.valueOf();
                    v243[2] = v249;
                    v253 = InternalUtil.invokeSpread();
                    if (v253 != 0) {
                        v254 = env;
                        // label LABEL_260:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_228:
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v254 = env;
            // goto LABEL_260;
        }
        // label LABEL_213:
        v65 = NativeSupport.exceptionOccurred();
        // goto LABEL_214;
    }

    // native EA: 0x46ef3d5266a0  ((ILa/yH;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    protected CompletableFuture o(int arg0, yH arg1) {
            long v11;
            long v15;
            long v20;
            long v24;
            long v40;
            long v42;
            long v43;
            long v45;
            long v50;
            long v53;
            long v60;
            long v66;
            long v68;
            long v72;
            long v78;
            long v79;
            long v85;
            long v86;
            long v88;
            long v90;

        if (self.i == 0) {
            // label LABEL_22:
            return null;
        }
        v88 = self.i.K(arg0, arg1);
        if (((int)(NativeSupport.raw(72885, v86))) == 0) {
            v20 = Object.lookup();
            v24 = new Class[1];
            v24[0] = Object.class;
            v90 = MethodType.methodType();
            v85 = new Class[1];
            v40 = env;
            NativeSupport.raw(a1, v85, 0);
            v79 = (int)(((int)(v85 >>> 32)) >>> 32);
            v42 = MethodType.methodType();
            v79 = 5;
            v43 = MethodHandleNatives.linkMethodHandleConstant();
            v45 = new Class[1];
            v45[0] = O5.class;
            v85 = MethodType.methodType();
            v50 = new Class[6];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v50[3] = MethodType.class;
            v50[4] = MethodHandle.class;
            v50[5] = MethodType.class;
            v60 = MethodType.methodType();
            v20.findStatic();
            return null;
            v66 = new Class[1];
            v66[0] = Nu.class;
            v68 = MethodType.methodType();
            v72 = new Object[6];
            v72[0] = v20;
            v72[1] = "apply";
            v72[2] = v68;
            v72[3] = v90;
            v72[4] = v43;
            v72[5] = v85;
            v86 = InternalUtil.invokeMethodHandle();
            v86 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(a1, 72885, v78);
        }
        v11 = new Object[1];
        v11[0] = self;
        v15 = InternalUtil.invokeSpread();
        if (v88 != 0) {
            v88 = v88.thenApply(v15);
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3d527490  ((La/O5;)La/L6;)
    // lift confidence: high
    private L6 lambda$documentCall$0(O5 arg0) {
            return null;
    }

    // native EA: 0x46ef3d527620  ((Ljava/util/function/Consumer;La/O5;)V)
    // lift confidence: high
    private void lambda$onChanged$0(Consumer arg0, O5 arg1) {
        if (arg0 != 0) {
            arg0.accept(CO.M(arg1, self.Y));
        }
    }

    // native EA: 0x46ef3d527880  ((La/O5;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$list$0(O5 arg0) {
        return null;
    }

    // native EA: 0x46ef3d527890  ((Ljava/util/function/Supplier;Ljava/lang/String;)La/K8;)
    // lift confidence: medium
    private static K8 lambda$new$0(Supplier arg0, String arg1) {
            long v8;

        if (arg0 == 0) {
            // goto LABEL_18;
        }
        v8 = arg0.get();
        if ((v8 instanceof K8) == 0) {
            // label LABEL_19:
            return null;
        }
        if ((e0.i(arg1)) == 0) {
            // label LABEL_18:
            // goto LABEL_19;
        }
        if (v8 != 0) {
            v8.f(e0.i(arg1).e());
            return null;
        }
        // goto LABEL_18;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d527b90  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d527ba0  ((JJ)I)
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
        if (Nu.class == 0) {
            // goto LABEL_138;
        }
        if (Nu.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Nu.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Nu.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Nu.h[0] != 0) {
            // goto LABEL_7;
        }
        if (Nu.class == 0) {
            // goto LABEL_138;
        }
        if (Nu.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Nu.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Nu.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Nu.f[0] != 0) && ((Nu.f[0] instanceof String) != 0)) {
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
                    v62 = ((-45) + ((v5 >> 35) & 0x7F)) + ((((-45) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Nu.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Nu.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Nu.f[0].toCharArray();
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
                        if (Nu.class == 0) {
                            break;
                        }
                        if (Nu.h == 0) {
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
                        if (Nu.h == 0) {
                            // goto LABEL_135;
                        }
                        Nu.h[(int)v6] = v50;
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

    // native EA: 0x46ef3d528a60  (()V)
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
            Object[] v115 = new Object[4];
            Object[] v118 = new Object[4];
            Object[] v121 = new Object[3];
            Object[] v123 = new Object[4];
            Object[] v125 = new Object[5];
            Object[] v127 = new Object[5];
            Object[] v129 = new Object[8];
            Object[] v132 = new Object[8];
            Object[] v135 = new Object[4];
            Object[] v136 = new Object[6];
            Object[] v137 = new Object[13];

        if (((int)(NativeSupport.raw(72891, v95))) != 0) {
            if (Nu.f == 0) {
                // goto LABEL_68;
            }
        } else {
            __rdtsc();
            v34 = NativeSupport.newString(&0x600660021002B);
            v95 = v34.intern();
            v36 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(env, 72891, v36);
            if (Nu.f == 0) {
                // goto LABEL_68;
            }
        }
        Nu.f[0] = v95;
        Nu.f[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(72892, v94))) != 0) {
            if (Nu.h == 0) {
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
            v94 = sub_46EF4360ED20(env, 72892, v40);
            if (Nu.h == 0) {
                // goto LABEL_68;
            }
        }
        Nu.h[1] = v94;
        Nu.f[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(72893, v93))) != 0) {
            if (Nu.h != 0) {
                // goto LABEL_27;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            v93 = v41.intern();
            v43 = NewGlobalRef(v93);
            v93 = sub_46EF4360ED20(env, 72893, v43);
            if (Nu.h != 0) {
                // label LABEL_27:
                Nu.h[2] = v93;
                if (((int)(NativeSupport.raw(72894, v92))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x7C005B0051001D);
                    v92 = v44.intern();
                    v46 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 72894, v46);
                }
                Nu.f[3] = v92;
                if (((int)(NativeSupport.raw(72895, v91))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x2D000B00560064);
                    v91 = v47.intern();
                    v49 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 72895, v49);
                }
                Nu.f[4] = v91;
                if (((int)(NativeSupport.raw(72896, v90))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x9004B0049000D);
                    v90 = v50.intern();
                    v52 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 72896, v52);
                }
                Nu.f[5] = v90;
                if (((int)(NativeSupport.raw(72897, v89))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v89 = v53.intern();
                    v55 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 72897, v55);
                }
                Nu.f[6] = v89;
                if (((int)(NativeSupport.raw(72898, v88))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v88 = v56.intern();
                    v58 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 72898, v58);
                }
                Nu.f[7] = v88;
                if (((int)(NativeSupport.raw(72899, v87))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v87 = v59.intern();
                    v61 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 72899, v61);
                }
                Nu.f[8] = v87;
                if (((int)(NativeSupport.raw(72900, v86))) != 0) {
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
                    v86 = sub_46EF4360ED20(env, 72900, v64);
                }
                Nu.f[9] = v86;
                if (((int)(NativeSupport.raw(72901, v85))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v85 = v65.intern();
                    v67 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 72901, v67);
                }
                Nu.f[10] = v85;
                if (((int)(NativeSupport.raw(72902, v84))) != 0) {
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
                    v68 = NativeSupport.newString(stack);
                    v84 = v68.intern();
                    v70 = NewGlobalRef(v84);
                    v84 = sub_46EF4360ED20(env, 72902, v70);
                }
                Nu.f[11] = v84;
                if (((int)(NativeSupport.raw(72903, v83))) != 0) {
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
                    v71 = NativeSupport.newString(stack);
                    v83 = v71.intern();
                    v73 = NewGlobalRef(v83);
                    v83 = sub_46EF4360ED20(env, 72903, v73);
                }
                Nu.f[12] = v83;
                if (((int)(NativeSupport.raw(72904, v82))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v74 = NativeSupport.newString(stack);
                    v82 = v74.intern();
                    v76 = NewGlobalRef(v82);
                    v82 = sub_46EF4360ED20(env, 72904, v76);
                }
                Nu.f[13] = v82;
                if (((int)(NativeSupport.raw(72905, v81))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(stack);
                    v81 = v77.intern();
                    v79 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 72905, v79);
                }
                Nu.f[14] = v81;
                return;
            }
        }
        // label LABEL_68:
    }

    // native EA: 0x46ef3d52a4c0  ((JJ)Ljava/lang/Class;)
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

        v53 = Nu.a(arg0);
        v54 = v53;
        if (Nu.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Nu.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Nu.f[0] == 0) || (v15 = Nu.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Nu.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Nu.class == 0) {
            // goto LABEL_41;
        }
        if (Nu.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Nu.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Nu.class, Nu.h);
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
        if (Nu.class == 0) {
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
        if (Nu.class == 0) {
            // goto LABEL_41;
        }
        if (Nu.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Nu.class, Nu.f);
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

    // native EA: 0x46ef3d52aca0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d52b120  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Nu.class == 0) {
            // goto LABEL_4;
        }
        if (Nu.a == 0) {
            // goto LABEL_4;
        }
        v30 = Nu.a(arg0);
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
                if (Nu.class == 0) {
                    // goto LABEL_4;
                }
                if (Nu.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Nu.b(v30);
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

    // native EA: 0x46ef3d52b500  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Nu.class == 0) {
            // goto LABEL_4;
        }
        if (Nu.a == 0) {
            // goto LABEL_4;
        }
        v150 = Nu.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nu.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Nu.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Nu.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Nu.f[0] != 0) {
            v16 = Nu.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Nu.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Nu.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Nu.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Nu.h[0] != 0) {
                        v150 = Nu.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Nu.h[0] != 0) {
                            v150 = Nu.h[0].substring(v151);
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
                            if (Nu.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Nu.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Nu.b(v150);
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
                            if (Nu.h[0] != 0) {
                                v150 = Nu.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Nu.h[0] != 0) {
                                    v150 = Nu.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Nu.h[0] != 0) {
                                        v150 = Nu.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Nu.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Nu.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Nu.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Nu.f == 0) {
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
                                                if (Nu.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Nu.f[(int)v151] = v124;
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
                                                        if (Nu.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Nu.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Nu.b(v150);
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
                                            if (Nu.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Nu.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(72906, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 72906, v94);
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
                                                if (((int)(NativeSupport.raw(72907, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 72907, v148);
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
                                            if (Nu.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Nu.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Nu.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Nu.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Nu.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Nu.b(&0x22FEEDDA0A058);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Nu.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Nu.class == 0) {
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
        v108 = Nu.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Nu.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Nu.f[0].getKey();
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

    // native EA: 0x46ef3d52d4e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d52dc60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Nu.class == 0) {
            // goto LABEL_4;
        }
        if (Nu.a == 0) {
            // goto LABEL_4;
        }
        v37 = Nu.a(arg0);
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
                if (Nu.class == 0) {
                    // goto LABEL_4;
                }
                if (Nu.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Nu.b(v37);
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

    // native EA: 0x46ef3d52e0c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Nu.class == 0) {
            // goto LABEL_4;
        }
        if (Nu.a == 0) {
            // goto LABEL_4;
        }
        v315 = Nu.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nu.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Nu.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Nu.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Nu.f[0] == 0) || (v16 = Nu.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Nu.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Nu.f[0] != 0) {
                v315 = Nu.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (Nu.class == 0) {
            // goto LABEL_4;
        }
        if (Nu.b == 0) {
            // goto LABEL_4;
        }
        v315 = Nu.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (Nu.class == 0) {
                    // goto LABEL_4;
                }
                if (Nu.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Nu.b(v315);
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
        if (Nu.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Nu.a == 0) {
                // goto LABEL_4;
            }
            v315 = Nu.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(72908, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 72908, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Nu.b(&0x22FEEDDA0A058);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (Nu.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Nu.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Nu.b(v315);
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
                        if (Nu.f == 0) {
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
                        if (Nu.f == 0) {
                            // goto LABEL_289;
                        }
                        Nu.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(72909, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 72909, v172);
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
                        if (((int)(NativeSupport.raw(72910, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 72910, v197);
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
                        if (Nu.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Nu.f[0].getName();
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
                        if (Nu.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Nu.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(72911, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 72911, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (Nu.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Nu.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Nu.b(&0x22FEEDDA0A058);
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
            if (Nu.class == 0) {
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

    // native EA: 0x46ef3d5315e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
            if ((((int)v138) != 84) && (((int)v138) != 164)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 248) || (((int)v138) == 220)) {
            // label LABEL_11:
            if (Nu.class == 0) {
                // goto LABEL_22;
            }
            if (Nu.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Nu.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Nu.class, Nu.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Nu.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Nu.class, Nu.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Nu.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Nu.class, Nu.a, arg4);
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
                        case 84:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 248:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 164:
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
        if (Nu.class == 0) {
            // goto LABEL_22;
        }
        if (Nu.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Nu.class, Nu.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Nu.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Nu.class, Nu.f);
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
        if (Nu.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Nu.class, Nu.a, arg4);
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
                                if (v138 == 118) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 231) {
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
        if (((int)(NativeSupport.raw(72915, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 72915, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(72916, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 72916, v110);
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
        if (((int)(NativeSupport.raw(72917, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 72917, v113);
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

    // native EA: 0x46ef3d533400  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Nu.a(arg0);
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

    // native EA: 0x46ef3d533ab0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Nu.class == 0) {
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
        if (Nu.class == 0) {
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
        if (((int)(NativeSupport.raw(72912, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 72912, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(72913, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 72913, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(72914, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 72914, v79);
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
            super.<init>(v86, Nu.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d534c60  (()V)
    // lift confidence: low
    private static void _8713391ccc2860adaa5b59c92ab75686() {
            long v14;
            long v23;
            long v28;
            long v32;
            long v34;
            int v38;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            int v51;
            long v58;
            long v63;
            long v65;
            long v73;
            long v74;
            long v76;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            int v97;
            int v104;
            int v109;
            int v111;
            int v113;
            long v115;
            int v116;
            long v118;
            int v119;
            long v121;
            int v122;
            long v124;
            int v125;
            int v127;
            int v131;
            long v132;
            int v133;
            long v134;
            int v135;
            long v136;
            int v137;
            long v138;
            int v139;
            long v140;
            int v141;
            long v142;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v153;
            long v157;
            long v159;
            long v162;
            long v163;
            long v165;
            long v168;
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            int v184;
            int v186;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v266;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            int v303;
            Object[] v304 = new Object[2];
            Object[] v306 = new Object[2];
            Object[] v308 = new Object[4];
            Object[] v310 = new Object[4];
            Object[] v311 = new Object[39];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v248 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v248 == 0) {
            // goto LABEL_272;
        }
        v248 = v248.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Tv == 0) {
            // goto LABEL_4;
        }
        v248 = odd.Tv(v248);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nu.class == 0) {
            // goto LABEL_4;
        }
        if (Nu.a == 0) {
            // goto LABEL_4;
        }
        Nu.a = v248;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Nu.a ^ 0x5526F843D1AE;
        v248 = (int)(((Nu.a ^ 0x5526F843D1AE) >> 32) >>> 32);
        v248 = 15;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v248 = new Object[(int)v248];
        if (v248 == 0) {
            // goto LABEL_4;
        }
        if (Nu.f == 0) {
            // goto LABEL_4;
        }
        Nu.f = v248;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v248 = 15;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v248 = new String[(int)v248];
        if (v248 == 0) {
            // goto LABEL_4;
        }
        if (Nu.h == 0) {
            // goto LABEL_4;
        }
        Nu.h = v248;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nu.a == 0) {
            // goto LABEL_4;
        }
        Nu.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(72918, v273))) != 0) {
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
            v273 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v273);
            v23 = sub_46EF4360ED20(env, 72918, v43);
        }
        v248 = Cipher.getInstance(v23);
        v249 = (int)(((int)(v248 >>> 32)) >>> 32);
        v249 = 2;
        if (((int)(NativeSupport.raw(72919, v272))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v272 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v272);
            v28 = sub_46EF4360ED20(env, 72919, v46);
        }
        v250.m256i_i64[0] = v28;
        v250.m256i_i64[0] = SecretKeyFactory.getInstance(v250);
        v250.m256i_i32[2] = 8;
        v32 = new byte[8];
        v250.m256i_i64[1] = v32;
        if (v32 != 0) {
            v250.m256i_i64[2] = v32;
            v250.m256i_i32[6] = 0;
            v252 = 56;
            v34 = HIBYTE(Nu.a);
            v251 = (int)(((int)(v34 >>> 32)) >>> 32);
            v251 = (byte)v34;
            if ((v250.m256i_i32[6] >= v32.length) || (v250.m256i_i32[6] < 0)) {
                // label LABEL_275:
                // label LABEL_273:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v32, v250.m256i_u32[6], 1, v251);
            do {
                v250.m256i_i64[2] = v250.m256i_i64[1];
                v250.m256i_i32[6] = 1;
                v252 = 56;
                v251 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v250.m256i_i64[1] == 0) {
                    // goto LABEL_272;
                }
                v51 = v250.m256i_i64[1].length;
                if ((v250.m256i_i32[6] >= v51) || (v250.m256i_i32[6] < 0)) {
                    // goto LABEL_275;
                }
                NativeSupport.setByteArrayRegion(v250.m256i_i64[1], v250.m256i_u32[6], 1, v251);
                if (0 < 0xFF) {
                    v48 = 0 + 1;
                } else {
                    v303 = *v250.m256i_i8;
                    *v250.m256i_i8 = v303;
                }
                v250.m256i_i32[4] = ++v38;
                v250.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v250.m256i_i64[2] = new DESKeySpec();
            if (v250.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v250.m256i_u64[2]) = *(v250.m256i_u64[1]);
            v250.m256i_i64[1] = v250.m256i_i64[3];
            v250.m256i_i64[2] = v250.m256i_i64[3];
            v250.m256i_i64[3] = v250.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v250.m256i_i64[2] == 0) {
                // goto LABEL_272;
            }
            super.<init>(v250.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v250.m256i_i64[0] == 0) {
                // goto LABEL_272;
            }
            v250.m256i_i64[0] = v250.m256i_i64[0].generateSecret(v250.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v58 = new IvParameterSpec();
            v250.m256i_i64[1] = v58;
            if (v58 == 0) {
                // goto LABEL_4;
            }
            v250.m256i_i64[2] = v58;
            v250.m256i_i32[6] = 8;
            v250.m256i_i64[3] = new byte[8];
            if (v250.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v250.m256i_i64[2] == 0) {
                // goto LABEL_272;
            }
            super.<init>(v250.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v248 == 0) {
                // label LABEL_272:
                // goto LABEL_273;
            }
            v248.init(v249);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v248 = 17;
            v63 = new long[17];
            if (v63 == 0) {
                // goto LABEL_4;
            }
            v248 = 0;
            if (((int)(NativeSupport.raw(72921, v271))) != 0) {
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
                v187 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v271 = v187.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v189 = NewGlobalRef(v271);
                v65 = sub_46EF4360ED20(env, 72921, v189);
            }
            v248 = sub_46EF4360F510(env, v65);
            v249 = 0;
            v250.m256i_i32[0] = 8;
            // label LABEL_83:
            if (v65 == 0) {
                // goto LABEL_272;
            }
            v248 = v65.substring(v249);
            if (((int)(NativeSupport.raw(72925, v270))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v74 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v270 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v270);
                v73 = sub_46EF4360ED20(env, 72925, v76);
            }
            if (v248 != 0) {
                v248 = v248.getBytes(v73);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v249 = 0;
                v250.m256i_i64[0] = v248;
                v250.m256i_i32[2] = 0;
                if (v248 != 0) {
                    if ((v250.m256i_i32[2] < v248.length) && (v250.m256i_i32[2] >= 0)) {
                        v80 = GetPrimitiveArrayCritical(v248, 0);
                        v250.m256i_i32[0] = *(v80 + v250.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v248, v80, 2);
                        v250.m256i_i64[0] = ((long)v250.m256i_u32[0]) << 56;
                        v250.m256i_i64[1] = v248;
                        v250.m256i_i32[4] = 1;
                        if ((v250.m256i_i32[4] < v248.length) && (v250.m256i_i32[4] >= 0)) {
                            v82 = GetPrimitiveArrayCritical(v248, 0);
                            v250.m256i_i32[2] = *(v82 + v250.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v248, v82, 2);
                            v250.m256i_i64[2] = 2;
                            v250.m256i_i64[0] = ((long)v250.m256i_u8[8]) << 48;
                            v250.m256i_i64[1] = v248;
                            if ((v250.m256i_i32[4] < v248.length) && (v250.m256i_i32[4] >= 0)) {
                                v84 = GetPrimitiveArrayCritical(v248, 0);
                                v250.m256i_i32[2] = *(v84 + v250.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v248, v84, 2);
                                v250.m256i_i64[2] = 3;
                                v250.m256i_i64[0] = ((long)v250.m256i_u8[8]) << 40;
                                v250.m256i_i64[1] = v248;
                                if ((v250.m256i_i32[4] < v248.length) && (v250.m256i_i32[4] >= 0)) {
                                    v86 = GetPrimitiveArrayCritical(v248, 0);
                                    v250.m256i_i32[2] = *(v86 + v250.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v248, v86, 2);
                                    v250.m256i_i64[2] = 4;
                                    v250.m256i_i64[0] = ((long)v250.m256i_u8[8]) << 32;
                                    v250.m256i_i64[1] = v248;
                                    if ((v250.m256i_i32[4] < v248.length) && (v250.m256i_i32[4] >= 0)) {
                                        v88 = GetPrimitiveArrayCritical(v248, 0);
                                        v250.m256i_i32[2] = *(v88 + v250.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v248, v88, 2);
                                        v250.m256i_i64[2] = 5;
                                        v250.m256i_i64[0] = (int)(v250.m256i_i32[2] << 24);
                                        v250.m256i_i64[1] = v248;
                                        if ((v250.m256i_i32[4] < v248.length) && (v250.m256i_i32[4] >= 0)) {
                                            v90 = GetPrimitiveArrayCritical(v248, 0);
                                            v250.m256i_i32[2] = *(v90 + v250.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v248, v90, 2);
                                            v250.m256i_i64[2] = 6;
                                            v250.m256i_i64[0] = v250.m256i_u8[8] << 16;
                                            v250.m256i_i64[1] = v248;
                                            if ((v250.m256i_i32[4] < v248.length) && (v250.m256i_i32[4] >= 0)) {
                                                v92 = GetPrimitiveArrayCritical(v248, 0);
                                                v250.m256i_i32[2] = *(v92 + v250.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v248, v92, 2);
                                                v250.m256i_i64[2] = 7;
                                                v250.m256i_i64[0] = (int)(v250.m256i_i16[4] << 8);
                                                v250.m256i_i64[1] = v248;
                                                if ((v250.m256i_i32[4] < v248.length) && (v250.m256i_i32[4] >= 0)) {
                                                    v94 = GetPrimitiveArrayCritical(v248, 0);
                                                    v250.m256i_i32[2] = *(v94 + v250.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v248, v94, 2);
                                                    v250.m256i_i64[0] = v250.m256i_u8[8];
                                                    v250.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v250.m256i_u64[1]) = *v250.m256i_i8;
                                                    v250.m256i_i64[0] = v250.m256i_i64[2];
                                                    v250.m256i_i32[2] = 8;
                                                    v96 = new byte[8];
                                                    v250.m256i_i64[1] = v96;
                                                    if (v96 != 0) {
                                                        v97 = 0 + 1;
                                                        while (1) {
                                                            v266 = v248;
                                                            v250.m256i_i64[2] = v96;
                                                            v250.m256i_i32[6] = 0;
                                                            v252 = 56;
                                                            v251 = (int)(SHIBYTE(v250.m256i_i64[1]));
                                                            v109 = jni_558(env);
                                                            if (v250.m256i_i32[6] >= v109) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v96, v250.m256i_u32[6], 1, v251, String.class);
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v250.m256i_i32[6] = 1;
                                                            v252 = 48;
                                                            v251 = (int)(SBYTE6(v250.m256i_i64[1]));
                                                            v111 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v111) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v250.m256i_i64[1], v250.m256i_u32[6], 1, v251);
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v250.m256i_i32[6] = 2;
                                                            v252 = 40;
                                                            v251 = (int)(SBYTE5(v250.m256i_i64[1]));
                                                            v113 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v113) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v250.m256i_i64[1], v250.m256i_u32[6], 1, v251);
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v250.m256i_i32[6] = 3;
                                                            v252 = 32;
                                                            v115 = (int)(v250.m256i_i64[1] >>> 32);
                                                            v115 = SBYTE4(v250.m256i_i64[1]);
                                                            v116 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v116) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v250.m256i_i64[1], v250.m256i_u32[6], 1, v115);
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v250.m256i_i32[6] = 4;
                                                            v252 = 24;
                                                            v118 = v250.m256i_i64[1] >> 24;
                                                            v118 = SBYTE3(v250.m256i_i64[1]);
                                                            v119 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v119) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v250.m256i_i64[1], v250.m256i_u32[6], 1, v118);
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v250.m256i_i32[6] = 5;
                                                            v252 = 16;
                                                            v121 = v250.m256i_i64[1] >> 16;
                                                            v121 = SBYTE2(v250.m256i_i64[1]);
                                                            v122 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v122) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v250.m256i_i64[1], v250.m256i_u32[6], 1, v121);
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v250.m256i_i32[6] = 6;
                                                            v252 = 8;
                                                            v124 = v250.m256i_i64[1] >> 8;
                                                            v124 = SBYTE1(v250.m256i_i64[1]);
                                                            v125 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v125) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v250.m256i_i64[1], v250.m256i_u32[6], 1, v124);
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v250.m256i_i32[6] = 7;
                                                            v251 = (int)(((int)(v250.m256i_i64[1] >>> 32)) >>> 32);
                                                            v251 = (byte)v250.m256i_i64[1];
                                                            v127 = v250.m256i_i64[1].length;
                                                            if ((v250.m256i_i32[6] >= v127) || (v250.m256i_i32[6] < 0)) {
                                                                // goto LABEL_275;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v250.m256i_i64[1], v250.m256i_u32[6], 1, v251);
                                                            v250.m256i_i64[1] = v248;
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v250.m256i_i64[1] == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v250.m256i_i64[1] = v250.m256i_i64[1].doFinal(v250.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v250.m256i_i32[4] = 0;
                                                            if (v250.m256i_i64[1] == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v131 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[4] >= v131) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[4] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v132 = GetPrimitiveArrayCritical(v250.m256i_i64[1], 0);
                                                            v250.m256i_i32[2] = *(v132 + v250.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v250.m256i_i64[1], v132, 2);
                                                            v250.m256i_i64[1] = ((long)v250.m256i_u32[2]) << 56;
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v250.m256i_i32[6] = 1;
                                                            v133 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v133) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v134 = GetPrimitiveArrayCritical(v250.m256i_i64[1], 0);
                                                            v250.m256i_i32[4] = *(v134 + v250.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v250.m256i_i64[1], v134, 2);
                                                            v250.m256i_i64[3] = 2;
                                                            v250.m256i_i64[1] = ((long)v250.m256i_u8[16]) << 48;
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v135 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v135) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v136 = GetPrimitiveArrayCritical(v250.m256i_i64[1], 0);
                                                            v250.m256i_i32[4] = *(v136 + v250.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v250.m256i_i64[1], v136, 2);
                                                            v250.m256i_i64[3] = 3;
                                                            v250.m256i_i64[1] = ((long)v250.m256i_u8[16]) << 40;
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v137 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v137) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v138 = GetPrimitiveArrayCritical(v250.m256i_i64[1], 0);
                                                            v250.m256i_i32[4] = *(v138 + v250.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v250.m256i_i64[1], v138, 2);
                                                            v250.m256i_i64[3] = 4;
                                                            v250.m256i_i64[1] = ((long)v250.m256i_u8[16]) << 32;
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v139 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v139) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v140 = GetPrimitiveArrayCritical(v250.m256i_i64[1], 0);
                                                            v250.m256i_i32[4] = *(v140 + v250.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v250.m256i_i64[1], v140, 2);
                                                            v250.m256i_i64[3] = 5;
                                                            v250.m256i_i64[1] = (int)(v250.m256i_i32[4] << 24);
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v141 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v141) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v142 = GetPrimitiveArrayCritical(v250.m256i_i64[1], 0);
                                                            v250.m256i_i32[4] = *(v142 + v250.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v250.m256i_i64[1], v142, 2);
                                                            v250.m256i_i64[3] = 6;
                                                            v250.m256i_i64[1] = v250.m256i_u8[16] << 16;
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v143 = v250.m256i_i64[1].length;
                                                            if (v250.m256i_i32[6] >= v143) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[6] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v250.m256i_i64[1], 0);
                                                            v250.m256i_i32[4] = *(v144 + v250.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v250.m256i_i64[1], v144, 2);
                                                            v250.m256i_i64[3] = 7;
                                                            v250.m256i_i64[1] = (int)(v250.m256i_i16[8] << 8);
                                                            v250.m256i_i64[2] = v250.m256i_i64[1];
                                                            v145 = v250.m256i_i64[1].length;
                                                            if ((v250.m256i_i32[6] >= v145) || (v250.m256i_i32[6] < 0)) {
                                                                // goto LABEL_275;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v250.m256i_i64[1], 0);
                                                            v250.m256i_i32[4] = *(v146 + v250.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v250.m256i_i64[1], v146, 2);
                                                            v250.m256i_i64[3] = 255;
                                                            v250.m256i_i64[1] = v250.m256i_u8[16];
                                                            *(v250.m256i_u64[1]) = *v250.m256i_i8;
                                                            v250.m256i_i64[0] = v250.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v147 = 0 + 1;
                                                            }
                                                            if (v250.m256i_i32[2] != 0) {
                                                                if (v63 == 0) {
                                                                    // goto LABEL_272;
                                                                }
                                                                if ((((int)v249) >= v63.length) || (((int)v249) < 0)) {
                                                                    // goto LABEL_275;
                                                                }
                                                                SetLongArrayRegion(v63, (int)v249, 1, v250.m256i_i64[0], Cipher.class);
                                                                v248 = 8;
                                                                v249 = v266;
                                                                if (8 < ((int)v266)) {
                                                                    if (v147 == 255) {
                                                                    } else {
                                                                        v184 = v147 + 1;
                                                                    }
                                                                    v249 = 8;
                                                                    v186 = 8 + 8;
                                                                    v250.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_83;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(72928, v269))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v157 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v269 = v157.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v159 = NewGlobalRef(v269);
                                                                    v153 = sub_46EF4360ED20(env, 72928, v159);
                                                                }
                                                                v248 = sub_46EF4360F510(env, v153);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v248 == 0) {
                                                                    // goto LABEL_272;
                                                                }
                                                                if ((((int)v153) >= v248.length) || (((int)v153) < 0)) {
                                                                    // goto LABEL_275;
                                                                }
                                                                SetLongArrayRegion(v63, (int)v153, 1, v250.m256i_i64[0], String.class);
                                                                v248 = 8;
                                                                v249 = v266;
                                                                if (8 >= ((int)v266)) {
                                                                    if (mb.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v191 = new mb();
                                                                    if (v191 == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v250.m256i_i64[0] = v63;
                                                                    v250.m256i_i32[2] = 7;
                                                                    if (v63 == 0) {
                                                                        // goto LABEL_272;
                                                                    }
                                                                    if (v250.m256i_i32[2] >= v63.length) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    if (v250.m256i_i32[2] < 0) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    v193 = GetPrimitiveArrayCritical(v63, 0);
                                                                    v250.m256i_i64[0] = *(v193 + (8 * v250.m256i_i32[2]));
                                                                    ReleasePrimitiveArrayCritical(v63, v193, 2);
                                                                    v250.m256i_i64[1] = v63;
                                                                    v250.m256i_i32[4] = 15;
                                                                    if (v250.m256i_i32[4] >= v63.length) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    if (v250.m256i_i32[4] < 0) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    v195 = GetPrimitiveArrayCritical(v63, 0);
                                                                    v250.m256i_i64[1] = *(v195 + (8 * v250.m256i_i32[4]));
                                                                    ReleasePrimitiveArrayCritical(v63, v195, 2);
                                                                    v250.m256i_i64[2] = v63;
                                                                    v250.m256i_i32[6] = 4;
                                                                    if (v250.m256i_i32[6] >= v63.length) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    if (v250.m256i_i32[6] < 0) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    v197 = GetPrimitiveArrayCritical(v63, 0);
                                                                    v250.m256i_i64[2] = *(v197 + (8 * v250.m256i_i32[6]));
                                                                    ReleasePrimitiveArrayCritical(v63, v197, 2);
                                                                    v250.m256i_i64[3] = v63;
                                                                    v251 = 1;
                                                                    if (((int)v251) >= v63.length) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    if (((int)v251) < 0) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    v199 = GetPrimitiveArrayCritical(v63, 0);
                                                                    v250.m256i_i64[3] = *(v199 + (8 * ((int)v251)));
                                                                    ReleasePrimitiveArrayCritical(v63, v199, 2);
                                                                    v252 = 12;
                                                                    if ((((int)v252) >= v63.length) || (((int)v252) < 0)) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    v201 = GetPrimitiveArrayCritical(v63, 0);
                                                                    v251 = *(v201 + (8 * ((int)v252)));
                                                                    ReleasePrimitiveArrayCritical(v63, v201, 2);
                                                                    v252 = 5;
                                                                    if (mb.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self. >= init>) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (v191 == 0) {
                                                                        // goto LABEL_272;
                                                                    }
                                                                    super.<init>(v250);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Nu.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Nu.g == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    Nu.g = v191;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (mb.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v210 = new mb();
                                                                    if (v210 == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v250.m256i_i64[0] = v63;
                                                                    v250.m256i_i32[2] = 10;
                                                                    if (v250.m256i_i32[2] >= v63.length) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    if (v250.m256i_i32[2] < 0) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    v212 = GetPrimitiveArrayCritical(v63, 0);
                                                                    v250.m256i_i64[0] = *(v212 + (8 * v250.m256i_i32[2]));
                                                                    ReleasePrimitiveArrayCritical(v63, v212, 2);
                                                                    v250.m256i_i64[1] = v63;
                                                                    v250.m256i_i32[4] = 14;
                                                                    if (v250.m256i_i32[4] >= v63.length) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    if (v250.m256i_i32[4] < 0) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    v214 = GetPrimitiveArrayCritical(v63, 0);
                                                                    v250.m256i_i64[1] = *(v214 + (8 * v250.m256i_i32[4]));
                                                                    ReleasePrimitiveArrayCritical(v63, v214, 2);
                                                                    v250.m256i_i64[2] = v63;
                                                                    v250.m256i_i32[6] = 13;
                                                                    if (v250.m256i_i32[6] >= v63.length) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    if (v250.m256i_i32[6] < 0) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    v216 = GetPrimitiveArrayCritical(v63, 0);
                                                                    v250.m256i_i64[2] = *(v216 + (8 * v250.m256i_i32[6]));
                                                                    ReleasePrimitiveArrayCritical(v63, v216, 2);
                                                                    v250.m256i_i64[3] = v63;
                                                                    v251 = 9;
                                                                    if (((int)v251) >= v63.length) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    if (((int)v251) < 0) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    v218 = GetPrimitiveArrayCritical(v63, 0);
                                                                    v250.m256i_i64[3] = *(v218 + (8 * ((int)v251)));
                                                                    ReleasePrimitiveArrayCritical(v63, v218, 2);
                                                                    v252 = 8;
                                                                    if (((int)v252) >= v63.length) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    if (((int)v252) < 0) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    v220 = GetPrimitiveArrayCritical(v63, 0);
                                                                    v251 = *(v220 + (8 * ((int)v252)));
                                                                    ReleasePrimitiveArrayCritical(v63, v220, 2);
                                                                    if ((5 >= v63.length) || (5 < 0)) {
                                                                        // goto LABEL_275;
                                                                    }
                                                                    v222 = GetPrimitiveArrayCritical(v63, 0);
                                                                    v252 = *(v222 + (8 * 5));
                                                                    ReleasePrimitiveArrayCritical(v63, v222, 2);
                                                                    if (mb.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (v210 != 0) {
                                                                        super.<init>(v250);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Nu.K == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        Nu.K = v210;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (mb.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v227 = new mb();
                                                                        if (v227 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v250.m256i_i64[0] = v63;
                                                                        v250.m256i_i32[2] = 0;
                                                                        if (v250.m256i_i32[2] >= v63.length) {
                                                                            // goto LABEL_275;
                                                                        }
                                                                        if (v250.m256i_i32[2] < 0) {
                                                                            // goto LABEL_275;
                                                                        }
                                                                        v229 = GetPrimitiveArrayCritical(v63, 0);
                                                                        v250.m256i_i64[0] = *(v229 + (8 * v250.m256i_i32[2]));
                                                                        ReleasePrimitiveArrayCritical(v63, v229, 2);
                                                                        v250.m256i_i64[1] = v63;
                                                                        v250.m256i_i32[4] = 2;
                                                                        if (v250.m256i_i32[4] >= v63.length) {
                                                                            // goto LABEL_275;
                                                                        }
                                                                        if (v250.m256i_i32[4] < 0) {
                                                                            // goto LABEL_275;
                                                                        }
                                                                        v231 = GetPrimitiveArrayCritical(v63, 0);
                                                                        v250.m256i_i64[1] = *(v231 + (8 * v250.m256i_i32[4]));
                                                                        ReleasePrimitiveArrayCritical(v63, v231, 2);
                                                                        v250.m256i_i64[2] = v63;
                                                                        v250.m256i_i32[6] = 3;
                                                                        if (v250.m256i_i32[6] >= v63.length) {
                                                                            // goto LABEL_275;
                                                                        }
                                                                        if (v250.m256i_i32[6] < 0) {
                                                                            // goto LABEL_275;
                                                                        }
                                                                        v233 = GetPrimitiveArrayCritical(v63, 0);
                                                                        v250.m256i_i64[2] = *(v233 + (8 * v250.m256i_i32[6]));
                                                                        ReleasePrimitiveArrayCritical(v63, v233, 2);
                                                                        v250.m256i_i64[3] = v63;
                                                                        v251 = 6;
                                                                        if (((int)v251) >= v63.length) {
                                                                            // goto LABEL_275;
                                                                        }
                                                                        if (((int)v251) < 0) {
                                                                            // goto LABEL_275;
                                                                        }
                                                                        v235 = GetPrimitiveArrayCritical(v63, 0);
                                                                        v250.m256i_i64[3] = *(v235 + (8 * ((int)v251)));
                                                                        ReleasePrimitiveArrayCritical(v63, v235, 2);
                                                                        v252 = 11;
                                                                        if (((int)v252) >= v63.length) {
                                                                            // goto LABEL_275;
                                                                        }
                                                                        if (((int)v252) < 0) {
                                                                            // goto LABEL_275;
                                                                        }
                                                                        v237 = GetPrimitiveArrayCritical(v63, 0);
                                                                        v251 = *(v237 + (8 * ((int)v252)));
                                                                        ReleasePrimitiveArrayCritical(v63, v237, 2);
                                                                        if ((16 >= v63.length) || (16 < 0)) {
                                                                            // goto LABEL_275;
                                                                        }
                                                                        v239 = GetPrimitiveArrayCritical(v63, 0);
                                                                        v252 = *(v239 + (8 * 16));
                                                                        ReleasePrimitiveArrayCritical(v63, v239, 2);
                                                                        if (mb.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v227 != 0) {
                                                                            super.<init>(v250);
                                                                            Nu.D = v227;
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                    // goto LABEL_272;
                                                                }
                                                                if (v147 == 255) {
                                                                    // goto LABEL_174;
                                                                }
                                                                ++v147;
                                                            }
                                                            // label LABEL_174:
                                                            v266 = 0;
                                                            v249 = 8;
                                                            v104 = 8 + 8;
                                                            v250.m256i_i32[0] = v104;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v153 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v248 = v153.substring(v249);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(72929, v268))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v163 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v268 = v163.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v165 = NewGlobalRef(v268);
                                                                v162 = sub_46EF4360ED20(env, 72929, v165);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v248 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v248 = v248.getBytes(v162);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v249 = v97;
                                                            v250.m256i_i64[0] = v248;
                                                            v250.m256i_i32[2] = 0;
                                                            if (v248 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            if (v250.m256i_i32[2] >= v248.length) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[2] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v168 = GetPrimitiveArrayCritical(v248, 0);
                                                            v250.m256i_i32[0] = *(v168 + v250.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v248, v168, 2);
                                                            v250.m256i_i64[0] = ((long)v250.m256i_u32[0]) << 56;
                                                            v250.m256i_i64[1] = v248;
                                                            v250.m256i_i32[4] = 1;
                                                            if (v250.m256i_i32[4] >= v248.length) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[4] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v170 = GetPrimitiveArrayCritical(v248, 0);
                                                            v250.m256i_i32[2] = *(v170 + v250.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v248, v170, 2);
                                                            v250.m256i_i64[2] = 2;
                                                            v250.m256i_i64[0] = ((long)v250.m256i_u8[8]) << 48;
                                                            v250.m256i_i64[1] = v248;
                                                            if (v250.m256i_i32[4] >= v248.length) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[4] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v172 = GetPrimitiveArrayCritical(v248, 0);
                                                            v250.m256i_i32[2] = *(v172 + v250.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v248, v172, 2);
                                                            v250.m256i_i64[2] = 3;
                                                            v250.m256i_i64[0] = ((long)v250.m256i_u8[8]) << 40;
                                                            v250.m256i_i64[1] = v248;
                                                            if (v250.m256i_i32[4] >= v248.length) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[4] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v174 = GetPrimitiveArrayCritical(v248, 0);
                                                            v250.m256i_i32[2] = *(v174 + v250.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v248, v174, 2);
                                                            v250.m256i_i64[2] = 4;
                                                            v250.m256i_i64[0] = ((long)v250.m256i_u8[8]) << 32;
                                                            v250.m256i_i64[1] = v248;
                                                            if (v250.m256i_i32[4] >= v248.length) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[4] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v176 = GetPrimitiveArrayCritical(v248, 0);
                                                            v250.m256i_i32[2] = *(v176 + v250.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v248, v176, 2);
                                                            v250.m256i_i64[2] = 5;
                                                            v250.m256i_i64[0] = (int)(v250.m256i_i32[2] << 24);
                                                            v250.m256i_i64[1] = v248;
                                                            if (v250.m256i_i32[4] >= v248.length) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[4] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v178 = GetPrimitiveArrayCritical(v248, 0);
                                                            v250.m256i_i32[2] = *(v178 + v250.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v248, v178, 2);
                                                            v250.m256i_i64[2] = 6;
                                                            v250.m256i_i64[0] = v250.m256i_u8[8] << 16;
                                                            v250.m256i_i64[1] = v248;
                                                            if (v250.m256i_i32[4] >= v248.length) {
                                                                // goto LABEL_275;
                                                            }
                                                            if (v250.m256i_i32[4] < 0) {
                                                                // goto LABEL_275;
                                                            }
                                                            v180 = GetPrimitiveArrayCritical(v248, 0);
                                                            v250.m256i_i32[2] = *(v180 + v250.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v248, v180, 2);
                                                            v250.m256i_i64[2] = 7;
                                                            v250.m256i_i64[0] = (int)(v250.m256i_i16[4] << 8);
                                                            v250.m256i_i64[1] = v248;
                                                            if ((v250.m256i_i32[4] >= v248.length) || (v250.m256i_i32[4] < 0)) {
                                                                // goto LABEL_275;
                                                            }
                                                            v182 = GetPrimitiveArrayCritical(v248, 0);
                                                            v250.m256i_i32[2] = *(v182 + v250.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v248, v182, 2);
                                                            *v250.m256i_i8 = v250.m256i_u8[8] | ((int)v250.m256i_u64[0]);
                                                            *(v250.m256i_u64[1]) = *v250.m256i_i8;
                                                            v250.m256i_i64[0] = v250.m256i_i64[2];
                                                            v250.m256i_i32[2] = 8;
                                                            v250.m256i_i64[1] = new byte[8];
                                                            v97 = v97 + 1;
                                                            if (v250.m256i_i64[1] == 0) {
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
                    // goto LABEL_275;
                }
            }
            // goto LABEL_272;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
