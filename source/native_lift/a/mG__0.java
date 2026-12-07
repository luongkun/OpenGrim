package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/mG
public class mG {

    public static int X; // I
    public static int F; // I
    private static long s; // J
    private static List x; // Ljava/util/List;
     HO T; // La/HO;
     LA Q; // La/LA;
     LA D; // La/LA;
     LA H; // La/LA;
     LA V; // La/LA;
     LM r; // La/LM;
     LA O; // La/LA;
     LA E; // La/LA;
     LA Y; // La/LA;
     LA K; // La/LA;
     LA l; // La/LA;
     LA j; // La/LA;
     LA G; // La/LA;
     LA g; // La/LA;
     LA n; // La/LA;
     LA L; // La/LA;
     HO N; // La/HO;
     HO S; // La/HO;
     Lu i; // La/Lu;
     iG h; // La/iG;
     iG W; // La/iG;
    private bF J; // La/bF;
    private bZ B; // La/bZ;
    private aZ z; // La/aZ;
    private aZ d; // La/aZ;
    private aZ k; // La/aZ;
    private aZ e; // La/aZ;
    private List y; // Ljava/util/List;
    private HB b; // La/HB;
    private Runnable w; // Ljava/lang/Runnable;
    private static long a; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map m; // Ljava/util/Map;
    private static long[] o; // [J
    private static ConcurrentMap p; // Ljava/util/concurrent/ConcurrentMap;
    private static Map q; // Ljava/util/Map;
    private static long[] t; // [J
    private static ConcurrentMap u; // Ljava/util/concurrent/ConcurrentMap;
    private static Map v; // Ljava/util/Map;
    private static Object[] A; // [Ljava/lang/Object;
    private static String[] C; // [Ljava/lang/String;

    public mG(Uj arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bfd8330  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void c(Object[] arg0) {
        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                if ((arg0[0] instanceof Runnable) != 0) {
                    self.w = arg0[0];
                    return;
                }
            }
        }
    }

    // native EA: 0x46ef3bfd8510  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void U(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x13, CallVoidMethodA x3, ExceptionCheck x424, ExceptionClear x1377, ExceptionOccurred x695, GetArrayLength x8, GetObjectArrayElement x3, GetObjectField x9, GetPrimitiveArrayCritical x1, GetStaticLongField x1, GetStaticObjectField x86, IsInstanceOf x697, NewGlobalRef x38, NewIntArray x1, NewObjectArray x155, NewString x1, NewStri
        return;
    }

    // native EA: 0x46ef3c003bc0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean E(Object[] arg0) {
            byte v11;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v34;
            long v35;
            long v41;
            long v42;
            long v46;
            byte v49;
            long v55;
            long v57;
            long v60;
            long v66;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v89;
            long v90;
            long v93;
            long v95;
            long v97;
            long v104;
            long v109;
            long v118;
            long v120;
            long v126;
            long v130;
            long v131;
            long v134;
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            long v151;
            long v152;
            long v154;
            long v156;
            long v162;
            long v164;
            long v168;
            long v173;
            long v177;
            long v179;
            long v185;
            long v187;
            long v190;
            long v194;
            long v196;
            long v201;
            long v202;
            long v207;
            long v209;
            long v212;
            long v213;
            long v216;
            long v221;
            long v222;
            long v226;
            long v227;
            long v231;
            long v233;
            long v240;
            long v245;
            long v254;
            long v256;
            long v263;
            long v269;
            long v275;
            long v281;
            long v283;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;

        v290 = 1;
        if (arg0 == 0) {
            // goto LABEL_208;
        }
        if (arg0.length <= 1) {
            // goto LABEL_209;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_209;
        }
        if (arg0[1] == 0) {
            // label LABEL_208:
            // label LABEL_209:
            return false;
        }
        v289 = arg0[1].longValue();
        v18 = mG.a ^ v289;
        if (((int)(NativeSupport.raw(30199, v287))) == 0) {
            v55 = Object.lookup();
            return false;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v66 = MethodType.methodType();
            v291 = v55.findStatic();
            return false;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "\u00cc";
            v80[2] = v78;
            v287 = InternalUtil.invokeMethodHandle();
            v287 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v287);
            v287 = sub_46EF4360ED20(a1, 30199, v86);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (v30 != 0) {
            // goto LABEL_25;
            // goto LABEL_82;
        }
        // goto LABEL_77;
        v130 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_118:
            v131 = NativeSupport.exceptionOccurred();
            // goto LABEL_119;
        }
        // label LABEL_77:
        if (self.b == 0) {
            return false;
        }
        if (self == 0) {
            // label LABEL_82:
            v89 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_251;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
        }
        // label LABEL_25:
        if (mG.class == 0) {
            // goto LABEL_84;
        }
        if (self.b == 0) {
            // goto LABEL_84;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (((int)(NativeSupport.raw(30204, v287))) != 0) {
            // label LABEL_29:
            v34 = env;
            v35 = NativeSupport.raw(a1, 3, Object.class, 0);
            v35[0] = self.b;
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_84;
            }
            v41 = Long.valueOf();
            v35[1] = v41;
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v42 = Long.valueOf();
            v35[2] = v42;
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_84;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_84;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_84;
            }
            v46 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v290 = 0;
            if ((((int)v290) >= arg0.length) || (((int)v290) < 0)) {
            } else {
                v289 = arg0[v290];
                if (int[].class == 0) {
                    // goto LABEL_84;
                }
                v49 = v289 instanceof int[];
                if (v49 != 0) {
                    v34 = env;
                    v288 = NativeSupport.raw(a1, Pb.class, Pb.j, v46);
                    return false;
                    // goto LABEL_84;
                    // goto LABEL_172;
                    // label LABEL_84:
                    v90 = NativeSupport.exceptionOccurred();
                    // goto LABEL_85;
                }
            }
            v89 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_84;
            // goto LABEL_251;
            // label LABEL_172:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_85;
        }
        if (Object.class == 0) {
            // goto LABEL_84;
        }
        if (lookup == 0) {
            // goto LABEL_84;
        }
        v154 = Object.lookup();
        // goto LABEL_84;
        v34 = env;
        if (Class.class == 0) {
            // goto LABEL_172;
        }
        v156 = NativeSupport.raw(a1, 3, Class.class, 0);
        v34 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_172;
        }
        NativeSupport.raw(a1, v156, 0, MethodHandles.Lookup.class);
        v34 = env;
        if (String.class == 0) {
            // goto LABEL_172;
        }
        NativeSupport.raw(a1, v156, 1, String.class);
        v34 = env;
        if (MethodType.class == 0) {
            // goto LABEL_172;
        }
        NativeSupport.raw(a1, v156, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_84;
        }
        v162 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        // goto LABEL_84;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_84;
        }
        v164 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_85;
        }
        v281 = NativeSupport.raw(a1, "d");
        v154.findStatic();
        // goto LABEL_84;
        v34 = env;
        if (Class.class == 0) {
            // goto LABEL_172;
        }
        v168 = NativeSupport.raw(a1, 3, Class.class, 0, v281, v162, MethodHandles.Lookup.class, v287);
        v34 = env;
        if (Object.class == 0) {
            // goto LABEL_172;
        }
        NativeSupport.raw(a1, v168, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        v89 = env;
        v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v168[1] = v173;
        v168[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_84;
        }
        v177 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v34 = env;
        if (Object.class == 0) {
            // goto LABEL_172;
        }
        v179 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
        v179[0] = v154;
        v179[1] = "\u00fa";
        v179[2] = v177;
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_84;
        }
        v287 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_84;
        }
        v287 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v185 = NewGlobalRef(v287);
        v287 = sub_46EF4360ED20(a1, 30204, v185);
        // goto LABEL_29;
        // label LABEL_251:
        v90 = NativeSupport.raw(a1);
        // label LABEL_85:
        v93 = env;
        if ((NativeSupport.raw(a1, v90, MatchException.class)) != 0) {
            if (((int)(NativeSupport.raw(30205, v287))) == 0) {
                v95 = Object.lookup();
                return false;
                v97 = new Class[3];
                v97[0] = MethodHandles.Lookup.class;
                v97[1] = String.class;
                v97[2] = MethodType.class;
                v104 = MethodType.methodType();
                return false;
                v95.findStatic();
                return false;
                v109 = new Class[3];
                v109[0] = Object.class;
                v109[1] = Long.TYPE;
                v109[2] = Long.TYPE;
                v118 = MethodType.methodType();
                v120 = new Object[3];
                v120[0] = v95;
                v120[1] = "\u00cc";
                v120[2] = v118;
                v287 = InternalUtil.invokeMethodHandle();
                v287 = InternalUtil.spreadOf();
                v126 = NewGlobalRef(v287);
                // label LABEL_243:
                v287 = sub_46EF4360ED20(a1, 30205, v126);
                // goto LABEL_197;
            }
            // goto LABEL_197;
        }
        // label LABEL_213:
        v227 = env;
        // goto LABEL_214;
        // label LABEL_212:
        NativeSupport.raw(a1);
        // goto LABEL_213;
        // goto LABEL_118;
        v131 = NativeSupport.raw(a1);
        // label LABEL_119:
        v134 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_136:
            // goto LABEL_213;
        }
        if ((NativeSupport.raw(a1, v131, MatchException.class)) == 0) {
            if ((v131 instanceof MatchException) == 0) {
                // goto LABEL_213;
            }
            // label LABEL_195:
            // goto LABEL_196;
        }
        if (((int)(NativeSupport.raw(30201, v287))) != 0) {
            // label LABEL_122:
            v137 = env;
            v138 = NativeSupport.raw(a1, 3, Object.class, 0, v20);
            v138[0] = v131;
            v144 = Long.valueOf();
            v138[1] = v144;
            v145 = Long.valueOf();
            v138[2] = v145;
            v149 = InternalUtil.invokeSpread();
            if (v149 != 0) {
                Throw();
            } else {
                v263 = env;
                if (NullPointerException.class == 0) {
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_193;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_142;
            // goto LABEL_192;
        }
        // label LABEL_142:
        v152 = NativeSupport.exceptionOccurred();
        // label LABEL_193:
        v93 = env;
        if (MatchException.class == 0) {
            // goto LABEL_212;
        }
        if ((NativeSupport.raw(a1, v152, MatchException.class)) == 0) {
            // goto LABEL_213;
        }
        // goto LABEL_195;
        v137 = env;
        if (Class.class == 0) {
            // goto LABEL_192;
        }
        v187 = NativeSupport.raw(a1, 3, Class.class, 0);
        v137 = env;
        // label LABEL_192:
        v152 = NativeSupport.raw(a1);
        // goto LABEL_193;
        NativeSupport.raw(a1, v187, 2, v190);
        if (methodType == 0) {
            // goto LABEL_142;
        }
        v194 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        // goto LABEL_142;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_142;
        }
        v196 = env;
        if (self.findStatic == 0) {
            v152 = NativeSupport.raw(a1);
            // goto LABEL_193;
        }
        v283 = NativeSupport.raw(a1, "d");
        v151.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_142;
        }
        if (MatchException.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_136;
        }
        v201 = env;
        if (Class.class == 0) {
            // goto LABEL_263;
        }
        v202 = NativeSupport.raw(a1, 3, Class.class, 0, v283, v194, MethodHandles.Lookup.class, v287);
        v201 = env;
        if (Object.class == 0) {
            // goto LABEL_263;
        }
        NativeSupport.raw(a1, v202, 0, Object.class);
        v207 = env;
        if (Long.TYPE == 0) {
            v213 = NativeSupport.raw(a1);
            // goto LABEL_264;
        }
        v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v202[1] = v209;
        v202[2] = Long.TYPE;
        v212 = Object.methodType();
        v201 = env;
        v269 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
        v269[0] = v151;
        v269[1] = "\u00cc";
        v269[2] = v212;
        v287 = InternalUtil.invokeMethodHandle();
        v287 = InternalUtil.spreadOf();
        v275 = NewGlobalRef(v287);
        v287 = sub_46EF4360ED20(a1, 30201, v275);
        // goto LABEL_122;
        // goto LABEL_191;
        // label LABEL_263:
        v213 = NativeSupport.raw(a1);
        // goto LABEL_264;
        // label LABEL_191:
        v213 = NativeSupport.exceptionOccurred();
        // label LABEL_264:
        if ((v213 instanceof MatchException) == 0) {
            v227 = env;
            // goto LABEL_214;
        }
        // label LABEL_196:
        if (((int)(NativeSupport.raw(30202, v287))) == 0) {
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
            v256[1] = "\u00cc";
            v256[2] = v254;
            v287 = InternalUtil.invokeMethodHandle();
            v287 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v287);
            // goto LABEL_243;
        }
        // label LABEL_197:
        v216 = new Object[3];
        v216[0] = v213;
        v221 = Long.valueOf();
        v216[1] = v221;
        v222 = Long.valueOf();
        v216[2] = v222;
        v226 = InternalUtil.invokeSpread();
        if (v226 != 0) {
            v227 = env;
            // label LABEL_214:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_208;
    }

    // native EA: 0x46ef3c006ce0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Q(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x4, ExceptionCheck x245, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x9, GetStaticLongField x1, GetStaticObjectField x61, IsInstanceOf x2, NewGlobalRef x22, NewObjectArray x88, NewStringUTF x45, SetObjectArrayElement x281, ThrowNew x13
        return;
    }

    // native EA: 0x46ef3c013f60  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void m(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x2, ExceptionCheck x199, ExceptionClear x12, ExceptionOccurred x25, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x10, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x13, NewGlobalRef x16, NewObjectArray x67, NewStringUTF x33, PopLocalFrame x1, SetObjectAr
        return;
    }

    // native EA: 0x46ef3c01ecf0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void L(Object[] arg0) {
        if (self.h == 0) {
            // label LABEL_39:
            return;
        }
        self.h.l(&mG.x);
        if (self.W != 0) {
            self.W.l(&mG.x);
            return;
        }
        // goto LABEL_39;
    }

    // native EA: 0x46ef3c01f3b0  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void w(Object[] arg0) {
        if (self.w != 0) {
            self.w.run();
        }
    }

    // native EA: 0x46ef3c01f560  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void P(Object[] arg0) {
            byte v11;
            byte v16;
            int v19;
            long v24;
            long v29;
            long v30;
            long v34;
            long v39;
            long v44;
            long v49;
            long v50;
            long v59;
            long v62;
            long v67;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v90;
            long v91;
            long v93;
            long v95;
            long v101;
            long v102;
            long v106;
            int v108;
            long v111;
            long v114;
            long v134;
            long v150;
            long v152;
            long v155;
            long v158;
            long v162;
            long v168;
            long v173;
            long v177;
            long v179;
            long v185;
            long v187;
            long v189;
            long v195;
            long v203;
            long v214;
            long v217;
            long v219;
            long v225;
            long v328;
            long v329;
            long v330;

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
            // goto LABEL_241;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_242;
        }
        v16 = arg0[0] instanceof Integer;
        if (v16 == 0) {
            // goto LABEL_242;
        }
        if (arg0[0] == 0) {
            // label LABEL_241:
            // label LABEL_242:
            return;
        }
        v19 = arg0[0].intValue();
        if (((int)(NativeSupport.raw(30249, v328))) == 0) {
            v329 = Object.lookup();
            return;
            v59 = new Class[3];
            v62 = env;
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v67 = MethodType.methodType();
            v329 = v329.findStatic();
            return;
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v329;
            v82[1] = "\u00cc";
            v82[2] = v80;
            v328 = InternalUtil.invokeMethodHandle();
            v328 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v328);
            v328 = sub_46EF4360ED20(a1, 30249, v88);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 == 0) {
            if (mG.class == 0) {
                // goto LABEL_104;
            }
            v90 = env;
            v91 = NativeSupport.raw(a1, self, self.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (((int)(NativeSupport.raw(30251, v328))) != 0) {
                // goto LABEL_86;
            }
            // label LABEL_104:
            v111 = NativeSupport.exceptionOccurred();
            // goto LABEL_105;
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_218;
            }
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            // label LABEL_218:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_105;
            NativeSupport.raw(a1, v329, 2, v155);
            if (methodType == 0) {
                // goto LABEL_104;
            }
            v158 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (mG.class == 0) {
                // goto LABEL_104;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_104;
            }
            v162 = env;
            if (self.findStatic == 0) {
                v111 = NativeSupport.raw(a1);
                // label LABEL_105:
                v114 = env;
                if ((NativeSupport.raw(a1, v111, MatchException.class)) == 0) {
                    v134 = env;
                    // goto LABEL_123;
                }
                // goto LABEL_107;
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, "d");
            v150.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (Integer.class == 0) {
                // goto LABEL_104;
            }
            v90 = env;
            v330 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_218;
            }
            v168 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            if (Object.class == 0) {
                // goto LABEL_218;
            }
            NativeSupport.raw(a1, v168, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_104;
            }
            v90 = env;
            v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v168[1] = v173;
            v168[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_104;
            }
            v177 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            v93 = env;
            v179 = NativeSupport.raw(a1, 3, Object.class, 0, v168, v158);
            v179[0] = v150;
            v179[1] = "\u00fa";
            v179[2] = v177;
            v328 = InternalUtil.invokeMethodHandle();
            v328 = InternalUtil.spreadOf();
            v185 = NewGlobalRef(v328);
            v328 = sub_46EF4360ED20(a1, 30251, v185);
            // label LABEL_86:
            v93 = env;
            v95 = NativeSupport.raw(a1, 3, Object.class, 0);
            v95[0] = v91;
            v101 = Long.valueOf();
            v95[1] = v101;
            v102 = Long.valueOf();
            v95[2] = v102;
            v106 = InternalUtil.invokeSpread();
            v108 = v106.intValue();
            if ((((int)v19) > 1) || (v19 == v108)) {
                return;
            }
            // goto LABEL_35;
            // goto LABEL_104;
            // goto LABEL_218;
            // goto LABEL_104;
            // goto LABEL_218;
            v111 = NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        if (v19 > 1) {
            return;
        }
        // label LABEL_35:
        if (((int)(NativeSupport.raw(30266, v328))) == 0) {
            v187 = Object.lookup();
            return;
            v189 = new Class[3];
            v189[0] = MethodHandles.Lookup.class;
            v189[1] = String.class;
            v189[2] = MethodType.class;
            v195 = MethodType.methodType();
            return;
            v187.findStatic();
            v203 = new Class[4];
            v203[0] = Object.class;
            v203[1] = Integer.TYPE;
            v214 = GetStaticObjectField(Long.class);
            v203[2] = v214;
            v203[3] = Long.TYPE;
            v217 = MethodType.methodType();
            v219 = new Object[3];
            v219[0] = v187;
            v219[1] = "\u00fa";
            v219[2] = v217;
            v328 = InternalUtil.invokeMethodHandle();
            v328 = InternalUtil.spreadOf();
            v225 = NewGlobalRef(v328);
            v328 = sub_46EF4360ED20(a1, 30266, v225);
        }
        v39 = new Object[4];
        v39[0] = self.i;
        v44 = Integer.valueOf();
        v39[1] = v44;
        v49 = Long.valueOf();
        v39[2] = v49;
        v50 = Long.valueOf();
        v39[3] = v50;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3c022aa0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void E(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x366, ExceptionClear x36, ExceptionOccurred x22, GetArrayLength x19, GetObjectArrayElement x1, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x104, IsInstanceOf x19, NewGlobalRef x36, NewIntArray x1, NewObjectArray x144, NewStringUTF x72, SetIntArrayRegion x18, SetObjectArrayElement x368, Throw x19, ThrowNew x22
        return;
    }

    // native EA: 0x46ef3c039100  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void C(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v21;
            long v26;

        if (arg0 == 0) {
            // goto LABEL_30;
        }
        if (arg0.length <= 0) {
            // goto LABEL_30;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_30:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_32;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ mG.a;
        return;
        v21 = Long.valueOf(v16 ^ 0x32AA23A962DB);
        // [invalid target] v16 ^ 0x32AA23A962DB[0] = /*value unresolved*/ null;
        v26 = Boolean.valueOf(1);
        if (1 == 0) {
            // label LABEL_32:
            return;
        }
        1[0] = /*value unresolved*/ null;
        self.a(1);
        return;
        // goto LABEL_32;
    }

    // native EA: 0x46ef3c039670  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void W(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v21;
            long v26;

        if (arg0 == 0) {
            // goto LABEL_30;
        }
        if (arg0.length <= 0) {
            // goto LABEL_30;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_30:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_32;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ mG.a;
        return;
        v21 = Long.valueOf(v16 ^ 0x46D6ABD3734D);
        // [invalid target] v16 ^ 0x46D6ABD3734D[0] = /*value unresolved*/ null;
        v26 = Boolean.valueOf(0);
        if (0 == 0) {
            // label LABEL_32:
            return;
        }
        0[0] = /*value unresolved*/ null;
        self.a(0);
        return;
        // goto LABEL_32;
    }

    // native EA: 0x46ef3c039be0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void a(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x3, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x2, ExceptionCheck x249, ExceptionClear x28, ExceptionOccurred x49, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x9, GetStaticLongField x1, GetStaticObjectField x61, IsInstanceOf x24, NewGlobalRef x21, NewObjectArray x88, NewStringUTF x43, SetObjectArrayElement x277, Throw x14, ThrowNew x19
        return;
    }

    // native EA: 0x46ef3c048040  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void v(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v32;
            long v37;
            long v38;
            long v42;
            long v49;
            long v51;
            long v54;
            long v60;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v83;
            long v85;
            long v88;
            long v93;
            long v99;
            long v105;
            long v108;
            long v110;
            long v116;
            long v120;
            long v121;
            long v122;
            long v123;
            long v125;

        v125 = 0;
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
            // label LABEL_47:
            return;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ mG.a;
        if (((int)(NativeSupport.raw(30315, v121))) == 0) {
            v49 = Object.lookup();
            return;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v60 = MethodType.methodType();
            v120 = v49.findStatic();
            return;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v49;
            v74[1] = "\u00cc";
            v74[2] = v72;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(a1, 30315, v80);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(30317, v121))) == 0) {
            v83 = Object.lookup();
            return;
            v85 = new Class[3];
            v88 = env;
            NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
            v85[1] = String.class;
            v85[2] = MethodType.class;
            v93 = MethodType.methodType();
            v122 = v83.findStatic();
            return;
            v99 = new Class[2];
            v105 = GetStaticObjectField(Long.class);
            v99[0] = v105;
            v99[1] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v83;
            v110[1] = "\u00cc";
            v110[2] = v108;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(a1, 30317, v116);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if ((v42 | v28) != 0) {
            if (v42 != 0) {
                v123 = v42.e(self.b);
                return;
            }
            // goto LABEL_47;
        }
    }

    // native EA: 0x46ef3c0494a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void H(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x2, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, ExceptionCheck x209, ExceptionClear x14, ExceptionOccurred x26, GetArrayLength x1, GetObjectArrayElement x1, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x45, IsInstanceOf x10, NewGlobalRef x19, NewObjectArray x79, NewStringUTF x39, SetObjectArrayElement x226, Throw x7, ThrowN
        return;
    }

    // native EA: 0x46ef3c054e10  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void Y(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v18;
            long v23;
            long v24;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v45;
            long v50;
            long v51;
            long v56;
            long v61;
            long v62;
            long v65;
            long v68;
            long v74;
            long v86;
            long v95;
            long v100;
            long v102;
            long v104;
            long v112;
            long v118;
            long v125;
            long v129;
            long v133;
            long v135;
            long v139;
            long v143;
            long v150;
            long v152;
            long v159;
            long v164;
            long v170;
            long v173;
            long v175;
            long v181;
            long v183;
            long v185;
            long v192;
            long v198;
            long v204;
            long v207;
            long v209;
            long v213;
            long v216;
            long v217;
            long v221;
            long v225;
            long v229;
            long v235;
            long v236;
            long v237;
            long v238;
            long v244;
            long v245;
            long v246;
            long v248;
            long v251;
            long v253;
            long v260;
            long v268;
            long v275;
            long v278;
            long v280;
            long v286;
            long v288;
            long v290;
            long v291;
            long v297;
            long v299;
            long v305;
            long v307;
            long v311;
            long v312;
            long v316;
            long v318;
            long v320;
            long v326;
            long v327;
            long v329;
            long v331;
            long v337;
            long v343;
            long v352;
            long v354;
            long v358;
            long v361;
            long v364;
            long v365;
            long v371;
            long v372;
            long v376;
            long v378;
            long v379;
            byte v380;
            long v382;
            long v389;
            long v391;
            long v397;
            long v398;
            long v403;
            long v405;
            long v408;
            long v410;
            long v416;
            long v418;
            long v420;
            long v425;
            long v426;
            long v430;
            long v433;
            long v435;
            long v442;
            long v447;
            long v456;
            long v458;
            long v464;
            long v466;
            long v469;
            long v478;
            long v487;
            Object[] v488 = new Object[6];
            long v489;
            long v490;
            long v491;
            long v492;

        if (arg0 == 0) {
            // goto LABEL_133;
        }
        if (arg0.length <= 0) {
            // goto LABEL_133;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_133:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_398;
        }
        v11 = arg0[0].longValue();
        v490 = mG.a ^ v11;
        v15 = (mG.a ^ v11) ^ 0x29947C03254D;
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(30337, v487))) == 0) {
            v150 = Object.lookup();
            return;
            v152 = new Class[3];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v159 = MethodType.methodType();
            return;
            v489 = v150.findStatic();
            return;
            v164 = new Class[2];
            v170 = GetStaticObjectField(Long.class);
            v164[0] = v170;
            v164[1] = Long.TYPE;
            v173 = MethodType.methodType();
            v175 = new Object[3];
            v175[0] = v150;
            v175[1] = "\u00cc";
            v175[2] = v173;
            v487 = InternalUtil.invokeMethodHandle();
            v487 = InternalUtil.spreadOf();
            v181 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 30337, v181);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(30339, v487))) == 0) {
            v183 = Object.lookup();
            return;
            v185 = new Class[3];
            v185[0] = MethodHandles.Lookup.class;
            v185[1] = String.class;
            v185[2] = MethodType.class;
            v192 = MethodType.methodType();
            v489 = v183.findStatic();
            return;
            v198 = new Class[2];
            v204 = GetStaticObjectField(Long.class);
            v198[0] = v204;
            v198[1] = Long.TYPE;
            v207 = MethodType.methodType();
            v209 = new Object[3];
            v209[0] = v183;
            v209[1] = "\u00cc";
            v209[2] = v207;
            v487 = InternalUtil.invokeMethodHandle();
            v487 = InternalUtil.spreadOf();
            v213 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 30339, v213);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        if (self.b == 0) {
            return;
        }
        if (v40 == 0) {
            return;
        }
        if (v28 != 0) {
            if (self == 0) {
                // label LABEL_227:
            }
            // label LABEL_39:
            if (((int)(NativeSupport.raw(30360, v487))) == 0) {
                v251 = Object.lookup();
                return;
                v253 = new Class[3];
                v253[0] = MethodHandles.Lookup.class;
                v253[1] = String.class;
                v253[2] = MethodType.class;
                v260 = MethodType.methodType();
                return;
                v251.findStatic();
                v268 = new Class[3];
                v268[0] = Object.class;
                v275 = GetStaticObjectField(Long.class);
                v268[1] = v275;
                v268[2] = Long.TYPE;
                v278 = MethodType.methodType();
                v280 = new Object[3];
                v280[0] = v251;
                v280[1] = "\u00fa";
                v280[2] = v278;
                v487 = InternalUtil.invokeMethodHandle();
                v487 = InternalUtil.spreadOf();
                v286 = NewGlobalRef(v487);
                v487 = sub_46EF4360ED20(a1, 30360, v286);
            }
            v45 = new Object[3];
            v45[0] = self.e;
            v50 = Long.valueOf();
            v45[1] = v50;
            v51 = Long.valueOf();
            v45[2] = v51;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(30361, v487))) == 0) {
                v329 = Object.lookup();
                return;
                v331 = new Class[3];
                v331[0] = MethodHandles.Lookup.class;
                v331[1] = String.class;
                v331[2] = MethodType.class;
                v337 = MethodType.methodType();
                return;
                v491 = v329.findStatic();
                return;
                v343 = new Class[3];
                v343[0] = Object.class;
                v343[1] = Long.TYPE;
                v343[2] = Long.TYPE;
                v352 = MethodType.methodType();
                v354 = new Object[3];
                v354[0] = v329;
                v354[1] = "\u00fa";
                v354[2] = v352;
                v487 = InternalUtil.invokeMethodHandle();
                v487 = InternalUtil.spreadOf();
                v358 = NewGlobalRef(v487);
                v487 = sub_46EF4360ED20(a1, 30361, v358);
            }
            v56 = new Object[3];
            v56[0] = self.b;
            v61 = Long.valueOf();
            v56[1] = v61;
            v62 = Long.valueOf();
            v56[2] = v62;
            v65 = InternalUtil.invokeSpread();
            if (v40 != 0) {
                if (((int)(NativeSupport.raw(30363, v487))) == 0) {
                    v68 = Object.lookup();
                    v74 = new Class[1];
                    v74[0] = Object.class;
                    v492 = MethodType.methodType();
                    v86 = new Class[3];
                    v86[0] = Long.TYPE;
                    v86[1] = HB.class;
                    v86[2] = Boolean.class;
                    v95 = MethodType.methodType();
                    v491 = MethodHandleNatives.linkMethodHandleConstant();
                    v100 = new Class[1];
                    v100[0] = Boolean.class;
                    v102 = MethodType.methodType();
                    return;
                    v104 = new Class[6];
                    v104[0] = MethodHandles.Lookup.class;
                    v104[1] = String.class;
                    v104[2] = MethodType.class;
                    v104[3] = MethodType.class;
                    v104[4] = MethodHandle.class;
                    v104[5] = MethodType.class;
                    v112 = MethodType.methodType();
                    return;
                    v68.findStatic();
                    return;
                    v118 = new Class[3];
                    v118[0] = mG.class;
                    v118[1] = Long.TYPE;
                    v118[2] = HB.class;
                    v125 = MethodType.methodType();
                    v129 = new Object[6];
                    v129[0] = v68;
                    v129[1] = "accept";
                    v129[2] = v125;
                    v129[3] = v492;
                    v129[4] = v491;
                    v129[5] = v102;
                    v487 = InternalUtil.invokeMethodHandle();
                    v487 = InternalUtil.spreadOf();
                    v133 = NewGlobalRef(v487);
                    v487 = sub_46EF4360ED20(a1, 30363, v133);
                }
                v135 = new Object[3];
                v135[0] = self;
                v139 = Long.valueOf();
                v135[1] = v139;
                v135[2] = self.b;
                v143 = InternalUtil.invokeSpread();
                if ((v40.N(v65)) != 0) {
                    return;
                }
                // goto LABEL_398;
                return;
            }
            // label LABEL_398:
            return;
        }
        if (self == 0) {
            v244 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_332;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
        }
        if (mG.class == 0) {
            // goto LABEL_331;
        }
        if (self.e == 0) {
            // goto LABEL_331;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (((int)(NativeSupport.raw(30350, v487))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_232;
            }
            if (lookup == 0) {
                // goto LABEL_232;
            }
            v288 = Object.lookup();
            // goto LABEL_232;
            v290 = env;
            v291 = NativeSupport.raw(a1, 3, Class.class, 0);
            v290 = env;
            NativeSupport.raw(a1, v291, 0, MethodHandles.Lookup.class);
            v290 = env;
            NativeSupport.raw(a1, v291, 1, String.class);
            v290 = env;
            NativeSupport.raw(a1, v291, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_232;
            }
            v297 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            // goto LABEL_232;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_232;
            }
            v299 = env;
            if (self.findStatic == 0) {
                v245 = NativeSupport.raw(a1);
                // goto LABEL_233;
            }
            NativeSupport.raw(a1, "c");
            v288.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (Long.class == 0) {
                // goto LABEL_232;
            }
            v305 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_328;
            }
            v491 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v290 = env;
            if (Class.class == 0) {
                // goto LABEL_299;
            }
            v307 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_232;
            }
            v305 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_328;
            }
            v311 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v312 = env;
            NativeSupport.raw(a1, v307, 0, v311);
            if (Long.class == 0) {
                // goto LABEL_232;
            }
            v305 = env;
            if (Long.TYPE == 0) {
                // label LABEL_328:
                v245 = NativeSupport.raw(a1);
                // goto LABEL_233;
            }
            v316 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v307[1] = v316;
            if (MethodType.class == 0) {
                // goto LABEL_232;
            }
            v318 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v290 = env;
            v320 = NativeSupport.raw(a1, 3, Object.class, 0, v307, v297);
            v320[0] = v288;
            v320[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v320[2] = v318;
            if (InternalUtil.class == 0) {
                // goto LABEL_232;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_232;
            }
            v487 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_232;
            }
            v487 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v326 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 30350, v326);
            // goto LABEL_196;
            // label LABEL_299:
            v245 = NativeSupport.raw(a1);
            // goto LABEL_233;
        }
        // label LABEL_196:
        v216 = env;
        v217 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_331;
        }
        if (Integer.class == 0) {
            // goto LABEL_331;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_331;
        }
        v221 = Integer.valueOf();
        v217[0] = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_331;
        }
        v225 = Long.valueOf();
        v217[1] = v225;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_331;
        }
        v229 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (self.longValue == 0) {
            // goto LABEL_331;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (Object.class == 0) {
            // goto LABEL_331;
        }
        // goto LABEL_331;
        v216 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        v235 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        v15[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        v236 = Long.valueOf(v229.longValue());
        v229.longValue()[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        v237 = v40.N(v65).thenAccept(v143).e;
        v238 = v40.N(v65).thenAccept(v143).e;
        if ((v40.N(v65).thenAccept(v143).e) != 0) {
            v238[0] = /*value unresolved*/ null;
            v216 = env;
            if (((int)(NativeSupport.raw(a1, mG.class, mG.X, stack))) != 0) {
                return;
            }
            // goto LABEL_39;
            // goto LABEL_227;
            // goto LABEL_232;
            // goto LABEL_298;
            // label LABEL_331:
            v327 = NativeSupport.exceptionOccurred();
            // goto LABEL_333;
            // label LABEL_232:
            v245 = NativeSupport.exceptionOccurred();
            // label LABEL_233:
            v248 = env;
            if ((NativeSupport.raw(a1, v245, MatchException.class)) == 0) {
                if ((v245 instanceof MatchException) == 0) {
                    // goto LABEL_238;
                }
                // goto LABEL_385;
            }
            // goto LABEL_335;
        }
        v244 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_331;
        // label LABEL_332:
        v327 = NativeSupport.raw(a1);
        // goto LABEL_333;
        // label LABEL_298:
        v327 = NativeSupport.raw(a1);
        // label LABEL_333:
        v361 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_350:
            // goto LABEL_238;
        }
        if ((NativeSupport.raw(a1, v327, MatchException.class)) == 0) {
            v380 = v327 instanceof MatchException;
            // goto LABEL_384;
        }
        // label LABEL_335:
        if (((int)(NativeSupport.raw(30355, v487))) != 0) {
            // goto LABEL_336;
        }
        v378 = Object.lookup();
        v364 = env;
        if (Class.class == 0) {
            // goto LABEL_381;
        }
        v382 = NativeSupport.raw(a1, 3, Class.class, 0);
        v364 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_381;
        }
        NativeSupport.raw(a1, v382, 0, MethodHandles.Lookup.class);
        v364 = env;
        if (String.class == 0) {
            // goto LABEL_381;
        }
        NativeSupport.raw(a1, v382, 1, String.class);
        v364 = env;
        if (MethodType.class == 0) {
            // goto LABEL_381;
        }
        NativeSupport.raw(a1, v382, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_354;
        }
        v389 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_354;
        }
        // goto LABEL_354;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_354;
        }
        v391 = env;
        if (self.findStatic == 0) {
            v379 = NativeSupport.raw(a1);
            // goto LABEL_382;
        }
        v478 = NativeSupport.raw(a1, "d");
        v378.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_354;
        }
        v397 = env;
        v398 = NativeSupport.raw(a1, 3, Class.class, 0, v478, v389);
        v397 = env;
        NativeSupport.raw(a1, v398, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_380;
        }
        v403 = env;
        if (Long.TYPE == 0) {
            v416 = NativeSupport.raw(a1);
            // goto LABEL_435;
        }
        v405 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v398[1] = v405;
        v398[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_380;
        }
        v408 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_380;
        }
        v397 = env;
        v410 = NativeSupport.raw(a1, 3, Object.class, 0, v398);
        v410[0] = v378;
        v410[1] = "\u00cc";
        v410[2] = v408;
        v487 = InternalUtil.invokeMethodHandle();
        v487 = InternalUtil.spreadOf();
        v469 = NewGlobalRef(v487);
        v487 = sub_46EF4360ED20(a1, 30355, v469);
        // label LABEL_336:
        v364 = env;
        v365 = NativeSupport.raw(a1, 3, Object.class, 0);
        v365[0] = v327;
        v371 = Long.valueOf();
        v365[1] = v371;
        v372 = Long.valueOf();
        v365[2] = v372;
        v376 = InternalUtil.invokeSpread();
        if (v376 != 0) {
            Throw();
        } else {
            v466 = env;
            if (NullPointerException.class == 0) {
                v379 = NativeSupport.raw(a1);
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_354;
        // label LABEL_381:
        v379 = NativeSupport.raw(a1);
        // goto LABEL_382;
        // label LABEL_380:
        v416 = NativeSupport.exceptionOccurred();
        // label LABEL_435:
        if ((v416 instanceof MatchException) == 0) {
            Throw(v416);
            return;
        }
        // goto LABEL_386;
        v416 = NativeSupport.raw(a1);
        // goto LABEL_435;
        v246 = NativeSupport.exceptionOccurred();
        // goto LABEL_350;
        // label LABEL_354:
        v379 = NativeSupport.exceptionOccurred();
        // label LABEL_382:
        v418 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_238;
        }
        v380 = NativeSupport.raw(a1, v379, MatchException.class);
        // label LABEL_384:
        if (v380 == 0) {
            // goto LABEL_238;
        }
        // label LABEL_385:
        // label LABEL_386:
        if (((int)(NativeSupport.raw(30358, v487))) == 0) {
            v433 = Object.lookup();
            return;
            v435 = new Class[3];
            v435[0] = MethodHandles.Lookup.class;
            v435[1] = String.class;
            v435[2] = MethodType.class;
            v442 = MethodType.methodType();
            return;
            v433.findStatic();
            return;
            v447 = new Class[3];
            v447[0] = Object.class;
            v447[1] = Long.TYPE;
            v447[2] = Long.TYPE;
            v456 = MethodType.methodType();
            v458 = new Object[3];
            v458[0] = v433;
            v458[1] = "\u00cc";
            v458[2] = v456;
            v487 = InternalUtil.invokeMethodHandle();
            v487 = InternalUtil.spreadOf();
            v464 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 30358, v464);
        }
        v420 = new Object[3];
        v420[0] = v379;
        v425 = Long.valueOf();
        v420[1] = v425;
        v426 = Long.valueOf();
        v420[2] = v426;
        v430 = InternalUtil.invokeSpread();
        if (v430 != 0) {
            Throw();
            return;
        }
        // goto LABEL_398;
    }

    // native EA: 0x46ef3c05a600  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean X(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x807, ExceptionClear x4, ExceptionOccurred x6, GetArrayLength x43, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x235, IsInstanceOf x5, NewGlobalRef x80, NewIntArray x2, NewObjectArray x320, NewStringUTF x160, SetIntArrayRegion x40, SetObjectArrayElement x826, Throw x2, ThrowNew x3
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3c08b090  (([Ljava/lang/Object;)Ljava/lang/CharSequence;)
    // lift confidence: low
    private static CharSequence Q(Object[] arg0) {
            byte v13;
            long v20;
            long v25;
            long v26;
            long v30;
            long v33;
            long v36;
            long v41;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v64;
            long v70;
            long v71;
            long v75;
            long v77;
            long v79;
            long v81;
            long v87;
            long v88;
            long v92;
            long v93;
            long v98;
            long v100;
            long v107;
            long v112;
            long v115;
            long v123;
            long v125;
            long v131;
            long v133;
            long v135;
            long v142;
            long v147;
            long v150;
            long v158;
            long v160;
            long v166;
            long v167;
            long v175;
            long v176;
            long v179;

        if (arg0 == 0) {
            // goto LABEL_85;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_86;
        }
        if ((arg0[0] instanceof int[]) == 0) {
            // label LABEL_8:
            // goto LABEL_86;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_85:
            // label LABEL_86:
            return null;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(30391, v175))) == 0) {
            v176 = Object.lookup();
            return null;
            v33 = new Class[3];
            v36 = env;
            NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v176 = v176.findStatic();
            return null;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v176;
            v56[1] = "\u00cc";
            v56[2] = v54;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 30391, v62);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if ((v30 | arg0[0]) == 0) {
            if (((int)(NativeSupport.raw(30397, v179))) != 0) {
                return null;
            }
            v75 = NativeSupport.newString(0);
            v179 = v75.intern();
            v167 = NewGlobalRef(v179);
            sub_46EF4360ED20(a1, 30397, v167);
            return null;
            v77 = NativeSupport.exceptionOccurred();
            v79 = env;
            if (MatchException.class != 0) {
                if ((NativeSupport.raw(a1, v77, MatchException.class)) != 0) {
                    if (((int)(NativeSupport.raw(30399, v175))) == 0) {
                        v133 = Object.lookup();
                        return null;
                        v135 = new Class[3];
                        v135[0] = MethodHandles.Lookup.class;
                        v135[1] = String.class;
                        v135[2] = MethodType.class;
                        v142 = MethodType.methodType();
                        return null;
                        v133.findStatic();
                        return null;
                        v147 = new Class[3];
                        v150 = env;
                        NativeSupport.raw(a1, v147, 0, Object.class);
                        v147[1] = Long.TYPE;
                        v147[2] = Long.TYPE;
                        v158 = MethodType.methodType();
                        v160 = new Object[3];
                        v160[0] = v133;
                        v160[1] = "\u00cc";
                        v160[2] = v158;
                        v175 = InternalUtil.invokeMethodHandle();
                        v175 = InternalUtil.spreadOf();
                        v166 = NewGlobalRef(v175);
                        v175 = sub_46EF4360ED20(a1, 30399, v166);
                    }
                    v81 = new Object[3];
                    v81[0] = v77;
                    v87 = Long.valueOf();
                    v81[1] = v87;
                    v88 = Long.valueOf();
                    v81[2] = v88;
                    v92 = InternalUtil.invokeSpread();
                    if (v92 != 0) {
                        v93 = env;
                        // label LABEL_119:
                        NativeSupport.raw(a1, v92);
                        return null;
                    }
                    // goto LABEL_85;
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v93 = env;
            // goto LABEL_119;
        }
        if (((int)(NativeSupport.raw(30402, v175))) == 0) {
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
            v115 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v98;
            v125[1] = "\u00cc";
            v125[2] = v123;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 30402, v131);
        }
        v64 = new Object[3];
        v64[0] = arg0[0];
        v70 = Long.valueOf();
        v64[1] = v70;
        v71 = Long.valueOf();
        v64[2] = v71;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3c08cdb0  ((JLa/HB;Ljava/lang/Boolean;)V)
    // lift confidence: medium
    private void lambda$remove$0(long arg0, HB arg1, Boolean arg2) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v33;
            long v34;
            long v38;
            long v40;
            long v44;
            long v48;
            long v52;
            long v55;
            long v60;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v84;
            long v87;
            long v92;
            long v95;
            long v98;
            long v106;
            long v108;
            long v112;
            long v117;
            long v143;
            long v144;
            long v155;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v179;
            long v183;

        v13 = arg0 ^ mG.a;
        if (((int)(NativeSupport.raw(30405, v174))) == 0) {
            v170 = Object.lookup();
            return;
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v170 = v170.findStatic();
            return;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v170;
            v75[1] = "\u00cc";
            v75[2] = v73;
            v174 = InternalUtil.invokeMethodHandle();
            v174 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v174);
            v174 = sub_46EF4360ED20(a1, 30405, v81);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(30407, v174))) == 0) {
            v170 = Object.lookup();
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v92 = MethodType.methodType();
            v173 = v170.findStatic();
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, Object.class);
            v95[1] = Long.TYPE;
            v95[2] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v170;
            v108[1] = "\u00fa";
            v108[2] = v106;
            v174 = InternalUtil.invokeMethodHandle();
            v174 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v174);
            v174 = sub_46EF4360ED20(a1, 30407, v112);
        }
        v27 = new Object[3];
        v27[0] = v25;
        v33 = Long.valueOf();
        v27[1] = v33;
        v34 = Long.valueOf();
        v27[2] = v34;
        v38 = InternalUtil.invokeSpread();
        v183 = v13 ^ 0x59F1DB855D6B;
        if (((int)(NativeSupport.raw(30409, v174))) == 0) {
            v170 = Object.lookup();
            v117 = env;
            v173 = NativeSupport.raw(a1, Void.class);
            v179 = new Class[0];
            v179 = MethodType.methodType();
            v172 = new Class[3];
            v172[0] = Boolean.class;
            v172[1] = Long.TYPE;
            v172[2] = HB.class;
            v171 = MethodType.methodType();
            v171 = MethodHandleNatives.linkMethodHandleConstant();
            v177 = new Class[0];
            v176 = MethodType.methodType();
            v175 = new Class[6];
            v175[0] = MethodHandles.Lookup.class;
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v175[3] = MethodType.class;
            v175[4] = MethodHandle.class;
            v175[5] = MethodType.class;
            v177 = MethodType.methodType();
            v177 = v170.findStatic();
            v143 = new Class[4];
            v144 = env;
            NativeSupport.raw(a1, v143, 0, mG.class);
            v143[1] = Boolean.class;
            v143[2] = Long.TYPE;
            v143[3] = HB.class;
            v170 = MethodType.methodType();
            v170 = new Object[6];
            v170[0] = v170;
            v170[1] = "run";
            v170[2] = v170;
            v170[3] = v179;
            v170[4] = v171;
            v170[5] = v176;
            v174 = InternalUtil.invokeMethodHandle();
            v174 = InternalUtil.spreadOf();
            v155 = NewGlobalRef(v174);
            v174 = sub_46EF4360ED20(a1, 30409, v155);
        }
        v40 = new Object[4];
        v40[0] = self;
        v40[1] = arg2;
        v44 = Long.valueOf();
        v40[2] = v44;
        v40[3] = arg1;
        v48 = InternalUtil.invokeSpread();
        if (v38 != 0) {
            v38.execute(v48);
        }
    }

    // native EA: 0x46ef3c08efa0  ((Ljava/lang/Boolean;JLa/HB;)V)
    // lift confidence: low
    private void lambda$remove$1(Boolean arg0, long arg1, HB arg2) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x2, ExceptionCheck x769, ExceptionClear x1406, ExceptionOccurred x1295, GetArrayLength x39, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x220, IsInstanceOf x2210, IsSameObject x1, NewGlobalRef x76, NewIntArray x2, NewObjectArray x304, NewStringUTF x152, SetIntArrayRegion x39, SetObjectArrayElement x774, Throw x142, ThrowNew x50
        return;
    }

    // native EA: 0x46ef3c0ea2d0  ((JLa/HB;La/HB;)V)
    // lift confidence: medium
    private void lambda$update$0(long arg0, HB arg1, HB arg2) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v33;
            long v34;
            long v38;
            long v40;
            long v44;
            long v48;
            long v52;
            long v55;
            long v60;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v84;
            long v87;
            long v92;
            long v95;
            long v98;
            long v106;
            long v108;
            long v112;
            long v118;
            long v124;
            long v128;
            long v132;
            long v137;
            long v140;
            long v143;
            long v152;
            long v156;
            long v160;
            long v162;
            long v166;
            long v180;
            long v181;
            long v182;
            long v184;
            long v185;
            long v186;
            long v187;
            long v189;
            long v192;

        v13 = arg0 ^ mG.a;
        if (((int)(NativeSupport.raw(30490, v182))) == 0) {
            v185 = Object.lookup();
            return;
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v185 = v185.findStatic();
            return;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v185;
            v75[1] = "\u00cc";
            v75[2] = v73;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 30490, v81);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(30491, v182))) == 0) {
            v185 = Object.lookup();
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v92 = MethodType.methodType();
            v180 = v185.findStatic();
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, Object.class);
            v95[1] = Long.TYPE;
            v95[2] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v185;
            v108[1] = "\u00fa";
            v108[2] = v106;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 30491, v112);
        }
        v27 = new Object[3];
        v27[0] = v25;
        v33 = Long.valueOf();
        v27[1] = v33;
        v34 = Long.valueOf();
        v27[2] = v34;
        v38 = InternalUtil.invokeSpread();
        v192 = v13 ^ 0x252092C47106;
        if (((int)(NativeSupport.raw(30492, v182))) == 0) {
            v185 = Object.lookup();
            v118 = env;
            v181 = NativeSupport.raw(a1, Void.class);
            v187 = new Class[0];
            v187 = MethodType.methodType();
            v124 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v124, 0, Long.TYPE);
            v124[1] = HB.class;
            v124[2] = HB.class;
            v132 = MethodType.methodType();
            v184 = MethodHandleNatives.linkMethodHandleConstant();
            v137 = new Class[0];
            v189 = MethodType.methodType();
            v140 = new Class[6];
            v143 = env;
            NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
            v140[1] = String.class;
            v140[2] = MethodType.class;
            v140[3] = MethodType.class;
            v140[4] = MethodHandle.class;
            v140[5] = MethodType.class;
            v186 = MethodType.methodType();
            return;
            v186 = v185.findStatic();
            v152 = new Class[4];
            v152[0] = mG.class;
            v156 = env;
            NativeSupport.raw(a1, v152, 1, Long.TYPE);
            v152[2] = HB.class;
            v152[3] = HB.class;
            v160 = MethodType.methodType();
            v162 = new Object[6];
            v162[0] = v185;
            v162[1] = "run";
            v162[2] = v160;
            v162[3] = v187;
            v162[4] = v184;
            v162[5] = v189;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 30492, v166);
        }
        v40 = new Object[4];
        v40[0] = self;
        v44 = Long.valueOf();
        v40[1] = v44;
        v40[2] = arg2;
        v40[3] = arg1;
        v48 = InternalUtil.invokeSpread();
        if (v38 != 0) {
            v38.execute(v48);
        }
    }

    // native EA: 0x46ef3c0ec400  ((JLa/HB;La/HB;)V)
    // lift confidence: low
    private void lambda$update$1(long arg0, HB arg1, HB arg2) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, CallStaticVoidMethodA x2, CallVoidMethodA x1, ExceptionCheck x1009, ExceptionClear x4032, ExceptionOccurred x4020, GetArrayLength x52, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x294, IsInstanceOf x4002, IsSameObject x1, NewGlobalRef x100, NewIntArray x2, NewObjectArray x401, NewStringUTF x200, SetIntArrayRegion x52, SetObjectArrayElement x1012, Thro
        return;
    }

    // native EA: 0x46ef3c199890  ((La/HB;ZJZLa/HB;Ljava/lang/Throwable;)V)
    // lift confidence: medium
    private void lambda$rate$0(HB arg0, boolean arg1, long arg2, boolean arg3, HB arg4, Throwable arg5) {
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v35;
            long v36;
            long v40;
            long v42;
            long v46;
            long v50;
            long v54;
            long v58;
            long v62;
            long v65;
            long v70;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v94;
            long v97;
            long v105;
            long v108;
            long v116;
            long v118;
            long v122;
            long v127;
            long v158;
            long v159;
            long v175;
            long v192;
            long v193;
            long v194;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v209;

        v15 = arg2 ^ mG.a;
        if (((int)(NativeSupport.raw(30584, v194))) == 0) {
            v201 = Object.lookup();
            return;
            v62 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v70 = MethodType.methodType();
            v201 = v201.findStatic();
            return;
            v74 = new Class[2];
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v201;
            v85[1] = "\u00cc";
            v85[2] = v83;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 30584, v91);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(30585, v194))) == 0) {
            v201 = Object.lookup();
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
            v94[1] = String.class;
            v94[2] = MethodType.class;
            v192 = MethodType.methodType();
            return;
            v192 = v201.findStatic();
            v105 = new Class[3];
            v108 = env;
            NativeSupport.raw(a1, v105, 0, Object.class);
            v105[1] = Long.TYPE;
            v105[2] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v201;
            v118[1] = "\u00fa";
            v118[2] = v116;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 30585, v122);
        }
        v29 = new Object[3];
        v29[0] = v27;
        v35 = Long.valueOf();
        v29[1] = v35;
        v36 = Long.valueOf();
        v29[2] = v36;
        v40 = InternalUtil.invokeSpread();
        v209 = v15 ^ 0x1FCAB2A631D1;
        v201 = arg3;
        if (((int)(NativeSupport.raw(30587, v194))) == 0) {
            v192 = Object.lookup();
            v127 = env;
            v197 = NativeSupport.raw(a1, Void.class);
            v202 = new Class[0];
            v202 = MethodType.methodType();
            v193 = new Class[5];
            v193[0] = HB.class;
            v193[1] = HB.class;
            v193[2] = Boolean.TYPE;
            v193[3] = Long.TYPE;
            v193[4] = Boolean.TYPE;
            v193 = MethodType.methodType();
            v193 = MethodHandleNatives.linkMethodHandleConstant();
            v199 = new Class[0];
            v200 = MethodType.methodType();
            v198 = new Class[6];
            v198[0] = MethodHandles.Lookup.class;
            v198[1] = String.class;
            v198[2] = MethodType.class;
            v198[3] = MethodType.class;
            v198[4] = MethodHandle.class;
            v198[5] = MethodType.class;
            v199 = MethodType.methodType();
            v199 = v192.findStatic();
            v158 = new Class[6];
            v159 = env;
            NativeSupport.raw(a1, v158, 0, mG.class);
            v158[1] = HB.class;
            v158[2] = HB.class;
            v158[3] = Boolean.TYPE;
            v158[4] = Long.TYPE;
            v158[5] = Boolean.TYPE;
            v192 = MethodType.methodType();
            v192 = new Object[6];
            v192[0] = v192;
            v192[1] = "run";
            v192[2] = v192;
            v192[3] = v202;
            v192[4] = v193;
            v192[5] = v200;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v175 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 30587, v175);
        }
        v42 = new Object[6];
        v42[0] = self;
        v42[1] = arg0;
        v42[2] = arg4;
        v46 = Boolean.valueOf();
        v42[3] = v46;
        v50 = Long.valueOf();
        v42[4] = v50;
        v54 = Boolean.valueOf();
        v42[5] = v54;
        v58 = InternalUtil.invokeSpread();
        if (v40 != 0) {
            v40.execute(v58);
        }
    }

    // native EA: 0x46ef3c19be40  ((La/HB;La/HB;ZJZ)V)
    // lift confidence: low
    private void lambda$rate$1(HB arg0, HB arg1, boolean arg2, long arg3, boolean arg4) {
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v31;
            long v33;
            long v36;
            long v42;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v64;
            long v65;
            long v68;
            long v70;
            long v71;
            long v77;
            long v78;
            long v82;
            long v84;
            long v85;
            byte v86;
            long v91;
            long v92;
            long v93;
            long v96;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v116;
            long v120;
            long v122;
            long v127;
            long v128;
            long v133;
            long v135;
            long v138;
            long v139;
            long v143;
            long v148;
            long v149;
            long v153;
            long v154;
            long v157;
            long v159;
            long v166;
            long v171;
            long v180;
            long v182;
            long v188;
            long v192;
            long v194;
            long v201;
            long v203;
            long v209;
            long v210;
            long v215;
            long v217;
            long v220;
            long v221;
            long v225;
            long v227;
            long v228;
            long v232;
            long v238;
            long v239;
            long v244;
            long v246;
            long v247;
            long v249;
            long v254;
            long v256;
            long v263;
            long v268;
            long v277;
            long v279;
            long v286;
            long v288;
            long v295;
            long v302;
            long v304;
            long v309;
            long v315;
            long v318;
            long v320;
            long v326;
            long v328;
            long v331;
            long v334;
            long v340;
            long v345;
            long v349;
            long v355;
            long v356;
            long v362;
            long v368;
            long v373;
            long v375;
            long v382;
            long v390;
            long v395;
            long v400;
            long v403;
            long v405;
            long v411;
            long v414;
            long v417;
            long v423;
            long v424;
            Object[] v425 = new Object[5];
            long v426;

        v14 = mG.a ^ arg3;
        if (((int)(NativeSupport.raw(30589, v423))) == 0) {
            v31 = Object.lookup();
            return;
            v33 = new Class[3];
            v36 = env;
            NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v42 = MethodType.methodType();
            v426 = v31.findStatic();
            return;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v31;
            v56[1] = "\u00cc";
            v56[2] = v54;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 30589, v62);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        // goto LABEL_16;
        v64 = env;
        if (NullPointerException.class == 0) {
            v65 = NativeSupport.raw(a1);
            // label LABEL_50:
            v68 = env;
            if (MatchException.class == 0) {
                // goto LABEL_255;
            }
            if ((NativeSupport.raw(a1, v65, MatchException.class)) == 0) {
                // goto LABEL_256;
            }
            if (((int)(NativeSupport.raw(30591, v423))) != 0) {
                // label LABEL_53:
                v70 = env;
                v71 = NativeSupport.raw(a1, 3, Object.class, 0, v16);
                v71[0] = v65;
                v77 = Long.valueOf();
                v71[1] = v77;
                v78 = Long.valueOf();
                v71[2] = v78;
                v82 = InternalUtil.invokeSpread();
                if (v82 != 0) {
                    Throw();
                } else {
                    v331 = env;
                    if (NullPointerException.class == 0) {
                        v85 = NativeSupport.raw(a1);
                        // goto LABEL_117;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_69;
                // goto LABEL_116;
            }
            // label LABEL_69:
            v85 = NativeSupport.exceptionOccurred();
            // label LABEL_117:
            v68 = env;
            if (MatchException.class == 0) {
                // goto LABEL_255;
            }
            if ((NativeSupport.raw(a1, v85, MatchException.class)) == 0) {
                // goto LABEL_256;
            }
            // goto LABEL_120;
            v70 = env;
            if (Class.class == 0) {
                // goto LABEL_116;
            }
            v113 = NativeSupport.raw(a1, 3, Class.class, 0);
            v70 = env;
            // label LABEL_116:
            v85 = NativeSupport.raw(a1);
            // goto LABEL_117;
            NativeSupport.raw(a1, v113, 2, v116);
            if (methodType == 0) {
                // goto LABEL_69;
            }
            v120 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            // goto LABEL_69;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_69;
            }
            v122 = env;
            if (self.findStatic == 0) {
                v85 = NativeSupport.raw(a1);
                // goto LABEL_117;
            }
            v414 = NativeSupport.raw(a1, "d");
            v84.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            if (MatchException.class == 0) {
                // label LABEL_298:
                NativeSupport.exceptionOccurred();
                // goto LABEL_162;
            }
            v127 = env;
            v128 = NativeSupport.raw(a1, 3, Class.class, 0, v414, v120, MethodHandles.Lookup.class, v423);
            v127 = env;
            NativeSupport.raw(a1, v128, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            v133 = env;
            if (Long.TYPE == 0) {
                v139 = NativeSupport.raw(a1);
                // goto LABEL_311;
            }
            v135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v128[1] = v135;
            v128[2] = Long.TYPE;
            // label LABEL_115:
            // label LABEL_311:
            if ((v139 instanceof MatchException) == 0) {
                // goto LABEL_346;
            }
            // label LABEL_120:
            if (((int)(NativeSupport.raw(30593, v423))) != 0) {
                // goto LABEL_121;
            }
            v157 = Object.lookup();
            return;
            v159 = new Class[3];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v166 = MethodType.methodType();
            return;
            v157.findStatic();
            return;
            v171 = new Class[3];
            v171[0] = Object.class;
            v171[1] = Long.TYPE;
            v171[2] = Long.TYPE;
            v180 = MethodType.methodType();
            v182 = new Object[3];
            v182[0] = v157;
            v182[1] = "\u00cc";
            v182[2] = v180;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v188 = NewGlobalRef(v423);
            // goto LABEL_160;
            v127 = env;
            v334 = NativeSupport.raw(a1, 3, Object.class, 0, v128);
            v334[0] = v84;
            v334[1] = "\u00cc";
            v334[2] = v138;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v340 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 30591, v340);
            // goto LABEL_53;
            // goto LABEL_115;
            v139 = NativeSupport.raw(a1);
            // goto LABEL_311;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_16:
        if (v26 != 0) {
        } else {
            v86 = v139.b == arg0;
            if (v86 == 0) {
                return;
            }
        }
        if (arg1 == 0) {
            // goto LABEL_195;
        }
        if (Object.class == 0) {
            // goto LABEL_80;
        }
        // goto LABEL_80;
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        if (Long.class == 0) {
            // goto LABEL_80;
        }
        v91 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v92 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v14 ^ 0x7A23C8FD9A01[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            arg1[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (mG.class == 0) {
                // goto LABEL_80;
            }
            if (self.Q == 0) {
                // goto LABEL_80;
            }
            self.Q(arg1);
            if (v26 == 0) {
                return;
            }
            // label LABEL_195:
            if (self == 0) {
                v249 = env;
                if (NullPointerException.class == 0) {
                    v247 = NativeSupport.raw(a1);
                    // goto LABEL_223;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
            }
            v424 = NativeSupport.getField(self, v225);
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (((int)(NativeSupport.raw(30597, v423))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_218;
                }
                if (lookup == 0) {
                    // goto LABEL_218;
                }
                v286 = Object.lookup();
                // goto LABEL_218;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_381;
                }
                v288 = NativeSupport.raw(a1, 3, Class.class, 0);
                v99 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_381;
                }
                NativeSupport.raw(a1, v288, 0, MethodHandles.Lookup.class);
                v99 = env;
                if (String.class == 0) {
                    // goto LABEL_381;
                }
                NativeSupport.raw(a1, v288, 1, String.class);
                v99 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_381;
                }
                NativeSupport.raw(a1, v288, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_218;
                }
                v295 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                // goto LABEL_218;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_218;
                }
                v203 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_382;
                }
                NativeSupport.raw(a1, "d");
                v286.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                if (Void.class == 0) {
                    // goto LABEL_218;
                }
                v302 = env;
                if (Void.TYPE == 0) {
                    // goto LABEL_383;
                }
                v426 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_381;
                }
                v304 = NativeSupport.raw(a1, 4, Class.class, 0);
                v99 = env;
                if (Object.class == 0) {
                    // goto LABEL_381;
                }
                NativeSupport.raw(a1, v304, 0, Object.class);
                if (Boolean.class == 0) {
                    // goto LABEL_218;
                }
                v302 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_383;
                }
                v309 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v304[1] = v309;
                if (Long.class == 0) {
                    // goto LABEL_218;
                }
                v302 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_383;
                }
                v315 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v304[2] = v315;
                v304[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_218;
                }
                v318 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                v99 = env;
                if (Object.class == 0) {
                    // goto LABEL_381;
                }
                v320 = NativeSupport.raw(a1, 3, Object.class, 0, v304, v295);
                v320[0] = v286;
                v320[1] = "\u00fa";
                v320[2] = v318;
                if (InternalUtil.class == 0) {
                    // goto LABEL_218;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_218;
                }
                v423 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_218;
                }
                v423 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                v326 = NewGlobalRef(v423);
                v423 = sub_46EF4360ED20(a1, 30597, v326);
            }
            v227 = env;
            v228 = NativeSupport.raw(a1, 4, Object.class, 0);
            v228[0] = v424;
            if (Boolean.class == 0) {
                // goto LABEL_218;
            }
            if (Boolean.class == 0) {
                // goto LABEL_218;
            }
            if (Boolean.valueOf == 0) {
                // goto LABEL_218;
            }
            v232 = Boolean.valueOf();
            v228[1] = v232;
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (Long.class == 0) {
                // goto LABEL_218;
            }
            if (Long.class == 0) {
                // goto LABEL_218;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_218;
            }
            v238 = Long.valueOf();
            v228[2] = v238;
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            v239 = Long.valueOf();
            v228[3] = v239;
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_218;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_218;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_218;
            }
            InternalUtil.invokeSpread();
            v244 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_214;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_218;
            }
            if (self == 0) {
                v302 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_383;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
            }
            if (mG.class == 0) {
                // goto LABEL_218;
            }
            if (self.S == 0) {
                // goto LABEL_218;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (((int)(NativeSupport.raw(30599, v423))) != 0) {
                // label LABEL_319:
                v99 = env;
                if (Object.class == 0) {
                    // goto LABEL_381;
                }
                v345 = NativeSupport.raw(a1, 4, Object.class, 0);
                v345[0] = self.S;
                if (Boolean.class == 0) {
                    // goto LABEL_218;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_218;
                }
                if (Boolean.valueOf == 0) {
                    // goto LABEL_218;
                }
                v349 = Boolean.valueOf();
                v345[1] = v349;
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                if (Long.class == 0) {
                    // goto LABEL_218;
                }
                if (Long.class == 0) {
                    // goto LABEL_218;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_218;
                }
                v355 = Long.valueOf();
                v345[2] = v355;
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                v356 = Long.valueOf();
                v345[3] = v356;
                if (NativeSupport.hasException()) {
                    // goto LABEL_218;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_218;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_218;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_218;
                }
                InternalUtil.invokeSpread();
                v244 = env;
                if ((NativeSupport.raw(a1)) == 0) {
                    return;
                }
                // goto LABEL_218;
                // label LABEL_214:
                v246 = NativeSupport.raw(a1);
                // goto LABEL_219;
            }
            if (Object.class == 0) {
                // goto LABEL_218;
            }
            if (lookup == 0) {
                // goto LABEL_218;
            }
            v373 = Object.lookup();
            // goto LABEL_218;
            v99 = env;
            if (Class.class == 0) {
                // goto LABEL_381;
            }
            v375 = NativeSupport.raw(a1, 3, Class.class, 0);
            v99 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v375, 0, MethodHandles.Lookup.class);
            v99 = env;
            if (String.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v375, 1, String.class);
            v99 = env;
            if (MethodType.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v375, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_218;
            }
            v382 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            // goto LABEL_218;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_218;
            }
            v203 = env;
            if (self.findStatic == 0) {
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, "d");
            v373.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (Void.class == 0) {
                // goto LABEL_218;
            }
            v302 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v99 = env;
            if (Class.class == 0) {
                // goto LABEL_381;
            }
            v390 = NativeSupport.raw(a1, 4, Class.class, 0);
            v99 = env;
            if (Object.class == 0) {
                // goto LABEL_381;
            }
            NativeSupport.raw(a1, v390, 0, Object.class);
            if (Boolean.class == 0) {
                // goto LABEL_218;
            }
            v302 = env;
            v395 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v390[1] = v395;
            if (Long.class == 0) {
                // goto LABEL_218;
            }
            v302 = env;
            v400 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v390[2] = v400;
            v390[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_218;
            }
            v403 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            v99 = env;
            if (Object.class == 0) {
                // goto LABEL_381;
            }
            v405 = NativeSupport.raw(a1, 3, Object.class, 0, v390, v382);
            v405[0] = v373;
            v405[1] = "\u00fa";
            v405[2] = v403;
            if (InternalUtil.class == 0) {
                // goto LABEL_218;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_218;
            }
            v423 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_218;
            }
            v423 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            v411 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 30599, v411);
            // goto LABEL_319;
            // label LABEL_383:
            v246 = NativeSupport.raw(a1);
            // label LABEL_219:
            v68 = env;
            if ((NativeSupport.raw(a1, v246, MatchException.class)) != 0) {
                // goto LABEL_221;
            }
            // goto LABEL_256;
            // label LABEL_255:
            NativeSupport.raw(a1);
            // goto LABEL_256;
            v247 = NativeSupport.raw(a1);
            // label LABEL_223:
            v68 = env;
            if ((NativeSupport.raw(a1, v247, MatchException.class)) != 0) {
                // goto LABEL_226;
            }
            // goto LABEL_256;
            // goto LABEL_255;
            // label LABEL_80:
            v93 = NativeSupport.exceptionOccurred();
            // goto LABEL_81;
            v328 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_80;
            v93 = NativeSupport.raw(a1);
        } else {
            v93 = NativeSupport.raw(a1);
        }
        // label LABEL_81:
        v96 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_162:
            // goto LABEL_256;
        }
        if ((NativeSupport.raw(a1, v93, MatchException.class)) == 0) {
            if ((v93 instanceof MatchException) != 0) {
                // label LABEL_221:
                // label LABEL_226:
                if (((int)(NativeSupport.raw(30601, v423))) != 0) {
                    // label LABEL_121:
                    v143 = new Object[3];
                    v143[0] = v93;
                    v148 = Long.valueOf();
                    v143[1] = v148;
                    v149 = Long.valueOf();
                    v143[2] = v149;
                    v153 = InternalUtil.invokeSpread();
                    if (v153 == 0) {
                        return;
                    }
                    v154 = env;
                    // label LABEL_257:
                    NativeSupport.raw(a1);
                    return;
                }
                v254 = Object.lookup();
                return;
                v256 = new Class[3];
                v256[0] = MethodHandles.Lookup.class;
                v256[1] = String.class;
                v256[2] = MethodType.class;
                v263 = MethodType.methodType();
                return;
                v254.findStatic();
                return;
                v268 = new Class[3];
                v268[0] = Object.class;
                v268[1] = Long.TYPE;
                v268[2] = Long.TYPE;
                v277 = MethodType.methodType();
                v279 = new Object[3];
                v279[0] = v254;
                v279[1] = "\u00cc";
                v279[2] = v277;
                v423 = InternalUtil.invokeMethodHandle();
                v423 = InternalUtil.spreadOf();
                v188 = NewGlobalRef(v423);
                // label LABEL_160:
                v423 = sub_46EF4360ED20(a1, 30601, v188);
                // goto LABEL_121;
            }
            // label LABEL_256:
            v154 = env;
            // goto LABEL_257;
        }
        if (((int)(NativeSupport.raw(30595, v423))) != 0) {
            // label LABEL_84:
            v99 = env;
            v100 = NativeSupport.raw(a1, 3, Object.class, 0);
            v100[0] = v93;
            if (Long.class == 0) {
                // goto LABEL_218;
            }
            if (Long.class == 0) {
                // goto LABEL_218;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_218;
            }
            v106 = Long.valueOf();
            v100[1] = v106;
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            v107 = Long.valueOf();
            v100[2] = v107;
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_218;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_218;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_218;
            }
            v111 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (v111 != 0) {
                Throw();
                // label LABEL_218:
                v246 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v302 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_218;
            // goto LABEL_383;
            // label LABEL_381:
            v246 = NativeSupport.raw(a1);
            // goto LABEL_219;
        }
        if (Object.class == 0) {
            // goto LABEL_218;
        }
        if (lookup == 0) {
            // goto LABEL_218;
        }
        v192 = Object.lookup();
        // goto LABEL_218;
        v99 = env;
        if (Class.class == 0) {
            // goto LABEL_381;
        }
        v194 = NativeSupport.raw(a1, 3, Class.class, 0);
        v99 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_381;
        }
        NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
        v99 = env;
        if (String.class == 0) {
            // goto LABEL_381;
        }
        NativeSupport.raw(a1, v194, 1, String.class);
        v99 = env;
        if (MethodType.class == 0) {
            // goto LABEL_381;
        }
        NativeSupport.raw(a1, v194, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_218;
        }
        v201 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        // goto LABEL_218;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_218;
        }
        v203 = env;
        v417 = NativeSupport.raw(a1, "d");
        v192.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_218;
        }
        v209 = env;
        v210 = NativeSupport.raw(a1, 3, Class.class, 0, v417, v201, MethodHandles.Lookup.class, v423);
        v209 = env;
        NativeSupport.raw(a1, v210, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_186:
            v221 = NativeSupport.exceptionOccurred();
            // goto LABEL_344;
        }
        v215 = env;
        if (Long.TYPE == 0) {
            v221 = NativeSupport.raw(a1);
            // goto LABEL_344;
        }
        v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v210[1] = v217;
        v210[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_186;
        }
        v220 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        v209 = env;
        v362 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
        v362[0] = v192;
        v362[1] = "\u00cc";
        v362[2] = v220;
        v423 = InternalUtil.invokeMethodHandle();
        v423 = InternalUtil.spreadOf();
        v368 = NewGlobalRef(v423);
        v423 = sub_46EF4360ED20(a1, 30595, v368);
        // goto LABEL_84;
        // goto LABEL_186;
        v221 = NativeSupport.raw(a1);
        // label LABEL_344:
        if ((v221 instanceof MatchException) != 0) {
            // goto LABEL_226;
        }
        // label LABEL_346:
        v154 = env;
        // goto LABEL_257;
        // goto LABEL_298;
        // label LABEL_382:
        v246 = NativeSupport.raw(a1);
        // goto LABEL_219;
        v65 = NativeSupport.exceptionOccurred();
        // goto LABEL_50;
    }

    // native EA: 0x46ef3c1a0720  (()V)
    // lift confidence: medium
    private static void lambda$new$0() {
        return;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3c1a0730  ((Ljava/lang/MatchException;)Ljava/lang/MatchException;)
    // lift confidence: high
    private static MatchException a(MatchException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3c1a0740  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3c1a0ed0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3768;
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
        if (mG.class == 0) {
            // goto LABEL_186;
        }
        if (mG.f == 0) {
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
        if (mG.f == 0) {
            // goto LABEL_183;
        }
        v129 = mG.f.get(v9);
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
        if (mG.class == 0) {
            // goto LABEL_23;
        }
        if (mG.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (mG.m == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, mG.class, mG.m);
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
        if (((int)(NativeSupport.raw(30606, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 30606, v84);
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
        if (((int)(NativeSupport.raw(30608, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 30608, v108);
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
                    v129 = NativeSupport.raw(a1, mG.class, mG.m);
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
                                    if (mG.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= mG.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(30611, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 30611, v112);
                                    }
                                    if (mG.c[0] == 0) {
                                        break;
                                    }
                                    v129 = mG.c[0].getBytes(v106);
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
                                    v129 = mG.a(v129);
                                    if (mG.f == 0) {
                                        break;
                                    }
                                    v129 = mG.f.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(30610, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x47006D002F0061);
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
                v30 = sub_46EF4360ED20(a1, 30610, v58);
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

    // native EA: 0x46ef3c1a2bd0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3c1a2cd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = mG.a(v67);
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

    // native EA: 0x46ef3c1a3810  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (mG.class == 0) {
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
        if (mG.class == 0) {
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
        if (((int)(NativeSupport.raw(30616, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 30616, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(30617, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 30617, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(30618, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 30618, v82);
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
            super.<init>(v89, mG.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3c1a49c0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1522;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (mG.p == 0) {
            // goto LABEL_206;
        }
        v158 = mG.p.get(v9);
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
        if (mG.o == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= mG.o.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(mG.o, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(mG.o, v40, 2);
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
        if (mG.q == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = mG.q.get(v158);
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
            if (((int)(NativeSupport.raw(30623, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 30623, v119);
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
            if (((int)(NativeSupport.raw(30624, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 30624, v125);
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
                        if (((int)(NativeSupport.raw(30627, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x47006D002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 30627, v155);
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
            if (mG.class == 0) {
                // goto LABEL_185;
            }
            if (mG.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (mG.q == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, mG.class, mG.q);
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
        if (mG.p == 0) {
            // goto LABEL_206;
        }
        v158 = mG.p.putIfAbsent(v9);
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

    // native EA: 0x46ef3c1a6ca0  ((IJIIJ)I)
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

    // native EA: 0x46ef3c1a6d70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = mG.b(v73);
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

    // native EA: 0x46ef3c1a7970  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (mG.class == 0) {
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
        if (((int)(NativeSupport.raw(30631, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 30631, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(30632, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 30632, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(30633, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 30633, v86);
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

    // native EA: 0x46ef3c1a8be0  ((IJ)J)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4159;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (mG.u == 0) {
            // goto LABEL_214;
        }
        v166 = mG.u.get(v9);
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
        if (mG.t == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= mG.t.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(mG.t, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(mG.t, v40, 2);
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
        if (mG.v == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = mG.v.get(v166);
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
            if (((int)(NativeSupport.raw(30637, v191))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 30637, v127);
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
            if (((int)(NativeSupport.raw(30638, v190))) != 0) {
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
                v130 = sub_46EF4360ED20(a1, 30638, v133);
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
                        if (((int)(NativeSupport.raw(30640, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x47006D002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 30640, v163);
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
            if (mG.class == 0) {
                // goto LABEL_193;
            }
            if (mG.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (mG.v == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, mG.class, mG.v);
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
        if (mG.u == 0) {
            // goto LABEL_214;
        }
        v166 = mG.u.putIfAbsent(v9);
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

    // native EA: 0x46ef3c1ab0c0  ((IJJIJ)J)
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

    // native EA: 0x46ef3c1ab190  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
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
        v73 = mG.c(v73);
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

    // native EA: 0x46ef3c1abd90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (mG.class == 0) {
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
        if (((int)(NativeSupport.raw(30855, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 30855, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(30856, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 30856, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(30858, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 30858, v86);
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

    // native EA: 0x46ef3c1ad000  ((JJ)I)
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
        if (mG.class == 0) {
            // goto LABEL_138;
        }
        if (mG.C == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mG.C == 0) {
            // goto LABEL_135;
        }
        if (v6 >= mG.C.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (mG.C[0] != 0) {
            // goto LABEL_7;
        }
        if (mG.class == 0) {
            // goto LABEL_138;
        }
        if (mG.A == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mG.A == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= mG.A.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((mG.A[0] != 0) && ((mG.A[0] instanceof String) != 0)) {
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
                    v62 = ((-16) + ((v5 >> 35) & 0x7F)) + ((((-16) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = mG.A[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (mG.A[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = mG.A[0].toCharArray();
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
                        if (mG.class == 0) {
                            break;
                        }
                        if (mG.C == 0) {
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
                        if (mG.C == 0) {
                            // goto LABEL_135;
                        }
                        mG.C[(int)v6] = v50;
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

    // native EA: 0x46ef3c1adec0  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x233, GetStaticObjectField x9, NewGlobalRef x110, NewString x110, SetObjectArrayElement x114, ThrowNew x5
        return;
    }

    // native EA: 0x46ef3c1b9210  ((JJ)Ljava/lang/Class;)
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

        v53 = mG.a(arg0);
        v54 = v53;
        if (mG.A == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= mG.A.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((mG.A[0] == 0) || (v15 = mG.A[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((mG.A[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (mG.class == 0) {
            // goto LABEL_41;
        }
        if (mG.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (mG.C == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, mG.class, mG.C);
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
        if (mG.class == 0) {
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
        if (mG.class == 0) {
            // goto LABEL_41;
        }
        if (mG.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, mG.class, mG.A);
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

    // native EA: 0x46ef3c1b99f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3c1b9e70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (mG.class == 0) {
            // goto LABEL_4;
        }
        if (mG.a == 0) {
            // goto LABEL_4;
        }
        v30 = mG.a(arg0);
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
                if (mG.class == 0) {
                    // goto LABEL_4;
                }
                if (mG.b == 0) {
                    // goto LABEL_4;
                }
                v30 = mG.b(v30);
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

    // native EA: 0x46ef3c1ba250  ((JJ)Ljava/lang/reflect/Field;)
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

        if (mG.class == 0) {
            // goto LABEL_4;
        }
        if (mG.a == 0) {
            // goto LABEL_4;
        }
        v150 = mG.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mG.A == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (mG.A == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= mG.A.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (mG.A[0] != 0) {
            v16 = mG.A[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (mG.C == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (mG.C == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < mG.C.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (mG.C[0] != 0) {
                        v150 = mG.C[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (mG.C[0] != 0) {
                            v150 = mG.C[0].substring(v151);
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
                            if (mG.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mG.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = mG.b(v150);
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
                            if (mG.C[0] != 0) {
                                v150 = mG.C[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (mG.C[0] != 0) {
                                    v150 = mG.C[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (mG.C[0] != 0) {
                                        v150 = mG.C[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = mG.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (mG.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = mG.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (mG.A == 0) {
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
                                                if (mG.A == 0) {
                                                    // goto LABEL_182;
                                                }
                                                mG.A[(int)v151] = v124;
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
                                                        if (mG.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (mG.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = mG.b(v150);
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
                                            if (mG.C[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mG.C[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(30764, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 30764, v94);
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
                                                if (((int)(NativeSupport.raw(30766, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 30766, v148);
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
                                            if (mG.C[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mG.C[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = mG.C[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (mG.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (mG.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = mG.b(&0x8441BA1F5E853);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = mG.C[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (mG.class == 0) {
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
        v108 = mG.A[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (mG.A[0] == 0) {
            // goto LABEL_182;
        }
        v150 = mG.A[0].getKey();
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

    // native EA: 0x46ef3c1bc230  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3c1bc9b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (mG.class == 0) {
            // goto LABEL_4;
        }
        if (mG.a == 0) {
            // goto LABEL_4;
        }
        v37 = mG.a(arg0);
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
                if (mG.class == 0) {
                    // goto LABEL_4;
                }
                if (mG.b == 0) {
                    // goto LABEL_4;
                }
                v37 = mG.b(v37);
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

    // native EA: 0x46ef3c1bce10  ((JJ)Ljava/lang/reflect/Method;)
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

        if (mG.class == 0) {
            // goto LABEL_4;
        }
        if (mG.a == 0) {
            // goto LABEL_4;
        }
        v315 = mG.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mG.A == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (mG.A == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= mG.A.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((mG.A[0] == 0) || (v16 = mG.A[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = mG.A[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (mG.A[0] != 0) {
                v315 = mG.A[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.C == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.C == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.C.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.C[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.C[0].substring(v316);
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
        if (mG.class == 0) {
            // goto LABEL_4;
        }
        if (mG.b == 0) {
            // goto LABEL_4;
        }
        v315 = mG.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.C[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.C[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.C[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.C[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.C[0].substring(v316);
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
                if (mG.class == 0) {
                    // goto LABEL_4;
                }
                if (mG.b == 0) {
                    // goto LABEL_4;
                }
                v315 = mG.b(v315);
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
        if (mG.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (mG.a == 0) {
                // goto LABEL_4;
            }
            v315 = mG.a(&AbstractMap.SimpleImmutableEntry.C[0]);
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
            if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.C[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(30771, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 30771, v105);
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
            if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.C[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = mG.b(&0x8441BA1F5E853);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.C[0].getInterfaces();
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
                            if (mG.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mG.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = mG.b(v315);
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
                        if (mG.A == 0) {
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
                        if (mG.A == 0) {
                            // goto LABEL_289;
                        }
                        mG.A[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(30773, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 30773, v172);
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
                        if (((int)(NativeSupport.raw(30774, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 30774, v197);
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
                        if (mG.A[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mG.A[0].getName();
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
                        if (mG.A[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mG.A[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.C[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.C[0][0];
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
                                if (((int)(NativeSupport.raw(30777, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 30777, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.C[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.C[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.C[0].toString();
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
                        if (mG.class == 0) {
                            // goto LABEL_4;
                        }
                        if (mG.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = mG.b(&0x8441BA1F5E853);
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
            if (mG.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.A == 0) {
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
        if (Class.A == 0) {
            // goto LABEL_289;
        }
        Class.A[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3c1c0330  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 68)) > 0x2E) || (, !(_bittest64(&0x404000000001, (int)(v139 - 68))))) {
            if (((int)v139) != 223) {
                if (mG.class == 0) {
                    // goto LABEL_19;
                }
                if (mG.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (mG.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, mG.class, mG.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (mG.A == 0) {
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
                v139 = NativeSupport.raw(a1, mG.class, mG.A);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (mG.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, mG.class, mG.a, arg4);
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
                                    if (v139 == 204) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 250) {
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
        if (mG.class == 0) {
            // goto LABEL_19;
        }
        if (mG.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, mG.class, mG.c, arg4);
        v20 = env;
        if (mG.A == 0) {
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
        v139 = NativeSupport.raw(a1, mG.class, mG.A);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (mG.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, mG.class, mG.a, arg4);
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
                            case 106:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 223:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 114:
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
        if (((int)(NativeSupport.raw(30786, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 30786, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(30788, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 30788, v111);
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
        if (((int)(NativeSupport.raw(30789, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 30789, v114);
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

    // native EA: 0x46ef3c1c2140  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = mG.a(arg0);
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

    // native EA: 0x46ef3c1c27c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (mG.class == 0) {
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
        if (mG.class == 0) {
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
        if (((int)(NativeSupport.raw(30794, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 30794, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(30795, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 30795, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(30797, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 30797, v79);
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
            super.<init>(v86, mG.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3c1c3970  (()V)
    // lift confidence: low
    private static void _e48752e867384165f09bad1aa1df09d9() {
        // assembly fallback; JNI calls observed: AllocObject x12, CallCharMethodA x2, CallNonvirtualVoidMethodA x9, CallObjectMethodA x15, CallStaticLongMethodA x1, CallStaticObjectMethodA x8, CallVoidMethodA x3, ExceptionCheck x124, GetArrayLength x65, GetPrimitiveArrayCritical x40, GetStaticLongField x1, GetStaticObjectField x11, NewByteArray x9, NewGlobalRef x19, NewLongArray x2, NewObjectArray x19, NewString x15, NewStringUTF x8, PopLocalFra
        return;
    }

}
