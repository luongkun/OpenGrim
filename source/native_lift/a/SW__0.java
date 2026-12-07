package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/SW
public class SW {

    private static float Z; // F
    private static String[] i; // [Ljava/lang/String;
    private static int a; // I
    private static int Y; // I
    private static int T; // I
    private static int g; // I
    private static int y; // I
    private static int v; // I
     L0 f; // La/L0;
     L0 A; // La/L0;
     L0 E; // La/L0;
     L0 R; // La/L0;
     L2 w; // La/L2;
    public L2 P; // La/L2;
     Lu l; // La/Lu;
    public LA x; // La/LA;
    public HO I; // La/HO;
    public LA p; // La/LA;
    public LA b; // La/LA;
    private LA[] z; // [La/LA;
    public LM N; // La/LM;
    public LM F; // La/LM;
     HO K; // La/HO;
    public HO M; // La/HO;
     L2 B; // La/L2;
    public LA O; // La/LA;
    private Oz r; // La/Oz;
    private int C; // I
    private Consumer j; // Ljava/util/function/Consumer;
    private int q; // I
    private static long c; // J
    private static String[] d; // [Ljava/lang/String;
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static long[] k; // [J
    private static ConcurrentMap m; // Ljava/util/concurrent/ConcurrentMap;
    private static Map n; // Ljava/util/Map;
    private static long o; // J
    private static Object[] s; // [Ljava/lang/Object;
    private static String[] t; // [Ljava/lang/String;

    public SW(Uj arg0, Oz arg1, Consumer arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef40220d60  (()La/LA;)
    // lift confidence: high
    public LA y() {
        if (self.z != 0) {
            if (self.z.length > 0) {
                return null;
            }
        }
    }

    // native EA: 0x46ef40220ed0  (()La/LA;)
    // lift confidence: high
    public LA X() {
        if (self.z != 0) {
            if (self.z.length > 1) {
                return null;
            }
        }
    }

    // native EA: 0x46ef40221050  (()La/LA;)
    // lift confidence: high
    public LA w() {
        if (self.z != 0) {
            if (self.z.length > 2) {
                return null;
            }
        }
    }

    // native EA: 0x46ef402211d0  ((Z)V)
    // lift confidence: high
    public void P(boolean arg0) {
            long v11;
            long v16;
            long v21;
            long v22;
            long v28;
            long v30;
            long v36;
            long v44;
            long v55;
            long v58;
            long v60;
            long v66;
            Object[] v70 = new Object[2];

        if (((int)(NativeSupport.raw(63593, stack))) == 0) {
            v28 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v36 = MethodType.methodType();
            return;
            v28.findStatic();
            v44 = new Class[4];
            v44[0] = Object.class;
            v44[1] = Boolean.TYPE;
            v55 = GetStaticObjectField(Long.class);
            v44[2] = v55;
            v44[3] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v28;
            v60[1] = "\u00ba";
            v60[2] = v58;
            v66 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v11 = new Object[4];
        v11[0] = self.K;
        v16 = Boolean.valueOf();
        v11[1] = v16;
        v21 = Long.valueOf();
        v11[2] = v21;
        v22 = Long.valueOf();
        v11[3] = v22;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef40221d70  ((La/od;)V)
    // lift confidence: low
    public void t(od arg0) {
            int v10;
            long v11;
            long v12;
            long v19;
            long v21;
            long v22;
            long v23;
            long v27;
            long v33;
            long v34;
            long v35;
            long v38;
            long v41;
            long v45;
            long v51;
            long v52;
            long v58;
            long v64;
            long v65;
            long v66;
            long v69;
            long v73;
            long v79;
            long v86;
            long v89;
            long v102;
            long v104;
            long v108;
            long v110;
            long v114;
            long v115;
            long v120;
            long v121;
            long v129;
            long v135;
            long v142;
            long v145;
            long v154;
            long v156;
            long v162;
            long v164;
            long v170;
            long v171;
            long v172;
            long v175;
            long v179;
            long v185;
            long v192;
            long v195;
            long v208;
            long v210;
            long v214;
            long v216;
            long v220;
            long v221;
            long v226;
            long v227;
            long v235;
            long v241;
            long v251;
            long v260;
            long v262;
            long v268;
            long v270;
            long v275;
            long v276;
            long v279;
            long v283;
            long v289;
            long v299;
            long v312;
            long v314;
            long v318;
            long v320;
            long v324;
            long v329;
            long v330;
            long v339;
            long v343;
            long v349;
            long v352;
            long v357;
            long v363;
            long v366;
            long v375;
            long v377;
            long v383;
            long v386;
            long v392;
            long v398;
            long v401;
            long v414;
            long v416;
            long v420;
            long v424;
            long v430;
            long v437;
            long v440;
            long v449;
            long v451;
            long v457;
            long v475;
            long v476;
            long v477;
            long v478;
            long v481;
            long v482;
            long v483;

        v10 = SW.c ^ 0x5E2B;
        v11 = (SW.c ^ 0x654283605E2B) >> 16;
        v12 = SW.c ^ 0x7ECD8A936F4C;
        return;
        v481 = 2;
        v19 = Integer.valueOf(v10);
        if (v10 == 0) {
            // goto LABEL_409;
        }
        v10[0] = /*value unresolved*/ null;
        v21 = Integer.valueOf(v11);
        if (v11 == 0) {
            // goto LABEL_409;
        }
        v11[0] = /*value unresolved*/ null;
        v22 = SW.c >> 48;
        v23 = Integer.valueOf(v22);
        if (SW.c <= > 48) {
            // goto LABEL_409;
        }
        SW.c >> 48[0] = /*value unresolved*/ null;
        self.s(SW.c >> 48);
        v483 = SW.c ^ 0x12276EA06A2;
        if (((int)(NativeSupport.raw(63600, v475))) == 0) {
            v477 = Object.lookup();
            return;
            v349 = new Class[3];
            v352 = env;
            NativeSupport.raw(a1, v349, 0, MethodHandles.Lookup.class);
            v349[1] = String.class;
            v349[2] = MethodType.class;
            v357 = MethodType.methodType();
            return;
            v478 = v477.findStatic();
            v363 = new Class[3];
            v366 = env;
            NativeSupport.raw(a1, v363, 0, Object.class);
            v363[1] = Long.TYPE;
            v363[2] = Long.TYPE;
            v375 = MethodType.methodType();
            v377 = new Object[3];
            v377[0] = v477;
            v377[1] = "\u00ba";
            v377[2] = v375;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v383 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63600, v383);
        }
        v27 = new Object[3];
        v27[0] = arg0;
        v33 = Long.valueOf();
        v34 = env;
        NativeSupport.raw(a1, v27, 1, v33);
        v35 = Long.valueOf();
        v27[2] = v35;
        v38 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63602, v475))) == 0) {
            v477 = Object.lookup();
            v386 = new Class[3];
            v386[0] = MethodHandles.Lookup.class;
            v386[1] = String.class;
            v386[2] = MethodType.class;
            v392 = MethodType.methodType();
            return;
            v482 = v477.findStatic();
            v398 = new Class[4];
            v401 = env;
            NativeSupport.raw(a1, v398, 0, Object.class);
            v398[1] = Float.TYPE;
            v398[2] = Long.TYPE;
            v398[3] = Long.TYPE;
            v414 = MethodType.methodType();
            v416 = new Object[3];
            v416[0] = v477;
            v416[1] = "\u00ba";
            v416[2] = v414;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v420 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63602, v420);
        }
        v41 = new Object[4];
        v41[0] = self.f;
        v45 = Float.valueOf();
        v41[1] = v45;
        v51 = Long.valueOf();
        v41[2] = v51;
        v52 = Long.valueOf();
        v41[3] = v52;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63604, v475))) == 0) {
            v477 = Object.lookup();
            v424 = new Class[3];
            v424[0] = MethodHandles.Lookup.class;
            v424[1] = String.class;
            v424[2] = MethodType.class;
            v430 = MethodType.methodType();
            v476 = v477.findStatic();
            v437 = new Class[3];
            v440 = env;
            NativeSupport.raw(a1, v437, 0, Object.class);
            v437[1] = Long.TYPE;
            v437[2] = Long.TYPE;
            v449 = MethodType.methodType();
            v451 = new Object[3];
            v451[0] = v477;
            v451[1] = "\u00ba";
            v451[2] = v449;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v457 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63604, v457);
        }
        v58 = new Object[3];
        v58[0] = arg0;
        v64 = Long.valueOf();
        v65 = env;
        NativeSupport.raw(a1, v58, 1, v64);
        v66 = Long.valueOf();
        v58[2] = v66;
        v69 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63605, v475))) == 0) {
            v476 = Object.lookup();
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v79 = MethodType.methodType();
            v478 = v476.findStatic();
            v86 = new Class[4];
            v89 = env;
            NativeSupport.raw(a1, v86, 0, Object.class);
            v86[1] = Float.TYPE;
            v86[2] = Long.TYPE;
            v86[3] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v476;
            v104[1] = "\u00ba";
            v104[2] = v102;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63605, v108);
        }
        v110 = new Object[4];
        v110[0] = self.A;
        v114 = Float.valueOf();
        v115 = env;
        NativeSupport.raw(a1, v110, 1, v114);
        v120 = Long.valueOf();
        v110[2] = v120;
        v121 = Long.valueOf();
        v110[3] = v121;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63607, v475))) == 0) {
            v477 = Object.lookup();
            v129 = new Class[3];
            v129[0] = MethodHandles.Lookup.class;
            v129[1] = String.class;
            v129[2] = MethodType.class;
            v135 = MethodType.methodType();
            v476 = v477.findStatic();
            v142 = new Class[3];
            v145 = env;
            NativeSupport.raw(a1, v142, 0, Object.class);
            v142[1] = Long.TYPE;
            v142[2] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v477;
            v156[1] = "\u00ba";
            v156[2] = v154;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63607, v162);
        }
        v164 = new Object[3];
        v164[0] = arg0;
        v170 = Long.valueOf();
        v171 = env;
        NativeSupport.raw(a1, v164, 1, v170);
        v172 = Long.valueOf();
        v164[2] = v172;
        v175 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63609, v475))) == 0) {
            v476 = Object.lookup();
            v179 = new Class[3];
            v179[0] = MethodHandles.Lookup.class;
            v179[1] = String.class;
            v179[2] = MethodType.class;
            v185 = MethodType.methodType();
            v478 = v476.findStatic();
            v192 = new Class[4];
            v195 = env;
            NativeSupport.raw(a1, v192, 0, Object.class);
            v192[1] = Float.TYPE;
            v192[2] = Long.TYPE;
            v192[3] = Long.TYPE;
            v208 = MethodType.methodType();
            v210 = new Object[3];
            v210[0] = v476;
            v210[1] = "\u00ba";
            v210[2] = v208;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v214 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63609, v214);
        }
        v216 = new Object[4];
        v216[0] = self.E;
        v220 = Float.valueOf();
        v221 = env;
        NativeSupport.raw(a1, v216, 1, v220);
        v226 = Long.valueOf();
        v216[2] = v226;
        v227 = Long.valueOf();
        v216[3] = v227;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63611, v475))) == 0) {
            v477 = Object.lookup();
            return;
            v235 = new Class[3];
            v235[0] = MethodHandles.Lookup.class;
            v235[1] = String.class;
            v235[2] = MethodType.class;
            v241 = MethodType.methodType();
            v477 = v477.findStatic();
            v251 = new Class[3];
            v251[0] = Object.class;
            v251[1] = Long.TYPE;
            v251[2] = Long.TYPE;
            v260 = MethodType.methodType();
            v262 = new Object[3];
            v262[0] = v477;
            v262[1] = "\u00ba";
            v262[2] = v260;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v268 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63611, v268);
        }
        v270 = new Object[3];
        v270[0] = arg0;
        v275 = Long.valueOf();
        v270[1] = v275;
        v276 = Long.valueOf();
        v270[2] = v276;
        v279 = InternalUtil.invokeSpread();
        v279.floatValue() = (v279.floatValue()) / 255.0;
        if (((int)(NativeSupport.raw(63613, v475))) == 0) {
            v483 = Object.lookup();
            return;
            v283 = new Class[3];
            v283[0] = MethodHandles.Lookup.class;
            v283[1] = String.class;
            v283[2] = MethodType.class;
            v289 = MethodType.methodType();
            v483 = v483.findStatic();
            v299 = new Class[4];
            v299[0] = Object.class;
            v299[1] = Float.TYPE;
            v299[2] = Long.TYPE;
            v299[3] = Long.TYPE;
            v312 = MethodType.methodType();
            v314 = new Object[3];
            v314[0] = v483;
            v314[1] = "\u00ba";
            v314[2] = v312;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v318 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63613, v318);
        }
        v320 = new Object[4];
        v320[0] = self.R;
        v324 = Float.valueOf();
        v320[1] = v324;
        v329 = Long.valueOf();
        v320[2] = v329;
        v330 = Long.valueOf();
        v320[3] = v330;
        InternalUtil.invokeSpread();
        return;
        v339 = Integer.valueOf(-1);
        if ((-1) != 0) {
            -1[0] = /*value unresolved*/ null;
            v343 = Long.valueOf(v12);
            v12[0] = /*value unresolved*/ null;
            self.o(v12);
            return;
            // goto LABEL_409;
            return;
        }
        // label LABEL_409:
    }

    // native EA: 0x46ef40227a30  (()V)
    // lift confidence: medium
    public void r() {
            long v10;
            long v14;
            long v19;
            long v20;
            long v28;
            long v32;
            long v37;
            long v38;
            long v44;
            long v46;
            long v52;
            long v60;
            long v71;
            long v74;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v101;
            long v112;
            long v115;
            long v117;
            long v123;
            long v129;

        if (((int)(NativeSupport.raw(63612, v129))) == 0) {
            v44 = Object.lookup();
            return;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v52 = MethodType.methodType();
            return;
            v44.findStatic();
            v60 = new Class[4];
            v60[0] = Object.class;
            v60[1] = Boolean.TYPE;
            v71 = GetStaticObjectField(Long.class);
            v60[2] = v71;
            v60[3] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v44;
            v76[1] = "\u00ba";
            v76[2] = v74;
            v129 = InternalUtil.invokeMethodHandle();
            v129 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 63612, v82);
        }
        v10 = new Object[4];
        v10[0] = self.I;
        v14 = Boolean.valueOf();
        v10[1] = v14;
        v19 = Long.valueOf();
        v10[2] = v19;
        v20 = Long.valueOf();
        v10[3] = v20;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63614, v129))) == 0) {
            v85 = Object.lookup();
            return;
            v87 = new Class[3];
            v87[0] = MethodHandles.Lookup.class;
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v93 = MethodType.methodType();
            return;
            v85.findStatic();
            v101 = new Class[4];
            v101[0] = Object.class;
            v101[1] = Boolean.TYPE;
            v112 = GetStaticObjectField(Long.class);
            v101[2] = v112;
            v101[3] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v85;
            v117[1] = "\u00ba";
            v117[2] = v115;
            v129 = InternalUtil.invokeMethodHandle();
            v129 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 63614, v123);
        }
        v28 = new Object[4];
        v28[0] = self.M;
        v32 = Boolean.valueOf();
        v28[1] = v32;
        v37 = Long.valueOf();
        v28[2] = v37;
        v38 = Long.valueOf();
        v28[3] = v38;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef40229020  ((F)V)
    // lift confidence: low
    public void I(float arg0) {
            long v10;
            long v15;
            long v19;
            long v24;
            long v25;
            long v42;
            long v44;
            long v50;
            long v59;
            long v70;
            long v73;
            long v75;
            long v81;
            long v85;
            long v88;
            long v89;

        v10 = SW.c ^ 0x7ECD8A936F4C;
        v88.m256i_i64[0] = SW.c ^ 0x7ECD8A936F4C;
        *v88.m256i_i32 = arg0;
        v88.m256i_i64[1] = 0x95D03D7AF05D2124;
        v88.m256i_i64[2] = SW.c ^ 0x3F510081AAD0;
        if (((int)(NativeSupport.raw(63615, v85))) == 0) {
            v42 = Object.lookup();
            return;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v50 = MethodType.methodType();
            v42.findStatic();
            v59 = new Class[4];
            v59[0] = Object.class;
            v59[1] = Float.TYPE;
            v70 = GetStaticObjectField(Long.class);
            v59[2] = v70;
            v59[3] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v42;
            v75[1] = "\u00ba";
            v75[2] = v73;
            v85 = InternalUtil.invokeMethodHandle();
            v85 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 63615, v81);
        }
        v15 = new Object[4];
        v15[0] = self.A;
        v19 = Float.valueOf();
        v15[1] = v19;
        v24 = Long.valueOf();
        v15[2] = v24;
        v25 = Long.valueOf();
        v15[3] = v25;
        InternalUtil.invokeSpread();
        v88.m256i_i64[0] = v10;
        v88.m256i_i32[2] = -1;
        v88.m256i_i64[2] = new Object[2];
        if (v88.m256i_i64[2] != 0) {
            *(v88.m256i_u64[2]) = *(v88.m256i_u64[1]);
            v88.m256i_i64[1] = v88.m256i_i64[3];
            v88.m256i_i64[2] = v88.m256i_i64[3];
            v88.m256i_i64[3] = v88.m256i_i64[2];
            v88.m256i_i64[3] = Integer.valueOf(v88.m256i_u64[3]);
            v89 = 1;
            v88.m256i_i64[3] = v89;
            if (v88.m256i_i64[2] == 0) {
                // label LABEL_70:
                return;
            }
            v88.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v88.m256i_u64[1]) = *v88.m256i_i8;
            v88.m256i_i64[0] = v88.m256i_i64[2];
            *(v88.m256i_u64[2]) = *(v88.m256i_u64[1]);
            v88.m256i_i64[1] = v88.m256i_i64[3];
            v88.m256i_i64[2] = Long.valueOf(v88.m256i_u64[2]);
            v88.m256i_i32[6] = 0;
            v88.m256i_i64[2] = v88.m256i_i64[3];
            v88.m256i_i64[3] = v88.m256i_i64[2];
            v88.m256i_i64[1][0] = /*value unresolved*/ null;
            self.o(v88);
            return;
            // goto LABEL_70;
        }
    }

    // native EA: 0x46ef40229f20  ((F)V)
    // lift confidence: low
    public void r(float arg0) {
            long v10;
            long v15;
            long v19;
            long v24;
            long v25;
            long v42;
            long v44;
            long v50;
            long v59;
            long v70;
            long v73;
            long v75;
            long v81;
            long v85;
            long v88;
            long v89;

        v10 = SW.c ^ 0x7ECD8A936F4C;
        v88.m256i_i64[0] = SW.c ^ 0x7ECD8A936F4C;
        *v88.m256i_i32 = arg0;
        v88.m256i_i64[1] = 0xE02F36A3139D54DB;
        v88.m256i_i64[2] = SW.c ^ 0x3488E341DF2F;
        if (((int)(NativeSupport.raw(63617, v85))) == 0) {
            v42 = Object.lookup();
            return;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v50 = MethodType.methodType();
            v42.findStatic();
            v59 = new Class[4];
            v59[0] = Object.class;
            v59[1] = Float.TYPE;
            v70 = GetStaticObjectField(Long.class);
            v59[2] = v70;
            v59[3] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v42;
            v75[1] = "\u00ba";
            v75[2] = v73;
            v85 = InternalUtil.invokeMethodHandle();
            v85 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 63617, v81);
        }
        v15 = new Object[4];
        v15[0] = self.E;
        v19 = Float.valueOf();
        v15[1] = v19;
        v24 = Long.valueOf();
        v15[2] = v24;
        v25 = Long.valueOf();
        v15[3] = v25;
        InternalUtil.invokeSpread();
        v88.m256i_i64[0] = v10;
        v88.m256i_i32[2] = -1;
        v88.m256i_i64[2] = new Object[2];
        if (v88.m256i_i64[2] != 0) {
            *(v88.m256i_u64[2]) = *(v88.m256i_u64[1]);
            v88.m256i_i64[1] = v88.m256i_i64[3];
            v88.m256i_i64[2] = v88.m256i_i64[3];
            v88.m256i_i64[3] = v88.m256i_i64[2];
            v88.m256i_i64[3] = Integer.valueOf(v88.m256i_u64[3]);
            v89 = 1;
            v88.m256i_i64[3] = v89;
            if (v88.m256i_i64[2] == 0) {
                // label LABEL_70:
                return;
            }
            v88.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v88.m256i_u64[1]) = *v88.m256i_i8;
            v88.m256i_i64[0] = v88.m256i_i64[2];
            *(v88.m256i_u64[2]) = *(v88.m256i_u64[1]);
            v88.m256i_i64[1] = v88.m256i_i64[3];
            v88.m256i_i64[2] = Long.valueOf(v88.m256i_u64[2]);
            v88.m256i_i32[6] = 0;
            v88.m256i_i64[2] = v88.m256i_i64[3];
            v88.m256i_i64[3] = v88.m256i_i64[2];
            v88.m256i_i64[1][0] = /*value unresolved*/ null;
            self.o(v88);
            return;
            // goto LABEL_70;
        }
    }

    // native EA: 0x46ef4022ae20  ((F)V)
    // lift confidence: low
    public void V(float arg0) {
            long v10;
            long v15;
            long v19;
            long v24;
            long v25;
            long v42;
            long v44;
            long v50;
            long v59;
            long v70;
            long v73;
            long v75;
            long v81;
            long v85;
            long v88;
            long v89;

        v10 = SW.c ^ 0x7ECD8A936F4C;
        v88.m256i_i64[0] = SW.c ^ 0x7ECD8A936F4C;
        *v88.m256i_i32 = arg0;
        v88.m256i_i64[1] = 0xBCE579E37DBE0811;
        v88.m256i_i64[2] = SW.c ^ 0x7BC88D6283E5;
        if (((int)(NativeSupport.raw(63618, v85))) == 0) {
            v42 = Object.lookup();
            return;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v50 = MethodType.methodType();
            v42.findStatic();
            v59 = new Class[4];
            v59[0] = Object.class;
            v59[1] = Float.TYPE;
            v70 = GetStaticObjectField(Long.class);
            v59[2] = v70;
            v59[3] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v42;
            v75[1] = "\u00ba";
            v75[2] = v73;
            v85 = InternalUtil.invokeMethodHandle();
            v85 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 63618, v81);
        }
        v15 = new Object[4];
        v15[0] = self.f;
        v19 = Float.valueOf();
        v15[1] = v19;
        v24 = Long.valueOf();
        v15[2] = v24;
        v25 = Long.valueOf();
        v15[3] = v25;
        InternalUtil.invokeSpread();
        v88.m256i_i64[0] = v10;
        v88.m256i_i32[2] = -1;
        v88.m256i_i64[2] = new Object[2];
        if (v88.m256i_i64[2] != 0) {
            *(v88.m256i_u64[2]) = *(v88.m256i_u64[1]);
            v88.m256i_i64[1] = v88.m256i_i64[3];
            v88.m256i_i64[2] = v88.m256i_i64[3];
            v88.m256i_i64[3] = v88.m256i_i64[2];
            v88.m256i_i64[3] = Integer.valueOf(v88.m256i_u64[3]);
            v89 = 1;
            v88.m256i_i64[3] = v89;
            if (v88.m256i_i64[2] == 0) {
                // label LABEL_70:
                return;
            }
            v88.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v88.m256i_u64[1]) = *v88.m256i_i8;
            v88.m256i_i64[0] = v88.m256i_i64[2];
            *(v88.m256i_u64[2]) = *(v88.m256i_u64[1]);
            v88.m256i_i64[1] = v88.m256i_i64[3];
            v88.m256i_i64[2] = Long.valueOf(v88.m256i_u64[2]);
            v88.m256i_i32[6] = 0;
            v88.m256i_i64[2] = v88.m256i_i64[3];
            v88.m256i_i64[3] = v88.m256i_i64[2];
            v88.m256i_i64[1][0] = /*value unresolved*/ null;
            self.o(v88);
            return;
            // goto LABEL_70;
        }
    }

    // native EA: 0x46ef4022bd20  ((F)V)
    // lift confidence: low
    public void v(float arg0) {
            long v10;
            long v15;
            long v19;
            long v24;
            long v25;
            long v42;
            long v44;
            long v50;
            long v59;
            long v70;
            long v73;
            long v75;
            long v81;
            long v85;
            long v88;
            long v89;

        v10 = SW.c ^ 0x7ECD8A936F4C;
        v88.m256i_i64[0] = SW.c ^ 0x7ECD8A936F4C;
        *v88.m256i_i32 = arg0;
        v88.m256i_i64[1] = 0x70C16C64EC71C435;
        v88.m256i_i64[2] = SW.c ^ 0x6E4F1CAD4FC1;
        if (((int)(NativeSupport.raw(63620, v85))) == 0) {
            v42 = Object.lookup();
            return;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v50 = MethodType.methodType();
            v42.findStatic();
            v59 = new Class[4];
            v59[0] = Object.class;
            v59[1] = Float.TYPE;
            v70 = GetStaticObjectField(Long.class);
            v59[2] = v70;
            v59[3] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v42;
            v75[1] = "\u00ba";
            v75[2] = v73;
            v85 = InternalUtil.invokeMethodHandle();
            v85 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 63620, v81);
        }
        v15 = new Object[4];
        v15[0] = self.R;
        v19 = Float.valueOf();
        v15[1] = v19;
        v24 = Long.valueOf();
        v15[2] = v24;
        v25 = Long.valueOf();
        v15[3] = v25;
        InternalUtil.invokeSpread();
        v88.m256i_i64[0] = v10;
        v88.m256i_i32[2] = -1;
        v88.m256i_i64[2] = new Object[2];
        if (v88.m256i_i64[2] != 0) {
            *(v88.m256i_u64[2]) = *(v88.m256i_u64[1]);
            v88.m256i_i64[1] = v88.m256i_i64[3];
            v88.m256i_i64[2] = v88.m256i_i64[3];
            v88.m256i_i64[3] = v88.m256i_i64[2];
            v88.m256i_i64[3] = Integer.valueOf(v88.m256i_u64[3]);
            v89 = 1;
            v88.m256i_i64[3] = v89;
            if (v88.m256i_i64[2] == 0) {
                // label LABEL_70:
                return;
            }
            v88.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v88.m256i_u64[1]) = *v88.m256i_i8;
            v88.m256i_i64[0] = v88.m256i_i64[2];
            *(v88.m256i_u64[2]) = *(v88.m256i_u64[1]);
            v88.m256i_i64[1] = v88.m256i_i64[3];
            v88.m256i_i64[2] = Long.valueOf(v88.m256i_u64[2]);
            v88.m256i_i32[6] = 0;
            v88.m256i_i64[2] = v88.m256i_i64[3];
            v88.m256i_i64[3] = v88.m256i_i64[2];
            v88.m256i_i64[1][0] = /*value unresolved*/ null;
            self.o(v88);
            return;
            // goto LABEL_70;
        }
    }

    // native EA: 0x46ef4022cc20  ((La/od;)V)
    // lift confidence: high
    public void o(od arg0) {
        if (self != 0) {
            self.t(arg0);
        }
    }

    // native EA: 0x46ef4022cd00  (()V)
    // lift confidence: low
    public void z() {
            long v8;
            long v12;
            long v17;
            long v18;
            long v22;
            byte v24;
            long v28;
            long v33;
            long v34;
            long v35;
            long v36;
            long v37;
            long v42;
            long v44;
            long v51;
            long v59;
            long v60;
            long v68;
            long v69;
            long v75;
            long v84;
            long v85;
            long v86;

        v8 = SW.c ^ 0x654283605E2B;
        if (((int)(NativeSupport.raw(63622, v85))) == 0) {
            v42 = Object.lookup();
            return;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v51 = MethodType.methodType();
            v86 = v42.findStatic();
            v59 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v59, 0, Object.class);
            v59[1] = Long.TYPE;
            v59[2] = Long.TYPE;
            v68 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v42;
            v69[1] = "\u00ba";
            v69[2] = v68;
            v85 = InternalUtil.invokeMethodHandle();
            v85 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(a1, 63622, v75);
        }
        v12 = new Object[3];
        v12[0] = self.P;
        v17 = Long.valueOf();
        v12[1] = v17;
        v18 = Long.valueOf();
        v12[2] = v18;
        v22 = InternalUtil.invokeSpread();
        v24 = v22 instanceof od;
        if (v24 == 0) {
            // goto LABEL_77;
        }
        if (self.r == 0) {
            // goto LABEL_79;
        }
        self.r.V(v22);
        return;
        v28 = (int)v8;
        v84 = 2;
        v33 = Integer.valueOf(v28);
        if (((int)v8) == 0) {
            // goto LABEL_79;
        }
        // [invalid target] (int)v8[0] = /*value unresolved*/ null;
        v34 = v8 >> 16;
        v35 = Integer.valueOf(v34);
        if (v8 <= > 16) {
            // goto LABEL_79;
        }
        v8 >> 16[0] = /*value unresolved*/ null;
        v36 = SW.c >> 48;
        v37 = Integer.valueOf(v36);
        if (SW.c <= > 48) {
            // label LABEL_79:
            // label LABEL_77:
            return;
        }
        SW.c >> 48[0] = /*value unresolved*/ null;
        self.s(SW.c >> 48);
        return;
        // goto LABEL_79;
    }

    // native EA: 0x46ef4022dc40  ((I)V)
    // lift confidence: low
    public void X(int arg0) {
            long v10;
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v28;
            long v33;
            long v35;
            long v40;
            int v45;
            long v46;
            long v47;
            long v48;
            long v49;
            long v53;
            long v56;
            long v61;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v85;
            long v88;
            long v90;
            long v95;
            long v96;
            long v100;
            long v101;
            long v105;
            long v107;
            long v114;
            long v119;
            long v128;
            long v130;
            long v136;
            long v144;
            long v146;

        v10 = SW.c ^ 0x5607D453D039;
        v11 = SW.c ^ 0x654283605E2B;
        if (((int)(NativeSupport.raw(63624, v144))) == 0) {
            v146 = Object.lookup();
            return;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v61 = MethodType.methodType();
            v146 = v146.findStatic();
            return;
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v146;
            v76[1] = "G";
            v76[2] = v74;
            v144 = InternalUtil.invokeMethodHandle();
            v144 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v144);
            v144 = sub_46EF4360ED20(a1, 63624, v82);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        return;
        v28 = Long.valueOf();
        // [invalid target] SW.c ^ 0x1CFC24BA4F9[0] = /*value unresolved*/ null;
        v33 = Integer.valueOf(arg0);
        if (arg0 == 0) {
            // goto LABEL_104;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_104;
        }
        if (v23 == 0) {
            // goto LABEL_44;
        }
        v35 = self.E(arg0);
        if ((self.E(arg0)) == 0) {
            return;
        }
        if (self == 0) {
            v84 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_139;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_89:
                v85 = NativeSupport.exceptionOccurred();
                // goto LABEL_90;
            }
        }
        if (SW.class == 0) {
            // goto LABEL_89;
        }
        if (self.r == 0) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (yK.class == 0) {
            // goto LABEL_89;
        }
        if (self.C == 0) {
            // goto LABEL_89;
        }
        if (v35 != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (Oz.class == 0) {
                // goto LABEL_89;
            }
            if (self.g == 0) {
                // goto LABEL_89;
            }
            if (self.r != 0) {
                self.r.g(v35.C());
                // label LABEL_44:
                return;
                v40 = (int)v11;
                v45 = Integer.valueOf(v40);
                if (((int)v11) != 0) {
        // [invalid target] (int)v11[0] = /*value unresolved*/ null;
                    v46 = v11 >> 16;
                    v47 = Integer.valueOf(v46);
                    if (v11 >> 16) {
                        v11 >> 16[0] = /*value unresolved*/ null;
                        v48 = SW.c >> 48;
                        v49 = Integer.valueOf(v48);
                        if (SW.c >> 48) {
                            SW.c >> 48[0] = /*value unresolved*/ null;
                            self.s(SW.c >> 48);
                            return;
                        }
                    }
                }
                // goto LABEL_104;
                // goto LABEL_89;
            }
        }
        v84 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_89;
        // label LABEL_139:
        v85 = NativeSupport.raw(a1);
        // label LABEL_90:
        v88 = env;
        if (NumberFormatException.class != 0) {
            if ((NativeSupport.raw(a1, v85, NumberFormatException.class)) != 0) {
                if (((int)(NativeSupport.raw(63630, v144))) == 0) {
                    v105 = Object.lookup();
                    return;
                    v107 = new Class[3];
                    v107[0] = MethodHandles.Lookup.class;
                    v107[1] = String.class;
                    v107[2] = MethodType.class;
                    v114 = MethodType.methodType();
                    return;
                    v105.findStatic();
                    return;
                    v119 = new Class[3];
                    v119[0] = Object.class;
                    v119[1] = Long.TYPE;
                    v119[2] = Long.TYPE;
                    v128 = MethodType.methodType();
                    v130 = new Object[3];
                    v130[0] = v105;
                    v130[1] = "G";
                    v130[2] = v128;
                    v144 = InternalUtil.invokeMethodHandle();
                    v144 = InternalUtil.spreadOf();
                    v136 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(a1, 63630, v136);
                }
                v90 = new Object[3];
                v90[0] = v85;
                v95 = Long.valueOf();
                v90[1] = v95;
                v96 = Long.valueOf();
                v90[2] = v96;
                v100 = InternalUtil.invokeSpread();
                if (v100 != 0) {
                    v101 = env;
                    // label LABEL_108:
                    NativeSupport.raw(a1);
                    return;
                }
                // label LABEL_104:
                return;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v101 = env;
        // goto LABEL_108;
    }

    // native EA: 0x46ef4022f7b0  (([Ljava/lang/Object;)La/yK;)
    // lift confidence: low
     yK E(Object[] arg0) {
            byte v8;
            int v11;
            byte v17;
            long v19;
            long v24;
            long v29;
            long v31;
            long v32;
            long v36;
            int v38;
            long v43;
            long v45;
            long v52;
            long v60;
            long v69;
            long v71;
            long v77;
            long v80;
            long v85;
            long v86;
            long v90;
            int v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v101;
            long v104;
            long v107;
            long v109;
            long v115;
            long v119;
            long v120;
            long v125;
            long v128;
            long v130;
            long v136;
            long v138;
            long v142;
            long v148;
            long v149;
            long v153;
            long v155;
            byte v157;
            int v160;
            int v161;
            long v166;
            long v172;
            long v176;
            long v182;
            long v185;
            long v187;
            long v193;
            long v194;
            long v197;
            long v198;
            long v201;
            long v203;
            long v208;
            long v213;
            long v214;
            long v218;
            long v220;
            long v222;
            long v229;
            long v236;
            long v237;
            long v242;
            long v251;
            long v252;
            long v258;
            long v259;
            long v266;
            long v269;
            long v270;
            long v276;
            long v277;
            long v281;
            long v283;
            long v284;
            long v286;
            byte v287;
            long v289;
            long v296;
            long v298;
            long v303;
            long v304;
            long v309;
            long v311;
            long v315;
            long v316;
            long v319;
            long v325;
            long v326;
            long v330;
            long v333;
            long v335;
            long v342;
            long v347;
            long v350;
            long v358;
            long v360;
            long v366;
            long v368;
            long v370;
            long v373;
            long v375;
            long v381;
            long v384;
            long v388;
            long v394;
            long v396;
            long v401;

        if (arg0 == 0) {
            // goto LABEL_294;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_295;
        }
        if (Integer.class == 0) {
            // goto LABEL_297;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // goto LABEL_142;
        }
        if (Integer.class == 0) {
            // goto LABEL_297;
        }
        if (self.intValue == 0) {
            // goto LABEL_297;
        }
        if (arg0[0] == 0) {
            // goto LABEL_294;
        }
        v11 = arg0[0].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        if (Long.class == 0) {
            // goto LABEL_297;
        }
        v17 = arg0[1] instanceof Long;
        if (v17 == 0) {
            // label LABEL_142:
            // goto LABEL_143;
        }
        if (Long.class == 0) {
            // goto LABEL_297;
        }
        if (self.longValue == 0) {
            // goto LABEL_297;
        }
        if (arg0[1] == 0) {
            // goto LABEL_294;
        }
        v19 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        if (SW.class == 0) {
            // goto LABEL_297;
        }
        if (SW.c == 0) {
            // goto LABEL_297;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        if (((int)(NativeSupport.raw(63626, v394))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            if (lookup == 0) {
                // goto LABEL_297;
            }
            v396 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (CallSite.class == 0) {
                // goto LABEL_297;
            }
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v166 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            v166[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_297;
            }
            v166[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            v166[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_297;
            }
            v172 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            if (self.findStatic == 0) {
                // goto LABEL_297;
            }
            v396 = v396.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_297;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v176 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_297;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_297;
            }
            v182 = GetStaticObjectField(Long.class);
            v176[0] = v182;
            v176[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            v185 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            v187 = new Object[3];
            v187[0] = v396;
            v187[1] = "G";
            v187[2] = v185;
            if (InternalUtil.class == 0) {
                // goto LABEL_297;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_297;
            }
            v394 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_297;
            }
            v394 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            v193 = NewGlobalRef(v394);
            v394 = sub_46EF4360ED20(a1, 63626, v193);
        }
        if (Object.class == 0) {
            // goto LABEL_297;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_297;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_297;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        v31 = v19 ^ SW.c;
        v32 = Long.valueOf();
        v24[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_297;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_297;
        }
        v36 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_297;
        }
        while (1) {
            v396 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_297;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
            }
            if (SW.class == 0) {
                // goto LABEL_297;
            }
            if (self.F == 0) {
                // goto LABEL_297;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (((int)(NativeSupport.raw(63627, v394))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_297;
                }
                if (lookup == 0) {
                    // goto LABEL_297;
                }
                v43 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                // goto LABEL_297;
                if (Class.class == 0) {
                    // goto LABEL_297;
                }
                v45 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_297;
                }
                v45[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_297;
                }
                v45[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_297;
                }
                v45[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_297;
                }
                v52 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                // goto LABEL_297;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_297;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_297;
                }
                v401 = v43.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                if (Integer.class == 0) {
                    // goto LABEL_297;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_297;
                }
                if (Class.class == 0) {
                    // goto LABEL_297;
                }
                v60 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_297;
                }
                v60[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_297;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_297;
                }
                v60[1] = Long.TYPE;
                v60[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_297;
                }
                v69 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                if (Object.class == 0) {
                    // goto LABEL_297;
                }
                v71 = new Object[3];
                v71[0] = v43;
                v71[1] = "\u00ba";
                v71[2] = v69;
                if (InternalUtil.class == 0) {
                    // goto LABEL_297;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_297;
                }
                v394 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_297;
                }
                v394 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                v77 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 63627, v77);
            }
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            v80 = new Object[3];
            v80[0] = self.F;
            if (Long.class == 0) {
                // goto LABEL_297;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_297;
            }
            v85 = Long.valueOf();
            v80[1] = v85;
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            v86 = Long.valueOf();
            v80[2] = v86;
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_297;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_297;
            }
            v90 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (Integer.class == 0) {
                // goto LABEL_297;
            }
            if (self.intValue == 0) {
                // goto LABEL_297;
            }
            v92 = v90.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (((int)v396) >= v92) {
                if (v31 > 0) {
                    if (0 == 0) {
                        return null;
                    }
                    v198 = env;
                    // label LABEL_230:
                    NativeSupport.raw(a1, 0);
                    return null;
                }
                if (0 < 0xFF) {
                    // label LABEL_225:
        }
                // label LABEL_226:
                if (yK.class == 0) {
                    // goto LABEL_297;
                }
                if ((self instanceof yK) != 0) {
                    if (0 == 0) {
                        return null;
                    }
                    v198 = env;
                    // goto LABEL_230;
                }
                // label LABEL_143:
                // goto LABEL_295;
            }
            if (v31 <= 0) {
                // goto LABEL_225;
            }
            if (self == 0) {
                v94 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_172;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
            }
            if (SW.class == 0) {
                // label LABEL_171:
                v194 = NativeSupport.exceptionOccurred();
                // label LABEL_173:
                v197 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_342;
                }
                if ((NativeSupport.raw(a1, v194, NumberFormatException.class)) == 0) {
                    // goto LABEL_343;
                }
                // label LABEL_239:
                if (((int)(NativeSupport.raw(63631, v394))) != 0) {
                    // goto LABEL_240;
                }
                if (Object.class == 0) {
                    // goto LABEL_255;
                }
                if (lookup == 0) {
                    // goto LABEL_255;
                }
                v286 = Object.lookup();
                // goto LABEL_255;
                v269 = env;
                if (Class.class == 0) {
                    // goto LABEL_279;
                }
                v289 = NativeSupport.raw(a1, 3, Class.class, 0);
                v269 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_279;
                }
                NativeSupport.raw(a1, v289, 0, MethodHandles.Lookup.class);
                v269 = env;
                if (String.class == 0) {
                    // goto LABEL_279;
                }
                NativeSupport.raw(a1, v289, 1, String.class);
                v269 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_279;
                }
                NativeSupport.raw(a1, v289, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_255;
                }
                v296 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
                // goto LABEL_255;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_255;
                }
                v298 = env;
                if (self.findStatic == 0) {
                    v284 = NativeSupport.raw(a1);
                    // goto LABEL_280;
                }
                v388 = NativeSupport.raw(a1, "c");
                v286.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_255:
                    v284 = NativeSupport.exceptionOccurred();
                    // goto LABEL_280;
                }
                if (NumberFormatException.class == 0) {
                    v330 = NativeSupport.exceptionOccurred();
                    // goto LABEL_293;
                }
                v303 = env;
                v304 = NativeSupport.raw(a1, 3, Class.class, 0, v388, v296, MethodHandles.Lookup.class);
                v303 = env;
                NativeSupport.raw(a1, v304, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_278:
                    v316 = NativeSupport.exceptionOccurred();
                    // goto LABEL_361;
                }
                v309 = env;
                if (Long.TYPE == 0) {
                    v316 = NativeSupport.raw(a1);
                    // goto LABEL_361;
                }
                v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v304[1] = v311;
                v304[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_278;
                }
                v315 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v303 = env;
                v375 = NativeSupport.raw(a1, 3, Object.class, 0, v304);
                v375[0] = v286;
                v375[1] = "G";
                v375[2] = v315;
                v394 = InternalUtil.invokeMethodHandle();
                v394 = InternalUtil.spreadOf();
                v381 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 63631, v381);
                // label LABEL_240:
                v269 = env;
                v270 = NativeSupport.raw(a1, 3, Object.class, 0);
                v270[0] = v194;
                if (Long.class == 0) {
                    // goto LABEL_255;
                }
                if (Long.class == 0) {
                    // goto LABEL_255;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_255;
                }
                v276 = Long.valueOf();
                v270[1] = v276;
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
                v277 = Long.valueOf();
                v270[2] = v277;
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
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
                v281 = InternalUtil.invokeSpread();
                v283 = env;
                if (NativeSupport.hasException()) {
                    v284 = NativeSupport.raw(a1);
                    // goto LABEL_280;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_255;
                }
                if (v281 != 0) {
                    Throw(v281);
                    // goto LABEL_255;
                }
                v373 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_255;
                v284 = NativeSupport.raw(a1);
                // label LABEL_280:
                v197 = env;
                if ((NativeSupport.raw(a1, v284, NumberFormatException.class)) == 0) {
                    // goto LABEL_343;
                }
                // goto LABEL_282;
                // label LABEL_342:
                NativeSupport.raw(a1);
                // goto LABEL_343;
                // label LABEL_279:
                v284 = NativeSupport.raw(a1);
                // goto LABEL_280;
                // goto LABEL_278;
                v316 = NativeSupport.raw(a1);
                // label LABEL_361:
                if ((v316 instanceof NumberFormatException) == 0) {
                    // goto LABEL_343;
                }
                // goto LABEL_282;
            }
            v94 = env;
            if (self.F == 0) {
                // label LABEL_172:
                v194 = NativeSupport.raw(a1);
                // goto LABEL_173;
            }
            v96 = NativeSupport.raw(a1, NumberFormatException.class, self.F);
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (v36 == 0) {
                // goto LABEL_180;
            }
            if (((int)(NativeSupport.raw(63628, v394))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_236;
                }
                if (lookup == 0) {
                    // goto LABEL_236;
                }
                v98 = Object.lookup();
                // goto LABEL_236;
                v100 = env;
                if (Class.class == 0) {
                    // goto LABEL_334;
                }
                v101 = NativeSupport.raw(a1, 3, Class.class, 0);
                v100 = env;
                // label LABEL_334:
                v259 = NativeSupport.raw(a1);
                // goto LABEL_237;
                NativeSupport.raw(a1, v101, 2, v104);
                if (methodType == 0) {
                    // goto LABEL_236;
                }
                v107 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_236;
                }
                // goto LABEL_236;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_236;
                }
                v109 = env;
                if (self.findStatic == 0) {
                    v259 = NativeSupport.raw(a1);
                    // goto LABEL_237;
                }
                v384 = NativeSupport.raw(a1, "c");
                v401 = v98.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_236;
                }
                if (Object.class == 0) {
                    // goto LABEL_236;
                }
                v100 = env;
                if (Class.class == 0) {
                    // goto LABEL_334;
                }
                v115 = NativeSupport.raw(a1, 4, Class.class, 0, v384, v107, MethodHandles.Lookup.class, v394);
                v115[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_236;
                }
                v119 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_259;
                }
                v120 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v115[1] = v120;
                if (Long.class == 0) {
                    // goto LABEL_236;
                }
                v119 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_259;
                }
                v125 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v115[2] = v125;
                v115[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_236;
                }
                v128 = Object.methodType();
                v100 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_334;
                }
                v130 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
                v130[0] = v98;
                v130[1] = "\u00ba";
                v130[2] = v128;
                if (InternalUtil.class == 0) {
                    // goto LABEL_236;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_236;
                }
                v394 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_236;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_236;
                }
                v394 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_236;
                }
                v136 = NewGlobalRef(v394);
                v394 = sub_46EF4360ED20(a1, 63628, v136);
            }
            v100 = env;
            if (Object.class == 0) {
                // goto LABEL_334;
            }
            v138 = NativeSupport.raw(a1, 4, Object.class, 0);
            v138[0] = v96;
            if (Integer.class == 0) {
                // goto LABEL_236;
            }
            if (Integer.class == 0) {
                // goto LABEL_236;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_236;
            }
            v142 = Integer.valueOf();
            v138[1] = v142;
            if (NativeSupport.hasException()) {
                // goto LABEL_236;
            }
            if (Long.class == 0) {
                // goto LABEL_236;
            }
            if (Long.class == 0) {
                // goto LABEL_236;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_236;
            }
            v148 = Long.valueOf();
            v138[2] = v148;
            if (NativeSupport.hasException()) {
                // goto LABEL_236;
            }
            v149 = Long.valueOf();
            v138[3] = v149;
            if (NativeSupport.hasException()) {
                // goto LABEL_236;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_236;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_236;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_236;
            }
            v153 = InternalUtil.invokeSpread();
            v155 = env;
            if (NativeSupport.hasException()) {
                v259 = NativeSupport.raw(a1);
                // label LABEL_237:
                v266 = env;
                if (NumberFormatException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_343;
                }
                if ((NativeSupport.raw(a1, v259, NumberFormatException.class)) == 0) {
                    v287 = v259 instanceof NumberFormatException;
                    // goto LABEL_257;
                }
                // goto LABEL_239;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_236;
            }
            v119 = env;
            if (yK.class == 0) {
                // goto LABEL_259;
            }
            v157 = NativeSupport.raw(a1, v153, yK.class);
            if (v157 == 0) {
                // label LABEL_234:
                v119 = env;
                if (ClassCastException.class != 0) {
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_236:
                    v259 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_259:
                    v259 = NativeSupport.raw(a1);
                }
                // goto LABEL_237;
            }
            if (yK.class == 0) {
                // goto LABEL_236;
            }
            if (self.D == 0) {
                // goto LABEL_236;
            }
            if (v153 == 0) {
                // goto LABEL_234;
            }
            v160 = v153.D();
            if (NativeSupport.hasException()) {
                // goto LABEL_236;
            }
            if (v160 == v11) {
                break;
            }
            if (0 >= 0xFF) {
            } else {
                v161 = 0 + 1;
            }
            v38 = v304 + 1;
        }
        // goto LABEL_329;
        v368 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_338:
            v370 = NativeSupport.exceptionOccurred();
            // goto LABEL_340;
        }
        // label LABEL_329:
        if (SW.class == 0) {
            // goto LABEL_338;
        }
        v368 = env;
        v201 = NativeSupport.raw(a1, NumberFormatException.class, self.F);
        if (NativeSupport.hasException()) {
            // goto LABEL_338;
        }
        // label LABEL_180:
        if (((int)(NativeSupport.raw(63638, v394))) != 0) {
            // label LABEL_181:
            v203 = new Object[4];
            v203[0] = v201;
            v208 = Integer.valueOf();
            v203[1] = v208;
            v213 = Long.valueOf();
            v203[2] = v213;
            v214 = Long.valueOf();
            v203[3] = v214;
            v218 = InternalUtil.invokeSpread();
            // goto LABEL_226;
        } else {
            v220 = Object.lookup();
            v222 = new Class[3];
            v222[0] = MethodHandles.Lookup.class;
            v222[1] = String.class;
            v222[2] = MethodType.class;
            v229 = MethodType.methodType();
            v220.findStatic();
            v236 = new Class[4];
            v237 = env;
            NativeSupport.raw(a1, v236, 0, Object.class);
            v242 = env;
            NativeSupport.raw(a1, v236, 1, Integer.TYPE);
            v236[2] = Long.TYPE;
            v236[3] = Long.TYPE;
            v251 = MethodType.methodType();
            v252 = new Object[3];
            v252[0] = v220;
            v252[1] = "\u00ba";
            v252[2] = v251;
            v394 = InternalUtil.invokeMethodHandle();
            v394 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v394);
            v394 = sub_46EF4360ED20(a1, 63638, v258);
            // goto LABEL_181;
        }
        // goto LABEL_297;
        v370 = NativeSupport.raw(a1);
        // label LABEL_340:
        v197 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_342;
        }
        v287 = NativeSupport.raw(a1, v370, NumberFormatException.class);
        // label LABEL_257:
        if (v287 == 0) {
            // label LABEL_343:
            Throw(v370);
            // goto LABEL_297;
        }
        // label LABEL_282:
        if (((int)(NativeSupport.raw(63635, v394))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            if (lookup == 0) {
                // goto LABEL_297;
            }
            v333 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_297;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v335 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            v335[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_297;
            }
            v335[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            v335[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_297;
            }
            v342 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_297;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            if (self.findStatic == 0) {
                // goto LABEL_297;
            }
            v333.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            // goto LABEL_297;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v347 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            v350 = env;
            NativeSupport.raw(a1, v347, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_297;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_297;
            }
            v347[1] = Long.TYPE;
            v347[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            v358 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            v360 = new Object[3];
            v360[0] = v333;
            v360[1] = "G";
            v360[2] = v358;
            if (InternalUtil.class == 0) {
                // goto LABEL_297;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_297;
            }
            v394 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_297;
            }
            v394 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_297;
            }
            v366 = NewGlobalRef(v394);
            v394 = sub_46EF4360ED20(a1, 63635, v366);
        }
        v319 = new Object[3];
        v319[0] = v370;
        v325 = Long.valueOf();
        v319[1] = v325;
        v326 = Long.valueOf();
        v319[2] = v326;
        v330 = InternalUtil.invokeSpread();
        if (v330 != 0) {
            // label LABEL_293:
            Throw(v330);
            // goto LABEL_297;
        }
        // label LABEL_294:
        // label LABEL_295:
        // label LABEL_297:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef402339a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void s(Object[] arg0) {
            byte v11;
            int v15;
            int v18;
            int v22;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v51;
            int v60;
            long v68;
            long v69;
            long v76;
            long v82;
            byte v88;
            int v95;
            long v102;
            int v114;
            long v116;
            long v118;
            long v120;
            long v122;
            long v130;
            long v135;
            long v140;
            long v146;
            long v148;
            long v152;
            long v154;
            long v156;
            long v163;
            long v171;
            long v181;
            long v183;
            long v187;
            long v189;
            long v194;
            long v195;
            int v201;
            long v205;
            long v207;
            long v210;
            long v216;
            long v219;
            long v225;
            long v228;
            long v230;
            long v236;
            long v238;
            long v239;
            long v240;
            long v242;
            long v245;
            long v246;
            long v252;
            long v253;
            long v257;
            byte v259;
            long v261;
            long v262;
            long v266;
            long v268;
            long v271;
            long v275;
            long v277;
            long v283;
            long v284;
            long v289;
            long v291;
            long v294;
            long v295;
            long v297;
            long v299;
            long v304;
            long v305;
            long v309;
            long v311;
            long v313;
            long v320;
            long v325;
            long v334;
            long v336;
            long v342;
            long v346;
            long v349;
            long v355;
            long v361;
            long v365;
            long v367;
            long v370;
            long v376;
            Object[] v377 = new Object[5];
            long v378;
            long v380;
            long v382;
            long v383;
            long v384;
            int v397;
            long v406;
            long v407;
            long v408;

        if (arg0 == 0) {
            // goto LABEL_402;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_403;
        }
        if (Integer.class == 0) {
            // goto LABEL_405;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_237:
            // label LABEL_238:
            // goto LABEL_403;
        }
        if (Integer.class == 0) {
            // goto LABEL_405;
        }
        if (self.intValue == 0) {
            // goto LABEL_405;
        }
        if (arg0[1] == 0) {
            // goto LABEL_402;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v15 = arg0[1].intValue();
        if (arg0 == 0) {
            // goto LABEL_402;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // goto LABEL_239;
        }
        if (arg0[0] == 0) {
            // goto LABEL_402;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v18 = arg0[0].intValue();
        if (arg0 == 0) {
            // goto LABEL_402;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // label LABEL_239:
            // goto LABEL_238;
        }
        if (arg0[2] == 0) {
            // label LABEL_402:
            // label LABEL_403:
            // goto LABEL_405;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v22 = arg0[2].intValue();
        v376 = ((LOWORD(LOWORD(arg0[2].intValue()))) | (v18 << 48)) | (((long)v15) << 16);
        if (SW.class == 0) {
            // goto LABEL_405;
        }
        if (SW.c == 0) {
            // goto LABEL_405;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v26 = v376 ^ SW.c;
        if (((int)(NativeSupport.raw(63629, v378))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_405;
            }
            if (lookup == 0) {
                // goto LABEL_405;
            }
            v205 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            // goto LABEL_405;
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v207 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_405;
            }
            v210 = env;
            NativeSupport.raw(a1, v207, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_405;
            }
            v207[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            v207[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_405;
            }
            v216 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_405;
            }
            if (self.findStatic == 0) {
                // goto LABEL_405;
            }
            v380 = v205.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            // goto LABEL_405;
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v219 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_405;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_405;
            }
            v225 = GetStaticObjectField(Long.class);
            v219[0] = v225;
            v219[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            v228 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (Object.class == 0) {
                // goto LABEL_405;
            }
            v230 = new Object[3];
            v230[0] = v205;
            v230[1] = "G";
            v230[2] = v228;
            if (InternalUtil.class == 0) {
                // goto LABEL_405;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_405;
            }
            v378 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_405;
            }
            v378 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
            v236 = NewGlobalRef(v378);
            v378 = sub_46EF4360ED20(a1, 63629, v236);
        }
        if (Object.class == 0) {
            // goto LABEL_405;
        }
        v28 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_405;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_405;
        }
        v33 = Long.valueOf();
        v28[0] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        v34 = Long.valueOf();
        v28[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_405;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_405;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (v38 != 0) {
            if (self == 0) {
                v238 = env;
                if (NullPointerException.class == 0) {
                    v240 = NativeSupport.raw(a1);
                    v242 = env;
                    if ((NativeSupport.raw(a1, v240, NumberFormatException.class)) == 0) {
                        if ((v240 instanceof NumberFormatException) != 0) {
                            // label LABEL_325:
                            // goto LABEL_326;
                        }
                        // label LABEL_367:
                        Throw(v240);
                        // goto LABEL_405;
                    }
                    // label LABEL_271:
                    if (((int)(NativeSupport.raw(63632, v378))) != 0) {
                        // goto LABEL_272;
                    }
                    // label LABEL_292:
                    v262 = NativeSupport.exceptionOccurred();
                    // label LABEL_322:
                    v297 = env;
                    if (NumberFormatException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_367;
                    }
                    v259 = NativeSupport.raw(a1, v262, NumberFormatException.class);
                    // goto LABEL_324;
                    v245 = env;
                    if (Class.class == 0) {
                        // goto LABEL_321;
                    }
                    v268 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v245 = env;
                    // label LABEL_321:
                    v262 = NativeSupport.raw(a1);
                    // goto LABEL_322;
                    NativeSupport.raw(a1, v268, 2, v271);
                    if (methodType == 0) {
                        // goto LABEL_292;
                    }
                    v275 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_292;
                    }
                    // goto LABEL_292;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_292;
                    }
                    v277 = env;
                    if (self.findStatic == 0) {
                        v262 = NativeSupport.raw(a1);
                        // goto LABEL_322;
                    }
                    v370 = NativeSupport.raw(a1, "c");
                    v261.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_292;
                    }
                    v283 = env;
                    v284 = NativeSupport.raw(a1, 3, Class.class, 0, v370, v275);
                    v283 = env;
                    NativeSupport.raw(a1, v284, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_320;
                    }
                    v289 = env;
                    if (Long.TYPE == 0) {
                        v295 = NativeSupport.raw(a1);
                        // goto LABEL_391;
                    }
                    v291 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v284[1] = v291;
                    v284[2] = Long.TYPE;
                    // label LABEL_320:
                    // label LABEL_391:
                    if ((v295 instanceof NumberFormatException) == 0) {
                        Throw(v295);
                        // goto LABEL_405;
                    }
                    // label LABEL_326:
                    if (((int)(NativeSupport.raw(63634, v378))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        if (lookup == 0) {
                            // goto LABEL_405;
                        }
                        v311 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v313 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        v313[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_405;
                        }
                        v313[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v313[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_405;
                        }
                        v320 = MethodType.methodType();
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
                        v311.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        // goto LABEL_405;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v325 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v325[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_405;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_405;
                        }
                        v325[1] = Long.TYPE;
                        v325[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        v334 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v336 = new Object[3];
                        v336[0] = v311;
                        v336[1] = "G";
                        v336[2] = v334;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_405;
                        }
                        v378 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_405;
                        }
                        v378 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_405;
                        }
                        v342 = NewGlobalRef(v378);
                        v378 = sub_46EF4360ED20(a1, 63634, v342);
                    }
                    v299 = new Object[3];
                    v299[0] = v295;
                    v304 = Long.valueOf();
                    v299[1] = v304;
                    v305 = Long.valueOf();
                    v299[2] = v305;
                    v309 = InternalUtil.invokeSpread();
                    if (v309 != 0) {
                        Throw();
                        // goto LABEL_405;
                    }
                    // goto LABEL_402;
                    // goto LABEL_405;
                    v283 = env;
                    v349 = NativeSupport.raw(a1, 3, Object.class, 0, v284);
                    v349[0] = v261;
                    v349[1] = "G";
                    v349[2] = v294;
                    v378 = InternalUtil.invokeMethodHandle();
                    v378 = InternalUtil.spreadOf();
                    v355 = NewGlobalRef(v378);
                    v378 = sub_46EF4360ED20(a1, 63632, v355);
                    // label LABEL_272:
                    v245 = env;
                    v246 = NativeSupport.raw(a1, 3, Object.class, 0, v28);
                    v246[0] = v309;
                    v252 = Long.valueOf();
                    v246[1] = v252;
                    v253 = Long.valueOf();
                    v246[2] = v253;
                    v257 = InternalUtil.invokeSpread();
                    if (v257 != 0) {
                        Throw();
                    } else {
                        v346 = env;
                        if (NullPointerException.class == 0) {
                            v262 = NativeSupport.raw(a1);
                            // goto LABEL_322;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_292;
                    // goto LABEL_321;
                    // goto LABEL_320;
                    v295 = NativeSupport.raw(a1);
                    // goto LABEL_391;
                    v240 = NativeSupport.exceptionOccurred();
                    // label LABEL_298:
                    // goto LABEL_367;
                    // label LABEL_297:
                    NativeSupport.raw(a1);
                    // goto LABEL_298;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_268;
                }
            }
            if (SW.class == 0) {
                // goto LABEL_268;
            }
            if (self.C == 0) {
                // goto LABEL_268;
            }
            v376 = v257.C;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (self == 0) {
                v266 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_268:
                    v239 = NativeSupport.exceptionOccurred();
                    // goto LABEL_269;
                }
            }
            if (self.r == 0) {
                // goto LABEL_268;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (Oz.class == 0) {
                // goto LABEL_268;
            }
            if (self.s == 0) {
                // goto LABEL_268;
            }
            if (self.r != 0) {
                if (((int)v376) == ((int)(self.r.s()))) {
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
                if (SW.class == 0) {
                    // goto LABEL_405;
                }
                if (self.r == 0) {
                    // goto LABEL_405;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                if (Oz.class == 0) {
                    // goto LABEL_405;
                }
                if (self.s == 0) {
                    // goto LABEL_405;
                }
                if (self.r == 0) {
                    // goto LABEL_402;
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
                if (SW.class == 0) {
                    // goto LABEL_405;
                }
                if (self.C == 0) {
                    // goto LABEL_405;
                }
                self.C = (int)(self.r.s());
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                // goto LABEL_61;
                // goto LABEL_268;
            }
            v266 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_268;
            // label LABEL_370:
            v239 = NativeSupport.raw(a1);
            // label LABEL_269:
            v242 = env;
            if ((NativeSupport.raw(a1, v239, NumberFormatException.class)) == 0) {
                v259 = v239 instanceof NumberFormatException;
                // label LABEL_324:
                if (v259 != 0) {
                    // goto LABEL_325;
                }
                // goto LABEL_367;
            }
            // goto LABEL_271;
            // goto LABEL_297;
        }
        // label LABEL_61:
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_405;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_405;
            }
        }
        if (SW.class == 0) {
            // goto LABEL_405;
        }
        if (self.r == 0) {
            // goto LABEL_405;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (Oz.class == 0) {
            // goto LABEL_405;
        }
        if (self.q == 0) {
            // goto LABEL_405;
        }
        if (self.r == 0) {
            // goto LABEL_402;
        }
        v376 = self.r.q();
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_405;
        }
        v51 = new ArrayList();
        if (v51 == 0) {
            // goto LABEL_405;
        }
        if (List.class == 0) {
            // goto LABEL_405;
        }
        if (self.size == 0) {
            // goto LABEL_405;
        }
        if (v376 == 0) {
            // goto LABEL_402;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (self. >= init>) {
            // goto LABEL_405;
        }
        if (v51 == 0) {
            // goto LABEL_402;
        }
        super.<init>(v376.size());
        v376 = 0;
        v380 = v22;
        v384 = v26 ^ 0x5189DCB4C490;
        v408 = v26 ^ 0x56EEAB830004;
        // label LABEL_80:
        if (v376 == 0) {
            // goto LABEL_402;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_405;
        }
        if (((int)v376) < ((int)(v376.size()))) {
            if (self.get == 0) {
                // goto LABEL_405;
            }
            if (v376 != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                if (od.class == 0) {
                    // goto LABEL_405;
                }
                if ((v376.get(0) instanceof od) != 0) {
                    if (Object.class == 0) {
                        // goto LABEL_405;
                    }
                    // goto LABEL_405;
                    v68 = v376.get(0);
                    v69 = v376.get(0);
                    if ((v376.get(0)) != 0) {
                        v69[0] = /*value unresolved*/ null;
                        // goto LABEL_94;
                        // goto LABEL_405;
                    }
                    // goto LABEL_402;
                }
                // goto LABEL_239;
            }
            // goto LABEL_402;
        }
        while (1) {
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
            }
            if (SW.class == 0) {
                break;
            }
            if (self.F == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)(NativeSupport.raw(63643, v378))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v383 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                if (Class.class == 0) {
                    break;
                }
                v102 = new Class[1];
                v102[0] = Object.class;
                if (MethodType.class == 0) {
                    break;
                }
                if (MethodType.methodType == 0) {
                    break;
                }
                v407 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (yK.class == 0) {
                    break;
                }
                if (MethodHandleNatives.class == 0) {
                    break;
                }
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v114 = ((long)(new Class[0])) >> 32;
                if (MethodType.class == 0) {
                    break;
                }
                v365 = (int)(v114 >>> 32);
                v116 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                v365 = 5;
                v406 = MethodHandleNatives.linkMethodHandleConstant();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Class.class == 0) {
                    break;
                }
                v118 = new Class[1];
                v118[0] = yK.class;
                if (MethodType.class == 0) {
                    break;
                }
                v120 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v122 = new Class[6];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v122[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v122[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v122[2] = MethodType.class;
                v122[3] = MethodType.class;
                if (MethodHandle.class == 0) {
                    break;
                }
                v122[4] = MethodHandle.class;
                if (MethodType.class == 0) {
                    break;
                }
                v122[5] = MethodType.class;
                v130 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                if (self.findStatic == 0) {
                    break;
                }
                v383 = v383.findStatic();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v367 = new Class[0];
                v135 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v140 = new Object[6];
                v140[0] = v383;
                v140[1] = "apply";
                v140[2] = v135;
                v140[3] = v407;
                v140[4] = v406;
                v140[5] = v120;
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v378 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v378 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v146 = NewGlobalRef(v378);
                v378 = sub_46EF4360ED20(a1, 63643, v146);
            }
            if (Object.class == 0) {
                break;
            }
            v148 = new Object[0];
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v152 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)(NativeSupport.raw(63645, v378))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v154 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v156 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v156[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v156[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v156[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    break;
                }
                v163 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                if (self.findStatic == 0) {
                    break;
                }
                v383 = v154.findStatic();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Void.class == 0) {
                    break;
                }
                if (Void.TYPE == 0) {
                    break;
                }
                if (Class.class == 0) {
                    break;
                }
                v171 = new Class[5];
                if (Object.class == 0) {
                    break;
                }
                v171[0] = Object.class;
                v171[1] = Object.class;
                v171[2] = Object.class;
                if (Long.class == 0) {
                    break;
                }
                if (Long.TYPE == 0) {
                    break;
                }
                v171[3] = Long.TYPE;
                v171[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    break;
                }
                v181 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v183 = new Object[3];
                v183[0] = v154;
                v183[1] = "\u00ba";
                v183[2] = v181;
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v378 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v378 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v187 = NewGlobalRef(v378);
                v378 = sub_46EF4360ED20(a1, 63645, v187);
            }
            if (Object.class == 0) {
                break;
            }
            v189 = new Object[5];
            v189[0] = self.F;
            v189[1] = v51;
            v189[2] = v152;
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v194 = Long.valueOf();
            v189[3] = v194;
            if (NativeSupport.hasException()) {
                break;
            }
            v195 = Long.valueOf();
            v189[4] = v195;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (Object.class == 0) {
                break;
            }
            break;
            if (((int)v380) > 0) {
                v361 = Long.valueOf(v408);
                v408[0] = /*value unresolved*/ null;
                if (self == 0) {
                    // goto LABEL_402;
                }
                self.X(v408);
                break;
            }
            v60 = 0 + 1;
            if ((0 + 1) >= 0x100) {
                v397 = v408;
                *((v397) + 1) = v361;
                v408 = v397;
        }
            // label LABEL_94:
            v382 = 0;
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            v76 = Long.valueOf(0);
            v408[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                break;
            }
            if (SW.class == 0) {
                break;
            }
            if (self.y == 0) {
                break;
            }
            if (self == 0) {
                // goto LABEL_402;
            }
            v376 = self.y(v408);
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)v380) <= 0) {
                if (v38 == 0) {
                    // goto LABEL_128;
                }
            } else {
                if (v38 == 0) {
                    break;
                }
            }
            if (v376 != 0) {
            } else {
                if (yK.class == 0) {
                    break;
                }
                v82 = new yK();
                if (v82 == 0) {
                    break;
                }
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                }
                if (SW.class == 0) {
                    break;
                }
                if (self.q == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                ++LODWORD(v377[3]);
                self.q = (int)self;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (List.class == 0) {
                    break;
                }
                if (self.get == 0) {
                    break;
                }
                if (v376 == 0) {
                    // goto LABEL_402;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                if (od.class == 0) {
                    break;
                }
                v88 = v376.get(0) instanceof od;
                if (v88 == 0) {
                    // goto LABEL_237;
                }
                if (yK.class == 0) {
                    break;
                }
                if (self. >= init>) {
                    break;
                }
                if (v82 == 0) {
                    // goto LABEL_402;
                }
                super.<init>(self, v376.get(0));
                if (NativeSupport.hasException()) {
                    break;
                }
            }
            // label LABEL_128:
            if (List.class == 0) {
                break;
            }
            if (self.add == 0) {
                break;
            }
            if (v51 == 0) {
                // goto LABEL_402;
            }
            v376 = v51.add(v82);
            if (NativeSupport.hasException()) {
                break;
            }
            v95 = 0 + 1;
            if (0 == 0) {
                v201 = v382 + 1;
                if (((int)(v382 + 1)) >= 0x100) {
        }
                v376 = v95;
                // goto LABEL_80;
                break;
            }
        }
        // label LABEL_405:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef40238440  (([Ljava/lang/Object;)La/yK;)
    // lift confidence: low
    private yK y(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            int v31;
            int v32;
            long v36;
            long v38;
            long v45;
            long v52;
            long v61;
            long v63;
            long v69;
            long v72;
            long v77;
            long v78;
            long v82;
            int v84;
            int v94;
            long v96;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v106;
            long v112;
            long v114;
            long v120;
            long v124;
            long v129;
            long v132;
            long v134;
            long v140;
            long v142;
            long v146;
            long v152;
            long v153;
            long v158;
            byte v159;
            long v162;
            long v164;
            long v166;
            long v167;
            long v170;
            long v174;
            long v176;
            long v184;
            long v185;
            long v191;
            long v194;
            long v196;
            long v202;
            long v204;
            long v210;
            long v211;
            long v215;
            byte v217;
            int v218;
            long v224;
            long v227;
            long v232;
            long v236;
            long v242;
            long v245;
            long v247;
            long v253;
            long v254;
            long v257;
            long v259;
            long v263;
            long v267;
            long v271;
            long v272;
            long v278;
            long v279;
            long v283;
            long v285;
            long v286;
            long v288;
            long v289;
            byte v293;
            long v295;
            long v302;
            long v304;
            long v309;
            long v310;
            long v315;
            long v317;
            long v321;
            long v322;
            long v324;
            long v326;
            long v328;
            long v329;
            long v332;
            long v336;
            long v342;
            long v343;
            long v347;
            long v351;
            long v353;
            long v360;
            long v367;
            long v368;
            long v372;
            long v373;
            long v378;
            long v382;
            long v385;
            long v391;
            long v393;
            long v395;
            long v401;
            long v402;
            long v406;
            long v409;
            long v411;
            long v418;
            long v423;
            long v426;
            long v434;
            long v436;
            long v442;
            long v445;
            long v451;
            long v455;
            long v457;
            long v459;
            long v465;
            long v466;
            long v469;
            long v471;
            long v473;
            long v481;

        if (arg0 == 0) {
            // goto LABEL_352;
        }
        if (arg0.length <= 0) {
            // goto LABEL_353;
        }
        if (Long.class == 0) {
            // goto LABEL_355;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_188:
            // goto LABEL_353;
        }
        if (Long.class == 0) {
            // goto LABEL_355;
        }
        if (self.longValue == 0) {
            // goto LABEL_355;
        }
        if (arg0[0] == 0) {
            // label LABEL_352:
            // label LABEL_353:
            // goto LABEL_355;
        }
        v11 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        if (SW.class == 0) {
            // goto LABEL_355;
        }
        if (SW.c == 0) {
            // goto LABEL_355;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        if (((int)(NativeSupport.raw(63633, v465))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_355;
            }
            if (lookup == 0) {
                // goto LABEL_355;
            }
            v466 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            // goto LABEL_355;
            if (Class.class == 0) {
                // goto LABEL_355;
            }
            v224 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_355;
            }
            v227 = env;
            NativeSupport.raw(a1, v224, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_355;
            }
            v224[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_355;
            }
            v224[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_355;
            }
            v232 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_355;
            }
            if (self.findStatic == 0) {
                // goto LABEL_355;
            }
            v466 = v466.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            // goto LABEL_355;
            if (Class.class == 0) {
                // goto LABEL_355;
            }
            v236 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_355;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_355;
            }
            v242 = GetStaticObjectField(Long.class);
            v236[0] = v242;
            v236[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_355;
            }
            v245 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            if (Object.class == 0) {
                // goto LABEL_355;
            }
            v247 = new Object[3];
            v247[0] = v466;
            v247[1] = "G";
            v247[2] = v245;
            if (InternalUtil.class == 0) {
                // goto LABEL_355;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_355;
            }
            v465 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_355;
            }
            v465 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            v253 = NewGlobalRef(v465);
            v465 = sub_46EF4360ED20(a1, 63633, v253);
        }
        if (Object.class == 0) {
            // goto LABEL_355;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_355;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_355;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        v23 = v11 ^ SW.c;
        v24 = Long.valueOf();
        v17[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_355;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_355;
        }
        v28 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_355;
        }
        // label LABEL_23:
        // label LABEL_24:
        v473 = 0;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_355;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
        }
        if (SW.class == 0) {
            // goto LABEL_355;
        }
        if (self.F == 0) {
            // goto LABEL_355;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        if (((int)(NativeSupport.raw(63636, v465))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_355;
            }
            if (lookup == 0) {
                // goto LABEL_355;
            }
            v36 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            // goto LABEL_355;
            if (Class.class == 0) {
                // goto LABEL_355;
            }
            v38 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_355;
            }
            v38[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_355;
            }
            v38[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_355;
            }
            v38[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_355;
            }
            v45 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            // goto LABEL_355;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_355;
            }
            if (self.findStatic == 0) {
                // goto LABEL_355;
            }
            v471 = v36.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            if (Integer.class == 0) {
                // goto LABEL_355;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_355;
            }
            if (Class.class == 0) {
                // goto LABEL_355;
            }
            v52 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_355;
            }
            v52[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_355;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_355;
            }
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_355;
            }
            v61 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            if (Object.class == 0) {
                // goto LABEL_355;
            }
            v63 = new Object[3];
            v63[0] = v36;
            v63[1] = "\u00ba";
            v63[2] = v61;
            if (InternalUtil.class == 0) {
                // goto LABEL_355;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_355;
            }
            v465 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_355;
            }
            v465 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_355;
            }
            v69 = NewGlobalRef(v465);
            v465 = sub_46EF4360ED20(a1, 63636, v69);
        }
        if (Object.class == 0) {
            // goto LABEL_355;
        }
        v72 = new Object[3];
        v72[0] = self.F;
        if (Long.class == 0) {
            // goto LABEL_355;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_355;
        }
        v77 = Long.valueOf();
        v72[1] = v77;
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        v78 = Long.valueOf();
        v72[2] = v78;
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_355;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_355;
        }
        v82 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        if (Integer.class == 0) {
            // goto LABEL_355;
        }
        if (self.intValue == 0) {
            // goto LABEL_355;
        }
        v84 = v82.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_355;
        }
        if (0 >= v84) {
            if (v23 <= 1) {
                // goto LABEL_184;
            }
            // label LABEL_224:
            if (0 != 0) {
                v263 = env;
                // goto LABEL_226;
            }
            return null;
        }
        while (1) {
            v469 = 0;
            if (v23 <= 0x1C2836ACFD1CEA9F) {
                if (v28 == 0) {
                    v324 = (int)(self >>> 32);
                    // goto LABEL_274;
                }
                if (self == 0) {
                    v99 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_222;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_215;
                    }
                }
                if (SW.class == 0) {
                    // goto LABEL_215;
                }
                v99 = env;
                if (self.F == 0) {
                    // goto LABEL_222;
                }
                v101 = NativeSupport.raw(a1, self, self.F);
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                if (((int)(NativeSupport.raw(63639, v465))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_215;
                    }
                    if (lookup == 0) {
                        // goto LABEL_215;
                    }
                    v103 = Object.lookup();
                    // goto LABEL_215;
                    v105 = env;
                    if (Class.class == 0) {
                        // goto LABEL_302;
                    }
                    v106 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v105 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_302;
                    }
                    NativeSupport.raw(a1, v106, 0, MethodHandles.Lookup.class);
                    v105 = env;
                    if (String.class == 0) {
                        // goto LABEL_302;
                    }
                    NativeSupport.raw(a1, v106, 1, String.class);
                    v105 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_302;
                    }
                    NativeSupport.raw(a1, v106, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_215;
                    }
                    v112 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_215;
                    }
                    // goto LABEL_215;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_215;
                    }
                    v114 = env;
                    if (self.findStatic == 0) {
                        v254 = NativeSupport.raw(a1);
                        // goto LABEL_216;
                    }
                    v455 = NativeSupport.raw(a1, "c");
                    v471 = v103.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_215;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_215;
                    }
                    v105 = env;
                    if (Class.class == 0) {
                        // goto LABEL_302;
                    }
                    v120 = NativeSupport.raw(a1, 4, Class.class, 0, v455, v112, MethodHandles.Lookup.class, v465);
                    v120[0] = Object.class;
                    if (Integer.class == 0) {
                        // goto LABEL_215;
                    }
                    v99 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_222;
                    }
                    v124 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v120[1] = v124;
                    if (Long.class == 0) {
                        // goto LABEL_215;
                    }
                    v99 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_222;
                    }
                    v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v120[2] = v129;
                    v120[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_215;
                    }
                    v132 = MethodType.methodType();
                    v105 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_302;
                    }
                    v134 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
                    v134[0] = v103;
                    v134[1] = "\u00ba";
                    v134[2] = v132;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_215;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_215;
                    }
                    v465 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_215;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_215;
                    }
                    v465 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_215;
                    }
                    v140 = NewGlobalRef(v465);
                    v465 = sub_46EF4360ED20(a1, 63639, v140);
                }
                v105 = env;
                if (Object.class == 0) {
                    // goto LABEL_302;
                }
                v142 = NativeSupport.raw(a1, 4, Object.class, 0);
                v142[0] = v101;
                if (Integer.class == 0) {
                    // goto LABEL_215;
                }
                if (Integer.class == 0) {
                    // goto LABEL_215;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_215;
                }
                v146 = Integer.valueOf();
                v142[1] = v146;
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                if (Long.class == 0) {
                    // goto LABEL_215;
                }
                if (Long.class == 0) {
                    // goto LABEL_215;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_215;
                }
                v152 = Long.valueOf();
                v142[2] = v152;
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                v153 = Long.valueOf();
                v142[3] = v153;
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_215;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_215;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_215;
                }
                v96 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                v97 = (int)(v96 >>> 32);
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
            } else {
                v96 = self;
                v97 = (int)(self >>> 32);
            }
            if (yK.class == 0) {
                // goto LABEL_215;
            }
            v158 = (v97 << 32) | ((int)v96);
            v159 = v158 instanceof yK;
            if (v159 == 0) {
                // goto LABEL_229;
            }
            if (yK.class == 0) {
                // goto LABEL_231;
            }
            if (self.C == 0) {
                // goto LABEL_231;
            }
            if (v158 == 0) {
                // goto LABEL_223;
            }
            v162 = v158.C();
            if (NativeSupport.hasException()) {
                // label LABEL_215:
                v254 = NativeSupport.exceptionOccurred();
                // goto LABEL_216;
            }
            if (arg0 == 0) {
                // label LABEL_223:
                // goto LABEL_229;
            }
            if (arg0.length <= 1) {
                // label LABEL_229:
                v267 = env;
                if (ArrayIndexOutOfBoundsException.class != 0) {
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    // label LABEL_231:
                    v259 = NativeSupport.exceptionOccurred();
                } else {
                    v259 = NativeSupport.raw(a1);
                }
                // label LABEL_232:
                v257 = env;
                if ((NativeSupport.raw(a1, v259, NumberFormatException.class)) != 0) {
                    // goto LABEL_234;
                }
                v289 = env;
                // label LABEL_252:
                v293 = NativeSupport.raw(a1, v259, NumberFormatException.class);
                // label LABEL_339:
                if (v293 != 0) {
                    // goto LABEL_340;
                }
                // goto LABEL_387;
                // label LABEL_246:
                NativeSupport.raw(a1);
                // goto LABEL_387;
            }
            if (((int)(NativeSupport.raw(63642, v465))) != 0) {
                // goto LABEL_166;
            }
            if (Object.class == 0) {
                // goto LABEL_231;
            }
            if (lookup == 0) {
                // goto LABEL_231;
            }
            v164 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            // goto LABEL_231;
            v166 = env;
            if (Class.class == 0) {
                // goto LABEL_221;
            }
            v167 = NativeSupport.raw(a1, 3, Class.class, 0);
            v166 = env;
            // label LABEL_221:
            v259 = NativeSupport.raw(a1);
            // goto LABEL_232;
            NativeSupport.raw(a1, v167, 2, v170);
            if (methodType == 0) {
                // goto LABEL_231;
            }
            v174 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            // goto LABEL_231;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_231;
            }
            v176 = env;
            if (self.findStatic == 0) {
                v259 = NativeSupport.raw(a1);
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, "c");
            v481 = v164.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            if (Boolean.class == 0) {
                // goto LABEL_215;
            }
            v99 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v105 = env;
            // label LABEL_302:
            v254 = NativeSupport.raw(a1);
            // label LABEL_216:
            v257 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_246;
            }
            if ((NativeSupport.raw(a1, v254, NumberFormatException.class)) == 0) {
                if ((v254 instanceof NumberFormatException) != 0) {
                    // label LABEL_340:
                    if (((int)(NativeSupport.raw(63651, v465))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_355;
                        }
                        if (lookup == 0) {
                            // goto LABEL_355;
                        }
                        v409 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_355;
                        }
                        // goto LABEL_355;
                        if (Class.class == 0) {
                            // goto LABEL_355;
                        }
                        v411 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_355;
                        }
                        v411[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_355;
                        }
                        v411[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_355;
                        }
                        v411[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_355;
                        }
                        v418 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_355;
                        }
                        // goto LABEL_355;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_355;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_355;
                        }
                        v409.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_355;
                        }
                        // goto LABEL_355;
                        if (Class.class == 0) {
                            // goto LABEL_355;
                        }
                        v423 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_355;
                        }
                        v426 = env;
                        NativeSupport.raw(a1, v423, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_355;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_355;
                        }
                        v423[1] = Long.TYPE;
                        v423[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_355;
                        }
                        v434 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_355;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_355;
                        }
                        v436 = new Object[3];
                        v436[0] = v409;
                        v436[1] = "G";
                        v436[2] = v434;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_355;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_355;
                        }
                        v465 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_355;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_355;
                        }
                        v465 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_355;
                        }
                        v442 = NewGlobalRef(v465);
                        v465 = sub_46EF4360ED20(a1, 63651, v442);
                    }
                    v395 = new Object[3];
                    v395[0] = v254;
                    v401 = Long.valueOf();
                    v395[1] = v401;
                    v402 = Long.valueOf();
                    v395[2] = v402;
                    v406 = InternalUtil.invokeSpread();
                    if (v406 == 0) {
                        // goto LABEL_352;
                    }
                    // goto LABEL_351;
                    // label LABEL_355:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return null;
                }
                // label LABEL_387:
                Throw(v254);
                // goto LABEL_355;
            }
            // label LABEL_234:
            if (((int)(NativeSupport.raw(63646, v465))) != 0) {
                // label LABEL_235:
                v271 = env;
                if (Object.class == 0) {
                    // goto LABEL_335;
                }
                v272 = NativeSupport.raw(a1, 3, Object.class, 0);
                v272[0] = v254;
                v278 = Long.valueOf();
                v272[1] = v278;
                v279 = Long.valueOf();
                v272[2] = v279;
                v283 = InternalUtil.invokeSpread();
                v285 = env;
                if (NativeSupport.hasException()) {
                    v286 = NativeSupport.raw(a1);
                    // label LABEL_337:
                    v393 = env;
                    if (NumberFormatException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_387;
                    }
                    v293 = NativeSupport.raw(a1, v286, NumberFormatException.class);
                    // goto LABEL_339;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v283 != 0) {
                        Throw(v283);
                        // goto LABEL_250;
                    }
                    v328 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_250;
                    // goto LABEL_394;
                }
                // label LABEL_250:
                v286 = NativeSupport.exceptionOccurred();
                // goto LABEL_337;
            }
            if (Object.class == 0) {
                // goto LABEL_250;
            }
            if (lookup == 0) {
                // goto LABEL_250;
            }
            v288 = Object.lookup();
            // goto LABEL_250;
            v271 = env;
            if (Class.class == 0) {
                // goto LABEL_335;
            }
            v295 = NativeSupport.raw(a1, 3, Class.class, 0);
            v271 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, v295, 0, MethodHandles.Lookup.class);
            v271 = env;
            if (String.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, v295, 1, String.class);
            v271 = env;
            if (MethodType.class == 0) {
                // goto LABEL_335;
            }
            NativeSupport.raw(a1, v295, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_250;
            }
            v302 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_250;
            }
            // goto LABEL_250;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_250;
            }
            v304 = env;
            if (self.findStatic == 0) {
                // goto LABEL_391;
            }
            v457 = NativeSupport.raw(a1, "c");
            v288.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_250;
            }
            if (NumberFormatException.class == 0) {
                v406 = NativeSupport.exceptionOccurred();
                // label LABEL_351:
                Throw(v406);
                // goto LABEL_355;
            }
            v309 = env;
            v310 = NativeSupport.raw(a1, 3, Class.class, 0, v457, v302, MethodHandles.Lookup.class);
            v309 = env;
            NativeSupport.raw(a1, v310, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_272;
            }
            v315 = env;
            if (Long.TYPE == 0) {
                v322 = NativeSupport.raw(a1);
                // goto LABEL_405;
            }
            v317 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v310[1] = v317;
            v310[2] = Long.TYPE;
            // label LABEL_272:
            // label LABEL_405:
            v289 = env;
            // goto LABEL_252;
            v309 = env;
            v445 = NativeSupport.raw(a1, 3, Object.class, 0, v310);
            v445[0] = v288;
            v445[1] = "G";
            v445[2] = v321;
            v465 = InternalUtil.invokeMethodHandle();
            v465 = InternalUtil.spreadOf();
            v451 = NewGlobalRef(v465);
            v465 = sub_46EF4360ED20(a1, 63646, v451);
            // goto LABEL_235;
            // goto LABEL_272;
            v322 = NativeSupport.raw(a1);
            // goto LABEL_405;
            NativeSupport.raw(a1, v184, 0, v185);
            v184[1] = v185;
            if (Long.class == 0) {
                // goto LABEL_215;
            }
            v99 = env;
            if (Long.TYPE == 0) {
                // label LABEL_222:
                v254 = NativeSupport.raw(a1);
                // goto LABEL_216;
            }
            v191 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v184[2] = v191;
            v184[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_215;
            }
            v194 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            v105 = env;
            if (Object.class == 0) {
                // goto LABEL_302;
            }
            v196 = NativeSupport.raw(a1, 3, Object.class, 0, v184, v174);
            v196[0] = v164;
            v196[1] = "\u00ba";
            v196[2] = v194;
            if (InternalUtil.class == 0) {
                // goto LABEL_215;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_215;
            }
            v465 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_215;
            }
            v465 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            v202 = NewGlobalRef(v465);
            v465 = sub_46EF4360ED20(a1, 63642, v202);
            // label LABEL_166:
            v166 = env;
            if (Object.class == 0) {
                // goto LABEL_221;
            }
            v204 = NativeSupport.raw(a1, 4, Object.class, 0);
            v204[0] = v162;
            v204[1] = arg0[1];
            if (Long.class == 0) {
                // goto LABEL_231;
            }
            if (Long.class == 0) {
                // goto LABEL_231;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_231;
            }
            v210 = Long.valueOf();
            v204[2] = v210;
            if (NativeSupport.hasException()) {
                // goto LABEL_231;
            }
            v211 = Long.valueOf();
            v204[3] = v211;
            if (NativeSupport.hasException()) {
                // goto LABEL_231;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_231;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_231;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_231;
            }
            v215 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_231;
            }
            if (Boolean.class == 0) {
                // goto LABEL_231;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_231;
            }
            v217 = v215.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_231;
            }
            if (v217 != 0) {
                break;
            }
            v94 = v469 + 1;
            if (v310 != 0) {
                v31 = v469 + 1;
                v32 = v473 + 1;
                if (((int)(v473 + 1)) < 0x100) {
                    // goto LABEL_24;
                }
                // goto LABEL_23;
            }
            if (v23 > 1) {
                // goto LABEL_224;
            }
            // label LABEL_184:
            v218 = v473 + 1;
            if (v218 >= 0x100) {
        }
        }
        if (self == 0) {
            v328 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_394;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_250;
            }
        }
        if (SW.class == 0) {
            // goto LABEL_250;
        }
        v328 = env;
        if (self.F == 0) {
            // label LABEL_394:
            v286 = NativeSupport.raw(a1);
            // goto LABEL_337;
        }
        v329 = NativeSupport.raw(a1, self, self.F);
        if (NativeSupport.hasException()) {
            // goto LABEL_250;
        }
        if (((int)(NativeSupport.raw(63650, v465))) != 0) {
            // goto LABEL_283;
        }
        if (Object.class == 0) {
            // goto LABEL_250;
        }
        if (lookup == 0) {
            // goto LABEL_250;
        }
        v351 = Object.lookup();
        // goto LABEL_250;
        v271 = env;
        if (Class.class == 0) {
            // goto LABEL_335;
        }
        v353 = NativeSupport.raw(a1, 3, Class.class, 0);
        v271 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_335;
        }
        NativeSupport.raw(a1, v353, 0, MethodHandles.Lookup.class);
        v271 = env;
        if (String.class == 0) {
            // goto LABEL_335;
        }
        NativeSupport.raw(a1, v353, 1, String.class);
        v271 = env;
        if (MethodType.class == 0) {
            // goto LABEL_335;
        }
        NativeSupport.raw(a1, v353, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_250;
        }
        v360 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_250;
        }
        // goto LABEL_250;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_250;
        }
        v304 = env;
        if (self.findStatic == 0) {
            // label LABEL_391:
            v286 = NativeSupport.raw(a1);
            // goto LABEL_337;
        }
        v459 = NativeSupport.raw(a1, "c");
        v351.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_250;
        }
        if (Object.class == 0) {
            // goto LABEL_250;
        }
        v271 = env;
        if (Class.class == 0) {
            // goto LABEL_335;
        }
        v367 = NativeSupport.raw(a1, 4, Class.class, 0, v459, v360, MethodHandles.Lookup.class);
        v368 = env;
        NativeSupport.raw(a1, v367, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_250;
        }
        v328 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_394;
        }
        v372 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v373 = env;
        NativeSupport.raw(a1, v367, 1, v372);
        if (Long.class == 0) {
            // goto LABEL_250;
        }
        v328 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_394;
        }
        v378 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v367[2] = v378;
        v367[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_250;
        }
        v382 = MethodType.methodType();
        v271 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_336:
            v286 = NativeSupport.raw(a1);
            // goto LABEL_337;
        }
        v385 = NativeSupport.raw(a1, 3, Object.class, 0, v367);
        v385[0] = v351;
        v385[1] = "\u00ba";
        v385[2] = v382;
        if (InternalUtil.class == 0) {
            // goto LABEL_250;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_250;
        }
        v465 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_250;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_250;
        }
        v465 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_250;
        }
        v391 = NewGlobalRef(v465);
        v465 = sub_46EF4360ED20(a1, 63650, v391);
        // label LABEL_283:
        v271 = env;
        if (Object.class == 0) {
            // label LABEL_335:
            // goto LABEL_336;
        }
        v332 = NativeSupport.raw(a1, 4, Object.class, 0);
        v332[0] = v329;
        if (Integer.class == 0) {
            // goto LABEL_250;
        }
        if (Integer.class == 0) {
            // goto LABEL_250;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_250;
        }
        v336 = Integer.valueOf();
        v332[1] = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_250;
        }
        if (Long.class == 0) {
            // goto LABEL_250;
        }
        if (Long.class == 0) {
            // goto LABEL_250;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_250;
        }
        v342 = Long.valueOf();
        v332[2] = v342;
        if (NativeSupport.hasException()) {
            // goto LABEL_250;
        }
        v343 = Long.valueOf();
        v332[3] = v343;
        if (NativeSupport.hasException()) {
            // goto LABEL_250;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_250;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_250;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_250;
        }
        v347 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_250;
        }
        v324 = (int)(v347 >>> 32);
        // label LABEL_274:
        if (yK.class == 0) {
            // goto LABEL_355;
        }
        v326 = (v324 << 32) | v347;
        if ((v326 instanceof yK) == 0) {
            // goto LABEL_188;
        }
        if (0 == 0) {
            return null;
        }
        v263 = env;
        // label LABEL_226:
        NativeSupport.raw(a1, v326, NumberFormatException.class, self, v332);
    }

    // native EA: 0x46ef4023d050  (()V)
    // lift confidence: low
    public void g() {
            long v8;
            long v13;
            long v14;
            long v19;
            long v21;
            long v24;
            long v26;
            long v32;
            long v33;
            long v37;
            long v41;
            long v45;
            long v50;
            long v51;
            long v56;
            long v58;
            long v65;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v90;
            long v99;
            long v101;
            long v107;
            long v111;
            long v117;
            long v122;
            long v126;
            long v128;
            long v134;
            long v136;
            long v187;
            long v189;
            long v195;
            long v203;
            long v214;
            long v217;
            long v219;
            long v225;
            long v233;
            long v234;
            long v235;

        if (((int)(NativeSupport.raw(63641, v233))) == 0) {
            v56 = Object.lookup();
            return;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v234 = v56.findStatic();
            return;
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v56;
            v81[1] = "G";
            v81[2] = v79;
            v233 = InternalUtil.invokeMethodHandle();
            v233 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 63641, v87);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        InternalUtil.invokeSpread();
        if (SW.class == 0) {
            // goto LABEL_76;
        }
        v19 = env;
        if (self.I == 0) {
            // goto LABEL_115;
        }
        v21 = NativeSupport.raw(a1, self, self.I);
        if (NativeSupport.hasException()) {
            // label LABEL_76:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_116;
        }
        if (self == 0) {
            v19 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (((int)(NativeSupport.raw(63644, v233))) != 0) {
            // goto LABEL_22;
        }
        if (Object.class == 0) {
            // goto LABEL_76;
        }
        if (lookup == 0) {
            // goto LABEL_76;
        }
        v99 = Object.lookup();
        // goto LABEL_76;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_160;
        }
        v101 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_160;
        }
        NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
        v24 = env;
        if (String.class == 0) {
            // goto LABEL_160;
        }
        NativeSupport.raw(a1, v101, 1, String.class);
        v24 = env;
        if (MethodType.class == 0) {
            // goto LABEL_160;
        }
        NativeSupport.raw(a1, v101, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_76;
        }
        v107 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (SW.class == 0) {
            // goto LABEL_76;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_76;
        }
        v111 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // label LABEL_116:
            v136 = env;
            if (NumberFormatException.class != 0) {
                if ((NativeSupport.raw(a1, v90, NumberFormatException.class)) != 0) {
                    // goto LABEL_118;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v90);
            return;
        }
        NativeSupport.raw(a1, "c");
        v99.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (Boolean.class == 0) {
            // goto LABEL_76;
        }
        v19 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_115:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_116;
        }
        v235 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_160;
        }
        v117 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_160;
        }
        NativeSupport.raw(a1, v117, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_76;
        }
        v19 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_115;
        }
        v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v117[1] = v122;
        v117[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_76;
        }
        v126 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_160;
        }
        v128 = NativeSupport.raw(a1, 3, Object.class, 0, v117, v107);
        v128[0] = v99;
        v128[1] = "\u00ba";
        v128[2] = v126;
        if (InternalUtil.class == 0) {
            // goto LABEL_76;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_76;
        }
        v233 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_76;
        }
        v233 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v134 = NewGlobalRef(v233);
        v233 = sub_46EF4360ED20(a1, 63644, v134);
        // label LABEL_22:
        v24 = env;
        if (Object.class == 0) {
            // label LABEL_160:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_116;
        }
        v26 = NativeSupport.raw(a1, 3, Object.class, 0);
        v26[0] = self.I;
        if (Long.class == 0) {
            // goto LABEL_76;
        }
        if (Long.class == 0) {
            // goto LABEL_76;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_76;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v33 = Long.valueOf();
        v26[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_76;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_76;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_76;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (Boolean.class == 0) {
            // goto LABEL_76;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_76;
        }
        v37.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (((int)(NativeSupport.raw(63649, v233))) == 0) {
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
            v203[1] = Boolean.TYPE;
            v214 = GetStaticObjectField(Long.class);
            v203[2] = v214;
            v203[3] = Long.TYPE;
            v217 = MethodType.methodType();
            v219 = new Object[3];
            v219[0] = v187;
            v219[1] = "\u00ba";
            v219[2] = v217;
            v233 = InternalUtil.invokeMethodHandle();
            v233 = InternalUtil.spreadOf();
            v225 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 63649, v225);
        }
        v41 = new Object[4];
        v41[0] = v21;
        v45 = Boolean.valueOf();
        v41[1] = v45;
        v50 = Long.valueOf();
        v41[2] = v50;
        v51 = Long.valueOf();
        v41[3] = v51;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef4023f790  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void u(Object[] arg0) {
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
            if (((int)(NativeSupport.raw(63648, stack))) == 0) {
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
                v70[1] = "\u00ba";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.I;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef40240490  ((I)V)
    // lift confidence: low
    public void T(int arg0) {
            int v13;
            long v17;
            long v19;
            long v23;
            long v28;
            long v29;
            long v38;
            long v43;
            long v44;
            long v48;
            int v51;
            long v53;
            long v58;
            long v59;
            long v66;
            long v68;
            long v74;
            long v82;
            long v95;
            long v97;
            long v103;
            long v105;
            long v109;
            long v114;
            long v115;
            long v133;
            long v135;
            long v141;
            long v149;
            long v160;
            long v163;
            long v165;
            long v171;
            long v175;
            long v177;
            long v183;
            long v191;
            long v194;
            long v203;
            long v205;
            long v211;
            long v213;
            long v215;
            long v221;
            long v229;
            long v239;
            long v241;
            long v247;
            long v254;
            long v256;
            long v257;
            long v258;
            long v259;
            long v261;

        v256.m256i_i64[1] = 0x3828D588F7E4;
        v261 = SW.c ^ 0x1E187079BE14;
        v256.m256i_i64[0] = SW.c ^ 0x1E187079BE14;
        if (self == 0) {
        }
        v256.m256i_i64[0] = arg0;
        v256.m256i_i32[2] = 0;
        v256.m256i_i64[2] = SW.i;
        if (v256.m256i_i64[2] == 0) {
            // goto LABEL_233;
        }
        v13 = jni_558(a1);
        v256.m256i_i32[6] = 1;
        v256.m256i_i32[4] = v13 - 1;
        v256.m256i_i32[0] = Math.clamp(v256);
        v17 = SW.c ^ 0x2630A5F149F0;
        v256.m256i_i64[1] = 0x76F70B14F59C1661;
        v256.m256i_i64[2] = v17;
        if (((int)(NativeSupport.raw(63652, v254))) == 0) {
            v133 = Object.lookup();
            return;
            v135 = new Class[3];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v141 = MethodType.methodType();
            return;
            v133.findStatic();
            v149 = new Class[4];
            v149[0] = Object.class;
            v149[1] = Integer.TYPE;
            v160 = GetStaticObjectField(Long.class);
            v149[2] = v160;
            v149[3] = Long.TYPE;
            v163 = MethodType.methodType();
            v165 = new Object[3];
            v165[0] = v133;
            v165[1] = "\u00ba";
            v165[2] = v163;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 63652, v171);
        }
        v19 = new Object[4];
        v19[0] = self.l;
        v23 = Integer.valueOf();
        v19[1] = v23;
        v28 = Long.valueOf();
        v19[2] = v28;
        v29 = Long.valueOf();
        v19[3] = v29;
        InternalUtil.invokeSpread();
        v256.m256i_i64[0] = SW.i;
        v256.m256i_i64[1] = self;
        v256.m256i_i64[1] = v256.m256i_i64[1].l;
        v256.m256i_i64[2] = 0x76F1ACE285777A96;
        v256.m256i_i64[3] = v17;
        if (((int)(NativeSupport.raw(63654, v254))) == 0) {
            v175 = Object.lookup();
            return;
            v177 = new Class[3];
            v177[0] = MethodHandles.Lookup.class;
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v183 = MethodType.methodType();
            return;
            v175.findStatic();
            v191 = new Class[3];
            v194 = env;
            NativeSupport.raw(a1, v191, 0, Object.class);
            v191[1] = Long.TYPE;
            v191[2] = Long.TYPE;
            v203 = MethodType.methodType();
            v205 = new Object[3];
            v205[0] = v175;
            v205[1] = "\u00ba";
            v205[2] = v203;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v211 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 63654, v211);
        }
        v38 = new Object[3];
        v38[0] = v256.m256i_i64[1];
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        v48 = InternalUtil.invokeSpread();
        v256.m256i_i32[2] = v48.intValue();
        if (v256.m256i_i64[0] == 0) {
            // goto LABEL_233;
        }
        v51 = v256.m256i_i64[0].length;
        if ((v256.m256i_i32[2] >= v51) || (v256.m256i_i32[2] < 0)) {
            // goto LABEL_233;
        }
        v256.m256i_i64[0] = v256.m256i_i64[0][0];
        v256.m256i_i64[1] = 0x76F5F6D99C8A22BC;
        v256.m256i_i64[2] = v17;
        if (((int)(NativeSupport.raw(63656, v254))) == 0) {
            v213 = Object.lookup();
            return;
            v215 = new Class[3];
            v215[0] = MethodHandles.Lookup.class;
            v215[1] = String.class;
            v215[2] = MethodType.class;
            v221 = MethodType.methodType();
            return;
            v258 = v213.findStatic();
            v229 = new Class[4];
            v229[0] = Object.class;
            v229[1] = Object.class;
            v229[2] = Long.TYPE;
            v229[3] = Long.TYPE;
            v239 = MethodType.methodType();
            v241 = new Object[3];
            v241[0] = v213;
            v241[1] = "\u00ba";
            v241[2] = v239;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v247 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 63656, v247);
        }
        v53 = new Object[4];
        v53[0] = self.x;
        v53[1] = v256.m256i_i64[0];
        v58 = Long.valueOf();
        v53[2] = v58;
        v59 = Long.valueOf();
        v53[3] = v59;
        InternalUtil.invokeSpread();
        v256.m256i_i32[0] = 0;
        v256.m256i_i64[1] = 0x76FEF5C3179763F2;
        v256.m256i_i64[2] = v17;
        if (((int)(NativeSupport.raw(63659, v254))) == 0) {
            v66 = Object.lookup();
            return;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v74 = MethodType.methodType();
            return;
            v259 = v66.findStatic();
            v82 = new Class[4];
            v82[0] = Object.class;
            v82[1] = Boolean.TYPE;
            v82[2] = Long.TYPE;
            v82[3] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v66;
            v97[1] = "\u00ba";
            v97[2] = v95;
            v254 = InternalUtil.invokeMethodHandle();
            v254 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 63659, v103);
        }
        v105 = new Object[4];
        v105[0] = self.I;
        v109 = Boolean.valueOf();
        v105[1] = v109;
        v114 = Long.valueOf();
        v105[2] = v114;
        v115 = Long.valueOf();
        v105[3] = v115;
        InternalUtil.invokeSpread();
        v256.m256i_i64[0] = v261;
        v256.m256i_i32[2] = -1;
        v256.m256i_i32[4] = 2;
        v256.m256i_i64[2] = new Object[v256.m256i_u32[4]];
        if (v256.m256i_i64[2] == 0) {
            return;
        }
        *(v256.m256i_u64[2]) = *(v256.m256i_u64[1]);
        v256.m256i_i64[1] = v256.m256i_i64[3];
        v256.m256i_i64[2] = v256.m256i_i64[3];
        v256.m256i_i64[3] = v256.m256i_i64[2];
        v256.m256i_i64[3] = Integer.valueOf(v256.m256i_u64[3]);
        v257 = 1;
        v256.m256i_i64[3] = v257;
        if (v256.m256i_i64[2] != 0) {
            v256.m256i_i64[2][0] = /*value unresolved*/ null;
            *(v256.m256i_u64[1]) = *v256.m256i_i8;
            v256.m256i_i64[0] = v256.m256i_i64[2];
            *(v256.m256i_u64[2]) = *(v256.m256i_u64[1]);
            v256.m256i_i64[1] = v256.m256i_i64[3];
            v256.m256i_i64[2] = Long.valueOf(v256.m256i_u64[2]);
            v256.m256i_i32[6] = 0;
            v256.m256i_i64[2] = v256.m256i_i64[3];
            v256.m256i_i64[3] = v256.m256i_i64[2];
            v256.m256i_i64[1][0] = /*value unresolved*/ null;
            self.G(v256);
            return;
            // goto LABEL_233;
            return;
        }
        // label LABEL_233:
    }

    // native EA: 0x46ef40243520  ((I)V)
    // lift confidence: low
    public void V(int arg0) {
        // assembly fallback; JNI calls observed: CallStaticIntMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x548, ExceptionClear x162, ExceptionOccurred x81, GetArrayLength x27, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x160, IsInstanceOf x82, NewGlobalRef x54, NewIntArray x1, NewObjectArray x217, NewStringUTF x108, SetIntArrayRegion x26, SetObjectArrayElement x552, Throw x82, ThrowNew x32
        return;
    }

    // native EA: 0x46ef40266ef0  ((Ljava/lang/CharSequence;)V)
    // lift confidence: low
    public void r(CharSequence arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v29;
            long v30;
            long v37;
            long v42;
            long v43;
            long v47;
            long v51;
            long v52;
            long v58;
            long v59;
            long v63;
            long v66;
            long v68;
            long v69;
            long v75;
            long v77;
            long v83;
            long v85;
            long v90;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v112;
            long v118;
            long v119;
            long v124;
            long v127;
            long v130;
            long v132;
            long v138;
            long v146;
            long v152;
            long v155;
            long v157;
            long v163;
            long v165;
            long v171;
            long v172;
            long v176;
            long v179;
            long v181;
            long v184;
            long v187;
            long v195;
            long v200;
            long v205;
            long v208;
            long v210;
            long v216;
            long v218;
            long v222;
            long v228;
            long v229;
            long v234;
            long v236;
            long v238;
            long v245;
            long v250;
            long v256;
            long v259;
            long v261;
            long v267;
            long v270;
            long v272;
            long v279;
            long v287;
            long v295;
            long v298;
            long v300;
            long v306;
            long v308;
            long v310;
            long v316;
            long v321;
            long v324;
            long v332;
            long v334;
            long v338;
            long v342;
            long v344;
            long v346;
            long v353;
            long v362;
            long v368;
            long v371;
            long v373;
            long v379;
            long v383;
            long v385;
            long v386;
            long v393;
            long v395;
            long v401;
            long v403;
            long v409;
            long v412;
            long v414;
            long v420;
            long v422;
            long v428;
            long v429;
            long v433;
            long v436;
            long v438;
            long v445;
            long v447;
            long v454;
            long v459;
            long v464;
            long v467;
            long v469;
            long v475;
            long v476;
            long v478;
            long v480;
            long v484;
            long v490;
            long v491;
            long v496;
            long v498;
            long v500;
            long v505;
            long v506;
            long v510;
            long v511;
            long v526;
            long v528;
            long v535;
            long v540;
            long v549;
            long v551;
            long v557;
            long v571;
            long v572;
            long v573;
            long v574;
            long v575;

        v9 = SW.c ^ 0x264717E6B52;
        v573.m256i_i64[1] = 0x7CA9FBED041E;
        v573.m256i_i64[0] = v9;
        if (((int)(NativeSupport.raw(63655, v571))) == 0) {
            v236 = Object.lookup();
            return;
            v238 = new Class[3];
            v238[0] = MethodHandles.Lookup.class;
            v238[1] = String.class;
            v238[2] = MethodType.class;
            v245 = MethodType.methodType();
            v575 = v236.findStatic();
            return;
            v250 = new Class[2];
            v256 = GetStaticObjectField(Long.class);
            v250[0] = v256;
            v250[1] = Long.TYPE;
            v259 = MethodType.methodType();
            v261 = new Object[3];
            v261[0] = v236;
            v261[1] = "G";
            v261[2] = v259;
            v571 = InternalUtil.invokeMethodHandle();
            v571 = InternalUtil.spreadOf();
            v267 = NewGlobalRef(v571);
            v571 = sub_46EF4360ED20(a1, 63655, v267);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v573.m256i_i64[0] = self;
        v573.m256i_i64[0] = v573.m256i_i64[0].p;
        v573.m256i_i64[1] = arg0;
        v573.m256i_i64[2] = 0x5457D28D4805001E;
        v573.m256i_i64[3] = v9;
        if (((int)(NativeSupport.raw(63657, v571))) == 0) {
            v270 = Object.lookup();
            return;
            v272 = new Class[3];
            v272[0] = MethodHandles.Lookup.class;
            v272[1] = String.class;
            v272[2] = MethodType.class;
            v279 = MethodType.methodType();
            return;
            v270.findStatic();
            v287 = new Class[4];
            v287[0] = Object.class;
            v287[1] = Object.class;
            v295 = GetStaticObjectField(Long.class);
            v287[2] = v295;
            v287[3] = Long.TYPE;
            v298 = MethodType.methodType();
            v300 = new Object[3];
            v300[0] = v270;
            v300[1] = "\u00ba";
            v300[2] = v298;
            v571 = InternalUtil.invokeMethodHandle();
            v571 = InternalUtil.spreadOf();
            v306 = NewGlobalRef(v571);
            v571 = sub_46EF4360ED20(a1, 63657, v306);
        }
        v24 = new Object[4];
        v24[0] = v573.m256i_i64[0];
        v24[1] = v573.m256i_i64[1];
        v29 = Long.valueOf();
        v24[2] = v29;
        v30 = Long.valueOf();
        v24[3] = v30;
        InternalUtil.invokeSpread();
        if (arg0 == 0) {
            // goto LABEL_470;
        }
        v572 = arg0.toString();
        v573.m256i_i64[0] = 0x544BA2A59DED9168;
        v573.m256i_i64[1] = v9;
        if (((int)(NativeSupport.raw(63665, v571))) == 0) {
            v308 = Object.lookup();
            return;
            v310 = new Class[3];
            v310[0] = MethodHandles.Lookup.class;
            v310[1] = String.class;
            v310[2] = MethodType.class;
            v316 = MethodType.methodType();
            return;
            v308.findStatic();
            return;
            v321 = new Class[3];
            v324 = env;
            NativeSupport.raw(a1, v321, 0, Object.class);
            v321[1] = Long.TYPE;
            v321[2] = Long.TYPE;
            v332 = MethodType.methodType();
            v334 = new Object[3];
            v334[0] = v308;
            v334[1] = "G";
            v334[2] = v332;
            v571 = InternalUtil.invokeMethodHandle();
            v571 = InternalUtil.spreadOf();
            v338 = NewGlobalRef(v571);
            v571 = sub_46EF4360ED20(a1, 63665, v338);
        }
        v37 = new Object[3];
        v37[0] = v572;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        v47 = InternalUtil.invokeSpread();
        if (v21 == 0) {
            // goto LABEL_455;
        }
        if (v47 == 0) {
            return;
        }
        if (self == 0) {
            v127 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
        }
        if (SW.class == 0) {
            // goto LABEL_439;
        }
        if (self.f == 0) {
            // goto LABEL_439;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        v573.m256i_i64[0] = v47;
        v573.m256i_i64[1] = 0x544AEA47DDAC35C6;
        v573.m256i_i64[2] = v9;
        if (((int)(NativeSupport.raw(63670, v571))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_293;
            }
            if (lookup == 0) {
                // goto LABEL_293;
            }
            v344 = Object.lookup();
            // goto LABEL_293;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_411;
            }
            v346 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v346, 0, MethodHandles.Lookup.class);
            v68 = env;
            if (String.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v346, 1, String.class);
            v68 = env;
            if (MethodType.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v346, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_293;
            }
            v353 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            // goto LABEL_293;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_293;
            }
            v77 = env;
            if (self.findStatic == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, "c");
            v575 = v344.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (Float.class == 0) {
                // goto LABEL_293;
            }
            v83 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_411;
            }
            v362 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v362, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_293;
            }
            v83 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_326;
            }
            v368 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v362[1] = v368;
            v362[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_293;
            }
            v371 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_411;
            }
            v373 = NativeSupport.raw(a1, 3, Object.class, 0, v362, v353);
            v373[0] = v344;
            v373[1] = "\u00ba";
            v373[2] = v371;
            if (InternalUtil.class == 0) {
                // goto LABEL_293;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_293;
            }
            v571 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_293;
            }
            v571 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v379 = NewGlobalRef(v571);
            v571 = sub_46EF4360ED20(a1, 63670, v379);
        }
        v51 = env;
        if (Object.class == 0) {
            // goto LABEL_437;
        }
        v52 = NativeSupport.raw(a1, 3, Object.class, 0);
        v52[0] = v573.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_439;
        }
        if (Long.class == 0) {
            // goto LABEL_439;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_439;
        }
        v58 = Long.valueOf();
        v52[1] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        v59 = Long.valueOf();
        v52[2] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_439;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_439;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_439;
        }
        v63 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        if (Float.class == 0) {
            // goto LABEL_439;
        }
        if (self.floatValue == 0) {
            // goto LABEL_439;
        }
        v573.m256i_i32[0] = v63.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        v573.m256i_i64[1] = 0x5452004F81A2E0A6;
        v573.m256i_i64[2] = v9;
        if (((int)(NativeSupport.raw(63674, v571))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_293;
            }
            if (lookup == 0) {
                // goto LABEL_293;
            }
            v66 = Object.lookup();
            // goto LABEL_293;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_411;
            }
            v69 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
            v68 = env;
            if (String.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v69, 1, String.class);
            v68 = env;
            if (MethodType.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v69, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_293;
            }
            v75 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            // goto LABEL_293;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_293;
            }
            v77 = env;
            if (self.findStatic == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, "c");
            v575 = v66.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (Void.class == 0) {
                // goto LABEL_293;
            }
            v83 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_411;
            }
            v85 = NativeSupport.raw(a1, 4, Class.class, 0);
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v85, 0, Object.class);
            if (Float.class == 0) {
                // goto LABEL_293;
            }
            v83 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_326;
            }
            v90 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v85[1] = v90;
            if (Long.class == 0) {
                // goto LABEL_293;
            }
            v83 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_326;
            }
            v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v85[2] = v95;
            v85[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_293;
            }
            v98 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_411;
            }
            v100 = NativeSupport.raw(a1, 3, Object.class, 0, v85, v75);
            v100[0] = v66;
            v100[1] = "\u00ba";
            v100[2] = v98;
            if (InternalUtil.class == 0) {
                // goto LABEL_293;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_293;
            }
            v571 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_293;
            }
            v571 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v106 = NewGlobalRef(v571);
            v571 = sub_46EF4360ED20(a1, 63674, v106);
        }
        v51 = env;
        if (Object.class == 0) {
            // goto LABEL_437;
        }
        v108 = NativeSupport.raw(a1, 4, Object.class, 0);
        v108[0] = self.f;
        if (Float.class == 0) {
            // goto LABEL_439;
        }
        if (Float.class == 0) {
            // goto LABEL_439;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_439;
        }
        v112 = Float.valueOf();
        v108[1] = v112;
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        if (Long.class == 0) {
            // goto LABEL_439;
        }
        if (Long.class == 0) {
            // goto LABEL_439;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_439;
        }
        v118 = Long.valueOf();
        v108[2] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        v119 = Long.valueOf();
        v108[3] = v119;
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_439;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_439;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_439;
        }
        InternalUtil.invokeSpread();
        v124 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_205:
            v234 = NativeSupport.raw(a1);
            // goto LABEL_294;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_293;
        }
        if (self == 0) {
            v127 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
        }
        if (SW.class == 0) {
            // goto LABEL_439;
        }
        if (self.A == 0) {
            // goto LABEL_439;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        v573.m256i_i64[0] = v47;
        v573.m256i_i64[1] = 0x544BF683499206FC;
        v573.m256i_i64[2] = v9;
        if (((int)(NativeSupport.raw(63682, v571))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_293;
            }
            if (lookup == 0) {
                // goto LABEL_293;
            }
            v130 = Object.lookup();
            // goto LABEL_293;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_411;
            }
            v132 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v68 = env;
            if (String.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v132, 1, String.class);
            v68 = env;
            if (MethodType.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v132, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_293;
            }
            v138 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            // goto LABEL_293;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_293;
            }
            v77 = env;
            if (self.findStatic == 0) {
                // goto LABEL_327;
            }
            NativeSupport.raw(a1, "c");
            v575 = v130.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (Float.class == 0) {
                // goto LABEL_293;
            }
            v83 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_411;
            }
            v146 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_411;
            }
            NativeSupport.raw(a1, v146, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_293;
            }
            v83 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_326;
            }
            v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v146[1] = v152;
            v146[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_293;
            }
            v155 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_411;
            }
            v157 = NativeSupport.raw(a1, 3, Object.class, 0, v146, v138);
            v157[0] = v130;
            v157[1] = "\u00ba";
            v157[2] = v155;
            if (InternalUtil.class == 0) {
                // goto LABEL_293;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_293;
            }
            v571 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_293;
            }
            v571 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v163 = NewGlobalRef(v571);
            v571 = sub_46EF4360ED20(a1, 63682, v163);
        }
        v51 = env;
        if (Object.class == 0) {
            // goto LABEL_437;
        }
        v165 = NativeSupport.raw(a1, 3, Object.class, 0);
        v165[0] = v573.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_439;
        }
        if (Long.class == 0) {
            // goto LABEL_439;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_439;
        }
        v171 = Long.valueOf();
        v165[1] = v171;
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        v172 = Long.valueOf();
        v165[2] = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_439;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_439;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_439;
        }
        v176 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        if (Float.class == 0) {
            // goto LABEL_439;
        }
        if (self.floatValue == 0) {
            // goto LABEL_439;
        }
        v573.m256i_i32[0] = v176.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        v573.m256i_i64[1] = 0x5452004F81A2E0A6;
        v573.m256i_i64[2] = v9;
        if (((int)(NativeSupport.raw(63687, v571))) != 0) {
            // label LABEL_191:
            v51 = env;
            if (Object.class == 0) {
                // goto LABEL_437;
            }
            v218 = NativeSupport.raw(a1, 4, Object.class, 0);
            v218[0] = self.A;
            if (Float.class == 0) {
                // goto LABEL_439;
            }
            if (Float.class == 0) {
                // goto LABEL_439;
            }
            if (Float.valueOf == 0) {
                // goto LABEL_439;
            }
            v222 = Float.valueOf();
            v218[1] = v222;
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (Long.class == 0) {
                // goto LABEL_439;
            }
            if (Long.class == 0) {
                // goto LABEL_439;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_439;
            }
            v228 = Long.valueOf();
            v218[2] = v228;
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v229 = Long.valueOf();
            v218[3] = v229;
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_439;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_439;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_439;
            }
            InternalUtil.invokeSpread();
            v124 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_205;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_293;
            }
            if (self == 0) {
                v127 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
            }
            if (SW.class == 0) {
                // goto LABEL_439;
            }
            if (self.E == 0) {
                // goto LABEL_439;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v573.m256i_i64[0] = v47;
            v573.m256i_i64[1] = 0x5449F5032B5B1E2F;
            v573.m256i_i64[2] = v9;
            if (((int)(NativeSupport.raw(63690, v571))) != 0) {
                // label LABEL_365:
                v51 = env;
                if (Object.class == 0) {
                    // goto LABEL_437;
                }
                v422 = NativeSupport.raw(a1, 3, Object.class, 0);
                v422[0] = v573.m256i_i64[0];
                if (Long.class == 0) {
                    // goto LABEL_439;
                }
                if (Long.class == 0) {
                    // goto LABEL_439;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_439;
                }
                v428 = Long.valueOf();
                v422[1] = v428;
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v429 = Long.valueOf();
                v422[2] = v429;
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_439;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_439;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_439;
                }
                v433 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (Float.class == 0) {
                    // goto LABEL_439;
                }
                if (self.floatValue == 0) {
                    // goto LABEL_439;
                }
                v573.m256i_i32[0] = v433.floatValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v573.m256i_i64[1] = 0x5452004F81A2E0A6;
                v573.m256i_i64[2] = v9;
                if (((int)(NativeSupport.raw(63696, v571))) != 0) {
                    // goto LABEL_422;
                }
                if (Object.class == 0) {
                    // goto LABEL_439;
                }
                if (lookup == 0) {
                    // goto LABEL_439;
                }
                v436 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                // goto LABEL_439;
                v51 = env;
                if (Class.class == 0) {
                    // goto LABEL_437;
                }
                v438 = NativeSupport.raw(a1, 3, Class.class, 0);
                v51 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_437;
                }
                NativeSupport.raw(a1, v438, 0, MethodHandles.Lookup.class);
                v51 = env;
                if (String.class == 0) {
                    // goto LABEL_437;
                }
                NativeSupport.raw(a1, v438, 1, String.class);
                v51 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_437;
                }
                NativeSupport.raw(a1, v438, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_439;
                }
                v445 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                // goto LABEL_439;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_439;
                }
                v447 = env;
                if (self.findStatic == 0) {
                    v476 = NativeSupport.raw(a1);
                    // goto LABEL_440;
                }
                NativeSupport.raw(a1, "c");
                v575 = v436.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (Void.class == 0) {
                    // goto LABEL_439;
                }
                v127 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v51 = env;
                if (Class.class == 0) {
                    // goto LABEL_437;
                }
                v454 = NativeSupport.raw(a1, 4, Class.class, 0);
                v51 = env;
                if (Object.class == 0) {
                    // goto LABEL_437;
                }
                NativeSupport.raw(a1, v454, 0, Object.class);
                if (Float.class == 0) {
                    // goto LABEL_439;
                }
                v127 = env;
                v459 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                v454[1] = v459;
                if (Long.class == 0) {
                    // goto LABEL_439;
                }
                v127 = env;
                v464 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v454[2] = v464;
                v454[3] = Long.TYPE;
                v467 = MethodType.methodType();
                v385 = env;
                v469 = NativeSupport.raw(a1, 3, Object.class, 0, v454, v445);
                v469[0] = v436;
                v469[1] = "\u00ba";
                v469[2] = v467;
                if (InternalUtil.class == 0) {
                    // goto LABEL_409;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_409;
                }
                v571 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_409;
                }
                v571 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v478 = NewGlobalRef(v571);
                v571 = sub_46EF4360ED20(a1, 63696, v478);
                // label LABEL_422:
                v51 = env;
                v480 = NativeSupport.raw(a1, 4, Object.class, 0);
                v480[0] = self.E;
                if (Float.class == 0) {
                    // goto LABEL_439;
                }
                if (Float.class == 0) {
                    // goto LABEL_439;
                }
                if (Float.valueOf == 0) {
                    // goto LABEL_439;
                }
                v484 = Float.valueOf();
                v480[1] = v484;
                if (NativeSupport.hasException()) {
                    // goto LABEL_439;
                }
                if (Long.class == 0) {
                    // goto LABEL_439;
                }
                if (Long.class == 0) {
                    // goto LABEL_439;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_439;
                }
                v490 = Long.valueOf();
                v480[2] = v490;
                if (NativeSupport.hasException()) {
                    // goto LABEL_439;
                }
                v491 = Long.valueOf();
                v480[3] = v491;
                if (NativeSupport.hasException()) {
                    // goto LABEL_439;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_439;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_439;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_439;
                }
                InternalUtil.invokeSpread();
                v496 = env;
                if (NativeSupport.hasException()) {
                    v476 = NativeSupport.raw(a1);
                    // goto LABEL_440;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_439;
                }
                // label LABEL_455:
                v573.m256i_i64[0] = SW.c ^ 0x7ECD8A936F4C;
                v573.m256i_i32[2] = 3;
                v573.m256i_i32[4] = 2;
                v573.m256i_i64[2] = new Object[v573.m256i_u32[4]];
                if (v573.m256i_i64[2] == 0) {
                    return;
                }
                *(v573.m256i_u64[2]) = *(v573.m256i_u64[1]);
                v573.m256i_i64[1] = v573.m256i_i64[3];
                v573.m256i_i64[2] = v573.m256i_i64[3];
                v573.m256i_i64[3] = v573.m256i_i64[2];
                v573.m256i_i64[3] = Integer.valueOf(v573.m256i_u64[3]);
                v574 = 1;
                v573.m256i_i64[3] = v574;
                if (v573.m256i_i64[2] != 0) {
                    v573.m256i_i64[2][0] = /*value unresolved*/ null;
                    *(v573.m256i_u64[1]) = *v573.m256i_i8;
                    v573.m256i_i64[0] = v573.m256i_i64[2];
                    *(v573.m256i_u64[2]) = *(v573.m256i_u64[1]);
                    v573.m256i_i64[1] = v573.m256i_i64[3];
                    v573.m256i_i64[2] = Long.valueOf(v573.m256i_u64[2]);
                    v573.m256i_i32[6] = 0;
                    v573.m256i_i64[2] = v573.m256i_i64[3];
                    v573.m256i_i64[3] = v573.m256i_i64[2];
                    v573.m256i_i64[1][0] = /*value unresolved*/ null;
                    self.o(v573);
                    return;
                }
                // goto LABEL_470;
                // label LABEL_437:
                v476 = NativeSupport.raw(a1);
                // goto LABEL_440;
                // label LABEL_415:
                v475 = NativeSupport.raw(a1);
                // goto LABEL_416;
                // goto LABEL_409;
                // label LABEL_439:
                v476 = NativeSupport.exceptionOccurred();
                // label LABEL_440:
                v498 = env;
                if (NumberFormatException.class != 0) {
                    if ((NativeSupport.raw(a1, v476, NumberFormatException.class)) != 0) {
                        // goto LABEL_442;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v511 = env;
                // goto LABEL_474;
                // label LABEL_410:
                v476 = NativeSupport.raw(a1);
                // goto LABEL_440;
            }
            if (Object.class == 0) {
                // goto LABEL_409;
            }
            if (lookup == 0) {
                // goto LABEL_409;
            }
            v383 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            // goto LABEL_409;
            v385 = env;
            if (Class.class == 0) {
                // goto LABEL_415;
            }
            v386 = NativeSupport.raw(a1, 3, Class.class, 0);
            v385 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, v386, 0, MethodHandles.Lookup.class);
            v385 = env;
            if (String.class == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, v386, 1, String.class);
            v385 = env;
            if (MethodType.class == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, v386, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_409;
            }
            v393 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            // goto LABEL_409;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_409;
            }
            v395 = env;
            if (self.findStatic == 0) {
                v475 = NativeSupport.raw(a1);
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, "c");
            v575 = v383.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (Float.class == 0) {
                // goto LABEL_409;
            }
            v401 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_413;
            }
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v385 = env;
            if (Class.class == 0) {
                // goto LABEL_415;
            }
            v403 = NativeSupport.raw(a1, 3, Class.class, 0);
            v385 = env;
            if (Object.class == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, v403, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_409:
                v475 = NativeSupport.exceptionOccurred();
                // label LABEL_416:
                v342 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_419;
                }
                if ((NativeSupport.raw(a1, v475, NumberFormatException.class)) == 0) {
                    // goto LABEL_420;
                }
                // label LABEL_442:
                // label LABEL_443:
                v573.m256i_i64[0] = 0x545488C6B7A6A364;
                v573.m256i_i64[1] = v9;
                if (((int)(NativeSupport.raw(63699, v571))) == 0) {
                    v526 = Object.lookup();
                    return;
                    v528 = new Class[3];
                    v528[0] = MethodHandles.Lookup.class;
                    v528[1] = String.class;
                    v528[2] = MethodType.class;
                    v535 = MethodType.methodType();
                    return;
                    v526.findStatic();
                    return;
                    v540 = new Class[3];
                    v540[0] = Object.class;
                    v540[1] = Long.TYPE;
                    v540[2] = Long.TYPE;
                    v549 = MethodType.methodType();
                    v551 = new Object[3];
                    v551[0] = v526;
                    v551[1] = "G";
                    v551[2] = v549;
                    v571 = InternalUtil.invokeMethodHandle();
                    v571 = InternalUtil.spreadOf();
                    v557 = NewGlobalRef(v571);
                    v571 = sub_46EF4360ED20(a1, 63699, v557);
                }
                v500 = new Object[3];
                v500[0] = v475;
                v505 = Long.valueOf();
                v500[1] = v505;
                v506 = Long.valueOf();
                v500[2] = v506;
                v510 = InternalUtil.invokeSpread();
                if (v510 != 0) {
                    v511 = env;
                    // label LABEL_474:
                    NativeSupport.raw(a1);
                    return;
                }
                // label LABEL_470:
                return;
            }
            v401 = env;
            if (Long.TYPE == 0) {
                // label LABEL_413:
                v475 = NativeSupport.raw(a1);
                // goto LABEL_416;
            }
            v409 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v403[1] = v409;
            v403[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_409;
            }
            v412 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            v68 = env;
            v414 = NativeSupport.raw(a1, 3, Object.class, 0, v403, v393);
            v414[0] = v383;
            v414[1] = "\u00ba";
            v414[2] = v412;
            v571 = InternalUtil.invokeMethodHandle();
            v571 = InternalUtil.spreadOf();
            v420 = NewGlobalRef(v571);
            v571 = sub_46EF4360ED20(a1, 63690, v420);
            // goto LABEL_365;
            // goto LABEL_293;
            // goto LABEL_411;
        }
        // label LABEL_293:
        v234 = NativeSupport.exceptionOccurred();
        // goto LABEL_294;
        v68 = env;
        if (Class.class == 0) {
            // goto LABEL_411;
        }
        v181 = NativeSupport.raw(a1, 3, Class.class, 0);
        v68 = env;
        // label LABEL_411:
        v234 = NativeSupport.raw(a1);
        // label LABEL_294:
        v342 = env;
        if ((NativeSupport.raw(a1, v234, NumberFormatException.class)) != 0) {
            // goto LABEL_443;
        }
        // label LABEL_420:
        Throw(v234);
        return;
        // label LABEL_419:
        NativeSupport.raw(a1);
        // goto LABEL_420;
        NativeSupport.raw(a1, v181, 2, v184);
        if (methodType == 0) {
            // goto LABEL_293;
        }
        v187 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        // goto LABEL_293;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_293;
        }
        v77 = env;
        NativeSupport.raw(a1, "c");
        v575 = v179.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        if (Void.class == 0) {
            // goto LABEL_293;
        }
        v83 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v68 = env;
        if (Class.class == 0) {
            // goto LABEL_411;
        }
        v195 = NativeSupport.raw(a1, 4, Class.class, 0);
        v68 = env;
        if (Object.class == 0) {
            // goto LABEL_411;
        }
        NativeSupport.raw(a1, v195, 0, Object.class);
        if (Float.class == 0) {
            // goto LABEL_293;
        }
        v83 = env;
        v200 = NativeSupport.raw(a1, Float.class, Float.TYPE);
        v195[1] = v200;
        if (Long.class == 0) {
            // goto LABEL_293;
        }
        v83 = env;
        v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v195[2] = v205;
        v195[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_293;
        }
        v208 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        v68 = env;
        v210 = NativeSupport.raw(a1, 3, Object.class, 0, v195, v187);
        v210[0] = v179;
        v210[1] = "\u00ba";
        v210[2] = v208;
        v571 = InternalUtil.invokeMethodHandle();
        v571 = InternalUtil.spreadOf();
        v216 = NewGlobalRef(v571);
        v571 = sub_46EF4360ED20(a1, 63687, v216);
        // goto LABEL_191;
        // goto LABEL_293;
        // goto LABEL_411;
        // label LABEL_326:
        v234 = NativeSupport.raw(a1);
        // goto LABEL_294;
        // label LABEL_327:
        v234 = NativeSupport.raw(a1);
        // goto LABEL_294;
    }

    // native EA: 0x46ef4026d760  ((ILjava/lang/CharSequence;)V)
    // lift confidence: low
    public void h(int arg0, CharSequence arg1) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x5, CallVoidMethodA x1, ExceptionCheck x322, ExceptionClear x34, ExceptionOccurred x61, GetArrayLength x5, GetObjectArrayElement x5, GetObjectField x11, GetStaticLongField x1, GetStaticObjectField x71, IsInstanceOf x26, NewGlobalRef x30, NewObjectArray x119, NewStringUTF x61, SetObjectArrayElement x363, Throw x12, ThrowNew x18
        return;
    }

    // native EA: 0x46ef4027fd80  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void z(Object[] arg0) {
            byte v13;
            long v20;
            long v23;
            long v28;
            long v29;
            long v34;
            long v36;
            long v40;
            long v42;
            long v48;
            long v56;
            long v64;
            long v67;
            long v69;
            long v75;
            long v76;
            long v77;
            long v83;
            long v88;
            long v90;
            long v92;
            long v94;
            long v95;
            long v97;
            byte v100;
            long v101;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v120;
            long v123;
            long v129;
            long v130;
            long v134;
            long v136;
            long v137;
            long v139;
            long v142;
            long v143;
            long v149;
            long v150;
            long v152;
            long v154;
            long v159;
            long v161;
            long v163;
            long v164;
            long v170;
            long v172;
            long v178;
            long v180;
            long v185;
            long v190;
            long v193;
            long v195;
            long v201;
            long v203;
            long v207;
            long v213;
            long v214;
            long v219;
            long v220;
            long v222;
            long v223;
            long v227;
            long v228;
            long v235;
            long v237;
            long v243;
            long v244;
            long v249;
            long v251;
            long v254;
            long v256;
            long v262;
            long v263;
            long v265;
            long v266;
            long v268;
            long v270;
            long v271;
            long v274;
            long v278;
            long v280;
            long v285;
            long v286;
            long v291;
            long v293;
            long v296;
            long v298;
            long v304;
            long v307;
            long v309;
            long v311;
            long v312;
            long v318;
            long v320;
            long v326;
            long v328;
            long v329;
            long v334;
            long v337;
            long v339;
            long v345;
            long v346;
            long v350;
            long v362;
            long v368;
            long v369;
            long v370;
            long v372;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
            long v385;
            long v386;
            long v387;

        v379.m256i_i64[0] = arg0;
        v379.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        v379.m256i_i64[0] = arg0[1];
        if ((arg0[1] instanceof CharSequence) == 0) {
            // label LABEL_40:
            // label LABEL_5:
            return;
        }
        v379.m256i_i64[0] = arg0;
        v379.m256i_i32[2] = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v379.m256i_i64[0] = arg0[0];
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_40;
        }
        if (v379.m256i_i64[0] != 0) {
            v379.m256i_i64[0] = v379.m256i_i64[0].longValue();
            v379.m256i_i64[1] = 0x467F325E370D;
            v382 = SW.c ^ v379.m256i_i64[0];
            v20 = (SW.c ^ v379.m256i_i64[0]) ^ 0x467F325E370D;
            v379.m256i_i64[0] = v20;
            v379.m256i_i64[0] = arg0[1];
            v379.m256i_i64[1] = 0x6744E85B81B6330D;
            v379.m256i_i64[2] = v382;
            if (((int)(NativeSupport.raw(63711, v381))) == 0) {
                v40 = Object.lookup();
                return;
                v42 = new Class[3];
                v42[0] = MethodHandles.Lookup.class;
                v42[1] = String.class;
                v42[2] = MethodType.class;
                v48 = MethodType.methodType();
                return;
                v40.findStatic();
                v56 = new Class[4];
                v56[0] = Object.class;
                v56[1] = Object.class;
                v64 = GetStaticObjectField(Long.class);
                v56[2] = v64;
                v56[3] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v40;
                v69[1] = "\u00ba";
                v69[2] = v67;
                v381 = InternalUtil.invokeMethodHandle();
                v381 = InternalUtil.spreadOf();
                v75 = NewGlobalRef(v381);
                v381 = sub_46EF4360ED20(a1, 63711, v75);
            }
            v23 = new Object[4];
            v23[0] = self.b;
            v23[1] = v379.m256i_i64[0];
            v28 = Long.valueOf();
            v23[2] = v28;
            v29 = Long.valueOf();
            v23[3] = v29;
            InternalUtil.invokeSpread();
            if (CharSequence.class == 0) {
                // goto LABEL_152;
            }
            if (self.toString == 0) {
                // goto LABEL_152;
            }
            if (arg0[1] == 0) {
                // goto LABEL_150;
            }
            v378 = arg0[1].toString();
            if (NativeSupport.hasException()) {
                // goto LABEL_36;
            }
            if (((int)(NativeSupport.raw(63714, v387))) != 0) {
            } else {
                __rdtsc();
                v92 = NativeSupport.newString(&37);
                if (String.class == 0) {
                    // goto LABEL_36;
                }
                if (self.intern == 0) {
                    // goto LABEL_36;
                }
                v387 = v92.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_36;
                }
                v94 = NewGlobalRef(v387);
                v76 = sub_46EF4360ED20(a1, 63714, v94);
            }
            v379.m256i_i64[0] = v76;
            if (((int)(NativeSupport.raw(63718, v386))) != 0) {
            } else {
                v95 = NativeSupport.newString(0);
                if (String.class == 0) {
                    // goto LABEL_36;
                }
                if (self.intern == 0) {
                    // goto LABEL_36;
                }
                v386 = v95.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_36;
                }
                v97 = NewGlobalRef(v386);
                v77 = sub_46EF4360ED20(a1, 63718, v97);
            }
            v379.m256i_i64[1] = v77;
            if (String.class == 0) {
                // goto LABEL_152;
            }
            if (self.replace == 0) {
                // goto LABEL_152;
            }
            if (v378 == 0) {
                // goto LABEL_150;
            }
            v378 = v378.replace(v379);
            if (NativeSupport.hasException()) {
                // goto LABEL_36;
            }
            if (self.trim == 0) {
                // goto LABEL_152;
            }
            if (v378 == 0) {
                // label LABEL_150:
                v136 = env;
                if (NullPointerException.class == 0) {
                    v137 = NativeSupport.raw(a1);
                    // goto LABEL_153;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_152:
                v137 = NativeSupport.exceptionOccurred();
                // label LABEL_153:
                v36 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_239;
                }
                v100 = NativeSupport.raw(a1, v137, NumberFormatException.class);
                // goto LABEL_155;
            }
            v378 = v378.trim();
            if (NativeSupport.hasException()) {
                // goto LABEL_36;
            }
            if (Float.class == 0) {
                // goto LABEL_152;
            }
            if (Float.class == 0) {
                // goto LABEL_152;
            }
            v83 = env;
            if (Float.parseFloat == 0) {
                // goto LABEL_158;
            }
            v378 = float(a1, Float.class, Float.parseFloat, v378);
            if (NativeSupport.hasException()) {
                // label LABEL_36:
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if ((NativeSupport.raw(a1, v34, NumberFormatException.class)) != 0) {
                    return;
                }
                // goto LABEL_240;
                // label LABEL_239:
                NativeSupport.raw(a1);
                // goto LABEL_240;
            }
            if (Float.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v90 = env;
                if (NumberFormatException.class == 0) {
                    // goto LABEL_244;
                }
                if ((NativeSupport.raw(a1, v34, NumberFormatException.class)) == 0) {
                    // goto LABEL_110;
                }
                // goto LABEL_115;
            }
            if (Float.class != 0) {
                v88 = env;
                v378 = NativeSupport.raw(a1, Float.class, Float.isFinite, v378);
                if (NativeSupport.hasException()) {
                    v34 = NativeSupport.exceptionOccurred();
                    v90 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_244;
                    }
                    if ((NativeSupport.raw(a1, v34, NumberFormatException.class)) == 0) {
                        // goto LABEL_98;
                    }
                    // goto LABEL_115;
                }
                if (((int)v378) == 0) {
                    return;
                }
                if (self == 0) {
                    v265 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_310;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                }
                // label LABEL_272:
                v263 = NativeSupport.exceptionOccurred();
                // label LABEL_311:
                v307 = env;
                if (NumberFormatException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_317;
                }
                if ((NativeSupport.raw(a1, v263, NumberFormatException.class)) != 0) {
                    // goto LABEL_135;
                }
                if ((v263 instanceof NumberFormatException) == 0) {
                    // goto LABEL_314;
                }
                // goto LABEL_115;
                v378 = NativeSupport.getField(self, v139);
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                v379.m256i_i32[0] = v378;
                v379.m256i_i64[1] = self;
                // label LABEL_165:
                v379.m256i_i64[1] = v379.m256i_i64[1].l;
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                v379.m256i_i64[2] = 0x6740B260984B6B27;
                v379.m256i_i64[3] = v382;
                if (((int)(NativeSupport.raw(63721, v381))) != 0) {
                    // goto LABEL_168;
                }
                if (Object.class == 0) {
                    // goto LABEL_275;
                }
                if (lookup == 0) {
                    // goto LABEL_275;
                }
                v309 = Object.lookup();
                // goto LABEL_275;
                v311 = env;
                if (Class.class == 0) {
                    // goto LABEL_355;
                }
                v312 = NativeSupport.raw(a1, 3, Class.class, 0);
                v311 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_355;
                }
                NativeSupport.raw(a1, v312, 0, MethodHandles.Lookup.class);
                v311 = env;
                if (String.class == 0) {
                    // goto LABEL_355;
                }
                NativeSupport.raw(a1, v312, 1, String.class);
                v311 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_355;
                }
                NativeSupport.raw(a1, v312, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_275;
                }
                v318 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                // goto LABEL_275;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_275;
                }
                v320 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, "c");
                    v385 = v309.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_275;
                    }
                    v326 = env;
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v311 = env;
                    // label LABEL_355:
                    v266 = NativeSupport.raw(a1);
                    // goto LABEL_276;
                    NativeSupport.raw(a1, v328, 0, v329);
                    if (Long.class == 0) {
                        // goto LABEL_275;
                    }
                    v326 = env;
                    v334 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v328[1] = v334;
                    v328[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_275;
                    }
                    v337 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    v311 = env;
                    v339 = NativeSupport.raw(a1, 3, Object.class, 0, v328, v318);
                    v339[0] = v309;
                    v339[1] = "\u00ba";
                    v339[2] = v337;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_275;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_275;
                    }
                    v381 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_275;
                    }
                    v381 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    v345 = NewGlobalRef(v381);
                    v381 = sub_46EF4360ED20(a1, 63721, v345);
                    // label LABEL_168:
                    v142 = env;
                    if (Object.class == 0) {
                        v346 = NativeSupport.raw(a1);
                        // goto LABEL_349;
                    }
                    v143 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v143[0] = v379.m256i_i64[1];
                    if (Long.class == 0) {
                        // goto LABEL_347;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_347;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_347;
                    }
                    v149 = Long.valueOf();
                    v143[1] = v149;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    v150 = Long.valueOf();
                    v143[2] = v150;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    // label LABEL_347:
                    v346 = NativeSupport.exceptionOccurred();
                    // label LABEL_349:
                    v268 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_354;
                    }
                    if ((NativeSupport.raw(a1, v346, NumberFormatException.class)) != 0) {
                        // goto LABEL_135;
                    }
                    if ((v346 instanceof NumberFormatException) == 0) {
                        if ((v346 instanceof NumberFormatException) != 0) {
                            return;
                        }
                        // goto LABEL_240;
                    }
                    // label LABEL_115:
                    v379.m256i_i64[0] = 0x6747B2107E159077;
                    v379.m256i_i64[1] = v382;
                    if (((int)(NativeSupport.raw(63727, v381))) != 0) {
                        // label LABEL_116:
                        v105 = env;
                        v106 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v106[0] = v346;
                        if (Long.class == 0) {
                            // goto LABEL_132;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_132;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_132;
                        }
                        v112 = Long.valueOf();
                        v106[1] = v112;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        v113 = Long.valueOf();
                        v106[2] = v113;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_132;
                        }
                        v117 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (v117 != 0) {
                            Throw();
                            // label LABEL_132:
                            v120 = NativeSupport.exceptionOccurred();
                            // goto LABEL_133;
                        }
                        v350 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_132;
                        v120 = NativeSupport.raw(a1);
                        // label LABEL_133:
                        v90 = env;
                        if ((NativeSupport.raw(a1, v120, NumberFormatException.class)) != 0) {
                            // label LABEL_135:
                            // label LABEL_136:
                            v379.m256i_i64[0] = 0x6747B2107E159077;
                            v379.m256i_i64[1] = v382;
                            if (((int)(NativeSupport.raw(63733, v381))) != 0) {
                                // goto LABEL_137;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_235;
                            }
                            if (lookup == 0) {
                                // goto LABEL_235;
                            }
                            v222 = Object.lookup();
                            // goto LABEL_235;
                            v270 = env;
                            if (Class.class == 0) {
                                // goto LABEL_306;
                            }
                            v271 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v270 = env;
                            // label LABEL_306:
                            v223 = NativeSupport.raw(a1);
                            // goto LABEL_236;
                            NativeSupport.raw(a1, v271, 2, v274);
                            if (methodType == 0) {
                                // goto LABEL_235;
                            }
                            v278 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_235;
                            }
                            // goto LABEL_235;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_235;
                            }
                            v280 = env;
                            if (self.findStatic == 0) {
                                v223 = NativeSupport.raw(a1);
                                // goto LABEL_236;
                            }
                            v372 = NativeSupport.raw(a1, "c");
                            v222.findStatic();
                            if (NativeSupport.hasException()) {
                                // label LABEL_235:
                                v223 = NativeSupport.exceptionOccurred();
                                // label LABEL_236:
                                v36 = env;
                                if (NumberFormatException.class == 0) {
                                    // goto LABEL_239;
                                }
                                if ((NativeSupport.raw(a1, v223, NumberFormatException.class)) != 0) {
                                    return;
                                }
                                // label LABEL_240:
                                Throw(v223);
                                return;
                            }
                            v285 = env;
                            v286 = NativeSupport.raw(a1, 3, Class.class, 0, v372, v278);
                            v285 = env;
                            NativeSupport.raw(a1, v286, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_305;
                            }
                            v291 = env;
                            if (Long.TYPE == 0) {
                                v304 = NativeSupport.raw(a1);
                                // goto LABEL_404;
                            }
                            v293 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v286[1] = v293;
                            v286[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_305;
                            }
                            v296 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_305;
                            }
                            v285 = env;
                            v298 = NativeSupport.raw(a1, 3, Object.class, 0, v286);
                            v298[0] = v222;
                            v298[1] = "G";
                            v298[2] = v296;
                            v381 = InternalUtil.invokeMethodHandle();
                            v381 = InternalUtil.spreadOf();
                            v369 = NewGlobalRef(v381);
                            v381 = sub_46EF4360ED20(a1, 63733, v369);
                            // label LABEL_137:
                            v83 = env;
                            v123 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v123[0] = v120;
                            if (Long.class == 0) {
                                // goto LABEL_152;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_152;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_152;
                            }
                            v129 = Long.valueOf();
                            v123[1] = v129;
                            v130 = Long.valueOf();
                            v123[2] = v130;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_152;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_152;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_152;
                            }
                            v134 = InternalUtil.invokeSpread();
                            if (v134 != 0) {
                                Throw();
                                // goto LABEL_152;
                            }
                            // goto LABEL_150;
                            // goto LABEL_235;
                            // label LABEL_158:
                            v137 = NativeSupport.raw(a1);
                            // goto LABEL_153;
                            // label LABEL_305:
                            v304 = NativeSupport.exceptionOccurred();
                            // label LABEL_404:
                            // label LABEL_405:
                            if ((v304 instanceof NumberFormatException) == 0) {
                                Throw(v304);
                            }
                            return;
                            v304 = NativeSupport.raw(a1);
                            // goto LABEL_404;
                            v34 = NativeSupport.exceptionOccurred();
                            // goto LABEL_317;
                        }
                        // label LABEL_314:
                        if ((v34 instanceof NumberFormatException) != 0) {
                            return;
                        }
                        // goto LABEL_240;
                        // label LABEL_244:
                        NativeSupport.raw(a1);
                        // label LABEL_245:
                        // goto LABEL_240;
                        v34 = NativeSupport.raw(a1);
                        v90 = env;
                        if (NumberFormatException.class == 0) {
                            // goto LABEL_244;
                        }
                        if ((NativeSupport.raw(a1, v34, NumberFormatException.class)) != 0) {
                            // goto LABEL_135;
                        }
                        // label LABEL_110:
                        v100 = v34 instanceof NumberFormatException;
                        // label LABEL_155:
                        if (v100 != 0) {
                            return;
                        }
                        // goto LABEL_240;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_132;
                    }
                    if (lookup == 0) {
                        // goto LABEL_132;
                    }
                    v119 = Object.lookup();
                    // goto LABEL_132;
                    v227 = env;
                    v228 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v227 = env;
                    NativeSupport.raw(a1, v228, 0, MethodHandles.Lookup.class);
                    v227 = env;
                    NativeSupport.raw(a1, v228, 1, String.class);
                    v227 = env;
                    NativeSupport.raw(a1, v228, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_132;
                    }
                    v235 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_132;
                    }
                    // goto LABEL_132;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_132;
                    }
                    v237 = env;
                    if (self.findStatic == 0) {
                        v120 = NativeSupport.raw(a1);
                        // goto LABEL_133;
                    }
                    v370 = NativeSupport.raw(a1, "c");
                    v119.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_132;
                    }
                    v243 = env;
                    v244 = NativeSupport.raw(a1, 3, Class.class, 0, v370, v235);
                    v243 = env;
                    NativeSupport.raw(a1, v244, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_271;
                    }
                    v249 = env;
                    if (Long.TYPE == 0) {
                        v262 = NativeSupport.raw(a1);
                        // goto LABEL_398;
                    }
                    v251 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v244[1] = v251;
                    v244[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_271;
                    }
                    v254 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    v243 = env;
                    v256 = NativeSupport.raw(a1, 3, Object.class, 0, v244);
                    v256[0] = v119;
                    v256[1] = "G";
                    v256[2] = v254;
                    v381 = InternalUtil.invokeMethodHandle();
                    v381 = InternalUtil.spreadOf();
                    v368 = NewGlobalRef(v381);
                    v381 = sub_46EF4360ED20(a1, 63727, v368);
                    // goto LABEL_116;
                    // label LABEL_271:
                    v262 = NativeSupport.exceptionOccurred();
                    // label LABEL_398:
                    if ((v262 instanceof NumberFormatException) == 0) {
                        // goto LABEL_405;
                    }
                    // goto LABEL_136;
                    v262 = NativeSupport.raw(a1);
                    // goto LABEL_398;
                    v34 = NativeSupport.exceptionOccurred();
                    // label LABEL_317:
                    // goto LABEL_245;
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_133;
                    v154 = v152.method();
                    v379.m256i_i32[2] = v154.intValue();
                    *v379.m256i_i32 = (*v379.m256i_i32) / (flt_46EF43BC5A68[v379.m256i_i32[2] == 1]);
                    v379.m256i_i32[2] = 0;
                    v379.m256i_i32[4] = 1065353216;
                    if (Math.class == 0) {
                        // goto LABEL_382;
                    }
                    if (Math.class == 0) {
                        // goto LABEL_382;
                    }
                    v159 = env;
                    if (Math.clamp == 0) {
                        // label LABEL_387:
                        v362 = NativeSupport.raw(a1);
                        // goto LABEL_383;
                    }
                    v379.m256i_i32[0] = float(a1, Math.class, Math.clamp, v379);
                    v379.m256i_i64[1] = 0x67413A994811D3B5;
                    v379.m256i_i64[2] = v382;
                    if (((int)(NativeSupport.raw(63738, v381))) != 0) {
                        // goto LABEL_217;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_390;
                    }
                    if (lookup == 0) {
                        // goto LABEL_390;
                    }
                    v161 = Object.lookup();
                    // goto LABEL_390;
                    v163 = env;
                    if (Class.class == 0) {
                        // goto LABEL_386;
                    }
                    v164 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v163 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_386;
                    }
                    NativeSupport.raw(a1, v164, 0, MethodHandles.Lookup.class);
                    v163 = env;
                    if (String.class == 0) {
                        // goto LABEL_386;
                    }
                    NativeSupport.raw(a1, v164, 1, String.class);
                    v163 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_386;
                    }
                    NativeSupport.raw(a1, v164, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_390;
                    }
                    v170 = MethodType.methodType();
                    // goto LABEL_390;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_390;
                    }
                    v172 = env;
                    if (self.findStatic == 0) {
                        v220 = NativeSupport.raw(a1);
                        // goto LABEL_391;
                    }
                    NativeSupport.raw(a1, "c");
                    v382 = v161.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_390;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_390;
                    }
                    v178 = env;
                    if (Void.TYPE == 0) {
                        // goto LABEL_395;
                    }
                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v163 = env;
                    if (Class.class == 0) {
                        // goto LABEL_386;
                    }
                    v180 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v163 = env;
                    if (Object.class == 0) {
                        // goto LABEL_386;
                    }
                    NativeSupport.raw(a1, v180, 0, Object.class);
                    if (Float.class == 0) {
                        // goto LABEL_390;
                    }
                    v178 = env;
                    if (Float.TYPE == 0) {
                        // goto LABEL_395;
                    }
                    v185 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                    v180[1] = v185;
                    if (Long.class == 0) {
                        // label LABEL_390:
                        v220 = NativeSupport.exceptionOccurred();
                        // goto LABEL_391;
                    }
                    v178 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_395;
                    }
                    v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v180[2] = v190;
                    v180[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_390;
                    }
                    v193 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_390;
                    }
                    v163 = env;
                    if (Object.class == 0) {
                        // goto LABEL_386;
                    }
                    v195 = NativeSupport.raw(a1, 3, Object.class, 0, v180, v170);
                    v195[0] = v161;
                    v195[1] = "\u00ba";
                    v195[2] = v193;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_390;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_390;
                    }
                    v381 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_390;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_390;
                    }
                    v381 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_390;
                    }
                    v201 = NewGlobalRef(v381);
                    v381 = sub_46EF4360ED20(a1, 63738, v201);
                    // label LABEL_217:
                    v159 = env;
                    v203 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v203[0] = v262;
                    v207 = Float.valueOf();
                    v203[1] = v207;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_390;
                    }
                    v213 = Long.valueOf();
                    v203[2] = v213;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_390;
                    }
                    v214 = Long.valueOf();
                    v203[3] = v214;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_390;
                    }
                    InternalUtil.invokeSpread();
                    v219 = env;
                    if (NativeSupport.hasException()) {
                        v220 = NativeSupport.raw(a1);
                        // label LABEL_391:
                        v36 = env;
                        if (NumberFormatException.class == 0) {
                            // goto LABEL_239;
                        }
                        if ((NativeSupport.raw(a1, v220, NumberFormatException.class)) != 0) {
                            return;
                        }
                        // goto LABEL_240;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_390;
                    }
                    v379.m256i_i64[0] = v20;
                    v379.m256i_i32[2] = 4;
                    v379.m256i_i32[4] = 2;
                    v379.m256i_i64[2] = new Object[v379.m256i_u32[4]];
                    if (v379.m256i_i64[2] != 0) {
                        *(v379.m256i_u64[2]) = *(v379.m256i_u64[1]);
                        v379.m256i_i64[1] = v379.m256i_i64[3];
                        v379.m256i_i64[2] = v379.m256i_i64[3];
                        v379.m256i_i64[3] = v379.m256i_i64[2];
                        v159 = env;
                        v379.m256i_i64[3] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v379.m256i_u64[3]);
                        v380 = 1;
                        v379.m256i_i64[3] = v380;
                        if (v379.m256i_i64[2] == 0) {
                            // goto LABEL_388;
                        }
                        v379.m256i_i64[2][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_390;
                        }
                        *(v379.m256i_u64[1]) = *v379.m256i_i8;
                        v379.m256i_i64[0] = v379.m256i_i64[2];
                        *(v379.m256i_u64[2]) = *(v379.m256i_u64[1]);
                        v379.m256i_i64[1] = v379.m256i_i64[3];
                        if (Long.class == 0) {
                            // goto LABEL_390;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_390;
                        }
                        v163 = env;
                        v379.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v379.m256i_u64[2]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_390;
                        }
                        v379.m256i_i32[6] = 0;
                        v379.m256i_i64[2] = v379.m256i_i64[3];
                        v379.m256i_i64[3] = v379.m256i_i64[2];
                        v379.m256i_i64[1][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_390;
                        }
                        if (SW.class == 0) {
                            // goto LABEL_390;
                        }
                        if (self.o == 0) {
                            // goto LABEL_390;
                        }
                        self.o(v379);
                        return;
                        // goto LABEL_390;
                        // label LABEL_388:
                        v178 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_390;
                        // label LABEL_395:
                        v220 = NativeSupport.raw(a1);
                        // goto LABEL_391;
                        // label LABEL_386:
                        v220 = NativeSupport.raw(a1);
                        // goto LABEL_391;
                        // goto LABEL_390;
                        // goto LABEL_387;
                    }
                    // label LABEL_382:
                    v362 = NativeSupport.exceptionOccurred();
                    // label LABEL_383:
                    v36 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_239;
                    }
                    if ((NativeSupport.raw(a1, v362, NumberFormatException.class)) != 0) {
                        return;
                    }
                    // goto LABEL_240;
                    // goto LABEL_387;
                    // goto LABEL_36;
                    // goto LABEL_275;
                    // goto LABEL_347;
                    // label LABEL_275:
                    v266 = NativeSupport.exceptionOccurred();
                    // goto LABEL_276;
                    // goto LABEL_355;
                    v266 = NativeSupport.raw(a1);
                } else {
                    v266 = NativeSupport.raw(a1);
                }
                // label LABEL_276:
                v268 = env;
                if ((NativeSupport.raw(a1, v266, NumberFormatException.class)) != 0) {
                    // goto LABEL_135;
                }
                if ((v266 instanceof NumberFormatException) == 0) {
                    // label LABEL_98:
                    if ((v266 instanceof NumberFormatException) != 0) {
                        return;
                    }
                    // goto LABEL_240;
                }
                // goto LABEL_115;
                // label LABEL_354:
                NativeSupport.raw(a1);
                // goto LABEL_245;
                // goto LABEL_272;
                v265 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                // goto LABEL_165;
                // label LABEL_310:
                v263 = NativeSupport.raw(a1);
                // goto LABEL_311;
                v101 = NativeSupport.raw(a1);
            } else {
                v101 = NativeSupport.exceptionOccurred();
            }
            v90 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_244;
            }
            if ((NativeSupport.raw(a1, v101, NumberFormatException.class)) == 0) {
                // goto LABEL_314;
            }
            // goto LABEL_115;
        }
    }

    // native EA: 0x46ef40284420  (()V)
    // lift confidence: medium
    public void A() {
            long v7;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v27;
            long v32;
            long v33;
            long v37;
            long v41;
            long v45;
            long v50;
            long v51;
            long v57;
            long v59;
            long v66;
            long v73;
            long v74;
            long v82;
            long v83;
            long v89;
            long v95;
            long v97;
            long v104;
            long v109;
            long v112;
            long v124;
            long v126;
            long v132;
            long v135;
            long v137;
            long v144;
            long v152;
            long v165;
            long v167;
            long v173;
            long v182;
            long v183;
            long v186;

        v7 = SW.c ^ 0x412F860A7EF0;
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(63746, v182))) == 0) {
            v57 = Object.lookup();
            return;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            return;
            v183 = v57.findStatic();
            v73 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v73, 0, Object.class);
            v73[1] = Long.TYPE;
            v73[2] = Long.TYPE;
            v82 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v57;
            v83[1] = "\u00ba";
            v83[2] = v82;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 63746, v89);
        }
        v10 = new Object[3];
        v10[0] = self.P;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        v20 = InternalUtil.invokeSpread();
        if ((v20 instanceof od) == 0) {
            // goto LABEL_83;
        }
        if (((int)(NativeSupport.raw(63749, v182))) == 0) {
            v95 = Object.lookup();
            return;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v104 = MethodType.methodType();
            return;
            v95.findStatic();
            return;
            v109 = new Class[4];
            v112 = env;
            NativeSupport.raw(a1, v109, 0, Object.class);
            v109[1] = Double.TYPE;
            v109[2] = Long.TYPE;
            v109[3] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v95;
            v126[1] = "\u00ba";
            v126[2] = v124;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 63749, v132);
        }
        v23 = new Object[4];
        v23[0] = v20;
        v27 = Double.valueOf();
        v23[1] = v27;
        v32 = Long.valueOf();
        v23[2] = v32;
        v33 = Long.valueOf();
        v23[3] = v33;
        v37 = InternalUtil.invokeSpread();
        self.B(v37);
        v186 = 1;
        if (((int)(NativeSupport.raw(63752, v182))) == 0) {
            v135 = Object.lookup();
            return;
            v137 = new Class[3];
            v137[0] = MethodHandles.Lookup.class;
            v137[1] = String.class;
            v137[2] = MethodType.class;
            v144 = MethodType.methodType();
            return;
            v135.findStatic();
            v152 = new Class[4];
            v152[0] = Object.class;
            v152[1] = Boolean.TYPE;
            v152[2] = Long.TYPE;
            v152[3] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v135;
            v167[1] = "\u00ba";
            v167[2] = v165;
            v182 = InternalUtil.invokeMethodHandle();
            v182 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 63752, v173);
        }
        v41 = new Object[4];
        v41[0] = self.M;
        v45 = Boolean.valueOf();
        v41[1] = v45;
        v50 = Long.valueOf();
        v41[2] = v50;
        v51 = Long.valueOf();
        v41[3] = v51;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef40286360  ((La/od;)V)
    // lift confidence: low
    public void B(od arg0) {
            long v12;
            long v17;
            long v18;
            long v24;
            long v29;
            long v30;
            long v34;
            float v36;
            int v37;
            long v39;
            long v44;
            long v45;
            long v49;
            float v51;
            int v52;
            long v54;
            long v59;
            long v60;
            long v64;
            float v66;
            int v67;
            long v70;
            long v72;
            long v75;
            long v80;
            long v90;
            long v93;
            long v102;
            long v104;
            long v110;
            long v113;
            long v115;
            long v122;
            long v129;
            long v132;
            long v141;
            long v143;
            long v149;
            long v152;
            long v158;
            long v165;
            long v168;
            long v177;
            long v179;
            long v183;
            long v186;
            long v192;
            long v199;
            long v202;
            long v211;
            long v213;
            long v217;
            long v220;
            long v226;
            long v231;
            long v241;
            long v243;
            long v247;
            long v249;
            long v253;
            long v257;
            long v260;
            long v261;
            long v263;
            long v264;
            long v265;
            long v267;
            long v269;
            long v271;
            long v280;
            long v286;
            long v296;
            long v299;
            long v303;
            long v306;
            long v311;
            long v313;
            long v314;
            long v318;
            long v320;
            long v326;
            long v335;
            long v345;
            long v347;
            long v351;
            long v355;
            long v360;
            long v361;
            long v381;
            long v382;
            long v383;
            long v384;
            long v386;
            long v387;
            long v391;
            long v392;
            long v395;

        if (((int)(NativeSupport.raw(63755, v381))) == 0) {
            v70 = Object.lookup();
            return;
            v72 = new Class[3];
            v75 = env;
            NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v80 = MethodType.methodType();
            v383 = v70.findStatic();
            v90 = new Class[4];
            v90[0] = Object.class;
            v93 = env;
            NativeSupport.raw(a1, v90, 1, Object.class);
            v90[2] = Long.TYPE;
            v90[3] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v70;
            v104[1] = "\u00ba";
            v104[2] = v102;
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 63755, v110);
        }
        v12 = new Object[4];
        v12[0] = self.B;
        v12[1] = arg0;
        v17 = Long.valueOf();
        v12[2] = v17;
        v18 = Long.valueOf();
        v12[3] = v18;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63758, v381))) == 0) {
            v113 = Object.lookup();
            return;
            v115 = new Class[3];
            v115[0] = MethodHandles.Lookup.class;
            v115[1] = String.class;
            v115[2] = MethodType.class;
            v122 = MethodType.methodType();
            return;
            v113.findStatic();
            v129 = new Class[3];
            v132 = env;
            NativeSupport.raw(a1, v129, 0, Object.class);
            v129[1] = Long.TYPE;
            v129[2] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v113;
            v143[1] = "\u00ba";
            v143[2] = v141;
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 63758, v149);
        }
        v24 = new Object[3];
        v24[0] = arg0;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        v36 = v34.floatValue();
        if (isnan(v36)) {
        } else {
            if (v36 < 2147483647.0) {
                v37 = (int)(fmaxf(-2147483648.0, v36));
            }
        }
        v383 = v37;
        if (((int)(NativeSupport.raw(63770, v381))) == 0) {
            v384 = Object.lookup();
            return;
            v152 = new Class[3];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v158 = MethodType.methodType();
            return;
            v384 = v384.findStatic();
            v165 = new Class[3];
            v168 = env;
            NativeSupport.raw(a1, v165, 0, Object.class);
            v165[1] = Long.TYPE;
            v165[2] = Long.TYPE;
            v177 = MethodType.methodType();
            v179 = new Object[3];
            v179[0] = v384;
            v179[1] = "\u00ba";
            v179[2] = v177;
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v183 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 63770, v183);
        }
        v39 = new Object[3];
        v39[0] = arg0;
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        v51 = v49.floatValue();
        if (isnan(v51)) {
        } else {
            if (v51 < 2147483647.0) {
                v52 = (int)(fmaxf(-2147483648.0, v51));
            }
        }
        v384 = v52;
        if (((int)(NativeSupport.raw(63772, v381))) == 0) {
            v382 = Object.lookup();
            return;
            v186 = new Class[3];
            v186[0] = MethodHandles.Lookup.class;
            v186[1] = String.class;
            v186[2] = MethodType.class;
            v192 = MethodType.methodType();
            return;
            v382 = v382.findStatic();
            v199 = new Class[3];
            v202 = env;
            NativeSupport.raw(a1, v199, 0, Object.class);
            v199[1] = Long.TYPE;
            v199[2] = Long.TYPE;
            v211 = MethodType.methodType();
            v213 = new Object[3];
            v213[0] = v382;
            v213[1] = "\u00ba";
            v213[2] = v211;
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v217 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 63772, v217);
        }
        v54 = new Object[3];
        v54[0] = arg0;
        v59 = Long.valueOf();
        v54[1] = v59;
        v60 = Long.valueOf();
        v54[2] = v60;
        v64 = InternalUtil.invokeSpread();
        v66 = v64.floatValue();
        if (isnan(v66)) {
        } else {
            if (v66 < 2147483647.0) {
                v67 = (int)(fmaxf(-2147483648.0, v66));
            }
        }
        v387 = v67;
        if (((int)(NativeSupport.raw(63773, v381))) == 0) {
            v382 = Object.lookup();
            return;
            v220 = new Class[3];
            v220[0] = MethodHandles.Lookup.class;
            v220[1] = String.class;
            v220[2] = MethodType.class;
            v226 = MethodType.methodType();
            return;
            v382 = v382.findStatic();
            return;
            v231 = new Class[2];
            v231[0] = Integer.TYPE;
            v231[1] = Long.TYPE;
            v241 = MethodType.methodType();
            v243 = new Object[3];
            v243[0] = v382;
            v243[1] = "c";
            v243[2] = v241;
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v247 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 63773, v247);
        }
        v249 = new Object[2];
        v253 = Integer.valueOf();
        v249[0] = v253;
        v257 = Long.valueOf();
        v249[1] = v257;
        v386 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63775, v392))) != 0) {
        } else {
            __rdtsc();
            v261 = NativeSupport.newString(&32);
            v392 = v261.intern();
            v263 = NewGlobalRef(v392);
            v260 = sub_46EF4360ED20(a1, 63775, v263);
        }
        if (((int)(NativeSupport.raw(63777, v391))) != 0) {
        } else {
            __rdtsc();
            v265 = NativeSupport.newString(&32);
            v391 = v265.intern();
            v267 = NewGlobalRef(v391);
            v264 = sub_46EF4360ED20(a1, 63777, v267);
        }
        if (((int)(NativeSupport.raw(63779, v381))) == 0) {
            v269 = Object.lookup();
            return;
            v271 = new Class[5];
            v271[0] = MethodHandles.Lookup.class;
            v271[1] = String.class;
            v271[2] = MethodType.class;
            v271[3] = String.class;
            v271[4] = Object[].class;
            v280 = MethodType.methodType();
            return;
            v395 = v269.findStatic();
            v286 = new Class[6];
            v286[0] = String.class;
            v286[1] = Integer.TYPE;
            v286[2] = String.class;
            v286[3] = Integer.TYPE;
            v286[4] = String.class;
            v286[5] = Integer.TYPE;
            v296 = MethodType.methodType();
            v299 = new Object[4];
            v299[0] = v269;
            v299[1] = "makeConcatWithConstants";
            v299[2] = v296;
            v299[3] = "\u0001\u0001\u0001\u0001\u0001\u0001";
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v303 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 63779, v303);
        }
        v306 = new Object[6];
        v306[0] = v386;
        v311 = Integer.valueOf();
        v306[1] = v311;
        v306[2] = v260;
        v313 = Integer.valueOf();
        v306[3] = v313;
        v306[4] = v264;
        v314 = Integer.valueOf();
        v306[5] = v314;
        v384 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63782, v381))) == 0) {
            v318 = Object.lookup();
            return;
            v320 = new Class[3];
            v320[0] = MethodHandles.Lookup.class;
            v320[1] = String.class;
            v320[2] = MethodType.class;
            v326 = MethodType.methodType();
            return;
            v382 = v318.findStatic();
            v335 = new Class[4];
            v335[0] = Object.class;
            v335[1] = Object.class;
            v335[2] = Long.TYPE;
            v335[3] = Long.TYPE;
            v345 = MethodType.methodType();
            v347 = new Object[3];
            v347[0] = v318;
            v347[1] = "\u00ba";
            v347[2] = v345;
            v381 = InternalUtil.invokeMethodHandle();
            v381 = InternalUtil.spreadOf();
            v351 = NewGlobalRef(v381);
            v381 = sub_46EF4360ED20(a1, 63782, v351);
        }
        v355 = new Object[4];
        v355[0] = self.O;
        v355[1] = v384;
        v360 = Long.valueOf();
        v355[2] = v360;
        v361 = Long.valueOf();
        v355[3] = v361;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef4028a830  ((La/od;)V)
    // lift confidence: medium
    public void Q(od arg0) {
            long v12;
            long v14;
            long v18;
            long v23;
            long v24;
            long v29;
            long v34;
            long v39;
            long v40;
            long v44;
            long v49;
            long v52;
            long v57;
            long v63;
            long v66;
            long v79;
            long v81;
            long v87;
            long v90;
            long v93;
            long v98;
            long v101;
            long v104;
            long v116;
            long v118;
            long v122;
            long v130;
            long v131;
            long v135;

        v12 = SW.c ^ 0x3330FDAA9F11;
        if (((int)(NativeSupport.raw(63764, v130))) == 0) {
            v135 = Object.lookup();
            return;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            return;
            v131 = v135.findStatic();
            v63 = new Class[4];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, Object.class);
            v63[1] = Boolean.TYPE;
            v63[2] = Long.TYPE;
            v63[3] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v135;
            v81[1] = "\u00ba";
            v81[2] = v79;
            v130 = InternalUtil.invokeMethodHandle();
            v130 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(a1, 63764, v87);
        }
        v14 = new Object[4];
        v14[0] = self.M;
        v18 = Boolean.valueOf();
        v14[1] = v18;
        v23 = Long.valueOf();
        v14[2] = v23;
        v24 = Long.valueOf();
        v14[3] = v24;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63765, v130))) == 0) {
            v135 = Object.lookup();
            return;
            v90 = new Class[3];
            v93 = env;
            NativeSupport.raw(a1, v90, 0, MethodHandles.Lookup.class);
            v90[1] = String.class;
            v90[2] = MethodType.class;
            v98 = MethodType.methodType();
            return;
            v131 = v135.findStatic();
            return;
            v101 = new Class[4];
            v104 = env;
            NativeSupport.raw(a1, v101, 0, Object.class);
            v101[1] = Double.TYPE;
            v101[2] = Long.TYPE;
            v101[3] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v135;
            v118[1] = "\u00ba";
            v118[2] = v116;
            v130 = InternalUtil.invokeMethodHandle();
            v130 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(a1, 63765, v122);
        }
        v29 = new Object[4];
        v29[0] = arg0;
        v34 = Double.valueOf();
        v29[1] = v34;
        v39 = Long.valueOf();
        v29[2] = v39;
        v40 = Long.valueOf();
        v29[3] = v40;
        v44 = InternalUtil.invokeSpread();
        if (self != 0) {
            self.t(v44);
        }
    }

    // native EA: 0x46ef4028be70  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void k(Object[] arg0) {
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
            if (((int)(NativeSupport.raw(63766, stack))) == 0) {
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
                v70[1] = "\u00ba";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.M;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef4028cb70  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void O(Object[] arg0) {
        return;
    }

    // native EA: 0x46ef4028cb80  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void o(Object[] arg0) {
            byte v10;
            byte v17;
            long v26;
            long v31;
            long v32;
            long v36;
            long v40;
            long v45;
            long v46;
            long v50;
            long v54;
            long v59;
            long v60;
            long v63;
            long v66;
            long v68;
            long v74;
            long v79;
            long v95;
            long v97;
            long v101;
            long v103;
            long v108;
            long v110;
            long v111;
            long v116;
            long v117;
            long v121;
            long v125;
            long v127;
            long v133;
            long v141;
            long v151;
            long v153;
            long v159;
            long v161;
            long v166;
            long v167;
            long v176;
            long v178;
            long v185;
            long v193;
            long v202;
            long v204;
            long v210;
            long v212;
            long v217;
            long v218;
            long v221;
            long v224;
            long v226;
            long v233;
            long v238;
            long v251;
            long v253;
            long v257;
            long v259;
            long v263;
            long v268;
            long v269;
            long v272;
            long v274;
            long v276;
            long v283;
            long v291;
            long v301;
            long v303;
            long v307;
            long v309;
            long v314;
            long v315;
            long v335;
            long v337;
            long v344;
            long v351;
            long v359;
            long v360;
            long v366;
            long v368;
            long v373;
            long v374;
            long v378;
            byte v380;
            long v388;
            long v390;
            long v397;
            long v405;
            long v408;
            long v417;
            long v419;
            long v425;
            long v428;
            long v430;
            long v437;
            long v445;
            long v448;
            long v457;
            long v459;
            long v465;
            long v468;
            long v470;
            long v476;
            long v484;
            long v493;
            long v495;
            long v501;
            long v517;
            long v518;
            long v519;
            long v520;
            long v521;
            long v522;
            long v523;
            long v526;

        v520.m256i_i64[0] = arg0;
        v520.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v520.m256i_i64[0] = arg0[1];
        v10 = arg0[1] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (v520.m256i_i64[0] == 0) {
            // goto LABEL_360;
        }
        v520.m256i_i32[0] = v520.m256i_i64[0].intValue();
        v520.m256i_i64[0] = arg0;
        v520.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_360;
        }
        if ((v520.m256i_i32[2] >= arg0.length) || (v520.m256i_i32[2] < 0)) {
            // goto LABEL_361;
        }
        v520.m256i_i64[0] = arg0[length];
        v17 = v520.m256i_i64[0] instanceof Long;
        if (v17 == 0) {
            // label LABEL_365:
            // label LABEL_361:
            return;
        }
        if (v520.m256i_i64[0] == 0) {
            // goto LABEL_360;
        }
        v520.m256i_i64[0] = v520.m256i_i64[0].longValue();
        v520.m256i_i64[1] = 0xD4E4B7EE51;
        v523 = SW.c ^ v520.m256i_i64[0];
        v526 = (SW.c ^ v520.m256i_i64[0]) ^ 0xD4E4B7EE51;
        v520.m256i_i64[0] = v526;
        v520.m256i_i64[0] = 0x6F42C5B8CC273FFA;
        v520.m256i_i64[1] = v523;
        if (((int)(NativeSupport.raw(63767, v517))) == 0) {
            v388 = Object.lookup();
            return;
            v390 = new Class[3];
            v390[0] = MethodHandles.Lookup.class;
            v390[1] = String.class;
            v390[2] = MethodType.class;
            v397 = MethodType.methodType();
            return;
            v388.findStatic();
            v405 = new Class[3];
            v408 = env;
            NativeSupport.raw(a1, v405, 0, Object.class);
            v405[1] = Long.TYPE;
            v405[2] = Long.TYPE;
            v417 = MethodType.methodType();
            v419 = new Object[3];
            v419[0] = v388;
            v419[1] = "\u00ba";
            v419[2] = v417;
            v517 = InternalUtil.invokeMethodHandle();
            v517 = InternalUtil.spreadOf();
            v425 = NewGlobalRef(v517);
            v517 = sub_46EF4360ED20(a1, 63767, v425);
        }
        v26 = new Object[3];
        v26[0] = self.f;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v519 = v36.floatValue();
        v520.m256i_i64[0] = self;
        v520.m256i_i64[0] = v520.m256i_i64[0].A;
        v520.m256i_i64[1] = 0x6F42C5B8CC273FFA;
        v520.m256i_i64[2] = v523;
        if (((int)(NativeSupport.raw(63768, v517))) == 0) {
            v428 = Object.lookup();
            return;
            v430 = new Class[3];
            v430[0] = MethodHandles.Lookup.class;
            v430[1] = String.class;
            v430[2] = MethodType.class;
            v437 = MethodType.methodType();
            return;
            v428.findStatic();
            v445 = new Class[3];
            v448 = env;
            NativeSupport.raw(a1, v445, 0, Object.class);
            v445[1] = Long.TYPE;
            v445[2] = Long.TYPE;
            v457 = MethodType.methodType();
            v459 = new Object[3];
            v459[0] = v428;
            v459[1] = "\u00ba";
            v459[2] = v457;
            v517 = InternalUtil.invokeMethodHandle();
            v517 = InternalUtil.spreadOf();
            v465 = NewGlobalRef(v517);
            v517 = sub_46EF4360ED20(a1, 63768, v465);
        }
        v40 = new Object[3];
        v40[0] = v520.m256i_i64[0];
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v50 = InternalUtil.invokeSpread();
        v520.m256i_i32[0] = v50.floatValue();
        v520.m256i_i64[1] = self;
        v520.m256i_i64[1] = v520.m256i_i64[1].E;
        v520.m256i_i64[2] = 0x6F42C5B8CC273FFA;
        v520.m256i_i64[3] = v523;
        if (((int)(NativeSupport.raw(63769, v517))) == 0) {
            v468 = Object.lookup();
            return;
            v470 = new Class[3];
            v470[0] = MethodHandles.Lookup.class;
            v470[1] = String.class;
            v470[2] = MethodType.class;
            v476 = MethodType.methodType();
            return;
            v518 = v468.findStatic();
            v484 = new Class[3];
            v484[0] = Object.class;
            v484[1] = Long.TYPE;
            v484[2] = Long.TYPE;
            v493 = MethodType.methodType();
            v495 = new Object[3];
            v495[0] = v468;
            v495[1] = "\u00ba";
            v495[2] = v493;
            v517 = InternalUtil.invokeMethodHandle();
            v517 = InternalUtil.spreadOf();
            v501 = NewGlobalRef(v517);
            v517 = sub_46EF4360ED20(a1, 63769, v501);
        }
        v54 = new Object[3];
        v54[0] = v520.m256i_i64[1];
        v59 = Long.valueOf();
        v54[1] = v59;
        v60 = Long.valueOf();
        v54[2] = v60;
        v63 = InternalUtil.invokeSpread();
        v520.m256i_i32[2] = v63.floatValue();
        v520.m256i_i64[2] = 0x6F5C47B890C1A801;
        v520.m256i_i64[3] = v523;
        if (((int)(NativeSupport.raw(63771, v517))) == 0) {
            v66 = Object.lookup();
            return;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v74 = MethodType.methodType();
            return;
            v522 = v66.findStatic();
            return;
            v79 = new Class[5];
            v79[0] = Float.TYPE;
            v79[1] = Float.TYPE;
            v79[2] = Float.TYPE;
            v79[3] = Long.TYPE;
            v79[4] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v66;
            v97[1] = "G";
            v97[2] = v95;
            v517 = InternalUtil.invokeMethodHandle();
            v517 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v517);
            v517 = sub_46EF4360ED20(a1, 63771, v101);
        }
        v103 = new Object[5];
        v108 = Float.valueOf();
        v103[0] = v108;
        v110 = Float.valueOf();
        v103[1] = v110;
        v111 = Float.valueOf();
        v103[2] = v111;
        v116 = Long.valueOf();
        v103[3] = v116;
        v117 = Long.valueOf();
        v103[4] = v117;
        v121 = InternalUtil.invokeSpread();
        v520.m256i_i64[0] = v121;
        v520.m256i_i64[1] = 0x6F5D4E450BD4A6B8;
        v520.m256i_i64[2] = v523;
        if (((int)(NativeSupport.raw(63774, v517))) == 0) {
            v125 = Object.lookup();
            return;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v133 = MethodType.methodType();
            return;
            v522 = v125.findStatic();
            v141 = new Class[4];
            v141[0] = Object.class;
            v141[1] = Object.class;
            v141[2] = Long.TYPE;
            v141[3] = Long.TYPE;
            v151 = MethodType.methodType();
            v153 = new Object[3];
            v153[0] = v125;
            v153[1] = "\u00ba";
            v153[2] = v151;
            v517 = InternalUtil.invokeMethodHandle();
            v517 = InternalUtil.spreadOf();
            v159 = NewGlobalRef(v517);
            v517 = sub_46EF4360ED20(a1, 63774, v159);
        }
        v161 = new Object[4];
        v161[0] = self.w;
        v161[1] = v520.m256i_i64[0];
        v166 = Long.valueOf();
        v161[2] = v166;
        v167 = Long.valueOf();
        v161[3] = v167;
        InternalUtil.invokeSpread();
        v520.m256i_i64[0] = v121;
        v520.m256i_i32[2] = 1132396544;
        v520.m256i_i64[2] = self;
        v520.m256i_i64[2] = v520.m256i_i64[2].R;
        v520.m256i_i64[3] = 0x6F42C5B8CC273FFA;
        if (((int)(NativeSupport.raw(63776, v517))) == 0) {
            v176 = Object.lookup();
            return;
            v178 = new Class[3];
            v178[0] = MethodHandles.Lookup.class;
            v178[1] = String.class;
            v178[2] = MethodType.class;
            v185 = MethodType.methodType();
            return;
            v518 = v176.findStatic();
            v193 = new Class[3];
            v193[0] = Object.class;
            v193[1] = Long.TYPE;
            v193[2] = Long.TYPE;
            v202 = MethodType.methodType();
            v204 = new Object[3];
            v204[0] = v176;
            v204[1] = "\u00ba";
            v204[2] = v202;
            v517 = InternalUtil.invokeMethodHandle();
            v517 = InternalUtil.spreadOf();
            v210 = NewGlobalRef(v517);
            v517 = sub_46EF4360ED20(a1, 63776, v210);
        }
        v212 = new Object[3];
        v212[0] = v520.m256i_i64[2];
        v217 = Long.valueOf();
        v212[1] = v217;
        v218 = Long.valueOf();
        v212[2] = v218;
        v221 = InternalUtil.invokeSpread();
        v520.m256i_i32[4] = v221.floatValue();
        v520 = (float)(v520 * v520);
        v520.m256i_i64[2] = 0x6F5D2425C747C95C;
        v520.m256i_i64[3] = v523;
        if (((int)(NativeSupport.raw(63778, v517))) == 0) {
            v224 = Object.lookup();
            return;
            v226 = new Class[3];
            v226[0] = MethodHandles.Lookup.class;
            v226[1] = String.class;
            v226[2] = MethodType.class;
            v233 = MethodType.methodType();
            return;
            v522 = v224.findStatic();
            return;
            v238 = new Class[4];
            v238[0] = Object.class;
            v238[1] = Double.TYPE;
            v238[2] = Long.TYPE;
            v238[3] = Long.TYPE;
            v251 = MethodType.methodType();
            v253 = new Object[3];
            v253[0] = v224;
            v253[1] = "\u00ba";
            v253[2] = v251;
            v517 = InternalUtil.invokeMethodHandle();
            v517 = InternalUtil.spreadOf();
            v257 = NewGlobalRef(v517);
            v517 = sub_46EF4360ED20(a1, 63778, v257);
        }
        v259 = new Object[4];
        v259[0] = v520.m256i_i64[0];
        v263 = Double.valueOf();
        v259[1] = v263;
        v268 = Long.valueOf();
        v259[2] = v268;
        v269 = Long.valueOf();
        v259[3] = v269;
        v272 = InternalUtil.invokeSpread();
        v520.m256i_i64[0] = v272;
        v520.m256i_i64[1] = 0x6F5D4E450BD4A6B8;
        v520.m256i_i64[2] = v523;
        if (((int)(NativeSupport.raw(63781, v517))) == 0) {
            v274 = Object.lookup();
            return;
            v276 = new Class[3];
            v276[0] = MethodHandles.Lookup.class;
            v276[1] = String.class;
            v276[2] = MethodType.class;
            v283 = MethodType.methodType();
            return;
            v522 = v274.findStatic();
            v291 = new Class[4];
            v291[0] = Object.class;
            v291[1] = Object.class;
            v291[2] = Long.TYPE;
            v291[3] = Long.TYPE;
            v301 = MethodType.methodType();
            v303 = new Object[3];
            v303[0] = v274;
            v303[1] = "\u00ba";
            v303[2] = v301;
            v517 = InternalUtil.invokeMethodHandle();
            v517 = InternalUtil.spreadOf();
            v307 = NewGlobalRef(v517);
            v517 = sub_46EF4360ED20(a1, 63781, v307);
        }
        v309 = new Object[4];
        v309[0] = self.P;
        v309[1] = v520.m256i_i64[0];
        v314 = Long.valueOf();
        v309[2] = v314;
        v315 = Long.valueOf();
        v309[3] = v315;
        InternalUtil.invokeSpread();
        v520.m256i_i64[0] = v526;
        v520.m256i_i32[2] = v520.m256i_i32[0];
        v520.m256i_i32[4] = 2;
        v520.m256i_i64[2] = new Object[v520.m256i_u32[4]];
        if (v520.m256i_i64[2] == 0) {
            return;
        }
        *(v520.m256i_u64[2]) = *(v520.m256i_u64[1]);
        v520.m256i_i64[1] = v520.m256i_i64[3];
        v520.m256i_i64[2] = v520.m256i_i64[3];
        v520.m256i_i64[3] = v520.m256i_i64[2];
        v520.m256i_i64[3] = Integer.valueOf(v520.m256i_u64[3]);
        v521 = 1;
        v520.m256i_i64[3] = v521;
        if (v520.m256i_i64[2] == 0) {
            // goto LABEL_360;
        }
        v520.m256i_i64[2][0] = /*value unresolved*/ null;
        *(v520.m256i_u64[1]) = *v520.m256i_i8;
        v520.m256i_i64[0] = v520.m256i_i64[2];
        *(v520.m256i_u64[2]) = *(v520.m256i_u64[1]);
        v520.m256i_i64[1] = v520.m256i_i64[3];
        v520.m256i_i64[2] = Long.valueOf(v520.m256i_u64[2]);
        v520.m256i_i32[6] = 0;
        v520.m256i_i64[2] = v520.m256i_i64[3];
        v520.m256i_i64[3] = v520.m256i_i64[2];
        v520.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_360;
        }
        self.G(v520);
        v520.m256i_i64[0] = self;
        v520.m256i_i64[0] = v520.m256i_i64[0].P;
        v520.m256i_i64[1] = 0x6F4553260DC164C2;
        v520.m256i_i64[2] = v523;
        if (((int)(NativeSupport.raw(63784, v517))) == 0) {
            v335 = Object.lookup();
            return;
            v337 = new Class[3];
            v337[0] = MethodHandles.Lookup.class;
            v337[1] = String.class;
            v337[2] = MethodType.class;
            v344 = MethodType.methodType();
            return;
            v335.findStatic();
            v351 = new Class[3];
            v351[0] = Object.class;
            v351[1] = Long.TYPE;
            v351[2] = Long.TYPE;
            v359 = MethodType.methodType();
            v360 = new Object[3];
            v360[0] = v335;
            v360[1] = "\u00ba";
            v360[2] = v359;
            v517 = InternalUtil.invokeMethodHandle();
            v517 = InternalUtil.spreadOf();
            v366 = NewGlobalRef(v517);
            v517 = sub_46EF4360ED20(a1, 63784, v366);
        }
        v368 = new Object[3];
        v368[0] = v520.m256i_i64[0];
        v373 = Long.valueOf();
        v368[1] = v373;
        v374 = Long.valueOf();
        v368[2] = v374;
        v378 = InternalUtil.invokeSpread();
        v520.m256i_i64[0] = v378;
        v380 = v520.m256i_i64[0] instanceof od;
        if (v380 != 0) {
            if (self.j != 0) {
                self.j.accept(v520);
                return;
            }
            // label LABEL_360:
            // goto LABEL_361;
        }
        // goto LABEL_365;
    }

    // native EA: 0x46ef40292d20  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void G(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x6, CallStaticObjectMethodA x12, CallVoidMethodA x2, ExceptionCheck x311, ExceptionClear x183, ExceptionOccurred x207, GetArrayLength x6, GetObjectArrayElement x4, GetObjectField x13, GetStaticLongField x2, GetStaticObjectField x63, IsInstanceOf x203, NewGlobalRef x25, NewObjectArray x103, NewString x1, NewStringUTF x49, PopLocalFrame x1, SetObjectArrayElement x317, Throw x4, Thr
        return;
    }

    // native EA: 0x46ef402a8280  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void X(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            int v28;
            int v30;
            int v31;
            int v32;
            long v36;
            long v38;
            long v45;
            long v53;
            long v62;
            long v64;
            long v70;
            long v72;
            long v77;
            long v78;
            long v82;
            int v84;
            int v93;
            long v97;
            long v100;
            long v102;
            long v103;
            long v106;
            long v110;
            long v112;
            long v118;
            long v119;
            long v123;
            long v124;
            long v129;
            long v132;
            long v135;
            long v141;
            long v143;
            long v147;
            long v153;
            long v154;
            long v158;
            byte v160;
            int v164;
            long v172;
            long v175;
            long v178;
            long v180;
            long v183;
            long v187;
            long v189;
            long v195;
            long v199;
            long v204;
            long v207;
            long v209;
            long v215;
            long v217;
            long v221;
            long v227;
            long v228;
            long v237;
            long v239;
            long v246;
            long v254;
            long v269;
            long v271;
            long v277;
            long v279;
            long v283;
            long v288;
            long v290;
            long v291;
            long v299;
            long v301;
            long v304;
            long v310;
            long v313;
            long v319;
            long v322;
            long v324;
            long v330;
            long v331;
            long v332;
            long v334;
            long v336;
            long v337;
            long v339;
            long v344;
            long v350;
            long v351;
            long v357;
            long v358;
            long v359;
            long v361;
            long v362;
            long v364;
            long v367;
            long v372;
            long v373;
            long v377;
            long v378;
            long v382;
            long v384;
            long v391;
            long v396;
            long v405;
            long v407;
            long v413;
            long v415;
            long v416;
            long v419;
            long v423;
            long v425;
            long v431;
            long v432;
            long v437;
            long v439;
            long v442;
            long v443;
            long v449;
            long v451;
            long v457;
            long v460;
            long v462;
            long v467;
            long v471;
            long v472;
            long v473;
            long v474;
            long v475;
            long v478;
            long v481;
            long v483;
            long v492;

        v473.m256i_i32[0] = 0;
        if (arg0 == 0) {
            // goto LABEL_359;
        }
        if (arg0.length <= 0) {
            // goto LABEL_360;
        }
        if (Long.class == 0) {
            // goto LABEL_362;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_360;
        }
        if (Long.class == 0) {
            // goto LABEL_362;
        }
        if (self.longValue == 0) {
            // goto LABEL_362;
        }
        if (arg0[0] == 0) {
            // label LABEL_359:
            // label LABEL_360:
            // goto LABEL_362;
        }
        v472 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        if (SW.class == 0) {
            // goto LABEL_362;
        }
        if (SW.c == 0) {
            // goto LABEL_362;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        v15 = SW.c ^ v472;
        v473.m256i_i64[0] = 0x37F7A3C27B25;
        if (((int)(NativeSupport.raw(63788, v475))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            if (lookup == 0) {
                // goto LABEL_362;
            }
            v299 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            // goto LABEL_362;
            if (Class.class == 0) {
                // goto LABEL_362;
            }
            v301 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_362;
            }
            v304 = env;
            NativeSupport.raw(a1, v301, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_362;
            }
            v301[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_362;
            }
            v301[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_362;
            }
            v310 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_362;
            }
            if (self.findStatic == 0) {
                // goto LABEL_362;
            }
            v478 = v299.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            // goto LABEL_362;
            if (Class.class == 0) {
                // goto LABEL_362;
            }
            v313 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_362;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_362;
            }
            v319 = GetStaticObjectField(Long.class);
            v313[0] = v319;
            v313[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_362;
            }
            v322 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            v324 = new Object[3];
            v324[0] = v299;
            v324[1] = "G";
            v324[2] = v322;
            if (InternalUtil.class == 0) {
                // goto LABEL_362;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_362;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_362;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            v330 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63788, v330);
        }
        if (Object.class == 0) {
            // goto LABEL_362;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_362;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_362;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_362;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_362;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        v492 = v15 ^ 0x37F7A3C27B25;
        v28 = -(v15 != 1);
        if (v15 <= 0) {
        }
        v478 = 1;
        v30 = -(v15 != 0xE187674D71DF9424);
        if (v15 >= 0xE187674D71DF9425) {
        }
        // label LABEL_27:
        // label LABEL_28:
        v483 = 0;
        v471 = 0;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_362;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
        }
        if (SW.class == 0) {
            // goto LABEL_362;
        }
        if (self.F == 0) {
            // goto LABEL_362;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        v473.m256i_i64[0] = 0x61346886E7D88432;
        v473.m256i_i64[1] = v15;
        if (((int)(NativeSupport.raw(63789, v475))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            if (lookup == 0) {
                // goto LABEL_362;
            }
            v36 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            // goto LABEL_362;
            if (Class.class == 0) {
                // goto LABEL_362;
            }
            v38 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_362;
            }
            v38[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_362;
            }
            v38[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_362;
            }
            v38[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_362;
            }
            v45 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            // goto LABEL_362;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_362;
            }
            if (self.findStatic == 0) {
                // goto LABEL_362;
            }
            v481 = v36.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (Integer.class == 0) {
                // goto LABEL_362;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_362;
            }
            if (Class.class == 0) {
                // goto LABEL_362;
            }
            v53 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            v53[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_362;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_362;
            }
            v53[1] = Long.TYPE;
            v53[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_362;
            }
            v62 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            v64 = new Object[3];
            v64[0] = v36;
            v64[1] = "\u00ba";
            v64[2] = v62;
            if (InternalUtil.class == 0) {
                // goto LABEL_362;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_362;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_362;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            v70 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63789, v70);
        }
        if (Object.class == 0) {
            // goto LABEL_362;
        }
        v72 = new Object[3];
        v72[0] = self.F;
        if (Long.class == 0) {
            // goto LABEL_362;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_362;
        }
        v77 = Long.valueOf();
        v72[1] = v77;
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        v78 = Long.valueOf();
        v72[2] = v78;
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_362;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_362;
        }
        v82 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        if (Integer.class == 0) {
            // goto LABEL_362;
        }
        if (self.intValue == 0) {
            // goto LABEL_362;
        }
        v472 = v82.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        if (((int)v471) < ((int)v472)) {
            // goto LABEL_80;
        }
        while (1) {
            v471 = __PAIR64__((int)(v15 >>> 32), 1);
            if (v15 > 0xE187674D71DF9423) {
                // goto LABEL_362;
            }
            v93 = 0 + 1;
            if (v93 >= 0x100) {
        }
            // label LABEL_80:
            v473.m256i_i64[0] = v15;
            v472 = (int)v478;
            if (((int)v478) >= 0) {
                // goto LABEL_81;
            }
            if (self == 0) {
                v175 = env;
                if (NullPointerException.class == 0) {
                    v337 = NativeSupport.raw(a1);
                    // goto LABEL_304;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_303;
                }
            }
            // label LABEL_303:
            v337 = NativeSupport.exceptionOccurred();
            // label LABEL_304:
            v339 = env;
            if (NumberFormatException.class != 0) {
                if ((NativeSupport.raw(a1, v337, NumberFormatException.class)) != 0) {
                    // goto LABEL_324;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_301:
            Throw(v337);
            // goto LABEL_362;
            if (v27 != 0) {
                break;
            }
            // label LABEL_216:
            v472 = v483;
            if (SW.class == 0) {
                // goto LABEL_362;
            }
            if (SW.o == 0) {
                // goto LABEL_362;
            }
            v473.m256i_i64[0] = SW.o;
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            v473.m256i_i64[1] = 0x612EF8594BE5C53F;
            v473.m256i_i64[2] = v15;
            if (((int)(NativeSupport.raw(63810, v475))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_362;
                }
                if (lookup == 0) {
                    // goto LABEL_362;
                }
                v237 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                // goto LABEL_362;
                if (Class.class == 0) {
                    // goto LABEL_362;
                }
                v239 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_362;
                }
                v239[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_362;
                }
                v239[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_362;
                }
                v239[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_362;
                }
                v246 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_362;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_362;
                }
                v481 = v237.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                if (Void.class == 0) {
                    // goto LABEL_362;
                }
                if (Void.TYPE == 0) {
                    // goto LABEL_362;
                }
                if (Class.class == 0) {
                    // goto LABEL_362;
                }
                v254 = new Class[5];
                if (Object.class == 0) {
                    // goto LABEL_362;
                }
                v254[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_362;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_362;
                }
                v254[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_362;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_362;
                }
                v254[2] = Long.TYPE;
                v254[3] = Long.TYPE;
                v254[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_362;
                }
                v269 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                if (Object.class == 0) {
                    // goto LABEL_362;
                }
                v271 = new Object[3];
                v271[0] = v237;
                v271[1] = "\u00ba";
                v271[2] = v269;
                if (InternalUtil.class == 0) {
                    // goto LABEL_362;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_362;
                }
                v475 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_362;
                }
                v475 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                v277 = NewGlobalRef(v475);
                v475 = sub_46EF4360ED20(a1, 63810, v277);
            }
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            v279 = new Object[5];
            v279[0] = self;
            if (Integer.class == 0) {
                // goto LABEL_362;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_362;
            }
            v283 = Integer.valueOf();
            v279[1] = v283;
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (Long.class == 0) {
                // goto LABEL_362;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_362;
            }
            v288 = Long.valueOf();
            v279[2] = v288;
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            v290 = Long.valueOf();
            v279[3] = v290;
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            v291 = Long.valueOf();
            v279[4] = v291;
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_362;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_362;
            }
            InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_362;
            }
            // label LABEL_263:
            v84 = v483 + 1;
            if (v27 != 0) {
                v31 = v483 + 1;
                v32 = v93 + 1;
                if (v32 >= 0x100) {
                    // goto LABEL_27;
                }
                // goto LABEL_28;
            }
        }
        v472 = v483;
        v473.m256i_i64[0] = 0x61219BB67C304DED;
        v473.m256i_i64[1] = v15;
        if (((int)(NativeSupport.raw(63791, v475))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_295;
            }
            if (lookup == 0) {
                // goto LABEL_295;
            }
            v178 = Object.lookup();
            // goto LABEL_295;
            v118 = env;
            if (Class.class == 0) {
                // goto LABEL_307;
            }
            v180 = NativeSupport.raw(a1, 3, Class.class, 0);
            v118 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_307;
            }
            NativeSupport.raw(a1, v180, 0, MethodHandles.Lookup.class);
            v118 = env;
            NativeSupport.raw(a1, v180, 2, v183);
            if (methodType == 0) {
                // goto LABEL_295;
            }
            v187 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_295;
            }
            // goto LABEL_295;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_295;
            }
            v189 = env;
            v462 = NativeSupport.raw(a1, "c");
            v481 = v178.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_295;
            }
            if (Object.class == 0) {
                // goto LABEL_295;
            }
            v118 = env;
            if (Class.class == 0) {
                // goto LABEL_307;
            }
            v195 = NativeSupport.raw(a1, 4, Class.class, 0, v462, v187);
            v195[0] = Object.class;
            if (Integer.class == 0) {
                // goto LABEL_295;
            }
            v123 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_316;
            }
            v199 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v195[1] = v199;
            if (Long.class == 0) {
                // goto LABEL_295;
            }
            v123 = env;
            if (Long.TYPE == 0) {
                // label LABEL_316:
                v331 = NativeSupport.raw(a1);
                // goto LABEL_296;
            }
            v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v195[2] = v204;
            v195[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_295;
            }
            v207 = Object.methodType();
            v118 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            v209 = NativeSupport.raw(a1, 3, Object.class, 0, v195);
            v209[0] = v178;
            v209[1] = "\u00ba";
            v209[2] = v207;
            if (InternalUtil.class == 0) {
                // goto LABEL_295;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_295;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_295;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_295;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_295;
            }
            v215 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63791, v215);
            // goto LABEL_200;
            v331 = NativeSupport.raw(a1);
            // label LABEL_296:
            v334 = env;
            if (NumberFormatException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_301;
            }
            if ((NativeSupport.raw(a1, v331, NumberFormatException.class)) != 0) {
                // goto LABEL_324;
            }
            if ((v331 instanceof NumberFormatException) == 0) {
                // goto LABEL_301;
            }
            // label LABEL_342:
            // goto LABEL_347;
        }
        // label LABEL_200:
        v118 = env;
        if (Object.class == 0) {
            // goto LABEL_307;
        }
        v217 = NativeSupport.raw(a1, 4, Object.class, 0);
        v217[0] = v331;
        if (Integer.class == 0) {
            // goto LABEL_295;
        }
        if (Integer.class == 0) {
            // goto LABEL_295;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_295;
        }
        v221 = Integer.valueOf();
        v217[1] = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_295;
        }
        if (Long.class == 0) {
            // goto LABEL_295;
        }
        if (Long.class == 0) {
            // goto LABEL_295;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_295;
        }
        v227 = Long.valueOf();
        v217[2] = v227;
        if (NativeSupport.hasException()) {
            // goto LABEL_295;
        }
        v228 = Long.valueOf();
        v217[3] = v228;
        // label LABEL_295:
        v331 = NativeSupport.exceptionOccurred();
        // goto LABEL_296;
        // label LABEL_81:
        if (yK.class == 0) {
            v332 = NativeSupport.exceptionOccurred();
            v344 = env;
            if ((NativeSupport.raw(a1, v332, NumberFormatException.class)) != 0) {
                // goto LABEL_324;
            }
            if ((v332 instanceof NumberFormatException) == 0) {
                // goto LABEL_366;
            }
            // label LABEL_346:
            // goto LABEL_347;
            // label LABEL_332:
            NativeSupport.raw(a1);
            // label LABEL_333:
            // goto LABEL_366;
        }
        if ((v332 instanceof yK) == 0) {
            // label LABEL_318:
            // goto LABEL_319;
        }
        v473.m256i_i64[0] = self;
        if (self == 0) {
            v97 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_396;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_295;
            }
        }
        if (SW.class == 0) {
            // goto LABEL_321;
        }
        if (self.F == 0) {
            // goto LABEL_321;
        }
        v473.m256i_i64[0] = v473.m256i_i64[0].F;
        if (NativeSupport.hasException()) {
            // goto LABEL_295;
        }
        v473.m256i_i32[2] = v483;
        v473.m256i_i64[2] = 0x61219BB67C304DED;
        v473.m256i_i64[3] = v15;
        if (((int)(NativeSupport.raw(63796, v475))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_321;
            }
            if (lookup == 0) {
                // goto LABEL_321;
            }
            v100 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_295;
            }
            // goto LABEL_321;
            v102 = env;
            if (Class.class == 0) {
                // goto LABEL_302;
            }
            v103 = NativeSupport.raw(a1, 3, Class.class, 0);
            v102 = env;
            // label LABEL_302:
            v336 = NativeSupport.raw(a1);
            // goto LABEL_322;
            NativeSupport.raw(a1, v103, 2, v106);
            if (methodType == 0) {
                // goto LABEL_321;
            }
            v110 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_295;
            }
            // goto LABEL_321;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_321;
            }
            v112 = env;
            if (self.findStatic == 0) {
                v336 = NativeSupport.raw(a1);
                // goto LABEL_322;
            }
            v460 = NativeSupport.raw(a1, "c");
            v481 = v100.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_295;
            }
            if (Object.class == 0) {
                // goto LABEL_295;
            }
            v118 = env;
            if (Class.class == 0) {
                // goto LABEL_307;
            }
            v119 = NativeSupport.raw(a1, 4, Class.class, 0, v460, v110);
            v119[0] = Object.class;
            if (Integer.class == 0) {
                // goto LABEL_295;
            }
            v123 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_316;
            }
            v124 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v119[1] = v124;
            if (Long.class == 0) {
                // goto LABEL_295;
            }
            v123 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_316;
            }
            v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v119[2] = v129;
            v119[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_295;
            }
            v132 = Object.methodType();
            v118 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            v135 = NativeSupport.raw(a1, 3, Object.class, 0, v119);
            v135[0] = v100;
            v135[1] = "\u00ba";
            v135[2] = v132;
            if (InternalUtil.class == 0) {
                // goto LABEL_295;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_295;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_295;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_295;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_295;
            }
            v141 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63796, v141);
        }
        v102 = env;
        if (Object.class == 0) {
            // goto LABEL_302;
        }
        v143 = NativeSupport.raw(a1, 4, Object.class, 0);
        v143[0] = v473.m256i_i64[0];
        if (Integer.class == 0) {
            // goto LABEL_321;
        }
        if (Integer.class == 0) {
            // goto LABEL_321;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_321;
        }
        v147 = Integer.valueOf();
        v143[1] = v147;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_321;
        }
        v153 = Long.valueOf();
        v143[2] = v153;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v154 = Long.valueOf();
        v143[3] = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_321;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_321;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_321;
        }
        v158 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v473.m256i_i64[0] = v158;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (yK.class == 0) {
            // goto LABEL_321;
        }
        v160 = v473.m256i_i64[0] instanceof yK;
        if (v160 == 0) {
            // goto LABEL_318;
        }
        if (yK.class == 0) {
            // goto LABEL_321;
        }
        if (self.C == 0) {
            // goto LABEL_321;
        }
        if (v473.m256i_i64[0] == 0) {
            // goto LABEL_309;
        }
        v473.m256i_i64[0] = v473.m256i_i64[0].C();
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v473.m256i_i64[1] = v492;
        *(v473.m256i_u64[1]) = *v473.m256i_i8;
        v473.m256i_i64[0] = v473.m256i_i64[2];
        v473.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        v473.m256i_i64[2] = new Object[v473.m256i_u32[4]];
        if (v473.m256i_i64[2] == 0) {
            // goto LABEL_321;
        }
        *(v473.m256i_u64[2]) = *(v473.m256i_u64[1]);
        v164 = *(v473.m256i_u64[2]);
        v473.m256i_i64[1] = v473.m256i_i64[3];
        v473.m256i_i64[2] = v473.m256i_i64[3];
        v474 = 1;
        v473.m256i_i64[3] = v474;
        if (v473.m256i_i64[1] == 0) {
            // goto LABEL_309;
        }
        *((v164) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        *(v473.m256i_u64[1]) = *v473.m256i_i8;
        v473.m256i_i64[0] = v473.m256i_i64[2];
        *(v473.m256i_u64[2]) = *(v473.m256i_u64[1]);
        v473.m256i_i64[1] = v473.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        if (Long.class == 0) {
            // goto LABEL_321;
        }
        v102 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_302;
        }
        v473.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v473.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        v473.m256i_i32[6] = 0;
        v473.m256i_i64[2] = v473.m256i_i64[3];
        v473.m256i_i64[3] = v473.m256i_i64[2];
        v473.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (SW.class == 0) {
            // goto LABEL_321;
        }
        if (self.R == 0) {
            // goto LABEL_321;
        }
        if (self == 0) {
            // goto LABEL_309;
        }
        v472 = self.R(v473);
        if (NativeSupport.hasException()) {
            // goto LABEL_321;
        }
        if (yK.class == 0) {
            // goto LABEL_321;
        }
        if (self.h == 0) {
            // goto LABEL_321;
        }
        if (v332 != 0) {
            v471 = v332.h(v472);
            if (NativeSupport.hasException()) {
                // goto LABEL_321;
            }
            if (((int)v471) == 0) {
                // goto LABEL_263;
            }
            // goto LABEL_160;
            v172 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            // label LABEL_160:
            if (SW.class == 0) {
                // goto LABEL_337;
            }
            if (self.F == 0) {
                // goto LABEL_337;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            // goto LABEL_216;
            v362 = NativeSupport.raw(a1);
            // label LABEL_338:
            v364 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_365;
            }
            if ((NativeSupport.raw(a1, v362, NumberFormatException.class)) == 0) {
                // goto LABEL_366;
            }
            // goto LABEL_342;
        }
        // label LABEL_309:
        // label LABEL_319:
        v97 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_321:
            v336 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_396:
            v336 = NativeSupport.raw(a1);
        }
        // label LABEL_322:
        v344 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_332;
        }
        if ((NativeSupport.raw(a1, v336, NumberFormatException.class)) == 0) {
            if ((v336 instanceof NumberFormatException) == 0) {
                // goto LABEL_366;
            }
            // goto LABEL_342;
        }
        // label LABEL_324:
        v473.m256i_i64[0] = v15;
        if (((int)(NativeSupport.raw(63804, v475))) != 0) {
            // goto LABEL_325;
        }
        if (Object.class == 0) {
            // goto LABEL_337;
        }
        if (lookup == 0) {
            // goto LABEL_337;
        }
        v361 = Object.lookup();
        // goto LABEL_337;
        v415 = env;
        if (Class.class == 0) {
            // goto LABEL_416;
        }
        v416 = NativeSupport.raw(a1, 3, Class.class, 0);
        v415 = env;
        // label LABEL_416:
        v362 = NativeSupport.raw(a1);
        // goto LABEL_338;
        NativeSupport.raw(a1, v416, 2, v419);
        if (methodType == 0) {
            // goto LABEL_337;
        }
        v423 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_337;
        }
        // goto LABEL_337;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_337;
        }
        v425 = env;
        if (self.findStatic == 0) {
            v362 = NativeSupport.raw(a1);
            // goto LABEL_338;
        }
        v467 = NativeSupport.raw(a1, "c");
        v361.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_337:
            v362 = NativeSupport.exceptionOccurred();
            // goto LABEL_338;
        }
        if (NumberFormatException.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_333;
        }
        v431 = env;
        if (Class.class == 0) {
            // goto LABEL_441;
        }
        v432 = NativeSupport.raw(a1, 3, Class.class, 0, v467, v423);
        v431 = env;
        if (Object.class == 0) {
            // goto LABEL_441;
        }
        NativeSupport.raw(a1, v432, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_415;
        }
        v437 = env;
        if (Long.TYPE != 0) {
            v439 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v432[1] = v439;
            v432[2] = Long.TYPE;
            // label LABEL_415:
            // goto LABEL_442;
            v431 = env;
            v451 = NativeSupport.raw(a1, 3, Object.class, 0, v432);
            v451[0] = v361;
            v451[1] = "G";
            v451[2] = v442;
            if (InternalUtil.class == 0) {
                // goto LABEL_415;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_415;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_415;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_415;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_415;
            }
            v457 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63804, v457);
            // label LABEL_325:
            v350 = env;
            if (Object.class != 0) {
                v351 = NativeSupport.raw(a1, 3, Object.class, 0);
                v351[0] = v336;
                if (Long.class == 0) {
                    // goto LABEL_331;
                }
                if (Long.class == 0) {
                    // goto LABEL_331;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_331;
                }
                v357 = Long.valueOf();
                v351[1] = v357;
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                v358 = Long.valueOf();
                v351[2] = v358;
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (v336 != 0) {
                    Throw();
                    // goto LABEL_331;
                }
                v449 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_331;
                v359 = NativeSupport.raw(a1);
            } else {
                v359 = NativeSupport.raw(a1);
            }
            v364 = env;
            if ((NativeSupport.raw(a1, v359, NumberFormatException.class)) != 0) {
                // goto LABEL_346;
            }
            // label LABEL_366:
            v378 = env;
            // label LABEL_367:
            NativeSupport.raw(a1);
            // goto LABEL_362;
            // label LABEL_365:
            NativeSupport.raw(a1);
            // goto LABEL_366;
            // label LABEL_441:
            v443 = NativeSupport.raw(a1);
        } else {
            v443 = NativeSupport.raw(a1);
        }
        // label LABEL_442:
        if ((v443 instanceof NumberFormatException) == 0) {
            v378 = env;
            // goto LABEL_367;
        }
        // label LABEL_347:
        v473.m256i_i64[0] = v15;
        if (((int)(NativeSupport.raw(63808, v475))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            if (lookup == 0) {
                // goto LABEL_362;
            }
            v382 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            // goto LABEL_362;
            if (Class.class == 0) {
                // goto LABEL_362;
            }
            v384 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_362;
            }
            v384[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_362;
            }
            v384[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_362;
            }
            v384[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_362;
            }
            v391 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            // goto LABEL_362;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_362;
            }
            if (self.findStatic == 0) {
                // goto LABEL_362;
            }
            v382.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            // goto LABEL_362;
            if (Class.class == 0) {
                // goto LABEL_362;
            }
            v396 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            v396[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_362;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_362;
            }
            v396[1] = Long.TYPE;
            v396[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_362;
            }
            v405 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            v407 = new Object[3];
            v407[0] = v382;
            v407[1] = "G";
            v407[2] = v405;
            if (InternalUtil.class == 0) {
                // goto LABEL_362;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_362;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_362;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            v413 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 63808, v413);
        }
        v367 = new Object[3];
        v367[0] = v443;
        v372 = Long.valueOf();
        v367[1] = v372;
        v373 = Long.valueOf();
        v367[2] = v373;
        v377 = InternalUtil.invokeSpread();
        if (v377 != 0) {
            v378 = env;
            // goto LABEL_367;
        }
        // goto LABEL_359;
        // label LABEL_362:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef402ad760  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String W(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x4, ExceptionCheck x229, ExceptionClear x5, ExceptionOccurred x10, GetArrayLength x3, GetObjectArrayElement x3, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x53, IsInstanceOf x6, NewGlobalRef x20, NewObjectArray x81, NewStringUTF x42, SetObjectArrayElement x247, Throw x2, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef402b9eb0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String z(Object[] arg0) {
            byte v11;
            byte v18;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            double v54;
            long v59;
            long v61;
            long v64;
            long v70;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v93;
            long v98;
            long v99;
            long v103;
            double v105;
            long v107;
            long v111;
            long v115;
            long v117;
            long v120;
            long v130;
            long v135;
            long v141;
            long v144;
            long v150;
            long v152;
            long v153;
            long v156;
            long v158;
            long v163;
            long v164;
            long v168;
            long v169;
            long v174;
            long v176;
            long v183;
            long v188;
            long v197;
            long v199;
            long v205;
            long v207;
            long v209;
            long v216;
            long v218;
            long v225;
            long v231;
            long v234;
            long v236;
            long v242;
            long v244;
            long v246;
            long v253;
            long v261;
            long v270;
            long v272;
            long v278;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;

        v289 = 1;
        if (arg0 == 0) {
            // goto LABEL_158;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_159;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_58;
        }
        if (arg0[1] == 0) {
            // goto LABEL_158;
        }
        v288 = arg0[1].intValue();
        v289 = 0;
        if ((((int)v289) >= arg0.length) || (((int)v289) < 0)) {
            // goto LABEL_3;
        }
        v288 = arg0[v289];
        v18 = v288 instanceof Long;
        if (v18 == 0) {
            // label LABEL_58:
            // goto LABEL_159;
        }
        if (v288 == 0) {
            // goto LABEL_158;
        }
        v288 = v288.longValue();
        v24 = SW.c ^ v288;
        if (((int)(NativeSupport.raw(63816, v286))) == 0) {
            v59 = Object.lookup();
            return null;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v70 = MethodType.methodType();
            v290 = v59.findStatic();
            return null;
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v59;
            v84[1] = "G";
            v84[2] = v82;
            v286 = InternalUtil.invokeMethodHandle();
            v286 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v286);
            v286 = sub_46EF4360ED20(a1, 63816, v90);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v287 = v288;
        if (v36 != 0) {
            v288 = 1;
            if (v288 == 1) {
                if (self == 0) {
                    v152 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_225;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                }
                if (SW.class == 0) {
                    // goto LABEL_143;
                }
                if (self.R == 0) {
                    // goto LABEL_143;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (((int)(NativeSupport.raw(63821, v286))) != 0) {
                    // goto LABEL_39;
                }
                if (Object.class == 0) {
                    // goto LABEL_143;
                }
                if (lookup == 0) {
                    // goto LABEL_143;
                }
                v207 = Object.lookup();
                // goto LABEL_143;
                v40 = env;
                if (Class.class == 0) {
                    // goto LABEL_255;
                }
                v209 = NativeSupport.raw(a1, 3, Class.class, 0);
                v40 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
                v40 = env;
                if (String.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v209, 1, String.class);
                v40 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v209, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_143;
                }
                v216 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                // goto LABEL_143;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_143;
                }
                v218 = env;
                if (self.findStatic == 0) {
                    v153 = NativeSupport.raw(a1);
                    // label LABEL_144:
                    v156 = env;
                    if (NumberFormatException.class != 0) {
                        if ((NativeSupport.raw(a1, v153, NumberFormatException.class)) != 0) {
                            if (((int)(NativeSupport.raw(63825, v286))) == 0) {
                                v174 = Object.lookup();
                                return null;
                                v176 = new Class[3];
                                v176[0] = MethodHandles.Lookup.class;
                                v176[1] = String.class;
                                v176[2] = MethodType.class;
                                v183 = MethodType.methodType();
                                return null;
                                v174.findStatic();
                                return null;
                                v188 = new Class[3];
                                v188[0] = Object.class;
                                v188[1] = Long.TYPE;
                                v188[2] = Long.TYPE;
                                v197 = MethodType.methodType();
                                v199 = new Object[3];
                                v199[0] = v174;
                                v199[1] = "G";
                                v199[2] = v197;
                                v286 = InternalUtil.invokeMethodHandle();
                                v286 = InternalUtil.spreadOf();
                                v205 = NewGlobalRef(v286);
                                v286 = sub_46EF4360ED20(a1, 63825, v205);
                            }
                            v158 = new Object[3];
                            v158[0] = v153;
                            v163 = Long.valueOf();
                            v158[1] = v163;
                            v164 = Long.valueOf();
                            v158[2] = v164;
                            v168 = InternalUtil.invokeSpread();
                            if (v168 != 0) {
                                v169 = env;
                                // label LABEL_167:
                                NativeSupport.raw(a1);
                                return null;
                            }
                            // goto LABEL_158;
                            return null;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v169 = env;
                    // goto LABEL_167;
                }
                NativeSupport.raw(a1, "c");
                v207.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (Float.class == 0) {
                    // goto LABEL_143;
                }
                v152 = env;
                v290 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                v40 = env;
                if (Class.class == 0) {
                    // goto LABEL_255;
                }
                v225 = NativeSupport.raw(a1, 3, Class.class, 0);
                v40 = env;
                if (Object.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v225, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                v152 = env;
                v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v225[1] = v231;
                v225[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_143;
                }
                v234 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                v40 = env;
                if (Object.class == 0) {
                    // goto LABEL_255;
                }
                v236 = NativeSupport.raw(a1, 3, Object.class, 0, v225, v216);
                v236[0] = v207;
                v236[1] = "\u00ba";
                v236[2] = v234;
                if (InternalUtil.class == 0) {
                    // goto LABEL_143;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_143;
                }
                v286 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_143;
                }
                v286 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                v242 = NewGlobalRef(v286);
                v286 = sub_46EF4360ED20(a1, 63821, v242);
                // label LABEL_39:
                v40 = env;
                v41 = NativeSupport.raw(a1, 3, Object.class, 0);
                v41[0] = v168;
                v47 = Long.valueOf();
                v41[1] = v47;
                v48 = Long.valueOf();
                v41[2] = v48;
                v52 = InternalUtil.invokeSpread();
                v54 = v52.floatValue();
                v287 = (int)v54;
                v288 = 1132396544;
                v287 = v287 * 255.0;
                v287 = NativeSupport.raw(a1);
                v40 = env;
                v287 = NativeSupport.raw(a1, Integer.class, Integer.toString, v287);
                return null;
                // goto LABEL_143;
                // goto LABEL_255;
                // label LABEL_143:
                v153 = NativeSupport.exceptionOccurred();
                // goto LABEL_144;
                // label LABEL_255:
                v153 = NativeSupport.raw(a1);
                // goto LABEL_144;
                // label LABEL_225:
                v153 = NativeSupport.raw(a1);
                // goto LABEL_144;
            }
            if (self == 0) {
            }
            if (((int)(NativeSupport.raw(63828, v286))) == 0) {
                v244 = Object.lookup();
                return null;
                v246 = new Class[3];
                v246[0] = MethodHandles.Lookup.class;
                v246[1] = String.class;
                v246[2] = MethodType.class;
                v253 = MethodType.methodType();
                return null;
                v244.findStatic();
                v261 = new Class[3];
                v261[0] = Object.class;
                v261[1] = Long.TYPE;
                v261[2] = Long.TYPE;
                v270 = MethodType.methodType();
                v272 = new Object[3];
                v272[0] = v244;
                v272[1] = "\u00ba";
                v272[2] = v270;
                v286 = InternalUtil.invokeMethodHandle();
                v286 = InternalUtil.spreadOf();
                v278 = NewGlobalRef(v286);
                v286 = sub_46EF4360ED20(a1, 63828, v278);
            }
            v93 = new Object[3];
            v93[0] = v287.R;
            v98 = Long.valueOf();
            v93[1] = v98;
            v99 = Long.valueOf();
            v93[2] = v99;
            v103 = InternalUtil.invokeSpread();
            v105 = v103.floatValue();
            v287 = (int)v105;
            v288 = 1120403456;
            v287 = v287 * 100.0;
            v287 = NativeSupport.raw(a1);
        }
        if (((int)(NativeSupport.raw(63830, v286))) == 0) {
            v117 = Object.lookup();
            return null;
            v120 = new Class[5];
            v120[0] = MethodHandles.Lookup.class;
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v120[3] = String.class;
            v120[4] = Object[].class;
            v130 = MethodType.methodType();
            return null;
            v117.findStatic();
            return null;
            v135 = new Class[1];
            v135[0] = Integer.TYPE;
            v141 = MethodType.methodType();
            v144 = new Object[4];
            v144[0] = v117;
            v144[1] = "makeConcatWithConstants";
            v144[2] = v141;
            v144[3] = "\u0001%";
            v286 = InternalUtil.invokeMethodHandle();
            v286 = InternalUtil.spreadOf();
            v150 = NewGlobalRef(v286);
            v286 = sub_46EF4360ED20(a1, 63830, v150);
        }
        v107 = new Object[1];
        v111 = Integer.valueOf();
        v107[0] = v111;
        v115 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef402bd1d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean R(Object[] arg0) {
            byte v8;
            long v11;
            byte v17;
            long v23;
            long v28;
            long v29;
            long v30;
            long v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v52;
            long v57;
            long v58;
            long v62;
            double v64;
            long v66;
            long v68;
            long v70;
            long v72;
            long v73;
            long v79;
            long v81;
            long v87;
            long v88;
            long v93;
            long v95;
            long v98;
            long v100;
            long v106;
            long v109;
            long v112;
            long v117;
            long v121;
            long v127;
            long v130;
            long v132;
            long v138;
            long v141;
            long v144;
            long v149;
            long v155;
            long v158;
            long v167;
            long v169;
            long v173;
            long v177;
            long v180;
            long v185;
            long v191;
            long v194;
            long v203;
            long v205;
            long v211;
            long v214;
            long v215;
            long v221;
            long v225;
            long v231;
            long v233;
            long v239;
            long v242;
            long v244;
            long v250;
            long v252;
            long v253;
            long v259;
            long v260;
            long v264;
            float v266;
            long v267;
            long v268;
            byte v270;
            long v271;
            long v273;
            long v279;
            long v280;
            long v284;
            long v286;
            long v289;
            long v292;
            long v295;
            long v298;
            long v302;
            long v309;
            long v315;
            long v318;
            long v320;
            long v326;
            long v329;
            long v335;
            long v336;
            long v340;
            float v342;
            long v343;
            long v345;
            long v349;
            double v352;
            float v353;
            long v356;
            long v357;
            long v363;
            long v367;
            long v373;
            long v375;
            long v376;
            long v381;
            long v384;
            long v386;
            long v392;
            long v394;
            long v395;
            long v401;
            long v402;
            long v404;
            long v406;
            long v408;
            long v410;
            long v413;
            long v415;
            long v416;
            long v423;
            long v425;
            long v430;
            long v431;
            long v436;
            long v438;
            long v441;
            long v443;
            long v449;
            byte v452;
            long v453;
            long v457;
            long v459;
            long v460;
            long v467;
            long v469;
            long v475;
            long v476;
            long v481;
            long v483;
            long v486;
            long v488;
            long v494;
            long v495;
            long v497;
            long v501;
            long v507;
            long v517;
            long v523;
            long v526;
            long v528;
            long v534;
            long v537;
            long v543;
            long v544;
            long v548;
            double v550;
            long v553;
            long v554;
            long v560;
            long v564;
            long v570;
            long v572;
            long v578;
            long v581;
            long v583;
            long v589;
            long v591;
            long v597;
            long v598;
            long v602;
            long v607;
            long v609;
            long v612;
            long v615;
            long v624;
            long v630;
            long v633;
            long v635;
            long v641;
            long v644;
            long v650;
            long v651;
            long v655;
            long v657;
            long v658;
            long v659;
            byte v661;
            long v662;
            long v664;
            long v669;
            long v670;
            long v674;
            long v676;
            long v677;
            long v682;
            long v684;
            long v690;
            long v691;
            long v695;
            long v697;
            long v700;
            long v702;
            long v709;
            long v713;
            long v722;
            long v724;
            long v730;
            long v734;
            long v738;
            long v740;
            long v747;
            long v752;
            long v761;
            long v763;
            long v769;
            long v771;
            long v781;
            long v783;
            long v790;
            long v794;
            long v803;
            long v805;
            long v815;
            long v816;
            long v820;
            long v825;
            long v832;
            long v834;
            long v849;
            long v850;
            long v851;
            long v852;
            long v853;
            long v854;

        if (arg0 == 0) {
            // goto LABEL_742;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_743;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_87;
        }
        if (arg0[0] == 0) {
            // label LABEL_742:
            // label LABEL_743:
            return false;
        }
        v11 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v17 = arg0[1] instanceof od;
        if (v17 == 0) {
            // label LABEL_87:
            // goto LABEL_743;
        }
        if (((int)(NativeSupport.raw(63835, v849))) == 0) {
            v851 = Object.lookup();
            return false;
            v109 = new Class[3];
            v112 = env;
            NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v117 = MethodType.methodType();
            v851 = v851.findStatic();
            return false;
            v121 = new Class[2];
            v127 = GetStaticObjectField(Long.class);
            v121[0] = v127;
            v121[1] = Long.TYPE;
            v130 = MethodType.methodType();
            v132 = new Object[3];
            v132[0] = v851;
            v132[1] = "G";
            v132[2] = v130;
            v849 = InternalUtil.invokeMethodHandle();
            v849 = InternalUtil.spreadOf();
            v138 = NewGlobalRef(v849);
            v849 = sub_46EF4360ED20(a1, 63835, v138);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = v11 ^ SW.c;
        v30 = Long.valueOf();
        v23[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63836, v849))) == 0) {
            v851 = Object.lookup();
            return false;
            v141 = new Class[3];
            v144 = env;
            NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v149 = MethodType.methodType();
            return false;
            v852 = v851.findStatic();
            v155 = new Class[3];
            v158 = env;
            NativeSupport.raw(a1, v155, 0, Object.class);
            v155[1] = Long.TYPE;
            v155[2] = Long.TYPE;
            v167 = MethodType.methodType();
            v169 = new Object[3];
            v169[0] = v851;
            v169[1] = "\u00ba";
            v169[2] = v167;
            v849 = InternalUtil.invokeMethodHandle();
            v849 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v849);
            v849 = sub_46EF4360ED20(a1, 63836, v173);
        }
        v36 = new Object[3];
        v36[0] = arg0[1];
        v41 = Long.valueOf();
        v36[1] = v41;
        v42 = Long.valueOf();
        v36[2] = v42;
        v46 = InternalUtil.invokeSpread();
        v46.floatValue();
        if (((int)(NativeSupport.raw(63839, v849))) == 0) {
            v851 = Object.lookup();
            return false;
            v177 = new Class[3];
            v180 = env;
            NativeSupport.raw(a1, v177, 0, MethodHandles.Lookup.class);
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v185 = MethodType.methodType();
            return false;
            v852 = v851.findStatic();
            v191 = new Class[3];
            v194 = env;
            NativeSupport.raw(a1, v191, 0, Object.class);
            v191[1] = Long.TYPE;
            v191[2] = Long.TYPE;
            v203 = MethodType.methodType();
            v205 = new Object[3];
            v205[0] = v851;
            v205[1] = "\u00ba";
            v205[2] = v203;
            v849 = InternalUtil.invokeMethodHandle();
            v849 = InternalUtil.spreadOf();
            v211 = NewGlobalRef(v849);
            v849 = sub_46EF4360ED20(a1, 63839, v211);
        }
        v52 = new Object[3];
        v52[0] = self.f;
        v57 = Long.valueOf();
        v52[1] = v57;
        v58 = Long.valueOf();
        v52[2] = v58;
        v62 = InternalUtil.invokeSpread();
        v62.floatValue();
        NativeSupport.raw(a1);
        v64 = sub_46EF4360F650(a1);
        if (NativeSupport.hasException()) {
            v66 = NativeSupport.exceptionOccurred();
            v68 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_746;
            }
            if ((NativeSupport.raw(a1, v66, NumberFormatException.class)) == 0) {
                // goto LABEL_747;
            }
            if (((int)(NativeSupport.raw(63841, v849))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_352;
                }
                if (lookup == 0) {
                    // goto LABEL_352;
                }
                v70 = Object.lookup();
                // goto LABEL_352;
                v72 = env;
                if (Class.class == 0) {
                    // goto LABEL_289;
                }
                v73 = NativeSupport.raw(a1, 3, Class.class, 0);
                v72 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_289;
                }
                NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
                v72 = env;
                if (String.class == 0) {
                    // goto LABEL_289;
                }
                NativeSupport.raw(a1, v73, 1, String.class);
                v72 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_289;
                }
                NativeSupport.raw(a1, v73, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_352;
                }
                v79 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_352;
                }
                // goto LABEL_352;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_352;
                }
                v81 = env;
                if (self.findStatic == 0) {
                    v268 = NativeSupport.raw(a1);
                    // label LABEL_353:
                    v68 = env;
                    if (NumberFormatException.class == 0) {
                        // goto LABEL_746;
                    }
                    v270 = NativeSupport.raw(a1, v268, NumberFormatException.class);
                    // goto LABEL_355;
                }
                v825 = NativeSupport.raw(a1, "c");
                v851 = v70.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_352:
                    v268 = NativeSupport.exceptionOccurred();
                    // goto LABEL_353;
                }
                if (NumberFormatException.class == 0) {
                    // goto LABEL_426;
                }
                v87 = env;
                if (Class.class == 0) {
                    // goto LABEL_222;
                }
                v88 = NativeSupport.raw(a1, 3, Class.class, 0, v825, v79);
                v87 = env;
                if (Object.class == 0) {
                    // goto LABEL_222;
                }
                NativeSupport.raw(a1, v88, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_86;
                }
                v93 = env;
                if (Long.TYPE == 0) {
                    v106 = NativeSupport.raw(a1);
                    // goto LABEL_223;
                }
                v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v88[1] = v95;
                v88[2] = Long.TYPE;
                // label LABEL_86:
                // label LABEL_223:
                v270 = v106 instanceof NumberFormatException;
                // label LABEL_355:
                if (v270 == 0) {
                    // goto LABEL_747;
                }
                // label LABEL_356:
                if (((int)(NativeSupport.raw(63848, v849))) != 0) {
                    // goto LABEL_584;
                }
                if (Object.class == 0) {
                    // goto LABEL_655;
                }
                if (lookup == 0) {
                    // goto LABEL_655;
                }
                v413 = Object.lookup();
                // goto LABEL_655;
                v415 = env;
                if (Class.class == 0) {
                    // goto LABEL_595;
                }
                v416 = NativeSupport.raw(a1, 3, Class.class, 0);
                v415 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v416, 0, MethodHandles.Lookup.class);
                v415 = env;
                if (String.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v416, 1, String.class);
                v415 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_595;
                }
                NativeSupport.raw(a1, v416, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_655;
                }
                v423 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_655;
                }
                // goto LABEL_655;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_655;
                }
                v425 = env;
                if (self.findStatic == 0) {
                    v659 = NativeSupport.raw(a1);
                    // goto LABEL_697;
                }
                v832 = NativeSupport.raw(a1, "c");
                v850 = v413.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_655;
                }
                v430 = env;
                v431 = NativeSupport.raw(a1, 3, Class.class, 0, v832, v423);
                v430 = env;
                NativeSupport.raw(a1, v431, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_384;
                }
                v436 = env;
                if (Long.TYPE == 0) {
                    v449 = NativeSupport.raw(a1);
                    // goto LABEL_581;
                }
                v438 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v431[1] = v438;
                v431[2] = Long.TYPE;
                // label LABEL_384:
                // label LABEL_581:
                v349 = env;
                // goto LABEL_582;
                v430 = env;
                v443 = NativeSupport.raw(a1, 3, Object.class, 0, v431);
                v443[0] = v413;
                v443[1] = "G";
                v443[2] = v441;
                if (InternalUtil.class == 0) {
                    // goto LABEL_384;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_384;
                }
                v849 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_384;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_384;
                }
                v849 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_384;
                }
                v662 = NewGlobalRef(v849);
                v849 = sub_46EF4360ED20(a1, 63848, v662);
                // label LABEL_584:
                v415 = env;
                v664 = NativeSupport.raw(a1, 3, Object.class, 0);
                v664[0] = v106;
                v669 = Long.valueOf();
                v664[1] = v669;
                v670 = Long.valueOf();
                v664[2] = v670;
                v674 = InternalUtil.invokeSpread();
                v676 = env;
                if (NativeSupport.hasException()) {
                    v659 = NativeSupport.raw(a1);
                    // goto LABEL_697;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v674 != 0) {
                        Throw(v674);
                    } else {
                        v734 = env;
                        if (NullPointerException.class == 0) {
                            v659 = NativeSupport.raw(a1);
                            // label LABEL_697:
                            v68 = env;
                            v661 = NativeSupport.raw(a1, v659, NumberFormatException.class);
                            // label LABEL_699:
                            if (v661 != 0) {
                                // goto LABEL_700;
                            }
                            // goto LABEL_747;
                            // label LABEL_746:
                            NativeSupport.raw(a1);
                            // goto LABEL_747;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_655:
                v659 = NativeSupport.exceptionOccurred();
                // goto LABEL_697;
                // label LABEL_595:
                v659 = NativeSupport.raw(a1);
                // goto LABEL_697;
                v449 = NativeSupport.raw(a1);
                // goto LABEL_581;
                // label LABEL_426:
                v495 = NativeSupport.exceptionOccurred();
                // label LABEL_741:
                v820 = env;
                // label LABEL_748:
                NativeSupport.raw(a1, v495);
                return false;
                v87 = env;
                if (Object.class == 0) {
                    // label LABEL_222:
                    v106 = NativeSupport.raw(a1);
                    // goto LABEL_223;
                }
                v100 = NativeSupport.raw(a1, 3, Object.class, 0, v88);
                v100[0] = v70;
                v100[1] = "G";
                v100[2] = v98;
                if (InternalUtil.class == 0) {
                    // goto LABEL_86;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_86;
                }
                v849 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_86;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_86;
                }
                v849 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_86;
                }
                v271 = NewGlobalRef(v849);
                v849 = sub_46EF4360ED20(a1, 63841, v271);
            }
            v72 = env;
            v273 = NativeSupport.raw(a1, 3, Object.class, 0);
            v273[0] = v659;
            v279 = Long.valueOf();
            v273[1] = v279;
            v280 = Long.valueOf();
            v273[2] = v280;
            v284 = InternalUtil.invokeSpread();
            v286 = env;
            if (NativeSupport.hasException()) {
                v268 = NativeSupport.raw(a1);
                // goto LABEL_353;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v284 != 0) {
                    Throw(v284);
                } else {
                    v410 = env;
                    if (NullPointerException.class == 0) {
                        v268 = NativeSupport.raw(a1);
                        // goto LABEL_353;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // goto LABEL_352;
            // label LABEL_289:
            v268 = NativeSupport.raw(a1);
            // goto LABEL_353;
        }
        if (v34 == 0) {
            // goto LABEL_305;
        }
        if (v64 >= 0.002) {
            return false;
        }
        if (((int)(NativeSupport.raw(63843, v849))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_219;
            }
            if (lookup == 0) {
                // goto LABEL_219;
            }
            v851 = Object.lookup();
            // goto LABEL_219;
            v214 = env;
            if (Class.class == 0) {
                // goto LABEL_237;
            }
            v215 = NativeSupport.raw(a1, 3, Class.class, 0);
            v214 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, v215, 0, MethodHandles.Lookup.class);
            v214 = env;
            if (String.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, v215, 1, String.class);
            v214 = env;
            if (MethodType.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, v215, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_219;
            }
            v221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            if (SW.class == 0) {
                // goto LABEL_219;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_219;
            }
            v225 = env;
            if (self.findStatic == 0) {
                v267 = NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            NativeSupport.raw(a1, "c");
            v851 = v851.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            if (Float.class == 0) {
                // goto LABEL_219;
            }
            v231 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_293;
            }
            v853 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v214 = env;
            if (Class.class == 0) {
                // goto LABEL_237;
            }
            v233 = NativeSupport.raw(a1, 3, Class.class, 0);
            v214 = env;
            if (Object.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, v233, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_219:
                v267 = NativeSupport.exceptionOccurred();
                // goto LABEL_294;
            }
            v231 = env;
            if (Long.TYPE == 0) {
                // label LABEL_293:
                v267 = NativeSupport.raw(a1);
                // label LABEL_294:
                v345 = env;
                if ((NativeSupport.raw(a1, v267, NumberFormatException.class)) == 0) {
                    if ((v267 instanceof NumberFormatException) != 0) {
                        // label LABEL_700:
                        if (((int)(NativeSupport.raw(63853, v849))) == 0) {
                            v781 = Object.lookup();
                            return false;
                            v783 = new Class[3];
                            v783[0] = MethodHandles.Lookup.class;
                            v783[1] = String.class;
                            v783[2] = MethodType.class;
                            v790 = MethodType.methodType();
                            return false;
                            v850 = v781.findStatic();
                            return false;
                            v794 = new Class[3];
                            v794[0] = Object.class;
                            v794[1] = Long.TYPE;
                            v794[2] = Long.TYPE;
                            v803 = MethodType.methodType();
                            v805 = new Object[3];
                            v805[0] = v781;
                            v805[1] = "G";
                            v805[2] = v803;
                            v849 = InternalUtil.invokeMethodHandle();
                            v849 = InternalUtil.spreadOf();
                            v730 = NewGlobalRef(v849);
                            // label LABEL_729:
                            v849 = sub_46EF4360ED20(a1, 63853, v730);
                        }
                        // label LABEL_730:
                        v771 = new Object[3];
                        v771[0] = v267;
                        // label LABEL_734:
                        v815 = Long.valueOf();
                        v771[1] = v815;
                        v816 = Long.valueOf();
                        v771[2] = v816;
                        v495 = InternalUtil.invokeSpread();
                        if (v495 != 0) {
                            // goto LABEL_741;
                        }
                        // goto LABEL_742;
                        return false;
                    }
                    // label LABEL_747:
                    v820 = env;
                    // goto LABEL_748;
                }
                // goto LABEL_356;
                // label LABEL_425:
                NativeSupport.raw(a1);
                // goto LABEL_747;
            }
            v239 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v233[1] = v239;
            v233[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_219;
            }
            v242 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            v214 = env;
            if (Object.class == 0) {
                // label LABEL_237:
                v267 = NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            v244 = NativeSupport.raw(a1, 3, Object.class, 0, v233, v221);
            v244[0] = v851;
            v244[1] = "\u00ba";
            v244[2] = v242;
            if (InternalUtil.class == 0) {
                // goto LABEL_219;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_219;
            }
            v849 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_219;
            }
            v849 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            v250 = NewGlobalRef(v849);
            v849 = sub_46EF4360ED20(a1, 63843, v250);
        }
        v252 = env;
        if (Object.class == 0) {
            // goto LABEL_288;
        }
        v253 = NativeSupport.raw(a1, 3, Object.class, 0);
        v253[0] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_219;
        }
        if (Long.class == 0) {
            // goto LABEL_219;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_219;
        }
        v259 = Long.valueOf();
        v253[1] = v259;
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        v260 = Long.valueOf();
        v253[2] = v260;
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_219;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_219;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_219;
        }
        v264 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        if (Float.class == 0) {
            // goto LABEL_219;
        }
        if (self.floatValue == 0) {
            // goto LABEL_219;
        }
        v266 = v264.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        // label LABEL_241:
        v289 = env;
        if (self.A == 0) {
            // goto LABEL_299;
        }
        v851 = NativeSupport.raw(a1, self, self.A);
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (((int)(NativeSupport.raw(63845, v849))) != 0) {
            // goto LABEL_274;
        }
        if (Object.class == 0) {
            // goto LABEL_287;
        }
        if (lookup == 0) {
            // goto LABEL_287;
        }
        v850 = Object.lookup();
        // goto LABEL_287;
        v252 = env;
        if (Class.class == 0) {
            // goto LABEL_288;
        }
        v292 = NativeSupport.raw(a1, 3, Class.class, 0);
        v252 = env;
        // label LABEL_288:
        v343 = NativeSupport.raw(a1);
        // goto LABEL_300;
        NativeSupport.raw(a1, v292, 2, v295);
        if (methodType == 0) {
            // goto LABEL_287;
        }
        v298 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (SW.class == 0) {
            // goto LABEL_287;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_287;
        }
        v302 = env;
        if (self.findStatic == 0) {
            v343 = NativeSupport.raw(a1);
            // goto LABEL_300;
        }
        NativeSupport.raw(a1, "c");
        v850 = v850.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (Float.class == 0) {
            // goto LABEL_287;
        }
        v289 = env;
        if (Float.TYPE == 0) {
            // label LABEL_299:
            v343 = NativeSupport.raw(a1);
            // label LABEL_300:
            v345 = env;
            if ((NativeSupport.raw(a1, v343, NumberFormatException.class)) == 0) {
                v349 = env;
                // label LABEL_582:
                v661 = NativeSupport.raw(a1, v343, NumberFormatException.class);
                // goto LABEL_699;
            }
            // goto LABEL_356;
            // goto LABEL_425;
        }
        v854 = NativeSupport.raw(a1, Float.class, Float.TYPE);
        v252 = env;
        if (Class.class == 0) {
            // goto LABEL_288;
        }
        v309 = NativeSupport.raw(a1, 3, Class.class, 0);
        v252 = env;
        if (Object.class == 0) {
            // goto LABEL_288;
        }
        NativeSupport.raw(a1, v309, 0, Object.class);
        v289 = env;
        v315 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v309[1] = v315;
        v309[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_287;
        }
        v318 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        v252 = env;
        v320 = NativeSupport.raw(a1, 3, Object.class, 0, v309, v298);
        v320[0] = v850;
        v320[1] = "\u00ba";
        v320[2] = v318;
        if (InternalUtil.class == 0) {
            // goto LABEL_287;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_287;
        }
        v849 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_287;
        }
        v849 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        v326 = NewGlobalRef(v849);
        v849 = sub_46EF4360ED20(a1, 63845, v326);
        // label LABEL_274:
        v252 = env;
        v329 = NativeSupport.raw(a1, 3, Object.class, 0);
        v329[0] = v851;
        if (Long.class == 0) {
            // goto LABEL_287;
        }
        if (Long.class == 0) {
            // goto LABEL_287;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_287;
        }
        v335 = Long.valueOf();
        v329[1] = v335;
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        v336 = Long.valueOf();
        v329[2] = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_287;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_287;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_287;
        }
        v340 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (Float.class == 0) {
            // goto LABEL_287;
        }
        if (self.floatValue == 0) {
            // goto LABEL_287;
        }
        v342 = v340.floatValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (v29 <= 0) {
            // goto LABEL_479;
        }
        v352 = double(a1);
        if (NativeSupport.hasException()) {
            // goto LABEL_655;
        }
        // label LABEL_305:
        v353 = 0.002;
        if (v352 >= 0.002) {
            return false;
        }
        if (((int)(NativeSupport.raw(63856, v849))) != 0) {
            // label LABEL_336:
            v394 = env;
            if (Object.class == 0) {
                v453 = NativeSupport.raw(a1);
                // goto LABEL_394;
            }
            v395 = NativeSupport.raw(a1, 3, Object.class, 0);
            v395[0] = arg0[1];
            if (Long.class == 0) {
                // goto LABEL_393;
            }
            if (Long.class == 0) {
                // goto LABEL_393;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_393;
            }
            v401 = Long.valueOf();
            v395[1] = v401;
            if (NativeSupport.hasException()) {
                // goto LABEL_349;
            }
            v402 = Long.valueOf();
            v395[2] = v402;
            if (NativeSupport.hasException()) {
                // goto LABEL_349;
            }
            // label LABEL_393:
            v453 = NativeSupport.exceptionOccurred();
            // label LABEL_394:
            v345 = env;
            if (NumberFormatException.class == 0) {
                // goto LABEL_425;
            }
            if ((NativeSupport.raw(a1, v453, NumberFormatException.class)) == 0) {
                v677 = env;
                // label LABEL_600:
                v452 = NativeSupport.raw(a1, v453, NumberFormatException.class);
                // goto LABEL_662;
            }
            // goto LABEL_396;
            v406 = v404.method();
            v406.floatValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_349;
            }
            if ((v29 <= 0) || (v34 == 0)) {
                return false;
            }
            if (self == 0) {
                v497 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_659;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_658;
                }
            }
            if (SW.class == 0) {
                // goto LABEL_658;
            }
            v497 = env;
            if (self.E == 0) {
                // goto LABEL_659;
            }
            v851 = NativeSupport.raw(a1, self, self.E);
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            if (((int)(NativeSupport.raw(63858, v849))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_658;
                }
                if (lookup == 0) {
                    // goto LABEL_658;
                }
                v850 = Object.lookup();
                // goto LABEL_658;
                v459 = env;
                if (Class.class == 0) {
                    // goto LABEL_613;
                }
                v501 = NativeSupport.raw(a1, 3, Class.class, 0);
                v459 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_613;
                }
                NativeSupport.raw(a1, v501, 0, MethodHandles.Lookup.class);
                v459 = env;
                if (String.class == 0) {
                    // goto LABEL_613;
                }
                NativeSupport.raw(a1, v501, 1, String.class);
                v459 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_613;
                }
                NativeSupport.raw(a1, v501, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_658;
                }
                v507 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_658;
                }
                if (SW.class == 0) {
                    // goto LABEL_658;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_658;
                }
                v469 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_574;
                }
                NativeSupport.raw(a1, "c");
                v850 = v850.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_658;
                }
                if (Float.class == 0) {
                    // goto LABEL_658;
                }
                v497 = env;
                if (Float.TYPE == 0) {
                    // goto LABEL_659;
                }
                v854 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                v459 = env;
                if (Class.class == 0) {
                    // goto LABEL_613;
                }
                v517 = NativeSupport.raw(a1, 3, Class.class, 0);
                v459 = env;
                if (Object.class == 0) {
                    // goto LABEL_613;
                }
                NativeSupport.raw(a1, v517, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_658;
                }
                v497 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_659;
                }
                v523 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v517[1] = v523;
                v517[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_658;
                }
                v526 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_658;
                }
                v459 = env;
                if (Object.class == 0) {
                    // goto LABEL_613;
                }
                v528 = NativeSupport.raw(a1, 3, Object.class, 0, v517, v507);
                v528[0] = v850;
                v528[1] = "\u00ba";
                v528[2] = v526;
                if (InternalUtil.class == 0) {
                    // goto LABEL_658;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_658;
                }
                v849 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_658;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_658;
                }
                v849 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_658;
                }
                v534 = NewGlobalRef(v849);
                v849 = sub_46EF4360ED20(a1, 63858, v534);
            }
            v459 = env;
            if (Object.class == 0) {
                // goto LABEL_613;
            }
            v537 = NativeSupport.raw(a1, 3, Object.class, 0);
            v537[0] = v851;
            if (Long.class == 0) {
                // goto LABEL_658;
            }
            if (Long.class == 0) {
                // goto LABEL_658;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_658;
            }
            v543 = Long.valueOf();
            v537[1] = v543;
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            v544 = Long.valueOf();
            v537[2] = v544;
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_658;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_658;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_658;
            }
            v548 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            if (Float.class == 0) {
                // goto LABEL_658;
            }
            if (self.floatValue == 0) {
                // goto LABEL_658;
            }
            v548.floatValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            v550 = double(a1);
            if (NativeSupport.hasException()) {
                // goto LABEL_658;
            }
            // label LABEL_479:
            if (v353 <= v550) {
                return false;
            }
            if (((int)(NativeSupport.raw(63863, v849))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_573;
                }
                if (lookup == 0) {
                    // goto LABEL_573;
                }
                v851 = Object.lookup();
                // goto LABEL_573;
                v553 = env;
                if (Class.class == 0) {
                    // goto LABEL_576;
                }
                v554 = NativeSupport.raw(a1, 3, Class.class, 0);
                v553 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_576;
                }
                NativeSupport.raw(a1, v554, 0, MethodHandles.Lookup.class);
                v553 = env;
                if (String.class == 0) {
                    // goto LABEL_576;
                }
                NativeSupport.raw(a1, v554, 1, String.class);
                v553 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_576;
                }
                NativeSupport.raw(a1, v554, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_573;
                }
                v560 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_573;
                }
                if (SW.class == 0) {
                    // goto LABEL_573;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_573;
                }
                v564 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_614;
                }
                NativeSupport.raw(a1, "c");
                v851 = v851.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_573;
                }
                if (Float.class == 0) {
                    // goto LABEL_573;
                }
                v570 = env;
                if (Float.TYPE == 0) {
                    // goto LABEL_575;
                }
                v853 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                v553 = env;
                if (Class.class == 0) {
                    // goto LABEL_576;
                }
                v572 = NativeSupport.raw(a1, 3, Class.class, 0);
                v553 = env;
                if (Object.class == 0) {
                    // goto LABEL_576;
                }
                NativeSupport.raw(a1, v572, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_573;
                }
                v570 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_575;
                }
                v578 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v572[1] = v578;
                v572[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_573;
                }
                v581 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_573;
                }
                v553 = env;
                if (Object.class == 0) {
                    // goto LABEL_576;
                }
                v583 = NativeSupport.raw(a1, 3, Object.class, 0, v572, v560);
                v583[0] = v851;
                v583[1] = "\u00ba";
                v583[2] = v581;
                if (InternalUtil.class == 0) {
                    // goto LABEL_573;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_573;
                }
                v849 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_573;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_573;
                }
                v849 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_573;
                }
                v589 = NewGlobalRef(v849);
                v849 = sub_46EF4360ED20(a1, 63863, v589);
            }
            v553 = env;
            if (Object.class == 0) {
                // goto LABEL_576;
            }
            v591 = NativeSupport.raw(a1, 3, Object.class, 0);
            v591[0] = arg0[1];
            if (Long.class == 0) {
                // goto LABEL_573;
            }
            if (Long.class == 0) {
                // goto LABEL_573;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_573;
            }
            v597 = Long.valueOf();
            v591[1] = v597;
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            v598 = Long.valueOf();
            v591[2] = v598;
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_573;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_573;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_573;
            }
            v602 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            if (Float.class == 0) {
                // goto LABEL_573;
            }
            if (self.floatValue == 0) {
                // goto LABEL_573;
            }
            v602.floatValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            if (self == 0) {
                v570 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_575;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_573;
                }
            }
            if (SW.class == 0) {
                // goto LABEL_573;
            }
            v570 = env;
            if (self.R == 0) {
                // label LABEL_575:
                v657 = NativeSupport.raw(a1);
                // goto LABEL_615;
            }
            v851 = NativeSupport.raw(a1, self, self.R);
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            if (((int)(NativeSupport.raw(63865, v849))) != 0) {
                // goto LABEL_559;
            }
            // label LABEL_573:
            v657 = NativeSupport.exceptionOccurred();
            // goto LABEL_615;
            v553 = env;
            if (Class.class == 0) {
                // goto LABEL_576;
            }
            v609 = NativeSupport.raw(a1, 3, Class.class, 0);
            v553 = env;
            // label LABEL_576:
            v657 = NativeSupport.raw(a1);
            // goto LABEL_615;
            NativeSupport.raw(a1, v609, 2, v612);
            if (methodType == 0) {
                // goto LABEL_573;
            }
            v615 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            // goto LABEL_573;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_573;
            }
            v564 = env;
            NativeSupport.raw(a1, "c");
            v850 = v607.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            if (Float.class == 0) {
                // goto LABEL_573;
            }
            v570 = env;
            NativeSupport.raw(a1, Float.class, Float.TYPE);
            v553 = env;
            if (Class.class == 0) {
                // goto LABEL_576;
            }
            v624 = NativeSupport.raw(a1, 3, Class.class, 0);
            v553 = env;
            if (Object.class == 0) {
                // goto LABEL_576;
            }
            NativeSupport.raw(a1, v624, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_573;
            }
            v570 = env;
            v630 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v624[1] = v630;
            v624[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_573;
            }
            v633 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            v553 = env;
            v635 = NativeSupport.raw(a1, 3, Object.class, 0, v624, v615);
            v635[0] = v607;
            v635[1] = "\u00ba";
            v635[2] = v633;
            v849 = InternalUtil.invokeMethodHandle();
            v849 = InternalUtil.spreadOf();
            v641 = NewGlobalRef(v849);
            v849 = sub_46EF4360ED20(a1, 63865, v641);
            // label LABEL_559:
            v553 = env;
            v644 = NativeSupport.raw(a1, 3, Object.class, 0);
            v644[0] = v851;
            v650 = Long.valueOf();
            v644[1] = v650;
            v651 = Long.valueOf();
            v644[2] = v651;
            v655 = InternalUtil.invokeSpread();
            v655.floatValue();
            NativeSupport.raw(a1);
            return false;
            // goto LABEL_573;
            // goto LABEL_576;
            // goto LABEL_573;
            // goto LABEL_576;
            // goto LABEL_575;
            // label LABEL_614:
            v657 = NativeSupport.raw(a1);
            // label LABEL_615:
            v68 = env;
            if ((NativeSupport.raw(a1, v657, NumberFormatException.class)) != 0) {
                if (((int)(NativeSupport.raw(63867, v849))) != 0) {
                    // goto LABEL_730;
                }
                v700 = Object.lookup();
                return false;
                v702 = new Class[3];
                v702[0] = MethodHandles.Lookup.class;
                v702[1] = String.class;
                v702[2] = MethodType.class;
                v709 = MethodType.methodType();
                return false;
                v850 = v700.findStatic();
                return false;
                v713 = new Class[3];
                v713[0] = Object.class;
                v713[1] = Long.TYPE;
                v713[2] = Long.TYPE;
                v722 = MethodType.methodType();
                v724 = new Object[3];
                v724[0] = v700;
                v724[1] = "G";
                v724[2] = v722;
                v849 = InternalUtil.invokeMethodHandle();
                v849 = InternalUtil.spreadOf();
                v730 = NewGlobalRef(v849);
                // goto LABEL_729;
            }
            // goto LABEL_747;
            // goto LABEL_746;
            // goto LABEL_393;
            // label LABEL_349:
            v408 = NativeSupport.exceptionOccurred();
            // goto LABEL_389;
        }
        if (Object.class == 0) {
            // goto LABEL_349;
        }
        if (lookup == 0) {
            // goto LABEL_349;
        }
        v851 = Object.lookup();
        // goto LABEL_349;
        v356 = env;
        if (Class.class == 0) {
            // goto LABEL_388;
        }
        v357 = NativeSupport.raw(a1, 3, Class.class, 0);
        v356 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_388;
        }
        NativeSupport.raw(a1, v357, 0, MethodHandles.Lookup.class);
        v356 = env;
        if (String.class == 0) {
            // goto LABEL_388;
        }
        NativeSupport.raw(a1, v357, 1, String.class);
        v356 = env;
        if (MethodType.class == 0) {
            // goto LABEL_388;
        }
        NativeSupport.raw(a1, v357, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_349;
        }
        v363 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        if (SW.class == 0) {
            // goto LABEL_349;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_349;
        }
        v367 = env;
        if (self.findStatic == 0) {
            v408 = NativeSupport.raw(a1);
            // goto LABEL_389;
        }
        NativeSupport.raw(a1, "c");
        v851 = v851.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        if (Float.class == 0) {
            // goto LABEL_349;
        }
        v373 = env;
        v853 = NativeSupport.raw(a1, Float.class, Float.TYPE);
        v356 = env;
        // label LABEL_388:
        v408 = NativeSupport.raw(a1);
        // label LABEL_389:
        v345 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_425;
        }
        if ((NativeSupport.raw(a1, v408, NumberFormatException.class)) == 0) {
            v452 = v408 instanceof NumberFormatException;
            // goto LABEL_662;
        }
        // label LABEL_396:
        if (((int)(NativeSupport.raw(63857, v849))) != 0) {
            // goto LABEL_602;
        }
        if (Object.class == 0) {
            // goto LABEL_658;
        }
        if (lookup == 0) {
            // goto LABEL_658;
        }
        v457 = Object.lookup();
        // goto LABEL_658;
        v459 = env;
        if (Class.class == 0) {
            // goto LABEL_613;
        }
        v460 = NativeSupport.raw(a1, 3, Class.class, 0);
        v459 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_613;
        }
        NativeSupport.raw(a1, v460, 0, MethodHandles.Lookup.class);
        v459 = env;
        if (String.class == 0) {
            // goto LABEL_613;
        }
        NativeSupport.raw(a1, v460, 1, String.class);
        v459 = env;
        if (MethodType.class == 0) {
            // goto LABEL_613;
        }
        NativeSupport.raw(a1, v460, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_658;
        }
        v467 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_658;
        }
        // goto LABEL_658;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_658;
        }
        v469 = env;
        v834 = NativeSupport.raw(a1, "c");
        v850 = v457.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_658;
        }
        if (NumberFormatException.class == 0) {
            // goto LABEL_426;
        }
        v475 = env;
        v476 = NativeSupport.raw(a1, 3, Class.class, 0, v834, v467);
        v475 = env;
        NativeSupport.raw(a1, v476, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_424;
        }
        v481 = env;
        if (Long.TYPE == 0) {
            v494 = NativeSupport.raw(a1);
            // goto LABEL_599;
        }
        v483 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v476[1] = v483;
        v476[2] = Long.TYPE;
        // label LABEL_424:
        // label LABEL_599:
        v677 = env;
        // goto LABEL_600;
        v475 = env;
        v488 = NativeSupport.raw(a1, 3, Object.class, 0, v476);
        v488[0] = v457;
        v488[1] = "G";
        v488[2] = v486;
        if (InternalUtil.class == 0) {
            // goto LABEL_424;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_424;
        }
        v849 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_424;
        }
        v849 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v682 = NewGlobalRef(v849);
        v849 = sub_46EF4360ED20(a1, 63857, v682);
        // label LABEL_602:
        v459 = env;
        v684 = NativeSupport.raw(a1, 3, Object.class, 0);
        v684[0] = v408;
        v690 = Long.valueOf();
        v684[1] = v690;
        v691 = Long.valueOf();
        v684[2] = v691;
        v695 = InternalUtil.invokeSpread();
        v697 = env;
        if (NativeSupport.hasException()) {
            v658 = NativeSupport.raw(a1);
            // goto LABEL_660;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v695 != 0) {
                Throw(v695);
                // goto LABEL_658;
            }
            v497 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_658;
            // label LABEL_659:
            v658 = NativeSupport.raw(a1);
            // goto LABEL_660;
        }
        // label LABEL_658:
        v658 = NativeSupport.exceptionOccurred();
        // goto LABEL_660;
        // label LABEL_613:
        v658 = NativeSupport.raw(a1);
        // goto LABEL_660;
        v494 = NativeSupport.raw(a1);
        // goto LABEL_599;
        // label LABEL_574:
        v658 = NativeSupport.raw(a1);
        // label LABEL_660:
        v68 = env;
        if (NumberFormatException.class == 0) {
            // goto LABEL_746;
        }
        v452 = NativeSupport.raw(a1, v658, NumberFormatException.class);
        // label LABEL_662:
        if (v452 != 0) {
            if (((int)(NativeSupport.raw(63861, v849))) == 0) {
                v738 = Object.lookup();
                return false;
                v740 = new Class[3];
                v740[0] = MethodHandles.Lookup.class;
                v740[1] = String.class;
                v740[2] = MethodType.class;
                v747 = MethodType.methodType();
                return false;
                v850 = v738.findStatic();
                return false;
                v752 = new Class[3];
                v752[0] = Object.class;
                v752[1] = Long.TYPE;
                v752[2] = Long.TYPE;
                v761 = MethodType.methodType();
                v763 = new Object[3];
                v763[0] = v738;
                v763[1] = "G";
                v763[2] = v761;
                v849 = InternalUtil.invokeMethodHandle();
                v849 = InternalUtil.spreadOf();
                v769 = NewGlobalRef(v849);
                v849 = sub_46EF4360ED20(a1, 63861, v769);
            }
            v771 = new Object[3];
            v771[0] = v658;
            // goto LABEL_734;
        }
        // goto LABEL_747;
        NativeSupport.raw(a1, v375, 0, v376);
        if (Long.class == 0) {
            // goto LABEL_349;
        }
        v373 = env;
        v381 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v375[1] = v381;
        v375[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_349;
        }
        v384 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        v356 = env;
        v386 = NativeSupport.raw(a1, 3, Object.class, 0, v375, v363);
        v386[0] = v851;
        v386[1] = "\u00ba";
        v386[2] = v384;
        if (InternalUtil.class == 0) {
            // goto LABEL_349;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_349;
        }
        v849 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_349;
        }
        v849 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_349;
        }
        v392 = NewGlobalRef(v849);
        v849 = sub_46EF4360ED20(a1, 63856, v392);
        // goto LABEL_336;
        // goto LABEL_388;
        v408 = NativeSupport.raw(a1);
        // goto LABEL_389;
        // goto LABEL_288;
        // goto LABEL_288;
        // goto LABEL_299;
        // label LABEL_287:
        v343 = NativeSupport.exceptionOccurred();
        // goto LABEL_300;
        v231 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        // goto LABEL_241;
        // goto LABEL_293;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef402c6380  ((Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;)
    // lift confidence: high
    private static NumberFormatException a(NumberFormatException arg0) {
        return arg0;
    }

    // native EA: 0x46ef402c6390  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef402c6b20  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4BF3;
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
        if (SW.class == 0) {
            // goto LABEL_186;
        }
        if (SW.e == 0) {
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
        if (SW.e == 0) {
            // goto LABEL_183;
        }
        v129 = SW.e.get(v9);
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
        if (SW.class == 0) {
            // goto LABEL_23;
        }
        if (SW.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (SW.h == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, SW.class, SW.h);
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
        if (((int)(NativeSupport.raw(63847, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 63847, v84);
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
        if (((int)(NativeSupport.raw(63849, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 63849, v108);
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
                    v129 = NativeSupport.raw(a1, SW.class, SW.h);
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
                                    if (SW.d == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= SW.d.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(63854, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 63854, v112);
                                    }
                                    if (SW.d[0] == 0) {
                                        break;
                                    }
                                    v129 = SW.d[0].getBytes(v106);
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
                                    v129 = SW.a(v129);
                                    if (SW.e == 0) {
                                        break;
                                    }
                                    v129 = SW.e.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(63851, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x570053002F0061);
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
                v30 = sub_46EF4360ED20(a1, 63851, v58);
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

    // native EA: 0x46ef402c8820  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef402c8920  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = SW.a(v67);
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

    // native EA: 0x46ef402c9460  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SW.class == 0) {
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
        if (SW.class == 0) {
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
        if (((int)(NativeSupport.raw(63859, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 63859, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(63860, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 63860, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(63862, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 63862, v82);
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
            super.<init>(v89, SW.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef402ca610  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7140;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (SW.m == 0) {
            // goto LABEL_206;
        }
        v158 = SW.m.get(v9);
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
        if (SW.k == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= SW.k.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(SW.k, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(SW.k, v40, 2);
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
        if (SW.n == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = SW.n.get(v158);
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
            if (((int)(NativeSupport.raw(63864, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 63864, v119);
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
            if (((int)(NativeSupport.raw(63866, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 63866, v125);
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
                        if (((int)(NativeSupport.raw(63870, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x570053002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 63870, v155);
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
            if (SW.class == 0) {
                // goto LABEL_185;
            }
            if (SW.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (SW.n == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, SW.class, SW.n);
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
        if (SW.m == 0) {
            // goto LABEL_206;
        }
        v158 = SW.m.putIfAbsent(v9);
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

    // native EA: 0x46ef402cc8f0  ((IJIIJ)I)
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

    // native EA: 0x46ef402cc9c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = SW.b(v73);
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

    // native EA: 0x46ef402cd5c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SW.class == 0) {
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
        if (((int)(NativeSupport.raw(63869, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 63869, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(63871, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 63871, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(63872, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 63872, v86);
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

    // native EA: 0x46ef402ce830  ((JJ)I)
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
        if (SW.class == 0) {
            // goto LABEL_138;
        }
        if (SW.t == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (SW.t == 0) {
            // goto LABEL_135;
        }
        if (v6 >= SW.t.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (SW.t[0] != 0) {
            // goto LABEL_7;
        }
        if (SW.class == 0) {
            // goto LABEL_138;
        }
        if (SW.s == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (SW.s == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= SW.s.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((SW.s[0] != 0) && ((SW.s[0] instanceof String) != 0)) {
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
                    v62 = ((-28) + ((v5 >> 35) & 0x7F)) + ((((-28) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = SW.s[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (SW.s[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = SW.s[0].toCharArray();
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
                        if (SW.class == 0) {
                            break;
                        }
                        if (SW.t == 0) {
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
                        if (SW.t == 0) {
                            // goto LABEL_135;
                        }
                        SW.t[(int)v6] = v50;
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

    // native EA: 0x46ef402cfed0  (()V)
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
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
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
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            long v407;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;
            long v413;
            long v414;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            Object[] v429 = new Object[77];
            Object[] v444 = new Object[3];
            Object[] v447 = new Object[3];
            Object[] v450 = new Object[4];
            Object[] v453 = new Object[4];
            Object[] v456 = new Object[3];
            Object[] v458 = new Object[3];
            Object[] v460 = new Object[3];
            Object[] v462 = new Object[4];
            Object[] v464 = new Object[4];
            Object[] v466 = new Object[5];
            Object[] v469 = new Object[5];
            Object[] v472 = new Object[5];
            Object[] v474 = new Object[6];
            Object[] v477 = new Object[7];
            Object[] v480 = new Object[5];
            Object[] v492 = new Object[8];
            Object[] v495 = new Object[8];
            Object[] v498 = new Object[8];
            Object[] v501 = new Object[8];
            Object[] v504 = new Object[8];
            Object[] v517 = new Object[8];
            Object[] v520 = new Object[8];
            Object[] v523 = new Object[8];
            Object[] v526 = new Object[8];
            Object[] v529 = new Object[8];
            Object[] v532 = new Object[8];
            Object[] v535 = new Object[8];
            Object[] v538 = new Object[8];
            Object[] v541 = new Object[8];
            Object[] v544 = new Object[8];
            Object[] v547 = new Object[8];
            Object[] v550 = new Object[8];
            Object[] v553 = new Object[8];
            Object[] v556 = new Object[8];
            Object[] v559 = new Object[8];
            Object[] v562 = new Object[8];
            Object[] v565 = new Object[4];
            Object[] v566 = new Object[4];
            Object[] v567 = new Object[4];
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
            Object[] v586 = new Object[8];
            Object[] v587 = new Object[8];
            Object[] v588 = new Object[14];
            Object[] v590 = new Object[15];

        if (((int)(NativeSupport.raw(63873, v428))) != 0) {
            if (SW.s != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0x75005E00480019);
            v428 = v49.intern();
            v51 = NewGlobalRef(v428);
            v428 = sub_46EF4360ED20(env, 63873, v51);
            if (SW.s != 0) {
                // label LABEL_7:
                SW.s[0] = v428;
                SW.s[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(63874, v427))) != 0) {
                    if (SW.t != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v427 = v53.intern();
                    v55 = NewGlobalRef(v427);
                    v427 = sub_46EF4360ED20(env, 63874, v55);
                    if (SW.t != 0) {
                        // label LABEL_17:
                        SW.t[1] = v427;
                        SW.s[2] = Void.TYPE;
                        if (((int)(NativeSupport.raw(63875, v426))) != 0) {
                            if (SW.t != 0) {
                                // goto LABEL_27;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v56 = NativeSupport.newString(stack);
                            v426 = v56.intern();
                            v58 = NewGlobalRef(v426);
                            v426 = sub_46EF4360ED20(env, 63875, v58);
                            if (SW.t != 0) {
                                // label LABEL_27:
                                SW.t[2] = v426;
                                if (((int)(NativeSupport.raw(63876, v425))) != 0) {
                                } else {
                                    __rdtsc();
                                    v59 = NativeSupport.newString(&0xB002C00220056);
                                    v425 = v59.intern();
                                    v61 = NewGlobalRef(v425);
                                    v425 = sub_46EF4360ED20(env, 63876, v61);
                                }
                                SW.s[3] = v425;
                                SW.s[4] = Float.TYPE;
                                if (((int)(NativeSupport.raw(63877, v424))) != 0) {
                                    if (SW.t != 0) {
                                        // label LABEL_40:
                                        SW.t[4] = v424;
                                        if (((int)(NativeSupport.raw(63878, v423))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v65 = NativeSupport.newString(&0x62007F00080008);
                                            v423 = v65.intern();
                                            v67 = NewGlobalRef(v423);
                                            v423 = sub_46EF4360ED20(env, 63878, v67);
                                        }
                                        SW.s[5] = v423;
                                        if (((int)(NativeSupport.raw(63879, v422))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v68 = NativeSupport.newString(stack);
                                            v422 = v68.intern();
                                            v70 = NewGlobalRef(v422);
                                            v422 = sub_46EF4360ED20(env, 63879, v70);
                                        }
                                        SW.s[6] = v422;
                                        if (((int)(NativeSupport.raw(63880, v421))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v71 = NativeSupport.newString(&0x52005F00450035);
                                            v421 = v71.intern();
                                            v73 = NewGlobalRef(v421);
                                            v421 = sub_46EF4360ED20(env, 63880, v73);
                                        }
                                        SW.s[7] = v421;
                                        if (((int)(NativeSupport.raw(63881, v420))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v74 = NativeSupport.newString(stack);
                                            v420 = v74.intern();
                                            v76 = NewGlobalRef(v420);
                                            v420 = sub_46EF4360ED20(env, 63881, v76);
                                        }
                                        SW.s[8] = v420;
                                        if (((int)(NativeSupport.raw(63882, v419))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v77 = NativeSupport.newString(&0x61006C0024004A);
                                            v419 = v77.intern();
                                            v79 = NewGlobalRef(v419);
                                            v419 = sub_46EF4360ED20(env, 63882, v79);
                                        }
                                        SW.s[9] = v419;
                                        if (((int)(NativeSupport.raw(63883, v418))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x26001600380057);
                                            v418 = v80.intern();
                                            v82 = NewGlobalRef(v418);
                                            v418 = sub_46EF4360ED20(env, 63883, v82);
                                        }
                                        SW.s[10] = v418;
                                        SW.s[11] = Integer.TYPE;
                                        if (((int)(NativeSupport.raw(63884, v417))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v45 = NativeSupport.newString(stack);
                                            v417 = v45.intern();
                                            v47 = NewGlobalRef(v417);
                                            v417 = sub_46EF4360ED20(env, 63884, v47);
                                        }
                                        if (SW.t != 0) {
                                            SW.t[11] = v417;
                                            if (((int)(NativeSupport.raw(63885, v416))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v83 = NativeSupport.newString(stack);
                                                v416 = v83.intern();
                                                v85 = NewGlobalRef(v416);
                                                v416 = sub_46EF4360ED20(env, 63885, v85);
                                            }
                                            SW.s[12] = v416;
                                            SW.s[13] = Long.TYPE;
                                            if (((int)(NativeSupport.raw(63886, v415))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v94 = NativeSupport.newString(stack);
                                                v415 = v94.intern();
                                                v96 = NewGlobalRef(v415);
                                                v415 = sub_46EF4360ED20(env, 63886, v96);
                                            }
                                            if (SW.t != 0) {
                                                SW.t[13] = v415;
                                                if (((int)(NativeSupport.raw(63887, v414))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v98 = NativeSupport.newString(&0x30072001E000C);
                                                    v414 = v98.intern();
                                                    v100 = NewGlobalRef(v414);
                                                    v414 = sub_46EF4360ED20(env, 63887, v100);
                                                }
                                                SW.s[14] = v414;
                                                if (((int)(NativeSupport.raw(63888, v413))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v102 = NativeSupport.newString(&0x20011001A005E);
                                                    v413 = v102.intern();
                                                    v104 = NewGlobalRef(v413);
                                                    v413 = sub_46EF4360ED20(env, 63888, v104);
                                                }
                                                SW.s[15] = v413;
                                                if (((int)(NativeSupport.raw(63889, v412))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v106 = NativeSupport.newString(stack);
                                                    v412 = v106.intern();
                                                    v108 = NewGlobalRef(v412);
                                                    v412 = sub_46EF4360ED20(env, 63889, v108);
                                                }
                                                SW.s[16] = v412;
                                                if (((int)(NativeSupport.raw(63890, v411))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v110 = NativeSupport.newString(&0x5C002400150001);
                                                    v411 = v110.intern();
                                                    v112 = NewGlobalRef(v411);
                                                    v411 = sub_46EF4360ED20(env, 63890, v112);
                                                }
                                                SW.s[17] = v411;
                                                if (((int)(NativeSupport.raw(63891, v410))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v114 = NativeSupport.newString(&0x2500710013005D);
                                                    v410 = v114.intern();
                                                    v116 = NewGlobalRef(v410);
                                                    v410 = sub_46EF4360ED20(env, 63891, v116);
                                                }
                                                SW.s[18] = v410;
                                                if (((int)(NativeSupport.raw(63892, v409))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v118 = NativeSupport.newString(stack);
                                                    v409 = v118.intern();
                                                    v120 = NewGlobalRef(v409);
                                                    v409 = sub_46EF4360ED20(env, 63892, v120);
                                                }
                                                SW.s[19] = v409;
                                                if (((int)(NativeSupport.raw(63893, v408))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v122 = NativeSupport.newString(stack);
                                                    v408 = v122.intern();
                                                    v124 = NewGlobalRef(v408);
                                                    v408 = sub_46EF4360ED20(env, 63893, v124);
                                                }
                                                SW.s[20] = v408;
                                                if (((int)(NativeSupport.raw(63894, v407))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v126 = NativeSupport.newString(&0x32006C0035006F);
                                                    v407 = v126.intern();
                                                    v128 = NewGlobalRef(v407);
                                                    v407 = sub_46EF4360ED20(env, 63894, v128);
                                                }
                                                SW.s[21] = v407;
                                                if (((int)(NativeSupport.raw(63895, v406))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(stack);
                                                    v406 = v130.intern();
                                                    v132 = NewGlobalRef(v406);
                                                    v406 = sub_46EF4360ED20(env, 63895, v132);
                                                }
                                                SW.s[22] = v406;
                                                if (((int)(NativeSupport.raw(63896, v405))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v134 = NativeSupport.newString(&0x4F005A005C002E);
                                                    v405 = v134.intern();
                                                    v136 = NewGlobalRef(v405);
                                                    v405 = sub_46EF4360ED20(env, 63896, v136);
                                                }
                                                SW.s[23] = v405;
                                                SW.s[24] = Double.TYPE;
                                                if (((int)(NativeSupport.raw(63897, v404))) == 0) {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v145 = NativeSupport.newString(stack);
                                                    v404 = v145.intern();
                                                    v147 = NewGlobalRef(v404);
                                                    v404 = sub_46EF4360ED20(env, 63897, v147);
                                                }
                                                if (SW.t != 0) {
                                                    SW.t[24] = v404;
                                                    if (((int)(NativeSupport.raw(63898, v403))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v149 = NativeSupport.newString(&0x2100730060002F);
                                                        v403 = v149.intern();
                                                        v151 = NewGlobalRef(v403);
                                                        v403 = sub_46EF4360ED20(env, 63898, v151);
                                                    }
                                                    SW.s[25] = v403;
                                                    if (((int)(NativeSupport.raw(63899, v402))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v153 = NativeSupport.newString(&0x25001A004F0029);
                                                        v402 = v153.intern();
                                                        v155 = NewGlobalRef(v402);
                                                        v402 = sub_46EF4360ED20(env, 63899, v155);
                                                    }
                                                    SW.s[26] = v402;
                                                    if (((int)(NativeSupport.raw(63900, v401))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v157 = NativeSupport.newString(stack);
                                                        v401 = v157.intern();
                                                        v159 = NewGlobalRef(v401);
                                                        v401 = sub_46EF4360ED20(env, 63900, v159);
                                                    }
                                                    SW.s[27] = v401;
                                                    if (((int)(NativeSupport.raw(63902, v400))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v161 = NativeSupport.newString(stack);
                                                        v400 = v161.intern();
                                                        v163 = NewGlobalRef(v400);
                                                        v400 = sub_46EF4360ED20(env, 63902, v163);
                                                    }
                                                    SW.s[28] = v400;
                                                    if (((int)(NativeSupport.raw(63903, v399))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v165 = NativeSupport.newString(stack);
                                                        v399 = v165.intern();
                                                        v167 = NewGlobalRef(v399);
                                                        v399 = sub_46EF4360ED20(env, 63903, v167);
                                                    }
                                                    SW.s[29] = v399;
                                                    if (((int)(NativeSupport.raw(63905, v398))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v169 = NativeSupport.newString(stack);
                                                        v398 = v169.intern();
                                                        v171 = NewGlobalRef(v398);
                                                        v398 = sub_46EF4360ED20(env, 63905, v171);
                                                    }
                                                    SW.s[30] = v398;
                                                    if (((int)(NativeSupport.raw(63906, v397))) != 0) {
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
                                                        v173 = NativeSupport.newString(stack);
                                                        v397 = v173.intern();
                                                        v175 = NewGlobalRef(v397);
                                                        v397 = sub_46EF4360ED20(env, 63906, v175);
                                                    }
                                                    SW.s[31] = v397;
                                                    if (((int)(NativeSupport.raw(63908, v396))) != 0) {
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
                                                        v177 = NativeSupport.newString(stack);
                                                        v396 = v177.intern();
                                                        v179 = NewGlobalRef(v396);
                                                        v396 = sub_46EF4360ED20(env, 63908, v179);
                                                    }
                                                    SW.s[32] = v396;
                                                    if (((int)(NativeSupport.raw(63909, v395))) != 0) {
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
                                                        v181 = NativeSupport.newString(stack);
                                                        v395 = v181.intern();
                                                        v183 = NewGlobalRef(v395);
                                                        v395 = sub_46EF4360ED20(env, 63909, v183);
                                                    }
                                                    SW.s[33] = v395;
                                                    if (((int)(NativeSupport.raw(63911, v394))) != 0) {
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
                                                        v185 = NativeSupport.newString(stack);
                                                        v394 = v185.intern();
                                                        v187 = NewGlobalRef(v394);
                                                        v394 = sub_46EF4360ED20(env, 63911, v187);
                                                    }
                                                    SW.s[34] = v394;
                                                    if (((int)(NativeSupport.raw(63912, v393))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v189 = NativeSupport.newString(stack);
                                                        v393 = v189.intern();
                                                        v191 = NewGlobalRef(v393);
                                                        v393 = sub_46EF4360ED20(env, 63912, v191);
                                                    }
                                                    SW.s[35] = v393;
                                                    if (((int)(NativeSupport.raw(63913, v392))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v193 = NativeSupport.newString(stack);
                                                        v392 = v193.intern();
                                                        v195 = NewGlobalRef(v392);
                                                        v392 = sub_46EF4360ED20(env, 63913, v195);
                                                    }
                                                    SW.s[36] = v392;
                                                    if (((int)(NativeSupport.raw(63914, v391))) != 0) {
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
                                                        v197 = NativeSupport.newString(stack);
                                                        v391 = v197.intern();
                                                        v199 = NewGlobalRef(v391);
                                                        v391 = sub_46EF4360ED20(env, 63914, v199);
                                                    }
                                                    SW.s[37] = v391;
                                                    if (((int)(NativeSupport.raw(63915, v390))) != 0) {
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
                                                        v201 = NativeSupport.newString(stack);
                                                        v390 = v201.intern();
                                                        v203 = NewGlobalRef(v390);
                                                        v390 = sub_46EF4360ED20(env, 63915, v203);
                                                    }
                                                    SW.s[38] = v390;
                                                    if (((int)(NativeSupport.raw(63916, v389))) != 0) {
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
                                                        v205 = NativeSupport.newString(stack);
                                                        v389 = v205.intern();
                                                        v207 = NewGlobalRef(v389);
                                                        v389 = sub_46EF4360ED20(env, 63916, v207);
                                                    }
                                                    SW.s[39] = v389;
                                                    if (((int)(NativeSupport.raw(63917, v388))) != 0) {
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
                                                        v209 = NativeSupport.newString(stack);
                                                        v388 = v209.intern();
                                                        v211 = NewGlobalRef(v388);
                                                        v388 = sub_46EF4360ED20(env, 63917, v211);
                                                    }
                                                    SW.s[40] = v388;
                                                    if (((int)(NativeSupport.raw(63918, v387))) != 0) {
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
                                                        v213 = NativeSupport.newString(stack);
                                                        v387 = v213.intern();
                                                        v215 = NewGlobalRef(v387);
                                                        v387 = sub_46EF4360ED20(env, 63918, v215);
                                                    }
                                                    SW.s[41] = v387;
                                                    if (((int)(NativeSupport.raw(63919, v386))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v217 = NativeSupport.newString(stack);
                                                        v386 = v217.intern();
                                                        v219 = NewGlobalRef(v386);
                                                        v386 = sub_46EF4360ED20(env, 63919, v219);
                                                    }
                                                    SW.s[42] = v386;
                                                    if (((int)(NativeSupport.raw(63920, v385))) != 0) {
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
                                                        v221 = NativeSupport.newString(stack);
                                                        v385 = v221.intern();
                                                        v223 = NewGlobalRef(v385);
                                                        v385 = sub_46EF4360ED20(env, 63920, v223);
                                                    }
                                                    SW.s[43] = v385;
                                                    if (((int)(NativeSupport.raw(63924, v384))) != 0) {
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
                                                        v225 = NativeSupport.newString(stack);
                                                        v384 = v225.intern();
                                                        v227 = NewGlobalRef(v384);
                                                        v384 = sub_46EF4360ED20(env, 63924, v227);
                                                    }
                                                    SW.s[44] = v384;
                                                    if (((int)(NativeSupport.raw(63925, v383))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v229 = NativeSupport.newString(stack);
                                                        v383 = v229.intern();
                                                        v231 = NewGlobalRef(v383);
                                                        v383 = sub_46EF4360ED20(env, 63925, v231);
                                                    }
                                                    SW.s[45] = v383;
                                                    if (((int)(NativeSupport.raw(63926, v382))) != 0) {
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
                                                        v233 = NativeSupport.newString(stack);
                                                        v382 = v233.intern();
                                                        v235 = NewGlobalRef(v382);
                                                        v382 = sub_46EF4360ED20(env, 63926, v235);
                                                    }
                                                    SW.s[46] = v382;
                                                    if (((int)(NativeSupport.raw(63927, v381))) != 0) {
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
                                                        v237 = NativeSupport.newString(stack);
                                                        v381 = v237.intern();
                                                        v239 = NewGlobalRef(v381);
                                                        v381 = sub_46EF4360ED20(env, 63927, v239);
                                                    }
                                                    SW.s[47] = v381;
                                                    if (((int)(NativeSupport.raw(63931, v380))) != 0) {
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
                                                        v241 = NativeSupport.newString(stack);
                                                        v380 = v241.intern();
                                                        v243 = NewGlobalRef(v380);
                                                        v380 = sub_46EF4360ED20(env, 63931, v243);
                                                    }
                                                    SW.s[48] = v380;
                                                    if (((int)(NativeSupport.raw(63934, v379))) != 0) {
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
                                                        v245 = NativeSupport.newString(stack);
                                                        v379 = v245.intern();
                                                        v247 = NewGlobalRef(v379);
                                                        v379 = sub_46EF4360ED20(env, 63934, v247);
                                                    }
                                                    SW.s[49] = v379;
                                                    if (((int)(NativeSupport.raw(63935, v378))) != 0) {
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
                                                        v249 = NativeSupport.newString(stack);
                                                        v378 = v249.intern();
                                                        v251 = NewGlobalRef(v378);
                                                        v378 = sub_46EF4360ED20(env, 63935, v251);
                                                    }
                                                    SW.s[50] = v378;
                                                    if (((int)(NativeSupport.raw(63936, v377))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v253 = NativeSupport.newString(stack);
                                                        v377 = v253.intern();
                                                        v255 = NewGlobalRef(v377);
                                                        v377 = sub_46EF4360ED20(env, 63936, v255);
                                                    }
                                                    SW.s[51] = v377;
                                                    if (((int)(NativeSupport.raw(63937, v376))) != 0) {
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
                                                        v257 = NativeSupport.newString(stack);
                                                        v376 = v257.intern();
                                                        v259 = NewGlobalRef(v376);
                                                        v376 = sub_46EF4360ED20(env, 63937, v259);
                                                    }
                                                    SW.s[52] = v376;
                                                    if (((int)(NativeSupport.raw(63938, v375))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v261 = NativeSupport.newString(stack);
                                                        v375 = v261.intern();
                                                        v263 = NewGlobalRef(v375);
                                                        v375 = sub_46EF4360ED20(env, 63938, v263);
                                                    }
                                                    SW.s[53] = v375;
                                                    if (((int)(NativeSupport.raw(63939, v374))) != 0) {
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
                                                        v265 = NativeSupport.newString(stack);
                                                        v374 = v265.intern();
                                                        v267 = NewGlobalRef(v374);
                                                        v374 = sub_46EF4360ED20(env, 63939, v267);
                                                    }
                                                    SW.s[54] = v374;
                                                    if (((int)(NativeSupport.raw(63941, v373))) != 0) {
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
                                                        v269 = NativeSupport.newString(&0x450018005F0063);
                                                        v373 = v269.intern();
                                                        v271 = NewGlobalRef(v373);
                                                        v373 = sub_46EF4360ED20(env, 63941, v271);
                                                    }
                                                    SW.s[55] = v373;
                                                    if (((int)(NativeSupport.raw(63942, v372))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v273 = NativeSupport.newString(stack);
                                                        v372 = v273.intern();
                                                        v275 = NewGlobalRef(v372);
                                                        v372 = sub_46EF4360ED20(env, 63942, v275);
                                                    }
                                                    SW.s[56] = v372;
                                                    if (((int)(NativeSupport.raw(63943, v371))) != 0) {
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
                                                        v277 = NativeSupport.newString(stack);
                                                        v371 = v277.intern();
                                                        v279 = NewGlobalRef(v371);
                                                        v371 = sub_46EF4360ED20(env, 63943, v279);
                                                    }
                                                    SW.s[57] = v371;
                                                    if (((int)(NativeSupport.raw(63944, v370))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v281 = NativeSupport.newString(stack);
                                                        v370 = v281.intern();
                                                        v283 = NewGlobalRef(v370);
                                                        v370 = sub_46EF4360ED20(env, 63944, v283);
                                                    }
                                                    SW.s[58] = v370;
                                                    if (((int)(NativeSupport.raw(63946, v369))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v285 = NativeSupport.newString(stack);
                                                        v369 = v285.intern();
                                                        v287 = NewGlobalRef(v369);
                                                        v369 = sub_46EF4360ED20(env, 63946, v287);
                                                    }
                                                    SW.s[59] = v369;
                                                    if (((int)(NativeSupport.raw(63947, v368))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v289 = NativeSupport.newString(stack);
                                                        v368 = v289.intern();
                                                        v291 = NewGlobalRef(v368);
                                                        v368 = sub_46EF4360ED20(env, 63947, v291);
                                                    }
                                                    SW.s[60] = v368;
                                                    if (((int)(NativeSupport.raw(63948, v367))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v293 = NativeSupport.newString(stack);
                                                        v367 = v293.intern();
                                                        v295 = NewGlobalRef(v367);
                                                        v367 = sub_46EF4360ED20(env, 63948, v295);
                                                    }
                                                    SW.s[61] = v367;
                                                    if (((int)(NativeSupport.raw(63950, v366))) != 0) {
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
                                                        v297 = NativeSupport.newString(stack);
                                                        v366 = v297.intern();
                                                        v299 = NewGlobalRef(v366);
                                                        v366 = sub_46EF4360ED20(env, 63950, v299);
                                                    }
                                                    SW.s[62] = v366;
                                                    if (((int)(NativeSupport.raw(63951, v365))) != 0) {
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
                                                        v301 = NativeSupport.newString(stack);
                                                        v365 = v301.intern();
                                                        v303 = NewGlobalRef(v365);
                                                        v365 = sub_46EF4360ED20(env, 63951, v303);
                                                    }
                                                    SW.s[63] = v365;
                                                    if (((int)(NativeSupport.raw(63954, v364))) != 0) {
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
                                                        v305 = NativeSupport.newString(stack);
                                                        v364 = v305.intern();
                                                        v307 = NewGlobalRef(v364);
                                                        v364 = sub_46EF4360ED20(env, 63954, v307);
                                                    }
                                                    SW.s[64] = v364;
                                                    if (((int)(NativeSupport.raw(63956, v363))) != 0) {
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
                                                        v309 = NativeSupport.newString(stack);
                                                        v363 = v309.intern();
                                                        v311 = NewGlobalRef(v363);
                                                        v363 = sub_46EF4360ED20(env, 63956, v311);
                                                    }
                                                    SW.s[65] = v363;
                                                    if (((int)(NativeSupport.raw(63958, v362))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v313 = NativeSupport.newString(stack);
                                                        v362 = v313.intern();
                                                        v315 = NewGlobalRef(v362);
                                                        v362 = sub_46EF4360ED20(env, 63958, v315);
                                                    }
                                                    SW.s[66] = v362;
                                                    if (((int)(NativeSupport.raw(63960, v361))) != 0) {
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
                                                        v317 = NativeSupport.newString(stack);
                                                        v361 = v317.intern();
                                                        v319 = NewGlobalRef(v361);
                                                        v361 = sub_46EF4360ED20(env, 63960, v319);
                                                    }
                                                    SW.s[67] = v361;
                                                    if (((int)(NativeSupport.raw(63961, v360))) != 0) {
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
                                                        v321 = NativeSupport.newString(stack);
                                                        v360 = v321.intern();
                                                        v323 = NewGlobalRef(v360);
                                                        v360 = sub_46EF4360ED20(env, 63961, v323);
                                                    }
                                                    SW.s[68] = v360;
                                                    if (((int)(NativeSupport.raw(63962, v359))) != 0) {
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
                                                        v325 = NativeSupport.newString(&0x510052003F001B);
                                                        v359 = v325.intern();
                                                        v327 = NewGlobalRef(v359);
                                                        v359 = sub_46EF4360ED20(env, 63962, v327);
                                                    }
                                                    SW.s[69] = v359;
                                                    if (((int)(NativeSupport.raw(63964, v358))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v329 = NativeSupport.newString(stack);
                                                        v358 = v329.intern();
                                                        v331 = NewGlobalRef(v358);
                                                        v358 = sub_46EF4360ED20(env, 63964, v331);
                                                    }
                                                    SW.s[70] = v358;
                                                    if (((int)(NativeSupport.raw(63966, v357))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v333 = NativeSupport.newString(stack);
                                                        v357 = v333.intern();
                                                        v335 = NewGlobalRef(v357);
                                                        v357 = sub_46EF4360ED20(env, 63966, v335);
                                                    }
                                                    SW.s[71] = v357;
                                                    if (((int)(NativeSupport.raw(63968, v356))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v337 = NativeSupport.newString(stack);
                                                        v356 = v337.intern();
                                                        v339 = NewGlobalRef(v356);
                                                        v356 = sub_46EF4360ED20(env, 63968, v339);
                                                    }
                                                    SW.s[72] = v356;
                                                    if (((int)(NativeSupport.raw(63970, v355))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v341 = NativeSupport.newString(stack);
                                                        v355 = v341.intern();
                                                        v343 = NewGlobalRef(v355);
                                                        v355 = sub_46EF4360ED20(env, 63970, v343);
                                                    }
                                                    SW.s[73] = v355;
                                                    if (((int)(NativeSupport.raw(63973, v354))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v345 = NativeSupport.newString(stack);
                                                        v354 = v345.intern();
                                                        v347 = NewGlobalRef(v354);
                                                        v354 = sub_46EF4360ED20(env, 63973, v347);
                                                    }
                                                    SW.s[74] = v354;
                                                    if (((int)(NativeSupport.raw(63974, v353))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v349 = NativeSupport.newString(stack);
                                                        v353 = v349.intern();
                                                        v351 = NewGlobalRef(v353);
                                                        v353 = sub_46EF4360ED20(env, 63974, v351);
                                                    }
                                                    SW.s[75] = v353;
                                                    return;
                                                }
        }
        }
                                        // label LABEL_237:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v62 = NativeSupport.newString(stack);
                                    v424 = v62.intern();
                                    v64 = NewGlobalRef(v424);
                                    v424 = sub_46EF4360ED20(env, 63877, v64);
                                    if (SW.t != 0) {
                                        // goto LABEL_40;
                                    }
                                }
                                // goto LABEL_237;
                            }
                        }
                        // goto LABEL_237;
                    }
                }
                // goto LABEL_237;
            }
        }
        // goto LABEL_237;
    }

    // native EA: 0x46ef402cf6f0  ((JJ)Ljava/lang/Class;)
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

        v53 = SW.a(arg0);
        v54 = v53;
        if (SW.s == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= SW.s.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((SW.s[0] == 0) || (v15 = SW.s[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((SW.s[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (SW.class == 0) {
            // goto LABEL_41;
        }
        if (SW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (SW.t == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, SW.class, SW.t);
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
        if (SW.class == 0) {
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
        if (SW.class == 0) {
            // goto LABEL_41;
        }
        if (SW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, SW.class, SW.s);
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

    // native EA: 0x46ef402d8640  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef402d8ac0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (SW.class == 0) {
            // goto LABEL_4;
        }
        if (SW.a == 0) {
            // goto LABEL_4;
        }
        v30 = SW.a(arg0);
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
                if (SW.class == 0) {
                    // goto LABEL_4;
                }
                if (SW.b == 0) {
                    // goto LABEL_4;
                }
                v30 = SW.b(v30);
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

    // native EA: 0x46ef402d8ea0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (SW.class == 0) {
            // goto LABEL_4;
        }
        if (SW.a == 0) {
            // goto LABEL_4;
        }
        v150 = SW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SW.s == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (SW.s == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= SW.s.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (SW.s[0] != 0) {
            v16 = SW.s[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (SW.t == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (SW.t == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < SW.t.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (SW.t[0] != 0) {
                        v150 = SW.t[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (SW.t[0] != 0) {
                            v150 = SW.t[0].substring(v151);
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
                            if (SW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (SW.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = SW.b(v150);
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
                            if (SW.t[0] != 0) {
                                v150 = SW.t[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (SW.t[0] != 0) {
                                    v150 = SW.t[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (SW.t[0] != 0) {
                                        v150 = SW.t[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = SW.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (SW.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = SW.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (SW.s == 0) {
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
                                                if (SW.s == 0) {
                                                    // goto LABEL_182;
                                                }
                                                SW.s[(int)v151] = v124;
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
                                                        if (SW.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SW.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = SW.b(v150);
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
                                            if (SW.t[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = SW.t[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(63929, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 63929, v94);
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
                                                if (((int)(NativeSupport.raw(63932, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 63932, v148);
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
                                            if (SW.t[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = SW.t[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = SW.t[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (SW.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SW.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = SW.b(&0x32C24B90468D9);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = SW.t[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (SW.class == 0) {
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
        v108 = SW.s[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (SW.s[0] == 0) {
            // goto LABEL_182;
        }
        v150 = SW.s[0].getKey();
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

    // native EA: 0x46ef402dae80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef402db600  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (SW.class == 0) {
            // goto LABEL_4;
        }
        if (SW.a == 0) {
            // goto LABEL_4;
        }
        v37 = SW.a(arg0);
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
                if (SW.class == 0) {
                    // goto LABEL_4;
                }
                if (SW.b == 0) {
                    // goto LABEL_4;
                }
                v37 = SW.b(v37);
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

    // native EA: 0x46ef402dba60  ((JJ)Ljava/lang/reflect/Method;)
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

        if (SW.class == 0) {
            // goto LABEL_4;
        }
        if (SW.a == 0) {
            // goto LABEL_4;
        }
        v315 = SW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SW.s == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (SW.s == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= SW.s.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((SW.s[0] == 0) || (v16 = SW.s[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = SW.s[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (SW.s[0] != 0) {
                v315 = SW.s[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.t == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.t == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.t.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.t[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.t[0].substring(v316);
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
        if (SW.class == 0) {
            // goto LABEL_4;
        }
        if (SW.b == 0) {
            // goto LABEL_4;
        }
        v315 = SW.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.t[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.t[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.t[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.t[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.t[0].substring(v316);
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
                if (SW.class == 0) {
                    // goto LABEL_4;
                }
                if (SW.b == 0) {
                    // goto LABEL_4;
                }
                v315 = SW.b(v315);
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
        if (SW.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (SW.a == 0) {
                // goto LABEL_4;
            }
            v315 = SW.a(&AbstractMap.SimpleImmutableEntry.t[0]);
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
            if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.t[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(63901, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 63901, v105);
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
            if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.t[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = SW.b(&0x32C24B90468D9);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.t[0].getInterfaces();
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
                            if (SW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (SW.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = SW.b(v315);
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
                        if (SW.s == 0) {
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
                        if (SW.s == 0) {
                            // goto LABEL_289;
                        }
                        SW.s[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(63904, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 63904, v172);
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
                        if (((int)(NativeSupport.raw(63907, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 63907, v197);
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
                        if (SW.s[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = SW.s[0].getName();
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
                        if (SW.s[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = SW.s[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.t[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.t[0][0];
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
                                if (((int)(NativeSupport.raw(63910, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 63910, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.t[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.t[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.t[0].toString();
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
                        if (SW.class == 0) {
                            // goto LABEL_4;
                        }
                        if (SW.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = SW.b(&0x32C24B90468D9);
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
            if (SW.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.s == 0) {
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
        if (Class.s == 0) {
            // goto LABEL_289;
        }
        Class.s[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef402def80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 77)) > 0x2C) || (, !(_bittest64(&0x100000000005, (int)(v139 - 77))))) {
            if (((int)v139) != 170) {
                if (SW.class == 0) {
                    // goto LABEL_19;
                }
                if (SW.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (SW.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, SW.class, SW.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (SW.s == 0) {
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
                v139 = NativeSupport.raw(a1, SW.class, SW.s);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (SW.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, SW.class, SW.a, arg4);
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
                                    if (v139 == 71) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 186) {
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
        if (SW.class == 0) {
            // goto LABEL_19;
        }
        if (SW.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, SW.class, SW.c, arg4);
        v20 = env;
        if (SW.s == 0) {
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
        v139 = NativeSupport.raw(a1, SW.class, SW.s);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (SW.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, SW.class, SW.a, arg4);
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
                            case 170:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 79:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 77:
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
        if (((int)(NativeSupport.raw(63921, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 63921, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(63922, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 63922, v111);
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
        if (((int)(NativeSupport.raw(63923, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 63923, v114);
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

    // native EA: 0x46ef402e0d90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = SW.a(arg0);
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

    // native EA: 0x46ef402e1410  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SW.class == 0) {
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
        if (SW.class == 0) {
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
        if (((int)(NativeSupport.raw(63928, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 63928, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(63930, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 63930, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(63933, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 63933, v79);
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
            super.<init>(v86, SW.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef402e25c0  (()V)
    // lift confidence: low
    private static void _7805e162dc69f2423c39e932c5823d64() {
        // assembly fallback; JNI calls observed: AllocObject x10, CallCharMethodA x2, CallNonvirtualVoidMethodA x8, CallObjectMethodA x13, CallStaticLongMethodA x1, CallStaticObjectMethodA x7, CallVoidMethodA x3, ExceptionCheck x192, GetArrayLength x56, GetPrimitiveArrayCritical x32, GetStaticLongField x1, GetStaticObjectField x28, NewByteArray x9, NewGlobalRef x24, NewLongArray x1, NewObjectArray x48, NewString x13, NewStringUTF x22, PopLocalFr
        return;
    }

}
