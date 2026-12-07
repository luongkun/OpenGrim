package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/S
public class S {

    static int a; // I
    private static int z; // I
    private static int C; // I
    private static mz[] e; // [La/mz;
    private Rx k; // La/Rx;
    private ST B; // La/ST;
    private ov H; // La/ov;
    private NL t; // La/NL;
    private Tn w; // La/Tn;
    private Da b; // La/Da;
    private j2 S; // La/j2;
    private fN q; // La/fN;
    private List r; // Ljava/util/List;
    private Map E; // Ljava/util/Map;
    private Map J; // Ljava/util/Map;
    private Set A; // Ljava/util/Set;
    private Set Y; // Ljava/util/Set;
    private Map l; // Ljava/util/Map;
    private Map d; // Ljava/util/Map;
    private static long c; // J
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public S(Rx arg0, ST arg1, ov arg2, NL arg3, Tn arg4, Da arg5, j2 arg6) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef403b5020  (([Ljava/lang/Object;)La/wX;)
    // lift confidence: low
     wX Z(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x10, CallObjectMethodA x1, CallStaticObjectMethodA x14, CallVoidMethodA x1, ExceptionCheck x427, ExceptionClear x63, ExceptionOccurred x133, GetArrayLength x6, GetObjectArrayElement x6, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x73, IsInstanceOf x64, NewGlobalRef x34, NewObjectArray x145, NewStringUTF x69, PopLocalFrame x2, SetObjectArrayElement x462, Throw 
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef403ce9d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean F(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x3, CallNonvirtualVoidMethodA x1, CallObjectMethodA x3, CallStaticObjectMethodA x3, CallVoidMethodA x1, ExceptionCheck x241, ExceptionClear x28, ExceptionOccurred x63, GetArrayLength x5, GetObjectArrayElement x5, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x40, IsInstanceOf x33, NewGlobalRef x20, NewObjectArray x86, NewStringUTF x41, SetObjectA
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef403dc340  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean H(Object[] arg0) {
            byte v13;
            long v17;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v41;
            long v46;
            long v47;
            long v48;
            long v51;
            long v54;
            long v55;
            long v61;
            long v62;
            long v66;
            long v69;
            long v72;
            long v77;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            byte v100;
            long v102;
            long v103;
            long v105;
            long v108;
            long v112;
            long v114;
            long v120;
            long v121;
            long v126;
            long v128;
            long v131;
            long v133;
            long v139;
            long v141;
            long v143;
            long v148;
            long v149;
            long v153;
            long v154;
            long v158;
            long v160;
            long v167;
            long v172;
            long v181;
            long v183;
            long v189;
            long v198;
            long v200;
            long v203;
            long v205;
            long v209;
            long v210;
            Object[] v211 = new Object[7];
            long v213;

        if (arg0 == 0) {
            // goto LABEL_150;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_151;
        }
        if ((arg0[2] instanceof tt) == 0) {
            // goto LABEL_68;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_69;
        }
        if (arg0[0] == 0) {
            // goto LABEL_150;
        }
        v17 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_150;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof il) == 0) {
            // label LABEL_68:
            // label LABEL_69:
            // goto LABEL_151;
        }
        v24 = S.c ^ v17;
        if (((int)(NativeSupport.raw(64414, v209))) == 0) {
            v213 = Object.lookup();
            return false;
            v69 = new Class[3];
            v72 = env;
            NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v77 = MethodType.methodType();
            v213 = v213.findStatic();
            return false;
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v213;
            v92[1] = "g";
            v92[2] = v90;
            v209 = InternalUtil.invokeMethodHandle();
            v209 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v209);
            v209 = sub_46EF4360ED20(a1, 64414, v98);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if (self.J != 0) {
            if ((self.J.get(arg0[3]) instanceof kh) != 0) {
                v41 = self.J.get(arg0[3]);
                if ((self.J.get(arg0[3])) == 0) {
                    return false;
                }
                if (Object.class == 0) {
                    // goto LABEL_51;
                }
                // goto LABEL_51;
                if (Long.class == 0) {
                    // goto LABEL_51;
                }
                if (Long.class == 0) {
                    // goto LABEL_51;
                }
                v46 = env;
                if (Long.valueOf == 0) {
                    v48 = NativeSupport.raw(a1);
                    // goto LABEL_52;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                v47 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
        // [invalid target] v24 ^ 0x2BD2ED53A195[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (v41 != 0) {
                    v41[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_51;
                    }
                    if (arg0[2] != 0) {
                        arg0[2][0] = /*value unresolved*/ null;
                        if (arg0[1] != 0) {
                            arg0[1][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_51;
                            }
                            if (S.class == 0) {
                                // goto LABEL_51;
                            }
                            if (self.m == 0) {
                                // goto LABEL_51;
                            }
                            v210 = self.m(arg0[1]);
                            return false;
                            // goto LABEL_51;
                        }
                        // goto LABEL_196;
                        // label LABEL_51:
                        v48 = NativeSupport.exceptionOccurred();
                        // goto LABEL_52;
                    }
                }
                // label LABEL_196:
                v198 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_51;
                v48 = NativeSupport.raw(a1);
                // label LABEL_52:
                v51 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v48, Pl.class)) == 0) {
                        v100 = v48 instanceof Pl;
                        // label LABEL_136:
                        if (v100 != 0) {
                            // label LABEL_138:
                            if (((int)(NativeSupport.raw(64418, v209))) == 0) {
                                v158 = Object.lookup();
                                return false;
                                v160 = new Class[3];
                                v160[0] = MethodHandles.Lookup.class;
                                v160[1] = String.class;
                                v160[2] = MethodType.class;
                                v167 = MethodType.methodType();
                                return false;
                                v158.findStatic();
                                return false;
                                v172 = new Class[3];
                                v172[0] = Object.class;
                                v172[1] = Long.TYPE;
                                v172[2] = Long.TYPE;
                                v181 = MethodType.methodType();
                                v183 = new Object[3];
                                v183[0] = v158;
                                v183[1] = "g";
                                v183[2] = v181;
                                v209 = InternalUtil.invokeMethodHandle();
                                v209 = InternalUtil.spreadOf();
                                v189 = NewGlobalRef(v209);
                                v209 = sub_46EF4360ED20(a1, 64418, v189);
                            }
                            v143 = new Object[3];
                            v143[0] = v48;
                            v148 = Long.valueOf();
                            v143[1] = v148;
                            v149 = Long.valueOf();
                            v143[2] = v149;
                            v153 = InternalUtil.invokeSpread();
                            if (v153 != 0) {
                                v154 = env;
                                // label LABEL_184:
                                NativeSupport.raw(a1);
                                return false;
                            }
                            // goto LABEL_150;
                            return false;
                        }
                        // label LABEL_183:
                        v154 = env;
                        // goto LABEL_184;
                    }
                    if (((int)(NativeSupport.raw(64416, v209))) != 0) {
                        // label LABEL_55:
                        v54 = env;
                        v55 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v55[0] = v48;
                        v61 = Long.valueOf();
                        v55[1] = v61;
                        v62 = Long.valueOf();
                        v55[2] = v62;
                        v66 = InternalUtil.invokeSpread();
                        if (v66 != 0) {
                            Throw();
                        } else {
                            v200 = env;
                            if (NullPointerException.class == 0) {
                                v103 = NativeSupport.raw(a1);
                                // goto LABEL_134;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_106;
                        // goto LABEL_133;
                    }
                    // label LABEL_106:
                    v103 = NativeSupport.exceptionOccurred();
                    // label LABEL_134:
                    v141 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_183;
                    }
                    v100 = NativeSupport.raw(a1, v103, Pl.class);
                    // goto LABEL_136;
                    v54 = env;
                    if (Class.class == 0) {
                        // goto LABEL_133;
                    }
                    v105 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v54 = env;
                    // label LABEL_133:
                    v103 = NativeSupport.raw(a1);
                    // goto LABEL_134;
                    NativeSupport.raw(a1, v105, 2, v108);
                    if (methodType == 0) {
                        // goto LABEL_106;
                    }
                    v112 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_106;
                    }
                    // goto LABEL_106;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_106;
                    }
                    v114 = env;
                    if (self.findStatic == 0) {
                        v103 = NativeSupport.raw(a1);
                        // goto LABEL_134;
                    }
                    v205 = NativeSupport.raw(a1, aBxes);
                    v102.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_106;
                    }
                    v120 = env;
                    v121 = NativeSupport.raw(a1, 3, Class.class, 0, v205, v112, MethodHandles.Lookup.class, v209);
                    v120 = env;
                    NativeSupport.raw(a1, v121, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_132;
                    }
                    v126 = env;
                    if (Long.TYPE == 0) {
                        v139 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                    v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v121[1] = v128;
                    v121[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_132;
                    }
                    v131 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_132;
                    }
                    v120 = env;
                    v133 = NativeSupport.raw(a1, 3, Object.class, 0, v121);
                    v133[0] = v102;
                    v133[1] = "g";
                    v133[2] = v131;
                    v209 = InternalUtil.invokeMethodHandle();
                    v209 = InternalUtil.spreadOf();
                    v203 = NewGlobalRef(v209);
                    v209 = sub_46EF4360ED20(a1, 64416, v203);
                    // goto LABEL_55;
                    // label LABEL_132:
                    v139 = NativeSupport.exceptionOccurred();
                    // label LABEL_203:
                    if ((v139 instanceof Pl) == 0) {
                        v154 = env;
                        // goto LABEL_184;
                    }
                    // goto LABEL_138;
                    v139 = NativeSupport.raw(a1);
                    // goto LABEL_203;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_183;
            }
            // goto LABEL_68;
        }
        // label LABEL_150:
        // label LABEL_151:
    }

    // native EA: 0x46ef403de850  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean y(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallStaticObjectMethodA x4, ExceptionCheck x324, ExceptionClear x41, ExceptionOccurred x83, GetArrayLength x3, GetObjectArrayElement x3, GetObjectField x8, GetStaticLongField x1, GetStaticObjectField x60, IsInstanceOf x46, NewGlobalRef x27, NewObjectArray x112, NewStringUTF x54, PopLocalFrame x2, SetObjectArrayElement x353, Throw x16, ThrowNew x26
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef403f2130  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void t(Object[] arg0) {
            byte v11;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            int v35;
            long v43;
            long v45;
            long v52;
            long v57;
            long v67;
            long v69;
            long v75;
            long v77;
            long v82;
            long v83;
            long v87;
            long v89;
            long v91;
            long v92;
            long v95;
            long v99;
            long v101;
            long v105;
            long v111;
            long v113;
            long v116;
            long v118;
            long v124;
            long v126;
            long v132;
            long v133;
            long v137;
            int v141;
            int v144;
            long v147;
            long v149;
            long v150;
            long v153;
            long v157;
            long v159;
            long v163;
            long v169;
            long v171;
            long v174;
            long v176;
            long v182;
            long v184;
            long v190;
            long v191;
            long v195;
            int v196;
            long v203;
            long v205;
            long v212;
            long v216;
            long v224;
            long v226;
            long v232;
            long v234;
            long v235;
            long v245;
            long v247;
            long v249;
            long v256;
            long v261;
            long v270;
            long v272;
            long v278;
            long v284;
            long v289;
            long v290;
            long v294;
            long v297;
            long v299;
            long v306;
            long v311;
            long v320;
            long v322;
            long v330;
            long v331;
            long v336;
            long v337;
            long v338;
            long v339;
            long v344;
            long v345;
            long v348;

        v339 = 2;
        if (arg0 == 0) {
            // goto LABEL_290;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_291;
        }
        if (Long.class == 0) {
            // goto LABEL_293;
        }
        v11 = arg0[2] instanceof Long;
        if (v11 == 0) {
            // label LABEL_199:
            // goto LABEL_291;
        }
        if (Long.class == 0) {
            // goto LABEL_293;
        }
        if (self.longValue == 0) {
            // goto LABEL_293;
        }
        if (arg0[2] == 0) {
            // goto LABEL_290;
        }
        v338 = arg0[2].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        if (S.class == 0) {
            // goto LABEL_293;
        }
        if (S.c == 0) {
            // goto LABEL_293;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        v18 = S.c ^ v338;
        if (((int)(NativeSupport.raw(64428, v336))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_293;
            }
            if (lookup == 0) {
                // goto LABEL_293;
            }
            v203 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            // goto LABEL_293;
            if (Class.class == 0) {
                // goto LABEL_293;
            }
            v205 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_293;
            }
            v205[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_293;
            }
            v205[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_293;
            }
            v205[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_293;
            }
            v212 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_293;
            }
            if (self.findStatic == 0) {
                // goto LABEL_293;
            }
            v345 = v203.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            // goto LABEL_293;
            if (Class.class == 0) {
                // goto LABEL_293;
            }
            v216 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_293;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_293;
            }
            v216[0] = Long.TYPE;
            v216[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_293;
            }
            v224 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (Object.class == 0) {
                // goto LABEL_293;
            }
            v226 = new Object[3];
            v226[0] = v203;
            v226[1] = "g";
            v226[2] = v224;
            if (InternalUtil.class == 0) {
                // goto LABEL_293;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_293;
            }
            v336 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_293;
            }
            v336 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v232 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 64428, v232);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (self.A != 0) {
            v338 = self.A.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (Iterator.class == 0) {
                // goto LABEL_293;
            }
            v35 = -(v18 != 1);
            if (v18 <= 0) {
            }
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_293;
                }
                if (v338 == 0) {
                    // goto LABEL_290;
                }
                v337 = (int)(v338.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                if (((int)v337) == 0) {
                    // goto LABEL_293;
                }
                if (self.next == 0) {
                    // goto LABEL_293;
                }
                if (v338 == 0) {
                    // goto LABEL_290;
                }
                v337 = v338.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                if (wX.class == 0) {
                    // goto LABEL_293;
                }
                if ((v337 instanceof wX) == 0) {
                    // goto LABEL_229;
                }
                v338 = 1;
                if (arg0 == 0) {
                    // goto LABEL_290;
                }
                if ((((int)v338) >= arg0.length) || (((int)v338) < 0)) {
                    // goto LABEL_3;
                }
                v337 = arg0[v338];
                if (tt.class == 0) {
                    // goto LABEL_293;
                }
                if ((v337 instanceof tt) == 0) {
                    // label LABEL_229:
                    // goto LABEL_199;
                }
                if (((int)(NativeSupport.raw(64430, v336))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_293;
                    }
                    if (lookup == 0) {
                        // goto LABEL_293;
                    }
                    v43 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    // goto LABEL_293;
                    if (Class.class == 0) {
                        // goto LABEL_293;
                    }
                    v45 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_293;
                    }
                    v45[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_293;
                    }
                    v45[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_293;
                    }
                    v45[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_293;
                    }
                    v52 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    // goto LABEL_293;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_293;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_293;
                    }
                    v344 = v43.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    // goto LABEL_293;
                    if (Class.class == 0) {
                        // goto LABEL_293;
                    }
                    v57 = new Class[4];
                    if (Object.class == 0) {
                        // goto LABEL_293;
                    }
                    v57[0] = Object.class;
                    v57[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_293;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_293;
                    }
                    v57[2] = Long.TYPE;
                    v57[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_293;
                    }
                    v67 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_293;
                    }
                    v69 = new Object[3];
                    v69[0] = v43;
                    v69[1] = "f";
                    v69[2] = v67;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_293;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_293;
                    }
                    v336 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_293;
                    }
                    v336 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    v75 = NewGlobalRef(v336);
                    v336 = sub_46EF4360ED20(a1, 64430, v75);
                }
                if (Object.class == 0) {
                    // goto LABEL_293;
                }
                v77 = new Object[4];
                v77[0] = v337;
                v77[1] = v337;
                if (Long.class == 0) {
                    // goto LABEL_293;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_293;
                }
                v82 = Long.valueOf();
                v77[2] = v82;
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                v83 = Long.valueOf();
                v77[3] = v83;
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_293;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_293;
                }
                v87 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                if (v18 < 0) {
                    // goto LABEL_89;
                }
                if (v30 != 0) {
                    // goto LABEL_89;
                }
                if (v87 != 0) {
                    break;
                }
                // label LABEL_193:
                if (0 >= 0xFF) {
                } else {
                    v196 = 0 + 1;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_293;
                }
            }
            v338 = 0;
            v144 = jni_558(a1);
            if ((((int)v338) >= v144) || (((int)v338) < 0)) {
                // goto LABEL_237;
            }
            v337 = arg0[v338];
            if (il.class == 0) {
                // goto LABEL_239;
            }
            if ((v337 instanceof il) == 0) {
                // label LABEL_237:
                v169 = env;
                if (ClassCastException.class != 0) {
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_239:
                    v235 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_271:
                    v235 = NativeSupport.raw(a1);
                }
                // label LABEL_240:
                v245 = env;
                if ((NativeSupport.raw(a1, v235, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(64438, v336))) == 0) {
                        v247 = Object.lookup();
                        v249 = new Class[3];
                        v249[0] = MethodHandles.Lookup.class;
                        v249[1] = String.class;
                        v249[2] = MethodType.class;
                        v256 = MethodType.methodType();
                        v247.findStatic();
                        v261 = new Class[3];
                        v261[0] = Object.class;
                        v261[1] = Long.TYPE;
                        v261[2] = Long.TYPE;
                        v270 = MethodType.methodType();
                        v272 = new Object[3];
                        v272[0] = v247;
                        v272[1] = "g";
                        v272[2] = v270;
                        v336 = InternalUtil.invokeMethodHandle();
                        v336 = InternalUtil.spreadOf();
                        v278 = NewGlobalRef(v336);
                        // goto LABEL_326;
                        // goto LABEL_293;
                    }
                    // label LABEL_279:
                    v284 = new Object[3];
                    v284[0] = v235;
                    v289 = Long.valueOf();
                    v284[1] = v289;
                    v290 = Long.valueOf();
                    v284[2] = v290;
                    v294 = InternalUtil.invokeSpread();
                    if (v294 == 0) {
                        // goto LABEL_290;
                    }
                    Throw();
                    // goto LABEL_293;
                }
                // label LABEL_297:
                Throw(v235);
                // goto LABEL_293;
                // label LABEL_296:
                NativeSupport.raw(a1);
                // goto LABEL_297;
            }
            if (((int)(NativeSupport.raw(64435, v336))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_239;
                }
                if (lookup == 0) {
                    // goto LABEL_239;
                }
                v147 = Object.lookup();
                // goto LABEL_239;
                v149 = env;
                if (Class.class == 0) {
                    // goto LABEL_231;
                }
                v150 = NativeSupport.raw(a1, 3, Class.class, 0);
                v149 = env;
                // label LABEL_231:
                v235 = NativeSupport.raw(a1);
                // goto LABEL_240;
                NativeSupport.raw(a1, v150, 2, v153);
                if (methodType == 0) {
                    // goto LABEL_239;
                }
                v157 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                // goto LABEL_239;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_239;
                }
                v159 = env;
                if (self.findStatic == 0) {
                    v235 = NativeSupport.raw(a1);
                    // goto LABEL_240;
                }
                v331 = NativeSupport.raw(a1, aBxes);
                v348 = v147.findStatic();
                // goto LABEL_239;
                v149 = env;
                if (Class.class == 0) {
                    // goto LABEL_231;
                }
                v163 = NativeSupport.raw(a1, 4, Class.class, 0, v331, v157, MethodHandles.Lookup.class);
                v149 = env;
                if (Object.class == 0) {
                    // goto LABEL_231;
                }
                NativeSupport.raw(a1, v163, 0, Object.class);
                v163[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_239;
                }
                v169 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_271;
                }
                v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v163[2] = v171;
                v163[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_239;
                }
                v174 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                v149 = env;
                if (Object.class == 0) {
                    // goto LABEL_231;
                }
                v176 = NativeSupport.raw(a1, 3, Object.class, 0, v163);
                v176[0] = v147;
                v176[1] = "f";
                v176[2] = v174;
                if (InternalUtil.class == 0) {
                    // goto LABEL_239;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_239;
                }
                v336 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_239;
                }
                v336 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                v182 = NewGlobalRef(v336);
                v336 = sub_46EF4360ED20(a1, 64435, v182);
            }
            v149 = env;
            if (Object.class == 0) {
                // goto LABEL_231;
            }
            v184 = NativeSupport.raw(a1, 4, Object.class, 0, v77);
            v184[0] = v294;
            v184[1] = v337;
            if (Long.class == 0) {
                // goto LABEL_239;
            }
            if (Long.class == 0) {
                // goto LABEL_239;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_239;
            }
            v190 = Long.valueOf();
            v184[2] = v190;
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            v191 = Long.valueOf();
            v184[3] = v191;
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_239;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_239;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_239;
            }
            v195 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            // label LABEL_89:
            if (((int)(NativeSupport.raw(64439, v336))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_275;
                }
                if (lookup == 0) {
                    // goto LABEL_275;
                }
                v89 = Object.lookup();
                // goto LABEL_275;
                v91 = env;
                if (Class.class == 0) {
                    // goto LABEL_230;
                }
                v92 = NativeSupport.raw(a1, 3, Class.class, 0);
                v91 = env;
                // label LABEL_230:
                v234 = NativeSupport.raw(a1);
                // goto LABEL_276;
                NativeSupport.raw(a1, v92, 2, v95);
                if (methodType == 0) {
                    // goto LABEL_275;
                }
                v99 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                // goto LABEL_275;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_275;
                }
                v101 = env;
                if (self.findStatic == 0) {
                    v234 = NativeSupport.raw(a1);
                    // goto LABEL_276;
                }
                v330 = NativeSupport.raw(a1, aBxes);
                v348 = v89.findStatic();
                // goto LABEL_275;
                v91 = env;
                if (Class.class == 0) {
                    // goto LABEL_230;
                }
                v105 = NativeSupport.raw(a1, 4, Class.class, 0, v330, v99, MethodHandles.Lookup.class);
                v91 = env;
                if (Object.class == 0) {
                    // goto LABEL_230;
                }
                NativeSupport.raw(a1, v105, 0, Object.class);
                v105[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_275;
                }
                v111 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_327;
                }
                v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v105[2] = v113;
                v105[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_275;
                }
                v116 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                v91 = env;
                if (Object.class == 0) {
                    // goto LABEL_230;
                }
                v118 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
                v118[0] = v89;
                v118[1] = "g";
                v118[2] = v116;
                if (InternalUtil.class == 0) {
                    // goto LABEL_275;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_275;
                }
                v336 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_275;
                }
                v336 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                v124 = NewGlobalRef(v336);
                v336 = sub_46EF4360ED20(a1, 64439, v124);
            }
            v91 = env;
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            v126 = NativeSupport.raw(a1, 4, Object.class, 0, v184);
            v126[0] = v195;
            v126[1] = v87;
            if (Long.class == 0) {
                // goto LABEL_275;
            }
            if (Long.class == 0) {
                // goto LABEL_275;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_275;
            }
            v132 = Long.valueOf();
            v126[2] = v132;
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            v133 = Long.valueOf();
            v126[3] = v133;
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_275;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_275;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_275;
            }
            v137 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (v18 > 0) {
                if (lk.class == 0) {
                    // goto LABEL_275;
                }
                if (lk.class == 0) {
                    // goto LABEL_275;
                }
                v111 = env;
                if (lk.U == 0) {
                    // goto LABEL_327;
                }
                v338 = NativeSupport.raw(a1, lk.class, lk.U);
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                if (v137 == v338) {
                    // label LABEL_144:
                    if (v30 != 0) {
                        // goto LABEL_293;
                    }
                    // goto LABEL_193;
                }
                v338 = 3;
                v141 = jni_558(a1);
                if ((((int)v338) >= v141) || (((int)v338) < 0)) {
                    // label LABEL_273:
                    v111 = env;
                    if (ArrayIndexOutOfBoundsException.class != 0) {
                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                        // label LABEL_275:
                        v234 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_327:
                        v234 = NativeSupport.raw(a1);
                    }
                    // label LABEL_276:
                    v245 = env;
                    if ((NativeSupport.raw(a1, v234, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(64442, v336))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_293;
                            }
                            if (lookup == 0) {
                                // goto LABEL_293;
                            }
                            v297 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_293;
                            }
                            // goto LABEL_293;
                            if (Class.class == 0) {
                                // goto LABEL_293;
                            }
                            v299 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_293;
                            }
                            v299[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_293;
                            }
                            v299[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_293;
                            }
                            v299[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_293;
                            }
                            v306 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_293;
                            }
                            // goto LABEL_293;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_293;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_293;
                            }
                            v297.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_293;
                            }
                            // goto LABEL_293;
                            if (Class.class == 0) {
                                // goto LABEL_293;
                            }
                            v311 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_293;
                            }
                            v311[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_293;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_293;
                            }
                            v311[1] = Long.TYPE;
                            v311[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_293;
                            }
                            v320 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_293;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_293;
                            }
                            v322 = new Object[3];
                            v322[0] = v297;
                            v322[1] = "g";
                            v322[2] = v320;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_293;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_293;
                            }
                            v336 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_293;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_293;
                            }
                            v336 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_293;
                            }
                            v278 = NewGlobalRef(v336);
                            // label LABEL_326:
                            v336 = sub_46EF4360ED20(a1, 64442, v278);
                        }
                        // goto LABEL_279;
                    }
                    // goto LABEL_297;
                    // goto LABEL_296;
                }
                v337 = arg0[v338];
            }
            if (Collection.class == 0) {
                // goto LABEL_275;
            }
            if ((v337 instanceof Collection) == 0) {
                // goto LABEL_273;
            }
            if (Collection.class == 0) {
                // goto LABEL_275;
            }
            if (self.add == 0) {
                // goto LABEL_275;
            }
            if (v337 == 0) {
                // goto LABEL_273;
            }
            v337 = v337.add(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            // goto LABEL_144;
        }
        // label LABEL_290:
        // label LABEL_291:
        // label LABEL_293:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef403f6040  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean r(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x5, ExceptionCheck x211, ExceptionClear x31, ExceptionOccurred x72, GetArrayLength x5, GetObjectArrayElement x5, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x40, IsInstanceOf x36, IsSameObject x1, NewGlobalRef x19, NewObjectArray x79, NewStringUTF x38, SetObjectArrayElement x245, Throw x7, ThrowNew x12
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef40402750  (([Ljava/lang/Object;)La/iq;)
    // lift confidence: low
    private static iq a(Object[] arg0) {
            byte v7;
            byte v15;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v45;
            long v51;
            long v52;
            long v56;
            long v60;
            long v62;
            long v65;
            long v71;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v94;
            long v100;
            long v101;
            long v105;
            long v107;
            long v108;
            long v110;
            long v112;
            long v119;
            long v124;
            long v130;
            long v133;
            long v135;
            long v141;
            long v143;
            long v145;
            long v152;
            long v154;
            long v158;
            long v162;
            long v165;
            long v168;
            long v170;
            long v176;
            long v178;
            long v183;
            long v184;
            long v188;
            byte v190;
            long v192;
            long v193;
            long v199;
            long v200;
            long v205;
            long v208;
            long v210;
            long v216;
            long v218;
            long v222;
            long v228;
            long v230;
            long v233;
            long v235;
            long v241;
            long v244;
            long v250;
            long v251;
            long v255;
            long v259;
            long v261;
            long v268;
            long v272;
            long v278;
            long v281;
            long v283;
            long v289;
            long v291;
            long v296;
            long v297;
            long v303;
            long v305;
            long v308;
            long v313;
            long v319;
            long v322;
            long v331;
            long v333;
            long v337;
            long v339;
            long v341;
            long v347;
            long v355;
            long v363;
            long v366;
            long v368;
            long v374;
            long v377;
            long v380;
            long v386;
            long v387;
            long v391;
            long v393;
            long v394;
            long v399;
            long v401;
            long v408;
            long v414;
            long v415;
            long v420;
            long v422;
            long v426;
            long v427;
            long v433;
            long v439;
            long v442;
            long v443;
            long v449;
            long v450;
            long v455;
            long v456;
            long v458;
            long v460;
            long v466;
            long v471;
            long v476;
            long v479;
            long v481;
            long v487;
            long v489;
            long v491;
            long v497;
            long v498;
            long v502;
            long v503;
            long v507;
            long v509;
            long v516;
            long v521;
            long v524;
            long v532;
            long v534;
            long v540;
            long v542;
            long v546;
            long v547;
            long v553;
            long v555;
            long v559;
            long v563;
            long v565;
            long v568;
            long v570;
            long v576;
            long v578;
            long v580;
            long v586;
            long v595;
            long v602;
            long v605;
            long v607;
            long v613;
            long v616;
            long v622;
            long v623;
            byte v629;
            long v630;
            long v741;
            long v743;
            long v745;
            long v749;
            long v752;
            long v755;
            long v764;
            long v765;
            long v766;

        if (arg0 == 0) {
            // goto LABEL_425;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_426;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_51;
        }
        if (arg0[0] == 0) {
            // label LABEL_425:
            // label LABEL_426:
            // goto LABEL_427;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v15 = arg0[1] instanceof i9;
        if (v15 == 0) {
            // label LABEL_51:
            // goto LABEL_426;
        }
        if (((int)(NativeSupport.raw(64480, v764))) == 0) {
            v60 = Object.lookup();
            return null;
            v62 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v71 = MethodType.methodType();
            v765 = v60.findStatic();
            return null;
            v74 = new Class[2];
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v60;
            v85[1] = "g";
            v85[2] = v83;
            v764 = InternalUtil.invokeMethodHandle();
            v764 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v764);
            v764 = sub_46EF4360ED20(a1, 64480, v91);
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
        if (((int)(NativeSupport.raw(64482, v764))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_120;
            }
            if (lookup == 0) {
                // goto LABEL_120;
            }
            v143 = Object.lookup();
            // goto LABEL_120;
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_312;
            }
            v145 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            v93 = env;
            if (String.class == 0) {
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, v145, 1, String.class);
            v93 = env;
            if (MethodType.class == 0) {
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, v145, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_120;
            }
            v152 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            // goto LABEL_120;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_120;
            }
            v154 = env;
            if (self.findStatic == 0) {
                // goto LABEL_356;
            }
            v741 = NativeSupport.raw(a1, aBxes);
            v765 = v143.findStatic();
            // goto LABEL_120;
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_312;
            }
            v158 = NativeSupport.raw(a1, 2, Class.class, 0, v741, v152);
            if (Long.class == 0) {
                // goto LABEL_120;
            }
            v162 = env;
            if (Long.TYPE == 0) {
                // label LABEL_360:
                v108 = NativeSupport.raw(a1);
                // label LABEL_313:
                v377 = env;
                if ((NativeSupport.raw(a1, v108, Pl.class)) == 0) {
                    v394 = env;
                    // goto LABEL_328;
                }
                if (((int)(NativeSupport.raw(64486, v764))) != 0) {
                    // goto LABEL_316;
                }
                if (Object.class == 0) {
                    // goto LABEL_333;
                }
                if (lookup == 0) {
                    // goto LABEL_333;
                }
                v399 = Object.lookup();
                // goto LABEL_333;
                v192 = env;
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v401 = NativeSupport.raw(a1, 3, Class.class, 0);
                v192 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v401, 0, MethodHandles.Lookup.class);
                v192 = env;
                if (String.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v401, 1, String.class);
                v192 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v401, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_333;
                }
                v408 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                // goto LABEL_333;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_333;
                }
                v218 = env;
                v749 = NativeSupport.raw(a1, aBxes);
                v399.findStatic();
                v414 = env;
                v415 = NativeSupport.raw(a1, 3, Class.class, 0, v749, v408);
                v414 = env;
                NativeSupport.raw(a1, v415, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_352;
                }
                v420 = env;
                if (Long.TYPE == 0) {
                    v427 = NativeSupport.raw(a1);
                    // goto LABEL_370;
                }
                v422 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v415[1] = v422;
                v415[2] = Long.TYPE;
                // label LABEL_352:
                // label LABEL_370:
                v394 = env;
                // label LABEL_328:
                if ((NativeSupport.raw(a1, v427, Pl.class)) != 0) {
                    // label LABEL_413:
                    if (((int)(NativeSupport.raw(64493, v764))) == 0) {
                        v507 = Object.lookup();
                        return null;
                        v509 = new Class[3];
                        v509[0] = MethodHandles.Lookup.class;
                        v509[1] = String.class;
                        v509[2] = MethodType.class;
                        v516 = MethodType.methodType();
                        return null;
                        v507.findStatic();
                        return null;
                        v521 = new Class[3];
                        v524 = env;
                        NativeSupport.raw(a1, v521, 0, Object.class);
                        v521[1] = Long.TYPE;
                        v521[2] = Long.TYPE;
                        v532 = MethodType.methodType();
                        v534 = new Object[3];
                        v534[0] = v507;
                        v534[1] = "g";
                        v534[2] = v532;
                        v764 = InternalUtil.invokeMethodHandle();
                        v764 = InternalUtil.spreadOf();
                        v540 = NewGlobalRef(v764);
                        v764 = sub_46EF4360ED20(a1, 64493, v540);
                    }
                    v491 = new Object[3];
                    v491[0] = v427;
                    v497 = Long.valueOf();
                    v491[1] = v497;
                    v498 = Long.valueOf();
                    v491[2] = v498;
                    // goto LABEL_419;
                }
                // label LABEL_612:
                v503 = env;
                // goto LABEL_613;
                v414 = env;
                v433 = NativeSupport.raw(a1, 3, Object.class, 0, v415);
                v433[0] = v399;
                v433[1] = "g";
                v433[2] = v426;
                v764 = InternalUtil.invokeMethodHandle();
                v764 = InternalUtil.spreadOf();
                v439 = NewGlobalRef(v764);
                v764 = sub_46EF4360ED20(a1, 64486, v439);
                // label LABEL_316:
                v192 = env;
                v380 = NativeSupport.raw(a1, 3, Object.class, 0);
                v380[0] = v427;
                if (Long.class == 0) {
                    // goto LABEL_333;
                }
                if (Long.class == 0) {
                    // goto LABEL_333;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_333;
                }
                v386 = Long.valueOf();
                v380[1] = v386;
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                v387 = Long.valueOf();
                v380[2] = v387;
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_333;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_333;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_333;
                }
                v391 = InternalUtil.invokeSpread();
                v205 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_326;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_333;
                }
                if (v391 != 0) {
                    Throw(v391);
                    // goto LABEL_333;
                }
                // goto LABEL_358;
                // label LABEL_410:
                v393 = NativeSupport.raw(a1);
                // goto LABEL_411;
                // goto LABEL_352;
                v427 = NativeSupport.raw(a1);
                // goto LABEL_370;
                // label LABEL_581:
                v502 = NativeSupport.exceptionOccurred();
                // label LABEL_424:
                v503 = env;
                // label LABEL_613:
                NativeSupport.raw(a1, v502);
                return null;
                // label LABEL_333:
                v393 = NativeSupport.exceptionOccurred();
                // goto LABEL_411;
                // label LABEL_457:
                v393 = NativeSupport.raw(a1);
                // goto LABEL_411;
                // label LABEL_552:
                NativeSupport.raw(a1);
                // goto LABEL_612;
            }
            v165 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v158[0] = v165;
            v158[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_120;
            }
            v168 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_312;
            }
            v170 = NativeSupport.raw(a1, 3, Object.class, 0, v158);
            v170[0] = v143;
            v170[1] = "\u00cf";
            v170[2] = v168;
            if (InternalUtil.class == 0) {
                // goto LABEL_120;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_120;
            }
            v764 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_120;
            }
            v764 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v176 = NewGlobalRef(v764);
            v764 = sub_46EF4360ED20(a1, 64482, v176);
        }
        v93 = env;
        if (Object.class == 0) {
            // label LABEL_312:
            v108 = NativeSupport.raw(a1);
            // goto LABEL_313;
        }
        v94 = NativeSupport.raw(a1, 2, Object.class, 0, v20);
        if (Long.class == 0) {
            // goto LABEL_120;
        }
        if (Long.class == 0) {
            // goto LABEL_120;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_120;
        }
        v100 = Long.valueOf();
        v94[0] = v100;
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        v101 = Long.valueOf();
        v94[1] = v101;
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_120;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_120;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_120;
        }
        v105 = InternalUtil.invokeSpread();
        v107 = env;
        if (NativeSupport.hasException()) {
            v108 = NativeSupport.raw(a1);
            // goto LABEL_313;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_120;
        }
        if (((int)(NativeSupport.raw(64484, v764))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_120;
            }
            if (lookup == 0) {
                // goto LABEL_120;
            }
            v339 = Object.lookup();
            // goto LABEL_120;
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_312;
            }
            v341 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, v341, 0, MethodHandles.Lookup.class);
            v93 = env;
            if (String.class == 0) {
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, v341, 1, String.class);
            v93 = env;
            if (MethodType.class == 0) {
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, v341, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_120;
            }
            v347 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            // goto LABEL_120;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_120;
            }
            v154 = env;
            NativeSupport.raw(a1, aBxes);
            v339.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (Boolean.class == 0) {
                // goto LABEL_120;
            }
            v162 = env;
            v766 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_312;
            }
            v355 = NativeSupport.raw(a1, 4, Class.class, 0);
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_312;
            }
            NativeSupport.raw(a1, v355, 0, Object.class);
            v355[1] = Object.class;
            v162 = env;
            v363 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v355[2] = v363;
            v355[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_120;
            }
            v366 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_312;
            }
            v368 = NativeSupport.raw(a1, 3, Object.class, 0, v355, v347);
            v368[0] = v339;
            v368[1] = "f";
            v368[2] = v366;
            if (InternalUtil.class == 0) {
                // goto LABEL_120;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_120;
            }
            v764 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_120;
            }
            v764 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_120;
            }
            v374 = NewGlobalRef(v764);
            v764 = sub_46EF4360ED20(a1, 64484, v374);
            // goto LABEL_147;
            // goto LABEL_360;
            // label LABEL_120:
            v108 = NativeSupport.exceptionOccurred();
            // goto LABEL_313;
            // goto LABEL_360;
            // label LABEL_356:
            v108 = NativeSupport.raw(a1);
            // goto LABEL_313;
        }
        // label LABEL_147:
        v93 = env;
        if (Object.class == 0) {
            // goto LABEL_312;
        }
        v178 = NativeSupport.raw(a1, 4, Object.class, 0, v94);
        v178[0] = arg0[1];
        v178[1] = v105;
        if (Long.class == 0) {
            // goto LABEL_120;
        }
        if (Long.class == 0) {
            // goto LABEL_120;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_120;
        }
        v183 = Long.valueOf();
        v178[2] = v183;
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        v184 = Long.valueOf();
        v178[3] = v184;
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_120;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_120;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_120;
        }
        v188 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        if (Boolean.class == 0) {
            // goto LABEL_120;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_120;
        }
        v190 = v188.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_120;
        }
        if (v190 != 0) {
            if (((int)(NativeSupport.raw(64487, v764))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_333;
                }
                if (lookup == 0) {
                    // goto LABEL_333;
                }
                v458 = Object.lookup();
                // goto LABEL_333;
                v192 = env;
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v460 = NativeSupport.raw(a1, 3, Class.class, 0);
                v192 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v460, 0, MethodHandles.Lookup.class);
                v192 = env;
                if (String.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v460, 1, String.class);
                v192 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v460, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_333;
                }
                v466 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                // goto LABEL_333;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_333;
                }
                v218 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_457;
                }
                v752 = NativeSupport.raw(a1, aBxes);
                v765 = v458.findStatic();
                // goto LABEL_333;
                v192 = env;
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v471 = NativeSupport.raw(a1, 2, Class.class, 0, v752, v466);
                if (Long.class == 0) {
                    // goto LABEL_333;
                }
                v228 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_458;
                }
                v476 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v471[0] = v476;
                v471[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_333;
                }
                v479 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                v192 = env;
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                v481 = NativeSupport.raw(a1, 3, Object.class, 0, v471);
                v481[0] = v458;
                v481[1] = "\u00cf";
                v481[2] = v479;
                if (InternalUtil.class == 0) {
                    // goto LABEL_333;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_333;
                }
                v764 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_333;
                }
                v764 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                v487 = NewGlobalRef(v764);
                v764 = sub_46EF4360ED20(a1, 64487, v487);
            }
            v192 = env;
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v193 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_333;
            }
            if (Long.class == 0) {
                // goto LABEL_333;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_333;
            }
            v199 = Long.valueOf();
            v193[0] = v199;
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            v200 = Long.valueOf();
            v193[1] = v200;
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_333;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_333;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_333;
            }
            v765 = InternalUtil.invokeSpread();
            v205 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_326;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_333;
            }
            if (((int)(NativeSupport.raw(64489, v764))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_333;
                }
                if (lookup == 0) {
                    // goto LABEL_333;
                }
                v208 = Object.lookup();
                // goto LABEL_333;
                v192 = env;
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v210 = NativeSupport.raw(a1, 3, Class.class, 0);
                v192 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v210, 0, MethodHandles.Lookup.class);
                v192 = env;
                if (String.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v210, 1, String.class);
                v192 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v210, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_333;
                }
                v216 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                // goto LABEL_333;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_333;
                }
                v218 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_457;
                }
                v743 = NativeSupport.raw(a1, aBxes);
                v766 = v208.findStatic();
                // goto LABEL_333;
                v192 = env;
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v222 = NativeSupport.raw(a1, 4, Class.class, 0, v743, v216);
                v192 = env;
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v222, 0, Object.class);
                v222[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_333;
                }
                v228 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_458;
                }
                v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v222[2] = v230;
                v222[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_333;
                }
                v233 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                v192 = env;
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                v235 = NativeSupport.raw(a1, 3, Object.class, 0, v222);
                v235[0] = v208;
                v235[1] = "f";
                v235[2] = v233;
                if (InternalUtil.class == 0) {
                    // goto LABEL_333;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_333;
                }
                v764 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_333;
                }
                v764 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                v241 = NewGlobalRef(v764);
                v764 = sub_46EF4360ED20(a1, 64489, v241);
            }
            v192 = env;
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v244 = NativeSupport.raw(a1, 4, Object.class, 0, v193);
            v244[0] = arg0[1];
            v244[1] = v765;
            if (Long.class == 0) {
                // goto LABEL_333;
            }
            if (Long.class == 0) {
                // goto LABEL_333;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_333;
            }
            v250 = Long.valueOf();
            v244[2] = v250;
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            v251 = Long.valueOf();
            v244[3] = v251;
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_333;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_333;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_333;
            }
            v255 = InternalUtil.invokeSpread();
            v205 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_326:
                v393 = NativeSupport.raw(a1);
                // goto LABEL_411;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_333;
            }
            v228 = env;
            if ((NativeSupport.raw(a1, v255, iq.class)) == 0) {
                // label LABEL_358:
                v228 = env;
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // goto LABEL_333;
                // goto LABEL_458;
            }
            if (((int)(NativeSupport.raw(64491, v764))) != 0) {
                // label LABEL_244:
                v192 = env;
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                v291 = NativeSupport.raw(a1, 3, Object.class, 0, v244);
                v291[0] = v255;
                if (Long.class == 0) {
                    // goto LABEL_333;
                }
                if (Long.class == 0) {
                    // goto LABEL_333;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_333;
                }
                v296 = Long.valueOf();
                v291[1] = v296;
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                v297 = Long.valueOf();
                v291[2] = v297;
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_333;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_333;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_333;
                }
                InternalUtil.invokeSpread();
                v205 = env;
                if ((NativeSupport.raw(a1)) == 0) {
                    return null;
                }
                // goto LABEL_333;
                // goto LABEL_326;
            }
            if (Object.class == 0) {
                // goto LABEL_333;
            }
            if (lookup == 0) {
                // goto LABEL_333;
            }
            v259 = Object.lookup();
            // goto LABEL_333;
            v192 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v261 = NativeSupport.raw(a1, 3, Class.class, 0);
            v192 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
            v192 = env;
            if (String.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v261, 1, String.class);
            v192 = env;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v261, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_333;
            }
            v268 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            // goto LABEL_333;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_333;
            }
            v218 = env;
            if (self.findStatic == 0) {
                // goto LABEL_457;
            }
            v745 = NativeSupport.raw(a1, aBxes);
            v766 = v259.findStatic();
            // goto LABEL_333;
            v192 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v272 = NativeSupport.raw(a1, 3, Class.class, 0, v745, v268);
            v192 = env;
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v272, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_333;
            }
            v228 = env;
            v278 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v272[1] = v278;
            v272[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_333;
            }
            v281 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            v192 = env;
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v283 = NativeSupport.raw(a1, 3, Object.class, 0, v272);
            v283[0] = v259;
            v283[1] = "f";
            v283[2] = v281;
            if (InternalUtil.class == 0) {
                // goto LABEL_333;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_333;
            }
            v764 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_333;
            }
            v764 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            v289 = NewGlobalRef(v764);
            v764 = sub_46EF4360ED20(a1, 64491, v289);
            // goto LABEL_244;
            // label LABEL_458:
            v393 = NativeSupport.raw(a1);
            // label LABEL_411:
            v489 = env;
            if ((NativeSupport.raw(a1, v393, Pl.class)) != 0) {
                // goto LABEL_413;
            }
            // goto LABEL_612;
            // label LABEL_611:
            NativeSupport.raw(a1);
            // goto LABEL_612;
        }
        if (((int)(NativeSupport.raw(64495, v764))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_462;
            }
            if (lookup == 0) {
                // goto LABEL_462;
            }
            v542 = Object.lookup();
            // goto LABEL_462;
            v546 = env;
            if (Class.class == 0) {
                // goto LABEL_584;
            }
            v547 = NativeSupport.raw(a1, 3, Class.class, 0);
            v546 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_584;
            }
            NativeSupport.raw(a1, v547, 0, MethodHandles.Lookup.class);
            v546 = env;
            if (String.class == 0) {
                // goto LABEL_584;
            }
            NativeSupport.raw(a1, v547, 1, String.class);
            v546 = env;
            if (MethodType.class == 0) {
                // goto LABEL_584;
            }
            NativeSupport.raw(a1, v547, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_462;
            }
            v553 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_462;
            }
            // goto LABEL_462;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_462;
            }
            v555 = env;
            if (self.findStatic == 0) {
                // goto LABEL_585;
            }
            v755 = NativeSupport.raw(a1, aBxes);
            v765 = v542.findStatic();
            // goto LABEL_462;
            v546 = env;
            if (Class.class == 0) {
                // goto LABEL_584;
            }
            v559 = NativeSupport.raw(a1, 2, Class.class, 0, v755, v553);
            if (Long.class == 0) {
                // goto LABEL_462;
            }
            v563 = env;
            if (Long.TYPE == 0) {
                // label LABEL_586:
                v456 = NativeSupport.raw(a1);
                // label LABEL_463:
                v377 = env;
                if (Pl.class == 0) {
                    // goto LABEL_552;
                }
                if ((NativeSupport.raw(a1, v456, Pl.class)) == 0) {
                    if ((v456 instanceof Pl) == 0) {
                        // goto LABEL_612;
                    }
                    // goto LABEL_604;
                }
                // goto LABEL_540;
            }
            v565 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v559[0] = v565;
            v559[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_462;
            }
            v568 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_462;
            }
            v546 = env;
            if (Object.class == 0) {
                // label LABEL_584:
                v456 = NativeSupport.raw(a1);
                // goto LABEL_463;
            }
            v570 = NativeSupport.raw(a1, 3, Object.class, 0, v559);
            v570[0] = v542;
            v570[1] = "\u00cf";
            v570[2] = v568;
            if (InternalUtil.class == 0) {
                // goto LABEL_462;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_462;
            }
            v764 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_462;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_462;
            }
            v764 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_462;
            }
            v576 = NewGlobalRef(v764);
            v764 = sub_46EF4360ED20(a1, 64495, v576);
        }
        v442 = env;
        v443 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_462;
        }
        if (Long.class == 0) {
            // goto LABEL_462;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_462;
        }
        v449 = Long.valueOf();
        v443[0] = v449;
        if (NativeSupport.hasException()) {
            // goto LABEL_462;
        }
        v450 = Long.valueOf();
        v443[1] = v450;
        if (NativeSupport.hasException()) {
            // goto LABEL_462;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_462;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_462;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_462;
        }
        v765 = InternalUtil.invokeSpread();
        v455 = env;
        if (NativeSupport.hasException()) {
            v456 = NativeSupport.raw(a1);
            // goto LABEL_463;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_462;
        }
        if (((int)(NativeSupport.raw(64498, v764))) != 0) {
            // goto LABEL_523;
        }
        if (Object.class == 0) {
            // goto LABEL_462;
        }
        if (lookup == 0) {
            // goto LABEL_462;
        }
        v578 = Object.lookup();
        // goto LABEL_462;
        v546 = env;
        if (Class.class == 0) {
            // goto LABEL_584;
        }
        v580 = NativeSupport.raw(a1, 3, Class.class, 0);
        v546 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_584;
        }
        NativeSupport.raw(a1, v580, 0, MethodHandles.Lookup.class);
        v546 = env;
        if (String.class == 0) {
            // goto LABEL_584;
        }
        NativeSupport.raw(a1, v580, 1, String.class);
        v546 = env;
        if (MethodType.class == 0) {
            // goto LABEL_584;
        }
        NativeSupport.raw(a1, v580, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_462;
        }
        v586 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_462;
        }
        // goto LABEL_462;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_462;
        }
        v555 = env;
        if (self.findStatic == 0) {
            // label LABEL_585:
            v456 = NativeSupport.raw(a1);
            // goto LABEL_463;
        }
        NativeSupport.raw(a1, aBxes);
        v766 = v578.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_462;
        }
        if (Boolean.class == 0) {
            // goto LABEL_462;
        }
        v563 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_586;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v546 = env;
        if (Class.class == 0) {
            // goto LABEL_584;
        }
        v595 = NativeSupport.raw(a1, 4, Class.class, 0);
        v546 = env;
        if (Object.class == 0) {
            // goto LABEL_584;
        }
        NativeSupport.raw(a1, v595, 0, Object.class);
        v595[1] = Object.class;
        if (Long.class == 0) {
            // label LABEL_462:
            v456 = NativeSupport.exceptionOccurred();
            // goto LABEL_463;
        }
        v563 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_586;
        }
        v602 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v595[2] = v602;
        v595[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_462;
        }
        v605 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_462;
        }
        v546 = env;
        if (Object.class == 0) {
            // goto LABEL_584;
        }
        v607 = NativeSupport.raw(a1, 3, Object.class, 0, v595, v586);
        v607[0] = v578;
        v607[1] = "f";
        v607[2] = v605;
        if (InternalUtil.class == 0) {
            // goto LABEL_536;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_536;
        }
        v764 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_536;
        }
        v764 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        v613 = NewGlobalRef(v764);
        v764 = sub_46EF4360ED20(a1, 64498, v613);
        // label LABEL_523:
        v442 = env;
        if (Object.class == 0) {
            // goto LABEL_537;
        }
        v616 = NativeSupport.raw(a1, 4, Object.class, 0, v443);
        v616[0] = arg0[1];
        v616[1] = v765;
        if (Long.class == 0) {
            // goto LABEL_536;
        }
        if (Long.class == 0) {
            // goto LABEL_536;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_536;
        }
        v622 = Long.valueOf();
        v616[2] = v622;
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        v623 = Long.valueOf();
        v616[3] = v623;
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        // label LABEL_536:
        v630 = NativeSupport.exceptionOccurred();
        // goto LABEL_538;
        if (v629 == 0) {
            return null;
        }
        // label LABEL_27:
        if (((int)(NativeSupport.raw(64503, v764))) == 0) {
            v110 = Object.lookup();
            return null;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v119 = MethodType.methodType();
            return null;
            v765 = v110.findStatic();
            return null;
            v124 = new Class[2];
            v130 = GetStaticObjectField(Long.class);
            v124[0] = v130;
            v124[1] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v110;
            v135[1] = "\u00cf";
            v135[2] = v133;
            v764 = InternalUtil.invokeMethodHandle();
            v764 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v764);
            v764 = sub_46EF4360ED20(a1, 64503, v141);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(64504, v764))) == 0) {
            v303 = Object.lookup();
            return null;
            v305 = new Class[3];
            v308 = env;
            NativeSupport.raw(a1, v305, 0, MethodHandles.Lookup.class);
            v305[1] = String.class;
            v305[2] = MethodType.class;
            v313 = MethodType.methodType();
            v766 = v303.findStatic();
            return null;
            v319 = new Class[4];
            v319[0] = Object.class;
            v322 = env;
            NativeSupport.raw(a1, v319, 1, Object.class);
            v319[2] = Long.TYPE;
            v319[3] = Long.TYPE;
            v331 = MethodType.methodType();
            v333 = new Object[3];
            v333[0] = v303;
            v333[1] = "f";
            v333[2] = v331;
            v764 = InternalUtil.invokeMethodHandle();
            v764 = InternalUtil.spreadOf();
            v337 = NewGlobalRef(v764);
            v764 = sub_46EF4360ED20(a1, 64504, v337);
        }
        v45 = new Object[4];
        v45[0] = arg0[1];
        v45[1] = v42;
        v51 = Long.valueOf();
        v45[2] = v51;
        v52 = Long.valueOf();
        v45[3] = v52;
        v56 = InternalUtil.invokeSpread();
        if ((iq.class != 0) && ((v56 instanceof iq) == 0)) {
            // label LABEL_427:
        }
    }

    // native EA: 0x46ef4040a760  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void S(Object[] arg0) {
        if (self.E == 0) {
            // goto LABEL_51;
        }
        self.E.clear();
        if (self == 0) {
        }
        if (self.J == 0) {
            // goto LABEL_51;
        }
        self.J.clear();
        if (self == 0) {
        }
        if (self.A == 0) {
            // goto LABEL_51;
        }
        self.A.clear();
        if (self == 0) {
        }
        if (self.Y == 0) {
            // goto LABEL_51;
        }
        self.Y.clear();
        if (self == 0) {
        }
        if (self.l == 0) {
            // goto LABEL_51;
        }
        self.l.clear();
        if (self == 0) {
        }
        if (self.d == 0) {
            // label LABEL_51:
            return;
        }
        self.d.clear();
        if (self.r != 0) {
            self.r.clear();
            return;
        }
        // goto LABEL_51;
    }

    // native EA: 0x46ef4040b020  (([Ljava/lang/Object;)La/kV;)
    // lift confidence: low
     kV h(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v29;
            long v31;
            byte v35;
            long v37;
            long v40;
            long v43;
            long v45;
            long v47;
            long v48;
            long v55;
            long v57;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v86;
            long v87;
            long v92;
            long v95;
            long v97;
            long v104;
            long v109;
            long v116;
            long v119;
            long v121;
            long v127;
            long v130;
            long v136;
            long v137;
            long v143;
            long v145;
            long v152;
            long v159;
            long v160;
            long v165;
            long v168;
            long v170;
            long v176;
            long v179;
            long v185;
            long v186;
            long v190;
            byte v192;
            int v193;
            long v206;
            long v209;
            long v214;
            long v218;
            long v224;
            long v227;
            long v229;
            long v235;
            long v237;
            long v238;
            long v247;
            long v249;
            long v255;
            long v256;
            long v260;
            long v263;
            long v265;
            long v272;
            long v277;
            long v280;
            long v288;
            long v290;
            long v296;
            long v297;
            long v300;
            long v307;
            long v308;
            long v312;
            long v314;
            long v316;

        if (arg0 == 0) {
            // goto LABEL_235;
        }
        if (arg0.length <= 0) {
            // goto LABEL_236;
        }
        if (Long.class == 0) {
            // goto LABEL_238;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_180:
            // goto LABEL_236;
        }
        if (Long.class == 0) {
            // goto LABEL_238;
        }
        if (self.longValue == 0) {
            // goto LABEL_238;
        }
        if (arg0[0] == 0) {
            // goto LABEL_235;
        }
        arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (S.class == 0) {
            // goto LABEL_238;
        }
        if (S.c == 0) {
            // goto LABEL_238;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (((int)(NativeSupport.raw(64488, v307))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_238;
            }
            if (lookup == 0) {
                // goto LABEL_238;
            }
            v308 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            // goto LABEL_238;
            if (Class.class == 0) {
                // goto LABEL_238;
            }
            v206 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_238;
            }
            v209 = env;
            NativeSupport.raw(a1, v206, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_238;
            }
            v206[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_238;
            }
            v206[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_238;
            }
            v214 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_238;
            }
            if (self.findStatic == 0) {
                // goto LABEL_238;
            }
            v308 = v308.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            // goto LABEL_238;
            if (Class.class == 0) {
                // goto LABEL_238;
            }
            v218 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_238;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_238;
            }
            v224 = GetStaticObjectField(Long.class);
            v218[0] = v224;
            v218[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_238;
            }
            v227 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (Object.class == 0) {
                // goto LABEL_238;
            }
            v229 = new Object[3];
            v229[0] = v308;
            v229[1] = "g";
            v229[2] = v227;
            if (InternalUtil.class == 0) {
                // goto LABEL_238;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_238;
            }
            v307 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_238;
            }
            v307 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            v235 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 64488, v235);
        }
        if (Object.class == 0) {
            // goto LABEL_238;
        }
        v15 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_238;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_238;
        }
        v20 = Long.valueOf();
        v15[0] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        v21 = Long.valueOf();
        v15[1] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_238;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_238;
        }
        v25 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_238;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
        }
        if (S.class == 0) {
            // goto LABEL_238;
        }
        if (self.l == 0) {
            // goto LABEL_238;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (Map.class == 0) {
            // goto LABEL_238;
        }
        if (self.values == 0) {
            // goto LABEL_238;
        }
        if (self.l == 0) {
            // goto LABEL_235;
        }
        v29 = self.l.values();
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (Collection.class == 0) {
            // goto LABEL_238;
        }
        if (self.iterator == 0) {
            // goto LABEL_238;
        }
        if (v29 == 0) {
            // label LABEL_235:
            // label LABEL_236:
            // goto LABEL_238;
        }
        v31 = v29.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (Iterator.class == 0) {
            // goto LABEL_238;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_238;
            }
            if (v31 == 0) {
                // goto LABEL_235;
            }
            v35 = v31.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (v35 == 0) {
                // goto LABEL_211;
            }
            if (self.next == 0) {
                // goto LABEL_238;
            }
            v37 = v31.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (kV.class == 0) {
                // goto LABEL_238;
            }
            v40 = env;
            if ((NativeSupport.raw(a1, v37, kV.class)) == 0) {
                // goto LABEL_180;
            }
            if (arg0 == 0) {
                // goto LABEL_218;
            }
            if (arg0.length <= 1) {
                // goto LABEL_218;
            }
            v43 = env;
            if (il.class == 0) {
                // goto LABEL_271;
            }
            if ((NativeSupport.raw(a1, arg0[1], il.class)) == 0) {
                // label LABEL_218:
                v43 = env;
                if (ClassCastException.class != 0) {
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_220:
                    v237 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_271:
                    v237 = NativeSupport.raw(a1);
                }
                // goto LABEL_221;
            }
            if (((int)(NativeSupport.raw(64490, v307))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_220;
                }
                if (lookup == 0) {
                    // goto LABEL_220;
                }
                v45 = Object.lookup();
                // goto LABEL_220;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_210;
                }
                v48 = NativeSupport.raw(a1, 3, Class.class, 0);
                v47 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
                v47 = env;
                if (String.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v48, 1, String.class);
                v47 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v48, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_220;
                }
                v55 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                // goto LABEL_220;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_220;
                }
                v57 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_273;
                }
                v297 = NativeSupport.raw(a1, aBxes);
                v312 = v45.findStatic();
                // goto LABEL_220;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_210;
                }
                v61 = NativeSupport.raw(a1, 3, Class.class, 0, v297, v55, MethodHandles.Lookup.class, v307);
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v61, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_220;
                }
                v43 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_271;
                }
                v67 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v61[1] = v67;
                v61[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_220;
                }
                v70 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_210;
                }
                v72 = NativeSupport.raw(a1, 3, Object.class, 0, v61);
                v72[0] = v45;
                v72[1] = "f";
                v72[2] = v70;
                if (InternalUtil.class == 0) {
                    // goto LABEL_220;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_220;
                }
                v307 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_220;
                }
                v307 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                v78 = NewGlobalRef(v307);
                v307 = sub_46EF4360ED20(a1, 64490, v78);
            }
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_210;
            }
            v80 = NativeSupport.raw(a1, 3, Object.class, 0);
            v80[0] = v37;
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_220;
            }
            v86 = Long.valueOf();
            v80[1] = v86;
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            v87 = Long.valueOf();
            v80[2] = v87;
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_220;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_220;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_220;
            }
            v312 = InternalUtil.invokeSpread();
            v92 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_272;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_220;
            }
            if (((int)(NativeSupport.raw(64492, v307))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_220;
                }
                if (lookup == 0) {
                    // goto LABEL_220;
                }
                v95 = Object.lookup();
                // goto LABEL_220;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_210;
                }
                v97 = NativeSupport.raw(a1, 3, Class.class, 0);
                v47 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
                v47 = env;
                if (String.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v97, 1, String.class);
                v47 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v97, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_220;
                }
                v104 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                // goto LABEL_220;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_220;
                }
                v57 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_273;
                }
                v300 = NativeSupport.raw(a1, aBxes);
                v316 = v95.findStatic();
                // goto LABEL_220;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_210;
                }
                v109 = NativeSupport.raw(a1, 4, Class.class, 0, v300, v104, MethodHandles.Lookup.class);
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v109, 0, Object.class);
                v109[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_220;
                }
                v43 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_271;
                }
                v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v109[2] = v116;
                v109[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_220;
                }
                v119 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_210;
                }
                v121 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
                v121[0] = v95;
                v121[1] = "f";
                v121[2] = v119;
                if (InternalUtil.class == 0) {
                    // goto LABEL_220;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_220;
                }
                v307 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_220;
                }
                v307 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                v127 = NewGlobalRef(v307);
                v307 = sub_46EF4360ED20(a1, 64492, v127);
            }
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_210;
            }
            v130 = NativeSupport.raw(a1, 4, Object.class, 0, v80);
            v130[0] = arg0[1];
            v130[1] = v312;
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_220;
            }
            v136 = Long.valueOf();
            v130[2] = v136;
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            v137 = Long.valueOf();
            v130[3] = v137;
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_220;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_220;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_220;
            }
            v314 = InternalUtil.invokeSpread();
            v92 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_272:
                v237 = NativeSupport.raw(a1);
                // goto LABEL_221;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_220;
            }
            if (((int)(NativeSupport.raw(64494, v307))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_220;
                }
                if (lookup == 0) {
                    // goto LABEL_220;
                }
                v143 = Object.lookup();
                // goto LABEL_220;
                v47 = env;
                if (Class.class == 0) {
                    // goto LABEL_210;
                }
                v145 = NativeSupport.raw(a1, 3, Class.class, 0);
                v47 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
                v47 = env;
                if (String.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v145, 1, String.class);
                v47 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_210;
                }
                NativeSupport.raw(a1, v145, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_220;
                }
                v152 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                // goto LABEL_220;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_220;
                }
                v57 = env;
                NativeSupport.raw(a1, aBxes);
                v312 = v143.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_220;
                }
                v43 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_271;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v47 = env;
                // label LABEL_210:
                v237 = NativeSupport.raw(a1);
                // goto LABEL_221;
                NativeSupport.raw(a1, v159, 0, v160);
                if (Long.class == 0) {
                    // goto LABEL_220;
                }
                v43 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_271;
                }
                v165 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v159[1] = v165;
                v159[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_220;
                }
                v168 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_210;
                }
                v170 = NativeSupport.raw(a1, 3, Object.class, 0, v159, v152);
                v170[0] = v143;
                v170[1] = "f";
                v170[2] = v168;
                if (InternalUtil.class == 0) {
                    // goto LABEL_220;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_220;
                }
                v307 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_220;
                }
                v307 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                v176 = NewGlobalRef(v307);
                v307 = sub_46EF4360ED20(a1, 64494, v176);
                // goto LABEL_158;
                // label LABEL_273:
                v237 = NativeSupport.raw(a1);
                // label LABEL_221:
                v247 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v237, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(64496, v307))) != 0) {
                            // goto LABEL_224;
                        }
                        v263 = Object.lookup();
                        v265 = new Class[3];
                        v265[0] = MethodHandles.Lookup.class;
                        v265[1] = String.class;
                        v265[2] = MethodType.class;
                        v272 = MethodType.methodType();
                        v263.findStatic();
                        v277 = new Class[3];
                        v280 = env;
                        NativeSupport.raw(a1, v277, 0, Object.class);
                        v277[1] = Long.TYPE;
                        v277[2] = Long.TYPE;
                        v288 = MethodType.methodType();
                        v290 = new Object[3];
                        v290[0] = v263;
                        v290[1] = "g";
                        v290[2] = v288;
                        v307 = InternalUtil.invokeMethodHandle();
                        v307 = InternalUtil.spreadOf();
                        v296 = NewGlobalRef(v307);
                        v307 = sub_46EF4360ED20(a1, 64496, v296);
                        // label LABEL_224:
                        v249 = new Object[3];
                        v249[0] = v237;
                        v255 = Long.valueOf();
                        v249[1] = v255;
                        v256 = Long.valueOf();
                        v249[2] = v256;
                        v260 = InternalUtil.invokeSpread();
                        if (v260 == 0) {
                            // goto LABEL_235;
                        }
                        Throw(v260);
                        // label LABEL_238:
                        if (0 != 0) {
                            PopLocalFrame(0);
                        }
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v237);
                // goto LABEL_238;
            }
            // label LABEL_158:
            v47 = env;
            if (Object.class == 0) {
                // goto LABEL_210;
            }
            v179 = NativeSupport.raw(a1, 3, Object.class, 0, v130);
            v179[0] = v314;
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_220;
            }
            v185 = Long.valueOf();
            v179[1] = v185;
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            v186 = Long.valueOf();
            v179[2] = v186;
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_220;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_220;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_220;
            }
            v190 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (Boolean.class == 0) {
                // goto LABEL_220;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_220;
            }
            v192 = v190.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (v192 != 0) {
                break;
            }
            if (v25 != 0) {
                // label LABEL_211:
                if (0 == 0) {
                    return null;
                }
                v238 = env;
                // goto LABEL_213;
            }
            if (0 >= 0xFF) {
            } else {
                v193 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_238;
            }
        }
        if (0 != 0) {
            v238 = env;
            // label LABEL_213:
            NativeSupport.raw(a1, v37);
        }
    }

    // native EA: 0x46ef4040e4d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void i(Object[] arg0) {
            byte v11;
            long v22;
            long v25;
            long v30;
            long v31;
            long v35;
            long v43;
            long v47;
            long v52;
            long v53;
            long v57;
            long v68;
            long v70;
            long v76;
            long v81;
            long v84;
            long v92;
            long v94;
            long v100;
            long v105;
            long v113;
            long v116;
            long v117;
            long v119;
            long v121;
            long v123;
            long v127;
            long v130;
            long v138;
            long v142;
            long v145;
            long v151;
            long v154;
            long v156;
            long v163;
            long v168;
            long v177;
            long v179;
            long v185;
            long v188;
            long v190;
            long v195;
            long v197;
            long v199;
            long v200;
            long v201;
            long v204;
            long v205;

        v201 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_66;
        }
        v200 = arg0[1].longValue();
        v201 = 0;
        if (arg0 == 0) {
            // label LABEL_66:
            // goto LABEL_67;
        }
        if ((((int)v201) >= arg0.length) || (((int)v201) < 0)) {
            // label LABEL_67:
            // goto LABEL_68;
        }
        v200 = arg0[v201];
        if ((v200 instanceof kV) == 0) {
            // goto LABEL_72;
        }
        v22 = S.c ^ v200;
        if (((int)(NativeSupport.raw(64497, v195))) == 0) {
            v68 = Object.lookup();
            return;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v76 = MethodType.methodType();
            return;
            v68.findStatic();
            return;
            v81 = new Class[3];
            v84 = env;
            NativeSupport.raw(a1, v81, 0, Object.class);
            v81[1] = Long.TYPE;
            v81[2] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v68;
            v94[1] = "f";
            v94[2] = v92;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 64497, v100);
        }
        v25 = new Object[3];
        v25[0] = v200;
        v30 = Long.valueOf();
        v25[1] = v30;
        v31 = Long.valueOf();
        v25[2] = v31;
        v35 = InternalUtil.invokeSpread();
        v201 = 1;
        v201 = Integer.valueOf(v201);
        if (((int)(NativeSupport.raw(64499, v195))) == 0) {
            v197 = Object.lookup();
            v105 = new Class[2];
            v105[0] = Object.class;
            v105[1] = Object.class;
            v205 = MethodType.methodType();
            v113 = new Class[2];
            v113[0] = Integer.TYPE;
            v116 = env;
            v117 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v113[1] = v117;
            v188 = (int)(((int)(v113 >>> 32)) >>> 32);
            v119 = MethodType.methodType();
            return;
            v188 = 6;
            v121 = MethodHandleNatives.linkMethodHandleConstant();
            v123 = new Class[2];
            v123[0] = Integer.class;
            v123[1] = Integer.class;
            v204 = MethodType.methodType();
            return;
            v127 = new Class[6];
            v130 = env;
            NativeSupport.raw(a1, v127, 0, MethodHandles.Lookup.class);
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v127[3] = MethodType.class;
            v127[4] = MethodHandle.class;
            v127[5] = MethodType.class;
            v138 = MethodType.methodType();
            return;
            v197 = v197.findStatic();
            return;
            v190 = new Class[0];
            v142 = MethodType.methodType();
            v145 = new Object[6];
            v145[0] = v197;
            v145[1] = "apply";
            v145[2] = v142;
            v145[3] = v205;
            v145[4] = v121;
            v145[5] = v204;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 64499, v151);
        }
        new Object[0];
        v43 = InternalUtil.invokeSpread();
        if (self.d == 0) {
            // label LABEL_146:
            // label LABEL_72:
            // label LABEL_68:
            return;
        }
        v199 = self.d.merge(v35);
        if (((int)(NativeSupport.raw(64500, v195))) == 0) {
            v154 = Object.lookup();
            return;
            v156 = new Class[3];
            v156[0] = MethodHandles.Lookup.class;
            v156[1] = String.class;
            v156[2] = MethodType.class;
            v163 = MethodType.methodType();
            return;
            v197 = v154.findStatic();
            return;
            v168 = new Class[3];
            v168[0] = Object.class;
            v168[1] = Long.TYPE;
            v168[2] = Long.TYPE;
            v177 = MethodType.methodType();
            v179 = new Object[3];
            v179[0] = v154;
            v179[1] = "f";
            v179[2] = v177;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 64500, v185);
        }
        v47 = new Object[3];
        v47[0] = v200;
        v52 = Long.valueOf();
        v47[1] = v52;
        v53 = Long.valueOf();
        v47[2] = v53;
        v57 = InternalUtil.invokeSpread();
        if (self.l != 0) {
            v199 = self.l.remove(v57);
            return;
        }
        // goto LABEL_146;
    }

    // native EA: 0x46ef40410870  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean e(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallBooleanMethodA x5, CallNonvirtualVoidMethodA x3, CallObjectMethodA x6, CallStaticObjectMethodA x12, ExceptionCheck x469, ExceptionClear x48, ExceptionOccurred x115, GetArrayLength x8, GetObjectArrayElement x8, GetObjectField x10, GetStaticLongField x1, GetStaticObjectField x80, IsInstanceOf x56, NewGlobalRef x38, NewObjectArray x166, NewStringUTF x79, PopLocalFrame x2, SetObjec
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef4042ce60  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean m(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, ExceptionCheck x208, ExceptionClear x23, ExceptionOccurred x54, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x28, NewGlobalRef x20, NewObjectArray x80, NewStringUTF x40, SetObjectArrayElement x248, Throw x6, ThrowNew x10
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef40438f80  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void q(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v47;
            long v51;
            long v55;
            int v57;
            long v67;
            long v79;
            long v88;
            long v93;
            long v96;
            long v104;
            long v110;
            long v117;
            long v122;
            long v128;
            long v136;
            long v139;
            long v144;
            long v148;
            long v154;
            long v157;
            long v159;
            long v165;
            long v173;
            long v175;
            long v176;
            long v177;
            long v184;
            long v186;
            long v187;
            long v188;
            long v190;

        if (arg0 == 0) {
            // label LABEL_120:
            // goto LABEL_123;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_123;
        }
        if (il.class == 0) {
            // goto LABEL_125;
        }
        if ((arg0[0] instanceof il) == 0) {
            // label LABEL_121:
            // label LABEL_122:
            // label LABEL_123:
            // goto LABEL_125;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_122;
        }
        if (Long.class == 0) {
            // goto LABEL_125;
        }
        if (self.longValue == 0) {
            // goto LABEL_125;
        }
        if (arg0[1] == 0) {
            // goto LABEL_120;
        }
        v177 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (S.class == 0) {
            // goto LABEL_125;
        }
        if (S.c == 0) {
            // goto LABEL_125;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        v20 = S.c ^ v177;
        if (((int)(NativeSupport.raw(64543, v173))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_125;
            }
            if (lookup == 0) {
                // goto LABEL_125;
            }
            v175 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            // goto LABEL_125;
            if (Class.class == 0) {
                // goto LABEL_125;
            }
            v136 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_125;
            }
            v139 = env;
            NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_125;
            }
            v136[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_125;
            }
            v136[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_125;
            }
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_125;
            }
            if (self.findStatic == 0) {
                // goto LABEL_125;
            }
            v175 = v175.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            // goto LABEL_125;
            if (Class.class == 0) {
                // goto LABEL_125;
            }
            v148 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_125;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_125;
            }
            v154 = GetStaticObjectField(Long.class);
            v148[0] = v154;
            v148[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_125;
            }
            v157 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (Object.class == 0) {
                // goto LABEL_125;
            }
            v159 = new Object[3];
            v159[0] = v175;
            v159[1] = "g";
            v159[2] = v157;
            if (InternalUtil.class == 0) {
                // goto LABEL_125;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_125;
            }
            v173 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_125;
            }
            v173 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            v165 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(a1, 64543, v165);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (self.E != 0) {
            v177 = self.E.values();
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
            if (Collection.class == 0) {
                // goto LABEL_125;
            }
            if (self.iterator == 0) {
                // goto LABEL_125;
            }
            if (v177 != 0) {
                v177 = v177.iterator();
                v190 = v20 ^ 0x6C320D5B911C;
                do {
                    if (self.hasNext == 0) {
                        break;
                    }
                    if (v177 == 0) {
                        // goto LABEL_120;
                    }
                    v176 = (int)(v177.hasNext());
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (((int)v176) == 0) {
                        break;
                    }
                    if (self.next == 0) {
                        break;
                    }
                    if (v177 == 0) {
                        // goto LABEL_120;
                    }
                    v176 = v177.next();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Set.class == 0) {
                        break;
                    }
                    if ((v176 instanceof Set) == 0) {
                        // goto LABEL_121;
                    }
                    if (((int)(NativeSupport.raw(64544, v173))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_125;
                        }
                        if (lookup == 0) {
                            // goto LABEL_125;
                        }
                        v184 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_125;
                        }
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_125;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_125;
                        }
                        v67 = new Class[1];
                        if (Object.class == 0) {
                            // goto LABEL_125;
                        }
                        v67[0] = Object.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_125;
                        }
                        if (MethodType.methodType == 0) {
                            // goto LABEL_125;
                        }
                        v188 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (S.class == 0) {
                            // goto LABEL_125;
                        }
                        if (MethodHandleNatives.class == 0) {
                            // goto LABEL_125;
                        }
                        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                            // goto LABEL_125;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_125;
                        }
                        v79 = new Class[3];
                        if (Long.class == 0) {
                            // goto LABEL_125;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_125;
                        }
                        v79[0] = Long.TYPE;
                        if (il.class == 0) {
                            // goto LABEL_125;
                        }
                        v79[1] = il.class;
                        if (wX.class == 0) {
                            // goto LABEL_125;
                        }
                        v79[2] = wX.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_125;
                        }
                        v88 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        v187 = MethodHandleNatives.linkMethodHandleConstant();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_125;
                        }
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_125;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_125;
                        }
                        v93 = new Class[1];
                        v93[0] = wX.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_125;
                        }
                        v186 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        // goto LABEL_125;
                        if (Class.class == 0) {
                            // goto LABEL_125;
                        }
                        v96 = new Class[6];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_125;
                        }
                        v96[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_125;
                        }
                        v96[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_125;
                        }
                        v96[2] = MethodType.class;
                        v96[3] = MethodType.class;
                        if (MethodHandle.class == 0) {
                            // goto LABEL_125;
                        }
                        v96[4] = MethodHandle.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_125;
                        }
                        v96[5] = MethodType.class;
                        v104 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        // goto LABEL_125;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_125;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_125;
                        }
                        v184 = v184.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        // goto LABEL_125;
                        if (Class.class == 0) {
                            // goto LABEL_125;
                        }
                        v110 = new Class[3];
                        v110[0] = S.class;
                        if (Long.class == 0) {
                            // goto LABEL_125;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_125;
                        }
                        v110[1] = Long.TYPE;
                        if (il.class == 0) {
                            // goto LABEL_125;
                        }
                        v110[2] = il.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_125;
                        }
                        v117 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_125;
                        }
                        v122 = new Object[6];
                        v122[0] = v184;
                        v122[1] = "test";
                        v122[2] = v117;
                        v122[3] = v188;
                        v122[4] = v187;
                        v122[5] = v186;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_125;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_125;
                        }
                        v173 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_125;
                        }
                        v173 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        v128 = NewGlobalRef(v173);
                        v173 = sub_46EF4360ED20(a1, 64544, v128);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v47 = new Object[3];
                    v47[0] = self;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v51 = Long.valueOf();
                    v47[1] = v51;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v47[2] = arg0[0];
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    v55 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Set.class == 0) {
                        break;
                    }
                    if (self.removeIf == 0) {
                        break;
                    }
                    if (v176 == 0) {
                        // goto LABEL_120;
                    }
                    v177 = v176.removeIf(v55);
                    if ((NativeSupport.hasException()) || (v32 != 0)) {
                        break;
                    }
                    if (0 >= 0xFF) {
                    } else {
                        v57 = 0 + 1;
                    }
                } while (Iterator.class != 0);
                // goto LABEL_125;
            }
        }
        // goto LABEL_120;
        // label LABEL_125:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef4043af30  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean a(Object[] arg0) {
            byte v11;
            long v15;
            int v16;
            long v19;
            int v20;
            long v23;
            int v24;
            long v26;
            long v30;
            long v32;
            long v38;
            long v39;
            long v40;
            long v44;
            long v48;
            double v49;
            long v50;
            long v60;
            long v62;
            long v63;
            long v70;
            long v72;
            long v78;
            long v80;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v100;
            long v101;
            long v107;
            long v108;
            long v112;
            long v117;
            long v119;
            long v120;
            long v127;
            long v129;
            long v135;
            long v137;
            long v138;
            long v144;
            long v147;
            long v149;
            long v155;
            long v157;
            long v163;
            long v164;
            int v170;
            long v177;
            long v178;
            long v179;
            long v180;
            int v186;
            long v200;
            long v203;
            long v208;
            long v218;
            long v220;
            long v226;
            long v228;
            long v231;
            long v233;
            long v239;
            long v240;
            long v244;
            long v245;
            long v246;
            long v249;
            byte v251;
            long v253;
            long v255;
            long v262;
            long v264;
            long v270;
            long v271;
            long v276;
            long v278;
            long v281;
            long v283;
            long v289;
            long v296;
            long v297;
            long v300;
            long v301;
            long v307;
            long v308;
            long v312;
            long v314;
            long v315;
            long v317;
            long v320;
            long v321;
            long v327;
            long v328;
            long v332;
            long v334;
            long v335;
            long v336;
            long v338;
            long v339;
            long v342;
            long v346;
            long v348;
            long v354;
            long v355;
            long v360;
            long v362;
            long v365;
            long v367;
            long v373;
            long v375;
            long v382;
            long v384;
            long v390;
            long v391;
            long v396;
            long v398;
            long v401;
            long v403;
            long v409;
            long v413;
            long v415;
            long v422;
            long v427;
            long v436;
            long v438;
            long v444;
            long v454;
            long v456;
            long v460;
            long v465;
            long v466;
            long v470;
            long v471;
            long v475;
            long v477;
            long v484;
            long v489;
            long v498;
            long v500;
            long v508;
            long v510;
            long v513;
            long v516;
            long v519;
            long v521;
            long v523;
            long v530;
            double v531;
            Object[] v532 = new Object[7];
            long v533;
            long v534;
            long v536;
            long v540;
            long v544;

        if (arg0 == 0.0) {
            // goto LABEL_464;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_465;
        }
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        v11 = arg0[2] instanceof Long;
        if (v11 == 0) {
            // label LABEL_201:
            // goto LABEL_465;
        }
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (self.longValue == 0) {
            // goto LABEL_467;
        }
        if (arg0[2] == 0) {
            // goto LABEL_464;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        v15 = arg0[2].longValue();
        arg0[2].longValue() = arg0;
        if (arg0 == 0.0) {
            // goto LABEL_464;
        }
        v16 = COERCE_DOUBLE(arg0).length;
        if ((((int)1) >= v16) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if (tt.class == 0) {
            // goto LABEL_467;
        }
        if ((COERCE_DOUBLE(arg0)[0] instanceof tt) == 0) {
            // label LABEL_202:
            // goto LABEL_201;
        }
        v19 = COERCE_DOUBLE(arg0)[0];
        COERCE_DOUBLE(arg0)[0] = arg0;
        if (arg0 == 0.0) {
            // label LABEL_464:
            // label LABEL_465:
            // goto LABEL_467;
        }
        v20 = COERCE_DOUBLE(arg0).length;
        if ((((int)0) >= v20) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (il.class == 0) {
            // goto LABEL_467;
        }
        if ((COERCE_DOUBLE(arg0)[0] instanceof il) == 0) {
            // goto LABEL_202;
        }
        v23 = COERCE_DOUBLE(arg0)[0];
        COERCE_DOUBLE(arg0)[0] = arg0;
        if (arg0 == 0.0) {
            // goto LABEL_464;
        }
        v24 = COERCE_DOUBLE(arg0).length;
        if ((((int)3) >= v24) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if (wX.class == 0) {
            // goto LABEL_467;
        }
        if ((COERCE_DOUBLE(arg0)[0] instanceof wX) == 0) {
            // goto LABEL_202;
        }
        v26 = COERCE_DOUBLE(arg0)[0];
        if (S.class == 0) {
            // goto LABEL_467;
        }
        if (S.c == 0) {
            // goto LABEL_467;
        }
        v531 = COERCE_DOUBLE(S.c);
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        v30 = v531 ^ v15;
        v531 = -1.2654220039951123e-138;
        if (((int)(NativeSupport.raw(64547, v530))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_467;
            }
            if (lookup == 0) {
                // goto LABEL_467;
            }
            v533 = COERCE_DOUBLE(Object.lookup());
            if (NativeSupport.hasException()) {
                // goto LABEL_467;
            }
            if (CallSite.class == 0) {
                // goto LABEL_467;
            }
            if (Class.class == 0) {
                // goto LABEL_467;
            }
            v200 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_467;
            }
            v203 = env;
            NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_467;
            }
            v200[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_467;
            }
            v200[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_467;
            }
            v208 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_467;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_467;
            }
            if (self.findStatic == 0) {
                // goto LABEL_467;
            }
            v534 = v533.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_467;
            }
            // goto LABEL_467;
            if (Class.class == 0) {
                // goto LABEL_467;
            }
            v536 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_467;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_467;
            }
            v536[0] = Long.TYPE;
            v536[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_467;
            }
            v218 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_467;
            }
            if (Object.class == 0) {
                // goto LABEL_467;
            }
            v220 = new Object[3];
            v220[0] = v533;
            v220[1] = "g";
            v220[2] = v218;
            if (InternalUtil.class == 0) {
                // goto LABEL_467;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_467;
            }
            v530 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_467;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_467;
            }
            v530 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_467;
            }
            v226 = NewGlobalRef(v530);
            v530 = sub_46EF4360ED20(a1, 64547, v226);
        }
        if (Object.class == 0) {
            // goto LABEL_467;
        }
        v32 = COERCE_DOUBLE(new Object[2]);
        if (Long.class == 0) {
            // goto LABEL_467;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_467;
        }
        v38 = Long.valueOf();
        v39 = env;
        NativeSupport.raw(a1, v32, 0, v38);
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        v40 = Long.valueOf();
        v32[1] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_467;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_467;
        }
        v44 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        if (self == 0.0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_467;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_467;
            }
        }
        // label LABEL_467:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return false;
        if (self == 0) {
            // goto LABEL_464;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        if (Set.class == 0) {
            // goto LABEL_467;
        }
        if (self.iterator == 0) {
            // goto LABEL_467;
        }
        if ((self.method()) == 0) {
            // goto LABEL_464;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_467;
        }
        v48 = v44;
        v49 = self.method().iterator();
        v531 = self.method().iterator();
        if (Iterator.class == 0) {
            // goto LABEL_467;
        }
        v544 = v30 ^ 0x7031AF3F7F75;
        v50.m128d_f64[0] = 1.0;
        while (1) {
            v534 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_467;
            }
            if (v531 == 0.0) {
                // goto LABEL_464;
            }
            v531 = (int)(v531.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_467;
            }
            if (((int)v531) == 0) {
                v531 = 0;
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return false;
            }
            if (self.next == 0) {
                // goto LABEL_467;
            }
            if (v49 == 0.0) {
                // goto LABEL_464;
            }
            v531 = COERCE_DOUBLE(v49.next());
            if (NativeSupport.hasException()) {
                // goto LABEL_467;
            }
            if (Map.Entry.class == 0) {
                // goto LABEL_467;
            }
            if ((COERCE_DOUBLE(v531) instanceof Map.Entry) == 0) {
                // goto LABEL_202;
            }
            if (Map.Entry.class == 0) {
                // goto LABEL_296;
            }
            if (self.getKey == 0) {
                // goto LABEL_296;
            }
            if (v531 == 0.0) {
                // goto LABEL_294;
            }
            v531 = COERCE_DOUBLE(v531.getKey());
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            if (wX.class == 0) {
                // goto LABEL_296;
            }
            if ((COERCE_DOUBLE(v531) instanceof wX) == 0) {
                // label LABEL_294:
                v296 = env;
                if (ClassCastException.class != 0) {
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_296:
                    v297 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                } else {
                    v297 = COERCE_DOUBLE(NativeSupport.raw(a1));
                }
                v231 = env;
                if (Pl.class == 0) {
                    // goto LABEL_470;
                }
                if ((NativeSupport.raw(a1, COERCE_DOUBLE(v297), Pl.class)) == 0) {
                    // goto LABEL_471;
                }
                // label LABEL_299:
                if (((int)(NativeSupport.raw(64552, v530))) != 0) {
                    // label LABEL_300:
                    v300 = env;
                    if (Object.class != 0) {
                        v301 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v301[0] = COERCE_DOUBLE(v297);
                        v307 = Long.valueOf();
                        v301[1] = v307;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_316;
                        }
                        v308 = Long.valueOf();
                        v301[2] = v308;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_316;
                        }
                        v312 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                        if (v312 != 0.0) {
                            Throw();
                            // goto LABEL_316;
                        }
                        v510 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_316;
                        v315 = COERCE_DOUBLE(NativeSupport.raw(a1));
                        // label LABEL_317:
                        v231 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_470;
                        }
                        v251 = NativeSupport.raw(a1, COERCE_DOUBLE(v315), Pl.class);
                        // label LABEL_319:
                        if (v251 == 0) {
                            // goto LABEL_471;
                        }
                        // label LABEL_325:
                        // label LABEL_326:
                        if (((int)(NativeSupport.raw(64554, v530))) != 0) {
                            // label LABEL_327:
                            v320 = env;
                            v321 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v321[0] = COERCE_DOUBLE(v315);
                            v327 = Long.valueOf();
                            v321[1] = v327;
                            v328 = Long.valueOf();
                            v321[2] = v328;
                            v332 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                            if (v332 == 0.0) {
                                // label LABEL_440:
                                // goto LABEL_442;
                            }
                            Throw();
                            // goto LABEL_343;
                            // label LABEL_399:
                            v335 = COERCE_DOUBLE(NativeSupport.raw(a1));
                            // goto LABEL_400;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_343;
                        }
                        if (lookup == 0) {
                            // goto LABEL_343;
                        }
                        v334 = Object.lookup();
                        // goto LABEL_343;
                        v320 = env;
                        if (Class.class == 0) {
                            // goto LABEL_399;
                        }
                        v375 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v320 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_399;
                        }
                        NativeSupport.raw(a1, v375, 0, MethodHandles.Lookup.class);
                        v320 = env;
                        if (String.class == 0) {
                            // goto LABEL_399;
                        }
                        NativeSupport.raw(a1, v375, 1, String.class);
                        v320 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_399;
                        }
                        NativeSupport.raw(a1, v375, 2, MethodType.class);
                        // label LABEL_343:
                        v335 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                        // goto LABEL_400;
                        v384 = env;
                        if (self.findStatic == 0) {
                            v335 = COERCE_DOUBLE(NativeSupport.raw(a1));
                            // goto LABEL_400;
                        }
                        v523 = NativeSupport.raw(a1, aBxes);
                        v334.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_343;
                        }
                        v390 = env;
                        if (Class.class == 0) {
                            // goto LABEL_504;
                        }
                        v391 = NativeSupport.raw(a1, 3, Class.class, 0, v523, v382, MethodType.class);
                        v390 = env;
                        if (Object.class == 0) {
                            // goto LABEL_504;
                        }
                        NativeSupport.raw(a1, v391, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_398;
                        }
                        v396 = env;
                        if (Long.TYPE == 0) {
                            v409 = COERCE_DOUBLE(NativeSupport.raw(a1));
                            // goto LABEL_521;
                        }
                        v398 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v391[1] = v398;
                        v391[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_398;
                        }
                        v401 = MethodType.class.method();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_398;
                        }
                        v390 = env;
                        if (Object.class != 0) {
                            v403 = NativeSupport.raw(a1, 3, Object.class, 0, v391);
                            v403[0] = v334;
                            v403[1] = "g";
                            v403[2] = v401;
                            v530 = InternalUtil.invokeMethodHandle();
                            v530 = InternalUtil.spreadOf();
                            v516 = NewGlobalRef(v530);
                            v530 = sub_46EF4360ED20(a1, 64554, v516);
                            // goto LABEL_327;
                            // label LABEL_398:
                            v409 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                        } else {
                            // label LABEL_504:
                            v409 = COERCE_DOUBLE(NativeSupport.raw(a1));
                        }
                        // label LABEL_521:
                        if ((v409 instanceof Pl) != 0) {
                            // goto LABEL_403;
                        }
                        // label LABEL_523:
                        v471 = env;
                        // goto LABEL_472;
                        // label LABEL_505:
                        NativeSupport.exceptionOccurred();
                        // label LABEL_291:
                        // goto LABEL_471;
                        // label LABEL_316:
                        v315 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                        // goto LABEL_317;
                        v317 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                    } else {
                        v317 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    }
                    v231 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_470;
                    }
                    if ((NativeSupport.raw(a1, COERCE_DOUBLE(v317), Pl.class)) == 0) {
                        // goto LABEL_471;
                    }
                    // goto LABEL_325;
                }
                if (Object.class == 0) {
                    // goto LABEL_316;
                }
                if (lookup == 0) {
                    // goto LABEL_316;
                }
                v314 = Object.lookup();
                // goto LABEL_316;
                v338 = env;
                if (Class.class == 0) {
                    // goto LABEL_432;
                }
                v339 = NativeSupport.raw(a1, 3, Class.class, 0);
                v338 = env;
                // label LABEL_432:
                v315 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_317;
                NativeSupport.raw(a1, v339, 2, v342);
                if (methodType == 0) {
                    // goto LABEL_316;
                }
                v346 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_316;
                }
                // goto LABEL_316;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_316;
                }
                v348 = env;
                if (self.findStatic == 0) {
                    v315 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_317;
                }
                v521 = NativeSupport.raw(a1, aBxes);
                v314.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_316;
                }
                if (Pl.class == 0) {
                    // goto LABEL_505;
                }
                v354 = env;
                if (Class.class == 0) {
                    // goto LABEL_515;
                }
                v355 = NativeSupport.raw(a1, 3, Class.class, 0, v521, v346, MethodHandles.Lookup.class);
                v354 = env;
                if (Object.class == 0) {
                    // goto LABEL_515;
                }
                NativeSupport.raw(a1, v355, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_370;
                }
                v360 = env;
                if (Long.TYPE == 0) {
                    v373 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_516;
                }
                v362 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v355[1] = v362;
                v355[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_370;
                }
                v365 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_370;
                }
                v354 = env;
                if (Object.class != 0) {
                    v367 = NativeSupport.raw(a1, 3, Object.class, 0, v355);
                    v367[0] = v314;
                    v367[1] = "g";
                    v367[2] = v365;
                    v530 = InternalUtil.invokeMethodHandle();
                    v530 = InternalUtil.spreadOf();
                    v513 = NewGlobalRef(v530);
                    v530 = sub_46EF4360ED20(a1, 64552, v513);
                    // goto LABEL_300;
                    // label LABEL_370:
                    v373 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                } else {
                    // label LABEL_515:
                    v373 = COERCE_DOUBLE(NativeSupport.raw(a1));
                }
                // label LABEL_516:
                if ((v373 instanceof Pl) != 0) {
                    // goto LABEL_326;
                }
                // goto LABEL_523;
            }
            if ((v30 < 0) || (v48 != 0.0)) {
                break;
            }
            if (((int)(NativeSupport.raw(64549, v530))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_249;
                }
                if (lookup == 0) {
                    // goto LABEL_249;
                }
                v60 = Object.lookup();
                // goto LABEL_249;
                v62 = env;
                if (Class.class == 0) {
                    // goto LABEL_285;
                }
                v63 = NativeSupport.raw(a1, 3, Class.class, 0);
                v62 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_285;
                }
                NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
                v62 = env;
                if (String.class == 0) {
                    // goto LABEL_285;
                }
                NativeSupport.raw(a1, v63, 1, String.class);
                v62 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_285;
                }
                NativeSupport.raw(a1, v63, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_249;
                }
                v70 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                // goto LABEL_249;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_249;
                }
                v72 = env;
                if (self.findStatic == 0) {
                    v245 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_286;
                }
                NativeSupport.raw(a1, aBxes);
                v540 = v60.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_249;
                }
                v78 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_373;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v62 = env;
                // label LABEL_285:
                v245 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_286;
                NativeSupport.raw(a1, v80, 0, v81);
                v80[1] = v81;
                if (Long.class == 0) {
                    // goto LABEL_249;
                }
                v78 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_373:
                    v245 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_286;
                }
                v87 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v80[2] = v87;
                v80[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_249;
                }
                v90 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                v62 = env;
                if (Object.class == 0) {
                    // goto LABEL_285;
                }
                v92 = NativeSupport.raw(a1, 3, Object.class, 0, v80, v70);
                v92[0] = v60;
                v92[1] = "f";
                v92[2] = v90;
                // label LABEL_249:
                v245 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // label LABEL_286:
                v249 = env;
                if ((NativeSupport.raw(a1, COERCE_DOUBLE(v245), Pl.class)) != 0) {
                    // goto LABEL_299;
                }
                if ((COERCE_DOUBLE(v245) instanceof Pl) == 0) {
                    // goto LABEL_471;
                }
                // goto LABEL_325;
                // label LABEL_290:
                NativeSupport.raw(a1);
                // goto LABEL_291;
                v98 = NewGlobalRef(v530);
                v530 = sub_46EF4360ED20(a1, 64549, v98);
            }
            v100 = env;
            if (Object.class == 0) {
                v246 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // label LABEL_251:
                v249 = env;
                if ((NativeSupport.raw(a1, COERCE_DOUBLE(v246), Pl.class)) != 0) {
                    // goto LABEL_299;
                }
                v251 = COERCE_DOUBLE(v246) instanceof Pl;
                // goto LABEL_319;
                // goto LABEL_290;
            }
            v101 = NativeSupport.raw(a1, 4, Object.class, 0);
            v101[0] = COERCE_DOUBLE(v373);
            v101[1] = v26;
            if (Long.class == 0) {
                // goto LABEL_250;
            }
            if (Long.class == 0) {
                // goto LABEL_250;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_250;
            }
            v107 = Long.valueOf();
            v101[2] = v107;
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v108 = Long.valueOf();
            v101[3] = v108;
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_250;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_250;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_250;
            }
            v112 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            // label LABEL_250:
            v246 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_251;
            v531 = (int)(v112.method());
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (((int)v531) == 0) {
                if (Map.Entry.class == 0) {
                    // goto LABEL_343;
                }
                if (self.getKey == 0) {
                    // goto LABEL_343;
                }
                if (v531 == 0.0) {
                    // goto LABEL_440;
                }
                v531 = COERCE_DOUBLE(v531.getKey());
                if (NativeSupport.hasException()) {
                    // goto LABEL_343;
                }
                if (wX.class == 0) {
                    // goto LABEL_343;
                }
                if ((COERCE_DOUBLE(v531) instanceof wX) == 0) {
                    // label LABEL_442:
                    v454 = env;
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // goto LABEL_343;
                    v335 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // label LABEL_400:
                    v231 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_470;
                    }
                    if ((NativeSupport.raw(a1, COERCE_DOUBLE(v335), Pl.class)) == 0) {
                        // goto LABEL_471;
                    }
                    // label LABEL_403:
                    if (((int)(NativeSupport.raw(64555, v530))) == 0) {
                        v413 = Object.lookup();
                        v415 = new Class[3];
                        v415[0] = MethodHandles.Lookup.class;
                        v415[1] = String.class;
                        v415[2] = MethodType.class;
                        v422 = MethodType.methodType();
                        v413.findStatic();
                        v427 = new Class[3];
                        v427[0] = Object.class;
                        v427[1] = Long.TYPE;
                        v427[2] = Long.TYPE;
                        v436 = MethodType.methodType();
                        v438 = new Object[3];
                        v438[0] = v413;
                        v438[1] = "g";
                        v438[2] = v436;
                        v530 = InternalUtil.invokeMethodHandle();
                        v530 = InternalUtil.spreadOf();
                        v444 = NewGlobalRef(v530);
                        // goto LABEL_501;
                        // goto LABEL_467;
                    }
                    // label LABEL_453:
                    v460 = new Object[3];
                    v460[0] = COERCE_DOUBLE(v335);
                    v465 = Long.valueOf();
                    v460[1] = v465;
                    v466 = Long.valueOf();
                    v460[2] = v466;
                    v470 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v470 == 0.0) {
                        // goto LABEL_464;
                    }
                    v471 = env;
                    // goto LABEL_472;
                    // goto LABEL_467;
                }
                break;
            }
            // label LABEL_195:
            if (((int)v534) >= 0xFF) {
            } else {
                v186 = v534 + 1;
                0 = 0.0;
            }
            if (Iterator.class == 0) {
                // goto LABEL_467;
            }
        }
        if (((int)(NativeSupport.raw(64556, v530))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_232;
            }
            if (lookup == 0) {
                // goto LABEL_232;
            }
            v117 = Object.lookup();
            // goto LABEL_232;
            v119 = env;
            if (Class.class == 0) {
                // goto LABEL_282;
            }
            v120 = NativeSupport.raw(a1, 3, Class.class, 0);
            v119 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
            v119 = env;
            if (String.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v120, 1, String.class);
            v119 = env;
            if (MethodType.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v120, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_232;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            // goto LABEL_232;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_232;
            }
            v129 = env;
            if (self.findStatic == 0) {
                v228 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // label LABEL_233:
                v231 = env;
                if (Pl.class == 0) {
                    // goto LABEL_470;
                }
                if ((NativeSupport.raw(a1, COERCE_DOUBLE(v228), Pl.class)) == 0) {
                    // goto LABEL_471;
                }
                if (((int)(NativeSupport.raw(64558, v530))) != 0) {
                    // label LABEL_236:
                    v177 = env;
                    v233 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v233[0] = COERCE_DOUBLE(v228);
                    v239 = Long.valueOf();
                    v233[1] = v239;
                    v240 = Long.valueOf();
                    v233[2] = v240;
                    v244 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (v244 == 0.0) {
                        // label LABEL_435:
                        // goto LABEL_446;
                    }
                    Throw();
                    // goto LABEL_448;
                    // label LABEL_344:
                    v336 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_449;
                }
                if (Object.class == 0) {
                    // goto LABEL_448;
                }
                if (lookup == 0) {
                    // goto LABEL_448;
                }
                v253 = Object.lookup();
                // goto LABEL_448;
                v177 = env;
                if (Class.class == 0) {
                    // goto LABEL_344;
                }
                v255 = NativeSupport.raw(a1, 3, Class.class, 0);
                v177 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_344;
                }
                NativeSupport.raw(a1, v255, 0, MethodHandles.Lookup.class);
                v177 = env;
                if (String.class == 0) {
                    // goto LABEL_344;
                }
                NativeSupport.raw(a1, v255, 1, String.class);
                v177 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_344;
                }
                NativeSupport.raw(a1, v255, 2, MethodType.class);
                // label LABEL_448:
                v336 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // goto LABEL_449;
                v264 = env;
                if (self.findStatic == 0) {
                    v336 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_449;
                }
                v519 = NativeSupport.raw(a1, aBxes);
                v253.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (Pl.class == 0) {
                    // goto LABEL_505;
                }
                v270 = env;
                v271 = NativeSupport.raw(a1, 3, Class.class, 0, v519, v262, MethodType.class);
                v270 = env;
                NativeSupport.raw(a1, v271, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_281;
                }
                v276 = env;
                if (Long.TYPE == 0) {
                    v289 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_508;
                }
                v278 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v271[1] = v278;
                v271[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_281;
                }
                v281 = MethodType.class.method();
                if (NativeSupport.hasException()) {
                    // goto LABEL_281;
                }
                v270 = env;
                v283 = NativeSupport.raw(a1, 3, Object.class, 0, v271);
                v283[0] = v253;
                v283[1] = "g";
                v283[2] = v281;
                v530 = InternalUtil.invokeMethodHandle();
                v530 = InternalUtil.spreadOf();
                v508 = NewGlobalRef(v530);
                v530 = sub_46EF4360ED20(a1, 64558, v508);
                // goto LABEL_236;
                // label LABEL_281:
                v289 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // label LABEL_508:
                if ((v289 instanceof Pl) != 0) {
                    // label LABEL_452:
                    if (((int)(NativeSupport.raw(64560, v530))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_467;
                        }
                        if (lookup == 0) {
                            // goto LABEL_467;
                        }
                        v475 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_467;
                        }
                        // goto LABEL_467;
                        if (Class.class == 0) {
                            // goto LABEL_467;
                        }
                        v477 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_467;
                        }
                        v477[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_467;
                        }
                        v477[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_467;
                        }
                        v477[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_467;
                        }
                        v484 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_467;
                        }
                        // goto LABEL_467;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_467;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_467;
                        }
                        v475.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_467;
                        }
                        // goto LABEL_467;
                        if (Class.class == 0) {
                            // goto LABEL_467;
                        }
                        v489 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_467;
                        }
                        v489[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_467;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_467;
                        }
                        v489[1] = Long.TYPE;
                        v489[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_467;
                        }
                        v498 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_467;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_467;
                        }
                        v500 = new Object[3];
                        v500[0] = v475;
                        v500[1] = "g";
                        v500[2] = v498;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_467;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_467;
                        }
                        v530 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_467;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_467;
                        }
                        v530 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_467;
                        }
                        v444 = NewGlobalRef(v530);
                        // label LABEL_501:
                        v530 = sub_46EF4360ED20(a1, 64560, v444);
                    }
                    // goto LABEL_453;
                }
                // goto LABEL_523;
                v289 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_508;
            }
            NativeSupport.raw(a1, aBxes);
            v540 = v117.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (Double.class == 0) {
                // goto LABEL_232;
            }
            v135 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_372;
            }
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v119 = env;
            // label LABEL_282:
            v228 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_233;
            NativeSupport.raw(a1, v137, 0, v138);
            v137[1] = v138;
            if (Long.class == 0) {
                // goto LABEL_232;
            }
            v135 = env;
            if (Long.TYPE == 0) {
                // label LABEL_372:
                v228 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_233;
            }
            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v137[2] = v144;
            v137[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_232;
            }
            v147 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v119 = env;
            if (Object.class == 0) {
                // goto LABEL_282;
            }
            v149 = NativeSupport.raw(a1, 3, Object.class, 0, v137, v127);
            v149[0] = v117;
            v149[1] = "f";
            v149[2] = v147;
            if (InternalUtil.class == 0) {
                // goto LABEL_232;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_232;
            }
            v530 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_232;
            }
            v530 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v155 = NewGlobalRef(v530);
            v530 = sub_46EF4360ED20(a1, 64556, v155);
        }
        v119 = env;
        if (Object.class == 0) {
            // goto LABEL_282;
        }
        v157 = NativeSupport.raw(a1, 4, Object.class, 0);
        v157[0] = COERCE_DOUBLE(v289);
        v157[1] = 0xA349FDC871730D7E;
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_232;
        }
        v163 = Long.valueOf();
        v157[2] = v163;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        v164 = Long.valueOf();
        v157[3] = v164;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        // label LABEL_232:
        v228 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        // goto LABEL_233;
        if (v289 <= 1.0) {
            if (v289 >= 1.0) {
                v170 = (LOBYTE((_mm_cmpneq_sd((__m128d)*(unsigned __int64 *)v531, v50).m128d_f64)[0])) & 1;
            }
        }
        v531 = v170;
        if (v30 >= 2) {
            if (v19 != 0.0) {
                // goto LABEL_437;
            }
            if (v170 <= 0) {
                v532 = v531;
                if (Map.Entry.class == 0) {
                    // goto LABEL_448;
                }
                if (self.getValue == 0) {
                    // goto LABEL_448;
                }
                if (v30 == 0) {
                    // goto LABEL_435;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (kh.class == 0) {
                    // goto LABEL_448;
                }
                if ((v30.getValue() instanceof kh) == 0) {
                    // label LABEL_446:
                    v456 = env;
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // goto LABEL_448;
                    v336 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // label LABEL_449:
                    v231 = env;
                    if ((NativeSupport.raw(a1, COERCE_DOUBLE(v336), Pl.class)) != 0) {
                        // goto LABEL_452;
                    }
                    // label LABEL_471:
                    v471 = env;
                    // label LABEL_472:
                    NativeSupport.raw(a1);
                    // goto LABEL_467;
                    // label LABEL_470:
                    NativeSupport.raw(a1);
                    // goto LABEL_471;
                }
                if (Object.class == 0) {
                    // goto LABEL_448;
                }
                // goto LABEL_448;
                if (Long.class == 0) {
                    // goto LABEL_448;
                }
                if (Long.class == 0) {
                    // goto LABEL_448;
                }
                v177 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_344;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                v178 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+5);
                v544[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                v179 = v30.getValue();
                v180 = v30.getValue();
                if ((v30.getValue()) == 0) {
                    // goto LABEL_435;
                }
                v180[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (v19 == 0) {
                    // goto LABEL_435;
                }
                v19[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (v23 == 0) {
                    // goto LABEL_435;
                }
                v23[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (S.class == 0) {
                    // goto LABEL_448;
                }
                if (self.m == 0) {
                    // goto LABEL_448;
                }
                if (v336 == 0.0) {
                    // goto LABEL_435;
                }
                v531 = COERCE_DOUBLE(v336).m(v23);
                if (NativeSupport.hasException()) {
                    // goto LABEL_448;
                }
                if (((int)v531) != 0) {
                    // goto LABEL_436;
                }
            }
            // goto LABEL_195;
        }
        if (v19 == 0.0) {
            if (v170 == 0) {
                // goto LABEL_195;
            }
            // label LABEL_436:
            v531 = 1;
        }
        // label LABEL_437:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef40440d00  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean C(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x178, ExceptionClear x27, ExceptionOccurred x69, GetArrayLength x4, GetObjectArrayElement x4, GetStaticLongField x1, GetStaticObjectField x38, IsInstanceOf x27, IsSameObject x2, NewGlobalRef x18, NewObjectArray x71, NewStringUTF x36, SetObjectArrayElement x211, Throw x5, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef4044b5e0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean J(Object[] arg0) {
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
            long v46;
            long v48;
            long v51;
            long v54;
            long v59;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            long v96;
            long v97;
            long v99;
            long v101;
            long v104;
            long v107;
            long v114;
            long v118;
            long v121;
            long v125;
            long v128;
            long v131;
            long v133;
            long v139;
            long v141;
            long v142;
            long v149;
            long v153;
            long v156;
            long v160;
            long v163;
            long v166;
            long v168;
            long v174;
            long v177;
            long v183;
            long v184;
            long v188;
            byte v190;
            long v193;
            long v199;
            long v200;
            long v204;
            byte v206;
            long v207;
            long v211;
            long v212;
            long v218;
            long v219;
            long v223;
            long v225;
            long v226;
            long v228;
            long v229;
            byte v233;
            long v235;
            long v238;
            long v242;
            long v244;
            long v249;
            long v250;
            long v255;
            long v257;
            long v261;
            long v262;
            long v264;
            long v266;
            long v268;
            long v275;
            long v280;
            long v283;
            long v291;
            long v293;
            long v299;
            long v303;
            long v305;
            long v311;
            long v317;
            long v320;
            long v325;
            long v329;
            long v331;
            long v337;
            long v339;
            long v341;
            long v347;
            long v357;
            long v360;
            long v365;
            long v369;
            long v371;
            long v377;
            long v379;
            long v380;
            long v382;
            long v388;
            long v397;
            long v403;
            long v404;
            long v408;
            byte v410;
            long v412;
            long v414;
            long v420;
            long v425;
            long v431;
            long v434;
            long v436;
            long v442;
            long v445;
            long v451;
            long v452;
            long v456;
            long v461;
            long v463;
            long v470;
            long v475;
            long v478;
            long v486;
            long v488;
            long v498;
            long v499;
            long v501;
            long v505;
            long v508;
            long v513;
            long v514;
            long v515;
            long v516;

        if (arg0 == 0) {
            // goto LABEL_385;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_386;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_39;
        }
        if (arg0[2] == 0) {
            // label LABEL_385:
            // label LABEL_386:
            return false;
        }
        arg0[2].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v15 = arg0[0] instanceof i9;
        if (v15 == 0) {
            // label LABEL_39:
            // goto LABEL_386;
        }
        if (((int)(NativeSupport.raw(64596, v513))) == 0) {
            v514 = Object.lookup();
            return false;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v514 = v514.findStatic();
            return false;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v514;
            v74[1] = "g";
            v74[2] = v72;
            v513 = InternalUtil.invokeMethodHandle();
            v513 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 64596, v80);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (v30 != 0) {
            // label LABEL_27:
            if (((int)(NativeSupport.raw(64604, v513))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_81;
                }
                if (lookup == 0) {
                    // goto LABEL_81;
                }
                v99 = Object.lookup();
                // goto LABEL_81;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_370;
                }
                v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                v32 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                v32 = env;
                if (String.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v107, 1, String.class);
                v32 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v107, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_81;
                }
                v114 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                if (S.class == 0) {
                    // goto LABEL_81;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_81;
                }
                v118 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_151;
                }
                v498 = NativeSupport.raw(a1, aBxes);
                v514 = v99.findStatic();
                // goto LABEL_81;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_370;
                }
                v121 = NativeSupport.raw(a1, 2, Class.class, 0, v498, v114);
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                v125 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_422;
                }
                v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v121[0] = v128;
                v121[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_81;
                }
                v131 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v32 = env;
                if (Object.class == 0) {
                    // goto LABEL_370;
                }
                v133 = NativeSupport.raw(a1, 3, Object.class, 0, v121);
                v133[0] = v99;
                v133[1] = "\u00cf";
                v133[2] = v131;
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_81;
                }
                v513 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_81;
                }
                v513 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v139 = NewGlobalRef(v513);
                v513 = sub_46EF4360ED20(a1, 64604, v139);
            }
            v32 = env;
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            v33 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_81;
            }
            v39 = Long.valueOf();
            v33[0] = v39;
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v40 = Long.valueOf();
            v33[1] = v40;
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_81;
            }
            v44 = InternalUtil.invokeSpread();
            v46 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_38:
                v48 = NativeSupport.raw(a1);
                // goto LABEL_371;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_81;
            }
            if (((int)(NativeSupport.raw(64606, v513))) != 0) {
                // label LABEL_140:
                v32 = env;
                if (Object.class == 0) {
                    // goto LABEL_370;
                }
                v177 = NativeSupport.raw(a1, 4, Object.class, 0, v33);
                v177[0] = arg0[0];
                v177[1] = v44;
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_81;
                }
                v183 = Long.valueOf();
                v177[2] = v183;
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v184 = Long.valueOf();
                v177[3] = v184;
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_81;
                }
                v188 = InternalUtil.invokeSpread();
                v46 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_38;
                }
                v190 = NativeSupport.raw(a1);
                v118 = env;
                if (v190 != 0) {
                    // goto LABEL_151;
                }
                if ((NativeSupport.raw(a1, arg0)) <= 1) {
                    // goto LABEL_324;
                }
                v125 = env;
                if ((NativeSupport.raw(a1, arg0[1], iq.class)) == 0) {
                    // label LABEL_324:
                    v125 = env;
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // goto LABEL_81;
                    // goto LABEL_422;
                }
                if (((int)(NativeSupport.raw(64607, v513))) != 0) {
                    // goto LABEL_329;
                }
                if (Object.class == 0) {
                    // goto LABEL_81;
                }
                if (lookup == 0) {
                    // goto LABEL_81;
                }
                v412 = Object.lookup();
                // goto LABEL_81;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_370;
                }
                v414 = NativeSupport.raw(a1, 3, Class.class, 0);
                v32 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v414, 0, MethodHandles.Lookup.class);
                v32 = env;
                if (String.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v414, 1, String.class);
                v32 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v414, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_81;
                }
                v420 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                // goto LABEL_81;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_81;
                }
                v118 = env;
                v508 = NativeSupport.raw(a1, aBxes);
                v514 = v412.findStatic();
                // goto LABEL_81;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_370;
                }
                v425 = NativeSupport.raw(a1, 3, Class.class, 0, v508, v420);
                v32 = env;
                if (Object.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v425, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                v125 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_422;
                }
                v431 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v425[1] = v431;
                v425[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_81;
                }
                v434 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v32 = env;
                if (Object.class == 0) {
                    // goto LABEL_370;
                }
                v436 = NativeSupport.raw(a1, 3, Object.class, 0, v425);
                v436[0] = v412;
                v436[1] = "f";
                v436[2] = v434;
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_81;
                }
                v513 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_81;
                }
                v513 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v442 = NewGlobalRef(v513);
                v513 = sub_46EF4360ED20(a1, 64607, v442);
                // label LABEL_329:
                v32 = env;
                v397 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
                v397[0] = arg0[1];
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                if (Long.class == 0) {
                    // goto LABEL_81;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_81;
                }
                v403 = Long.valueOf();
                v397[1] = v403;
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                v404 = Long.valueOf();
                v397[2] = v404;
                if (NativeSupport.hasException()) {
                    // goto LABEL_81;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_81;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_81;
                }
                v408 = InternalUtil.invokeSpread();
                v46 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_38;
                }
                v410 = NativeSupport.raw(a1);
                v125 = env;
                if (v410 == 0) {
                    NativeSupport.raw(a1, v188, v408);
                    return false;
                }
                // goto LABEL_422;
                // label LABEL_370:
                v48 = NativeSupport.raw(a1);
                // goto LABEL_371;
                // label LABEL_151:
                v48 = NativeSupport.raw(a1);
                // goto LABEL_371;
                // label LABEL_422:
                v48 = NativeSupport.raw(a1);
                // label LABEL_371:
                v264 = env;
                if ((NativeSupport.raw(a1, v48, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(64608, v513))) != 0) {
                        // goto LABEL_374;
                    }
                    v461 = Object.lookup();
                    return false;
                    v463 = new Class[3];
                    v463[0] = MethodHandles.Lookup.class;
                    v463[1] = String.class;
                    v463[2] = MethodType.class;
                    v470 = MethodType.methodType();
                    return false;
                    v461.findStatic();
                    return false;
                    v475 = new Class[3];
                    v478 = env;
                    NativeSupport.raw(a1, v475, 0, Object.class);
                    v475[1] = Long.TYPE;
                    v475[2] = Long.TYPE;
                    v486 = MethodType.methodType();
                    v488 = new Object[3];
                    v488[0] = v461;
                    v488[1] = "g";
                    v488[2] = v486;
                    v513 = InternalUtil.invokeMethodHandle();
                    v513 = InternalUtil.spreadOf();
                    v299 = NewGlobalRef(v513);
                    // label LABEL_420:
                    v513 = sub_46EF4360ED20(a1, 64608, v299);
                    // goto LABEL_374;
                }
                // label LABEL_390:
                v456 = env;
                // goto LABEL_391;
                // label LABEL_389:
                NativeSupport.raw(a1);
                // goto LABEL_390;
            }
            if (Object.class == 0) {
                // goto LABEL_81;
            }
            if (lookup == 0) {
                // goto LABEL_81;
            }
            v303 = Object.lookup();
            // goto LABEL_81;
            v32 = env;
            if (Class.class == 0) {
                // goto LABEL_370;
            }
            v305 = NativeSupport.raw(a1, 3, Class.class, 0);
            v32 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v305, 0, MethodHandles.Lookup.class);
            v32 = env;
            if (String.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v305, 1, String.class);
            v32 = env;
            if (MethodType.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v305, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_81;
            }
            v311 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (S.class == 0) {
                // goto LABEL_81;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            v118 = env;
            if (self.findStatic == 0) {
                // goto LABEL_151;
            }
            v505 = NativeSupport.raw(a1, aBxes);
            v515 = v303.findStatic();
            // goto LABEL_81;
            v32 = env;
            if (Class.class == 0) {
                // goto LABEL_370;
            }
            v317 = NativeSupport.raw(a1, 4, Class.class, 0, v505, v311);
            v32 = env;
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v317, 0, Object.class);
            v320 = env;
            NativeSupport.raw(a1, v317, 1, Object.class);
            v125 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_422;
            }
            v325 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v317[2] = v325;
            v317[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            v329 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v32 = env;
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            v331 = NativeSupport.raw(a1, 3, Object.class, 0, v317);
            v331[0] = v303;
            v331[1] = "f";
            v331[2] = v329;
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_81;
            }
            v513 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_81;
            }
            v513 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v337 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 64606, v337);
            // goto LABEL_140;
            // label LABEL_81:
            v48 = NativeSupport.exceptionOccurred();
            // goto LABEL_371;
        }
        if (((int)(NativeSupport.raw(64597, v513))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_85;
            }
            if (lookup == 0) {
                // goto LABEL_85;
            }
            v101 = Object.lookup();
            // goto LABEL_85;
            v141 = env;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v142 = NativeSupport.raw(a1, 3, Class.class, 0);
            v141 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v142, 0, MethodHandles.Lookup.class);
            v141 = env;
            if (String.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v142, 1, String.class);
            v141 = env;
            if (MethodType.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v142, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_85;
            }
            v149 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (S.class == 0) {
                // goto LABEL_85;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_85;
            }
            v153 = env;
            if (self.findStatic == 0) {
                // goto LABEL_305;
            }
            v499 = NativeSupport.raw(a1, aBxes);
            v514 = v101.findStatic();
            // goto LABEL_85;
            v141 = env;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v156 = NativeSupport.raw(a1, 2, Class.class, 0, v499, v149);
            if (Long.class == 0) {
                // goto LABEL_85;
            }
            v160 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_311;
            }
            v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v156[0] = v163;
            v156[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_85;
            }
            v166 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v141 = env;
            if (Object.class == 0) {
                // goto LABEL_304;
            }
            v168 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
            v168[0] = v101;
            v168[1] = "\u00cf";
            v168[2] = v166;
            if (InternalUtil.class == 0) {
                // goto LABEL_85;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_85;
            }
            v513 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_85;
            }
            v513 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v174 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 64597, v174);
        }
        v82 = env;
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        v83 = NativeSupport.raw(a1, 2, Object.class, 0, v20);
        if (Long.class == 0) {
            // goto LABEL_169;
        }
        if (Long.class == 0) {
            // goto LABEL_169;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_169;
        }
        v89 = Long.valueOf();
        v83[0] = v89;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v90 = Long.valueOf();
        v83[1] = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_169;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_169;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_169;
        }
        v94 = InternalUtil.invokeSpread();
        v96 = env;
        if (NativeSupport.hasException()) {
            v97 = NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_85;
        }
        if (((int)(NativeSupport.raw(64599, v513))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_85;
            }
            if (lookup == 0) {
                // goto LABEL_85;
            }
            v339 = Object.lookup();
            // goto LABEL_85;
            v141 = env;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v341 = NativeSupport.raw(a1, 3, Class.class, 0);
            v141 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v341, 0, MethodHandles.Lookup.class);
            v141 = env;
            if (String.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v341, 1, String.class);
            v141 = env;
            if (MethodType.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v341, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_85;
            }
            v347 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (S.class == 0) {
                // goto LABEL_85;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_85;
            }
            v153 = env;
            NativeSupport.raw(a1, aBxes);
            v515 = v339.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (Boolean.class == 0) {
                // goto LABEL_85;
            }
            v160 = env;
            v516 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v141 = env;
            v357 = NativeSupport.raw(a1, 4, Class.class, 0);
            v141 = env;
            NativeSupport.raw(a1, v357, 0, Object.class);
            v360 = env;
            NativeSupport.raw(a1, v357, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_85;
            }
            v160 = env;
            v365 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v357[2] = v365;
            v357[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_85;
            }
            v369 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v141 = env;
            v371 = NativeSupport.raw(a1, 3, Object.class, 0, v357, v347);
            v371[0] = v339;
            v371[1] = "f";
            v371[2] = v369;
            if (InternalUtil.class == 0) {
                // goto LABEL_85;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_85;
            }
            v513 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_85;
            }
            v513 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v377 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 64599, v377);
            // goto LABEL_154;
            // goto LABEL_304;
            // goto LABEL_311;
            // label LABEL_304:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_86;
            // label LABEL_311:
            v97 = NativeSupport.raw(a1);
            // label LABEL_86:
            v104 = env;
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                if ((v97 instanceof Pl) == 0) {
                    // goto LABEL_390;
                }
                // goto LABEL_215;
            }
            // label LABEL_173:
            if (((int)(NativeSupport.raw(64601, v513))) != 0) {
                // goto LABEL_174;
            }
            if (Object.class == 0) {
                // goto LABEL_189;
            }
            if (lookup == 0) {
                // goto LABEL_189;
            }
            v228 = Object.lookup();
            // goto LABEL_189;
            v211 = env;
            if (Class.class == 0) {
                // goto LABEL_211;
            }
            v235 = NativeSupport.raw(a1, 3, Class.class, 0);
            v211 = env;
            // label LABEL_211:
            v226 = NativeSupport.raw(a1);
            // goto LABEL_212;
            NativeSupport.raw(a1, v235, 2, v238);
            if (methodType == 0) {
                // goto LABEL_189;
            }
            v242 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            // goto LABEL_189;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_189;
            }
            v244 = env;
            if (self.findStatic == 0) {
                v226 = NativeSupport.raw(a1);
                // goto LABEL_212;
            }
            v501 = NativeSupport.raw(a1, aBxes);
            v228.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            if (Pl.class == 0) {
                v380 = NativeSupport.exceptionOccurred();
                // label LABEL_384:
                v456 = env;
                // label LABEL_391:
                NativeSupport.raw(a1, v380);
                return false;
            }
            v249 = env;
            v250 = NativeSupport.raw(a1, 3, Class.class, 0, v501, v242);
            v249 = env;
            NativeSupport.raw(a1, v250, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_210;
            }
            v255 = env;
            if (Long.TYPE == 0) {
                v262 = NativeSupport.raw(a1);
                // goto LABEL_321;
            }
            v257 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v250[1] = v257;
            v250[2] = Long.TYPE;
            // label LABEL_210:
            // label LABEL_321:
            v229 = env;
            // goto LABEL_191;
            v249 = env;
            v382 = NativeSupport.raw(a1, 3, Object.class, 0, v250);
            v382[0] = v228;
            v382[1] = "g";
            v382[2] = v261;
            v513 = InternalUtil.invokeMethodHandle();
            v513 = InternalUtil.spreadOf();
            v388 = NewGlobalRef(v513);
            v513 = sub_46EF4360ED20(a1, 64601, v388);
            // label LABEL_174:
            v211 = env;
            v212 = NativeSupport.raw(a1, 3, Object.class, 0);
            v212[0] = v262;
            v218 = Long.valueOf();
            v212[1] = v218;
            v219 = Long.valueOf();
            v212[2] = v219;
            v223 = InternalUtil.invokeSpread();
            v225 = env;
            if (NativeSupport.hasException()) {
                v226 = NativeSupport.raw(a1);
                // label LABEL_212:
                v264 = env;
                if (Pl.class == 0) {
                    // goto LABEL_389;
                }
                v233 = NativeSupport.raw(a1, v226, Pl.class);
                // goto LABEL_214;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v223 != 0) {
                    Throw(v223);
                } else {
                    v379 = env;
                    if (NullPointerException.class == 0) {
                        v226 = NativeSupport.raw(a1);
                        // goto LABEL_212;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_189:
            v226 = NativeSupport.exceptionOccurred();
            // goto LABEL_212;
            // goto LABEL_211;
            // goto LABEL_210;
            v262 = NativeSupport.raw(a1);
            // goto LABEL_321;
            // label LABEL_185:
            NativeSupport.raw(a1);
            // goto LABEL_390;
            // label LABEL_305:
            v97 = NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        // label LABEL_154:
        v82 = env;
        v193 = NativeSupport.raw(a1, 4, Object.class, 0, v83);
        v193[0] = arg0[0];
        v193[1] = v94;
        v199 = Long.valueOf();
        v193[2] = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v200 = Long.valueOf();
        v193[3] = v200;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v204 = InternalUtil.invokeSpread();
        v206 = v204.booleanValue();
        if (v206 == 0) {
            return false;
        }
        // goto LABEL_27;
        // goto LABEL_85;
        // goto LABEL_169;
        // label LABEL_85:
        v97 = NativeSupport.exceptionOccurred();
        // goto LABEL_86;
        // label LABEL_169:
        v207 = NativeSupport.exceptionOccurred();
        // goto LABEL_171;
        // label LABEL_170:
        v207 = NativeSupport.raw(a1);
        // label LABEL_171:
        v104 = env;
        if (Pl.class == 0) {
            // goto LABEL_185;
        }
        if ((NativeSupport.raw(a1, v207, Pl.class)) != 0) {
            // goto LABEL_173;
        }
        v229 = env;
        // label LABEL_191:
        v233 = NativeSupport.raw(a1, v207, Pl.class);
        // label LABEL_214:
        if (v233 == 0) {
            // goto LABEL_390;
        }
        // label LABEL_215:
        if (((int)(NativeSupport.raw(64603, v513))) == 0) {
            v266 = Object.lookup();
            return false;
            v268 = new Class[3];
            v268[0] = MethodHandles.Lookup.class;
            v268[1] = String.class;
            v268[2] = MethodType.class;
            v275 = MethodType.methodType();
            return false;
            v266.findStatic();
            return false;
            v280 = new Class[3];
            v283 = env;
            NativeSupport.raw(a1, v280, 0, Object.class);
            v280[1] = Long.TYPE;
            v280[2] = Long.TYPE;
            v291 = MethodType.methodType();
            v293 = new Object[3];
            v293[0] = v266;
            v293[1] = "g";
            v293[2] = v291;
            v513 = InternalUtil.invokeMethodHandle();
            v513 = InternalUtil.spreadOf();
            v299 = NewGlobalRef(v513);
            // goto LABEL_420;
        }
        // label LABEL_374:
        v445 = new Object[3];
        v445[0] = v207;
        v451 = Long.valueOf();
        v445[1] = v451;
        v452 = Long.valueOf();
        v445[2] = v452;
        v380 = InternalUtil.invokeSpread();
        if (v380 != 0) {
            // goto LABEL_384;
        }
        // goto LABEL_385;
    }

    // native EA: 0x46ef40450880  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean I(Object[] arg0) {
            byte v10;
            long v23;
            long v25;
            long v26;
            long v32;
            long v33;
            long v42;
            long v43;
            long v44;
            long v47;
            long v50;
            long v51;
            long v53;
            long v60;
            long v62;
            long v66;
            long v70;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            long v102;
            long v103;
            long v105;
            long v112;
            long v114;
            long v119;
            long v120;
            long v125;
            long v127;
            long v130;
            long v131;
            long v134;
            long v139;
            long v140;
            long v144;
            long v145;
            long v149;
            long v151;
            long v158;
            long v163;
            long v172;
            long v174;
            long v180;
            long v182;
            long v189;
            long v190;
            long v196;
            long v197;
            long v198;
            long v200;
            long v206;
            long v210;
            long v212;
            long v214;
            long v221;
            long v223;
            long v227;
            long v232;
            long v235;
            long v237;
            long v243;
            long v249;
            long v251;
            long v252;
            long v255;
            Object[] v257 = new Object[5];
            long v258;
            long v259;

        if (arg0 == 0) {
            // goto LABEL_135;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_136;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // label LABEL_49:
            // goto LABEL_136;
        }
        if (arg0[2] == 0) {
            // goto LABEL_135;
        }
        if (arg0 == 0) {
            // goto LABEL_135;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof iq) == 0) {
            // label LABEL_50:
            // goto LABEL_49;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof i9) == 0) {
            // goto LABEL_50;
        }
        v23 = S.c ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(64598, v258))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_54;
            }
            if (lookup == 0) {
                // goto LABEL_54;
            }
            v50 = Object.lookup();
            // goto LABEL_54;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_79;
            }
            v53 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_79;
            }
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v25 = env;
            if (String.class == 0) {
                // goto LABEL_79;
            }
            NativeSupport.raw(a1, v53, 1, String.class);
            v25 = env;
            if (MethodType.class == 0) {
                // goto LABEL_79;
            }
            NativeSupport.raw(a1, v53, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_54;
            }
            v60 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            // goto LABEL_54;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_54;
            }
            v62 = env;
            if (self.findStatic == 0) {
                v51 = NativeSupport.raw(a1);
                // goto LABEL_80;
            }
            v251 = NativeSupport.raw(a1, aBxes);
            v259 = v50.findStatic();
            // goto LABEL_54;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_79;
            }
            v66 = NativeSupport.raw(a1, 2, Class.class, 0, v251, v60);
            if (Long.class == 0) {
                // goto LABEL_54;
            }
            v70 = env;
            if (Long.TYPE == 0) {
                v51 = NativeSupport.raw(a1);
                // goto LABEL_80;
            }
            v73 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v66[0] = v73;
            v66[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_54;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            v25 = env;
            if (Object.class == 0) {
                // label LABEL_79:
                v51 = NativeSupport.raw(a1);
                // goto LABEL_80;
            }
            v78 = NativeSupport.raw(a1, 3, Object.class, 0, v66);
            v78[0] = v50;
            v78[1] = "\u00cf";
            v78[2] = v76;
            if (InternalUtil.class == 0) {
                // goto LABEL_54;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_54;
            }
            v258 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_54;
            }
            v258 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_54;
            }
            v84 = NewGlobalRef(v258);
            v258 = sub_46EF4360ED20(a1, 64598, v84);
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_79;
        }
        v26 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_54;
        }
        if (Long.class == 0) {
            // goto LABEL_54;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_54;
        }
        v32 = Long.valueOf();
        v26[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_54;
        }
        v33 = Long.valueOf();
        v26[1] = v33;
        // label LABEL_54:
        v51 = NativeSupport.exceptionOccurred();
        // label LABEL_80:
        v86 = env;
        if (Pl.class == 0) {
            // label LABEL_139:
            NativeSupport.raw(a1);
            // goto LABEL_140;
        }
        if ((NativeSupport.raw(a1, v51, Pl.class)) == 0) {
            // label LABEL_140:
            v145 = env;
            // goto LABEL_141;
        }
        // goto LABEL_82;
        if (*(arg0 + 1) != 0x73C2FCDA42727176) {
            return false;
        }
        if (Object.class == 0) {
            // goto LABEL_43;
        }
        // goto LABEL_43;
        if (Long.class == 0) {
            // goto LABEL_43;
        }
        if (Long.class == 0) {
            // goto LABEL_43;
        }
        v42 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_232;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v43 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v23 ^ 0x1B6D4AD9AB57[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (arg0[0] == 0) {
            v210 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_233:
                v44 = NativeSupport.raw(a1);
                // goto LABEL_44;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_43;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (VH.class == 0) {
            // goto LABEL_43;
        }
        if (VH.class == 0) {
            // goto LABEL_43;
        }
        v42 = env;
        if (VH.L == 0) {
            // goto LABEL_232;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (((int)(NativeSupport.raw(64600, v258))) != 0) {
            // goto LABEL_185;
        }
        // label LABEL_43:
        v44 = NativeSupport.exceptionOccurred();
        // goto LABEL_44;
        v42 = env;
        if (Class.class == 0) {
            // goto LABEL_232;
        }
        v214 = NativeSupport.raw(a1, 3, Class.class, 0);
        v42 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_232;
        }
        NativeSupport.raw(a1, v214, 0, MethodHandles.Lookup.class);
        v42 = env;
        if (String.class == 0) {
            // goto LABEL_232;
        }
        NativeSupport.raw(a1, v214, 1, String.class);
        v42 = env;
        if (MethodType.class == 0) {
            // goto LABEL_232;
        }
        NativeSupport.raw(a1, v214, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_43;
        }
        v221 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        // goto LABEL_43;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_43;
        }
        v223 = env;
        if (self.findStatic == 0) {
            v44 = NativeSupport.raw(a1);
            // label LABEL_44:
            v47 = env;
            if ((NativeSupport.raw(a1, v44, Pl.class)) == 0) {
                if ((v44 instanceof Pl) == 0) {
                    // goto LABEL_140;
                }
                // goto LABEL_122;
            }
            // goto LABEL_82;
            // label LABEL_239:
            NativeSupport.raw(a1);
            // goto LABEL_240;
        }
        v255 = NativeSupport.raw(a1, aBxes);
        v259 = v212.findStatic();
        // goto LABEL_43;
        v42 = env;
        if (Class.class == 0) {
            // label LABEL_232:
            v44 = NativeSupport.raw(a1);
            // goto LABEL_44;
        }
        v227 = NativeSupport.raw(a1, 2, Class.class, 0, v255, v221);
        if (Long.class == 0) {
            // goto LABEL_43;
        }
        v210 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_233;
        }
        v232 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v227[0] = v232;
        v227[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_43;
        }
        v235 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v42 = env;
        if (Object.class == 0) {
            // goto LABEL_232;
        }
        v237 = NativeSupport.raw(a1, 3, Object.class, 0, v227);
        v237[0] = v212;
        v237[1] = "\u00cf";
        v237[2] = v235;
        if (InternalUtil.class == 0) {
            // goto LABEL_43;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_43;
        }
        v258 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_191;
        }
        v258 = InternalUtil.spreadOf();
        v243 = NewGlobalRef(v258);
        v258 = sub_46EF4360ED20(a1, 64600, v243);
        // label LABEL_185:
        v189 = env;
        if (Object.class == 0) {
            v198 = NativeSupport.raw(a1);
            // goto LABEL_235;
        }
        v190 = NativeSupport.raw(a1, 2, Object.class, 0);
        v196 = Long.valueOf();
        v190[0] = v196;
        v197 = Long.valueOf();
        v190[1] = v197;
        v249 = InternalUtil.invokeSpread();
        NativeSupport.raw(a1, VH.class, VH.L, stack) == v249;
        return false;
        // label LABEL_191:
        v198 = NativeSupport.exceptionOccurred();
        // label LABEL_235:
        v47 = env;
        if (Pl.class == 0) {
            // goto LABEL_239;
        }
        if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
            if ((v198 instanceof Pl) == 0) {
                // goto LABEL_140;
            }
            // goto LABEL_122;
        }
        // label LABEL_82:
        if (((int)(NativeSupport.raw(64602, v258))) != 0) {
            // goto LABEL_83;
        }
        if (Object.class == 0) {
            // goto LABEL_99;
        }
        if (lookup == 0) {
            // goto LABEL_99;
        }
        v102 = Object.lookup();
        // goto LABEL_99;
        v88 = env;
        if (Class.class == 0) {
            // goto LABEL_119;
        }
        v105 = NativeSupport.raw(a1, 3, Class.class, 0);
        v88 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
        v88 = env;
        if (String.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v105, 1, String.class);
        v88 = env;
        if (MethodType.class == 0) {
            // goto LABEL_119;
        }
        NativeSupport.raw(a1, v105, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_99;
        }
        v112 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        // goto LABEL_99;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_99;
        }
        v114 = env;
        if (self.findStatic == 0) {
            v103 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        v252 = NativeSupport.raw(a1, aBxes);
        v102.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // label LABEL_240:
            // goto LABEL_140;
        }
        v119 = env;
        if (Class.class == 0) {
            // goto LABEL_199;
        }
        v120 = NativeSupport.raw(a1, 3, Class.class, 0, v252, v112);
        v119 = env;
        if (Object.class == 0) {
            // goto LABEL_199;
        }
        NativeSupport.raw(a1, v120, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        v125 = env;
        if (Long.TYPE == 0) {
            v131 = NativeSupport.raw(a1);
            // goto LABEL_200;
        }
        v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v120[1] = v127;
        v120[2] = Long.TYPE;
        // label LABEL_118:
        // label LABEL_200:
        if ((v131 instanceof Pl) == 0) {
            v145 = env;
            // goto LABEL_141;
        }
        // goto LABEL_123;
        v119 = env;
        if (Object.class == 0) {
            // label LABEL_199:
            v131 = NativeSupport.raw(a1);
            // goto LABEL_200;
        }
        v200 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
        v200[0] = v102;
        v200[1] = "g";
        v200[2] = v130;
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_118;
        }
        v258 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_118;
        }
        v258 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v206 = NewGlobalRef(v258);
        v258 = sub_46EF4360ED20(a1, 64602, v206);
        // label LABEL_83:
        v88 = env;
        if (Object.class == 0) {
            // label LABEL_119:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_120;
        }
        v89 = NativeSupport.raw(a1, 3, Object.class, 0);
        v89[0] = v131;
        if (Long.class == 0) {
            // goto LABEL_99;
        }
        if (Long.class == 0) {
            // goto LABEL_99;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_99;
        }
        v95 = Long.valueOf();
        v89[1] = v95;
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        v96 = Long.valueOf();
        v89[2] = v96;
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_99;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_99;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_99;
        }
        v100 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_99;
        }
        if (v100 != 0) {
            Throw();
            // label LABEL_99:
            v103 = NativeSupport.exceptionOccurred();
            // goto LABEL_120;
        }
        v182 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_99;
        v103 = NativeSupport.raw(a1);
        // label LABEL_120:
        v86 = env;
        if (Pl.class == 0) {
            // goto LABEL_139;
        }
        if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
            // goto LABEL_140;
        }
        // label LABEL_122:
        // label LABEL_123:
        if (((int)(NativeSupport.raw(64605, v258))) == 0) {
            v149 = Object.lookup();
            return false;
            v151 = new Class[3];
            v151[0] = MethodHandles.Lookup.class;
            v151[1] = String.class;
            v151[2] = MethodType.class;
            v158 = MethodType.methodType();
            return false;
            v149.findStatic();
            return false;
            v163 = new Class[3];
            v163[0] = Object.class;
            v163[1] = Long.TYPE;
            v163[2] = Long.TYPE;
            v172 = MethodType.methodType();
            v174 = new Object[3];
            v174[0] = v149;
            v174[1] = "g";
            v174[2] = v172;
            v258 = InternalUtil.invokeMethodHandle();
            v258 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v258);
            v258 = sub_46EF4360ED20(a1, 64605, v180);
        }
        v134 = new Object[3];
        v134[0] = v103;
        v139 = Long.valueOf();
        v134[1] = v139;
        v140 = Long.valueOf();
        v134[2] = v140;
        v144 = InternalUtil.invokeSpread();
        if (v144 != 0) {
            v145 = env;
            // label LABEL_141:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_135;
    }

    // native EA: 0x46ef40453470  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean P(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x168, ExceptionClear x14, ExceptionOccurred x38, GetArrayLength x5, GetObjectArrayElement x5, GetStaticLongField x1, GetStaticObjectField x36, IsInstanceOf x15, IsSameObject x1, NewGlobalRef x17, NewObjectArray x67, NewStringUTF x34, SetObjectArrayElement x201, Throw x3, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef4045d050  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean x(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x4, CallStaticObjectMethodA x5, ExceptionCheck x239, ExceptionClear x42, ExceptionOccurred x104, GetArrayLength x7, GetObjectArrayElement x6, GetStaticLongField x1, GetStaticObjectField x47, IsInstanceOf x51, IsSameObject x2, NewGlobalRef x22, NewObjectArray x90, NewStringUTF x44, PopLocalFrame x2, SetObjectArrayElement x280, Throw x14, ThrowNew x16
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef4046cba0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean b(Object[] arg0) {
            byte v14;
            long v24;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v43;
            long v45;
            long v46;
            long v48;
            long v50;
            long v52;
            long v55;
            long v61;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v82;
            long v84;
            long v86;
            long v91;
            long v92;
            long v96;
            long v98;
            long v100;
            long v107;
            long v112;
            long v121;
            long v123;
            long v129;
            long v136;
            long v141;
            long v142;
            long v146;
            long v150;
            int v152;
            int v153;
            int v162;
            int v163;
            long v165;
            long v167;
            long v173;
            long v182;
            long v192;
            long v194;
            long v200;
            long v202;
            long v207;
            long v208;
            long v223;
            int v227;
            long v230;
            long v232;
            long v233;
            long v240;
            long v242;
            long v249;
            long v250;
            long v256;
            long v259;
            long v261;
            long v267;
            long v269;
            long v275;
            long v276;
            long v280;
            int v282;
            long v297;
            long v299;
            long v305;
            long v310;
            long v319;
            long v321;
            long v327;
            long v332;
            long v335;
            long v337;
            long v338;
            long v341;
            long v345;
            long v347;
            long v353;
            long v354;
            long v359;
            long v361;
            long v364;
            long v366;
            long v372;
            long v373;
            long v377;
            long v379;
            long v386;
            long v391;
            long v400;
            long v402;
            long v408;
            long v410;
            long v416;
            long v417;
            long v421;
            long v423;
            long v429;
            long v435;
            long v436;
            long v437;
            long v438;
            long v439;
            long v441;

        v437.m512i_i64[0] = arg0;
        v437.m512i_i32[2] = 4;
        if (arg0 == 0) {
            // goto LABEL_298;
        }
        if (arg0.length <= 4) {
            // label LABEL_3:
            // goto LABEL_301;
        }
        v437.m512i_i64[0] = arg0[4];
        if (wX.class == 0) {
            // goto LABEL_303;
        }
        if ((arg0[4] instanceof wX) == 0) {
            // goto LABEL_299;
        }
        v437.m512i_i64[0] = arg0;
        v437.m512i_i32[2] = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v437.m512i_i64[0] = arg0[0];
        if (il.class == 0) {
            // goto LABEL_303;
        }
        if ((arg0[0] instanceof il) == 0) {
            // goto LABEL_299;
        }
        v437.m512i_i64[0] = arg0;
        v437.m512i_i32[2] = 5;
        if (arg0.length <= 5) {
            // goto LABEL_3;
        }
        v437.m512i_i64[0] = arg0[5];
        if (Integer.class == 0) {
            // goto LABEL_303;
        }
        v14 = arg0[5] instanceof Integer;
        if (v14 == 0) {
            // label LABEL_300:
            // label LABEL_301:
            // goto LABEL_303;
        }
        if (Integer.class == 0) {
            // goto LABEL_303;
        }
        if (self.intValue == 0) {
            // goto LABEL_303;
        }
        if (v437.m512i_i64[0] == 0) {
            // goto LABEL_298;
        }
        v437.m512i_i32[0] = v437.m512i_i64[0].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v437.m512i_i64[0] = arg0;
        v437.m512i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_298;
        }
        if ((v437.m512i_i32[2] >= arg0.length) || (v437.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v437.m512i_i64[0] = arg0[length];
        if ((v437.m512i_i64[0] instanceof Integer) == 0) {
            // goto LABEL_299;
        }
        if (v437.m512i_i64[0] == 0) {
            // goto LABEL_298;
        }
        v437.m512i_i32[0] = v437.m512i_i64[0].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v437.m512i_i64[0] = arg0;
        v437.m512i_i32[2] = 2;
        if (arg0 == 0) {
            // goto LABEL_298;
        }
        if ((v437.m512i_i32[2] >= arg0.length) || (v437.m512i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v437.m512i_i64[0] = arg0[length];
        if ((v437.m512i_i64[0] instanceof Integer) == 0) {
            // label LABEL_299:
            // goto LABEL_300;
        }
        if (v437.m512i_i64[0] == 0) {
            // goto LABEL_298;
        }
        v437.m512i_i32[0] = v437.m512i_i64[0].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v24 = (((long)v437.m512i_i32[0]) << 48) | (((long)v437.m512i_u32[0]) << 16);
        v437.m512i_i32[2] = 48;
        v437.m512i_i64[0] = v437.m512i_u16[0];
        v436 = v437.m512i_u16[0] | v24;
        if (S.class == 0) {
            // goto LABEL_303;
        }
        if (S.c == 0) {
            // goto LABEL_303;
        }
        v437.m512i_i64[0] = S.c;
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v28 = v436 ^ v437.m512i_i64[0];
        v437.m512i_i64[1] = 0x2241EFA64A96;
        v437.m512i_i64[0] = v28;
        if (((int)(NativeSupport.raw(64639, v435))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            if (lookup == 0) {
                // goto LABEL_303;
            }
            v50 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            // goto LABEL_303;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v52 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_303;
            }
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_303;
            }
            v52[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_303;
            }
            v52[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_303;
            }
            v61 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_303;
            }
            if (self.findStatic == 0) {
                // goto LABEL_303;
            }
            v439 = v50.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            // goto LABEL_303;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v64 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_303;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_303;
            }
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_303;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "g";
            v75[2] = v73;
            if (InternalUtil.class == 0) {
                // goto LABEL_303;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_303;
            }
            v435 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_303;
            }
            v435 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            v81 = NewGlobalRef(v435);
            v435 = sub_46EF4360ED20(a1, 64639, v81);
        }
        if (Object.class == 0) {
            // goto LABEL_303;
        }
        v30 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_303;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_303;
        }
        v35 = Long.valueOf();
        v30[0] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v36 = Long.valueOf();
        v30[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_303;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_303;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_303;
        }
        v437.m512i_i64[0] = arg0[4];
        v82 = NativeSupport.exceptionOccurred();
        // goto LABEL_76;
        v45 = env;
        if (InternalUtil.L == 0) {
            v82 = NativeSupport.raw(a1);
            // label LABEL_76:
            v84 = env;
            if (Pl.class == 0) {
                // label LABEL_441:
                NativeSupport.raw(a1);
                // goto LABEL_124;
            }
            if ((NativeSupport.raw(a1, v82, Pl.class)) != 0) {
                // goto LABEL_78;
            }
            // goto LABEL_124;
        }
        v436 = NativeSupport.raw(a1, v43, InternalUtil.L, arg0[0]);
        if (NativeSupport.hasException()) {
            v46 = NativeSupport.exceptionOccurred();
            v48 = env;
            if ((NativeSupport.raw(a1, v46, Pl.class)) == 0) {
                // goto LABEL_124;
            }
            // label LABEL_78:
            v437.m512i_i64[0] = 0x49D9938170ACE7EE;
            v437.m512i_i64[1] = v28;
            if (((int)(NativeSupport.raw(64645, v435))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_303;
                }
                if (lookup == 0) {
                    // goto LABEL_303;
                }
                v98 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                // goto LABEL_303;
                if (Class.class == 0) {
                    // goto LABEL_303;
                }
                v100 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_303;
                }
                v100[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_303;
                }
                v100[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_303;
                }
                v100[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_303;
                }
                v107 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                // goto LABEL_303;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_303;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_303;
                }
                v98.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                // goto LABEL_303;
                if (Class.class == 0) {
                    // goto LABEL_303;
                }
                v112 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_303;
                }
                v112[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_303;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_303;
                }
                v112[1] = Long.TYPE;
                v112[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_303;
                }
                v121 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (Object.class == 0) {
                    // goto LABEL_303;
                }
                v123 = new Object[3];
                v123[0] = v98;
                v123[1] = "g";
                v123[2] = v121;
                if (InternalUtil.class == 0) {
                    // goto LABEL_303;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_303;
                }
                v435 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_303;
                }
                v435 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v129 = NewGlobalRef(v435);
                // label LABEL_417:
                v435 = sub_46EF4360ED20(a1, 64645, v129);
            }
            // label LABEL_79:
            v86 = new Object[3];
            v86[0] = v46;
            v91 = Long.valueOf();
            v86[1] = v91;
            v92 = Long.valueOf();
            v86[2] = v92;
            v96 = InternalUtil.invokeSpread();
            if (v96 != 0) {
                Throw();
                // goto LABEL_303;
            }
            // goto LABEL_298;
            // label LABEL_303:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return false;
            NativeSupport.raw(a1);
            // label LABEL_124:
            Throw(v46);
            // goto LABEL_303;
        }
        v437.m512i_i64[0] = v40;
        if (v40 == 0) {
            if (((int)v96) == 0) {
                // label LABEL_306:
                v436 = 0;
                // goto LABEL_120;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_303;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
            }
            if (S.class == 0) {
                // goto LABEL_303;
            }
            if (self.q == 0) {
                // goto LABEL_303;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            v437.m512i_i64[0] = arg0[0];
            v437.m512i_i64[1] = arg0[4];
            v437.m512i_i64[2] = self;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_303;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
            }
            if (self.B == 0) {
                // goto LABEL_303;
            }
            v437.m512i_i64[2] = v437.m512i_i64[2].B;
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (ST.class == 0) {
                // goto LABEL_303;
            }
            if (self.a == 0) {
                // goto LABEL_303;
            }
            if (v437.m512i_i64[2] != 0) {
                v437.m512i_i64[2] = v437.m512i_i64[2].a();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v437.m512i_i64[3] = arg0[4];
                v437.m512i_i64[4] = 0x49C43E161761317F;
                v437.m512i_i64[5] = v28;
                if (((int)(NativeSupport.raw(64647, v435))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_303;
                    }
                    if (lookup == 0) {
                        // goto LABEL_303;
                    }
                    v297 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    // goto LABEL_303;
                    if (Class.class == 0) {
                        // goto LABEL_303;
                    }
                    v299 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_303;
                    }
                    v299[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_303;
                    }
                    v299[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_303;
                    }
                    v299[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_303;
                    }
                    v305 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    // goto LABEL_303;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_303;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_303;
                    }
                    v439 = v297.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    // goto LABEL_303;
                    if (Class.class == 0) {
                        // goto LABEL_303;
                    }
                    v310 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_303;
                    }
                    v310[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_303;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_303;
                    }
                    v310[1] = Long.TYPE;
                    v310[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_303;
                    }
                    v319 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_303;
                    }
                    v321 = new Object[3];
                    v321[0] = v297;
                    v321[1] = "g";
                    v321[2] = v319;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_303;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_303;
                    }
                    v435 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_303;
                    }
                    v435 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    v327 = NewGlobalRef(v435);
                    v435 = sub_46EF4360ED20(a1, 64647, v327);
                }
                if (Object.class == 0) {
                    // goto LABEL_303;
                }
                v136 = new Object[3];
                v136[0] = v437.m512i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_303;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_303;
                }
                v141 = Long.valueOf();
                v136[1] = v141;
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v142 = Long.valueOf();
                v136[2] = v142;
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_303;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_303;
                }
                v146 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v437.m512i_i64[3] = v146;
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v437.m512i_i64[4] = v28 ^ 0x2241EFA64A96;
                *(v437.m512i_u64[4]) = *(v437.m512i_u64[3]);
                v437.m512i_i64[3] = v437.m512i_i64[5];
                v437.m512i_i64[5] = self;
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_303;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                }
                if (S.class == 0) {
                    // goto LABEL_303;
                }
                if (self.r == 0) {
                    // goto LABEL_303;
                }
                v150 = env;
                v437.m512i_i64[5] = NativeSupport.raw(a1, v437.m512i_i64[5]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
                v437.m512i_i32[12] = 6;
                if (Object.class == 0) {
                    // goto LABEL_303;
                }
                v437.m512i_i64[6] = new Object[v437.m512i_u32[12]];
                if (v437.m512i_i64[6] == 0) {
                    // goto LABEL_303;
                }
                *(v437.m512i_u64[6]) = *(v437.m512i_u64[5]);
                v152 = *(v437.m512i_u64[6]);
                v437.m512i_i64[5] = v437.m512i_i64[7];
                v437.m512i_i64[6] = v437.m512i_i64[7];
                v438 = 5;
                v437.m512i_i64[7] = v438;
                if (v437.m512i_i64[5] != 0) {
                    *((v152) + 1)[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_303;
                    }
                    *(v437.m512i_u64[5]) = *(v437.m512i_u64[4]);
                    v153 = *(v437.m512i_u64[5]);
                    v437.m512i_i64[4] = v437.m512i_i64[6];
                    v437.m512i_i64[5] = v437.m512i_i64[6];
                    v437.m512i_i32[14] = 4;
                    v437.m512i_i64[6] = v437.m512i_i64[7];
                    v437.m512i_i64[7] = v153;
                    if (v437.m512i_i64[4] != 0) {
                        *((v153) + 1)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        *(v437.m512i_u64[4]) = *(v437.m512i_u64[3]);
                        v437.m512i_i64[3] = v437.m512i_i64[5];
                        *(v437.m512i_u64[5]) = *(v437.m512i_u64[4]);
                        v437.m512i_i64[4] = v437.m512i_i64[6];
                        if (Long.class == 0) {
                            // goto LABEL_303;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_303;
                        }
                        v437.m512i_i64[5] = Long.valueOf(v437.m512i_u64[5]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        v437.m512i_i32[12] = 3;
                        v437.m512i_i64[5] = v437.m512i_i64[6];
                        v437.m512i_i64[6] = v437.m512i_i64[5];
                        v437.m512i_i64[4][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        *(v437.m512i_u64[3]) = *(v437.m512i_u64[2]);
                        v437.m512i_i64[2] = v437.m512i_i64[4];
                        *(v437.m512i_u64[4]) = *(v437.m512i_u64[3]);
                        v437.m512i_i64[3] = v437.m512i_i64[5];
                        if (Double.class == 0) {
                            // goto LABEL_303;
                        }
                        if (Double.valueOf == 0) {
                            // goto LABEL_303;
                        }
                        v437.m512i_i64[4] = Double.valueOf(v437.m512i_u64[4]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        v437.m512i_i32[10] = 2;
                        v437.m512i_i64[4] = v437.m512i_i64[5];
                        v437.m512i_i64[5] = v437.m512i_i64[4];
                        v437.m512i_i64[3][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_303;
                        }
                        *(v437.m512i_u64[2]) = *(v437.m512i_u64[1]);
                        v162 = *(v437.m512i_u64[2]);
                        v437.m512i_i64[1] = v437.m512i_i64[3];
                        v437.m512i_i64[2] = v437.m512i_i64[3];
                        v437.m512i_i32[8] = 1;
                        v437.m512i_i64[3] = v437.m512i_i64[4];
                        v437.m512i_i64[4] = v162;
                        if (v437.m512i_i64[1] != 0) {
                            *((v162) + 1)[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_303;
                            }
                            *(v437.m512i_u64[1]) = *v437.m512i_i8;
                            v163 = *(v437.m512i_u64[1]);
                            v437.m512i_i64[0] = v437.m512i_i64[2];
                            v437.m512i_i64[1] = v437.m512i_i64[2];
                            v437.m512i_i32[6] = 0;
                            v437.m512i_i64[2] = v437.m512i_i64[3];
                            v437.m512i_i64[3] = v163;
                            if (v437.m512i_i64[0] != 0) {
                                *((v163) + 1)[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_303;
                                }
                                v437.m512i_i64[1] = 0x49C4FDF76DDC7528;
                                v437.m512i_i64[2] = v28;
                                if (((int)(NativeSupport.raw(64649, v435))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_303;
                                    }
                                    v165 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_303;
                                    }
                                    // goto LABEL_303;
                                    if (Class.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    v167 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    v167[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    v167[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    v167[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_303;
                                    }
                                    v173 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_303;
                                    }
                                    // goto LABEL_303;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_303;
                                    }
                                    v441 = v165.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_303;
                                    }
                                    if (Void.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    if (Void.TYPE == 0) {
                                        // goto LABEL_303;
                                    }
                                    if (Class.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    v182 = new Class[4];
                                    if (Object.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    v182[0] = Object.class;
                                    v182[1] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_303;
                                    }
                                    v182[2] = Long.TYPE;
                                    v182[3] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    v192 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_303;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    v194 = new Object[3];
                                    v194[0] = v165;
                                    v194[1] = "f";
                                    v194[2] = v192;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_303;
                                    }
                                    v435 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_303;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_303;
                                    }
                                    v435 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_303;
                                    }
                                    v200 = NewGlobalRef(v435);
                                    v435 = sub_46EF4360ED20(a1, 64649, v200);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_303;
                                }
                                v202 = new Object[4];
                                v202[0] = self.q;
                                v202[1] = v437.m512i_i64[0];
                                if (Long.class == 0) {
                                    // goto LABEL_303;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_303;
                                }
                                v207 = Long.valueOf();
                                v202[2] = v207;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_303;
                                }
                                v208 = Long.valueOf();
                                v202[3] = v208;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_303;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_303;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_303;
                                }
                                InternalUtil.invokeSpread();
                                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                                    // goto LABEL_303;
                                }
                                if (self == 0) {
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_303;
                                    }
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_303;
                                }
                                if (List.class == 0) {
                                    // goto LABEL_303;
                                }
                                if (self.iterator == 0) {
                                    // goto LABEL_303;
                                }
                                if (self.r != 0) {
                                    v436 = self.r.iterator();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_303;
                                    }
                                    if (Iterator.class == 0) {
                                        // goto LABEL_303;
                                    }
                                    while (1) {
                                        if (self.hasNext == 0) {
                                            // goto LABEL_303;
                                        }
                                        if (v436 == 0) {
                                            // goto LABEL_298;
                                        }
                                        v436 = (int)(v436.hasNext());
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_303;
                                        }
                                        if (((int)v436) == 0) {
                                            // goto LABEL_306;
                                        }
                                        if (self.next == 0) {
                                            // goto LABEL_303;
                                        }
                                        if (v436 == 0) {
                                            // goto LABEL_298;
                                        }
                                        v436 = v436.next();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_303;
                                        }
                                        if (mz.class == 0) {
                                            // goto LABEL_303;
                                        }
                                        if ((v436 instanceof mz) == 0) {
                                            // goto LABEL_299;
                                        }
                                        if (self == 0) {
                                            v223 = env;
                                            if (NullPointerException.class == 0) {
                                                // goto LABEL_350;
                                            }
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_346;
                                            }
                                        }
                                        if (S.class == 0) {
                                            // goto LABEL_346;
                                        }
                                        if (self.H == 0) {
                                            // goto LABEL_346;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_346;
                                        }
                                        v437.m512i_i64[0] = arg0;
                                        v437.m512i_i32[2] = 3;
                                        if (arg0 == 0) {
                                            // goto LABEL_344;
                                        }
                                        if ((v437.m512i_i32[2] >= arg0.length) || (v437.m512i_i32[2] < 0)) {
                                            // label LABEL_342:
                                            // goto LABEL_344;
                                        }
                                        v437.m512i_i64[0] = arg0[length];
                                        if (CEs.class == 0) {
                                            // goto LABEL_346;
                                        }
                                        if ((v437.m512i_i64[0] instanceof CEs) == 0) {
                                            break;
                                        }
                                        v437.m512i_i64[1] = v436;
                                        v437.m512i_i64[2] = arg0[4];
                                        v437.m512i_i64[3] = arg0;
                                        v437.m512i_i32[8] = 6;
                                        v227 = jni_558(a1);
                                        if ((v437.m512i_i32[8] >= v227) || (v437.m512i_i32[8] < 0)) {
                                            // goto LABEL_342;
                                        }
                                        v437.m512i_i64[3] = arg0[length];
                                        if (i9.class == 0) {
                                            // goto LABEL_346;
                                        }
                                        if ((v437.m512i_i64[3] instanceof i9) == 0) {
                                            break;
                                        }
                                        v437.m512i_i64[4] = 0x49DC64FB4B56A151;
                                        v437.m512i_i64[5] = v28;
                                        if (((int)(NativeSupport.raw(64651, v435))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_346;
                                            }
                                            v230 = Object.lookup();
                                            // goto LABEL_346;
                                            v232 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_348;
                                            }
                                            v233 = NativeSupport.raw(a1, 3, Class.class, 0);
                                            v232 = env;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_348;
                                            }
                                            NativeSupport.raw(a1, v233, 0, MethodHandles.Lookup.class);
                                            v232 = env;
                                            if (String.class == 0) {
                                                // goto LABEL_348;
                                            }
                                            NativeSupport.raw(a1, v233, 1, String.class);
                                            v232 = env;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_348;
                                            }
                                            NativeSupport.raw(a1, v233, 2, MethodType.class);
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_346;
                                            }
                                            v240 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_346;
                                            }
                                            // goto LABEL_346;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            v242 = env;
                                            if (self.findStatic == 0) {
                                                v332 = NativeSupport.raw(a1);
                                                // goto LABEL_351;
                                            }
                                            NativeSupport.raw(a1, aBxes);
                                            v230.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_346;
                                            }
                                            if (Boolean.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            v223 = env;
                                            if (Boolean.TYPE == 0) {
                                                // goto LABEL_350;
                                            }
                                            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                            v232 = env;
                                            // label LABEL_348:
                                            v332 = NativeSupport.raw(a1);
                                            // goto LABEL_351;
                                            NativeSupport.raw(a1, v249, 0, v250);
                                            v249[1] = v250;
                                            v249[2] = v250;
                                            v249[3] = v250;
                                            v249[4] = v250;
                                            if (Long.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            v223 = env;
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_350;
                                            }
                                            v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v249[5] = v256;
                                            v249[6] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            v259 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_346;
                                            }
                                            v232 = env;
                                            if (Object.class == 0) {
                                                // goto LABEL_348;
                                            }
                                            v261 = NativeSupport.raw(a1, 3, Object.class, 0, v249, v240);
                                            v261[0] = v230;
                                            v261[1] = "f";
                                            v261[2] = v259;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_346;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_346;
                                            }
                                            v435 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_346;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_346;
                                            }
                                            v435 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_346;
                                            }
                                            v267 = NewGlobalRef(v435);
                                            v435 = sub_46EF4360ED20(a1, 64651, v267);
                                        }
                                        v232 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_348;
                                        }
                                        v269 = NativeSupport.raw(a1, 7, Object.class, 0);
                                        v269[0] = self.H;
                                        v269[1] = v437.m512i_i64[0];
                                        v269[2] = v437.m512i_i64[1];
                                        v269[3] = v437.m512i_i64[2];
                                        v269[4] = v437.m512i_i64[3];
                                        if (Long.class == 0) {
                                            // goto LABEL_346;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_346;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_346;
                                        }
                                        v275 = Long.valueOf();
                                        v269[5] = v275;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_346;
                                        }
                                        v276 = Long.valueOf();
                                        v269[6] = v276;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_346;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_346;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_346;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_346;
                                        }
                                        v280 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_346;
                                        }
                                        if (Boolean.class == 0) {
                                            // goto LABEL_346;
                                        }
                                        if (self.booleanValue == 0) {
                                            // goto LABEL_346;
                                        }
                                        v436 = (int)(v280.booleanValue());
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_346;
                                        }
                                        v437.m512i_i64[0] = 0;
                                        v437.m512i_i32[2] = v437.m512i_i32[0];
                                        if (v437.m512i_i32[0] < 0) {
                                            if (0 != 0) {
                                                // goto LABEL_120;
                                            }
                                        } else {
                                            if (0 != 0) {
                                                // goto LABEL_120;
                                            }
                                            v437.m512i_i64[0] = 0;
                                        }
                                        if (((int)v436) != 0) {
                                            v436 = 1;
                                            // goto LABEL_120;
                                        }
                                        if (0 >= 0xFF) {
                                        } else {
                                            v282 = 0 + 1;
                                        }
                                        if (Iterator.class == 0) {
                                            // goto LABEL_303;
                                        }
                                    }
                                    // label LABEL_344:
                                    v223 = env;
                                    if (ClassCastException.class != 0) {
                                        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                                        // label LABEL_346:
                                        v332 = NativeSupport.exceptionOccurred();
                                    } else {
                                        // label LABEL_350:
                                        v332 = NativeSupport.raw(a1);
                                    }
                                    // label LABEL_351:
                                    v84 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_441;
                                    }
                                    if ((NativeSupport.raw(a1, v332, Pl.class)) == 0) {
                                        // goto LABEL_124;
                                    }
                                    v437.m512i_i64[0] = 0x49D9938170ACE7EE;
                                    v437.m512i_i64[1] = v28;
                                    if (((int)(NativeSupport.raw(64652, v435))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_436;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_436;
                                        }
                                        v335 = Object.lookup();
                                        // goto LABEL_436;
                                        v337 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_433;
                                        }
                                        v338 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v337 = env;
                                        // label LABEL_433:
                                        v373 = NativeSupport.raw(a1);
                                        // goto LABEL_438;
                                        NativeSupport.raw(a1, v338, 2, v341);
                                        if (methodType == 0) {
                                            // goto LABEL_436;
                                        }
                                        v345 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_436;
                                        }
                                        // goto LABEL_436;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_436;
                                        }
                                        v347 = env;
                                        if (self.findStatic == 0) {
                                            v373 = NativeSupport.raw(a1);
                                            // label LABEL_438:
                                            v84 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_441;
                                            }
                                            if ((NativeSupport.raw(a1, v373, Pl.class)) == 0) {
                                                // goto LABEL_124;
                                            }
                                            // label LABEL_388:
                                            v437.m512i_i64[0] = 0x49D9938170ACE7EE;
                                            v437.m512i_i64[1] = v28;
                                            if (((int)(NativeSupport.raw(64658, v435))) != 0) {
                                                // goto LABEL_79;
                                            }
                                            v377 = Object.lookup();
                                            v379 = new Class[3];
                                            v379[0] = MethodHandles.Lookup.class;
                                            v379[1] = String.class;
                                            v379[2] = MethodType.class;
                                            v386 = MethodType.methodType();
                                            v377.findStatic();
                                            v391 = new Class[3];
                                            v391[0] = Object.class;
                                            v391[1] = Long.TYPE;
                                            v391[2] = Long.TYPE;
                                            v400 = MethodType.methodType();
                                            v402 = new Object[3];
                                            v402[0] = v377;
                                            v402[1] = "g";
                                            v402[2] = v400;
                                            v435 = InternalUtil.invokeMethodHandle();
                                            v435 = InternalUtil.spreadOf();
                                            v129 = NewGlobalRef(v435);
                                            // goto LABEL_417;
                                            // goto LABEL_303;
                                        }
                                        v429 = NativeSupport.raw(a1, aBxes);
                                        v335.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // label LABEL_436:
                                            v373 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_438;
                                        }
                                        if (Pl.class == 0) {
                                            v46 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_124;
                                        }
                                        v353 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_382;
                                        }
                                        v354 = NativeSupport.raw(a1, 3, Class.class, 0, v429, v345, InternalUtil.class);
                                        v353 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_382;
                                        }
                                        NativeSupport.raw(a1, v354, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_381;
                                        }
                                        v359 = env;
                                        if (Long.TYPE == 0) {
                                            v372 = NativeSupport.raw(a1);
                                            // goto LABEL_386;
                                        }
                                        v361 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v354[1] = v361;
                                        v354[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_381;
                                        }
                                        v364 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_381;
                                        }
                                        v353 = env;
                                        if (Object.class == 0) {
                                            // label LABEL_382:
                                            v372 = NativeSupport.raw(a1);
                                            // goto LABEL_386;
                                        }
                                        v366 = NativeSupport.raw(a1, 3, Object.class, 0, v354);
                                        v366[0] = v335;
                                        v366[1] = "g";
                                        v366[2] = v364;
                                        // label LABEL_381:
                                        v372 = NativeSupport.exceptionOccurred();
                                        // label LABEL_386:
                                        if ((v372 instanceof Pl) == 0) {
                                            Throw(v372);
                                            // goto LABEL_303;
                                        }
                                        // goto LABEL_388;
                                        v408 = NewGlobalRef(v435);
                                        v435 = sub_46EF4360ED20(a1, 64652, v408);
                                    }
                                    v337 = env;
                                    v410 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v410[0] = v372;
                                    v416 = Long.valueOf();
                                    v410[1] = v416;
                                    v417 = Long.valueOf();
                                    v410[2] = v417;
                                    v421 = InternalUtil.invokeSpread();
                                    if (v421 != 0) {
                                        Throw();
                                    } else {
                                        v423 = env;
                                        if (NullPointerException.class == 0) {
                                            v373 = NativeSupport.raw(a1);
                                            // goto LABEL_438;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    }
                                    // goto LABEL_436;
                                    // goto LABEL_433;
                                }
                            }
                        }
                    }
                }
            }
            // label LABEL_298:
            // goto LABEL_301;
        }
        // label LABEL_120:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef40471f70  (([Ljava/lang/Object;)Ljava/util/Set;)
    // lift confidence: low
    private Set N(Object[] arg0) {
            long v9;
            byte v11;
            long v24;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v56;
            long v57;
            int v59;
            long v63;
            long v65;
            long v67;
            long v74;
            long v79;
            long v89;
            long v91;
            long v97;
            long v99;
            long v104;
            long v105;
            long v109;
            int v112;
            int v114;
            long v125;
            int v129;
            long v132;
            long v134;
            long v135;
            long v142;
            long v144;
            long v150;
            long v152;
            long v153;
            long v159;
            long v162;
            long v164;
            long v170;
            long v172;
            long v173;
            long v179;
            long v180;
            long v184;
            long v187;
            long v189;
            long v190;
            long v197;
            long v199;
            long v205;
            long v207;
            long v213;
            long v216;
            long v218;
            long v224;
            long v226;
            long v227;
            long v233;
            long v234;
            long v238;
            long v241;
            long v243;
            long v250;
            long v258;
            long v264;
            long v267;
            long v269;
            long v275;
            long v277;
            long v283;
            long v284;
            long v288;
            long v291;
            long v293;
            long v300;
            long v308;
            long v309;
            long v314;
            long v317;
            long v319;
            long v325;
            long v327;
            long v333;
            long v334;
            long v338;
            long v341;
            long v343;
            long v344;
            long v347;
            long v351;
            long v356;
            long v361;
            long v369;
            long v372;
            long v374;
            long v375;
            long v381;
            long v383;
            long v389;
            long v390;
            long v391;
            long v397;
            long v398;
            long v402;
            long v405;
            long v407;
            long v414;
            long v428;
            long v430;
            long v436;
            long v438;
            long v440;
            long v443;
            long v448;
            long v454;
            long v461;
            long v463;
            long v467;
            long v468;
            long v469;
            long v470;
            long v472;
            long v478;
            long v482;
            long v488;
            long v489;
            long v493;
            long v495;
            long v496;
            byte v497;
            long v499;
            long v502;
            long v506;
            long v508;
            long v514;
            long v515;
            long v520;
            long v522;
            long v525;
            long v527;
            long v533;
            long v535;
            long v538;
            long v543;
            long v544;
            long v548;
            long v551;
            long v553;
            long v560;
            long v565;
            long v574;
            long v576;
            long v582;
            long v583;
            long v585;
            long v587;
            long v590;
            long v593;
            long v595;
            long v597;
            long v602;
            long v611;
            long v612;
            long v613;
            double v614;
            double v615;
            long v616;
            long v617;
            long v619;
            long v620;
            long v621;
            long v622;
            long v627;

        v614 = 3;
        if (arg0 == 0.0) {
            // label LABEL_494:
            // label LABEL_495:
            // goto LABEL_497;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_495;
        }
        v9 = COERCE_DOUBLE(arg0[3]);
        if (Long.class == 0) {
            // goto LABEL_497;
        }
        v11 = v9 instanceof Long;
        if (v11 == 0) {
            // label LABEL_344:
            // goto LABEL_495;
        }
        if (Long.class == 0) {
            // goto LABEL_497;
        }
        if (self.longValue == 0) {
            // goto LABEL_497;
        }
        if (v9 == 0.0) {
            // goto LABEL_494;
        }
        v9 = COERCE_DOUBLE(v9.longValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        v614 = 1;
        if (arg0 == 0.0) {
            // goto LABEL_494;
        }
        if ((((int)v614) >= arg0.length) || (((int)v614) < 0)) {
            // goto LABEL_3;
        }
        arg0 = COERCE_DOUBLE(arg0[v614]);
        if (wX.class == 0) {
            // goto LABEL_497;
        }
        if ((arg0 instanceof wX) == 0) {
            // goto LABEL_344;
        }
        if (S.class == 0) {
            // goto LABEL_497;
        }
        if (S.c == 0) {
            // goto LABEL_497;
        }
        arg0 = COERCE_DOUBLE(S.c);
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        v621 = arg0 ^ v9;
        if (LinkedHashSet.class == 0) {
            // goto LABEL_497;
        }
        v24 = COERCE_DOUBLE(new LinkedHashSet());
        if (v24 == 0.0) {
            // goto LABEL_497;
        }
        if (self. >= init>) {
            // goto LABEL_497;
        }
        if (v24 == 0.0) {
            // goto LABEL_494;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        v24 = 5.4444086410905345e42;
        if (((int)(NativeSupport.raw(64660, v611))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_497;
            }
            if (lookup == 0) {
                // goto LABEL_497;
            }
            v405 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            // goto LABEL_497;
            if (Class.class == 0) {
                // goto LABEL_497;
            }
            v407 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_497;
            }
            v407[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_497;
            }
            v407[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_497;
            }
            v407[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_497;
            }
            v414 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            if (S.class == 0) {
                // goto LABEL_497;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_497;
            }
            if (self.findStatic == 0) {
                // goto LABEL_497;
            }
            v619 = v405.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            // goto LABEL_497;
            if (Class.class == 0) {
                // goto LABEL_497;
            }
            v620 = COERCE_DOUBLE(new Class[2]);
            if (Long.class == 0) {
                // goto LABEL_497;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_497;
            }
            v620[0] = Long.TYPE;
            v620[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_497;
            }
            v428 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            if (Object.class == 0) {
                // goto LABEL_497;
            }
            v430 = new Object[3];
            v430[0] = v405;
            v430[1] = "g";
            v430[2] = v428;
            if (InternalUtil.class == 0) {
                // goto LABEL_497;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_497;
            }
            v611 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_497;
            }
            v611 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            v436 = NewGlobalRef(v611);
            v611 = sub_46EF4360ED20(a1, 64660, v436);
        }
        if (Object.class == 0) {
            // goto LABEL_497;
        }
        v27 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_497;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_497;
        }
        v32 = Long.valueOf();
        v27[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        v33 = Long.valueOf();
        v27[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_497;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_497;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        v614 = 7.42218233057413e42;
        if (((int)(NativeSupport.raw(64662, v611))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_497;
            }
            if (lookup == 0) {
                // goto LABEL_497;
            }
            v438 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            // goto LABEL_497;
            if (Class.class == 0) {
                // goto LABEL_497;
            }
            v440 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_497;
            }
            v443 = env;
            NativeSupport.raw(a1, v440, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_497;
            }
            v440[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_497;
            }
            v440[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_497;
            }
            v448 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            if (S.class == 0) {
                // goto LABEL_497;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_497;
            }
            if (self.findStatic == 0) {
                // goto LABEL_497;
            }
            v438.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            // goto LABEL_497;
            if (Class.class == 0) {
                // goto LABEL_497;
            }
            v454 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_497;
            }
            v454[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_497;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_497;
            }
            v454[1] = Long.TYPE;
            v454[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_497;
            }
            v461 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            if (Object.class == 0) {
                // goto LABEL_497;
            }
            v463 = new Object[3];
            v463[0] = v438;
            v463[1] = "g";
            v463[2] = v461;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_497;
            }
            v611 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_497;
            }
            v611 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            v467 = NewGlobalRef(v611);
            v611 = sub_46EF4360ED20(a1, 64662, v467);
        }
        if (Object.class == 0) {
            // goto LABEL_497;
        }
        v39 = new Object[3];
        v39[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_497;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_497;
        }
        v44 = Long.valueOf();
        v39[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        v45 = Long.valueOf();
        v39[2] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_497;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_497;
        }
        v49 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        if (S.class == 0) {
            // goto LABEL_497;
        }
        if (S.e == 0) {
            // goto LABEL_497;
        }
        v49 = COERCE_DOUBLE(S.e);
        if (NativeSupport.hasException()) {
            // goto LABEL_497;
        }
        if (v49 == 0.0) {
            // goto LABEL_494;
        }
        v613 = v49.length;
        v627 = v49.length;
        if (v49.length <= 0) {
            // label LABEL_401:
            if (0 != 0) {
                PopLocalFrame(v24, v56, v57, v595);
            }
            return null;
        }
        v59 = -(v621 != 0);
        if (v621 > 0) {
        }
        v57 = 0;
        while (1) {
            v613 = 0;
            if (v49 == 0) {
                // goto LABEL_494;
            }
            if ((((int)v613) >= v49.length) || (((int)v613) < 0)) {
                // goto LABEL_3;
            }
            v63 = COERCE_DOUBLE(v49[v613]);
            v615 = 4.70194464609335e42;
            if (((int)(NativeSupport.raw(64664, v611))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_497;
                }
                if (lookup == 0) {
                    // goto LABEL_497;
                }
                v65 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                // goto LABEL_497;
                if (Class.class == 0) {
                    // goto LABEL_497;
                }
                v67 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_497;
                }
                v67[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_497;
                }
                v67[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_497;
                }
                v67[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_497;
                }
                v74 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                // goto LABEL_497;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_497;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_497;
                }
                v65.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                // goto LABEL_497;
                if (Class.class == 0) {
                    // goto LABEL_497;
                }
                v79 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_497;
                }
                v79[0] = Object.class;
                v79[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_497;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_497;
                }
                v79[2] = Long.TYPE;
                v79[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_497;
                }
                v89 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                if (Object.class == 0) {
                    // goto LABEL_497;
                }
                v91 = new Object[3];
                v91[0] = v65;
                v91[1] = "f";
                v91[2] = v89;
                if (InternalUtil.class == 0) {
                    // goto LABEL_497;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_497;
                }
                v611 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_497;
                }
                v611 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_497;
                }
                v97 = NewGlobalRef(v611);
                v611 = sub_46EF4360ED20(a1, 64664, v97);
            }
            if (Object.class == 0) {
                // goto LABEL_497;
            }
            v99 = new Object[4];
            v99[0] = v49;
            v99[1] = COERCE_DOUBLE(v63);
            if (Long.class == 0) {
                // goto LABEL_497;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_497;
            }
            v104 = Long.valueOf();
            v99[2] = v104;
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            v105 = Long.valueOf();
            v99[3] = v105;
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_497;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_497;
            }
            v109 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_497;
            }
            v614 = 0.0;
            v109 = COERCE_DOUBLE(__PAIR64__((int)(v621 >>> 32), 1));
            if (v621 > 0) {
                break;
            }
            // label LABEL_97:
            if (v37 != 0) {
                // goto LABEL_401;
            }
            if (v57 >= 0xFF) {
            } else {
                v114 = v57 + 1;
            }
            v612 = 0;
            v613 = v627;
            if (0 >= ((int)v627)) {
                // goto LABEL_401;
            }
        }
        if (v612 != 0.0) {
            // label LABEL_95:
            // goto LABEL_97;
        }
        if (self == 0) {
            v125 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_442;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
        }
        if (S.class == 0) {
            // goto LABEL_418;
        }
        if (self.H == 0) {
            // goto LABEL_418;
        }
        self = COERCE_DOUBLE(self.H);
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        v614 = 0;
        if (arg0 == 0.0) {
            // label LABEL_416:
            v125 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_418:
                v478 = NativeSupport.exceptionOccurred();
            } else {
                // label LABEL_442:
                v478 = NativeSupport.raw(a1);
            }
            // label LABEL_419:
            v472 = env;
            if ((NativeSupport.raw(a1, v478, Pl.class)) == 0) {
                v497 = v478 instanceof Pl;
                // label LABEL_472:
                if (v497 == 0) {
                    // goto LABEL_542;
                }
                // goto LABEL_473;
            }
            // goto LABEL_421;
            // goto LABEL_435;
        }
        if ((((int)v614) >= arg0.length) || (((int)v614) < 0)) {
            // label LABEL_413:
            // goto LABEL_416;
        }
        arg0 = COERCE_DOUBLE(arg0[v614]);
        if (CEs.class == 0) {
            // goto LABEL_418;
        }
        if ((arg0 instanceof CEs) == 0) {
            // goto LABEL_414;
        }
        v617 = 2;
        v129 = jni_558(a1);
        if ((((int)v617) >= v129) || (((int)v617) < 0)) {
            // goto LABEL_413;
        }
        v616 = arg0[v614];
        if (i9.class == 0) {
            // goto LABEL_418;
        }
        if ((v616 instanceof i9) == 0) {
            // label LABEL_414:
            // goto LABEL_416;
        }
        if (((int)(NativeSupport.raw(64671, v611))) != 0) {
            // goto LABEL_148;
        }
        if (Object.class == 0) {
            // goto LABEL_404;
        }
        if (lookup == 0) {
            // goto LABEL_404;
        }
        v132 = Object.lookup();
        // goto LABEL_404;
        v134 = env;
        if (Class.class == 0) {
            // goto LABEL_407;
        }
        v135 = NativeSupport.raw(a1, 3, Class.class, 0);
        v134 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_407;
        }
        NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
        v134 = env;
        if (String.class == 0) {
            // goto LABEL_407;
        }
        NativeSupport.raw(a1, v135, 1, String.class);
        v134 = env;
        if (MethodType.class == 0) {
            // goto LABEL_407;
        }
        NativeSupport.raw(a1, v135, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_404;
        }
        v142 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        // goto LABEL_404;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_404;
        }
        v144 = env;
        if (self.findStatic == 0) {
            v468 = NativeSupport.raw(a1);
            // label LABEL_408:
            v472 = env;
            if ((NativeSupport.raw(a1, v468, Pl.class)) == 0) {
                if ((v468 instanceof Pl) != 0) {
                    // goto LABEL_481;
                }
                // goto LABEL_542;
            }
            // label LABEL_421:
            arg0 = 4.334777981594661e42;
            if (((int)(NativeSupport.raw(64673, v611))) != 0) {
                // goto LABEL_422;
            }
            // label LABEL_440:
            v496 = NativeSupport.exceptionOccurred();
            // label LABEL_470:
            v535 = env;
            if (Pl.class == 0) {
                // goto LABEL_541;
            }
            v497 = NativeSupport.raw(a1, v496, Pl.class);
            // goto LABEL_472;
            v226 = env;
            if (Class.class == 0) {
                // goto LABEL_469;
            }
            v499 = NativeSupport.raw(a1, 3, Class.class, 0);
            v226 = env;
            // label LABEL_469:
            v496 = NativeSupport.raw(a1);
            // goto LABEL_470;
            NativeSupport.raw(a1, v499, 2, v502);
            if (methodType == 0) {
                // goto LABEL_440;
            }
            v506 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            // goto LABEL_440;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_440;
            }
            v508 = env;
            if (self.findStatic == 0) {
                v496 = NativeSupport.raw(a1);
                // goto LABEL_470;
            }
            v602 = NativeSupport.raw(a1, aBxes);
            v495.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_440;
            }
            v514 = env;
            v515 = NativeSupport.raw(a1, 3, Class.class, 0, v602, v506, MethodHandles.Lookup.class);
            v514 = env;
            NativeSupport.raw(a1, v515, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_468;
            }
            v520 = env;
            if (Long.TYPE == 0) {
                v533 = NativeSupport.raw(a1);
                // goto LABEL_548;
            }
            v522 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v515[1] = v522;
            v515[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_468;
            }
            v525 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_468;
            }
            v514 = env;
            v527 = NativeSupport.raw(a1, 3, Object.class, 0, v515);
            v527[0] = v495;
            v527[1] = "g";
            v527[2] = v525;
            v611 = InternalUtil.invokeMethodHandle();
            v611 = InternalUtil.spreadOf();
            v593 = NewGlobalRef(v611);
            v611 = sub_46EF4360ED20(a1, 64673, v593);
            // label LABEL_422:
            v226 = env;
            v482 = NativeSupport.raw(a1, 3, Object.class, 0);
            v482[0] = v468;
            v488 = Long.valueOf();
            v482[1] = v488;
            v489 = Long.valueOf();
            v482[2] = v489;
            v493 = InternalUtil.invokeSpread();
            if (v493 == 0.0) {
                v590 = env;
                if (NullPointerException.class == 0) {
                    v496 = NativeSupport.raw(a1);
                    // goto LABEL_470;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            } else {
                Throw();
            }
            // goto LABEL_440;
            // goto LABEL_469;
            // label LABEL_468:
            v533 = NativeSupport.exceptionOccurred();
            // label LABEL_548:
            if ((v533 instanceof Pl) != 0) {
                // goto LABEL_482;
            }
            Throw(v533);
            // goto LABEL_497;
            v533 = NativeSupport.raw(a1);
            // goto LABEL_548;
            v470 = NativeSupport.exceptionOccurred();
            // label LABEL_436:
            // goto LABEL_542;
            // label LABEL_435:
            NativeSupport.raw(a1);
            // goto LABEL_436;
        }
        NativeSupport.raw(a1, aBxes);
        v622 = v132.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        if (Boolean.class == 0) {
            // goto LABEL_404;
        }
        v150 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_475;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v134 = env;
        // label LABEL_407:
        v468 = NativeSupport.raw(a1);
        // goto LABEL_408;
        NativeSupport.raw(a1, v152, 0, v153);
        v152[1] = v153;
        v152[2] = v153;
        v152[3] = v153;
        v152[4] = v153;
        if (Long.class == 0) {
            // goto LABEL_404;
        }
        v150 = env;
        if (Long.TYPE == 0) {
            // label LABEL_475:
            v468 = NativeSupport.raw(a1);
            // goto LABEL_408;
        }
        v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v152[5] = v159;
        v152[6] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_404;
        }
        v162 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        v134 = env;
        if (Object.class == 0) {
            // goto LABEL_407;
        }
        v164 = NativeSupport.raw(a1, 3, Object.class, 0, v152, v142);
        v164[0] = v132;
        v164[1] = "f";
        v164[2] = v162;
        // label LABEL_404:
        v468 = NativeSupport.exceptionOccurred();
        // goto LABEL_408;
        v170 = NewGlobalRef(v611);
        v611 = sub_46EF4360ED20(a1, 64671, v170);
        // label LABEL_148:
        v172 = env;
        if (Object.class == 0) {
            v478 = NativeSupport.raw(a1);
            // goto LABEL_419;
        }
        v173 = NativeSupport.raw(a1, 7, Object.class, 0);
        v173[0] = v533;
        v173[1] = arg0;
        v173[2] = COERCE_DOUBLE(v621);
        v173[3] = COERCE_DOUBLE(arg0);
        v173[4] = v616;
        if (Long.class == 0) {
            // goto LABEL_418;
        }
        if (Long.class == 0) {
            // goto LABEL_418;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_418;
        }
        v179 = Long.valueOf();
        v173[5] = v179;
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        v180 = Long.valueOf();
        v173[6] = v180;
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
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
        v184 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        if (Boolean.class == 0) {
            // goto LABEL_418;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_418;
        }
        v612 = (int)(v184.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        if (((int)v612) == 0) {
            // goto LABEL_342;
        }
        arg0 = v109;
        v614 = 4.894282075843408e42;
        if (((int)(NativeSupport.raw(64675, v611))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_406;
            }
            if (lookup == 0) {
                // goto LABEL_406;
            }
            v187 = Object.lookup();
            // goto LABEL_406;
            v189 = env;
            if (Class.class == 0) {
                // goto LABEL_443;
            }
            v190 = NativeSupport.raw(a1, 3, Class.class, 0);
            v189 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, v190, 0, MethodHandles.Lookup.class);
            v189 = env;
            if (String.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, v190, 1, String.class);
            v189 = env;
            if (MethodType.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, v190, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_406;
            }
            v197 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            // goto LABEL_406;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_406;
            }
            v199 = env;
            if (self.findStatic == 0) {
                // goto LABEL_478;
            }
            NativeSupport.raw(a1, aBxes);
            v622 = v187.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            if (Double.class == 0) {
                // goto LABEL_406;
            }
            v205 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_477;
            }
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v189 = env;
            if (Class.class == 0) {
                // goto LABEL_443;
            }
            v207 = NativeSupport.raw(a1, 3, Class.class, 0);
            v189 = env;
            if (Object.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, v207, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_406;
            }
            v205 = env;
            if (Long.TYPE == 0) {
                // label LABEL_477:
                v469 = NativeSupport.raw(a1);
                // goto LABEL_479;
            }
            v213 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v207[1] = v213;
            v207[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_406;
            }
            v216 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            v189 = env;
            if (Object.class == 0) {
                // goto LABEL_443;
            }
            v218 = NativeSupport.raw(a1, 3, Object.class, 0, v207, v197);
            v218[0] = v187;
            v218[1] = "J";
            v218[2] = v216;
            if (InternalUtil.class == 0) {
                // goto LABEL_406;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_406;
            }
            v611 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_406;
            }
            v611 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            v224 = NewGlobalRef(v611);
            v611 = sub_46EF4360ED20(a1, 64675, v224);
        }
        v226 = env;
        if (Object.class == 0) {
            // goto LABEL_469;
        }
        v227 = NativeSupport.raw(a1, 3, Object.class, 0);
        v227[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_440;
        }
        v233 = Long.valueOf();
        v227[1] = v233;
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        v234 = Long.valueOf();
        v227[2] = v234;
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_440;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_440;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_440;
        }
        v238 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (Double.class == 0) {
            // goto LABEL_440;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_440;
        }
        arg0 = v238.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        v615 = 4.51225909032477e42;
        if (((int)(NativeSupport.raw(64677, v611))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_406;
            }
            if (lookup == 0) {
                // goto LABEL_406;
            }
            v241 = Object.lookup();
            // goto LABEL_406;
            v189 = env;
            if (Class.class == 0) {
                // goto LABEL_443;
            }
            v243 = NativeSupport.raw(a1, 3, Class.class, 0);
            v189 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
            v189 = env;
            if (String.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, v243, 1, String.class);
            v189 = env;
            if (MethodType.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, v243, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_406;
            }
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            // goto LABEL_406;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_406;
            }
            v199 = env;
            if (self.findStatic == 0) {
                // goto LABEL_478;
            }
            NativeSupport.raw(a1, aBxes);
            v622 = v241.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            if (Double.class == 0) {
                // goto LABEL_406;
            }
            v205 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_477;
            }
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v189 = env;
            if (Class.class == 0) {
                // goto LABEL_443;
            }
            v258 = NativeSupport.raw(a1, 3, Class.class, 0);
            v189 = env;
            if (Object.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, v258, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_406;
            }
            v205 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_477;
            }
            v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v258[1] = v264;
            v258[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_406;
            }
            v267 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            v189 = env;
            if (Object.class == 0) {
                // goto LABEL_443;
            }
            v269 = NativeSupport.raw(a1, 3, Object.class, 0, v258, v250);
            v269[0] = v241;
            v269[1] = "J";
            v269[2] = v267;
            if (InternalUtil.class == 0) {
                // goto LABEL_406;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_406;
            }
            v611 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_406;
            }
            v611 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            v275 = NewGlobalRef(v611);
            v611 = sub_46EF4360ED20(a1, 64677, v275);
        }
        v226 = env;
        if (Object.class == 0) {
            // goto LABEL_469;
        }
        v277 = NativeSupport.raw(a1, 3, Object.class, 0);
        v277[0] = COERCE_DOUBLE(v109);
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_440;
        }
        v283 = Long.valueOf();
        v277[1] = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        v284 = Long.valueOf();
        v277[2] = v284;
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_440;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_440;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_440;
        }
        v288 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (Double.class == 0) {
            // goto LABEL_440;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_440;
        }
        v614 = v288.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        v614 = v614 + (-1.62);
        if (((int)(NativeSupport.raw(64681, v611))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_406;
            }
            if (lookup == 0) {
                // goto LABEL_406;
            }
            v291 = Object.lookup();
            // goto LABEL_406;
            v189 = env;
            if (Class.class == 0) {
                // goto LABEL_443;
            }
            v293 = NativeSupport.raw(a1, 3, Class.class, 0);
            v189 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, v293, 0, MethodHandles.Lookup.class);
            v189 = env;
            if (String.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, v293, 1, String.class);
            v189 = env;
            if (MethodType.class == 0) {
                // goto LABEL_443;
            }
            NativeSupport.raw(a1, v293, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_406;
            }
            v300 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            // goto LABEL_406;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_406;
            }
            v199 = env;
            if (self.findStatic == 0) {
                // goto LABEL_478;
            }
            NativeSupport.raw(a1, aBxes);
            v622 = v291.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            if (Double.class == 0) {
                // goto LABEL_406;
            }
            v205 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_477;
            }
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v189 = env;
            // label LABEL_443:
            v469 = NativeSupport.raw(a1);
            // goto LABEL_479;
            NativeSupport.raw(a1, v308, 0, v309);
            if (Long.class == 0) {
                // goto LABEL_406;
            }
            v205 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_477;
            }
            v314 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v308[1] = v314;
            v308[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_406;
            }
            v317 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_406;
            }
            v189 = env;
            if (Object.class == 0) {
                // goto LABEL_443;
            }
            v319 = NativeSupport.raw(a1, 3, Object.class, 0, v308, v300);
            v319[0] = v291;
            v319[1] = "J";
            v319[2] = v317;
            // label LABEL_406:
            v469 = NativeSupport.exceptionOccurred();
            // goto LABEL_479;
            v325 = NewGlobalRef(v611);
            v611 = sub_46EF4360ED20(a1, 64681, v325);
        }
        v226 = env;
        if (Object.class == 0) {
            // goto LABEL_469;
        }
        v327 = NativeSupport.raw(a1, 3, Object.class, 0);
        v327[0] = COERCE_DOUBLE(v109);
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        if (Long.class == 0) {
            // goto LABEL_440;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_440;
        }
        v333 = Long.valueOf();
        v327[1] = v333;
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        v334 = Long.valueOf();
        v327[2] = v334;
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_440;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_440;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_440;
        }
        v338 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (Double.class == 0) {
            // goto LABEL_440;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_440;
        }
        v615 = v338.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        if (((int)(NativeSupport.raw(64685, v611))) != 0) {
            // label LABEL_321:
            v226 = env;
            if (Object.class == 0) {
                // goto LABEL_469;
            }
            v383 = NativeSupport.raw(a1, 5, Object.class, 0);
            if (Double.class == 0) {
                // goto LABEL_537;
            }
            if (Double.class == 0) {
                // goto LABEL_537;
            }
            if (Double.valueOf == 0) {
                // goto LABEL_537;
            }
            v389 = Double.valueOf();
            v383[0] = v389;
            if (NativeSupport.hasException()) {
                // goto LABEL_537;
            }
            v390 = Double.valueOf();
            v383[1] = v390;
            if (NativeSupport.hasException()) {
                // goto LABEL_537;
            }
            v391 = Double.valueOf();
            v383[2] = v391;
            if (NativeSupport.hasException()) {
                // goto LABEL_537;
            }
            if (Long.class == 0) {
                // goto LABEL_537;
            }
            if (Long.class == 0) {
                // goto LABEL_537;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_537;
            }
            v397 = Long.valueOf();
            v383[3] = v397;
            if (NativeSupport.hasException()) {
                // goto LABEL_537;
            }
            v398 = Long.valueOf();
            v383[4] = v398;
            if (NativeSupport.hasException()) {
                // goto LABEL_537;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_537;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_537;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_537;
            }
            v402 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_537;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_537;
            }
            if (Set.class == 0) {
                // goto LABEL_537;
            }
            if (self.add == 0) {
                // goto LABEL_537;
            }
            if (v24 != 0.0) {
                v612 = v24.add(v402);
                if (NativeSupport.hasException()) {
                    // goto LABEL_537;
                }
                // label LABEL_342:
                v112 = 0 + 1;
                // goto LABEL_95;
            }
            v587 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_537:
                v585 = NativeSupport.exceptionOccurred();
            } else {
                v585 = NativeSupport.raw(a1);
            }
            // label LABEL_538:
            v535 = env;
            if (Pl.class == 0) {
                // goto LABEL_541;
            }
            if ((NativeSupport.raw(a1, v585, Pl.class)) == 0) {
                // goto LABEL_542;
            }
            // label LABEL_473:
            // goto LABEL_482;
        }
        if (Object.class == 0) {
            // goto LABEL_537;
        }
        if (lookup == 0) {
            // goto LABEL_537;
        }
        v341 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        // goto LABEL_537;
        v343 = env;
        if (Class.class == 0) {
            // goto LABEL_533;
        }
        v344 = NativeSupport.raw(a1, 3, Class.class, 0);
        v343 = env;
        // label LABEL_533:
        v585 = NativeSupport.raw(a1);
        // goto LABEL_538;
        NativeSupport.raw(a1, v344, 2, v347);
        if (methodType == 0) {
            // goto LABEL_537;
        }
        v351 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        // goto LABEL_406;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_406;
        }
        v199 = env;
        if (self.findStatic == 0) {
            // label LABEL_478:
            v469 = NativeSupport.raw(a1);
            // label LABEL_479:
            v535 = env;
            if ((NativeSupport.raw(a1, v469, Pl.class)) != 0) {
                // goto LABEL_481;
            }
            // label LABEL_542:
            Throw(v469);
            // goto LABEL_497;
            // label LABEL_541:
            NativeSupport.raw(a1);
            // goto LABEL_542;
        }
        v597 = NativeSupport.raw(a1, aBxes);
        v622 = v341.findStatic();
        // goto LABEL_406;
        v189 = env;
        if (Class.class == 0) {
            // goto LABEL_443;
        }
        v356 = NativeSupport.raw(a1, 5, Class.class, 0, v597, v351, MethodHandles.Lookup.class);
        if (Double.class == 0) {
            // goto LABEL_406;
        }
        v205 = env;
        if (Double.TYPE == 0) {
            // goto LABEL_477;
        }
        v361 = NativeSupport.raw(a1, Double.class, Double.TYPE);
        v356[0] = v361;
        v356[1] = Double.TYPE;
        v356[2] = Double.TYPE;
        if (Long.class == 0) {
            // goto LABEL_406;
        }
        v205 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_477;
        }
        v369 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v356[3] = v369;
        v356[4] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_406;
        }
        v372 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_406;
        }
        v374 = env;
        v375 = NativeSupport.raw(a1, 3, Object.class, 0, v356);
        v375[0] = v341;
        v375[1] = "g";
        v375[2] = v372;
        v583 = NativeSupport.exceptionOccurred();
        // goto LABEL_529;
        v381 = NewGlobalRef(v611);
        v611 = sub_46EF4360ED20(a1, 64685, v381);
        // goto LABEL_321;
        v583 = NativeSupport.raw(a1);
        // label LABEL_529:
        v535 = env;
        if (Pl.class == 0) {
            // goto LABEL_541;
        }
        if ((NativeSupport.raw(a1, v583, Pl.class)) == 0) {
            // goto LABEL_542;
        }
        // label LABEL_481:
        // label LABEL_482:
        v402 = 4.334777981594661e42;
        if (((int)(NativeSupport.raw(64688, v611))) != 0) {
            // label LABEL_483:
            v538 = new Object[3];
            v538[0] = v583;
            v543 = Long.valueOf();
            v538[1] = v543;
            v544 = Long.valueOf();
            v538[2] = v544;
            v548 = InternalUtil.invokeSpread();
            if (v548 == 0.0) {
                // goto LABEL_494;
            }
            Throw();
        } else {
            v551 = Object.lookup();
            v553 = new Class[3];
            v553[0] = MethodHandles.Lookup.class;
            v553[1] = String.class;
            v553[2] = MethodType.class;
            v560 = MethodType.methodType();
            v551.findStatic();
            v565 = new Class[3];
            v565[0] = Object.class;
            v565[1] = Long.TYPE;
            v565[2] = Long.TYPE;
            v574 = MethodType.methodType();
            v576 = new Object[3];
            v576[0] = v551;
            v576[1] = "g";
            v576[2] = v574;
            v611 = InternalUtil.invokeMethodHandle();
            v611 = InternalUtil.spreadOf();
            v582 = NewGlobalRef(v611);
            v611 = sub_46EF4360ED20(a1, 64688, v582);
            // goto LABEL_483;
        }
        // label LABEL_497:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef40478d70  (([Ljava/lang/Object;)La/i9;)
    // lift confidence: low
    private i9 X(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x221, ExceptionClear x23, ExceptionOccurred x63, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x50, IsInstanceOf x25, NewGlobalRef x22, NewObjectArray x87, NewStringUTF x44, PopLocalFrame x2, SetObjectArrayElement x269, Throw x7, ThrowNew x8
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef40485e20  ((JLa/il;La/wX;)Z)
    // lift confidence: low
    private boolean lambda$forgetSitesThatCameFree$0(long arg0, il arg1, wX arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            long v40;
            long v46;
            long v47;
            long v51;
            long v54;
            long v56;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v88;
            long v90;
            long v96;
            long v98;
            long v102;
            long v105;
            long v109;
            long v112;
            long v116;
            long v118;
            long v124;
            long v126;
            long v128;
            long v131;
            long v134;
            long v142;
            long v148;
            long v152;
            long v154;
            long v160;
            long v161;
            long v163;
            long v165;
            long v166;
            long v172;
            long v173;
            long v177;
            long v179;
            long v180;
            long v182;
            long v189;
            long v191;
            long v196;
            long v197;
            long v202;
            long v204;
            long v207;
            long v208;
            long v210;
            long v216;
            long v219;
            int v224;
            long v232;
            long v234;
            long v236;
            long v240;
            long v243;
            long v246;
            long v248;
            long v251;
            long v254;
            long v262;
            long v269;
            long v272;
            long v274;
            long v280;
            long v283;
            long v288;
            long v289;
            long v293;
            long v295;
            long v297;
            long v304;
            long v309;
            long v318;
            long v320;
            long v326;
            long v331;
            long v334;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v347;

        v12 = S.c ^ arg0;
        v342.m256i_i64[1] = 0x7A0624360D91;
        v342.m256i_i64[0] = v12;
        if (((int)(NativeSupport.raw(64683, v340))) == 0) {
            v54 = Object.lookup();
            return false;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v345 = v54.findStatic();
            return false;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "g";
            v79[2] = v77;
            v340 = InternalUtil.invokeMethodHandle();
            v340 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v340);
            v340 = sub_46EF4360ED20(a1, 64683, v85);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v342.m256i_i64[0] = arg2;
        v342.m256i_i64[1] = 0x5C4B2687283D533B;
        v342.m256i_i64[2] = v12;
        if (((int)(NativeSupport.raw(64684, v340))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_72;
            }
            if (lookup == 0) {
                // goto LABEL_72;
            }
            v87 = Object.lookup();
            // goto LABEL_72;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_127;
            }
            v90 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v90, 0, MethodHandles.Lookup.class);
            v26 = env;
            if (String.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v90, 1, String.class);
            v26 = env;
            if (MethodType.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v90, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_72;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            // goto LABEL_72;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_72;
            }
            v98 = env;
            if (self.findStatic == 0) {
                // goto LABEL_167;
            }
            v331 = NativeSupport.raw(a1, aBxes);
            v347 = v87.findStatic();
            // goto LABEL_72;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_127;
            }
            v102 = NativeSupport.raw(a1, 4, Class.class, 0, v331, v96, MethodHandles.Lookup.class, v340);
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v102, 0, Object.class);
            v105 = env;
            NativeSupport.raw(a1, v102, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_72;
            }
            v109 = env;
            if (Long.TYPE == 0) {
                // label LABEL_169:
                v88 = NativeSupport.raw(a1);
                // label LABEL_128:
                v163 = env;
                if (Pl.class == 0) {
                    // goto LABEL_260;
                }
                if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                    // goto LABEL_261;
                }
                v342.m256i_i64[0] = 0x5C46E9E15127F271;
                v342.m256i_i64[1] = v12;
                if (((int)(NativeSupport.raw(64690, v340))) != 0) {
                    // goto LABEL_131;
                }
                if (Object.class == 0) {
                    // goto LABEL_147;
                }
                if (lookup == 0) {
                    // goto LABEL_147;
                }
                v179 = Object.lookup();
                // goto LABEL_147;
                v165 = env;
                if (Class.class == 0) {
                    // goto LABEL_244;
                }
                v182 = NativeSupport.raw(a1, 3, Class.class, 0);
                v165 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v182, 0, MethodHandles.Lookup.class);
                v165 = env;
                if (String.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v182, 1, String.class);
                v165 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v182, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_147;
                }
                v189 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                // goto LABEL_147;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_147;
                }
                v191 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_291;
                }
                v334 = NativeSupport.raw(a1, aBxes);
                v179.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                if (Pl.class == 0) {
                    v161 = NativeSupport.exceptionOccurred();
                    // goto LABEL_261;
                }
                v196 = env;
                v197 = NativeSupport.raw(a1, 3, Class.class, 0, v334, v189, MethodHandles.Lookup.class);
                v196 = env;
                NativeSupport.raw(a1, v197, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_166;
                }
                v202 = env;
                if (Long.TYPE == 0) {
                    v208 = NativeSupport.raw(a1);
                    // goto LABEL_179;
                }
                v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v197[1] = v204;
                v197[2] = Long.TYPE;
                // label LABEL_166:
                // label LABEL_179:
                if ((v208 instanceof Pl) == 0) {
                    v219 = env;
                    // goto LABEL_262;
                }
                // label LABEL_248:
                v342.m256i_i64[0] = 0x5C46E9E15127F271;
                v342.m256i_i64[1] = v12;
                if (((int)(NativeSupport.raw(64693, v340))) == 0) {
                    v295 = Object.lookup();
                    return false;
                    v297 = new Class[3];
                    v297[0] = MethodHandles.Lookup.class;
                    v297[1] = String.class;
                    v297[2] = MethodType.class;
                    v304 = MethodType.methodType();
                    return false;
                    v295.findStatic();
                    return false;
                    v309 = new Class[3];
                    v309[0] = Object.class;
                    v309[1] = Long.TYPE;
                    v309[2] = Long.TYPE;
                    v318 = MethodType.methodType();
                    v320 = new Object[3];
                    v320[0] = v295;
                    v320[1] = "g";
                    v320[2] = v318;
                    v340 = InternalUtil.invokeMethodHandle();
                    v340 = InternalUtil.spreadOf();
                    v326 = NewGlobalRef(v340);
                    v340 = sub_46EF4360ED20(a1, 64693, v326);
                }
                v283 = new Object[3];
                v283[0] = v208;
                v288 = Long.valueOf();
                v283[1] = v288;
                v289 = Long.valueOf();
                v283[2] = v289;
                v293 = InternalUtil.invokeSpread();
                if (v293 == 0) {
                    return false;
                }
                v219 = env;
                // label LABEL_262:
                NativeSupport.raw(a1, v293);
                return false;
                v196 = env;
                v210 = NativeSupport.raw(a1, 3, Object.class, 0, v197);
                v210[0] = v179;
                v210[1] = "g";
                v210[2] = v207;
                v340 = InternalUtil.invokeMethodHandle();
                v340 = InternalUtil.spreadOf();
                v216 = NewGlobalRef(v340);
                v340 = sub_46EF4360ED20(a1, 64690, v216);
                // label LABEL_131:
                v165 = env;
                if (Object.class == 0) {
                    // goto LABEL_244;
                }
                v166 = NativeSupport.raw(a1, 3, Object.class, 0);
                v166[0] = v293;
                if (Long.class == 0) {
                    // goto LABEL_147;
                }
                if (Long.class == 0) {
                    // goto LABEL_147;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_147;
                }
                v172 = Long.valueOf();
                v166[1] = v172;
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                v173 = Long.valueOf();
                v166[2] = v173;
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_147;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_147;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_147;
                }
                v177 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                if (v177 != 0) {
                    Throw();
                    // goto LABEL_147;
                }
                // goto LABEL_210;
                // goto LABEL_166;
                v208 = NativeSupport.raw(a1);
                // goto LABEL_179;
            }
            v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v102[2] = v112;
            v102[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_72;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            v118 = NativeSupport.raw(a1, 3, Object.class, 0, v102);
            v118[0] = v87;
            v118[1] = "f";
            v118[2] = v116;
            if (InternalUtil.class == 0) {
                // goto LABEL_72;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_72;
            }
            v340 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_72;
            }
            v340 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_72;
            }
            v124 = NewGlobalRef(v340);
            v340 = sub_46EF4360ED20(a1, 64684, v124);
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_127;
        }
        v27 = NativeSupport.raw(a1, 4, Object.class, 0, v14);
        v27[0] = v177;
        v27[1] = v342.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_72;
        }
        if (Long.class == 0) {
            // goto LABEL_72;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_72;
        }
        v33 = Long.valueOf();
        v27[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        v34 = Long.valueOf();
        v27[3] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_72;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_72;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_72;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        v342.m256i_i64[0] = 0x5C4883825D2337CD;
        v342.m256i_i64[1] = v12;
        if (((int)(NativeSupport.raw(64687, v340))) != 0) {
            // goto LABEL_28;
        }
        // label LABEL_72:
        v88 = NativeSupport.exceptionOccurred();
        // goto LABEL_128;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_127;
        }
        v128 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        // label LABEL_127:
        v88 = NativeSupport.raw(a1);
        // goto LABEL_128;
        NativeSupport.raw(a1, v128, 2, v131);
        if (methodType == 0) {
            // goto LABEL_72;
        }
        v134 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        // goto LABEL_72;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_72;
        }
        v98 = env;
        NativeSupport.raw(a1, aBxes);
        v126.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        if (Boolean.class == 0) {
            // goto LABEL_72;
        }
        v109 = env;
        v347 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_127;
        }
        v142 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_127;
        }
        NativeSupport.raw(a1, v142, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_72;
        }
        v109 = env;
        v148 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v142[1] = v148;
        v142[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_72;
        }
        v152 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        v26 = env;
        v154 = NativeSupport.raw(a1, 3, Object.class, 0, v142, v134);
        v154[0] = v126;
        v154[1] = "f";
        v154[2] = v152;
        v340 = InternalUtil.invokeMethodHandle();
        v340 = InternalUtil.spreadOf();
        v160 = NewGlobalRef(v340);
        v340 = sub_46EF4360ED20(a1, 64687, v160);
        // label LABEL_28:
        v26 = env;
        v40 = NativeSupport.raw(a1, 3, Object.class, 0, v27);
        v40[0] = v38;
        v46 = Long.valueOf();
        v40[1] = v46;
        v47 = Long.valueOf();
        v40[2] = v47;
        v51 = InternalUtil.invokeSpread();
        v341 = (int)(v51.booleanValue());
        v342.m256i_i64[0] = Pl.class;
        if ((Pl.class != 0) || (((int)v341) == 0)) {
            return false;
        }
        if (self == 0) {
            v243 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_294:
                v180 = NativeSupport.raw(a1);
                // label LABEL_245:
                v163 = env;
                if ((NativeSupport.raw(a1, v180, Pl.class)) != 0) {
                    // goto LABEL_248;
                }
                // label LABEL_261:
                v219 = env;
                // goto LABEL_262;
                // label LABEL_260:
                NativeSupport.raw(a1);
                // goto LABEL_261;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
        }
        if (S.class == 0) {
            // goto LABEL_147;
        }
        if (self.w == 0) {
            // goto LABEL_147;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_147;
        }
        v342.m256i_i64[0] = v12 ^ 0x7A0624360D91;
        v342.m256i_i64[1] = arg2;
        v342.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_147;
        }
        v342.m256i_i64[2] = new Object[v342.m256i_u32[4]];
        if (v342.m256i_i64[2] == 0) {
            // goto LABEL_147;
        }
        *(v342.m256i_u64[2]) = *(v342.m256i_u64[1]);
        v224 = *(v342.m256i_u64[2]);
        v342.m256i_i64[1] = v342.m256i_i64[3];
        v342.m256i_i64[2] = v342.m256i_i64[3];
        v343 = 1;
        v342.m256i_i64[3] = v343;
        if (v342.m256i_i64[1] != 0) {
            *((v224) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            *(v342.m256i_u64[1]) = *v342.m256i_i8;
            v342.m256i_i64[0] = v342.m256i_i64[2];
            *(v342.m256i_u64[2]) = *(v342.m256i_u64[1]);
            v342.m256i_i64[1] = v342.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_147;
            }
            if (Long.class == 0) {
                // goto LABEL_147;
            }
            v165 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_244;
            }
            v342.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v342.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            v342.m256i_i32[6] = 0;
            v342.m256i_i64[2] = v342.m256i_i64[3];
            v342.m256i_i64[3] = v342.m256i_i64[2];
            v342.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            v342.m256i_i64[1] = 0x5C40FEDA50B29B97;
            v342.m256i_i64[2] = v12;
            if (((int)(NativeSupport.raw(64692, v340))) != 0) {
                // goto LABEL_197;
            }
            // label LABEL_147:
            v180 = NativeSupport.exceptionOccurred();
            // goto LABEL_245;
            v165 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v248 = NativeSupport.raw(a1, 3, Class.class, 0);
            v165 = env;
            // label LABEL_244:
            v180 = NativeSupport.raw(a1);
            // goto LABEL_245;
            NativeSupport.raw(a1, v248, 2, v251);
            if (methodType == 0) {
                // goto LABEL_147;
            }
            v254 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            // goto LABEL_147;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_147;
            }
            v191 = env;
            NativeSupport.raw(a1, aBxes);
            v344 = v246.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            if (Boolean.class == 0) {
                // goto LABEL_147;
            }
            v243 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v165 = env;
            if (Class.class == 0) {
                // goto LABEL_244;
            }
            v262 = NativeSupport.raw(a1, 4, Class.class, 0);
            v165 = env;
            if (Object.class == 0) {
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, v262, 0, Object.class);
            v262[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_147;
            }
            v243 = env;
            v269 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v262[2] = v269;
            v262[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_147;
            }
            v272 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            v165 = env;
            v274 = NativeSupport.raw(a1, 3, Object.class, 0, v262, v254);
            v274[0] = v246;
            v274[1] = "f";
            v274[2] = v272;
            v340 = InternalUtil.invokeMethodHandle();
            v340 = InternalUtil.spreadOf();
            v280 = NewGlobalRef(v340);
            v340 = sub_46EF4360ED20(a1, 64692, v280);
            // label LABEL_197:
            v165 = env;
            v232 = NativeSupport.raw(a1, 4, Object.class, 0);
            v232[0] = v180.w;
            v232[1] = v342.m256i_i64[0];
            v234 = Long.valueOf();
            v232[2] = v234;
            v236 = Long.valueOf();
            v232[3] = v236;
            v240 = InternalUtil.invokeSpread();
            v341 = (int)(v240.booleanValue());
            return false;
            // goto LABEL_147;
            // goto LABEL_244;
            // goto LABEL_147;
            // goto LABEL_244;
            // goto LABEL_294;
            // label LABEL_291:
            v180 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        // label LABEL_210:
        v243 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_147;
        // goto LABEL_294;
        // goto LABEL_72;
        // goto LABEL_127;
        // goto LABEL_72;
        // goto LABEL_127;
        // goto LABEL_169;
        // label LABEL_167:
        v88 = NativeSupport.raw(a1);
        // goto LABEL_128;
    }

    // native EA: 0x46ef404899e0  ((La/wX;)Ljava/util/Set;)
    // lift confidence: low
    private static Set lambda$layFor$0(wX arg0) {
            long v4;

        v4 = new HashSet();
        if (v4 != 0) {
            super.<init>();
        }
            return v4 = new HashSet();
    }

    // native EA: 0x46ef40489a90  ((La/wX;)Ljava/util/Set;)
    // lift confidence: low
    private static Set lambda$layUnder$0(wX arg0) {
            long v4;

        v4 = new HashSet();
        if (v4 != 0) {
            super.<init>();
        }
            return v4 = new HashSet();
    }

    // native EA: 0x46ef40489b40  ((La/wX;)Z)
    // lift confidence: medium
    private static boolean lambda$lay$0(wX arg0) {
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef40489b50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef40489b60  ((IJ)I)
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
            long v162;
            long v180;
            long v181;
            long v182;
            long v183;
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1FEE;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (S.g == 0) {
            // goto LABEL_206;
        }
        v158 = S.g.get(v9);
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
        if (S.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= S.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(S.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(S.f, v40, 2);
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
        if (S.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = S.h.get(v158);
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
            if (((int)(NativeSupport.raw(64694, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 64694, v119);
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
            if (((int)(NativeSupport.raw(64697, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 64697, v125);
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
                        if (((int)(NativeSupport.raw(64701, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&3080289);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 64701, v155);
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
            if (S.class == 0) {
                // goto LABEL_185;
            }
            if (S.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (S.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, S.class, S.h);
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
        if (S.g == 0) {
            // goto LABEL_206;
        }
        v158 = S.g.putIfAbsent(v9);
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

    // native EA: 0x46ef4048be30  ((IJIIJ)I)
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

    // native EA: 0x46ef4048bf00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = S.a(v73);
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

    // native EA: 0x46ef4048cb00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (S.class == 0) {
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
        if (((int)(NativeSupport.raw(64703, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(&3080289);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 64703, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(64704, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 64704, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(64705, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 64705, v86);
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

    // native EA: 0x46ef4048dd70  ((JJ)I)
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
        if (S.class == 0) {
            // goto LABEL_138;
        }
        if (S.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (S.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= S.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (S.j[0] != 0) {
            // goto LABEL_7;
        }
        if (S.class == 0) {
            // goto LABEL_138;
        }
        if (S.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (S.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= S.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((S.i[0] != 0) && ((S.i[0] instanceof String) != 0)) {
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
                        v26 = S.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (S.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = S.i[0].toCharArray();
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
                        if (S.class == 0) {
                            break;
                        }
                        if (S.j == 0) {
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
                        if (S.j == 0) {
                            // goto LABEL_135;
                        }
                        S.j[(int)v6] = v50;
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

    // native EA: 0x46ef4048ec30  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x263, GetStaticObjectField x9, NewGlobalRef x125, NewString x125, SetObjectArrayElement x129, ThrowNew x5
        return;
    }

    // native EA: 0x46ef4049bb20  ((JJ)Ljava/lang/Class;)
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

        v53 = S.a(arg0);
        v54 = v53;
        if (S.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= S.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((S.i[0] == 0) || (v15 = S.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((S.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (S.class == 0) {
            // goto LABEL_41;
        }
        if (S.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (S.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, S.class, S.j);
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
        if (S.class == 0) {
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
        if (S.class == 0) {
            // goto LABEL_41;
        }
        if (S.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, S.class, S.i);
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

    // native EA: 0x46ef4049c300  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4049c780  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (S.class == 0) {
            // goto LABEL_4;
        }
        if (S.a == 0) {
            // goto LABEL_4;
        }
        v30 = S.a(arg0);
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
                if (S.class == 0) {
                    // goto LABEL_4;
                }
                if (S.b == 0) {
                    // goto LABEL_4;
                }
                v30 = S.b(v30);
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

    // native EA: 0x46ef4049cb60  ((JJ)Ljava/lang/reflect/Field;)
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

        if (S.class == 0) {
            // goto LABEL_4;
        }
        if (S.a == 0) {
            // goto LABEL_4;
        }
        v150 = S.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (S.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (S.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= S.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (S.i[0] != 0) {
            v16 = S.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (S.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (S.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < S.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (S.j[0] != 0) {
                        v150 = S.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (S.j[0] != 0) {
                            v150 = S.j[0].substring(v151);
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
                            if (S.class == 0) {
                                // goto LABEL_4;
                            }
                            if (S.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = S.b(v150);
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
                            if (S.j[0] != 0) {
                                v150 = S.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (S.j[0] != 0) {
                                    v150 = S.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (S.j[0] != 0) {
                                        v150 = S.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = S.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (S.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = S.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (S.i == 0) {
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
                                                if (S.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                S.i[(int)v151] = v124;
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
                                                        if (S.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (S.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = S.b(v150);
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
                                            if (S.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = S.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(64713, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 64713, v94);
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
                                                if (((int)(NativeSupport.raw(64718, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 64718, v148);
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
                                            if (S.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = S.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = S.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (S.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (S.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = S.b(&0x7EA2D31C27F0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = S.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (S.class == 0) {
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
        v108 = S.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (S.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = S.i[0].getKey();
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

    // native EA: 0x46ef4049eb40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4049f2c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (S.class == 0) {
            // goto LABEL_4;
        }
        if (S.a == 0) {
            // goto LABEL_4;
        }
        v37 = S.a(arg0);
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
                if (S.class == 0) {
                    // goto LABEL_4;
                }
                if (S.b == 0) {
                    // goto LABEL_4;
                }
                v37 = S.b(v37);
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

    // native EA: 0x46ef4049f720  ((JJ)Ljava/lang/reflect/Method;)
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

        if (S.class == 0) {
            // goto LABEL_4;
        }
        if (S.a == 0) {
            // goto LABEL_4;
        }
        v315 = S.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (S.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (S.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= S.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((S.i[0] == 0) || (v16 = S.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = S.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (S.i[0] != 0) {
                v315 = S.i[0].getKey();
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
        if (S.class == 0) {
            // goto LABEL_4;
        }
        if (S.b == 0) {
            // goto LABEL_4;
        }
        v315 = S.b(v315);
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
                if (S.class == 0) {
                    // goto LABEL_4;
                }
                if (S.b == 0) {
                    // goto LABEL_4;
                }
                v315 = S.b(v315);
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
        if (S.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (S.a == 0) {
                // goto LABEL_4;
            }
            v315 = S.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (((int)(NativeSupport.raw(64726, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 64726, v105);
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
                v315 = S.b(&0x7EA2D31C27F0);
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
                            if (S.class == 0) {
                                // goto LABEL_4;
                            }
                            if (S.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = S.b(v315);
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
                        if (S.i == 0) {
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
                        if (S.i == 0) {
                            // goto LABEL_289;
                        }
                        S.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(64731, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 64731, v172);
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
                        if (((int)(NativeSupport.raw(64735, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 64735, v197);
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
                        if (S.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = S.i[0].getName();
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
                        if (S.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = S.i[0].getName();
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
                                if (((int)(NativeSupport.raw(64741, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 64741, v223);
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
                        if (S.class == 0) {
                            // goto LABEL_4;
                        }
                        if (S.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = S.b(&0x7EA2D31C27F0);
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
            if (S.class == 0) {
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

    // native EA: 0x46ef404a2c40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 206) {
            if ((((int)v138) != 74) && (((int)v138) != 122)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 210) || (((int)v138) == 207)) {
            // label LABEL_11:
            if (S.class == 0) {
                // goto LABEL_22;
            }
            if (S.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (S.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, S.class, S.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (S.i == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, S.class, S.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (S.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, S.class, S.a, arg4);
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
                        case 210:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 207:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 74:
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
        if (S.class == 0) {
            // goto LABEL_22;
        }
        if (S.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, S.class, S.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (S.i == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, S.class, S.i);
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
        if (S.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, S.class, S.a, arg4);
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
                                if (v138 == 103) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 102) {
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
        if (((int)(NativeSupport.raw(64751, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 64751, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(64753, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 64753, v110);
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
        if (((int)(NativeSupport.raw(64755, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 64755, v113);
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

    // native EA: 0x46ef404a4a60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = S.a(arg0);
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

    // native EA: 0x46ef404a50e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (S.class == 0) {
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
        if (S.class == 0) {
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
        if (((int)(NativeSupport.raw(64757, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&3080289);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 64757, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(64760, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 64760, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(64761, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 64761, v79);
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
            super.<init>(v86, S.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef404a62a0  (()V)
    // lift confidence: low
    private static void _3ed03d087faa94abe2fb2acbd76ba72c() {
        // assembly fallback; JNI calls observed: AllocObject x20, CallNonvirtualVoidMethodA x19, CallObjectMethodA x6, CallStaticLongMethodA x1, CallStaticObjectMethodA x2, CallVoidMethodA x1, ExceptionCheck x208, GetArrayLength x36, GetPrimitiveArrayCritical x24, GetStaticLongField x1, GetStaticObjectField x42, NewByteArray x4, NewGlobalRef x20, NewLongArray x1, NewObjectArray x59, NewString x6, NewStringUTF x28, PopLocalFrame x1, ReleasePrimit
        return;
    }

}
