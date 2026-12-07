package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Da
public class Da {

    private static i9 s; // La/i9;
    private static int p; // I
    private static int A; // I
    private static int u; // I
    private static int X; // I
    private static double G; // D
    private static int m; // I
    private au D; // La/au;
    private jB i; // La/jB;
    private wg S; // La/wg;
    private wH Y; // La/wH;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public Da() {
        // non-native constructor; body in original jar
    }

     boolean b(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef37eb0c10  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean D(Object[] arg0) {
            byte v8;
            long v12;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v37;
            long v38;
            long v42;
            long v46;
            long v50;
            long v53;
            long v56;
            long v64;
            long v69;
            long v75;
            long v77;
            long v80;
            long v84;
            long v86;
            long v92;
            long v94;
            long v101;
            long v104;
            long v106;
            long v112;
            long v114;
            long v120;
            long v121;
            long v125;
            long v132;
            long v135;
            long v140;
            long v144;
            long v150;
            long v153;
            long v155;
            long v161;
            long v163;
            long v164;
            long v166;
            long v173;
            long v182;
            long v187;
            long v189;
            long v191;
            long v197;
            long v200;
            long v202;
            long v207;
            long v208;
            long v212;
            long v213;
            long v217;
            long v219;
            long v226;
            long v231;
            long v240;
            long v242;
            long v248;
            long v257;
            long v258;
            Object[] v259 = new Object[9];
            long v260;
            long v261;

        if (arg0 == 0) {
            // goto LABEL_192;
        }
        if (arg0.length <= 0) {
            // label LABEL_118:
            // goto LABEL_193;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_120:
            // goto LABEL_193;
        }
        if (arg0[0] == 0) {
            // goto LABEL_192;
        }
        v12 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_192;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_118;
        }
        if ((arg0[1] instanceof bf) == 0) {
            // label LABEL_121:
            // goto LABEL_120;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_118;
        }
        if ((arg0[2] instanceof wX) == 0) {
            // goto LABEL_121;
        }
        v23 = Da.a ^ v12;
        if (((int)(NativeSupport.raw(85355, v257))) == 0) {
            v261 = Object.lookup();
            return false;
            v132 = new Class[3];
            v135 = env;
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v140 = MethodType.methodType();
            v261 = v261.findStatic();
            return false;
            v144 = new Class[2];
            v150 = GetStaticObjectField(Long.class);
            v144[0] = v150;
            v144[1] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v261;
            v155[1] = "\u00e9";
            v155[2] = v153;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 85355, v161);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(85356, v257))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_151;
            }
            if (lookup == 0) {
                // goto LABEL_151;
            }
            v163 = Object.lookup();
            // goto LABEL_151;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_177;
            }
            v166 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_177;
            }
            NativeSupport.raw(a1, v166, 0, MethodHandles.Lookup.class);
            v37 = env;
            if (String.class == 0) {
                // goto LABEL_177;
            }
            NativeSupport.raw(a1, v166, 1, String.class);
            v37 = env;
            if (MethodType.class == 0) {
                // goto LABEL_177;
            }
            NativeSupport.raw(a1, v166, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_151;
            }
            v173 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            // goto LABEL_151;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_151;
            }
            v86 = env;
            if (self.findStatic == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, "a");
            v163.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            if (Integer.class == 0) {
                // goto LABEL_151;
            }
            v92 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_177;
            }
            v182 = NativeSupport.raw(a1, 2, Class.class, 0);
            v182[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_151;
            }
            v92 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_230;
            }
            v187 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v182[1] = v187;
            if (MethodType.class == 0) {
                // goto LABEL_151;
            }
            v189 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_177;
            }
            v191 = NativeSupport.raw(a1, 3, Object.class, 0, v182, v173);
            v191[0] = v163;
            v191[1] = "r";
            v191[2] = v189;
            if (InternalUtil.class == 0) {
                // goto LABEL_151;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_151;
            }
            v257 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_151;
            }
            v257 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            v197 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 85356, v197);
        }
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_177;
        }
        v38 = NativeSupport.raw(a1, 2, Object.class, 0, v25);
        if (Integer.class == 0) {
            // goto LABEL_151;
        }
        if (Integer.class == 0) {
            // goto LABEL_151;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_151;
        }
        v42 = Integer.valueOf();
        v38[0] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (Long.class == 0) {
            // goto LABEL_151;
        }
        if (Long.class == 0) {
            // goto LABEL_151;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_151;
        }
        v46 = Long.valueOf();
        v38[1] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_151;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_151;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_151;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (Integer.class == 0) {
            // goto LABEL_151;
        }
        if (self.intValue == 0) {
            // goto LABEL_151;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (Object.class == 0) {
            // goto LABEL_151;
        }
        // goto LABEL_151;
        v53 = v50.intValue();
        v37 = env;
        if (Integer.valueOf == 0) {
            // goto LABEL_177;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        v260 = 6;
        v56 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+8);
        if ((v50.intValue()) != 0) {
            v50.intValue()[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            if (0 != 0) {
                0[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_151;
                }
                if (arg0[2] != 0) {
                    arg0[2][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_151;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_151;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_151;
                    }
                    v37 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_177;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_151;
                    }
                    v64 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
        // [invalid target] v23 ^ 0x565E7C058F29[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_151;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_151;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_151;
                    }
                    v37 = env;
                    if (Integer.valueOf == 0) {
                        // goto LABEL_177;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_151;
                    }
                    v69 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
                    if (0 != 0) {
                        0[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_151;
                        }
                        if (0 != 0) {
                            0[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_151;
                            }
                            if (arg0[1] != 0) {
                                arg0[1][0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_151;
                                }
                                if (((int)(NativeSupport.raw(85357, v257))) != 0) {
                                    // goto LABEL_104;
                                }
                                // label LABEL_151:
                                v164 = NativeSupport.exceptionOccurred();
                                // goto LABEL_178;
                                v37 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_177;
                                }
                                v77 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v37 = env;
                                // label LABEL_177:
                                v164 = NativeSupport.raw(a1);
                                // goto LABEL_178;
                                NativeSupport.raw(a1, v77, 2, v80);
                                if (methodType == 0) {
                                    // goto LABEL_151;
                                }
                                v84 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_151;
                                }
                                // goto LABEL_151;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_151;
                                }
                                v86 = env;
                                NativeSupport.raw(a1, aBxes);
                                v75.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_151;
                                }
                                if (Boolean.class == 0) {
                                    // goto LABEL_151;
                                }
                                v92 = env;
                                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                v37 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_177;
                                }
                                v94 = NativeSupport.raw(a1, 4, Class.class, 0);
                                v37 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_177;
                                }
                                NativeSupport.raw(a1, v94, 0, Object.class);
                                v94[1] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_151;
                                }
                                v92 = env;
                                v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v94[2] = v101;
                                v94[3] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_151;
                                }
                                v104 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_151;
                                }
                                v37 = env;
                                v106 = NativeSupport.raw(a1, 3, Object.class, 0, v94, v84);
                                v106[0] = v75;
                                v106[1] = "\u00a2";
                                v106[2] = v104;
                                v257 = InternalUtil.invokeMethodHandle();
                                v257 = InternalUtil.spreadOf();
                                v112 = NewGlobalRef(v257);
                                v257 = sub_46EF4360ED20(a1, 85357, v112);
                                // label LABEL_104:
                                v37 = env;
                                v114 = NativeSupport.raw(a1, 4, Object.class, 0);
                                v114[0] = self;
                                v114[1] = arg0[1];
                                v120 = Long.valueOf();
                                v114[2] = v120;
                                v121 = Long.valueOf();
                                v114[3] = v121;
                                v125 = InternalUtil.invokeSpread();
                                v258 = (int)(v125.booleanValue());
                                return false;
                                // goto LABEL_151;
                                // goto LABEL_177;
                                // goto LABEL_151;
                                // goto LABEL_177;
                                // goto LABEL_230;
                                // label LABEL_227:
                                v164 = NativeSupport.raw(a1);
                                // goto LABEL_178;
                            }
                        }
                    }
                }
            }
        }
        v92 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_151;
        // label LABEL_230:
        v164 = NativeSupport.raw(a1);
        // label LABEL_178:
        v200 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v164, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(85358, v257))) == 0) {
                    v217 = Object.lookup();
                    return false;
                    v219 = new Class[3];
                    v219[0] = MethodHandles.Lookup.class;
                    v219[1] = String.class;
                    v219[2] = MethodType.class;
                    v226 = MethodType.methodType();
                    return false;
                    v217.findStatic();
                    return false;
                    v231 = new Class[3];
                    v231[0] = Object.class;
                    v231[1] = Long.TYPE;
                    v231[2] = Long.TYPE;
                    v240 = MethodType.methodType();
                    v242 = new Object[3];
                    v242[0] = v217;
                    v242[1] = "\u00e9";
                    v242[2] = v240;
                    v257 = InternalUtil.invokeMethodHandle();
                    v257 = InternalUtil.spreadOf();
                    v248 = NewGlobalRef(v257);
                    v257 = sub_46EF4360ED20(a1, 85358, v248);
                }
                v202 = new Object[3];
                v202[0] = v164;
                v207 = Long.valueOf();
                v202[1] = v207;
                v208 = Long.valueOf();
                v202[2] = v208;
                v212 = InternalUtil.invokeSpread();
                if (v212 != 0) {
                    v213 = env;
                    // label LABEL_198:
                    NativeSupport.raw(a1);
                    return false;
                }
                // goto LABEL_192;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v213 = env;
        // goto LABEL_198;
    }

    // native EA: 0x46ef37eb3b70  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean h(Object[] arg0) {
            byte v11;
            long v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v37;
            byte v42;
            long v55;
            long v56;
            long v60;
            long v63;
            long v68;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v90;
            long v95;
            long v98;
            long v100;
            long v105;
            long v106;
            long v110;
            long v111;
            long v115;
            long v117;
            long v124;
            long v129;
            long v138;
            long v140;
            long v146;
            long v151;
            Object[] v152 = new Object[5];
            long v153;
            long v154;
            long v156;

        if (arg0 == 0) {
            // goto LABEL_107;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_108;
        }
        v11 = arg0[2] instanceof Long;
        if (v11 == 0) {
            // label LABEL_60:
            // goto LABEL_108;
        }
        if (arg0[2] == 0) {
            // goto LABEL_107;
        }
        v15 = arg0[2].longValue();
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // goto LABEL_60;
        }
        v22 = Da.a ^ v15;
        if (((int)(NativeSupport.raw(85359, v154))) == 0) {
            v156 = Object.lookup();
            return false;
            v60 = new Class[3];
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v68 = MethodType.methodType();
            v156 = v156.findStatic();
            return false;
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v156;
            v83[1] = "\u00e9";
            v83[2] = v81;
            v154 = InternalUtil.invokeMethodHandle();
            v154 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v154);
            v154 = sub_46EF4360ED20(a1, 85359, v89);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v36 = env;
        if (pP.class == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_93;
        }
        v37 = NativeSupport.raw(a1, pP.class);
        if (v37 == 0) {
            // goto LABEL_92;
        }
        if ((((int)0) < arg0.length) && (((int)0) >= 0)) {
            if (bf.class == 0) {
                // goto LABEL_92;
            }
            if ((arg0[0] instanceof bf) == 0) {
                // label LABEL_144:
                // goto LABEL_90;
            }
            if ((((int)3) < arg0.length) && (((int)3) >= 0)) {
                if (Set.class == 0) {
                    // goto LABEL_92;
                }
                v42 = arg0[3] instanceof Set;
                if (v42 != 0) {
                    if (pP.class == 0) {
                        // goto LABEL_92;
                    }
                    if (pP.class == 0) {
                        // goto LABEL_92;
                    }
                    if (self. >= init>) {
                        // goto LABEL_92;
                    }
                    if (v37 == 0) {
                        // goto LABEL_146;
                    }
                    super.<init>(arg0[0], arg0[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_92;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_92;
                    }
                    // goto LABEL_92;
                    v153 = 2;
                    if (v37 == 0) {
                        // label LABEL_146:
                        // goto LABEL_90;
                    }
                    v37[0] = /*value unresolved*/ null;
                    if (v37 != 0) {
                        v37[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_92;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_92;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_92;
                        }
                        v55 = env;
                        if (Long.valueOf == 0) {
                            v90 = NativeSupport.raw(a1);
                            // goto LABEL_93;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_92;
                        }
                        v56 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v22 ^ 0x2CE892626BCD[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_92;
                        }
                        if (Da.class == 0) {
                            // goto LABEL_92;
                        }
                        if (self.D == 0) {
                            // goto LABEL_92;
                        }
                        v151 = self.D(v22 ^ 0x2CE892626BCD);
                        return false;
                        // goto LABEL_92;
                    }
                    // goto LABEL_146;
                    // label LABEL_92:
                    v90 = NativeSupport.exceptionOccurred();
                    // goto LABEL_93;
                }
                // goto LABEL_144;
            }
        }
        // label LABEL_90:
        v95 = env;
        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
        // goto LABEL_92;
        v90 = NativeSupport.raw(a1);
        // label LABEL_93:
        v98 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
            // label LABEL_112:
            v111 = env;
            // goto LABEL_113;
        }
        if (((int)(NativeSupport.raw(85360, v154))) == 0) {
            v115 = Object.lookup();
            return false;
            v117 = new Class[3];
            v117[0] = MethodHandles.Lookup.class;
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v124 = MethodType.methodType();
            return false;
            v115.findStatic();
            return false;
            v129 = new Class[3];
            v129[0] = Object.class;
            v129[1] = Long.TYPE;
            v129[2] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v115;
            v140[1] = "\u00e9";
            v140[2] = v138;
            v154 = InternalUtil.invokeMethodHandle();
            v154 = InternalUtil.spreadOf();
            v146 = NewGlobalRef(v154);
            v154 = sub_46EF4360ED20(a1, 85360, v146);
        }
        v100 = new Object[3];
        v100[0] = v90;
        v105 = Long.valueOf();
        v100[1] = v105;
        v106 = Long.valueOf();
        v100[2] = v106;
        v110 = InternalUtil.invokeSpread();
        if (v110 != 0) {
            v111 = env;
            // label LABEL_113:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_107;
    }

    // native EA: 0x46ef37eb55d0  (([Ljava/lang/Object;)La/wX;)
    // lift confidence: low
    private wX P(Object[] arg0) {
            byte v17;
            long v24;
            long v26;
            long v32;
            long v33;
            long v34;
            long v37;
            long v39;
            long v45;
            long v46;
            long v47;
            long v51;
            int v53;
            int v54;
            int v57;
            long v59;
            long v61;
            long v68;
            long v76;
            long v85;
            long v87;
            long v93;
            long v95;
            long v100;
            long v101;
            long v105;
            long v108;
            long v110;
            long v117;
            long v126;
            long v133;
            long v135;
            long v139;
            long v141;
            long v145;
            long v149;
            long v153;
            int v158;
            int v168;
            long v170;
            long v171;
            long v177;
            long v178;
            long v182;
            long v185;
            long v187;
            long v188;
            long v195;
            long v197;
            long v203;
            long v205;
            long v211;
            long v214;
            long v216;
            long v222;
            long v224;
            long v230;
            long v231;
            long v235;
            int v254;
            int v255;
            int v257;
            long v259;
            long v261;
            long v268;
            long v276;
            long v282;
            long v285;
            long v287;
            long v293;
            long v296;
            long v299;
            long v304;
            long v314;
            long v316;
            long v322;
            long v325;
            long v331;
            long v337;
            long v340;
            long v349;
            long v351;
            long v355;
            long v357;
            long v358;
            long v361;
            long v363;
            long v364;
            long v366;
            long v372;
            long v373;
            long v377;
            long v380;
            long v382;
            long v385;
            long v389;
            long v397;
            long v403;
            long v406;
            long v408;
            long v414;
            long v416;
            long v422;
            long v423;
            long v427;
            long v433;
            long v435;
            long v442;
            long v450;
            long v456;
            long v459;
            long v461;
            long v467;
            long v468;
            long v472;
            long v477;
            long v478;
            long v482;
            long v485;
            long v487;
            long v494;
            long v499;
            long v508;
            long v510;
            long v516;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v536;
            long v537;
            long v542;
            long v544;
            long v559;

        v532.m512i_i64[0] = arg0;
        v532.m512i_i32[2] = 3;
        if (arg0 == 0) {
            // label LABEL_437:
            // label LABEL_438:
            // goto LABEL_440;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_438;
        }
        v532.m512i_i64[0] = arg0[3];
        if (OY.class == 0) {
            // goto LABEL_440;
        }
        if ((arg0[3] instanceof OY) == 0) {
            // goto LABEL_254;
        }
        v532.m512i_i64[0] = arg0;
        v532.m512i_i32[2] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v532.m512i_i64[0] = arg0[1];
        if (wX.class == 0) {
            // goto LABEL_440;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // goto LABEL_254;
        }
        v532.m512i_i64[0] = arg0;
        v532.m512i_i32[2] = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v532.m512i_i64[0] = arg0[0];
        if (bf.class == 0) {
            // goto LABEL_440;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // label LABEL_254:
            // label LABEL_255:
            // goto LABEL_438;
        }
        v532.m512i_i64[0] = arg0;
        v532.m512i_i32[2] = 2;
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v532.m512i_i64[0] = arg0[2];
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        v17 = arg0[2] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_255;
        }
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        if (self.longValue == 0) {
            // goto LABEL_440;
        }
        if (v532.m512i_i64[0] == 0) {
            // goto LABEL_437;
        }
        v532.m512i_i64[0] = v532.m512i_i64[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        if (Da.class == 0) {
            // goto LABEL_440;
        }
        if (Da.a == 0) {
            // goto LABEL_440;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        v24 = Da.a ^ v532.m512i_i64[0];
        v532.m512i_i64[1] = 0x30E2A0C5E488;
        v532.m512i_i64[0] = v24;
        if (((int)(NativeSupport.raw(85361, v530))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            if (lookup == 0) {
                // goto LABEL_440;
            }
            v537 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (CallSite.class == 0) {
                // goto LABEL_440;
            }
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v296 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            v299 = env;
            NativeSupport.raw(a1, v296, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_440;
            }
            v296[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_440;
            }
            v296[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_440;
            }
            v304 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            if (self.findStatic == 0) {
                // goto LABEL_440;
            }
            v534 = v537.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            // goto LABEL_440;
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v536 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_440;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_440;
            }
            v536[0] = Long.TYPE;
            v536[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_440;
            }
            v314 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            v316 = new Object[3];
            v316[0] = v537;
            v316[1] = "\u00e9";
            v316[2] = v314;
            if (InternalUtil.class == 0) {
                // goto LABEL_440;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_440;
            }
            v530 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_440;
            }
            v530 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            v322 = NewGlobalRef(v530);
            v530 = sub_46EF4360ED20(a1, 85361, v322);
        }
        if (Object.class == 0) {
            // goto LABEL_440;
        }
        v26 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_440;
        }
        v32 = Long.valueOf();
        v33 = env;
        NativeSupport.raw(a1, v26, 0, v32);
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        v34 = Long.valueOf();
        v26[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_440;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_440;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        v532.m512i_i64[0] = arg0[1];
        v532.m512i_i64[1] = 0x8BD1FC12D8DC3A1F;
        v532.m512i_i64[2] = v24;
        if (((int)(NativeSupport.raw(85362, v530))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            if (lookup == 0) {
                // goto LABEL_440;
            }
            v537 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (CallSite.class == 0) {
                // goto LABEL_440;
            }
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v325 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            v325[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_440;
            }
            v325[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_440;
            }
            v325[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_440;
            }
            v331 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            // goto LABEL_440;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            if (self.findStatic == 0) {
                // goto LABEL_440;
            }
            v536 = v537.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (Integer.class == 0) {
                // goto LABEL_440;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_440;
            }
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v337 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            v340 = env;
            NativeSupport.raw(a1, v337, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_440;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_440;
            }
            v337[1] = Long.TYPE;
            v337[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_440;
            }
            v349 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            v351 = new Object[3];
            v351[0] = v537;
            v351[1] = "\u00a2";
            v351[2] = v349;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_440;
            }
            v530 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_440;
            }
            v530 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            v355 = NewGlobalRef(v530);
            v530 = sub_46EF4360ED20(a1, 85362, v355);
        }
        if (Object.class == 0) {
            // goto LABEL_440;
        }
        v39 = new Object[3];
        v39[0] = v532.m512i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_440;
        }
        v45 = Long.valueOf();
        v46 = env;
        NativeSupport.raw(a1, v39, 1, v45);
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        v47 = Long.valueOf();
        v39[2] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_440;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_440;
        }
        v51 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        if (Integer.class == 0) {
            // goto LABEL_440;
        }
        if (self.intValue == 0) {
            // goto LABEL_440;
        }
        v532.m512i_i32[0] = v51.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        v559 = v24 ^ 0x30E2A0C5E488;
        v53 = -(v24 != 0);
        if (v24 > 0) {
        }
        v537 = v24 ^ 0x4EA025D88D8AA017;
        // label LABEL_47:
        // label LABEL_48:
        v536 = 0;
        v542 = v532.m512i_i32[0];
        v531 = v532.m512i_i32[0];
        v532.m512i_i64[0] = arg0[1];
        v532.m512i_i64[1] = 0x8BD1FC12D8DC3A1F;
        v532.m512i_i64[2] = v24;
        if (((int)(NativeSupport.raw(85363, v530))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            if (lookup == 0) {
                // goto LABEL_440;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            // goto LABEL_440;
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            v61[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_440;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_440;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_440;
            }
            v68 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            // goto LABEL_440;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            if (self.findStatic == 0) {
                // goto LABEL_440;
            }
            v59.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (Integer.class == 0) {
                // goto LABEL_440;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_440;
            }
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            v76[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_440;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_440;
            }
            v76[1] = Long.TYPE;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_440;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "\u00a2";
            v87[2] = v85;
            if (InternalUtil.class == 0) {
                // goto LABEL_440;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_440;
            }
            v530 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_440;
            }
            v530 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            v93 = NewGlobalRef(v530);
            v530 = sub_46EF4360ED20(a1, 85363, v93);
        }
        if (Object.class == 0) {
            // goto LABEL_440;
        }
        v95 = new Object[3];
        v95[0] = v532.m512i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_440;
        }
        v100 = Long.valueOf();
        v95[1] = v100;
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        v101 = Long.valueOf();
        v95[2] = v101;
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_440;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_440;
        }
        v105 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        if (Integer.class == 0) {
            // goto LABEL_440;
        }
        if (self.intValue == 0) {
            // goto LABEL_440;
        }
        v532.m512i_i32[0] = v105.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        v532.m512i_i32[2] = 1033;
        v532.m512i_i64[3] = v24;
        v532.m512i_i64[2] = v537;
        if (((int)(NativeSupport.raw(85364, v530))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            if (lookup == 0) {
                // goto LABEL_440;
            }
            v108 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            // goto LABEL_440;
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v110 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            v110[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_440;
            }
            v110[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_440;
            }
            v110[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_440;
            }
            v117 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            // goto LABEL_440;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            if (self.findStatic == 0) {
                // goto LABEL_440;
            }
            v108.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (Integer.class == 0) {
                // goto LABEL_440;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_440;
            }
            if (Class.class == 0) {
                // goto LABEL_440;
            }
            v126 = new Class[2];
            v126[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_440;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_440;
            }
            v126[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_440;
            }
            v133 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (Object.class == 0) {
                // goto LABEL_440;
            }
            v135 = new Object[3];
            v135[0] = v108;
            v135[1] = "r";
            v135[2] = v133;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_440;
            }
            v530 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_440;
            }
            v530 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            v139 = NewGlobalRef(v530);
            v530 = sub_46EF4360ED20(a1, 85364, v139);
        }
        if (Object.class == 0) {
            // goto LABEL_440;
        }
        v141 = new Object[2];
        if (Integer.class == 0) {
            // goto LABEL_440;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_440;
        }
        v145 = Integer.valueOf();
        v141[0] = v145;
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_440;
        }
        v149 = Long.valueOf();
        v141[1] = v149;
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_440;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_440;
        }
        v153 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        if (Integer.class == 0) {
            // goto LABEL_440;
        }
        if (self.intValue == 0) {
            // goto LABEL_440;
        }
        v532.m512i_i32[2] = v153.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_440;
        }
        if (((int)v531) > (v532.m512i_i32[0] - v532.m512i_i32[2])) {
            // goto LABEL_135;
        }
        while (1) {
            v532.m512i_i64[0] = 0;
            v531 = __PAIR64__((int)(v24 >>> 32), 1);
            if (v24 > 0) {
                if (0 == 0) {
                    return null;
                }
                // goto LABEL_312;
            }
            v168 = v536 + 1;
            if (v168 >= 0x100) {
        }
            // label LABEL_135:
            v544 = v168;
            v534 = v542;
            v532.m512i_i64[0] = arg0[0];
            v532.m512i_i64[1] = arg0[3];
            v532.m512i_i64[2] = arg0[1];
            v532.m512i_i64[3] = 0x8BC905D00061008B;
            v532.m512i_i64[4] = v24;
            if (((int)(NativeSupport.raw(85365, v530))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_421;
                }
                if (lookup == 0) {
                    // goto LABEL_421;
                }
                v259 = Object.lookup();
                // goto LABEL_421;
                v187 = env;
                if (Class.class == 0) {
                    // goto LABEL_417;
                }
                v261 = NativeSupport.raw(a1, 3, Class.class, 0);
                v187 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
                v187 = env;
                if (String.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v261, 1, String.class);
                v187 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v261, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_421;
                }
                v268 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                // goto LABEL_421;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_421;
                }
                v197 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_418;
                }
                NativeSupport.raw(a1, aBxes);
                v259.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (Integer.class == 0) {
                    // goto LABEL_421;
                }
                v203 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_473;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v187 = env;
                if (Class.class == 0) {
                    // goto LABEL_417;
                }
                v276 = NativeSupport.raw(a1, 3, Class.class, 0);
                v187 = env;
                if (Object.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v276, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_421;
                }
                v203 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_473;
                }
                v282 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v276[1] = v282;
                v276[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_421;
                }
                v285 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                v187 = env;
                if (Object.class == 0) {
                    // goto LABEL_417;
                }
                v287 = NativeSupport.raw(a1, 3, Object.class, 0, v276, v268);
                v287[0] = v259;
                v287[1] = "\u00a2";
                v287[2] = v285;
                if (InternalUtil.class == 0) {
                    // goto LABEL_421;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_421;
                }
                v530 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_421;
                }
                v530 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                v293 = NewGlobalRef(v530);
                v530 = sub_46EF4360ED20(a1, 85365, v293);
            }
            v170 = env;
            if (Object.class == 0) {
                // goto LABEL_386;
            }
            v171 = NativeSupport.raw(a1, 3, Object.class, 0);
            v171[0] = v532.m512i_i64[2];
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_315;
            }
            v177 = Long.valueOf();
            v171[1] = v177;
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            v178 = Long.valueOf();
            v171[2] = v178;
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_315;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_315;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_315;
            }
            v182 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            if (Integer.class == 0) {
                // goto LABEL_315;
            }
            if (self.intValue == 0) {
                // goto LABEL_315;
            }
            v532.m512i_i32[4] = v182.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            v532.m512i_i64[3] = v559;
            v532.m512i_i32[8] = v534;
            v532.m512i_i64[5] = arg0[1];
            v532.m512i_i64[6] = 0x8BCCEC47FAE7A572;
            v532.m512i_i64[7] = v24;
            if (((int)(NativeSupport.raw(85366, v530))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_421;
                }
                if (lookup == 0) {
                    // goto LABEL_421;
                }
                v185 = Object.lookup();
                // goto LABEL_421;
                v187 = env;
                if (Class.class == 0) {
                    // goto LABEL_417;
                }
                v188 = NativeSupport.raw(a1, 3, Class.class, 0);
                v187 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v188, 0, MethodHandles.Lookup.class);
                v187 = env;
                if (String.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v188, 1, String.class);
                v187 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v188, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_421;
                }
                v195 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                // goto LABEL_421;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_421;
                }
                v197 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_418;
                }
                NativeSupport.raw(a1, aBxes);
                v185.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (Integer.class == 0) {
                    // goto LABEL_421;
                }
                v203 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_473;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v187 = env;
                if (Class.class == 0) {
                    // goto LABEL_417;
                }
                v205 = NativeSupport.raw(a1, 3, Class.class, 0);
                v187 = env;
                if (Object.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v205, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_421;
                }
                v203 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_473;
                }
                v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v205[1] = v211;
                v205[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_421;
                }
                v214 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                v187 = env;
                if (Object.class == 0) {
                    // goto LABEL_417;
                }
                v216 = NativeSupport.raw(a1, 3, Object.class, 0, v205, v195);
                v216[0] = v185;
                v216[1] = "\u00a2";
                v216[2] = v214;
                if (InternalUtil.class == 0) {
                    // goto LABEL_421;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_421;
                }
                v530 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_421;
                }
                v530 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                v222 = NewGlobalRef(v530);
                v530 = sub_46EF4360ED20(a1, 85366, v222);
            }
            v170 = env;
            if (Object.class == 0) {
                // goto LABEL_386;
            }
            v224 = NativeSupport.raw(a1, 3, Object.class, 0);
            v224[0] = v532.m512i_i64[5];
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_315;
            }
            v230 = Long.valueOf();
            v224[1] = v230;
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            v231 = Long.valueOf();
            v224[2] = v231;
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_315;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_315;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_315;
            }
            v235 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            if (Integer.class == 0) {
                // goto LABEL_315;
            }
            if (self.intValue == 0) {
                // goto LABEL_315;
            }
            v532.m512i_i32[10] = v235.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            v532.m512i_i32[12] = 6;
            if (Object.class == 0) {
                // goto LABEL_315;
            }
            v532.m512i_i64[6] = new Object[v532.m512i_u32[12]];
            if (v532.m512i_i64[6] == 0) {
                // goto LABEL_315;
            }
            *(v532.m512i_u64[6]) = *(v532.m512i_u64[5]);
            v532.m512i_i64[5] = v532.m512i_i64[7];
            v532.m512i_i64[6] = v532.m512i_i64[7];
            v532.m512i_i64[7] = v532.m512i_i64[6];
            v170 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_386;
            }
            v532.m512i_i64[7] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v532.m512i_u64[7]);
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            v533 = 5;
            v532.m512i_i64[7] = v533;
            if (v532.m512i_i64[6] == 0) {
                break;
            }
            v532.m512i_i64[6][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            *(v532.m512i_u64[5]) = *(v532.m512i_u64[4]);
            v532.m512i_i64[4] = v532.m512i_i64[6];
            v532.m512i_i64[5] = v532.m512i_i64[6];
            v532.m512i_i64[6] = v532.m512i_i64[5];
            v532.m512i_i64[6] = Integer.valueOf(v532.m512i_u64[6]);
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            v532.m512i_i32[14] = 4;
            v532.m512i_i64[6] = v532.m512i_i64[7];
            v532.m512i_i64[7] = v532.m512i_i64[6];
            if (v532.m512i_i64[5] == 0) {
                break;
            }
            v532.m512i_i64[5][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            *(v532.m512i_u64[4]) = *(v532.m512i_u64[3]);
            v532.m512i_i64[3] = v532.m512i_i64[5];
            *(v532.m512i_u64[5]) = *(v532.m512i_u64[4]);
            v532.m512i_i64[4] = v532.m512i_i64[6];
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            if (Long.class == 0) {
                // goto LABEL_315;
            }
            v170 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_386;
            }
            v532.m512i_i64[5] = NativeSupport.raw(a1, Long.class, Long.valueOf, v532.m512i_u64[5]);
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            v532.m512i_i32[12] = 3;
            v532.m512i_i64[5] = v532.m512i_i64[6];
            v532.m512i_i64[6] = v532.m512i_i64[5];
            v532.m512i_i64[4][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            *(v532.m512i_u64[3]) = *(v532.m512i_u64[2]);
            v532.m512i_i64[2] = v532.m512i_i64[4];
            v532.m512i_i64[3] = v532.m512i_i64[4];
            v532.m512i_i64[4] = v532.m512i_i64[3];
            if (Integer.class == 0) {
                // goto LABEL_315;
            }
            if (Integer.class == 0) {
                // goto LABEL_315;
            }
            v170 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_386;
            }
            v532.m512i_i64[4] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v532.m512i_u64[4]);
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            v532.m512i_i32[10] = 2;
            v532.m512i_i64[4] = v532.m512i_i64[5];
            v532.m512i_i64[5] = v532.m512i_i64[4];
            if (v532.m512i_i64[3] == 0) {
                break;
            }
            v532.m512i_i64[3][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            *(v532.m512i_u64[2]) = *(v532.m512i_u64[1]);
            v254 = *(v532.m512i_u64[2]);
            v532.m512i_i64[1] = v532.m512i_i64[3];
            v532.m512i_i64[2] = v532.m512i_i64[3];
            v532.m512i_i32[8] = 1;
            v532.m512i_i64[3] = v532.m512i_i64[4];
            v532.m512i_i64[4] = v254;
            if (v532.m512i_i64[1] == 0) {
                break;
            }
            *((v254) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            *(v532.m512i_u64[1]) = *v532.m512i_i8;
            v255 = *(v532.m512i_u64[1]);
            v532.m512i_i64[0] = v532.m512i_i64[2];
            v532.m512i_i64[1] = v532.m512i_i64[2];
            v532.m512i_i32[6] = 0;
            v532.m512i_i64[2] = v532.m512i_i64[3];
            v532.m512i_i64[3] = v255;
            if (v532.m512i_i64[0] == 0) {
                break;
            }
            *((v255) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            if (Da.class == 0) {
                // goto LABEL_315;
            }
            if (self.B == 0) {
                // goto LABEL_315;
            }
            if (self == 0) {
                break;
            }
            v531 = self.B(v532);
            if (NativeSupport.hasException()) {
                // goto LABEL_421;
            }
            if (((int)v531) != 0) {
                v363 = env;
                if (wX.class == 0) {
                    v358 = NativeSupport.raw(a1);
                    // goto LABEL_316;
                }
                v364 = NativeSupport.raw(a1, wX.class);
                if (v364 == 0) {
                    // goto LABEL_315;
                }
                v532.m512i_i64[0] = v364;
                v532.m512i_i64[1] = arg0[1];
                v532.m512i_i64[2] = 0x8BC905D00061008B;
                v532.m512i_i64[3] = v24;
                if (((int)(NativeSupport.raw(85367, v530))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_421;
                    }
                    if (lookup == 0) {
                        // goto LABEL_421;
                    }
                    v433 = Object.lookup();
                    // goto LABEL_421;
                    v187 = env;
                    if (Class.class == 0) {
                        // goto LABEL_417;
                    }
                    v435 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v187 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_417;
                    }
                    NativeSupport.raw(a1, v435, 0, MethodHandles.Lookup.class);
                    v187 = env;
                    if (String.class == 0) {
                        // goto LABEL_417;
                    }
                    NativeSupport.raw(a1, v435, 1, String.class);
                    v187 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_417;
                    }
                    NativeSupport.raw(a1, v435, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_421;
                    }
                    v442 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_421;
                    }
                    // goto LABEL_421;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_421;
                    }
                    v197 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_418;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v433.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_421;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_421;
                    }
                    v203 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_473;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v187 = env;
                    if (Class.class == 0) {
                        // goto LABEL_417;
                    }
                    v450 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v187 = env;
                    if (Object.class == 0) {
                        // goto LABEL_417;
                    }
                    NativeSupport.raw(a1, v450, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_421;
                    }
                    v203 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_473;
                    }
                    v456 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v450[1] = v456;
                    v450[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_421;
                    }
                    v459 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_421;
                    }
                    v187 = env;
                    if (Object.class == 0) {
                        // goto LABEL_417;
                    }
                    v461 = NativeSupport.raw(a1, 3, Object.class, 0, v450, v442);
                    v461[0] = v433;
                    v461[1] = "\u00a2";
                    v461[2] = v459;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_421;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_421;
                    }
                    v530 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_421;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_421;
                    }
                    v530 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_421;
                    }
                    v467 = NewGlobalRef(v530);
                    v530 = sub_46EF4360ED20(a1, 85367, v467);
                }
                v170 = env;
                if (Object.class == 0) {
                    // goto LABEL_386;
                }
                v366 = NativeSupport.raw(a1, 3, Object.class, 0);
                v366[0] = v532.m512i_i64[1];
                if (Long.class == 0) {
                    // goto LABEL_315;
                }
                if (Long.class == 0) {
                    // goto LABEL_315;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_315;
                }
                v372 = Long.valueOf();
                v366[1] = v372;
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                v373 = Long.valueOf();
                v366[2] = v373;
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_315;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_315;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_315;
                }
                v377 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (Integer.class == 0) {
                    // goto LABEL_315;
                }
                if (self.intValue == 0) {
                    // goto LABEL_315;
                }
                v532.m512i_i32[2] = v377.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                v532.m512i_i32[4] = v534;
                v532.m512i_i64[3] = arg0[1];
                v532.m512i_i64[4] = 0x8BCCEC47FAE7A572;
                v532.m512i_i64[5] = v24;
                if (((int)(NativeSupport.raw(85368, v530))) != 0) {
                    // goto LABEL_366;
                }
                if (Object.class == 0) {
                    // goto LABEL_421;
                }
                if (lookup == 0) {
                    // goto LABEL_421;
                }
                v380 = Object.lookup();
                // goto LABEL_421;
                v187 = env;
                if (Class.class == 0) {
                    // goto LABEL_417;
                }
                v382 = NativeSupport.raw(a1, 3, Class.class, 0);
                v187 = env;
                // label LABEL_417:
                v468 = NativeSupport.raw(a1);
                // goto LABEL_422;
                NativeSupport.raw(a1, v382, 2, v385);
                if (methodType == 0) {
                    // goto LABEL_421;
                }
                v389 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                // goto LABEL_421;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_421;
                }
                v197 = env;
                NativeSupport.raw(a1, aBxes);
                v380.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (Integer.class == 0) {
                    // goto LABEL_421;
                }
                v203 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_473;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v187 = env;
                if (Class.class == 0) {
                    // goto LABEL_417;
                }
                v397 = NativeSupport.raw(a1, 3, Class.class, 0);
                v187 = env;
                if (Object.class == 0) {
                    // goto LABEL_417;
                }
                NativeSupport.raw(a1, v397, 0, Object.class);
                v203 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_473;
                }
                v403 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v397[1] = v403;
                v397[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_421;
                }
                v406 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                v187 = env;
                v408 = NativeSupport.raw(a1, 3, Object.class, 0, v397, v389);
                v408[0] = v380;
                v408[1] = "\u00a2";
                v408[2] = v406;
                if (InternalUtil.class == 0) {
                    // goto LABEL_421;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_421;
                }
                v530 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_421;
                }
                v530 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                v414 = NewGlobalRef(v530);
                v530 = sub_46EF4360ED20(a1, 85368, v414);
                // label LABEL_366:
                v170 = env;
                v416 = NativeSupport.raw(a1, 3, Object.class, 0);
                v416[0] = v532.m512i_i64[3];
                v422 = Long.valueOf();
                v416[1] = v422;
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                v423 = Long.valueOf();
                v416[2] = v423;
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_421;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_421;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_421;
                }
                v427 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (Integer.class == 0) {
                    // goto LABEL_421;
                }
                if (self.intValue == 0) {
                    // goto LABEL_421;
                }
                v532.m512i_i32[6] = v427.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (wX.class == 0) {
                    // goto LABEL_421;
                }
                if (wX.class == 0) {
                    // goto LABEL_421;
                }
                if (self. >= init>) {
                    // goto LABEL_421;
                }
                if (v532.m512i_i64[0] != 0) {
                    super.<init>(v532.m512i_u64[1]);
                    if (0 != 0) {
                        // label LABEL_312:
                        PopLocalFrame(v364, v37, arg0);
                    }
                    return null;
                    // goto LABEL_421;
                }
                v203 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_421;
                // label LABEL_473:
                v468 = NativeSupport.raw(a1);
                // label LABEL_422:
                v361 = env;
                if ((NativeSupport.raw(a1, v468, Pl.class)) == 0) {
                    // goto LABEL_444;
                }
                // label LABEL_425:
                v532.m512i_i64[0] = 0x8BC8E1FB082D3814;
                v532.m512i_i64[1] = v24;
                if (((int)(NativeSupport.raw(85369, v530))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_440;
                    }
                    if (lookup == 0) {
                        // goto LABEL_440;
                    }
                    v485 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_440;
                    }
                    // goto LABEL_440;
                    if (Class.class == 0) {
                        // goto LABEL_440;
                    }
                    v487 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_440;
                    }
                    v487[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_440;
                    }
                    v487[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_440;
                    }
                    v487[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_440;
                    }
                    v494 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_440;
                    }
                    // goto LABEL_440;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_440;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_440;
                    }
                    v485.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_440;
                    }
                    // goto LABEL_440;
                    if (Class.class == 0) {
                        // goto LABEL_440;
                    }
                    v499 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_440;
                    }
                    v499[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_440;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_440;
                    }
                    v499[1] = Long.TYPE;
                    v499[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_440;
                    }
                    v508 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_440;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_440;
                    }
                    v510 = new Object[3];
                    v510[0] = v485;
                    v510[1] = "\u00e9";
                    v510[2] = v508;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_440;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_440;
                    }
                    v530 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_440;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_440;
                    }
                    v530 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_440;
                    }
                    v516 = NewGlobalRef(v530);
                    v530 = sub_46EF4360ED20(a1, 85369, v516);
                }
                if (Object.class == 0) {
                    // goto LABEL_440;
                }
                v472 = new Object[3];
                v472[0] = v468;
                if (Long.class == 0) {
                    // goto LABEL_440;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_440;
                }
                v477 = Long.valueOf();
                v472[1] = v477;
                if (NativeSupport.hasException()) {
                    // goto LABEL_440;
                }
                v478 = Long.valueOf();
                v472[2] = v478;
                if (NativeSupport.hasException()) {
                    // goto LABEL_440;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_440;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_440;
                }
                v482 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_440;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_440;
                }
                if (v482 != 0) {
                    Throw();
                    // goto LABEL_440;
                }
                // goto LABEL_437;
                // label LABEL_443:
                NativeSupport.raw(a1);
                // goto LABEL_444;
                // label LABEL_315:
                v358 = NativeSupport.exceptionOccurred();
                // goto LABEL_316;
                // label LABEL_386:
                v358 = NativeSupport.raw(a1);
                // goto LABEL_316;
                // goto LABEL_417;
                // label LABEL_421:
                v468 = NativeSupport.exceptionOccurred();
                // goto LABEL_422;
                // label LABEL_418:
                v468 = NativeSupport.raw(a1);
                // goto LABEL_422;
            }
            v257 = v534 - 1;
            if (v37 == 0) {
                v54 = v534 - 1;
                v57 = v544 + 1;
                if (((int)(v544 + 1)) >= 0x100) {
                    v531 = *((&0) + 1);
                    // goto LABEL_47;
                }
                // goto LABEL_48;
            }
            v158 = v534 - 1;
        }
        v357 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_315;
        v358 = NativeSupport.raw(a1);
        // label LABEL_316:
        v361 = env;
        if (Pl.class == 0) {
            // goto LABEL_443;
        }
        if ((NativeSupport.raw(a1, v358, Pl.class)) != 0) {
            // goto LABEL_425;
        }
        // label LABEL_444:
        Throw(v358);
        // label LABEL_440:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    private boolean d(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef37ebba80  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void J(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x4, CallStaticObjectMethodA x24, CallVoidMethodA x2, ExceptionCheck x207, ExceptionClear x18, ExceptionOccurred x31, GetArrayLength x6, GetObjectArrayElement x6, GetStaticLongField x1, GetStaticObjectField x35, IsInstanceOf x19, NewGlobalRef x14, NewObjectArray x62, NewStringUTF x28, PopLocalFrame x1, SetObjectArrayElement x184, Throw x9, ThrowNew x6
        return;
    }

    // native EA: 0x46ef37ec6e80  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean v(Object[] arg0) {
            byte v10;
            int v14;
            int v29;
            long v32;
            long v36;
            long v38;
            long v43;
            long v44;
            long v48;
            long v51;
            long v52;
            long v58;
            long v59;
            long v63;
            long v66;
            long v68;
            long v71;
            long v77;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v100;
            long v102;
            long v108;
            long v112;
            long v117;
            long v119;
            long v126;
            long v129;
            long v131;
            long v137;
            long v138;
            long v140;
            long v142;
            long v143;
            long v149;
            long v150;
            long v154;
            long v156;
            long v157;
            long v159;
            long v162;
            long v166;
            long v168;
            long v174;
            long v175;
            long v180;
            long v182;
            long v185;
            long v187;
            long v193;
            long v196;
            long v197;
            long v203;
            long v204;
            long v208;
            long v210;
            long v211;
            long v213;
            long v216;
            long v220;
            long v222;
            long v228;
            long v229;
            long v230;
            long v234;
            long v236;
            long v239;
            long v241;
            long v247;
            long v250;
            long v251;
            long v257;
            long v258;
            long v262;
            long v264;
            long v265;
            long v267;
            long v274;
            long v276;
            long v282;
            long v283;
            long v284;
            long v288;
            long v290;
            long v293;
            long v295;
            long v301;
            long v303;
            long v305;
            long v306;
            long v312;
            long v314;
            long v318;
            long v323;
            long v325;
            long v328;
            long v330;
            long v336;
            long v338;
            long v344;
            long v345;
            long v349;
            long v351;
            long v353;
            long v356;
            long v359;
            long v367;
            long v374;
            long v377;
            long v379;
            long v385;
            long v387;
            long v393;
            long v394;
            long v398;
            long v400;
            long v402;
            long v405;
            long v408;
            long v410;
            long v412;
            long v414;
            long v417;
            long v421;
            long v422;
            long v426;
            long v427;
            long v428;
            long v434;
            long v439;
            long v440;
            long v444;
            long v447;
            long v449;
            long v456;
            long v461;
            long v470;
            long v472;
            long v478;
            long v480;
            long v483;
            long v485;
            long v487;
            long v489;
            Object[] v495 = new Object[6];
            long v496;
            long v497;
            long v498;
            long v499;
            long v501;
            long v503;

        if (arg0 == 0) {
            // goto LABEL_426;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_427;
        }
        v10 = arg0[1] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_72:
            // goto LABEL_427;
        }
        if (arg0[1] == 0) {
            // goto LABEL_426;
        }
        v14 = arg0[1].intValue();
        if (arg0 == 0) {
            // goto LABEL_426;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof bf) == 0) {
            // label LABEL_73:
            // goto LABEL_72;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof wX) == 0) {
            // goto LABEL_73;
        }
        if (arg0 == 0) {
            // goto LABEL_426;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[4] instanceof wX) == 0) {
            // goto LABEL_73;
        }
        if (arg0 == 0) {
            // goto LABEL_426;
        }
        if ((((int)5) >= arg0.length) || (((int)5) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[5] instanceof i9) == 0) {
            // goto LABEL_73;
        }
        if (arg0 == 0) {
            // goto LABEL_426;
        }
        if ((((int)6) >= arg0.length) || (((int)6) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[6] instanceof Integer) == 0) {
            // goto LABEL_73;
        }
        if (arg0[6] == 0) {
            // goto LABEL_426;
        }
        v29 = arg0[6].intValue();
        if (arg0 == 0) {
            // goto LABEL_426;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // goto LABEL_73;
        }
        if (arg0[0] == 0) {
            // goto LABEL_426;
        }
        v503 = (int)(arg0[0].intValue());
        v32 = (((long)((int)(arg0[0].intValue()))) << 56) | (((long)v14) << 24);
        v36 = ((v29 & 0xFFFFFF) | v32) ^ Da.a;
        if (((int)(NativeSupport.raw(85385, v497))) == 0) {
            v66 = Object.lookup();
            return false;
            v68 = new Class[3];
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v77 = MethodType.methodType();
            v498 = v66.findStatic();
            return false;
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v66;
            v91[1] = "\u00e9";
            v91[2] = v89;
            v497 = InternalUtil.invokeMethodHandle();
            v497 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v497);
            v497 = sub_46EF4360ED20(a1, 85385, v97);
        }
        v38 = new Object[2];
        v43 = Long.valueOf();
        v38[0] = v43;
        v44 = Long.valueOf();
        v38[1] = v44;
        v48 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(85395, v497))) != 0) {
            // label LABEL_56:
            v51 = env;
            v52 = NativeSupport.raw(a1, 4, Object.class, 0, v38);
            v52[0] = *(arg0 + 1);
            v52[1] = *(arg0 + 1);
            v58 = Long.valueOf();
            v52[2] = v58;
            v59 = Long.valueOf();
            v52[3] = v59;
            v63 = InternalUtil.invokeSpread();
            if (v48 != 0) {
                return false;
            }
            if (((int)((int)(v63.booleanValue()))) != 0) {
                // goto LABEL_392;
            }
            if (((int)(NativeSupport.raw(85403, v497))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_359;
                }
                if (lookup == 0) {
                    // goto LABEL_359;
                }
                v303 = Object.lookup();
                // goto LABEL_359;
                v305 = env;
                if (Class.class == 0) {
                    // goto LABEL_360;
                }
                v306 = NativeSupport.raw(a1, 3, Class.class, 0);
                v305 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v306, 0, MethodHandles.Lookup.class);
                v305 = env;
                if (String.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v306, 1, String.class);
                v305 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v306, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_359;
                }
                v312 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_359;
                }
                // goto LABEL_359;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_359;
                }
                v314 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_361;
                }
                v489 = NativeSupport.raw(a1, aBxes);
                v498 = v303.findStatic();
                // goto LABEL_359;
                v305 = env;
                if (Class.class == 0) {
                    // goto LABEL_360;
                }
                v318 = NativeSupport.raw(a1, 3, Class.class, 0, v489, v312);
                v305 = env;
                if (Object.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v318, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_359;
                }
                v323 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_362:
                    v400 = NativeSupport.raw(a1);
                    // label LABEL_363:
                    v402 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // label LABEL_384:
                        // goto LABEL_431;
                    }
                    if ((NativeSupport.raw(a1, v400, Pl.class)) == 0) {
                        if ((v400 instanceof Pl) == 0) {
                            // goto LABEL_431;
                        }
                        // label LABEL_226:
                        // goto LABEL_227;
                    }
                    // goto LABEL_179;
                }
                v325 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v318[1] = v325;
                v318[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_359;
                }
                v328 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_359;
                }
                v305 = env;
                if (Object.class == 0) {
                    // goto LABEL_360;
                }
                v330 = NativeSupport.raw(a1, 3, Object.class, 0, v318);
                v330[0] = v303;
                v330[1] = "\u00a2";
                v330[2] = v328;
                if (InternalUtil.class == 0) {
                    // goto LABEL_359;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_359;
                }
                v497 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_359;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_359;
                }
                v497 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_359;
                }
                v336 = NewGlobalRef(v497);
                v497 = sub_46EF4360ED20(a1, 85403, v336);
            }
            v305 = env;
            if (Object.class == 0) {
                // goto LABEL_360;
            }
            v338 = NativeSupport.raw(a1, 3, Object.class, 0);
            v338[0] = *(arg0 + 1);
            if (Long.class == 0) {
                // goto LABEL_359;
            }
            if (Long.class == 0) {
                // goto LABEL_359;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_359;
            }
            v344 = Long.valueOf();
            v338[1] = v344;
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            v345 = Long.valueOf();
            v338[2] = v345;
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_359;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_359;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_359;
            }
            v349 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            if (((int)(NativeSupport.raw(85407, v497))) != 0) {
                // goto LABEL_346;
            }
            if (Object.class == 0) {
                // goto LABEL_359;
            }
            if (lookup == 0) {
                // goto LABEL_359;
            }
            v351 = Object.lookup();
            // goto LABEL_359;
            v305 = env;
            if (Class.class == 0) {
                // goto LABEL_360;
            }
            v353 = NativeSupport.raw(a1, 3, Class.class, 0);
            v305 = env;
            // label LABEL_360:
            v400 = NativeSupport.raw(a1);
            // goto LABEL_363;
            NativeSupport.raw(a1, v353, 2, v356);
            if (methodType == 0) {
                // goto LABEL_359;
            }
            v359 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            // goto LABEL_359;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_359;
            }
            v314 = env;
            NativeSupport.raw(a1, aBxes);
            v498 = v351.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            if (Boolean.class == 0) {
                // goto LABEL_359;
            }
            v323 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v305 = env;
            if (Class.class == 0) {
                // goto LABEL_360;
            }
            v367 = NativeSupport.raw(a1, 4, Class.class, 0);
            v305 = env;
            if (Object.class == 0) {
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, v367, 0, Object.class);
            v367[1] = Object.class;
            v323 = env;
            v374 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v367[2] = v374;
            v367[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_359;
            }
            v377 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            v305 = env;
            v379 = NativeSupport.raw(a1, 3, Object.class, 0, v367, v359);
            v379[0] = v351;
            v379[1] = "\u00a2";
            v379[2] = v377;
            if (InternalUtil.class == 0) {
                // goto LABEL_359;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_359;
            }
            v497 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_359;
            }
            v497 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            v385 = NewGlobalRef(v497);
            v497 = sub_46EF4360ED20(a1, 85407, v385);
            // label LABEL_346:
            v305 = env;
            v387 = NativeSupport.raw(a1, 4, Object.class, 0, v338);
            v387[0] = v400;
            v387[1] = v349;
            if (Long.class == 0) {
                // goto LABEL_359;
            }
            if (Long.class == 0) {
                // goto LABEL_359;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_359;
            }
            v393 = Long.valueOf();
            v387[2] = v393;
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            v394 = Long.valueOf();
            v387[3] = v394;
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_359;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_359;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_359;
            }
            v398 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            if (Boolean.class == 0) {
                // goto LABEL_359;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_359;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            if ((((int)v503) < 0) || (((int)((int)(v398.booleanValue()))) == 0)) {
                return false;
            }
            // label LABEL_392:
            if (Object.class == 0) {
                // goto LABEL_244;
            }
            // goto LABEL_244;
            v496 = 3;
            if (arg0[5] != 0) {
                arg0[5][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_244;
                }
                v421 = *(arg0 + 1);
                v422 = *(arg0 + 1);
                if ((*(arg0 + 1)) != 0) {
                    v422[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_244;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_244;
                    }
                    v250 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_410;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    v426 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v36 ^ 0x7F59B6C1512A[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_244;
                    }
                    v427 = *(arg0 + 1);
                    v428 = *(arg0 + 1);
                    if ((*(arg0 + 1)) != 0) {
                        v428[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_244;
                        }
                        if (Da.class == 0) {
                            // goto LABEL_244;
                        }
                        if (Da.class == 0) {
                            // goto LABEL_244;
                        }
                        v250 = env;
                        return false;
                        // goto LABEL_244;
                        // goto LABEL_410;
                    }
                }
            }
            // label LABEL_461:
            v480 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_244;
            v265 = NativeSupport.raw(a1);
            // label LABEL_411:
            v140 = env;
            if ((NativeSupport.raw(a1, v265, Pl.class)) != 0) {
                // goto LABEL_414;
            }
            // label LABEL_431:
            v414 = env;
            // goto LABEL_432;
            // label LABEL_430:
            NativeSupport.raw(a1);
            // goto LABEL_431;
            // goto LABEL_360;
            // goto LABEL_360;
            // goto LABEL_362;
            // label LABEL_359:
            v400 = NativeSupport.exceptionOccurred();
            // goto LABEL_363;
            // goto LABEL_362;
            // label LABEL_361:
            v400 = NativeSupport.raw(a1);
            // goto LABEL_363;
            // goto LABEL_103;
            // label LABEL_130:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_131;
        }
        v99 = Object.lookup();
        v51 = env;
        if (Class.class == 0) {
            // goto LABEL_130;
        }
        v102 = NativeSupport.raw(a1, 3, Class.class, 0);
        v51 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
        v51 = env;
        if (String.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v102, 1, String.class);
        v51 = env;
        if (MethodType.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v102, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_103;
        }
        v108 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (Da.class == 0) {
            // goto LABEL_103;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_103;
        }
        v112 = env;
        if (self.findStatic == 0) {
            v100 = NativeSupport.raw(a1);
            // goto LABEL_131;
        }
        NativeSupport.raw(a1, aBxes);
        v499 = v99.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (Boolean.class == 0) {
            // goto LABEL_103;
        }
        v117 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_274;
        }
        v501 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v51 = env;
        if (Class.class == 0) {
            // goto LABEL_130;
        }
        v119 = NativeSupport.raw(a1, 4, Class.class, 0);
        v51 = env;
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v119, 0, Object.class);
        v119[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_103;
        }
        v117 = env;
        if (Long.TYPE == 0) {
            // label LABEL_274:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_131;
        }
        v126 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v119[2] = v126;
        v119[3] = Long.TYPE;
        v129 = MethodType.methodType();
        v51 = env;
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        v131 = NativeSupport.raw(a1, 3, Object.class, 0, v119, v108);
        v131[0] = v99;
        v131[1] = "\u00a2";
        v131[2] = v129;
        v497 = InternalUtil.invokeMethodHandle();
        v497 = InternalUtil.spreadOf();
        v137 = NewGlobalRef(v497);
        v497 = sub_46EF4360ED20(a1, 85395, v137);
        // goto LABEL_56;
        // label LABEL_103:
        v100 = NativeSupport.exceptionOccurred();
        // label LABEL_131:
        v140 = env;
        if (Pl.class == 0) {
            // goto LABEL_430;
        }
        if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
            // goto LABEL_431;
        }
        if (((int)(NativeSupport.raw(85400, v497))) != 0) {
            // label LABEL_134:
            v142 = env;
            v143 = NativeSupport.raw(a1, 3, Object.class, 0);
            v143[0] = v100;
            v149 = Long.valueOf();
            v143[1] = v149;
            v150 = Long.valueOf();
            v143[2] = v150;
            v154 = InternalUtil.invokeSpread();
            if (v154 != 0) {
                Throw();
            } else {
                v405 = env;
                if (NullPointerException.class == 0) {
                    v157 = NativeSupport.raw(a1);
                    // goto LABEL_177;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_150;
            // goto LABEL_176;
        }
        // label LABEL_150:
        v157 = NativeSupport.exceptionOccurred();
        // label LABEL_177:
        v140 = env;
        if (Pl.class == 0) {
            // goto LABEL_430;
        }
        if ((NativeSupport.raw(a1, v157, Pl.class)) == 0) {
            // goto LABEL_431;
        }
        // label LABEL_179:
        // goto LABEL_180;
        v142 = env;
        if (Class.class == 0) {
            // goto LABEL_176;
        }
        v159 = NativeSupport.raw(a1, 3, Class.class, 0);
        v142 = env;
        // label LABEL_176:
        v157 = NativeSupport.raw(a1);
        // goto LABEL_177;
        NativeSupport.raw(a1, v159, 2, v162);
        if (methodType == 0) {
            // goto LABEL_150;
        }
        v166 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        // goto LABEL_150;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_150;
        }
        v168 = env;
        if (self.findStatic == 0) {
            v157 = NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        v483 = NativeSupport.raw(a1, aBxes);
        v156.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        if (Pl.class == 0) {
            // goto LABEL_383;
        }
        v174 = env;
        if (Class.class == 0) {
            // goto LABEL_271;
        }
        v175 = NativeSupport.raw(a1, 3, Class.class, 0, v483, v166);
        v174 = env;
        if (Object.class == 0) {
            // goto LABEL_271;
        }
        NativeSupport.raw(a1, v175, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_175;
        }
        v180 = env;
        if (Long.TYPE == 0) {
            v193 = NativeSupport.raw(a1);
            // goto LABEL_372;
        }
        v182 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v175[1] = v182;
        v175[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_175;
        }
        v185 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_175;
        }
        v174 = env;
        if (Object.class == 0) {
            // label LABEL_271:
            v193 = NativeSupport.raw(a1);
            // goto LABEL_372;
        }
        v187 = NativeSupport.raw(a1, 3, Object.class, 0, v175);
        v187[0] = v156;
        v187[1] = "\u00e9";
        v187[2] = v185;
        v497 = InternalUtil.invokeMethodHandle();
        v497 = InternalUtil.spreadOf();
        v408 = NewGlobalRef(v497);
        v497 = sub_46EF4360ED20(a1, 85400, v408);
        // goto LABEL_134;
        // label LABEL_175:
        v193 = NativeSupport.exceptionOccurred();
        // label LABEL_372:
        if ((v193 instanceof Pl) == 0) {
            // label LABEL_388:
            v414 = env;
            // label LABEL_432:
            NativeSupport.raw(a1, v193);
            return false;
        }
        // label LABEL_180:
        if (((int)(NativeSupport.raw(85411, v497))) != 0) {
            // goto LABEL_181;
        }
        // label LABEL_197:
        v211 = NativeSupport.exceptionOccurred();
        // label LABEL_224:
        v140 = env;
        if (Pl.class == 0) {
            // goto LABEL_430;
        }
        if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
            // goto LABEL_431;
        }
        // goto LABEL_226;
        v196 = env;
        if (Class.class == 0) {
            // goto LABEL_223;
        }
        v213 = NativeSupport.raw(a1, 3, Class.class, 0);
        v196 = env;
        // label LABEL_223:
        v211 = NativeSupport.raw(a1);
        // goto LABEL_224;
        NativeSupport.raw(a1, v213, 2, v216);
        if (methodType == 0) {
            // goto LABEL_197;
        }
        v220 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        // goto LABEL_197;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_197;
        }
        v222 = env;
        if (self.findStatic == 0) {
            v211 = NativeSupport.raw(a1);
            // goto LABEL_224;
        }
        v485 = NativeSupport.raw(a1, aBxes);
        v210.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (Pl.class == 0) {
            // label LABEL_383:
            v138 = NativeSupport.exceptionOccurred();
            // goto LABEL_384;
        }
        v228 = env;
        // label LABEL_272:
        v247 = NativeSupport.raw(a1);
        // goto LABEL_379;
        NativeSupport.raw(a1, v229, 0, v230);
        if (Long.class == 0) {
            // label LABEL_222:
            v247 = NativeSupport.exceptionOccurred();
            // goto LABEL_379;
        }
        v234 = env;
        v236 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v229[1] = v236;
        v229[2] = Long.TYPE;
        v239 = Object.methodType();
        v228 = env;
        v241 = NativeSupport.raw(a1, 3, Object.class, 0, v229);
        v241[0] = v210;
        v241[1] = "\u00e9";
        v241[2] = v239;
        v497 = InternalUtil.invokeMethodHandle();
        v497 = InternalUtil.spreadOf();
        v412 = NewGlobalRef(v497);
        v497 = sub_46EF4360ED20(a1, 85411, v412);
        // label LABEL_181:
        v196 = env;
        v197 = NativeSupport.raw(a1, 3, Object.class, 0);
        v197[0] = v193;
        v203 = Long.valueOf();
        v197[1] = v203;
        v204 = Long.valueOf();
        v197[2] = v204;
        v208 = InternalUtil.invokeSpread();
        if (v208 != 0) {
            Throw();
        } else {
            v410 = env;
            if (NullPointerException.class == 0) {
                v211 = NativeSupport.raw(a1);
                // goto LABEL_224;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_197;
        // goto LABEL_223;
        // goto LABEL_222;
        // goto LABEL_272;
        // goto LABEL_222;
        v247 = NativeSupport.raw(a1);
        // label LABEL_379:
        if ((v247 instanceof Pl) == 0) {
            // goto LABEL_388;
        }
        // label LABEL_227:
        if (((int)(NativeSupport.raw(85413, v497))) != 0) {
            // goto LABEL_228;
        }
        if (Object.class == 0) {
            // goto LABEL_244;
        }
        if (lookup == 0) {
            // goto LABEL_244;
        }
        v264 = Object.lookup();
        // goto LABEL_244;
        v250 = env;
        if (Class.class == 0) {
            // goto LABEL_410;
        }
        v267 = NativeSupport.raw(a1, 3, Class.class, 0);
        v250 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_410;
        }
        NativeSupport.raw(a1, v267, 0, MethodHandles.Lookup.class);
        v250 = env;
        if (String.class == 0) {
            // goto LABEL_410;
        }
        NativeSupport.raw(a1, v267, 1, String.class);
        v250 = env;
        if (MethodType.class == 0) {
            // goto LABEL_410;
        }
        NativeSupport.raw(a1, v267, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_244;
        }
        v274 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        // goto LABEL_244;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_244;
        }
        v276 = env;
        if (self.findStatic == 0) {
            v265 = NativeSupport.raw(a1);
            // goto LABEL_411;
        }
        v487 = NativeSupport.raw(a1, aBxes);
        v264.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (Pl.class == 0) {
            // goto LABEL_383;
        }
        v282 = env;
        // label LABEL_273:
        v301 = NativeSupport.raw(a1);
        // goto LABEL_386;
        NativeSupport.raw(a1, v283, 0, v284);
        if (Long.class == 0) {
            // label LABEL_269:
            v301 = NativeSupport.exceptionOccurred();
            // goto LABEL_386;
        }
        v288 = env;
        v290 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v283[1] = v290;
        v283[2] = Long.TYPE;
        v293 = MethodType.methodType();
        v282 = env;
        v295 = NativeSupport.raw(a1, 3, Object.class, 0, v283);
        v295[0] = v264;
        v295[1] = "\u00e9";
        v295[2] = v293;
        v497 = InternalUtil.invokeMethodHandle();
        v497 = InternalUtil.spreadOf();
        v417 = NewGlobalRef(v497);
        v497 = sub_46EF4360ED20(a1, 85413, v417);
        // label LABEL_228:
        v250 = env;
        v251 = NativeSupport.raw(a1, 3, Object.class, 0);
        v251[0] = v247;
        if (Long.class == 0) {
            // goto LABEL_244;
        }
        if (Long.class == 0) {
            // goto LABEL_244;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_244;
        }
        v257 = Long.valueOf();
        v251[1] = v257;
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        v258 = Long.valueOf();
        v251[2] = v258;
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_244;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_244;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_244;
        }
        v262 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (v262 != 0) {
            Throw();
            // label LABEL_244:
            v265 = NativeSupport.exceptionOccurred();
            // goto LABEL_411;
        }
        // goto LABEL_461;
        // label LABEL_410:
        v265 = NativeSupport.raw(a1);
        // goto LABEL_411;
        // goto LABEL_269;
        // goto LABEL_273;
        // goto LABEL_269;
        v301 = NativeSupport.raw(a1);
        // label LABEL_386:
        if ((v301 instanceof Pl) == 0) {
            // goto LABEL_388;
        }
        // label LABEL_414:
        if (((int)(NativeSupport.raw(85415, v497))) == 0) {
            v447 = Object.lookup();
            return false;
            v449 = new Class[3];
            v449[0] = MethodHandles.Lookup.class;
            v449[1] = String.class;
            v449[2] = MethodType.class;
            v456 = MethodType.methodType();
            return false;
            v447.findStatic();
            return false;
            v461 = new Class[3];
            v461[0] = Object.class;
            v461[1] = Long.TYPE;
            v461[2] = Long.TYPE;
            v470 = MethodType.methodType();
            v472 = new Object[3];
            v472[0] = v447;
            v472[1] = "\u00e9";
            v472[2] = v470;
            v497 = InternalUtil.invokeMethodHandle();
            v497 = InternalUtil.spreadOf();
            v478 = NewGlobalRef(v497);
            v497 = sub_46EF4360ED20(a1, 85415, v478);
        }
        v434 = new Object[3];
        v434[0] = v301;
        v439 = Long.valueOf();
        v434[1] = v439;
        v440 = Long.valueOf();
        v434[2] = v440;
        v444 = InternalUtil.invokeSpread();
        if (v444 != 0) {
            v414 = env;
            // goto LABEL_432;
        }
        // goto LABEL_426;
    }

    // native EA: 0x46ef37ecc5e0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean t(Object[] arg0) {
            byte v10;
            byte v15;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v33;
            long v39;
            long v40;
            long v44;
            long v48;
            long v51;
            long v56;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v80;
            long v85;
            long v86;
            long v88;
            long v90;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            long v112;
            long v118;
            long v120;
            long v126;
            long v128;
            long v134;
            long v138;
            long v140;
            long v146;
            long v148;
            long v150;
            long v152;
            long v159;
            long v164;
            long v167;
            long v175;
            long v177;
            long v183;
            long v188;
            long v194;
            long v196;
            long v198;
            long v201;
            long v206;
            long v210;
            long v212;
            long v218;
            long v220;
            long v222;
            long v228;
            long v229;
            long v230;
            long v232;
            long v234;
            long v240;
            long v249;
            long v256;
            long v259;
            long v261;
            long v267;
            long v271;
            long v272;
            long v278;
            long v279;
            long v283;
            long v285;
            long v286;
            long v288;
            long v290;
            long v293;
            long v297;
            long v299;
            long v304;
            long v305;
            long v310;
            long v312;
            long v316;
            long v317;
            long v320;
            long v326;
            long v327;
            long v331;
            long v332;
            long v337;
            long v339;
            long v346;
            long v351;
            long v354;
            long v362;
            long v364;
            long v371;
            long v374;
            long v379;
            long v385;
            long v390;
            byte v392;
            long v399;
            long v401;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;

        if (arg0 == 0) {
            // goto LABEL_282;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_283;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_42;
        }
        if (arg0[1] == 0) {
            // label LABEL_282:
            // label LABEL_283:
            return false;
        }
        arg0[1].longValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v15 = arg0[3] instanceof i9;
        if (v15 == 0) {
            // label LABEL_42:
            // goto LABEL_283;
        }
        if (((int)(NativeSupport.raw(85387, v408))) == 0) {
            v409 = Object.lookup();
            return false;
            v48 = new Class[3];
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v56 = MethodType.methodType();
            v409 = v409.findStatic();
            return false;
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v409;
            v71[1] = "\u00e9";
            v71[2] = v69;
            v408 = InternalUtil.invokeMethodHandle();
            v408 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v408);
            v408 = sub_46EF4360ED20(a1, 85387, v77);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (v30 != 0) {
            // goto LABEL_27;
        }
        if (arg0.length <= 0) {
            v80 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                v88 = NativeSupport.raw(a1);
                v90 = env;
                if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                    if ((v88 instanceof Pl) == 0) {
                        // goto LABEL_332;
                    }
                    // goto LABEL_270;
                }
                // goto LABEL_230;
                // goto LABEL_331;
            }
            // goto LABEL_99;
        }
        v80 = env;
        if (bf.class == 0) {
            // goto LABEL_227;
        }
        if ((NativeSupport.raw(a1, arg0[0], bf.class)) == 0) {
            // goto LABEL_97;
        }
        if (arg0.length <= 2) {
            // goto LABEL_98;
        }
        v80 = env;
        if (wX.class == 0) {
            // label LABEL_227:
            v110 = NativeSupport.raw(a1);
            // goto LABEL_228;
        }
        if ((NativeSupport.raw(a1, arg0[2], wX.class)) == 0) {
            // label LABEL_97:
            // label LABEL_98:
            v80 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_100:
            v110 = NativeSupport.exceptionOccurred();
            // goto LABEL_228;
            // goto LABEL_227;
        }
        if (((int)(NativeSupport.raw(85389, v408))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_100;
            }
            if (lookup == 0) {
                // goto LABEL_100;
            }
            v409 = Object.lookup();
            // goto LABEL_100;
            v95 = env;
            if (Class.class == 0) {
                // goto LABEL_316;
            }
            v188 = NativeSupport.raw(a1, 3, Class.class, 0);
            v95 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v188, 0, MethodHandles.Lookup.class);
            v95 = env;
            if (String.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v188, 1, String.class);
            v95 = env;
            if (MethodType.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v188, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_100;
            }
            v194 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            // goto LABEL_100;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_100;
            }
            v196 = env;
            if (self.findStatic == 0) {
                // label LABEL_325:
                v110 = NativeSupport.raw(a1);
                // label LABEL_228:
                v90 = env;
                if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                    if ((v110 instanceof Pl) == 0) {
                        // goto LABEL_332;
                    }
                    // goto LABEL_270;
                }
                // goto LABEL_230;
                // label LABEL_331:
                NativeSupport.raw(a1);
                // goto LABEL_332;
            }
            v399 = NativeSupport.raw(a1, aBxes);
            v411 = v409.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (Kr.class == 0) {
                // goto LABEL_100;
            }
            v95 = env;
            if (Class.class == 0) {
                // goto LABEL_316;
            }
            v198 = NativeSupport.raw(a1, 5, Class.class, 0, v399, v194, MethodHandles.Lookup.class, v408);
            v95 = env;
            if (Object.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v198, 0, Object.class);
            v198[1] = Object.class;
            v201 = env;
            NativeSupport.raw(a1, v198, 2, Object.class);
            if (Long.class == 0) {
                // goto LABEL_100;
            }
            v80 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_227;
            }
            v206 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v198[3] = v206;
            v198[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_100;
            }
            v210 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v95 = env;
            if (Object.class == 0) {
                // label LABEL_316:
                v110 = NativeSupport.raw(a1);
                // goto LABEL_228;
            }
            v212 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
            v212[0] = v409;
            v212[1] = "\u00a2";
            v212[2] = v210;
            if (InternalUtil.class == 0) {
                // goto LABEL_100;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_100;
            }
            v408 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_100;
            }
            v408 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v218 = NewGlobalRef(v408);
            v408 = sub_46EF4360ED20(a1, 85389, v218);
        }
        v95 = env;
        if (Object.class == 0) {
            // goto LABEL_316;
        }
        v96 = NativeSupport.raw(a1, 5, Object.class, 0, v20);
        v96[0] = arg0[3];
        v96[1] = arg0[0];
        v96[2] = arg0[2];
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_100;
        }
        v102 = Long.valueOf();
        v96[3] = v102;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v103 = Long.valueOf();
        v96[4] = v103;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_100;
        }
        v107 = InternalUtil.invokeSpread();
        v109 = env;
        if (NativeSupport.hasException()) {
            v110 = NativeSupport.raw(a1);
            // goto LABEL_228;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_100;
        }
        if (((int)(NativeSupport.raw(85391, v408))) != 0) {
            // goto LABEL_191;
        }
        if (Object.class == 0) {
            // goto LABEL_100;
        }
        if (lookup == 0) {
            // goto LABEL_100;
        }
        v232 = Object.lookup();
        // goto LABEL_100;
        v95 = env;
        if (Class.class == 0) {
            // goto LABEL_316;
        }
        v234 = NativeSupport.raw(a1, 3, Class.class, 0);
        v95 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_316;
        }
        NativeSupport.raw(a1, v234, 0, MethodHandles.Lookup.class);
        v95 = env;
        if (String.class == 0) {
            // goto LABEL_316;
        }
        NativeSupport.raw(a1, v234, 1, String.class);
        v95 = env;
        if (MethodType.class == 0) {
            // goto LABEL_316;
        }
        NativeSupport.raw(a1, v234, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_100;
        }
        v240 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (Da.class == 0) {
            // goto LABEL_100;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_100;
        }
        v196 = env;
        if (self.findStatic == 0) {
            // goto LABEL_325;
        }
        NativeSupport.raw(a1, aBxes);
        v410 = v232.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (Boolean.class == 0) {
            // goto LABEL_100;
        }
        v80 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_227;
        }
        v412 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v95 = env;
        if (Class.class == 0) {
            // goto LABEL_316;
        }
        v249 = NativeSupport.raw(a1, 3, Class.class, 0);
        v95 = env;
        if (Object.class == 0) {
            // goto LABEL_316;
        }
        NativeSupport.raw(a1, v249, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        v80 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_227;
        }
        v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v249[1] = v256;
        v249[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_100;
        }
        v259 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v95 = env;
        if (Object.class == 0) {
            // goto LABEL_316;
        }
        v261 = NativeSupport.raw(a1, 3, Object.class, 0, v249, v240);
        v261[0] = v232;
        v261[1] = "\u00a2";
        v261[2] = v259;
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_100;
        }
        v408 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_100;
        }
        v408 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v267 = NewGlobalRef(v408);
        v408 = sub_46EF4360ED20(a1, 85391, v267);
        // label LABEL_191:
        v220 = env;
        if (Object.class != 0) {
            v222 = NativeSupport.raw(a1, 3, Object.class, 0, v96);
            v222[0] = v107;
            v228 = Long.valueOf();
            v222[1] = v228;
            v229 = Long.valueOf();
            v222[2] = v229;
            v390 = InternalUtil.invokeSpread();
            v392 = v390.booleanValue();
            if (v392 != 0) {
                return false;
            }
            // label LABEL_27:
            if (((int)(NativeSupport.raw(85397, v408))) != 0) {
                // goto LABEL_28;
            }
            // label LABEL_77:
            v86 = NativeSupport.exceptionOccurred();
            // goto LABEL_128;
            v32 = env;
            v112 = NativeSupport.raw(a1, 3, Class.class, 0);
            v32 = env;
            NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
            v32 = env;
            NativeSupport.raw(a1, v112, 1, String.class);
            v32 = env;
            NativeSupport.raw(a1, v112, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_77;
            }
            v118 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            // goto LABEL_77;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_77;
            }
            v120 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v85.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_77;
                }
                v126 = env;
                v410 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_127;
                }
                v128 = NativeSupport.raw(a1, 3, Class.class, 0);
                v32 = env;
                if (Object.class == 0) {
                    // goto LABEL_127;
                }
                NativeSupport.raw(a1, v128, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_77;
                }
                v126 = env;
                v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v128[1] = v134;
                v128[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_77;
                }
                v138 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_77;
                }
                v32 = env;
                v140 = NativeSupport.raw(a1, 3, Object.class, 0, v128, v118);
                v140[0] = v85;
                v140[1] = "\u00e9";
                v140[2] = v138;
                v408 = InternalUtil.invokeMethodHandle();
                v408 = InternalUtil.spreadOf();
                v146 = NewGlobalRef(v408);
                v408 = sub_46EF4360ED20(a1, 85397, v146);
                // label LABEL_28:
                v32 = env;
                v33 = NativeSupport.raw(a1, 3, Object.class, 0);
                v33[0] = arg0[3];
                v39 = Long.valueOf();
                v33[1] = v39;
                v40 = Long.valueOf();
                v33[2] = v40;
                v44 = InternalUtil.invokeSpread();
                v44.booleanValue();
                return false;
                // goto LABEL_77;
                // goto LABEL_127;
                // goto LABEL_77;
                // goto LABEL_127;
                v86 = NativeSupport.raw(a1);
            } else {
                v86 = NativeSupport.raw(a1);
            }
            // label LABEL_128:
            v148 = env;
            if ((NativeSupport.raw(a1, v86, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(85402, v408))) == 0) {
                    v150 = Object.lookup();
                    return false;
                    v152 = new Class[3];
                    v152[0] = MethodHandles.Lookup.class;
                    v152[1] = String.class;
                    v152[2] = MethodType.class;
                    v159 = MethodType.methodType();
                    return false;
                    v150.findStatic();
                    return false;
                    v164 = new Class[3];
                    v167 = env;
                    NativeSupport.raw(a1, v164, 0, Object.class);
                    v164[1] = Long.TYPE;
                    v164[2] = Long.TYPE;
                    v175 = MethodType.methodType();
                    v177 = new Object[3];
                    v177[0] = v150;
                    v177[1] = "\u00e9";
                    v177[2] = v175;
                    v408 = InternalUtil.invokeMethodHandle();
                    v408 = InternalUtil.spreadOf();
                    v183 = NewGlobalRef(v408);
                    // goto LABEL_315;
                }
                // label LABEL_271:
                v320 = new Object[3];
                v320[0] = v86;
                v326 = Long.valueOf();
                v320[1] = v326;
                v327 = Long.valueOf();
                v320[2] = v327;
                v331 = InternalUtil.invokeSpread();
                if (v331 != 0) {
                    // goto LABEL_281;
                }
                // goto LABEL_282;
            }
            // label LABEL_332:
            v332 = env;
            // goto LABEL_333;
            // label LABEL_286:
            NativeSupport.raw(a1);
            // goto LABEL_332;
            // label LABEL_127:
            v86 = NativeSupport.raw(a1);
            // goto LABEL_128;
            v230 = NativeSupport.exceptionOccurred();
        } else {
            v230 = NativeSupport.raw(a1);
        }
        v90 = env;
        if (Pl.class == 0) {
            // goto LABEL_331;
        }
        if ((NativeSupport.raw(a1, v230, Pl.class)) == 0) {
            v374 = env;
            // goto LABEL_343;
        }
        // label LABEL_230:
        if (((int)(NativeSupport.raw(85393, v408))) != 0) {
            // goto LABEL_231;
        }
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        if (lookup == 0) {
            // goto LABEL_247;
        }
        v288 = Object.lookup();
        // goto LABEL_247;
        v271 = env;
        if (Class.class == 0) {
            // goto LABEL_267;
        }
        v290 = NativeSupport.raw(a1, 3, Class.class, 0);
        v271 = env;
        // label LABEL_267:
        v286 = NativeSupport.raw(a1);
        // goto LABEL_268;
        NativeSupport.raw(a1, v290, 2, v293);
        if (methodType == 0) {
            // goto LABEL_247;
        }
        v297 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_247;
        }
        // goto LABEL_247;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_247;
        }
        v299 = env;
        if (self.findStatic == 0) {
            v286 = NativeSupport.raw(a1);
            // goto LABEL_268;
        }
        v401 = NativeSupport.raw(a1, aBxes);
        v288.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_247;
        }
        if (Pl.class == 0) {
            v331 = NativeSupport.exceptionOccurred();
            // label LABEL_281:
            v332 = env;
            // label LABEL_333:
            NativeSupport.raw(a1, v331);
            return false;
        }
        v304 = env;
        if (Class.class == 0) {
            // goto LABEL_341;
        }
        v305 = NativeSupport.raw(a1, 3, Class.class, 0, v401, v297, MethodHandles.Lookup.class);
        v304 = env;
        if (Object.class == 0) {
            // goto LABEL_341;
        }
        NativeSupport.raw(a1, v305, 0, Object.class);
        v310 = env;
        if (Long.TYPE == 0) {
            v317 = NativeSupport.raw(a1);
            // goto LABEL_342;
        }
        v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v305[1] = v312;
        v305[2] = Long.TYPE;
        v316 = Object.methodType();
        v304 = env;
        v379 = NativeSupport.raw(a1, 3, Object.class, 0, v305);
        v379[0] = v288;
        v379[1] = "\u00e9";
        v379[2] = v316;
        v408 = InternalUtil.invokeMethodHandle();
        v408 = InternalUtil.spreadOf();
        v385 = NewGlobalRef(v408);
        v408 = sub_46EF4360ED20(a1, 85393, v385);
        // label LABEL_231:
        v271 = env;
        v272 = NativeSupport.raw(a1, 3, Object.class, 0);
        v272[0] = v230;
        v278 = Long.valueOf();
        v272[1] = v278;
        v279 = Long.valueOf();
        v272[2] = v279;
        v283 = InternalUtil.invokeSpread();
        v285 = env;
        if (NativeSupport.hasException()) {
            v286 = NativeSupport.raw(a1);
            // label LABEL_268:
            v148 = env;
            if (Pl.class == 0) {
                // goto LABEL_286;
            }
            if ((NativeSupport.raw(a1, v286, Pl.class)) == 0) {
                // goto LABEL_332;
            }
            // goto LABEL_270;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v283 != 0) {
                Throw(v283);
            } else {
                v371 = env;
                if (NullPointerException.class == 0) {
                    v286 = NativeSupport.raw(a1);
                    // goto LABEL_268;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_247:
        v286 = NativeSupport.exceptionOccurred();
        // goto LABEL_268;
        // goto LABEL_267;
        // goto LABEL_266;
        // label LABEL_341:
        v317 = NativeSupport.raw(a1);
        // goto LABEL_342;
        // label LABEL_266:
        v317 = NativeSupport.exceptionOccurred();
        // label LABEL_342:
        v374 = env;
        // label LABEL_343:
        if ((NativeSupport.raw(a1, v317, Pl.class)) == 0) {
            // goto LABEL_332;
        }
        // label LABEL_270:
        if (((int)(NativeSupport.raw(85394, v408))) != 0) {
            // goto LABEL_271;
        }
        v337 = Object.lookup();
        v339 = new Class[3];
        v339[0] = MethodHandles.Lookup.class;
        v339[1] = String.class;
        v339[2] = MethodType.class;
        v346 = MethodType.methodType();
        v337.findStatic();
        v351 = new Class[3];
        v354 = env;
        NativeSupport.raw(a1, v351, 0, Object.class);
        v351[1] = Long.TYPE;
        v351[2] = Long.TYPE;
        v362 = MethodType.methodType();
        v364 = new Object[3];
        v364[0] = v337;
        v364[1] = "\u00e9";
        v364[2] = v362;
        v408 = InternalUtil.invokeMethodHandle();
        v408 = InternalUtil.spreadOf();
        v183 = NewGlobalRef(v408);
        // label LABEL_315:
        v408 = sub_46EF4360ED20(a1, 85394, v183);
        // goto LABEL_271;
    }

    // native EA: 0x46ef37ed0980  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean A(Object[] arg0) {
            byte v11;
            byte v16;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v38;
            long v43;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v67;
            byte v75;
            long v83;
            long v88;
            long v91;
            long v92;
            long v97;
            long v98;
            long v105;
            long v111;
            long v118;
            long v128;
            long v130;
            long v136;
            long v139;
            long v144;
            long v145;
            long v151;
            long v153;
            long v159;
            long v164;
            long v174;
            long v176;
            long v182;
            long v186;
            long v192;
            long v193;
            long v197;
            long v199;
            long v201;
            long v202;
            long v208;
            long v210;
            long v216;
            long v218;
            long v224;
            long v227;
            long v229;
            long v235;
            long v237;
            long v243;
            long v244;
            long v248;
            byte v250;
            long v251;
            long v253;
            long v255;
            long v258;
            long v263;
            long v269;
            long v272;
            long v289;
            long v291;
            long v297;
            long v300;
            long v303;
            long v305;
            long v306;
            long v309;
            long v313;
            long v315;
            long v321;
            long v322;
            long v327;
            long v329;
            long v332;
            long v334;
            long v340;
            long v341;
            long v345;
            long v346;
            byte v348;
            long v349;
            long v351;
            long v357;
            long v358;
            long v362;
            long v364;
            long v366;
            long v368;
            long v374;
            long v379;
            long v387;
            long v389;
            long v395;
            long v397;
            long v402;
            long v403;
            long v407;
            long v409;
            long v415;
            long v423;
            long v433;
            long v435;
            long v439;
            long v442;
            long v447;
            long v448;
            long v452;
            long v457;
            long v458;
            long v460;
            long v462;
            long v464;
            long v471;
            long v476;
            long v485;
            long v487;
            long v493;
            long v495;
            long v500;
            long v501;
            long v506;
            long v509;
            long v511;
            long v518;
            long v523;
            long v532;
            long v534;
            long v540;
            long v542;
            long v547;
            long v548;
            long v552;
            long v565;
            long v574;
            long v575;
            long v576;
            long v577;
            long v578;
            long v580;

        if (arg0 == 0) {
            // goto LABEL_488;
        }
        if (arg0.length <= 4) {
            // label LABEL_3:
            // goto LABEL_489;
        }
        v11 = arg0[4] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_27;
        }
        if (arg0[4] == 0) {
            // label LABEL_488:
            // label LABEL_489:
            // goto LABEL_490;
        }
        arg0[4].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof bf;
        if (v16 == 0) {
            // label LABEL_27:
            // goto LABEL_489;
        }
        if (((int)(NativeSupport.raw(85392, v574))) == 0) {
            v577 = Object.lookup();
            return false;
            v35 = new Class[3];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v43 = MethodType.methodType();
            v577 = v577.findStatic();
            return false;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v577;
            v58[1] = "\u00e9";
            v58[2] = v56;
            v574 = InternalUtil.invokeMethodHandle();
            v574 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 85392, v64);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        v67 = env;
        v575 = NativeSupport.raw(a1, self);
        if (arg0.length <= 1) {
            // label LABEL_59:
            // goto LABEL_60;
        }
        v75 = arg0[1] instanceof Integer;
        if (v75 == 0) {
            // label LABEL_224:
            // goto LABEL_60;
        }
        if (arg0[1] == 0) {
            // goto LABEL_225;
        }
        v576 = arg0[1].intValue();
        if (arg0.length <= 2) {
            // goto LABEL_59;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_226;
        }
        if (arg0[2] == 0) {
            // label LABEL_225:
            // label LABEL_60:
            // label LABEL_490:
            return false;
        }
        v578 = arg0[2].intValue();
        if (arg0.length <= 3) {
            // goto LABEL_59;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // label LABEL_226:
            // goto LABEL_224;
        }
        if (arg0[3] == 0) {
            // goto LABEL_225;
        }
        v580 = arg0[3].intValue();
        if (((int)(NativeSupport.raw(85396, v574))) == 0) {
            v253 = Object.lookup();
            return false;
            v255 = new Class[3];
            v258 = env;
            NativeSupport.raw(a1, v255, 0, MethodHandles.Lookup.class);
            v255[1] = String.class;
            v255[2] = MethodType.class;
            v263 = MethodType.methodType();
            v253.findStatic();
            v269 = new Class[6];
            v272 = env;
            NativeSupport.raw(a1, v269, 0, Object.class);
            v269[1] = Integer.TYPE;
            v269[2] = Integer.TYPE;
            v269[3] = Integer.TYPE;
            v269[4] = Long.TYPE;
            v269[5] = Long.TYPE;
            v289 = MethodType.methodType();
            v291 = new Object[3];
            v291[0] = v253;
            v291[1] = "\u00a2";
            v291[2] = v289;
            v574 = InternalUtil.invokeMethodHandle();
            v574 = InternalUtil.spreadOf();
            v297 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 85396, v297);
        }
        v83 = new Object[6];
        v83[0] = v575;
        v88 = Integer.valueOf();
        v83[1] = v88;
        v91 = Integer.valueOf();
        v83[2] = v91;
        v92 = Integer.valueOf();
        v83[3] = v92;
        v97 = Long.valueOf();
        v83[4] = v97;
        v98 = Long.valueOf();
        v83[5] = v98;
        InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(85398, v574))) == 0) {
            v576 = Object.lookup();
            return false;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v111 = MethodType.methodType();
            v576 = v576.findStatic();
            v118 = new Class[4];
            v118[0] = Object.class;
            v118[1] = Object.class;
            v118[2] = Long.TYPE;
            v118[3] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v576;
            v130[1] = "\u00a2";
            v130[2] = v128;
            v574 = InternalUtil.invokeMethodHandle();
            v574 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 85398, v136);
        }
        v139 = new Object[4];
        v139[0] = arg0[0];
        v139[1] = self.S;
        v144 = Long.valueOf();
        v139[2] = v144;
        v145 = Long.valueOf();
        v139[3] = v145;
        v575 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(85399, v574))) == 0) {
            v151 = Object.lookup();
            return false;
            v153 = new Class[3];
            v153[0] = MethodHandles.Lookup.class;
            v153[1] = String.class;
            v153[2] = MethodType.class;
            v159 = MethodType.methodType();
            return false;
            v576 = v151.findStatic();
            return false;
            v164 = new Class[5];
            v164[0] = Object.class;
            v164[1] = Object.class;
            v164[2] = Object.class;
            v164[3] = Long.TYPE;
            v164[4] = Long.TYPE;
            v174 = MethodType.methodType();
            v176 = new Object[3];
            v176[0] = v151;
            v176[1] = "\u00a2";
            v176[2] = v174;
            v574 = InternalUtil.invokeMethodHandle();
            v574 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 85399, v182);
        }
        v186 = new Object[5];
        v186[0] = v575;
        v186[1] = arg0[0];
        v186[2] = self.S;
        v192 = Long.valueOf();
        v186[3] = v192;
        v193 = Long.valueOf();
        v186[4] = v193;
        v197 = InternalUtil.invokeSpread();
        if (v32 != 0) {
            // goto LABEL_313;
        }
        if (((int)(NativeSupport.raw(85401, v574))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_222;
            }
            if (lookup == 0) {
                // goto LABEL_222;
            }
            v199 = Object.lookup();
            // goto LABEL_222;
            v201 = env;
            if (Class.class == 0) {
                // goto LABEL_259;
            }
            v202 = NativeSupport.raw(a1, 3, Class.class, 0);
            v201 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
            v201 = env;
            if (String.class == 0) {
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, v202, 1, String.class);
            v201 = env;
            if (MethodType.class == 0) {
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, v202, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_222;
            }
            v208 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            // goto LABEL_222;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_222;
            }
            v210 = env;
            if (self.findStatic == 0) {
                v251 = NativeSupport.raw(a1);
                // goto LABEL_260;
            }
            NativeSupport.raw(a1, aBxes);
            v575 = v199.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            if (Boolean.class == 0) {
                // goto LABEL_222;
            }
            v216 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_258;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v201 = env;
            if (Class.class == 0) {
                // goto LABEL_259;
            }
            v218 = NativeSupport.raw(a1, 3, Class.class, 0);
            v201 = env;
            if (Object.class == 0) {
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, v218, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_222:
                v251 = NativeSupport.exceptionOccurred();
                // goto LABEL_260;
            }
            v216 = env;
            if (Long.TYPE == 0) {
                // label LABEL_258:
                v251 = NativeSupport.raw(a1);
                // goto LABEL_260;
            }
            v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v218[1] = v224;
            v218[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_222;
            }
            v227 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            v201 = env;
            if (Object.class == 0) {
                // goto LABEL_259;
            }
            v229 = NativeSupport.raw(a1, 3, Object.class, 0, v218, v208);
            v229[0] = v199;
            v229[1] = "\u00a2";
            v229[2] = v227;
            if (InternalUtil.class == 0) {
                // goto LABEL_222;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_222;
            }
            v574 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_222;
            }
            v574 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_222;
            }
            v235 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 85401, v235);
        }
        v201 = env;
        if (Object.class == 0) {
            // label LABEL_259:
            v251 = NativeSupport.raw(a1);
            // label LABEL_260:
            v300 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_493;
            }
            if ((NativeSupport.raw(a1, v251, Pl.class)) == 0) {
                v341 = env;
                // label LABEL_300:
                v348 = NativeSupport.raw(a1, v251, Pl.class);
                // goto LABEL_447;
            }
            if (((int)(NativeSupport.raw(85404, v574))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_443;
                }
                if (lookup == 0) {
                    // goto LABEL_443;
                }
                v303 = Object.lookup();
                // goto LABEL_443;
                v305 = env;
                if (Class.class == 0) {
                    // goto LABEL_395;
                }
                v306 = NativeSupport.raw(a1, 3, Class.class, 0);
                v305 = env;
                // label LABEL_395:
                v345 = NativeSupport.raw(a1);
                // goto LABEL_445;
                NativeSupport.raw(a1, v306, 2, v309);
                if (methodType == 0) {
                    // goto LABEL_443;
                }
                v313 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_443;
                }
                // goto LABEL_443;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_443;
                }
                v315 = env;
                if (self.findStatic == 0) {
                    v345 = NativeSupport.raw(a1);
                    // goto LABEL_445;
                }
                v565 = NativeSupport.raw(a1, aBxes);
                v577 = v303.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_443;
                }
                if (Pl.class == 0) {
                    v346 = NativeSupport.exceptionOccurred();
                    // label LABEL_487:
                    v552 = env;
                    // label LABEL_494:
                    NativeSupport.raw(a1, v346);
                    return false;
                }
                v321 = env;
                if (Class.class == 0) {
                    // goto LABEL_298;
                }
                v322 = NativeSupport.raw(a1, 3, Class.class, 0, v565, v313, MethodHandles.Lookup.class);
                v321 = env;
                if (Object.class == 0) {
                    // goto LABEL_298;
                }
                NativeSupport.raw(a1, v322, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_290;
                }
                v327 = env;
                if (Long.TYPE == 0) {
                    v340 = NativeSupport.raw(a1);
                    // goto LABEL_299;
                }
                v329 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v322[1] = v329;
                v322[2] = Long.TYPE;
                // label LABEL_290:
                // label LABEL_299:
                v341 = env;
                // goto LABEL_300;
                v321 = env;
                if (Object.class == 0) {
                    // label LABEL_298:
                    v340 = NativeSupport.raw(a1);
                    // goto LABEL_299;
                }
                v334 = NativeSupport.raw(a1, 3, Object.class, 0, v322);
                v334[0] = v303;
                v334[1] = "\u00e9";
                v334[2] = v332;
                if (InternalUtil.class == 0) {
                    // goto LABEL_290;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_290;
                }
                v574 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_290;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_290;
                }
                v574 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_290;
                }
                v349 = NewGlobalRef(v574);
                v574 = sub_46EF4360ED20(a1, 85404, v349);
            }
            v305 = env;
            v351 = NativeSupport.raw(a1, 3, Object.class, 0);
            v351[0] = v251;
            v357 = Long.valueOf();
            v351[1] = v357;
            v358 = Long.valueOf();
            v351[2] = v358;
            v362 = InternalUtil.invokeSpread();
            v364 = env;
            if (NativeSupport.hasException()) {
                v345 = NativeSupport.raw(a1);
                // goto LABEL_445;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v362 != 0) {
                    Throw(v362);
                } else {
                    v506 = env;
                    if (NullPointerException.class == 0) {
                        v345 = NativeSupport.raw(a1);
                        // label LABEL_445:
                        v460 = env;
                        v348 = NativeSupport.raw(a1, v345, Pl.class);
                        // label LABEL_447:
                        if (v348 != 0) {
                            if (((int)(NativeSupport.raw(85406, v574))) == 0) {
                                v509 = Object.lookup();
                                return false;
                                v511 = new Class[3];
                                v511[0] = MethodHandles.Lookup.class;
                                v511[1] = String.class;
                                v511[2] = MethodType.class;
                                v518 = MethodType.methodType();
                                return false;
                                v577 = v509.findStatic();
                                return false;
                                v523 = new Class[3];
                                v523[0] = Object.class;
                                v523[1] = Long.TYPE;
                                v523[2] = Long.TYPE;
                                v532 = MethodType.methodType();
                                v534 = new Object[3];
                                v534[0] = v509;
                                v534[1] = "\u00e9";
                                v534[2] = v532;
                                v574 = InternalUtil.invokeMethodHandle();
                                v574 = InternalUtil.spreadOf();
                                v540 = NewGlobalRef(v574);
                                v574 = sub_46EF4360ED20(a1, 85406, v540);
                            }
                            v542 = new Object[3];
                            v542[0] = v345;
                            v547 = Long.valueOf();
                            v542[1] = v547;
                            v548 = Long.valueOf();
                            v542[2] = v548;
                            v346 = InternalUtil.invokeSpread();
                            // goto LABEL_485;
                            return false;
                        }
                        // label LABEL_493:
                        v552 = env;
                        // goto LABEL_494;
                        // label LABEL_492:
                        NativeSupport.raw(a1);
                        // goto LABEL_493;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_443:
            v345 = NativeSupport.exceptionOccurred();
            // goto LABEL_445;
            // goto LABEL_395;
        }
        v237 = NativeSupport.raw(a1, 3, Object.class, 0, v186);
        v237[0] = v577;
        if (Long.class == 0) {
            // goto LABEL_222;
        }
        if (Long.class == 0) {
            // goto LABEL_222;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_222;
        }
        v243 = Long.valueOf();
        v237[1] = v243;
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        v244 = Long.valueOf();
        v237[2] = v244;
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_222;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_222;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_222;
        }
        v248 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        if (Boolean.class == 0) {
            // goto LABEL_222;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_222;
        }
        v250 = v248.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_222;
        }
        if (v250 == 0) {
            // label LABEL_313:
            if (((int)(NativeSupport.raw(85408, v574))) == 0) {
                v366 = Object.lookup();
                return false;
                v368 = new Class[3];
                v368[0] = MethodHandles.Lookup.class;
                v368[1] = String.class;
                v368[2] = MethodType.class;
                v374 = MethodType.methodType();
                return false;
                v575 = v366.findStatic();
                return false;
                v379 = new Class[2];
                v379[0] = Long.TYPE;
                v379[1] = Long.TYPE;
                v387 = MethodType.methodType();
                v389 = new Object[3];
                v389[0] = v366;
                v389[1] = "\u00ba";
                v389[2] = v387;
                v574 = InternalUtil.invokeMethodHandle();
                v574 = InternalUtil.spreadOf();
                v395 = NewGlobalRef(v574);
                v574 = sub_46EF4360ED20(a1, 85408, v395);
            }
            v397 = new Object[2];
            v402 = Long.valueOf();
            v397[0] = v402;
            v403 = Long.valueOf();
            v397[1] = v403;
            v576 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(85409, v574))) == 0) {
                v407 = Object.lookup();
                return false;
                v409 = new Class[3];
                v409[0] = MethodHandles.Lookup.class;
                v409[1] = String.class;
                v409[2] = MethodType.class;
                v415 = MethodType.methodType();
                return false;
                v578 = v407.findStatic();
                v423 = new Class[4];
                v423[0] = Object.class;
                v423[1] = Object.class;
                v423[2] = Long.TYPE;
                v423[3] = Long.TYPE;
                v433 = MethodType.methodType();
                v435 = new Object[3];
                v435[0] = v407;
                v435[1] = "\u00a2";
                v435[2] = v433;
                v574 = InternalUtil.invokeMethodHandle();
                v574 = InternalUtil.spreadOf();
                v439 = NewGlobalRef(v574);
                v574 = sub_46EF4360ED20(a1, 85409, v439);
            }
            v442 = new Object[4];
            v442[0] = v577;
            v442[1] = v576;
            v447 = Long.valueOf();
            v442[2] = v447;
            v448 = Long.valueOf();
            v442[3] = v448;
            v452 = InternalUtil.invokeSpread();
            v452.doubleValue();
        }
        v457 = env;
        if (kC.V == 0) {
            v458 = NativeSupport.raw(a1);
            // goto LABEL_400;
        }
        NativeSupport.raw(a1, kC.class, kC.V);
        return false;
        v458 = NativeSupport.exceptionOccurred();
        // label LABEL_400:
        v460 = env;
        if (Pl.class == 0) {
            // goto LABEL_492;
        }
        if ((NativeSupport.raw(a1, v458, Pl.class)) == 0) {
            // goto LABEL_493;
        }
        if (((int)(NativeSupport.raw(85412, v574))) == 0) {
            v462 = Object.lookup();
            return false;
            v464 = new Class[3];
            v464[0] = MethodHandles.Lookup.class;
            v464[1] = String.class;
            v464[2] = MethodType.class;
            v471 = MethodType.methodType();
            return false;
            v577 = v462.findStatic();
            return false;
            v476 = new Class[3];
            v476[0] = Object.class;
            v476[1] = Long.TYPE;
            v476[2] = Long.TYPE;
            v485 = MethodType.methodType();
            v487 = new Object[3];
            v487[0] = v462;
            v487[1] = "\u00e9";
            v487[2] = v485;
            v574 = InternalUtil.invokeMethodHandle();
            v574 = InternalUtil.spreadOf();
            v493 = NewGlobalRef(v574);
            v574 = sub_46EF4360ED20(a1, 85412, v493);
        }
        v495 = new Object[3];
        v495[0] = v458;
        v500 = Long.valueOf();
        v495[1] = v500;
        v501 = Long.valueOf();
        v495[2] = v501;
        v346 = InternalUtil.invokeSpread();
        // label LABEL_485:
        if (v346 != 0) {
            // goto LABEL_487;
        }
        // goto LABEL_488;
    }

    // native EA: 0x46ef37ed6c70  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean p(Object[] arg0) {
            byte v11;
            byte v18;
            byte v28;
            long v41;
            int v60;
            int v61;
            long v64;
            long v66;
            long v73;
            long v81;
            long v90;
            long v92;
            long v98;
            long v100;
            long v105;
            long v106;
            long v110;
            long v115;
            long v116;
            long v117;
            long v118;

        v116.m512i_i64[0] = arg0;
        v116.m512i_i32[2] = 2;
        if (arg0 == 0) {
            // goto LABEL_115;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_116;
        }
        v116.m512i_i64[0] = arg0[2];
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_119;
        }
        if (v116.m512i_i64[0] == 0) {
            // goto LABEL_115;
        }
        v116.m512i_i32[0] = v116.m512i_i64[0].intValue();
        v116.m512i_i64[0] = arg0;
        v116.m512i_i32[2] = 3;
        if (arg0 == 0) {
            // goto LABEL_115;
        }
        if ((v116.m512i_i32[2] >= arg0.length) || (v116.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v116.m512i_i64[0] = arg0[length];
        v18 = v116.m512i_i64[0] instanceof Long;
        if (v18 == 0) {
            // goto LABEL_119;
        }
        if (v116.m512i_i64[0] == 0) {
            // goto LABEL_115;
        }
        v116.m512i_i64[0] = v116.m512i_i64[0].longValue();
        v116.m512i_i64[0] = arg0;
        v116.m512i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_115;
        }
        if ((v116.m512i_i32[2] >= arg0.length) || (v116.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v116.m512i_i64[0] = arg0[length];
        if ((v116.m512i_i64[0] instanceof bf) == 0) {
            // goto LABEL_121;
        }
        v116.m512i_i64[0] = arg0;
        v116.m512i_i32[2] = 5;
        if (arg0 == 0) {
            // label LABEL_115:
            // goto LABEL_116;
        }
        if ((v116.m512i_i32[2] >= arg0.length) || (v116.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v116.m512i_i64[0] = arg0[length];
        v28 = v116.m512i_i64[0] instanceof Integer;
        if (v28 == 0) {
            // label LABEL_119:
            // label LABEL_120:
            // label LABEL_116:
            return false;
        }
        if (v116.m512i_i64[0] == 0) {
            // goto LABEL_115;
        }
        v116.m512i_i32[0] = v116.m512i_i64[0].intValue();
        v116.m512i_i64[0] = arg0;
        v116.m512i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_115;
        }
        if ((v116.m512i_i32[2] >= arg0.length) || (v116.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v116.m512i_i64[0] = arg0[length];
        if ((v116.m512i_i64[0] instanceof OY) == 0) {
            // goto LABEL_121;
        }
        v116.m512i_i64[0] = arg0;
        v116.m512i_i32[2] = 4;
        if (arg0 == 0) {
            // goto LABEL_115;
        }
        if ((v116.m512i_i32[2] >= arg0.length) || (v116.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v116.m512i_i64[0] = arg0[length];
        if ((v116.m512i_i64[0] instanceof Integer) == 0) {
            // label LABEL_121:
            // goto LABEL_120;
        }
        if (v116.m512i_i64[0] == 0) {
            // goto LABEL_115;
        }
        v116.m512i_i32[0] = v116.m512i_i64[0].intValue();
        v41 = Da.a ^ v116.m512i_i64[0];
        v116.m512i_i64[0] = v116.m512i_i64[0];
        v116.m512i_i64[1] = v116.m512i_i64[0];
        v116.m512i_i32[4] = v116.m512i_i32[0];
        v116.m512i_i64[3] = v41 ^ 0x69D6E38FDAD1;
        v116.m512i_i32[8] = v116.m512i_i32[0];
        v116.m512i_i32[10] = v116.m512i_i32[0];
        v116.m512i_i32[12] = 6;
        v116.m512i_i64[6] = new Object[v116.m512i_u32[12]];
        if (v116.m512i_i64[6] == 0) {
            return false;
        }
        *(v116.m512i_u64[6]) = *(v116.m512i_u64[5]);
        v116.m512i_i64[5] = v116.m512i_i64[7];
        v116.m512i_i64[6] = v116.m512i_i64[7];
        v116.m512i_i64[7] = v116.m512i_i64[6];
        v116.m512i_i64[7] = Integer.valueOf(v116.m512i_u64[7]);
        v117 = 5;
        v116.m512i_i64[7] = v117;
        if (v116.m512i_i64[6] == 0) {
            // goto LABEL_115;
        }
        v116.m512i_i64[6][0] = /*value unresolved*/ null;
        *(v116.m512i_u64[5]) = *(v116.m512i_u64[4]);
        v116.m512i_i64[4] = v116.m512i_i64[6];
        v116.m512i_i64[5] = v116.m512i_i64[6];
        v116.m512i_i64[6] = v116.m512i_i64[5];
        v116.m512i_i64[6] = Integer.valueOf(v116.m512i_u64[6]);
        v116.m512i_i32[14] = 4;
        v116.m512i_i64[6] = v116.m512i_i64[7];
        v116.m512i_i64[7] = v116.m512i_i64[6];
        if (v116.m512i_i64[5] == 0) {
            // goto LABEL_115;
        }
        v116.m512i_i64[5][0] = /*value unresolved*/ null;
        *(v116.m512i_u64[4]) = *(v116.m512i_u64[3]);
        v116.m512i_i64[3] = v116.m512i_i64[5];
        *(v116.m512i_u64[5]) = *(v116.m512i_u64[4]);
        v116.m512i_i64[4] = v116.m512i_i64[6];
        v116.m512i_i64[5] = Long.valueOf(v116.m512i_u64[5]);
        v116.m512i_i32[12] = 3;
        v116.m512i_i64[5] = v116.m512i_i64[6];
        v116.m512i_i64[6] = v116.m512i_i64[5];
        v116.m512i_i64[4][0] = /*value unresolved*/ null;
        *(v116.m512i_u64[3]) = *(v116.m512i_u64[2]);
        v116.m512i_i64[2] = v116.m512i_i64[4];
        v116.m512i_i64[3] = v116.m512i_i64[4];
        v116.m512i_i64[4] = v116.m512i_i64[3];
        v116.m512i_i64[4] = Integer.valueOf(v116.m512i_u64[4]);
        v116.m512i_i32[10] = 2;
        v116.m512i_i64[4] = v116.m512i_i64[5];
        v116.m512i_i64[5] = v116.m512i_i64[4];
        if (v116.m512i_i64[3] == 0) {
            // goto LABEL_115;
        }
        v116.m512i_i64[3][0] = /*value unresolved*/ null;
        *(v116.m512i_u64[2]) = *(v116.m512i_u64[1]);
        v60 = *(v116.m512i_u64[2]);
        v116.m512i_i64[1] = v116.m512i_i64[3];
        v116.m512i_i64[2] = v116.m512i_i64[3];
        v116.m512i_i32[8] = 1;
        v116.m512i_i64[3] = v116.m512i_i64[4];
        v116.m512i_i64[4] = v60;
        if (v116.m512i_i64[1] == 0) {
            // goto LABEL_115;
        }
        *((v60) + 1)[0] = /*value unresolved*/ null;
        *(v116.m512i_u64[1]) = *v116.m512i_i8;
        v61 = *(v116.m512i_u64[1]);
        v116.m512i_i64[0] = v116.m512i_i64[2];
        v116.m512i_i64[1] = v116.m512i_i64[2];
        v116.m512i_i32[6] = 0;
        v116.m512i_i64[2] = v116.m512i_i64[3];
        v116.m512i_i64[3] = v61;
        if (v116.m512i_i64[0] == 0) {
            // goto LABEL_115;
        }
        *((v61) + 1)[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_115;
        }
        v115 = self.J(v116);
        v116.m512i_i64[0] = 0xD5EBED7736CF4196;
        v116.m512i_i64[1] = v41;
        if (((int)(NativeSupport.raw(85405, v118))) == 0) {
            v64 = Object.lookup();
            return false;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            return false;
            v64.findStatic();
            v81 = new Class[3];
            v81[0] = Object.class;
            v81[1] = Long.TYPE;
            v81[2] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v64;
            v92[1] = "\u00e9";
            v92[2] = v90;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(env, 85405, v98);
        }
        v100 = new Object[3];
        v100[0] = v115;
        v105 = Long.valueOf();
        v100[1] = v105;
        v106 = Long.valueOf();
        v100[2] = v106;
        v110 = InternalUtil.invokeSpread();
        v115 = (int)(v110.booleanValue());
    }

    // native EA: 0x46ef37ed8220  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean e(Object[] arg0) {
            byte v13;
            byte v31;
            int v54;
            int v55;
            long v58;
            long v60;
            long v67;
            long v75;
            long v84;
            long v86;
            long v92;
            long v94;
            long v99;
            long v100;
            long v104;
            long v109;
            long v110;
            long v111;
            long v112;

        v110.m512i_i64[0] = arg0;
        v110.m512i_i32[2] = 2;
        if (arg0 == 0) {
            // goto LABEL_110;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_111;
        }
        v110.m512i_i64[0] = arg0[2];
        if ((arg0[2] instanceof OY) == 0) {
            // goto LABEL_114;
        }
        v110.m512i_i64[0] = arg0;
        v110.m512i_i32[2] = 4;
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        v110.m512i_i64[0] = arg0[4];
        v13 = arg0[4] instanceof Integer;
        if (v13 == 0) {
            // goto LABEL_116;
        }
        if (v110.m512i_i64[0] == 0) {
            // goto LABEL_110;
        }
        v110.m512i_i32[0] = v110.m512i_i64[0].intValue();
        v110.m512i_i64[0] = arg0;
        v110.m512i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_110;
        }
        if ((v110.m512i_i32[2] >= arg0.length) || (v110.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v110.m512i_i64[0] = arg0[length];
        if ((v110.m512i_i64[0] instanceof bf) == 0) {
            // label LABEL_114:
            // label LABEL_115:
            // label LABEL_111:
            return false;
        }
        v110.m512i_i64[0] = arg0;
        v110.m512i_i32[2] = 3;
        if (arg0 == 0) {
            // label LABEL_110:
            // goto LABEL_111;
        }
        if ((v110.m512i_i32[2] >= arg0.length) || (v110.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v110.m512i_i64[0] = arg0[length];
        if ((v110.m512i_i64[0] instanceof Integer) == 0) {
            // goto LABEL_114;
        }
        if (v110.m512i_i64[0] == 0) {
            // goto LABEL_110;
        }
        v110.m512i_i32[0] = v110.m512i_i64[0].intValue();
        v110.m512i_i64[0] = arg0;
        v110.m512i_i32[2] = 5;
        if (arg0 == 0) {
            // goto LABEL_110;
        }
        if ((v110.m512i_i32[2] >= arg0.length) || (v110.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v110.m512i_i64[0] = arg0[length];
        if ((v110.m512i_i64[0] instanceof Integer) == 0) {
            // goto LABEL_114;
        }
        if (v110.m512i_i64[0] == 0) {
            // goto LABEL_110;
        }
        v110.m512i_i32[0] = v110.m512i_i64[0].intValue();
        v110.m512i_i64[0] = arg0;
        v110.m512i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_110;
        }
        if ((v110.m512i_i32[2] >= arg0.length) || (v110.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v110.m512i_i64[0] = arg0[length];
        v31 = v110.m512i_i64[0] instanceof Long;
        if (v31 == 0) {
            // label LABEL_116:
            // goto LABEL_115;
        }
        if (v110.m512i_i64[0] == 0) {
            // goto LABEL_110;
        }
        v110.m512i_i64[0] = v110.m512i_i64[0].longValue();
        v110.m512i_i64[0] = v110.m512i_i64[0];
        v110.m512i_i64[1] = arg0[2];
        v110.m512i_i32[4] = v110.m512i_i32[0];
        v110.m512i_i64[3] = Da.a ^ 0x31601417F104;
        v110.m512i_i32[8] = v110.m512i_i32[0];
        v110.m512i_i32[10] = v110.m512i_i32[0];
        v110.m512i_i32[12] = 6;
        v110.m512i_i64[6] = new Object[v110.m512i_u32[12]];
        if (v110.m512i_i64[6] == 0) {
            return false;
        }
        *(v110.m512i_u64[6]) = *(v110.m512i_u64[5]);
        v110.m512i_i64[5] = v110.m512i_i64[7];
        v110.m512i_i64[6] = v110.m512i_i64[7];
        v110.m512i_i64[7] = v110.m512i_i64[6];
        v110.m512i_i64[7] = Integer.valueOf(v110.m512i_u64[7]);
        v111 = 5;
        v110.m512i_i64[7] = v111;
        if (v110.m512i_i64[6] == 0) {
            // goto LABEL_110;
        }
        v110.m512i_i64[6][0] = /*value unresolved*/ null;
        *(v110.m512i_u64[5]) = *(v110.m512i_u64[4]);
        v110.m512i_i64[4] = v110.m512i_i64[6];
        v110.m512i_i64[5] = v110.m512i_i64[6];
        v110.m512i_i64[6] = v110.m512i_i64[5];
        v110.m512i_i64[6] = Integer.valueOf(v110.m512i_u64[6]);
        v110.m512i_i32[14] = 4;
        v110.m512i_i64[6] = v110.m512i_i64[7];
        v110.m512i_i64[7] = v110.m512i_i64[6];
        if (v110.m512i_i64[5] == 0) {
            // goto LABEL_110;
        }
        v110.m512i_i64[5][0] = /*value unresolved*/ null;
        *(v110.m512i_u64[4]) = *(v110.m512i_u64[3]);
        v110.m512i_i64[3] = v110.m512i_i64[5];
        *(v110.m512i_u64[5]) = *(v110.m512i_u64[4]);
        v110.m512i_i64[4] = v110.m512i_i64[6];
        v110.m512i_i64[5] = Long.valueOf(v110.m512i_u64[5]);
        v110.m512i_i32[12] = 3;
        v110.m512i_i64[5] = v110.m512i_i64[6];
        v110.m512i_i64[6] = v110.m512i_i64[5];
        v110.m512i_i64[4][0] = /*value unresolved*/ null;
        *(v110.m512i_u64[3]) = *(v110.m512i_u64[2]);
        v110.m512i_i64[2] = v110.m512i_i64[4];
        v110.m512i_i64[3] = v110.m512i_i64[4];
        v110.m512i_i64[4] = v110.m512i_i64[3];
        v110.m512i_i64[4] = Integer.valueOf(v110.m512i_u64[4]);
        v110.m512i_i32[10] = 2;
        v110.m512i_i64[4] = v110.m512i_i64[5];
        v110.m512i_i64[5] = v110.m512i_i64[4];
        if (v110.m512i_i64[3] == 0) {
            // goto LABEL_110;
        }
        v110.m512i_i64[3][0] = /*value unresolved*/ null;
        *(v110.m512i_u64[2]) = *(v110.m512i_u64[1]);
        v54 = *(v110.m512i_u64[2]);
        v110.m512i_i64[1] = v110.m512i_i64[3];
        v110.m512i_i64[2] = v110.m512i_i64[3];
        v110.m512i_i32[8] = 1;
        v110.m512i_i64[3] = v110.m512i_i64[4];
        v110.m512i_i64[4] = v54;
        if (v110.m512i_i64[1] == 0) {
            // goto LABEL_110;
        }
        *((v54) + 1)[0] = /*value unresolved*/ null;
        *(v110.m512i_u64[1]) = *v110.m512i_i8;
        v55 = *(v110.m512i_u64[1]);
        v110.m512i_i64[0] = v110.m512i_i64[2];
        v110.m512i_i64[1] = v110.m512i_i64[2];
        v110.m512i_i32[6] = 0;
        v110.m512i_i64[2] = v110.m512i_i64[3];
        v110.m512i_i64[3] = v55;
        if (v110.m512i_i64[0] == 0) {
            // goto LABEL_110;
        }
        *((v55) + 1)[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_110;
        }
        v109 = self.J(v110);
        v110.m512i_i64[0] = 0xFE246661A0749170;
        v110.m512i_i64[1] = Da.a;
        if (((int)(NativeSupport.raw(85410, v112))) == 0) {
            v58 = Object.lookup();
            return false;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v67 = MethodType.methodType();
            return false;
            v58.findStatic();
            v75 = new Class[3];
            v75[0] = Object.class;
            v75[1] = Long.TYPE;
            v75[2] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v58;
            v86[1] = "\u00a2";
            v86[2] = v84;
            v112 = InternalUtil.invokeMethodHandle();
            v112 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 85410, v92);
        }
        v94 = new Object[3];
        v94[0] = v109;
        v99 = Long.valueOf();
        v94[1] = v99;
        v100 = Long.valueOf();
        v94[2] = v100;
        v104 = InternalUtil.invokeSpread();
        v109 = (int)(v104.booleanValue());
    }

    // native EA: 0x46ef37ed9740  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean X(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x2, CallStaticObjectMethodA x8, ExceptionCheck x181, ExceptionClear x13, ExceptionOccurred x31, GetArrayLength x6, GetObjectArrayElement x6, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x33, IsInstanceOf x18, NewGlobalRef x15, NewObjectArray x62, NewStringUTF x30, PopLocalFrame x2, SetObjectArrayElement x194, Throw x3, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef37ee3a50  (([Ljava/lang/Object;)La/i9;)
    // lift confidence: low
    private i9 J(Object[] arg0) {
            byte v13;
            byte v20;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v45;
            long v50;
            long v52;
            long v53;
            long v58;
            long v59;
            long v63;
            long v69;
            long v71;
            long v74;
            long v80;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v103;
            long v105;
            long v111;
            long v116;
            long v133;
            long v135;
            long v141;
            long v143;
            long v144;
            long v150;
            long v152;
            long v159;
            long v164;
            long v174;
            long v176;
            long v182;
            long v184;
            long v189;
            long v190;
            long v194;
            long v195;
            long v197;
            long v200;
            long v202;
            long v203;
            long v206;
            long v210;
            long v212;
            long v218;
            long v219;
            long v224;
            long v226;
            long v229;
            long v231;
            long v237;
            byte v241;
            long v242;
            long v245;
            long v247;
            long v253;
            long v254;
            long v258;
            long v259;
            long v263;
            long v265;
            long v267;
            long v269;
            long v276;
            long v281;
            long v290;
            long v292;
            long v298;
            long v300;
            long v305;
            long v306;
            long v310;
            long v316;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v328;
            long v329;

        v323 = 1;
        if (arg0 == 0) {
            // goto LABEL_78;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_79;
        }
        if ((arg0[1] instanceof OY) == 0) {
            // goto LABEL_82;
        }
        v323 = 3;
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v13 = arg0[3] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_84;
        }
        if (arg0[3] == 0) {
            // goto LABEL_78;
        }
        v322 = arg0[3].longValue();
        v323 = 2;
        if (arg0 == 0) {
            // goto LABEL_78;
        }
        if ((((int)v323) >= arg0.length) || ((v323 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v322 = arg0[v323];
        v20 = v322 instanceof Integer;
        if (v20 == 0) {
            // label LABEL_84:
            // goto LABEL_83;
        }
        if (v322 == 0) {
            // goto LABEL_78;
        }
        v322 = v322.intValue();
        v323 = 5;
        if (arg0 == 0) {
            // goto LABEL_78;
        }
        if ((((int)v323) >= arg0.length) || ((v323 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v322 = arg0[v323];
        if ((v322 instanceof Integer) == 0) {
            // goto LABEL_82;
        }
        if (v322 == 0) {
            // goto LABEL_78;
        }
        v322 = v322.intValue();
        v323 = 4;
        if (arg0 == 0) {
            // goto LABEL_78;
        }
        if ((((int)v323) >= arg0.length) || ((v323 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v322 = arg0[v323];
        if ((v322 instanceof Integer) == 0) {
            // label LABEL_82:
            // label LABEL_83:
            // label LABEL_79:
            // goto LABEL_80;
        }
        if (v322 == 0) {
            // label LABEL_78:
            // goto LABEL_79;
        }
        v322 = v322.intValue();
        v30 = Da.a ^ v322;
        if (((int)(NativeSupport.raw(85414, v320))) == 0) {
            v69 = Object.lookup();
            return null;
            v71 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v80 = MethodType.methodType();
            v328 = v69.findStatic();
            return null;
            v83 = new Class[2];
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v69;
            v94[1] = "\u00e9";
            v94[2] = v92;
            v320 = InternalUtil.invokeMethodHandle();
            v320 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v320);
            v320 = sub_46EF4360ED20(a1, 85414, v100);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        v323 = v322;
        v324 = v322;
        if (((int)(NativeSupport.raw(85416, v320))) == 0) {
            v103 = Object.lookup();
            return null;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v111 = MethodType.methodType();
            return null;
            v329 = v103.findStatic();
            v116 = new Class[6];
            v116[0] = Object.class;
            v116[1] = Integer.TYPE;
            v116[2] = Integer.TYPE;
            v116[3] = Integer.TYPE;
            v116[4] = Long.TYPE;
            v116[5] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v103;
            v135[1] = "\u00a2";
            v135[2] = v133;
            v320 = InternalUtil.invokeMethodHandle();
            v320 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v320);
            v320 = sub_46EF4360ED20(a1, 85416, v141);
        }
        v45 = new Object[6];
        v45[0] = self.S;
        v50 = Integer.valueOf();
        v45[1] = v50;
        v52 = Integer.valueOf();
        v45[2] = v52;
        v53 = Integer.valueOf();
        v45[3] = v53;
        v58 = Long.valueOf();
        v45[4] = v58;
        v59 = Long.valueOf();
        v45[5] = v59;
        v63 = InternalUtil.invokeSpread();
        if (v42 != 0) {
            // goto LABEL_74;
        }
        if (arg0[1] != 0) {
            v323 = v322;
            v324 = v322;
            if (arg0[1] != 0) {
                v321 = arg0[1].V(v322);
                if (((int)v321) != 0) {
                    // label LABEL_74:
                    if (arg0[1] != 0) {
                        v321 = arg0[1].nd();
                        // label LABEL_195:
                        return null;
                    }
                    // label LABEL_303:
                    // label LABEL_304:
                    // label LABEL_80:
                    return null;
                    return null;
                }
                // goto LABEL_147;
            } else {
                v143 = env;
                if (NullPointerException.class == 0) {
                    v144 = NativeSupport.raw(a1);
                    // label LABEL_197:
                    v197 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v144, Pl.class)) == 0) {
                            v241 = v144 instanceof Pl;
                            // label LABEL_261:
                            if (v241 != 0) {
                                // goto LABEL_263;
                            }
                            // label LABEL_307:
                            v259 = env;
                            // goto LABEL_308;
                        }
                        if (((int)(NativeSupport.raw(85420, v320))) != 0) {
                            // label LABEL_240:
                            v202 = env;
                            v247 = NativeSupport.raw(a1, 3, Object.class, 0, v45);
                            v247[0] = v144;
                            v253 = Long.valueOf();
                            v247[1] = v253;
                            v254 = Long.valueOf();
                            v247[2] = v254;
                            v258 = InternalUtil.invokeSpread();
                            if (v258 != 0) {
                                Throw();
                            } else {
                                v263 = env;
                                if (NullPointerException.class == 0) {
                                    v242 = NativeSupport.raw(a1);
                                    // goto LABEL_259;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_257;
                            // goto LABEL_254;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_257;
                        }
                        if (lookup == 0) {
                            // goto LABEL_257;
                        }
                        v200 = Object.lookup();
                        // goto LABEL_257;
                        v202 = env;
                        if (Class.class == 0) {
                            // goto LABEL_254;
                        }
                        v203 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v202 = env;
                        // label LABEL_254:
                        v242 = NativeSupport.raw(a1);
                        // goto LABEL_259;
                        NativeSupport.raw(a1, v203, 2, v206);
                        if (methodType == 0) {
                            // goto LABEL_257;
                        }
                        v210 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_257;
                        }
                        // goto LABEL_257;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_257;
                        }
                        v212 = env;
                        if (self.findStatic == 0) {
                            v242 = NativeSupport.raw(a1);
                            // label LABEL_259:
                            v265 = env;
                            if (Pl.class == 0) {
                                NativeSupport.raw(a1);
                                // goto LABEL_307;
                            }
                            v241 = NativeSupport.raw(a1, v242, Pl.class);
                            // goto LABEL_261;
                        }
                        v316 = NativeSupport.raw(a1, aBxes);
                        v200.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_257:
                            v242 = NativeSupport.exceptionOccurred();
                            // goto LABEL_259;
                        }
                        v218 = env;
                        v219 = NativeSupport.raw(a1, 3, Class.class, 0, v316, v210, MethodHandles.Lookup.class);
                        v218 = env;
                        NativeSupport.raw(a1, v219, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_227;
                        }
                        v224 = env;
                        if (Long.TYPE == 0) {
                            v237 = NativeSupport.raw(a1);
                            // goto LABEL_237;
                        }
                        v226 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v219[1] = v226;
                        v219[2] = Long.TYPE;
                        // label LABEL_227:
                        // label LABEL_237:
                        if ((v237 instanceof Pl) == 0) {
                            v259 = env;
                            // goto LABEL_308;
                        }
                        // label LABEL_263:
                        if (((int)(NativeSupport.raw(85424, v320))) == 0) {
                            v267 = Object.lookup();
                            return null;
                            v269 = new Class[3];
                            v269[0] = MethodHandles.Lookup.class;
                            v269[1] = String.class;
                            v269[2] = MethodType.class;
                            v276 = MethodType.methodType();
                            return null;
                            v267.findStatic();
                            return null;
                            v281 = new Class[3];
                            v281[0] = Object.class;
                            v281[1] = Long.TYPE;
                            v281[2] = Long.TYPE;
                            v290 = MethodType.methodType();
                            v292 = new Object[3];
                            v292[0] = v267;
                            v292[1] = "\u00e9";
                            v292[2] = v290;
                            v320 = InternalUtil.invokeMethodHandle();
                            v320 = InternalUtil.spreadOf();
                            v298 = NewGlobalRef(v320);
                            v320 = sub_46EF4360ED20(a1, 85424, v298);
                        }
                        v300 = new Object[3];
                        v300[0] = v237;
                        v305 = Long.valueOf();
                        v300[1] = v305;
                        v306 = Long.valueOf();
                        v300[2] = v306;
                        v310 = InternalUtil.invokeSpread();
                        if (v310 == 0) {
                            // goto LABEL_303;
                        }
                        v259 = env;
                        // label LABEL_308:
                        NativeSupport.raw(a1, v310);
                        return null;
                        v218 = env;
                        v231 = NativeSupport.raw(a1, 3, Object.class, 0, v219);
                        v231[0] = v200;
                        v231[1] = "\u00e9";
                        v231[2] = v229;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_227;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_227;
                        }
                        v320 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_227;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_227;
                        }
                        v320 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_227;
                        }
                        v245 = NewGlobalRef(v320);
                        v320 = sub_46EF4360ED20(a1, 85420, v245);
                        // goto LABEL_240;
                        v237 = NativeSupport.raw(a1);
                        // goto LABEL_237;
                        v195 = NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_307;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v144 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        // label LABEL_147:
        v322 = 0;
        if ((((int)v322) >= arg0.length) || (((int)v322) < 0)) {
            // goto LABEL_304;
        }
        v321 = arg0[v322];
        if ((v321 instanceof bf) == 0) {
            // goto LABEL_304;
        }
        if (((int)(NativeSupport.raw(85427, v320))) == 0) {
            v150 = Object.lookup();
            return null;
            v152 = new Class[3];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v159 = MethodType.methodType();
            return null;
            v150.findStatic();
            return null;
            v164 = new Class[4];
            v164[0] = Object.class;
            v164[1] = Object.class;
            v164[2] = Long.TYPE;
            v164[3] = Long.TYPE;
            v174 = MethodType.methodType();
            v176 = new Object[3];
            v176[0] = v150;
            v176[1] = "\u00a2";
            v176[2] = v174;
            v320 = InternalUtil.invokeMethodHandle();
            v320 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v320);
            v320 = sub_46EF4360ED20(a1, 85427, v182);
        }
        v184 = new Object[4];
        v184[0] = v321;
        v184[1] = self.S;
        v189 = Long.valueOf();
        v184[2] = v189;
        v190 = Long.valueOf();
        v184[3] = v190;
        v194 = InternalUtil.invokeSpread();
        // goto LABEL_195;
    }

    // native EA: 0x46ef37ee7370  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void h(Object[] arg0) {
            byte v11;
            byte v16;
            long v23;
            long v28;
            long v29;
            long v33;
            long v39;
            long v42;
            long v47;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            byte v72;
            long v77;
            long v83;
            long v85;
            long v86;
            long v91;
            long v92;
            long v96;
            long v98;
            long v100;
            long v103;
            long v105;
            long v106;
            long v112;
            long v114;
            long v120;
            long v122;
            long v123;
            long v128;
            long v133;
            long v135;
            long v141;
            long v143;
            long v145;
            long v151;
            long v152;
            long v153;
            long v155;
            long v157;
            byte v159;
            long v160;
            long v163;
            long v166;
            long v171;
            long v192;
            long v194;
            long v199;
            long v200;
            long v203;
            long v208;
            long v210;
            long v211;
            long v218;
            long v220;
            long v226;
            long v227;
            long v232;
            long v234;
            long v237;
            long v239;
            long v245;
            long v249;
            long v251;
            long v258;
            long v265;
            long v276;
            long v278;
            long v284;
            long v287;
            long v292;
            long v294;
            long v295;
            long v299;
            long v303;
            long v304;
            byte v306;
            long v307;
            long v309;
            long v315;
            long v316;
            long v320;
            long v322;
            long v324;
            long v326;
            long v328;
            long v330;
            long v337;
            long v342;
            long v351;
            long v353;
            long v359;
            long v361;
            long v366;
            long v367;
            long v375;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 3) {
            // goto LABEL_5;
        }
        v11 = arg0[3] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[3] == 0) {
            // goto LABEL_333;
        }
        arg0[3].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_34;
        }
        v16 = arg0[0] instanceof Integer;
        if (v16 == 0) {
            // goto LABEL_141;
        }
        if (arg0[0] == 0) {
            // goto LABEL_333;
        }
        arg0[0].intValue();
        if (((int)(NativeSupport.raw(85422, v382))) == 0) {
            v383 = Object.lookup();
            return;
            v39 = new Class[3];
            v42 = env;
            NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v47 = MethodType.methodType();
            v383 = v383.findStatic();
            return;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v383;
            v62[1] = "\u00e9";
            v62[2] = v60;
            v382 = InternalUtil.invokeMethodHandle();
            v382 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v382);
            v382 = sub_46EF4360ED20(a1, 85422, v68);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (arg0.length <= 1) {
            // goto LABEL_34;
        }
        v72 = arg0[1] instanceof Integer;
        if (v72 == 0) {
            // label LABEL_141:
            // label LABEL_142:
            // goto LABEL_334;
        }
        if (arg0[1] == 0) {
            // goto LABEL_333;
        }
        arg0[1].intValue();
        if (arg0.length <= 2) {
            // label LABEL_34:
            // goto LABEL_334;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_142;
        }
        if (arg0[2] == 0) {
            // label LABEL_333:
            // label LABEL_334:
            return;
        }
        v386 = arg0[2].intValue();
        if (((int)(NativeSupport.raw(85423, v382))) == 0) {
            v383 = Object.lookup();
            return;
            v163 = new Class[3];
            v166 = env;
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v171 = MethodType.methodType();
            return;
            v385 = v383.findStatic();
            v387 = new Class[5];
            v387[0] = Integer.TYPE;
            v387[1] = Integer.TYPE;
            v387[2] = Integer.TYPE;
            v387[3] = Long.TYPE;
            v387[4] = Long.TYPE;
            v192 = MethodType.methodType();
            v194 = new Object[3];
            v194[0] = v383;
            v194[1] = "\u00e9";
            v194[2] = v192;
            v382 = InternalUtil.invokeMethodHandle();
            v382 = InternalUtil.spreadOf();
            v199 = NewGlobalRef(v382);
            v382 = sub_46EF4360ED20(a1, 85423, v199);
        }
        v77 = new Object[5];
        v83 = Integer.valueOf();
        v77[0] = v83;
        v85 = Integer.valueOf();
        v77[1] = v85;
        v86 = Integer.valueOf();
        v77[2] = v86;
        v91 = Long.valueOf();
        v77[3] = v91;
        v92 = Long.valueOf();
        v77[4] = v92;
        v96 = InternalUtil.invokeSpread();
        v98 = v96.longValue();
        if (v33 != 0) {
            // goto LABEL_216;
        }
        if (self == 0) {
            v100 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_174;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_140;
            }
        }
        if (Da.class == 0) {
            // goto LABEL_183;
        }
        v100 = env;
        if (self.i == 0) {
            // label LABEL_174:
            v200 = NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        v383 = NativeSupport.raw(a1, self, self.i);
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        if (((int)(NativeSupport.raw(85426, v382))) != 0) {
            // goto LABEL_126;
        }
        if (Object.class == 0) {
            // goto LABEL_140;
        }
        if (lookup == 0) {
            // goto LABEL_140;
        }
        v103 = Object.lookup();
        // goto LABEL_140;
        v105 = env;
        if (Class.class == 0) {
            // goto LABEL_177;
        }
        v106 = NativeSupport.raw(a1, 3, Class.class, 0);
        v105 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_177;
        }
        NativeSupport.raw(a1, v106, 0, MethodHandles.Lookup.class);
        v105 = env;
        if (String.class == 0) {
            // goto LABEL_177;
        }
        NativeSupport.raw(a1, v106, 1, String.class);
        v105 = env;
        if (MethodType.class == 0) {
            // goto LABEL_177;
        }
        NativeSupport.raw(a1, v106, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_140;
        }
        v112 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        // goto LABEL_140;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_140;
        }
        v114 = env;
        if (self.findStatic == 0) {
            v160 = NativeSupport.raw(a1);
            // goto LABEL_178;
        }
        NativeSupport.raw(a1, aBxes);
        v384 = v103.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        if (Boolean.class == 0) {
            // goto LABEL_140;
        }
        v120 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_176:
            v160 = NativeSupport.raw(a1);
            // goto LABEL_178;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v105 = env;
        // label LABEL_177:
        v160 = NativeSupport.raw(a1);
        // label LABEL_178:
        v203 = env;
        if ((NativeSupport.raw(a1, v160, Pl.class)) == 0) {
            if ((v160 instanceof Pl) == 0) {
                // goto LABEL_338;
            }
            // label LABEL_293:
            if (((int)(NativeSupport.raw(85431, v382))) == 0) {
                v328 = Object.lookup();
                return;
                v330 = new Class[3];
                v330[0] = MethodHandles.Lookup.class;
                v330[1] = String.class;
                v330[2] = MethodType.class;
                v337 = MethodType.methodType();
                return;
                v383 = v328.findStatic();
                return;
                v342 = new Class[3];
                v342[0] = Object.class;
                v342[1] = Long.TYPE;
                v342[2] = Long.TYPE;
                v351 = MethodType.methodType();
                v353 = new Object[3];
                v353[0] = v328;
                v353[1] = "\u00e9";
                v353[2] = v351;
                v382 = InternalUtil.invokeMethodHandle();
                v382 = InternalUtil.spreadOf();
                v359 = NewGlobalRef(v382);
                v382 = sub_46EF4360ED20(a1, 85431, v359);
            }
            v361 = new Object[3];
            v361[0] = v160;
            v366 = Long.valueOf();
            v361[1] = v366;
            v367 = Long.valueOf();
            v361[2] = v367;
            v304 = InternalUtil.invokeSpread();
            if (v304 != 0) {
                // label LABEL_332:
                Throw(v304);
                return;
            }
            // goto LABEL_333;
        }
        // goto LABEL_186;
        // goto LABEL_262;
        NativeSupport.raw(a1, v122, 0, v123);
        if (Long.class == 0) {
            // label LABEL_140:
            v160 = NativeSupport.exceptionOccurred();
            // goto LABEL_178;
        }
        v120 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_176;
        }
        v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v122[1] = v128;
        v122[2] = Long.TYPE;
        v122[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_140;
        }
        v133 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        v105 = env;
        if (Object.class == 0) {
            // goto LABEL_177;
        }
        v135 = NativeSupport.raw(a1, 3, Object.class, 0, v122, v112);
        v135[0] = v103;
        v135[1] = "\u00a2";
        v135[2] = v133;
        if (InternalUtil.class == 0) {
            // goto LABEL_140;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_140;
        }
        v382 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_140;
        }
        v382 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        v141 = NewGlobalRef(v382);
        v382 = sub_46EF4360ED20(a1, 85426, v141);
        // label LABEL_126:
        v143 = env;
        if (Object.class == 0) {
            v200 = NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        v145 = NativeSupport.raw(a1, 4, Object.class, 0);
        v145[0] = v383;
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_183;
        }
        v151 = Long.valueOf();
        v145[1] = v151;
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        v152 = Long.valueOf();
        v145[2] = v152;
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        v153 = Long.valueOf();
        v145[3] = v153;
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        // label LABEL_183:
        v200 = NativeSupport.exceptionOccurred();
        // label LABEL_184:
        v203 = env;
        if ((NativeSupport.raw(a1, v200, Pl.class)) == 0) {
            v299 = env;
            // label LABEL_269:
            v306 = NativeSupport.raw(a1, v200, Pl.class);
            // label LABEL_292:
            if (v306 != 0) {
                // goto LABEL_293;
            }
            // label LABEL_338:
            Throw(v200);
            return;
        }
        // label LABEL_186:
        if (((int)(NativeSupport.raw(85429, v382))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_288;
            }
            if (lookup == 0) {
                // goto LABEL_288;
            }
            v208 = Object.lookup();
            // goto LABEL_288;
            v210 = env;
            if (Class.class == 0) {
                // goto LABEL_282;
            }
            v211 = NativeSupport.raw(a1, 3, Class.class, 0);
            v210 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v211, 0, MethodHandles.Lookup.class);
            v210 = env;
            if (String.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v211, 1, String.class);
            v210 = env;
            if (MethodType.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v211, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_288;
            }
            v218 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_288;
            }
            // goto LABEL_288;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_288;
            }
            v220 = env;
            if (self.findStatic == 0) {
                v303 = NativeSupport.raw(a1);
                // label LABEL_290:
                v326 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_338;
                }
                v306 = NativeSupport.raw(a1, v303, Pl.class);
                // goto LABEL_292;
            }
            v375 = NativeSupport.raw(a1, aBxes);
            v383 = v208.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_288:
                v303 = NativeSupport.exceptionOccurred();
                // goto LABEL_290;
            }
            if (Pl.class == 0) {
                v304 = NativeSupport.exceptionOccurred();
                // goto LABEL_332;
            }
            v226 = env;
            if (Class.class == 0) {
                // goto LABEL_267;
            }
            v227 = NativeSupport.raw(a1, 3, Class.class, 0, v375, v218);
            v226 = env;
            if (Object.class == 0) {
                // goto LABEL_267;
            }
            NativeSupport.raw(a1, v227, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_214;
            }
            v232 = env;
            if (Long.TYPE == 0) {
                v245 = NativeSupport.raw(a1);
                // goto LABEL_268;
            }
            v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v227[1] = v234;
            v227[2] = Long.TYPE;
            // label LABEL_214:
            // label LABEL_268:
            v299 = env;
            // goto LABEL_269;
            v226 = env;
            if (Object.class == 0) {
                // label LABEL_267:
                v245 = NativeSupport.raw(a1);
                // goto LABEL_268;
            }
            v239 = NativeSupport.raw(a1, 3, Object.class, 0, v227);
            v239[0] = v208;
            v239[1] = "\u00e9";
            v239[2] = v237;
            if (InternalUtil.class == 0) {
                // goto LABEL_214;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_214;
            }
            v382 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_214;
            }
            v382 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            v307 = NewGlobalRef(v382);
            v382 = sub_46EF4360ED20(a1, 85429, v307);
        }
        v210 = env;
        v309 = NativeSupport.raw(a1, 3, Object.class, 0);
        v309[0] = v200;
        v315 = Long.valueOf();
        v309[1] = v315;
        v316 = Long.valueOf();
        v309[2] = v316;
        v320 = InternalUtil.invokeSpread();
        v322 = env;
        if (NativeSupport.hasException()) {
            v303 = NativeSupport.raw(a1);
            // goto LABEL_290;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v320 != 0) {
                Throw(v320);
            } else {
                v324 = env;
                if (NullPointerException.class == 0) {
                    v303 = NativeSupport.raw(a1);
                    // goto LABEL_290;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_288;
        // label LABEL_282:
        v303 = NativeSupport.raw(a1);
        // goto LABEL_290;
        // label LABEL_262:
        NativeSupport.raw(a1);
        // goto LABEL_338;
        v157 = v155.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        if (Boolean.class == 0) {
            // goto LABEL_183;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_183;
        }
        v159 = v157.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_140;
        }
        if (v159 == 0) {
            return;
        }
        // label LABEL_216:
        if (((int)(NativeSupport.raw(85434, v382))) == 0) {
            v249 = Object.lookup();
            return;
            v251 = new Class[3];
            v251[0] = MethodHandles.Lookup.class;
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v258 = MethodType.methodType();
            return;
            v384 = v249.findStatic();
            v265 = new Class[4];
            v265[0] = Object.class;
            v265[1] = Long.TYPE;
            v265[2] = Long.TYPE;
            v265[3] = Long.TYPE;
            v276 = MethodType.methodType();
            v278 = new Object[3];
            v278[0] = v249;
            v278[1] = "\u00a2";
            v278[2] = v276;
            v382 = InternalUtil.invokeMethodHandle();
            v382 = InternalUtil.spreadOf();
            v284 = NewGlobalRef(v382);
            v382 = sub_46EF4360ED20(a1, 85434, v284);
        }
        v287 = new Object[4];
        v287[0] = self.D;
        v292 = Long.valueOf();
        v287[1] = v292;
        v294 = Long.valueOf();
        v287[2] = v294;
        v295 = Long.valueOf();
        v287[3] = v295;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37eeb450  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean k(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x166, ExceptionClear x30, ExceptionOccurred x97, GetArrayLength x6, GetObjectArrayElement x6, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x33, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetObjectArrayElement x190, Throw x10, ThrowNew x10
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef37ef5780  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean I(Object[] arg0) {
            byte v13;
            byte v30;
            long v36;
            long v38;
            long v44;
            long v45;
            long v46;
            long v50;
            long v57;
            long v60;
            long v63;
            long v65;
            long v66;
            long v72;
            long v73;
            long v77;
            long v80;
            long v83;
            long v88;
            long v98;
            long v100;
            long v106;
            long v108;
            long v109;
            int v115;
            int v120;
            long v127;
            long v141;
            int v143;
            int v144;
            long v147;
            long v154;
            long v156;
            long v162;
            long v163;
            long v168;
            long v170;
            long v173;
            long v175;
            long v181;
            long v182;
            long v185;
            long v186;
            long v192;
            long v193;
            long v197;
            long v199;
            long v200;
            long v203;
            long v208;
            long v209;
            long v213;
            long v214;
            long v218;
            long v220;
            long v227;
            long v232;
            long v241;
            long v243;
            long v249;
            long v252;
            long v254;
            long v255;
            long v258;
            long v262;
            long v264;
            long v270;
            long v271;
            long v276;
            long v278;
            long v281;
            long v283;
            long v289;
            long v291;
            long v292;
            long v294;
            long v297;
            long v298;
            long v300;
            long v303;
            long v305;
            long v308;
            long v313;
            long v316;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;

        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_225;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_226;
        }
        v320.m512i_i64[0] = arg0[1];
        if ((arg0[1] instanceof bf) == 0) {
            // goto LABEL_75;
        }
        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 4;
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        v320.m512i_i64[0] = arg0[4];
        v13 = arg0[4] instanceof Integer;
        if (v13 == 0) {
            // label LABEL_77:
            // goto LABEL_76;
        }
        if (v320.m512i_i64[0] == 0) {
            // goto LABEL_225;
        }
        v320.m512i_i32[0] = v320.m512i_i64[0].intValue();
        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 3;
        if ((v320.m512i_i32[2] >= arg0.length) || (v320.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v320.m512i_i64[0] = arg0[length];
        if ((v320.m512i_i64[0] instanceof Integer) == 0) {
            // goto LABEL_75;
        }
        if (v320.m512i_i64[0] == 0) {
            // goto LABEL_225;
        }
        v320.m512i_i32[0] = v320.m512i_i64[0].intValue();
        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 2;
        if (arg0 == 0) {
            // goto LABEL_225;
        }
        if ((v320.m512i_i32[2] >= arg0.length) || (v320.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v320.m512i_i64[0] = arg0[length];
        if ((v320.m512i_i64[0] instanceof OY) == 0) {
            // goto LABEL_75;
        }
        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 5;
        if (arg0 == 0) {
            // goto LABEL_225;
        }
        if ((v320.m512i_i32[2] >= arg0.length) || (v320.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v320.m512i_i64[0] = arg0[length];
        if ((v320.m512i_i64[0] instanceof Integer) == 0) {
            // label LABEL_75:
            // label LABEL_76:
            // goto LABEL_226;
        }
        if (v320.m512i_i64[0] == 0) {
            // goto LABEL_225;
        }
        v320.m512i_i32[0] = v320.m512i_i64[0].intValue();
        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_225;
        }
        if ((v320.m512i_i32[2] >= arg0.length) || (v320.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v320.m512i_i64[0] = arg0[length];
        v30 = v320.m512i_i64[0] instanceof Long;
        if (v30 == 0) {
            // goto LABEL_77;
        }
        if (v320.m512i_i64[0] == 0) {
            // goto LABEL_225;
        }
        v320.m512i_i64[0] = v320.m512i_i64[0].longValue();
        v36 = Da.a ^ v320.m512i_i64[0];
        v320.m512i_i64[1] = 0x1D6FEAB3B0CA;
        v320.m512i_i64[0] = v36;
        if (((int)(NativeSupport.raw(85441, v322))) == 0) {
            v325 = Object.lookup();
            v80 = new Class[3];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v88 = MethodType.methodType();
            v323 = v325.findStatic();
            return false;
            v324 = new Class[2];
            v324[0] = Long.TYPE;
            v324[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v325;
            v100[1] = "\u00e9";
            v100[2] = v98;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 85441, v106);
        }
        v38 = new Object[2];
        v44 = Long.valueOf();
        v45 = env;
        NativeSupport.raw(a1, v38, 0, v44);
        v46 = Long.valueOf();
        v38[1] = v46;
        v50 = InternalUtil.invokeSpread();
        v320.m512i_i64[0] = arg0[1];
        v320.m512i_i64[1] = v36 ^ 0x19EB7BB15D71;
        v320.m512i_i64[2] = v320.m512i_i64[0];
        v320.m512i_i32[6] = v320.m512i_i32[0];
        v320.m512i_i32[8] = v320.m512i_i32[0];
        v320.m512i_i32[10] = v320.m512i_i32[0];
        v320.m512i_i32[12] = 6;
        if (Object.class == 0) {
            // goto LABEL_58;
        }
        v320.m512i_i64[6] = new Object[v320.m512i_u32[12]];
        if (v320.m512i_i64[6] == 0) {
            // goto LABEL_58;
        }
        *(v320.m512i_u64[6]) = *(v320.m512i_u64[5]);
        v320.m512i_i64[5] = v320.m512i_i64[7];
        v320.m512i_i64[6] = v320.m512i_i64[7];
        v320.m512i_i64[7] = v320.m512i_i64[6];
        if (Integer.class == 0) {
            // goto LABEL_58;
        }
        if (Integer.class == 0) {
            // goto LABEL_58;
        }
        v57 = env;
        if (Integer.valueOf == 0) {
            // goto LABEL_162;
        }
        v320.m512i_i64[7] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v320.m512i_u64[7]);
        v321 = 5;
        v320.m512i_i64[7] = v321;
        if (v320.m512i_i64[6] == 0) {
            // goto LABEL_263;
        }
        v320.m512i_i64[6][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        *(v320.m512i_u64[5]) = *(v320.m512i_u64[4]);
        v320.m512i_i64[4] = v320.m512i_i64[6];
        v320.m512i_i64[5] = v320.m512i_i64[6];
        v320.m512i_i64[6] = v320.m512i_i64[5];
        v320.m512i_i64[6] = Integer.valueOf(v320.m512i_u64[6]);
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        v320.m512i_i32[14] = 4;
        v320.m512i_i64[6] = v320.m512i_i64[7];
        v320.m512i_i64[7] = v320.m512i_i64[6];
        if (v320.m512i_i64[5] == 0) {
            // goto LABEL_263;
        }
        v320.m512i_i64[5][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        *(v320.m512i_u64[4]) = *(v320.m512i_u64[3]);
        v320.m512i_i64[3] = v320.m512i_i64[5];
        v320.m512i_i64[4] = v320.m512i_i64[5];
        v320.m512i_i64[5] = v320.m512i_i64[4];
        v320.m512i_i64[5] = Integer.valueOf(v320.m512i_u64[5]);
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        v320.m512i_i32[12] = 3;
        v320.m512i_i64[5] = v320.m512i_i64[6];
        v320.m512i_i64[6] = v320.m512i_i64[5];
        if (v320.m512i_i64[4] == 0) {
            // goto LABEL_263;
        }
        v320.m512i_i64[4][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        *(v320.m512i_u64[3]) = *(v320.m512i_u64[2]);
        v115 = *(v320.m512i_u64[3]);
        v320.m512i_i64[2] = v320.m512i_i64[4];
        v320.m512i_i64[3] = v320.m512i_i64[4];
        v320.m512i_i32[10] = 2;
        v320.m512i_i64[4] = v320.m512i_i64[5];
        v320.m512i_i64[5] = v115;
        if (v320.m512i_i64[2] == 0) {
            // goto LABEL_263;
        }
        *((v115) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        *(v320.m512i_u64[2]) = *(v320.m512i_u64[1]);
        v320.m512i_i64[1] = v320.m512i_i64[3];
        *(v320.m512i_u64[3]) = *(v320.m512i_u64[2]);
        v320.m512i_i64[2] = v320.m512i_i64[4];
        if (Long.class == 0) {
            // goto LABEL_58;
        }
        if (Long.class == 0) {
            // goto LABEL_58;
        }
        v57 = env;
        v320.m512i_i64[3] = NativeSupport.raw(a1, Long.class, Long.valueOf, v320.m512i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        v320.m512i_i32[8] = 1;
        v320.m512i_i64[3] = v320.m512i_i64[4];
        v320.m512i_i64[4] = v320.m512i_i64[3];
        v320.m512i_i64[2][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        *(v320.m512i_u64[1]) = *v320.m512i_i8;
        v120 = *(v320.m512i_u64[1]);
        v320.m512i_i64[0] = v320.m512i_i64[2];
        v320.m512i_i64[1] = v320.m512i_i64[2];
        v320.m512i_i32[6] = 0;
        v320.m512i_i64[2] = v320.m512i_i64[3];
        v320.m512i_i64[3] = v120;
        if (v320.m512i_i64[0] != 0) {
            *((v120) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
            if (Da.class == 0) {
                // goto LABEL_58;
            }
            if (self.x == 0) {
                // goto LABEL_58;
            }
            v319 = self.x(v320);
            if (NativeSupport.hasException()) {
                // goto LABEL_58;
            }
            if ((v50 != 0) || (((int)v319) != 0)) {
                return false;
            }
            v320.m512i_i64[0] = arg0[1];
            v320.m512i_i64[1] = v320.m512i_i64[0];
            v320.m512i_i32[4] = v320.m512i_i32[0];
            v320.m512i_i64[3] = v36 ^ 0x1D6FEAB3B0CA;
            v320.m512i_i32[8] = v320.m512i_i32[0];
            v320.m512i_i32[10] = v320.m512i_i32[0];
            v320.m512i_i32[12] = 6;
            v320.m512i_i64[6] = new Object[v320.m512i_u32[12]];
            if (v320.m512i_i64[6] != 0) {
                *(v320.m512i_u64[6]) = *(v320.m512i_u64[5]);
                v320.m512i_i64[5] = v320.m512i_i64[7];
                v320.m512i_i64[6] = v320.m512i_i64[7];
                v320.m512i_i64[7] = v320.m512i_i64[6];
                v127 = env;
                if (Integer.valueOf == 0) {
                    // label LABEL_301:
                    v292 = NativeSupport.raw(a1);
                    // goto LABEL_297;
                }
                v320.m512i_i64[7] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v320.m512i_u64[7]);
                v321 = 5;
                v320.m512i_i64[7] = v321;
                if (v320.m512i_i64[6] == 0) {
                    // goto LABEL_294;
                }
                v320.m512i_i64[6][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                *(v320.m512i_u64[5]) = *(v320.m512i_u64[4]);
                v320.m512i_i64[4] = v320.m512i_i64[6];
                v320.m512i_i64[5] = v320.m512i_i64[6];
                v320.m512i_i64[6] = v320.m512i_i64[5];
                v320.m512i_i64[6] = Integer.valueOf(v320.m512i_u64[6]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_296;
                }
                v320.m512i_i32[14] = 4;
                v320.m512i_i64[6] = v320.m512i_i64[7];
                v320.m512i_i64[7] = v320.m512i_i64[6];
                if (v320.m512i_i64[5] != 0) {
                    v320.m512i_i64[5][0] = /*value unresolved*/ null;
                    *(v320.m512i_u64[4]) = *(v320.m512i_u64[3]);
                    v320.m512i_i64[3] = v320.m512i_i64[5];
                    *(v320.m512i_u64[5]) = *(v320.m512i_u64[4]);
                    v320.m512i_i64[4] = v320.m512i_i64[6];
                    v127 = env;
                    v320.m512i_i64[5] = NativeSupport.raw(a1, Long.class, Long.valueOf, v320.m512i_u64[5]);
                    v320.m512i_i32[12] = 3;
                    v320.m512i_i64[5] = v320.m512i_i64[6];
                    v320.m512i_i64[6] = v320.m512i_i64[5];
                    v320.m512i_i64[4][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    *(v320.m512i_u64[3]) = *(v320.m512i_u64[2]);
                    v320.m512i_i64[2] = v320.m512i_i64[4];
                    v320.m512i_i64[3] = v320.m512i_i64[4];
                    v320.m512i_i64[4] = v320.m512i_i64[3];
                    if (Integer.class == 0) {
                        // goto LABEL_308;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_308;
                    }
                    v141 = env;
                    if (Integer.valueOf == 0) {
                        v298 = NativeSupport.raw(a1);
                        // goto LABEL_324;
                    }
                    v320.m512i_i64[4] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v320.m512i_u64[4]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_308;
                    }
                    v320.m512i_i32[10] = 2;
                    v320.m512i_i64[4] = v320.m512i_i64[5];
                    v320.m512i_i64[5] = v320.m512i_i64[4];
                    if (v320.m512i_i64[3] != 0) {
                        v320.m512i_i64[3][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_308;
                        }
                        *(v320.m512i_u64[2]) = *(v320.m512i_u64[1]);
                        v143 = *(v320.m512i_u64[2]);
                        v320.m512i_i64[1] = v320.m512i_i64[3];
                        v320.m512i_i64[2] = v320.m512i_i64[3];
                        v320.m512i_i32[8] = 1;
                        v320.m512i_i64[3] = v320.m512i_i64[4];
                        v320.m512i_i64[4] = v143;
                        if (v320.m512i_i64[1] != 0) {
                            *((v143) + 1)[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_308;
                            }
                            *(v320.m512i_u64[1]) = *v320.m512i_i8;
                            v144 = *(v320.m512i_u64[1]);
                            v320.m512i_i64[0] = v320.m512i_i64[2];
                            v320.m512i_i64[1] = v320.m512i_i64[2];
                            v320.m512i_i32[6] = 0;
                            v320.m512i_i64[2] = v320.m512i_i64[3];
                            v320.m512i_i64[3] = v144;
                            if (v320.m512i_i64[0] != 0) {
                                *((v144) + 1)[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_308;
                                }
                                if (Da.class == 0) {
                                    // goto LABEL_308;
                                }
                                if (self.w == 0) {
                                    // goto LABEL_308;
                                }
                                v319 = self.w(v320);
                                return false;
                                // goto LABEL_308;
                            }
                        }
                    }
                    v300 = env;
                    if (NullPointerException.class == 0) {
                        v298 = NativeSupport.raw(a1);
                        // label LABEL_324:
                        v294 = env;
                        if ((NativeSupport.raw(a1, v298, Pl.class)) == 0) {
                            if ((v298 instanceof Pl) != 0) {
                                // goto LABEL_212;
                            }
                            // goto LABEL_261;
                        }
                        // goto LABEL_191;
                        // label LABEL_328:
                        NativeSupport.raw(a1);
                        // goto LABEL_329;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_308:
                    v298 = NativeSupport.exceptionOccurred();
                    // goto LABEL_324;
                    // goto LABEL_296;
                    // goto LABEL_301;
                } else {
                    // label LABEL_294:
                    v291 = env;
                    if (NullPointerException.class == 0) {
                        v292 = NativeSupport.raw(a1);
                        // label LABEL_297:
                        v294 = env;
                        if ((NativeSupport.raw(a1, v292, Pl.class)) == 0) {
                            if ((v292 instanceof Pl) != 0) {
                                // goto LABEL_212;
                            }
                            // goto LABEL_261;
                        }
                        // goto LABEL_191;
                        // goto LABEL_328;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_296:
            v292 = NativeSupport.exceptionOccurred();
            // goto LABEL_297;
        }
        // label LABEL_263:
        v252 = env;
        if (NullPointerException.class == 0) {
            v60 = NativeSupport.raw(a1);
            // goto LABEL_59;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_58;
        // label LABEL_162:
        v60 = NativeSupport.raw(a1);
        // goto LABEL_59;
        // label LABEL_58:
        v60 = NativeSupport.exceptionOccurred();
        // label LABEL_59:
        v63 = env;
        if (Pl.class == 0) {
            // goto LABEL_260;
        }
        if ((NativeSupport.raw(a1, v60, Pl.class)) == 0) {
            // goto LABEL_261;
        }
        v320.m512i_i64[0] = 0xAEF89F28A1801D24;
        v320.m512i_i64[1] = v36;
        if (((int)(NativeSupport.raw(85446, v322))) != 0) {
            // label LABEL_62:
            v65 = env;
            v66 = NativeSupport.raw(a1, 3, Object.class, 0);
            v66[0] = v60;
            if (Long.class == 0) {
                // goto LABEL_107;
            }
            if (Long.class == 0) {
                // goto LABEL_107;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_107;
            }
            v72 = Long.valueOf();
            v66[1] = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            v73 = Long.valueOf();
            v66[2] = v73;
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_107;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_107;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_107;
            }
            v77 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (v77 != 0) {
                Throw();
                // label LABEL_107:
                v109 = NativeSupport.exceptionOccurred();
                // goto LABEL_189;
            }
            v297 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_107;
            v109 = NativeSupport.raw(a1);
            // label LABEL_189:
            v63 = env;
            if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                // goto LABEL_261;
            }
            // label LABEL_191:
            // goto LABEL_192;
            // label LABEL_260:
            NativeSupport.raw(a1);
            // goto LABEL_261;
            // label LABEL_188:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_189;
        }
        if (Object.class == 0) {
            // goto LABEL_107;
        }
        if (lookup == 0) {
            // goto LABEL_107;
        }
        v108 = Object.lookup();
        // goto LABEL_107;
        v65 = env;
        if (Class.class == 0) {
            // goto LABEL_188;
        }
        v147 = NativeSupport.raw(a1, 3, Class.class, 0);
        v65 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
        v65 = env;
        if (String.class == 0) {
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, v147, 1, String.class);
        v65 = env;
        if (MethodType.class == 0) {
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, v147, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_107;
        }
        v154 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        // goto LABEL_107;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_107;
        }
        v156 = env;
        if (self.findStatic == 0) {
            v109 = NativeSupport.raw(a1);
            // goto LABEL_189;
        }
        v313 = NativeSupport.raw(a1, aBxes);
        v108.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (Pl.class == 0) {
            // label LABEL_317:
            NativeSupport.exceptionOccurred();
            // label LABEL_329:
            // goto LABEL_261;
        }
        v162 = env;
        if (Class.class == 0) {
            // goto LABEL_292;
        }
        v163 = NativeSupport.raw(a1, 3, Class.class, 0, v313, v154);
        v162 = env;
        if (Object.class == 0) {
            // goto LABEL_292;
        }
        NativeSupport.raw(a1, v163, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_187;
        }
        v168 = env;
        if (Long.TYPE == 0) {
            v181 = NativeSupport.raw(a1);
            // goto LABEL_311;
        }
        v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v163[1] = v170;
        v163[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_187;
        }
        v173 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        v162 = env;
        if (Object.class == 0) {
            // label LABEL_292:
            v181 = NativeSupport.raw(a1);
            // goto LABEL_311;
        }
        v175 = NativeSupport.raw(a1, 3, Object.class, 0, v163);
        v175[0] = v108;
        v175[1] = "\u00e9";
        v175[2] = v173;
        v322 = InternalUtil.invokeMethodHandle();
        v322 = InternalUtil.spreadOf();
        v303 = NewGlobalRef(v322);
        v322 = sub_46EF4360ED20(a1, 85446, v303);
        // goto LABEL_62;
        // label LABEL_187:
        v181 = NativeSupport.exceptionOccurred();
        // label LABEL_311:
        if ((v181 instanceof Pl) == 0) {
            // goto LABEL_331;
        }
        // label LABEL_192:
        v320.m512i_i64[0] = 0xAEF89F28A1801D24;
        v320.m512i_i64[1] = v36;
        if (((int)(NativeSupport.raw(85452, v322))) != 0) {
            // goto LABEL_193;
        }
        if (Object.class == 0) {
            // goto LABEL_209;
        }
        if (lookup == 0) {
            // goto LABEL_209;
        }
        v199 = Object.lookup();
        // goto LABEL_209;
        v254 = env;
        if (Class.class == 0) {
            // goto LABEL_290;
        }
        v255 = NativeSupport.raw(a1, 3, Class.class, 0);
        v254 = env;
        // label LABEL_290:
        v200 = NativeSupport.raw(a1);
        // goto LABEL_210;
        NativeSupport.raw(a1, v255, 2, v258);
        if (methodType == 0) {
            // goto LABEL_209;
        }
        v262 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        // goto LABEL_209;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_209;
        }
        v264 = env;
        if (self.findStatic == 0) {
            v200 = NativeSupport.raw(a1);
            // goto LABEL_210;
        }
        v316 = NativeSupport.raw(a1, aBxes);
        v199.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (Pl.class == 0) {
            // goto LABEL_317;
        }
        v270 = env;
        if (Class.class == 0) {
            // goto LABEL_293;
        }
        v271 = NativeSupport.raw(a1, 3, Class.class, 0, v316, v262);
        v270 = env;
        if (Object.class == 0) {
            // goto LABEL_293;
        }
        NativeSupport.raw(a1, v271, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_289:
            v289 = NativeSupport.exceptionOccurred();
            // goto LABEL_319;
        }
        v276 = env;
        if (Long.TYPE == 0) {
            v289 = NativeSupport.raw(a1);
            // label LABEL_319:
            if ((v289 instanceof Pl) != 0) {
                // goto LABEL_213;
            }
            // label LABEL_331:
            v214 = env;
            // goto LABEL_262;
        }
        v278 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v271[1] = v278;
        v271[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_289;
        }
        v281 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        v270 = env;
        if (Object.class == 0) {
            // label LABEL_293:
            v289 = NativeSupport.raw(a1);
            // goto LABEL_319;
        }
        v283 = NativeSupport.raw(a1, 3, Object.class, 0, v271);
        v283[0] = v199;
        v283[1] = "\u00e9";
        v283[2] = v281;
        if (InternalUtil.class == 0) {
            // goto LABEL_289;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_289;
        }
        v322 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_289;
        }
        v322 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_289;
        }
        v308 = NewGlobalRef(v322);
        v322 = sub_46EF4360ED20(a1, 85452, v308);
        // label LABEL_193:
        v185 = env;
        if (Object.class == 0) {
            v182 = NativeSupport.raw(a1);
            v63 = env;
            if (Pl.class == 0) {
                // goto LABEL_260;
            }
            if ((NativeSupport.raw(a1, v182, Pl.class)) != 0) {
                // goto LABEL_212;
            }
            // label LABEL_261:
            v214 = env;
            // goto LABEL_262;
        }
        v186 = NativeSupport.raw(a1, 3, Object.class, 0);
        v186[0] = v289;
        if (Long.class == 0) {
            // goto LABEL_209;
        }
        if (Long.class == 0) {
            // goto LABEL_209;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_209;
        }
        v192 = Long.valueOf();
        v186[1] = v192;
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        v193 = Long.valueOf();
        v186[2] = v193;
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
        v197 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (v197 != 0) {
            Throw();
            // label LABEL_209:
            v200 = NativeSupport.exceptionOccurred();
            // goto LABEL_210;
        }
        v305 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_209;
        v200 = NativeSupport.raw(a1);
        // label LABEL_210:
        v63 = env;
        if (Pl.class == 0) {
            // goto LABEL_260;
        }
        if ((NativeSupport.raw(a1, v200, Pl.class)) == 0) {
            // goto LABEL_261;
        }
        // label LABEL_212:
        // label LABEL_213:
        v320.m512i_i64[0] = 0xAEF89F28A1801D24;
        v320.m512i_i64[1] = v36;
        if (((int)(NativeSupport.raw(85454, v322))) == 0) {
            v218 = Object.lookup();
            return false;
            v220 = new Class[3];
            v220[0] = MethodHandles.Lookup.class;
            v220[1] = String.class;
            v220[2] = MethodType.class;
            v227 = MethodType.methodType();
            return false;
            v218.findStatic();
            return false;
            v232 = new Class[3];
            v232[0] = Object.class;
            v232[1] = Long.TYPE;
            v232[2] = Long.TYPE;
            v241 = MethodType.methodType();
            v243 = new Object[3];
            v243[0] = v218;
            v243[1] = "\u00e9";
            v243[2] = v241;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v249 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 85454, v249);
        }
        v203 = new Object[3];
        v203[0] = v200;
        v208 = Long.valueOf();
        v203[1] = v208;
        v209 = Long.valueOf();
        v203[2] = v209;
        v213 = InternalUtil.invokeSpread();
        if (v213 != 0) {
            v214 = env;
            // label LABEL_262:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_225;
    }

    // native EA: 0x46ef37ef9220  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean B(Object[] arg0) {
            byte v11;
            byte v22;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v56;
            long v59;
            long v62;
            long v64;
            long v65;
            long v71;
            long v72;
            long v76;
            long v78;
            long v80;
            long v83;
            long v88;
            long v91;
            long v97;
            long v100;
            long v102;
            long v108;
            long v110;
            long v111;
            int v124;
            int v125;
            long v132;
            int v139;
            int v140;
            long v144;
            long v148;
            long v155;
            long v157;
            long v163;
            long v164;
            long v169;
            long v171;
            long v174;
            long v176;
            long v182;
            long v183;
            long v186;
            long v187;
            long v193;
            long v194;
            long v198;
            long v200;
            long v201;
            long v204;
            long v209;
            long v210;
            long v214;
            long v215;
            long v219;
            long v221;
            long v228;
            long v233;
            long v242;
            long v244;
            long v250;
            long v253;
            long v255;
            long v256;
            long v259;
            long v263;
            long v265;
            long v271;
            long v272;
            long v277;
            long v279;
            long v282;
            long v284;
            long v290;
            long v292;
            long v293;
            long v295;
            long v298;
            long v299;
            long v301;
            long v304;
            long v306;
            long v309;
            long v313;
            long v316;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;

        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 3;
        if (arg0 == 0) {
            // goto LABEL_227;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_228;
        }
        v320.m512i_i64[0] = arg0[3];
        v11 = arg0[3] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_77;
        }
        if (v320.m512i_i64[0] == 0) {
            // goto LABEL_227;
        }
        v320.m512i_i64[0] = v320.m512i_i64[0].longValue();
        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_227;
        }
        if ((v320.m512i_i32[2] >= arg0.length) || (v320.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v320.m512i_i64[0] = arg0[length];
        if ((v320.m512i_i64[0] instanceof bf) == 0) {
            // label LABEL_79:
            // goto LABEL_78;
        }
        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 4;
        if ((v320.m512i_i32[2] >= arg0.length) || (v320.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v320.m512i_i64[0] = arg0[length];
        v22 = v320.m512i_i64[0] instanceof Integer;
        if (v22 == 0) {
            // label LABEL_77:
            // label LABEL_78:
            // goto LABEL_228;
        }
        if (v320.m512i_i64[0] == 0) {
            // goto LABEL_227;
        }
        v320.m512i_i32[0] = v320.m512i_i64[0].intValue();
        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 5;
        if (arg0 == 0) {
            // goto LABEL_227;
        }
        if ((v320.m512i_i32[2] >= arg0.length) || (v320.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v320.m512i_i64[0] = arg0[length];
        if ((v320.m512i_i64[0] instanceof Integer) == 0) {
            // goto LABEL_79;
        }
        if (v320.m512i_i64[0] == 0) {
            // goto LABEL_227;
        }
        v320.m512i_i32[0] = v320.m512i_i64[0].intValue();
        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_227;
        }
        if ((v320.m512i_i32[2] >= arg0.length) || (v320.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v320.m512i_i64[0] = arg0[length];
        if ((v320.m512i_i64[0] instanceof OY) == 0) {
            // goto LABEL_79;
        }
        v320.m512i_i64[0] = arg0;
        v320.m512i_i32[2] = 2;
        if (arg0 == 0) {
            // goto LABEL_227;
        }
        if ((v320.m512i_i32[2] >= arg0.length) || (v320.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v320.m512i_i64[0] = arg0[length];
        if ((v320.m512i_i64[0] instanceof Integer) == 0) {
            // goto LABEL_79;
        }
        if (v320.m512i_i64[0] == 0) {
            // goto LABEL_227;
        }
        v320.m512i_i32[0] = v320.m512i_i64[0].intValue();
        v37 = Da.a ^ v320.m512i_i64[0];
        v320.m512i_i64[1] = 0x4E310968C1B8;
        v320.m512i_i64[0] = v37;
        if (((int)(NativeSupport.raw(85456, v322))) == 0) {
            v78 = Object.lookup();
            v80 = new Class[3];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v88 = MethodType.methodType();
            v323 = v78.findStatic();
            return false;
            v91 = new Class[2];
            v97 = GetStaticObjectField(Long.class);
            v91[0] = v97;
            v91[1] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v78;
            v102[1] = "\u00e9";
            v102[2] = v100;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 85456, v108);
        }
        v39 = new Object[2];
        v44 = Long.valueOf();
        v39[0] = v44;
        v45 = Long.valueOf();
        v39[1] = v45;
        v49 = InternalUtil.invokeSpread();
        v320.m512i_i64[0] = v320.m512i_i64[0];
        v320.m512i_i64[1] = v320.m512i_i64[0];
        v320.m512i_i32[4] = v320.m512i_i32[0];
        v320.m512i_i64[3] = v37 ^ 0x11DD5F05D40D;
        v320.m512i_i32[8] = v320.m512i_i32[0];
        v320.m512i_i32[10] = v320.m512i_i32[0];
        v320.m512i_i32[12] = 6;
        if (Object.class == 0) {
            // goto LABEL_60;
        }
        v320.m512i_i64[6] = new Object[v320.m512i_u32[12]];
        if (v320.m512i_i64[6] == 0) {
            // goto LABEL_60;
        }
        *(v320.m512i_u64[6]) = *(v320.m512i_u64[5]);
        v320.m512i_i64[5] = v320.m512i_i64[7];
        v320.m512i_i64[6] = v320.m512i_i64[7];
        v320.m512i_i64[7] = v320.m512i_i64[6];
        if (Integer.class == 0) {
            // goto LABEL_60;
        }
        if (Integer.class == 0) {
            // goto LABEL_60;
        }
        v56 = env;
        if (Integer.valueOf == 0) {
            // goto LABEL_164;
        }
        v320.m512i_i64[7] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v320.m512i_u64[7]);
        v321 = 5;
        v320.m512i_i64[7] = v321;
        if (v320.m512i_i64[6] == 0) {
            // goto LABEL_265;
        }
        v320.m512i_i64[6][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        *(v320.m512i_u64[5]) = *(v320.m512i_u64[4]);
        v320.m512i_i64[4] = v320.m512i_i64[6];
        v320.m512i_i64[5] = v320.m512i_i64[6];
        v320.m512i_i64[6] = v320.m512i_i64[5];
        v320.m512i_i64[6] = Integer.valueOf(v320.m512i_u64[6]);
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v320.m512i_i32[14] = 4;
        v320.m512i_i64[6] = v320.m512i_i64[7];
        v320.m512i_i64[7] = v320.m512i_i64[6];
        if (v320.m512i_i64[5] == 0) {
            // goto LABEL_265;
        }
        v320.m512i_i64[5][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        *(v320.m512i_u64[4]) = *(v320.m512i_u64[3]);
        v320.m512i_i64[3] = v320.m512i_i64[5];
        *(v320.m512i_u64[5]) = *(v320.m512i_u64[4]);
        v320.m512i_i64[4] = v320.m512i_i64[6];
        if (Long.class == 0) {
            // goto LABEL_60;
        }
        if (Long.class == 0) {
            // goto LABEL_60;
        }
        v56 = env;
        v320.m512i_i64[5] = NativeSupport.raw(a1, Long.class, Long.valueOf, v320.m512i_u64[5]);
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v320.m512i_i32[12] = 3;
        v320.m512i_i64[5] = v320.m512i_i64[6];
        v320.m512i_i64[6] = v320.m512i_i64[5];
        v320.m512i_i64[4][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        *(v320.m512i_u64[3]) = *(v320.m512i_u64[2]);
        v320.m512i_i64[2] = v320.m512i_i64[4];
        v320.m512i_i64[3] = v320.m512i_i64[4];
        v320.m512i_i64[4] = v320.m512i_i64[3];
        if (Integer.class == 0) {
            // goto LABEL_60;
        }
        if (Integer.class == 0) {
            // goto LABEL_60;
        }
        v56 = env;
        v320.m512i_i64[4] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v320.m512i_u64[4]);
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        v320.m512i_i32[10] = 2;
        v320.m512i_i64[4] = v320.m512i_i64[5];
        v320.m512i_i64[5] = v320.m512i_i64[4];
        if (v320.m512i_i64[3] != 0) {
            v320.m512i_i64[3][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            *(v320.m512i_u64[2]) = *(v320.m512i_u64[1]);
            v124 = *(v320.m512i_u64[2]);
            v320.m512i_i64[1] = v320.m512i_i64[3];
            v320.m512i_i64[2] = v320.m512i_i64[3];
            v320.m512i_i32[8] = 1;
            v320.m512i_i64[3] = v320.m512i_i64[4];
            v320.m512i_i64[4] = v124;
            if (v320.m512i_i64[1] != 0) {
                *((v124) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_60;
                }
                *(v320.m512i_u64[1]) = *v320.m512i_i8;
                v125 = *(v320.m512i_u64[1]);
                v320.m512i_i64[0] = v320.m512i_i64[2];
                v320.m512i_i64[1] = v320.m512i_i64[2];
                v320.m512i_i32[6] = 0;
                v320.m512i_i64[2] = v320.m512i_i64[3];
                v320.m512i_i64[3] = v125;
                if (v320.m512i_i64[0] != 0) {
                    *((v125) + 1)[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_60;
                    }
                    if (Da.class == 0) {
                        // goto LABEL_60;
                    }
                    if (self.w == 0) {
                        // goto LABEL_60;
                    }
                    v319 = self.w(v320);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_60;
                    }
                    if ((v49 != 0) || (((int)v319) != 0)) {
                        return false;
                    }
                    v320.m512i_i64[0] = v37 ^ 0x4E310968C1B8;
                    v320.m512i_i64[1] = v320.m512i_i64[0];
                    v320.m512i_i64[2] = v320.m512i_i64[0];
                    v320.m512i_i32[6] = v320.m512i_i32[0];
                    v320.m512i_i32[8] = v320.m512i_i32[0] - 1;
                    v320.m512i_i32[10] = v320.m512i_i32[0];
                    v320.m512i_i32[12] = 6;
                    if (Object.class == 0) {
                        // goto LABEL_298;
                    }
                    v320.m512i_i64[6] = new Object[v320.m512i_u32[12]];
                    if (v320.m512i_i64[6] == 0) {
                        // goto LABEL_298;
                    }
                    *(v320.m512i_u64[6]) = *(v320.m512i_u64[5]);
                    v320.m512i_i64[5] = v320.m512i_i64[7];
                    v320.m512i_i64[6] = v320.m512i_i64[7];
                    v320.m512i_i64[7] = v320.m512i_i64[6];
                    if (Integer.class == 0) {
                        // goto LABEL_298;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_298;
                    }
                    v132 = env;
                    if (Integer.valueOf != 0) {
                        v320.m512i_i64[7] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v320.m512i_u64[7]);
                        if (NativeSupport.hasException()) {
                            // label LABEL_298:
                            v293 = NativeSupport.exceptionOccurred();
                            // goto LABEL_299;
                        }
                        v321 = 5;
                        v320.m512i_i64[7] = v321;
                        if (v320.m512i_i64[6] != 0) {
                            v320.m512i_i64[6][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_298;
                            }
                            *(v320.m512i_u64[5]) = *(v320.m512i_u64[4]);
                            v320.m512i_i64[4] = v320.m512i_i64[6];
                            v320.m512i_i64[5] = v320.m512i_i64[6];
                            v320.m512i_i64[6] = v320.m512i_i64[5];
                            v320.m512i_i64[6] = Integer.valueOf(v320.m512i_u64[6]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_298;
                            }
                            v320.m512i_i32[14] = 4;
                            v320.m512i_i64[6] = v320.m512i_i64[7];
                            v320.m512i_i64[7] = v320.m512i_i64[6];
                            if (v320.m512i_i64[5] != 0) {
                                v320.m512i_i64[5][0] = /*value unresolved*/ null;
                                *(v320.m512i_u64[4]) = *(v320.m512i_u64[3]);
                                v320.m512i_i64[3] = v320.m512i_i64[5];
                                v320.m512i_i64[4] = v320.m512i_i64[5];
                                v320.m512i_i64[5] = v320.m512i_i64[4];
                                v320.m512i_i64[5] = Integer.valueOf(v320.m512i_u64[5]);
                                v320.m512i_i32[12] = 3;
                                v320.m512i_i64[5] = v320.m512i_i64[6];
                                v320.m512i_i64[6] = v320.m512i_i64[5];
                                if (v320.m512i_i64[4] != 0) {
                                    v320.m512i_i64[4][0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_310;
                                    }
                                    *(v320.m512i_u64[3]) = *(v320.m512i_u64[2]);
                                    v139 = *(v320.m512i_u64[3]);
                                    v320.m512i_i64[2] = v320.m512i_i64[4];
                                    v320.m512i_i64[3] = v320.m512i_i64[4];
                                    v320.m512i_i32[10] = 2;
                                    v320.m512i_i64[4] = v320.m512i_i64[5];
                                    v320.m512i_i64[5] = v139;
                                    if (v320.m512i_i64[2] != 0) {
                                        *((v139) + 1)[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_310;
                                        }
                                        *(v320.m512i_u64[2]) = *(v320.m512i_u64[1]);
                                        v140 = *(v320.m512i_u64[2]);
                                        v320.m512i_i64[1] = v320.m512i_i64[3];
                                        v320.m512i_i64[2] = v320.m512i_i64[3];
                                        v320.m512i_i32[8] = 1;
                                        v320.m512i_i64[3] = v320.m512i_i64[4];
                                        v320.m512i_i64[4] = v140;
                                        if (v320.m512i_i64[1] != 0) {
                                            *((v140) + 1)[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_310;
                                            }
                                            *(v320.m512i_u64[1]) = *v320.m512i_i8;
                                            v320.m512i_i64[0] = v320.m512i_i64[2];
                                            *(v320.m512i_u64[2]) = *(v320.m512i_u64[1]);
                                            v320.m512i_i64[1] = v320.m512i_i64[3];
                                            if (Long.class == 0) {
                                                // goto LABEL_310;
                                            }
                                            if (Long.class == 0) {
                                                // goto LABEL_310;
                                            }
                                            v144 = env;
                                            if (Long.valueOf == 0) {
                                                v299 = NativeSupport.raw(a1);
                                                // goto LABEL_326;
                                            }
                                            v320.m512i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v320.m512i_u64[2]);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_310;
                                            }
                                            v320.m512i_i32[6] = 0;
                                            v320.m512i_i64[2] = v320.m512i_i64[3];
                                            v320.m512i_i64[3] = v320.m512i_i64[2];
                                            v320.m512i_i64[1][0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_310;
                                            }
                                            if (Da.class == 0) {
                                                // goto LABEL_310;
                                            }
                                            if (self.I == 0) {
                                                // goto LABEL_310;
                                            }
                                            v319 = self.I(v320);
                                            return false;
                                            // goto LABEL_310;
                                        }
                                    }
                                }
                                v301 = env;
                                if (NullPointerException.class == 0) {
                                    v299 = NativeSupport.raw(a1);
                                    // label LABEL_326:
                                    v295 = env;
                                    if ((NativeSupport.raw(a1, v299, Pl.class)) == 0) {
                                        if ((v299 instanceof Pl) != 0) {
                                            // goto LABEL_214;
                                        }
                                        // goto LABEL_263;
                                    }
                                    // goto LABEL_193;
                                    // label LABEL_330:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_331;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_310:
                                v299 = NativeSupport.exceptionOccurred();
                                // goto LABEL_326;
                                // goto LABEL_298;
                            }
                        }
                        v292 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_298;
                        v293 = NativeSupport.raw(a1);
                    } else {
                        v293 = NativeSupport.raw(a1);
                    }
                    // label LABEL_299:
                    v295 = env;
                    if ((NativeSupport.raw(a1, v293, Pl.class)) == 0) {
                        if ((v293 instanceof Pl) != 0) {
                            // goto LABEL_214;
                        }
                        // goto LABEL_263;
                    }
                    // goto LABEL_193;
                    // goto LABEL_330;
                }
            }
        }
        // label LABEL_265:
        v253 = env;
        if (NullPointerException.class == 0) {
            v59 = NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_60;
        // label LABEL_164:
        v59 = NativeSupport.raw(a1);
        // goto LABEL_61;
        // label LABEL_60:
        v59 = NativeSupport.exceptionOccurred();
        // label LABEL_61:
        v62 = env;
        if (Pl.class == 0) {
            // goto LABEL_262;
        }
        if ((NativeSupport.raw(a1, v59, Pl.class)) == 0) {
            // goto LABEL_263;
        }
        v320.m512i_i64[0] = 0xCA3F939A143679E3;
        v320.m512i_i64[1] = v37;
        if (((int)(NativeSupport.raw(85460, v322))) != 0) {
            // label LABEL_64:
            v64 = env;
            v65 = NativeSupport.raw(a1, 3, Object.class, 0);
            v65[0] = v59;
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_109;
            }
            v71 = Long.valueOf();
            v65[1] = v71;
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v72 = Long.valueOf();
            v65[2] = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_109;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_109;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_109;
            }
            v76 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (v76 != 0) {
                Throw();
                // label LABEL_109:
                v111 = NativeSupport.exceptionOccurred();
                // goto LABEL_191;
            }
            v298 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_109;
            v111 = NativeSupport.raw(a1);
            // label LABEL_191:
            v62 = env;
            if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                // goto LABEL_263;
            }
            // label LABEL_193:
            // goto LABEL_194;
            // label LABEL_262:
            NativeSupport.raw(a1);
            // goto LABEL_263;
            // label LABEL_190:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        if (Object.class == 0) {
            // goto LABEL_109;
        }
        if (lookup == 0) {
            // goto LABEL_109;
        }
        v110 = Object.lookup();
        // goto LABEL_109;
        v64 = env;
        if (Class.class == 0) {
            // goto LABEL_190;
        }
        v148 = NativeSupport.raw(a1, 3, Class.class, 0);
        v64 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
        v64 = env;
        if (String.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v148, 1, String.class);
        v64 = env;
        if (MethodType.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v148, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_109;
        }
        v155 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        // goto LABEL_109;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_109;
        }
        v157 = env;
        if (self.findStatic == 0) {
            v111 = NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        v313 = NativeSupport.raw(a1, aBxes);
        v110.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if (Pl.class == 0) {
            // label LABEL_319:
            NativeSupport.exceptionOccurred();
            // label LABEL_331:
            // goto LABEL_263;
        }
        v163 = env;
        if (Class.class == 0) {
            // goto LABEL_294;
        }
        v164 = NativeSupport.raw(a1, 3, Class.class, 0, v313, v155);
        v163 = env;
        if (Object.class == 0) {
            // goto LABEL_294;
        }
        NativeSupport.raw(a1, v164, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_189;
        }
        v169 = env;
        if (Long.TYPE == 0) {
            v182 = NativeSupport.raw(a1);
            // goto LABEL_313;
        }
        v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v164[1] = v171;
        v164[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_189;
        }
        v174 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_189;
        }
        v163 = env;
        if (Object.class == 0) {
            // label LABEL_294:
            v182 = NativeSupport.raw(a1);
            // goto LABEL_313;
        }
        v176 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
        v176[0] = v110;
        v176[1] = "\u00e9";
        v176[2] = v174;
        v322 = InternalUtil.invokeMethodHandle();
        v322 = InternalUtil.spreadOf();
        v304 = NewGlobalRef(v322);
        v322 = sub_46EF4360ED20(a1, 85460, v304);
        // goto LABEL_64;
        // label LABEL_189:
        v182 = NativeSupport.exceptionOccurred();
        // label LABEL_313:
        if ((v182 instanceof Pl) == 0) {
            // goto LABEL_333;
        }
        // label LABEL_194:
        v320.m512i_i64[0] = 0xCA3F939A143679E3;
        v320.m512i_i64[1] = v37;
        if (((int)(NativeSupport.raw(85464, v322))) != 0) {
            // goto LABEL_195;
        }
        if (Object.class == 0) {
            // goto LABEL_211;
        }
        if (lookup == 0) {
            // goto LABEL_211;
        }
        v200 = Object.lookup();
        // goto LABEL_211;
        v255 = env;
        if (Class.class == 0) {
            // goto LABEL_292;
        }
        v256 = NativeSupport.raw(a1, 3, Class.class, 0);
        v255 = env;
        // label LABEL_292:
        v201 = NativeSupport.raw(a1);
        // goto LABEL_212;
        NativeSupport.raw(a1, v256, 2, v259);
        if (methodType == 0) {
            // goto LABEL_211;
        }
        v263 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        // goto LABEL_211;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_211;
        }
        v265 = env;
        if (self.findStatic == 0) {
            v201 = NativeSupport.raw(a1);
            // goto LABEL_212;
        }
        v316 = NativeSupport.raw(a1, aBxes);
        v200.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        if (Pl.class == 0) {
            // goto LABEL_319;
        }
        v271 = env;
        if (Class.class == 0) {
            // goto LABEL_295;
        }
        v272 = NativeSupport.raw(a1, 3, Class.class, 0, v316, v263);
        v271 = env;
        if (Object.class == 0) {
            // goto LABEL_295;
        }
        NativeSupport.raw(a1, v272, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_291:
            v290 = NativeSupport.exceptionOccurred();
            // goto LABEL_321;
        }
        v277 = env;
        if (Long.TYPE == 0) {
            v290 = NativeSupport.raw(a1);
            // label LABEL_321:
            if ((v290 instanceof Pl) != 0) {
                // goto LABEL_215;
            }
            // label LABEL_333:
            v215 = env;
            // goto LABEL_264;
        }
        v279 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v272[1] = v279;
        v272[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_291;
        }
        v282 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        v271 = env;
        if (Object.class == 0) {
            // label LABEL_295:
            v290 = NativeSupport.raw(a1);
            // goto LABEL_321;
        }
        v284 = NativeSupport.raw(a1, 3, Object.class, 0, v272);
        v284[0] = v200;
        v284[1] = "\u00e9";
        v284[2] = v282;
        if (InternalUtil.class == 0) {
            // goto LABEL_291;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_291;
        }
        v322 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_291;
        }
        v322 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        v309 = NewGlobalRef(v322);
        v322 = sub_46EF4360ED20(a1, 85464, v309);
        // label LABEL_195:
        v186 = env;
        if (Object.class == 0) {
            v183 = NativeSupport.raw(a1);
            v62 = env;
            if (Pl.class == 0) {
                // goto LABEL_262;
            }
            if ((NativeSupport.raw(a1, v183, Pl.class)) != 0) {
                // goto LABEL_214;
            }
            // label LABEL_263:
            v215 = env;
            // goto LABEL_264;
        }
        v187 = NativeSupport.raw(a1, 3, Object.class, 0);
        v187[0] = v290;
        if (Long.class == 0) {
            // goto LABEL_211;
        }
        if (Long.class == 0) {
            // goto LABEL_211;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_211;
        }
        v193 = Long.valueOf();
        v187[1] = v193;
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        v194 = Long.valueOf();
        v187[2] = v194;
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_211;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_211;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_211;
        }
        v198 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        if (v198 != 0) {
            Throw();
            // label LABEL_211:
            v201 = NativeSupport.exceptionOccurred();
            // goto LABEL_212;
        }
        v306 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_211;
        v201 = NativeSupport.raw(a1);
        // label LABEL_212:
        v62 = env;
        if (Pl.class == 0) {
            // goto LABEL_262;
        }
        if ((NativeSupport.raw(a1, v201, Pl.class)) == 0) {
            // goto LABEL_263;
        }
        // label LABEL_214:
        // label LABEL_215:
        v320.m512i_i64[0] = 0xCA3F939A143679E3;
        v320.m512i_i64[1] = v37;
        if (((int)(NativeSupport.raw(85467, v322))) == 0) {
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
            v244[1] = "\u00e9";
            v244[2] = v242;
            v322 = InternalUtil.invokeMethodHandle();
            v322 = InternalUtil.spreadOf();
            v250 = NewGlobalRef(v322);
            v322 = sub_46EF4360ED20(a1, 85467, v250);
        }
        v204 = new Object[3];
        v204[0] = v201;
        v209 = Long.valueOf();
        v204[1] = v209;
        v210 = Long.valueOf();
        v204[2] = v210;
        v214 = InternalUtil.invokeSpread();
        if (v214 != 0) {
            v215 = env;
            // label LABEL_264:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_227;
    }

    // native EA: 0x46ef37efccb0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean w(Object[] arg0) {
            byte v13;
            byte v28;
            byte v34;
            long v39;
            long v41;
            long v47;
            long v48;
            long v49;
            long v53;
            int v72;
            int v73;
            long v76;
            long v79;
            long v81;
            long v82;
            long v89;
            long v91;
            long v95;
            long v99;
            long v101;
            long v104;
            long v106;
            long v112;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            long v128;
            long v130;
            long v137;
            long v145;
            long v152;
            long v155;
            long v157;
            long v163;
            long v165;
            long v171;
            long v172;
            long v176;
            long v178;
            long v181;
            long v184;
            long v189;
            long v199;
            long v201;
            long v207;
            long v208;
            long v210;
            long v212;
            long v214;
            long v215;
            long v218;
            long v222;
            long v224;
            long v230;
            long v231;
            long v236;
            long v238;
            long v241;
            long v243;
            long v249;
            long v250;
            long v252;
            long v254;
            long v256;
            long v257;
            long v264;
            long v266;
            long v272;
            long v274;
            long v280;
            long v283;
            long v285;
            long v291;
            long v293;
            long v299;
            long v300;
            long v304;
            long v306;
            long v308;
            long v312;
            long v314;
            long v321;
            long v326;
            long v335;
            long v337;
            long v343;
            long v346;
            long v348;
            long v354;
            long v355;
            long v359;
            int v360;
            long v362;
            long v365;
            long v367;
            long v368;
            long v375;
            long v377;
            long v383;
            long v385;
            long v392;
            long v395;
            long v397;
            long v403;
            long v405;
            long v411;
            long v412;
            long v416;
            long v418;
            long v419;
            long v423;
            long v424;
            long v428;
            long v430;
            long v437;
            long v442;
            long v451;
            long v453;
            long v460;
            long v465;
            long v466;
            long v470;
            long v476;
            long v480;
            long v488;
            long v489;
            long v490;
            long v491;
            long v492;
            long v493;
            long v494;
            long v496;
            long v497;
            long v498;

        v491.m512i_i32[0] = 0;
        if (arg0 == 0) {
            // goto LABEL_452;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_453;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // goto LABEL_171;
        }
        v491.m512i_i32[0] = 4;
        if (arg0.length <= 4) {
            // goto LABEL_6;
        }
        v13 = arg0[4] instanceof Integer;
        if (v13 == 0) {
            // goto LABEL_173;
        }
        if (arg0[4] == 0) {
            // goto LABEL_452;
        }
        v490 = arg0[4].intValue();
        v491.m512i_i32[0] = 5;
        if ((v491.m512i_i32[0] >= arg0.length) || (v491.m512i_i32[0] < 0)) {
            // goto LABEL_6;
        }
        v490 = arg0[length];
        if ((v490 instanceof Integer) == 0) {
            // goto LABEL_171;
        }
        if (v490 == 0) {
            // goto LABEL_452;
        }
        v490 = v490.intValue();
        v491.m512i_i32[0] = 1;
        if (arg0 == 0) {
            // goto LABEL_452;
        }
        if ((v491.m512i_i32[0] >= arg0.length) || (v491.m512i_i32[0] < 0)) {
            // goto LABEL_6;
        }
        v490 = arg0[length];
        if ((v490 instanceof OY) == 0) {
            // label LABEL_171:
            // label LABEL_172:
            // goto LABEL_453;
        }
        v491.m512i_i32[0] = 3;
        if (arg0 == 0) {
            // goto LABEL_452;
        }
        if ((v491.m512i_i32[0] >= arg0.length) || (v491.m512i_i32[0] < 0)) {
            // goto LABEL_6;
        }
        v490 = arg0[length];
        v28 = v490 instanceof Long;
        if (v28 == 0) {
            // goto LABEL_173;
        }
        if (v490 == 0) {
            // goto LABEL_452;
        }
        v490 = v490.longValue();
        v491.m512i_i32[0] = 2;
        if (arg0 == 0) {
            // goto LABEL_452;
        }
        if ((v491.m512i_i32[0] >= arg0.length) || (v491.m512i_i32[0] < 0)) {
            // goto LABEL_6;
        }
        v490 = arg0[length];
        v34 = v490 instanceof Integer;
        if (v34 == 0) {
            // label LABEL_173:
            // goto LABEL_172;
        }
        if (v490 == 0) {
            // goto LABEL_452;
        }
        v490 = v490.intValue();
        v497 = v490;
        v39 = Da.a ^ v490;
        v491.m512i_i64[0] = 0xE2DCFE5B477;
        if (((int)(NativeSupport.raw(85458, v488))) == 0) {
            v494 = Object.lookup();
            v181 = new Class[3];
            v184 = env;
            NativeSupport.raw(a1, v181, 0, MethodHandles.Lookup.class);
            v181[1] = String.class;
            v181[2] = MethodType.class;
            v189 = MethodType.methodType();
            v496 = v494.findStatic();
            return false;
            v498 = new Class[2];
            v498[0] = Long.TYPE;
            v498[1] = Long.TYPE;
            v199 = MethodType.methodType();
            v201 = new Object[3];
            v201[0] = v494;
            v201[1] = "\u00e9";
            v201[2] = v199;
            v488 = InternalUtil.invokeMethodHandle();
            v488 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v488);
            v488 = sub_46EF4360ED20(a1, 85458, v207);
        }
        v41 = new Object[2];
        v47 = Long.valueOf();
        v48 = env;
        NativeSupport.raw(a1, v41, 0, v47);
        v49 = Long.valueOf();
        v41[1] = v49;
        v53 = InternalUtil.invokeSpread();
        v491.m512i_i64[0] = arg0[0];
        v491.m512i_i64[1] = v490;
        v491.m512i_i32[4] = v497;
        v491.m512i_i64[3] = v39 ^ 0xE2DCFE5B477;
        v491.m512i_i32[8] = v490;
        v491.m512i_i32[10] = v490;
        v491.m512i_i32[12] = 6;
        v491.m512i_i64[6] = new Object[v491.m512i_u32[12]];
        if (v491.m512i_i64[6] == 0) {
            return false;
        }
        *(v491.m512i_u64[6]) = *(v491.m512i_u64[5]);
        v491.m512i_i64[5] = v491.m512i_i64[7];
        v491.m512i_i64[6] = v491.m512i_i64[7];
        v491.m512i_i64[7] = v491.m512i_i64[6];
        v491.m512i_i64[7] = Integer.valueOf(v491.m512i_u64[7]);
        v492 = 5;
        v491.m512i_i64[7] = v492;
        if (v491.m512i_i64[6] == 0) {
            // goto LABEL_452;
        }
        v491.m512i_i64[6][0] = /*value unresolved*/ null;
        *(v491.m512i_u64[5]) = *(v491.m512i_u64[4]);
        v491.m512i_i64[4] = v491.m512i_i64[6];
        v491.m512i_i64[5] = v491.m512i_i64[6];
        v491.m512i_i64[6] = v491.m512i_i64[5];
        v491.m512i_i64[6] = Integer.valueOf(v491.m512i_u64[6]);
        v491.m512i_i32[14] = 4;
        v491.m512i_i64[6] = v491.m512i_i64[7];
        v491.m512i_i64[7] = v491.m512i_i64[6];
        if (v491.m512i_i64[5] == 0) {
            // goto LABEL_452;
        }
        v491.m512i_i64[5][0] = /*value unresolved*/ null;
        *(v491.m512i_u64[4]) = *(v491.m512i_u64[3]);
        v491.m512i_i64[3] = v491.m512i_i64[5];
        *(v491.m512i_u64[5]) = *(v491.m512i_u64[4]);
        v491.m512i_i64[4] = v491.m512i_i64[6];
        v491.m512i_i64[5] = Long.valueOf(v491.m512i_u64[5]);
        v491.m512i_i32[12] = 3;
        v491.m512i_i64[5] = v491.m512i_i64[6];
        v491.m512i_i64[6] = v491.m512i_i64[5];
        v491.m512i_i64[4][0] = /*value unresolved*/ null;
        *(v491.m512i_u64[3]) = *(v491.m512i_u64[2]);
        v491.m512i_i64[2] = v491.m512i_i64[4];
        v491.m512i_i64[3] = v491.m512i_i64[4];
        v491.m512i_i64[4] = v491.m512i_i64[3];
        v491.m512i_i64[4] = Integer.valueOf(v491.m512i_u64[4]);
        v491.m512i_i32[10] = 2;
        v491.m512i_i64[4] = v491.m512i_i64[5];
        v491.m512i_i64[5] = v491.m512i_i64[4];
        if (v491.m512i_i64[3] == 0) {
            // goto LABEL_452;
        }
        v491.m512i_i64[3][0] = /*value unresolved*/ null;
        *(v491.m512i_u64[2]) = *(v491.m512i_u64[1]);
        v72 = *(v491.m512i_u64[2]);
        v491.m512i_i64[1] = v491.m512i_i64[3];
        v491.m512i_i64[2] = v491.m512i_i64[3];
        v491.m512i_i32[8] = 1;
        v491.m512i_i64[3] = v491.m512i_i64[4];
        v491.m512i_i64[4] = v72;
        if (v491.m512i_i64[1] == 0) {
            // goto LABEL_452;
        }
        *((v72) + 1)[0] = /*value unresolved*/ null;
        *(v491.m512i_u64[1]) = *v491.m512i_i8;
        v73 = *(v491.m512i_u64[1]);
        v491.m512i_i64[0] = v491.m512i_i64[2];
        v491.m512i_i64[1] = v491.m512i_i64[2];
        v491.m512i_i32[6] = 0;
        v491.m512i_i64[2] = v491.m512i_i64[3];
        v491.m512i_i64[3] = v73;
        if (v491.m512i_i64[0] == 0) {
            // goto LABEL_452;
        }
        *((v73) + 1)[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_452;
        }
        v490 = self.J(v491);
        if (self == 0) {
            v76 = env;
            if (NullPointerException.class == 0) {
                v250 = NativeSupport.raw(a1);
                // goto LABEL_238;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
        }
        if (Da.class == 0) {
            // goto LABEL_237;
        }
        if (self.Y == 0) {
            // goto LABEL_237;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_170:
            v178 = NativeSupport.exceptionOccurred();
            // goto LABEL_203;
        }
        v491.m512i_i64[0] = 0xBB496F89214B2C65;
        v491.m512i_i64[1] = v39;
        if (((int)(NativeSupport.raw(85461, v488))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_170;
            }
            if (lookup == 0) {
                // goto LABEL_170;
            }
            v79 = Object.lookup();
            // goto LABEL_170;
            v81 = env;
            if (Class.class == 0) {
                // goto LABEL_200;
            }
            v82 = NativeSupport.raw(a1, 3, Class.class, 0);
            v81 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v82, 0, MethodHandles.Lookup.class);
            v81 = env;
            if (String.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v82, 1, String.class);
            v81 = env;
            if (MethodType.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v82, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_170;
            }
            v89 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            // goto LABEL_170;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_170;
            }
            v91 = env;
            if (self.findStatic == 0) {
                // goto LABEL_202;
            }
            v476 = NativeSupport.raw(a1, aBxes);
            v493 = v79.findStatic();
            // goto LABEL_170;
            v81 = env;
            if (Class.class == 0) {
                // goto LABEL_200;
            }
            v95 = NativeSupport.raw(a1, 2, Class.class, 0, v476, v89, MethodHandles.Lookup.class, v488);
            if (Long.class == 0) {
                // goto LABEL_170;
            }
            v99 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_201;
            }
            v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v95[0] = v101;
            v95[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_170;
            }
            v104 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            v81 = env;
            if (Object.class == 0) {
                // goto LABEL_200;
            }
            v106 = NativeSupport.raw(a1, 3, Object.class, 0, v95);
            v106[0] = v79;
            v106[1] = "\u00ba";
            v106[2] = v104;
            if (InternalUtil.class == 0) {
                // goto LABEL_170;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_170;
            }
            v488 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_170;
            }
            v488 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            v112 = NewGlobalRef(v488);
            v488 = sub_46EF4360ED20(a1, 85461, v112);
        }
        v114 = env;
        if (Object.class == 0) {
            // label LABEL_236:
            v250 = NativeSupport.raw(a1);
            // goto LABEL_238;
        }
        v115 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_237;
        }
        if (Long.class == 0) {
            // goto LABEL_237;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_237;
        }
        v121 = Long.valueOf();
        v115[0] = v121;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v122 = Long.valueOf();
        v115[1] = v122;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_237;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_237;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_237;
        }
        v126 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v491.m512i_i64[0] = v126;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v491.m512i_i64[1] = 0xBB56EB4FC61D99EC;
        v491.m512i_i64[2] = v39;
        if (((int)(NativeSupport.raw(85463, v488))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_170;
            }
            if (lookup == 0) {
                // goto LABEL_170;
            }
            v128 = Object.lookup();
            // goto LABEL_170;
            v81 = env;
            if (Class.class == 0) {
                // goto LABEL_200;
            }
            v130 = NativeSupport.raw(a1, 3, Class.class, 0);
            v81 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
            v81 = env;
            if (String.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v130, 1, String.class);
            v81 = env;
            if (MethodType.class == 0) {
                // goto LABEL_200;
            }
            NativeSupport.raw(a1, v130, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_170;
            }
            v137 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            // goto LABEL_170;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_170;
            }
            v91 = env;
            NativeSupport.raw(a1, aBxes);
            v493 = v128.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (Boolean.class == 0) {
                // goto LABEL_170;
            }
            v99 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v81 = env;
            v145 = NativeSupport.raw(a1, 5, Class.class, 0);
            v81 = env;
            NativeSupport.raw(a1, v145, 0, Object.class);
            v145[1] = Object.class;
            v145[2] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_170;
            }
            v99 = env;
            v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v145[3] = v152;
            v145[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_170;
            }
            v155 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            v81 = env;
            v157 = NativeSupport.raw(a1, 3, Object.class, 0, v145, v137);
            v157[0] = v128;
            v157[1] = "\u00a2";
            v157[2] = v155;
            if (InternalUtil.class == 0) {
                // goto LABEL_170;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_170;
            }
            v488 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_170;
            }
            v488 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
            v163 = NewGlobalRef(v488);
            v488 = sub_46EF4360ED20(a1, 85463, v163);
            // goto LABEL_157;
            // goto LABEL_200;
            // goto LABEL_201;
            // label LABEL_200:
            v178 = NativeSupport.raw(a1);
            // goto LABEL_203;
            // label LABEL_201:
            v178 = NativeSupport.raw(a1);
            // goto LABEL_203;
            // label LABEL_202:
            v178 = NativeSupport.raw(a1);
            // label LABEL_203:
            v210 = env;
            if ((NativeSupport.raw(a1, v178, Pl.class)) != 0) {
                // goto LABEL_205;
            }
            // label LABEL_457:
            Throw(v178);
            return false;
            // goto LABEL_456;
        }
        // label LABEL_157:
        v114 = env;
        if (Object.class == 0) {
            // goto LABEL_236;
        }
        v165 = NativeSupport.raw(a1, 5, Object.class, 0, v115);
        v165[0] = self.Y;
        v165[1] = v490;
        v165[2] = v491.m512i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_237;
        }
        if (Long.class == 0) {
            // goto LABEL_237;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_237;
        }
        v171 = Long.valueOf();
        v165[3] = v171;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v172 = Long.valueOf();
        v165[4] = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_237;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_237;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_237;
        }
        v176 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        // label LABEL_237:
        v250 = NativeSupport.exceptionOccurred();
        // label LABEL_238:
        v252 = env;
        if ((NativeSupport.raw(a1, v250, Pl.class)) == 0) {
            // goto LABEL_468;
        }
        // label LABEL_205:
        v491.m512i_i64[0] = v39;
        if (((int)(NativeSupport.raw(85468, v488))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_400;
            }
            if (lookup == 0) {
                // goto LABEL_400;
            }
            v212 = Object.lookup();
            // goto LABEL_400;
            v214 = env;
            if (Class.class == 0) {
                // goto LABEL_397;
            }
            v215 = NativeSupport.raw(a1, 3, Class.class, 0);
            v214 = env;
            // label LABEL_397:
            v308 = NativeSupport.raw(a1);
            // goto LABEL_464;
            NativeSupport.raw(a1, v215, 2, v218);
            if (methodType == 0) {
                // goto LABEL_400;
            }
            v222 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            // goto LABEL_400;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_400;
            }
            v224 = env;
            if (self.findStatic == 0) {
                v308 = NativeSupport.raw(a1);
                // goto LABEL_464;
            }
            v480 = NativeSupport.raw(a1, aBxes);
            v212.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (Pl.class == 0) {
                v208 = NativeSupport.exceptionOccurred();
                // label LABEL_468:
                v419 = env;
                // goto LABEL_469;
            }
            v230 = env;
            if (Class.class == 0) {
                // goto LABEL_234;
            }
            v231 = NativeSupport.raw(a1, 3, Class.class, 0, v480, v222, MethodHandles.Lookup.class);
            v230 = env;
            if (Object.class == 0) {
                // goto LABEL_234;
            }
            NativeSupport.raw(a1, v231, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_233;
            }
            v236 = env;
            if (Long.TYPE == 0) {
                v249 = NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v231[1] = v238;
            v231[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_233;
            }
            v241 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_233;
            }
            v230 = env;
            if (Object.class == 0) {
                // label LABEL_234:
                v249 = NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            v243 = NativeSupport.raw(a1, 3, Object.class, 0, v231);
            v243[0] = v212;
            v243[1] = "\u00e9";
            v243[2] = v241;
            // label LABEL_233:
            v249 = NativeSupport.exceptionOccurred();
            // label LABEL_294:
            if ((v249 instanceof Pl) == 0) {
                v419 = env;
                // label LABEL_469:
                NativeSupport.raw(a1, v249);
                return false;
            }
            // label LABEL_296:
            v491.m512i_i64[0] = v39;
            if (((int)(NativeSupport.raw(85472, v488))) == 0) {
                v312 = Object.lookup();
                return false;
                v314 = new Class[3];
                v314[0] = MethodHandles.Lookup.class;
                v314[1] = String.class;
                v314[2] = MethodType.class;
                v321 = MethodType.methodType();
                return false;
                v312.findStatic();
                return false;
                v326 = new Class[3];
                v326[0] = Object.class;
                v326[1] = Long.TYPE;
                v326[2] = Long.TYPE;
                v335 = MethodType.methodType();
                v337 = new Object[3];
                v337[0] = v312;
                v337[1] = "\u00e9";
                v337[2] = v335;
                v488 = InternalUtil.invokeMethodHandle();
                v488 = InternalUtil.spreadOf();
                v343 = NewGlobalRef(v488);
                // label LABEL_440:
                v488 = sub_46EF4360ED20(a1, 85472, v343);
                // goto LABEL_441;
            }
            // goto LABEL_441;
            v346 = NewGlobalRef(v488);
            v488 = sub_46EF4360ED20(a1, 85468, v346);
        }
        v214 = env;
        v348 = NativeSupport.raw(a1, 3, Object.class, 0);
        v348[0] = v249;
        v354 = Long.valueOf();
        v348[1] = v354;
        v355 = Long.valueOf();
        v348[2] = v355;
        v359 = InternalUtil.invokeSpread();
        if (v359 != 0) {
            Throw();
        } else {
            v423 = env;
            if (NullPointerException.class == 0) {
                v308 = NativeSupport.raw(a1);
                // label LABEL_464:
                v252 = env;
                if ((NativeSupport.raw(a1, v308, Pl.class)) == 0) {
                    // goto LABEL_468;
                }
                // label LABEL_290:
                // goto LABEL_296;
                // goto LABEL_467;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_400:
        v308 = NativeSupport.exceptionOccurred();
        // goto LABEL_464;
        // goto LABEL_397;
        // goto LABEL_467;
        v489 = (int)(v176.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (v53 != 0) {
            // goto LABEL_341;
        }
        if (((int)v489) == 0) {
            return false;
        }
        v491.m512i_i64[0] = v39;
        if (((int)(NativeSupport.raw(85469, v488))) != 0) {
            // goto LABEL_273;
        }
        if (Object.class == 0) {
            // goto LABEL_286;
        }
        if (lookup == 0) {
            // goto LABEL_286;
        }
        v254 = Object.lookup();
        // goto LABEL_286;
        v256 = env;
        if (Class.class == 0) {
            // goto LABEL_287;
        }
        v257 = NativeSupport.raw(a1, 3, Class.class, 0);
        v256 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, v257, 0, MethodHandles.Lookup.class);
        v256 = env;
        if (String.class == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, v257, 1, String.class);
        v256 = env;
        if (MethodType.class == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, v257, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_286;
        }
        v264 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        // goto LABEL_286;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_286;
        }
        v266 = env;
        if (self.findStatic == 0) {
            v306 = NativeSupport.raw(a1);
            // goto LABEL_288;
        }
        NativeSupport.raw(a1, aBxes);
        v493 = v254.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        if (Boolean.class == 0) {
            // goto LABEL_286;
        }
        v272 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_340;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v256 = env;
        if (Class.class == 0) {
            // goto LABEL_287;
        }
        v274 = NativeSupport.raw(a1, 3, Class.class, 0);
        v256 = env;
        if (Object.class == 0) {
            // goto LABEL_287;
        }
        NativeSupport.raw(a1, v274, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_286:
            v306 = NativeSupport.exceptionOccurred();
            // goto LABEL_288;
        }
        v272 = env;
        if (Long.TYPE == 0) {
            // label LABEL_340:
            v306 = NativeSupport.raw(a1);
            // label LABEL_288:
            v210 = env;
            if ((NativeSupport.raw(a1, v306, Pl.class)) != 0) {
                // goto LABEL_290;
            }
            // goto LABEL_457;
            // label LABEL_456:
            NativeSupport.raw(a1);
            // goto LABEL_457;
        }
        v280 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v274[1] = v280;
        v274[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_286;
        }
        v283 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        v256 = env;
        if (Object.class == 0) {
            // goto LABEL_287;
        }
        v285 = NativeSupport.raw(a1, 3, Object.class, 0, v274, v264);
        v285[0] = v254;
        v285[1] = "\u00e9";
        v285[2] = v283;
        if (InternalUtil.class == 0) {
            // goto LABEL_286;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_286;
        }
        v488 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_286;
        }
        v488 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        v291 = NewGlobalRef(v488);
        v488 = sub_46EF4360ED20(a1, 85469, v291);
        // label LABEL_273:
        v256 = env;
        if (Object.class == 0) {
            // label LABEL_287:
            v306 = NativeSupport.raw(a1);
            // goto LABEL_288;
        }
        v293 = NativeSupport.raw(a1, 3, Object.class, 0);
        v293[0] = v490;
        if (Long.class == 0) {
            // goto LABEL_286;
        }
        if (Long.class == 0) {
            // goto LABEL_286;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_286;
        }
        v299 = Long.valueOf();
        v293[1] = v299;
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        v300 = Long.valueOf();
        v293[2] = v300;
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_286;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_286;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_286;
        }
        v304 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        if (Boolean.class == 0) {
            // goto LABEL_286;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_286;
        }
        v489 = (int)(v304.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        // label LABEL_341:
        v491.m512i_i64[0] = v39;
        v491.m512i_i64[1] = 1;
        if (v39 < 2) {
            v360 = -(v39 != 1);
        }
        v491.m512i_i32[0] = v360;
        if (((v39 < 2) || (v53 != 0)) || (((int)v489) != 0)) {
            return false;
        }
        if (self == 0) {
            v362 = env;
            if (NullPointerException.class == 0) {
                v424 = NativeSupport.raw(a1);
                // goto LABEL_403;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_395;
            }
        }
        if (Da.class == 0) {
            v424 = NativeSupport.exceptionOccurred();
            // label LABEL_403:
            v252 = env;
            if ((NativeSupport.raw(a1, v424, Pl.class)) == 0) {
                // goto LABEL_468;
            }
            // goto LABEL_411;
            // label LABEL_467:
            NativeSupport.raw(a1);
            // goto LABEL_468;
        }
        v491.m512i_i64[0] = 0xBB568C8BC3FEE7C9;
        v491.m512i_i64[1] = v39;
        if (((int)(NativeSupport.raw(85478, v488))) != 0) {
            // goto LABEL_382;
        }
        v365 = Object.lookup();
        v367 = env;
        if (Class.class == 0) {
            // goto LABEL_408;
        }
        v368 = NativeSupport.raw(a1, 3, Class.class, 0);
        v367 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_408;
        }
        NativeSupport.raw(a1, v368, 0, MethodHandles.Lookup.class);
        v367 = env;
        if (String.class == 0) {
            // goto LABEL_408;
        }
        NativeSupport.raw(a1, v368, 1, String.class);
        v367 = env;
        if (MethodType.class == 0) {
            // goto LABEL_408;
        }
        NativeSupport.raw(a1, v368, 2, MethodType.class);
        v375 = MethodType.methodType();
        v377 = env;
        if (self.findStatic == 0) {
            v418 = NativeSupport.raw(a1);
            // goto LABEL_409;
        }
        NativeSupport.raw(a1, aBxes);
        v365.findStatic();
        v383 = env;
        if (Float.TYPE == 0) {
            // goto LABEL_407;
        }
        NativeSupport.raw(a1, Float.class, Float.TYPE);
        v367 = env;
        if (Class.class == 0) {
            // goto LABEL_408;
        }
        v385 = NativeSupport.raw(a1, 4, Class.class, 0);
        v367 = env;
        if (Object.class == 0) {
            // goto LABEL_408;
        }
        NativeSupport.raw(a1, v385, 0, Object.class);
        v385[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_395;
        }
        v383 = env;
        if (Long.TYPE == 0) {
            // label LABEL_407:
            v418 = NativeSupport.raw(a1);
            // goto LABEL_409;
        }
        v392 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v385[2] = v392;
        v385[3] = Long.TYPE;
        v395 = MethodType.methodType();
        v367 = env;
        if (Object.class == 0) {
            // goto LABEL_408;
        }
        v397 = NativeSupport.raw(a1, 3, Object.class, 0, v385, v375);
        v397[0] = v365;
        v397[1] = "\u00a2";
        v397[2] = v395;
        v488 = InternalUtil.invokeMethodHandle();
        v488 = InternalUtil.spreadOf();
        v403 = NewGlobalRef(v488);
        v488 = sub_46EF4360ED20(a1, 85478, v403);
        // label LABEL_382:
        v367 = env;
        v405 = NativeSupport.raw(a1, 4, Object.class, 0);
        v405[0] = self.Y;
        v405[1] = v490;
        v411 = Long.valueOf();
        v405[2] = v411;
        v412 = Long.valueOf();
        v405[3] = v412;
        v416 = InternalUtil.invokeSpread();
        v489 = v416.floatValue();
        if ((v489 > 0.19999999999999996) || (, v489 >= 0.19999999999999996)) {
        }
        v489 = 1;
        return false;
        // goto LABEL_395;
        // label LABEL_408:
        v418 = NativeSupport.raw(a1);
        // goto LABEL_409;
        // label LABEL_395:
        v418 = NativeSupport.exceptionOccurred();
        // label LABEL_409:
        v210 = env;
        if (Pl.class == 0) {
            // goto LABEL_456;
        }
        if ((NativeSupport.raw(a1, v418, Pl.class)) == 0) {
            // goto LABEL_457;
        }
        // label LABEL_411:
        v491.m512i_i64[0] = v39;
        if (((int)(NativeSupport.raw(85481, v488))) == 0) {
            v428 = Object.lookup();
            return false;
            v430 = new Class[3];
            v430[0] = MethodHandles.Lookup.class;
            v430[1] = String.class;
            v430[2] = MethodType.class;
            v437 = MethodType.methodType();
            return false;
            v428.findStatic();
            return false;
            v442 = new Class[3];
            v442[0] = Object.class;
            v442[1] = Long.TYPE;
            v442[2] = Long.TYPE;
            v451 = MethodType.methodType();
            v453 = new Object[3];
            v453[0] = v428;
            v453[1] = "\u00e9";
            v453[2] = v451;
            v488 = InternalUtil.invokeMethodHandle();
            v488 = InternalUtil.spreadOf();
            v343 = NewGlobalRef(v488);
            // goto LABEL_440;
        }
        // label LABEL_441:
        v460 = new Object[3];
        v460[0] = v418;
        v465 = Long.valueOf();
        v460[1] = v465;
        v466 = Long.valueOf();
        v460[2] = v466;
        v470 = InternalUtil.invokeSpread();
        if (v470 != 0) {
            v419 = env;
            // goto LABEL_469;
        }
        // goto LABEL_452;
    }

    // native EA: 0x46ef37f02600  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean x(Object[] arg0) {
            byte v14;
            byte v25;
            byte v31;
            long v36;
            long v38;
            long v44;
            long v45;
            long v46;
            long v49;
            long v52;
            long v57;
            long v67;
            long v69;
            long v75;
            long v79;
            long v84;
            long v89;
            long v91;
            long v92;
            long v97;
            long v98;
            long v102;
            long v106;
            long v108;
            long v115;
            long v120;
            long v130;
            long v132;
            long v138;
            long v140;
            long v145;
            long v146;
            long v150;
            long v152;
            long v155;
            long v157;
            long v158;
            long v165;
            long v167;
            long v171;
            long v178;
            long v181;
            long v183;
            long v189;
            long v191;
            long v197;
            long v198;
            long v202;
            long v204;
            long v206;
            long v209;
            long v213;
            long v221;
            long v227;
            long v230;
            long v232;
            long v238;
            long v240;
            long v246;
            long v247;
            long v251;
            long v253;
            long v257;
            long v258;
            long v259;
            long v261;
            long v263;
            long v268;
            long v269;
            long v273;
            long v277;
            long v279;
            long v286;
            long v291;
            long v300;
            long v302;
            long v308;
            long v310;
            long v312;
            long v318;
            long v323;
            long v340;
            long v342;
            long v348;
            long v351;
            long v353;
            long v354;
            long v357;
            long v361;
            long v363;
            long v369;
            long v370;
            long v375;
            long v377;
            long v380;
            long v382;
            long v388;
            long v390;
            long v392;
            long v393;
            long v400;
            long v402;
            long v408;
            long v410;
            long v416;
            long v419;
            long v421;
            long v427;
            long v429;
            long v435;
            long v436;
            long v440;
            long v442;
            long v443;
            long v447;
            long v449;
            long v450;
            long v453;
            long v457;
            long v459;
            long v465;
            long v466;
            long v471;
            long v473;
            long v476;
            long v478;
            long v484;
            long v485;
            long v487;
            long v493;
            long v494;
            long v498;
            long v500;
            long v502;
            long v504;
            long v506;
            long v508;
            long v514;
            long v515;
            long v519;
            long v521;
            long v523;
            long v527;
            long v529;
            long v536;
            long v541;
            long v550;
            long v552;
            long v558;
            long v560;
            long v565;
            long v566;
            long v570;
            long v577;
            long v581;
            long v583;
            long v589;
            long v590;
            long v591;
            long v592;
            long v593;
            long v597;
            long v598;
            long v599;
            long v600;

        v592 = 2;
        if (arg0 == 0) {
            // goto LABEL_538;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_539;
        }
        if ((arg0[2] instanceof OY) == 0) {
            // goto LABEL_50;
        }
        v592 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof bf) == 0) {
            // goto LABEL_50;
        }
        v592 = 4;
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        v14 = arg0[4] instanceof Integer;
        if (v14 == 0) {
            // goto LABEL_52;
        }
        if (arg0[4] == 0) {
            // goto LABEL_538;
        }
        v591 = arg0[4].intValue();
        v592 = 5;
        if ((((int)v592) >= arg0.length) || (((int)v592) < 0)) {
            // goto LABEL_3;
        }
        v591 = arg0[v592];
        if ((v591 instanceof Integer) == 0) {
            // label LABEL_50:
            // label LABEL_51:
            // goto LABEL_539;
        }
        if (v591 == 0) {
            // goto LABEL_538;
        }
        v591 = v591.intValue();
        v592 = 1;
        if (arg0 == 0) {
            // goto LABEL_538;
        }
        if ((((int)v592) >= arg0.length) || (((int)v592) < 0)) {
            // goto LABEL_3;
        }
        v591 = arg0[v592];
        v25 = v591 instanceof Long;
        if (v25 == 0) {
            // goto LABEL_52;
        }
        if (v591 == 0) {
            // goto LABEL_538;
        }
        v591 = v591.longValue();
        v592 = 3;
        if (arg0 == 0) {
            // goto LABEL_538;
        }
        if ((((int)v592) >= arg0.length) || (((int)v592) < 0)) {
            // goto LABEL_3;
        }
        v591 = arg0[v592];
        v31 = v591 instanceof Integer;
        if (v31 == 0) {
            // label LABEL_52:
            // goto LABEL_51;
        }
        if (v591 == 0) {
            // goto LABEL_538;
        }
        v591 = v591.intValue();
        v597 = v591;
        v36 = Da.a ^ v591;
        if (((int)(NativeSupport.raw(85471, v589))) == 0) {
            v599 = Object.lookup();
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v598 = v599.findStatic();
            return false;
            v600 = new Class[2];
            v600[0] = Long.TYPE;
            v600[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v599;
            v69[1] = "\u00e9";
            v69[2] = v67;
            v589 = InternalUtil.invokeMethodHandle();
            v589 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v589);
            v589 = sub_46EF4360ED20(a1, 85471, v75);
        }
        v38 = new Object[2];
        v44 = Long.valueOf();
        v45 = env;
        NativeSupport.raw(a1, v38, 0, v44);
        v46 = Long.valueOf();
        v38[1] = v46;
        v79 = InternalUtil.invokeSpread();
        if ((v79 | arg0[2]) == 0) {
            // label LABEL_84:
            if (self == 0) {
            }
            v591 = v597;
            v592 = v591;
            v593 = v591;
            if (((int)(NativeSupport.raw(85476, v589))) == 0) {
                v310 = Object.lookup();
                return false;
                v312 = new Class[3];
                v312[0] = MethodHandles.Lookup.class;
                v312[1] = String.class;
                v312[2] = MethodType.class;
                v318 = MethodType.methodType();
                return false;
                v597 = v310.findStatic();
                return false;
                v323 = new Class[6];
                v323[0] = Object.class;
                v323[1] = Integer.TYPE;
                v323[2] = Integer.TYPE;
                v323[3] = Integer.TYPE;
                v323[4] = Long.TYPE;
                v323[5] = Long.TYPE;
                v340 = MethodType.methodType();
                v342 = new Object[3];
                v342[0] = v310;
                v342[1] = "\u00a2";
                v342[2] = v340;
                v589 = InternalUtil.invokeMethodHandle();
                v589 = InternalUtil.spreadOf();
                v348 = NewGlobalRef(v589);
                v589 = sub_46EF4360ED20(a1, 85476, v348);
            }
            v84 = new Object[6];
            v84[0] = self.S;
            v89 = Integer.valueOf();
            v84[1] = v89;
            v91 = Integer.valueOf();
            v84[2] = v91;
            v92 = Integer.valueOf();
            v84[3] = v92;
            v97 = Long.valueOf();
            v84[4] = v97;
            v98 = Long.valueOf();
            v84[5] = v98;
            v102 = InternalUtil.invokeSpread();
            if (self == 0) {
            }
            if (((int)(NativeSupport.raw(85479, v589))) == 0) {
                v106 = Object.lookup();
                return false;
                v108 = new Class[3];
                v108[0] = MethodHandles.Lookup.class;
                v108[1] = String.class;
                v108[2] = MethodType.class;
                v115 = MethodType.methodType();
                return false;
                v597 = v106.findStatic();
                return false;
                v120 = new Class[4];
                v120[0] = Object.class;
                v120[1] = Object.class;
                v120[2] = Long.TYPE;
                v120[3] = Long.TYPE;
                v130 = MethodType.methodType();
                v132 = new Object[3];
                v132[0] = v106;
                v132[1] = "\u00a2";
                v132[2] = v130;
                v589 = InternalUtil.invokeMethodHandle();
                v589 = InternalUtil.spreadOf();
                v138 = NewGlobalRef(v589);
                v589 = sub_46EF4360ED20(a1, 85479, v138);
            }
            v140 = new Object[4];
            v140[0] = arg0[0];
            v140[1] = self.S;
            v145 = Long.valueOf();
            v140[2] = v145;
            v146 = Long.valueOf();
            v140[3] = v146;
            v150 = InternalUtil.invokeSpread();
            if (self == 0) {
                v152 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_325;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
            }
            if (Da.class == 0) {
                // goto LABEL_235;
            }
            if (self.S == 0) {
                // goto LABEL_235;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (((int)(NativeSupport.raw(85480, v589))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_235;
                }
                if (lookup == 0) {
                    // goto LABEL_235;
                }
                v155 = Object.lookup();
                // goto LABEL_235;
                v157 = env;
                if (Class.class == 0) {
                    // goto LABEL_324;
                }
                v158 = NativeSupport.raw(a1, 3, Class.class, 0);
                v157 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
                v157 = env;
                if (String.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v158, 1, String.class);
                v157 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v158, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_235;
                }
                v165 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                // goto LABEL_235;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_235;
                }
                v167 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_326;
                }
                v577 = NativeSupport.raw(a1, aBxes);
                v155.findStatic();
                // goto LABEL_235;
                v157 = env;
                if (Class.class == 0) {
                    // goto LABEL_324;
                }
                v171 = NativeSupport.raw(a1, 5, Class.class, 0, v577, v165, MethodHandles.Lookup.class);
                v157 = env;
                if (Object.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v171, 0, Object.class);
                v171[1] = Object.class;
                v171[2] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_235;
                }
                v152 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_325:
                    v253 = NativeSupport.raw(a1);
                    // goto LABEL_327;
                }
                v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v171[3] = v178;
                v171[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_235;
                }
                v181 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                v157 = env;
                if (Object.class == 0) {
                    // goto LABEL_324;
                }
                v183 = NativeSupport.raw(a1, 3, Object.class, 0, v171);
                v183[0] = v155;
                v183[1] = "\u00a2";
                v183[2] = v181;
                if (InternalUtil.class == 0) {
                    // goto LABEL_235;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_235;
                }
                v589 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_235;
                }
                v589 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                v189 = NewGlobalRef(v589);
                v589 = sub_46EF4360ED20(a1, 85480, v189);
            }
            v157 = env;
            if (Object.class == 0) {
                // goto LABEL_324;
            }
            v191 = NativeSupport.raw(a1, 5, Object.class, 0);
            v191[0] = v150;
            v191[1] = arg0[0];
            v191[2] = self.S;
            if (Long.class == 0) {
                // goto LABEL_235;
            }
            if (Long.class == 0) {
                // goto LABEL_235;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_235;
            }
            v197 = Long.valueOf();
            v191[3] = v197;
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            v198 = Long.valueOf();
            v191[4] = v198;
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_235;
            }
            v202 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (((int)(NativeSupport.raw(85482, v589))) != 0) {
                // goto LABEL_222;
            }
            if (Object.class == 0) {
                // goto LABEL_235;
            }
            if (lookup == 0) {
                // goto LABEL_235;
            }
            v204 = Object.lookup();
            // goto LABEL_235;
            v157 = env;
            if (Class.class == 0) {
                // goto LABEL_324;
            }
            v206 = NativeSupport.raw(a1, 3, Class.class, 0);
            v157 = env;
            // label LABEL_324:
            v253 = NativeSupport.raw(a1);
            // goto LABEL_327;
            NativeSupport.raw(a1, v206, 2, v209);
            if (methodType == 0) {
                // goto LABEL_235;
            }
            v213 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            // goto LABEL_235;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_235;
            }
            v167 = env;
            NativeSupport.raw(a1, aBxes);
            v204.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (Boolean.class == 0) {
                // goto LABEL_235;
            }
            v152 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v157 = env;
            if (Class.class == 0) {
                // goto LABEL_324;
            }
            v221 = NativeSupport.raw(a1, 3, Class.class, 0);
            v157 = env;
            if (Object.class == 0) {
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, v221, 0, Object.class);
            v152 = env;
            v227 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v221[1] = v227;
            v221[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_235;
            }
            v230 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            v157 = env;
            v232 = NativeSupport.raw(a1, 3, Object.class, 0, v221, v213);
            v232[0] = v204;
            v232[1] = "\u00a2";
            v232[2] = v230;
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_235;
            }
            v589 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_235;
            }
            v589 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            v238 = NewGlobalRef(v589);
            v589 = sub_46EF4360ED20(a1, 85482, v238);
            // label LABEL_222:
            v157 = env;
            v240 = NativeSupport.raw(a1, 3, Object.class, 0, v191);
            v240[0] = v202;
            if (Long.class == 0) {
                // goto LABEL_235;
            }
            if (Long.class == 0) {
                // goto LABEL_235;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_235;
            }
            v246 = Long.valueOf();
            v240[1] = v246;
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            v247 = Long.valueOf();
            v240[2] = v247;
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_235;
            }
            v251 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (Boolean.class == 0) {
                // goto LABEL_235;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_235;
            }
            v590 = (int)(v251.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (((int)v590) != 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(85486, v589))) != 0) {
                // label LABEL_390:
                v392 = env;
                v429 = NativeSupport.raw(a1, 3, Object.class, 0);
                v429[0] = v150;
                v435 = Long.valueOf();
                v429[1] = v435;
                v436 = Long.valueOf();
                v429[2] = v436;
                v440 = InternalUtil.invokeSpread();
                v590 = (int)(v440.booleanValue());
                return false;
                // goto LABEL_403;
                // label LABEL_453:
                v442 = NativeSupport.raw(a1);
                // goto LABEL_454;
            }
            v390 = Object.lookup();
            v392 = env;
            if (Class.class == 0) {
                // goto LABEL_453;
            }
            v393 = NativeSupport.raw(a1, 3, Class.class, 0);
            v392 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_453;
            }
            NativeSupport.raw(a1, v393, 0, MethodHandles.Lookup.class);
            v392 = env;
            if (String.class == 0) {
                // goto LABEL_453;
            }
            NativeSupport.raw(a1, v393, 1, String.class);
            v392 = env;
            if (MethodType.class == 0) {
                // goto LABEL_453;
            }
            NativeSupport.raw(a1, v393, 2, MethodType.class);
            v400 = MethodType.methodType();
            v402 = env;
            if (self.findStatic == 0) {
                v442 = NativeSupport.raw(a1);
                // goto LABEL_454;
            }
            NativeSupport.raw(a1, aBxes);
            v390.findStatic();
            v408 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v392 = env;
            if (Class.class == 0) {
                // goto LABEL_453;
            }
            v410 = NativeSupport.raw(a1, 3, Class.class, 0);
            v392 = env;
            if (Object.class == 0) {
                // goto LABEL_453;
            }
            NativeSupport.raw(a1, v410, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_403;
            }
            v408 = env;
            if (Long.TYPE == 0) {
                // label LABEL_452:
                v442 = NativeSupport.raw(a1);
                // goto LABEL_454;
            }
            v416 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v410[1] = v416;
            v410[2] = Long.TYPE;
            v419 = MethodType.methodType();
            v392 = env;
            if (Object.class == 0) {
                // goto LABEL_453;
            }
            v421 = NativeSupport.raw(a1, 3, Object.class, 0, v410, v400);
            v421[0] = v390;
            v421[1] = "\u00e9";
            v421[2] = v419;
            v589 = InternalUtil.invokeMethodHandle();
            v589 = InternalUtil.spreadOf();
            v427 = NewGlobalRef(v589);
            v589 = sub_46EF4360ED20(a1, 85486, v427);
            // goto LABEL_390;
            // label LABEL_403:
            v442 = NativeSupport.exceptionOccurred();
            // label LABEL_454:
            v500 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_485;
            }
            if ((NativeSupport.raw(a1, v442, Pl.class)) == 0) {
                if ((v442 instanceof Pl) != 0) {
                    // label LABEL_497:
                    // goto LABEL_498;
                }
                // label LABEL_543:
                v504 = env;
                // goto LABEL_544;
            }
            // goto LABEL_493;
            // goto LABEL_324;
            // goto LABEL_324;
            // goto LABEL_325;
            // label LABEL_235:
            v253 = NativeSupport.exceptionOccurred();
            // goto LABEL_327;
            // goto LABEL_325;
            // label LABEL_326:
            v253 = NativeSupport.raw(a1);
            // label LABEL_327:
            v261 = env;
            if (Pl.class == 0) {
                // goto LABEL_542;
            }
            if ((NativeSupport.raw(a1, v253, Pl.class)) == 0) {
                // goto LABEL_543;
            }
            if (((int)(NativeSupport.raw(85484, v589))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_483;
                }
                if (lookup == 0) {
                    // goto LABEL_483;
                }
                v351 = Object.lookup();
                // goto LABEL_483;
                v353 = env;
                if (Class.class == 0) {
                    // goto LABEL_480;
                }
                v354 = NativeSupport.raw(a1, 3, Class.class, 0);
                v353 = env;
                // label LABEL_480:
                v443 = NativeSupport.raw(a1);
                // goto LABEL_491;
                NativeSupport.raw(a1, v354, 2, v357);
                if (methodType == 0) {
                    // goto LABEL_483;
                }
                v361 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_483;
                }
                // goto LABEL_483;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_483;
                }
                v363 = env;
                if (self.findStatic == 0) {
                    v443 = NativeSupport.raw(a1);
                    // label LABEL_491:
                    v261 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_542;
                    }
                    if ((NativeSupport.raw(a1, v443, Pl.class)) == 0) {
                        // goto LABEL_543;
                    }
                    // label LABEL_493:
                    // goto LABEL_408;
                }
                v581 = NativeSupport.raw(a1, aBxes);
                v351.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_483:
                    v443 = NativeSupport.exceptionOccurred();
                    // goto LABEL_491;
                }
                if (Pl.class == 0) {
                    // label LABEL_460:
                    v259 = NativeSupport.exceptionOccurred();
                    // label LABEL_485:
                    // goto LABEL_543;
                }
                v369 = env;
                if (Class.class == 0) {
                    // goto LABEL_358;
                }
                v370 = NativeSupport.raw(a1, 3, Class.class, 0, v581, v361, MethodHandles.Lookup.class);
                v369 = env;
                if (Object.class == 0) {
                    // goto LABEL_358;
                }
                NativeSupport.raw(a1, v370, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_357;
                }
                v375 = env;
                if (Long.TYPE == 0) {
                    v388 = NativeSupport.raw(a1);
                    // goto LABEL_406;
                }
                v377 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v370[1] = v377;
                v370[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_357;
                }
                v380 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_357;
                }
                v369 = env;
                if (Object.class == 0) {
                    // label LABEL_358:
                    v388 = NativeSupport.raw(a1);
                    // goto LABEL_406;
                }
                v382 = NativeSupport.raw(a1, 3, Object.class, 0, v370);
                v382[0] = v351;
                v382[1] = "\u00e9";
                v382[2] = v380;
                // label LABEL_357:
                v388 = NativeSupport.exceptionOccurred();
                // label LABEL_406:
                if ((v388 instanceof Pl) == 0) {
                    // goto LABEL_465;
                }
                // label LABEL_408:
                if (((int)(NativeSupport.raw(85488, v589))) != 0) {
                    // goto LABEL_467;
                }
                if (Object.class == 0) {
                    // goto LABEL_489;
                }
                if (lookup == 0) {
                    // goto LABEL_489;
                }
                v447 = Object.lookup();
                // goto LABEL_489;
                v449 = env;
                if (Class.class == 0) {
                    // goto LABEL_486;
                }
                v450 = NativeSupport.raw(a1, 3, Class.class, 0);
                v449 = env;
                // label LABEL_486:
                v502 = NativeSupport.raw(a1);
                // goto LABEL_495;
                NativeSupport.raw(a1, v450, 2, v453);
                if (methodType == 0) {
                    // goto LABEL_489;
                }
                v457 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                // goto LABEL_489;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_489;
                }
                v459 = env;
                if (self.findStatic == 0) {
                    v502 = NativeSupport.raw(a1);
                    // goto LABEL_495;
                }
                v583 = NativeSupport.raw(a1, aBxes);
                v447.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_489;
                }
                v465 = env;
                v466 = NativeSupport.raw(a1, 3, Class.class, 0, v583, v457, MethodHandles.Lookup.class);
                v465 = env;
                NativeSupport.raw(a1, v466, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_436:
                    v484 = NativeSupport.exceptionOccurred();
                    // goto LABEL_463;
                }
                v471 = env;
                if (Long.TYPE == 0) {
                    v484 = NativeSupport.raw(a1);
                    // goto LABEL_463;
                }
                v473 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v466[1] = v473;
                v466[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_436;
                }
                v476 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_436;
                }
                v465 = env;
                v478 = NativeSupport.raw(a1, 3, Object.class, 0, v466);
                v478[0] = v447;
                v478[1] = "\u00e9";
                v478[2] = v476;
                if (InternalUtil.class == 0) {
                    // goto LABEL_436;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_436;
                }
                v589 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_436;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_436;
                }
                v589 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_436;
                }
                v506 = NewGlobalRef(v589);
                v589 = sub_46EF4360ED20(a1, 85488, v506);
                // label LABEL_467:
                v449 = env;
                v508 = NativeSupport.raw(a1, 3, Object.class, 0);
                v508[0] = v388;
                v514 = Long.valueOf();
                v508[1] = v514;
                v515 = Long.valueOf();
                v508[2] = v515;
                v519 = InternalUtil.invokeSpread();
                if (v519 != 0) {
                    Throw();
                } else {
                    v523 = env;
                    if (NullPointerException.class == 0) {
                        v502 = NativeSupport.raw(a1);
                        // label LABEL_495:
                        v261 = env;
                        if ((NativeSupport.raw(a1, v502, Pl.class)) != 0) {
                            // goto LABEL_497;
                        }
                        // goto LABEL_543;
                        // label LABEL_542:
                        NativeSupport.raw(a1);
                        // goto LABEL_543;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_489:
                v502 = NativeSupport.exceptionOccurred();
                // goto LABEL_495;
                // goto LABEL_486;
                v484 = NativeSupport.raw(a1);
                // label LABEL_463:
                if ((v484 instanceof Pl) != 0) {
                    // label LABEL_498:
                    if (((int)(NativeSupport.raw(85489, v589))) == 0) {
                        v527 = Object.lookup();
                        return false;
                        v529 = new Class[3];
                        v529[0] = MethodHandles.Lookup.class;
                        v529[1] = String.class;
                        v529[2] = MethodType.class;
                        v536 = MethodType.methodType();
                        return false;
                        v527.findStatic();
                        return false;
                        v541 = new Class[3];
                        v541[0] = Object.class;
                        v541[1] = Long.TYPE;
                        v541[2] = Long.TYPE;
                        v550 = MethodType.methodType();
                        v552 = new Object[3];
                        v552[0] = v527;
                        v552[1] = "\u00e9";
                        v552[2] = v550;
                        v589 = InternalUtil.invokeMethodHandle();
                        v589 = InternalUtil.spreadOf();
                        v558 = NewGlobalRef(v589);
                        v589 = sub_46EF4360ED20(a1, 85489, v558);
                    }
                    v560 = new Object[3];
                    v560[0] = v484;
                    v565 = Long.valueOf();
                    v560[1] = v565;
                    v566 = Long.valueOf();
                    v560[2] = v566;
                    v570 = InternalUtil.invokeSpread();
                    if (v570 != 0) {
                        // goto LABEL_537;
                    }
                    // goto LABEL_538;
                    return false;
                }
                // label LABEL_465:
                v504 = env;
                // label LABEL_544:
                NativeSupport.raw(a1, v484);
                return false;
                // goto LABEL_460;
                v485 = NewGlobalRef(v589);
                v589 = sub_46EF4360ED20(a1, 85484, v485);
            }
            v353 = env;
            v487 = NativeSupport.raw(a1, 3, Object.class, 0);
            v487[0] = v570;
            v493 = Long.valueOf();
            v487[1] = v493;
            v494 = Long.valueOf();
            v487[2] = v494;
            v498 = InternalUtil.invokeSpread();
            if (v498 != 0) {
                Throw();
            } else {
                v521 = env;
                if (NullPointerException.class == 0) {
                    v443 = NativeSupport.raw(a1);
                    // goto LABEL_491;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_483;
            // goto LABEL_480;
        }
        v591 = v150;
        v592 = v591;
        v593 = v591;
        if (OY.class == 0) {
            // goto LABEL_247;
        }
        if (self.V == 0) {
            // goto LABEL_247;
        }
        if (v498 != 0) {
            v590 = v498.V(v591);
            if ((v79 != 0) || (((int)v590) != 0)) {
                return false;
            }
            // goto LABEL_84;
            // goto LABEL_247;
        }
        v257 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_247:
        v258 = NativeSupport.exceptionOccurred();
        // goto LABEL_248;
        v258 = NativeSupport.raw(a1);
        // label LABEL_248:
        v261 = env;
        if (Pl.class == 0) {
            // goto LABEL_542;
        }
        if ((NativeSupport.raw(a1, v258, Pl.class)) == 0) {
            // goto LABEL_543;
        }
        if (((int)(NativeSupport.raw(85475, v589))) == 0) {
            v277 = Object.lookup();
            return false;
            v279 = new Class[3];
            v279[0] = MethodHandles.Lookup.class;
            v279[1] = String.class;
            v279[2] = MethodType.class;
            v286 = MethodType.methodType();
            return false;
            v277.findStatic();
            return false;
            v291 = new Class[3];
            v291[0] = Object.class;
            v291[1] = Long.TYPE;
            v291[2] = Long.TYPE;
            v300 = MethodType.methodType();
            v302 = new Object[3];
            v302[0] = v277;
            v302[1] = "\u00e9";
            v302[2] = v300;
            v589 = InternalUtil.invokeMethodHandle();
            v589 = InternalUtil.spreadOf();
            v308 = NewGlobalRef(v589);
            v589 = sub_46EF4360ED20(a1, 85475, v308);
        }
        v263 = new Object[3];
        v263[0] = v258;
        v268 = Long.valueOf();
        v263[1] = v268;
        v269 = Long.valueOf();
        v263[2] = v269;
        v273 = InternalUtil.invokeSpread();
        if (v273 != 0) {
            // label LABEL_537:
            v504 = env;
            // goto LABEL_544;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37f08f40  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37f08f50  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2FDC;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Da.c == 0) {
            // goto LABEL_206;
        }
        v158 = Da.c.get(v9);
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
        if (Da.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Da.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Da.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Da.b, v40, 2);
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
        if (Da.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Da.d.get(v158);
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
            if (((int)(NativeSupport.raw(85485, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 85485, v119);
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
            if (((int)(NativeSupport.raw(85487, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 85487, v125);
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
                        if (((int)(NativeSupport.raw(85493, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x610044002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 85493, v155);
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
            if (Da.class == 0) {
                // goto LABEL_185;
            }
            if (Da.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Da.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Da.class, Da.d);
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
        if (Da.c == 0) {
            // goto LABEL_206;
        }
        v158 = Da.c.putIfAbsent(v9);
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

    // native EA: 0x46ef37f0b230  ((IJIIJ)I)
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

    // native EA: 0x46ef37f0b330  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Da.a(v73);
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

    // native EA: 0x46ef37f0bf30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Da.class == 0) {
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
        if (((int)(NativeSupport.raw(85490, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 85490, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(85491, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 85491, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(85492, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 85492, v86);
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

    // native EA: 0x46ef37f0d1a0  ((JJ)I)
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
        if (Da.class == 0) {
            // goto LABEL_138;
        }
        if (Da.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Da.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Da.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Da.f[0] != 0) {
            // goto LABEL_7;
        }
        if (Da.class == 0) {
            // goto LABEL_138;
        }
        if (Da.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Da.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Da.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Da.e[0] != 0) && ((Da.e[0] instanceof String) != 0)) {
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
                    v62 = ((-31) + ((v5 >> 35) & 0x7F)) + ((((-31) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Da.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Da.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Da.e[0].toCharArray();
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
                        if (Da.class == 0) {
                            break;
                        }
                        if (Da.f == 0) {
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
                        if (Da.f == 0) {
                            // goto LABEL_135;
                        }
                        Da.f[(int)v6] = v50;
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

    // native EA: 0x46ef37f0e060  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
            long v43;
            long v45;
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
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v110;
            long v112;
            long v114;
            long v116;
            long v118;
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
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
            long v370;
            long v371;
            long v372;
            long v373;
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
            Object[] v552 = new Object[3];
            Object[] v555 = new Object[4];
            Object[] v558 = new Object[4];
            Object[] v561 = new Object[3];
            Object[] v563 = new Object[3];
            Object[] v565 = new Object[4];
            Object[] v567 = new Object[4];
            Object[] v569 = new Object[5];
            Object[] v572 = new Object[5];
            Object[] v575 = new Object[5];
            Object[] v578 = new Object[5];
            Object[] v581 = new Object[5];
            Object[] v584 = new Object[5];
            Object[] v587 = new Object[5];
            Object[] v590 = new Object[5];
            Object[] v593 = new Object[5];
            Object[] v596 = new Object[4];
            Object[] v598 = new Object[7];
            Object[] v601 = new Object[8];
            Object[] v604 = new Object[8];
            Object[] v607 = new Object[8];
            Object[] v610 = new Object[8];
            Object[] v613 = new Object[8];
            Object[] v616 = new Object[8];
            Object[] v619 = new Object[8];
            Object[] v622 = new Object[8];
            Object[] v625 = new Object[8];
            Object[] v628 = new Object[8];
            Object[] v631 = new Object[8];
            Object[] v634 = new Object[4];
            Object[] v635 = new Object[4];
            Object[] v636 = new Object[8];
            Object[] v638 = new Object[8];
            Object[] v640 = new Object[6];
            Object[] v641 = new Object[6];
            Object[] v642 = new Object[6];
            Object[] v643 = new Object[6];
            Object[] v644 = new Object[6];
            Object[] v645 = new Object[6];
            Object[] v646 = new Object[6];
            Object[] v647 = new Object[6];
            Object[] v648 = new Object[6];
            Object[] v649 = new Object[6];
            Object[] v650 = new Object[6];
            Object[] v651 = new Object[6];
            Object[] v652 = new Object[6];
            Object[] v653 = new Object[6];
            Object[] v654 = new Object[6];
            Object[] v655 = new Object[6];
            Object[] v656 = new Object[6];
            Object[] v657 = new Object[6];
            Object[] v658 = new Object[6];
            Object[] v659 = new Object[6];
            Object[] v660 = new Object[11];
            Object[] v662 = new Object[11];
            Object[] v664 = new Object[11];
            Object[] v666 = new Object[14];
            Object[] v668 = new Object[14];
            Object[] v670 = new Object[15];

        if (((int)(NativeSupport.raw(85494, v448))) != 0) {
            if (Da.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x3E003E0030003C);
            v448 = v43.intern();
            v45 = NewGlobalRef(v448);
            v448 = sub_46EF4360ED20(env, 85494, v45);
            if (Da.e != 0) {
                // label LABEL_7:
                Da.e[0] = v448;
                if (((int)(NativeSupport.raw(85495, v447))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(stack);
                    v447 = v47.intern();
                    v49 = NewGlobalRef(v447);
                    v447 = sub_46EF4360ED20(env, 85495, v49);
                }
                Da.e[1] = v447;
                Da.e[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(85496, v446))) != 0) {
                    if (Da.f != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v446 = v50.intern();
                    v52 = NewGlobalRef(v446);
                    v446 = sub_46EF4360ED20(env, 85496, v52);
                    if (Da.f != 0) {
                        // label LABEL_20:
                        Da.f[2] = v446;
                        if (((int)(NativeSupport.raw(85497, v445))) != 0) {
                        } else {
                            __rdtsc();
                            v53 = NativeSupport.newString(&0x7600400078006C);
                            v445 = v53.intern();
                            v55 = NewGlobalRef(v445);
                            v445 = sub_46EF4360ED20(env, 85497, v55);
                        }
                        Da.e[3] = v445;
                        if (((int)(NativeSupport.raw(85498, v444))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x390027002C005B);
                            v444 = v56.intern();
                            v58 = NewGlobalRef(v444);
                            v444 = sub_46EF4360ED20(env, 85498, v58);
                        }
                        Da.e[4] = v444;
                        if (((int)(NativeSupport.raw(85499, v443))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v59 = NativeSupport.newString(stack);
                            v443 = v59.intern();
                            v61 = NewGlobalRef(v443);
                            v443 = sub_46EF4360ED20(env, 85499, v61);
                        }
                        Da.e[5] = v443;
                        if (((int)(NativeSupport.raw(85501, v442))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x4A002F0050005E);
                            v442 = v62.intern();
                            v64 = NewGlobalRef(v442);
                            v442 = sub_46EF4360ED20(env, 85501, v64);
                        }
                        Da.e[6] = v442;
                        if (((int)(NativeSupport.raw(85502, v441))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x2700580004001E);
                            v441 = v65.intern();
                            v67 = NewGlobalRef(v441);
                            v441 = sub_46EF4360ED20(env, 85502, v67);
                        }
                        Da.e[7] = v441;
                        if (((int)(NativeSupport.raw(85503, v440))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x530070000B000A);
                            v440 = v68.intern();
                            v70 = NewGlobalRef(v440);
                            v440 = sub_46EF4360ED20(env, 85503, v70);
                        }
                        Da.e[8] = v440;
                        if (((int)(NativeSupport.raw(85504, v439))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x5900490022002C);
                            v439 = v71.intern();
                            v73 = NewGlobalRef(v439);
                            v439 = sub_46EF4360ED20(env, 85504, v73);
                        }
                        Da.e[9] = v439;
                        Da.e[10] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(85506, v438))) != 0) {
                            if (Da.f != 0) {
                                // label LABEL_51:
                                Da.f[10] = v438;
                                if (((int)(NativeSupport.raw(85507, v437))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x5E00300014001C);
                                    v437 = v77.intern();
                                    v79 = NewGlobalRef(v437);
                                    v437 = sub_46EF4360ED20(env, 85507, v79);
                                }
                                Da.e[11] = v437;
                                Da.e[12] = Double.TYPE;
                                if (((int)(NativeSupport.raw(85508, v436))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v436 = v39.intern();
                                    v41 = NewGlobalRef(v436);
                                    v436 = sub_46EF4360ED20(env, 85508, v41);
                                }
                                if (Da.f != 0) {
                                    Da.f[12] = v436;
                                    if (((int)(NativeSupport.raw(85509, v435))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v80 = NativeSupport.newString(&0xB005200010032);
                                        v435 = v80.intern();
                                        v82 = NewGlobalRef(v435);
                                        v435 = sub_46EF4360ED20(env, 85509, v82);
                                    }
                                    Da.e[13] = v435;
                                    Da.e[14] = Long.TYPE;
                                    if (((int)(NativeSupport.raw(85510, v434))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v91 = NativeSupport.newString(stack);
                                        v434 = v91.intern();
                                        v93 = NewGlobalRef(v434);
                                        v434 = sub_46EF4360ED20(env, 85510, v93);
                                    }
                                    if (Da.f != 0) {
                                        Da.f[14] = v434;
                                        if (((int)(NativeSupport.raw(85511, v433))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v95 = NativeSupport.newString(&0x7A0027001E0056);
                                            v433 = v95.intern();
                                            v97 = NewGlobalRef(v433);
                                            v433 = sub_46EF4360ED20(env, 85511, v97);
                                        }
                                        Da.e[15] = v433;
                                        if (((int)(NativeSupport.raw(85512, v432))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v99 = NativeSupport.newString(&0x680042000F0006);
                                            v432 = v99.intern();
                                            v101 = NewGlobalRef(v432);
                                            v432 = sub_46EF4360ED20(env, 85512, v101);
                                        }
                                        Da.e[16] = v432;
                                        Da.e[17] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(85513, v431))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v110 = NativeSupport.newString(stack);
                                            v431 = v110.intern();
                                            v112 = NewGlobalRef(v431);
                                            v431 = sub_46EF4360ED20(env, 85513, v112);
                                        }
                                        if (Da.f != 0) {
                                            Da.f[17] = v431;
                                            if (((int)(NativeSupport.raw(85514, v430))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v114 = NativeSupport.newString(&0x70063006B0014);
                                                v430 = v114.intern();
                                                v116 = NewGlobalRef(v430);
                                                v430 = sub_46EF4360ED20(env, 85514, v116);
                                            }
                                            Da.e[18] = v430;
                                            if (((int)(NativeSupport.raw(85515, v429))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v118 = NativeSupport.newString(&0x4E007E00690075);
                                                v429 = v118.intern();
                                                v120 = NewGlobalRef(v429);
                                                v429 = sub_46EF4360ED20(env, 85515, v120);
                                            }
                                            Da.e[19] = v429;
                                            if (((int)(NativeSupport.raw(85516, v428))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v122 = NativeSupport.newString(&0x7E005F00640039);
                                                v428 = v122.intern();
                                                v124 = NewGlobalRef(v428);
                                                v428 = sub_46EF4360ED20(env, 85516, v124);
                                            }
                                            Da.e[20] = v428;
                                            if (((int)(NativeSupport.raw(85517, v427))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v126 = NativeSupport.newString(&0x1A005D006D0008);
                                                v427 = v126.intern();
                                                v128 = NewGlobalRef(v427);
                                                v427 = sub_46EF4360ED20(env, 85517, v128);
                                            }
                                            Da.e[21] = v427;
                                            if (((int)(NativeSupport.raw(85518, v426))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v130 = NativeSupport.newString(stack);
                                                v426 = v130.intern();
                                                v132 = NewGlobalRef(v426);
                                                v426 = sub_46EF4360ED20(env, 85518, v132);
                                            }
                                            Da.e[22] = v426;
                                            if (((int)(NativeSupport.raw(85519, v425))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v134 = NativeSupport.newString(stack);
                                                v425 = v134.intern();
                                                v136 = NewGlobalRef(v425);
                                                v425 = sub_46EF4360ED20(env, 85519, v136);
                                            }
                                            Da.e[23] = v425;
                                            if (((int)(NativeSupport.raw(85520, v424))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v138 = NativeSupport.newString(&0x1F003E00070067);
                                                v424 = v138.intern();
                                                v140 = NewGlobalRef(v424);
                                                v424 = sub_46EF4360ED20(env, 85520, v140);
                                            }
                                            Da.e[24] = v424;
                                            Da.e[25] = Float.TYPE;
                                            if (((int)(NativeSupport.raw(85521, v423))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v149 = NativeSupport.newString(stack);
                                                v423 = v149.intern();
                                                v151 = NewGlobalRef(v423);
                                                v423 = sub_46EF4360ED20(env, 85521, v151);
                                            }
                                            if (Da.f != 0) {
                                                Da.f[25] = v423;
                                                if (((int)(NativeSupport.raw(85522, v422))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v153 = NativeSupport.newString(&0x210040000B0058);
                                                    v422 = v153.intern();
                                                    v155 = NewGlobalRef(v422);
                                                    v422 = sub_46EF4360ED20(env, 85522, v155);
                                                }
                                                Da.e[26] = v422;
                                                if (((int)(NativeSupport.raw(85523, v421))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v157 = NativeSupport.newString(&0x2A00200066001F);
                                                    v421 = v157.intern();
                                                    v159 = NewGlobalRef(v421);
                                                    v421 = sub_46EF4360ED20(env, 85523, v159);
                                                }
                                                Da.e[27] = v421;
                                                if (((int)(NativeSupport.raw(85524, v420))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v161 = NativeSupport.newString(&0x5B005F001D000F);
                                                    v420 = v161.intern();
                                                    v163 = NewGlobalRef(v420);
                                                    v420 = sub_46EF4360ED20(env, 85524, v163);
                                                }
                                                Da.e[28] = v420;
                                                if (((int)(NativeSupport.raw(85525, v419))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v165 = NativeSupport.newString(&0x4700300032000C);
                                                    v419 = v165.intern();
                                                    v167 = NewGlobalRef(v419);
                                                    v419 = sub_46EF4360ED20(env, 85525, v167);
                                                }
                                                Da.e[29] = v419;
                                                if (((int)(NativeSupport.raw(85526, v418))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v169 = NativeSupport.newString(&0x1C004500450071);
                                                    v418 = v169.intern();
                                                    v171 = NewGlobalRef(v418);
                                                    v418 = sub_46EF4360ED20(env, 85526, v171);
                                                }
                                                Da.e[30] = v418;
                                                if (((int)(NativeSupport.raw(85527, v417))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v173 = NativeSupport.newString(stack);
                                                    v417 = v173.intern();
                                                    v175 = NewGlobalRef(v417);
                                                    v417 = sub_46EF4360ED20(env, 85527, v175);
                                                }
                                                Da.e[31] = v417;
                                                if (((int)(NativeSupport.raw(85528, v416))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v177 = NativeSupport.newString(stack);
                                                    v416 = v177.intern();
                                                    v179 = NewGlobalRef(v416);
                                                    v416 = sub_46EF4360ED20(env, 85528, v179);
                                                }
                                                Da.e[32] = v416;
                                                if (((int)(NativeSupport.raw(85529, v415))) != 0) {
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
                                                    v181 = NativeSupport.newString(stack);
                                                    v415 = v181.intern();
                                                    v183 = NewGlobalRef(v415);
                                                    v415 = sub_46EF4360ED20(env, 85529, v183);
                                                }
                                                Da.e[33] = v415;
                                                if (((int)(NativeSupport.raw(85531, v414))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v185 = NativeSupport.newString(stack);
                                                    v414 = v185.intern();
                                                    v187 = NewGlobalRef(v414);
                                                    v414 = sub_46EF4360ED20(env, 85531, v187);
                                                }
                                                Da.e[34] = v414;
                                                if (((int)(NativeSupport.raw(85533, v413))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v189 = NativeSupport.newString(stack);
                                                    v413 = v189.intern();
                                                    v191 = NewGlobalRef(v413);
                                                    v413 = sub_46EF4360ED20(env, 85533, v191);
                                                }
                                                Da.e[35] = v413;
                                                if (((int)(NativeSupport.raw(85535, v412))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v193 = NativeSupport.newString(stack);
                                                    v412 = v193.intern();
                                                    v195 = NewGlobalRef(v412);
                                                    v412 = sub_46EF4360ED20(env, 85535, v195);
                                                }
                                                Da.e[36] = v412;
                                                if (((int)(NativeSupport.raw(85539, v411))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v197 = NativeSupport.newString(stack);
                                                    v411 = v197.intern();
                                                    v199 = NewGlobalRef(v411);
                                                    v411 = sub_46EF4360ED20(env, 85539, v199);
                                                }
                                                Da.e[37] = v411;
                                                if (((int)(NativeSupport.raw(85540, v410))) != 0) {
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
                                                    v201 = NativeSupport.newString(stack);
                                                    v410 = v201.intern();
                                                    v203 = NewGlobalRef(v410);
                                                    v410 = sub_46EF4360ED20(env, 85540, v203);
                                                }
                                                Da.e[38] = v410;
                                                if (((int)(NativeSupport.raw(85541, v409))) != 0) {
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
                                                    v205 = NativeSupport.newString(stack);
                                                    v409 = v205.intern();
                                                    v207 = NewGlobalRef(v409);
                                                    v409 = sub_46EF4360ED20(env, 85541, v207);
                                                }
                                                Da.e[39] = v409;
                                                if (((int)(NativeSupport.raw(85543, v408))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v209 = NativeSupport.newString(stack);
                                                    v408 = v209.intern();
                                                    v211 = NewGlobalRef(v408);
                                                    v408 = sub_46EF4360ED20(env, 85543, v211);
                                                }
                                                Da.e[40] = v408;
                                                if (((int)(NativeSupport.raw(85544, v407))) != 0) {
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
                                                    v213 = NativeSupport.newString(stack);
                                                    v407 = v213.intern();
                                                    v215 = NewGlobalRef(v407);
                                                    v407 = sub_46EF4360ED20(env, 85544, v215);
                                                }
                                                Da.e[41] = v407;
                                                if (((int)(NativeSupport.raw(85546, v406))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v217 = NativeSupport.newString(stack);
                                                    v406 = v217.intern();
                                                    v219 = NewGlobalRef(v406);
                                                    v406 = sub_46EF4360ED20(env, 85546, v219);
                                                }
                                                Da.e[42] = v406;
                                                if (((int)(NativeSupport.raw(85548, v405))) != 0) {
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
                                                    v221 = NativeSupport.newString(stack);
                                                    v405 = v221.intern();
                                                    v223 = NewGlobalRef(v405);
                                                    v405 = sub_46EF4360ED20(env, 85548, v223);
                                                }
                                                Da.e[43] = v405;
                                                if (((int)(NativeSupport.raw(85550, v404))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v225 = NativeSupport.newString(stack);
                                                    v404 = v225.intern();
                                                    v227 = NewGlobalRef(v404);
                                                    v404 = sub_46EF4360ED20(env, 85550, v227);
                                                }
                                                Da.e[44] = v404;
                                                if (((int)(NativeSupport.raw(85552, v403))) != 0) {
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
                                                    v229 = NativeSupport.newString(stack);
                                                    v403 = v229.intern();
                                                    v231 = NewGlobalRef(v403);
                                                    v403 = sub_46EF4360ED20(env, 85552, v231);
                                                }
                                                Da.e[45] = v403;
                                                if (((int)(NativeSupport.raw(85556, v402))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v233 = NativeSupport.newString(stack);
                                                    v402 = v233.intern();
                                                    v235 = NewGlobalRef(v402);
                                                    v402 = sub_46EF4360ED20(env, 85556, v235);
                                                }
                                                Da.e[46] = v402;
                                                if (((int)(NativeSupport.raw(85557, v401))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v237 = NativeSupport.newString(stack);
                                                    v401 = v237.intern();
                                                    v239 = NewGlobalRef(v401);
                                                    v401 = sub_46EF4360ED20(env, 85557, v239);
                                                }
                                                Da.e[47] = v401;
                                                if (((int)(NativeSupport.raw(85559, v400))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v241 = NativeSupport.newString(stack);
                                                    v400 = v241.intern();
                                                    v243 = NewGlobalRef(v400);
                                                    v400 = sub_46EF4360ED20(env, 85559, v243);
                                                }
                                                Da.e[48] = v400;
                                                if (((int)(NativeSupport.raw(85561, v399))) != 0) {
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
                                                    v245 = NativeSupport.newString(stack);
                                                    v399 = v245.intern();
                                                    v247 = NewGlobalRef(v399);
                                                    v399 = sub_46EF4360ED20(env, 85561, v247);
                                                }
                                                Da.e[49] = v399;
                                                if (((int)(NativeSupport.raw(85564, v398))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v249 = NativeSupport.newString(stack);
                                                    v398 = v249.intern();
                                                    v251 = NewGlobalRef(v398);
                                                    v398 = sub_46EF4360ED20(env, 85564, v251);
                                                }
                                                Da.e[50] = v398;
                                                if (((int)(NativeSupport.raw(85565, v397))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v253 = NativeSupport.newString(stack);
                                                    v397 = v253.intern();
                                                    v255 = NewGlobalRef(v397);
                                                    v397 = sub_46EF4360ED20(env, 85565, v255);
                                                }
                                                Da.e[51] = v397;
                                                if (((int)(NativeSupport.raw(85566, v396))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v257 = NativeSupport.newString(stack);
                                                    v396 = v257.intern();
                                                    v259 = NewGlobalRef(v396);
                                                    v396 = sub_46EF4360ED20(env, 85566, v259);
                                                }
                                                Da.e[52] = v396;
                                                if (((int)(NativeSupport.raw(85567, v395))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v261 = NativeSupport.newString(stack);
                                                    v395 = v261.intern();
                                                    v263 = NewGlobalRef(v395);
                                                    v395 = sub_46EF4360ED20(env, 85567, v263);
                                                }
                                                Da.e[53] = v395;
                                                if (((int)(NativeSupport.raw(85568, v394))) != 0) {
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
                                                    v265 = NativeSupport.newString(stack);
                                                    v394 = v265.intern();
                                                    v267 = NewGlobalRef(v394);
                                                    v394 = sub_46EF4360ED20(env, 85568, v267);
                                                }
                                                Da.e[54] = v394;
                                                if (((int)(NativeSupport.raw(85569, v393))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v269 = NativeSupport.newString(stack);
                                                    v393 = v269.intern();
                                                    v271 = NewGlobalRef(v393);
                                                    v393 = sub_46EF4360ED20(env, 85569, v271);
                                                }
                                                Da.e[55] = v393;
                                                if (((int)(NativeSupport.raw(85570, v392))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v273 = NativeSupport.newString(stack);
                                                    v392 = v273.intern();
                                                    v275 = NewGlobalRef(v392);
                                                    v392 = sub_46EF4360ED20(env, 85570, v275);
                                                }
                                                Da.e[56] = v392;
                                                if (((int)(NativeSupport.raw(85571, v391))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v277 = NativeSupport.newString(stack);
                                                    v391 = v277.intern();
                                                    v279 = NewGlobalRef(v391);
                                                    v391 = sub_46EF4360ED20(env, 85571, v279);
                                                }
                                                Da.e[57] = v391;
                                                if (((int)(NativeSupport.raw(85572, v390))) != 0) {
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
                                                    v281 = NativeSupport.newString(stack);
                                                    v390 = v281.intern();
                                                    v283 = NewGlobalRef(v390);
                                                    v390 = sub_46EF4360ED20(env, 85572, v283);
                                                }
                                                Da.e[58] = v390;
                                                if (((int)(NativeSupport.raw(85573, v389))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v285 = NativeSupport.newString(stack);
                                                    v389 = v285.intern();
                                                    v287 = NewGlobalRef(v389);
                                                    v389 = sub_46EF4360ED20(env, 85573, v287);
                                                }
                                                Da.e[59] = v389;
                                                if (((int)(NativeSupport.raw(85574, v388))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v289 = NativeSupport.newString(stack);
                                                    v388 = v289.intern();
                                                    v291 = NewGlobalRef(v388);
                                                    v388 = sub_46EF4360ED20(env, 85574, v291);
                                                }
                                                Da.e[60] = v388;
                                                if (((int)(NativeSupport.raw(85575, v387))) != 0) {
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
                                                    v293 = NativeSupport.newString(stack);
                                                    v387 = v293.intern();
                                                    v295 = NewGlobalRef(v387);
                                                    v387 = sub_46EF4360ED20(env, 85575, v295);
                                                }
                                                Da.e[61] = v387;
                                                if (((int)(NativeSupport.raw(85576, v386))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v297 = NativeSupport.newString(stack);
                                                    v386 = v297.intern();
                                                    v299 = NewGlobalRef(v386);
                                                    v386 = sub_46EF4360ED20(env, 85576, v299);
                                                }
                                                Da.e[62] = v386;
                                                if (((int)(NativeSupport.raw(85577, v385))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v301 = NativeSupport.newString(stack);
                                                    v385 = v301.intern();
                                                    v303 = NewGlobalRef(v385);
                                                    v385 = sub_46EF4360ED20(env, 85577, v303);
                                                }
                                                Da.e[63] = v385;
                                                if (((int)(NativeSupport.raw(85578, v384))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v305 = NativeSupport.newString(stack);
                                                    v384 = v305.intern();
                                                    v307 = NewGlobalRef(v384);
                                                    v384 = sub_46EF4360ED20(env, 85578, v307);
                                                }
                                                Da.e[64] = v384;
                                                if (((int)(NativeSupport.raw(85579, v383))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v309 = NativeSupport.newString(stack);
                                                    v383 = v309.intern();
                                                    v311 = NewGlobalRef(v383);
                                                    v383 = sub_46EF4360ED20(env, 85579, v311);
                                                }
                                                Da.e[65] = v383;
                                                if (((int)(NativeSupport.raw(85580, v382))) != 0) {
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
                                                    v313 = NativeSupport.newString(stack);
                                                    v382 = v313.intern();
                                                    v315 = NewGlobalRef(v382);
                                                    v382 = sub_46EF4360ED20(env, 85580, v315);
                                                }
                                                Da.e[66] = v382;
                                                if (((int)(NativeSupport.raw(85581, v381))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v317 = NativeSupport.newString(stack);
                                                    v381 = v317.intern();
                                                    v319 = NewGlobalRef(v381);
                                                    v381 = sub_46EF4360ED20(env, 85581, v319);
                                                }
                                                Da.e[67] = v381;
                                                if (((int)(NativeSupport.raw(85582, v380))) != 0) {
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
                                                    v321 = NativeSupport.newString(stack);
                                                    v380 = v321.intern();
                                                    v323 = NewGlobalRef(v380);
                                                    v380 = sub_46EF4360ED20(env, 85582, v323);
                                                }
                                                Da.e[68] = v380;
                                                if (((int)(NativeSupport.raw(85583, v379))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v325 = NativeSupport.newString(stack);
                                                    v379 = v325.intern();
                                                    v327 = NewGlobalRef(v379);
                                                    v379 = sub_46EF4360ED20(env, 85583, v327);
                                                }
                                                Da.e[69] = v379;
                                                if (((int)(NativeSupport.raw(85584, v378))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v329 = NativeSupport.newString(stack);
                                                    v378 = v329.intern();
                                                    v331 = NewGlobalRef(v378);
                                                    v378 = sub_46EF4360ED20(env, 85584, v331);
                                                }
                                                Da.e[70] = v378;
                                                if (((int)(NativeSupport.raw(85585, v377))) != 0) {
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
                                                    v333 = NativeSupport.newString(stack);
                                                    v377 = v333.intern();
                                                    v335 = NewGlobalRef(v377);
                                                    v377 = sub_46EF4360ED20(env, 85585, v335);
                                                }
                                                Da.e[71] = v377;
                                                if (((int)(NativeSupport.raw(85586, v376))) != 0) {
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
                                                    v337 = NativeSupport.newString(stack);
                                                    v376 = v337.intern();
                                                    v339 = NewGlobalRef(v376);
                                                    v376 = sub_46EF4360ED20(env, 85586, v339);
                                                }
                                                Da.e[72] = v376;
                                                if (((int)(NativeSupport.raw(85587, v375))) != 0) {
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
                                                    v341 = NativeSupport.newString(stack);
                                                    v375 = v341.intern();
                                                    v343 = NewGlobalRef(v375);
                                                    v375 = sub_46EF4360ED20(env, 85587, v343);
                                                }
                                                Da.e[73] = v375;
                                                if (((int)(NativeSupport.raw(85588, v374))) != 0) {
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
                                                    v345 = NativeSupport.newString(stack);
                                                    v374 = v345.intern();
                                                    v347 = NewGlobalRef(v374);
                                                    v374 = sub_46EF4360ED20(env, 85588, v347);
                                                }
                                                Da.e[74] = v374;
                                                if (((int)(NativeSupport.raw(85589, v373))) != 0) {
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
                                                    v349 = NativeSupport.newString(stack);
                                                    v373 = v349.intern();
                                                    v351 = NewGlobalRef(v373);
                                                    v373 = sub_46EF4360ED20(env, 85589, v351);
                                                }
                                                Da.e[75] = v373;
                                                if (((int)(NativeSupport.raw(85590, v372))) != 0) {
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
                                                    v353 = NativeSupport.newString(stack);
                                                    v372 = v353.intern();
                                                    v355 = NewGlobalRef(v372);
                                                    v372 = sub_46EF4360ED20(env, 85590, v355);
                                                }
                                                Da.e[76] = v372;
                                                if (((int)(NativeSupport.raw(85591, v371))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v357 = NativeSupport.newString(stack);
                                                    v371 = v357.intern();
                                                    v359 = NewGlobalRef(v371);
                                                    v371 = sub_46EF4360ED20(env, 85591, v359);
                                                }
                                                Da.e[77] = v371;
                                                if (((int)(NativeSupport.raw(85592, v370))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v361 = NativeSupport.newString(stack);
                                                    v370 = v361.intern();
                                                    v363 = NewGlobalRef(v370);
                                                    v370 = sub_46EF4360ED20(env, 85592, v363);
                                                }
                                                Da.e[78] = v370;
                                                if (((int)(NativeSupport.raw(85593, v369))) != 0) {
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
                                                    v365 = NativeSupport.newString(stack);
                                                    v369 = v365.intern();
                                                    v367 = NewGlobalRef(v369);
                                                    v369 = sub_46EF4360ED20(env, 85593, v367);
                                                }
                                                Da.e[79] = v369;
                                                return;
                                            }
        }
        }
        }
                                // label LABEL_244:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v74 = NativeSupport.newString(stack);
                            v438 = v74.intern();
                            v76 = NewGlobalRef(v438);
                            v438 = sub_46EF4360ED20(env, 85506, v76);
                            if (Da.f != 0) {
                                // goto LABEL_51;
                            }
                        }
                        // goto LABEL_244;
                    }
                }
                // goto LABEL_244;
            }
        }
        // goto LABEL_244;
    }

    private static Class b(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef37f16b00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    private static Field b(Class arg0, String arg1, Class arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef37f16f80  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Da.class == 0) {
            // goto LABEL_4;
        }
        if (Da.a == 0) {
            // goto LABEL_4;
        }
        v150 = Da.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Da.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Da.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Da.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Da.e[0] != 0) {
            v16 = Da.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Da.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Da.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Da.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Da.f[0] != 0) {
                        v150 = Da.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Da.f[0] != 0) {
                            v150 = Da.f[0].substring(v151);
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
                            if (Da.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Da.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Da.b(v150);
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
                            if (Da.f[0] != 0) {
                                v150 = Da.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Da.f[0] != 0) {
                                    v150 = Da.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Da.f[0] != 0) {
                                        v150 = Da.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Da.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Da.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Da.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Da.e == 0) {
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
                                                if (Da.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Da.e[(int)v151] = v124;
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
                                                        if (Da.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Da.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Da.b(v150);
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
                                            if (Da.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Da.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(85500, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 85500, v94);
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
                                                if (((int)(NativeSupport.raw(85505, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 85505, v148);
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
                                            if (Da.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Da.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Da.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Da.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Da.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Da.b(&0x5C989A9C969C0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Da.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Da.class == 0) {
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
        v108 = Da.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Da.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Da.e[0].getKey();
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

    // native EA: 0x46ef37f18f60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static Method d(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef37f196e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 185) {
            if ((((int)v138) != 73) && (((int)v138) != 119)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 255) || (((int)v138) == 186)) {
            // label LABEL_11:
            if (Da.class == 0) {
                // goto LABEL_22;
            }
            if (Da.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Da.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Da.class, Da.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Da.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Da.class, Da.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Da.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Da.class, Da.a, arg4);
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
                        case 186:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 255:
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
        if (Da.class == 0) {
            // goto LABEL_22;
        }
        if (Da.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Da.class, Da.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Da.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Da.class, Da.e);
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
        if (Da.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Da.class, Da.a, arg4);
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
                                if (v138 == 233) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 162) {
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
        if (((int)(NativeSupport.raw(85534, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 85534, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(85537, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 85537, v110);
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
        if (((int)(NativeSupport.raw(85538, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 85538, v113);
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

    // native EA: 0x46ef37f1b500  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Da.a(arg0);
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

    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef37f1bb80  (()V)
    // lift confidence: low
    private static void _a1b7bec2e432792a2f6c414a96447fc6() {
            long v13;
            long v24;
            long v29;
            long v34;
            long v38;
            int v42;
            long v45;
            long v47;
            long v48;
            long v50;
            int v52;
            int v55;
            long v62;
            long v67;
            long v69;
            long v70;
            long v72;
            long v81;
            long v82;
            long v84;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v105;
            int v112;
            int v115;
            int v117;
            int v119;
            long v121;
            int v122;
            long v124;
            int v125;
            long v127;
            int v128;
            long v130;
            int v131;
            int v133;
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
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v161;
            int v166;
            long v167;
            long v169;
            long v171;
            long v172;
            long v174;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            int v193;
            int v196;
            long v205;
            long v211;
            long v213;
            long v220;
            long v229;
            long v236;
            long v238;
            long v244;
            long v246;
            long v250;
            long v254;
            long v258;
            long v264;
            long v266;
            long v273;
            long v282;
            long v289;
            long v291;
            long v297;
            long v299;
            long v303;
            long v307;
            long v311;
            long v317;
            long v319;
            long v326;
            long v335;
            long v342;
            long v344;
            long v350;
            long v352;
            long v356;
            long v360;
            long v364;
            long v370;
            long v372;
            long v379;
            long v388;
            long v395;
            long v397;
            long v403;
            long v405;
            long v409;
            long v413;
            long v417;
            long v423;
            long v425;
            long v432;
            long v441;
            long v448;
            long v450;
            long v456;
            long v458;
            long v462;
            long v466;
            long v470;
            long v476;
            long v478;
            long v485;
            long v490;
            long v498;
            long v500;
            long v506;
            long v508;
            long v513;
            long v514;
            long v517;
            long v519;
            long v521;
            long v528;
            long v533;
            long v542;
            long v544;
            long v548;
            long v550;
            long v555;
            long v556;
            long v559;
            long v561;
            long v563;
            long v570;
            long v575;
            long v583;
            long v585;
            long v589;
            long v591;
            long v596;
            long v597;
            long v601;
            long v603;
            long v605;
            long v612;
            long v617;
            long v627;
            long v629;
            long v633;
            long v635;
            long v640;
            long v641;
            long v645;
            long v663;
            long v664;
            long v665;
            long v666;
            long v667;
            long v670;
            long v681;
            long v682;
            long v684;
            long v685;
            long v687;
            long v688;
            long v689;
            long v690;
            long v691;
            long v692;
            int v722;
            Object[] v723 = new Object[2];
            Object[] v725 = new Object[2];
            Object[] v727 = new Object[4];
            Object[] v729 = new Object[4];
            Object[] v730 = new Object[33];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v664 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v664 == 0) {
            // goto LABEL_603;
        }
        v664 = v664.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Il == 0) {
            // goto LABEL_4;
        }
        v664 = odd.Il(v664);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Da.class == 0) {
            // goto LABEL_4;
        }
        if (Da.a == 0) {
            // goto LABEL_4;
        }
        Da.a = v664;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v13 = Da.a ^ 0x767CED92049;
        v664 = (int)(((Da.a ^ 0x767CED92049) >> 32) >>> 32);
        v664 = 80;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v664 = new Object[(int)v664];
        if (v664 == 0) {
            // goto LABEL_4;
        }
        if (Da.e == 0) {
            // goto LABEL_4;
        }
        Da.e = v664;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v664 = 80;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v664 = new String[(int)v664];
        if (v664 == 0) {
            // goto LABEL_4;
        }
        if (Da.f == 0) {
            // goto LABEL_4;
        }
        Da.f = v664;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Da.a == 0) {
            // goto LABEL_4;
        }
        Da.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v24 = new HashMap();
        if (v24 == 0) {
            // goto LABEL_4;
        }
        v666.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v24 == 0) {
            // goto LABEL_603;
        }
        super.<init>(v666);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Da.class == 0) {
            // goto LABEL_4;
        }
        if (Da.d == 0) {
            // goto LABEL_4;
        }
        Da.d = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(85530, v692))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v692 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v692);
            v29 = sub_46EF4360ED20(env, 85530, v47);
        }
        v664 = Cipher.getInstance(v29);
        v665 = (int)(((int)(v664 >>> 32)) >>> 32);
        v665 = 2;
        if (((int)(NativeSupport.raw(85532, v691))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v691 = v48.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v50 = NewGlobalRef(v691);
            v34 = sub_46EF4360ED20(env, 85532, v50);
        }
        v666.m256i_i64[0] = v34;
        v666.m256i_i64[0] = SecretKeyFactory.getInstance(v666);
        v666.m256i_i32[2] = 8;
        v38 = new byte[8];
        v666.m256i_i64[1] = v38;
        if (v38 != 0) {
            v666.m256i_i64[2] = v38;
            v666.m256i_i32[6] = 0;
            v667 = (int)(SHIBYTE(Da.a));
            if ((v666.m256i_i32[6] >= v38.length) || (v666.m256i_i32[6] < 0)) {
                // label LABEL_221:
                // goto LABEL_604;
            }
            NativeSupport.setByteArrayRegion(v38, v666.m256i_u32[6], 1, v667);
            while (1) {
                v666.m256i_i64[2] = v666.m256i_i64[1];
                v666.m256i_i32[6] = 1;
                v667 = (int)((byte)(((long)(v13 << 8)) >> 56));
                if (v666.m256i_i64[1] == 0) {
                    break;
                }
                v55 = v666.m256i_i64[1].length;
                if ((v666.m256i_i32[6] >= v55) || (v666.m256i_i32[6] < 0)) {
                    // goto LABEL_221;
                }
                NativeSupport.setByteArrayRegion(v666.m256i_i64[1], v666.m256i_u32[6], 1, v667);
                if (0 < 0xFF) {
                    v52 = 0 + 1;
                } else {
                    v722 = *v666.m256i_i8;
                    *v666.m256i_i8 = v722;
                }
                v666.m256i_i32[4] = ++v42;
                v666.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v666.m256i_i64[2] = new DESKeySpec();
                    if (v666.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v666.m256i_u64[2]) = *(v666.m256i_u64[1]);
                    v666.m256i_i64[1] = v666.m256i_i64[3];
                    v666.m256i_i64[2] = v666.m256i_i64[3];
                    v666.m256i_i64[3] = v666.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v666.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v666.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v666.m256i_i64[0] == 0) {
                        break;
                    }
                    v666.m256i_i64[0] = v666.m256i_i64[0].generateSecret(v666.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v62 = new IvParameterSpec();
                    v666.m256i_i64[1] = v62;
                    if (v62 == 0) {
                        // goto LABEL_4;
                    }
                    v666.m256i_i64[2] = v62;
                    v666.m256i_i32[6] = 8;
                    v666.m256i_i64[3] = new byte[8];
                    if (v666.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v666.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v666.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v664 == 0) {
                        break;
                    }
                    v664.init(v665);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v664 = 14;
                    v67 = new long[14];
                    if (v67 == 0) {
                        // goto LABEL_4;
                    }
                    v664 = 0;
                    if (((int)(NativeSupport.raw(85536, v690))) != 0) {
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
                        v70 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v690 = v70.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v72 = NewGlobalRef(v690);
                        v69 = sub_46EF4360ED20(env, 85536, v72);
                    }
                    v664 = sub_46EF4360F510(env, v69);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v665 = 0;
                    v666.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_95:
                    v682 = v664;
                    v681 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v69 == 0) {
                        break;
                    }
                    v664 = v69.substring(v665);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(85542, v689))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v82 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v689 = v82.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v84 = NewGlobalRef(v689);
                        v81 = sub_46EF4360ED20(env, 85542, v84);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v664 != 0) {
                        v664 = v664.getBytes(v81);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v665 = 0;
                        v666.m256i_i64[0] = v664;
                        v666.m256i_i32[2] = 0;
                        if (v664 != 0) {
                            if ((v666.m256i_i32[2] < v664.length) && (v666.m256i_i32[2] >= 0)) {
                                v88 = GetPrimitiveArrayCritical(v664, 0);
                                v666.m256i_i32[0] = *(v88 + v666.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v664, v88, 2);
                                v666.m256i_i64[0] = ((long)v666.m256i_u32[0]) << 56;
                                v666.m256i_i64[1] = v664;
                                v666.m256i_i32[4] = 1;
                                if ((v666.m256i_i32[4] < v664.length) && (v666.m256i_i32[4] >= 0)) {
                                    v90 = GetPrimitiveArrayCritical(v664, 0);
                                    v666.m256i_i32[2] = *(v90 + v666.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v664, v90, 2);
                                    v666.m256i_i64[2] = 2;
                                    v666.m256i_i64[0] = ((long)v666.m256i_u8[8]) << 48;
                                    v666.m256i_i64[1] = v664;
                                    if ((v666.m256i_i32[4] < v664.length) && (v666.m256i_i32[4] >= 0)) {
                                        v92 = GetPrimitiveArrayCritical(v664, 0);
                                        v666.m256i_i32[2] = *(v92 + v666.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v664, v92, 2);
                                        v666.m256i_i64[2] = 3;
                                        v666.m256i_i64[0] = ((long)v666.m256i_u8[8]) << 40;
                                        v666.m256i_i64[1] = v664;
                                        if ((v666.m256i_i32[4] < v664.length) && (v666.m256i_i32[4] >= 0)) {
                                            v94 = GetPrimitiveArrayCritical(v664, 0);
                                            v666.m256i_i32[2] = *(v94 + v666.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v664, v94, 2);
                                            v666.m256i_i64[2] = 4;
                                            v666.m256i_i64[0] = ((long)v666.m256i_u8[8]) << 32;
                                            v666.m256i_i64[1] = v664;
                                            if ((v666.m256i_i32[4] < v664.length) && (v666.m256i_i32[4] >= 0)) {
                                                v96 = GetPrimitiveArrayCritical(v664, 0);
                                                v666.m256i_i32[2] = *(v96 + v666.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v664, v96, 2);
                                                v666.m256i_i64[2] = 5;
                                                v666.m256i_i64[0] = (int)(v666.m256i_i32[2] << 24);
                                                v666.m256i_i64[1] = v664;
                                                if ((v666.m256i_i32[4] < v664.length) && (v666.m256i_i32[4] >= 0)) {
                                                    v98 = GetPrimitiveArrayCritical(v664, 0);
                                                    v666.m256i_i32[2] = *(v98 + v666.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v664, v98, 2);
                                                    v666.m256i_i64[2] = 6;
                                                    v666.m256i_i64[0] = v666.m256i_u8[8] << 16;
                                                    v666.m256i_i64[1] = v664;
                                                    if ((v666.m256i_i32[4] < v664.length) && (v666.m256i_i32[4] >= 0)) {
                                                        v100 = GetPrimitiveArrayCritical(v664, 0);
                                                        v666.m256i_i32[2] = *(v100 + v666.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v664, v100, 2);
                                                        v666.m256i_i64[2] = 7;
                                                        v666.m256i_i64[0] = (int)(v666.m256i_i16[4] << 8);
                                                        v666.m256i_i64[1] = v664;
                                                        if ((v666.m256i_i32[4] < v664.length) && (v666.m256i_i32[4] >= 0)) {
                                                            v102 = GetPrimitiveArrayCritical(v664, 0);
                                                            v666.m256i_i32[2] = *(v102 + v666.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v664, v102, 2);
                                                            v666.m256i_i64[0] = v666.m256i_u8[8];
                                                            v666.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v666.m256i_u64[1]) = *v666.m256i_i8;
                                                            v666.m256i_i64[0] = v666.m256i_i64[2];
                                                            v666.m256i_i32[2] = 8;
                                                            v104 = new byte[8];
                                                            v666.m256i_i64[1] = v104;
                                                            if (v104 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v105 = 0 + 1;
                                                            while (1) {
                                                                v685 = v681;
                                                                v682 = v682;
                                                                v666.m256i_i64[2] = v104;
                                                                v666.m256i_i32[6] = 0;
                                                                v667 = (int)(SHIBYTE(v666.m256i_u64[1]));
                                                                v115 = jni_558(env);
                                                                if (v666.m256i_i32[6] >= v115) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v104, v666.m256i_u32[6], 1, v667);
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v666.m256i_i32[6] = 1;
                                                                v667 = (int)(SBYTE6(v666.m256i_u64[1]));
                                                                v117 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v117) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v666.m256i_i64[1], v666.m256i_u32[6], 1, v667);
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v666.m256i_i32[6] = 2;
                                                                v667 = (int)(SBYTE5(v666.m256i_u64[1]));
                                                                v119 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v119) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v666.m256i_i64[1], v666.m256i_u32[6], 1, v667);
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v666.m256i_i32[6] = 3;
                                                                v121 = (int)(v666.m256i_u64[1] >>> 32);
                                                                v121 = SBYTE4(v666.m256i_u64[1]);
                                                                v122 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v122) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v666.m256i_i64[1], v666.m256i_u32[6], 1, v121);
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v666.m256i_i32[6] = 4;
                                                                v124 = v666.m256i_u64[1] >> 24;
                                                                v124 = SBYTE3(v666.m256i_u64[1]);
                                                                v125 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v666.m256i_i64[1], v666.m256i_u32[6], 1, v124);
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v666.m256i_i32[6] = 5;
                                                                v127 = v666.m256i_u64[1] >> 16;
                                                                v127 = SBYTE2(v666.m256i_u64[1]);
                                                                v128 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v666.m256i_i64[1], v666.m256i_u32[6], 1, v127);
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v666.m256i_i32[6] = 6;
                                                                v130 = v666.m256i_u64[1] >> 8;
                                                                v130 = SBYTE1(v666.m256i_u64[1]);
                                                                v131 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v666.m256i_i64[1], v666.m256i_u32[6], 1, v130);
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v666.m256i_i32[6] = 7;
                                                                v667 = (int)(((int)(v666.m256i_u64[1] >>> 32)) >>> 32);
                                                                v667 = (byte)v666.m256i_u64[1];
                                                                v133 = v666.m256i_i64[1].length;
                                                                if ((v666.m256i_i32[6] >= v133) || (v666.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v666.m256i_i64[1], v666.m256i_u32[6], 1, v667);
                                                                v666.m256i_i64[1] = v664;
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v666.m256i_i64[1] == 0) {
                                                                    // goto LABEL_603;
                                                                }
                                                                v666.m256i_i64[1] = v666.m256i_i64[1].doFinal(v666.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v666.m256i_i32[4] = 0;
                                                                if (v666.m256i_i64[1] == 0) {
                                                                    // goto LABEL_603;
                                                                }
                                                                v137 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[4] >= v137) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v138 = GetPrimitiveArrayCritical(v666.m256i_i64[1], 0);
                                                                v666.m256i_i32[2] = *(v138 + v666.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v666.m256i_i64[1], v138, 2);
                                                                v666.m256i_i64[1] = ((long)v666.m256i_u32[2]) << 56;
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v666.m256i_i32[6] = 1;
                                                                v139 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v139) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v140 = GetPrimitiveArrayCritical(v666.m256i_i64[1], 0);
                                                                v666.m256i_i32[4] = *(v140 + v666.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v666.m256i_i64[1], v140, 2);
                                                                v666.m256i_i64[3] = 2;
                                                                v666.m256i_i64[1] = ((long)v666.m256i_u8[16]) << 48;
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v141 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v141) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v142 = GetPrimitiveArrayCritical(v666.m256i_i64[1], 0);
                                                                v666.m256i_i32[4] = *(v142 + v666.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v666.m256i_i64[1], v142, 2);
                                                                v666.m256i_i64[3] = 3;
                                                                v666.m256i_i64[1] = ((long)v666.m256i_u8[16]) << 40;
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v143 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v143) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v144 = GetPrimitiveArrayCritical(v666.m256i_i64[1], 0);
                                                                v666.m256i_i32[4] = *(v144 + v666.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v666.m256i_i64[1], v144, 2);
                                                                v666.m256i_i64[3] = 4;
                                                                v666.m256i_i64[1] = ((long)v666.m256i_u8[16]) << 32;
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v145 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v145) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v666.m256i_i64[1], 0);
                                                                v666.m256i_i32[4] = *(v146 + v666.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v666.m256i_i64[1], v146, 2);
                                                                v666.m256i_i64[3] = 5;
                                                                v666.m256i_i64[1] = (int)(v666.m256i_i32[4] << 24);
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v147 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v666.m256i_i64[1], 0);
                                                                v666.m256i_i32[4] = *(v148 + v666.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v666.m256i_i64[1], v148, 2);
                                                                v666.m256i_i64[3] = 6;
                                                                v666.m256i_i64[1] = v666.m256i_u8[16] << 16;
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v149 = v666.m256i_i64[1].length;
                                                                if (v666.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v666.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v666.m256i_i64[1], 0);
                                                                v666.m256i_i32[4] = *(v150 + v666.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v666.m256i_i64[1], v150, 2);
                                                                v666.m256i_i64[3] = 7;
                                                                v666.m256i_i64[1] = (int)(v666.m256i_i16[8] << 8);
                                                                v666.m256i_i64[2] = v666.m256i_i64[1];
                                                                v151 = v666.m256i_i64[1].length;
                                                                if ((v666.m256i_i32[6] >= v151) || (v666.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v666.m256i_i64[1], 0);
                                                                v666.m256i_i32[4] = *(v152 + v666.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v666.m256i_i64[1], v152, 2);
                                                                v666.m256i_i64[3] = 255;
                                                                v666.m256i_i64[1] = v666.m256i_u8[16];
                                                                *(v666.m256i_u64[1]) = *v666.m256i_i8;
                                                                v666.m256i_i64[0] = v666.m256i_i64[2];
                                                                if (0 >= 0xFF) {
                                                                } else {
                                                                    v153 = 0 + 1;
                                                                }
                                                                v684 = v153;
                                                                if (v666.m256i_i32[2] != 0) {
                                                                    if (v67 == 0) {
                                                                        // goto LABEL_603;
                                                                    }
                                                                    if ((((int)v665) >= v67.length) || (((int)v665) < 0)) {
                                                                        // goto LABEL_221;
                                                                    }
                                                                    SetLongArrayRegion(v67, (int)v665, 1, v666.m256i_i64[0]);
                                                                    v664 = v685;
                                                                    v665 = v682;
                                                                    if (((int)v685) < ((int)v682)) {
                                                                        if (((int)v684) == 255) {
                                                                        } else {
                                                                            v193 = v684 + 1;
                                                                        }
                                                                        v665 = v685;
                                                                        v196 = v685 + 8;
                                                                        v666.m256i_i32[0] = v685 + 8;
                                                                        // goto LABEL_95;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(85545, v688))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v167 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v688 = v167.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v169 = NewGlobalRef(v688);
                                                                        v161 = sub_46EF4360ED20(env, 85545, v169);
                                                                    }
                                                                    v664 = sub_46EF4360F510(env, v161);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v664 == 0) {
                                                                        // goto LABEL_603;
                                                                    }
                                                                    if ((((int)v161) >= v664.length) || (((int)v161) < 0)) {
                                                                        // goto LABEL_221;
                                                                    }
                                                                    SetLongArrayRegion(v67, (int)v161, 1, v666.m256i_i64[0]);
                                                                    v664 = v685;
                                                                    v665 = v682;
                                                                    if (((int)v685) >= ((int)v682)) {
                                                                        Da.b = v67;
                                                                        v205 = new ConcurrentHashMap();
                                                                        if (v205 != 0) {
                                                                            if (v205 == 0) {
                                                                                // goto LABEL_603;
                                                                            }
                                                                            super.<init>();
                                                                            Da.c = v205;
                                                                            v664 = 6427;
                                                                            v666.m256i_i64[0] = 0x21862ACDB5B533FD;
                                                                            v665 = Da.a ^ 0x21862DAA7B6C13B4;
                                                                            if (((int)(NativeSupport.raw(85549, v663))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v211 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v213 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v213[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v213[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v213[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v220 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v211.findStatic();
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
                                                                                v229 = new Class[2];
                                                                                v229[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v229[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v236 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v238 = new Object[3];
                                                                                v238[0] = v211;
                                                                                v238[1] = "r";
                                                                                v238[2] = v236;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v244 = NewGlobalRef(v663);
                                                                                v663 = sub_46EF4360ED20(env, 85549, v244);
                                                                            }
                                                                            v246 = new Object[2];
                                                                            v250 = Integer.valueOf();
                                                                            v246[0] = v250;
                                                                            v254 = Long.valueOf();
                                                                            v246[1] = v254;
                                                                            v258 = InternalUtil.invokeSpread();
                                                                            v664 = v258.intValue();
                                                                            Da.X = (int)v664;
                                                                            v664 = 29356;
                                                                            v666.m256i_i64[0] = 0x45669A1CA2D9D843;
                                                                            v665 = Da.a ^ 0x45669D7B6C00F80A;
                                                                            if (((int)(NativeSupport.raw(85551, v663))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v266 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v266[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v266[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v266[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v273 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264.findStatic();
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
                                                                                v282 = new Class[2];
                                                                                v282[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v282[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v289 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v291 = new Object[3];
                                                                                v291[0] = v264;
                                                                                v291[1] = "r";
                                                                                v291[2] = v289;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v297 = NewGlobalRef(v663);
                                                                                v663 = sub_46EF4360ED20(env, 85551, v297);
                                                                            }
                                                                            v299 = new Object[2];
                                                                            v303 = Integer.valueOf();
                                                                            v299[0] = v303;
                                                                            v307 = Long.valueOf();
                                                                            v299[1] = v307;
                                                                            v311 = InternalUtil.invokeSpread();
                                                                            v664 = v311.intValue();
                                                                            Da.A = (int)v664;
                                                                            v664 = 28879;
                                                                            v666.m256i_i64[0] = 0x29E10E9217B9DA28;
                                                                            v665 = Da.a ^ 0x29E109F5D960FA61;
                                                                            if (((int)(NativeSupport.raw(85553, v663))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v317 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v319 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v319[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v319[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v319[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v326 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v317.findStatic();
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
                                                                                v335 = new Class[2];
                                                                                v335[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v335[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v342 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v344 = new Object[3];
                                                                                v344[0] = v317;
                                                                                v344[1] = "r";
                                                                                v344[2] = v342;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v350 = NewGlobalRef(v663);
                                                                                v663 = sub_46EF4360ED20(env, 85553, v350);
                                                                            }
                                                                            v352 = new Object[2];
                                                                            v356 = Integer.valueOf();
                                                                            v352[0] = v356;
                                                                            v360 = Long.valueOf();
                                                                            v352[1] = v360;
                                                                            v364 = InternalUtil.invokeSpread();
                                                                            v664 = v364.intValue();
                                                                            Da.m = (int)v664;
                                                                            v664 = 22429;
                                                                            v666.m256i_i64[0] = 0x432491E5676BFD7C;
                                                                            v665 = Da.a ^ 0x43249682A9B2DD35;
                                                                            if (((int)(NativeSupport.raw(85554, v663))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v372 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v372[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v372[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v372[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v379 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370.findStatic();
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
                                                                                v397[0] = v370;
                                                                                v397[1] = "r";
                                                                                v397[2] = v395;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v403 = NewGlobalRef(v663);
                                                                                v663 = sub_46EF4360ED20(env, 85554, v403);
                                                                            }
                                                                            v405 = new Object[2];
                                                                            v409 = Integer.valueOf();
                                                                            v405[0] = v409;
                                                                            v413 = Long.valueOf();
                                                                            v405[1] = v413;
                                                                            v417 = InternalUtil.invokeSpread();
                                                                            v664 = v417.intValue();
                                                                            Da.p = (int)v664;
                                                                            v664 = 195;
                                                                            v666.m256i_i64[0] = 0x23292EDFEBD2A2D;
                                                                            v665 = Da.a ^ 0x232958A30640A64;
                                                                            if (((int)(NativeSupport.raw(85555, v663))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v423 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v425 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v425[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v425[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v425[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v432 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v423.findStatic();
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
                                                                                v441 = new Class[2];
                                                                                v441[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v441[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v448 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v450 = new Object[3];
                                                                                v450[0] = v423;
                                                                                v450[1] = "r";
                                                                                v450[2] = v448;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v456 = NewGlobalRef(v663);
                                                                                v663 = sub_46EF4360ED20(env, 85555, v456);
                                                                            }
                                                                            v458 = new Object[2];
                                                                            v462 = Integer.valueOf();
                                                                            v458[0] = v462;
                                                                            v466 = Long.valueOf();
                                                                            v458[1] = v466;
                                                                            v470 = InternalUtil.invokeSpread();
                                                                            v664 = v470.intValue();
                                                                            Da.u = (int)v664;
                                                                            if (((int)(NativeSupport.raw(85558, v663))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v476 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v478 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v478[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v478[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v478[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v485 = MethodType.methodType();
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
                                                                                v670 = v476.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v490 = new Class[2];
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v490[0] = Long.TYPE;
                                                                                v490[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v498 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v500 = new Object[3];
                                                                                v500[0] = v476;
                                                                                v500[1] = "\u00e9";
                                                                                v500[2] = v498;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v506 = NewGlobalRef(v663);
                                                                                v663 = sub_46EF4360ED20(env, 85558, v506);
                                                                            }
                                                                            v508 = new Object[2];
                                                                            v513 = Long.valueOf();
                                                                            v508[0] = v513;
                                                                            v514 = Long.valueOf();
                                                                            v508[1] = v514;
                                                                            v517 = InternalUtil.invokeSpread();
                                                                            v666.m256i_i64[0] = v13;
                                                                            if (((int)(NativeSupport.raw(85560, v663))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v519 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v521 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v521[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v521[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v521[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v528 = MethodType.methodType();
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
                                                                                v682 = v519.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v533 = new Class[3];
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v533[0] = Object.class;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v533[1] = Long.TYPE;
                                                                                v533[2] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v542 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v544 = new Object[3];
                                                                                v544[0] = v519;
                                                                                v544[1] = "\u00a2";
                                                                                v544[2] = v542;
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v548 = NewGlobalRef(v663);
                                                                                v663 = sub_46EF4360ED20(env, 85560, v548);
                                                                            }
                                                                            v550 = new Object[3];
                                                                            v550[0] = v517;
                                                                            v555 = Long.valueOf();
                                                                            v550[1] = v555;
                                                                            v556 = Long.valueOf();
                                                                            v550[2] = v556;
                                                                            v559 = InternalUtil.invokeSpread();
                                                                            v666.m256i_i64[0] = v13;
                                                                            if (((int)(NativeSupport.raw(85562, v663))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v561 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v563 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v563[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v563[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v563[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v570 = MethodType.methodType();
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
                                                                                v682 = v561.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v575 = new Class[2];
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v575[0] = Long.TYPE;
                                                                                v575[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v583 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v585 = new Object[3];
                                                                                v585[0] = v561;
                                                                                v585[1] = "\u00ba";
                                                                                v585[2] = v583;
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v589 = NewGlobalRef(v663);
                                                                                v663 = sub_46EF4360ED20(env, 85562, v589);
                                                                            }
                                                                            v591 = new Object[2];
                                                                            v596 = Long.valueOf();
                                                                            v591[0] = v596;
                                                                            v597 = Long.valueOf();
                                                                            v591[1] = v597;
                                                                            v601 = InternalUtil.invokeSpread();
                                                                            v666.m256i_i64[0] = 0x853BF7D0C250A0C8;
                                                                            v666.m256i_i64[1] = v13;
                                                                            if (((int)(NativeSupport.raw(85563, v663))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v603 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v605 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v605[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v605[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v605[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v612 = MethodType.methodType();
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
                                                                                v670 = v603.findStatic();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v617 = new Class[4];
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v617[0] = Object.class;
                                                                                v617[1] = Object.class;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v617[2] = Long.TYPE;
                                                                                v617[3] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v627 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v629 = new Object[3];
                                                                                v629[0] = v603;
                                                                                v629[1] = "\u00a2";
                                                                                v629[2] = v627;
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v663 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v633 = NewGlobalRef(v663);
                                                                                v663 = sub_46EF4360ED20(env, 85563, v633);
                                                                            }
                                                                            v635 = new Object[4];
                                                                            v635[0] = v559;
                                                                            v635[1] = v601;
                                                                            v640 = Long.valueOf();
                                                                            v635[2] = v640;
                                                                            v641 = Long.valueOf();
                                                                            v635[3] = v641;
                                                                            v645 = InternalUtil.invokeSpread();
                                                                            Da.s = v645;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v684) == 255) {
                                                                    } else {
                                                                        v166 = v684 + 1;
                                                                    }
                                                                }
                                                                v681 = v166;
                                                                v682 = v682;
                                                                v665 = v685;
                                                                v112 = v685 + 8;
                                                                v666.m256i_i32[0] = v685 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v69 == 0) {
                                                                    // goto LABEL_603;
                                                                }
                                                                v664 = v69.substring(v665);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(85547, v687))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v172 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v687 = v172.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v174 = NewGlobalRef(v687);
                                                                    v171 = sub_46EF4360ED20(env, 85547, v174);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v664 == 0) {
                                                                    // goto LABEL_603;
                                                                }
                                                                v664 = v664.getBytes(v171);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v665 = v105;
                                                                v666.m256i_i64[0] = v664;
                                                                v666.m256i_i32[2] = 0;
                                                                if (v664 == 0) {
                                                                    // goto LABEL_603;
                                                                }
                                                                if (v666.m256i_i32[2] >= v664.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v666.m256i_i32[2] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v177 = GetPrimitiveArrayCritical(v664, 0);
                                                                v666.m256i_i32[0] = *(v177 + v666.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v664, v177, 2);
                                                                v666.m256i_i64[0] = ((long)v666.m256i_u32[0]) << 56;
                                                                v666.m256i_i64[1] = v664;
                                                                v666.m256i_i32[4] = 1;
                                                                if (v666.m256i_i32[4] >= v664.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v666.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v179 = GetPrimitiveArrayCritical(v664, 0);
                                                                v666.m256i_i32[2] = *(v179 + v666.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v664, v179, 2);
                                                                v666.m256i_i64[2] = 2;
                                                                v666.m256i_i64[0] = ((long)v666.m256i_u8[8]) << 48;
                                                                v666.m256i_i64[1] = v664;
                                                                if (v666.m256i_i32[4] >= v664.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v666.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v181 = GetPrimitiveArrayCritical(v664, 0);
                                                                v666.m256i_i32[2] = *(v181 + v666.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v664, v181, 2);
                                                                v666.m256i_i64[2] = 3;
                                                                v666.m256i_i64[0] = ((long)v666.m256i_u8[8]) << 40;
                                                                v666.m256i_i64[1] = v664;
                                                                if (v666.m256i_i32[4] >= v664.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v666.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v183 = GetPrimitiveArrayCritical(v664, 0);
                                                                v666.m256i_i32[2] = *(v183 + v666.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v664, v183, 2);
                                                                v666.m256i_i64[2] = 4;
                                                                v666.m256i_i64[0] = ((long)v666.m256i_u8[8]) << 32;
                                                                v666.m256i_i64[1] = v664;
                                                                if (v666.m256i_i32[4] >= v664.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v666.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v185 = GetPrimitiveArrayCritical(v664, 0);
                                                                v666.m256i_i32[2] = *(v185 + v666.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v664, v185, 2);
                                                                v666.m256i_i64[2] = 5;
                                                                v666.m256i_i64[0] = (int)(v666.m256i_i32[2] << 24);
                                                                v666.m256i_i64[1] = v664;
                                                                if (v666.m256i_i32[4] >= v664.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v666.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v187 = GetPrimitiveArrayCritical(v664, 0);
                                                                v666.m256i_i32[2] = *(v187 + v666.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v664, v187, 2);
                                                                v666.m256i_i64[2] = 6;
                                                                v666.m256i_i64[0] = v666.m256i_u8[8] << 16;
                                                                v666.m256i_i64[1] = v664;
                                                                if (v666.m256i_i32[4] >= v664.length) {
                                                                    // goto LABEL_221;
                                                                }
                                                                if (v666.m256i_i32[4] < 0) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v664, 0);
                                                                v666.m256i_i32[2] = *(v189 + v666.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v664, v189, 2);
                                                                v666.m256i_i64[2] = 7;
                                                                v666.m256i_i64[0] = (int)(v666.m256i_i16[4] << 8);
                                                                v666.m256i_i64[1] = v664;
                                                                if ((v666.m256i_i32[4] >= v664.length) || (v666.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_221;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v664, 0);
                                                                v666.m256i_i32[2] = *(v191 + v666.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v664, v191, 2);
                                                                *v666.m256i_i8 = v666.m256i_u8[8] | ((int)v666.m256i_u64[0]);
                                                                *(v666.m256i_u64[1]) = *v666.m256i_i8;
                                                                v666.m256i_i64[0] = v666.m256i_i64[2];
                                                                v666.m256i_i32[2] = 8;
                                                                v666.m256i_i64[1] = new byte[8];
                                                                v105 = v105 + 1;
                                                                if (v666.m256i_i64[1] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_221;
                        }
                    }
                    break;
                }
            }
            // label LABEL_603:
            // label LABEL_604:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
