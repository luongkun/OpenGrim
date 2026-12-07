package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFN
public class CFN {

    private EnumSet L; // Ljava/util/EnumSet;
    private int Q; // I
    private lo H; // La/lo;
    private int U; // I
    private boolean R; // Z
    private xF j; // La/xF;
    private Object I; // Ljava/lang/Object;
    private static AY[] K; // [La/AY;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public CFN(long arg0, EnumSet arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3742a920  ((I)La/CFN;)
    // lift confidence: high
    public CFN f(int arg0) {
            int v4;

        v4 = NativeSupport.raw(env, 1);
            return self.Q = v4;
    }

    // native EA: 0x46ef3742aa40  (()La/CFN;)
    // lift confidence: high
    public CFN E() {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v27;
            long v34;
            long v43;
            long v50;
            long v52;
            long v58;
            Object[] v62 = new Object[10];

        if (((int)(NativeSupport.raw(90397, stack))) == 0) {
            v25 = Object.lookup();
            return null;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v43 = new Class[2];
            v43[0] = Integer.TYPE;
            v43[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v25;
            v52[1] = "a";
            v52[2] = v50;
            v58 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.Q = v22;
    }

    // native EA: 0x46ef3742b570  ((La/lo;)La/CFN;)
    // lift confidence: medium
    public CFN V(lo arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v29;
            long v37;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v62;
            long v64;

        if (((int)(NativeSupport.raw(90399, v62))) == 0) {
            v26 = Object.lookup();
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v37 = MethodType.methodType();
            v64 = v26.findStatic();
            return null;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v26;
            v52[1] = "r";
            v52[2] = v50;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(env, 90399, v58);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        self.H = arg0;
    }

    // native EA: 0x46ef3742bfb0  ((I)La/CFN;)
    // lift confidence: medium
    public CFN J(int arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v27;
            long v35;
            long v39;
            long v45;
            long v48;
            long v50;
            long v56;
            long v60;
            long v62;

        if (((int)(NativeSupport.raw(90403, v60))) == 0) {
            v24 = Object.lookup();
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v35 = MethodType.methodType();
            v62 = v24.findStatic();
            return null;
            v39 = new Class[2];
            v45 = GetStaticObjectField(Long.class);
            v39[0] = v45;
            v39[1] = Long.TYPE;
            v48 = MethodType.methodType();
            v50 = new Object[3];
            v50[0] = v24;
            v50[1] = "r";
            v50[2] = v48;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 90403, v56);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (arg0 >= 0) {
        }
        if (v20 == 0) {
        }
        self.U = arg0;
    }

    // native EA: 0x46ef3742c960  (()La/CFN;)
    // lift confidence: high
    public CFN V() {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v27;
            long v34;
            long v43;
            long v50;
            long v52;
            long v58;
            Object[] v62 = new Object[10];

        if (((int)(NativeSupport.raw(90405, stack))) == 0) {
            v25 = Object.lookup();
            return null;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v43 = new Class[2];
            v43[0] = Integer.TYPE;
            v43[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v25;
            v52[1] = "a";
            v52[2] = v50;
            v58 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.R = v22;
    }

    // native EA: 0x46ef3742d400  ((La/xF;)La/CFN;)
    // lift confidence: high
    public CFN u(xF arg0) {
            return self.j = arg0;
    }

    // native EA: 0x46ef3742d500  ((Ljava/lang/Object;)La/CFN;)
    // lift confidence: high
    public CFN w(Object arg0) {
            return self.I = arg0;
    }

    // native EA: 0x46ef3742d600  (()La/tY;)
    // lift confidence: low
    public tY Y() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v23;
            long v35;
            long v37;
            long v44;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v74;
            long v75;
            long v81;
            long v82;
            long v86;
            long v88;
            long v89;
            long v91;
            long v98;
            long v100;
            long v105;
            long v106;
            long v111;
            long v113;
            long v116;
            long v117;
            long v120;
            long v125;
            long v126;
            long v130;
            long v131;
            long v134;
            long v136;
            long v143;
            long v148;
            long v157;
            long v159;
            long v165;
            long v171;
            long v176;
            long v182;
            long v187;
            long v188;
            long v194;
            long v195;
            long v199;
            long v202;
            long v205;
            long v206;
            long v208;
            long v215;
            long v217;
            long v223;
            long v225;
            long v230;
            long v233;
            long v235;
            long v241;
            long v245;
            long v247;
            long v254;
            long v262;
            long v274;
            long v276;
            long v282;
            long v284;
            long v288;
            long v293;
            long v294;
            long v299;
            long v305;
            long v307;
            long v309;
            long v311;
            long v312;
            long v315;

        v7 = CFN.a ^ 0x6724E1BCAD7E;
        if (((int)(NativeSupport.raw(90406, v305))) == 0) {
            v35 = Object.lookup();
            return null;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v44 = MethodType.methodType();
            v315 = v35.findStatic();
            return null;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "r";
            v60[2] = v58;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 90406, v66);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v22 = env;
        if (tY.class == 0) {
            v67 = NativeSupport.raw(a1);
            // label LABEL_76:
            v72 = env;
            if (Pl.class == 0) {
                // goto LABEL_131;
            }
            if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
                // goto LABEL_132;
            }
            // goto LABEL_78;
        }
        v23 = NativeSupport.raw(a1, tY.class);
        if (v23 == 0) {
            // label LABEL_75:
            v67 = NativeSupport.exceptionOccurred();
            // goto LABEL_76;
        }
        if (self == 0) {
            v69 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
        }
        if (CFN.class == 0) {
            // goto LABEL_75;
        }
        if (self.L == 0) {
            // goto LABEL_75;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (self == 0) {
            v69 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
        }
        if (self.Q == 0) {
            // goto LABEL_75;
        }
        v309 = self.Q;
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (self == 0) {
            v69 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
        }
        if (self.H == 0) {
            // goto LABEL_75;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (self == 0) {
            v69 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
        }
        if (self.U == 0) {
            // goto LABEL_75;
        }
        v311 = self.U;
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (self == 0) {
            v69 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
        }
        if (self.R == 0) {
            // goto LABEL_75;
        }
        v312 = self.R;
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (self == 0) {
            v69 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
        }
        if (self.j == 0) {
            // goto LABEL_75;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (self == 0) {
            v69 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
        }
        if (self.I == 0) {
            // goto LABEL_75;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (tY.class == 0) {
            // goto LABEL_75;
        }
        if (tY.class == 0) {
            // goto LABEL_75;
        }
        if (self. >= init>) {
            // goto LABEL_75;
        }
        if (v23 == 0) {
            v69 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_75;
            // label LABEL_202:
            v67 = NativeSupport.raw(a1);
            // goto LABEL_76;
        }
        super.<init>(self.L);
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (v19 != 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(90407, v305))) != 0) {
            // goto LABEL_204;
        }
        if (Object.class == 0) {
            // goto LABEL_224;
        }
        if (lookup == 0) {
            // goto LABEL_224;
        }
        v205 = Object.lookup();
        // goto LABEL_224;
        v187 = env;
        if (Class.class == 0) {
            // goto LABEL_250;
        }
        v208 = NativeSupport.raw(a1, 3, Class.class, 0);
        v187 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
        v187 = env;
        if (String.class == 0) {
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, v208, 1, String.class);
        v187 = env;
        if (MethodType.class == 0) {
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, v208, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_224;
        }
        v215 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        // goto LABEL_224;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_224;
        }
        v217 = env;
        if (self.findStatic == 0) {
            v206 = NativeSupport.raw(a1);
            // goto LABEL_251;
        }
        NativeSupport.raw(a1, aBxes);
        v205.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        if (Boolean.class == 0) {
            // goto LABEL_224;
        }
        v223 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_300;
        }
        v315 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v187 = env;
        if (Class.class == 0) {
            // goto LABEL_250;
        }
        v225 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_224:
            v206 = NativeSupport.exceptionOccurred();
            // goto LABEL_251;
        }
        v223 = env;
        if (Long.TYPE == 0) {
            // label LABEL_300:
            v206 = NativeSupport.raw(a1);
            // label LABEL_251:
            v202 = env;
            if ((NativeSupport.raw(a1, v206, Pl.class)) == 0) {
                if ((v206 instanceof Pl) == 0) {
                    // goto LABEL_132;
                }
                // goto LABEL_118;
            }
            // goto LABEL_78;
            // label LABEL_255:
            NativeSupport.raw(a1);
            // goto LABEL_180;
        }
        v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v225[0] = v230;
        v225[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_224;
        }
        v233 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        v187 = env;
        if (Object.class == 0) {
            // goto LABEL_250;
        }
        v235 = NativeSupport.raw(a1, 3, Object.class, 0, v225, v215);
        v235[0] = v205;
        v235[1] = "r";
        v235[2] = v233;
        if (InternalUtil.class == 0) {
            // goto LABEL_224;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_224;
        }
        v305 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_224;
        }
        v305 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        v241 = NewGlobalRef(v305);
        v305 = sub_46EF4360ED20(a1, 90407, v241);
        // label LABEL_204:
        v187 = env;
        if (Object.class == 0) {
            // label LABEL_250:
            v206 = NativeSupport.raw(a1);
            // goto LABEL_251;
        }
        v188 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_224;
        }
        if (Long.class == 0) {
            // goto LABEL_224;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_224;
        }
        v194 = Long.valueOf();
        v188[0] = v194;
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        v195 = Long.valueOf();
        v188[1] = v195;
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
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
        v199 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        if (Boolean.class == 0) {
            // goto LABEL_224;
        }
        v70 = NativeSupport.exceptionOccurred();
        v202 = env;
        if ((NativeSupport.raw(a1, v70, Pl.class)) == 0) {
            if ((v70 instanceof Pl) == 0) {
                // goto LABEL_132;
            }
            // goto LABEL_118;
        }
        // label LABEL_78:
        if (((int)(NativeSupport.raw(90410, v305))) != 0) {
            // goto LABEL_79;
        }
        if (Object.class == 0) {
            // goto LABEL_95;
        }
        if (lookup == 0) {
            // goto LABEL_95;
        }
        v88 = Object.lookup();
        // goto LABEL_95;
        v74 = env;
        if (Class.class == 0) {
            // goto LABEL_115;
        }
        v91 = NativeSupport.raw(a1, 3, Class.class, 0);
        v74 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_115;
        }
        NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
        v74 = env;
        if (String.class == 0) {
            // goto LABEL_115;
        }
        NativeSupport.raw(a1, v91, 1, String.class);
        v74 = env;
        if (MethodType.class == 0) {
            // goto LABEL_115;
        }
        NativeSupport.raw(a1, v91, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_95;
        }
        v98 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        // goto LABEL_95;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_95;
        }
        v100 = env;
        if (self.findStatic == 0) {
            v89 = NativeSupport.raw(a1);
            // goto LABEL_116;
        }
        v299 = NativeSupport.raw(a1, aBxes);
        v88.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v105 = env;
        v106 = NativeSupport.raw(a1, 3, Class.class, 0, v299, v98, MethodHandles.Lookup.class);
        v105 = env;
        NativeSupport.raw(a1, v106, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_114;
        }
        v111 = env;
        if (Long.TYPE == 0) {
            v117 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v106[1] = v113;
        v106[2] = Long.TYPE;
        // label LABEL_114:
        // label LABEL_197:
        if ((v117 instanceof Pl) == 0) {
            v131 = env;
            // goto LABEL_133;
        }
        // goto LABEL_119;
        v105 = env;
        v176 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
        v176[0] = v88;
        v176[1] = "r";
        v176[2] = v116;
        v305 = InternalUtil.invokeMethodHandle();
        v305 = InternalUtil.spreadOf();
        v182 = NewGlobalRef(v305);
        v305 = sub_46EF4360ED20(a1, 90410, v182);
        // label LABEL_79:
        v74 = env;
        v75 = NativeSupport.raw(a1, 3, Object.class, 0);
        v75[0] = v117;
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_95;
        }
        v81 = Long.valueOf();
        v75[1] = v81;
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v82 = Long.valueOf();
        v75[2] = v82;
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_95;
        }
        v86 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (v86 != 0) {
            Throw();
            // label LABEL_95:
            v89 = NativeSupport.exceptionOccurred();
            // goto LABEL_116;
        }
        v171 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_95;
        v89 = NativeSupport.raw(a1);
        // label LABEL_116:
        v72 = env;
        if ((NativeSupport.raw(a1, v89, Pl.class)) != 0) {
            // label LABEL_118:
            // label LABEL_119:
            if (((int)(NativeSupport.raw(90411, v305))) == 0) {
                v134 = Object.lookup();
                return null;
                v136 = new Class[3];
                v136[0] = MethodHandles.Lookup.class;
                v136[1] = String.class;
                v136[2] = MethodType.class;
                v143 = MethodType.methodType();
                return null;
                v134.findStatic();
                return null;
                v148 = new Class[3];
                v148[0] = Object.class;
                v148[1] = Long.TYPE;
                v148[2] = Long.TYPE;
                v157 = MethodType.methodType();
                v159 = new Object[3];
                v159[0] = v134;
                v159[1] = "r";
                v159[2] = v157;
                v305 = InternalUtil.invokeMethodHandle();
                v305 = InternalUtil.spreadOf();
                v165 = NewGlobalRef(v305);
                v305 = sub_46EF4360ED20(a1, 90411, v165);
            }
            v120 = new Object[3];
            v120[0] = v89;
            v125 = Long.valueOf();
            v120[1] = v125;
            v126 = Long.valueOf();
            v120[2] = v126;
            v130 = InternalUtil.invokeSpread();
            if (v130 == 0) {
                return null;
            }
            v131 = env;
            // label LABEL_133:
            NativeSupport.raw(a1);
            return null;
        }
        // label LABEL_132:
        v131 = env;
        // goto LABEL_133;
        // label LABEL_131:
        NativeSupport.raw(a1);
        // goto LABEL_132;
        // label LABEL_115:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_116;
        // goto LABEL_114;
        v117 = NativeSupport.raw(a1);
        // goto LABEL_197;
        NativeSupport.exceptionOccurred();
        // label LABEL_180:
        // goto LABEL_132;
        // goto LABEL_255;
        v307 = 0x2ACF4AE38A79E725 == 0;
        if (((int)(NativeSupport.raw(90412, v305))) == 0) {
            v245 = Object.lookup();
            return null;
            v247 = new Class[3];
            v247[0] = MethodHandles.Lookup.class;
            v247[1] = String.class;
            v247[2] = MethodType.class;
            v254 = MethodType.methodType();
            return null;
            v245.findStatic();
            v262 = new Class[3];
            v262[0] = Boolean.TYPE;
            v262[1] = Long.TYPE;
            v262[2] = Long.TYPE;
            v274 = MethodType.methodType();
            v276 = new Object[3];
            v276[0] = v245;
            v276[1] = "r";
            v276[2] = v274;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v282 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 90412, v282);
        }
        v284 = new Object[3];
        v288 = Boolean.valueOf();
        v284[0] = v288;
        v293 = Long.valueOf();
        v284[1] = v293;
        v294 = Long.valueOf();
        v284[2] = v294;
        InternalUtil.invokeSpread();
    }

    public static void U(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] I() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37430d50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37430d60  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x41C1;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CFN.c == 0) {
            // goto LABEL_206;
        }
        v158 = CFN.c.get(v9);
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
        if (CFN.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CFN.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CFN.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CFN.b, v40, 2);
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
        if (CFN.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CFN.d.get(v158);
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
            if (((int)(NativeSupport.raw(90408, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 90408, v119);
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
            if (((int)(NativeSupport.raw(90409, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 90409, v125);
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
                        if (((int)(NativeSupport.raw(90413, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 90413, v155);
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
            if (CFN.class == 0) {
                // goto LABEL_185;
            }
            if (CFN.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CFN.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CFN.class, CFN.d);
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
        if (CFN.c == 0) {
            // goto LABEL_206;
        }
        v158 = CFN.c.putIfAbsent(v9);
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

    // native EA: 0x46ef374331e0  ((IJIIJ)I)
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

    // native EA: 0x46ef374332e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CFN.a(v73);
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

    // native EA: 0x46ef37433ee0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CFN.class == 0) {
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
        if (((int)(NativeSupport.raw(90414, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x460043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 90414, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(90415, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 90415, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(90416, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 90416, v86);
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

    // native EA: 0x46ef37435150  ((JJ)I)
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
        if (CFN.class == 0) {
            // goto LABEL_138;
        }
        if (CFN.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFN.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CFN.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CFN.f[0] != 0) {
            // goto LABEL_7;
        }
        if (CFN.class == 0) {
            // goto LABEL_138;
        }
        if (CFN.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFN.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CFN.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CFN.e[0] != 0) && ((CFN.e[0] instanceof String) != 0)) {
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
                    v62 = ((-63) + ((v5 >> 35) & 0x7F)) + ((((-63) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CFN.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CFN.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CFN.e[0].toCharArray();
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
                        if (CFN.class == 0) {
                            break;
                        }
                        if (CFN.f == 0) {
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
                        if (CFN.f == 0) {
                            // goto LABEL_135;
                        }
                        CFN.f[(int)v6] = v50;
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

    // native EA: 0x46ef37436010  (()V)
    // lift confidence: low
    private static void a() {
            long v33;
            long v35;
            long v37;
            long v39;
            long v40;
            long v42;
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
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            Object[] v113 = new Object[3];
            Object[] v115 = new Object[4];
            Object[] v117 = new Object[8];
            Object[] v120 = new Object[4];
            Object[] v121 = new Object[4];
            Object[] v122 = new Object[8];
            Object[] v124 = new Object[6];
            Object[] v125 = new Object[6];
            Object[] v126 = new Object[13];

        if (((int)(NativeSupport.raw(90417, v90))) != 0) {
            if (CFN.e == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v33 = NativeSupport.newString(&0x49007B00650004);
            v90 = v33.intern();
            v35 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(env, 90417, v35);
            if (CFN.e == 0) {
                // goto LABEL_65;
            }
        }
        CFN.e[0] = v90;
        if (((int)(NativeSupport.raw(90418, v89))) != 0) {
        } else {
            __rdtsc();
            v37 = NativeSupport.newString(&0x6600510003004E);
            v89 = v37.intern();
            v39 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(env, 90418, v39);
        }
        CFN.e[1] = v89;
        if (((int)(NativeSupport.raw(90419, v88))) != 0) {
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&0x6F002A001B0012);
            v88 = v40.intern();
            v42 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(env, 90419, v42);
        }
        CFN.e[2] = v88;
        if (((int)(NativeSupport.raw(90420, v87))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v43 = NativeSupport.newString(stack);
            v87 = v43.intern();
            v45 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(env, 90420, v45);
        }
        CFN.e[3] = v87;
        if (((int)(NativeSupport.raw(90421, v86))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(&0x30006D0040007F);
            v86 = v46.intern();
            v48 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(env, 90421, v48);
        }
        CFN.e[4] = v86;
        CFN.e[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(90422, v85))) != 0) {
            if (CFN.f == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            v85 = v49.intern();
            v51 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 90422, v51);
            if (CFN.f == 0) {
                // goto LABEL_65;
            }
        }
        CFN.f[5] = v85;
        if (((int)(NativeSupport.raw(90423, v84))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&0x3D000C0028003A);
            v84 = v52.intern();
            v54 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(env, 90423, v54);
        }
        CFN.e[6] = v84;
        CFN.e[7] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(90424, v83))) != 0) {
            if (CFN.f != 0) {
                // goto LABEL_42;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v55 = NativeSupport.newString(stack);
            v83 = v55.intern();
            v57 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(env, 90424, v57);
            if (CFN.f != 0) {
                // label LABEL_42:
                CFN.f[7] = v83;
                if (((int)(NativeSupport.raw(90425, v82))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v82 = v58.intern();
                    v60 = NewGlobalRef(v82);
                    v82 = sub_46EF4360ED20(env, 90425, v60);
                }
                CFN.e[8] = v82;
                if (((int)(NativeSupport.raw(90426, v81))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v81 = v61.intern();
                    v63 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 90426, v63);
                }
                CFN.e[9] = v81;
                if (((int)(NativeSupport.raw(90427, v80))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v80 = v64.intern();
                    v66 = NewGlobalRef(v80);
                    v80 = sub_46EF4360ED20(env, 90427, v66);
                }
                CFN.e[10] = v80;
                if (((int)(NativeSupport.raw(90428, v79))) != 0) {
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
                    v67 = NativeSupport.newString(stack);
                    v79 = v67.intern();
                    v69 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 90428, v69);
                }
                CFN.e[11] = v79;
                if (((int)(NativeSupport.raw(90429, v78))) != 0) {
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
                    v70 = NativeSupport.newString(stack);
                    v78 = v70.intern();
                    v72 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 90429, v72);
                }
                CFN.e[12] = v78;
                if (((int)(NativeSupport.raw(90430, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v73 = NativeSupport.newString(stack);
                    v77 = v73.intern();
                    v75 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 90430, v75);
                }
                CFN.e[13] = v77;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef37437890  ((JJ)Ljava/lang/Class;)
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

        v53 = CFN.a(arg0);
        v54 = v53;
        if (CFN.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CFN.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CFN.e[0] == 0) || (v15 = CFN.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CFN.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CFN.class == 0) {
            // goto LABEL_41;
        }
        if (CFN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CFN.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CFN.class, CFN.f);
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
        if (CFN.class == 0) {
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
        if (CFN.class == 0) {
            // goto LABEL_41;
        }
        if (CFN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CFN.class, CFN.e);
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

    // native EA: 0x46ef37438070  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef374384f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CFN.class == 0) {
            // goto LABEL_4;
        }
        if (CFN.a == 0) {
            // goto LABEL_4;
        }
        v30 = CFN.a(arg0);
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
                if (CFN.class == 0) {
                    // goto LABEL_4;
                }
                if (CFN.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CFN.b(v30);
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

    // native EA: 0x46ef374388d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CFN.class == 0) {
            // goto LABEL_4;
        }
        if (CFN.a == 0) {
            // goto LABEL_4;
        }
        v150 = CFN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFN.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CFN.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CFN.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CFN.e[0] != 0) {
            v16 = CFN.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CFN.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CFN.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CFN.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CFN.f[0] != 0) {
                        v150 = CFN.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CFN.f[0] != 0) {
                            v150 = CFN.f[0].substring(v151);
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
                            if (CFN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFN.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CFN.b(v150);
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
                            if (CFN.f[0] != 0) {
                                v150 = CFN.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CFN.f[0] != 0) {
                                    v150 = CFN.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CFN.f[0] != 0) {
                                        v150 = CFN.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CFN.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CFN.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CFN.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CFN.e == 0) {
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
                                                if (CFN.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CFN.e[(int)v151] = v124;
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
                                                        if (CFN.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CFN.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CFN.b(v150);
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
                                            if (CFN.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFN.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(90431, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 90431, v94);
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
                                                if (((int)(NativeSupport.raw(90432, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 90432, v148);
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
                                            if (CFN.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFN.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CFN.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CFN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CFN.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CFN.b(&0x2004128BE5534);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CFN.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CFN.class == 0) {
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
        v108 = CFN.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CFN.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CFN.e[0].getKey();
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

    // native EA: 0x46ef3743a8b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3743b030  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CFN.class == 0) {
            // goto LABEL_4;
        }
        if (CFN.a == 0) {
            // goto LABEL_4;
        }
        v37 = CFN.a(arg0);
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
                if (CFN.class == 0) {
                    // goto LABEL_4;
                }
                if (CFN.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CFN.b(v37);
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

    // native EA: 0x46ef3743b490  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CFN.class == 0) {
            // goto LABEL_4;
        }
        if (CFN.a == 0) {
            // goto LABEL_4;
        }
        v315 = CFN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFN.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CFN.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CFN.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CFN.e[0] == 0) || (v16 = CFN.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CFN.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CFN.e[0] != 0) {
                v315 = CFN.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (CFN.class == 0) {
            // goto LABEL_4;
        }
        if (CFN.b == 0) {
            // goto LABEL_4;
        }
        v315 = CFN.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (CFN.class == 0) {
                    // goto LABEL_4;
                }
                if (CFN.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CFN.b(v315);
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
        if (CFN.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CFN.a == 0) {
                // goto LABEL_4;
            }
            v315 = CFN.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(90433, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 90433, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CFN.b(&0x2004128BE5534);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (CFN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFN.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CFN.b(v315);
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
                        if (CFN.e == 0) {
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
                        if (CFN.e == 0) {
                            // goto LABEL_289;
                        }
                        CFN.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(90437, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 90437, v172);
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
                        if (((int)(NativeSupport.raw(90438, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 90438, v197);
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
                        if (CFN.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFN.e[0].getName();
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
                        if (CFN.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFN.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(90439, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 90439, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (CFN.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CFN.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CFN.b(&0x2004128BE5534);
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
            if (CFN.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3743e9b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 199) {
            if ((((int)v138) != 100) && (((int)v138) != 106)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 255) || (((int)v138) == 200)) {
            // label LABEL_11:
            if (CFN.class == 0) {
                // goto LABEL_22;
            }
            if (CFN.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CFN.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CFN.class, CFN.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CFN.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CFN.class, CFN.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CFN.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CFN.class, CFN.a, arg4);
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
                        case 106:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 200:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 255:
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
        if (CFN.class == 0) {
            // goto LABEL_22;
        }
        if (CFN.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CFN.class, CFN.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CFN.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CFN.class, CFN.e);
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
        if (CFN.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CFN.class, CFN.a, arg4);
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
                                if (v138 == 114) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 71) {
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
        if (((int)(NativeSupport.raw(90441, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 90441, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(90443, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 90443, v110);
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
        if (((int)(NativeSupport.raw(90444, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 90444, v113);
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

    // native EA: 0x46ef374407d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CFN.a(arg0);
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

    // native EA: 0x46ef37440e50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CFN.class == 0) {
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
        if (CFN.class == 0) {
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
        if (((int)(NativeSupport.raw(90434, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x460043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 90434, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(90435, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 90435, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(90436, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 90436, v79);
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
            super.<init>(v86, CFN.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37442010  (()V)
    // lift confidence: low
    private static void _dff4cfb31a3fa3774fdd5b1784386d06() {
            long v14;
            long v26;
            long v32;
            long v37;
            long v38;
            long v42;
            long v47;
            long v51;
            long v53;
            int v56;
            long v60;
            long v62;
            long v65;
            long v70;
            long v77;
            long v84;
            long v87;
            long v89;
            long v95;
            long v96;
            long v98;
            long v99;
            long v101;
            int v103;
            int v106;
            long v113;
            long v118;
            long v120;
            long v121;
            long v123;
            int v125;
            long v130;
            long v131;
            long v133;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            int v157;
            int v159;
            long v161;
            int v162;
            long v164;
            int v165;
            long v167;
            int v168;
            long v170;
            int v171;
            int v173;
            int v177;
            long v178;
            int v179;
            long v180;
            int v181;
            long v182;
            int v183;
            long v184;
            int v185;
            long v186;
            int v187;
            long v188;
            int v189;
            long v190;
            int v191;
            long v192;
            int v193;
            int v203;
            int v205;
            long v214;
            long v222;
            long v223;
            long v224;
            long v225;
            long v240;
            long v241;
            long v243;
            long v244;
            long v245;
            long v246;
            int v268;
            Object[] v269 = new Object[2];
            Object[] v271 = new Object[4];
            Object[] v273 = new Object[13];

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
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v222 == 0) {
            // goto LABEL_225;
        }
        v222 = v222.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.yf == 0) {
            // goto LABEL_4;
        }
        v222 = odd.yf(v222);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFN.class == 0) {
            // goto LABEL_4;
        }
        if (CFN.a == 0) {
            // goto LABEL_4;
        }
        CFN.a = v222;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CFN.a ^ 0x3E92B176D47D;
        v222 = (int)(((CFN.a ^ 0x3E92B176D47D) >> 32) >>> 32);
        v222 = 14;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v222 = new Object[(int)v222];
        if (v222 == 0) {
            // goto LABEL_4;
        }
        if (CFN.e == 0) {
            // goto LABEL_4;
        }
        CFN.e = v222;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v222 = 14;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v222 = new String[(int)v222];
        if (v222 == 0) {
            // goto LABEL_4;
        }
        if (CFN.f == 0) {
            // goto LABEL_4;
        }
        CFN.f = v222;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFN.a == 0) {
            // goto LABEL_4;
        }
        CFN.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v222 = 2;
        if (AY.class == 0) {
            // goto LABEL_4;
        }
        v222 = new AY[(int)v222];
        if (v222 == 0) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        v224.m256i_i64[0] = v26;
        v224.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v224.m256i_i64[0] == 0) {
            // goto LABEL_225;
        }
        super.<init>(v224.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFN.class == 0) {
            // goto LABEL_4;
        }
        if (CFN.d == 0) {
            // goto LABEL_4;
        }
        CFN.d = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v224.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(90440, v241))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v60 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v62 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v62[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v62[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v70 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v60.findStatic();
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
            v77[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v84 = GetStaticObjectField(Long.class);
            v77[1] = v84;
            v77[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v87 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v89 = new Object[3];
            v89[0] = v60;
            v89[1] = "r";
            v89[2] = v87;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v241 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v241 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v95 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 90440, v95);
        }
        v32 = new Object[3];
        v32[0] = v222;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90442, v246))) != 0) {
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
            v246 = v96.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v98 = NewGlobalRef(v246);
            v42 = sub_46EF4360ED20(a1, 90442, v98);
        }
        v222 = Cipher.getInstance(v42);
        v223 = (int)(((int)(v222 >>> 32)) >>> 32);
        v223 = 2;
        if (((int)(NativeSupport.raw(90445, v245))) != 0) {
        } else {
            __rdtsc();
            v99 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v245 = v99.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v245);
            v47 = sub_46EF4360ED20(a1, 90445, v101);
        }
        v224.m256i_i64[0] = v47;
        v224.m256i_i64[0] = SecretKeyFactory.getInstance(v224);
        v224.m256i_i32[2] = 8;
        v51 = new byte[8];
        v224.m256i_i64[1] = v51;
        if (v51 != 0) {
            v224.m256i_i64[2] = v51;
            v224.m256i_i32[6] = 0;
            v53 = HIBYTE(CFN.a);
            v225 = (int)(((int)(v53 >>> 32)) >>> 32);
            v225 = (byte)v53;
            if ((v224.m256i_i32[6] >= v51.length) || (v224.m256i_i32[6] < 0)) {
                // label LABEL_213:
                // goto LABEL_226;
            }
            NativeSupport.setByteArrayRegion(v51, v224.m256i_u32[6], 1, v225);
            while (1) {
                v224.m256i_i64[2] = v224.m256i_i64[1];
                v224.m256i_i32[6] = 1;
                v225 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v224.m256i_i64[1] == 0) {
                    break;
                }
                v106 = v224.m256i_i64[1].length;
                if ((v224.m256i_i32[6] >= v106) || (v224.m256i_i32[6] < 0)) {
                    // goto LABEL_213;
                }
                NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                if (0 >= 0xFF) {
                    v268 = *v224.m256i_i8;
                    *v224.m256i_i8 = v268;
                } else {
                    v103 = 0 + 1;
                }
                v224.m256i_i32[4] = ++v56;
                v224.m256i_i32[6] = 8;
                if (8 == 64) {
                    v224.m256i_i64[2] = new DESKeySpec();
                    if (v224.m256i_i64[2] != 0) {
                        *(v224.m256i_u64[2]) = *(v224.m256i_u64[1]);
                        v224.m256i_i64[1] = v224.m256i_i64[3];
                        v224.m256i_i64[2] = v224.m256i_i64[3];
                        v224.m256i_i64[3] = v224.m256i_i64[2];
                        if (v224.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v224.m256i_u64[3]);
                        if (v224.m256i_i64[0] == 0) {
                            break;
                        }
                        v224.m256i_i64[0] = v224.m256i_i64[0].generateSecret(v224.m256i_u64[1]);
                        v113 = new IvParameterSpec();
                        v224.m256i_i64[1] = v113;
                        if (v113 != 0) {
                            v224.m256i_i64[2] = v113;
                            v224.m256i_i32[6] = 8;
                            v224.m256i_i64[3] = new byte[8];
                            if (v224.m256i_i64[3] != 0) {
                                if (v224.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v224.m256i_u64[3]);
                                if (v222 == 0) {
                                    break;
                                }
                                v222.init(v223);
                                v222 = 2;
                                v118 = new long[2];
                                if (v118 != 0) {
                                    v222 = 0;
                                    if (((int)(NativeSupport.raw(90447, v244))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v121 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v244 = v121.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v123 = NewGlobalRef(v244);
                                        v120 = sub_46EF4360ED20(a1, 90447, v123);
                                    }
                                    v222 = sub_46EF4360F510(a1, v120);
                                    v223 = 0;
                                    v224.m256i_i32[0] = 8;
                                    while (1) {
                                        v240 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v120 == 0) {
                                            // goto LABEL_225;
                                        }
                                        v222 = v120.substring(v223);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(90449, v243))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v243 = v131.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v133 = NewGlobalRef(v243);
                                            v130 = sub_46EF4360ED20(a1, 90449, v133);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v222 == 0) {
                                            // goto LABEL_225;
                                        }
                                        v222 = v222.getBytes(v130);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v223 = v240;
                                        v224.m256i_i64[0] = v222;
                                        v224.m256i_i32[2] = 0;
                                        if (v222 == 0) {
                                            // goto LABEL_225;
                                        }
                                        if (v224.m256i_i32[2] >= v222.length) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[2] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[0] = *(v137 + v224.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v222, v137, 2);
                                        v224.m256i_i64[0] = ((long)v224.m256i_u32[0]) << 56;
                                        v224.m256i_i64[1] = v222;
                                        v224.m256i_i32[4] = 1;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v139 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v139, 2);
                                        v224.m256i_i64[2] = 2;
                                        v224.m256i_i64[0] = ((long)v224.m256i_u8[8]) << 48;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v141 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v141, 2);
                                        v224.m256i_i64[2] = 3;
                                        v224.m256i_i64[0] = ((long)v224.m256i_u8[8]) << 40;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v143 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v143, 2);
                                        v224.m256i_i64[2] = 4;
                                        v224.m256i_i64[0] = ((long)v224.m256i_u8[8]) << 32;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v145 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v145 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v145, 2);
                                        v224.m256i_i64[2] = 5;
                                        v224.m256i_i64[0] = (int)(v224.m256i_i32[2] << 24);
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v147 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v147 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v147, 2);
                                        v224.m256i_i64[2] = 6;
                                        v224.m256i_i64[0] = v224.m256i_u8[8] << 16;
                                        v224.m256i_i64[1] = v222;
                                        if (v224.m256i_i32[4] >= v222.length) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v149 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v149 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v149, 2);
                                        v224.m256i_i64[2] = 7;
                                        v224.m256i_i64[0] = (int)(v224.m256i_i16[4] << 8);
                                        v224.m256i_i64[1] = v222;
                                        if ((v224.m256i_i32[4] >= v222.length) || (v224.m256i_i32[4] < 0)) {
                                            // goto LABEL_213;
                                        }
                                        v151 = GetPrimitiveArrayCritical(v222, 0);
                                        v224.m256i_i32[2] = *(v151 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v222, v151, 2);
                                        v224.m256i_i64[0] = v224.m256i_u8[8];
                                        v224.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v224.m256i_u64[1]) = *v224.m256i_i8;
                                        v224.m256i_i64[0] = v224.m256i_i64[2];
                                        v224.m256i_i32[2] = 8;
                                        v153 = new byte[8];
                                        v224.m256i_i64[1] = v153;
                                        if (v153 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v224.m256i_i64[2] = v153;
                                        v224.m256i_i32[6] = 0;
                                        v225 = (int)(SHIBYTE(v224.m256i_u64[1]));
                                        if (v224.m256i_i32[6] >= v153.length) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        NativeSupport.setByteArrayRegion(v153, v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 1;
                                        v225 = (int)(SBYTE6(v224.m256i_u64[1]));
                                        v157 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v157) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 2;
                                        v225 = (int)(SBYTE5(v224.m256i_u64[1]));
                                        v159 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v159) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 3;
                                        v161 = (int)(v224.m256i_u64[1] >>> 32);
                                        v161 = SBYTE4(v224.m256i_u64[1]);
                                        v162 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v162) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v161);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 4;
                                        v164 = v224.m256i_u64[1] >> 24;
                                        v164 = SBYTE3(v224.m256i_u64[1]);
                                        v165 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v165) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v164);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 5;
                                        v167 = v224.m256i_u64[1] >> 16;
                                        v167 = SBYTE2(v224.m256i_u64[1]);
                                        v168 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v168) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v167);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 6;
                                        v170 = v224.m256i_u64[1] >> 8;
                                        v170 = SBYTE1(v224.m256i_u64[1]);
                                        v171 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v171) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v170);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 7;
                                        v225 = (int)(((int)(v224.m256i_u64[1] >>> 32)) >>> 32);
                                        v225 = (byte)v224.m256i_u64[1];
                                        v173 = v224.m256i_i64[1].length;
                                        if ((v224.m256i_i32[6] >= v173) || (v224.m256i_i32[6] < 0)) {
                                            // goto LABEL_213;
                                        }
                                        NativeSupport.setByteArrayRegion(v224.m256i_i64[1], v224.m256i_u32[6], 1, v225);
                                        v224.m256i_i64[1] = v222;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v224.m256i_i64[1] == 0) {
                                            // goto LABEL_225;
                                        }
                                        v224.m256i_i64[1] = v224.m256i_i64[1].doFinal(v224.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v224.m256i_i32[4] = 0;
                                        if (v224.m256i_i64[1] == 0) {
                                            // goto LABEL_225;
                                        }
                                        v177 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[4] >= v177) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[4] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v178 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[2] = *(v178 + v224.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v178, 2);
                                        v224.m256i_i64[1] = ((long)v224.m256i_u32[2]) << 56;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v224.m256i_i32[6] = 1;
                                        v179 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v179) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v180 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v180 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v180, 2);
                                        v224.m256i_i64[3] = 2;
                                        v224.m256i_i64[1] = ((long)v224.m256i_u8[16]) << 48;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v181 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v181) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v182 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v182 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v182, 2);
                                        v224.m256i_i64[3] = 3;
                                        v224.m256i_i64[1] = ((long)v224.m256i_u8[16]) << 40;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v183 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v183) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v184 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v184 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v184, 2);
                                        v224.m256i_i64[3] = 4;
                                        v224.m256i_i64[1] = ((long)v224.m256i_u8[16]) << 32;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v185 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v185) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v186 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v186 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v186, 2);
                                        v224.m256i_i64[3] = 5;
                                        v224.m256i_i64[1] = (int)(v224.m256i_i32[4] << 24);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v187 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v187) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v188 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v188 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v188, 2);
                                        v224.m256i_i64[3] = 6;
                                        v224.m256i_i64[1] = v224.m256i_u8[16] << 16;
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v189 = v224.m256i_i64[1].length;
                                        if (v224.m256i_i32[6] >= v189) {
                                            // goto LABEL_213;
                                        }
                                        if (v224.m256i_i32[6] < 0) {
                                            // goto LABEL_213;
                                        }
                                        v190 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v190 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v190, 2);
                                        v224.m256i_i64[3] = 7;
                                        v224.m256i_i64[1] = (int)(v224.m256i_i16[8] << 8);
                                        v224.m256i_i64[2] = v224.m256i_i64[1];
                                        v191 = v224.m256i_i64[1].length;
                                        if ((v224.m256i_i32[6] >= v191) || (v224.m256i_i32[6] < 0)) {
                                            // goto LABEL_213;
                                        }
                                        v192 = GetPrimitiveArrayCritical(v224.m256i_i64[1], 0);
                                        v224.m256i_i32[4] = *(v192 + v224.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v224.m256i_i64[1], v192, 2);
                                        v224.m256i_i64[3] = 255;
                                        v224.m256i_i64[1] = v224.m256i_u8[16];
                                        *(v224.m256i_u64[1]) = *v224.m256i_i8;
                                        v224.m256i_i64[0] = v224.m256i_i64[2];
                                        v193 = v103 + 1;
                                        if ((v103 + 1) < 0x100) {
        }
                                        if (v118 == 0) {
                                            // goto LABEL_225;
                                        }
                                        if ((((int)v223) >= v118.length) || (((int)v223) < 0)) {
                                            // goto LABEL_213;
                                        }
                                        SetLongArrayRegion(v118, (int)v223, 1, v224.m256i_i64[0]);
                                        v222 = 8;
                                        v223 = v222;
                                        if (8 >= v222) {
                                            CFN.b = v118;
                                            v214 = new ConcurrentHashMap();
                                            if (v214 != 0) {
                                                if (v214 == 0) {
                                                    // goto LABEL_225;
                                                }
                                                super.<init>();
                                                CFN.c = v214;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v203 = 0 + 1;
                                        }
                                        v223 = 8;
                                        v205 = 8 + 8;
                                        v224.m256i_i32[0] = 8 + 8;
                                        v125 = v240 + 1;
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
            // label LABEL_225:
            // label LABEL_226:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
