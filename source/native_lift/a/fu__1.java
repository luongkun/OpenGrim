package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/fu
public class fu {

    private static vQ k; // La/vQ;
    private static vQ I; // La/vQ;
    private WN b; // La/WN;
    private String Z; // Ljava/lang/String;
    private a_ Y; // La/a_;
    private Le i; // La/Le;
    private a_ O; // La/a_;
    private static long a; // J
    private static String c; // Ljava/lang/String;
    private static Object[] d; // [Ljava/lang/Object;
    private static String[] e; // [Ljava/lang/String;

    public fu(long arg0, WN arg1, ZE arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38ba8050  (([Ljava/lang/Object;)La/WN;)
    // lift confidence: high
     WN I(Object[] arg0) {
            return self.b;
    }

    // native EA: 0x46ef38ba8150  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: high
     String l(Object[] arg0) {
            return self.Z;
    }

    // native EA: 0x46ef38ba8250  (([Ljava/lang/Object;)F)
    // lift confidence: low
     float Y(Object[] arg0) {
            byte v8;
            byte v16;
            byte v18;
            long v23;
            long v24;
            long v28;
            long v29;
            long v30;
            long v33;
            long v35;
            long v41;
            long v42;
            long v46;
            long v49;
            long v52;
            long v58;
            long v59;
            long v63;
            long v67;
            long v69;
            long v76;
            long v81;
            long v84;
            long v92;
            long v94;
            long v100;
            long v104;
            long v108;
            long v113;
            long v114;
            long v122;
            long v127;
            long v128;
            long v132;
            long v135;
            long v137;
            long v144;
            long v149;
            long v152;
            long v160;
            long v162;
            long v168;
            long v170;
            long v172;
            long v175;
            long v180;
            long v189;
            long v192;
            long v205;
            long v207;
            long v213;
            long v216;
            long v218;
            long v225;
            long v233;
            long v236;
            long v245;
            long v247;
            long v253;
            long v262;

        if (arg0 == 0) {
            // goto LABEL_43;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_44;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_47;
        }
        if (arg0[0] == 0) {
            // label LABEL_43:
            // goto LABEL_44;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v16 = arg0[1] instanceof Boolean;
        if (v16 == 0) {
            // label LABEL_47:
            // label LABEL_44:
            return 0.0f;
        }
        if (arg0[1] == 0) {
            // goto LABEL_43;
        }
        v18 = arg0[1].booleanValue();
        if (self == 0) {
            v23 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_51;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
        }
        if (fu.class == 0) {
            // label LABEL_50:
            v49 = NativeSupport.exceptionOccurred();
            // label LABEL_52:
            v33 = env;
            if (Pl.class == 0) {
                // goto LABEL_66;
            }
            if ((NativeSupport.raw(a1, v49, Pl.class)) == 0) {
                // goto LABEL_67;
            }
            if (((int)(NativeSupport.raw(51946, v262))) == 0) {
                v67 = Object.lookup();
                return 0.0f;
                v69 = new Class[3];
                v69[0] = MethodHandles.Lookup.class;
                v69[1] = String.class;
                v69[2] = MethodType.class;
                v76 = MethodType.methodType();
                return 0.0f;
                v67.findStatic();
                return 0.0f;
                v81 = new Class[3];
                v84 = env;
                NativeSupport.raw(a1, v81, 0, Object.class);
                v81[1] = Long.TYPE;
                v81[2] = Long.TYPE;
                v92 = MethodType.methodType();
                v94 = new Object[3];
                v94[0] = v67;
                v94[1] = "U";
                v94[2] = v92;
                v262 = InternalUtil.invokeMethodHandle();
                v262 = InternalUtil.spreadOf();
                v100 = NewGlobalRef(v262);
                v262 = sub_46EF4360ED20(a1, 51946, v100);
            }
            v52 = new Object[3];
            v52[0] = v49;
            v58 = Long.valueOf();
            v52[1] = v58;
            v59 = Long.valueOf();
            v52[2] = v59;
            v46 = InternalUtil.invokeSpread();
            if (v46 == 0) {
                // goto LABEL_43;
            }
            // label LABEL_65:
            v63 = env;
            // label LABEL_68:
            NativeSupport.raw(a1, v46);
            return 0.0f;
            return 0.0f;
        }
        v23 = env;
        if (self.i == 0) {
            // label LABEL_51:
            v49 = NativeSupport.raw(a1);
            // goto LABEL_52;
        }
        v24 = NativeSupport.raw(a1, self, self.i);
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (v18 != 0) {
            if (fu.class == 0) {
                // goto LABEL_29;
            }
            if (fu.class == 0) {
                // goto LABEL_29;
            }
            v28 = env;
            if (fu.k == 0) {
                v30 = NativeSupport.raw(a1);
                // label LABEL_30:
                v33 = env;
                if ((NativeSupport.raw(a1, v30, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(51948, v262))) == 0) {
                        v135 = Object.lookup();
                        return 0.0f;
                        v137 = new Class[3];
                        v137[0] = MethodHandles.Lookup.class;
                        v137[1] = String.class;
                        v137[2] = MethodType.class;
                        v144 = MethodType.methodType();
                        return 0.0f;
                        v135.findStatic();
                        return 0.0f;
                        v149 = new Class[3];
                        v152 = env;
                        NativeSupport.raw(a1, v149, 0, Object.class);
                        v149[1] = Long.TYPE;
                        v149[2] = Long.TYPE;
                        v160 = MethodType.methodType();
                        v162 = new Object[3];
                        v162[0] = v135;
                        v162[1] = "U";
                        v162[2] = v160;
                        v262 = InternalUtil.invokeMethodHandle();
                        v262 = InternalUtil.spreadOf();
                        v168 = NewGlobalRef(v262);
                        v262 = sub_46EF4360ED20(a1, 51948, v168);
                    }
                    v35 = new Object[3];
                    v35[0] = v30;
                    v41 = Long.valueOf();
                    v35[1] = v41;
                    v42 = Long.valueOf();
                    v35[2] = v42;
                    v46 = InternalUtil.invokeSpread();
                    if (v46 == 0) {
                        // goto LABEL_43;
                    }
                    // goto LABEL_65;
                    return 0.0f;
                }
                // label LABEL_67:
                v63 = env;
                // goto LABEL_68;
                // label LABEL_66:
                NativeSupport.raw(a1);
                // goto LABEL_67;
            }
            v29 = NativeSupport.raw(a1, fu.class, fu.k);
            if (NativeSupport.hasException()) {
                // label LABEL_29:
                v30 = NativeSupport.exceptionOccurred();
                // goto LABEL_30;
            }
        }
        if (((int)(NativeSupport.raw(51949, v262))) == 0) {
            v170 = Object.lookup();
            return 0.0f;
            v172 = new Class[3];
            v175 = env;
            NativeSupport.raw(a1, v172, 0, MethodHandles.Lookup.class);
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v180 = MethodType.methodType();
            v170.findStatic();
            v189 = new Class[5];
            v192 = env;
            NativeSupport.raw(a1, v189, 0, Object.class);
            v189[1] = Float.TYPE;
            v189[2] = Object.class;
            v189[3] = Long.TYPE;
            v189[4] = Long.TYPE;
            v205 = MethodType.methodType();
            v207 = new Object[3];
            v207[0] = v170;
            v207[1] = "n";
            v207[2] = v205;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v213 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 51949, v213);
        }
        v104 = new Object[5];
        v104[0] = v24;
        v108 = Float.valueOf();
        v104[1] = v108;
        v104[2] = fu.I;
        v113 = Long.valueOf();
        v104[3] = v113;
        v114 = Long.valueOf();
        v104[4] = v114;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(51951, v262))) == 0) {
            v216 = Object.lookup();
            return 0.0f;
            v218 = new Class[3];
            v218[0] = MethodHandles.Lookup.class;
            v218[1] = String.class;
            v218[2] = MethodType.class;
            v225 = MethodType.methodType();
            return 0.0f;
            v216.findStatic();
            v233 = new Class[3];
            v236 = env;
            NativeSupport.raw(a1, v233, 0, Object.class);
            v233[1] = Long.TYPE;
            v233[2] = Long.TYPE;
            v245 = MethodType.methodType();
            v247 = new Object[3];
            v247[0] = v216;
            v247[1] = "n";
            v247[2] = v245;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v253 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 51951, v253);
        }
        v122 = new Object[3];
        v122[0] = self.i;
        v127 = Long.valueOf();
        v122[1] = v127;
        v128 = Long.valueOf();
        v122[2] = v128;
        v132 = InternalUtil.invokeSpread();
        v132.floatValue();
    }

    // native EA: 0x46ef38baaed0  (([Ljava/lang/Object;)La/a_;)
    // lift confidence: low
     a_ f(Object[] arg0) {
            byte v8;
            long v11;
            byte v17;
            byte v19;
            long v25;
            long v30;
            long v31;
            long v32;
            long v36;
            long v42;
            long v45;
            long v48;
            long v53;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v77;
            long v80;
            long v83;
            long v85;
            long v91;
            long v92;
            long v96;
            long v97;
            long v101;
            long v103;
            long v110;
            long v115;
            long v118;
            long v126;
            long v128;
            long v134;
            long v135;
            long v140;
            long v141;
            long v147;
            long v148;
            long v152;
            byte v154;
            long v157;
            long v162;
            long v163;
            long v167;
            long v169;
            long v171;
            long v177;
            long v182;
            long v185;
            long v193;
            long v195;
            long v201;
            long v203;
            long v205;
            long v211;
            long v215;
            long v221;
            long v223;
            long v228;
            long v232;
            long v234;
            long v240;
            long v243;
            long v249;
            long v250;
            long v256;
            long v258;
            long v265;
            long v270;
            long v273;
            long v281;
            long v283;
            long v289;
            long v300;
            long v302;
            long v306;

        if (arg0 == 0) {
            // goto LABEL_238;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_239;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_43;
        }
        if (arg0[0] == 0) {
            // goto LABEL_238;
        }
        v11 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v17 = arg0[1] instanceof Boolean;
        if (v17 == 0) {
            // label LABEL_43:
            // goto LABEL_239;
        }
        if (arg0[1] == 0) {
            // label LABEL_238:
            // label LABEL_239:
            return null;
        }
        v19 = arg0[1].booleanValue();
        if (((int)(NativeSupport.raw(51953, v300))) == 0) {
            v302 = Object.lookup();
            return null;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v302 = v302.findStatic();
            return null;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v302;
            v68[1] = "U";
            v68[2] = v66;
            v300 = InternalUtil.invokeMethodHandle();
            v300 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v300);
            v300 = sub_46EF4360ED20(a1, 51953, v74);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = v11 ^ fu.a;
        v32 = Long.valueOf();
        v25[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if ((v19 != 0) && (self.b != 0)) {
            if (self == 0) {
            }
            if ((v31 >= 0) && (v36 != 0)) {
                // label LABEL_133:
                self.O = self.O;
                return null;
            }
            v135 = (int)(self.O >>> 32);
            if (v31 <= 0) {
                // label LABEL_132:
                v42 = (v135 << 32) | self.O;
                // goto LABEL_133;
            }
            if (self.O == 0) {
                // label LABEL_155:
                if (((int)(NativeSupport.raw(51969, v300))) == 0) {
                    v169 = Object.lookup();
                    return null;
                    v171 = new Class[3];
                    v171[0] = MethodHandles.Lookup.class;
                    v171[1] = String.class;
                    v171[2] = MethodType.class;
                    v177 = MethodType.methodType();
                    return null;
                    v169.findStatic();
                    return null;
                    v182 = new Class[3];
                    v185 = env;
                    NativeSupport.raw(a1, v182, 0, Object.class);
                    v182[1] = Long.TYPE;
                    v182[2] = Long.TYPE;
                    v193 = MethodType.methodType();
                    v195 = new Object[3];
                    v195[0] = v169;
                    v195[1] = "n";
                    v195[2] = v193;
                    v300 = InternalUtil.invokeMethodHandle();
                    v300 = InternalUtil.spreadOf();
                    v201 = NewGlobalRef(v300);
                    v300 = sub_46EF4360ED20(a1, 51969, v201);
                }
                v157 = new Object[3];
                v157[0] = self.b;
                v162 = Long.valueOf();
                v157[1] = v162;
                v163 = Long.valueOf();
                v157[2] = v163;
                v167 = InternalUtil.invokeSpread();
                v135 = (int)(v167 >>> 32);
                // goto LABEL_132;
            }
            if (v36 != 0) {
                return null;
            }
            if (((int)(NativeSupport.raw(51964, v300))) != 0) {
                // label LABEL_141:
                v140 = env;
                v141 = NativeSupport.raw(a1, 3, Object.class, 0);
                v141[0] = self.O;
                v147 = Long.valueOf();
                v141[1] = v147;
                v148 = Long.valueOf();
                v141[2] = v148;
                v152 = InternalUtil.invokeSpread();
                v154 = v152.booleanValue();
                if (v154 == 0) {
                    return null;
                }
                // goto LABEL_155;
                // goto LABEL_197;
                // goto LABEL_224;
            }
            // label LABEL_197:
            v203 = NativeSupport.exceptionOccurred();
            // goto LABEL_225;
            v140 = env;
            v205 = NativeSupport.raw(a1, 3, Class.class, 0);
            v140 = env;
            NativeSupport.raw(a1, v205, 0, MethodHandles.Lookup.class);
            v140 = env;
            NativeSupport.raw(a1, v205, 1, String.class);
            v140 = env;
            NativeSupport.raw(a1, v205, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_197;
            }
            v211 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (fu.class == 0) {
                // goto LABEL_197;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_197;
            }
            v215 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "a");
                v302 = MethodType.methodType.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_197;
                }
                v221 = env;
                v306 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v140 = env;
                if (Class.class == 0) {
                    // goto LABEL_224;
                }
                v223 = NativeSupport.raw(a1, 3, Class.class, 0);
                v140 = env;
                if (Object.class == 0) {
                    // goto LABEL_224;
                }
                NativeSupport.raw(a1, v223, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_197;
                }
                v221 = env;
                v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v223[1] = v228;
                v223[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_197;
                }
                v232 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                v140 = env;
                v234 = NativeSupport.raw(a1, 3, Object.class, 0, v223, v211);
                v234[0] = MethodType.methodType;
                v234[1] = "n";
                v234[2] = v232;
                v300 = InternalUtil.invokeMethodHandle();
                v300 = InternalUtil.spreadOf();
                v240 = NewGlobalRef(v300);
                v300 = sub_46EF4360ED20(a1, 51964, v240);
                // goto LABEL_141;
                // goto LABEL_197;
                // goto LABEL_224;
                v203 = NativeSupport.raw(a1);
            } else {
                v203 = NativeSupport.raw(a1);
            }
            // label LABEL_225:
            v83 = env;
            if ((NativeSupport.raw(a1, v203, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(51967, v300))) == 0) {
                    v256 = Object.lookup();
                    return null;
                    v258 = new Class[3];
                    v258[0] = MethodHandles.Lookup.class;
                    v258[1] = String.class;
                    v258[2] = MethodType.class;
                    v265 = MethodType.methodType();
                    return null;
                    v256.findStatic();
                    return null;
                    v270 = new Class[3];
                    v273 = env;
                    NativeSupport.raw(a1, v270, 0, Object.class);
                    v270[1] = Long.TYPE;
                    v270[2] = Long.TYPE;
                    v281 = MethodType.methodType();
                    v283 = new Object[3];
                    v283[0] = v256;
                    v283[1] = "U";
                    v283[2] = v281;
                    v300 = InternalUtil.invokeMethodHandle();
                    v300 = InternalUtil.spreadOf();
                    v289 = NewGlobalRef(v300);
                    v300 = sub_46EF4360ED20(a1, 51967, v289);
                }
                v243 = new Object[3];
                v243[0] = v203;
                v249 = Long.valueOf();
                v243[1] = v249;
                v250 = Long.valueOf();
                v243[2] = v250;
                v96 = InternalUtil.invokeSpread();
                if (v96 == 0) {
                    // goto LABEL_238;
                }
                // goto LABEL_98;
            }
            // goto LABEL_243;
            // goto LABEL_242;
            // label LABEL_224:
            v203 = NativeSupport.raw(a1);
            // goto LABEL_225;
        }
        // goto LABEL_74;
        v77 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_84;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_74:
        v77 = env;
        NativeSupport.raw(a1, self, self.Y);
        return null;
        // goto LABEL_83;
        // label LABEL_84:
        v80 = NativeSupport.raw(a1);
        // label LABEL_85:
        v83 = env;
        if ((NativeSupport.raw(a1, v80, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(51958, v300))) == 0) {
                v101 = Object.lookup();
                return null;
                v103 = new Class[3];
                v103[0] = MethodHandles.Lookup.class;
                v103[1] = String.class;
                v103[2] = MethodType.class;
                v110 = MethodType.methodType();
                return null;
                v101.findStatic();
                return null;
                v115 = new Class[3];
                v118 = env;
                NativeSupport.raw(a1, v115, 0, Object.class);
                v115[1] = Long.TYPE;
                v115[2] = Long.TYPE;
                v126 = MethodType.methodType();
                v128 = new Object[3];
                v128[0] = v101;
                v128[1] = "U";
                v128[2] = v126;
                v300 = InternalUtil.invokeMethodHandle();
                v300 = InternalUtil.spreadOf();
                v134 = NewGlobalRef(v300);
                v300 = sub_46EF4360ED20(a1, 51958, v134);
            }
            v85 = new Object[3];
            v85[0] = v80;
            v91 = Long.valueOf();
            v85[1] = v91;
            v92 = Long.valueOf();
            v85[2] = v92;
            v96 = InternalUtil.invokeSpread();
            if (v96 == 0) {
                // goto LABEL_238;
            }
            // label LABEL_98:
            v97 = env;
            // label LABEL_244:
            NativeSupport.raw(a1, v96);
            return null;
        }
        // label LABEL_243:
        v97 = env;
        // goto LABEL_244;
        // label LABEL_242:
        NativeSupport.raw(a1);
        // goto LABEL_243;
        // label LABEL_83:
        v80 = NativeSupport.exceptionOccurred();
        // goto LABEL_85;
    }

    // native EA: 0x46ef38bae250  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void K(Object[] arg0) {
        self.O = 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38bae340  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef38bae350  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef38baec40  ((JJ)I)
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
        if (fu.class == 0) {
            // goto LABEL_138;
        }
        if (fu.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fu.e == 0) {
            // goto LABEL_135;
        }
        if (v6 >= fu.e.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (fu.e[0] != 0) {
            // goto LABEL_7;
        }
        if (fu.class == 0) {
            // goto LABEL_138;
        }
        if (fu.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fu.d == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= fu.d.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((fu.d[0] != 0) && ((fu.d[0] instanceof String) != 0)) {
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
                    v62 = ((-6) + ((v5 >> 35) & 0x7F)) + ((((-6) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = fu.d[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (fu.d[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = fu.d[0].toCharArray();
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
                        if (fu.class == 0) {
                            break;
                        }
                        if (fu.e == 0) {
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
                        if (fu.e == 0) {
                            // goto LABEL_135;
                        }
                        fu.e[(int)v6] = v50;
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

    // native EA: 0x46ef38bafb00  (()V)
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
            long v156;
            long v157;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            Object[] v227 = new Object[3];
            Object[] v230 = new Object[4];
            Object[] v233 = new Object[3];
            Object[] v235 = new Object[3];
            Object[] v237 = new Object[4];
            Object[] v239 = new Object[5];
            Object[] v242 = new Object[5];
            Object[] v245 = new Object[5];
            Object[] v248 = new Object[5];
            Object[] v251 = new Object[5];
            Object[] v254 = new Object[8];
            Object[] v257 = new Object[8];
            Object[] v260 = new Object[4];
            Object[] v261 = new Object[4];
            Object[] v262 = new Object[6];
            Object[] v263 = new Object[6];
            Object[] v264 = new Object[6];
            Object[] v265 = new Object[11];
            Object[] v267 = new Object[11];

        if (((int)(NativeSupport.raw(51979, v184))) != 0) {
            if (fu.d != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x39004F00420044);
            v184 = v45.intern();
            v47 = NewGlobalRef(v184);
            v184 = sub_46EF4360ED20(env, 51979, v47);
            if (fu.d != 0) {
                // label LABEL_7:
                fu.d[0] = v184;
                if (((int)(NativeSupport.raw(51981, v183))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x15004E004E0006);
                    v183 = v49.intern();
                    v51 = NewGlobalRef(v183);
                    v183 = sub_46EF4360ED20(env, 51981, v51);
                }
                fu.d[1] = v183;
                if (((int)(NativeSupport.raw(51982, v182))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x580022004E002F);
                    v182 = v52.intern();
                    v54 = NewGlobalRef(v182);
                    v182 = sub_46EF4360ED20(env, 51982, v54);
                }
                fu.d[2] = v182;
                if (((int)(NativeSupport.raw(51984, v181))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x7D0009006F003F);
                    v181 = v55.intern();
                    v57 = NewGlobalRef(v181);
                    v181 = sub_46EF4360ED20(env, 51984, v57);
                }
                fu.d[3] = v181;
                if (((int)(NativeSupport.raw(51986, v180))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x13001300430064);
                    v180 = v58.intern();
                    v60 = NewGlobalRef(v180);
                    v180 = sub_46EF4360ED20(env, 51986, v60);
                }
                fu.d[4] = v180;
                if (((int)(NativeSupport.raw(51987, v179))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v179 = v61.intern();
                    v63 = NewGlobalRef(v179);
                    v179 = sub_46EF4360ED20(env, 51987, v63);
                }
                fu.d[5] = v179;
                fu.d[6] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(51990, v178))) != 0) {
                    if (fu.e != 0) {
                        // goto LABEL_32;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v178 = v64.intern();
                    v66 = NewGlobalRef(v178);
                    v178 = sub_46EF4360ED20(env, 51990, v66);
                    if (fu.e != 0) {
                        // label LABEL_32:
                        fu.e[6] = v178;
                        if (((int)(NativeSupport.raw(51992, v177))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v67 = NativeSupport.newString(stack);
                            v177 = v67.intern();
                            v69 = NewGlobalRef(v177);
                            v177 = sub_46EF4360ED20(env, 51992, v69);
                        }
                        fu.d[7] = v177;
                        if (((int)(NativeSupport.raw(51993, v176))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x4B007000610024);
                            v176 = v70.intern();
                            v72 = NewGlobalRef(v176);
                            v176 = sub_46EF4360ED20(env, 51993, v72);
                        }
                        fu.d[8] = v176;
                        fu.d[9] = Float.TYPE;
                        if (((int)(NativeSupport.raw(51995, v175))) != 0) {
                            if (fu.e != 0) {
                                // label LABEL_48:
                                fu.e[9] = v175;
                                if (((int)(NativeSupport.raw(51997, v174))) != 0) {
                                } else {
                                    __rdtsc();
                                    v76 = NativeSupport.newString(&0x7E0046003C005D);
                                    v174 = v76.intern();
                                    v78 = NewGlobalRef(v174);
                                    v174 = sub_46EF4360ED20(env, 51997, v78);
                                }
                                fu.d[10] = v174;
                                if (((int)(NativeSupport.raw(51998, v173))) != 0) {
                                } else {
                                    __rdtsc();
                                    v79 = NativeSupport.newString(&0x34007D00780003);
                                    v173 = v79.intern();
                                    v81 = NewGlobalRef(v173);
                                    v173 = sub_46EF4360ED20(env, 51998, v81);
                                }
                                fu.d[11] = v173;
                                if (((int)(NativeSupport.raw(51999, v172))) != 0) {
                                } else {
                                    __rdtsc();
                                    v82 = NativeSupport.newString(&0x60003400270029);
                                    v172 = v82.intern();
                                    v84 = NewGlobalRef(v172);
                                    v172 = sub_46EF4360ED20(env, 51999, v84);
                                }
                                fu.d[12] = v172;
                                if (((int)(NativeSupport.raw(52001, v171))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x6F002200440015);
                                    v171 = v85.intern();
                                    v87 = NewGlobalRef(v171);
                                    v171 = sub_46EF4360ED20(env, 52001, v87);
                                }
                                fu.d[13] = v171;
                                fu.d[14] = Long.TYPE;
                                if (((int)(NativeSupport.raw(52002, v170))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v41 = NativeSupport.newString(stack);
                                    v170 = v41.intern();
                                    v43 = NewGlobalRef(v170);
                                    v170 = sub_46EF4360ED20(env, 52002, v43);
                                }
                                if (fu.e != 0) {
                                    fu.e[14] = v170;
                                    if (((int)(NativeSupport.raw(52003, v169))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&2031656);
                                        v169 = v88.intern();
                                        v90 = NewGlobalRef(v169);
                                        v169 = sub_46EF4360ED20(env, 52003, v90);
                                    }
                                    fu.d[15] = v169;
                                    fu.d[16] = Void.TYPE;
                                    if (((int)(NativeSupport.raw(52005, v168))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v99 = NativeSupport.newString(stack);
                                        v168 = v99.intern();
                                        v101 = NewGlobalRef(v168);
                                        v168 = sub_46EF4360ED20(env, 52005, v101);
                                    }
                                    if (fu.e != 0) {
                                        fu.e[16] = v168;
                                        if (((int)(NativeSupport.raw(52006, v167))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(stack);
                                            v167 = v103.intern();
                                            v105 = NewGlobalRef(v167);
                                            v167 = sub_46EF4360ED20(env, 52006, v105);
                                        }
                                        fu.d[17] = v167;
                                        if (((int)(NativeSupport.raw(52008, v166))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v107 = NativeSupport.newString(stack);
                                            v166 = v107.intern();
                                            v109 = NewGlobalRef(v166);
                                            v166 = sub_46EF4360ED20(env, 52008, v109);
                                        }
                                        fu.d[18] = v166;
                                        if (((int)(NativeSupport.raw(52011, v165))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v111 = NativeSupport.newString(stack);
                                            v165 = v111.intern();
                                            v113 = NewGlobalRef(v165);
                                            v165 = sub_46EF4360ED20(env, 52011, v113);
                                        }
                                        fu.d[19] = v165;
                                        if (((int)(NativeSupport.raw(52013, v164))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(stack);
                                            v164 = v115.intern();
                                            v117 = NewGlobalRef(v164);
                                            v164 = sub_46EF4360ED20(env, 52013, v117);
                                        }
                                        fu.d[20] = v164;
                                        if (((int)(NativeSupport.raw(52014, v163))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v119 = NativeSupport.newString(stack);
                                            v163 = v119.intern();
                                            v121 = NewGlobalRef(v163);
                                            v163 = sub_46EF4360ED20(env, 52014, v121);
                                        }
                                        fu.d[21] = v163;
                                        if (((int)(NativeSupport.raw(52017, v162))) != 0) {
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
                                            v123 = NativeSupport.newString(stack);
                                            v162 = v123.intern();
                                            v125 = NewGlobalRef(v162);
                                            v162 = sub_46EF4360ED20(env, 52017, v125);
                                        }
                                        fu.d[22] = v162;
                                        if (((int)(NativeSupport.raw(52020, v161))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            v161 = v127.intern();
                                            v129 = NewGlobalRef(v161);
                                            v161 = sub_46EF4360ED20(env, 52020, v129);
                                        }
                                        fu.d[23] = v161;
                                        if (((int)(NativeSupport.raw(52023, v160))) != 0) {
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
                                            v131 = NativeSupport.newString(stack);
                                            v160 = v131.intern();
                                            v133 = NewGlobalRef(v160);
                                            v160 = sub_46EF4360ED20(env, 52023, v133);
                                        }
                                        fu.d[24] = v160;
                                        if (((int)(NativeSupport.raw(52026, v159))) != 0) {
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
                                            v135 = NativeSupport.newString(stack);
                                            v159 = v135.intern();
                                            v137 = NewGlobalRef(v159);
                                            v159 = sub_46EF4360ED20(env, 52026, v137);
                                        }
                                        fu.d[25] = v159;
                                        if (((int)(NativeSupport.raw(52029, v158))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(stack);
                                            v158 = v139.intern();
                                            v141 = NewGlobalRef(v158);
                                            v158 = sub_46EF4360ED20(env, 52029, v141);
                                        }
                                        fu.d[26] = v158;
                                        if (((int)(NativeSupport.raw(52030, v157))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v157 = v143.intern();
                                            v145 = NewGlobalRef(v157);
                                            v157 = sub_46EF4360ED20(env, 52030, v145);
                                        }
                                        fu.d[27] = v157;
                                        if (((int)(NativeSupport.raw(52032, v156))) != 0) {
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
                                            v147 = NativeSupport.newString(stack);
                                            v156 = v147.intern();
                                            v149 = NewGlobalRef(v156);
                                            v156 = sub_46EF4360ED20(env, 52032, v149);
                                        }
                                        fu.d[28] = v156;
                                        if (((int)(NativeSupport.raw(52033, v155))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v155 = v151.intern();
                                            v153 = NewGlobalRef(v155);
                                            v155 = sub_46EF4360ED20(env, 52033, v153);
                                        }
                                        fu.d[29] = v155;
                                        return;
                                    }
        }
                                // label LABEL_163:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v73 = NativeSupport.newString(stack);
                            v175 = v73.intern();
                            v75 = NewGlobalRef(v175);
                            v175 = sub_46EF4360ED20(env, 51995, v75);
                            if (fu.e != 0) {
                                // goto LABEL_48;
                            }
                        }
                        // goto LABEL_163;
                    }
                }
                // goto LABEL_163;
            }
        }
        // goto LABEL_163;
    }

    // native EA: 0x46ef38bb2f50  ((JJ)Ljava/lang/Class;)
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

        v53 = fu.a(arg0);
        v54 = v53;
        if (fu.d == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= fu.d.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((fu.d[0] == 0) || (v15 = fu.d[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((fu.d[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (fu.class == 0) {
            // goto LABEL_41;
        }
        if (fu.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (fu.e == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, fu.class, fu.e);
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
        if (fu.class == 0) {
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
        if (fu.class == 0) {
            // goto LABEL_41;
        }
        if (fu.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, fu.class, fu.d);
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

    // native EA: 0x46ef38bb3730  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38bb3bb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (fu.class == 0) {
            // goto LABEL_4;
        }
        if (fu.a == 0) {
            // goto LABEL_4;
        }
        v30 = fu.a(arg0);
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
                if (fu.class == 0) {
                    // goto LABEL_4;
                }
                if (fu.b == 0) {
                    // goto LABEL_4;
                }
                v30 = fu.b(v30);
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

    // native EA: 0x46ef38bb3f90  ((JJ)Ljava/lang/reflect/Field;)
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

        if (fu.class == 0) {
            // goto LABEL_4;
        }
        if (fu.a == 0) {
            // goto LABEL_4;
        }
        v150 = fu.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fu.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (fu.d == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= fu.d.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (fu.d[0] != 0) {
            v16 = fu.d[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (fu.e == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (fu.e == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < fu.e.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (fu.e[0] != 0) {
                        v150 = fu.e[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (fu.e[0] != 0) {
                            v150 = fu.e[0].substring(v151);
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
                            if (fu.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fu.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = fu.b(v150);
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
                            if (fu.e[0] != 0) {
                                v150 = fu.e[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (fu.e[0] != 0) {
                                    v150 = fu.e[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (fu.e[0] != 0) {
                                        v150 = fu.e[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = fu.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (fu.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = fu.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (fu.d == 0) {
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
                                                if (fu.d == 0) {
                                                    // goto LABEL_182;
                                                }
                                                fu.d[(int)v151] = v124;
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
                                                        if (fu.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (fu.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = fu.b(v150);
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
                                            if (fu.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fu.e[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(52042, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 52042, v94);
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
                                                if (((int)(NativeSupport.raw(52044, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 52044, v148);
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
                                            if (fu.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fu.e[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = fu.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (fu.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (fu.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = fu.b(&0x4617F48AACE1F);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = fu.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (fu.class == 0) {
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
        v108 = fu.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (fu.d[0] == 0) {
            // goto LABEL_182;
        }
        v150 = fu.d[0].getKey();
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

    // native EA: 0x46ef38bb5fa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38bb6720  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (fu.class == 0) {
            // goto LABEL_4;
        }
        if (fu.a == 0) {
            // goto LABEL_4;
        }
        v37 = fu.a(arg0);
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
                if (fu.class == 0) {
                    // goto LABEL_4;
                }
                if (fu.b == 0) {
                    // goto LABEL_4;
                }
                v37 = fu.b(v37);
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

    // native EA: 0x46ef38bb6b80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (fu.class == 0) {
            // goto LABEL_4;
        }
        if (fu.a == 0) {
            // goto LABEL_4;
        }
        v315 = fu.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fu.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (fu.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= fu.d.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((fu.d[0] == 0) || (v16 = fu.d[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = fu.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (fu.d[0] != 0) {
                v315 = fu.d[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.e.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
        if (fu.class == 0) {
            // goto LABEL_4;
        }
        if (fu.b == 0) {
            // goto LABEL_4;
        }
        v315 = fu.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
                if (fu.class == 0) {
                    // goto LABEL_4;
                }
                if (fu.b == 0) {
                    // goto LABEL_4;
                }
                v315 = fu.b(v315);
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
        if (fu.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (fu.a == 0) {
                // goto LABEL_4;
            }
            v315 = fu.a(&AbstractMap.SimpleImmutableEntry.e[0]);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(52052, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 52052, v105);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = fu.b(&0x4617F48AACE1F);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.e[0].getInterfaces();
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
                            if (fu.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fu.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = fu.b(v315);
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
                        if (fu.d == 0) {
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
                        if (fu.d == 0) {
                            // goto LABEL_289;
                        }
                        fu.d[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(52053, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 52053, v172);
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
                        if (((int)(NativeSupport.raw(52054, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 52054, v197);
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
                        if (fu.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fu.d[0].getName();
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
                        if (fu.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fu.d[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.e[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.e[0][0];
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
                                if (((int)(NativeSupport.raw(52055, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 52055, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.e[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.e[0].toString();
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
                        if (fu.class == 0) {
                            // goto LABEL_4;
                        }
                        if (fu.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = fu.b(&0x4617F48AACE1F);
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
            if (fu.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.d == 0) {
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
        if (Class.d == 0) {
            // goto LABEL_289;
        }
        Class.d[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef38bba0a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 233)) > 0xC) || (, !(_bittest(&4225, (int)(v139 + 23))))) {
            if (((int)v139) != 89) {
                if (fu.class == 0) {
                    // goto LABEL_19;
                }
                if (fu.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (fu.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, fu.class, fu.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (fu.d == 0) {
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
                v139 = NativeSupport.raw(a1, fu.class, fu.d);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (fu.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, fu.class, fu.a, arg4);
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
                                    if (v139 == 85) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 110) {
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
        if (fu.class == 0) {
            // goto LABEL_19;
        }
        if (fu.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, fu.class, fu.c, arg4);
        v20 = env;
        if (fu.d == 0) {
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
        v139 = NativeSupport.raw(a1, fu.class, fu.d);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (fu.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, fu.class, fu.a, arg4);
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
                            case 245:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 240:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 233:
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
        if (((int)(NativeSupport.raw(52058, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 52058, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(52060, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 52060, v111);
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
        if (((int)(NativeSupport.raw(52063, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 52063, v114);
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

    // native EA: 0x46ef38bbbee0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = fu.a(arg0);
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

    // native EA: 0x46ef38bbc560  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fu.class == 0) {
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
        if (fu.class == 0) {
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
        if (((int)(NativeSupport.raw(52059, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 52059, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(52061, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 52061, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(52062, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 52062, v79);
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
            super.<init>(v86, fu.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38bbd710  (()V)
    // lift confidence: low
    private static void _40d4b3ca280eacb39074d672d93620b6() {
            long v14;
            long v23;
            long v27;
            long v28;
            long v32;
            long v34;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            long v58;
            long v63;
            long v64;
            long v66;
            long v68;
            int v74;
            long v75;
            long v77;
            long v78;
            long v80;
            long v84;
            long v85;
            long v87;
            long v91;
            long v92;
            long v93;
            long v95;
            long v99;
            long v102;
            long v107;
            long v116;
            long v122;
            long v130;
            long v133;
            long v136;
            long v139;
            long v145;
            int v146;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v164;
            long v166;
            long v173;
            long v178;
            long v186;
            long v188;
            long v194;
            long v196;
            long v201;
            long v202;
            long v205;
            long v207;
            long v209;
            long v216;
            long v221;
            long v232;
            long v234;
            long v238;
            long v240;
            long v245;
            long v247;
            long v248;
            long v252;
            long v257;
            long v259;
            long v266;
            long v271;
            long v279;
            long v281;
            long v287;
            long v289;
            long v294;
            long v295;
            long v299;
            long v301;
            long v303;
            long v310;
            long v315;
            long v326;
            long v328;
            long v332;
            long v334;
            long v339;
            long v341;
            long v342;
            long v346;
            long v362;
            long v365;
            long v366;
            byte v372;
            byte v373;
            byte v374;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;
            long v394;
            long v404;
            int v405;
            long v407;
            int v408;
            Object[] v409 = new Object[2];
            Object[] v411 = new Object[2];
            Object[] v412 = new Object[4];
            Object[] v415 = new Object[13];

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
            // goto LABEL_354;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.NJ == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fu.class == 0) {
            // goto LABEL_4;
        }
        if (fu.a == 0) {
            // goto LABEL_4;
        }
        fu.a = odd.NJ(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = fu.a ^ 0xB0F7211349C;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (fu.d == 0) {
            // goto LABEL_4;
        }
        fu.d = new Object[(int)30];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (fu.e == 0) {
            // goto LABEL_4;
        }
        fu.e = new String[(int)30];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fu.a == 0) {
            // goto LABEL_4;
        }
        fu.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(52067, v387))) != 0) {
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
            v387 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v387);
            v23 = sub_46EF4360ED20(env, 52067, v43);
        }
        v27 = Cipher.getInstance(v23);
        if (((int)(NativeSupport.raw(52070, v386))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v386 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v386);
            v28 = sub_46EF4360ED20(env, 52070, v46);
        }
        v32 = new byte[8];
        if (v32 != 0) {
            v34 = HIBYTE(fu.a);
            v362 = (int)(((int)(v34 >>> 32)) >>> 32);
            v381 = (byte)v34;
            v362 = (byte)v34;
            if ((((int)0) >= v32.length) || (((int)0) < 0)) {
                // label LABEL_357:
                // label LABEL_355:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v32, (int)0, 1, v362);
            while (1) {
                v362 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v32 == 0) {
                    break;
                }
                if ((((int)1) >= v32.length) || (((int)1) < 0)) {
                    // goto LABEL_357;
                }
                NativeSupport.setByteArrayRegion(v32, (int)1, 1, v362);
                if (0 < 0xFF) {
                    v48 = 0 + 1;
                } else {
                    v407 = Cipher.getInstance(v23);
                    v408 = SecretKeyFactory.getInstance(v28);
                    SecretKeyFactory.getInstance(v28) = v408;
                }
                if (8 == 64) {
                    if (v32 == 0) {
                        break;
                    }
                    super.<init>(v32);
                    if ((SecretKeyFactory.getInstance(v28)) == 0) {
                        break;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 != 0) {
                        if (v58 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v407 == 0) {
                            break;
                        }
                        v407.init(2, SecretKeyFactory.getInstance(v28).generateSecret(v32), v58);
                        if (((int)(NativeSupport.raw(52073, v385))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v75 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v385 = v75.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v77 = NewGlobalRef(v385);
                            v63 = sub_46EF4360ED20(env, 52073, v77);
                        }
                        if (((int)(NativeSupport.raw(52076, v384))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v78 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v384 = v78.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v80 = NewGlobalRef(v384);
                            v64 = sub_46EF4360ED20(env, 52076, v80);
                        }
                        if (v63 == 0) {
                            break;
                        }
                        v66 = v63.getBytes(v64);
                        if (v27 == 0) {
                            break;
                        }
                        v68 = v27.doFinal(v66);
                        if ((fu.a(v27.doFinal(v66))) == 0) {
                            break;
                        }
                        if (0 == 255) {
                            v394 = *((&(-1)) + 1);
                        } else {
                            v74 = 0 + 1;
                        }
                        fu.c = v394;
                        if (((int)(NativeSupport.raw(52078, v383))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v85 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v383 = v85.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v87 = NewGlobalRef(v383);
                            v84 = sub_46EF4360ED20(env, 52078, v87);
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
                        v91 = Cipher.getInstance(v84);
                        if (((int)(NativeSupport.raw(52079, v382))) != 0) {
                        } else {
                            __rdtsc();
                            v93 = NativeSupport.newString(&4522052);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v382 = v93.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v95 = NewGlobalRef(v382);
                            v92 = sub_46EF4360ED20(env, 52079, v95);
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
                        v99 = new byte[8];
                        if (v99 == 0) {
                            // goto LABEL_4;
                        }
                        v362 = __PAIR64__((int)(v34 >>> 32), v381);
                        if ((((int)0) >= v99.length) || (((int)0) < 0)) {
                            // goto LABEL_357;
                        }
                        NativeSupport.setByteArrayRegion(v99, (int)0, 1, v362);
                        while (1) {
                            v107 = ((long)(v14 << 8)) >> 56;
                            v362 = (int)(((int)(v107 >>> 32)) >>> 32);
                            v362 = (byte)v107;
                            if (v99 == 0) {
                                // goto LABEL_354;
                            }
                            if ((((int)1) >= v99.length) || (((int)1) < 0)) {
                                // goto LABEL_357;
                            }
                            NativeSupport.setByteArrayRegion(v99, (int)1, 1, v362);
                            if (v74 >= 0xFF) {
                                v404 = Cipher.getInstance(v84);
                                v405 = SecretKeyFactory.getInstance(v92);
                                SecretKeyFactory.getInstance(v92) = v405;
                            } else {
                                ++v74;
                            }
                            v102 = 8 + 8;
                            v380 = 0;
                            if (v102 == 64) {
                                if (v99 == 0) {
                                    // goto LABEL_354;
                                }
                                super.<init>(v99);
                                if ((SecretKeyFactory.getInstance(v92)) == 0) {
                                    // goto LABEL_354;
                                }
                                v116 = new IvParameterSpec();
                                if (v116 != 0) {
                                    if (v116 == 0) {
                                        // goto LABEL_354;
                                    }
                                    super.<init>(new byte[8]);
                                    if (v404 == 0) {
                                        // goto LABEL_354;
                                    }
                                    v404.init(2, SecretKeyFactory.getInstance(v92).generateSecret(v99), v116);
                                    v122 = new byte[8];
                                    if (v122 != 0) {
                                        if (((int)0) >= v122.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)0) < 0) {
                                            // goto LABEL_357;
                                        }
                                        v374 = (int)(SHIBYTE(0xD26BA5EF18269E7A));
                                        NativeSupport.setByteArrayRegion(v122, (int)0, 1, v374);
                                        if (((int)1) >= v122.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)1) < 0) {
                                            // goto LABEL_357;
                                        }
                                        v373 = (int)(SBYTE6(0xD26BA5EF18269E7A));
                                        NativeSupport.setByteArrayRegion(v122, (int)1, 1, v373);
                                        if (((int)2) >= v122.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)2) < 0) {
                                            // goto LABEL_357;
                                        }
                                        v372 = (int)(SBYTE5(0xD26BA5EF18269E7A));
                                        NativeSupport.setByteArrayRegion(v122, (int)2, 1, v372);
                                        v130 = (int)(0xD26BA5EF18269E7A >>> 32);
                                        v130 = SBYTE4(0xD26BA5EF18269E7A);
                                        if (((int)3) >= v122.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)3) < 0) {
                                            // goto LABEL_357;
                                        }
                                        NativeSupport.setByteArrayRegion(v122, (int)3, 1, v130);
                                        v133 = 0xD26BA5EF18269E7A >> 24;
                                        v133 = SBYTE3(0xD26BA5EF18269E7A);
                                        if (((int)4) >= v122.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)4) < 0) {
                                            // goto LABEL_357;
                                        }
                                        NativeSupport.setByteArrayRegion(v122, (int)4, 1, v133);
                                        v136 = 0xD26BA5EF18269E7A >> 16;
                                        v136 = SBYTE2(0xD26BA5EF18269E7A);
                                        if (((int)5) >= v122.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)5) < 0) {
                                            // goto LABEL_357;
                                        }
                                        NativeSupport.setByteArrayRegion(v122, (int)5, 1, v136);
                                        v139 = 0xD26BA5EF18269E7A >> 8;
                                        v139 = SBYTE1(0xD26BA5EF18269E7A);
                                        if (((int)6) >= v122.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)6) < 0) {
                                            // goto LABEL_357;
                                        }
                                        NativeSupport.setByteArrayRegion(v122, (int)6, 1, v139);
                                        if ((((int)7) >= v122.length) || (((int)7) < 0)) {
                                            // goto LABEL_357;
                                        }
                                        NativeSupport.setByteArrayRegion(v122, (int)7, 1, &0xD26BA5EF18269E7A);
                                        if (v91 == 0) {
                                            // goto LABEL_354;
                                        }
                                        v145 = v91.doFinal(v122);
                                        if ((v91.doFinal(v122)) == 0) {
                                            // goto LABEL_354;
                                        }
                                        v146 = v91.doFinal(v122).length;
                                        if (((int)0) >= v146) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)0) < 0) {
                                            // goto LABEL_357;
                                        }
                                        v147 = GetPrimitiveArrayCritical(v145, 0);
                                        ReleasePrimitiveArrayCritical(v145, v147, 2);
                                        if (((int)1) >= v145.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)1) < 0) {
                                            // goto LABEL_357;
                                        }
                                        v149 = GetPrimitiveArrayCritical(v145, 0);
                                        ReleasePrimitiveArrayCritical(v145, v149, 2);
                                        if (((int)2) >= v145.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)2) < 0) {
                                            // goto LABEL_357;
                                        }
                                        v151 = GetPrimitiveArrayCritical(v145, 0);
                                        ReleasePrimitiveArrayCritical(v145, v151, 2);
                                        if (((int)3) >= v145.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)3) < 0) {
                                            // goto LABEL_357;
                                        }
                                        v153 = GetPrimitiveArrayCritical(v145, 0);
                                        ReleasePrimitiveArrayCritical(v145, v153, 2);
                                        if (((int)4) >= v145.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)4) < 0) {
                                            // goto LABEL_357;
                                        }
                                        v155 = GetPrimitiveArrayCritical(v145, 0);
                                        ReleasePrimitiveArrayCritical(v145, v155, 2);
                                        if (((int)5) >= v145.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)5) < 0) {
                                            // goto LABEL_357;
                                        }
                                        v157 = GetPrimitiveArrayCritical(v145, 0);
                                        ReleasePrimitiveArrayCritical(v145, v157, 2);
                                        if (((int)6) >= v145.length) {
                                            // goto LABEL_357;
                                        }
                                        if (((int)6) < 0) {
                                            // goto LABEL_357;
                                        }
                                        v159 = GetPrimitiveArrayCritical(v145, 0);
                                        ReleasePrimitiveArrayCritical(v145, v159, 2);
                                        if ((((int)7) >= v145.length) || (((int)7) < 0)) {
                                            // goto LABEL_357;
                                        }
                                        v161 = GetPrimitiveArrayCritical(v145, 0);
                                        ReleasePrimitiveArrayCritical(v145, v161, 2);
                                        if (((int)(v380 - 255)) <= 0xFFFFFEFF) {
                                        }
                                        if (((int)(NativeSupport.raw(52082, v365))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_4;
                                            }
                                            v164 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v166 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v166[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v166[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v166[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_4;
                                            }
                                            v173 = MethodType.methodType();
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
                                            v366 = v164.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v178 = new Class[2];
                                            if (Long.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v178[0] = Long.TYPE;
                                            v178[1] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v186 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v188 = new Object[3];
                                            v188[0] = v164;
                                            v188[1] = "\u00f0";
                                            v188[2] = v186;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_4;
                                            }
                                            v365 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v365 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v194 = NewGlobalRef(v365);
                                            v365 = sub_46EF4360ED20(env, 52082, v194);
                                        }
                                        v196 = new Object[2];
                                        v201 = Long.valueOf();
                                        v196[0] = v201;
                                        v202 = Long.valueOf();
                                        v196[1] = v202;
                                        v205 = InternalUtil.invokeSpread();
                                        if (((int)(NativeSupport.raw(52084, v365))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_4;
                                            }
                                            v207 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v209 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v209[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v209[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v209[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_4;
                                            }
                                            v216 = MethodType.methodType();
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
                                            v380 = v207.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v221 = new Class[4];
                                            if (Long.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v221[0] = Long.TYPE;
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v221[1] = Object.class;
                                            v221[2] = Long.TYPE;
                                            v221[3] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v232 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v234 = new Object[3];
                                            v234[0] = v207;
                                            v234[1] = "U";
                                            v234[2] = v232;
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_4;
                                            }
                                            v365 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v365 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v238 = NewGlobalRef(v365);
                                            v365 = sub_46EF4360ED20(env, 52084, v238);
                                        }
                                        v240 = new Object[4];
                                        v245 = Long.valueOf();
                                        v240[0] = v245;
                                        v240[1] = v205;
                                        v247 = Long.valueOf();
                                        v240[2] = v247;
                                        v248 = Long.valueOf();
                                        v240[3] = v248;
                                        v252 = InternalUtil.invokeSpread();
                                        fu.k = v252;
                                        if (((int)(NativeSupport.raw(52085, v365))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_4;
                                            }
                                            v257 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v259 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v259[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v259[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v259[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_4;
                                            }
                                            v266 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.findStatic == 0) {
                                                // goto LABEL_4;
                                            }
                                            v366 = v257.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v271 = new Class[2];
                                            if (Long.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v271[0] = Long.TYPE;
                                            v271[1] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v279 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v281 = new Object[3];
                                            v281[0] = v257;
                                            v281[1] = "\u00f0";
                                            v281[2] = v279;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_4;
                                            }
                                            v365 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v365 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v287 = NewGlobalRef(v365);
                                            v365 = sub_46EF4360ED20(env, 52085, v287);
                                        }
                                        v289 = new Object[2];
                                        v294 = Long.valueOf();
                                        v289[0] = v294;
                                        v295 = Long.valueOf();
                                        v289[1] = v295;
                                        v299 = InternalUtil.invokeSpread();
                                        if (((int)(NativeSupport.raw(52086, v365))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_4;
                                            }
                                            v301 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v303 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v303[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v303[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v303[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_4;
                                            }
                                            v310 = MethodType.methodType();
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
                                            v366 = v301.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v315 = new Class[4];
                                            if (Long.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v315[0] = Long.TYPE;
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v315[1] = Object.class;
                                            v315[2] = Long.TYPE;
                                            v315[3] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v326 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v328 = new Object[3];
                                            v328[0] = v301;
                                            v328[1] = "U";
                                            v328[2] = v326;
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_4;
                                            }
                                            v365 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v365 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v332 = NewGlobalRef(v365);
                                            v365 = sub_46EF4360ED20(env, 52086, v332);
                                        }
                                        v334 = new Object[4];
                                        v339 = Long.valueOf();
                                        v334[0] = v339;
                                        v334[1] = v299;
                                        v341 = Long.valueOf();
                                        v334[2] = v341;
                                        v342 = Long.valueOf();
                                        v334[3] = v342;
                                        v346 = InternalUtil.invokeSpread();
                                        fu.I = v346;
                                    }
                                }
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_354:
            // goto LABEL_355;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
