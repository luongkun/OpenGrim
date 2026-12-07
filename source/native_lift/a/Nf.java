package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Nf
public class Nf {

    private static Comparator F; // Ljava/util/Comparator;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public Nf() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d1cf380  ((La/Tc;)J)
    // lift confidence: low
    public static long Y(Tc arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v28;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v44;
            long v46;
            long v52;
            long v53;
            long v58;
            long v59;
            long v61;
            long v63;
            long v70;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v94;
            long v95;
            long v98;
            long v101;
            long v102;
            long v108;
            long v109;
            long v113;
            long v115;
            long v116;
            long v121;
            long v123;
            long v126;
            long v130;
            long v132;
            long v137;
            long v138;
            long v143;
            long v145;
            long v148;
            long v149;
            long v151;
            long v153;
            long v158;
            long v159;
            long v163;
            long v164;
            long v167;
            long v169;
            long v176;
            long v181;
            long v190;
            long v192;
            long v198;
            long v203;
            long v210;
            long v212;
            long v218;
            long v220;
            long v225;
            long v228;
            long v230;
            long v236;
            long v238;
            long v239;
            long v241;
            long v243;
            long v245;
            long v248;
            long v252;
            long v260;
            long v266;
            long v269;
            long v271;
            long v277;
            long v281;
            long v283;
            long v290;
            long v295;
            long v304;
            long v306;
            long v313;
            long v319;
            long v323;
            long v330;
            long v331;
            long v332;
            long v335;
            long v336;

        v8 = Nf.a ^ 0x7D5F2E67F814;
        if (((int)(NativeSupport.raw(73125, v330))) == 0) {
            v61 = Object.lookup();
            return 0L;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            v335 = v61.findStatic();
            return 0L;
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v61;
            v86[1] = "\u00a2";
            v86[2] = v84;
            v330 = InternalUtil.invokeMethodHandle();
            v330 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v330);
            v330 = sub_46EF4360ED20(a1, 73125, v92);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v332 = Nf.g(arg0);
        if (v20 == 0) {
            // goto LABEL_25;
        }
        if (v332 != 0) {
            v331 = (int)(v332.ep());
            if (((int)v331) == 0) {
                // goto LABEL_29;
            }
            // label LABEL_25:
            if (v332 == 0) {
                // goto LABEL_184;
            }
            v28 = v332.kO();
            // label LABEL_29:
            if (((int)(NativeSupport.raw(73131, v330))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_119;
                }
                if (lookup == 0) {
                    // goto LABEL_119;
                }
                v121 = Object.lookup();
                // goto LABEL_119;
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_250;
                }
                v203 = NativeSupport.raw(a1, 3, Class.class, 0);
                v30 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_250;
                }
                NativeSupport.raw(a1, v203, 0, MethodHandles.Lookup.class);
                v30 = env;
                if (String.class == 0) {
                    // goto LABEL_250;
                }
                NativeSupport.raw(a1, v203, 1, String.class);
                v30 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_250;
                }
                NativeSupport.raw(a1, v203, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_119;
                }
                v210 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // goto LABEL_119;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                v212 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_285;
                }
                NativeSupport.raw(a1, aBxes);
                v121.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_119;
                }
                v218 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_286;
                }
                v335 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_250;
                }
                v220 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_119;
                }
                v218 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_286:
                    v59 = NativeSupport.raw(a1);
                    // label LABEL_251:
                    v151 = env;
                    if ((NativeSupport.raw(a1, v59, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(73140, v330))) != 0) {
                            // goto LABEL_144;
                        }
                        v281 = Object.lookup();
                        return 0L;
                        v283 = new Class[3];
                        v283[0] = MethodHandles.Lookup.class;
                        v283[1] = String.class;
                        v283[2] = MethodType.class;
                        v290 = MethodType.methodType();
                        return 0L;
                        v281.findStatic();
                        return 0L;
                        v295 = new Class[3];
                        v295[0] = Object.class;
                        v295[1] = Long.TYPE;
                        v295[2] = Long.TYPE;
                        v304 = MethodType.methodType();
                        v306 = new Object[3];
                        v306[0] = v281;
                        v306[1] = "\u00a2";
                        v306[2] = v304;
                        v330 = InternalUtil.invokeMethodHandle();
                        v330 = InternalUtil.spreadOf();
                        v198 = NewGlobalRef(v330);
                        // goto LABEL_183;
                    }
                    // label LABEL_283:
                    v164 = env;
                    // goto LABEL_284;
                    // label LABEL_282:
                    NativeSupport.raw(a1);
                    // goto LABEL_283;
                }
                v225 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v220[0] = v225;
                v220[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_119;
                }
                v228 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v30 = env;
                if (Object.class == 0) {
                    // goto LABEL_250;
                }
                v230 = NativeSupport.raw(a1, 3, Object.class, 0, v220, v210);
                v230[0] = v121;
                v230[1] = "\u00a2";
                v230[2] = v228;
                if (InternalUtil.class == 0) {
                    // goto LABEL_119;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_119;
                }
                v330 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_119;
                }
                v330 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v236 = NewGlobalRef(v330);
                v330 = sub_46EF4360ED20(a1, 73131, v236);
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_250;
            }
            v31 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_119;
            }
            v37 = Long.valueOf();
            v31[0] = v37;
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v38 = Long.valueOf();
            v31[1] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_119;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_119;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_119;
            }
            v42 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (Boolean.class == 0) {
                // goto LABEL_119;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_119;
            }
            v332 = (int)(v42.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (((int)v332) == 0) {
                return 0L;
            }
            if (((int)(NativeSupport.raw(73134, v336))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v239 = NativeSupport.newString(&0x5A0070006D007A);
                if (String.class == 0) {
                    // goto LABEL_119;
                }
                if (self.intern == 0) {
                    // goto LABEL_119;
                }
                v336 = v239.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v241 = NewGlobalRef(v336);
                v44 = sub_46EF4360ED20(a1, 73134, v241);
            }
            if (((int)(NativeSupport.raw(73137, v330))) != 0) {
                // goto LABEL_48;
            }
            // label LABEL_119:
            v59 = NativeSupport.exceptionOccurred();
            // goto LABEL_251;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_250;
            }
            v245 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            // label LABEL_250:
            v59 = NativeSupport.raw(a1);
            // goto LABEL_251;
            NativeSupport.raw(a1, v245, 2, v248);
            if (methodType == 0) {
                // goto LABEL_119;
            }
            v252 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            // goto LABEL_119;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_119;
            }
            v212 = env;
            NativeSupport.raw(a1, aBxes);
            v243.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (Void.class == 0) {
                // goto LABEL_119;
            }
            v218 = env;
            v335 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_250;
            }
            v260 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v260, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            v218 = env;
            v266 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v260[1] = v266;
            v260[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_119;
            }
            v269 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v30 = env;
            v271 = NativeSupport.raw(a1, 3, Object.class, 0, v260, v252);
            v271[0] = v243;
            v271[1] = "\u00a2";
            v271[2] = v269;
            v330 = InternalUtil.invokeMethodHandle();
            v330 = InternalUtil.spreadOf();
            v277 = NewGlobalRef(v330);
            v330 = sub_46EF4360ED20(a1, 73137, v277);
            // label LABEL_48:
            v30 = env;
            v46 = NativeSupport.raw(a1, 3, Object.class, 0);
            v46[0] = v44;
            v52 = Long.valueOf();
            v46[1] = v52;
            v53 = Long.valueOf();
            v46[2] = v53;
            InternalUtil.invokeSpread();
            v58 = env;
            if (NativeSupport.hasException()) {
                v59 = NativeSupport.raw(a1);
                // goto LABEL_251;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return 0L;
            }
            // goto LABEL_119;
            // goto LABEL_250;
            // goto LABEL_119;
            // goto LABEL_250;
            // goto LABEL_286;
            // label LABEL_285:
            v59 = NativeSupport.raw(a1);
            // goto LABEL_251;
        } else {
            v94 = env;
            if (NullPointerException.class == 0) {
                v95 = NativeSupport.raw(a1);
                // label LABEL_88:
                v98 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v95, Pl.class)) == 0) {
                        if ((v95 instanceof Pl) == 0) {
                            // goto LABEL_283;
                        }
                        // label LABEL_142:
                        // label LABEL_143:
                        if (((int)(NativeSupport.raw(73129, v330))) != 0) {
                            // label LABEL_144:
                            v153 = new Object[3];
                            v153[0] = v95;
                            v158 = Long.valueOf();
                            v153[1] = v158;
                            v159 = Long.valueOf();
                            v153[2] = v159;
                            v163 = InternalUtil.invokeSpread();
                            if (v163 != 0) {
                                v164 = env;
                                // label LABEL_284:
                                NativeSupport.raw(a1);
                                return 0L;
                            }
                            // label LABEL_184:
                            return 0L;
                        }
                        v167 = Object.lookup();
                        return 0L;
                        v169 = new Class[3];
                        v169[0] = MethodHandles.Lookup.class;
                        v169[1] = String.class;
                        v169[2] = MethodType.class;
                        v176 = MethodType.methodType();
                        return 0L;
                        v167.findStatic();
                        return 0L;
                        v181 = new Class[3];
                        v181[0] = Object.class;
                        v181[1] = Long.TYPE;
                        v181[2] = Long.TYPE;
                        v190 = MethodType.methodType();
                        v192 = new Object[3];
                        v192[0] = v167;
                        v192[1] = "\u00a2";
                        v192[2] = v190;
                        v330 = InternalUtil.invokeMethodHandle();
                        v330 = InternalUtil.spreadOf();
                        v198 = NewGlobalRef(v330);
                        // label LABEL_183:
                        v330 = sub_46EF4360ED20(a1, 73129, v198);
                        // goto LABEL_144;
                    }
                    if (((int)(NativeSupport.raw(73127, v330))) != 0) {
                        // label LABEL_91:
                        v101 = env;
                        v102 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v102[0] = v95;
                        v108 = Long.valueOf();
                        v102[1] = v108;
                        v109 = Long.valueOf();
                        v102[2] = v109;
                        v113 = InternalUtil.invokeSpread();
                        if (v113 != 0) {
                            Throw();
                        } else {
                            v238 = env;
                            if (NullPointerException.class == 0) {
                                v116 = NativeSupport.raw(a1);
                                // goto LABEL_140;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_111;
                        // goto LABEL_139;
                    }
                    // label LABEL_111:
                    v116 = NativeSupport.exceptionOccurred();
                    // label LABEL_140:
                    v151 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_282;
                    }
                    if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
                        // goto LABEL_283;
                    }
                    // goto LABEL_142;
                    v101 = env;
                    if (Class.class == 0) {
                        // goto LABEL_139;
                    }
                    v123 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v101 = env;
                    // label LABEL_139:
                    v116 = NativeSupport.raw(a1);
                    // goto LABEL_140;
                    NativeSupport.raw(a1, v123, 2, v126);
                    if (methodType == 0) {
                        // goto LABEL_111;
                    }
                    v130 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_111;
                    }
                    // goto LABEL_111;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_111;
                    }
                    v132 = env;
                    if (self.findStatic == 0) {
                        v116 = NativeSupport.raw(a1);
                        // goto LABEL_140;
                    }
                    v323 = NativeSupport.raw(a1, aBxes);
                    v115.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_111;
                    }
                    v137 = env;
                    v138 = NativeSupport.raw(a1, 3, Class.class, 0, v323, v130, MethodHandles.Lookup.class, v330);
                    v137 = env;
                    NativeSupport.raw(a1, v138, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_138;
                    }
                    v143 = env;
                    if (Long.TYPE == 0) {
                        v149 = NativeSupport.raw(a1);
                        // goto LABEL_295;
                    }
                    v145 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v138[1] = v145;
                    v138[2] = Long.TYPE;
                    // label LABEL_138:
                    // label LABEL_295:
                    if ((v149 instanceof Pl) == 0) {
                        v164 = env;
                        // goto LABEL_284;
                    }
                    // goto LABEL_143;
                    v137 = env;
                    v313 = NativeSupport.raw(a1, 3, Object.class, 0, v138);
                    v313[0] = v115;
                    v313[1] = "\u00a2";
                    v313[2] = v148;
                    v330 = InternalUtil.invokeMethodHandle();
                    v330 = InternalUtil.spreadOf();
                    v319 = NewGlobalRef(v330);
                    v330 = sub_46EF4360ED20(a1, 73127, v319);
                    // goto LABEL_91;
                    // goto LABEL_138;
                    v149 = NativeSupport.raw(a1);
                    // goto LABEL_295;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_283;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v95 = NativeSupport.exceptionOccurred();
        // goto LABEL_88;
    }

    // native EA: 0x46ef3d1c16b0  ((La/Tc;)La/CEU;)
    // lift confidence: low
    public static CEU g(Tc arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x1, CallStaticIntMethodA x1, CallStaticLongMethodA x1, CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x233, ExceptionClear x28, ExceptionOccurred x46, GetStaticLongField x1, GetStaticObjectField x48, IsInstanceOf x25, NewGlobalRef x21, NewObjectArray x83, NewStringUTF x42, PopLocalFrame x2, SetObjectArrayElement x235,
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d1d2d00  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d1d2d10  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x38D4;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Nf.c == 0) {
            // goto LABEL_206;
        }
        v158 = Nf.c.get(v9);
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
        if (Nf.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Nf.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Nf.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Nf.b, v40, 2);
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
        if (Nf.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Nf.d.get(v158);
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
            if (((int)(NativeSupport.raw(73135, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 73135, v119);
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
            if (((int)(NativeSupport.raw(73138, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 73138, v125);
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
                        if (((int)(NativeSupport.raw(73141, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x66004E002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 73141, v155);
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
            if (Nf.class == 0) {
                // goto LABEL_185;
            }
            if (Nf.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Nf.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Nf.class, Nf.d);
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
        if (Nf.c == 0) {
            // goto LABEL_206;
        }
        v158 = Nf.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3d1d5150  ((IJIIJ)I)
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

    // native EA: 0x46ef3d1d5220  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Nf.a(v73);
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

    // native EA: 0x46ef3d1d5e20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Nf.class == 0) {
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
        if (((int)(NativeSupport.raw(73142, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 73142, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(73143, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 73143, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(73144, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 73144, v86);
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

    // native EA: 0x46ef3d1d7090  ((JJ)I)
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
        if (Nf.class == 0) {
            // goto LABEL_138;
        }
        if (Nf.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Nf.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Nf.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Nf.g[0] != 0) {
            // goto LABEL_7;
        }
        if (Nf.class == 0) {
            // goto LABEL_138;
        }
        if (Nf.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Nf.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Nf.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Nf.f[0] != 0) && ((Nf.f[0] instanceof String) != 0)) {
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
                    v62 = ((-53) + ((v5 >> 35) & 0x7F)) + ((((-53) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Nf.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Nf.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Nf.f[0].toCharArray();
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
                        if (Nf.class == 0) {
                            break;
                        }
                        if (Nf.g == 0) {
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
                        if (Nf.g == 0) {
                            // goto LABEL_135;
                        }
                        Nf.g[(int)v6] = v50;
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

    // native EA: 0x46ef3d1d7f50  (()V)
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
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            long v116;
            long v117;
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            Object[] v160 = new Object[3];
            Object[] v162 = new Object[3];
            Object[] v164 = new Object[4];
            Object[] v166 = new Object[5];
            Object[] v168 = new Object[8];
            Object[] v171 = new Object[8];
            Object[] v174 = new Object[8];
            Object[] v177 = new Object[8];
            Object[] v180 = new Object[4];
            Object[] v181 = new Object[4];
            Object[] v182 = new Object[8];
            Object[] v184 = new Object[6];
            Object[] v185 = new Object[6];
            Object[] v186 = new Object[6];
            Object[] v187 = new Object[11];

        if (((int)(NativeSupport.raw(73145, v130))) != 0) {
            if (Nf.f == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x1004600690049);
            v130 = v35.intern();
            v37 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 73145, v37);
            if (Nf.f == 0) {
                // goto LABEL_70;
            }
        }
        Nf.f[0] = v130;
        Nf.f[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(73146, v129))) != 0) {
            if (Nf.g == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v129 = v39.intern();
            v41 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 73146, v41);
            if (Nf.g == 0) {
                // goto LABEL_70;
            }
        }
        Nf.g[1] = v129;
        if (((int)(NativeSupport.raw(73147, v128))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0xC003F0021004B);
            v128 = v42.intern();
            v44 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 73147, v44);
        }
        Nf.f[2] = v128;
        if (((int)(NativeSupport.raw(73148, v127))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x600065002C003E);
            v127 = v45.intern();
            v47 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(env, 73148, v47);
        }
        Nf.f[3] = v127;
        if (((int)(NativeSupport.raw(73149, v126))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x350031007B001E);
            v126 = v48.intern();
            v50 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(env, 73149, v50);
        }
        Nf.f[4] = v126;
        if (((int)(NativeSupport.raw(73150, v125))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v125 = v51.intern();
            v53 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(env, 73150, v53);
        }
        Nf.f[5] = v125;
        Nf.f[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(73151, v124))) != 0) {
            if (Nf.g != 0) {
                // goto LABEL_39;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v124 = v54.intern();
            v56 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(env, 73151, v56);
            if (Nf.g != 0) {
                // label LABEL_39:
                Nf.g[6] = v124;
                if (((int)(NativeSupport.raw(73152, v123))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x10000E00050041);
                    v123 = v57.intern();
                    v59 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 73152, v59);
                }
                Nf.f[7] = v123;
                if (((int)(NativeSupport.raw(73153, v122))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x56007400090051);
                    v122 = v60.intern();
                    v62 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 73153, v62);
                }
                Nf.f[8] = v122;
                if (((int)(NativeSupport.raw(73154, v121))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x3100600009006B);
                    v121 = v63.intern();
                    v65 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 73154, v65);
                }
                Nf.f[9] = v121;
                if (((int)(NativeSupport.raw(73155, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v120 = v66.intern();
                    v68 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 73155, v68);
                }
                Nf.f[10] = v120;
                if (((int)(NativeSupport.raw(73156, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v119 = v69.intern();
                    v71 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 73156, v71);
                }
                Nf.f[11] = v119;
                if (((int)(NativeSupport.raw(73157, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v118 = v72.intern();
                    v74 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 73157, v74);
                }
                Nf.f[12] = v118;
                if (((int)(NativeSupport.raw(73158, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v117 = v75.intern();
                    v77 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 73158, v77);
                }
                Nf.f[13] = v117;
                if (((int)(NativeSupport.raw(73159, v116))) != 0) {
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
                    v78 = NativeSupport.newString(stack);
                    v116 = v78.intern();
                    v80 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 73159, v80);
                }
                Nf.f[14] = v116;
                if (((int)(NativeSupport.raw(73162, v115))) != 0) {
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
                    v81 = NativeSupport.newString(stack);
                    v115 = v81.intern();
                    v83 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 73162, v83);
                }
                Nf.f[15] = v115;
                if (((int)(NativeSupport.raw(73165, v114))) != 0) {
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
                    v85 = NativeSupport.newString(stack);
                    v114 = v85.intern();
                    v87 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 73165, v87);
                }
                Nf.f[16] = v114;
                if (((int)(NativeSupport.raw(73167, v113))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v113 = v89.intern();
                    v91 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 73167, v91);
                }
                Nf.f[17] = v113;
                if (((int)(NativeSupport.raw(73169, v112))) != 0) {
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
                    v93 = NativeSupport.newString(stack);
                    v112 = v93.intern();
                    v95 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 73169, v95);
                }
                Nf.f[18] = v112;
                if (((int)(NativeSupport.raw(73171, v111))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v111 = v97.intern();
                    v99 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 73171, v99);
                }
                Nf.f[19] = v111;
                if (((int)(NativeSupport.raw(73172, v110))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v110 = v101.intern();
                    v103 = NewGlobalRef(v110);
                    v110 = sub_46EF4360ED20(env, 73172, v103);
                }
                Nf.f[20] = v110;
                if (((int)(NativeSupport.raw(73174, v109))) != 0) {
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
                    v109 = v105.intern();
                    v107 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 73174, v107);
                }
                Nf.f[21] = v109;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3d1da460  ((JJ)Ljava/lang/Class;)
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

        v53 = Nf.a(arg0);
        v54 = v53;
        if (Nf.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Nf.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Nf.f[0] == 0) || (v15 = Nf.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Nf.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Nf.class == 0) {
            // goto LABEL_41;
        }
        if (Nf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Nf.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Nf.class, Nf.g);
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
        if (Nf.class == 0) {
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
        if (Nf.class == 0) {
            // goto LABEL_41;
        }
        if (Nf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Nf.class, Nf.f);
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

    // native EA: 0x46ef3d1dac40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d1db0c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Nf.class == 0) {
            // goto LABEL_4;
        }
        if (Nf.a == 0) {
            // goto LABEL_4;
        }
        v30 = Nf.a(arg0);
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
                if (Nf.class == 0) {
                    // goto LABEL_4;
                }
                if (Nf.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Nf.b(v30);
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

    // native EA: 0x46ef3d1db4a0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Nf.class == 0) {
            // goto LABEL_4;
        }
        if (Nf.a == 0) {
            // goto LABEL_4;
        }
        v150 = Nf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nf.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Nf.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Nf.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Nf.f[0] != 0) {
            v16 = Nf.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Nf.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Nf.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Nf.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Nf.g[0] != 0) {
                        v150 = Nf.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Nf.g[0] != 0) {
                            v150 = Nf.g[0].substring(v151);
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
                            if (Nf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Nf.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Nf.b(v150);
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
                            if (Nf.g[0] != 0) {
                                v150 = Nf.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Nf.g[0] != 0) {
                                    v150 = Nf.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Nf.g[0] != 0) {
                                        v150 = Nf.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Nf.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Nf.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Nf.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Nf.f == 0) {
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
                                                if (Nf.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Nf.f[(int)v151] = v124;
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
                                                        if (Nf.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Nf.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Nf.b(v150);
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
                                            if (Nf.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Nf.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(73161, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 73161, v94);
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
                                                if (((int)(NativeSupport.raw(73164, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 73164, v148);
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
                                            if (Nf.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Nf.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Nf.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Nf.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Nf.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Nf.b(&0x2E39378DCB0A5);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Nf.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Nf.class == 0) {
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
        v108 = Nf.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Nf.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Nf.f[0].getKey();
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

    // native EA: 0x46ef3d1dd480  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d1ddc00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Nf.class == 0) {
            // goto LABEL_4;
        }
        if (Nf.a == 0) {
            // goto LABEL_4;
        }
        v37 = Nf.a(arg0);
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
                if (Nf.class == 0) {
                    // goto LABEL_4;
                }
                if (Nf.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Nf.b(v37);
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

    // native EA: 0x46ef3d1de060  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Nf.class == 0) {
            // goto LABEL_4;
        }
        if (Nf.a == 0) {
            // goto LABEL_4;
        }
        v315 = Nf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nf.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Nf.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Nf.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Nf.f[0] == 0) || (v16 = Nf.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Nf.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Nf.f[0] != 0) {
                v315 = Nf.f[0].getKey();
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
        if (Nf.class == 0) {
            // goto LABEL_4;
        }
        if (Nf.b == 0) {
            // goto LABEL_4;
        }
        v315 = Nf.b(v315);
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
                if (Nf.class == 0) {
                    // goto LABEL_4;
                }
                if (Nf.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Nf.b(v315);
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
        if (Nf.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Nf.a == 0) {
                // goto LABEL_4;
            }
            v315 = Nf.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(73179, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 73179, v105);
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
                v315 = Nf.b(&0x2E39378DCB0A5);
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
                            if (Nf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Nf.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Nf.b(v315);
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
                        if (Nf.f == 0) {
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
                        if (Nf.f == 0) {
                            // goto LABEL_289;
                        }
                        Nf.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(73180, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 73180, v172);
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
                        if (((int)(NativeSupport.raw(73181, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 73181, v197);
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
                        if (Nf.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Nf.f[0].getName();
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
                        if (Nf.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Nf.f[0].getName();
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
                                if (((int)(NativeSupport.raw(73183, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 73183, v223);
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
                        if (Nf.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Nf.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Nf.b(&0x2E39378DCB0A5);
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
            if (Nf.class == 0) {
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

    // native EA: 0x46ef3d1e1580  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 163) {
            if ((((int)v138) != 65) && (((int)v138) != 103)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 198) || (((int)v138) == 164)) {
            // label LABEL_11:
            if (Nf.class == 0) {
                // goto LABEL_22;
            }
            if (Nf.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Nf.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Nf.class, Nf.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Nf.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Nf.class, Nf.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Nf.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Nf.class, Nf.a, arg4);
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
                        case 65:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 164:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 103:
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
        if (Nf.class == 0) {
            // goto LABEL_22;
        }
        if (Nf.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Nf.class, Nf.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Nf.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Nf.class, Nf.f);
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
        if (Nf.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Nf.class, Nf.a, arg4);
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
                                if (v138 == 162) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 81) {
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
        if (((int)(NativeSupport.raw(73186, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 73186, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(73187, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 73187, v110);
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
        if (((int)(NativeSupport.raw(73188, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 73188, v113);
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

    // native EA: 0x46ef3d1e33a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Nf.a(arg0);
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

    // native EA: 0x46ef3d1e3a20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Nf.class == 0) {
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
        if (Nf.class == 0) {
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
        if (((int)(NativeSupport.raw(73190, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 73190, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(73191, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 73191, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(73192, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 73192, v79);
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
            super.<init>(v86, Nf.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d1e4bd0  (()V)
    // lift confidence: low
    private static void _69b5b1e0dd5da5ee4ebb5e639aafad4f() {
            long v22;
            long v30;
            long v31;
            long v35;
            long v36;
            long v40;
            long v42;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            int v77;
            long v86;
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
            long v108;
            long v109;
            int v110;
            long v111;
            int v121;
            long v127;
            long v130;
            long v133;
            long v136;
            long v142;
            int v143;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            long v158;
            int v163;
            long v166;
            int v167;
            int v170;
            long v171;
            long v173;
            long v177;
            long v178;
            long v180;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            int v200;
            int v202;
            long v208;
            long v213;
            long v214;
            long v216;
            long v220;
            long v221;
            long v222;
            long v224;
            long v228;
            long v232;
            int v233;
            long v251;
            long v257;
            long v265;
            long v268;
            long v271;
            long v274;
            long v280;
            int v281;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v305;
            long v307;
            int v319;
            long v321;
            long v322;
            long v324;
            long v326;
            long v328;
            long v336;
            long v342;
            long v345;
            long v351;
            long v356;
            long v366;
            long v368;
            int v380;
            long v382;
            long v383;
            long v385;
            long v387;
            long v389;
            long v397;
            long v403;
            long v406;
            long v412;
            long v417;
            long v427;
            long v429;
            long v430;
            long v432;
            long v437;
            long v440;
            long v441;
            byte v449;
            byte v450;
            byte v451;
            long v464;
            long v465;
            long v466;
            long v467;
            long v469;
            long v470;
            long v471;
            long v472;
            long v473;
            long v474;
            long v475;
            long v476;
            long v490;
            long v505;
            int v506;
            long v518;
            int v519;
            Object[] v520 = new Object[2];
            Object[] v522 = new Object[2];
            Object[] v524 = new Object[4];
            Object[] v526 = new Object[4];
            Object[] v528 = new Object[4];
            Object[] v529 = new Object[4];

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
            // goto LABEL_440;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ye == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nf.class == 0) {
            // goto LABEL_4;
        }
        if (Nf.a == 0) {
            // goto LABEL_4;
        }
        Nf.a = odd.Ye(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Nf.f == 0) {
            // goto LABEL_4;
        }
        Nf.f = new Object[(int)22];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Nf.g == 0) {
            // goto LABEL_4;
        }
        Nf.g = new String[(int)22];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nf.a == 0) {
            // goto LABEL_4;
        }
        Nf.a();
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
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_440;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nf.class == 0) {
            // goto LABEL_4;
        }
        if (Nf.d == 0) {
            // goto LABEL_4;
        }
        Nf.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nf.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = Nf.a ^ 0x151092B19713;
        if (((int)(NativeSupport.raw(73197, v476))) != 0) {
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
            v476 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v476);
            v31 = sub_46EF4360ED20(a1, 73197, v51);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(73199, v475))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v475 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v475);
            v36 = sub_46EF4360ED20(a1, 73199, v54);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v42 = HIBYTE(Nf.a);
            v437 = (int)(((int)(v42 >>> 32)) >>> 32);
            v467 = (byte)v42;
            v437 = (byte)v42;
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_443:
                // label LABEL_441:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v437);
            do {
                v437 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v40 == 0) {
                    // goto LABEL_440;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_443;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v437);
                if (0 >= 0xFF) {
                    v518 = Cipher.getInstance(v31);
                    v519 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v519;
                } else {
                    v56 = 0 + 1;
                }
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v40 == 0) {
                // goto LABEL_440;
            }
            super.<init>(v40);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if ((SecretKeyFactory.getInstance(v36)) == 0) {
                // goto LABEL_440;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            if (v66 == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v66 == 0) {
                // goto LABEL_440;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v518 == 0) {
                // label LABEL_440:
                // goto LABEL_441;
            }
            v518.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v66);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v71 = new long[4];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(73202, v474))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v474 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v474);
                v73 = sub_46EF4360ED20(a1, 73202, v76);
            }
            v77 = sub_46EF4360F510(a1, v73);
            // label LABEL_96:
            v466 = v56;
            v441 = 8;
            if (v73 == 0) {
                // goto LABEL_440;
            }
            if (((int)(NativeSupport.raw(73203, v473))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v87 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v473 = v87.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v89 = NewGlobalRef(v473);
                v86 = sub_46EF4360ED20(a1, 73203, v89);
            }
            if ((v73.substring(0, 8)) != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v91 = v73.substring(0, 8).getBytes(v86);
                if (v91 != 0) {
                    if ((((int)0) < v91.length) && (((int)0) >= 0)) {
                        v93 = GetPrimitiveArrayCritical(v91, 0);
                        ReleasePrimitiveArrayCritical(v91, v93, 2);
                        if ((((int)1) < v91.length) && (((int)1) >= 0)) {
                            v95 = GetPrimitiveArrayCritical(v91, 0);
                            ReleasePrimitiveArrayCritical(v91, v95, 2);
                            if ((((int)2) < v91.length) && (((int)2) >= 0)) {
                                v97 = GetPrimitiveArrayCritical(v91, 0);
                                ReleasePrimitiveArrayCritical(v91, v97, 2);
                                if ((((int)3) < v91.length) && (((int)3) >= 0)) {
                                    v99 = GetPrimitiveArrayCritical(v91, 0);
                                    ReleasePrimitiveArrayCritical(v91, v99, 2);
                                    if ((((int)4) < v91.length) && (((int)4) >= 0)) {
                                        v101 = GetPrimitiveArrayCritical(v91, 0);
                                        ReleasePrimitiveArrayCritical(v91, v101, 2);
                                        if ((((int)5) < v91.length) && (((int)5) >= 0)) {
                                            v103 = GetPrimitiveArrayCritical(v91, 0);
                                            ReleasePrimitiveArrayCritical(v91, v103, 2);
                                            if ((((int)6) < v91.length) && (((int)6) >= 0)) {
                                                v105 = GetPrimitiveArrayCritical(v91, 0);
                                                ReleasePrimitiveArrayCritical(v91, v105, 2);
                                                if ((((int)7) < v91.length) && (((int)7) >= 0)) {
                                                    v107 = GetPrimitiveArrayCritical(v91, 0);
                                                    ReleasePrimitiveArrayCritical(v91, v107, 2);
                                                    v108 = LOBYTE(*(v107 + ((int)7)));
                                                    v109 = new byte[8];
                                                    if (v109 != 0) {
                                                        v110 = 0 + 1;
                                                        while (1) {
                                                            v464 = v77;
                                                            v466 = v466;
                                                            v437 = (int)(SHIBYTE(v108));
                                                            v121 = jni_558(a1);
                                                            if (((int)0) >= v121) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v109, (int)0, 1, v437);
                                                            v437 = (int)(SBYTE6(v108));
                                                            if (((int)1) >= v109.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v109, (int)1, 1, v437);
                                                            v437 = (int)(SBYTE5(v108));
                                                            if (((int)2) >= v109.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v109, (int)2, 1, v437);
                                                            v127 = (int)(v108 >>> 32);
                                                            v127 = SBYTE4(v108);
                                                            if (((int)3) >= v109.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v109, (int)3, 1, v127);
                                                            v130 = v108 >> 24;
                                                            v130 = SBYTE3(v108);
                                                            if (((int)4) >= v109.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v109, (int)4, 1, v130);
                                                            v133 = v108 >> 16;
                                                            v133 = SBYTE2(v108);
                                                            if (((int)5) >= v109.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v109, (int)5, 1, v133);
                                                            v136 = v108 >> 8;
                                                            v136 = SBYTE1(v108);
                                                            if (((int)6) >= v109.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v109, (int)6, 1, v136);
                                                            v437 = (int)(((int)(v108 >>> 32)) >>> 32);
                                                            v437 = (byte)v108;
                                                            if ((((int)7) >= v109.length) || (((int)7) < 0)) {
                                                                // goto LABEL_443;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v109, (int)7, 1, v437);
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v35 == 0) {
                                                                // goto LABEL_440;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v142 = v35.doFinal(v109);
                                                            if ((v35.doFinal(v109)) == 0) {
                                                                // goto LABEL_440;
                                                            }
                                                            v143 = v35.doFinal(v109).length;
                                                            if (((int)0) >= v143) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v142, 0);
                                                            ReleasePrimitiveArrayCritical(v142, v144, 2);
                                                            if (((int)1) >= v142.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v142, 0);
                                                            ReleasePrimitiveArrayCritical(v142, v146, 2);
                                                            if (((int)2) >= v142.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v148 = GetPrimitiveArrayCritical(v142, 0);
                                                            ReleasePrimitiveArrayCritical(v142, v148, 2);
                                                            if (((int)3) >= v142.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v150 = GetPrimitiveArrayCritical(v142, 0);
                                                            ReleasePrimitiveArrayCritical(v142, v150, 2);
                                                            if (((int)4) >= v142.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v152 = GetPrimitiveArrayCritical(v142, 0);
                                                            ReleasePrimitiveArrayCritical(v142, v152, 2);
                                                            if (((int)5) >= v142.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v154 = GetPrimitiveArrayCritical(v142, 0);
                                                            ReleasePrimitiveArrayCritical(v142, v154, 2);
                                                            if (((int)6) >= v142.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v156 = GetPrimitiveArrayCritical(v142, 0);
                                                            ReleasePrimitiveArrayCritical(v142, v156, 2);
                                                            if ((((int)7) >= v142.length) || (((int)7) < 0)) {
                                                                // goto LABEL_443;
                                                            }
                                                            v158 = GetPrimitiveArrayCritical(v142, 0);
                                                            ReleasePrimitiveArrayCritical(v142, v158, 2);
                                                            if (((int)v466) >= 0xFF) {
                                                            } else {
                                                                v163 = v466 + 1;
                                                            }
                                                            if (((int)(LOBYTE(*(v107 + ((int)7))))) != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_440;
                                                                }
                                                                if ((((int)0) >= v71.length) || (((int)0) < 0)) {
                                                                    // goto LABEL_443;
                                                                }
                                                                v490 = LOBYTE(*(v107 + ((int)7)));
                                                                SetLongArrayRegion(v71, (int)0, 1, v490);
                                                                if (v441 < ((int)v464)) {
                                                                    if (v163 == 255) {
                                                                    } else {
                                                                        v200 = v163 + 1;
                                                                    }
                                                                    v202 = v441 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(73205, v472))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v171 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v472 = v171.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v173 = NewGlobalRef(v472);
                                                                    v166 = sub_46EF4360ED20(a1, 73205, v173);
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v170 = sub_46EF4360F510(a1, v166);
                                                            } else {
                                                                if ((sub_46EF4360F510(a1, v166)) == 0) {
                                                                    // goto LABEL_440;
                                                                }
                                                                v167 = sub_46EF4360F510(a1, v166).length;
                                                                if ((((int)v166) >= v167) || (((int)v166) < 0)) {
                                                                    // goto LABEL_443;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v166, 1, v202);
                                                                if (0 >= ((int)v464)) {
                                                                    if (Nf.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Nf.b == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    Nf.b = v71;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (ConcurrentHashMap.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v208 = new ConcurrentHashMap();
                                                                    if (v208 == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self. >= init>) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (v208 == 0) {
                                                                        // goto LABEL_440;
                                                                    }
                                                                    super.<init>();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Nf.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (Nf.c == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    Nf.c = v208;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(73208, v470))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v214 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v470 = v214.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v216 = NewGlobalRef(v470);
                                                                        v213 = sub_46EF4360ED20(a1, 73208, v216);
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
                                                                    v220 = Cipher.getInstance(v213);
                                                                    if (((int)(NativeSupport.raw(73209, v469))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        v222 = NativeSupport.newString(&4522052);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v469 = v222.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v224 = NewGlobalRef(v469);
                                                                        v221 = sub_46EF4360ED20(a1, 73209, v224);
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
                                                                    v228 = new byte[8];
                                                                    if (v228 == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v437 = __PAIR64__((int)(v42 >>> 32), v467);
                                                                    if ((((int)0) >= v228.length) || (((int)0) < 0)) {
                                                                        // goto LABEL_443;
                                                                    }
                                                                    NativeSupport.setByteArrayRegion(v228, (int)0, 1, v437);
                                                                    while (1) {
                                                                        v464 = 1;
                                                                        v437 = (int)((byte)(((long)(v30 << 8)) >> 56));
                                                                        if (v228 == 0) {
                                                                            // goto LABEL_440;
                                                                        }
                                                                        if ((((int)1) >= v228.length) || (((int)1) < 0)) {
                                                                            // goto LABEL_443;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v228, (int)1, 1, v437);
                                                                        if (v163 >= 0xFF) {
                                                                            v505 = Cipher.getInstance(v213);
                                                                            v506 = SecretKeyFactory.getInstance(v221);
                                                                            SecretKeyFactory.getInstance(v221) = v506;
                                                                        } else {
                                                                            ++v163;
                                                                        }
                                                                        v233 = v464 + 1;
                                                                        v232 = 8 + 8;
                                                                        v466 = 0;
                                                                        if (v232 == 64) {
                                                                            if (v228 == 0) {
                                                                                // goto LABEL_440;
                                                                            }
                                                                            super.<init>(v228);
                                                                            if ((SecretKeyFactory.getInstance(v221)) == 0) {
                                                                                // goto LABEL_440;
                                                                            }
                                                                            v251 = new IvParameterSpec();
                                                                            if (v251 != 0) {
                                                                                if (v251 == 0) {
                                                                                    // goto LABEL_440;
                                                                                }
                                                                                super.<init>(new byte[8]);
                                                                                if (v505 == 0) {
                                                                                    // goto LABEL_440;
                                                                                }
                                                                                v505.init(2, SecretKeyFactory.getInstance(v221).generateSecret(v228), v251);
                                                                                v257 = new byte[8];
                                                                                if (v257 != 0) {
                                                                                    if (((int)0) >= v257.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)0) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    v451 = (int)(SHIBYTE(0x9363145F66CA1410));
                                                                                    NativeSupport.setByteArrayRegion(v257, (int)0, 1, v451);
                                                                                    if (((int)1) >= v257.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)1) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    v450 = (int)(SBYTE6(0x9363145F66CA1410));
                                                                                    NativeSupport.setByteArrayRegion(v257, (int)1, 1, v450);
                                                                                    if (((int)2) >= v257.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)2) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    v449 = (int)(SBYTE5(0x9363145F66CA1410));
                                                                                    NativeSupport.setByteArrayRegion(v257, (int)2, 1, v449);
                                                                                    v265 = (int)(0x9363145F66CA1410 >>> 32);
                                                                                    v265 = SBYTE4(0x9363145F66CA1410);
                                                                                    if (((int)3) >= v257.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)3) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    NativeSupport.setByteArrayRegion(v257, (int)3, 1, v265);
                                                                                    v268 = 0x9363145F66CA1410 >> 24;
                                                                                    v268 = SBYTE3(0x9363145F66CA1410);
                                                                                    if (((int)4) >= v257.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)4) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    NativeSupport.setByteArrayRegion(v257, (int)4, 1, v268);
                                                                                    v271 = 0x9363145F66CA1410 >> 16;
                                                                                    v271 = SBYTE2(0x9363145F66CA1410);
                                                                                    if (((int)5) >= v257.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)5) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    NativeSupport.setByteArrayRegion(v257, (int)5, 1, v271);
                                                                                    v274 = 0x9363145F66CA1410 >> 8;
                                                                                    v274 = SBYTE1(0x9363145F66CA1410);
                                                                                    if (((int)6) >= v257.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)6) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    NativeSupport.setByteArrayRegion(v257, (int)6, 1, v274);
                                                                                    if ((((int)7) >= v257.length) || (((int)7) < 0)) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    NativeSupport.setByteArrayRegion(v257, (int)7, 1, &0x9363145F66CA1410);
                                                                                    if (v220 == 0) {
                                                                                        // goto LABEL_440;
                                                                                    }
                                                                                    v280 = v220.doFinal(v257);
                                                                                    if ((v220.doFinal(v257)) == 0) {
                                                                                        // goto LABEL_440;
                                                                                    }
                                                                                    v281 = v220.doFinal(v257).length;
                                                                                    if (((int)0) >= v281) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)0) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    v282 = GetPrimitiveArrayCritical(v280, 0);
                                                                                    ReleasePrimitiveArrayCritical(v280, v282, 2);
                                                                                    if (((int)1) >= v280.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)1) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    v284 = GetPrimitiveArrayCritical(v280, 0);
                                                                                    ReleasePrimitiveArrayCritical(v280, v284, 2);
                                                                                    if (((int)2) >= v280.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)2) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    v286 = GetPrimitiveArrayCritical(v280, 0);
                                                                                    ReleasePrimitiveArrayCritical(v280, v286, 2);
                                                                                    if (((int)3) >= v280.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)3) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    v288 = GetPrimitiveArrayCritical(v280, 0);
                                                                                    ReleasePrimitiveArrayCritical(v280, v288, 2);
                                                                                    if (((int)4) >= v280.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)4) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    v290 = GetPrimitiveArrayCritical(v280, 0);
                                                                                    ReleasePrimitiveArrayCritical(v280, v290, 2);
                                                                                    if (((int)5) >= v280.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)5) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    v292 = GetPrimitiveArrayCritical(v280, 0);
                                                                                    ReleasePrimitiveArrayCritical(v280, v292, 2);
                                                                                    if (((int)6) >= v280.length) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    if (((int)6) < 0) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    v294 = GetPrimitiveArrayCritical(v280, 0);
                                                                                    ReleasePrimitiveArrayCritical(v280, v294, 2);
                                                                                    if ((((int)7) >= v280.length) || (((int)7) < 0)) {
                                                                                        // goto LABEL_443;
                                                                                    }
                                                                                    v296 = GetPrimitiveArrayCritical(v280, 0);
                                                                                    ReleasePrimitiveArrayCritical(v280, v296, 2);
                                                                                    if (((int)(v466 - 255)) <= 0xFFFFFEFF) {
                                                                                    }
                                                                                    Nf.e = 0x9363145F66CA1410;
                                                                                    if (((int)(NativeSupport.raw(73210, v465))) == 0) {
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
                                                                                        if (Integer.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (Integer.TYPE == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v305 = env;
                                                                                        NativeSupport.raw(a1, Integer.class);
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v307 = new Class[1];
                                                                                        if (Object.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v307[0] = Object.class;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (MethodType.methodType == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v441 = MethodType.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (UQ.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (MethodHandleNatives.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v319 = ((long)(new Class[0])) >> 32;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v427 = (int)(v319 >>> 32);
                                                                                        v321 = MethodType.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        // goto LABEL_4;
                                                                                        v427 = 5;
                                                                                        v322 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v324 = new Class[1];
                                                                                        v324[0] = UQ.class;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v326 = MethodType.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        // goto LABEL_4;
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v328 = new Class[6];
                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v328[0] = MethodHandles.Lookup.class;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v328[1] = String.class;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v328[2] = MethodType.class;
                                                                                        v328[3] = MethodType.class;
                                                                                        if (MethodHandle.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v328[4] = MethodHandle.class;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v328[5] = MethodType.class;
                                                                                        v336 = MethodType.methodType();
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
                                                                                        v440.findStatic();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        // goto LABEL_4;
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v429 = new Class[0];
                                                                                        v342 = MethodType.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (Object.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v345 = new Object[6];
                                                                                        v345[0] = v440;
                                                                                        v345[1] = "applyAsInt";
                                                                                        v345[2] = v342;
                                                                                        v345[3] = v441;
                                                                                        v345[4] = v322;
                                                                                        v345[5] = v326;
                                                                                        if (InternalUtil.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v465 = InternalUtil.invokeMethodHandle();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v465 = InternalUtil.spreadOf();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v351 = NewGlobalRef(v465);
                                                                                        v465 = sub_46EF4360ED20(a1, 73210, v351);
                                                                                    }
                                                                                    new Object[0];
                                                                                    v356 = InternalUtil.invokeSpread();
                                                                                    if ((Comparator.comparingInt(v356)) == 0) {
                                                                                        // goto LABEL_440;
                                                                                    }
                                                                                    if (((int)(NativeSupport.raw(73211, v465))) == 0) {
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
                                                                                        if (Long.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (Long.TYPE == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v366 = env;
                                                                                        NativeSupport.raw(a1, Long.class);
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v368 = new Class[1];
                                                                                        if (Object.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v368[0] = Object.class;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (MethodType.methodType == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v441 = MethodType.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (UQ.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (MethodHandleNatives.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v380 = ((long)(new Class[0])) >> 32;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v430 = (int)(v380 >>> 32);
                                                                                        v382 = MethodType.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        // goto LABEL_4;
                                                                                        v430 = 5;
                                                                                        v383 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v385 = new Class[1];
                                                                                        v385[0] = UQ.class;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v387 = MethodType.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        // goto LABEL_4;
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v389 = new Class[6];
                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v389[0] = MethodHandles.Lookup.class;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v389[1] = String.class;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v389[2] = MethodType.class;
                                                                                        v389[3] = MethodType.class;
                                                                                        if (MethodHandle.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v389[4] = MethodHandle.class;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v389[5] = MethodType.class;
                                                                                        v397 = MethodType.methodType();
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
                                                                                        v440.findStatic();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        // goto LABEL_4;
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v432 = new Class[0];
                                                                                        v403 = MethodType.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (Object.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v406 = new Object[6];
                                                                                        v406[0] = v440;
                                                                                        v406[1] = "applyAsLong";
                                                                                        v406[2] = v403;
                                                                                        v406[3] = v441;
                                                                                        v406[4] = v383;
                                                                                        v406[5] = v387;
                                                                                        if (InternalUtil.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v465 = InternalUtil.invokeMethodHandle();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v465 = InternalUtil.spreadOf();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v412 = NewGlobalRef(v465);
                                                                                        v465 = sub_46EF4360ED20(a1, 73211, v412);
                                                                                    }
                                                                                    new Object[0];
                                                                                    v417 = InternalUtil.invokeSpread();
                                                                                    if ((Comparator.comparingInt(v356).reversed()) == 0) {
                                                                                        // goto LABEL_440;
                                                                                    }
                                                                                    if ((Comparator.comparingInt(v356).reversed().thenComparingLong(v417)) == 0) {
                                                                                        // goto LABEL_440;
                                                                                    }
                                                                                    Nf.F = Comparator.comparingInt(v356).reversed().thenComparingLong(v417).reversed();
                                                                                }
                                                                            }
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                }
                                                                if (0 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v163;
                                                            }
                                                            // label LABEL_187:
                                                            v464 = 0;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v466 == 0) {
                                                                // goto LABEL_440;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(73206, v471))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v178 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v471 = v178.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v180 = NewGlobalRef(v471);
                                                                v177 = sub_46EF4360ED20(a1, 73206, v180);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if ((v466.substring(0, 8)) == 0) {
                                                                // goto LABEL_440;
                                                            }
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v91 = v466.substring(0, 8).getBytes(v177);
                                                            if (v91 == 0) {
                                                                // goto LABEL_440;
                                                            }
                                                            if (((int)0) >= v91.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)0) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v91, 0);
                                                            ReleasePrimitiveArrayCritical(v91, v183, 2);
                                                            if (((int)1) >= v91.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)1) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v91, 0);
                                                            ReleasePrimitiveArrayCritical(v91, v185, 2);
                                                            if (((int)2) >= v91.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)2) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v91, 0);
                                                            ReleasePrimitiveArrayCritical(v91, v187, 2);
                                                            if (((int)3) >= v91.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)3) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v91, 0);
                                                            ReleasePrimitiveArrayCritical(v91, v189, 2);
                                                            if (((int)4) >= v91.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)4) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v91, 0);
                                                            ReleasePrimitiveArrayCritical(v91, v191, 2);
                                                            if (((int)5) >= v91.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)5) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v91, 0);
                                                            ReleasePrimitiveArrayCritical(v91, v193, 2);
                                                            if (((int)6) >= v91.length) {
                                                                // goto LABEL_443;
                                                            }
                                                            if (((int)6) < 0) {
                                                                // goto LABEL_443;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v91, 0);
                                                            ReleasePrimitiveArrayCritical(v91, v195, 2);
                                                            if ((((int)7) >= v91.length) || (((int)7) < 0)) {
                                                                // goto LABEL_443;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v91, 0);
                                                            ReleasePrimitiveArrayCritical(v91, v197, 2);
        // [invalid target] (int)((LOWORD(*(v195 + ((int)6)))) << 8) = (LOBYTE(*(v197 + ((int)7)))) | ((int)((int)((LOWORD(*(v195 + ((int)6)))) << 8)));
                                                            v108 = (int)((LOWORD(*(v195 + ((int)6)))) << 8);
                                                            v111 = new byte[8];
                                                            v110 = v110 + 1;
                                                            // goto LABEL_4;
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
                    // goto LABEL_443;
                }
            }
            // goto LABEL_440;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
