package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/IR
public class IR extends Enum {

    public static IR J; // La/IR;
    public static IR d; // La/IR;
    public static IR N; // La/IR;
    public static IR h; // La/IR;
    public static IR U; // La/IR;
    private static IR[] s; // [La/IR;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    // native EA: 0x46ef3b456030  (()[La/IR;)
    // lift confidence: medium
    public static IR[] values() {
            long v7;

        if (IR.s == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = IR.s.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef3b4561f0  ((Ljava/lang/String;)La/IR;)
    // lift confidence: high
    public static IR valueOf(String arg0) {
        if ((IR.class != 0) && ((Enum.valueOf(IR.class, arg0) instanceof IR) == 0)) {
        }
            return null;
    }

    public IR(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b456340  (()Z)
    // lift confidence: low
    public boolean C() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v22;
            long v23;
            long v25;
            long v27;
            long v29;
            long v36;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v61;
            long v63;
            long v65;
            long v72;
            long v77;
            long v80;
            long v88;
            long v90;
            long v96;
            long v102;
            long v103;
            long v105;
            long v107;
            long v110;
            long v111;
            long v117;
            long v118;
            long v122;
            long v124;
            long v125;
            long v126;
            byte v130;
            long v132;
            long v134;
            long v136;
            long v137;
            long v141;
            long v144;
            long v148;
            long v150;
            long v155;
            long v156;
            long v161;
            long v163;
            long v167;
            long v168;
            long v182;
            long v183;
            long v187;
            long v189;
            long v196;
            long v201;
            long v204;
            long v212;
            long v214;
            long v220;
            long v224;
            long v225;
            long v231;
            long v232;
            long v236;
            long v238;
            long v239;
            long v240;
            byte v244;
            long v246;
            long v248;
            long v251;
            long v255;
            long v257;
            long v262;
            long v263;
            long v268;
            long v270;
            long v274;
            long v275;
            long v313;
            long v315;
            long v317;
            long v323;
            long v326;
            long v332;
            long v338;
            long v342;
            long v347;
            long v348;

        if (((int)(NativeSupport.raw(80647, v347))) == 0) {
            v27 = Object.lookup();
            return false;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            v348 = v27.findStatic();
            return false;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v27;
            v52[1] = "\u00f0";
            v52[2] = v50;
            v347 = InternalUtil.invokeMethodHandle();
            v347 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v347);
            v347 = sub_46EF4360ED20(a1, 80647, v58);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 != 0) {
            // label LABEL_16:
            v22 = env;
            v23 = NativeSupport.raw(a1, v20, InternalUtil.U);
            v22 = env;
            NativeSupport.raw(a1, self, v23);
            return false;
            v25 = NativeSupport.raw(a1);
            v61 = env;
            if ((NativeSupport.raw(a1, v25, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(80652, v347))) != 0) {
                    // goto LABEL_138;
                }
                v63 = Object.lookup();
                return false;
                v65 = new Class[3];
                v65[0] = MethodHandles.Lookup.class;
                v65[1] = String.class;
                v65[2] = MethodType.class;
                v72 = MethodType.methodType();
                return false;
                v63.findStatic();
                return false;
                v77 = new Class[3];
                v80 = env;
                NativeSupport.raw(a1, v77, 0, Object.class);
                v77[1] = Long.TYPE;
                v77[2] = Long.TYPE;
                v88 = MethodType.methodType();
                v90 = new Object[3];
                v90[0] = v63;
                v90[1] = "\u00f0";
                v90[2] = v88;
                v347 = InternalUtil.invokeMethodHandle();
                v347 = InternalUtil.spreadOf();
                v96 = NewGlobalRef(v347);
                // goto LABEL_177;
            }
            // goto LABEL_255;
            // label LABEL_254:
            NativeSupport.raw(a1);
            // goto LABEL_255;
        }
        v105 = NativeSupport.exceptionOccurred();
        // label LABEL_85:
        v107 = env;
        if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
            v126 = env;
            // label LABEL_100:
            v130 = NativeSupport.raw(a1, v105, Pl.class);
            // goto LABEL_136;
        }
        if (((int)(NativeSupport.raw(80648, v347))) != 0) {
            // goto LABEL_88;
        }
        if (Object.class == 0) {
            // goto LABEL_104;
        }
        if (lookup == 0) {
            // goto LABEL_104;
        }
        v132 = Object.lookup();
        // goto LABEL_104;
        v110 = env;
        if (Class.class == 0) {
            // goto LABEL_133;
        }
        v141 = NativeSupport.raw(a1, 3, Class.class, 0);
        v110 = env;
        // label LABEL_133:
        v125 = NativeSupport.raw(a1);
        // goto LABEL_134;
        NativeSupport.raw(a1, v141, 2, v144);
        if (methodType == 0) {
            // goto LABEL_104;
        }
        v148 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        // goto LABEL_104;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_104;
        }
        v150 = env;
        if (self.findStatic == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        v338 = NativeSupport.raw(a1, "a");
        v132.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        v155 = env;
        v156 = NativeSupport.raw(a1, 3, Class.class, 0, v338, v148);
        v155 = env;
        NativeSupport.raw(a1, v156, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_132;
        }
        v161 = env;
        if (Long.TYPE == 0) {
            v168 = NativeSupport.raw(a1);
            // goto LABEL_282;
        }
        v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v156[1] = v163;
        v156[2] = Long.TYPE;
        // label LABEL_132:
        // label LABEL_282:
        v126 = env;
        // goto LABEL_100;
        v155 = env;
        v317 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
        v317[0] = v132;
        v317[1] = "\u00f0";
        v317[2] = v167;
        v347 = InternalUtil.invokeMethodHandle();
        v347 = InternalUtil.spreadOf();
        v323 = NewGlobalRef(v347);
        v347 = sub_46EF4360ED20(a1, 80648, v323);
        // label LABEL_88:
        v110 = env;
        v111 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
        v111[0] = v168;
        v117 = Long.valueOf();
        v111[1] = v117;
        v118 = Long.valueOf();
        v111[2] = v118;
        v122 = InternalUtil.invokeSpread();
        v124 = env;
        if (NativeSupport.hasException()) {
            v125 = NativeSupport.raw(a1);
            // label LABEL_134:
            v61 = env;
            if (Pl.class == 0) {
                // goto LABEL_254;
            }
            v130 = NativeSupport.raw(a1, v125, Pl.class);
            // label LABEL_136:
            if (v130 != 0) {
                if (((int)(NativeSupport.raw(80649, v347))) != 0) {
                    // goto LABEL_138;
                }
                v187 = Object.lookup();
                return false;
                v189 = new Class[3];
                v189[0] = MethodHandles.Lookup.class;
                v189[1] = String.class;
                v189[2] = MethodType.class;
                v196 = MethodType.methodType();
                return false;
                v187.findStatic();
                return false;
                v201 = new Class[3];
                v204 = env;
                NativeSupport.raw(a1, v201, 0, Object.class);
                v201[1] = Long.TYPE;
                v201[2] = Long.TYPE;
                v212 = MethodType.methodType();
                v214 = new Object[3];
                v214[0] = v187;
                v214[1] = "\u00f0";
                v214[2] = v212;
                v347 = InternalUtil.invokeMethodHandle();
                v347 = InternalUtil.spreadOf();
                v96 = NewGlobalRef(v347);
                // goto LABEL_177;
            }
            // goto LABEL_255;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v122 != 0) {
                Throw(v122);
            } else {
                v313 = env;
                if (NullPointerException.class == 0) {
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_134;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_104:
        v125 = NativeSupport.exceptionOccurred();
        // goto LABEL_134;
        // goto LABEL_133;
        // goto LABEL_132;
        v168 = NativeSupport.raw(a1);
        // goto LABEL_282;
        // label LABEL_265:
        v182 = NativeSupport.exceptionOccurred();
        // label LABEL_148:
        v183 = env;
        // label LABEL_256:
        NativeSupport.raw(a1, v182);
        return false;
        // label LABEL_195:
        NativeSupport.raw(a1);
        // goto LABEL_255;
        v102 = env;
        // goto LABEL_85;
        if ((NativeSupport.raw(a1, self, v103)) != 0) {
            return false;
        }
        v136 = env;
        if (InternalUtil.h != 0) {
            v137 = NativeSupport.raw(a1, v134, InternalUtil.h);
            v136 = env;
            if ((NativeSupport.raw(a1, self, v137)) != 0) {
                return false;
            }
            // goto LABEL_16;
        }
        v220 = NativeSupport.raw(a1);
        v107 = env;
        if (Pl.class == 0) {
            // goto LABEL_195;
        }
        if ((NativeSupport.raw(a1, v220, Pl.class)) == 0) {
            v240 = env;
            // label LABEL_197:
            v244 = NativeSupport.raw(a1, v220, Pl.class);
            // goto LABEL_224;
        }
        if (((int)(NativeSupport.raw(80650, v347))) != 0) {
            // goto LABEL_184;
        }
        if (Object.class == 0) {
            // goto LABEL_201;
        }
        if (lookup == 0) {
            // goto LABEL_201;
        }
        v246 = Object.lookup();
        // goto LABEL_201;
        v224 = env;
        if (Class.class == 0) {
            // goto LABEL_221;
        }
        v248 = NativeSupport.raw(a1, 3, Class.class, 0);
        v224 = env;
        // label LABEL_221:
        v239 = NativeSupport.raw(a1);
        // goto LABEL_222;
        NativeSupport.raw(a1, v248, 2, v251);
        if (methodType == 0) {
            // goto LABEL_201;
        }
        v255 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_201;
        }
        // goto LABEL_201;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_201;
        }
        v257 = env;
        if (self.findStatic == 0) {
            v239 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        v342 = NativeSupport.raw(a1, "a");
        v246.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_201;
        }
        if (Pl.class == 0) {
            // goto LABEL_265;
        }
        v262 = env;
        v263 = NativeSupport.raw(a1, 3, Class.class, 0, v342, v255);
        v262 = env;
        NativeSupport.raw(a1, v263, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_220;
        }
        v268 = env;
        if (Long.TYPE == 0) {
            v275 = NativeSupport.raw(a1);
            // goto LABEL_293;
        }
        v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v263[1] = v270;
        v263[2] = Long.TYPE;
        // label LABEL_220:
        // label LABEL_293:
        v240 = env;
        // goto LABEL_197;
        v262 = env;
        v326 = NativeSupport.raw(a1, 3, Object.class, 0, v263);
        v326[0] = v246;
        v326[1] = "\u00f0";
        v326[2] = v274;
        v347 = InternalUtil.invokeMethodHandle();
        v347 = InternalUtil.spreadOf();
        v332 = NewGlobalRef(v347);
        v347 = sub_46EF4360ED20(a1, 80650, v332);
        // label LABEL_184:
        v224 = env;
        v225 = NativeSupport.raw(a1, 3, Object.class, 0);
        v225[0] = v275;
        v231 = Long.valueOf();
        v225[1] = v231;
        v232 = Long.valueOf();
        v225[2] = v232;
        v236 = InternalUtil.invokeSpread();
        v238 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v236 != 0) {
                Throw(v236);
            } else {
                v315 = env;
                if (NullPointerException.class == 0) {
                    v239 = NativeSupport.raw(a1);
                    // goto LABEL_222;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_201:
        v239 = NativeSupport.exceptionOccurred();
        // goto LABEL_222;
        // goto LABEL_221;
        // goto LABEL_220;
        v275 = NativeSupport.raw(a1);
        // goto LABEL_293;
    }

    // native EA: 0x46ef3b459970  (([Ljava/lang/Object;)[La/IR;)
    // lift confidence: high
    private static IR[] C(Object[] arg0) {
            long v4;

        v4 = new IR[5];
        if (v4 != 0) {
            v4[0] = IR.J;
            v4[1] = IR.d;
            v4[2] = IR.N;
            v4[3] = IR.h;
            v4[4] = IR.U;
        }
            return v4[4] = IR.U;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b459e00  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b459e10  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef3b45a5a0  ((JJ)I)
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
        if (IR.class == 0) {
            // goto LABEL_138;
        }
        if (IR.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (IR.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= IR.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (IR.c[0] != 0) {
            // goto LABEL_7;
        }
        if (IR.class == 0) {
            // goto LABEL_138;
        }
        if (IR.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (IR.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= IR.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((IR.b[0] != 0) && ((IR.b[0] instanceof String) != 0)) {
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
                    v62 = ((-48) + ((v5 >> 35) & 0x7F)) + ((((-48) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = IR.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (IR.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = IR.b[0].toCharArray();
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
                        if (IR.class == 0) {
                            break;
                        }
                        if (IR.c == 0) {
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
                        if (IR.c == 0) {
                            // goto LABEL_135;
                        }
                        IR.c[(int)v6] = v50;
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

    // native EA: 0x46ef3b45b460  (()V)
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
            Object[] v46 = new Object[4];
            Object[] v47 = new Object[6];
            Object[] v48 = new Object[11];

        if (((int)(NativeSupport.raw(80653, v41))) != 0) {
            if (IR.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0x2E00210041001C);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 80653, v14);
            if (IR.b != 0) {
                // label LABEL_7:
                IR.b[0] = v41;
                if (((int)(NativeSupport.raw(80654, v40))) != 0) {
                } else {
                    __rdtsc();
                    v16 = NativeSupport.newString(&0x160014002F0039);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 80654, v18);
                }
                IR.b[1] = v40;
                if (((int)(NativeSupport.raw(80655, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x2B0046001E001F);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 80655, v21);
                }
                IR.b[2] = v39;
                if (((int)(NativeSupport.raw(80656, v38))) != 0) {
                } else {
                    __rdtsc();
                    v22 = NativeSupport.newString(stack);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 80656, v24);
                }
                IR.b[3] = v38;
                if (((int)(NativeSupport.raw(80657, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 80657, v27);
                }
                IR.b[4] = v37;
                if (((int)(NativeSupport.raw(80658, v36))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v28 = NativeSupport.newString(stack);
                    v36 = v28.intern();
                    v30 = NewGlobalRef(v36);
                    v36 = sub_46EF4360ED20(env, 80658, v30);
                }
                IR.b[5] = v36;
                if (((int)(NativeSupport.raw(80659, v35))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 80659, v33);
                }
                IR.b[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef3b45bed0  ((JJ)Ljava/lang/Class;)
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

        v53 = IR.a(arg0);
        v54 = v53;
        if (IR.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= IR.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((IR.b[0] == 0) || (v15 = IR.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((IR.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (IR.class == 0) {
            // goto LABEL_41;
        }
        if (IR.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (IR.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, IR.class, IR.c);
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
        if (IR.class == 0) {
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
        if (IR.class == 0) {
            // goto LABEL_41;
        }
        if (IR.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, IR.class, IR.b);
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

    // native EA: 0x46ef3b45c6b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b45cb30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (IR.class == 0) {
            // goto LABEL_4;
        }
        if (IR.a == 0) {
            // goto LABEL_4;
        }
        v30 = IR.a(arg0);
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
                if (IR.class == 0) {
                    // goto LABEL_4;
                }
                if (IR.b == 0) {
                    // goto LABEL_4;
                }
                v30 = IR.b(v30);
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

    // native EA: 0x46ef3b45cf10  ((JJ)Ljava/lang/reflect/Field;)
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

        if (IR.class == 0) {
            // goto LABEL_4;
        }
        if (IR.a == 0) {
            // goto LABEL_4;
        }
        v150 = IR.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IR.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (IR.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= IR.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (IR.b[0] != 0) {
            v16 = IR.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (IR.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (IR.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < IR.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (IR.c[0] != 0) {
                        v150 = IR.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (IR.c[0] != 0) {
                            v150 = IR.c[0].substring(v151);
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
                            if (IR.class == 0) {
                                // goto LABEL_4;
                            }
                            if (IR.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = IR.b(v150);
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
                            if (IR.c[0] != 0) {
                                v150 = IR.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (IR.c[0] != 0) {
                                    v150 = IR.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (IR.c[0] != 0) {
                                        v150 = IR.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = IR.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (IR.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = IR.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (IR.b == 0) {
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
                                                if (IR.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                IR.b[(int)v151] = v124;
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
                                                        if (IR.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IR.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = IR.b(v150);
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
                                            if (IR.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = IR.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(80660, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 80660, v94);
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
                                                if (((int)(NativeSupport.raw(80661, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 80661, v148);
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
                                            if (IR.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = IR.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = IR.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (IR.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (IR.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = IR.b(&0x10EB837C01149);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = IR.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (IR.class == 0) {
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
        v108 = IR.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (IR.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = IR.b[0].getKey();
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

    // native EA: 0x46ef3b45ef20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b45f6a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (IR.class == 0) {
            // goto LABEL_4;
        }
        if (IR.a == 0) {
            // goto LABEL_4;
        }
        v37 = IR.a(arg0);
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
                if (IR.class == 0) {
                    // goto LABEL_4;
                }
                if (IR.b == 0) {
                    // goto LABEL_4;
                }
                v37 = IR.b(v37);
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

    // native EA: 0x46ef3b45fb00  ((JJ)Ljava/lang/reflect/Method;)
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

        if (IR.class == 0) {
            // goto LABEL_4;
        }
        if (IR.a == 0) {
            // goto LABEL_4;
        }
        v315 = IR.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IR.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (IR.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= IR.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((IR.b[0] == 0) || (v16 = IR.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = IR.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (IR.b[0] != 0) {
                v315 = IR.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (IR.class == 0) {
            // goto LABEL_4;
        }
        if (IR.b == 0) {
            // goto LABEL_4;
        }
        v315 = IR.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (IR.class == 0) {
                    // goto LABEL_4;
                }
                if (IR.b == 0) {
                    // goto LABEL_4;
                }
                v315 = IR.b(v315);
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
        if (IR.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (IR.a == 0) {
                // goto LABEL_4;
            }
            v315 = IR.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(80662, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 80662, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = IR.b(&0x10EB837C01149);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (IR.class == 0) {
                                // goto LABEL_4;
                            }
                            if (IR.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = IR.b(v315);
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
                        if (IR.b == 0) {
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
                        if (IR.b == 0) {
                            // goto LABEL_289;
                        }
                        IR.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(80663, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 80663, v172);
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
                        if (((int)(NativeSupport.raw(80664, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 80664, v197);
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
                        if (IR.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = IR.b[0].getName();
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
                        if (IR.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = IR.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(80665, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 80665, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (IR.class == 0) {
                            // goto LABEL_4;
                        }
                        if (IR.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = IR.b(&0x10EB837C01149);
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
            if (IR.class == 0) {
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

    // native EA: 0x46ef3b463020  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 207) {
            if ((((int)v138) != 36) && (((int)v138) != 117)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 222) || (((int)v138) == 208)) {
            // label LABEL_11:
            if (IR.class == 0) {
                // goto LABEL_22;
            }
            if (IR.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (IR.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, IR.class, IR.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (IR.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, IR.class, IR.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (IR.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, IR.class, IR.a, arg4);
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
                        case 117:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 208:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 222:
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
        if (IR.class == 0) {
            // goto LABEL_22;
        }
        if (IR.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, IR.class, IR.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (IR.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, IR.class, IR.b);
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
        if (IR.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, IR.class, IR.a, arg4);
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
                                if (v138 == 240) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 203) {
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
        if (((int)(NativeSupport.raw(80666, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 80666, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(80667, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 80667, v110);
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
        if (((int)(NativeSupport.raw(80668, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 80668, v113);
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

    // native EA: 0x46ef3b464e70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = IR.a(arg0);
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

    // native EA: 0x46ef3b465520  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (IR.class == 0) {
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
        if (IR.class == 0) {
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
        if (((int)(NativeSupport.raw(80669, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 80669, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(80670, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 80670, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(80671, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 80671, v79);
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
            super.<init>(v86, IR.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b4666d0  (()V)
    // lift confidence: low
    private static void _43887242279a5c5e37d53666dd5d83ae() {
            long v14;
            long v23;
            long v28;
            long v32;
            long v34;
            int v38;
            long v41;
            long v43;
            long v44;
            long v46;
            int v47;
            int v50;
            long v57;
            long v64;
            long v66;
            int v71;
            int v74;
            int v80;
            long v81;
            long v94;
            long v95;
            long v97;
            long v106;
            int v110;
            long v111;
            long v120;
            long v122;
            int v126;
            long v127;
            int v132;
            long v134;
            long v136;
            long v138;
            long v146;
            long v150;
            long v154;
            long v158;
            long v172;
            long v173;
            long v174;
            long v175;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            int v212;
            Object[] v213 = new Object[2];
            Object[] v215 = new Object[6];
            Object[] v217 = new Object[6];
            Object[] v219 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v172 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v172 == 0) {
            // goto LABEL_193;
        }
        v172 = v172.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.rf == 0) {
            // goto LABEL_4;
        }
        v172 = odd.rf(v172);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IR.class == 0) {
            // goto LABEL_4;
        }
        if (IR.a == 0) {
            // goto LABEL_4;
        }
        IR.a = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = IR.a ^ 0x408AB4B02505;
        v172 = (int)(((IR.a ^ 0x408AB4B02505) >> 32) >>> 32);
        v172 = 7;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v172 = new Object[(int)v172];
        if (v172 == 0) {
            // goto LABEL_4;
        }
        if (IR.b == 0) {
            // goto LABEL_4;
        }
        IR.b = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v172 = 7;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v172 = new String[(int)v172];
        if (v172 == 0) {
            // goto LABEL_4;
        }
        if (IR.c == 0) {
            // goto LABEL_4;
        }
        IR.c = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IR.a == 0) {
            // goto LABEL_4;
        }
        IR.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(80672, v188))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v188 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v188);
            v23 = sub_46EF4360ED20(env, 80672, v43);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v172 = Cipher.getInstance(v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v173 = (int)(((int)(v172 >>> 32)) >>> 32);
        v173 = 2;
        if (((int)(NativeSupport.raw(80673, v187))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v187 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v187);
            v28 = sub_46EF4360ED20(env, 80673, v46);
        }
        v174.m256i_i64[0] = v28;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v174.m256i_i64[0] = SecretKeyFactory.getInstance(v174);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v174.m256i_i32[2] = 8;
        v32 = new byte[8];
        v174.m256i_i64[1] = v32;
        if (v32 == 0) {
            // goto LABEL_4;
        }
        v174.m256i_i64[2] = v32;
        v174.m256i_i32[6] = 0;
        v34 = HIBYTE(IR.a);
        v175 = (int)(((int)(v34 >>> 32)) >>> 32);
        v175 = (byte)v34;
        if ((v174.m256i_i32[6] >= v32.length) || (v174.m256i_i32[6] < 0)) {
            // label LABEL_196:
            // label LABEL_194:
            // goto LABEL_4;
        }
        NativeSupport.setByteArrayRegion(v32, v174.m256i_u32[6], 1, v175);
        do {
            v174.m256i_i64[2] = v174.m256i_i64[1];
            v174.m256i_i32[6] = 1;
            v175 = (int)((byte)(((long)(v14 << 8)) >> 56));
            if (v174.m256i_i64[1] == 0) {
                // goto LABEL_193;
            }
            v50 = v174.m256i_i64[1].length;
            if ((v174.m256i_i32[6] >= v50) || (v174.m256i_i32[6] < 0)) {
                // goto LABEL_196;
            }
            NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
            if (0 < 0xFF) {
                v47 = 0 + 1;
            } else {
                v212 = *v174.m256i_i8;
                *v174.m256i_i8 = v212;
            }
            v174.m256i_i32[4] = ++v38;
            v174.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v174.m256i_i64[2] = new DESKeySpec();
        if (v174.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v174.m256i_u64[2]) = *(v174.m256i_u64[1]);
        v174.m256i_i64[1] = v174.m256i_i64[3];
        v174.m256i_i64[2] = v174.m256i_i64[3];
        v174.m256i_i64[3] = v174.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v174.m256i_i64[2] == 0) {
            // goto LABEL_193;
        }
        super.<init>(v174.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v174.m256i_i64[0] == 0) {
            // goto LABEL_193;
        }
        v174.m256i_i64[0] = v174.m256i_i64[0].generateSecret(v174.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v57 = new IvParameterSpec();
        v174.m256i_i64[1] = v57;
        if (v57 == 0) {
            // goto LABEL_4;
        }
        v174.m256i_i64[2] = v57;
        v174.m256i_i32[6] = 8;
        v174.m256i_i64[3] = new byte[8];
        if (v174.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v174.m256i_i64[2] == 0) {
            // goto LABEL_193;
        }
        super.<init>(v174.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v172 == 0) {
            // label LABEL_193:
            // goto LABEL_194;
        }
        v172.init(v173);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v172 = 5;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v64 = new String[(int)v172];
        if (v64 == 0) {
            // goto LABEL_4;
        }
        v172 = 0;
        if (((int)(NativeSupport.raw(80674, v186))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v134 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v186 = v134.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v136 = NewGlobalRef(v186);
            v66 = sub_46EF4360ED20(env, 80674, v136);
        }
        v172 = sub_46EF4360F510(env, v66);
        while (2) {
            v80 = (-1) + 1;
            v173 = (-1) + 1;
            v81 = (int)(((int)(v173 >>> 32)) >>> 32);
            v174.m256i_i32[2] = 8;
            v81 = (8 + (-1)) + 1;
            v174.m256i_i64[0] = v81;
            if (v66 != 0) {
                v172 = v66.substring(v173);
                while (1) {
                    v173 = -1;
                    if (((int)(NativeSupport.raw(80676, v184))) != 0) {
                    } else {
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
                        v184 = v95.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v97 = NewGlobalRef(v184);
                        v94 = sub_46EF4360ED20(env, 80676, v97);
                    }
                    v174.m256i_i64[0] = v94;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v172 == 0) {
                        // goto LABEL_193;
                    }
                    v173 = v172.getBytes(v174);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v174.m256i_i64[0] = v173;
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v172 == 0) {
                        // goto LABEL_193;
                    }
                    v173 = v172.doFinal(v174);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IR.class == 0) {
                        // goto LABEL_4;
                    }
                    if (IR.a == 0) {
                        // goto LABEL_4;
                    }
                    v173 = IR.a(v173);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    if (v173 == 0) {
                        // goto LABEL_193;
                    }
                    v173 = v173.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (0 >= 0xFF) {
                        v106 = v173;
                    } else {
                        v110 = 0 + 1;
                    }
                    v174.m256i_i32[0] = 0;
                    v174.m256i_i64[0] = v173;
                    if (((int)v106) != 0) {
                        break;
                    }
                    if (v64 == 0) {
                        // goto LABEL_193;
                    }
                    v64[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v172 = v80 + 8;
                    v173 = __PAIR64__((int)(v172 >>> 32), v172);
                    if ((v80 + 8) >= v172) {
                        v138 = new IR();
                        if (v138 != 0) {
                            v174.m256i_i64[0] = v64;
                            v174.m256i_i32[2] = 4;
                            if ((v174.m256i_i32[2] >= v64.length) || (v174.m256i_i32[2] < 0)) {
                                // goto LABEL_196;
                            }
                            v174.m256i_i64[0] = v64[0];
                            v174.m256i_i32[2] = 0;
                            if (v138 == 0) {
                                // goto LABEL_193;
                            }
                            super.<init>(v174);
                            IR.J = v138;
                            v146 = new IR();
                            if (v146 != 0) {
                                v174.m256i_i64[0] = v64;
                                v174.m256i_i32[2] = 2;
                                if ((v174.m256i_i32[2] >= v64.length) || (v174.m256i_i32[2] < 0)) {
                                    // goto LABEL_196;
                                }
                                v174.m256i_i64[0] = v64[0];
                                v174.m256i_i32[2] = 1;
                                if (v146 == 0) {
                                    // goto LABEL_193;
                                }
                                super.<init>(v174);
                                IR.d = v146;
                                v150 = new IR();
                                if (v150 != 0) {
                                    v174.m256i_i64[0] = v64;
                                    v174.m256i_i32[2] = 1;
                                    if ((v174.m256i_i32[2] >= v64.length) || (v174.m256i_i32[2] < 0)) {
                                        // goto LABEL_196;
                                    }
                                    v174.m256i_i64[0] = v64[0];
                                    v174.m256i_i32[2] = 2;
                                    if (v150 == 0) {
                                        // goto LABEL_193;
                                    }
                                    super.<init>(v174);
                                    IR.N = v150;
                                    v154 = new IR();
                                    if (v154 != 0) {
                                        v174.m256i_i64[0] = v64;
                                        v174.m256i_i32[2] = 0;
                                        if ((v174.m256i_i32[2] >= v64.length) || (v174.m256i_i32[2] < 0)) {
                                            // goto LABEL_196;
                                        }
                                        v174.m256i_i64[0] = v64[0];
                                        v174.m256i_i32[2] = 3;
                                        if (v154 == 0) {
                                            // goto LABEL_193;
                                        }
                                        super.<init>(v174);
                                        IR.h = v154;
                                        v158 = new IR();
                                        if (v158 != 0) {
                                            v174.m256i_i64[0] = v64;
                                            v174.m256i_i32[2] = 3;
                                            if ((v174.m256i_i32[2] >= v64.length) || (v174.m256i_i32[2] < 0)) {
                                                // goto LABEL_196;
                                            }
                                            v174.m256i_i64[0] = v64[0];
                                            v174.m256i_i32[2] = 4;
                                            if (v158 == 0) {
                                                // goto LABEL_193;
                                            }
                                            super.<init>(v174);
                                            IR.U = v158;
                                            v172 = 0;
                                            v172 = new Object[(int)v172];
                                            if (v172 != 0) {
                                                v172 = IR.C(v172);
                                                IR.s = v172;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        // goto LABEL_4;
                    }
                    v173 = v80 + 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v66 == 0) {
                        // goto LABEL_193;
                    }
                    v172 = v66.charAt(v173);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v110 != 255) {
                        ++v110;
                        // label LABEL_134:
                        // goto LABEL_135;
                    }
                    // label LABEL_135:
                    v126 = v172 + 1;
                    v173 = v172 + 1;
                    v127 = (int)(((int)(v173 >>> 32)) >>> 32);
                    v174.m256i_i32[2] = v172;
                    v127 = (v172 + v172) + 1;
                    v174.m256i_i64[0] = v127;
                    if (v66 == 0) {
                        // goto LABEL_193;
                    }
                    v172 = v66.substring(v173);
                    v74 = 0 + 1;
                    continue;
                    // goto LABEL_4;
                }
                if (v64 == 0) {
                    // goto LABEL_193;
                }
                v64[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    break;
                }
                v172 = v80 + 8;
                v173 = __PAIR64__((int)(v172 >>> 32), v172);
                if ((v80 + 8) < v172) {
                    v173 = v80 + 8;
                    if (v66 == 0) {
                        // goto LABEL_193;
                    }
                    v172 = v66.charAt(v173);
                    v132 = 0 + 1;
                    v71 = v110 + 1;
                    v74 = 0 + 1;
                    if (v110 == 255) {
                    }
                    continue;
                    break;
                }
                if (((int)(NativeSupport.raw(80675, v185))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v120 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        break;
                    }
                    if (self.intern == 0) {
                        break;
                    }
                    v185 = v120.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v122 = NewGlobalRef(v185);
                    v111 = sub_46EF4360ED20(env, 80675, v122);
                }
                v172 = sub_46EF4360F510(env, v111);
                if (NativeSupport.hasException()) {
                    break;
                }
                // goto LABEL_134;
                break;
            }
            // goto LABEL_193;
            break;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
