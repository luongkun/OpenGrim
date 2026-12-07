package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Mt
public class Mt {

    public static int Z; // I
    private List s; // Ljava/util/List;
    private long L; // J
    private static boolean T; // Z
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    // native EA: 0x46ef3ce02480  (()Ljava/util/List;)
    // lift confidence: low
    public List g() {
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

        if (Mt.class == 0) {
            // goto LABEL_4;
        }
        if (Mt.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = Mt.a ^ 0x2337304124CB;
        if (((int)(NativeSupport.raw(73969, v301))) == 0) {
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
            v71[1] = "\u00fd";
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
            v301 = sub_46EF4360ED20(a1, 73969, v77);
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
                    if (((int)(NativeSupport.raw(73970, v301))) != 0) {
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
                    if (((int)(NativeSupport.raw(73971, v301))) == 0) {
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
                        v178[1] = "\u00fd";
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
                        v301 = sub_46EF4360ED20(a1, 73971, v184);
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
                    v274[1] = "\u00fd";
                    v274[2] = v132;
                    v301 = InternalUtil.invokeMethodHandle();
                    v301 = InternalUtil.spreadOf();
                    v280 = NewGlobalRef(v301);
                    v301 = sub_46EF4360ED20(a1, 73970, v280);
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
            if (Mt.class == 0) {
                // goto LABEL_4;
            }
            if (self.s == 0) {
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
            if (self.s != 0) {
                v302 = self.s.iterator();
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
                    if (nk.class == 0) {
                        // goto LABEL_4;
                    }
                    if ((v302 instanceof nk) == 0) {
                        // goto LABEL_166;
                    }
                    v303 = v302;
                    if ((v302 == 0) && (v302 == 0)) {
                        // goto LABEL_56;
                    }
                    if (nk.class == 0) {
                        // goto LABEL_202;
                    }
                    if (self.j == 0) {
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
                        if (((int)(NativeSupport.raw(73973, v301))) != 0) {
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
                            if (((int)(NativeSupport.raw(73974, v301))) != 0) {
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
                            v265[1] = "\u00fd";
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
                        v284[1] = "\u00fd";
                        v284[2] = v233;
                        v301 = InternalUtil.invokeMethodHandle();
                        v301 = InternalUtil.spreadOf();
                        v290 = NewGlobalRef(v301);
                        v301 = sub_46EF4360ED20(a1, 73973, v290);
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
                    v302 = (int)(v234.j());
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

    // native EA: 0x46ef3ce05a80  (()Ljava/util/List;)
    // lift confidence: high
    public List X() {
            return self.s;
    }

    // native EA: 0x46ef3ce05b80  (()J)
    // lift confidence: high
    public long s() {
            return self.;
    }

    // native EA: 0x46ef3ce05c80  ((Ljava/util/List;)La/Mt;)
    // lift confidence: high
    public Mt f(List arg0) {
            return self.s = arg0;
    }

    // native EA: 0x46ef3ce05d80  ((J)La/Mt;)
    // lift confidence: high
    public Mt z(long arg0) {
            return self.L = arg0;
    }

    // native EA: 0x46ef3ce05e80  ((Ljava/lang/Object;)Z)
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

        v9 = Mt.a ^ 0x6DF24C085B8;
        if (((int)(NativeSupport.raw(73975, v507))) == 0) {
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
            v59[1] = "\u00fd";
            v59[2] = v57;
            v507 = InternalUtil.invokeMethodHandle();
            v507 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v507);
            v507 = sub_46EF4360ED20(a1, 73975, v65);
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
        if ((arg0 instanceof Mt) == 0) {
            // goto LABEL_65;
        }
        if (v509 != 0) {
            v510 = v509;
            // goto LABEL_23;
        }
        if (arg0 != 0) {
            v509 = arg0.z(self);
            if (((int)v509) == 0) {
                return false;
            }
            v510 = 0;
            if (Mt.class == 0) {
                // goto LABEL_251;
            }
            if (self.s == 0) {
                // goto LABEL_251;
            }
            v509 = self.s();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            v510 = arg0.s();
            if (v509 != v510) {
                return false;
            }
            // label LABEL_23:
            if (self == 0) {
                // goto LABEL_334;
            }
            v509 = self.X();
            if (arg0 == 0) {
                // goto LABEL_334;
            }
            v509 = arg0.X();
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
                    if (((int)(NativeSupport.raw(73987, v507))) != 0) {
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
                            if (((int)(NativeSupport.raw(73988, v507))) != 0) {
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
                            v439[1] = "\u00fd";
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
                    v484[1] = "\u00fd";
                    v484[2] = v409;
                    v507 = InternalUtil.invokeMethodHandle();
                    v507 = InternalUtil.spreadOf();
                    v490 = NewGlobalRef(v507);
                    v507 = sub_46EF4360ED20(a1, 73987, v490);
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
                if (((int)(NativeSupport.raw(73982, v507))) != 0) {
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
                if (((int)(NativeSupport.raw(73983, v507))) != 0) {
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
                v373[1] = "\u00fd";
                v373[2] = v371;
                v507 = InternalUtil.invokeMethodHandle();
                v507 = InternalUtil.spreadOf();
                v379 = NewGlobalRef(v507);
                // label LABEL_364:
                v507 = sub_46EF4360ED20(a1, 73983, v379);
                // goto LABEL_324;
                v321 = env;
                v474 = NativeSupport.raw(a1, 3, Object.class, 0, v322);
                v474[0] = v282;
                v474[1] = "\u00fd";
                v474[2] = v332;
                v507 = InternalUtil.invokeMethodHandle();
                v507 = InternalUtil.spreadOf();
                v480 = NewGlobalRef(v507);
                v507 = sub_46EF4360ED20(a1, 73982, v480);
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
                    if (((int)(NativeSupport.raw(73981, v507))) != 0) {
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
                    v175[1] = "\u00fd";
                    v175[2] = v173;
                    v507 = InternalUtil.invokeMethodHandle();
                    v507 = InternalUtil.spreadOf();
                    v181 = NewGlobalRef(v507);
                    // goto LABEL_248;
                }
                if (((int)(NativeSupport.raw(73980, v507))) != 0) {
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
                v452[1] = "\u00fd";
                v452[2] = v145;
                v507 = InternalUtil.invokeMethodHandle();
                v507 = InternalUtil.spreadOf();
                v458 = NewGlobalRef(v507);
                v507 = sub_46EF4360ED20(a1, 73980, v458);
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
            if (((int)(NativeSupport.raw(73979, v507))) == 0) {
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
                v255[1] = "\u00fd";
                v255[2] = v253;
                v507 = InternalUtil.invokeMethodHandle();
                v507 = InternalUtil.spreadOf();
                v181 = NewGlobalRef(v507);
                // label LABEL_248:
                v507 = sub_46EF4360ED20(a1, 73979, v181);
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
        if (((int)(NativeSupport.raw(73978, v507))) != 0) {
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
        v464[1] = "\u00fd";
        v464[2] = v212;
        v507 = InternalUtil.invokeMethodHandle();
        v507 = InternalUtil.spreadOf();
        v470 = NewGlobalRef(v507);
        v507 = sub_46EF4360ED20(a1, 73978, v470);
        // goto LABEL_83;
        // goto LABEL_202;
        v213 = NativeSupport.raw(a1);
        // goto LABEL_458;
    }

    // native EA: 0x46ef3ce0b5a0  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean z(Object arg0) {
        if ((arg0 != 0) && (Mt.class != 0)) {
            arg0 instanceof Mt;
        }
            return arg0 instanceof Mt;
    }

    // native EA: 0x46ef3ce0b600  (()I)
    // lift confidence: low
    public int hashCode() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            long v26;
            long v30;
            long v34;
            long v38;
            long v42;
            long v46;
            long v50;
            long v53;
            long v57;
            long v61;
            long v65;
            byte v67;
            long v70;
            long v72;
            long v73;
            long v79;
            long v81;
            long v87;
            long v90;
            long v95;
            long v97;
            long v99;
            long v105;
            long v107;
            long v111;
            long v115;
            long v119;
            long v121;
            long v123;
            long v125;
            long v132;
            long v140;
            long v146;
            long v149;
            long v151;
            long v157;
            long v159;
            long v161;
            long v164;
            long v169;
            long v179;
            long v187;
            long v189;
            long v193;
            long v196;
            long v199;
            long v204;
            long v211;
            long v213;
            long v220;
            long v222;
            long v226;
            long v229;
            long v232;
            long v247;
            long v255;
            long v257;
            long v261;
            long v264;
            long v266;
            long v268;
            long v269;
            long v276;
            long v278;
            long v283;
            long v284;
            long v289;
            long v291;
            long v294;
            long v296;
            long v302;
            long v304;
            long v306;
            long v313;
            long v320;
            long v323;
            long v328;
            long v330;
            long v332;
            long v338;
            long v340;
            long v344;
            long v348;
            long v352;
            long v354;
            long v355;
            byte v357;
            long v358;
            long v360;
            long v361;
            long v366;
            long v367;
            long v371;
            long v373;
            long v375;
            long v380;
            long v382;
            long v389;
            long v393;
            long v402;
            long v404;
            long v410;
            long v412;
            long v417;
            long v418;
            long v422;
            long v429;
            long v440;
            long v441;
            long v442;
            long v443;
            long v444;
            long v445;
            long v446;
            long v447;

        if (((int)(NativeSupport.raw(73989, v440))) == 0) {
            v123 = Object.lookup();
            return 0;
            v125 = new Class[3];
            v125[0] = MethodHandles.Lookup.class;
            v125[1] = String.class;
            v125[2] = MethodType.class;
            v132 = MethodType.methodType();
            v123.findStatic();
            v140 = new Class[2];
            v146 = GetStaticObjectField(Long.class);
            v140[0] = v146;
            v140[1] = Long.TYPE;
            v149 = MethodType.methodType();
            v151 = new Object[3];
            v151[0] = v123;
            v151[1] = "\u00fd";
            v151[2] = v149;
            v440 = InternalUtil.invokeMethodHandle();
            v440 = InternalUtil.spreadOf();
            v157 = NewGlobalRef(v440);
            v440 = sub_46EF4360ED20(a1, 73989, v157);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        LOBYTE(Boolean.TYPE) = v20;
        if (((int)(NativeSupport.raw(73990, v440))) == 0) {
            v159 = Object.lookup();
            return 0;
            v161 = new Class[3];
            v164 = env;
            NativeSupport.raw(a1, v161, 0, MethodHandles.Lookup.class);
            v161[1] = String.class;
            v161[2] = MethodType.class;
            v169 = MethodType.methodType();
            v159.findStatic();
            v179 = new Class[2];
            v179[0] = Integer.TYPE;
            v179[1] = Long.TYPE;
            v187 = MethodType.methodType();
            v189 = new Object[3];
            v189[0] = v159;
            v189[1] = "d";
            v189[2] = v187;
            v440 = InternalUtil.invokeMethodHandle();
            v440 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v440);
            v440 = sub_46EF4360ED20(a1, 73990, v193);
        }
        v22 = new Object[2];
        v26 = Integer.valueOf();
        v22[0] = v26;
        v30 = Long.valueOf();
        v22[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v34.intValue();
        if (self == 0) {
            // goto LABEL_379;
        }
        v444 = self.s();
        if (((int)(NativeSupport.raw(73991, v440))) == 0) {
            v445 = Object.lookup();
            return 0;
            v196 = new Class[3];
            v199 = env;
            NativeSupport.raw(a1, v196, 0, MethodHandles.Lookup.class);
            v196[1] = String.class;
            v196[2] = MethodType.class;
            v204 = MethodType.methodType();
            return 0;
            v443 = v445.findStatic();
            v442 = GetStaticObjectField(Integer.class);
            v211 = new Class[2];
            v213 = env;
            NativeSupport.raw(a1, v211, 0, Integer.TYPE);
            v211[1] = Long.TYPE;
            v220 = MethodType.methodType();
            v222 = new Object[3];
            v222[0] = v445;
            v222[1] = "d";
            v222[2] = v220;
            v440 = InternalUtil.invokeMethodHandle();
            v440 = InternalUtil.spreadOf();
            v226 = NewGlobalRef(v440);
            v440 = sub_46EF4360ED20(a1, 73991, v226);
        }
        v38 = new Object[2];
        v42 = Integer.valueOf();
        v38[0] = v42;
        v46 = Long.valueOf();
        v38[1] = v46;
        v50 = InternalUtil.invokeSpread();
        v445 = v50.intValue();
        if (((int)(NativeSupport.raw(73992, v440))) == 0) {
            v441 = Object.lookup();
            return 0;
            v229 = new Class[3];
            v232 = env;
            NativeSupport.raw(a1, v229, 0, MethodHandles.Lookup.class);
            v229[1] = String.class;
            v229[2] = MethodType.class;
            v442 = MethodType.methodType();
            v447 = v441.findStatic();
            v247 = new Class[2];
            v247[0] = Integer.TYPE;
            v247[1] = Long.TYPE;
            v255 = MethodType.methodType();
            v257 = new Object[3];
            v257[0] = v441;
            v257[1] = "d";
            v257[2] = v255;
            v440 = InternalUtil.invokeMethodHandle();
            v440 = InternalUtil.spreadOf();
            v261 = NewGlobalRef(v440);
            v440 = sub_46EF4360ED20(a1, 73992, v261);
        }
        v53 = new Object[2];
        v57 = Integer.valueOf();
        v53[0] = v57;
        v61 = Long.valueOf();
        v53[1] = v61;
        v65 = InternalUtil.invokeSpread();
        v67 = v65.intValue();
        v443 = v444 >> v67;
        v441 = self.X();
        if (((int)(NativeSupport.raw(73993, v440))) != 0) {
            // label LABEL_95:
            v72 = env;
            v107 = NativeSupport.raw(a1, 2, Object.class, 0);
            v111 = Integer.valueOf();
            v107[0] = v111;
            v115 = Long.valueOf();
            v107[1] = v115;
            v119 = InternalUtil.invokeSpread();
            v442 = v119.intValue();
            if ((((int)Boolean.TYPE) != 0) || (v441 != 0)) {
                if (v441 != 0) {
                    v441.hashCode();
                    return 0;
                }
                // goto LABEL_379;
            }
            if (((int)(NativeSupport.raw(73995, v440))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_334;
                }
                if (lookup == 0) {
                    // goto LABEL_334;
                }
                v304 = Object.lookup();
                // goto LABEL_334;
                v268 = env;
                if (Class.class == 0) {
                    // goto LABEL_303;
                }
                v306 = NativeSupport.raw(a1, 3, Class.class, 0);
                v268 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_303;
                }
                NativeSupport.raw(a1, v306, 0, MethodHandles.Lookup.class);
                v268 = env;
                if (String.class == 0) {
                    // goto LABEL_303;
                }
                NativeSupport.raw(a1, v306, 1, String.class);
                v268 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_303;
                }
                NativeSupport.raw(a1, v306, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_334;
                }
                v313 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                // goto LABEL_334;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_334;
                }
                v278 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_302;
                }
                NativeSupport.raw(a1, aBxes);
                v446 = v304.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (Integer.class == 0) {
                    // goto LABEL_334;
                }
                v320 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_335;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v268 = env;
                if (Class.class == 0) {
                    // goto LABEL_303;
                }
                v323 = NativeSupport.raw(a1, 2, Class.class, 0);
                v323[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_334;
                }
                v320 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_335;
                }
                v328 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v323[1] = v328;
                if (MethodType.class == 0) {
                    // goto LABEL_334;
                }
                v330 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v268 = env;
                if (Object.class == 0) {
                    // label LABEL_303:
                    v354 = NativeSupport.raw(a1);
                    // goto LABEL_336;
                }
                v332 = NativeSupport.raw(a1, 3, Object.class, 0, v323, v313);
                v332[0] = v304;
                v332[1] = "d";
                v332[2] = v330;
                if (InternalUtil.class == 0) {
                    // goto LABEL_334;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_334;
                }
                v440 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_334;
                }
                v440 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v338 = NewGlobalRef(v440);
                v440 = sub_46EF4360ED20(a1, 73995, v338);
            }
            v268 = env;
            v340 = NativeSupport.raw(a1, 2, Object.class, 0);
            v344 = Integer.valueOf();
            v340[0] = v344;
            v348 = Long.valueOf();
            v340[1] = v348;
            v352 = InternalUtil.invokeSpread();
            v352.intValue();
            return 0;
            // goto LABEL_334;
            // goto LABEL_303;
            // goto LABEL_111;
            // goto LABEL_220;
        }
        // label LABEL_111:
        v121 = NativeSupport.exceptionOccurred();
        // goto LABEL_223;
        v72 = env;
        v73 = NativeSupport.raw(a1, 3, Class.class, 0);
        v72 = env;
        NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
        v72 = env;
        NativeSupport.raw(a1, v73, 1, String.class);
        v72 = env;
        NativeSupport.raw(a1, v73, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_111;
        }
        v79 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        // goto LABEL_111;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_111;
        }
        v81 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v442 = v70.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (Integer.class == 0) {
                // goto LABEL_111;
            }
            v87 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v72 = env;
            if (Class.class == 0) {
                // goto LABEL_220;
            }
            v90 = NativeSupport.raw(a1, 2, Class.class, 0);
            v90[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_111;
            }
            v87 = env;
            v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v90[1] = v95;
            if (MethodType.class == 0) {
                // goto LABEL_111;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v72 = env;
            v99 = NativeSupport.raw(a1, 3, Object.class, 0, v90, v79);
            v99[0] = v70;
            v99[1] = "d";
            v99[2] = v97;
            v440 = InternalUtil.invokeMethodHandle();
            v440 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v440);
            v440 = sub_46EF4360ED20(a1, 73993, v105);
            // goto LABEL_95;
            // goto LABEL_111;
            // goto LABEL_220;
            v121 = NativeSupport.raw(a1);
        } else {
            v121 = NativeSupport.raw(a1);
        }
        // label LABEL_223:
        v264 = env;
        if (Pl.class == 0) {
            // goto LABEL_382;
        }
        if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
            // goto LABEL_383;
        }
        if (((int)(NativeSupport.raw(73994, v440))) != 0) {
            // label LABEL_309:
            v360 = env;
            if (Object.class != 0) {
                v361 = NativeSupport.raw(a1, 3, Object.class, 0);
                v361[0] = v121;
                v366 = Long.valueOf();
                v361[1] = v366;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v367 = Long.valueOf();
                v361[2] = v367;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v371 = InternalUtil.invokeSpread();
                v373 = env;
                if (NativeSupport.hasException()) {
                    v354 = NativeSupport.raw(a1);
                    // goto LABEL_336;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_334;
                }
                if (v371 != 0) {
                    Throw(v371);
                    // goto LABEL_334;
                }
                v320 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_334;
                // label LABEL_335:
                v354 = NativeSupport.raw(a1);
                // label LABEL_336:
                v264 = env;
                v357 = NativeSupport.raw(a1, v354, Pl.class);
                // label LABEL_338:
                if (v357 != 0) {
                    // label LABEL_339:
                    if (((int)(NativeSupport.raw(73996, v440))) == 0) {
                        v380 = Object.lookup();
                        return 0;
                        v382 = new Class[3];
                        v382[0] = MethodHandles.Lookup.class;
                        v382[1] = String.class;
                        v382[2] = MethodType.class;
                        v389 = MethodType.methodType();
                        return 0;
                        v444 = v380.findStatic();
                        return 0;
                        v393 = new Class[3];
                        v393[0] = Object.class;
                        v393[1] = Long.TYPE;
                        v393[2] = Long.TYPE;
                        v402 = MethodType.methodType();
                        v404 = new Object[3];
                        v404[0] = v380;
                        v404[1] = "\u00fd";
                        v404[2] = v402;
                        v440 = InternalUtil.invokeMethodHandle();
                        v440 = InternalUtil.spreadOf();
                        v410 = NewGlobalRef(v440);
                        v440 = sub_46EF4360ED20(a1, 73996, v410);
                    }
                    v412 = new Object[3];
                    v412[0] = v354;
                    v417 = Long.valueOf();
                    v412[1] = v417;
                    v418 = Long.valueOf();
                    v412[2] = v418;
                    v355 = InternalUtil.invokeSpread();
                    if (v355 != 0) {
                        // goto LABEL_378;
                    }
                    // label LABEL_379:
                    return 0;
                }
                // label LABEL_383:
                v422 = env;
                // goto LABEL_384;
                // label LABEL_382:
                NativeSupport.raw(a1);
                // goto LABEL_383;
                v375 = NativeSupport.exceptionOccurred();
            } else {
                v375 = NativeSupport.raw(a1);
            }
            v264 = env;
            if ((NativeSupport.raw(a1, v375, Pl.class)) != 0) {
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
        v266 = Object.lookup();
        // goto LABEL_334;
        v268 = env;
        v269 = NativeSupport.raw(a1, 3, Class.class, 0);
        v268 = env;
        NativeSupport.raw(a1, v269, 0, MethodHandles.Lookup.class);
        v268 = env;
        NativeSupport.raw(a1, v269, 1, String.class);
        v268 = env;
        NativeSupport.raw(a1, v269, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_334;
        }
        v276 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_334;
        }
        // goto LABEL_334;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_334;
        }
        v278 = env;
        v429 = NativeSupport.raw(a1, "c");
        v444 = v266.findStatic();
        if (Pl.class == 0) {
            v355 = NativeSupport.exceptionOccurred();
            // label LABEL_378:
            v422 = env;
            // label LABEL_384:
            NativeSupport.raw(a1, v355);
            return 0;
        }
        v283 = env;
        v284 = NativeSupport.raw(a1, 3, Class.class, 0, v429, v276);
        v283 = env;
        NativeSupport.raw(a1, v284, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_253;
        }
        v289 = env;
        if (Long.TYPE == 0) {
            v302 = NativeSupport.raw(a1);
            // goto LABEL_307;
        }
        v291 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v284[1] = v291;
        v284[2] = Long.TYPE;
        // label LABEL_253:
        // label LABEL_307:
        v357 = v302 instanceof Pl;
        // goto LABEL_338;
        v283 = env;
        v296 = NativeSupport.raw(a1, 3, Object.class, 0, v284);
        v296[0] = v266;
        v296[1] = "\u00fd";
        v296[2] = v294;
        if (InternalUtil.class == 0) {
            // goto LABEL_253;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_253;
        }
        v440 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_253;
        }
        v440 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_253;
        }
        v358 = NewGlobalRef(v440);
        v440 = sub_46EF4360ED20(a1, 73994, v358);
        // goto LABEL_309;
        v302 = NativeSupport.raw(a1);
        // goto LABEL_307;
        // label LABEL_334:
        v354 = NativeSupport.exceptionOccurred();
        // goto LABEL_336;
        // label LABEL_302:
        v354 = NativeSupport.raw(a1);
        // goto LABEL_336;
        // goto LABEL_303;
        // label LABEL_220:
        v121 = NativeSupport.raw(a1);
        // goto LABEL_223;
    }

    // native EA: 0x46ef3ce10460  (()Ljava/lang/String;)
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
            long v152;
            long v155;
            long v159;
            long v169;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;

        if (self == 0) {
            // goto LABEL_50;
        }
        v174 = self.X();
        v174 = String.valueOf(v174);
        if (self != 0) {
            v175 = self.s();
            v174 = 24806;
            v176 = Mt.a ^ 0x5266C36B26AD;
            v175 = Mt.a ^ 0x67E190A5E59DD027;
            if (((int)(NativeSupport.raw(73997, v169))) == 0) {
                v56 = Object.lookup();
                return null;
                v58 = new Class[3];
                v58[0] = MethodHandles.Lookup.class;
                v60 = env;
                NativeSupport.raw(a1, v58, 1, String.class);
                v58[2] = MethodType.class;
                v64 = MethodType.methodType();
                v172 = v56.findStatic();
                v70 = new Class[2];
                v70[0] = Integer.TYPE;
                v70[1] = Long.TYPE;
                v80 = MethodType.methodType();
                v82 = new Object[3];
                v82[0] = v56;
                v82[1] = aWd;
                v82[2] = v80;
                v169 = InternalUtil.invokeMethodHandle();
                v169 = InternalUtil.spreadOf();
                v88 = NewGlobalRef(v169);
                v169 = sub_46EF4360ED20(a1, 73997, v88);
            }
            v16 = new Object[2];
            v20 = Integer.valueOf();
            v16[0] = v20;
            v24 = Long.valueOf();
            v16[1] = v24;
            v28 = InternalUtil.invokeSpread();
            v176 = 10475;
            v178 = Mt.a ^ 0x5266C36B26AD;
            v177 = Mt.a ^ 0x67C4BF1289BC182B;
            if (((int)(NativeSupport.raw(73998, v169))) == 0) {
                v90 = Object.lookup();
                return null;
                v92 = new Class[3];
                v92[0] = MethodHandles.Lookup.class;
                v92[1] = String.class;
                v92[2] = MethodType.class;
                v99 = MethodType.methodType();
                return null;
                v173 = v90.findStatic();
                return null;
                v104 = new Class[2];
                v109 = env;
                NativeSupport.raw(a1, v104, 0, Integer.TYPE);
                v104[1] = Long.TYPE;
                v115 = MethodType.methodType();
                v117 = new Object[3];
                v117[0] = v90;
                v117[1] = aWd;
                v117[2] = v115;
                v169 = InternalUtil.invokeMethodHandle();
                v169 = InternalUtil.spreadOf();
                v121 = NewGlobalRef(v169);
                v169 = sub_46EF4360ED20(a1, 73998, v121);
            }
            v30 = new Object[2];
            v34 = Integer.valueOf();
            v30[0] = v34;
            v38 = Long.valueOf();
            v30[1] = v38;
            v42 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(73999, v179))) != 0) {
            } else {
                __rdtsc();
                v122 = NativeSupport.newString(&41);
                v179 = v122.intern();
                v124 = NewGlobalRef(v179);
                v43 = sub_46EF4360ED20(a1, 73999, v124);
            }
            if (((int)(NativeSupport.raw(74000, v169))) == 0) {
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
                v173 = v126.findStatic();
                v146 = new Class[5];
                v146[0] = String.class;
                v146[1] = String.class;
                v146[2] = String.class;
                v146[3] = Long.TYPE;
                v146[4] = String.class;
                v152 = MethodType.methodType();
                v155 = new Object[4];
                v155[0] = v126;
                v155[1] = "makeConcatWithConstants";
                v155[2] = v152;
                v155[3] = "\u0001\u0001\u0001\u0001\u0001";
                v169 = InternalUtil.invokeMethodHandle();
                v169 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v169);
                v169 = sub_46EF4360ED20(a1, 74000, v159);
            }
            v45 = new Object[5];
            v45[0] = v28;
            v45[1] = v174;
            v45[2] = v42;
            v49 = Long.valueOf();
            v45[3] = v49;
            v45[4] = v43;
            v53 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_50:
        }
    }

    public Mt() {
        // non-native constructor; body in original jar
    }

    public static void F(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean x() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean y() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ce122f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ce12300  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3ce12bf0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x66B2;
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
        if (Mt.class == 0) {
            // goto LABEL_186;
        }
        if (Mt.c == 0) {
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
        if (Mt.c == 0) {
            // goto LABEL_183;
        }
        v129 = Mt.c.get(v9);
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
        if (Mt.class == 0) {
            // goto LABEL_23;
        }
        if (Mt.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Mt.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Mt.class, Mt.d);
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
        if (((int)(NativeSupport.raw(74001, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 74001, v84);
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
        if (((int)(NativeSupport.raw(74002, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 74002, v108);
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
                    v129 = NativeSupport.raw(a1, Mt.class, Mt.d);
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
                                    if (Mt.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Mt.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(74004, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 74004, v112);
                                    }
                                    if (Mt.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Mt.b[0].getBytes(v106);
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
                                    v129 = Mt.a(v129);
                                    if (Mt.c == 0) {
                                        break;
                                    }
                                    v129 = Mt.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(74003, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x74004D002F0061);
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
                v30 = sub_46EF4360ED20(a1, 74003, v58);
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

    // native EA: 0x46ef3ce148f0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3ce149c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Mt.a(v67);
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

    // native EA: 0x46ef3ce15500  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Mt.class == 0) {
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
        if (Mt.class == 0) {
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
        if (((int)(NativeSupport.raw(74005, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 74005, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(74006, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 74006, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(74007, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 74007, v82);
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
            super.<init>(v89, Mt.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3ce166b0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x35A1;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Mt.f == 0) {
            // goto LABEL_206;
        }
        v158 = Mt.f.get(v9);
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
        if (Mt.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Mt.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Mt.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Mt.e, v40, 2);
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
        if (Mt.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Mt.g.get(v158);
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
            if (((int)(NativeSupport.raw(74008, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 74008, v119);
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
            if (((int)(NativeSupport.raw(74009, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 74009, v125);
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
                        if (((int)(NativeSupport.raw(74010, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x74004D002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 74010, v155);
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
            if (Mt.class == 0) {
                // goto LABEL_185;
            }
            if (Mt.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Mt.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Mt.class, Mt.g);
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
        if (Mt.f == 0) {
            // goto LABEL_206;
        }
        v158 = Mt.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3ce18990  ((IJIIJ)I)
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

    // native EA: 0x46ef3ce18a60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Mt.b(v73);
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

    // native EA: 0x46ef3ce19660  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Mt.class == 0) {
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
        if (((int)(NativeSupport.raw(74011, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 74011, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(74012, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 74012, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(74013, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 74013, v86);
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

    // native EA: 0x46ef3ce1a8d0  ((JJ)I)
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
        if (Mt.class == 0) {
            // goto LABEL_138;
        }
        if (Mt.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Mt.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Mt.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Mt.i[0] != 0) {
            // goto LABEL_7;
        }
        if (Mt.class == 0) {
            // goto LABEL_138;
        }
        if (Mt.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Mt.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Mt.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Mt.h[0] != 0) && ((Mt.h[0] instanceof String) != 0)) {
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
                    v62 = ((-3) + ((v5 >> 35) & 0x7F)) + ((((-3) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Mt.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Mt.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Mt.h[0].toCharArray();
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
                        if (Mt.class == 0) {
                            break;
                        }
                        if (Mt.i == 0) {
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
                        if (Mt.i == 0) {
                            // goto LABEL_135;
                        }
                        Mt.i[(int)v6] = v50;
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

    // native EA: 0x46ef3ce1b790  (()V)
    // lift confidence: low
    private static void a() {
            long v27;
            long v29;
            long v31;
            long v33;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v53;
            long v54;
            long v55;
            long v56;
            long v57;
            long v58;
            long v59;
            long v60;
            Object[] v71 = new Object[3];
            Object[] v73 = new Object[4];
            Object[] v75 = new Object[5];
            Object[] v78 = new Object[4];
            Object[] v79 = new Object[8];
            Object[] v81 = new Object[13];

        if (((int)(NativeSupport.raw(74014, v60))) != 0) {
            if (Mt.h == 0) {
                // goto LABEL_47;
            }
        } else {
            __rdtsc();
            v27 = NativeSupport.newString(&0x2B0006000D002F);
            v60 = v27.intern();
            v29 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 74014, v29);
            if (Mt.h == 0) {
                // goto LABEL_47;
            }
        }
        Mt.h[0] = v60;
        if (((int)(NativeSupport.raw(74015, v59))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x27005800750039);
            v59 = v31.intern();
            v33 = NewGlobalRef(v59);
            v59 = sub_46EF4360ED20(env, 74015, v33);
        }
        Mt.h[1] = v59;
        Mt.h[2] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(74016, v58))) != 0) {
            if (Mt.i == 0) {
                // goto LABEL_47;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v34 = NativeSupport.newString(stack);
            v58 = v34.intern();
            v36 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(env, 74016, v36);
            if (Mt.i == 0) {
                // goto LABEL_47;
            }
        }
        Mt.i[2] = v58;
        Mt.h[3] = Void.TYPE;
        if (((int)(NativeSupport.raw(74017, v57))) != 0) {
            if (Mt.i != 0) {
                // goto LABEL_30;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v37 = NativeSupport.newString(stack);
            v57 = v37.intern();
            v39 = NewGlobalRef(v57);
            v57 = sub_46EF4360ED20(env, 74017, v39);
            if (Mt.i != 0) {
                // label LABEL_30:
                Mt.i[3] = v57;
                if (((int)(NativeSupport.raw(74018, v56))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v40 = NativeSupport.newString(stack);
                    v56 = v40.intern();
                    v42 = NewGlobalRef(v56);
                    v56 = sub_46EF4360ED20(env, 74018, v42);
                }
                Mt.h[4] = v56;
                if (((int)(NativeSupport.raw(74019, v55))) != 0) {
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
                    v43 = NativeSupport.newString(stack);
                    v55 = v43.intern();
                    v45 = NewGlobalRef(v55);
                    v55 = sub_46EF4360ED20(env, 74019, v45);
                }
                Mt.h[5] = v55;
                if (((int)(NativeSupport.raw(74020, v54))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v46 = NativeSupport.newString(stack);
                    v54 = v46.intern();
                    v48 = NewGlobalRef(v54);
                    v54 = sub_46EF4360ED20(env, 74020, v48);
                }
                Mt.h[6] = v54;
                if (((int)(NativeSupport.raw(74021, v53))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v53 = v49.intern();
                    v51 = NewGlobalRef(v53);
                    v53 = sub_46EF4360ED20(env, 74021, v51);
                }
                Mt.h[7] = v53;
                return;
            }
        }
        // label LABEL_47:
    }

    // native EA: 0x46ef3ce1c710  ((JJ)Ljava/lang/Class;)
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

        v53 = Mt.a(arg0);
        v54 = v53;
        if (Mt.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Mt.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Mt.h[0] == 0) || (v15 = Mt.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Mt.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Mt.class == 0) {
            // goto LABEL_41;
        }
        if (Mt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Mt.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Mt.class, Mt.i);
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
        if (Mt.class == 0) {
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
        if (Mt.class == 0) {
            // goto LABEL_41;
        }
        if (Mt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Mt.class, Mt.h);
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

    // native EA: 0x46ef3ce1cef0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ce1d370  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Mt.class == 0) {
            // goto LABEL_4;
        }
        if (Mt.a == 0) {
            // goto LABEL_4;
        }
        v30 = Mt.a(arg0);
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
                if (Mt.class == 0) {
                    // goto LABEL_4;
                }
                if (Mt.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Mt.b(v30);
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

    // native EA: 0x46ef3ce1d750  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Mt.class == 0) {
            // goto LABEL_4;
        }
        if (Mt.a == 0) {
            // goto LABEL_4;
        }
        v150 = Mt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mt.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Mt.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Mt.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Mt.h[0] != 0) {
            v16 = Mt.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Mt.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Mt.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Mt.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Mt.i[0] != 0) {
                        v150 = Mt.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Mt.i[0] != 0) {
                            v150 = Mt.i[0].substring(v151);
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
                            if (Mt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Mt.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Mt.b(v150);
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
                            if (Mt.i[0] != 0) {
                                v150 = Mt.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Mt.i[0] != 0) {
                                    v150 = Mt.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Mt.i[0] != 0) {
                                        v150 = Mt.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Mt.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Mt.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Mt.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Mt.h == 0) {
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
                                                if (Mt.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Mt.h[(int)v151] = v124;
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
                                                        if (Mt.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Mt.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Mt.b(v150);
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
                                            if (Mt.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Mt.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(74022, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 74022, v94);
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
                                                if (((int)(NativeSupport.raw(74023, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 74023, v148);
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
                                            if (Mt.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Mt.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Mt.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Mt.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Mt.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Mt.b(&0x1117A66B5CA0F);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Mt.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Mt.class == 0) {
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
        v108 = Mt.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Mt.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Mt.h[0].getKey();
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

    // native EA: 0x46ef3ce1f730  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ce1feb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Mt.class == 0) {
            // goto LABEL_4;
        }
        if (Mt.a == 0) {
            // goto LABEL_4;
        }
        v37 = Mt.a(arg0);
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
                if (Mt.class == 0) {
                    // goto LABEL_4;
                }
                if (Mt.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Mt.b(v37);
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

    // native EA: 0x46ef3ce20310  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Mt.class == 0) {
            // goto LABEL_4;
        }
        if (Mt.a == 0) {
            // goto LABEL_4;
        }
        v315 = Mt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mt.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Mt.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Mt.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Mt.h[0] == 0) || (v16 = Mt.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Mt.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Mt.h[0] != 0) {
                v315 = Mt.h[0].getKey();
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
        if (Mt.class == 0) {
            // goto LABEL_4;
        }
        if (Mt.b == 0) {
            // goto LABEL_4;
        }
        v315 = Mt.b(v315);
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
                if (Mt.class == 0) {
                    // goto LABEL_4;
                }
                if (Mt.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Mt.b(v315);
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
        if (Mt.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Mt.a == 0) {
                // goto LABEL_4;
            }
            v315 = Mt.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(74024, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 74024, v105);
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
                v315 = Mt.b(&0x1117A66B5CA0F);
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
                            if (Mt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Mt.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Mt.b(v315);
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
                        if (Mt.h == 0) {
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
                        if (Mt.h == 0) {
                            // goto LABEL_289;
                        }
                        Mt.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(74025, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 74025, v172);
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
                        if (((int)(NativeSupport.raw(74026, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 74026, v197);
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
                        if (Mt.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Mt.h[0].getName();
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
                        if (Mt.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Mt.h[0].getName();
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
                                if (((int)(NativeSupport.raw(74027, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 74027, v223);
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
                        if (Mt.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Mt.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Mt.b(&0x1117A66B5CA0F);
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
            if (Mt.class == 0) {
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

    // native EA: 0x46ef3ce23830  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 162) {
            if ((((int)v138) != 84) && (((int)v138) != 100)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 251) || (((int)v138) == 163)) {
            // label LABEL_11:
            if (Mt.class == 0) {
                // goto LABEL_22;
            }
            if (Mt.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Mt.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Mt.class, Mt.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Mt.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Mt.class, Mt.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Mt.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Mt.class, Mt.a, arg4);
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
                        case 251:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 163:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 84:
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
        if (Mt.class == 0) {
            // goto LABEL_22;
        }
        if (Mt.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Mt.class, Mt.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Mt.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Mt.class, Mt.h);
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
        if (Mt.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Mt.class, Mt.a, arg4);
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
                                if (v138 == 253) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 87) {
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
        if (((int)(NativeSupport.raw(74028, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 74028, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(74029, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 74029, v110);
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
        if (((int)(NativeSupport.raw(74030, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 74030, v113);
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

    // native EA: 0x46ef3ce25650  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Mt.a(arg0);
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

    // native EA: 0x46ef3ce25cd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Mt.class == 0) {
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
        if (Mt.class == 0) {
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
        if (((int)(NativeSupport.raw(74031, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 74031, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(74032, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 74032, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(74033, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 74033, v79);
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
            super.<init>(v86, Mt.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ce26e80  (()V)
    // lift confidence: low
    private static void _12e1b2975bb488dae73377722fffaf32() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v58;
            int v59;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v108;
            long v111;
            int v112;
            long v119;
            long v126;
            long v127;
            long v129;
            int v133;
            int v136;
            long v137;
            long v140;
            long v141;
            long v143;
            int v157;
            int v162;
            long v170;
            long v177;
            long v182;
            long v183;
            long v185;
            long v190;
            long v191;
            long v193;
            long v197;
            long v200;
            int v201;
            int v202;
            long v209;
            int v210;
            long v220;
            long v225;
            long v227;
            long v228;
            long v230;
            long v243;
            long v244;
            long v246;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            int v281;
            int v283;
            long v285;
            int v286;
            long v288;
            int v289;
            long v291;
            int v292;
            long v294;
            int v295;
            int v297;
            int v301;
            long v302;
            int v303;
            long v304;
            int v305;
            long v306;
            int v307;
            long v308;
            int v309;
            long v310;
            int v311;
            long v312;
            int v313;
            long v314;
            int v315;
            long v316;
            int v317;
            long v327;
            int v334;
            long v335;
            long v337;
            long v339;
            long v340;
            long v342;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            long v355;
            long v357;
            long v359;
            int v366;
            int v369;
            long v378;
            long v384;
            long v386;
            long v393;
            long v402;
            long v409;
            long v411;
            long v417;
            long v419;
            long v423;
            long v427;
            long v431;
            long v440;
            long v441;
            long v442;
            long v443;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            long v452;
            long v453;
            long v466;
            int v467;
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
            int v541;
            int v544;
            Object[] v545 = new Object[2];
            Object[] v547 = new Object[2];
            Object[] v549 = new Object[2];
            Object[] v551 = new Object[4];
            Object[] v553 = new Object[4];
            Object[] v554 = new Object[4];
            Object[] v555 = new Object[6];
            Object[] v556 = new Object[18];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v440 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v440 == 0) {
            // goto LABEL_435;
        }
        v440 = v440.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.aw == 0) {
            // goto LABEL_4;
        }
        v440 = odd.aw(v440);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mt.class == 0) {
            // goto LABEL_4;
        }
        if (Mt.a == 0) {
            // goto LABEL_4;
        }
        Mt.a = v440;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Mt.a ^ 0x521142B58DD9;
        v440 = (int)(((Mt.a ^ 0x521142B58DD9) >> 32) >>> 32);
        v440 = 8;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v440 = new Object[(int)v440];
        if (v440 == 0) {
            // goto LABEL_4;
        }
        if (Mt.h == 0) {
            // goto LABEL_4;
        }
        Mt.h = v440;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v440 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v440 = new String[(int)v440];
        if (v440 == 0) {
            // goto LABEL_4;
        }
        if (Mt.i == 0) {
            // goto LABEL_4;
        }
        Mt.i = v440;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mt.a == 0) {
            // goto LABEL_4;
        }
        Mt.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v440 = 1;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v442.m256i_i64[0] = v25;
        v442.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v442.m256i_i64[0] == 0) {
            // goto LABEL_435;
        }
        super.<init>(v442.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mt.class == 0) {
            // goto LABEL_4;
        }
        if (Mt.d == 0) {
            // goto LABEL_4;
        }
        Mt.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v442.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(74034, v466))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v63 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v63.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v80 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v90 = GetStaticObjectField(Long.class);
            v80[1] = v90;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v63;
            v95[1] = "\u00fd";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v466 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v466 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v466);
            v466 = sub_46EF4360ED20(a1, 74034, v101);
        }
        v31 = new Object[3];
        v35 = Boolean.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(74035, v478))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v102 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v478 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v478);
            v45 = sub_46EF4360ED20(a1, 74035, v104);
        }
        v440 = Cipher.getInstance(v45);
        v441 = (int)(((int)(v440 >>> 32)) >>> 32);
        v441 = 2;
        if (((int)(NativeSupport.raw(74036, v477))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v477 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v477);
            v50 = sub_46EF4360ED20(a1, 74036, v107);
        }
        v442.m256i_i64[0] = v50;
        v442.m256i_i64[0] = SecretKeyFactory.getInstance(v442);
        v442.m256i_i32[2] = 8;
        v54 = new byte[8];
        v442.m256i_i64[1] = v54;
        if (v54 != 0) {
            v442.m256i_i64[2] = v54;
            v442.m256i_i32[6] = 0;
            v450 = HIBYTE(Mt.a);
            v449 = SHIBYTE(Mt.a);
            v443 = (int)(SHIBYTE(Mt.a));
            if ((v442.m256i_i32[6] >= v54.length) || (v442.m256i_i32[6] < 0)) {
                // label LABEL_379:
                // goto LABEL_436;
            }
            NativeSupport.setByteArrayRegion(v54, v442.m256i_u32[6], 1, v443);
            while (1) {
                v442.m256i_i64[2] = v442.m256i_i64[1];
                v442.m256i_i32[6] = 1;
                v111 = ((long)(v14 << 8)) >> 56;
                v443 = (int)(((int)(v111 >>> 32)) >>> 32);
                v443 = (byte)v111;
                if (v442.m256i_i64[1] == 0) {
                    break;
                }
                v112 = v442.m256i_i64[1].length;
                if ((v442.m256i_i32[6] >= v112) || (v442.m256i_i32[6] < 0)) {
                    // goto LABEL_379;
                }
                NativeSupport.setByteArrayRegion(v442.m256i_i64[1], v442.m256i_u32[6], 1, v443);
                if (0 < 0xFF) {
                    v108 = 0 + 1;
                } else {
                    v544 = *v442.m256i_i8;
                    *v442.m256i_i8 = v544;
                }
                v442.m256i_i32[4] = ++v59;
                v442.m256i_i32[6] = 8;
                v58 = 8 + 8;
                if (8 == 56) {
                    v442.m256i_i64[2] = new DESKeySpec();
                    if (v442.m256i_i64[2] != 0) {
                        *(v442.m256i_u64[2]) = *(v442.m256i_u64[1]);
                        v442.m256i_i64[1] = v442.m256i_i64[3];
                        v442.m256i_i64[2] = v442.m256i_i64[3];
                        v442.m256i_i64[3] = v442.m256i_i64[2];
                        if (v442.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v442.m256i_u64[3]);
                        if (v442.m256i_i64[0] == 0) {
                            break;
                        }
                        v442.m256i_i64[0] = v442.m256i_i64[0].generateSecret(v442.m256i_u64[1]);
                        v119 = new IvParameterSpec();
                        v442.m256i_i64[1] = v119;
                        if (v119 != 0) {
                            v442.m256i_i64[2] = v119;
                            v442.m256i_i32[6] = 8;
                            v442.m256i_i64[3] = new byte[8];
                            if (v442.m256i_i64[3] != 0) {
                                if (v442.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v442.m256i_u64[3]);
                                if (v440 == 0) {
                                    break;
                                }
                                v440.init(v441);
                                v440 = 2;
                                v440 = new String[(int)v440];
                                if (v440 != 0) {
                                    v440 = 0;
                                    if (((int)(NativeSupport.raw(74037, v476))) != 0) {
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
                                        v127 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v476 = v127.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v129 = NewGlobalRef(v476);
                                        v126 = sub_46EF4360ED20(a1, 74037, v129);
                                    }
                                    v440 = sub_46EF4360F510(a1, v126);
                                    v468 = v440;
                                    while (1) {
                                        v447 = 0;
                                        v453 = 0;
                                        v136 = (-1) + 1;
                                        v441 = (-1) + 1;
                                        v137 = (int)(((int)(v441 >>> 32)) >>> 32);
                                        v442.m256i_i32[2] = 48;
                                        v137 = (48 + (-1)) + 1;
                                        v442.m256i_i64[0] = v137;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v126 == 0) {
                                            // goto LABEL_435;
                                        }
                                        v440 = v126.substring(v441);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v441 = -1;
                                        if (((int)(NativeSupport.raw(74038, v475))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v141 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v475 = v141.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v143 = NewGlobalRef(v475);
                                            v140 = sub_46EF4360ED20(a1, 74038, v143);
                                        }
                                        v442.m256i_i64[0] = v140;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v440 == 0) {
                                            // goto LABEL_435;
                                        }
                                        v441 = v440.getBytes(v442);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v442.m256i_i64[0] = v441;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v440 == 0) {
                                            // goto LABEL_435;
                                        }
                                        v441 = v440.doFinal(v442);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (Mt.class == 0) {
                                            break;
                                        }
                                        if (Mt.a == 0) {
                                            break;
                                        }
                                        v441 = Mt.a(v441);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v441 == 0) {
                                            // goto LABEL_435;
                                        }
                                        v441 = v441.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v447) < 0xFF) {
                                            v157 = v447 + 1;
        }
                                        v447 = 0;
                                        v442.m256i_i32[0] = v453;
                                        v442.m256i_i64[0] = v441;
                                        if (v440 == 0) {
                                            // goto LABEL_435;
                                        }
                                        v440[(int)v453] = v441;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v440 = 48 + v136;
                                        v441 = __PAIR64__((int)(v440 >>> 32), v468);
                                        if ((48 + v136) >= ((int)v468)) {
                                            if (Mt.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Mt.b == 0) {
                                                // goto LABEL_4;
                                            }
                                            Mt.b = v440;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v170 = new ConcurrentHashMap();
                                            if (v170 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v170 == 0) {
                                                // goto LABEL_435;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Mt.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Mt.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            Mt.c = v170;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v177 = new HashMap();
                                            if (v177 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v442.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v177 == 0) {
                                                // goto LABEL_435;
                                            }
                                            super.<init>(v442);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Mt.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Mt.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            Mt.g = v177;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(74039, v474))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v474 = v183.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v185 = NewGlobalRef(v474);
                                                v182 = sub_46EF4360ED20(a1, 74039, v185);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v440 = Cipher.getInstance(v182);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v441 = (int)(((int)(v440 >>> 32)) >>> 32);
                                            v441 = 2;
                                            if (((int)(NativeSupport.raw(74040, v473))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v191 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v473 = v191.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v193 = NewGlobalRef(v473);
                                                v190 = sub_46EF4360ED20(a1, 74040, v193);
                                            }
                                            v442.m256i_i64[0] = v190;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v442.m256i_i64[0] = SecretKeyFactory.getInstance(v442);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v442.m256i_i32[2] = 8;
                                            v197 = new byte[8];
                                            v442.m256i_i64[1] = v197;
                                            if (v197 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v442.m256i_i64[2] = v197;
                                            v442.m256i_i32[6] = 0;
                                            v443 = __PAIR64__((int)(v450 >>> 32), v449);
                                            if ((v442.m256i_i32[6] >= v197.length) || (v442.m256i_i32[6] < 0)) {
                                                // goto LABEL_379;
                                            }
                                            NativeSupport.setByteArrayRegion(v197, v442.m256i_u32[6], 1, v443);
                                            while (1) {
                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                v447 = 1;
                                                v442.m256i_i32[6] = 1;
                                                v209 = ((long)(v14 << 8)) >> 56;
                                                v443 = (int)(((int)(v209 >>> 32)) >>> 32);
                                                v443 = (byte)v209;
                                                if (v442.m256i_i64[1] == 0) {
                                                    // goto LABEL_435;
                                                }
                                                v210 = v442.m256i_i64[1].length;
                                                if ((v442.m256i_i32[6] >= v210) || (v442.m256i_i32[6] < 0)) {
                                                    // goto LABEL_379;
                                                }
                                                NativeSupport.setByteArrayRegion(v442.m256i_i64[1], v442.m256i_u32[6], 1, v443);
                                                if (v447 >= 0xFF) {
                                                    v541 = *v442.m256i_i8;
                                                    *v442.m256i_i8 = v541;
                                                } else {
                                                    ++v202;
                                                }
                                                v201 = v447 + 1;
                                                v442.m256i_i32[4] = v447 + 1;
                                                v442.m256i_i32[6] = 8;
                                                v200 = 8 + 8;
                                                v447 = 0;
                                                if (v200 == 64) {
                                                    if (DESKeySpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v442.m256i_i64[2] = new DESKeySpec();
                                                    if (v442.m256i_i64[2] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    *(v442.m256i_u64[2]) = *(v442.m256i_u64[1]);
                                                    v442.m256i_i64[1] = v442.m256i_i64[3];
                                                    v442.m256i_i64[2] = v442.m256i_i64[3];
                                                    v442.m256i_i64[3] = v442.m256i_i64[2];
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v442.m256i_i64[2] == 0) {
                                                        // goto LABEL_435;
                                                    }
                                                    super.<init>(v442.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.generateSecret == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v442.m256i_i64[0] == 0) {
                                                        // goto LABEL_435;
                                                    }
                                                    v442.m256i_i64[0] = v442.m256i_i64[0].generateSecret(v442.m256i_u64[1]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v220 = new IvParameterSpec();
                                                    v442.m256i_i64[1] = v220;
                                                    if (v220 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v442.m256i_i64[2] = v220;
                                                    v442.m256i_i32[6] = 8;
                                                    v442.m256i_i64[3] = new byte[8];
                                                    if (v442.m256i_i64[3] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v442.m256i_i64[2] == 0) {
                                                        // goto LABEL_435;
                                                    }
                                                    super.<init>(v442.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.init == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v440 == 0) {
                                                        // goto LABEL_435;
                                                    }
                                                    v440.init(v441);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v440 = 4;
                                                    v225 = new long[4];
                                                    if (v225 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v440 = 0;
                                                    if (((int)(NativeSupport.raw(74041, v472))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v228 = NativeSupport.newString(stack);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v472 = v228.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v230 = NewGlobalRef(v472);
                                                        v227 = sub_46EF4360ED20(a1, 74041, v230);
                                                    }
                                                    v440 = sub_46EF4360F510(a1, v227);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v441 = 0;
                                                    v442.m256i_i32[0] = 8;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    // label LABEL_253:
                                                    v446 = v440;
                                                    v448 = 8;
                                                    if (self.substring == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v227 == 0) {
                                                        // goto LABEL_435;
                                                    }
                                                    v440 = v227.substring(v441);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (((int)(NativeSupport.raw(74042, v471))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v244 = NativeSupport.newString(stack);
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v471 = v244.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v246 = NewGlobalRef(v471);
                                                        v243 = sub_46EF4360ED20(a1, 74042, v246);
                                                    }
                                                    if (self.getBytes == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v440 != 0) {
                                                        v440 = v440.getBytes(v243);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v441 = 0;
                                                        v442.m256i_i64[0] = v440;
                                                        v442.m256i_i32[2] = 0;
                                                        if (v440 != 0) {
                                                            if ((v442.m256i_i32[2] < v440.length) && (v442.m256i_i32[2] >= 0)) {
                                                                v250 = GetPrimitiveArrayCritical(v440, 0);
                                                                v442.m256i_i32[0] = *(v250 + v442.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v440, v250, 2);
                                                                v442.m256i_i64[0] = ((long)v442.m256i_u32[0]) << 56;
                                                                v442.m256i_i64[1] = v440;
                                                                v442.m256i_i32[4] = 1;
                                                                if ((v442.m256i_i32[4] < v440.length) && (v442.m256i_i32[4] >= 0)) {
                                                                    v252 = GetPrimitiveArrayCritical(v440, 0);
                                                                    v442.m256i_i32[2] = *(v252 + v442.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v440, v252, 2);
                                                                    v442.m256i_i64[2] = 2;
                                                                    v442.m256i_i64[0] = ((long)v442.m256i_u8[8]) << 48;
                                                                    v442.m256i_i64[1] = v440;
                                                                    if ((v442.m256i_i32[4] < v440.length) && (v442.m256i_i32[4] >= 0)) {
                                                                        v254 = GetPrimitiveArrayCritical(v440, 0);
                                                                        v442.m256i_i32[2] = *(v254 + v442.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v440, v254, 2);
                                                                        v442.m256i_i64[2] = 3;
                                                                        v442.m256i_i64[0] = ((long)v442.m256i_u8[8]) << 40;
                                                                        v442.m256i_i64[1] = v440;
                                                                        if ((v442.m256i_i32[4] < v440.length) && (v442.m256i_i32[4] >= 0)) {
                                                                            v256 = GetPrimitiveArrayCritical(v440, 0);
                                                                            v442.m256i_i32[2] = *(v256 + v442.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v440, v256, 2);
                                                                            v442.m256i_i64[2] = 4;
                                                                            v442.m256i_i64[0] = ((long)v442.m256i_u8[8]) << 32;
                                                                            v442.m256i_i64[1] = v440;
                                                                            if ((v442.m256i_i32[4] < v440.length) && (v442.m256i_i32[4] >= 0)) {
                                                                                v258 = GetPrimitiveArrayCritical(v440, 0);
                                                                                v442.m256i_i32[2] = *(v258 + v442.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v440, v258, 2);
                                                                                v442.m256i_i64[2] = 5;
                                                                                v442.m256i_i64[0] = (int)(v442.m256i_i32[2] << 24);
                                                                                v442.m256i_i64[1] = v440;
                                                                                if ((v442.m256i_i32[4] < v440.length) && (v442.m256i_i32[4] >= 0)) {
                                                                                    v260 = GetPrimitiveArrayCritical(v440, 0);
                                                                                    v442.m256i_i32[2] = *(v260 + v442.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v440, v260, 2);
                                                                                    v442.m256i_i64[2] = 6;
                                                                                    v442.m256i_i64[0] = v442.m256i_u8[8] << 16;
                                                                                    v442.m256i_i64[1] = v440;
                                                                                    if ((v442.m256i_i32[4] < v440.length) && (v442.m256i_i32[4] >= 0)) {
                                                                                        v262 = GetPrimitiveArrayCritical(v440, 0);
                                                                                        v442.m256i_i32[2] = *(v262 + v442.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v440, v262, 2);
                                                                                        v442.m256i_i64[2] = 7;
                                                                                        v442.m256i_i64[0] = (int)(v442.m256i_i16[4] << 8);
                                                                                        v442.m256i_i64[1] = v440;
                                                                                        if ((v442.m256i_i32[4] < v440.length) && (v442.m256i_i32[4] >= 0)) {
                                                                                            v264 = GetPrimitiveArrayCritical(v440, 0);
                                                                                            v442.m256i_i32[2] = *(v264 + v442.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v440, v264, 2);
                                                                                            v442.m256i_i64[0] = v442.m256i_u8[8];
                                                                                            v442.m256i_i64[1] = 0xFFFFFFFF;
                                                                                            *(v442.m256i_u64[1]) = *v442.m256i_i8;
                                                                                            v442.m256i_i64[0] = v442.m256i_i64[2];
                                                                                            v442.m256i_i32[2] = 8;
                                                                                            v266 = new byte[8];
                                                                                            v442.m256i_i64[1] = v266;
                                                                                            if (v266 == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v467 = 0 + 1;
                                                                                            while (1) {
                                                                                                v450 = v448;
                                                                                                v446 = v446;
                                                                                                v442.m256i_i64[2] = v266;
                                                                                                v442.m256i_i32[6] = 0;
                                                                                                v443 = (int)(SHIBYTE(v442.m256i_i64[1]));
                                                                                                if (v442.m256i_i32[6] >= v266.length) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v266, v442.m256i_u32[6], 1, v443);
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v442.m256i_i32[6] = 1;
                                                                                                v443 = (int)(SBYTE6(v442.m256i_i64[1]));
                                                                                                v281 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v281) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v442.m256i_i64[1], v442.m256i_u32[6], 1, v443);
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v442.m256i_i32[6] = 2;
                                                                                                v443 = (int)(SBYTE5(v442.m256i_i64[1]));
                                                                                                v283 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v283) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v442.m256i_i64[1], v442.m256i_u32[6], 1, v443);
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v442.m256i_i32[6] = 3;
                                                                                                v285 = (int)(v442.m256i_i64[1] >>> 32);
                                                                                                v285 = SBYTE4(v442.m256i_i64[1]);
                                                                                                v286 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v286) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v442.m256i_i64[1], v442.m256i_u32[6], 1, v285);
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v442.m256i_i32[6] = 4;
                                                                                                v288 = v442.m256i_i64[1] >> 24;
                                                                                                v288 = SBYTE3(v442.m256i_i64[1]);
                                                                                                v289 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v289) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v442.m256i_i64[1], v442.m256i_u32[6], 1, v288);
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v442.m256i_i32[6] = 5;
                                                                                                v291 = v442.m256i_i64[1] >> 16;
                                                                                                v291 = SBYTE2(v442.m256i_i64[1]);
                                                                                                v292 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v292) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v442.m256i_i64[1], v442.m256i_u32[6], 1, v291);
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v442.m256i_i32[6] = 6;
                                                                                                v294 = v442.m256i_i64[1] >> 8;
                                                                                                v294 = SBYTE1(v442.m256i_i64[1]);
                                                                                                v295 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v295) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v442.m256i_i64[1], v442.m256i_u32[6], 1, v294);
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v442.m256i_i32[6] = 7;
                                                                                                v443 = (int)(((int)(v442.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                v443 = (byte)v442.m256i_i64[1];
                                                                                                v297 = v442.m256i_i64[1].length;
                                                                                                if ((v442.m256i_i32[6] >= v297) || (v442.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v442.m256i_i64[1], v442.m256i_u32[6], 1, v443);
                                                                                                v442.m256i_i64[1] = v440;
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                if (Cipher.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.doFinal == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v442.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_435;
                                                                                                }
                                                                                                v442.m256i_i64[1] = v442.m256i_i64[1].doFinal(v442.m256i_u64[2]);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v442.m256i_i32[4] = 0;
                                                                                                if (v442.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_435;
                                                                                                }
                                                                                                v301 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[4] >= v301) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[4] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v302 = GetPrimitiveArrayCritical(v442.m256i_i64[1], 0);
                                                                                                v442.m256i_i32[2] = *(v302 + v442.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v442.m256i_i64[1], v302, 2);
                                                                                                v442.m256i_i64[1] = ((long)v442.m256i_u32[2]) << 56;
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v442.m256i_i32[6] = 1;
                                                                                                v303 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v303) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v304 = GetPrimitiveArrayCritical(v442.m256i_i64[1], 0);
                                                                                                v442.m256i_i32[4] = *(v304 + v442.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v442.m256i_i64[1], v304, 2);
                                                                                                v442.m256i_i64[3] = 2;
                                                                                                v442.m256i_i64[1] = ((long)v442.m256i_u8[16]) << 48;
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v305 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v305) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v306 = GetPrimitiveArrayCritical(v442.m256i_i64[1], 0);
                                                                                                v442.m256i_i32[4] = *(v306 + v442.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v442.m256i_i64[1], v306, 2);
                                                                                                v442.m256i_i64[3] = 3;
                                                                                                v442.m256i_i64[1] = ((long)v442.m256i_u8[16]) << 40;
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v307 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v307) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v308 = GetPrimitiveArrayCritical(v442.m256i_i64[1], 0);
                                                                                                v442.m256i_i32[4] = *(v308 + v442.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v442.m256i_i64[1], v308, 2);
                                                                                                v442.m256i_i64[3] = 4;
                                                                                                v442.m256i_i64[1] = ((long)v442.m256i_u8[16]) << 32;
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v309 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v309) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v310 = GetPrimitiveArrayCritical(v442.m256i_i64[1], 0);
                                                                                                v442.m256i_i32[4] = *(v310 + v442.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v442.m256i_i64[1], v310, 2);
                                                                                                v442.m256i_i64[3] = 5;
                                                                                                v442.m256i_i64[1] = (int)(v442.m256i_i32[4] << 24);
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v311 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v311) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v312 = GetPrimitiveArrayCritical(v442.m256i_i64[1], 0);
                                                                                                v442.m256i_i32[4] = *(v312 + v442.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v442.m256i_i64[1], v312, 2);
                                                                                                v442.m256i_i64[3] = 6;
                                                                                                v442.m256i_i64[1] = v442.m256i_u8[16] << 16;
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v313 = v442.m256i_i64[1].length;
                                                                                                if (v442.m256i_i32[6] >= v313) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v442.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v314 = GetPrimitiveArrayCritical(v442.m256i_i64[1], 0);
                                                                                                v442.m256i_i32[4] = *(v314 + v442.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v442.m256i_i64[1], v314, 2);
                                                                                                v442.m256i_i64[3] = 7;
                                                                                                v442.m256i_i64[1] = (int)(v442.m256i_i16[8] << 8);
                                                                                                v442.m256i_i64[2] = v442.m256i_i64[1];
                                                                                                v315 = v442.m256i_i64[1].length;
                                                                                                if ((v442.m256i_i32[6] >= v315) || (v442.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                v316 = GetPrimitiveArrayCritical(v442.m256i_i64[1], 0);
                                                                                                v442.m256i_i32[4] = *(v316 + v442.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v442.m256i_i64[1], v316, 2);
                                                                                                v442.m256i_i64[3] = 255;
                                                                                                v442.m256i_i64[1] = v442.m256i_u8[16];
                                                                                                *(v442.m256i_u64[1]) = *v442.m256i_i8;
                                                                                                v442.m256i_i64[0] = v442.m256i_i64[2];
                                                                                                if (v447 >= 0xFF) {
                                                                                                } else {
                                                                                                    v317 = v447 + 1;
                                                                                                }
                                                                                                v468 = v317;
                                                                                                if (v442.m256i_i32[2] != 0) {
                                                                                                    if (v225 == 0) {
                                                                                                        // goto LABEL_435;
                                                                                                    }
                                                                                                    if ((((int)v441) >= v225.length) || (((int)v441) < 0)) {
                                                                                                        // goto LABEL_379;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v225, (int)v441, 1, v442.m256i_i64[0]);
                                                                                                    v440 = v450;
                                                                                                    v441 = v446;
                                                                                                    if (((int)v450) < ((int)v446)) {
                                                                                                        if (((int)v468) == 255) {
                                                                                                        } else {
                                                                                                            v366 = v468 + 1;
                                                                                                        }
                                                                                                        v441 = v450;
                                                                                                        v369 = v450 + 8;
                                                                                                        v442.m256i_i32[0] = v450 + 8;
                                                                                                        // goto LABEL_253;
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(74043, v470))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v335 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v470 = v335.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v337 = NewGlobalRef(v470);
                                                                                                        v327 = sub_46EF4360ED20(a1, 74043, v337);
                                                                                                    }
                                                                                                    v440 = sub_46EF4360F510(a1, v327);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                } else {
                                                                                                    if (v440 == 0) {
                                                                                                        // goto LABEL_435;
                                                                                                    }
                                                                                                    if ((((int)v327) >= v440.length) || (((int)v327) < 0)) {
                                                                                                        // goto LABEL_379;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v225, (int)v327, 1, v442.m256i_i64[0]);
                                                                                                    v440 = v450;
                                                                                                    v441 = v446;
                                                                                                    if (((int)v450) >= ((int)v446)) {
                                                                                                        Mt.e = v225;
                                                                                                        v378 = new ConcurrentHashMap();
                                                                                                        if (v378 != 0) {
                                                                                                            if (v378 == 0) {
                                                                                                                // goto LABEL_435;
                                                                                                            }
                                                                                                            super.<init>();
                                                                                                            Mt.f = v378;
                                                                                                            v440 = 8239;
                                                                                                            v442.m256i_i64[0] = 0x1B7A3AA703DC4E24;
                                                                                                            v441 = Mt.a ^ 0x1B7A68B64169C3FD;
                                                                                                            if (((int)(NativeSupport.raw(74045, v466))) == 0) {
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (lookup == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v384 = Object.lookup();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v386 = new Class[3];
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v386[0] = MethodHandles.Lookup.class;
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v386[1] = String.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v386[2] = MethodType.class;
                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v393 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (self.findStatic == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v384.findStatic();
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
                                                                                                                v402 = new Class[2];
                                                                                                                v402[0] = Integer.TYPE;
                                                                                                                if (Long.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Long.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v402[1] = Long.TYPE;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v409 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v411 = new Object[3];
                                                                                                                v411[0] = v384;
                                                                                                                v411[1] = "d";
                                                                                                                v411[2] = v409;
                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v466 = InternalUtil.invokeMethodHandle();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v466 = InternalUtil.spreadOf();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v417 = NewGlobalRef(v466);
                                                                                                                v466 = sub_46EF4360ED20(a1, 74045, v417);
                                                                                                            }
                                                                                                            v419 = new Object[2];
                                                                                                            v423 = Integer.valueOf();
                                                                                                            v419[0] = v423;
                                                                                                            v427 = Long.valueOf();
                                                                                                            v419[1] = v427;
                                                                                                            v431 = InternalUtil.invokeSpread();
                                                                                                            v440 = v431.intValue();
                                                                                                            Mt.Z = (int)v440;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)v468) == 255) {
                                                                                                    } else {
                                                                                                        v334 = v468 + 1;
                                                                                                    }
                                                                                                }
                                                                                                v452 = v334;
                                                                                                v446 = v446;
                                                                                                v441 = v450;
                                                                                                v453 = v450 + 8;
                                                                                                v442.m256i_i32[0] = v450 + 8;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.substring == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v227 == 0) {
                                                                                                    // goto LABEL_435;
                                                                                                }
                                                                                                v440 = v227.substring(v441);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(74044, v469))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v340 = NativeSupport.newString(stack);
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v469 = v340.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v342 = NewGlobalRef(v469);
                                                                                                    v339 = sub_46EF4360ED20(a1, 74044, v342);
                                                                                                }
                                                                                                if (self.getBytes == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v440 == 0) {
                                                                                                    // goto LABEL_435;
                                                                                                }
                                                                                                v440 = v440.getBytes(v339);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v441 = v467;
                                                                                                v442.m256i_i64[0] = v440;
                                                                                                v442.m256i_i32[2] = 0;
                                                                                                if (v440 == 0) {
                                                                                                    // goto LABEL_435;
                                                                                                }
                                                                                                if (v442.m256i_i32[2] >= v440.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v442.m256i_i32[2] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v345 = GetPrimitiveArrayCritical(v440, 0);
                                                                                                v442.m256i_i32[0] = *(v345 + v442.m256i_i32[2]);
                                                                                                ReleasePrimitiveArrayCritical(v440, v345, 2);
                                                                                                v442.m256i_i64[0] = ((long)v442.m256i_u32[0]) << 56;
                                                                                                v442.m256i_i64[1] = v440;
                                                                                                v442.m256i_i32[4] = 1;
                                                                                                if (v442.m256i_i32[4] >= v440.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v442.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v347 = GetPrimitiveArrayCritical(v440, 0);
                                                                                                v442.m256i_i32[2] = *(v347 + v442.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v440, v347, 2);
                                                                                                v442.m256i_i64[2] = 2;
                                                                                                v442.m256i_i64[0] = ((long)v442.m256i_u8[8]) << 48;
                                                                                                v442.m256i_i64[1] = v440;
                                                                                                if (v442.m256i_i32[4] >= v440.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v442.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v349 = GetPrimitiveArrayCritical(v440, 0);
                                                                                                v442.m256i_i32[2] = *(v349 + v442.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v440, v349, 2);
                                                                                                v442.m256i_i64[2] = 3;
                                                                                                v442.m256i_i64[0] = ((long)v442.m256i_u8[8]) << 40;
                                                                                                v442.m256i_i64[1] = v440;
                                                                                                if (v442.m256i_i32[4] >= v440.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v442.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v351 = GetPrimitiveArrayCritical(v440, 0);
                                                                                                v442.m256i_i32[2] = *(v351 + v442.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v440, v351, 2);
                                                                                                v442.m256i_i64[2] = 4;
                                                                                                v442.m256i_i64[0] = ((long)v442.m256i_u8[8]) << 32;
                                                                                                v442.m256i_i64[1] = v440;
                                                                                                if (v442.m256i_i32[4] >= v440.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v442.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v353 = GetPrimitiveArrayCritical(v440, 0);
                                                                                                v442.m256i_i32[2] = *(v353 + v442.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v440, v353, 2);
                                                                                                v442.m256i_i64[2] = 5;
                                                                                                v442.m256i_i64[0] = (int)(v442.m256i_i32[2] << 24);
                                                                                                v442.m256i_i64[1] = v440;
                                                                                                if (v442.m256i_i32[4] >= v440.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v442.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v355 = GetPrimitiveArrayCritical(v440, 0);
                                                                                                v442.m256i_i32[2] = *(v355 + v442.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v440, v355, 2);
                                                                                                v442.m256i_i64[2] = 6;
                                                                                                v442.m256i_i64[0] = v442.m256i_u8[8] << 16;
                                                                                                v442.m256i_i64[1] = v440;
                                                                                                if (v442.m256i_i32[4] >= v440.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v442.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v357 = GetPrimitiveArrayCritical(v440, 0);
                                                                                                v442.m256i_i32[2] = *(v357 + v442.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v440, v357, 2);
                                                                                                v442.m256i_i64[2] = 7;
                                                                                                v442.m256i_i64[0] = (int)(v442.m256i_i16[4] << 8);
                                                                                                v442.m256i_i64[1] = v440;
                                                                                                if ((v442.m256i_i32[4] >= v440.length) || (v442.m256i_i32[4] < 0)) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v359 = GetPrimitiveArrayCritical(v440, 0);
                                                                                                v442.m256i_i32[2] = *(v359 + v442.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v440, v359, 2);
                                                                                                *v442.m256i_i8 = v442.m256i_u8[8] | ((int)v442.m256i_u64[0]);
                                                                                                *(v442.m256i_u64[1]) = *v442.m256i_i8;
                                                                                                v442.m256i_i64[0] = v442.m256i_i64[2];
                                                                                                v442.m256i_i32[2] = 8;
                                                                                                v442.m256i_i64[1] = new byte[8];
                                                                                                ++v467;
                                                                                                if (v442.m256i_i64[1] == 0) {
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
                                                            // goto LABEL_379;
                                                        }
                                                    }
                                                    // goto LABEL_435;
                                                }
                                            }
                                        }
                                        v441 = v467 + v136;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v446 == 0) {
                                            // goto LABEL_435;
                                        }
                                        v440 = v446.charAt(v441);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v440) == 255) {
                                        } else {
                                            v162 = v440 + 1;
                                        }
                                        v133 = v453 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_435:
            // label LABEL_436:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
