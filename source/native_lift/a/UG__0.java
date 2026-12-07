package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/UG
public class UG {

    private CFY k; // La/CFY;
    private int c; // I
    private int h; // I
    private int A; // I
    private mz n; // La/mz;
    private int d; // I
    private int U; // I
    private int t; // I
    private W5 W; // La/W5;
    static boolean s; // Z
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public UG() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41040720  ((I)I)
    // lift confidence: low
    public int F(int arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x279, ExceptionClear x15, ExceptionOccurred x27, GetIntField x4, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x67, IsInstanceOf x13, NewGlobalRef x25, NewObjectArray x98, NewStringUTF x50, SetBooleanField x2, SetIntField x3, SetObjectArrayElement x300, SetObjectField x1, Throw x4, ThrowNew x18
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef4104fd60  (()La/mz;)
    // lift confidence: low
    public mz Q() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v24;
            long v25;
            long v28;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v44;
            long v46;
            long v53;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v78;
            long v82;
            long v85;
            long v89;
            long v91;
            long v96;
            long v97;
            long v102;
            long v104;
            long v107;
            long v108;
            long v112;
            long v113;
            long v119;
            long v120;
            long v124;
            long v126;
            long v127;
            long v130;
            long v131;
            long v135;
            long v140;
            long v147;
            long v153;
            long v154;
            long v159;
            long v161;
            long v164;
            long v165;
            long v168;
            long v173;
            long v174;
            long v178;
            long v179;
            long v182;
            long v184;
            long v191;
            long v196;
            long v205;
            long v207;
            long v213;
            long v215;
            long v216;
            long v218;
            long v221;
            long v225;
            long v231;
            long v235;
            long v241;
            long v246;
            long v248;
            long v252;
            long v255;
            Object[] v256 = new Object[9];

        v7 = UG.a ^ 0xD12EC80390A;
        if (((int)(NativeSupport.raw(62234, stack))) == 0) {
            v44 = Object.lookup();
            return null;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v53 = MethodType.methodType();
            v255 = v44.findStatic();
            return null;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "c";
            v69[2] = v67;
            v75 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (UG.class == 0) {
            // goto LABEL_19;
        }
        if (UG.class == 0) {
            // goto LABEL_19;
        }
        v24 = env;
        if (UG.s == 0) {
            v25 = NativeSupport.raw(a1);
            // label LABEL_20:
            v28 = env;
            if (Pl.class == 0) {
                // goto LABEL_170;
            }
            if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
                // goto LABEL_171;
            }
            if (((int)(NativeSupport.raw(62236, stack))) != 0) {
                // label LABEL_23:
                v30 = env;
                v31 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                v31[0] = v25;
                v37 = Long.valueOf();
                v31[1] = v37;
                v38 = Long.valueOf();
                v31[2] = v38;
                v42 = InternalUtil.invokeSpread();
                if (v42 != 0) {
                    Throw();
                } else {
                    v221 = env;
                    if (NullPointerException.class == 0) {
                        v78 = NativeSupport.raw(a1);
                        // goto LABEL_97;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_65;
                // goto LABEL_96;
            }
            // label LABEL_65:
            v78 = NativeSupport.exceptionOccurred();
            // label LABEL_97:
            v28 = env;
            if (Pl.class == 0) {
                // goto LABEL_170;
            }
            if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
                // goto LABEL_171;
            }
            // label LABEL_99:
            // goto LABEL_100;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_96;
            }
            v82 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            // label LABEL_96:
            v78 = NativeSupport.raw(a1);
            // goto LABEL_97;
            NativeSupport.raw(a1, v82, 2, v85);
            if (methodType == 0) {
                // goto LABEL_65;
            }
            v89 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
            // goto LABEL_65;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_65;
            }
            v91 = env;
            if (self.findStatic == 0) {
                v78 = NativeSupport.raw(a1);
                // goto LABEL_97;
            }
            v246 = NativeSupport.raw(a1, aBxes);
            v77.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
            if (Pl.class == 0) {
                // label LABEL_215:
                NativeSupport.exceptionOccurred();
                // goto LABEL_209;
            }
            v96 = env;
            v97 = NativeSupport.raw(a1, 3, Class.class, 0, v246, v89);
            v96 = env;
            NativeSupport.raw(a1, v97, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_95;
            }
            v102 = env;
            if (Long.TYPE == 0) {
                v108 = NativeSupport.raw(a1);
                // goto LABEL_232;
            }
            v104 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v97[1] = v104;
            v97[2] = Long.TYPE;
            // label LABEL_95:
            // label LABEL_232:
            if ((v108 instanceof Pl) == 0) {
                // goto LABEL_244;
            }
            // label LABEL_100:
            if (((int)(NativeSupport.raw(62239, stack))) != 0) {
                // goto LABEL_101;
            }
            if (Object.class == 0) {
                // goto LABEL_117;
            }
            if (lookup == 0) {
                // goto LABEL_117;
            }
            v126 = Object.lookup();
            // goto LABEL_117;
            v112 = env;
            if (Class.class == 0) {
                // goto LABEL_154;
            }
            v140 = NativeSupport.raw(a1, 3, Class.class, 0);
            v112 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
            v112 = env;
            if (String.class == 0) {
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, v140, 1, String.class);
            v112 = env;
            if (MethodType.class == 0) {
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, v140, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_117;
            }
            v147 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            // goto LABEL_117;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_117;
            }
            v130 = env;
            v248 = NativeSupport.raw(a1, aBxes);
            v126.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v153 = env;
            v154 = NativeSupport.raw(a1, 3, Class.class, 0, v248, v147);
            v153 = env;
            NativeSupport.raw(a1, v154, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_153:
                v165 = NativeSupport.exceptionOccurred();
                // goto LABEL_242;
            }
            v159 = env;
            if (Long.TYPE == 0) {
                v165 = NativeSupport.raw(a1);
                // goto LABEL_242;
            }
            v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v154[1] = v161;
            v154[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_153;
            }
            v164 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_153;
            }
            v153 = env;
            v235 = NativeSupport.raw(a1, 3, Object.class, 0, v154);
            v235[0] = v126;
            v235[1] = "c";
            v235[2] = v164;
            v241 = NewGlobalRef(InternalUtil.spreadOf());
            // label LABEL_101:
            v112 = env;
            v113 = NativeSupport.raw(a1, 3, Object.class, 0);
            v113[0] = v108;
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            if (Long.class == 0) {
                // goto LABEL_117;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_117;
            }
            v119 = Long.valueOf();
            v113[1] = v119;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v120 = Long.valueOf();
            v113[2] = v120;
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_117;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_117;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_117;
            }
            v124 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (v124 != 0) {
                // label LABEL_113:
                Throw();
                // label LABEL_117:
                v127 = NativeSupport.exceptionOccurred();
                // goto LABEL_155;
            }
            // goto LABEL_216;
            // label LABEL_154:
            v127 = NativeSupport.raw(a1);
            // goto LABEL_155;
            // goto LABEL_153;
            v165 = NativeSupport.raw(a1);
            // label LABEL_242:
            if ((v165 instanceof Pl) != 0) {
                // goto LABEL_158;
            }
            // label LABEL_244:
            v179 = env;
            // goto LABEL_172;
            // goto LABEL_215;
            // label LABEL_211:
            v127 = NativeSupport.raw(a1);
            // goto LABEL_155;
            v96 = env;
            v225 = NativeSupport.raw(a1, 3, Object.class, 0, v97);
            v225[0] = v77;
            v225[1] = "c";
            v225[2] = v107;
            v231 = NewGlobalRef(InternalUtil.spreadOf());
            // goto LABEL_23;
            // goto LABEL_95;
            v108 = NativeSupport.raw(a1);
            // goto LABEL_232;
        }
        v252 = NativeSupport.raw(a1, UG.class, UG.s);
        if (NativeSupport.hasException()) {
            // label LABEL_19:
            v25 = NativeSupport.exceptionOccurred();
            // goto LABEL_20;
        }
        if (((int)v252) != 0) {
            // goto LABEL_68;
        }
        if (v19 != 0) {
            // goto LABEL_70;
        }
        if (self == 0) {
            v215 = env;
            if (NullPointerException.class == 0) {
                v216 = NativeSupport.raw(a1);
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_203;
            }
        }
        // label LABEL_203:
        v216 = NativeSupport.exceptionOccurred();
        // label LABEL_204:
        v218 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_209:
            // goto LABEL_171;
        }
        if ((NativeSupport.raw(a1, v216, Pl.class)) == 0) {
            if ((v216 instanceof Pl) != 0) {
                // goto LABEL_157;
            }
            // goto LABEL_171;
        }
        // goto LABEL_99;
        if (self == 0) {
            v130 = env;
            v131 = NativeSupport.raw(a1, AssertionError.class);
            if (v131 == 0) {
                // goto LABEL_117;
            }
            if (UG.class == 0) {
                // goto LABEL_117;
            }
            if (UG.class == 0) {
                // goto LABEL_117;
            }
            v135 = env;
            if (UG.b == 0) {
                // label LABEL_218:
                v127 = NativeSupport.raw(a1);
                // label LABEL_155:
                v28 = env;
                if ((NativeSupport.raw(a1, v127, Pl.class)) != 0) {
                    // label LABEL_157:
                    // label LABEL_158:
                    if (((int)(NativeSupport.raw(62243, stack))) == 0) {
                        v182 = Object.lookup();
                        return null;
                        v184 = new Class[3];
                        v184[0] = MethodHandles.Lookup.class;
                        v184[1] = String.class;
                        v184[2] = MethodType.class;
                        v191 = MethodType.methodType();
                        return null;
                        v182.findStatic();
                        return null;
                        v196 = new Class[3];
                        v196[0] = Object.class;
                        v196[1] = Long.TYPE;
                        v196[2] = Long.TYPE;
                        v205 = MethodType.methodType();
                        v207 = new Object[3];
                        v207[0] = v182;
                        v207[1] = "c";
                        v207[2] = v205;
                        v213 = NewGlobalRef(InternalUtil.spreadOf());
                    }
                    v168 = new Object[3];
                    v168[0] = v127;
                    v173 = Long.valueOf();
                    v168[1] = v173;
                    v174 = Long.valueOf();
                    v168[2] = v174;
                    v178 = InternalUtil.invokeSpread();
                    if (v178 == 0) {
                        return null;
                    }
                    v179 = env;
                    // label LABEL_172:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_171:
                v179 = env;
                // goto LABEL_172;
                // label LABEL_170:
                NativeSupport.raw(a1);
                // goto LABEL_171;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            if (AssertionError.class == 0) {
                // goto LABEL_117;
            }
            if (AssertionError.class == 0) {
                // goto LABEL_117;
            }
            if (self. >= init>) {
                // goto LABEL_117;
            }
            if (0x8B7822F6F462E546 != 0) {
                super.<init>(NativeSupport.raw(a1, UG.class, UG.b));
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                // goto LABEL_113;
            }
            // label LABEL_216:
            v135 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_117;
            // goto LABEL_218;
            // goto LABEL_211;
        }
        // label LABEL_68:
        // label LABEL_70:
    }

    // native EA: 0x46ef410528a0  ((La/zr;I)La/W5;)
    // lift confidence: low
    public W5 u(zr arg0, int arg1) {
        // assembly fallback; JNI calls observed: ExceptionCheck x210, ExceptionClear x31, ExceptionOccurred x71, GetIntField x3, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x30, NewGlobalRef x19, NewObjectArray x79, NewStringUTF x39, SetIntField x3, SetObjectArrayElement x235, SetObjectField x1, Throw x7, ThrowNew x14
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef4105e870  ((La/z1;)Z)
    // lift confidence: medium
    private static boolean lambda$targetBoxIn$0(z1 arg0) {
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4105e880  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef4105e890  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef4105f180  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x63CD;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (UG.f == 0) {
            // goto LABEL_206;
        }
        v158 = UG.f.get(v9);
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
        if (UG.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= UG.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(UG.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(UG.e, v40, 2);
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
        if (UG.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = UG.g.get(v158);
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
            if (((int)(NativeSupport.raw(62279, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 62279, v119);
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
            if (((int)(NativeSupport.raw(62280, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 62280, v125);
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
                        if (((int)(NativeSupport.raw(62282, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x470055002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 62282, v155);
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
            if (UG.class == 0) {
                // goto LABEL_185;
            }
            if (UG.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (UG.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, UG.class, UG.g);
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
        if (UG.f == 0) {
            // goto LABEL_206;
        }
        v158 = UG.f.putIfAbsent(v9);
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

    // native EA: 0x46ef41061490  ((IJIIJ)I)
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

    // native EA: 0x46ef41061590  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = UG.a(v73);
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

    // native EA: 0x46ef41062190  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (UG.class == 0) {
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
        if (((int)(NativeSupport.raw(62286, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 62286, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(62287, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 62287, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(62288, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 62288, v86);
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

    // native EA: 0x46ef41063400  ((JJ)I)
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
        if (UG.class == 0) {
            // goto LABEL_138;
        }
        if (UG.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (UG.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= UG.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (UG.j[0] != 0) {
            // goto LABEL_7;
        }
        if (UG.class == 0) {
            // goto LABEL_138;
        }
        if (UG.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (UG.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= UG.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((UG.i[0] != 0) && ((UG.i[0] instanceof String) != 0)) {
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
                    v62 = ((-46) + ((v5 >> 35) & 0x7F)) + ((((-46) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = UG.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (UG.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = UG.i[0].toCharArray();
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
                        if (UG.class == 0) {
                            break;
                        }
                        if (UG.j == 0) {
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
                        if (UG.j == 0) {
                            // goto LABEL_135;
                        }
                        UG.j[(int)v6] = v50;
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

    // native EA: 0x46ef410642c0  (()V)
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
            long v92;
            long v94;
            long v96;
            long v98;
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
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;
            Object[] v330 = new Object[3];
            Object[] v333 = new Object[4];
            Object[] v335 = new Object[4];
            Object[] v337 = new Object[5];
            Object[] v339 = new Object[8];
            Object[] v342 = new Object[8];
            Object[] v345 = new Object[4];
            Object[] v346 = new Object[4];
            Object[] v347 = new Object[4];
            Object[] v348 = new Object[6];
            Object[] v350 = new Object[6];
            Object[] v351 = new Object[6];
            Object[] v352 = new Object[6];
            Object[] v353 = new Object[6];
            Object[] v354 = new Object[6];
            Object[] v355 = new Object[6];
            Object[] v356 = new Object[6];
            Object[] v357 = new Object[6];
            Object[] v358 = new Object[6];
            Object[] v359 = new Object[6];
            Object[] v360 = new Object[6];
            Object[] v361 = new Object[6];
            Object[] v362 = new Object[6];
            Object[] v363 = new Object[6];
            Object[] v364 = new Object[6];
            Object[] v365 = new Object[6];
            Object[] v366 = new Object[8];
            Object[] v367 = new Object[11];
            Object[] v369 = new Object[19];

        if (((int)(NativeSupport.raw(62289, v264))) != 0) {
            if (UG.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x220063001F0043);
            v264 = v35.intern();
            v37 = NewGlobalRef(v264);
            v264 = sub_46EF4360ED20(env, 62289, v37);
            if (UG.i != 0) {
                // label LABEL_7:
                UG.i[0] = v264;
                if (((int)(NativeSupport.raw(62290, v263))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x1A001900130006);
                    v263 = v39.intern();
                    v41 = NewGlobalRef(v263);
                    v263 = sub_46EF4360ED20(env, 62290, v41);
                }
                UG.i[1] = v263;
                if (((int)(NativeSupport.raw(62291, v262))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x5A000E0031001D);
                    v262 = v42.intern();
                    v44 = NewGlobalRef(v262);
                    v262 = sub_46EF4360ED20(env, 62291, v44);
                }
                UG.i[2] = v262;
                if (((int)(NativeSupport.raw(62292, v261))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0xB000B0067005E);
                    v261 = v45.intern();
                    v47 = NewGlobalRef(v261);
                    v261 = sub_46EF4360ED20(env, 62292, v47);
                }
                UG.i[3] = v261;
                if (((int)(NativeSupport.raw(62293, v260))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0xF007100620002);
                    v260 = v48.intern();
                    v50 = NewGlobalRef(v260);
                    v260 = sub_46EF4360ED20(env, 62293, v50);
                }
                UG.i[4] = v260;
                if (((int)(NativeSupport.raw(62294, v259))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x3D0044007B006E);
                    v259 = v51.intern();
                    v53 = NewGlobalRef(v259);
                    v259 = sub_46EF4360ED20(env, 62294, v53);
                }
                UG.i[5] = v259;
                if (((int)(NativeSupport.raw(62295, v258))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x39005000420007);
                    v258 = v54.intern();
                    v56 = NewGlobalRef(v258);
                    v258 = sub_46EF4360ED20(env, 62295, v56);
                }
                UG.i[6] = v258;
                UG.i[7] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(62296, v257))) != 0) {
                    if (UG.j != 0) {
                        // goto LABEL_35;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v257 = v57.intern();
                    v59 = NewGlobalRef(v257);
                    v257 = sub_46EF4360ED20(env, 62296, v59);
                    if (UG.j != 0) {
                        // label LABEL_35:
                        UG.j[7] = v257;
                        if (((int)(NativeSupport.raw(62297, v256))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x6B005E00020074);
                            v256 = v60.intern();
                            v62 = NewGlobalRef(v256);
                            v256 = sub_46EF4360ED20(env, 62297, v62);
                        }
                        UG.i[8] = v256;
                        UG.i[9] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(62298, v255))) != 0) {
                            if (UG.j != 0) {
                                // label LABEL_48:
                                UG.j[9] = v255;
                                if (((int)(NativeSupport.raw(62299, v254))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x7F0022002F0071);
                                    v254 = v66.intern();
                                    v68 = NewGlobalRef(v254);
                                    v254 = sub_46EF4360ED20(env, 62299, v68);
                                }
                                UG.i[10] = v254;
                                if (((int)(NativeSupport.raw(62300, v253))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0xA006500650009);
                                    v253 = v69.intern();
                                    v71 = NewGlobalRef(v253);
                                    v253 = sub_46EF4360ED20(env, 62300, v71);
                                }
                                UG.i[11] = v253;
                                if (((int)(NativeSupport.raw(62301, v252))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x27001300610073);
                                    v252 = v72.intern();
                                    v74 = NewGlobalRef(v252);
                                    v252 = sub_46EF4360ED20(env, 62301, v74);
                                }
                                UG.i[12] = v252;
                                if (((int)(NativeSupport.raw(62302, v251))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v75 = NativeSupport.newString(stack);
                                    v251 = v75.intern();
                                    v77 = NewGlobalRef(v251);
                                    v251 = sub_46EF4360ED20(env, 62302, v77);
                                }
                                UG.i[13] = v251;
                                if (((int)(NativeSupport.raw(62303, v250))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x4C005800250010);
                                    v250 = v78.intern();
                                    v80 = NewGlobalRef(v250);
                                    v250 = sub_46EF4360ED20(env, 62303, v80);
                                }
                                UG.i[14] = v250;
                                if (((int)(NativeSupport.raw(62304, v249))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x5F004B00330043);
                                    v249 = v81.intern();
                                    v83 = NewGlobalRef(v249);
                                    v249 = sub_46EF4360ED20(env, 62304, v83);
                                }
                                UG.i[15] = v249;
                                UG.i[16] = Double.TYPE;
                                if (((int)(NativeSupport.raw(62305, v248))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v92 = NativeSupport.newString(stack);
                                    v248 = v92.intern();
                                    v94 = NewGlobalRef(v248);
                                    v248 = sub_46EF4360ED20(env, 62305, v94);
                                }
                                if (UG.j != 0) {
                                    UG.j[16] = v248;
                                    if (((int)(NativeSupport.raw(62306, v247))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x67000900290009);
                                        v247 = v96.intern();
                                        v98 = NewGlobalRef(v247);
                                        v247 = sub_46EF4360ED20(env, 62306, v98);
                                    }
                                    UG.i[17] = v247;
                                    UG.i[18] = Float.TYPE;
                                    if (((int)(NativeSupport.raw(62307, v246))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v107 = NativeSupport.newString(stack);
                                        v246 = v107.intern();
                                        v109 = NewGlobalRef(v246);
                                        v246 = sub_46EF4360ED20(env, 62307, v109);
                                    }
                                    if (UG.j != 0) {
                                        UG.j[18] = v246;
                                        if (((int)(NativeSupport.raw(62308, v245))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&0x34003D00280012);
                                            v245 = v111.intern();
                                            v113 = NewGlobalRef(v245);
                                            v245 = sub_46EF4360ED20(env, 62308, v113);
                                        }
                                        UG.i[19] = v245;
                                        if (((int)(NativeSupport.raw(62310, v244))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(stack);
                                            v244 = v115.intern();
                                            v117 = NewGlobalRef(v244);
                                            v244 = sub_46EF4360ED20(env, 62310, v117);
                                        }
                                        UG.i[20] = v244;
                                        if (((int)(NativeSupport.raw(62311, v243))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x18001B00690012);
                                            v243 = v119.intern();
                                            v121 = NewGlobalRef(v243);
                                            v243 = sub_46EF4360ED20(env, 62311, v121);
                                        }
                                        UG.i[21] = v243;
                                        if (((int)(NativeSupport.raw(62312, v242))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&0x32000C0021003F);
                                            v242 = v123.intern();
                                            v125 = NewGlobalRef(v242);
                                            v242 = sub_46EF4360ED20(env, 62312, v125);
                                        }
                                        UG.i[22] = v242;
                                        if (((int)(NativeSupport.raw(62313, v241))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            v241 = v127.intern();
                                            v129 = NewGlobalRef(v241);
                                            v241 = sub_46EF4360ED20(env, 62313, v129);
                                        }
                                        UG.i[23] = v241;
                                        if (((int)(NativeSupport.raw(62315, v240))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(stack);
                                            v240 = v131.intern();
                                            v133 = NewGlobalRef(v240);
                                            v240 = sub_46EF4360ED20(env, 62315, v133);
                                        }
                                        UG.i[24] = v240;
                                        if (((int)(NativeSupport.raw(62316, v239))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v239 = v135.intern();
                                            v137 = NewGlobalRef(v239);
                                            v239 = sub_46EF4360ED20(env, 62316, v137);
                                        }
                                        UG.i[25] = v239;
                                        if (((int)(NativeSupport.raw(62317, v238))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(stack);
                                            v238 = v139.intern();
                                            v141 = NewGlobalRef(v238);
                                            v238 = sub_46EF4360ED20(env, 62317, v141);
                                        }
                                        UG.i[26] = v238;
                                        if (((int)(NativeSupport.raw(62318, v237))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v237 = v143.intern();
                                            v145 = NewGlobalRef(v237);
                                            v237 = sub_46EF4360ED20(env, 62318, v145);
                                        }
                                        UG.i[27] = v237;
                                        if (((int)(NativeSupport.raw(62319, v236))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v236 = v147.intern();
                                            v149 = NewGlobalRef(v236);
                                            v236 = sub_46EF4360ED20(env, 62319, v149);
                                        }
                                        UG.i[28] = v236;
                                        if (((int)(NativeSupport.raw(62320, v235))) != 0) {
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
                                            v151 = NativeSupport.newString(stack);
                                            v235 = v151.intern();
                                            v153 = NewGlobalRef(v235);
                                            v235 = sub_46EF4360ED20(env, 62320, v153);
                                        }
                                        UG.i[29] = v235;
                                        if (((int)(NativeSupport.raw(62339, v234))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(stack);
                                            v234 = v155.intern();
                                            v157 = NewGlobalRef(v234);
                                            v234 = sub_46EF4360ED20(env, 62339, v157);
                                        }
                                        UG.i[30] = v234;
                                        if (((int)(NativeSupport.raw(62340, v233))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v233 = v159.intern();
                                            v161 = NewGlobalRef(v233);
                                            v233 = sub_46EF4360ED20(env, 62340, v161);
                                        }
                                        UG.i[31] = v233;
                                        if (((int)(NativeSupport.raw(62341, v232))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v232 = v163.intern();
                                            v165 = NewGlobalRef(v232);
                                            v232 = sub_46EF4360ED20(env, 62341, v165);
                                        }
                                        UG.i[32] = v232;
                                        if (((int)(NativeSupport.raw(62342, v231))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v231 = v167.intern();
                                            v169 = NewGlobalRef(v231);
                                            v231 = sub_46EF4360ED20(env, 62342, v169);
                                        }
                                        UG.i[33] = v231;
                                        if (((int)(NativeSupport.raw(62343, v230))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(stack);
                                            v230 = v171.intern();
                                            v173 = NewGlobalRef(v230);
                                            v230 = sub_46EF4360ED20(env, 62343, v173);
                                        }
                                        UG.i[34] = v230;
                                        if (((int)(NativeSupport.raw(62344, v229))) != 0) {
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
                                            v175 = NativeSupport.newString(stack);
                                            v229 = v175.intern();
                                            v177 = NewGlobalRef(v229);
                                            v229 = sub_46EF4360ED20(env, 62344, v177);
                                        }
                                        UG.i[35] = v229;
                                        if (((int)(NativeSupport.raw(62345, v228))) != 0) {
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
                                            v179 = NativeSupport.newString(stack);
                                            v228 = v179.intern();
                                            v181 = NewGlobalRef(v228);
                                            v228 = sub_46EF4360ED20(env, 62345, v181);
                                        }
                                        UG.i[36] = v228;
                                        if (((int)(NativeSupport.raw(62346, v227))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v227 = v183.intern();
                                            v185 = NewGlobalRef(v227);
                                            v227 = sub_46EF4360ED20(env, 62346, v185);
                                        }
                                        UG.i[37] = v227;
                                        if (((int)(NativeSupport.raw(62347, v226))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v226 = v187.intern();
                                            v189 = NewGlobalRef(v226);
                                            v226 = sub_46EF4360ED20(env, 62347, v189);
                                        }
                                        UG.i[38] = v226;
                                        if (((int)(NativeSupport.raw(62348, v225))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v225 = v191.intern();
                                            v193 = NewGlobalRef(v225);
                                            v225 = sub_46EF4360ED20(env, 62348, v193);
                                        }
                                        UG.i[39] = v225;
                                        if (((int)(NativeSupport.raw(62349, v224))) != 0) {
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
                                            v195 = NativeSupport.newString(stack);
                                            v224 = v195.intern();
                                            v197 = NewGlobalRef(v224);
                                            v224 = sub_46EF4360ED20(env, 62349, v197);
                                        }
                                        UG.i[40] = v224;
                                        if (((int)(NativeSupport.raw(62350, v223))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v223 = v199.intern();
                                            v201 = NewGlobalRef(v223);
                                            v223 = sub_46EF4360ED20(env, 62350, v201);
                                        }
                                        UG.i[41] = v223;
                                        if (((int)(NativeSupport.raw(62351, v222))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v203 = NativeSupport.newString(stack);
                                            v222 = v203.intern();
                                            v205 = NewGlobalRef(v222);
                                            v222 = sub_46EF4360ED20(env, 62351, v205);
                                        }
                                        UG.i[42] = v222;
                                        if (((int)(NativeSupport.raw(62352, v221))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v221 = v207.intern();
                                            v209 = NewGlobalRef(v221);
                                            v221 = sub_46EF4360ED20(env, 62352, v209);
                                        }
                                        UG.i[43] = v221;
                                        if (((int)(NativeSupport.raw(62353, v220))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v220 = v211.intern();
                                            v213 = NewGlobalRef(v220);
                                            v220 = sub_46EF4360ED20(env, 62353, v213);
                                        }
                                        UG.i[44] = v220;
                                        if (((int)(NativeSupport.raw(62354, v219))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v219 = v215.intern();
                                            v217 = NewGlobalRef(v219);
                                            v219 = sub_46EF4360ED20(env, 62354, v217);
                                        }
                                        UG.i[45] = v219;
                                        return;
                                    }
        }
                                // label LABEL_177:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v255 = v63.intern();
                            v65 = NewGlobalRef(v255);
                            v255 = sub_46EF4360ED20(env, 62298, v65);
                            if (UG.j != 0) {
                                // goto LABEL_48;
                            }
                        }
                        // goto LABEL_177;
                    }
                }
                // goto LABEL_177;
            }
        }
        // goto LABEL_177;
    }

    // native EA: 0x46ef41069020  ((JJ)Ljava/lang/Class;)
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

        v53 = UG.a(arg0);
        v54 = v53;
        if (UG.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= UG.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((UG.i[0] == 0) || (v15 = UG.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((UG.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (UG.class == 0) {
            // goto LABEL_41;
        }
        if (UG.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (UG.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, UG.class, UG.j);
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
        if (UG.class == 0) {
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
        if (UG.class == 0) {
            // goto LABEL_41;
        }
        if (UG.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, UG.class, UG.i);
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

    // native EA: 0x46ef41069800  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41069c80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (UG.class == 0) {
            // goto LABEL_4;
        }
        if (UG.a == 0) {
            // goto LABEL_4;
        }
        v30 = UG.a(arg0);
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
                if (UG.class == 0) {
                    // goto LABEL_4;
                }
                if (UG.b == 0) {
                    // goto LABEL_4;
                }
                v30 = UG.b(v30);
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

    // native EA: 0x46ef4106a060  ((JJ)Ljava/lang/reflect/Field;)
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

        if (UG.class == 0) {
            // goto LABEL_4;
        }
        if (UG.a == 0) {
            // goto LABEL_4;
        }
        v150 = UG.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UG.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (UG.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= UG.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (UG.i[0] != 0) {
            v16 = UG.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (UG.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (UG.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < UG.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (UG.j[0] != 0) {
                        v150 = UG.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (UG.j[0] != 0) {
                            v150 = UG.j[0].substring(v151);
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
                            if (UG.class == 0) {
                                // goto LABEL_4;
                            }
                            if (UG.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = UG.b(v150);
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
                            if (UG.j[0] != 0) {
                                v150 = UG.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (UG.j[0] != 0) {
                                    v150 = UG.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (UG.j[0] != 0) {
                                        v150 = UG.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = UG.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (UG.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = UG.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (UG.i == 0) {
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
                                                if (UG.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                UG.i[(int)v151] = v124;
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
                                                        if (UG.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (UG.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = UG.b(v150);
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
                                            if (UG.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = UG.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(62309, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 62309, v94);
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
                                                if (((int)(NativeSupport.raw(62314, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 62314, v148);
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
                                            if (UG.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = UG.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = UG.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (UG.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (UG.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = UG.b(&0x5FC55B49BB257);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = UG.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (UG.class == 0) {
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
        v108 = UG.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (UG.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = UG.i[0].getKey();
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

    // native EA: 0x46ef4106c040  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4106c7c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (UG.class == 0) {
            // goto LABEL_4;
        }
        if (UG.a == 0) {
            // goto LABEL_4;
        }
        v37 = UG.a(arg0);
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
                if (UG.class == 0) {
                    // goto LABEL_4;
                }
                if (UG.b == 0) {
                    // goto LABEL_4;
                }
                v37 = UG.b(v37);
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

    // native EA: 0x46ef4106cc20  ((JJ)Ljava/lang/reflect/Method;)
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

        if (UG.class == 0) {
            // goto LABEL_4;
        }
        if (UG.a == 0) {
            // goto LABEL_4;
        }
        v315 = UG.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UG.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (UG.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= UG.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((UG.i[0] == 0) || (v16 = UG.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = UG.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (UG.i[0] != 0) {
                v315 = UG.i[0].getKey();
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
        if (UG.class == 0) {
            // goto LABEL_4;
        }
        if (UG.b == 0) {
            // goto LABEL_4;
        }
        v315 = UG.b(v315);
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
                if (UG.class == 0) {
                    // goto LABEL_4;
                }
                if (UG.b == 0) {
                    // goto LABEL_4;
                }
                v315 = UG.b(v315);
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
        if (UG.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (UG.a == 0) {
                // goto LABEL_4;
            }
            v315 = UG.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (((int)(NativeSupport.raw(62321, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 62321, v105);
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
                v315 = UG.b(&0x5FC55B49BB257);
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
                            if (UG.class == 0) {
                                // goto LABEL_4;
                            }
                            if (UG.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = UG.b(v315);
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
                        if (UG.i == 0) {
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
                        if (UG.i == 0) {
                            // goto LABEL_289;
                        }
                        UG.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(62322, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 62322, v172);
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
                        if (((int)(NativeSupport.raw(62323, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 62323, v197);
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
                        if (UG.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = UG.i[0].getName();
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
                        if (UG.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = UG.i[0].getName();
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
                                if (((int)(NativeSupport.raw(62324, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 62324, v223);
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
                        if (UG.class == 0) {
                            // goto LABEL_4;
                        }
                        if (UG.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = UG.b(&0x5FC55B49BB257);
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
            if (UG.class == 0) {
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

    // native EA: 0x46ef41070140  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 89)) > 0x10) || (, !(_bittest(&81921, (int)(v139 - 89))))) {
            if (((int)v139) != 236) {
                if (UG.class == 0) {
                    // goto LABEL_19;
                }
                if (UG.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (UG.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, UG.class, UG.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (UG.i == 0) {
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
                v139 = NativeSupport.raw(a1, UG.class, UG.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (UG.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, UG.class, UG.a, arg4);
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
                                    if (v139 == 99) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 115) {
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
        if (UG.class == 0) {
            // goto LABEL_19;
        }
        if (UG.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, UG.class, UG.c, arg4);
        v20 = env;
        if (UG.i == 0) {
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
        v139 = NativeSupport.raw(a1, UG.class, UG.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (UG.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, UG.class, UG.a, arg4);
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
                            case 89:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 236:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 105:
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
        if (((int)(NativeSupport.raw(62325, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 62325, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(62326, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 62326, v111);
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
        if (((int)(NativeSupport.raw(62327, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 62327, v114);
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

    // native EA: 0x46ef41071f50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = UG.a(arg0);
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

    // native EA: 0x46ef410725d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (UG.class == 0) {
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
        if (UG.class == 0) {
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
        if (((int)(NativeSupport.raw(62328, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 62328, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(62329, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 62329, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(62330, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 62330, v79);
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
            super.<init>(v86, UG.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41073780  (()V)
    // lift confidence: low
    private static void _54808b41f72782448aeccfcd147ebb3f() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v65;
            int v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v90;
            long v95;
            long v96;
            long v98;
            long v103;
            long v104;
            long v106;
            long v110;
            long v114;
            int v115;
            int v116;
            long v122;
            int v125;
            long v133;
            long v138;
            long v140;
            long v141;
            long v143;
            int v147;
            long v151;
            long v152;
            long v154;
            long v158;
            long v160;
            long v162;
            long v164;
            long v166;
            long v168;
            long v170;
            long v172;
            long v174;
            int v178;
            int v180;
            long v182;
            int v183;
            long v185;
            int v186;
            long v188;
            int v189;
            long v191;
            int v192;
            int v194;
            int v198;
            long v199;
            int v200;
            long v201;
            int v202;
            long v203;
            int v204;
            long v205;
            int v206;
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v213;
            int v220;
            int v225;
            int v226;
            long v235;
            long v246;
            long v247;
            long v250;
            long v256;
            long v257;
            long v258;
            long v259;
            int v275;
            long v276;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            int v323;
            int v326;
            Object[] v327 = new Object[2];
            Object[] v329 = new Object[2];
            Object[] v331 = new Object[4];
            Object[] v333 = new Object[4];
            Object[] v334 = new Object[6];
            Object[] v335 = new Object[17];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v256 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v256 == 0) {
            // goto LABEL_287;
        }
        v256 = v256.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Wf == 0) {
            // goto LABEL_4;
        }
        v256 = odd.Wf(v256);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UG.class == 0) {
            // goto LABEL_4;
        }
        if (UG.a == 0) {
            // goto LABEL_4;
        }
        UG.a = v256;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v256 = 46;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v256 = new Object[(int)v256];
        if (v256 == 0) {
            // goto LABEL_4;
        }
        if (UG.i == 0) {
            // goto LABEL_4;
        }
        UG.i = v256;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v256 = 46;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v256 = new String[(int)v256];
        if (v256 == 0) {
            // goto LABEL_4;
        }
        if (UG.j == 0) {
            // goto LABEL_4;
        }
        UG.j = v256;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UG.a == 0) {
            // goto LABEL_4;
        }
        UG.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UG.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = UG.a ^ 0x2773415F7BC6;
        if (((int)(NativeSupport.raw(62331, v286))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v286 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v286);
            v24 = sub_46EF4360ED20(a1, 62331, v44);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v256 = Cipher.getInstance(v24);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v257 = (int)(((int)(v256 >>> 32)) >>> 32);
        v257 = 2;
        if (((int)(NativeSupport.raw(62332, v285))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v285 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v285);
            v29 = sub_46EF4360ED20(a1, 62332, v47);
        }
        v258.m256i_i64[0] = v29;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v258.m256i_i64[0] = SecretKeyFactory.getInstance(v258);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v258.m256i_i32[2] = 8;
        v33 = new byte[8];
        v258.m256i_i64[1] = v33;
        if (v33 == 0) {
            // goto LABEL_4;
        }
        v258.m256i_i64[2] = v33;
        v258.m256i_i32[6] = 0;
        v35 = HIBYTE(UG.a);
        v259 = (int)(((int)(v35 >>> 32)) >>> 32);
        v275 = (byte)v35;
        v259 = (byte)v35;
        if ((v258.m256i_i32[6] >= v33.length) || (v258.m256i_i32[6] < 0)) {
            // goto LABEL_256;
        }
        NativeSupport.setByteArrayRegion(v33, v258.m256i_u32[6], 1, v259);
        do {
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v258.m256i_i32[6] = 1;
            v259 = (int)((byte)(((long)(v23 << 8)) >> 56));
            if (v258.m256i_i64[1] == 0) {
                // goto LABEL_287;
            }
            v52 = v258.m256i_i64[1].length;
            if ((v258.m256i_i32[6] >= v52) || (v258.m256i_i32[6] < 0)) {
                // goto LABEL_256;
            }
            NativeSupport.setByteArrayRegion(v258.m256i_i64[1], v258.m256i_u32[6], 1, v259);
            if (0 >= 0xFF) {
                v326 = *v258.m256i_i8;
                *v258.m256i_i8 = v326;
            } else {
                v49 = 0 + 1;
            }
            v258.m256i_i32[4] = ++v39;
            v258.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v258.m256i_i64[2] = new DESKeySpec();
        if (v258.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v258.m256i_u64[2]) = *(v258.m256i_u64[1]);
        v258.m256i_i64[1] = v258.m256i_i64[3];
        v258.m256i_i64[2] = v258.m256i_i64[3];
        v258.m256i_i64[3] = v258.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v258.m256i_i64[2] == 0) {
            // goto LABEL_287;
        }
        super.<init>(v258.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v258.m256i_i64[0] == 0) {
            // goto LABEL_287;
        }
        v258.m256i_i64[0] = v258.m256i_i64[0].generateSecret(v258.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v59 = new IvParameterSpec();
        v258.m256i_i64[1] = v59;
        if (v59 == 0) {
            // goto LABEL_4;
        }
        v258.m256i_i64[2] = v59;
        v258.m256i_i32[6] = 8;
        v258.m256i_i64[3] = new byte[8];
        if (v258.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v258.m256i_i64[2] == 0) {
            // goto LABEL_287;
        }
        super.<init>(v258.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v256 == 0) {
            // goto LABEL_287;
        }
        v256.init(v257);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(62333, v284))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v77 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v284 = v77.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v79 = NewGlobalRef(v284);
            v64 = sub_46EF4360ED20(a1, 62333, v79);
        }
        v257 = -1;
        if (((int)(NativeSupport.raw(62334, v283))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v80 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v283 = v80.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v82 = NewGlobalRef(v283);
            v65 = sub_46EF4360ED20(a1, 62334, v82);
        }
        v258.m256i_i64[0] = v65;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.getBytes == 0) {
            // goto LABEL_4;
        }
        if (v64 == 0) {
            // goto LABEL_287;
        }
        v257 = v64.getBytes(v258);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v258.m256i_i64[0] = v257;
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.doFinal == 0) {
            // goto LABEL_4;
        }
        if (v256 == 0) {
            // goto LABEL_287;
        }
        v257 = v256.doFinal(v258);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UG.class == 0) {
            // goto LABEL_4;
        }
        if (UG.a == 0) {
            // goto LABEL_4;
        }
        v257 = UG.a(v257);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.intern == 0) {
            // goto LABEL_4;
        }
        if (v257 == 0) {
            // goto LABEL_287;
        }
        v257 = v257.intern();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v49 == 255) {
        } else {
            v76 = v49 + 1;
        }
        if (UG.class == 0) {
            // goto LABEL_4;
        }
        if (UG.b == 0) {
            // goto LABEL_4;
        }
        UG.b = v257;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v90 = new HashMap();
        if (v90 == 0) {
            // goto LABEL_4;
        }
        v258.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v90 == 0) {
            // goto LABEL_287;
        }
        super.<init>(v258);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UG.class == 0) {
            // goto LABEL_4;
        }
        if (UG.g == 0) {
            // goto LABEL_4;
        }
        UG.g = v90;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(62335, v282))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v96 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v282 = v96.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v98 = NewGlobalRef(v282);
            v95 = sub_46EF4360ED20(a1, 62335, v98);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v256 = Cipher.getInstance(v95);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v257 = (int)(((int)(v256 >>> 32)) >>> 32);
        v257 = 2;
        if (((int)(NativeSupport.raw(62336, v281))) != 0) {
        } else {
            __rdtsc();
            v104 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v281 = v104.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v106 = NewGlobalRef(v281);
            v103 = sub_46EF4360ED20(a1, 62336, v106);
        }
        v258.m256i_i64[0] = v103;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v258.m256i_i64[0] = SecretKeyFactory.getInstance(v258);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v258.m256i_i32[2] = 8;
        v110 = new byte[8];
        v258.m256i_i64[1] = v110;
        if (v110 == 0) {
            // goto LABEL_4;
        }
        v258.m256i_i64[2] = v110;
        v258.m256i_i32[6] = 0;
        v259 = __PAIR64__((int)(v35 >>> 32), v275);
        if ((v258.m256i_i32[6] >= v110.length) || (v258.m256i_i32[6] < 0)) {
            // label LABEL_256:
            // goto LABEL_288;
        }
        NativeSupport.setByteArrayRegion(v110, v258.m256i_u32[6], 1, v259);
        do {
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v258.m256i_i32[6] = 1;
            v122 = ((long)(v23 << 8)) >> 56;
            v259 = (int)(((int)(v122 >>> 32)) >>> 32);
            v259 = (byte)v122;
            if (v258.m256i_i64[1] == 0) {
                // goto LABEL_287;
            }
            v125 = v258.m256i_i64[1].length;
            if ((v258.m256i_i32[6] >= v125) || (v258.m256i_i32[6] < 0)) {
                // goto LABEL_256;
            }
            NativeSupport.setByteArrayRegion(v258.m256i_i64[1], v258.m256i_u32[6], 1, v259);
            if (v76 >= 0xFF) {
                v323 = *v258.m256i_i8;
                *v258.m256i_i8 = v323;
            } else {
                ++v116;
            }
            v258.m256i_i32[4] = ++v115;
            v258.m256i_i32[6] = 8;
            v114 = 8 + 8;
        } while (8 != 56);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v258.m256i_i64[2] = new DESKeySpec();
        if (v258.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v258.m256i_u64[2]) = *(v258.m256i_u64[1]);
        v258.m256i_i64[1] = v258.m256i_i64[3];
        v258.m256i_i64[2] = v258.m256i_i64[3];
        v258.m256i_i64[3] = v258.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v258.m256i_i64[2] == 0) {
            // goto LABEL_287;
        }
        super.<init>(v258.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v258.m256i_i64[0] == 0) {
            // goto LABEL_287;
        }
        v258.m256i_i64[0] = v258.m256i_i64[0].generateSecret(v258.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v133 = new IvParameterSpec();
        v258.m256i_i64[1] = v133;
        if (v133 == 0) {
            // goto LABEL_4;
        }
        v258.m256i_i64[2] = v133;
        v258.m256i_i32[6] = 8;
        v258.m256i_i64[3] = new byte[8];
        if (v258.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v258.m256i_i64[2] == 0) {
            // goto LABEL_287;
        }
        super.<init>(v258.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v256 == 0) {
            // label LABEL_287:
            // label LABEL_288:
            // goto LABEL_4;
        }
        v256.init(v257);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v256 = 2;
        v138 = new long[2];
        if (v138 == 0) {
            // goto LABEL_4;
        }
        v256 = 0;
        if (((int)(NativeSupport.raw(62337, v280))) != 0) {
        } else {
            __rdtsc();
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
            v280 = v141.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v143 = NewGlobalRef(v280);
            v140 = sub_46EF4360ED20(a1, 62337, v143);
        }
        v256 = sub_46EF4360F510(a1, v140);
        v257 = 0;
        v258.m256i_i32[0] = 8;
        while (1) {
            v276 = 0;
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v140 == 0) {
                // goto LABEL_287;
            }
            v256 = v140.substring(v257);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(62338, v279))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v152 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v279 = v152.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v154 = NewGlobalRef(v279);
                v151 = sub_46EF4360ED20(a1, 62338, v154);
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v256 == 0) {
                // goto LABEL_287;
            }
            v256 = v256.getBytes(v151);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v257 = v276;
            v258.m256i_i64[0] = v256;
            v258.m256i_i32[2] = 0;
            if (v256 == 0) {
                // goto LABEL_287;
            }
            if (v258.m256i_i32[2] >= v256.length) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[2] < 0) {
                // goto LABEL_256;
            }
            v158 = GetPrimitiveArrayCritical(v256, 0);
            v258.m256i_i32[0] = *(v158 + v258.m256i_i32[2]);
            ReleasePrimitiveArrayCritical(v256, v158, 2);
            v258.m256i_i64[0] = ((long)v258.m256i_u32[0]) << 56;
            v258.m256i_i64[1] = v256;
            v258.m256i_i32[4] = 1;
            if (v258.m256i_i32[4] >= v256.length) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[4] < 0) {
                // goto LABEL_256;
            }
            v160 = GetPrimitiveArrayCritical(v256, 0);
            v258.m256i_i32[2] = *(v160 + v258.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v256, v160, 2);
            v258.m256i_i64[2] = 2;
            v258.m256i_i64[0] = ((long)v258.m256i_u8[8]) << 48;
            v258.m256i_i64[1] = v256;
            if (v258.m256i_i32[4] >= v256.length) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[4] < 0) {
                // goto LABEL_256;
            }
            v162 = GetPrimitiveArrayCritical(v256, 0);
            v258.m256i_i32[2] = *(v162 + v258.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v256, v162, 2);
            v258.m256i_i64[2] = 3;
            v258.m256i_i64[0] = ((long)v258.m256i_u8[8]) << 40;
            v258.m256i_i64[1] = v256;
            if (v258.m256i_i32[4] >= v256.length) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[4] < 0) {
                // goto LABEL_256;
            }
            v164 = GetPrimitiveArrayCritical(v256, 0);
            v258.m256i_i32[2] = *(v164 + v258.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v256, v164, 2);
            v258.m256i_i64[2] = 4;
            v258.m256i_i64[0] = ((long)v258.m256i_u8[8]) << 32;
            v258.m256i_i64[1] = v256;
            if (v258.m256i_i32[4] >= v256.length) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[4] < 0) {
                // goto LABEL_256;
            }
            v166 = GetPrimitiveArrayCritical(v256, 0);
            v258.m256i_i32[2] = *(v166 + v258.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v256, v166, 2);
            v258.m256i_i64[2] = 5;
            v258.m256i_i64[0] = (int)(v258.m256i_i32[2] << 24);
            v258.m256i_i64[1] = v256;
            if (v258.m256i_i32[4] >= v256.length) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[4] < 0) {
                // goto LABEL_256;
            }
            v168 = GetPrimitiveArrayCritical(v256, 0);
            v258.m256i_i32[2] = *(v168 + v258.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v256, v168, 2);
            v258.m256i_i64[2] = 6;
            v258.m256i_i64[0] = v258.m256i_u8[8] << 16;
            v258.m256i_i64[1] = v256;
            if (v258.m256i_i32[4] >= v256.length) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[4] < 0) {
                // goto LABEL_256;
            }
            v170 = GetPrimitiveArrayCritical(v256, 0);
            v258.m256i_i32[2] = *(v170 + v258.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v256, v170, 2);
            v258.m256i_i64[2] = 7;
            v258.m256i_i64[0] = (int)(v258.m256i_i16[4] << 8);
            v258.m256i_i64[1] = v256;
            if ((v258.m256i_i32[4] >= v256.length) || (v258.m256i_i32[4] < 0)) {
                // goto LABEL_256;
            }
            v172 = GetPrimitiveArrayCritical(v256, 0);
            v258.m256i_i32[2] = *(v172 + v258.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v256, v172, 2);
            v258.m256i_i64[0] = v258.m256i_u8[8];
            v258.m256i_i64[1] = 0xFFFFFFFF;
            *(v258.m256i_u64[1]) = *v258.m256i_i8;
            v258.m256i_i64[0] = v258.m256i_i64[2];
            v258.m256i_i32[2] = 8;
            v174 = new byte[8];
            v258.m256i_i64[1] = v174;
            if (v174 == 0) {
                // goto LABEL_4;
            }
            v258.m256i_i64[2] = v174;
            v258.m256i_i32[6] = 0;
            v259 = (int)(SHIBYTE(v258.m256i_u64[1]));
            if (v258.m256i_i32[6] >= v174.length) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            NativeSupport.setByteArrayRegion(v174, v258.m256i_u32[6], 1, v259, String.class);
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v258.m256i_i32[6] = 1;
            v259 = (int)(SBYTE6(v258.m256i_u64[1]));
            v178 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v178) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            NativeSupport.setByteArrayRegion(v258.m256i_i64[1], v258.m256i_u32[6], 1, v259);
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v258.m256i_i32[6] = 2;
            v259 = (int)(SBYTE5(v258.m256i_u64[1]));
            v180 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v180) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            NativeSupport.setByteArrayRegion(v258.m256i_i64[1], v258.m256i_u32[6], 1, v259);
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v258.m256i_i32[6] = 3;
            v182 = (int)(v258.m256i_u64[1] >>> 32);
            v182 = SBYTE4(v258.m256i_u64[1]);
            v183 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v183) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            NativeSupport.setByteArrayRegion(v258.m256i_i64[1], v258.m256i_u32[6], 1, v182);
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v258.m256i_i32[6] = 4;
            v185 = v258.m256i_u64[1] >> 24;
            v185 = SBYTE3(v258.m256i_u64[1]);
            v186 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v186) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            NativeSupport.setByteArrayRegion(v258.m256i_i64[1], v258.m256i_u32[6], 1, v185);
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v258.m256i_i32[6] = 5;
            v188 = v258.m256i_u64[1] >> 16;
            v188 = SBYTE2(v258.m256i_u64[1]);
            v189 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v189) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            NativeSupport.setByteArrayRegion(v258.m256i_i64[1], v258.m256i_u32[6], 1, v188);
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v258.m256i_i32[6] = 6;
            v191 = v258.m256i_u64[1] >> 8;
            v191 = SBYTE1(v258.m256i_u64[1]);
            v192 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v192) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            NativeSupport.setByteArrayRegion(v258.m256i_i64[1], v258.m256i_u32[6], 1, v191);
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v258.m256i_i32[6] = 7;
            v259 = (int)(((int)(v258.m256i_u64[1] >>> 32)) >>> 32);
            v259 = (byte)v258.m256i_u64[1];
            v194 = v258.m256i_i64[1].length;
            if ((v258.m256i_i32[6] >= v194) || (v258.m256i_i32[6] < 0)) {
                // goto LABEL_256;
            }
            NativeSupport.setByteArrayRegion(v258.m256i_i64[1], v258.m256i_u32[6], 1, v259);
            v258.m256i_i64[1] = v256;
            v258.m256i_i64[2] = v258.m256i_i64[1];
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v258.m256i_i64[1] == 0) {
                // goto LABEL_287;
            }
            v258.m256i_i64[1] = v258.m256i_i64[1].doFinal(v258.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v258.m256i_i32[4] = 0;
            if (v258.m256i_i64[1] == 0) {
                // goto LABEL_287;
            }
            v198 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[4] >= v198) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[4] < 0) {
                // goto LABEL_256;
            }
            v199 = GetPrimitiveArrayCritical(v258.m256i_i64[1], 0);
            v258.m256i_i32[2] = *(v199 + v258.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v258.m256i_i64[1], v199, 2);
            v258.m256i_i64[1] = ((long)v258.m256i_u32[2]) << 56;
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v258.m256i_i32[6] = 1;
            v200 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v200) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            v201 = GetPrimitiveArrayCritical(v258.m256i_i64[1], 0);
            v258.m256i_i32[4] = *(v201 + v258.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v258.m256i_i64[1], v201, 2);
            v258.m256i_i64[3] = 2;
            v258.m256i_i64[1] = ((long)v258.m256i_u8[16]) << 48;
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v202 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v202) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            v203 = GetPrimitiveArrayCritical(v258.m256i_i64[1], 0);
            v258.m256i_i32[4] = *(v203 + v258.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v258.m256i_i64[1], v203, 2);
            v258.m256i_i64[3] = 3;
            v258.m256i_i64[1] = ((long)v258.m256i_u8[16]) << 40;
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v204 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v204) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            v205 = GetPrimitiveArrayCritical(v258.m256i_i64[1], 0);
            v258.m256i_i32[4] = *(v205 + v258.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v258.m256i_i64[1], v205, 2);
            v258.m256i_i64[3] = 4;
            v258.m256i_i64[1] = ((long)v258.m256i_u8[16]) << 32;
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v206 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v206) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            v207 = GetPrimitiveArrayCritical(v258.m256i_i64[1], 0);
            v258.m256i_i32[4] = *(v207 + v258.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v258.m256i_i64[1], v207, 2);
            v258.m256i_i64[3] = 5;
            v258.m256i_i64[1] = (int)(v258.m256i_i32[4] << 24);
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v208 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v208) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            v209 = GetPrimitiveArrayCritical(v258.m256i_i64[1], 0);
            v258.m256i_i32[4] = *(v209 + v258.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v258.m256i_i64[1], v209, 2);
            v258.m256i_i64[3] = 6;
            v258.m256i_i64[1] = v258.m256i_u8[16] << 16;
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v210 = v258.m256i_i64[1].length;
            if (v258.m256i_i32[6] >= v210) {
                // goto LABEL_256;
            }
            if (v258.m256i_i32[6] < 0) {
                // goto LABEL_256;
            }
            v211 = GetPrimitiveArrayCritical(v258.m256i_i64[1], 0);
            v258.m256i_i32[4] = *(v211 + v258.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v258.m256i_i64[1], v211, 2);
            v258.m256i_i64[3] = 7;
            v258.m256i_i64[1] = (int)(v258.m256i_i16[8] << 8);
            v258.m256i_i64[2] = v258.m256i_i64[1];
            v212 = v258.m256i_i64[1].length;
            if ((v258.m256i_i32[6] >= v212) || (v258.m256i_i32[6] < 0)) {
                // goto LABEL_256;
            }
            v213 = GetPrimitiveArrayCritical(v258.m256i_i64[1], 0);
            v258.m256i_i32[4] = *(v213 + v258.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v258.m256i_i64[1], v213, 2);
            v258.m256i_i64[3] = 255;
            v258.m256i_i64[1] = v258.m256i_u8[16];
            *(v258.m256i_u64[1]) = *v258.m256i_i8;
            v258.m256i_i64[0] = v258.m256i_i64[2];
            if (0 < 0xFF) {
                v220 = 0 + 1;
        }
            if (v138 == 0) {
                // goto LABEL_287;
            }
            if ((((int)v257) >= v138.length) || (((int)v257) < 0)) {
                // goto LABEL_256;
            }
            SetLongArrayRegion(v138, (int)v257, 1, v258.m256i_i64[0], Cipher.class);
            v256 = 8;
            v257 = v256;
            if (8 >= v256) {
                break;
            }
            if (0 == 255) {
            } else {
                v225 = 0 + 1;
            }
            v257 = 8;
            v226 = 8 + 8;
            v258.m256i_i32[0] = 8 + 8;
            v147 = v276 + 1;
            if (String.class == 0) {
                // goto LABEL_4;
            }
        }
        UG.e = v138;
        v235 = new ConcurrentHashMap();
        if (v235 != 0) {
            if (v235 == 0) {
                // goto LABEL_287;
            }
            super.<init>();
            UG.f = v235;
            if (UG.class != 0) {
                v256 = (int)(UG.class.desiredAssertionStatus());
                v256 = v256 == 0;
                UG.s = (int)v256;
                // goto LABEL_4;
            } else {
                v246 = env;
                if (NullPointerException.class == 0) {
                    v247 = NativeSupport.raw(a1);
                    // label LABEL_280:
                    v250 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v247, Pl.class)) != 0) {
                            v256 = UG.a(v247);
                            if (v256 == 0) {
                                // goto LABEL_287;
                            }
                            Throw();
                            // goto LABEL_4;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v247);
                    // goto LABEL_4;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v247 = NativeSupport.exceptionOccurred();
            // goto LABEL_280;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
