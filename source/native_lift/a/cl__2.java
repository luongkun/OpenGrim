package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/cl
public class cl {

    private static double N; // D
    private static long r; // J
    private static long l; // J
    private static long C; // J
    private jC R; // La/jC;
    private jC u; // La/jC;
    private jB G; // La/jB;
    private boolean D; // Z
    private int B; // I
    private int F; // I
    private int a; // I
    private long T; // J
    private static AY[] O; // [La/AY;
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public cl() {
        // non-native constructor; body in original jar
    }

    public void f(M arg0, int arg1, LongPredicate arg2, long arg3) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef377a06d0  ((IIJ)V)
    // lift confidence: low
    public void s(int arg0, int arg1, long arg2) {
            long v8;
            long v13;
            long v14;
            long v19;
            long v24;
            long v25;
            long v30;
            long v31;
            long v35;
            long v41;
            long v46;
            long v48;
            long v49;
            long v53;
            long v59;
            long v64;
            long v66;
            long v67;
            long v68;
            long v72;
            long v75;
            long v77;
            long v80;
            long v85;
            long v90;
            long v96;
            long v99;
            long v101;
            long v107;
            long v109;
            long v111;
            long v114;
            long v124;
            long v130;
            long v139;
            long v141;
            long v145;
            long v147;
            long v148;
            long v150;
            long v152;
            long v158;
            long v159;
            long v160;
            long v164;
            long v167;
            long v171;
            long v176;
            long v180;
            long v184;
            long v185;
            long v191;
            long v195;
            long v201;
            long v203;
            long v208;
            long v215;
            long v217;
            long v223;
            long v225;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v238;
            byte v240;
            long v241;
            long v244;
            long v245;
            long v246;
            long v248;
            long v250;
            long v252;
            long v281;
            long v284;
            long v289;
            long v295;
            long v298;
            long v308;
            long v310;
            long v316;
            long v318;
            long v320;
            long v321;
            long v327;
            long v329;
            long v333;
            long v335;
            long v338;
            long v339;
            long v345;
            long v347;
            long v353;
            long v495;
            long v501;
            long v511;
            long v515;
            long v519;
            long v521;
            long v523;
            long v529;
            long v541;
            long v547;
            long v558;
            long v566;
            long v568;
            long v574;
            long v587;
            long v591;
            long v592;
            long v598;
            long v602;
            long v609;
            long v615;
            long v620;
            long v622;
            long v628;
            long v631;
            long v637;
            long v638;
            long v639;
            long v643;
            long v645;
            long v667;
            long v668;
            long v669;
            long v670;
            long v672;
            long v673;

        if (((int)(NativeSupport.raw(56128, v667))) == 0) {
            v75 = Object.lookup();
            return;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v85 = MethodType.methodType();
            v669 = v75.findStatic();
            return;
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v75;
            v101[1] = "V";
            v101[2] = v99;
            v667 = InternalUtil.invokeMethodHandle();
            v667 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v667);
            v667 = sub_46EF4360ED20(a1, 56128, v107);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v670 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56129, v667))) == 0) {
            v109 = Object.lookup();
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v669 = MethodType.methodType();
            return;
            v669 = v109.findStatic();
            v124 = new Class[4];
            v124[0] = Integer.TYPE;
            v130 = env;
            NativeSupport.raw(a1, v124, 1, Integer.TYPE);
            v124[2] = Long.TYPE;
            v124[3] = Long.TYPE;
            v139 = MethodType.methodType();
            v141 = new Object[3];
            v141[0] = v109;
            v141[1] = "V";
            v141[2] = v139;
            v667 = InternalUtil.invokeMethodHandle();
            v667 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v667);
            v667 = sub_46EF4360ED20(a1, 56129, v145);
        }
        v19 = new Object[4];
        v24 = Integer.valueOf();
        v19[0] = v24;
        v25 = Integer.valueOf();
        v19[1] = v25;
        v30 = Long.valueOf();
        v19[2] = v30;
        v31 = Long.valueOf();
        v19[3] = v31;
        v35 = InternalUtil.invokeSpread();
        v35.longValue();
        if (v670 != 0) {
            // goto LABEL_32;
        }
        if (self == 0) {
            v244 = env;
            if (NullPointerException.class == 0) {
                v246 = NativeSupport.raw(a1);
                v252 = env;
                if ((NativeSupport.raw(a1, v246, Pl.class)) == 0) {
                    if ((v246 instanceof Pl) == 0) {
                        // goto LABEL_383;
                    }
                    // goto LABEL_320;
                }
                // goto LABEL_223;
                // label LABEL_235:
                NativeSupport.raw(a1);
                // goto LABEL_383;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
        }
        if (cl.class == 0) {
            // goto LABEL_214;
        }
        v147 = env;
        if (self.R == 0) {
            v250 = NativeSupport.raw(a1);
            // goto LABEL_216;
        }
        v148 = NativeSupport.raw(a1, self, self.R);
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (((int)(NativeSupport.raw(56130, v667))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_209;
            }
            if (lookup == 0) {
                // goto LABEL_209;
            }
            v318 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (CallSite.class == 0) {
                // goto LABEL_209;
            }
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_456;
            }
            v321 = NativeSupport.raw(a1, 3, Class.class, 0);
            v320 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v321, 0, MethodHandles.Lookup.class);
            v320 = env;
            if (String.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v321, 1, String.class);
            v320 = env;
            if (MethodType.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v321, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_209;
            }
            v327 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (cl.class == 0) {
                // goto LABEL_209;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            v329 = env;
            if (self.findStatic == 0) {
                // goto LABEL_457;
            }
            NativeSupport.raw(a1, "c");
            v669 = v318.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (Long.class == 0) {
                // goto LABEL_209;
            }
            v333 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_458;
            }
            v673 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_456;
            }
            v335 = NativeSupport.raw(a1, 4, Class.class, 0);
            v320 = env;
            if (Object.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v335, 0, Object.class);
            v338 = env;
            v339 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v335[1] = v339;
            v335[2] = Long.TYPE;
            v335[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_209;
            }
            v345 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            v320 = env;
            if (Object.class == 0) {
                // goto LABEL_456;
            }
            v347 = NativeSupport.raw(a1, 3, Object.class, 0, v335, v327);
            v347[0] = v318;
            v347[1] = "g";
            v347[2] = v345;
            if (InternalUtil.class == 0) {
                // goto LABEL_209;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_209;
            }
            v667 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_209;
            }
            v667 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            v353 = NewGlobalRef(v667);
            v667 = sub_46EF4360ED20(a1, 56130, v353);
        }
        v150 = env;
        v152 = NativeSupport.raw(a1, 4, Object.class, 0);
        v152[0] = v148;
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_214;
        }
        v158 = Long.valueOf();
        v152[1] = v158;
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        v159 = Long.valueOf();
        v152[2] = v159;
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        v160 = Long.valueOf();
        v152[3] = v160;
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_214;
        }
        v164 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (self.longValue == 0) {
            // goto LABEL_214;
        }
        v670 = v164.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (((int)(NativeSupport.raw(56133, v667))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_209;
            }
            if (lookup == 0) {
                // goto LABEL_209;
            }
            v669 = Object.lookup();
            // goto LABEL_209;
            v320 = env;
            if (Class.class == 0) {
                // goto LABEL_456;
            }
            v495 = NativeSupport.raw(a1, 3, Class.class, 0);
            v320 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v495, 0, MethodHandles.Lookup.class);
            v320 = env;
            if (String.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v495, 1, String.class);
            v320 = env;
            if (MethodType.class == 0) {
                // goto LABEL_456;
            }
            NativeSupport.raw(a1, v495, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_209;
            }
            v501 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (cl.class == 0) {
                // goto LABEL_209;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            v329 = env;
            NativeSupport.raw(a1, aBxes);
            v669.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (Long.class == 0) {
                // goto LABEL_209;
            }
            v333 = env;
            v672 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v320 = env;
            v511 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_209;
            }
            v333 = env;
            v515 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v511[0] = v515;
            if (Long.class == 0) {
                // goto LABEL_209;
            }
            v333 = env;
            v519 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v511[1] = v519;
            if (MethodType.class == 0) {
                // goto LABEL_209;
            }
            v521 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            v320 = env;
            v523 = NativeSupport.raw(a1, 3, Object.class, 0, v511, v501);
            v523[0] = v669;
            v523[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v523[2] = v521;
            if (InternalUtil.class == 0) {
                // goto LABEL_209;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_209;
            }
            v667 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_209;
            }
            v667 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_209;
            }
            v529 = NewGlobalRef(v667);
            v667 = sub_46EF4360ED20(a1, 56133, v529);
            // goto LABEL_142;
            // goto LABEL_456;
            // goto LABEL_458;
            // label LABEL_456:
            v245 = NativeSupport.raw(a1);
            // goto LABEL_210;
            // label LABEL_458:
            v245 = NativeSupport.raw(a1);
            // label LABEL_210:
            v248 = env;
            if ((NativeSupport.raw(a1, v245, Pl.class)) != 0) {
                // goto LABEL_223;
            }
            if ((v245 instanceof Pl) != 0) {
                // goto LABEL_320;
            }
            // label LABEL_573:
            Throw(v245);
            return;
            // label LABEL_572:
            NativeSupport.raw(a1);
            // goto LABEL_573;
            // label LABEL_457:
            v245 = NativeSupport.raw(a1);
            // goto LABEL_210;
        }
        // label LABEL_142:
        v150 = env;
        if (Object.class == 0) {
            // goto LABEL_404;
        }
        v167 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_214;
        }
        if (Integer.class == 0) {
            // goto LABEL_214;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_214;
        }
        v171 = Integer.valueOf();
        v167[0] = v171;
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_214;
        }
        v176 = Long.valueOf();
        v167[1] = v176;
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_214;
        }
        v180 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (self.longValue == 0) {
            // goto LABEL_214;
        }
        v668 = v180.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (((int)(NativeSupport.raw(56135, v667))) != 0) {
            // goto LABEL_187;
        }
        if (Object.class == 0) {
            // goto LABEL_203;
        }
        if (lookup == 0) {
            // goto LABEL_203;
        }
        v669 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        // goto LABEL_203;
        v184 = env;
        if (Class.class == 0) {
            // goto LABEL_506;
        }
        v185 = NativeSupport.raw(a1, 3, Class.class, 0);
        v184 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_506;
        }
        NativeSupport.raw(a1, v185, 0, MethodHandles.Lookup.class);
        v184 = env;
        if (String.class == 0) {
            // goto LABEL_506;
        }
        NativeSupport.raw(a1, v185, 1, String.class);
        v184 = env;
        if (MethodType.class == 0) {
            // goto LABEL_506;
        }
        NativeSupport.raw(a1, v185, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_203;
        }
        v191 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // label LABEL_209:
            v245 = NativeSupport.exceptionOccurred();
            // goto LABEL_210;
        }
        if (cl.class == 0) {
            // goto LABEL_203;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_203;
        }
        v195 = env;
        if (self.findStatic == 0) {
            v241 = NativeSupport.raw(a1);
            // label LABEL_509:
            v248 = env;
            if ((NativeSupport.raw(a1, v241, Pl.class)) == 0) {
                if ((v241 instanceof Pl) == 0) {
                    // goto LABEL_573;
                }
                // goto LABEL_320;
            }
            // goto LABEL_223;
            // goto LABEL_572;
        }
        NativeSupport.raw(a1, "c");
        v669 = v669.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        if (Boolean.class == 0) {
            // goto LABEL_203;
        }
        v201 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_507;
        }
        v673 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v184 = env;
        if (Class.class == 0) {
            // label LABEL_506:
            v241 = NativeSupport.raw(a1);
            // goto LABEL_509;
        }
        v203 = NativeSupport.raw(a1, 5, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_203;
        }
        v201 = env;
        if (Long.TYPE == 0) {
            // label LABEL_507:
            v241 = NativeSupport.raw(a1);
            // goto LABEL_509;
        }
        v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v203[0] = v208;
        v203[1] = Long.TYPE;
        v203[2] = Long.TYPE;
        v203[3] = Long.TYPE;
        v203[4] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_203;
        }
        v215 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_209;
        }
        v184 = env;
        if (Object.class == 0) {
            // goto LABEL_506;
        }
        v217 = NativeSupport.raw(a1, 3, Object.class, 0, v203, v191);
        v217[0] = v669;
        v217[1] = "V";
        v217[2] = v215;
        if (InternalUtil.class == 0) {
            // goto LABEL_203;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_203;
        }
        v667 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_203;
        }
        v667 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        v223 = NewGlobalRef(v667);
        v667 = sub_46EF4360ED20(a1, 56135, v223);
        // label LABEL_187:
        v150 = env;
        if (Object.class == 0) {
            // goto LABEL_404;
        }
        v225 = NativeSupport.raw(a1, 5, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (Long.class == 0) {
            // goto LABEL_214;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_214;
        }
        v230 = Long.valueOf();
        v225[0] = v230;
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        v231 = Long.valueOf();
        v225[1] = v231;
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        v232 = Long.valueOf();
        v225[2] = v232;
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        v233 = Long.valueOf();
        v225[3] = v233;
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        v234 = Long.valueOf();
        v225[4] = v234;
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_214;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_214;
        }
        v238 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_203:
            v241 = NativeSupport.exceptionOccurred();
            // goto LABEL_509;
        }
        // label LABEL_214:
        v250 = NativeSupport.exceptionOccurred();
        // goto LABEL_216;
        v240 = v238.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_203;
        }
        if (v240 == 0) {
            // label LABEL_32:
            if (self == 0) {
            }
            if (((int)(NativeSupport.raw(56144, v667))) == 0) {
                v668 = Object.lookup();
                return;
                v281 = new Class[3];
                v284 = env;
                NativeSupport.raw(a1, v281, 0, MethodHandles.Lookup.class);
                v281[1] = String.class;
                v281[2] = MethodType.class;
                v289 = MethodType.methodType();
                return;
                v669 = v668.findStatic();
                v295 = new Class[4];
                v298 = env;
                NativeSupport.raw(a1, v295, 0, Object.class);
                v295[1] = Long.TYPE;
                v295[2] = Long.TYPE;
                v295[3] = Long.TYPE;
                v308 = MethodType.methodType();
                v310 = new Object[3];
                v310[0] = v668;
                v310[1] = "g";
                v310[2] = v308;
                v667 = InternalUtil.invokeMethodHandle();
                v667 = InternalUtil.spreadOf();
                v316 = NewGlobalRef(v667);
                v667 = sub_46EF4360ED20(a1, 56144, v316);
            }
            v41 = new Object[4];
            v41[0] = self.G;
            v46 = Long.valueOf();
            v41[1] = v46;
            v48 = Long.valueOf();
            v41[2] = v48;
            v49 = Long.valueOf();
            v41[3] = v49;
            v53 = InternalUtil.invokeSpread();
            v53.booleanValue();
            // goto LABEL_49;
        }
        if (self == 0) {
            v587 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_566;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_564;
            }
        }
        if (cl.class == 0) {
            // goto LABEL_564;
        }
        v587 = env;
        if (self.G == 0) {
            // goto LABEL_566;
        }
        v668 = NativeSupport.raw(a1, self, self.G);
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        if (((int)(NativeSupport.raw(56139, v667))) != 0) {
            // goto LABEL_550;
        }
        if (Object.class == 0) {
            // goto LABEL_564;
        }
        if (lookup == 0) {
            // goto LABEL_564;
        }
        v670 = Object.lookup();
        // goto LABEL_564;
        v591 = env;
        if (Class.class == 0) {
            // goto LABEL_565;
        }
        v592 = NativeSupport.raw(a1, 3, Class.class, 0);
        v591 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_565;
        }
        NativeSupport.raw(a1, v592, 0, MethodHandles.Lookup.class);
        v591 = env;
        if (String.class == 0) {
            // goto LABEL_565;
        }
        NativeSupport.raw(a1, v592, 1, String.class);
        v591 = env;
        if (MethodType.class == 0) {
            // goto LABEL_565;
        }
        NativeSupport.raw(a1, v592, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_564;
        }
        v598 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        if (cl.class == 0) {
            // goto LABEL_564;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_564;
        }
        v602 = env;
        if (self.findStatic == 0) {
            v645 = NativeSupport.raw(a1);
            // label LABEL_568:
            v248 = env;
            if ((NativeSupport.raw(a1, v645, Pl.class)) == 0) {
                if ((v645 instanceof Pl) == 0) {
                    // goto LABEL_573;
                }
                // goto LABEL_338;
            }
            // goto LABEL_320;
            // goto LABEL_572;
        }
        NativeSupport.raw(a1, "c");
        v670 = v670.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        if (Boolean.class == 0) {
            // goto LABEL_564;
        }
        v587 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_566:
            v645 = NativeSupport.raw(a1);
            // goto LABEL_568;
        }
        v672 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v591 = env;
        if (Class.class == 0) {
            // goto LABEL_565;
        }
        v609 = NativeSupport.raw(a1, 4, Class.class, 0);
        v591 = env;
        if (Object.class == 0) {
            // goto LABEL_565;
        }
        NativeSupport.raw(a1, v609, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_564:
            v645 = NativeSupport.exceptionOccurred();
            // goto LABEL_568;
        }
        v587 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_566;
        }
        v615 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v609[1] = v615;
        v609[2] = Long.TYPE;
        v609[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_564;
        }
        v620 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        v591 = env;
        if (Object.class == 0) {
            // goto LABEL_565;
        }
        v622 = NativeSupport.raw(a1, 3, Object.class, 0, v609, v598);
        v622[0] = v670;
        v622[1] = "g";
        v622[2] = v620;
        if (InternalUtil.class == 0) {
            // goto LABEL_564;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_564;
        }
        v667 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_564;
        }
        v667 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        v628 = NewGlobalRef(v667);
        v667 = sub_46EF4360ED20(a1, 56139, v628);
        // label LABEL_550:
        v591 = env;
        if (Object.class == 0) {
            // label LABEL_565:
            v645 = NativeSupport.raw(a1);
            // goto LABEL_568;
        }
        v631 = NativeSupport.raw(a1, 4, Object.class, 0);
        v631[0] = v668;
        if (Long.class == 0) {
            // goto LABEL_564;
        }
        if (Long.class == 0) {
            // goto LABEL_564;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_564;
        }
        v637 = Long.valueOf();
        v631[1] = v637;
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        v638 = Long.valueOf();
        v631[2] = v638;
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        v639 = Long.valueOf();
        v631[3] = v639;
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_564;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_564;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_564;
        }
        v643 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        if (Boolean.class == 0) {
            // goto LABEL_564;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_564;
        }
        v643.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_564;
        }
        // label LABEL_49:
        if (((int)(NativeSupport.raw(56147, v667))) == 0) {
            v668 = Object.lookup();
            return;
            v541 = new Class[3];
            v541[0] = MethodHandles.Lookup.class;
            v541[1] = String.class;
            v541[2] = MethodType.class;
            v547 = MethodType.methodType();
            v668 = v668.findStatic();
            v558 = new Class[5];
            v558[0] = Object.class;
            v558[1] = Long.TYPE;
            v558[2] = Long.TYPE;
            v558[3] = Long.TYPE;
            v558[4] = Long.TYPE;
            v566 = MethodType.methodType();
            v568 = new Object[3];
            v568[0] = v668;
            v568[1] = "g";
            v568[2] = v566;
            v667 = InternalUtil.invokeMethodHandle();
            v667 = InternalUtil.spreadOf();
            v574 = NewGlobalRef(v667);
            v667 = sub_46EF4360ED20(a1, 56147, v574);
        }
        v59 = new Object[5];
        v59[0] = self.u;
        v64 = Long.valueOf();
        v59[1] = v64;
        v66 = Long.valueOf();
        v59[2] = v66;
        v67 = Long.valueOf();
        v59[3] = v67;
        v68 = Long.valueOf();
        v59[4] = v68;
        v72 = InternalUtil.invokeSpread();
        v72.longValue();
    }

    // native EA: 0x46ef377a7a00  ((La/M;)Z)
    // lift confidence: medium
    public boolean T(M arg0) {
            long v12;
            long v18;
            long v19;
            long v23;
            long v27;
            long v32;
            long v34;
            long v35;
            long v39;
            long v43;
            long v45;
            long v52;
            long v62;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v83;
            long v88;
            long v97;
            long v100;
            long v105;
            long v108;
            long v113;
            long v115;
            long v119;
            long v123;
            long v124;

        if (((int)(NativeSupport.raw(56131, v123))) == 0) {
            v43 = Object.lookup();
            return false;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v52 = MethodType.methodType();
            v124 = v43.findStatic();
            v62 = new Class[3];
            v62[0] = Object.class;
            v62[1] = Long.TYPE;
            v62[2] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v43;
            v70[1] = "g";
            v70[2] = v68;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 56131, v76);
        }
        v12 = new Object[3];
        v12[0] = arg0;
        v18 = Long.valueOf();
        v12[1] = v18;
        v19 = Long.valueOf();
        v12[2] = v19;
        v23 = InternalUtil.invokeSpread();
        v23.longValue();
        if (((int)(NativeSupport.raw(56132, v123))) == 0) {
            v78 = Object.lookup();
            return false;
            v80 = new Class[3];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v88 = MethodType.methodType();
            v78.findStatic();
            v97 = new Class[4];
            v100 = env;
            NativeSupport.raw(a1, v97, 0, Object.class);
            v105 = env;
            v108 = NativeSupport.raw(a1, Long.class);
            v97[1] = v108;
            v97[2] = Long.TYPE;
            v97[3] = Long.TYPE;
            v113 = MethodType.methodType();
            v115 = new Object[3];
            v115[0] = v78;
            v115[1] = "g";
            v115[2] = v113;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 56132, v119);
        }
        v27 = new Object[4];
        v27[0] = self.G;
        v32 = Long.valueOf();
        v27[1] = v32;
        v34 = Long.valueOf();
        v27[2] = v34;
        v35 = Long.valueOf();
        v27[3] = v35;
        v39 = InternalUtil.invokeSpread();
        v39.booleanValue();
    }

    // native EA: 0x46ef377a8de0  ((II)Z)
    // lift confidence: low
    public boolean B(int arg0, int arg1) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            byte v27;
            long v29;
            int v30;
            int v31;
            long v33;
            int v34;
            long v36;
            long v39;
            long v45;
            long v47;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v70;
            long v71;
            long v73;
            long v75;
            long v76;
            long v82;
            long v83;
            long v87;
            long v89;
            long v90;
            long v92;
            long v94;
            long v97;
            long v101;
            long v103;
            long v108;
            long v109;
            long v114;
            long v116;
            long v120;
            long v121;
            long v124;
            long v125;
            long v131;
            long v132;
            long v136;
            long v138;
            long v139;
            long v141;
            long v144;
            long v145;
            long v151;
            long v152;
            long v156;
            long v158;
            long v159;
            long v161;
            byte v163;
            long v165;
            long v168;
            long v169;
            long v175;
            long v176;
            long v180;
            long v182;
            long v183;
            long v185;
            long v187;
            long v188;
            long v191;
            long v195;
            long v197;
            long v202;
            long v203;
            long v208;
            long v210;
            long v214;
            long v215;
            long v217;
            long v219;
            long v221;
            long v226;
            long v227;
            long v230;
            long v234;
            long v236;
            long v241;
            long v242;
            long v247;
            long v249;
            long v253;
            long v254;
            long v256;
            long v263;
            long v265;
            long v270;
            long v271;
            long v276;
            long v278;
            long v282;
            long v283;
            byte v285;
            long v287;
            long v293;
            long v294;
            long v298;
            long v300;
            long v304;
            long v306;
            long v313;
            long v318;
            long v321;
            long v329;
            long v331;
            long v337;
            long v339;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v357;
            long v360;
            long v366;
            long v369;
            long v375;
            long v378;
            long v384;
            long v387;
            long v389;
            long v391;
            long v393;
            long v399;
            long v400;

        if (((int)(NativeSupport.raw(56134, v399))) == 0) {
            v36 = Object.lookup();
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v45 = env;
            NativeSupport.raw(a1, v39, 2, MethodType.class);
            v47 = MethodType.methodType();
            v400 = v36.findStatic();
            return false;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "V";
            v61[2] = v59;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 56134, v67);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        // goto LABEL_20;
        v26 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_69;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_20:
        v26 = env;
        v27 = NativeSupport.raw(a1, self, self.D);
        if ((v22 != 0) || (v27 == 0)) {
            return false;
        }
        // goto LABEL_26;
        v29 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_194;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_26:
        v29 = env;
        v30 = NativeSupport.raw(a1, self, self.B);
        v31 = NativeSupport.raw(a1, (int)(arg0 - v30));
        if (v31 > (self.a + 1)) {
            return false;
        }
        // goto LABEL_32;
        v33 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_294;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_32:
        v33 = env;
        v34 = NativeSupport.raw(a1, self, self.F);
        NativeSupport.raw(a1, (int)(arg1 - v34));
        return false;
        // goto LABEL_171;
        // goto LABEL_293;
        // label LABEL_294:
        v339 = NativeSupport.raw(a1);
        // label LABEL_295:
        v219 = env;
        if ((NativeSupport.raw(a1, v339, Pl.class)) == 0) {
            v285 = v339 instanceof Pl;
            // goto LABEL_243;
        }
        // label LABEL_156:
        if (((int)(NativeSupport.raw(56142, v399))) != 0) {
            // goto LABEL_157;
        }
        if (Object.class == 0) {
            // goto LABEL_171;
        }
        if (lookup == 0) {
            // goto LABEL_171;
        }
        v185 = Object.lookup();
        // goto LABEL_171;
        v168 = env;
        if (Class.class == 0) {
            // goto LABEL_240;
        }
        v256 = NativeSupport.raw(a1, 3, Class.class, 0);
        v168 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_240;
        }
        NativeSupport.raw(a1, v256, 0, MethodHandles.Lookup.class);
        v168 = env;
        if (String.class == 0) {
            // goto LABEL_240;
        }
        NativeSupport.raw(a1, v256, 1, String.class);
        v168 = env;
        if (MethodType.class == 0) {
            // goto LABEL_240;
        }
        NativeSupport.raw(a1, v256, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_171;
        }
        v263 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        // goto LABEL_171;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_171;
        }
        v265 = env;
        if (self.findStatic == 0) {
            v183 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        v393 = NativeSupport.raw(a1, "c");
        v185.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_171:
            v183 = NativeSupport.exceptionOccurred();
            // goto LABEL_241;
        }
        v270 = env;
        v271 = NativeSupport.raw(a1, 3, Class.class, 0, v393, v263, MethodHandles.Lookup.class);
        v270 = env;
        NativeSupport.raw(a1, v271, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_239;
        }
        v276 = env;
        if (Long.TYPE == 0) {
            v283 = NativeSupport.raw(a1);
            // goto LABEL_366;
        }
        v278 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v271[1] = v278;
        v271[2] = Long.TYPE;
        // label LABEL_239:
        // label LABEL_366:
        v285 = v283 instanceof Pl;
        // label LABEL_243:
        if (v285 != 0) {
            if (((int)(NativeSupport.raw(56145, v399))) == 0) {
                v304 = Object.lookup();
                return false;
                v306 = new Class[3];
                v306[0] = MethodHandles.Lookup.class;
                v306[1] = String.class;
                v306[2] = MethodType.class;
                v313 = MethodType.methodType();
                return false;
                v304.findStatic();
                return false;
                v318 = new Class[3];
                v321 = env;
                NativeSupport.raw(a1, v318, 0, Object.class);
                v318[1] = Long.TYPE;
                v318[2] = Long.TYPE;
                v329 = MethodType.methodType();
                v331 = new Object[3];
                v331[0] = v304;
                v331[1] = "V";
                v331[2] = v329;
                v399 = InternalUtil.invokeMethodHandle();
                v399 = InternalUtil.spreadOf();
                v337 = NewGlobalRef(v399);
                v399 = sub_46EF4360ED20(a1, 56145, v337);
            }
            v287 = new Object[3];
            v287[0] = v283;
            v293 = Long.valueOf();
            v287[1] = v293;
            v294 = Long.valueOf();
            v287[2] = v294;
            v298 = InternalUtil.invokeSpread();
            if (v298 == 0) {
                return false;
            }
            // goto LABEL_310;
        }
        // label LABEL_258:
        v300 = env;
        // label LABEL_259:
        NativeSupport.raw(a1, v283);
        v270 = env;
        v378 = NativeSupport.raw(a1, 3, Object.class, 0, v271);
        v378[0] = v185;
        v378[1] = "V";
        v378[2] = v282;
        v399 = InternalUtil.invokeMethodHandle();
        v399 = InternalUtil.spreadOf();
        v384 = NewGlobalRef(v399);
        v399 = sub_46EF4360ED20(a1, 56142, v384);
        // label LABEL_157:
        v168 = env;
        v169 = NativeSupport.raw(a1, 3, Object.class, 0);
        v169[0] = v283;
        if (Long.class == 0) {
            // goto LABEL_171;
        }
        if (Long.class == 0) {
            // goto LABEL_171;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_171;
        }
        v175 = Long.valueOf();
        v169[1] = v175;
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        v176 = Long.valueOf();
        v169[2] = v176;
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_171;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_171;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_171;
        }
        v180 = InternalUtil.invokeSpread();
        v182 = env;
        if (NativeSupport.hasException()) {
            v183 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_171;
        }
        if (v180 != 0) {
            Throw(v180);
            // goto LABEL_171;
        }
        v349 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_171;
        v183 = NativeSupport.raw(a1);
        // label LABEL_241:
        v73 = env;
        v285 = NativeSupport.raw(a1, v183, Pl.class);
        // goto LABEL_243;
        // label LABEL_257:
        NativeSupport.raw(a1);
        // goto LABEL_258;
        // label LABEL_240:
        v183 = NativeSupport.raw(a1);
        // goto LABEL_241;
        // goto LABEL_239;
        v283 = NativeSupport.raw(a1);
        // goto LABEL_366;
        // label LABEL_309:
        v298 = NativeSupport.exceptionOccurred();
        // label LABEL_310:
        v300 = env;
        // goto LABEL_259;
        // label LABEL_298:
        NativeSupport.raw(a1);
        // goto LABEL_258;
        // label LABEL_293:
        v339 = NativeSupport.exceptionOccurred();
        // goto LABEL_295;
        // goto LABEL_193;
        // label LABEL_194:
        v217 = NativeSupport.raw(a1);
        // label LABEL_195:
        v219 = env;
        if (Pl.class == 0) {
            // goto LABEL_298;
        }
        if ((NativeSupport.raw(a1, v217, Pl.class)) == 0) {
            v221 = env;
            // goto LABEL_198;
        }
        // label LABEL_110:
        if (((int)(NativeSupport.raw(56138, v399))) != 0) {
            // goto LABEL_111;
        }
        if (Object.class == 0) {
            // goto LABEL_125;
        }
        if (lookup == 0) {
            // goto LABEL_125;
        }
        v141 = Object.lookup();
        // goto LABEL_125;
        v187 = env;
        if (Class.class == 0) {
            // goto LABEL_200;
        }
        v188 = NativeSupport.raw(a1, 3, Class.class, 0);
        v187 = env;
        // label LABEL_200:
        v139 = NativeSupport.raw(a1);
        // goto LABEL_126;
        NativeSupport.raw(a1, v188, 2, v191);
        if (methodType == 0) {
            // goto LABEL_125;
        }
        v195 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        // goto LABEL_125;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_125;
        }
        v197 = env;
        if (self.findStatic == 0) {
            v139 = NativeSupport.raw(a1);
            // goto LABEL_126;
        }
        v389 = NativeSupport.raw(a1, "c");
        v141.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (Pl.class == 0) {
            // goto LABEL_309;
        }
        v202 = env;
        v203 = NativeSupport.raw(a1, 3, Class.class, 0, v389, v195, MethodHandles.Lookup.class);
        v202 = env;
        NativeSupport.raw(a1, v203, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        v208 = env;
        if (Long.TYPE == 0) {
            v215 = NativeSupport.raw(a1);
            // goto LABEL_347;
        }
        v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v203[1] = v210;
        v203[2] = Long.TYPE;
        // label LABEL_190:
        // label LABEL_347:
        v221 = env;
        // label LABEL_198:
        if ((NativeSupport.raw(a1, v215, Pl.class)) == 0) {
            // goto LABEL_258;
        }
        // goto LABEL_128;
        v202 = env;
        v360 = NativeSupport.raw(a1, 3, Object.class, 0, v203);
        v360[0] = v141;
        v360[1] = "V";
        v360[2] = v214;
        v399 = InternalUtil.invokeMethodHandle();
        v399 = InternalUtil.spreadOf();
        v366 = NewGlobalRef(v399);
        v399 = sub_46EF4360ED20(a1, 56138, v366);
        // label LABEL_111:
        v124 = env;
        if (Object.class == 0) {
            v71 = NativeSupport.raw(a1);
            v73 = env;
            if (Pl.class == 0) {
                // goto LABEL_257;
            }
            if ((NativeSupport.raw(a1, v71, Pl.class)) == 0) {
                // goto LABEL_258;
            }
            // goto LABEL_128;
        }
        v125 = NativeSupport.raw(a1, 3, Object.class, 0);
        v125[0] = v71;
        v131 = Long.valueOf();
        v125[1] = v131;
        v132 = Long.valueOf();
        v125[2] = v132;
        v136 = InternalUtil.invokeSpread();
        v138 = env;
        if (NativeSupport.hasException()) {
            v139 = NativeSupport.raw(a1);
            // label LABEL_126:
            v73 = env;
            if (Pl.class == 0) {
                // goto LABEL_257;
            }
            if ((NativeSupport.raw(a1, v139, Pl.class)) == 0) {
                // goto LABEL_258;
            }
            // label LABEL_128:
            if (((int)(NativeSupport.raw(56140, v399))) != 0) {
                // label LABEL_129:
                v144 = env;
                v145 = NativeSupport.raw(a1, 3, Object.class, 0);
                v145[0] = v139;
                v151 = Long.valueOf();
                v145[1] = v151;
                v152 = Long.valueOf();
                v145[2] = v152;
                v156 = InternalUtil.invokeSpread();
                v158 = env;
                if (NativeSupport.hasException()) {
                    v159 = NativeSupport.raw(a1);
                    // label LABEL_144:
                    v73 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_257;
                    }
                    v163 = NativeSupport.raw(a1, v159, Pl.class);
                    // goto LABEL_146;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v156 != 0) {
                        Throw(v156);
                    } else {
                        v347 = env;
                        if (NullPointerException.class == 0) {
                            v159 = NativeSupport.raw(a1);
                            // goto LABEL_144;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_143:
                v159 = NativeSupport.exceptionOccurred();
                // goto LABEL_144;
                v165 = NativeSupport.raw(a1);
                // label LABEL_154:
                v73 = env;
                if (Pl.class == 0) {
                    // goto LABEL_257;
                }
                if ((NativeSupport.raw(a1, v165, Pl.class)) == 0) {
                    // goto LABEL_258;
                }
                // goto LABEL_156;
            }
            if (Object.class == 0) {
                v165 = NativeSupport.exceptionOccurred();
                // goto LABEL_154;
            }
            if (lookup == 0) {
                // goto LABEL_143;
            }
            v161 = Object.lookup();
            // goto LABEL_143;
            v226 = env;
            if (Class.class == 0) {
                // goto LABEL_220;
            }
            v227 = NativeSupport.raw(a1, 3, Class.class, 0);
            v226 = env;
            // label LABEL_220:
            v159 = NativeSupport.raw(a1);
            // goto LABEL_144;
            NativeSupport.raw(a1, v227, 2, v230);
            if (methodType == 0) {
                // goto LABEL_143;
            }
            v234 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            // goto LABEL_143;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            v236 = env;
            if (self.findStatic == 0) {
                v159 = NativeSupport.raw(a1);
                // goto LABEL_144;
            }
            v391 = NativeSupport.raw(a1, "c");
            v161.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (Pl.class == 0) {
                // goto LABEL_309;
            }
            v241 = env;
            v242 = NativeSupport.raw(a1, 3, Class.class, 0, v391, v234, MethodHandles.Lookup.class);
            v241 = env;
            NativeSupport.raw(a1, v242, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_219;
            }
            v247 = env;
            if (Long.TYPE == 0) {
                v254 = NativeSupport.raw(a1);
                // goto LABEL_357;
            }
            v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v242[1] = v249;
            v242[2] = Long.TYPE;
            // label LABEL_219:
            // label LABEL_357:
            v163 = v254 instanceof Pl;
            // label LABEL_146:
            if (v163 == 0) {
                // goto LABEL_258;
            }
            // goto LABEL_156;
            v241 = env;
            v369 = NativeSupport.raw(a1, 3, Object.class, 0, v242);
            v369[0] = v161;
            v369[1] = "V";
            v369[2] = v253;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v375 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 56140, v375);
            // goto LABEL_129;
            // goto LABEL_219;
            v254 = NativeSupport.raw(a1);
            // goto LABEL_357;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v136 != 0) {
                Throw(v136);
            } else {
                v345 = env;
                if (NullPointerException.class == 0) {
                    v139 = NativeSupport.raw(a1);
                    // goto LABEL_126;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_125:
        v139 = NativeSupport.exceptionOccurred();
        // goto LABEL_126;
        // goto LABEL_190;
        v215 = NativeSupport.raw(a1);
        // goto LABEL_347;
        // label LABEL_193:
        v217 = NativeSupport.exceptionOccurred();
        // goto LABEL_195;
        // goto LABEL_68;
        // label LABEL_69:
        v70 = NativeSupport.raw(a1);
        // label LABEL_70:
        v73 = env;
        if (Pl.class == 0) {
            // goto LABEL_257;
        }
        if ((NativeSupport.raw(a1, v70, Pl.class)) == 0) {
            // goto LABEL_258;
        }
        if (((int)(NativeSupport.raw(56136, v399))) != 0) {
            // label LABEL_73:
            v75 = env;
            v76 = NativeSupport.raw(a1, 3, Object.class, 0);
            v76[0] = v70;
            v82 = Long.valueOf();
            v76[1] = v82;
            v83 = Long.valueOf();
            v76[2] = v83;
            v87 = InternalUtil.invokeSpread();
            v89 = env;
            if (NativeSupport.hasException()) {
                v90 = NativeSupport.raw(a1);
                // label LABEL_108:
                v73 = env;
                if (Pl.class == 0) {
                    // goto LABEL_257;
                }
                if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                    // goto LABEL_258;
                }
                // goto LABEL_110;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v87 != 0) {
                    Throw(v87);
                } else {
                    v343 = env;
                    if (NullPointerException.class == 0) {
                        v90 = NativeSupport.raw(a1);
                        // goto LABEL_108;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_87:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_108;
            // goto LABEL_107;
        }
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        if (lookup == 0) {
            // goto LABEL_87;
        }
        v92 = Object.lookup();
        // goto LABEL_87;
        v75 = env;
        if (Class.class == 0) {
            // goto LABEL_107;
        }
        v94 = NativeSupport.raw(a1, 3, Class.class, 0);
        v75 = env;
        // label LABEL_107:
        v90 = NativeSupport.raw(a1);
        // goto LABEL_108;
        NativeSupport.raw(a1, v94, 2, v97);
        if (methodType == 0) {
            // goto LABEL_87;
        }
        v101 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        // goto LABEL_87;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_87;
        }
        v103 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_108;
        }
        v387 = NativeSupport.raw(a1, "c");
        v92.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (Pl.class == 0) {
            // goto LABEL_309;
        }
        v108 = env;
        v109 = NativeSupport.raw(a1, 3, Class.class, 0, v387, v101, MethodHandles.Lookup.class);
        v108 = env;
        NativeSupport.raw(a1, v109, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_106:
            v121 = NativeSupport.exceptionOccurred();
            // goto LABEL_336;
        }
        v114 = env;
        if (Long.TYPE == 0) {
            v121 = NativeSupport.raw(a1);
            // goto LABEL_336;
        }
        v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v109[1] = v116;
        v109[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_106;
        }
        v120 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v108 = env;
        v351 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
        v351[0] = v92;
        v351[1] = "V";
        v351[2] = v120;
        v399 = InternalUtil.invokeMethodHandle();
        v399 = InternalUtil.spreadOf();
        v357 = NewGlobalRef(v399);
        v399 = sub_46EF4360ED20(a1, 56136, v357);
        // goto LABEL_73;
        // goto LABEL_106;
        v121 = NativeSupport.raw(a1);
        // label LABEL_336:
        if ((v121 instanceof Pl) == 0) {
            // goto LABEL_258;
        }
        // goto LABEL_110;
        // label LABEL_68:
        v70 = NativeSupport.exceptionOccurred();
        // goto LABEL_70;
    }

    // native EA: 0x46ef377acd30  ((La/M1;La/mz;J)Z)
    // lift confidence: low
    public boolean z(M1 arg0, mz arg1, long arg2) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, ExceptionCheck x191, ExceptionClear x24, ExceptionOccurred x56, GetStaticLongField x1, GetStaticObjectField x48, IsInstanceOf x21, NewGlobalRef x19, NewObjectArray x75, NewStringUTF x38, SetObjectArrayElement x231, Throw x6, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    public boolean G(int arg0, int arg1, long arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef377b8460  ((J)V)
    // lift confidence: medium
    public void h(long arg0) {
            long v10;
            long v14;
            long v18;
            long v21;
            long v26;
            long v27;
            long v34;
            long v38;
            long v42;
            long v45;
            long v50;
            long v51;
            long v61;
            long v87;
            long v92;
            long v99;
            long v100;
            long v105;
            long v108;
            long v115;
            long v121;
            long v124;
            long v127;
            long v133;
            long v136;
            long v139;
            long v144;
            long v150;
            long v152;
            long v160;
            long v162;
            long v166;
            long v173;
            long v199;
            long v204;
            long v211;
            long v212;
            long v215;
            long v218;
            long v226;
            long v230;
            long v233;
            long v236;
            long v242;
            long v245;
            long v248;
            long v253;
            long v259;
            long v262;
            long v271;
            long v273;
            long v277;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v303;

        if (((int)(NativeSupport.raw(56150, v297))) == 0) {
            v303 = Object.lookup();
            v61 = new Class[2];
            v61[0] = Long.TYPE;
            v61[1] = Long.TYPE;
            v298 = MethodType.methodType();
            v301 = new Class[3];
            v301[0] = Long.TYPE;
            v301[1] = Long.TYPE;
            v301[2] = Long.TYPE;
            v87 = MethodType.methodType();
            v299 = MethodHandleNatives.linkMethodHandleConstant();
            v92 = new Class[2];
            v92[0] = Long.TYPE;
            v99 = env;
            v100 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v92[1] = v100;
            v300 = MethodType.methodType();
            v105 = new Class[6];
            v108 = env;
            NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v105[3] = MethodType.class;
            v105[4] = MethodHandle.class;
            v105[5] = MethodType.class;
            v115 = MethodType.methodType();
            v296 = v303.findStatic();
            return;
            v121 = new Class[1];
            v121[0] = Long.TYPE;
            v124 = MethodType.methodType();
            v127 = new Object[6];
            v127[0] = v303;
            v127[1] = "E";
            v127[2] = v124;
            v127[3] = v298;
            v127[4] = v299;
            v127[5] = v300;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 56150, v133);
        }
        v10 = new Object[1];
        v14 = Long.valueOf();
        v10[0] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56152, v297))) == 0) {
            v303 = Object.lookup();
            v136 = new Class[3];
            v139 = env;
            NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v144 = MethodType.methodType();
            v299 = v303.findStatic();
            v150 = new Class[4];
            v150[0] = Object.class;
            v152 = env;
            NativeSupport.raw(a1, v150, 1, Object.class);
            v150[2] = Long.TYPE;
            v150[3] = Long.TYPE;
            v160 = MethodType.methodType();
            v162 = new Object[3];
            v162[0] = v303;
            v162[1] = "g";
            v162[2] = v160;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 56152, v166);
        }
        v21 = new Object[4];
        v21[0] = self.R;
        v21[1] = v18;
        v26 = Long.valueOf();
        v21[2] = v26;
        v27 = Long.valueOf();
        v21[3] = v27;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56153, v297))) == 0) {
            v303 = Object.lookup();
            v173 = new Class[2];
            v173[0] = Long.TYPE;
            v173[1] = Long.TYPE;
            v298 = MethodType.methodType();
            v301 = new Class[3];
            v301[0] = Long.TYPE;
            v301[1] = Long.TYPE;
            v301[2] = Long.TYPE;
            v199 = MethodType.methodType();
            v299 = MethodHandleNatives.linkMethodHandleConstant();
            v204 = new Class[2];
            v204[0] = Long.TYPE;
            v211 = env;
            v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v204[1] = v212;
            v300 = MethodType.methodType();
            v215 = new Class[6];
            v218 = env;
            NativeSupport.raw(a1, v215, 0, MethodHandles.Lookup.class);
            v215[1] = String.class;
            v215[2] = MethodType.class;
            v215[3] = MethodType.class;
            v215[4] = MethodHandle.class;
            v215[5] = MethodType.class;
            v226 = MethodType.methodType();
            v303 = v303.findStatic();
            return;
            v230 = new Class[1];
            v230[0] = Long.TYPE;
            v233 = MethodType.methodType();
            v236 = new Object[6];
            v236[0] = v303;
            v236[1] = "E";
            v236[2] = v233;
            v236[3] = v298;
            v236[4] = v299;
            v236[5] = v300;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v242 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 56153, v242);
        }
        v34 = new Object[1];
        v38 = Long.valueOf();
        v34[0] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56154, v297))) == 0) {
            v303 = Object.lookup();
            return;
            v245 = new Class[3];
            v248 = env;
            NativeSupport.raw(a1, v245, 0, MethodHandles.Lookup.class);
            v245[1] = String.class;
            v245[2] = MethodType.class;
            v253 = MethodType.methodType();
            return;
            v299 = v303.findStatic();
            v259 = new Class[4];
            v259[0] = Object.class;
            v262 = env;
            NativeSupport.raw(a1, v259, 1, Object.class);
            v259[2] = Long.TYPE;
            v259[3] = Long.TYPE;
            v271 = MethodType.methodType();
            v273 = new Object[3];
            v273[0] = v303;
            v273[1] = "g";
            v273[2] = v271;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v277 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 56154, v277);
        }
        v45 = new Object[4];
        v45[0] = self.u;
        v45[1] = v42;
        v50 = Long.valueOf();
        v45[2] = v50;
        v51 = Long.valueOf();
        v45[3] = v51;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef377bb6e0  (()V)
    // lift confidence: medium
    public void l() {
            long v10;
            long v15;
            long v16;
            long v24;
            long v29;
            long v30;
            long v38;
            long v43;
            long v44;
            long v49;
            long v53;
            long v57;
            long v61;
            int v63;
            long v68;
            long v70;
            long v76;
            long v84;
            long v87;
            long v96;
            long v98;
            long v104;
            long v108;
            long v111;
            long v116;
            long v122;
            long v125;
            long v134;
            long v136;
            long v142;
            long v145;
            long v147;
            long v150;
            long v155;
            long v164;
            long v167;
            long v175;
            long v177;
            long v183;
            long v185;
            long v187;
            long v195;
            long v205;
            long v212;
            long v214;
            long v218;
            long v227;
            long v228;
            long v230;

        if (((int)(NativeSupport.raw(56157, v227))) == 0) {
            v68 = Object.lookup();
            return;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v76 = MethodType.methodType();
            return;
            v68.findStatic();
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, Object.class);
            v84[1] = Long.TYPE;
            v84[2] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v68;
            v98[1] = "g";
            v98[2] = v96;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 56157, v104);
        }
        v10 = new Object[3];
        v10[0] = self.R;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56158, v227))) == 0) {
            v228 = Object.lookup();
            return;
            v108 = new Class[3];
            v111 = env;
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v116 = MethodType.methodType();
            return;
            v230 = v228.findStatic();
            v122 = new Class[3];
            v125 = env;
            NativeSupport.raw(a1, v122, 0, Object.class);
            v122[1] = Long.TYPE;
            v122[2] = Long.TYPE;
            v134 = MethodType.methodType();
            v136 = new Object[3];
            v136[0] = v228;
            v136[1] = "g";
            v136[2] = v134;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 56158, v142);
        }
        v24 = new Object[3];
        v24[0] = self.u;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56159, v227))) == 0) {
            v145 = Object.lookup();
            return;
            v147 = new Class[3];
            v150 = env;
            NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
            v147[1] = String.class;
            v147[2] = MethodType.class;
            v155 = MethodType.methodType();
            v145.findStatic();
            v164 = new Class[3];
            v167 = env;
            NativeSupport.raw(a1, v164, 0, Object.class);
            v164[1] = Long.TYPE;
            v164[2] = Long.TYPE;
            v175 = MethodType.methodType();
            v177 = new Object[3];
            v177[0] = v145;
            v177[1] = "g";
            v177[2] = v175;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v183 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 56159, v183);
        }
        v38 = new Object[3];
        v38[0] = self.G;
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56161, v227))) == 0) {
            v185 = Object.lookup();
            return;
            v187 = new Class[3];
            v187[0] = MethodHandles.Lookup.class;
            v187[1] = String.class;
            v187[2] = MethodType.class;
            v195 = MethodType.methodType();
            v228 = v185.findStatic();
            v205 = new Class[2];
            v205[0] = Integer.TYPE;
            v205[1] = Long.TYPE;
            v212 = MethodType.methodType();
            v214 = new Object[3];
            v214[0] = v185;
            v214[1] = "a";
            v214[2] = v212;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v218 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 56161, v218);
        }
        v49 = new Object[2];
        v53 = Integer.valueOf();
        v49[0] = v53;
        v57 = Long.valueOf();
        v49[1] = v57;
        v61 = InternalUtil.invokeSpread();
        v63 = v61.intValue();
        self.D = v63;
    }

    // native EA: 0x46ef377bde50  ((JJJ)Z)
    // lift confidence: low
    private static boolean lambda$prune$1(long arg0, long arg1, long arg2) {
            long v6;
            long v11;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v30;
            long v33;
            long v39;
            long v40;
            long v41;
            long v42;
            long v43;
            long v47;
            long v50;
            long v52;
            long v59;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v86;
            long v92;
            long v96;
            long v102;
            long v104;
            long v108;
            long v109;
            long v113;
            long v115;
            long v117;
            long v123;
            long v125;
            long v127;
            long v130;
            long v133;
            long v143;
            long v148;
            long v158;
            long v160;
            long v166;
            long v230;
            long v231;
            long v232;
            long v234;

        if (((int)(NativeSupport.raw(56163, v230))) == 0) {
            v50 = Object.lookup();
            return false;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v231 = v50.findStatic();
            return false;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "V";
            v75[2] = v73;
            v230 = InternalUtil.invokeMethodHandle();
            v230 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 56163, v81);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56164, v230))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_79;
            }
            if (lookup == 0) {
                // goto LABEL_79;
            }
            v83 = Object.lookup();
            // goto LABEL_79;
            v17 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v86 = NativeSupport.raw(a1, 3, Class.class, 0);
            v17 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v17 = env;
            if (String.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v86, 1, String.class);
            v17 = env;
            if (MethodType.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v86, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_79;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (cl.class == 0) {
                // goto LABEL_79;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_79;
            }
            v96 = env;
            if (self.findStatic == 0) {
                // goto LABEL_181;
            }
            NativeSupport.raw(a1, aBxes);
            v232 = v83.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v102 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_184;
            }
            v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v17 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v104 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_79;
            }
            v102 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_184;
            }
            v108 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v109 = env;
            NativeSupport.raw(a1, v104, 0, v108);
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v102 = env;
            v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v104[1] = v113;
            if (MethodType.class == 0) {
                // goto LABEL_79;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v17 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            v117 = NativeSupport.raw(a1, 3, Object.class, 0, v104, v92);
            v117[0] = v83;
            v117[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v117[2] = v115;
            if (InternalUtil.class == 0) {
                // goto LABEL_79;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_79;
            }
            v230 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_79;
            }
            v230 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v123 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 56164, v123);
        }
        v17 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v18 = NativeSupport.raw(a1, 2, Object.class, 0, v6);
        if (Integer.class == 0) {
            // goto LABEL_79;
        }
        if (Integer.class == 0) {
            // goto LABEL_79;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_79;
        }
        v22 = Integer.valueOf();
        v18[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_79;
        }
        v26 = Long.valueOf();
        v18[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_79;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_79;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_79;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (self.longValue == 0) {
            // goto LABEL_79;
        }
        v30.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (((int)(NativeSupport.raw(56167, v230))) != 0) {
            // goto LABEL_33;
        }
        // label LABEL_79:
        v84 = NativeSupport.exceptionOccurred();
        // goto LABEL_136;
        v17 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v127 = NativeSupport.raw(a1, 3, Class.class, 0);
        v17 = env;
        // label LABEL_135:
        v84 = NativeSupport.raw(a1);
        // goto LABEL_136;
        NativeSupport.raw(a1, MethodType.methodType, 2, v130);
        if (methodType == 0) {
            // goto LABEL_79;
        }
        v133 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (cl.class == 0) {
            // goto LABEL_79;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_79;
        }
        v96 = env;
        NativeSupport.raw(a1, "c");
        v232 = v125.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (Boolean.class == 0) {
            // goto LABEL_79;
        }
        v102 = env;
        v234 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v17 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v143 = NativeSupport.raw(a1, 5, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        v102 = env;
        v148 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v143[0] = v148;
        v143[1] = Long.TYPE;
        v143[2] = Long.TYPE;
        v143[3] = Long.TYPE;
        v143[4] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_79;
        }
        v158 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        v17 = env;
        v160 = NativeSupport.raw(a1, 3, Object.class, 0, v143, v133);
        v160[0] = v125;
        v160[1] = "V";
        v160[2] = v158;
        v230 = InternalUtil.invokeMethodHandle();
        v230 = InternalUtil.spreadOf();
        v166 = NewGlobalRef(v230);
        v230 = sub_46EF4360ED20(a1, 56167, v166);
        // label LABEL_33:
        v17 = env;
        v33 = NativeSupport.raw(a1, 5, Object.class, 0);
        v39 = Long.valueOf();
        v33[0] = v39;
        v40 = Long.valueOf();
        v33[1] = v40;
        v41 = Long.valueOf();
        v33[2] = v41;
        v42 = Long.valueOf();
        v33[3] = v42;
        v43 = Long.valueOf();
        v33[4] = v43;
        v47 = InternalUtil.invokeSpread();
        v47.booleanValue();
        return false;
        // goto LABEL_79;
        // goto LABEL_135;
        // goto LABEL_79;
        // goto LABEL_135;
        // goto LABEL_184;
        // label LABEL_181:
        v84 = NativeSupport.raw(a1);
        // goto LABEL_136;
    }

    // native EA: 0x46ef377c0520  ((JJJ)Z)
    // lift confidence: low
    private static boolean lambda$prune$0(long arg0, long arg1, long arg2) {
            long v6;
            long v11;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v30;
            long v33;
            long v39;
            long v40;
            long v41;
            long v42;
            long v43;
            long v47;
            long v50;
            long v52;
            long v59;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v86;
            long v92;
            long v96;
            long v102;
            long v104;
            long v108;
            long v109;
            long v113;
            long v115;
            long v117;
            long v123;
            long v125;
            long v127;
            long v130;
            long v133;
            long v143;
            long v148;
            long v158;
            long v160;
            long v166;
            long v230;
            long v231;
            long v232;
            long v234;

        if (((int)(NativeSupport.raw(56171, v230))) == 0) {
            v50 = Object.lookup();
            return false;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v59 = MethodType.methodType();
            v231 = v50.findStatic();
            return false;
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v50;
            v75[1] = "V";
            v75[2] = v73;
            v230 = InternalUtil.invokeMethodHandle();
            v230 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 56171, v81);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56173, v230))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_79;
            }
            if (lookup == 0) {
                // goto LABEL_79;
            }
            v83 = Object.lookup();
            // goto LABEL_79;
            v17 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v86 = NativeSupport.raw(a1, 3, Class.class, 0);
            v17 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v17 = env;
            if (String.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v86, 1, String.class);
            v17 = env;
            if (MethodType.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v86, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_79;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (cl.class == 0) {
                // goto LABEL_79;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_79;
            }
            v96 = env;
            if (self.findStatic == 0) {
                // goto LABEL_181;
            }
            NativeSupport.raw(a1, aBxes);
            v232 = v83.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v102 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_184;
            }
            v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v17 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v104 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_79;
            }
            v102 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_184;
            }
            v108 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v109 = env;
            NativeSupport.raw(a1, v104, 0, v108);
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v102 = env;
            v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v104[1] = v113;
            if (MethodType.class == 0) {
                // goto LABEL_79;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v17 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            v117 = NativeSupport.raw(a1, 3, Object.class, 0, v104, v92);
            v117[0] = v83;
            v117[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v117[2] = v115;
            if (InternalUtil.class == 0) {
                // goto LABEL_79;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_79;
            }
            v230 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_79;
            }
            v230 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v123 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 56173, v123);
        }
        v17 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v18 = NativeSupport.raw(a1, 2, Object.class, 0, v6);
        if (Integer.class == 0) {
            // goto LABEL_79;
        }
        if (Integer.class == 0) {
            // goto LABEL_79;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_79;
        }
        v22 = Integer.valueOf();
        v18[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_79;
        }
        v26 = Long.valueOf();
        v18[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_79;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_79;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_79;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (self.longValue == 0) {
            // goto LABEL_79;
        }
        v30.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (((int)(NativeSupport.raw(56176, v230))) != 0) {
            // goto LABEL_33;
        }
        // label LABEL_79:
        v84 = NativeSupport.exceptionOccurred();
        // goto LABEL_136;
        v17 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v127 = NativeSupport.raw(a1, 3, Class.class, 0);
        v17 = env;
        // label LABEL_135:
        v84 = NativeSupport.raw(a1);
        // goto LABEL_136;
        NativeSupport.raw(a1, MethodType.methodType, 2, v130);
        if (methodType == 0) {
            // goto LABEL_79;
        }
        v133 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (cl.class == 0) {
            // goto LABEL_79;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_79;
        }
        v96 = env;
        NativeSupport.raw(a1, "c");
        v232 = v125.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (Boolean.class == 0) {
            // goto LABEL_79;
        }
        v102 = env;
        v234 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v17 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v143 = NativeSupport.raw(a1, 5, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        v102 = env;
        v148 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v143[0] = v148;
        v143[1] = Long.TYPE;
        v143[2] = Long.TYPE;
        v143[3] = Long.TYPE;
        v143[4] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_79;
        }
        v158 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        v17 = env;
        v160 = NativeSupport.raw(a1, 3, Object.class, 0, v143, v133);
        v160[0] = v125;
        v160[1] = "V";
        v160[2] = v158;
        v230 = InternalUtil.invokeMethodHandle();
        v230 = InternalUtil.spreadOf();
        v166 = NewGlobalRef(v230);
        v230 = sub_46EF4360ED20(a1, 56176, v166);
        // label LABEL_33:
        v17 = env;
        v33 = NativeSupport.raw(a1, 5, Object.class, 0);
        v39 = Long.valueOf();
        v33[0] = v39;
        v40 = Long.valueOf();
        v33[1] = v40;
        v41 = Long.valueOf();
        v33[2] = v41;
        v42 = Long.valueOf();
        v33[3] = v42;
        v43 = Long.valueOf();
        v33[4] = v43;
        v47 = InternalUtil.invokeSpread();
        v47.booleanValue();
        return false;
        // goto LABEL_79;
        // goto LABEL_135;
        // goto LABEL_79;
        // goto LABEL_135;
        // goto LABEL_184;
        // label LABEL_181:
        v84 = NativeSupport.raw(a1);
        // goto LABEL_136;
    }

    public static void H(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef377c2bf0  (()[La/AY;)
    // lift confidence: high
    public static AY[] d() {
            return cl.O;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef377c2c90  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef377c2ca0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2A8D;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (cl.d == 0) {
            // goto LABEL_206;
        }
        v158 = cl.d.get(v9);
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
        if (cl.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= cl.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(cl.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(cl.c, v40, 2);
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
        if (cl.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = cl.e.get(v158);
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
            if (((int)(NativeSupport.raw(56180, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 56180, v119);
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
            if (((int)(NativeSupport.raw(56182, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 56182, v125);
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
                        if (((int)(NativeSupport.raw(56184, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6C0063002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 56184, v155);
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
            if (cl.class == 0) {
                // goto LABEL_185;
            }
            if (cl.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (cl.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, cl.class, cl.e);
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
        if (cl.d == 0) {
            // goto LABEL_206;
        }
        v158 = cl.d.putIfAbsent(v9);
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

    // native EA: 0x46ef377c50e0  ((IJIIJ)I)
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

    // native EA: 0x46ef377c51e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = cl.a(v73);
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

    // native EA: 0x46ef377c5de0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (cl.class == 0) {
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
        if (((int)(NativeSupport.raw(56187, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 56187, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(56188, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 56188, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(56189, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 56189, v86);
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

    // native EA: 0x46ef377c7050  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7C9D;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (cl.g == 0) {
            // goto LABEL_214;
        }
        v166 = cl.g.get(v9);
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
        if (cl.f == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= cl.f.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(cl.f, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(cl.f, v40, 2);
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
        if (cl.h == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = cl.h.get(v166);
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
            if (((int)(NativeSupport.raw(56190, v191))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 56190, v127);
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
            if (((int)(NativeSupport.raw(56191, v190))) != 0) {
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
                v130 = sub_46EF4360ED20(a1, 56191, v133);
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
                        if (((int)(NativeSupport.raw(56192, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x6C0063002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 56192, v163);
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
            if (cl.class == 0) {
                // goto LABEL_193;
            }
            if (cl.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (cl.h == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, cl.class, cl.h);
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
        if (cl.g == 0) {
            // goto LABEL_214;
        }
        v166 = cl.g.putIfAbsent(v9);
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

    // native EA: 0x46ef377c9530  ((IJJIJ)J)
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

    // native EA: 0x46ef377c9600  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = cl.b(v73);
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

    // native EA: 0x46ef377ca200  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (cl.class == 0) {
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
        if (((int)(NativeSupport.raw(56193, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 56193, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(56194, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 56194, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(56195, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 56195, v86);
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

    // native EA: 0x46ef377cb470  ((JJ)I)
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
        if (cl.class == 0) {
            // goto LABEL_138;
        }
        if (cl.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (cl.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= cl.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (cl.j[0] != 0) {
            // goto LABEL_7;
        }
        if (cl.class == 0) {
            // goto LABEL_138;
        }
        if (cl.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (cl.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= cl.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((cl.i[0] != 0) && ((cl.i[0] instanceof String) != 0)) {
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
                    v62 = ((-36) + ((v5 >> 35) & 0x7F)) + ((((-36) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = cl.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (cl.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = cl.i[0].toCharArray();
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
                        if (cl.class == 0) {
                            break;
                        }
                        if (cl.j == 0) {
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
                        if (cl.j == 0) {
                            // goto LABEL_135;
                        }
                        cl.j[(int)v6] = v50;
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

    // native EA: 0x46ef377cc330  (()V)
    // lift confidence: low
    private static void a() {
            long v45;
            long v47;
            long v49;
            long v51;
            long v53;
            long v55;
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v65;
            long v67;
            long v68;
            long v70;
            long v71;
            long v73;
            long v74;
            long v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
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
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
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
            Object[] v319 = new Object[3];
            Object[] v321 = new Object[3];
            Object[] v323 = new Object[4];
            Object[] v325 = new Object[4];
            Object[] v327 = new Object[5];
            Object[] v330 = new Object[6];
            Object[] v332 = new Object[6];
            Object[] v334 = new Object[6];
            Object[] v336 = new Object[6];
            Object[] v338 = new Object[6];
            Object[] v340 = new Object[6];
            Object[] v342 = new Object[8];
            Object[] v345 = new Object[8];
            Object[] v348 = new Object[8];
            Object[] v351 = new Object[8];
            Object[] v354 = new Object[8];
            Object[] v367 = new Object[4];
            Object[] v368 = new Object[4];
            Object[] v369 = new Object[8];
            Object[] v371 = new Object[6];
            Object[] v372 = new Object[6];
            Object[] v373 = new Object[6];
            Object[] v374 = new Object[6];
            Object[] v375 = new Object[11];
            Object[] v377 = new Object[11];
            Object[] v379 = new Object[8];
            Object[] v380 = new Object[14];
            Object[] v382 = new Object[19];

        if (((int)(NativeSupport.raw(56196, v256))) != 0) {
            if (cl.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0x5A005E00550058);
            v256 = v49.intern();
            v51 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(env, 56196, v51);
            if (cl.i != 0) {
                // label LABEL_7:
                cl.i[0] = v256;
                if (((int)(NativeSupport.raw(56197, v255))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x500610029002C);
                    v255 = v53.intern();
                    v55 = NewGlobalRef(v255);
                    v255 = sub_46EF4360ED20(env, 56197, v55);
                }
                cl.i[1] = v255;
                if (((int)(NativeSupport.raw(56198, v254))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x380037007E002E);
                    v254 = v56.intern();
                    v58 = NewGlobalRef(v254);
                    v254 = sub_46EF4360ED20(env, 56198, v58);
                }
                cl.i[2] = v254;
                if (((int)(NativeSupport.raw(56199, v253))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x49003B00540040);
                    v253 = v59.intern();
                    v61 = NewGlobalRef(v253);
                    v253 = sub_46EF4360ED20(env, 56199, v61);
                }
                cl.i[3] = v253;
                cl.i[4] = Long.TYPE;
                if (((int)(NativeSupport.raw(56200, v252))) != 0) {
                    if (cl.j != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v252 = v62.intern();
                    v64 = NewGlobalRef(v252);
                    v252 = sub_46EF4360ED20(env, 56200, v64);
                    if (cl.j != 0) {
                        // label LABEL_26:
                        cl.j[4] = v252;
                        if (((int)(NativeSupport.raw(56201, v251))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x24003C00750044);
                            v251 = v65.intern();
                            v67 = NewGlobalRef(v251);
                            v251 = sub_46EF4360ED20(env, 56201, v67);
                        }
                        cl.i[5] = v251;
                        cl.i[6] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(56202, v250))) != 0) {
                            if (cl.j != 0) {
                                // goto LABEL_39;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v68 = NativeSupport.newString(stack);
                            v250 = v68.intern();
                            v70 = NewGlobalRef(v250);
                            v250 = sub_46EF4360ED20(env, 56202, v70);
                            if (cl.j != 0) {
                                // label LABEL_39:
                                cl.j[6] = v250;
                                if (((int)(NativeSupport.raw(56203, v249))) != 0) {
                                } else {
                                    __rdtsc();
                                    v71 = NativeSupport.newString(&65547);
                                    v249 = v71.intern();
                                    v73 = NewGlobalRef(v249);
                                    v249 = sub_46EF4360ED20(env, 56203, v73);
                                }
                                cl.i[7] = v249;
                                cl.i[8] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(56204, v248))) != 0) {
                                    if (cl.j != 0) {
                                        // label LABEL_52:
                                        cl.j[8] = v248;
                                        if (((int)(NativeSupport.raw(56205, v247))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v77 = NativeSupport.newString(&0x4D006F001E0046);
                                            v247 = v77.intern();
                                            v79 = NewGlobalRef(v247);
                                            v247 = sub_46EF4360ED20(env, 56205, v79);
                                        }
                                        cl.i[9] = v247;
                                        if (((int)(NativeSupport.raw(56206, v246))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x59000B001E0007);
                                            v246 = v80.intern();
                                            v82 = NewGlobalRef(v246);
                                            v246 = sub_46EF4360ED20(env, 56206, v82);
                                        }
                                        cl.i[10] = v246;
                                        cl.i[11] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(56207, v245))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v45 = NativeSupport.newString(stack);
                                            v245 = v45.intern();
                                            v47 = NewGlobalRef(v245);
                                            v245 = sub_46EF4360ED20(env, 56207, v47);
                                        }
                                        if (cl.j != 0) {
                                            cl.j[11] = v245;
                                            if (((int)(NativeSupport.raw(56208, v244))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x7F007F0007000B);
                                                v244 = v83.intern();
                                                v85 = NewGlobalRef(v244);
                                                v244 = sub_46EF4360ED20(env, 56208, v85);
                                            }
                                            cl.i[12] = v244;
                                            if (((int)(NativeSupport.raw(56209, v243))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x3E0025002A0003);
                                                v243 = v87.intern();
                                                v89 = NewGlobalRef(v243);
                                                v243 = sub_46EF4360ED20(env, 56209, v89);
                                            }
                                            cl.i[13] = v243;
                                            if (((int)(NativeSupport.raw(56210, v242))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x7A002E00350077);
                                                v242 = v91.intern();
                                                v93 = NewGlobalRef(v242);
                                                v242 = sub_46EF4360ED20(env, 56210, v93);
                                            }
                                            cl.i[14] = v242;
                                            if (((int)(NativeSupport.raw(56211, v241))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x5B007D00140042);
                                                v241 = v95.intern();
                                                v97 = NewGlobalRef(v241);
                                                v241 = sub_46EF4360ED20(env, 56211, v97);
                                            }
                                            cl.i[15] = v241;
                                            cl.i[16] = Double.TYPE;
                                            if (((int)(NativeSupport.raw(56212, v240))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v106 = NativeSupport.newString(stack);
                                                v240 = v106.intern();
                                                v108 = NewGlobalRef(v240);
                                                v240 = sub_46EF4360ED20(env, 56212, v108);
                                            }
                                            if (cl.j != 0) {
                                                cl.j[16] = v240;
                                                if (((int)(NativeSupport.raw(56213, v239))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v110 = NativeSupport.newString(&0x28002C001E004E);
                                                    v239 = v110.intern();
                                                    v112 = NewGlobalRef(v239);
                                                    v239 = sub_46EF4360ED20(env, 56213, v112);
                                                }
                                                cl.i[17] = v239;
                                                if (((int)(NativeSupport.raw(56214, v238))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v114 = NativeSupport.newString(&0x4C007A00690037);
                                                    v238 = v114.intern();
                                                    v116 = NewGlobalRef(v238);
                                                    v238 = sub_46EF4360ED20(env, 56214, v116);
                                                }
                                                cl.i[18] = v238;
                                                if (((int)(NativeSupport.raw(56215, v237))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v118 = NativeSupport.newString(stack);
                                                    v237 = v118.intern();
                                                    v120 = NewGlobalRef(v237);
                                                    v237 = sub_46EF4360ED20(env, 56215, v120);
                                                }
                                                cl.i[19] = v237;
                                                if (((int)(NativeSupport.raw(56216, v236))) != 0) {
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
                                                    v122 = NativeSupport.newString(stack);
                                                    v236 = v122.intern();
                                                    v124 = NewGlobalRef(v236);
                                                    v236 = sub_46EF4360ED20(env, 56216, v124);
                                                }
                                                cl.i[20] = v236;
                                                if (((int)(NativeSupport.raw(56217, v235))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v126 = NativeSupport.newString(stack);
                                                    v235 = v126.intern();
                                                    v128 = NewGlobalRef(v235);
                                                    v235 = sub_46EF4360ED20(env, 56217, v128);
                                                }
                                                cl.i[21] = v235;
                                                if (((int)(NativeSupport.raw(56218, v234))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(stack);
                                                    v234 = v130.intern();
                                                    v132 = NewGlobalRef(v234);
                                                    v234 = sub_46EF4360ED20(env, 56218, v132);
                                                }
                                                cl.i[22] = v234;
                                                if (((int)(NativeSupport.raw(56219, v233))) != 0) {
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
                                                    v134 = NativeSupport.newString(&0x13003D001B0042);
                                                    v233 = v134.intern();
                                                    v136 = NewGlobalRef(v233);
                                                    v233 = sub_46EF4360ED20(env, 56219, v136);
                                                }
                                                cl.i[23] = v233;
                                                if (((int)(NativeSupport.raw(56220, v232))) != 0) {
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
                                                    v138 = NativeSupport.newString(stack);
                                                    v232 = v138.intern();
                                                    v140 = NewGlobalRef(v232);
                                                    v232 = sub_46EF4360ED20(env, 56220, v140);
                                                }
                                                cl.i[24] = v232;
                                                if (((int)(NativeSupport.raw(56222, v231))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v142 = NativeSupport.newString(stack);
                                                    v231 = v142.intern();
                                                    v144 = NewGlobalRef(v231);
                                                    v231 = sub_46EF4360ED20(env, 56222, v144);
                                                }
                                                cl.i[25] = v231;
                                                if (((int)(NativeSupport.raw(56224, v230))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(stack);
                                                    v230 = v146.intern();
                                                    v148 = NewGlobalRef(v230);
                                                    v230 = sub_46EF4360ED20(env, 56224, v148);
                                                }
                                                cl.i[26] = v230;
                                                if (((int)(NativeSupport.raw(56225, v229))) != 0) {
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
                                                    v150 = NativeSupport.newString(stack);
                                                    v229 = v150.intern();
                                                    v152 = NewGlobalRef(v229);
                                                    v229 = sub_46EF4360ED20(env, 56225, v152);
                                                }
                                                cl.i[27] = v229;
                                                if (((int)(NativeSupport.raw(56226, v228))) != 0) {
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
                                                    v154 = NativeSupport.newString(stack);
                                                    v228 = v154.intern();
                                                    v156 = NewGlobalRef(v228);
                                                    v228 = sub_46EF4360ED20(env, 56226, v156);
                                                }
                                                cl.i[28] = v228;
                                                if (((int)(NativeSupport.raw(56227, v227))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v158 = NativeSupport.newString(stack);
                                                    v227 = v158.intern();
                                                    v160 = NewGlobalRef(v227);
                                                    v227 = sub_46EF4360ED20(env, 56227, v160);
                                                }
                                                cl.i[29] = v227;
                                                if (((int)(NativeSupport.raw(56228, v226))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v162 = NativeSupport.newString(stack);
                                                    v226 = v162.intern();
                                                    v164 = NewGlobalRef(v226);
                                                    v226 = sub_46EF4360ED20(env, 56228, v164);
                                                }
                                                cl.i[30] = v226;
                                                if (((int)(NativeSupport.raw(56229, v225))) != 0) {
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
                                                    v166 = NativeSupport.newString(stack);
                                                    v225 = v166.intern();
                                                    v168 = NewGlobalRef(v225);
                                                    v225 = sub_46EF4360ED20(env, 56229, v168);
                                                }
                                                cl.i[31] = v225;
                                                if (((int)(NativeSupport.raw(56230, v224))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v170 = NativeSupport.newString(stack);
                                                    v224 = v170.intern();
                                                    v172 = NewGlobalRef(v224);
                                                    v224 = sub_46EF4360ED20(env, 56230, v172);
                                                }
                                                cl.i[32] = v224;
                                                if (((int)(NativeSupport.raw(56231, v223))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v174 = NativeSupport.newString(stack);
                                                    v223 = v174.intern();
                                                    v176 = NewGlobalRef(v223);
                                                    v223 = sub_46EF4360ED20(env, 56231, v176);
                                                }
                                                cl.i[33] = v223;
                                                if (((int)(NativeSupport.raw(56232, v222))) != 0) {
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
                                                    v178 = NativeSupport.newString(stack);
                                                    v222 = v178.intern();
                                                    v180 = NewGlobalRef(v222);
                                                    v222 = sub_46EF4360ED20(env, 56232, v180);
                                                }
                                                cl.i[34] = v222;
                                                if (((int)(NativeSupport.raw(56234, v221))) != 0) {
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
                                                    v182 = NativeSupport.newString(stack);
                                                    v221 = v182.intern();
                                                    v184 = NewGlobalRef(v221);
                                                    v221 = sub_46EF4360ED20(env, 56234, v184);
                                                }
                                                cl.i[35] = v221;
                                                if (((int)(NativeSupport.raw(56235, v220))) != 0) {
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
                                                    v186 = NativeSupport.newString(stack);
                                                    v220 = v186.intern();
                                                    v188 = NewGlobalRef(v220);
                                                    v220 = sub_46EF4360ED20(env, 56235, v188);
                                                }
                                                cl.i[36] = v220;
                                                if (((int)(NativeSupport.raw(56238, v219))) != 0) {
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
                                                    v190 = NativeSupport.newString(stack);
                                                    v219 = v190.intern();
                                                    v192 = NewGlobalRef(v219);
                                                    v219 = sub_46EF4360ED20(env, 56238, v192);
                                                }
                                                cl.i[37] = v219;
                                                if (((int)(NativeSupport.raw(56240, v218))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v194 = NativeSupport.newString(stack);
                                                    v218 = v194.intern();
                                                    v196 = NewGlobalRef(v218);
                                                    v218 = sub_46EF4360ED20(env, 56240, v196);
                                                }
                                                cl.i[38] = v218;
                                                if (((int)(NativeSupport.raw(56241, v217))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v198 = NativeSupport.newString(stack);
                                                    v217 = v198.intern();
                                                    v200 = NewGlobalRef(v217);
                                                    v217 = sub_46EF4360ED20(env, 56241, v200);
                                                }
                                                cl.i[39] = v217;
                                                if (((int)(NativeSupport.raw(56242, v216))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v202 = NativeSupport.newString(stack);
                                                    v216 = v202.intern();
                                                    v204 = NewGlobalRef(v216);
                                                    v216 = sub_46EF4360ED20(env, 56242, v204);
                                                }
                                                cl.i[40] = v216;
                                                if (((int)(NativeSupport.raw(56243, v215))) != 0) {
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
                                                    v206 = NativeSupport.newString(stack);
                                                    v215 = v206.intern();
                                                    v208 = NewGlobalRef(v215);
                                                    v215 = sub_46EF4360ED20(env, 56243, v208);
                                                }
                                                cl.i[41] = v215;
                                                if (((int)(NativeSupport.raw(56244, v214))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v210 = NativeSupport.newString(stack);
                                                    v214 = v210.intern();
                                                    v212 = NewGlobalRef(v214);
                                                    v214 = sub_46EF4360ED20(env, 56244, v212);
                                                }
                                                cl.i[42] = v214;
                                                return;
                                            }
        }
                                        // label LABEL_172:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v74 = NativeSupport.newString(stack);
                                    v248 = v74.intern();
                                    v76 = NewGlobalRef(v248);
                                    v248 = sub_46EF4360ED20(env, 56204, v76);
                                    if (cl.j != 0) {
                                        // goto LABEL_52;
                                    }
                                }
                                // goto LABEL_172;
                            }
                        }
                        // goto LABEL_172;
                    }
                }
                // goto LABEL_172;
            }
        }
        // goto LABEL_172;
    }

    // native EA: 0x46ef377d1060  ((JJ)Ljava/lang/Class;)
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

        v53 = cl.a(arg0);
        v54 = v53;
        if (cl.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= cl.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((cl.i[0] == 0) || (v15 = cl.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((cl.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (cl.class == 0) {
            // goto LABEL_41;
        }
        if (cl.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (cl.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, cl.class, cl.j);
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
        if (cl.class == 0) {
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
        if (cl.class == 0) {
            // goto LABEL_41;
        }
        if (cl.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, cl.class, cl.i);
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

    // native EA: 0x46ef377d1840  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef377d1cc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (cl.class == 0) {
            // goto LABEL_4;
        }
        if (cl.a == 0) {
            // goto LABEL_4;
        }
        v30 = cl.a(arg0);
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
                if (cl.class == 0) {
                    // goto LABEL_4;
                }
                if (cl.b == 0) {
                    // goto LABEL_4;
                }
                v30 = cl.b(v30);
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

    // native EA: 0x46ef377d20a0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (cl.class == 0) {
            // goto LABEL_4;
        }
        if (cl.a == 0) {
            // goto LABEL_4;
        }
        v150 = cl.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cl.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (cl.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= cl.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (cl.i[0] != 0) {
            v16 = cl.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (cl.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (cl.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < cl.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (cl.j[0] != 0) {
                        v150 = cl.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (cl.j[0] != 0) {
                            v150 = cl.j[0].substring(v151);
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
                            if (cl.class == 0) {
                                // goto LABEL_4;
                            }
                            if (cl.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = cl.b(v150);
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
                            if (cl.j[0] != 0) {
                                v150 = cl.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (cl.j[0] != 0) {
                                    v150 = cl.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (cl.j[0] != 0) {
                                        v150 = cl.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = cl.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (cl.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = cl.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (cl.i == 0) {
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
                                                if (cl.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                cl.i[(int)v151] = v124;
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
                                                        if (cl.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (cl.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = cl.b(v150);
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
                                            if (cl.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = cl.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(56221, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 56221, v94);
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
                                                if (((int)(NativeSupport.raw(56223, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 56223, v148);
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
                                            if (cl.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = cl.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = cl.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (cl.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (cl.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = cl.b(&0x4FBCE0999DEFA);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = cl.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (cl.class == 0) {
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
        v108 = cl.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (cl.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = cl.i[0].getKey();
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

    // native EA: 0x46ef377d4080  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef377d4800  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (cl.class == 0) {
            // goto LABEL_4;
        }
        if (cl.a == 0) {
            // goto LABEL_4;
        }
        v37 = cl.a(arg0);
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
                if (cl.class == 0) {
                    // goto LABEL_4;
                }
                if (cl.b == 0) {
                    // goto LABEL_4;
                }
                v37 = cl.b(v37);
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

    // native EA: 0x46ef377d4c60  ((JJ)Ljava/lang/reflect/Method;)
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

        if (cl.class == 0) {
            // goto LABEL_4;
        }
        if (cl.a == 0) {
            // goto LABEL_4;
        }
        v315 = cl.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cl.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (cl.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= cl.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((cl.i[0] == 0) || (v16 = cl.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = cl.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (cl.i[0] != 0) {
                v315 = cl.i[0].getKey();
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
        if (cl.class == 0) {
            // goto LABEL_4;
        }
        if (cl.b == 0) {
            // goto LABEL_4;
        }
        v315 = cl.b(v315);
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
                if (cl.class == 0) {
                    // goto LABEL_4;
                }
                if (cl.b == 0) {
                    // goto LABEL_4;
                }
                v315 = cl.b(v315);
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
        if (cl.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (cl.a == 0) {
                // goto LABEL_4;
            }
            v315 = cl.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (((int)(NativeSupport.raw(56233, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 56233, v105);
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
                v315 = cl.b(&0x4FBCE0999DEFA);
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
                            if (cl.class == 0) {
                                // goto LABEL_4;
                            }
                            if (cl.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = cl.b(v315);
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
                        if (cl.i == 0) {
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
                        if (cl.i == 0) {
                            // goto LABEL_289;
                        }
                        cl.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(56236, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 56236, v172);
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
                        if (((int)(NativeSupport.raw(56237, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 56237, v197);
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
                        if (cl.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = cl.i[0].getName();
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
                        if (cl.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = cl.i[0].getName();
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
                                if (((int)(NativeSupport.raw(56239, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 56239, v223);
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
                        if (cl.class == 0) {
                            // goto LABEL_4;
                        }
                        if (cl.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = cl.b(&0x4FBCE0999DEFA);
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
            if (cl.class == 0) {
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

    // native EA: 0x46ef377d8180  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 216)) > 0x22) || (, !(_bittest64(&0x410000001, (int)(v139 + 40))))) {
            if (((int)v139) != 120) {
                if (cl.class == 0) {
                    // goto LABEL_19;
                }
                if (cl.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (cl.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, cl.class, cl.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (cl.i == 0) {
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
                v139 = NativeSupport.raw(a1, cl.class, cl.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (cl.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, cl.class, cl.a, arg4);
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
                                    if (v139 == 86) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 103) {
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
        if (cl.class == 0) {
            // goto LABEL_19;
        }
        if (cl.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, cl.class, cl.c, arg4);
        v20 = env;
        if (cl.i == 0) {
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
        v139 = NativeSupport.raw(a1, cl.class, cl.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (cl.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, cl.class, cl.a, arg4);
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
                            case 120:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 216:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 250:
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
        if (((int)(NativeSupport.raw(56248, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 56248, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(56249, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 56249, v111);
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
        if (((int)(NativeSupport.raw(56250, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 56250, v114);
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

    // native EA: 0x46ef377d9f90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = cl.a(arg0);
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

    // native EA: 0x46ef377da610  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (cl.class == 0) {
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
        if (cl.class == 0) {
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
        if (((int)(NativeSupport.raw(56245, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 56245, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(56246, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 56246, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(56247, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 56247, v79);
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
            super.<init>(v86, cl.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef377db7c0  (()V)
    // lift confidence: low
    private static void _a7d1159a0c66438719cb631c058e9edb() {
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
            long v77;
            long v80;
            long v89;
            long v91;
            long v97;
            long v98;
            long v100;
            long v101;
            long v103;
            int v105;
            long v108;
            int v109;
            long v116;
            long v121;
            long v122;
            long v124;
            long v131;
            long v132;
            long v134;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            int v155;
            int v166;
            int v168;
            int v170;
            long v172;
            int v173;
            long v175;
            int v176;
            long v178;
            int v179;
            long v181;
            int v182;
            int v184;
            int v188;
            long v189;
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
            long v211;
            int v216;
            long v217;
            long v219;
            long v222;
            long v223;
            long v225;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            int v246;
            long v252;
            long v259;
            long v264;
            long v265;
            long v267;
            long v272;
            long v273;
            long v275;
            long v279;
            long v282;
            int v283;
            int v293;
            int v294;
            long v306;
            long v311;
            long v313;
            long v314;
            long v316;
            int v325;
            long v329;
            long v330;
            long v332;
            long v336;
            long v338;
            long v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v350;
            long v352;
            int v365;
            int v367;
            long v369;
            int v370;
            long v372;
            int v373;
            long v375;
            int v376;
            long v378;
            int v379;
            int v381;
            int v385;
            long v386;
            int v387;
            long v388;
            int v389;
            long v390;
            int v391;
            long v392;
            int v393;
            long v394;
            int v395;
            long v396;
            int v397;
            long v398;
            int v399;
            long v400;
            int v401;
            long v414;
            int v424;
            long v425;
            long v427;
            int v428;
            long v430;
            long v431;
            long v433;
            long v436;
            long v438;
            long v440;
            long v442;
            long v444;
            long v446;
            long v448;
            long v450;
            int v457;
            long v468;
            long v474;
            long v476;
            long v483;
            long v491;
            long v501;
            long v503;
            long v509;
            long v511;
            long v515;
            long v519;
            long v523;
            long v529;
            long v531;
            long v538;
            long v546;
            long v556;
            long v558;
            long v564;
            long v566;
            long v570;
            long v574;
            long v578;
            long v584;
            long v586;
            long v593;
            long v601;
            long v611;
            long v613;
            long v619;
            long v621;
            long v625;
            long v629;
            long v633;
            long v645;
            long v646;
            long v647;
            long v648;
            long v651;
            long v652;
            long v653;
            long v654;
            long v655;
            long v656;
            long v657;
            long v658;
            long v660;
            long v661;
            long v682;
            long v684;
            long v685;
            long v686;
            long v687;
            long v688;
            long v689;
            long v690;
            long v691;
            long v692;
            long v693;
            long v694;
            long v695;
            int v761;
            int v774;
            Object[] v775 = new Object[2];
            Object[] v777 = new Object[2];
            Object[] v779 = new Object[2];
            Object[] v781 = new Object[2];
            Object[] v783 = new Object[4];
            Object[] v785 = new Object[4];
            Object[] v787 = new Object[4];
            Object[] v788 = new Object[4];
            Object[] v789 = new Object[10];
            Object[] v790 = new Object[21];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v645 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v645 == 0) {
            // goto LABEL_613;
        }
        v645 = v645.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ug == 0) {
            // goto LABEL_4;
        }
        v645 = odd.ug(v645);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cl.class == 0) {
            // goto LABEL_4;
        }
        if (cl.b == 0) {
            // goto LABEL_4;
        }
        cl.b = v645;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = cl.b ^ 0x4FE331F73E91;
        v645 = (int)(((cl.b ^ 0x4FE331F73E91) >> 32) >>> 32);
        v645 = 43;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v645 = new Object[(int)v645];
        if (v645 == 0) {
            // goto LABEL_4;
        }
        if (cl.i == 0) {
            // goto LABEL_4;
        }
        cl.i = v645;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v645 = 43;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v645 = new String[(int)v645];
        if (v645 == 0) {
            // goto LABEL_4;
        }
        if (cl.j == 0) {
            // goto LABEL_4;
        }
        cl.j = v645;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cl.a == 0) {
            // goto LABEL_4;
        }
        cl.a();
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
        v647.m256i_i64[0] = v25;
        v647.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v647.m256i_i64[0] == 0) {
            // goto LABEL_613;
        }
        super.<init>(v647.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cl.class == 0) {
            // goto LABEL_4;
        }
        if (cl.e == 0) {
            // goto LABEL_4;
        }
        cl.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v647.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(56251, v654))) == 0) {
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
            v77 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v80 = env;
            NativeSupport.raw(a1, v77, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v77[1] = Long.TYPE;
            v77[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v89 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v91 = new Object[3];
            v91[0] = v59;
            v91[1] = "V";
            v91[2] = v89;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v654 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v654 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v654);
            v654 = sub_46EF4360ED20(a1, 56251, v97);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56252, v695))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v98 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v695 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v695);
            v41 = sub_46EF4360ED20(a1, 56252, v100);
        }
        v645 = Cipher.getInstance(v41);
        v646 = (int)(((int)(v645 >>> 32)) >>> 32);
        v646 = 2;
        if (((int)(NativeSupport.raw(56253, v694))) != 0) {
        } else {
            __rdtsc();
            v101 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v694 = v101.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v103 = NewGlobalRef(v694);
            v46 = sub_46EF4360ED20(a1, 56253, v103);
        }
        v647.m256i_i64[0] = v46;
        v647.m256i_i64[0] = SecretKeyFactory.getInstance(v647);
        v647.m256i_i32[2] = 8;
        v50 = new byte[8];
        v647.m256i_i64[1] = v50;
        if (v50 != 0) {
            v647.m256i_i64[2] = v50;
            v647.m256i_i32[6] = 0;
            v658 = HIBYTE(cl.b);
            v657 = SHIBYTE(cl.b);
            v648 = (int)(SHIBYTE(cl.b));
            if ((v647.m256i_i32[6] >= v50.length) || (v647.m256i_i32[6] < 0)) {
                // label LABEL_463:
                // goto LABEL_614;
            }
            NativeSupport.setByteArrayRegion(v50, v647.m256i_u32[6], 1, v648);
            while (1) {
                v647.m256i_i64[2] = v647.m256i_i64[1];
                v647.m256i_i32[6] = 1;
                v108 = ((long)(v14 << 8)) >> 56;
                v648 = (int)(((int)(v108 >>> 32)) >>> 32);
                v648 = (byte)v108;
                if (v647.m256i_i64[1] == 0) {
                    break;
                }
                v109 = v647.m256i_i64[1].length;
                if ((v647.m256i_i32[6] >= v109) || (v647.m256i_i32[6] < 0)) {
                    // goto LABEL_463;
                }
                NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v648);
                if (0 >= 0xFF) {
                    v774 = *v647.m256i_i8;
                    *v647.m256i_i8 = v774;
                } else {
                    v105 = 0 + 1;
                }
                v647.m256i_i32[4] = ++v55;
                v647.m256i_i32[6] = 8;
                v54 = 8 + 8;
                if (8 == 56) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v647.m256i_i64[2] = new DESKeySpec();
                    if (v647.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v647.m256i_u64[2]) = *(v647.m256i_u64[1]);
                    v647.m256i_i64[1] = v647.m256i_i64[3];
                    v647.m256i_i64[2] = v647.m256i_i64[3];
                    v647.m256i_i64[3] = v647.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v647.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v647.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v647.m256i_i64[0] == 0) {
                        break;
                    }
                    v647.m256i_i64[0] = v647.m256i_i64[0].generateSecret(v647.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v116 = new IvParameterSpec();
                    v647.m256i_i64[1] = v116;
                    if (v116 == 0) {
                        // goto LABEL_4;
                    }
                    v647.m256i_i64[2] = v116;
                    v647.m256i_i32[6] = 8;
                    v647.m256i_i64[3] = new byte[8];
                    if (v647.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v647.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v647.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v645 == 0) {
                        break;
                    }
                    v645.init(v646);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v645 = 8;
                    v645 = new long[8];
                    if (v645 == 0) {
                        // goto LABEL_4;
                    }
                    v645 = 0;
                    if (((int)(NativeSupport.raw(56254, v693))) != 0) {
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
                        v122 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v693 = v122.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v124 = NewGlobalRef(v693);
                        v121 = sub_46EF4360ED20(a1, 56254, v124);
                    }
                    v645 = sub_46EF4360F510(a1, v121);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v646 = 0;
                    v647.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_133:
                    v652 = v645;
                    v655 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v121 == 0) {
                        break;
                    }
                    v645 = v121.substring(v646);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(56255, v692))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v132 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v692 = v132.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v134 = NewGlobalRef(v692);
                        v131 = sub_46EF4360ED20(a1, 56255, v134);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v645 != 0) {
                        v645 = v645.getBytes(v131);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v646 = 0;
                        v647.m256i_i64[0] = v645;
                        v647.m256i_i32[2] = 0;
                        if (v645 != 0) {
                            if ((v647.m256i_i32[2] < v645.length) && (v647.m256i_i32[2] >= 0)) {
                                v138 = GetPrimitiveArrayCritical(v645, 0);
                                v647.m256i_i32[0] = *(v138 + v647.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v645, v138, 2);
                                v647.m256i_i64[0] = ((long)v647.m256i_u32[0]) << 56;
                                v647.m256i_i64[1] = v645;
                                v647.m256i_i32[4] = 1;
                                if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                    v140 = GetPrimitiveArrayCritical(v645, 0);
                                    v647.m256i_i32[2] = *(v140 + v647.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v645, v140, 2);
                                    v647.m256i_i64[2] = 2;
                                    v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 48;
                                    v647.m256i_i64[1] = v645;
                                    if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                        v142 = GetPrimitiveArrayCritical(v645, 0);
                                        v647.m256i_i32[2] = *(v142 + v647.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v645, v142, 2);
                                        v647.m256i_i64[2] = 3;
                                        v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 40;
                                        v647.m256i_i64[1] = v645;
                                        if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                            v144 = GetPrimitiveArrayCritical(v645, 0);
                                            v647.m256i_i32[2] = *(v144 + v647.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v645, v144, 2);
                                            v647.m256i_i64[2] = 4;
                                            v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 32;
                                            v647.m256i_i64[1] = v645;
                                            if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                                v146 = GetPrimitiveArrayCritical(v645, 0);
                                                v647.m256i_i32[2] = *(v146 + v647.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v645, v146, 2);
                                                v647.m256i_i64[2] = 5;
                                                v647.m256i_i64[0] = (int)(v647.m256i_i32[2] << 24);
                                                v647.m256i_i64[1] = v645;
                                                if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                                    v148 = GetPrimitiveArrayCritical(v645, 0);
                                                    v647.m256i_i32[2] = *(v148 + v647.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v645, v148, 2);
                                                    v647.m256i_i64[2] = 6;
                                                    v647.m256i_i64[0] = v647.m256i_u8[8] << 16;
                                                    v647.m256i_i64[1] = v645;
                                                    if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                                        v150 = GetPrimitiveArrayCritical(v645, 0);
                                                        v647.m256i_i32[2] = *(v150 + v647.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v645, v150, 2);
                                                        v647.m256i_i64[2] = 7;
                                                        v647.m256i_i64[0] = (int)(v647.m256i_i16[4] << 8);
                                                        v647.m256i_i64[1] = v645;
                                                        if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                                            v152 = GetPrimitiveArrayCritical(v645, 0);
                                                            v647.m256i_i32[2] = *(v152 + v647.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v645, v152, 2);
                                                            v647.m256i_i64[0] = v647.m256i_u8[8];
                                                            v647.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v647.m256i_u64[1]) = *v647.m256i_i8;
                                                            v647.m256i_i64[0] = v647.m256i_i64[2];
                                                            v647.m256i_i32[2] = 8;
                                                            v154 = new byte[8];
                                                            v647.m256i_i64[1] = v154;
                                                            if (v154 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v155 = 0 + 1;
                                                            while (1) {
                                                                v655 = v652;
                                                                v656 = v105;
                                                                v660 = v155;
                                                                v647.m256i_i64[2] = v154;
                                                                v647.m256i_i32[6] = 0;
                                                                v648 = (int)(SHIBYTE(v647.m256i_i64[1]));
                                                                v166 = jni_558(a1);
                                                                if (v647.m256i_i32[6] >= v166) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v154, v647.m256i_u32[6], 1, v648);
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v647.m256i_i32[6] = 1;
                                                                v648 = (int)(SBYTE6(v647.m256i_i64[1]));
                                                                v168 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v168) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v648);
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v647.m256i_i32[6] = 2;
                                                                v648 = (int)(SBYTE5(v647.m256i_i64[1]));
                                                                v170 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v170) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v648);
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v647.m256i_i32[6] = 3;
                                                                v172 = (int)(v647.m256i_i64[1] >>> 32);
                                                                v172 = SBYTE4(v647.m256i_i64[1]);
                                                                v173 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v173) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v172);
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v647.m256i_i32[6] = 4;
                                                                v175 = v647.m256i_i64[1] >> 24;
                                                                v175 = SBYTE3(v647.m256i_i64[1]);
                                                                v176 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v176) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v175);
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v647.m256i_i32[6] = 5;
                                                                v178 = v647.m256i_i64[1] >> 16;
                                                                v178 = SBYTE2(v647.m256i_i64[1]);
                                                                v179 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v179) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v178);
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v647.m256i_i32[6] = 6;
                                                                v181 = v647.m256i_i64[1] >> 8;
                                                                v181 = SBYTE1(v647.m256i_i64[1]);
                                                                v182 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v182) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v181);
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v647.m256i_i32[6] = 7;
                                                                v648 = (int)(((int)(v647.m256i_i64[1] >>> 32)) >>> 32);
                                                                v648 = (byte)v647.m256i_i64[1];
                                                                v184 = v647.m256i_i64[1].length;
                                                                if ((v647.m256i_i32[6] >= v184) || (v647.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v648);
                                                                v647.m256i_i64[1] = v645;
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v647.m256i_i64[1] == 0) {
                                                                    // goto LABEL_613;
                                                                }
                                                                v647.m256i_i64[1] = v647.m256i_i64[1].doFinal(v647.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v647.m256i_i32[4] = 0;
                                                                if (v647.m256i_i64[1] == 0) {
                                                                    // goto LABEL_613;
                                                                }
                                                                v188 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[4] >= v188) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                v647.m256i_i32[2] = *(v189 + v647.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v189, 2);
                                                                v647.m256i_i64[1] = ((long)v647.m256i_u32[2]) << 56;
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v647.m256i_i32[6] = 1;
                                                                v190 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v190) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                v647.m256i_i32[4] = *(v191 + v647.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v191, 2);
                                                                v647.m256i_i64[3] = 2;
                                                                v647.m256i_i64[1] = ((long)v647.m256i_u8[16]) << 48;
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v192 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v192) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                v647.m256i_i32[4] = *(v193 + v647.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v193, 2);
                                                                v647.m256i_i64[3] = 3;
                                                                v647.m256i_i64[1] = ((long)v647.m256i_u8[16]) << 40;
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v194 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v194) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                v647.m256i_i32[4] = *(v195 + v647.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v195, 2);
                                                                v647.m256i_i64[3] = 4;
                                                                v647.m256i_i64[1] = ((long)v647.m256i_u8[16]) << 32;
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v196 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v196) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v197 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                v647.m256i_i32[4] = *(v197 + v647.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v197, 2);
                                                                v647.m256i_i64[3] = 5;
                                                                v647.m256i_i64[1] = (int)(v647.m256i_i32[4] << 24);
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v198 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v198) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v199 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                v647.m256i_i32[4] = *(v199 + v647.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v199, 2);
                                                                v647.m256i_i64[3] = 6;
                                                                v647.m256i_i64[1] = v647.m256i_u8[16] << 16;
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v200 = v647.m256i_i64[1].length;
                                                                if (v647.m256i_i32[6] >= v200) {
                                                                    break;
                                                                }
                                                                if (v647.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v201 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                v647.m256i_i32[4] = *(v201 + v647.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v201, 2);
                                                                v647.m256i_i64[3] = 7;
                                                                v647.m256i_i64[1] = (int)(v647.m256i_i16[8] << 8);
                                                                v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                v202 = v647.m256i_i64[1].length;
                                                                if ((v647.m256i_i32[6] >= v202) || (v647.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v203 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                v647.m256i_i32[4] = *(v203 + v647.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v203, 2);
                                                                v647.m256i_i64[3] = 255;
                                                                v647.m256i_i64[1] = v647.m256i_u8[16];
                                                                *(v647.m256i_u64[1]) = *v647.m256i_i8;
                                                                v647.m256i_i64[0] = v647.m256i_i64[2];
                                                                if (((int)v656) >= 0xFF) {
                                                                } else {
                                                                    v204 = v656 + 1;
                                                                }
                                                                v653 = v204;
                                                                if (v647.m256i_i32[2] != 0) {
                                                                    if (v645 == 0) {
                                                                        // goto LABEL_613;
                                                                    }
                                                                    if ((((int)v646) >= v645.length) || (((int)v646) < 0)) {
                                                                        // goto LABEL_463;
                                                                    }
                                                                    SetLongArrayRegion(v645, (int)v646, 1, v647.m256i_i64[0]);
                                                                    v645 = v655;
                                                                    v646 = v655;
                                                                    if (v655 < ((int)v655)) {
                                                                        if (((int)v653) == 255) {
                                                                        } else {
                                                                            v105 = v653 + 1;
                                                                        }
                                                                        v646 = v655;
                                                                        v246 = v655 + 8;
                                                                        v647.m256i_i32[0] = v246;
                                                                        // goto LABEL_133;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(56256, v691))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v217 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v691 = v217.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v219 = NewGlobalRef(v691);
                                                                        v211 = sub_46EF4360ED20(a1, 56256, v219);
                                                                    }
                                                                    v645 = sub_46EF4360F510(a1, v211);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v645 == 0) {
                                                                        // goto LABEL_613;
                                                                    }
                                                                    if ((((int)v211) >= v645.length) || (((int)v211) < 0)) {
                                                                        // goto LABEL_463;
                                                                    }
                                                                    SetLongArrayRegion(v645, (int)v211, 1, v647.m256i_i64[0]);
                                                                    v645 = 0;
                                                                    v646 = v655;
                                                                    if (0 >= ((int)v655)) {
                                                                        if (cl.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (cl.c == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        cl.c = v645;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (ConcurrentHashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v252 = new ConcurrentHashMap();
                                                                        if (v252 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v252 == 0) {
                                                                            // goto LABEL_613;
                                                                        }
                                                                        super.<init>();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (cl.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (cl.d == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        cl.d = v252;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (HashMap.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v259 = new HashMap();
                                                                        if (v259 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v647.m256i_i32[0] = 13;
                                                                        if (self. >= init>) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v259 == 0) {
                                                                            // goto LABEL_613;
                                                                        }
                                                                        super.<init>(v647);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (cl.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (cl.h == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        cl.h = v259;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(56258, v689))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v265 = NativeSupport.newString(stack);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v689 = v265.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v267 = NewGlobalRef(v689);
                                                                            v264 = sub_46EF4360ED20(a1, 56258, v267);
                                                                        }
                                                                        if (Cipher.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (Cipher.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v645 = Cipher.getInstance(v264);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v646 = (int)(((int)(v645 >>> 32)) >>> 32);
                                                                        v646 = 2;
                                                                        if (((int)(NativeSupport.raw(56259, v688))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            v273 = NativeSupport.newString(&4522052);
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v688 = v273.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v275 = NewGlobalRef(v688);
                                                                            v272 = sub_46EF4360ED20(a1, 56259, v275);
                                                                        }
                                                                        v647.m256i_i64[0] = v272;
                                                                        if (SecretKeyFactory.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (SecretKeyFactory.getInstance == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v647.m256i_i64[0] = SecretKeyFactory.getInstance(v647);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v647.m256i_i32[2] = 8;
                                                                        v279 = new byte[8];
                                                                        v647.m256i_i64[1] = v279;
                                                                        if (v279 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v647.m256i_i64[2] = v279;
                                                                        v647.m256i_i32[6] = 0;
                                                                        v648 = __PAIR64__((int)(v658 >>> 32), v657);
                                                                        if ((v647.m256i_i32[6] >= v279.length) || (v647.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_463;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v279, v647.m256i_u32[6], 1, v648);
                                                                        while (1) {
                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                            v655 = 1;
                                                                            v647.m256i_i32[6] = 1;
                                                                            v648 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                            if (v647.m256i_i64[1] == 0) {
                                                                                // goto LABEL_613;
                                                                            }
                                                                            v293 = v647.m256i_i64[1].length;
                                                                            if ((v647.m256i_i32[6] >= v293) || (v647.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_463;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v648);
                                                                            if (v653 >= 0xFF) {
                                                                                v761 = *v647.m256i_i8;
                                                                                *v647.m256i_i8 = v761;
                                                                            } else {
                                                                                v294 = v653 + 1;
                                                                            }
                                                                            v283 = v655 + 1;
                                                                            v647.m256i_i32[4] = v655 + 1;
                                                                            v647.m256i_i32[6] = 8;
                                                                            v282 = 8 + 8;
                                                                            v658 = v294;
                                                                            if (v282 == 64) {
                                                                                if (DESKeySpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v647.m256i_i64[2] = new DESKeySpec();
                                                                                if (v647.m256i_i64[2] == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                *(v647.m256i_u64[2]) = *(v647.m256i_u64[1]);
                                                                                v647.m256i_i64[1] = v647.m256i_i64[3];
                                                                                v647.m256i_i64[2] = v647.m256i_i64[3];
                                                                                v647.m256i_i64[3] = v647.m256i_i64[2];
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v647.m256i_i64[2] == 0) {
                                                                                    // goto LABEL_613;
                                                                                }
                                                                                super.<init>(v647.m256i_u64[3]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (SecretKeyFactory.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.generateSecret == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v647.m256i_i64[0] == 0) {
                                                                                    // goto LABEL_613;
                                                                                }
                                                                                v647.m256i_i64[0] = v647.m256i_i64[0].generateSecret(v647.m256i_u64[1]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v306 = new IvParameterSpec();
                                                                                v647.m256i_i64[1] = v306;
                                                                                if (v306 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v647.m256i_i64[2] = v306;
                                                                                v647.m256i_i32[6] = 8;
                                                                                v647.m256i_i64[3] = new byte[8];
                                                                                if (v647.m256i_i64[3] == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (IvParameterSpec.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self. >= init>) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v647.m256i_i64[2] == 0) {
                                                                                    // goto LABEL_613;
                                                                                }
                                                                                super.<init>(v647.m256i_u64[3]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.init == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v645 == 0) {
                                                                                    // goto LABEL_613;
                                                                                }
                                                                                v645.init(v646);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v645 = 7;
                                                                                v311 = new long[7];
                                                                                if (v311 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v645 = 0;
                                                                                if (((int)(NativeSupport.raw(56260, v687))) != 0) {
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
                                                                                    v314 = NativeSupport.newString(stack);
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v687 = v314.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v316 = NewGlobalRef(v687);
                                                                                    v313 = sub_46EF4360ED20(a1, 56260, v316);
                                                                                }
                                                                                v645 = sub_46EF4360F510(a1, v313);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v646 = 0;
                                                                                v647.m256i_i32[0] = 8;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // label LABEL_337:
                                                                                v651 = v645;
                                                                                v658 = 8;
                                                                                if (self.substring == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v313 == 0) {
                                                                                    // goto LABEL_613;
                                                                                }
                                                                                v645 = v313.substring(v646);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (((int)(NativeSupport.raw(56261, v686))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v330 = NativeSupport.newString(stack);
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v686 = v330.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v332 = NewGlobalRef(v686);
                                                                                    v329 = sub_46EF4360ED20(a1, 56261, v332);
                                                                                }
                                                                                if (self.getBytes == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v645 != 0) {
                                                                                    v645 = v645.getBytes(v329);
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v646 = 0;
                                                                                    v647.m256i_i64[0] = v645;
                                                                                    v647.m256i_i32[2] = 0;
                                                                                    if (v645 != 0) {
                                                                                        if ((v647.m256i_i32[2] < v645.length) && (v647.m256i_i32[2] >= 0)) {
                                                                                            v336 = GetPrimitiveArrayCritical(v645, 0);
                                                                                            v647.m256i_i32[0] = *(v336 + v647.m256i_i32[2]);
                                                                                            ReleasePrimitiveArrayCritical(v645, v336, 2);
                                                                                            v647.m256i_i64[0] = ((long)v647.m256i_u32[0]) << 56;
                                                                                            v647.m256i_i64[1] = v645;
                                                                                            v647.m256i_i32[4] = 1;
                                                                                            if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                                                                                v338 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                v647.m256i_i32[2] = *(v338 + v647.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v645, v338, 2);
                                                                                                v647.m256i_i64[2] = 2;
                                                                                                v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 48;
                                                                                                v647.m256i_i64[1] = v645;
                                                                                                if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                                                                                    v340 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                    v647.m256i_i32[2] = *(v340 + v647.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v645, v340, 2);
                                                                                                    v647.m256i_i64[2] = 3;
                                                                                                    v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 40;
                                                                                                    v647.m256i_i64[1] = v645;
                                                                                                    if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                                                                                        v342 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                        v647.m256i_i32[2] = *(v342 + v647.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v645, v342, 2);
                                                                                                        v647.m256i_i64[2] = 4;
                                                                                                        v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 32;
                                                                                                        v647.m256i_i64[1] = v645;
                                                                                                        if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                                                                                            v344 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                            v647.m256i_i32[2] = *(v344 + v647.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v645, v344, 2);
                                                                                                            v647.m256i_i64[2] = 5;
                                                                                                            v647.m256i_i64[0] = (int)(v647.m256i_i32[2] << 24);
                                                                                                            v647.m256i_i64[1] = v645;
                                                                                                            if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                                                                                                v346 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                                v647.m256i_i32[2] = *(v346 + v647.m256i_i32[4]);
                                                                                                                ReleasePrimitiveArrayCritical(v645, v346, 2);
                                                                                                                v647.m256i_i64[2] = 6;
                                                                                                                v647.m256i_i64[0] = v647.m256i_u8[8] << 16;
                                                                                                                v647.m256i_i64[1] = v645;
                                                                                                                if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                                                                                                    v348 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                                    v647.m256i_i32[2] = *(v348 + v647.m256i_i32[4]);
                                                                                                                    ReleasePrimitiveArrayCritical(v645, v348, 2);
                                                                                                                    v647.m256i_i64[2] = 7;
                                                                                                                    v647.m256i_i64[0] = (int)(v647.m256i_i16[4] << 8);
                                                                                                                    v647.m256i_i64[1] = v645;
                                                                                                                    if ((v647.m256i_i32[4] < v645.length) && (v647.m256i_i32[4] >= 0)) {
                                                                                                                        v350 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                                        v647.m256i_i32[2] = *(v350 + v647.m256i_i32[4]);
                                                                                                                        ReleasePrimitiveArrayCritical(v645, v350, 2);
                                                                                                                        v647.m256i_i64[0] = v647.m256i_u8[8];
                                                                                                                        v647.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                                        *(v647.m256i_u64[1]) = *v647.m256i_i8;
                                                                                                                        v647.m256i_i64[0] = v647.m256i_i64[2];
                                                                                                                        v647.m256i_i32[2] = 8;
                                                                                                                        v352 = new byte[8];
                                                                                                                        v647.m256i_i64[1] = v352;
                                                                                                                        if (v352 == 0) {
                                                                                                                            // goto LABEL_4;
                                                                                                                        }
                                                                                                                        v682 = 0 + 1;
                                                                                                                        while (1) {
                                                                                                                            v647.m256i_i64[2] = v352;
                                                                                                                            v647.m256i_i32[6] = 0;
                                                                                                                            v648 = (int)(SHIBYTE(v647.m256i_i64[1]));
                                                                                                                            v658 = v658;
                                                                                                                            v651 = v651;
                                                                                                                            if (v647.m256i_i32[6] >= v352.length) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v352, v647.m256i_u32[6], 1, v648);
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v647.m256i_i32[6] = 1;
                                                                                                                            v648 = (int)(SBYTE6(v647.m256i_i64[1]));
                                                                                                                            v365 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v365) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v648);
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v647.m256i_i32[6] = 2;
                                                                                                                            v648 = (int)(SBYTE5(v647.m256i_i64[1]));
                                                                                                                            v367 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v367) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v648);
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v647.m256i_i32[6] = 3;
                                                                                                                            v369 = (int)(v647.m256i_i64[1] >>> 32);
                                                                                                                            v369 = SBYTE4(v647.m256i_i64[1]);
                                                                                                                            v370 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v370) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v369);
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v647.m256i_i32[6] = 4;
                                                                                                                            v372 = v647.m256i_i64[1] >> 24;
                                                                                                                            v372 = SBYTE3(v647.m256i_i64[1]);
                                                                                                                            v373 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v373) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v372);
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v647.m256i_i32[6] = 5;
                                                                                                                            v375 = v647.m256i_i64[1] >> 16;
                                                                                                                            v375 = SBYTE2(v647.m256i_i64[1]);
                                                                                                                            v376 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v376) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v375);
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v647.m256i_i32[6] = 6;
                                                                                                                            v378 = v647.m256i_i64[1] >> 8;
                                                                                                                            v378 = SBYTE1(v647.m256i_i64[1]);
                                                                                                                            v379 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v379) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v378);
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v647.m256i_i32[6] = 7;
                                                                                                                            v648 = (int)(((int)(v647.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                                            v648 = (byte)v647.m256i_i64[1];
                                                                                                                            v381 = v647.m256i_i64[1].length;
                                                                                                                            if ((v647.m256i_i32[6] >= v381) || (v647.m256i_i32[6] < 0)) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v647.m256i_i64[1], v647.m256i_u32[6], 1, v648);
                                                                                                                            v647.m256i_i64[1] = v645;
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            if (Cipher.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (self.doFinal == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i64[1] == 0) {
                                                                                                                                // goto LABEL_613;
                                                                                                                            }
                                                                                                                            v647.m256i_i64[1] = v647.m256i_i64[1].doFinal(v647.m256i_u64[2]);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v647.m256i_i32[4] = 0;
                                                                                                                            if (v647.m256i_i64[1] == 0) {
                                                                                                                                // goto LABEL_613;
                                                                                                                            }
                                                                                                                            v385 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[4] >= v385) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[4] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v386 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                                                                            v647.m256i_i32[2] = *(v386 + v647.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v386, 2);
                                                                                                                            v647.m256i_i64[1] = ((long)v647.m256i_u32[2]) << 56;
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v647.m256i_i32[6] = 1;
                                                                                                                            v387 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v387) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v388 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                                                                            v647.m256i_i32[4] = *(v388 + v647.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v388, 2);
                                                                                                                            v647.m256i_i64[3] = 2;
                                                                                                                            v647.m256i_i64[1] = ((long)v647.m256i_u8[16]) << 48;
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v389 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v389) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v390 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                                                                            v647.m256i_i32[4] = *(v390 + v647.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v390, 2);
                                                                                                                            v647.m256i_i64[3] = 3;
                                                                                                                            v647.m256i_i64[1] = ((long)v647.m256i_u8[16]) << 40;
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v391 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v391) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v392 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                                                                            v647.m256i_i32[4] = *(v392 + v647.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v392, 2);
                                                                                                                            v647.m256i_i64[3] = 4;
                                                                                                                            v647.m256i_i64[1] = ((long)v647.m256i_u8[16]) << 32;
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v393 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v393) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v394 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                                                                            v647.m256i_i32[4] = *(v394 + v647.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v394, 2);
                                                                                                                            v647.m256i_i64[3] = 5;
                                                                                                                            v647.m256i_i64[1] = (int)(v647.m256i_i32[4] << 24);
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v395 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v395) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v396 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                                                                            v647.m256i_i32[4] = *(v396 + v647.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v396, 2);
                                                                                                                            v647.m256i_i64[3] = 6;
                                                                                                                            v647.m256i_i64[1] = v647.m256i_u8[16] << 16;
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v397 = v647.m256i_i64[1].length;
                                                                                                                            if (v647.m256i_i32[6] >= v397) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[6] < 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v398 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                                                                            v647.m256i_i32[4] = *(v398 + v647.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v398, 2);
                                                                                                                            v647.m256i_i64[3] = 7;
                                                                                                                            v647.m256i_i64[1] = (int)(v647.m256i_i16[8] << 8);
                                                                                                                            v647.m256i_i64[2] = v647.m256i_i64[1];
                                                                                                                            v399 = v647.m256i_i64[1].length;
                                                                                                                            if ((v647.m256i_i32[6] >= v399) || (v647.m256i_i32[6] < 0)) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v400 = GetPrimitiveArrayCritical(v647.m256i_i64[1], 0);
                                                                                                                            v647.m256i_i32[4] = *(v400 + v647.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v647.m256i_i64[1], v400, 2);
                                                                                                                            v647.m256i_i64[3] = 255;
                                                                                                                            v647.m256i_i64[1] = v647.m256i_u8[16];
                                                                                                                            *(v647.m256i_u64[1]) = *v647.m256i_i8;
                                                                                                                            v647.m256i_i64[0] = v647.m256i_i64[2];
                                                                                                                            if (v658 >= 0xFF) {
                                                                                                                            } else {
                                                                                                                                v401 = v658 + 1;
                                                                                                                            }
                                                                                                                            v661 = v401;
                                                                                                                            if (v647.m256i_i32[2] != 0) {
                                                                                                                                if (v311 == 0) {
                                                                                                                                    // goto LABEL_613;
                                                                                                                                }
                                                                                                                                if ((((int)v646) >= v311.length) || (((int)v646) < 0)) {
                                                                                                                                    // goto LABEL_463;
                                                                                                                                }
                                                                                                                                SetLongArrayRegion(v311, (int)v646, 1, v647.m256i_i64[0]);
                                                                                                                                v645 = v658;
                                                                                                                                v646 = v651;
                                                                                                                                if (((int)v658) < ((int)v651)) {
                                                                                                                                    if (((int)v661) == 255) {
                                                                                                                                    } else {
                                                                                                                                        v457 = v661 + 1;
                                                                                                                                    }
                                                                                                                                    v646 = v658;
                                                                                                                                    v325 = v658 + 8;
                                                                                                                                    v647.m256i_i32[0] = v658 + 8;
                                                                                                                                    v658 = v457;
                                                                                                                                    // goto LABEL_337;
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                if (((int)(NativeSupport.raw(56262, v685))) != 0) {
                                                                                                                                } else {
                                                                                                                                    __rdtsc();
                                                                                                                                    __rdtsc();
                                                                                                                                    __rdtsc();
                                                                                                                                    __rdtsc();
                                                                                                                                    v425 = NativeSupport.newString(stack);
                                                                                                                                    if (String.class == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    if (self.intern == 0) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v685 = v425.intern();
                                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                                        // goto LABEL_4;
                                                                                                                                    }
                                                                                                                                    v427 = NewGlobalRef(v685);
                                                                                                                                    v414 = sub_46EF4360ED20(a1, 56262, v427);
                                                                                                                                }
                                                                                                                                v645 = sub_46EF4360F510(a1, v414);
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                if (v645 == 0) {
                                                                                                                                    // goto LABEL_613;
                                                                                                                                }
                                                                                                                                if ((((int)v414) >= v645.length) || (((int)v414) < 0)) {
                                                                                                                                    // goto LABEL_463;
                                                                                                                                }
                                                                                                                                SetLongArrayRegion(v311, (int)v414, 1, v647.m256i_i64[0]);
                                                                                                                                v645 = v658;
                                                                                                                                v646 = v651;
                                                                                                                                if (((int)v658) >= ((int)v651)) {
                                                                                                                                    cl.f = v311;
                                                                                                                                    v468 = new ConcurrentHashMap();
                                                                                                                                    if (v468 != 0) {
                                                                                                                                        if (v468 == 0) {
                                                                                                                                            // goto LABEL_613;
                                                                                                                                        }
                                                                                                                                        super.<init>();
                                                                                                                                        cl.g = v468;
                                                                                                                                        v645 = 22596;
                                                                                                                                        v647.m256i_i64[0] = 0xFD70770D27E9A8B;
                                                                                                                                        v646 = cl.b ^ 0xFD74893E389A41A;
                                                                                                                                        if (((int)(NativeSupport.raw(56264, v654))) == 0) {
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
                                                                                                                                            if (Long.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Class.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v491 = new Class[2];
                                                                                                                                            if (Integer.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Integer.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v491[0] = Integer.TYPE;
                                                                                                                                            if (Long.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v491[1] = Long.TYPE;
                                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v501 = MethodType.methodType();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Object.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v503 = new Object[3];
                                                                                                                                            v503[0] = v474;
                                                                                                                                            v503[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                                                                                                            v503[2] = v501;
                                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v654 = InternalUtil.invokeMethodHandle();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v654 = InternalUtil.spreadOf();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v509 = NewGlobalRef(v654);
                                                                                                                                            v654 = sub_46EF4360ED20(a1, 56264, v509);
                                                                                                                                        }
                                                                                                                                        v511 = new Object[2];
                                                                                                                                        v515 = Integer.valueOf();
                                                                                                                                        v511[0] = v515;
                                                                                                                                        v519 = Long.valueOf();
                                                                                                                                        v511[1] = v519;
                                                                                                                                        v523 = InternalUtil.invokeSpread();
                                                                                                                                        v645 = v523.longValue();
                                                                                                                                        cl.l = v645;
                                                                                                                                        v645 = 17459;
                                                                                                                                        v647.m256i_i64[0] = 0x3CDF9C94554086FB;
                                                                                                                                        v646 = cl.b ^ 0x3CDFD37764B7B86A;
                                                                                                                                        if (((int)(NativeSupport.raw(56265, v654))) == 0) {
                                                                                                                                            if (Object.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (lookup == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v529 = Object.lookup();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            // goto LABEL_4;
                                                                                                                                            if (Class.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v531 = new Class[3];
                                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v531[0] = MethodHandles.Lookup.class;
                                                                                                                                            if (String.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v531[1] = String.class;
                                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v531[2] = MethodType.class;
                                                                                                                                            if (MethodType.methodType == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v538 = MethodType.methodType();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (self.findStatic == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v529.findStatic();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Long.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Class.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v546 = new Class[2];
                                                                                                                                            if (Integer.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Integer.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v546[0] = Integer.TYPE;
                                                                                                                                            if (Long.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v546[1] = Long.TYPE;
                                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v556 = MethodType.methodType();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Object.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v558 = new Object[3];
                                                                                                                                            v558[0] = v529;
                                                                                                                                            v558[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                                                                                                            v558[2] = v556;
                                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v654 = InternalUtil.invokeMethodHandle();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v654 = InternalUtil.spreadOf();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v564 = NewGlobalRef(v654);
                                                                                                                                            v654 = sub_46EF4360ED20(a1, 56265, v564);
                                                                                                                                        }
                                                                                                                                        v566 = new Object[2];
                                                                                                                                        v570 = Integer.valueOf();
                                                                                                                                        v566[0] = v570;
                                                                                                                                        v574 = Long.valueOf();
                                                                                                                                        v566[1] = v574;
                                                                                                                                        v578 = InternalUtil.invokeSpread();
                                                                                                                                        v645 = v578.longValue();
                                                                                                                                        cl.r = v645;
                                                                                                                                        v645 = 27141;
                                                                                                                                        v647.m256i_i64[0] = 0x325C8DBA1D50A8CF;
                                                                                                                                        v646 = cl.b ^ 0x325CC2592CA7965E;
                                                                                                                                        if (((int)(NativeSupport.raw(56266, v654))) == 0) {
                                                                                                                                            if (Object.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (lookup == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v584 = Object.lookup();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            // goto LABEL_4;
                                                                                                                                            if (Class.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v586 = new Class[3];
                                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v586[0] = MethodHandles.Lookup.class;
                                                                                                                                            if (String.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v586[1] = String.class;
                                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v586[2] = MethodType.class;
                                                                                                                                            if (MethodType.methodType == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v593 = MethodType.methodType();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (self.findStatic == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v584.findStatic();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Long.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Class.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v601 = new Class[2];
                                                                                                                                            if (Integer.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Integer.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v601[0] = Integer.TYPE;
                                                                                                                                            if (Long.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v601[1] = Long.TYPE;
                                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v611 = MethodType.methodType();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (Object.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v613 = new Object[3];
                                                                                                                                            v613[0] = v584;
                                                                                                                                            v613[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                                                                                                            v613[2] = v611;
                                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v654 = InternalUtil.invokeMethodHandle();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v654 = InternalUtil.spreadOf();
                                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                                // goto LABEL_4;
                                                                                                                                            }
                                                                                                                                            v619 = NewGlobalRef(v654);
                                                                                                                                            v654 = sub_46EF4360ED20(a1, 56266, v619);
                                                                                                                                        }
                                                                                                                                        v621 = new Object[2];
                                                                                                                                        v625 = Integer.valueOf();
                                                                                                                                        v621[0] = v625;
                                                                                                                                        v629 = Long.valueOf();
                                                                                                                                        v621[1] = v629;
                                                                                                                                        v633 = InternalUtil.invokeSpread();
                                                                                                                                        v645 = v633.longValue();
                                                                                                                                        cl.C = v645;
                                                                                                                                    }
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                if (((int)v661) == 255) {
                                                                                                                                } else {
                                                                                                                                    v424 = v661 + 1;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v656 = v424;
                                                                                                                            v651 = v651;
                                                                                                                            v646 = v658;
                                                                                                                            v428 = v658 + 8;
                                                                                                                            v647.m256i_i32[0] = v658 + 8;
                                                                                                                            if (String.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (self.substring == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (v313 == 0) {
                                                                                                                                // goto LABEL_613;
                                                                                                                            }
                                                                                                                            v645 = v313.substring(v646);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (((int)(NativeSupport.raw(56263, v684))) != 0) {
                                                                                                                            } else {
                                                                                                                                __rdtsc();
                                                                                                                                __rdtsc();
                                                                                                                                __rdtsc();
                                                                                                                                v431 = NativeSupport.newString(stack);
                                                                                                                                if (self.intern == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v684 = v431.intern();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v433 = NewGlobalRef(v684);
                                                                                                                                v430 = sub_46EF4360ED20(a1, 56263, v433);
                                                                                                                            }
                                                                                                                            if (self.getBytes == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (v645 == 0) {
                                                                                                                                // goto LABEL_613;
                                                                                                                            }
                                                                                                                            v645 = v645.getBytes(v430);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v646 = v682;
                                                                                                                            v647.m256i_i64[0] = v645;
                                                                                                                            v647.m256i_i32[2] = 0;
                                                                                                                            if (v645 == 0) {
                                                                                                                                // goto LABEL_613;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[2] >= v645.length) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[2] < 0) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            v436 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                                            v647.m256i_i32[0] = *(v436 + v647.m256i_i32[2]);
                                                                                                                            ReleasePrimitiveArrayCritical(v645, v436, 2);
                                                                                                                            v647.m256i_i64[0] = ((long)v647.m256i_u32[0]) << 56;
                                                                                                                            v647.m256i_i64[1] = v645;
                                                                                                                            v647.m256i_i32[4] = 1;
                                                                                                                            if (v647.m256i_i32[4] >= v645.length) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            v438 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                                            v647.m256i_i32[2] = *(v438 + v647.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v645, v438, 2);
                                                                                                                            v647.m256i_i64[2] = 2;
                                                                                                                            v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 48;
                                                                                                                            v647.m256i_i64[1] = v645;
                                                                                                                            if (v647.m256i_i32[4] >= v645.length) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            v440 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                                            v647.m256i_i32[2] = *(v440 + v647.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v645, v440, 2);
                                                                                                                            v647.m256i_i64[2] = 3;
                                                                                                                            v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 40;
                                                                                                                            v647.m256i_i64[1] = v645;
                                                                                                                            if (v647.m256i_i32[4] >= v645.length) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            v442 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                                            v647.m256i_i32[2] = *(v442 + v647.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v645, v442, 2);
                                                                                                                            v647.m256i_i64[2] = 4;
                                                                                                                            v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 32;
                                                                                                                            v647.m256i_i64[1] = v645;
                                                                                                                            if (v647.m256i_i32[4] >= v645.length) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            v444 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                                            v647.m256i_i32[2] = *(v444 + v647.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v645, v444, 2);
                                                                                                                            v647.m256i_i64[2] = 5;
                                                                                                                            v647.m256i_i64[0] = (int)(v647.m256i_i32[2] << 24);
                                                                                                                            v647.m256i_i64[1] = v645;
                                                                                                                            if (v647.m256i_i32[4] >= v645.length) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            v446 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                                            v647.m256i_i32[2] = *(v446 + v647.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v645, v446, 2);
                                                                                                                            v647.m256i_i64[2] = 6;
                                                                                                                            v647.m256i_i64[0] = v647.m256i_u8[8] << 16;
                                                                                                                            v647.m256i_i64[1] = v645;
                                                                                                                            if (v647.m256i_i32[4] >= v645.length) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            if (v647.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            v448 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                                            v647.m256i_i32[2] = *(v448 + v647.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v645, v448, 2);
                                                                                                                            v647.m256i_i64[2] = 7;
                                                                                                                            v647.m256i_i64[0] = (int)(v647.m256i_i16[4] << 8);
                                                                                                                            v647.m256i_i64[1] = v645;
                                                                                                                            if ((v647.m256i_i32[4] >= v645.length) || (v647.m256i_i32[4] < 0)) {
                                                                                                                                // goto LABEL_463;
                                                                                                                            }
                                                                                                                            v450 = GetPrimitiveArrayCritical(v645, 0);
                                                                                                                            v647.m256i_i32[2] = *(v450 + v647.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v645, v450, 2);
                                                                                                                            *v647.m256i_i8 = v647.m256i_u8[8] | ((int)v647.m256i_u64[0]);
                                                                                                                            *(v647.m256i_u64[1]) = *v647.m256i_i8;
                                                                                                                            v647.m256i_i64[0] = v647.m256i_i64[2];
                                                                                                                            v647.m256i_i32[2] = 8;
                                                                                                                            v352 = new byte[8];
                                                                                                                            v647.m256i_i64[1] = v352;
                                                                                                                            v682 = v682 + 1;
                                                                                                                            if (v352 == 0) {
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
                                                                                        // goto LABEL_463;
                                                                                    }
                                                                                }
                                                                                // goto LABEL_613;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (((int)v645) == 255) {
                                                                    } else {
                                                                        v216 = v645 + 1;
                                                                    }
                                                                }
                                                                v655 = v216;
                                                                v652 = v311;
                                                                v646 = 0;
                                                                v647.m256i_i32[0] = 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v656 == 0) {
                                                                    // goto LABEL_613;
                                                                }
                                                                v645 = v656.substring(v646);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(56257, v690))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v223 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v690 = v223.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v225 = NewGlobalRef(v690);
                                                                    v222 = sub_46EF4360ED20(a1, 56257, v225);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v645 == 0) {
                                                                    // goto LABEL_613;
                                                                }
                                                                v645 = v645.getBytes(v222);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v646 = v313;
                                                                v647.m256i_i64[0] = v645;
                                                                v647.m256i_i32[2] = 0;
                                                                if (v645 == 0) {
                                                                    // goto LABEL_613;
                                                                }
                                                                if (v647.m256i_i32[2] >= v645.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v647.m256i_i32[2] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v228 = GetPrimitiveArrayCritical(v645, 0);
                                                                v647.m256i_i32[0] = *(v228 + v647.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v645, v228, 2);
                                                                v647.m256i_i64[0] = ((long)v647.m256i_u32[0]) << 56;
                                                                v647.m256i_i64[1] = v645;
                                                                v647.m256i_i32[4] = 1;
                                                                if (v647.m256i_i32[4] >= v645.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v647.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v230 = GetPrimitiveArrayCritical(v645, 0);
                                                                v647.m256i_i32[2] = *(v230 + v647.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v645, v230, 2);
                                                                v647.m256i_i64[2] = 2;
                                                                v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 48;
                                                                v647.m256i_i64[1] = v645;
                                                                if (v647.m256i_i32[4] >= v645.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v647.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v232 = GetPrimitiveArrayCritical(v645, 0);
                                                                v647.m256i_i32[2] = *(v232 + v647.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v645, v232, 2);
                                                                v647.m256i_i64[2] = 3;
                                                                v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 40;
                                                                v647.m256i_i64[1] = v645;
                                                                if (v647.m256i_i32[4] >= v645.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v647.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v234 = GetPrimitiveArrayCritical(v645, 0);
                                                                v647.m256i_i32[2] = *(v234 + v647.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v645, v234, 2);
                                                                v647.m256i_i64[2] = 4;
                                                                v647.m256i_i64[0] = ((long)v647.m256i_u8[8]) << 32;
                                                                v647.m256i_i64[1] = v645;
                                                                if (v647.m256i_i32[4] >= v645.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v647.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v236 = GetPrimitiveArrayCritical(v645, 0);
                                                                v647.m256i_i32[2] = *(v236 + v647.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v645, v236, 2);
                                                                v647.m256i_i64[2] = 5;
                                                                v647.m256i_i64[0] = (int)(v647.m256i_i32[2] << 24);
                                                                v647.m256i_i64[1] = v645;
                                                                if (v647.m256i_i32[4] >= v645.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v647.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v238 = GetPrimitiveArrayCritical(v645, 0);
                                                                v647.m256i_i32[2] = *(v238 + v647.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v645, v238, 2);
                                                                v647.m256i_i64[2] = 6;
                                                                v647.m256i_i64[0] = v647.m256i_u8[8] << 16;
                                                                v647.m256i_i64[1] = v645;
                                                                if (v647.m256i_i32[4] >= v645.length) {
                                                                    // goto LABEL_463;
                                                                }
                                                                if (v647.m256i_i32[4] < 0) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v240 = GetPrimitiveArrayCritical(v645, 0);
                                                                v647.m256i_i32[2] = *(v240 + v647.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v645, v240, 2);
                                                                v647.m256i_i64[2] = 7;
                                                                v647.m256i_i64[0] = (int)(v647.m256i_i16[4] << 8);
                                                                v647.m256i_i64[1] = v645;
                                                                if ((v647.m256i_i32[4] >= v645.length) || (v647.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_463;
                                                                }
                                                                v242 = GetPrimitiveArrayCritical(v645, 0);
                                                                v647.m256i_i32[2] = *(v242 + v647.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v645, v242, 2);
                                                                *v647.m256i_i8 = v647.m256i_u8[8] | ((int)v647.m256i_u64[0]);
                                                                *(v647.m256i_u64[1]) = *v647.m256i_i8;
                                                                v647.m256i_i64[0] = v647.m256i_i64[2];
                                                                v647.m256i_i32[2] = 8;
                                                                v647.m256i_i64[1] = new byte[8];
                                                                v155 = v313 + 1;
                                                                if (v647.m256i_i64[1] == 0) {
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
                            // goto LABEL_463;
                        }
                    }
                    break;
                }
            }
            // label LABEL_613:
            // label LABEL_614:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
