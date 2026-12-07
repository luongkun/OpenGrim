package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/D4
public class D4 {

    static double j; // D
    static double c; // D
    private static double d; // D
    private static iq[] s; // [La/iq;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] e; // [Ljava/lang/String;

    public D4() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37e1fe60  ((La/mL;La/mz;La/wX;)La/F9;)
    // lift confidence: low
    public static F9 Y(mL arg0, mz arg1, wX arg2) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallNonvirtualVoidMethodA x2, CallStaticDoubleMethodA x3, CallStaticObjectMethodA x9, ExceptionCheck x544, ExceptionClear x27, ExceptionOccurred x66, GetArrayLength x2, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x150, IsInstanceOf x21, NewGlobalRef x51, NewObjectArray x206, NewStringUTF x102, PopLocalFrame x2, SetObjectArrayElement x642, Throw x10, ThrowN
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef37e40cc0  ((La/mz;La/wX;)Z)
    // lift confidence: low
    public static boolean o(mz arg0, wX arg1) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x3, CallStaticObjectMethodA x12, ExceptionCheck x174, ExceptionClear x25, ExceptionOccurred x58, GetStaticLongField x1, GetStaticObjectField x39, IsInstanceOf x22, NewGlobalRef x15, NewObjectArray x62, NewStringUTF x30, SetObjectArrayElement x187, Throw x4, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef37e4b080  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean h(Object[] arg0) {
            byte v7;
            byte v15;
            byte v19;
            byte v23;
            long v29;
            long v34;
            long v35;
            long v41;
            long v43;
            long v46;
            long v52;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v75;
            long v76;

        if (arg0 == 0) {
            // goto LABEL_44;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_45;
        }
        v7 = arg0[0] instanceof Double;
        if (v7 == 0) {
            // goto LABEL_48;
        }
        if (arg0[0] == 0) {
            // goto LABEL_44;
        }
        arg0[0].doubleValue();
        if (arg0.length <= 2) {
            // goto LABEL_10;
        }
        v15 = arg0[2] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_48;
        }
        if (arg0[2] == 0) {
            // goto LABEL_44;
        }
        arg0[2].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v19 = arg0[1] instanceof Double;
        if (v19 == 0) {
            // goto LABEL_48;
        }
        if (arg0[1] == 0) {
            // goto LABEL_44;
        }
        arg0[1].doubleValue();
        if (arg0.length <= 3) {
            // goto LABEL_10;
        }
        v23 = arg0[3] instanceof Integer;
        if (v23 == 0) {
            // label LABEL_48:
            // label LABEL_45:
            return false;
        }
        if (arg0[3] == 0) {
            // label LABEL_44:
            // goto LABEL_45;
        }
        arg0[3].intValue();
        if (((int)(NativeSupport.raw(85900, v76))) == 0) {
            v41 = Object.lookup();
            return false;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v52 = MethodType.methodType();
            v75 = v41.findStatic();
            return false;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v41;
            v66[1] = "\u00f3";
            v66[2] = v64;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 85900, v72);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37e4be60  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private static double G(Object[] arg0) {
            byte v7;
            byte v16;
            double v19;
            long v25;
            long v30;
            long v31;
            long v35;
            long v37;
            long v42;
            long v44;
            long v45;
            long v50;
            long v51;
            long v55;
            long v58;
            long v60;
            long v67;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            double v90;
            long v113;
            long v115;
            long v122;
            long v131;
            long v143;
            long v145;
            long v151;
            long v261;
            long v262;

        if (arg0 == 0) {
            // goto LABEL_168;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_169;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_52;
        }
        if (arg0[0] == 0) {
            // goto LABEL_168;
        }
        arg0[0].longValue();
        if (arg0.length <= 2) {
            // goto LABEL_10;
        }
        v16 = arg0[2] instanceof Double;
        if (v16 == 0) {
            // label LABEL_52:
            // label LABEL_53:
            // goto LABEL_169;
        }
        if (arg0[2] == 0) {
            // goto LABEL_168;
        }
        v19 = arg0[2].doubleValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        if ((arg0[1] instanceof Double) == 0) {
            // goto LABEL_53;
        }
        if (arg0[1] == 0) {
            // label LABEL_168:
            // label LABEL_169:
            return 0.0;
        }
        arg0[1].doubleValue();
        if (((int)(NativeSupport.raw(85908, v261))) == 0) {
            v58 = Object.lookup();
            return 0.0;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v67 = MethodType.methodType();
            v262 = v58.findStatic();
            return 0.0;
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v58;
            v83[1] = "\u00f3";
            v83[2] = v81;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 85908, v89);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if (v35 != 0) {
            // goto LABEL_35;
        }
        v90 = double(a1);
        if (v90 > v19) {
            return 0.0;
        }
        // label LABEL_35:
        if (((int)(NativeSupport.raw(85912, v261))) == 0) {
            v113 = Object.lookup();
            return 0.0;
            v115 = new Class[3];
            v115[0] = MethodHandles.Lookup.class;
            v115[1] = String.class;
            v115[2] = MethodType.class;
            v122 = MethodType.methodType();
            return 0.0;
            v113.findStatic();
            v131 = new Class[5];
            v131[0] = Double.TYPE;
            v131[1] = Double.TYPE;
            v131[2] = Double.TYPE;
            v131[3] = Long.TYPE;
            v131[4] = Long.TYPE;
            v143 = MethodType.methodType();
            v145 = new Object[3];
            v145[0] = v113;
            v145[1] = "\u00f3";
            v145[2] = v143;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 85912, v151);
        }
        v37 = new Object[5];
        v42 = Double.valueOf();
        v37[0] = v42;
        v44 = Double.valueOf();
        v37[1] = v44;
        v45 = Double.valueOf();
        v37[2] = v45;
        v50 = Long.valueOf();
        v37[3] = v50;
        v51 = Long.valueOf();
        v37[4] = v51;
        v55 = InternalUtil.invokeSpread();
        v55.doubleValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37e4e810  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37e4e820  ((JJ)I)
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
        if (D4.class == 0) {
            // goto LABEL_138;
        }
        if (D4.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (D4.e == 0) {
            // goto LABEL_135;
        }
        if (v6 >= D4.e.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (D4.e[0] != 0) {
            // goto LABEL_7;
        }
        if (D4.class == 0) {
            // goto LABEL_138;
        }
        if (D4.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (D4.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= D4.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((D4.b[0] != 0) && ((D4.b[0] instanceof String) != 0)) {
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
                    v62 = ((-5) + ((v5 >> 35) & 0x7F)) + ((((-5) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = D4.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (D4.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = D4.b[0].toCharArray();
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
                        if (D4.class == 0) {
                            break;
                        }
                        if (D4.e == 0) {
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
                        if (D4.e == 0) {
                            // goto LABEL_135;
                        }
                        D4.e[(int)v6] = v50;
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

    // native EA: 0x46ef37e4f6e0  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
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
            long v80;
            long v82;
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
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            Object[] v243 = new Object[44];
            Object[] v254 = new Object[4];
            Object[] v256 = new Object[4];
            Object[] v258 = new Object[5];
            Object[] v261 = new Object[5];
            Object[] v264 = new Object[5];
            Object[] v267 = new Object[5];
            Object[] v270 = new Object[5];
            Object[] v273 = new Object[5];
            Object[] v276 = new Object[5];
            Object[] v279 = new Object[5];
            Object[] v282 = new Object[5];
            Object[] v285 = new Object[5];
            Object[] v288 = new Object[4];
            Object[] v289 = new Object[4];
            Object[] v290 = new Object[6];
            Object[] v291 = new Object[6];
            Object[] v292 = new Object[6];
            Object[] v293 = new Object[6];
            Object[] v294 = new Object[6];
            Object[] v295 = new Object[6];
            Object[] v296 = new Object[6];
            Object[] v297 = new Object[6];
            Object[] v298 = new Object[6];
            Object[] v299 = new Object[6];
            Object[] v300 = new Object[6];
            Object[] v301 = new Object[6];
            Object[] v302 = new Object[8];
            Object[] v303 = new Object[14];
            Object[] v305 = new Object[14];
            Object[] v307 = new Object[14];
            Object[] v309 = new Object[18];
            Object[] v310 = new Object[21];

        if (((int)(NativeSupport.raw(85919, v242))) != 0) {
            if (D4.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x6000270073006D);
            v242 = v39.intern();
            v41 = NewGlobalRef(v242);
            v242 = sub_46EF4360ED20(env, 85919, v41);
            if (D4.b != 0) {
                // label LABEL_7:
                D4.b[0] = v242;
                if (((int)(NativeSupport.raw(85920, v241))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x7006B0036001F);
                    v241 = v43.intern();
                    v45 = NewGlobalRef(v241);
                    v241 = sub_46EF4360ED20(env, 85920, v45);
                }
                D4.b[1] = v241;
                if (((int)(NativeSupport.raw(85921, v240))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x4500650074002A);
                    v240 = v46.intern();
                    v48 = NewGlobalRef(v240);
                    v240 = sub_46EF4360ED20(env, 85921, v48);
                }
                D4.b[2] = v240;
                if (((int)(NativeSupport.raw(85923, v239))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v239 = v49.intern();
                    v51 = NewGlobalRef(v239);
                    v239 = sub_46EF4360ED20(env, 85923, v51);
                }
                D4.b[3] = v239;
                if (((int)(NativeSupport.raw(85924, v238))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x7D0063006F0026);
                    v238 = v52.intern();
                    v54 = NewGlobalRef(v238);
                    v238 = sub_46EF4360ED20(env, 85924, v54);
                }
                D4.b[4] = v238;
                D4.b[5] = Integer.TYPE;
                if (((int)(NativeSupport.raw(85927, v237))) != 0) {
                    if (D4.e != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v237 = v55.intern();
                    v57 = NewGlobalRef(v237);
                    v237 = sub_46EF4360ED20(env, 85927, v57);
                    if (D4.e != 0) {
                        // label LABEL_29:
                        D4.e[5] = v237;
                        if (((int)(NativeSupport.raw(85928, v236))) != 0) {
                        } else {
                            __rdtsc();
                            v58 = NativeSupport.newString(&0x2700610054001E);
                            v236 = v58.intern();
                            v60 = NewGlobalRef(v236);
                            v236 = sub_46EF4360ED20(env, 85928, v60);
                        }
                        D4.b[6] = v236;
                        if (((int)(NativeSupport.raw(85930, v235))) != 0) {
                        } else {
                            __rdtsc();
                            v61 = NativeSupport.newString(&0x40070004F000B);
                            v235 = v61.intern();
                            v63 = NewGlobalRef(v235);
                            v235 = sub_46EF4360ED20(env, 85930, v63);
                        }
                        D4.b[7] = v235;
                        D4.b[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(85932, v234))) != 0) {
                            if (D4.e != 0) {
                                // label LABEL_45:
                                D4.e[8] = v234;
                                if (((int)(NativeSupport.raw(85935, v233))) != 0) {
                                } else {
                                    __rdtsc();
                                    v67 = NativeSupport.newString(&0x730013007E0062);
                                    v233 = v67.intern();
                                    v69 = NewGlobalRef(v233);
                                    v233 = sub_46EF4360ED20(env, 85935, v69);
                                }
                                D4.b[9] = v233;
                                if (((int)(NativeSupport.raw(85938, v232))) != 0) {
                                } else {
                                    __rdtsc();
                                    v70 = NativeSupport.newString(&0x57003300120063);
                                    v232 = v70.intern();
                                    v72 = NewGlobalRef(v232);
                                    v232 = sub_46EF4360ED20(env, 85938, v72);
                                }
                                D4.b[10] = v232;
                                D4.b[11] = Double.TYPE;
                                if (((int)(NativeSupport.raw(85939, v231))) != 0) {
                                    if (D4.e != 0) {
                                        // goto LABEL_61;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v231 = v73.intern();
                                    v75 = NewGlobalRef(v231);
                                    v231 = sub_46EF4360ED20(env, 85939, v75);
                                    if (D4.e != 0) {
                                        // label LABEL_61:
                                        D4.e[11] = v231;
                                        if (((int)(NativeSupport.raw(85942, v230))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x76006C00670001);
                                            v230 = v76.intern();
                                            v78 = NewGlobalRef(v230);
                                            v230 = sub_46EF4360ED20(env, 85942, v78);
                                        }
                                        D4.b[12] = v230;
                                        if (((int)(NativeSupport.raw(85944, v229))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x31000F002F0008);
                                            v229 = v80.intern();
                                            v82 = NewGlobalRef(v229);
                                            v229 = sub_46EF4360ED20(env, 85944, v82);
                                        }
                                        D4.b[13] = v229;
                                        if (((int)(NativeSupport.raw(85946, v228))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            v228 = v84.intern();
                                            v86 = NewGlobalRef(v228);
                                            v228 = sub_46EF4360ED20(env, 85946, v86);
                                        }
                                        D4.b[14] = v228;
                                        if (((int)(NativeSupport.raw(85948, v227))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v88 = NativeSupport.newString(stack);
                                            v227 = v88.intern();
                                            v90 = NewGlobalRef(v227);
                                            v227 = sub_46EF4360ED20(env, 85948, v90);
                                        }
                                        D4.b[15] = v227;
                                        if (((int)(NativeSupport.raw(85950, v226))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v92 = NativeSupport.newString(stack);
                                            v226 = v92.intern();
                                            v94 = NewGlobalRef(v226);
                                            v226 = sub_46EF4360ED20(env, 85950, v94);
                                        }
                                        D4.b[16] = v226;
                                        if (((int)(NativeSupport.raw(85953, v225))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v96 = NativeSupport.newString(stack);
                                            v225 = v96.intern();
                                            v98 = NewGlobalRef(v225);
                                            v225 = sub_46EF4360ED20(env, 85953, v98);
                                        }
                                        D4.b[17] = v225;
                                        if (((int)(NativeSupport.raw(85955, v224))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v100 = NativeSupport.newString(stack);
                                            v224 = v100.intern();
                                            v102 = NewGlobalRef(v224);
                                            v224 = sub_46EF4360ED20(env, 85955, v102);
                                        }
                                        D4.b[18] = v224;
                                        if (((int)(NativeSupport.raw(85957, v223))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v104 = NativeSupport.newString(stack);
                                            v223 = v104.intern();
                                            v106 = NewGlobalRef(v223);
                                            v223 = sub_46EF4360ED20(env, 85957, v106);
                                        }
                                        D4.b[19] = v223;
                                        if (((int)(NativeSupport.raw(85959, v222))) != 0) {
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
                                            v108 = NativeSupport.newString(stack);
                                            v222 = v108.intern();
                                            v110 = NewGlobalRef(v222);
                                            v222 = sub_46EF4360ED20(env, 85959, v110);
                                        }
                                        D4.b[20] = v222;
                                        if (((int)(NativeSupport.raw(85961, v221))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v112 = NativeSupport.newString(stack);
                                            v221 = v112.intern();
                                            v114 = NewGlobalRef(v221);
                                            v221 = sub_46EF4360ED20(env, 85961, v114);
                                        }
                                        D4.b[21] = v221;
                                        if (((int)(NativeSupport.raw(85963, v220))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v116 = NativeSupport.newString(stack);
                                            v220 = v116.intern();
                                            v118 = NewGlobalRef(v220);
                                            v220 = sub_46EF4360ED20(env, 85963, v118);
                                        }
                                        D4.b[22] = v220;
                                        if (((int)(NativeSupport.raw(85964, v219))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v120 = NativeSupport.newString(stack);
                                            v219 = v120.intern();
                                            v122 = NewGlobalRef(v219);
                                            v219 = sub_46EF4360ED20(env, 85964, v122);
                                        }
                                        D4.b[23] = v219;
                                        if (((int)(NativeSupport.raw(85966, v218))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v124 = NativeSupport.newString(stack);
                                            v218 = v124.intern();
                                            v126 = NewGlobalRef(v218);
                                            v218 = sub_46EF4360ED20(env, 85966, v126);
                                        }
                                        D4.b[24] = v218;
                                        if (((int)(NativeSupport.raw(85968, v217))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v128 = NativeSupport.newString(stack);
                                            v217 = v128.intern();
                                            v130 = NewGlobalRef(v217);
                                            v217 = sub_46EF4360ED20(env, 85968, v130);
                                        }
                                        D4.b[25] = v217;
                                        if (((int)(NativeSupport.raw(85970, v216))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v132 = NativeSupport.newString(stack);
                                            v216 = v132.intern();
                                            v134 = NewGlobalRef(v216);
                                            v216 = sub_46EF4360ED20(env, 85970, v134);
                                        }
                                        D4.b[26] = v216;
                                        if (((int)(NativeSupport.raw(85971, v215))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v136 = NativeSupport.newString(stack);
                                            v215 = v136.intern();
                                            v138 = NewGlobalRef(v215);
                                            v215 = sub_46EF4360ED20(env, 85971, v138);
                                        }
                                        D4.b[27] = v215;
                                        if (((int)(NativeSupport.raw(85973, v214))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v140 = NativeSupport.newString(stack);
                                            v214 = v140.intern();
                                            v142 = NewGlobalRef(v214);
                                            v214 = sub_46EF4360ED20(env, 85973, v142);
                                        }
                                        D4.b[28] = v214;
                                        if (((int)(NativeSupport.raw(85976, v213))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v144 = NativeSupport.newString(stack);
                                            v213 = v144.intern();
                                            v146 = NewGlobalRef(v213);
                                            v213 = sub_46EF4360ED20(env, 85976, v146);
                                        }
                                        D4.b[29] = v213;
                                        if (((int)(NativeSupport.raw(85978, v212))) != 0) {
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
                                            v148 = NativeSupport.newString(stack);
                                            v212 = v148.intern();
                                            v150 = NewGlobalRef(v212);
                                            v212 = sub_46EF4360ED20(env, 85978, v150);
                                        }
                                        D4.b[30] = v212;
                                        if (((int)(NativeSupport.raw(85981, v211))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v152 = NativeSupport.newString(stack);
                                            v211 = v152.intern();
                                            v154 = NewGlobalRef(v211);
                                            v211 = sub_46EF4360ED20(env, 85981, v154);
                                        }
                                        D4.b[31] = v211;
                                        if (((int)(NativeSupport.raw(85983, v210))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v156 = NativeSupport.newString(stack);
                                            v210 = v156.intern();
                                            v158 = NewGlobalRef(v210);
                                            v210 = sub_46EF4360ED20(env, 85983, v158);
                                        }
                                        D4.b[32] = v210;
                                        if (((int)(NativeSupport.raw(85986, v209))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v160 = NativeSupport.newString(stack);
                                            v209 = v160.intern();
                                            v162 = NewGlobalRef(v209);
                                            v209 = sub_46EF4360ED20(env, 85986, v162);
                                        }
                                        D4.b[33] = v209;
                                        if (((int)(NativeSupport.raw(85987, v208))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v164 = NativeSupport.newString(stack);
                                            v208 = v164.intern();
                                            v166 = NewGlobalRef(v208);
                                            v208 = sub_46EF4360ED20(env, 85987, v166);
                                        }
                                        D4.b[34] = v208;
                                        if (((int)(NativeSupport.raw(85990, v207))) != 0) {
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
                                            v168 = NativeSupport.newString(stack);
                                            v207 = v168.intern();
                                            v170 = NewGlobalRef(v207);
                                            v207 = sub_46EF4360ED20(env, 85990, v170);
                                        }
                                        D4.b[35] = v207;
                                        if (((int)(NativeSupport.raw(85993, v206))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v172 = NativeSupport.newString(stack);
                                            v206 = v172.intern();
                                            v174 = NewGlobalRef(v206);
                                            v206 = sub_46EF4360ED20(env, 85993, v174);
                                        }
                                        D4.b[36] = v206;
                                        if (((int)(NativeSupport.raw(85995, v205))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v176 = NativeSupport.newString(stack);
                                            v205 = v176.intern();
                                            v178 = NewGlobalRef(v205);
                                            v205 = sub_46EF4360ED20(env, 85995, v178);
                                        }
                                        D4.b[37] = v205;
                                        if (((int)(NativeSupport.raw(85997, v204))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v180 = NativeSupport.newString(stack);
                                            v204 = v180.intern();
                                            v182 = NewGlobalRef(v204);
                                            v204 = sub_46EF4360ED20(env, 85997, v182);
                                        }
                                        D4.b[38] = v204;
                                        if (((int)(NativeSupport.raw(85998, v203))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v184 = NativeSupport.newString(stack);
                                            v203 = v184.intern();
                                            v186 = NewGlobalRef(v203);
                                            v203 = sub_46EF4360ED20(env, 85998, v186);
                                        }
                                        D4.b[39] = v203;
                                        if (((int)(NativeSupport.raw(85999, v202))) != 0) {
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
                                            v188 = NativeSupport.newString(stack);
                                            v202 = v188.intern();
                                            v190 = NewGlobalRef(v202);
                                            v202 = sub_46EF4360ED20(env, 85999, v190);
                                        }
                                        D4.b[40] = v202;
                                        if (((int)(NativeSupport.raw(86010, v201))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v192 = NativeSupport.newString(stack);
                                            v201 = v192.intern();
                                            v194 = NewGlobalRef(v201);
                                            v201 = sub_46EF4360ED20(env, 86010, v194);
                                        }
                                        D4.b[41] = v201;
                                        if (((int)(NativeSupport.raw(86014, v200))) != 0) {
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
                                            v196 = NativeSupport.newString(stack);
                                            v200 = v196.intern();
                                            v198 = NewGlobalRef(v200);
                                            v200 = sub_46EF4360ED20(env, 86014, v198);
                                        }
                                        D4.b[42] = v200;
                                        return;
                                    }
                                }
                                // label LABEL_119:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v64 = NativeSupport.newString(stack);
                            v234 = v64.intern();
                            v66 = NewGlobalRef(v234);
                            v234 = sub_46EF4360ED20(env, 85932, v66);
                            if (D4.e != 0) {
                                // goto LABEL_45;
                            }
                        }
                        // goto LABEL_119;
                    }
                }
                // goto LABEL_119;
            }
        }
        // goto LABEL_119;
    }

    // native EA: 0x46ef37e54230  ((JJ)Ljava/lang/Class;)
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

        v53 = D4.a(arg0);
        v54 = v53;
        if (D4.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= D4.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((D4.b[0] == 0) || (v15 = D4.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((D4.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (D4.class == 0) {
            // goto LABEL_41;
        }
        if (D4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (D4.e == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, D4.class, D4.e);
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
        if (D4.class == 0) {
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
        if (D4.class == 0) {
            // goto LABEL_41;
        }
        if (D4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, D4.class, D4.b);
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

    // native EA: 0x46ef37e54a10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37e54e90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (D4.class == 0) {
            // goto LABEL_4;
        }
        if (D4.a == 0) {
            // goto LABEL_4;
        }
        v30 = D4.a(arg0);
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
                if (D4.class == 0) {
                    // goto LABEL_4;
                }
                if (D4.b == 0) {
                    // goto LABEL_4;
                }
                v30 = D4.b(v30);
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

    // native EA: 0x46ef37e55270  ((JJ)Ljava/lang/reflect/Field;)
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

        if (D4.class == 0) {
            // goto LABEL_4;
        }
        if (D4.a == 0) {
            // goto LABEL_4;
        }
        v150 = D4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (D4.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (D4.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= D4.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (D4.b[0] != 0) {
            v16 = D4.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (D4.e == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (D4.e == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < D4.e.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (D4.e[0] != 0) {
                        v150 = D4.e[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (D4.e[0] != 0) {
                            v150 = D4.e[0].substring(v151);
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
                            if (D4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (D4.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = D4.b(v150);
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
                            if (D4.e[0] != 0) {
                                v150 = D4.e[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (D4.e[0] != 0) {
                                    v150 = D4.e[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (D4.e[0] != 0) {
                                        v150 = D4.e[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = D4.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (D4.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = D4.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (D4.b == 0) {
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
                                                if (D4.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                D4.b[(int)v151] = v124;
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
                                                        if (D4.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (D4.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = D4.b(v150);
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
                                            if (D4.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = D4.e[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(85956, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 85956, v94);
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
                                                if (((int)(NativeSupport.raw(85960, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 85960, v148);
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
                                            if (D4.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = D4.e[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = D4.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (D4.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (D4.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = D4.b(&0x3BAF149FB1808);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = D4.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (D4.class == 0) {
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
        v108 = D4.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (D4.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = D4.b[0].getKey();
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

    // native EA: 0x46ef37e57280  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37e57a00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (D4.class == 0) {
            // goto LABEL_4;
        }
        if (D4.a == 0) {
            // goto LABEL_4;
        }
        v37 = D4.a(arg0);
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
                if (D4.class == 0) {
                    // goto LABEL_4;
                }
                if (D4.b == 0) {
                    // goto LABEL_4;
                }
                v37 = D4.b(v37);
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

    // native EA: 0x46ef37e57e60  ((JJ)Ljava/lang/reflect/Method;)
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

        if (D4.class == 0) {
            // goto LABEL_4;
        }
        if (D4.a == 0) {
            // goto LABEL_4;
        }
        v315 = D4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (D4.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (D4.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= D4.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((D4.b[0] == 0) || (v16 = D4.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = D4.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (D4.b[0] != 0) {
                v315 = D4.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.e.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
        if (D4.class == 0) {
            // goto LABEL_4;
        }
        if (D4.b == 0) {
            // goto LABEL_4;
        }
        v315 = D4.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
                if (D4.class == 0) {
                    // goto LABEL_4;
                }
                if (D4.b == 0) {
                    // goto LABEL_4;
                }
                v315 = D4.b(v315);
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
        if (D4.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (D4.a == 0) {
                // goto LABEL_4;
            }
            v315 = D4.a(&AbstractMap.SimpleImmutableEntry.e[0]);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(85979, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 85979, v105);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = D4.b(&0x3BAF149FB1808);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.e[0].getInterfaces();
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
                            if (D4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (D4.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = D4.b(v315);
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
                        if (D4.b == 0) {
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
                        if (D4.b == 0) {
                            // goto LABEL_289;
                        }
                        D4.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(85982, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 85982, v172);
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
                        if (((int)(NativeSupport.raw(85984, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 85984, v197);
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
                        if (D4.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = D4.b[0].getName();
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
                        if (D4.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = D4.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.e[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.e[0][0];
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
                                if (((int)(NativeSupport.raw(85989, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 85989, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.e[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.e[0].toString();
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
                        if (D4.class == 0) {
                            // goto LABEL_4;
                        }
                        if (D4.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = D4.b(&0x3BAF149FB1808);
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
            if (D4.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef37e5b380  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 197) {
            if ((((int)v138) != 67) && (((int)v138) != 88)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 227) || (((int)v138) == 198)) {
            // label LABEL_11:
            if (D4.class == 0) {
                // goto LABEL_22;
            }
            if (D4.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (D4.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, D4.class, D4.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (D4.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, D4.class, D4.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (D4.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, D4.class, D4.a, arg4);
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
                        case 67:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 227:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 198:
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
        if (D4.class == 0) {
            // goto LABEL_22;
        }
        if (D4.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, D4.class, D4.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (D4.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, D4.class, D4.b);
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
        if (D4.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, D4.class, D4.a, arg4);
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
                                if (v138 == 243) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 197) {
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
        if (((int)(NativeSupport.raw(86006, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 86006, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(86008, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 86008, v110);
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
        if (((int)(NativeSupport.raw(86009, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 86009, v113);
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

    // native EA: 0x46ef37e5d1a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = D4.a(arg0);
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

    // native EA: 0x46ef37e5d820  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (D4.class == 0) {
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
        if (D4.class == 0) {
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
        if (((int)(NativeSupport.raw(86019, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 86019, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(86020, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 86020, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(86021, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 86021, v79);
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
            super.<init>(v86, D4.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37e5e9d0  (()V)
    // lift confidence: low
    private static void _185870efe480de7e9c984a4a1b7edea3() {
            long v22;
            long v26;
            long v27;
            long v31;
            long v33;
            long v40;
            long v42;
            long v43;
            long v45;
            int v47;
            long v57;
            long v63;
            long v71;
            long v74;
            long v77;
            long v80;
            long v86;
            int v87;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v107;
            long v108;
            long v110;
            long v112;
            long v119;
            long v124;
            long v132;
            long v134;
            long v140;
            long v142;
            long v147;
            long v148;
            long v151;
            long v153;
            long v155;
            long v162;
            long v167;
            long v175;
            long v177;
            long v181;
            long v183;
            long v188;
            long v189;
            long v192;
            long v194;
            long v196;
            long v203;
            long v208;
            long v216;
            long v218;
            long v222;
            long v224;
            long v229;
            long v230;
            long v233;
            long v235;
            long v237;
            long v244;
            long v249;
            long v257;
            long v259;
            long v263;
            long v265;
            long v270;
            long v271;
            long v274;
            long v276;
            long v278;
            long v285;
            long v290;
            long v298;
            long v300;
            long v304;
            long v306;
            long v311;
            long v312;
            long v315;
            long v317;
            long v319;
            long v326;
            long v331;
            long v339;
            long v341;
            long v345;
            long v347;
            long v352;
            long v353;
            long v357;
            Object[] v380 = new Object[4];
            Object[] v381 = new Object[4];
            long v385;
            int v386;
            long v391;
            long v392;
            long v393;
            long v395;
            byte v398;
            byte v399;
            byte v400;
            long v408;
            long v411;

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
            // goto LABEL_345;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ej == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (D4.class == 0) {
            // goto LABEL_4;
        }
        if (D4.a == 0) {
            // goto LABEL_4;
        }
        D4.a = odd.ej(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v395 = D4.a ^ 0x5330CF26600A;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (D4.b == 0) {
            // goto LABEL_4;
        }
        D4.b = new Object[(int)43];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (D4.e == 0) {
            // goto LABEL_4;
        }
        D4.e = new String[(int)43];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (D4.a == 0) {
            // goto LABEL_4;
        }
        D4.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(86024, v391))) != 0) {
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
            v391 = v40.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v42 = NewGlobalRef(v391);
            v22 = sub_46EF4360ED20(a1, 86024, v42);
        }
        v26 = Cipher.getInstance(v22);
        if (((int)(NativeSupport.raw(86026, v392))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v392 = v43.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v45 = NewGlobalRef(v392);
            v27 = sub_46EF4360ED20(a1, 86026, v45);
        }
        v31 = new byte[8];
        if (v31 != 0) {
            v33 = HIBYTE(D4.a);
            v408 = (int)(((int)(v33 >>> 32)) >>> 32);
            v408 = (byte)v33;
            if ((((int)0) >= v31.length) || (((int)0) < 0)) {
                // label LABEL_348:
                // label LABEL_346:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v31, (int)0, 1, v408);
            while (1) {
                v408 = (int)((byte)(((long)(v395 << 8)) >> 56));
                if (v31 == 0) {
                    break;
                }
                if ((((int)1) >= v31.length) || (((int)1) < 0)) {
                    // goto LABEL_348;
                }
                NativeSupport.setByteArrayRegion(v31, (int)1, 1, v408);
                if (0 < 0xFF) {
                    v47 = 0 + 1;
                } else {
                    v385 = Cipher.getInstance(v22);
                    v386 = SecretKeyFactory.getInstance(v27);
                    SecretKeyFactory.getInstance(v27) = v386;
                }
                if (8 == 64) {
                    if (v31 == 0) {
                        break;
                    }
                    super.<init>(v31);
                    if ((SecretKeyFactory.getInstance(v27)) == 0) {
                        break;
                    }
                    v57 = new IvParameterSpec();
                    if (v57 != 0) {
                        if (v57 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v385 == 0) {
                            break;
                        }
                        v385.init(2, SecretKeyFactory.getInstance(v27).generateSecret(v31), v57);
                        v63 = new byte[8];
                        if (v63 != 0) {
                            if (((int)0) >= v63.length) {
                                // goto LABEL_348;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_348;
                            }
                            v398 = (int)(SHIBYTE(0x2271EC2460C31505));
                            NativeSupport.setByteArrayRegion(v63, (int)0, 1, v398);
                            if (((int)1) >= v63.length) {
                                // goto LABEL_348;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_348;
                            }
                            v399 = (int)(SBYTE6(0x2271EC2460C31505));
                            NativeSupport.setByteArrayRegion(v63, (int)1, 1, v399);
                            if (((int)2) >= v63.length) {
                                // goto LABEL_348;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_348;
                            }
                            v400 = (int)(SBYTE5(0x2271EC2460C31505));
                            NativeSupport.setByteArrayRegion(v63, (int)2, 1, v400);
                            v71 = (int)(0x2271EC2460C31505 >>> 32);
                            v71 = SBYTE4(0x2271EC2460C31505);
                            if (((int)3) >= v63.length) {
                                // goto LABEL_348;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v63, (int)3, 1, v71);
                            v74 = 0x2271EC2460C31505 >> 24;
                            v74 = SBYTE3(0x2271EC2460C31505);
                            if (((int)4) >= v63.length) {
                                // goto LABEL_348;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v63, (int)4, 1, v74);
                            v77 = 0x2271EC2460C31505 >> 16;
                            v77 = SBYTE2(0x2271EC2460C31505);
                            if (((int)5) >= v63.length) {
                                // goto LABEL_348;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v63, (int)5, 1, v77);
                            v80 = 0x2271EC2460C31505 >> 8;
                            v80 = SBYTE1(0x2271EC2460C31505);
                            if (((int)6) >= v63.length) {
                                // goto LABEL_348;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v63, (int)6, 1, v80);
                            if ((((int)7) >= v63.length) || (((int)7) < 0)) {
                                // goto LABEL_348;
                            }
                            NativeSupport.setByteArrayRegion(v63, (int)7, 1, &0x2271EC2460C31505);
                            if (v26 == 0) {
                                break;
                            }
                            v86 = v26.doFinal(v63);
                            if ((v26.doFinal(v63)) == 0) {
                                break;
                            }
                            v87 = v26.doFinal(v63).length;
                            if (((int)0) >= v87) {
                                // goto LABEL_348;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_348;
                            }
                            v88 = GetPrimitiveArrayCritical(v86, 0);
                            ReleasePrimitiveArrayCritical(v86, v88, 2);
                            if (((int)1) >= v86.length) {
                                // goto LABEL_348;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_348;
                            }
                            v90 = GetPrimitiveArrayCritical(v86, 0);
                            ReleasePrimitiveArrayCritical(v86, v90, 2);
                            if (((int)2) >= v86.length) {
                                // goto LABEL_348;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_348;
                            }
                            v92 = GetPrimitiveArrayCritical(v86, 0);
                            ReleasePrimitiveArrayCritical(v86, v92, 2);
                            if (((int)3) >= v86.length) {
                                // goto LABEL_348;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_348;
                            }
                            v94 = GetPrimitiveArrayCritical(v86, 0);
                            ReleasePrimitiveArrayCritical(v86, v94, 2);
                            if (((int)4) >= v86.length) {
                                // goto LABEL_348;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_348;
                            }
                            v96 = GetPrimitiveArrayCritical(v86, 0);
                            ReleasePrimitiveArrayCritical(v86, v96, 2);
                            if (((int)5) >= v86.length) {
                                // goto LABEL_348;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_348;
                            }
                            v98 = GetPrimitiveArrayCritical(v86, 0);
                            ReleasePrimitiveArrayCritical(v86, v98, 2);
                            if (((int)6) >= v86.length) {
                                // goto LABEL_348;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_348;
                            }
                            v100 = GetPrimitiveArrayCritical(v86, 0);
                            ReleasePrimitiveArrayCritical(v86, v100, 2);
                            if ((((int)7) >= v86.length) || (((int)7) < 0)) {
                                // goto LABEL_348;
                            }
                            v102 = GetPrimitiveArrayCritical(v86, 0);
                            ReleasePrimitiveArrayCritical(v86, v102, 2);
                            if ((0 - 255) <= 0xFFFFFEFF) {
                            }
                            if (0x2271EC2460C31505 < 0) {
                                sub_46EF43746ED0(stack, (int)0x2271EC2460C31505);
                                if (v380[3] >= 0x10) {
                                }
                                NativeSupport.raw(stack);
                            } else {
                                v107 = env;
                                v108 = NativeSupport.raw(a1, (int)0x2271EC2460C31505, iq.class, 0);
                                if (v108 != 0) {
                                    if (((int)(NativeSupport.raw(86032, v411))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v110 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v112 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v112[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v112[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v112[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v119 = MethodType.methodType();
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
                                        v110.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v124 = new Class[2];
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v124[0] = Long.TYPE;
                                        v124[1] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v132 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v134 = new Object[3];
                                        v134[0] = v110;
                                        v134[1] = "C";
                                        v134[2] = v132;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v140 = NewGlobalRef(v411);
                                        v411 = sub_46EF4360ED20(a1, 86032, v140);
                                    }
                                    v142 = new Object[2];
                                    v147 = Long.valueOf();
                                    v142[0] = v147;
                                    v148 = Long.valueOf();
                                    v142[1] = v148;
                                    v151 = InternalUtil.invokeSpread();
                                    v108[(int)0] = v151;
                                    if (((int)(NativeSupport.raw(86035, v411))) == 0) {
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
                                        v393 = v153.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v167 = new Class[2];
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v167[0] = Long.TYPE;
                                        v167[1] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v175 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v177 = new Object[3];
                                        v177[0] = v153;
                                        v177[1] = "C";
                                        v177[2] = v175;
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v181 = NewGlobalRef(v411);
                                        v411 = sub_46EF4360ED20(a1, 86035, v181);
                                    }
                                    v183 = new Object[2];
                                    v188 = Long.valueOf();
                                    v183[0] = v188;
                                    v189 = Long.valueOf();
                                    v183[1] = v189;
                                    v192 = InternalUtil.invokeSpread();
                                    v108[(int)1] = v192;
                                    if (((int)(NativeSupport.raw(86036, v411))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v194 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v196 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v196[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v196[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v196[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v203 = MethodType.methodType();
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
                                        v393 = v194.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v208 = new Class[2];
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v208[0] = Long.TYPE;
                                        v208[1] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v216 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v218 = new Object[3];
                                        v218[0] = v194;
                                        v218[1] = "C";
                                        v218[2] = v216;
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v222 = NewGlobalRef(v411);
                                        v411 = sub_46EF4360ED20(a1, 86036, v222);
                                    }
                                    v224 = new Object[2];
                                    v229 = Long.valueOf();
                                    v224[0] = v229;
                                    v230 = Long.valueOf();
                                    v224[1] = v230;
                                    v233 = InternalUtil.invokeSpread();
                                    v108[(int)2] = v233;
                                    if (((int)(NativeSupport.raw(86038, v411))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v235 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v237 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v237[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v237[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v237[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v244 = MethodType.methodType();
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
                                        v393 = v235.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v249 = new Class[2];
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v249[0] = Long.TYPE;
                                        v249[1] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v257 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v259 = new Object[3];
                                        v259[0] = v235;
                                        v259[1] = "C";
                                        v259[2] = v257;
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v263 = NewGlobalRef(v411);
                                        v411 = sub_46EF4360ED20(a1, 86038, v263);
                                    }
                                    v265 = new Object[2];
                                    v270 = Long.valueOf();
                                    v265[0] = v270;
                                    v271 = Long.valueOf();
                                    v265[1] = v271;
                                    v274 = InternalUtil.invokeSpread();
                                    v108[(int)3] = v274;
                                    if (((int)(NativeSupport.raw(86040, v411))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v276 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v278 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v278[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v278[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v278[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v285 = MethodType.methodType();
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
                                        v393 = v276.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v290 = new Class[2];
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v290[0] = Long.TYPE;
                                        v290[1] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v298 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v300 = new Object[3];
                                        v300[0] = v276;
                                        v300[1] = "C";
                                        v300[2] = v298;
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v304 = NewGlobalRef(v411);
                                        v411 = sub_46EF4360ED20(a1, 86040, v304);
                                    }
                                    v306 = new Object[2];
                                    v311 = Long.valueOf();
                                    v306[0] = v311;
                                    v312 = Long.valueOf();
                                    v306[1] = v312;
                                    v315 = InternalUtil.invokeSpread();
                                    v108[(int)4] = v315;
                                    if (((int)(NativeSupport.raw(86042, v411))) == 0) {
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
                                        // goto LABEL_4;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_4;
                                        }
                                        v395 = v317.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v331 = new Class[2];
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v331[0] = Long.TYPE;
                                        v331[1] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v339 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v341 = new Object[3];
                                        v341[0] = v317;
                                        v341[1] = "C";
                                        v341[2] = v339;
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v411 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v345 = NewGlobalRef(v411);
                                        v411 = sub_46EF4360ED20(a1, 86042, v345);
                                    }
                                    v347 = new Object[2];
                                    v352 = Long.valueOf();
                                    v347[0] = v352;
                                    v353 = Long.valueOf();
                                    v347[1] = v353;
                                    v357 = InternalUtil.invokeSpread();
                                    v108[(int)5] = v357;
                                    D4.s = v108;
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_345:
            // goto LABEL_346;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
