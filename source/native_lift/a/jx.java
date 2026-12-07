package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/jx
public class jx {

    private static Pattern O; // Ljava/util/regex/Pattern;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public jx() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b89dd10  ((La/Tc;La/yk;)V)
    // lift confidence: low
    public static void n(Tc arg0, yk arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x9, CallStaticLongMethodA x1, CallStaticObjectMethodA x5, CallStaticVoidMethodA x2, ExceptionCheck x307, ExceptionClear x215, ExceptionOccurred x111, GetStaticLongField x1, GetStaticObjectField x54, IsInstanceOf x115, NewGlobalRef x27, NewObjectArray x111, NewStringUTF x58, SetObjectArrayElement x310, Throw x114, ThrowNew x30
        return;
    }

    // native EA: 0x46ef3b8b1b70  ((La/DE;La/Hg;I)V)
    // lift confidence: low
    public static void t(DE arg0, Hg arg1, int arg2) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x7, CallStaticObjectMethodA x4, CallStaticVoidMethodA x2, ExceptionCheck x236, ExceptionClear x78, ExceptionOccurred x45, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x44, NewGlobalRef x21, NewObjectArray x87, NewStringUTF x45, SetObjectArrayElement x243, Throw x47, ThrowNew x19
        return;
    }

    // native EA: 0x46ef3b8bf950  ((La/DE;Ljava/lang/String;)V)
    // lift confidence: low
    public static void m(DE arg0, String arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x6, CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, ExceptionCheck x270, ExceptionClear x59, ExceptionOccurred x86, GetStaticLongField x1, GetStaticObjectField x49, IsInstanceOf x24, NewGlobalRef x26, NewObjectArray x102, NewString x1, NewStringUTF x52, SetObjectArrayElement x283, Throw x12, ThrowNew x9
        return;
    }

    // native EA: 0x46ef3b8cf650  ((Ljava/util/Collection;)Ljava/lang/String;)
    // lift confidence: low
    public static String p(Collection arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x6, CallVoidMethodA x1, ExceptionCheck x221, ExceptionClear x67, ExceptionOccurred x102, GetStaticLongField x1, GetStaticObjectField x45, IsInstanceOf x58, NewGlobalRef x21, NewObjectArray x80, NewString x1, NewStringUTF x40, PopLocalFrame x2, SetObjectArrayElement x224, Throw x12, ThrowNew x16
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3b8dd670  (([Ljava/lang/Object;)La/EZ;)
    // lift confidence: low
    private static EZ S(Object[] arg0) {
            byte v12;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            int v36;
            long v40;
            long v42;
            long v45;
            long v50;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v78;
            long v79;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            long v95;
            long v98;
            long v100;
            long v107;
            long v112;
            long v121;
            long v123;
            long v129;
            long v134;
            long v137;
            long v141;
            long v145;
            long v149;
            long v151;
            long v155;
            long v157;
            long v164;
            long v169;
            long v179;
            long v181;
            long v187;
            long v188;
            long v190;
            long v192;
            long v194;
            long v204;
            long v211;
            long v213;
            long v216;
            long v220;
            long v222;
            long v226;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v243;

        v238 = 1;
        if (arg0 == 0) {
            // goto LABEL_153;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_154;
        }
        if ((arg0[1] instanceof DE) == 0) {
            // label LABEL_45:
            // goto LABEL_154;
        }
        v238 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_45;
        }
        if (arg0[0] == 0) {
            // goto LABEL_153;
        }
        v237 = arg0[0].longValue();
        v19 = jx.a ^ v237;
        if (((int)(NativeSupport.raw(32542, v235))) == 0) {
            v40 = Object.lookup();
            return null;
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "S";
            v68[2] = v66;
            v235 = InternalUtil.invokeMethodHandle();
            v235 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(a1, 32542, v74);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v236 = (int)(v31.booleanValue());
        v237 = v236;
        if ((v236 == 0) || (arg0[1] != 0)) {
            if (arg0[1] == 0) {
                // goto LABEL_153;
            }
            v236 = arg0[1].N();
            if (v19 < 2) {
                v36 = -(v19 != 1);
            }
            v236 = v36;
            if ((v19 > 0) && (v236 = v236, v236 != 0)) {
                v237 = (int)(((int)(v19 >>> 32)) >>> 32);
                v237 = 1;
                if (v236 == 0) {
                    return null;
                }
                if (v236 == 0) {
                    // goto LABEL_153;
                }
                v236 = v236.trim();
        }
            if (jx.class == 0) {
                // goto LABEL_79;
            }
            if (jx.class == 0) {
                // goto LABEL_79;
            }
            v78 = env;
            v236 = NativeSupport.raw(a1, jx.class, jx.O);
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (Pattern.class == 0) {
                // goto LABEL_79;
            }
            if (self.matcher == 0) {
                // goto LABEL_79;
            }
            if (v236 != 0) {
                v236 = v236.matcher(v236);
                if (NativeSupport.hasException()) {
                    // goto LABEL_79;
                }
                if (Matcher.class == 0) {
                    // goto LABEL_79;
                }
                if (self.matches == 0) {
                    // goto LABEL_79;
                }
                if (v236 != 0) {
                    v236 = (int)(v236.matches());
                    if (((int)v236) == 0) {
                        return null;
                    }
                    v134 = new EZ();
                    if (v134 == 0) {
                        return null;
                    }
                    if (v134 != 0) {
                        super.<init>();
                        v238 = 20039;
                        v239 = v19 ^ 0x381745FCBCA5A36F;
                        if (((int)(NativeSupport.raw(32548, v235))) == 0) {
                            v155 = Object.lookup();
                            return null;
                            v157 = new Class[3];
                            v157[0] = MethodHandles.Lookup.class;
                            v157[1] = String.class;
                            v157[2] = MethodType.class;
                            v164 = MethodType.methodType();
                            return null;
                            v155.findStatic();
                            return null;
                            v169 = new Class[2];
                            v169[0] = Integer.TYPE;
                            v169[1] = Long.TYPE;
                            v179 = MethodType.methodType();
                            v181 = new Object[3];
                            v181[0] = v155;
                            v181[1] = "q";
                            v181[2] = v179;
                            v235 = InternalUtil.invokeMethodHandle();
                            v235 = InternalUtil.spreadOf();
                            v187 = NewGlobalRef(v235);
                            v235 = sub_46EF4360ED20(a1, 32548, v187);
                        }
                        v137 = new Object[2];
                        v141 = Integer.valueOf();
                        v137[0] = v141;
                        v145 = Long.valueOf();
                        v137[1] = v145;
                        v149 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(32549, v243))) != 0) {
                        } else {
                            __rdtsc();
                            v188 = NativeSupport.newString(&62);
                            v243 = v188.intern();
                            v190 = NewGlobalRef(v243);
                            v151 = sub_46EF4360ED20(a1, 32549, v190);
                        }
                        if (((int)(NativeSupport.raw(32550, v235))) == 0) {
                            v192 = Object.lookup();
                            return null;
                            v194 = new Class[5];
                            v194[0] = MethodHandles.Lookup.class;
                            v194[1] = String.class;
                            v194[2] = MethodType.class;
                            v194[3] = String.class;
                            v194[4] = Object[].class;
                            v204 = MethodType.methodType();
                            return null;
                            v192.findStatic();
                            v211 = new Class[3];
                            v211[0] = String.class;
                            v211[1] = String.class;
                            v211[2] = String.class;
                            v213 = MethodType.methodType();
                            v216 = new Object[4];
                            v216[0] = v192;
                            v216[1] = "makeConcatWithConstants";
                            v216[2] = v213;
                            v216[3] = "\u0001\u0001\u0001";
                            v235 = InternalUtil.invokeMethodHandle();
                            v235 = InternalUtil.spreadOf();
                            v220 = NewGlobalRef(v235);
                            v235 = sub_46EF4360ED20(a1, 32550, v220);
                        }
                        v222 = new Object[3];
                        v222[0] = v149;
                        v222[1] = v236;
                        v222[2] = v151;
                        v226 = InternalUtil.invokeSpread();
                        if (v134 != 0) {
                            v236 = v134.f(v226);
                            return null;
                        }
                        // label LABEL_155:
                        return null;
                        return null;
                    }
                    // goto LABEL_153;
                    // goto LABEL_79;
                }
            }
            v78 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_79:
            v79 = NativeSupport.exceptionOccurred();
            // goto LABEL_80;
            v79 = NativeSupport.raw(a1);
            // label LABEL_80:
            v82 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v79, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(32547, v235))) == 0) {
                        v98 = Object.lookup();
                        return null;
                        v100 = new Class[3];
                        v100[0] = MethodHandles.Lookup.class;
                        v100[1] = String.class;
                        v100[2] = MethodType.class;
                        v107 = MethodType.methodType();
                        return null;
                        v98.findStatic();
                        return null;
                        v112 = new Class[3];
                        v112[0] = Object.class;
                        v112[1] = Long.TYPE;
                        v112[2] = Long.TYPE;
                        v121 = MethodType.methodType();
                        v123 = new Object[3];
                        v123[0] = v98;
                        v123[1] = "S";
                        v123[2] = v121;
                        v235 = InternalUtil.invokeMethodHandle();
                        v235 = InternalUtil.spreadOf();
                        v129 = NewGlobalRef(v235);
                        v235 = sub_46EF4360ED20(a1, 32547, v129);
                    }
                    v84 = new Object[3];
                    v84[0] = v79;
                    v89 = Long.valueOf();
                    v84[1] = v89;
                    v90 = Long.valueOf();
                    v84[2] = v90;
                    v94 = InternalUtil.invokeSpread();
                    if (v94 != 0) {
                        v95 = env;
                        // label LABEL_96:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_153:
                    // label LABEL_154:
                    // goto LABEL_155;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v95 = env;
            // goto LABEL_96;
        }
    }

    // native EA: 0x46ef3b8e0290  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void t(Object[] arg0) {
            byte v12;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v42;
            long v46;
            long v48;
            long v49;
            long v53;
            long v57;
            long v61;
            long v67;
            long v69;
            long v72;
            long v77;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v104;
            long v108;
            long v112;
            long v116;
            long v124;
            long v129;
            long v130;
            long v132;
            long v133;
            long v135;
            long v142;
            long v144;
            long v148;
            long v152;
            long v153;
            long v154;
            long v158;
            long v160;
            long v162;
            long v168;
            long v171;
            long v173;
            long v178;
            long v179;
            long v183;
            long v184;
            long v187;
            long v189;
            long v196;
            long v201;
            long v210;
            long v212;
            long v218;
            long v220;
            long v226;
            long v228;
            long v230;
            long v233;
            long v234;
            long v235;
            long v239;
            long v241;
            long v243;
            long v249;
            long v252;
            long v254;
            long v259;
            long v260;
            long v264;
            long v267;
            long v269;
            long v276;
            long v281;
            long v290;
            long v292;
            long v298;
            long v301;
            long v304;
            long v309;
            long v311;
            long v312;
            long v313;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[2] instanceof Pg) == 0) {
            // label LABEL_71:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_71;
        }
        if (arg0[1] != 0) {
            if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
                // goto LABEL_256;
            }
            if ((arg0[0] instanceof pG) == 0) {
                // goto LABEL_256;
            }
            v22 = jx.a ^ (*(arg0 + 1));
            if (((int)(NativeSupport.raw(32551, v309))) == 0) {
                v67 = Object.lookup();
                return;
                v69 = new Class[3];
                v72 = env;
                NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
                v69[1] = String.class;
                v69[2] = MethodType.class;
                v77 = MethodType.methodType();
                v67.findStatic();
                v84 = new Class[2];
                v90 = GetStaticObjectField(Long.class);
                v84[0] = v90;
                v84[1] = Long.TYPE;
                v93 = MethodType.methodType();
                v95 = new Object[3];
                v95[0] = v67;
                v95[1] = "S";
                v95[2] = v93;
                v309 = InternalUtil.invokeMethodHandle();
                v309 = InternalUtil.spreadOf();
                v101 = NewGlobalRef(v309);
                v309 = sub_46EF4360ED20(a1, 32551, v101);
            }
            v24 = new Object[2];
            v29 = Long.valueOf();
            v24[0] = v29;
            v30 = Long.valueOf();
            v24[1] = v30;
            v34 = InternalUtil.invokeSpread();
            return;
            v311 = 1;
            if (arg0[2] != 0) {
                arg0[2][0] = /*value unresolved*/ null;
                v42 = Long.valueOf(v22 ^ 0x3F50904D2183);
        // [invalid target] v22 ^ 0x3F50904D2183[0] = /*value unresolved*/ null;
                v46 = jx.S(v22 ^ 0x3F50904D2183);
                if (((int)((int)(v34.booleanValue()))) != 0) {
                    // goto LABEL_48;
                }
        // [invalid target] if ((jx.S(v22 ^ 0x3F50904D2183)) == 0) {
                    // label LABEL_122:
                    return;
                    if (arg0[2] == 0) {
                        // goto LABEL_255;
                    }
                    arg0[2][0] = /*value unresolved*/ null;
                    v124 = Long.valueOf(v22 ^ 0x422403241637);
        // [invalid target] v22 ^ 0x422403241637[0] = /*value unresolved*/ null;
                    v46 = jx.a(v22 ^ 0x422403241637);
                    // label LABEL_48:
                    if ((v22 > 0x12DC2D1ABC57C5B6) || (v46 == 0)) {
                        return;
                    }
                    if (((int)(NativeSupport.raw(32555, v309))) != 0) {
                        // label LABEL_51:
                        v48 = env;
                        v49 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_137;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_137;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_137;
                        }
                        v53 = Integer.valueOf();
                        v49[0] = v53;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_137;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_137;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_137;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_137;
                        }
                        v57 = Long.valueOf();
                        v49[1] = v57;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_137;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_137;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_137;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_137;
                        }
                        v61 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_137;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_137;
                        }
                        if (pG.class == 0) {
                            // goto LABEL_137;
                        }
                        if (self.y == 0) {
                            // goto LABEL_137;
                        }
                        if (arg0[0] != 0) {
                            return;
                            // goto LABEL_137;
                        }
                        v152 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_137;
                        // goto LABEL_295;
                        // label LABEL_168:
                        v130 = NativeSupport.raw(a1);
                        // goto LABEL_169;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_137;
                    }
                    if (lookup == 0) {
                        // goto LABEL_137;
                    }
                    v129 = Object.lookup();
                    // goto LABEL_137;
                    v48 = env;
                    if (Class.class == 0) {
                        // goto LABEL_168;
                    }
                    v135 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v48 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_168;
                    }
                    NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
                    v48 = env;
                    if (String.class == 0) {
                        // goto LABEL_168;
                    }
                    NativeSupport.raw(a1, v135, 1, String.class);
                    v48 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_168;
                    }
                    NativeSupport.raw(a1, v135, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_137;
                    }
                    v142 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    // goto LABEL_137;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_137;
                    }
                    v144 = env;
                    if (self.findStatic == 0) {
                        v130 = NativeSupport.raw(a1);
                        // goto LABEL_169;
                    }
                    v301 = NativeSupport.raw(a1, "a");
                    v313 = v129.findStatic();
                    // goto LABEL_137;
                    v48 = env;
                    if (Class.class == 0) {
                        // goto LABEL_168;
                    }
                    v148 = NativeSupport.raw(a1, 2, Class.class, 0, v301, v142, MethodHandles.Lookup.class);
                    v152 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_295;
                    }
                    v153 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v154 = env;
                    NativeSupport.raw(a1, v148, 0, v153);
                    v152 = env;
                    v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v148[1] = v158;
                    if (MethodType.class == 0) {
                        // goto LABEL_137;
                    }
                    v160 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    v48 = env;
                    if (Object.class == 0) {
                        // goto LABEL_168;
                    }
                    v162 = NativeSupport.raw(a1, 3, Object.class, 0, v148);
                    v162[0] = v129;
                    v162[1] = "q";
                    v162[2] = v160;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_137;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_137;
                    }
                    v309 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_137;
                    }
                    v309 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    v168 = NewGlobalRef(v309);
                    v309 = sub_46EF4360ED20(a1, 32555, v168);
                    // goto LABEL_51;
                    // label LABEL_295:
                    v130 = NativeSupport.raw(a1);
                    // label LABEL_169:
                    v171 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v130, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(32556, v309))) == 0) {
                                v187 = Object.lookup();
                                return;
                                v189 = new Class[3];
                                v189[0] = MethodHandles.Lookup.class;
                                v189[1] = String.class;
                                v189[2] = MethodType.class;
                                v196 = MethodType.methodType();
                                return;
                                v187.findStatic();
                                return;
                                v201 = new Class[3];
                                v201[0] = Object.class;
                                v201[1] = Long.TYPE;
                                v201[2] = Long.TYPE;
                                v210 = MethodType.methodType();
                                v212 = new Object[3];
                                v212[0] = v187;
                                v212[1] = "S";
                                v212[2] = v210;
                                v309 = InternalUtil.invokeMethodHandle();
                                v309 = InternalUtil.spreadOf();
                                v218 = NewGlobalRef(v309);
                                v309 = sub_46EF4360ED20(a1, 32556, v218);
                            }
                            v173 = new Object[3];
                            v173[0] = v130;
                            v178 = Long.valueOf();
                            v173[1] = v178;
                            v179 = Long.valueOf();
                            v173[2] = v179;
                            v183 = InternalUtil.invokeSpread();
                            if (v183 != 0) {
                                v184 = env;
                                // label LABEL_185:
                                NativeSupport.raw(a1);
                                return;
                            }
                            // goto LABEL_255;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v184 = env;
                    // goto LABEL_185;
                    // label LABEL_137:
                    v130 = NativeSupport.exceptionOccurred();
                    // goto LABEL_169;
                }
                if (((int)(NativeSupport.raw(32553, v309))) != 0) {
                    // label LABEL_104:
                    v103 = env;
                    v104 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Integer.class == 0) {
                        // goto LABEL_141;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_141;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_141;
                    }
                    v108 = Integer.valueOf();
                    v104[0] = v108;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_141;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_141;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_141;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_141;
                    }
                    v112 = Long.valueOf();
                    v104[1] = v112;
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
                    v116 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_141;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_141;
                    }
                    if (pG.class == 0) {
                        // goto LABEL_141;
                    }
                    if (self.y == 0) {
                        // goto LABEL_141;
                    }
                    if (arg0[0] != 0) {
                        // goto LABEL_122;
                        // goto LABEL_141;
                    }
                    v233 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_141;
                    // goto LABEL_296;
                    // label LABEL_240:
                    v133 = NativeSupport.raw(a1);
                    // goto LABEL_241;
                }
                if (Object.class == 0) {
                    // goto LABEL_141;
                }
                if (lookup == 0) {
                    // goto LABEL_141;
                }
                v132 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                if (CallSite.class == 0) {
                    // goto LABEL_141;
                }
                v103 = env;
                if (Class.class == 0) {
                    // goto LABEL_240;
                }
                v220 = NativeSupport.raw(a1, 3, Class.class, 0);
                v103 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_240;
                }
                NativeSupport.raw(a1, v220, 0, MethodHandles.Lookup.class);
                v103 = env;
                if (String.class == 0) {
                    // goto LABEL_240;
                }
                NativeSupport.raw(a1, v220, 1, String.class);
                v103 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_240;
                }
                NativeSupport.raw(a1, v220, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_141;
                }
                v226 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                if (jx.class == 0) {
                    // goto LABEL_141;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_141;
                }
                v228 = env;
                if (self.findStatic == 0) {
                    v133 = NativeSupport.raw(a1);
                    // goto LABEL_241;
                }
                v304 = NativeSupport.raw(a1, "a");
                v312 = v132.findStatic();
                // goto LABEL_141;
                v103 = env;
                if (Class.class == 0) {
                    // goto LABEL_240;
                }
                v230 = NativeSupport.raw(a1, 2, Class.class, 0, v304, v226, MethodHandles.Lookup.class, v309);
                v233 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_296;
                }
                v234 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v235 = env;
                NativeSupport.raw(a1, v230, 0, v234);
                v233 = env;
                v239 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v230[1] = v239;
                if (MethodType.class == 0) {
                    // goto LABEL_141;
                }
                v241 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                v103 = env;
                if (Object.class == 0) {
                    // goto LABEL_240;
                }
                v243 = NativeSupport.raw(a1, 3, Object.class, 0, v230);
                v243[0] = v132;
                v243[1] = "q";
                v243[2] = v241;
                if (InternalUtil.class == 0) {
                    // goto LABEL_141;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_141;
                }
                v309 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_141;
                }
                v309 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                v249 = NewGlobalRef(v309);
                v309 = sub_46EF4360ED20(a1, 32553, v249);
                // goto LABEL_104;
                // label LABEL_296:
                v133 = NativeSupport.raw(a1);
                // label LABEL_241:
                v252 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v133, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(32554, v309))) == 0) {
                            v267 = Object.lookup();
                            return;
                            v269 = new Class[3];
                            v269[0] = MethodHandles.Lookup.class;
                            v269[1] = String.class;
                            v269[2] = MethodType.class;
                            v276 = MethodType.methodType();
                            return;
                            v267.findStatic();
                            return;
                            v281 = new Class[3];
                            v281[0] = Object.class;
                            v281[1] = Long.TYPE;
                            v281[2] = Long.TYPE;
                            v290 = MethodType.methodType();
                            v292 = new Object[3];
                            v292[0] = v267;
                            v292[1] = "S";
                            v292[2] = v290;
                            v309 = InternalUtil.invokeMethodHandle();
                            v309 = InternalUtil.spreadOf();
                            v298 = NewGlobalRef(v309);
                            v309 = sub_46EF4360ED20(a1, 32554, v298);
                        }
                        v254 = new Object[3];
                        v254[0] = v133;
                        v259 = Long.valueOf();
                        v254[1] = v259;
                        v260 = Long.valueOf();
                        v254[2] = v260;
                        v264 = InternalUtil.invokeSpread();
                        if (v264 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_255;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v133);
                return;
                // label LABEL_141:
                v133 = NativeSupport.exceptionOccurred();
                // goto LABEL_241;
            }
        }
        // label LABEL_255:
        // label LABEL_256:
    }

    // native EA: 0x46ef3b8e3be0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String S(Object[] arg0) {
            byte v7;
            long v14;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v37;
            long v42;
            long v43;
            long v47;
            int v50;
            long v57;
            long v59;
            long v66;
            long v72;
            long v81;
            long v83;
            long v89;
            long v91;
            long v96;
            long v97;
            long v101;
            long v103;
            long v105;
            long v111;
            long v117;
            long v126;
            long v128;
            long v132;
            long v134;
            long v139;
            long v140;
            long v144;
            long v146;
            long v148;
            long v154;
            long v160;
            long v169;
            long v171;
            long v175;
            long v177;
            long v182;
            long v183;
            long v187;
            long v192;
            long v194;
            long v200;
            long v208;
            long v217;
            long v219;
            long v225;
            long v227;
            long v232;
            long v233;
            long v237;
            long v240;
            long v241;
            long v243;
            long v246;
            long v248;
            long v254;
            long v259;
            long v269;
            long v271;
            long v277;
            long v279;
            long v283;
            long v287;
            long v291;
            long v294;
            long v295;
            long v297;
            int v300;
            long v310;
            long v312;
            long v319;
            long v327;
            long v333;
            long v336;
            long v338;
            long v344;
            long v346;
            long v348;
            long v354;
            long v359;
            long v362;
            long v370;
            long v372;
            long v378;
            long v384;
            long v386;
            long v389;
            long v390;
            long v392;
            long v395;
            long v396;
            long v402;
            long v403;
            long v407;
            long v409;
            long v411;
            long v418;
            long v420;
            long v426;
            long v427;
            long v432;
            long v434;
            long v437;
            long v439;
            long v445;
            byte v446;
            long v447;
            long v449;
            long v450;
            long v454;
            long v456;
            long v457;
            long v460;
            long v464;
            long v466;
            long v472;
            long v473;
            long v478;
            long v480;
            long v483;
            long v485;
            long v491;
            byte v492;
            long v495;
            long v497;
            long v499;
            long v504;
            long v505;
            long v509;
            long v511;
            long v513;
            long v520;
            long v525;
            long v534;
            long v536;
            long v542;
            long v545;
            long v546;
            long v548;
            long v550;
            long v556;
            long v557;
            long v561;
            long v563;
            long v566;
            long v568;
            long v575;
            long v580;
            long v589;
            long v591;
            long v597;
            long v599;
            long v604;
            long v605;
            long v609;
            long v622;
            long v624;
            long v631;
            long v632;
            long v633;
            long v634;
            long v637;
            long v638;
            long v640;
            long v646;
            long v647;
            long v648;
            long v651;
            long v652;

        v634 = 0;
        if (arg0 == 0) {
            // goto LABEL_495;
        }
        if (arg0.length <= 0) {
            // goto LABEL_303;
        }
        if (Long.class == 0) {
            // goto LABEL_498;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_305:
            // goto LABEL_496;
        }
        if (Long.class == 0) {
            // goto LABEL_498;
        }
        if (self.longValue == 0) {
            // goto LABEL_498;
        }
        if (arg0[0] == 0) {
            // goto LABEL_495;
        }
        v633 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (jx.class == 0) {
            // goto LABEL_498;
        }
        if (jx.a == 0) {
            // goto LABEL_498;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        v14 = jx.a ^ v633;
        if (((int)(NativeSupport.raw(32557, v631))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            if (lookup == 0) {
                // goto LABEL_498;
            }
            v310 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            // goto LABEL_498;
            if (Class.class == 0) {
                // goto LABEL_498;
            }
            v312 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_498;
            }
            v312[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_498;
            }
            v312[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_498;
            }
            v312[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_498;
            }
            v319 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_498;
            }
            if (self.findStatic == 0) {
                // goto LABEL_498;
            }
            v310.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (Boolean.class == 0) {
                // goto LABEL_498;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_498;
            }
            if (Class.class == 0) {
                // goto LABEL_498;
            }
            v327 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_498;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_498;
            }
            v333 = GetStaticObjectField(Long.class);
            v327[0] = v333;
            v327[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_498;
            }
            v336 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            v338 = new Object[3];
            v338[0] = v310;
            v338[1] = "S";
            v338[2] = v336;
            if (InternalUtil.class == 0) {
                // goto LABEL_498;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_498;
            }
            v631 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_498;
            }
            v631 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            v344 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(a1, 32557, v344);
        }
        if (Object.class == 0) {
            // goto LABEL_498;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_498;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_498;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_498;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_498;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (Boolean.class == 0) {
            // goto LABEL_498;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_498;
        }
        v632 = (int)(v27.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (StringBuilder.class == 0) {
            // goto LABEL_498;
        }
        v31 = new StringBuilder();
        if (v31 == 0) {
            // goto LABEL_498;
        }
        if (self. >= init>) {
            // goto LABEL_498;
        }
        if (v31 == 0) {
            // goto LABEL_495;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        v637 = v632;
        v633 = 1;
        if ((((int)v633) >= arg0.length) || (((int)v633) < 0)) {
            // label LABEL_303:
            // goto LABEL_496;
        }
        v632 = arg0[v633];
        if (Pg.class == 0) {
            // goto LABEL_498;
        }
        if ((v632 instanceof Pg) == 0) {
            // goto LABEL_305;
        }
        if (((int)(NativeSupport.raw(32558, v631))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            if (lookup == 0) {
                // goto LABEL_498;
            }
            v346 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            // goto LABEL_498;
            if (Class.class == 0) {
                // goto LABEL_498;
            }
            v348 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_498;
            }
            v348[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_498;
            }
            v348[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_498;
            }
            v348[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_498;
            }
            v354 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            // goto LABEL_498;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_498;
            }
            if (self.findStatic == 0) {
                // goto LABEL_498;
            }
            v346.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            // goto LABEL_498;
            if (Class.class == 0) {
                // goto LABEL_498;
            }
            v359 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            v362 = env;
            NativeSupport.raw(a1, v359, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_498;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_498;
            }
            v359[1] = Long.TYPE;
            v359[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_498;
            }
            v370 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            v372 = new Object[3];
            v372[0] = v346;
            v372[1] = "q";
            v372[2] = v370;
            if (InternalUtil.class == 0) {
                // goto LABEL_498;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_498;
            }
            v631 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_498;
            }
            v631 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            v378 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(a1, 32558, v378);
        }
        if (Object.class == 0) {
            // goto LABEL_498;
        }
        v37 = new Object[3];
        v37[0] = v632;
        if (Long.class == 0) {
            // goto LABEL_498;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_498;
        }
        v42 = Long.valueOf();
        v37[1] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        v43 = Long.valueOf();
        v37[2] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_498;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_498;
        }
        v47 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (List.class == 0) {
            // goto LABEL_498;
        }
        if (self.iterator == 0) {
            // goto LABEL_498;
        }
        if (v47 == 0) {
            // goto LABEL_495;
        }
        v632 = v47.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (Iterator.class == 0) {
            // goto LABEL_498;
        }
        v50 = -(v14 != 1);
        if (v14 >= 2) {
        }
        v652 = v14 ^ 0x55BC10D40ACCD546;
        while (1) {
            v646 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_498;
            }
            if (v632 == 0) {
                // goto LABEL_495;
            }
            v632 = (int)(v632.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (((int)v632) == 0) {
                // goto LABEL_362;
            }
            if (self.next == 0) {
                // goto LABEL_498;
            }
            if (v632 == 0) {
                // goto LABEL_604;
            }
            v632 = v632.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (bR.class == 0) {
                // goto LABEL_498;
            }
            if ((v632 instanceof bR) == 0) {
                // goto LABEL_605;
            }
            if (((int)v637) == 0) {
                // goto LABEL_372;
            }
            if (((int)(NativeSupport.raw(32559, v631))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                if (lookup == 0) {
                    // goto LABEL_498;
                }
                v57 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                // goto LABEL_498;
                if (Class.class == 0) {
                    // goto LABEL_498;
                }
                v59 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_498;
                }
                v59[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_498;
                }
                v59[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_498;
                }
                v59[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_498;
                }
                v66 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                // goto LABEL_498;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_498;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_498;
                }
                v638 = v57.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                // goto LABEL_498;
                if (Class.class == 0) {
                    // goto LABEL_498;
                }
                v72 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v72[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_498;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_498;
                }
                v72[1] = Long.TYPE;
                v72[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_498;
                }
                v81 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v83 = new Object[3];
                v83[0] = v57;
                v83[1] = "q";
                v83[2] = v81;
                if (InternalUtil.class == 0) {
                    // goto LABEL_498;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_498;
                }
                v631 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_498;
                }
                v631 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                v89 = NewGlobalRef(v631);
                v631 = sub_46EF4360ED20(a1, 32559, v89);
            }
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            v91 = new Object[3];
            v91[0] = v632;
            if (Long.class == 0) {
                // goto LABEL_498;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_498;
            }
            v96 = Long.valueOf();
            v91[1] = v96;
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            v97 = Long.valueOf();
            v91[2] = v97;
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_498;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_498;
            }
            v101 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (((int)(NativeSupport.raw(32560, v631))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                if (lookup == 0) {
                    // goto LABEL_498;
                }
                v103 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                // goto LABEL_498;
                if (Class.class == 0) {
                    // goto LABEL_498;
                }
                v105 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_498;
                }
                v105[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_498;
                }
                v105[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_498;
                }
                v105[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_498;
                }
                v111 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                // goto LABEL_498;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_498;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_498;
                }
                v640 = v103.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                // goto LABEL_498;
                if (Class.class == 0) {
                    // goto LABEL_498;
                }
                v117 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v117[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_498;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_498;
                }
                v117[1] = Long.TYPE;
                v117[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_498;
                }
                v126 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v128 = new Object[3];
                v128[0] = v103;
                v128[1] = "q";
                v128[2] = v126;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_498;
                }
                v631 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_498;
                }
                v631 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                v132 = NewGlobalRef(v631);
                v631 = sub_46EF4360ED20(a1, 32560, v132);
            }
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            v134 = new Object[3];
            v134[0] = v101;
            if (Long.class == 0) {
                // goto LABEL_498;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_498;
            }
            v139 = Long.valueOf();
            v134[1] = v139;
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            v140 = Long.valueOf();
            v134[2] = v140;
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_498;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_498;
            }
            v144 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (((int)(NativeSupport.raw(32561, v631))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                if (lookup == 0) {
                    // goto LABEL_498;
                }
                v146 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                // goto LABEL_498;
                if (Class.class == 0) {
                    // goto LABEL_498;
                }
                v148 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_498;
                }
                v148[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_498;
                }
                v148[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_498;
                }
                v148[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_498;
                }
                v154 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                // goto LABEL_498;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_498;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_498;
                }
                v640 = v146.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                // goto LABEL_498;
                if (Class.class == 0) {
                    // goto LABEL_498;
                }
                v160 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v160[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_498;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_498;
                }
                v160[1] = Long.TYPE;
                v160[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_498;
                }
                v169 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v171 = new Object[3];
                v171[0] = v146;
                v171[1] = "q";
                v171[2] = v169;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_498;
                }
                v631 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_498;
                }
                v631 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                v175 = NewGlobalRef(v631);
                v631 = sub_46EF4360ED20(a1, 32561, v175);
            }
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            v177 = new Object[3];
            v177[0] = v144;
            if (Long.class == 0) {
                // goto LABEL_498;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_498;
            }
            v182 = Long.valueOf();
            v177[1] = v182;
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            v183 = Long.valueOf();
            v177[2] = v183;
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_498;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_498;
            }
            v187 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (r.class == 0) {
                // goto LABEL_498;
            }
            if (r.m == 0) {
                // goto LABEL_498;
            }
            v632 = r.m(v187);
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            v632 = v637;
            if (((int)(NativeSupport.raw(32562, v631))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                if (lookup == 0) {
                    // goto LABEL_498;
                }
                v192 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                // goto LABEL_498;
                if (Class.class == 0) {
                    // goto LABEL_498;
                }
                v194 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_498;
                }
                v194[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_498;
                }
                v194[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_498;
                }
                v194[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_498;
                }
                v200 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                // goto LABEL_498;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_498;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_498;
                }
                v640 = v192.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (Integer.class == 0) {
                    // goto LABEL_498;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_498;
                }
                if (Class.class == 0) {
                    // goto LABEL_498;
                }
                v208 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v208[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_498;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_498;
                }
                v208[1] = Long.TYPE;
                v208[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_498;
                }
                v217 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v219 = new Object[3];
                v219[0] = v192;
                v219[1] = "q";
                v219[2] = v217;
                if (InternalUtil.class == 0) {
                    // goto LABEL_498;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_498;
                }
                v631 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_498;
                }
                v631 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                v225 = NewGlobalRef(v631);
                v631 = sub_46EF4360ED20(a1, 32562, v225);
            }
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            v227 = new Object[3];
            v227[0] = v632;
            if (Long.class == 0) {
                // goto LABEL_498;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_498;
            }
            v232 = Long.valueOf();
            v227[1] = v232;
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            v233 = Long.valueOf();
            v227[2] = v233;
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_498;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_498;
            }
            v237 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (Integer.class == 0) {
                // goto LABEL_498;
            }
            if (self.intValue == 0) {
                // goto LABEL_498;
            }
            v633 = v237.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            v638 = v633;
            v633 = __PAIR64__((int)(v14 >>> 32), 1);
            if (v14 > 0) {
                break;
            }
            if (((int)v632) == 0) {
                // label LABEL_362:
                if (v14 < 0) {
                    // goto LABEL_372;
                }
                v633 = v637;
                if (((int)v637) == 0) {
                    // label LABEL_373:
                    if (StringBuilder.class == 0) {
                        // goto LABEL_498;
                    }
                    if (self.toString == 0) {
                        // goto LABEL_498;
                    }
                    if (v31 == 0) {
                        // goto LABEL_495;
                    }
                    v632 = v31.toString();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_498;
                    }
                    // goto LABEL_377;
                }
                if (StringBuilder.class != 0) {
                    if (self.isEmpty == 0) {
                        // goto LABEL_385;
                    }
                    if (v632 != 0) {
                        v632 = (int)(v632.isEmpty());
                        if (((int)v632) != 0) {
                            // label LABEL_377:
                            if (0 != 0) {
                                PopLocalFrame(0);
                            }
                            return null;
                        }
                        // label LABEL_372:
                        // goto LABEL_373;
                        // label LABEL_385:
                        v390 = NativeSupport.exceptionOccurred();
                    } else {
                        v389 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_385;
                        v390 = NativeSupport.raw(a1);
                    }
                    v392 = env;
                    if (Pl.class == 0) {
                        // label LABEL_440:
                        NativeSupport.raw(a1);
                        // label LABEL_441:
                        // goto LABEL_432;
                    }
                    if ((NativeSupport.raw(a1, v390, Pl.class)) != 0) {
                        // label LABEL_388:
                        if (((int)(NativeSupport.raw(32568, v631))) != 0) {
                            // goto LABEL_389;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_478;
                        }
                        if (lookup == 0) {
                            // goto LABEL_478;
                        }
                        v409 = Object.lookup();
                        // goto LABEL_478;
                        v395 = env;
                        if (Class.class == 0) {
                            // goto LABEL_434;
                        }
                        v411 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v395 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_434;
                        }
                        NativeSupport.raw(a1, v411, 0, MethodHandles.Lookup.class);
                        v395 = env;
                        if (String.class == 0) {
                            // goto LABEL_434;
                        }
                        NativeSupport.raw(a1, v411, 1, String.class);
                        v395 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_434;
                        }
                        NativeSupport.raw(a1, v411, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_478;
                        }
                        v418 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_478;
                        }
                        // goto LABEL_478;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_478;
                        }
                        v420 = env;
                        if (self.findStatic == 0) {
                            v447 = NativeSupport.raw(a1);
                            // goto LABEL_479;
                        }
                        v622 = NativeSupport.raw(a1, "c");
                        v637 = v409.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_478;
                        }
                        v426 = env;
                        if (Class.class == 0) {
                            // goto LABEL_531;
                        }
                        v427 = NativeSupport.raw(a1, 3, Class.class, 0, v622, v418, MethodHandles.Lookup.class);
                        v426 = env;
                        if (Object.class == 0) {
                            // goto LABEL_531;
                        }
                        NativeSupport.raw(a1, v427, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_429;
                        }
                        v432 = env;
                        if (Long.TYPE != 0) {
                            v434 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v427[1] = v434;
                            v427[2] = Long.TYPE;
                            if ((MethodType.class == 0) || (, v437 = MethodType.methodType(), NativeSupport.hasException())) {
                                // label LABEL_429:
                            } else {
                                v426 = env;
                                v439 = NativeSupport.raw(a1, 3, Object.class, 0, v427);
                                v439[0] = v409;
                                v439[1] = "S";
                                v439[2] = v437;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_429;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_429;
                                }
                                v631 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_429;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_429;
                                }
                                v631 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_429;
                                }
                                v545 = NewGlobalRef(v631);
                                v631 = sub_46EF4360ED20(a1, 32568, v545);
                                // label LABEL_389:
                                v395 = env;
                                v396 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v396[0] = v390;
                                v402 = Long.valueOf();
                                v396[1] = v402;
                                v403 = Long.valueOf();
                                v396[2] = v403;
                                v407 = InternalUtil.invokeSpread();
                                if (v407 != 0) {
                                    Throw();
                                    // goto LABEL_478;
                                }
                                v495 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_478;
                                v447 = NativeSupport.raw(a1);
                                // label LABEL_479:
                                v497 = env;
                                v446 = NativeSupport.raw(a1, v447, Pl.class);
                                // goto LABEL_481;
                                // label LABEL_607:
                                NativeSupport.raw(a1);
                                // goto LABEL_432;
                                // label LABEL_478:
                                v447 = NativeSupport.exceptionOccurred();
                                // goto LABEL_479;
                                // label LABEL_434:
                                v447 = NativeSupport.raw(a1);
                                // goto LABEL_479;
                                // label LABEL_531:
                                v445 = NativeSupport.raw(a1);
                            }
                        } else {
                            v445 = NativeSupport.raw(a1);
                        }
                        if ((v445 instanceof Pl) != 0) {
                            // label LABEL_483:
                            if (((int)(NativeSupport.raw(32569, v631))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_498;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_498;
                                }
                                v511 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_498;
                                }
                                // goto LABEL_498;
                                if (Class.class == 0) {
                                    // goto LABEL_498;
                                }
                                v513 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_498;
                                }
                                v513[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_498;
                                }
                                v513[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_498;
                                }
                                v513[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_498;
                                }
                                v520 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_498;
                                }
                                // goto LABEL_498;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_498;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_498;
                                }
                                v511.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_498;
                                }
                                // goto LABEL_498;
                                if (Class.class == 0) {
                                    // goto LABEL_498;
                                }
                                v525 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_498;
                                }
                                v525[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_498;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_498;
                                }
                                v525[1] = Long.TYPE;
                                v525[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_498;
                                }
                                v534 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_498;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_498;
                                }
                                v536 = new Object[3];
                                v536[0] = v511;
                                v536[1] = "S";
                                v536[2] = v534;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_498;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_498;
                                }
                                v631 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_498;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_498;
                                }
                                v631 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_498;
                                }
                                v542 = NewGlobalRef(v631);
                                v631 = sub_46EF4360ED20(a1, 32569, v542);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_498;
                            }
                            v499 = new Object[3];
                            v499[0] = v445;
                            if (Long.class == 0) {
                                // goto LABEL_498;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_498;
                            }
                            v504 = Long.valueOf();
                            v499[1] = v504;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_498;
                            }
                            v505 = Long.valueOf();
                            v499[2] = v505;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_498;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_498;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_498;
                            }
                            v509 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_498;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_498;
                            }
                            if (v509 != 0) {
                                // label LABEL_494:
                                Throw();
                                // goto LABEL_498;
                            }
                            // label LABEL_495:
                            // label LABEL_496:
                            // goto LABEL_497;
                            // goto LABEL_498;
                        }
                        // label LABEL_556:
                        Throw(v445);
                        // goto LABEL_498;
                        // label LABEL_537:
                        v384 = NativeSupport.exceptionOccurred();
                        // goto LABEL_441;
                    }
                    v446 = v384 instanceof Pl;
                    // label LABEL_481:
                    if (v446 == 0) {
                        // goto LABEL_432;
                    }
                } else {
                    v384 = NativeSupport.exceptionOccurred();
                    v386 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // label LABEL_432:
                        Throw(v384);
                        // goto LABEL_498;
                    }
                    if ((NativeSupport.raw(a1, v384, Pl.class)) != 0) {
                        // goto LABEL_388;
                    }
                    if ((v384 instanceof Pl) == 0) {
                        // goto LABEL_432;
                    }
                }
                // goto LABEL_483;
            }
            // label LABEL_298:
            if (((int)v646) >= 0xFF) {
            } else {
                v300 = v646 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_498;
            }
        }
        if ((((int)v632) == 0) || (, v633 = __PAIR64__((int)(v14 >>> 32), 1), 1 == 0)) {
            // label LABEL_297:
            // goto LABEL_298;
        }
        if (StringBuilder.class == 0) {
            // goto LABEL_438;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_438;
        }
        if (v632 == 0) {
            v449 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_438:
                v450 = NativeSupport.exceptionOccurred();
            } else {
                v450 = NativeSupport.raw(a1);
            }
            v392 = env;
            if (Pl.class == 0) {
                // goto LABEL_440;
            }
            if ((NativeSupport.raw(a1, v450, Pl.class)) == 0) {
                v492 = v450 instanceof Pl;
                // label LABEL_563:
                if (v492 == 0) {
                    // goto LABEL_432;
                }
                // goto LABEL_565;
            }
            if (((int)(NativeSupport.raw(32563, v631))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_560;
                }
                if (lookup == 0) {
                    // goto LABEL_560;
                }
                v454 = Object.lookup();
                // goto LABEL_560;
                v456 = env;
                if (Class.class == 0) {
                    // goto LABEL_557;
                }
                v457 = NativeSupport.raw(a1, 3, Class.class, 0);
                v456 = env;
                // label LABEL_557:
                v546 = NativeSupport.raw(a1);
                // goto LABEL_561;
                NativeSupport.raw(a1, v457, 2, v460);
                if (methodType == 0) {
                    // goto LABEL_560;
                }
                v464 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_560;
                }
                // goto LABEL_560;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_560;
                }
                v466 = env;
                if (self.findStatic == 0) {
                    v546 = NativeSupport.raw(a1);
                    // label LABEL_561:
                    v497 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_607;
                    }
                    v492 = NativeSupport.raw(a1, v546, Pl.class);
                    // goto LABEL_563;
                }
                v624 = NativeSupport.raw(a1, "c");
                v637 = v454.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_560:
                    v546 = NativeSupport.exceptionOccurred();
                    // goto LABEL_561;
                }
                if (Pl.class == 0) {
                    // goto LABEL_537;
                }
                v472 = env;
                if (Class.class == 0) {
                    // goto LABEL_472;
                }
                v473 = NativeSupport.raw(a1, 3, Class.class, 0, v624, v464, MethodHandles.Lookup.class);
                v472 = env;
                if (Object.class == 0) {
                    // goto LABEL_472;
                }
                NativeSupport.raw(a1, v473, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_471;
                }
                v478 = env;
                if (Long.TYPE == 0) {
                    v491 = NativeSupport.raw(a1);
                    // goto LABEL_539;
                }
                v480 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v473[1] = v480;
                v473[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_471;
                }
                v483 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_471;
                }
                v472 = env;
                if (Object.class == 0) {
                    // label LABEL_472:
                    v491 = NativeSupport.raw(a1);
                    // goto LABEL_539;
                }
                v485 = NativeSupport.raw(a1, 3, Object.class, 0, v473);
                v485[0] = v454;
                v485[1] = "S";
                v485[2] = v483;
                // label LABEL_471:
                v491 = NativeSupport.exceptionOccurred();
                // label LABEL_539:
                if ((v491 instanceof Pl) == 0) {
                    // goto LABEL_556;
                }
                // label LABEL_565:
                if (((int)(NativeSupport.raw(32565, v631))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_498;
                    }
                    if (lookup == 0) {
                        // goto LABEL_498;
                    }
                    v566 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_498;
                    }
                    // goto LABEL_498;
                    if (Class.class == 0) {
                        // goto LABEL_498;
                    }
                    v568 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_498;
                    }
                    v568[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_498;
                    }
                    v568[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_498;
                    }
                    v568[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_498;
                    }
                    v575 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_498;
                    }
                    // goto LABEL_498;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_498;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_498;
                    }
                    v566.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_498;
                    }
                    // goto LABEL_498;
                    if (Class.class == 0) {
                        // goto LABEL_498;
                    }
                    v580 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_498;
                    }
                    v580[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_498;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_498;
                    }
                    v580[1] = Long.TYPE;
                    v580[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_498;
                    }
                    v589 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_498;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_498;
                    }
                    v591 = new Object[3];
                    v591[0] = v566;
                    v591[1] = "S";
                    v591[2] = v589;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_498;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_498;
                    }
                    v631 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_498;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_498;
                    }
                    v631 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_498;
                    }
                    v597 = NewGlobalRef(v631);
                    v631 = sub_46EF4360ED20(a1, 32565, v597);
                }
                if (Object.class == 0) {
                    // goto LABEL_498;
                }
                v599 = new Object[3];
                v599[0] = v491;
                if (Long.class == 0) {
                    // goto LABEL_498;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_498;
                }
                v604 = Long.valueOf();
                v599[1] = v604;
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                v605 = Long.valueOf();
                v599[2] = v605;
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_498;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_498;
                }
                v609 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
                if (v609 == 0) {
                    // label LABEL_604:
                    // label LABEL_605:
                    // goto LABEL_497;
                    // goto LABEL_498;
                }
                // goto LABEL_494;
                v548 = NewGlobalRef(v631);
                v631 = sub_46EF4360ED20(a1, 32563, v548);
            }
            v456 = env;
            v550 = NativeSupport.raw(a1, 3, Object.class, 0);
            v550[0] = v609;
            v556 = Long.valueOf();
            v550[1] = v556;
            v557 = Long.valueOf();
            v550[2] = v557;
            v561 = InternalUtil.invokeSpread();
            if (v561 != 0) {
                Throw();
            } else {
                // label LABEL_558:
                v563 = env;
                if (NullPointerException.class == 0) {
                    v546 = NativeSupport.raw(a1);
                    // goto LABEL_561;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_560;
            // goto LABEL_557;
        }
        v632 = (int)(v561.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_438;
        }
        if (((int)v632) == 0) {
            if (((int)(NativeSupport.raw(32564, v648))) != 0) {
            } else {
                __rdtsc();
                v241 = NativeSupport.newString(&10);
                if (String.class == 0) {
                    // goto LABEL_560;
                }
                if (self.intern == 0) {
                    // goto LABEL_560;
                }
                v648 = v241.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_560;
                }
                v243 = NewGlobalRef(v648);
                v240 = sub_46EF4360ED20(a1, 32564, v243);
            }
            if (StringBuilder.class == 0) {
                // goto LABEL_560;
            }
            if (self.append == 0) {
                // goto LABEL_560;
            }
            if (v31 == 0) {
                // goto LABEL_558;
            }
            v632 = v31.append(v240);
            if (NativeSupport.hasException()) {
                // goto LABEL_560;
            }
        }
        v633 = 6345;
        if (((int)(NativeSupport.raw(32566, v631))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            if (lookup == 0) {
                // goto LABEL_498;
            }
            v246 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            // goto LABEL_498;
            if (Class.class == 0) {
                // goto LABEL_498;
            }
            v248 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_498;
            }
            v248[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_498;
            }
            v248[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_498;
            }
            v248[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_498;
            }
            v254 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            // goto LABEL_498;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_498;
            }
            if (self.findStatic == 0) {
                // goto LABEL_498;
            }
            v651 = v246.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            // goto LABEL_498;
            if (Class.class == 0) {
                // goto LABEL_498;
            }
            v259 = new Class[2];
            if (Integer.class == 0) {
                // goto LABEL_498;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_498;
            }
            v259[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_498;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_498;
            }
            v259[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_498;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (Object.class == 0) {
                // goto LABEL_498;
            }
            v271 = new Object[3];
            v271[0] = v246;
            v271[1] = "q";
            v271[2] = v269;
            if (InternalUtil.class == 0) {
                // goto LABEL_498;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_498;
            }
            v631 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_498;
            }
            v631 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            v277 = NewGlobalRef(v631);
            v631 = sub_46EF4360ED20(a1, 32566, v277);
        }
        if (Object.class == 0) {
            // goto LABEL_498;
        }
        v279 = new Object[2];
        if (Integer.class == 0) {
            // goto LABEL_498;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_498;
        }
        v283 = Integer.valueOf();
        v279[0] = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (Long.class == 0) {
            // goto LABEL_498;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_498;
        }
        v287 = Long.valueOf();
        v279[1] = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_498;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_498;
        }
        v291 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (StringBuilder.class == 0) {
            // goto LABEL_498;
        }
        if (self.append == 0) {
            // goto LABEL_498;
        }
        if (v31 == 0) {
            // goto LABEL_604;
        }
        v632 = v31.append(v291);
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (v632 == 0) {
            // goto LABEL_604;
        }
        v632 = v632.append(v632);
        if (NativeSupport.hasException()) {
            // goto LABEL_498;
        }
        if (((int)(NativeSupport.raw(32567, v647))) != 0) {
        } else {
            __rdtsc();
            v295 = NativeSupport.newString(&32);
            if (String.class == 0) {
                // goto LABEL_498;
            }
            if (self.intern == 0) {
                // goto LABEL_498;
            }
            v647 = v295.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            v297 = NewGlobalRef(v647);
            v294 = sub_46EF4360ED20(a1, 32567, v297);
        }
        if (StringBuilder.class == 0) {
            // goto LABEL_498;
        }
        if (self.append == 0) {
            // goto LABEL_498;
        }
        if (v632 == 0) {
            // goto LABEL_604;
        }
        v632 = v632.append(v294);
        v633 = v638;
        if (v632 != 0) {
            v632 = v632.append(v633);
            if (NativeSupport.hasException()) {
                // goto LABEL_498;
            }
            // goto LABEL_297;
        }
        if (NullPointerException.class == 0) {
            // goto LABEL_498;
        }
        // label LABEL_497:
        // label LABEL_498:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b8eb080  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String a(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v30;
            byte v36;
            int v43;
            long v54;
            long v56;
            int v59;
            long v64;
            long v66;
            long v73;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v101;
            long v103;
            long v106;
            long v107;
            long v111;
            long v112;
            long v118;
            long v119;
            long v123;
            long v125;
            long v127;
            long v134;
            long v136;
            long v141;
            long v142;
            long v147;
            long v149;
            long v152;
            long v154;
            long v160;
            byte v161;
            long v162;
            long v164;
            long v166;
            long v168;
            long v173;
            long v174;
            long v178;
            long v181;
            long v183;
            long v190;
            long v195;
            long v204;
            long v206;
            long v212;
            long v216;
            long v217;
            long v221;
            long v222;
            long v228;
            long v229;
            long v233;
            byte v234;
            long v236;
            long v237;
            long v239;
            long v242;
            long v246;
            long v248;
            long v254;
            long v255;
            long v260;
            long v262;
            long v265;
            long v267;
            long v273;
            long v276;
            long v278;
            long v285;
            long v290;
            long v299;
            long v301;
            long v309;
            long v311;
            long v313;
            long v315;
            long v318;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v330;
            int v331;
            long v338;

        v325 = 0;
        if (arg0 == 0) {
            // label LABEL_203:
            // label LABEL_204:
            // goto LABEL_206;
        }
        if (arg0.length <= 0) {
            // goto LABEL_81;
        }
        if (Long.class == 0) {
            // goto LABEL_206;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_82;
        }
        if (Long.class == 0) {
            // goto LABEL_206;
        }
        if (self.longValue == 0) {
            // goto LABEL_206;
        }
        if (arg0[0] == 0) {
            // goto LABEL_203;
        }
        v324 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        if (jx.class == 0) {
            // goto LABEL_206;
        }
        if (jx.a == 0) {
            // goto LABEL_206;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        v14 = jx.a ^ v324;
        if (((int)(NativeSupport.raw(32570, v326))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_206;
            }
            if (lookup == 0) {
                // goto LABEL_206;
            }
            v64 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            // goto LABEL_206;
            if (Class.class == 0) {
                // goto LABEL_206;
            }
            v66 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_206;
            }
            v66[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_206;
            }
            v66[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_206;
            }
            v66[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_206;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_206;
            }
            if (self.findStatic == 0) {
                // goto LABEL_206;
            }
            v64.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (Boolean.class == 0) {
                // goto LABEL_206;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_206;
            }
            if (Class.class == 0) {
                // goto LABEL_206;
            }
            v81 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_206;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_206;
            }
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_206;
            }
            v90 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (Object.class == 0) {
                // goto LABEL_206;
            }
            v92 = new Object[3];
            v92[0] = v64;
            v92[1] = "S";
            v92[2] = v90;
            if (InternalUtil.class == 0) {
                // goto LABEL_206;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_206;
            }
            v326 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_206;
            }
            v326 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            v98 = NewGlobalRef(v326);
            v326 = sub_46EF4360ED20(a1, 32570, v98);
        }
        if (Object.class == 0) {
            // goto LABEL_206;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_206;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_206;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_206;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_206;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        if (Boolean.class == 0) {
            // goto LABEL_206;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_206;
        }
        v323 = (int)(v26.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        if (StringBuilder.class == 0) {
            // goto LABEL_206;
        }
        v30 = new StringBuilder();
        if (v30 == 0) {
            // goto LABEL_206;
        }
        if (self. >= init>) {
            // goto LABEL_206;
        }
        if (v30 == 0) {
            // goto LABEL_203;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        v324 = 1;
        if ((((int)v324) >= arg0.length) || (((int)v324) < 0)) {
            // label LABEL_81:
            // goto LABEL_204;
        }
        v323 = arg0[v324];
        if (Pg.class == 0) {
            // goto LABEL_206;
        }
        v36 = v323 instanceof Pg;
        if (v36 == 0) {
            // label LABEL_82:
            // label LABEL_83:
            // goto LABEL_204;
        }
        if (xM.class == 0) {
            // goto LABEL_206;
        }
        if (xM.B == 0) {
            // goto LABEL_206;
        }
        v323 = xM.B(v323);
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        if (List.class == 0) {
            // goto LABEL_206;
        }
        if (self.iterator == 0) {
            // goto LABEL_206;
        }
        if (v323 == 0) {
            // goto LABEL_203;
        }
        v323 = v323.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_206;
        }
        if (Iterator.class == 0) {
            // goto LABEL_206;
        }
        v331 = v14 != 0;
        v43 = -v331;
        if (v14 < 0) {
        }
        v327 = 1;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_206;
            }
            if (v323 == 0) {
                // goto LABEL_203;
            }
            v323 = (int)(v323.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (((int)v323) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_206;
            }
            if (v323 == 0) {
                // goto LABEL_203;
            }
            v323 = v323.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_206;
            }
            if (String.class == 0) {
                // goto LABEL_206;
            }
            if ((v323 instanceof String) == 0) {
                // goto LABEL_83;
            }
            v323 = v323;
            v324 = (int)v327;
            if (v14 >= 0) {
                if (v323 == 0) {
                    v324 = __PAIR64__((int)(v14 >>> 32), v331);
                    if (StringBuilder.class == 0) {
                        v101 = NativeSupport.exceptionOccurred();
                        v103 = env;
                        if ((NativeSupport.raw(a1, v101, Pl.class)) != 0) {
                            // goto LABEL_138;
                        }
                        if ((v101 instanceof Pl) != 0) {
                            // goto LABEL_190;
                        }
                        // goto LABEL_326;
                        // goto LABEL_257;
                    }
                    if (self.isEmpty == 0) {
                        // goto LABEL_135;
                    }
                    if (v30 == 0) {
                        v106 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_135:
                            v107 = NativeSupport.exceptionOccurred();
                        } else {
                            v107 = NativeSupport.raw(a1);
                        }
                        v103 = env;
                        if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                            v161 = v107 instanceof Pl;
                            // goto LABEL_189;
                        }
                        // label LABEL_138:
                        if (((int)(NativeSupport.raw(32574, v326))) != 0) {
                            // goto LABEL_139;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_186;
                        }
                        if (lookup == 0) {
                            // goto LABEL_186;
                        }
                        v125 = Object.lookup();
                        // goto LABEL_186;
                        v111 = env;
                        if (Class.class == 0) {
                            // goto LABEL_182;
                        }
                        v127 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v111 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_182;
                        }
                        NativeSupport.raw(a1, v127, 0, MethodHandles.Lookup.class);
                        v111 = env;
                        if (String.class == 0) {
                            // goto LABEL_182;
                        }
                        NativeSupport.raw(a1, v127, 1, String.class);
                        v111 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_182;
                        }
                        NativeSupport.raw(a1, v127, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_186;
                        }
                        v134 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_186;
                        }
                        // goto LABEL_186;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_186;
                        }
                        v136 = env;
                        if (self.findStatic == 0) {
                            v162 = NativeSupport.raw(a1);
                            // goto LABEL_187;
                        }
                        v315 = NativeSupport.raw(a1, "c");
                        v125.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_186;
                        }
                        v141 = env;
                        if (Class.class == 0) {
                            // goto LABEL_328;
                        }
                        v142 = NativeSupport.raw(a1, 3, Class.class, 0, v315, v134);
                        v141 = env;
                        if (Object.class == 0) {
                            // goto LABEL_328;
                        }
                        NativeSupport.raw(a1, v142, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_179;
                        }
                        v147 = env;
                        if (Long.TYPE != 0) {
                            v149 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v142[1] = v149;
                            v142[2] = Long.TYPE;
                            if ((MethodType.class == 0) || (, v152 = MethodType.methodType(), NativeSupport.hasException())) {
                                // label LABEL_179:
                            } else {
                                v141 = env;
                                v154 = NativeSupport.raw(a1, 3, Object.class, 0, v142);
                                v154[0] = v125;
                                v154[1] = "S";
                                v154[2] = v152;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_179;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_179;
                                }
                                v326 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_179;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_179;
                                }
                                v326 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_179;
                                }
                                v309 = NewGlobalRef(v326);
                                v326 = sub_46EF4360ED20(a1, 32574, v309);
                                // label LABEL_139:
                                v111 = env;
                                v112 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v112[0] = v107;
                                v118 = Long.valueOf();
                                v112[1] = v118;
                                v119 = Long.valueOf();
                                v112[2] = v119;
                                v123 = InternalUtil.invokeSpread();
                                if (v123 != 0) {
                                    Throw();
                                    // goto LABEL_186;
                                }
                                // label LABEL_184:
                                v164 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_186;
                                v162 = NativeSupport.raw(a1);
                                // label LABEL_187:
                                v166 = env;
                                v161 = NativeSupport.raw(a1, v162, Pl.class);
                                // label LABEL_189:
                                if (v161 != 0) {
                                    // label LABEL_190:
                                    // goto LABEL_191;
                                }
                                // label LABEL_326:
                                Throw(v162);
                                // goto LABEL_206;
                                // label LABEL_325:
                                NativeSupport.raw(a1);
                                // goto LABEL_326;
                                // label LABEL_186:
                                v162 = NativeSupport.exceptionOccurred();
                                // goto LABEL_187;
                                // label LABEL_182:
                                v162 = NativeSupport.raw(a1);
                                // goto LABEL_187;
                                // label LABEL_328:
                                v160 = NativeSupport.raw(a1);
                            }
                        } else {
                            v160 = NativeSupport.raw(a1);
                        }
                        if ((v160 instanceof Pl) != 0) {
                            // label LABEL_191:
                            if (((int)(NativeSupport.raw(32577, v326))) != 0) {
                                // label LABEL_192:
                                v168 = new Object[3];
                                v168[0] = v160;
                                v173 = Long.valueOf();
                                v168[1] = v173;
                                v174 = Long.valueOf();
                                v168[2] = v174;
                                v178 = InternalUtil.invokeSpread();
                                if (v178 == 0) {
                                    // goto LABEL_203;
                                }
                                Throw();
                                // goto LABEL_206;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_206;
                            }
                            if (lookup == 0) {
                                // goto LABEL_206;
                            }
                            v181 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_206;
                            }
                            // goto LABEL_206;
                            if (Class.class == 0) {
                                // goto LABEL_206;
                            }
                            v183 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_206;
                            }
                            v183[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_206;
                            }
                            v183[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_206;
                            }
                            v183[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_206;
                            }
                            v190 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_206;
                            }
                            // goto LABEL_206;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_206;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_206;
                            }
                            v181.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_206;
                            }
                            // goto LABEL_206;
                            if (Class.class == 0) {
                                // goto LABEL_206;
                            }
                            v195 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_206;
                            }
                            v195[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_206;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_206;
                            }
                            v195[1] = Long.TYPE;
                            v195[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_206;
                            }
                            v204 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_206;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_206;
                            }
                            v206 = new Object[3];
                            v206[0] = v181;
                            v206[1] = "S";
                            v206[2] = v204;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_206;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_206;
                            }
                            v326 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_206;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_206;
                            }
                            v326 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_206;
                            }
                            v212 = NewGlobalRef(v326);
                            // label LABEL_324:
                            v326 = sub_46EF4360ED20(a1, 32577, v212);
                            // goto LABEL_192;
                        }
                        // label LABEL_341:
                        Throw(v160);
                        // goto LABEL_206;
                        // label LABEL_330:
                        v101 = NativeSupport.exceptionOccurred();
                        // label LABEL_258:
                        // goto LABEL_326;
                        // label LABEL_257:
                        NativeSupport.raw(a1);
                        // goto LABEL_258;
                    }
                    v323 = (int)(v178.isEmpty());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    if (((int)v323) == 0) {
                        if (((int)(NativeSupport.raw(32576, v330))) != 0) {
                        } else {
                            __rdtsc();
                            v338 = NativeSupport.newString(&10);
                            if (String.class == 0) {
                                // goto LABEL_186;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_186;
                            }
                            v330 = v338.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_186;
                            }
                            v56 = NewGlobalRef(v330);
                            v54 = sub_46EF4360ED20(a1, 32576, v56);
                        }
                        if (StringBuilder.class == 0) {
                            // goto LABEL_186;
                        }
                        if (self.append == 0) {
                            // goto LABEL_186;
                        }
                        if (v30 == 0) {
                            // goto LABEL_184;
                        }
                        v323 = v30.append(v54);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_186;
                        }
                    }
                    if (StringBuilder.class == 0) {
                        // goto LABEL_206;
                    }
                    if (self.append == 0) {
                        // goto LABEL_206;
                    }
                    if (v30 == 0) {
                        // goto LABEL_203;
                    }
                    v323 = v30.append(v323);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_206;
                    }
                }
                v323 = v323;
            }
            if (v323 != 0) {
                if (Pl.class < 0) {
                    v324 = v323;
                } else {
                    // label LABEL_121:
                }
                // label LABEL_123:
                if (StringBuilder.class == 0) {
                    // goto LABEL_206;
                }
                if (self.toString == 0) {
                    // goto LABEL_206;
                }
                if (v30 == 0) {
                    // goto LABEL_203;
                }
                v323 = v30.toString();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                // label LABEL_127:
                if (0 != 0) {
                    PopLocalFrame(v323);
                }
                return null;
            }
            if (0 >= 0xFF) {
            } else {
                v59 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_206;
            }
        }
        if (Pl.class >= 0) {
            // goto LABEL_121;
        }
        v324 = v323;
        if (v323 != 0) {
            // goto LABEL_123;
        }
        if (StringBuilder.class == 0) {
            // goto LABEL_240;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_240;
        }
        if (v30 != 0) {
            v323 = (int)(v30.isEmpty());
            if (((int)v323) == 0) {
                // goto LABEL_121;
            }
            // goto LABEL_127;
            // goto LABEL_240;
        }
        v216 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_240:
        v217 = NativeSupport.exceptionOccurred();
        // goto LABEL_241;
        v217 = NativeSupport.raw(a1);
        // label LABEL_241:
        v103 = env;
        if (Pl.class == 0) {
            // goto LABEL_257;
        }
        if ((NativeSupport.raw(a1, v217, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(32579, v326))) != 0) {
                // goto LABEL_244;
            }
            // label LABEL_263:
            v237 = NativeSupport.exceptionOccurred();
            // label LABEL_291:
            v166 = env;
            if (Pl.class == 0) {
                // goto LABEL_325;
            }
            v234 = NativeSupport.raw(a1, v237, Pl.class);
            // goto LABEL_293;
            v221 = env;
            if (Class.class == 0) {
                // goto LABEL_290;
            }
            v239 = NativeSupport.raw(a1, 3, Class.class, 0);
            v221 = env;
            // label LABEL_290:
            v237 = NativeSupport.raw(a1);
            // goto LABEL_291;
            NativeSupport.raw(a1, v239, 2, v242);
            if (methodType == 0) {
                // goto LABEL_263;
            }
            v246 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_263;
            }
            // goto LABEL_263;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_263;
            }
            v248 = env;
            if (self.findStatic == 0) {
                v237 = NativeSupport.raw(a1);
                // goto LABEL_291;
            }
            v318 = NativeSupport.raw(a1, "c");
            v327 = v236.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_263;
            }
            if (Pl.class == 0) {
                // goto LABEL_330;
            }
            v254 = env;
            v255 = NativeSupport.raw(a1, 3, Class.class, 0, v318, v246);
            v254 = env;
            NativeSupport.raw(a1, v255, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_289;
            }
            v260 = env;
            if (Long.TYPE == 0) {
                v273 = NativeSupport.raw(a1);
                // goto LABEL_339;
            }
            v262 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v255[1] = v262;
            v255[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_289;
            }
            v265 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_289;
            }
            v254 = env;
            v267 = NativeSupport.raw(a1, 3, Object.class, 0, v255);
            v267[0] = v236;
            v267[1] = "S";
            v267[2] = v265;
            v326 = InternalUtil.invokeMethodHandle();
            v326 = InternalUtil.spreadOf();
            v313 = NewGlobalRef(v326);
            v326 = sub_46EF4360ED20(a1, 32579, v313);
            // label LABEL_244:
            v221 = env;
            v222 = NativeSupport.raw(a1, 3, Object.class, 0);
            v222[0] = v217;
            v228 = Long.valueOf();
            v222[1] = v228;
            v229 = Long.valueOf();
            v222[2] = v229;
            v233 = InternalUtil.invokeSpread();
            if (v233 != 0) {
                Throw();
            } else {
                v311 = env;
                if (NullPointerException.class == 0) {
                    v237 = NativeSupport.raw(a1);
                    // goto LABEL_291;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_263;
            // goto LABEL_290;
            // label LABEL_289:
            v273 = NativeSupport.exceptionOccurred();
            // label LABEL_339:
            if ((v273 instanceof Pl) == 0) {
                // goto LABEL_341;
            }
            // goto LABEL_295;
            v273 = NativeSupport.raw(a1);
            // goto LABEL_339;
        }
        v234 = v237 instanceof Pl;
        // label LABEL_293:
        if (v234 == 0) {
            // goto LABEL_326;
        }
        // label LABEL_295:
        if (((int)(NativeSupport.raw(32580, v326))) != 0) {
            // goto LABEL_192;
        }
        v276 = Object.lookup();
        v278 = new Class[3];
        v278[0] = MethodHandles.Lookup.class;
        v278[1] = String.class;
        v278[2] = MethodType.class;
        v285 = MethodType.methodType();
        v276.findStatic();
        v290 = new Class[3];
        v290[0] = Object.class;
        v290[1] = Long.TYPE;
        v290[2] = Long.TYPE;
        v299 = MethodType.methodType();
        v301 = new Object[3];
        v301[0] = v276;
        v301[1] = "S";
        v301[2] = v299;
        v326 = InternalUtil.invokeMethodHandle();
        v326 = InternalUtil.spreadOf();
        v212 = NewGlobalRef(v326);
        // goto LABEL_324;
        // label LABEL_206:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b8eea90  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b8eeaa0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3b8ef230  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x64B;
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
        if (jx.class == 0) {
            // goto LABEL_186;
        }
        if (jx.c == 0) {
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
        if (jx.c == 0) {
            // goto LABEL_183;
        }
        v129 = jx.c.get(v9);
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
        if (jx.class == 0) {
            // goto LABEL_23;
        }
        if (jx.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (jx.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, jx.class, jx.d);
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
        if (((int)(NativeSupport.raw(32572, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 32572, v84);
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
        if (((int)(NativeSupport.raw(32573, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 32573, v108);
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
                    v129 = NativeSupport.raw(a1, jx.class, jx.d);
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
                                    if (jx.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= jx.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(32578, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 32578, v112);
                                    }
                                    if (jx.b[0] == 0) {
                                        break;
                                    }
                                    v129 = jx.b[0].getBytes(v106);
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
                                    v129 = jx.a(v129);
                                    if (jx.c == 0) {
                                        break;
                                    }
                                    v129 = jx.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(32575, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x78006A002F0061);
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
                v30 = sub_46EF4360ED20(a1, 32575, v58);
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

    // native EA: 0x46ef3b8f0f30  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3b8f1000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = jx.a(v67);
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

    // native EA: 0x46ef3b8f1b40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (jx.class == 0) {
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
        if (jx.class == 0) {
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
        if (((int)(NativeSupport.raw(32581, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 32581, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(32582, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 32582, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(32583, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 32583, v82);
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
            super.<init>(v89, jx.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3b8f2cf0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1758;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (jx.f == 0) {
            // goto LABEL_206;
        }
        v158 = jx.f.get(v9);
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
        if (jx.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= jx.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(jx.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(jx.e, v40, 2);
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
        if (jx.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = jx.g.get(v158);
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
            if (((int)(NativeSupport.raw(32584, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 32584, v119);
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
            if (((int)(NativeSupport.raw(32585, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 32585, v125);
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
                        if (((int)(NativeSupport.raw(32586, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x78006A002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 32586, v155);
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
            if (jx.class == 0) {
                // goto LABEL_185;
            }
            if (jx.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (jx.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, jx.class, jx.g);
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
        if (jx.f == 0) {
            // goto LABEL_206;
        }
        v158 = jx.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3b8f4fd0  ((IJIIJ)I)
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

    // native EA: 0x46ef3b8f50a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = jx.b(v73);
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

    // native EA: 0x46ef3b8f5ca0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (jx.class == 0) {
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
        if (((int)(NativeSupport.raw(32587, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 32587, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(32588, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 32588, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(32589, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 32589, v86);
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

    // native EA: 0x46ef3b8f6f10  ((JJ)I)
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
        if (jx.class == 0) {
            // goto LABEL_138;
        }
        if (jx.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jx.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= jx.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (jx.i[0] != 0) {
            // goto LABEL_7;
        }
        if (jx.class == 0) {
            // goto LABEL_138;
        }
        if (jx.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (jx.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= jx.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((jx.h[0] != 0) && ((jx.h[0] instanceof String) != 0)) {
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
                    v62 = ((-2) + ((v5 >> 35) & 0x7F)) + ((((-2) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = jx.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (jx.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = jx.h[0].toCharArray();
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
                        if (jx.class == 0) {
                            break;
                        }
                        if (jx.i == 0) {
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
                        if (jx.i == 0) {
                            // goto LABEL_135;
                        }
                        jx.i[(int)v6] = v50;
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

    // native EA: 0x46ef3b8f7dd0  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v39;
            long v41;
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
            long v75;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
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
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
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
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            Object[] v258 = new Object[3];
            Object[] v260 = new Object[4];
            Object[] v262 = new Object[4];
            Object[] v264 = new Object[5];
            Object[] v267 = new Object[5];
            Object[] v270 = new Object[5];
            Object[] v273 = new Object[7];
            Object[] v276 = new Object[6];
            Object[] v278 = new Object[6];
            Object[] v280 = new Object[5];
            Object[] v282 = new Object[8];
            Object[] v285 = new Object[4];
            Object[] v286 = new Object[4];
            Object[] v287 = new Object[6];
            Object[] v288 = new Object[6];
            Object[] v289 = new Object[6];
            Object[] v290 = new Object[6];
            Object[] v291 = new Object[6];
            Object[] v292 = new Object[6];
            Object[] v293 = new Object[6];
            Object[] v294 = new Object[6];
            Object[] v295 = new Object[6];
            Object[] v296 = new Object[11];

        if (((int)(NativeSupport.raw(32591, v205))) != 0) {
            if (jx.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x73005E00270021);
            v205 = v35.intern();
            v37 = NewGlobalRef(v205);
            v205 = sub_46EF4360ED20(env, 32591, v37);
            if (jx.h != 0) {
                // label LABEL_7:
                jx.h[0] = v205;
                if (((int)(NativeSupport.raw(32592, v204))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x66007800290063);
                    v204 = v39.intern();
                    v41 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(env, 32592, v41);
                }
                jx.h[1] = v204;
                if (((int)(NativeSupport.raw(32593, v203))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x2D005200050053);
                    v203 = v42.intern();
                    v44 = NewGlobalRef(v203);
                    v203 = sub_46EF4360ED20(env, 32593, v44);
                }
                jx.h[2] = v203;
                if (((int)(NativeSupport.raw(32594, v202))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x3E001E0025003B);
                    v202 = v45.intern();
                    v47 = NewGlobalRef(v202);
                    v202 = sub_46EF4360ED20(env, 32594, v47);
                }
                jx.h[3] = v202;
                if (((int)(NativeSupport.raw(32595, v201))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x40000800520040);
                    v201 = v48.intern();
                    v50 = NewGlobalRef(v201);
                    v201 = sub_46EF4360ED20(env, 32595, v50);
                }
                jx.h[4] = v201;
                if (((int)(NativeSupport.raw(32596, v200))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x74004A00200037);
                    v200 = v51.intern();
                    v53 = NewGlobalRef(v200);
                    v200 = sub_46EF4360ED20(env, 32596, v53);
                }
                jx.h[5] = v200;
                if (((int)(NativeSupport.raw(32597, v199))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x570070006F0024);
                    v199 = v54.intern();
                    v56 = NewGlobalRef(v199);
                    v199 = sub_46EF4360ED20(env, 32597, v56);
                }
                jx.h[6] = v199;
                if (((int)(NativeSupport.raw(32598, v198))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x1D0065005C0057);
                    v198 = v57.intern();
                    v59 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(env, 32598, v59);
                }
                jx.h[7] = v198;
                if (((int)(NativeSupport.raw(32599, v197))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v197 = v60.intern();
                    v62 = NewGlobalRef(v197);
                    v197 = sub_46EF4360ED20(env, 32599, v62);
                }
                jx.h[8] = v197;
                if (((int)(NativeSupport.raw(32600, v196))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x3C001200170012);
                    v196 = v63.intern();
                    v65 = NewGlobalRef(v196);
                    v196 = sub_46EF4360ED20(env, 32600, v65);
                }
                jx.h[9] = v196;
                jx.h[10] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(32601, v195))) != 0) {
                    if (jx.i != 0) {
                        // label LABEL_44:
                        jx.i[10] = v195;
                        if (((int)(NativeSupport.raw(32602, v194))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x55003D00380044);
                            v194 = v69.intern();
                            v71 = NewGlobalRef(v194);
                            v194 = sub_46EF4360ED20(env, 32602, v71);
                        }
                        jx.h[11] = v194;
                        jx.h[12] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(32603, v193))) != 0) {
                            if (jx.i != 0) {
                                // goto LABEL_57;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v72 = NativeSupport.newString(stack);
                            v193 = v72.intern();
                            v74 = NewGlobalRef(v193);
                            v193 = sub_46EF4360ED20(env, 32603, v74);
                            if (jx.i != 0) {
                                // label LABEL_57:
                                jx.i[12] = v193;
                                if (((int)(NativeSupport.raw(32742, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x69000E00510039);
                                    v192 = v75.intern();
                                    v77 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 32742, v77);
                                }
                                jx.h[13] = v192;
                                if (((int)(NativeSupport.raw(32743, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x20004D0066001F);
                                    v191 = v78.intern();
                                    v80 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 32743, v80);
                                }
                                jx.h[14] = v191;
                                if (((int)(NativeSupport.raw(32744, v190))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0xE001F003A0041);
                                    v190 = v81.intern();
                                    v83 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 32744, v83);
                                }
                                jx.h[15] = v190;
                                if (((int)(NativeSupport.raw(32745, v189))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x79007700730044);
                                    v189 = v85.intern();
                                    v87 = NewGlobalRef(v189);
                                    v189 = sub_46EF4360ED20(env, 32745, v87);
                                }
                                jx.h[16] = v189;
                                if (((int)(NativeSupport.raw(32746, v188))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(stack);
                                    v188 = v89.intern();
                                    v91 = NewGlobalRef(v188);
                                    v188 = sub_46EF4360ED20(env, 32746, v91);
                                }
                                jx.h[17] = v188;
                                if (((int)(NativeSupport.raw(32747, v187))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(stack);
                                    v187 = v93.intern();
                                    v95 = NewGlobalRef(v187);
                                    v187 = sub_46EF4360ED20(env, 32747, v95);
                                }
                                jx.h[18] = v187;
                                if (((int)(NativeSupport.raw(32748, v186))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v97 = NativeSupport.newString(stack);
                                    v186 = v97.intern();
                                    v99 = NewGlobalRef(v186);
                                    v186 = sub_46EF4360ED20(env, 32748, v99);
                                }
                                jx.h[19] = v186;
                                if (((int)(NativeSupport.raw(32749, v185))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v101 = NativeSupport.newString(stack);
                                    v185 = v101.intern();
                                    v103 = NewGlobalRef(v185);
                                    v185 = sub_46EF4360ED20(env, 32749, v103);
                                }
                                jx.h[20] = v185;
                                if (((int)(NativeSupport.raw(32750, v184))) != 0) {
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
                                    v105 = NativeSupport.newString(stack);
                                    v184 = v105.intern();
                                    v107 = NewGlobalRef(v184);
                                    v184 = sub_46EF4360ED20(env, 32750, v107);
                                }
                                jx.h[21] = v184;
                                if (((int)(NativeSupport.raw(32751, v183))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v109 = NativeSupport.newString(stack);
                                    v183 = v109.intern();
                                    v111 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(env, 32751, v111);
                                }
                                jx.h[22] = v183;
                                if (((int)(NativeSupport.raw(32754, v182))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(stack);
                                    v182 = v113.intern();
                                    v115 = NewGlobalRef(v182);
                                    v182 = sub_46EF4360ED20(env, 32754, v115);
                                }
                                jx.h[23] = v182;
                                if (((int)(NativeSupport.raw(32756, v181))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v181 = v117.intern();
                                    v119 = NewGlobalRef(v181);
                                    v181 = sub_46EF4360ED20(env, 32756, v119);
                                }
                                jx.h[24] = v181;
                                if (((int)(NativeSupport.raw(32757, v180))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v180 = v121.intern();
                                    v123 = NewGlobalRef(v180);
                                    v180 = sub_46EF4360ED20(env, 32757, v123);
                                }
                                jx.h[25] = v180;
                                if (((int)(NativeSupport.raw(32758, v179))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v179 = v125.intern();
                                    v127 = NewGlobalRef(v179);
                                    v179 = sub_46EF4360ED20(env, 32758, v127);
                                }
                                jx.h[26] = v179;
                                if (((int)(NativeSupport.raw(32759, v178))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v178 = v129.intern();
                                    v131 = NewGlobalRef(v178);
                                    v178 = sub_46EF4360ED20(env, 32759, v131);
                                }
                                jx.h[27] = v178;
                                if (((int)(NativeSupport.raw(32760, v177))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(stack);
                                    v177 = v133.intern();
                                    v135 = NewGlobalRef(v177);
                                    v177 = sub_46EF4360ED20(env, 32760, v135);
                                }
                                jx.h[28] = v177;
                                if (((int)(NativeSupport.raw(32761, v176))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v137 = NativeSupport.newString(stack);
                                    v176 = v137.intern();
                                    v139 = NewGlobalRef(v176);
                                    v176 = sub_46EF4360ED20(env, 32761, v139);
                                }
                                jx.h[29] = v176;
                                if (((int)(NativeSupport.raw(32762, v175))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v175 = v141.intern();
                                    v143 = NewGlobalRef(v175);
                                    v175 = sub_46EF4360ED20(env, 32762, v143);
                                }
                                jx.h[30] = v175;
                                if (((int)(NativeSupport.raw(32764, v174))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v174 = v145.intern();
                                    v147 = NewGlobalRef(v174);
                                    v174 = sub_46EF4360ED20(env, 32764, v147);
                                }
                                jx.h[31] = v174;
                                if (((int)(NativeSupport.raw(0x7FFF, v173))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v173 = v149.intern();
                                    v151 = NewGlobalRef(v173);
                                    v173 = sub_46EF4360ED20(env, 0x7FFF, v151);
                                }
                                jx.h[32] = v173;
                                if (((int)(NativeSupport.raw(32769, v172))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v153 = NativeSupport.newString(stack);
                                    v172 = v153.intern();
                                    v155 = NewGlobalRef(v172);
                                    v172 = sub_46EF4360ED20(env, 32769, v155);
                                }
                                jx.h[33] = v172;
                                if (((int)(NativeSupport.raw(32773, v171))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    v171 = v157.intern();
                                    v159 = NewGlobalRef(v171);
                                    v171 = sub_46EF4360ED20(env, 32773, v159);
                                }
                                jx.h[34] = v171;
                                if (((int)(NativeSupport.raw(32776, v170))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v161 = NativeSupport.newString(stack);
                                    v170 = v161.intern();
                                    v163 = NewGlobalRef(v170);
                                    v170 = sub_46EF4360ED20(env, 32776, v163);
                                }
                                jx.h[35] = v170;
                                if (((int)(NativeSupport.raw(32778, v169))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v165 = NativeSupport.newString(stack);
                                    v169 = v165.intern();
                                    v167 = NewGlobalRef(v169);
                                    v169 = sub_46EF4360ED20(env, 32778, v167);
                                }
                                jx.h[36] = v169;
                                return;
                            }
                        }
                        // label LABEL_123:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v195 = v66.intern();
                    v68 = NewGlobalRef(v195);
                    v195 = sub_46EF4360ED20(env, 32601, v68);
                    if (jx.i != 0) {
                        // goto LABEL_44;
                    }
                }
                // goto LABEL_123;
            }
        }
        // goto LABEL_123;
    }

    // native EA: 0x46ef3b8fb8d0  ((JJ)Ljava/lang/Class;)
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

        v53 = jx.a(arg0);
        v54 = v53;
        if (jx.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= jx.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((jx.h[0] == 0) || (v15 = jx.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((jx.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (jx.class == 0) {
            // goto LABEL_41;
        }
        if (jx.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (jx.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, jx.class, jx.i);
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
        if (jx.class == 0) {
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
        if (jx.class == 0) {
            // goto LABEL_41;
        }
        if (jx.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, jx.class, jx.h);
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

    // native EA: 0x46ef3b8fc0b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b8fc530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (jx.class == 0) {
            // goto LABEL_4;
        }
        if (jx.a == 0) {
            // goto LABEL_4;
        }
        v30 = jx.a(arg0);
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
                if (jx.class == 0) {
                    // goto LABEL_4;
                }
                if (jx.b == 0) {
                    // goto LABEL_4;
                }
                v30 = jx.b(v30);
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

    // native EA: 0x46ef3b8fc910  ((JJ)Ljava/lang/reflect/Field;)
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

        if (jx.class == 0) {
            // goto LABEL_4;
        }
        if (jx.a == 0) {
            // goto LABEL_4;
        }
        v150 = jx.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jx.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (jx.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= jx.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (jx.h[0] != 0) {
            v16 = jx.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (jx.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (jx.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < jx.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (jx.i[0] != 0) {
                        v150 = jx.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (jx.i[0] != 0) {
                            v150 = jx.i[0].substring(v151);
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
                            if (jx.class == 0) {
                                // goto LABEL_4;
                            }
                            if (jx.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = jx.b(v150);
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
                            if (jx.i[0] != 0) {
                                v150 = jx.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (jx.i[0] != 0) {
                                    v150 = jx.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (jx.i[0] != 0) {
                                        v150 = jx.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = jx.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (jx.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = jx.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (jx.h == 0) {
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
                                                if (jx.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                jx.h[(int)v151] = v124;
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
                                                        if (jx.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (jx.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = jx.b(v150);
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
                                            if (jx.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = jx.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(32604, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 32604, v94);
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
                                                if (((int)(NativeSupport.raw(32605, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 32605, v148);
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
                                            if (jx.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = jx.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = jx.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (jx.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (jx.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = jx.b(&0x48247395B3BB0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = jx.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (jx.class == 0) {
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
        v108 = jx.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (jx.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = jx.h[0].getKey();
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

    // native EA: 0x46ef3b8fe8f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b8ff070  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (jx.class == 0) {
            // goto LABEL_4;
        }
        if (jx.a == 0) {
            // goto LABEL_4;
        }
        v37 = jx.a(arg0);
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
                if (jx.class == 0) {
                    // goto LABEL_4;
                }
                if (jx.b == 0) {
                    // goto LABEL_4;
                }
                v37 = jx.b(v37);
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

    // native EA: 0x46ef3b8ff4d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (jx.class == 0) {
            // goto LABEL_4;
        }
        if (jx.a == 0) {
            // goto LABEL_4;
        }
        v315 = jx.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jx.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (jx.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= jx.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((jx.h[0] == 0) || (v16 = jx.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = jx.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (jx.h[0] != 0) {
                v315 = jx.h[0].getKey();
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
        if (jx.class == 0) {
            // goto LABEL_4;
        }
        if (jx.b == 0) {
            // goto LABEL_4;
        }
        v315 = jx.b(v315);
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
                if (jx.class == 0) {
                    // goto LABEL_4;
                }
                if (jx.b == 0) {
                    // goto LABEL_4;
                }
                v315 = jx.b(v315);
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
        if (jx.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (jx.a == 0) {
                // goto LABEL_4;
            }
            v315 = jx.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(32606, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 32606, v105);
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
                v315 = jx.b(&0x48247395B3BB0);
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
                            if (jx.class == 0) {
                                // goto LABEL_4;
                            }
                            if (jx.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = jx.b(v315);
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
                        if (jx.h == 0) {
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
                        if (jx.h == 0) {
                            // goto LABEL_289;
                        }
                        jx.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(32607, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 32607, v172);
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
                        if (((int)(NativeSupport.raw(32608, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 32608, v197);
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
                        if (jx.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jx.h[0].getName();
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
                        if (jx.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = jx.h[0].getName();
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
                                if (((int)(NativeSupport.raw(32609, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 32609, v223);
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
                        if (jx.class == 0) {
                            // goto LABEL_4;
                        }
                        if (jx.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = jx.b(&0x48247395B3BB0);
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
            if (jx.class == 0) {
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

    // native EA: 0x46ef3b9029f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 221) {
            if ((((int)v138) != 74) && (((int)v138) != 85)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 237) || (((int)v138) == 222)) {
            // label LABEL_11:
            if (jx.class == 0) {
                // goto LABEL_22;
            }
            if (jx.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (jx.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, jx.class, jx.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (jx.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, jx.class, jx.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (jx.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, jx.class, jx.a, arg4);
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
                        case 222:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 85:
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
        if (jx.class == 0) {
            // goto LABEL_22;
        }
        if (jx.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, jx.class, jx.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (jx.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, jx.class, jx.h);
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
        if (jx.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, jx.class, jx.a, arg4);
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
                                if (v138 == 83) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 113) {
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
        if (((int)(NativeSupport.raw(32612, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 32612, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(32613, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 32613, v110);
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
        if (((int)(NativeSupport.raw(32614, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 32614, v113);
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

    // native EA: 0x46ef3b904800  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = jx.a(arg0);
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

    // native EA: 0x46ef3b904e80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (jx.class == 0) {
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
        if (jx.class == 0) {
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
        if (((int)(NativeSupport.raw(32617, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 32617, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(32618, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 32618, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(32619, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 32619, v79);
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
            super.<init>(v86, jx.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b906030  (()V)
    // lift confidence: low
    private static void _49caf4c83e4b99cd3d8d4f339323b145() {
            long v14;
            long v25;
            long v30;
            long v35;
            long v39;
            long v43;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v53;
            long v56;
            int v57;
            long v64;
            long v71;
            long v72;
            long v74;
            long v75;
            long v77;
            int v82;
            int v85;
            int v89;
            long v90;
            int v95;
            long v101;
            long v102;
            long v104;
            long v113;
            int v115;
            int v118;
            long v119;
            int v128;
            long v129;
            long v131;
            int v133;
            long v134;
            int v138;
            long v145;
            long v152;
            long v157;
            long v158;
            long v160;
            long v165;
            long v166;
            long v168;
            long v172;
            long v176;
            int v177;
            int v178;
            long v185;
            int v186;
            long v196;
            long v201;
            long v203;
            long v204;
            long v206;
            int v215;
            long v218;
            long v219;
            long v221;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            int v255;
            int v257;
            long v259;
            int v260;
            long v262;
            int v263;
            long v265;
            int v266;
            long v268;
            int v269;
            int v271;
            int v275;
            long v276;
            int v277;
            long v278;
            int v279;
            long v280;
            int v281;
            long v282;
            int v283;
            long v284;
            int v285;
            long v286;
            int v287;
            long v288;
            int v289;
            long v290;
            int v291;
            long v302;
            int v311;
            long v312;
            long v314;
            long v316;
            long v317;
            long v319;
            long v322;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            int v343;
            long v353;
            long v359;
            long v361;
            long v368;
            long v373;
            long v383;
            long v385;
            long v391;
            long v393;
            long v397;
            long v401;
            long v405;
            long v415;
            long v416;
            long v417;
            long v418;
            long v421;
            long v423;
            long v424;
            long v425;
            long v427;
            long v428;
            long v429;
            int v430;
            long v431;
            long v444;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v456;
            int v524;
            int v527;
            Object[] v528 = new Object[2];
            Object[] v530 = new Object[2];
            Object[] v532 = new Object[2];
            Object[] v534 = new Object[4];
            Object[] v536 = new Object[4];
            Object[] v537 = new Object[4];
            Object[] v538 = new Object[6];
            Object[] v539 = new Object[26];
            Object[] v541 = new Object[107];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v415 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v415 == 0) {
            // goto LABEL_419;
        }
        v415 = v415.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.De == 0) {
            // goto LABEL_4;
        }
        v415 = odd.De(v415);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jx.class == 0) {
            // goto LABEL_4;
        }
        if (jx.a == 0) {
            // goto LABEL_4;
        }
        jx.a = v415;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = jx.a ^ 0x7A5655CCD998;
        v415 = (int)(((jx.a ^ 0x7A5655CCD998) >> 32) >>> 32);
        v415 = 37;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v415 = new Object[(int)v415];
        if (v415 == 0) {
            // goto LABEL_4;
        }
        if (jx.h == 0) {
            // goto LABEL_4;
        }
        jx.h = v415;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v415 = 37;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v415 = new String[(int)v415];
        if (v415 == 0) {
            // goto LABEL_4;
        }
        if (jx.i == 0) {
            // goto LABEL_4;
        }
        jx.i = v415;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jx.a == 0) {
            // goto LABEL_4;
        }
        jx.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v417.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_419;
        }
        super.<init>(v417);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (jx.class == 0) {
            // goto LABEL_4;
        }
        if (jx.d == 0) {
            // goto LABEL_4;
        }
        jx.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(32625, v456))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v456 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v456);
            v30 = sub_46EF4360ED20(a1, 32625, v49);
        }
        v415 = Cipher.getInstance(v30);
        v416 = (int)(((int)(v415 >>> 32)) >>> 32);
        v416 = 2;
        if (((int)(NativeSupport.raw(32626, v455))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v455 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v455);
            v35 = sub_46EF4360ED20(a1, 32626, v52);
        }
        v417.m256i_i64[0] = v35;
        v417.m256i_i64[0] = SecretKeyFactory.getInstance(v417);
        v417.m256i_i32[2] = 8;
        v39 = new byte[8];
        v417.m256i_i64[1] = v39;
        if (v39 != 0) {
            v417.m256i_i64[2] = v39;
            v417.m256i_i32[6] = 0;
            v429 = HIBYTE(jx.a);
            v425 = SHIBYTE(jx.a);
            v418 = (int)(SHIBYTE(jx.a));
            if ((v417.m256i_i32[6] >= v39.length) || (v417.m256i_i32[6] < 0)) {
                // label LABEL_360:
                // goto LABEL_420;
            }
            NativeSupport.setByteArrayRegion(v39, v417.m256i_u32[6], 1, v418);
            while (1) {
                v417.m256i_i64[2] = v417.m256i_i64[1];
                v417.m256i_i32[6] = 1;
                v56 = ((long)(v14 << 8)) >> 56;
                v418 = (int)(((int)(v56 >>> 32)) >>> 32);
                v418 = (byte)v56;
                if (v417.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v417.m256i_i64[1].length;
                if ((v417.m256i_i32[6] >= v57) || (v417.m256i_i32[6] < 0)) {
                    // goto LABEL_360;
                }
                NativeSupport.setByteArrayRegion(v417.m256i_i64[1], v417.m256i_u32[6], 1, v418);
                if (0 < 0xFF) {
                    v53 = 0 + 1;
                } else {
                    v527 = *v417.m256i_i8;
                    *v417.m256i_i8 = v527;
                }
                v417.m256i_i32[4] = ++v44;
                v417.m256i_i32[6] = 8;
                v43 = 8 + 8;
                if (8 == 56) {
                    v417.m256i_i64[2] = new DESKeySpec();
                    if (v417.m256i_i64[2] != 0) {
                        *(v417.m256i_u64[2]) = *(v417.m256i_u64[1]);
                        v417.m256i_i64[1] = v417.m256i_i64[3];
                        v417.m256i_i64[2] = v417.m256i_i64[3];
                        v417.m256i_i64[3] = v417.m256i_i64[2];
                        if (v417.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v417.m256i_u64[3]);
                        if (v417.m256i_i64[0] == 0) {
                            break;
                        }
                        v417.m256i_i64[0] = v417.m256i_i64[0].generateSecret(v417.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v417.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v417.m256i_i64[2] = v64;
                            v417.m256i_i32[6] = 8;
                            v417.m256i_i64[3] = new byte[8];
                            if (v417.m256i_i64[3] != 0) {
                                if (v417.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v417.m256i_u64[3]);
                                if (v415 == 0) {
                                    break;
                                }
                                v415.init(v416);
                                v415 = 19;
                                v71 = env;
                                v72 = NativeSupport.raw(a1, (int)v415, String.class, 0);
                                if (v72 != 0) {
                                    v415 = 0;
                                    if (((int)(NativeSupport.raw(32627, v454))) != 0) {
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
                                        v454 = v75.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v77 = NewGlobalRef(v454);
                                        v74 = sub_46EF4360ED20(a1, 32627, v77);
                                    }
                                    v415 = sub_46EF4360F510(a1, v74);
                                    // label LABEL_94:
                                    v421 = 0;
                                    v424 = 0;
                                    v89 = (-1) + 1;
                                    v416 = (-1) + 1;
                                    v90 = (int)(((int)(v416 >>> 32)) >>> 32);
                                    v417.m256i_i32[2] = 24;
                                    v90 = (24 + (-1)) + 1;
                                    v417.m256i_i64[0] = v90;
                                    if (v74 == 0) {
                                        break;
                                    }
                                    v415 = v74.substring(v416);
                                    while (1) {
                                        v423 = v421;
                                        v424 = v415;
                                        v431 = 24;
                                        v416 = -1;
                                        if (((int)(NativeSupport.raw(32632, v452))) != 0) {
                                        } else {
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
                                            v452 = v102.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v104 = NewGlobalRef(v452);
                                            v101 = sub_46EF4360ED20(a1, 32632, v104);
                                        }
                                        v417.m256i_i64[0] = v101;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v415 == 0) {
                                            // goto LABEL_419;
                                        }
                                        v416 = v415.getBytes(v417);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v417.m256i_i64[0] = v416;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v415 == 0) {
                                            // goto LABEL_419;
                                        }
                                        v416 = v415.doFinal(v417);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (jx.class == 0) {
                                            break;
                                        }
                                        if (jx.a == 0) {
                                            break;
                                        }
                                        v416 = jx.a(v416);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v416 == 0) {
                                            // goto LABEL_419;
                                        }
                                        v416 = v416.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v423) >= 0xFF) {
                                            v113 = v416;
                                        } else {
                                            v115 = v423 + 1;
                                        }
                                        v427 = v115;
                                        v417.m256i_i32[0] = v424;
                                        v417.m256i_i64[0] = v416;
                                        if (((int)v113) != 0) {
                                            if (v72 == 0) {
                                                // goto LABEL_419;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v415 = v89 + v431;
                                            v118 = v89 + v431;
                                            v416 = __PAIR64__((int)(v415 >>> 32), v424);
                                            if ((v89 + ((int)v431)) < ((int)v424)) {
                                                v431 = v89 + v431;
                                                v416 = v118;
                                                if (v74 == 0) {
                                                    // goto LABEL_419;
                                                }
                                                v415 = v74.charAt(v416);
                                                v138 = v424 + 1;
                                                v82 = v427 + 1;
                                                v85 = v424 + 1;
                                                if (((int)v427) == 255) {
                                                }
                                                // goto LABEL_94;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(32630, v453))) != 0) {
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
                                                v129 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v453 = v129.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v131 = NewGlobalRef(v453);
                                                v119 = sub_46EF4360ED20(a1, 32630, v131);
                                            }
                                            v415 = sub_46EF4360F510(a1, v119);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v72 == 0) {
                                                // goto LABEL_419;
                                            }
                                            v72[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v415 = v89 + v431;
                                            v416 = __PAIR64__((int)(v415 >>> 32), v424);
                                            if ((v89 + ((int)v431)) >= ((int)v424)) {
                                                if (jx.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (jx.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                jx.b = v72;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (ConcurrentHashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v145 = new ConcurrentHashMap();
                                                if (v145 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v145 == 0) {
                                                    // goto LABEL_419;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (jx.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (jx.c == 0) {
                                                    // goto LABEL_4;
                                                }
                                                jx.c = v145;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (HashMap.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v152 = new HashMap();
                                                if (v152 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v417.m256i_i32[0] = 13;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v152 == 0) {
                                                    // goto LABEL_419;
                                                }
                                                super.<init>(v417);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (jx.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (jx.g == 0) {
                                                    // goto LABEL_4;
                                                }
                                                jx.g = v152;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(32634, v451))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v158 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v451 = v158.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v160 = NewGlobalRef(v451);
                                                    v157 = sub_46EF4360ED20(a1, 32634, v160);
                                                }
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Cipher.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v415 = Cipher.getInstance(v157);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v416 = (int)(((int)(v415 >>> 32)) >>> 32);
                                                v416 = 2;
                                                if (((int)(NativeSupport.raw(32635, v450))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v166 = NativeSupport.newString(&4522052);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v450 = v166.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v168 = NewGlobalRef(v450);
                                                    v165 = sub_46EF4360ED20(a1, 32635, v168);
                                                }
                                                v417.m256i_i64[0] = v165;
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.getInstance == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v417.m256i_i64[0] = SecretKeyFactory.getInstance(v417);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v417.m256i_i32[2] = 8;
                                                v172 = new byte[8];
                                                v417.m256i_i64[1] = v172;
                                                if (v172 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v417.m256i_i64[2] = v172;
                                                v417.m256i_i32[6] = 0;
                                                v418 = __PAIR64__((int)(v429 >>> 32), v425);
                                                if ((v417.m256i_i32[6] >= v172.length) || (v417.m256i_i32[6] < 0)) {
                                                    // goto LABEL_360;
                                                }
                                                NativeSupport.setByteArrayRegion(v172, v417.m256i_u32[6], 1, v418);
                                                while (1) {
                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                    v423 = 1;
                                                    v417.m256i_i32[6] = 1;
                                                    v185 = ((long)(v14 << 8)) >> 56;
                                                    v418 = (int)(((int)(v185 >>> 32)) >>> 32);
                                                    v418 = (byte)v185;
                                                    if (v417.m256i_i64[1] == 0) {
                                                        // goto LABEL_419;
                                                    }
                                                    v186 = v417.m256i_i64[1].length;
                                                    if ((v417.m256i_i32[6] >= v186) || (v417.m256i_i32[6] < 0)) {
                                                        // goto LABEL_360;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v417.m256i_i64[1], v417.m256i_u32[6], 1, v418);
                                                    if (v427 >= 0xFF) {
                                                        v524 = *v417.m256i_i8;
                                                        *v417.m256i_i8 = v524;
                                                    } else {
                                                        ++v178;
                                                    }
                                                    v177 = v423 + 1;
                                                    v417.m256i_i32[4] = v423 + 1;
                                                    v417.m256i_i32[6] = 8;
                                                    v176 = 8 + 8;
                                                    v429 = 0;
                                                    if (v176 == 64) {
                                                        if (DESKeySpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v417.m256i_i64[2] = new DESKeySpec();
                                                        if (v417.m256i_i64[2] == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        *(v417.m256i_u64[2]) = *(v417.m256i_u64[1]);
                                                        v417.m256i_i64[1] = v417.m256i_i64[3];
                                                        v417.m256i_i64[2] = v417.m256i_i64[3];
                                                        v417.m256i_i64[3] = v417.m256i_i64[2];
                                                        if (self. >= init>) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v417.m256i_i64[2] == 0) {
                                                            // goto LABEL_419;
                                                        }
                                                        super.<init>(v417.m256i_u64[3]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SecretKeyFactory.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.generateSecret == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v417.m256i_i64[0] == 0) {
                                                            // goto LABEL_419;
                                                        }
                                                        v417.m256i_i64[0] = v417.m256i_i64[0].generateSecret(v417.m256i_u64[1]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IvParameterSpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v196 = new IvParameterSpec();
                                                        v417.m256i_i64[1] = v196;
                                                        if (v196 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v417.m256i_i64[2] = v196;
                                                        v417.m256i_i32[6] = 8;
                                                        v417.m256i_i64[3] = new byte[8];
                                                        if (v417.m256i_i64[3] == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IvParameterSpec.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self. >= init>) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v417.m256i_i64[2] == 0) {
                                                            // goto LABEL_419;
                                                        }
                                                        super.<init>(v417.m256i_u64[3]);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Cipher.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.init == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v415 == 0) {
                                                            // goto LABEL_419;
                                                        }
                                                        v415.init(v416);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v415 = 4;
                                                        v201 = new long[4];
                                                        if (v201 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v415 = 0;
                                                        if (((int)(NativeSupport.raw(32637, v449))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v204 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v449 = v204.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v206 = NewGlobalRef(v449);
                                                            v203 = sub_46EF4360ED20(a1, 32637, v206);
                                                        }
                                                        v415 = sub_46EF4360F510(a1, v203);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v416 = 0;
                                                        v417.m256i_i32[0] = 8;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        // label LABEL_234:
                                                        v421 = v415;
                                                        v431 = v429;
                                                        v429 = 8;
                                                        if (self.substring == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v203 == 0) {
                                                            // goto LABEL_419;
                                                        }
                                                        v415 = v203.substring(v416);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)(NativeSupport.raw(32638, v448))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v219 = NativeSupport.newString(stack);
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v448 = v219.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v221 = NewGlobalRef(v448);
                                                            v218 = sub_46EF4360ED20(a1, 32638, v221);
                                                        }
                                                        if (self.getBytes == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v415 != 0) {
                                                            v415 = v415.getBytes(v218);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v416 = 0;
                                                            v417.m256i_i64[0] = v415;
                                                            v417.m256i_i32[2] = 0;
                                                            if (v415 != 0) {
                                                                if ((v417.m256i_i32[2] < v415.length) && (v417.m256i_i32[2] >= 0)) {
                                                                    v225 = GetPrimitiveArrayCritical(v415, 0);
                                                                    v417.m256i_i32[0] = *(v225 + v417.m256i_i32[2]);
                                                                    ReleasePrimitiveArrayCritical(v415, v225, 2);
                                                                    v417.m256i_i64[0] = ((long)v417.m256i_u32[0]) << 56;
                                                                    v417.m256i_i64[1] = v415;
                                                                    v417.m256i_i32[4] = 1;
                                                                    if ((v417.m256i_i32[4] < v415.length) && (v417.m256i_i32[4] >= 0)) {
                                                                        v227 = GetPrimitiveArrayCritical(v415, 0);
                                                                        v417.m256i_i32[2] = *(v227 + v417.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v415, v227, 2);
                                                                        v417.m256i_i64[2] = 2;
                                                                        v417.m256i_i64[0] = ((long)v417.m256i_u8[8]) << 48;
                                                                        v417.m256i_i64[1] = v415;
                                                                        if ((v417.m256i_i32[4] < v415.length) && (v417.m256i_i32[4] >= 0)) {
                                                                            v229 = GetPrimitiveArrayCritical(v415, 0);
                                                                            v417.m256i_i32[2] = *(v229 + v417.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v415, v229, 2);
                                                                            v417.m256i_i64[2] = 3;
                                                                            v417.m256i_i64[0] = ((long)v417.m256i_u8[8]) << 40;
                                                                            v417.m256i_i64[1] = v415;
                                                                            if ((v417.m256i_i32[4] < v415.length) && (v417.m256i_i32[4] >= 0)) {
                                                                                v231 = GetPrimitiveArrayCritical(v415, 0);
                                                                                v417.m256i_i32[2] = *(v231 + v417.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v415, v231, 2);
                                                                                v417.m256i_i64[2] = 4;
                                                                                v417.m256i_i64[0] = ((long)v417.m256i_u8[8]) << 32;
                                                                                v417.m256i_i64[1] = v415;
                                                                                if ((v417.m256i_i32[4] < v415.length) && (v417.m256i_i32[4] >= 0)) {
                                                                                    v233 = GetPrimitiveArrayCritical(v415, 0);
                                                                                    v417.m256i_i32[2] = *(v233 + v417.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v415, v233, 2);
                                                                                    v417.m256i_i64[2] = 5;
                                                                                    v417.m256i_i64[0] = (int)(v417.m256i_i32[2] << 24);
                                                                                    v417.m256i_i64[1] = v415;
                                                                                    if ((v417.m256i_i32[4] < v415.length) && (v417.m256i_i32[4] >= 0)) {
                                                                                        v235 = GetPrimitiveArrayCritical(v415, 0);
                                                                                        v417.m256i_i32[2] = *(v235 + v417.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v415, v235, 2);
                                                                                        v417.m256i_i64[2] = 6;
                                                                                        v417.m256i_i64[0] = v417.m256i_u8[8] << 16;
                                                                                        v417.m256i_i64[1] = v415;
                                                                                        if ((v417.m256i_i32[4] < v415.length) && (v417.m256i_i32[4] >= 0)) {
                                                                                            v237 = GetPrimitiveArrayCritical(v415, 0);
                                                                                            v417.m256i_i32[2] = *(v237 + v417.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v415, v237, 2);
                                                                                            v417.m256i_i64[2] = 7;
                                                                                            v417.m256i_i64[0] = (int)(v417.m256i_i16[4] << 8);
                                                                                            v417.m256i_i64[1] = v415;
                                                                                            if ((v417.m256i_i32[4] < v415.length) && (v417.m256i_i32[4] >= 0)) {
                                                                                                v239 = GetPrimitiveArrayCritical(v415, 0);
                                                                                                v417.m256i_i32[2] = *(v239 + v417.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v415, v239, 2);
                                                                                                v417.m256i_i64[0] = v417.m256i_u8[8];
                                                                                                v417.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                *(v417.m256i_u64[1]) = *v417.m256i_i8;
                                                                                                v417.m256i_i64[0] = v417.m256i_i64[2];
                                                                                                v417.m256i_i32[2] = 8;
                                                                                                v241 = new byte[8];
                                                                                                v417.m256i_i64[1] = v241;
                                                                                                if (v241 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v430 = 0 + 1;
                                                                                                while (1) {
                                                                                                    v429 = v429;
                                                                                                    v421 = v421;
                                                                                                    v417.m256i_i64[2] = v241;
                                                                                                    v417.m256i_i32[6] = 0;
                                                                                                    v418 = (int)(SHIBYTE(v417.m256i_i64[1]));
                                                                                                    if (v417.m256i_i32[6] >= v241.length) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v241, v417.m256i_u32[6], 1, v418);
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v417.m256i_i32[6] = 1;
                                                                                                    v418 = (int)(SBYTE6(v417.m256i_i64[1]));
                                                                                                    v255 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v255) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v417.m256i_i64[1], v417.m256i_u32[6], 1, v418);
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v417.m256i_i32[6] = 2;
                                                                                                    v418 = (int)(SBYTE5(v417.m256i_i64[1]));
                                                                                                    v257 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v257) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v417.m256i_i64[1], v417.m256i_u32[6], 1, v418);
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v417.m256i_i32[6] = 3;
                                                                                                    v259 = (int)(v417.m256i_i64[1] >>> 32);
                                                                                                    v259 = SBYTE4(v417.m256i_i64[1]);
                                                                                                    v260 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v260) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v417.m256i_i64[1], v417.m256i_u32[6], 1, v259);
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v417.m256i_i32[6] = 4;
                                                                                                    v262 = v417.m256i_i64[1] >> 24;
                                                                                                    v262 = SBYTE3(v417.m256i_i64[1]);
                                                                                                    v263 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v263) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v417.m256i_i64[1], v417.m256i_u32[6], 1, v262);
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v417.m256i_i32[6] = 5;
                                                                                                    v265 = v417.m256i_i64[1] >> 16;
                                                                                                    v265 = SBYTE2(v417.m256i_i64[1]);
                                                                                                    v266 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v266) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v417.m256i_i64[1], v417.m256i_u32[6], 1, v265);
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v417.m256i_i32[6] = 6;
                                                                                                    v268 = v417.m256i_i64[1] >> 8;
                                                                                                    v268 = SBYTE1(v417.m256i_i64[1]);
                                                                                                    v269 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v269) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v417.m256i_i64[1], v417.m256i_u32[6], 1, v268);
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v417.m256i_i32[6] = 7;
                                                                                                    v418 = (int)(((int)(v417.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                    v418 = (byte)v417.m256i_i64[1];
                                                                                                    v271 = v417.m256i_i64[1].length;
                                                                                                    if ((v417.m256i_i32[6] >= v271) || (v417.m256i_i32[6] < 0)) {
                                                                                                        break;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v417.m256i_i64[1], v417.m256i_u32[6], 1, v418);
                                                                                                    v417.m256i_i64[1] = v415;
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    if (Cipher.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.doFinal == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v417.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v417.m256i_i64[1] = v417.m256i_i64[1].doFinal(v417.m256i_u64[2]);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v417.m256i_i32[4] = 0;
                                                                                                    if (v417.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v275 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[4] >= v275) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[4] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v276 = GetPrimitiveArrayCritical(v417.m256i_i64[1], 0);
                                                                                                    v417.m256i_i32[2] = *(v276 + v417.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v417.m256i_i64[1], v276, 2);
                                                                                                    v417.m256i_i64[1] = ((long)v417.m256i_u32[2]) << 56;
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v417.m256i_i32[6] = 1;
                                                                                                    v277 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v277) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v278 = GetPrimitiveArrayCritical(v417.m256i_i64[1], 0);
                                                                                                    v417.m256i_i32[4] = *(v278 + v417.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v417.m256i_i64[1], v278, 2);
                                                                                                    v417.m256i_i64[3] = 2;
                                                                                                    v417.m256i_i64[1] = ((long)v417.m256i_u8[16]) << 48;
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v279 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v279) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v280 = GetPrimitiveArrayCritical(v417.m256i_i64[1], 0);
                                                                                                    v417.m256i_i32[4] = *(v280 + v417.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v417.m256i_i64[1], v280, 2);
                                                                                                    v417.m256i_i64[3] = 3;
                                                                                                    v417.m256i_i64[1] = ((long)v417.m256i_u8[16]) << 40;
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v281 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v281) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v282 = GetPrimitiveArrayCritical(v417.m256i_i64[1], 0);
                                                                                                    v417.m256i_i32[4] = *(v282 + v417.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v417.m256i_i64[1], v282, 2);
                                                                                                    v417.m256i_i64[3] = 4;
                                                                                                    v417.m256i_i64[1] = ((long)v417.m256i_u8[16]) << 32;
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v283 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v283) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v284 = GetPrimitiveArrayCritical(v417.m256i_i64[1], 0);
                                                                                                    v417.m256i_i32[4] = *(v284 + v417.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v417.m256i_i64[1], v284, 2);
                                                                                                    v417.m256i_i64[3] = 5;
                                                                                                    v417.m256i_i64[1] = (int)(v417.m256i_i32[4] << 24);
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v285 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v285) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v286 = GetPrimitiveArrayCritical(v417.m256i_i64[1], 0);
                                                                                                    v417.m256i_i32[4] = *(v286 + v417.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v417.m256i_i64[1], v286, 2);
                                                                                                    v417.m256i_i64[3] = 6;
                                                                                                    v417.m256i_i64[1] = v417.m256i_u8[16] << 16;
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v287 = v417.m256i_i64[1].length;
                                                                                                    if (v417.m256i_i32[6] >= v287) {
                                                                                                        break;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[6] < 0) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v288 = GetPrimitiveArrayCritical(v417.m256i_i64[1], 0);
                                                                                                    v417.m256i_i32[4] = *(v288 + v417.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v417.m256i_i64[1], v288, 2);
                                                                                                    v417.m256i_i64[3] = 7;
                                                                                                    v417.m256i_i64[1] = (int)(v417.m256i_i16[8] << 8);
                                                                                                    v417.m256i_i64[2] = v417.m256i_i64[1];
                                                                                                    v289 = v417.m256i_i64[1].length;
                                                                                                    if ((v417.m256i_i32[6] >= v289) || (v417.m256i_i32[6] < 0)) {
                                                                                                        break;
                                                                                                    }
                                                                                                    v290 = GetPrimitiveArrayCritical(v417.m256i_i64[1], 0);
                                                                                                    v417.m256i_i32[4] = *(v290 + v417.m256i_i32[6]);
                                                                                                    ReleasePrimitiveArrayCritical(v417.m256i_i64[1], v290, 2);
                                                                                                    v417.m256i_i64[3] = 255;
                                                                                                    v417.m256i_i64[1] = v417.m256i_u8[16];
                                                                                                    *(v417.m256i_u64[1]) = *v417.m256i_i8;
                                                                                                    v417.m256i_i64[0] = v417.m256i_i64[2];
                                                                                                    if (v431 >= 0xFF) {
                                                                                                    } else {
                                                                                                        v291 = v431 + 1;
                                                                                                    }
                                                                                                    v428 = v291;
                                                                                                    if (v417.m256i_i32[2] != 0) {
                                                                                                        if (v201 == 0) {
                                                                                                            // goto LABEL_419;
                                                                                                        }
                                                                                                        if ((((int)v416) >= v201.length) || (((int)v416) < 0)) {
                                                                                                            // goto LABEL_360;
                                                                                                        }
                                                                                                        SetLongArrayRegion(v201, (int)v416, 1, v417.m256i_i64[0]);
                                                                                                        v415 = v429;
                                                                                                        v416 = v421;
                                                                                                        if (((int)v429) < ((int)v421)) {
                                                                                                            if (((int)v428) == 255) {
                                                                                                            } else {
                                                                                                                v343 = v428 + 1;
                                                                                                            }
                                                                                                            v416 = v429;
                                                                                                            v215 = v429 + 8;
                                                                                                            v417.m256i_i32[0] = v429 + 8;
                                                                                                            v429 = v343;
                                                                                                            // goto LABEL_234;
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)(NativeSupport.raw(32640, v447))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v312 = NativeSupport.newString(stack);
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v447 = v312.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v314 = NewGlobalRef(v447);
                                                                                                            v302 = sub_46EF4360ED20(a1, 32640, v314);
                                                                                                        }
                                                                                                        v415 = sub_46EF4360F510(a1, v302);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (v415 == 0) {
                                                                                                            // goto LABEL_419;
                                                                                                        }
                                                                                                        if ((((int)v302) >= v415.length) || (((int)v302) < 0)) {
                                                                                                            // goto LABEL_360;
                                                                                                        }
                                                                                                        SetLongArrayRegion(v201, (int)v302, 1, v417.m256i_i64[0]);
                                                                                                        v415 = v429;
                                                                                                        v416 = v421;
                                                                                                        if (((int)v429) >= ((int)v421)) {
                                                                                                            jx.e = v201;
                                                                                                            v353 = new ConcurrentHashMap();
                                                                                                            if (v353 != 0) {
                                                                                                                if (v353 == 0) {
                                                                                                                    // goto LABEL_419;
                                                                                                                }
                                                                                                                super.<init>();
                                                                                                                jx.f = v353;
                                                                                                                v415 = 11401;
                                                                                                                v417.m256i_i64[0] = v14;
                                                                                                                v416 = jx.a ^ 0x73885BD327382806;
                                                                                                                if (((int)(NativeSupport.raw(32644, v444))) == 0) {
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (lookup == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v359 = Object.lookup();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v361 = new Class[3];
                                                                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v361[0] = MethodHandles.Lookup.class;
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v361[1] = String.class;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v361[2] = MethodType.class;
                                                                                                                    if (MethodType.methodType == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v368 = MethodType.methodType();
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
                                                                                                                    v359.findStatic();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                    if (Class.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v373 = new Class[2];
                                                                                                                    if (Integer.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Integer.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v373[0] = Integer.TYPE;
                                                                                                                    if (Long.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Long.TYPE == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v373[1] = Long.TYPE;
                                                                                                                    if (MethodType.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v383 = MethodType.methodType();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (Object.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v385 = new Object[3];
                                                                                                                    v385[0] = v359;
                                                                                                                    v385[1] = "q";
                                                                                                                    v385[2] = v383;
                                                                                                                    if (InternalUtil.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v444 = InternalUtil.invokeMethodHandle();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (InternalUtil.spreadOf == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v444 = InternalUtil.spreadOf();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v391 = NewGlobalRef(v444);
                                                                                                                    v444 = sub_46EF4360ED20(a1, 32644, v391);
                                                                                                                }
                                                                                                                v393 = new Object[2];
                                                                                                                v397 = Integer.valueOf();
                                                                                                                v393[0] = v397;
                                                                                                                v401 = Long.valueOf();
                                                                                                                v393[1] = v401;
                                                                                                                v405 = InternalUtil.invokeSpread();
                                                                                                                v415 = Pattern.compile(v405);
                                                                                                                jx.O = v415;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)v415) == 255) {
                                                                                                        } else {
                                                                                                            v311 = v415 + 1;
                                                                                                        }
                                                                                                    }
                                                                                                    v428 = v311;
                                                                                                    v421 = v421;
                                                                                                    v416 = v429;
                                                                                                    v431 = v429 + 8;
                                                                                                    v417.m256i_i32[0] = v429 + 8;
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.substring == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v203 == 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v415 = v203.substring(v416);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(32641, v446))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v317 = NativeSupport.newString(stack);
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v446 = v317.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v319 = NewGlobalRef(v446);
                                                                                                        v316 = sub_46EF4360ED20(a1, 32641, v319);
                                                                                                    }
                                                                                                    if (self.getBytes == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (v415 == 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    v415 = v415.getBytes(v316);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v416 = v430;
                                                                                                    v417.m256i_i64[0] = v415;
                                                                                                    v417.m256i_i32[2] = 0;
                                                                                                    if (v415 == 0) {
                                                                                                        // goto LABEL_419;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[2] >= v415.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[2] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v322 = GetPrimitiveArrayCritical(v415, 0);
                                                                                                    v417.m256i_i32[0] = *(v322 + v417.m256i_i32[2]);
                                                                                                    ReleasePrimitiveArrayCritical(v415, v322, 2);
                                                                                                    v417.m256i_i64[0] = ((long)v417.m256i_u32[0]) << 56;
                                                                                                    v417.m256i_i64[1] = v415;
                                                                                                    v417.m256i_i32[4] = 1;
                                                                                                    if (v417.m256i_i32[4] >= v415.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v324 = GetPrimitiveArrayCritical(v415, 0);
                                                                                                    v417.m256i_i32[2] = *(v324 + v417.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v415, v324, 2);
                                                                                                    v417.m256i_i64[2] = 2;
                                                                                                    v417.m256i_i64[0] = ((long)v417.m256i_u8[8]) << 48;
                                                                                                    v417.m256i_i64[1] = v415;
                                                                                                    if (v417.m256i_i32[4] >= v415.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v326 = GetPrimitiveArrayCritical(v415, 0);
                                                                                                    v417.m256i_i32[2] = *(v326 + v417.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v415, v326, 2);
                                                                                                    v417.m256i_i64[2] = 3;
                                                                                                    v417.m256i_i64[0] = ((long)v417.m256i_u8[8]) << 40;
                                                                                                    v417.m256i_i64[1] = v415;
                                                                                                    if (v417.m256i_i32[4] >= v415.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v328 = GetPrimitiveArrayCritical(v415, 0);
                                                                                                    v417.m256i_i32[2] = *(v328 + v417.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v415, v328, 2);
                                                                                                    v417.m256i_i64[2] = 4;
                                                                                                    v417.m256i_i64[0] = ((long)v417.m256i_u8[8]) << 32;
                                                                                                    v417.m256i_i64[1] = v415;
                                                                                                    if (v417.m256i_i32[4] >= v415.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v330 = GetPrimitiveArrayCritical(v415, 0);
                                                                                                    v417.m256i_i32[2] = *(v330 + v417.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v415, v330, 2);
                                                                                                    v417.m256i_i64[2] = 5;
                                                                                                    v417.m256i_i64[0] = (int)(v417.m256i_i32[2] << 24);
                                                                                                    v417.m256i_i64[1] = v415;
                                                                                                    if (v417.m256i_i32[4] >= v415.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v332 = GetPrimitiveArrayCritical(v415, 0);
                                                                                                    v417.m256i_i32[2] = *(v332 + v417.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v415, v332, 2);
                                                                                                    v417.m256i_i64[2] = 6;
                                                                                                    v417.m256i_i64[0] = v417.m256i_u8[8] << 16;
                                                                                                    v417.m256i_i64[1] = v415;
                                                                                                    if (v417.m256i_i32[4] >= v415.length) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    if (v417.m256i_i32[4] < 0) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v334 = GetPrimitiveArrayCritical(v415, 0);
                                                                                                    v417.m256i_i32[2] = *(v334 + v417.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v415, v334, 2);
                                                                                                    v417.m256i_i64[2] = 7;
                                                                                                    v417.m256i_i64[0] = (int)(v417.m256i_i16[4] << 8);
                                                                                                    v417.m256i_i64[1] = v415;
                                                                                                    if ((v417.m256i_i32[4] >= v415.length) || (v417.m256i_i32[4] < 0)) {
                                                                                                        // goto LABEL_360;
                                                                                                    }
                                                                                                    v336 = GetPrimitiveArrayCritical(v415, 0);
                                                                                                    v417.m256i_i32[2] = *(v336 + v417.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v415, v336, 2);
                                                                                                    *v417.m256i_i8 = v417.m256i_u8[8] | ((int)v417.m256i_u64[0]);
                                                                                                    *(v417.m256i_u64[1]) = *v417.m256i_i8;
                                                                                                    v417.m256i_i64[0] = v417.m256i_i64[2];
                                                                                                    v417.m256i_i32[2] = 8;
                                                                                                    v417.m256i_i64[1] = new byte[8];
                                                                                                    ++v430;
                                                                                                    if (v417.m256i_i64[1] == 0) {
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
                                                                // goto LABEL_360;
                                                            }
                                                        }
                                                        // goto LABEL_419;
                                                    }
                                                }
                                            }
                                            v416 = v89 + v431;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v74 == 0) {
                                                // goto LABEL_419;
                                            }
                                            v415 = v74.charAt(v416);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v201) == 255) {
                                            } else {
                                                v128 = v201 + 1;
                                            }
                                        }
                                        v421 = v128;
                                        v133 = v201 + 1;
                                        v416 = v201 + 1;
                                        v134 = (int)(((int)(v416 >>> 32)) >>> 32);
                                        v417.m256i_i32[2] = v415;
                                        v134 = (v415 + v201) + 1;
                                        v417.m256i_i64[0] = v134;
                                        if (v74 == 0) {
                                            // goto LABEL_419;
                                        }
                                        v415 = v74.substring(v416);
                                        v95 = v430 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_419:
            // label LABEL_420:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
