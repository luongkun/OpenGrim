package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/jn
public class jn {

    private boolean O; // Z
    private boolean f; // Z
    private boolean s; // Z
    private boolean U; // Z
    private boolean V; // Z
    private boolean F; // Z
    private boolean D; // Z
    private boolean K; // Z
    private boolean B; // Z
    private boolean x; // Z
    private int I; // I
    private int h; // I
    private double G; // D
    private Ow X; // La/Ow;
    private double p; // D
    private double v; // D
    private int e; // I
    private double w; // D
    private int N; // I
    private dG q; // La/dG;
    private B3 A; // La/B3;
    private iX m; // La/iX;
    private nF n; // La/nF;
    private Predicate Q; // Ljava/util/function/Predicate;
    private static String[] l; // [Ljava/lang/String;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public jn(tL arg0) {
        // non-native constructor; body in original jar
    }

    public static tL B() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3b7c2920  (()La/tL;)
    // lift confidence: low
    public tL l() {
            long v10;
            long v11;

        v10 = new tL();
        if (v10 != 0) {
            v11 = jn.a ^ 0x2F43E97F104E;
            super.<init>(self, v11);
        }
            return v11 = jn.a ^ 0x2F43E97F104E;
    }

    public boolean i() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean E() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean F() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b7c2aa0  (()Z)
    // lift confidence: low
    public boolean L() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v22;
            long v24;
            long v31;
            long v36;
            long v42;
            long v45;
            long v47;
            long v53;
            long v55;
            byte v56;
            long v58;
            long v61;
            long v63;
            long v65;
            long v72;
            long v77;
            long v80;
            long v88;
            long v90;
            long v96;
            long v100;
            long v102;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v120;
            long v121;
            byte v125;
            long v127;
            long v129;
            long v132;
            long v136;
            long v138;
            long v143;
            long v144;
            long v149;
            long v151;
            long v155;
            long v156;
            long v170;
            long v171;
            long v210;
            long v212;
            long v218;
            long v224;
            long v229;
            long v230;

        if (((int)(NativeSupport.raw(32828, v229))) == 0) {
            v22 = Object.lookup();
            return false;
            v24 = new Class[3];
            v24[0] = MethodHandles.Lookup.class;
            v24[1] = String.class;
            v24[2] = MethodType.class;
            v31 = MethodType.methodType();
            v230 = v22.findStatic();
            return false;
            v36 = new Class[2];
            v42 = GetStaticObjectField(Long.class);
            v36[0] = v42;
            v36[1] = Long.TYPE;
            v45 = MethodType.methodType();
            v47 = new Object[3];
            v47[0] = v22;
            v47[1] = "g";
            v47[2] = v45;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v53 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(a1, 32828, v53);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 != 0) {
            // goto LABEL_16;
        }
        // goto LABEL_48;
        v55 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_48:
        v55 = env;
        v56 = NativeSupport.raw(a1, self, self.f);
        if (v56 == 0) {
            return false;
        }
        // label LABEL_16:
        // goto LABEL_17;
        v20 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_56;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_17:
        v20 = env;
        NativeSupport.raw(a1, self, self.U);
        return false;
        // goto LABEL_55;
        // label LABEL_56:
        v58 = NativeSupport.raw(a1);
        // label LABEL_57:
        v61 = env;
        if ((NativeSupport.raw(a1, v58, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(32831, v229))) != 0) {
                // goto LABEL_137;
            }
            v63 = Object.lookup();
            return false;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v72 = MethodType.methodType();
            return false;
            v63.findStatic();
            return false;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, Object.class);
            v77[1] = Long.TYPE;
            v77[2] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v63;
            v90[1] = "g";
            v90[2] = v88;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v229);
            // goto LABEL_179;
        }
        // goto LABEL_149;
        // label LABEL_148:
        NativeSupport.raw(a1);
        // goto LABEL_149;
        // label LABEL_55:
        v58 = NativeSupport.exceptionOccurred();
        // goto LABEL_57;
        // goto LABEL_90;
        // label LABEL_91:
        v100 = NativeSupport.raw(a1);
        // label LABEL_92:
        v102 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_149;
        }
        if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
            v121 = env;
            // label LABEL_108:
            v125 = NativeSupport.raw(a1, v100, Pl.class);
            // goto LABEL_135;
        }
        if (((int)(NativeSupport.raw(32829, v229))) != 0) {
            // goto LABEL_95;
        }
        if (Object.class == 0) {
            // goto LABEL_112;
        }
        if (lookup == 0) {
            // goto LABEL_112;
        }
        v127 = Object.lookup();
        // goto LABEL_112;
        v105 = env;
        if (Class.class == 0) {
            // goto LABEL_132;
        }
        v129 = NativeSupport.raw(a1, 3, Class.class, 0);
        v105 = env;
        // label LABEL_132:
        v120 = NativeSupport.raw(a1);
        // goto LABEL_133;
        NativeSupport.raw(a1, v129, 2, v132);
        if (methodType == 0) {
            // goto LABEL_112;
        }
        v136 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        // goto LABEL_112;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_112;
        }
        v138 = env;
        if (self.findStatic == 0) {
            v120 = NativeSupport.raw(a1);
            // goto LABEL_133;
        }
        v224 = NativeSupport.raw(a1, "a");
        v127.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (Pl.class == 0) {
            v170 = NativeSupport.exceptionOccurred();
            // label LABEL_147:
            v171 = env;
            // label LABEL_150:
            NativeSupport.raw(a1, v170);
            return false;
        }
        v143 = env;
        v144 = NativeSupport.raw(a1, 3, Class.class, 0, v224, v136);
        v143 = env;
        NativeSupport.raw(a1, v144, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_131;
        }
        v149 = env;
        if (Long.TYPE == 0) {
            v156 = NativeSupport.raw(a1);
            // goto LABEL_199;
        }
        v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v144[1] = v151;
        v144[2] = Long.TYPE;
        // label LABEL_131:
        // label LABEL_199:
        v121 = env;
        // goto LABEL_108;
        v143 = env;
        v212 = NativeSupport.raw(a1, 3, Object.class, 0, v144);
        v212[0] = v127;
        v212[1] = "g";
        v212[2] = v155;
        v229 = InternalUtil.invokeMethodHandle();
        v229 = InternalUtil.spreadOf();
        v218 = NewGlobalRef(v229);
        v229 = sub_46EF4360ED20(a1, 32829, v218);
        // label LABEL_95:
        v105 = env;
        v106 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
        v106[0] = v156;
        v112 = Long.valueOf();
        v106[1] = v112;
        v113 = Long.valueOf();
        v106[2] = v113;
        v117 = InternalUtil.invokeSpread();
        v119 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v117 != 0) {
                Throw(v117);
            } else {
                v210 = env;
                if (NullPointerException.class == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_133;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_112:
        v120 = NativeSupport.exceptionOccurred();
        // goto LABEL_133;
        // goto LABEL_132;
        // goto LABEL_131;
        v156 = NativeSupport.raw(a1);
        // goto LABEL_199;
        // label LABEL_90:
        v100 = NativeSupport.exceptionOccurred();
        // goto LABEL_92;
    }

    public boolean p() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean g() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean r() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b7c4fa0  (()Z)
    // lift confidence: high
    public boolean h() {
            return (self.K != 0);
    }

    public boolean f() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public boolean c() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public int Y() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public int p() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public double w() {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    public Ow E() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public double s() {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    public double G() {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    public int V() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public double k() {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    // native EA: 0x46ef3b7c50a0  (()I)
    // lift confidence: high
    public int Z() {
            return self.N;
    }

    public boolean F(int arg0, int arg1, int arg2, i9 arg3) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b7c51a0  ((IIILa/i9;)Z)
    // lift confidence: low
    public boolean q(int arg0, int arg1, int arg2, i9 arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v28;
            long v29;
            long v35;
            long v36;
            long v40;
            long v43;
            long v46;
            long v54;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v78;
            long v80;
            long v86;
            long v90;
            long v95;
            long v97;
            long v103;
            long v107;
            long v109;
            long v115;
            long v118;
            long v120;
            long v121;
            long v127;
            long v128;
            long v132;
            long v134;
            long v135;
            long v137;
            long v140;
            long v144;
            long v146;
            long v152;
            long v153;
            long v158;
            long v160;
            long v163;
            long v164;
            long v168;
            long v169;
            long v175;
            long v176;
            long v180;
            long v182;
            long v183;
            long v185;
            long v192;
            long v194;
            long v200;
            long v201;
            long v206;
            long v208;
            long v211;
            long v212;
            long v215;
            long v220;
            long v221;
            long v225;
            long v226;
            long v229;
            long v231;
            long v238;
            long v243;
            long v252;
            long v254;
            long v260;
            long v262;
            long v265;
            long v269;
            long v270;
            long v272;
            long v275;
            long v281;
            long v285;
            long v291;
            long v295;
            long v296;
            long v302;
            long v304;
            long v308;
            long v309;
            long v310;
            long v313;
            long v315;

        v13 = jn.a ^ 0x73CD97A9A1A4;
        if (((int)(NativeSupport.raw(32832, v313))) == 0) {
            v43 = Object.lookup();
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v54 = MethodType.methodType();
            v315 = v43.findStatic();
            return false;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v43;
            v69[1] = "g";
            v69[2] = v67;
            v313 = InternalUtil.invokeMethodHandle();
            v313 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v313);
            v313 = sub_46EF4360ED20(a1, 32832, v75);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(32833, v313))) != 0) {
            // label LABEL_16:
            v28 = env;
            v29 = NativeSupport.raw(a1, 3, Object.class, 0, v15);
            v29[0] = arg3;
            v35 = Long.valueOf();
            v29[1] = v35;
            v36 = Long.valueOf();
            v29[2] = v36;
            v40 = InternalUtil.invokeSpread();
            v308 = (int)(v40.booleanValue());
            if ((v25 != 0) || (((int)v308) != 0)) {
                return false;
            }
            // goto LABEL_230;
            v269 = env;
            if (NullPointerException.class == 0) {
                v270 = NativeSupport.raw(a1);
                // label LABEL_243:
                v272 = env;
                if ((NativeSupport.raw(a1, v270, Pl.class)) == 0) {
                    if ((v270 instanceof Pl) != 0) {
                        // goto LABEL_171;
                    }
                    // goto LABEL_185;
                }
                // goto LABEL_130;
                // label LABEL_278:
                NativeSupport.raw(a1);
                // goto LABEL_224;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_230:
            v309 = arg0;
            v310 = arg1;
            if (self.A != 0) {
                v308 = self.A.W(v309);
                return false;
            } else {
                v295 = env;
                if (NullPointerException.class == 0) {
                    v296 = NativeSupport.raw(a1);
                    // label LABEL_274:
                    v272 = env;
                    if ((NativeSupport.raw(a1, v296, Pl.class)) == 0) {
                        if ((v296 instanceof Pl) == 0) {
                            // goto LABEL_185;
                        }
                        // goto LABEL_171;
                    }
                    // label LABEL_130:
                    // goto LABEL_131;
                    // goto LABEL_278;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v296 = NativeSupport.exceptionOccurred();
            // goto LABEL_274;
            v270 = NativeSupport.exceptionOccurred();
            // goto LABEL_243;
            // goto LABEL_60;
            // goto LABEL_87;
        }
        // label LABEL_60:
        v78 = NativeSupport.exceptionOccurred();
        // goto LABEL_88;
        v28 = env;
        v80 = NativeSupport.raw(a1, 3, Class.class, 0);
        v28 = env;
        NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
        v28 = env;
        NativeSupport.raw(a1, v80, 1, String.class);
        v28 = env;
        NativeSupport.raw(a1, v80, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_60;
        }
        v86 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (jn.class == 0) {
            // goto LABEL_60;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_60;
        }
        v90 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "a");
            v77.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            if (Boolean.class == 0) {
                // goto LABEL_60;
            }
            v95 = env;
            v315 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_87;
            }
            v97 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v97, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_60;
            }
            v95 = env;
            v103 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v97[1] = v103;
            v97[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_60;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v28 = env;
            v109 = NativeSupport.raw(a1, 3, Object.class, 0, v97, v86);
            v109[0] = v77;
            v109[1] = "\u00d2";
            v109[2] = v107;
            v313 = InternalUtil.invokeMethodHandle();
            v313 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v313);
            v313 = sub_46EF4360ED20(a1, 32833, v115);
            // goto LABEL_16;
            // goto LABEL_60;
            // goto LABEL_87;
            v78 = NativeSupport.raw(a1);
        } else {
            v78 = NativeSupport.raw(a1);
        }
        // label LABEL_88:
        v118 = env;
        if (Pl.class == 0) {
            // goto LABEL_184;
        }
        if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
            // goto LABEL_185;
        }
        if (((int)(NativeSupport.raw(32834, v313))) != 0) {
            // label LABEL_91:
            v120 = env;
            v121 = NativeSupport.raw(a1, 3, Object.class, 0);
            v121[0] = v78;
            v127 = Long.valueOf();
            v121[1] = v127;
            v128 = Long.valueOf();
            v121[2] = v128;
            v132 = InternalUtil.invokeSpread();
            if (v132 != 0) {
                Throw();
            } else {
                v262 = env;
                if (NullPointerException.class == 0) {
                    v135 = NativeSupport.raw(a1);
                    // goto LABEL_128;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_107;
            // goto LABEL_127;
        }
        // label LABEL_107:
        v135 = NativeSupport.exceptionOccurred();
        // label LABEL_128:
        v118 = env;
        if (Pl.class == 0) {
            // goto LABEL_184;
        }
        if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
            // goto LABEL_185;
        }
        // goto LABEL_130;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_127;
        }
        v137 = NativeSupport.raw(a1, 3, Class.class, 0);
        v120 = env;
        // label LABEL_127:
        v135 = NativeSupport.raw(a1);
        // goto LABEL_128;
        NativeSupport.raw(a1, v137, 2, v140);
        if (methodType == 0) {
            // goto LABEL_107;
        }
        v144 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        // goto LABEL_107;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_107;
        }
        v146 = env;
        if (self.findStatic == 0) {
            v135 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        v302 = NativeSupport.raw(a1, "a");
        v134.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (Pl.class == 0) {
            // label LABEL_223:
            NativeSupport.exceptionOccurred();
            // label LABEL_224:
            // goto LABEL_185;
        }
        v152 = env;
        v153 = NativeSupport.raw(a1, 3, Class.class, 0, v302, v144);
        v152 = env;
        NativeSupport.raw(a1, v153, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        v158 = env;
        if (Long.TYPE == 0) {
            v164 = NativeSupport.raw(a1);
            // goto LABEL_258;
        }
        v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v153[1] = v160;
        v153[2] = Long.TYPE;
        // label LABEL_126:
        // label LABEL_258:
        if ((v164 instanceof Pl) == 0) {
            // goto LABEL_270;
        }
        // label LABEL_131:
        if (((int)(NativeSupport.raw(32835, v313))) != 0) {
            // goto LABEL_132;
        }
        if (Object.class == 0) {
            // goto LABEL_148;
        }
        if (lookup == 0) {
            // goto LABEL_148;
        }
        v182 = Object.lookup();
        // goto LABEL_148;
        v168 = env;
        if (Class.class == 0) {
            // goto LABEL_168;
        }
        v185 = NativeSupport.raw(a1, 3, Class.class, 0);
        v168 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_168;
        }
        NativeSupport.raw(a1, v185, 0, MethodHandles.Lookup.class);
        v168 = env;
        if (String.class == 0) {
            // goto LABEL_168;
        }
        NativeSupport.raw(a1, v185, 1, String.class);
        v168 = env;
        if (MethodType.class == 0) {
            // goto LABEL_168;
        }
        NativeSupport.raw(a1, v185, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_148;
        }
        v192 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        // goto LABEL_148;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_148;
        }
        v194 = env;
        if (self.findStatic == 0) {
            v183 = NativeSupport.raw(a1);
            // goto LABEL_169;
        }
        v304 = NativeSupport.raw(a1, "a");
        v182.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        v200 = env;
        v201 = NativeSupport.raw(a1, 3, Class.class, 0, v304, v192);
        v200 = env;
        NativeSupport.raw(a1, v201, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_167:
            v212 = NativeSupport.exceptionOccurred();
            // goto LABEL_268;
        }
        v206 = env;
        if (Long.TYPE == 0) {
            v212 = NativeSupport.raw(a1);
            // goto LABEL_268;
        }
        v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v201[1] = v208;
        v201[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_167;
        }
        v211 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v200 = env;
        v285 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
        v285[0] = v182;
        v285[1] = "g";
        v285[2] = v211;
        v313 = InternalUtil.invokeMethodHandle();
        v313 = InternalUtil.spreadOf();
        v291 = NewGlobalRef(v313);
        v313 = sub_46EF4360ED20(a1, 32835, v291);
        // label LABEL_132:
        v168 = env;
        v169 = NativeSupport.raw(a1, 3, Object.class, 0);
        v169[0] = v164;
        if (Long.class == 0) {
            // goto LABEL_148;
        }
        if (Long.class == 0) {
            // goto LABEL_148;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_148;
        }
        v175 = Long.valueOf();
        v169[1] = v175;
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        v176 = Long.valueOf();
        v169[2] = v176;
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_148;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_148;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_148;
        }
        v180 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        if (v180 != 0) {
            Throw();
            // label LABEL_148:
            v183 = NativeSupport.exceptionOccurred();
            // goto LABEL_169;
        }
        v265 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_148;
        v183 = NativeSupport.raw(a1);
        // label LABEL_169:
        v118 = env;
        if ((NativeSupport.raw(a1, v183, Pl.class)) != 0) {
            // label LABEL_171:
            // label LABEL_172:
            if (((int)(NativeSupport.raw(32836, v313))) == 0) {
                v229 = Object.lookup();
                return false;
                v231 = new Class[3];
                v231[0] = MethodHandles.Lookup.class;
                v231[1] = String.class;
                v231[2] = MethodType.class;
                v238 = MethodType.methodType();
                return false;
                v229.findStatic();
                return false;
                v243 = new Class[3];
                v243[0] = Object.class;
                v243[1] = Long.TYPE;
                v243[2] = Long.TYPE;
                v252 = MethodType.methodType();
                v254 = new Object[3];
                v254[0] = v229;
                v254[1] = "g";
                v254[2] = v252;
                v313 = InternalUtil.invokeMethodHandle();
                v313 = InternalUtil.spreadOf();
                v260 = NewGlobalRef(v313);
                v313 = sub_46EF4360ED20(a1, 32836, v260);
            }
            v215 = new Object[3];
            v215[0] = v183;
            v220 = Long.valueOf();
            v215[1] = v220;
            v221 = Long.valueOf();
            v215[2] = v221;
            v225 = InternalUtil.invokeSpread();
            if (v225 == 0) {
                return false;
            }
            v226 = env;
            // label LABEL_186:
            NativeSupport.raw(a1);
            return false;
        }
        // label LABEL_185:
        v226 = env;
        // goto LABEL_186;
        // label LABEL_184:
        NativeSupport.raw(a1);
        // goto LABEL_185;
        // label LABEL_168:
        v183 = NativeSupport.raw(a1);
        // goto LABEL_169;
        // goto LABEL_167;
        v212 = NativeSupport.raw(a1);
        // label LABEL_268:
        if ((v212 instanceof Pl) != 0) {
            // goto LABEL_172;
        }
        // label LABEL_270:
        v226 = env;
        // goto LABEL_186;
        // goto LABEL_223;
        v152 = env;
        v275 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
        v275[0] = v134;
        v275[1] = "g";
        v275[2] = v163;
        v313 = InternalUtil.invokeMethodHandle();
        v313 = InternalUtil.spreadOf();
        v281 = NewGlobalRef(v313);
        v313 = sub_46EF4360ED20(a1, 32834, v281);
        // goto LABEL_91;
        // goto LABEL_126;
        v164 = NativeSupport.raw(a1);
        // goto LABEL_258;
        // label LABEL_87:
        v78 = NativeSupport.raw(a1);
        // goto LABEL_88;
    }

    public boolean K(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b7c8510  ((III)Z)
    // lift confidence: high
    public boolean C(int arg0, int arg1, int arg2) {
        Object[] stack = new Object[256];
            long v15;

        if (self.n != 0) {
            v15 = self.n.H(arg0, stack[1], arg1);
        }
            return (v15 = self.n.H(arg0, stack[1], arg1) != 0);
    }

    // native EA: 0x46ef3b7c8700  ((La/Pg;)Z)
    // lift confidence: low
    public boolean d(Pg arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v29;
            long v37;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v61;
            long v62;
            long v68;
            long v69;
            long v73;
            long v76;
            long v77;
            long v80;
            long v82;
            long v84;
            long v91;
            long v96;
            long v105;
            long v107;
            long v113;
            long v117;
            long v118;
            long v120;
            long v126;
            long v130;
            long v135;
            long v137;
            long v142;
            long v146;
            long v148;
            long v154;
            long v157;
            long v160;
            long v161;
            long v167;
            long v168;
            long v172;
            long v174;
            long v175;
            long v177;
            long v180;
            long v184;
            long v186;
            long v191;
            long v192;
            long v197;
            long v199;
            long v202;
            long v203;
            long v206;
            long v211;
            long v212;
            long v216;
            long v217;
            long v220;
            long v222;
            long v229;
            long v234;
            long v243;
            long v245;
            long v254;
            long v256;
            long v262;
            long v269;
            long v273;
            long v276;
            long v278;

        v9 = jn.a ^ 0x735FD8B66DC6;
        if (((int)(NativeSupport.raw(32837, v276))) == 0) {
            v26 = Object.lookup();
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v37 = MethodType.methodType();
            v278 = v26.findStatic();
            return false;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v26;
            v53[1] = "g";
            v53[2] = v51;
            v276 = InternalUtil.invokeMethodHandle();
            v276 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v276);
            v276 = sub_46EF4360ED20(a1, 32837, v59);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            if (self == 0) {
                // label LABEL_67:
                v76 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_225;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_69:
                    v77 = NativeSupport.exceptionOccurred();
                    // goto LABEL_70;
                }
            }
            // label LABEL_17:
            if (jn.class == 0) {
                // goto LABEL_69;
            }
            if (self.Q == 0) {
                // goto LABEL_69;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (Predicate.class == 0) {
                // goto LABEL_69;
            }
            if (self.test == 0) {
                // goto LABEL_69;
            }
            if (self.Q != 0) {
                v273 = self.Q.test(arg0);
                return false;
                // goto LABEL_69;
            }
            v76 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_69;
            // label LABEL_225:
            v77 = NativeSupport.raw(a1);
            // label LABEL_70:
            v80 = env;
            if ((NativeSupport.raw(a1, v77, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(32841, v276))) != 0) {
                    // goto LABEL_180;
                }
                v82 = Object.lookup();
                return false;
                v84 = new Class[3];
                v84[0] = MethodHandles.Lookup.class;
                v84[1] = String.class;
                v84[2] = MethodType.class;
                v91 = MethodType.methodType();
                return false;
                v82.findStatic();
                return false;
                v96 = new Class[3];
                v96[0] = Object.class;
                v96[1] = Long.TYPE;
                v96[2] = Long.TYPE;
                v105 = MethodType.methodType();
                v107 = new Object[3];
                v107[0] = v82;
                v107[1] = "g";
                v107[2] = v105;
                v276 = InternalUtil.invokeMethodHandle();
                v276 = InternalUtil.spreadOf();
                v113 = NewGlobalRef(v276);
                // goto LABEL_222;
            }
            // label LABEL_192:
            v217 = env;
            // goto LABEL_193;
            // label LABEL_191:
            NativeSupport.raw(a1);
            // goto LABEL_192;
        }
        if (((int)(NativeSupport.raw(32838, v276))) != 0) {
            // label LABEL_52:
            v61 = env;
            v62 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
            v62[0] = v77;
            v68 = Long.valueOf();
            v62[1] = v68;
            v69 = Long.valueOf();
            v62[2] = v69;
            v73 = InternalUtil.invokeSpread();
            v273 = (int)(v73.booleanValue());
            if (((int)v273) == 0) {
                return false;
            }
            // goto LABEL_17;
            // goto LABEL_67;
            // goto LABEL_104;
            // goto LABEL_131;
        }
        // label LABEL_104:
        v118 = NativeSupport.exceptionOccurred();
        // goto LABEL_132;
        v61 = env;
        v120 = NativeSupport.raw(a1, 3, Class.class, 0);
        v61 = env;
        NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
        v61 = env;
        NativeSupport.raw(a1, v120, 1, String.class);
        v61 = env;
        NativeSupport.raw(a1, v120, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_104;
        }
        v126 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (jn.class == 0) {
            // goto LABEL_104;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_104;
        }
        v130 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "a");
            v117.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (Boolean.class == 0) {
                // goto LABEL_104;
            }
            v135 = env;
            v278 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v61 = env;
            if (Class.class == 0) {
                // goto LABEL_131;
            }
            v137 = NativeSupport.raw(a1, 3, Class.class, 0);
            v61 = env;
            if (Object.class == 0) {
                // goto LABEL_131;
            }
            NativeSupport.raw(a1, v137, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_104;
            }
            v135 = env;
            v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v137[1] = v142;
            v137[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_104;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            v61 = env;
            v148 = NativeSupport.raw(a1, 3, Object.class, 0, v137, v126);
            v148[0] = v117;
            v148[1] = "\u00d2";
            v148[2] = v146;
            v276 = InternalUtil.invokeMethodHandle();
            v276 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v276);
            v276 = sub_46EF4360ED20(a1, 32838, v154);
            // goto LABEL_52;
            // goto LABEL_104;
            // goto LABEL_131;
            v118 = NativeSupport.raw(a1);
        } else {
            v118 = NativeSupport.raw(a1);
        }
        // label LABEL_132:
        v157 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                if ((v118 instanceof Pl) == 0) {
                    // goto LABEL_192;
                }
                // label LABEL_178:
                // label LABEL_179:
                if (((int)(NativeSupport.raw(32840, v276))) == 0) {
                    v220 = Object.lookup();
                    return false;
                    v222 = new Class[3];
                    v222[0] = MethodHandles.Lookup.class;
                    v222[1] = String.class;
                    v222[2] = MethodType.class;
                    v229 = MethodType.methodType();
                    return false;
                    v220.findStatic();
                    return false;
                    v234 = new Class[3];
                    v234[0] = Object.class;
                    v234[1] = Long.TYPE;
                    v234[2] = Long.TYPE;
                    v243 = MethodType.methodType();
                    v245 = new Object[3];
                    v245[0] = v220;
                    v245[1] = "g";
                    v245[2] = v243;
                    v276 = InternalUtil.invokeMethodHandle();
                    v276 = InternalUtil.spreadOf();
                    v113 = NewGlobalRef(v276);
                    // label LABEL_222:
                    v276 = sub_46EF4360ED20(a1, 32840, v113);
                }
                // label LABEL_180:
                v206 = new Object[3];
                v206[0] = v118;
                v211 = Long.valueOf();
                v206[1] = v211;
                v212 = Long.valueOf();
                v206[2] = v212;
                v216 = InternalUtil.invokeSpread();
                if (v216 == 0) {
                    return false;
                }
                v217 = env;
                // label LABEL_193:
                NativeSupport.raw(a1);
                return false;
            }
            if (((int)(NativeSupport.raw(32839, v276))) != 0) {
                // label LABEL_135:
                v160 = env;
                v161 = NativeSupport.raw(a1, 3, Object.class, 0);
                v161[0] = v118;
                v167 = Long.valueOf();
                v161[1] = v167;
                v168 = Long.valueOf();
                v161[2] = v168;
                v172 = InternalUtil.invokeSpread();
                if (v172 != 0) {
                    Throw();
                } else {
                    v254 = env;
                    if (NullPointerException.class == 0) {
                        v175 = NativeSupport.raw(a1);
                        // goto LABEL_176;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_155;
                // goto LABEL_175;
            }
            // label LABEL_155:
            v175 = NativeSupport.exceptionOccurred();
            // label LABEL_176:
            v80 = env;
            if (Pl.class == 0) {
                // goto LABEL_191;
            }
            if ((NativeSupport.raw(a1, v175, Pl.class)) == 0) {
                // goto LABEL_192;
            }
            // goto LABEL_178;
            v160 = env;
            if (Class.class == 0) {
                // goto LABEL_175;
            }
            v177 = NativeSupport.raw(a1, 3, Class.class, 0);
            v160 = env;
            // label LABEL_175:
            v175 = NativeSupport.raw(a1);
            // goto LABEL_176;
            NativeSupport.raw(a1, v177, 2, v180);
            if (methodType == 0) {
                // goto LABEL_155;
            }
            v184 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            // goto LABEL_155;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_155;
            }
            v186 = env;
            if (self.findStatic == 0) {
                v175 = NativeSupport.raw(a1);
                // goto LABEL_176;
            }
            v269 = NativeSupport.raw(a1, "a");
            v174.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            v191 = env;
            v192 = NativeSupport.raw(a1, 3, Class.class, 0, v269, v184);
            v191 = env;
            NativeSupport.raw(a1, v192, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_174;
            }
            v197 = env;
            if (Long.TYPE == 0) {
                v203 = NativeSupport.raw(a1);
                // goto LABEL_245;
            }
            v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v192[1] = v199;
            v192[2] = Long.TYPE;
            // label LABEL_174:
            // label LABEL_245:
            if ((v203 instanceof Pl) == 0) {
                v217 = env;
                // goto LABEL_193;
            }
            // goto LABEL_179;
            v191 = env;
            v256 = NativeSupport.raw(a1, 3, Object.class, 0, v192);
            v256[0] = v174;
            v256[1] = "g";
            v256[2] = v202;
            v276 = InternalUtil.invokeMethodHandle();
            v276 = InternalUtil.spreadOf();
            v262 = NewGlobalRef(v276);
            v276 = sub_46EF4360ED20(a1, 32839, v262);
            // goto LABEL_135;
            // goto LABEL_174;
            v203 = NativeSupport.raw(a1);
            // goto LABEL_245;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_192;
        // label LABEL_131:
        v118 = NativeSupport.raw(a1);
        // goto LABEL_132;
    }

    public static void u(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String[] y() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b7cb620  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b7cb630  ((JJ)I)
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
        if (jn.class == 0) {
            // goto LABEL_138;
        }
        if (jn.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jn.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= jn.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (jn.c[0] != 0) {
            // goto LABEL_7;
        }
        if (jn.class == 0) {
            // goto LABEL_138;
        }
        if (jn.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jn.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= jn.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((jn.b[0] != 0) && ((jn.b[0] instanceof String) != 0)) {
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
                    v62 = ((-29) + ((v5 >> 35) & 0x7F)) + ((((-29) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = jn.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (jn.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = jn.b[0].toCharArray();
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
                        if (jn.class == 0) {
                            break;
                        }
                        if (jn.c == 0) {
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
                        if (jn.c == 0) {
                            // goto LABEL_135;
                        }
                        jn.c[(int)v6] = v50;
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

    // native EA: 0x46ef3b7cc650  (()V)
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
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            long v116;
            long v117;
            Object[] v141 = new Object[4];
            Object[] v144 = new Object[4];
            Object[] v147 = new Object[3];
            Object[] v149 = new Object[4];
            Object[] v151 = new Object[4];
            Object[] v153 = new Object[5];
            Object[] v156 = new Object[5];
            Object[] v159 = new Object[4];
            Object[] v160 = new Object[8];
            Object[] v162 = new Object[8];
            Object[] v164 = new Object[6];
            Object[] v165 = new Object[14];
            Object[] v167 = new Object[21];

        if (((int)(NativeSupport.raw(32842, v117))) != 0) {
            if (jn.b == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x25007A005D002A);
            v117 = v38.intern();
            v40 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(env, 32842, v40);
            if (jn.b == 0) {
                // goto LABEL_65;
            }
        }
        jn.b[0] = v117;
        if (((int)(NativeSupport.raw(32843, v116))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v116 = v42.intern();
            v44 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 32843, v44);
        }
        jn.b[1] = v116;
        if (((int)(NativeSupport.raw(32844, v115))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x6C000B005A0050);
            v115 = v45.intern();
            v47 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 32844, v47);
        }
        jn.b[2] = v115;
        jn.b[3] = Integer.TYPE;
        if (((int)(NativeSupport.raw(32845, v114))) != 0) {
            if (jn.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v114 = v48.intern();
            v50 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(env, 32845, v50);
            if (jn.c == 0) {
                // goto LABEL_65;
            }
        }
        jn.c[3] = v114;
        if (((int)(NativeSupport.raw(32846, v113))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x5E002A00350003);
            v113 = v51.intern();
            v53 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(env, 32846, v53);
        }
        jn.b[4] = v113;
        jn.b[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(32847, v112))) != 0) {
            if (jn.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v112 = v54.intern();
            v56 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 32847, v56);
            if (jn.c == 0) {
                // goto LABEL_65;
            }
        }
        jn.c[5] = v112;
        if (((int)(NativeSupport.raw(32848, v111))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x7D006300730078);
            v111 = v57.intern();
            v59 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 32848, v59);
        }
        jn.b[6] = v111;
        if (((int)(NativeSupport.raw(32849, v110))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x5F0016000C000F);
            v110 = v60.intern();
            v62 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 32849, v62);
        }
        jn.b[7] = v110;
        if (((int)(NativeSupport.raw(32850, v109))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v109 = v63.intern();
            v65 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(env, 32850, v65);
        }
        jn.b[8] = v109;
        jn.b[9] = Void.TYPE;
        if (((int)(NativeSupport.raw(32851, v108))) != 0) {
            if (jn.c != 0) {
                // goto LABEL_55;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v66 = NativeSupport.newString(stack);
            v108 = v66.intern();
            v68 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(env, 32851, v68);
            if (jn.c != 0) {
                // label LABEL_55:
                jn.c[9] = v108;
                if (((int)(NativeSupport.raw(32852, v107))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v107 = v69.intern();
                    v71 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 32852, v71);
                }
                jn.b[10] = v107;
                if (((int)(NativeSupport.raw(32853, v106))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v106 = v72.intern();
                    v74 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 32853, v74);
                }
                jn.b[11] = v106;
                if (((int)(NativeSupport.raw(32854, v105))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v105 = v76.intern();
                    v78 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 32854, v78);
                }
                jn.b[12] = v105;
                if (((int)(NativeSupport.raw(32855, v104))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v104 = v80.intern();
                    v82 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 32855, v82);
                }
                jn.b[13] = v104;
                if (((int)(NativeSupport.raw(32856, v103))) != 0) {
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
                    v84 = NativeSupport.newString(stack);
                    v103 = v84.intern();
                    v86 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 32856, v86);
                }
                jn.b[14] = v103;
                if (((int)(NativeSupport.raw(32857, v102))) != 0) {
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
                    v88 = NativeSupport.newString(stack);
                    v102 = v88.intern();
                    v90 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 32857, v90);
                }
                jn.b[15] = v102;
                if (((int)(NativeSupport.raw(32858, v101))) != 0) {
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
                    v92 = NativeSupport.newString(stack);
                    v101 = v92.intern();
                    v94 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 32858, v94);
                }
                jn.b[16] = v101;
                if (((int)(NativeSupport.raw(32859, v100))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v100 = v96.intern();
                    v98 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 32859, v98);
                }
                jn.b[17] = v100;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3b7ce7c0  ((JJ)Ljava/lang/Class;)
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

        v53 = jn.a(arg0);
        v54 = v53;
        if (jn.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= jn.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((jn.b[0] == 0) || (v15 = jn.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((jn.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (jn.class == 0) {
            // goto LABEL_41;
        }
        if (jn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (jn.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, jn.class, jn.c);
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
        if (jn.class == 0) {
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
        if (jn.class == 0) {
            // goto LABEL_41;
        }
        if (jn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, jn.class, jn.b);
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

    // native EA: 0x46ef3b7cefa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b7cf420  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (jn.class == 0) {
            // goto LABEL_4;
        }
        if (jn.a == 0) {
            // goto LABEL_4;
        }
        v30 = jn.a(arg0);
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
                if (jn.class == 0) {
                    // goto LABEL_4;
                }
                if (jn.b == 0) {
                    // goto LABEL_4;
                }
                v30 = jn.b(v30);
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

    private static Field c(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3b7cf800  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b7cff80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (jn.class == 0) {
            // goto LABEL_4;
        }
        if (jn.a == 0) {
            // goto LABEL_4;
        }
        v37 = jn.a(arg0);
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
                if (jn.class == 0) {
                    // goto LABEL_4;
                }
                if (jn.b == 0) {
                    // goto LABEL_4;
                }
                v37 = jn.b(v37);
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

    // native EA: 0x46ef3b7d03e0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (jn.class == 0) {
            // goto LABEL_4;
        }
        if (jn.a == 0) {
            // goto LABEL_4;
        }
        v315 = jn.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jn.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (jn.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= jn.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((jn.b[0] == 0) || (v16 = jn.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = jn.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (jn.b[0] != 0) {
                v315 = jn.b[0].getKey();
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
        if (jn.class == 0) {
            // goto LABEL_4;
        }
        if (jn.b == 0) {
            // goto LABEL_4;
        }
        v315 = jn.b(v315);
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
                if (jn.class == 0) {
                    // goto LABEL_4;
                }
                if (jn.b == 0) {
                    // goto LABEL_4;
                }
                v315 = jn.b(v315);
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
        if (jn.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (jn.a == 0) {
                // goto LABEL_4;
            }
            v315 = jn.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(32860, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 32860, v105);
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
                v315 = jn.b(&0x28E6208C9A3A9);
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
                            if (jn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (jn.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = jn.b(v315);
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
                        if (jn.b == 0) {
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
                        if (jn.b == 0) {
                            // goto LABEL_289;
                        }
                        jn.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(32861, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 32861, v172);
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
                        if (((int)(NativeSupport.raw(32862, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 32862, v197);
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
                        if (jn.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jn.b[0].getName();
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
                        if (jn.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jn.b[0].getName();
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
                                if (((int)(NativeSupport.raw(32863, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 32863, v223);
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
                        if (jn.class == 0) {
                            // goto LABEL_4;
                        }
                        if (jn.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = jn.b(&0x28E6208C9A3A9);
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
            if (jn.class == 0) {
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

    // native EA: 0x46ef3b7d3930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 109)) > 7) || (, !(_bittest(&131, (int)(v139 - 109))))) {
            if (((int)v139) != 217) {
                if (jn.class == 0) {
                    // goto LABEL_19;
                }
                if (jn.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (jn.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, jn.class, jn.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (jn.b == 0) {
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
                v139 = NativeSupport.raw(a1, jn.class, jn.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (jn.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, jn.class, jn.a, arg4);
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
                                    if (v139 == 103) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 210) {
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
        if (jn.class == 0) {
            // goto LABEL_19;
        }
        if (jn.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, jn.class, jn.c, arg4);
        v20 = env;
        if (jn.b == 0) {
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
        v139 = NativeSupport.raw(a1, jn.class, jn.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (jn.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, jn.class, jn.a, arg4);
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
                            case 110:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 217:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 116:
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
        if (((int)(NativeSupport.raw(32864, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 32864, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(32867, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 32867, v111);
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
        if (((int)(NativeSupport.raw(32869, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 32869, v114);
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

    // native EA: 0x46ef3b7d5770  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = jn.a(arg0);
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

    // native EA: 0x46ef3b7d5e20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (jn.class == 0) {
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
        if (jn.class == 0) {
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
        if (((int)(NativeSupport.raw(32865, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 32865, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(32866, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 32866, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(32868, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 32868, v79);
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
            super.<init>(v86, jn.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b7d6fd0  (()V)
    // lift confidence: medium
    private static void _d58637172f61950bccaf27f8e37bbb52() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v42;
            long v43;
            long v49;
            long v51;
            long v58;
            long v63;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v89;
            long v97;
            long v106;
            long v108;
            long v114;
            long v119;
            long v120;
            long v123;

        v120 = Object.lookup();
        if (v120 != 0) {
            v120 = v120.lookupClass();
            v120 = odd.Gj(v120);
            jn.a = v120;
            v13 = jn.a ^ 0xC34146805C6;
            v120 = (int)(((jn.a ^ 0xC34146805C6) >> 32) >>> 32);
            v120 = 18;
            v120 = new Object[(int)v120];
            if (v120 != 0) {
                jn.b = v120;
                v120 = 18;
                v120 = new String[(int)v120];
                if (v120 != 0) {
                    jn.c = v120;
                    jn.a();
                    if (((int)(NativeSupport.raw(32870, v119))) == 0) {
                        v49 = Object.lookup();
                        return;
                        v51 = new Class[3];
                        v51[0] = MethodHandles.Lookup.class;
                        v51[1] = String.class;
                        v51[2] = MethodType.class;
                        v58 = MethodType.methodType();
                        v123 = v49.findStatic();
                        return;
                        v63 = new Class[2];
                        v63[0] = Long.TYPE;
                        v63[1] = Long.TYPE;
                        v71 = MethodType.methodType();
                        v73 = new Object[3];
                        v73[0] = v49;
                        v73[1] = "g";
                        v73[2] = v71;
                        v119 = InternalUtil.invokeMethodHandle();
                        v119 = InternalUtil.spreadOf();
                        v79 = NewGlobalRef(v119);
                        v119 = sub_46EF4360ED20(env, 32870, v79);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v120 = 3;
                    v120 = new String[(int)v120];
                    if (v120 != 0) {
                        if (((int)(NativeSupport.raw(32872, v119))) == 0) {
                            v81 = Object.lookup();
                            return;
                            v83 = new Class[3];
                            v83[0] = MethodHandles.Lookup.class;
                            v83[1] = String.class;
                            v83[2] = MethodType.class;
                            v89 = MethodType.methodType();
                            return;
                            v81.findStatic();
                            v97 = new Class[3];
                            v97[0] = Object.class;
                            v97[1] = Long.TYPE;
                            v97[2] = Long.TYPE;
                            v106 = MethodType.methodType();
                            v108 = new Object[3];
                            v108[0] = v81;
                            v108[1] = "g";
                            v108[2] = v106;
                            v119 = InternalUtil.invokeMethodHandle();
                            v119 = InternalUtil.spreadOf();
                            v114 = NewGlobalRef(v119);
                            v119 = sub_46EF4360ED20(env, 32872, v114);
                        }
                        v37 = new Object[3];
                        v37[0] = v120;
                        v42 = Long.valueOf();
                        v37[1] = v42;
                        v43 = Long.valueOf();
                        v37[2] = v43;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
