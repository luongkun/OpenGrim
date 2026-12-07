package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/pk
public class pk {

    private static int E; // I
    private static int j; // I
    private static int L; // I
    private static int k; // I
    private static int b; // I
    private static int T; // I
    private static int Q; // I
    private static int x; // I
    private static int y; // I
    private static AY[] F; // [La/AY;
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public pk() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ef2ce30  ((La/Tc;La/Pg;)La/Ta;)
    // lift confidence: low
    public static Ta p(Tc arg0, Pg arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, CallStaticIntMethodA x1, CallStaticObjectMethodA x9, ExceptionCheck x211, ExceptionClear x14, ExceptionOccurred x23, GetArrayLength x4, GetObjectArrayElement x4, GetStaticLongField x1, GetStaticObjectField x46, IsInstanceOf x12, NewGlobalRef x18, NewObjectArray x76, NewStringUTF x36, PopLocalFrame x2, SetObjectArrayElement x211, Throw x5, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3ef39c80  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            int v35;
            int v37;
            long v39;
            byte v42;
            int v44;
            int v54;
            long v61;
            long v63;
            long v66;
            long v72;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v93;
            long v95;
            long v98;
            long v99;
            long v105;
            long v106;
            long v110;
            long v112;
            long v114;
            long v118;
            byte v120;
            long v122;
            long v123;
            long v126;
            long v128;
            long v135;
            long v140;
            long v149;
            long v151;
            long v157;
            long v161;
            long v166;
            long v167;
            long v171;
            long v173;
            long v175;
            long v182;
            long v187;
            long v196;
            long v198;
            long v205;
            long v207;
            long v214;
            long v216;
            long v221;
            long v222;
            long v227;
            long v229;
            long v232;
            long v233;
            long v235;
            long v241;
            long v247;
            long v250;
            int v251;
            long v252;
            long v253;
            long v256;
            long v258;

        v251 = arg0;
        DWORD2(v251) = 2;
        if (arg0 == 0) {
            // label LABEL_79:
            // goto LABEL_80;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_80;
        }
        v251 = arg0[2];
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // label LABEL_85:
            // label LABEL_86:
            // label LABEL_80:
            // goto LABEL_82;
        }
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (self.longValue == 0) {
            // goto LABEL_82;
        }
        if (((long)v251) == 0) {
            // goto LABEL_79;
        }
        v251 = v251.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        v251 = arg0;
        DWORD2(v251) = 0;
        if (arg0 == 0) {
            // goto LABEL_79;
        }
        if (((SDWORD2(v251)) >= arg0.length) || ((SDWORD2(v251)) < 0)) {
            // goto LABEL_3;
        }
        v251 = arg0[length];
        if (String[].class == 0) {
            // goto LABEL_82;
        }
        if ((v251 instanceof String[]) == 0) {
            // label LABEL_87:
            // goto LABEL_86;
        }
        if (pk.class == 0) {
            // goto LABEL_82;
        }
        if (pk.a == 0) {
            // goto LABEL_82;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        v21 = pk.a ^ v251;
        v251 = v21;
        if (((int)(NativeSupport.raw(22570, v253))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_82;
            }
            if (lookup == 0) {
                // goto LABEL_82;
            }
            v61 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            // goto LABEL_82;
            if (Class.class == 0) {
                // goto LABEL_82;
            }
            v63 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_82;
            }
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_82;
            }
            v63[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_82;
            }
            v63[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_82;
            }
            v72 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_82;
            }
            if (self.findStatic == 0) {
                // goto LABEL_82;
            }
            v252 = v61.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            // goto LABEL_82;
            if (Class.class == 0) {
                // goto LABEL_82;
            }
            v75 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_82;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_82;
            }
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_82;
            }
            v84 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (Object.class == 0) {
                // goto LABEL_82;
            }
            v86 = new Object[3];
            v86[0] = v61;
            v86[1] = "y";
            v86[2] = v84;
            if (InternalUtil.class == 0) {
                // goto LABEL_82;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_82;
            }
            v253 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_82;
            }
            v253 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            v92 = NewGlobalRef(v253);
            v253 = sub_46EF4360ED20(a1, 22570, v92);
        }
        if (Object.class == 0) {
            // goto LABEL_82;
        }
        v23 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_82;
        }
        v28 = Long.valueOf();
        v23[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_82;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_82;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        v250 = 0;
        v251 = v251;
        if (v251 == 0) {
            // goto LABEL_79;
        }
        if (v21 <= 0) {
            v35 = -(v21 != 0);
        }
        v256 = v35;
        v258 = v21 > 0xDB83BB47D6AE2F09;
        // label LABEL_32:
        v39 = env;
        v251 = NativeSupport.raw(a1, v251);
        if (((int)v250) >= ((int)v251)) {
            // label LABEL_114:
            v250 = -1;
            if (0 != 0) {
                // label LABEL_115:
                PopLocalFrame(0);
            }
            return 0;
        }
        v251 = 1;
        if (arg0 == 0) {
            // goto LABEL_79;
        }
        if ((((int)v251) >= arg0.length) || (((int)v251) < 0)) {
            // goto LABEL_3;
        }
        v250 = arg0[v251];
        if (List.class == 0) {
            // goto LABEL_82;
        }
        v42 = v250 instanceof List;
        if (v42 == 0) {
            // goto LABEL_85;
        }
        if (List.class == 0) {
            // goto LABEL_82;
        }
        if (self.iterator == 0) {
            // goto LABEL_82;
        }
        if (v250 == 0) {
            // goto LABEL_79;
        }
        v250 = v250.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (Iterator.class == 0) {
            // goto LABEL_82;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_82;
            }
            if (v250 == 0) {
                // goto LABEL_79;
            }
            v250 = (int)(v250.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (((int)v250) == 0) {
                v251 = 0xDB83BB47D6AE2F0A;
                v54 = v258 + 0;
                // label LABEL_74:
                // label LABEL_75:
                if (v33 != 0) {
                    // goto LABEL_114;
                }
                v37 = 0 + 1;
                if (v37 >= 0x100) {
                }
                v250 = v54;
                v251 = v251;
                if (v251 == 0) {
                    // goto LABEL_79;
                }
                // goto LABEL_32;
            }
            if (self.next == 0) {
                // goto LABEL_82;
            }
            if (v250 == 0) {
                // goto LABEL_79;
            }
            v250 = v250.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (String.class == 0) {
                // goto LABEL_82;
            }
            if ((v250 instanceof String) == 0) {
                // goto LABEL_87;
            }
            v251 = __PAIR64__((int)(v21 >>> 32), v256);
            if (v21 <= 0) {
                // goto LABEL_75;
            }
            if (v33 != 0) {
                // goto LABEL_74;
            }
            if (v250 == 0) {
                // goto LABEL_66;
            }
            v250 = (int)(sub_46EF4360F560(a1, v250));
            if (NativeSupport.hasException()) {
                v93 = NativeSupport.exceptionOccurred();
                v95 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                        v120 = v93 instanceof Pl;
                        // goto LABEL_183;
                    }
                    0 = 0x8830051AA66BC341;
                    *((&0) + 1) = v21;
                    if (((int)(NativeSupport.raw(22573, v253))) != 0) {
                        // goto LABEL_119;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_142;
                    }
                    if (lookup == 0) {
                        // goto LABEL_142;
                    }
                    v205 = Object.lookup();
                    // goto LABEL_142;
                    v98 = env;
                    if (Class.class == 0) {
                        // goto LABEL_251;
                    }
                    v207 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v98 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_251;
                    }
                    NativeSupport.raw(a1, v207, 0, MethodHandles.Lookup.class);
                    v98 = env;
                    if (String.class == 0) {
                        // goto LABEL_251;
                    }
                    NativeSupport.raw(a1, v207, 1, String.class);
                    v98 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_251;
                    }
                    NativeSupport.raw(a1, v207, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_142;
                    }
                    v214 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_142;
                    }
                    // goto LABEL_142;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_142;
                    }
                    v216 = env;
                    if (self.findStatic == 0) {
                        v118 = NativeSupport.raw(a1);
                        // goto LABEL_143;
                    }
                    v247 = NativeSupport.raw(a1, aBxes);
                    v205.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_142;
                    }
                    v221 = env;
                    v222 = NativeSupport.raw(a1, 3, Class.class, 0, v247, v214);
                    v221 = env;
                    NativeSupport.raw(a1, v222, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_248;
                    }
                    v227 = env;
                    if (Long.TYPE == 0) {
                        v233 = NativeSupport.raw(a1);
                        // goto LABEL_264;
                    }
                    v229 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v222[1] = v229;
                    v222[2] = Long.TYPE;
                    // label LABEL_248:
                    // label LABEL_264:
                    if ((v233 instanceof Pl) == 0) {
                        Throw(v233);
                        // goto LABEL_82;
                    }
                    // goto LABEL_185;
                    v221 = env;
                    v235 = NativeSupport.raw(a1, 3, Object.class, 0, v222);
                    v235[0] = v205;
                    v235[1] = "y";
                    v235[2] = v232;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_248;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_248;
                    }
                    v253 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_248;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_248;
                    }
                    v253 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_248;
                    }
                    v241 = NewGlobalRef(v253);
                    v253 = sub_46EF4360ED20(a1, 22573, v241);
                    // label LABEL_119:
                    v98 = env;
                    v99 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v99[0] = v233;
                    if (Long.class == 0) {
                        // goto LABEL_142;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_142;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_142;
                    }
                    v105 = Long.valueOf();
                    v99[1] = v105;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_142;
                    }
                    v106 = Long.valueOf();
                    v99[2] = v106;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_142;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_142;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_142;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_142;
                    }
                    v110 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_142;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_142;
                    }
                    if (v110 != 0) {
                        Throw();
                        // goto LABEL_142;
                    }
                    // goto LABEL_140;
                    // label LABEL_251:
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_143;
                    v233 = NativeSupport.raw(a1);
                    // goto LABEL_264;
                    v93 = NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_197;
            }
            if (((int)v110) != 0) {
                // goto LABEL_66;
            }
            v251 = 0;
            if (v251 == 0) {
                v112 = env;
                if (NullPointerException.class == 0) {
                    v93 = NativeSupport.raw(a1);
                    v114 = env;
                    if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                        // goto LABEL_197;
                    }
                    // label LABEL_184:
                    // label LABEL_185:
                    v251 = 0x8830051AA66BC341;
                    *((v251) + 1) = v21;
                    if (((int)(NativeSupport.raw(22574, v253))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_82;
                        }
                        if (lookup == 0) {
                            // goto LABEL_82;
                        }
                        v173 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        // goto LABEL_82;
                        if (Class.class == 0) {
                            // goto LABEL_82;
                        }
                        v175 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_82;
                        }
                        v175[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_82;
                        }
                        v175[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_82;
                        }
                        v175[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_82;
                        }
                        v182 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        // goto LABEL_82;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_82;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_82;
                        }
                        v173.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        // goto LABEL_82;
                        if (Class.class == 0) {
                            // goto LABEL_82;
                        }
                        v187 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_82;
                        }
                        v187[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_82;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_82;
                        }
                        v187[1] = Long.TYPE;
                        v187[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_82;
                        }
                        v196 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_82;
                        }
                        v198 = new Object[3];
                        v198[0] = v173;
                        v198[1] = "y";
                        v198[2] = v196;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_82;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_82;
                        }
                        v253 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_82;
                        }
                        v253 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_82;
                        }
                        v157 = NewGlobalRef(v253);
                        // label LABEL_226:
                        v253 = sub_46EF4360ED20(a1, 22574, v157);
                    }
                    // label LABEL_186:
                    v161 = new Object[3];
                    v161[0] = v93;
                    v166 = Long.valueOf();
                    v161[1] = v166;
                    v167 = Long.valueOf();
                    v161[2] = v167;
                    v171 = InternalUtil.invokeSpread();
                    if (v171 == 0) {
                        // goto LABEL_79;
                    }
                    Throw();
                    // goto LABEL_82;
                    // label LABEL_179:
                    NativeSupport.raw(a1);
                    // label LABEL_197:
                    Throw(v93);
                    // goto LABEL_82;
                }
                // label LABEL_141:
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_142:
                v118 = NativeSupport.exceptionOccurred();
                // label LABEL_143:
                v114 = env;
                if (Pl.class == 0) {
                    // goto LABEL_179;
                }
                v120 = NativeSupport.raw(a1, v118, Pl.class);
                // label LABEL_183:
                if (v120 != 0) {
                    // goto LABEL_184;
                }
                // goto LABEL_197;
            }
            if ((((int)v251) >= v251.length) || (((int)v251) < 0)) {
                // label LABEL_140:
                v112 = env;
                // goto LABEL_141;
                v118 = NativeSupport.raw(a1);
                // goto LABEL_143;
            }
            v250 = v251[v251];
            v251 = v250;
            if (String.class == 0) {
                // goto LABEL_147;
            }
            if (self.contains == 0) {
                // goto LABEL_147;
            }
            if (v250 == 0) {
                break;
            }
            v250 = v250.contains(v251);
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            v251 = 0;
            if (((int)v250) != 0) {
                v250 = 0;
                if (0 != 0) {
                    // goto LABEL_115;
                }
                return 0;
            }
            // label LABEL_66:
            if (0 >= 0xFF) {
            } else {
                ++v44;
            }
            if (Iterator.class == 0) {
                // goto LABEL_82;
            }
        }
        v122 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_147:
            v123 = NativeSupport.exceptionOccurred();
        } else {
            v123 = NativeSupport.raw(a1);
        }
        v114 = env;
        if (Pl.class == 0) {
            // goto LABEL_179;
        }
        if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
            // goto LABEL_197;
        }
        v251 = 0x8830051AA66BC341;
        *((v251) + 1) = v21;
        if (((int)(NativeSupport.raw(22575, v253))) != 0) {
            // goto LABEL_186;
        }
        v126 = Object.lookup();
        v128 = new Class[3];
        v128[0] = MethodHandles.Lookup.class;
        v128[1] = String.class;
        v128[2] = MethodType.class;
        v135 = MethodType.methodType();
        v126.findStatic();
        v140 = new Class[3];
        v140[0] = Object.class;
        v140[1] = Long.TYPE;
        v140[2] = Long.TYPE;
        v149 = MethodType.methodType();
        v151 = new Object[3];
        v151[0] = v126;
        v151[1] = "y";
        v151[2] = v149;
        v253 = InternalUtil.invokeMethodHandle();
        v253 = InternalUtil.spreadOf();
        v157 = NewGlobalRef(v253);
        // goto LABEL_226;
        // label LABEL_82:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ef3ca00  (([Ljava/lang/Object;)[Ljava/lang/String;)
    // lift confidence: low
    private static String[] d(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x2, CallObjectMethodA x4, CallStaticObjectMethodA x3, ExceptionCheck x291, ExceptionClear x40, ExceptionOccurred x82, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x60, IsInstanceOf x41, NewGlobalRef x36, NewObjectArray x104, NewString x10, NewStringUTF x52, PopLocalFrame x2, SetObjectArrayElement x309, Throw x12, ThrowN
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3ef4ec30  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String y(Object[] arg0) {
            byte v7;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            int v32;
            int v33;
            int v35;
            int v37;
            long v43;
            long v50;
            long v52;
            long v55;
            long v61;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v85;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            byte v103;
            long v105;
            long v106;
            long v110;
            long v117;
            long v119;
            long v124;
            long v125;
            long v130;
            long v132;
            long v135;
            long v136;
            long v138;
            long v140;
            long v145;
            long v146;
            long v150;
            long v153;
            long v155;
            long v162;
            long v167;
            long v176;
            long v178;
            long v184;
            long v186;
            long v188;
            long v194;
            long v199;
            long v203;
            long v204;
            long v205;
            long v206;
            long v208;
            long v210;

        v206 = 0;
        if (arg0 == 0) {
            // goto LABEL_160;
        }
        if (arg0.length <= 0) {
            // label LABEL_51:
            // goto LABEL_161;
        }
        if (Long.class == 0) {
            // goto LABEL_163;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_53:
            // goto LABEL_161;
        }
        if (Long.class == 0) {
            // goto LABEL_163;
        }
        if (self.longValue == 0) {
            // goto LABEL_163;
        }
        if (arg0[0] == 0) {
            // goto LABEL_160;
        }
        v205 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        v206 = 1;
        if (arg0 == 0) {
            // label LABEL_160:
            // label LABEL_161:
            // goto LABEL_163;
        }
        if ((((int)v206) >= arg0.length) || ((v206 & 0x80000000) != 0)) {
            // goto LABEL_51;
        }
        v205 = arg0[v206];
        if (String.class == 0) {
            // goto LABEL_163;
        }
        if ((v205 instanceof String) == 0) {
            // goto LABEL_53;
        }
        if (pk.class == 0) {
            // goto LABEL_163;
        }
        if (pk.a == 0) {
            // goto LABEL_163;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        v18 = pk.a ^ v205;
        if (((int)(NativeSupport.raw(22625, v208))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_163;
            }
            if (lookup == 0) {
                // goto LABEL_163;
            }
            v50 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            // goto LABEL_163;
            if (Class.class == 0) {
                // goto LABEL_163;
            }
            v52 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_163;
            }
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_163;
            }
            v52[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_163;
            }
            v52[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_163;
            }
            v61 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_163;
            }
            if (self.findStatic == 0) {
                // goto LABEL_163;
            }
            v203 = v50.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            // goto LABEL_163;
            if (Class.class == 0) {
                // goto LABEL_163;
            }
            v64 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_163;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_163;
            }
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_163;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            if (Object.class == 0) {
                // goto LABEL_163;
            }
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "y";
            v75[2] = v73;
            if (InternalUtil.class == 0) {
                // goto LABEL_163;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_163;
            }
            v208 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_163;
            }
            v208 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
            v81 = NewGlobalRef(v208);
            v208 = sub_46EF4360ED20(a1, 22625, v81);
        }
        if (Object.class == 0) {
            // goto LABEL_163;
        }
        v20 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_163;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_163;
        }
        v25 = Long.valueOf();
        v20[0] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        v26 = Long.valueOf();
        v20[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_163;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_163;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        v204 = 0;
        v205 = sub_46EF4360F510(a1, v205);
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        v32 = -(v18 != 0);
        if (v18 > 0) {
        }
        v210 = 1;
        v33 = -(v18 != 0xE08B559618AADCAF);
        if (v18 < 0xE08B559618AADCAF) {
        }
        v203 = 1;
        while (1) {
            if (((int)v204) >= ((int)v205)) {
                // label LABEL_81:
                v205 = 0;
                // goto LABEL_115;
            }
            v206 = ((int)v203) | 0xE08B559600000000;
            if (v18 < 0xE08B559618AADCAF) {
                if (v30 != 0) {
                    // label LABEL_83:
                    if (0 != 0) {
                        PopLocalFrame(v205);
                    }
                    return null;
                }
                v205 = 0;
                // label LABEL_114:
                // label LABEL_115:
                v206 = 0;
                if (String.class == 0) {
                    // goto LABEL_163;
                }
                if (self.substring == 0) {
                    // goto LABEL_163;
                }
                if (v205 == 0) {
                    // goto LABEL_160;
                }
                v204 = v205.substring(v205);
                if (NativeSupport.hasException()) {
                    // goto LABEL_163;
                }
                if (self.trim == 0) {
                    // goto LABEL_163;
                }
                if (v204 == 0) {
                    // goto LABEL_160;
                }
                v204 = v204.trim();
                if (NativeSupport.hasException()) {
                    // goto LABEL_163;
                }
                // goto LABEL_83;
            }
            if (v30 != 0) {
                // goto LABEL_83;
            }
            v206 = __PAIR64__((int)(v18 >>> 32), v210);
            if (v18 < 0) {
                // goto LABEL_114;
            }
            if (String.class == 0) {
                // goto LABEL_87;
            }
            if (self.charAt == 0) {
                // goto LABEL_87;
            }
            if (v204 == 0) {
                break;
            }
            v204 = v204.charAt(&0);
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (Character.class == 0) {
                // goto LABEL_87;
            }
            if (Character.class == 0) {
                // goto LABEL_87;
            }
            v43 = env;
            if (Character.isLetterOrDigit == 0) {
                v84 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            v204 = NativeSupport.raw(a1, Character.class, Character.isLetterOrDigit, v204);
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (((int)v204) != 0) {
                // goto LABEL_81;
            }
            if (0 >= 0xFF) {
                v204 = *((&0) + 1);
            } else {
                ++v35;
            }
            v204 = ++v37;
            v205 = sub_46EF4360F510(a1, v205);
            if (NativeSupport.hasException()) {
                // goto LABEL_163;
            }
        }
        v83 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_87:
            v84 = NativeSupport.exceptionOccurred();
        } else {
            v84 = NativeSupport.raw(a1);
        }
        // label LABEL_88:
        v87 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_105:
            // goto LABEL_195;
        }
        if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
            v103 = v84 instanceof Pl;
            // goto LABEL_146;
        }
        if (((int)(NativeSupport.raw(22631, v208))) != 0) {
            // goto LABEL_91;
        }
        if (Object.class == 0) {
            // goto LABEL_110;
        }
        if (lookup == 0) {
            // goto LABEL_110;
        }
        v105 = Object.lookup();
        // goto LABEL_110;
        v90 = env;
        if (Class.class == 0) {
            // goto LABEL_143;
        }
        v110 = NativeSupport.raw(a1, 3, Class.class, 0);
        v90 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_143;
        }
        NativeSupport.raw(a1, v110, 0, MethodHandles.Lookup.class);
        v90 = env;
        if (String.class == 0) {
            // goto LABEL_143;
        }
        NativeSupport.raw(a1, v110, 1, String.class);
        v90 = env;
        if (MethodType.class == 0) {
            // goto LABEL_143;
        }
        NativeSupport.raw(a1, v110, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_110;
        }
        v117 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        // goto LABEL_110;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_110;
        }
        v119 = env;
        if (self.findStatic == 0) {
            v106 = NativeSupport.raw(a1);
            // goto LABEL_144;
        }
        v199 = NativeSupport.raw(a1, aBxes);
        v105.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (Pl.class == 0) {
            v85 = NativeSupport.exceptionOccurred();
            // goto LABEL_105;
        }
        v124 = env;
        if (Class.class == 0) {
            // goto LABEL_209;
        }
        v125 = NativeSupport.raw(a1, 3, Class.class, 0, v199, v117, MethodHandles.Lookup.class);
        v124 = env;
        if (Object.class == 0) {
            // goto LABEL_209;
        }
        NativeSupport.raw(a1, v125, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_142;
        }
        v130 = env;
        if (Long.TYPE != 0) {
            v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v125[1] = v132;
            v125[2] = Long.TYPE;
            // label LABEL_142:
            // goto LABEL_210;
            v124 = env;
            v188 = NativeSupport.raw(a1, 3, Object.class, 0, v125);
            v188[0] = v105;
            v188[1] = "y";
            v188[2] = v135;
            if (InternalUtil.class == 0) {
                // goto LABEL_142;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_142;
            }
            v208 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_142;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_142;
            }
            v208 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_142;
            }
            v194 = NewGlobalRef(v208);
            v208 = sub_46EF4360ED20(a1, 22631, v194);
            // label LABEL_91:
            v90 = env;
            v91 = NativeSupport.raw(a1, 3, Object.class, 0, v20);
            v91[0] = v84;
            v97 = Long.valueOf();
            v91[1] = v97;
            v98 = Long.valueOf();
            v91[2] = v98;
            v102 = InternalUtil.invokeSpread();
            if (v102 != 0) {
                Throw();
                // goto LABEL_110;
            }
            v186 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_110;
            v106 = NativeSupport.raw(a1);
            // label LABEL_144:
            v138 = env;
            if (Pl.class != 0) {
                v103 = NativeSupport.raw(a1, v106, Pl.class);
                // label LABEL_146:
                if (v103 != 0) {
                    // goto LABEL_148;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_195:
            Throw(v106);
            // goto LABEL_163;
            // label LABEL_110:
            v106 = NativeSupport.exceptionOccurred();
            // goto LABEL_144;
            // label LABEL_143:
            v106 = NativeSupport.raw(a1);
            // goto LABEL_144;
            // label LABEL_209:
            v136 = NativeSupport.raw(a1);
        } else {
            v136 = NativeSupport.raw(a1);
        }
        // label LABEL_210:
        if ((v136 instanceof Pl) != 0) {
            // label LABEL_148:
            if (((int)(NativeSupport.raw(22632, v208))) != 0) {
                // label LABEL_149:
                v140 = new Object[3];
                v140[0] = v136;
                v145 = Long.valueOf();
                v140[1] = v145;
                v146 = Long.valueOf();
                v140[2] = v146;
                v150 = InternalUtil.invokeSpread();
                if (v150 == 0) {
                    // goto LABEL_160;
                }
                Throw();
            } else {
                v153 = Object.lookup();
                v155 = new Class[3];
                v155[0] = MethodHandles.Lookup.class;
                v155[1] = String.class;
                v155[2] = MethodType.class;
                v162 = MethodType.methodType();
                v153.findStatic();
                v167 = new Class[3];
                v167[0] = Object.class;
                v167[1] = Long.TYPE;
                v167[2] = Long.TYPE;
                v176 = MethodType.methodType();
                v178 = new Object[3];
                v178[0] = v153;
                v178[1] = "y";
                v178[2] = v176;
                v208 = InternalUtil.invokeMethodHandle();
                v208 = InternalUtil.spreadOf();
                v184 = NewGlobalRef(v208);
                v208 = sub_46EF4360ED20(a1, 22632, v184);
                // goto LABEL_149;
            }
        } else {
            Throw(v136);
        }
        // label LABEL_163:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ef50f80  (([Ljava/lang/Object;)[Z)
    // lift confidence: low
    private static boolean[] v(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticIntMethodA x2, CallStaticObjectMethodA x6, CallStaticVoidMethodA x2, ExceptionCheck x172, ExceptionClear x17, ExceptionOccurred x27, GetArrayLength x11, GetObjectArrayElement x7, GetStaticLongField x1, GetStaticObjectField x38, IsInstanceOf x14, NewBooleanArray x1, NewGlobalRef x15, NewObjectArray x61, NewStringUTF x30, PopLocalFrame x2, SetByteArrayRegion x2, SetObjectArrayElement x171,
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3ef5beb0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int R(Object[] arg0) {
            byte v10;
            long v32;
            long v36;
            long v38;
            long v44;
            long v45;
            long v49;
            int v54;
            int v55;
            long v58;
            long v60;
            long v62;
            long v63;
            long v69;
            long v71;
            long v77;
            long v80;
            long v85;
            long v87;
            long v89;
            long v95;
            long v97;
            long v98;
            long v102;
            long v106;
            long v110;
            long v115;
            long v117;
            long v118;
            long v124;
            long v126;
            long v132;
            long v135;
            long v140;
            long v142;
            long v144;
            long v150;
            long v152;
            long v156;
            long v160;
            long v164;
            int v170;
            long v177;
            long v186;
            long v191;
            long v193;
            long v195;
            long v200;
            long v201;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v220;
            long v225;
            long v234;
            long v236;
            long v242;
            long v246;
            long v255;
            long v256;
            long v262;
            long v263;
            long v267;
            byte v268;
            long v270;
            long v271;
            long v273;
            long v280;
            long v282;
            long v288;
            long v289;
            long v294;
            long v296;
            long v299;
            long v301;
            long v307;
            long v310;
            long v315;
            long v316;
            long v320;
            long v322;
            long v324;
            long v331;
            long v336;
            long v345;
            long v347;
            long v354;
            long v357;
            long v362;
            long v369;
            long v370;
            long v371;
            long v374;
            long v375;
            long v378;
            long v384;
            long v387;
            long v396;

        v371 = 5;
        if (arg0 == 0) {
            // goto LABEL_176;
        }
        if (arg0.length <= 5) {
            // label LABEL_3:
            // goto LABEL_177;
        }
        if (Integer.class == 0) {
            // goto LABEL_179;
        }
        v10 = arg0[5] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_183:
            // label LABEL_177:
            // goto LABEL_179;
        }
        if (Integer.class == 0) {
            // goto LABEL_179;
        }
        if (self.intValue == 0) {
            // goto LABEL_179;
        }
        if (arg0[5] == 0) {
            // goto LABEL_176;
        }
        v370 = arg0[5].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v371 = 3;
        if (arg0 == 0) {
            // goto LABEL_176;
        }
        if ((((int)v371) >= arg0.length) || (((int)v371) < 0)) {
            // goto LABEL_3;
        }
        v370 = arg0[v371];
        if ((v370 instanceof Integer) == 0) {
            // goto LABEL_184;
        }
        if (v370 == 0) {
            // goto LABEL_176;
        }
        v370 = v370.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v371 = 2;
        if (arg0 == 0) {
            // goto LABEL_176;
        }
        if ((((int)v371) >= arg0.length) || (((int)v371) < 0)) {
            // goto LABEL_3;
        }
        v370 = arg0[v371];
        if (boolean[].class == 0) {
            // goto LABEL_179;
        }
        if ((v370 instanceof boolean[]) == 0) {
            // goto LABEL_184;
        }
        v371 = 0;
        if (arg0 == 0) {
            // label LABEL_176:
            // goto LABEL_177;
        }
        if ((((int)v371) >= arg0.length) || (((int)v371) < 0)) {
            // goto LABEL_3;
        }
        v370 = arg0[v371];
        if (String[][].class == 0) {
            // goto LABEL_179;
        }
        if ((v370 instanceof String[][]) == 0) {
            // label LABEL_184:
            // goto LABEL_183;
        }
        v371 = 4;
        if (arg0 == 0) {
            // goto LABEL_176;
        }
        if ((((int)v371) >= arg0.length) || (((int)v371) < 0)) {
            // goto LABEL_3;
        }
        v370 = arg0[v371];
        if (String.class == 0) {
            // goto LABEL_179;
        }
        if ((v370 instanceof String) == 0) {
            // goto LABEL_184;
        }
        v371 = 1;
        if (arg0 == 0) {
            // goto LABEL_176;
        }
        if ((((int)v371) >= arg0.length) || (((int)v371) < 0)) {
            // goto LABEL_3;
        }
        v370 = arg0[v371];
        if ((v370 instanceof Integer) == 0) {
            // goto LABEL_184;
        }
        if (v370 == 0) {
            // goto LABEL_176;
        }
        v370 = v370.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v32 = (((long)((int)v370)) << 32) | ((int)(v370 << 24));
        v371 = 40;
        v370 = v370 & 0xFFFFFF;
        v369 = v370 | v32;
        if (pk.class == 0) {
            // goto LABEL_179;
        }
        if (pk.a == 0) {
            // goto LABEL_179;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v36 = v369 ^ pk.a;
        if (((int)(NativeSupport.raw(22645, v374))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            if (lookup == 0) {
                // goto LABEL_179;
            }
            v177 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (CallSite.class == 0) {
                // goto LABEL_179;
            }
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v375 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            v375[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_179;
            }
            v375[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v375[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_179;
            }
            v378 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            if (self.findStatic == 0) {
                // goto LABEL_179;
            }
            v378 = v177.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v186 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_179;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_179;
            }
            v186[0] = Long.TYPE;
            v191 = env;
            NativeSupport.raw(a1, v186, 1, Long.TYPE);
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v193 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            v195 = new Object[3];
            v195[0] = v177;
            v195[1] = "y";
            v195[2] = v193;
            if (InternalUtil.class == 0) {
                // goto LABEL_179;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_179;
            }
            v374 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_179;
            }
            v374 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            v200 = NewGlobalRef(v374);
            v374 = sub_46EF4360ED20(a1, 22645, v200);
        }
        if (Object.class == 0) {
            // goto LABEL_179;
        }
        v38 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_179;
        }
        v44 = Long.valueOf();
        v38[0] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v45 = Long.valueOf();
        v38[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_179;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_179;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v369 = 0;
        if (v370 == 0) {
            // goto LABEL_176;
        }
        v387 = v36 ^ 0x72F3932464A2BC01;
        while (1) {
            v378 = 0;
            v384 = 0;
            v370 = v370.length;
            if (((int)v369) >= ((int)v370)) {
                // label LABEL_213:
                v369 = 0;
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return 0;
            }
            v370 = v378;
            if ((((int)v370) >= v370.length) || (((int)v370) < 0)) {
                // goto LABEL_3;
            }
            v58 = v370[v370];
            if ((v370 > 0) && (v58 == 0)) {
                v370 = v370;
                if (v49 == 0) {
                    // goto LABEL_169;
                }
            }
            if (v370 > 0) {
                if ((v370 | v49) == 0) {
                    break;
                }
            }
            v371 = 9538;
            if (((int)(NativeSupport.raw(22658, v374))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_220;
                }
                if (lookup == 0) {
                    // goto LABEL_220;
                }
                v115 = Object.lookup();
                // goto LABEL_220;
                v117 = env;
                if (Class.class == 0) {
                    // goto LABEL_211;
                }
                v118 = NativeSupport.raw(a1, 3, Class.class, 0);
                v117 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_211;
                }
                NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
                v117 = env;
                if (String.class == 0) {
                    // goto LABEL_211;
                }
                NativeSupport.raw(a1, v118, 1, String.class);
                v117 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_211;
                }
                NativeSupport.raw(a1, v118, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_220;
                }
                v124 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                // goto LABEL_220;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_220;
                }
                v126 = env;
                if (self.findStatic == 0) {
                    v201 = NativeSupport.raw(a1);
                    // goto LABEL_221;
                }
                NativeSupport.raw(a1, "a");
                v115.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                if (Integer.class == 0) {
                    // goto LABEL_220;
                }
                v132 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_252;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v117 = env;
                if (Class.class == 0) {
                    // label LABEL_211:
                    v201 = NativeSupport.raw(a1);
                    // goto LABEL_221;
                }
                v135 = NativeSupport.raw(a1, 2, Class.class, 0);
                v135[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_220;
                }
                v132 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_252;
                }
                v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v135[1] = v140;
                if (MethodType.class == 0) {
                    // goto LABEL_220;
                }
                v142 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                v117 = env;
                if (Object.class == 0) {
                    // goto LABEL_211;
                }
                v144 = NativeSupport.raw(a1, 3, Object.class, 0, v135, v124);
                v144[0] = v115;
                v144[1] = "q";
                v144[2] = v142;
                if (InternalUtil.class == 0) {
                    // goto LABEL_220;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_220;
                }
                v374 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_220;
                }
                v374 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                v150 = NewGlobalRef(v374);
                v374 = sub_46EF4360ED20(a1, 22658, v150);
            }
            v117 = env;
            if (Object.class == 0) {
                // goto LABEL_211;
            }
            v152 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_220;
            }
            if (Integer.class == 0) {
                // goto LABEL_220;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_220;
            }
            v156 = Integer.valueOf();
            v152[0] = v156;
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_220;
            }
            v160 = Long.valueOf();
            v152[1] = v160;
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
            v164 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (Integer.class == 0) {
                // goto LABEL_220;
            }
            if (self.intValue == 0) {
                // goto LABEL_220;
            }
            v371 = v164.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (v58 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v371) >= v58.length) || (((int)v371) < 0)) {
                // label LABEL_217:
                // goto LABEL_218;
            }
            v370 = v58[v371];
            if (String.class == 0) {
                // goto LABEL_220;
            }
            if (self.equals == 0) {
                // goto LABEL_220;
            }
            if (v370 == 0) {
                // goto LABEL_215;
            }
            v369 = v370.equals(v370);
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (((int)v369) != 0) {
                // goto LABEL_164;
            }
            // label LABEL_171:
            if (v49 != 0) {
                // goto LABEL_213;
            }
            // label LABEL_172:
            if (((int)v384) >= 0xFF) {
            } else {
                v54 = v384 + 1;
            }
            v369 = v378 + 1;
            v55 = v378 + 1;
            if (v370 == 0) {
                // goto LABEL_176;
            }
        }
        v370 = 9538;
        if (((int)(NativeSupport.raw(22649, v374))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_262;
            }
            if (lookup == 0) {
                // goto LABEL_262;
            }
            v60 = Object.lookup();
            // goto LABEL_262;
            v62 = env;
            if (Class.class == 0) {
                // goto LABEL_216;
            }
            v63 = NativeSupport.raw(a1, 3, Class.class, 0);
            v62 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_216;
            }
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            v62 = env;
            if (String.class == 0) {
                // goto LABEL_216;
            }
            NativeSupport.raw(a1, v63, 1, String.class);
            v62 = env;
            if (MethodType.class == 0) {
                // goto LABEL_216;
            }
            NativeSupport.raw(a1, v63, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_262;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            // goto LABEL_262;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_262;
            }
            v71 = env;
            if (self.findStatic == 0) {
                v205 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, "a");
            v396 = v60.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (Integer.class == 0) {
                // goto LABEL_262;
            }
            v77 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_286;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v62 = env;
            if (Class.class == 0) {
                // label LABEL_216:
                v205 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            v80 = NativeSupport.raw(a1, 2, Class.class, 0);
            v80[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_262;
            }
            v77 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_286;
            }
            v85 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v80[1] = v85;
            if (MethodType.class == 0) {
                // goto LABEL_262;
            }
            v87 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            v62 = env;
            if (Object.class == 0) {
                // goto LABEL_216;
            }
            v89 = NativeSupport.raw(a1, 3, Object.class, 0, v80, v69);
            v89[0] = v60;
            v89[1] = "q";
            v89[2] = v87;
            if (InternalUtil.class == 0) {
                // goto LABEL_262;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_262;
            }
            v374 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_262;
            }
            v374 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            v95 = NewGlobalRef(v374);
            v374 = sub_46EF4360ED20(a1, 22649, v95);
        }
        v97 = env;
        v98 = NativeSupport.raw(a1, 2, Object.class, 0, v38);
        if (Integer.class == 0) {
            // goto LABEL_262;
        }
        if (Integer.class == 0) {
            // goto LABEL_262;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_262;
        }
        v102 = Integer.valueOf();
        v98[0] = v102;
        if (NativeSupport.hasException()) {
            // goto LABEL_262;
        }
        if (Long.class == 0) {
            // goto LABEL_262;
        }
        if (Long.class == 0) {
            // goto LABEL_262;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_262;
        }
        v106 = Long.valueOf();
        v98[1] = v106;
        if (NativeSupport.hasException()) {
            // goto LABEL_262;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_262;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_262;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_262;
        }
        v110 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_262;
        }
        if (Integer.class == 0) {
            // goto LABEL_262;
        }
        if (self.intValue == 0) {
            // goto LABEL_262;
        }
        v370 = v110.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_262;
        }
        if (v58 != 0) {
            if ((((int)v370) < v58.length) && (((int)v370) >= 0)) {
                v369 = v58[v370];
                v369 = (int)(sub_46EF4360F560(a1, v369));
                if (NativeSupport.hasException()) {
                    // goto LABEL_262;
                }
                if (((int)v369) != 0) {
                    // label LABEL_169:
                    // goto LABEL_172;
                }
                // label LABEL_164:
                v370 = v378;
                v371 = 1;
                if (v370 == 0) {
                    // label LABEL_215:
                    // label LABEL_218:
                    v132 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_220:
                        v201 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_252:
                        v201 = NativeSupport.raw(a1);
                    }
                    // label LABEL_221:
                    v209 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_329;
                    }
                    if ((NativeSupport.raw(a1, v201, Pl.class)) == 0) {
                        // goto LABEL_330;
                    }
                    if (((int)(NativeSupport.raw(22662, v374))) != 0) {
                        // goto LABEL_318;
                    }
                    v211 = Object.lookup();
                    v213 = new Class[3];
                    v213[0] = MethodHandles.Lookup.class;
                    v213[1] = String.class;
                    v213[2] = MethodType.class;
                    v220 = MethodType.methodType();
                    v211.findStatic();
                    v225 = new Class[3];
                    v225[0] = Object.class;
                    v225[1] = Long.TYPE;
                    v225[2] = Long.TYPE;
                    v234 = MethodType.methodType();
                    v236 = new Object[3];
                    v236[0] = v211;
                    v236[1] = "y";
                    v236[2] = v234;
                    v374 = InternalUtil.invokeMethodHandle();
                    v374 = InternalUtil.spreadOf();
                    v242 = NewGlobalRef(v374);
                    // goto LABEL_359;
                    // goto LABEL_179;
                }
                if ((0xD2F245EC968D9983 >= v370.length) || (0xD2F245EC968D9983 < 0)) {
                    // goto LABEL_217;
                }
                NativeSupport.setByteArrayRegion(v370, 0xD2F245EC968D9983, 1, v36);
                v170 = 0 + 1;
                // goto LABEL_171;
            }
        }
        v77 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_262:
            v205 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_286:
            v205 = NativeSupport.raw(a1);
        }
        // label LABEL_263:
        v246 = env;
        if ((NativeSupport.raw(a1, v205, Pl.class)) != 0) {
            // goto LABEL_265;
        }
        v268 = v205 instanceof Pl;
        // label LABEL_315:
        if (v268 != 0) {
            // goto LABEL_316;
        }
        // goto LABEL_330;
        // goto LABEL_279;
        v207 = NativeSupport.raw(a1);
        v246 = env;
        if (Pl.class == 0) {
            // label LABEL_279:
            NativeSupport.raw(a1);
            // label LABEL_280:
            // goto LABEL_330;
        }
        if ((NativeSupport.raw(a1, v207, Pl.class)) == 0) {
            if ((v207 instanceof Pl) == 0) {
                // goto LABEL_330;
            }
            // label LABEL_316:
            // label LABEL_317:
            if (((int)(NativeSupport.raw(22656, v374))) != 0) {
                // label LABEL_318:
                v310 = new Object[3];
                v310[0] = v207;
                v315 = Long.valueOf();
                v310[1] = v315;
                v316 = Long.valueOf();
                v310[2] = v316;
                v320 = InternalUtil.invokeSpread();
                if (v320 == 0) {
                    // goto LABEL_176;
                }
                Throw();
                // goto LABEL_179;
            }
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            if (lookup == 0) {
                // goto LABEL_179;
            }
            v322 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v324 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            v324[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_179;
            }
            v324[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v324[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_179;
            }
            v331 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            if (self.findStatic == 0) {
                // goto LABEL_179;
            }
            v322.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v336 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            v336[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_179;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_179;
            }
            v336[1] = Long.TYPE;
            v336[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v345 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            v347 = new Object[3];
            v347[0] = v322;
            v347[1] = "y";
            v347[2] = v345;
            if (InternalUtil.class == 0) {
                // goto LABEL_179;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_179;
            }
            v374 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_179;
            }
            v374 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            v242 = NewGlobalRef(v374);
            // label LABEL_359:
            v374 = sub_46EF4360ED20(a1, 22656, v242);
            // goto LABEL_318;
        }
        // label LABEL_265:
        if (((int)(NativeSupport.raw(22651, v374))) != 0) {
            // label LABEL_266:
            v255 = env;
            v256 = NativeSupport.raw(a1, 3, Object.class, 0);
            v256[0] = v207;
            v262 = Long.valueOf();
            v256[1] = v262;
            v263 = Long.valueOf();
            v256[2] = v263;
            v267 = InternalUtil.invokeSpread();
            if (v267 != 0) {
                Throw();
                // goto LABEL_285;
            }
            v354 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_285;
            v271 = NativeSupport.raw(a1);
            // label LABEL_313:
            v209 = env;
            v268 = NativeSupport.raw(a1, v271, Pl.class);
            // goto LABEL_315;
            // label LABEL_329:
            NativeSupport.raw(a1);
            // label LABEL_330:
            Throw(v271);
            // goto LABEL_179;
            // label LABEL_285:
            v271 = NativeSupport.exceptionOccurred();
            // goto LABEL_313;
            // label LABEL_312:
            v271 = NativeSupport.raw(a1);
            // goto LABEL_313;
        }
        if (Object.class == 0) {
            // goto LABEL_285;
        }
        if (lookup == 0) {
            // goto LABEL_285;
        }
        v270 = Object.lookup();
        // goto LABEL_285;
        v255 = env;
        if (Class.class == 0) {
            // goto LABEL_312;
        }
        v273 = NativeSupport.raw(a1, 3, Class.class, 0);
        v255 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_312;
        }
        NativeSupport.raw(a1, v273, 0, MethodHandles.Lookup.class);
        v255 = env;
        if (String.class == 0) {
            // goto LABEL_312;
        }
        NativeSupport.raw(a1, v273, 1, String.class);
        v255 = env;
        if (MethodType.class == 0) {
            // goto LABEL_312;
        }
        NativeSupport.raw(a1, v273, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_285;
        }
        v280 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        // goto LABEL_285;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_285;
        }
        v282 = env;
        if (self.findStatic == 0) {
            v271 = NativeSupport.raw(a1);
            // goto LABEL_313;
        }
        v362 = NativeSupport.raw(a1, aBxes);
        v270.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        if (Pl.class == 0) {
            v207 = NativeSupport.exceptionOccurred();
            // goto LABEL_280;
        }
        v288 = env;
        if (Class.class == 0) {
            // goto LABEL_366;
        }
        v289 = NativeSupport.raw(a1, 3, Class.class, 0, v362, v280);
        v288 = env;
        if (Object.class == 0) {
            // goto LABEL_366;
        }
        NativeSupport.raw(a1, v289, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_311;
        }
        v294 = env;
        if (Long.TYPE == 0) {
            v307 = NativeSupport.raw(a1);
            // goto LABEL_367;
        }
        v296 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v289[1] = v296;
        v289[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_311;
        }
        v299 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_311;
        }
        v288 = env;
        if (Object.class != 0) {
            v301 = NativeSupport.raw(a1, 3, Object.class, 0, v289);
            v301[0] = v270;
            v301[1] = "y";
            v301[2] = v299;
            v374 = InternalUtil.invokeMethodHandle();
            v374 = InternalUtil.spreadOf();
            v357 = NewGlobalRef(v374);
            v374 = sub_46EF4360ED20(a1, 22651, v357);
            // goto LABEL_266;
            // label LABEL_311:
            v307 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_366:
            v307 = NativeSupport.raw(a1);
        }
        // label LABEL_367:
        if ((v307 instanceof Pl) != 0) {
            // goto LABEL_317;
        }
        Throw(v307);
        // label LABEL_179:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ef601a0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String i(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, ExceptionCheck x167, ExceptionClear x19, ExceptionOccurred x42, GetArrayLength x12, GetObjectArrayElement x8, GetPrimitiveArrayCritical x2, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x20, NewGlobalRef x17, NewObjectArray x66, NewStringUTF x34, PopLocalFrame x2, ReleasePrimitiveArrayCritical x2, SetObjectArrayElement x182, Throw x9, ThrowNew x9
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    public static void z(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] h() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ef6b6c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ef6b6d0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4BA2;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (pk.d == 0) {
            // goto LABEL_206;
        }
        v158 = pk.d.get(v9);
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
        if (pk.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= pk.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(pk.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(pk.c, v40, 2);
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
        if (pk.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = pk.e.get(v158);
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
            if (((int)(NativeSupport.raw(22671, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 22671, v119);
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
            if (((int)(NativeSupport.raw(22672, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 22672, v125);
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
                        if (((int)(NativeSupport.raw(22673, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6B0070002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 22673, v155);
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
            if (pk.class == 0) {
                // goto LABEL_185;
            }
            if (pk.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (pk.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, pk.class, pk.e);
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
        if (pk.d == 0) {
            // goto LABEL_206;
        }
        v158 = pk.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3ef6d9b0  ((IJIIJ)I)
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

    // native EA: 0x46ef3ef6da80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = pk.a(v73);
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

    // native EA: 0x46ef3ef6e680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (pk.class == 0) {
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
        if (((int)(NativeSupport.raw(22674, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 22674, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(22675, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 22675, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(22676, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 22676, v86);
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

    // native EA: 0x46ef3ef6f8f0  ((JJ)I)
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
        if (pk.class == 0) {
            // goto LABEL_138;
        }
        if (pk.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (pk.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= pk.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (pk.g[0] != 0) {
            // goto LABEL_7;
        }
        if (pk.class == 0) {
            // goto LABEL_138;
        }
        if (pk.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (pk.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= pk.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((pk.f[0] != 0) && ((pk.f[0] instanceof String) != 0)) {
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
                    v62 = ((-59) + ((v5 >> 35) & 0x7F)) + ((((-59) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = pk.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (pk.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = pk.f[0].toCharArray();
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
                        if (pk.class == 0) {
                            break;
                        }
                        if (pk.g == 0) {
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
                        if (pk.g == 0) {
                            // goto LABEL_135;
                        }
                        pk.g[(int)v6] = v50;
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

    // native EA: 0x46ef3ef707b0  (()V)
    // lift confidence: low
    private static void a() {
            long v40;
            long v42;
            long v44;
            long v46;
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
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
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
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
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
            Object[] v253 = new Object[3];
            Object[] v255 = new Object[3];
            Object[] v257 = new Object[4];
            Object[] v259 = new Object[4];
            Object[] v261 = new Object[6];
            Object[] v263 = new Object[6];
            Object[] v265 = new Object[6];
            Object[] v267 = new Object[6];
            Object[] v269 = new Object[5];
            Object[] v271 = new Object[8];
            Object[] v274 = new Object[8];
            Object[] v277 = new Object[4];
            Object[] v278 = new Object[4];
            Object[] v279 = new Object[8];
            Object[] v281 = new Object[8];
            Object[] v283 = new Object[6];
            Object[] v284 = new Object[6];
            Object[] v285 = new Object[6];
            Object[] v286 = new Object[6];
            Object[] v287 = new Object[6];
            Object[] v288 = new Object[6];
            Object[] v289 = new Object[6];
            Object[] v290 = new Object[6];
            Object[] v291 = new Object[11];

        if (((int)(NativeSupport.raw(22677, v202))) != 0) {
            if (pk.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x390045005F0072);
            v202 = v44.intern();
            v46 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(env, 22677, v46);
            if (pk.f != 0) {
                // label LABEL_7:
                pk.f[0] = v202;
                if (((int)(NativeSupport.raw(22678, v201))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x52004700270077);
                    v201 = v48.intern();
                    v50 = NewGlobalRef(v201);
                    v201 = sub_46EF4360ED20(env, 22678, v50);
                }
                pk.f[1] = v201;
                if (((int)(NativeSupport.raw(22679, v200))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x79000F0056005A);
                    v200 = v51.intern();
                    v53 = NewGlobalRef(v200);
                    v200 = sub_46EF4360ED20(env, 22679, v53);
                }
                pk.f[2] = v200;
                if (((int)(NativeSupport.raw(22680, v199))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x3B00230003002C);
                    v199 = v54.intern();
                    v56 = NewGlobalRef(v199);
                    v199 = sub_46EF4360ED20(env, 22680, v56);
                }
                pk.f[3] = v199;
                pk.f[4] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(22681, v198))) != 0) {
                    if (pk.g != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v198 = v57.intern();
                    v59 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(env, 22681, v59);
                    if (pk.g != 0) {
                        // label LABEL_26:
                        pk.g[4] = v198;
                        pk.f[5] = Void.TYPE;
                        if (((int)(NativeSupport.raw(22682, v197))) != 0) {
                            if (pk.g != 0) {
                                // label LABEL_36:
                                pk.g[5] = v197;
                                if (((int)(NativeSupport.raw(22683, v196))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0xF00480074005B);
                                    v196 = v63.intern();
                                    v65 = NewGlobalRef(v196);
                                    v196 = sub_46EF4360ED20(env, 22683, v65);
                                }
                                pk.f[6] = v196;
                                if (((int)(NativeSupport.raw(22684, v195))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v195 = v66.intern();
                                    v68 = NewGlobalRef(v195);
                                    v195 = sub_46EF4360ED20(env, 22684, v68);
                                }
                                pk.f[7] = v195;
                                if (((int)(NativeSupport.raw(22685, v194))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x53000A002A005A);
                                    v194 = v69.intern();
                                    v71 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 22685, v71);
                                }
                                pk.f[8] = v194;
                                if (((int)(NativeSupport.raw(22686, v193))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v193 = v72.intern();
                                    v74 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 22686, v74);
                                }
                                pk.f[9] = v193;
                                if (((int)(NativeSupport.raw(22687, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x7004000050031);
                                    v192 = v75.intern();
                                    v77 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 22687, v77);
                                }
                                pk.f[10] = v192;
                                if (((int)(NativeSupport.raw(22688, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x56004900150060);
                                    v191 = v78.intern();
                                    v80 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 22688, v80);
                                }
                                pk.f[11] = v191;
                                if (((int)(NativeSupport.raw(22689, v190))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x3B00600002000F);
                                    v190 = v81.intern();
                                    v83 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 22689, v83);
                                }
                                pk.f[12] = v190;
                                pk.f[13] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(22690, v189))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v40 = NativeSupport.newString(stack);
                                    v189 = v40.intern();
                                    v42 = NewGlobalRef(v189);
                                    v189 = sub_46EF4360ED20(env, 22690, v42);
                                }
                                if (pk.g != 0) {
                                    pk.g[13] = v189;
                                    if (((int)(NativeSupport.raw(22691, v188))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v84 = NativeSupport.newString(&0xB0055005E007A);
                                        v188 = v84.intern();
                                        v86 = NewGlobalRef(v188);
                                        v188 = sub_46EF4360ED20(env, 22691, v86);
                                    }
                                    pk.f[14] = v188;
                                    if (((int)(NativeSupport.raw(22692, v187))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v88 = NativeSupport.newString(stack);
                                        v187 = v88.intern();
                                        v90 = NewGlobalRef(v187);
                                        v187 = sub_46EF4360ED20(env, 22692, v90);
                                    }
                                    pk.f[15] = v187;
                                    if (((int)(NativeSupport.raw(22693, v186))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x73001E0076004C);
                                        v186 = v92.intern();
                                        v94 = NewGlobalRef(v186);
                                        v186 = sub_46EF4360ED20(env, 22693, v94);
                                    }
                                    pk.f[16] = v186;
                                    if (((int)(NativeSupport.raw(22694, v185))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v96 = NativeSupport.newString(stack);
                                        v185 = v96.intern();
                                        v98 = NewGlobalRef(v185);
                                        v185 = sub_46EF4360ED20(env, 22694, v98);
                                    }
                                    pk.f[17] = v185;
                                    if (((int)(NativeSupport.raw(22695, v184))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v184 = v100.intern();
                                        v102 = NewGlobalRef(v184);
                                        v184 = sub_46EF4360ED20(env, 22695, v102);
                                    }
                                    pk.f[18] = v184;
                                    if (((int)(NativeSupport.raw(22696, v183))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v183 = v104.intern();
                                        v106 = NewGlobalRef(v183);
                                        v183 = sub_46EF4360ED20(env, 22696, v106);
                                    }
                                    pk.f[19] = v183;
                                    if (((int)(NativeSupport.raw(22697, v182))) != 0) {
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
                                        v108 = NativeSupport.newString(stack);
                                        v182 = v108.intern();
                                        v110 = NewGlobalRef(v182);
                                        v182 = sub_46EF4360ED20(env, 22697, v110);
                                    }
                                    pk.f[20] = v182;
                                    if (((int)(NativeSupport.raw(22698, v181))) != 0) {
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
                                        v112 = NativeSupport.newString(stack);
                                        v181 = v112.intern();
                                        v114 = NewGlobalRef(v181);
                                        v181 = sub_46EF4360ED20(env, 22698, v114);
                                    }
                                    pk.f[21] = v181;
                                    if (((int)(NativeSupport.raw(22700, v180))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v180 = v116.intern();
                                        v118 = NewGlobalRef(v180);
                                        v180 = sub_46EF4360ED20(env, 22700, v118);
                                    }
                                    pk.f[22] = v180;
                                    if (((int)(NativeSupport.raw(22702, v179))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v179 = v120.intern();
                                        v122 = NewGlobalRef(v179);
                                        v179 = sub_46EF4360ED20(env, 22702, v122);
                                    }
                                    pk.f[23] = v179;
                                    if (((int)(NativeSupport.raw(22703, v178))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v178 = v124.intern();
                                        v126 = NewGlobalRef(v178);
                                        v178 = sub_46EF4360ED20(env, 22703, v126);
                                    }
                                    pk.f[24] = v178;
                                    if (((int)(NativeSupport.raw(22705, v177))) != 0) {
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
                                        v128 = NativeSupport.newString(stack);
                                        v177 = v128.intern();
                                        v130 = NewGlobalRef(v177);
                                        v177 = sub_46EF4360ED20(env, 22705, v130);
                                    }
                                    pk.f[25] = v177;
                                    if (((int)(NativeSupport.raw(22707, v176))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v176 = v132.intern();
                                        v134 = NewGlobalRef(v176);
                                        v176 = sub_46EF4360ED20(env, 22707, v134);
                                    }
                                    pk.f[26] = v176;
                                    if (((int)(NativeSupport.raw(22708, v175))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v175 = v136.intern();
                                        v138 = NewGlobalRef(v175);
                                        v175 = sub_46EF4360ED20(env, 22708, v138);
                                    }
                                    pk.f[27] = v175;
                                    if (((int)(NativeSupport.raw(22710, v174))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v174 = v140.intern();
                                        v142 = NewGlobalRef(v174);
                                        v174 = sub_46EF4360ED20(env, 22710, v142);
                                    }
                                    pk.f[28] = v174;
                                    if (((int)(NativeSupport.raw(22711, v173))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(stack);
                                        v173 = v144.intern();
                                        v146 = NewGlobalRef(v173);
                                        v173 = sub_46EF4360ED20(env, 22711, v146);
                                    }
                                    pk.f[29] = v173;
                                    if (((int)(NativeSupport.raw(22712, v172))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v172 = v148.intern();
                                        v150 = NewGlobalRef(v172);
                                        v172 = sub_46EF4360ED20(env, 22712, v150);
                                    }
                                    pk.f[30] = v172;
                                    if (((int)(NativeSupport.raw(22714, v171))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v171 = v152.intern();
                                        v154 = NewGlobalRef(v171);
                                        v171 = sub_46EF4360ED20(env, 22714, v154);
                                    }
                                    pk.f[31] = v171;
                                    if (((int)(NativeSupport.raw(22715, v170))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v170 = v156.intern();
                                        v158 = NewGlobalRef(v170);
                                        v170 = sub_46EF4360ED20(env, 22715, v158);
                                    }
                                    pk.f[32] = v170;
                                    if (((int)(NativeSupport.raw(22717, v169))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v169 = v160.intern();
                                        v162 = NewGlobalRef(v169);
                                        v169 = sub_46EF4360ED20(env, 22717, v162);
                                    }
                                    pk.f[33] = v169;
                                    if (((int)(NativeSupport.raw(22718, v168))) != 0) {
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
                                        v164 = NativeSupport.newString(stack);
                                        v168 = v164.intern();
                                        v166 = NewGlobalRef(v168);
                                        v168 = sub_46EF4360ED20(env, 22718, v166);
                                    }
                                    pk.f[34] = v168;
                                    return;
                                }
                                // label LABEL_133:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v197 = v60.intern();
                            v62 = NewGlobalRef(v197);
                            v197 = sub_46EF4360ED20(env, 22682, v62);
                            if (pk.g != 0) {
                                // goto LABEL_36;
                            }
                        }
                        // goto LABEL_133;
                    }
                }
                // goto LABEL_133;
            }
        }
        // goto LABEL_133;
    }

    // native EA: 0x46ef3ef742a0  ((JJ)Ljava/lang/Class;)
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

        v53 = pk.a(arg0);
        v54 = v53;
        if (pk.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= pk.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((pk.f[0] == 0) || (v15 = pk.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((pk.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (pk.class == 0) {
            // goto LABEL_41;
        }
        if (pk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (pk.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, pk.class, pk.g);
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
        if (pk.class == 0) {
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
        if (pk.class == 0) {
            // goto LABEL_41;
        }
        if (pk.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, pk.class, pk.f);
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

    // native EA: 0x46ef3ef74a80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ef74f00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (pk.class == 0) {
            // goto LABEL_4;
        }
        if (pk.a == 0) {
            // goto LABEL_4;
        }
        v30 = pk.a(arg0);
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
                if (pk.class == 0) {
                    // goto LABEL_4;
                }
                if (pk.b == 0) {
                    // goto LABEL_4;
                }
                v30 = pk.b(v30);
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

    // native EA: 0x46ef3ef752e0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (pk.class == 0) {
            // goto LABEL_4;
        }
        if (pk.a == 0) {
            // goto LABEL_4;
        }
        v150 = pk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pk.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (pk.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= pk.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (pk.f[0] != 0) {
            v16 = pk.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (pk.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (pk.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < pk.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (pk.g[0] != 0) {
                        v150 = pk.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (pk.g[0] != 0) {
                            v150 = pk.g[0].substring(v151);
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
                            if (pk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (pk.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = pk.b(v150);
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
                            if (pk.g[0] != 0) {
                                v150 = pk.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (pk.g[0] != 0) {
                                    v150 = pk.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (pk.g[0] != 0) {
                                        v150 = pk.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = pk.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (pk.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = pk.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (pk.f == 0) {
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
                                                if (pk.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                pk.f[(int)v151] = v124;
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
                                                        if (pk.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (pk.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = pk.b(v150);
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
                                            if (pk.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = pk.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(22726, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 22726, v94);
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
                                                if (((int)(NativeSupport.raw(22729, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 22729, v148);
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
                                            if (pk.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = pk.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = pk.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (pk.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (pk.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = pk.b(&0x3D2CC804A5D15);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = pk.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (pk.class == 0) {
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
        v108 = pk.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (pk.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = pk.f[0].getKey();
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

    // native EA: 0x46ef3ef772c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ef77a40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (pk.class == 0) {
            // goto LABEL_4;
        }
        if (pk.a == 0) {
            // goto LABEL_4;
        }
        v37 = pk.a(arg0);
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
                if (pk.class == 0) {
                    // goto LABEL_4;
                }
                if (pk.b == 0) {
                    // goto LABEL_4;
                }
                v37 = pk.b(v37);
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

    // native EA: 0x46ef3ef77ea0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (pk.class == 0) {
            // goto LABEL_4;
        }
        if (pk.a == 0) {
            // goto LABEL_4;
        }
        v315 = pk.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pk.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (pk.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= pk.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((pk.f[0] == 0) || (v16 = pk.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = pk.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (pk.f[0] != 0) {
                v315 = pk.f[0].getKey();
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
        if (pk.class == 0) {
            // goto LABEL_4;
        }
        if (pk.b == 0) {
            // goto LABEL_4;
        }
        v315 = pk.b(v315);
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
                if (pk.class == 0) {
                    // goto LABEL_4;
                }
                if (pk.b == 0) {
                    // goto LABEL_4;
                }
                v315 = pk.b(v315);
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
        if (pk.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (pk.a == 0) {
                // goto LABEL_4;
            }
            v315 = pk.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(22737, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 22737, v105);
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
                v315 = pk.b(&0x3D2CC804A5D15);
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
                            if (pk.class == 0) {
                                // goto LABEL_4;
                            }
                            if (pk.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = pk.b(v315);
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
                        if (pk.f == 0) {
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
                        if (pk.f == 0) {
                            // goto LABEL_289;
                        }
                        pk.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(22738, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 22738, v172);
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
                        if (((int)(NativeSupport.raw(22739, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 22739, v197);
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
                        if (pk.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = pk.f[0].getName();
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
                        if (pk.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = pk.f[0].getName();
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
                                if (((int)(NativeSupport.raw(22740, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 22740, v223);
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
                        if (pk.class == 0) {
                            // goto LABEL_4;
                        }
                        if (pk.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = pk.b(&0x3D2CC804A5D15);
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
            if (pk.class == 0) {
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

    // native EA: 0x46ef3ef7b3c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 196)) > 0x2E) || (, !(_bittest64(&0x400100000001, (int)(v139 + 60))))) {
            if (((int)v139) != 164) {
                if (pk.class == 0) {
                    // goto LABEL_19;
                }
                if (pk.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (pk.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, pk.class, pk.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (pk.f == 0) {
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
                v139 = NativeSupport.raw(a1, pk.class, pk.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (pk.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, pk.class, pk.a, arg4);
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
                                    if (v139 == 121) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 79) {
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
        if (pk.class == 0) {
            // goto LABEL_19;
        }
        if (pk.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, pk.class, pk.c, arg4);
        v20 = env;
        if (pk.f == 0) {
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
        v139 = NativeSupport.raw(a1, pk.class, pk.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (pk.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, pk.class, pk.a, arg4);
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
                            case 164:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 242:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 228:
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
        if (((int)(NativeSupport.raw(22744, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 22744, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(22745, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 22745, v111);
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
        if (((int)(NativeSupport.raw(22746, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 22746, v114);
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

    // native EA: 0x46ef3ef7d1e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = pk.a(arg0);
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

    // native EA: 0x46ef3ef7d860  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (pk.class == 0) {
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
        if (pk.class == 0) {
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
        if (((int)(NativeSupport.raw(22741, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 22741, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(22742, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 22742, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(22743, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 22743, v79);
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
            super.<init>(v86, pk.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ef7ea10  (()V)
    // lift confidence: low
    private static void _cfbefa30d7273787877744ea2153da67() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v54;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v83;
            long v86;
            long v88;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            int v102;
            long v105;
            int v106;
            long v113;
            long v118;
            long v120;
            long v121;
            long v123;
            long v130;
            long v131;
            long v133;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            int v154;
            int v162;
            int v168;
            int v170;
            int v172;
            long v174;
            int v175;
            long v177;
            int v178;
            long v180;
            int v181;
            long v183;
            int v184;
            int v186;
            int v190;
            long v191;
            int v192;
            long v193;
            int v194;
            long v195;
            int v196;
            long v197;
            int v198;
            long v199;
            int v200;
            long v201;
            int v202;
            long v203;
            int v204;
            long v205;
            int v206;
            long v213;
            int v218;
            long v219;
            long v221;
            long v224;
            long v225;
            long v227;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            int v247;
            long v256;
            long v262;
            long v264;
            long v271;
            long v280;
            long v287;
            long v289;
            long v295;
            long v297;
            long v301;
            long v305;
            long v309;
            long v315;
            long v317;
            long v324;
            long v333;
            long v340;
            long v342;
            long v348;
            long v350;
            long v354;
            long v358;
            long v362;
            long v368;
            long v370;
            long v377;
            long v386;
            long v393;
            long v395;
            long v401;
            long v403;
            long v407;
            long v411;
            long v415;
            long v421;
            long v423;
            long v430;
            long v439;
            long v446;
            long v448;
            long v454;
            long v456;
            long v460;
            long v464;
            long v468;
            long v474;
            long v476;
            long v483;
            long v492;
            long v499;
            long v501;
            long v507;
            long v509;
            long v513;
            long v517;
            long v521;
            long v527;
            long v529;
            long v536;
            long v545;
            long v552;
            long v554;
            long v560;
            long v562;
            long v566;
            long v570;
            long v574;
            long v580;
            long v582;
            long v589;
            long v598;
            long v605;
            long v607;
            long v613;
            long v615;
            long v619;
            long v623;
            long v627;
            long v633;
            long v635;
            long v642;
            long v651;
            long v658;
            long v660;
            long v666;
            long v668;
            long v672;
            long v676;
            long v680;
            long v686;
            long v688;
            long v695;
            long v704;
            long v711;
            long v713;
            long v719;
            long v721;
            long v725;
            long v729;
            long v733;
            long v750;
            long v751;
            long v752;
            long v753;
            long v754;
            long v757;
            long v768;
            long v770;
            long v771;
            long v773;
            long v774;
            long v775;
            long v776;
            long v777;
            long v778;
            int v807;
            Object[] v808 = new Object[2];
            Object[] v810 = new Object[2];
            Object[] v812 = new Object[4];
            Object[] v814 = new Object[4];
            Object[] v815 = new Object[57];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v751 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v751 == 0) {
            // goto LABEL_667;
        }
        v751 = v751.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Xe == 0) {
            // goto LABEL_4;
        }
        v751 = odd.Xe(v751);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pk.class == 0) {
            // goto LABEL_4;
        }
        if (pk.a == 0) {
            // goto LABEL_4;
        }
        pk.a = v751;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = pk.a ^ 0x640EA8F62CB5;
        v751 = (int)(((pk.a ^ 0x640EA8F62CB5) >> 32) >>> 32);
        v751 = 35;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v751 = new Object[(int)v751];
        if (v751 == 0) {
            // goto LABEL_4;
        }
        if (pk.f == 0) {
            // goto LABEL_4;
        }
        pk.f = v751;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v751 = 35;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v751 = new String[(int)v751];
        if (v751 == 0) {
            // goto LABEL_4;
        }
        if (pk.g == 0) {
            // goto LABEL_4;
        }
        pk.g = v751;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pk.a == 0) {
            // goto LABEL_4;
        }
        pk.a();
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
        v753.m256i_i64[0] = v25;
        v753.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v753.m256i_i64[0] == 0) {
            // goto LABEL_667;
        }
        super.<init>(v753.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (pk.class == 0) {
            // goto LABEL_4;
        }
        if (pk.e == 0) {
            // goto LABEL_4;
        }
        pk.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v753.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(22747, v750))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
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
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v76[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v83 = GetStaticObjectField(Long.class);
            v76[1] = v83;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v88 = new Object[3];
            v88[0] = v59;
            v88[1] = "y";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v750 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v750 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v750);
            v750 = sub_46EF4360ED20(a1, 22747, v94);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(22748, v778))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v95 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v778 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v778);
            v41 = sub_46EF4360ED20(a1, 22748, v97);
        }
        v751 = Cipher.getInstance(v41);
        v752 = (int)(((int)(v751 >>> 32)) >>> 32);
        v752 = 2;
        if (((int)(NativeSupport.raw(22750, v777))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v777 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v777);
            v46 = sub_46EF4360ED20(a1, 22750, v100);
        }
        v753.m256i_i64[0] = v46;
        v753.m256i_i64[0] = SecretKeyFactory.getInstance(v753);
        v753.m256i_i32[2] = 8;
        v50 = new byte[8];
        v753.m256i_i64[1] = v50;
        if (v50 != 0) {
            v753.m256i_i64[2] = v50;
            v753.m256i_i32[6] = 0;
            v754 = (int)(SHIBYTE(pk.a));
            if ((v753.m256i_i32[6] >= v50.length) || (v753.m256i_i32[6] < 0)) {
                // label LABEL_259:
                // goto LABEL_668;
            }
            NativeSupport.setByteArrayRegion(v50, v753.m256i_u32[6], 1, v754);
            while (1) {
                v753.m256i_i64[2] = v753.m256i_i64[1];
                v753.m256i_i32[6] = 1;
                v105 = ((long)(v14 << 8)) >> 56;
                v754 = (int)(((int)(v105 >>> 32)) >>> 32);
                v754 = (byte)v105;
                if (v753.m256i_i64[1] == 0) {
                    break;
                }
                v106 = v753.m256i_i64[1].length;
                if ((v753.m256i_i32[6] >= v106) || (v753.m256i_i32[6] < 0)) {
                    // goto LABEL_259;
                }
                NativeSupport.setByteArrayRegion(v753.m256i_i64[1], v753.m256i_u32[6], 1, v754);
                if (0 >= 0xFF) {
                    v807 = *v753.m256i_i8;
                    *v753.m256i_i8 = v807;
                } else {
                    v102 = 0 + 1;
                }
                v753.m256i_i32[4] = ++v55;
                v753.m256i_i32[6] = 8;
                v54 = 8 + 8;
                if (8 == 56) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v753.m256i_i64[2] = new DESKeySpec();
                    if (v753.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v753.m256i_u64[2]) = *(v753.m256i_u64[1]);
                    v753.m256i_i64[1] = v753.m256i_i64[3];
                    v753.m256i_i64[2] = v753.m256i_i64[3];
                    v753.m256i_i64[3] = v753.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v753.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v753.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v753.m256i_i64[0] == 0) {
                        break;
                    }
                    v753.m256i_i64[0] = v753.m256i_i64[0].generateSecret(v753.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v113 = new IvParameterSpec();
                    v753.m256i_i64[1] = v113;
                    if (v113 == 0) {
                        // goto LABEL_4;
                    }
                    v753.m256i_i64[2] = v113;
                    v753.m256i_i32[6] = 8;
                    v753.m256i_i64[3] = new byte[8];
                    if (v753.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v753.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v753.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v751 == 0) {
                        break;
                    }
                    v751.init(v752);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v751 = 26;
                    v118 = new long[26];
                    if (v118 == 0) {
                        // goto LABEL_4;
                    }
                    v751 = 0;
                    if (((int)(NativeSupport.raw(22753, v776))) != 0) {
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
                        v121 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v776 = v121.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v123 = NewGlobalRef(v776);
                        v120 = sub_46EF4360ED20(a1, 22753, v123);
                    }
                    v751 = sub_46EF4360F510(a1, v120);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v752 = 0;
                    v753.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_133:
                    v757 = v751;
                    v770 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v120 == 0) {
                        break;
                    }
                    v751 = v120.substring(v752);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(22757, v775))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v131 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v775 = v131.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v133 = NewGlobalRef(v775);
                        v130 = sub_46EF4360ED20(a1, 22757, v133);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v751 != 0) {
                        v751 = v751.getBytes(v130);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v752 = 0;
                        v753.m256i_i64[0] = v751;
                        v753.m256i_i32[2] = 0;
                        if (v751 != 0) {
                            if ((v753.m256i_i32[2] < v751.length) && (v753.m256i_i32[2] >= 0)) {
                                v137 = GetPrimitiveArrayCritical(v751, 0);
                                v753.m256i_i32[0] = *(v137 + v753.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v751, v137, 2);
                                v753.m256i_i64[0] = ((long)v753.m256i_u32[0]) << 56;
                                v753.m256i_i64[1] = v751;
                                v753.m256i_i32[4] = 1;
                                if ((v753.m256i_i32[4] < v751.length) && (v753.m256i_i32[4] >= 0)) {
                                    v139 = GetPrimitiveArrayCritical(v751, 0);
                                    v753.m256i_i32[2] = *(v139 + v753.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v751, v139, 2);
                                    v753.m256i_i64[2] = 2;
                                    v753.m256i_i64[0] = ((long)v753.m256i_u8[8]) << 48;
                                    v753.m256i_i64[1] = v751;
                                    if ((v753.m256i_i32[4] < v751.length) && (v753.m256i_i32[4] >= 0)) {
                                        v141 = GetPrimitiveArrayCritical(v751, 0);
                                        v753.m256i_i32[2] = *(v141 + v753.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v751, v141, 2);
                                        v753.m256i_i64[2] = 3;
                                        v753.m256i_i64[0] = ((long)v753.m256i_u8[8]) << 40;
                                        v753.m256i_i64[1] = v751;
                                        if ((v753.m256i_i32[4] < v751.length) && (v753.m256i_i32[4] >= 0)) {
                                            v143 = GetPrimitiveArrayCritical(v751, 0);
                                            v753.m256i_i32[2] = *(v143 + v753.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v751, v143, 2);
                                            v753.m256i_i64[2] = 4;
                                            v753.m256i_i64[0] = ((long)v753.m256i_u8[8]) << 32;
                                            v753.m256i_i64[1] = v751;
                                            if ((v753.m256i_i32[4] < v751.length) && (v753.m256i_i32[4] >= 0)) {
                                                v145 = GetPrimitiveArrayCritical(v751, 0);
                                                v753.m256i_i32[2] = *(v145 + v753.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v751, v145, 2);
                                                v753.m256i_i64[2] = 5;
                                                v753.m256i_i64[0] = (int)(v753.m256i_i32[2] << 24);
                                                v753.m256i_i64[1] = v751;
                                                if ((v753.m256i_i32[4] < v751.length) && (v753.m256i_i32[4] >= 0)) {
                                                    v147 = GetPrimitiveArrayCritical(v751, 0);
                                                    v753.m256i_i32[2] = *(v147 + v753.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v751, v147, 2);
                                                    v753.m256i_i64[2] = 6;
                                                    v753.m256i_i64[0] = v753.m256i_u8[8] << 16;
                                                    v753.m256i_i64[1] = v751;
                                                    if ((v753.m256i_i32[4] < v751.length) && (v753.m256i_i32[4] >= 0)) {
                                                        v149 = GetPrimitiveArrayCritical(v751, 0);
                                                        v753.m256i_i32[2] = *(v149 + v753.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v751, v149, 2);
                                                        v753.m256i_i64[2] = 7;
                                                        v753.m256i_i64[0] = (int)(v753.m256i_i16[4] << 8);
                                                        v753.m256i_i64[1] = v751;
                                                        if ((v753.m256i_i32[4] < v751.length) && (v753.m256i_i32[4] >= 0)) {
                                                            v151 = GetPrimitiveArrayCritical(v751, 0);
                                                            v753.m256i_i32[2] = *(v151 + v753.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v751, v151, 2);
                                                            v753.m256i_i64[0] = v753.m256i_u8[8];
                                                            v753.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v753.m256i_u64[1]) = *v753.m256i_i8;
                                                            v753.m256i_i64[0] = v753.m256i_i64[2];
                                                            v753.m256i_i32[2] = 8;
                                                            v153 = new byte[8];
                                                            v753.m256i_i64[1] = v153;
                                                            if (v153 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v154 = 0 + 1;
                                                            while (1) {
                                                                v768 = v770;
                                                                v757 = v757;
                                                                v753.m256i_i64[2] = v153;
                                                                v753.m256i_i32[6] = 0;
                                                                v754 = (int)(SHIBYTE(v753.m256i_i64[1]));
                                                                v168 = jni_558(a1);
                                                                if (v753.m256i_i32[6] >= v168) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v153, v753.m256i_u32[6], 1, v754);
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v753.m256i_i32[6] = 1;
                                                                v754 = (int)(SBYTE6(v753.m256i_i64[1]));
                                                                v170 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v170) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v753.m256i_i64[1], v753.m256i_u32[6], 1, v754);
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v753.m256i_i32[6] = 2;
                                                                v754 = (int)(SBYTE5(v753.m256i_i64[1]));
                                                                v172 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v172) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v753.m256i_i64[1], v753.m256i_u32[6], 1, v754);
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v753.m256i_i32[6] = 3;
                                                                v174 = (int)(v753.m256i_i64[1] >>> 32);
                                                                v174 = SBYTE4(v753.m256i_i64[1]);
                                                                v175 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v175) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v753.m256i_i64[1], v753.m256i_u32[6], 1, v174);
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v753.m256i_i32[6] = 4;
                                                                v177 = v753.m256i_i64[1] >> 24;
                                                                v177 = SBYTE3(v753.m256i_i64[1]);
                                                                v178 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v178) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v753.m256i_i64[1], v753.m256i_u32[6], 1, v177);
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v753.m256i_i32[6] = 5;
                                                                v180 = v753.m256i_i64[1] >> 16;
                                                                v180 = SBYTE2(v753.m256i_i64[1]);
                                                                v181 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v181) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v753.m256i_i64[1], v753.m256i_u32[6], 1, v180);
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v753.m256i_i32[6] = 6;
                                                                v183 = v753.m256i_i64[1] >> 8;
                                                                v183 = SBYTE1(v753.m256i_i64[1]);
                                                                v184 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v184) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v753.m256i_i64[1], v753.m256i_u32[6], 1, v183);
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v753.m256i_i32[6] = 7;
                                                                v754 = (int)(((int)(v753.m256i_i64[1] >>> 32)) >>> 32);
                                                                v754 = (byte)v753.m256i_i64[1];
                                                                v186 = v753.m256i_i64[1].length;
                                                                if ((v753.m256i_i32[6] >= v186) || (v753.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v753.m256i_i64[1], v753.m256i_u32[6], 1, v754);
                                                                v753.m256i_i64[1] = v751;
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v753.m256i_i64[1] == 0) {
                                                                    // goto LABEL_667;
                                                                }
                                                                v753.m256i_i64[1] = v753.m256i_i64[1].doFinal(v753.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v753.m256i_i32[4] = 0;
                                                                if (v753.m256i_i64[1] == 0) {
                                                                    // goto LABEL_667;
                                                                }
                                                                v190 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[4] >= v190) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v753.m256i_i64[1], 0);
                                                                v753.m256i_i32[2] = *(v191 + v753.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v753.m256i_i64[1], v191, 2);
                                                                v753.m256i_i64[1] = ((long)v753.m256i_u32[2]) << 56;
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v753.m256i_i32[6] = 1;
                                                                v192 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v192) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v753.m256i_i64[1], 0);
                                                                v753.m256i_i32[4] = *(v193 + v753.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v753.m256i_i64[1], v193, 2);
                                                                v753.m256i_i64[3] = 2;
                                                                v753.m256i_i64[1] = ((long)v753.m256i_u8[16]) << 48;
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v194 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v194) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v753.m256i_i64[1], 0);
                                                                v753.m256i_i32[4] = *(v195 + v753.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v753.m256i_i64[1], v195, 2);
                                                                v753.m256i_i64[3] = 3;
                                                                v753.m256i_i64[1] = ((long)v753.m256i_u8[16]) << 40;
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v196 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v196) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v197 = GetPrimitiveArrayCritical(v753.m256i_i64[1], 0);
                                                                v753.m256i_i32[4] = *(v197 + v753.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v753.m256i_i64[1], v197, 2);
                                                                v753.m256i_i64[3] = 4;
                                                                v753.m256i_i64[1] = ((long)v753.m256i_u8[16]) << 32;
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v198 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v198) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v199 = GetPrimitiveArrayCritical(v753.m256i_i64[1], 0);
                                                                v753.m256i_i32[4] = *(v199 + v753.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v753.m256i_i64[1], v199, 2);
                                                                v753.m256i_i64[3] = 5;
                                                                v753.m256i_i64[1] = (int)(v753.m256i_i32[4] << 24);
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v200 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v200) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v201 = GetPrimitiveArrayCritical(v753.m256i_i64[1], 0);
                                                                v753.m256i_i32[4] = *(v201 + v753.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v753.m256i_i64[1], v201, 2);
                                                                v753.m256i_i64[3] = 6;
                                                                v753.m256i_i64[1] = v753.m256i_u8[16] << 16;
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v202 = v753.m256i_i64[1].length;
                                                                if (v753.m256i_i32[6] >= v202) {
                                                                    break;
                                                                }
                                                                if (v753.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v203 = GetPrimitiveArrayCritical(v753.m256i_i64[1], 0);
                                                                v753.m256i_i32[4] = *(v203 + v753.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v753.m256i_i64[1], v203, 2);
                                                                v753.m256i_i64[3] = 7;
                                                                v753.m256i_i64[1] = (int)(v753.m256i_i16[8] << 8);
                                                                v753.m256i_i64[2] = v753.m256i_i64[1];
                                                                v204 = v753.m256i_i64[1].length;
                                                                if ((v753.m256i_i32[6] >= v204) || (v753.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v205 = GetPrimitiveArrayCritical(v753.m256i_i64[1], 0);
                                                                v753.m256i_i32[4] = *(v205 + v753.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v753.m256i_i64[1], v205, 2);
                                                                v753.m256i_i64[3] = 255;
                                                                v753.m256i_i64[1] = v753.m256i_u8[16];
                                                                *(v753.m256i_u64[1]) = *v753.m256i_i8;
                                                                v753.m256i_i64[0] = v753.m256i_i64[2];
                                                                if (v102 >= 0xFF) {
                                                                } else {
                                                                    v206 = v102 + 1;
                                                                }
                                                                v771 = v206;
                                                                if (v753.m256i_i32[2] != 0) {
                                                                    if (v118 == 0) {
                                                                        // goto LABEL_667;
                                                                    }
                                                                    if ((((int)v752) >= v118.length) || (((int)v752) < 0)) {
                                                                        // goto LABEL_259;
                                                                    }
                                                                    SetLongArrayRegion(v118, (int)v752, 1, v753.m256i_i64[0]);
                                                                    v751 = v768;
                                                                    v752 = v757;
                                                                    if (((int)v768) < ((int)v757)) {
                                                                        if (((int)v771) == 255) {
                                                                        } else {
                                                                            v102 = v771 + 1;
                                                                        }
                                                                        v752 = v768;
                                                                        v247 = v768 + 8;
                                                                        v753.m256i_i32[0] = v768 + 8;
                                                                        // goto LABEL_133;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(22759, v774))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v219 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v774 = v219.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v221 = NewGlobalRef(v774);
                                                                        v213 = sub_46EF4360ED20(a1, 22759, v221);
                                                                    }
                                                                    v751 = sub_46EF4360F510(a1, v213);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v751 == 0) {
                                                                        // goto LABEL_667;
                                                                    }
                                                                    if ((((int)v213) >= v751.length) || (((int)v213) < 0)) {
                                                                        // goto LABEL_259;
                                                                    }
                                                                    SetLongArrayRegion(v118, (int)v213, 1, v753.m256i_i64[0]);
                                                                    v751 = v768;
                                                                    v752 = v757;
                                                                    if (((int)v768) >= ((int)v757)) {
                                                                        pk.c = v118;
                                                                        v256 = new ConcurrentHashMap();
                                                                        if (v256 != 0) {
                                                                            if (v256 == 0) {
                                                                                // goto LABEL_667;
                                                                            }
                                                                            super.<init>();
                                                                            pk.d = v256;
                                                                            v751 = 8355;
                                                                            v753.m256i_i64[0] = 0x584585B2585EB5F8;
                                                                            v752 = pk.a ^ 0x5845E1BCF0A8994D;
                                                                            if (((int)(NativeSupport.raw(22761, v750))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v262 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v262.findStatic();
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
                                                                                v280 = new Class[2];
                                                                                v280[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v280[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v287 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v289 = new Object[3];
                                                                                v289[0] = v262;
                                                                                v289[1] = "q";
                                                                                v289[2] = v287;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v295 = NewGlobalRef(v750);
                                                                                v750 = sub_46EF4360ED20(a1, 22761, v295);
                                                                            }
                                                                            v297 = new Object[2];
                                                                            v301 = Integer.valueOf();
                                                                            v297[0] = v301;
                                                                            v305 = Long.valueOf();
                                                                            v297[1] = v305;
                                                                            v309 = InternalUtil.invokeSpread();
                                                                            v751 = v309.intValue();
                                                                            pk.x = (int)v751;
                                                                            v751 = 26178;
                                                                            v753.m256i_i64[0] = 0x6522AAFAA959731A;
                                                                            v752 = pk.a ^ 0x6522CEF401AF5FAF;
                                                                            if (((int)(NativeSupport.raw(22762, v750))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v315 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v317 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v317[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v317[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v317[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v324 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v315.findStatic();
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
                                                                                v333 = new Class[2];
                                                                                v333[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v333[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v340 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v342 = new Object[3];
                                                                                v342[0] = v315;
                                                                                v342[1] = "q";
                                                                                v342[2] = v340;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v348 = NewGlobalRef(v750);
                                                                                v750 = sub_46EF4360ED20(a1, 22762, v348);
                                                                            }
                                                                            v350 = new Object[2];
                                                                            v354 = Integer.valueOf();
                                                                            v350[0] = v354;
                                                                            v358 = Long.valueOf();
                                                                            v350[1] = v358;
                                                                            v362 = InternalUtil.invokeSpread();
                                                                            v751 = v362.intValue();
                                                                            pk.E = (int)v751;
                                                                            v751 = 19536;
                                                                            v753.m256i_i64[0] = 0x392C7F50CFC15904;
                                                                            v757 = pk.a ^ 0x392C1B5E673775B1;
                                                                            v752 = pk.a ^ 0x392C1B5E673775B1;
                                                                            if (((int)(NativeSupport.raw(22763, v750))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v368 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v370[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v377 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v368.findStatic();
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
                                                                                v386 = new Class[2];
                                                                                v386[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v386[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v393 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v395 = new Object[3];
                                                                                v395[0] = v368;
                                                                                v395[1] = "q";
                                                                                v395[2] = v393;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v401 = NewGlobalRef(v750);
                                                                                v750 = sub_46EF4360ED20(a1, 22763, v401);
                                                                            }
                                                                            v403 = new Object[2];
                                                                            v407 = Integer.valueOf();
                                                                            v403[0] = v407;
                                                                            v411 = Long.valueOf();
                                                                            v403[1] = v411;
                                                                            v415 = InternalUtil.invokeSpread();
                                                                            v751 = v415.intValue();
                                                                            pk.k = (int)v751;
                                                                            v751 = 17105;
                                                                            v753.m256i_i64[0] = 0x7B7D2BDE93EE5797;
                                                                            v752 = pk.a ^ 0x7B7D4FD03B187B22;
                                                                            if (((int)(NativeSupport.raw(22764, v750))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v421 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v423 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v423[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v423[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v423[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v430 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v421.findStatic();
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
                                                                                v439 = new Class[2];
                                                                                v439[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v439[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v446 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v448 = new Object[3];
                                                                                v448[0] = v421;
                                                                                v448[1] = "q";
                                                                                v448[2] = v446;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v454 = NewGlobalRef(v750);
                                                                                v750 = sub_46EF4360ED20(a1, 22764, v454);
                                                                            }
                                                                            v456 = new Object[2];
                                                                            v460 = Integer.valueOf();
                                                                            v456[0] = v460;
                                                                            v464 = Long.valueOf();
                                                                            v456[1] = v464;
                                                                            v468 = InternalUtil.invokeSpread();
                                                                            v751 = v468.intValue();
                                                                            pk.T = (int)v751;
                                                                            v751 = 24696;
                                                                            v753.m256i_i64[0] = 0x66E6D7887CCCF529;
                                                                            v752 = pk.a ^ 0x66E6B386D43AD99C;
                                                                            if (((int)(NativeSupport.raw(22765, v750))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v474 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v476 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v476[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v476[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v476[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v483 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v474.findStatic();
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
                                                                                v492 = new Class[2];
                                                                                v492[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v492[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v499 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v501 = new Object[3];
                                                                                v501[0] = v474;
                                                                                v501[1] = "q";
                                                                                v501[2] = v499;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v507 = NewGlobalRef(v750);
                                                                                v750 = sub_46EF4360ED20(a1, 22765, v507);
                                                                            }
                                                                            v509 = new Object[2];
                                                                            v513 = Integer.valueOf();
                                                                            v509[0] = v513;
                                                                            v517 = Long.valueOf();
                                                                            v509[1] = v517;
                                                                            v521 = InternalUtil.invokeSpread();
                                                                            v751 = v521.intValue();
                                                                            pk.b = (int)v751;
                                                                            v751 = 10057;
                                                                            v753.m256i_i64[0] = 0x3E724CACDADCB216;
                                                                            v752 = pk.a ^ 0x3E7228A2722A9EA3;
                                                                            if (((int)(NativeSupport.raw(22766, v750))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v527 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v529 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v529[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v529[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v529[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v536 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v527.findStatic();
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
                                                                                v545 = new Class[2];
                                                                                v545[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v545[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v552 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v554 = new Object[3];
                                                                                v554[0] = v527;
                                                                                v554[1] = "q";
                                                                                v554[2] = v552;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v560 = NewGlobalRef(v750);
                                                                                v750 = sub_46EF4360ED20(a1, 22766, v560);
                                                                            }
                                                                            v562 = new Object[2];
                                                                            v566 = Integer.valueOf();
                                                                            v562[0] = v566;
                                                                            v570 = Long.valueOf();
                                                                            v562[1] = v570;
                                                                            v574 = InternalUtil.invokeSpread();
                                                                            v751 = v574.intValue();
                                                                            pk.j = (int)v751;
                                                                            v751 = 23508;
                                                                            v753.m256i_i64[0] = 0xBFA0D4D352B4E91;
                                                                            v752 = pk.a ^ 0xBFA69439DDD6224;
                                                                            if (((int)(NativeSupport.raw(22767, v750))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v580 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v582 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v582[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v582[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v582[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v589 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v580.findStatic();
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
                                                                                v598 = new Class[2];
                                                                                v598[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v598[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v605 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v607 = new Object[3];
                                                                                v607[0] = v580;
                                                                                v607[1] = "q";
                                                                                v607[2] = v605;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v613 = NewGlobalRef(v750);
                                                                                v750 = sub_46EF4360ED20(a1, 22767, v613);
                                                                            }
                                                                            v615 = new Object[2];
                                                                            v619 = Integer.valueOf();
                                                                            v615[0] = v619;
                                                                            v623 = Long.valueOf();
                                                                            v615[1] = v623;
                                                                            v627 = InternalUtil.invokeSpread();
                                                                            v751 = v627.intValue();
                                                                            pk.Q = (int)v751;
                                                                            v751 = 16335;
                                                                            v753.m256i_i64[0] = 0x6DBF4D53B063AA96;
                                                                            v752 = pk.a ^ 0x6DBF295D18958623;
                                                                            if (((int)(NativeSupport.raw(22768, v750))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v633 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v635 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v635[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v635[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v635[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v642 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v633.findStatic();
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
                                                                                v651 = new Class[2];
                                                                                v651[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v651[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v658 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v660 = new Object[3];
                                                                                v660[0] = v633;
                                                                                v660[1] = "q";
                                                                                v660[2] = v658;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v666 = NewGlobalRef(v750);
                                                                                v750 = sub_46EF4360ED20(a1, 22768, v666);
                                                                            }
                                                                            v668 = new Object[2];
                                                                            v672 = Integer.valueOf();
                                                                            v668[0] = v672;
                                                                            v676 = Long.valueOf();
                                                                            v668[1] = v676;
                                                                            v680 = InternalUtil.invokeSpread();
                                                                            v751 = v680.intValue();
                                                                            pk.L = (int)v751;
                                                                            v751 = 19536;
                                                                            v753.m256i_i64[0] = 0x392C7F50CFC15904;
                                                                            if (((int)(NativeSupport.raw(22769, v750))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v686 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v688 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v688[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v688[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v688[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v695 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v686.findStatic();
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
                                                                                v704 = new Class[2];
                                                                                v704[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v704[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v711 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v713 = new Object[3];
                                                                                v713[0] = v686;
                                                                                v713[1] = "q";
                                                                                v713[2] = v711;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v750 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v719 = NewGlobalRef(v750);
                                                                                v750 = sub_46EF4360ED20(a1, 22769, v719);
                                                                            }
                                                                            v721 = new Object[2];
                                                                            v725 = Integer.valueOf();
                                                                            v721[0] = v725;
                                                                            v729 = Long.valueOf();
                                                                            v721[1] = v729;
                                                                            v733 = InternalUtil.invokeSpread();
                                                                            v751 = v733.intValue();
                                                                            pk.y = (int)v751;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v771) == 255) {
                                                                    } else {
                                                                        v218 = v771 + 1;
                                                                    }
                                                                }
                                                                v770 = v218;
                                                                v757 = v757;
                                                                v752 = v768;
                                                                v162 = v768 + 8;
                                                                v753.m256i_i32[0] = v162;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v120 == 0) {
                                                                    // goto LABEL_667;
                                                                }
                                                                v751 = v120.substring(v752);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(22760, v773))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v225 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v773 = v225.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v227 = NewGlobalRef(v773);
                                                                    v224 = sub_46EF4360ED20(a1, 22760, v227);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v751 == 0) {
                                                                    // goto LABEL_667;
                                                                }
                                                                v751 = v751.getBytes(v224);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v752 = v154;
                                                                v753.m256i_i64[0] = v751;
                                                                v753.m256i_i32[2] = 0;
                                                                if (v751 == 0) {
                                                                    // goto LABEL_667;
                                                                }
                                                                if (v753.m256i_i32[2] >= v751.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v753.m256i_i32[2] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v230 = GetPrimitiveArrayCritical(v751, 0);
                                                                v753.m256i_i32[0] = *(v230 + v753.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v751, v230, 2);
                                                                v753.m256i_i64[0] = ((long)v753.m256i_u32[0]) << 56;
                                                                v753.m256i_i64[1] = v751;
                                                                v753.m256i_i32[4] = 1;
                                                                if (v753.m256i_i32[4] >= v751.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v753.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v232 = GetPrimitiveArrayCritical(v751, 0);
                                                                v753.m256i_i32[2] = *(v232 + v753.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v751, v232, 2);
                                                                v753.m256i_i64[2] = 2;
                                                                v753.m256i_i64[0] = ((long)v753.m256i_u8[8]) << 48;
                                                                v753.m256i_i64[1] = v751;
                                                                if (v753.m256i_i32[4] >= v751.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v753.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v234 = GetPrimitiveArrayCritical(v751, 0);
                                                                v753.m256i_i32[2] = *(v234 + v753.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v751, v234, 2);
                                                                v753.m256i_i64[2] = 3;
                                                                v753.m256i_i64[0] = ((long)v753.m256i_u8[8]) << 40;
                                                                v753.m256i_i64[1] = v751;
                                                                if (v753.m256i_i32[4] >= v751.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v753.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v236 = GetPrimitiveArrayCritical(v751, 0);
                                                                v753.m256i_i32[2] = *(v236 + v753.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v751, v236, 2);
                                                                v753.m256i_i64[2] = 4;
                                                                v753.m256i_i64[0] = ((long)v753.m256i_u8[8]) << 32;
                                                                v753.m256i_i64[1] = v751;
                                                                if (v753.m256i_i32[4] >= v751.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v753.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v238 = GetPrimitiveArrayCritical(v751, 0);
                                                                v753.m256i_i32[2] = *(v238 + v753.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v751, v238, 2);
                                                                v753.m256i_i64[2] = 5;
                                                                v753.m256i_i64[0] = (int)(v753.m256i_i32[2] << 24);
                                                                v753.m256i_i64[1] = v751;
                                                                if (v753.m256i_i32[4] >= v751.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v753.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v240 = GetPrimitiveArrayCritical(v751, 0);
                                                                v753.m256i_i32[2] = *(v240 + v753.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v751, v240, 2);
                                                                v753.m256i_i64[2] = 6;
                                                                v753.m256i_i64[0] = v753.m256i_u8[8] << 16;
                                                                v753.m256i_i64[1] = v751;
                                                                if (v753.m256i_i32[4] >= v751.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v753.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v242 = GetPrimitiveArrayCritical(v751, 0);
                                                                v753.m256i_i32[2] = *(v242 + v753.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v751, v242, 2);
                                                                v753.m256i_i64[2] = 7;
                                                                v753.m256i_i64[0] = (int)(v753.m256i_i16[4] << 8);
                                                                v753.m256i_i64[1] = v751;
                                                                if ((v753.m256i_i32[4] >= v751.length) || (v753.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v244 = GetPrimitiveArrayCritical(v751, 0);
                                                                v753.m256i_i32[2] = *(v244 + v753.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v751, v244, 2);
                                                                *v753.m256i_i8 = v753.m256i_u8[8] | ((int)v753.m256i_u64[0]);
                                                                *(v753.m256i_u64[1]) = *v753.m256i_i8;
                                                                v753.m256i_i64[0] = v753.m256i_i64[2];
                                                                v753.m256i_i32[2] = 8;
                                                                v753.m256i_i64[1] = new byte[8];
                                                                v154 = v154 + 1;
                                                                if (v753.m256i_i64[1] == 0) {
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
                            // goto LABEL_259;
                        }
                    }
                    break;
                }
            }
            // label LABEL_667:
            // label LABEL_668:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
