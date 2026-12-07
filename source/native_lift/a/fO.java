package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/fO
public class fO {

    private static int Q; // I
    private static int p; // I
    private static int b; // I
    private static int r; // I
    private Rx O; // La/Rx;
    private ST R; // La/ST;
    private ov D; // La/ov;
    private Tn c; // La/Tn;
    private cE N; // La/cE;
    private List t; // Ljava/util/List;
    private int V; // I
    private int n; // I
    private static long a; // J
    private static long[] d; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public fO(Rx arg0, ST arg1, ov arg2, Tn arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38a3ad30  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean n(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v32;
            long v38;
            long v40;
            long v43;
            long v49;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v72;
            long v76;
            long v80;
            long v83;
            long v85;
            long v87;
            long v94;
            long v99;
            long v102;
            long v110;
            long v112;
            long v118;
            long v122;
            long v124;
            long v127;
            long v128;
            long v134;
            long v137;
            long v139;
            long v141;
            long v142;
            long v143;
            byte v147;
            long v149;
            long v151;
            long v154;
            long v158;
            long v160;
            long v165;
            long v166;
            long v171;
            long v173;
            long v177;
            long v178;
            long v181;
            long v187;
            long v188;
            long v192;
            long v193;
            long v198;
            long v200;
            long v207;
            long v212;
            long v215;
            long v223;
            long v225;
            long v232;
            long v234;
            long v240;
            long v246;
            long v251;
            long v252;

        if (arg0 == 0) {
            // goto LABEL_166;
        }
        if (arg0.length <= 0) {
            // goto LABEL_167;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_167;
        }
        if (arg0[0] == 0) {
            // label LABEL_166:
            // label LABEL_167:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(52955, v252))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v49 = MethodType.methodType();
            v251 = v38.findStatic();
            return false;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "X";
            v63[2] = v61;
            v252 = InternalUtil.invokeMethodHandle();
            v252 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v252);
            v252 = sub_46EF4360ED20(a1, 52955, v69);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (v25 != 0) {
            // label LABEL_23:
            if (self == 0) {
                v27 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_73;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_72;
                }
            }
            if (fO.class == 0) {
                // goto LABEL_72;
            }
            v27 = env;
            v28 = NativeSupport.raw(a1, self, self.N);
            v27 = env;
            v32 = NativeSupport.raw(a1, cE.class, cE.P);
            v27 = env;
            NativeSupport.raw(a1, v28, v32);
            return false;
            // goto LABEL_73;
            // label LABEL_72:
            v80 = NativeSupport.exceptionOccurred();
            // goto LABEL_74;
            // label LABEL_73:
            v80 = NativeSupport.raw(a1);
            // label LABEL_74:
            v83 = env;
            if ((NativeSupport.raw(a1, v80, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(52959, v252))) == 0) {
                    v85 = Object.lookup();
                    return false;
                    v87 = new Class[3];
                    v87[0] = MethodHandles.Lookup.class;
                    v87[1] = String.class;
                    v87[2] = MethodType.class;
                    v94 = MethodType.methodType();
                    return false;
                    v85.findStatic();
                    return false;
                    v99 = new Class[3];
                    v102 = env;
                    NativeSupport.raw(a1, v99, 0, Object.class);
                    v99[1] = Long.TYPE;
                    v99[2] = Long.TYPE;
                    v110 = MethodType.methodType();
                    v112 = new Object[3];
                    v112[0] = v85;
                    v112[1] = "X";
                    v112[2] = v110;
                    v252 = InternalUtil.invokeMethodHandle();
                    v252 = InternalUtil.spreadOf();
                    v118 = NewGlobalRef(v252);
                    // label LABEL_201:
                    v252 = sub_46EF4360ED20(a1, 52959, v118);
                    // goto LABEL_155;
                }
                // goto LABEL_155;
            }
            // label LABEL_171:
            v193 = env;
            // goto LABEL_172;
            // label LABEL_170:
            NativeSupport.raw(a1);
            // goto LABEL_171;
        }
        // goto LABEL_222;
        v71 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_108;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_222:
        v71 = env;
        if (self.N == 0) {
            // goto LABEL_108;
        }
        v72 = NativeSupport.raw(a1, self, self.N);
        v71 = env;
        v76 = NativeSupport.raw(a1, cE.class, cE.T);
        v71 = env;
        if ((NativeSupport.raw(a1, v72, v76)) != 0) {
            return false;
        }
        // goto LABEL_23;
        // goto LABEL_109;
        // label LABEL_108:
        // label LABEL_109:
        v122 = NativeSupport.raw(a1);
        // goto LABEL_110;
        v122 = NativeSupport.exceptionOccurred();
        // label LABEL_110:
        v124 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_171;
        }
        if ((NativeSupport.raw(a1, v122, Pl.class)) == 0) {
            v143 = env;
            // label LABEL_126:
            v147 = NativeSupport.raw(a1, v122, Pl.class);
            // goto LABEL_153;
        }
        if (((int)(NativeSupport.raw(52956, v252))) != 0) {
            // goto LABEL_113;
        }
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        if (lookup == 0) {
            // goto LABEL_130;
        }
        v149 = Object.lookup();
        // goto LABEL_130;
        v127 = env;
        if (Class.class == 0) {
            // goto LABEL_150;
        }
        v151 = NativeSupport.raw(a1, 3, Class.class, 0);
        v127 = env;
        // label LABEL_150:
        v142 = NativeSupport.raw(a1);
        // goto LABEL_151;
        NativeSupport.raw(a1, v151, 2, v154);
        if (methodType == 0) {
            // goto LABEL_130;
        }
        v158 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        // goto LABEL_130;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_130;
        }
        v160 = env;
        if (self.findStatic == 0) {
            v142 = NativeSupport.raw(a1);
            // goto LABEL_151;
        }
        v246 = NativeSupport.raw(a1, aBxes);
        v149.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if (Pl.class == 0) {
            v192 = NativeSupport.exceptionOccurred();
            // goto LABEL_165;
        }
        v165 = env;
        if (Class.class == 0) {
            // goto LABEL_218;
        }
        v166 = NativeSupport.raw(a1, 3, Class.class, 0, v246, v158);
        v165 = env;
        if (Object.class == 0) {
            // goto LABEL_218;
        }
        NativeSupport.raw(a1, v166, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_149;
        }
        v171 = env;
        if (Long.TYPE == 0) {
            v178 = NativeSupport.raw(a1);
            // goto LABEL_219;
        }
        v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v166[1] = v173;
        v166[2] = Long.TYPE;
        // label LABEL_149:
        // label LABEL_219:
        v143 = env;
        // goto LABEL_126;
        v165 = env;
        if (Object.class == 0) {
            // label LABEL_218:
            v178 = NativeSupport.raw(a1);
            // goto LABEL_219;
        }
        v234 = NativeSupport.raw(a1, 3, Object.class, 0, v166);
        v234[0] = v149;
        v234[1] = "X";
        v234[2] = v177;
        if (InternalUtil.class == 0) {
            // goto LABEL_149;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_149;
        }
        v252 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_149;
        }
        v252 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v240 = NewGlobalRef(v252);
        v252 = sub_46EF4360ED20(a1, 52956, v240);
        // label LABEL_113:
        v127 = env;
        if (Object.class == 0) {
            // goto LABEL_150;
        }
        v128 = NativeSupport.raw(a1, 3, Object.class, 0, v15);
        v128[0] = v178;
        if (Long.class == 0) {
            // goto LABEL_130;
        }
        if (Long.class == 0) {
            // goto LABEL_130;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_130;
        }
        v134 = Long.valueOf();
        v128[1] = v134;
        // label LABEL_130:
        v142 = NativeSupport.exceptionOccurred();
        // goto LABEL_151;
        v139 = v137.method();
        v141 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v139 != 0) {
                Throw(v139);
            } else {
                v232 = env;
                if (NullPointerException.class == 0) {
                    v142 = NativeSupport.raw(a1);
                    // goto LABEL_151;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_130;
        v142 = NativeSupport.raw(a1);
        // label LABEL_151:
        v83 = env;
        if (Pl.class == 0) {
            // goto LABEL_170;
        }
        v147 = NativeSupport.raw(a1, v142, Pl.class);
        // label LABEL_153:
        if (v147 == 0) {
            // goto LABEL_171;
        }
        if (((int)(NativeSupport.raw(52957, v252))) == 0) {
            v198 = Object.lookup();
            return false;
            v200 = new Class[3];
            v200[0] = MethodHandles.Lookup.class;
            v200[1] = String.class;
            v200[2] = MethodType.class;
            v207 = MethodType.methodType();
            return false;
            v198.findStatic();
            return false;
            v212 = new Class[3];
            v215 = env;
            NativeSupport.raw(a1, v212, 0, Object.class);
            v212[1] = Long.TYPE;
            v212[2] = Long.TYPE;
            v223 = MethodType.methodType();
            v225 = new Object[3];
            v225[0] = v198;
            v225[1] = "X";
            v225[2] = v223;
            v252 = InternalUtil.invokeMethodHandle();
            v252 = InternalUtil.spreadOf();
            v118 = NewGlobalRef(v252);
            // goto LABEL_201;
        }
        // label LABEL_155:
        v181 = new Object[3];
        v181[0] = v142;
        v187 = Long.valueOf();
        v181[1] = v187;
        v188 = Long.valueOf();
        v181[2] = v188;
        v192 = InternalUtil.invokeSpread();
        if (v192 != 0) {
            // label LABEL_165:
            v193 = env;
            // label LABEL_172:
            NativeSupport.raw(a1, v192);
            return false;
        }
        // goto LABEL_166;
    }

    // native EA: 0x46ef38a3d530  (([Ljava/lang/Object;)La/tM;)
    // lift confidence: low
     tM p(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallObjectMethodA x2, CallStaticObjectMethodA x5, CallVoidMethodA x1, ExceptionCheck x161, ExceptionClear x23, ExceptionOccurred x57, GetArrayLength x6, GetIntField x1, GetObjectArrayElement x6, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x31, IsInstanceOf x32, IsSameObject x2, NewGlobalRef x13, NewObjectArray x57, NewStringUTF x26, SetIntField x2, SetObje
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef38a46e50  (([Ljava/lang/Object;)La/tM;)
    // lift confidence: low
     tM d(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x5, ExceptionCheck x269, ExceptionClear x34, ExceptionOccurred x72, GetArrayLength x5, GetObjectArrayElement x5, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x56, IsInstanceOf x36, NewGlobalRef x23, NewObjectArray x94, NewStringUTF x46, PopLocalFrame x3, SetObjectArr
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef38a57b60  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean F(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            long v32;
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
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v87;
            long v88;
            long v93;
            long v95;
            long v97;
            long v104;
            long v111;
            long v112;
            long v117;
            long v120;
            long v122;
            long v128;
            long v131;
            long v137;
            long v138;
            long v142;
            byte v144;
            int v145;
            long v152;
            long v155;
            long v160;
            long v164;
            long v170;
            long v173;
            long v175;
            long v181;
            long v183;
            long v188;
            long v190;
            long v192;
            long v193;
            long v199;
            long v200;
            long v204;
            long v206;
            long v207;
            long v209;
            long v212;
            long v215;
            long v219;
            long v221;
            long v226;
            long v227;
            long v232;
            long v234;
            long v238;
            long v240;
            long v243;
            long v249;
            long v250;
            long v254;
            long v257;
            long v259;
            long v266;
            long v271;
            long v274;
            long v282;
            long v284;
            long v290;
            long v291;
            long v293;
            long v299;
            long v301;
            long v305;
            long v311;
            long v312;
            long v317;
            long v318;

        if (arg0 == 0) {
            // goto LABEL_246;
        }
        if (arg0.length <= 0) {
            // goto LABEL_247;
        }
        if (Long.class == 0) {
            // goto LABEL_249;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_140:
            // goto LABEL_247;
        }
        if (Long.class == 0) {
            // goto LABEL_249;
        }
        if (self.longValue == 0) {
            // goto LABEL_249;
        }
        if (arg0[0] == 0) {
            // label LABEL_246:
            // label LABEL_247:
            // goto LABEL_249;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(52989, v311))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_249;
            }
            if (lookup == 0) {
                // goto LABEL_249;
            }
            v312 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            // goto LABEL_249;
            if (Class.class == 0) {
                // goto LABEL_249;
            }
            v152 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_249;
            }
            v155 = env;
            NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_249;
            }
            v152[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_249;
            }
            v152[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_249;
            }
            v160 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_249;
            }
            if (self.findStatic == 0) {
                // goto LABEL_249;
            }
            v312 = v312.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            // goto LABEL_249;
            if (Class.class == 0) {
                // goto LABEL_249;
            }
            v164 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_249;
            }
            v170 = GetStaticObjectField(Long.class);
            v164[0] = v170;
            v164[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_249;
            }
            v173 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (Object.class == 0) {
                // goto LABEL_249;
            }
            v175 = new Object[3];
            v175[0] = v312;
            v175[1] = "X";
            v175[2] = v173;
            if (InternalUtil.class == 0) {
                // goto LABEL_249;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_249;
            }
            v311 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_249;
            }
            v311 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v181 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 52989, v181);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ fO.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (self.t != 0) {
            v32 = self.t.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if (Iterator.class == 0) {
                // goto LABEL_249;
            }
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_249;
                }
                if (v32 == 0) {
                    // goto LABEL_246;
                }
                v35 = v32.hasNext();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                if (v35 == 0) {
                    // goto LABEL_171;
                }
                if (self.next == 0) {
                    // goto LABEL_249;
                }
                v37 = v32.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                if (wX.class == 0) {
                    // goto LABEL_249;
                }
                v40 = env;
                if ((NativeSupport.raw(a1, v37, wX.class)) == 0) {
                    // goto LABEL_140;
                }
                if (arg0 == 0) {
                    // goto LABEL_177;
                }
                if (arg0.length <= 1) {
                    // goto LABEL_177;
                }
                v43 = env;
                if (bf.class == 0) {
                    // goto LABEL_200;
                }
                if ((NativeSupport.raw(a1, arg0[1], bf.class)) == 0) {
                    break;
                }
                if (((int)(NativeSupport.raw(52991, v311))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_179;
                    }
                    if (lookup == 0) {
                        // goto LABEL_179;
                    }
                    v45 = Object.lookup();
                    // goto LABEL_179;
                    v47 = env;
                    if (Class.class == 0) {
                        // goto LABEL_170;
                    }
                    v48 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v47 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
                    v47 = env;
                    if (String.class == 0) {
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, v48, 1, String.class);
                    v47 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, v48, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_179;
                    }
                    v55 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_179;
                    }
                    // goto LABEL_179;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_179;
                    }
                    v57 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_223;
                    }
                    v301 = NativeSupport.raw(a1, aBxes);
                    v317 = v45.findStatic();
                    // goto LABEL_179;
                    v47 = env;
                    if (Class.class == 0) {
                        // goto LABEL_170;
                    }
                    v61 = NativeSupport.raw(a1, 4, Class.class, 0, v301, v55);
                    v47 = env;
                    if (Object.class == 0) {
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, v61, 0, Object.class);
                    v61[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_179;
                    }
                    v43 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_200;
                    }
                    v68 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v61[2] = v68;
                    v61[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_179;
                    }
                    v71 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_179;
                    }
                    v47 = env;
                    if (Object.class == 0) {
                        // goto LABEL_170;
                    }
                    v73 = NativeSupport.raw(a1, 3, Object.class, 0, v61);
                    v73[0] = v45;
                    v73[1] = "i";
                    v73[2] = v71;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_179;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_179;
                    }
                    v311 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_179;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_179;
                    }
                    v311 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_179;
                    }
                    v79 = NewGlobalRef(v311);
                    v311 = sub_46EF4360ED20(a1, 52991, v79);
                }
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_170;
                }
                v81 = NativeSupport.raw(a1, 4, Object.class, 0);
                v81[0] = arg0[1];
                v81[1] = v37;
                if (Long.class == 0) {
                    // goto LABEL_179;
                }
                if (Long.class == 0) {
                    // goto LABEL_179;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_179;
                }
                v87 = Long.valueOf();
                v81[2] = v87;
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                v88 = Long.valueOf();
                v81[3] = v88;
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_179;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_179;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_179;
                }
                v318 = InternalUtil.invokeSpread();
                v93 = env;
                if (NativeSupport.hasException()) {
                    v183 = NativeSupport.raw(a1);
                    // goto LABEL_180;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_179;
                }
                if (((int)(NativeSupport.raw(52992, v311))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_179;
                    }
                    if (lookup == 0) {
                        // goto LABEL_179;
                    }
                    v95 = Object.lookup();
                    // goto LABEL_179;
                    v47 = env;
                    if (Class.class == 0) {
                        // goto LABEL_170;
                    }
                    v97 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v47 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
                    v47 = env;
                    if (String.class == 0) {
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, v97, 1, String.class);
                    v47 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_170;
                    }
                    NativeSupport.raw(a1, v97, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_179;
                    }
                    v104 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_179;
                    }
                    // goto LABEL_179;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_179;
                    }
                    v57 = env;
                    if (self.findStatic == 0) {
                        // label LABEL_223:
                        v183 = NativeSupport.raw(a1);
                        // goto LABEL_180;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v317 = v95.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_179;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_179;
                    }
                    v43 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_200;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v47 = env;
                    // label LABEL_170:
                    v183 = NativeSupport.raw(a1);
                    // goto LABEL_180;
                    NativeSupport.raw(a1, v111, 0, v112);
                    if (Long.class == 0) {
                        // goto LABEL_179;
                    }
                    v43 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_200;
                    }
                    v117 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v111[1] = v117;
                    v111[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_179;
                    }
                    v120 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_179;
                    }
                    v47 = env;
                    if (Object.class == 0) {
                        // goto LABEL_170;
                    }
                    v122 = NativeSupport.raw(a1, 3, Object.class, 0, v111, v104);
                    v122[0] = v95;
                    v122[1] = "i";
                    v122[2] = v120;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_179;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_179;
                    }
                    v311 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_179;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_179;
                    }
                    v311 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_179;
                    }
                    v128 = NewGlobalRef(v311);
                    v311 = sub_46EF4360ED20(a1, 52992, v128);
                }
                v47 = env;
                if (Object.class == 0) {
                    // goto LABEL_170;
                }
                v131 = NativeSupport.raw(a1, 3, Object.class, 0, v81);
                v131[0] = v318;
                if (Long.class == 0) {
                    // goto LABEL_179;
                }
                if (Long.class == 0) {
                    // goto LABEL_179;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_179;
                }
                v137 = Long.valueOf();
                v131[1] = v137;
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                v138 = Long.valueOf();
                v131[2] = v138;
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_179;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_179;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_179;
                }
                v142 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_179;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_179;
                }
                v144 = v142.booleanValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                if (v23 <= 0) {
                    if ((v28 != 0) || (v144 != 0)) {
                        // label LABEL_171:
                        if (0 != 0) {
                            // goto LABEL_250;
                        }
                        return false;
                    }
                } else {
                    if ((v28 != 0) || (v144 != 0)) {
                        // goto LABEL_171;
                    }
                }
                if (0 >= 0xFF) {
                } else {
                    v145 = 0 + 1;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_249;
                }
            }
            // label LABEL_177:
            v43 = env;
            if (ClassCastException.class != 0) {
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // label LABEL_179:
                v183 = NativeSupport.exceptionOccurred();
            } else {
                // label LABEL_200:
                v183 = NativeSupport.raw(a1);
            }
            // label LABEL_180:
            v190 = env;
            if (Pl.class == 0) {
                // goto LABEL_252;
            }
            if ((NativeSupport.raw(a1, v183, Pl.class)) == 0) {
                // goto LABEL_253;
            }
            if (((int)(NativeSupport.raw(52994, v311))) != 0) {
                // label LABEL_183:
                v192 = env;
                v193 = NativeSupport.raw(a1, 3, Object.class, 0);
                v193[0] = v183;
                v199 = Long.valueOf();
                v193[1] = v199;
                v200 = Long.valueOf();
                v193[2] = v200;
                v204 = InternalUtil.invokeSpread();
                v206 = env;
                if (NativeSupport.hasException()) {
                    v207 = NativeSupport.raw(a1);
                    // goto LABEL_232;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v204 != 0) {
                        Throw(v204);
                    } else {
                        v240 = env;
                        if (NullPointerException.class == 0) {
                            v207 = NativeSupport.raw(a1);
                            // label LABEL_232:
                            v190 = env;
                            if ((NativeSupport.raw(a1, v207, Pl.class)) != 0) {
                                // goto LABEL_234;
                            }
                            // label LABEL_253:
                            Throw(v207);
                            // goto LABEL_249;
                            // label LABEL_252:
                            NativeSupport.raw(a1);
                            // goto LABEL_253;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_231:
                v207 = NativeSupport.exceptionOccurred();
                // goto LABEL_232;
                // goto LABEL_221;
            }
            if (Object.class == 0) {
                // goto LABEL_231;
            }
            if (lookup == 0) {
                // goto LABEL_231;
            }
            v209 = Object.lookup();
            // goto LABEL_231;
            v192 = env;
            if (Class.class == 0) {
                // goto LABEL_221;
            }
            v212 = NativeSupport.raw(a1, 3, Class.class, 0);
            v192 = env;
            // label LABEL_221:
            v207 = NativeSupport.raw(a1);
            // goto LABEL_232;
            NativeSupport.raw(a1, v212, 2, v215);
            if (methodType == 0) {
                // goto LABEL_231;
            }
            v219 = Object.methodType();
            // goto LABEL_231;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_231;
            }
            v221 = env;
            if (self.findStatic == 0) {
                v207 = NativeSupport.raw(a1);
                // goto LABEL_232;
            }
            v305 = NativeSupport.raw(a1, aBxes);
            v209.findStatic();
            if (Pl.class == 0) {
                v254 = NativeSupport.exceptionOccurred();
                // label LABEL_245:
                Throw(v254);
                // goto LABEL_249;
            }
            v226 = env;
            v227 = NativeSupport.raw(a1, 3, Class.class, 0, v305, v219);
            v226 = env;
            NativeSupport.raw(a1, v227, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_284;
            }
            v232 = env;
            if (Long.TYPE == 0) {
                v291 = NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v227[1] = v234;
            v227[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // label LABEL_284:
                v291 = NativeSupport.exceptionOccurred();
                // goto LABEL_294;
            }
            v238 = Object.methodType();
            if (NativeSupport.hasException()) {
                // label LABEL_219:
                v188 = NativeSupport.exceptionOccurred();
                if ((v188 instanceof Pl) == 0) {
                    // goto LABEL_253;
                }
                // goto LABEL_234;
            }
            v226 = env;
            v293 = NativeSupport.raw(a1, 3, Object.class, 0, v227);
            v293[0] = v209;
            v293[1] = "X";
            v293[2] = v238;
            v311 = InternalUtil.invokeMethodHandle();
            v311 = InternalUtil.spreadOf();
            v299 = NewGlobalRef(v311);
            v311 = sub_46EF4360ED20(a1, 52994, v299);
            // goto LABEL_183;
            // goto LABEL_219;
            v291 = NativeSupport.raw(a1);
            // label LABEL_294:
            if ((v291 instanceof Pl) != 0) {
                // goto LABEL_234;
            }
            // goto LABEL_253;
            v188 = NativeSupport.exceptionOccurred();
            v190 = env;
            if (Pl.class == 0) {
                // goto LABEL_252;
            }
            if ((NativeSupport.raw(a1, v188, Pl.class)) == 0) {
                // goto LABEL_253;
            }
            // label LABEL_234:
            if (((int)(NativeSupport.raw(52995, v311))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_249;
                }
                if (lookup == 0) {
                    // goto LABEL_249;
                }
                v257 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                // goto LABEL_249;
                if (Class.class == 0) {
                    // goto LABEL_249;
                }
                v259 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_249;
                }
                v259[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_249;
                }
                v259[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_249;
                }
                v259[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_249;
                }
                v266 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                // goto LABEL_249;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_249;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_249;
                }
                v257.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                // goto LABEL_249;
                if (Class.class == 0) {
                    // goto LABEL_249;
                }
                v271 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_249;
                }
                v274 = env;
                NativeSupport.raw(a1, v271, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_249;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_249;
                }
                v271[1] = Long.TYPE;
                v271[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_249;
                }
                v282 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                if (Object.class == 0) {
                    // goto LABEL_249;
                }
                v284 = new Object[3];
                v284[0] = v257;
                v284[1] = "X";
                v284[2] = v282;
                if (InternalUtil.class == 0) {
                    // goto LABEL_249;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_249;
                }
                v311 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_249;
                }
                v311 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_249;
                }
                v290 = NewGlobalRef(v311);
                v311 = sub_46EF4360ED20(a1, 52995, v290);
            }
            v243 = new Object[3];
            v243[0] = v188;
            v249 = Long.valueOf();
            v243[1] = v249;
            v250 = Long.valueOf();
            v243[2] = v250;
            v254 = InternalUtil.invokeSpread();
            if (v254 == 0) {
                // goto LABEL_246;
            }
            // goto LABEL_245;
            // goto LABEL_249;
        }
        // goto LABEL_246;
        // label LABEL_249:
        if (0 != 0) {
            // label LABEL_250:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef38a5b140  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void A(Object[] arg0) {
            byte v8;
            long v23;
            long v27;
            long v31;
            long v35;
            int v37;
            long v40;
            long v44;
            long v48;
            long v52;
            int v54;
            long v63;
            long v65;
            long v71;
            long v80;
            long v88;
            long v90;
            long v96;
            long v99;
            long v101;
            long v108;
            long v117;
            long v124;
            long v126;
            long v132;
            long v138;

        if (arg0 == 0) {
            // goto LABEL_65;
        }
        if (arg0.length <= 0) {
            // goto LABEL_65;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_65:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_67;
        }
        arg0[0].longValue();
        if (self == 0) {
        }
        self.N = cE.u;
        if (self == 0) {
        }
        if (self.t != 0) {
            self.t.clear();
            if (((int)(NativeSupport.raw(52996, v138))) == 0) {
                v63 = Object.lookup();
                return;
                v65 = new Class[3];
                v65[0] = MethodHandles.Lookup.class;
                v65[1] = String.class;
                v65[2] = MethodType.class;
                v71 = MethodType.methodType();
                return;
                v63.findStatic();
                v80 = new Class[2];
                v80[0] = Integer.TYPE;
                v80[1] = Long.TYPE;
                v88 = MethodType.methodType();
                v90 = new Object[3];
                v90[0] = v63;
                v90[1] = "n";
                v90[2] = v88;
                v138 = InternalUtil.invokeMethodHandle();
                v138 = InternalUtil.spreadOf();
                v96 = NewGlobalRef(v138);
                v138 = sub_46EF4360ED20(env, 52996, v96);
            }
            v23 = new Object[2];
            v27 = Integer.valueOf();
            v23[0] = v27;
            v31 = Long.valueOf();
            v23[1] = v31;
            v35 = InternalUtil.invokeSpread();
            v37 = v35.intValue();
            self.V = v37;
            if (((int)(NativeSupport.raw(52997, v138))) == 0) {
                v99 = Object.lookup();
                return;
                v101 = new Class[3];
                v101[0] = MethodHandles.Lookup.class;
                v101[1] = String.class;
                v101[2] = MethodType.class;
                v108 = MethodType.methodType();
                return;
                v99.findStatic();
                v117 = new Class[2];
                v117[0] = Integer.TYPE;
                v117[1] = Long.TYPE;
                v124 = MethodType.methodType();
                v126 = new Object[3];
                v126[0] = v99;
                v126[1] = "n";
                v126[2] = v124;
                v138 = InternalUtil.invokeMethodHandle();
                v138 = InternalUtil.spreadOf();
                v132 = NewGlobalRef(v138);
                v138 = sub_46EF4360ED20(env, 52997, v132);
            }
            v40 = new Object[2];
            v44 = Integer.valueOf();
            v40[0] = v44;
            v48 = Long.valueOf();
            v40[1] = v48;
            v52 = InternalUtil.invokeSpread();
            v54 = v52.intValue();
            self.n = v54;
        } else {
            // label LABEL_67:
        }
    }

    // native EA: 0x46ef38a5ca70  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void y(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallIntMethodA x1, CallStaticObjectMethodA x4, ExceptionCheck x220, ExceptionClear x25, ExceptionOccurred x51, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x25, NewGlobalRef x19, NewObjectArray x79, NewStringUTF x38, SetObjectArrayElement x236, SetObjectField x2, Throw x10, ThrowNew x14
        return;
    }

    // native EA: 0x46ef38a68eb0  (([Ljava/lang/Object;)La/tM;)
    // lift confidence: low
    private tM v(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x2, ExceptionCheck x251, ExceptionClear x29, ExceptionOccurred x66, GetArrayLength x4, GetObjectArrayElement x4, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x57, IsInstanceOf x31, NewGlobalRef x22, NewObjectArray x88, NewStringUTF x44, PopLocalFrame x2, SetIntField x2, SetObjectArrayElem
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef38a786c0  (([Ljava/lang/Object;)La/tM;)
    // lift confidence: low
    private tM Y(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x4, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x5, ExceptionCheck x368, ExceptionClear x42, ExceptionOccurred x92, GetArrayLength x5, GetObjectArrayElement x5, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x81, IsInstanceOf x46, NewGlobalRef x32, NewObjectArray x130, NewStringUTF x64, PopLocalFrame x2, SetIntField x1, SetObjectArrayEle
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef38a8ea60  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean f(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v34;
            long v35;
            long v38;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v54;
            long v56;
            long v59;
            long v65;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v88;
            long v90;
            long v93;
            long v97;
            long v99;
            long v105;
            long v106;
            long v111;
            long v113;
            long v116;
            long v117;
            long v121;
            long v122;
            long v128;
            long v129;
            long v133;
            long v135;
            long v136;
            long v139;
            long v142;
            long v146;
            long v148;
            long v154;
            long v155;
            long v160;
            long v162;
            long v165;
            long v166;
            long v169;
            long v170;
            long v176;
            long v177;
            long v181;
            long v183;
            long v184;
            long v186;
            long v193;
            long v195;
            long v201;
            long v202;
            long v207;
            long v209;
            long v212;
            long v213;
            long v217;
            long v222;
            long v223;
            long v227;
            long v228;
            long v231;
            long v233;
            long v240;
            long v245;
            long v254;
            long v256;
            long v262;
            long v264;
            byte v274;
            long v281;
            long v282;
            long v284;
            long v287;
            long v289;
            long v293;
            long v297;
            long v302;
            long v308;
            long v312;
            long v318;
            long v324;
            long v330;
            long v335;
            long v337;
            long v339;
            long v343;
            Object[] v344 = new Object[4];
            long v345;
            long v347;

        if (arg0 == 0) {
            // goto LABEL_263;
        }
        if (arg0.length <= 0) {
            // goto LABEL_264;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_265:
            // label LABEL_266:
            // label LABEL_267:
            return false;
        }
        if (arg0[0] == 0) {
            // goto LABEL_263;
        }
        v11 = arg0[0].longValue();
        v15 = fO.a ^ v11;
        if (((int)(NativeSupport.raw(53035, v345))) == 0) {
            v54 = Object.lookup();
            return false;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v65 = MethodType.methodType();
            v347 = v54.findStatic();
            return false;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "X";
            v79[2] = v77;
            v345 = InternalUtil.invokeMethodHandle();
            v345 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v345);
            v345 = sub_46EF4360ED20(a1, 53035, v85);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (Object.class == 0) {
            // goto LABEL_29;
        }
        // goto LABEL_29;
        if (Long.class == 0) {
            // goto LABEL_29;
        }
        if (Long.class == 0) {
            // goto LABEL_29;
        }
        v33 = env;
        if (Long.valueOf == 0) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_30;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        v34 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x18F3F2D29484[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_29;
        }
        if (fO.class == 0) {
            // goto LABEL_29;
        }
        if (self.n == 0) {
            // goto LABEL_29;
        }
        if (self == 0) {
            v264 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_29;
            v35 = NativeSupport.raw(a1);
            // label LABEL_30:
            v38 = env;
            if (Pl.class == 0) {
                // goto LABEL_200;
            }
            if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
                // goto LABEL_201;
            }
            if (((int)(NativeSupport.raw(53037, v345))) != 0) {
                // label LABEL_33:
                v40 = env;
                v41 = NativeSupport.raw(a1, 3, Object.class, 0);
                v41[0] = v35;
                v47 = Long.valueOf();
                v41[1] = v47;
                v48 = Long.valueOf();
                v41[2] = v48;
                v52 = InternalUtil.invokeSpread();
                if (v52 != 0) {
                    Throw();
                } else {
                    v287 = env;
                    if (NullPointerException.class == 0) {
                        v88 = NativeSupport.raw(a1);
                        // goto LABEL_97;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_75;
                // goto LABEL_96;
            }
            // label LABEL_75:
            v88 = NativeSupport.exceptionOccurred();
            // label LABEL_97:
            v38 = env;
            if (Pl.class == 0) {
                // goto LABEL_200;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                // goto LABEL_201;
            }
            // label LABEL_99:
            // goto LABEL_100;
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_96;
            }
            v90 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            // label LABEL_96:
            v88 = NativeSupport.raw(a1);
            // goto LABEL_97;
            NativeSupport.raw(a1, v90, 2, v93);
            if (methodType == 0) {
                // goto LABEL_75;
            }
            v97 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            // goto LABEL_75;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_75;
            }
            v99 = env;
            if (self.findStatic == 0) {
                v88 = NativeSupport.raw(a1);
                // goto LABEL_97;
            }
            v335 = NativeSupport.raw(a1, aBxes);
            v87.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            if (Pl.class == 0) {
                // goto LABEL_283;
            }
            v105 = env;
            v106 = NativeSupport.raw(a1, 3, Class.class, 0, v335, v97);
            v105 = env;
            NativeSupport.raw(a1, v106, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_95;
            }
            v111 = env;
            if (Long.TYPE == 0) {
                v117 = NativeSupport.raw(a1);
                // goto LABEL_322;
            }
            v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v106[1] = v113;
            v106[2] = Long.TYPE;
            // label LABEL_95:
            // label LABEL_322:
            if ((v117 instanceof Pl) == 0) {
                // goto LABEL_352;
            }
            // label LABEL_100:
            if (((int)(NativeSupport.raw(53039, v345))) != 0) {
                // goto LABEL_101;
            }
            // label LABEL_117:
            v136 = NativeSupport.exceptionOccurred();
            // label LABEL_144:
            v38 = env;
            if (Pl.class == 0) {
                // goto LABEL_200;
            }
            if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
                // goto LABEL_201;
            }
            // goto LABEL_146;
            v121 = env;
            if (Class.class == 0) {
                // goto LABEL_143;
            }
            v139 = NativeSupport.raw(a1, 3, Class.class, 0);
            v121 = env;
            // label LABEL_143:
            v136 = NativeSupport.raw(a1);
            // goto LABEL_144;
            NativeSupport.raw(a1, v139, 2, v142);
            if (methodType == 0) {
                // goto LABEL_117;
            }
            v146 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            // goto LABEL_117;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_117;
            }
            v148 = env;
            if (self.findStatic == 0) {
                v136 = NativeSupport.raw(a1);
                // goto LABEL_144;
            }
            v337 = NativeSupport.raw(a1, aBxes);
            v135.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v154 = env;
            v155 = NativeSupport.raw(a1, 3, Class.class, 0, v337, v146);
            v154 = env;
            NativeSupport.raw(a1, v155, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_142;
            }
            v160 = env;
            if (Long.TYPE == 0) {
                v166 = NativeSupport.raw(a1);
                // goto LABEL_333;
            }
            v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v155[1] = v162;
            v155[2] = Long.TYPE;
            // label LABEL_142:
            // label LABEL_333:
            if ((v166 instanceof Pl) == 0) {
                // goto LABEL_352;
            }
            // label LABEL_147:
            if (((int)(NativeSupport.raw(53041, v345))) != 0) {
                // goto LABEL_148;
            }
            if (Object.class == 0) {
                // goto LABEL_164;
            }
            if (lookup == 0) {
                // goto LABEL_164;
            }
            v183 = Object.lookup();
            // goto LABEL_164;
            v169 = env;
            if (Class.class == 0) {
                // goto LABEL_184;
            }
            v186 = NativeSupport.raw(a1, 3, Class.class, 0);
            v169 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, v186, 0, MethodHandles.Lookup.class);
            v169 = env;
            if (String.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, v186, 1, String.class);
            v169 = env;
            if (MethodType.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, v186, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_164;
            }
            v193 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            // goto LABEL_164;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_164;
            }
            v195 = env;
            if (self.findStatic == 0) {
                v184 = NativeSupport.raw(a1);
                // goto LABEL_185;
            }
            v339 = NativeSupport.raw(a1, aBxes);
            v183.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            v201 = env;
            v202 = NativeSupport.raw(a1, 3, Class.class, 0, v339, v193);
            v201 = env;
            NativeSupport.raw(a1, v202, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_183:
                v213 = NativeSupport.exceptionOccurred();
                // goto LABEL_350;
            }
            v207 = env;
            if (Long.TYPE == 0) {
                v213 = NativeSupport.raw(a1);
                // goto LABEL_350;
            }
            v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v202[1] = v209;
            v202[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_183;
            }
            v212 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            v201 = env;
            v324 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
            v324[0] = v183;
            v324[1] = "X";
            v324[2] = v212;
            v345 = InternalUtil.invokeMethodHandle();
            v345 = InternalUtil.spreadOf();
            v330 = NewGlobalRef(v345);
            v345 = sub_46EF4360ED20(a1, 53041, v330);
            // label LABEL_148:
            v169 = env;
            v170 = NativeSupport.raw(a1, 3, Object.class, 0);
            v170[0] = v166;
            if (Long.class == 0) {
                // goto LABEL_164;
            }
            if (Long.class == 0) {
                // goto LABEL_164;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_164;
            }
            v176 = Long.valueOf();
            v170[1] = v176;
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            v177 = Long.valueOf();
            v170[2] = v177;
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_164;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_164;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_164;
            }
            v181 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (v181 != 0) {
                Throw();
                // goto LABEL_164;
            }
            v297 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_164;
            // goto LABEL_338;
            // label LABEL_184:
            v184 = NativeSupport.raw(a1);
            // goto LABEL_185;
            // goto LABEL_183;
            v213 = NativeSupport.raw(a1);
            // label LABEL_350:
            if ((v213 instanceof Pl) != 0) {
                // label LABEL_188:
                if (((int)(NativeSupport.raw(53044, v345))) == 0) {
                    v231 = Object.lookup();
                    return false;
                    v233 = new Class[3];
                    v233[0] = MethodHandles.Lookup.class;
                    v233[1] = String.class;
                    v233[2] = MethodType.class;
                    v240 = MethodType.methodType();
                    return false;
                    v231.findStatic();
                    return false;
                    v245 = new Class[3];
                    v245[0] = Object.class;
                    v245[1] = Long.TYPE;
                    v245[2] = Long.TYPE;
                    v254 = MethodType.methodType();
                    v256 = new Object[3];
                    v256[0] = v231;
                    v256[1] = "X";
                    v256[2] = v254;
                    v345 = InternalUtil.invokeMethodHandle();
                    v345 = InternalUtil.spreadOf();
                    v262 = NewGlobalRef(v345);
                    v345 = sub_46EF4360ED20(a1, 53044, v262);
                }
                v217 = new Object[3];
                v217[0] = v213;
                v222 = Long.valueOf();
                v217[1] = v222;
                v223 = Long.valueOf();
                v217[2] = v223;
                v227 = InternalUtil.invokeSpread();
                if (v227 != 0) {
                    v228 = env;
                    // label LABEL_202:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_263:
                // goto LABEL_267;
            }
            // label LABEL_352:
            v228 = env;
            // goto LABEL_202;
            // goto LABEL_283;
            v154 = env;
            v312 = NativeSupport.raw(a1, 3, Object.class, 0, v155);
            v312[0] = v135;
            v312[1] = "X";
            v312[2] = v165;
            v345 = InternalUtil.invokeMethodHandle();
            v345 = InternalUtil.spreadOf();
            v318 = NewGlobalRef(v345);
            v345 = sub_46EF4360ED20(a1, 53039, v318);
            // label LABEL_101:
            v121 = env;
            v122 = NativeSupport.raw(a1, 3, Object.class, 0);
            v122[0] = v227;
            v128 = Long.valueOf();
            v122[1] = v128;
            v129 = Long.valueOf();
            v122[2] = v129;
            v133 = InternalUtil.invokeSpread();
            if (v133 != 0) {
                Throw();
            } else {
                v289 = env;
                if (NullPointerException.class == 0) {
                    v136 = NativeSupport.raw(a1);
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_117;
            // goto LABEL_143;
            // goto LABEL_142;
            v166 = NativeSupport.raw(a1);
            // goto LABEL_333;
            // label LABEL_283:
            NativeSupport.exceptionOccurred();
            // goto LABEL_284;
            v105 = env;
            v302 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
            v302[0] = v87;
            v302[1] = "X";
            v302[2] = v116;
            v345 = InternalUtil.invokeMethodHandle();
            v345 = InternalUtil.spreadOf();
            v308 = NewGlobalRef(v345);
            v345 = sub_46EF4360ED20(a1, 53037, v308);
            // goto LABEL_33;
            // goto LABEL_95;
            v117 = NativeSupport.raw(a1);
            // goto LABEL_322;
        }
        v343 = v133.n(0xFEFAB8389E9D6D1A);
        if (NativeSupport.hasException()) {
            // label LABEL_29:
            v35 = NativeSupport.exceptionOccurred();
            // goto LABEL_30;
        }
        if (v27 != 0) {
            return false;
        }
        if (((int)v343) == 0) {
            // goto LABEL_241;
        }
        if (self == 0) {
            v281 = env;
            if (NullPointerException.class == 0) {
                v282 = NativeSupport.raw(a1);
                // label LABEL_273:
                v284 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_284:
                    // goto LABEL_201;
                }
                if ((NativeSupport.raw(a1, v282, Pl.class)) == 0) {
                    if ((v282 instanceof Pl) == 0) {
                        // goto LABEL_201;
                    }
                    // label LABEL_146:
                    // goto LABEL_147;
                }
                // goto LABEL_99;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_272;
            }
        }
        // label LABEL_272:
        v282 = NativeSupport.exceptionOccurred();
        // goto LABEL_273;
        if (v15 > 0) {
            if (((int)v282) < 4) {
                // label LABEL_241:
                if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
                    // goto LABEL_264;
                }
                if ((arg0[3] instanceof Cm) != 0) {
                    if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
                        // goto LABEL_264;
                    }
                    if ((arg0[1] instanceof il) != 0) {
                        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
                            // goto LABEL_264;
                        }
                        if ((arg0[2] instanceof tt) != 0) {
                            if ((((int)4) < arg0.length) && (((int)4) >= 0)) {
                                v274 = arg0[4] instanceof List;
                                if (v274 != 0) {
                                    if (arg0[3] != 0) {
                                        v343 = arg0[3].a(arg0[1], arg0[2], arg0[4]);
                                        return false;
                                        // goto LABEL_291;
                                    }
                                    // goto LABEL_263;
                                }
                                // goto LABEL_265;
                            }
                            // label LABEL_264:
                            // goto LABEL_267;
                        }
                    }
                }
                // goto LABEL_266;
            }
            if (cE.class == 0) {
                // goto LABEL_164;
            }
            if (cE.class == 0) {
                // goto LABEL_164;
            }
            v297 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            // label LABEL_302:
            self.N = NativeSupport.raw(a1, cE.class, cE.l);
            return false;
            // goto LABEL_164;
            v297 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_302;
            // label LABEL_164:
            v184 = NativeSupport.exceptionOccurred();
            // goto LABEL_185;
            // label LABEL_338:
            v184 = NativeSupport.raw(a1);
            // label LABEL_185:
            v38 = env;
            if ((NativeSupport.raw(a1, v184, Pl.class)) != 0) {
                // goto LABEL_188;
            }
            // label LABEL_201:
            v228 = env;
            // goto LABEL_202;
            // label LABEL_200:
            NativeSupport.raw(a1);
            // goto LABEL_201;
        }
        if (((int)v184) == 0) {
            return false;
        }
        // label LABEL_291:
        ++LODWORD(v344[0]);
        v293 = (int)self.V;
        if (self == 0) {
            v293 = (int)self.V;
        }
        self.V = v293;
    }

    private List m(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static boolean m(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef38a92690  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean V(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x162, ExceptionClear x19, ExceptionOccurred x51, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x36, IsInstanceOf x21, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetObjectArrayElement x196, Throw x4, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef38a9bec0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean A(Object[] arg0) {
            byte v14;
            long v21;
            long v26;
            long v27;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v47;
            long v53;
            long v54;
            long v58;
            long v60;
            long v61;
            long v64;
            long v67;
            long v72;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v96;
            long v99;
            long v104;
            long v107;
            long v110;
            long v119;
            long v121;
            long v125;
            long v127;
            long v128;
            long v134;
            long v135;
            long v139;
            byte v141;
            long v143;
            long v144;
            long v150;
            long v151;
            long v156;
            long v160;
            long v163;
            long v166;
            long v170;
            long v174;
            long v180;
            long v182;
            long v185;
            long v187;
            long v193;
            long v196;
            long v202;
            long v203;
            long v209;
            long v211;
            long v213;
            long v219;
            long v221;
            long v225;
            long v230;
            long v231;
            long v235;
            long v237;
            long v243;
            long v245;
            long v251;
            long v253;
            long v257;
            long v259;
            long v264;
            long v268;
            long v270;
            long v275;
            long v278;
            long v281;
            long v287;
            long v288;
            long v292;
            long v294;
            long v295;
            byte v299;
            long v301;
            long v303;
            long v310;
            long v316;
            long v317;
            long v322;
            long v325;
            long v328;
            long v330;
            long v336;
            long v339;
            long v345;
            long v346;
            long v350;
            long v353;
            long v355;
            long v358;
            long v361;
            long v369;
            long v375;
            long v378;
            long v380;
            long v386;
            long v388;
            long v390;
            long v392;
            long v399;
            long v404;
            long v407;
            long v415;
            long v417;
            long v423;
            long v429;
            long v435;
            long v439;
            long v445;
            long v449;
            long v451;
            long v457;
            long v460;
            long v466;
            long v467;
            long v471;
            long v472;
            long v477;
            long v479;
            long v486;
            long v491;
            long v494;
            long v502;
            long v504;
            long v511;
            long v519;
            long v521;
            long v524;
            long v528;
            long v535;
            long v536;
            long v537;
            long v538;
            long v539;

        if (arg0 == 0) {
            // goto LABEL_410;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_411;
        }
        if ((arg0[1] instanceof bf) == 0) {
            // goto LABEL_52;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof wX) == 0) {
            // label LABEL_52:
            // label LABEL_53:
            // goto LABEL_411;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v14 = arg0[0] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_53;
        }
        if (arg0[0] == 0) {
            // label LABEL_410:
            // label LABEL_411:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(53098, v535))) == 0) {
            v536 = Object.lookup();
            return false;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            v536 = v536.findStatic();
            return false;
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v536;
            v87[1] = "X";
            v87[2] = v85;
            v535 = InternalUtil.invokeMethodHandle();
            v535 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v535);
            v535 = sub_46EF4360ED20(a1, 53098, v93);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(53100, v535))) == 0) {
            v536 = Object.lookup();
            return false;
            v96 = new Class[3];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
            v96[1] = String.class;
            v96[2] = MethodType.class;
            v104 = MethodType.methodType();
            return false;
            v538 = v536.findStatic();
            v107 = new Class[4];
            v107[0] = Object.class;
            v110 = env;
            NativeSupport.raw(a1, v107, 1, Object.class);
            v107[2] = Long.TYPE;
            v107[3] = Long.TYPE;
            v119 = MethodType.methodType();
            v121 = new Object[3];
            v121[0] = v536;
            v121[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v121[2] = v119;
            v535 = InternalUtil.invokeMethodHandle();
            v535 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v535);
            v535 = sub_46EF4360ED20(a1, 53100, v125);
        }
        v33 = new Object[4];
        v33[0] = arg0[1];
        v33[1] = arg0[2];
        v38 = Long.valueOf();
        v33[2] = v38;
        v39 = Long.valueOf();
        v33[3] = v39;
        v43 = InternalUtil.invokeSpread();
        if (v31 != 0) {
            // label LABEL_40:
            if (((int)(NativeSupport.raw(53111, v535))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_179;
                }
                if (lookup == 0) {
                    // goto LABEL_179;
                }
                v209 = Object.lookup();
                // goto LABEL_179;
                v46 = env;
                if (Class.class == 0) {
                    // goto LABEL_330;
                }
                v213 = NativeSupport.raw(a1, 3, Class.class, 0);
                v46 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_330;
                }
                NativeSupport.raw(a1, v213, 0, MethodHandles.Lookup.class);
                v46 = env;
                if (String.class == 0) {
                    // goto LABEL_330;
                }
                NativeSupport.raw(a1, v213, 1, String.class);
                v46 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_330;
                }
                NativeSupport.raw(a1, v213, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_179;
                }
                v219 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                // goto LABEL_179;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_179;
                }
                v221 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_362;
                }
                v521 = NativeSupport.raw(a1, aBxes);
                v209.findStatic();
                // goto LABEL_179;
                v46 = env;
                if (Class.class == 0) {
                    // goto LABEL_330;
                }
                v225 = NativeSupport.raw(a1, 3, Class.class, 0, v521, v219);
                v46 = env;
                if (Object.class == 0) {
                    // goto LABEL_330;
                }
                NativeSupport.raw(a1, v225, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_179;
                }
                v230 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_452:
                    v61 = NativeSupport.raw(a1);
                    // label LABEL_331:
                    v388 = env;
                    if ((NativeSupport.raw(a1, v61, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(53116, v535))) == 0) {
                            v390 = Object.lookup();
                            return false;
                            v392 = new Class[3];
                            v392[0] = MethodHandles.Lookup.class;
                            v392[1] = String.class;
                            v392[2] = MethodType.class;
                            v399 = MethodType.methodType();
                            return false;
                            v390.findStatic();
                            return false;
                            v404 = new Class[3];
                            v407 = env;
                            NativeSupport.raw(a1, v404, 0, Object.class);
                            v404[1] = Long.TYPE;
                            v404[2] = Long.TYPE;
                            v415 = MethodType.methodType();
                            v417 = new Object[3];
                            v417[0] = v390;
                            v417[1] = "X";
                            v417[2] = v415;
                            v535 = InternalUtil.invokeMethodHandle();
                            v535 = InternalUtil.spreadOf();
                            v423 = NewGlobalRef(v535);
                            // label LABEL_445:
                            v535 = sub_46EF4360ED20(a1, 53116, v423);
                            // goto LABEL_399;
                        }
                        // goto LABEL_399;
                    }
                    // label LABEL_415:
                    v472 = env;
                    // goto LABEL_416;
                    // label LABEL_414:
                    NativeSupport.raw(a1);
                    // goto LABEL_415;
                }
                v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                Long.TYPE[1] = v231;
                Long.TYPE[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_179;
                }
                v235 = MethodType.class.method();
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                v46 = env;
                if (Object.class == 0) {
                    // goto LABEL_330;
                }
                v237 = NativeSupport.raw(a1, 3, Object.class, 0, Long.TYPE);
                v237[0] = v209;
                v237[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v237[2] = v235;
                if (InternalUtil.class == 0) {
                    // goto LABEL_179;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_179;
                }
                v535 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_179;
                }
                v535 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_179;
                }
                v243 = NewGlobalRef(v535);
                v535 = sub_46EF4360ED20(a1, 53111, v243);
            }
            v46 = env;
            if (Object.class == 0) {
                // goto LABEL_330;
            }
            v47 = NativeSupport.raw(a1, 3, Object.class, 0);
            v47[0] = v43;
            if (Long.class == 0) {
                // goto LABEL_179;
            }
            if (Long.class == 0) {
                // goto LABEL_179;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_179;
            }
            v53 = Long.valueOf();
            v47[1] = v53;
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            v54 = Long.valueOf();
            v47[2] = v54;
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_179;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_179;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_179;
            }
            v58 = InternalUtil.invokeSpread();
            v60 = env;
            if (NativeSupport.hasException()) {
                v61 = NativeSupport.raw(a1);
                // goto LABEL_331;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_179;
            }
            if (((int)(NativeSupport.raw(53113, v535))) != 0) {
                // label LABEL_284:
                v46 = env;
                v339 = NativeSupport.raw(a1, 3, Object.class, 0, v47);
                v339[0] = v58;
                v345 = Long.valueOf();
                v339[1] = v345;
                v346 = Long.valueOf();
                v339[2] = v346;
                v350 = InternalUtil.invokeSpread();
                v350.booleanValue();
                return false;
                // goto LABEL_179;
                // goto LABEL_330;
            }
            // label LABEL_179:
            v61 = NativeSupport.exceptionOccurred();
            // goto LABEL_331;
            v46 = env;
            if (Class.class == 0) {
                // goto LABEL_330;
            }
            v355 = NativeSupport.raw(a1, 3, Class.class, 0);
            v46 = env;
            // label LABEL_330:
            v61 = NativeSupport.raw(a1);
            // goto LABEL_331;
            NativeSupport.raw(a1, v355, 2, v358);
            if (methodType == 0) {
                // goto LABEL_179;
            }
            v361 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            v221 = env;
            NativeSupport.raw(a1, aBxes);
            v536 = v353.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Boolean.class == 0) {
                // goto LABEL_179;
            }
            v230 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v46 = env;
            if (Class.class == 0) {
                // goto LABEL_330;
            }
            v369 = NativeSupport.raw(a1, 3, Class.class, 0);
            v46 = env;
            if (Object.class == 0) {
                // goto LABEL_330;
            }
            NativeSupport.raw(a1, v369, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_179;
            }
            v230 = env;
            v375 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v369[1] = v375;
            v369[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v378 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            v46 = env;
            v380 = NativeSupport.raw(a1, 3, Object.class, 0, v369, v361);
            v380[0] = v353;
            v380[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v380[2] = v378;
            v535 = InternalUtil.invokeMethodHandle();
            v535 = InternalUtil.spreadOf();
            v386 = NewGlobalRef(v535);
            v535 = sub_46EF4360ED20(a1, 53113, v386);
            // goto LABEL_284;
            // goto LABEL_179;
            // goto LABEL_330;
            // goto LABEL_452;
            // label LABEL_362:
            v61 = NativeSupport.raw(a1);
            // goto LABEL_331;
        }
        if (((int)(NativeSupport.raw(53101, v535))) != 0) {
            // goto LABEL_109;
        }
        if (Object.class == 0) {
            // goto LABEL_183;
        }
        if (lookup == 0) {
            // goto LABEL_183;
        }
        v536 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (CallSite.class == 0) {
            // goto LABEL_183;
        }
        v127 = env;
        if (Class.class == 0) {
            // goto LABEL_235;
        }
        v245 = NativeSupport.raw(a1, 3, Class.class, 0);
        v127 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_235;
        }
        NativeSupport.raw(a1, v245, 0, MethodHandles.Lookup.class);
        v127 = env;
        if (String.class == 0) {
            // goto LABEL_235;
        }
        NativeSupport.raw(a1, v245, 1, String.class);
        v127 = env;
        if (MethodType.class == 0) {
            // goto LABEL_235;
        }
        NativeSupport.raw(a1, v245, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_183;
        }
        v251 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (fO.class == 0) {
            // goto LABEL_183;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_183;
        }
        v253 = env;
        if (self.findStatic == 0) {
            v211 = NativeSupport.raw(a1);
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, aBxes);
        v538 = v536.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (Boolean.class == 0) {
            // goto LABEL_183;
        }
        v257 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_447;
        }
        v539 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v127 = env;
        if (Class.class == 0) {
            // goto LABEL_235;
        }
        v259 = NativeSupport.raw(a1, 3, Class.class, 0);
        v127 = env;
        if (Object.class == 0) {
            // goto LABEL_235;
        }
        NativeSupport.raw(a1, v259, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_183:
            v211 = NativeSupport.exceptionOccurred();
            // goto LABEL_236;
        }
        v257 = env;
        if (Long.TYPE == 0) {
            // label LABEL_447:
            v211 = NativeSupport.raw(a1);
            // label LABEL_236:
            v278 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_415;
            }
            if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
                v295 = env;
                // label LABEL_252:
                v299 = NativeSupport.raw(a1, v211, Pl.class);
                // goto LABEL_397;
            }
            if (((int)(NativeSupport.raw(53103, v535))) != 0) {
                // goto LABEL_239;
            }
            if (Object.class == 0) {
                // goto LABEL_256;
            }
            if (lookup == 0) {
                // goto LABEL_256;
            }
            v301 = Object.lookup();
            // goto LABEL_256;
            v143 = env;
            if (Class.class == 0) {
                // goto LABEL_394;
            }
            v303 = NativeSupport.raw(a1, 3, Class.class, 0);
            v143 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_394;
            }
            NativeSupport.raw(a1, v303, 0, MethodHandles.Lookup.class);
            v143 = env;
            if (String.class == 0) {
                // goto LABEL_394;
            }
            NativeSupport.raw(a1, v303, 1, String.class);
            v143 = env;
            if (MethodType.class == 0) {
                // goto LABEL_394;
            }
            NativeSupport.raw(a1, v303, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_256;
            }
            v310 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            // goto LABEL_256;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_256;
            }
            v170 = env;
            if (self.findStatic == 0) {
                // goto LABEL_446;
            }
            v524 = NativeSupport.raw(a1, aBxes);
            v301.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (Pl.class == 0) {
                v471 = NativeSupport.exceptionOccurred();
                // goto LABEL_409;
            }
            v316 = env;
            v317 = NativeSupport.raw(a1, 3, Class.class, 0, v524, v310);
            v316 = env;
            NativeSupport.raw(a1, v317, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_281;
            }
            v322 = env;
            if (Long.TYPE == 0) {
                v336 = NativeSupport.raw(a1);
                // goto LABEL_451;
            }
            v325 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v317[1] = v325;
            v317[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_281;
            }
            v328 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_281;
            }
            v316 = env;
            v330 = NativeSupport.raw(a1, 3, Object.class, 0, v317);
            v330[0] = v301;
            v330[1] = "X";
            v330[2] = v328;
            v535 = InternalUtil.invokeMethodHandle();
            v535 = InternalUtil.spreadOf();
            v511 = NewGlobalRef(v535);
            v535 = sub_46EF4360ED20(a1, 53103, v511);
            // label LABEL_239:
            v143 = env;
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            v281 = NativeSupport.raw(a1, 3, Object.class, 0);
            v281[0] = v211;
            v287 = Long.valueOf();
            v281[1] = v287;
            v288 = Long.valueOf();
            v281[2] = v288;
            v292 = InternalUtil.invokeSpread();
            v156 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v292 != 0) {
                    Throw(v292);
                } else {
                    v180 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_448;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_256:
            v294 = NativeSupport.exceptionOccurred();
            // goto LABEL_395;
            // label LABEL_281:
            v336 = NativeSupport.exceptionOccurred();
            // label LABEL_451:
            v295 = env;
            // goto LABEL_252;
            v336 = NativeSupport.raw(a1);
            // goto LABEL_451;
        }
        v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v259[1] = v264;
        v259[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_183;
        }
        v268 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        v127 = env;
        if (Object.class == 0) {
            // goto LABEL_235;
        }
        v270 = NativeSupport.raw(a1, 3, Object.class, 0, v259, v251);
        v270[0] = Pl.class;
        v270[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
        v270[2] = v268;
        if (InternalUtil.class == 0) {
            // goto LABEL_183;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_183;
        }
        v535 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_183;
        }
        v535 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        v275 = NewGlobalRef(v535);
        v535 = sub_46EF4360ED20(a1, 53101, v275);
        // label LABEL_109:
        v127 = env;
        if (Object.class == 0) {
            // label LABEL_235:
            v211 = NativeSupport.raw(a1);
            // goto LABEL_236;
        }
        v128 = NativeSupport.raw(a1, 3, Object.class, 0, v33);
        v128[0] = v43;
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_183;
        }
        v134 = Long.valueOf();
        v128[1] = v134;
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        v135 = Long.valueOf();
        v128[2] = v135;
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_183;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_183;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_183;
        }
        v139 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (Boolean.class == 0) {
            // goto LABEL_183;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_183;
        }
        v141 = v139.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (v141 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(53106, v535))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_256;
            }
            if (lookup == 0) {
                // goto LABEL_256;
            }
            v536 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (CallSite.class == 0) {
                // goto LABEL_256;
            }
            v143 = env;
            if (Class.class == 0) {
                // goto LABEL_394;
            }
            v429 = NativeSupport.raw(a1, 3, Class.class, 0);
            v143 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_394;
            }
            NativeSupport.raw(a1, v429, 0, MethodHandles.Lookup.class);
            v143 = env;
            if (String.class == 0) {
                // goto LABEL_394;
            }
            NativeSupport.raw(a1, v429, 1, String.class);
            v143 = env;
            if (MethodType.class == 0) {
                // goto LABEL_394;
            }
            NativeSupport.raw(a1, v429, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_256;
            }
            v435 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (fO.class == 0) {
                // goto LABEL_256;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_256;
            }
            v170 = env;
            if (self.findStatic == 0) {
                // goto LABEL_446;
            }
            v528 = NativeSupport.raw(a1, aBxes);
            v537 = v536.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (wX.class == 0) {
                // goto LABEL_256;
            }
            v143 = env;
            if (Class.class == 0) {
                // goto LABEL_394;
            }
            v439 = NativeSupport.raw(a1, 3, Class.class, 0, v528, v435);
            v143 = env;
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            NativeSupport.raw(a1, v439, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_256;
            }
            v180 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_448;
            }
            v445 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v439[1] = v445;
            v439[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_256;
            }
            v449 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            v143 = env;
            if (Object.class == 0) {
                // goto LABEL_394;
            }
            v451 = NativeSupport.raw(a1, 3, Object.class, 0, v439);
            v451[0] = v536;
            v451[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v451[2] = v449;
            if (InternalUtil.class == 0) {
                // goto LABEL_256;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_256;
            }
            v535 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_256;
            }
            v535 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_256;
            }
            v457 = NewGlobalRef(v535);
            v535 = sub_46EF4360ED20(a1, 53106, v457);
        }
        v143 = env;
        if (Object.class == 0) {
            // goto LABEL_394;
        }
        v144 = NativeSupport.raw(a1, 3, Object.class, 0);
        v144[0] = arg0[2];
        if (Long.class == 0) {
            // goto LABEL_256;
        }
        if (Long.class == 0) {
            // goto LABEL_256;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_256;
        }
        v150 = Long.valueOf();
        v144[1] = v150;
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        v151 = Long.valueOf();
        v144[2] = v151;
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_256;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_256;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_256;
        }
        v536 = InternalUtil.invokeSpread();
        v156 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_256;
        }
        if (((int)(NativeSupport.raw(53107, v535))) != 0) {
            // goto LABEL_164;
        }
        if (Object.class == 0) {
            // goto LABEL_256;
        }
        if (lookup == 0) {
            // goto LABEL_256;
        }
        v537 = Object.lookup();
        // goto LABEL_256;
        v143 = env;
        if (Class.class == 0) {
            // goto LABEL_394;
        }
        v160 = NativeSupport.raw(a1, 3, Class.class, 0);
        v143 = env;
        // label LABEL_394:
        v294 = NativeSupport.raw(a1);
        // goto LABEL_395;
        NativeSupport.raw(a1, v160, 2, v163);
        if (methodType == 0) {
            // goto LABEL_256;
        }
        v166 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (fO.class == 0) {
            // goto LABEL_256;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_256;
        }
        v170 = env;
        if (self.findStatic == 0) {
            // label LABEL_446:
            v294 = NativeSupport.raw(a1);
            // goto LABEL_395;
        }
        v519 = NativeSupport.raw(a1, aBxes);
        v537 = v537.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (i9.class == 0) {
            // goto LABEL_256;
        }
        v143 = env;
        if (Class.class == 0) {
            // goto LABEL_394;
        }
        v174 = NativeSupport.raw(a1, 4, Class.class, 0, v519, v166);
        v143 = env;
        if (Object.class == 0) {
            // goto LABEL_394;
        }
        NativeSupport.raw(a1, v174, 0, Object.class);
        v174[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_256;
        }
        v180 = env;
        if (Long.TYPE == 0) {
            // label LABEL_448:
            v294 = NativeSupport.raw(a1);
            // goto LABEL_395;
        }
        v182 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v174[2] = v182;
        v174[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_256;
        }
        v185 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        v143 = env;
        if (Object.class == 0) {
            // goto LABEL_394;
        }
        v187 = NativeSupport.raw(a1, 3, Object.class, 0, v174);
        v187[0] = v537;
        v187[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
        v187[2] = v185;
        if (InternalUtil.class == 0) {
            // goto LABEL_256;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_256;
        }
        v535 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_256;
        }
        v535 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        v193 = NewGlobalRef(v535);
        v535 = sub_46EF4360ED20(a1, 53107, v193);
        // label LABEL_164:
        v143 = env;
        if (Object.class == 0) {
            // goto LABEL_394;
        }
        v196 = NativeSupport.raw(a1, 4, Object.class, 0, v144);
        v196[0] = arg0[1];
        v196[1] = v536;
        if (Long.class == 0) {
            // goto LABEL_256;
        }
        if (Long.class == 0) {
            // goto LABEL_256;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_256;
        }
        v202 = Long.valueOf();
        v196[2] = v202;
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        v203 = Long.valueOf();
        v196[3] = v203;
        if (NativeSupport.hasException()) {
            // goto LABEL_256;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_256;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_256;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_256;
        }
        v43 = InternalUtil.invokeSpread();
        v156 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            // goto LABEL_40;
        }
        // goto LABEL_256;
        // label LABEL_249:
        v294 = NativeSupport.raw(a1);
        // label LABEL_395:
        v388 = env;
        if (Pl.class == 0) {
            // goto LABEL_414;
        }
        v299 = NativeSupport.raw(a1, v294, Pl.class);
        // label LABEL_397:
        if (v299 == 0) {
            // goto LABEL_415;
        }
        if (((int)(NativeSupport.raw(53109, v535))) == 0) {
            v477 = Object.lookup();
            return false;
            v479 = new Class[3];
            v479[0] = MethodHandles.Lookup.class;
            v479[1] = String.class;
            v479[2] = MethodType.class;
            v486 = MethodType.methodType();
            return false;
            v477.findStatic();
            return false;
            v491 = new Class[3];
            v494 = env;
            NativeSupport.raw(a1, v491, 0, Object.class);
            v491[1] = Long.TYPE;
            v491[2] = Long.TYPE;
            v502 = MethodType.methodType();
            v504 = new Object[3];
            v504[0] = v477;
            v504[1] = "X";
            v504[2] = v502;
            v535 = InternalUtil.invokeMethodHandle();
            v535 = InternalUtil.spreadOf();
            v423 = NewGlobalRef(v535);
            // goto LABEL_445;
        }
        // label LABEL_399:
        v460 = new Object[3];
        v460[0] = v294;
        v466 = Long.valueOf();
        v460[1] = v466;
        v467 = Long.valueOf();
        v460[2] = v467;
        v471 = InternalUtil.invokeSpread();
        if (v471 != 0) {
            // label LABEL_409:
            v472 = env;
            // label LABEL_416:
            NativeSupport.raw(a1, v471);
            return false;
        }
        // goto LABEL_410;
    }

    private static boolean g(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef38aa1a70  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List b(Object[] arg0) {
            byte v7;
            long v18;
            long v21;
            long v26;
            long v31;
            long v32;
            long v36;
            int v40;
            long v60;
            long v62;
            long v63;
            long v66;
            long v70;
            long v72;
            long v75;
            long v80;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v101;
            long v102;
            long v106;
            int v109;
            long v116;
            long v118;
            long v121;
            long v126;
            long v140;
            long v142;
            long v148;
            long v149;
            long v154;
            long v156;
            long v161;
            long v162;
            long v166;
            long v169;
            long v171;
            long v178;
            long v183;
            long v192;
            long v194;
            long v200;
            long v201;
            long v208;
            long v209;
            long v210;
            long v214;
            long v215;
            long v224;

        if (arg0 == 0) {
            // label LABEL_163:
            // label LABEL_164:
            // goto LABEL_166;
        }
        if (arg0.length <= 0) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_166;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_110:
            // goto LABEL_164;
        }
        if (Long.class == 0) {
            // goto LABEL_166;
        }
        if (self.longValue == 0) {
            // goto LABEL_166;
        }
        if (arg0[0] == 0) {
            // goto LABEL_163;
        }
        v210 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (arg0 == 0) {
            // goto LABEL_163;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_108:
            // goto LABEL_164;
        }
        if (List.class == 0) {
            // goto LABEL_166;
        }
        if ((arg0[1] instanceof List) == 0) {
            // label LABEL_111:
            // goto LABEL_110;
        }
        if (fO.class == 0) {
            // goto LABEL_166;
        }
        if (fO.a == 0) {
            // goto LABEL_166;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        v18 = fO.a ^ v210;
        if (ArrayList.class == 0) {
            // goto LABEL_166;
        }
        v21 = new ArrayList();
        if (v21 == 0) {
            // goto LABEL_166;
        }
        if (List.class == 0) {
            // goto LABEL_166;
        }
        if (self.size == 0) {
            // goto LABEL_166;
        }
        if (arg0[1] == 0) {
            // goto LABEL_163;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (self. >= init>) {
            // goto LABEL_166;
        }
        if (v21 == 0) {
            // goto LABEL_163;
        }
        super.<init>(arg0[1].size());
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (((int)(NativeSupport.raw(53118, v208))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            if (lookup == 0) {
                // goto LABEL_166;
            }
            v116 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            // goto LABEL_166;
            if (Class.class == 0) {
                // goto LABEL_166;
            }
            v118 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_166;
            }
            v121 = env;
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_166;
            }
            v118[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_166;
            }
            v118[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_166;
            }
            v126 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (fO.class == 0) {
                // goto LABEL_166;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_166;
            }
            if (self.findStatic == 0) {
                // goto LABEL_166;
            }
            v214 = v116.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            // goto LABEL_166;
            if (Class.class == 0) {
                // goto LABEL_166;
            }
            v215 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_166;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_166;
            }
            v215[0] = Long.TYPE;
            v215[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_166;
            }
            v140 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            v142 = new Object[3];
            v142[0] = v116;
            v142[1] = "X";
            v142[2] = v140;
            if (InternalUtil.class == 0) {
                // goto LABEL_166;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_166;
            }
            v208 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_166;
            }
            v208 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            v148 = NewGlobalRef(v208);
            v208 = sub_46EF4360ED20(a1, 53118, v148);
        }
        if (Object.class == 0) {
            // goto LABEL_166;
        }
        v26 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_166;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_166;
        }
        v31 = Long.valueOf();
        v26[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_166;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_166;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (List.class == 0) {
            // goto LABEL_166;
        }
        if (self.iterator == 0) {
            // goto LABEL_166;
        }
        if (arg0[1] == 0) {
            // goto LABEL_163;
        }
        v210 = arg0[1].iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (Iterator.class == 0) {
            // goto LABEL_166;
        }
        v40 = -(v18 != 0);
        if (v18 > 0) {
        }
        v215 = 1;
        // label LABEL_44:
        if (self.hasNext == 0) {
            // goto LABEL_166;
        }
        if (v210 == 0) {
            // goto LABEL_163;
        }
        v209 = (int)(v210.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (((int)v209) == 0) {
            // label LABEL_142:
            // goto LABEL_143;
        }
        if (self.next == 0) {
            // goto LABEL_166;
        }
        if (v210 == 0) {
            // goto LABEL_163;
        }
        v209 = v210.next();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (wX.class == 0) {
            // goto LABEL_166;
        }
        if ((v209 instanceof wX) == 0) {
            // goto LABEL_111;
        }
        if (v18 <= 0) {
            // goto LABEL_99;
        }
        while (1) {
            if (v36 != 0) {
                // goto LABEL_143;
            }
            if (((int)(NativeSupport.raw(53120, v208, 0, v209))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_148;
                }
                if (lookup == 0) {
                    // goto LABEL_148;
                }
                v60 = Object.lookup();
                // goto LABEL_148;
                v62 = env;
                if (Class.class == 0) {
                    // goto LABEL_139;
                }
                v63 = NativeSupport.raw(a1, 3, Class.class, 0);
                v62 = env;
                // label LABEL_139:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_149;
                NativeSupport.raw(a1, v63, 2, v66);
                if (methodType == 0) {
                    // goto LABEL_148;
                }
                v70 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                // goto LABEL_148;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_148;
                }
                v72 = env;
                if (self.findStatic == 0) {
                    v149 = NativeSupport.raw(a1);
                    // goto LABEL_149;
                }
                v201 = NativeSupport.raw(a1, aBxes);
                v224 = v60.findStatic();
                // goto LABEL_148;
                v62 = env;
                if (Class.class == 0) {
                    // goto LABEL_139;
                }
                v75 = NativeSupport.raw(a1, 3, Class.class, 0, v201, v70, MethodHandles.Lookup.class, v208);
                v62 = env;
                if (Object.class == 0) {
                    // goto LABEL_139;
                }
                NativeSupport.raw(a1, v75, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_148;
                }
                v80 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_199;
                }
                v82 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v75[1] = v82;
                v75[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_148;
                }
                v85 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                v62 = env;
                if (Object.class == 0) {
                    // goto LABEL_139;
                }
                v87 = NativeSupport.raw(a1, 3, Object.class, 0, v75);
                v87[0] = v60;
                v87[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v87[2] = v85;
                if (InternalUtil.class == 0) {
                    // goto LABEL_148;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_148;
                }
                v208 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_148;
                }
                v208 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                v93 = NewGlobalRef(v208);
                v208 = sub_46EF4360ED20(a1, 53120, v93);
            }
            v62 = env;
            if (Object.class == 0) {
                // goto LABEL_139;
            }
            v95 = NativeSupport.raw(a1, 3, Object.class, 0);
            v95[0] = v209;
            if (Long.class == 0) {
                // goto LABEL_148;
            }
            if (Long.class == 0) {
                // goto LABEL_148;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_148;
            }
            v101 = Long.valueOf();
            v95[1] = v101;
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            v102 = Long.valueOf();
            v95[2] = v102;
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_148;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_148;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_148;
            }
            v106 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            if (List.class == 0) {
                // goto LABEL_148;
            }
            if (self.add == 0) {
                // goto LABEL_148;
            }
            if (v21 == 0) {
                v80 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_148:
                    v149 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_199:
                    v149 = NativeSupport.raw(a1);
                }
                // label LABEL_149:
                v154 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(53122, v208))) != 0) {
                            // goto LABEL_152;
                        }
                        v169 = Object.lookup();
                        v171 = new Class[3];
                        v171[0] = MethodHandles.Lookup.class;
                        v171[1] = String.class;
                        v171[2] = MethodType.class;
                        v178 = MethodType.methodType();
                        v169.findStatic();
                        v183 = new Class[3];
                        v183[0] = Object.class;
                        v183[1] = Long.TYPE;
                        v183[2] = Long.TYPE;
                        v192 = MethodType.methodType();
                        v194 = new Object[3];
                        v194[0] = v169;
                        v194[1] = "X";
                        v194[2] = v192;
                        v208 = InternalUtil.invokeMethodHandle();
                        v208 = InternalUtil.spreadOf();
                        v200 = NewGlobalRef(v208);
                        v208 = sub_46EF4360ED20(a1, 53122, v200);
                        // label LABEL_152:
                        v156 = new Object[3];
                        v156[0] = v149;
                        v161 = Long.valueOf();
                        v156[1] = v161;
                        v162 = Long.valueOf();
                        v156[2] = v162;
                        v166 = InternalUtil.invokeSpread();
                        if (v166 == 0) {
                            // goto LABEL_163;
                        }
                        Throw();
                        // label LABEL_166:
                        if (0 != 0) {
                            PopLocalFrame(0);
                        }
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v149);
                // goto LABEL_166;
            }
            v209 = v166.add(&0x8236AAD3C2DF11D6);
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            // label LABEL_99:
            if (0 == 0) {
                v109 = 0 + 1;
                if ((0 + 1) >= 0x100) {
        }
                if (Iterator.class == 0) {
                    // goto LABEL_166;
                }
                // goto LABEL_44;
            }
            v209 = __PAIR64__((int)(v18 >>> 32), v215);
            if (v18 >= 0) {
                // goto LABEL_142;
            }
            if (0 <= 0xFE) {
                break;
            }
        }
        // label LABEL_143:
        if (0 != 0) {
            PopLocalFrame(v21, 0, v209);
        }
    }

    // native EA: 0x46ef38aa3f10  (([Ljava/lang/Object;)La/i9;)
    // lift confidence: low
    private i9 S(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v40;
            long v45;
            long v46;
            long v50;
            long v52;
            long v57;
            long v58;
            long v62;
            long v75;
            long v77;
            long v84;
            long v88;
            long v96;
            long v98;
            long v104;
            long v106;
            long v111;
            long v112;
            long v115;
            long v117;
            long v119;
            long v126;
            long v130;
            long v139;
            long v141;
            long v145;
            long v147;
            long v152;
            long v153;
            long v156;
            long v158;
            long v160;
            long v167;
            long v171;
            long v181;
            long v183;
            long v187;
            long v189;
            long v194;
            long v195;
            long v199;
            long v201;
            long v204;
            long v206;
            long v207;
            long v214;
            long v216;
            long v221;
            long v223;
            long v230;
            long v233;
            long v235;
            long v241;
            long v243;
            long v244;
            long v250;
            long v251;
            long v255;
            int v257;
            long v269;
            long v271;
            long v278;
            long v283;
            long v291;
            long v293;
            long v299;
            long v301;
            long v303;
            long v310;
            long v315;
            long v321;
            long v324;
            long v326;
            long v330;
            long v332;
            long v334;
            long v341;
            long v346;
            long v352;
            long v355;
            long v357;
            long v361;
            long v363;
            long v365;
            long v372;
            long v377;
            long v384;
            long v386;
            long v390;
            long v391;
            long v393;
            long v403;
            long v405;
            long v412;
            long v417;
            long v422;
            long v425;
            long v427;
            long v433;
            long v435;
            long v441;
            long v442;
            long v446;
            long v448;
            long v450;
            long v457;
            long v462;
            long v468;
            long v471;
            long v473;
            long v479;
            long v481;
            long v487;
            long v488;
            long v492;
            long v494;
            long v496;
            long v503;
            long v508;
            long v515;
            long v518;
            long v520;
            long v526;
            long v528;
            long v529;
            long v535;
            long v536;
            long v540;
            long v541;
            long v544;
            long v547;
            long v549;
            long v556;
            long v561;
            long v570;
            long v572;
            long v578;
            long v580;
            long v585;
            long v586;
            long v590;
            long v591;
            long v594;
            long v609;
            long v611;
            long v613;
            long v617;
            long v618;
            long v619;
            long v620;
            long v624;

        v620 = 0;
        if (arg0 == 0) {
            // goto LABEL_539;
        }
        if (arg0.length <= 0) {
            // goto LABEL_540;
        }
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_238:
            // goto LABEL_540;
        }
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (self.longValue == 0) {
            // goto LABEL_542;
        }
        if (arg0[0] == 0) {
            // goto LABEL_539;
        }
        v619 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (fO.class == 0) {
            // goto LABEL_542;
        }
        if (fO.a == 0) {
            // goto LABEL_542;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        v14 = fO.a ^ v619;
        if (((int)(NativeSupport.raw(53121, v617))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            if (lookup == 0) {
                // goto LABEL_542;
            }
            v269 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (Class.class == 0) {
                // goto LABEL_542;
            }
            v271 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_542;
            }
            v271[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_542;
            }
            v271[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_542;
            }
            v271[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_542;
            }
            v278 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_542;
            }
            if (self.findStatic == 0) {
                // goto LABEL_542;
            }
            v624 = v269.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (Class.class == 0) {
                // goto LABEL_542;
            }
            v283 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_542;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_542;
            }
            v283[0] = Long.TYPE;
            v283[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_542;
            }
            v291 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            v293 = new Object[3];
            v293[0] = v269;
            v293[1] = "X";
            v293[2] = v291;
            if (InternalUtil.class == 0) {
                // goto LABEL_542;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_542;
            }
            v617 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_542;
            }
            v617 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v299 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 53121, v299);
        }
        if (Object.class == 0) {
            // goto LABEL_542;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_542;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_542;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_542;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (((int)(NativeSupport.raw(53123, v617))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            if (lookup == 0) {
                // goto LABEL_542;
            }
            v301 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (Class.class == 0) {
                // goto LABEL_542;
            }
            v303 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_542;
            }
            v303[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_542;
            }
            v303[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_542;
            }
            v303[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_542;
            }
            v310 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_542;
            }
            if (self.findStatic == 0) {
                // goto LABEL_542;
            }
            v624 = v301.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (Class.class == 0) {
                // goto LABEL_542;
            }
            v315 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_542;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_542;
            }
            v321 = GetStaticObjectField(Long.class);
            v315[0] = v321;
            v315[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_542;
            }
            v324 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            v326 = new Object[3];
            v326[0] = v301;
            v326[1] = "\u00c2";
            v326[2] = v324;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_542;
            }
            v617 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_542;
            }
            v617 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v330 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 53123, v330);
        }
        if (Object.class == 0) {
            // goto LABEL_542;
        }
        v28 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_542;
        }
        v33 = Long.valueOf();
        v28[0] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        v34 = Long.valueOf();
        v28[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_542;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_542;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (((int)(NativeSupport.raw(53124, v617))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            if (lookup == 0) {
                // goto LABEL_542;
            }
            v332 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (Class.class == 0) {
                // goto LABEL_542;
            }
            v334 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_542;
            }
            v334[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_542;
            }
            v334[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_542;
            }
            v334[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_542;
            }
            v341 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_542;
            }
            if (self.findStatic == 0) {
                // goto LABEL_542;
            }
            v624 = v332.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (Class.class == 0) {
                // goto LABEL_542;
            }
            v346 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_542;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_542;
            }
            v352 = GetStaticObjectField(Long.class);
            v346[0] = v352;
            v346[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_542;
            }
            v355 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            v357 = new Object[3];
            v357[0] = v332;
            v357[1] = "\u00c2";
            v357[2] = v355;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_542;
            }
            v617 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_542;
            }
            v617 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v361 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 53124, v361);
        }
        if (Object.class == 0) {
            // goto LABEL_542;
        }
        v40 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_542;
        }
        v45 = Long.valueOf();
        v40[0] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        v46 = Long.valueOf();
        v40[1] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_542;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_542;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (((int)(NativeSupport.raw(53125, v617))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            if (lookup == 0) {
                // goto LABEL_542;
            }
            v363 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (Class.class == 0) {
                // goto LABEL_542;
            }
            v365 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_542;
            }
            v365[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_542;
            }
            v365[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_542;
            }
            v365[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_542;
            }
            v372 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_542;
            }
            if (self.findStatic == 0) {
                // goto LABEL_542;
            }
            v624 = v363.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            // goto LABEL_542;
            if (Class.class == 0) {
                // goto LABEL_542;
            }
            v377 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_542;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_542;
            }
            v377[0] = Long.TYPE;
            v377[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_542;
            }
            v384 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            v386 = new Object[3];
            v386[0] = v363;
            v386[1] = "\u00c2";
            v386[2] = v384;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_542;
            }
            v617 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_542;
            }
            v617 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v390 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 53125, v390);
        }
        if (Object.class == 0) {
            // goto LABEL_542;
        }
        v52 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_542;
        }
        v57 = Long.valueOf();
        v52[0] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        v58 = Long.valueOf();
        v52[1] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_542;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_542;
        }
        v62 = InternalUtil.invokeSpread();
        // label LABEL_542:
        if (0 != 0) {
            // label LABEL_543:
            PopLocalFrame(0);
        }
        return null;
        if (v38 == 0) {
            // label LABEL_539:
            // label LABEL_540:
            // goto LABEL_542;
        }
        v619 = v38.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (Iterator.class == 0) {
            // goto LABEL_542;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_542;
            }
            if (v619 == 0) {
                // goto LABEL_539;
            }
            v618 = (int)(v619.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (((int)v618) == 0) {
                // goto LABEL_551;
            }
            if (self.next == 0) {
                // goto LABEL_542;
            }
            if (v619 == 0) {
                // goto LABEL_539;
            }
            v618 = v619.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (CNM.class == 0) {
                // goto LABEL_542;
            }
            if ((v618 instanceof CNM) == 0) {
                // goto LABEL_238;
            }
            if (((int)(NativeSupport.raw(53126, v617))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_542;
                }
                if (lookup == 0) {
                    // goto LABEL_542;
                }
                v75 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                // goto LABEL_542;
                if (Class.class == 0) {
                    // goto LABEL_542;
                }
                v77 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_542;
                }
                v77[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_542;
                }
                v77[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_542;
                }
                v77[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_542;
                }
                v84 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                // goto LABEL_542;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_542;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_542;
                }
                v75.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                // goto LABEL_542;
                if (Class.class == 0) {
                    // goto LABEL_542;
                }
                v88 = new Class[2];
                if (Long.class == 0) {
                    // goto LABEL_542;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_542;
                }
                v88[0] = Long.TYPE;
                v88[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_542;
                }
                v96 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (Object.class == 0) {
                    // goto LABEL_542;
                }
                v98 = new Object[3];
                v98[0] = v75;
                v98[1] = "X";
                v98[2] = v96;
                if (InternalUtil.class == 0) {
                    // goto LABEL_542;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_542;
                }
                v617 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_542;
                }
                v617 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                v104 = NewGlobalRef(v617);
                v617 = sub_46EF4360ED20(a1, 53126, v104);
            }
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            v106 = new Object[2];
            if (Long.class == 0) {
                // goto LABEL_542;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_542;
            }
            v111 = Long.valueOf();
            v106[0] = v111;
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v112 = Long.valueOf();
            v106[1] = v112;
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_542;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_542;
            }
            v115 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (((int)(NativeSupport.raw(53127, v617))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_542;
                }
                if (lookup == 0) {
                    // goto LABEL_542;
                }
                v117 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                // goto LABEL_542;
                if (Class.class == 0) {
                    // goto LABEL_542;
                }
                v119 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_542;
                }
                v119[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_542;
                }
                v119[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_542;
                }
                v119[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_542;
                }
                v126 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                // goto LABEL_542;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_542;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_542;
                }
                v117.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                // goto LABEL_542;
                if (Class.class == 0) {
                    // goto LABEL_542;
                }
                v130 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_542;
                }
                v130[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_542;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_542;
                }
                v130[1] = Long.TYPE;
                v130[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_542;
                }
                v139 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (Object.class == 0) {
                    // goto LABEL_542;
                }
                v141 = new Object[3];
                v141[0] = v117;
                v141[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v141[2] = v139;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_542;
                }
                v617 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_542;
                }
                v617 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                v145 = NewGlobalRef(v617);
                v617 = sub_46EF4360ED20(a1, 53127, v145);
            }
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            v147 = new Object[3];
            v147[0] = v115;
            if (Long.class == 0) {
                // goto LABEL_542;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_542;
            }
            v152 = Long.valueOf();
            v147[1] = v152;
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v153 = Long.valueOf();
            v147[2] = v153;
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_542;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_542;
            }
            v156 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (((int)(NativeSupport.raw(53128, v617))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_542;
                }
                if (lookup == 0) {
                    // goto LABEL_542;
                }
                v158 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                // goto LABEL_542;
                if (Class.class == 0) {
                    // goto LABEL_542;
                }
                v160 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_542;
                }
                v160[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_542;
                }
                v160[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_542;
                }
                v160[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_542;
                }
                v167 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                // goto LABEL_542;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_542;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_542;
                }
                v158.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                // goto LABEL_542;
                if (Class.class == 0) {
                    // goto LABEL_542;
                }
                v171 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_542;
                }
                v171[0] = Object.class;
                v171[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_542;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_542;
                }
                v171[2] = Long.TYPE;
                v171[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_542;
                }
                v181 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (Object.class == 0) {
                    // goto LABEL_542;
                }
                v183 = new Object[3];
                v183[0] = v158;
                v183[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v183[2] = v181;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_542;
                }
                v617 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_542;
                }
                v617 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                v187 = NewGlobalRef(v617);
                v617 = sub_46EF4360ED20(a1, 53128, v187);
            }
            if (Object.class == 0) {
                // goto LABEL_542;
            }
            v189 = new Object[4];
            v189[0] = v156;
            v189[1] = v618;
            if (Long.class == 0) {
                // goto LABEL_542;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_542;
            }
            v194 = Long.valueOf();
            v189[2] = v194;
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v195 = Long.valueOf();
            v189[3] = v195;
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_542;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_542;
            }
            v199 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (self == 0) {
                v201 = env;
                if (NullPointerException.class == 0) {
                    v391 = NativeSupport.raw(a1);
                    v393 = env;
                    if ((NativeSupport.raw(a1, v391, Pl.class)) == 0) {
                        // goto LABEL_548;
                    }
                    // goto LABEL_370;
                    // goto LABEL_547;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
            }
            if (fO.class == 0) {
                v391 = NativeSupport.exceptionOccurred();
                v393 = env;
                if ((NativeSupport.raw(a1, v391, Pl.class)) == 0) {
                    // goto LABEL_548;
                }
                // goto LABEL_370;
                // goto LABEL_547;
            }
            if (self.R == 0) {
                v391 = NativeSupport.exceptionOccurred();
                v393 = env;
                if ((NativeSupport.raw(a1, v391, Pl.class)) == 0) {
                    // goto LABEL_548;
                }
                // goto LABEL_370;
                // goto LABEL_547;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_494;
            }
            if (((int)(NativeSupport.raw(53129, v617))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_494;
                }
                if (lookup == 0) {
                    // goto LABEL_494;
                }
                v204 = Object.lookup();
                // goto LABEL_494;
                v206 = env;
                if (Class.class == 0) {
                    // goto LABEL_495;
                }
                v207 = NativeSupport.raw(a1, 3, Class.class, 0);
                v206 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v207, 0, MethodHandles.Lookup.class);
                v206 = env;
                if (String.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v207, 1, String.class);
                v206 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v207, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_494;
                }
                v214 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                // goto LABEL_494;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_494;
                }
                v216 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_546;
                }
                NativeSupport.raw(a1, aBxes);
                v204.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_494;
                }
                v221 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_545;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v206 = env;
                if (Class.class == 0) {
                    // goto LABEL_495;
                }
                v223 = NativeSupport.raw(a1, 4, Class.class, 0);
                v206 = env;
                if (Object.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v223, 0, Object.class);
                v223[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_494;
                }
                v221 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_545;
                }
                v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v223[2] = v230;
                v223[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_494;
                }
                v233 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                v206 = env;
                if (Object.class == 0) {
                    // goto LABEL_495;
                }
                v235 = NativeSupport.raw(a1, 3, Object.class, 0, v223, v214);
                v235[0] = v204;
                v235[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v235[2] = v233;
                if (InternalUtil.class == 0) {
                    // goto LABEL_494;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_494;
                }
                v617 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_494;
                }
                v617 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                v241 = NewGlobalRef(v617);
                v617 = sub_46EF4360ED20(a1, 53129, v241);
            }
            v243 = env;
            if (Object.class == 0) {
                break;
            }
            v244 = NativeSupport.raw(a1, 4, Object.class, 0);
            v244[0] = self.R;
            v244[1] = v199;
            if (Long.class == 0) {
                v391 = NativeSupport.exceptionOccurred();
                v393 = env;
                if ((NativeSupport.raw(a1, v391, Pl.class)) != 0) {
                    // goto LABEL_370;
                }
                // goto LABEL_548;
                // goto LABEL_547;
            }
            if (Long.class == 0) {
                v391 = NativeSupport.exceptionOccurred();
                v393 = env;
                if ((NativeSupport.raw(a1, v391, Pl.class)) != 0) {
                    // goto LABEL_370;
                }
                // goto LABEL_548;
                // goto LABEL_547;
            }
            if (Long.valueOf == 0) {
                v391 = NativeSupport.exceptionOccurred();
                v393 = env;
                if ((NativeSupport.raw(a1, v391, Pl.class)) != 0) {
                    // goto LABEL_370;
                }
                // goto LABEL_548;
                // goto LABEL_547;
            }
            v250 = Long.valueOf();
            v244[2] = v250;
            if (NativeSupport.hasException()) {
                // goto LABEL_494;
            }
            v251 = Long.valueOf();
            v244[3] = v251;
            if (NativeSupport.hasException()) {
                // goto LABEL_494;
            }
            if (InternalUtil.class == 0) {
                v391 = NativeSupport.exceptionOccurred();
                v393 = env;
                if ((NativeSupport.raw(a1, v391, Pl.class)) != 0) {
                    // goto LABEL_370;
                }
                // goto LABEL_548;
                // goto LABEL_547;
            }
            if (InternalUtil.class == 0) {
                v391 = NativeSupport.exceptionOccurred();
                v393 = env;
                if ((NativeSupport.raw(a1, v391, Pl.class)) == 0) {
                    // goto LABEL_548;
                }
                // goto LABEL_370;
                // goto LABEL_547;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_494;
            }
            v255 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_494;
            }
            if (Boolean.class == 0) {
                // goto LABEL_494;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_494;
            }
            v618 = (int)(v255.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_494;
            }
            if (((int)v618) != 0) {
                if (((int)(NativeSupport.raw(53130, v617))) != 0) {
                    // goto LABEL_399;
                }
                if (Object.class == 0) {
                    // goto LABEL_494;
                }
                if (lookup == 0) {
                    // goto LABEL_494;
                }
                v403 = Object.lookup();
                // goto LABEL_494;
                v206 = env;
                if (Class.class == 0) {
                    // goto LABEL_495;
                }
                v405 = NativeSupport.raw(a1, 3, Class.class, 0);
                v206 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v405, 0, MethodHandles.Lookup.class);
                v206 = env;
                if (String.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v405, 1, String.class);
                v206 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v405, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_494;
                }
                v412 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                // goto LABEL_494;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_494;
                }
                v216 = env;
                v609 = NativeSupport.raw(a1, aBxes);
                v403.findStatic();
                // goto LABEL_494;
                v206 = env;
                if (Class.class == 0) {
                    // goto LABEL_495;
                }
                v417 = NativeSupport.raw(a1, 2, Class.class, 0, v609, v412, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_494;
                }
                v221 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_545;
                }
                v422 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v417[0] = v422;
                v417[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_494;
                }
                v425 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                v206 = env;
                if (Object.class == 0) {
                    // goto LABEL_495;
                }
                v427 = NativeSupport.raw(a1, 3, Object.class, 0, v417);
                v427[0] = v403;
                v427[1] = "X";
                v427[2] = v425;
                if (InternalUtil.class == 0) {
                    // goto LABEL_494;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_494;
                }
                v617 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_494;
                }
                v617 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                v433 = NewGlobalRef(v617);
                v617 = sub_46EF4360ED20(a1, 53130, v433);
                // label LABEL_399:
                v206 = env;
                if (Object.class == 0) {
                    // goto LABEL_495;
                }
                v435 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_494;
                }
                if (Long.class == 0) {
                    // goto LABEL_494;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_494;
                }
                v441 = Long.valueOf();
                v435[0] = v441;
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                v442 = Long.valueOf();
                v435[1] = v442;
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_494;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_494;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_494;
                }
                v446 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                if (((int)(NativeSupport.raw(53132, v617))) != 0) {
                    // goto LABEL_439;
                }
                if (Object.class == 0) {
                    // goto LABEL_494;
                }
                if (lookup == 0) {
                    // goto LABEL_494;
                }
                v448 = Object.lookup();
                // goto LABEL_494;
                v206 = env;
                if (Class.class == 0) {
                    // goto LABEL_495;
                }
                v450 = NativeSupport.raw(a1, 3, Class.class, 0);
                v206 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v450, 0, MethodHandles.Lookup.class);
                v206 = env;
                if (String.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v450, 1, String.class);
                v206 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v450, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_494;
                }
                v457 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                // goto LABEL_494;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_494;
                }
                v216 = env;
                v611 = NativeSupport.raw(a1, aBxes);
                v448.findStatic();
                // goto LABEL_494;
                v206 = env;
                if (Class.class == 0) {
                    // goto LABEL_495;
                }
                v462 = NativeSupport.raw(a1, 3, Class.class, 0, v611, v457, MethodHandles.Lookup.class);
                v206 = env;
                if (Object.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v462, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_494;
                }
                v221 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_545;
                }
                v468 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v462[1] = v468;
                v462[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_494;
                }
                v471 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                v206 = env;
                if (Object.class == 0) {
                    // goto LABEL_495;
                }
                v473 = NativeSupport.raw(a1, 3, Object.class, 0, v462);
                v473[0] = v448;
                v473[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v473[2] = v471;
                if (InternalUtil.class == 0) {
                    // goto LABEL_494;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_494;
                }
                v617 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_494;
                }
                v617 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                v479 = NewGlobalRef(v617);
                v617 = sub_46EF4360ED20(a1, 53132, v479);
                // label LABEL_439:
                v206 = env;
                if (Object.class == 0) {
                    // goto LABEL_495;
                }
                v481 = NativeSupport.raw(a1, 3, Object.class, 0, v435);
                v481[0] = v446;
                if (Long.class == 0) {
                    // goto LABEL_494;
                }
                if (Long.class == 0) {
                    // goto LABEL_494;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_494;
                }
                v487 = Long.valueOf();
                v481[1] = v487;
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                v488 = Long.valueOf();
                v481[2] = v488;
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_494;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_494;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_494;
                }
                v492 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                if (((int)(NativeSupport.raw(53134, v617))) != 0) {
                    // goto LABEL_479;
                }
                if (Object.class == 0) {
                    // goto LABEL_494;
                }
                if (lookup == 0) {
                    // goto LABEL_494;
                }
                v494 = Object.lookup();
                // goto LABEL_494;
                v206 = env;
                if (Class.class == 0) {
                    // goto LABEL_495;
                }
                v496 = NativeSupport.raw(a1, 3, Class.class, 0);
                v206 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v496, 0, MethodHandles.Lookup.class);
                v206 = env;
                if (String.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v496, 1, String.class);
                v206 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v496, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_494;
                }
                v503 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                // goto LABEL_494;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_494;
                }
                v216 = env;
                v613 = NativeSupport.raw(a1, aBxes);
                v494.findStatic();
                // goto LABEL_494;
                v206 = env;
                if (Class.class == 0) {
                    // goto LABEL_495;
                }
                v508 = NativeSupport.raw(a1, 4, Class.class, 0, v613, v503, MethodHandles.Lookup.class);
                v206 = env;
                if (Object.class == 0) {
                    // goto LABEL_495;
                }
                NativeSupport.raw(a1, v508, 0, Object.class);
                v508[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_494;
                }
                v221 = env;
                v515 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v508[2] = v515;
                v508[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_494;
                }
                v518 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_494;
                }
                v206 = env;
                v520 = NativeSupport.raw(a1, 3, Object.class, 0, v508);
                v520[0] = v494;
                v520[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v520[2] = v518;
                v617 = InternalUtil.invokeMethodHandle();
                v617 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_490;
                }
                v526 = NewGlobalRef(v617);
                v617 = sub_46EF4360ED20(a1, 53134, v526);
                // label LABEL_479:
                v528 = env;
                if (Object.class != 0) {
                    v529 = NativeSupport.raw(a1, 4, Object.class, 0, v481);
                    v529[0] = v492;
                    v529[1] = v618;
                    v535 = Long.valueOf();
                    v529[2] = v535;
                    v536 = Long.valueOf();
                    v529[3] = v536;
                    v540 = InternalUtil.invokeSpread();
                    if (0 == 0) {
                        return null;
                    }
                    v594 = env;
                    // goto LABEL_556;
                    // label LABEL_490:
                    v541 = NativeSupport.exceptionOccurred();
                } else {
                    v541 = NativeSupport.raw(a1);
                }
                v393 = env;
                if ((NativeSupport.raw(a1, v541, Pl.class)) == 0) {
                    // label LABEL_548:
                    v591 = env;
                    // goto LABEL_549;
                }
                // label LABEL_498:
                // goto LABEL_499;
                // label LABEL_547:
                NativeSupport.raw(a1);
                // goto LABEL_548;
                // label LABEL_494:
                v544 = NativeSupport.exceptionOccurred();
                // label LABEL_496:
                v393 = env;
                if ((NativeSupport.raw(a1, v544, Pl.class)) == 0) {
                    // goto LABEL_548;
                }
                // goto LABEL_498;
                // goto LABEL_547;
                // label LABEL_495:
                v544 = NativeSupport.raw(a1);
                // goto LABEL_496;
                // label LABEL_545:
                v544 = NativeSupport.raw(a1);
                // goto LABEL_496;
                // label LABEL_546:
                v544 = NativeSupport.raw(a1);
                // goto LABEL_496;
            }
            if (v26 != 0) {
                // label LABEL_551:
                if (0 == 0) {
                    return null;
                }
                v594 = env;
                // label LABEL_556:
                NativeSupport.raw(a1, 0);
                return null;
            }
            if (0 >= 0xFF) {
            } else {
                v257 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_542;
            }
        }
        v391 = NativeSupport.raw(a1);
        v393 = env;
        if (Pl.class == 0) {
            // goto LABEL_547;
        }
        if ((NativeSupport.raw(a1, v391, Pl.class)) == 0) {
            // goto LABEL_548;
        }
        // label LABEL_370:
        // label LABEL_499:
        if (((int)(NativeSupport.raw(53135, v617))) == 0) {
            v547 = Object.lookup();
            v549 = new Class[3];
            v549[0] = MethodHandles.Lookup.class;
            v549[1] = String.class;
            v549[2] = MethodType.class;
            v556 = MethodType.methodType();
            v547.findStatic();
            v561 = new Class[3];
            v561[0] = Object.class;
            v561[1] = Long.TYPE;
            v561[2] = Long.TYPE;
            v570 = MethodType.methodType();
            v572 = new Object[3];
            v572[0] = v547;
            v572[1] = "X";
            v572[2] = v570;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v578 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 53135, v578);
            // goto LABEL_528;
            // goto LABEL_542;
        }
        // label LABEL_528:
        if (Object.class == 0) {
            // goto LABEL_542;
        }
        v580 = new Object[3];
        v580[0] = v391;
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_542;
        }
        v585 = Long.valueOf();
        v580[1] = v585;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        v586 = Long.valueOf();
        v580[2] = v586;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_542;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_542;
        }
        v590 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (v590 == 0) {
            // goto LABEL_539;
        }
        v591 = env;
        // label LABEL_549:
        NativeSupport.raw(a1);
        if (0 != 0) {
            // goto LABEL_543;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38aab110  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef38aab120  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xE6E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (fO.e == 0) {
            // goto LABEL_206;
        }
        v158 = fO.e.get(v9);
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
        if (fO.d == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= fO.d.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(fO.d, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(fO.d, v40, 2);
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
        if (fO.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = fO.f.get(v158);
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
            if (((int)(NativeSupport.raw(53131, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 53131, v119);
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
            if (((int)(NativeSupport.raw(53133, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 53133, v125);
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
                        if (((int)(NativeSupport.raw(53136, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4F0066002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 53136, v155);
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
            if (fO.class == 0) {
                // goto LABEL_185;
            }
            if (fO.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (fO.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, fO.class, fO.f);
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
        if (fO.e == 0) {
            // goto LABEL_206;
        }
        v158 = fO.e.putIfAbsent(v9);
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

    // native EA: 0x46ef38aad400  ((IJIIJ)I)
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

    // native EA: 0x46ef38aad500  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = fO.a(v73);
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

    // native EA: 0x46ef38aae100  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fO.class == 0) {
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
        if (((int)(NativeSupport.raw(53137, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 53137, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(53138, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 53138, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(53139, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 53139, v86);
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

    // native EA: 0x46ef38aaf370  ((JJ)I)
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
        if (fO.class == 0) {
            // goto LABEL_138;
        }
        if (fO.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fO.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= fO.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (fO.h[0] != 0) {
            // goto LABEL_7;
        }
        if (fO.class == 0) {
            // goto LABEL_138;
        }
        if (fO.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (fO.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= fO.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((fO.g[0] != 0) && ((fO.g[0] instanceof String) != 0)) {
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
                    v62 = ((-60) + ((v5 >> 35) & 0x7F)) + ((((-60) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = fO.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (fO.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = fO.g[0].toCharArray();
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
                        if (fO.class == 0) {
                            break;
                        }
                        if (fO.h == 0) {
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
                        if (fO.h == 0) {
                            // goto LABEL_135;
                        }
                        fO.h[(int)v6] = v50;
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

    // native EA: 0x46ef38ab0230  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x220, GetStaticObjectField x7, NewGlobalRef x105, NewString x105, SetObjectArrayElement x108, ThrowNew x4
        return;
    }

    // native EA: 0x46ef38abaf70  ((JJ)Ljava/lang/Class;)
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

        v53 = fO.a(arg0);
        v54 = v53;
        if (fO.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= fO.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((fO.g[0] == 0) || (v15 = fO.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((fO.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (fO.class == 0) {
            // goto LABEL_41;
        }
        if (fO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (fO.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, fO.class, fO.h);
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
        if (fO.class == 0) {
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
        if (fO.class == 0) {
            // goto LABEL_41;
        }
        if (fO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, fO.class, fO.g);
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

    // native EA: 0x46ef38abb750  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38abbbd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (fO.class == 0) {
            // goto LABEL_4;
        }
        if (fO.a == 0) {
            // goto LABEL_4;
        }
        v30 = fO.a(arg0);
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
                if (fO.class == 0) {
                    // goto LABEL_4;
                }
                if (fO.b == 0) {
                    // goto LABEL_4;
                }
                v30 = fO.b(v30);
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

    // native EA: 0x46ef38abbfb0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (fO.class == 0) {
            // goto LABEL_4;
        }
        if (fO.a == 0) {
            // goto LABEL_4;
        }
        v150 = fO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fO.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (fO.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= fO.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (fO.g[0] != 0) {
            v16 = fO.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (fO.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (fO.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < fO.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (fO.h[0] != 0) {
                        v150 = fO.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (fO.h[0] != 0) {
                            v150 = fO.h[0].substring(v151);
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
                            if (fO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fO.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = fO.b(v150);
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
                            if (fO.h[0] != 0) {
                                v150 = fO.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (fO.h[0] != 0) {
                                    v150 = fO.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (fO.h[0] != 0) {
                                        v150 = fO.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = fO.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (fO.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = fO.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (fO.g == 0) {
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
                                                if (fO.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                fO.g[(int)v151] = v124;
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
                                                        if (fO.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (fO.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = fO.b(v150);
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
                                            if (fO.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fO.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(53169, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 53169, v94);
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
                                                if (((int)(NativeSupport.raw(53174, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 53174, v148);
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
                                            if (fO.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = fO.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = fO.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (fO.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (fO.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = fO.b(&0xB081FE4D87731);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = fO.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (fO.class == 0) {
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
        v108 = fO.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (fO.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = fO.g[0].getKey();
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

    // native EA: 0x46ef38abdf90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38abe710  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (fO.class == 0) {
            // goto LABEL_4;
        }
        if (fO.a == 0) {
            // goto LABEL_4;
        }
        v37 = fO.a(arg0);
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
                if (fO.class == 0) {
                    // goto LABEL_4;
                }
                if (fO.b == 0) {
                    // goto LABEL_4;
                }
                v37 = fO.b(v37);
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

    // native EA: 0x46ef38abeb70  ((JJ)Ljava/lang/reflect/Method;)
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

        if (fO.class == 0) {
            // goto LABEL_4;
        }
        if (fO.a == 0) {
            // goto LABEL_4;
        }
        v315 = fO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fO.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (fO.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= fO.g.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((fO.g[0] == 0) || (v16 = fO.g[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = fO.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (fO.g[0] != 0) {
                v315 = fO.g[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (fO.class == 0) {
            // goto LABEL_4;
        }
        if (fO.b == 0) {
            // goto LABEL_4;
        }
        v315 = fO.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (fO.class == 0) {
                    // goto LABEL_4;
                }
                if (fO.b == 0) {
                    // goto LABEL_4;
                }
                v315 = fO.b(v315);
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
        if (fO.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (fO.a == 0) {
                // goto LABEL_4;
            }
            v315 = fO.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(53194, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 53194, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = fO.b(&0xB081FE4D87731);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (fO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (fO.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = fO.b(v315);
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
                        if (fO.g == 0) {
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
                        if (fO.g == 0) {
                            // goto LABEL_289;
                        }
                        fO.g[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(53197, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 53197, v172);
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
                        if (((int)(NativeSupport.raw(53199, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 53199, v197);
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
                        if (fO.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fO.g[0].getName();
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
                        if (fO.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = fO.g[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(53201, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 53201, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (fO.class == 0) {
                            // goto LABEL_4;
                        }
                        if (fO.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = fO.b(&0xB081FE4D87731);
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
            if (fO.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.g == 0) {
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
        if (Class.g == 0) {
            // goto LABEL_289;
        }
        Class.g[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef38ac2090  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 192)) > 0x3A) || (, !(_bittest64(&0x400000008000005, (int)(v139 + 64))))) {
            if (fO.class == 0) {
                // goto LABEL_18;
            }
            if (fO.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (fO.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, fO.class, fO.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (fO.g == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, fO.class, fO.g);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (fO.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, fO.class, fO.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 88) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 105) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (fO.class == 0) {
            // goto LABEL_18;
        }
        if (fO.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, fO.class, fO.c, arg4);
        v20 = env;
        if (fO.g == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, fO.class, fO.g);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (fO.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, fO.class, fO.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 192:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 194:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 250:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(53205, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 53205, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(53207, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 53207, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(53209, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 53209, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef38ac3ea0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = fO.a(arg0);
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

    // native EA: 0x46ef38ac4520  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (fO.class == 0) {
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
        if (fO.class == 0) {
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
        if (((int)(NativeSupport.raw(53208, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 53208, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(53211, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 53211, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(53212, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 53212, v79);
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
            super.<init>(v86, fO.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38ac56d0  (()V)
    // lift confidence: low
    private static void _b24235702466e6886f10f6502d174c84() {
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
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v107;
            int v115;
            int v120;
            int v122;
            int v124;
            long v126;
            int v127;
            long v129;
            int v130;
            long v132;
            int v133;
            long v135;
            int v136;
            int v138;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v157;
            int v158;
            long v165;
            long v170;
            long v172;
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v198;
            int v200;
            long v209;
            long v215;
            long v217;
            long v224;
            long v233;
            long v240;
            long v242;
            long v248;
            long v250;
            long v254;
            long v258;
            long v262;
            long v268;
            long v270;
            long v277;
            long v286;
            long v293;
            long v295;
            long v301;
            long v303;
            long v307;
            long v311;
            long v315;
            long v321;
            long v323;
            long v330;
            long v339;
            long v346;
            long v348;
            long v354;
            long v356;
            long v360;
            long v364;
            long v368;
            long v374;
            long v376;
            long v383;
            long v392;
            long v399;
            long v401;
            long v407;
            long v409;
            long v413;
            long v417;
            long v421;
            long v432;
            long v433;
            long v434;
            long v435;
            long v438;
            long v452;
            long v455;
            long v456;
            long v457;
            long v458;
            long v459;
            long v460;
            int v489;
            Object[] v490 = new Object[2];
            Object[] v492 = new Object[2];
            Object[] v494 = new Object[4];
            Object[] v496 = new Object[4];
            Object[] v497 = new Object[45];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v432 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v432 == 0) {
            // goto LABEL_411;
        }
        v432 = v432.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.rl == 0) {
            // goto LABEL_4;
        }
        v432 = odd.rl(v432);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fO.class == 0) {
            // goto LABEL_4;
        }
        if (fO.a == 0) {
            // goto LABEL_4;
        }
        fO.a = v432;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v432 = 105;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v432 = new Object[(int)v432];
        if (v432 == 0) {
            // goto LABEL_4;
        }
        if (fO.g == 0) {
            // goto LABEL_4;
        }
        fO.g = v432;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v432 = 105;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v432 = new String[(int)v432];
        if (v432 == 0) {
            // goto LABEL_4;
        }
        if (fO.h == 0) {
            // goto LABEL_4;
        }
        fO.h = v432;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fO.a == 0) {
            // goto LABEL_4;
        }
        fO.a();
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
        v434.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_411;
        }
        super.<init>(v434);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fO.class == 0) {
            // goto LABEL_4;
        }
        if (fO.f == 0) {
            // goto LABEL_4;
        }
        fO.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (fO.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = fO.a ^ 0x6D0C8E248B1;
        if (((int)(NativeSupport.raw(53222, v460))) != 0) {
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
            v460 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v460);
            v30 = sub_46EF4360ED20(env, 53222, v49);
        }
        v432 = Cipher.getInstance(v30);
        v433 = (int)(((int)(v432 >>> 32)) >>> 32);
        v433 = 2;
        if (((int)(NativeSupport.raw(53224, v459))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v459 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v459);
            v35 = sub_46EF4360ED20(env, 53224, v52);
        }
        v434.m256i_i64[0] = v35;
        v434.m256i_i64[0] = SecretKeyFactory.getInstance(v434);
        v434.m256i_i32[2] = 8;
        v39 = new byte[8];
        v434.m256i_i64[1] = v39;
        if (v39 != 0) {
            v434.m256i_i64[2] = v39;
            v434.m256i_i32[6] = 0;
            v435 = (int)(SHIBYTE(fO.a));
            if ((v434.m256i_i32[6] >= v39.length) || (v434.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_412;
            }
            NativeSupport.setByteArrayRegion(v39, v434.m256i_u32[6], 1, v435);
            do {
                v434.m256i_i64[2] = v434.m256i_i64[1];
                v434.m256i_i32[6] = 1;
                v435 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v434.m256i_i64[1] == 0) {
                    // goto LABEL_411;
                }
                v57 = v434.m256i_i64[1].length;
                if ((v434.m256i_i32[6] >= v57) || (v434.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v434.m256i_i64[1], v434.m256i_u32[6], 1, v435);
                if (0 >= 0xFF) {
                    v489 = *v434.m256i_i8;
                    *v434.m256i_i8 = v489;
                } else {
                    v54 = 0 + 1;
                }
                v434.m256i_i32[4] = ++v44;
                v434.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v434.m256i_i64[2] = new DESKeySpec();
            if (v434.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v434.m256i_u64[2]) = *(v434.m256i_u64[1]);
            v434.m256i_i64[1] = v434.m256i_i64[3];
            v434.m256i_i64[2] = v434.m256i_i64[3];
            v434.m256i_i64[3] = v434.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v434.m256i_i64[2] == 0) {
                // goto LABEL_411;
            }
            super.<init>(v434.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v434.m256i_i64[0] == 0) {
                // goto LABEL_411;
            }
            v434.m256i_i64[0] = v434.m256i_i64[0].generateSecret(v434.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v64 = new IvParameterSpec();
            v434.m256i_i64[1] = v64;
            if (v64 == 0) {
                // goto LABEL_4;
            }
            v434.m256i_i64[2] = v64;
            v434.m256i_i32[6] = 8;
            v434.m256i_i64[3] = new byte[8];
            if (v434.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v434.m256i_i64[2] == 0) {
                // goto LABEL_411;
            }
            super.<init>(v434.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v432 == 0) {
                // label LABEL_411:
                // label LABEL_412:
                // goto LABEL_4;
            }
            v432.init(v433);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v432 = 20;
            v69 = new long[20];
            if (v69 == 0) {
                // goto LABEL_4;
            }
            v432 = 0;
            if (((int)(NativeSupport.raw(53227, v458))) != 0) {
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
                v72 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v458 = v72.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v74 = NewGlobalRef(v458);
                v71 = sub_46EF4360ED20(env, 53227, v74);
            }
            v432 = sub_46EF4360F510(env, v71);
            v433 = 0;
            v434.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v71 == 0) {
                // goto LABEL_411;
            }
            v432 = v71.substring(v433);
            if (((int)(NativeSupport.raw(53231, v457))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v457 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v457);
                v83 = sub_46EF4360ED20(env, 53231, v86);
            }
            if (v432 != 0) {
                v432 = v432.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v433 = 0;
                v434.m256i_i64[0] = v432;
                v434.m256i_i32[2] = 0;
                if (v432 != 0) {
                    if ((v434.m256i_i32[2] < v432.length) && (v434.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v432, 0);
                        v434.m256i_i32[0] = *(v90 + v434.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v432, v90, 2);
                        v434.m256i_i64[0] = ((long)v434.m256i_u32[0]) << 56;
                        v434.m256i_i64[1] = v432;
                        v434.m256i_i32[4] = 1;
                        if ((v434.m256i_i32[4] < v432.length) && (v434.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v432, 0);
                            v434.m256i_i32[2] = *(v92 + v434.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v432, v92, 2);
                            v434.m256i_i64[2] = 2;
                            v434.m256i_i64[0] = ((long)v434.m256i_u8[8]) << 48;
                            v434.m256i_i64[1] = v432;
                            if ((v434.m256i_i32[4] < v432.length) && (v434.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v432, 0);
                                v434.m256i_i32[2] = *(v94 + v434.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v432, v94, 2);
                                v434.m256i_i64[2] = 3;
                                v434.m256i_i64[0] = ((long)v434.m256i_u8[8]) << 40;
                                v434.m256i_i64[1] = v432;
                                if ((v434.m256i_i32[4] < v432.length) && (v434.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v432, 0);
                                    v434.m256i_i32[2] = *(v96 + v434.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v432, v96, 2);
                                    v434.m256i_i64[2] = 4;
                                    v434.m256i_i64[0] = ((long)v434.m256i_u8[8]) << 32;
                                    v434.m256i_i64[1] = v432;
                                    if ((v434.m256i_i32[4] < v432.length) && (v434.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v432, 0);
                                        v434.m256i_i32[2] = *(v98 + v434.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v432, v98, 2);
                                        v434.m256i_i64[2] = 5;
                                        v434.m256i_i64[0] = (int)(v434.m256i_i32[2] << 24);
                                        v434.m256i_i64[1] = v432;
                                        if ((v434.m256i_i32[4] < v432.length) && (v434.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v432, 0);
                                            v434.m256i_i32[2] = *(v100 + v434.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v432, v100, 2);
                                            v434.m256i_i64[2] = 6;
                                            v434.m256i_i64[0] = v434.m256i_u8[8] << 16;
                                            v434.m256i_i64[1] = v432;
                                            if ((v434.m256i_i32[4] < v432.length) && (v434.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v432, 0);
                                                v434.m256i_i32[2] = *(v102 + v434.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v432, v102, 2);
                                                v434.m256i_i64[2] = 7;
                                                v434.m256i_i64[0] = (int)(v434.m256i_i16[4] << 8);
                                                v434.m256i_i64[1] = v432;
                                                if ((v434.m256i_i32[4] < v432.length) && (v434.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v432, 0);
                                                    v434.m256i_i32[2] = *(v104 + v434.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v432, v104, 2);
                                                    v434.m256i_i64[0] = v434.m256i_u8[8];
                                                    v434.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v434.m256i_u64[1]) = *v434.m256i_i8;
                                                    v434.m256i_i64[0] = v434.m256i_i64[2];
                                                    v434.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v434.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v452 = v432;
                                                            v434.m256i_i64[2] = v106;
                                                            v434.m256i_i32[6] = 0;
                                                            v435 = (int)(SHIBYTE(v434.m256i_i64[1]));
                                                            v120 = jni_558(env);
                                                            if (v434.m256i_i32[6] >= v120) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v434.m256i_u32[6], 1, v435);
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v434.m256i_i32[6] = 1;
                                                            v435 = (int)(SBYTE6(v434.m256i_i64[1]));
                                                            v122 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v434.m256i_i64[1], v434.m256i_u32[6], 1, v435);
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v434.m256i_i32[6] = 2;
                                                            v435 = (int)(SBYTE5(v434.m256i_i64[1]));
                                                            v124 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v434.m256i_i64[1], v434.m256i_u32[6], 1, v435);
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v434.m256i_i32[6] = 3;
                                                            v126 = (int)(v434.m256i_i64[1] >>> 32);
                                                            v126 = SBYTE4(v434.m256i_i64[1]);
                                                            v127 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v127) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v434.m256i_i64[1], v434.m256i_u32[6], 1, v126);
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v434.m256i_i32[6] = 4;
                                                            v129 = v434.m256i_i64[1] >> 24;
                                                            v129 = SBYTE3(v434.m256i_i64[1]);
                                                            v130 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v130) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v434.m256i_i64[1], v434.m256i_u32[6], 1, v129);
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v434.m256i_i32[6] = 5;
                                                            v132 = v434.m256i_i64[1] >> 16;
                                                            v132 = SBYTE2(v434.m256i_i64[1]);
                                                            v133 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v133) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v434.m256i_i64[1], v434.m256i_u32[6], 1, v132);
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v434.m256i_i32[6] = 6;
                                                            v135 = v434.m256i_i64[1] >> 8;
                                                            v135 = SBYTE1(v434.m256i_i64[1]);
                                                            v136 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v136) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v434.m256i_i64[1], v434.m256i_u32[6], 1, v135);
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v434.m256i_i32[6] = 7;
                                                            v435 = (int)(((int)(v434.m256i_i64[1] >>> 32)) >>> 32);
                                                            v435 = (byte)v434.m256i_i64[1];
                                                            v138 = v434.m256i_i64[1].length;
                                                            if ((v434.m256i_i32[6] >= v138) || (v434.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v434.m256i_i64[1], v434.m256i_u32[6], 1, v435);
                                                            v434.m256i_i64[1] = v432;
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v434.m256i_i64[1] == 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v434.m256i_i64[1] = v434.m256i_i64[1].doFinal(v434.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v434.m256i_i32[4] = 0;
                                                            if (v434.m256i_i64[1] == 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v142 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[4] >= v142) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v434.m256i_i64[1], 0);
                                                            v434.m256i_i32[2] = *(v143 + v434.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v434.m256i_i64[1], v143, 2);
                                                            v434.m256i_i64[1] = ((long)v434.m256i_u32[2]) << 56;
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v434.m256i_i32[6] = 1;
                                                            v144 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v434.m256i_i64[1], 0);
                                                            v434.m256i_i32[4] = *(v145 + v434.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v434.m256i_i64[1], v145, 2);
                                                            v434.m256i_i64[3] = 2;
                                                            v434.m256i_i64[1] = ((long)v434.m256i_u8[16]) << 48;
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v146 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v434.m256i_i64[1], 0);
                                                            v434.m256i_i32[4] = *(v147 + v434.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v434.m256i_i64[1], v147, 2);
                                                            v434.m256i_i64[3] = 3;
                                                            v434.m256i_i64[1] = ((long)v434.m256i_u8[16]) << 40;
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v148 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v434.m256i_i64[1], 0);
                                                            v434.m256i_i32[4] = *(v149 + v434.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v434.m256i_i64[1], v149, 2);
                                                            v434.m256i_i64[3] = 4;
                                                            v434.m256i_i64[1] = ((long)v434.m256i_u8[16]) << 32;
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v150 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v434.m256i_i64[1], 0);
                                                            v434.m256i_i32[4] = *(v151 + v434.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v434.m256i_i64[1], v151, 2);
                                                            v434.m256i_i64[3] = 5;
                                                            v434.m256i_i64[1] = (int)(v434.m256i_i32[4] << 24);
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v152 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v434.m256i_i64[1], 0);
                                                            v434.m256i_i32[4] = *(v153 + v434.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v434.m256i_i64[1], v153, 2);
                                                            v434.m256i_i64[3] = 6;
                                                            v434.m256i_i64[1] = v434.m256i_u8[16] << 16;
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v154 = v434.m256i_i64[1].length;
                                                            if (v434.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v434.m256i_i64[1], 0);
                                                            v434.m256i_i32[4] = *(v155 + v434.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v434.m256i_i64[1], v155, 2);
                                                            v434.m256i_i64[3] = 7;
                                                            v434.m256i_i64[1] = (int)(v434.m256i_i16[8] << 8);
                                                            v434.m256i_i64[2] = v434.m256i_i64[1];
                                                            v156 = v434.m256i_i64[1].length;
                                                            if ((v434.m256i_i32[6] >= v156) || (v434.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v434.m256i_i64[1], 0);
                                                            v434.m256i_i32[4] = *(v157 + v434.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v434.m256i_i64[1], v157, 2);
                                                            v434.m256i_i64[3] = 255;
                                                            v434.m256i_i64[1] = v434.m256i_u8[16];
                                                            *(v434.m256i_u64[1]) = *v434.m256i_i8;
                                                            v434.m256i_i64[0] = v434.m256i_i64[2];
                                                            if (v54 >= 0xFF) {
                                                            } else {
                                                                v158 = v54 + 1;
                                                            }
                                                            if (v434.m256i_i32[2] != 0) {
                                                                if (v69 == 0) {
                                                                    // goto LABEL_411;
                                                                }
                                                                if ((((int)v433) >= v69.length) || (((int)v433) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v69, (int)v433, 1, v434.m256i_i64[0]);
                                                                v432 = 8;
                                                                v433 = v452;
                                                                if (8 < ((int)v452)) {
                                                                    if (v158 == 255) {
                                                                    } else {
                                                                        v198 = v158 + 1;
                                                                    }
                                                                    v433 = 8;
                                                                    v200 = 8 + 8;
                                                                    v434.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(53235, v456))) != 0) {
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
                                                                    v456 = v170.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v172 = NewGlobalRef(v456);
                                                                    v165 = sub_46EF4360ED20(env, 53235, v172);
                                                                }
                                                                v432 = sub_46EF4360F510(env, v165);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v432 == 0) {
                                                                    // goto LABEL_411;
                                                                }
                                                                if ((((int)v165) >= v432.length) || (((int)v165) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v69, (int)v165, 1, v434.m256i_i64[0]);
                                                                v432 = 8;
                                                                v433 = v452;
                                                                if (8 >= ((int)v452)) {
                                                                    fO.d = v69;
                                                                    v209 = new ConcurrentHashMap();
                                                                    if (v209 != 0) {
                                                                        if (v209 == 0) {
                                                                            // goto LABEL_411;
                                                                        }
                                                                        super.<init>();
                                                                        fO.e = v209;
                                                                        v432 = 29603;
                                                                        v434.m256i_i64[0] = 0x4C6A1BC5FB96E799;
                                                                        v433 = fO.a ^ 0x4C6A1D153374AF28;
                                                                        if (((int)(NativeSupport.raw(53240, v438))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v215 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v217 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v217[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v217[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v217[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v224 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v215.findStatic();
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
                                                                            v233 = new Class[2];
                                                                            v233[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v233[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v240 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v242 = new Object[3];
                                                                            v242[0] = v215;
                                                                            v242[1] = "n";
                                                                            v242[2] = v240;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v438 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v438 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v248 = NewGlobalRef(v438);
                                                                            v438 = sub_46EF4360ED20(env, 53240, v248);
                                                                        }
                                                                        v250 = new Object[2];
                                                                        v254 = Integer.valueOf();
                                                                        v250[0] = v254;
                                                                        v258 = Long.valueOf();
                                                                        v250[1] = v258;
                                                                        v262 = InternalUtil.invokeSpread();
                                                                        v432 = v262.intValue();
                                                                        fO.r = (int)v432;
                                                                        v432 = 30209;
                                                                        v434.m256i_i64[0] = 0x28866CF9F280622A;
                                                                        v433 = fO.a ^ 0x28866A293A622A9B;
                                                                        if (((int)(NativeSupport.raw(53243, v438))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v268 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v270 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v270[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v270[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v270[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v277 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v268.findStatic();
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
                                                                            v286 = new Class[2];
                                                                            v286[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v286[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v293 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v295 = new Object[3];
                                                                            v295[0] = v268;
                                                                            v295[1] = "n";
                                                                            v295[2] = v293;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v438 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v438 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v301 = NewGlobalRef(v438);
                                                                            v438 = sub_46EF4360ED20(env, 53243, v301);
                                                                        }
                                                                        v303 = new Object[2];
                                                                        v307 = Integer.valueOf();
                                                                        v303[0] = v307;
                                                                        v311 = Long.valueOf();
                                                                        v303[1] = v311;
                                                                        v315 = InternalUtil.invokeSpread();
                                                                        v432 = v315.intValue();
                                                                        fO.p = (int)v432;
                                                                        v432 = 1765;
                                                                        v434.m256i_i64[0] = 0x29D1BCCA675312CD;
                                                                        v433 = fO.a ^ 0x29D1BA1AAFB15A7C;
                                                                        if (((int)(NativeSupport.raw(53245, v438))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v321 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v323 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v323[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v323[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v323[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v330 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v321.findStatic();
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
                                                                            v339 = new Class[2];
                                                                            v339[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v339[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v346 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v348 = new Object[3];
                                                                            v348[0] = v321;
                                                                            v348[1] = "n";
                                                                            v348[2] = v346;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v438 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v438 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v354 = NewGlobalRef(v438);
                                                                            v438 = sub_46EF4360ED20(env, 53245, v354);
                                                                        }
                                                                        v356 = new Object[2];
                                                                        v360 = Integer.valueOf();
                                                                        v356[0] = v360;
                                                                        v364 = Long.valueOf();
                                                                        v356[1] = v364;
                                                                        v368 = InternalUtil.invokeSpread();
                                                                        v432 = v368.intValue();
                                                                        fO.Q = (int)v432;
                                                                        v432 = 11305;
                                                                        v434.m256i_i64[0] = 0x73DB6F6C80933807;
                                                                        v433 = fO.a ^ 0x73DB69BC487170B6;
                                                                        if (((int)(NativeSupport.raw(53248, v438))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v374 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v376 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v376[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v376[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v376[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v383 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v374.findStatic();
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
                                                                            v392 = new Class[2];
                                                                            v392[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v392[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v399 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v401 = new Object[3];
                                                                            v401[0] = v374;
                                                                            v401[1] = "n";
                                                                            v401[2] = v399;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v438 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v438 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v407 = NewGlobalRef(v438);
                                                                            v438 = sub_46EF4360ED20(env, 53248, v407);
                                                                        }
                                                                        v409 = new Object[2];
                                                                        v413 = Integer.valueOf();
                                                                        v409[0] = v413;
                                                                        v417 = Long.valueOf();
                                                                        v409[1] = v417;
                                                                        v421 = InternalUtil.invokeSpread();
                                                                        v432 = v421.intValue();
                                                                        fO.b = (int)v432;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v158 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v158;
                                                            }
                                                            // label LABEL_187:
                                                            v433 = 8;
                                                            v115 = 8 + 8;
                                                            v434.m256i_i32[0] = v115;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v165 == 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v432 = v165.substring(v433);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(53237, v455))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v455 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v455);
                                                                v175 = sub_46EF4360ED20(env, 53237, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v432 == 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            v432 = v432.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v433 = v107;
                                                            v434.m256i_i64[0] = v432;
                                                            v434.m256i_i32[2] = 0;
                                                            if (v432 == 0) {
                                                                // goto LABEL_411;
                                                            }
                                                            if (v434.m256i_i32[2] >= v432.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v432, 0);
                                                            v434.m256i_i32[0] = *(v181 + v434.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v432, v181, 2);
                                                            v434.m256i_i64[0] = ((long)v434.m256i_u32[0]) << 56;
                                                            v434.m256i_i64[1] = v432;
                                                            v434.m256i_i32[4] = 1;
                                                            if (v434.m256i_i32[4] >= v432.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v432, 0);
                                                            v434.m256i_i32[2] = *(v183 + v434.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v432, v183, 2);
                                                            v434.m256i_i64[2] = 2;
                                                            v434.m256i_i64[0] = ((long)v434.m256i_u8[8]) << 48;
                                                            v434.m256i_i64[1] = v432;
                                                            if (v434.m256i_i32[4] >= v432.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v432, 0);
                                                            v434.m256i_i32[2] = *(v185 + v434.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v432, v185, 2);
                                                            v434.m256i_i64[2] = 3;
                                                            v434.m256i_i64[0] = ((long)v434.m256i_u8[8]) << 40;
                                                            v434.m256i_i64[1] = v432;
                                                            if (v434.m256i_i32[4] >= v432.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v432, 0);
                                                            v434.m256i_i32[2] = *(v187 + v434.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v432, v187, 2);
                                                            v434.m256i_i64[2] = 4;
                                                            v434.m256i_i64[0] = ((long)v434.m256i_u8[8]) << 32;
                                                            v434.m256i_i64[1] = v432;
                                                            if (v434.m256i_i32[4] >= v432.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v432, 0);
                                                            v434.m256i_i32[2] = *(v189 + v434.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v432, v189, 2);
                                                            v434.m256i_i64[2] = 5;
                                                            v434.m256i_i64[0] = (int)(v434.m256i_i32[2] << 24);
                                                            v434.m256i_i64[1] = v432;
                                                            if (v434.m256i_i32[4] >= v432.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v432, 0);
                                                            v434.m256i_i32[2] = *(v191 + v434.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v432, v191, 2);
                                                            v434.m256i_i64[2] = 6;
                                                            v434.m256i_i64[0] = v434.m256i_u8[8] << 16;
                                                            v434.m256i_i64[1] = v432;
                                                            if (v434.m256i_i32[4] >= v432.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v434.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v432, 0);
                                                            v434.m256i_i32[2] = *(v193 + v434.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v432, v193, 2);
                                                            v434.m256i_i64[2] = 7;
                                                            v434.m256i_i64[0] = (int)(v434.m256i_i16[4] << 8);
                                                            v434.m256i_i64[1] = v432;
                                                            if ((v434.m256i_i32[4] >= v432.length) || (v434.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v432, 0);
                                                            v434.m256i_i32[2] = *(v195 + v434.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v432, v195, 2);
                                                            *v434.m256i_i8 = v434.m256i_u8[8] | ((int)v434.m256i_u64[0]);
                                                            *(v434.m256i_u64[1]) = *v434.m256i_i8;
                                                            v434.m256i_i64[0] = v434.m256i_i64[2];
                                                            v434.m256i_i32[2] = 8;
                                                            v434.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
                                                            if (v434.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_411;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
