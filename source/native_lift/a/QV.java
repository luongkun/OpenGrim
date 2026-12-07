package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/QV
public class QV {

    private static Map Z; // Ljava/util/Map;
    private static Map w; // Ljava/util/Map;
    private static Map M; // Ljava/util/Map;
    private static Map e; // Ljava/util/Map;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public QV() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f8aaa70  (([Ljava/lang/Object;)V)
    // lift confidence: low
    static void l(Object[] arg0) {
            byte v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            byte v39;
            long v48;
            long v49;
            long v53;
            long v56;
            long v61;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v86;
            long v88;
            long v93;
            long v95;
            long v99;
            long v106;
            long v112;
            long v113;
            long v117;
            long v118;
            long v121;
            long v122;
            byte v125;
            long v127;
            long v134;
            long v136;
            long v140;
            long v145;
            long v147;
            long v150;
            long v152;
            long v158;
            long v160;
            long v162;
            long v167;
            long v168;
            long v172;
            long v174;
            long v176;
            long v183;
            long v188;
            long v197;
            long v199;
            long v205;
            long v215;
            long v225;
            long v228;
            long v229;
            long v231;
            long v234;
            long v235;
            long v236;
            long v238;
            long v240;

        if (arg0 == 0) {
            // goto LABEL_51;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_51;
        }
        if ((arg0[0] instanceof Identifier) == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 3) {
            // goto LABEL_6;
        }
        if ((arg0[3] instanceof String) == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 4) {
            // goto LABEL_6;
        }
        if ((arg0[4] instanceof Map) == 0) {
            // label LABEL_49:
            // label LABEL_50:
            // label LABEL_51:
            return;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v15 = arg0[2] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_50;
        }
        if (arg0[2] != 0) {
            v236 = arg0[2].longValue();
            v22 = QV.a ^ v236;
            if (((int)(NativeSupport.raw(66717, v234))) == 0) {
                v240 = Object.lookup();
                return;
                v53 = new Class[3];
                v56 = env;
                NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
                v53[1] = String.class;
                v53[2] = MethodType.class;
                v61 = MethodType.methodType();
                v240 = v240.findStatic();
                return;
                v65 = new Class[2];
                v71 = GetStaticObjectField(Long.class);
                v65[0] = v71;
                v65[1] = Long.TYPE;
                v74 = MethodType.methodType();
                v76 = new Object[3];
                v76[0] = v240;
                v76[1] = "N";
                v76[2] = v74;
                v234 = InternalUtil.invokeMethodHandle();
                v234 = InternalUtil.spreadOf();
                v82 = NewGlobalRef(v234);
                v234 = sub_46EF4360ED20(a1, 66717, v82);
            }
            v24 = new Object[2];
            v29 = Long.valueOf();
            v24[0] = v29;
            v30 = Long.valueOf();
            v24[1] = v30;
            v34 = InternalUtil.invokeSpread();
            v36 = new DI();
            if (v36 == 0) {
                return;
            }
            if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
                // goto LABEL_226;
            }
            v39 = arg0[1] instanceof ShaderType;
            if (v39 == 0) {
                // goto LABEL_226;
            }
            if (v36 != 0) {
                super.<init>(arg0[0], arg0[1]);
                return;
                if (QV.class == 0) {
                    v86 = NativeSupport.exceptionOccurred();
                    v88 = env;
                    if ((NativeSupport.raw(a1, v86, IllegalStateException.class)) == 0) {
                        if ((v86 instanceof IllegalStateException) != 0) {
                            // label LABEL_161:
                            if (((int)(NativeSupport.raw(66719, v234))) == 0) {
                                v174 = Object.lookup();
                                return;
                                v176 = new Class[3];
                                v176[0] = MethodHandles.Lookup.class;
                                v176[1] = String.class;
                                v176[2] = MethodType.class;
                                v183 = MethodType.methodType();
                                return;
                                v174.findStatic();
                                return;
                                v188 = new Class[3];
                                v188[0] = Object.class;
                                v188[1] = Long.TYPE;
                                v188[2] = Long.TYPE;
                                v197 = MethodType.methodType();
                                v199 = new Object[3];
                                v199[0] = v174;
                                v199[1] = "N";
                                v199[2] = v197;
                                v234 = InternalUtil.invokeMethodHandle();
                                v234 = InternalUtil.spreadOf();
                                v205 = NewGlobalRef(v234);
                                v234 = sub_46EF4360ED20(a1, 66719, v205);
                            }
                            v162 = new Object[3];
                            v162[0] = v86;
                            v167 = Long.valueOf();
                            v162[1] = v167;
                            v168 = Long.valueOf();
                            v162[2] = v168;
                            v172 = InternalUtil.invokeSpread();
                            if (v172 != 0) {
                                Throw();
                                return;
                            }
                            // goto LABEL_225;
                        }
                        // label LABEL_202:
                        Throw(v86);
                        return;
                    }
                    // goto LABEL_108;
                    // label LABEL_122:
                    NativeSupport.raw(a1);
                    // label LABEL_123:
                    v118 = env;
                    // goto LABEL_124;
                }
                if (QV.class == 0) {
                    // goto LABEL_48;
                }
                v48 = env;
                v235 = NativeSupport.raw(a1, QV.class, QV.Z);
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (v22 < 2) {
                    return;
                }
                if (Map.class == 0) {
                    // goto LABEL_48;
                }
                if (self.containsKey == 0) {
                    // goto LABEL_48;
                }
                if (v235 != 0) {
                    v235 = v235.containsKey(v36);
                    if (((int)v235) == 0) {
                        return;
                        v238 = 3;
                        if (arg0[4] != 0) {
                            arg0[4][0] = /*value unresolved*/ null;
                            v215 = Long.valueOf(v22 ^ 0x4F162E55AB0A);
        // [invalid target] v22 ^ 0x4F162E55AB0A[0] = /*value unresolved*/ null;
                            if (arg0[3] != 0) {
                                arg0[3][0] = /*value unresolved*/ null;
                                if (v36 != 0) {
                                    v36[0] = /*value unresolved*/ null;
                                    if (QV.Z != 0) {
                                        v235 = QV.Z.put(v36);
                                        return;
                                    }
                                }
                            }
                        }
                        // goto LABEL_225;
                    }
                    v93 = env;
                    if (IllegalStateException.class == 0) {
                        v225 = NativeSupport.raw(a1);
                        // label LABEL_230:
                        // goto LABEL_123;
                    }
                    v95 = NativeSupport.raw(a1, IllegalStateException.class);
                    if (v95 != 0) {
                        v99 = env;
                        if (v95 != 0) {
                            super.<init>(0);
                            Throw(v95);
                        } else {
                            v228 = env;
                            if (NullPointerException.class == 0) {
                                v229 = NativeSupport.raw(a1);
                                // label LABEL_240:
                                v118 = env;
                                // goto LABEL_131;
                                // label LABEL_124:
                                NativeSupport.raw(a1);
                                // goto LABEL_202;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v229 = NativeSupport.exceptionOccurred();
                        // goto LABEL_240;
                        v225 = NativeSupport.exceptionOccurred();
                        // goto LABEL_230;
                        // goto LABEL_128;
                        // label LABEL_157:
                        v122 = NativeSupport.raw(a1);
                        // goto LABEL_158;
                        // goto LABEL_128;
                    }
                    v86 = NativeSupport.exceptionOccurred();
                    v118 = env;
                    // label LABEL_130:
                    // label LABEL_131:
                    v125 = NativeSupport.raw(a1, v86, IllegalStateException.class);
                    // label LABEL_160:
                    if (v125 != 0) {
                        // goto LABEL_161;
                    }
                    // goto LABEL_202;
                    // goto LABEL_48;
                }
                v48 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_48:
                v49 = NativeSupport.exceptionOccurred();
                // goto LABEL_106;
                v49 = NativeSupport.raw(a1);
                // label LABEL_106:
                v88 = env;
                if ((NativeSupport.raw(a1, v49, IllegalStateException.class)) == 0) {
                    v118 = env;
                    // goto LABEL_130;
                }
                // label LABEL_108:
                if (((int)(NativeSupport.raw(66718, v234))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_128;
                    }
                    if (lookup == 0) {
                        // goto LABEL_128;
                    }
                    v121 = Object.lookup();
                    // goto LABEL_128;
                    v99 = env;
                    if (Class.class == 0) {
                        // goto LABEL_157;
                    }
                    v127 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v99 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_157;
                    }
                    NativeSupport.raw(a1, v127, 0, MethodHandles.Lookup.class);
                    v99 = env;
                    if (String.class == 0) {
                        // goto LABEL_157;
                    }
                    NativeSupport.raw(a1, v127, 1, String.class);
                    v99 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_157;
                    }
                    NativeSupport.raw(a1, v127, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_128;
                    }
                    v134 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    // goto LABEL_128;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_128;
                    }
                    v136 = env;
                    if (self.findStatic == 0) {
                        v122 = NativeSupport.raw(a1);
                        // goto LABEL_158;
                    }
                    v231 = NativeSupport.raw(a1, "c");
                    v121.findStatic();
                    // goto LABEL_128;
                    v99 = env;
                    if (Class.class == 0) {
                        // goto LABEL_157;
                    }
                    v140 = NativeSupport.raw(a1, 3, Class.class, 0, v231, v134, MethodHandles.Lookup.class, v234);
                    v99 = env;
                    if (Object.class == 0) {
                        // goto LABEL_157;
                    }
                    NativeSupport.raw(a1, v140, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_128:
                        v122 = NativeSupport.exceptionOccurred();
                        // label LABEL_158:
                        v160 = env;
                        if (IllegalStateException.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_202;
                        }
                        v125 = NativeSupport.raw(a1, v122, IllegalStateException.class);
                        // goto LABEL_160;
                    }
                    v145 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_236:
                        v122 = NativeSupport.raw(a1);
                        // goto LABEL_158;
                    }
                    v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v140[1] = v147;
                    v140[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_128;
                    }
                    v150 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    v99 = env;
                    if (Object.class == 0) {
                        // goto LABEL_157;
                    }
                    v152 = NativeSupport.raw(a1, 3, Object.class, 0, v140);
                    v152[0] = v121;
                    v152[1] = "N";
                    v152[2] = v150;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_128;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_128;
                    }
                    v234 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_128;
                    }
                    v234 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_128;
                    }
                    v158 = NewGlobalRef(v234);
                    v234 = sub_46EF4360ED20(a1, 66718, v158);
                }
                v99 = env;
                if (Object.class == 0) {
                    // goto LABEL_157;
                }
                v106 = NativeSupport.raw(a1, 3, Object.class, 0);
                v106[0] = v49;
                if (Long.class == 0) {
                    // goto LABEL_128;
                }
                if (Long.class == 0) {
                    // goto LABEL_128;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_128;
                }
                v112 = Long.valueOf();
                v106[1] = v112;
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                v113 = Long.valueOf();
                v106[2] = v113;
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_128;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_128;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_128;
                }
                v117 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                if (v117 != 0) {
                    Throw();
                    // goto LABEL_128;
                }
                v145 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_128;
                // goto LABEL_236;
                // goto LABEL_122;
            }
        }
        // label LABEL_225:
        // label LABEL_226:
    }

    // native EA: 0x46ef3f8ad6a0  (([Ljava/lang/Object;)La/mg;)
    // lift confidence: low
    static mg W(Object[] arg0) {
            byte v7;
            long v10;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v39;
            long v44;
            long v46;
            long v49;
            long v55;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v79;
            long v81;
            long v82;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v95;
            long v96;
            int v101;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            long v117;
            long v119;
            long v120;
            long v122;
            long v125;
            Object[] v136 = new Object[9];
            long v137;
            long v138;
            long v139;

        if (arg0 == 0) {
            // goto LABEL_160;
        }
        if (arg0.length <= 0) {
            // goto LABEL_45;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_47:
            // goto LABEL_161;
        }
        if (arg0[0] == 0) {
            // goto LABEL_160;
        }
        v10 = arg0[0].longValue();
        v14 = QV.a ^ v10;
        if (((int)(NativeSupport.raw(66720, v139))) == 0) {
            v44 = Object.lookup();
            return null;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v55 = MethodType.methodType();
            v138 = v44.findStatic();
            return null;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "N";
            v69[2] = v67;
            v139 = InternalUtil.invokeMethodHandle();
            v139 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(a1, 66720, v75);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_45:
            // goto LABEL_161;
        }
        if (QV.w == 0) {
            // goto LABEL_160;
        }
        if ((QV.w.get(arg0[1]) instanceof CFT) == 0) {
            // label LABEL_74:
            // goto LABEL_47;
        }
        v138 = QV.w.get(arg0[1]);
        if ((((int)2) < arg0.length) && (((int)2) >= 0)) {
            if (QV.w != 0) {
                if ((QV.w.get(arg0[2]) instanceof CFT) != 0) {
                    v39 = QV.w.get(arg0[2]);
                    if (v26 != 0) {
                        if (v138 == 0) {
                            return null;
                        }
                        if (v39 == 0) {
                            return null;
                        }
        }
                    if (v138 == 0) {
                        // goto LABEL_160;
                    }
                    if (v138 == 0) {
                        // goto LABEL_160;
                    }
                    if (v138 == 0) {
                        // goto LABEL_160;
                    }
                    v79 = v14 ^ 0x60EF15851B2;
                    return null;
                    v81 = v138.m5();
                    v82 = v138.m5();
                    if ((v138.m5()) == 0) {
                        // goto LABEL_160;
                    }
                    v82[0] = /*value unresolved*/ null;
                    v86 = Long.valueOf(v138.m5());
                    v138.m5()[0] = /*value unresolved*/ null;
                    v87 = v138.ap();
                    v88 = v138.ap();
                    if ((v138.ap()) == 0) {
                        // goto LABEL_160;
                    }
                    v88[0] = /*value unresolved*/ null;
                    v89 = v138.lv();
                    v90 = v138.lv();
                    if ((v138.lv()) == 0) {
                        // goto LABEL_160;
                    }
                    v90[0] = /*value unresolved*/ null;
                    v138 = QV.Y(v138.lv());
                    v95 = env;
                    if (mg.class == 0) {
                        v117 = NativeSupport.raw(a1);
                        // goto LABEL_145;
                    }
                    v96 = NativeSupport.raw(a1, mg.class);
                    if (v96 == 0) {
                        // goto LABEL_139;
                    }
                    if (CFT.class == 0) {
                        // goto LABEL_139;
                    }
                    if (self.lv == 0) {
                        // goto LABEL_139;
                    }
                    if (v39 != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_143;
                        }
                        if (self.ap == 0) {
                            // goto LABEL_139;
                        }
                        if (v39 != 0) {
                            if (NativeSupport.hasException()) {
                                // goto LABEL_143;
                            }
                            if (self.m5 == 0) {
                                // goto LABEL_139;
                            }
                            if (v39 != 0) {
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_143;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_139;
                                }
                                // goto LABEL_139;
                                v101 = v39.m5();
                                v137 = 3;
                                if ((*((v101) + 1)) != 0) {
                                    *((v101) + 1)[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_143;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_143;
                                    }
                                    v105 = env;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_143;
                                    }
                                    v106 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+7);
                                    v39.m5()[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_143;
                                    }
                                    v107 = v39.ap();
                                    v108 = v39.ap();
                                    if ((v39.ap()) == 0) {
                                        // goto LABEL_141;
                                    }
                                    v108[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_143;
                                    }
                                    v109 = v39.lv();
                                    v110 = v39.lv();
                                    if ((v39.lv()) == 0) {
                                        // goto LABEL_141;
                                    }
                                    v110[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_143;
                                    }
                                    if (QV.class == 0) {
                                        // goto LABEL_143;
                                    }
                                    if (QV.class == 0) {
                                        // goto LABEL_143;
                                    }
                                    v105 = env;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_143;
                                    }
                                    if (mg.class == 0) {
                                        // goto LABEL_143;
                                    }
                                    if (mg.class == 0) {
                                        // goto LABEL_143;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_143;
                                    }
                                    if (v96 != 0) {
                                        super.<init>(v138, NativeSupport.raw(a1, QV.class, QV.Y, stack+3));
                                        return null;
                                        // goto LABEL_143;
                                    }
                                    // label LABEL_141:
                                    v122 = env;
                                    if (NullPointerException.class == 0) {
                                        v120 = NativeSupport.raw(a1);
                                        // label LABEL_149:
                                        v125 = env;
                                        if ((NativeSupport.raw(a1, v120, RuntimeException.class)) == 0) {
                                            // goto LABEL_165;
                                        }
                                        // label LABEL_152:
                                        return null;
                                        if (v138 == 0) {
                                            // goto LABEL_160;
                                        }
                                        v138[0] = /*value unresolved*/ null;
                                        QV.R(v138);
                                        if (v120 == 0) {
                                            // goto LABEL_160;
                                        }
                                        // label LABEL_165:
                                        Throw(v120);
                                        return null;
                                        // goto LABEL_164;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // label LABEL_143:
                                    v120 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_149;
                                    v120 = NativeSupport.raw(a1);
                                    // goto LABEL_149;
                                    // goto LABEL_139;
                                }
                            }
                        }
                    }
                    v119 = env;
                    if (NullPointerException.class == 0) {
                        v117 = NativeSupport.raw(a1);
                        // label LABEL_145:
                        v125 = env;
                        if ((NativeSupport.raw(a1, v117, RuntimeException.class)) == 0) {
                            // goto LABEL_165;
                        }
                        // goto LABEL_152;
                        // label LABEL_164:
                        NativeSupport.raw(a1);
                        // goto LABEL_165;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_139:
                    v117 = NativeSupport.exceptionOccurred();
                    // goto LABEL_145;
                }
                // goto LABEL_74;
                return null;
            }
            // label LABEL_160:
            // label LABEL_161:
            return null;
        }
        // goto LABEL_45;
    }

    // native EA: 0x46ef3f8af240  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    static void R(Object[] arg0) {
            byte v7;
            long v20;

        if (arg0 == 0) {
            // goto LABEL_19;
        }
        if (arg0.length <= 0) {
            // goto LABEL_19;
        }
        v7 = arg0[0] instanceof GlShaderModule;
        if (v7 == 0) {
            // label LABEL_19:
            return;
        }
        if (QV.w == 0) {
            // label LABEL_21:
            return;
        }
        v20 = QV.w.remove(arg0[0]);
        if (arg0[0] != 0) {
            arg0[0].close();
            return;
        }
        // goto LABEL_21;
    }

    // native EA: 0x46ef3f8af570  (([Ljava/lang/Object;)Lcom/mojang/blaze3d/opengl/GlShaderModule;)
    // lift confidence: low
    private static GlShaderModule Y(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v14;
            long v30;
            long v31;
            long v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v47;
            long v50;
            long v52;
            long v59;
            long v64;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v88;
            long v92;
            long v96;
            long v99;
            long v103;
            long v107;
            long v111;
            long v118;
            long v120;
            long v121;
            long v123;
            long v126;
            long v128;
            long v131;
            long v134;
            long v136;
            long v144;
            long v146;
            long v151;
            long v153;
            long v155;
            long v161;
            long v163;
            long v165;
            long v171;
            long v180;
            long v182;
            long v189;
            long v191;
            long v197;
            long v198;
            long v200;
            long v203;
            long v204;
            long v210;
            long v211;
            long v215;
            long v217;
            long v219;
            long v226;
            long v228;
            long v232;
            long v237;
            long v239;
            long v242;
            long v244;
            long v250;
            long v256;
            long v258;
            long v268;
            long v269;
            long v275;
            long v279;
            long v285;
            long v288;
            long v293;
            long v295;
            long v297;
            long v303;
            long v305;
            long v306;
            long v310;
            long v314;
            long v318;
            long v325;
            long v326;
            long v334;
            long v336;
            int v338;
            long v342;
            long v351;
            long v355;
            long v361;
            long v363;
            long v366;
            long v370;
            long v379;
            long v384;
            long v386;
            long v388;
            long v394;
            long v396;
            long v400;
            long v404;
            long v408;
            long v416;
            long v420;
            long v422;
            long v429;
            long v434;
            long v440;
            long v443;
            long v445;
            long v451;
            long v453;
            long v463;
            long v472;
            long v474;
            long v480;
            long v481;
            long v482;
            long v484;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v490;
            long v491;
            long v496;

        v482 = 0;
        if (arg0 == 0) {
            // goto LABEL_459;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_460;
        }
        if ((arg0[0] instanceof DI) == 0) {
            // goto LABEL_50;
        }
        v482 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if ((arg0[1] instanceof String) == 0) {
            // goto LABEL_50;
        }
        v482 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v14 = arg0[2] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_51;
        }
        if (arg0[2] == 0) {
            // goto LABEL_459;
        }
        v481 = arg0[2].longValue();
        v482 = 3;
        if (arg0 == 0) {
            // goto LABEL_459;
        }
        if ((((int)v482) >= arg0.length) || (((int)v482) < 0)) {
            // goto LABEL_6;
        }
        v481 = arg0[v482];
        if ((v481 instanceof Map) == 0) {
            // label LABEL_50:
            // label LABEL_51:
            // goto LABEL_460;
        }
        v490 = QV.a ^ v481;
        v496 = (QV.a ^ v481) ^ 0x77778377B379;
        if (arg0[0] == 0) {
            // goto LABEL_459;
        }
        v480 = arg0[0].M7();
        if (arg0[0] == 0) {
            // goto LABEL_459;
        }
        v480 = arg0[0].Qa();
        if (ShaderType.class == 0) {
            // goto LABEL_35;
        }
        if (ShaderType.class == 0) {
            // goto LABEL_35;
        }
        v30 = env;
        if (ShaderType.VERTEX == 0) {
            // goto LABEL_155;
        }
        v481 = NativeSupport.raw(a1, ShaderType.class, ShaderType.VERTEX);
        if (NativeSupport.hasException()) {
            // label LABEL_35:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_36;
        }
        if (v480 != v481) {
            v480 = 3598;
            v481 = v490 ^ 0x36ACFA76BCABCF68;
            if (((int)(NativeSupport.raw(66726, v487))) == 0) {
                v163 = Object.lookup();
                return null;
                v165 = new Class[3];
                v165[0] = MethodHandles.Lookup.class;
                v165[1] = String.class;
                v165[2] = MethodType.class;
                v171 = MethodType.methodType();
                return null;
                v163.findStatic();
                v180 = new Class[2];
                v182 = env;
                NativeSupport.raw(a1, v180, 0, Integer.TYPE);
                v180[1] = Long.TYPE;
                v189 = MethodType.methodType();
                v191 = new Object[3];
                v191[0] = v163;
                v191[1] = "a";
                v191[2] = v189;
                v487 = InternalUtil.invokeMethodHandle();
                v487 = InternalUtil.spreadOf();
                v197 = NewGlobalRef(v487);
                v487 = sub_46EF4360ED20(a1, 66726, v197);
            }
            v99 = new Object[2];
            v103 = Integer.valueOf();
            v99[0] = v103;
            v107 = Long.valueOf();
            v99[1] = v107;
            v111 = InternalUtil.invokeSpread();
            v480 = v111.intValue();
            // goto LABEL_117;
        }
        v480 = 25613;
        v481 = v490 ^ 0x5EAE64263A1CA56A;
        if (((int)(NativeSupport.raw(66724, v487))) != 0) {
            // goto LABEL_86;
        }
        if (Object.class == 0) {
            // goto LABEL_35;
        }
        if (lookup == 0) {
            // goto LABEL_35;
        }
        v126 = Object.lookup();
        // goto LABEL_35;
        v83 = env;
        if (Class.class == 0) {
            // goto LABEL_184;
        }
        v128 = NativeSupport.raw(a1, 3, Class.class, 0);
        v83 = env;
        // label LABEL_184:
        v31 = NativeSupport.raw(a1);
        // goto LABEL_36;
        NativeSupport.raw(a1, v128, 2, v131);
        if (methodType == 0) {
            // goto LABEL_35;
        }
        v134 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        // goto LABEL_35;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_35;
        }
        v136 = env;
        NativeSupport.raw(a1, aBxes);
        v126.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        if (Integer.class == 0) {
            // goto LABEL_35;
        }
        v30 = env;
        v491 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v83 = env;
        if (Class.class == 0) {
            // goto LABEL_184;
        }
        v144 = NativeSupport.raw(a1, 2, Class.class, 0);
        v146 = env;
        NativeSupport.raw(a1, v144, 0, Integer.TYPE);
        if (Long.class == 0) {
            // goto LABEL_35;
        }
        v30 = env;
        v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v144[1] = v151;
        if (MethodType.class == 0) {
            // goto LABEL_35;
        }
        v153 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        v83 = env;
        v155 = NativeSupport.raw(a1, 3, Object.class, 0, v144, v134);
        v155[0] = v126;
        v155[1] = "a";
        v155[2] = v153;
        if (InternalUtil.class == 0) {
            // goto LABEL_35;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_35;
        }
        v487 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_35;
        }
        v487 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        v161 = NewGlobalRef(v487);
        v487 = sub_46EF4360ED20(a1, 66724, v161);
        // label LABEL_86:
        v83 = env;
        v84 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_35;
        }
        if (Integer.class == 0) {
            // goto LABEL_35;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_35;
        }
        v88 = Integer.valueOf();
        v84[0] = v88;
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        if (Long.class == 0) {
            // goto LABEL_35;
        }
        if (Long.class == 0) {
            // goto LABEL_35;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_35;
        }
        v92 = Long.valueOf();
        v84[1] = v92;
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_35;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_35;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_35;
        }
        v96 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        if (Integer.class == 0) {
            // goto LABEL_35;
        }
        if (self.intValue == 0) {
            // goto LABEL_35;
        }
        v480 = v96.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        // label LABEL_117:
        v480 = GlStateManager.glCreateShader(v480);
        v489 = v480;
        v481 = v480;
        v120 = env;
        if (NativeSupport.hasException()) {
            v121 = NativeSupport.exceptionOccurred();
            v123 = env;
            if ((NativeSupport.raw(a1, v121, IOException.class)) == 0) {
                // label LABEL_465:
                if ((v121 instanceof IOException) != 0) {
                    // goto LABEL_466;
                }
                // goto LABEL_484;
            }
            // label LABEL_189:
            if (((int)(NativeSupport.raw(66727, v487))) != 0) {
                // goto LABEL_190;
            }
            if (Object.class == 0) {
                // goto LABEL_449;
            }
            if (lookup == 0) {
                // goto LABEL_449;
            }
            v217 = Object.lookup();
            // goto LABEL_449;
            v203 = env;
            if (Class.class == 0) {
                // goto LABEL_464;
            }
            v219 = NativeSupport.raw(a1, 3, Class.class, 0);
            v203 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_464;
            }
            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
            v203 = env;
            if (String.class == 0) {
                // goto LABEL_464;
            }
            NativeSupport.raw(a1, v219, 1, String.class);
            v203 = env;
            if (MethodType.class == 0) {
                // goto LABEL_464;
            }
            NativeSupport.raw(a1, v219, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_449;
            }
            v226 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            // goto LABEL_449;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_449;
            }
            v228 = env;
            v472 = NativeSupport.raw(a1, "c");
            v217.findStatic();
            // goto LABEL_449;
            v203 = env;
            if (Class.class == 0) {
                // goto LABEL_464;
            }
            v232 = NativeSupport.raw(a1, 3, Class.class, 0, v472, v226);
            v203 = env;
            if (Object.class == 0) {
                // goto LABEL_464;
            }
            NativeSupport.raw(a1, v232, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_449;
            }
            v237 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_485;
            }
            v239 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v232[1] = v239;
            v232[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_449;
            }
            v242 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            v203 = env;
            if (Object.class == 0) {
                // goto LABEL_464;
            }
            v244 = NativeSupport.raw(a1, 3, Object.class, 0, v232);
            v244[0] = v217;
            v244[1] = "N";
            v244[2] = v242;
            if (InternalUtil.class == 0) {
                // goto LABEL_449;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_449;
            }
            v487 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_449;
            }
            v487 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            v250 = NewGlobalRef(v487);
            // label LABEL_489:
            v487 = sub_46EF4360ED20(a1, 66727, v250);
            // label LABEL_190:
            v203 = env;
            v204 = NativeSupport.raw(a1, 3, Object.class, 0);
            v204[0] = v121;
            if (Long.class == 0) {
                // goto LABEL_449;
            }
            if (Long.class == 0) {
                // goto LABEL_449;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_449;
            }
            v210 = Long.valueOf();
            v204[1] = v210;
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            v211 = Long.valueOf();
            v204[2] = v211;
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_449;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_449;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_449;
            }
            v215 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            if (v215 != 0) {
                Throw();
                // label LABEL_449:
                v451 = NativeSupport.exceptionOccurred();
                // goto LABEL_450;
            }
            // goto LABEL_241;
            // label LABEL_464:
            v451 = NativeSupport.raw(a1);
            // goto LABEL_450;
            // goto LABEL_487;
            // label LABEL_463:
            NativeSupport.raw(a1);
            // label LABEL_484:
            // goto LABEL_455;
        }
        v482 = v490 == NativeSupport.raw(a1, v118, GlStateManager.FRAGMENT);
        if (Object.class == 0) {
            // goto LABEL_449;
        }
        // goto LABEL_449;
        v484 = 0;
        if (v481 == 0) {
            // label LABEL_241:
            v237 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_449;
            // goto LABEL_485;
        }
        v481[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_236;
        }
        if (QV.class == 0) {
            // goto LABEL_449;
        }
        if (QV.class == 0) {
            // goto LABEL_449;
        }
        v203 = env;
        if (QV.h == 0) {
            // goto LABEL_464;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_236;
        }
        if (CNE.class == 0) {
            // goto LABEL_449;
        }
        if (CNE.class == 0) {
            // goto LABEL_449;
        }
        v203 = env;
        if (CNE.o == 0) {
            // goto LABEL_464;
        }
        v480 = NativeSupport.raw(a1, CNE.class, CNE.o, v121);
        if (NativeSupport.hasException()) {
            // goto LABEL_236;
        }
        v480 = v489;
        v481 = 9355;
        v482 = v490 ^ 0x4169FEF14E2BE5EE;
        if (((int)(NativeSupport.raw(66728, v487))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            if (lookup == 0) {
                // goto LABEL_418;
            }
            v488 = Object.lookup();
            // goto LABEL_418;
            v268 = env;
            if (Class.class == 0) {
                // goto LABEL_414;
            }
            v269 = NativeSupport.raw(a1, 3, Class.class, 0);
            v268 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_414;
            }
            NativeSupport.raw(a1, v269, 0, MethodHandles.Lookup.class);
            v268 = env;
            if (String.class == 0) {
                // goto LABEL_414;
            }
            NativeSupport.raw(a1, v269, 1, String.class);
            v268 = env;
            if (MethodType.class == 0) {
                // goto LABEL_414;
            }
            NativeSupport.raw(a1, v269, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_418;
            }
            v275 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (QV.class == 0) {
                // goto LABEL_418;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_418;
            }
            v279 = env;
            if (self.findStatic == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, aBxes);
            v488 = v488.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (Integer.class == 0) {
                // goto LABEL_418;
            }
            v285 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_486;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v268 = env;
            if (Class.class == 0) {
                // goto LABEL_414;
            }
            v288 = NativeSupport.raw(a1, 2, Class.class, 0);
            v288[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_418;
            }
            v285 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_486;
            }
            v293 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v288[1] = v293;
            if (MethodType.class == 0) {
                // goto LABEL_418;
            }
            v295 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            v268 = env;
            if (Object.class == 0) {
                // goto LABEL_414;
            }
            v297 = NativeSupport.raw(a1, 3, Object.class, 0, v288, v275);
            v297[0] = v488;
            v297[1] = "a";
            v297[2] = v295;
            if (InternalUtil.class == 0) {
                // goto LABEL_418;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_418;
            }
            v487 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_418;
            }
            v487 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            v303 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 66728, v303);
        }
        v305 = env;
        if (Object.class != 0) {
            v306 = NativeSupport.raw(a1, 2, Object.class, 0);
            v310 = Integer.valueOf();
            v306[0] = v310;
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (Long.class == 0) {
                // goto LABEL_418;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_418;
            }
            v314 = Long.valueOf();
            v306[1] = v314;
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_418;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_418;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_418;
            }
            v318 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (Integer.class == 0) {
                // goto LABEL_418;
            }
            if (self.intValue == 0) {
                // goto LABEL_418;
            }
            v481 = v318.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (GlStateManager.class == 0) {
                // goto LABEL_418;
            }
            if (GlStateManager.class == 0) {
                // goto LABEL_418;
            }
            v268 = env;
            if (GlStateManager.glGetShaderi == 0) {
                // goto LABEL_414;
            }
            v480 = NativeSupport.raw(a1, GlStateManager.class, GlStateManager.glGetShaderi, v480);
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (((int)v480) != 0) {
                v325 = env;
                if (GlShaderModule.class == 0) {
                    // goto LABEL_341;
                }
                v326 = NativeSupport.raw(a1, GlShaderModule.class);
                if (v326 == 0) {
                    // goto LABEL_236;
                }
                v482 = v489;
                if (GlShaderModule.class == 0) {
                    // goto LABEL_236;
                }
                if (GlShaderModule.class == 0) {
                    // goto LABEL_236;
                }
                if (self. >= init>) {
                    // goto LABEL_236;
                }
                if (v326 == 0) {
                    // goto LABEL_338;
                }
                super.<init>(v482);
                if (NativeSupport.hasException()) {
                    // goto LABEL_236;
                }
                if (QV.class == 0) {
                    // goto LABEL_236;
                }
                if (QV.class == 0) {
                    // goto LABEL_236;
                }
                v334 = env;
                if (QV.w == 0) {
                    // label LABEL_340:
                    v256 = NativeSupport.raw(a1);
                    // goto LABEL_237;
                }
                v480 = NativeSupport.raw(a1, QV.class, QV.w);
                if (NativeSupport.hasException()) {
                    // label LABEL_236:
                    v256 = NativeSupport.exceptionOccurred();
                    // goto LABEL_237;
                }
                v325 = env;
                if (CFT.class != 0) {
                    v336 = NativeSupport.raw(a1, CFT.class);
                    if (v336 == 0) {
                        // goto LABEL_236;
                    }
                    v485.m256i_i64[0] = v496;
                    v485.m256i_i64[1] = v480;
                    v485.m256i_i32[4] = 2;
                    if (Object.class == 0) {
                        // goto LABEL_236;
                    }
                    v485.m256i_i64[2] = new Object[v485.m256i_u32[4]];
                    if (v485.m256i_i64[2] == 0) {
                        // goto LABEL_236;
                    }
                    *(v485.m256i_u64[2]) = *(v485.m256i_u64[1]);
                    v338 = *(v485.m256i_u64[2]);
                    v485.m256i_i64[1] = v485.m256i_i64[3];
                    v485.m256i_i64[2] = v485.m256i_i64[3];
                    v486 = 1;
                    v485.m256i_i64[3] = v486;
                    if (v485.m256i_i64[1] == 0) {
                        // goto LABEL_338;
                    }
                    *((v338) + 1)[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    *(v485.m256i_u64[1]) = *v485.m256i_i8;
                    v485.m256i_i64[0] = v485.m256i_i64[2];
                    *(v485.m256i_u64[2]) = *(v485.m256i_u64[1]);
                    v485.m256i_i64[1] = v485.m256i_i64[3];
                    if (Long.class == 0) {
                        // goto LABEL_236;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_236;
                    }
                    v342 = env;
                    v485.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v485.m256i_u64[2]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    v485.m256i_i32[6] = 0;
                    v485.m256i_i64[2] = v485.m256i_i64[3];
                    v485.m256i_i64[3] = v485.m256i_i64[2];
                    v485.m256i_i64[1][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    if (QV.class == 0) {
                        // goto LABEL_236;
                    }
                    if (QV.class == 0) {
                        // goto LABEL_236;
                    }
                    v342 = env;
                    v485.m256i_i64[0] = NativeSupport.raw(a1, QV.class, QV.q, v485);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    if (CFT.class == 0) {
                        // goto LABEL_236;
                    }
                    if (CFT.class == 0) {
                        // goto LABEL_236;
                    }
                    if (self. >= init>) {
                        // goto LABEL_236;
                    }
                    if (v336 != 0) {
                        super.<init>(arg0[0], arg0[1], stack[3], stack[4]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_236;
                        }
                        if (Map.class == 0) {
                            // goto LABEL_236;
                        }
                        if (self.put == 0) {
                            // goto LABEL_236;
                        }
                        if (v480 != 0) {
                            v480 = v480.put(v326);
                            return null;
                            // goto LABEL_236;
                        }
                    }
                    // label LABEL_338:
                    v334 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_236;
                    // goto LABEL_340;
                    v256 = NativeSupport.raw(a1);
                } else {
                    // label LABEL_341:
                    v256 = NativeSupport.raw(a1);
                }
                // label LABEL_237:
                v258 = env;
                if (IOException.class != 0) {
                    if ((NativeSupport.raw(a1, v256, IOException.class)) != 0) {
                        // label LABEL_466:
                        // goto LABEL_467;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_484;
            }
            v279 = env;
            v355 = NativeSupport.raw(a1, IllegalArgumentException.class);
            if (v355 == 0) {
                // goto LABEL_418;
            }
            if (ShaderType.class == 0) {
                // goto LABEL_418;
            }
            if (self.getName == 0) {
                // goto LABEL_418;
            }
            if (v480 == 0) {
                // goto LABEL_416;
            }
            v482 = v480.getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (String.class == 0) {
                // goto LABEL_418;
            }
            if (String.class == 0) {
                // goto LABEL_418;
            }
            v268 = env;
            if (String.valueOf == 0) {
                // goto LABEL_414;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            v485.m256i_i64[0] = v490;
            v484 = v490 ^ 0xBBC67078CC51FFE;
            if (((int)(NativeSupport.raw(66729, v487))) != 0) {
                // label LABEL_388:
                v268 = env;
                v396 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_418;
                }
                if (Integer.class == 0) {
                    // goto LABEL_418;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_418;
                }
                v400 = Integer.valueOf();
                v396[0] = v400;
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (Long.class == 0) {
                    // goto LABEL_418;
                }
                if (Long.class == 0) {
                    // goto LABEL_418;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_418;
                }
                v404 = Long.valueOf();
                v396[1] = v404;
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_418;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_418;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_418;
                }
                v408 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (Integer.class == 0) {
                    // goto LABEL_418;
                }
                if (self.intValue == 0) {
                    // goto LABEL_418;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (GlStateManager.class == 0) {
                    // goto LABEL_418;
                }
                if (GlStateManager.class == 0) {
                    // goto LABEL_418;
                }
                v268 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_418;
                }
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_418;
                }
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_418;
                }
                if (self. >= init>) {
                    // goto LABEL_418;
                }
                if (v355 != 0) {
                    super.<init>(&0);
                    Throw(v355);
                    // goto LABEL_418;
                }
                // label LABEL_416:
                v285 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_418;
                // label LABEL_486:
                v416 = NativeSupport.raw(a1);
                // goto LABEL_419;
                // goto LABEL_414;
            }
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            if (lookup == 0) {
                // goto LABEL_418;
            }
            v361 = Object.lookup();
            // goto LABEL_418;
            v268 = env;
            if (Class.class == 0) {
                // goto LABEL_414;
            }
            v363 = NativeSupport.raw(a1, 3, Class.class, 0);
            v268 = env;
            // label LABEL_414:
            v416 = NativeSupport.raw(a1);
            // label LABEL_419:
            v123 = env;
            if (IOException.class == 0) {
                // goto LABEL_463;
            }
            if ((NativeSupport.raw(a1, v416, IOException.class)) == 0) {
                // goto LABEL_465;
            }
            // label LABEL_421:
            if (((int)(NativeSupport.raw(66730, v487))) != 0) {
                // goto LABEL_190;
            }
            if (Object.class == 0) {
                // goto LABEL_449;
            }
            if (lookup == 0) {
                // goto LABEL_449;
            }
            v420 = Object.lookup();
            // goto LABEL_449;
            v203 = env;
            if (Class.class == 0) {
                // goto LABEL_464;
            }
            v422 = NativeSupport.raw(a1, 3, Class.class, 0);
            v203 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_464;
            }
            NativeSupport.raw(a1, v422, 0, MethodHandles.Lookup.class);
            v203 = env;
            if (String.class == 0) {
                // goto LABEL_464;
            }
            NativeSupport.raw(a1, v422, 1, String.class);
            v203 = env;
            if (MethodType.class == 0) {
                // goto LABEL_464;
            }
            NativeSupport.raw(a1, v422, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_449;
            }
            v429 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            // goto LABEL_449;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_449;
            }
            v228 = env;
            v474 = NativeSupport.raw(a1, "c");
            v420.findStatic();
            // goto LABEL_449;
            v203 = env;
            if (Class.class == 0) {
                // goto LABEL_464;
            }
            v434 = NativeSupport.raw(a1, 3, Class.class, 0, v474, v429);
            v203 = env;
            if (Object.class == 0) {
                // goto LABEL_464;
            }
            NativeSupport.raw(a1, v434, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_449;
            }
            v237 = env;
            if (Long.TYPE == 0) {
                // label LABEL_485:
                v451 = NativeSupport.raw(a1);
                // goto LABEL_450;
            }
            v440 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v434[1] = v440;
            v434[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_449;
            }
            v443 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            v203 = env;
            if (Object.class == 0) {
                // goto LABEL_464;
            }
            v445 = NativeSupport.raw(a1, 3, Object.class, 0, v434);
            v445[0] = v420;
            v445[1] = "N";
            v445[2] = v443;
            if (InternalUtil.class == 0) {
                // goto LABEL_449;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_449;
            }
            v487 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_449;
            }
            v487 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_449;
            }
            v250 = NewGlobalRef(v487);
            // goto LABEL_489;
            // label LABEL_487:
            v451 = NativeSupport.raw(a1);
            // label LABEL_450:
            v453 = env;
            if (IOException.class != 0) {
                if ((NativeSupport.raw(a1, v451, IOException.class)) != 0) {
                    // goto LABEL_452;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_454;
            NativeSupport.raw(a1, v363, 2, v366);
            if (methodType == 0) {
                // goto LABEL_418;
            }
            v370 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            // goto LABEL_418;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_418;
            }
            v279 = env;
            NativeSupport.raw(a1, aBxes);
            v361.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (Integer.class == 0) {
                // goto LABEL_418;
            }
            v285 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_486;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v268 = env;
            if (Class.class == 0) {
                // goto LABEL_414;
            }
            v379 = NativeSupport.raw(a1, 2, Class.class, 0);
            v379[0] = Integer.TYPE;
            v285 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_486;
            }
            v384 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v379[1] = v384;
            if (MethodType.class == 0) {
                // goto LABEL_418;
            }
            v386 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            v268 = env;
            v388 = NativeSupport.raw(a1, 3, Object.class, 0, v379, v370);
            v388[0] = v361;
            v388[1] = "a";
            v388[2] = v386;
            if (InternalUtil.class == 0) {
                // goto LABEL_418;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_418;
            }
            v487 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_418;
            }
            v487 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_418;
            }
            v394 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 66729, v394);
            // goto LABEL_388;
            // goto LABEL_414;
            // label LABEL_418:
            v416 = NativeSupport.exceptionOccurred();
            // goto LABEL_419;
            // label LABEL_415:
            v416 = NativeSupport.raw(a1);
            // goto LABEL_419;
            v351 = NativeSupport.exceptionOccurred();
        } else {
            v351 = NativeSupport.raw(a1);
        }
        v200 = env;
        if ((NativeSupport.raw(a1, v351, IOException.class)) != 0) {
            // goto LABEL_421;
        }
        // label LABEL_346:
        if ((v351 instanceof IOException) != 0) {
            // label LABEL_452:
            // label LABEL_467:
            v480 = v489;
            GlStateManager.glDeleteShader(v480);
            v463 = new IllegalArgumentException();
            if (v463 == 0) {
                return null;
            }
            if (v480 != 0) {
                v482 = v480.getName();
                if (v463 != 0) {
                    super.<init>(&0);
                    // goto LABEL_49;
                }
                // goto LABEL_459;
                return null;
            }
            // goto LABEL_459;
        }
        // label LABEL_454:
        // label LABEL_455:
        v480 = v489;
        GlStateManager.glDeleteShader(v480);
        if (v351 != 0) {
            // goto LABEL_54;
        }
        // label LABEL_459:
        // label LABEL_460:
        return null;
        // goto LABEL_348;
        v198 = NativeSupport.raw(a1);
        v200 = env;
        if ((NativeSupport.raw(a1, v198, IOException.class)) != 0) {
            // goto LABEL_189;
        }
        // goto LABEL_346;
        // label LABEL_348:
        NativeSupport.raw(a1);
        // goto LABEL_454;
        // goto LABEL_184;
        // goto LABEL_184;
        // label LABEL_155:
        v31 = NativeSupport.raw(a1);
        // goto LABEL_36;
        v31 = NativeSupport.raw(a1);
        // label LABEL_36:
        v34 = env;
        if (IOException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_54;
        }
        if ((NativeSupport.raw(a1, v31, IOException.class)) == 0) {
            // label LABEL_54:
            v47 = env;
            // goto LABEL_55;
        }
        if (((int)(NativeSupport.raw(66725, v487))) == 0) {
            v50 = Object.lookup();
            return null;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            return null;
            v50.findStatic();
            return null;
            v64 = new Class[3];
            v64[0] = Object.class;
            v64[1] = Long.TYPE;
            v64[2] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "N";
            v75[2] = v73;
            v487 = InternalUtil.invokeMethodHandle();
            v487 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 66725, v81);
        }
        v36 = new Object[3];
        v36[0] = v31;
        v41 = Long.valueOf();
        v36[1] = v41;
        v42 = Long.valueOf();
        v36[2] = v42;
        v46 = InternalUtil.invokeSpread();
        if (v46 != 0) {
            // label LABEL_49:
            v47 = env;
            // label LABEL_55:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_459;
    }

    // native EA: 0x46ef3f8b5220  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String h(Object[] arg0) {
            byte v7;
            long v11;
            long v18;
            long v22;
            long v30;
            long v35;
            long v37;
            long v50;
            long v54;
            long v55;
            long v57;
            long v62;
            long v70;
            long v75;
            long v77;
            long v81;
            long v87;
            long v88;
            long v94;
            long v96;
            long v97;
            long v98;
            long v100;
            long v102;

        v96 = 0;
        if (arg0 == 0) {
            // goto LABEL_27;
        }
        if (arg0.length <= 0) {
            // goto LABEL_30;
        }
        v7 = arg0[0] instanceof Map;
        if (v7 == 0) {
            // label LABEL_30:
            return null;
        }
        v11 = new C0E();
        if (v11 == 0) {
            return null;
        }
        if (v11 == 0) {
            // goto LABEL_27;
        }
        super.<init>();
        v96 = Objects.requireNonNull(v11);
        if (((int)(NativeSupport.raw(66731, v97))) == 0) {
            v30 = Object.lookup();
            v35 = env;
            NativeSupport.raw(a1, Void.class);
            v37 = new Class[2];
            v37[0] = Object.class;
            v37[1] = Object.class;
            v102 = MethodType.methodType();
            v50 = new Class[2];
            v50[0] = String.class;
            v50[1] = Number.class;
            v88 = (int)(((int)(v50 >>> 32)) >>> 32);
            v54 = MethodType.methodType();
            return null;
            v88 = 5;
            v55 = MethodHandleNatives.linkMethodHandleConstant();
            v57 = new Class[2];
            v57[0] = String.class;
            v57[1] = Integer.class;
            v98 = MethodType.methodType();
            return null;
            v62 = new Class[6];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v62[3] = MethodType.class;
            v62[4] = MethodHandle.class;
            v62[5] = MethodType.class;
            v70 = MethodType.methodType();
            return null;
            v100 = v30.findStatic();
            return null;
            v75 = new Class[1];
            v75[0] = C0E.class;
            v77 = MethodType.methodType();
            v81 = new Object[6];
            v81[0] = v30;
            v81[1] = "accept";
            v81[2] = v77;
            v81[3] = v102;
            v81[4] = v55;
            v81[5] = v98;
            v97 = InternalUtil.invokeMethodHandle();
            v97 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(a1, 66731, v87);
        }
        v18 = new Object[1];
        v18[0] = v11;
        v22 = InternalUtil.invokeSpread();
        if (arg0[0] == 0) {
            // label LABEL_27:
            // goto LABEL_30;
        }
        arg0[0].forEach(v22);
        if (v11 != 0) {
            v94 = v11.toString();
            return null;
        }
        // goto LABEL_27;
    }

    // native EA: 0x46ef3f8b6290  (([Ljava/lang/Object;)La/jQ;)
    // lift confidence: low
    private static jQ q(Object[] arg0) {
            byte v7;
            long v14;
            int v15;
            byte v18;
            long v25;
            int v26;
            long v28;
            long v32;
            long v36;
            long v40;
            long v44;
            long v49;
            long v52;
            long v53;
            long v55;
            long v63;
            long v67;
            long v71;
            long v81;
            long v85;
            long v87;
            long v91;
            long v93;
            long v100;
            long v106;
            long v116;
            long v118;
            long v124;
            long v126;
            long v130;
            long v134;
            long v138;
            long v147;
            long v151;
            long v153;
            long v165;
            long v167;
            long v173;
            long v178;
            long v189;
            long v191;
            long v197;
            long v207;
            long v211;
            long v217;
            long v219;
            long v224;
            long v234;
            long v235;
            long v236;
            long v237;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;

        if (arg0 == 0) {
            // goto LABEL_153;
        }
        if (arg0.length <= 0) {
            // goto LABEL_154;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_155:
            // label LABEL_156:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_153;
        }
        v237 = arg0[0].longValue();
        v14 = QV.a ^ v237;
        v15 = v14 ^ 0xEEE1A0E5;
        v237 = (int)(((v14 ^ 0x7628EEE1A0E5) >> 32) >>> 32);
        v237 = 1;
        if ((((int)v237) >= arg0.length) || (((int)v237) < 0)) {
            // label LABEL_154:
            // goto LABEL_156;
        }
        v236 = arg0[v237];
        v18 = v236 instanceof String;
        if (v18 == 0) {
            // goto LABEL_155;
        }
        v236 = e0.i(v236);
        if (v236 == 0) {
            // goto LABEL_153;
        }
        v236 = v236.e();
        v25 = new jQ();
        if (v25 == 0) {
            return null;
        }
        v26 = HIWORD(v15);
        v243 = (v14 ^ 0x7628EEE1A0E5) >> 32;
        v242 = (int)v15;
        if (((int)(NativeSupport.raw(66732, v235))) == 0) {
            v165 = Object.lookup();
            return null;
            v167 = new Class[3];
            v167[0] = MethodHandles.Lookup.class;
            v167[1] = String.class;
            v167[2] = MethodType.class;
            v173 = MethodType.methodType();
            return null;
            v240 = v165.findStatic();
            return null;
            v178 = new Class[2];
            v178[0] = Integer.TYPE;
            v178[1] = Long.TYPE;
            v189 = MethodType.methodType();
            v191 = new Object[3];
            v191[0] = v165;
            v191[1] = "u";
            v191[2] = v189;
            v235 = InternalUtil.invokeMethodHandle();
            v235 = InternalUtil.spreadOf();
            v197 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(a1, 66732, v197);
        }
        v28 = new Object[2];
        v32 = Integer.valueOf();
        v28[0] = v32;
        v36 = Long.valueOf();
        v28[1] = v36;
        v40 = InternalUtil.invokeSpread();
        return null;
        if (v40 == 0) {
            // goto LABEL_153;
        }
        v40[0] = /*value unresolved*/ null;
        v44 = (int)v15;
        v49 = Integer.valueOf(v44);
        if (((int)v15) == 0) {
            // goto LABEL_153;
        }
        // [invalid target] (int)v15[0] = /*value unresolved*/ null;
        if (v236 == 0) {
            // goto LABEL_153;
        }
        v236[0] = /*value unresolved*/ null;
        v52 = HIWORD(v15);
        v53 = Integer.valueOf(v52);
        if ((HIWORD(v15)) == 0) {
            // goto LABEL_153;
        }
        HIWORD(v15)[0] = /*value unresolved*/ null;
        v55 = Integer.valueOf(v243);
        if (v243 == 0) {
            // goto LABEL_153;
        }
        v243[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(66733, v235))) == 0) {
            v240 = Object.lookup();
            v234 = new Class[3];
            v234[0] = MethodHandles.Lookup.class;
            v234[1] = String.class;
            v234[2] = MethodType.class;
            v241 = MethodType.methodType();
            v241 = v240.findStatic();
            v207 = new Class[2];
            v211 = env;
            NativeSupport.raw(a1, v207, 0, Integer.TYPE);
            v207[1] = Long.TYPE;
            v217 = MethodType.methodType();
            v219 = new Object[3];
            v219[0] = v240;
            v219[1] = "u";
            v219[2] = v217;
            v235 = InternalUtil.invokeMethodHandle();
            v235 = InternalUtil.spreadOf();
            v224 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(a1, 66733, v224);
        }
        v234 = new Object[2];
        v63 = Integer.valueOf();
        v234[0] = v63;
        v67 = Long.valueOf();
        v234[1] = v67;
        v71 = InternalUtil.invokeSpread();
        if (v71 == 0) {
            // goto LABEL_153;
        }
        v71[0] = /*value unresolved*/ null;
        v81 = Integer.valueOf(v242);
        if (v242 == 0) {
            // goto LABEL_153;
        }
        v242[0] = /*value unresolved*/ null;
        if (v236 == 0) {
            // goto LABEL_153;
        }
        v236[0] = /*value unresolved*/ null;
        v85 = Integer.valueOf(v26);
        if (v26 == 0) {
            // goto LABEL_153;
        }
        v26[0] = /*value unresolved*/ null;
        v87 = Integer.valueOf(v243);
        if (v243 == 0) {
            // goto LABEL_153;
        }
        v243[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(66734, v235))) == 0) {
            v91 = Object.lookup();
            return null;
            v93 = new Class[3];
            v93[0] = MethodHandles.Lookup.class;
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v100 = MethodType.methodType();
            v243 = v91.findStatic();
            return null;
            v106 = new Class[2];
            v106[0] = Integer.TYPE;
            v106[1] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v91;
            v118[1] = "u";
            v118[2] = v116;
            v235 = InternalUtil.invokeMethodHandle();
            v235 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(a1, 66734, v124);
        }
        v126 = new Object[2];
        v130 = Integer.valueOf();
        v126[0] = v130;
        v134 = Long.valueOf();
        v126[1] = v134;
        v138 = InternalUtil.invokeSpread();
        v239 = 4;
        if (v138 == 0) {
            // goto LABEL_153;
        }
        v138[0] = /*value unresolved*/ null;
        v147 = Integer.valueOf(v242);
        if (v242 == 0) {
            // goto LABEL_153;
        }
        v242[0] = /*value unresolved*/ null;
        if (v236 == 0) {
            // goto LABEL_153;
        }
        v236[0] = /*value unresolved*/ null;
        v151 = Integer.valueOf(v26);
        if (v26 == 0) {
            // goto LABEL_153;
        }
        v26[0] = /*value unresolved*/ null;
        v153 = Integer.valueOf(v243);
        if (v243 == 0) {
            // label LABEL_153:
            // goto LABEL_156;
        }
        v243[0] = /*value unresolved*/ null;
        if (v25 != 0) {
            super.<init>(QV.q(v243), QV.q(v243), QV.q(v243));
            return null;
        }
        // goto LABEL_153;
    }

    // native EA: 0x46ef3f8b9130  (([Ljava/lang/Object;)Ljava/util/Map;)
    // lift confidence: low
    private static Map q(Object[] arg0) {
            byte v10;
            long v17;
            long v23;
            byte v28;
            long v34;
            long v39;
            long v43;
            long v48;
            long v50;
            long v52;
            long v57;
            long v58;
            long v62;
            long v63;
            long v67;
            long v69;
            long v76;
            long v81;
            long v90;
            long v92;
            long v98;
            long v100;
            long v105;
            long v107;
            long v118;
            long v122;
            long v124;
            long v125;
            long v127;
            long v130;
            long v138;
            long v143;
            long v146;
            long v150;
            long v156;
            long v158;
            long v163;
            long v164;
            long v165;
            long v166;
            long v168;
            long v170;
            long v172;

        v166 = 1;
        if (arg0 == 0) {
            // goto LABEL_78;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_79;
        }
        v10 = arg0[1] instanceof Integer;
        if (v10 == 0) {
            // goto LABEL_57;
        }
        if (arg0[1] == 0) {
            // goto LABEL_78;
        }
        v165 = arg0[1].intValue();
        v166 = 0;
        if (arg0 == 0) {
            // goto LABEL_78;
        }
        if ((((int)v166) >= arg0.length) || (((int)v166) < 0)) {
            // goto LABEL_3;
        }
        v165 = arg0[v166];
        if ((v165 instanceof Integer) == 0) {
            // goto LABEL_59;
        }
        if (v165 == 0) {
            // goto LABEL_78;
        }
        v165 = v165.intValue();
        v17 = (int)v165;
        v166 = 3;
        if (arg0 == 0) {
            // goto LABEL_78;
        }
        if ((((int)v166) >= arg0.length) || (((int)v166) < 0)) {
            // goto LABEL_3;
        }
        v165 = arg0[v166];
        if ((v165 instanceof Integer) == 0) {
            // goto LABEL_59;
        }
        if (v165 == 0) {
            // goto LABEL_78;
        }
        v165 = v165.intValue();
        v166 = 48;
        v165 = (int)v165;
        v164 = (((int)v165) | (v17 << 32)) | ((int)(v165 << 16));
        v23 = v164 ^ QV.a;
        v165 = 2;
        if ((((int)v165) >= arg0.length) || (((int)v165) < 0)) {
            // goto LABEL_3;
        }
        v164 = arg0[v165];
        if ((v164 instanceof C0E) == 0) {
            // label LABEL_59:
            // goto LABEL_58;
        }
        v166 = 4;
        if ((((int)v166) >= arg0.length) || (((int)v166) < 0)) {
            // goto LABEL_3;
        }
        v165 = arg0[v166];
        v28 = v165 instanceof String;
        if (v28 == 0) {
            // label LABEL_57:
            // label LABEL_58:
            // goto LABEL_79;
        }
        if (v164 == 0) {
            // goto LABEL_78;
        }
        v164 = v164.Q(v165);
        if (v164 == 0) {
            v164 = Map.of();
            return null;
            v48 = NativeSupport.exceptionOccurred();
            v50 = env;
            if (IllegalStateException.class != 0) {
                if ((NativeSupport.raw(a1, v48, IllegalStateException.class)) != 0) {
                    if (((int)(NativeSupport.raw(66735, v163))) == 0) {
                        v67 = Object.lookup();
                        return null;
                        v69 = new Class[3];
                        v69[0] = MethodHandles.Lookup.class;
                        v69[1] = String.class;
                        v69[2] = MethodType.class;
                        v76 = MethodType.methodType();
                        return null;
                        v67.findStatic();
                        return null;
                        v81 = new Class[3];
                        v81[0] = Object.class;
                        v81[1] = Long.TYPE;
                        v81[2] = Long.TYPE;
                        v90 = MethodType.methodType();
                        v92 = new Object[3];
                        v92[0] = v67;
                        v92[1] = "N";
                        v92[2] = v90;
                        v163 = InternalUtil.invokeMethodHandle();
                        v163 = InternalUtil.spreadOf();
                        v98 = NewGlobalRef(v163);
                        v163 = sub_46EF4360ED20(a1, 66735, v98);
                    }
                    v52 = new Object[3];
                    v52[0] = v48;
                    v57 = Long.valueOf();
                    v52[1] = v57;
                    v58 = Long.valueOf();
                    v52[2] = v58;
                    v62 = InternalUtil.invokeSpread();
                    if (v62 != 0) {
                        v63 = env;
                        // label LABEL_84:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_78:
                    // label LABEL_79:
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v63 = env;
            // goto LABEL_84;
        }
        v34 = new LinkedHashMap();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_78;
        }
        super.<init>();
        if (v164 == 0) {
            // goto LABEL_78;
        }
        v164 = v164.O();
        if (((int)(NativeSupport.raw(66736, v163))) == 0) {
            v100 = Object.lookup();
            v105 = env;
            NativeSupport.raw(a1, Void.class);
            v107 = new Class[1];
            v107[0] = Object.class;
            v172 = MethodType.methodType();
            v118 = new Class[2];
            v118[0] = Map.class;
            v122 = env;
            NativeSupport.raw(a1, v118, 1);
            v158 = (int)(((int)(v118 >>> 32)) >>> 32);
            v124 = MethodType.methodType();
            v158 = 6;
            v125 = MethodHandleNatives.linkMethodHandleConstant();
            v127 = new Class[1];
            v127[0] = Map.Entry.class;
            v168 = MethodType.methodType();
            return null;
            v130 = new Class[6];
            v130[0] = MethodHandles.Lookup.class;
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v130[3] = MethodType.class;
            v130[4] = MethodHandle.class;
            v130[5] = MethodType.class;
            v138 = MethodType.methodType();
            return null;
            v170 = v100.findStatic();
            return null;
            v143 = new Class[1];
            v143[0] = Map.class;
            v146 = MethodType.methodType();
            v150 = new Object[6];
            v150[0] = v100;
            v150[1] = "accept";
            v150[2] = v146;
            v150[3] = v172;
            v150[4] = v125;
            v150[5] = v168;
            v163 = InternalUtil.invokeMethodHandle();
            v163 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(a1, 66736, v156);
        }
        v39 = new Object[1];
        v39[0] = v34;
        v43 = InternalUtil.invokeSpread();
        if (v164 != 0) {
            v164.forEach(v43);
            return null;
        }
        // goto LABEL_78;
    }

    // native EA: 0x46ef3f8bae90  (([Ljava/lang/Object;)Lcom/mojang/blaze3d/opengl/GlShaderModule;)
    // lift confidence: low
    static GlShaderModule c(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            byte v41;
            byte v50;
            long v54;
            long v55;
            long v59;
            long v65;
            long v67;
            long v70;
            long v76;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v101;
            long v102;
            long v105;
            long v108;
            long v114;
            long v115;
            long v119;
            byte v120;
            long v122;
            long v123;
            long v125;
            long v132;
            long v137;
            long v142;
            long v144;
            long v147;
            long v149;
            long v155;
            long v157;
            long v159;
            long v164;
            long v165;
            long v169;
            long v170;
            long v174;
            long v176;
            long v183;
            long v188;
            long v197;
            long v199;
            long v205;
            long v208;
            long v211;
            long v212;
            long v213;
            long v214;
            long v219;

        v214 = 1;
        if (arg0 == 0) {
            // goto LABEL_170;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_171;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_70;
        }
        if (arg0[1] == 0) {
            // goto LABEL_170;
        }
        v213 = arg0[1].longValue();
        v214 = 0;
        if ((((int)v214) >= arg0.length) || (((int)v214) < 0)) {
            // goto LABEL_3;
        }
        v213 = arg0[v214];
        if ((v213 instanceof Identifier) == 0) {
            // label LABEL_72:
            // goto LABEL_71;
        }
        v21 = QV.a ^ v213;
        if (((int)(NativeSupport.raw(66737, v211))) == 0) {
            v65 = Object.lookup();
            return null;
            v67 = new Class[3];
            v70 = env;
            NativeSupport.raw(a1, v67, 0, MethodHandles.Lookup.class);
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v76 = MethodType.methodType();
            v219 = v65.findStatic();
            return null;
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "N";
            v90[2] = v88;
            v211 = InternalUtil.invokeMethodHandle();
            v211 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v211);
            v211 = sub_46EF4360ED20(a1, 66737, v96);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v38 = new DI();
        if (v38 == 0) {
            return null;
        }
        if ((2 >= arg0.length) || (2 < 0)) {
            // goto LABEL_3;
        }
        v41 = arg0[2] instanceof ShaderType;
        if (v41 == 0) {
            // label LABEL_70:
            // label LABEL_71:
            // goto LABEL_171;
        }
        if (v38 == 0) {
            // goto LABEL_170;
        }
        super.<init>(v213);
        if (QV.Z == 0) {
            // goto LABEL_170;
        }
        v213 = QV.Z.get(v38);
        if ((v213 instanceof GlShaderModule) == 0) {
            // goto LABEL_72;
        }
        if ((v33 == 0) || (v213 == 0)) {
            return null;
        }
        v213 = 3;
        if ((((int)v213) >= arg0.length) || (((int)v213) < 0)) {
            // label LABEL_101:
            v101 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                v102 = NativeSupport.raw(a1);
                // label LABEL_105:
                v105 = env;
                if (IllegalStateException.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_203:
                    v170 = env;
                    // goto LABEL_204;
                }
                if ((NativeSupport.raw(a1, v102, IllegalStateException.class)) == 0) {
                    v120 = v102 instanceof IllegalStateException;
                    // goto LABEL_157;
                }
                if (((int)(NativeSupport.raw(66739, v211))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_126;
                    }
                    if (lookup == 0) {
                        // goto LABEL_126;
                    }
                    v122 = Object.lookup();
                    // goto LABEL_126;
                    v59 = env;
                    if (Class.class == 0) {
                        // goto LABEL_154;
                    }
                    v125 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v59 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_154;
                    }
                    NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
                    v59 = env;
                    if (String.class == 0) {
                        // goto LABEL_154;
                    }
                    NativeSupport.raw(a1, v125, 1, String.class);
                    v59 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_154;
                    }
                    NativeSupport.raw(a1, v125, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_126;
                    }
                    v132 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                    // goto LABEL_126;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_126;
                    }
                    v54 = env;
                    if (self.findStatic == 0) {
                        // label LABEL_205:
                        v123 = NativeSupport.raw(a1);
                        // goto LABEL_155;
                    }
                    v208 = NativeSupport.raw(a1, "c");
                    v219 = v122.findStatic();
                    // goto LABEL_126;
                    v59 = env;
                    if (Class.class == 0) {
                        // goto LABEL_154;
                    }
                    v137 = NativeSupport.raw(a1, 3, Class.class, 0, v208, v132, MethodHandles.Lookup.class, v211);
                    v59 = env;
                    if (Object.class == 0) {
                        // goto LABEL_154;
                    }
                    NativeSupport.raw(a1, v137, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_126;
                    }
                    v142 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_207:
                        v123 = NativeSupport.raw(a1);
                        // goto LABEL_155;
                    }
                    v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v137[1] = v144;
                    v137[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_126;
                    }
                    v147 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                    v59 = env;
                    if (Object.class == 0) {
                        // label LABEL_154:
                        v123 = NativeSupport.raw(a1);
                        // goto LABEL_155;
                    }
                    v149 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
                    v149[0] = v122;
                    v149[1] = "N";
                    v149[2] = v147;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_126;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_126;
                    }
                    v211 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_126;
                    }
                    v211 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                    v155 = NewGlobalRef(v211);
                    v211 = sub_46EF4360ED20(a1, 66739, v155);
                }
                v59 = env;
                v108 = NativeSupport.raw(a1, 3, Object.class, 0);
                v108[0] = v102;
                if (Long.class == 0) {
                    // goto LABEL_126;
                }
                if (Long.class == 0) {
                    // goto LABEL_126;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_126;
                }
                v114 = Long.valueOf();
                v108[1] = v114;
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                v115 = Long.valueOf();
                v108[2] = v115;
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_126;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_126;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_126;
                }
                v119 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                if (v119 != 0) {
                    // goto LABEL_120;
                }
                // goto LABEL_206;
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // label LABEL_103:
            v102 = NativeSupport.exceptionOccurred();
            // goto LABEL_105;
        }
        v212 = arg0[v213];
        if (ShaderDefines.class == 0) {
            // goto LABEL_103;
        }
        v50 = v212 instanceof ShaderDefines;
        if (v50 == 0) {
            // goto LABEL_101;
        }
        if (ShaderDefines.class == 0) {
            // goto LABEL_103;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_103;
        }
        if (v212 == 0) {
            // goto LABEL_101;
        }
        v212 = (int)(v212.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (((int)v212) != 0) {
            return null;
        }
        v54 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_205;
        }
        v55 = NativeSupport.raw(a1, IllegalArgumentException.class);
        if (v55 == 0) {
            // goto LABEL_126;
        }
        if (String.class == 0) {
            // goto LABEL_126;
        }
        if (String.class == 0) {
            // goto LABEL_126;
        }
        v59 = env;
        if (String.valueOf == 0) {
            // goto LABEL_154;
        }
        v214 = NativeSupport.raw(a1, String.class, String.valueOf, v213);
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_126;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_126;
        }
        if (v55 == 0) {
            // label LABEL_206:
            v142 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_126;
            // goto LABEL_207;
        }
        super.<init>(&0);
        // label LABEL_120:
        Throw(v55);
        // label LABEL_126:
        v123 = NativeSupport.exceptionOccurred();
        // label LABEL_155:
        v157 = env;
        if (IllegalStateException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        v120 = NativeSupport.raw(a1, v123, IllegalStateException.class);
        // label LABEL_157:
        if (v120 == 0) {
            // goto LABEL_203;
        }
        if (((int)(NativeSupport.raw(66740, v211))) == 0) {
            v174 = Object.lookup();
            return null;
            v176 = new Class[3];
            v176[0] = MethodHandles.Lookup.class;
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v183 = MethodType.methodType();
            return null;
            v174.findStatic();
            return null;
            v188 = new Class[3];
            v188[0] = Object.class;
            v188[1] = Long.TYPE;
            v188[2] = Long.TYPE;
            v197 = MethodType.methodType();
            v199 = new Object[3];
            v199[0] = v174;
            v199[1] = "N";
            v199[2] = v197;
            v211 = InternalUtil.invokeMethodHandle();
            v211 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v211);
            v211 = sub_46EF4360ED20(a1, 66740, v205);
        }
        v159 = new Object[3];
        v159[0] = v123;
        v164 = Long.valueOf();
        v159[1] = v164;
        v165 = Long.valueOf();
        v159[2] = v165;
        v169 = InternalUtil.invokeSpread();
        if (v169 != 0) {
            v170 = env;
            // label LABEL_204:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_170;
    }

    // native EA: 0x46ef3f8bd340  (([Ljava/lang/Object;)V)
    // lift confidence: low
    static void y(Object[] arg0) {
            byte v7;
            long v10;
            long v16;
            long v21;
            long v22;
            long v23;
            long v27;
            long v33;
            long v35;
            int v38;
            byte v41;
            long v43;
            long v60;
            long v62;
            long v65;
            long v71;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v111;
            long v112;
            long v115;
            long v117;
            long v123;
            long v124;
            long v128;
            long v131;
            long v133;
            long v140;
            long v145;
            long v148;
            long v156;
            long v158;
            long v164;
            long v169;
            long v170;

        if (arg0 == 0) {
            // goto LABEL_126;
        }
        if (arg0.length <= 0) {
            // goto LABEL_127;
        }
        if (Long.class == 0) {
            // goto LABEL_129;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_60:
            // goto LABEL_127;
        }
        if (Long.class == 0) {
            // goto LABEL_129;
        }
        if (self.longValue == 0) {
            // goto LABEL_129;
        }
        if (arg0[0] == 0) {
            // goto LABEL_126;
        }
        v10 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (QV.class == 0) {
            // goto LABEL_129;
        }
        if (QV.a == 0) {
            // goto LABEL_129;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (((int)(NativeSupport.raw(66741, v169))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_129;
            }
            if (lookup == 0) {
                // goto LABEL_129;
            }
            v60 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            // goto LABEL_129;
            if (Class.class == 0) {
                // goto LABEL_129;
            }
            v62 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_129;
            }
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_129;
            }
            v62[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_129;
            }
            v62[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_129;
            }
            v71 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_129;
            }
            if (self.findStatic == 0) {
                // goto LABEL_129;
            }
            v170 = v60.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            // goto LABEL_129;
            if (Class.class == 0) {
                // goto LABEL_129;
            }
            v74 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_129;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_129;
            }
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_129;
            }
            v83 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            if (Object.class == 0) {
                // goto LABEL_129;
            }
            v85 = new Object[3];
            v85[0] = v60;
            v85[1] = "N";
            v85[2] = v83;
            if (InternalUtil.class == 0) {
                // goto LABEL_129;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_129;
            }
            v169 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_129;
            }
            v169 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            v91 = NewGlobalRef(v169);
            v169 = sub_46EF4360ED20(a1, 66741, v91);
        }
        if (Object.class == 0) {
            // goto LABEL_129;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_129;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_129;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        v22 = v10 ^ QV.a;
        v23 = Long.valueOf();
        v16[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_129;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_129;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (QV.class == 0) {
            // goto LABEL_129;
        }
        if (QV.Z == 0) {
            // goto LABEL_129;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (Map.class == 0) {
            // goto LABEL_129;
        }
        if (self.values == 0) {
            // goto LABEL_129;
        }
        if (QV.Z == 0) {
            // goto LABEL_126;
        }
        v33 = QV.Z.values();
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (Collection.class == 0) {
            // goto LABEL_129;
        }
        if (self.iterator == 0) {
            // goto LABEL_129;
        }
        if (v33 == 0) {
            // goto LABEL_126;
        }
        v35 = v33.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (Iterator.class == 0) {
            // goto LABEL_129;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_129;
            }
            if (v35 == 0) {
                // goto LABEL_126;
            }
            v41 = v35.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            if (v41 == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_129;
            }
            v43 = v35.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            if (GlShaderModule.class == 0) {
                // goto LABEL_129;
            }
            if ((v43 instanceof GlShaderModule) == 0) {
                // goto LABEL_60;
            }
            if (v22 <= 0x3583303DE5E317FB) {
                // goto LABEL_44;
            }
            // label LABEL_49:
            if (v27 == 0) {
                if (v22 > 0x98A6B83B426274FB) {
                    break;
                }
                if (0 < 0xFF) {
                    // goto LABEL_129;
                }
                // label LABEL_44:
                if (0 == 0) {
                    // goto LABEL_129;
                }
                if (GlShaderModule.class == 0) {
                    // goto LABEL_111;
                }
                if (self.close == 0) {
                    // goto LABEL_111;
                }
                if (v43 == 0) {
                    v111 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_111:
                        v112 = NativeSupport.exceptionOccurred();
                    } else {
                        v112 = NativeSupport.raw(a1);
                    }
                    v115 = env;
                    if (IllegalStateException.class != 0) {
                        if ((NativeSupport.raw(a1, v112, IllegalStateException.class)) != 0) {
                            if (((int)(NativeSupport.raw(66742, v169))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_129;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_129;
                                }
                                v131 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_129;
                                }
                                // goto LABEL_129;
                                if (Class.class == 0) {
                                    // goto LABEL_129;
                                }
                                v133 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_129;
                                }
                                v133[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_129;
                                }
                                v133[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_129;
                                }
                                v133[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_129;
                                }
                                v140 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_129;
                                }
                                // goto LABEL_129;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_129;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_129;
                                }
                                v131.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_129;
                                }
                                // goto LABEL_129;
                                if (Class.class == 0) {
                                    // goto LABEL_129;
                                }
                                v145 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_129;
                                }
                                v148 = env;
                                NativeSupport.raw(a1, v145, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_129;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_129;
                                }
                                v145[1] = Long.TYPE;
                                v145[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_129;
                                }
                                v156 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_129;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_129;
                                }
                                v158 = new Object[3];
                                v158[0] = v131;
                                v158[1] = "N";
                                v158[2] = v156;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_129;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_129;
                                }
                                v169 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_129;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_129;
                                }
                                v169 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_129;
                                }
                                v164 = NewGlobalRef(v169);
                                v169 = sub_46EF4360ED20(a1, 66742, v164);
                            }
                            v117 = new Object[3];
                            v117[0] = v112;
                            v123 = Long.valueOf();
                            v117[1] = v123;
                            v124 = Long.valueOf();
                            v117[2] = v124;
                            v128 = InternalUtil.invokeSpread();
                            if (v128 == 0) {
                                // goto LABEL_126;
                            }
                            Throw(v128);
                            // goto LABEL_129;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v112);
                    // goto LABEL_129;
                }
                v43.close();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                // goto LABEL_49;
            }
            if ((0 + 1) >= 0x100) {
            } else {
                v38 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_129;
            }
        }
        if (QV.class == 0) {
            // goto LABEL_129;
        }
        if (QV.Z == 0) {
            // goto LABEL_129;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_129;
        }
        if (Map.class == 0) {
            // goto LABEL_129;
        }
        if (self.clear == 0) {
            // goto LABEL_129;
        }
        if (QV.Z != 0) {
            QV.Z.clear();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            if (QV.w == 0) {
                // goto LABEL_129;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            if (QV.w != 0) {
                QV.w.clear();
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                if (QV.M == 0) {
                    // goto LABEL_129;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                if (QV.M != 0) {
                    QV.M.clear();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_129;
                    }
                    if (QV.e == 0) {
                        // goto LABEL_129;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_129;
                    }
                    if (QV.e != 0) {
                        QV.e.clear();
                        CNE.M();
                        // goto LABEL_129;
                    }
                }
            }
        }
        // label LABEL_126:
        // label LABEL_127:
        // label LABEL_129:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f8bef20  (([Ljava/lang/Object;)V)
    // lift confidence: low
    static void o(Object[] arg0) {
            byte v10;
            int v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            int v47;
            long v51;
            long v52;
            long v54;
            long v59;
            long v61;
            long v64;
            long v70;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v92;
            long v94;
            int v97;
            int v98;
            long v102;
            long v103;
            long v104;
            long v105;
            long v114;
            long v117;
            long v118;
            long v120;
            long v125;
            long v126;
            long v130;
            long v132;
            long v134;
            long v141;
            long v146;
            long v155;
            long v157;
            long v163;
            long v164;
            long v168;
            int v171;
            int v172;
            long v178;
            long v180;
            long v184;
            long v185;
            long v186;
            long v187;

        v184.m256i_i64[0] = arg0;
        v184.m256i_i64[1] = arg0;
        v184.m256i_i32[4] = 3;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 3) {
            // goto LABEL_5;
        }
        v184.m256i_i64[1] = arg0[3];
        v10 = arg0[3] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (v184.m256i_i64[1] == 0) {
            // goto LABEL_198;
        }
        v184.m256i_i64[1] = v184.m256i_i64[1].longValue();
        v13 = *v184.m256i_i8;
        v184.m256i_i64[1] = v184.m256i_i64[0];
        v184.m256i_i32[4] = 0;
        if (v184.m256i_i64[0] == 0) {
            // goto LABEL_198;
        }
        if ((v184.m256i_i32[4] >= v13.length) || (v184.m256i_i32[4] < 0)) {
            // goto LABEL_70;
        }
        v184.m256i_i64[1] = v13[0];
        if ((v184.m256i_i64[1] instanceof GlProgram) == 0) {
            // goto LABEL_71;
        }
        v184.m256i_i64[0] = QV.a;
        v20 = v184.m256i_i64[0] ^ (*((v13) + 1));
        v184.m256i_i64[0] = 0x922A64C7AF2C0DA6;
        v184.m256i_i64[1] = v20;
        if (((int)(NativeSupport.raw(66743, v186))) == 0) {
            v59 = Object.lookup();
            return;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v70 = MethodType.methodType();
            v187 = v59.findStatic();
            return;
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v59;
            v84[1] = "N";
            v84[2] = v82;
            v186 = InternalUtil.invokeMethodHandle();
            v186 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v186);
            v186 = sub_46EF4360ED20(a1, 66743, v90);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v184.m256i_i64[0] = v32;
        v184.m256i_i64[1] = QV.w;
        v184.m256i_i64[2] = arg0;
        v184.m256i_i32[6] = 1;
        if ((v184.m256i_i32[6] >= arg0.length) || (v184.m256i_i32[6] < 0)) {
            // goto LABEL_70;
        }
        v184.m256i_i64[2] = arg0[length];
        if (v184.m256i_i64[1] == 0) {
            // goto LABEL_198;
        }
        v184.m256i_i64[1] = v184.m256i_i64[1].get(v184.m256i_u64[2]);
        if ((v184.m256i_i64[1] instanceof CFT) == 0) {
            // goto LABEL_71;
        }
        v184.m256i_i64[0] = QV.w;
        v184.m256i_i64[1] = arg0;
        v184.m256i_i32[4] = 2;
        if ((v184.m256i_i32[4] >= arg0.length) || (v184.m256i_i32[4] < 0)) {
            // label LABEL_70:
            // goto LABEL_199;
        }
        v184.m256i_i64[1] = arg0[length];
        if (v184.m256i_i64[0] != 0) {
            v184.m256i_i64[0] = v184.m256i_i64[0].get(v184.m256i_u64[1]);
            if ((v184.m256i_i64[0] instanceof CFT) != 0) {
                v184.m256i_i64[0] = v184.m256i_i64[1];
                if (v184.m256i_i64[0] == 0) {
                    // goto LABEL_53;
                }
                if (v184.m256i_i64[1] == 0) {
                    v184.m256i_i64[0] = v184.m256i_i64[0];
                    if (v20 <= 0) {
                        // label LABEL_53:
                        *(v184.m256i_u64[1]) = (long)v184.m256i_i64[0];
                        v184.m256i_i64[3] = v20;
                        if (v20 >= 0) {
                            v47 = -(v20 != 0);
                        }
                        v184.m256i_i32[4] = v47;
                        if (v47 < 0) {
                            if (v184.m256i_i64[0] != 0) {
                                if (v184.m256i_i64[0] == 0) {
                                    // label LABEL_98:
                                    v184.m256i_i64[0] = v184.m256i_i64[1];
                                    v92 = env;
                                    if (IllegalArgumentException.class == 0) {
                                        v104 = NativeSupport.raw(a1);
                                        // goto LABEL_179;
                                    }
                                    v94 = NativeSupport.raw(a1, IllegalArgumentException.class);
                                    v184.m256i_i64[1] = v94;
                                    if (v94 == 0) {
                                        v104 = NativeSupport.exceptionOccurred();
                                        v105 = env;
                                        // label LABEL_139:
                                        if ((NativeSupport.raw(a1, v104, IllegalArgumentException.class)) != 0) {
                                            // goto LABEL_140;
                                        }
                                        // goto LABEL_179;
                                    }
                                    *(v184.m256i_u64[2]) = (long)v94;
                                    if (self. >= init>) {
                                        // goto LABEL_136;
                                    }
                                    if (v184.m256i_i64[2] != 0) {
                                        super.<init>(v184.m256i_u64[3]);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_136;
                                        }
                                        v184.m256i_i32[4] = 2;
                                        if (Object.class == 0) {
                                            // goto LABEL_136;
                                        }
                                        v184.m256i_i64[2] = new Object[v184.m256i_u32[4]];
                                        if (v184.m256i_i64[2] == 0) {
                                            // goto LABEL_136;
                                        }
                                        *(v184.m256i_u64[2]) = *(v184.m256i_u64[1]);
                                        v97 = *(v184.m256i_u64[2]);
                                        v184.m256i_i64[1] = v184.m256i_i64[3];
                                        v184.m256i_i64[2] = v184.m256i_i64[3];
                                        v185 = 1;
                                        v184.m256i_i64[3] = v185;
                                        if (v184.m256i_i64[1] != 0) {
                                            *((v97) + 1)[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_136;
                                            }
                                            *(v184.m256i_u64[1]) = *v184.m256i_i8;
                                            v98 = *(v184.m256i_u64[1]);
                                            v184.m256i_i64[0] = v184.m256i_i64[2];
                                            v184.m256i_i64[1] = v184.m256i_i64[2];
                                            v184.m256i_i32[6] = 0;
                                            v184.m256i_i64[2] = v184.m256i_i64[3];
                                            v184.m256i_i64[3] = v98;
                                            if (v184.m256i_i64[0] != 0) {
                                                *((v98) + 1)[0] = /*value unresolved*/ null;
                                                v102 = env;
                                                if (QV.A == 0) {
                                                    v103 = NativeSupport.raw(a1);
                                                    // goto LABEL_213;
                                                }
                                                v184.m256i_i64[0] = NativeSupport.raw(a1, QV.class, QV.A, v184);
                                                if (v184.m256i_i64[0] != 0) {
                                                    Throw();
                                                } else {
                                                    v178 = env;
                                                    if (NullPointerException.class == 0) {
                                                        v103 = NativeSupport.raw(a1);
                                                        // goto LABEL_213;
                                                    }
                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                }
                                                v103 = NativeSupport.exceptionOccurred();
                                                // label LABEL_213:
                                                v180 = env;
                                                if ((NativeSupport.raw(a1, v103, IllegalArgumentException.class)) == 0) {
                                                    // goto LABEL_179;
                                                }
                                                // label LABEL_140:
                                                v184.m256i_i64[0] = v103;
                                                v184.m256i_i64[1] = 0x922A9F2AF02D9BCF;
                                                v184.m256i_i64[2] = v20;
                                                if (((int)(NativeSupport.raw(66749, v186))) == 0) {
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
                                                    v157[1] = "N";
                                                    v157[2] = v155;
                                                    v186 = InternalUtil.invokeMethodHandle();
                                                    v186 = InternalUtil.spreadOf();
                                                    v163 = NewGlobalRef(v186);
                                                    v186 = sub_46EF4360ED20(a1, 66749, v163);
                                                }
                                                v120 = new Object[3];
                                                v120[0] = v184.m256i_i64[0];
                                                v125 = Long.valueOf();
                                                v120[1] = v125;
                                                v126 = Long.valueOf();
                                                v120[2] = v126;
                                                v130 = InternalUtil.invokeSpread();
                                                v184.m256i_i64[0] = v130;
                                                // label LABEL_195:
                                                if (v184.m256i_i64[0] != 0) {
                                                    v164 = env;
                                                    // goto LABEL_204;
                                                }
                                                // goto LABEL_198;
                                                NativeSupport.raw(a1);
                                                // label LABEL_179:
                                                v164 = env;
                                                // label LABEL_204:
                                                NativeSupport.raw(a1, v103);
                                                return;
                                                // goto LABEL_136;
                                            }
                                        }
                                    }
                                    v117 = env;
                                    if (NullPointerException.class == 0) {
                                        v118 = NativeSupport.raw(a1);
                                        // goto LABEL_137;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // label LABEL_136:
                                    v118 = NativeSupport.exceptionOccurred();
                                    // label LABEL_137:
                                    v105 = env;
                                    if (InternalUtil.class == 0) {
                                        NativeSupport.raw(a1);
                                        // goto LABEL_179;
                                    }
                                    // goto LABEL_139;
                                }
                                v184.m256i_i64[0] = v184.m256i_i64[0];
                            }
                            v184.m256i_i64[1] = v184.m256i_i64[0];
                        }
                        if (v184.m256i_i64[0] == 0) {
                            return;
                        }
                        if (v184.m256i_i64[0] != 0) {
                            if (QV.class == 0) {
                                // goto LABEL_183;
                            }
                            if (QV.class == 0) {
                                // goto LABEL_183;
                            }
                            v51 = env;
                            if (QV.M == 0) {
                                // label LABEL_205:
                                v168 = NativeSupport.raw(a1);
                                // goto LABEL_184;
                            }
                            v184.m256i_i64[0] = NativeSupport.raw(a1, QV.class, QV.M);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_66;
                            }
                            v184.m256i_i64[1] = v184.m256i_i64[1];
                            v184.m256i_i64[2] = v184.m256i_i64[1];
                            if (CFT.class == 0) {
                                // goto LABEL_183;
                            }
                            if (self.eu == 0) {
                                // goto LABEL_183;
                            }
                            if (v184.m256i_i64[2] != 0) {
                                v184.m256i_i64[2] = v184.m256i_i64[2].eu();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_66;
                                }
                                v184.m256i_i64[3] = v184.m256i_i64[0];
                                if (v184.m256i_i64[0] == 0) {
                                    // goto LABEL_181;
                                }
                                v184.m256i_i64[3] = v184.m256i_i64[0].eu();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_66;
                                }
                                if (Bj.class == 0) {
                                    // goto LABEL_183;
                                }
                                if (Bj.class == 0) {
                                    // goto LABEL_183;
                                }
                                v114 = env;
                                if (Bj.g == 0) {
                                    v168 = NativeSupport.raw(a1);
                                    // label LABEL_184:
                                    v54 = env;
                                    if ((NativeSupport.raw(a1, v168, IllegalArgumentException.class)) != 0) {
                                        // label LABEL_186:
                                        v184.m256i_i64[0] = v184.m256i_i64[1];
                                        v184.m256i_i64[1] = v168;
                                        v184.m256i_i32[4] = 2;
                                        v184.m256i_i64[2] = new Object[v184.m256i_u32[4]];
                                        if (v184.m256i_i64[2] == 0) {
                                            return;
                                        }
                                        *(v184.m256i_u64[2]) = *(v184.m256i_u64[1]);
                                        v171 = *(v184.m256i_u64[2]);
                                        v184.m256i_i64[1] = v184.m256i_i64[3];
                                        v184.m256i_i64[2] = v184.m256i_i64[3];
                                        v185 = 1;
                                        v184.m256i_i64[3] = v185;
                                        if (v184.m256i_i64[1] == 0) {
                                            // goto LABEL_198;
                                        }
                                        *((v171) + 1)[0] = /*value unresolved*/ null;
                                        *(v184.m256i_u64[1]) = *v184.m256i_i8;
                                        v172 = *(v184.m256i_u64[1]);
                                        v184.m256i_i64[0] = v184.m256i_i64[2];
                                        v184.m256i_i64[1] = v184.m256i_i64[2];
                                        v184.m256i_i32[6] = 0;
                                        v184.m256i_i64[2] = v184.m256i_i64[3];
                                        v184.m256i_i64[3] = v172;
                                        if (v184.m256i_i64[0] == 0) {
                                            // goto LABEL_198;
                                        }
                                        *((v172) + 1)[0] = /*value unresolved*/ null;
                                        v184.m256i_i64[0] = QV.A(v184);
                                        // goto LABEL_195;
                                    }
                                    // label LABEL_203:
                                    v164 = env;
                                    // goto LABEL_204;
                                    // label LABEL_202:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_203;
                                }
                                v184.m256i_i64[2] = NativeSupport.raw(a1, Bj.class, Bj.g, v184.m256i_u64[2]);
                                if (NativeSupport.hasException()) {
                                    // label LABEL_66:
                                    v52 = NativeSupport.exceptionOccurred();
                                    v54 = env;
                                    if ((NativeSupport.raw(a1, v52, IllegalArgumentException.class)) != 0) {
                                        v184.m256i_i64[0] = v52;
                                        // goto LABEL_186;
                                    }
                                    // goto LABEL_203;
                                    // goto LABEL_202;
                                }
                                if (Map.class == 0) {
                                    // goto LABEL_183;
                                }
                                if (self.put == 0) {
                                    // goto LABEL_183;
                                }
                                if (v184.m256i_i64[0] != 0) {
                                    v184.m256i_i64[0] = v184.m256i_i64[0].put(v184.m256i_u64[1]);
                                    return;
                                    // goto LABEL_183;
                                }
                            }
                            // label LABEL_181:
                            v51 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_183:
                            v168 = NativeSupport.exceptionOccurred();
                            // goto LABEL_184;
                            // goto LABEL_205;
                        }
                        // goto LABEL_98;
                    }
                    if (v184.m256i_i64[0] == 0) {
                        return;
                    }
                }
                v184.m256i_i64[0] = v184.m256i_i64[1];
                // goto LABEL_53;
            }
            // label LABEL_71:
            // goto LABEL_199;
        }
        // label LABEL_198:
        // label LABEL_199:
    }

    // native EA: 0x46ef3f8c10b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    static boolean X(Object[] arg0) {
            byte v14;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v39;
            long v43;
            long v45;
            long v47;
            long v49;
            long v52;
            long v58;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v86;
            long v87;
            long v92;
            long v93;
            long v103;
            Object[] v108 = new Object[6];
            long v109;
            long v110;
            long v111;

        if (arg0 == 0) {
            // goto LABEL_107;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_108;
        }
        if ((arg0[0] instanceof GlProgram) == 0) {
            // goto LABEL_47;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if ((arg0[1] instanceof List) == 0) {
            // goto LABEL_47;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v14 = arg0[2] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_48;
        }
        if (arg0[2] == 0) {
            // goto LABEL_107;
        }
        v17 = arg0[2].longValue();
        v21 = QV.a ^ v17;
        if (((int)(NativeSupport.raw(66750, v111))) == 0) {
            v47 = Object.lookup();
            return false;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v58 = MethodType.methodType();
            v110 = v47.findStatic();
            return false;
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v47;
            v72[1] = "N";
            v72[2] = v70;
            v111 = InternalUtil.invokeMethodHandle();
            v111 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(a1, 66750, v78);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (QV.M == 0) {
            // label LABEL_107:
            // label LABEL_108:
            return false;
        }
        if ((QV.M.get(arg0[0]) instanceof Bj) == 0) {
            // label LABEL_47:
            // label LABEL_48:
            // goto LABEL_108;
        }
        if (v33 == 0) {
            return false;
        }
        v39 = QV.M.get(arg0[0]);
        if ((QV.M.get(arg0[0])) == 0) {
            return false;
        }
        if (Object.class == 0) {
            // goto LABEL_93;
        }
        // goto LABEL_93;
        v109 = 3;
        if (arg0[1] == 0) {
            // goto LABEL_91;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        if (v39 == 0) {
            // goto LABEL_91;
        }
        v39[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        if (arg0[0] == 0) {
            // label LABEL_91:
            v92 = env;
            if (NullPointerException.class == 0) {
                v93 = NativeSupport.raw(a1);
                // goto LABEL_94;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_93;
        }
        arg0[0][0] = /*value unresolved*/ null;
        v86 = env;
        if (Long.valueOf == 0) {
            // label LABEL_115:
            v93 = NativeSupport.raw(a1);
            // label LABEL_94:
            v45 = env;
            if ((NativeSupport.raw(a1, v93, IllegalArgumentException.class)) != 0) {
                // goto LABEL_96;
            }
            // label LABEL_112:
            v103 = env;
            // goto LABEL_113;
            // label LABEL_111:
            NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        v87 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v21 ^ 0x3D04C9A32C9[0] = /*value unresolved*/ null;
        v86 = env;
        NativeSupport.raw(a1, QV.class, QV.r, stack);
        return false;
        // goto LABEL_93;
        // goto LABEL_115;
        // label LABEL_93:
        v93 = NativeSupport.exceptionOccurred();
        // goto LABEL_94;
        // label LABEL_44:
        v43 = NativeSupport.exceptionOccurred();
        v45 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_111;
        }
        if ((NativeSupport.raw(a1, v43, IllegalArgumentException.class)) == 0) {
            // goto LABEL_112;
        }
        // label LABEL_96:
        if (v43 == 0) {
            // goto LABEL_107;
        }
        v43[0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_107;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if ((QV.A(arg0[0])) != 0) {
            v103 = env;
            // label LABEL_113:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_107;
    }

    // native EA: 0x46ef3f8c2460  (([Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: medium
    static IllegalArgumentException s(Object[] arg0) {
            long v16;

        if (arg0 == 0) {
            // goto LABEL_13;
        }
        if (arg0.length <= 0) {
            // goto LABEL_15;
        }
        if (QV.e != 0) {
            v16 = QV.e.remove(arg0[0]);
            if ((IllegalArgumentException.class == 0) || ((v16 instanceof IllegalArgumentException) != 0)) {
                return null;
            }
            // label LABEL_15:
            return null;
        }
        // label LABEL_13:
        // goto LABEL_15;
    }

    // native EA: 0x46ef3f8c2690  (([Ljava/lang/Object;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: low
    private static IllegalArgumentException A(Object[] arg0) {
            byte v10;
            byte v18;
            long v23;
            long v24;
            long v25;

        v25 = 1;
        if (arg0 == 0) {
            // goto LABEL_20;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_21;
        }
        v10 = arg0[1] instanceof IllegalArgumentException;
        if (v10 == 0) {
            // goto LABEL_24;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v18 = arg0[0] instanceof GlProgram;
        if (v18 == 0) {
            // label LABEL_24:
            // label LABEL_21:
            return null;
        }
        if (arg0[0] == 0) {
            // label LABEL_20:
            // goto LABEL_21;
        }
        v24 = arg0[0].getDebugLabel();
        if (QV.e != 0) {
            v23 = QV.e.put(v24);
            return null;
        }
        // goto LABEL_20;
    }

    // native EA: 0x46ef3f8c29d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void r(Object[] arg0) {
            byte v7;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            byte v39;
            long v41;
            long v47;
            int v48;
            int v49;
            long v54;
            int v55;
            int v56;
            long v70;
            long v74;
            long v77;
            int v81;
            long v92;
            long v94;
            long v97;
            long v103;
            long v106;
            long v112;
            long v115;
            long v117;
            long v123;
            long v126;
            long v130;
            long v131;
            long v136;
            long v151;
            long v154;
            long v155;
            long v159;
            int v167;
            long v171;
            long v173;
            long v176;
            long v178;
            long v183;
            long v184;
            long v188;
            long v190;
            long v192;
            long v199;
            long v204;
            long v213;
            long v215;
            long v221;
            long v222;
            long v224;
            byte v226;
            long v228;
            long v230;
            long v231;
            long v236;
            long v249;
            long v252;
            long v254;
            long v255;
            long v262;
            long v267;
            long v272;
            long v274;
            long v277;
            long v279;
            long v285;
            long v287;
            long v293;
            long v294;
            long v298;
            long v300;
            byte v303;
            long v304;
            long v306;
            long v308;
            long v311;
            long v313;
            long v320;
            long v325;
            long v334;
            long v336;
            long v342;
            long v344;
            long v349;
            long v350;
            long v354;
            long v355;
            long v362;
            long v374;
            int v382;
            long v384;
            long v385;
            long v387;
            long v389;
            long v390;
            long v394;
            long v395;
            long v401;
            long v402;
            long v406;
            long v408;
            long v410;
            long v417;
            long v419;
            long v423;
            long v428;
            long v430;
            long v433;
            long v435;
            long v441;
            long v442;
            byte v443;
            long v447;
            long v449;
            long v456;
            long v461;
            long v470;
            long v472;
            long v478;
            long v480;
            long v485;
            long v486;
            long v490;
            long v493;
            long v495;
            long v499;
            long v500;
            long v501;
            long v502;
            long v505;
            int v510;
            long v511;
            long v518;

        if (arg0 == 0) {
            // goto LABEL_403;
        }
        if (arg0.length <= 0) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_400;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_109:
            // label LABEL_110:
            // goto LABEL_398;
        }
        if (Long.class == 0) {
            // goto LABEL_400;
        }
        if (self.longValue == 0) {
            // goto LABEL_400;
        }
        if (arg0[0] == 0) {
            // goto LABEL_403;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        if (arg0 == 0) {
            // goto LABEL_403;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_108;
        }
        if (List.class == 0) {
            // goto LABEL_400;
        }
        if ((arg0[3] instanceof List) == 0) {
            // label LABEL_443:
            // goto LABEL_110;
        }
        if (arg0 == 0) {
            // goto LABEL_403;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // label LABEL_108:
            // goto LABEL_398;
        }
        if (Bj.class == 0) {
            // goto LABEL_400;
        }
        if ((arg0[2] instanceof Bj) == 0) {
            // goto LABEL_443;
        }
        if (QV.class == 0) {
            // goto LABEL_400;
        }
        if (QV.a == 0) {
            // goto LABEL_400;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        v20 = QV.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(66753, v500))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_400;
            }
            if (lookup == 0) {
                // goto LABEL_400;
            }
            v92 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            // goto LABEL_400;
            if (Class.class == 0) {
                // goto LABEL_400;
            }
            v94 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_400;
            }
            v97 = env;
            NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_400;
            }
            v94[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_400;
            }
            v94[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_400;
            }
            v103 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_400;
            }
            if (self.findStatic == 0) {
                // goto LABEL_400;
            }
            v501 = v92.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            // goto LABEL_400;
            if (Class.class == 0) {
                // goto LABEL_400;
            }
            v106 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_400;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_400;
            }
            v112 = GetStaticObjectField(Long.class);
            v106[0] = v112;
            v106[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_400;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (Object.class == 0) {
                // goto LABEL_400;
            }
            v117 = new Object[3];
            v117[0] = v92;
            v117[1] = "N";
            v117[2] = v115;
            if (InternalUtil.class == 0) {
                // goto LABEL_400;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_400;
            }
            v500 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_400;
            }
            v500 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            v123 = NewGlobalRef(v500);
            v500 = sub_46EF4360ED20(a1, 66753, v123);
        }
        if (Object.class == 0) {
            // goto LABEL_400;
        }
        v22 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_400;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_400;
        }
        v27 = Long.valueOf();
        v22[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_400;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_400;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        if (BindGroupLayout.class == 0) {
            // goto LABEL_400;
        }
        if (BindGroupLayout.ensureCompatible == 0) {
            // goto LABEL_400;
        }
        BindGroupLayout.ensureCompatible(*(arg0 + 1));
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_108;
        }
        if (GlProgram.class == 0) {
            // goto LABEL_400;
        }
        v39 = arg0[1] instanceof GlProgram;
        if (v39 == 0) {
            // goto LABEL_109;
        }
        if (GlProgram.class == 0) {
            // goto LABEL_400;
        }
        if (self.getUniforms == 0) {
            // goto LABEL_400;
        }
        if (arg0[1] == 0) {
            // goto LABEL_403;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        v41 = arg0[1].getUniforms();
        if (Map.class == 0) {
            // goto LABEL_400;
        }
        if (self.clear == 0) {
            // goto LABEL_400;
        }
        if ((arg0[1].getUniforms()) == 0) {
            // goto LABEL_403;
        }
        arg0[1].getUniforms().clear();
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        if (BindGroupLayout.class == 0) {
            // goto LABEL_400;
        }
        if (BindGroupLayout.flattenSamplers == 0) {
            // goto LABEL_400;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        if (List.class == 0) {
            // goto LABEL_400;
        }
        if (self.iterator == 0) {
            // goto LABEL_400;
        }
        if ((BindGroupLayout.flattenSamplers(*(arg0 + 1))) == 0) {
            // goto LABEL_403;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        v47 = BindGroupLayout.flattenSamplers(*(arg0 + 1)).iterator();
        if (Iterator.class == 0) {
            // goto LABEL_400;
        }
        v511 = v20 ^ 0x79545C5AC5F1;
        v48 = -(v20 != 0);
        if (v20 > 0) {
        }
        v510 = -(v20 != 1);
        if (v20 > 0) {
            v49 = -(v20 != 1);
        }
        v54 = *(arg0 + 1);
        while (1) {
            v505 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_400;
            }
            if ((BindGroupLayout.flattenSamplers(*(arg0 + 1)).iterator()) == 0) {
                // goto LABEL_403;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (((int)((int)(BindGroupLayout.flattenSamplers(*(arg0 + 1)).iterator().hasNext()))) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_400;
            }
            if (v47 == 0) {
                // label LABEL_202:
                if (NullPointerException.class == 0) {
                    // goto LABEL_400;
                }
                // goto LABEL_399;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            // label LABEL_75:
            v501 = 0;
            if (String.class == 0) {
                // goto LABEL_400;
            }
            if ((v47.next() instanceof String) == 0) {
                // goto LABEL_443;
            }
            v70 = v47.next();
            if (v20 <= 0) {
                // goto LABEL_139;
            }
            if (v32 == 0) {
                // label LABEL_139:
                while (2) {
                    if (Bj.class == 0) {
                        // goto LABEL_450;
                    }
                    if (self.xq == 0) {
                        // goto LABEL_450;
                    }
                    if (arg0[2] == 0) {
                        v384 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_450:
                            v385 = NativeSupport.exceptionOccurred();
                        } else {
                            v385 = NativeSupport.raw(a1);
                        }
                        v387 = env;
                        if ((NativeSupport.raw(a1, v385, IllegalStateException.class)) == 0) {
                            // goto LABEL_397;
                        }
                        // goto LABEL_459;
                        // goto LABEL_552;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_450;
                    }
                    if (0 != 0) {
                        if (Map.class == 0) {
                            // goto LABEL_456;
                        }
                        if (self.containsKey == 0) {
                            // goto LABEL_456;
                        }
                        if ((arg0[2].xq()) == 0) {
                            v389 = env;
                            if (NullPointerException.class != 0) {
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_456:
                                v390 = NativeSupport.exceptionOccurred();
                            } else {
                                v390 = NativeSupport.raw(a1);
                            }
                            v249 = env;
                            if (IllegalStateException.class == 0) {
                                // goto LABEL_335;
                            }
                            if ((NativeSupport.raw(a1, v390, IllegalStateException.class)) == 0) {
                                v443 = v390 instanceof IllegalStateException;
                                // goto LABEL_511;
                            }
                            // label LABEL_459:
                            if (((int)(NativeSupport.raw(66760, v500))) != 0) {
                                // goto LABEL_460;
                            }
                            v408 = Object.lookup();
                            v394 = env;
                            if (Class.class == 0) {
                                // goto LABEL_502;
                            }
                            v410 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v394 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_502;
                            }
                            NativeSupport.raw(a1, v410, 0, MethodHandles.Lookup.class);
                            v394 = env;
                            if (String.class == 0) {
                                // goto LABEL_502;
                            }
                            NativeSupport.raw(a1, v410, 1, String.class);
                            v394 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_502;
                            }
                            NativeSupport.raw(a1, v410, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_508;
                            }
                            v417 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_508;
                            }
                            // goto LABEL_508;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_508;
                            }
                            v419 = env;
                            if (self.findStatic == 0) {
                                v442 = NativeSupport.raw(a1);
                                // goto LABEL_509;
                            }
                            v495 = NativeSupport.raw(a1, "c");
                            v408.findStatic();
                            // goto LABEL_508;
                            v394 = env;
                            if (Class.class == 0) {
                                // goto LABEL_502;
                            }
                            v423 = NativeSupport.raw(a1, 3, Class.class, 0, v495, v417);
                            v394 = env;
                            if (Object.class == 0) {
                                // goto LABEL_502;
                            }
                            NativeSupport.raw(a1, v423, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_508;
                            }
                            v428 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_555;
                            }
                            v430 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v423[1] = v430;
                            v423[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_508;
                            }
                            v433 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_508;
                            }
                            v394 = env;
                            if (Object.class == 0) {
                                // goto LABEL_502;
                            }
                            v435 = NativeSupport.raw(a1, 3, Object.class, 0, v423);
                            v435[0] = v408;
                            v435[1] = "N";
                            v435[2] = v433;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_508;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_508;
                            }
                            v500 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_508;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_508;
                            }
                            v500 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_508;
                            }
                            v441 = NewGlobalRef(v500);
                            v500 = sub_46EF4360ED20(a1, 66760, v441);
                            // label LABEL_460:
                            v394 = env;
                            if (Object.class == 0) {
                                // label LABEL_502:
                                v442 = NativeSupport.raw(a1);
                                // goto LABEL_509;
                            }
                            v395 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v395[0] = v390;
                            v401 = Long.valueOf();
                            v395[1] = v401;
                            v402 = Long.valueOf();
                            v395[2] = v402;
                            v406 = InternalUtil.invokeSpread();
                            if (v406 != 0) {
                                Throw();
                                // goto LABEL_508;
                            }
                            v428 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_508;
                            // label LABEL_555:
                            v442 = NativeSupport.raw(a1);
                            // label LABEL_509:
                            v387 = env;
                            v443 = NativeSupport.raw(a1, v442, IllegalStateException.class);
                            // label LABEL_511:
                            if (v443 == 0) {
                                // goto LABEL_397;
                            }
                            if (((int)(NativeSupport.raw(66762, v500))) != 0) {
                                // label LABEL_541:
                                v480 = new Object[3];
                                v480[0] = v442;
                                v485 = Long.valueOf();
                                v480[1] = v485;
                                v486 = Long.valueOf();
                                v480[2] = v486;
                                v490 = InternalUtil.invokeSpread();
                                if (v490 == 0) {
                                    // goto LABEL_403;
                                }
                                Throw();
                            } else {
                                v447 = Object.lookup();
                                v449 = new Class[3];
                                v449[0] = MethodHandles.Lookup.class;
                                v449[1] = String.class;
                                v449[2] = MethodType.class;
                                v456 = MethodType.methodType();
                                v447.findStatic();
                                v461 = new Class[3];
                                v461[0] = Object.class;
                                v461[1] = Long.TYPE;
                                v461[2] = Long.TYPE;
                                v470 = MethodType.methodType();
                                v472 = new Object[3];
                                v472[0] = v447;
                                v472[1] = "N";
                                v472[2] = v470;
                                v500 = InternalUtil.invokeMethodHandle();
                                v500 = InternalUtil.spreadOf();
                                v478 = NewGlobalRef(v500);
                                v500 = sub_46EF4360ED20(a1, 66762, v478);
                                // goto LABEL_541;
                            }
                            // goto LABEL_400;
                            // label LABEL_552:
                            NativeSupport.raw(a1);
                            // goto LABEL_397;
                            // label LABEL_508:
                            v442 = NativeSupport.exceptionOccurred();
                            // goto LABEL_509;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_456;
                        }
                        if (((int)(v490.containsKey(0x29BBCCD0F860B7E))) != 0) {
                            // goto LABEL_426;
                        }
                    } else {
                        // label LABEL_426:
                        if (Object.class == 0) {
                            // goto LABEL_400;
                        }
                        // goto LABEL_400;
                        v499 = 3;
                        if (v70 == 0) {
                            // goto LABEL_403;
                        }
                        v70[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_400;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_400;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        v374 = Long.valueOf(v511);
                        v511[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        if (arg0[2] == 0) {
                            // goto LABEL_403;
                        }
                        arg0[2][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        if (0 == 0) {
                            // goto LABEL_403;
                        }
                        0[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        if (QV.class == 0) {
                            // goto LABEL_400;
                        }
                        if (QV.v == 0) {
                            // goto LABEL_400;
                        }
                        QV.v(0);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        if (0 == 0) {
                            // goto LABEL_400;
                        }
                    }
                    v382 = v501 + 1;
                    if (((int)(v501 + 1)) < 0x100) {
        }
                    // label LABEL_404:
                    if (Iterator.class == 0) {
                        // goto LABEL_400;
                    }
                    if (self.hasNext == 0) {
                        // goto LABEL_400;
                    }
                    if (v47 == 0) {
                        // goto LABEL_403;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    if (((int)((int)(v47.hasNext()))) == 0) {
                        // goto LABEL_400;
                    }
                    if (self.next == 0) {
                        // goto LABEL_400;
                    }
                    if (v47 == 0) {
                        // goto LABEL_403;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    if (String.class == 0) {
                        // goto LABEL_400;
                    }
                    if ((v47.next() instanceof String) == 0) {
                        // goto LABEL_443;
                    }
                    v362 = v47.next();
                    continue;
                }
            }
            if (Bj.class == 0) {
                // goto LABEL_400;
            }
            if (self.x8 == 0) {
                // goto LABEL_400;
            }
            if (arg0[2] == 0) {
                // goto LABEL_403;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (Map.class == 0) {
                // goto LABEL_400;
            }
            if (self.get == 0) {
                // goto LABEL_400;
            }
            if ((arg0[2].x8()) == 0) {
                // goto LABEL_403;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (Integer.class == 0) {
                // goto LABEL_400;
            }
            if ((arg0[2].x8().get(v362) instanceof Integer) == 0) {
                // goto LABEL_443;
            }
            v74 = arg0[2].x8().get(v362);
            if ((arg0[2].x8().get(v362)) == 0) {
                v130 = env;
                if (IllegalArgumentException.class != 0) {
                    v131 = NativeSupport.raw(a1, IllegalArgumentException.class);
                    if (v131 == 0) {
                        // goto LABEL_207;
                    }
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_207;
                    }
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_207;
                    }
                    if (self. >= init>) {
                        // goto LABEL_207;
                    }
                    if (v131 != 0) {
                        super.<init>(0);
                        Throw(v131);
                        // label LABEL_207:
                        v171 = NativeSupport.exceptionOccurred();
                    } else {
                        v173 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_207;
                        v171 = NativeSupport.raw(a1);
                    }
                } else {
                    v171 = NativeSupport.raw(a1);
                }
                v176 = env;
                if ((NativeSupport.raw(a1, v171, IllegalStateException.class)) != 0) {
                    if (((int)(NativeSupport.raw(66755, v500))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_400;
                        }
                        if (lookup == 0) {
                            // goto LABEL_400;
                        }
                        v190 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        // goto LABEL_400;
                        if (Class.class == 0) {
                            // goto LABEL_400;
                        }
                        v192 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_400;
                        }
                        v192[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_400;
                        }
                        v192[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_400;
                        }
                        v192[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_400;
                        }
                        v199 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        // goto LABEL_400;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_400;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_400;
                        }
                        v190.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        // goto LABEL_400;
                        if (Class.class == 0) {
                            // goto LABEL_400;
                        }
                        v204 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_400;
                        }
                        v204[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_400;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_400;
                        }
                        v204[1] = Long.TYPE;
                        v204[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_400;
                        }
                        v213 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_400;
                        }
                        v215 = new Object[3];
                        v215[0] = v190;
                        v215[1] = "N";
                        v215[2] = v213;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_400;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_400;
                        }
                        v500 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_400;
                        }
                        v500 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_400;
                        }
                        v221 = NewGlobalRef(v500);
                        v500 = sub_46EF4360ED20(a1, 66755, v221);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_400;
                    }
                    v178 = new Object[3];
                    v178[0] = v171;
                    if (Long.class == 0) {
                        // goto LABEL_400;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_400;
                    }
                    v183 = Long.valueOf();
                    v178[1] = v183;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    v184 = Long.valueOf();
                    v178[2] = v184;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_400;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_400;
                    }
                    v188 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    if (v188 != 0) {
                        // goto LABEL_391;
                    }
                    // label LABEL_403:
                    // goto LABEL_398;
                }
                // label LABEL_394:
                v355 = env;
                // goto LABEL_395;
                // label LABEL_393:
                NativeSupport.raw(a1);
                // goto LABEL_394;
            }
            if (Uniform.Sampler.class == 0) {
                // goto LABEL_400;
            }
            v77 = new Uniform.Sampler();
            if (v77 == 0) {
                // goto LABEL_400;
            }
            if (Integer.class == 0) {
                // goto LABEL_400;
            }
            if (self.intValue == 0) {
                // goto LABEL_400;
            }
            if (v74 == 0) {
                // goto LABEL_392;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (self. >= init>) {
                // goto LABEL_400;
            }
            if (v77 == 0) {
                // goto LABEL_392;
            }
            super.<init>(v74.intValue(), v54);
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (Map.class == 0) {
                // goto LABEL_400;
            }
            if (self.put == 0) {
                // goto LABEL_400;
            }
            if (v41 == 0) {
                // goto LABEL_392;
            }
            v81 = arg0 + 1;
            if (((int)(arg0 + 1)) >= 0x100) {
        }
            v56 = v54 + 1;
            continue;
            // goto LABEL_400;
        }
        if (BindGroupLayout.class == 0) {
            // goto LABEL_400;
        }
        if (BindGroupLayout.flattenUniforms == 0) {
            // goto LABEL_400;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        if (v49 >= 0) {
            if (0 < 0xFF) {
                ++v55;
            } else {
                v518 = BindGroupLayout.flattenUniforms(v54);
            }
            // goto LABEL_75;
        }
        if (List.class == 0) {
            // goto LABEL_400;
        }
        if (self.iterator == 0) {
            // goto LABEL_400;
        }
        if (v518 == 0) {
            // goto LABEL_392;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_400;
        }
        v136 = v518.iterator();
        if (Iterator.class == 0) {
            // goto LABEL_400;
        }
        if (v20 < 2) {
        }
        while (1) {
            v502 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_400;
            }
            if ((v518.iterator()) == 0) {
                // goto LABEL_392;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (((int)((int)(v518.iterator().hasNext()))) == 0) {
                // goto LABEL_274;
            }
            if (self.next == 0) {
                // goto LABEL_400;
            }
            if (v136 == 0) {
                // goto LABEL_392;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (BindGroupLayout.UniformDescription.class == 0) {
                // goto LABEL_400;
            }
            if ((v136.next() instanceof BindGroupLayout.UniformDescription) == 0) {
                // goto LABEL_398;
            }
            v505 = v136.next();
            if (v20 > 0) {
                break;
            }
            // label LABEL_196:
            if (arg0[2] == 0) {
                // label LABEL_274:
                if (v20 <= 0) {
                } else {
                    if (GlProgram.class == 0) {
                        // goto LABEL_400;
                    }
                    if (GlProgram.BUILT_IN_UNIFORMS == 0) {
                        // goto LABEL_400;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    if (Set.class == 0) {
                        // goto LABEL_400;
                    }
                    if (self.iterator == 0) {
                        // goto LABEL_400;
                    }
                    if (GlProgram.BUILT_IN_UNIFORMS == 0) {
                        // goto LABEL_392;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_400;
                    }
                    v126 = GlProgram.BUILT_IN_UNIFORMS.iterator();
                }
                // goto LABEL_404;
            }
            if (((int)v502) >= 0xFF) {
            } else {
                v167 = v502 + 1;
            }
            v501 = v167;
            if (Iterator.class == 0) {
                // goto LABEL_400;
            }
        }
        if (0 == 0) {
            // label LABEL_195:
            // goto LABEL_196;
        }
        if (BindGroupLayout.UniformDescription.class == 0) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (IllegalStateException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_394;
            }
            if ((NativeSupport.raw(a1, v222, IllegalStateException.class)) == 0) {
                v226 = v222 instanceof IllegalStateException;
                // goto LABEL_351;
            }
            // label LABEL_288:
            if (((int)(NativeSupport.raw(66757, v500))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_342;
                }
                if (lookup == 0) {
                    // goto LABEL_342;
                }
                v252 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                // label LABEL_342:
                v304 = NativeSupport.exceptionOccurred();
                // goto LABEL_349;
                v254 = env;
                if (Class.class == 0) {
                    // label LABEL_339:
                    v304 = NativeSupport.raw(a1);
                    // label LABEL_349:
                    v176 = env;
                    if (IllegalStateException.class == 0) {
                        // goto LABEL_393;
                    }
                    v226 = NativeSupport.raw(a1, v304, IllegalStateException.class);
                    // label LABEL_351:
                    if (v226 != 0) {
                        // goto LABEL_352;
                    }
                    // goto LABEL_394;
                }
                v255 = NativeSupport.raw(a1, 3, Class.class, 0);
                v236 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_338;
                }
                NativeSupport.raw(a1, v255, 0, MethodHandles.Lookup.class);
                v236 = env;
                if (String.class == 0) {
                    // goto LABEL_338;
                }
                NativeSupport.raw(a1, v255, 1, String.class);
                v236 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_338;
                }
                NativeSupport.raw(a1, v255, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_332;
                }
                v262 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                // goto LABEL_332;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_332;
                }
                v230 = env;
                if (self.findStatic == 0) {
                    // label LABEL_337:
                    v300 = NativeSupport.raw(a1);
                    // goto LABEL_344;
                }
                v493 = NativeSupport.raw(a1, "c");
                v252.findStatic();
                // goto LABEL_332;
                v236 = env;
                if (Class.class == 0) {
                    // goto LABEL_338;
                }
                v267 = NativeSupport.raw(a1, 3, Class.class, 0, v493, v262);
                v236 = env;
                if (Object.class == 0) {
                    // goto LABEL_338;
                }
                NativeSupport.raw(a1, v267, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_332;
                }
                v272 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_343:
                    v300 = NativeSupport.raw(a1);
                    // goto LABEL_344;
                }
                v274 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v267[1] = v274;
                v267[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_332;
                }
                v277 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                v236 = env;
                if (Object.class == 0) {
                    // goto LABEL_338;
                }
                v279 = NativeSupport.raw(a1, 3, Object.class, 0, v267);
                v279[0] = v252;
                v279[1] = "N";
                v279[2] = v277;
                if (InternalUtil.class == 0) {
                    // goto LABEL_332;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_332;
                }
                v500 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_332;
                }
                v500 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_332;
                }
                v285 = NewGlobalRef(v500);
                v500 = sub_46EF4360ED20(a1, 66757, v285);
            }
            v254 = env;
            v287 = NativeSupport.raw(a1, 3, Object.class, 0);
            v287[0] = v222;
            v293 = Long.valueOf();
            v287[1] = v293;
            v294 = Long.valueOf();
            v287[2] = v294;
            v298 = InternalUtil.invokeSpread();
            if (v298 != 0) {
                Throw();
            } else {
                v306 = env;
                if (NullPointerException.class == 0) {
                    v304 = NativeSupport.raw(a1);
                    // goto LABEL_349;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_342;
            // goto LABEL_339;
        }
        if (self.type == 0) {
            // goto LABEL_256;
        }
        if (v298 == 0) {
            v151 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_256:
                v228 = NativeSupport.exceptionOccurred();
            } else {
                // label LABEL_285:
                v228 = NativeSupport.raw(a1);
            }
            v249 = env;
            if (IllegalStateException.class == 0) {
                // label LABEL_335:
                NativeSupport.raw(a1);
                // goto LABEL_397;
            }
            if ((NativeSupport.raw(a1, v228, IllegalStateException.class)) == 0) {
                v303 = v228 instanceof IllegalStateException;
                // goto LABEL_346;
            }
            // goto LABEL_288;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (UniformType.class == 0) {
            // goto LABEL_256;
        }
        if (UniformType.class == 0) {
            // goto LABEL_256;
        }
        v151 = env;
        if (UniformType.UNIFORM_BUFFER == 0) {
            // goto LABEL_285;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (v298.type() == NativeSupport.raw(a1, UniformType.class, UniformType.UNIFORM_BUFFER)) {
            if (BindGroupLayout.UniformDescription.class == 0) {
                // goto LABEL_400;
            }
            if (self.name == 0) {
                // goto LABEL_400;
            }
            if (v505 == 0) {
                // goto LABEL_202;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (Object.class == 0) {
                // goto LABEL_400;
            }
            // goto LABEL_400;
            v154 = v505.name();
            v155 = v505.name();
            v499 = 3;
            if ((v505.name()) == 0) {
                // goto LABEL_202;
            }
            v155[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (Long.class == 0) {
                // goto LABEL_400;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_400;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            v159 = Long.valueOf(v505.name());
            v505.name()[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (arg0[2] == 0) {
                // goto LABEL_202;
            }
            arg0[2][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (v54 == 0) {
                // goto LABEL_202;
            }
            v54[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (QV.class == 0) {
                // goto LABEL_400;
            }
            if (QV.v == 0) {
                // goto LABEL_400;
            }
            QV.v(v54);
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            // goto LABEL_195;
        }
        v230 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_337;
        }
        v231 = NativeSupport.raw(a1, IllegalArgumentException.class);
        if (v231 == 0) {
            // goto LABEL_332;
        }
        if (BindGroupLayout.UniformDescription.class == 0) {
            // goto LABEL_332;
        }
        if (self.type == 0) {
            // goto LABEL_332;
        }
        if (v505 == 0) {
            // goto LABEL_330;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_332;
        }
        if (String.class == 0) {
            // goto LABEL_332;
        }
        if (String.class == 0) {
            // goto LABEL_332;
        }
        v236 = env;
        if (String.valueOf == 0) {
            // label LABEL_338:
            v300 = NativeSupport.raw(a1);
            // goto LABEL_344;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_332;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_332;
        }
        if (self. >= init>) {
            // goto LABEL_332;
        }
        if (v231 == 0) {
            // label LABEL_330:
            v272 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_332;
            // goto LABEL_343;
        }
        super.<init>(0);
        Throw(v231);
        // label LABEL_332:
        v300 = NativeSupport.exceptionOccurred();
        // label LABEL_344:
        v308 = env;
        if (IllegalStateException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_397;
        }
        v303 = NativeSupport.raw(a1, v300, IllegalStateException.class);
        // label LABEL_346:
        if (v303 == 0) {
            // label LABEL_397:
            Throw(v300);
            // goto LABEL_400;
        }
        // label LABEL_352:
        if (((int)(NativeSupport.raw(66758, v500))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_400;
            }
            if (lookup == 0) {
                // goto LABEL_400;
            }
            v311 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            // goto LABEL_400;
            if (Class.class == 0) {
                // goto LABEL_400;
            }
            v313 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_400;
            }
            v313[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_400;
            }
            v313[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_400;
            }
            v313[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_400;
            }
            v320 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            // goto LABEL_400;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_400;
            }
            if (self.findStatic == 0) {
                // goto LABEL_400;
            }
            v311.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            // goto LABEL_400;
            if (Class.class == 0) {
                // goto LABEL_400;
            }
            v325 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_400;
            }
            v325[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_400;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_400;
            }
            v325[1] = Long.TYPE;
            v325[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_400;
            }
            v334 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (Object.class == 0) {
                // goto LABEL_400;
            }
            v336 = new Object[3];
            v336[0] = v311;
            v336[1] = "N";
            v336[2] = v334;
            if (InternalUtil.class == 0) {
                // goto LABEL_400;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_400;
            }
            v500 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_400;
            }
            v500 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_400;
            }
            v342 = NewGlobalRef(v500);
            v500 = sub_46EF4360ED20(a1, 66758, v342);
        }
        v344 = new Object[3];
        v344[0] = v300;
        v349 = Long.valueOf();
        v344[1] = v349;
        v350 = Long.valueOf();
        v344[2] = v350;
        v354 = InternalUtil.invokeSpread();
        if (v354 != 0) {
            // label LABEL_391:
            v355 = env;
            // label LABEL_395:
            NativeSupport.raw(a1);
            // goto LABEL_400;
        }
        // label LABEL_392:
        // label LABEL_398:
        if (NullPointerException.class == 0) {
            // goto LABEL_400;
        }
        // label LABEL_399:
        // label LABEL_400:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f8c8a20  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    static void W(Object[] arg0) {
            long v15;

        if (arg0.length <= 0) {
            // label LABEL_13:
            return;
        }
        if (QV.M != 0) {
            v15 = QV.M.remove(arg0[0]);
            return;
        }
        // goto LABEL_13;
    }

    // native EA: 0x46ef3f8c8be0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void v(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            byte v35;
            int v41;
            long v44;
            long v51;
            long v54;
            long v59;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v85;
            long v86;
            long v90;
            long v92;
            long v95;
            long v97;
            long v102;
            long v103;
            long v107;
            long v110;
            long v112;
            long v119;
            long v124;
            long v133;
            long v135;
            long v141;
            long v145;
            long v146;
            long v147;
            long v149;
            long v150;
            long v152;

        v147 = 0;
        if (arg0 == 0) {
            // goto LABEL_64;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_64;
        }
        if ((arg0[0] instanceof Map) == 0) {
            // goto LABEL_62;
        }
        v147 = 3;
        if (arg0.length <= 3) {
            // goto LABEL_6;
        }
        if ((arg0[3] instanceof String) == 0) {
            // label LABEL_62:
            // label LABEL_63:
            // label LABEL_64:
            return;
        }
        v147 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_63;
        }
        if (arg0[2] == 0) {
            // goto LABEL_123;
        }
        v146 = arg0[2].longValue();
        v20 = QV.a ^ v146;
        if (((int)(NativeSupport.raw(66765, v150))) == 0) {
            v152 = Object.lookup();
            return;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v152 = v152.findStatic();
            return;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v152;
            v74[1] = "N";
            v74[2] = v72;
            v150 = InternalUtil.invokeMethodHandle();
            v150 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(a1, 66765, v80);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v147 = 1;
        if ((((int)v147) >= arg0.length) || (((int)v147) < 0)) {
            // goto LABEL_124;
        }
        v146 = arg0[v147];
        v35 = v146 instanceof Bj;
        if (v35 == 0) {
            // label LABEL_95:
            // goto LABEL_124;
        }
        if (v146 == 0) {
            // goto LABEL_123;
        }
        v146 = v146.xq();
        if (v146 == 0) {
            // goto LABEL_123;
        }
        v146 = v146.get(arg0[3]);
        if ((v146 instanceof Integer) == 0) {
            // goto LABEL_95;
        }
        if (v32 != 0) {
            if (v20 >= 0) {
                v41 = -(v20 != 0);
            }
            v146 = v41;
            if (v41 < 0) {
                if (v146 != 0) {
                    v44 = new Uniform.Ubo();
                    if (v44 == 0) {
                        return;
                    }
                    if (v146 != 0) {
                        v149 = v146.intValue();
                        if (v44 != 0) {
                            super.<init>(v149);
                            if (arg0[0] != 0) {
                                v145 = arg0[0].put(arg0[3]);
                                return;
                            }
                        }
                    }
                    // label LABEL_123:
                    // label LABEL_124:
                    return;
                }
                v85 = env;
                if (IllegalArgumentException.class == 0) {
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_109;
                }
                v86 = NativeSupport.raw(a1, IllegalArgumentException.class);
                if (v86 != 0) {
                    if (v86 != 0) {
                        super.<init>(&0);
                        Throw(v86);
                    } else {
                        v92 = env;
                        if (NullPointerException.class == 0) {
                            v90 = NativeSupport.raw(a1);
                            // label LABEL_109:
                            v95 = env;
                            if (IllegalStateException.class != 0) {
                                if ((NativeSupport.raw(a1, v90, IllegalStateException.class)) != 0) {
                                    if (((int)(NativeSupport.raw(66769, v150))) == 0) {
                                        v110 = Object.lookup();
                                        return;
                                        v112 = new Class[3];
                                        v112[0] = MethodHandles.Lookup.class;
                                        v112[1] = String.class;
                                        v112[2] = MethodType.class;
                                        v119 = MethodType.methodType();
                                        return;
                                        v110.findStatic();
                                        return;
                                        v124 = new Class[3];
                                        v124[0] = Object.class;
                                        v124[1] = Long.TYPE;
                                        v124[2] = Long.TYPE;
                                        v133 = MethodType.methodType();
                                        v135 = new Object[3];
                                        v135[0] = v110;
                                        v135[1] = "N";
                                        v135[2] = v133;
                                        v150 = InternalUtil.invokeMethodHandle();
                                        v150 = InternalUtil.spreadOf();
                                        v141 = NewGlobalRef(v150);
                                        v150 = sub_46EF4360ED20(a1, 66769, v141);
                                    }
                                    v97 = new Object[3];
                                    v97[0] = v90;
                                    v102 = Long.valueOf();
                                    v97[1] = v102;
                                    v103 = Long.valueOf();
                                    v97[2] = v103;
                                    v107 = InternalUtil.invokeSpread();
                                    if (v107 != 0) {
                                        Throw();
                                        return;
                                    }
                                    // goto LABEL_123;
                                }
                            } else {
                                NativeSupport.raw(a1);
                            }
                            Throw(v90);
                            return;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                v90 = NativeSupport.exceptionOccurred();
                // goto LABEL_109;
            }
        }
    }

    // native EA: 0x46ef3f8ca6a0  ((Ljava/util/Map;Ljava/util/Map$Entry;)V)
    // lift confidence: low
    private static void lambda$decodeGroup$0(Map arg0, Map.Entry arg1) {
            long v7;
            long v10;
            byte v12;
            long v24;

        if (arg1 == 0) {
            // label LABEL_22:
            // goto LABEL_23;
        }
        v7 = arg1.getKey();
        if ((v7 instanceof String) == 0) {
            // label LABEL_27:
            // label LABEL_23:
            return;
        }
        v10 = arg1.getValue();
        v12 = v10 instanceof CJQ;
        if (v12 == 0) {
            // goto LABEL_27;
        }
        if (v10 == 0) {
            // goto LABEL_22;
        }
        v24 = arg0.put(v7);
        return;
        // goto LABEL_22;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f8caa40  ((Ljava/lang/Exception;)Ljava/lang/Exception;)
    // lift confidence: high
    private static Exception a(Exception arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f8caa50  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3f8cb1e0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2240;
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
        if (QV.class == 0) {
            // goto LABEL_186;
        }
        if (QV.c == 0) {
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
        if (QV.c == 0) {
            // goto LABEL_183;
        }
        v129 = QV.c.get(v9);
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
        if (QV.class == 0) {
            // goto LABEL_23;
        }
        if (QV.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (QV.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, QV.class, QV.d);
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
        if (((int)(NativeSupport.raw(66775, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 66775, v84);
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
        if (((int)(NativeSupport.raw(66776, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 66776, v108);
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
                    v129 = NativeSupport.raw(a1, QV.class, QV.d);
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
                                    if (QV.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= QV.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(66780, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 66780, v112);
                                    }
                                    if (QV.b[0] == 0) {
                                        break;
                                    }
                                    v129 = QV.b[0].getBytes(v106);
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
                                    v129 = QV.a(v129);
                                    if (QV.c == 0) {
                                        break;
                                    }
                                    v129 = QV.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(66778, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x560051002F0061);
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
                v30 = sub_46EF4360ED20(a1, 66778, v58);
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

    // native EA: 0x46ef3f8ccee0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3f8ccfb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = QV.a(v67);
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

    // native EA: 0x46ef3f8cdaf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (QV.class == 0) {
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
        if (QV.class == 0) {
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
        if (((int)(NativeSupport.raw(66787, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 66787, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(66788, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 66788, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(66790, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 66790, v82);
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
            super.<init>(v89, QV.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3f8ceca0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7D8E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (QV.g == 0) {
            // goto LABEL_206;
        }
        v158 = QV.g.get(v9);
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
        if (QV.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= QV.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(QV.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(QV.f, v40, 2);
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
        if (QV.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = QV.h.get(v158);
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
            if (((int)(NativeSupport.raw(66792, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 66792, v119);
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
            if (((int)(NativeSupport.raw(66794, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 66794, v125);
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
                        if (((int)(NativeSupport.raw(66801, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x560051002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 66801, v155);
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
            if (QV.class == 0) {
                // goto LABEL_185;
            }
            if (QV.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (QV.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, QV.class, QV.h);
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
        if (QV.g == 0) {
            // goto LABEL_206;
        }
        v158 = QV.g.putIfAbsent(v9);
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

    // native EA: 0x46ef3f8d0f80  ((IJIIJ)I)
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

    // native EA: 0x46ef3f8d1050  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = QV.b(v73);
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

    // native EA: 0x46ef3f8d1c50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (QV.class == 0) {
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
        if (((int)(NativeSupport.raw(66796, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 66796, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(66797, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 66797, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(66799, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 66799, v86);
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

    // native EA: 0x46ef3f8d2ec0  ((JJ)I)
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
        if (QV.class == 0) {
            // goto LABEL_138;
        }
        if (QV.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (QV.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= QV.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (QV.j[0] != 0) {
            // goto LABEL_7;
        }
        if (QV.class == 0) {
            // goto LABEL_138;
        }
        if (QV.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (QV.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= QV.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((QV.i[0] != 0) && ((QV.i[0] instanceof String) != 0)) {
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
                    v62 = ((-19) + ((v5 >> 35) & 0x7F)) + ((((-19) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = QV.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (QV.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = QV.i[0].toCharArray();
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
                        if (QV.class == 0) {
                            break;
                        }
                        if (QV.j == 0) {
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
                        if (QV.j == 0) {
                            // goto LABEL_135;
                        }
                        QV.j[(int)v6] = v50;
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

    // native EA: 0x46ef3f8d3d80  (()V)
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
            Object[] v42 = new Object[8];
            Object[] v45 = new Object[4];
            Object[] v48 = new Object[4];
            Object[] v49 = new Object[6];
            Object[] v50 = new Object[11];

        if (((int)(NativeSupport.raw(66804, v41))) != 0) {
            if (QV.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0x3C001700050051);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 66804, v14);
            if (QV.i != 0) {
                // label LABEL_7:
                QV.i[0] = v41;
                if (((int)(NativeSupport.raw(66805, v40))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v16 = NativeSupport.newString(stack);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 66805, v18);
                }
                QV.i[1] = v40;
                if (((int)(NativeSupport.raw(66807, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x1F002A004C007D);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 66807, v21);
                }
                QV.i[2] = v39;
                if (((int)(NativeSupport.raw(66809, v38))) != 0) {
                } else {
                    __rdtsc();
                    v22 = NativeSupport.newString(stack);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 66809, v24);
                }
                QV.i[3] = v38;
                if (((int)(NativeSupport.raw(66810, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 66810, v27);
                }
                QV.i[4] = v37;
                if (((int)(NativeSupport.raw(66812, v36))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v28 = NativeSupport.newString(stack);
                    v36 = v28.intern();
                    v30 = NewGlobalRef(v36);
                    v36 = sub_46EF4360ED20(env, 66812, v30);
                }
                QV.i[5] = v36;
                if (((int)(NativeSupport.raw(66814, v35))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 66814, v33);
                }
                QV.i[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef3f8d4840  ((JJ)Ljava/lang/Class;)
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

        v53 = QV.a(arg0);
        v54 = v53;
        if (QV.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= QV.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((QV.i[0] == 0) || (v15 = QV.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((QV.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (QV.class == 0) {
            // goto LABEL_41;
        }
        if (QV.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (QV.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, QV.class, QV.j);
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
        if (QV.class == 0) {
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
        if (QV.class == 0) {
            // goto LABEL_41;
        }
        if (QV.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, QV.class, QV.i);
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

    // native EA: 0x46ef3f8d5020  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f8d54a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (QV.class == 0) {
            // goto LABEL_4;
        }
        if (QV.a == 0) {
            // goto LABEL_4;
        }
        v30 = QV.a(arg0);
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
                if (QV.class == 0) {
                    // goto LABEL_4;
                }
                if (QV.b == 0) {
                    // goto LABEL_4;
                }
                v30 = QV.b(v30);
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

    // native EA: 0x46ef3f8d5880  ((JJ)Ljava/lang/reflect/Field;)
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

        if (QV.class == 0) {
            // goto LABEL_4;
        }
        if (QV.a == 0) {
            // goto LABEL_4;
        }
        v150 = QV.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QV.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (QV.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= QV.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (QV.i[0] != 0) {
            v16 = QV.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (QV.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (QV.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < QV.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (QV.j[0] != 0) {
                        v150 = QV.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (QV.j[0] != 0) {
                            v150 = QV.j[0].substring(v151);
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
                            if (QV.class == 0) {
                                // goto LABEL_4;
                            }
                            if (QV.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = QV.b(v150);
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
                            if (QV.j[0] != 0) {
                                v150 = QV.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (QV.j[0] != 0) {
                                    v150 = QV.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (QV.j[0] != 0) {
                                        v150 = QV.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = QV.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (QV.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = QV.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (QV.i == 0) {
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
                                                if (QV.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                QV.i[(int)v151] = v124;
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
                                                        if (QV.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (QV.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = QV.b(v150);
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
                                            if (QV.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = QV.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(66825, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 66825, v94);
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
                                                if (((int)(NativeSupport.raw(66828, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 66828, v148);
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
                                            if (QV.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = QV.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = QV.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (QV.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (QV.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = QV.b(&0x11FFA33C992E5);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = QV.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (QV.class == 0) {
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
        v108 = QV.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (QV.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = QV.i[0].getKey();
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

    // native EA: 0x46ef3f8d7860  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f8d7fe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (QV.class == 0) {
            // goto LABEL_4;
        }
        if (QV.a == 0) {
            // goto LABEL_4;
        }
        v37 = QV.a(arg0);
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
                if (QV.class == 0) {
                    // goto LABEL_4;
                }
                if (QV.b == 0) {
                    // goto LABEL_4;
                }
                v37 = QV.b(v37);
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

    // native EA: 0x46ef3f8d8440  ((JJ)Ljava/lang/reflect/Method;)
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

        if (QV.class == 0) {
            // goto LABEL_4;
        }
        if (QV.a == 0) {
            // goto LABEL_4;
        }
        v315 = QV.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QV.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (QV.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= QV.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((QV.i[0] == 0) || (v16 = QV.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = QV.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (QV.i[0] != 0) {
                v315 = QV.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (QV.class == 0) {
            // goto LABEL_4;
        }
        if (QV.b == 0) {
            // goto LABEL_4;
        }
        v315 = QV.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (QV.class == 0) {
                    // goto LABEL_4;
                }
                if (QV.b == 0) {
                    // goto LABEL_4;
                }
                v315 = QV.b(v315);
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
        if (QV.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (QV.a == 0) {
                // goto LABEL_4;
            }
            v315 = QV.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(66833, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 66833, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = QV.b(&0x11FFA33C992E5);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (QV.class == 0) {
                                // goto LABEL_4;
                            }
                            if (QV.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = QV.b(v315);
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
                        if (QV.i == 0) {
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
                        if (QV.i == 0) {
                            // goto LABEL_289;
                        }
                        QV.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(66835, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 66835, v172);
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
                        if (((int)(NativeSupport.raw(66837, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 66837, v197);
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
                        if (QV.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = QV.i[0].getName();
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
                        if (QV.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = QV.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(66838, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 66838, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (QV.class == 0) {
                            // goto LABEL_4;
                        }
                        if (QV.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = QV.b(&0x11FFA33C992E5);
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
            if (QV.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3f8db960  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 36)) > 0x30) || (, !(_bittest64(&0x1000020000001, (int)(v139 - 36))))) {
            if (((int)v139) != 212) {
                if (QV.class == 0) {
                    // goto LABEL_19;
                }
                if (QV.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (QV.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, QV.class, QV.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (QV.i == 0) {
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
                v139 = NativeSupport.raw(a1, QV.class, QV.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (QV.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, QV.class, QV.a, arg4);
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
                                    if (v139 == 78) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 82) {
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
        if (QV.class == 0) {
            // goto LABEL_19;
        }
        if (QV.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, QV.class, QV.c, arg4);
        v20 = env;
        if (QV.i == 0) {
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
        v139 = NativeSupport.raw(a1, QV.class, QV.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (QV.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, QV.class, QV.a, arg4);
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
                            case 'T':
                                // [stmt char_literal] 'T'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'A':
                                // [stmt char_literal] 'A'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case '$':
                                // [stmt char_literal] '$'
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
        if (((int)(NativeSupport.raw(66846, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 66846, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(66847, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 66847, v111);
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
        if (((int)(NativeSupport.raw(66849, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 66849, v114);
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

    // native EA: 0x46ef3f8dd770  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = QV.a(arg0);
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

    // native EA: 0x46ef3f8dddf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (QV.class == 0) {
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
        if (QV.class == 0) {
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
        if (((int)(NativeSupport.raw(66842, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 66842, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(66844, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 66844, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(66845, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 66845, v79);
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
            super.<init>(v86, QV.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f8defa0  (()V)
    // lift confidence: low
    private static void _5fde8ec6fcaa64ecb37d33945e937908() {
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
            long v146;
            int v147;
            long v155;
            int v158;
            int v159;
            long v169;
            long v174;
            long v176;
            long v177;
            long v179;
            long v194;
            long v195;
            long v197;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            int v233;
            int v235;
            long v237;
            int v238;
            long v240;
            int v241;
            long v243;
            int v244;
            long v246;
            int v247;
            int v249;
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
            long v266;
            int v267;
            long v268;
            int v269;
            int v278;
            long v282;
            long v289;
            long v291;
            long v293;
            long v294;
            long v296;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            int v320;
            int v324;
            long v333;
            long v340;
            long v347;
            long v355;
            long v360;
            long v367;
            long v368;
            long v369;
            long v370;
            long v374;
            long v375;
            long v377;
            long v378;
            long v379;
            long v392;
            int v393;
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
            int v465;
            int v468;
            Object[] v469 = new Object[2];
            Object[] v471 = new Object[2];
            Object[] v473 = new Object[2];
            Object[] v475 = new Object[4];
            Object[] v477 = new Object[4];
            Object[] v478 = new Object[4];
            Object[] v479 = new Object[6];
            Object[] v480 = new Object[24];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v367 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v367 == 0) {
            // goto LABEL_380;
        }
        v367 = v367.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.pt == 0) {
            // goto LABEL_4;
        }
        v367 = odd.pt(v367);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QV.class == 0) {
            // goto LABEL_4;
        }
        if (QV.a == 0) {
            // goto LABEL_4;
        }
        QV.a = v367;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v367 = 7;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v367 = new Object[(int)v367];
        if (v367 == 0) {
            // goto LABEL_4;
        }
        if (QV.i == 0) {
            // goto LABEL_4;
        }
        QV.i = v367;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v367 = 7;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v367 = new String[(int)v367];
        if (v367 == 0) {
            // goto LABEL_4;
        }
        if (QV.j == 0) {
            // goto LABEL_4;
        }
        QV.j = v367;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QV.a == 0) {
            // goto LABEL_4;
        }
        QV.a();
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
        v369.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_380;
        }
        super.<init>(v369);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QV.class == 0) {
            // goto LABEL_4;
        }
        if (QV.d == 0) {
            // goto LABEL_4;
        }
        QV.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (QV.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = QV.a ^ 0x7C3C9BE0A938;
        if (((int)(NativeSupport.raw(66857, v403))) != 0) {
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
            v403 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v403);
            v31 = sub_46EF4360ED20(env, 66857, v51);
        }
        v367 = Cipher.getInstance(v31);
        v368 = (int)(((int)(v367 >>> 32)) >>> 32);
        v368 = 2;
        if (((int)(NativeSupport.raw(66859, v402))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v402 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v402);
            v36 = sub_46EF4360ED20(env, 66859, v54);
        }
        v369.m256i_i64[0] = v36;
        v369.m256i_i64[0] = SecretKeyFactory.getInstance(v369);
        v369.m256i_i32[2] = 8;
        v40 = new byte[8];
        v369.m256i_i64[1] = v40;
        if (v40 != 0) {
            v369.m256i_i64[2] = v40;
            v369.m256i_i32[6] = 0;
            v42 = HIBYTE(QV.a);
            v370 = (int)(((int)(v42 >>> 32)) >>> 32);
            v379 = (byte)v42;
            v370 = (byte)v42;
            if ((v369.m256i_i32[6] >= v40.length) || (v369.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v369.m256i_u32[6], 1, v370);
            do {
                v369.m256i_i64[2] = v369.m256i_i64[1];
                v369.m256i_i32[6] = 1;
                v370 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v369.m256i_i64[1] == 0) {
                    // goto LABEL_380;
                }
                v58 = v369.m256i_i64[1].length;
                if ((v369.m256i_i32[6] >= v58) || (v369.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v369.m256i_i64[1], v369.m256i_u32[6], 1, v370);
                if (0 >= 0xFF) {
                    v468 = *v369.m256i_i8;
                    *v369.m256i_i8 = v468;
                } else {
                    v56 = 0 + 1;
                }
                v369.m256i_i32[4] = ++v46;
                v369.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v369.m256i_i64[2] = new DESKeySpec();
            if (v369.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v369.m256i_u64[2]) = *(v369.m256i_u64[1]);
            v369.m256i_i64[1] = v369.m256i_i64[3];
            v369.m256i_i64[2] = v369.m256i_i64[3];
            v369.m256i_i64[3] = v369.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v369.m256i_i64[2] == 0) {
                // goto LABEL_380;
            }
            super.<init>(v369.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v369.m256i_i64[0] == 0) {
                // goto LABEL_380;
            }
            v369.m256i_i64[0] = v369.m256i_i64[0].generateSecret(v369.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v369.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v369.m256i_i64[2] = v65;
            v369.m256i_i32[6] = 8;
            v369.m256i_i64[3] = new byte[8];
            if (v369.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v369.m256i_i64[2] == 0) {
                // goto LABEL_380;
            }
            super.<init>(v369.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v367 == 0) {
                // goto LABEL_380;
            }
            v367.init(v368);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v367 = 3;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v367];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v367 = 0;
            if (((int)(NativeSupport.raw(66860, v401))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v401 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v401);
                v74 = sub_46EF4360ED20(env, 66860, v77);
            }
            v367 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v392 = v367;
            while (1) {
                v375 = v56;
                v377 = 0;
                v83 = (-1) + 1;
                v368 = (-1) + 1;
                v84 = (int)(((int)(v368 >>> 32)) >>> 32);
                v369.m256i_i32[2] = 40;
                v84 = (40 + (-1)) + 1;
                v369.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_380;
                }
                v367 = v74.substring(v368);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v368 = -1;
                if (((int)(NativeSupport.raw(66863, v400))) != 0) {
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
                    v400 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v400);
                    v87 = sub_46EF4360ED20(env, 66863, v90);
                }
                v369.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v367 == 0) {
                    // goto LABEL_380;
                }
                v368 = v367.getBytes(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v369.m256i_i64[0] = v368;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v367 == 0) {
                    // goto LABEL_380;
                }
                v368 = v367.doFinal(v369);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (QV.class == 0) {
                    // goto LABEL_4;
                }
                if (QV.a == 0) {
                    // goto LABEL_4;
                }
                v368 = QV.a(v368);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v368 == 0) {
                    // goto LABEL_380;
                }
                v368 = v368.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v375) < 0xFF) {
                    v104 = v375 + 1;
        }
                v374 = 0;
                v369.m256i_i32[0] = v377;
                v369.m256i_i64[0] = v368;
                if (v72 == 0) {
                    // goto LABEL_380;
                }
                v72[(int)v377] = v368;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v367 = 40 + v83;
                v368 = __PAIR64__((int)(v367 >>> 32), v392);
                if ((40 + v83) >= ((int)v392)) {
                    break;
                }
                v368 = 40 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_380;
                }
                v367 = v74.charAt(v368);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v374) == 255) {
                } else {
                    v109 = v374 + 1;
                }
                v81 = v377 + 1;
            }
            if (QV.class == 0) {
                // goto LABEL_4;
            }
            if (QV.b == 0) {
                // goto LABEL_4;
            }
            QV.b = v72;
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
                // goto LABEL_380;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (QV.class == 0) {
                // goto LABEL_4;
            }
            if (QV.c == 0) {
                // goto LABEL_4;
            }
            QV.c = v116;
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
            v369.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_380;
            }
            super.<init>(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (QV.class == 0) {
                // goto LABEL_4;
            }
            if (QV.h == 0) {
                // goto LABEL_4;
            }
            QV.h = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(66865, v399))) != 0) {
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
                v399 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v399);
                v128 = sub_46EF4360ED20(env, 66865, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v367 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v368 = (int)(((int)(v367 >>> 32)) >>> 32);
            v368 = 2;
            if (((int)(NativeSupport.raw(66866, v398))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v398 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v398);
                v136 = sub_46EF4360ED20(env, 66866, v139);
            }
            v369.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v369.m256i_i64[0] = SecretKeyFactory.getInstance(v369);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v369.m256i_i32[2] = 8;
            v143 = new byte[8];
            v369.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v369.m256i_i64[2] = v143;
            v369.m256i_i32[6] = 0;
            v370 = __PAIR64__((int)(v42 >>> 32), v379);
            if ((v369.m256i_i32[6] >= v143.length) || (v369.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_381;
            }
            NativeSupport.setByteArrayRegion(v143, v369.m256i_u32[6], 1, v370);
            do {
                v369.m256i_i64[2] = v369.m256i_i64[1];
                v374 = 1;
                v369.m256i_i32[6] = 1;
                v155 = ((long)(v30 << 8)) >> 56;
                v370 = (int)(((int)(v155 >>> 32)) >>> 32);
                v370 = (byte)v155;
                if (v369.m256i_i64[1] == 0) {
                    // goto LABEL_380;
                }
                v158 = v369.m256i_i64[1].length;
                if ((v369.m256i_i32[6] >= v158) || (v369.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v369.m256i_i64[1], v369.m256i_u32[6], 1, v370);
                if (v374 >= 0xFF) {
                    v465 = *v369.m256i_i8;
                    *v369.m256i_i8 = v465;
                } else {
                    v159 = v374 + 1;
                }
                v147 = v374 + 1;
                v369.m256i_i32[4] = v374 + 1;
                v369.m256i_i32[6] = 8;
                v146 = 8 + 8;
                v374 = v159;
            } while (v146 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v369.m256i_i64[2] = new DESKeySpec();
            if (v369.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v369.m256i_u64[2]) = *(v369.m256i_u64[1]);
            v369.m256i_i64[1] = v369.m256i_i64[3];
            v369.m256i_i64[2] = v369.m256i_i64[3];
            v369.m256i_i64[3] = v369.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v369.m256i_i64[2] == 0) {
                // goto LABEL_380;
            }
            super.<init>(v369.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v369.m256i_i64[0] == 0) {
                // goto LABEL_380;
            }
            v369.m256i_i64[0] = v369.m256i_i64[0].generateSecret(v369.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v169 = new IvParameterSpec();
            v369.m256i_i64[1] = v169;
            if (v169 == 0) {
                // goto LABEL_4;
            }
            v369.m256i_i64[2] = v169;
            v369.m256i_i32[6] = 8;
            v369.m256i_i64[3] = new byte[8];
            if (v369.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v369.m256i_i64[2] == 0) {
                // goto LABEL_380;
            }
            super.<init>(v369.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v367 == 0) {
                // goto LABEL_380;
            }
            v367.init(v368);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v367 = 4;
            v174 = new long[4];
            if (v174 == 0) {
                // goto LABEL_4;
            }
            v367 = 0;
            if (((int)(NativeSupport.raw(66868, v397))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v177 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v397 = v177.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v179 = NewGlobalRef(v397);
                v176 = sub_46EF4360ED20(env, 66868, v179);
            }
            v367 = sub_46EF4360F510(env, v176);
            v368 = 0;
            v369.m256i_i32[0] = 8;
            // label LABEL_212:
            v378 = v367;
            v374 = 8;
            if (v176 == 0) {
                // goto LABEL_380;
            }
            v367 = v176.substring(v368);
            if (((int)(NativeSupport.raw(66869, v396))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v195 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v396 = v195.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v197 = NewGlobalRef(v396);
                v194 = sub_46EF4360ED20(env, 66869, v197);
            }
            if (v367 != 0) {
                v367 = v367.getBytes(v194);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v368 = 0;
                v369.m256i_i64[0] = v367;
                v369.m256i_i32[2] = 0;
                if (v367 != 0) {
                    if ((v369.m256i_i32[2] < v367.length) && (v369.m256i_i32[2] >= 0)) {
                        v201 = GetPrimitiveArrayCritical(v367, 0);
                        v369.m256i_i32[0] = *(v201 + v369.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v367, v201, 2);
                        v369.m256i_i64[0] = ((long)v369.m256i_u32[0]) << 56;
                        v369.m256i_i64[1] = v367;
                        v369.m256i_i32[4] = 1;
                        if ((v369.m256i_i32[4] < v367.length) && (v369.m256i_i32[4] >= 0)) {
                            v203 = GetPrimitiveArrayCritical(v367, 0);
                            v369.m256i_i32[2] = *(v203 + v369.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v367, v203, 2);
                            v369.m256i_i64[2] = 2;
                            v369.m256i_i64[0] = ((long)v369.m256i_u8[8]) << 48;
                            v369.m256i_i64[1] = v367;
                            if ((v369.m256i_i32[4] < v367.length) && (v369.m256i_i32[4] >= 0)) {
                                v205 = GetPrimitiveArrayCritical(v367, 0);
                                v369.m256i_i32[2] = *(v205 + v369.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v367, v205, 2);
                                v369.m256i_i64[2] = 3;
                                v369.m256i_i64[0] = ((long)v369.m256i_u8[8]) << 40;
                                v369.m256i_i64[1] = v367;
                                if ((v369.m256i_i32[4] < v367.length) && (v369.m256i_i32[4] >= 0)) {
                                    v207 = GetPrimitiveArrayCritical(v367, 0);
                                    v369.m256i_i32[2] = *(v207 + v369.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v367, v207, 2);
                                    v369.m256i_i64[2] = 4;
                                    v369.m256i_i64[0] = ((long)v369.m256i_u8[8]) << 32;
                                    v369.m256i_i64[1] = v367;
                                    if ((v369.m256i_i32[4] < v367.length) && (v369.m256i_i32[4] >= 0)) {
                                        v209 = GetPrimitiveArrayCritical(v367, 0);
                                        v369.m256i_i32[2] = *(v209 + v369.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v367, v209, 2);
                                        v369.m256i_i64[2] = 5;
                                        v369.m256i_i64[0] = (int)(v369.m256i_i32[2] << 24);
                                        v369.m256i_i64[1] = v367;
                                        if ((v369.m256i_i32[4] < v367.length) && (v369.m256i_i32[4] >= 0)) {
                                            v211 = GetPrimitiveArrayCritical(v367, 0);
                                            v369.m256i_i32[2] = *(v211 + v369.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v367, v211, 2);
                                            v369.m256i_i64[2] = 6;
                                            v369.m256i_i64[0] = v369.m256i_u8[8] << 16;
                                            v369.m256i_i64[1] = v367;
                                            if ((v369.m256i_i32[4] < v367.length) && (v369.m256i_i32[4] >= 0)) {
                                                v213 = GetPrimitiveArrayCritical(v367, 0);
                                                v369.m256i_i32[2] = *(v213 + v369.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v367, v213, 2);
                                                v369.m256i_i64[2] = 7;
                                                v369.m256i_i64[0] = (int)(v369.m256i_i16[4] << 8);
                                                v369.m256i_i64[1] = v367;
                                                if ((v369.m256i_i32[4] < v367.length) && (v369.m256i_i32[4] >= 0)) {
                                                    v215 = GetPrimitiveArrayCritical(v367, 0);
                                                    v369.m256i_i32[2] = *(v215 + v369.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v367, v215, 2);
                                                    v369.m256i_i64[0] = v369.m256i_u8[8];
                                                    v369.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v369.m256i_u64[1]) = *v369.m256i_i8;
                                                    v369.m256i_i64[0] = v369.m256i_i64[2];
                                                    v369.m256i_i32[2] = 8;
                                                    v217 = new byte[8];
                                                    v369.m256i_i64[1] = v217;
                                                    if (v217 != 0) {
                                                        v393 = 0 + 1;
                                                        while (1) {
                                                            v379 = v374;
                                                            v378 = v378;
                                                            v369.m256i_i64[2] = v217;
                                                            v369.m256i_i32[6] = 0;
                                                            v370 = (int)(SHIBYTE(v369.m256i_i64[1]));
                                                            if (v369.m256i_i32[6] >= v217.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217, v369.m256i_u32[6], 1, v370, String.class);
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v369.m256i_i32[6] = 1;
                                                            v370 = (int)(SBYTE6(v369.m256i_i64[1]));
                                                            v233 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v233) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v369.m256i_i64[1], v369.m256i_u32[6], 1, v370);
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v369.m256i_i32[6] = 2;
                                                            v370 = (int)(SBYTE5(v369.m256i_i64[1]));
                                                            v235 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v235) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v369.m256i_i64[1], v369.m256i_u32[6], 1, v370);
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v369.m256i_i32[6] = 3;
                                                            v237 = (int)(v369.m256i_i64[1] >>> 32);
                                                            v237 = SBYTE4(v369.m256i_i64[1]);
                                                            v238 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v238) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v369.m256i_i64[1], v369.m256i_u32[6], 1, v237);
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v369.m256i_i32[6] = 4;
                                                            v240 = v369.m256i_i64[1] >> 24;
                                                            v240 = SBYTE3(v369.m256i_i64[1]);
                                                            v241 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v241) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v369.m256i_i64[1], v369.m256i_u32[6], 1, v240);
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v369.m256i_i32[6] = 5;
                                                            v243 = v369.m256i_i64[1] >> 16;
                                                            v243 = SBYTE2(v369.m256i_i64[1]);
                                                            v244 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v244) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v369.m256i_i64[1], v369.m256i_u32[6], 1, v243);
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v369.m256i_i32[6] = 6;
                                                            v246 = v369.m256i_i64[1] >> 8;
                                                            v246 = SBYTE1(v369.m256i_i64[1]);
                                                            v247 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v247) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v369.m256i_i64[1], v369.m256i_u32[6], 1, v246);
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v369.m256i_i32[6] = 7;
                                                            v370 = (int)(((int)(v369.m256i_i64[1] >>> 32)) >>> 32);
                                                            v370 = (byte)v369.m256i_i64[1];
                                                            v249 = v369.m256i_i64[1].length;
                                                            if ((v369.m256i_i32[6] >= v249) || (v369.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v369.m256i_i64[1], v369.m256i_u32[6], 1, v370);
                                                            v369.m256i_i64[1] = v367;
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v369.m256i_i64[1] == 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v369.m256i_i64[1] = v369.m256i_i64[1].doFinal(v369.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v369.m256i_i32[4] = 0;
                                                            if (v369.m256i_i64[1] == 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v253 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[4] >= v253) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v369.m256i_i64[1], 0);
                                                            v369.m256i_i32[2] = *(v254 + v369.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v369.m256i_i64[1], v254, 2);
                                                            v369.m256i_i64[1] = ((long)v369.m256i_u32[2]) << 56;
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v369.m256i_i32[6] = 1;
                                                            v255 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v255) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v369.m256i_i64[1], 0);
                                                            v369.m256i_i32[4] = *(v256 + v369.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v369.m256i_i64[1], v256, 2);
                                                            v369.m256i_i64[3] = 2;
                                                            v369.m256i_i64[1] = ((long)v369.m256i_u8[16]) << 48;
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v257 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v257) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v369.m256i_i64[1], 0);
                                                            v369.m256i_i32[4] = *(v258 + v369.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v369.m256i_i64[1], v258, 2);
                                                            v369.m256i_i64[3] = 3;
                                                            v369.m256i_i64[1] = ((long)v369.m256i_u8[16]) << 40;
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v259 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v259) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v369.m256i_i64[1], 0);
                                                            v369.m256i_i32[4] = *(v260 + v369.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v369.m256i_i64[1], v260, 2);
                                                            v369.m256i_i64[3] = 4;
                                                            v369.m256i_i64[1] = ((long)v369.m256i_u8[16]) << 32;
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v261 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v261) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v369.m256i_i64[1], 0);
                                                            v369.m256i_i32[4] = *(v262 + v369.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v369.m256i_i64[1], v262, 2);
                                                            v369.m256i_i64[3] = 5;
                                                            v369.m256i_i64[1] = (int)(v369.m256i_i32[4] << 24);
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v263 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v263) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v264 = GetPrimitiveArrayCritical(v369.m256i_i64[1], 0);
                                                            v369.m256i_i32[4] = *(v264 + v369.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v369.m256i_i64[1], v264, 2);
                                                            v369.m256i_i64[3] = 6;
                                                            v369.m256i_i64[1] = v369.m256i_u8[16] << 16;
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v265 = v369.m256i_i64[1].length;
                                                            if (v369.m256i_i32[6] >= v265) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v266 = GetPrimitiveArrayCritical(v369.m256i_i64[1], 0);
                                                            v369.m256i_i32[4] = *(v266 + v369.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v369.m256i_i64[1], v266, 2);
                                                            v369.m256i_i64[3] = 7;
                                                            v369.m256i_i64[1] = (int)(v369.m256i_i16[8] << 8);
                                                            v369.m256i_i64[2] = v369.m256i_i64[1];
                                                            v267 = v369.m256i_i64[1].length;
                                                            if ((v369.m256i_i32[6] >= v267) || (v369.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v268 = GetPrimitiveArrayCritical(v369.m256i_i64[1], 0);
                                                            v369.m256i_i32[4] = *(v268 + v369.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v369.m256i_i64[1], v268, 2);
                                                            v369.m256i_i64[3] = 255;
                                                            v369.m256i_i64[1] = v369.m256i_u8[16];
                                                            *(v369.m256i_u64[1]) = *v369.m256i_i8;
                                                            v369.m256i_i64[0] = v369.m256i_i64[2];
                                                            if (v374 >= 0xFF) {
                                                            } else {
                                                                v269 = v374 + 1;
                                                            }
                                                            if (v369.m256i_i32[2] != 0) {
                                                                if (v174 == 0) {
                                                                    // goto LABEL_380;
                                                                }
                                                                if ((((int)v368) >= v174.length) || (((int)v368) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v174, (int)v368, 1, v369.m256i_i64[0], Cipher.class);
                                                                v367 = v379;
                                                                v368 = v378;
                                                                if (((int)v379) < ((int)v378)) {
                                                                    if (v269 == 255) {
                                                                    } else {
                                                                        v320 = v269 + 1;
                                                                    }
                                                                    v368 = v379;
                                                                    v324 = v379 + 8;
                                                                    v369.m256i_i32[0] = v379 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(66871, v395))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v289 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v395 = v289.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v291 = NewGlobalRef(v395);
                                                                    v282 = sub_46EF4360ED20(env, 66871, v291);
                                                                }
                                                                v367 = sub_46EF4360F510(env, v282);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v367 == 0) {
                                                                    // goto LABEL_380;
                                                                }
                                                                if ((((int)v282) >= v367.length) || (((int)v282) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v174, (int)v282, 1, v369.m256i_i64[0], String.class);
                                                                v367 = v379;
                                                                v368 = v378;
                                                                if (((int)v379) >= ((int)v378)) {
                                                                    QV.f = v174;
                                                                    v333 = new ConcurrentHashMap();
                                                                    if (v333 != 0) {
                                                                        if (v333 == 0) {
                                                                            // goto LABEL_380;
                                                                        }
                                                                        super.<init>();
                                                                        QV.g = v333;
                                                                        v340 = new HashMap();
                                                                        if (v340 != 0) {
                                                                            if (v340 == 0) {
                                                                                // goto LABEL_380;
                                                                            }
                                                                            super.<init>();
                                                                            QV.Z = v340;
                                                                            v347 = new IdentityHashMap();
                                                                            if (v347 != 0) {
                                                                                if (v347 == 0) {
                                                                                    // goto LABEL_380;
                                                                                }
                                                                                super.<init>();
                                                                                QV.w = v347;
                                                                                v355 = new IdentityHashMap();
                                                                                if (v355 != 0) {
                                                                                    super.<init>();
                                                                                    QV.M = v355;
                                                                                    v360 = new HashMap();
                                                                                    if (v360 != 0) {
                                                                                        if (v360 == 0) {
                                                                                            // goto LABEL_380;
                                                                                        }
                                                                                        super.<init>();
                                                                                        QV.e = v360;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v269 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v278;
                                                            }
                                                            // label LABEL_303:
                                                            v375 = 0;
                                                            v379 = v378;
                                                            v368 = v379;
                                                            v377 = v379 + 8;
                                                            v369.m256i_i32[0] = v379 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v176 == 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v367 = v176.substring(v368);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(66872, v394))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v294 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v394 = v294.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v296 = NewGlobalRef(v394);
                                                                v293 = sub_46EF4360ED20(env, 66872, v296);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v367 == 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v367 = v367.getBytes(v293);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v368 = v393;
                                                            v369.m256i_i64[0] = v367;
                                                            v369.m256i_i32[2] = 0;
                                                            if (v367 == 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v369.m256i_i32[2] >= v367.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v299 = GetPrimitiveArrayCritical(v367, 0);
                                                            v369.m256i_i32[0] = *(v299 + v369.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v367, v299, 2);
                                                            v369.m256i_i64[0] = ((long)v369.m256i_u32[0]) << 56;
                                                            v369.m256i_i64[1] = v367;
                                                            v369.m256i_i32[4] = 1;
                                                            if (v369.m256i_i32[4] >= v367.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v301 = GetPrimitiveArrayCritical(v367, 0);
                                                            v369.m256i_i32[2] = *(v301 + v369.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v367, v301, 2);
                                                            v369.m256i_i64[2] = 2;
                                                            v369.m256i_i64[0] = ((long)v369.m256i_u8[8]) << 48;
                                                            v369.m256i_i64[1] = v367;
                                                            if (v369.m256i_i32[4] >= v367.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v303 = GetPrimitiveArrayCritical(v367, 0);
                                                            v369.m256i_i32[2] = *(v303 + v369.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v367, v303, 2);
                                                            v369.m256i_i64[2] = 3;
                                                            v369.m256i_i64[0] = ((long)v369.m256i_u8[8]) << 40;
                                                            v369.m256i_i64[1] = v367;
                                                            if (v369.m256i_i32[4] >= v367.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v305 = GetPrimitiveArrayCritical(v367, 0);
                                                            v369.m256i_i32[2] = *(v305 + v369.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v367, v305, 2);
                                                            v369.m256i_i64[2] = 4;
                                                            v369.m256i_i64[0] = ((long)v369.m256i_u8[8]) << 32;
                                                            v369.m256i_i64[1] = v367;
                                                            if (v369.m256i_i32[4] >= v367.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v307 = GetPrimitiveArrayCritical(v367, 0);
                                                            v369.m256i_i32[2] = *(v307 + v369.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v367, v307, 2);
                                                            v369.m256i_i64[2] = 5;
                                                            v369.m256i_i64[0] = (int)(v369.m256i_i32[2] << 24);
                                                            v369.m256i_i64[1] = v367;
                                                            if (v369.m256i_i32[4] >= v367.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v309 = GetPrimitiveArrayCritical(v367, 0);
                                                            v369.m256i_i32[2] = *(v309 + v369.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v367, v309, 2);
                                                            v369.m256i_i64[2] = 6;
                                                            v369.m256i_i64[0] = v369.m256i_u8[8] << 16;
                                                            v369.m256i_i64[1] = v367;
                                                            if (v369.m256i_i32[4] >= v367.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v369.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v311 = GetPrimitiveArrayCritical(v367, 0);
                                                            v369.m256i_i32[2] = *(v311 + v369.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v367, v311, 2);
                                                            v369.m256i_i64[2] = 7;
                                                            v369.m256i_i64[0] = (int)(v369.m256i_i16[4] << 8);
                                                            v369.m256i_i64[1] = v367;
                                                            if ((v369.m256i_i32[4] >= v367.length) || (v369.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v313 = GetPrimitiveArrayCritical(v367, 0);
                                                            v369.m256i_i32[2] = *(v313 + v369.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v367, v313, 2);
                                                            *v369.m256i_i8 = v369.m256i_u8[8] | ((int)v369.m256i_u64[0]);
                                                            *(v369.m256i_u64[1]) = *v369.m256i_i8;
                                                            v369.m256i_i64[0] = v369.m256i_i64[2];
                                                            v369.m256i_i32[2] = 8;
                                                            v369.m256i_i64[1] = new byte[8];
                                                            ++v393;
                                                            if (v369.m256i_i64[1] == 0) {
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
            // label LABEL_380:
            // label LABEL_381:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
