package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Mc
public class Mc {

    public static int g; // I
    private static int r; // I
    private C0U f; // La/C0U;
    private jV U; // La/jV;
    private int[] G; // [I
    private int[] x; // [I
    private int[] c; // [I
    private double[] D; // [D
    private double[] y; // [D
    private int[] O; // [I
    private byte[] N; // [B
    private int[] k; // [I
    private int[] Q; // [I
    private int[] I; // [I
    private long[] s; // [J
    private int[] X; // [I
    private boolean[] M; // [Z
    private int n; // I
    static boolean R; // Z
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] h; // [J
    private static ConcurrentMap i; // Ljava/util/concurrent/ConcurrentMap;
    private static Map j; // Ljava/util/Map;
    private static Object[] l; // [Ljava/lang/Object;
    private static String[] m; // [Ljava/lang/String;

    public Mc(C0U arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bf121e0  ((III)I)
    // lift confidence: low
    public int b(int arg0, int arg1, int arg2) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v28;
            long v33;
            long v35;
            long v36;
            long v41;
            long v42;
            long v46;
            long v50;
            long v55;
            long v57;
            long v58;
            long v62;
            long v67;
            long v72;
            long v74;
            long v80;
            long v88;
            long v105;
            long v107;
            long v113;
            long v115;
            long v119;
            long v123;
            long v128;
            long v129;
            long v133;
            long v156;
            long v158;
            long v165;
            long v173;
            long v190;
            long v192;
            long v198;
            long v200;
            long v205;
            long v207;
            long v208;
            long v213;
            long v214;
            long v218;
            long v247;
            long v250;
            long v258;
            long v265;
            long v271;
            long v274;
            long v276;
            long v282;
            long v285;
            long v288;
            long v293;
            long v317;
            long v319;
            long v323;
            long v326;
            long v328;
            long v331;
            long v336;
            long v345;
            long v348;
            long v353;
            long v356;
            long v361;
            long v363;
            long v369;
            long v376;
            long v380;
            long v396;
            long v397;
            Object[] v398 = new Object[5];
            long v399;
            long v405;
            long v406;
            long v408;
            long v418;
            Object[] v419 = new Object[9];

        v13 = Mc.a ^ 0x725B22D0AF33;
        if (((int)(NativeSupport.raw(74735, v396))) == 0) {
            v247 = Object.lookup();
            v250 = new Class[3];
            v250[0] = MethodHandles.Lookup.class;
            v250[1] = String.class;
            v250[2] = MethodType.class;
            v258 = MethodType.methodType();
            v247.findStatic();
            v265 = new Class[2];
            v271 = GetStaticObjectField(Long.class);
            v265[0] = v271;
            v265[1] = Long.TYPE;
            v274 = MethodType.methodType();
            v276 = new Object[3];
            v276[0] = v247;
            v276[1] = "X";
            v276[2] = v274;
            v396 = InternalUtil.invokeMethodHandle();
            v396 = InternalUtil.spreadOf();
            v282 = NewGlobalRef(v396);
            v396 = sub_46EF4360ED20(a1, 74735, v282);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(74736, v396))) == 0) {
            v405 = Object.lookup();
            return 0;
            v285 = new Class[3];
            v288 = env;
            NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
            v285[1] = String.class;
            v285[2] = MethodType.class;
            v293 = MethodType.methodType();
            v405 = v405.findStatic();
            v406 = new Class[5];
            v406[0] = Integer.TYPE;
            v406[1] = Integer.TYPE;
            v406[2] = Integer.TYPE;
            v406[3] = Long.TYPE;
            v406[4] = Long.TYPE;
            v317 = MethodType.methodType();
            v319 = new Object[3];
            v319[0] = v405;
            v319[1] = "X";
            v319[2] = v317;
            v396 = InternalUtil.invokeMethodHandle();
            v396 = InternalUtil.spreadOf();
            v323 = NewGlobalRef(v396);
            v396 = sub_46EF4360ED20(a1, 74736, v323);
        }
        v28 = new Object[5];
        v33 = Integer.valueOf();
        v28[0] = v33;
        v35 = Integer.valueOf();
        v28[1] = v35;
        v36 = Integer.valueOf();
        v28[2] = v36;
        v41 = Long.valueOf();
        v28[3] = v41;
        v42 = Long.valueOf();
        v28[4] = v42;
        v46 = InternalUtil.invokeSpread();
        v405 = v46.longValue();
        v397 = (int)(v25.booleanValue());
        if (((int)(NativeSupport.raw(74738, v396))) == 0) {
            v326 = Object.lookup();
            return 0;
            v328 = new Class[3];
            v331 = env;
            NativeSupport.raw(a1, v328, 0, MethodHandles.Lookup.class);
            v328[1] = String.class;
            v328[2] = MethodType.class;
            v336 = MethodType.methodType();
            v326.findStatic();
            v345 = new Class[4];
            v348 = env;
            NativeSupport.raw(a1, v345, 0, Object.class);
            v353 = env;
            v356 = NativeSupport.raw(a1, Long.class);
            v345[1] = v356;
            v345[2] = Long.TYPE;
            v345[3] = Long.TYPE;
            v361 = MethodType.methodType();
            v363 = new Object[3];
            v363[0] = v326;
            v363[1] = "r";
            v363[2] = v361;
            v396 = InternalUtil.invokeMethodHandle();
            v396 = InternalUtil.spreadOf();
            v369 = NewGlobalRef(v396);
            v396 = sub_46EF4360ED20(a1, 74738, v369);
        }
        v50 = new Object[4];
        v50[0] = self.U;
        v55 = Long.valueOf();
        v50[1] = v55;
        v57 = Long.valueOf();
        v50[2] = v57;
        v58 = Long.valueOf();
        v50[3] = v58;
        v62 = InternalUtil.invokeSpread();
        if (((int)v397) == 0) {
            if (((int)(v62.intValue())) != (-1)) {
                return 0;
            }
            if (self == 0) {
            }
            ++LODWORD(v398[1]);
            return 0;
            v399 = 1;
            v376 = Integer.valueOf(self.n);
            if (self.n == 0) {
                // goto LABEL_373;
            }
            self.n[0] = /*value unresolved*/ null;
            v380 = Long.valueOf(self.n);
            self.n[0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_373;
            }
            self.t(self.n);
        }
        ++LODWORD(v398[2]);
        v67 = (int)self;
        if (self == 0) {
            v67 = (int)self;
        }
        self.n = v67;
        v397 = self;
        if (((int)(NativeSupport.raw(74746, v396))) == 0) {
            v72 = Object.lookup();
            return 0;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v80 = MethodType.methodType();
            return 0;
            v405 = v72.findStatic();
            v88 = new Class[5];
            v88[0] = Object.class;
            v88[1] = Long.TYPE;
            v88[2] = Integer.TYPE;
            v88[3] = Long.TYPE;
            v88[4] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v72;
            v107[1] = "r";
            v107[2] = v105;
            v396 = InternalUtil.invokeMethodHandle();
            v396 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v396);
            v396 = sub_46EF4360ED20(a1, 74746, v113);
        }
        v115 = new Object[5];
        v115[0] = self.U;
        v119 = Long.valueOf();
        v115[1] = v119;
        v123 = Integer.valueOf();
        v115[2] = v123;
        v128 = Long.valueOf();
        v115[3] = v128;
        v129 = Long.valueOf();
        v115[4] = v129;
        v133 = InternalUtil.invokeSpread();
        if (self.G == 0) {
            // goto LABEL_373;
        }
        if ((((int)v397) >= self.G.length) || (((int)v397) < 0)) {
            // goto LABEL_374;
        }
        NativeSupport.setIntArrayRegion(self.G, (int)v397, 1, arg0);
        if (self == 0) {
        }
        if (self.x == 0) {
            // goto LABEL_373;
        }
        if ((((int)v397) >= self.x.length) || (((int)v397) < 0)) {
            // goto LABEL_374;
        }
        NativeSupport.setIntArrayRegion(self.x, (int)v397, 1, arg1);
        if (self == 0) {
        }
        if (self.c == 0) {
            // goto LABEL_373;
        }
        if ((((int)v397) >= self.c.length) || (((int)v397) < 0)) {
            // goto LABEL_374;
        }
        NativeSupport.setIntArrayRegion(self.c, (int)v397, 1, arg2);
        if (self == 0) {
        }
        if (self.D == 0) {
            // goto LABEL_373;
        }
        if ((((int)v397) >= self.D.length) || (((int)v397) < 0)) {
            // goto LABEL_374;
        }
        SetDoubleArrayRegion(self.D, (int)v397, 1, stack);
        if (self == 0) {
        }
        if (self == 0) {
        }
        v399 = arg2;
        if (((int)(NativeSupport.raw(74749, v396))) == 0) {
            v156 = Object.lookup();
            return 0;
            v158 = new Class[3];
            v158[0] = MethodHandles.Lookup.class;
            v158[1] = String.class;
            v158[2] = MethodType.class;
            v165 = MethodType.methodType();
            return 0;
            v408 = v156.findStatic();
            v173 = new Class[6];
            v173[0] = Object.class;
            v173[1] = Integer.TYPE;
            v173[2] = Integer.TYPE;
            v173[3] = Integer.TYPE;
            v173[4] = Long.TYPE;
            v173[5] = Long.TYPE;
            v190 = MethodType.methodType();
            v192 = new Object[3];
            v192[0] = v156;
            v192[1] = "r";
            v192[2] = v190;
            v396 = InternalUtil.invokeMethodHandle();
            v396 = InternalUtil.spreadOf();
            v198 = NewGlobalRef(v396);
            v396 = sub_46EF4360ED20(a1, 74749, v198);
        }
        v200 = new Object[6];
        v200[0] = self.f;
        v205 = Integer.valueOf();
        v200[1] = v205;
        v207 = Integer.valueOf();
        v200[2] = v207;
        v208 = Integer.valueOf();
        v200[3] = v208;
        v213 = Long.valueOf();
        v200[4] = v213;
        v214 = Long.valueOf();
        v200[5] = v214;
        v218 = InternalUtil.invokeSpread();
        if (self.y == 0) {
            // goto LABEL_373;
        }
        if ((((int)v397) >= self.y.length) || (((int)v397) < 0)) {
            // goto LABEL_374;
        }
        v418 = v218.doubleValue();
        SetDoubleArrayRegion(self.y, (int)v397, 1, v418);
        if (self == 0) {
        }
        if (self.O == 0) {
            // goto LABEL_373;
        }
        if ((((int)v397) >= self.O.length) || (((int)v397) < 0)) {
            // goto LABEL_374;
        }
        NativeSupport.setIntArrayRegion(self.O, (int)v397, 1, &(-1));
        if (self == 0) {
        }
        if (self.N == 0) {
            // goto LABEL_373;
        }
        if ((((int)v397) >= self.N.length) || (((int)v397) < 0)) {
            // goto LABEL_374;
        }
        NativeSupport.setByteArrayRegion(self.N, (int)v397, 1, &(-1));
        if (self == 0) {
        }
        if (self.k == 0) {
            // goto LABEL_373;
        }
        if ((((int)v397) >= self.k.length) || (((int)v397) < 0)) {
            // goto LABEL_374;
        }
        NativeSupport.setIntArrayRegion(self.k, (int)v397, 1, &0);
        if (self == 0) {
        }
        if (self.Q == 0) {
            // goto LABEL_373;
        }
        if ((((int)v397) >= self.Q.length) || (((int)v397) < 0)) {
            // goto LABEL_374;
        }
        NativeSupport.setIntArrayRegion(self.Q, (int)v397, 1, &(-1));
        if (self == 0) {
        }
        if (self.X == 0) {
            // goto LABEL_373;
        }
        if ((((int)v397) >= self.X.length) || (((int)v397) < 0)) {
            // label LABEL_374:
            // label LABEL_375:
            return 0;
        }
        NativeSupport.setIntArrayRegion(self.X, (int)v397, 1, &0);
        if (self.M != 0) {
            if ((((int)v397) < self.M.length) && (((int)v397) >= 0)) {
                NativeSupport.setByteArrayRegion(self.M, (int)v397, 1, &0);
                return 0;
            }
            // goto LABEL_374;
        }
        // label LABEL_373:
        // goto LABEL_375;
    }

    public int Y(int arg0, int arg1, int arg2) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef3bf170d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean J(Object[] arg0) {
            byte v8;
            int v11;
            byte v17;
            long v19;
            long v25;
            long v30;
            long v31;
            long v32;
            long v36;
            byte v38;
            long v41;
            long v44;
            long v49;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v77;
            long v80;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v99;
            byte v103;
            long v105;
            long v107;
            long v110;
            long v114;
            long v116;
            long v121;
            long v122;
            long v127;
            long v129;
            long v133;
            long v134;
            long v136;
            long v138;
            long v144;
            long v145;
            long v149;
            long v152;
            long v154;
            long v161;
            long v166;
            long v169;
            long v177;
            long v179;
            long v185;
            long v187;
            long v189;
            long v195;
            long v198;
            long v204;
            long v205;

        if (arg0 == 0) {
            // goto LABEL_130;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_131;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // goto LABEL_36;
        }
        if (arg0[0] == 0) {
            // label LABEL_130:
            // label LABEL_131:
            return false;
        }
        v11 = arg0[0].intValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v17 = arg0[1] instanceof Long;
        if (v17 == 0) {
            // label LABEL_36:
            // goto LABEL_131;
        }
        if (arg0[1] == 0) {
            // goto LABEL_130;
        }
        v19 = arg0[1].longValue();
        if (((int)(NativeSupport.raw(74752, v205))) == 0) {
            v204 = Object.lookup();
            return false;
            v41 = new Class[3];
            v44 = env;
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v49 = MethodType.methodType();
            v204.findStatic();
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v204;
            v67[1] = "X";
            v67[2] = v65;
            v205 = InternalUtil.invokeMethodHandle();
            v205 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v205);
            v205 = sub_46EF4360ED20(a1, 74752, v73);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = v19 ^ Mc.a;
        v32 = Long.valueOf();
        v25[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v38 = v36.booleanValue();
        // goto LABEL_66;
        v75 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_73;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_66:
        v75 = env;
        NativeSupport.raw(a1, self, self.n);
        return false;
        // goto LABEL_72;
        // label LABEL_73:
        v77 = NativeSupport.raw(a1);
        // label LABEL_74:
        v80 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_163;
        }
        if ((NativeSupport.raw(a1, v77, IllegalArgumentException.class)) == 0) {
            v99 = env;
            // label LABEL_90:
            v103 = NativeSupport.raw(a1, v77, IllegalArgumentException.class);
            // label LABEL_117:
            if (v103 != 0) {
                if (((int)(NativeSupport.raw(74756, v205))) == 0) {
                    v152 = Object.lookup();
                    return false;
                    v154 = new Class[3];
                    v154[0] = MethodHandles.Lookup.class;
                    v154[1] = String.class;
                    v154[2] = MethodType.class;
                    v161 = MethodType.methodType();
                    return false;
                    v152.findStatic();
                    return false;
                    v166 = new Class[3];
                    v169 = env;
                    NativeSupport.raw(a1, v166, 0, Object.class);
                    v166[1] = Long.TYPE;
                    v166[2] = Long.TYPE;
                    v177 = MethodType.methodType();
                    v179 = new Object[3];
                    v179[0] = v152;
                    v179[1] = "X";
                    v179[2] = v177;
                    v205 = InternalUtil.invokeMethodHandle();
                    v205 = InternalUtil.spreadOf();
                    v185 = NewGlobalRef(v205);
                    v205 = sub_46EF4360ED20(a1, 74756, v185);
                }
                v138 = new Object[3];
                v138[0] = v77;
                v144 = Long.valueOf();
                v138[1] = v144;
                v145 = Long.valueOf();
                v138[2] = v145;
                v149 = InternalUtil.invokeSpread();
                if (v149 != 0) {
                    // label LABEL_129:
                    Throw(v149);
                    return false;
                }
                // goto LABEL_130;
                return false;
            }
            // label LABEL_163:
            Throw(v77);
            return false;
        }
        if (((int)(NativeSupport.raw(74755, v205))) != 0) {
            // goto LABEL_77;
        }
        if (Object.class == 0) {
            // goto LABEL_94;
        }
        if (lookup == 0) {
            // goto LABEL_94;
        }
        v105 = Object.lookup();
        // goto LABEL_94;
        v83 = env;
        if (Class.class == 0) {
            // goto LABEL_114;
        }
        v107 = NativeSupport.raw(a1, 3, Class.class, 0);
        v83 = env;
        // label LABEL_114:
        v98 = NativeSupport.raw(a1);
        // goto LABEL_115;
        NativeSupport.raw(a1, v107, 2, v110);
        if (methodType == 0) {
            // goto LABEL_94;
        }
        v114 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_94;
        }
        // goto LABEL_94;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_94;
        }
        v116 = env;
        if (self.findStatic == 0) {
            v98 = NativeSupport.raw(a1);
            // goto LABEL_115;
        }
        v198 = NativeSupport.raw(a1, "c");
        v105.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_94;
        }
        if (IllegalArgumentException.class == 0) {
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_129;
        }
        v121 = env;
        v122 = NativeSupport.raw(a1, 3, Class.class, 0, v198, v114, MethodHandles.Lookup.class);
        v121 = env;
        NativeSupport.raw(a1, v122, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_113;
        }
        v127 = env;
        if (Long.TYPE == 0) {
            v134 = NativeSupport.raw(a1);
            // goto LABEL_181;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v122[1] = v129;
        v122[2] = Long.TYPE;
        // label LABEL_113:
        // label LABEL_181:
        v99 = env;
        // goto LABEL_90;
        v121 = env;
        v189 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
        v189[0] = v105;
        v189[1] = "X";
        v189[2] = v133;
        v205 = InternalUtil.invokeMethodHandle();
        v205 = InternalUtil.spreadOf();
        v195 = NewGlobalRef(v205);
        v205 = sub_46EF4360ED20(a1, 74755, v195);
        // label LABEL_77:
        v83 = env;
        v84 = NativeSupport.raw(a1, 3, Object.class, 0);
        v84[0] = v134;
        v90 = Long.valueOf();
        v84[1] = v90;
        v91 = Long.valueOf();
        v84[2] = v91;
        v95 = InternalUtil.invokeSpread();
        v97 = env;
        if (NativeSupport.hasException()) {
            v98 = NativeSupport.raw(a1);
            // label LABEL_115:
            v136 = env;
            if (IllegalArgumentException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_163;
            }
            v103 = NativeSupport.raw(a1, v98, IllegalArgumentException.class);
            // goto LABEL_117;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v95 != 0) {
                Throw(v95);
            } else {
                v187 = env;
                if (NullPointerException.class == 0) {
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_115;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_94:
        v98 = NativeSupport.exceptionOccurred();
        // goto LABEL_115;
        // goto LABEL_114;
        // goto LABEL_113;
        v134 = NativeSupport.raw(a1);
        // goto LABEL_181;
        // label LABEL_72:
        v77 = NativeSupport.exceptionOccurred();
        // goto LABEL_74;
    }

    // native EA: 0x46ef3bf190f0  (()I)
    // lift confidence: high
    public int e() {
            return self.n;
    }

    public int Y(int arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public int H(int arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public int O(int arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public double r(int arg0) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    public double V(int arg0) {
        // non-native method; body present in original jar bytecode
        return 0.0;
    }

    public int j(int arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public boolean s(int arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public VY r(int arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public int V(int arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public int d(int arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public int G(int arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public int B(int arg0) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public long k(int arg0) {
        // non-native method; body present in original jar bytecode
        return 0L;
    }

    public boolean U(int arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public void Z(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public void Q(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3bf191f0  ((IILa/VY;DII)V)
    // lift confidence: low
    public void n(int arg0, int arg1, VY arg2, double arg3, int arg4, int arg5) {
            long v16;
            long v21;
            long v22;
            long v26;
            byte v28;
            long v33;
            long v34;
            long v35;
            long v39;
            int v40;
            long v42;
            long v43;
            long v45;
            long v47;
            long v48;
            long v54;
            long v55;
            long v59;
            byte v61;
            long v63;
            long v65;
            long v72;
            long v80;
            long v92;
            long v94;
            long v100;
            long v102;
            long v106;
            long v111;
            long v112;
            long v118;
            long v121;
            long v126;
            long v133;
            long v139;
            long v142;
            long v144;
            long v150;
            long v156;
            long v158;
            long v159;
            long v161;
            long v163;
            long v164;
            long v170;
            long v171;
            long v175;
            long v177;
            long v178;
            long v180;
            long v183;
            long v184;
            long v190;
            long v191;
            long v195;
            long v197;
            long v198;
            long v200;
            byte v202;
            long v205;
            long v206;
            byte v208;
            long v210;
            long v212;
            int v213;
            long v215;
            long v216;
            long v218;
            long v219;
            int v220;
            long v224;
            long v225;
            long v228;
            long v229;
            long v232;
            long v233;
            long v236;
            long v237;
            long v243;
            long v247;
            long v253;
            long v255;
            long v260;
            long v268;
            long v271;
            long v273;
            long v279;
            long v281;
            long v282;
            long v288;
            long v289;
            long v290;
            long v295;
            long v296;
            long v300;
            long v302;
            long v305;
            long v307;
            long v308;
            long v311;
            long v317;
            long v318;
            long v322;
            long v325;
            long v327;
            long v334;
            long v339;
            long v342;
            long v350;
            long v352;
            long v358;
            long v360;
            long v361;
            long v364;
            long v368;
            long v370;
            long v375;
            long v376;
            long v381;
            long v383;
            long v387;
            long v388;
            long v394;
            long v396;
            long v397;
            long v399;
            long v400;
            long v403;
            long v407;
            long v409;
            long v414;
            long v415;
            long v420;
            long v422;
            long v426;
            long v427;
            long v429;
            long v436;
            long v439;
            long v444;
            long v446;
            long v450;
            long v456;
            long v462;
            long v465;
            long v467;
            long v469;
            long v476;
            long v478;
            long v485;
            long v490;
            long v493;
            long v495;
            long v501;
            long v504;
            long v505;
            long v511;
            long v512;
            long v516;
            long v518;
            long v519;
            long v521;
            long v524;
            long v530;
            long v531;
            long v536;
            long v538;
            long v545;
            long v550;
            long v553;
            long v561;
            long v563;
            long v569;
            long v572;
            long v573;
            long v580;
            long v582;
            long v587;
            long v588;
            long v593;
            long v595;
            long v599;
            long v600;
            long v602;
            long v608;
            long v611;
            long v615;
            long v618;
            long v620;
            long v622;
            long v625;
            long v631;
            long v637;
            long v639;
            long v640;
            long v646;
            long v648;
            long v652;
            long v659;
            long v660;
            long v661;
            long v663;
            long v664;
            int v665;
            long v672;
            Object[] v676 = new Object[9];

        if (((int)(NativeSupport.raw(74759, v660))) == 0) {
            v659 = Object.lookup();
            return;
            v118 = new Class[3];
            v121 = env;
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v126 = MethodType.methodType();
            v659.findStatic();
            v133 = new Class[2];
            v139 = GetStaticObjectField(Long.class);
            v133[0] = v139;
            v133[1] = Long.TYPE;
            v142 = MethodType.methodType();
            v144 = new Object[3];
            v144[0] = v659;
            v144[1] = "X";
            v144[2] = v142;
            v660 = InternalUtil.invokeMethodHandle();
            v660 = InternalUtil.spreadOf();
            v150 = NewGlobalRef(v660);
            v660 = sub_46EF4360ED20(a1, 74759, v150);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v28 = v26.booleanValue();
        if (self.D == 0) {
            // label LABEL_320:
            // label LABEL_321:
            // goto LABEL_322;
        }
        if ((arg0 < 0) || (self.D.length <= arg0)) {
            // goto LABEL_321;
        }
        SetDoubleArrayRegion(self.D, (int)arg0, 1, stack);
        if (self == 0) {
            v33 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
        }
        if (Mc.class == 0) {
            v159 = NativeSupport.exceptionOccurred();
            // goto LABEL_146;
        }
        v33 = env;
        v34 = NativeSupport.raw(a1, self, self.O);
        if (v28 != 0) {
            // goto LABEL_29;
        }
        if (v34 == 0) {
            // goto LABEL_373;
        }
        if (v34.length > arg0) {
            NativeSupport.setIntArrayRegion(v34, (int)arg0, 1, arg1);
            if (self == 0) {
                v205 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_442;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_380;
                }
            }
            if (Mc.class == 0) {
                // goto LABEL_376;
            }
            v205 = env;
            if (self.N == 0) {
                // goto LABEL_442;
            }
            v206 = NativeSupport.raw(a1, self, self.N);
            if (NativeSupport.hasException()) {
                // goto LABEL_380;
            }
            if (VY.class == 0) {
                // goto LABEL_376;
            }
            if (self.ordinal == 0) {
                // goto LABEL_376;
            }
            if (arg2 == 0) {
                // goto LABEL_373;
            }
            v208 = arg2.ordinal();
            if (NativeSupport.hasException()) {
                // label LABEL_380:
                v397 = NativeSupport.exceptionOccurred();
                // label LABEL_402:
                v429 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_664;
                }
                if ((NativeSupport.raw(a1, v397, IllegalArgumentException.class)) == 0) {
                    if ((v397 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_612;
                    }
                    // goto LABEL_166;
                }
                // goto LABEL_148;
            }
            if (v206 == 0) {
                // goto LABEL_373;
            }
            if (v206.length > arg0) {
                NativeSupport.setByteArrayRegion(v206, (int)arg0, 1, v208);
                if (self == 0) {
                    v205 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_442;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_380;
                    }
                }
                v205 = env;
                if (self.k == 0) {
                    // goto LABEL_442;
                }
                v210 = NativeSupport.raw(a1, self, self.k);
                if (v210 != 0) {
                    if ((arg1 >= 0) && (v210.length > arg1)) {
                        v212 = GetPrimitiveArrayCritical(v210, 0);
                        v659 = (int)arg1;
                        v213 = *(v212 + (4 * ((int)arg1)));
                        ReleasePrimitiveArrayCritical(v210, v212, 2);
                        if (v213 < arg4) {
                            if (self == 0) {
                                v215 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_641;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_599;
                                }
                            }
                            if (Mc.class == 0) {
                                // goto LABEL_623;
                            }
                            v215 = env;
                            v216 = NativeSupport.raw(a1, self, self.I);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_599;
                            }
                            if (self == 0) {
                                v215 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_641;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_599;
                                }
                            }
                            v215 = env;
                            v218 = NativeSupport.raw(a1, self, self.Q);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_599;
                            }
                            if (v218 == 0) {
                                // goto LABEL_621;
                            }
                            if (v218.length <= arg1) {
                                // goto LABEL_624;
                            }
                            v219 = GetPrimitiveArrayCritical(v218, 0);
                            v220 = *(v219 + (4 * v659));
                            ReleasePrimitiveArrayCritical(v218, v219, 2);
                            if (v216 == 0) {
                                // label LABEL_621:
                                v215 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_623;
                                // goto LABEL_641;
                            }
                            if (v216.length <= arg0) {
                                // goto LABEL_624;
                            }
                            NativeSupport.setIntArrayRegion(v216, (int)arg0, 1, v220);
                            if (self == 0) {
                                v215 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_641;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_599;
                                }
                            }
                            v215 = env;
                            v659 = NativeSupport.raw(a1, self, self.s);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_599;
                            }
                            if (self == 0) {
                                v215 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_641;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_599;
                                }
                            }
                            v215 = env;
                            if (self.G == 0) {
                                // goto LABEL_641;
                            }
                            v224 = NativeSupport.raw(a1, self, self.G);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_599;
                            }
                            if (v224 != 0) {
                                if (v224.length <= arg0) {
                                    // goto LABEL_624;
                                }
                                v225 = GetPrimitiveArrayCritical(v224, 0);
                                v661 = *(v225 + (4 * ((int)arg0)));
                                ReleasePrimitiveArrayCritical(v224, v225, 2);
                                if (self == 0) {
                                    v215 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_641;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_599;
                                    }
                                }
                                v215 = env;
                                if (self.x == 0) {
                                    // goto LABEL_641;
                                }
                                v228 = NativeSupport.raw(a1, self, self.x);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_599;
                                }
                                if (v228 != 0) {
                                    if (v228.length <= arg0) {
                                        // goto LABEL_624;
                                    }
                                    v229 = GetPrimitiveArrayCritical(v228, 0);
                                    v664 = *(v229 + (4 * ((int)arg0)));
                                    ReleasePrimitiveArrayCritical(v228, v229, 2);
                                    if (self == 0) {
                                        v215 = env;
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_641;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_599;
                                        }
                                    }
                                    v215 = env;
                                    if (self.c == 0) {
                                        // goto LABEL_641;
                                    }
                                    v232 = NativeSupport.raw(a1, self, self.c);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_599;
                                    }
                                    if (v232 != 0) {
                                        if (v232.length > arg0) {
                                            v233 = GetPrimitiveArrayCritical(v232, 0);
                                            v665 = *(v233 + (4 * ((int)arg0)));
                                            ReleasePrimitiveArrayCritical(v232, v233, 2);
                                            if (((int)(NativeSupport.raw(74765, v660))) != 0) {
                                                // label LABEL_275:
                                                v281 = env;
                                                if (Object.class == 0) {
                                                    v622 = NativeSupport.raw(a1);
                                                    // goto LABEL_642;
                                                }
                                                v282 = NativeSupport.raw(a1, 5, Object.class, 0);
                                                if (Integer.class == 0) {
                                                    // goto LABEL_623;
                                                }
                                                if (Integer.class == 0) {
                                                    // goto LABEL_623;
                                                }
                                                if (Integer.valueOf == 0) {
                                                    // goto LABEL_623;
                                                }
                                                v288 = Integer.valueOf();
                                                v282[0] = v288;
                                                v289 = Integer.valueOf();
                                                v282[1] = v289;
                                                v290 = Integer.valueOf();
                                                v282[2] = v290;
                                                if (Long.class == 0) {
                                                    // goto LABEL_623;
                                                }
                                                if (Long.class == 0) {
                                                    // goto LABEL_623;
                                                }
                                                if (Long.valueOf == 0) {
                                                    // goto LABEL_623;
                                                }
                                                v295 = Long.valueOf();
                                                v282[3] = v295;
                                                v296 = Long.valueOf();
                                                v282[4] = v296;
                                                v300 = InternalUtil.invokeSpread();
                                                v302 = v300.longValue();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_654;
                                                }
                                                if (v659 != 0) {
                                                    if (v659.length <= arg0) {
                                                        // label LABEL_652:
                                                        v639 = env;
                                                        if (ArrayIndexOutOfBoundsException.class == 0) {
                                                            v640 = NativeSupport.raw(a1);
                                                            // label LABEL_661:
                                                            v429 = env;
                                                            if ((NativeSupport.raw(a1, v640, IllegalArgumentException.class)) == 0) {
                                                                // label LABEL_602:
                                                                if ((v640 instanceof IllegalArgumentException) == 0) {
                                                                    // goto LABEL_612;
                                                                }
                                                                // label LABEL_309:
                                                                if (((int)(NativeSupport.raw(74770, v660))) == 0) {
                                                                    v325 = Object.lookup();
                                                                    return;
                                                                    v327 = new Class[3];
                                                                    v327[0] = MethodHandles.Lookup.class;
                                                                    v327[1] = String.class;
                                                                    v327[2] = MethodType.class;
                                                                    v334 = MethodType.methodType();
                                                                    return;
                                                                    v325.findStatic();
                                                                    return;
                                                                    v339 = new Class[3];
                                                                    v342 = env;
                                                                    NativeSupport.raw(a1, v339, 0, Object.class);
                                                                    v339[1] = Long.TYPE;
                                                                    v339[2] = Long.TYPE;
                                                                    v350 = MethodType.methodType();
                                                                    v352 = new Object[3];
                                                                    v352[0] = v325;
                                                                    v352[1] = "X";
                                                                    v352[2] = v350;
                                                                    v660 = InternalUtil.invokeMethodHandle();
                                                                    v660 = InternalUtil.spreadOf();
                                                                    v358 = NewGlobalRef(v660);
                                                                    v660 = sub_46EF4360ED20(a1, 74770, v358);
                                                                }
                                                                v311 = new Object[3];
                                                                v311[0] = v640;
                                                                v317 = Long.valueOf();
                                                                v311[1] = v317;
                                                                v318 = Long.valueOf();
                                                                v311[2] = v318;
                                                                v322 = InternalUtil.invokeSpread();
                                                                if (v322 != 0) {
                                                                    // goto LABEL_430;
                                                                }
                                                                // goto LABEL_320;
                                                            }
                                                            // label LABEL_166:
                                                            if (((int)(NativeSupport.raw(74769, v660))) != 0) {
                                                                // goto LABEL_167;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_181;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_181;
                                                            }
                                                            v200 = Object.lookup();
                                                            // goto LABEL_181;
                                                            v399 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_400;
                                                            }
                                                            v400 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                            v399 = env;
                                                            // label LABEL_400:
                                                            v198 = NativeSupport.raw(a1);
                                                            // goto LABEL_182;
                                                            NativeSupport.raw(a1, v400, 2, v403);
                                                            if (methodType == 0) {
                                                                // goto LABEL_181;
                                                            }
                                                            v407 = Object.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_181;
                                                            }
                                                            // goto LABEL_181;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_181;
                                                            }
                                                            v409 = env;
                                                            if (self.findStatic == 0) {
                                                                v198 = NativeSupport.raw(a1);
                                                                // goto LABEL_182;
                                                            }
                                                            v648 = NativeSupport.raw(a1, "c");
                                                            v200.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_181;
                                                            }
                                                            v414 = env;
                                                            v415 = NativeSupport.raw(a1, 3, Class.class, 0, v648, v407);
                                                            v414 = env;
                                                            NativeSupport.raw(a1, v415, 0, Object.class);
                                                            if (Long.class == 0) {
                                                                // goto LABEL_399;
                                                            }
                                                            v420 = env;
                                                            if (Long.TYPE == 0) {
                                                                v427 = NativeSupport.raw(a1);
                                                                // goto LABEL_592;
                                                            }
                                                            v422 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                            v415[1] = v422;
                                                            v415[2] = Long.TYPE;
                                                            // label LABEL_399:
                                                            // label LABEL_592:
                                                            v202 = v427 instanceof IllegalArgumentException;
                                                            // goto LABEL_184;
                                                            v414 = env;
                                                            v602 = NativeSupport.raw(a1, 3, Object.class, 0, v415);
                                                            v602[0] = v200;
                                                            v602[1] = "X";
                                                            v602[2] = v426;
                                                            v660 = InternalUtil.invokeMethodHandle();
                                                            v660 = InternalUtil.spreadOf();
                                                            v608 = NewGlobalRef(v660);
                                                            v660 = sub_46EF4360ED20(a1, 74769, v608);
                                                            // label LABEL_167:
                                                            v183 = env;
                                                            if (Object.class != 0) {
                                                                v184 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                                v184[0] = v427;
                                                                v190 = Long.valueOf();
                                                                v184[1] = v190;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_181;
                                                                }
                                                                v191 = Long.valueOf();
                                                                v184[2] = v191;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_181;
                                                                }
                                                                v195 = InternalUtil.invokeSpread();
                                                                v197 = env;
                                                                if (NativeSupport.hasException()) {
                                                                    v198 = NativeSupport.raw(a1);
                                                                    // label LABEL_182:
                                                                    v161 = env;
                                                                    if (IllegalArgumentException.class == 0) {
                                                                        // goto LABEL_562;
                                                                    }
                                                                    v202 = NativeSupport.raw(a1, v198, IllegalArgumentException.class);
                                                                    // goto LABEL_184;
                                                                }
                                                                if ((NativeSupport.raw(a1)) == 0) {
                                                                    if (v195 != 0) {
                                                                        Throw(v195);
                                                                    } else {
                                                                        v446 = env;
                                                                        if (NullPointerException.class == 0) {
                                                                            v198 = NativeSupport.raw(a1);
                                                                            // goto LABEL_182;
                                                                        }
                                                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                    }
                                                                }
                                                                // label LABEL_181:
                                                                v198 = NativeSupport.exceptionOccurred();
                                                                // goto LABEL_182;
                                                                v308 = NativeSupport.exceptionOccurred();
                                                            } else {
                                                                v308 = NativeSupport.raw(a1);
                                                            }
                                                            v161 = env;
                                                            if (IllegalArgumentException.class == 0) {
                                                                // goto LABEL_562;
                                                            }
                                                            if ((NativeSupport.raw(a1, v308, IllegalArgumentException.class)) == 0) {
                                                                // goto LABEL_612;
                                                            }
                                                            // goto LABEL_309;
                                                            // goto LABEL_399;
                                                            v427 = NativeSupport.raw(a1);
                                                            // goto LABEL_592;
                                                            // label LABEL_429:
                                                            v322 = NativeSupport.exceptionOccurred();
                                                            // goto LABEL_430;
                                                            // goto LABEL_664;
                                                        }
                                                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                                                        // label LABEL_654:
                                                        v640 = NativeSupport.exceptionOccurred();
                                                        // goto LABEL_661;
                                                    }
                                                    SetLongArrayRegion(v659, (int)arg0, 1, v302);
                                                    if (self == 0) {
                                                        v305 = env;
                                                        if (NullPointerException.class == 0) {
                                                            // goto LABEL_655;
                                                        }
                                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_654;
                                                        }
                                                    }
                                                    if (Mc.class == 0) {
                                                        // label LABEL_651:
                                                        v637 = NativeSupport.exceptionOccurred();
                                                        // label LABEL_656:
                                                        v429 = env;
                                                        if (IllegalArgumentException.class == 0) {
                                                            // goto LABEL_664;
                                                        }
                                                        if ((NativeSupport.raw(a1, v637, IllegalArgumentException.class)) != 0) {
                                                            // goto LABEL_166;
                                                        }
                                                        // goto LABEL_644;
                                                    }
                                                    v305 = env;
                                                    if (self.Q == 0) {
                                                        // label LABEL_655:
                                                        v637 = NativeSupport.raw(a1);
                                                        // goto LABEL_656;
                                                    }
                                                    v307 = NativeSupport.raw(a1, self, self.Q);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_654;
                                                    }
                                                    if (v307 != 0) {
                                                        if (v307.length > arg0) {
                                                            NativeSupport.setIntArrayRegion(v307, (int)arg0, 1, arg0);
                                                            // label LABEL_39:
                                                            if (self == 0) {
                                                                v436 = env;
                                                                if (NullPointerException.class == 0) {
                                                                    v156 = NativeSupport.raw(a1);
                                                                    v161 = env;
                                                                    if (IllegalArgumentException.class == 0) {
                                                                        // goto LABEL_562;
                                                                    }
                                                                    if ((NativeSupport.raw(a1, v156, IllegalArgumentException.class)) == 0) {
                                                                        // goto LABEL_612;
                                                                    }
                                                                    // label LABEL_500:
                                                                    if (((int)(NativeSupport.raw(74772, v660))) != 0) {
                                                                        // goto LABEL_501;
                                                                    }
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    if (lookup == 0) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    v521 = Object.lookup();
                                                                    // goto LABEL_515;
                                                                    v572 = env;
                                                                    v573 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                    v572 = env;
                                                                    NativeSupport.raw(a1, v573, 0, MethodHandles.Lookup.class);
                                                                    v572 = env;
                                                                    NativeSupport.raw(a1, v573, 1, String.class);
                                                                    v572 = env;
                                                                    NativeSupport.raw(a1, v573, 2, MethodType.class);
                                                                    if (MethodType.methodType == 0) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    v580 = MethodType.methodType();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    // goto LABEL_515;
                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    v582 = env;
                                                                    if (self.findStatic == 0) {
                                                                        v519 = NativeSupport.raw(a1);
                                                                        // goto LABEL_516;
                                                                    }
                                                                    v652 = NativeSupport.raw(a1, "c");
                                                                    v521.findStatic();
                                                                    if (NativeSupport.hasException()) {
                                                                        // label LABEL_515:
                                                                        v519 = NativeSupport.exceptionOccurred();
                                                                        // goto LABEL_516;
                                                                    }
                                                                    if (IllegalArgumentException.class == 0) {
                                                                        v620 = NativeSupport.exceptionOccurred();
                                                                        Throw(v620);
                                                                        return;
                                                                    }
                                                                    v587 = env;
                                                                    v588 = NativeSupport.raw(a1, 3, Class.class, 0, v652, v580);
                                                                    v587 = env;
                                                                    NativeSupport.raw(a1, v588, 0, Object.class);
                                                                    if (Long.class == 0) {
                                                                        // label LABEL_582:
                                                                        v600 = NativeSupport.exceptionOccurred();
                                                                        // goto LABEL_636;
                                                                    }
                                                                    v593 = env;
                                                                    if (Long.TYPE == 0) {
                                                                        v600 = NativeSupport.raw(a1);
                                                                        // goto LABEL_636;
                                                                    }
                                                                    v595 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                    v588[1] = v595;
                                                                    v588[2] = Long.TYPE;
                                                                    if (MethodType.class == 0) {
                                                                        // goto LABEL_582;
                                                                    }
                                                                    v599 = MethodType.methodType();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_582;
                                                                    }
                                                                    v587 = env;
                                                                    v625 = NativeSupport.raw(a1, 3, Object.class, 0, v588);
                                                                    v625[0] = v521;
                                                                    v625[1] = "X";
                                                                    v625[2] = v599;
                                                                    v660 = InternalUtil.invokeMethodHandle();
                                                                    v660 = InternalUtil.spreadOf();
                                                                    v631 = NewGlobalRef(v660);
                                                                    v660 = sub_46EF4360ED20(a1, 74772, v631);
                                                                    // label LABEL_501:
                                                                    v504 = env;
                                                                    v505 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                                    v505[0] = v156;
                                                                    if (Long.class == 0) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    if (Long.class == 0) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    if (Long.valueOf == 0) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    v511 = Long.valueOf();
                                                                    v505[1] = v511;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    v512 = Long.valueOf();
                                                                    v505[2] = v512;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    if (InternalUtil.class == 0) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    if (InternalUtil.class == 0) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    if (InternalUtil.invokeSpread == 0) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    v516 = InternalUtil.invokeSpread();
                                                                    v518 = env;
                                                                    if (NativeSupport.hasException()) {
                                                                        v519 = NativeSupport.raw(a1);
                                                                        // goto LABEL_516;
                                                                    }
                                                                    if ((NativeSupport.raw(a1)) != 0) {
                                                                        // goto LABEL_515;
                                                                    }
                                                                    if (v516 != 0) {
                                                                        Throw(v516);
                                                                        // goto LABEL_515;
                                                                    }
                                                                    v618 = env;
                                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                    // goto LABEL_515;
                                                                    v519 = NativeSupport.raw(a1);
                                                                    // label LABEL_516:
                                                                    v158 = env;
                                                                    if ((NativeSupport.raw(a1, v519, IllegalArgumentException.class)) != 0) {
                                                                        // goto LABEL_518;
                                                                    }
                                                                    // label LABEL_612:
                                                                    Throw(v519);
                                                                    return;
                                                                    // label LABEL_611:
                                                                    NativeSupport.raw(a1);
                                                                    // goto LABEL_612;
                                                                    v156 = NativeSupport.raw(a1);
                                                                    v161 = env;
                                                                    if ((NativeSupport.raw(a1, v156, IllegalArgumentException.class)) == 0) {
                                                                        // goto LABEL_612;
                                                                    }
                                                                    // label LABEL_518:
                                                                    if (((int)(NativeSupport.raw(74775, v660))) == 0) {
                                                                        v536 = Object.lookup();
                                                                        return;
                                                                        v538 = new Class[3];
                                                                        v538[0] = MethodHandles.Lookup.class;
                                                                        v538[1] = String.class;
                                                                        v538[2] = MethodType.class;
                                                                        v545 = MethodType.methodType();
                                                                        return;
                                                                        v536.findStatic();
                                                                        return;
                                                                        v550 = new Class[3];
                                                                        v553 = env;
                                                                        NativeSupport.raw(a1, v550, 0, Object.class);
                                                                        v550[1] = Long.TYPE;
                                                                        v550[2] = Long.TYPE;
                                                                        v561 = MethodType.methodType();
                                                                        v563 = new Object[3];
                                                                        v563[0] = v536;
                                                                        v563[1] = "X";
                                                                        v563[2] = v561;
                                                                        v660 = InternalUtil.invokeMethodHandle();
                                                                        v660 = InternalUtil.spreadOf();
                                                                        v569 = NewGlobalRef(v660);
                                                                        v660 = sub_46EF4360ED20(a1, 74775, v569);
                                                                    }
                                                                    v524 = new Object[3];
                                                                    v524[0] = v156;
                                                                    v530 = Long.valueOf();
                                                                    v524[1] = v530;
                                                                    v531 = Long.valueOf();
                                                                    v524[2] = v531;
                                                                    v322 = InternalUtil.invokeSpread();
                                                                    if (v322 == 0) {
                                                                        // label LABEL_322:
                                                                        return;
                                                                    }
                                                                    // label LABEL_430:
                                                                    Throw(v322);
                                                                    return;
                                                                    // label LABEL_562:
                                                                    NativeSupport.raw(a1);
                                                                    // goto LABEL_612;
                                                                    // goto LABEL_582;
                                                                    v600 = NativeSupport.raw(a1);
                                                                    // label LABEL_636:
                                                                    if ((v600 instanceof v550) == 0) {
                                                                        // goto LABEL_612;
                                                                    }
                                                                    // goto LABEL_518;
                                                                    v519 = NativeSupport.raw(a1);
                                                                    // goto LABEL_516;
                                                                }
                                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_435;
                                                                }
                                                            }
                                                            if (Mc.class == 0) {
                                                                // goto LABEL_435;
                                                            }
                                                            v42 = env;
                                                            if (self.k == 0) {
                                                                // goto LABEL_497;
                                                            }
                                                            v43 = NativeSupport.raw(a1, self, self.k);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_435;
                                                            }
                                                            if (v43 != 0) {
                                                                if (v43.length <= arg0) {
                                                                    // label LABEL_432:
                                                                    // label LABEL_433:
                                                                    v42 = env;
                                                                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                                                                    // goto LABEL_435;
                                                                    // goto LABEL_497;
                                                                }
                                                                NativeSupport.setIntArrayRegion(v43, (int)arg0, 1, arg4);
                                                                if (self == 0) {
                                                                    v42 = env;
                                                                    if (NullPointerException.class == 0) {
                                                                        // goto LABEL_497;
                                                                    }
                                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_435;
                                                                    }
                                                                }
                                                                v42 = env;
                                                                if (self.X == 0) {
                                                                    // label LABEL_497:
                                                                    v444 = NativeSupport.raw(a1);
                                                                    // goto LABEL_498;
                                                                }
                                                                v45 = NativeSupport.raw(a1, self, self.X);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_435;
                                                                }
                                                                if (v45 != 0) {
                                                                    if (v45.length > arg0) {
                                                                        NativeSupport.setIntArrayRegion(v45, (int)arg0, 1, arg5);
                                                                        if (((int)(NativeSupport.raw(74771, v660))) != 0) {
                                                                            // goto LABEL_51;
                                                                        }
                                                                        // label LABEL_435:
                                                                        v444 = NativeSupport.exceptionOccurred();
                                                                        // label LABEL_498:
                                                                        v158 = env;
                                                                        if (IllegalArgumentException.class == 0) {
                                                                            // goto LABEL_611;
                                                                        }
                                                                        if ((NativeSupport.raw(a1, v444, IllegalArgumentException.class)) == 0) {
                                                                            // goto LABEL_612;
                                                                        }
                                                                        // goto LABEL_500;
                                                                        v47 = env;
                                                                        if (Class.class == 0) {
                                                                            // goto LABEL_593;
                                                                        }
                                                                        v469 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                        v47 = env;
                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                            // goto LABEL_593;
                                                                        }
                                                                        NativeSupport.raw(a1, v469, 0, MethodHandles.Lookup.class);
                                                                        v47 = env;
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_593;
                                                                        }
                                                                        NativeSupport.raw(a1, v469, 1, String.class);
                                                                        v47 = env;
                                                                        if (MethodType.class == 0) {
                                                                            // goto LABEL_593;
                                                                        }
                                                                        NativeSupport.raw(a1, v469, 2, MethodType.class);
                                                                        if (MethodType.methodType == 0) {
                                                                            // goto LABEL_435;
                                                                        }
                                                                        v476 = MethodType.methodType();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_435;
                                                                        }
                                                                        // goto LABEL_435;
                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                            // goto LABEL_435;
                                                                        }
                                                                        v478 = env;
                                                                        if (self.findStatic == 0) {
                                                                            v444 = NativeSupport.raw(a1);
                                                                            // goto LABEL_498;
                                                                        }
                                                                        NativeSupport.raw(a1, "c");
                                                                        v659 = v467.findStatic();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_435;
                                                                        }
                                                                        if (Boolean.class == 0) {
                                                                            // goto LABEL_435;
                                                                        }
                                                                        v42 = env;
                                                                        v661 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                                                        v47 = env;
                                                                        if (Class.class == 0) {
                                                                            // goto LABEL_593;
                                                                        }
                                                                        v485 = NativeSupport.raw(a1, 2, Class.class, 0);
                                                                        if (Long.class == 0) {
                                                                            // goto LABEL_435;
                                                                        }
                                                                        v42 = env;
                                                                        v490 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                        v485[0] = v490;
                                                                        v485[1] = Long.TYPE;
                                                                        v493 = MethodType.methodType();
                                                                        v47 = env;
                                                                        if (Object.class == 0) {
                                                                            // goto LABEL_593;
                                                                        }
                                                                        v495 = NativeSupport.raw(a1, 3, Object.class, 0, v485, v476);
                                                                        v495[0] = v467;
                                                                        v495[1] = "X";
                                                                        v495[2] = v493;
                                                                        v660 = InternalUtil.invokeMethodHandle();
                                                                        v660 = InternalUtil.spreadOf();
                                                                        v501 = NewGlobalRef(v660);
                                                                        v660 = sub_46EF4360ED20(a1, 74771, v501);
                                                                        // label LABEL_51:
                                                                        v47 = env;
                                                                        v48 = NativeSupport.raw(a1, 2, Object.class, 0);
                                                                        v54 = Long.valueOf();
                                                                        v48[0] = v54;
                                                                        v55 = Long.valueOf();
                                                                        v48[1] = v55;
                                                                        v59 = InternalUtil.invokeSpread();
                                                                        v61 = v59.booleanValue();
                                                                        if (v61 == 0) {
                                                                            return;
                                                                        }
                                                                        LOBYTE(v659) = v28 == 0;
                                                                        if (((int)(NativeSupport.raw(74777, v660))) == 0) {
                                                                            v63 = Object.lookup();
                                                                            return;
                                                                            v65 = new Class[3];
                                                                            v65[0] = MethodHandles.Lookup.class;
                                                                            v65[1] = String.class;
                                                                            v65[2] = MethodType.class;
                                                                            v72 = MethodType.methodType();
                                                                            return;
                                                                            v661 = v63.findStatic();
                                                                            v80 = new Class[3];
                                                                            v80[0] = Boolean.TYPE;
                                                                            v80[1] = Long.TYPE;
                                                                            v80[2] = Long.TYPE;
                                                                            v92 = MethodType.methodType();
                                                                            v94 = new Object[3];
                                                                            v94[0] = v63;
                                                                            v94[1] = "X";
                                                                            v94[2] = v92;
                                                                            v660 = InternalUtil.invokeMethodHandle();
                                                                            v660 = InternalUtil.spreadOf();
                                                                            v100 = NewGlobalRef(v660);
                                                                            v660 = sub_46EF4360ED20(a1, 74777, v100);
                                                                        }
                                                                        v102 = new Object[3];
                                                                        v106 = Boolean.valueOf();
                                                                        v102[0] = v106;
                                                                        v111 = Long.valueOf();
                                                                        v102[1] = v111;
                                                                        v112 = Long.valueOf();
                                                                        v102[2] = v112;
                                                                        InternalUtil.invokeSpread();
                                                                        return;
                                                                        // goto LABEL_435;
                                                                        // label LABEL_593:
                                                                        v444 = NativeSupport.raw(a1);
                                                                        // goto LABEL_498;
                                                                        // goto LABEL_435;
                                                                        // goto LABEL_497;
                                                                    }
                                                                    // goto LABEL_432;
                                                                }
                                                            }
                                                            // goto LABEL_433;
                                                        }
                                                        // goto LABEL_652;
                                                    }
                                                }
                                                v305 = env;
                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                // goto LABEL_651;
                                                // goto LABEL_655;
                                                // goto LABEL_623;
                                                // goto LABEL_599;
                                                // label LABEL_623:
                                                v622 = NativeSupport.exceptionOccurred();
                                                // label LABEL_642:
                                                v429 = env;
                                                if (IllegalArgumentException.class == 0) {
                                                    // goto LABEL_664;
                                                }
                                                if ((NativeSupport.raw(a1, v622, IllegalArgumentException.class)) != 0) {
                                                    // goto LABEL_166;
                                                }
                                                // label LABEL_644:
                                                v202 = v622 instanceof IllegalArgumentException;
                                                // label LABEL_184:
                                                if (v202 == 0) {
                                                    // goto LABEL_612;
                                                }
                                                // goto LABEL_309;
                                                // label LABEL_599:
                                                v611 = NativeSupport.exceptionOccurred();
                                                // goto LABEL_600;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_599;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_599;
                                            }
                                            v663 = Object.lookup();
                                            // goto LABEL_599;
                                            v236 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_646;
                                            }
                                            v237 = NativeSupport.raw(a1, 3, Class.class, 0);
                                            v236 = env;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_646;
                                            }
                                            NativeSupport.raw(a1, v237, 0, MethodHandles.Lookup.class);
                                            v236 = env;
                                            if (String.class == 0) {
                                                // goto LABEL_646;
                                            }
                                            NativeSupport.raw(a1, v237, 1, String.class);
                                            v236 = env;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_646;
                                            }
                                            NativeSupport.raw(a1, v237, 2, MethodType.class);
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_599;
                                            }
                                            v243 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_599;
                                            }
                                            if (Mc.class == 0) {
                                                // goto LABEL_599;
                                            }
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_599;
                                            }
                                            v247 = env;
                                            if (self.findStatic == 0) {
                                                v611 = NativeSupport.raw(a1);
                                                // label LABEL_600:
                                                v429 = env;
                                                if ((NativeSupport.raw(a1, v611, IllegalArgumentException.class)) == 0) {
                                                    // goto LABEL_602;
                                                }
                                                // goto LABEL_166;
                                                // label LABEL_664:
                                                NativeSupport.raw(a1);
                                                // goto LABEL_612;
                                            }
                                            NativeSupport.raw(a1, "c");
                                            v663 = v663.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_599;
                                            }
                                            if (Long.class == 0) {
                                                // goto LABEL_599;
                                            }
                                            v253 = env;
                                            v672 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v236 = env;
                                            if (Class.class == 0) {
                                                // label LABEL_646:
                                                v611 = NativeSupport.raw(a1);
                                                // goto LABEL_600;
                                            }
                                            v255 = NativeSupport.raw(a1, 5, Class.class, 0);
                                            if (Integer.class == 0) {
                                                // goto LABEL_599;
                                            }
                                            v253 = env;
                                            v260 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                            v255[0] = v260;
                                            v255[1] = Integer.TYPE;
                                            v255[2] = Integer.TYPE;
                                            if (Long.class == 0) {
                                                // goto LABEL_599;
                                            }
                                            v253 = env;
                                            v268 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v255[3] = v268;
                                            v255[4] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_599;
                                            }
                                            v271 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_599;
                                            }
                                            v236 = env;
                                            v273 = NativeSupport.raw(a1, 3, Object.class, 0, v255, v243);
                                            v273[0] = v663;
                                            v273[1] = "X";
                                            v273[2] = v271;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_599;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_599;
                                            }
                                            v660 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_599;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_599;
                                            }
                                            v660 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_599;
                                            }
                                            v279 = NewGlobalRef(v660);
                                            v660 = sub_46EF4360ED20(a1, 74765, v279);
                                            // goto LABEL_275;
                                            // goto LABEL_646;
                                            // label LABEL_627:
                                            v611 = NativeSupport.raw(a1);
                                            // goto LABEL_600;
                                        }
                                        // label LABEL_624:
                                        v253 = env;
                                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                                        // goto LABEL_599;
                                        // goto LABEL_627;
                                    }
                                }
                            }
                            // goto LABEL_621;
                            // label LABEL_641:
                            v622 = NativeSupport.raw(a1);
                            // goto LABEL_642;
                        }
                        // goto LABEL_465;
                        v465 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_607;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_465:
                        v465 = env;
                        v35 = NativeSupport.raw(a1, self, self.Q);
                        // label LABEL_29:
                        if (self == 0) {
                        }
                        if (self.Q != 0) {
                            if ((arg1 < 0) || (self.Q.length <= arg1)) {
                                // label LABEL_410:
                                // label LABEL_411:
                                // goto LABEL_322;
                            }
                            v39 = GetPrimitiveArrayCritical(self.Q, 0);
                            v40 = *(v39 + (4 * ((int)arg1)));
                            ReleasePrimitiveArrayCritical(self.Q, v39, 2);
                            if (v35 != 0) {
                                if (v35.length > arg0) {
                                    NativeSupport.setIntArrayRegion(v35, (int)arg0, 1, v40);
                                    // goto LABEL_39;
                                }
                                // goto LABEL_410;
                            }
                        }
                        // goto LABEL_411;
                        // goto LABEL_606;
                        // label LABEL_607:
                        v615 = NativeSupport.raw(a1);
                        // goto LABEL_608;
                        // label LABEL_606:
                        v615 = NativeSupport.exceptionOccurred();
                        // label LABEL_608:
                        v158 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_611;
                        }
                        if ((NativeSupport.raw(a1, v615, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_612;
                        }
                        // goto LABEL_309;
                    }
                    // label LABEL_374:
                    v205 = env;
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    // goto LABEL_376;
                    // label LABEL_442:
                    v394 = NativeSupport.raw(a1);
                    // label LABEL_443:
                    v429 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_664;
                    }
                    if ((NativeSupport.raw(a1, v394, IllegalArgumentException.class)) == 0) {
                        v450 = env;
                        // goto LABEL_446;
                    }
                    // label LABEL_148:
                    if (((int)(NativeSupport.raw(74763, v660))) != 0) {
                        // goto LABEL_149;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_163;
                    }
                    if (lookup == 0) {
                        // goto LABEL_163;
                    }
                    v180 = Object.lookup();
                    // goto LABEL_163;
                    v360 = env;
                    if (Class.class == 0) {
                        // goto LABEL_377;
                    }
                    v361 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v360 = env;
                    // label LABEL_377:
                    v178 = NativeSupport.raw(a1);
                    // goto LABEL_164;
                    NativeSupport.raw(a1, v361, 2, v364);
                    if (methodType == 0) {
                        // goto LABEL_163;
                    }
                    v368 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_163;
                    }
                    // goto LABEL_163;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_163;
                    }
                    v370 = env;
                    if (self.findStatic == 0) {
                        v178 = NativeSupport.raw(a1);
                        // goto LABEL_164;
                    }
                    v646 = NativeSupport.raw(a1, "c");
                    v180.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_163;
                    }
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_429;
                    }
                    v375 = env;
                    v376 = NativeSupport.raw(a1, 3, Class.class, 0, v646, v368);
                    v375 = env;
                    NativeSupport.raw(a1, v376, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_369;
                    }
                    v381 = env;
                    if (Long.TYPE == 0) {
                        v388 = NativeSupport.raw(a1);
                        // goto LABEL_462;
                    }
                    v383 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v376[1] = v383;
                    v376[2] = Long.TYPE;
                    // label LABEL_369:
                    // label LABEL_462:
                    v450 = env;
                    // label LABEL_446:
                    if ((NativeSupport.raw(a1, v388, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_612;
                    }
                    // goto LABEL_166;
                    v375 = env;
                    v456 = NativeSupport.raw(a1, 3, Object.class, 0, v376);
                    v456[0] = v180;
                    v456[1] = "X";
                    v456[2] = v387;
                    v660 = InternalUtil.invokeMethodHandle();
                    v660 = InternalUtil.spreadOf();
                    v462 = NewGlobalRef(v660);
                    v660 = sub_46EF4360ED20(a1, 74763, v462);
                    // label LABEL_149:
                    v163 = env;
                    if (Object.class == 0) {
                        v156 = NativeSupport.raw(a1);
                        v161 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_562;
                        }
                        if ((NativeSupport.raw(a1, v156, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_612;
                        }
                        // goto LABEL_166;
                    }
                    v164 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v164[0] = v156;
                    v170 = Long.valueOf();
                    v164[1] = v170;
                    v171 = Long.valueOf();
                    v164[2] = v171;
                    v175 = InternalUtil.invokeSpread();
                    v177 = env;
                    if (NativeSupport.hasException()) {
                        v178 = NativeSupport.raw(a1);
                        // label LABEL_164:
                        v161 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_562;
                        }
                        if ((NativeSupport.raw(a1, v178, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_612;
                        }
                        // goto LABEL_166;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v175 != 0) {
                            Throw(v175);
                        } else {
                            v439 = env;
                            if (NullPointerException.class == 0) {
                                v178 = NativeSupport.raw(a1);
                                // goto LABEL_164;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_163:
                    v178 = NativeSupport.exceptionOccurred();
                    // goto LABEL_164;
                    // goto LABEL_369;
                    v388 = NativeSupport.raw(a1);
                    // goto LABEL_462;
                }
                // label LABEL_373:
                // goto LABEL_374;
                // goto LABEL_380;
                // label LABEL_376:
                v394 = NativeSupport.exceptionOccurred();
                // goto LABEL_443;
            }
        }
        v396 = env;
        if (ArrayIndexOutOfBoundsException.class == 0) {
            v397 = NativeSupport.raw(a1);
            // goto LABEL_402;
        }
        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
        // goto LABEL_380;
        // label LABEL_141:
        v156 = NativeSupport.exceptionOccurred();
        v158 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_611;
        }
        if ((NativeSupport.raw(a1, v156, IllegalArgumentException.class)) == 0) {
            // goto LABEL_612;
        }
        // goto LABEL_148;
        // label LABEL_144:
        v159 = NativeSupport.raw(a1);
        // label LABEL_146:
        v161 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_562;
        }
        if ((NativeSupport.raw(a1, v159, IllegalArgumentException.class)) == 0) {
            // goto LABEL_612;
        }
        // goto LABEL_148;
    }

    // native EA: 0x46ef3bf20350  (()V)
    // lift confidence: medium
    public void K() {
            long v10;
            long v15;
            long v16;
            long v21;
            long v25;
            long v29;
            long v33;
            int v35;
            long v39;
            long v41;
            long v47;
            long v55;
            long v58;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v85;
            long v94;
            long v102;
            long v104;
            long v108;
            long v116;

        if (((int)(NativeSupport.raw(74757, v116))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v47 = MethodType.methodType();
            return;
            v39.findStatic();
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, Object.class);
            v55[1] = Long.TYPE;
            v55[2] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v39;
            v69[1] = "r";
            v69[2] = v67;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(a1, 74757, v75);
        }
        v10 = new Object[3];
        v10[0] = self.U;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(74758, v116))) == 0) {
            v77 = Object.lookup();
            return;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v85 = MethodType.methodType();
            return;
            v77.findStatic();
            v94 = new Class[2];
            v94[0] = Integer.TYPE;
            v94[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v77;
            v104[1] = "u";
            v104[2] = v102;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(a1, 74758, v108);
        }
        v21 = new Object[2];
        v25 = Integer.valueOf();
        v21[0] = v25;
        v29 = Long.valueOf();
        v21[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = v33.intValue();
        self.n = v35;
    }

    // native EA: 0x46ef3bf21750  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void t(Object[] arg0) {
            byte v11;
            byte v18;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            boolean v39;
            int v41;
            int v42;
            long v138;
            long v140;
            long v143;
            long v148;
            long v155;
            long v161;
            long v164;
            long v166;
            long v172;
            long v174;
            long v175;
            long v176;
            long v178;
            long v181;
            long v182;
            long v188;
            long v189;
            long v193;
            byte v195;
            long v197;
            long v198;
            int v199;
            long v202;
            long v205;
            long v209;
            long v211;
            long v216;
            long v217;
            long v222;
            long v224;
            long v227;
            long v228;
            long v230;
            long v232;
            long v237;
            long v238;
            long v242;
            long v244;
            long v246;
            long v253;
            long v258;
            long v267;
            long v269;
            long v275;
            long v282;
            long v286;
            long v292;
            long v297;
            long v302;
            long v303;
            long v304;
            long v306;

        v304 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_204;
        }
        v303 = arg0[1].intValue();
        v304 = 0;
        if (arg0 == 0) {
            // goto LABEL_204;
        }
        if ((((int)v304) >= arg0.length) || (((int)v304) < 0)) {
            // goto LABEL_205;
        }
        v303 = arg0[v304];
        v18 = v303 instanceof Long;
        if (v18 == 0) {
            // label LABEL_205:
            return;
        }
        if (v303 == 0) {
            // label LABEL_204:
            // goto LABEL_205;
        }
        v303 = v303.longValue();
        v25 = Mc.a ^ v303;
        if (((int)(NativeSupport.raw(74760, v306))) == 0) {
            v138 = Object.lookup();
            return;
            v140 = new Class[3];
            v143 = env;
            NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
            v140[1] = String.class;
            v140[2] = MethodType.class;
            v148 = MethodType.methodType();
            v138.findStatic();
            v155 = new Class[2];
            v161 = GetStaticObjectField(Long.class);
            v155[0] = v161;
            v155[1] = Long.TYPE;
            v164 = MethodType.methodType();
            v166 = new Object[3];
            v166[0] = v138;
            v166[1] = "X";
            v166[2] = v164;
            v306 = InternalUtil.invokeMethodHandle();
            v306 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v306);
            v306 = sub_46EF4360ED20(a1, 74760, v172);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v302 = (int)(v37.booleanValue());
        v39 = ((int)v302) == 0;
        v302 = v303;
        if (v39) {
            // goto LABEL_48;
        }
        if (self == 0) {
            v174 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_343;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_239:
                v175 = NativeSupport.exceptionOccurred();
                // goto LABEL_240;
            }
        }
        if (Mc.class == 0) {
            // goto LABEL_239;
        }
        if (self.G == 0) {
            // goto LABEL_239;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        if (v25 < 2) {
            v41 = -(v25 != 1);
        }
        v304 = v41;
        if (v25 < 2) {
            // goto LABEL_45;
        }
        if (self.G == 0) {
            v174 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_239;
            // label LABEL_343:
            v175 = NativeSupport.raw(a1);
            // label LABEL_240:
            v178 = env;
            if (IllegalArgumentException.class != 0) {
                if ((NativeSupport.raw(a1, v175, IllegalArgumentException.class)) == 0) {
                    v195 = v175 instanceof IllegalArgumentException;
                    // label LABEL_295:
                    if (v195 != 0) {
                        // label LABEL_297:
                        if (((int)(NativeSupport.raw(74762, v306))) == 0) {
                            v244 = Object.lookup();
                            return;
                            v246 = new Class[3];
                            v246[0] = MethodHandles.Lookup.class;
                            v246[1] = String.class;
                            v246[2] = MethodType.class;
                            v253 = MethodType.methodType();
                            return;
                            v244.findStatic();
                            return;
                            v258 = new Class[3];
                            v258[0] = Object.class;
                            v258[1] = Long.TYPE;
                            v258[2] = Long.TYPE;
                            v267 = MethodType.methodType();
                            v269 = new Object[3];
                            v269[0] = v244;
                            v269[1] = "X";
                            v269[2] = v267;
                            v306 = InternalUtil.invokeMethodHandle();
                            v306 = InternalUtil.spreadOf();
                            v275 = NewGlobalRef(v306);
                            v306 = sub_46EF4360ED20(a1, 74762, v275);
                        }
                        v232 = new Object[3];
                        v232[0] = v175;
                        v237 = Long.valueOf();
                        v232[1] = v237;
                        v238 = Long.valueOf();
                        v232[2] = v238;
                        v242 = InternalUtil.invokeSpread();
                        if (v242 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_339;
                    }
                    // label LABEL_338:
                    Throw(v175);
                    return;
                }
                if (((int)(NativeSupport.raw(74761, v306))) != 0) {
                    // label LABEL_243:
                    v181 = env;
                    v182 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v182[0] = v175;
                    v188 = Long.valueOf();
                    v182[1] = v188;
                    v189 = Long.valueOf();
                    v182[2] = v189;
                    v193 = InternalUtil.invokeSpread();
                    if (v193 != 0) {
                        Throw();
                    } else {
                        v282 = env;
                        if (NullPointerException.class == 0) {
                            v198 = NativeSupport.raw(a1);
                            // goto LABEL_293;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_265;
                    // goto LABEL_292;
                }
                // label LABEL_265:
                v198 = NativeSupport.exceptionOccurred();
                // label LABEL_293:
                v230 = env;
                if (IllegalArgumentException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_338;
                }
                v195 = NativeSupport.raw(a1, v198, IllegalArgumentException.class);
                // goto LABEL_295;
                v181 = env;
                if (Class.class == 0) {
                    // goto LABEL_292;
                }
                v202 = NativeSupport.raw(a1, 3, Class.class, 0);
                v181 = env;
                // label LABEL_292:
                v198 = NativeSupport.raw(a1);
                // goto LABEL_293;
                NativeSupport.raw(a1, v202, 2, v205);
                if (methodType == 0) {
                    // goto LABEL_265;
                }
                v209 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
                // goto LABEL_265;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_265;
                }
                v211 = env;
                if (self.findStatic == 0) {
                    v198 = NativeSupport.raw(a1);
                    // goto LABEL_293;
                }
                v297 = NativeSupport.raw(a1, "c");
                v197.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
                v216 = env;
                v217 = NativeSupport.raw(a1, 3, Class.class, 0, v297, v209);
                v216 = env;
                NativeSupport.raw(a1, v217, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_291;
                }
                v222 = env;
                if (Long.TYPE == 0) {
                    v228 = NativeSupport.raw(a1);
                    // goto LABEL_373;
                }
                v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v217[1] = v224;
                v217[2] = Long.TYPE;
                // label LABEL_291:
                // label LABEL_373:
                if ((v228 instanceof IllegalArgumentException) == 0) {
                    Throw(v228);
                    return;
                }
                // goto LABEL_297;
                v216 = env;
                v286 = NativeSupport.raw(a1, 3, Object.class, 0, v217);
                v286[0] = v197;
                v286[1] = "X";
                v286[2] = v227;
                v306 = InternalUtil.invokeMethodHandle();
                v306 = InternalUtil.spreadOf();
                v292 = NewGlobalRef(v306);
                v306 = sub_46EF4360ED20(a1, 74761, v292);
                // goto LABEL_243;
                // goto LABEL_291;
                v228 = NativeSupport.raw(a1);
                // goto LABEL_373;
                v176 = NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_338;
        }
        v199 = jni_558(a1);
        if (((int)v228) <= v199) {
            return;
        }
        v302 = v303;
        if (self == 0) {
        }
        // label LABEL_45:
        if (self.G == 0) {
            // label LABEL_339:
            return;
        }
        v42 = jni_558(a1);
        v304 = 2;
        v303 = 2 * v42;
        v302 = NativeSupport.raw(a1, (int)v302);
        // label LABEL_48:
        v304 = v302;
        v303 = Arrays.copyOf(self.G);
        if (self == 0) {
        }
        self.G = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.x);
        if (self == 0) {
        }
        self.x = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.c);
        if (self == 0) {
        }
        self.c = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.D);
        if (self == 0) {
        }
        self.D = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.y);
        if (self == 0) {
        }
        self.y = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.O);
        if (self == 0) {
        }
        self.O = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.N);
        if (self == 0) {
        }
        self.N = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.k);
        if (self == 0) {
        }
        self.k = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.Q);
        if (self == 0) {
        }
        self.Q = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.I);
        if (self == 0) {
        }
        self.I = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.s);
        if (self == 0) {
        }
        self.s = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.X);
        if (self == 0) {
        }
        self.X = v303;
        v304 = v302;
        v303 = Arrays.copyOf(self.M);
        // label LABEL_202:
        self.M = v303;
        return;
        // goto LABEL_202;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bf25370  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bf25380  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3bf25b10  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1D09;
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
        if (Mc.class == 0) {
            // goto LABEL_186;
        }
        if (Mc.d == 0) {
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
        if (Mc.d == 0) {
            // goto LABEL_183;
        }
        v129 = Mc.d.get(v9);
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
        if (Mc.class == 0) {
            // goto LABEL_23;
        }
        if (Mc.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Mc.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Mc.class, Mc.e);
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
        if (((int)(NativeSupport.raw(74764, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 74764, v84);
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
        if (((int)(NativeSupport.raw(74766, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 74766, v108);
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
                    v129 = NativeSupport.raw(a1, Mc.class, Mc.e);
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
                                    if (Mc.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Mc.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(74768, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 74768, v112);
                                    }
                                    if (Mc.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Mc.b[0].getBytes(v106);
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
                                    v129 = Mc.a(v129);
                                    if (Mc.d == 0) {
                                        break;
                                    }
                                    v129 = Mc.d.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(74767, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x63004D002F0061);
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
                v30 = sub_46EF4360ED20(a1, 74767, v58);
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

    // native EA: 0x46ef3bf27810  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3bf27910  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Mc.a(v67);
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

    // native EA: 0x46ef3bf28450  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Mc.class == 0) {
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
        if (Mc.class == 0) {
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
        if (((int)(NativeSupport.raw(74773, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 74773, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(74774, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 74774, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(74776, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 74776, v82);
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
            super.<init>(v89, Mc.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3bf29600  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x77BD;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Mc.i == 0) {
            // goto LABEL_206;
        }
        v158 = Mc.i.get(v9);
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
        if (Mc.h == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Mc.h.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Mc.h, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Mc.h, v40, 2);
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
        if (Mc.j == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Mc.j.get(v158);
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
            if (((int)(NativeSupport.raw(74778, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 74778, v119);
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
            if (((int)(NativeSupport.raw(74779, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 74779, v125);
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
                        if (((int)(NativeSupport.raw(74783, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x63004D002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 74783, v155);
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
            if (Mc.class == 0) {
                // goto LABEL_185;
            }
            if (Mc.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Mc.j == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Mc.class, Mc.j);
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
        if (Mc.i == 0) {
            // goto LABEL_206;
        }
        v158 = Mc.i.putIfAbsent(v9);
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

    // native EA: 0x46ef3bf2b8e0  ((IJIIJ)I)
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

    // native EA: 0x46ef3bf2b9b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Mc.b(v73);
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

    // native EA: 0x46ef3bf2c5b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Mc.class == 0) {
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
        if (((int)(NativeSupport.raw(74780, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 74780, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(74781, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 74781, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(74782, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 74782, v86);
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

    // native EA: 0x46ef3bf2d820  ((JJ)I)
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
        if (Mc.class == 0) {
            // goto LABEL_138;
        }
        if (Mc.m == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Mc.m == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Mc.m.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Mc.m[0] != 0) {
            // goto LABEL_7;
        }
        if (Mc.class == 0) {
            // goto LABEL_138;
        }
        if (Mc.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Mc.l == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Mc.l.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Mc.l[0] != 0) && ((Mc.l[0] instanceof String) != 0)) {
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
                    v62 = ((-18) + ((v5 >> 35) & 0x7F)) + ((((-18) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Mc.l[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Mc.l[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Mc.l[0].toCharArray();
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
                        if (Mc.class == 0) {
                            break;
                        }
                        if (Mc.m == 0) {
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
                        if (Mc.m == 0) {
                            // goto LABEL_135;
                        }
                        Mc.m[(int)v6] = v50;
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

    // native EA: 0x46ef3bf2e6e0  (()V)
    // lift confidence: low
    private static void a() {
            long v43;
            long v45;
            long v47;
            long v49;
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
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            Object[] v215 = new Object[3];
            Object[] v217 = new Object[3];
            Object[] v219 = new Object[4];
            Object[] v221 = new Object[4];
            Object[] v223 = new Object[5];
            Object[] v226 = new Object[5];
            Object[] v229 = new Object[8];
            Object[] v232 = new Object[8];
            Object[] v235 = new Object[8];
            Object[] v238 = new Object[4];
            Object[] v239 = new Object[4];
            Object[] v240 = new Object[7];
            Object[] v242 = new Object[8];
            Object[] v244 = new Object[8];
            Object[] v246 = new Object[6];
            Object[] v247 = new Object[6];
            Object[] v248 = new Object[11];
            Object[] v250 = new Object[14];
            Object[] v252 = new Object[14];

        if (((int)(NativeSupport.raw(74784, v176))) != 0) {
            if (Mc.l == 0) {
                // goto LABEL_73;
            }
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x42005500340029);
            v176 = v47.intern();
            v49 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(env, 74784, v49);
            if (Mc.l == 0) {
                // goto LABEL_73;
            }
        }
        Mc.l[0] = v176;
        Mc.l[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(74785, v175))) != 0) {
            if (Mc.m == 0) {
                // goto LABEL_73;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v175 = v51.intern();
            v53 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(env, 74785, v53);
            if (Mc.m == 0) {
                // goto LABEL_73;
            }
        }
        Mc.m[1] = v175;
        if (((int)(NativeSupport.raw(74786, v174))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x780046006F0037);
            v174 = v54.intern();
            v56 = NewGlobalRef(v174);
            v174 = sub_46EF4360ED20(env, 74786, v56);
        }
        Mc.l[2] = v174;
        if (((int)(NativeSupport.raw(74787, v173))) != 0) {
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
            v57 = NativeSupport.newString(stack);
            v173 = v57.intern();
            v59 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(env, 74787, v59);
        }
        Mc.l[3] = v173;
        if (((int)(NativeSupport.raw(74788, v172))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x23006F0045000A);
            v172 = v60.intern();
            v62 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(env, 74788, v62);
        }
        Mc.l[4] = v172;
        Mc.l[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(74789, v171))) != 0) {
            if (Mc.m == 0) {
                // goto LABEL_73;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v171 = v63.intern();
            v65 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(env, 74789, v65);
            if (Mc.m == 0) {
                // goto LABEL_73;
            }
        }
        Mc.m[5] = v171;
        if (((int)(NativeSupport.raw(74790, v170))) != 0) {
        } else {
            __rdtsc();
            v66 = NativeSupport.newString(&0x600032002D0014);
            v170 = v66.intern();
            v68 = NewGlobalRef(v170);
            v170 = sub_46EF4360ED20(env, 74790, v68);
        }
        Mc.l[6] = v170;
        if (((int)(NativeSupport.raw(74791, v169))) != 0) {
        } else {
            __rdtsc();
            v69 = NativeSupport.newString(&0x2F007100110009);
            v169 = v69.intern();
            v71 = NewGlobalRef(v169);
            v169 = sub_46EF4360ED20(env, 74791, v71);
        }
        Mc.l[7] = v169;
        Mc.l[8] = Integer.TYPE;
        if (((int)(NativeSupport.raw(74792, v168))) != 0) {
            if (Mc.m != 0) {
                // label LABEL_52:
                Mc.m[8] = v168;
                Mc.l[9] = Long.TYPE;
                if (((int)(NativeSupport.raw(74793, v167))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v167 = v43.intern();
                    v45 = NewGlobalRef(v167);
                    v167 = sub_46EF4360ED20(env, 74793, v45);
                }
                if (Mc.m != 0) {
                    Mc.m[9] = v167;
                    if (((int)(NativeSupport.raw(74794, v166))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        v75 = NativeSupport.newString(&0x10004E004B0018);
                        v166 = v75.intern();
                        v77 = NewGlobalRef(v166);
                        v166 = sub_46EF4360ED20(env, 74794, v77);
                    }
                    Mc.l[10] = v166;
                    Mc.l[11] = Double.TYPE;
                    if (((int)(NativeSupport.raw(74795, v165))) == 0) {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v86 = NativeSupport.newString(stack);
                        v165 = v86.intern();
                        v88 = NewGlobalRef(v165);
                        v165 = sub_46EF4360ED20(env, 74795, v88);
                    }
                    if (Mc.m != 0) {
                        Mc.m[11] = v165;
                        if (((int)(NativeSupport.raw(74796, v164))) != 0) {
                        } else {
                            __rdtsc();
                            v90 = NativeSupport.newString(&0x7E003D0040002E);
                            v164 = v90.intern();
                            v92 = NewGlobalRef(v164);
                            v164 = sub_46EF4360ED20(env, 74796, v92);
                        }
                        Mc.l[12] = v164;
                        if (((int)(NativeSupport.raw(74797, v163))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v94 = NativeSupport.newString(&0x72003F00520043);
                            v163 = v94.intern();
                            v96 = NewGlobalRef(v163);
                            v163 = sub_46EF4360ED20(env, 74797, v96);
                        }
                        Mc.l[13] = v163;
                        if (((int)(NativeSupport.raw(74798, v162))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v98 = NativeSupport.newString(stack);
                            v162 = v98.intern();
                            v100 = NewGlobalRef(v162);
                            v162 = sub_46EF4360ED20(env, 74798, v100);
                        }
                        Mc.l[14] = v162;
                        if (((int)(NativeSupport.raw(74799, v161))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v102 = NativeSupport.newString(stack);
                            v161 = v102.intern();
                            v104 = NewGlobalRef(v161);
                            v161 = sub_46EF4360ED20(env, 74799, v104);
                        }
                        Mc.l[15] = v161;
                        if (((int)(NativeSupport.raw(74800, v160))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v106 = NativeSupport.newString(stack);
                            v160 = v106.intern();
                            v108 = NewGlobalRef(v160);
                            v160 = sub_46EF4360ED20(env, 74800, v108);
                        }
                        Mc.l[16] = v160;
                        if (((int)(NativeSupport.raw(74801, v159))) != 0) {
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
                            v110 = NativeSupport.newString(stack);
                            v159 = v110.intern();
                            v112 = NewGlobalRef(v159);
                            v159 = sub_46EF4360ED20(env, 74801, v112);
                        }
                        Mc.l[17] = v159;
                        if (((int)(NativeSupport.raw(74802, v158))) != 0) {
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
                            v114 = NativeSupport.newString(stack);
                            v158 = v114.intern();
                            v116 = NewGlobalRef(v158);
                            v158 = sub_46EF4360ED20(env, 74802, v116);
                        }
                        Mc.l[18] = v158;
                        if (((int)(NativeSupport.raw(74803, v157))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v118 = NativeSupport.newString(stack);
                            v157 = v118.intern();
                            v120 = NewGlobalRef(v157);
                            v157 = sub_46EF4360ED20(env, 74803, v120);
                        }
                        Mc.l[19] = v157;
                        if (((int)(NativeSupport.raw(74804, v156))) != 0) {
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
                            v122 = NativeSupport.newString(stack);
                            v156 = v122.intern();
                            v124 = NewGlobalRef(v156);
                            v156 = sub_46EF4360ED20(env, 74804, v124);
                        }
                        Mc.l[20] = v156;
                        if (((int)(NativeSupport.raw(74805, v155))) != 0) {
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
                            v126 = NativeSupport.newString(stack);
                            v155 = v126.intern();
                            v128 = NewGlobalRef(v155);
                            v155 = sub_46EF4360ED20(env, 74805, v128);
                        }
                        Mc.l[21] = v155;
                        if (((int)(NativeSupport.raw(74806, v154))) != 0) {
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
                            v154 = v130.intern();
                            v132 = NewGlobalRef(v154);
                            v154 = sub_46EF4360ED20(env, 74806, v132);
                        }
                        Mc.l[22] = v154;
                        if (((int)(NativeSupport.raw(74807, v153))) != 0) {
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
                            v134 = NativeSupport.newString(stack);
                            v153 = v134.intern();
                            v136 = NewGlobalRef(v153);
                            v153 = sub_46EF4360ED20(env, 74807, v136);
                        }
                        Mc.l[23] = v153;
                        if (((int)(NativeSupport.raw(74808, v152))) != 0) {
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
                            v138 = NativeSupport.newString(stack);
                            v152 = v138.intern();
                            v140 = NewGlobalRef(v152);
                            v152 = sub_46EF4360ED20(env, 74808, v140);
                        }
                        Mc.l[24] = v152;
                        if (((int)(NativeSupport.raw(74809, v151))) != 0) {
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
                            v142 = NativeSupport.newString(stack);
                            v151 = v142.intern();
                            v144 = NewGlobalRef(v151);
                            v151 = sub_46EF4360ED20(env, 74809, v144);
                        }
                        Mc.l[25] = v151;
                        if (((int)(NativeSupport.raw(74811, v150))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v146 = NativeSupport.newString(stack);
                            v150 = v146.intern();
                            v148 = NewGlobalRef(v150);
                            v150 = sub_46EF4360ED20(env, 74811, v148);
                        }
                        Mc.l[26] = v150;
                        return;
                    }
                }
                // label LABEL_74:
                return;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v72 = NativeSupport.newString(stack);
            v168 = v72.intern();
            v74 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(env, 74792, v74);
            if (Mc.m != 0) {
                // goto LABEL_52;
            }
        }
        // label LABEL_73:
        // goto LABEL_74;
    }

    // native EA: 0x46ef3bf319d0  ((JJ)Ljava/lang/Class;)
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

        v53 = Mc.a(arg0);
        v54 = v53;
        if (Mc.l == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Mc.l.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Mc.l[0] == 0) || (v15 = Mc.l[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Mc.l[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Mc.class == 0) {
            // goto LABEL_41;
        }
        if (Mc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Mc.m == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Mc.class, Mc.m);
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
        if (Mc.class == 0) {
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
        if (Mc.class == 0) {
            // goto LABEL_41;
        }
        if (Mc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Mc.class, Mc.l);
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

    // native EA: 0x46ef3bf321b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bf32630  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Mc.class == 0) {
            // goto LABEL_4;
        }
        if (Mc.a == 0) {
            // goto LABEL_4;
        }
        v30 = Mc.a(arg0);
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
                if (Mc.class == 0) {
                    // goto LABEL_4;
                }
                if (Mc.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Mc.b(v30);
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

    private static Field c(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3bf32a10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bf33190  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Mc.class == 0) {
            // goto LABEL_4;
        }
        if (Mc.a == 0) {
            // goto LABEL_4;
        }
        v37 = Mc.a(arg0);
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
                if (Mc.class == 0) {
                    // goto LABEL_4;
                }
                if (Mc.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Mc.b(v37);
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

    private static Method d(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3bf335f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 227)) > 0xD) || (, !(_bittest(&8209, (int)(v139 + 29))))) {
            if (((int)v139) != 101) {
                if (Mc.class == 0) {
                    // goto LABEL_19;
                }
                if (Mc.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Mc.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Mc.class, Mc.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Mc.l == 0) {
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
                v139 = NativeSupport.raw(a1, Mc.class, Mc.l);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Mc.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Mc.class, Mc.a, arg4);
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
                                    if (v139 == 88) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 114) {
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
        if (Mc.class == 0) {
            // goto LABEL_19;
        }
        if (Mc.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Mc.class, Mc.c, arg4);
        v20 = env;
        if (Mc.l == 0) {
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
        v139 = NativeSupport.raw(a1, Mc.class, Mc.l);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Mc.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Mc.class, Mc.a, arg4);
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
                            case 101:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 227:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 240:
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
        if (((int)(NativeSupport.raw(74810, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 74810, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(74812, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 74812, v111);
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
        if (((int)(NativeSupport.raw(74813, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 74813, v114);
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

    // native EA: 0x46ef3bf35400  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Mc.a(arg0);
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

    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3bf35a80  (()V)
    // lift confidence: low
    private static void _0d9147c7d3efb493d9fc86f6f00ca5d5() {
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
            int v56;
            long v63;
            long v70;
            long v72;
            long v73;
            long v75;
            int v79;
            int v81;
            long v82;
            long v85;
            long v86;
            long v88;
            int v101;
            long v111;
            long v118;
            long v123;
            long v124;
            long v126;
            long v131;
            long v132;
            long v134;
            long v138;
            long v141;
            int v142;
            long v150;
            int v151;
            int v154;
            long v162;
            long v167;
            long v169;
            long v170;
            long v172;
            int v181;
            long v184;
            long v185;
            long v187;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            int v211;
            int v213;
            long v215;
            int v216;
            long v218;
            int v219;
            long v221;
            int v222;
            long v224;
            int v225;
            int v227;
            int v231;
            long v232;
            int v233;
            long v234;
            int v235;
            long v236;
            int v237;
            long v238;
            int v239;
            long v240;
            int v241;
            long v242;
            int v243;
            long v244;
            int v245;
            long v246;
            int v254;
            int v261;
            int v262;
            long v271;
            long v276;
            long v278;
            long v280;
            long v287;
            long v296;
            long v303;
            long v305;
            long v311;
            long v313;
            long v317;
            long v321;
            long v325;
            long v331;
            long v333;
            long v340;
            long v349;
            long v356;
            long v358;
            long v364;
            long v366;
            long v370;
            long v374;
            long v378;
            long v389;
            long v390;
            long v393;
            long v401;
            long v402;
            long v403;
            long v404;
            long v408;
            long v410;
            long v423;
            long v425;
            long v426;
            long v427;
            long v429;
            long v430;
            long v431;
            long v432;
            long v433;
            long v434;
            long v435;
            long v436;
            int v485;
            int v488;
            Object[] v489 = new Object[2];
            Object[] v491 = new Object[2];
            Object[] v493 = new Object[4];
            Object[] v495 = new Object[4];
            Object[] v496 = new Object[6];
            Object[] v497 = new Object[22];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v401 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v401 == 0) {
            // goto LABEL_409;
        }
        v401 = v401.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ij == 0) {
            // goto LABEL_4;
        }
        v401 = odd.Ij(v401);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mc.class == 0) {
            // goto LABEL_4;
        }
        if (Mc.a == 0) {
            // goto LABEL_4;
        }
        Mc.a = v401;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v401 = 27;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v401 = new Object[(int)v401];
        if (v401 == 0) {
            // goto LABEL_4;
        }
        if (Mc.l == 0) {
            // goto LABEL_4;
        }
        Mc.l = v401;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v401 = 27;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v401 = new String[(int)v401];
        if (v401 == 0) {
            // goto LABEL_4;
        }
        if (Mc.m == 0) {
            // goto LABEL_4;
        }
        Mc.m = v401;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mc.a == 0) {
            // goto LABEL_4;
        }
        Mc.a();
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
        v403.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_409;
        }
        super.<init>(v403);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mc.class == 0) {
            // goto LABEL_4;
        }
        if (Mc.e == 0) {
            // goto LABEL_4;
        }
        Mc.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mc.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = Mc.a ^ 0x20C780F348E2;
        if (((int)(NativeSupport.raw(74814, v436))) != 0) {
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
            v436 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v436);
            v30 = sub_46EF4360ED20(a1, 74814, v49);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v401 = Cipher.getInstance(v30);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v402 = (int)(((int)(v401 >>> 32)) >>> 32);
        v402 = 2;
        if (((int)(NativeSupport.raw(74815, v435))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v435 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v435);
            v35 = sub_46EF4360ED20(a1, 74815, v52);
        }
        v403.m256i_i64[0] = v35;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v403.m256i_i64[0] = SecretKeyFactory.getInstance(v403);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v403.m256i_i32[2] = 8;
        v39 = new byte[8];
        v403.m256i_i64[1] = v39;
        if (v39 == 0) {
            // goto LABEL_4;
        }
        v403.m256i_i64[2] = v39;
        v403.m256i_i32[6] = 0;
        v426 = HIBYTE(Mc.a);
        v425 = SHIBYTE(Mc.a);
        v404 = (int)(SHIBYTE(Mc.a));
        if ((v403.m256i_i32[6] >= v39.length) || (v403.m256i_i32[6] < 0)) {
            // goto LABEL_290;
        }
        NativeSupport.setByteArrayRegion(v39, v403.m256i_u32[6], 1, v404);
        do {
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v403.m256i_i32[6] = 1;
            v404 = (int)((byte)(((long)(v29 << 8)) >> 56));
            if (v403.m256i_i64[1] == 0) {
                // goto LABEL_409;
            }
            v56 = v403.m256i_i64[1].length;
            if ((v403.m256i_i32[6] >= v56) || (v403.m256i_i32[6] < 0)) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v403.m256i_i64[1], v403.m256i_u32[6], 1, v404);
            if (0 >= 0xFF) {
                v488 = *v403.m256i_i8;
                *v403.m256i_i8 = v488;
            } else {
                v54 = 0 + 1;
            }
            v403.m256i_i32[4] = ++v44;
            v403.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v403.m256i_i64[2] = new DESKeySpec();
        if (v403.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v403.m256i_u64[2]) = *(v403.m256i_u64[1]);
        v403.m256i_i64[1] = v403.m256i_i64[3];
        v403.m256i_i64[2] = v403.m256i_i64[3];
        v403.m256i_i64[3] = v403.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v403.m256i_i64[2] == 0) {
            // goto LABEL_409;
        }
        super.<init>(v403.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v403.m256i_i64[0] == 0) {
            // goto LABEL_409;
        }
        v403.m256i_i64[0] = v403.m256i_i64[0].generateSecret(v403.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v63 = new IvParameterSpec();
        v403.m256i_i64[1] = v63;
        if (v63 == 0) {
            // goto LABEL_4;
        }
        v403.m256i_i64[2] = v63;
        v403.m256i_i32[6] = 8;
        v403.m256i_i64[3] = new byte[8];
        if (v403.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v403.m256i_i64[2] == 0) {
            // goto LABEL_409;
        }
        super.<init>(v403.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v401 == 0) {
            // goto LABEL_409;
        }
        v401.init(v402);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v401 = 3;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v70 = new String[(int)v401];
        if (v70 == 0) {
            // goto LABEL_4;
        }
        v401 = 0;
        if (((int)(NativeSupport.raw(74816, v434))) != 0) {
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
            v73 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v434 = v73.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v75 = NewGlobalRef(v434);
            v72 = sub_46EF4360ED20(a1, 74816, v75);
        }
        v401 = sub_46EF4360F510(a1, v72);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        while (1) {
            v410 = v54;
            v427 = 0;
            v81 = (-1) + 1;
            v402 = (-1) + 1;
            v82 = (int)(((int)(v402 >>> 32)) >>> 32);
            v403.m256i_i32[2] = 16;
            v82 = (16 + (-1)) + 1;
            v403.m256i_i64[0] = v82;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v72 == 0) {
                // goto LABEL_409;
            }
            v401 = v72.substring(v402);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v402 = -1;
            if (((int)(NativeSupport.raw(74817, v433))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v433 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v433);
                v85 = sub_46EF4360ED20(a1, 74817, v88);
            }
            v403.m256i_i64[0] = v85;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v401 == 0) {
                // goto LABEL_409;
            }
            v402 = v401.getBytes(v403);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v403.m256i_i64[0] = v402;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v401 == 0) {
                // goto LABEL_409;
            }
            v402 = v401.doFinal(v403);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Mc.class == 0) {
                // goto LABEL_4;
            }
            if (Mc.a == 0) {
                // goto LABEL_4;
            }
            v402 = Mc.a(v402);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v402 == 0) {
                // goto LABEL_409;
            }
            v402 = v402.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v410) < 0xFF) {
                v101 = v410 + 1;
        }
            v410 = 0;
            v403.m256i_i32[0] = v427;
            v403.m256i_i64[0] = v402;
            if (v70 == 0) {
                // goto LABEL_409;
            }
            v70[(int)v427] = v402;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v401 = 16 + v81;
            v402 = __PAIR64__((int)(v401 >>> 32), v401);
            if ((16 + v81) >= v401) {
                break;
            }
            v402 = 16 + v81;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.charAt == 0) {
                // goto LABEL_4;
            }
            if (v72 == 0) {
                // goto LABEL_409;
            }
            v401 = v72.charAt(v402);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v410) == 255) {
            } else {
                v54 = v410 + 1;
            }
            v79 = v427 + 1;
        }
        if (Mc.class == 0) {
            // goto LABEL_4;
        }
        if (Mc.b == 0) {
            // goto LABEL_4;
        }
        Mc.b = v70;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ConcurrentHashMap.class == 0) {
            // goto LABEL_4;
        }
        v111 = new ConcurrentHashMap();
        if (v111 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v111 == 0) {
            // goto LABEL_409;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mc.class == 0) {
            // goto LABEL_4;
        }
        if (Mc.d == 0) {
            // goto LABEL_4;
        }
        Mc.d = v111;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v118 = new HashMap();
        if (v118 == 0) {
            // goto LABEL_4;
        }
        v403.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v118 == 0) {
            // goto LABEL_409;
        }
        super.<init>(v403);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Mc.class == 0) {
            // goto LABEL_4;
        }
        if (Mc.j == 0) {
            // goto LABEL_4;
        }
        Mc.j = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(74818, v432))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v124 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v432 = v124.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v126 = NewGlobalRef(v432);
            v123 = sub_46EF4360ED20(a1, 74818, v126);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v401 = Cipher.getInstance(v123);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v402 = (int)(((int)(v401 >>> 32)) >>> 32);
        v402 = 2;
        if (((int)(NativeSupport.raw(74819, v431))) != 0) {
        } else {
            __rdtsc();
            v132 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v431 = v132.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v134 = NewGlobalRef(v431);
            v131 = sub_46EF4360ED20(a1, 74819, v134);
        }
        v403.m256i_i64[0] = v131;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v403.m256i_i64[0] = SecretKeyFactory.getInstance(v403);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v403.m256i_i32[2] = 8;
        v138 = new byte[8];
        v403.m256i_i64[1] = v138;
        if (v138 == 0) {
            // goto LABEL_4;
        }
        v403.m256i_i64[2] = v138;
        v403.m256i_i32[6] = 0;
        v404 = __PAIR64__((int)(v426 >>> 32), v425);
        if ((v403.m256i_i32[6] >= v138.length) || (v403.m256i_i32[6] < 0)) {
            // label LABEL_290:
            // goto LABEL_410;
        }
        NativeSupport.setByteArrayRegion(v138, v403.m256i_u32[6], 1, v404);
        do {
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v408 = 1;
            v403.m256i_i32[6] = 1;
            v150 = ((long)(v29 << 8)) >> 56;
            v404 = (int)(((int)(v150 >>> 32)) >>> 32);
            v404 = (byte)v150;
            if (v403.m256i_i64[1] == 0) {
                // goto LABEL_409;
            }
            v151 = v403.m256i_i64[1].length;
            if ((v403.m256i_i32[6] >= v151) || (v403.m256i_i32[6] < 0)) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v403.m256i_i64[1], v403.m256i_u32[6], 1, v404);
            if (v410 >= 0xFF) {
                v485 = *v403.m256i_i8;
                *v403.m256i_i8 = v485;
            } else {
                v154 = v410 + 1;
            }
            v142 = v408 + 1;
            v403.m256i_i32[4] = v408 + 1;
            v403.m256i_i32[6] = 8;
            v141 = 8 + 8;
            v410 = v154;
        } while (v141 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v403.m256i_i64[2] = new DESKeySpec();
        if (v403.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v403.m256i_u64[2]) = *(v403.m256i_u64[1]);
        v403.m256i_i64[1] = v403.m256i_i64[3];
        v403.m256i_i64[2] = v403.m256i_i64[3];
        v403.m256i_i64[3] = v403.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v403.m256i_i64[2] == 0) {
            // goto LABEL_409;
        }
        super.<init>(v403.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v403.m256i_i64[0] == 0) {
            // goto LABEL_409;
        }
        v403.m256i_i64[0] = v403.m256i_i64[0].generateSecret(v403.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v162 = new IvParameterSpec();
        v403.m256i_i64[1] = v162;
        if (v162 == 0) {
            // goto LABEL_4;
        }
        v403.m256i_i64[2] = v162;
        v403.m256i_i32[6] = 8;
        v403.m256i_i64[3] = new byte[8];
        if (v403.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v403.m256i_i64[2] == 0) {
            // goto LABEL_409;
        }
        super.<init>(v403.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v401 == 0) {
            // label LABEL_409:
            // label LABEL_410:
            // goto LABEL_4;
        }
        v401.init(v402);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v401 = 2;
        v167 = new long[2];
        if (v167 == 0) {
            // goto LABEL_4;
        }
        v401 = 0;
        if (((int)(NativeSupport.raw(74820, v430))) != 0) {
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
            v430 = v170.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v172 = NewGlobalRef(v430);
            v169 = sub_46EF4360ED20(a1, 74820, v172);
        }
        v401 = sub_46EF4360F510(a1, v169);
        v402 = 0;
        v403.m256i_i32[0] = 8;
        do {
            v426 = 0;
            v427 = v410;
            v425 = 8;
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v169 == 0) {
                // goto LABEL_409;
            }
            v401 = v169.substring(v402);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(74821, v429))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v185 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v429 = v185.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v187 = NewGlobalRef(v429);
                v184 = sub_46EF4360ED20(a1, 74821, v187);
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v401 == 0) {
                // goto LABEL_409;
            }
            v401 = v401.getBytes(v184);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v402 = v426;
            v403.m256i_i64[0] = v401;
            v403.m256i_i32[2] = 0;
            if (v401 == 0) {
                // goto LABEL_409;
            }
            if (v403.m256i_i32[2] >= v401.length) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[2] < 0) {
                // goto LABEL_290;
            }
            v191 = GetPrimitiveArrayCritical(v401, 0);
            v403.m256i_i32[0] = *(v191 + v403.m256i_i32[2]);
            ReleasePrimitiveArrayCritical(v401, v191, 2);
            v403.m256i_i64[0] = ((long)v403.m256i_u32[0]) << 56;
            v403.m256i_i64[1] = v401;
            v403.m256i_i32[4] = 1;
            if (v403.m256i_i32[4] >= v401.length) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v193 = GetPrimitiveArrayCritical(v401, 0);
            v403.m256i_i32[2] = *(v193 + v403.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v401, v193, 2);
            v403.m256i_i64[2] = 2;
            v403.m256i_i64[0] = ((long)v403.m256i_u8[8]) << 48;
            v403.m256i_i64[1] = v401;
            if (v403.m256i_i32[4] >= v401.length) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v195 = GetPrimitiveArrayCritical(v401, 0);
            v403.m256i_i32[2] = *(v195 + v403.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v401, v195, 2);
            v403.m256i_i64[2] = 3;
            v403.m256i_i64[0] = ((long)v403.m256i_u8[8]) << 40;
            v403.m256i_i64[1] = v401;
            if (v403.m256i_i32[4] >= v401.length) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v197 = GetPrimitiveArrayCritical(v401, 0);
            v403.m256i_i32[2] = *(v197 + v403.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v401, v197, 2);
            v403.m256i_i64[2] = 4;
            v403.m256i_i64[0] = ((long)v403.m256i_u8[8]) << 32;
            v403.m256i_i64[1] = v401;
            if (v403.m256i_i32[4] >= v401.length) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v199 = GetPrimitiveArrayCritical(v401, 0);
            v403.m256i_i32[2] = *(v199 + v403.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v401, v199, 2);
            v403.m256i_i64[2] = 5;
            v403.m256i_i64[0] = (int)(v403.m256i_i32[2] << 24);
            v403.m256i_i64[1] = v401;
            if (v403.m256i_i32[4] >= v401.length) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v201 = GetPrimitiveArrayCritical(v401, 0);
            v403.m256i_i32[2] = *(v201 + v403.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v401, v201, 2);
            v403.m256i_i64[2] = 6;
            v403.m256i_i64[0] = v403.m256i_u8[8] << 16;
            v403.m256i_i64[1] = v401;
            if (v403.m256i_i32[4] >= v401.length) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v203 = GetPrimitiveArrayCritical(v401, 0);
            v403.m256i_i32[2] = *(v203 + v403.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v401, v203, 2);
            v403.m256i_i64[2] = 7;
            v403.m256i_i64[0] = (int)(v403.m256i_i16[4] << 8);
            v403.m256i_i64[1] = v401;
            if ((v403.m256i_i32[4] >= v401.length) || (v403.m256i_i32[4] < 0)) {
                // goto LABEL_290;
            }
            v205 = GetPrimitiveArrayCritical(v401, 0);
            v403.m256i_i32[2] = *(v205 + v403.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v401, v205, 2);
            v403.m256i_i64[0] = v403.m256i_u8[8];
            v403.m256i_i64[1] = 0xFFFFFFFF;
            *(v403.m256i_u64[1]) = *v403.m256i_i8;
            v403.m256i_i64[0] = v403.m256i_i64[2];
            v403.m256i_i32[2] = 8;
            v207 = new byte[8];
            v403.m256i_i64[1] = v207;
            if (v207 == 0) {
                // goto LABEL_4;
            }
            v403.m256i_i64[2] = v207;
            v403.m256i_i32[6] = 0;
            v404 = (int)(SHIBYTE(v403.m256i_u64[1]));
            if (v403.m256i_i32[6] >= v207.length) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v207, v403.m256i_u32[6], 1, v404);
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v403.m256i_i32[6] = 1;
            v404 = (int)(SBYTE6(v403.m256i_u64[1]));
            v211 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v211) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v403.m256i_i64[1], v403.m256i_u32[6], 1, v404);
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v403.m256i_i32[6] = 2;
            v404 = (int)(SBYTE5(v403.m256i_u64[1]));
            v213 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v213) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v403.m256i_i64[1], v403.m256i_u32[6], 1, v404);
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v403.m256i_i32[6] = 3;
            v215 = (int)(v403.m256i_u64[1] >>> 32);
            v215 = SBYTE4(v403.m256i_u64[1]);
            v216 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v216) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v403.m256i_i64[1], v403.m256i_u32[6], 1, v215);
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v403.m256i_i32[6] = 4;
            v218 = v403.m256i_u64[1] >> 24;
            v218 = SBYTE3(v403.m256i_u64[1]);
            v219 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v219) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v403.m256i_i64[1], v403.m256i_u32[6], 1, v218);
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v403.m256i_i32[6] = 5;
            v221 = v403.m256i_u64[1] >> 16;
            v221 = SBYTE2(v403.m256i_u64[1]);
            v222 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v222) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v403.m256i_i64[1], v403.m256i_u32[6], 1, v221);
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v403.m256i_i32[6] = 6;
            v224 = v403.m256i_u64[1] >> 8;
            v224 = SBYTE1(v403.m256i_u64[1]);
            v225 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v225) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v403.m256i_i64[1], v403.m256i_u32[6], 1, v224);
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v403.m256i_i32[6] = 7;
            v404 = (int)(((int)(v403.m256i_u64[1] >>> 32)) >>> 32);
            v404 = (byte)v403.m256i_u64[1];
            v227 = v403.m256i_i64[1].length;
            if ((v403.m256i_i32[6] >= v227) || (v403.m256i_i32[6] < 0)) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v403.m256i_i64[1], v403.m256i_u32[6], 1, v404);
            v403.m256i_i64[1] = v401;
            v403.m256i_i64[2] = v403.m256i_i64[1];
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v403.m256i_i64[1] == 0) {
                // goto LABEL_409;
            }
            v403.m256i_i64[1] = v403.m256i_i64[1].doFinal(v403.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v403.m256i_i32[4] = 0;
            if (v403.m256i_i64[1] == 0) {
                // goto LABEL_409;
            }
            v231 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[4] >= v231) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v232 = GetPrimitiveArrayCritical(v403.m256i_i64[1], 0);
            v403.m256i_i32[2] = *(v232 + v403.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v403.m256i_i64[1], v232, 2);
            v403.m256i_i64[1] = ((long)v403.m256i_u32[2]) << 56;
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v403.m256i_i32[6] = 1;
            v233 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v233) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v234 = GetPrimitiveArrayCritical(v403.m256i_i64[1], 0);
            v403.m256i_i32[4] = *(v234 + v403.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v403.m256i_i64[1], v234, 2);
            v403.m256i_i64[3] = 2;
            v403.m256i_i64[1] = ((long)v403.m256i_u8[16]) << 48;
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v235 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v235) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v236 = GetPrimitiveArrayCritical(v403.m256i_i64[1], 0);
            v403.m256i_i32[4] = *(v236 + v403.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v403.m256i_i64[1], v236, 2);
            v403.m256i_i64[3] = 3;
            v403.m256i_i64[1] = ((long)v403.m256i_u8[16]) << 40;
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v237 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v237) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v238 = GetPrimitiveArrayCritical(v403.m256i_i64[1], 0);
            v403.m256i_i32[4] = *(v238 + v403.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v403.m256i_i64[1], v238, 2);
            v403.m256i_i64[3] = 4;
            v403.m256i_i64[1] = ((long)v403.m256i_u8[16]) << 32;
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v239 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v239) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v240 = GetPrimitiveArrayCritical(v403.m256i_i64[1], 0);
            v403.m256i_i32[4] = *(v240 + v403.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v403.m256i_i64[1], v240, 2);
            v403.m256i_i64[3] = 5;
            v403.m256i_i64[1] = (int)(v403.m256i_i32[4] << 24);
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v241 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v241) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v242 = GetPrimitiveArrayCritical(v403.m256i_i64[1], 0);
            v403.m256i_i32[4] = *(v242 + v403.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v403.m256i_i64[1], v242, 2);
            v403.m256i_i64[3] = 6;
            v403.m256i_i64[1] = v403.m256i_u8[16] << 16;
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v243 = v403.m256i_i64[1].length;
            if (v403.m256i_i32[6] >= v243) {
                // goto LABEL_290;
            }
            if (v403.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v244 = GetPrimitiveArrayCritical(v403.m256i_i64[1], 0);
            v403.m256i_i32[4] = *(v244 + v403.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v403.m256i_i64[1], v244, 2);
            v403.m256i_i64[3] = 7;
            v403.m256i_i64[1] = (int)(v403.m256i_i16[8] << 8);
            v403.m256i_i64[2] = v403.m256i_i64[1];
            v245 = v403.m256i_i64[1].length;
            if ((v403.m256i_i32[6] >= v245) || (v403.m256i_i32[6] < 0)) {
                // goto LABEL_290;
            }
            v246 = GetPrimitiveArrayCritical(v403.m256i_i64[1], 0);
            v403.m256i_i32[4] = *(v246 + v403.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v403.m256i_i64[1], v246, 2);
            v403.m256i_i64[3] = 255;
            v403.m256i_i64[1] = v403.m256i_u8[16];
            *(v403.m256i_u64[1]) = *v403.m256i_i8;
            v403.m256i_i64[0] = v403.m256i_i64[2];
            if (((int)v427) < 0xFF) {
                v254 = v427 + 1;
        }
            if (v167 == 0) {
                // goto LABEL_409;
            }
            if ((((int)v402) >= v167.length) || (((int)v402) < 0)) {
                // goto LABEL_290;
            }
            SetLongArrayRegion(v167, (int)v402, 1, v403.m256i_i64[0]);
            v401 = v425;
            v402 = v401;
            if (((int)v425) >= v401) {
                break;
            }
            if (0 == 255) {
            } else {
                v261 = 0 + 1;
            }
            v402 = v425;
            v262 = v425 + 8;
            v403.m256i_i32[0] = v425 + 8;
            v181 = v426 + 1;
        } while (String.class != 0);
        Mc.h = v167;
        v271 = new ConcurrentHashMap();
        if (v271 != 0) {
            if (v271 == 0) {
                // goto LABEL_409;
            }
            super.<init>();
            Mc.i = v271;
            v401 = 28122;
            v403.m256i_i64[0] = 0x2E453637BB83CBD4;
            v276 = Mc.a ^ 0x2E4516F03B708336;
            v402 = Mc.a ^ 0x2E4516F03B708336;
            if (((int)(NativeSupport.raw(74822, v423))) == 0) {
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
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v280 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v280[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v280[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v280[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v287 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v278.findStatic();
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
                v296 = new Class[2];
                v296[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v296[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v303 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v305 = new Object[3];
                v305[0] = v278;
                v305[1] = "u";
                v305[2] = v303;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v423 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v423 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v311 = NewGlobalRef(v423);
                v423 = sub_46EF4360ED20(a1, 74822, v311);
            }
            v313 = new Object[2];
            v317 = Integer.valueOf();
            v313[0] = v317;
            v321 = Long.valueOf();
            v313[1] = v321;
            v325 = InternalUtil.invokeSpread();
            v401 = v325.intValue();
            Mc.r = (int)v401;
            v401 = 28122;
            v403.m256i_i64[0] = 0x2E453637BB83CBD4;
            if (((int)(NativeSupport.raw(74823, v423))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v331 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v333 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v333[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v333[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v333[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v340 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v331.findStatic();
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
                v349 = new Class[2];
                v349[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v349[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v356 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v358 = new Object[3];
                v358[0] = v331;
                v358[1] = "u";
                v358[2] = v356;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v423 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v423 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v364 = NewGlobalRef(v423);
                v423 = sub_46EF4360ED20(a1, 74823, v364);
            }
            v366 = new Object[2];
            v370 = Integer.valueOf();
            v366[0] = v370;
            v374 = Long.valueOf();
            v366[1] = v374;
            v378 = InternalUtil.invokeSpread();
            v401 = v378.intValue();
            Mc.g = (int)v401;
            if (Mc.class != 0) {
                v401 = (int)(Mc.class.desiredAssertionStatus());
                v401 = v401 == 0;
                Mc.R = (int)v401;
                // goto LABEL_4;
            } else {
                v389 = env;
                if (NullPointerException.class == 0) {
                    v390 = NativeSupport.raw(a1);
                    // label LABEL_402:
                    v393 = env;
                    if (IllegalArgumentException.class != 0) {
                        if ((NativeSupport.raw(a1, v390, IllegalArgumentException.class)) != 0) {
                            v401 = Mc.a(v390);
                            if (v401 == 0) {
                                // goto LABEL_409;
                            }
                            Throw();
                            // goto LABEL_4;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v390);
                    // goto LABEL_4;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v390 = NativeSupport.exceptionOccurred();
            // goto LABEL_402;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
