package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/c
public class c {

    private long C; // J
    private List V; // Ljava/util/List;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    // native EA: 0x46ef36853850  (()Ljava/util/List;)
    // lift confidence: low
    public List x() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            int v41;
            long v43;
            long v45;
            long v52;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v81;
            long v82;
            long v83;
            long v85;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            byte v101;
            long v103;
            long v104;
            long v107;
            long v110;
            long v114;
            long v116;
            long v121;
            long v122;
            long v127;
            long v129;
            long v132;
            long v133;
            long v135;
            long v137;
            long v142;
            long v143;
            long v147;
            long v153;
            long v155;
            long v162;
            long v167;
            long v176;
            long v178;
            long v184;
            long v188;
            long v189;
            long v192;
            long v193;
            long v199;
            long v200;
            long v204;
            long v206;
            long v208;
            long v215;
            long v217;
            long v222;
            long v223;
            long v228;
            long v230;
            long v233;
            long v234;
            long v236;
            long v237;
            long v240;
            long v242;
            long v249;
            long v254;
            long v263;
            long v265;
            long v272;
            long v274;
            long v280;
            long v284;
            long v290;
            long v293;
            long v296;
            long v301;
            long v302;
            long v303;

        if (c.class == 0) {
            // goto LABEL_4;
        }
        if (c.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = c.a ^ 0x2B88298B6930;
        if (((int)(NativeSupport.raw(56808, v301))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v43 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v45 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v45[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v45[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v45[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v52 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v43.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v60 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v71 = new Object[3];
            v71[0] = v43;
            v71[1] = "\u00c8";
            v71[2] = v69;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v301 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v301 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v77 = NewGlobalRef(v301);
            v301 = sub_46EF4360ED20(a1, 56808, v77);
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
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v19 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v302 = (int)(v19.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v23 = new ArrayList();
        if (v23 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v23 == 0) {
            // goto LABEL_165;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v303 = v302;
        if (v302 != 0) {
            // goto LABEL_26;
            // goto LABEL_96;
        }
        if (self == 0) {
            v81 = env;
            if (NullPointerException.class == 0) {
                v82 = NativeSupport.raw(a1);
                // label LABEL_102:
                v85 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
                        v101 = v82 instanceof Pl;
                        // label LABEL_151:
                        if (v101 != 0) {
                            // goto LABEL_153;
                        }
                        // label LABEL_277:
                        Throw(v82);
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(56811, v301))) != 0) {
                        // label LABEL_105:
                        v88 = env;
                        v89 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v89[0] = v82;
                        v95 = Long.valueOf();
                        v89[1] = v95;
                        v96 = Long.valueOf();
                        v89[2] = v96;
                        v100 = InternalUtil.invokeSpread();
                        if (v100 != 0) {
                            Throw();
                        } else {
                            v272 = env;
                            if (NullPointerException.class == 0) {
                                v104 = NativeSupport.raw(a1);
                                // goto LABEL_149;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_124;
                        // goto LABEL_148;
                    }
                    // label LABEL_124:
                    v104 = NativeSupport.exceptionOccurred();
                    // label LABEL_149:
                    v135 = env;
                    if (Pl.class == 0) {
                        // label LABEL_276:
                        NativeSupport.raw(a1);
                        // goto LABEL_277;
                    }
                    v101 = NativeSupport.raw(a1, v104, Pl.class);
                    // goto LABEL_151;
                    v88 = env;
                    if (Class.class == 0) {
                        // goto LABEL_148;
                    }
                    v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v88 = env;
                    // label LABEL_148:
                    v104 = NativeSupport.raw(a1);
                    // goto LABEL_149;
                    NativeSupport.raw(a1, v107, 2, v110);
                    if (methodType == 0) {
                        // goto LABEL_124;
                    }
                    v114 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_124;
                    }
                    // goto LABEL_124;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_124;
                    }
                    v116 = env;
                    if (self.findStatic == 0) {
                        v104 = NativeSupport.raw(a1);
                        // goto LABEL_149;
                    }
                    v293 = NativeSupport.raw(a1, "c");
                    v103.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_124;
                    }
                    v121 = env;
                    v122 = NativeSupport.raw(a1, 3, Class.class, 0, v293, v114, MethodHandles.Lookup.class, v301);
                    v121 = env;
                    NativeSupport.raw(a1, v122, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_147;
                    }
                    v127 = env;
                    if (Long.TYPE == 0) {
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_295;
                    }
                    v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v122[1] = v129;
                    v122[2] = Long.TYPE;
                    // label LABEL_147:
                    // label LABEL_295:
                    if ((v133 instanceof Pl) == 0) {
                        // label LABEL_309:
                        Throw(v133);
                        // goto LABEL_4;
                    }
                    // label LABEL_153:
                    if (((int)(NativeSupport.raw(56813, v301))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v153 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v155 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v155[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v155[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v155[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v162 = MethodType.methodType();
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
                        v153.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v167 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v167[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v167[1] = Long.TYPE;
                        v167[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v176 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v178 = new Object[3];
                        v178[0] = v153;
                        v178[1] = "\u00c8";
                        v178[2] = v176;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v301 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v301 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v184 = NewGlobalRef(v301);
                        // label LABEL_196:
                        v301 = sub_46EF4360ED20(a1, 56813, v184);
                    }
                    // label LABEL_154:
                    v137 = new Object[3];
                    v137[0] = v133;
                    v142 = Long.valueOf();
                    v137[1] = v142;
                    v143 = Long.valueOf();
                    v137[2] = v143;
                    v147 = InternalUtil.invokeSpread();
                    if (v147 != 0) {
                        Throw();
                        // goto LABEL_4;
                    }
                    // goto LABEL_165;
                    // label LABEL_4:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return null;
                    v121 = env;
                    v274 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                    v274[0] = v103;
                    v274[1] = "\u00c8";
                    v274[2] = v132;
                    v301 = InternalUtil.invokeMethodHandle();
                    v301 = InternalUtil.spreadOf();
                    v280 = NewGlobalRef(v301);
                    v301 = sub_46EF4360ED20(a1, 56811, v280);
                    // goto LABEL_105;
                    // goto LABEL_147;
                    v133 = NativeSupport.raw(a1);
                    // goto LABEL_295;
                    // label LABEL_284:
                    v83 = NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_277;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
        }
        // label LABEL_101:
        v82 = NativeSupport.exceptionOccurred();
        // goto LABEL_102;
        if (v147 != 0) {
            if (self == 0) {
                // label LABEL_96:
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            // label LABEL_26:
            if (c.class == 0) {
                // goto LABEL_4;
            }
            if (self.V == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (List.class == 0) {
                // goto LABEL_4;
            }
            if (self.iterator == 0) {
                // goto LABEL_4;
            }
            if (self.V != 0) {
                v302 = self.V.iterator();
                while (1) {
                    if (self.hasNext == 0) {
                        // goto LABEL_4;
                    }
                    if (v302 == 0) {
                        // goto LABEL_165;
                    }
                    v302 = (int)(v302.hasNext());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)v302) == 0) {
                        // goto LABEL_198;
                    }
                    if (self.next == 0) {
                        // goto LABEL_4;
                    }
                    if (v302 == 0) {
                        // goto LABEL_165;
                    }
                    v302 = v302.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (CP_.class == 0) {
                        // goto LABEL_4;
                    }
                    if ((v302 instanceof CP_) == 0) {
                        // goto LABEL_166;
                    }
                    v303 = v302;
                    if ((v302 == 0) && (v302 == 0)) {
                        // goto LABEL_56;
                    }
                    if (CP_.class == 0) {
                        // goto LABEL_202;
                    }
                    if (self.Z == 0) {
                        // goto LABEL_202;
                    }
                    if (v302 == 0) {
                        v188 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_202:
                            v189 = NativeSupport.exceptionOccurred();
                        } else {
                            v189 = NativeSupport.raw(a1);
                        }
                        v135 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_276;
                        }
                        if ((NativeSupport.raw(a1, v189, Pl.class)) == 0) {
                            // goto LABEL_277;
                        }
                        if (((int)(NativeSupport.raw(56816, v301))) != 0) {
                            // label LABEL_206:
                            v192 = env;
                            v193 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v193[0] = v189;
                            v199 = Long.valueOf();
                            v193[1] = v199;
                            v200 = Long.valueOf();
                            v193[2] = v200;
                            v204 = InternalUtil.invokeSpread();
                            if (v204 != 0) {
                                Throw();
                                // goto LABEL_243;
                            }
                            // label LABEL_241:
                            v236 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_243;
                            v237 = NativeSupport.raw(a1);
                            // label LABEL_244:
                            v135 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_276;
                            }
                            if ((NativeSupport.raw(a1, v237, Pl.class)) == 0) {
                                // goto LABEL_277;
                            }
                            // label LABEL_247:
                            if (((int)(NativeSupport.raw(56817, v301))) != 0) {
                                // goto LABEL_154;
                            }
                            v240 = Object.lookup();
                            v242 = new Class[3];
                            v242[0] = MethodHandles.Lookup.class;
                            v242[1] = String.class;
                            v242[2] = MethodType.class;
                            v249 = MethodType.methodType();
                            v240.findStatic();
                            v254 = new Class[3];
                            v254[0] = Object.class;
                            v254[1] = Long.TYPE;
                            v254[2] = Long.TYPE;
                            v263 = MethodType.methodType();
                            v265 = new Object[3];
                            v265[0] = v240;
                            v265[1] = "\u00c8";
                            v265[2] = v263;
                            v301 = InternalUtil.invokeMethodHandle();
                            v301 = InternalUtil.spreadOf();
                            v184 = NewGlobalRef(v301);
                            // goto LABEL_196;
                            // goto LABEL_4;
                            // label LABEL_243:
                            v237 = NativeSupport.exceptionOccurred();
                            // goto LABEL_244;
                            // label LABEL_279:
                            v237 = NativeSupport.raw(a1);
                            // goto LABEL_244;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_243;
                        }
                        if (lookup == 0) {
                            // goto LABEL_243;
                        }
                        v206 = Object.lookup();
                        // goto LABEL_243;
                        v192 = env;
                        if (Class.class == 0) {
                            // goto LABEL_279;
                        }
                        v208 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v192 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_279;
                        }
                        NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
                        v192 = env;
                        if (String.class == 0) {
                            // goto LABEL_279;
                        }
                        NativeSupport.raw(a1, v208, 1, String.class);
                        v192 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_279;
                        }
                        NativeSupport.raw(a1, v208, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_243;
                        }
                        v215 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_243;
                        }
                        // goto LABEL_243;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_243;
                        }
                        v217 = env;
                        if (self.findStatic == 0) {
                            v237 = NativeSupport.raw(a1);
                            // goto LABEL_244;
                        }
                        v296 = NativeSupport.raw(a1, "c");
                        v206.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_243;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_284;
                        }
                        v222 = env;
                        v223 = NativeSupport.raw(a1, 3, Class.class, 0, v296, v215, MethodHandles.Lookup.class, v301);
                        v222 = env;
                        NativeSupport.raw(a1, v223, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_240;
                        }
                        v228 = env;
                        if (Long.TYPE == 0) {
                            v234 = NativeSupport.raw(a1);
                            // goto LABEL_307;
                        }
                        v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v223[1] = v230;
                        v223[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_240;
                        }
                        v233 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_240;
                        }
                        v222 = env;
                        v284 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
                        v284[0] = v206;
                        v284[1] = "\u00c8";
                        v284[2] = v233;
                        v301 = InternalUtil.invokeMethodHandle();
                        v301 = InternalUtil.spreadOf();
                        v290 = NewGlobalRef(v301);
                        v301 = sub_46EF4360ED20(a1, 56816, v290);
                        // goto LABEL_206;
                        // label LABEL_240:
                        v234 = NativeSupport.exceptionOccurred();
                        // label LABEL_307:
                        if ((v234 instanceof Pl) == 0) {
                            // goto LABEL_309;
                        }
                        // goto LABEL_247;
                        v234 = NativeSupport.raw(a1);
                        // goto LABEL_307;
                    }
                    v302 = (int)(v234.Z());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_202;
                    }
                    v303 = v302;
                    if ((v302 == 0) && (((int)v302) != 0)) {
                        break;
                    }
                    v302 = v302;
                    if (v302 != 0) {
                        // label LABEL_198:
                        // goto LABEL_127;
                    }
                    // label LABEL_58:
                    if (0 >= 0xFF) {
                    } else {
                        v41 = 0 + 1;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_4;
                    }
                }
                if (List.class == 0) {
                    // goto LABEL_243;
                }
                if (self.add == 0) {
                    // goto LABEL_243;
                }
                if (v23 == 0) {
                    // goto LABEL_241;
                }
                v302 = v23.add(v302);
                if (NativeSupport.hasException()) {
                    // goto LABEL_243;
                }
                // label LABEL_56:
                v302 = 0;
                // goto LABEL_58;
                // goto LABEL_4;
            }
            // label LABEL_165:
            // label LABEL_166:
            // goto LABEL_4;
        }
        // label LABEL_127:
        if (0 != 0) {
            PopLocalFrame();
        }
    }

    // native EA: 0x46ef36856e50  ((La/_v;)La/CP_;)
    // lift confidence: low
    public CP_ p(_v arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v24;
            long v26;
            byte v32;
            long v34;
            long v38;
            long v40;
            int v42;
            long v47;
            long v49;
            long v52;
            long v57;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v82;
            long v89;
            long v92;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            long v111;
            byte v115;
            long v117;
            long v119;
            long v126;
            long v128;
            long v133;
            long v134;
            long v139;
            long v141;
            long v145;
            long v146;
            long v148;
            long v150;
            long v156;
            long v157;
            long v161;
            long v164;
            long v166;
            long v173;
            long v178;
            long v181;
            long v189;
            long v191;
            long v197;
            long v199;
            long v201;
            long v207;
            long v209;
            long v216;

        if (c.class == 0) {
            // goto LABEL_4;
        }
        if (c.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(56814, v216))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v47 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v49 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v49[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v49[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v57 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v47.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v64 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v75 = new Object[3];
            v75[0] = v47;
            v75[1] = "\u00c8";
            v75[2] = v73;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v216 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v216 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v81 = NewGlobalRef(v216);
            v216 = sub_46EF4360ED20(a1, 56814, v81);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        if (self == 0) {
            // goto LABEL_143;
        }
        v24 = self.x();
        if (v24 == 0) {
            // goto LABEL_143;
        }
        v26 = v24.iterator();
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v26 == 0) {
                // goto LABEL_143;
            }
            v32 = v26.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v32 == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            v34 = v26.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CP_.class == 0) {
                // goto LABEL_4;
            }
            if ((v34 instanceof CP_) == 0) {
                // goto LABEL_144;
            }
            if (v22 != 0) {
                // goto LABEL_75;
            }
            if (CP_.class == 0) {
                // goto LABEL_83;
            }
            if (self.B == 0) {
                // goto LABEL_83;
            }
            if (v34 == 0) {
                v40 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_83:
                    v89 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_86:
                    v89 = NativeSupport.raw(a1);
                }
                v92 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_175;
                }
                if ((NativeSupport.raw(a1, v89, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(56822, v216))) != 0) {
                        // goto LABEL_90;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_107;
                    }
                    if (lookup == 0) {
                        // goto LABEL_107;
                    }
                    v117 = Object.lookup();
                    // goto LABEL_107;
                    v95 = env;
                    if (Class.class == 0) {
                        // goto LABEL_127;
                    }
                    v119 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v95 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_127;
                    }
                    NativeSupport.raw(a1, v119, 0, MethodHandles.Lookup.class);
                    v95 = env;
                    if (String.class == 0) {
                        // goto LABEL_127;
                    }
                    NativeSupport.raw(a1, v119, 1, String.class);
                    v95 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_127;
                    }
                    NativeSupport.raw(a1, v119, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_107;
                    }
                    v126 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    // goto LABEL_107;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_107;
                    }
                    v128 = env;
                    if (self.findStatic == 0) {
                        v110 = NativeSupport.raw(a1);
                        // goto LABEL_128;
                    }
                    v209 = NativeSupport.raw(a1, "c");
                    v117.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    if (Pl.class == 0) {
                        v161 = NativeSupport.exceptionOccurred();
                        // label LABEL_142:
                        Throw(v161);
                        // goto LABEL_4;
                    }
                    v133 = env;
                    if (Class.class == 0) {
                        // goto LABEL_192;
                    }
                    v134 = NativeSupport.raw(a1, 3, Class.class, 0, v209, v126);
                    v133 = env;
                    if (Object.class == 0) {
                        // goto LABEL_192;
                    }
                    NativeSupport.raw(a1, v134, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_126;
                    }
                    v139 = env;
                    if (Long.TYPE != 0) {
                        v141 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v134[1] = v141;
                        v134[2] = Long.TYPE;
                        // label LABEL_126:
                        // goto LABEL_193;
                        v133 = env;
                        v201 = NativeSupport.raw(a1, 3, Object.class, 0, v134);
                        v201[0] = v117;
                        v201[1] = "\u00c8";
                        v201[2] = v145;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_126;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_126;
                        }
                        v216 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_126;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_126;
                        }
                        v216 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_126;
                        }
                        v207 = NewGlobalRef(v216);
                        v216 = sub_46EF4360ED20(a1, 56822, v207);
                        // label LABEL_90:
                        v95 = env;
                        v96 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v96[0] = v89;
                        v102 = Long.valueOf();
                        v96[1] = v102;
                        v103 = Long.valueOf();
                        v96[2] = v103;
                        v107 = InternalUtil.invokeSpread();
                        v109 = env;
                        if (NativeSupport.hasException()) {
                            v110 = NativeSupport.raw(a1);
                            // goto LABEL_128;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v107 != 0) {
                                Throw(v107);
                                // goto LABEL_107;
                            }
                            v199 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_107;
                            v110 = NativeSupport.raw(a1);
                            // label LABEL_128:
                            v148 = env;
                            if (Pl.class != 0) {
                                v115 = NativeSupport.raw(a1, v110, Pl.class);
                                // label LABEL_130:
                                if (v115 != 0) {
                                    if (((int)(NativeSupport.raw(56824, v216))) != 0) {
                                        // label LABEL_132:
                                        v150 = new Object[3];
                                        v150[0] = v110;
                                        v156 = Long.valueOf();
                                        v150[1] = v156;
                                        v157 = Long.valueOf();
                                        v150[2] = v157;
                                        v161 = InternalUtil.invokeSpread();
                                        if (v161 != 0) {
                                            // goto LABEL_142;
                                        }
                                        // label LABEL_143:
                                        // label LABEL_144:
                                    } else {
                                        v164 = Object.lookup();
                                        v166 = new Class[3];
                                        v166[0] = MethodHandles.Lookup.class;
                                        v166[1] = String.class;
                                        v166[2] = MethodType.class;
                                        v173 = MethodType.methodType();
                                        v164.findStatic();
                                        v178 = new Class[3];
                                        v181 = env;
                                        NativeSupport.raw(a1, v178, 0, Object.class);
                                        v178[1] = Long.TYPE;
                                        v178[2] = Long.TYPE;
                                        v189 = MethodType.methodType();
                                        v191 = new Object[3];
                                        v191[0] = v164;
                                        v191[1] = "\u00c8";
                                        v191[2] = v189;
                                        v216 = InternalUtil.invokeMethodHandle();
                                        v216 = InternalUtil.spreadOf();
                                        v197 = NewGlobalRef(v216);
                                        v216 = sub_46EF4360ED20(a1, 56824, v197);
                                        // goto LABEL_132;
                                    }
                                    // goto LABEL_4;
                                }
                            } else {
                                NativeSupport.raw(a1);
                            }
                            // label LABEL_175:
                            Throw(v110);
                            // goto LABEL_4;
                        }
                        // label LABEL_107:
                        v110 = NativeSupport.exceptionOccurred();
                        // goto LABEL_128;
                        // label LABEL_127:
                        v110 = NativeSupport.raw(a1);
                        // goto LABEL_128;
                        // label LABEL_192:
                        v146 = NativeSupport.raw(a1);
                    } else {
                        v146 = NativeSupport.raw(a1);
                    }
                    // label LABEL_193:
                    v111 = env;
                } else {
                    v111 = env;
                }
                v115 = NativeSupport.raw(a1, v146, Pl.class);
                // goto LABEL_130;
            }
            v38 = v34.B();
            v40 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if ((NativeSupport.raw(a1, v38, arg0)) != 0) {
                // label LABEL_75:
                if (0 == 0) {
                    return null;
                }
                v82 = env;
                // label LABEL_79:
                NativeSupport.raw(a1, v34);
                return null;
            }
            if (0 >= 0xFF) {
            } else {
                v42 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (0 == 0) {
            return null;
        }
        v82 = env;
        // goto LABEL_79;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36858f80  (()J)
    // lift confidence: high
    public long c() {
            return self.C;
    }

    // native EA: 0x46ef36859080  (()Ljava/util/List;)
    // lift confidence: high
    public List h() {
            return self.V;
    }

    // native EA: 0x46ef36859180  ((J)La/c;)
    // lift confidence: high
    public c s(long arg0) {
            return self.C = arg0;
    }

    // native EA: 0x46ef36859280  ((Ljava/util/List;)La/c;)
    // lift confidence: high
    public c B(List arg0) {
            return self.V = arg0;
    }

    // native EA: 0x46ef36859380  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v31;
            long v33;
            long v40;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v74;
            long v76;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v93;
            long v94;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v114;
            byte v115;
            long v117;
            long v118;
            long v120;
            long v123;
            long v127;
            long v129;
            long v134;
            long v135;
            long v140;
            long v142;
            long v145;
            long v146;
            long v148;
            long v150;
            long v152;
            long v159;
            long v164;
            long v173;
            long v175;
            long v181;
            long v186;
            long v189;
            long v193;
            long v195;
            long v200;
            long v201;
            long v206;
            long v208;
            long v212;
            long v213;
            long v216;
            long v221;
            long v222;
            long v226;
            long v227;
            long v230;
            long v232;
            long v239;
            long v244;
            long v253;
            long v255;
            long v262;
            long v263;
            long v268;
            long v269;
            long v275;
            long v276;
            long v280;
            long v282;
            long v283;
            long v285;
            long v286;
            long v290;
            long v291;
            long v297;
            long v298;
            long v302;
            long v304;
            long v305;
            long v307;
            long v310;
            long v314;
            long v316;
            long v321;
            long v322;
            long v327;
            long v329;
            long v332;
            long v333;
            long v336;
            long v341;
            long v342;
            long v346;
            long v348;
            long v350;
            long v357;
            long v362;
            long v371;
            long v373;
            long v379;
            long v383;
            long v390;
            long v392;
            long v397;
            long v398;
            long v403;
            long v405;
            long v409;
            long v410;
            long v414;
            long v416;
            long v423;
            long v428;
            long v437;
            long v439;
            long v446;
            long v448;
            long v450;
            long v452;
            long v458;
            long v462;
            long v464;
            long v470;
            long v474;
            long v480;
            long v484;
            long v490;
            long v493;
            long v496;
            long v499;
            long v502;
            long v507;
            long v509;
            long v510;

        v9 = c.a ^ 0x35730BF5CB30;
        if (((int)(NativeSupport.raw(56818, v507))) == 0) {
            v31 = Object.lookup();
            return false;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            v31.findStatic();
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v31;
            v59[1] = "\u00c8";
            v59[2] = v57;
            v507 = InternalUtil.invokeMethodHandle();
            v507 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v507);
            v507 = sub_46EF4360ED20(a1, 56818, v65);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v509 = (int)(v21.booleanValue());
        if (v509 != 0) {
            v510 = v509;
            // goto LABEL_19;
        }
        if (arg0 == self) {
            return false;
        }
        v510 = 0;
        // label LABEL_19:
        if ((arg0 instanceof c) == 0) {
            // goto LABEL_65;
        }
        if (v509 != 0) {
            v510 = v509;
            // goto LABEL_23;
        }
        if (arg0 != 0) {
            v509 = arg0.g(self);
            if (((int)v509) == 0) {
                return false;
            }
            v510 = 0;
            if (c.class == 0) {
                // goto LABEL_251;
            }
            if (self.c == 0) {
                // goto LABEL_251;
            }
            v509 = self.c();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            v510 = arg0.c();
            if (v509 != v510) {
                return false;
            }
            // label LABEL_23:
            if (self == 0) {
                // goto LABEL_334;
            }
            v509 = self.h();
            if (arg0 == 0) {
                // goto LABEL_334;
            }
            v509 = arg0.h();
            if ((v509 == 0) && (v509 == 0)) {
                return false;
            }
            if (v509 != 0) {
                v509 = v509.equals(v509);
                return false;
            } else {
                v285 = env;
                if (NullPointerException.class == 0) {
                    v286 = NativeSupport.raw(a1);
                    // label LABEL_280:
                    v148 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_418;
                    }
                    if ((NativeSupport.raw(a1, v286, Pl.class)) == 0) {
                        // goto LABEL_419;
                    }
                    if (((int)(NativeSupport.raw(56836, v507))) != 0) {
                        // label LABEL_283:
                        v290 = env;
                        v291 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v291[0] = v286;
                        if (Long.class == 0) {
                            // goto LABEL_299;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_299;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_299;
                        }
                        v297 = Long.valueOf();
                        v291[1] = v297;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_299;
                        }
                        v298 = Long.valueOf();
                        v291[2] = v298;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_299;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_299;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_299;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_299;
                        }
                        v302 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_299;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_299;
                        }
                        if (v302 != 0) {
                            Throw();
                            // label LABEL_299:
                            v305 = NativeSupport.exceptionOccurred();
                            // goto LABEL_386;
                        }
                        v462 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_299;
                        v305 = NativeSupport.raw(a1);
                        // label LABEL_386:
                        v148 = env;
                        if ((NativeSupport.raw(a1, v305, Pl.class)) != 0) {
                            // label LABEL_389:
                            if (((int)(NativeSupport.raw(56838, v507))) != 0) {
                                // goto LABEL_324;
                            }
                            v414 = Object.lookup();
                            return false;
                            v416 = new Class[3];
                            v416[0] = MethodHandles.Lookup.class;
                            v416[1] = String.class;
                            v416[2] = MethodType.class;
                            v423 = MethodType.methodType();
                            return false;
                            v414.findStatic();
                            return false;
                            v428 = new Class[3];
                            v428[0] = Object.class;
                            v428[1] = Long.TYPE;
                            v428[2] = Long.TYPE;
                            v437 = MethodType.methodType();
                            v439 = new Object[3];
                            v439[0] = v414;
                            v439[1] = "\u00c8";
                            v439[2] = v437;
                            v507 = InternalUtil.invokeMethodHandle();
                            v507 = InternalUtil.spreadOf();
                            v379 = NewGlobalRef(v507);
                            // goto LABEL_364;
                        }
                        // label LABEL_419:
                        v227 = env;
                        // goto LABEL_420;
                        // label LABEL_418:
                        NativeSupport.raw(a1);
                        // goto LABEL_419;
                        // label LABEL_385:
                        v305 = NativeSupport.raw(a1);
                        // goto LABEL_386;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_299;
                    }
                    if (lookup == 0) {
                        // goto LABEL_299;
                    }
                    v304 = Object.lookup();
                    // goto LABEL_299;
                    v290 = env;
                    if (Class.class == 0) {
                        // goto LABEL_385;
                    }
                    v383 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v290 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_385;
                    }
                    NativeSupport.raw(a1, v383, 0, MethodHandles.Lookup.class);
                    v290 = env;
                    if (String.class == 0) {
                        // goto LABEL_385;
                    }
                    NativeSupport.raw(a1, v383, 1, String.class);
                    v290 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_385;
                    }
                    NativeSupport.raw(a1, v383, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_299;
                    }
                    v390 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    // goto LABEL_299;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_299;
                    }
                    v392 = env;
                    if (self.findStatic == 0) {
                        v305 = NativeSupport.raw(a1);
                        // goto LABEL_386;
                    }
                    v502 = NativeSupport.raw(a1, "c");
                    v304.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    v397 = env;
                    v398 = NativeSupport.raw(a1, 3, Class.class, 0, v502, v390);
                    v397 = env;
                    NativeSupport.raw(a1, v398, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_384:
                        v410 = NativeSupport.exceptionOccurred();
                        // goto LABEL_481;
                    }
                    v403 = env;
                    if (Long.TYPE == 0) {
                        v410 = NativeSupport.raw(a1);
                        // goto LABEL_481;
                    }
                    v405 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v398[1] = v405;
                    v398[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_384;
                    }
                    v409 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_384;
                    }
                    v397 = env;
                    v484 = NativeSupport.raw(a1, 3, Object.class, 0, v398);
                    v484[0] = v304;
                    v484[1] = "\u00c8";
                    v484[2] = v409;
                    v507 = InternalUtil.invokeMethodHandle();
                    v507 = InternalUtil.spreadOf();
                    v490 = NewGlobalRef(v507);
                    v507 = sub_46EF4360ED20(a1, 56836, v490);
                    // goto LABEL_283;
                    // goto LABEL_384;
                    v410 = NativeSupport.raw(a1);
                    // label LABEL_481:
                    if ((v410 instanceof Pl) != 0) {
                        // goto LABEL_389;
                    }
                    // label LABEL_483:
                    v227 = env;
                    // goto LABEL_420;
                    // goto LABEL_426;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v286 = NativeSupport.exceptionOccurred();
            // goto LABEL_280;
            // goto LABEL_251;
            v262 = env;
            if (NullPointerException.class == 0) {
                v263 = NativeSupport.raw(a1);
                // label LABEL_252:
                v76 = env;
                if ((NativeSupport.raw(a1, v263, Pl.class)) == 0) {
                    if ((v263 instanceof Pl) == 0) {
                        // goto LABEL_419;
                    }
                    // label LABEL_322:
                    // goto LABEL_323;
                }
                if (((int)(NativeSupport.raw(56827, v507))) != 0) {
                    // label LABEL_255:
                    v268 = env;
                    v269 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v269[0] = v263;
                    v275 = Long.valueOf();
                    v269[1] = v275;
                    v276 = Long.valueOf();
                    v269[2] = v276;
                    v280 = InternalUtil.invokeSpread();
                    if (v280 != 0) {
                        Throw();
                    } else {
                        v450 = env;
                        if (NullPointerException.class == 0) {
                            v283 = NativeSupport.raw(a1);
                            // goto LABEL_320;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_275;
                    // goto LABEL_319;
                }
                // label LABEL_275:
                v283 = NativeSupport.exceptionOccurred();
                // label LABEL_320:
                v148 = env;
                if (Pl.class == 0) {
                    // goto LABEL_418;
                }
                if ((NativeSupport.raw(a1, v283, Pl.class)) == 0) {
                    // goto LABEL_419;
                }
                // goto LABEL_322;
                v268 = env;
                if (Class.class == 0) {
                    // goto LABEL_319;
                }
                v307 = NativeSupport.raw(a1, 3, Class.class, 0);
                v268 = env;
                // label LABEL_319:
                v283 = NativeSupport.raw(a1);
                // goto LABEL_320;
                NativeSupport.raw(a1, v307, 2, v310);
                if (methodType == 0) {
                    // goto LABEL_275;
                }
                v314 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                // goto LABEL_275;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_275;
                }
                v316 = env;
                if (self.findStatic == 0) {
                    v283 = NativeSupport.raw(a1);
                    // goto LABEL_320;
                }
                v499 = NativeSupport.raw(a1, "c");
                v282.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                v321 = env;
                v322 = NativeSupport.raw(a1, 3, Class.class, 0, v499, v314);
                v321 = env;
                NativeSupport.raw(a1, v322, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_318;
                }
                v327 = env;
                if (Long.TYPE == 0) {
                    v333 = NativeSupport.raw(a1);
                    // goto LABEL_470;
                }
                v329 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v322[1] = v329;
                v322[2] = Long.TYPE;
                // label LABEL_318:
                // label LABEL_470:
                if ((v333 instanceof Pl) == 0) {
                    // goto LABEL_483;
                }
                // label LABEL_323:
                if (((int)(NativeSupport.raw(56828, v507))) != 0) {
                    // label LABEL_324:
                    v336 = new Object[3];
                    v336[0] = v333;
                    v341 = Long.valueOf();
                    v336[1] = v341;
                    v342 = Long.valueOf();
                    v336[2] = v342;
                    v346 = InternalUtil.invokeSpread();
                    if (v346 == 0) {
                        // label LABEL_334:
                        // label LABEL_66:
                        return false;
                    }
                    // goto LABEL_219;
                }
                v348 = Object.lookup();
                return false;
                v350 = new Class[3];
                v350[0] = MethodHandles.Lookup.class;
                v350[1] = String.class;
                v350[2] = MethodType.class;
                v357 = MethodType.methodType();
                return false;
                v348.findStatic();
                return false;
                v362 = new Class[3];
                v362[0] = Object.class;
                v362[1] = Long.TYPE;
                v362[2] = Long.TYPE;
                v371 = MethodType.methodType();
                v373 = new Object[3];
                v373[0] = v348;
                v373[1] = "\u00c8";
                v373[2] = v371;
                v507 = InternalUtil.invokeMethodHandle();
                v507 = InternalUtil.spreadOf();
                v379 = NewGlobalRef(v507);
                // label LABEL_364:
                v507 = sub_46EF4360ED20(a1, 56828, v379);
                // goto LABEL_324;
                v321 = env;
                v474 = NativeSupport.raw(a1, 3, Object.class, 0, v322);
                v474[0] = v282;
                v474[1] = "\u00c8";
                v474[2] = v332;
                v507 = InternalUtil.invokeMethodHandle();
                v507 = InternalUtil.spreadOf();
                v480 = NewGlobalRef(v507);
                v507 = sub_46EF4360ED20(a1, 56827, v480);
                // goto LABEL_255;
                // goto LABEL_318;
                v333 = NativeSupport.raw(a1);
                // goto LABEL_470;
                // label LABEL_426:
                NativeSupport.exceptionOccurred();
                // goto LABEL_269;
                // label LABEL_268:
                NativeSupport.raw(a1);
                // label LABEL_269:
                // goto LABEL_419;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_251:
            v263 = NativeSupport.exceptionOccurred();
            // goto LABEL_252;
        } else {
            v93 = env;
            if (NullPointerException.class == 0) {
                v94 = NativeSupport.raw(a1);
                // label LABEL_99:
                v76 = env;
                if (Pl.class == 0) {
                    // goto LABEL_268;
                }
                if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                    if ((v94 instanceof Pl) == 0) {
                        // goto LABEL_419;
                    }
                    // label LABEL_149:
                    // label LABEL_150:
                    if (((int)(NativeSupport.raw(56826, v507))) != 0) {
                        // goto LABEL_209;
                    }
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
                    v164[0] = Object.class;
                    v164[1] = Long.TYPE;
                    v164[2] = Long.TYPE;
                    v173 = MethodType.methodType();
                    v175 = new Object[3];
                    v175[0] = v150;
                    v175[1] = "\u00c8";
                    v175[2] = v173;
                    v507 = InternalUtil.invokeMethodHandle();
                    v507 = InternalUtil.spreadOf();
                    v181 = NewGlobalRef(v507);
                    // goto LABEL_248;
                }
                if (((int)(NativeSupport.raw(56825, v507))) != 0) {
                    // label LABEL_102:
                    v99 = env;
                    v100 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v100[0] = v94;
                    v106 = Long.valueOf();
                    v100[1] = v106;
                    v107 = Long.valueOf();
                    v100[2] = v107;
                    v111 = InternalUtil.invokeSpread();
                    if (v111 != 0) {
                        Throw();
                    } else {
                        v446 = env;
                        if (NullPointerException.class == 0) {
                            v114 = NativeSupport.raw(a1);
                            // goto LABEL_147;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_120;
                    // goto LABEL_146;
                }
                // label LABEL_120:
                v114 = NativeSupport.exceptionOccurred();
                // label LABEL_147:
                v148 = env;
                if (Pl.class == 0) {
                    // goto LABEL_418;
                }
                if ((NativeSupport.raw(a1, v114, Pl.class)) == 0) {
                    // goto LABEL_419;
                }
                // goto LABEL_149;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_146;
                }
                v120 = NativeSupport.raw(a1, 3, Class.class, 0);
                v99 = env;
                // label LABEL_146:
                v114 = NativeSupport.raw(a1);
                // goto LABEL_147;
                NativeSupport.raw(a1, v120, 2, v123);
                if (methodType == 0) {
                    // goto LABEL_120;
                }
                v127 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                // goto LABEL_120;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_120;
                }
                v129 = env;
                if (self.findStatic == 0) {
                    v114 = NativeSupport.raw(a1);
                    // goto LABEL_147;
                }
                v493 = NativeSupport.raw(a1, "c");
                v113.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                if (Pl.class == 0) {
                    // goto LABEL_426;
                }
                v134 = env;
                v135 = NativeSupport.raw(a1, 3, Class.class, 0, v493, v127);
                v134 = env;
                NativeSupport.raw(a1, v135, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_145;
                }
                v140 = env;
                if (Long.TYPE == 0) {
                    v146 = NativeSupport.raw(a1);
                    // goto LABEL_445;
                }
                v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v135[1] = v142;
                v135[2] = Long.TYPE;
                // label LABEL_145:
                // label LABEL_445:
                if ((v146 instanceof Pl) == 0) {
                    // goto LABEL_483;
                }
                // goto LABEL_150;
                v134 = env;
                v452 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
                v452[0] = v113;
                v452[1] = "\u00c8";
                v452[2] = v145;
                v507 = InternalUtil.invokeMethodHandle();
                v507 = InternalUtil.spreadOf();
                v458 = NewGlobalRef(v507);
                v507 = sub_46EF4360ED20(a1, 56825, v458);
                // goto LABEL_102;
                // goto LABEL_145;
                v146 = NativeSupport.raw(a1);
                // goto LABEL_445;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v94 = NativeSupport.exceptionOccurred();
        // goto LABEL_99;
        v74 = NativeSupport.exceptionOccurred();
        v76 = env;
        if (Pl.class == 0) {
            // goto LABEL_268;
        }
        if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
            v115 = v74 instanceof Pl;
            // label LABEL_206:
            if (v115 == 0) {
                // goto LABEL_419;
            }
            // label LABEL_208:
            if (((int)(NativeSupport.raw(56823, v507))) == 0) {
                v230 = Object.lookup();
                return false;
                v232 = new Class[3];
                v232[0] = MethodHandles.Lookup.class;
                v232[1] = String.class;
                v232[2] = MethodType.class;
                v239 = MethodType.methodType();
                return false;
                v230.findStatic();
                return false;
                v244 = new Class[3];
                v244[0] = Object.class;
                v244[1] = Long.TYPE;
                v244[2] = Long.TYPE;
                v253 = MethodType.methodType();
                v255 = new Object[3];
                v255[0] = v230;
                v255[1] = "\u00c8";
                v255[2] = v253;
                v507 = InternalUtil.invokeMethodHandle();
                v507 = InternalUtil.spreadOf();
                v181 = NewGlobalRef(v507);
                // label LABEL_248:
                v507 = sub_46EF4360ED20(a1, 56823, v181);
            }
            // label LABEL_209:
            v216 = new Object[3];
            v216[0] = v74;
            v221 = Long.valueOf();
            v216[1] = v221;
            v222 = Long.valueOf();
            v216[2] = v222;
            v226 = InternalUtil.invokeSpread();
            if (v226 != 0) {
                // label LABEL_219:
                v227 = env;
                // label LABEL_420:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_65:
            // goto LABEL_66;
        }
        if (((int)(NativeSupport.raw(56821, v507))) != 0) {
            // label LABEL_83:
            v79 = env;
            v80 = NativeSupport.raw(a1, 3, Object.class, 0);
            v80[0] = v74;
            v86 = Long.valueOf();
            v80[1] = v86;
            v87 = Long.valueOf();
            v80[2] = v87;
            v91 = InternalUtil.invokeSpread();
            if (v91 != 0) {
                Throw();
            } else {
                v448 = env;
                if (NullPointerException.class == 0) {
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_204;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_125;
            // goto LABEL_203;
        }
        // label LABEL_125:
        v118 = NativeSupport.exceptionOccurred();
        // label LABEL_204:
        v148 = env;
        if (Pl.class == 0) {
            // goto LABEL_418;
        }
        v115 = NativeSupport.raw(a1, v118, Pl.class);
        // goto LABEL_206;
        v79 = env;
        if (Class.class == 0) {
            // goto LABEL_203;
        }
        v186 = NativeSupport.raw(a1, 3, Class.class, 0);
        v79 = env;
        // label LABEL_203:
        v118 = NativeSupport.raw(a1);
        // goto LABEL_204;
        NativeSupport.raw(a1, v186, 2, v189);
        if (methodType == 0) {
            // goto LABEL_125;
        }
        v193 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        // goto LABEL_125;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_125;
        }
        v195 = env;
        if (self.findStatic == 0) {
            v118 = NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        v496 = NativeSupport.raw(a1, "c");
        v117.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (Pl.class == 0) {
            // goto LABEL_426;
        }
        v200 = env;
        v201 = NativeSupport.raw(a1, 3, Class.class, 0, v496, v193);
        v200 = env;
        NativeSupport.raw(a1, v201, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_202;
        }
        v206 = env;
        if (Long.TYPE == 0) {
            v213 = NativeSupport.raw(a1);
            // goto LABEL_458;
        }
        v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v201[1] = v208;
        v201[2] = Long.TYPE;
        // label LABEL_202:
        // label LABEL_458:
        if ((v213 instanceof Pl) == 0) {
            // goto LABEL_483;
        }
        // goto LABEL_208;
        v200 = env;
        v464 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
        v464[0] = v117;
        v464[1] = "\u00c8";
        v464[2] = v212;
        v507 = InternalUtil.invokeMethodHandle();
        v507 = InternalUtil.spreadOf();
        v470 = NewGlobalRef(v507);
        v507 = sub_46EF4360ED20(a1, 56821, v470);
        // goto LABEL_83;
        // goto LABEL_202;
        v213 = NativeSupport.raw(a1);
        // goto LABEL_458;
    }

    // native EA: 0x46ef3685eaa0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean g(Object arg0) {
        if ((arg0 != 0) && (c.class != 0)) {
            arg0 instanceof c;
        }
            return arg0 instanceof c;
    }

    // native EA: 0x46ef3685eb00  (()I)
    // lift confidence: low
    public int hashCode() {
            long v8;
            long v12;
            long v16;
            long v20;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v41;
            long v45;
            long v49;
            long v52;
            long v56;
            long v60;
            long v64;
            byte v66;
            long v69;
            long v71;
            long v72;
            long v78;
            long v80;
            long v86;
            long v89;
            long v94;
            long v96;
            long v98;
            long v104;
            long v106;
            long v110;
            long v114;
            long v118;
            long v120;
            long v122;
            long v124;
            long v131;
            long v140;
            long v147;
            long v149;
            long v155;
            long v157;
            long v159;
            long v162;
            long v167;
            long v176;
            long v182;
            long v185;
            long v187;
            long v191;
            long v194;
            long v197;
            long v202;
            long v209;
            long v211;
            long v218;
            long v220;
            long v224;
            long v227;
            long v230;
            long v235;
            long v245;
            long v252;
            long v254;
            long v258;
            long v261;
            long v263;
            long v265;
            long v266;
            long v273;
            long v275;
            long v280;
            long v281;
            long v286;
            long v288;
            long v291;
            long v293;
            long v299;
            long v301;
            long v303;
            long v309;
            long v316;
            long v319;
            long v324;
            long v326;
            long v328;
            long v334;
            long v336;
            long v340;
            long v344;
            long v348;
            long v350;
            long v351;
            byte v353;
            long v354;
            long v356;
            long v357;
            long v362;
            long v363;
            long v367;
            long v369;
            long v371;
            long v376;
            long v378;
            long v385;
            long v389;
            long v398;
            long v400;
            long v406;
            long v408;
            long v413;
            long v414;
            long v418;
            long v425;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            long v442;

        if (((int)(NativeSupport.raw(56831, v436))) == 0) {
            v122 = Object.lookup();
            return 0;
            v124 = new Class[3];
            v124[0] = MethodHandles.Lookup.class;
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v131 = MethodType.methodType();
            v122.findStatic();
            v140 = new Class[2];
            v140[0] = Integer.TYPE;
            v140[1] = Long.TYPE;
            v147 = MethodType.methodType();
            v149 = new Object[3];
            v149[0] = v122;
            v149[1] = "k";
            v149[2] = v147;
            v436 = InternalUtil.invokeMethodHandle();
            v436 = InternalUtil.spreadOf();
            v155 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 56831, v155);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v20.intValue();
        if (self == 0) {
            // goto LABEL_379;
        }
        v442 = self.c();
        if (((int)(NativeSupport.raw(56832, v436))) == 0) {
            v157 = Object.lookup();
            return 0;
            v159 = new Class[3];
            v162 = env;
            NativeSupport.raw(a1, v159, 0, MethodHandles.Lookup.class);
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v167 = MethodType.methodType();
            v157.findStatic();
            v176 = new Class[2];
            v182 = GetStaticObjectField(Long.class);
            v176[0] = v182;
            v176[1] = Long.TYPE;
            v185 = MethodType.methodType();
            v187 = new Object[3];
            v187[0] = v157;
            v187[1] = "\u00c8";
            v187[2] = v185;
            v436 = InternalUtil.invokeMethodHandle();
            v436 = InternalUtil.spreadOf();
            v191 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 56832, v191);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        LOBYTE(MethodType.methodType) = v34.booleanValue();
        if (((int)(NativeSupport.raw(56833, v436))) == 0) {
            v441 = Object.lookup();
            return 0;
            v194 = new Class[3];
            v197 = env;
            NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
            v194[1] = String.class;
            v194[2] = MethodType.class;
            v202 = MethodType.methodType();
            return 0;
            v438 = v441.findStatic();
            v440 = GetStaticObjectField(Integer.class);
            v209 = new Class[2];
            v211 = env;
            NativeSupport.raw(a1, v209, 0, Integer.TYPE);
            v209[1] = Long.TYPE;
            v218 = MethodType.methodType();
            v220 = new Object[3];
            v220[0] = v441;
            v220[1] = "k";
            v220[2] = v218;
            v436 = InternalUtil.invokeMethodHandle();
            v436 = InternalUtil.spreadOf();
            v224 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 56833, v224);
        }
        v37 = new Object[2];
        v41 = Integer.valueOf();
        v37[0] = v41;
        v45 = Long.valueOf();
        v37[1] = v45;
        v49 = InternalUtil.invokeSpread();
        v441 = v49.intValue();
        if (((int)(NativeSupport.raw(56835, v436))) == 0) {
            v437 = Object.lookup();
            return 0;
            v227 = new Class[3];
            v230 = env;
            NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
            v227[1] = String.class;
            v227[2] = MethodType.class;
            v235 = MethodType.methodType();
            v440 = v437.findStatic();
            v245 = new Class[2];
            v245[0] = Integer.TYPE;
            v245[1] = Long.TYPE;
            v252 = MethodType.methodType();
            v254 = new Object[3];
            v254[0] = v437;
            v254[1] = "k";
            v254[2] = v252;
            v436 = InternalUtil.invokeMethodHandle();
            v436 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 56835, v258);
        }
        v52 = new Object[2];
        v56 = Integer.valueOf();
        v52[0] = v56;
        v60 = Long.valueOf();
        v52[1] = v60;
        v64 = InternalUtil.invokeSpread();
        v66 = v64.intValue();
        v438 = v442 >> v66;
        v437 = self.h();
        if (((int)(NativeSupport.raw(56837, v436))) != 0) {
            // label LABEL_95:
            v71 = env;
            v106 = NativeSupport.raw(a1, 2, Object.class, 0);
            v110 = Integer.valueOf();
            v106[0] = v110;
            v114 = Long.valueOf();
            v106[1] = v114;
            v118 = InternalUtil.invokeSpread();
            v440 = v118.intValue();
            if ((MethodType.methodType == 0) || (v437 != 0)) {
                if (v437 != 0) {
                    v437.hashCode();
                    return 0;
                }
                // goto LABEL_379;
            }
            if (((int)(NativeSupport.raw(56841, v436))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_334;
                }
                if (lookup == 0) {
                    // goto LABEL_334;
                }
                v301 = Object.lookup();
                // goto LABEL_334;
                v265 = env;
                if (Class.class == 0) {
                    // goto LABEL_303;
                }
                v303 = NativeSupport.raw(a1, 3, Class.class, 0);
                v265 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_303;
                }
                NativeSupport.raw(a1, v303, 0, MethodHandles.Lookup.class);
                v265 = env;
                if (String.class == 0) {
                    // goto LABEL_303;
                }
                NativeSupport.raw(a1, v303, 1, String.class);
                v265 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_303;
                }
                NativeSupport.raw(a1, v303, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_334;
                }
                v309 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                // goto LABEL_334;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_334;
                }
                v275 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_302;
                }
                NativeSupport.raw(a1, aBxes);
                v301.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (Integer.class == 0) {
                    // goto LABEL_334;
                }
                v316 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_335;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v265 = env;
                if (Class.class == 0) {
                    // goto LABEL_303;
                }
                v319 = NativeSupport.raw(a1, 2, Class.class, 0);
                v319[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_334;
                }
                v316 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_335;
                }
                v324 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v319[1] = v324;
                if (MethodType.class == 0) {
                    // goto LABEL_334;
                }
                v326 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v265 = env;
                if (Object.class == 0) {
                    // label LABEL_303:
                    v350 = NativeSupport.raw(a1);
                    // goto LABEL_336;
                }
                v328 = NativeSupport.raw(a1, 3, Object.class, 0, v319, v309);
                v328[0] = v301;
                v328[1] = "k";
                v328[2] = v326;
                if (InternalUtil.class == 0) {
                    // goto LABEL_334;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_334;
                }
                v436 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_334;
                }
                v436 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v334 = NewGlobalRef(v436);
                v436 = sub_46EF4360ED20(a1, 56841, v334);
            }
            v265 = env;
            v336 = NativeSupport.raw(a1, 2, Object.class, 0);
            v340 = Integer.valueOf();
            v336[0] = v340;
            v344 = Long.valueOf();
            v336[1] = v344;
            v348 = InternalUtil.invokeSpread();
            v348.intValue();
            return 0;
            // goto LABEL_334;
            // goto LABEL_303;
            // goto LABEL_111;
            // goto LABEL_220;
        }
        // label LABEL_111:
        v120 = NativeSupport.exceptionOccurred();
        // goto LABEL_223;
        v71 = env;
        v72 = NativeSupport.raw(a1, 3, Class.class, 0);
        v71 = env;
        NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
        v71 = env;
        NativeSupport.raw(a1, v72, 1, String.class);
        v71 = env;
        NativeSupport.raw(a1, v72, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_111;
        }
        v78 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        // goto LABEL_111;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_111;
        }
        v80 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v69.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (Integer.class == 0) {
                // goto LABEL_111;
            }
            v86 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v71 = env;
            if (Class.class == 0) {
                // goto LABEL_220;
            }
            v89 = NativeSupport.raw(a1, 2, Class.class, 0);
            v89[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_111;
            }
            v86 = env;
            v94 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v89[1] = v94;
            if (MethodType.class == 0) {
                // goto LABEL_111;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v71 = env;
            v98 = NativeSupport.raw(a1, 3, Object.class, 0, v89, v78);
            v98[0] = v69;
            v98[1] = "k";
            v98[2] = v96;
            v436 = InternalUtil.invokeMethodHandle();
            v436 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v436);
            v436 = sub_46EF4360ED20(a1, 56837, v104);
            // goto LABEL_95;
            // goto LABEL_111;
            // goto LABEL_220;
            v120 = NativeSupport.raw(a1);
        } else {
            v120 = NativeSupport.raw(a1);
        }
        // label LABEL_223:
        v261 = env;
        if (Pl.class == 0) {
            // goto LABEL_382;
        }
        if ((NativeSupport.raw(a1, v120, Pl.class)) == 0) {
            // goto LABEL_383;
        }
        if (((int)(NativeSupport.raw(56839, v436))) != 0) {
            // label LABEL_309:
            v356 = env;
            if (Object.class != 0) {
                v357 = NativeSupport.raw(a1, 3, Object.class, 0);
                v357[0] = v120;
                v362 = Long.valueOf();
                v357[1] = v362;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v363 = Long.valueOf();
                v357[2] = v363;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v367 = InternalUtil.invokeSpread();
                v369 = env;
                if (NativeSupport.hasException()) {
                    v350 = NativeSupport.raw(a1);
                    // goto LABEL_336;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_334;
                }
                if (v367 != 0) {
                    Throw(v367);
                    // goto LABEL_334;
                }
                v316 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_334;
                // label LABEL_335:
                v350 = NativeSupport.raw(a1);
                // label LABEL_336:
                v261 = env;
                v353 = NativeSupport.raw(a1, v350, Pl.class);
                // label LABEL_338:
                if (v353 != 0) {
                    // label LABEL_339:
                    if (((int)(NativeSupport.raw(56845, v436))) == 0) {
                        v376 = Object.lookup();
                        return 0;
                        v378 = new Class[3];
                        v378[0] = MethodHandles.Lookup.class;
                        v378[1] = String.class;
                        v378[2] = MethodType.class;
                        v385 = MethodType.methodType();
                        return 0;
                        v439 = v376.findStatic();
                        return 0;
                        v389 = new Class[3];
                        v389[0] = Object.class;
                        v389[1] = Long.TYPE;
                        v389[2] = Long.TYPE;
                        v398 = MethodType.methodType();
                        v400 = new Object[3];
                        v400[0] = v376;
                        v400[1] = "\u00c8";
                        v400[2] = v398;
                        v436 = InternalUtil.invokeMethodHandle();
                        v436 = InternalUtil.spreadOf();
                        v406 = NewGlobalRef(v436);
                        v436 = sub_46EF4360ED20(a1, 56845, v406);
                    }
                    v408 = new Object[3];
                    v408[0] = v350;
                    v413 = Long.valueOf();
                    v408[1] = v413;
                    v414 = Long.valueOf();
                    v408[2] = v414;
                    v351 = InternalUtil.invokeSpread();
                    if (v351 != 0) {
                        // goto LABEL_378;
                    }
                    // label LABEL_379:
                    return 0;
                }
                // label LABEL_383:
                v418 = env;
                // goto LABEL_384;
                // label LABEL_382:
                NativeSupport.raw(a1);
                // goto LABEL_383;
                v371 = NativeSupport.exceptionOccurred();
            } else {
                v371 = NativeSupport.raw(a1);
            }
            v261 = env;
            if ((NativeSupport.raw(a1, v371, Pl.class)) != 0) {
                // goto LABEL_339;
            }
            // goto LABEL_383;
            // goto LABEL_382;
        }
        if (Object.class == 0) {
            // goto LABEL_334;
        }
        if (lookup == 0) {
            // goto LABEL_334;
        }
        v263 = Object.lookup();
        // goto LABEL_334;
        v265 = env;
        v266 = NativeSupport.raw(a1, 3, Class.class, 0);
        v265 = env;
        NativeSupport.raw(a1, v266, 0, MethodHandles.Lookup.class);
        v265 = env;
        NativeSupport.raw(a1, v266, 1, String.class);
        v265 = env;
        NativeSupport.raw(a1, v266, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_334;
        }
        v273 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_334;
        }
        // goto LABEL_334;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_334;
        }
        v275 = env;
        v425 = NativeSupport.raw(a1, "c");
        v439 = v263.findStatic();
        if (Pl.class == 0) {
            v351 = NativeSupport.exceptionOccurred();
            // label LABEL_378:
            v418 = env;
            // label LABEL_384:
            NativeSupport.raw(a1, v351);
            return 0;
        }
        v280 = env;
        v281 = NativeSupport.raw(a1, 3, Class.class, 0, v425, v273, MethodHandles.Lookup.class);
        v280 = env;
        NativeSupport.raw(a1, v281, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_253;
        }
        v286 = env;
        if (Long.TYPE == 0) {
            v299 = NativeSupport.raw(a1);
            // goto LABEL_307;
        }
        v288 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v281[1] = v288;
        v281[2] = Long.TYPE;
        // label LABEL_253:
        // label LABEL_307:
        v353 = v299 instanceof Pl;
        // goto LABEL_338;
        v280 = env;
        v293 = NativeSupport.raw(a1, 3, Object.class, 0, v281);
        v293[0] = v263;
        v293[1] = "\u00c8";
        v293[2] = v291;
        if (InternalUtil.class == 0) {
            // goto LABEL_253;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_253;
        }
        v436 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_253;
        }
        v436 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        v354 = NewGlobalRef(v436);
        v436 = sub_46EF4360ED20(a1, 56839, v354);
        // goto LABEL_309;
        v299 = NativeSupport.raw(a1);
        // goto LABEL_307;
        // label LABEL_334:
        v350 = NativeSupport.exceptionOccurred();
        // goto LABEL_336;
        // label LABEL_302:
        v350 = NativeSupport.raw(a1);
        // goto LABEL_336;
        // goto LABEL_303;
        // label LABEL_220:
        v120 = NativeSupport.raw(a1);
        // goto LABEL_223;
    }

    // native EA: 0x46ef36863930  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v16;
            long v20;
            long v24;
            long v28;
            long v30;
            long v34;
            long v38;
            long v42;
            long v43;
            long v45;
            long v49;
            long v53;
            long v56;
            long v58;
            long v60;
            long v64;
            long v70;
            long v80;
            long v82;
            long v88;
            long v90;
            long v92;
            long v99;
            long v104;
            long v109;
            long v115;
            long v117;
            long v121;
            long v122;
            long v124;
            long v126;
            long v129;
            long v139;
            long v146;
            long v147;
            long v154;
            long v157;
            long v161;
            long v171;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;

        if (self == 0) {
            // goto LABEL_49;
        }
        v177 = self.c();
        if (self != 0) {
            v178 = self.h();
            v178 = String.valueOf(v178);
            v177 = 27899;
            v179 = c.a ^ 0x57E84D3949FB;
            v178 = c.a ^ 0x42183B390B2FBDF1;
            if (((int)(NativeSupport.raw(56840, v171))) == 0) {
                v56 = Object.lookup();
                return null;
                v58 = new Class[3];
                v58[0] = MethodHandles.Lookup.class;
                v60 = env;
                NativeSupport.raw(a1, v58, 1, String.class);
                v58[2] = MethodType.class;
                v64 = MethodType.methodType();
                v175 = v56.findStatic();
                v70 = new Class[2];
                v70[0] = Integer.TYPE;
                v70[1] = Long.TYPE;
                v80 = MethodType.methodType();
                v82 = new Object[3];
                v82[0] = v56;
                v82[1] = "o";
                v82[2] = v80;
                v171 = InternalUtil.invokeMethodHandle();
                v171 = InternalUtil.spreadOf();
                v88 = NewGlobalRef(v171);
                v171 = sub_46EF4360ED20(a1, 56840, v88);
            }
            v16 = new Object[2];
            v20 = Integer.valueOf();
            v16[0] = v20;
            v24 = Long.valueOf();
            v16[1] = v24;
            v28 = InternalUtil.invokeSpread();
            v179 = 10797;
            v181 = c.a ^ 0x57E84D3949FB;
            v180 = c.a ^ 0x3049C840C887FB26;
            if (((int)(NativeSupport.raw(56842, v171))) == 0) {
                v90 = Object.lookup();
                return null;
                v92 = new Class[3];
                v92[0] = MethodHandles.Lookup.class;
                v92[1] = String.class;
                v92[2] = MethodType.class;
                v99 = MethodType.methodType();
                return null;
                v174 = v90.findStatic();
                return null;
                v104 = new Class[2];
                v109 = env;
                NativeSupport.raw(a1, v104, 0, Integer.TYPE);
                v104[1] = Long.TYPE;
                v115 = MethodType.methodType();
                v117 = new Object[3];
                v117[0] = v90;
                v117[1] = "o";
                v117[2] = v115;
                v171 = InternalUtil.invokeMethodHandle();
                v171 = InternalUtil.spreadOf();
                v121 = NewGlobalRef(v171);
                v171 = sub_46EF4360ED20(a1, 56842, v121);
            }
            v30 = new Object[2];
            v34 = Integer.valueOf();
            v30[0] = v34;
            v38 = Long.valueOf();
            v30[1] = v38;
            v42 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(56843, v176))) != 0) {
            } else {
                __rdtsc();
                v122 = NativeSupport.newString(&41);
                v176 = v122.intern();
                v124 = NewGlobalRef(v176);
                v43 = sub_46EF4360ED20(a1, 56843, v124);
            }
            if (((int)(NativeSupport.raw(56844, v171))) == 0) {
                v126 = Object.lookup();
                return null;
                v129 = new Class[5];
                v129[0] = MethodHandles.Lookup.class;
                v129[1] = String.class;
                v129[2] = MethodType.class;
                v129[3] = String.class;
                v129[4] = Object[].class;
                v139 = MethodType.methodType();
                return null;
                v126.findStatic();
                v146 = new Class[5];
                v147 = env;
                NativeSupport.raw(a1, v146, 0, String.class);
                v146[1] = Long.TYPE;
                v146[2] = String.class;
                v146[3] = String.class;
                v146[4] = String.class;
                v154 = MethodType.methodType();
                v157 = new Object[4];
                v157[0] = v126;
                v157[1] = "makeConcatWithConstants";
                v157[2] = v154;
                v157[3] = "\u0001\u0001\u0001\u0001\u0001";
                v171 = InternalUtil.invokeMethodHandle();
                v171 = InternalUtil.spreadOf();
                v161 = NewGlobalRef(v171);
                v171 = sub_46EF4360ED20(a1, 56844, v161);
            }
            v45 = new Object[5];
            v45[0] = v28;
            v49 = Long.valueOf();
            v45[1] = v49;
            v45[2] = v42;
            v45[3] = v178;
            v45[4] = v43;
            v53 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_49:
        }
    }

    public c() {
        // non-native constructor; body in original jar
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef368657b0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef368657c0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef368660b0  ((IJ)Ljava/lang/String;)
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
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3929;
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
        if (c.class == 0) {
            // goto LABEL_186;
        }
        if (c.c == 0) {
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
        if (c.c == 0) {
            // goto LABEL_183;
        }
        v129 = c.c.get(v9);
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
        if (c.class == 0) {
            // goto LABEL_23;
        }
        if (c.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (c.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, c.class, c.d);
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
        if (((int)(NativeSupport.raw(56846, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 56846, v84);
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
        if (((int)(NativeSupport.raw(56847, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 56847, v108);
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
                    v129 = NativeSupport.raw(a1, c.class, c.d);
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
                                    if (c.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= c.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(56852, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 56852, v112);
                                    }
                                    if (c.b[0] == 0) {
                                        break;
                                    }
                                    v129 = c.b[0].getBytes(v106);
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
                                    v129 = c.a(v129);
                                    if (c.c == 0) {
                                        break;
                                    }
                                    v129 = c.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(56848, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&3080289);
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
                v30 = sub_46EF4360ED20(a1, 56848, v58);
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

    // native EA: 0x46ef36867db0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef36867e80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = c.a(v67);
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

    // native EA: 0x46ef368689c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (c.class == 0) {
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
        if (c.class == 0) {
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
        if (((int)(NativeSupport.raw(56849, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&3080289);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 56849, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(56850, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 56850, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(56851, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 56851, v82);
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
            super.<init>(v89, c.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef36869b70  ((IJ)I)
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
            long v162;
            long v180;
            long v181;
            long v182;
            long v183;
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4908;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (c.f == 0) {
            // goto LABEL_206;
        }
        v158 = c.f.get(v9);
        if (v158 != 0) {
            // goto LABEL_13;
        }
        v158 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0;
        }
        v160 = 0;
        v162 = 56;
        v161 = (int)(SHIBYTE(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 1;
        v162 = 48;
        v161 = (int)(SBYTE6(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 2;
        v162 = 40;
        v161 = (int)(SBYTE5(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 3;
        v162 = 32;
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
        v162 = 24;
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
        v162 = 16;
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
        v162 = 8;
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
        if (c.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= c.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(c.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(c.e, v40, 2);
        v158 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0;
        }
        v160 = 0;
        v162 = 56;
        v161 = (int)(SHIBYTE(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 1;
        v162 = 48;
        v161 = (int)(SBYTE6(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 2;
        v162 = 40;
        v161 = (int)(SBYTE5(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 3;
        v162 = 32;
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
        v162 = 24;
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
        v162 = 16;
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
        v162 = 8;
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
        if (c.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = c.g.get(v158);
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
            if (((int)(NativeSupport.raw(56853, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 56853, v119);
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
            if (((int)(NativeSupport.raw(56854, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 56854, v125);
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
                        if (((int)(NativeSupport.raw(56858, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&3080289);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 56858, v155);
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
            v162 = 8;
            v162 = new byte[8];
            if (v162 == 0) {
                // goto LABEL_185;
            }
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
            super.<init>(v162);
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
            if (c.class == 0) {
                // goto LABEL_185;
            }
            if (c.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (c.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, c.class, c.g);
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
        v162 = 2;
        if ((((int)v162) >= v112.length) || (((int)v162) < 0)) {
            // label LABEL_137:
            // goto LABEL_183;
        }
        v161 = v112[v162];
        if (IvParameterSpec.class == 0) {
            // goto LABEL_185;
        }
        v87 = v161 instanceof IvParameterSpec;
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
        if (c.f == 0) {
            // goto LABEL_206;
        }
        v158 = c.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3686be40  ((IJIIJ)I)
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

    // native EA: 0x46ef3686bf10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = c.b(v73);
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

    // native EA: 0x46ef3686cb10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (c.class == 0) {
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
        if (((int)(NativeSupport.raw(56855, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(&3080289);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 56855, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(56856, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 56856, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(56857, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 56857, v86);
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

    // native EA: 0x46ef3686dd80  ((JJ)I)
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
        if (c.class == 0) {
            // goto LABEL_138;
        }
        if (c.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (c.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= c.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (c.i[0] != 0) {
            // goto LABEL_7;
        }
        if (c.class == 0) {
            // goto LABEL_138;
        }
        if (c.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (c.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= c.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((c.h[0] != 0) && ((c.h[0] instanceof String) != 0)) {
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
                    v62 = ((-4) + ((v5 >> 35) & 0x7F)) + ((((-4) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = c.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (c.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = c.h[0].toCharArray();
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
                        if (c.class == 0) {
                            break;
                        }
                        if (c.i == 0) {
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
                        if (c.i == 0) {
                            // goto LABEL_135;
                        }
                        c.i[(int)v6] = v50;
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

    // native EA: 0x46ef3686ec40  (()V)
    // lift confidence: low
    private static void a() {
            long v20;
            long v22;
            long v24;
            long v26;
            long v27;
            long v29;
            long v30;
            long v32;
            long v33;
            long v35;
            long v36;
            long v38;
            long v39;
            long v41;
            long v42;
            long v44;
            long v46;
            long v47;
            long v48;
            long v49;
            long v50;
            long v51;
            long v52;
            long v53;
            Object[] v66 = new Object[4];
            Object[] v68 = new Object[4];
            Object[] v69 = new Object[8];
            Object[] v71 = new Object[6];
            Object[] v72 = new Object[11];

        if (((int)(NativeSupport.raw(56859, v53))) != 0) {
            if (c.h == 0) {
                // goto LABEL_40;
            }
        } else {
            __rdtsc();
            v20 = NativeSupport.newString(&7733272);
            v53 = v20.intern();
            v22 = NewGlobalRef(v53);
            v53 = sub_46EF4360ED20(env, 56859, v22);
            if (c.h == 0) {
                // goto LABEL_40;
            }
        }
        c.h[0] = v53;
        if (((int)(NativeSupport.raw(56860, v52))) != 0) {
        } else {
            __rdtsc();
            v24 = NativeSupport.newString(&0x7001B000F006B);
            v52 = v24.intern();
            v26 = NewGlobalRef(v52);
            v52 = sub_46EF4360ED20(env, 56860, v26);
        }
        c.h[1] = v52;
        if (((int)(NativeSupport.raw(56861, v51))) != 0) {
        } else {
            __rdtsc();
            v27 = NativeSupport.newString(&0x3001C007C0011);
            v51 = v27.intern();
            v29 = NewGlobalRef(v51);
            v51 = sub_46EF4360ED20(env, 56861, v29);
        }
        c.h[2] = v51;
        c.h[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(56862, v50))) != 0) {
            if (c.i != 0) {
                // goto LABEL_23;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v30 = NativeSupport.newString(stack);
            v50 = v30.intern();
            v32 = NewGlobalRef(v50);
            v50 = sub_46EF4360ED20(env, 56862, v32);
            if (c.i != 0) {
                // label LABEL_23:
                c.i[3] = v50;
                if (((int)(NativeSupport.raw(56863, v49))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v33 = NativeSupport.newString(stack);
                    v49 = v33.intern();
                    v35 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 56863, v35);
                }
                c.h[4] = v49;
                if (((int)(NativeSupport.raw(56864, v48))) != 0) {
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
                    v36 = NativeSupport.newString(stack);
                    v48 = v36.intern();
                    v38 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 56864, v38);
                }
                c.h[5] = v48;
                if (((int)(NativeSupport.raw(56865, v47))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v47 = v39.intern();
                    v41 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 56865, v41);
                }
                c.h[6] = v47;
                if (((int)(NativeSupport.raw(56866, v46))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v46 = v42.intern();
                    v44 = NewGlobalRef(v46);
                    v46 = sub_46EF4360ED20(env, 56866, v44);
                }
                c.h[7] = v46;
                return;
            }
        }
        // label LABEL_40:
    }

    // native EA: 0x46ef3686fa10  ((JJ)Ljava/lang/Class;)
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

        v53 = c.a(arg0);
        v54 = v53;
        if (c.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= c.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((c.h[0] == 0) || (v15 = c.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((c.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (c.class == 0) {
            // goto LABEL_41;
        }
        if (c.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (c.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, c.class, c.i);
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
        if (c.class == 0) {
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
        if (c.class == 0) {
            // goto LABEL_41;
        }
        if (c.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, c.class, c.h);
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

    // native EA: 0x46ef368701f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36870670  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (c.class == 0) {
            // goto LABEL_4;
        }
        if (c.a == 0) {
            // goto LABEL_4;
        }
        v30 = c.a(arg0);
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
                if (c.class == 0) {
                    // goto LABEL_4;
                }
                if (c.b == 0) {
                    // goto LABEL_4;
                }
                v30 = c.b(v30);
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

    // native EA: 0x46ef36870a50  ((JJ)Ljava/lang/reflect/Field;)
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

        if (c.class == 0) {
            // goto LABEL_4;
        }
        if (c.a == 0) {
            // goto LABEL_4;
        }
        v150 = c.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (c.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= c.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (c.h[0] != 0) {
            v16 = c.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (c.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (c.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < c.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (c.i[0] != 0) {
                        v150 = c.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (c.i[0] != 0) {
                            v150 = c.i[0].substring(v151);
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
                            if (c.class == 0) {
                                // goto LABEL_4;
                            }
                            if (c.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = c.b(v150);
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
                            if (c.i[0] != 0) {
                                v150 = c.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (c.i[0] != 0) {
                                    v150 = c.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (c.i[0] != 0) {
                                        v150 = c.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = c.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (c.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = c.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (c.h == 0) {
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
                                                if (c.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                c.h[(int)v151] = v124;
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
                                                        if (c.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (c.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = c.b(v150);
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
                                            if (c.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = c.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(56867, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 56867, v94);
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
                                                if (((int)(NativeSupport.raw(56868, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 56868, v148);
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
                                            if (c.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = c.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = c.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (c.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (c.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = c.b(&0x11C7D08AAADA2);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = c.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (c.class == 0) {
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
        v108 = c.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (c.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = c.h[0].getKey();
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

    // native EA: 0x46ef36872a30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef368731b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (c.class == 0) {
            // goto LABEL_4;
        }
        if (c.a == 0) {
            // goto LABEL_4;
        }
        v37 = c.a(arg0);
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
                if (c.class == 0) {
                    // goto LABEL_4;
                }
                if (c.b == 0) {
                    // goto LABEL_4;
                }
                v37 = c.b(v37);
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

    // native EA: 0x46ef36873610  ((JJ)Ljava/lang/reflect/Method;)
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

        if (c.class == 0) {
            // goto LABEL_4;
        }
        if (c.a == 0) {
            // goto LABEL_4;
        }
        v315 = c.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (c.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= c.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((c.h[0] == 0) || (v16 = c.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = c.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (c.h[0] != 0) {
                v315 = c.h[0].getKey();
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
        if (c.class == 0) {
            // goto LABEL_4;
        }
        if (c.b == 0) {
            // goto LABEL_4;
        }
        v315 = c.b(v315);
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
                if (c.class == 0) {
                    // goto LABEL_4;
                }
                if (c.b == 0) {
                    // goto LABEL_4;
                }
                v315 = c.b(v315);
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
        if (c.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (c.a == 0) {
                // goto LABEL_4;
            }
            v315 = c.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(56915, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 56915, v105);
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
                v315 = c.b(&0x11C7D08AAADA2);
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
                            if (c.class == 0) {
                                // goto LABEL_4;
                            }
                            if (c.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = c.b(v315);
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
                        if (c.h == 0) {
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
                        if (c.h == 0) {
                            // goto LABEL_289;
                        }
                        c.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(56918, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 56918, v172);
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
                        if (((int)(NativeSupport.raw(56919, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 56919, v197);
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
                        if (c.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = c.h[0].getName();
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
                        if (c.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = c.h[0].getName();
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
                                if (((int)(NativeSupport.raw(56921, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 56921, v223);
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
                        if (c.class == 0) {
                            // goto LABEL_4;
                        }
                        if (c.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = c.b(&0x11C7D08AAADA2);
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
            if (c.class == 0) {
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

    // native EA: 0x46ef36876b30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 225) {
            if ((((int)v138) != 115) && (((int)v138) != 121)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 248) || (((int)v138) == 226)) {
            // label LABEL_11:
            if (c.class == 0) {
                // goto LABEL_22;
            }
            if (c.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (c.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, c.class, c.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (c.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, c.class, c.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (c.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, c.class, c.a, arg4);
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
                        case 115:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 248:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 121:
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
        if (c.class == 0) {
            // goto LABEL_22;
        }
        if (c.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, c.class, c.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (c.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, c.class, c.h);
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
        if (c.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, c.class, c.a, arg4);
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
                                if (v138 == 200) {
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
        if (((int)(NativeSupport.raw(56869, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 56869, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(56870, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 56870, v110);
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
        if (((int)(NativeSupport.raw(56871, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 56871, v113);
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

    // native EA: 0x46ef36878950  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = c.a(arg0);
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

    // native EA: 0x46ef36878fd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (c.class == 0) {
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
        if (c.class == 0) {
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
        if (((int)(NativeSupport.raw(56872, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&3080289);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 56872, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(56873, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 56873, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(56874, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 56874, v79);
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
            super.<init>(v86, c.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3687a190  (()V)
    // lift confidence: low
    private static void _602f7ac8af4fcf187dd175d5a1b59d9b() {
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
            long v170;
            long v175;
            long v177;
            long v178;
            long v180;
            int v188;
            long v192;
            long v193;
            long v195;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            int v219;
            int v221;
            long v223;
            int v224;
            long v226;
            int v227;
            long v229;
            int v230;
            long v232;
            int v233;
            int v235;
            int v239;
            long v240;
            int v241;
            long v242;
            int v243;
            long v244;
            int v245;
            long v246;
            int v247;
            long v248;
            int v249;
            long v250;
            int v251;
            long v252;
            int v253;
            long v254;
            int v262;
            int v269;
            int v271;
            long v280;
            long v287;
            long v288;
            long v289;
            long v290;
            long v293;
            long v295;
            long v308;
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
            long v319;
            long v320;
            int v369;
            int v372;
            Object[] v373 = new Object[2];
            Object[] v375 = new Object[2];
            Object[] v377 = new Object[4];
            Object[] v379 = new Object[6];
            Object[] v380 = new Object[6];
            Object[] v381 = new Object[20];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v287 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v287 == 0) {
            // goto LABEL_302;
        }
        v287 = v287.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Wv == 0) {
            // goto LABEL_4;
        }
        v287 = odd.Wv(v287);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c.class == 0) {
            // goto LABEL_4;
        }
        if (c.a == 0) {
            // goto LABEL_4;
        }
        c.a = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v287 = 8;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v287 = new Object[(int)v287];
        if (v287 == 0) {
            // goto LABEL_4;
        }
        if (c.h == 0) {
            // goto LABEL_4;
        }
        c.h = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v287 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v287 = new String[(int)v287];
        if (v287 == 0) {
            // goto LABEL_4;
        }
        if (c.i == 0) {
            // goto LABEL_4;
        }
        c.i = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c.a == 0) {
            // goto LABEL_4;
        }
        c.a();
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
        v289.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_302;
        }
        super.<init>(v289);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c.class == 0) {
            // goto LABEL_4;
        }
        if (c.d == 0) {
            // goto LABEL_4;
        }
        c.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = c.a ^ 0x2767BA7D6D9B;
        if (((int)(NativeSupport.raw(56875, v320))) != 0) {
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
            v320 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v320);
            v31 = sub_46EF4360ED20(env, 56875, v51);
        }
        v287 = Cipher.getInstance(v31);
        v288 = (int)(((int)(v287 >>> 32)) >>> 32);
        v288 = 2;
        if (((int)(NativeSupport.raw(56876, v319))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v319 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v319);
            v36 = sub_46EF4360ED20(env, 56876, v54);
        }
        v289.m256i_i64[0] = v36;
        v289.m256i_i64[0] = SecretKeyFactory.getInstance(v289);
        v289.m256i_i32[2] = 8;
        v40 = new byte[8];
        v289.m256i_i64[1] = v40;
        if (v40 != 0) {
            v289.m256i_i64[2] = v40;
            v289.m256i_i32[6] = 0;
            v42 = HIBYTE(c.a);
            v290 = (int)(((int)(v42 >>> 32)) >>> 32);
            v309 = (byte)v42;
            v290 = (byte)v42;
            if ((v289.m256i_i32[6] >= v40.length) || (v289.m256i_i32[6] < 0)) {
                // label LABEL_290:
                // goto LABEL_303;
            }
            NativeSupport.setByteArrayRegion(v40, v289.m256i_u32[6], 1, v290);
            while (1) {
                v289.m256i_i64[2] = v289.m256i_i64[1];
                v289.m256i_i32[6] = 1;
                v290 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v289.m256i_i64[1] == 0) {
                    break;
                }
                v58 = v289.m256i_i64[1].length;
                if ((v289.m256i_i32[6] >= v58) || (v289.m256i_i32[6] < 0)) {
                    // goto LABEL_290;
                }
                NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                if (0 >= 0xFF) {
                    v372 = *v289.m256i_i8;
                    *v289.m256i_i8 = v372;
                } else {
                    v56 = 0 + 1;
                }
                v289.m256i_i32[4] = ++v46;
                v289.m256i_i32[6] = 8;
                if (8 == 64) {
                    v289.m256i_i64[2] = new DESKeySpec();
                    if (v289.m256i_i64[2] != 0) {
                        *(v289.m256i_u64[2]) = *(v289.m256i_u64[1]);
                        v289.m256i_i64[1] = v289.m256i_i64[3];
                        v289.m256i_i64[2] = v289.m256i_i64[3];
                        v289.m256i_i64[3] = v289.m256i_i64[2];
                        if (v289.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v289.m256i_u64[3]);
                        if (v289.m256i_i64[0] == 0) {
                            break;
                        }
                        v289.m256i_i64[0] = v289.m256i_i64[0].generateSecret(v289.m256i_u64[1]);
                        v65 = new IvParameterSpec();
                        v289.m256i_i64[1] = v65;
                        if (v65 != 0) {
                            v289.m256i_i64[2] = v65;
                            v289.m256i_i32[6] = 8;
                            v289.m256i_i64[3] = new byte[8];
                            if (v289.m256i_i64[3] != 0) {
                                if (v289.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v289.m256i_u64[3]);
                                if (v287 == 0) {
                                    break;
                                }
                                v287.init(v288);
                                v287 = 2;
                                v72 = new String[(int)v287];
                                if (v72 != 0) {
                                    v287 = 0;
                                    if (((int)(NativeSupport.raw(56877, v318))) != 0) {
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
                                        v75 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v318 = v75.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v77 = NewGlobalRef(v318);
                                        v74 = sub_46EF4360ED20(env, 56877, v77);
                                    }
                                    v287 = sub_46EF4360F510(env, v74);
                                    v312 = v287;
                                    while (1) {
                                        v308 = v56;
                                        v311 = 0;
                                        v83 = (-1) + 1;
                                        v288 = (-1) + 1;
                                        v84 = (int)(((int)(v288 >>> 32)) >>> 32);
                                        v289.m256i_i32[2] = 48;
                                        v84 = (48 + (-1)) + 1;
                                        v289.m256i_i64[0] = v84;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v74 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v287 = v74.substring(v288);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v288 = -1;
                                        if (((int)(NativeSupport.raw(56878, v317))) != 0) {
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
                                            v317 = v88.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v90 = NewGlobalRef(v317);
                                            v87 = sub_46EF4360ED20(env, 56878, v90);
                                        }
                                        v289.m256i_i64[0] = v87;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v287 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v288 = v287.getBytes(v289);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v289.m256i_i64[0] = v288;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v287 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v288 = v287.doFinal(v289);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (c.class == 0) {
                                            break;
                                        }
                                        if (c.a == 0) {
                                            break;
                                        }
                                        v288 = c.a(v288);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v288 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v288 = v288.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v308) < 0xFF) {
                                            v104 = v308 + 1;
        }
                                        v295 = 0;
                                        v289.m256i_i32[0] = v311;
                                        v289.m256i_i64[0] = v288;
                                        if (v72 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v72[(int)v311] = v288;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v287 = 48 + v83;
                                        v288 = __PAIR64__((int)(v287 >>> 32), v312);
                                        if ((48 + v83) >= ((int)v312)) {
                                            if (c.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (c.b == 0) {
                                                // goto LABEL_4;
                                            }
                                            c.b = v72;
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
                                                // goto LABEL_302;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (c.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (c.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            c.c = v116;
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
                                            v289.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v123 == 0) {
                                                // goto LABEL_302;
                                            }
                                            super.<init>(v289);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (c.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (c.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            c.g = v123;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(56879, v316))) != 0) {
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
                                                v316 = v129.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v131 = NewGlobalRef(v316);
                                                v128 = sub_46EF4360ED20(env, 56879, v131);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v287 = Cipher.getInstance(v128);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v288 = (int)(((int)(v287 >>> 32)) >>> 32);
                                            v288 = 2;
                                            if (((int)(NativeSupport.raw(56880, v315))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v137 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v315 = v137.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v139 = NewGlobalRef(v315);
                                                v136 = sub_46EF4360ED20(env, 56880, v139);
                                            }
                                            v289.m256i_i64[0] = v136;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v289.m256i_i64[0] = SecretKeyFactory.getInstance(v289);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v289.m256i_i32[2] = 8;
                                            v143 = new byte[8];
                                            v289.m256i_i64[1] = v143;
                                            if (v143 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v289.m256i_i64[2] = v143;
                                            v289.m256i_i32[6] = 0;
                                            v290 = __PAIR64__((int)(v42 >>> 32), v309);
                                            if ((v289.m256i_i32[6] >= v143.length) || (v289.m256i_i32[6] < 0)) {
                                                // goto LABEL_290;
                                            }
                                            NativeSupport.setByteArrayRegion(v143, v289.m256i_u32[6], 1, v290);
                                            while (1) {
                                                v289.m256i_i64[2] = v289.m256i_i64[1];
                                                v295 = 1;
                                                v289.m256i_i32[6] = 1;
                                                v155 = ((long)(v30 << 8)) >> 56;
                                                v290 = (int)(((int)(v155 >>> 32)) >>> 32);
                                                v290 = (byte)v155;
                                                if (v289.m256i_i64[1] == 0) {
                                                    // goto LABEL_302;
                                                }
                                                v158 = v289.m256i_i64[1].length;
                                                if ((v289.m256i_i32[6] >= v158) || (v289.m256i_i32[6] < 0)) {
                                                    // goto LABEL_290;
                                                }
                                                NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                if (v295 >= 0xFF) {
                                                    v369 = *v289.m256i_i8;
                                                    *v289.m256i_i8 = v369;
                                                } else {
                                                    v159 = v295 + 1;
                                                }
                                                v147 = v295 + 1;
                                                v289.m256i_i32[4] = v295 + 1;
                                                v289.m256i_i32[6] = 8;
                                                v146 = 8 + 8;
                                                v293 = v159;
                                                if (v146 == 64) {
                                                    v289.m256i_i64[2] = new DESKeySpec();
                                                    if (v289.m256i_i64[2] != 0) {
                                                        *(v289.m256i_u64[2]) = *(v289.m256i_u64[1]);
                                                        v289.m256i_i64[1] = v289.m256i_i64[3];
                                                        v289.m256i_i64[2] = v289.m256i_i64[3];
                                                        v289.m256i_i64[3] = v289.m256i_i64[2];
                                                        if (v289.m256i_i64[2] == 0) {
                                                            // goto LABEL_302;
                                                        }
                                                        super.<init>(v289.m256i_u64[3]);
                                                        if (v289.m256i_i64[0] == 0) {
                                                            // goto LABEL_302;
                                                        }
                                                        v289.m256i_i64[0] = v289.m256i_i64[0].generateSecret(v289.m256i_u64[1]);
                                                        v170 = new IvParameterSpec();
                                                        v289.m256i_i64[1] = v170;
                                                        if (v170 != 0) {
                                                            v289.m256i_i64[2] = v170;
                                                            v289.m256i_i32[6] = 8;
                                                            v289.m256i_i64[3] = new byte[8];
                                                            if (v289.m256i_i64[3] != 0) {
                                                                if (v289.m256i_i64[2] == 0) {
                                                                    // goto LABEL_302;
                                                                }
                                                                super.<init>(v289.m256i_u64[3]);
                                                                if (v287 == 0) {
                                                                    // goto LABEL_302;
                                                                }
                                                                v287.init(v288);
                                                                v287 = 3;
                                                                v175 = new long[3];
                                                                if (v175 != 0) {
                                                                    v287 = 0;
                                                                    if (((int)(NativeSupport.raw(56881, v314))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v178 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v314 = v178.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v180 = NewGlobalRef(v314);
                                                                        v177 = sub_46EF4360ED20(env, 56881, v180);
                                                                    }
                                                                    v287 = sub_46EF4360F510(env, v177);
                                                                    v288 = 0;
                                                                    v289.m256i_i32[0] = 8;
                                                                    while (1) {
                                                                        v310 = 0;
                                                                        v309 = 8;
                                                                        if (self.substring == 0) {
                                                                            break;
                                                                        }
                                                                        if (v177 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v287 = v177.substring(v288);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(56882, v313))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v193 = NativeSupport.newString(stack);
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v313 = v193.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v195 = NewGlobalRef(v313);
                                                                            v192 = sub_46EF4360ED20(env, 56882, v195);
                                                                        }
                                                                        if (self.getBytes == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v287 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v287 = v287.getBytes(v192);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v288 = v310;
                                                                        v289.m256i_i64[0] = v287;
                                                                        v289.m256i_i32[2] = 0;
                                                                        if (v287 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        if (v289.m256i_i32[2] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[2] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v199 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[0] = *(v199 + v289.m256i_i32[2]);
                                                                        ReleasePrimitiveArrayCritical(v287, v199, 2);
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u32[0]) << 56;
                                                                        v289.m256i_i64[1] = v287;
                                                                        v289.m256i_i32[4] = 1;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v201 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v201 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v201, 2);
                                                                        v289.m256i_i64[2] = 2;
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u8[8]) << 48;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v203 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v203 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v203, 2);
                                                                        v289.m256i_i64[2] = 3;
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u8[8]) << 40;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v205 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v205 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v205, 2);
                                                                        v289.m256i_i64[2] = 4;
                                                                        v289.m256i_i64[0] = ((long)v289.m256i_u8[8]) << 32;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v207 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v207 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v207, 2);
                                                                        v289.m256i_i64[2] = 5;
                                                                        v289.m256i_i64[0] = (int)(v289.m256i_i32[2] << 24);
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v209 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v209 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v209, 2);
                                                                        v289.m256i_i64[2] = 6;
                                                                        v289.m256i_i64[0] = v289.m256i_u8[8] << 16;
                                                                        v289.m256i_i64[1] = v287;
                                                                        if (v289.m256i_i32[4] >= v287.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v211 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v211 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v211, 2);
                                                                        v289.m256i_i64[2] = 7;
                                                                        v289.m256i_i64[0] = (int)(v289.m256i_i16[4] << 8);
                                                                        v289.m256i_i64[1] = v287;
                                                                        if ((v289.m256i_i32[4] >= v287.length) || (v289.m256i_i32[4] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v213 = GetPrimitiveArrayCritical(v287, 0);
                                                                        v289.m256i_i32[2] = *(v213 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v287, v213, 2);
                                                                        v289.m256i_i64[0] = v289.m256i_u8[8];
                                                                        v289.m256i_i64[1] = 0xFFFFFFFF;
                                                                        *(v289.m256i_u64[1]) = *v289.m256i_i8;
                                                                        v289.m256i_i64[0] = v289.m256i_i64[2];
                                                                        v289.m256i_i32[2] = 8;
                                                                        v215 = new byte[8];
                                                                        v289.m256i_i64[1] = v215;
                                                                        if (v215 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v289.m256i_i64[2] = v215;
                                                                        v289.m256i_i32[6] = 0;
                                                                        v290 = (int)(SHIBYTE(v289.m256i_u64[1]));
                                                                        if (v289.m256i_i32[6] >= v215.length) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v215, v289.m256i_u32[6], 1, v290, String.class);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 1;
                                                                        v290 = (int)(SBYTE6(v289.m256i_u64[1]));
                                                                        v219 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v219) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 2;
                                                                        v290 = (int)(SBYTE5(v289.m256i_u64[1]));
                                                                        v221 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v221) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 3;
                                                                        v223 = (int)(v289.m256i_u64[1] >>> 32);
                                                                        v223 = SBYTE4(v289.m256i_u64[1]);
                                                                        v224 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v224) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v223);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 4;
                                                                        v226 = v289.m256i_u64[1] >> 24;
                                                                        v226 = SBYTE3(v289.m256i_u64[1]);
                                                                        v227 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v227) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v226);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 5;
                                                                        v229 = v289.m256i_u64[1] >> 16;
                                                                        v229 = SBYTE2(v289.m256i_u64[1]);
                                                                        v230 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v230) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v229);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 6;
                                                                        v232 = v289.m256i_u64[1] >> 8;
                                                                        v232 = SBYTE1(v289.m256i_u64[1]);
                                                                        v233 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v233) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v232);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 7;
                                                                        v290 = (int)(((int)(v289.m256i_u64[1] >>> 32)) >>> 32);
                                                                        v290 = (byte)v289.m256i_u64[1];
                                                                        v235 = v289.m256i_i64[1].length;
                                                                        if ((v289.m256i_i32[6] >= v235) || (v289.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v289.m256i_i64[1], v289.m256i_u32[6], 1, v290);
                                                                        v289.m256i_i64[1] = v287;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        if (Cipher.class == 0) {
                                                                            break;
                                                                        }
                                                                        if (self.doFinal == 0) {
                                                                            break;
                                                                        }
                                                                        if (v289.m256i_i64[1] == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v289.m256i_i64[1] = v289.m256i_i64[1].doFinal(v289.m256i_u64[2]);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        v289.m256i_i32[4] = 0;
                                                                        if (v289.m256i_i64[1] == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        v239 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[4] >= v239) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[4] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v240 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[2] = *(v240 + v289.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v240, 2);
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u32[2]) << 56;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v289.m256i_i32[6] = 1;
                                                                        v241 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v241) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v242 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v242 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v242, 2);
                                                                        v289.m256i_i64[3] = 2;
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u8[16]) << 48;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v243 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v243) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v244 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v244 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v244, 2);
                                                                        v289.m256i_i64[3] = 3;
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u8[16]) << 40;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v245 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v245) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v246 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v246 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v246, 2);
                                                                        v289.m256i_i64[3] = 4;
                                                                        v289.m256i_i64[1] = ((long)v289.m256i_u8[16]) << 32;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v247 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v247) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v248 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v248 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v248, 2);
                                                                        v289.m256i_i64[3] = 5;
                                                                        v289.m256i_i64[1] = (int)(v289.m256i_i32[4] << 24);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v249 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v249) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v250 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v250 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v250, 2);
                                                                        v289.m256i_i64[3] = 6;
                                                                        v289.m256i_i64[1] = v289.m256i_u8[16] << 16;
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v251 = v289.m256i_i64[1].length;
                                                                        if (v289.m256i_i32[6] >= v251) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        if (v289.m256i_i32[6] < 0) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v252 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v252 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v252, 2);
                                                                        v289.m256i_i64[3] = 7;
                                                                        v289.m256i_i64[1] = (int)(v289.m256i_i16[8] << 8);
                                                                        v289.m256i_i64[2] = v289.m256i_i64[1];
                                                                        v253 = v289.m256i_i64[1].length;
                                                                        if ((v289.m256i_i32[6] >= v253) || (v289.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        v254 = GetPrimitiveArrayCritical(v289.m256i_i64[1], 0);
                                                                        v289.m256i_i32[4] = *(v254 + v289.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v289.m256i_i64[1], v254, 2);
                                                                        v289.m256i_i64[3] = 255;
                                                                        v289.m256i_i64[1] = v289.m256i_u8[16];
                                                                        *(v289.m256i_u64[1]) = *v289.m256i_i8;
                                                                        v289.m256i_i64[0] = v289.m256i_i64[2];
                                                                        if (v293 < 0xFF) {
                                                                            v262 = v293 + 1;
        }
                                                                        if (v175 == 0) {
                                                                            // goto LABEL_302;
                                                                        }
                                                                        if ((((int)v288) >= v175.length) || (((int)v288) < 0)) {
                                                                            // goto LABEL_290;
                                                                        }
                                                                        SetLongArrayRegion(v175, (int)v288, 1, v289.m256i_i64[0], Cipher.class);
                                                                        v287 = v309;
                                                                        v288 = v287;
                                                                        if (((int)v309) >= v287) {
                                                                            c.e = v175;
                                                                            v280 = new ConcurrentHashMap();
                                                                            if (v280 != 0) {
                                                                                if (v280 == 0) {
                                                                                    // goto LABEL_302;
                                                                                }
                                                                                super.<init>();
                                                                                c.f = v280;
                                                                            }
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (0 == 255) {
                                                                        } else {
                                                                            v269 = 0 + 1;
                                                                        }
                                                                        v288 = v309;
                                                                        v271 = v309 + 8;
                                                                        v289.m256i_i32[0] = v309 + 8;
                                                                        v188 = v310 + 1;
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                        v288 = 48 + v83;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v74 == 0) {
                                            // goto LABEL_302;
                                        }
                                        v287 = v74.charAt(v288);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v74) == 255) {
                                        } else {
                                            v109 = v74 + 1;
                                        }
                                        v81 = v289.m256i_i64[1] + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_302:
            // label LABEL_303:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
