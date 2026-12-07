package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/aW
public class aW extends Enum {

    public static aW k; // La/aW;
    public static aW c; // La/aW;
    public static aW y; // La/aW;
    public static aW L; // La/aW;
    public static aW s; // La/aW;
    public static aW l; // La/aW;
    public static aW F; // La/aW;
    private int P; // I
    private static aW[] z; // [La/aW;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    // native EA: 0x46ef360ddca0  (()[La/aW;)
    // lift confidence: medium
    public static aW[] values() {
            long v7;

        if (aW.z == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = aW.z.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef360dde60  ((Ljava/lang/String;)La/aW;)
    // lift confidence: high
    public static aW valueOf(String arg0) {
        if ((aW.class != 0) && ((Enum.valueOf(aW.class, arg0) instanceof aW) == 0)) {
        }
            return null;
    }

    // native EA: 0x46ef360ddfb0  ((I)La/aW;)
    // lift confidence: low
    public static aW s(int arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            int v24;
            int v25;
            int v30;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v72;
            long v74;
            long v76;
            long v79;
            long v80;
            long v84;
            long v85;
            long v91;
            long v92;
            long v96;
            long v98;
            long v99;
            long v101;
            long v102;
            byte v106;
            long v108;
            long v115;
            long v117;
            long v122;
            long v123;
            long v128;
            long v130;
            long v134;
            long v135;
            long v137;
            long v139;
            long v140;
            long v146;
            long v147;
            long v151;
            long v153;
            long v154;
            long v156;
            long v159;
            long v165;
            long v166;
            long v170;
            long v173;
            long v175;
            long v182;
            long v187;
            long v190;
            long v198;
            long v200;
            long v206;
            long v209;
            long v210;
            long v213;
            long v217;
            long v219;
            long v224;
            long v225;
            long v230;
            long v232;
            long v236;
            long v237;
            long v239;
            long v241;
            long v243;
            long v249;
            long v252;
            long v258;
            long v261;
            long v265;
            long v268;
            long v269;
            long v270;

        if (aW.class == 0) {
            // goto LABEL_4;
        }
        if (aW.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(59197, v269))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v37 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v39 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v39[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v39[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v39[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v46 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v268 = v37.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v51 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v60 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "n";
            v62[2] = v60;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v269 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v269 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v68 = NewGlobalRef(v269);
            v269 = sub_46EF4360ED20(a1, 59197, v68);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v9 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v14 = Long.valueOf();
        v9[0] = v14;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v9[1] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (v23 == 0) {
            // label LABEL_155:
            // label LABEL_156:
            // goto LABEL_4;
        }
        v270 = v23.length;
        if (((int)v270) > 0) {
            while (1) {
                v268 = 0;
                if (v23 == 0) {
                    // goto LABEL_155;
                }
                if (0 >= v23.length) {
                    // goto LABEL_156;
                }
                if (v19 == 0) {
                    // goto LABEL_67;
                }
                if (aW.class == 0) {
                    break;
                }
                if (self.w == 0) {
                    // goto LABEL_75;
                }
                if (v23[0] == 0) {
                    v79 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_75:
                        v80 = NativeSupport.exceptionOccurred();
                    } else {
                        v80 = NativeSupport.raw(a1);
                    }
                    v76 = env;
                    if ((NativeSupport.raw(a1, v80, Pl.class)) != 0) {
                        // label LABEL_78:
                        if (((int)(NativeSupport.raw(59198, v269))) != 0) {
                            // goto LABEL_79;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_97;
                        }
                        if (lookup == 0) {
                            // goto LABEL_97;
                        }
                        v101 = Object.lookup();
                        // goto LABEL_97;
                        v84 = env;
                        if (Class.class == 0) {
                            // goto LABEL_122;
                        }
                        v108 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v84 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_122;
                        }
                        NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
                        v84 = env;
                        if (String.class == 0) {
                            // goto LABEL_122;
                        }
                        NativeSupport.raw(a1, v108, 1, String.class);
                        v84 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_122;
                        }
                        NativeSupport.raw(a1, v108, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_97;
                        }
                        v115 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_97;
                        }
                        // goto LABEL_97;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_97;
                        }
                        v117 = env;
                        if (self.findStatic == 0) {
                            v99 = NativeSupport.raw(a1);
                            // goto LABEL_123;
                        }
                        v261 = NativeSupport.raw(a1, aBxes);
                        v101.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_97;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_223;
                        }
                        v122 = env;
                        if (Class.class == 0) {
                            // goto LABEL_236;
                        }
                        v123 = NativeSupport.raw(a1, 3, Class.class, 0, v261, v115);
                        v122 = env;
                        if (Object.class == 0) {
                            // goto LABEL_236;
                        }
                        NativeSupport.raw(a1, v123, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_121;
                        }
                        v128 = env;
                        if (Long.TYPE != 0) {
                            v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v123[1] = v130;
                            v123[2] = Long.TYPE;
                            // label LABEL_121:
                            // goto LABEL_237;
                            v122 = env;
                            v243 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
                            v243[0] = v101;
                            v243[1] = "n";
                            v243[2] = v134;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_121;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_121;
                            }
                            v269 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_121;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_121;
                            }
                            v269 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_121;
                            }
                            v249 = NewGlobalRef(v269);
                            v269 = sub_46EF4360ED20(a1, 59198, v249);
                            // label LABEL_79:
                            v84 = env;
                            v85 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v85[0] = v80;
                            v91 = Long.valueOf();
                            v85[1] = v91;
                            v92 = Long.valueOf();
                            v85[2] = v92;
                            v96 = InternalUtil.invokeSpread();
                            v98 = env;
                            if (NativeSupport.hasException()) {
                                v99 = NativeSupport.raw(a1);
                                // goto LABEL_123;
                            }
                            if ((NativeSupport.raw(a1)) == 0) {
                                if (v96 != 0) {
                                    Throw(v96);
                                    // goto LABEL_97;
                                }
                                v239 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_97;
                                v99 = NativeSupport.raw(a1);
                                // label LABEL_123:
                                v137 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_189;
                                }
                                v106 = NativeSupport.raw(a1, v99, Pl.class);
                                // label LABEL_125:
                                if (v106 == 0) {
                                    // goto LABEL_190;
                                }
                                // label LABEL_126:
                                if (((int)(NativeSupport.raw(59199, v269))) != 0) {
                                    // goto LABEL_127;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_141;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_141;
                                }
                                v156 = Object.lookup();
                                // goto LABEL_141;
                                v209 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_210;
                                }
                                v210 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v209 = env;
                                // label LABEL_210:
                                v154 = NativeSupport.raw(a1);
                                // goto LABEL_142;
                                NativeSupport.raw(a1, v210, 2, v213);
                                if (methodType == 0) {
                                    // goto LABEL_141;
                                }
                                v217 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_141;
                                }
                                // goto LABEL_141;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_141;
                                }
                                v219 = env;
                                if (self.findStatic == 0) {
                                    v154 = NativeSupport.raw(a1);
                                    // goto LABEL_142;
                                }
                                v265 = NativeSupport.raw(a1, aBxes);
                                v156.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_141;
                                }
                                v224 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_245;
                                }
                                v225 = NativeSupport.raw(a1, 3, Class.class, 0, v265, v217);
                                v224 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_245;
                                }
                                NativeSupport.raw(a1, v225, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_209;
                                }
                                v230 = env;
                                if (Long.TYPE != 0) {
                                    v232 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v225[1] = v232;
                                    v225[2] = Long.TYPE;
                                    // label LABEL_209:
                                    // goto LABEL_246;
                                    v224 = env;
                                    v252 = NativeSupport.raw(a1, 3, Object.class, 0, v225);
                                    v252[0] = v156;
                                    v252[1] = "n";
                                    v252[2] = v236;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_209;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_209;
                                    }
                                    v269 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_209;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_209;
                                    }
                                    v269 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_209;
                                    }
                                    v258 = NewGlobalRef(v269);
                                    v269 = sub_46EF4360ED20(a1, 59199, v258);
                                    // label LABEL_127:
                                    v139 = env;
                                    v140 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v140[0] = v99;
                                    v146 = Long.valueOf();
                                    v140[1] = v146;
                                    v147 = Long.valueOf();
                                    v140[2] = v147;
                                    v151 = InternalUtil.invokeSpread();
                                    v153 = env;
                                    if (NativeSupport.hasException()) {
                                        v154 = NativeSupport.raw(a1);
                                        // goto LABEL_142;
                                    }
                                    if ((NativeSupport.raw(a1)) == 0) {
                                        if (v151 != 0) {
                                            Throw(v151);
                                            // goto LABEL_141;
                                        }
                                        v241 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_141;
                                        v154 = NativeSupport.raw(a1);
                                        // label LABEL_142:
                                        v137 = env;
                                        if ((NativeSupport.raw(a1, v154, Pl.class)) != 0) {
                                            // goto LABEL_144;
                                        }
                                        // label LABEL_190:
                                        Throw(v154);
                                        // goto LABEL_4;
                                        // label LABEL_189:
                                        NativeSupport.raw(a1);
                                        // goto LABEL_190;
                                    }
                                    // label LABEL_141:
                                    v154 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_142;
                                    v74 = NativeSupport.raw(a1);
                                    v137 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_189;
                                    }
                                    if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
                                        // goto LABEL_190;
                                    }
                                    // label LABEL_144:
                                    if (((int)(NativeSupport.raw(59200, v269))) != 0) {
                                        // label LABEL_145:
                                        v159 = new Object[3];
                                        v159[0] = v74;
                                        v165 = Long.valueOf();
                                        v159[1] = v165;
                                        v166 = Long.valueOf();
                                        v159[2] = v166;
                                        v170 = InternalUtil.invokeSpread();
                                        if (v170 == 0) {
                                            // goto LABEL_155;
                                        }
                                        // label LABEL_224:
                                        Throw(v170);
                                    } else {
                                        v173 = Object.lookup();
                                        v175 = new Class[3];
                                        v175[0] = MethodHandles.Lookup.class;
                                        v175[1] = String.class;
                                        v175[2] = MethodType.class;
                                        v182 = MethodType.methodType();
                                        v173.findStatic();
                                        v187 = new Class[3];
                                        v190 = env;
                                        NativeSupport.raw(a1, v187, 0, Object.class);
                                        v187[1] = Long.TYPE;
                                        v187[2] = Long.TYPE;
                                        v198 = MethodType.methodType();
                                        v200 = new Object[3];
                                        v200[0] = v173;
                                        v200[1] = "n";
                                        v200[2] = v198;
                                        v269 = InternalUtil.invokeMethodHandle();
                                        v269 = InternalUtil.spreadOf();
                                        v206 = NewGlobalRef(v269);
                                        v269 = sub_46EF4360ED20(a1, 59200, v206);
                                        // goto LABEL_145;
                                    }
                                    // goto LABEL_4;
                                    // label LABEL_245:
                                    v237 = NativeSupport.raw(a1);
                                } else {
                                    v237 = NativeSupport.raw(a1);
                                }
                                // label LABEL_246:
                                if ((v237 instanceof v187) == 0) {
                                    // goto LABEL_190;
                                }
                                // goto LABEL_144;
                                // label LABEL_223:
                                v170 = NativeSupport.exceptionOccurred();
                                // goto LABEL_224;
                            }
                            // label LABEL_97:
                            v99 = NativeSupport.exceptionOccurred();
                            // goto LABEL_123;
                            // label LABEL_122:
                            v99 = NativeSupport.raw(a1);
                            // goto LABEL_123;
                            // label LABEL_236:
                            v135 = NativeSupport.raw(a1);
                        } else {
                            v135 = NativeSupport.raw(a1);
                        }
                        // label LABEL_237:
                        v102 = env;
                    } else {
                        v102 = env;
                    }
                    v106 = NativeSupport.raw(a1, v135, Pl.class);
                    // goto LABEL_125;
                    // label LABEL_90:
                    NativeSupport.raw(a1);
                    // goto LABEL_190;
                }
                v30 = v23[0].w();
                if (NativeSupport.hasException()) {
                    // goto LABEL_75;
                }
                if (v30 == arg0) {
                    if (0 == 0) {
                        return null;
                    }
                    v72 = env;
                    // label LABEL_93:
                    NativeSupport.raw(a1, v23[0]);
                    return null;
                }
                if (((int)v187) >= 0xFF) {
                } else {
                    v24 = v187 + 1;
                }
                if (Long.TYPE == (++v25)) {
                    // goto LABEL_35;
                }
            }
            v74 = NativeSupport.exceptionOccurred();
            v76 = env;
            if ((NativeSupport.raw(a1, v74, Pl.class)) != 0) {
                // goto LABEL_78;
            }
            if ((v74 instanceof Pl) != 0) {
                // goto LABEL_126;
            }
            // goto LABEL_190;
            // goto LABEL_90;
        }
        // label LABEL_35:
        if (aW.class == 0) {
            // goto LABEL_4;
        }
        if (aW.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_67:
        if (0 != 0) {
            v72 = env;
            // goto LABEL_93;
        }
    }

    // native EA: 0x46ef360e09f0  (()I)
    // lift confidence: high
    public int w() {
            return self.P;
    }

    public aW(String arg0, int arg1, int arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef360e0af0  (([Ljava/lang/Object;)[La/aW;)
    // lift confidence: low
    private static aW[] X(Object[] arg0) {
            byte v7;
            long v14;
            long v18;
            long v22;
            long v26;
            int v28;
            long v33;
            long v53;
            long v57;
            long v61;
            long v65;
            int v67;
            long v77;
            long v79;
            long v82;
            long v87;
            long v95;
            long v102;
            long v104;
            long v110;
            long v116;
            long v119;
            long v124;
            long v132;
            long v139;
            long v141;
            long v147;
            Object[] v151 = new Object[4];
            long v152;
            long v154;
            long v155;

        if (arg0 == 0) {
            // label LABEL_65:
            // goto LABEL_68;
        }
        if (arg0.length <= 0) {
            // goto LABEL_68;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_68:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_65;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(59201, v155))) == 0) {
            v77 = Object.lookup();
            return null;
            v79 = new Class[3];
            v82 = env;
            NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v87 = MethodType.methodType();
            v152 = v77.findStatic();
            v95 = new Class[2];
            v95[0] = Integer.TYPE;
            v95[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v77;
            v104[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v104[2] = v102;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 59201, v110);
        }
        v14 = new Object[2];
        v18 = Integer.valueOf();
        v14[0] = v18;
        v22 = Long.valueOf();
        v14[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v28 = v26.intValue();
        if (v28 < 0) {
            sub_46EF43746ED0(stack, v28);
            if (v151[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
        } else {
            v33 = new aW[v28];
            if (v33 != 0) {
                v33[0] = aW.k;
                v33[1] = aW.c;
                v33[2] = aW.y;
                v33[3] = aW.L;
                v33[4] = aW.s;
                v33[5] = aW.l;
                if (((int)(NativeSupport.raw(59202, v155))) == 0) {
                    v154 = Object.lookup();
                    return null;
                    v116 = new Class[3];
                    v119 = env;
                    NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
                    v116[1] = String.class;
                    v116[2] = MethodType.class;
                    v124 = MethodType.methodType();
                    v154 = v154.findStatic();
                    v132 = new Class[2];
                    v132[0] = Integer.TYPE;
                    v132[1] = Long.TYPE;
                    v139 = MethodType.methodType();
                    v141 = new Object[3];
                    v141[0] = v154;
                    v141[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v141[2] = v139;
                    v155 = InternalUtil.invokeMethodHandle();
                    v155 = InternalUtil.spreadOf();
                    v147 = NewGlobalRef(v155);
                    v155 = sub_46EF4360ED20(a1, 59202, v147);
                }
                v53 = new Object[2];
                v57 = Integer.valueOf();
                v53[0] = v57;
                v61 = Long.valueOf();
                v53[1] = v61;
                v65 = InternalUtil.invokeSpread();
                v67 = v65.intValue();
                v33[v67] = aW.F;
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef360e25c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef360e25d0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef360e2d60  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7957;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (aW.d == 0) {
            // goto LABEL_206;
        }
        v158 = aW.d.get(v9);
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
        if (aW.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= aW.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(aW.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(aW.b, v40, 2);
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
        if (aW.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = aW.e.get(v158);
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
            if (((int)(NativeSupport.raw(59203, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 59203, v119);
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
            if (((int)(NativeSupport.raw(59204, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 59204, v125);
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
                        if (((int)(NativeSupport.raw(59205, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x570061002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 59205, v155);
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
            if (aW.class == 0) {
                // goto LABEL_185;
            }
            if (aW.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (aW.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, aW.class, aW.e);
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
        if (aW.d == 0) {
            // goto LABEL_206;
        }
        v158 = aW.d.putIfAbsent(v9);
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

    // native EA: 0x46ef360e5040  ((IJIIJ)I)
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

    // native EA: 0x46ef360e5140  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = aW.a(v73);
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

    // native EA: 0x46ef360e5d40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (aW.class == 0) {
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
        if (((int)(NativeSupport.raw(59206, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 59206, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(59207, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 59207, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(59208, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 59208, v86);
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

    // native EA: 0x46ef360e6fb0  ((JJ)I)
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
        if (aW.class == 0) {
            // goto LABEL_138;
        }
        if (aW.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (aW.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= aW.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (aW.g[0] != 0) {
            // goto LABEL_7;
        }
        if (aW.class == 0) {
            // goto LABEL_138;
        }
        if (aW.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (aW.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= aW.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((aW.f[0] != 0) && ((aW.f[0] instanceof String) != 0)) {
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
                    v62 = ((-43) + ((v5 >> 35) & 0x7F)) + ((((-43) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = aW.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (aW.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = aW.f[0].toCharArray();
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
                        if (aW.class == 0) {
                            break;
                        }
                        if (aW.g == 0) {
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
                        if (aW.g == 0) {
                            // goto LABEL_135;
                        }
                        aW.g[(int)v6] = v50;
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

    // native EA: 0x46ef360e7e70  (()V)
    // lift confidence: low
    private static void a() {
            long v12;
            long v14;
            long v16;
            long v18;
            long v19;
            long v21;
            long v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v35;
            long v36;
            long v37;
            long v38;
            long v39;
            long v40;
            long v41;
            Object[] v52 = new Object[4];
            Object[] v55 = new Object[4];
            Object[] v56 = new Object[8];
            Object[] v58 = new Object[9];

        if (((int)(NativeSupport.raw(59209, v41))) != 0) {
            if (aW.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0x4E0069001E0056);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 59209, v14);
            if (aW.f != 0) {
                // label LABEL_7:
                aW.f[0] = v41;
                if (((int)(NativeSupport.raw(59210, v40))) != 0) {
                } else {
                    __rdtsc();
                    v16 = NativeSupport.newString(&0x3F0047006F0001);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 59210, v18);
                }
                aW.f[1] = v40;
                if (((int)(NativeSupport.raw(59211, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x1000350026004E);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 59211, v21);
                }
                aW.f[2] = v39;
                if (((int)(NativeSupport.raw(59212, v38))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v22 = NativeSupport.newString(stack);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 59212, v24);
                }
                aW.f[3] = v38;
                if (((int)(NativeSupport.raw(59213, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 59213, v27);
                }
                aW.f[4] = v37;
                if (((int)(NativeSupport.raw(59214, v36))) != 0) {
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
                    v28 = NativeSupport.newString(stack);
                    v36 = v28.intern();
                    v30 = NewGlobalRef(v36);
                    v36 = sub_46EF4360ED20(env, 59214, v30);
                }
                aW.f[5] = v36;
                if (((int)(NativeSupport.raw(59215, v35))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 59215, v33);
                }
                aW.f[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef360e8950  ((JJ)Ljava/lang/Class;)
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

        v53 = aW.a(arg0);
        v54 = v53;
        if (aW.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= aW.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((aW.f[0] == 0) || (v15 = aW.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((aW.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (aW.class == 0) {
            // goto LABEL_41;
        }
        if (aW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (aW.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, aW.class, aW.g);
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
        if (aW.class == 0) {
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
        if (aW.class == 0) {
            // goto LABEL_41;
        }
        if (aW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, aW.class, aW.f);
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

    // native EA: 0x46ef360e9130  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef360e95b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (aW.class == 0) {
            // goto LABEL_4;
        }
        if (aW.a == 0) {
            // goto LABEL_4;
        }
        v30 = aW.a(arg0);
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
                if (aW.class == 0) {
                    // goto LABEL_4;
                }
                if (aW.b == 0) {
                    // goto LABEL_4;
                }
                v30 = aW.b(v30);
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

    // native EA: 0x46ef360e9990  ((JJ)Ljava/lang/reflect/Field;)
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

        if (aW.class == 0) {
            // goto LABEL_4;
        }
        if (aW.a == 0) {
            // goto LABEL_4;
        }
        v150 = aW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (aW.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (aW.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= aW.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (aW.f[0] != 0) {
            v16 = aW.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (aW.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (aW.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < aW.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (aW.g[0] != 0) {
                        v150 = aW.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (aW.g[0] != 0) {
                            v150 = aW.g[0].substring(v151);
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
                            if (aW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (aW.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = aW.b(v150);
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
                            if (aW.g[0] != 0) {
                                v150 = aW.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (aW.g[0] != 0) {
                                    v150 = aW.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (aW.g[0] != 0) {
                                        v150 = aW.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = aW.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (aW.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = aW.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (aW.f == 0) {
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
                                                if (aW.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                aW.f[(int)v151] = v124;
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
                                                        if (aW.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (aW.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = aW.b(v150);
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
                                            if (aW.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = aW.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(59216, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 59216, v94);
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
                                                if (((int)(NativeSupport.raw(59217, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 59217, v148);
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
                                            if (aW.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = aW.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = aW.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (aW.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (aW.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = aW.b(&0x112890CFFD5B4);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = aW.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (aW.class == 0) {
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
        v108 = aW.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (aW.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = aW.f[0].getKey();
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

    // native EA: 0x46ef360eb970  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef360ec0f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (aW.class == 0) {
            // goto LABEL_4;
        }
        if (aW.a == 0) {
            // goto LABEL_4;
        }
        v37 = aW.a(arg0);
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
                if (aW.class == 0) {
                    // goto LABEL_4;
                }
                if (aW.b == 0) {
                    // goto LABEL_4;
                }
                v37 = aW.b(v37);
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

    // native EA: 0x46ef360ec550  ((JJ)Ljava/lang/reflect/Method;)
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

        if (aW.class == 0) {
            // goto LABEL_4;
        }
        if (aW.a == 0) {
            // goto LABEL_4;
        }
        v315 = aW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (aW.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (aW.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= aW.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((aW.f[0] == 0) || (v16 = aW.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = aW.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (aW.f[0] != 0) {
                v315 = aW.f[0].getKey();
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
        if (aW.class == 0) {
            // goto LABEL_4;
        }
        if (aW.b == 0) {
            // goto LABEL_4;
        }
        v315 = aW.b(v315);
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
                if (aW.class == 0) {
                    // goto LABEL_4;
                }
                if (aW.b == 0) {
                    // goto LABEL_4;
                }
                v315 = aW.b(v315);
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
        if (aW.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (aW.a == 0) {
                // goto LABEL_4;
            }
            v315 = aW.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(59218, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 59218, v105);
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
                v315 = aW.b(&0x112890CFFD5B4);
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
                            if (aW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (aW.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = aW.b(v315);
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
                        if (aW.f == 0) {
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
                        if (aW.f == 0) {
                            // goto LABEL_289;
                        }
                        aW.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(59219, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 59219, v172);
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
                        if (((int)(NativeSupport.raw(59220, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 59220, v197);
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
                        if (aW.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = aW.f[0].getName();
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
                        if (aW.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = aW.f[0].getName();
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
                                if (((int)(NativeSupport.raw(59221, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 59221, v223);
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
                        if (aW.class == 0) {
                            // goto LABEL_4;
                        }
                        if (aW.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = aW.b(&0x112890CFFD5B4);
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
            if (aW.class == 0) {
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

    // native EA: 0x46ef360efa70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 200)) > 0x13) || (, !(_bittest(&786433, (int)(v139 + 56))))) {
            if (((int)v139) != 82) {
                if (aW.class == 0) {
                    // goto LABEL_19;
                }
                if (aW.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (aW.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, aW.class, aW.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (aW.f == 0) {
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
                v139 = NativeSupport.raw(a1, aW.class, aW.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (aW.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, aW.class, aW.a, arg4);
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
                                    if (v139 == 110) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 122) {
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
        if (aW.class == 0) {
            // goto LABEL_19;
        }
        if (aW.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, aW.class, aW.c, arg4);
        v20 = env;
        if (aW.f == 0) {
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
        v139 = NativeSupport.raw(a1, aW.class, aW.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (aW.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, aW.class, aW.a, arg4);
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
                            case 82:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 218:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 219:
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
        if (((int)(NativeSupport.raw(59222, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 59222, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(59223, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 59223, v111);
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
        if (((int)(NativeSupport.raw(59224, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 59224, v114);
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

    // native EA: 0x46ef360f1880  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = aW.a(arg0);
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

    // native EA: 0x46ef360f1f00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (aW.class == 0) {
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
        if (aW.class == 0) {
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
        if (((int)(NativeSupport.raw(59225, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 59225, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(59226, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 59226, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(59227, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 59227, v79);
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
            super.<init>(v86, aW.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef360f30b0  (()V)
    // lift confidence: low
    private static void _02f9e1bcdc4502e5a0026b433e4ce999() {
            long v14;
            long v23;
            long v27;
            long v28;
            long v32;
            long v40;
            long v42;
            long v43;
            long v45;
            int v46;
            long v56;
            long v63;
            long v65;
            int v66;
            int v70;
            int v72;
            int v73;
            long v74;
            int v77;
            long v78;
            long v87;
            long v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v100;
            long v101;
            int v102;
            int v107;
            int v111;
            int v112;
            int v113;
            long v114;
            long v116;
            int v118;
            long v119;
            int v122;
            int v124;
            int v125;
            long v126;
            long v128;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v144;
            long v145;
            long v147;
            long v151;
            long v154;
            int v155;
            long v163;
            int v167;
            long v177;
            long v182;
            long v184;
            long v185;
            long v187;
            int v194;
            long v197;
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
            long v219;
            long v220;
            long v228;
            long v231;
            long v234;
            long v237;
            long v243;
            int v244;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            int v268;
            int v275;
            int v278;
            long v284;
            long v290;
            long v298;
            int v299;
            long v302;
            int v303;
            long v306;
            int v307;
            long v310;
            int v311;
            long v314;
            int v315;
            long v318;
            int v319;
            long v321;
            long v323;
            long v330;
            long v339;
            long v346;
            long v348;
            long v354;
            long v356;
            long v360;
            long v364;
            long v368;
            long v371;
            long v373;
            long v380;
            long v388;
            long v395;
            long v397;
            long v401;
            long v403;
            long v407;
            long v411;
            long v415;
            long v426;
            long v440;
            long v443;
            long v444;
            long v446;
            long v461;
            long v462;
            long v463;
            int v464;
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
            long v503;
            long v504;
            long v528;
            int v529;
            long v531;
            int v532;
            Object[] v533 = new Object[2];
            Object[] v535 = new Object[2];
            Object[] v537 = new Object[4];
            Object[] v539 = new Object[6];
            Object[] v541 = new Object[4];
            Object[] v542 = new Object[6];
            Object[] v543 = new Object[25];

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
            // goto LABEL_453;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.yE == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (aW.class == 0) {
            // goto LABEL_4;
        }
        if (aW.a == 0) {
            // goto LABEL_4;
        }
        aW.a = odd.yE(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = aW.a ^ 0x6AD6BBF50B74;
        v503 = aW.a ^ 0x58646A575F9;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (aW.f == 0) {
            // goto LABEL_4;
        }
        aW.f = new Object[(int)7];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (aW.g == 0) {
            // goto LABEL_4;
        }
        aW.g = new String[(int)7];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (aW.a == 0) {
            // goto LABEL_4;
        }
        aW.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(59228, v474))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v474 = v40.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v42 = NewGlobalRef(v474);
            v23 = sub_46EF4360ED20(env, 59228, v42);
        }
        v27 = Cipher.getInstance(v23);
        if (((int)(NativeSupport.raw(59229, v473))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v473 = v43.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v45 = NewGlobalRef(v473);
            v28 = sub_46EF4360ED20(env, 59229, v45);
        }
        v32 = new byte[8];
        if (v32 != 0) {
            v443 = HIBYTE(aW.a);
            v463 = SHIBYTE(aW.a);
            v440 = (int)(SHIBYTE(aW.a));
            if ((((int)0) >= v32.length) || (((int)0) < 0)) {
                // label LABEL_456:
                // label LABEL_454:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v32, (int)0, 1, v440);
            while (1) {
                v440 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v32 == 0) {
                    break;
                }
                if ((((int)1) >= v32.length) || (((int)1) < 0)) {
                    // goto LABEL_456;
                }
                NativeSupport.setByteArrayRegion(v32, (int)1, 1, v440);
                if (0 < 0xFF) {
                    v46 = 0 + 1;
                } else {
                    v531 = Cipher.getInstance(v23);
                    v532 = SecretKeyFactory.getInstance(v28);
                    SecretKeyFactory.getInstance(v28) = v532;
                }
                if (8 == 64) {
                    if (v32 == 0) {
                        break;
                    }
                    super.<init>(v32);
                    if ((SecretKeyFactory.getInstance(v28)) == 0) {
                        break;
                    }
                    v56 = new IvParameterSpec();
                    if (v56 != 0) {
                        if (v56 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v531 == 0) {
                            break;
                        }
                        v531.init(2, SecretKeyFactory.getInstance(v28).generateSecret(v32), v56);
                        v63 = new String[(int)7];
                        if (v63 != 0) {
                            if (((int)(NativeSupport.raw(59230, v472))) != 0) {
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
                                v126 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v472 = v126.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v128 = NewGlobalRef(v472);
                                v65 = sub_46EF4360ED20(env, 59230, v128);
                            }
                            v66 = sub_46EF4360F510(env, v65);
                            // label LABEL_83:
                            v444 = 0;
                            v77 = (-1) + 1;
                            v78 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v78 = (16 + (-1)) + 1;
                            if (v65 == 0) {
                                break;
                            }
                            while (1) {
                                v465 = 0;
                                v446 = v66;
                                v87 = v65.substring((-1) + 1, v78);
                                if (((int)(NativeSupport.raw(59232, v470))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v470 = v89.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v91 = NewGlobalRef(v470);
                                    v88 = sub_46EF4360ED20(env, 59232, v91);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v87 == 0) {
                                    // goto LABEL_453;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v93 = v87.getBytes(v88);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v27 == 0) {
                                    // goto LABEL_453;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v95 = v27.doFinal(v93);
                                if (aW.class == 0) {
                                    break;
                                }
                                if (aW.a == 0) {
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
                                if ((aW.a(v27.doFinal(v93))) == 0) {
                                    // goto LABEL_453;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v101 = aW.a(v27.doFinal(v93)).intern();
                                if (v444 >= 0xFF) {
                                    v100 = -1;
                                } else {
                                    v102 = v444 + 1;
                                }
                                v462 = v102;
                                if (((int)v100) != 0) {
                                    if (v63 == 0) {
                                        // goto LABEL_453;
                                    }
                                    v63[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v77 + 16) < ((int)v446)) {
                                        v122 = v77 + 16;
                                        if (v65 == 0) {
                                            // goto LABEL_453;
                                        }
                                        v124 = v465 + 1;
                                        v125 = v65.charAt(v77 + 16);
                                        v70 = v462 + 1;
                                        v72 = v65.charAt(v77 + 16);
                                        v73 = v465 + 1;
                                        if (((int)v462) == 255) {
                                        }
                                        // goto LABEL_83;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(59231, v471))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v114 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v471 = v114.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v116 = NewGlobalRef(v471);
                                        v74 = sub_46EF4360ED20(env, 59231, v116);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v112 = sub_46EF4360F510(env, v74);
                                } else {
                                    if (v63 == 0) {
                                        // goto LABEL_453;
                                    }
                                    v63[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if ((v77 + 16) >= ((int)v446)) {
                                        if (HashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v131 = new HashMap();
                                        if (v131 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v131 == 0) {
                                            // goto LABEL_453;
                                        }
                                        super.<init>(13);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (aW.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (aW.e == 0) {
                                            // goto LABEL_4;
                                        }
                                        aW.e = v131;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(59233, v469))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v137 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v469 = v137.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v139 = NewGlobalRef(v469);
                                            v136 = sub_46EF4360ED20(env, 59233, v139);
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
                                        v143 = Cipher.getInstance(v136);
                                        if (((int)(NativeSupport.raw(59234, v468))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v145 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v468 = v145.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v147 = NewGlobalRef(v468);
                                            v144 = sub_46EF4360ED20(env, 59234, v147);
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
                                        v151 = new byte[8];
                                        if (v151 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v440 = __PAIR64__((int)(v443 >>> 32), v463);
                                        if ((((int)0) >= v151.length) || (((int)0) < 0)) {
                                            // goto LABEL_456;
                                        }
                                        NativeSupport.setByteArrayRegion(v151, (int)0, 1, v440);
                                        while (1) {
                                            v446 = 1;
                                            v163 = ((long)(v14 << 8)) >> 56;
                                            v440 = (int)(((int)(v163 >>> 32)) >>> 32);
                                            v440 = (byte)v163;
                                            if (v151 == 0) {
                                                // goto LABEL_453;
                                            }
                                            if ((((int)1) >= v151.length) || (((int)1) < 0)) {
                                                // goto LABEL_456;
                                            }
                                            NativeSupport.setByteArrayRegion(v151, (int)1, 1, v440);
                                            if (v462 >= 0xFF) {
                                                v528 = Cipher.getInstance(v136);
                                                v529 = SecretKeyFactory.getInstance(v144);
                                                SecretKeyFactory.getInstance(v144) = v529;
                                            } else {
                                                v167 = v462 + 1;
                                            }
                                            v155 = v446 + 1;
                                            v154 = 8 + 8;
                                            v444 = v167;
                                            if (v154 == 64) {
                                                if (v151 == 0) {
                                                    // goto LABEL_453;
                                                }
                                                super.<init>(v151);
                                                if ((SecretKeyFactory.getInstance(v144)) == 0) {
                                                    // goto LABEL_453;
                                                }
                                                v177 = new IvParameterSpec();
                                                if (v177 != 0) {
                                                    if (v177 == 0) {
                                                        // goto LABEL_453;
                                                    }
                                                    super.<init>(new byte[8]);
                                                    if (v528 == 0) {
                                                        // goto LABEL_453;
                                                    }
                                                    v528.init(2, SecretKeyFactory.getInstance(v144).generateSecret(v151), v177);
                                                    v182 = new long[2];
                                                    if (v182 != 0) {
                                                        if (((int)(NativeSupport.raw(59235, v467))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v185 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v467 = v185.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v187 = NewGlobalRef(v467);
                                                            v184 = sub_46EF4360ED20(env, 59235, v187);
                                                        }
                                                        v464 = sub_46EF4360F510(env, v184);
                                                        while (1) {
                                                            v463 = 0;
                                                            v444 = 8;
                                                            if (self.substring == 0) {
                                                                break;
                                                            }
                                                            if (v184 == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                break;
                                                            }
                                                            if (((int)(NativeSupport.raw(59236, v466))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v198 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v466 = v198.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v200 = NewGlobalRef(v466);
                                                                v197 = sub_46EF4360ED20(env, 59236, v200);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if ((v184.substring(0, 8)) == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v202 = v184.substring(0, 8).getBytes(v197);
                                                            if (v202 == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            if (((int)0) >= v202.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v204 = GetPrimitiveArrayCritical(v202, 0);
                                                            ReleasePrimitiveArrayCritical(v202, v204, 2);
                                                            if (((int)1) >= v202.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v206 = GetPrimitiveArrayCritical(v202, 0);
                                                            ReleasePrimitiveArrayCritical(v202, v206, 2);
                                                            if (((int)2) >= v202.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v208 = GetPrimitiveArrayCritical(v202, 0);
                                                            ReleasePrimitiveArrayCritical(v202, v208, 2);
                                                            if (((int)3) >= v202.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v210 = GetPrimitiveArrayCritical(v202, 0);
                                                            ReleasePrimitiveArrayCritical(v202, v210, 2);
                                                            if (((int)4) >= v202.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v212 = GetPrimitiveArrayCritical(v202, 0);
                                                            ReleasePrimitiveArrayCritical(v202, v212, 2);
                                                            if (((int)5) >= v202.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v214 = GetPrimitiveArrayCritical(v202, 0);
                                                            ReleasePrimitiveArrayCritical(v202, v214, 2);
                                                            if (((int)6) >= v202.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v216 = GetPrimitiveArrayCritical(v202, 0);
                                                            ReleasePrimitiveArrayCritical(v202, v216, 2);
                                                            if ((((int)7) >= v202.length) || (((int)7) < 0)) {
                                                                // goto LABEL_456;
                                                            }
                                                            v218 = GetPrimitiveArrayCritical(v202, 0);
                                                            ReleasePrimitiveArrayCritical(v202, v218, 2);
                                                            v219 = LOBYTE(*(v218 + ((int)7)));
                                                            v220 = new byte[8];
                                                            if (v220 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v440 = (int)(SHIBYTE(v219));
                                                            if (((int)0) >= v220.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220, (int)0, 1, v440);
                                                            v440 = (int)(SBYTE6(v219));
                                                            if (((int)1) >= v220.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220, (int)1, 1, v440);
                                                            v440 = (int)(SBYTE5(v219));
                                                            if (((int)2) >= v220.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220, (int)2, 1, v440);
                                                            v228 = (int)(v219 >>> 32);
                                                            v228 = SBYTE4(v219);
                                                            if (((int)3) >= v220.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220, (int)3, 1, v228);
                                                            v231 = v219 >> 24;
                                                            v231 = SBYTE3(v219);
                                                            if (((int)4) >= v220.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220, (int)4, 1, v231);
                                                            v234 = v219 >> 16;
                                                            v234 = SBYTE2(v219);
                                                            if (((int)5) >= v220.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220, (int)5, 1, v234);
                                                            v237 = v219 >> 8;
                                                            v237 = SBYTE1(v219);
                                                            if (((int)6) >= v220.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220, (int)6, 1, v237);
                                                            v440 = (int)(((int)(v219 >>> 32)) >>> 32);
                                                            v440 = (byte)v219;
                                                            if ((((int)7) >= v220.length) || (((int)7) < 0)) {
                                                                // goto LABEL_456;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v220, (int)7, 1, v440);
                                                            if (Cipher.class == 0) {
                                                                break;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                break;
                                                            }
                                                            if (v143 == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                break;
                                                            }
                                                            v243 = v143.doFinal(v220);
                                                            if ((v143.doFinal(v220)) == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            v244 = v143.doFinal(v220).length;
                                                            if (((int)0) >= v244) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v245 = GetPrimitiveArrayCritical(v243, 0);
                                                            ReleasePrimitiveArrayCritical(v243, v245, 2);
                                                            if (((int)1) >= v243.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v247 = GetPrimitiveArrayCritical(v243, 0);
                                                            ReleasePrimitiveArrayCritical(v243, v247, 2);
                                                            if (((int)2) >= v243.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v249 = GetPrimitiveArrayCritical(v243, 0);
                                                            ReleasePrimitiveArrayCritical(v243, v249, 2);
                                                            if (((int)3) >= v243.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v251 = GetPrimitiveArrayCritical(v243, 0);
                                                            ReleasePrimitiveArrayCritical(v243, v251, 2);
                                                            if (((int)4) >= v243.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v253 = GetPrimitiveArrayCritical(v243, 0);
                                                            ReleasePrimitiveArrayCritical(v243, v253, 2);
                                                            if (((int)5) >= v243.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v243, 0);
                                                            ReleasePrimitiveArrayCritical(v243, v255, 2);
                                                            if (((int)6) >= v243.length) {
                                                                // goto LABEL_456;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_456;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v243, 0);
                                                            ReleasePrimitiveArrayCritical(v243, v257, 2);
                                                            if ((((int)7) >= v243.length) || (((int)7) < 0)) {
                                                                // goto LABEL_456;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v243, 0);
                                                            ReleasePrimitiveArrayCritical(v243, v259, 2);
                                                            if (v444 < 0xFF) {
                                                                v268 = v444 + 1;
        }
                                                            if (v182 == 0) {
                                                                // goto LABEL_453;
                                                            }
                                                            if ((((int)v463) >= v182.length) || (((int)v463) < 0)) {
                                                                // goto LABEL_456;
                                                            }
                                                            v504 = LOBYTE(*(v218 + ((int)7)));
                                                            SetLongArrayRegion(v182, (int)v463, 1, v504);
                                                            if (((int)v444) >= v464) {
                                                                if (aW.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (aW.b == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                aW.b = v182;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (ConcurrentHashMap.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v284 = new ConcurrentHashMap();
                                                                if (v284 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v284 == 0) {
                                                                    // goto LABEL_453;
                                                                }
                                                                super.<init>();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (aW.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (aW.d == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                aW.d = v284;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (aW.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v290 = new aW();
                                                                if (v290 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v63 == 0) {
                                                                    // goto LABEL_453;
                                                                }
                                                                if ((((int)2) < v63.length) && (((int)2) >= 0)) {
                                                                    if (v290 == 0) {
                                                                        // goto LABEL_453;
                                                                    }
                                                                    super.<init>(v63[2], 0, 0);
                                                                    aW.k = v290;
                                                                    v298 = new aW();
                                                                    if (v298 != 0) {
                                                                        v299 = jni_558(env);
                                                                        if ((((int)5) >= v299) || (((int)5) < 0)) {
                                                                            // goto LABEL_456;
                                                                        }
                                                                        if (v298 == 0) {
                                                                            // goto LABEL_453;
                                                                        }
                                                                        super.<init>(v63[2], 1, 1);
                                                                        aW.c = v298;
                                                                        v302 = new aW();
                                                                        if (v302 != 0) {
                                                                            v303 = jni_558(env);
                                                                            if ((((int)3) >= v303) || (((int)3) < 0)) {
                                                                                // goto LABEL_456;
                                                                            }
                                                                            if (v302 == 0) {
                                                                                // goto LABEL_453;
                                                                            }
                                                                            super.<init>(v63[2], 2, 2);
                                                                            aW.y = v302;
                                                                            v306 = new aW();
                                                                            if (v306 != 0) {
                                                                                v307 = jni_558(env);
                                                                                if ((((int)0) >= v307) || (((int)0) < 0)) {
                                                                                    // goto LABEL_456;
                                                                                }
                                                                                if (v306 == 0) {
                                                                                    // goto LABEL_453;
                                                                                }
                                                                                super.<init>(v63[2], 3, 3);
                                                                                aW.L = v306;
                                                                                v310 = new aW();
                                                                                if (v310 != 0) {
                                                                                    v311 = jni_558(env);
                                                                                    if ((((int)4) >= v311) || (((int)4) < 0)) {
                                                                                        // goto LABEL_456;
                                                                                    }
                                                                                    if (v310 == 0) {
                                                                                        // goto LABEL_453;
                                                                                    }
                                                                                    super.<init>(v63[2], 4, 4);
                                                                                    aW.s = v310;
                                                                                    v314 = new aW();
                                                                                    if (v314 != 0) {
                                                                                        v315 = jni_558(env);
                                                                                        if ((((int)1) >= v315) || (((int)1) < 0)) {
                                                                                            // goto LABEL_456;
                                                                                        }
                                                                                        if (v314 == 0) {
                                                                                            // goto LABEL_453;
                                                                                        }
                                                                                        super.<init>(v63[2], 5, 5);
                                                                                        aW.l = v314;
                                                                                        v318 = new aW();
                                                                                        if (v318 != 0) {
                                                                                            v319 = jni_558(env);
                                                                                            if ((((int)6) >= v319) || (((int)6) < 0)) {
                                                                                                // goto LABEL_456;
                                                                                            }
                                                                                            v443 = aW.a ^ 0x21B9F802EEA077F9;
                                                                                            if (((int)(NativeSupport.raw(59237, v461))) == 0) {
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (lookup == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v321 = Object.lookup();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v323 = new Class[3];
                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v323[0] = MethodHandles.Lookup.class;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v323[1] = String.class;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v323[2] = MethodType.class;
                                                                                                if (MethodType.methodType == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v330 = MethodType.methodType();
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
                                                                                                v321.findStatic();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Integer.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Integer.TYPE == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v339 = new Class[2];
                                                                                                v339[0] = Integer.TYPE;
                                                                                                if (Long.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Long.TYPE == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v339[1] = Long.TYPE;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v346 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v348 = new Object[3];
                                                                                                v348[0] = v321;
                                                                                                v348[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                                                                v348[2] = v346;
                                                                                                if (InternalUtil.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v461 = InternalUtil.invokeMethodHandle();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v461 = InternalUtil.spreadOf();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v354 = NewGlobalRef(v461);
                                                                                                v461 = sub_46EF4360ED20(env, 59237, v354);
                                                                                            }
                                                                                            v356 = new Object[2];
                                                                                            v360 = Integer.valueOf();
                                                                                            v356[0] = v360;
                                                                                            v364 = Long.valueOf();
                                                                                            v356[1] = v364;
                                                                                            v368 = InternalUtil.invokeSpread();
                                                                                            if (((int)(NativeSupport.raw(59238, v461))) == 0) {
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (lookup == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v371 = Object.lookup();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v373 = new Class[3];
                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v373[0] = MethodHandles.Lookup.class;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v373[1] = String.class;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v373[2] = MethodType.class;
                                                                                                if (MethodType.methodType == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v380 = MethodType.methodType();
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
                                                                                                v371.findStatic();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Integer.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Integer.TYPE == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v388 = new Class[2];
                                                                                                v388[0] = Integer.TYPE;
                                                                                                if (Long.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Long.TYPE == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v388[1] = Long.TYPE;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v395 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v397 = new Object[3];
                                                                                                v397[0] = v371;
                                                                                                v397[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                                                                v397[2] = v395;
                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v461 = InternalUtil.invokeMethodHandle();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v461 = InternalUtil.spreadOf();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v401 = NewGlobalRef(v461);
                                                                                                v461 = sub_46EF4360ED20(env, 59238, v401);
                                                                                            }
                                                                                            v403 = new Object[2];
                                                                                            v407 = Integer.valueOf();
                                                                                            v403[0] = v407;
                                                                                            v411 = Long.valueOf();
                                                                                            v403[1] = v411;
                                                                                            v415 = InternalUtil.invokeSpread();
                                                                                            if (v318 == 0) {
                                                                                                // goto LABEL_453;
                                                                                            }
                                                                                            super.<init>(v63[2], v368.intValue(), v415.intValue());
                                                                                            aW.F = v318;
                                                                                            v426 = Long.valueOf(v503);
                                                                                            v503[0] = /*value unresolved*/ null;
                                                                                            aW.z = aW.X(v503);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                // goto LABEL_456;
                                                            }
                                                            if (0 == 255) {
                                                            } else {
                                                                v275 = 0 + 1;
                                                            }
                                                            v278 = v444 + 8;
                                                            v194 = v463 + 1;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_4;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v65 == 0) {
                                        // goto LABEL_453;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v107 = v65.charAt(v77 + v464);
                                    if (((int)v202) == 255) {
                                    } else {
                                        v113 = v202 + 1;
                                        v111 = v65.charAt(v77 + v464);
                                    }
                                }
                                v444 = v113;
                                v118 = v184 + 1;
                                v119 = (int)(((int)((v184 + 1) >>> 32)) >>> 32);
                                v119 = (v111 + v184) + 1;
                                if (v65 == 0) {
                                    // goto LABEL_453;
                                }
                                v73 = v243 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_453:
            // goto LABEL_454;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
