package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/bp
public class bp {

    static int W; // I
    static int z; // I
    static int N; // I
    static int L; // I
    static int a; // I
    private static List Q; // Ljava/util/List;
    private static int e; // I
    private Du y; // La/Du;
    private Supplier l; // Ljava/util/function/Supplier;
    private Runnable g; // Ljava/lang/Runnable;
     LA C; // La/LA;
     LA j; // La/LA;
     L2 d; // La/L2;
     LA Y; // La/LA;
     L2 O; // La/L2;
     HO i; // La/HO;
     LA r; // La/LA;
     LM M; // La/LM;
     Lu u; // La/Lu;
     Lu K; // La/Lu;
     iG H; // La/iG;
     iG w; // La/iG;
     LM b; // La/LM;
     LM R; // La/LM;
    private CN8 T; // La/CN8;
     P5 p; // La/P5;
    private bF m; // La/bF;
    private bF G; // La/bF;
    private bF U; // La/bF;
    private bF v; // La/bF;
    private AQ o; // La/AQ;
    private AQ q; // La/AQ;
    private bF k; // La/bF;
    private AQ h; // La/AQ;
    private bN P; // La/bN;
    private bF f; // La/bF;
    private AQ I; // La/AQ;
    private AQ c; // La/AQ;
    private List t; // Ljava/util/List;
    private CF0 B; // La/CF0;
    private CF0 E; // La/CF0;
    private PP Z; // La/PP;
    private tF x; // La/tF;
    private String D; // Ljava/lang/String;
    private static long n; // J
    private static String[] s; // [Ljava/lang/String;
    private static ConcurrentMap A; // Ljava/util/concurrent/ConcurrentMap;
    private static Map F; // Ljava/util/Map;
    private static long[] J; // [J
    private static ConcurrentMap S; // Ljava/util/concurrent/ConcurrentMap;
    private static Map V; // Ljava/util/Map;
    private static long[] X; // [J
    private static ConcurrentMap ab; // Ljava/util/concurrent/ConcurrentMap;
    private static Map bb; // Ljava/util/Map;
    private static Object[] cb; // [Ljava/lang/Object;
    private static String[] db; // [Ljava/lang/String;

    public bp(Uj arg0, Du arg1, Supplier arg2, Runnable arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef363198a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void R(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallBooleanMethodA x2, CallStaticIntMethodA x1, CallStaticObjectMethodA x7, CallVoidMethodA x6, ExceptionCheck x363, ExceptionClear x56, ExceptionOccurred x102, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x20, GetStaticLongField x1, GetStaticObjectField x67, IsInstanceOf x48, NewGlobalRef x31, NewObjectArray x119, NewString x3, NewStringUTF x57, SetObjectArrayElemen
        return;
    }

     void G(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3632e090  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: medium
     LM O(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v47;
            long v50;
            long v58;
            long v60;
            long v66;
            long v70;

        if (arg0 == 0) {
            // label LABEL_25:
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_25;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(56926, v70))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v34.findStatic();
            return null;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, Object.class);
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "\u00fc";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 56926, v66);
        }
        v18 = new Object[3];
        v18[0] = self.T;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3632ebf0  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void L(Object[] arg0) {
        if (self.g != 0) {
            self.g.run();
        }
    }

    // native EA: 0x46ef3632edd0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void c(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v36;
            long v41;
            long v42;
            long v50;
            long v52;
            long v59;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v90;
            long v91;
            long v92;
            long v94;
            byte v95;
            long v97;
            long v99;
            long v102;
            long v104;
            long v111;
            long v119;
            long v132;
            long v134;
            long v140;
            long v142;
            long v144;
            long v147;
            long v148;
            long v154;
            long v155;
            long v159;
            long v161;
            long v162;
            byte v163;
            long v165;
            long v168;
            long v172;
            long v174;
            long v179;
            long v180;
            long v185;
            long v187;
            long v190;
            long v191;
            long v193;
            long v195;
            long v200;
            long v201;
            long v205;
            long v207;
            long v209;
            long v216;
            long v221;
            long v230;
            long v232;
            long v238;
            int v240;
            long v244;
            long v248;
            long v250;
            long v255;
            long v256;
            long v270;
            long v272;
            long v274;
            long v276;
            long v282;
            long v290;
            long v298;
            long v301;
            long v303;
            long v309;
            long v312;
            long v314;
            long v320;
            long v325;
            long v332;
            long v333;
            long v334;
            long v335;
            Object[] v337 = new Object[2];

        v334.m256i_i64[0] = arg0;
        v334.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_45;
        }
        if (arg0.length <= 0) {
            // goto LABEL_45;
        }
        v334.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_45:
            return;
        }
        if (v334.m256i_i64[0] == 0) {
            // goto LABEL_271;
        }
        v334.m256i_i64[0] = v334.m256i_i64[0].longValue();
        v15 = bp.n ^ v334.m256i_i64[0];
        v334.m256i_i64[1] = 0x47D609767B4C;
        v334.m256i_i64[0] = v15;
        if (((int)(NativeSupport.raw(56927, v332))) == 0) {
            v50 = Object.lookup();
            return;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v50.findStatic();
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v50;
            v78[1] = "\u00db";
            v78[2] = v76;
            v332 = InternalUtil.invokeMethodHandle();
            v332 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v332);
            v332 = sub_46EF4360ED20(a1, 56927, v84);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v333 = v27.intValue();
        v334.m256i_i32[0] = v333;
        if (v333 != 0) {
            // goto LABEL_26;
            // goto LABEL_268;
        }
        if (self == 0) {
            v97 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
        }
        if (bp.class == 0) {
            // goto LABEL_132;
        }
        if (self.t == 0) {
            // goto LABEL_132;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_92:
            v92 = NativeSupport.exceptionOccurred();
            v99 = env;
            if (NumberFormatException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_98;
            }
            if ((NativeSupport.raw(a1, v92, NumberFormatException.class)) == 0) {
                v95 = v92 instanceof NumberFormatException;
                // label LABEL_95:
                if (v95 == 0) {
                    // goto LABEL_98;
                }
                // goto LABEL_180;
            }
            // goto LABEL_136;
        }
        if (List.class == 0) {
            // goto LABEL_132;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_132;
        }
        if (self.t == 0) {
            v97 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_132:
            v142 = NativeSupport.exceptionOccurred();
            // label LABEL_134:
            v144 = env;
            if (NumberFormatException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_151;
            }
            if ((NativeSupport.raw(a1, v142, NumberFormatException.class)) == 0) {
                v163 = v142 instanceof NumberFormatException;
                // goto LABEL_179;
            }
            // label LABEL_136:
            v334.m256i_i64[0] = 0x5BF22CA3E5C23076;
            v334.m256i_i64[1] = v15;
            if (((int)(NativeSupport.raw(56929, v332))) != 0) {
                // goto LABEL_137;
            }
            // label LABEL_155:
            v162 = NativeSupport.exceptionOccurred();
            // label LABEL_177:
            v193 = env;
            if (NumberFormatException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_98;
            }
            v163 = NativeSupport.raw(a1, v162, NumberFormatException.class);
            // label LABEL_179:
            if (v163 == 0) {
                // goto LABEL_98;
            }
            // label LABEL_180:
            // label LABEL_181:
            v334.m256i_i64[0] = 0x5BF22CA3E5C23076;
            v334.m256i_i64[1] = v15;
            if (((int)(NativeSupport.raw(56931, v332))) == 0) {
                v207 = Object.lookup();
                return;
                v209 = new Class[3];
                v209[0] = MethodHandles.Lookup.class;
                v209[1] = String.class;
                v209[2] = MethodType.class;
                v216 = MethodType.methodType();
                return;
                v207.findStatic();
                return;
                v221 = new Class[3];
                v221[0] = Object.class;
                v221[1] = Long.TYPE;
                v221[2] = Long.TYPE;
                v230 = MethodType.methodType();
                v232 = new Object[3];
                v232[0] = v207;
                v232[1] = "\u00db";
                v232[2] = v230;
                v332 = InternalUtil.invokeMethodHandle();
                v332 = InternalUtil.spreadOf();
                v238 = NewGlobalRef(v332);
                v332 = sub_46EF4360ED20(a1, 56931, v238);
            }
            v195 = new Object[3];
            v195[0] = v162;
            v200 = Long.valueOf();
            v195[1] = v200;
            v201 = Long.valueOf();
            v195[2] = v201;
            v205 = InternalUtil.invokeSpread();
            if (v205 != 0) {
                Throw();
                return;
            }
            // goto LABEL_271;
            v147 = env;
            if (Class.class == 0) {
                // goto LABEL_176;
            }
            v165 = NativeSupport.raw(a1, 3, Class.class, 0);
            v147 = env;
            // label LABEL_176:
            v162 = NativeSupport.raw(a1);
            // goto LABEL_177;
            NativeSupport.raw(a1, v165, 2, v168);
            if (methodType == 0) {
                // goto LABEL_155;
            }
            v172 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            // goto LABEL_155;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_155;
            }
            v174 = env;
            if (self.findStatic == 0) {
                v162 = NativeSupport.raw(a1);
                // goto LABEL_177;
            }
            v325 = NativeSupport.raw(a1, "d");
            v161.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_155;
            }
            v179 = env;
            v180 = NativeSupport.raw(a1, 3, Class.class, 0, v325, v172, MethodHandles.Lookup.class, v332);
            v179 = env;
            NativeSupport.raw(a1, v180, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_175;
            }
            v185 = env;
            if (Long.TYPE == 0) {
                v191 = NativeSupport.raw(a1);
                // goto LABEL_328;
            }
            v187 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v180[1] = v187;
            v180[2] = Long.TYPE;
            // label LABEL_175:
            // label LABEL_328:
            if ((v191 instanceof NumberFormatException) == 0) {
                Throw(v191);
                return;
            }
            // goto LABEL_181;
            v179 = env;
            v314 = NativeSupport.raw(a1, 3, Object.class, 0, v180);
            v314[0] = v161;
            v314[1] = "\u00db";
            v314[2] = v190;
            v332 = InternalUtil.invokeMethodHandle();
            v332 = InternalUtil.spreadOf();
            v320 = NewGlobalRef(v332);
            v332 = sub_46EF4360ED20(a1, 56929, v320);
            // label LABEL_137:
            v147 = env;
            v148 = NativeSupport.raw(a1, 3, Object.class, 0);
            v148[0] = v191;
            v154 = Long.valueOf();
            v148[1] = v154;
            v155 = Long.valueOf();
            v148[2] = v155;
            v159 = InternalUtil.invokeSpread();
            if (v159 != 0) {
                Throw();
            } else {
                v312 = env;
                if (NullPointerException.class == 0) {
                    v162 = NativeSupport.raw(a1);
                    // goto LABEL_177;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_155;
            // goto LABEL_176;
            // goto LABEL_175;
            v191 = NativeSupport.raw(a1);
            // goto LABEL_328;
            v92 = NativeSupport.exceptionOccurred();
            // label LABEL_151:
            // goto LABEL_98;
            // label LABEL_133:
            v142 = NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        v333 = (int)(v159.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_92;
        }
        if (((int)v333) != 0) {
            v334.m256i_i64[0] = v15 ^ 0x36CE3F9B083D;
            if (CFi.class == 0) {
                // goto LABEL_87;
            }
            if (CFi.class == 0) {
                // goto LABEL_87;
            }
            v90 = env;
            v334.m256i_i64[1] = NativeSupport.raw(a1, CFi.class, CFi.Z);
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v334.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            v334.m256i_i64[2] = new Object[v334.m256i_u32[4]];
            if (v334.m256i_i64[2] == 0) {
                // goto LABEL_87;
            }
            v240 = *(v334.m256i_u64[1]);
            v334.m256i_i64[1] = v334.m256i_i64[2];
            v334.m256i_i64[2] = *((v240) + 1);
            v335 = 1;
            v334.m256i_i64[3] = v335;
            if ((*((v240) + 1)) != 0) {
                *((v240) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
                *(v334.m256i_u64[1]) = *v334.m256i_i8;
                v334.m256i_i64[0] = v334.m256i_i64[2];
                *(v334.m256i_u64[2]) = *(v334.m256i_u64[1]);
                v334.m256i_i64[1] = v334.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_87;
                }
                if (Long.class == 0) {
                    // goto LABEL_87;
                }
                v244 = env;
                if (Long.valueOf == 0) {
                    v91 = NativeSupport.raw(a1);
                    // goto LABEL_88;
                }
                v334.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v334.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
                v334.m256i_i32[6] = 0;
                v334.m256i_i64[2] = v334.m256i_i64[3];
                v334.m256i_i64[3] = v334.m256i_i64[2];
                v334.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
                if (bp.class == 0) {
                    // goto LABEL_87;
                }
                if (self.x == 0) {
                    // goto LABEL_87;
                }
                self.x(v334);
                // goto LABEL_237;
                // goto LABEL_87;
            }
            v90 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_87:
            v91 = NativeSupport.exceptionOccurred();
            // label LABEL_88:
            v94 = env;
            v95 = NativeSupport.raw(a1, v91, NumberFormatException.class);
            // goto LABEL_95;
            NativeSupport.raw(a1);
            // label LABEL_98:
            Throw(v91);
            return;
            v91 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        // label LABEL_237:
        if (((int)(NativeSupport.raw(56933, stack))) != 0) {
        } else {
            v270 = NativeSupport.newString(0);
            v272 = NewGlobalRef(v270.intern());
            v248 = sub_46EF4360ED20(a1, 56933, v272);
        }
        v334.m256i_i64[0] = v248;
        v334.m256i_i64[1] = 0x5BE96AAB2007E47C;
        v334.m256i_i64[2] = v15;
        if (((int)(NativeSupport.raw(56934, v332))) == 0) {
            v274 = Object.lookup();
            return;
            v276 = new Class[3];
            v276[0] = MethodHandles.Lookup.class;
            v276[1] = String.class;
            v276[2] = MethodType.class;
            v282 = MethodType.methodType();
            return;
            v274.findStatic();
            v290 = new Class[4];
            v290[0] = Object.class;
            v290[1] = Object.class;
            v298 = GetStaticObjectField(Long.class);
            v290[2] = v298;
            v290[3] = Long.TYPE;
            v301 = MethodType.methodType();
            v303 = new Object[3];
            v303[0] = v274;
            v303[1] = "\u00fc";
            v303[2] = v301;
            v332 = InternalUtil.invokeMethodHandle();
            v332 = InternalUtil.spreadOf();
            v309 = NewGlobalRef(v332);
            v332 = sub_46EF4360ED20(a1, 56934, v309);
        }
        v250 = new Object[4];
        v250[0] = self.r;
        v250[1] = v334.m256i_i64[0];
        v255 = Long.valueOf();
        v250[2] = v255;
        v256 = Long.valueOf();
        v250[3] = v256;
        InternalUtil.invokeSpread();
        v334.m256i_i64[0] = 0;
        self.D = v334.m256i_i64[0];
        v334.m256i_i64[0] = v15 ^ 0x47D609767B4C;
        v334.m256i_i32[2] = 1;
        v334.m256i_i64[1] = new Object[v334.m256i_u32[2]];
        if (v334.m256i_i64[1] != 0) {
            *(v334.m256i_u64[1]) = *v334.m256i_i8;
            v334.m256i_i64[0] = v334.m256i_i64[2];
            *(v334.m256i_u64[2]) = *(v334.m256i_u64[1]);
            v334.m256i_i64[1] = v334.m256i_i64[3];
            v334.m256i_i64[2] = Long.valueOf(v334.m256i_u64[2]);
            v334.m256i_i32[6] = 0;
            v334.m256i_i64[2] = v334.m256i_i64[3];
            v334.m256i_i64[3] = v334.m256i_i64[2];
            v334.m256i_i64[1][0] = /*value unresolved*/ null;
            self.g(v334);
            // label LABEL_26:
            v334.m256i_i32[0] = 1;
            v334.m256i_i64[1] = 0x5BEF19037525AA0E;
            v334.m256i_i64[2] = v15;
            if (((int)(NativeSupport.raw(56937, v332))) == 0) {
                v102 = Object.lookup();
                return;
                v104 = new Class[3];
                v104[0] = MethodHandles.Lookup.class;
                v104[1] = String.class;
                v104[2] = MethodType.class;
                v111 = MethodType.methodType();
                return;
                v102.findStatic();
                v119 = new Class[4];
                v119[0] = Object.class;
                v119[1] = Boolean.TYPE;
                v119[2] = Long.TYPE;
                v119[3] = Long.TYPE;
                v132 = MethodType.methodType();
                v134 = new Object[3];
                v134[0] = v102;
                v134[1] = "\u00fc";
                v134[2] = v132;
                v332 = InternalUtil.invokeMethodHandle();
                v332 = InternalUtil.spreadOf();
                v140 = NewGlobalRef(v332);
                v332 = sub_46EF4360ED20(a1, 56937, v140);
            }
            v32 = new Object[4];
            v32[0] = self.i;
            v36 = Boolean.valueOf();
            v32[1] = v36;
            v41 = Long.valueOf();
            v32[2] = v41;
            v42 = Long.valueOf();
            v32[3] = v42;
            InternalUtil.invokeSpread();
            return;
            // label LABEL_268:
            // goto LABEL_26;
            // label LABEL_271:
        }
    }

    // native EA: 0x46ef36332b70  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void x(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            byte v36;
            int v39;
            int v40;
            int v41;
            int v44;
            long v51;
            long v53;
            long v60;
            long v65;
            long v74;
            long v76;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            long v99;
            long v101;
            long v108;
            long v113;
            long v122;
            long v124;
            long v130;
            long v132;
            long v137;
            long v138;
            long v142;
            long v144;
            long v146;
            long v153;
            long v157;
            long v166;
            long v168;
            long v172;
            long v174;
            long v179;
            long v180;
            long v184;
            long v188;
            long v190;
            long v192;
            long v199;
            long v204;
            long v212;
            long v214;
            long v220;
            long v222;
            long v227;
            long v228;
            long v232;
            long v234;
            long v236;
            long v243;
            long v247;
            long v256;
            long v258;
            long v262;
            long v264;
            long v269;
            long v270;
            long v274;
            long v276;
            long v278;
            long v285;
            long v289;
            long v299;
            long v301;
            long v305;
            long v307;
            long v312;
            long v313;
            long v317;
            long v320;
            long v323;
            long v325;
            long v332;
            long v337;
            long v346;
            long v348;
            long v354;
            long v356;
            long v361;
            long v362;
            long v366;
            long v368;
            long v370;
            long v377;
            long v381;
            long v390;
            long v392;
            long v396;
            long v398;
            long v403;
            long v404;
            long v408;
            int v413;
            long v423;
            long v425;
            long v432;
            long v440;
            long v446;
            long v449;
            long v451;
            long v457;
            long v462;
            long v471;
            long v475;
            long v480;
            long v491;
            long v493;
            long v495;
            long v498;
            long v506;
            long v510;
            long v514;
            long v520;
            long v522;
            long v523;
            long v526;
            long v528;
            long v533;
            long v534;
            long v538;
            long v540;
            long v542;
            long v549;
            long v554;
            long v563;
            long v565;
            long v571;
            long v589;
            long v591;
            long v597;
            long v598;
            long v599;
            long v600;
            long v601;
            long v608;
            long v609;
            long v614;

        v601 = 0;
        if (arg0 == 0) {
            // goto LABEL_399;
        }
        if (arg0.length <= 0) {
            // label LABEL_400:
            // goto LABEL_403;
        }
        if (Long.class == 0) {
            // goto LABEL_405;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_401:
            // label LABEL_402:
            // label LABEL_403:
            if (ClassCastException.class == 0) {
                // goto LABEL_405;
            }
            // goto LABEL_404;
        }
        if (Long.class == 0) {
            // goto LABEL_405;
        }
        if (self.longValue == 0) {
            // goto LABEL_405;
        }
        if (arg0[0] == 0) {
            // goto LABEL_399;
        }
        v600 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (bp.class == 0) {
            // goto LABEL_405;
        }
        if (bp.n == 0) {
            // goto LABEL_405;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v15 = bp.n ^ v600;
        if (((int)(NativeSupport.raw(56928, v597))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_405;
            }
            if (lookup == 0) {
                // goto LABEL_405;
            }
            v423 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            // goto LABEL_405;
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v425 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_405;
            }
            v425[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_405;
            }
            v425[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            v425[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_405;
            }
            v432 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_405;
            }
            if (self.findStatic == 0) {
                // goto LABEL_405;
            }
            v423.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (Integer.class == 0) {
                // goto LABEL_405;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_405;
            }
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v440 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_405;
            }
            v446 = GetStaticObjectField(Long.class);
            v440[0] = v446;
            v440[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            v449 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (Object.class == 0) {
                // goto LABEL_405;
            }
            v451 = new Object[3];
            v451[0] = v423;
            v451[1] = "\u00db";
            v451[2] = v449;
            if (InternalUtil.class == 0) {
                // goto LABEL_405;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_405;
            }
            v597 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_405;
            }
            v597 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v457 = NewGlobalRef(v597);
            v597 = sub_46EF4360ED20(a1, 56928, v457);
        }
        if (Object.class == 0) {
            // goto LABEL_405;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_405;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_405;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_405;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_405;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (Integer.class == 0) {
            // goto LABEL_405;
        }
        if (self.intValue == 0) {
            // goto LABEL_405;
        }
        v599 = v27.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (HashSet.class == 0) {
            // goto LABEL_405;
        }
        v31 = new HashSet();
        if (v31 == 0) {
            // goto LABEL_405;
        }
        if (self. >= init>) {
            // goto LABEL_405;
        }
        if (v31 == 0) {
            // label LABEL_399:
            // goto LABEL_403;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v608 = v599;
        v600 = 1;
        if ((((int)v600) >= arg0.length) || (((int)v600) < 0)) {
            // goto LABEL_400;
        }
        v599 = arg0[v600];
        if (Iterable.class == 0) {
            // goto LABEL_405;
        }
        v36 = v599 instanceof Iterable;
        if (v36 == 0) {
            // goto LABEL_401;
        }
        if (Iterable.class == 0) {
            // goto LABEL_405;
        }
        if (self.iterator == 0) {
            // goto LABEL_405;
        }
        if (v599 == 0) {
            // goto LABEL_399;
        }
        v599 = v599.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (Iterator.class == 0) {
            // goto LABEL_405;
        }
        v39 = -(v15 != 0);
        if (v15 < 0) {
        }
        v40 = -(v15 != 1);
        if (v15 >= 2) {
        }
        v41 = -(v15 != 0x7EF296CE3DA3A7B2);
        if (v15 <= 0x7EF296CE3DA3A7B1) {
        }
        // label LABEL_45:
        if (self.hasNext == 0) {
            // goto LABEL_405;
        }
        if (v599 == 0) {
            // goto LABEL_399;
        }
        v599 = (int)(v599.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (((int)v599) != 0) {
            if (self.next == 0) {
                // goto LABEL_405;
            }
            if (v599 != 0) {
                v599 = v599.next();
                // goto LABEL_52;
                // goto LABEL_405;
            }
            // label LABEL_452:
            if (NullPointerException.class == 0) {
                // goto LABEL_405;
            }
            // goto LABEL_404;
        }
        while (1) {
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_405;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
            }
            if (bp.class == 0) {
                // goto LABEL_405;
            }
            if (self.t == 0) {
                // goto LABEL_405;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v600 = __PAIR64__((int)(v15 >>> 32), 1);
            if (v15 > 1) {
                break;
            }
            if (((int)(++v44)) >= 0x100) {
            }
            // label LABEL_52:
            if (jW.class == 0) {
                // goto LABEL_405;
            }
            if ((self.t instanceof jW) == 0) {
                // goto LABEL_402;
            }
            v599 = v608;
            if (((int)(NativeSupport.raw(56930, v597))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_405;
                }
                if (lookup == 0) {
                    // goto LABEL_405;
                }
                v51 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                // goto LABEL_405;
                if (Class.class == 0) {
                    // goto LABEL_405;
                }
                v53 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_405;
                }
                v53[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_405;
                }
                v53[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_405;
                }
                v53[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_405;
                }
                v60 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                // goto LABEL_405;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_405;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_405;
                }
                v51.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                // goto LABEL_405;
                if (Class.class == 0) {
                    // goto LABEL_405;
                }
                v65 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_405;
                }
                v65[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_405;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_405;
                }
                v65[1] = Long.TYPE;
                v65[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_405;
                }
                v74 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                if (Object.class == 0) {
                    // goto LABEL_405;
                }
                v76 = new Object[3];
                v76[0] = v51;
                v76[1] = "\u00fc";
                v76[2] = v74;
                if (InternalUtil.class == 0) {
                    // goto LABEL_405;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_405;
                }
                v597 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_405;
                }
                v597 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                v82 = NewGlobalRef(v597);
                v597 = sub_46EF4360ED20(a1, 56930, v82);
            }
            if (Object.class == 0) {
                // goto LABEL_405;
            }
            v84 = new Object[3];
            v84[0] = self.t;
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_405;
            }
            v89 = Long.valueOf();
            v84[1] = v89;
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v90 = Long.valueOf();
            v84[2] = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_405;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_405;
            }
            v94 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v600 = 1 | 0x7EF296CE00000000;
            if (v15 <= 0x7EF296CE3DA3A7B1) {
                if (((int)v599) != 0) {
                    // goto LABEL_405;
                }
                if (Set.class == 0) {
                    // goto LABEL_498;
                }
                if (self.add == 0) {
                    // goto LABEL_498;
                }
                if (v31 == 0) {
                    v522 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_498:
                        v523 = NativeSupport.exceptionOccurred();
                    } else {
                        v523 = NativeSupport.raw(a1);
                    }
                    v526 = env;
                    if (NumberFormatException.class != 0) {
                        if ((NativeSupport.raw(a1, v523, NumberFormatException.class)) != 0) {
                            if (((int)(NativeSupport.raw(56932, v597))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_405;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_405;
                                }
                                v540 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_405;
                                }
                                // goto LABEL_405;
                                if (Class.class == 0) {
                                    // goto LABEL_405;
                                }
                                v542 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_405;
                                }
                                v542[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_405;
                                }
                                v542[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_405;
                                }
                                v542[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_405;
                                }
                                v549 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_405;
                                }
                                // goto LABEL_405;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_405;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_405;
                                }
                                v540.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_405;
                                }
                                // goto LABEL_405;
                                if (Class.class == 0) {
                                    // goto LABEL_405;
                                }
                                v554 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_405;
                                }
                                v554[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_405;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_405;
                                }
                                v554[1] = Long.TYPE;
                                v554[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_405;
                                }
                                v563 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_405;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_405;
                                }
                                v565 = new Object[3];
                                v565[0] = v540;
                                v565[1] = "\u00db";
                                v565[2] = v563;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_405;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_405;
                                }
                                v597 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_405;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_405;
                                }
                                v597 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_405;
                                }
                                v571 = NewGlobalRef(v597);
                                v597 = sub_46EF4360ED20(a1, 56932, v571);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_405;
                            }
                            v528 = new Object[3];
                            v528[0] = v523;
                            if (Long.class == 0) {
                                // goto LABEL_405;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_405;
                            }
                            v533 = Long.valueOf();
                            v528[1] = v533;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_405;
                            }
                            v534 = Long.valueOf();
                            v528[2] = v534;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_405;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_405;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_405;
                            }
                            v538 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_405;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_405;
                            }
                            if (v538 != 0) {
                                Throw();
                                // goto LABEL_405;
                            }
                            if (NullPointerException.class == 0) {
                                // goto LABEL_405;
                            }
                            // label LABEL_404:
                            // goto LABEL_405;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v523);
                    // goto LABEL_405;
                }
                v599 = v538.add(&0xA2DD5EF31A3AC959);
                if (NativeSupport.hasException()) {
                    // goto LABEL_498;
                }
            }
            if (1 < 0) {
                if (((int)v599) != 0) {
                    if (((int)(NativeSupport.raw(56935, v597))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        if (lookup == 0) {
                            // goto LABEL_405;
                        }
                        v99 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v101 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        v101[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_405;
                        }
                        v101[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v101[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_405;
                        }
                        v108 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_405;
                        }
                        v99.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v113 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v113[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_405;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_405;
                        }
                        v113[1] = Long.TYPE;
                        v113[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v122 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v124 = new Object[3];
                        v124[0] = v99;
                        v124[1] = "\u00db";
                        v124[2] = v122;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        v130 = NewGlobalRef(v597);
                        v597 = sub_46EF4360ED20(a1, 56935, v130);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_405;
                    }
                    v132 = new Object[3];
                    v132[0] = v94;
                    if (Long.class == 0) {
                        // goto LABEL_405;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_405;
                    }
                    v137 = Long.valueOf();
                    v132[1] = v137;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    v138 = Long.valueOf();
                    v132[2] = v138;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_405;
                    }
                    v142 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (((int)(NativeSupport.raw(56936, v597))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        if (lookup == 0) {
                            // goto LABEL_405;
                        }
                        v144 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v146 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        v146[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_405;
                        }
                        v146[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v146[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_405;
                        }
                        v153 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_405;
                        }
                        v609 = v144.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v157 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v157[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_405;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_405;
                        }
                        v157[1] = Long.TYPE;
                        v157[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v166 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v168 = new Object[3];
                        v168[0] = v144;
                        v168[1] = "\u00fc";
                        v168[2] = v166;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        v172 = NewGlobalRef(v597);
                        v597 = sub_46EF4360ED20(a1, 56936, v172);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_405;
                    }
                    v174 = new Object[3];
                    v174[0] = v142;
                    if (Long.class == 0) {
                        // goto LABEL_405;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_405;
                    }
                    v179 = Long.valueOf();
                    v174[1] = v179;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    v180 = Long.valueOf();
                    v174[2] = v180;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_405;
                    }
                    v184 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_405;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                    }
                    if (bp.class == 0) {
                        // goto LABEL_405;
                    }
                    if (self.t == 0) {
                        // goto LABEL_405;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (Ay.class == 0) {
                        // goto LABEL_405;
                    }
                    v188 = new Ay();
                    if (v188 == 0) {
                        // goto LABEL_405;
                    }
                    if (((int)(NativeSupport.raw(56938, v597))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        if (lookup == 0) {
                            // goto LABEL_405;
                        }
                        v190 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v192 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        v192[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_405;
                        }
                        v192[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v192[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_405;
                        }
                        v199 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_405;
                        }
                        v190.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v204 = new Class[2];
                        if (Long.class == 0) {
                            // goto LABEL_405;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_405;
                        }
                        v204[0] = Long.TYPE;
                        v204[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v212 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v214 = new Object[3];
                        v214[0] = v190;
                        v214[1] = "\u00db";
                        v214[2] = v212;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        v220 = NewGlobalRef(v597);
                        v597 = sub_46EF4360ED20(a1, 56938, v220);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_405;
                    }
                    v222 = new Object[2];
                    if (Long.class == 0) {
                        // goto LABEL_405;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_405;
                    }
                    v227 = Long.valueOf();
                    v222[0] = v227;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    v228 = Long.valueOf();
                    v222[1] = v228;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_405;
                    }
                    v232 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (((int)(NativeSupport.raw(56939, v597))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        if (lookup == 0) {
                            // goto LABEL_405;
                        }
                        v234 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v236 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        v236[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_405;
                        }
                        v236[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v236[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_405;
                        }
                        v243 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_405;
                        }
                        v614 = v234.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v247 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v247[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_405;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_405;
                        }
                        v247[1] = Long.TYPE;
                        v247[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v256 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v258 = new Object[3];
                        v258[0] = v234;
                        v258[1] = "\u00fc";
                        v258[2] = v256;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        v262 = NewGlobalRef(v597);
                        v597 = sub_46EF4360ED20(a1, 56939, v262);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_405;
                    }
                    v264 = new Object[3];
                    v264[0] = v232;
                    if (Long.class == 0) {
                        // goto LABEL_405;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_405;
                    }
                    v269 = Long.valueOf();
                    v264[1] = v269;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    v270 = Long.valueOf();
                    v264[2] = v270;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_405;
                    }
                    v274 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (((int)(NativeSupport.raw(56940, v597))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        if (lookup == 0) {
                            // goto LABEL_405;
                        }
                        v276 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v278 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        v278[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_405;
                        }
                        v278[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v278[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_405;
                        }
                        v285 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_405;
                        }
                        v614 = v276.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v289 = new Class[4];
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v289[0] = Object.class;
                        v289[1] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_405;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_405;
                        }
                        v289[2] = Long.TYPE;
                        v289[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v299 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v301 = new Object[3];
                        v301[0] = v276;
                        v301[1] = "\u00fc";
                        v301[2] = v299;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        v305 = NewGlobalRef(v597);
                        v597 = sub_46EF4360ED20(a1, 56940, v305);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_405;
                    }
                    v307 = new Object[4];
                    v307[0] = v274;
                    v307[1] = v94;
                    if (Long.class == 0) {
                        // goto LABEL_405;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_405;
                    }
                    v312 = Long.valueOf();
                    v307[2] = v312;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    v313 = Long.valueOf();
                    v307[3] = v313;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_405;
                    }
                    v317 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (mt.class == 0) {
                        // goto LABEL_405;
                    }
                    v320 = new mt();
                    if (v320 == 0) {
                        // goto LABEL_405;
                    }
                    if (self. >= init>) {
                        // goto LABEL_405;
                    }
                    if (v320 == 0) {
                        // goto LABEL_399;
                    }
                    super.<init>(v184);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (((int)(NativeSupport.raw(56942, v597))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        if (lookup == 0) {
                            // goto LABEL_405;
                        }
                        v323 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v325 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        v325[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_405;
                        }
                        v325[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v325[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_405;
                        }
                        v332 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_405;
                        }
                        v323.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v337 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v337[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_405;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_405;
                        }
                        v337[1] = Long.TYPE;
                        v337[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v346 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v348 = new Object[3];
                        v348[0] = v323;
                        v348[1] = "\u00fc";
                        v348[2] = v346;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        v354 = NewGlobalRef(v597);
                        v597 = sub_46EF4360ED20(a1, 56942, v354);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_405;
                    }
                    v356 = new Object[3];
                    v356[0] = v184;
                    if (Long.class == 0) {
                        // goto LABEL_405;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_405;
                    }
                    v361 = Long.valueOf();
                    v356[1] = v361;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    v362 = Long.valueOf();
                    v356[2] = v362;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_405;
                    }
                    v366 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (((int)(NativeSupport.raw(56943, v597))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        if (lookup == 0) {
                            // goto LABEL_405;
                        }
                        v368 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v370 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        v370[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_405;
                        }
                        v370[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v370[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_405;
                        }
                        v377 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_405;
                        }
                        v609 = v368.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v381 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v381[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_405;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_405;
                        }
                        v381[1] = Long.TYPE;
                        v381[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v390 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v392 = new Object[3];
                        v392[0] = v368;
                        v392[1] = "\u00fc";
                        v392[2] = v390;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_405;
                        }
                        v597 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        v396 = NewGlobalRef(v597);
                        v597 = sub_46EF4360ED20(a1, 56943, v396);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_405;
                    }
                    v398 = new Object[3];
                    v398[0] = v366;
                    if (Long.class == 0) {
                        // goto LABEL_405;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_405;
                    }
                    v403 = Long.valueOf();
                    v398[1] = v403;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    v404 = Long.valueOf();
                    v398[2] = v404;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_405;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_405;
                    }
                    v408 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (Ay.class == 0) {
                        // goto LABEL_405;
                    }
                    if (self. >= init>) {
                        // goto LABEL_405;
                    }
                    if (v188 == 0) {
                        // goto LABEL_399;
                    }
                    super.<init>(v317);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                    if (List.class == 0) {
                        // goto LABEL_405;
                    }
                    if (self.add == 0) {
                        // goto LABEL_405;
                    }
                    if (self.t == 0) {
                        // goto LABEL_399;
                    }
                    v599 = self.t.add(v188);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_405;
                    }
                }
                v599 = v608;
                if (((int)v608) == 0) {
                    // label LABEL_394:
                    v413 = 0 + 1;
                    if ((0 + 1) >= 0x100) {
        }
                    if (Iterator.class == 0) {
                        // goto LABEL_405;
                    }
                    // goto LABEL_45;
                }
            } else {
                if (((int)v599) == 0) {
                    // goto LABEL_394;
                }
            }
        }
        if (((int)(NativeSupport.raw(56946, v597))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_405;
            }
            if (lookup == 0) {
                // goto LABEL_405;
            }
            v471 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (Object.class == 0) {
                // goto LABEL_405;
            }
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v475 = new Class[1];
            v475[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_405;
            }
            v480 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (Ay.class == 0) {
                // goto LABEL_405;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_405;
            }
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_405;
            }
            if (String.class == 0) {
                // goto LABEL_405;
            }
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v598 = new Class[0];
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            v589 = (int)(((int)(v598 >>> 32)) >>> 32);
            v491 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            // goto LABEL_405;
            v589 = 5;
            v493 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v495 = new Class[1];
            v495[0] = Ay.class;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            v598 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            // goto LABEL_405;
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v498 = new Class[6];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_405;
            }
            v498[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_405;
            }
            v498[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            v498[2] = MethodType.class;
            v498[3] = MethodType.class;
            if (MethodHandle.class == 0) {
                // goto LABEL_405;
            }
            v498[4] = MethodHandle.class;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            v498[5] = MethodType.class;
            v506 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            // goto LABEL_405;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_405;
            }
            if (self.findStatic == 0) {
                // goto LABEL_405;
            }
            v471.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            // goto LABEL_405;
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v591 = new Class[0];
            v510 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (Object.class == 0) {
                // goto LABEL_405;
            }
            v514 = new Object[6];
            v514[0] = v471;
            v514[1] = "apply";
            v514[2] = v510;
            v514[3] = v480;
            v514[4] = v493;
            v514[5] = v598;
            if (InternalUtil.class == 0) {
                // goto LABEL_405;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_405;
            }
            v597 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_405;
            }
            v597 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v520 = NewGlobalRef(v597);
            v597 = sub_46EF4360ED20(a1, 56946, v520);
        }
        new Object[0];
        v462 = InternalUtil.invokeSpread();
        v600 = Comparator.comparing(v462);
        if (v599 == 0) {
            // goto LABEL_452;
        }
        v599.sort(v600);
        // label LABEL_405:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36339c90  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void Y(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v46;
            long v54;
            long v65;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 0) {
            // goto LABEL_31;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_31:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(56941, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Boolean.TYPE;
                v65 = GetStaticObjectField(Long.class);
                v54[2] = v65;
                v54[3] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v38;
                v70[1] = "\u00fc";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.i;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3633a990  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void z(Object[] arg0) {
            byte v8;
            long v11;
            long v20;

        if (arg0 == 0) {
            // goto LABEL_25;
        }
        if (arg0.length <= 0) {
            // goto LABEL_25;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_25:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_27:
            return;
        }
        v11 = arg0[0].longValue();
        v20 = Long.valueOf((v11 ^ bp.n) ^ 0x502B2063285);
        // [invalid target] (v11 ^ bp.n) ^ 0x502B2063285[0] = /*value unresolved*/ null;
        self.g((v11 ^ bp.n) ^ 0x502B2063285);
        return;
        // goto LABEL_27;
    }

    // native EA: 0x46ef3633adf0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void n(Object[] arg0) {
            byte v8;
            long v12;
            byte v15;
            int v18;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            boolean v36;
            long v41;
            long v45;
            long v50;
            long v51;
            long v62;
            long v64;
            long v67;
            long v72;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v99;
            long v100;
            long v102;
            long v104;
            long v109;
            long v110;
            long v114;
            long v115;
            long v119;
            long v121;
            long v128;
            long v133;
            long v142;
            long v144;
            long v150;
            long v152;
            long v155;
            long v157;
            long v164;
            long v172;
            long v185;
            long v187;
            long v193;
            byte v198;
            long v206;
            long v207;
            long v213;
            long v220;
            Object[] v221 = new Object[4];
            long v222;

        if (arg0 == 0) {
            // goto LABEL_64;
        }
        if (arg0.length <= 0) {
            // goto LABEL_64;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_64:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_112;
        }
        v12 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_112;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_113;
        }
        v15 = arg0[1] instanceof Integer;
        if (v15 == 0) {
            // goto LABEL_113;
        }
        if (arg0[1] == 0) {
            // label LABEL_112:
            // label LABEL_113:
            return;
        }
        v18 = arg0[1].intValue();
        v22 = bp.n ^ v12;
        if (((int)(NativeSupport.raw(56944, v222))) == 0) {
            v62 = Object.lookup();
            return;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            v62.findStatic();
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v62;
            v90[1] = "\u00db";
            v90[2] = v88;
            v222 = InternalUtil.invokeMethodHandle();
            v222 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(a1, 56944, v96);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v220 = v34.intValue();
        v36 = ((int)v220) == 0;
        v220 = v18;
        if (!v36) {
            if (v18 <= 0) {
                // goto LABEL_44;
            }
        }
        if (self == 0) {
            v98 = env;
            if (NullPointerException.class == 0) {
                v100 = NativeSupport.raw(a1);
                v152 = env;
                if (NumberFormatException.class != 0) {
                    if ((NativeSupport.raw(a1, v100, NumberFormatException.class)) != 0) {
                        // label LABEL_100:
                        if (((int)(NativeSupport.raw(56949, v222))) == 0) {
                            v119 = Object.lookup();
                            return;
                            v121 = new Class[3];
                            v121[0] = MethodHandles.Lookup.class;
                            v121[1] = String.class;
                            v121[2] = MethodType.class;
                            v128 = MethodType.methodType();
                            return;
                            v119.findStatic();
                            return;
                            v133 = new Class[3];
                            v133[0] = Object.class;
                            v133[1] = Long.TYPE;
                            v133[2] = Long.TYPE;
                            v142 = MethodType.methodType();
                            v144 = new Object[3];
                            v144[0] = v119;
                            v144[1] = "\u00db";
                            v144[2] = v142;
                            v222 = InternalUtil.invokeMethodHandle();
                            v222 = InternalUtil.spreadOf();
                            v150 = NewGlobalRef(v222);
                            v222 = sub_46EF4360ED20(a1, 56949, v150);
                        }
                        v104 = new Object[3];
                        v104[0] = v100;
                        v109 = Long.valueOf();
                        v104[1] = v109;
                        v110 = Long.valueOf();
                        v104[2] = v110;
                        v114 = InternalUtil.invokeSpread();
                        if (v114 != 0) {
                            v115 = env;
                            // label LABEL_154:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // goto LABEL_112;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v115 = env;
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
        }
        if (bp.class == 0) {
            // goto LABEL_97;
        }
        if (self.t == 0) {
            // goto LABEL_97;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (List.class == 0) {
            // goto LABEL_97;
        }
        if (self.size == 0) {
            // goto LABEL_97;
        }
        if (0xE6C05EA2C4038D44.t == 0) {
            // goto LABEL_219;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_97:
            v99 = NativeSupport.exceptionOccurred();
            // goto LABEL_98;
        }
        if (((int)v114) > ((int)(0xE6C05EA2C4038D44.t.size()))) {
            // goto LABEL_44;
        }
        if (self == 0) {
            v213 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
        }
        if (bp.class == 0) {
            // goto LABEL_97;
        }
        if (self.E == 0) {
            // goto LABEL_97;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (self == 0) {
            v213 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            // goto LABEL_191;
            // label LABEL_228:
            v99 = NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        // label LABEL_191:
        if (self.t == 0) {
            // goto LABEL_97;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (List.class == 0) {
            // goto LABEL_97;
        }
        if (self.get == 0) {
            // goto LABEL_97;
        }
        if (self.t == 0) {
            // goto LABEL_219;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (Ay.class == 0) {
            // goto LABEL_97;
        }
        v198 = self.t.get(v18 - 1) instanceof Ay;
        if (v198 == 0) {
            // label LABEL_220:
            v213 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_97;
            // goto LABEL_228;
        }
        if (Ay.class == 0) {
            // goto LABEL_97;
        }
        if (self.d6 == 0) {
            // goto LABEL_97;
        }
        if ((self.t.get(v18 - 1)) == 0) {
            // goto LABEL_219;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (CF0.class == 0) {
            // goto LABEL_97;
        }
        if (self.F == 0) {
            // goto LABEL_97;
        }
        if (self.E == 0) {
            // goto LABEL_219;
        }
        self.E.F(self.t.get(v18 - 1).d6());
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (Object.class == 0) {
            // goto LABEL_97;
        }
        // goto LABEL_97;
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        if (Long.class == 0) {
            // goto LABEL_97;
        }
        v206 = env;
        if (Long.valueOf == 0) {
            v99 = NativeSupport.raw(a1);
            // label LABEL_98:
            v102 = env;
            if (NumberFormatException.class != 0) {
                if ((NativeSupport.raw(a1, v99, NumberFormatException.class)) != 0) {
                    // goto LABEL_100;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v99);
            return;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        v207 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v22 ^ 0x51259D88382F[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        if (bp.class == 0) {
            // goto LABEL_97;
        }
        if (self.K == 0) {
            // goto LABEL_97;
        }
        if (self == 0) {
            // label LABEL_219:
            // goto LABEL_220;
        }
        self.K(v22 ^ 0x51259D88382F);
        if (NativeSupport.hasException()) {
            // goto LABEL_97;
        }
        // label LABEL_44:
        if (((int)(NativeSupport.raw(56951, v222))) == 0) {
            v155 = Object.lookup();
            return;
            v157 = new Class[3];
            v157[0] = MethodHandles.Lookup.class;
            v157[1] = String.class;
            v157[2] = MethodType.class;
            v164 = MethodType.methodType();
            return;
            v155.findStatic();
            v172 = new Class[4];
            v172[0] = Object.class;
            v172[1] = Boolean.TYPE;
            v172[2] = Long.TYPE;
            v172[3] = Long.TYPE;
            v185 = MethodType.methodType();
            v187 = new Object[3];
            v187[0] = v155;
            v187[1] = "\u00fc";
            v187[2] = v185;
            v222 = InternalUtil.invokeMethodHandle();
            v222 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v222);
            v222 = sub_46EF4360ED20(a1, 56951, v193);
        }
        v41 = new Object[4];
        v41[0] = self.i;
        v45 = Boolean.valueOf();
        v41[1] = v45;
        v50 = Long.valueOf();
        v41[2] = v50;
        v51 = Long.valueOf();
        v41[3] = v51;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3633d700  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void E(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v33;
            long v39;
            long v41;
            long v48;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v77;
            long v78;
            long v80;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            long v97;
            long v99;
            long v106;
            long v111;
            long v120;
            long v122;
            long v128;
            long v132;
            long v134;
            long v135;
            long v141;
            long v142;
            long v146;
            long v147;
            int v148;
            long v153;
            long v156;
            long v157;
            long v163;
            long v167;
            long v171;
            long v177;
            long v179;
            long v182;
            long v184;
            long v190;
            long v192;
            long v198;
            long v199;
            long v203;
            long v205;
            long v206;
            long v207;
            long v208;
            long v210;
            long v212;
            long v213;
            long v215;
            long v217;
            long v219;
            long v220;
            long v222;
            long v225;
            long v226;
            long v232;
            long v233;
            long v237;
            byte v238;
            long v240;
            long v241;
            long v244;
            long v249;
            long v250;
            long v254;
            long v257;
            long v259;
            long v266;
            long v271;
            long v280;
            long v282;
            long v288;
            long v291;
            long v293;
            long v300;
            long v305;
            long v314;
            long v316;
            long v323;
            long v324;
            long v330;
            long v334;
            long v337;
            long v343;
            long v346;
            long v349;
            long v351;
            long v357;
            long v359;
            long v362;
            long v366;
            long v368;
            long v373;
            long v374;
            long v379;
            long v381;
            long v384;
            long v385;
            long v387;
            long v389;
            long v392;
            long v395;
            long v396;
            long v399;
            long v404;
            long v405;
            long v409;
            long v411;
            long v413;
            long v420;
            long v425;
            long v434;
            long v436;
            long v442;
            long v444;
            long v450;
            long v455;
            long v460;
            long v461;
            long v465;
            long v467;
            long v469;
            long v476;
            long v481;
            long v490;
            long v492;
            long v498;
            int v499;
            long v506;
            long v508;
            long v514;
            long v518;
            long v528;
            long v530;
            long v536;
            long v538;
            long v543;
            long v544;
            long v548;
            long v559;
            long v560;
            long v564;
            long v569;
            long v573;
            long v574;
            long v577;
            long v579;
            long v586;
            long v591;
            long v600;
            long v602;
            long v608;
            long v610;
            long v615;
            long v616;
            long v620;
            long v623;
            long v626;
            long v627;
            long v635;
            long v636;
            Object[] v637 = new Object[5];
            long v638;
            long v639;
            long v640;
            long v641;

        if (arg0 == 0) {
            // goto LABEL_45;
        }
        if (arg0.length <= 0) {
            // goto LABEL_45;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_45:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_98;
        }
        v11 = arg0[0].longValue();
        v15 = bp.n ^ v11;
        if (((int)(NativeSupport.raw(56948, v635))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v39.findStatic();
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v39;
            v67[1] = "\u00db";
            v67[2] = v65;
            v635 = InternalUtil.invokeMethodHandle();
            v635 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v635);
            v635 = sub_46EF4360ED20(a1, 56948, v73);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v636 = v27.intValue();
        if (self == 0) {
        }
        if (self.E == 0) {
            // label LABEL_98:
            return;
        }
        v31 = self.E.C();
        if (self == 0) {
            v77 = env;
            if (NullPointerException.class == 0) {
                v75 = NativeSupport.raw(a1);
                // goto LABEL_84;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
        }
        v75 = NativeSupport.exceptionOccurred();
        // label LABEL_84:
        v82 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_331;
        }
        if ((NativeSupport.raw(a1, v75, NumberFormatException.class)) == 0) {
            // goto LABEL_332;
        }
        // label LABEL_86:
        if (((int)(NativeSupport.raw(56950, v635))) != 0) {
            // goto LABEL_87;
        }
        v97 = Object.lookup();
        return;
        v99 = new Class[3];
        v99[0] = MethodHandles.Lookup.class;
        v99[1] = String.class;
        v99[2] = MethodType.class;
        v106 = MethodType.methodType();
        return;
        v97.findStatic();
        return;
        v111 = new Class[3];
        v111[0] = Object.class;
        v111[1] = Long.TYPE;
        v111[2] = Long.TYPE;
        v120 = MethodType.methodType();
        v122 = new Object[3];
        v122[0] = v97;
        v122[1] = "\u00db";
        v122[2] = v120;
        v635 = InternalUtil.invokeMethodHandle();
        v635 = InternalUtil.spreadOf();
        v128 = NewGlobalRef(v635);
        // goto LABEL_330;
        v636 = NativeSupport.getField(v75, v33);
        if (NativeSupport.hasException()) {
            // label LABEL_80:
            v78 = NativeSupport.exceptionOccurred();
            v80 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_610;
            }
            if ((NativeSupport.raw(a1, v78, NumberFormatException.class)) == 0) {
                // goto LABEL_332;
            }
            // goto LABEL_86;
        }
        if (v636 == 0) {
            if (v31 == 0) {
                // label LABEL_136:
                if (((int)(NativeSupport.raw(56969, v641))) != 0) {
                    // label LABEL_138:
                    // goto LABEL_139;
                }
                v208 = NativeSupport.newString(0);
                v641 = v208.intern();
                v210 = NewGlobalRef(v641);
                v132 = sub_46EF4360ED20(a1, 56969, v210);
                // goto LABEL_138;
                // goto LABEL_253;
            }
            if (v641 != 0) {
                if ((v641.g()) != 0) {
                    // goto LABEL_37;
                }
                // goto LABEL_136;
            } else {
                v219 = env;
                if (NullPointerException.class == 0) {
                    v220 = NativeSupport.raw(a1);
                    // label LABEL_231:
                    v222 = env;
                    if (NumberFormatException.class != 0) {
                        if ((NativeSupport.raw(a1, v220, NumberFormatException.class)) == 0) {
                            v238 = v220 instanceof NumberFormatException;
                            // label LABEL_256:
                            if (v238 == 0) {
                                // goto LABEL_332;
                            }
                            // goto LABEL_258;
                        }
                        if (((int)(NativeSupport.raw(56967, v635))) != 0) {
                            // label LABEL_234:
                            v225 = env;
                            v226 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v226[0] = v220;
                            v232 = Long.valueOf();
                            v226[1] = v232;
                            v233 = Long.valueOf();
                            v226[2] = v233;
                            v237 = InternalUtil.invokeSpread();
                            if (v237 != 0) {
                                Throw();
                            } else {
                                v389 = env;
                                if (NullPointerException.class == 0) {
                                    v241 = NativeSupport.raw(a1);
                                    // goto LABEL_254;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_253;
                            // goto LABEL_378;
                        }
                        // label LABEL_253:
                        v241 = NativeSupport.exceptionOccurred();
                        // label LABEL_254:
                        v80 = env;
                        if (NumberFormatException.class == 0) {
                            // goto LABEL_610;
                        }
                        v238 = NativeSupport.raw(a1, v241, NumberFormatException.class);
                        // goto LABEL_256;
                        v225 = env;
                        if (Class.class == 0) {
                            // goto LABEL_378;
                        }
                        v359 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v225 = env;
                        // label LABEL_378:
                        v241 = NativeSupport.raw(a1);
                        // goto LABEL_254;
                        NativeSupport.raw(a1, v359, 2, v362);
                        if (methodType == 0) {
                            // goto LABEL_253;
                        }
                        v366 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_253;
                        }
                        // goto LABEL_253;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_253;
                        }
                        v368 = env;
                        if (self.findStatic == 0) {
                            v241 = NativeSupport.raw(a1);
                            // goto LABEL_254;
                        }
                        v627 = NativeSupport.raw(a1, "d");
                        v240.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_253;
                        }
                        v373 = env;
                        v374 = NativeSupport.raw(a1, 3, Class.class, 0, v627, v366, MethodHandles.Lookup.class, v635);
                        v373 = env;
                        NativeSupport.raw(a1, v374, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_377;
                        }
                        v379 = env;
                        if (Long.TYPE == 0) {
                            v385 = NativeSupport.raw(a1);
                            // goto LABEL_459;
                        }
                        v381 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v374[1] = v381;
                        v374[2] = Long.TYPE;
                        // label LABEL_377:
                        // label LABEL_459:
                        if ((v385 instanceof NumberFormatException) == 0) {
                            Throw(v385);
                            return;
                        }
                        // label LABEL_258:
                        if (((int)(NativeSupport.raw(56970, v635))) == 0) {
                            v257 = Object.lookup();
                            return;
                            v259 = new Class[3];
                            v259[0] = MethodHandles.Lookup.class;
                            v259[1] = String.class;
                            v259[2] = MethodType.class;
                            v266 = MethodType.methodType();
                            return;
                            v257.findStatic();
                            return;
                            v271 = new Class[3];
                            v271[0] = Object.class;
                            v271[1] = Long.TYPE;
                            v271[2] = Long.TYPE;
                            v280 = MethodType.methodType();
                            v282 = new Object[3];
                            v282[0] = v257;
                            v282[1] = "\u00db";
                            v282[2] = v280;
                            v635 = InternalUtil.invokeMethodHandle();
                            v635 = InternalUtil.spreadOf();
                            v288 = NewGlobalRef(v635);
                            v635 = sub_46EF4360ED20(a1, 56970, v288);
                        }
                        v244 = new Object[3];
                        v244[0] = v385;
                        v249 = Long.valueOf();
                        v244[1] = v249;
                        v250 = Long.valueOf();
                        v244[2] = v250;
                        v254 = InternalUtil.invokeSpread();
                        if (v254 != 0) {
                            // goto LABEL_652;
                        }
                        // goto LABEL_269;
                        v373 = env;
                        v444 = NativeSupport.raw(a1, 3, Object.class, 0, v374);
                        v444[0] = v240;
                        v444[1] = "\u00db";
                        v444[2] = v384;
                        v635 = InternalUtil.invokeMethodHandle();
                        v635 = InternalUtil.spreadOf();
                        v450 = NewGlobalRef(v635);
                        v635 = sub_46EF4360ED20(a1, 56967, v450);
                        // goto LABEL_234;
                        // goto LABEL_377;
                        v385 = NativeSupport.raw(a1);
                        // goto LABEL_459;
                        v78 = NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v220 = NativeSupport.exceptionOccurred();
            // goto LABEL_231;
        }
        // label LABEL_37:
        if (0x7B745EEF03AC10F0 == 0) {
            // label LABEL_269:
            // goto LABEL_654;
        }
        // label LABEL_139:
        if (((int)(NativeSupport.raw(56972, v635))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_220;
            }
            if (lookup == 0) {
                // goto LABEL_220;
            }
            v212 = Object.lookup();
            // goto LABEL_220;
            v323 = env;
            if (Class.class == 0) {
                // goto LABEL_379;
            }
            v324 = NativeSupport.raw(a1, 3, Class.class, 0);
            v323 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_379;
            }
            NativeSupport.raw(a1, v324, 0, MethodHandles.Lookup.class);
            v323 = env;
            if (String.class == 0) {
                // goto LABEL_379;
            }
            NativeSupport.raw(a1, v324, 1, String.class);
            v323 = env;
            if (MethodType.class == 0) {
                // goto LABEL_379;
            }
            NativeSupport.raw(a1, v324, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_220;
            }
            v330 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (bp.class == 0) {
                // goto LABEL_220;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_220;
            }
            v334 = env;
            if (self.findStatic == 0) {
                v213 = NativeSupport.raw(a1);
                // goto LABEL_221;
            }
            v626 = NativeSupport.raw(a1, "d");
            v640 = v212.findStatic();
            // goto LABEL_220;
            v323 = env;
            if (Class.class == 0) {
                // goto LABEL_379;
            }
            v337 = NativeSupport.raw(a1, 4, Class.class, 0, v626, v330, MethodHandles.Lookup.class, v635);
            v323 = env;
            if (Object.class == 0) {
                // goto LABEL_379;
            }
            NativeSupport.raw(a1, v337, 0, Object.class);
            v337[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            v343 = env;
            if (Long.TYPE == 0) {
                v213 = NativeSupport.raw(a1);
                // goto LABEL_221;
            }
            v346 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v337[2] = v346;
            v337[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_220;
            }
            v349 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            v323 = env;
            if (Object.class == 0) {
                // label LABEL_379:
                v213 = NativeSupport.raw(a1);
                // goto LABEL_221;
            }
            v351 = NativeSupport.raw(a1, 3, Object.class, 0, v337);
            v351[0] = v212;
            v351[1] = "\u00fc";
            v351[2] = v349;
            // label LABEL_220:
            v213 = NativeSupport.exceptionOccurred();
            // label LABEL_221:
            v80 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_610;
            }
            if ((NativeSupport.raw(a1, v213, NumberFormatException.class)) == 0) {
                // goto LABEL_332;
            }
            // goto LABEL_301;
            v357 = NewGlobalRef(v635);
            v635 = sub_46EF4360ED20(a1, 56972, v357);
        }
        v134 = env;
        if (Object.class == 0) {
            v78 = NativeSupport.raw(a1);
            v82 = env;
            if ((NativeSupport.raw(a1, v78, NumberFormatException.class)) == 0) {
                // goto LABEL_332;
            }
            // label LABEL_301:
            if (((int)(NativeSupport.raw(56973, v635))) == 0) {
                v291 = Object.lookup();
                return;
                v293 = new Class[3];
                v293[0] = MethodHandles.Lookup.class;
                v293[1] = String.class;
                v293[2] = MethodType.class;
                v300 = MethodType.methodType();
                return;
                v291.findStatic();
                return;
                v305 = new Class[3];
                v305[0] = Object.class;
                v305[1] = Long.TYPE;
                v305[2] = Long.TYPE;
                v314 = MethodType.methodType();
                v316 = new Object[3];
                v316[0] = v291;
                v316[1] = "\u00db";
                v316[2] = v314;
                v635 = InternalUtil.invokeMethodHandle();
                v635 = InternalUtil.spreadOf();
                v128 = NewGlobalRef(v635);
                // label LABEL_330:
                v635 = sub_46EF4360ED20(a1, 56973, v128);
            }
            // label LABEL_87:
            v84 = new Object[3];
            v84[0] = v78;
            v89 = Long.valueOf();
            v84[1] = v89;
            v90 = Long.valueOf();
            v84[2] = v90;
            v94 = InternalUtil.invokeSpread();
            if (v94 != 0) {
                // goto LABEL_652;
            }
            // goto LABEL_98;
            // label LABEL_331:
            NativeSupport.raw(a1);
            // goto LABEL_332;
        }
        v135 = NativeSupport.raw(a1, 4, Object.class, 0);
        v135[0] = v94;
        v135[1] = 0x7B745EEF03AC10F0;
        if (Long.class == 0) {
            // goto LABEL_224;
        }
        if (Long.class == 0) {
            // goto LABEL_224;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_224;
        }
        v141 = Long.valueOf();
        v135[2] = v141;
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        v142 = Long.valueOf();
        v135[3] = v142;
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_224;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_224;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_224;
        }
        v146 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (self == 0) {
            v387 = env;
            if (NullPointerException.class == 0) {
                v215 = NativeSupport.raw(a1);
                // goto LABEL_225;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
        }
        // label LABEL_224:
        v215 = NativeSupport.exceptionOccurred();
        // label LABEL_225:
        v217 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_603;
        }
        if ((NativeSupport.raw(a1, v215, NumberFormatException.class)) == 0) {
            // goto LABEL_332;
        }
        // goto LABEL_301;
        v636 = NativeSupport.getField(self, v147);
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (v15 < 0x99958A4A3361677B) {
            v148 = -(v15 != 0x99958A4A3361677A);
        }
        if (v15 >= 0x99958A4A3361677A) {
            if ((v636 == 0) && (v31 == 0)) {
                // label LABEL_160:
                // goto LABEL_161;
            }
        }
        if (sj.class == 0) {
            // goto LABEL_405;
        }
        if (self.h == 0) {
            // goto LABEL_405;
        }
        if (v31 == 0) {
            v395 = env;
            if (NullPointerException.class == 0) {
                v396 = NativeSupport.raw(a1);
                // goto LABEL_406;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_405:
            v396 = NativeSupport.exceptionOccurred();
            // label LABEL_406:
            v217 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_603;
            }
            if ((NativeSupport.raw(a1, v396, NumberFormatException.class)) == 0) {
                // goto LABEL_332;
            }
            // label LABEL_408:
            if (((int)(NativeSupport.raw(56975, v635))) == 0) {
                v411 = Object.lookup();
                return;
                v413 = new Class[3];
                v413[0] = MethodHandles.Lookup.class;
                v413[1] = String.class;
                v413[2] = MethodType.class;
                v420 = MethodType.methodType();
                return;
                v411.findStatic();
                return;
                v425 = new Class[3];
                v425[0] = Object.class;
                v425[1] = Long.TYPE;
                v425[2] = Long.TYPE;
                v434 = MethodType.methodType();
                v436 = new Object[3];
                v436[0] = v411;
                v436[1] = "\u00db";
                v436[2] = v434;
                v635 = InternalUtil.invokeMethodHandle();
                v635 = InternalUtil.spreadOf();
                v442 = NewGlobalRef(v635);
                v635 = sub_46EF4360ED20(a1, 56975, v442);
            }
            v399 = new Object[3];
            v399[0] = v396;
            v404 = Long.valueOf();
            v399[1] = v404;
            v405 = Long.valueOf();
            v399[2] = v405;
            v409 = InternalUtil.invokeSpread();
            // goto LABEL_651;
        }
        if (NativeSupport.hasException()) {
            v78 = NativeSupport.exceptionOccurred();
            v80 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_610;
            }
            if ((NativeSupport.raw(a1, v78, NumberFormatException.class)) == 0) {
                // goto LABEL_332;
            }
            // goto LABEL_408;
        }
        if (v636 == 0) {
            if (((int)(0x7B745EEF03AC10F0.h())) == 0) {
                // goto LABEL_160;
            }
            // label LABEL_161:
        }
        if (Boolean.class == 0) {
            // goto LABEL_398;
        }
        if (Boolean.class == 0) {
            // goto LABEL_398;
        }
        v153 = env;
        if (Boolean.valueOf == 0) {
            // goto LABEL_450;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (((int)(NativeSupport.raw(56976, v635))) != 0) {
            // goto LABEL_195;
        }
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        if (lookup == 0) {
            // goto LABEL_212;
        }
        v639 = Object.lookup();
        // goto LABEL_212;
        v156 = env;
        if (Class.class == 0) {
            // goto LABEL_465;
        }
        v157 = NativeSupport.raw(a1, 3, Class.class, 0);
        v156 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_465;
        }
        NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
        v156 = env;
        if (String.class == 0) {
            // goto LABEL_465;
        }
        NativeSupport.raw(a1, v157, 1, String.class);
        v156 = env;
        if (MethodType.class == 0) {
            // goto LABEL_465;
        }
        NativeSupport.raw(a1, v157, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_212;
        }
        v163 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (bp.class == 0) {
            // goto LABEL_212;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_212;
        }
        v167 = env;
        if (self.findStatic == 0) {
            v207 = NativeSupport.raw(a1);
            // goto LABEL_466;
        }
        v623 = NativeSupport.raw(a1, "d");
        v639 = v639.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (A7.class == 0) {
            // goto LABEL_212;
        }
        v156 = env;
        if (Class.class == 0) {
            // goto LABEL_465;
        }
        v171 = NativeSupport.raw(a1, 4, Class.class, 0, v623, v163, MethodHandles.Lookup.class);
        v156 = env;
        if (Object.class == 0) {
            // goto LABEL_465;
        }
        NativeSupport.raw(a1, v171, 0, Object.class);
        v171[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_212;
        }
        v177 = env;
        if (Long.TYPE == 0) {
            v207 = NativeSupport.raw(a1);
            // goto LABEL_466;
        }
        v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v171[2] = v179;
        v171[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_212;
        }
        v182 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v156 = env;
        if (Object.class == 0) {
            // label LABEL_465:
            v207 = NativeSupport.raw(a1);
            // label LABEL_466:
            v80 = env;
            if ((NativeSupport.raw(a1, v207, NumberFormatException.class)) != 0) {
                // goto LABEL_468;
            }
            // goto LABEL_332;
            // label LABEL_610:
            NativeSupport.raw(a1);
            // goto LABEL_332;
        }
        v184 = NativeSupport.raw(a1, 3, Object.class, 0, v171);
        v184[0] = v639;
        v184[1] = "\u00fc";
        v184[2] = v182;
        if (InternalUtil.class == 0) {
            // goto LABEL_212;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_212;
        }
        v635 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_212;
        }
        v635 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v190 = NewGlobalRef(v635);
        v635 = sub_46EF4360ED20(a1, 56976, v190);
        // label LABEL_195:
        v153 = env;
        if (Object.class == 0) {
            // label LABEL_450:
            v392 = NativeSupport.raw(a1);
            // goto LABEL_399;
        }
        v192 = NativeSupport.raw(a1, 4, Object.class, 0);
        v192[0] = v409;
        v192[1] = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack);
        if (Long.class == 0) {
            // goto LABEL_398;
        }
        if (Long.class == 0) {
            // goto LABEL_398;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_398;
        }
        v198 = Long.valueOf();
        v192[2] = v198;
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v199 = Long.valueOf();
        v192[3] = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_398;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_398;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_398;
        }
        v203 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (self == 0) {
            v205 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_209;
            // label LABEL_212:
            v207 = NativeSupport.exceptionOccurred();
            // goto LABEL_466;
            v392 = NativeSupport.raw(a1);
            // label LABEL_399:
            v217 = env;
            if ((NativeSupport.raw(a1, v392, NumberFormatException.class)) != 0) {
                // label LABEL_468:
                if (((int)(NativeSupport.raw(56978, v635))) == 0) {
                    v467 = Object.lookup();
                    return;
                    v469 = new Class[3];
                    v469[0] = MethodHandles.Lookup.class;
                    v469[1] = String.class;
                    v469[2] = MethodType.class;
                    v476 = MethodType.methodType();
                    return;
                    v467.findStatic();
                    return;
                    v481 = new Class[3];
                    v481[0] = Object.class;
                    v481[1] = Long.TYPE;
                    v481[2] = Long.TYPE;
                    v490 = MethodType.methodType();
                    v492 = new Object[3];
                    v492[0] = v467;
                    v492[1] = "\u00db";
                    v492[2] = v490;
                    v635 = InternalUtil.invokeMethodHandle();
                    v635 = InternalUtil.spreadOf();
                    v498 = NewGlobalRef(v635);
                    v635 = sub_46EF4360ED20(a1, 56978, v498);
                }
                v455 = new Object[3];
                v455[0] = v392;
                v460 = Long.valueOf();
                v455[1] = v460;
                v461 = Long.valueOf();
                v455[2] = v461;
                v465 = InternalUtil.invokeSpread();
                // label LABEL_651:
                if (v465 != 0) {
                    // label LABEL_652:
                    Throw();
                    return;
                }
                // goto LABEL_654;
                return;
            }
            // label LABEL_332:
            Throw(v392);
            return;
            // goto LABEL_603;
        }
        // label LABEL_209:
        // label LABEL_398:
        v392 = NativeSupport.exceptionOccurred();
        // goto LABEL_399;
        v636 = NativeSupport.getField(v465, v206);
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (v15 >= 0) {
            v499 = -(v15 != 0);
        }
        if (v499 < 0) {
            if ((v636 == 0) && (v31 == 0)) {
                // label LABEL_519:
                // goto LABEL_520;
            }
        }
        if (sj.class == 0) {
            v78 = NativeSupport.exceptionOccurred();
            v217 = env;
            if ((NativeSupport.raw(a1, v78, NumberFormatException.class)) == 0) {
                // goto LABEL_332;
            }
            // goto LABEL_613;
            // label LABEL_603:
            NativeSupport.raw(a1);
            // goto LABEL_332;
        }
        if (self.i == 0) {
            // goto LABEL_607;
        }
        if (v31 == 0) {
            v573 = env;
            if (NullPointerException.class == 0) {
                v574 = NativeSupport.raw(a1);
                // goto LABEL_609;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_607:
            v574 = NativeSupport.exceptionOccurred();
            // label LABEL_609:
            v80 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_610;
            }
            if ((NativeSupport.raw(a1, v574, NumberFormatException.class)) == 0) {
                // goto LABEL_332;
            }
            // label LABEL_613:
            if (((int)(NativeSupport.raw(56980, v635))) == 0) {
                v577 = Object.lookup();
                return;
                v579 = new Class[3];
                v579[0] = MethodHandles.Lookup.class;
                v579[1] = String.class;
                v579[2] = MethodType.class;
                v586 = MethodType.methodType();
                return;
                v577.findStatic();
                return;
                v591 = new Class[3];
                v591[0] = Object.class;
                v591[1] = Long.TYPE;
                v591[2] = Long.TYPE;
                v600 = MethodType.methodType();
                v602 = new Object[3];
                v602[0] = v577;
                v602[1] = "\u00db";
                v602[2] = v600;
                v635 = InternalUtil.invokeMethodHandle();
                v635 = InternalUtil.spreadOf();
                v608 = NewGlobalRef(v635);
                v635 = sub_46EF4360ED20(a1, 56980, v608);
            }
            v610 = new Object[3];
            v610[0] = v574;
            v615 = Long.valueOf();
            v610[1] = v615;
            v616 = Long.valueOf();
            v610[2] = v616;
            v620 = InternalUtil.invokeSpread();
            // goto LABEL_651;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_607;
        }
        if (v636 == 0) {
            if (((int)(0x7B745EEF03AC10F0.i())) == 0) {
                // goto LABEL_519;
            }
            // label LABEL_520:
        }
        if (((int)(NativeSupport.raw(56981, v635))) == 0) {
            v506 = Object.lookup();
            return;
            v508 = new Class[3];
            v508[0] = MethodHandles.Lookup.class;
            v508[1] = String.class;
            v508[2] = MethodType.class;
            v514 = MethodType.methodType();
            return;
            v639 = v506.findStatic();
            return;
            v518 = new Class[4];
            v518[0] = Object.class;
            v518[1] = Object.class;
            v518[2] = Long.TYPE;
            v518[3] = Long.TYPE;
            v528 = MethodType.methodType();
            v530 = new Object[3];
            v530[0] = v506;
            v530[1] = "\u00fc";
            v530[2] = v528;
            v635 = InternalUtil.invokeMethodHandle();
            v635 = InternalUtil.spreadOf();
            v536 = NewGlobalRef(v635);
            v635 = sub_46EF4360ED20(a1, 56981, v536);
        }
        v538 = new Object[4];
        v538[0] = v620;
        v538[1] = Boolean.valueOf(1);
        v543 = Long.valueOf();
        v538[2] = v543;
        v544 = Long.valueOf();
        v538[3] = v544;
        v548 = InternalUtil.invokeSpread();
        v559 = List.of(self.v, self.o, self.q);
        v560 = List.of(self.v, self.o, self.q);
        v638 = 2;
        if ((List.of(self.v, self.o, self.q)) != 0) {
            v560[0] = /*value unresolved*/ null;
            v564 = Long.valueOf(List.of(self.v, self.o, self.q));
            List.of(self.v, self.o, self.q)[0] = /*value unresolved*/ null;
            v569 = Integer.valueOf(1);
            if (1 != 0) {
                1[0] = /*value unresolved*/ null;
                self.s(1);
                return;
            }
        }
        // label LABEL_654:
    }

    // native EA: 0x46ef36344f70  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void O(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v33;
            long v39;
            long v41;
            long v48;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v77;
            long v78;
            long v80;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            long v97;
            long v99;
            long v106;
            long v111;
            long v120;
            long v122;
            long v128;
            long v132;
            long v134;
            long v135;
            long v141;
            long v142;
            long v146;
            long v147;
            int v148;
            long v153;
            long v154;
            long v156;
            long v158;
            long v160;
            long v161;
            long v164;
            long v165;
            long v167;
            long v170;
            long v171;
            long v177;
            long v178;
            long v182;
            byte v183;
            long v185;
            long v186;
            long v189;
            long v194;
            long v195;
            long v199;
            long v201;
            long v203;
            long v210;
            long v215;
            long v224;
            long v226;
            long v232;
            long v234;
            long v236;
            long v239;
            long v241;
            long v248;
            long v253;
            long v262;
            long v264;
            long v271;
            long v272;
            long v278;
            long v282;
            long v285;
            long v291;
            long v294;
            long v297;
            long v299;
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
            long v335;
            long v337;
            long v341;
            long v342;
            long v345;
            long v350;
            long v351;
            long v355;
            long v357;
            long v359;
            long v366;
            long v371;
            long v380;
            long v382;
            long v388;
            long v390;
            long v396;
            long v401;
            long v402;
            long v408;
            long v412;
            long v416;
            long v422;
            long v424;
            long v427;
            long v429;
            long v435;
            long v437;
            long v443;
            long v444;
            long v448;
            double v451;
            long v454;
            long v456;
            long v462;
            long v466;
            long v479;
            long v481;
            long v487;
            long v489;
            long v493;
            long v498;
            long v499;
            long v503;
            long v514;
            long v515;
            long v519;
            long v524;
            long v526;
            long v529;
            long v530;
            long v536;
            long v537;
            long v541;
            long v543;
            long v545;
            long v552;
            long v554;
            long v560;
            long v561;
            long v566;
            long v568;
            long v571;
            long v573;
            long v579;
            long v580;
            long v582;
            long v585;
            long v587;
            long v594;
            long v599;
            long v608;
            long v610;
            long v616;
            long v618;
            long v623;
            long v624;
            long v628;
            long v630;
            long v635;
            long v636;
            long v639;
            long v641;
            long v646;
            long v647;
            Object[] v648 = new Object[5];
            long v649;
            long v650;
            long v651;
            long v652;

        if (arg0 == 0) {
            // goto LABEL_47;
        }
        if (arg0.length <= 0) {
            // goto LABEL_47;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_47:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_99;
        }
        v11 = arg0[0].longValue();
        v15 = bp.n ^ v11;
        if (((int)(NativeSupport.raw(56952, v646))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v39.findStatic();
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v39;
            v67[1] = "\u00db";
            v67[2] = v65;
            v646 = InternalUtil.invokeMethodHandle();
            v646 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v646);
            v646 = sub_46EF4360ED20(a1, 56952, v73);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v647 = v27.intValue();
        if (self == 0) {
        }
        if (self.E == 0) {
            // label LABEL_99:
            return;
        }
        v31 = self.E.Y();
        if (self == 0) {
            v77 = env;
            if (NullPointerException.class == 0) {
                v75 = NativeSupport.raw(a1);
                // goto LABEL_86;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
        }
        v75 = NativeSupport.exceptionOccurred();
        // label LABEL_86:
        v82 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_289;
        }
        if ((NativeSupport.raw(a1, v75, NumberFormatException.class)) == 0) {
            // goto LABEL_651;
        }
        // label LABEL_88:
        if (((int)(NativeSupport.raw(56953, v646))) != 0) {
            // goto LABEL_89;
        }
        v97 = Object.lookup();
        return;
        v99 = new Class[3];
        v99[0] = MethodHandles.Lookup.class;
        v99[1] = String.class;
        v99[2] = MethodType.class;
        v106 = MethodType.methodType();
        return;
        v97.findStatic();
        return;
        v111 = new Class[3];
        v111[0] = Object.class;
        v111[1] = Long.TYPE;
        v111[2] = Long.TYPE;
        v120 = MethodType.methodType();
        v122 = new Object[3];
        v122[0] = v97;
        v122[1] = "\u00db";
        v122[2] = v120;
        v646 = InternalUtil.invokeMethodHandle();
        v646 = InternalUtil.spreadOf();
        v128 = NewGlobalRef(v646);
        // goto LABEL_288;
        v647 = NativeSupport.getField(v75, v33);
        if (NativeSupport.hasException()) {
            // label LABEL_82:
            v78 = NativeSupport.exceptionOccurred();
            v80 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_355;
            }
            if ((NativeSupport.raw(a1, v78, NumberFormatException.class)) == 0) {
                // goto LABEL_651;
            }
            // goto LABEL_88;
        }
        if (v647 == 0) {
            // goto LABEL_131;
        }
        if (v31 == 0) {
            // goto LABEL_136;
        }
        if (PP.class == 0) {
            // goto LABEL_183;
        }
        if (self.V == 0) {
            // goto LABEL_183;
        }
        if (v31 == 0) {
            v164 = env;
            if (NullPointerException.class == 0) {
                v165 = NativeSupport.raw(a1);
                // label LABEL_184:
                v167 = env;
                if (NumberFormatException.class != 0) {
                    if ((NativeSupport.raw(a1, v165, NumberFormatException.class)) == 0) {
                        v183 = v165 instanceof NumberFormatException;
                        // label LABEL_209:
                        if (v183 == 0) {
                            // goto LABEL_651;
                        }
                        // label LABEL_211:
                        if (((int)(NativeSupport.raw(56956, v646))) == 0) {
                            v201 = Object.lookup();
                            return;
                            v203 = new Class[3];
                            v203[0] = MethodHandles.Lookup.class;
                            v203[1] = String.class;
                            v203[2] = MethodType.class;
                            v210 = MethodType.methodType();
                            return;
                            v201.findStatic();
                            return;
                            v215 = new Class[3];
                            v215[0] = Object.class;
                            v215[1] = Long.TYPE;
                            v215[2] = Long.TYPE;
                            v224 = MethodType.methodType();
                            v226 = new Object[3];
                            v226[0] = v201;
                            v226[1] = "\u00db";
                            v226[2] = v224;
                            v646 = InternalUtil.invokeMethodHandle();
                            v646 = InternalUtil.spreadOf();
                            v232 = NewGlobalRef(v646);
                            v646 = sub_46EF4360ED20(a1, 56956, v232);
                        }
                        v189 = new Object[3];
                        v189[0] = v165;
                        v194 = Long.valueOf();
                        v189[1] = v194;
                        v195 = Long.valueOf();
                        v189[2] = v195;
                        v199 = InternalUtil.invokeSpread();
                        if (v199 != 0) {
                            // goto LABEL_649;
                        }
                        // goto LABEL_251;
                    }
                    if (((int)(NativeSupport.raw(56954, v646))) != 0) {
                        // label LABEL_187:
                        v170 = env;
                        v171 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v171[0] = v165;
                        v177 = Long.valueOf();
                        v171[1] = v177;
                        v178 = Long.valueOf();
                        v171[2] = v178;
                        v182 = InternalUtil.invokeSpread();
                        if (v182 != 0) {
                            Throw();
                        } else {
                            v337 = env;
                            if (NullPointerException.class == 0) {
                                v186 = NativeSupport.raw(a1);
                                // goto LABEL_207;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_206;
                        // goto LABEL_336;
                    }
                    // label LABEL_206:
                    v186 = NativeSupport.exceptionOccurred();
                    // label LABEL_207:
                    v80 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_355;
                    }
                    v183 = NativeSupport.raw(a1, v186, NumberFormatException.class);
                    // goto LABEL_209;
                    v170 = env;
                    if (Class.class == 0) {
                        // goto LABEL_336;
                    }
                    v307 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v170 = env;
                    // label LABEL_336:
                    v186 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                    NativeSupport.raw(a1, v307, 2, v310);
                    if (methodType == 0) {
                        // goto LABEL_206;
                    }
                    v314 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_206;
                    }
                    // goto LABEL_206;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_206;
                    }
                    v316 = env;
                    if (self.findStatic == 0) {
                        v186 = NativeSupport.raw(a1);
                        // goto LABEL_207;
                    }
                    v636 = NativeSupport.raw(a1, "d");
                    v185.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_206;
                    }
                    v321 = env;
                    v322 = NativeSupport.raw(a1, 3, Class.class, 0, v636, v314, MethodHandles.Lookup.class, v646);
                    v321 = env;
                    NativeSupport.raw(a1, v322, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_335;
                    }
                    v327 = env;
                    if (Long.TYPE == 0) {
                        v333 = NativeSupport.raw(a1);
                        // goto LABEL_411;
                    }
                    v329 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v322[1] = v329;
                    v322[2] = Long.TYPE;
                    // label LABEL_335:
                    // label LABEL_411:
                    if ((v333 instanceof NumberFormatException) == 0) {
                        // goto LABEL_662;
                    }
                    // goto LABEL_211;
                    v321 = env;
                    v390 = NativeSupport.raw(a1, 3, Object.class, 0, v322);
                    v390[0] = v185;
                    v390[1] = "\u00db";
                    v390[2] = v332;
                    v646 = InternalUtil.invokeMethodHandle();
                    v646 = InternalUtil.spreadOf();
                    v396 = NewGlobalRef(v646);
                    v646 = sub_46EF4360ED20(a1, 56954, v396);
                    // goto LABEL_187;
                    // goto LABEL_335;
                    v333 = NativeSupport.raw(a1);
                    // goto LABEL_411;
                    v78 = NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_651;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_183:
            v165 = NativeSupport.exceptionOccurred();
            // goto LABEL_184;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if ((0x1C570CB5C25E77D3.V()) == 0) {
            // label LABEL_136:
            if (((int)(NativeSupport.raw(56955, v652))) != 0) {
                // label LABEL_138:
                // goto LABEL_139;
            }
            v156 = NativeSupport.newString(0);
            v652 = v156.intern();
            v158 = NewGlobalRef(v652);
            v132 = sub_46EF4360ED20(a1, 56955, v158);
            // goto LABEL_138;
            // goto LABEL_206;
        }
        // label LABEL_131:
        if (v31 == 0) {
            // label LABEL_251:
            // goto LABEL_653;
        }
        // label LABEL_139:
        if (((int)(NativeSupport.raw(56957, v646))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_177;
            }
            if (lookup == 0) {
                // goto LABEL_177;
            }
            v160 = Object.lookup();
            // goto LABEL_177;
            v271 = env;
            if (Class.class == 0) {
                // goto LABEL_337;
            }
            v272 = NativeSupport.raw(a1, 3, Class.class, 0);
            v271 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v272, 0, MethodHandles.Lookup.class);
            v271 = env;
            if (String.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v272, 1, String.class);
            v271 = env;
            if (MethodType.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v272, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_177;
            }
            v278 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            if (bp.class == 0) {
                // goto LABEL_177;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_177;
            }
            v282 = env;
            if (self.findStatic == 0) {
                v161 = NativeSupport.raw(a1);
                // goto LABEL_178;
            }
            v635 = NativeSupport.raw(a1, "d");
            v651 = v160.findStatic();
            // goto LABEL_177;
            v271 = env;
            if (Class.class == 0) {
                // goto LABEL_337;
            }
            v285 = NativeSupport.raw(a1, 4, Class.class, 0, v635, v278, MethodHandles.Lookup.class, v646);
            v271 = env;
            if (Object.class == 0) {
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, v285, 0, Object.class);
            v285[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_177;
            }
            v291 = env;
            if (Long.TYPE == 0) {
                v161 = NativeSupport.raw(a1);
                // goto LABEL_178;
            }
            v294 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v285[2] = v294;
            v285[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_177;
            }
            v297 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
            v271 = env;
            if (Object.class == 0) {
                // label LABEL_337:
                v161 = NativeSupport.raw(a1);
                // goto LABEL_178;
            }
            v299 = NativeSupport.raw(a1, 3, Object.class, 0, v285);
            v299[0] = v160;
            v299[1] = "\u00fc";
            v299[2] = v297;
            // label LABEL_177:
            v161 = NativeSupport.exceptionOccurred();
            // label LABEL_178:
            v80 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_355;
            }
            if ((NativeSupport.raw(a1, v161, NumberFormatException.class)) == 0) {
                // goto LABEL_651;
            }
            // goto LABEL_259;
            v305 = NewGlobalRef(v646);
            v646 = sub_46EF4360ED20(a1, 56957, v305);
        }
        v134 = env;
        if (Object.class == 0) {
            v78 = NativeSupport.raw(a1);
            v82 = env;
            if ((NativeSupport.raw(a1, v78, NumberFormatException.class)) == 0) {
                // goto LABEL_651;
            }
            // label LABEL_259:
            if (((int)(NativeSupport.raw(56958, v646))) == 0) {
                v239 = Object.lookup();
                return;
                v241 = new Class[3];
                v241[0] = MethodHandles.Lookup.class;
                v241[1] = String.class;
                v241[2] = MethodType.class;
                v248 = MethodType.methodType();
                return;
                v239.findStatic();
                return;
                v253 = new Class[3];
                v253[0] = Object.class;
                v253[1] = Long.TYPE;
                v253[2] = Long.TYPE;
                v262 = MethodType.methodType();
                v264 = new Object[3];
                v264[0] = v239;
                v264[1] = "\u00db";
                v264[2] = v262;
                v646 = InternalUtil.invokeMethodHandle();
                v646 = InternalUtil.spreadOf();
                v128 = NewGlobalRef(v646);
                // label LABEL_288:
                v646 = sub_46EF4360ED20(a1, 56958, v128);
            }
            // label LABEL_89:
            v84 = new Object[3];
            v84[0] = v78;
            v89 = Long.valueOf();
            v84[1] = v89;
            v90 = Long.valueOf();
            v84[2] = v90;
            v94 = InternalUtil.invokeSpread();
            if (v94 != 0) {
                // label LABEL_649:
                Throw();
                return;
            }
            // goto LABEL_99;
            // label LABEL_289:
            NativeSupport.raw(a1);
            // goto LABEL_651;
        }
        v135 = NativeSupport.raw(a1, 4, Object.class, 0);
        v135[0] = v94;
        v135[1] = 0x1C570CB5C25E77D3;
        if (Long.class == 0) {
            // goto LABEL_253;
        }
        if (Long.class == 0) {
            // goto LABEL_253;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_253;
        }
        v141 = Long.valueOf();
        v135[2] = v141;
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        v142 = Long.valueOf();
        v135[3] = v142;
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_253;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_253;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_253;
        }
        v146 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        if (self == 0) {
            v335 = env;
            if (NullPointerException.class == 0) {
                v234 = NativeSupport.raw(a1);
                // goto LABEL_254;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_177;
            }
        }
        // label LABEL_253:
        v234 = NativeSupport.exceptionOccurred();
        // label LABEL_254:
        v236 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_650;
        }
        if ((NativeSupport.raw(a1, v234, NumberFormatException.class)) == 0) {
            // goto LABEL_651;
        }
        // goto LABEL_259;
        v647 = NativeSupport.getField(self, v147);
        if (NativeSupport.hasException()) {
            // goto LABEL_177;
        }
        if (v15 <= 0) {
            v148 = -(v15 != 0);
        }
        if (v15 >= 0) {
            if ((v647 != 0) && (v31 == 0)) {
                // label LABEL_160:
                // label LABEL_161:
                // goto LABEL_162;
            }
        }
        if (PP.class == 0) {
            // goto LABEL_361;
        }
        if (self.s == 0) {
            // goto LABEL_361;
        }
        if (0 == 0) {
            v341 = env;
            if (NullPointerException.class == 0) {
                v342 = NativeSupport.raw(a1);
                // goto LABEL_362;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_361:
            v342 = NativeSupport.exceptionOccurred();
            // label LABEL_362:
            v236 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_650;
            }
            if ((NativeSupport.raw(a1, v342, NumberFormatException.class)) == 0) {
                // goto LABEL_651;
            }
            // goto LABEL_364;
        }
        if (NativeSupport.hasException()) {
            v78 = NativeSupport.exceptionOccurred();
            v80 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_355;
            }
            if ((NativeSupport.raw(a1, v78, NumberFormatException.class)) == 0) {
                // goto LABEL_651;
            }
            // label LABEL_364:
            if (((int)(NativeSupport.raw(56959, v646))) == 0) {
                v357 = Object.lookup();
                return;
                v359 = new Class[3];
                v359[0] = MethodHandles.Lookup.class;
                v359[1] = String.class;
                v359[2] = MethodType.class;
                v366 = MethodType.methodType();
                return;
                v357.findStatic();
                return;
                v371 = new Class[3];
                v371[0] = Object.class;
                v371[1] = Long.TYPE;
                v371[2] = Long.TYPE;
                v380 = MethodType.methodType();
                v382 = new Object[3];
                v382[0] = v357;
                v382[1] = "\u00db";
                v382[2] = v380;
                v646 = InternalUtil.invokeMethodHandle();
                v646 = InternalUtil.spreadOf();
                v388 = NewGlobalRef(v646);
                v646 = sub_46EF4360ED20(a1, 56959, v388);
            }
            v345 = new Object[3];
            v345[0] = v78;
            v350 = Long.valueOf();
            v345[1] = v350;
            v351 = Long.valueOf();
            v345[2] = v351;
            v355 = InternalUtil.invokeSpread();
            // goto LABEL_648;
        }
        if (v647 != 0) {
            if (((int)0x1C570CB5C25E77D3) != 0) {
                // goto LABEL_161;
            }
            // goto LABEL_160;
        }
        // label LABEL_162:
        if (Boolean.class == 0) {
            // goto LABEL_549;
        }
        if (Boolean.class == 0) {
            // goto LABEL_549;
        }
        v153 = env;
        if (Boolean.valueOf == 0) {
            // goto LABEL_594;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_166:
            v154 = NativeSupport.exceptionOccurred();
            // goto LABEL_167;
        }
        if (((int)(NativeSupport.raw(56961, v646))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            if (lookup == 0) {
                // goto LABEL_166;
            }
            v650 = Object.lookup();
            // goto LABEL_166;
            v401 = env;
            if (Class.class == 0) {
                // goto LABEL_600;
            }
            v402 = NativeSupport.raw(a1, 3, Class.class, 0);
            v401 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_600;
            }
            NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
            v401 = env;
            if (String.class == 0) {
                // goto LABEL_600;
            }
            NativeSupport.raw(a1, v402, 1, String.class);
            v401 = env;
            if (MethodType.class == 0) {
                // goto LABEL_600;
            }
            NativeSupport.raw(a1, v402, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_166;
            }
            v408 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (bp.class == 0) {
                // goto LABEL_166;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_166;
            }
            v412 = env;
            if (self.findStatic == 0) {
                v154 = NativeSupport.raw(a1);
                // goto LABEL_167;
            }
            v639 = NativeSupport.raw(a1, "d");
            v650 = v650.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (A7.class == 0) {
                // goto LABEL_166;
            }
            v401 = env;
            if (Class.class == 0) {
                // goto LABEL_600;
            }
            v416 = NativeSupport.raw(a1, 4, Class.class, 0, v639, v408, MethodHandles.Lookup.class);
            v401 = env;
            if (Object.class == 0) {
                // goto LABEL_600;
            }
            NativeSupport.raw(a1, v416, 0, Object.class);
            v416[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_166;
            }
            v422 = env;
            if (Long.TYPE == 0) {
                // label LABEL_601:
                v154 = NativeSupport.raw(a1);
                // label LABEL_167:
                v80 = env;
                if ((NativeSupport.raw(a1, v154, NumberFormatException.class)) == 0) {
                    // goto LABEL_651;
                }
                // goto LABEL_552;
                // label LABEL_355:
                NativeSupport.raw(a1);
                // goto LABEL_651;
            }
            v424 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v416[2] = v424;
            v416[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_166;
            }
            v427 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            v401 = env;
            if (Object.class == 0) {
                // label LABEL_600:
                v154 = NativeSupport.raw(a1);
                // goto LABEL_167;
            }
            v429 = NativeSupport.raw(a1, 3, Object.class, 0, v416);
            v429[0] = v650;
            v429[1] = "\u00fc";
            v429[2] = v427;
            if (InternalUtil.class == 0) {
                // goto LABEL_166;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_166;
            }
            v646 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_166;
            }
            v646 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            v435 = NewGlobalRef(v646);
            v646 = sub_46EF4360ED20(a1, 56961, v435);
        }
        v153 = env;
        if (Object.class == 0) {
            // label LABEL_594:
            v526 = NativeSupport.raw(a1);
            // goto LABEL_550;
        }
        v437 = NativeSupport.raw(a1, 4, Object.class, 0);
        v437[0] = v355;
        v437[1] = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack);
        if (Long.class == 0) {
            // goto LABEL_549;
        }
        if (Long.class == 0) {
            // goto LABEL_549;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_549;
        }
        v443 = Long.valueOf();
        v437[2] = v443;
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        v444 = Long.valueOf();
        v437[3] = v444;
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        // label LABEL_549:
        v526 = NativeSupport.exceptionOccurred();
        // label LABEL_550:
        v236 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_650;
        }
        if ((NativeSupport.raw(a1, v526, NumberFormatException.class)) == 0) {
            // goto LABEL_651;
        }
        // label LABEL_552:
        if (((int)(NativeSupport.raw(56962, v646))) != 0) {
            // goto LABEL_553;
        }
        if (Object.class == 0) {
            // goto LABEL_606;
        }
        if (lookup == 0) {
            // goto LABEL_606;
        }
        v543 = Object.lookup();
        // goto LABEL_606;
        v529 = env;
        if (Class.class == 0) {
            // goto LABEL_598;
        }
        v545 = NativeSupport.raw(a1, 3, Class.class, 0);
        v529 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_598;
        }
        NativeSupport.raw(a1, v545, 0, MethodHandles.Lookup.class);
        v529 = env;
        if (String.class == 0) {
            // goto LABEL_598;
        }
        NativeSupport.raw(a1, v545, 1, String.class);
        v529 = env;
        if (MethodType.class == 0) {
            // goto LABEL_598;
        }
        NativeSupport.raw(a1, v545, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_606;
        }
        v552 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_606;
        }
        // goto LABEL_606;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_606;
        }
        v554 = env;
        if (self.findStatic == 0) {
            v580 = NativeSupport.raw(a1);
            // goto LABEL_607;
        }
        v641 = NativeSupport.raw(a1, "d");
        v650 = v543.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_606;
        }
        if (NumberFormatException.class == 0) {
            v78 = NativeSupport.exceptionOccurred();
            // goto LABEL_651;
        }
        v560 = env;
        v561 = NativeSupport.raw(a1, 3, Class.class, 0, v641, v552, MethodHandles.Lookup.class);
        v560 = env;
        NativeSupport.raw(a1, v561, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_593;
        }
        v566 = env;
        if (Long.TYPE == 0) {
            v579 = NativeSupport.raw(a1);
            // goto LABEL_658;
        }
        v568 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v561[1] = v568;
        v561[2] = Long.TYPE;
        // label LABEL_593:
        // goto LABEL_658;
        v560 = env;
        v573 = NativeSupport.raw(a1, 3, Object.class, 0, v561);
        v573[0] = v543;
        v573[1] = "\u00db";
        v573[2] = v571;
        v646 = InternalUtil.invokeMethodHandle();
        v646 = InternalUtil.spreadOf();
        v630 = NewGlobalRef(v646);
        v646 = sub_46EF4360ED20(a1, 56962, v630);
        // label LABEL_553:
        v529 = env;
        v530 = NativeSupport.raw(a1, 3, Object.class, 0);
        v530[0] = v526;
        if (Long.class == 0) {
            // goto LABEL_606;
        }
        if (Long.class == 0) {
            // goto LABEL_606;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_606;
        }
        v536 = Long.valueOf();
        v530[1] = v536;
        if (NativeSupport.hasException()) {
            // goto LABEL_606;
        }
        v537 = Long.valueOf();
        v530[2] = v537;
        if (NativeSupport.hasException()) {
            // goto LABEL_606;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_606;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_606;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_606;
        }
        v541 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_606;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_606;
        }
        if (v541 != 0) {
            Throw();
            // label LABEL_606:
            v580 = NativeSupport.exceptionOccurred();
            // goto LABEL_607;
        }
        v582 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_606;
        v580 = NativeSupport.raw(a1);
        // label LABEL_607:
        v236 = env;
        if ((NativeSupport.raw(a1, v580, NumberFormatException.class)) != 0) {
            // label LABEL_610:
            if (((int)(NativeSupport.raw(56963, v646))) == 0) {
                v585 = Object.lookup();
                return;
                v587 = new Class[3];
                v587[0] = MethodHandles.Lookup.class;
                v587[1] = String.class;
                v587[2] = MethodType.class;
                v594 = MethodType.methodType();
                return;
                v585.findStatic();
                return;
                v599 = new Class[3];
                v599[0] = Object.class;
                v599[1] = Long.TYPE;
                v599[2] = Long.TYPE;
                v608 = MethodType.methodType();
                v610 = new Object[3];
                v610[0] = v585;
                v610[1] = "\u00db";
                v610[2] = v608;
                v646 = InternalUtil.invokeMethodHandle();
                v646 = InternalUtil.spreadOf();
                v616 = NewGlobalRef(v646);
                v646 = sub_46EF4360ED20(a1, 56963, v616);
            }
            v618 = new Object[3];
            v618[0] = v580;
            v623 = Long.valueOf();
            v618[1] = v623;
            v624 = Long.valueOf();
            v618[2] = v624;
            v628 = InternalUtil.invokeSpread();
            // label LABEL_648:
            if (v628 != 0) {
                // goto LABEL_649;
            }
            // goto LABEL_653;
            return;
        }
        // label LABEL_651:
        Throw(v580);
        return;
        // label LABEL_650:
        NativeSupport.raw(a1);
        // goto LABEL_651;
        // label LABEL_598:
        v580 = NativeSupport.raw(a1);
        // goto LABEL_607;
        // goto LABEL_593;
        v579 = NativeSupport.raw(a1);
        // label LABEL_658:
        if ((v579 instanceof NumberFormatException) != 0) {
            // goto LABEL_610;
        }
        // label LABEL_662:
        Throw(v579);
        return;
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_166;
        }
        v448 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (self == 0) {
            v422 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            // goto LABEL_460;
            // goto LABEL_601;
        }
        // label LABEL_460:
        if (bp.class == 0) {
            // goto LABEL_166;
        }
        if (self.P == 0) {
            // goto LABEL_166;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if ((v647 == 0) || (v451 = 0.0, v31 != 0)) {
            if (v31 == 0) {
                // goto LABEL_653;
            }
            v451 = (double)((int)(v31.i()));
        }
        v31.i() = v451;
        if (((int)(NativeSupport.raw(56965, v646))) == 0) {
            v454 = Object.lookup();
            return;
            v456 = new Class[3];
            v456[0] = MethodHandles.Lookup.class;
            v456[1] = String.class;
            v456[2] = MethodType.class;
            v462 = MethodType.methodType();
            return;
            v650 = v454.findStatic();
            return;
            v466 = new Class[4];
            v466[0] = Object.class;
            v466[1] = Double.TYPE;
            v466[2] = Long.TYPE;
            v466[3] = Long.TYPE;
            v479 = MethodType.methodType();
            v481 = new Object[3];
            v481[0] = v454;
            v481[1] = "\u00fc";
            v481[2] = v479;
            v646 = InternalUtil.invokeMethodHandle();
            v646 = InternalUtil.spreadOf();
            v487 = NewGlobalRef(v646);
            v646 = sub_46EF4360ED20(a1, 56965, v487);
        }
        v489 = new Object[4];
        v489[0] = self.P;
        v493 = Double.valueOf();
        v489[1] = v493;
        v498 = Long.valueOf();
        v489[2] = v498;
        v499 = Long.valueOf();
        v489[3] = v499;
        v503 = InternalUtil.invokeSpread();
        v514 = List.of(self.k, self.h, self.P);
        v515 = List.of(self.k, self.h, self.P);
        v649 = 2;
        if ((List.of(self.k, self.h, self.P)) != 0) {
            v515[0] = /*value unresolved*/ null;
            v519 = Long.valueOf(List.of(self.k, self.h, self.P));
            List.of(self.k, self.h, self.P)[0] = /*value unresolved*/ null;
            v524 = Integer.valueOf(2);
            if (2 != 0) {
                2[0] = /*value unresolved*/ null;
                self.s(2);
                return;
            }
        }
        // label LABEL_653:
    }

    // native EA: 0x46ef3634c8f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void H(Object[] arg0) {
            byte v8;
            long v11;
            long v29;
            long v30;

        if (arg0 == 0) {
            // goto LABEL_27;
        }
        if (arg0.length <= 0) {
            // goto LABEL_27;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_27:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_29;
        }
        v11 = arg0[0].longValue();
        *v29.m256i_i8 = (v11 ^ ((long)bp.n)) ^ 0x699F11FAAE53;
        v29.m256i_i64[2] = new Object[2];
        if (v29.m256i_i64[2] == 0) {
            return;
        }
        *(v29.m256i_u64[2]) = *(v29.m256i_u64[1]);
        v29.m256i_i64[1] = v29.m256i_i64[3];
        v30 = 1;
        v29.m256i_i64[3] = v30;
        if (v29.m256i_i64[1] == 0) {
            // label LABEL_29:
            return;
        }
        v29.m256i_i64[3][0] = /*value unresolved*/ null;
        *(v29.m256i_u64[1]) = *v29.m256i_i8;
        v29.m256i_i64[0] = v29.m256i_i64[2];
        *(v29.m256i_u64[2]) = *(v29.m256i_u64[1]);
        v29.m256i_i64[1] = v29.m256i_i64[3];
        v29.m256i_i64[2] = Long.valueOf(v29.m256i_u64[2]);
        v29.m256i_i32[6] = 0;
        v29.m256i_i64[2] = v29.m256i_i64[3];
        v29.m256i_i64[3] = v29.m256i_i64[2];
        v29.m256i_i64[1][0] = /*value unresolved*/ null;
        self.M(v29);
        return;
        // goto LABEL_29;
    }

    // native EA: 0x46ef3634cdb0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void V(Object[] arg0) {
            byte v8;
            long v11;
            long v20;

        if (arg0 == 0) {
            // goto LABEL_27;
        }
        if (arg0.length <= 0) {
            // goto LABEL_27;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_27:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_29;
        }
        v11 = arg0[0].longValue();
        return;
        v20 = Long.valueOf((v11 ^ bp.n) ^ 0x59E0948DC5B2);
        // [invalid target] (v11 ^ bp.n) ^ 0x59E0948DC5B2[0] = /*value unresolved*/ null;
        if (0 == 0) {
            // label LABEL_29:
            return;
        }
        0[0] = /*value unresolved*/ null;
        self.J(0);
        return;
        // goto LABEL_29;
    }

    // native EA: 0x46ef3634d270  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void f(Object[] arg0) {
            byte v8;
            long v11;
            byte v24;
            int v27;
            long v29;
            long v34;
            long v36;
            long v40;
            long v46;

        if (arg0 == 0) {
            // goto LABEL_17;
        }
        if (arg0.length <= 0) {
            // goto LABEL_17;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_17:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_43;
        }
        v11 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_44;
        }
        v24 = arg0[1] instanceof lU;
        if (v24 == 0) {
            // label LABEL_44:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_43;
        }
        v27 = arg0[1].Ix();
        return;
        v29 = v27 - 1;
        v46 = 2;
        v34 = Integer.valueOf(v29);
        if ((v27 - 1) == 0) {
            // goto LABEL_43;
        }
        v27 - 1[0] = /*value unresolved*/ null;
        v36 = Integer.valueOf(0x58DB00000003);
        if (0x58DB00000003 == 0) {
            // label LABEL_43:
            // goto LABEL_44;
        }
        0x58DB00000003[0] = /*value unresolved*/ null;
        v40 = Long.valueOf((v11 ^ bp.n) ^ 0x58DBF0A711E6);
        // [invalid target] (v11 ^ bp.n) ^ 0x58DBF0A711E6[0] = /*value unresolved*/ null;
        self.a((v11 ^ bp.n) ^ 0x58DBF0A711E6);
        return;
        // goto LABEL_43;
    }

    // native EA: 0x46ef3634d9c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void j(Object[] arg0) {
            byte v8;
            long v11;
            byte v24;
            int v27;
            long v29;
            long v34;
            long v36;
            long v40;
            long v46;

        if (arg0 == 0) {
            // goto LABEL_17;
        }
        if (arg0.length <= 0) {
            // goto LABEL_17;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_17:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_43;
        }
        v11 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_44;
        }
        v24 = arg0[1] instanceof lU;
        if (v24 == 0) {
            // label LABEL_44:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_43;
        }
        v27 = arg0[1].Ix();
        return;
        v29 = v27 - 1;
        v46 = 2;
        v34 = Integer.valueOf(v29);
        if ((v27 - 1) == 0) {
            // goto LABEL_43;
        }
        v27 - 1[0] = /*value unresolved*/ null;
        v36 = Integer.valueOf(0x2C2800000004);
        if (0x2C2800000004 == 0) {
            // label LABEL_43:
            // goto LABEL_44;
        }
        0x2C2800000004[0] = /*value unresolved*/ null;
        v40 = Long.valueOf((v11 ^ bp.n) ^ 0x2C287F0186C9);
        // [invalid target] (v11 ^ bp.n) ^ 0x2C287F0186C9[0] = /*value unresolved*/ null;
        self.a((v11 ^ bp.n) ^ 0x2C287F0186C9);
        return;
        // goto LABEL_43;
    }

    // native EA: 0x46ef3634e110  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void S(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v50;
            long v53;
            long v62;
            long v64;
            long v70;
            long v74;

        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(56960, v74))) == 0) {
                v34 = Object.lookup();
                return;
                v36 = new Class[3];
                v36[0] = MethodHandles.Lookup.class;
                v36[1] = String.class;
                v36[2] = MethodType.class;
                v42 = MethodType.methodType();
                return;
                v34.findStatic();
                v50 = new Class[3];
                v53 = env;
                NativeSupport.raw(a1, v50, 0, Object.class);
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                v62 = MethodType.methodType();
                v64 = new Object[3];
                v64[0] = v34;
                v64[1] = "\u00fc";
                v64[2] = v62;
                v74 = InternalUtil.invokeMethodHandle();
                v74 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v74);
                v74 = sub_46EF4360ED20(a1, 56960, v70);
            }
            v18 = new Object[3];
            v18[0] = self.T;
            v23 = Long.valueOf();
            v18[1] = v23;
            v24 = Long.valueOf();
            v18[2] = v24;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3634ecf0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void w(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v36;
            long v37;
            long v41;
            int v44;
            int v49;
            long v55;
            long v57;
            long v64;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v92;
            long v94;
            long v101;
            long v108;
            long v109;
            long v117;
            long v118;
            long v124;
            long v132;
            long v138;
            long v139;
            long v143;
            long v144;
            long v157;
            long v158;
            long v159;
            long v160;
            long v163;
            long v165;
            long v166;
            long v168;
            long v170;
            long v171;
            long v173;
            long v176;
            long v177;
            long v183;
            long v184;
            long v188;
            byte v189;
            long v191;
            long v192;
            long v194;
            long v196;
            long v199;
            long v203;
            long v205;
            long v211;
            long v212;
            long v217;
            long v219;
            long v222;
            long v224;
            long v230;
            long v233;
            long v234;
            long v240;
            long v241;
            long v245;
            long v247;
            long v248;
            long v254;
            long v261;
            long v263;
            long v269;
            long v270;
            long v275;
            long v277;
            long v280;
            long v282;
            long v288;
            long v291;
            long v296;
            long v297;
            long v301;
            long v303;
            long v305;
            long v312;
            long v317;
            long v326;
            long v328;
            long v334;
            long v339;
            long v342;
            long v344;
            long v349;
            long v350;
            long v354;
            long v355;
            long v359;
            long v361;
            long v368;
            long v373;
            long v382;
            long v384;
            long v390;
            long v392;
            long v395;
            long v397;
            long v399;
            long v406;
            long v408;
            long v415;
            Object[] v416 = new Object[5];
            long v417;
            long v419;

        if (arg0 == 0) {
            // goto LABEL_56;
        }
        if (arg0.length <= 0) {
            // goto LABEL_56;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_56:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_400;
        }
        v11 = arg0[0].longValue();
        v15 = bp.n ^ v11;
        if (((int)(NativeSupport.raw(56964, v417))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v55.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "\u00db";
            v83[2] = v81;
            v417 = InternalUtil.invokeMethodHandle();
            v417 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v417);
            v417 = sub_46EF4360ED20(a1, 56964, v89);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v415 = v27.intValue();
        if (((int)(NativeSupport.raw(56966, v417))) == 0) {
            v92 = Object.lookup();
            return;
            v94 = new Class[3];
            v94[0] = MethodHandles.Lookup.class;
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v101 = MethodType.methodType();
            return;
            v419 = v92.findStatic();
            v108 = new Class[3];
            v109 = env;
            NativeSupport.raw(a1, v108, 0, Object.class);
            v108[1] = Long.TYPE;
            v108[2] = Long.TYPE;
            v117 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v92;
            v118[1] = "\u00fc";
            v118[2] = v117;
            v417 = InternalUtil.invokeMethodHandle();
            v417 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v417);
            v417 = sub_46EF4360ED20(a1, 56966, v124);
        }
        v31 = new Object[3];
        v31[0] = self.T;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        if ((v41 instanceof CPO) == 0) {
            // goto LABEL_401;
        }
        if ((v415 == 0) || (v41 != 0)) {
            if (v41 != 0) {
                v415 = v41.Zk();
                if (v41 != 0) {
                    v415 = v41.ZC();
                    v415 = v415;
                    v49 = -(v15 != 1);
                    if (v15 <= 0) {
                        if ((v415 != v415) || (v415 == 0)) {
                            if (v415 == v415) {
                            }
                            // goto LABEL_186;
                        }
                    } else {
                        if (v415 == 0) {
                            if (v15 == 1) {
                                // goto LABEL_187;
                            }
                            // goto LABEL_173;
                        }
                        if (v415 != 3) {
                            // label LABEL_169:
                            if (v415 != 4) {
                                return;
                            }
                            if (v15 == 1) {
                                // goto LABEL_187;
                            }
                            if (v415 < 0) {
                                return;
                            }
                            v415 = v415;
                            // label LABEL_173:
                            if (self == 0) {
                                v163 = env;
                                if (NullPointerException.class == 0) {
                                    // label LABEL_303:
                                    v165 = NativeSupport.raw(a1);
                                    // goto LABEL_222;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // label LABEL_221:
                                    v165 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_222;
                                }
                            }
                            if (bp.class == 0) {
                                // goto LABEL_221;
                            }
                            if (self.E == 0) {
                                // goto LABEL_221;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_221;
                            }
                            if (CF0.class == 0) {
                                // goto LABEL_221;
                            }
                            if (self.Y == 0) {
                                // goto LABEL_221;
                            }
                            if (self.E == 0) {
                                // goto LABEL_300;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_221;
                            }
                            if (List.class == 0) {
                                // goto LABEL_221;
                            }
                            if (self.size == 0) {
                                // goto LABEL_221;
                            }
                            if ((self.E.Y()) == 0) {
                                // goto LABEL_300;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_221;
                            }
                            v44 = self.E.Y().size();
                            // label LABEL_187:
                            if (v415 >= v44) {
                                return;
                            }
                            if (self == 0) {
                                v163 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_385;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_221;
                                }
                            }
                            if (bp.class == 0) {
                                // goto LABEL_251;
                            }
                            if (self.E == 0) {
                                // goto LABEL_251;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_221;
                            }
                            if (CF0.class == 0) {
                                // goto LABEL_251;
                            }
                            if (self.Y == 0) {
                                // goto LABEL_251;
                            }
                            if (self.E != 0) {
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_221;
                                }
                                if ((self.E.Y()) != 0) {
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_221;
                                    }
                                    if (tF.class == 0) {
                                        // goto LABEL_221;
                                    }
                                    if ((self.E.Y().get(v415) instanceof tF) == 0) {
                                        // label LABEL_301:
                                        v163 = env;
                                        // label LABEL_302:
                                        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                                        // goto LABEL_221;
                                        // goto LABEL_303;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_221;
                                    }
                                    // goto LABEL_221;
                                    if (Long.class == 0) {
                                        // goto LABEL_221;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_221;
                                    }
                                    v157 = env;
                                    if (Long.valueOf == 0) {
                                        v165 = NativeSupport.raw(a1);
                                        // label LABEL_222:
                                        v168 = env;
                                        if ((NativeSupport.raw(a1, v165, NumberFormatException.class)) == 0) {
                                            // goto LABEL_463;
                                        }
                                        // goto LABEL_388;
                                        // goto LABEL_345;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_221;
                                    }
                                    v158 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v15 ^ 0x4270AD9AE349[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_221;
                                    }
                                    v159 = self.E.Y().get(v415);
                                    v160 = self.E.Y().get(v415);
                                    if ((self.E.Y().get(v415)) != 0) {
                                        v160[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_221;
                                        }
                                        if (bp.class == 0) {
                                            // goto LABEL_221;
                                        }
                                        if (self.J == 0) {
                                            // goto LABEL_221;
                                        }
                                        self.J(self.E.Y().get(v415));
                                        return;
                                        // goto LABEL_221;
                                    }
                                    // label LABEL_300:
                                    // goto LABEL_301;
                                }
                                v163 = env;
                                // goto LABEL_302;
                                // goto LABEL_385;
                                // label LABEL_251:
                                v194 = NativeSupport.exceptionOccurred();
                                // goto LABEL_386;
                            }
                            v163 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_251;
                            // label LABEL_385:
                            v194 = NativeSupport.raw(a1);
                            // label LABEL_386:
                            v342 = env;
                            if (NumberFormatException.class != 0) {
                                if ((NativeSupport.raw(a1, v194, NumberFormatException.class)) != 0) {
                                    // label LABEL_388:
                                    if (((int)(NativeSupport.raw(57001, v417))) == 0) {
                                        v359 = Object.lookup();
                                        return;
                                        v361 = new Class[3];
                                        v361[0] = MethodHandles.Lookup.class;
                                        v361[1] = String.class;
                                        v361[2] = MethodType.class;
                                        v368 = MethodType.methodType();
                                        return;
                                        v359.findStatic();
                                        return;
                                        v373 = new Class[3];
                                        v373[0] = Object.class;
                                        v373[1] = Long.TYPE;
                                        v373[2] = Long.TYPE;
                                        v382 = MethodType.methodType();
                                        v384 = new Object[3];
                                        v384[0] = v359;
                                        v384[1] = "\u00db";
                                        v384[2] = v382;
                                        v417 = InternalUtil.invokeMethodHandle();
                                        v417 = InternalUtil.spreadOf();
                                        v390 = NewGlobalRef(v417);
                                        v417 = sub_46EF4360ED20(a1, 57001, v390);
                                    }
                                    v344 = new Object[3];
                                    v344[0] = v194;
                                    v349 = Long.valueOf();
                                    v344[1] = v349;
                                    v350 = Long.valueOf();
                                    v344[2] = v350;
                                    v354 = InternalUtil.invokeSpread();
                                    if (v354 != 0) {
                                        v355 = env;
                                        // label LABEL_434:
                                        NativeSupport.raw(a1);
                                        return;
                                    }
                                    // goto LABEL_400;
                                    return;
                                }
                            } else {
                                NativeSupport.raw(a1);
                            }
                            v355 = env;
                            // goto LABEL_434;
                        }
                    }
                    if (v415 < 0) {
                        // label LABEL_168:
                        if (v15 > 0) {
                            // goto LABEL_169;
                        }
                        // label LABEL_186:
                        // goto LABEL_187;
                    }
                    v415 = v415;
                    if (v15 > 0x551A3FFF6F1B02A5) {
                        // goto LABEL_169;
                    }
                    if (self == 0) {
                        v170 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_376;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // label LABEL_227:
                            v171 = NativeSupport.exceptionOccurred();
                            // goto LABEL_228;
                        }
                    }
                    if (bp.class == 0) {
                        // goto LABEL_227;
                    }
                    if (self.E == 0) {
                        // goto LABEL_227;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (CF0.class == 0) {
                        // goto LABEL_227;
                    }
                    if (self.X == 0) {
                        // goto LABEL_227;
                    }
                    if (self.E != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_227;
                        }
                        if (List.class == 0) {
                            // goto LABEL_227;
                        }
                        if (self.size == 0) {
                            // goto LABEL_227;
                        }
                        if ((self.E.X()) != 0) {
                            if (((int)v415) < ((int)(self.E.X().size()))) {
                                if (self == 0) {
                                    v132 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_456;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // label LABEL_383:
                                        v339 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_457;
                                    }
                                }
                                if (bp.class == 0) {
                                    // goto LABEL_383;
                                }
                                if (self.E == 0) {
                                    // goto LABEL_383;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_383;
                                }
                                if (CF0.class == 0) {
                                    // goto LABEL_383;
                                }
                                if (self.X == 0) {
                                    // goto LABEL_383;
                                }
                                if (self.E != 0) {
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_383;
                                    }
                                    if (List.class == 0) {
                                        // goto LABEL_383;
                                    }
                                    if (self.get == 0) {
                                        // goto LABEL_383;
                                    }
                                    if ((self.E.X()) != 0) {
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_383;
                                        }
                                        if (PP.class == 0) {
                                            // goto LABEL_383;
                                        }
                                        if ((self.E.X().get(v415) instanceof PP) == 0) {
                                            // goto LABEL_381;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_383;
                                        }
                                        // goto LABEL_383;
                                        v138 = self.E.X().get(v415);
                                        v139 = self.E.X().get(v415);
                                        if ((self.E.X().get(v415)) != 0) {
                                            v139[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_383;
                                            }
                                            if (Long.class == 0) {
                                                // goto LABEL_383;
                                            }
                                            if (Long.class == 0) {
                                                // goto LABEL_383;
                                            }
                                            v143 = env;
                                            if (Long.valueOf == 0) {
                                                v339 = NativeSupport.raw(a1);
                                                // goto LABEL_457;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_383;
                                            }
                                            v144 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                                            self.E.X().get(v415)[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_383;
                                            }
                                            if (bp.class == 0) {
                                                // goto LABEL_383;
                                            }
                                            if (self.M == 0) {
                                                // goto LABEL_383;
                                            }
                                            self.M(self.E.X().get(v415));
                                            return;
                                            // goto LABEL_383;
                                        }
                                    }
                                }
                                // label LABEL_381:
                                v132 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_383;
                                // label LABEL_456:
                                v339 = NativeSupport.raw(a1);
                                // label LABEL_457:
                                v173 = env;
                                if ((NativeSupport.raw(a1, v339, NumberFormatException.class)) == 0) {
                                    if ((v339 instanceof NumberFormatException) == 0) {
                                        // goto LABEL_463;
                                    }
                                    // goto LABEL_332;
                                }
                                // label LABEL_281:
                                // goto LABEL_282;
                                // label LABEL_461:
                                NativeSupport.raw(a1);
                                // goto LABEL_462;
                            }
                            // goto LABEL_168;
                            // goto LABEL_227;
                        }
                    }
                    v170 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_227;
                    // label LABEL_376:
                    v171 = NativeSupport.raw(a1);
                    // label LABEL_228:
                    v173 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_461;
                    }
                    if ((NativeSupport.raw(a1, v171, NumberFormatException.class)) == 0) {
                        v189 = v171 instanceof NumberFormatException;
                        // label LABEL_280:
                        if (v189 == 0) {
                            // goto LABEL_463;
                        }
                        // goto LABEL_281;
                    }
                    if (((int)(NativeSupport.raw(56982, v417))) != 0) {
                        // label LABEL_231:
                        v176 = env;
                        v177 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v177[0] = v171;
                        v183 = Long.valueOf();
                        v177[1] = v183;
                        v184 = Long.valueOf();
                        v177[2] = v184;
                        v188 = InternalUtil.invokeSpread();
                        if (v188 != 0) {
                            Throw();
                        } else {
                            v392 = env;
                            if (NullPointerException.class == 0) {
                                v192 = NativeSupport.raw(a1);
                                // goto LABEL_278;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_248;
                        // goto LABEL_277;
                    }
                    // label LABEL_248:
                    v192 = NativeSupport.exceptionOccurred();
                    // label LABEL_278:
                    v168 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_345;
                    }
                    v189 = NativeSupport.raw(a1, v192, NumberFormatException.class);
                    // goto LABEL_280;
                    v176 = env;
                    if (Class.class == 0) {
                        // goto LABEL_277;
                    }
                    v196 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v176 = env;
                    // label LABEL_277:
                    v192 = NativeSupport.raw(a1);
                    // goto LABEL_278;
                    NativeSupport.raw(a1, v196, 2, v199);
                    if (methodType == 0) {
                        // goto LABEL_248;
                    }
                    v203 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_248;
                    }
                    // goto LABEL_248;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_248;
                    }
                    v205 = env;
                    if (self.findStatic == 0) {
                        v192 = NativeSupport.raw(a1);
                        // goto LABEL_278;
                    }
                    v406 = NativeSupport.raw(a1, "d");
                    v191.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_248;
                    }
                    if (NumberFormatException.class == 0) {
                        // label LABEL_447:
                        v166 = NativeSupport.exceptionOccurred();
                        // label LABEL_462:
                        // goto LABEL_463;
                    }
                    v211 = env;
                    v212 = NativeSupport.raw(a1, 3, Class.class, 0, v406, v203);
                    v211 = env;
                    NativeSupport.raw(a1, v212, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_276;
                    }
                    v217 = env;
                    if (Long.TYPE == 0) {
                        v230 = NativeSupport.raw(a1);
                        // goto LABEL_441;
                    }
                    v219 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v212[1] = v219;
                    v212[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_276;
                    }
                    v222 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_276;
                    }
                    v211 = env;
                    v224 = NativeSupport.raw(a1, 3, Object.class, 0, v212);
                    v224[0] = v191;
                    v224[1] = "\u00db";
                    v224[2] = v222;
                    v417 = InternalUtil.invokeMethodHandle();
                    v417 = InternalUtil.spreadOf();
                    v395 = NewGlobalRef(v417);
                    v417 = sub_46EF4360ED20(a1, 56982, v395);
                    // goto LABEL_231;
                    // label LABEL_276:
                    v230 = NativeSupport.exceptionOccurred();
                    // label LABEL_441:
                    if ((v230 instanceof NumberFormatException) == 0) {
                        // goto LABEL_452;
                    }
                    // label LABEL_282:
                    if (((int)(NativeSupport.raw(56988, v417))) != 0) {
                        // goto LABEL_283;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_299;
                    }
                    if (lookup == 0) {
                        // goto LABEL_299;
                    }
                    v247 = Object.lookup();
                    // goto LABEL_299;
                    v233 = env;
                    if (Class.class == 0) {
                        // goto LABEL_329;
                    }
                    v254 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v233 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_329;
                    }
                    NativeSupport.raw(a1, v254, 0, MethodHandles.Lookup.class);
                    v233 = env;
                    if (String.class == 0) {
                        // goto LABEL_329;
                    }
                    NativeSupport.raw(a1, v254, 1, String.class);
                    v233 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_329;
                    }
                    NativeSupport.raw(a1, v254, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_299;
                    }
                    v261 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    // goto LABEL_299;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_299;
                    }
                    v263 = env;
                    if (self.findStatic == 0) {
                        v248 = NativeSupport.raw(a1);
                        // goto LABEL_330;
                    }
                    v408 = NativeSupport.raw(a1, "d");
                    v247.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    v269 = env;
                    v270 = NativeSupport.raw(a1, 3, Class.class, 0, v408, v261);
                    v269 = env;
                    NativeSupport.raw(a1, v270, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_328;
                    }
                    v275 = env;
                    if (Long.TYPE == 0) {
                        v288 = NativeSupport.raw(a1);
                        // goto LABEL_450;
                    }
                    v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v270[1] = v277;
                    v270[2] = Long.TYPE;
                    // label LABEL_328:
                    // goto LABEL_450;
                    v269 = env;
                    v282 = NativeSupport.raw(a1, 3, Object.class, 0, v270);
                    v282[0] = v247;
                    v282[1] = "\u00db";
                    v282[2] = v280;
                    v417 = InternalUtil.invokeMethodHandle();
                    v417 = InternalUtil.spreadOf();
                    v399 = NewGlobalRef(v417);
                    v417 = sub_46EF4360ED20(a1, 56988, v399);
                    // label LABEL_283:
                    v233 = env;
                    v234 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v234[0] = v230;
                    if (Long.class == 0) {
                        // goto LABEL_299;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_299;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_299;
                    }
                    v240 = Long.valueOf();
                    v234[1] = v240;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    v241 = Long.valueOf();
                    v234[2] = v241;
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
                    v245 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    if (v245 != 0) {
                        Throw();
                        // label LABEL_299:
                        v248 = NativeSupport.exceptionOccurred();
                        // goto LABEL_330;
                    }
                    v397 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_299;
                    v248 = NativeSupport.raw(a1);
                    // label LABEL_330:
                    v168 = env;
                    if ((NativeSupport.raw(a1, v248, NumberFormatException.class)) != 0) {
                        // label LABEL_332:
                        // label LABEL_333:
                        if (((int)(NativeSupport.raw(56992, v417))) == 0) {
                            v303 = Object.lookup();
                            return;
                            v305 = new Class[3];
                            v305[0] = MethodHandles.Lookup.class;
                            v305[1] = String.class;
                            v305[2] = MethodType.class;
                            v312 = MethodType.methodType();
                            return;
                            v303.findStatic();
                            return;
                            v317 = new Class[3];
                            v317[0] = Object.class;
                            v317[1] = Long.TYPE;
                            v317[2] = Long.TYPE;
                            v326 = MethodType.methodType();
                            v328 = new Object[3];
                            v328[0] = v303;
                            v328[1] = "\u00db";
                            v328[2] = v326;
                            v417 = InternalUtil.invokeMethodHandle();
                            v417 = InternalUtil.spreadOf();
                            v334 = NewGlobalRef(v417);
                            v417 = sub_46EF4360ED20(a1, 56992, v334);
                        }
                        v291 = new Object[3];
                        v291[0] = v248;
                        v296 = Long.valueOf();
                        v291[1] = v296;
                        v297 = Long.valueOf();
                        v291[2] = v297;
                        v301 = InternalUtil.invokeSpread();
                        if (v301 != 0) {
                            Throw();
        }
                        return;
                    }
                    // label LABEL_463:
                    Throw(v248);
                    return;
                    // label LABEL_345:
                    NativeSupport.raw(a1);
                    // goto LABEL_463;
                    // label LABEL_329:
                    v248 = NativeSupport.raw(a1);
                    // goto LABEL_330;
                    // goto LABEL_328;
                    v288 = NativeSupport.raw(a1);
                    // label LABEL_450:
                    if ((v288 instanceof NumberFormatException) != 0) {
                        // goto LABEL_333;
                    }
                    // label LABEL_452:
                    Throw(v288);
                    return;
                    // goto LABEL_447;
                    v230 = NativeSupport.raw(a1);
                    // goto LABEL_441;
                }
            }
            // label LABEL_400:
            // label LABEL_401:
        }
    }

    // native EA: 0x46ef36353b50  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Z(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v36;
            long v37;
            long v41;
            int v44;
            long v53;
            long v55;
            long v62;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v90;
            long v92;
            long v99;
            long v106;
            long v107;
            long v115;
            long v116;
            long v122;
            int v127;
            long v132;
            int v136;
            long v147;
            long v150;
            long v152;
            long v154;
            long v155;
            long v156;
            long v158;
            long v161;
            long v162;
            long v168;
            long v169;
            long v173;
            byte v174;
            long v176;
            long v178;
            long v179;
            long v181;
            long v183;
            long v185;
            long v190;
            long v191;
            long v195;
            long v198;
            long v200;
            long v207;
            long v212;
            long v221;
            long v223;
            long v229;
            long v231;
            long v234;
            long v238;
            long v240;
            long v246;
            long v247;
            long v252;
            long v254;
            long v257;
            long v259;
            long v265;
            long v268;
            long v269;
            long v275;
            long v276;
            long v280;
            long v282;
            long v284;
            long v287;
            long v291;
            long v293;
            long v299;
            long v300;
            long v305;
            long v307;
            long v310;
            long v312;
            long v318;
            long v319;
            long v322;
            long v324;
            long v327;
            long v329;
            long v333;
            long v338;
            long v339;
            long v343;
            long v345;
            long v347;
            long v354;
            long v359;
            long v368;
            long v370;
            long v376;
            long v378;
            long v385;
            long v387;
            long v393;
            long v395;
            long v396;

        if (arg0 == 0) {
            // goto LABEL_56;
        }
        if (arg0.length <= 0) {
            // goto LABEL_56;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_56:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_250;
        }
        v11 = arg0[0].longValue();
        v15 = bp.n ^ v11;
        if (((int)(NativeSupport.raw(56984, v395))) == 0) {
            v53 = Object.lookup();
            return;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v53.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "\u00db";
            v81[2] = v79;
            v395 = InternalUtil.invokeMethodHandle();
            v395 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v395);
            v395 = sub_46EF4360ED20(a1, 56984, v87);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v393 = v27.intValue();
        if (((int)(NativeSupport.raw(56985, v395))) == 0) {
            v90 = Object.lookup();
            return;
            v92 = new Class[3];
            v92[0] = MethodHandles.Lookup.class;
            v92[1] = String.class;
            v92[2] = MethodType.class;
            v99 = MethodType.methodType();
            return;
            v396 = v90.findStatic();
            v106 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v106, 0, Object.class);
            v106[1] = Long.TYPE;
            v106[2] = Long.TYPE;
            v115 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v90;
            v116[1] = "\u00fc";
            v116[2] = v115;
            v395 = InternalUtil.invokeMethodHandle();
            v395 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v395);
            v395 = sub_46EF4360ED20(a1, 56985, v122);
        }
        v31 = new Object[3];
        v31[0] = self.T;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        if ((v41 instanceof CPO) == 0) {
            // goto LABEL_251;
        }
        if ((v393 != 0) && (v41 == 0)) {
            return;
        }
        if (v41 != 0) {
            v393 = v41.Zk();
            if (v41 != 0) {
                v393 = v41.ZC();
                v393 = v393;
                if (v15 <= 0) {
                    if (v393 != v393) {
                        // goto LABEL_150;
                    }
                    v393 = v393;
                    if (v393 == 0) {
                        // goto LABEL_152;
                    }
                } else {
                    if (v393 == 0) {
                        // label LABEL_151:
                        // goto LABEL_152;
                    }
                    if (v393 != 3) {
                        // label LABEL_150:
                        v393 = v393;
                        // goto LABEL_151;
                    }
                }
                if (v393 < 0) {
                    // goto LABEL_150;
                }
                v393 = v393;
                if (v15 >= 0) {
                    v127 = -(v15 != 0);
                }
                if (v127 >= 0) {
                    // label LABEL_152:
                    if (v15 >= 0xD0FE22BA6F06D665) {
                        if (v393 != 0) {
                            if (v393 != 4) {
                                // goto LABEL_189;
                            }
                            v393 = v393;
                        }
                    }
                    if (v15 <= 0) {
                        v136 = -(v15 != 0);
                    }
                    if (v15 >= 0) {
                        if (v393 != 0) {
                            if (v393 < 0) {
                                // goto LABEL_189;
                            }
                            v393 = v393;
                        }
                        if (self == 0) {
                            v150 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_282;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_235;
                            }
                        }
                        if (bp.class == 0) {
                            // goto LABEL_235;
                        }
                        if (self.E == 0) {
                            // goto LABEL_235;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_235;
                        }
                        if (CF0.class == 0) {
                            // goto LABEL_235;
                        }
                        if (self.Y == 0) {
                            // goto LABEL_235;
                        }
                        if (self.E == 0) {
                            // goto LABEL_233;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_235;
                        }
                        if (List.class == 0) {
                            // goto LABEL_235;
                        }
                        if (self.size == 0) {
                            // goto LABEL_235;
                        }
                        if ((self.E.Y()) == 0) {
                            // goto LABEL_233;
                        }
                        if (NativeSupport.hasException()) {
                            // label LABEL_235:
                            v181 = NativeSupport.exceptionOccurred();
                            // goto LABEL_236;
                        }
                        v44 = self.E.Y().size();
                    }
                    if (v393 < v44) {
                        if (self == 0) {
                            v152 = env;
                            if (NullPointerException.class == 0) {
                                v156 = NativeSupport.raw(a1);
                                v176 = env;
                                if (NumberFormatException.class != 0) {
                                    if ((NativeSupport.raw(a1, v156, NumberFormatException.class)) != 0) {
                                        // goto LABEL_238;
                                    }
                                } else {
                                    NativeSupport.raw(a1);
                                }
                                // goto LABEL_284;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_235;
                            }
                        }
                        if (bp.class == 0) {
                            // goto LABEL_235;
                        }
                        if (self.E == 0) {
                            // goto LABEL_235;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_235;
                        }
                        if (CF0.class == 0) {
                            // goto LABEL_235;
                        }
                        if (self.Y == 0) {
                            // goto LABEL_235;
                        }
                        if (self.E != 0) {
                            v393 = self.E.Y();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_235;
                            }
                            if (List.class == 0) {
                                // goto LABEL_235;
                            }
                            if (self.remove == 0) {
                                // goto LABEL_235;
                            }
                            if (v393 != 0) {
                                v393 = v393.remove(v393);
                                // goto LABEL_189;
                                // goto LABEL_235;
                            }
                        }
                        // label LABEL_233:
                        v150 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_235;
                        // label LABEL_282:
                        v181 = NativeSupport.raw(a1);
                        // label LABEL_236:
                        v183 = env;
                        if ((NativeSupport.raw(a1, v181, NumberFormatException.class)) != 0) {
                            // label LABEL_238:
                            if (((int)(NativeSupport.raw(57010, v395))) == 0) {
                                v198 = Object.lookup();
                                return;
                                v200 = new Class[3];
                                v200[0] = MethodHandles.Lookup.class;
                                v200[1] = String.class;
                                v200[2] = MethodType.class;
                                v207 = MethodType.methodType();
                                return;
                                v198.findStatic();
                                return;
                                v212 = new Class[3];
                                v212[0] = Object.class;
                                v212[1] = Long.TYPE;
                                v212[2] = Long.TYPE;
                                v221 = MethodType.methodType();
                                v223 = new Object[3];
                                v223[0] = v198;
                                v223[1] = "\u00db";
                                v223[2] = v221;
                                v395 = InternalUtil.invokeMethodHandle();
                                v395 = InternalUtil.spreadOf();
                                v229 = NewGlobalRef(v395);
                                v395 = sub_46EF4360ED20(a1, 57010, v229);
                            }
                            v185 = new Object[3];
                            v185[0] = v181;
                            v190 = Long.valueOf();
                            v185[1] = v190;
                            v191 = Long.valueOf();
                            v185[2] = v191;
                            v195 = InternalUtil.invokeSpread();
                            if (v195 != 0) {
                                // goto LABEL_249;
                            }
                            // goto LABEL_250;
                        }
                        // label LABEL_284:
                        Throw(v181);
                        return;
                        // label LABEL_380:
                        NativeSupport.raw(a1);
                        // goto LABEL_284;
                    }
                    // label LABEL_189:
                    // goto LABEL_190;
                }
                if (self == 0) {
                    v154 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_360;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // label LABEL_208:
                        v155 = NativeSupport.exceptionOccurred();
                        // goto LABEL_209;
                    }
                }
                if (bp.class == 0) {
                    // goto LABEL_208;
                }
                if (self.E == 0) {
                    // goto LABEL_208;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_208;
                }
                if (CF0.class == 0) {
                    // goto LABEL_208;
                }
                if (self.X == 0) {
                    // goto LABEL_208;
                }
                if (self.E != 0) {
                    if (NativeSupport.hasException()) {
                        // goto LABEL_208;
                    }
                    if (List.class == 0) {
                        // goto LABEL_208;
                    }
                    if (self.size == 0) {
                        // goto LABEL_208;
                    }
                    if ((self.E.X()) != 0) {
                        if (((int)self) >= ((int)(self.E.X().size()))) {
                            // goto LABEL_150;
                        }
                        if (v15 < 0) {
                            // label LABEL_190:
                            v147 = Long.valueOf(v15 ^ 0x9133BB67805);
        // [invalid target] v15 ^ 0x9133BB67805[0] = /*value unresolved*/ null;
                            self.p(v15 ^ 0x9133BB67805);
                            return;
                            // goto LABEL_426;
                            return;
                        }
                        if (self == 0) {
                            v132 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_430;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // label LABEL_366:
                                v322 = NativeSupport.exceptionOccurred();
                                // goto LABEL_431;
                            }
                        }
                        if (bp.class == 0) {
                            // goto LABEL_366;
                        }
                        if (self.E == 0) {
                            // goto LABEL_366;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_366;
                        }
                        if (CF0.class == 0) {
                            // goto LABEL_366;
                        }
                        if (self.X == 0) {
                            // goto LABEL_366;
                        }
                        if (self.E != 0) {
                            v393 = self.E.X();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_366;
                            }
                            if (List.class == 0) {
                                // goto LABEL_366;
                            }
                            if (self.remove == 0) {
                                // goto LABEL_366;
                            }
                            if (v393 != 0) {
                                v393 = v393.remove(v393);
                                // goto LABEL_189;
                                // goto LABEL_366;
                            }
                        }
                        v132 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_366;
                        // label LABEL_430:
                        v322 = NativeSupport.raw(a1);
                        // label LABEL_431:
                        v158 = env;
                        if ((NativeSupport.raw(a1, v322, NumberFormatException.class)) == 0) {
                            if ((v322 instanceof NumberFormatException) == 0) {
                                // goto LABEL_284;
                            }
                            // label LABEL_379:
                            // label LABEL_386:
                            if (((int)(NativeSupport.raw(57005, v395))) == 0) {
                                v345 = Object.lookup();
                                return;
                                v347 = new Class[3];
                                v347[0] = MethodHandles.Lookup.class;
                                v347[1] = String.class;
                                v347[2] = MethodType.class;
                                v354 = MethodType.methodType();
                                return;
                                v345.findStatic();
                                return;
                                v359 = new Class[3];
                                v359[0] = Object.class;
                                v359[1] = Long.TYPE;
                                v359[2] = Long.TYPE;
                                v368 = MethodType.methodType();
                                v370 = new Object[3];
                                v370[0] = v345;
                                v370[1] = "\u00db";
                                v370[2] = v368;
                                v395 = InternalUtil.invokeMethodHandle();
                                v395 = InternalUtil.spreadOf();
                                v376 = NewGlobalRef(v395);
                                v395 = sub_46EF4360ED20(a1, 57005, v376);
                            }
                            v333 = new Object[3];
                            v333[0] = v322;
                            v338 = Long.valueOf();
                            v333[1] = v338;
                            v339 = Long.valueOf();
                            v333[2] = v339;
                            v343 = InternalUtil.invokeSpread();
                            if (v343 == 0) {
                                // label LABEL_426:
                                return;
                            }
                            // label LABEL_249:
                            Throw();
                            return;
                        }
                        // goto LABEL_314;
                        // label LABEL_435:
                        NativeSupport.raw(a1);
                        // goto LABEL_436;
                        // goto LABEL_208;
                    }
                }
                v154 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_208;
                // label LABEL_360:
                v155 = NativeSupport.raw(a1);
                // label LABEL_209:
                v158 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_435;
                }
                if ((NativeSupport.raw(a1, v155, NumberFormatException.class)) == 0) {
                    v174 = v155 instanceof NumberFormatException;
                    // label LABEL_313:
                    if (v174 == 0) {
                        // goto LABEL_284;
                    }
                    // label LABEL_314:
                    // goto LABEL_315;
                }
                if (((int)(NativeSupport.raw(57000, v395))) != 0) {
                    // label LABEL_212:
                    v161 = env;
                    v162 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v162[0] = v155;
                    v168 = Long.valueOf();
                    v162[1] = v168;
                    v169 = Long.valueOf();
                    v162[2] = v169;
                    v173 = InternalUtil.invokeSpread();
                    if (v173 != 0) {
                        Throw();
                    } else {
                        v324 = env;
                        if (NullPointerException.class == 0) {
                            v179 = NativeSupport.raw(a1);
                            // goto LABEL_311;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_232;
                    // goto LABEL_310;
                }
                // label LABEL_232:
                v179 = NativeSupport.exceptionOccurred();
                // label LABEL_311:
                v183 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_380;
                }
                v174 = NativeSupport.raw(a1, v179, NumberFormatException.class);
                // goto LABEL_313;
                v161 = env;
                if (Class.class == 0) {
                    // goto LABEL_310;
                }
                v231 = NativeSupport.raw(a1, 3, Class.class, 0);
                v161 = env;
                // label LABEL_310:
                v179 = NativeSupport.raw(a1);
                // goto LABEL_311;
                NativeSupport.raw(a1, v231, 2, v234);
                if (methodType == 0) {
                    // goto LABEL_232;
                }
                v238 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                // goto LABEL_232;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_232;
                }
                v240 = env;
                if (self.findStatic == 0) {
                    v179 = NativeSupport.raw(a1);
                    // goto LABEL_311;
                }
                v385 = NativeSupport.raw(a1, "d");
                v396 = v178.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_232;
                }
                if (NumberFormatException.class == 0) {
                    // label LABEL_363:
                    v156 = NativeSupport.exceptionOccurred();
                    // label LABEL_436:
                    // goto LABEL_284;
                }
                v246 = env;
                v247 = NativeSupport.raw(a1, 3, Class.class, 0, v385, v238);
                v246 = env;
                NativeSupport.raw(a1, v247, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_309;
                }
                v252 = env;
                if (Long.TYPE == 0) {
                    v265 = NativeSupport.raw(a1);
                    // goto LABEL_371;
                }
                v254 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v247[1] = v254;
                v247[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_309;
                }
                v257 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_309;
                }
                v246 = env;
                v259 = NativeSupport.raw(a1, 3, Object.class, 0, v247);
                v259[0] = v178;
                v259[1] = "\u00db";
                v259[2] = v257;
                v395 = InternalUtil.invokeMethodHandle();
                v395 = InternalUtil.spreadOf();
                v327 = NewGlobalRef(v395);
                v395 = sub_46EF4360ED20(a1, 57000, v327);
                // goto LABEL_212;
                // label LABEL_309:
                v265 = NativeSupport.exceptionOccurred();
                // label LABEL_371:
                if ((v265 instanceof NumberFormatException) == 0) {
                    // goto LABEL_428;
                }
                // label LABEL_315:
                if (((int)(NativeSupport.raw(57003, v395))) != 0) {
                    // goto LABEL_316;
                }
                // label LABEL_376:
                v319 = NativeSupport.exceptionOccurred();
                // goto LABEL_377;
                v268 = env;
                if (Class.class == 0) {
                    // goto LABEL_357;
                }
                v284 = NativeSupport.raw(a1, 3, Class.class, 0);
                v268 = env;
                // label LABEL_357:
                v319 = NativeSupport.raw(a1);
                // label LABEL_377:
                v183 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_380;
                }
                if ((NativeSupport.raw(a1, v319, NumberFormatException.class)) == 0) {
                    // goto LABEL_284;
                }
                // goto LABEL_379;
                NativeSupport.raw(a1, v284, 2, v287);
                if (methodType == 0) {
                    // goto LABEL_376;
                }
                v291 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                // goto LABEL_376;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_376;
                }
                v293 = env;
                if (self.findStatic == 0) {
                    v319 = NativeSupport.raw(a1);
                    // goto LABEL_377;
                }
                v387 = NativeSupport.raw(a1, "d");
                v396 = v282.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_376;
                }
                v299 = env;
                v300 = NativeSupport.raw(a1, 3, Class.class, 0, v387, v291);
                v299 = env;
                NativeSupport.raw(a1, v300, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_356;
                }
                v305 = env;
                if (Long.TYPE == 0) {
                    v318 = NativeSupport.raw(a1);
                    // label LABEL_384:
                    if ((v318 instanceof NumberFormatException) != 0) {
                        // goto LABEL_386;
                    }
                    // label LABEL_428:
                    Throw(v318);
                    return;
                }
                v307 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v300[1] = v307;
                v300[2] = Long.TYPE;
                // label LABEL_356:
                // goto LABEL_384;
                v299 = env;
                v312 = NativeSupport.raw(a1, 3, Object.class, 0, v300);
                v312[0] = v282;
                v312[1] = "\u00db";
                v312[2] = v310;
                v395 = InternalUtil.invokeMethodHandle();
                v395 = InternalUtil.spreadOf();
                v378 = NewGlobalRef(v395);
                v395 = sub_46EF4360ED20(a1, 57003, v378);
                // label LABEL_316:
                v268 = env;
                v269 = NativeSupport.raw(a1, 3, Object.class, 0);
                v269[0] = v318;
                v275 = Long.valueOf();
                v269[1] = v275;
                v276 = Long.valueOf();
                v269[2] = v276;
                v280 = InternalUtil.invokeSpread();
                if (v280 != 0) {
                    Throw();
                } else {
                    v329 = env;
                    if (NullPointerException.class == 0) {
                        v319 = NativeSupport.raw(a1);
                        // goto LABEL_377;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_376;
                // goto LABEL_357;
                // goto LABEL_356;
                v318 = NativeSupport.raw(a1);
                // goto LABEL_384;
                // goto LABEL_363;
                v265 = NativeSupport.raw(a1);
                // goto LABEL_371;
            }
        }
        // label LABEL_250:
        // label LABEL_251:
    }

    // native EA: 0x46ef363584e0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void B(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v46;
            long v54;
            long v65;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 0) {
            // goto LABEL_31;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_31:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(56983, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Integer.TYPE;
                v65 = GetStaticObjectField(Long.class);
                v54[2] = v65;
                v54[3] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v38;
                v70[1] = "\u00fc";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.u;
            v22 = Integer.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef363591e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void T(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v34;
            long v41;
            long v47;
            long v49;
            long v56;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v84;
            long v85;
            long v91;
            long v92;
            long v96;
            long v98;
            long v99;
            long v101;
            byte v103;
            long v105;
            long v106;
            long v110;
            long v113;
            long v114;
            long v120;
            long v121;
            long v125;
            long v127;
            long v128;
            long v130;
            long v132;
            long v133;
            long v139;
            long v143;
            long v148;
            long v150;
            long v151;
            long v155;
            long v159;
            long v161;
            long v167;
            long v169;
            long v172;
            long v176;
            long v178;
            long v184;
            long v185;
            long v190;
            long v192;
            long v195;
            long v196;
            long v198;
            long v200;
            long v205;
            long v206;
            long v210;
            long v213;
            long v215;
            long v222;
            long v227;
            long v236;
            long v238;
            long v244;
            long v248;
            long v249;
            long v253;
            long v259;
            long v260;
            long v265;
            long v266;
            long v268;
            long v271;
            long v276;
            long v277;
            long v281;
            long v283;
            long v285;
            long v292;
            long v297;
            long v306;
            long v308;
            long v314;
            long v316;
            long v318;
            long v320;
            long v327;
            long v329;
            long v332;
            long v336;
            long v341;
            long v347;
            long v350;
            long v352;
            long v358;
            long v363;
            long v368;
            long v373;
            long v375;
            long v381;
            long v387;
            long v394;
            long v396;
            long v397;
            long v399;

        if (arg0 == 0) {
            // goto LABEL_51;
        }
        if (arg0.length <= 0) {
            // goto LABEL_51;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_51:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_202;
        }
        v11 = arg0[0].longValue();
        v15 = bp.n ^ v11;
        if (((int)(NativeSupport.raw(56989, v396))) == 0) {
            v47 = Object.lookup();
            return;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            v47.findStatic();
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v47;
            v75[1] = "\u00db";
            v75[2] = v73;
            v396 = InternalUtil.invokeMethodHandle();
            v396 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v396);
            v396 = sub_46EF4360ED20(a1, 56989, v81);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v394 = v27.intValue();
        if (v394 == 0) {
            if (self == 0) {
                v105 = env;
                if (NullPointerException.class == 0) {
                    v99 = NativeSupport.raw(a1);
                    v110 = env;
                    if (NumberFormatException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_134;
                    }
                    if ((NativeSupport.raw(a1, v99, NumberFormatException.class)) == 0) {
                        if ((v99 instanceof NumberFormatException) == 0) {
                            // goto LABEL_134;
                        }
                        // goto LABEL_189;
                    }
                    // goto LABEL_115;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
            }
            if (bp.class == 0) {
                // goto LABEL_100;
            }
            if (self.u == 0) {
                // goto LABEL_100;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            if (((int)(NativeSupport.raw(56991, v396))) != 0) {
                // label LABEL_85:
                v84 = env;
                if (Object.class == 0) {
                    v98 = NativeSupport.raw(a1);
                    // label LABEL_101:
                    v101 = env;
                    if ((NativeSupport.raw(a1, v98, NumberFormatException.class)) == 0) {
                        v103 = v98 instanceof NumberFormatException;
                        // label LABEL_188:
                        if (v103 == 0) {
                            // goto LABEL_134;
                        }
                        // label LABEL_189:
                        // goto LABEL_190;
                    }
                    // goto LABEL_115;
                    // goto LABEL_111;
                }
                v85 = NativeSupport.raw(a1, 3, Object.class, 0);
                v85[0] = v98;
                v91 = Long.valueOf();
                v85[1] = v91;
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
                v92 = Long.valueOf();
                v85[2] = v92;
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
                v96 = InternalUtil.invokeSpread();
                v394 = v96.intValue();
                switch ((int)v394) {
                    case 1:
                        // goto LABEL_25;
                    case 2:
                        v363 = Long.valueOf(v15 ^ 0x686E9224F1C9);
        // [invalid target] v15 ^ 0x686E9224F1C9[0] = /*value unresolved*/ null;
                        // goto LABEL_33;
                        break;
                    case 3:
                        v368 = Long.valueOf(v15 ^ 0xA407C8966BB);
        // [invalid target] v15 ^ 0xA407C8966BB[0] = /*value unresolved*/ null;
                        // goto LABEL_33;
                        break;
                    case 4:
                        v373 = Long.valueOf(v15 ^ 0x7FAAE116E880);
        // [invalid target] v15 ^ 0x7FAAE116E880[0] = /*value unresolved*/ null;
                        // goto LABEL_33;
                        break;
                    default:
                        // goto LABEL_36;
                }
                return;
                // goto LABEL_106;
                // goto LABEL_100;
                // label LABEL_106:
                v106 = NativeSupport.exceptionOccurred();
                // goto LABEL_107;
                // label LABEL_100:
                v98 = NativeSupport.exceptionOccurred();
                // goto LABEL_101;
            }
            if (Object.class == 0) {
                // goto LABEL_106;
            }
            if (lookup == 0) {
                // goto LABEL_106;
            }
            v130 = Object.lookup();
            // goto LABEL_106;
            v132 = env;
            if (Class.class == 0) {
                // goto LABEL_236;
            }
            v133 = NativeSupport.raw(a1, 3, Class.class, 0);
            v132 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
            v132 = env;
            if (String.class == 0) {
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, v133, 1, String.class);
            v132 = env;
            if (MethodType.class == 0) {
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, v133, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_106;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
            if (bp.class == 0) {
                // goto LABEL_106;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_106;
            }
            v143 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "d");
                v130.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
                if (Integer.class == 0) {
                    // goto LABEL_106;
                }
                v148 = env;
                v399 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v132 = env;
                // label LABEL_236:
                v106 = NativeSupport.raw(a1);
                // goto LABEL_107;
                NativeSupport.raw(a1, v150, 0, v151);
                if (Long.class == 0) {
                    // goto LABEL_106;
                }
                v148 = env;
                v155 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v150[1] = v155;
                v150[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_106;
                }
                v159 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
                v132 = env;
                v161 = NativeSupport.raw(a1, 3, Object.class, 0, v150, v139);
                v161[0] = v130;
                v161[1] = "\u00fc";
                v161[2] = v159;
                if (InternalUtil.class == 0) {
                    // goto LABEL_106;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_106;
                }
                v396 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_106;
                }
                v396 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_106;
                }
                v167 = NewGlobalRef(v396);
                v396 = sub_46EF4360ED20(a1, 56991, v167);
                // goto LABEL_85;
                // goto LABEL_236;
                v106 = NativeSupport.raw(a1);
            } else {
                v106 = NativeSupport.raw(a1);
            }
            // label LABEL_107:
            v101 = env;
            if ((NativeSupport.raw(a1, v106, NumberFormatException.class)) == 0) {
                if ((v106 instanceof NumberFormatException) == 0) {
                    // goto LABEL_134;
                }
                // goto LABEL_189;
            }
            // label LABEL_115:
            if (((int)(NativeSupport.raw(56995, v396))) != 0) {
                // goto LABEL_116;
            }
            // label LABEL_132:
            v128 = NativeSupport.exceptionOccurred();
            // label LABEL_186:
            v198 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_275;
            }
            v103 = NativeSupport.raw(a1, v128, NumberFormatException.class);
            // goto LABEL_188;
            v113 = env;
            if (Class.class == 0) {
                // goto LABEL_185;
            }
            v169 = NativeSupport.raw(a1, 3, Class.class, 0);
            v113 = env;
            // label LABEL_185:
            v128 = NativeSupport.raw(a1);
            // goto LABEL_186;
            NativeSupport.raw(a1, v169, 2, v172);
            if (methodType == 0) {
                // goto LABEL_132;
            }
            v176 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_132;
            }
            // goto LABEL_132;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_132;
            }
            v178 = env;
            if (self.findStatic == 0) {
                v128 = NativeSupport.raw(a1);
                // goto LABEL_186;
            }
            v387 = NativeSupport.raw(a1, "d");
            v127.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_132;
            }
            v184 = env;
            v185 = NativeSupport.raw(a1, 3, Class.class, 0, v387, v176);
            v184 = env;
            NativeSupport.raw(a1, v185, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_184;
            }
            v190 = env;
            if (Long.TYPE == 0) {
                v196 = NativeSupport.raw(a1);
                // goto LABEL_384;
            }
            v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v185[1] = v192;
            v185[2] = Long.TYPE;
            // label LABEL_184:
            // label LABEL_384:
            if ((v196 instanceof NumberFormatException) == 0) {
                Throw(v196);
                return;
            }
            // label LABEL_190:
            if (((int)(NativeSupport.raw(56999, v396))) == 0) {
                v213 = Object.lookup();
                return;
                v215 = new Class[3];
                v215[0] = MethodHandles.Lookup.class;
                v215[1] = String.class;
                v215[2] = MethodType.class;
                v222 = MethodType.methodType();
                return;
                v213.findStatic();
                return;
                v227 = new Class[3];
                v227[0] = Object.class;
                v227[1] = Long.TYPE;
                v227[2] = Long.TYPE;
                v236 = MethodType.methodType();
                v238 = new Object[3];
                v238[0] = v213;
                v238[1] = "\u00db";
                v238[2] = v236;
                v396 = InternalUtil.invokeMethodHandle();
                v396 = InternalUtil.spreadOf();
                v244 = NewGlobalRef(v396);
                v396 = sub_46EF4360ED20(a1, 56999, v244);
            }
            v200 = new Object[3];
            v200[0] = v196;
            v205 = Long.valueOf();
            v200[1] = v205;
            v206 = Long.valueOf();
            v200[2] = v206;
            v210 = InternalUtil.invokeSpread();
            if (v210 != 0) {
                // label LABEL_201:
                Throw();
                return;
            }
            // label LABEL_202:
            return;
            v184 = env;
            v375 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
            v375[0] = v127;
            v375[1] = "\u00db";
            v375[2] = v195;
            v396 = InternalUtil.invokeMethodHandle();
            v396 = InternalUtil.spreadOf();
            v381 = NewGlobalRef(v396);
            v396 = sub_46EF4360ED20(a1, 56995, v381);
            // label LABEL_116:
            v113 = env;
            v114 = NativeSupport.raw(a1, 3, Object.class, 0);
            v114[0] = v210;
            v120 = Long.valueOf();
            v114[1] = v120;
            v121 = Long.valueOf();
            v114[2] = v121;
            v125 = InternalUtil.invokeSpread();
            if (v125 != 0) {
                Throw();
            } else {
                v316 = env;
                if (NullPointerException.class == 0) {
                    v128 = NativeSupport.raw(a1);
                    // goto LABEL_186;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_132;
            // goto LABEL_185;
            // goto LABEL_184;
            v196 = NativeSupport.raw(a1);
            // goto LABEL_384;
            v99 = NativeSupport.exceptionOccurred();
            // label LABEL_112:
            // goto LABEL_134;
            // label LABEL_111:
            NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        // label LABEL_25:
        return;
        v34 = Long.valueOf(v15 ^ 0x1BC13B0D4AC7);
        // [invalid target] v15 ^ 0x1BC13B0D4AC7[0] = /*value unresolved*/ null;
        // label LABEL_33:
        if (v125 == 0) {
            // goto LABEL_235;
        }
        v394 = v125.J(v15 ^ 0x1BC13B0D4AC7);
        // label LABEL_36:
        if ((v15 > 0) && (v394 != 0)) {
            // goto LABEL_38;
        }
        if (v394 == 0) {
            return;
        }
        if (self == 0) {
            v268 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
        }
        if (bp.class == 0) {
            // goto LABEL_260;
        }
        if (self.u == 0) {
            // goto LABEL_260;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        if (((int)(NativeSupport.raw(57004, v396))) != 0) {
            // goto LABEL_243;
        }
        if (Object.class == 0) {
            // goto LABEL_260;
        }
        if (lookup == 0) {
            // goto LABEL_260;
        }
        v318 = Object.lookup();
        // goto LABEL_260;
        v248 = env;
        if (Class.class == 0) {
            // goto LABEL_341;
        }
        v320 = NativeSupport.raw(a1, 3, Class.class, 0);
        v248 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_341;
        }
        NativeSupport.raw(a1, v320, 0, MethodHandles.Lookup.class);
        v248 = env;
        if (String.class == 0) {
            // goto LABEL_341;
        }
        NativeSupport.raw(a1, v320, 1, String.class);
        v248 = env;
        if (MethodType.class == 0) {
            // goto LABEL_341;
        }
        NativeSupport.raw(a1, v320, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_260;
        }
        v327 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        // goto LABEL_260;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_260;
        }
        v329 = env;
        if (self.findStatic == 0) {
            v266 = NativeSupport.raw(a1);
            // label LABEL_261:
            v198 = env;
            if ((NativeSupport.raw(a1, v266, NumberFormatException.class)) != 0) {
                if (((int)(NativeSupport.raw(57006, v396))) == 0) {
                    v283 = Object.lookup();
                    return;
                    v285 = new Class[3];
                    v285[0] = MethodHandles.Lookup.class;
                    v285[1] = String.class;
                    v285[2] = MethodType.class;
                    v292 = MethodType.methodType();
                    return;
                    v283.findStatic();
                    return;
                    v297 = new Class[3];
                    v297[0] = Object.class;
                    v297[1] = Long.TYPE;
                    v297[2] = Long.TYPE;
                    v306 = MethodType.methodType();
                    v308 = new Object[3];
                    v308[0] = v283;
                    v308[1] = "\u00db";
                    v308[2] = v306;
                    v396 = InternalUtil.invokeMethodHandle();
                    v396 = InternalUtil.spreadOf();
                    v314 = NewGlobalRef(v396);
                    v396 = sub_46EF4360ED20(a1, 57006, v314);
                }
                v271 = new Object[3];
                v271[0] = v266;
                v276 = Long.valueOf();
                v271[1] = v276;
                v277 = Long.valueOf();
                v271[2] = v277;
                v281 = InternalUtil.invokeSpread();
                if (v281 == 0) {
                    // goto LABEL_344;
                }
                // goto LABEL_201;
            }
            // label LABEL_134:
            Throw(v266);
            return;
            // label LABEL_275:
            NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        NativeSupport.raw(a1, "d");
        v318.findStatic();
        // label LABEL_260:
        v266 = NativeSupport.exceptionOccurred();
        // goto LABEL_261;
        v268 = env;
        if (TYPE == 0) {
            // goto LABEL_339;
        }
        v397 = NativeSupport.raw(a1, v332, TYPE);
        v248 = env;
        if (Class.class == 0) {
            // goto LABEL_341;
        }
        v336 = NativeSupport.raw(a1, 4, Class.class, 0);
        v248 = env;
        if (Object.class == 0) {
            // goto LABEL_341;
        }
        NativeSupport.raw(a1, v336, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_260;
        }
        v268 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_339;
        }
        v341 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v336[1] = v341;
        if (Long.class == 0) {
            // goto LABEL_260;
        }
        v268 = env;
        if (Long.TYPE == 0) {
            // label LABEL_339:
            v266 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        v347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v336[2] = v347;
        v336[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_260;
        }
        v350 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        v248 = env;
        if (Object.class == 0) {
            // goto LABEL_341;
        }
        v352 = NativeSupport.raw(a1, 3, Object.class, 0, v336, v327);
        v352[0] = v318;
        v352[1] = "\u00fc";
        v352[2] = v350;
        if (InternalUtil.class == 0) {
            // goto LABEL_260;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_260;
        }
        v396 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_260;
        }
        v396 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        v358 = NewGlobalRef(v396);
        v396 = sub_46EF4360ED20(a1, 57004, v358);
        // label LABEL_243:
        v248 = env;
        if (Object.class == 0) {
            // label LABEL_341:
            v266 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        v249 = NativeSupport.raw(a1, 4, Object.class, 0);
        v249[0] = v281;
        if (Integer.class == 0) {
            // goto LABEL_260;
        }
        if (Integer.class == 0) {
            // goto LABEL_260;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_260;
        }
        v253 = Integer.valueOf();
        v249[1] = v253;
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        if (Long.class == 0) {
            // goto LABEL_260;
        }
        if (Long.class == 0) {
            // goto LABEL_260;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_260;
        }
        v259 = Long.valueOf();
        v249[2] = v259;
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        v260 = Long.valueOf();
        v249[3] = v260;
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_260;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_260;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_260;
        }
        InternalUtil.invokeSpread();
        v265 = env;
        if (NativeSupport.hasException()) {
            v266 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_260;
        }
        // label LABEL_38:
        v41 = Long.valueOf(v15 ^ 0x4ECEC168CD8B);
        // [invalid target] v15 ^ 0x4ECEC168CD8B[0] = /*value unresolved*/ null;
        self.p(v15 ^ 0x4ECEC168CD8B);
        return;
        // label LABEL_344:
        // label LABEL_235:
    }

    // native EA: 0x46ef3635db80  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Q(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticBooleanMethodA x4, CallStaticObjectMethodA x6, CallStaticVoidMethodA x4, CallVoidMethodA x7, ExceptionCheck x1644, ExceptionClear x4987, ExceptionOccurred x5020, GetArrayLength x72, GetObjectArrayElement x1, GetObjectField x18, GetStaticLongField x1, GetStaticObjectField x453, IsInstanceOf x4763, NewGlobalRef x158, NewIntArray x3, NewObjectArray x635, NewString x1,
        return;
    }

    // native EA: 0x46ef3644b820  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void t(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x1, CallObjectMethodA x5, CallStaticIntMethodA x1, CallStaticObjectMethodA x4, ExceptionCheck x185, ExceptionClear x31, ExceptionOccurred x49, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x39, IsInstanceOf x27, NewGlobalRef x15, NewObjectArray x65, NewStringUTF x32, SetOb
        return;
    }

    // native EA: 0x46ef36456790  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean J(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v34;
            long v39;
            long v40;
            long v44;
            byte v46;
            long v49;
            long v51;
            long v53;
            long v58;
            long v59;
            long v63;
            long v68;
            long v70;
            long v77;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v107;
            long v108;
            long v111;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            byte v127;
            long v129;
            long v130;
            long v132;
            long v139;
            long v141;
            long v146;
            long v147;
            long v152;
            long v154;
            long v157;
            long v158;
            long v161;
            long v166;
            long v167;
            long v171;
            long v172;
            long v175;
            long v177;
            long v184;
            long v189;
            long v198;
            long v200;
            long v206;
            long v210;
            long v215;
            long v217;
            long v224;
            long v231;
            long v232;
            long v238;
            long v241;
            long v242;
            long v248;
            long v250;
            long v252;
            long v258;
            long v264;
            long v266;
            long v272;
            long v279;
            long v287;
            long v288;
            long v294;
            long v296;
            long v301;
            long v302;
            long v306;
            byte v308;
            long v314;
            long v316;
            long v323;
            long v330;
            long v338;
            long v339;
            long v345;
            long v347;
            long v352;
            long v353;
            long v357;
            byte v359;
            long v367;
            long v369;
            long v376;
            long v381;
            long v390;
            long v392;
            long v398;
            long v401;
            long v416;
            long v417;
            long v418;
            long v419;
            long v422;

        v419 = 0;
        if (arg0 == 0) {
            // goto LABEL_376;
        }
        if (arg0.length <= 0) {
            // goto LABEL_377;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_380;
        }
        if (arg0[0] == 0) {
            // goto LABEL_376;
        }
        v418 = arg0[0].longValue();
        v15 = bp.n ^ v418;
        if (((int)(NativeSupport.raw(57013, v416))) == 0) {
            v68 = Object.lookup();
            return false;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v68.findStatic();
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v68;
            v96[1] = "\u00db";
            v96[2] = v94;
            v416 = InternalUtil.invokeMethodHandle();
            v416 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v416);
            v416 = sub_46EF4360ED20(a1, 57013, v102);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v417 = v27.intValue();
        v418 = v417;
        if (v417 != 0) {
            // goto LABEL_26;
            // goto LABEL_105;
        }
        if (self == 0) {
            v107 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_203;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_110:
                v108 = NativeSupport.exceptionOccurred();
                // goto LABEL_111;
            }
        }
        if (bp.class == 0) {
            // goto LABEL_110;
        }
        if (self.E == 0) {
            // goto LABEL_110;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (CF0.class == 0) {
            // goto LABEL_110;
        }
        if (self.C == 0) {
            // goto LABEL_110;
        }
        if (self.E != 0) {
            v417 = self.E.C();
            if (v417 != 0) {
                // label LABEL_26:
                if (self.E == 0) {
                    // goto LABEL_376;
                }
                v417 = self.E.C();
                // label LABEL_33:
                if (self == 0) {
                }
                if (((int)(NativeSupport.raw(57018, v416))) == 0) {
                    v215 = Object.lookup();
                    return false;
                    v217 = new Class[3];
                    v217[0] = MethodHandles.Lookup.class;
                    v217[1] = String.class;
                    v217[2] = MethodType.class;
                    v224 = MethodType.methodType();
                    return false;
                    v215.findStatic();
                    v231 = new Class[3];
                    v232 = env;
                    NativeSupport.raw(a1, v231, 0, Object.class);
                    v238 = GetStaticObjectField(Long.class);
                    v231[1] = v238;
                    v231[2] = Long.TYPE;
                    v241 = MethodType.methodType();
                    v242 = new Object[3];
                    v242[0] = v215;
                    v242[1] = "\u00fc";
                    v242[2] = v241;
                    v416 = InternalUtil.invokeMethodHandle();
                    v416 = InternalUtil.spreadOf();
                    v248 = NewGlobalRef(v416);
                    v416 = sub_46EF4360ED20(a1, 57018, v248);
                }
                v34 = new Object[3];
                v34[0] = self.v;
                v39 = Long.valueOf();
                v34[1] = v39;
                v40 = Long.valueOf();
                v34[2] = v40;
                v44 = InternalUtil.invokeSpread();
                v46 = v44 instanceof String;
                if (v46 != 0) {
                    if (v44 == 0) {
                        // goto LABEL_376;
                    }
                    v417 = v44.trim();
                    v418 = (int)(sub_46EF4360F560(a1, v417));
                    if (NativeSupport.hasException()) {
                        v49 = NativeSupport.exceptionOccurred();
                        v51 = env;
                        if ((NativeSupport.raw(a1, v49, NumberFormatException.class)) != 0) {
                            if (((int)(NativeSupport.raw(57019, v416))) == 0) {
                                v367 = Object.lookup();
                                return false;
                                v369 = new Class[3];
                                v369[0] = MethodHandles.Lookup.class;
                                v369[1] = String.class;
                                v369[2] = MethodType.class;
                                v376 = MethodType.methodType();
                                return false;
                                v367.findStatic();
                                return false;
                                v381 = new Class[3];
                                v381[0] = Object.class;
                                v381[1] = Long.TYPE;
                                v381[2] = Long.TYPE;
                                v390 = MethodType.methodType();
                                v392 = new Object[3];
                                v392[0] = v367;
                                v392[1] = "\u00db";
                                v392[2] = v390;
                                v416 = InternalUtil.invokeMethodHandle();
                                v416 = InternalUtil.spreadOf();
                                v398 = NewGlobalRef(v416);
                                v416 = sub_46EF4360ED20(a1, 57019, v398);
                            }
                            v53 = new Object[3];
                            v53[0] = v49;
                            v58 = Long.valueOf();
                            v53[1] = v58;
                            v59 = Long.valueOf();
                            v53[2] = v59;
                            v63 = InternalUtil.invokeSpread();
                            // goto LABEL_168;
                            return false;
                        }
                        // label LABEL_199:
                        v172 = env;
                        // goto LABEL_200;
                        // label LABEL_198:
                        NativeSupport.raw(a1);
                        // goto LABEL_199;
                    }
                    if (0xBF040FCC6336074 != 0) {
                    }
                    if (v63 == 0) {
                        // label LABEL_376:
                        // goto LABEL_377;
                    }
                    v63.z(&0);
                    if (self == 0) {
                    }
                    if (((int)(NativeSupport.raw(57020, v416))) == 0) {
                        v264 = Object.lookup();
                        return false;
                        v266 = new Class[3];
                        v266[0] = MethodHandles.Lookup.class;
                        v266[1] = String.class;
                        v266[2] = MethodType.class;
                        v272 = MethodType.methodType();
                        return false;
                        v422 = v264.findStatic();
                        v279 = new Class[3];
                        v279[0] = Object.class;
                        v279[1] = Long.TYPE;
                        v279[2] = Long.TYPE;
                        v287 = MethodType.methodType();
                        v288 = new Object[3];
                        v288[0] = v264;
                        v288[1] = "\u00fc";
                        v288[2] = v287;
                        v416 = InternalUtil.invokeMethodHandle();
                        v416 = InternalUtil.spreadOf();
                        v294 = NewGlobalRef(v416);
                        v416 = sub_46EF4360ED20(a1, 57020, v294);
                    }
                    v296 = new Object[3];
                    v296[0] = self.o;
                    v301 = Long.valueOf();
                    v296[1] = v301;
                    v302 = Long.valueOf();
                    v296[2] = v302;
                    v306 = InternalUtil.invokeSpread();
                    v308 = v306 instanceof Boolean;
                    if (v308 != 0) {
                        if (v306 == 0) {
                            // goto LABEL_376;
                        }
                        v418 = (int)(v306.booleanValue());
                        if (v417 == 0) {
                            // goto LABEL_376;
                        }
                        v417.h(v418);
                        if (self == 0) {
                        }
                        if (((int)(NativeSupport.raw(57021, v416))) == 0) {
                            v314 = Object.lookup();
                            return false;
                            v316 = new Class[3];
                            v316[0] = MethodHandles.Lookup.class;
                            v316[1] = String.class;
                            v316[2] = MethodType.class;
                            v323 = MethodType.methodType();
                            return false;
                            v422 = v314.findStatic();
                            v330 = new Class[3];
                            v330[0] = Object.class;
                            v330[1] = Long.TYPE;
                            v330[2] = Long.TYPE;
                            v338 = MethodType.methodType();
                            v339 = new Object[3];
                            v339[0] = v314;
                            v339[1] = "\u00fc";
                            v339[2] = v338;
                            v416 = InternalUtil.invokeMethodHandle();
                            v416 = InternalUtil.spreadOf();
                            v345 = NewGlobalRef(v416);
                            v416 = sub_46EF4360ED20(a1, 57021, v345);
                        }
                        v347 = new Object[3];
                        v347[0] = self.q;
                        v352 = Long.valueOf();
                        v347[1] = v352;
                        v353 = Long.valueOf();
                        v347[2] = v353;
                        v357 = InternalUtil.invokeSpread();
                        v359 = v357 instanceof Boolean;
                        if (v359 != 0) {
                            if (v357 != 0) {
                                v418 = (int)(v357.booleanValue());
                                if (v417 != 0) {
                                    v417.L(v418);
                                    if (self.E != 0) {
                                        self.E.K(v417);
                                        return false;
                                    }
                                    // goto LABEL_376;
                                    return false;
                                }
                            }
                            // goto LABEL_376;
                        }
                    }
                }
                // label LABEL_380:
                // label LABEL_377:
                return false;
                // label LABEL_105:
                // goto LABEL_26;
            }
            v141 = env;
            v210 = NativeSupport.raw(a1, sj.class);
            if (v210 != 0) {
                if (v210 != 0) {
                    super.<init>();
                    // goto LABEL_33;
                    // goto LABEL_133;
                }
                // label LABEL_242:
                v250 = env;
                if (NullPointerException.class == 0) {
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_133;
            }
            // goto LABEL_133;
            // label LABEL_215:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_154;
            // goto LABEL_110;
        }
        v107 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_110;
        // label LABEL_203:
        v108 = NativeSupport.raw(a1);
        // label LABEL_111:
        v111 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        if ((NativeSupport.raw(a1, v108, NumberFormatException.class)) != 0) {
            if (((int)(NativeSupport.raw(57015, v416))) != 0) {
                // goto LABEL_114;
            }
            if (Object.class == 0) {
                // goto LABEL_133;
            }
            if (lookup == 0) {
                // goto LABEL_133;
            }
            v129 = Object.lookup();
            // goto LABEL_133;
            v114 = env;
            if (Class.class == 0) {
                // goto LABEL_153;
            }
            v132 = NativeSupport.raw(a1, 3, Class.class, 0);
            v114 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_153;
            }
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v114 = env;
            if (String.class == 0) {
                // goto LABEL_153;
            }
            NativeSupport.raw(a1, v132, 1, String.class);
            v114 = env;
            if (MethodType.class == 0) {
                // goto LABEL_153;
            }
            NativeSupport.raw(a1, v132, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_133;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            // goto LABEL_133;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            v141 = env;
            if (self.findStatic == 0) {
                // goto LABEL_215;
            }
            v401 = NativeSupport.raw(a1, "d");
            v129.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v146 = env;
            v147 = NativeSupport.raw(a1, 3, Class.class, 0, v401, v139, MethodHandles.Lookup.class, v416);
            v146 = env;
            NativeSupport.raw(a1, v147, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_152;
            }
            v152 = env;
            if (Long.TYPE == 0) {
                v158 = NativeSupport.raw(a1);
                // goto LABEL_255;
            }
            v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v147[1] = v154;
            v147[2] = Long.TYPE;
            // label LABEL_152:
            // label LABEL_255:
            if ((v158 instanceof NumberFormatException) == 0) {
                v172 = env;
                // goto LABEL_200;
            }
            // goto LABEL_158;
            v146 = env;
            v252 = NativeSupport.raw(a1, 3, Object.class, 0, v147);
            v252[0] = v129;
            v252[1] = "\u00db";
            v252[2] = v157;
            v416 = InternalUtil.invokeMethodHandle();
            v416 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v416);
            v416 = sub_46EF4360ED20(a1, 57015, v258);
            // label LABEL_114:
            v114 = env;
            v115 = NativeSupport.raw(a1, 3, Object.class, 0);
            v115[0] = v158;
            v121 = Long.valueOf();
            v115[1] = v121;
            v122 = Long.valueOf();
            v115[2] = v122;
            v126 = InternalUtil.invokeSpread();
            if (v126 == 0) {
                // goto LABEL_242;
            }
            Throw();
            // label LABEL_133:
            v130 = NativeSupport.exceptionOccurred();
            // label LABEL_154:
            v51 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_198;
            }
            v127 = NativeSupport.raw(a1, v130, NumberFormatException.class);
            // goto LABEL_156;
            // label LABEL_153:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_154;
            // goto LABEL_152;
            v158 = NativeSupport.raw(a1);
            // goto LABEL_255;
            NativeSupport.exceptionOccurred();
            // label LABEL_128:
            // goto LABEL_199;
        }
        v127 = v130 instanceof NumberFormatException;
        // label LABEL_156:
        if (v127 == 0) {
            // goto LABEL_199;
        }
        // label LABEL_158:
        if (((int)(NativeSupport.raw(57017, v416))) == 0) {
            v175 = Object.lookup();
            return false;
            v177 = new Class[3];
            v177[0] = MethodHandles.Lookup.class;
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v184 = MethodType.methodType();
            return false;
            v175.findStatic();
            return false;
            v189 = new Class[3];
            v189[0] = Object.class;
            v189[1] = Long.TYPE;
            v189[2] = Long.TYPE;
            v198 = MethodType.methodType();
            v200 = new Object[3];
            v200[0] = v175;
            v200[1] = "\u00db";
            v200[2] = v198;
            v416 = InternalUtil.invokeMethodHandle();
            v416 = InternalUtil.spreadOf();
            v206 = NewGlobalRef(v416);
            v416 = sub_46EF4360ED20(a1, 57017, v206);
        }
        v161 = new Object[3];
        v161[0] = v130;
        v166 = Long.valueOf();
        v161[1] = v166;
        v167 = Long.valueOf();
        v161[2] = v167;
        v171 = InternalUtil.invokeSpread();
        // label LABEL_168:
        if (v171 != 0) {
            v172 = env;
            // label LABEL_200:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_376;
    }

    // native EA: 0x46ef3645b460  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean Y(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v34;
            long v39;
            long v40;
            long v44;
            byte v46;
            long v49;
            long v51;
            long v53;
            long v58;
            long v59;
            long v63;
            long v68;
            long v70;
            long v77;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v107;
            long v108;
            long v111;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            byte v127;
            long v129;
            long v130;
            long v132;
            long v139;
            long v141;
            long v146;
            long v147;
            long v152;
            long v154;
            long v157;
            long v158;
            long v161;
            long v166;
            long v167;
            long v171;
            long v172;
            long v175;
            long v177;
            long v184;
            long v189;
            long v198;
            long v200;
            long v206;
            long v210;
            long v215;
            long v217;
            long v224;
            long v231;
            long v232;
            long v238;
            long v241;
            long v242;
            long v248;
            long v250;
            long v252;
            long v258;
            long v264;
            long v266;
            long v272;
            long v279;
            long v287;
            long v288;
            long v294;
            long v296;
            long v301;
            long v302;
            long v306;
            byte v308;
            long v314;
            long v316;
            long v322;
            long v330;
            long v339;
            long v341;
            long v347;
            long v349;
            long v354;
            long v355;
            long v359;
            long v367;
            long v369;
            long v376;
            long v381;
            long v390;
            long v392;
            long v398;
            long v401;
            long v413;
            long v414;
            long v415;
            long v416;
            long v419;

        v416 = 0;
        if (arg0 == 0) {
            // goto LABEL_375;
        }
        if (arg0.length <= 0) {
            // goto LABEL_376;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_379;
        }
        if (arg0[0] == 0) {
            // goto LABEL_375;
        }
        v415 = arg0[0].longValue();
        v15 = bp.n ^ v415;
        if (((int)(NativeSupport.raw(57022, v413))) == 0) {
            v68 = Object.lookup();
            return false;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v68.findStatic();
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v68;
            v96[1] = "\u00db";
            v96[2] = v94;
            v413 = InternalUtil.invokeMethodHandle();
            v413 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v413);
            v413 = sub_46EF4360ED20(a1, 57022, v102);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v414 = v27.intValue();
        v415 = v414;
        if (v414 != 0) {
            // goto LABEL_26;
            // goto LABEL_105;
        }
        if (self == 0) {
            v107 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_203;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_110:
                v108 = NativeSupport.exceptionOccurred();
                // goto LABEL_111;
            }
        }
        if (bp.class == 0) {
            // goto LABEL_110;
        }
        if (self.E == 0) {
            // goto LABEL_110;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (CF0.class == 0) {
            // goto LABEL_110;
        }
        if (self.Y == 0) {
            // goto LABEL_110;
        }
        if (self.E != 0) {
            v414 = self.E.Y();
            if (v414 != 0) {
                // label LABEL_26:
                if (self.E == 0) {
                    // goto LABEL_375;
                }
                v414 = self.E.Y();
                // label LABEL_33:
                if (self == 0) {
                }
                if (((int)(NativeSupport.raw(57025, v413))) == 0) {
                    v215 = Object.lookup();
                    return false;
                    v217 = new Class[3];
                    v217[0] = MethodHandles.Lookup.class;
                    v217[1] = String.class;
                    v217[2] = MethodType.class;
                    v224 = MethodType.methodType();
                    return false;
                    v215.findStatic();
                    v231 = new Class[3];
                    v232 = env;
                    NativeSupport.raw(a1, v231, 0, Object.class);
                    v238 = GetStaticObjectField(Long.class);
                    v231[1] = v238;
                    v231[2] = Long.TYPE;
                    v241 = MethodType.methodType();
                    v242 = new Object[3];
                    v242[0] = v215;
                    v242[1] = "\u00fc";
                    v242[2] = v241;
                    v413 = InternalUtil.invokeMethodHandle();
                    v413 = InternalUtil.spreadOf();
                    v248 = NewGlobalRef(v413);
                    v413 = sub_46EF4360ED20(a1, 57025, v248);
                }
                v34 = new Object[3];
                v34[0] = self.k;
                v39 = Long.valueOf();
                v34[1] = v39;
                v40 = Long.valueOf();
                v34[2] = v40;
                v44 = InternalUtil.invokeSpread();
                v46 = v44 instanceof String;
                if (v46 != 0) {
                    if (v44 == 0) {
                        // goto LABEL_375;
                    }
                    v414 = v44.trim();
                    v415 = (int)(sub_46EF4360F560(a1, v414));
                    if (NativeSupport.hasException()) {
                        v49 = NativeSupport.exceptionOccurred();
                        v51 = env;
                        if ((NativeSupport.raw(a1, v49, NumberFormatException.class)) != 0) {
                            if (((int)(NativeSupport.raw(57027, v413))) == 0) {
                                v367 = Object.lookup();
                                return false;
                                v369 = new Class[3];
                                v369[0] = MethodHandles.Lookup.class;
                                v369[1] = String.class;
                                v369[2] = MethodType.class;
                                v376 = MethodType.methodType();
                                return false;
                                v367.findStatic();
                                return false;
                                v381 = new Class[3];
                                v381[0] = Object.class;
                                v381[1] = Long.TYPE;
                                v381[2] = Long.TYPE;
                                v390 = MethodType.methodType();
                                v392 = new Object[3];
                                v392[0] = v367;
                                v392[1] = "\u00db";
                                v392[2] = v390;
                                v413 = InternalUtil.invokeMethodHandle();
                                v413 = InternalUtil.spreadOf();
                                v398 = NewGlobalRef(v413);
                                v413 = sub_46EF4360ED20(a1, 57027, v398);
                            }
                            v53 = new Object[3];
                            v53[0] = v49;
                            v58 = Long.valueOf();
                            v53[1] = v58;
                            v59 = Long.valueOf();
                            v53[2] = v59;
                            v63 = InternalUtil.invokeSpread();
                            // goto LABEL_168;
                            return false;
                        }
                        // label LABEL_199:
                        v172 = env;
                        // goto LABEL_200;
                        // label LABEL_198:
                        NativeSupport.raw(a1);
                        // goto LABEL_199;
                    }
                    if (0xB0FE33536F1ADB7A != 0) {
                    }
                    if (v63 == 0) {
                        // label LABEL_375:
                        // goto LABEL_376;
                    }
                    v63.F(&0);
                    if (self == 0) {
                    }
                    if (((int)(NativeSupport.raw(57029, v413))) == 0) {
                        v264 = Object.lookup();
                        return false;
                        v266 = new Class[3];
                        v266[0] = MethodHandles.Lookup.class;
                        v266[1] = String.class;
                        v266[2] = MethodType.class;
                        v272 = MethodType.methodType();
                        return false;
                        v419 = v264.findStatic();
                        v279 = new Class[3];
                        v279[0] = Object.class;
                        v279[1] = Long.TYPE;
                        v279[2] = Long.TYPE;
                        v287 = MethodType.methodType();
                        v288 = new Object[3];
                        v288[0] = v264;
                        v288[1] = "\u00fc";
                        v288[2] = v287;
                        v413 = InternalUtil.invokeMethodHandle();
                        v413 = InternalUtil.spreadOf();
                        v294 = NewGlobalRef(v413);
                        v413 = sub_46EF4360ED20(a1, 57029, v294);
                    }
                    v296 = new Object[3];
                    v296[0] = self.h;
                    v301 = Long.valueOf();
                    v296[1] = v301;
                    v302 = Long.valueOf();
                    v296[2] = v302;
                    v306 = InternalUtil.invokeSpread();
                    v308 = v306 instanceof Boolean;
                    if (v308 != 0) {
                        if (v306 != 0) {
                            v415 = (int)(v306.booleanValue());
                            if (v414 != 0) {
                                v414.m(v415);
                                if (self == 0) {
                                }
                                if (((int)(NativeSupport.raw(57030, v413))) == 0) {
                                    v314 = Object.lookup();
                                    return false;
                                    v316 = new Class[3];
                                    v316[0] = MethodHandles.Lookup.class;
                                    v316[1] = String.class;
                                    v316[2] = MethodType.class;
                                    v322 = MethodType.methodType();
                                    return false;
                                    v314.findStatic();
                                    v330 = new Class[3];
                                    v330[0] = Object.class;
                                    v330[1] = Long.TYPE;
                                    v330[2] = Long.TYPE;
                                    v339 = MethodType.methodType();
                                    v341 = new Object[3];
                                    v341[0] = v314;
                                    v341[1] = "\u00fc";
                                    v341[2] = v339;
                                    v413 = InternalUtil.invokeMethodHandle();
                                    v413 = InternalUtil.spreadOf();
                                    v347 = NewGlobalRef(v413);
                                    v413 = sub_46EF4360ED20(a1, 57030, v347);
                                }
                                v349 = new Object[3];
                                v349[0] = self.P;
                                v354 = Long.valueOf();
                                v349[1] = v354;
                                v355 = Long.valueOf();
                                v349[2] = v355;
                                v359 = InternalUtil.invokeSpread();
                                v415 = v359.intValue();
                                if (v414 != 0) {
                                    v414.R(v415);
                                    if (self.E != 0) {
                                        self.E.q(v414);
                                        return false;
                                    }
                                    // goto LABEL_375;
                                    return false;
                                }
                            }
                        }
                        // goto LABEL_375;
                    }
                }
                // label LABEL_379:
                // label LABEL_376:
                return false;
                // label LABEL_105:
                // goto LABEL_26;
            }
            v141 = env;
            v210 = NativeSupport.raw(a1, PP.class);
            if (v210 != 0) {
                if (v210 != 0) {
                    super.<init>();
                    // goto LABEL_33;
                    // goto LABEL_133;
                }
                // label LABEL_242:
                v250 = env;
                if (NullPointerException.class == 0) {
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_133;
            }
            // goto LABEL_133;
            // label LABEL_215:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_154;
            // goto LABEL_110;
        }
        v107 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_110;
        // label LABEL_203:
        v108 = NativeSupport.raw(a1);
        // label LABEL_111:
        v111 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        if ((NativeSupport.raw(a1, v108, NumberFormatException.class)) != 0) {
            if (((int)(NativeSupport.raw(57023, v413))) != 0) {
                // goto LABEL_114;
            }
            if (Object.class == 0) {
                // goto LABEL_133;
            }
            if (lookup == 0) {
                // goto LABEL_133;
            }
            v129 = Object.lookup();
            // goto LABEL_133;
            v114 = env;
            if (Class.class == 0) {
                // goto LABEL_153;
            }
            v132 = NativeSupport.raw(a1, 3, Class.class, 0);
            v114 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_153;
            }
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v114 = env;
            if (String.class == 0) {
                // goto LABEL_153;
            }
            NativeSupport.raw(a1, v132, 1, String.class);
            v114 = env;
            if (MethodType.class == 0) {
                // goto LABEL_153;
            }
            NativeSupport.raw(a1, v132, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_133;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            // goto LABEL_133;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            v141 = env;
            if (self.findStatic == 0) {
                // goto LABEL_215;
            }
            v401 = NativeSupport.raw(a1, "d");
            v129.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v146 = env;
            v147 = NativeSupport.raw(a1, 3, Class.class, 0, v401, v139, MethodHandles.Lookup.class, v413);
            v146 = env;
            NativeSupport.raw(a1, v147, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_152;
            }
            v152 = env;
            if (Long.TYPE == 0) {
                v158 = NativeSupport.raw(a1);
                // goto LABEL_255;
            }
            v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v147[1] = v154;
            v147[2] = Long.TYPE;
            // label LABEL_152:
            // label LABEL_255:
            if ((v158 instanceof NumberFormatException) == 0) {
                v172 = env;
                // goto LABEL_200;
            }
            // goto LABEL_158;
            v146 = env;
            v252 = NativeSupport.raw(a1, 3, Object.class, 0, v147);
            v252[0] = v129;
            v252[1] = "\u00db";
            v252[2] = v157;
            v413 = InternalUtil.invokeMethodHandle();
            v413 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v413);
            v413 = sub_46EF4360ED20(a1, 57023, v258);
            // label LABEL_114:
            v114 = env;
            v115 = NativeSupport.raw(a1, 3, Object.class, 0);
            v115[0] = v158;
            v121 = Long.valueOf();
            v115[1] = v121;
            v122 = Long.valueOf();
            v115[2] = v122;
            v126 = InternalUtil.invokeSpread();
            if (v126 == 0) {
                // goto LABEL_242;
            }
            Throw();
            // label LABEL_133:
            v130 = NativeSupport.exceptionOccurred();
            // label LABEL_154:
            v51 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_198;
            }
            v127 = NativeSupport.raw(a1, v130, NumberFormatException.class);
            // goto LABEL_156;
            // label LABEL_153:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_154;
            // goto LABEL_152;
            v158 = NativeSupport.raw(a1);
            // goto LABEL_255;
            NativeSupport.exceptionOccurred();
            // label LABEL_128:
            // goto LABEL_199;
        }
        v127 = v130 instanceof NumberFormatException;
        // label LABEL_156:
        if (v127 == 0) {
            // goto LABEL_199;
        }
        // label LABEL_158:
        if (((int)(NativeSupport.raw(57024, v413))) == 0) {
            v175 = Object.lookup();
            return false;
            v177 = new Class[3];
            v177[0] = MethodHandles.Lookup.class;
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v184 = MethodType.methodType();
            return false;
            v175.findStatic();
            return false;
            v189 = new Class[3];
            v189[0] = Object.class;
            v189[1] = Long.TYPE;
            v189[2] = Long.TYPE;
            v198 = MethodType.methodType();
            v200 = new Object[3];
            v200[0] = v175;
            v200[1] = "\u00db";
            v200[2] = v198;
            v413 = InternalUtil.invokeMethodHandle();
            v413 = InternalUtil.spreadOf();
            v206 = NewGlobalRef(v413);
            v413 = sub_46EF4360ED20(a1, 57024, v206);
        }
        v161 = new Object[3];
        v161[0] = v130;
        v166 = Long.valueOf();
        v161[1] = v166;
        v167 = Long.valueOf();
        v161[2] = v167;
        v171 = InternalUtil.invokeSpread();
        // label LABEL_168:
        if (v171 != 0) {
            v172 = env;
            // label LABEL_200:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_375;
    }

    // native EA: 0x46ef36460160  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean R(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x2, CallStaticVoidMethodA x2, CallVoidMethodA x2, ExceptionCheck x1439, ExceptionClear x5195, ExceptionOccurred x5210, GetArrayLength x67, GetObjectArrayElement x1, GetObjectField x9, GetStaticLongField x1, GetStaticObjectField x403, IsInstanceOf x5142, IsSameObject x1, NewGlobalRef x140, NewIntArray x2, NewObjectArray x560, NewStringUTF x280, PopLocalFrame x2, S
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef36530e70  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean N(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x2, CallNonvirtualVoidMethodA x1, CallStaticIntMethodA x1, CallStaticObjectMethodA x1, CallStaticVoidMethodA x3, CallVoidMethodA x4, ExceptionCheck x1618, ExceptionClear x4705, ExceptionOccurred x4724, GetArrayLength x76, GetObjectArrayElement x1, GetObjectField x15, GetStaticLongField x1, GetStaticObjectField x448, IsInstanceOf x4643, IsSameObject x1, NewGlobalR
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef36600620  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void M(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v37;
            long v39;
            long v40;
            long v46;
            long v47;
            long v49;
            long v51;
            int v53;
            long v59;
            long v64;
            long v65;
            long v69;
            long v78;
            long v79;
            long v83;
            long v88;
            long v91;
            long v93;
            long v96;
            long v101;
            long v108;
            long v114;
            long v117;
            long v119;
            long v125;
            long v127;
            long v129;
            long v130;
            long v132;
            long v134;
            long v136;
            long v137;
            long v143;
            long v144;
            long v148;
            long v150;
            long v151;
            long v153;
            long v157;
            long v160;
            long v164;
            long v166;
            long v172;
            long v173;
            long v178;
            long v180;
            long v183;
            long v184;
            long v187;
            long v192;
            long v193;
            long v197;
            long v200;
            long v202;
            long v209;
            long v214;
            long v223;
            long v225;
            long v231;
            long v235;
            long v236;
            long v238;
            long v242;
            long v244;
            long v251;
            long v256;
            long v265;
            long v267;
            long v273;
            long v275;
            long v276;
            long v282;
            long v286;
            long v289;
            long v290;
            long v295;
            long v298;
            long v301;
            long v303;
            long v309;
            long v311;
            long v313;
            long v315;
            long v321;
            long v327;
            long v328;
            long v331;
            long v333;
            long v340;
            long v345;
            long v354;
            long v356;
            long v363;
            long v365;
            long v371;
            long v376;
            long v386;
            long v388;
            long v394;
            long v395;
            long v399;
            long v404;
            long v405;
            long v407;
            long v408;
            long v409;
            long v411;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof PP) == 0) {
            // label LABEL_112:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_112;
        }
        if (arg0[0] == 0) {
            // label LABEL_217:
            // goto LABEL_218;
        }
        v16 = arg0[0].longValue();
        v20 = bp.n ^ v16;
        if (((int)(NativeSupport.raw(57325, v404))) == 0) {
            v91 = Object.lookup();
            return;
            v93 = new Class[3];
            v96 = env;
            NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v101 = MethodType.methodType();
            v91.findStatic();
            v108 = new Class[2];
            v114 = GetStaticObjectField(Long.class);
            v108[0] = v114;
            v108[1] = Long.TYPE;
            v117 = MethodType.methodType();
            v119 = new Object[3];
            v119[0] = v91;
            v119[1] = "\u00db";
            v119[2] = v117;
            v404 = InternalUtil.invokeMethodHandle();
            v404 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 57325, v125);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v405 = v32.intValue();
        self.Z = arg0[1];
        if (self == 0) {
            v129 = env;
            if (NullPointerException.class == 0) {
                v127 = NativeSupport.raw(a1);
                // goto LABEL_151;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_147:
                v130 = NativeSupport.exceptionOccurred();
                v132 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_346;
                }
                if ((NativeSupport.raw(a1, v130, NumberFormatException.class)) == 0) {
                    // goto LABEL_347;
                }
                // label LABEL_153:
                if (((int)(NativeSupport.raw(57328, v404))) != 0) {
                    // goto LABEL_154;
                }
                // label LABEL_170:
                v151 = NativeSupport.exceptionOccurred();
                // label LABEL_202:
                v134 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_384;
                }
                if ((NativeSupport.raw(a1, v151, NumberFormatException.class)) == 0) {
                    // goto LABEL_347;
                }
                // label LABEL_204:
                // label LABEL_205:
                if (((int)(NativeSupport.raw(57331, v404))) != 0) {
                    // goto LABEL_206;
                }
                v200 = Object.lookup();
                return;
                v202 = new Class[3];
                v202[0] = MethodHandles.Lookup.class;
                v202[1] = String.class;
                v202[2] = MethodType.class;
                v209 = MethodType.methodType();
                return;
                v200.findStatic();
                return;
                v214 = new Class[3];
                v214[0] = Object.class;
                v214[1] = Long.TYPE;
                v214[2] = Long.TYPE;
                v223 = MethodType.methodType();
                v225 = new Object[3];
                v225[0] = v200;
                v225[1] = "\u00db";
                v225[2] = v223;
                v404 = InternalUtil.invokeMethodHandle();
                v404 = InternalUtil.spreadOf();
                v231 = NewGlobalRef(v404);
                // goto LABEL_383;
                v136 = env;
                if (Class.class == 0) {
                    // goto LABEL_201;
                }
                v157 = NativeSupport.raw(a1, 3, Class.class, 0);
                v136 = env;
                // label LABEL_201:
                v151 = NativeSupport.raw(a1);
                // goto LABEL_202;
                NativeSupport.raw(a1, v157, 2, v160);
                if (methodType == 0) {
                    // goto LABEL_170;
                }
                v164 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_170;
                }
                // goto LABEL_170;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_170;
                }
                v166 = env;
                if (self.findStatic == 0) {
                    v151 = NativeSupport.raw(a1);
                    // goto LABEL_202;
                }
                v395 = NativeSupport.raw(a1, "d");
                v150.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_170;
                }
                if (NumberFormatException.class == 0) {
                    v130 = NativeSupport.exceptionOccurred();
                    // label LABEL_347:
                    Throw(v130);
                    return;
                }
                v172 = env;
                v173 = NativeSupport.raw(a1, 3, Class.class, 0, v395, v164, MethodHandles.Lookup.class, v404);
                v172 = env;
                NativeSupport.raw(a1, v173, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_200;
                }
                v178 = env;
                if (Long.TYPE == 0) {
                    v184 = NativeSupport.raw(a1);
                    // goto LABEL_336;
                }
                v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v173[1] = v180;
                v173[2] = Long.TYPE;
                // label LABEL_200:
                // label LABEL_336:
                if ((v184 instanceof NumberFormatException) == 0) {
                    Throw(v184);
                    return;
                }
                // goto LABEL_205;
                v172 = env;
                v315 = NativeSupport.raw(a1, 3, Object.class, 0, v173);
                v315[0] = v150;
                v315[1] = "\u00db";
                v315[2] = v183;
                v404 = InternalUtil.invokeMethodHandle();
                v404 = InternalUtil.spreadOf();
                v321 = NewGlobalRef(v404);
                v404 = sub_46EF4360ED20(a1, 57328, v321);
                // label LABEL_154:
                v136 = env;
                v137 = NativeSupport.raw(a1, 3, Object.class, 0);
                v137[0] = v184;
                v143 = Long.valueOf();
                v137[1] = v143;
                v144 = Long.valueOf();
                v137[2] = v144;
                v148 = InternalUtil.invokeSpread();
                if (v148 != 0) {
                    Throw();
                } else {
                    v311 = env;
                    if (NullPointerException.class == 0) {
                        v151 = NativeSupport.raw(a1);
                        // goto LABEL_202;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_170;
                // goto LABEL_201;
                // goto LABEL_200;
                v184 = NativeSupport.raw(a1);
                // goto LABEL_336;
            }
        }
        if ((v405 == 0) || (arg0[1] != 0)) {
            if (arg0[1] == 0) {
                return;
            }
            // label LABEL_44:
            if (((int)(NativeSupport.raw(57333, v404))) != 0) {
                // goto LABEL_45;
            }
            if (Object.class == 0) {
                // goto LABEL_251;
            }
            if (lookup == 0) {
                // goto LABEL_251;
            }
            v235 = Object.lookup();
            // goto LABEL_251;
            v275 = env;
            if (Class.class == 0) {
                // goto LABEL_316;
            }
            v276 = NativeSupport.raw(a1, 3, Class.class, 0);
            v275 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v276, 0, MethodHandles.Lookup.class);
            v275 = env;
            if (String.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v276, 1, String.class);
            v275 = env;
            if (MethodType.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, v276, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_251;
            }
            v282 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            if (bp.class == 0) {
                // goto LABEL_251;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_251;
            }
            v286 = env;
            if (self.findStatic != 0) {
                v399 = NativeSupport.raw(a1, "d");
                v409 = v235.findStatic();
                // goto LABEL_251;
                v275 = env;
                // label LABEL_316:
                v236 = NativeSupport.raw(a1);
                // goto LABEL_252;
                NativeSupport.raw(a1, v289, 0, v290);
                v289[1] = v290;
                if (Long.class == 0) {
                    // goto LABEL_251;
                }
                v295 = env;
                v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v289[2] = v298;
                v289[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_251;
                }
                v301 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                v275 = env;
                v303 = NativeSupport.raw(a1, 3, Object.class, 0, v289);
                v303[0] = v235;
                v303[1] = "\u00fc";
                v303[2] = v301;
                if (InternalUtil.class == 0) {
                    // goto LABEL_251;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_251;
                }
                v404 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_251;
                }
                v404 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                v309 = NewGlobalRef(v404);
                v404 = sub_46EF4360ED20(a1, 57333, v309);
                // label LABEL_45:
                v39 = env;
                if (Object.class == 0) {
                    v238 = NativeSupport.raw(a1);
                    // goto LABEL_259;
                }
                v40 = NativeSupport.raw(a1, 4, Object.class, 0);
                v40[0] = v148.k;
                v40[1] = arg0[1].V();
                if (Long.class == 0) {
                    // goto LABEL_255;
                }
                if (Long.class == 0) {
                    // goto LABEL_255;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_255;
                }
                v46 = Long.valueOf();
                v40[2] = v46;
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                v47 = Long.valueOf();
                v40[3] = v47;
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                // label LABEL_255:
                v238 = NativeSupport.exceptionOccurred();
                // label LABEL_259:
                v134 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_384;
                }
                if ((NativeSupport.raw(a1, v238, NumberFormatException.class)) == 0) {
                    // goto LABEL_347;
                }
                // label LABEL_261:
                if (((int)(NativeSupport.raw(57336, v404))) != 0) {
                    // goto LABEL_206;
                }
                v242 = Object.lookup();
                return;
                v244 = new Class[3];
                v244[0] = MethodHandles.Lookup.class;
                v244[1] = String.class;
                v244[2] = MethodType.class;
                v251 = MethodType.methodType();
                return;
                v242.findStatic();
                return;
                v256 = new Class[3];
                v256[0] = Object.class;
                v256[1] = Long.TYPE;
                v256[2] = Long.TYPE;
                v265 = MethodType.methodType();
                v267 = new Object[3];
                v267[0] = v242;
                v267[1] = "\u00db";
                v267[2] = v265;
                v404 = InternalUtil.invokeMethodHandle();
                v404 = InternalUtil.spreadOf();
                v231 = NewGlobalRef(v404);
                // goto LABEL_383;
                v51 = v49.method();
                // goto LABEL_57;
                v313 = env;
                if (NullPointerException.class == 0) {
                    v238 = NativeSupport.raw(a1);
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_57:
                if (v20 > 0x4654129502C859FA) {
                    v53 = -(v20 != 0x4654129502C859FB);
                }
                if (v20 <= 0x4654129502C859FB) {
                    if ((v405 != 0) && (arg0[1] == 0)) {
                        // goto LABEL_65;
                    }
                }
                if (arg0[1] != 0) {
                    if (v405 == 0) {
                        // goto LABEL_67;
                    }
                    if (((int)((int)(arg0[1].s()))) != 0) {
                        // label LABEL_66:
                        // label LABEL_67:
                        if (((int)(NativeSupport.raw(57339, v404))) == 0) {
                            v363 = Object.lookup();
                            return;
                            v365 = new Class[3];
                            v365[0] = MethodHandles.Lookup.class;
                            v365[1] = String.class;
                            v365[2] = MethodType.class;
                            v371 = MethodType.methodType();
                            return;
                            v408 = v363.findStatic();
                            return;
                            v376 = new Class[4];
                            v376[0] = Object.class;
                            v376[1] = Object.class;
                            v376[2] = Long.TYPE;
                            v376[3] = Long.TYPE;
                            v386 = MethodType.methodType();
                            v388 = new Object[3];
                            v388[0] = v363;
                            v388[1] = "\u00fc";
                            v388[2] = v386;
                            v404 = InternalUtil.invokeMethodHandle();
                            v404 = InternalUtil.spreadOf();
                            v394 = NewGlobalRef(v404);
                            v404 = sub_46EF4360ED20(a1, 57339, v394);
                        }
                        v59 = new Object[4];
                        v59[0] = self.h;
                        v59[1] = Boolean.valueOf(1);
                        v64 = Long.valueOf();
                        v59[2] = v64;
                        v65 = Long.valueOf();
                        v59[3] = v65;
                        v69 = InternalUtil.invokeSpread();
                        v78 = List.of(self.k, self.h);
                        v79 = List.of(self.k, self.h);
                        v407 = 2;
                        if ((List.of(self.k, self.h)) == 0) {
                            // goto LABEL_418;
                        }
                        v79[0] = /*value unresolved*/ null;
                        v83 = Long.valueOf(List.of(self.k, self.h));
                        List.of(self.k, self.h)[0] = /*value unresolved*/ null;
                        v88 = Integer.valueOf(3);
                        if (3 == 0) {
                            // goto LABEL_418;
                        }
                        3[0] = /*value unresolved*/ null;
                        self.s(3);
                        return;
                        // label LABEL_418:
                        // label LABEL_218:
                        return;
                        return;
                    }
                    // label LABEL_65:
                    // goto LABEL_66;
                    v130 = NativeSupport.exceptionOccurred();
                    v132 = env;
                    if ((NativeSupport.raw(a1, v130, NumberFormatException.class)) == 0) {
                        // goto LABEL_347;
                    }
                    // goto LABEL_354;
                    // goto LABEL_346;
                }
                v327 = env;
                if (NullPointerException.class == 0) {
                    v328 = NativeSupport.raw(a1);
                    // label LABEL_352:
                    v134 = env;
                    if ((NativeSupport.raw(a1, v328, NumberFormatException.class)) == 0) {
                        // goto LABEL_347;
                    }
                    // label LABEL_354:
                    if (((int)(NativeSupport.raw(57337, v404))) == 0) {
                        v331 = Object.lookup();
                        return;
                        v333 = new Class[3];
                        v333[0] = MethodHandles.Lookup.class;
                        v333[1] = String.class;
                        v333[2] = MethodType.class;
                        v340 = MethodType.methodType();
                        return;
                        v331.findStatic();
                        return;
                        v345 = new Class[3];
                        v345[0] = Object.class;
                        v345[1] = Long.TYPE;
                        v345[2] = Long.TYPE;
                        v354 = MethodType.methodType();
                        v356 = new Object[3];
                        v356[0] = v331;
                        v356[1] = "\u00db";
                        v356[2] = v354;
                        v404 = InternalUtil.invokeMethodHandle();
                        v404 = InternalUtil.spreadOf();
                        v231 = NewGlobalRef(v404);
                        // label LABEL_383:
                        v404 = sub_46EF4360ED20(a1, 57337, v231);
                    }
                    // label LABEL_206:
                    v187 = new Object[3];
                    v187[0] = v328;
                    v192 = Long.valueOf();
                    v187[1] = v192;
                    v193 = Long.valueOf();
                    v187[2] = v193;
                    v197 = InternalUtil.invokeSpread();
                    if (v197 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_217;
                    // label LABEL_384:
                    NativeSupport.raw(a1);
                    // goto LABEL_347;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v328 = NativeSupport.exceptionOccurred();
                // goto LABEL_352;
                // goto LABEL_251;
                // goto LABEL_255;
                // label LABEL_251:
                v236 = NativeSupport.exceptionOccurred();
                // goto LABEL_252;
                // goto LABEL_316;
                v236 = NativeSupport.raw(a1);
            } else {
                v236 = NativeSupport.raw(a1);
            }
            // label LABEL_252:
            v132 = env;
            if ((NativeSupport.raw(a1, v236, NumberFormatException.class)) == 0) {
                // goto LABEL_347;
            }
            // goto LABEL_261;
            // label LABEL_346:
            NativeSupport.raw(a1);
            // goto LABEL_347;
        }
        if (((int)(NativeSupport.raw(57329, v411))) != 0) {
            // label LABEL_43:
            // goto LABEL_44;
        }
        v153 = NativeSupport.newString(0);
        v411 = v153.intern();
        v273 = NewGlobalRef(v411);
        v37 = sub_46EF4360ED20(a1, 57329, v273);
        // goto LABEL_43;
        v130 = NativeSupport.exceptionOccurred();
        v132 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_346;
        }
        if ((NativeSupport.raw(a1, v130, NumberFormatException.class)) == 0) {
            // goto LABEL_347;
        }
        // goto LABEL_204;
        // goto LABEL_147;
        v127 = NativeSupport.exceptionOccurred();
        // label LABEL_151:
        v134 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_384;
        }
        if ((NativeSupport.raw(a1, v127, NumberFormatException.class)) == 0) {
            // goto LABEL_347;
        }
        // goto LABEL_153;
    }

    // native EA: 0x46ef36605360  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void J(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x6, CallVoidMethodA x2, ExceptionCheck x184, ExceptionClear x35, ExceptionOccurred x66, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x33, IsInstanceOf x30, NewGlobalRef x17, NewObjectArray x62, NewString x1, NewStringUTF x32, SetObjectArrayElement x190, SetObjectField x1, Throw x11, ThrowNew x19
        return;
    }

    // native EA: 0x46ef3660fdd0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void s(Object[] arg0) {
            byte v11;
            long v15;
            byte v18;
            int v21;
            long v25;
            long v30;
            byte v37;
            long v41;
            long v45;
            long v50;
            long v51;
            long v58;
            long v60;
            long v67;
            long v75;
            long v88;
            long v90;
            long v96;
            long v98;
            long v102;
            long v107;
            long v108;
            long v119;
            long v121;
            long v127;
            long v135;
            long v138;
            long v151;
            long v153;
            long v159;
            long v164;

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
            // goto LABEL_116;
        }
        v15 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_116;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_120;
        }
        v18 = arg0[0] instanceof Integer;
        if (v18 == 0) {
            // label LABEL_121:
            // label LABEL_117:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_116;
        }
        v21 = arg0[0].intValue();
        v25 = bp.n ^ v15;
        return;
        v30 = Long.valueOf(v25 ^ 0x38F3018B7841);
        // [invalid target] v25 ^ 0x38F3018B7841[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_116;
        }
        self.S(v25 ^ 0x38F3018B7841);
        if (self == 0) {
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // label LABEL_120:
            // goto LABEL_117;
        }
        v37 = arg0[2] instanceof List;
        if (v37 == 0) {
            // goto LABEL_121;
        }
        if (self.w == 0) {
            // label LABEL_116:
            // goto LABEL_117;
        }
        self.w.l(bp.Q, arg0[2]);
        if (((int)(NativeSupport.raw(57428, v164))) == 0) {
            v119 = Object.lookup();
            return;
            v121 = new Class[3];
            v121[0] = MethodHandles.Lookup.class;
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v127 = MethodType.methodType();
            return;
            v119.findStatic();
            v135 = new Class[4];
            v138 = env;
            NativeSupport.raw(a1, v135, 0, Object.class);
            v135[1] = Integer.TYPE;
            v135[2] = Long.TYPE;
            v135[3] = Long.TYPE;
            v151 = MethodType.methodType();
            v153 = new Object[3];
            v153[0] = v119;
            v153[1] = "\u00fc";
            v153[2] = v151;
            v164 = InternalUtil.invokeMethodHandle();
            v164 = InternalUtil.spreadOf();
            v159 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(a1, 57428, v159);
        }
        v41 = new Object[4];
        v41[0] = self.K;
        v45 = Integer.valueOf();
        v41[1] = v45;
        v50 = Long.valueOf();
        v41[2] = v50;
        v51 = Long.valueOf();
        v41[3] = v51;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(57431, v164))) == 0) {
            v58 = Object.lookup();
            return;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v67 = MethodType.methodType();
            return;
            v58.findStatic();
            v75 = new Class[4];
            v75[0] = Object.class;
            v75[1] = Integer.TYPE;
            v75[2] = Long.TYPE;
            v75[3] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v58;
            v90[1] = "\u00fc";
            v90[2] = v88;
            v164 = InternalUtil.invokeMethodHandle();
            v164 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(a1, 57431, v96);
        }
        v98 = new Object[4];
        v98[0] = self.u;
        v102 = Integer.valueOf();
        v98[1] = v102;
        v107 = Long.valueOf();
        v98[2] = v107;
        v108 = Long.valueOf();
        v98[3] = v108;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36611bd0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void a(Object[] arg0) {
            byte v8;
            long v15;
            long v18;
            byte v21;
            long v30;
            long v35;
            long v36;
            long v49;
            long v51;
            long v58;
            long v66;
            long v76;
            long v78;
            long v84;
            long v87;
            long v89;
            long v90;
            long v91;
            long v92;

        v90 = 0;
        if (arg0 == 0) {
            // goto LABEL_47;
        }
        if (arg0.length <= 0) {
            // goto LABEL_47;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_47:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_49;
        }
        v89 = arg0[0].longValue();
        v15 = bp.n ^ v89;
        if (self == 0) {
        }
        v18 = new CPO();
        if (v18 == 0) {
            return;
        }
        v92 = 1;
        if ((((int)v92) >= arg0.length) || (((int)v92) < 0)) {
            // goto LABEL_56;
        }
        v91 = arg0[v92];
        v21 = v91 instanceof Integer;
        if (v21 == 0) {
            // label LABEL_58:
            // label LABEL_50:
            return;
        }
        if (v91 == 0) {
            // goto LABEL_49;
        }
        v91 = v91.intValue();
        if ((2 >= arg0.length) || (2 < 0)) {
            // label LABEL_56:
            // goto LABEL_50;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_58;
        }
        if (arg0[2] == 0) {
            // goto LABEL_49;
        }
        v92 = arg0[2].intValue();
        if (v18 == 0) {
            // label LABEL_49:
            // goto LABEL_50;
        }
        super.<init>(v91);
        if (((int)(NativeSupport.raw(57433, v87))) == 0) {
            v49 = Object.lookup();
            return;
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v58 = MethodType.methodType();
            return;
            v49.findStatic();
            v66 = new Class[4];
            v66[0] = Object.class;
            v66[1] = Object.class;
            v66[2] = Long.TYPE;
            v66[3] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v49;
            v78[1] = "\u00fc";
            v78[2] = v76;
            v87 = InternalUtil.invokeMethodHandle();
            v87 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(env, 57433, v84);
        }
        v30 = new Object[4];
        v30[0] = self.T;
        v30[1] = v18;
        v35 = Long.valueOf();
        v30[2] = v35;
        v36 = Long.valueOf();
        v30[3] = v36;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36612af0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void K(Object[] arg0) {
            byte v7;
            long v14;
            long v17;
            long v22;
            long v23;
            long v27;
            long v34;
            long v36;
            long v38;
            long v43;
            long v44;
            long v48;
            long v50;
            long v55;
            long v56;
            long v60;
            long v68;
            long v70;
            long v77;
            long v85;
            long v93;
            long v95;
            long v101;
            long v103;
            long v105;
            long v106;
            long v108;
            long v110;
            long v112;
            long v117;
            long v118;
            long v122;
            long v125;
            long v127;
            long v134;
            long v139;
            long v148;
            long v150;
            long v156;
            long v160;
            long v161;
            long v167;
            long v168;
            long v173;
            long v174;
            long v176;
            long v179;
            long v181;
            long v188;
            long v193;
            long v196;
            long v204;
            long v206;
            long v212;
            long v215;
            long v216;
            long v223;
            long v225;
            long v231;
            long v233;
            long v234;
            long v241;
            long v244;
            long v246;
            long v252;
            long v253;
            long v255;
            long v256;
            long v260;
            long v264;
            long v268;
            long v269;
            long v272;
            long v273;
            long v279;
            long v280;
            long v284;
            long v286;
            long v287;
            long v289;
            long v291;
            long v292;
            long v295;
            long v299;
            long v301;
            long v306;
            long v307;
            long v312;
            long v314;
            long v317;
            long v319;
            long v325;
            long v327;
            long v329;
            long v335;
            long v340;
            long v349;
            long v351;
            long v355;
            long v357;
            long v359;
            long v362;
            long v364;
            long v371;
            long v376;
            long v385;
            long v387;
            long v399;
            long v401;
            long v402;
            long v408;
            long v410;
            long v416;
            long v418;
            long v425;
            long v428;
            long v430;
            long v436;
            long v438;
            long v439;
            long v445;
            long v446;
            long v451;
            long v452;
            long v454;
            long v456;
            long v463;
            long v465;
            long v469;
            long v473;
            long v474;
            long v478;
            long v480;
            long v482;
            long v488;
            long v489;
            long v490;
            long v492;
            long v493;
            long v496;
            long v499;
            long v501;
            long v502;
            long v505;
            long v509;
            long v511;
            long v517;
            long v518;
            long v523;
            long v525;
            long v528;
            long v530;
            long v536;
            long v537;
            long v539;
            long v541;
            long v547;
            long v548;
            long v552;
            long v557;
            long v559;
            long v566;
            long v571;
            long v584;
            long v586;
            long v592;
            long v594;
            long v598;
            long v603;
            long v604;
            long v608;
            long v610;
            long v612;
            long v619;
            long v627;
            long v637;
            long v639;
            long v645;
            long v647;
            long v652;
            long v653;
            long v658;
            long v661;
            long v663;
            long v670;
            long v675;
            long v684;
            long v686;
            long v692;
            long v694;
            long v699;
            long v700;
            long v704;
            long v711;
            long v715;
            long v717;
            long v726;
            long v727;
            long v728;
            long v729;
            long v733;
            long v734;

        v729 = 0;
        if (arg0 == 0) {
            // goto LABEL_70;
        }
        if (arg0.length <= 0) {
            // goto LABEL_70;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_70:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_123;
        }
        v728 = arg0[0].longValue();
        v14 = bp.n ^ v728;
        if (((int)(NativeSupport.raw(57436, v726))) == 0) {
            v68 = Object.lookup();
            return;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v68.findStatic();
            v85 = new Class[2];
            v85[0] = Long.TYPE;
            v85[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v68;
            v95[1] = "\u00db";
            v95[2] = v93;
            v726 = InternalUtil.invokeMethodHandle();
            v726 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v726);
            v726 = sub_46EF4360ED20(a1, 57436, v101);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v727 = v27.intValue();
        if (self == 0) {
        }
        if (self.E == 0) {
            // goto LABEL_123;
        }
        v728 = self.E.q();
        v728 = CFi.E(v728);
        if (self == 0) {
            v105 = env;
            if (NullPointerException.class == 0) {
                v103 = NativeSupport.raw(a1);
                // goto LABEL_109;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
        }
        v103 = NativeSupport.exceptionOccurred();
        // label LABEL_109:
        v110 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_374;
        }
        if ((NativeSupport.raw(a1, v103, NumberFormatException.class)) == 0) {
            // goto LABEL_671;
        }
        // goto LABEL_111;
        v727 = NativeSupport.getField(self, v34);
        if (NativeSupport.hasException()) {
            // label LABEL_105:
            v106 = NativeSupport.exceptionOccurred();
            v108 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_670;
            }
            if ((NativeSupport.raw(a1, v106, NumberFormatException.class)) == 0) {
                // goto LABEL_671;
            }
            // label LABEL_111:
            if (((int)(NativeSupport.raw(57439, v726))) == 0) {
                v125 = Object.lookup();
                return;
                v127 = new Class[3];
                v127[0] = MethodHandles.Lookup.class;
                v127[1] = String.class;
                v127[2] = MethodType.class;
                v134 = MethodType.methodType();
                return;
                v125.findStatic();
                return;
                v139 = new Class[3];
                v139[0] = Object.class;
                v139[1] = Long.TYPE;
                v139[2] = Long.TYPE;
                v148 = MethodType.methodType();
                v150 = new Object[3];
                v150[0] = v125;
                v150[1] = "\u00db";
                v150[2] = v148;
                v726 = InternalUtil.invokeMethodHandle();
                v726 = InternalUtil.spreadOf();
                v156 = NewGlobalRef(v726);
                // goto LABEL_373;
            }
            // label LABEL_112:
            v112 = new Object[3];
            v112[0] = v106;
            v117 = Long.valueOf();
            v112[1] = v117;
            v118 = Long.valueOf();
            v112[2] = v118;
            v122 = InternalUtil.invokeSpread();
            if (v122 != 0) {
                // label LABEL_122:
                Throw();
                return;
            }
            // goto LABEL_123;
            return;
        }
        if (v728 == 0) {
            // goto LABEL_155;
        }
        v36 = new mt();
        if (v36 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(57440, v726))) == 0) {
            v179 = Object.lookup();
            return;
            v181 = new Class[3];
            v181[0] = MethodHandles.Lookup.class;
            v181[1] = String.class;
            v181[2] = MethodType.class;
            v188 = MethodType.methodType();
            return;
            v179.findStatic();
            return;
            v193 = new Class[3];
            v196 = env;
            NativeSupport.raw(a1, v193, 0, Object.class);
            v193[1] = Long.TYPE;
            v193[2] = Long.TYPE;
            v204 = MethodType.methodType();
            v206 = new Object[3];
            v206[0] = v179;
            v206[1] = "\u00db";
            v206[2] = v204;
            v726 = InternalUtil.invokeMethodHandle();
            v726 = InternalUtil.spreadOf();
            v212 = NewGlobalRef(v726);
            v726 = sub_46EF4360ED20(a1, 57440, v212);
        }
        v38 = new Object[3];
        v38[0] = v728;
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        v48 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(57442, v726))) == 0) {
            v327 = Object.lookup();
            return;
            v329 = new Class[3];
            v329[0] = MethodHandles.Lookup.class;
            v329[1] = String.class;
            v329[2] = MethodType.class;
            v335 = MethodType.methodType();
            return;
            v734 = v327.findStatic();
            return;
            v340 = new Class[3];
            v340[0] = Object.class;
            v340[1] = Long.TYPE;
            v340[2] = Long.TYPE;
            v349 = MethodType.methodType();
            v351 = new Object[3];
            v351[0] = v327;
            v351[1] = "\u00fc";
            v351[2] = v349;
            v726 = InternalUtil.invokeMethodHandle();
            v726 = InternalUtil.spreadOf();
            v355 = NewGlobalRef(v726);
            v726 = sub_46EF4360ED20(a1, 57442, v355);
        }
        v50 = new Object[3];
        v50[0] = v48;
        v55 = Long.valueOf();
        v50[1] = v55;
        v56 = Long.valueOf();
        v50[2] = v56;
        v60 = InternalUtil.invokeSpread();
        if (v36 == 0) {
            // label LABEL_123:
            return;
        }
        super.<init>(v60);
        // label LABEL_155:
        if (((int)(NativeSupport.raw(57443, v726))) != 0) {
            // goto LABEL_156;
        }
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        if (lookup == 0) {
            // goto LABEL_170;
        }
        v176 = Object.lookup();
        // goto LABEL_170;
        v215 = env;
        if (Class.class == 0) {
            // goto LABEL_231;
        }
        v216 = NativeSupport.raw(a1, 3, Class.class, 0);
        v215 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_231;
        }
        NativeSupport.raw(a1, v216, 0, MethodHandles.Lookup.class);
        v215 = env;
        if (String.class == 0) {
            // goto LABEL_231;
        }
        NativeSupport.raw(a1, v216, 1, String.class);
        v215 = env;
        if (MethodType.class == 0) {
            // goto LABEL_231;
        }
        NativeSupport.raw(a1, v216, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_170;
        }
        v223 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        // goto LABEL_170;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_170;
        }
        v225 = env;
        if (self.findStatic == 0) {
            v174 = NativeSupport.raw(a1);
            // goto LABEL_171;
        }
        NativeSupport.raw(a1, "d");
        v176.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (Void.class == 0) {
            // goto LABEL_170;
        }
        v231 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_377;
        }
        v734 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v215 = env;
        // label LABEL_231:
        v174 = NativeSupport.raw(a1);
        // goto LABEL_171;
        NativeSupport.raw(a1, v233, 0, v234);
        v233[1] = v234;
        if (Long.class == 0) {
            // label LABEL_170:
            v174 = NativeSupport.exceptionOccurred();
            // goto LABEL_171;
        }
        v231 = env;
        if (Long.TYPE == 0) {
            // label LABEL_377:
            v174 = NativeSupport.raw(a1);
            // label LABEL_171:
            v108 = env;
            if ((NativeSupport.raw(a1, v174, NumberFormatException.class)) == 0) {
                // goto LABEL_671;
            }
            // goto LABEL_258;
            // label LABEL_670:
            NativeSupport.raw(a1);
            // goto LABEL_671;
        }
        v241 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v233[2] = v241;
        v233[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_170;
        }
        v244 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v215 = env;
        if (Object.class == 0) {
            // goto LABEL_231;
        }
        v246 = NativeSupport.raw(a1, 3, Object.class, 0, v233, v223);
        v246[0] = v176;
        v246[1] = "\u00fc";
        v246[2] = v244;
        if (InternalUtil.class == 0) {
            // goto LABEL_170;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_170;
        }
        v726 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_170;
        }
        v726 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v252 = NewGlobalRef(v726);
        v726 = sub_46EF4360ED20(a1, 57443, v252);
        // label LABEL_156:
        v160 = env;
        if (Object.class == 0) {
            v106 = NativeSupport.raw(a1);
            v110 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_374;
            }
            if ((NativeSupport.raw(a1, v106, NumberFormatException.class)) == 0) {
                // goto LABEL_671;
            }
            // label LABEL_258:
            if (((int)(NativeSupport.raw(57445, v726))) != 0) {
                // goto LABEL_259;
            }
            if (Object.class == 0) {
                // goto LABEL_340;
            }
            if (lookup == 0) {
                // goto LABEL_340;
            }
            v286 = Object.lookup();
            v291 = env;
            if (Class.class == 0) {
                // goto LABEL_305;
            }
            v292 = NativeSupport.raw(a1, 3, Class.class, 0);
            v291 = env;
            // label LABEL_305:
            v287 = NativeSupport.raw(a1);
            // goto LABEL_276;
            NativeSupport.raw(a1, v292, 2, v295);
            v299 = Object.methodType();
            v301 = env;
            v711 = NativeSupport.raw(a1, "d");
            v286.findStatic();
            v306 = env;
            v307 = NativeSupport.raw(a1, 3, Class.class, 0, v711, v299, MethodHandles.Lookup.class);
            v306 = env;
            NativeSupport.raw(a1, v307, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_304;
            }
            v312 = env;
            if (Long.TYPE == 0) {
                v325 = NativeSupport.raw(a1);
                // label LABEL_379:
                if ((v325 instanceof NumberFormatException) != 0) {
                    // label LABEL_344:
                    if (((int)(NativeSupport.raw(57448, v726))) == 0) {
                        v362 = Object.lookup();
                        return;
                        v364 = new Class[3];
                        v364[0] = MethodHandles.Lookup.class;
                        v364[1] = String.class;
                        v364[2] = MethodType.class;
                        v371 = MethodType.methodType();
                        return;
                        v362.findStatic();
                        return;
                        v376 = new Class[3];
                        v376[0] = Object.class;
                        v376[1] = Long.TYPE;
                        v376[2] = Long.TYPE;
                        v385 = MethodType.methodType();
                        v387 = new Object[3];
                        v387[0] = v362;
                        v387[1] = "\u00db";
                        v387[2] = v385;
                        v726 = InternalUtil.invokeMethodHandle();
                        v726 = InternalUtil.spreadOf();
                        v156 = NewGlobalRef(v726);
                        // label LABEL_373:
                        v726 = sub_46EF4360ED20(a1, 57448, v156);
                        // goto LABEL_112;
                    }
                    // goto LABEL_112;
                }
                // label LABEL_522:
                Throw(v325);
                return;
            }
            v314 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v307[1] = v314;
            v307[2] = Long.TYPE;
            // label LABEL_304:
            // goto LABEL_379;
            v306 = env;
            v319 = NativeSupport.raw(a1, 3, Object.class, 0, v307);
            v319[0] = v286;
            v319[1] = "\u00db";
            v319[2] = v317;
            v726 = InternalUtil.invokeMethodHandle();
            v726 = InternalUtil.spreadOf();
            v489 = NewGlobalRef(v726);
            v726 = sub_46EF4360ED20(a1, 57445, v489);
            // label LABEL_259:
            v272 = env;
            if (Object.class == 0) {
                v289 = NativeSupport.raw(a1);
                // goto LABEL_341;
            }
            v273 = NativeSupport.raw(a1, 3, Object.class, 0);
            v273[0] = v325;
            v279 = Long.valueOf();
            v273[1] = v279;
            v280 = Long.valueOf();
            v273[2] = v280;
            v284 = InternalUtil.invokeSpread();
            if (v284 != 0) {
                Throw();
            } else {
                v359 = env;
                if (NullPointerException.class == 0) {
                    v289 = NativeSupport.raw(a1);
                    // label LABEL_341:
                    v110 = env;
                    if ((NativeSupport.raw(a1, v289, NumberFormatException.class)) == 0) {
                        // goto LABEL_671;
                    }
                    // goto LABEL_343;
                    // label LABEL_374:
                    NativeSupport.raw(a1);
                    // goto LABEL_671;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_340:
            v289 = NativeSupport.exceptionOccurred();
            // goto LABEL_341;
            // goto LABEL_304;
            v325 = NativeSupport.raw(a1);
            // goto LABEL_379;
            // goto LABEL_513;
            // goto LABEL_275;
            v287 = NativeSupport.raw(a1);
            // label LABEL_276:
            v108 = env;
            if ((NativeSupport.raw(a1, v287, NumberFormatException.class)) == 0) {
                // goto LABEL_671;
            }
            // goto LABEL_343;
            // goto LABEL_670;
            // label LABEL_275:
            v287 = NativeSupport.exceptionOccurred();
            // goto LABEL_276;
        }
        v161 = NativeSupport.raw(a1, 4, Object.class, 0);
        v161[0] = v284;
        v161[1] = 0x2FFD4B1999E84479;
        if (Long.class == 0) {
            // goto LABEL_255;
        }
        if (Long.class == 0) {
            // goto LABEL_255;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_255;
        }
        v167 = Long.valueOf();
        v161[2] = v167;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v168 = Long.valueOf();
        v161[3] = v168;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_255;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_255;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_255;
        }
        InternalUtil.invokeSpread();
        v173 = env;
        if (NativeSupport.hasException()) {
            v174 = NativeSupport.raw(a1);
            // goto LABEL_171;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_170;
        }
        if (NumberFormatException.class == 0) {
            v357 = env;
            if (NullPointerException.class == 0) {
                v269 = NativeSupport.raw(a1);
                // goto LABEL_256;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_170;
            }
        }
        // label LABEL_255:
        v269 = NativeSupport.exceptionOccurred();
        // label LABEL_256:
        v108 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_670;
        }
        if ((NativeSupport.raw(a1, v269, NumberFormatException.class)) != 0) {
            // goto LABEL_258;
        }
        // goto LABEL_671;
        v727 = NativeSupport.getField(NumberFormatException.class, v253);
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v729 = v727;
        if ((v727 != 0) || (v728 != 0)) {
            v728 = CFi.Y(v728);
            // goto LABEL_385;
        }
        v728 = 32015;
        v729 = v14 ^ 0xB36A217E7C36E5E;
        if (((int)(NativeSupport.raw(57446, v726))) != 0) {
            // goto LABEL_240;
        }
        if (Object.class == 0) {
            // goto LABEL_454;
        }
        if (lookup == 0) {
            // goto LABEL_454;
        }
        v454 = Object.lookup();
        // goto LABEL_454;
        v255 = env;
        if (Class.class == 0) {
            // goto LABEL_455;
        }
        v456 = NativeSupport.raw(a1, 3, Class.class, 0);
        v255 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_455;
        }
        NativeSupport.raw(a1, v456, 0, MethodHandles.Lookup.class);
        v255 = env;
        if (String.class == 0) {
            // goto LABEL_455;
        }
        NativeSupport.raw(a1, v456, 1, String.class);
        v255 = env;
        if (MethodType.class == 0) {
            // goto LABEL_455;
        }
        NativeSupport.raw(a1, v456, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_454;
        }
        v463 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        // goto LABEL_454;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_454;
        }
        v465 = env;
        if (self.findStatic == 0) {
            v488 = NativeSupport.raw(a1);
            // goto LABEL_475;
        }
        v715 = NativeSupport.raw(a1, "a");
        v734 = v454.findStatic();
        // goto LABEL_454;
        v255 = env;
        if (Class.class == 0) {
            // goto LABEL_455;
        }
        v469 = NativeSupport.raw(a1, 2, Class.class, 0, v715, v463, MethodHandles.Lookup.class);
        if (Integer.class == 0) {
            // goto LABEL_454;
        }
        v473 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_474:
            v488 = NativeSupport.raw(a1);
            // label LABEL_475:
            v108 = env;
            if ((NativeSupport.raw(a1, v488, NumberFormatException.class)) == 0) {
                // goto LABEL_671;
            }
            // label LABEL_343:
            // goto LABEL_344;
            // goto LABEL_670;
        }
        v474 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v469[0] = v474;
        if (Long.class == 0) {
            // label LABEL_454:
            v488 = NativeSupport.exceptionOccurred();
            // goto LABEL_475;
        }
        v473 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_474;
        }
        v478 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v469[1] = v478;
        if (MethodType.class == 0) {
            // goto LABEL_454;
        }
        v480 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        v255 = env;
        if (Object.class == 0) {
            // goto LABEL_455;
        }
        v482 = NativeSupport.raw(a1, 3, Object.class, 0, v469);
        v482[0] = v454;
        v482[1] = aBxes;
        v482[2] = v480;
        if (InternalUtil.class == 0) {
            // goto LABEL_454;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_454;
        }
        v726 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_454;
        }
        v726 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        v496 = NewGlobalRef(v726);
        v726 = sub_46EF4360ED20(a1, 57446, v496);
        // label LABEL_240:
        v255 = env;
        if (Object.class == 0) {
            // label LABEL_455:
            v488 = NativeSupport.raw(a1);
            // goto LABEL_475;
        }
        v256 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_454;
        }
        if (Integer.class == 0) {
            // goto LABEL_454;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_454;
        }
        v260 = Integer.valueOf();
        v256[0] = v260;
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        if (Long.class == 0) {
            // goto LABEL_454;
        }
        if (Long.class == 0) {
            // goto LABEL_454;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_454;
        }
        v264 = Long.valueOf();
        v256[1] = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_454;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_454;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_454;
        }
        v268 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        // label LABEL_385:
        if (((int)(NativeSupport.raw(57449, v726))) != 0) {
            // goto LABEL_415;
        }
        if (Object.class == 0) {
            // goto LABEL_469;
        }
        if (lookup == 0) {
            // goto LABEL_469;
        }
        v399 = Object.lookup();
        // goto LABEL_469;
        v401 = env;
        if (Class.class == 0) {
            // goto LABEL_458;
        }
        v402 = NativeSupport.raw(a1, 3, Class.class, 0);
        v401 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_458;
        }
        NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
        v401 = env;
        if (String.class == 0) {
            // goto LABEL_458;
        }
        NativeSupport.raw(a1, v402, 1, String.class);
        v401 = env;
        if (MethodType.class == 0) {
            // goto LABEL_458;
        }
        NativeSupport.raw(a1, v402, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_469;
        }
        v408 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_469;
        }
        // goto LABEL_469;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_469;
        }
        v410 = env;
        if (self.findStatic == 0) {
            v452 = NativeSupport.raw(a1);
            // goto LABEL_470;
        }
        NativeSupport.raw(a1, "d");
        v734 = v399.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_469;
        }
        if (Void.class == 0) {
            // goto LABEL_469;
        }
        v416 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_457;
        }
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v401 = env;
        if (Class.class == 0) {
            // goto LABEL_458;
        }
        v418 = NativeSupport.raw(a1, 4, Class.class, 0);
        v401 = env;
        if (Object.class == 0) {
            // goto LABEL_458;
        }
        NativeSupport.raw(a1, v418, 0, Object.class);
        v418[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_469;
        }
        v416 = env;
        if (Long.TYPE == 0) {
            // label LABEL_457:
            v452 = NativeSupport.raw(a1);
            // goto LABEL_470;
        }
        v425 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v418[2] = v425;
        v418[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_469;
        }
        v428 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_469;
        }
        v401 = env;
        if (Object.class == 0) {
            // label LABEL_458:
            v452 = NativeSupport.raw(a1);
            // goto LABEL_470;
        }
        v430 = NativeSupport.raw(a1, 3, Object.class, 0, v418, v408);
        v430[0] = v399;
        v430[1] = "\u00fc";
        v430[2] = v428;
        if (InternalUtil.class == 0) {
            // goto LABEL_469;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_469;
        }
        v726 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_469;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_469;
        }
        v726 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_469;
        }
        v436 = NewGlobalRef(v726);
        v726 = sub_46EF4360ED20(a1, 57449, v436);
        // label LABEL_415:
        v438 = env;
        if (Object.class == 0) {
            v490 = NativeSupport.raw(a1);
            // goto LABEL_482;
        }
        v439 = NativeSupport.raw(a1, 4, Object.class, 0, v256);
        v439[0] = v488;
        v439[1] = v268;
        if (Long.class == 0) {
            // goto LABEL_481;
        }
        if (Long.class == 0) {
            // goto LABEL_481;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_481;
        }
        v445 = Long.valueOf();
        v439[2] = v445;
        if (NativeSupport.hasException()) {
            // goto LABEL_469;
        }
        v446 = Long.valueOf();
        v439[3] = v446;
        if (NativeSupport.hasException()) {
            // goto LABEL_469;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_481;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_481;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_481;
        }
        InternalUtil.invokeSpread();
        v451 = env;
        if (NativeSupport.hasException()) {
            v452 = NativeSupport.raw(a1);
            // label LABEL_470:
            v108 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_670;
            }
            if ((NativeSupport.raw(a1, v452, NumberFormatException.class)) == 0) {
                // goto LABEL_671;
            }
            // goto LABEL_484;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_469;
        }
        if (NumberFormatException.class == 0) {
            v492 = env;
            if (NullPointerException.class == 0) {
                v490 = NativeSupport.raw(a1);
                // goto LABEL_482;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_469:
                v452 = NativeSupport.exceptionOccurred();
                // goto LABEL_470;
            }
        }
        // label LABEL_481:
        v490 = NativeSupport.exceptionOccurred();
        // label LABEL_482:
        v108 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_670;
        }
        if ((NativeSupport.raw(a1, v490, NumberFormatException.class)) != 0) {
            // label LABEL_484:
            if (((int)(NativeSupport.raw(57452, v726))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_625;
                }
                if (lookup == 0) {
                    // goto LABEL_625;
                }
                v499 = Object.lookup();
                // goto LABEL_625;
                v501 = env;
                if (Class.class == 0) {
                    // goto LABEL_622;
                }
                v502 = NativeSupport.raw(a1, 3, Class.class, 0);
                v501 = env;
                // label LABEL_622:
                v537 = NativeSupport.raw(a1);
                // goto LABEL_627;
                NativeSupport.raw(a1, v502, 2, v505);
                if (methodType == 0) {
                    // goto LABEL_625;
                }
                v509 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_625;
                }
                // goto LABEL_625;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_625;
                }
                v511 = env;
                if (self.findStatic == 0) {
                    v537 = NativeSupport.raw(a1);
                    // label LABEL_627:
                    v108 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_670;
                    }
                    if ((NativeSupport.raw(a1, v537, NumberFormatException.class)) == 0) {
                        // goto LABEL_671;
                    }
                    // goto LABEL_630;
                }
                v717 = NativeSupport.raw(a1, "d");
                v733 = v499.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_625:
                    v537 = NativeSupport.exceptionOccurred();
                    // goto LABEL_627;
                }
                if (NumberFormatException.class == 0) {
                    // label LABEL_513:
                    v106 = NativeSupport.exceptionOccurred();
                    // goto LABEL_671;
                }
                v517 = env;
                if (Class.class == 0) {
                    // goto LABEL_519;
                }
                v518 = NativeSupport.raw(a1, 3, Class.class, 0, v717, v509, MethodHandles.Lookup.class);
                v517 = env;
                if (Object.class == 0) {
                    // goto LABEL_519;
                }
                NativeSupport.raw(a1, v518, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_512;
                }
                v523 = env;
                if (Long.TYPE == 0) {
                    v536 = NativeSupport.raw(a1);
                    // goto LABEL_520;
                }
                v525 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v518[1] = v525;
                v518[2] = Long.TYPE;
                // label LABEL_512:
                // label LABEL_520:
                if ((v536 instanceof NumberFormatException) == 0) {
                    // goto LABEL_522;
                }
                // label LABEL_630:
                if (((int)(NativeSupport.raw(57455, v726))) == 0) {
                    v661 = Object.lookup();
                    return;
                    v663 = new Class[3];
                    v663[0] = MethodHandles.Lookup.class;
                    v663[1] = String.class;
                    v663[2] = MethodType.class;
                    v670 = MethodType.methodType();
                    return;
                    v661.findStatic();
                    return;
                    v675 = new Class[3];
                    v675[0] = Object.class;
                    v675[1] = Long.TYPE;
                    v675[2] = Long.TYPE;
                    v684 = MethodType.methodType();
                    v686 = new Object[3];
                    v686[0] = v661;
                    v686[1] = "\u00db";
                    v686[2] = v684;
                    v726 = InternalUtil.invokeMethodHandle();
                    v726 = InternalUtil.spreadOf();
                    v692 = NewGlobalRef(v726);
                    v726 = sub_46EF4360ED20(a1, 57455, v692);
                }
                v694 = new Object[3];
                v694[0] = v536;
                v699 = Long.valueOf();
                v694[1] = v699;
                v700 = Long.valueOf();
                v694[2] = v700;
                v704 = InternalUtil.invokeSpread();
                if (v704 != 0) {
                    // goto LABEL_122;
                }
                return;
                v517 = env;
                if (Object.class == 0) {
                    // label LABEL_519:
                    v536 = NativeSupport.raw(a1);
                    // goto LABEL_520;
                }
                v530 = NativeSupport.raw(a1, 3, Object.class, 0, v518);
                v530[0] = v499;
                v530[1] = "\u00db";
                v530[2] = v528;
                if (InternalUtil.class == 0) {
                    // goto LABEL_512;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_512;
                }
                v726 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_512;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_512;
                }
                v726 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_512;
                }
                v539 = NewGlobalRef(v726);
                v726 = sub_46EF4360ED20(a1, 57452, v539);
            }
            v501 = env;
            v541 = NativeSupport.raw(a1, 3, Object.class, 0);
            v541[0] = v704;
            v547 = Long.valueOf();
            v541[1] = v547;
            v548 = Long.valueOf();
            v541[2] = v548;
            v552 = InternalUtil.invokeSpread();
            if (v552 != 0) {
                Throw();
            } else {
                v658 = env;
                if (NullPointerException.class == 0) {
                    v537 = NativeSupport.raw(a1);
                    // goto LABEL_627;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_625;
            // goto LABEL_622;
        }
        // label LABEL_671:
        Throw(v106);
        return;
        v727 = NativeSupport.getField(v552, v493);
        if (NativeSupport.hasException()) {
            // goto LABEL_469;
        }
        v729 = v727;
        if ((v727 != 0) || (v728 != 0)) {
            v728 = CFi.q(v728);
            if (((int)(NativeSupport.raw(57456, v726))) == 0) {
                v557 = Object.lookup();
                return;
                v559 = new Class[3];
                v559[0] = MethodHandles.Lookup.class;
                v559[1] = String.class;
                v559[2] = MethodType.class;
                v566 = MethodType.methodType();
                return;
                v733 = v557.findStatic();
                return;
                v571 = new Class[4];
                v571[0] = Object.class;
                v571[1] = Double.TYPE;
                v571[2] = Long.TYPE;
                v571[3] = Long.TYPE;
                v584 = MethodType.methodType();
                v586 = new Object[3];
                v586[0] = v557;
                v586[1] = "\u00fc";
                v586[2] = v584;
                v726 = InternalUtil.invokeMethodHandle();
                v726 = InternalUtil.spreadOf();
                v592 = NewGlobalRef(v726);
                v726 = sub_46EF4360ED20(a1, 57456, v592);
            }
            v594 = new Object[4];
            v594[0] = v728;
            v598 = Double.valueOf();
            v594[1] = v598;
            v603 = Long.valueOf();
            v594[2] = v603;
            v604 = Long.valueOf();
            v594[3] = v604;
            v608 = InternalUtil.invokeSpread();
        }
        if (((int)(NativeSupport.raw(57457, v726))) == 0) {
            v610 = Object.lookup();
            return;
            v612 = new Class[3];
            v612[0] = MethodHandles.Lookup.class;
            v612[1] = String.class;
            v612[2] = MethodType.class;
            v619 = MethodType.methodType();
            return;
            v610.findStatic();
            v627 = new Class[4];
            v627[0] = Object.class;
            v627[1] = Object.class;
            v627[2] = Long.TYPE;
            v627[3] = Long.TYPE;
            v637 = MethodType.methodType();
            v639 = new Object[3];
            v639[0] = v610;
            v639[1] = "\u00fc";
            v639[2] = v637;
            v726 = InternalUtil.invokeMethodHandle();
            v726 = InternalUtil.spreadOf();
            v645 = NewGlobalRef(v726);
            v726 = sub_46EF4360ED20(a1, 57457, v645);
        }
        v647 = new Object[4];
        v647[0] = v727;
        v647[1] = 0;
        v652 = Long.valueOf();
        v647[2] = v652;
        v653 = Long.valueOf();
        v647[3] = v653;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3661ad20  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void p(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            int v38;
            int v46;
            long v53;
            long v54;
            int v58;
            long v62;
            long v65;
            long v67;
            long v68;
            long v71;
            long v75;
            long v77;
            long v81;
            long v85;
            long v86;
            long v90;
            long v92;
            long v94;
            long v100;
            long v102;
            long v106;
            long v110;
            long v115;
            long v116;
            long v118;
            long v120;
            long v123;
            long v133;
            long v139;
            long v141;
            long v144;
            long v150;
            long v152;
            long v156;
            int v161;
            long v169;
            long v171;
            long v174;
            long v179;
            long v186;
            long v192;
            long v195;
            long v197;
            long v203;
            long v205;
            long v208;
            byte v209;
            long v211;
            long v212;
            long v214;
            byte v216;
            long v219;
            long v223;
            long v225;
            long v230;
            long v231;
            long v240;
            long v242;
            long v244;
            long v247;
            long v248;
            long v254;
            long v255;
            long v259;
            long v261;
            long v262;
            long v266;
            long v282;
            long v283;
            int v286;
            long v290;
            int v299;
            long v304;
            long v311;
            long v313;
            long v319;
            long v320;
            long v325;
            long v327;
            long v330;
            long v332;
            long v338;
            long v340;
            long v342;
            long v347;
            long v348;
            long v352;
            long v353;
            long v356;
            long v358;
            long v365;
            long v370;
            long v379;
            long v381;
            long v387;
            long v390;
            long v395;
            long v397;
            int v406;
            long v408;
            long v411;
            long v414;
            long v422;
            long v426;
            long v430;
            long v436;
            long v440;
            long v446;
            long v456;
            long v466;
            long v468;
            long v472;
            long v474;
            long v487;
            int v499;
            long v501;
            long v502;
            long v504;
            long v506;
            long v508;
            long v516;
            long v522;
            long v526;
            long v532;
            long v534;
            long v538;
            long v540;
            long v542;
            long v549;
            long v557;
            long v567;
            long v569;
            long v573;
            long v575;
            long v580;
            long v581;
            long v585;
            long v587;
            long v590;
            long v594;
            long v596;
            long v603;
            long v608;
            long v617;
            long v619;
            long v625;
            long v627;
            long v632;
            long v633;
            long v637;
            long v639;
            long v643;
            long v646;
            long v648;
            long v650;
            long v653;
            long v664;
            long v665;
            long v666;
            long v667;
            long v668;
            long v669;
            long v670;
            long v671;
            long v672;
            long v673;
            long v674;
            long v675;
            long v676;
            long v678;
            long v679;
            long v680;
            long v681;
            long v700;

        v667 = 0;
        if (arg0 == 0) {
            // goto LABEL_395;
        }
        if (arg0.length <= 0) {
            // goto LABEL_396;
        }
        if (Long.class == 0) {
            // goto LABEL_398;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_188:
            // goto LABEL_396;
        }
        if (Long.class == 0) {
            // goto LABEL_398;
        }
        if (self.longValue == 0) {
            // goto LABEL_398;
        }
        if (arg0[0] == 0) {
            // goto LABEL_395;
        }
        v666 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        if (bp.class == 0) {
            // goto LABEL_398;
        }
        if (bp.n == 0) {
            // goto LABEL_398;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        v15 = bp.n ^ v666;
        if (((int)(NativeSupport.raw(57462, v664))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_398;
            }
            if (lookup == 0) {
                // goto LABEL_398;
            }
            v169 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            // goto LABEL_398;
            if (Class.class == 0) {
                // goto LABEL_398;
            }
            v171 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_398;
            }
            v174 = env;
            NativeSupport.raw(a1, v171, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_398;
            }
            v171[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_398;
            }
            v171[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_398;
            }
            v179 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_398;
            }
            if (self.findStatic == 0) {
                // goto LABEL_398;
            }
            v169.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            if (Integer.class == 0) {
                // goto LABEL_398;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_398;
            }
            if (Class.class == 0) {
                // goto LABEL_398;
            }
            v186 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_398;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_398;
            }
            v192 = GetStaticObjectField(Long.class);
            v186[0] = v192;
            v186[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_398;
            }
            v195 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            if (Object.class == 0) {
                // goto LABEL_398;
            }
            v197 = new Object[3];
            v197[0] = v169;
            v197[1] = "\u00db";
            v197[2] = v195;
            if (InternalUtil.class == 0) {
                // goto LABEL_398;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_398;
            }
            v664 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_398;
            }
            v664 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            v203 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 57462, v203);
        }
        if (Object.class == 0) {
            // goto LABEL_398;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_398;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_398;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_398;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_398;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        if (Integer.class == 0) {
            // goto LABEL_398;
        }
        if (self.intValue == 0) {
            // goto LABEL_398;
        }
        v665 = v27.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_398;
        }
        v31 = new ArrayList();
        if (v31 == 0) {
            // goto LABEL_398;
        }
        if (self. >= init>) {
            // goto LABEL_398;
        }
        if (v31 == 0) {
            // goto LABEL_395;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        v674 = v665;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_398;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
        }
        if (bp.class == 0) {
            // goto LABEL_398;
        }
        if (self.E == 0) {
            // goto LABEL_398;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        if (CF0.class == 0) {
            // goto LABEL_398;
        }
        if (self.X == 0) {
            // goto LABEL_398;
        }
        if (self.E == 0) {
            // goto LABEL_395;
        }
        v665 = self.E.X();
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        if (List.class == 0) {
            // goto LABEL_398;
        }
        if (self.iterator == 0) {
            // goto LABEL_398;
        }
        if (v665 == 0) {
            // goto LABEL_395;
        }
        v665 = v665.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        if (Iterator.class == 0) {
            // goto LABEL_398;
        }
        v700 = v15 ^ 0x6AB963C2F189;
        v38 = -(v15 != 0);
        if (v15 < 0) {
        }
        v680 = 1;
        v678 = v15 ^ 0x30D10C9A56DE8C51;
        // label LABEL_45:
        if (self.hasNext == 0) {
            // goto LABEL_398;
        }
        if (v665 == 0) {
            // goto LABEL_395;
        }
        v665 = (int)(v665.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_398;
        }
        if (((int)v665) != 0) {
            if (self.next == 0) {
                // goto LABEL_398;
            }
            if (v665 != 0) {
                v665 = v665.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                // goto LABEL_58;
            }
            if (NullPointerException.class == 0) {
                // goto LABEL_398;
            }
            // goto LABEL_397;
        }
        while (1) {
            v666 = (int)v680;
            if (((int)v680) < 0) {
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_398;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                }
                if (bp.class == 0) {
                    // goto LABEL_398;
                }
                if (self.b == 0) {
                    // goto LABEL_398;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                if (((int)(NativeSupport.raw(57475, v664))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_398;
                    }
                    if (lookup == 0) {
                        // goto LABEL_398;
                    }
                    v390 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_398;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_398;
                    }
                    v395 = env;
                    v671 = NativeSupport.raw(a1, Integer.class);
                    if (Class.class == 0) {
                        // goto LABEL_398;
                    }
                    v397 = new Class[1];
                    if (Object.class == 0) {
                        // goto LABEL_398;
                    }
                    v397[0] = Object.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_398;
                    }
                    if (MethodType.methodType == 0) {
                        // goto LABEL_398;
                    }
                    v679 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (lU.class == 0) {
                        // goto LABEL_398;
                    }
                    if (MethodHandleNatives.class == 0) {
                        // goto LABEL_398;
                    }
                    if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                        // goto LABEL_398;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_398;
                    }
                    v406 = ((long)(new Class[0])) >> 32;
                    if (MethodType.class == 0) {
                        // goto LABEL_398;
                    }
                    v646 = (int)(v406 >>> 32);
                    v408 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (bp.class == 0) {
                        // goto LABEL_398;
                    }
                    v646 = 5;
                    v675 = MethodHandleNatives.linkMethodHandleConstant();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_398;
                    }
                    v411 = new Class[1];
                    v411[0] = lU.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_398;
                    }
                    v673 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    // goto LABEL_398;
                    if (Class.class == 0) {
                        // goto LABEL_398;
                    }
                    v414 = new Class[6];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_398;
                    }
                    v414[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_398;
                    }
                    v414[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_398;
                    }
                    v414[2] = MethodType.class;
                    v414[3] = MethodType.class;
                    if (MethodHandle.class == 0) {
                        // goto LABEL_398;
                    }
                    v414[4] = MethodHandle.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_398;
                    }
                    v414[5] = MethodType.class;
                    v422 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    // goto LABEL_398;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_398;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_398;
                    }
                    v678 = v390.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    // goto LABEL_398;
                    if (Class.class == 0) {
                        // goto LABEL_398;
                    }
                    v648 = new Class[0];
                    v426 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_398;
                    }
                    v430 = new Object[6];
                    v430[0] = v390;
                    v430[1] = "applyAsInt";
                    v430[2] = v426;
                    v430[3] = v679;
                    v430[4] = v675;
                    v430[5] = v673;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_398;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_398;
                    }
                    v664 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_398;
                    }
                    v664 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    v436 = NewGlobalRef(v664);
                    v664 = sub_46EF4360ED20(a1, 57475, v436);
                }
                if (Object.class == 0) {
                    // goto LABEL_398;
                }
                v219 = new Object[0];
                if (InternalUtil.class == 0) {
                    // goto LABEL_398;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_398;
                }
                v223 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                v669.m256i_i64[0] = v15;
                if (((int)(NativeSupport.raw(57478, v664))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_398;
                    }
                    if (lookup == 0) {
                        // goto LABEL_398;
                    }
                    v671 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    // goto LABEL_398;
                    if (Class.class == 0) {
                        // goto LABEL_398;
                    }
                    v440 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_398;
                    }
                    v440[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_398;
                    }
                    v440[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_398;
                    }
                    v440[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_398;
                    }
                    v446 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (bp.class == 0) {
                        // goto LABEL_398;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_398;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_398;
                    }
                    v671 = v671.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_398;
                    }
                    if (Void.TYPE == 0) {
                        // goto LABEL_398;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_398;
                    }
                    v456 = new Class[5];
                    if (Object.class == 0) {
                        // goto LABEL_398;
                    }
                    v456[0] = Object.class;
                    v456[1] = Object.class;
                    v456[2] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_398;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_398;
                    }
                    v456[3] = Long.TYPE;
                    v456[4] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_398;
                    }
                    v466 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_398;
                    }
                    v468 = new Object[3];
                    v468[0] = v671;
                    v468[1] = "\u00fc";
                    v468[2] = v466;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_398;
                    }
                    v664 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_398;
                    }
                    v664 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    v472 = NewGlobalRef(v664);
                    v664 = sub_46EF4360ED20(a1, 57478, v472);
                }
                if (Object.class == 0) {
                    // goto LABEL_398;
                }
                v225 = new Object[5];
                v225[0] = self.b;
                v225[1] = v31;
                v225[2] = v223;
                if (Long.class == 0) {
                    // goto LABEL_398;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_398;
                }
                v230 = Long.valueOf();
                v225[3] = v230;
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                v231 = Long.valueOf();
                v225[4] = v231;
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_398;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_398;
                }
                InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                // label LABEL_287:
                if (ArrayList.class == 0) {
                    // goto LABEL_398;
                }
                v266 = new ArrayList();
                if (v266 == 0) {
                    // goto LABEL_398;
                }
                if (self. >= init>) {
                    // goto LABEL_398;
                }
                if (v266 != 0) {
                    super.<init>();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_398;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_398;
                        }
                    }
                    if (bp.class == 0) {
                        // goto LABEL_398;
                    }
                    if (self.E == 0) {
                        // goto LABEL_398;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    if (CF0.class == 0) {
                        // goto LABEL_398;
                    }
                    if (self.Y == 0) {
                        // goto LABEL_398;
                    }
                    if (self.E != 0) {
                        v665 = self.E.Y();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_398;
                        }
                        if (List.class == 0) {
                            // goto LABEL_398;
                        }
                        if (self.iterator == 0) {
                            // goto LABEL_398;
                        }
                        if (v665 != 0) {
                            v665 = v665.iterator();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_398;
                            }
                            if (Iterator.class == 0) {
                                // goto LABEL_398;
                            }
                            while (1) {
                                v680 = 0;
                                if (self.hasNext == 0) {
                                    // goto LABEL_398;
                                }
                                if (v665 == 0) {
                                    break;
                                }
                                v665 = (int)(v665.hasNext());
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_398;
                                }
                                if (((int)v665) == 0) {
                                    // goto LABEL_522;
                                }
                                if (self.next == 0) {
                                    // goto LABEL_398;
                                }
                                if (v665 == 0) {
                                    // goto LABEL_670;
                                }
                                v665 = v665.next();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_398;
                                }
                                if (tF.class == 0) {
                                    // goto LABEL_398;
                                }
                                if ((v665 instanceof tF) == 0) {
                                    // goto LABEL_671;
                                }
                                v665 = __PAIR64__((int)(v15 >>> 32), v674);
                                if (v15 >= 2) {
                                    if (((int)v674) == 0) {
                                        // goto LABEL_398;
                                    }
                                    v282 = env;
                                    if (lU.class == 0) {
                                        v585 = NativeSupport.raw(a1);
                                        // goto LABEL_629;
                                    }
                                    v283 = NativeSupport.raw(a1, lU.class);
                                    if (v283 == 0) {
                                        // goto LABEL_619;
                                    }
                                    if (List.class == 0) {
                                        // goto LABEL_619;
                                    }
                                    if (self.size == 0) {
                                        // goto LABEL_619;
                                    }
                                    if (v266 == 0) {
                                        // goto LABEL_617;
                                    }
                                    v668 = v266.size();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_619;
                                    }
                                    v668 = v668 + 1;
                                    v669.m256i_i64[0] = v700;
                                    v669.m256i_i64[1] = v665;
                                    v669.m256i_i32[4] = 2;
                                    if (Object.class == 0) {
                                        // goto LABEL_619;
                                    }
                                    v669.m256i_i64[2] = new Object[v669.m256i_u32[4]];
                                    if (v669.m256i_i64[2] == 0) {
                                        // goto LABEL_619;
                                    }
                                    *(v669.m256i_u64[2]) = *(v669.m256i_u64[1]);
                                    v286 = *(v669.m256i_u64[2]);
                                    v669.m256i_i64[1] = v669.m256i_i64[3];
                                    v669.m256i_i64[2] = v669.m256i_i64[3];
                                    v670 = 1;
                                    v669.m256i_i64[3] = v670;
                                    if (v669.m256i_i64[1] == 0) {
                                        // goto LABEL_617;
                                    }
                                    *((v286) + 1)[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_619;
                                    }
                                    *(v669.m256i_u64[1]) = *v669.m256i_i8;
                                    v669.m256i_i64[0] = v669.m256i_i64[2];
                                    *(v669.m256i_u64[2]) = *(v669.m256i_u64[1]);
                                    v669.m256i_i64[1] = v669.m256i_i64[3];
                                    if (Long.class == 0) {
                                        // goto LABEL_619;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_619;
                                    }
                                    v290 = env;
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_616;
                                    }
                                    v669.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v669.m256i_u64[2]);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_619;
                                    }
                                    v669.m256i_i32[6] = 0;
                                    v669.m256i_i64[2] = v669.m256i_i64[3];
                                    v669.m256i_i64[3] = v669.m256i_i64[2];
                                    v669.m256i_i64[1][0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_619;
                                    }
                                    if (af.class == 0) {
                                        // goto LABEL_619;
                                    }
                                    if (af.class == 0) {
                                        // goto LABEL_619;
                                    }
                                    v290 = env;
                                    if (af.z == 0) {
                                        // label LABEL_616:
                                        v585 = NativeSupport.raw(a1);
                                        // goto LABEL_629;
                                    }
                                    v669.m256i_i64[0] = NativeSupport.raw(a1, af.class, af.z, v669);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_619;
                                    }
                                    if (lU.class == 0) {
                                        // goto LABEL_619;
                                    }
                                    if (lU.class == 0) {
                                        // goto LABEL_619;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_619;
                                    }
                                    if (v283 == 0) {
                                        // goto LABEL_617;
                                    }
                                    super.<init>(v668);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_619;
                                    }
                                    if (List.class == 0) {
                                        // goto LABEL_619;
                                    }
                                    if (self.add == 0) {
                                        // goto LABEL_619;
                                    }
                                    if (v266 == 0) {
                                        // label LABEL_617:
                                        v587 = env;
                                        if (NullPointerException.class != 0) {
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            // label LABEL_619:
                                            v585 = NativeSupport.exceptionOccurred();
                                        } else {
                                            v585 = NativeSupport.raw(a1);
                                        }
                                        // label LABEL_629:
                                        v340 = env;
                                        if (NumberFormatException.class == 0) {
                                            // goto LABEL_673;
                                        }
                                        if ((NativeSupport.raw(a1, v585, NumberFormatException.class)) == 0) {
                                            // goto LABEL_674;
                                        }
                                        if (((int)(NativeSupport.raw(57482, v664))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_398;
                                            }
                                            v594 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            // goto LABEL_398;
                                            if (Class.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v596 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v596[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v596[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v596[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_398;
                                            }
                                            v603 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            // goto LABEL_398;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (self.findStatic == 0) {
                                                // goto LABEL_398;
                                            }
                                            v594.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            // goto LABEL_398;
                                            if (Class.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v608 = new Class[3];
                                            if (Object.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v608[0] = Object.class;
                                            if (Long.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_398;
                                            }
                                            v608[1] = Long.TYPE;
                                            v608[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v617 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v619 = new Object[3];
                                            v619[0] = v594;
                                            v619[1] = "\u00db";
                                            v619[2] = v617;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_398;
                                            }
                                            v664 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_398;
                                            }
                                            v664 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            v625 = NewGlobalRef(v664);
                                            v664 = sub_46EF4360ED20(a1, 57482, v625);
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_398;
                                        }
                                        v627 = new Object[3];
                                        v627[0] = v585;
                                        if (Long.class == 0) {
                                            // goto LABEL_398;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_398;
                                        }
                                        v632 = Long.valueOf();
                                        v627[1] = v632;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_398;
                                        }
                                        v633 = Long.valueOf();
                                        v627[2] = v633;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_398;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_398;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_398;
                                        }
                                        v637 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_398;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_398;
                                        }
                                        if (v637 != 0) {
                                            // goto LABEL_394;
                                        }
                                        // label LABEL_670:
                                        // label LABEL_671:
                                        // goto LABEL_397;
                                        // goto LABEL_398;
                                    }
                                    v665 = v637.add(&0x8CBC15F33C56E738);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_619;
                                    }
                                    v665 = v674;
                                } else {
                                    if (((int)v674) == 0) {
                                        if (v15 == 1) {
                                        }
                                        v665 = __PAIR64__((int)(v15 >>> 32), 1);
                                        if (v15 < 0) {
                                            if ((0 - 255) <= 0xFFFFFEFF) {
                                            }
                                            v665 = 0;
                                            // goto LABEL_398;
                                        }
                                        // label LABEL_522:
                                        if (((int)(NativeSupport.raw(57484, v664))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_398;
                                            }
                                            v672 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            if (Integer.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (Integer.TYPE == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v487 = new Class[1];
                                            if (Object.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v487[0] = Object.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_398;
                                            }
                                            v671 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            if (lU.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (MethodHandleNatives.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v499 = ((long)(new Class[0])) >> 32;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v650 = (int)(v499 >>> 32);
                                            v501 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            // goto LABEL_398;
                                            v650 = 5;
                                            v502 = MethodHandleNatives.linkMethodHandleConstant();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v504 = new Class[1];
                                            v504[0] = lU.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v506 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            // goto LABEL_398;
                                            if (Class.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v508 = new Class[6];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v508[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v508[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v508[2] = MethodType.class;
                                            v508[3] = MethodType.class;
                                            if (MethodHandle.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v508[4] = MethodHandle.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v508[5] = MethodType.class;
                                            v516 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            // goto LABEL_398;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (self.findStatic == 0) {
                                                // goto LABEL_398;
                                            }
                                            v672.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            // goto LABEL_398;
                                            if (Class.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v653 = new Class[0];
                                            v522 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v526 = new Object[6];
                                            v526[0] = v672;
                                            v526[1] = "applyAsInt";
                                            v526[2] = v522;
                                            v526[3] = v671;
                                            v526[4] = v502;
                                            v526[5] = v506;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_398;
                                            }
                                            v664 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_398;
                                            }
                                            v664 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            v532 = NewGlobalRef(v664);
                                            v664 = sub_46EF4360ED20(a1, 57484, v532);
                                        }
                                        v534 = new Object[0];
                                        v538 = InternalUtil.invokeSpread();
                                        v669.m256i_i64[0] = v15;
                                        if (((int)(NativeSupport.raw(57486, v664))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_398;
                                            }
                                            v540 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            // goto LABEL_398;
                                            if (Class.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v542 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v542[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v542[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v542[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_398;
                                            }
                                            v549 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            // goto LABEL_398;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (self.findStatic == 0) {
                                                // goto LABEL_398;
                                            }
                                            v676 = v540.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            if (Void.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (Void.TYPE == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v557 = new Class[5];
                                            if (Object.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v557[0] = Object.class;
                                            v557[1] = Object.class;
                                            v557[2] = Object.class;
                                            if (Long.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_398;
                                            }
                                            v557[3] = Long.TYPE;
                                            v557[4] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v567 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_398;
                                            }
                                            v569 = new Object[3];
                                            v569[0] = v540;
                                            v569[1] = "\u00fc";
                                            v569[2] = v567;
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_398;
                                            }
                                            v664 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_398;
                                            }
                                            v664 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_398;
                                            }
                                            v573 = NewGlobalRef(v664);
                                            v664 = sub_46EF4360ED20(a1, 57486, v573);
                                        }
                                        v575 = new Object[5];
                                        v575[0] = self.R;
                                        v575[1] = v266;
                                        v575[2] = v538;
                                        v580 = Long.valueOf();
                                        v575[3] = v580;
                                        v581 = Long.valueOf();
                                        v575[4] = v581;
                                        InternalUtil.invokeSpread();
                                        // goto LABEL_398;
                                    }
                                }
                                v299 = v680 + 1;
                                if (((int)(v680 + 1)) >= 0x100) {
        }
                                v671 = 0;
                                if (Iterator.class == 0) {
                                    // goto LABEL_398;
                                }
                            }
                        }
                    }
                }
                // label LABEL_432:
                if (NullPointerException.class == 0) {
                    // goto LABEL_398;
                }
                // goto LABEL_397;
            }
            v46 = 0 + 1;
            if ((0 + 1) >= 0x100) {
        }
            // label LABEL_58:
            v679 = 0;
            if (PP.class == 0) {
                // goto LABEL_398;
            }
            if ((self instanceof PP) == 0) {
                // goto LABEL_188;
            }
            if (v676 <= 0x50ED68F979BAC1BF) {
                v665 = MethodType.methodType;
                if (MethodType.methodType == 0) {
                    // goto LABEL_287;
                }
            }
            v53 = env;
            if (lU.class == 0) {
                v212 = NativeSupport.raw(a1);
                // goto LABEL_225;
            }
            v54 = NativeSupport.raw(a1, lU.class);
            if (v54 == 0) {
                // goto LABEL_224;
            }
            if (List.class == 0) {
                // goto LABEL_224;
            }
            if (self.size == 0) {
                // goto LABEL_224;
            }
            if (v31 == 0) {
                break;
            }
            v668 = v31.size();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            v668 = v668 + 1;
            v669.m256i_i64[0] = self;
            if (PP.class == 0) {
                // goto LABEL_224;
            }
            if (self.V == 0) {
                // goto LABEL_224;
            }
            if (v669.m256i_i64[0] == 0) {
                break;
            }
            v669.m256i_i64[0] = v669.m256i_i64[0].V();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            v669.m256i_i32[2] = 1;
            if (Object.class == 0) {
                // goto LABEL_224;
            }
            v669.m256i_i64[1] = new Object[v669.m256i_u32[2]];
            if (v669.m256i_i64[1] == 0) {
                // goto LABEL_224;
            }
            *(v669.m256i_u64[1]) = *v669.m256i_i8;
            v58 = *(v669.m256i_u64[1]);
            v669.m256i_i64[0] = v669.m256i_i64[2];
            v669.m256i_i64[1] = v669.m256i_i64[2];
            v669.m256i_i32[6] = 0;
            v669.m256i_i64[2] = v669.m256i_i64[3];
            v669.m256i_i64[3] = v58;
            if (v669.m256i_i64[0] == 0) {
                break;
            }
            *((v58) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (af.class == 0) {
                // goto LABEL_261;
            }
            if (af.class == 0) {
                // goto LABEL_261;
            }
            v62 = env;
            if (af.N == 0) {
                v240 = NativeSupport.raw(a1);
                // label LABEL_262:
                v244 = env;
                if (NumberFormatException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_285;
                }
                if ((NativeSupport.raw(a1, v240, NumberFormatException.class)) != 0) {
                    // goto LABEL_264;
                }
                v209 = v240 instanceof NumberFormatException;
                // goto LABEL_284;
            }
            v669.m256i_i64[0] = NativeSupport.raw(a1, af.class, af.N, v669);
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            v669.m256i_i64[1] = self;
            if (PP.class == 0) {
                // goto LABEL_261;
            }
            if (self.s == 0) {
                // goto LABEL_261;
            }
            if (v669.m256i_i64[1] == 0) {
                v242 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_261:
                    v240 = NativeSupport.exceptionOccurred();
                } else {
                    v240 = NativeSupport.raw(a1);
                }
                // goto LABEL_262;
            }
            v669.m256i_i32[2] = (int)(v669.m256i_i64[1].s());
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (v669.m256i_i32[2] != 0) {
                v669.m256i_i32[2] = 15455;
                v669.m256i_i64[3] = v676;
                v669.m256i_i64[2] = arg0;
                if (((int)(NativeSupport.raw(57468, v664))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_219;
                    }
                    if (lookup == 0) {
                        // goto LABEL_219;
                    }
                    v65 = Object.lookup();
                    // goto LABEL_219;
                    v67 = env;
                    if (Class.class == 0) {
                        // goto LABEL_254;
                    }
                    v68 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v67 = env;
                    // label LABEL_254:
                    v205 = NativeSupport.raw(a1);
                    // goto LABEL_220;
                    NativeSupport.raw(a1, v68, 2, v71);
                    if (methodType == 0) {
                        // goto LABEL_219;
                    }
                    v75 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_219;
                    }
                    // goto LABEL_219;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_219;
                    }
                    v77 = env;
                    if (self.findStatic == 0) {
                        v205 = NativeSupport.raw(a1);
                        // goto LABEL_220;
                    }
                    v639 = NativeSupport.raw(a1, "a");
                    v65.findStatic();
                    // goto LABEL_219;
                    v67 = env;
                    if (Class.class == 0) {
                        // goto LABEL_254;
                    }
                    v81 = NativeSupport.raw(a1, 2, Class.class, 0, v639, v75);
                    if (Integer.class == 0) {
                        // goto LABEL_219;
                    }
                    v85 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_435;
                    }
                    v86 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v81[0] = v86;
                    if (Long.class == 0) {
                        // goto LABEL_219;
                    }
                    v85 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_435:
                        v205 = NativeSupport.raw(a1);
                        // goto LABEL_220;
                    }
                    v90 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v81[1] = v90;
                    if (MethodType.class == 0) {
                        // goto LABEL_219;
                    }
                    v92 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_219;
                    }
                    v67 = env;
                    if (Object.class == 0) {
                        // goto LABEL_254;
                    }
                    v94 = NativeSupport.raw(a1, 3, Object.class, 0, v81);
                    v94[0] = v65;
                    v94[1] = aBxes;
                    v94[2] = v92;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_219;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_219;
                    }
                    v664 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_219;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_219;
                    }
                    v664 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_219;
                    }
                    v100 = NewGlobalRef(v664);
                    v664 = sub_46EF4360ED20(a1, 57468, v100);
                }
                v67 = env;
                if (Object.class == 0) {
                    // goto LABEL_254;
                }
                v102 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_219;
                }
                if (Integer.class == 0) {
                    // goto LABEL_219;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_219;
                }
                v106 = Integer.valueOf();
                v102[0] = v106;
                if (NativeSupport.hasException()) {
                    // goto LABEL_219;
                }
                if (Long.class == 0) {
                    // goto LABEL_219;
                }
                if (Long.class == 0) {
                    // goto LABEL_219;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_219;
                }
                v110 = Long.valueOf();
                v102[1] = v110;
                // label LABEL_219:
                v205 = NativeSupport.exceptionOccurred();
                // label LABEL_220:
                v208 = env;
                if (NumberFormatException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_285;
                }
                v209 = NativeSupport.raw(a1, v205, NumberFormatException.class);
                // label LABEL_284:
                if (v209 != 0) {
                    // goto LABEL_382;
                }
                // label LABEL_285:
                Throw(v205);
                // goto LABEL_398;
            } else {
                if (((int)(NativeSupport.raw(57473, v681))) != 0) {
                } else {
                    v116 = NativeSupport.newString(0);
                    if (String.class == 0) {
                        // goto LABEL_398;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_398;
                    }
                    v681 = v116.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    v118 = NewGlobalRef(v681);
                    v115 = sub_46EF4360ED20(a1, 57473, v118);
                }
                v669.m256i_i64[1] = v115;
            }
            if (((int)(NativeSupport.raw(57474, v664))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_398;
                }
                if (lookup == 0) {
                    // goto LABEL_398;
                }
                v120 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                // goto LABEL_398;
                if (Class.class == 0) {
                    // goto LABEL_398;
                }
                v123 = new Class[5];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_398;
                }
                v123[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_398;
                }
                v123[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_398;
                }
                v123[2] = MethodType.class;
                if (String.class == 0) {
                    // goto LABEL_398;
                }
                v123[3] = String.class;
                if (Object[].class == 0) {
                    // goto LABEL_398;
                }
                v123[4] = Object[].class;
                if (MethodType.class == 0) {
                    // goto LABEL_398;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_398;
                }
                v133 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                // goto LABEL_398;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_398;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_398;
                }
                v120.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                if (String.class == 0) {
                    // goto LABEL_398;
                }
                if (Class.class == 0) {
                    // goto LABEL_398;
                }
                v139 = new Class[2];
                v139[0] = String.class;
                v139[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_398;
                }
                v141 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                if (Object.class == 0) {
                    // goto LABEL_398;
                }
                v144 = new Object[4];
                v144[0] = v120;
                v144[1] = "makeConcatWithConstants";
                v144[2] = v141;
                v144[3] = "\u0001\u0001";
                if (InternalUtil.class == 0) {
                    // goto LABEL_398;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_398;
                }
                v664 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_398;
                }
                v664 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_398;
                }
                v150 = NewGlobalRef(v664);
                v664 = sub_46EF4360ED20(a1, 57474, v150);
            }
            if (Object.class == 0) {
                // goto LABEL_398;
            }
            v152 = new Object[2];
            v152[0] = v669.m256i_i64[0];
            v152[1] = v669.m256i_i64[1];
            if (InternalUtil.class == 0) {
                // goto LABEL_398;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_398;
            }
            v156 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            v669.m256i_i64[0] = v156;
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            if (lU.class == 0) {
                // goto LABEL_398;
            }
            if (self. >= init>) {
                // goto LABEL_398;
            }
            if (v54 == 0) {
                // goto LABEL_432;
            }
            super.<init>(v668);
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            if (List.class == 0) {
                // goto LABEL_398;
            }
            if (self.add == 0) {
                // goto LABEL_398;
            }
            if (v31 == 0) {
                // goto LABEL_432;
            }
            v665 = v31.add(v54);
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            v665 = MethodType.methodType;
            v161 = v679 + 1;
            if (((int)(v679 + 1)) >= 0x100) {
        }
            if (Iterator.class == 0) {
                // goto LABEL_398;
            }
            // goto LABEL_45;
        }
        v211 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_224:
            v212 = NativeSupport.exceptionOccurred();
        } else {
            v212 = NativeSupport.raw(a1);
        }
        // label LABEL_225:
        v214 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_229:
            // goto LABEL_674;
        }
        if ((NativeSupport.raw(a1, v212, NumberFormatException.class)) == 0) {
            v216 = v212 instanceof NumberFormatException;
            // goto LABEL_381;
        }
        // label LABEL_264:
        if (((int)(NativeSupport.raw(57466, v664))) != 0) {
            // label LABEL_265:
            v247 = env;
            v248 = NativeSupport.raw(a1, 3, Object.class, 0);
            v248[0] = v212;
            v254 = Long.valueOf();
            v248[1] = v254;
            v255 = Long.valueOf();
            v248[2] = v255;
            v259 = InternalUtil.invokeSpread();
            if (v259 != 0) {
                Throw();
                // goto LABEL_281;
            }
            v474 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_281;
            v262 = NativeSupport.raw(a1);
            // label LABEL_379:
            v340 = env;
            if (NumberFormatException.class != 0) {
                v216 = NativeSupport.raw(a1, v262, NumberFormatException.class);
                // label LABEL_381:
                if (v216 != 0) {
                    // label LABEL_382:
                    // goto LABEL_383;
                }
            } else {
                // label LABEL_673:
                NativeSupport.raw(a1);
            }
            // label LABEL_674:
            v353 = env;
            // label LABEL_675:
            NativeSupport.raw(a1);
            // goto LABEL_398;
            // label LABEL_281:
            v262 = NativeSupport.exceptionOccurred();
            // goto LABEL_379;
            // label LABEL_378:
            v262 = NativeSupport.raw(a1);
            // goto LABEL_379;
        }
        if (Object.class == 0) {
            // goto LABEL_281;
        }
        if (lookup == 0) {
            // goto LABEL_281;
        }
        v261 = Object.lookup();
        // goto LABEL_281;
        v247 = env;
        if (Class.class == 0) {
            // goto LABEL_378;
        }
        v304 = NativeSupport.raw(a1, 3, Class.class, 0);
        v247 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v304, 0, MethodHandles.Lookup.class);
        v247 = env;
        if (String.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v304, 1, String.class);
        v247 = env;
        if (MethodType.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v304, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_281;
        }
        v311 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_281;
        }
        // goto LABEL_281;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_281;
        }
        v313 = env;
        if (self.findStatic == 0) {
            v262 = NativeSupport.raw(a1);
            // goto LABEL_379;
        }
        v643 = NativeSupport.raw(a1, "d");
        v261.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_281;
        }
        if (NumberFormatException.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_229;
        }
        v319 = env;
        if (Class.class == 0) {
            // goto LABEL_515;
        }
        v320 = NativeSupport.raw(a1, 3, Class.class, 0, v643, v311);
        v319 = env;
        if (Object.class == 0) {
            // goto LABEL_515;
        }
        NativeSupport.raw(a1, v320, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_377;
        }
        v325 = env;
        if (Long.TYPE == 0) {
            v338 = NativeSupport.raw(a1);
            // goto LABEL_621;
        }
        v327 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v320[1] = v327;
        v320[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_377;
        }
        v330 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        v319 = env;
        if (Object.class == 0) {
            // label LABEL_515:
            v338 = NativeSupport.raw(a1);
            // goto LABEL_621;
        }
        v332 = NativeSupport.raw(a1, 3, Object.class, 0, v320);
        v332[0] = v261;
        v332[1] = "\u00db";
        v332[2] = v330;
        v664 = InternalUtil.invokeMethodHandle();
        v664 = InternalUtil.spreadOf();
        v590 = NewGlobalRef(v664);
        v664 = sub_46EF4360ED20(a1, 57466, v590);
        // goto LABEL_265;
        // label LABEL_377:
        v338 = NativeSupport.exceptionOccurred();
        // label LABEL_621:
        if ((v338 instanceof NumberFormatException) == 0) {
            v353 = env;
            // goto LABEL_675;
        }
        // label LABEL_383:
        if (((int)(NativeSupport.raw(57471, v664))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_398;
            }
            if (lookup == 0) {
                // goto LABEL_398;
            }
            v356 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            // goto LABEL_398;
            if (Class.class == 0) {
                // goto LABEL_398;
            }
            v358 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_398;
            }
            v358[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_398;
            }
            v358[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_398;
            }
            v358[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_398;
            }
            v365 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            // goto LABEL_398;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_398;
            }
            if (self.findStatic == 0) {
                // goto LABEL_398;
            }
            v356.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            // goto LABEL_398;
            if (Class.class == 0) {
                // goto LABEL_398;
            }
            v370 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_398;
            }
            v370[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_398;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_398;
            }
            v370[1] = Long.TYPE;
            v370[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_398;
            }
            v379 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            if (Object.class == 0) {
                // goto LABEL_398;
            }
            v381 = new Object[3];
            v381[0] = v356;
            v381[1] = "\u00db";
            v381[2] = v379;
            if (InternalUtil.class == 0) {
                // goto LABEL_398;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_398;
            }
            v664 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_398;
            }
            v664 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_398;
            }
            v387 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 57471, v387);
        }
        v342 = new Object[3];
        v342[0] = v338;
        v347 = Long.valueOf();
        v342[1] = v347;
        v348 = Long.valueOf();
        v342[2] = v348;
        v352 = InternalUtil.invokeSpread();
        if (v352 != 0) {
            // label LABEL_394:
            v353 = env;
            // goto LABEL_675;
        }
        // label LABEL_395:
        // label LABEL_396:
        if (NullPointerException.class == 0) {
            // goto LABEL_398;
        }
        // label LABEL_397:
        // label LABEL_398:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36622ce0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void g(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v36;
            long v37;
            long v41;
            long v53;
            long v58;
            long v60;
            long v67;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v95;
            long v97;
            long v104;
            long v109;
            long v112;
            long v120;
            long v122;
            long v128;
            long v130;
            long v131;
            long v132;
            long v134;
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            byte v150;
            long v152;
            long v153;
            long v157;
            long v160;
            long v164;
            long v166;
            long v172;
            long v173;
            long v178;
            long v180;
            long v183;
            long v185;
            long v191;
            long v193;
            long v195;
            long v200;
            long v201;
            long v205;
            long v207;
            long v209;
            long v216;
            long v221;
            long v230;
            long v232;
            long v238;
            long v240;
            long v242;
            long v243;
            long v247;
            long v248;
            long v254;
            long v255;
            long v259;
            byte v260;
            long v263;
            long v264;
            long v267;
            long v274;
            long v276;
            long v282;
            long v283;
            long v288;
            long v290;
            long v293;
            long v295;
            long v301;
            long v304;
            long v309;
            long v310;
            long v314;
            long v316;
            long v318;
            long v325;
            long v330;
            long v339;
            long v341;
            long v347;
            long v351;
            long v352;
            long v354;
            long v358;
            long v364;
            long v371;
            long v374;
            long v383;
            long v385;
            long v391;
            long v393;
            long v399;
            long v400;
            long v401;
            int v405;
            int v410;
            long v424;
            long v426;
            long v429;
            long v430;
            long v439;
            long v441;
            long v442;
            long v448;
            long v450;
            long v457;
            long v458;
            long v464;
            long v467;
            long v469;
            long v475;
            long v477;
            long v483;
            long v484;
            long v489;
            byte v490;
            int v491;
            long v495;
            long v497;
            long v499;
            long v501;
            long v502;
            long v503;
            long v507;
            long v508;
            long v511;
            long v513;
            long v520;
            long v525;
            long v534;
            long v536;
            long v542;
            long v544;
            long v549;
            long v550;
            long v554;
            long v557;
            long v559;
            long v566;
            long v571;
            long v580;
            long v582;
            long v588;
            long v590;
            long v595;
            long v596;
            long v600;
            long v604;
            long v607;
            long v617;
            long v618;
            long v619;
            long v620;
            long v621;
            long v622;
            long v623;
            long v624;
            long v625;
            long v626;
            long v627;
            long v631;
            long v634;
            long v635;
            int v636;
            long v644;

        v620 = 0;
        if (arg0 == 0) {
            // goto LABEL_641;
        }
        if (arg0.length <= 0) {
            // goto LABEL_642;
        }
        if (Long.class == 0) {
            // goto LABEL_644;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_83:
            // label LABEL_642:
            if (ClassCastException.class == 0) {
                // goto LABEL_644;
            }
            // goto LABEL_643;
        }
        if (Long.class == 0) {
            // goto LABEL_644;
        }
        if (self.longValue == 0) {
            // goto LABEL_644;
        }
        if (arg0[0] == 0) {
            // goto LABEL_641;
        }
        v619 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        if (bp.class == 0) {
            // goto LABEL_644;
        }
        if (bp.n == 0) {
            // goto LABEL_644;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        v15 = bp.n ^ v619;
        if (((int)(NativeSupport.raw(57490, v617))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_644;
            }
            if (lookup == 0) {
                // goto LABEL_644;
            }
            v58 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            // goto LABEL_644;
            if (Class.class == 0) {
                // goto LABEL_644;
            }
            v60 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_644;
            }
            v60[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_644;
            }
            v60[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_644;
            }
            v60[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_644;
            }
            v67 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_644;
            }
            if (self.findStatic == 0) {
                // goto LABEL_644;
            }
            v58.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (Integer.class == 0) {
                // goto LABEL_644;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_644;
            }
            if (Class.class == 0) {
                // goto LABEL_644;
            }
            v75 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_644;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_644;
            }
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_644;
            }
            v84 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (Object.class == 0) {
                // goto LABEL_644;
            }
            v86 = new Object[3];
            v86[0] = v58;
            v86[1] = "\u00db";
            v86[2] = v84;
            if (InternalUtil.class == 0) {
                // goto LABEL_644;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_644;
            }
            v617 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_644;
            }
            v617 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            v92 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 57490, v92);
        }
        if (Object.class == 0) {
            // goto LABEL_644;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_644;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_644;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_644;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_644;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        if (Integer.class == 0) {
            // goto LABEL_644;
        }
        if (self.intValue == 0) {
            // goto LABEL_644;
        }
        v618 = v27.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_644;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
        }
        if (bp.class == 0) {
            // goto LABEL_644;
        }
        if (self.r == 0) {
            // goto LABEL_644;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        if (((int)(NativeSupport.raw(57491, v617))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_644;
            }
            if (lookup == 0) {
                // goto LABEL_644;
            }
            v95 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            // goto LABEL_644;
            if (Class.class == 0) {
                // goto LABEL_644;
            }
            v97 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_644;
            }
            v97[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_644;
            }
            v97[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_644;
            }
            v97[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_644;
            }
            v104 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            // goto LABEL_644;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_644;
            }
            if (self.findStatic == 0) {
                // goto LABEL_644;
            }
            v95.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            // goto LABEL_644;
            if (Class.class == 0) {
                // goto LABEL_644;
            }
            v109 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_644;
            }
            v112 = env;
            NativeSupport.raw(a1, v109, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_644;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_644;
            }
            v109[1] = Long.TYPE;
            v109[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_644;
            }
            v120 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (Object.class == 0) {
                // goto LABEL_644;
            }
            v122 = new Object[3];
            v122[0] = v95;
            v122[1] = "\u00fc";
            v122[2] = v120;
            if (InternalUtil.class == 0) {
                // goto LABEL_644;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_644;
            }
            v617 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_644;
            }
            v617 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            v128 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 57491, v128);
        }
        if (Object.class == 0) {
            // goto LABEL_644;
        }
        v31 = new Object[3];
        v31[0] = self.r;
        if (Long.class == 0) {
            // goto LABEL_644;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_644;
        }
        v36 = Long.valueOf();
        v31[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        v37 = Long.valueOf();
        v31[2] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_644;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_644;
        }
        v41 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        if (CharSequence.class == 0) {
            // goto LABEL_644;
        }
        if (self.toString == 0) {
            // goto LABEL_644;
        }
        if (v41 == 0) {
            // label LABEL_641:
            // goto LABEL_642;
        }
        v619 = v41.toString();
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        v619 = v618;
        if (v618 != 0) {
            // goto LABEL_653;
            v130 = env;
            if (NullPointerException.class == 0) {
                v132 = NativeSupport.raw(a1);
                v134 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_261;
                }
                if ((NativeSupport.raw(a1, v132, NumberFormatException.class)) == 0) {
                    if ((v132 instanceof NumberFormatException) == 0) {
                        // goto LABEL_650;
                    }
                    // goto LABEL_199;
                }
                // goto LABEL_147;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_653:
            if (v619 != 0) {
                v618 = v619.equals(self.D);
                if (((int)v618) != 0) {
                    // goto LABEL_644;
                }
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_644;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_644;
                    }
                }
                if (bp.class == 0) {
                    // goto LABEL_644;
                }
                if (self.D == 0) {
                    // goto LABEL_644;
                }
                self.D = v619;
                if (NativeSupport.hasException()) {
                    // goto LABEL_644;
                }
                // goto LABEL_57;
            } else {
                v240 = env;
                if (NullPointerException.class == 0) {
                    v131 = NativeSupport.raw(a1);
                    // label LABEL_145:
                    v134 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_261;
                    }
                    if ((NativeSupport.raw(a1, v131, NumberFormatException.class)) == 0) {
                        v150 = v131 instanceof NumberFormatException;
                        // label LABEL_198:
                        if (v150 == 0) {
                            // goto LABEL_650;
                        }
                        // label LABEL_199:
                        // goto LABEL_200;
                    }
                    // label LABEL_147:
                    if (((int)(NativeSupport.raw(57493, v617))) != 0) {
                        // goto LABEL_148;
                    }
                    // label LABEL_165:
                    v153 = NativeSupport.exceptionOccurred();
                    // label LABEL_196:
                    v193 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_316;
                    }
                    v150 = NativeSupport.raw(a1, v153, NumberFormatException.class);
                    // goto LABEL_198;
                    v137 = env;
                    if (Class.class == 0) {
                        // goto LABEL_195;
                    }
                    v157 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v137 = env;
                    // label LABEL_195:
                    v153 = NativeSupport.raw(a1);
                    // goto LABEL_196;
                    NativeSupport.raw(a1, v157, 2, v160);
                    if (methodType == 0) {
                        // goto LABEL_165;
                    }
                    v164 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    // goto LABEL_165;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_165;
                    }
                    v166 = env;
                    if (self.findStatic == 0) {
                        v153 = NativeSupport.raw(a1);
                        // goto LABEL_196;
                    }
                    v604 = NativeSupport.raw(a1, "d");
                    v152.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    if (NumberFormatException.class == 0) {
                        // label LABEL_519:
                        v132 = NativeSupport.exceptionOccurred();
                        // goto LABEL_262;
                    }
                    v172 = env;
                    v173 = NativeSupport.raw(a1, 3, Class.class, 0, v604, v164, MethodHandles.Lookup.class);
                    v172 = env;
                    NativeSupport.raw(a1, v173, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_194;
                    }
                    v178 = env;
                    if (Long.TYPE == 0) {
                        v191 = NativeSupport.raw(a1);
                        // goto LABEL_521;
                    }
                    v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v173[1] = v180;
                    v173[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_194;
                    }
                    v183 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_194;
                    }
                    v172 = env;
                    v185 = NativeSupport.raw(a1, 3, Object.class, 0, v173);
                    v185[0] = v152;
                    v185[1] = "\u00db";
                    v185[2] = v183;
                    v617 = InternalUtil.invokeMethodHandle();
                    v617 = InternalUtil.spreadOf();
                    v495 = NewGlobalRef(v617);
                    v617 = sub_46EF4360ED20(a1, 57493, v495);
                    // label LABEL_148:
                    v137 = env;
                    v138 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v138[0] = v131;
                    v144 = Long.valueOf();
                    v138[1] = v144;
                    v145 = Long.valueOf();
                    v138[2] = v145;
                    v149 = InternalUtil.invokeSpread();
                    if (v149 != 0) {
                        Throw();
                    } else {
                        v351 = env;
                        if (NullPointerException.class == 0) {
                            v153 = NativeSupport.raw(a1);
                            // goto LABEL_196;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_165;
                    // goto LABEL_195;
                    // label LABEL_194:
                    v191 = NativeSupport.exceptionOccurred();
                    // label LABEL_521:
                    if ((v191 instanceof NumberFormatException) == 0) {
                        // goto LABEL_530;
                    }
                    // label LABEL_200:
                    if (((int)(NativeSupport.raw(57496, v617))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_644;
                        }
                        if (lookup == 0) {
                            // goto LABEL_644;
                        }
                        v207 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        // goto LABEL_644;
                        if (Class.class == 0) {
                            // goto LABEL_644;
                        }
                        v209 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_644;
                        }
                        v209[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_644;
                        }
                        v209[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_644;
                        }
                        v209[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_644;
                        }
                        v216 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        // goto LABEL_644;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_644;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_644;
                        }
                        v207.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        // goto LABEL_644;
                        if (Class.class == 0) {
                            // goto LABEL_644;
                        }
                        v221 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_644;
                        }
                        v221[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_644;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_644;
                        }
                        v221[1] = Long.TYPE;
                        v221[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_644;
                        }
                        v230 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_644;
                        }
                        v232 = new Object[3];
                        v232[0] = v207;
                        v232[1] = "\u00db";
                        v232[2] = v230;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_644;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_644;
                        }
                        v617 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_644;
                        }
                        v617 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        v238 = NewGlobalRef(v617);
                        v617 = sub_46EF4360ED20(a1, 57496, v238);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_644;
                    }
                    v195 = new Object[3];
                    v195[0] = v191;
                    if (Long.class == 0) {
                        // goto LABEL_644;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_644;
                    }
                    v200 = Long.valueOf();
                    v195[1] = v200;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_644;
                    }
                    v201 = Long.valueOf();
                    v195[2] = v201;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_644;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_644;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_644;
                    }
                    v205 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_644;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_644;
                    }
                    // goto LABEL_210;
                    v191 = NativeSupport.raw(a1);
                    // goto LABEL_521;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v131 = NativeSupport.exceptionOccurred();
            // goto LABEL_145;
        }
        // label LABEL_57:
        if (String.class == 0) {
            // goto LABEL_644;
        }
        if (self.isBlank == 0) {
            // goto LABEL_644;
        }
        if (v205 == 0) {
            // goto LABEL_641;
        }
        v618 = (int)(v205.isBlank());
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        v631 = v618;
        v619 = v618;
        if (v618 == 0) {
            // label LABEL_72:
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_644;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_644;
                }
            }
            if (bp.class == 0) {
                // goto LABEL_644;
            }
            if (self.E == 0) {
                // goto LABEL_644;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (CF0.class == 0) {
                // goto LABEL_644;
            }
            if (self.q == 0) {
                // goto LABEL_644;
            }
            if (self.E != 0) {
                v618 = self.E.q();
                if (NativeSupport.hasException()) {
                    // goto LABEL_644;
                }
                // goto LABEL_360;
            }
            // goto LABEL_641;
        }
        if (self == 0) {
            v242 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_244;
            }
        }
        if (bp.class == 0) {
            // goto LABEL_244;
        }
        if (self.E == 0) {
            // goto LABEL_244;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (CF0.class == 0) {
            // goto LABEL_244;
        }
        if (self.q == 0) {
            // goto LABEL_244;
        }
        if (v618.E == 0) {
            v242 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_244;
            // label LABEL_348:
            v243 = NativeSupport.raw(a1);
            // label LABEL_245:
            v134 = env;
            if ((NativeSupport.raw(a1, v243, NumberFormatException.class)) == 0) {
                v260 = v243 instanceof NumberFormatException;
                // goto LABEL_303;
            }
            if (((int)(NativeSupport.raw(57500, v617))) != 0) {
                // label LABEL_248:
                v247 = env;
                v248 = NativeSupport.raw(a1, 3, Object.class, 0);
                v248[0] = v243;
                if (Long.class == 0) {
                    // goto LABEL_270;
                }
                if (Long.class == 0) {
                    // goto LABEL_270;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_270;
                }
                v254 = Long.valueOf();
                v248[1] = v254;
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                v255 = Long.valueOf();
                v248[2] = v255;
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_270;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_270;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_270;
                }
                v259 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                if (v259 != 0) {
                    Throw();
                    // label LABEL_270:
                    v264 = NativeSupport.exceptionOccurred();
                    // goto LABEL_301;
                }
                v497 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_270;
                v264 = NativeSupport.raw(a1);
                // label LABEL_301:
                v193 = env;
                v260 = NativeSupport.raw(a1, v264, NumberFormatException.class);
                // label LABEL_303:
                if (v260 != 0) {
                    // goto LABEL_305;
                }
                // label LABEL_650:
                Throw(v264);
                // goto LABEL_644;
                // label LABEL_316:
                NativeSupport.raw(a1);
                // goto LABEL_650;
                // label LABEL_300:
                v264 = NativeSupport.raw(a1);
                // goto LABEL_301;
            }
            if (Object.class == 0) {
                // goto LABEL_270;
            }
            if (lookup == 0) {
                // goto LABEL_270;
            }
            v263 = Object.lookup();
            // goto LABEL_270;
            v247 = env;
            if (Class.class == 0) {
                // goto LABEL_300;
            }
            v267 = NativeSupport.raw(a1, 3, Class.class, 0);
            v247 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_300;
            }
            NativeSupport.raw(a1, v267, 0, MethodHandles.Lookup.class);
            v247 = env;
            if (String.class == 0) {
                // goto LABEL_300;
            }
            NativeSupport.raw(a1, v267, 1, String.class);
            v247 = env;
            if (MethodType.class == 0) {
                // goto LABEL_300;
            }
            NativeSupport.raw(a1, v267, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_270;
            }
            v274 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_270;
            }
            // goto LABEL_270;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_270;
            }
            v276 = env;
            if (self.findStatic == 0) {
                v264 = NativeSupport.raw(a1);
                // goto LABEL_301;
            }
            v607 = NativeSupport.raw(a1, "d");
            v263.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_270;
            }
            v282 = env;
            v283 = NativeSupport.raw(a1, 3, Class.class, 0, v607, v274, MethodHandles.Lookup.class);
            v282 = env;
            NativeSupport.raw(a1, v283, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_299;
            }
            v288 = env;
            if (Long.TYPE == 0) {
                v301 = NativeSupport.raw(a1);
                // label LABEL_528:
                if ((v301 instanceof NumberFormatException) != 0) {
                    // label LABEL_305:
                    if (((int)(NativeSupport.raw(57506, v617))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_644;
                        }
                        if (lookup == 0) {
                            // goto LABEL_644;
                        }
                        v316 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        // goto LABEL_644;
                        if (Class.class == 0) {
                            // goto LABEL_644;
                        }
                        v318 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_644;
                        }
                        v318[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_644;
                        }
                        v318[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_644;
                        }
                        v318[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_644;
                        }
                        v325 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        // goto LABEL_644;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_644;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_644;
                        }
                        v316.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        // goto LABEL_644;
                        if (Class.class == 0) {
                            // goto LABEL_644;
                        }
                        v330 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_644;
                        }
                        v330[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_644;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_644;
                        }
                        v330[1] = Long.TYPE;
                        v330[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_644;
                        }
                        v339 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_644;
                        }
                        v341 = new Object[3];
                        v341[0] = v316;
                        v341[1] = "\u00db";
                        v341[2] = v339;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_644;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_644;
                        }
                        v617 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_644;
                        }
                        v617 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        v347 = NewGlobalRef(v617);
                        v617 = sub_46EF4360ED20(a1, 57506, v347);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_644;
                    }
                    v304 = new Object[3];
                    v304[0] = v301;
                    if (Long.class == 0) {
                        // goto LABEL_644;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_644;
                    }
                    v309 = Long.valueOf();
                    v304[1] = v309;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_644;
                    }
                    v310 = Long.valueOf();
                    v304[2] = v310;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_644;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_644;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_644;
                    }
                    v314 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_644;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_644;
                    }
                    // label LABEL_210:
                    if (v314 != 0) {
                        // goto LABEL_640;
                    }
                    if (NullPointerException.class == 0) {
                        // goto LABEL_644;
                    }
                    // goto LABEL_643;
                }
                // label LABEL_530:
                Throw(v301);
                // goto LABEL_644;
            }
            v290 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v283[1] = v290;
            v283[2] = Long.TYPE;
            // label LABEL_299:
            // goto LABEL_528;
            v282 = env;
            v295 = NativeSupport.raw(a1, 3, Object.class, 0, v283);
            v295[0] = v263;
            v295[1] = "\u00db";
            v295[2] = v293;
            v617 = InternalUtil.invokeMethodHandle();
            v617 = InternalUtil.spreadOf();
            v499 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 57500, v499);
            // goto LABEL_248;
            // goto LABEL_299;
            v301 = NativeSupport.raw(a1);
            // goto LABEL_528;
            // goto LABEL_519;
            // label LABEL_261:
            NativeSupport.raw(a1);
            // label LABEL_262:
            // goto LABEL_650;
        }
        v618 = v314.q();
        if (NativeSupport.hasException()) {
            // label LABEL_244:
            v243 = NativeSupport.exceptionOccurred();
            // goto LABEL_245;
        }
        if (v618 != 0) {
            // goto LABEL_72;
        }
        if (((int)(NativeSupport.raw(57505, v634))) != 0) {
            // goto LABEL_360;
        }
        v352 = NativeSupport.newString(0);
        if (String.class == 0) {
            // goto LABEL_270;
        }
        if (self.intern == 0) {
            // goto LABEL_270;
        }
        v634 = v352.intern();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        v354 = NewGlobalRef(v634);
        v53 = sub_46EF4360ED20(a1, 57505, v354);
        // label LABEL_360:
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_644;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
        }
        if (bp.class == 0) {
            // goto LABEL_644;
        }
        if (self.M == 0) {
            // goto LABEL_644;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        if (((int)(NativeSupport.raw(57510, v617))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_644;
            }
            if (lookup == 0) {
                // goto LABEL_644;
            }
            v626 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (CallSite.class == 0) {
                // goto LABEL_644;
            }
            if (Class.class == 0) {
                // goto LABEL_644;
            }
            v358 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_644;
            }
            v358[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_644;
            }
            v358[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_644;
            }
            v358[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_644;
            }
            v364 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (bp.class == 0) {
                // goto LABEL_644;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_644;
            }
            if (self.findStatic == 0) {
                // goto LABEL_644;
            }
            v627 = v626.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (Void.class == 0) {
                // goto LABEL_644;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_644;
            }
            if (Class.class == 0) {
                // goto LABEL_644;
            }
            v371 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_644;
            }
            v374 = env;
            NativeSupport.raw(a1, v371, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_644;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_644;
            }
            v371[1] = Long.TYPE;
            v371[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_644;
            }
            v383 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (Object.class == 0) {
                // goto LABEL_644;
            }
            v385 = new Object[3];
            v385[0] = v626;
            v385[1] = "\u00fc";
            v385[2] = v383;
            if (InternalUtil.class == 0) {
                // goto LABEL_644;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_644;
            }
            v617 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_644;
            }
            v617 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            v391 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 57510, v391);
        }
        if (Object.class == 0) {
            // goto LABEL_644;
        }
        v393 = new Object[3];
        v393[0] = self.M;
        if (Long.class == 0) {
            // goto LABEL_644;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_644;
        }
        v399 = Long.valueOf();
        v400 = env;
        NativeSupport.raw(a1, v393, 1, v399);
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        v401 = Long.valueOf();
        v393[2] = v401;
        if (NativeSupport.hasException()) {
            // goto LABEL_644;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_644;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_644;
        }
        InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_644;
        }
        v405 = -(v15 != 1);
        if (v15 >= 2) {
        }
        v635 = 1;
        // label LABEL_406:
        while (1) {
            v618 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_644;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_644;
                }
            }
            if (bp.class == 0) {
                // goto LABEL_644;
            }
            if (self.t == 0) {
                // goto LABEL_644;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (List.class == 0) {
                // goto LABEL_644;
            }
            if (self.size == 0) {
                // goto LABEL_644;
            }
            if (self.t == 0) {
                // goto LABEL_641;
            }
            v619 = self.t.size();
            if ((NativeSupport.hasException()) || (((int)v618) >= ((int)v619))) {
                // goto LABEL_644;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_644;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_644;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            v619 = 0;
            if (self.get == 0) {
                // goto LABEL_644;
            }
            if (self.t == 0) {
                // goto LABEL_641;
            }
            v618 = self.t.get(v619);
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (Ay.class == 0) {
                // goto LABEL_644;
            }
            if ((v618 instanceof Ay) == 0) {
                // goto LABEL_83;
            }
            v619 = __PAIR64__((int)(v15 >>> 32), v635);
            if (v15 < 2) {
                // goto LABEL_440;
            }
            v619 = v618;
            if (v618 == 0) {
                // goto LABEL_440;
            }
            if (((int)v631) != 0) {
                // goto LABEL_441;
            }
            if (Ay.class == 0) {
                // goto LABEL_536;
            }
            if (self.dF == 0) {
                // goto LABEL_536;
            }
            if (v618 == 0) {
                break;
            }
            v618 = v618.dF();
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            if (pt.class == 0) {
                // goto LABEL_536;
            }
            if (pt.class == 0) {
                // goto LABEL_536;
            }
            v424 = env;
            if (pt.R == 0) {
                v502 = NativeSupport.raw(a1);
                // goto LABEL_555;
            }
            v618 = NativeSupport.raw(a1, pt.class, pt.R, v618);
            if (NativeSupport.hasException()) {
                // goto LABEL_536;
            }
            // label LABEL_440:
            if (v618 == 0) {
                v491 = 0 + 1;
                // goto LABEL_511;
            }
            // label LABEL_441:
            if (self == 0) {
                v426 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_543;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_549;
                }
            }
            if (bp.class == 0) {
                // goto LABEL_541;
            }
            if (self.M == 0) {
                // goto LABEL_541;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_549;
            }
            v429 = env;
            if (FV.class == 0) {
                v503 = NativeSupport.raw(a1);
                // goto LABEL_544;
            }
            v430 = NativeSupport.raw(a1, FV.class);
            if (v430 == 0) {
                // goto LABEL_541;
            }
            v636 = 0 + 1;
            v621 = 0 + 1;
            if (Ay.class == 0) {
                // goto LABEL_541;
            }
            if (self.XE == 0) {
                // goto LABEL_541;
            }
            if (v618 == 0) {
                v426 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_543;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_541:
                v503 = NativeSupport.exceptionOccurred();
                // label LABEL_544:
                v507 = env;
                if ((NativeSupport.raw(a1, v503, NumberFormatException.class)) == 0) {
                    // goto LABEL_650;
                }
                // goto LABEL_601;
                // goto LABEL_649;
            }
            v622 = v618.XE();
            if (NativeSupport.hasException()) {
                // goto LABEL_549;
            }
            if (self.dF == 0) {
                // goto LABEL_541;
            }
            if (v618 == 0) {
                v426 = env;
                // label LABEL_548:
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_549:
                v508 = NativeSupport.exceptionOccurred();
                // goto LABEL_599;
                // label LABEL_543:
                v503 = NativeSupport.raw(a1);
                // goto LABEL_544;
            }
            v623 = v618.dF();
            if (NativeSupport.hasException()) {
                // goto LABEL_549;
            }
            if (self.d6 == 0) {
                // goto LABEL_549;
            }
            if (v618 == 0) {
                // goto LABEL_547;
            }
            v625 = v618.d6();
            if (NativeSupport.hasException()) {
                // goto LABEL_549;
            }
            if (String.class == 0) {
                // goto LABEL_549;
            }
            if (self.equals == 0) {
                // goto LABEL_549;
            }
            if (v53 == 0) {
                // goto LABEL_547;
            }
            v624 = v53.equals(v625);
            if (NativeSupport.hasException()) {
                // goto LABEL_549;
            }
            if (FV.class == 0) {
                // goto LABEL_549;
            }
            if (FV.class == 0) {
                // goto LABEL_549;
            }
            if (self. >= init>) {
                // goto LABEL_549;
            }
            if (v430 == 0) {
                // label LABEL_547:
                v426 = env;
                // goto LABEL_548;
                // label LABEL_598:
                v508 = NativeSupport.raw(a1);
                // label LABEL_599:
                v507 = env;
                if ((NativeSupport.raw(a1, v508, NumberFormatException.class)) == 0) {
                    // goto LABEL_650;
                }
                // label LABEL_601:
                if (((int)(NativeSupport.raw(57534, v617))) == 0) {
                    v557 = Object.lookup();
                    v559 = new Class[3];
                    v559[0] = MethodHandles.Lookup.class;
                    v559[1] = String.class;
                    v559[2] = MethodType.class;
                    v566 = MethodType.methodType();
                    v557.findStatic();
                    v571 = new Class[3];
                    v571[0] = Object.class;
                    v571[1] = Long.TYPE;
                    v571[2] = Long.TYPE;
                    v580 = MethodType.methodType();
                    v582 = new Object[3];
                    v582[0] = v557;
                    v582[1] = "\u00db";
                    v582[2] = v580;
                    v617 = InternalUtil.invokeMethodHandle();
                    v617 = InternalUtil.spreadOf();
                    v588 = NewGlobalRef(v617);
                    v617 = sub_46EF4360ED20(a1, 57534, v588);
                    // goto LABEL_630;
                    // goto LABEL_644;
                }
                // label LABEL_630:
                if (Object.class == 0) {
                    // goto LABEL_644;
                }
                v590 = new Object[3];
                v590[0] = v508;
                if (Long.class == 0) {
                    // goto LABEL_644;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_644;
                }
                v595 = Long.valueOf();
                v590[1] = v595;
                if (NativeSupport.hasException()) {
                    // goto LABEL_644;
                }
                v596 = Long.valueOf();
                v590[2] = v596;
                if (NativeSupport.hasException()) {
                    // goto LABEL_644;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_644;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_644;
                }
                v600 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_644;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_644;
                }
                if (v600 == 0) {
                    // goto LABEL_641;
                }
                // label LABEL_640:
                Throw();
                // goto LABEL_644;
                // label LABEL_649:
                NativeSupport.raw(a1);
                // goto LABEL_650;
            }
            super.<init>(v621);
            if (NativeSupport.hasException()) {
                // goto LABEL_549;
            }
            if (((int)(NativeSupport.raw(57533, v617))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_549;
                }
                if (lookup == 0) {
                    // goto LABEL_549;
                }
                v439 = Object.lookup();
                // goto LABEL_549;
                v441 = env;
                if (Class.class == 0) {
                    // goto LABEL_551;
                }
                v442 = NativeSupport.raw(a1, 3, Class.class, 0);
                v441 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_551;
                }
                NativeSupport.raw(a1, v442, 0, MethodHandles.Lookup.class);
                v441 = env;
                if (String.class == 0) {
                    // goto LABEL_551;
                }
                NativeSupport.raw(a1, v442, 1, String.class);
                v441 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_551;
                }
                NativeSupport.raw(a1, v442, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_549;
                }
                v448 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_549;
                }
                // goto LABEL_549;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_549;
                }
                v450 = env;
                if (self.findStatic == 0) {
                    v508 = NativeSupport.raw(a1);
                    // goto LABEL_599;
                }
                NativeSupport.raw(a1, "d");
                v644 = v439.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_549;
                }
                if (Void.class == 0) {
                    // goto LABEL_549;
                }
                v426 = env;
                if (Void.TYPE == 0) {
                    // goto LABEL_598;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v441 = env;
                // label LABEL_551:
                v508 = NativeSupport.raw(a1);
                // goto LABEL_599;
                NativeSupport.raw(a1, v457, 0, v458);
                v457[1] = v458;
                if (Long.class == 0) {
                    // goto LABEL_549;
                }
                v426 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_598;
                }
                v464 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v457[2] = v464;
                v457[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_549;
                }
                v467 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_549;
                }
                v441 = env;
                if (Object.class == 0) {
                    // goto LABEL_551;
                }
                v469 = NativeSupport.raw(a1, 3, Object.class, 0, v457, v448);
                v469[0] = v439;
                v469[1] = "\u00fc";
                v469[2] = v467;
                if (InternalUtil.class == 0) {
                    // goto LABEL_549;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_549;
                }
                v617 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_549;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_549;
                }
                v617 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_549;
                }
                v475 = NewGlobalRef(v617);
                v617 = sub_46EF4360ED20(a1, 57533, v475);
            }
            v441 = env;
            if (Object.class == 0) {
                // goto LABEL_551;
            }
            v477 = NativeSupport.raw(a1, 4, Object.class, 0);
            v477[0] = v600;
            v477[1] = 0xD1AC2FEB2CD7BA28;
            if (Long.class == 0) {
                // goto LABEL_549;
            }
            if (Long.class == 0) {
                // goto LABEL_549;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_549;
            }
            v483 = Long.valueOf();
            v477[2] = v483;
            if (NativeSupport.hasException()) {
                // goto LABEL_549;
            }
            v484 = Long.valueOf();
            v477[3] = v484;
            if (NativeSupport.hasException()) {
                // goto LABEL_549;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_549;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_549;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_549;
            }
            InternalUtil.invokeSpread();
            v489 = env;
            if (NativeSupport.hasException()) {
                v508 = NativeSupport.raw(a1);
                // goto LABEL_599;
            }
            v490 = NativeSupport.raw(a1);
            if (v490 != 0) {
                // goto LABEL_549;
            }
            // label LABEL_511:
            v618 = v618;
            if (v618 == 0) {
                // goto LABEL_644;
            }
            v410 = 0 + 1;
            if (0 >= 0xFF) {
                // goto LABEL_406;
            }
        }
        v501 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_536:
            v502 = NativeSupport.exceptionOccurred();
        } else {
            v502 = NativeSupport.raw(a1);
        }
        // label LABEL_555:
        v507 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_649;
        }
        if ((NativeSupport.raw(a1, v502, NumberFormatException.class)) == 0) {
            // goto LABEL_650;
        }
        if (((int)(NativeSupport.raw(57530, v617))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_644;
            }
            if (lookup == 0) {
                // goto LABEL_644;
            }
            v511 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            // goto LABEL_644;
            if (Class.class == 0) {
                // goto LABEL_644;
            }
            v513 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_644;
            }
            v513[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_644;
            }
            v513[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_644;
            }
            v513[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_644;
            }
            v520 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            // goto LABEL_644;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_644;
            }
            if (self.findStatic == 0) {
                // goto LABEL_644;
            }
            v511.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            // goto LABEL_644;
            if (Class.class == 0) {
                // goto LABEL_644;
            }
            v525 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_644;
            }
            v525[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_644;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_644;
            }
            v525[1] = Long.TYPE;
            v525[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_644;
            }
            v534 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (Object.class == 0) {
                // goto LABEL_644;
            }
            v536 = new Object[3];
            v536[0] = v511;
            v536[1] = "\u00db";
            v536[2] = v534;
            if (InternalUtil.class == 0) {
                // goto LABEL_644;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_644;
            }
            v617 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_644;
            }
            v617 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_644;
            }
            v542 = NewGlobalRef(v617);
            v617 = sub_46EF4360ED20(a1, 57530, v542);
        }
        v544 = new Object[3];
        v544[0] = v502;
        v549 = Long.valueOf();
        v544[1] = v549;
        v550 = Long.valueOf();
        v544[2] = v550;
        v554 = InternalUtil.invokeSpread();
        if (v554 != 0) {
            // goto LABEL_640;
        }
        // label LABEL_643:
        // label LABEL_644:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3662a2c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean j(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v21;
            int v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v39;
            int v40;
            long v42;
            long v48;
            long v51;
            long v57;
            long v59;
            long v65;
            long v68;
            long v73;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v101;
            long v102;
            long v105;
            long v107;
            long v109;
            long v116;
            long v121;
            long v130;
            long v132;
            long v138;
            long v142;
            long v143;
            long v146;
            long v149;
            long v150;
            long v156;
            long v157;
            long v161;
            byte v162;
            long v164;
            long v165;
            long v167;
            long v170;
            long v174;
            long v176;
            long v182;
            long v183;
            long v188;
            long v190;
            long v193;
            long v195;
            long v201;
            long v204;
            long v209;
            long v210;
            long v214;
            long v215;
            long v219;
            long v221;
            long v228;
            long v233;
            long v242;
            long v244;
            long v251;
            long v254;
            long v257;
            long v262;
            Object[] v263 = new Object[7];
            long v264;
            long v267;

        if (arg0 == 0) {
            // goto LABEL_211;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_212;
        }
        if ((arg0[0] instanceof CF0) == 0) {
            // label LABEL_67:
            // label LABEL_68:
            // goto LABEL_212;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_68;
        }
        if (arg0[1] == 0) {
            // label LABEL_211:
            // label LABEL_212:
            return false;
        }
        v16 = arg0[1].longValue();
        v20 = bp.n ^ v16;
        v21 = v20 ^ 0x1966B34B41D6;
        v22 = v20 ^ 0xB34B41D6;
        if (((int)(NativeSupport.raw(57537, v262))) == 0) {
            v267 = Object.lookup();
            return false;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v73 = MethodType.methodType();
            v267.findStatic();
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v267;
            v91[1] = "\u00db";
            v91[2] = v89;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 57537, v97);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (self.l != 0) {
            if ((self.l.get() instanceof DE) != 0) {
                v39 = self.l.get();
                v40 = v34.intValue();
                if (v40 != 0) {
                    // goto LABEL_40;
                }
                if (v40 == 0) {
                    return false;
                }
                if ((self.l.get()) != 0) {
                    if ((self.l.get().R()) == 0) {
                        return false;
                    }
                    // label LABEL_40:
                    if (DE.class == 0) {
                        // goto LABEL_109;
                    }
                    if (self.R == 0) {
                        // goto LABEL_109;
                    }
                    if (v39 != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        v42 = v39.R();
                        if (Object.class == 0) {
                            // goto LABEL_109;
                        }
                        // goto LABEL_109;
                        if (Integer.class == 0) {
                            // goto LABEL_109;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_109;
                        }
                        v48 = env;
                        if (Integer.valueOf == 0) {
                            // label LABEL_247:
                            v102 = NativeSupport.raw(a1);
                            // label LABEL_110:
                            v105 = env;
                            if ((NativeSupport.raw(a1, v102, NumberFormatException.class)) != 0) {
                                if (((int)(NativeSupport.raw(57544, v262))) == 0) {
                                    v107 = Object.lookup();
                                    return false;
                                    v109 = new Class[3];
                                    v109[0] = MethodHandles.Lookup.class;
                                    v109[1] = String.class;
                                    v109[2] = MethodType.class;
                                    v116 = MethodType.methodType();
                                    return false;
                                    v107.findStatic();
                                    return false;
                                    v121 = new Class[3];
                                    v121[0] = Object.class;
                                    v121[1] = Long.TYPE;
                                    v121[2] = Long.TYPE;
                                    v130 = MethodType.methodType();
                                    v132 = new Object[3];
                                    v132[0] = v107;
                                    v132[1] = "\u00db";
                                    v132[2] = v130;
                                    v262 = InternalUtil.invokeMethodHandle();
                                    v262 = InternalUtil.spreadOf();
                                    v138 = NewGlobalRef(v262);
                                    // label LABEL_246:
                                    v262 = sub_46EF4360ED20(a1, 57544, v138);
                                    // goto LABEL_200;
                                }
                                // goto LABEL_200;
                            }
                            // label LABEL_216:
                            v215 = env;
                            // goto LABEL_217;
                            // label LABEL_215:
                            NativeSupport.raw(a1);
                            // goto LABEL_216;
                        }
                        if (NativeSupport.hasException()) {
                            // label LABEL_109:
                            v102 = NativeSupport.exceptionOccurred();
                            // goto LABEL_110;
                        }
                        v264 = 4;
                        v51 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+6);
                        if (v22 != 0) {
                            v22[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_109;
                            }
                            if (arg0[0] != 0) {
                                arg0[0][0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_109;
                                }
                                if (v20 != 0) {
                                    v20[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    v57 = Integer.valueOf(0x9CCB485DC7B0F74F);
                                    if (0x9CCB485DC7B0F74F != 0) {
                                        0x9CCB485DC7B0F74F[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_109;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_109;
                                        }
                                        v59 = Integer.valueOf(v102);
                                        if (v102 != 0) {
                                            v102[0] = /*value unresolved*/ null;
                                            v48 = env;
                                            return false;
                                            // goto LABEL_109;
                                            // goto LABEL_247;
                                            // goto LABEL_109;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    v101 = env;
                    if (NullPointerException.class == 0) {
                        v102 = NativeSupport.raw(a1);
                        // goto LABEL_110;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_109;
                } else {
                    v142 = env;
                    if (NullPointerException.class == 0) {
                        v143 = NativeSupport.raw(a1);
                        // label LABEL_145:
                        v146 = env;
                        if (NumberFormatException.class != 0) {
                            if ((NativeSupport.raw(a1, v143, NumberFormatException.class)) == 0) {
                                v162 = v143 instanceof NumberFormatException;
                                // label LABEL_197:
                                if (v162 == 0) {
                                    // goto LABEL_216;
                                }
                                // label LABEL_199:
                                if (((int)(NativeSupport.raw(57542, v262))) == 0) {
                                    v219 = Object.lookup();
                                    return false;
                                    v221 = new Class[3];
                                    v221[0] = MethodHandles.Lookup.class;
                                    v221[1] = String.class;
                                    v221[2] = MethodType.class;
                                    v228 = MethodType.methodType();
                                    return false;
                                    v219.findStatic();
                                    return false;
                                    v233 = new Class[3];
                                    v233[0] = Object.class;
                                    v233[1] = Long.TYPE;
                                    v233[2] = Long.TYPE;
                                    v242 = MethodType.methodType();
                                    v244 = new Object[3];
                                    v244[0] = v219;
                                    v244[1] = "\u00db";
                                    v244[2] = v242;
                                    v262 = InternalUtil.invokeMethodHandle();
                                    v262 = InternalUtil.spreadOf();
                                    v138 = NewGlobalRef(v262);
                                    // goto LABEL_246;
                                }
                                // label LABEL_200:
                                v204 = new Object[3];
                                v204[0] = v143;
                                v209 = Long.valueOf();
                                v204[1] = v209;
                                v210 = Long.valueOf();
                                v204[2] = v210;
                                v214 = InternalUtil.invokeSpread();
                                if (v214 != 0) {
                                    v215 = env;
                                    // label LABEL_217:
                                    NativeSupport.raw(a1);
                                    return false;
                                }
                                // goto LABEL_211;
                                return false;
                            }
                            if (((int)(NativeSupport.raw(57540, v262))) != 0) {
                                // label LABEL_148:
                                v149 = env;
                                v150 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v150[0] = v143;
                                v156 = Long.valueOf();
                                v150[1] = v156;
                                v157 = Long.valueOf();
                                v150[2] = v157;
                                v161 = InternalUtil.invokeSpread();
                                if (v161 != 0) {
                                    Throw();
                                } else {
                                    v251 = env;
                                    if (NullPointerException.class == 0) {
                                        v165 = NativeSupport.raw(a1);
                                        // goto LABEL_195;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // goto LABEL_167;
                                // goto LABEL_194;
                            }
                            // label LABEL_167:
                            v165 = NativeSupport.exceptionOccurred();
                            // label LABEL_195:
                            v105 = env;
                            if (NumberFormatException.class == 0) {
                                // goto LABEL_215;
                            }
                            v162 = NativeSupport.raw(a1, v165, NumberFormatException.class);
                            // goto LABEL_197;
                            v149 = env;
                            if (Class.class == 0) {
                                // goto LABEL_194;
                            }
                            v167 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v149 = env;
                            // label LABEL_194:
                            v165 = NativeSupport.raw(a1);
                            // goto LABEL_195;
                            NativeSupport.raw(a1, v167, 2, v170);
                            if (methodType == 0) {
                                // goto LABEL_167;
                            }
                            v174 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            // goto LABEL_167;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_167;
                            }
                            v176 = env;
                            if (self.findStatic == 0) {
                                v165 = NativeSupport.raw(a1);
                                // goto LABEL_195;
                            }
                            v257 = NativeSupport.raw(a1, "d");
                            v164.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            v182 = env;
                            v183 = NativeSupport.raw(a1, 3, Class.class, 0, v257, v174, MethodHandles.Lookup.class, v262);
                            v182 = env;
                            NativeSupport.raw(a1, v183, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_193;
                            }
                            v188 = env;
                            if (Long.TYPE == 0) {
                                v201 = NativeSupport.raw(a1);
                                // goto LABEL_252;
                            }
                            v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v183[1] = v190;
                            v183[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_193;
                            }
                            v193 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_193;
                            }
                            v182 = env;
                            v195 = NativeSupport.raw(a1, 3, Object.class, 0, v183);
                            v195[0] = v164;
                            v195[1] = "\u00db";
                            v195[2] = v193;
                            v262 = InternalUtil.invokeMethodHandle();
                            v262 = InternalUtil.spreadOf();
                            v254 = NewGlobalRef(v262);
                            v262 = sub_46EF4360ED20(a1, 57540, v254);
                            // goto LABEL_148;
                            // label LABEL_193:
                            v201 = NativeSupport.exceptionOccurred();
                            // label LABEL_252:
                            if ((v201 instanceof NumberFormatException) == 0) {
                                v215 = env;
                                // goto LABEL_217;
                            }
                            // goto LABEL_199;
                            v201 = NativeSupport.raw(a1);
                            // goto LABEL_252;
                            NativeSupport.exceptionOccurred();
                        } else {
                            NativeSupport.raw(a1);
                        }
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v143 = NativeSupport.exceptionOccurred();
                // goto LABEL_145;
            }
            // goto LABEL_67;
        }
        // goto LABEL_211;
    }

    // native EA: 0x46ef3662d160  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int x(Object[] arg0) {
            byte v12;
            long v27;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            int v45;
            int v47;
            int v63;
            int v64;
            long v67;
            long v70;
            long v75;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v102;
            long v105;
            long v107;
            long v112;
            long v113;
            long v117;
            long v120;
            long v122;
            long v129;
            long v134;
            long v143;
            long v145;
            long v151;
            long v156;
            long v157;
            long v158;
            long v159;
            long v161;

        v158 = 3;
        if (arg0 == 0) {
            // goto LABEL_115;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_116;
        }
        if (CF0.class == 0) {
            // goto LABEL_118;
        }
        if ((arg0[3] instanceof CF0) == 0) {
            // goto LABEL_66;
        }
        v158 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Integer.class == 0) {
            // goto LABEL_118;
        }
        v12 = arg0[0] instanceof Integer;
        if (v12 == 0) {
            // goto LABEL_67;
        }
        if (Integer.class == 0) {
            // goto LABEL_118;
        }
        if (self.intValue == 0) {
            // goto LABEL_118;
        }
        if (arg0[0] == 0) {
            // goto LABEL_115;
        }
        v157 = arg0[0].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v158 = 1;
        if (arg0 == 0) {
            // goto LABEL_115;
        }
        if ((((int)v158) >= arg0.length) || ((v158 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v157 = arg0[v158];
        if ((v157 instanceof Integer) == 0) {
            // goto LABEL_66;
        }
        if (v157 == 0) {
            // goto LABEL_115;
        }
        v157 = v157.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v158 = 2;
        if (arg0 == 0) {
            // goto LABEL_115;
        }
        if ((((int)v158) >= arg0.length) || ((v158 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v157 = arg0[v158];
        if (List.class == 0) {
            // goto LABEL_118;
        }
        if ((v157 instanceof List) == 0) {
            // goto LABEL_66;
        }
        v158 = 4;
        if (arg0 == 0) {
            // label LABEL_115:
            // label LABEL_116:
            // goto LABEL_118;
        }
        if ((((int)v158) >= arg0.length) || ((v158 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v157 = arg0[v158];
        if ((v157 instanceof Integer) == 0) {
            // label LABEL_66:
            // label LABEL_67:
            // goto LABEL_116;
        }
        if (v157 == 0) {
            // goto LABEL_115;
        }
        v157 = v157.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v27 = (int)v157;
        v158 = 32;
        v156 = (v27 | (v157 << 48)) | (((long)v157) << 32);
        if (bp.class == 0) {
            // goto LABEL_118;
        }
        if (bp.n == 0) {
            // goto LABEL_118;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v31 = v156 ^ bp.n;
        if (((int)(NativeSupport.raw(57545, v159))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            if (lookup == 0) {
                // goto LABEL_118;
            }
            v161 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            // goto LABEL_118;
            if (Class.class == 0) {
                // goto LABEL_118;
            }
            v67 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            v70 = env;
            NativeSupport.raw(a1, v67, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_118;
            }
            v67[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_118;
            }
            v67[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_118;
            }
            v75 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_118;
            }
            if (self.findStatic == 0) {
                // goto LABEL_118;
            }
            v161.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (Integer.class == 0) {
                // goto LABEL_118;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_118;
            }
            if (Class.class == 0) {
                // goto LABEL_118;
            }
            v82 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_118;
            }
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_118;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (Object.class == 0) {
                // goto LABEL_118;
            }
            v93 = new Object[3];
            v93[0] = v161;
            v93[1] = "\u00db";
            v93[2] = v91;
            if (InternalUtil.class == 0) {
                // goto LABEL_118;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_118;
            }
            v159 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_118;
            }
            v159 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            v99 = NewGlobalRef(v159);
            v159 = sub_46EF4360ED20(a1, 57545, v99);
        }
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        v33 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_118;
        }
        v38 = Long.valueOf();
        v33[0] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v39 = Long.valueOf();
        v33[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_118;
        }
        v43 = InternalUtil.invokeSpread();
        // label LABEL_118:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return 0;
        v161 = v27;
        while (1) {
            if (self.size == 0) {
                // goto LABEL_118;
            }
            if (v31 == 0) {
                // goto LABEL_115;
            }
            v157 = v31.size();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (0x2C1698B18AABDD42 >= ((int)v157)) {
                // label LABEL_58:
                v156 = v161;
                if (((int)v161) < 0) {
                    v156 = -1;
                    if (0 != 0) {
                        // goto LABEL_124;
                    }
                    return 0;
                }
                v63 = 0 + 1;
                if (v63 >= 0x100) {
        }
            }
            v157 = 0;
            if (List.class == 0) {
                // goto LABEL_100;
            }
            if (self.get == 0) {
                // goto LABEL_100;
            }
            if (v157 == 0) {
                v101 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_100:
                    v102 = NativeSupport.exceptionOccurred();
                } else {
                    v102 = NativeSupport.raw(a1);
                }
                v105 = env;
                if (NumberFormatException.class != 0) {
                    if ((NativeSupport.raw(a1, v102, NumberFormatException.class)) != 0) {
                        if (((int)(NativeSupport.raw(57546, v159))) != 0) {
                            // goto LABEL_104;
                        }
                        v120 = Object.lookup();
                        v122 = new Class[3];
                        v122[0] = MethodHandles.Lookup.class;
                        v122[1] = String.class;
                        v122[2] = MethodType.class;
                        v129 = MethodType.methodType();
                        v120.findStatic();
                        v134 = new Class[3];
                        v134[0] = Object.class;
                        v134[1] = Long.TYPE;
                        v134[2] = Long.TYPE;
                        v143 = MethodType.methodType();
                        v145 = new Object[3];
                        v145[0] = v120;
                        v145[1] = "\u00db";
                        v145[2] = v143;
                        v159 = InternalUtil.invokeMethodHandle();
                        v159 = InternalUtil.spreadOf();
                        v151 = NewGlobalRef(v159);
                        v159 = sub_46EF4360ED20(a1, 57546, v151);
                        // label LABEL_104:
                        v107 = new Object[3];
                        v107[0] = v102;
                        v112 = Long.valueOf();
                        v107[1] = v112;
                        v113 = Long.valueOf();
                        v107[2] = v113;
                        v117 = InternalUtil.invokeSpread();
                        if (v117 == 0) {
                            // goto LABEL_115;
                        }
                        Throw();
                        // goto LABEL_118;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v102);
                // goto LABEL_118;
            }
            v156 = v117.get(&0x2C0F15A5B498478B);
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (v156 == arg0[3]) {
                break;
            }
            v47 = 0 + 1;
            v156 = v45;
            if (v45 != 0) {
                // goto LABEL_58;
            }
            v64 = v63 + 1;
            if (v64 >= 0x100) {
            }
            v156 = v47;
            if (List.class == 0) {
                // goto LABEL_118;
            }
        }
        v156 = 0;
        if (0 != 0) {
            // label LABEL_124:
            PopLocalFrame(0, arg0, arg0[3]);
        }
    }

    // native EA: 0x46ef3662ebe0  (([Ljava/lang/Object;)La/Ii;)
    // lift confidence: low
    private static Ii R(Object[] arg0) {
            long v7;
            byte v12;
            long v21;

        v7 = new Ii();
        if (v7 == 0) {
            return null;
        }
        super.<init>();
        if (arg0 == 0) {
            // label LABEL_16:
            // goto LABEL_19;
        }
        if (arg0.length <= 0) {
        } else {
            v12 = arg0[0] instanceof Integer;
            if (v12 != 0) {
                if (arg0[0] != 0) {
                    v21 = arg0[0].intValue();
                    v7.Z(v21);
                    return null;
                }
                // goto LABEL_16;
            }
        }
        // label LABEL_19:
    }

    // native EA: 0x46ef3662eec0  (([Ljava/lang/Object;)La/bF;)
    // lift confidence: low
    private static bF K(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            long v23;
            long v28;
            long v29;
            long v33;
            byte v39;
            long v42;
            long v46;
            long v51;
            long v52;
            long v56;
            long v57;
            long v59;
            long v64;
            long v65;
            long v69;
            long v74;
            long v76;
            long v83;
            long v88;
            long v98;
            long v100;
            long v106;
            long v108;
            long v113;
            long v114;
            long v118;
            long v121;
            long v123;
            long v130;
            long v135;
            long v138;
            long v146;
            long v148;
            long v154;
            long v156;
            long v158;
            long v165;
            long v170;
            long v173;
            long v185;
            long v187;
            long v193;
            long v194;
            long v196;
            long v198;
            long v200;
            long v206;
            long v211;
            long v221;
            long v223;
            long v227;
            long v240;
            long v241;
            long v243;
            long v244;
            long v245;
            long v248;

        v244 = 3;
        if (arg0 == 0) {
            // goto LABEL_110;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_111;
        }
        v10 = arg0[3] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_114;
        }
        if (arg0[3] == 0) {
            // goto LABEL_110;
        }
        v243 = arg0[3].longValue();
        v17 = bp.n ^ v243;
        v19 = new bF();
        if (v19 == 0) {
            return null;
        }
        v245 = 0;
        if ((((int)v245) >= arg0.length) || ((v245 & 0x80000000) != 0)) {
            // goto LABEL_3;
        }
        v244 = arg0[v245];
        if ((v244 instanceof String) == 0) {
            // goto LABEL_116;
        }
        if (((int)(NativeSupport.raw(57547, v240))) == 0) {
            v121 = Object.lookup();
            return null;
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v130 = MethodType.methodType();
            return null;
            v121.findStatic();
            return null;
            v135 = new Class[3];
            v138 = env;
            NativeSupport.raw(a1, v135, 0, Object.class);
            v135[1] = Long.TYPE;
            v135[2] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v121;
            v148[1] = "\u00db";
            v148[2] = v146;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 57547, v154);
        }
        v23 = new Object[3];
        v23[0] = v244;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            // label LABEL_110:
            // goto LABEL_111;
        }
        super.<init>(v33);
        v244 = 1;
        if ((((int)v244) >= arg0.length) || (((int)v244) < 0)) {
            // goto LABEL_3;
        }
        v243 = arg0[v244];
        v39 = v243 instanceof Integer;
        if (v39 == 0) {
            // label LABEL_114:
            // label LABEL_115:
            // label LABEL_111:
            // goto LABEL_112;
        }
        if (v243 == 0) {
            // goto LABEL_110;
        }
        v243 = v243.intValue();
        if (((int)(NativeSupport.raw(57548, v240))) == 0) {
            v156 = Object.lookup();
            return null;
            v158 = new Class[3];
            v158[0] = MethodHandles.Lookup.class;
            v158[1] = String.class;
            v158[2] = MethodType.class;
            v165 = MethodType.methodType();
            return null;
            v156.findStatic();
            return null;
            v170 = new Class[4];
            v173 = env;
            NativeSupport.raw(a1, v170, 0, Object.class);
            v170[1] = Integer.TYPE;
            v170[2] = Long.TYPE;
            v170[3] = Long.TYPE;
            v185 = MethodType.methodType();
            v187 = new Object[3];
            v187[0] = v156;
            v187[1] = "\u00fc";
            v187[2] = v185;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 57548, v193);
        }
        v42 = new Object[4];
        v42[0] = v19;
        v46 = Integer.valueOf();
        v42[1] = v46;
        v51 = Long.valueOf();
        v42[2] = v51;
        v52 = Long.valueOf();
        v42[3] = v52;
        v56 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(57550, v248))) != 0) {
        } else {
            v194 = NativeSupport.newString(0);
            v248 = v194.intern();
            v196 = NewGlobalRef(v248);
            v57 = sub_46EF4360ED20(a1, 57550, v196);
        }
        if (((int)(NativeSupport.raw(57551, v240))) == 0) {
            v198 = Object.lookup();
            return null;
            v200 = new Class[3];
            v200[0] = MethodHandles.Lookup.class;
            v200[1] = String.class;
            v200[2] = MethodType.class;
            v206 = MethodType.methodType();
            return null;
            v241 = v198.findStatic();
            return null;
            v211 = new Class[4];
            v211[0] = Object.class;
            v211[1] = Object.class;
            v211[2] = Long.TYPE;
            v211[3] = Long.TYPE;
            v221 = MethodType.methodType();
            v223 = new Object[3];
            v223[0] = v198;
            v223[1] = "\u00fc";
            v223[2] = v221;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v227 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 57551, v227);
        }
        v59 = new Object[4];
        v59[0] = v56;
        v59[1] = v57;
        v64 = Long.valueOf();
        v59[2] = v64;
        v65 = Long.valueOf();
        v59[3] = v65;
        v69 = InternalUtil.invokeSpread();
        if ((v69 instanceof bF) == 0) {
            // label LABEL_116:
            // goto LABEL_115;
        }
        v244 = 2;
        if ((((int)v244) >= arg0.length) || (((int)v244) < 0)) {
            // goto LABEL_208;
        }
        v243 = arg0[v244];
        if ((v243 instanceof String) == 0) {
            // label LABEL_208:
            // label LABEL_112:
            return null;
        }
        if (((int)(NativeSupport.raw(57553, v240))) == 0) {
            v74 = Object.lookup();
            return null;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            return null;
            v74.findStatic();
            return null;
            v88 = new Class[4];
            v88[0] = Object.class;
            v88[1] = Object.class;
            v88[2] = Long.TYPE;
            v88[3] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v74;
            v100[1] = "\u00fc";
            v100[2] = v98;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 57553, v106);
        }
        v108 = new Object[4];
        v108[0] = v69;
        v108[1] = v243;
        v113 = Long.valueOf();
        v108[2] = v113;
        v114 = Long.valueOf();
        v108[3] = v114;
        v118 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36631990  (([Ljava/lang/Object;)La/iG;)
    // lift confidence: low
    private static iG b(Object[] arg0) {
            byte v7;
            long v11;
            long v17;
            long v19;
            byte v22;
            long v29;
            long v33;
            long v38;
            long v39;
            long v45;
            long v49;
            long v54;
            long v55;
            long v65;
            long v67;
            long v73;
            long v81;
            long v92;
            long v95;
            long v97;
            long v103;
            long v106;
            long v108;
            long v115;
            long v123;
            long v136;
            long v138;
            long v144;
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;

        v151 = 0;
        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if (arg0.length <= 0) {
            // goto LABEL_62;
        }
        v7 = arg0[0] instanceof Integer;
        if (v7 == 0) {
            // label LABEL_63:
            // label LABEL_64:
            // label LABEL_65:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_61;
        }
        v150 = arg0[0].intValue();
        v11 = (int)v150;
        v151 = 1;
        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if ((((int)v151) >= arg0.length) || (((int)v151) < 0)) {
            // label LABEL_62:
            // goto LABEL_65;
        }
        v150 = arg0[v151];
        if ((v150 instanceof Integer) == 0) {
            // goto LABEL_64;
        }
        if (v150 == 0) {
            // label LABEL_61:
            // goto LABEL_65;
        }
        v150 = v150.intValue();
        v151 = 32;
        v150 = (int)v150;
        v149 = ((int)v150) | ((long)(v11 << 32));
        v17 = v149 ^ bp.n;
        v19 = new iG();
        if (v19 == 0) {
            return null;
        }
        v152 = 2;
        if ((((int)v152) >= arg0.length) || (((int)v152) < 0)) {
            // goto LABEL_62;
        }
        v151 = arg0[v152];
        v22 = v151 instanceof Uj;
        if (v22 == 0) {
            // goto LABEL_63;
        }
        if (v19 == 0) {
            // goto LABEL_61;
        }
        super.<init>(v151);
        v150 = 1;
        if (((int)(NativeSupport.raw(57549, v148))) == 0) {
            v65 = Object.lookup();
            return null;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v73 = MethodType.methodType();
            return null;
            v65.findStatic();
            v81 = new Class[4];
            v81[0] = Object.class;
            v81[1] = Boolean.TYPE;
            v92 = GetStaticObjectField(Long.class);
            v81[2] = v92;
            v81[3] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v65;
            v97[1] = "\u00fc";
            v97[2] = v95;
            v148 = InternalUtil.invokeMethodHandle();
            v148 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(env, 57549, v103);
        }
        v29 = new Object[4];
        v29[0] = v19.C;
        v33 = Boolean.valueOf();
        v29[1] = v33;
        v38 = Long.valueOf();
        v29[2] = v38;
        v39 = Long.valueOf();
        v29[3] = v39;
        InternalUtil.invokeSpread();
        v150 = 1;
        if (((int)(NativeSupport.raw(57552, v148))) == 0) {
            v106 = Object.lookup();
            return null;
            v108 = new Class[3];
            v108[0] = MethodHandles.Lookup.class;
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v115 = MethodType.methodType();
            return null;
            v106.findStatic();
            v123 = new Class[4];
            v123[0] = Object.class;
            v123[1] = Boolean.TYPE;
            v123[2] = Long.TYPE;
            v123[3] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v106;
            v138[1] = "\u00fc";
            v138[2] = v136;
            v148 = InternalUtil.invokeMethodHandle();
            v148 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(env, 57552, v144);
        }
        v45 = new Object[4];
        v45[0] = v19.Y;
        v49 = Boolean.valueOf();
        v45[1] = v49;
        v54 = Long.valueOf();
        v45[2] = v54;
        v55 = Long.valueOf();
        v45[3] = v55;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef366333e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void h(Object[] arg0) {
            byte v10;
            long v13;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v38;
            long v39;
            long v43;
            byte v46;
            long v54;
            long v56;
            long v59;
            long v65;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v88;
            long v91;
            long v96;
            long v99;
            long v102;
            long v110;
            long v112;
            long v116;
            long v122;
            long v123;
            long v125;
            long v129;

        v129 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_44;
        }
        v13 = arg0[1].longValue();
        v18 = v13 ^ bp.n;
        if (((int)(NativeSupport.raw(57554, v122))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v65 = MethodType.methodType();
            v123 = v54.findStatic();
            return;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "\u00db";
            v79[2] = v77;
            v122 = InternalUtil.invokeMethodHandle();
            v122 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(a1, 57554, v85);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(57555, v122))) == 0) {
            v123 = Object.lookup();
            return;
            v88 = new Class[3];
            v91 = env;
            NativeSupport.raw(a1, v88, 0, MethodHandles.Lookup.class);
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v96 = MethodType.methodType();
            return;
            v125 = v123.findStatic();
            return;
            v99 = new Class[3];
            v102 = env;
            NativeSupport.raw(a1, v99, 0, Object.class);
            v99[1] = Long.TYPE;
            v99[2] = Long.TYPE;
            v110 = MethodType.methodType();
            v112 = new Object[3];
            v112[0] = v123;
            v112[1] = "\u00fc";
            v112[2] = v110;
            v122 = InternalUtil.invokeMethodHandle();
            v122 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(a1, 57555, v116);
        }
        v32 = new Object[3];
        v32[0] = v30;
        v38 = Long.valueOf();
        v32[1] = v38;
        v39 = Long.valueOf();
        v32[2] = v39;
        v43 = InternalUtil.invokeSpread();
        v129 = 0;
        if (arg0.length <= 0) {
        } else {
            v46 = arg0[0] instanceof Runnable;
            if (v46 != 0) {
                if (v43 != 0) {
                    v43.execute(arg0[0]);
                    return;
                }
                // label LABEL_44:
                // goto LABEL_45;
            }
        }
        // label LABEL_45:
    }

    // native EA: 0x46ef36688000  ((JZLa/DE;La/DE;)V)
    // lift confidence: low
    private void lambda$commit$2(long arg0, boolean arg1, DE arg2, DE arg3) {
            long v14;
            long v16;
            long v20;
            long v24;
            long v28;
            long v32;
            long v36;
            long v41;
            long v51;
            long v86;
            long v87;
            long v107;
            long v109;
            long v114;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            int v133;
            long v135;

        v14 = arg0 ^ bp.n;
        v133 = ((int)v14) ^ 0x4F06;
        if (((int)(NativeSupport.raw(57556, v130))) == 0) {
            v131 = Object.lookup();
            v51 = env;
            v129 = NativeSupport.raw(a1, Void.class);
            v135 = new Class[0];
            v135 = MethodType.methodType();
            v125 = new Class[6];
            v125[0] = DE.class;
            v125[1] = Integer.TYPE;
            v125[2] = Boolean.TYPE;
            v125[3] = Character.TYPE;
            v125[4] = Integer.TYPE;
            v125[5] = DE.class;
            v125 = MethodType.methodType();
            v125 = MethodHandleNatives.linkMethodHandleConstant();
            v127 = new Class[0];
            v128 = MethodType.methodType();
            v126 = new Class[6];
            v126[0] = MethodHandles.Lookup.class;
            v126[1] = String.class;
            v126[2] = MethodType.class;
            v126[3] = MethodType.class;
            v126[4] = MethodHandle.class;
            v126[5] = MethodType.class;
            v127 = MethodType.methodType();
            v127 = v131.findStatic();
            v86 = new Class[7];
            v87 = env;
            NativeSupport.raw(a1, v86, 0, bp.class);
            v86[1] = DE.class;
            v86[2] = Integer.TYPE;
            v86[3] = Boolean.TYPE;
            v86[4] = Character.TYPE;
            v86[5] = Integer.TYPE;
            v86[6] = DE.class;
            v107 = MethodType.methodType();
            v109 = new Object[6];
            v109[0] = v131;
            v109[1] = "run";
            v109[2] = v107;
            v109[3] = v135;
            v109[4] = v125;
            v109[5] = v128;
            v130 = InternalUtil.invokeMethodHandle();
            v130 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(a1, 57556, v114);
        }
        v16 = new Object[7];
        v16[0] = self;
        v16[1] = arg3;
        v20 = Integer.valueOf();
        v16[2] = v20;
        v24 = Boolean.valueOf();
        v16[3] = v24;
        v28 = Character.valueOf();
        v16[4] = v28;
        v32 = Integer.valueOf();
        v16[5] = v32;
        v16[6] = arg2;
        v36 = InternalUtil.invokeSpread();
        v41 = Long.valueOf(v14 ^ 0x21DB8EB58C25);
        // [invalid target] v14 ^ 0x21DB8EB58C25[0] = /*value unresolved*/ null;
        if (v36 != 0) {
            v36[0] = /*value unresolved*/ null;
            bp.h(v36);
        }
    }

    // native EA: 0x46ef36634810  ((La/DE;IZCILa/DE;)V)
    // lift confidence: low
    private void lambda$commit$3(DE arg0, int arg1, boolean arg2, char arg3, int arg4, DE arg5) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticVoidMethodA x2, ExceptionCheck x1164, ExceptionClear x391, ExceptionOccurred x394, GetArrayLength x61, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x340, IsInstanceOf x370, NewGlobalRef x116, NewIntArray x4, NewObjectArray x463, NewStringUTF x232, SetIntArrayRegion x61, SetObjectArrayElement x1173, Throw x18, ThrowNew x51
        return;
    }

    // native EA: 0x46ef36689850  ((JLjava/lang/String;La/DE;)V)
    // lift confidence: low
    private void lambda$commit$0(long arg0, String arg1, DE arg2) {
            long v13;
            long v15;
            long v19;
            long v23;
            long v28;
            long v39;
            long v46;
            long v54;
            long v60;
            long v65;
            long v68;
            long v75;
            long v81;
            long v89;
            long v92;
            long v98;
            long v106;
            long v107;
            long v108;
            long v110;
            long v112;
            long v113;
            long v114;

        v13 = arg0 ^ bp.n;
        if (((int)(NativeSupport.raw(57557, v108))) == 0) {
            v114 = Object.lookup();
            v39 = env;
            v107 = NativeSupport.raw(a1, Void.class);
            v113 = new Class[0];
            v113 = MethodType.methodType();
            v46 = new Class[3];
            v46[0] = Long.TYPE;
            v46[1] = DE.class;
            v46[2] = String.class;
            v54 = MethodType.methodType();
            v110 = MethodHandleNatives.linkMethodHandleConstant();
            v60 = new Class[0];
            v112 = MethodType.methodType();
            v65 = new Class[6];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v65[3] = MethodType.class;
            v65[4] = MethodHandle.class;
            v65[5] = MethodType.class;
            v75 = MethodType.methodType();
            v106 = v114.findStatic();
            v81 = new Class[4];
            v81[0] = bp.class;
            v81[1] = Long.TYPE;
            v81[2] = DE.class;
            v81[3] = String.class;
            v89 = MethodType.methodType();
            v92 = new Object[6];
            v92[0] = v114;
            v92[1] = "run";
            v92[2] = v89;
            v92[3] = v113;
            v92[4] = v110;
            v92[5] = v112;
            v108 = InternalUtil.invokeMethodHandle();
            v108 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(a1, 57557, v98);
        }
        v15 = new Object[4];
        v15[0] = self;
        v19 = Long.valueOf();
        v15[1] = v19;
        v15[2] = arg2;
        v15[3] = arg1;
        v23 = InternalUtil.invokeSpread();
        v28 = Long.valueOf(v13 ^ 0x6A5B842C4CB2);
        // [invalid target] v13 ^ 0x6A5B842C4CB2[0] = /*value unresolved*/ null;
        if (v23 != 0) {
            v23[0] = /*value unresolved*/ null;
            bp.h(v23);
        }
    }

    // native EA: 0x46ef3668aa40  ((JLa/DE;Ljava/lang/String;)V)
    // lift confidence: low
    private void lambda$commit$1(long arg0, DE arg1, String arg2) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticVoidMethodA x2, ExceptionCheck x939, ExceptionClear x1818, ExceptionOccurred x1807, GetArrayLength x48, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x271, IsInstanceOf x1803, NewGlobalRef x93, NewIntArray x3, NewObjectArray x372, NewStringUTF x186, SetIntArrayRegion x48, SetObjectArrayElement x950, Throw x15, ThrowNew x28
        return;
    }

    // native EA: 0x46ef366ee500  ((JLa/tF;)Z)
    // lift confidence: low
    private static boolean lambda$save$0(long arg0, tF arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v24;
            long v27;
            long v30;
            long v38;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v64;
            long v65;
            long v67;
            long v70;
            long v71;
            long v77;
            long v78;
            long v82;
            long v84;
            long v85;
            long v87;
            long v88;
            long v90;
            long v103;
            long v104;
            long v108;
            long v110;
            long v117;
            long v122;
            long v125;
            long v133;
            long v135;
            long v141;
            long v144;
            byte v148;
            long v150;
            long v152;
            long v155;
            long v159;
            long v161;
            long v166;
            long v167;
            long v172;
            long v174;
            long v178;
            long v179;
            long v217;
            long v219;
            long v225;
            long v230;
            long v236;

        if (((int)(NativeSupport.raw(57717, v236))) == 0) {
            v27 = Object.lookup();
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v38 = MethodType.methodType();
            v27.findStatic();
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v27;
            v56[1] = "\u00db";
            v56[2] = v54;
            v236 = InternalUtil.invokeMethodHandle();
            v236 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v236);
            v236 = sub_46EF4360ED20(a1, 57717, v62);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        if (v22 != 0) {
            // label LABEL_18:
            if (tF.class == 0) {
                // goto LABEL_74;
            }
            if (self.d == 0) {
                // goto LABEL_74;
            }
            v24 = arg1.d();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (String.class == 0) {
                // goto LABEL_74;
            }
            if (self.isBlank == 0) {
                // goto LABEL_74;
            }
            if (v24 != 0) {
                v24.isBlank();
                return false;
                // goto LABEL_74;
            }
            v87 = env;
            if (NullPointerException.class == 0) {
                v88 = NativeSupport.raw(a1);
                // label LABEL_75:
                v90 = env;
                if ((NativeSupport.raw(a1, v88, NumberFormatException.class)) != 0) {
                    if (((int)(NativeSupport.raw(57730, v236))) != 0) {
                        // goto LABEL_78;
                    }
                    v108 = Object.lookup();
                    return false;
                    v110 = new Class[3];
                    v110[0] = MethodHandles.Lookup.class;
                    v110[1] = String.class;
                    v110[2] = MethodType.class;
                    v117 = MethodType.methodType();
                    return false;
                    v108.findStatic();
                    return false;
                    v122 = new Class[3];
                    v125 = env;
                    NativeSupport.raw(a1, v122, 0, Object.class);
                    v122[1] = Long.TYPE;
                    v122[2] = Long.TYPE;
                    v133 = MethodType.methodType();
                    v135 = new Object[3];
                    v135[0] = v108;
                    v135[1] = "\u00db";
                    v135[2] = v133;
                    v236 = InternalUtil.invokeMethodHandle();
                    v236 = InternalUtil.spreadOf();
                    v141 = NewGlobalRef(v236);
                    // goto LABEL_117;
                }
                // goto LABEL_181;
                // label LABEL_180:
                NativeSupport.raw(a1);
                // goto LABEL_181;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_74:
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_75;
        }
        v64 = arg1.d();
        if (v64 == 0) {
            return false;
        }
        // goto LABEL_18;
        v65 = NativeSupport.exceptionOccurred();
        v67 = env;
        if (NumberFormatException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_181;
        }
        if ((NativeSupport.raw(a1, v65, NumberFormatException.class)) == 0) {
            v144 = env;
            // label LABEL_120:
            v148 = NativeSupport.raw(a1, v65, NumberFormatException.class);
            // goto LABEL_150;
        }
        if (((int)(NativeSupport.raw(57723, v236))) != 0) {
            // goto LABEL_61;
        }
        if (Object.class == 0) {
            // goto LABEL_124;
        }
        if (lookup == 0) {
            // goto LABEL_124;
        }
        v150 = Object.lookup();
        // goto LABEL_124;
        v70 = env;
        if (Class.class == 0) {
            // goto LABEL_147;
        }
        v152 = NativeSupport.raw(a1, 3, Class.class, 0);
        v70 = env;
        // label LABEL_147:
        v85 = NativeSupport.raw(a1);
        // goto LABEL_148;
        NativeSupport.raw(a1, v152, 2, v155);
        if (methodType == 0) {
            // goto LABEL_124;
        }
        v159 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        // goto LABEL_124;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_124;
        }
        v161 = env;
        if (self.findStatic == 0) {
            v85 = NativeSupport.raw(a1);
            // goto LABEL_148;
        }
        v230 = NativeSupport.raw(a1, "d");
        v150.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (NumberFormatException.class == 0) {
            v103 = NativeSupport.exceptionOccurred();
            // label LABEL_88:
            v104 = env;
            // label LABEL_182:
            NativeSupport.raw(a1, v103);
            return false;
        }
        v166 = env;
        v167 = NativeSupport.raw(a1, 3, Class.class, 0, v230, v159);
        v166 = env;
        NativeSupport.raw(a1, v167, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_146;
        }
        v172 = env;
        if (Long.TYPE == 0) {
            v179 = NativeSupport.raw(a1);
            // goto LABEL_202;
        }
        v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v167[1] = v174;
        v167[2] = Long.TYPE;
        // label LABEL_146:
        // label LABEL_202:
        v144 = env;
        // goto LABEL_120;
        v166 = env;
        v219 = NativeSupport.raw(a1, 3, Object.class, 0, v167);
        v219[0] = v150;
        v219[1] = "\u00db";
        v219[2] = v178;
        v236 = InternalUtil.invokeMethodHandle();
        v236 = InternalUtil.spreadOf();
        v225 = NewGlobalRef(v236);
        v236 = sub_46EF4360ED20(a1, 57723, v225);
        // label LABEL_61:
        v70 = env;
        v71 = NativeSupport.raw(a1, 3, Object.class, 0);
        v71[0] = v179;
        v77 = Long.valueOf();
        v71[1] = v77;
        v78 = Long.valueOf();
        v71[2] = v78;
        v82 = InternalUtil.invokeSpread();
        v84 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v82 != 0) {
                Throw(v82);
            } else {
                v217 = env;
                if (NullPointerException.class == 0) {
                    v85 = NativeSupport.raw(a1);
                    // goto LABEL_148;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_124:
        v85 = NativeSupport.exceptionOccurred();
        // goto LABEL_148;
        // goto LABEL_147;
        // goto LABEL_146;
        v179 = NativeSupport.raw(a1);
        // goto LABEL_202;
    }

    // native EA: 0x46ef366f0a80  ((JLa/PP;)Z)
    // lift confidence: low
    private static boolean lambda$edit$0(long arg0, PP arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v25;
            long v29;
            long v35;
            long v38;
            long v46;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v73;
            long v74;
            long v77;
            long v79;
            long v84;
            long v85;
            long v89;
            long v90;
            long v93;
            long v95;
            long v102;
            long v107;
            long v116;
            long v118;
            long v124;
            long v130;
            long v131;
            long v132;

        v131.m256i_i64[0] = bp.n;
        v10 = v131.m256i_i64[0] ^ arg0;
        v131.m256i_i64[2] = 0x492F1B6E7E;
        v131.m256i_i64[0] = 0xB2FAF442609B43AE;
        v131.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(57734, v130))) == 0) {
            v35 = Object.lookup();
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            v35.findStatic();
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v35;
            v65[1] = "\u00db";
            v65[2] = v63;
            v130 = InternalUtil.invokeMethodHandle();
            v130 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(a1, 57734, v71);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v131.m256i_i32[0] = v22.intValue();
        v131.m256i_i64[0] = v10 ^ 0x492F1B6E7E;
        v131.m256i_i64[1] = arg1;
        v131.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_60;
        }
        v131.m256i_i64[2] = new Object[v131.m256i_u32[4]];
        if (v131.m256i_i64[2] == 0) {
            // goto LABEL_60;
        }
        *(v131.m256i_u64[2]) = *(v131.m256i_u64[1]);
        v25 = *(v131.m256i_u64[2]);
        v131.m256i_i64[1] = v131.m256i_i64[3];
        v131.m256i_i64[2] = v131.m256i_i64[3];
        v132 = 1;
        v131.m256i_i64[3] = v132;
        if (v131.m256i_i64[1] != 0) {
            *((v25) + 1)[0] = /*value unresolved*/ null;
            *(v131.m256i_u64[1]) = *v131.m256i_i8;
            v131.m256i_i64[0] = v131.m256i_i64[2];
            *(v131.m256i_u64[2]) = *(v131.m256i_u64[1]);
            v131.m256i_i64[1] = v131.m256i_i64[3];
            v29 = env;
            if (Long.valueOf == 0) {
                // label LABEL_107:
                v74 = NativeSupport.raw(a1);
                // label LABEL_61:
                v77 = env;
                if (NumberFormatException.class != 0) {
                    if ((NativeSupport.raw(a1, v74, NumberFormatException.class)) != 0) {
                        v131.m256i_i64[0] = v74;
                        v131.m256i_i64[1] = 0xB2E379565EA8D967;
                        v131.m256i_i64[2] = v10;
                        if (((int)(NativeSupport.raw(57739, v130))) == 0) {
                            v93 = Object.lookup();
                            return false;
                            v95 = new Class[3];
                            v95[0] = MethodHandles.Lookup.class;
                            v95[1] = String.class;
                            v95[2] = MethodType.class;
                            v102 = MethodType.methodType();
                            return false;
                            v93.findStatic();
                            return false;
                            v107 = new Class[3];
                            v107[0] = Object.class;
                            v107[1] = Long.TYPE;
                            v107[2] = Long.TYPE;
                            v116 = MethodType.methodType();
                            v118 = new Object[3];
                            v118[0] = v93;
                            v118[1] = "\u00db";
                            v118[2] = v116;
                            v130 = InternalUtil.invokeMethodHandle();
                            v130 = InternalUtil.spreadOf();
                            v124 = NewGlobalRef(v130);
                            v130 = sub_46EF4360ED20(a1, 57739, v124);
                        }
                        v79 = new Object[3];
                        v79[0] = v131.m256i_i64[0];
                        v84 = Long.valueOf();
                        v79[1] = v84;
                        v85 = Long.valueOf();
                        v79[2] = v85;
                        v89 = InternalUtil.invokeSpread();
                        v131.m256i_i64[0] = v89;
                        if (v131.m256i_i64[0] == 0) {
                            return false;
                        }
                        v90 = env;
                        // label LABEL_77:
                        NativeSupport.raw(a1);
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v90 = env;
                // goto LABEL_77;
            }
            v131.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v131.m256i_u64[2]);
            v131.m256i_i32[6] = 0;
            v131.m256i_i64[2] = v131.m256i_i64[3];
            v131.m256i_i64[3] = v131.m256i_i64[2];
            v131.m256i_i64[1][0] = /*value unresolved*/ null;
            v29 = env;
            v131.m256i_i32[0] = NativeSupport.raw(a1, af.class, af.b, v131);
            return false;
            // goto LABEL_60;
            // goto LABEL_107;
        } else {
            v73 = env;
            if (NullPointerException.class == 0) {
                v74 = NativeSupport.raw(a1);
                // goto LABEL_61;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_60:
        v74 = NativeSupport.exceptionOccurred();
        // goto LABEL_61;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef366f2050  ((Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;)
    // lift confidence: high
    private static NumberFormatException a(NumberFormatException arg0) {
        return arg0;
    }

    // native EA: 0x46ef366f2060  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef366f27f0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3CAE;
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
        if (bp.class == 0) {
            // goto LABEL_186;
        }
        if (bp.A == 0) {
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
        if (bp.A == 0) {
            // goto LABEL_183;
        }
        v129 = bp.A.get(v9);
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
        if (bp.class == 0) {
            // goto LABEL_23;
        }
        if (bp.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (bp.F == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, bp.class, bp.F);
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
        if (((int)(NativeSupport.raw(57752, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 57752, v84);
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
        if (((int)(NativeSupport.raw(57755, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 57755, v108);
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
                    v129 = NativeSupport.raw(a1, bp.class, bp.F);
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
                                    if (bp.s == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= bp.s.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(57763, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 57763, v112);
                                    }
                                    if (bp.s[0] == 0) {
                                        break;
                                    }
                                    v129 = bp.s[0].getBytes(v106);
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
                                    v129 = bp.a(v129);
                                    if (bp.A == 0) {
                                        break;
                                    }
                                    v129 = bp.A.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(57759, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x700062002F0061);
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
                v30 = sub_46EF4360ED20(a1, 57759, v58);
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

    // native EA: 0x46ef366f44f0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef366f45c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = bp.a(v67);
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

    // native EA: 0x46ef366f5100  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (bp.class == 0) {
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
        if (bp.class == 0) {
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
        if (((int)(NativeSupport.raw(57770, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 57770, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(57771, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 57771, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(57772, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 57772, v82);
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
            super.<init>(v89, bp.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef366f62b0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x87B;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (bp.S == 0) {
            // goto LABEL_206;
        }
        v158 = bp.S.get(v9);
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
        if (bp.J == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= bp.J.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(bp.J, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(bp.J, v40, 2);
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
        if (bp.V == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = bp.V.get(v158);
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
            if (((int)(NativeSupport.raw(57775, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 57775, v119);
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
            if (((int)(NativeSupport.raw(57776, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 57776, v125);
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
                        if (((int)(NativeSupport.raw(57782, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x700062002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 57782, v155);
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
            if (bp.class == 0) {
                // goto LABEL_185;
            }
            if (bp.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (bp.V == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, bp.class, bp.V);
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
        if (bp.S == 0) {
            // goto LABEL_206;
        }
        v158 = bp.S.putIfAbsent(v9);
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

    // native EA: 0x46ef366f8590  ((IJIIJ)I)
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

    // native EA: 0x46ef366f8660  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = bp.b(v73);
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

    // native EA: 0x46ef366f9260  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (bp.class == 0) {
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
        if (((int)(NativeSupport.raw(57778, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 57778, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(57779, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 57779, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(57780, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 57780, v86);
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

    // native EA: 0x46ef366fa4d0  ((IJ)J)
    // lift confidence: low
    private static long c(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1316;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (bp.ab == 0) {
            // goto LABEL_214;
        }
        v166 = bp.ab.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (bp.X == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= bp.X.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(bp.X, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(bp.X, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (bp.bb == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = bp.bb.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(57785, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 57785, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(57786, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 57786, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(57792, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x700062002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 57792, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (bp.class == 0) {
                // goto LABEL_193;
            }
            if (bp.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (bp.bb == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, bp.class, bp.bb);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (bp.ab == 0) {
            // goto LABEL_214;
        }
        v166 = bp.ab.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef366fc9b0  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef366fca80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = bp.c(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef366fd680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (bp.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(57788, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 57788, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(57789, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 57789, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(57791, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 57791, v86);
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

    // native EA: 0x46ef366fe8f0  ((JJ)I)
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
        if (bp.class == 0) {
            // goto LABEL_138;
        }
        if (bp.db == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (bp.db == 0) {
            // goto LABEL_135;
        }
        if (v6 >= bp.db.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (bp.db[0] != 0) {
            // goto LABEL_7;
        }
        if (bp.class == 0) {
            // goto LABEL_138;
        }
        if (bp.cb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (bp.cb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= bp.cb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((bp.cb[0] != 0) && ((bp.cb[0] instanceof String) != 0)) {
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
                    v62 = ((-32) + ((v5 >> 35) & 0x7F)) + ((((-32) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = bp.cb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (bp.cb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = bp.cb[0].toCharArray();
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
                        if (bp.class == 0) {
                            break;
                        }
                        if (bp.db == 0) {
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
                        if (bp.db == 0) {
                            // goto LABEL_135;
                        }
                        bp.db[(int)v6] = v50;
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

    // native EA: 0x46ef366ff7b0  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x206, GetStaticObjectField x11, NewGlobalRef x95, NewString x95, SetObjectArrayElement x100, ThrowNew x6
        return;
    }

    // native EA: 0x46ef36709840  ((JJ)Ljava/lang/Class;)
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

        v53 = bp.a(arg0);
        v54 = v53;
        if (bp.cb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= bp.cb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((bp.cb[0] == 0) || (v15 = bp.cb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((bp.cb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (bp.class == 0) {
            // goto LABEL_41;
        }
        if (bp.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (bp.db == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, bp.class, bp.db);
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
        if (bp.class == 0) {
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
        if (bp.class == 0) {
            // goto LABEL_41;
        }
        if (bp.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, bp.class, bp.cb);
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

    // native EA: 0x46ef3670a020  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3670a4a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (bp.class == 0) {
            // goto LABEL_4;
        }
        if (bp.a == 0) {
            // goto LABEL_4;
        }
        v30 = bp.a(arg0);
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
                if (bp.class == 0) {
                    // goto LABEL_4;
                }
                if (bp.b == 0) {
                    // goto LABEL_4;
                }
                v30 = bp.b(v30);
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

    // native EA: 0x46ef3670a880  ((JJ)Ljava/lang/reflect/Field;)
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

        if (bp.class == 0) {
            // goto LABEL_4;
        }
        if (bp.a == 0) {
            // goto LABEL_4;
        }
        v150 = bp.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (bp.cb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (bp.cb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= bp.cb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (bp.cb[0] != 0) {
            v16 = bp.cb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (bp.db == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (bp.db == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < bp.db.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (bp.db[0] != 0) {
                        v150 = bp.db[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (bp.db[0] != 0) {
                            v150 = bp.db[0].substring(v151);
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
                            if (bp.class == 0) {
                                // goto LABEL_4;
                            }
                            if (bp.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = bp.b(v150);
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
                            if (bp.db[0] != 0) {
                                v150 = bp.db[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (bp.db[0] != 0) {
                                    v150 = bp.db[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (bp.db[0] != 0) {
                                        v150 = bp.db[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = bp.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (bp.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = bp.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (bp.cb == 0) {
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
                                                if (bp.cb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                bp.cb[(int)v151] = v124;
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
                                                        if (bp.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (bp.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = bp.b(v150);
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
                                            if (bp.db[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = bp.db[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(57860, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 57860, v94);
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
                                                if (((int)(NativeSupport.raw(57864, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 57864, v148);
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
                                            if (bp.db[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = bp.db[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = bp.db[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (bp.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (bp.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = bp.b(&0x7B34A1B7F502);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = bp.db[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (bp.class == 0) {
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
        v108 = bp.cb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (bp.cb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = bp.cb[0].getKey();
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

    // native EA: 0x46ef3670c860  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3670cfe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (bp.class == 0) {
            // goto LABEL_4;
        }
        if (bp.a == 0) {
            // goto LABEL_4;
        }
        v37 = bp.a(arg0);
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
                if (bp.class == 0) {
                    // goto LABEL_4;
                }
                if (bp.b == 0) {
                    // goto LABEL_4;
                }
                v37 = bp.b(v37);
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

    // native EA: 0x46ef3670f260  ((JJ)Ljava/lang/reflect/Method;)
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

        if (bp.class == 0) {
            // goto LABEL_4;
        }
        if (bp.a == 0) {
            // goto LABEL_4;
        }
        v315 = bp.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (bp.cb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (bp.cb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= bp.cb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((bp.cb[0] == 0) || (v16 = bp.cb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = bp.cb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (bp.cb[0] != 0) {
                v315 = bp.cb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.db == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.db == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.db.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.db[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.db[0].substring(v316);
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
        if (bp.class == 0) {
            // goto LABEL_4;
        }
        if (bp.b == 0) {
            // goto LABEL_4;
        }
        v315 = bp.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.db[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.db[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.db[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.db[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.db[0].substring(v316);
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
                if (bp.class == 0) {
                    // goto LABEL_4;
                }
                if (bp.b == 0) {
                    // goto LABEL_4;
                }
                v315 = bp.b(v315);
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
        if (bp.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (bp.a == 0) {
                // goto LABEL_4;
            }
            v315 = bp.a(&AbstractMap.SimpleImmutableEntry.db[0]);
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
            if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.db[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(57877, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 57877, v105);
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
            if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.db[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = bp.b(&0x7B34A1B7F502);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.db[0].getInterfaces();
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
                            if (bp.class == 0) {
                                // goto LABEL_4;
                            }
                            if (bp.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = bp.b(v315);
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
                        if (bp.cb == 0) {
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
                        if (bp.cb == 0) {
                            // goto LABEL_289;
                        }
                        bp.cb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(57879, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 57879, v172);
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
                        if (((int)(NativeSupport.raw(57881, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 57881, v197);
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
                        if (bp.cb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = bp.cb[0].getName();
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
                        if (bp.cb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = bp.cb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.db[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.db[0][0];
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
                                if (((int)(NativeSupport.raw(57885, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 57885, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.db[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.db[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.db[0].toString();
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
                        if (bp.class == 0) {
                            // goto LABEL_4;
                        }
                        if (bp.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = bp.b(&0x7B34A1B7F502);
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
            if (bp.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.cb == 0) {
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
        if (Class.cb == 0) {
            // goto LABEL_289;
        }
        Class.cb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3670d440  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 209)) > 0x29) || (, !(_bittest64(&0x20000208001, (int)(v139 + 47))))) {
            if (bp.class == 0) {
                // goto LABEL_18;
            }
            if (bp.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (bp.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, bp.class, bp.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (bp.cb == 0) {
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
            v139 = NativeSupport.raw(a1, bp.class, bp.cb);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (bp.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, bp.class, bp.a, arg4);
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
                                if (v139 == 219) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 252) {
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
        if (bp.class == 0) {
            // goto LABEL_18;
        }
        if (bp.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, bp.class, bp.c, arg4);
        v20 = env;
        if (bp.cb == 0) {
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
        v139 = NativeSupport.raw(a1, bp.class, bp.cb);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (bp.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, bp.class, bp.a, arg4);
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
                            case 209:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 250:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 224:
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
        if (((int)(NativeSupport.raw(57887, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 57887, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(57889, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 57889, v111);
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
        if (((int)(NativeSupport.raw(57890, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 57890, v114);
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

    // native EA: 0x46ef36712780  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = bp.a(arg0);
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

    // native EA: 0x46ef36712e00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (bp.class == 0) {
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
        if (bp.class == 0) {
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
        if (((int)(NativeSupport.raw(57893, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 57893, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(57895, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 57895, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(57896, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 57896, v79);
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
            super.<init>(v86, bp.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36713fb0  (()V)
    // lift confidence: low
    private static void _95db968cea6c24077fcc6d1eca4f97e2() {
        // assembly fallback; JNI calls observed: AllocObject x12, CallCharMethodA x2, CallNonvirtualVoidMethodA x9, CallObjectMethodA x15, CallStaticLongMethodA x1, CallStaticObjectMethodA x8, CallVoidMethodA x3, ExceptionCheck x167, GetArrayLength x65, GetPrimitiveArrayCritical x40, GetStaticLongField x1, GetStaticObjectField x22, NewByteArray x9, NewGlobalRef x23, NewLongArray x2, NewObjectArray x35, NewString x15, NewStringUTF x16, PopLocalFr
        return;
    }

}
