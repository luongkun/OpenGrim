package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/GO
public class GO {

    private static int I; // I
    private static int d; // I
    private au P; // La/au;
    private jB R; // La/jB;
    private wg v; // La/wg;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public GO() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39222270  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean F(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, ExceptionCheck x162, ExceptionClear x26, ExceptionOccurred x52, GetArrayLength x6, GetObjectArrayElement x5, GetStaticLongField x1, GetStaticObjectField x36, IsInstanceOf x27, IsSameObject x3, NewGlobalRef x16, NewObjectArray x63, NewStringUTF x32, PopLocalFrame x2, SetObjectArrayElement x195, Throw x9, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3922c5c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean t(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x198, ExceptionClear x31, ExceptionOccurred x64, GetArrayLength x6, GetObjectArrayElement x6, GetStaticLongField x1, GetStaticObjectField x42, IsInstanceOf x37, IsSameObject x1, NewGlobalRef x19, NewObjectArray x76, NewStringUTF x38, PopLocalFrame x3, SetObjectArrayElement x239, Throw x11, ThrowNew x9
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef39238840  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean i(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x194, ExceptionClear x144, ExceptionOccurred x185, GetArrayLength x4, GetObjectArrayElement x4, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x141, IsSameObject x1, NewGlobalRef x20, NewObjectArray x78, NewStringUTF x40, SetObjectArrayElement x234, Throw x7, ThrowNew x8
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    private boolean q(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef39246df0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean D(Object[] arg0) {
            byte v10;
            byte v15;
            long v20;
            long v25;
            long v26;
            long v30;
            long v34;
            long v40;
            long v41;
            long v45;
            long v50;
            long v51;
            long v57;
            long v58;
            long v62;
            long v64;
            long v65;
            long v68;
            long v71;
            long v76;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v100;
            long v103;
            long v108;
            long v111;
            long v114;
            long v123;
            long v125;
            long v131;
            long v134;
            long v136;
            long v137;
            long v143;
            long v144;
            long v148;
            long v150;
            long v151;
            long v153;
            long v158;
            long v164;
            long v166;
            long v170;
            long v173;
            long v177;
            long v180;
            long v184;
            long v186;
            long v192;
            long v195;
            long v197;
            long v203;
            long v204;
            long v208;
            long v210;
            long v212;
            long v219;
            long v224;
            long v227;
            long v235;
            long v237;
            long v243;
            long v246;
            long v248;
            long v251;
            long v254;
            long v258;
            long v261;
            long v264;
            long v269;
            long v273;
            long v275;
            long v281;
            long v284;
            long v290;
            long v291;
            long v295;
            long v300;
            long v302;
            long v309;
            long v314;
            long v317;
            long v325;
            long v327;
            long v333;
            long v337;
            long v344;
            long v348;
            long v353;
            long v354;
            long v355;
            long v356;

        if (arg0 == 0) {
            // goto LABEL_244;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_245;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_52;
        }
        if (arg0[1] == 0) {
            // label LABEL_244:
            // label LABEL_245:
            return false;
        }
        arg0[1].longValue();
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        v15 = arg0[3] instanceof wX;
        if (v15 == 0) {
            // label LABEL_52:
            // label LABEL_53:
            // goto LABEL_245;
        }
        if (((int)(NativeSupport.raw(82527, v353))) == 0) {
            v355 = Object.lookup();
            return false;
            v68 = new Class[3];
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v76 = MethodType.methodType();
            v355 = v355.findStatic();
            return false;
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v355;
            v91[1] = "R";
            v91[2] = v89;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 82527, v97);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof tt) == 0) {
            // goto LABEL_53;
        }
        if (((int)(NativeSupport.raw(82529, v353))) == 0) {
            v355 = Object.lookup();
            return false;
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v108 = MethodType.methodType();
            return false;
            v356 = v355.findStatic();
            v111 = new Class[4];
            v111[0] = Object.class;
            v114 = env;
            NativeSupport.raw(a1, v111, 1, Object.class);
            v111[2] = Long.TYPE;
            v111[3] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v355;
            v125[1] = "\u00d5";
            v125[2] = v123;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 82529, v131);
        }
        v34 = new Object[4];
        v34[0] = arg0[2];
        v34[1] = arg0[3];
        v40 = Long.valueOf();
        v34[2] = v40;
        v41 = Long.valueOf();
        v34[3] = v41;
        v45 = InternalUtil.invokeSpread();
        if (v30 != 0) {
            // label LABEL_40:
            if (((int)(NativeSupport.raw(82537, v353))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_128;
                }
                if (lookup == 0) {
                    // goto LABEL_128;
                }
                v153 = Object.lookup();
                // goto LABEL_128;
                v50 = env;
                if (Class.class == 0) {
                    // goto LABEL_155;
                }
                v158 = NativeSupport.raw(a1, 3, Class.class, 0);
                v50 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_155;
                }
                NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
                v50 = env;
                if (String.class == 0) {
                    // goto LABEL_155;
                }
                NativeSupport.raw(a1, v158, 1, String.class);
                v50 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_155;
                }
                NativeSupport.raw(a1, v158, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_128;
                }
                v164 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                // goto LABEL_128;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_128;
                }
                v166 = env;
                if (self.findStatic == 0) {
                    v65 = NativeSupport.raw(a1);
                    // label LABEL_156:
                    v195 = env;
                    if ((NativeSupport.raw(a1, v65, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(82538, v353))) == 0) {
                            v210 = Object.lookup();
                            return false;
                            v212 = new Class[3];
                            v212[0] = MethodHandles.Lookup.class;
                            v212[1] = String.class;
                            v212[2] = MethodType.class;
                            v219 = MethodType.methodType();
                            return false;
                            v210.findStatic();
                            return false;
                            v224 = new Class[3];
                            v227 = env;
                            NativeSupport.raw(a1, v224, 0, Object.class);
                            v224[1] = Long.TYPE;
                            v224[2] = Long.TYPE;
                            v235 = MethodType.methodType();
                            v237 = new Object[3];
                            v237[0] = v210;
                            v237[1] = "R";
                            v237[2] = v235;
                            v353 = InternalUtil.invokeMethodHandle();
                            v353 = InternalUtil.spreadOf();
                            v243 = NewGlobalRef(v353);
                            v353 = sub_46EF4360ED20(a1, 82538, v243);
                        }
                        v197 = new Object[3];
                        v197[0] = v65;
                        v203 = Long.valueOf();
                        v197[1] = v203;
                        v204 = Long.valueOf();
                        v197[2] = v204;
                        v208 = InternalUtil.invokeSpread();
                        // goto LABEL_242;
                        return false;
                    }
                    // label LABEL_249:
                    v295 = env;
                    // goto LABEL_250;
                    // label LABEL_248:
                    NativeSupport.raw(a1);
                    // goto LABEL_249;
                }
                v344 = NativeSupport.raw(a1, aBxes);
                v354 = v153.findStatic();
                // goto LABEL_128;
                v50 = env;
                if (Class.class == 0) {
                    // goto LABEL_155;
                }
                v170 = NativeSupport.raw(a1, 4, Class.class, 0, v344, v164, InternalUtil.class);
                v50 = env;
                if (Object.class == 0) {
                    // goto LABEL_155;
                }
                NativeSupport.raw(a1, v170, 0, Object.class);
                v173 = env;
                NativeSupport.raw(a1, v170, 1, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_128;
                }
                v177 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_285:
                    v65 = NativeSupport.raw(a1);
                    // goto LABEL_156;
                }
                v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v170[2] = v180;
                v170[3] = Long.TYPE;
                // label LABEL_128:
                // goto LABEL_156;
                v50 = env;
                if (Object.class == 0) {
                    // label LABEL_155:
                    v65 = NativeSupport.raw(a1);
                    // goto LABEL_156;
                }
                v186 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
                v186[0] = v153;
                v186[1] = "R";
                v186[2] = v184;
                if (InternalUtil.class == 0) {
                    // goto LABEL_128;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_128;
                }
                v353 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_128;
                }
                v353 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_128;
                }
                v192 = NewGlobalRef(v353);
                v353 = sub_46EF4360ED20(a1, 82537, v192);
            }
            v50 = env;
            v51 = NativeSupport.raw(a1, 4, Object.class, 0);
            v51[0] = v45;
            v51[1] = v45;
            v57 = Long.valueOf();
            v51[2] = v57;
            v58 = Long.valueOf();
            v51[3] = v58;
            v62 = InternalUtil.invokeSpread();
            v64 = env;
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.raw(a1);
                // goto LABEL_156;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                v177 = env;
                v337 = NativeSupport.raw(a1, lk.class, lk.U);
                v177 = env;
                NativeSupport.raw(a1, v62, v337);
                return false;
                // goto LABEL_285;
            }
            // goto LABEL_128;
            // goto LABEL_155;
        }
        if (v45 == 0) {
            return false;
        }
        if (arg0.length <= 0) {
            // goto LABEL_198;
        }
        v134 = env;
        if (bf.class == 0) {
            // goto LABEL_229;
        }
        if ((NativeSupport.raw(a1, arg0[0], bf.class)) == 0) {
            // label LABEL_198:
            v134 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_200;
            // goto LABEL_229;
        }
        if (((int)(NativeSupport.raw(82533, v353))) != 0) {
            // goto LABEL_114;
        }
        // label LABEL_200:
        v151 = NativeSupport.exceptionOccurred();
        // goto LABEL_230;
        v136 = env;
        if (Class.class == 0) {
            // goto LABEL_279;
        }
        v248 = NativeSupport.raw(a1, 3, Class.class, 0);
        v136 = env;
        // label LABEL_279:
        v151 = NativeSupport.raw(a1);
        // goto LABEL_230;
        NativeSupport.raw(a1, v224, 2, v251);
        if (methodType == 0) {
            // goto LABEL_200;
        }
        v254 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        if (GO.class == 0) {
            // goto LABEL_200;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_200;
        }
        v258 = env;
        v348 = NativeSupport.raw(a1, aBxes);
        v354 = v246.findStatic();
        // goto LABEL_200;
        v136 = env;
        if (Class.class == 0) {
            // goto LABEL_279;
        }
        v261 = NativeSupport.raw(a1, 4, Class.class, 0, v348, v254, MethodHandles.Lookup.class);
        v136 = env;
        if (Object.class == 0) {
            // goto LABEL_279;
        }
        NativeSupport.raw(a1, v261, 0, Object.class);
        v264 = env;
        NativeSupport.raw(a1, v261, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_200;
        }
        v134 = env;
        v269 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v261[2] = v269;
        v261[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_200;
        }
        v273 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        v136 = env;
        v275 = NativeSupport.raw(a1, 3, Object.class, 0, v261);
        v275[0] = v246;
        v275[1] = "\u00d5";
        v275[2] = v273;
        v353 = InternalUtil.invokeMethodHandle();
        v353 = InternalUtil.spreadOf();
        v281 = NewGlobalRef(v353);
        v353 = sub_46EF4360ED20(a1, 82533, v281);
        // label LABEL_114:
        v136 = env;
        v137 = NativeSupport.raw(a1, 4, Object.class, 0, v34);
        v137[0] = arg0[0];
        v137[1] = arg0[3];
        v143 = Long.valueOf();
        v137[2] = v143;
        v144 = Long.valueOf();
        v137[3] = v144;
        v148 = InternalUtil.invokeSpread();
        v150 = env;
        if (NativeSupport.hasException()) {
            v151 = NativeSupport.raw(a1);
            // goto LABEL_230;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            // goto LABEL_40;
        }
        // goto LABEL_200;
        // goto LABEL_279;
        // goto LABEL_200;
        // goto LABEL_279;
        // label LABEL_229:
        v151 = NativeSupport.raw(a1);
        // goto LABEL_230;
        v151 = NativeSupport.raw(a1);
        // label LABEL_230:
        v195 = env;
        if (Pl.class == 0) {
            // goto LABEL_248;
        }
        if ((NativeSupport.raw(a1, v151, Pl.class)) == 0) {
            // goto LABEL_249;
        }
        if (((int)(NativeSupport.raw(82535, v353))) == 0) {
            v300 = Object.lookup();
            return false;
            v302 = new Class[3];
            v302[0] = MethodHandles.Lookup.class;
            v302[1] = String.class;
            v302[2] = MethodType.class;
            v309 = MethodType.methodType();
            return false;
            v300.findStatic();
            return false;
            v314 = new Class[3];
            v317 = env;
            NativeSupport.raw(a1, v314, 0, Object.class);
            v314[1] = Long.TYPE;
            v314[2] = Long.TYPE;
            v325 = MethodType.methodType();
            v327 = new Object[3];
            v327[0] = v300;
            v327[1] = "R";
            v327[2] = v325;
            v353 = InternalUtil.invokeMethodHandle();
            v353 = InternalUtil.spreadOf();
            v333 = NewGlobalRef(v353);
            v353 = sub_46EF4360ED20(a1, 82535, v333);
        }
        v284 = new Object[3];
        v284[0] = v151;
        v290 = Long.valueOf();
        v284[1] = v290;
        v291 = Long.valueOf();
        v284[2] = v291;
        v208 = InternalUtil.invokeSpread();
        // label LABEL_242:
        if (v208 != 0) {
            v295 = env;
            // label LABEL_250:
            NativeSupport.raw(a1, v208);
            return false;
        }
        // goto LABEL_244;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3924a760  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3924a770  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3EA1;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (GO.c == 0) {
            // goto LABEL_206;
        }
        v158 = GO.c.get(v9);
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
        if (GO.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= GO.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(GO.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(GO.b, v40, 2);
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
        if (GO.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = GO.e.get(v158);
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
            if (((int)(NativeSupport.raw(82543, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 82543, v119);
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
            if (((int)(NativeSupport.raw(82545, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 82545, v125);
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
                        if (((int)(NativeSupport.raw(82548, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4F0047002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 82548, v155);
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
            if (GO.class == 0) {
                // goto LABEL_185;
            }
            if (GO.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (GO.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, GO.class, GO.e);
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
        if (GO.c == 0) {
            // goto LABEL_206;
        }
        v158 = GO.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3924ca80  ((IJIIJ)I)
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

    // native EA: 0x46ef3924cb80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = GO.a(v73);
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

    // native EA: 0x46ef3924d780  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (GO.class == 0) {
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
        if (((int)(NativeSupport.raw(82553, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 82553, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(82554, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 82554, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(82555, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 82555, v86);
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

    // native EA: 0x46ef3924e9f0  ((JJ)I)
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
        if (GO.class == 0) {
            // goto LABEL_138;
        }
        if (GO.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (GO.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= GO.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (GO.g[0] != 0) {
            // goto LABEL_7;
        }
        if (GO.class == 0) {
            // goto LABEL_138;
        }
        if (GO.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (GO.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= GO.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((GO.f[0] != 0) && ((GO.f[0] instanceof String) != 0)) {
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
                        v26 = GO.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (GO.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = GO.f[0].toCharArray();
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
                        if (GO.class == 0) {
                            break;
                        }
                        if (GO.g == 0) {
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
                        if (GO.g == 0) {
                            // goto LABEL_135;
                        }
                        GO.g[(int)v6] = v50;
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

    // native EA: 0x46ef3924f8b0  (()V)
    // lift confidence: low
    private static void a() {
            long v44;
            long v46;
            long v48;
            long v50;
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
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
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
            Object[] v485 = new Object[4];
            Object[] v488 = new Object[4];
            Object[] v491 = new Object[3];
            Object[] v493 = new Object[3];
            Object[] v495 = new Object[4];
            Object[] v497 = new Object[4];
            Object[] v499 = new Object[5];
            Object[] v502 = new Object[5];
            Object[] v505 = new Object[5];
            Object[] v508 = new Object[5];
            Object[] v511 = new Object[5];
            Object[] v514 = new Object[5];
            Object[] v517 = new Object[5];
            Object[] v520 = new Object[5];
            Object[] v522 = new Object[8];
            Object[] v525 = new Object[8];
            Object[] v538 = new Object[8];
            Object[] v541 = new Object[8];
            Object[] v544 = new Object[8];
            Object[] v547 = new Object[8];
            Object[] v550 = new Object[8];
            Object[] v553 = new Object[8];
            Object[] v556 = new Object[4];
            Object[] v557 = new Object[7];
            Object[] v559 = new Object[6];
            Object[] v560 = new Object[8];
            Object[] v562 = new Object[8];
            Object[] v564 = new Object[8];
            Object[] v566 = new Object[8];
            Object[] v568 = new Object[6];
            Object[] v569 = new Object[6];
            Object[] v570 = new Object[6];
            Object[] v571 = new Object[6];
            Object[] v572 = new Object[6];
            Object[] v573 = new Object[6];
            Object[] v574 = new Object[6];
            Object[] v575 = new Object[6];
            Object[] v576 = new Object[6];
            Object[] v577 = new Object[6];
            Object[] v578 = new Object[6];
            Object[] v579 = new Object[6];
            Object[] v580 = new Object[6];
            Object[] v581 = new Object[6];
            Object[] v582 = new Object[11];
            Object[] v584 = new Object[11];
            Object[] v586 = new Object[11];
            Object[] v588 = new Object[11];
            Object[] v590 = new Object[11];
            Object[] v592 = new Object[14];
            Object[] v594 = new Object[14];

        if (((int)(NativeSupport.raw(82559, v389))) != 0) {
            if (GO.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x2000500700009);
            v389 = v48.intern();
            v50 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(env, 82559, v50);
            if (GO.f != 0) {
                // label LABEL_7:
                GO.f[0] = v389;
                GO.f[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(82560, v388))) != 0) {
                    if (GO.g != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v388 = v52.intern();
                    v54 = NewGlobalRef(v388);
                    v388 = sub_46EF4360ED20(env, 82560, v54);
                    if (GO.g != 0) {
                        // label LABEL_17:
                        GO.g[1] = v388;
                        if (((int)(NativeSupport.raw(82561, v387))) != 0) {
                        } else {
                            __rdtsc();
                            v55 = NativeSupport.newString(&0x21005F00360074);
                            v387 = v55.intern();
                            v57 = NewGlobalRef(v387);
                            v387 = sub_46EF4360ED20(env, 82561, v57);
                        }
                        GO.f[2] = v387;
                        GO.f[3] = Long.TYPE;
                        if (((int)(NativeSupport.raw(82562, v386))) != 0) {
                            if (GO.g != 0) {
                                // goto LABEL_30;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v58 = NativeSupport.newString(stack);
                            v386 = v58.intern();
                            v60 = NewGlobalRef(v386);
                            v386 = sub_46EF4360ED20(env, 82562, v60);
                            if (GO.g != 0) {
                                // label LABEL_30:
                                GO.g[3] = v386;
                                if (((int)(NativeSupport.raw(82563, v385))) != 0) {
                                } else {
                                    __rdtsc();
                                    v61 = NativeSupport.newString(&0x14007100630059);
                                    v385 = v61.intern();
                                    v63 = NewGlobalRef(v385);
                                    v385 = sub_46EF4360ED20(env, 82563, v63);
                                }
                                GO.f[4] = v385;
                                if (((int)(NativeSupport.raw(82564, v384))) != 0) {
                                } else {
                                    __rdtsc();
                                    v64 = NativeSupport.newString(&0x72000200220064);
                                    v384 = v64.intern();
                                    v66 = NewGlobalRef(v384);
                                    v384 = sub_46EF4360ED20(env, 82564, v66);
                                }
                                GO.f[5] = v384;
                                if (((int)(NativeSupport.raw(82565, v383))) != 0) {
                                } else {
                                    __rdtsc();
                                    v67 = NativeSupport.newString(&0x72004B007A0074);
                                    v383 = v67.intern();
                                    v69 = NewGlobalRef(v383);
                                    v383 = sub_46EF4360ED20(env, 82565, v69);
                                }
                                GO.f[6] = v383;
                                if (((int)(NativeSupport.raw(82566, v382))) != 0) {
                                } else {
                                    __rdtsc();
                                    v70 = NativeSupport.newString(&0x7E001700550030);
                                    v382 = v70.intern();
                                    v72 = NewGlobalRef(v382);
                                    v382 = sub_46EF4360ED20(env, 82566, v72);
                                }
                                GO.f[7] = v382;
                                GO.f[8] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(82567, v381))) != 0) {
                                    if (GO.g != 0) {
                                        // label LABEL_52:
                                        GO.g[8] = v381;
                                        if (((int)(NativeSupport.raw(82568, v380))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x500043000A005A);
                                            v380 = v76.intern();
                                            v78 = NewGlobalRef(v380);
                                            v380 = sub_46EF4360ED20(env, 82568, v78);
                                        }
                                        GO.f[9] = v380;
                                        GO.f[10] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(82569, v379))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v44 = NativeSupport.newString(stack);
                                            v379 = v44.intern();
                                            v46 = NewGlobalRef(v379);
                                            v379 = sub_46EF4360ED20(env, 82569, v46);
                                        }
                                        if (GO.g != 0) {
                                            GO.g[10] = v379;
                                            if (((int)(NativeSupport.raw(82570, v378))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v79 = NativeSupport.newString(&0x9003A003A005F);
                                                v378 = v79.intern();
                                                v81 = NewGlobalRef(v378);
                                                v378 = sub_46EF4360ED20(env, 82570, v81);
                                            }
                                            GO.f[11] = v378;
                                            if (((int)(NativeSupport.raw(82571, v377))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x7300550029004E);
                                                v377 = v83.intern();
                                                v85 = NewGlobalRef(v377);
                                                v377 = sub_46EF4360ED20(env, 82571, v85);
                                            }
                                            GO.f[12] = v377;
                                            if (((int)(NativeSupport.raw(82572, v376))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v87 = NativeSupport.newString(stack);
                                                v376 = v87.intern();
                                                v89 = NewGlobalRef(v376);
                                                v376 = sub_46EF4360ED20(env, 82572, v89);
                                            }
                                            GO.f[13] = v376;
                                            if (((int)(NativeSupport.raw(82573, v375))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x50007A00140014);
                                                v375 = v91.intern();
                                                v93 = NewGlobalRef(v375);
                                                v375 = sub_46EF4360ED20(env, 82573, v93);
                                            }
                                            GO.f[14] = v375;
                                            if (((int)(NativeSupport.raw(82574, v374))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x4A00360013004F);
                                                v374 = v95.intern();
                                                v97 = NewGlobalRef(v374);
                                                v374 = sub_46EF4360ED20(env, 82574, v97);
                                            }
                                            GO.f[15] = v374;
                                            if (((int)(NativeSupport.raw(82575, v373))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x23003000600035);
                                                v373 = v99.intern();
                                                v101 = NewGlobalRef(v373);
                                                v373 = sub_46EF4360ED20(env, 82575, v101);
                                            }
                                            GO.f[16] = v373;
                                            if (((int)(NativeSupport.raw(82576, v372))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0xE0057002D0056);
                                                v372 = v103.intern();
                                                v105 = NewGlobalRef(v372);
                                                v372 = sub_46EF4360ED20(env, 82576, v105);
                                            }
                                            GO.f[17] = v372;
                                            if (((int)(NativeSupport.raw(82577, v371))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&0x36001B00770029);
                                                v371 = v107.intern();
                                                v109 = NewGlobalRef(v371);
                                                v371 = sub_46EF4360ED20(env, 82577, v109);
                                            }
                                            GO.f[18] = v371;
                                            if (((int)(NativeSupport.raw(82578, v370))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&0x62004700790016);
                                                v370 = v111.intern();
                                                v113 = NewGlobalRef(v370);
                                                v370 = sub_46EF4360ED20(env, 82578, v113);
                                            }
                                            GO.f[19] = v370;
                                            if (((int)(NativeSupport.raw(82579, v369))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v115 = NativeSupport.newString(&0x530040000B0067);
                                                v369 = v115.intern();
                                                v117 = NewGlobalRef(v369);
                                                v369 = sub_46EF4360ED20(env, 82579, v117);
                                            }
                                            GO.f[20] = v369;
                                            if (((int)(NativeSupport.raw(82580, v368))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v368 = v119.intern();
                                                v121 = NewGlobalRef(v368);
                                                v368 = sub_46EF4360ED20(env, 82580, v121);
                                            }
                                            GO.f[21] = v368;
                                            if (((int)(NativeSupport.raw(82581, v367))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v123 = NativeSupport.newString(&0x63000D004E0021);
                                                v367 = v123.intern();
                                                v125 = NewGlobalRef(v367);
                                                v367 = sub_46EF4360ED20(env, 82581, v125);
                                            }
                                            GO.f[22] = v367;
                                            if (((int)(NativeSupport.raw(82582, v366))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v127 = NativeSupport.newString(&0x58005A00750045);
                                                v366 = v127.intern();
                                                v129 = NewGlobalRef(v366);
                                                v366 = sub_46EF4360ED20(env, 82582, v129);
                                            }
                                            GO.f[23] = v366;
                                            if (((int)(NativeSupport.raw(82583, v365))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v131 = NativeSupport.newString(&0x69007200670004);
                                                v365 = v131.intern();
                                                v133 = NewGlobalRef(v365);
                                                v365 = sub_46EF4360ED20(env, 82583, v133);
                                            }
                                            GO.f[24] = v365;
                                            if (((int)(NativeSupport.raw(82584, v364))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v135 = NativeSupport.newString(&0x4F0015002D0042);
                                                v364 = v135.intern();
                                                v137 = NewGlobalRef(v364);
                                                v364 = sub_46EF4360ED20(env, 82584, v137);
                                            }
                                            GO.f[25] = v364;
                                            if (((int)(NativeSupport.raw(82585, v363))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v363 = v139.intern();
                                                v141 = NewGlobalRef(v363);
                                                v363 = sub_46EF4360ED20(env, 82585, v141);
                                            }
                                            GO.f[26] = v363;
                                            if (((int)(NativeSupport.raw(82587, v362))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v143 = NativeSupport.newString(stack);
                                                v362 = v143.intern();
                                                v145 = NewGlobalRef(v362);
                                                v362 = sub_46EF4360ED20(env, 82587, v145);
                                            }
                                            GO.f[27] = v362;
                                            if (((int)(NativeSupport.raw(82588, v361))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v361 = v147.intern();
                                                v149 = NewGlobalRef(v361);
                                                v361 = sub_46EF4360ED20(env, 82588, v149);
                                            }
                                            GO.f[28] = v361;
                                            if (((int)(NativeSupport.raw(82590, v360))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(stack);
                                                v360 = v151.intern();
                                                v153 = NewGlobalRef(v360);
                                                v360 = sub_46EF4360ED20(env, 82590, v153);
                                            }
                                            GO.f[29] = v360;
                                            if (((int)(NativeSupport.raw(82591, v359))) != 0) {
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
                                                v155 = NativeSupport.newString(stack);
                                                v359 = v155.intern();
                                                v157 = NewGlobalRef(v359);
                                                v359 = sub_46EF4360ED20(env, 82591, v157);
                                            }
                                            GO.f[30] = v359;
                                            if (((int)(NativeSupport.raw(82592, v358))) != 0) {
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
                                                v159 = NativeSupport.newString(stack);
                                                v358 = v159.intern();
                                                v161 = NewGlobalRef(v358);
                                                v358 = sub_46EF4360ED20(env, 82592, v161);
                                            }
                                            GO.f[31] = v358;
                                            if (((int)(NativeSupport.raw(82593, v357))) != 0) {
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
                                                v163 = NativeSupport.newString(stack);
                                                v357 = v163.intern();
                                                v165 = NewGlobalRef(v357);
                                                v357 = sub_46EF4360ED20(env, 82593, v165);
                                            }
                                            GO.f[32] = v357;
                                            if (((int)(NativeSupport.raw(82594, v356))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v167 = NativeSupport.newString(stack);
                                                v356 = v167.intern();
                                                v169 = NewGlobalRef(v356);
                                                v356 = sub_46EF4360ED20(env, 82594, v169);
                                            }
                                            GO.f[33] = v356;
                                            if (((int)(NativeSupport.raw(82595, v355))) != 0) {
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
                                                v171 = NativeSupport.newString(stack);
                                                v355 = v171.intern();
                                                v173 = NewGlobalRef(v355);
                                                v355 = sub_46EF4360ED20(env, 82595, v173);
                                            }
                                            GO.f[34] = v355;
                                            if (((int)(NativeSupport.raw(82596, v354))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v175 = NativeSupport.newString(stack);
                                                v354 = v175.intern();
                                                v177 = NewGlobalRef(v354);
                                                v354 = sub_46EF4360ED20(env, 82596, v177);
                                            }
                                            GO.f[35] = v354;
                                            if (((int)(NativeSupport.raw(82597, v353))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v353 = v179.intern();
                                                v181 = NewGlobalRef(v353);
                                                v353 = sub_46EF4360ED20(env, 82597, v181);
                                            }
                                            GO.f[36] = v353;
                                            if (((int)(NativeSupport.raw(82598, v352))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                v352 = v183.intern();
                                                v185 = NewGlobalRef(v352);
                                                v352 = sub_46EF4360ED20(env, 82598, v185);
                                            }
                                            GO.f[37] = v352;
                                            if (((int)(NativeSupport.raw(82599, v351))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(stack);
                                                v351 = v187.intern();
                                                v189 = NewGlobalRef(v351);
                                                v351 = sub_46EF4360ED20(env, 82599, v189);
                                            }
                                            GO.f[38] = v351;
                                            if (((int)(NativeSupport.raw(82600, v350))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v191 = NativeSupport.newString(stack);
                                                v350 = v191.intern();
                                                v193 = NewGlobalRef(v350);
                                                v350 = sub_46EF4360ED20(env, 82600, v193);
                                            }
                                            GO.f[39] = v350;
                                            if (((int)(NativeSupport.raw(82601, v349))) != 0) {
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
                                                v195 = NativeSupport.newString(stack);
                                                v349 = v195.intern();
                                                v197 = NewGlobalRef(v349);
                                                v349 = sub_46EF4360ED20(env, 82601, v197);
                                            }
                                            GO.f[40] = v349;
                                            if (((int)(NativeSupport.raw(82603, v348))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v199 = NativeSupport.newString(stack);
                                                v348 = v199.intern();
                                                v201 = NewGlobalRef(v348);
                                                v348 = sub_46EF4360ED20(env, 82603, v201);
                                            }
                                            GO.f[41] = v348;
                                            if (((int)(NativeSupport.raw(82605, v347))) != 0) {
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
                                                v203 = NativeSupport.newString(stack);
                                                v347 = v203.intern();
                                                v205 = NewGlobalRef(v347);
                                                v347 = sub_46EF4360ED20(env, 82605, v205);
                                            }
                                            GO.f[42] = v347;
                                            if (((int)(NativeSupport.raw(82607, v346))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v207 = NativeSupport.newString(stack);
                                                v346 = v207.intern();
                                                v209 = NewGlobalRef(v346);
                                                v346 = sub_46EF4360ED20(env, 82607, v209);
                                            }
                                            GO.f[43] = v346;
                                            if (((int)(NativeSupport.raw(82608, v345))) != 0) {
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
                                                v211 = NativeSupport.newString(stack);
                                                v345 = v211.intern();
                                                v213 = NewGlobalRef(v345);
                                                v345 = sub_46EF4360ED20(env, 82608, v213);
                                            }
                                            GO.f[44] = v345;
                                            if (((int)(NativeSupport.raw(82610, v344))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v215 = NativeSupport.newString(stack);
                                                v344 = v215.intern();
                                                v217 = NewGlobalRef(v344);
                                                v344 = sub_46EF4360ED20(env, 82610, v217);
                                            }
                                            GO.f[45] = v344;
                                            if (((int)(NativeSupport.raw(82611, v343))) != 0) {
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
                                                v219 = NativeSupport.newString(stack);
                                                v343 = v219.intern();
                                                v221 = NewGlobalRef(v343);
                                                v343 = sub_46EF4360ED20(env, 82611, v221);
                                            }
                                            GO.f[46] = v343;
                                            if (((int)(NativeSupport.raw(82612, v342))) != 0) {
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
                                                v223 = NativeSupport.newString(stack);
                                                v342 = v223.intern();
                                                v225 = NewGlobalRef(v342);
                                                v342 = sub_46EF4360ED20(env, 82612, v225);
                                            }
                                            GO.f[47] = v342;
                                            if (((int)(NativeSupport.raw(82613, v341))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v227 = NativeSupport.newString(stack);
                                                v341 = v227.intern();
                                                v229 = NewGlobalRef(v341);
                                                v341 = sub_46EF4360ED20(env, 82613, v229);
                                            }
                                            GO.f[48] = v341;
                                            if (((int)(NativeSupport.raw(82614, v340))) != 0) {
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
                                                v231 = NativeSupport.newString(stack);
                                                v340 = v231.intern();
                                                v233 = NewGlobalRef(v340);
                                                v340 = sub_46EF4360ED20(env, 82614, v233);
                                            }
                                            GO.f[49] = v340;
                                            if (((int)(NativeSupport.raw(82615, v339))) != 0) {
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
                                                v235 = NativeSupport.newString(stack);
                                                v339 = v235.intern();
                                                v237 = NewGlobalRef(v339);
                                                v339 = sub_46EF4360ED20(env, 82615, v237);
                                            }
                                            GO.f[50] = v339;
                                            if (((int)(NativeSupport.raw(82616, v338))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v239 = NativeSupport.newString(stack);
                                                v338 = v239.intern();
                                                v241 = NewGlobalRef(v338);
                                                v338 = sub_46EF4360ED20(env, 82616, v241);
                                            }
                                            GO.f[51] = v338;
                                            if (((int)(NativeSupport.raw(82617, v337))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v243 = NativeSupport.newString(stack);
                                                v337 = v243.intern();
                                                v245 = NewGlobalRef(v337);
                                                v337 = sub_46EF4360ED20(env, 82617, v245);
                                            }
                                            GO.f[52] = v337;
                                            if (((int)(NativeSupport.raw(82618, v336))) != 0) {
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
                                                v247 = NativeSupport.newString(stack);
                                                v336 = v247.intern();
                                                v249 = NewGlobalRef(v336);
                                                v336 = sub_46EF4360ED20(env, 82618, v249);
                                            }
                                            GO.f[53] = v336;
                                            if (((int)(NativeSupport.raw(82619, v335))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v251 = NativeSupport.newString(stack);
                                                v335 = v251.intern();
                                                v253 = NewGlobalRef(v335);
                                                v335 = sub_46EF4360ED20(env, 82619, v253);
                                            }
                                            GO.f[54] = v335;
                                            if (((int)(NativeSupport.raw(82620, v334))) != 0) {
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
                                                v255 = NativeSupport.newString(stack);
                                                v334 = v255.intern();
                                                v257 = NewGlobalRef(v334);
                                                v334 = sub_46EF4360ED20(env, 82620, v257);
                                            }
                                            GO.f[55] = v334;
                                            if (((int)(NativeSupport.raw(82621, v333))) != 0) {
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
                                                v259 = NativeSupport.newString(stack);
                                                v333 = v259.intern();
                                                v261 = NewGlobalRef(v333);
                                                v333 = sub_46EF4360ED20(env, 82621, v261);
                                            }
                                            GO.f[56] = v333;
                                            if (((int)(NativeSupport.raw(82622, v332))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v263 = NativeSupport.newString(stack);
                                                v332 = v263.intern();
                                                v265 = NewGlobalRef(v332);
                                                v332 = sub_46EF4360ED20(env, 82622, v265);
                                            }
                                            GO.f[57] = v332;
                                            if (((int)(NativeSupport.raw(82623, v331))) != 0) {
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
                                                v267 = NativeSupport.newString(stack);
                                                v331 = v267.intern();
                                                v269 = NewGlobalRef(v331);
                                                v331 = sub_46EF4360ED20(env, 82623, v269);
                                            }
                                            GO.f[58] = v331;
                                            if (((int)(NativeSupport.raw(82624, v330))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v271 = NativeSupport.newString(stack);
                                                v330 = v271.intern();
                                                v273 = NewGlobalRef(v330);
                                                v330 = sub_46EF4360ED20(env, 82624, v273);
                                            }
                                            GO.f[59] = v330;
                                            if (((int)(NativeSupport.raw(82625, v329))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v275 = NativeSupport.newString(stack);
                                                v329 = v275.intern();
                                                v277 = NewGlobalRef(v329);
                                                v329 = sub_46EF4360ED20(env, 82625, v277);
                                            }
                                            GO.f[60] = v329;
                                            if (((int)(NativeSupport.raw(82626, v328))) != 0) {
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
                                                v279 = NativeSupport.newString(&0x1B0057007A006C);
                                                v328 = v279.intern();
                                                v281 = NewGlobalRef(v328);
                                                v328 = sub_46EF4360ED20(env, 82626, v281);
                                            }
                                            GO.f[61] = v328;
                                            if (((int)(NativeSupport.raw(82627, v327))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v283 = NativeSupport.newString(stack);
                                                v327 = v283.intern();
                                                v285 = NewGlobalRef(v327);
                                                v327 = sub_46EF4360ED20(env, 82627, v285);
                                            }
                                            GO.f[62] = v327;
                                            if (((int)(NativeSupport.raw(82628, v326))) != 0) {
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
                                                v287 = NativeSupport.newString(stack);
                                                v326 = v287.intern();
                                                v289 = NewGlobalRef(v326);
                                                v326 = sub_46EF4360ED20(env, 82628, v289);
                                            }
                                            GO.f[63] = v326;
                                            if (((int)(NativeSupport.raw(82629, v325))) != 0) {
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
                                                v291 = NativeSupport.newString(stack);
                                                v325 = v291.intern();
                                                v293 = NewGlobalRef(v325);
                                                v325 = sub_46EF4360ED20(env, 82629, v293);
                                            }
                                            GO.f[64] = v325;
                                            if (((int)(NativeSupport.raw(82630, v324))) != 0) {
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
                                                v295 = NativeSupport.newString(stack);
                                                v324 = v295.intern();
                                                v297 = NewGlobalRef(v324);
                                                v324 = sub_46EF4360ED20(env, 82630, v297);
                                            }
                                            GO.f[65] = v324;
                                            if (((int)(NativeSupport.raw(82631, v323))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v299 = NativeSupport.newString(stack);
                                                v323 = v299.intern();
                                                v301 = NewGlobalRef(v323);
                                                v323 = sub_46EF4360ED20(env, 82631, v301);
                                            }
                                            GO.f[66] = v323;
                                            if (((int)(NativeSupport.raw(82632, v322))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v303 = NativeSupport.newString(stack);
                                                v322 = v303.intern();
                                                v305 = NewGlobalRef(v322);
                                                v322 = sub_46EF4360ED20(env, 82632, v305);
                                            }
                                            GO.f[67] = v322;
                                            if (((int)(NativeSupport.raw(82633, v321))) != 0) {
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
                                                v307 = NativeSupport.newString(stack);
                                                v321 = v307.intern();
                                                v309 = NewGlobalRef(v321);
                                                v321 = sub_46EF4360ED20(env, 82633, v309);
                                            }
                                            GO.f[68] = v321;
                                            if (((int)(NativeSupport.raw(82634, v320))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v311 = NativeSupport.newString(stack);
                                                v320 = v311.intern();
                                                v313 = NewGlobalRef(v320);
                                                v320 = sub_46EF4360ED20(env, 82634, v313);
                                            }
                                            GO.f[69] = v320;
                                            if (((int)(NativeSupport.raw(82635, v319))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v315 = NativeSupport.newString(stack);
                                                v319 = v315.intern();
                                                v317 = NewGlobalRef(v319);
                                                v319 = sub_46EF4360ED20(env, 82635, v317);
                                            }
                                            GO.f[70] = v319;
                                            return;
                                        }
                                        // label LABEL_121:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v381 = v73.intern();
                                    v75 = NewGlobalRef(v381);
                                    v381 = sub_46EF4360ED20(env, 82567, v75);
                                    if (GO.g != 0) {
                                        // goto LABEL_52;
                                    }
                                }
                                // goto LABEL_121;
                            }
                        }
                        // goto LABEL_121;
                    }
                }
                // goto LABEL_121;
            }
        }
        // goto LABEL_121;
    }

    // native EA: 0x46ef39257280  ((JJ)Ljava/lang/Class;)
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

        v53 = GO.a(arg0);
        v54 = v53;
        if (GO.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= GO.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((GO.f[0] == 0) || (v15 = GO.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((GO.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (GO.class == 0) {
            // goto LABEL_41;
        }
        if (GO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (GO.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, GO.class, GO.g);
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
        if (GO.class == 0) {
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
        if (GO.class == 0) {
            // goto LABEL_41;
        }
        if (GO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, GO.class, GO.f);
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

    // native EA: 0x46ef39257a60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39257ee0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (GO.class == 0) {
            // goto LABEL_4;
        }
        if (GO.a == 0) {
            // goto LABEL_4;
        }
        v30 = GO.a(arg0);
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
                if (GO.class == 0) {
                    // goto LABEL_4;
                }
                if (GO.b == 0) {
                    // goto LABEL_4;
                }
                v30 = GO.b(v30);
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

    // native EA: 0x46ef392582c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (GO.class == 0) {
            // goto LABEL_4;
        }
        if (GO.a == 0) {
            // goto LABEL_4;
        }
        v150 = GO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GO.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (GO.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= GO.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (GO.f[0] != 0) {
            v16 = GO.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (GO.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (GO.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < GO.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (GO.g[0] != 0) {
                        v150 = GO.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (GO.g[0] != 0) {
                            v150 = GO.g[0].substring(v151);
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
                            if (GO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (GO.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = GO.b(v150);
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
                            if (GO.g[0] != 0) {
                                v150 = GO.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (GO.g[0] != 0) {
                                    v150 = GO.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (GO.g[0] != 0) {
                                        v150 = GO.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = GO.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (GO.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = GO.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (GO.f == 0) {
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
                                                if (GO.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                GO.f[(int)v151] = v124;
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
                                                        if (GO.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (GO.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = GO.b(v150);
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
                                            if (GO.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = GO.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(82586, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 82586, v94);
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
                                                if (((int)(NativeSupport.raw(82589, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 82589, v148);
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
                                            if (GO.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = GO.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = GO.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (GO.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (GO.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = GO.b(&0x6EB37ECDF7371);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = GO.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (GO.class == 0) {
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
        v108 = GO.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (GO.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = GO.f[0].getKey();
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

    // native EA: 0x46ef3925a2a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3925aa20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (GO.class == 0) {
            // goto LABEL_4;
        }
        if (GO.a == 0) {
            // goto LABEL_4;
        }
        v37 = GO.a(arg0);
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
                if (GO.class == 0) {
                    // goto LABEL_4;
                }
                if (GO.b == 0) {
                    // goto LABEL_4;
                }
                v37 = GO.b(v37);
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

    // native EA: 0x46ef3925ae80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (GO.class == 0) {
            // goto LABEL_4;
        }
        if (GO.a == 0) {
            // goto LABEL_4;
        }
        v315 = GO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GO.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (GO.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= GO.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((GO.f[0] == 0) || (v16 = GO.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = GO.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (GO.f[0] != 0) {
                v315 = GO.f[0].getKey();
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
        if (GO.class == 0) {
            // goto LABEL_4;
        }
        if (GO.b == 0) {
            // goto LABEL_4;
        }
        v315 = GO.b(v315);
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
                if (GO.class == 0) {
                    // goto LABEL_4;
                }
                if (GO.b == 0) {
                    // goto LABEL_4;
                }
                v315 = GO.b(v315);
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
        if (GO.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (GO.a == 0) {
                // goto LABEL_4;
            }
            v315 = GO.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(82602, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 82602, v105);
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
                v315 = GO.b(&0x6EB37ECDF7371);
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
                            if (GO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (GO.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = GO.b(v315);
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
                        if (GO.f == 0) {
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
                        if (GO.f == 0) {
                            // goto LABEL_289;
                        }
                        GO.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(82604, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 82604, v172);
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
                        if (((int)(NativeSupport.raw(82606, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 82606, v197);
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
                        if (GO.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = GO.f[0].getName();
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
                        if (GO.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = GO.f[0].getName();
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
                                if (((int)(NativeSupport.raw(82609, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 82609, v223);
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
                        if (GO.class == 0) {
                            // goto LABEL_4;
                        }
                        if (GO.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = GO.b(&0x6EB37ECDF7371);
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
            if (GO.class == 0) {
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

    // native EA: 0x46ef3925e3a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 225)) > 0x1B) || (, !(_bittest(&142606337, (int)(v139 + 31))))) {
            if (((int)v139) != 81) {
                if (GO.class == 0) {
                    // goto LABEL_19;
                }
                if (GO.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (GO.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, GO.class, GO.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (GO.f == 0) {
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
                v139 = NativeSupport.raw(a1, GO.class, GO.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (GO.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, GO.class, GO.a, arg4);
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
                                    if (v139 == 82) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 213) {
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
        if (GO.class == 0) {
            // goto LABEL_19;
        }
        if (GO.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, GO.class, GO.c, arg4);
        v20 = env;
        if (GO.f == 0) {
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
        v139 = NativeSupport.raw(a1, GO.class, GO.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (GO.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, GO.class, GO.a, arg4);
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
                            case 81:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 252:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 248:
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
        if (((int)(NativeSupport.raw(82636, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 82636, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(82637, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 82637, v111);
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
        if (((int)(NativeSupport.raw(82638, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 82638, v114);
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

    // native EA: 0x46ef392601b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = GO.a(arg0);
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

    // native EA: 0x46ef39260830  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (GO.class == 0) {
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
        if (GO.class == 0) {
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
        if (((int)(NativeSupport.raw(82639, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 82639, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(82640, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 82640, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(82641, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 82641, v79);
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
            super.<init>(v86, GO.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef392619e0  (()V)
    // lift confidence: low
    private static void _a0e2a803e28e4eb16b5343a75f0758ed() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            int v76;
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
            int v108;
            int v110;
            long v112;
            int v113;
            long v115;
            int v116;
            long v118;
            int v119;
            long v121;
            int v122;
            int v124;
            int v128;
            long v129;
            int v130;
            long v131;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            int v152;
            int v154;
            long v163;
            long v169;
            long v171;
            long v178;
            long v187;
            long v194;
            long v196;
            long v197;
            long v202;
            long v204;
            long v208;
            long v212;
            long v216;
            long v222;
            long v224;
            long v231;
            long v240;
            long v247;
            long v249;
            long v250;
            long v255;
            long v257;
            long v261;
            long v265;
            long v269;
            long v278;
            long v279;
            long v280;
            long v281;
            long v294;
            long v299;
            long v300;
            long v301;
            long v302;
            int v325;
            Object[] v326 = new Object[2];
            Object[] v328 = new Object[4];
            Object[] v330 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v278 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v278 == 0) {
            // goto LABEL_274;
        }
        v278 = v278.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.hl == 0) {
            // goto LABEL_4;
        }
        v278 = odd.hl(v278);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GO.class == 0) {
            // goto LABEL_4;
        }
        if (GO.a == 0) {
            // goto LABEL_4;
        }
        GO.a = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v278 = 71;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v278 = new Object[(int)v278];
        if (v278 == 0) {
            // goto LABEL_4;
        }
        if (GO.f == 0) {
            // goto LABEL_4;
        }
        GO.f = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v278 = 71;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v278 = new String[(int)v278];
        if (v278 == 0) {
            // goto LABEL_4;
        }
        if (GO.g == 0) {
            // goto LABEL_4;
        }
        GO.g = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GO.a == 0) {
            // goto LABEL_4;
        }
        GO.a();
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
        v280.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_274;
        }
        super.<init>(v280);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GO.class == 0) {
            // goto LABEL_4;
        }
        if (GO.e == 0) {
            // goto LABEL_4;
        }
        GO.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GO.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = GO.a ^ 0x11BE70A69356;
        if (((int)(NativeSupport.raw(82642, v302))) != 0) {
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
            v302 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v302);
            v30 = sub_46EF4360ED20(env, 82642, v49);
        }
        v278 = Cipher.getInstance(v30);
        v279 = (int)(((int)(v278 >>> 32)) >>> 32);
        v279 = 2;
        if (((int)(NativeSupport.raw(82643, v301))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v301 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v301);
            v35 = sub_46EF4360ED20(env, 82643, v52);
        }
        v280.m256i_i64[0] = v35;
        v280.m256i_i64[0] = SecretKeyFactory.getInstance(v280);
        v280.m256i_i32[2] = 8;
        v39 = new byte[8];
        v280.m256i_i64[1] = v39;
        if (v39 != 0) {
            v280.m256i_i64[2] = v39;
            v280.m256i_i32[6] = 0;
            v281 = (int)(SHIBYTE(GO.a));
            if ((v280.m256i_i32[6] >= v39.length) || (v280.m256i_i32[6] < 0)) {
                // label LABEL_174:
                // goto LABEL_275;
            }
            NativeSupport.setByteArrayRegion(v39, v280.m256i_u32[6], 1, v281);
            while (1) {
                v280.m256i_i64[2] = v280.m256i_i64[1];
                v280.m256i_i32[6] = 1;
                v281 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v280.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v280.m256i_i64[1].length;
                if ((v280.m256i_i32[6] >= v57) || (v280.m256i_i32[6] < 0)) {
                    // goto LABEL_174;
                }
                NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                if (0 >= 0xFF) {
                    v325 = *v280.m256i_i8;
                    *v280.m256i_i8 = v325;
                } else {
                    v54 = 0 + 1;
                }
                v280.m256i_i32[4] = ++v44;
                v280.m256i_i32[6] = 8;
                if (8 == 64) {
                    v280.m256i_i64[2] = new DESKeySpec();
                    if (v280.m256i_i64[2] != 0) {
                        *(v280.m256i_u64[2]) = *(v280.m256i_u64[1]);
                        v280.m256i_i64[1] = v280.m256i_i64[3];
                        v280.m256i_i64[2] = v280.m256i_i64[3];
                        v280.m256i_i64[3] = v280.m256i_i64[2];
                        if (v280.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v280.m256i_u64[3]);
                        if (v280.m256i_i64[0] == 0) {
                            break;
                        }
                        v280.m256i_i64[0] = v280.m256i_i64[0].generateSecret(v280.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v280.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v280.m256i_i64[2] = v64;
                            v280.m256i_i32[6] = 8;
                            v280.m256i_i64[3] = new byte[8];
                            if (v280.m256i_i64[3] != 0) {
                                if (v280.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v280.m256i_u64[3]);
                                if (v278 == 0) {
                                    break;
                                }
                                v278.init(v279);
                                v278 = 3;
                                v69 = new long[3];
                                if (v69 != 0) {
                                    v278 = 0;
                                    if (((int)(NativeSupport.raw(82644, v300))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v72 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v300 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v300);
                                        v71 = sub_46EF4360ED20(env, 82644, v74);
                                    }
                                    v278 = sub_46EF4360F510(env, v71);
                                    v279 = 0;
                                    v280.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_274;
                                        }
                                        v278 = v71.substring(v279);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(82645, v299))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v82 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v299 = v82.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v84 = NewGlobalRef(v299);
                                            v81 = sub_46EF4360ED20(env, 82645, v84);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v278 == 0) {
                                            // goto LABEL_274;
                                        }
                                        v278 = v278.getBytes(v81);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v279 = 0;
                                        v280.m256i_i64[0] = v278;
                                        v280.m256i_i32[2] = 0;
                                        if (v278 == 0) {
                                            // goto LABEL_274;
                                        }
                                        if (v280.m256i_i32[2] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[2] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v88 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[0] = *(v88 + v280.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v278, v88, 2);
                                        v280.m256i_i64[0] = ((long)v280.m256i_u32[0]) << 56;
                                        v280.m256i_i64[1] = v278;
                                        v280.m256i_i32[4] = 1;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v90 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v90, 2);
                                        v280.m256i_i64[2] = 2;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 48;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v92 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v92, 2);
                                        v280.m256i_i64[2] = 3;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 40;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v94 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v94, 2);
                                        v280.m256i_i64[2] = 4;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 32;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v96 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v96, 2);
                                        v280.m256i_i64[2] = 5;
                                        v280.m256i_i64[0] = (int)(v280.m256i_i32[2] << 24);
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v98 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v98, 2);
                                        v280.m256i_i64[2] = 6;
                                        v280.m256i_i64[0] = v280.m256i_u8[8] << 16;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v100 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v100, 2);
                                        v280.m256i_i64[2] = 7;
                                        v280.m256i_i64[0] = (int)(v280.m256i_i16[4] << 8);
                                        v280.m256i_i64[1] = v278;
                                        if ((v280.m256i_i32[4] >= v278.length) || (v280.m256i_i32[4] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v102 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v102, 2);
                                        v280.m256i_i64[0] = v280.m256i_u8[8];
                                        v280.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v280.m256i_u64[1]) = *v280.m256i_i8;
                                        v280.m256i_i64[0] = v280.m256i_i64[2];
                                        v280.m256i_i32[2] = 8;
                                        v104 = new byte[8];
                                        v280.m256i_i64[1] = v104;
                                        if (v104 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v280.m256i_i64[2] = v104;
                                        v280.m256i_i32[6] = 0;
                                        v281 = (int)(SHIBYTE(v280.m256i_u64[1]));
                                        if (v280.m256i_i32[6] >= v104.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v104, v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 1;
                                        v281 = (int)(SBYTE6(v280.m256i_u64[1]));
                                        v108 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v108) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 2;
                                        v281 = (int)(SBYTE5(v280.m256i_u64[1]));
                                        v110 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v110) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 3;
                                        v112 = (int)(v280.m256i_u64[1] >>> 32);
                                        v112 = SBYTE4(v280.m256i_u64[1]);
                                        v113 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v113) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v112);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 4;
                                        v115 = v280.m256i_u64[1] >> 24;
                                        v115 = SBYTE3(v280.m256i_u64[1]);
                                        v116 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v116) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v115);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 5;
                                        v118 = v280.m256i_u64[1] >> 16;
                                        v118 = SBYTE2(v280.m256i_u64[1]);
                                        v119 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v119) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v118);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 6;
                                        v121 = v280.m256i_u64[1] >> 8;
                                        v121 = SBYTE1(v280.m256i_u64[1]);
                                        v122 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v122) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v121);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 7;
                                        v281 = (int)(((int)(v280.m256i_u64[1] >>> 32)) >>> 32);
                                        v281 = (byte)v280.m256i_u64[1];
                                        v124 = v280.m256i_i64[1].length;
                                        if ((v280.m256i_i32[6] >= v124) || (v280.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[1] = v278;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v280.m256i_i64[1] == 0) {
                                            // goto LABEL_274;
                                        }
                                        v280.m256i_i64[1] = v280.m256i_i64[1].doFinal(v280.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v280.m256i_i32[4] = 0;
                                        if (v280.m256i_i64[1] == 0) {
                                            // goto LABEL_274;
                                        }
                                        v128 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[4] >= v128) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v129 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[2] = *(v129 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v129, 2);
                                        v280.m256i_i64[1] = ((long)v280.m256i_u32[2]) << 56;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 1;
                                        v130 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v130) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v131 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v131, 2);
                                        v280.m256i_i64[3] = 2;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 48;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v132 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v132) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v133 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v133, 2);
                                        v280.m256i_i64[3] = 3;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 40;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v134 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v134) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v135 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v135, 2);
                                        v280.m256i_i64[3] = 4;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 32;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v136 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v136) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v137 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v137, 2);
                                        v280.m256i_i64[3] = 5;
                                        v280.m256i_i64[1] = (int)(v280.m256i_i32[4] << 24);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v138 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v138) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v139 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v139, 2);
                                        v280.m256i_i64[3] = 6;
                                        v280.m256i_i64[1] = v280.m256i_u8[16] << 16;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v140 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v140) {
                                            // goto LABEL_174;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v141 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v141, 2);
                                        v280.m256i_i64[3] = 7;
                                        v280.m256i_i64[1] = (int)(v280.m256i_i16[8] << 8);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v142 = v280.m256i_i64[1].length;
                                        if ((v280.m256i_i32[6] >= v142) || (v280.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v143 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v143, 2);
                                        v280.m256i_i64[3] = 255;
                                        v280.m256i_i64[1] = v280.m256i_u8[16];
                                        *(v280.m256i_u64[1]) = *v280.m256i_i8;
                                        v280.m256i_i64[0] = v280.m256i_i64[2];
                                        v144 = v54 + 1;
                                        if ((v54 + 1) < 0x100) {
        }
                                        if (v69 == 0) {
                                            // goto LABEL_274;
                                        }
                                        if ((((int)v279) >= v69.length) || (((int)v279) < 0)) {
                                            // goto LABEL_174;
                                        }
                                        SetLongArrayRegion(v69, (int)v279, 1, v280.m256i_i64[0]);
                                        v278 = 8;
                                        v279 = v278;
                                        if (8 >= v278) {
                                            GO.b = v69;
                                            v163 = new ConcurrentHashMap();
                                            if (v163 != 0) {
                                                if (v163 == 0) {
                                                    // goto LABEL_274;
                                                }
                                                super.<init>();
                                                GO.c = v163;
                                                v278 = 20587;
                                                v280.m256i_i64[0] = 0x1AB711D3F859E07A;
                                                v279 = GO.a ^ 0x1AB7006D88FF732C;
                                                if (((int)(NativeSupport.raw(82646, v294))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v169 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v178 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v169.findStatic();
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
                                                    v187 = new Class[2];
                                                    v187[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v187[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v194 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v196 = new Object[3];
                                                    v196[0] = v169;
                                                    v197 = &aBxes[3];
                                                    v196[1] = v197;
                                                    v196[2] = v194;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v294 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v294 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v202 = NewGlobalRef(v294);
                                                    v294 = sub_46EF4360ED20(env, 82646, v202);
                                                }
                                                v204 = new Object[2];
                                                v208 = Integer.valueOf();
                                                v204[0] = v208;
                                                v212 = Long.valueOf();
                                                v204[1] = v212;
                                                v216 = InternalUtil.invokeSpread();
                                                v278 = v216.intValue();
                                                GO.I = (int)v278;
                                                v278 = 27519;
                                                v280.m256i_i64[0] = 0x7F25DB81CF8A5B6D;
                                                v279 = GO.a ^ 0x7F25CA3FBF2CC83B;
                                                if (((int)(NativeSupport.raw(82647, v294))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v222 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v231 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v222.findStatic();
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
                                                    v240 = new Class[2];
                                                    v240[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v240[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v247 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v249 = new Object[3];
                                                    v249[0] = v222;
                                                    v250 = &aBxes[3];
                                                    v249[1] = v250;
                                                    v249[2] = v247;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v294 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v294 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v255 = NewGlobalRef(v294);
                                                    v294 = sub_46EF4360ED20(env, 82647, v255);
                                                }
                                                v257 = new Object[2];
                                                v261 = Integer.valueOf();
                                                v257[0] = v261;
                                                v265 = Long.valueOf();
                                                v257[1] = v265;
                                                v269 = InternalUtil.invokeSpread();
                                                v278 = v269.intValue();
                                                GO.d = (int)v278;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v152 = 0 + 1;
                                        }
                                        v279 = 8;
                                        v154 = 8 + 8;
                                        v280.m256i_i32[0] = 8 + 8;
                                        v76 = 0 + 1;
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
            // label LABEL_274:
            // label LABEL_275:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
