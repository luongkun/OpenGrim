package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/yJ  (readable: yJ)
public class yJ extends yN {

    public static String e; // Ljava/lang/String;
    private static o m; // La/o;
    private static float n; // F
    private ru L; // La/ru;
    private IF U; // La/IF;
    private boolean v; // Z
    private static long a; // J
    private static String[] f; // [Ljava/lang/String;
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map j; // Ljava/util/Map;
    private static long[] k; // [J
    private static ConcurrentMap r; // Ljava/util/concurrent/ConcurrentMap;
    private static Map u; // Ljava/util/Map;
    private static Object[] y; // [Ljava/lang/Object;
    private static String[] A; // [Ljava/lang/String;

    public yJ(yg arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42e8ab60  (()Z)
    // lift confidence: low
    public static boolean Y() {
            long v8;
            long v9;
            long v10;
            long v13;
            long v15;
            long v21;
            long v22;
            long v26;
            long v27;
            long v31;
            long v33;
            long v40;
            long v45;
            long v48;
            long v56;
            long v58;
            long v64;
            long v66;
            long v68;
            long v74;
            long v75;
            long v80;
            long v82;
            long v84;
            long v91;
            long v93;
            long v97;
            long v98;
            long v102;
            long v106;
            long v108;
            long v114;
            long v116;
            long v118;
            long v121;

        if (yJ.class == 0) {
            // goto LABEL_8;
        }
        if (yJ.class == 0) {
            // goto LABEL_8;
        }
        v8 = env;
        if (yJ.m == 0) {
            // goto LABEL_95;
        }
        v9 = NativeSupport.raw(a1, yJ.class, yJ.m);
        if (NativeSupport.hasException()) {
            // label LABEL_8:
            v10 = NativeSupport.exceptionOccurred();
            // goto LABEL_9;
        }
        if (((int)(NativeSupport.raw(2721, v121))) != 0) {
            // goto LABEL_56;
        }
        if (Object.class == 0) {
            // goto LABEL_8;
        }
        if (lookup == 0) {
            // goto LABEL_8;
        }
        v82 = Object.lookup();
        // goto LABEL_8;
        v66 = env;
        if (Class.class == 0) {
            // goto LABEL_96;
        }
        v84 = NativeSupport.raw(a1, 3, Class.class, 0);
        v66 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
        v66 = env;
        if (String.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v84, 1, String.class);
        v66 = env;
        if (MethodType.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v84, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_8;
        }
        v91 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_8;
        }
        // goto LABEL_8;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_8;
        }
        v93 = env;
        if (self.findStatic == 0) {
            v10 = NativeSupport.raw(a1);
            // goto LABEL_9;
        }
        v118 = NativeSupport.raw(a1, &aBxes[2]);
        v82.findStatic();
        // goto LABEL_8;
        v66 = env;
        // label LABEL_96:
        v10 = NativeSupport.raw(a1);
        // goto LABEL_9;
        NativeSupport.raw(a1, v97, 0, v98);
        if (Long.class == 0) {
            // goto LABEL_8;
        }
        v8 = env;
        if (Long.TYPE == 0) {
            // label LABEL_95:
            v10 = NativeSupport.raw(a1);
            // goto LABEL_9;
        }
        v102 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v97[1] = v102;
        v97[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_8;
        }
        v106 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_8;
        }
        v66 = env;
        if (Object.class == 0) {
            // goto LABEL_96;
        }
        v108 = NativeSupport.raw(a1, 3, Object.class, 0, v97);
        v108[0] = v82;
        v108[1] = "\u00de";
        v108[2] = v106;
        if (InternalUtil.class == 0) {
            // goto LABEL_8;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_8;
        }
        v121 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_8;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_8;
        }
        v121 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_8;
        }
        v114 = NewGlobalRef(v121);
        v121 = sub_46EF4360ED20(a1, 2721, v114);
        // label LABEL_56:
        v66 = env;
        if (Object.class == 0) {
            // goto LABEL_96;
        }
        v68 = NativeSupport.raw(a1, 3, Object.class, 0);
        v68[0] = v9;
        if (Long.class == 0) {
            // goto LABEL_8;
        }
        if (Long.class == 0) {
            // goto LABEL_8;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_8;
        }
        v74 = Long.valueOf();
        v68[1] = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_8;
        }
        v75 = Long.valueOf();
        v68[2] = v75;
        if (NativeSupport.hasException()) {
            // goto LABEL_8;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_8;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_8;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_8;
        }
        InternalUtil.invokeSpread();
        v80 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            return false;
        }
        // goto LABEL_8;
        v10 = NativeSupport.raw(a1);
        // label LABEL_9:
        v13 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_24;
        }
        if ((NativeSupport.raw(a1, v10, Pl.class)) == 0) {
            // label LABEL_24:
            v27 = env;
            // goto LABEL_25;
        }
        if (((int)(NativeSupport.raw(2724, v121))) == 0) {
            v31 = Object.lookup();
            return false;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            return false;
            v116 = &aBxes[2];
            v31.findStatic();
            return false;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, Object.class);
            v45[1] = Long.TYPE;
            v45[2] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v31;
            v58[1] = "\u00ec";
            v58[2] = v56;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(a1, 2724, v64);
        }
        v15 = new Object[3];
        v15[0] = v10;
        v21 = Long.valueOf();
        v15[1] = v21;
        v22 = Long.valueOf();
        v15[2] = v22;
        v26 = InternalUtil.invokeSpread();
        if (v26 != 0) {
            v27 = env;
            // label LABEL_25:
            NativeSupport.raw(a1, v26);
            return false;
        }
    }

    // native EA: 0x46ef42e8bf40  (()La/ru;)
    // lift confidence: high
    public ru s() {
            return self.L;
    }

    // native EA: 0x46ef42e8c040  (()V)
    // lift confidence: high
    public void T() {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v31;
            long v33;
            long v40;
            long v49;
            long v56;
            long v58;
            long v64;
            Object[] v70 = new Object[10];

        if (((int)(NativeSupport.raw(2727, stack))) == 0) {
            v31 = Object.lookup();
            return;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            v31.findStatic();
            v49 = new Class[2];
            v49[0] = Integer.TYPE;
            v49[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v31;
            v58[1] = "r";
            v58[2] = v56;
            v64 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.v = v22;
        if (self.L != 0) {
            self.L.P();
            super.T();
            return;
        }
    }

    // native EA: 0x46ef42e8cd70  (()V)
    // lift confidence: low
    public void Q() {
            long v10;
            long v12;
            long v13;
            long v17;
            long v21;
            long v25;
            int v27;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v47;
            long v49;
            long v52;
            long v53;
            long v54;
            long v56;
            long v58;
            long v64;
            long v65;
            long v69;
            long v70;
            long v74;
            long v76;
            long v83;
            long v88;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v114;
            long v115;
            long v119;
            long v125;
            long v128;
            long v130;
            long v135;
            long v137;
            long v139;
            long v145;
            long v150;
            long v152;
            long v159;
            long v164;
            long v169;
            long v172;
            long v174;
            long v180;
            long v183;
            long v189;
            long v190;
            long v194;
            long v208;
            long v212;
            long v214;
            long v221;
            long v223;
            long v225;
            long v233;
            long v240;
            long v244;
            long v246;
            long v250;
            long v256;
            long v258;
            long v263;
            long v269;
            long v271;
            long v274;
            long v277;
            long v285;
            long v292;
            long v295;
            long v297;
            long v303;
            long v306;
            long v312;
            long v313;
            long v319;
            long v321;
            long v329;
            long v334;
            long v340;
            long v344;
            long v346;
            long v352;
            long v354;
            long v356;
            long v358;
            long v361;
            long v365;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;

        if (self == 0) {
        }
        v10 = yJ.a ^ 0x35EEF9EBDAE5;
        if (((int)(NativeSupport.raw(2730, v368))) == 0) {
            // label LABEL_53:
            v53 = NativeSupport.exceptionOccurred();
            // goto LABEL_55;
            v369 = yJ.a ^ 0x35EEF9EBDAE5;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v108 = NativeSupport.raw(a1, 3, Class.class, 0);
            v33 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v33 = env;
            if (String.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, v108, 1, String.class);
            v33 = env;
            if (MethodType.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, v108, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_105;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            // goto LABEL_105;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            v119 = env;
            if (self.findStatic == 0) {
                // goto LABEL_310;
            }
            NativeSupport.raw(a1, "c");
            v52.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (Integer.class == 0) {
                // goto LABEL_105;
            }
            v125 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_311;
            }
            v371 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v128 = NativeSupport.raw(a1, 2, Class.class, 0);
            v130 = env;
            NativeSupport.raw(a1, v128, 0, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_105;
            }
            v125 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_311;
            }
            v135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v128[1] = v135;
            if (MethodType.class == 0) {
                // goto LABEL_105;
            }
            v137 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v33 = env;
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            v139 = NativeSupport.raw(a1, 3, Object.class, 0, v128, v114);
            v139[0] = v52;
            v139[1] = "r";
            v139[2] = v137;
            if (InternalUtil.class == 0) {
                // goto LABEL_105;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_105;
            }
            v368 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_105;
            }
            v368 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v145 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 2730, v145);
        }
        v12 = env;
        v13 = NativeSupport.raw(a1, 2, Object.class, 0);
        v17 = Integer.valueOf();
        v13[0] = v17;
        v54 = NativeSupport.exceptionOccurred();
        v56 = env;
        // goto LABEL_305;
        // goto LABEL_307;
        if (Integer.valueOf == 0) {
            // goto LABEL_105;
        }
        v21 = Integer.valueOf();
        v13[1] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_105;
        }
        v25 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Integer.class == 0) {
            // goto LABEL_105;
        }
        if (self.intValue == 0) {
            // goto LABEL_105;
        }
        v27 = v25.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (self == 0) {
            v125 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_311;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
        }
        if (yJ.class == 0) {
            // goto LABEL_105;
        }
        if (self.v == 0) {
            // goto LABEL_105;
        }
        self.v = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (yN.class == 0) {
            // goto LABEL_105;
        }
        if (yN.class == 0) {
            // goto LABEL_105;
        }
        if (self.Q == 0) {
            // goto LABEL_105;
        }
        if (self == 0) {
            v125 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_105;
            // goto LABEL_311;
        }
        super.Q();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (self.v == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(2731, v368))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            if (lookup == 0) {
                // goto LABEL_105;
            }
            v150 = Object.lookup();
            // goto LABEL_105;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v152 = NativeSupport.raw(a1, 3, Class.class, 0);
            v33 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
            v33 = env;
            if (String.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, v152, 1, String.class);
            v33 = env;
            if (MethodType.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, v152, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_105;
            }
            v159 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            // goto LABEL_105;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            v119 = env;
            if (self.findStatic == 0) {
                // goto LABEL_310;
            }
            v356 = NativeSupport.raw(a1, &aBxes[2]);
            v370 = v150.findStatic();
            // goto LABEL_105;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v164 = NativeSupport.raw(a1, 2, Class.class, 0, v356, v159);
            if (Long.class == 0) {
                // goto LABEL_105;
            }
            v125 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_311;
            }
            v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[0] = v169;
            v164[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_105;
            }
            v172 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v33 = env;
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            v174 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
            v174[0] = v150;
            v174[1] = "\u00ec";
            v174[2] = v172;
            if (InternalUtil.class == 0) {
                // goto LABEL_105;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_105;
            }
            v368 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_105;
            }
            v368 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v180 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 2731, v180);
        }
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_303;
        }
        v34 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v40 = Long.valueOf();
        v34[0] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v41 = Long.valueOf();
        v34[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_105;
        }
        v45 = InternalUtil.invokeSpread();
        v47 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_46:
            v49 = NativeSupport.raw(a1);
            // goto LABEL_304;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_105;
        }
        if (((int)(NativeSupport.raw(2735, v368))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            if (lookup == 0) {
                // goto LABEL_105;
            }
            v319 = Object.lookup();
            // goto LABEL_105;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v321 = NativeSupport.raw(a1, 3, Class.class, 0);
            v33 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, v321, 0, MethodHandles.Lookup.class);
            v33 = env;
            if (String.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, v321, 1, String.class);
            v33 = env;
            if (MethodType.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, v321, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_105;
            }
            v329 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            // goto LABEL_105;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            v119 = env;
            if (self.findStatic == 0) {
                // goto LABEL_310;
            }
            v361 = NativeSupport.raw(a1, &aBxes[2]);
            v370 = v319.findStatic();
            // goto LABEL_105;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_303;
            }
            v334 = NativeSupport.raw(a1, 3, Class.class, 0, v361, v329);
            v33 = env;
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            NativeSupport.raw(a1, v334, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_105;
            }
            v125 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_311;
            }
            v340 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v334[1] = v340;
            v334[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_105;
            }
            v344 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v33 = env;
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            v346 = NativeSupport.raw(a1, 3, Object.class, 0, v334);
            v346[0] = v319;
            v346[1] = "\u00de";
            v346[2] = v344;
            if (InternalUtil.class == 0) {
                // goto LABEL_105;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_105;
            }
            v368 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_105;
            }
            v368 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v352 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 2735, v352);
        }
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_303;
        }
        v183 = NativeSupport.raw(a1, 3, Object.class, 0, v34);
        v183[0] = v45;
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v189 = Long.valueOf();
        v183[1] = v189;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v190 = Long.valueOf();
        v183[2] = v190;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_105;
        }
        v194 = InternalUtil.invokeSpread();
        v47 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_105;
        }
        if (((int)(NativeSupport.raw(2738, v368))) != 0) {
            // goto LABEL_223;
        }
        if (Object.class == 0) {
            // goto LABEL_105;
        }
        if (lookup == 0) {
            // goto LABEL_105;
        }
        v373 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Void.class == 0) {
            // goto LABEL_105;
        }
        v125 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, 0, Class.class, 0);
        if (MethodType.class == 0) {
            // goto LABEL_105;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_105;
        }
        v371 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (yJ.class == 0) {
            // goto LABEL_105;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_105;
        }
        v115 = env;
        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_303;
        }
        v208 = NativeSupport.raw(a1, 1, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        v125 = env;
        v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v208[0] = v212;
        if (MethodType.class == 0) {
            // goto LABEL_105;
        }
        v214 = MethodType.methodType();
        v119 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_310;
        }
        v365 = NativeSupport.raw(a1, "lambda$removed$0");
        v372 = MethodHandleNatives.linkMethodHandleConstant();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Void.class == 0) {
            // goto LABEL_105;
        }
        v125 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_303;
        }
        v221 = NativeSupport.raw(a1, 0, Class.class, 0);
        if (MethodType.class == 0) {
            // goto LABEL_105;
        }
        v223 = MethodType.methodType();
        // goto LABEL_105;
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_303;
        }
        v225 = NativeSupport.raw(a1, 6, Class.class, 0, v221, yJ.class, v365, v214);
        v33 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, v225, 0, MethodHandles.Lookup.class);
        v33 = env;
        if (String.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, v225, 1, String.class);
        v33 = env;
        if (MethodType.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, v225, 2, MethodType.class);
        v225[3] = MethodType.class;
        v33 = env;
        if (MethodHandle.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, v225, 4, MethodHandle.class);
        v33 = env;
        if (MethodType.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, v225, 5, MethodType.class);
        v233 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        // goto LABEL_105;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_105;
        }
        v119 = env;
        if (self.findStatic == 0) {
            // goto LABEL_310;
        }
        v358 = NativeSupport.raw(a1, "metafactory");
        v373 = v373.findStatic();
        // goto LABEL_105;
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_303;
        }
        v240 = NativeSupport.raw(a1, 1, Class.class, 0, v358, v233);
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        v125 = env;
        v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v240[0] = v244;
        if (MethodType.class == 0) {
            // goto LABEL_105;
        }
        v246 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_303;
        }
        v250 = NativeSupport.raw(a1, 6, Object.class, 0, v240);
        v250[0] = v373;
        v250[1] = "run";
        v250[2] = v246;
        v250[3] = v371;
        v250[4] = v372;
        v250[5] = v223;
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_105;
        }
        v368 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_105;
        }
        v368 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v256 = NewGlobalRef(v368);
        v368 = sub_46EF4360ED20(a1, 2738, v256);
        // label LABEL_223:
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_303;
        }
        v258 = NativeSupport.raw(a1, 1, Object.class, 0, v183);
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v263 = Long.valueOf();
        v258[0] = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_105;
        }
        v370 = InternalUtil.invokeSpread();
        v47 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_105;
        }
        if (((int)(NativeSupport.raw(2859, v368))) != 0) {
            // label LABEL_263:
            v33 = env;
            v306 = NativeSupport.raw(a1, 4, Object.class, 0, v258);
            v306[0] = v194;
            v306[1] = v370;
            v312 = Long.valueOf();
            v306[2] = v312;
            v313 = Long.valueOf();
            v306[3] = v313;
            InternalUtil.invokeSpread();
            v47 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_46;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return;
            }
            // goto LABEL_105;
            // goto LABEL_303;
        }
        // label LABEL_105:
        v115 = env;
        // label LABEL_106:
        v49 = NativeSupport.raw(a1);
        // goto LABEL_304;
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_303;
        }
        v271 = NativeSupport.raw(a1, 3, Class.class, 0);
        v33 = env;
        // label LABEL_303:
        v49 = NativeSupport.raw(a1);
        // goto LABEL_304;
        NativeSupport.raw(a1, v271, 2, v274);
        if (methodType == 0) {
            // goto LABEL_105;
        }
        v277 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        // goto LABEL_105;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_105;
        }
        v119 = env;
        NativeSupport.raw(a1, &aBxes[2]);
        v269.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Void.class == 0) {
            // goto LABEL_105;
        }
        v125 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_303;
        }
        v285 = NativeSupport.raw(a1, 4, Class.class, 0);
        v33 = env;
        if (Object.class == 0) {
            // goto LABEL_303;
        }
        NativeSupport.raw(a1, v285, 0, Object.class);
        v285[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        v125 = env;
        v292 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v285[2] = v292;
        v285[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_105;
        }
        v295 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v33 = env;
        v297 = NativeSupport.raw(a1, 3, Object.class, 0, v285, v277);
        v297[0] = v269;
        v297[1] = "\u00de";
        v297[2] = v295;
        v368 = InternalUtil.invokeMethodHandle();
        v368 = InternalUtil.spreadOf();
        v303 = NewGlobalRef(v368);
        v368 = sub_46EF4360ED20(a1, 2859, v303);
        // goto LABEL_263;
        // goto LABEL_105;
        // goto LABEL_303;
        // goto LABEL_311;
        // label LABEL_310:
        v49 = NativeSupport.raw(a1);
        // goto LABEL_304;
        // label LABEL_311:
        v49 = NativeSupport.raw(a1);
        // label LABEL_304:
        v56 = env;
        // label LABEL_305:
        if ((NativeSupport.raw(a1, v49, Pl.class)) == 0) {
            // goto LABEL_308;
        }
        // goto LABEL_58;
        // goto LABEL_307;
        // goto LABEL_53;
        v53 = NativeSupport.raw(a1);
        // label LABEL_55:
        v56 = env;
        if (Pl.class == 0) {
            // label LABEL_307:
            NativeSupport.raw(a1);
            // goto LABEL_308;
        }
        if ((NativeSupport.raw(a1, v53, Pl.class)) == 0) {
            // label LABEL_308:
            v70 = env;
            // goto LABEL_309;
        }
        // label LABEL_58:
        if (((int)(NativeSupport.raw(2860, v368))) == 0) {
            v74 = Object.lookup();
            return;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            return;
            v354 = &aBxes[2];
            v74.findStatic();
            return;
            v88 = new Class[3];
            v88[0] = Object.class;
            v95 = GetStaticObjectField(Long.class);
            v88[1] = v95;
            v88[2] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v74;
            v100[1] = "\u00ec";
            v100[2] = v98;
            v368 = InternalUtil.invokeMethodHandle();
            v368 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v368);
            v368 = sub_46EF4360ED20(a1, 2860, v106);
        }
        v58 = new Object[3];
        v58[0] = v53;
        v64 = Long.valueOf();
        v58[1] = v64;
        v65 = Long.valueOf();
        v58[2] = v65;
        v69 = InternalUtil.invokeSpread();
        if (v69 != 0) {
            v70 = env;
            // label LABEL_309:
            NativeSupport.raw(a1, v69);
            return;
        }
    }

    public void k(_F arg0) {
        // non-native method; body present in original jar bytecode
    }

    public void U() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef42e90bf0  ((La/TT;)Z)
    // lift confidence: low
    public boolean c(TT arg0) {
        // assembly fallback; JNI calls observed: CallNonvirtualBooleanMethodA x1, CallStaticObjectMethodA x2, ExceptionCheck x198, ExceptionClear x32, ExceptionOccurred x76, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x37, IsSameObject x4, NewGlobalRef x19, NewObjectArray x76, NewStringUTF x38, SetObjectArrayElement x217, Throw x7, ThrowNew x9
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef42e9c970  ((J)V)
    // lift confidence: medium
    private void M(long arg0) {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v31;
            long v32;
            long v37;
            long v39;
            long v46;
            long v56;
            long v63;
            long v65;
            long v71;
            long v74;
            long v76;
            long v83;
            long v91;
            long v94;
            long v103;
            long v105;
            long v111;
            long v116;
            long v119;

        if (((int)(NativeSupport.raw(2732, v116))) == 0) {
            v37 = Object.lookup();
            return;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v119 = v37.findStatic();
            v56 = new Class[2];
            v56[0] = Integer.TYPE;
            v56[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v37;
            v65[1] = "r";
            v65[2] = v63;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(a1, 2732, v71);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.v = v22;
        if (((int)(NativeSupport.raw(2733, v116))) == 0) {
            v74 = Object.lookup();
            return;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            return;
            &aBxes[2];
            v74.findStatic();
            v91 = new Class[3];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, Object.class);
            v91[1] = Long.TYPE;
            v91[2] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v74;
            v105[1] = "\u00de";
            v105[2] = v103;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(a1, 2733, v111);
        }
        v25 = new Object[3];
        v25[0] = self;
        v31 = Long.valueOf();
        v25[1] = v31;
        v32 = Long.valueOf();
        v25[2] = v32;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42e9dcc0  (([Ljava/lang/Object;)La/Il;)
    // lift confidence: low
    private static Il u(Object[] arg0) {
            byte v10;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            byte v35;
            long v36;
            boolean v37;
            long v41;
            long v42;
            long v48;
            long v49;
            long v53;
            long v55;
            long v61;
            long v62;
            long v66;
            long v68;
            long v70;
            long v72;
            long v74;
            long v81;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v107;
            long v109;
            long v111;
            long v116;
            long v117;
            long v121;
            int v122;
            long v123;
            int v125;
            long v128;
            long v130;
            long v137;
            long v146;
            long v155;
            long v157;
            long v163;
            long v165;
            long v170;
            long v171;
            long v175;
            long v178;
            long v180;
            long v186;
            long v192;
            long v205;
            long v207;
            long v211;
            long v213;
            long v217;
            long v222;
            long v223;
            long v227;
            long v232;
            long v238;
            long v240;
            long v242;
            long v249;
            long v254;
            long v263;
            long v265;
            long v271;
            long v277;
            long v278;
            long v279;
            long v286;
            long v292;
            long v294;
            long v298;
            long v303;
            long v304;
            long v308;
            long v310;
            long v316;
            int v320;
            long v322;
            long v324;
            long v327;
            long v330;
            long v338;
            long v344;
            long v348;
            long v350;
            long v356;
            long v358;
            long v360;
            long v361;
            long v367;
            long v368;
            long v372;
            long v374;
            long v375;
            long v377;
            long v384;
            long v386;
            long v391;
            long v392;
            long v397;
            long v399;
            long v402;
            long v403;
            long v406;
            long v411;
            long v412;
            long v416;
            long v418;
            long v420;
            long v427;
            long v432;
            long v441;
            long v443;
            long v449;
            long v451;
            long v453;
            long v459;
            long v464;
            long v466;
            long v473;
            long v481;
            long v490;
            long v492;
            long v498;
            long v500;
            long v505;
            long v506;
            long v510;
            long v513;
            long v517;
            long v522;
            long v523;
            long v527;
            long v532;
            int v538;
            long v539;
            long v541;
            long v543;
            long v550;
            long v555;
            long v568;
            long v570;
            long v576;
            long v580;
            long v583;
            long v584;
            long v587;
            long v589;
            long v591;
            long v597;
            long v601;
            long v604;
            long v606;
            long v608;
            long v609;
            long v610;
            long v614;

        if (arg0 == 0) {
            // goto LABEL_496;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_497;
        }
        if (Long.class == 0) {
            // goto LABEL_499;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_66:
            // goto LABEL_497;
        }
        if (Long.class == 0) {
            // goto LABEL_499;
        }
        if (self.longValue == 0) {
            // goto LABEL_499;
        }
        if (arg0[1] == 0) {
            // goto LABEL_496;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_499;
        }
        if (arg0 == 0) {
            // label LABEL_496:
            // label LABEL_497:
            if (NullPointerException.class == 0) {
                // goto LABEL_499;
            }
            // goto LABEL_498;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (OB.class == 0) {
            // goto LABEL_499;
        }
        if ((arg0[0] instanceof OB) == 0) {
            // goto LABEL_66;
        }
        if (yJ.class == 0) {
            // goto LABEL_499;
        }
        if (yJ.a == 0) {
            // goto LABEL_499;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_499;
        }
        v20 = yJ.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(2739, v597))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_499;
            }
            if (lookup == 0) {
                // goto LABEL_499;
            }
            v72 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            // goto LABEL_499;
            if (Class.class == 0) {
                // goto LABEL_499;
            }
            v74 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_499;
            }
            v74[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_499;
            }
            v74[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_499;
            }
            v74[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_499;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_499;
            }
            if (self.findStatic == 0) {
                // goto LABEL_499;
            }
            &aBxes[2];
            v72.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (Integer.class == 0) {
                // goto LABEL_499;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_499;
            }
            if (Class.class == 0) {
                // goto LABEL_499;
            }
            v89 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_499;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_499;
            }
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_499;
            }
            v98 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (Object.class == 0) {
                // goto LABEL_499;
            }
            v100 = new Object[3];
            v100[0] = v72;
            v100[1] = "\u00ec";
            v100[2] = v98;
            if (InternalUtil.class == 0) {
                // goto LABEL_499;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_499;
            }
            v597 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_499;
            }
            v597 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            v106 = NewGlobalRef(v597);
            v597 = sub_46EF4360ED20(a1, 2739, v106);
        }
        if (Object.class == 0) {
            // goto LABEL_499;
        }
        v22 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_499;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_499;
        }
        v27 = Long.valueOf();
        v22[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_499;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_499;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_499;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_499;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_499;
        }
        if (Integer.class == 0) {
            // goto LABEL_499;
        }
        if (self.intValue == 0) {
            // goto LABEL_499;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_499;
        }
        v601 = v32.intValue();
        if (Il.class == 0) {
            v107 = NativeSupport.exceptionOccurred();
            v109 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_217;
            }
            if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                // label LABEL_217:
                Throw(v107);
                // goto LABEL_499;
            }
            if (((int)(NativeSupport.raw(2740, v597))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_499;
                }
                if (lookup == 0) {
                    // goto LABEL_499;
                }
                v240 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                // goto LABEL_499;
                if (Class.class == 0) {
                    // goto LABEL_499;
                }
                v242 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_499;
                }
                v242[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_499;
                }
                v242[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_499;
                }
                v242[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_499;
                }
                v249 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                // goto LABEL_499;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_499;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_499;
                }
                v583 = &aBxes[2];
                v240.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                // goto LABEL_499;
                if (Class.class == 0) {
                    // goto LABEL_499;
                }
                v254 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_499;
                }
                v254[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_499;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_499;
                }
                v254[1] = Long.TYPE;
                v254[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_499;
                }
                v263 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                if (Object.class == 0) {
                    // goto LABEL_499;
                }
                v265 = new Object[3];
                v265[0] = v240;
                v265[1] = "\u00ec";
                v265[2] = v263;
                if (InternalUtil.class == 0) {
                    // goto LABEL_499;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_499;
                }
                v597 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_499;
                }
                v597 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                v271 = NewGlobalRef(v597);
                v597 = sub_46EF4360ED20(a1, 2740, v271);
            }
            if (Object.class == 0) {
                // goto LABEL_499;
            }
            v111 = new Object[3];
            v111[0] = v107;
            if (Long.class == 0) {
                // goto LABEL_499;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_499;
            }
            v116 = Long.valueOf();
            v111[1] = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            v117 = Long.valueOf();
            v111[2] = v117;
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_499;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_499;
            }
            v121 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (v121 != 0) {
                // label LABEL_108:
                Throw();
                // goto LABEL_499;
            }
            // goto LABEL_496;
        }
        if (v121 != 0) {
            v35 = v121 instanceof Il;
            v36 = (v35 != 0) && (((int)v601) != 0);
            v37 = ((int)v601) == 0;
            if ((((int)v601) == 0) && (v35 != 0)) {
                if (Il.class == 0) {
                    // goto LABEL_499;
                }
                if ((arg0[0] instanceof Il) == 0) {
                    // goto LABEL_247;
                }
                if (((int)(NativeSupport.raw(2742, v597))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_252;
                    }
                    if (lookup == 0) {
                        // goto LABEL_252;
                    }
                    v277 = Object.lookup();
                    // goto LABEL_252;
                    v41 = env;
                    if (Class.class == 0) {
                        // goto LABEL_313;
                    }
                    v286 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v41 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_313;
                    }
                    NativeSupport.raw(a1, v286, 0, MethodHandles.Lookup.class);
                    v41 = env;
                    if (String.class == 0) {
                        // goto LABEL_313;
                    }
                    NativeSupport.raw(a1, v286, 1, String.class);
                    v41 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_313;
                    }
                    NativeSupport.raw(a1, v286, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_252;
                    }
                    v292 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_252;
                    }
                    // goto LABEL_252;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_252;
                    }
                    v294 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_400;
                    }
                    v584 = NativeSupport.raw(a1, &aBxes[2]);
                    v277.findStatic();
                    // goto LABEL_252;
                    v41 = env;
                    if (Class.class == 0) {
                        // goto LABEL_313;
                    }
                    v298 = NativeSupport.raw(a1, 3, Class.class, 0, v584, v292);
                    v41 = env;
                    if (Object.class == 0) {
                        // goto LABEL_313;
                    }
                    NativeSupport.raw(a1, v298, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_252;
                    }
                    v303 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_406:
                        v278 = NativeSupport.raw(a1);
                        // label LABEL_314:
                        v358 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_369;
                        }
                        if ((NativeSupport.raw(a1, v278, Pl.class)) == 0) {
                            // goto LABEL_217;
                        }
                        if (((int)(NativeSupport.raw(2746, v597))) != 0) {
                            // label LABEL_317:
                            v360 = env;
                            v361 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v361[0] = v278;
                            if (Long.class == 0) {
                                // goto LABEL_333;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_333;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_333;
                            }
                            v367 = Long.valueOf();
                            v361[1] = v367;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_333;
                            }
                            v368 = Long.valueOf();
                            v361[2] = v368;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_333;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_333;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_333;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_333;
                            }
                            v372 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_333;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_333;
                            }
                            if (v372 != 0) {
                                Throw();
                                // label LABEL_333:
                                v375 = NativeSupport.exceptionOccurred();
                                // goto LABEL_354;
                            }
                            v451 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_333;
                            v375 = NativeSupport.raw(a1);
                            // label LABEL_354:
                            v358 = env;
                            if ((NativeSupport.raw(a1, v375, Pl.class)) != 0) {
                                // goto LABEL_357;
                            }
                            // goto LABEL_217;
                            // label LABEL_369:
                            NativeSupport.raw(a1);
                            // goto LABEL_217;
                            // label LABEL_353:
                            v375 = NativeSupport.raw(a1);
                            // goto LABEL_354;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_333;
                        }
                        if (lookup == 0) {
                            // goto LABEL_333;
                        }
                        v374 = Object.lookup();
                        // goto LABEL_333;
                        v360 = env;
                        if (Class.class == 0) {
                            // goto LABEL_353;
                        }
                        v377 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v360 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_353;
                        }
                        NativeSupport.raw(a1, v377, 0, MethodHandles.Lookup.class);
                        v360 = env;
                        if (String.class == 0) {
                            // goto LABEL_353;
                        }
                        NativeSupport.raw(a1, v377, 1, String.class);
                        v360 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_353;
                        }
                        NativeSupport.raw(a1, v377, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_333;
                        }
                        v384 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_333;
                        }
                        // goto LABEL_333;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_333;
                        }
                        v386 = env;
                        if (self.findStatic == 0) {
                            v375 = NativeSupport.raw(a1);
                            // goto LABEL_354;
                        }
                        v587 = NativeSupport.raw(a1, &aBxes[2]);
                        v374.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_333;
                        }
                        if (Pl.class == 0) {
                            v107 = NativeSupport.exceptionOccurred();
                            // goto LABEL_217;
                        }
                        v391 = env;
                        v392 = NativeSupport.raw(a1, 3, Class.class, 0, v587, v384);
                        v391 = env;
                        NativeSupport.raw(a1, v392, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_352;
                        }
                        v397 = env;
                        if (Long.TYPE == 0) {
                            v403 = NativeSupport.raw(a1);
                            // goto LABEL_416;
                        }
                        v399 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v392[1] = v399;
                        v392[2] = Long.TYPE;
                        // label LABEL_352:
                        // label LABEL_416:
                        if ((v403 instanceof Pl) == 0) {
                            Throw(v403);
                            // goto LABEL_499;
                        }
                        // label LABEL_357:
                        if (((int)(NativeSupport.raw(2748, v597))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_499;
                            }
                            if (lookup == 0) {
                                // goto LABEL_499;
                            }
                            v418 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_499;
                            }
                            // goto LABEL_499;
                            if (Class.class == 0) {
                                // goto LABEL_499;
                            }
                            v420 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_499;
                            }
                            v420[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_499;
                            }
                            v420[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_499;
                            }
                            v420[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_499;
                            }
                            v427 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_499;
                            }
                            // goto LABEL_499;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_499;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_499;
                            }
                            v589 = &aBxes[2];
                            v418.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_499;
                            }
                            // goto LABEL_499;
                            if (Class.class == 0) {
                                // goto LABEL_499;
                            }
                            v432 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_499;
                            }
                            v432[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_499;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_499;
                            }
                            v432[1] = Long.TYPE;
                            v432[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_499;
                            }
                            v441 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_499;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_499;
                            }
                            v443 = new Object[3];
                            v443[0] = v418;
                            v443[1] = "\u00ec";
                            v443[2] = v441;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_499;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_499;
                            }
                            v597 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_499;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_499;
                            }
                            v597 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_499;
                            }
                            v449 = NewGlobalRef(v597);
                            v597 = sub_46EF4360ED20(a1, 2748, v449);
                        }
                        v406 = new Object[3];
                        v406[0] = v403;
                        v411 = Long.valueOf();
                        v406[1] = v411;
                        v412 = Long.valueOf();
                        v406[2] = v412;
                        v416 = InternalUtil.invokeSpread();
                        if (v416 != 0) {
                            // goto LABEL_108;
                        }
                        // label LABEL_399:
                        // label LABEL_247:
                        if (NullPointerException.class == 0) {
                            // goto LABEL_499;
                        }
                        // label LABEL_498:
                        // label LABEL_499:
                        if (0 != 0) {
                            PopLocalFrame(0);
                        }
                        return null;
                        v391 = env;
                        v453 = NativeSupport.raw(a1, 3, Object.class, 0, v392);
                        v453[0] = v374;
                        v453[1] = "\u00ec";
                        v453[2] = v402;
                        v597 = InternalUtil.invokeMethodHandle();
                        v597 = InternalUtil.spreadOf();
                        v459 = NewGlobalRef(v597);
                        v597 = sub_46EF4360ED20(a1, 2746, v459);
                        // goto LABEL_317;
                        // goto LABEL_352;
                        v403 = NativeSupport.raw(a1);
                        // goto LABEL_416;
                    }
                    v304 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v298[1] = v304;
                    v298[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_252;
                    }
                    v308 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_252;
                    }
                    v41 = env;
                    if (Object.class == 0) {
                        // goto LABEL_313;
                    }
                    v310 = NativeSupport.raw(a1, 3, Object.class, 0, v298);
                    v310[0] = v277;
                    v310[1] = "\u00de";
                    v310[2] = v308;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_252;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_252;
                    }
                    v597 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_252;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_252;
                    }
                    v597 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_252;
                    }
                    v316 = NewGlobalRef(v597);
                    v597 = sub_46EF4360ED20(a1, 2742, v316);
                }
                v41 = env;
                if (Object.class == 0) {
                    // goto LABEL_313;
                }
                v42 = NativeSupport.raw(a1, 3, Object.class, 0);
                v42[0] = v416;
                if (Long.class == 0) {
                    // goto LABEL_252;
                }
                if (Long.class == 0) {
                    // goto LABEL_252;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_252;
                }
                v48 = Long.valueOf();
                v42[1] = v48;
                if (NativeSupport.hasException()) {
                    // goto LABEL_252;
                }
                v49 = Long.valueOf();
                v42[2] = v49;
                if (NativeSupport.hasException()) {
                    // goto LABEL_252;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_252;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_252;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_252;
                }
                v53 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_252;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_252;
                }
                if (((int)(NativeSupport.raw(2744, v597))) != 0) {
                    // goto LABEL_49;
                }
                // label LABEL_252:
                v278 = NativeSupport.exceptionOccurred();
                // goto LABEL_314;
                v41 = env;
                if (Class.class == 0) {
                    // goto LABEL_313;
                }
                v324 = NativeSupport.raw(a1, 3, Class.class, 0);
                v41 = env;
                // label LABEL_313:
                v278 = NativeSupport.raw(a1);
                // goto LABEL_314;
                NativeSupport.raw(a1, v324, 2, v327);
                if (methodType == 0) {
                    // goto LABEL_252;
                }
                v330 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_252;
                }
                // goto LABEL_252;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_252;
                }
                v294 = env;
                NativeSupport.raw(a1, &aBxes[2]);
                v322.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_252;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_252;
                }
                v303 = env;
                v604 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v41 = env;
                if (Class.class == 0) {
                    // goto LABEL_313;
                }
                v338 = NativeSupport.raw(a1, 3, Class.class, 0);
                v41 = env;
                if (Object.class == 0) {
                    // goto LABEL_313;
                }
                NativeSupport.raw(a1, v338, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_252;
                }
                v303 = env;
                v344 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v338[1] = v344;
                v338[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_252;
                }
                v348 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_252;
                }
                v41 = env;
                v350 = NativeSupport.raw(a1, 3, Object.class, 0, v338, v330);
                v350[0] = v322;
                v350[1] = "\u00de";
                v350[2] = v348;
                v597 = InternalUtil.invokeMethodHandle();
                v597 = InternalUtil.spreadOf();
                v356 = NewGlobalRef(v597);
                v597 = sub_46EF4360ED20(a1, 2744, v356);
                // label LABEL_49:
                v41 = env;
                v55 = NativeSupport.raw(a1, 3, Object.class, 0, v42);
                v55[0] = v53;
                v61 = Long.valueOf();
                v55[1] = v61;
                v62 = Long.valueOf();
                v55[2] = v62;
                v66 = InternalUtil.invokeSpread();
                if (((int)((int)(v66.booleanValue()))) != 0) {
                    if (0 != 0) {
                        v68 = env;
                        // goto LABEL_544;
                    }
                    return null;
                }
                // goto LABEL_110;
                // goto LABEL_252;
                // goto LABEL_313;
                // goto LABEL_252;
                // goto LABEL_313;
                // goto LABEL_406;
                // label LABEL_400:
                v278 = NativeSupport.raw(a1);
                // goto LABEL_314;
            }
        } else {
            v37 = Pl.class == 0;
        }
        // label LABEL_110:
        v614 = v20 ^ 0x950C9C3DD67;
        v122 = -(v20 != 0);
        if (v20 < 0) {
        }
        v604 = 1;
        v123 = false | (0 & 0xFFFFFFFF00000000);
        while (1) {
            v608 = 0;
            v606 = v123;
            if (((int)(NativeSupport.raw(2749, v597))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_499;
                }
                if (lookup == 0) {
                    // goto LABEL_499;
                }
                v128 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                // goto LABEL_499;
                if (Class.class == 0) {
                    // goto LABEL_499;
                }
                v130 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_499;
                }
                v130[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_499;
                }
                v130[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_499;
                }
                v130[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_499;
                }
                v137 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                // goto LABEL_499;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_499;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_499;
                }
                &aBxes[2];
                v610 = v128.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                if (Integer.class == 0) {
                    // goto LABEL_499;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_499;
                }
                if (Class.class == 0) {
                    // goto LABEL_499;
                }
                v146 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_499;
                }
                v146[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_499;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_499;
                }
                v146[1] = Long.TYPE;
                v146[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_499;
                }
                v155 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                if (Object.class == 0) {
                    // goto LABEL_499;
                }
                v157 = new Object[3];
                v157[0] = v128;
                v157[1] = "\u00de";
                v157[2] = v155;
                if (InternalUtil.class == 0) {
                    // goto LABEL_499;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_499;
                }
                v597 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_499;
                }
                v597 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                v163 = NewGlobalRef(v597);
                v597 = sub_46EF4360ED20(a1, 2749, v163);
            }
            if (Object.class == 0) {
                // goto LABEL_499;
            }
            v165 = new Object[3];
            v165[0] = arg0[0];
            if (Long.class == 0) {
                // goto LABEL_499;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_499;
            }
            v170 = Long.valueOf();
            v165[1] = v170;
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            v171 = Long.valueOf();
            v165[2] = v171;
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_499;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_499;
            }
            v175 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (Integer.class == 0) {
                // goto LABEL_499;
            }
            if (self.intValue == 0) {
                // goto LABEL_499;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (((int)v123) >= ((int)(v175.intValue()))) {
                if (v20 < 0) {
                } else {
                    v279 = v123 & 0xFFFFFFFF00000000;
                }
                // goto LABEL_421;
            }
            if (((int)v604) >= 0) {
                // goto LABEL_466;
            }
            if (((int)(NativeSupport.raw(2750, v597))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_499;
                }
                if (lookup == 0) {
                    // goto LABEL_499;
                }
                v178 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                // goto LABEL_499;
                if (Class.class == 0) {
                    // goto LABEL_499;
                }
                v180 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_499;
                }
                v180[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_499;
                }
                v180[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_499;
                }
                v180[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_499;
                }
                v186 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                // goto LABEL_499;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_499;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_499;
                }
                v580 = &aBxes[2];
                v610 = v178.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                // goto LABEL_499;
                if (Class.class == 0) {
                    // goto LABEL_499;
                }
                v192 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_499;
                }
                v192[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_499;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_499;
                }
                v192[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_499;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_499;
                }
                v192[2] = Long.TYPE;
                v192[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_499;
                }
                v205 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                if (Object.class == 0) {
                    // goto LABEL_499;
                }
                v207 = new Object[3];
                v207[0] = v178;
                v207[1] = "\u00de";
                v207[2] = v205;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_499;
                }
                v597 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_499;
                }
                v597 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_499;
                }
                v211 = NewGlobalRef(v597);
                v597 = sub_46EF4360ED20(a1, 2750, v211);
            }
            if (Object.class == 0) {
                // goto LABEL_499;
            }
            v213 = new Object[4];
            v213[0] = arg0[0];
            if (Integer.class == 0) {
                // goto LABEL_499;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_499;
            }
            v217 = Integer.valueOf();
            v213[1] = v217;
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (Long.class == 0) {
                // goto LABEL_499;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_499;
            }
            v222 = Long.valueOf();
            v213[2] = v222;
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            v223 = Long.valueOf();
            v213[3] = v223;
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_499;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_499;
            }
            v227 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (v37 == 0) {
                while (1) {
                    // label LABEL_466:
                    v606 = 0;
                    LOBYTE(arg0[0]) = 0;
                    if (((int)(NativeSupport.raw(2757, v597))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_499;
                        }
                        if (lookup == 0) {
                            // goto LABEL_499;
                        }
                        v541 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        // goto LABEL_499;
                        if (Class.class == 0) {
                            // goto LABEL_499;
                        }
                        v543 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_499;
                        }
                        v543[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_499;
                        }
                        v543[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_499;
                        }
                        v543[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_499;
                        }
                        v550 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        // goto LABEL_499;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_499;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_499;
                        }
                        v591 = &aBxes[2];
                        v541.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        // goto LABEL_499;
                        if (Class.class == 0) {
                            // goto LABEL_499;
                        }
                        v555 = new Class[4];
                        if (Object.class == 0) {
                            // goto LABEL_499;
                        }
                        v555[0] = Object.class;
                        if (Integer.class == 0) {
                            // goto LABEL_499;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_499;
                        }
                        v555[1] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_499;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_499;
                        }
                        v555[2] = Long.TYPE;
                        v555[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_499;
                        }
                        v568 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_499;
                        }
                        v570 = new Object[3];
                        v570[0] = v541;
                        v570[1] = "\u00de";
                        v570[2] = v568;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_499;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_499;
                        }
                        v597 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_499;
                        }
                        v597 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        v576 = NewGlobalRef(v597);
                        v597 = sub_46EF4360ED20(a1, 2757, v576);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_499;
                    }
                    v513 = new Object[4];
                    v513[0] = v227;
                    if (Integer.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_499;
                    }
                    v517 = Integer.valueOf();
                    v513[1] = v517;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_499;
                    }
                    v522 = Long.valueOf();
                    v513[2] = v522;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    v523 = Long.valueOf();
                    v513[3] = v523;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_499;
                    }
                    v527 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_499;
                    }
                    // goto LABEL_499;
                    if (Long.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_499;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    v532 = Long.valueOf(v614);
                    v614[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (v527 == 0) {
                        // goto LABEL_496;
                    }
                    v527[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (yJ.class == 0) {
                        // goto LABEL_499;
                    }
                    if (yJ.u == 0) {
                        // goto LABEL_499;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    v70 = yJ.u(v527);
                    if (v20 < 2) {
                        v538 = -(v20 != 1);
                    }
                    if (v20 <= 0) {
                    } else {
                        if ((arg0[0] & 1) != 0) {
                            if (v70 != 0) {
                                // goto LABEL_533;
                            }
                            v539 = ((int)(v123 + 1)) | (v123 & 0xFFFFFFFF00000000);
        }
                    }
                    if ((arg0[0] & 1) == 0) {
                        // goto LABEL_542;
                    }
                    if (((int)(v606 + 1)) < 0x100) {
                        v320 = v606 + 1;
                        // label LABEL_421:
        }
                    v604 = 0;
                    LOBYTE(arg0[0]) = 1;
                    v609 = v123;
                    if (((int)(NativeSupport.raw(2755, v597))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_499;
                        }
                        if (lookup == 0) {
                            // goto LABEL_499;
                        }
                        v464 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        // goto LABEL_499;
                        if (Class.class == 0) {
                            // goto LABEL_499;
                        }
                        v466 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_499;
                        }
                        v466[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_499;
                        }
                        v466[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_499;
                        }
                        v466[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_499;
                        }
                        v473 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        // goto LABEL_499;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_499;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_499;
                        }
                        &aBxes[2];
                        v464.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_499;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_499;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_499;
                        }
                        v481 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_499;
                        }
                        v481[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_499;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_499;
                        }
                        v481[1] = Long.TYPE;
                        v481[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_499;
                        }
                        v490 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_499;
                        }
                        v492 = new Object[3];
                        v492[0] = v464;
                        v492[1] = "\u00de";
                        v492[2] = v490;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_499;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_499;
                        }
                        v597 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_499;
                        }
                        v597 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        v498 = NewGlobalRef(v597);
                        v597 = sub_46EF4360ED20(a1, 2755, v498);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_499;
                    }
                    v500 = new Object[3];
                    v500[0] = arg0[0];
                    if (Long.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_499;
                    }
                    v505 = Long.valueOf();
                    v500[1] = v505;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    v506 = Long.valueOf();
                    v500[2] = v506;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_499;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_499;
                    }
                    v510 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_499;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_499;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (((int)v123) >= ((int)(v510.intValue()))) {
                        // label LABEL_542:
                        if (0 == 0) {
                            return null;
                        }
                        v68 = env;
                        // goto LABEL_544;
                    }
                }
            }
            if (Object.class == 0) {
                // goto LABEL_499;
            }
            // goto LABEL_499;
            if (Long.class == 0) {
                // goto LABEL_499;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_499;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            v232 = Long.valueOf(v614);
            v614[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (arg0[0] == 0) {
                // goto LABEL_399;
            }
            arg0[0][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            if (yJ.class == 0) {
                // goto LABEL_499;
            }
            if (yJ.u == 0) {
                // goto LABEL_499;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_499;
            }
            v70 = yJ.u(arg0[0]);
            if (v20 < 0) {
                // goto LABEL_214;
            }
            if (v70 != 0) {
                break;
            }
            v238 = ((int)(v609 + 1)) | (v609 & 0xFFFFFFFF00000000);
            // label LABEL_214:
            v125 = arg0[0] + 1;
            if (((int)arg0[0]) >= 0xFF) {
            }
        }
        // label LABEL_533:
        if (0 == 0) {
            return null;
        }
        v68 = env;
        // label LABEL_544:
        NativeSupport.raw(a1, v70);
    }

    // native EA: 0x46ef42ea48c0  ((La/gF;La/Fv;)La/yJ;)
    // lift confidence: low
    public static yJ o(gF arg0, Fv arg1) {
            long v11;
            int v12;
            long v17;
            long v18;
            long v20;
            long v24;
            long v28;
            long v32;
            long v34;
            long v38;
            long v42;
            long v46;
            long v48;
            long v53;
            long v54;
            long v58;
            long v63;
            long v66;
            long v72;
            long v77;
            long v87;
            long v89;
            long v95;
            long v97;
            long v101;
            long v106;
            long v121;
            long v123;
            long v125;
            long v128;
            long v131;
            long v137;
            long v140;
            long v145;
            long v151;
            long v155;
            long v159;
            long v161;
            long v163;
            long v170;
            long v175;
            long v183;
            long v186;
            long v188;
            long v192;
            long v197;
            long v200;
            long v204;
            long v205;
            long v207;
            long v208;
            long v212;
            long v213;
            long v214;
            long v215;
            long v216;

        v11 = yJ.a ^ 0x672D73CF0065;
        v213 = 32;
        v12 = yJ.a ^ 0x73CF0065;
        v212 = ((int)yJ.a) ^ 0x73CF0065;
        Oe.K(arg0);
        v17 = new yJ();
        if (v17 != 0) {
            v18 = yJ.a ^ 0x37546BBF061;
            v214 = 19098;
            v216 = yJ.a ^ 0x37546BBF061;
            v215 = yJ.a ^ 0x72A854654FBB025A;
            if (((int)(NativeSupport.raw(2771, v204))) == 0) {
                v63 = Object.lookup();
                v66 = new Class[3];
                v66[0] = MethodHandles.Lookup.class;
                v66[1] = String.class;
                v66[2] = MethodType.class;
                v72 = MethodType.methodType();
                v207 = v63.findStatic();
                return null;
                v77 = new Class[2];
                v77[0] = Integer.TYPE;
                v77[1] = Long.TYPE;
                v87 = MethodType.methodType();
                v89 = new Object[3];
                v89[0] = v63;
                v89[1] = aBxes;
                v89[2] = v87;
                v204 = InternalUtil.invokeMethodHandle();
                v204 = InternalUtil.spreadOf();
                v95 = NewGlobalRef(v204);
                v204 = sub_46EF4360ED20(a1, 2771, v95);
            }
            v20 = new Object[2];
            v24 = Integer.valueOf();
            v20[0] = v24;
            v28 = Long.valueOf();
            v20[1] = v28;
            v32 = InternalUtil.invokeSpread();
            v215 = (int)(v11 >>> 32);
            v216 = v12;
            if (((int)(NativeSupport.raw(2772, v204))) == 0) {
                v97 = Object.lookup();
                v101 = new Class[1];
                v101[0] = Object.class;
                v106 = MethodType.methodType();
                v205 = new Class[3];
                v205[0] = Long.TYPE;
                v205[1] = Integer.TYPE;
                v121 = env;
                NativeSupport.raw(a1, v205, 2);
                v197 = (int)(((int)(v205 >>> 32)) >>> 32);
                v207 = MethodType.methodType();
                v197 = 6;
                v123 = MethodHandleNatives.linkMethodHandleConstant();
                v125 = new Class[1];
                v125[0] = Pe.class;
                v208 = MethodType.methodType();
                v128 = new Class[6];
                v131 = env;
                NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
                v128[1] = String.class;
                v128[2] = MethodType.class;
                v128[3] = MethodType.class;
                v128[4] = MethodHandle.class;
                v128[5] = MethodType.class;
                v137 = MethodType.methodType();
                v207 = v97.findStatic();
                v140 = new Class[2];
                v145 = env;
                NativeSupport.raw(a1, v140, 0, Long.TYPE);
                v140[1] = Integer.TYPE;
                v151 = MethodType.methodType();
                v155 = new Object[6];
                v155[0] = v97;
                v155[1] = "apply";
                v155[2] = v151;
                v155[3] = v106;
                v155[4] = v123;
                v155[5] = v208;
                v204 = InternalUtil.invokeMethodHandle();
                v204 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v204);
                v204 = sub_46EF4360ED20(a1, 2772, v159);
            }
            v34 = new Object[2];
            v38 = Long.valueOf();
            v34[0] = v38;
            v42 = Integer.valueOf();
            v34[1] = v42;
            v46 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(2773, v204))) == 0) {
                v161 = Object.lookup();
                return null;
                v163 = new Class[3];
                v163[0] = MethodHandles.Lookup.class;
                v163[1] = String.class;
                v163[2] = MethodType.class;
                v170 = MethodType.methodType();
                return null;
                v200 = &aBxes[2];
                v161.findStatic();
                return null;
                v175 = new Class[6];
                v175[0] = Object.class;
                v175[1] = Object.class;
                v175[2] = Object.class;
                v175[3] = Object.class;
                v183 = GetStaticObjectField(Long.class);
                v175[4] = v183;
                v175[5] = Long.TYPE;
                v186 = MethodType.methodType();
                v188 = new Object[3];
                v188[0] = v161;
                v188[1] = "\u00ec";
                v188[2] = v186;
                v204 = InternalUtil.invokeMethodHandle();
                v204 = InternalUtil.spreadOf();
                v192 = NewGlobalRef(v204);
                v204 = sub_46EF4360ED20(a1, 2773, v192);
            }
            v48 = new Object[6];
            v48[0] = arg0;
            v48[1] = arg1;
            v48[2] = v32;
            v48[3] = v46;
            v53 = Long.valueOf();
            v48[4] = v53;
            v54 = Long.valueOf();
            v48[5] = v54;
            v58 = InternalUtil.invokeSpread();
            if (v17 != 0) {
                super.<init>(v58);
        }
        }
    }

    // native EA: 0x46ef42ea6c40  ((JILa/Pe;)La/ru;)
    // lift confidence: low
    private static ru lambda$made$0(long arg0, int arg1, Pe arg2) {
            long v13;
            long v14;
            long v17;
            long v23;
            long v24;
            long v28;
            long v30;
            long v36;
            long v37;
            long v41;
            long v46;
            long v49;
            long v55;
            long v61;
            long v64;
            long v72;
            long v74;
            long v80;
            long v83;
            long v86;
            long v91;
            long v94;
            long v97;
            long v105;
            long v107;
            long v111;
            long v113;
            long v115;
            long v118;
            long v120;
            long v121;
            long v125;

        v125 = 32;
        v13 = new ru();
        if (v13 != 0) {
            v14 = ((arg0 << 32) | arg1) ^ yJ.a;
            if (((int)(NativeSupport.raw(2774, v118))) == 0) {
                v46 = Object.lookup();
                v49 = new Class[3];
                v49[0] = MethodHandles.Lookup.class;
                v49[1] = String.class;
                v49[2] = MethodType.class;
                v55 = MethodType.methodType();
                v113 = &aBxes[2];
                v46.findStatic();
                return null;
                v61 = new Class[3];
                v64 = env;
                NativeSupport.raw(a1, v61, 0, Object.class);
                v61[1] = Long.TYPE;
                v61[2] = Long.TYPE;
                v72 = MethodType.methodType();
                v74 = new Object[3];
                v74[0] = v46;
                v74[1] = "\u00de";
                v74[2] = v72;
                v118 = InternalUtil.invokeMethodHandle();
                v118 = InternalUtil.spreadOf();
                v80 = NewGlobalRef(v118);
                v118 = sub_46EF4360ED20(a1, 2774, v80);
            }
            v17 = new Object[3];
            v17[0] = arg2;
            v23 = Long.valueOf();
            v17[1] = v23;
            v24 = Long.valueOf();
            v17[2] = v24;
            v28 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(2775, v118))) == 0) {
                v121 = Object.lookup();
                return null;
                v83 = new Class[3];
                v86 = env;
                NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
                v83[1] = String.class;
                v83[2] = MethodType.class;
                v91 = MethodType.methodType();
                return null;
                v115 = &aBxes[2];
                v120 = v121.findStatic();
                return null;
                v94 = new Class[3];
                v97 = env;
                NativeSupport.raw(a1, v94, 0, Object.class);
                v94[1] = Long.TYPE;
                v94[2] = Long.TYPE;
                v105 = MethodType.methodType();
                v107 = new Object[3];
                v107[0] = v121;
                v107[1] = "\u00de";
                v107[2] = v105;
                v118 = InternalUtil.invokeMethodHandle();
                v118 = InternalUtil.spreadOf();
                v111 = NewGlobalRef(v118);
                v118 = sub_46EF4360ED20(a1, 2775, v111);
            }
            v30 = new Object[3];
            v30[0] = v28;
            v36 = Long.valueOf();
            v30[1] = v36;
            v37 = Long.valueOf();
            v30[2] = v37;
            v41 = InternalUtil.invokeSpread();
            super.<init>(v41);
        }
    }

    // native EA: 0x46ef42ea7f40  ((J)V)
    // lift confidence: high
    private static void lambda$removed$0(long arg0) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v21;
            long v28;
            long v33;
            long v39;
            long v42;
            long v44;
            long v50;
            long v52;
            Object[] v54 = new Object[10];

        if (((int)(NativeSupport.raw(2776, stack))) == 0) {
            v19 = Object.lookup();
            return;
            v21 = new Class[3];
            v21[0] = MethodHandles.Lookup.class;
            v21[1] = String.class;
            v21[2] = MethodType.class;
            v28 = MethodType.methodType();
            v52 = &aBxes[2];
            return;
            v33 = new Class[2];
            v39 = GetStaticObjectField(Long.class);
            v33[0] = v39;
            v33[1] = Long.TYPE;
            v42 = MethodType.methodType();
            v44 = new Object[3];
            v44[0] = v19;
            v44[1] = "\u00ec";
            v44[2] = v42;
            v50 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (v16 != 0) {
            v16.a();
        }
    }

    // native EA: 0x46ef42ea8880  ((J)La/yJ;)
    // lift confidence: medium
    private static yJ lambda$static$0(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v40;
            long v47;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v79;
            long v84;
            long v90;
            long v93;
            long v95;
            long v99;
            long v101;
            long v102;
            long v104;
            long v105;
            long v106;
            long v107;

        v9 = arg0 ^ yJ.a;
        if (((int)(NativeSupport.raw(2777, v104))) == 0) {
            v38 = Object.lookup();
            return null;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v101 = &aBxes[2];
            v105 = v38.findStatic();
            return null;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "\u00ec";
            v63[2] = v61;
            v104 = InternalUtil.invokeMethodHandle();
            v104 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 2777, v69);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2778, v104))) == 0) {
            v71 = Object.lookup();
            return null;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v79 = MethodType.methodType();
            return null;
            v102 = &aBxes[2];
            v106 = v71.findStatic();
            return null;
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v71;
            v95[1] = "\u00ec";
            v95[2] = v93;
            v104 = InternalUtil.invokeMethodHandle();
            v104 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 2778, v99);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v107 = yJ.o(v21);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42ea99d0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42ea99e0  (([B)Ljava/lang/String;)
    // lift confidence: low
    private static String b(byte[] arg0) {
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

    // native EA: 0x46ef42eaa170  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x15A6;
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
        if (yJ.class == 0) {
            // goto LABEL_186;
        }
        if (yJ.h == 0) {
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
        if (yJ.h == 0) {
            // goto LABEL_183;
        }
        v129 = yJ.h.get(v9);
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
        if (yJ.class == 0) {
            // goto LABEL_23;
        }
        if (yJ.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (yJ.j == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, yJ.class, yJ.j);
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
        if (((int)(NativeSupport.raw(2779, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 2779, v84);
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
        if (((int)(NativeSupport.raw(2780, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 2780, v108);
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
                    v129 = NativeSupport.raw(a1, yJ.class, yJ.j);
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
                                    if (yJ.f == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= yJ.f.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(2782, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 2782, v112);
                                    }
                                    if (yJ.f[0] == 0) {
                                        break;
                                    }
                                    v129 = yJ.f[0].getBytes(v106);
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
                                    v129 = yJ.b(v129);
                                    if (yJ.h == 0) {
                                        break;
                                    }
                                    v129 = yJ.h.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(2781, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x4A0079002F0061);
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
                v30 = sub_46EF4360ED20(a1, 2781, v58);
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

    // native EA: 0x46ef42eabe70  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef42eabf40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = yJ.a(v67);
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

    // native EA: 0x46ef42eaca80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yJ.class == 0) {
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
        if (yJ.class == 0) {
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
        if (((int)(NativeSupport.raw(2783, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 2783, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(2784, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 2784, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(2785, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 2785, v82);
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
            super.<init>(v89, yJ.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef42eadc30  ((IJ)I)
    // lift confidence: low
    private static int c(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x31E8;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (yJ.r == 0) {
            // goto LABEL_206;
        }
        v158 = yJ.r.get(v9);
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
        if (yJ.k == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= yJ.k.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(yJ.k, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(yJ.k, v40, 2);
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
        if (yJ.u == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = yJ.u.get(v158);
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
            if (((int)(NativeSupport.raw(2786, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 2786, v119);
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
            if (((int)(NativeSupport.raw(2787, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 2787, v125);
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
                        if (((int)(NativeSupport.raw(2791, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4A0079002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 2791, v155);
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
            if (yJ.class == 0) {
                // goto LABEL_185;
            }
            if (yJ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (yJ.u == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, yJ.class, yJ.u);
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
        if (yJ.r == 0) {
            // goto LABEL_206;
        }
        v158 = yJ.r.putIfAbsent(v9);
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

    // native EA: 0x46ef42eaff10  ((IJIIJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1, int arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef42eaffe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = yJ.c(v73);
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

    // native EA: 0x46ef42eb0be0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yJ.class == 0) {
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
        if (((int)(NativeSupport.raw(2788, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 2788, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(2789, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 2789, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(2790, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 2790, v86);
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

    // native EA: 0x46ef42eb1e50  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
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
        if (yJ.class == 0) {
            // goto LABEL_138;
        }
        if (yJ.A == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yJ.A == 0) {
            // goto LABEL_135;
        }
        if (v6 >= yJ.A.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (yJ.A[0] != 0) {
            // goto LABEL_7;
        }
        if (yJ.class == 0) {
            // goto LABEL_138;
        }
        if (yJ.y == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yJ.y == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= yJ.y.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((yJ.y[0] != 0) && ((yJ.y[0] instanceof String) != 0)) {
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
                    v62 = ((-31) + ((v5 >> 35) & 0x7F)) + ((((-31) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = yJ.y[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (yJ.y[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = yJ.y[0].toCharArray();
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
                        if (yJ.class == 0) {
                            break;
                        }
                        if (yJ.A == 0) {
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
                        if (yJ.A == 0) {
                            // goto LABEL_135;
                        }
                        yJ.A[(int)v6] = v50;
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

    // native EA: 0x46ef42eb2d10  (()V)
    // lift confidence: low
    private static void b() {
            long v36;
            long v38;
            long v40;
            long v42;
            long v44;
            long v46;
            long v47;
            long v49;
            long v50;
            long v52;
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
            long v86;
            long v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v104;
            long v106;
            long v108;
            long v110;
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
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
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
            Object[] v465 = new Object[3];
            Object[] v468 = new Object[3];
            Object[] v470 = new Object[4];
            Object[] v472 = new Object[4];
            Object[] v474 = new Object[5];
            Object[] v477 = new Object[6];
            Object[] v480 = new Object[6];
            Object[] v483 = new Object[4];
            Object[] v485 = new Object[6];
            Object[] v487 = new Object[6];
            Object[] v489 = new Object[8];
            Object[] v492 = new Object[8];
            Object[] v495 = new Object[8];
            Object[] v508 = new Object[8];
            Object[] v511 = new Object[4];
            Object[] v512 = new Object[4];
            Object[] v513 = new Object[7];
            Object[] v515 = new Object[6];
            Object[] v516 = new Object[6];
            Object[] v517 = new Object[6];
            Object[] v518 = new Object[6];
            Object[] v519 = new Object[6];
            Object[] v520 = new Object[6];
            Object[] v521 = new Object[6];
            Object[] v522 = new Object[6];
            Object[] v523 = new Object[6];
            Object[] v524 = new Object[6];
            Object[] v525 = new Object[6];
            Object[] v526 = new Object[6];
            Object[] v527 = new Object[6];
            Object[] v528 = new Object[6];
            Object[] v529 = new Object[6];
            Object[] v530 = new Object[6];
            Object[] v531 = new Object[6];
            Object[] v532 = new Object[6];
            Object[] v533 = new Object[6];
            Object[] v534 = new Object[6];
            Object[] v535 = new Object[6];
            Object[] v536 = new Object[11];
            Object[] v538 = new Object[8];
            Object[] v539 = new Object[16];

        if (((int)(NativeSupport.raw(2792, v369))) != 0) {
            if (yJ.y != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&0x17000500740052);
            v369 = v40.intern();
            v42 = NewGlobalRef(v369);
            v369 = sub_46EF4360ED20(env, 2792, v42);
            if (yJ.y != 0) {
                // label LABEL_7:
                yJ.y[0] = v369;
                if (((int)(NativeSupport.raw(2793, v368))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x680065001C004E);
                    v368 = v44.intern();
                    v46 = NewGlobalRef(v368);
                    v368 = sub_46EF4360ED20(env, 2793, v46);
                }
                yJ.y[1] = v368;
                if (((int)(NativeSupport.raw(2794, v367))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x33003A007C001C);
                    v367 = v47.intern();
                    v49 = NewGlobalRef(v367);
                    v367 = sub_46EF4360ED20(env, 2794, v49);
                }
                yJ.y[2] = v367;
                if (((int)(NativeSupport.raw(2795, v366))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0xA001D00050052);
                    v366 = v50.intern();
                    v52 = NewGlobalRef(v366);
                    v366 = sub_46EF4360ED20(env, 2795, v52);
                }
                yJ.y[3] = v366;
                if (((int)(NativeSupport.raw(2796, v365))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&2949219);
                    v365 = v53.intern();
                    v55 = NewGlobalRef(v365);
                    v365 = sub_46EF4360ED20(env, 2796, v55);
                }
                yJ.y[4] = v365;
                if (((int)(NativeSupport.raw(2797, v364))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0xE001B00430048);
                    v364 = v56.intern();
                    v58 = NewGlobalRef(v364);
                    v364 = sub_46EF4360ED20(env, 2797, v58);
                }
                yJ.y[5] = v364;
                if (((int)(NativeSupport.raw(2798, v363))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v363 = v59.intern();
                    v61 = NewGlobalRef(v363);
                    v363 = sub_46EF4360ED20(env, 2798, v61);
                }
                yJ.y[6] = v363;
                if (((int)(NativeSupport.raw(2799, v362))) != 0) {
                } else {
                    __rdtsc();
                    v62 = NativeSupport.newString(&0x2D002700330022);
                    v362 = v62.intern();
                    v64 = NewGlobalRef(v362);
                    v362 = sub_46EF4360ED20(env, 2799, v64);
                }
                yJ.y[7] = v362;
                if (((int)(NativeSupport.raw(2800, v361))) != 0) {
                } else {
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x53006700020060);
                    v361 = v65.intern();
                    v67 = NewGlobalRef(v361);
                    v361 = sub_46EF4360ED20(env, 2800, v67);
                }
                yJ.y[8] = v361;
                yJ.y[9] = Void.TYPE;
                if (((int)(NativeSupport.raw(2801, v360))) != 0) {
                    if (yJ.A != 0) {
                        // label LABEL_41:
                        yJ.A[9] = v360;
                        if (((int)(NativeSupport.raw(2802, v359))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x290047005E0063);
                            v359 = v71.intern();
                            v73 = NewGlobalRef(v359);
                            v359 = sub_46EF4360ED20(env, 2802, v73);
                        }
                        yJ.y[10] = v359;
                        if (((int)(NativeSupport.raw(2803, v358))) != 0) {
                        } else {
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x6F003200730008);
                            v358 = v74.intern();
                            v76 = NewGlobalRef(v358);
                            v358 = sub_46EF4360ED20(env, 2803, v76);
                        }
                        yJ.y[11] = v358;
                        if (((int)(NativeSupport.raw(2804, v357))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v77 = NativeSupport.newString(stack);
                            v357 = v77.intern();
                            v79 = NewGlobalRef(v357);
                            v357 = sub_46EF4360ED20(env, 2804, v79);
                        }
                        yJ.y[12] = v357;
                        if (((int)(NativeSupport.raw(2805, v356))) != 0) {
                        } else {
                            __rdtsc();
                            v80 = NativeSupport.newString(&0x1F0072005D0009);
                            v356 = v80.intern();
                            v82 = NewGlobalRef(v356);
                            v356 = sub_46EF4360ED20(env, 2805, v82);
                        }
                        yJ.y[13] = v356;
                        if (((int)(NativeSupport.raw(2806, v355))) != 0) {
                        } else {
                            __rdtsc();
                            v83 = NativeSupport.newString(&5177372);
                            v355 = v83.intern();
                            v85 = NewGlobalRef(v355);
                            v355 = sub_46EF4360ED20(env, 2806, v85);
                        }
                        yJ.y[14] = v355;
                        if (((int)(NativeSupport.raw(2807, v354))) != 0) {
                        } else {
                            __rdtsc();
                            v86 = NativeSupport.newString(&0x5E006E00190028);
                            v354 = v86.intern();
                            v88 = NewGlobalRef(v354);
                            v354 = sub_46EF4360ED20(env, 2807, v88);
                        }
                        yJ.y[15] = v354;
                        yJ.y[16] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(2808, v353))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v36 = NativeSupport.newString(stack);
                            v353 = v36.intern();
                            v38 = NewGlobalRef(v353);
                            v353 = sub_46EF4360ED20(env, 2808, v38);
                        }
                        if (yJ.A != 0) {
                            yJ.A[16] = v353;
                            if (((int)(NativeSupport.raw(2809, v352))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&0x45006A00110070);
                                v352 = v89.intern();
                                v91 = NewGlobalRef(v352);
                                v352 = sub_46EF4360ED20(env, 2809, v91);
                            }
                            yJ.y[17] = v352;
                            if (((int)(NativeSupport.raw(2810, v351))) != 0) {
                            } else {
                                __rdtsc();
                                v93 = NativeSupport.newString(&0x60006800390001);
                                v351 = v93.intern();
                                v95 = NewGlobalRef(v351);
                                v351 = sub_46EF4360ED20(env, 2810, v95);
                            }
                            yJ.y[18] = v351;
                            yJ.y[19] = Float.TYPE;
                            if (((int)(NativeSupport.raw(2811, v350))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v104 = NativeSupport.newString(stack);
                                v350 = v104.intern();
                                v106 = NewGlobalRef(v350);
                                v350 = sub_46EF4360ED20(env, 2811, v106);
                            }
                            if (yJ.A != 0) {
                                yJ.A[19] = v350;
                                if (((int)(NativeSupport.raw(2812, v349))) != 0) {
                                } else {
                                    __rdtsc();
                                    v108 = NativeSupport.newString(&0x300014005A0007);
                                    v349 = v108.intern();
                                    v110 = NewGlobalRef(v349);
                                    v349 = sub_46EF4360ED20(env, 2812, v110);
                                }
                                yJ.y[20] = v349;
                                yJ.y[21] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(2813, v348))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v119 = NativeSupport.newString(stack);
                                    v348 = v119.intern();
                                    v121 = NewGlobalRef(v348);
                                    v348 = sub_46EF4360ED20(env, 2813, v121);
                                }
                                if (yJ.A != 0) {
                                    yJ.A[21] = v348;
                                    if (((int)(NativeSupport.raw(2814, v347))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v123 = NativeSupport.newString(&7733303);
                                        v347 = v123.intern();
                                        v125 = NewGlobalRef(v347);
                                        v347 = sub_46EF4360ED20(env, 2814, v125);
                                    }
                                    yJ.y[22] = v347;
                                    if (((int)(NativeSupport.raw(2815, v346))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v127 = NativeSupport.newString(&0x28006A0028000B);
                                        v346 = v127.intern();
                                        v129 = NewGlobalRef(v346);
                                        v346 = sub_46EF4360ED20(env, 2815, v129);
                                    }
                                    yJ.y[23] = v346;
                                    if (((int)(NativeSupport.raw(2816, v345))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v131 = NativeSupport.newString(&0x3C006E00760078);
                                        v345 = v131.intern();
                                        v133 = NewGlobalRef(v345);
                                        v345 = sub_46EF4360ED20(env, 2816, v133);
                                    }
                                    yJ.y[24] = v345;
                                    if (((int)(NativeSupport.raw(2817, v344))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v135 = NativeSupport.newString(&0x7E006400460022);
                                        v344 = v135.intern();
                                        v137 = NewGlobalRef(v344);
                                        v344 = sub_46EF4360ED20(env, 2817, v137);
                                    }
                                    yJ.y[25] = v344;
                                    if (((int)(NativeSupport.raw(2818, v343))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v139 = NativeSupport.newString(&0x3300410054005B);
                                        v343 = v139.intern();
                                        v141 = NewGlobalRef(v343);
                                        v343 = sub_46EF4360ED20(env, 2818, v141);
                                    }
                                    yJ.y[26] = v343;
                                    if (((int)(NativeSupport.raw(2819, v342))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v143 = NativeSupport.newString(&0xF000C007A000B);
                                        v342 = v143.intern();
                                        v145 = NewGlobalRef(v342);
                                        v342 = sub_46EF4360ED20(env, 2819, v145);
                                    }
                                    yJ.y[27] = v342;
                                    if (((int)(NativeSupport.raw(2820, v341))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v147 = NativeSupport.newString(stack);
                                        v341 = v147.intern();
                                        v149 = NewGlobalRef(v341);
                                        v341 = sub_46EF4360ED20(env, 2820, v149);
                                    }
                                    yJ.y[28] = v341;
                                    if (((int)(NativeSupport.raw(2821, v340))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v151 = NativeSupport.newString(stack);
                                        v340 = v151.intern();
                                        v153 = NewGlobalRef(v340);
                                        v340 = sub_46EF4360ED20(env, 2821, v153);
                                    }
                                    yJ.y[29] = v340;
                                    if (((int)(NativeSupport.raw(2822, v339))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v155 = NativeSupport.newString(&0x3900570060);
                                        v339 = v155.intern();
                                        v157 = NewGlobalRef(v339);
                                        v339 = sub_46EF4360ED20(env, 2822, v157);
                                    }
                                    yJ.y[30] = v339;
                                    if (((int)(NativeSupport.raw(2823, v338))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v159 = NativeSupport.newString(&0x1200040079005E);
                                        v338 = v159.intern();
                                        v161 = NewGlobalRef(v338);
                                        v338 = sub_46EF4360ED20(env, 2823, v161);
                                    }
                                    yJ.y[31] = v338;
                                    if (((int)(NativeSupport.raw(2824, v337))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v163 = NativeSupport.newString(&0x520040000A006A);
                                        v337 = v163.intern();
                                        v165 = NewGlobalRef(v337);
                                        v337 = sub_46EF4360ED20(env, 2824, v165);
                                    }
                                    yJ.y[32] = v337;
                                    if (((int)(NativeSupport.raw(2825, v336))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v167 = NativeSupport.newString(stack);
                                        v336 = v167.intern();
                                        v169 = NewGlobalRef(v336);
                                        v336 = sub_46EF4360ED20(env, 2825, v169);
                                    }
                                    yJ.y[33] = v336;
                                    if (((int)(NativeSupport.raw(2827, v335))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v171 = NativeSupport.newString(stack);
                                        v335 = v171.intern();
                                        v173 = NewGlobalRef(v335);
                                        v335 = sub_46EF4360ED20(env, 2827, v173);
                                    }
                                    yJ.y[34] = v335;
                                    if (((int)(NativeSupport.raw(2828, v334))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v175 = NativeSupport.newString(stack);
                                        v334 = v175.intern();
                                        v177 = NewGlobalRef(v334);
                                        v334 = sub_46EF4360ED20(env, 2828, v177);
                                    }
                                    yJ.y[35] = v334;
                                    if (((int)(NativeSupport.raw(2830, v333))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v179 = NativeSupport.newString(stack);
                                        v333 = v179.intern();
                                        v181 = NewGlobalRef(v333);
                                        v333 = sub_46EF4360ED20(env, 2830, v181);
                                    }
                                    yJ.y[36] = v333;
                                    if (((int)(NativeSupport.raw(2831, v332))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v183 = NativeSupport.newString(stack);
                                        v332 = v183.intern();
                                        v185 = NewGlobalRef(v332);
                                        v332 = sub_46EF4360ED20(env, 2831, v185);
                                    }
                                    yJ.y[37] = v332;
                                    if (((int)(NativeSupport.raw(2832, v331))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v187 = NativeSupport.newString(stack);
                                        v331 = v187.intern();
                                        v189 = NewGlobalRef(v331);
                                        v331 = sub_46EF4360ED20(env, 2832, v189);
                                    }
                                    yJ.y[38] = v331;
                                    if (((int)(NativeSupport.raw(2833, v330))) != 0) {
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
                                        v191 = NativeSupport.newString(stack);
                                        v330 = v191.intern();
                                        v193 = NewGlobalRef(v330);
                                        v330 = sub_46EF4360ED20(env, 2833, v193);
                                    }
                                    yJ.y[39] = v330;
                                    if (((int)(NativeSupport.raw(2834, v329))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v195 = NativeSupport.newString(stack);
                                        v329 = v195.intern();
                                        v197 = NewGlobalRef(v329);
                                        v329 = sub_46EF4360ED20(env, 2834, v197);
                                    }
                                    yJ.y[40] = v329;
                                    if (((int)(NativeSupport.raw(2835, v328))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v199 = NativeSupport.newString(stack);
                                        v328 = v199.intern();
                                        v201 = NewGlobalRef(v328);
                                        v328 = sub_46EF4360ED20(env, 2835, v201);
                                    }
                                    yJ.y[41] = v328;
                                    if (((int)(NativeSupport.raw(2836, v327))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v203 = NativeSupport.newString(stack);
                                        v327 = v203.intern();
                                        v205 = NewGlobalRef(v327);
                                        v327 = sub_46EF4360ED20(env, 2836, v205);
                                    }
                                    yJ.y[42] = v327;
                                    if (((int)(NativeSupport.raw(2837, v326))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v207 = NativeSupport.newString(stack);
                                        v326 = v207.intern();
                                        v209 = NewGlobalRef(v326);
                                        v326 = sub_46EF4360ED20(env, 2837, v209);
                                    }
                                    yJ.y[43] = v326;
                                    if (((int)(NativeSupport.raw(2838, v325))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v211 = NativeSupport.newString(stack);
                                        v325 = v211.intern();
                                        v213 = NewGlobalRef(v325);
                                        v325 = sub_46EF4360ED20(env, 2838, v213);
                                    }
                                    yJ.y[44] = v325;
                                    if (((int)(NativeSupport.raw(2839, v324))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v215 = NativeSupport.newString(stack);
                                        v324 = v215.intern();
                                        v217 = NewGlobalRef(v324);
                                        v324 = sub_46EF4360ED20(env, 2839, v217);
                                    }
                                    yJ.y[45] = v324;
                                    if (((int)(NativeSupport.raw(2840, v323))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v219 = NativeSupport.newString(stack);
                                        v323 = v219.intern();
                                        v221 = NewGlobalRef(v323);
                                        v323 = sub_46EF4360ED20(env, 2840, v221);
                                    }
                                    yJ.y[46] = v323;
                                    if (((int)(NativeSupport.raw(2841, v322))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v223 = NativeSupport.newString(stack);
                                        v322 = v223.intern();
                                        v225 = NewGlobalRef(v322);
                                        v322 = sub_46EF4360ED20(env, 2841, v225);
                                    }
                                    yJ.y[47] = v322;
                                    if (((int)(NativeSupport.raw(2842, v321))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v227 = NativeSupport.newString(stack);
                                        v321 = v227.intern();
                                        v229 = NewGlobalRef(v321);
                                        v321 = sub_46EF4360ED20(env, 2842, v229);
                                    }
                                    yJ.y[48] = v321;
                                    if (((int)(NativeSupport.raw(2843, v320))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v231 = NativeSupport.newString(stack);
                                        v320 = v231.intern();
                                        v233 = NewGlobalRef(v320);
                                        v320 = sub_46EF4360ED20(env, 2843, v233);
                                    }
                                    yJ.y[49] = v320;
                                    if (((int)(NativeSupport.raw(2844, v319))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v235 = NativeSupport.newString(stack);
                                        v319 = v235.intern();
                                        v237 = NewGlobalRef(v319);
                                        v319 = sub_46EF4360ED20(env, 2844, v237);
                                    }
                                    yJ.y[50] = v319;
                                    if (((int)(NativeSupport.raw(2845, v318))) != 0) {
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
                                        v239 = NativeSupport.newString(stack);
                                        v318 = v239.intern();
                                        v241 = NewGlobalRef(v318);
                                        v318 = sub_46EF4360ED20(env, 2845, v241);
                                    }
                                    yJ.y[51] = v318;
                                    if (((int)(NativeSupport.raw(2849, v317))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v243 = NativeSupport.newString(stack);
                                        v317 = v243.intern();
                                        v245 = NewGlobalRef(v317);
                                        v317 = sub_46EF4360ED20(env, 2849, v245);
                                    }
                                    yJ.y[52] = v317;
                                    if (((int)(NativeSupport.raw(2850, v316))) != 0) {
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
                                        v247 = NativeSupport.newString(&0x7B001B000D0055);
                                        v316 = v247.intern();
                                        v249 = NewGlobalRef(v316);
                                        v316 = sub_46EF4360ED20(env, 2850, v249);
                                    }
                                    yJ.y[53] = v316;
                                    if (((int)(NativeSupport.raw(2852, v315))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v251 = NativeSupport.newString(stack);
                                        v315 = v251.intern();
                                        v253 = NewGlobalRef(v315);
                                        v315 = sub_46EF4360ED20(env, 2852, v253);
                                    }
                                    yJ.y[54] = v315;
                                    if (((int)(NativeSupport.raw(2853, v314))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v255 = NativeSupport.newString(stack);
                                        v314 = v255.intern();
                                        v257 = NewGlobalRef(v314);
                                        v314 = sub_46EF4360ED20(env, 2853, v257);
                                    }
                                    yJ.y[55] = v314;
                                    if (((int)(NativeSupport.raw(2854, v313))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v259 = NativeSupport.newString(stack);
                                        v313 = v259.intern();
                                        v261 = NewGlobalRef(v313);
                                        v313 = sub_46EF4360ED20(env, 2854, v261);
                                    }
                                    yJ.y[56] = v313;
                                    if (((int)(NativeSupport.raw(2855, v312))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v263 = NativeSupport.newString(stack);
                                        v312 = v263.intern();
                                        v265 = NewGlobalRef(v312);
                                        v312 = sub_46EF4360ED20(env, 2855, v265);
                                    }
                                    yJ.y[57] = v312;
                                    if (((int)(NativeSupport.raw(2856, v311))) != 0) {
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
                                        v267 = NativeSupport.newString(stack);
                                        v311 = v267.intern();
                                        v269 = NewGlobalRef(v311);
                                        v311 = sub_46EF4360ED20(env, 2856, v269);
                                    }
                                    yJ.y[58] = v311;
                                    if (((int)(NativeSupport.raw(2857, v310))) != 0) {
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
                                        v271 = NativeSupport.newString(stack);
                                        v310 = v271.intern();
                                        v273 = NewGlobalRef(v310);
                                        v310 = sub_46EF4360ED20(env, 2857, v273);
                                    }
                                    yJ.y[59] = v310;
                                    if (((int)(NativeSupport.raw(2858, v309))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v275 = NativeSupport.newString(stack);
                                        v309 = v275.intern();
                                        v277 = NewGlobalRef(v309);
                                        v309 = sub_46EF4360ED20(env, 2858, v277);
                                    }
                                    yJ.y[60] = v309;
                                    if (((int)(NativeSupport.raw(2861, v308))) != 0) {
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
                                        v279 = NativeSupport.newString(stack);
                                        v308 = v279.intern();
                                        v281 = NewGlobalRef(v308);
                                        v308 = sub_46EF4360ED20(env, 2861, v281);
                                    }
                                    yJ.y[61] = v308;
                                    if (((int)(NativeSupport.raw(2863, v307))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v283 = NativeSupport.newString(stack);
                                        v307 = v283.intern();
                                        v285 = NewGlobalRef(v307);
                                        v307 = sub_46EF4360ED20(env, 2863, v285);
                                    }
                                    yJ.y[62] = v307;
                                    if (((int)(NativeSupport.raw(2865, v306))) != 0) {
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
                                        v287 = NativeSupport.newString(stack);
                                        v306 = v287.intern();
                                        v289 = NewGlobalRef(v306);
                                        v306 = sub_46EF4360ED20(env, 2865, v289);
                                    }
                                    yJ.y[63] = v306;
                                    if (((int)(NativeSupport.raw(2867, v305))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v291 = NativeSupport.newString(stack);
                                        v305 = v291.intern();
                                        v293 = NewGlobalRef(v305);
                                        v305 = sub_46EF4360ED20(env, 2867, v293);
                                    }
                                    yJ.y[64] = v305;
                                    if (((int)(NativeSupport.raw(2868, v304))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v295 = NativeSupport.newString(stack);
                                        v304 = v295.intern();
                                        v297 = NewGlobalRef(v304);
                                        v304 = sub_46EF4360ED20(env, 2868, v297);
                                    }
                                    yJ.y[65] = v304;
                                    if (((int)(NativeSupport.raw(2869, v303))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v299 = NativeSupport.newString(stack);
                                        v303 = v299.intern();
                                        v301 = NewGlobalRef(v303);
                                        v303 = sub_46EF4360ED20(env, 2869, v301);
                                    }
                                    yJ.y[66] = v303;
                                    return;
                                }
        }
        }
                        // label LABEL_198:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v360 = v68.intern();
                    v70 = NewGlobalRef(v360);
                    v360 = sub_46EF4360ED20(env, 2801, v70);
                    if (yJ.A != 0) {
                        // goto LABEL_41;
                    }
                }
                // goto LABEL_198;
            }
        }
        // goto LABEL_198;
    }

    // native EA: 0x46ef42eb9a90  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = yJ.e(arg0);
        v54 = v53;
        if (yJ.y == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= yJ.y.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((yJ.y[0] == 0) || (v15 = yJ.y[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((yJ.y[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (yJ.class == 0) {
            // goto LABEL_41;
        }
        if (yJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (yJ.A == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, yJ.class, yJ.A);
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
        if (yJ.class == 0) {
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
        if (yJ.class == 0) {
            // goto LABEL_41;
        }
        if (yJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, yJ.class, yJ.y);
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

    // native EA: 0x46ef42eba270  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef42eba6f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (yJ.class == 0) {
            // goto LABEL_4;
        }
        if (yJ.c == 0) {
            // goto LABEL_4;
        }
        v30 = yJ.c(arg0);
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
                if (yJ.class == 0) {
                    // goto LABEL_4;
                }
                if (yJ.d == 0) {
                    // goto LABEL_4;
                }
                v30 = yJ.d(v30);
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

    // native EA: 0x46ef42ebaad0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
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

        if (yJ.class == 0) {
            // goto LABEL_4;
        }
        if (yJ.e == 0) {
            // goto LABEL_4;
        }
        v150 = yJ.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yJ.y == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (yJ.y == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= yJ.y.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (yJ.y[0] != 0) {
            v16 = yJ.y[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (yJ.A == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (yJ.A == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < yJ.A.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (yJ.A[0] != 0) {
                        v150 = yJ.A[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (yJ.A[0] != 0) {
                            v150 = yJ.A[0].substring(v151);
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
                            if (yJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yJ.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = yJ.f(v150);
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
                            if (yJ.A[0] != 0) {
                                v150 = yJ.A[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (yJ.A[0] != 0) {
                                    v150 = yJ.A[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (yJ.A[0] != 0) {
                                        v150 = yJ.A[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = yJ.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (yJ.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = yJ.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (yJ.y == 0) {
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
                                                if (yJ.y == 0) {
                                                    // goto LABEL_182;
                                                }
                                                yJ.y[(int)v151] = v124;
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
                                                        if (yJ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (yJ.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = yJ.d(v150);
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
                                            if (yJ.A[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yJ.A[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(2826, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 2826, v94);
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
                                                if (((int)(NativeSupport.raw(2829, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 2829, v148);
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
                                            if (yJ.A[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yJ.A[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = yJ.A[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (yJ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (yJ.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = yJ.f(&0x1BDF603EAAD3E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = yJ.A[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (yJ.class == 0) {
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
        v108 = yJ.y[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (yJ.y[0] == 0) {
            // goto LABEL_182;
        }
        v150 = yJ.y[0].getKey();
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

    // native EA: 0x46ef42ebcab0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef42ebd230  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (yJ.class == 0) {
            // goto LABEL_4;
        }
        if (yJ.c == 0) {
            // goto LABEL_4;
        }
        v37 = yJ.c(arg0);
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
                if (yJ.class == 0) {
                    // goto LABEL_4;
                }
                if (yJ.d == 0) {
                    // goto LABEL_4;
                }
                v37 = yJ.d(v37);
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

    // native EA: 0x46ef42ebd690  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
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

        if (yJ.class == 0) {
            // goto LABEL_4;
        }
        if (yJ.e == 0) {
            // goto LABEL_4;
        }
        v315 = yJ.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yJ.y == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (yJ.y == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= yJ.y.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((yJ.y[0] == 0) || (v16 = yJ.y[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = yJ.y[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (yJ.y[0] != 0) {
                v315 = yJ.y[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.A == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.A == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.A.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].substring(v316);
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
        if (yJ.class == 0) {
            // goto LABEL_4;
        }
        if (yJ.f == 0) {
            // goto LABEL_4;
        }
        v315 = yJ.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.A[0].substring(v316);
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
                if (yJ.class == 0) {
                    // goto LABEL_4;
                }
                if (yJ.f == 0) {
                    // goto LABEL_4;
                }
                v315 = yJ.f(v315);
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
        if (yJ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (yJ.c == 0) {
                // goto LABEL_4;
            }
            v315 = yJ.c(&AbstractMap.SimpleImmutableEntry.A[0]);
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
            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.A[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(2846, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 2846, v105);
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
            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.A[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = yJ.f(&0x1BDF603EAAD3E);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.A[0].getInterfaces();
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
                            if (yJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yJ.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = yJ.d(v315);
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
                        if (yJ.y == 0) {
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
                        if (yJ.y == 0) {
                            // goto LABEL_289;
                        }
                        yJ.y[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(2847, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 2847, v172);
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
                        if (((int)(NativeSupport.raw(2848, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 2848, v197);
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
                        if (yJ.y[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yJ.y[0].getName();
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
                        if (yJ.y[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yJ.y[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.A[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.A[0][0];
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
                                if (((int)(NativeSupport.raw(2851, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 2851, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.A[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.A[0].toString();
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
                        if (yJ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (yJ.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = yJ.f(&0x1BDF603EAAD3E);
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
            if (yJ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.y == 0) {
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
        if (Class.y == 0) {
            // goto LABEL_289;
        }
        Class.y[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42ec0bb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 77)) > 0x29) || (, !(_bittest64(&0x20001000041, (int)(v139 - 77))))) {
            if (yJ.class == 0) {
                // goto LABEL_18;
            }
            if (yJ.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (yJ.h == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, yJ.class, yJ.h, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (yJ.y == 0) {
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
            v139 = NativeSupport.raw(a1, yJ.class, yJ.y);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (yJ.e == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, yJ.class, yJ.e, arg4);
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
                                if (v139 == 236) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 222) {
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
        if (yJ.class == 0) {
            // goto LABEL_18;
        }
        if (yJ.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, yJ.class, yJ.g, arg4);
        v20 = env;
        if (yJ.y == 0) {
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
        v139 = NativeSupport.raw(a1, yJ.class, yJ.y);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (yJ.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, yJ.class, yJ.e, arg4);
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
                            case 'S':
                                // [stmt char_literal] 'S'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'v':
                                // [stmt char_literal] 'v'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'e':
                                // [stmt char_literal] 'e'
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
        if (((int)(NativeSupport.raw(2862, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 2862, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(2864, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 2864, v111);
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
        if (((int)(NativeSupport.raw(2866, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 2866, v114);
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

    // native EA: 0x46ef42ec29c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = yJ.b(arg0);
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

    // native EA: 0x46ef42ec3040  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite e(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (yJ.class == 0) {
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
        if (yJ.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(2870, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 2870, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(2871, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 2871, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(2872, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 2872, v79);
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
            super.<init>(v86, yJ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42ec41f0  (()V)
    // lift confidence: low
    private static void _e63135c882146daef9d46dd4903992d8() {
            long v14;
            long v15;
            long v26;
            long v31;
            long v36;
            long v40;
            long v43;
            int v44;
            int v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v54;
            int v55;
            long v62;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            int v78;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            long v114;
            long v119;
            long v121;
            long v127;
            long v131;
            long v141;
            long v143;
            long v149;
            long v151;
            long v155;
            long v159;
            long v163;
            long v169;
            long v174;
            long v175;
            long v177;
            long v182;
            long v183;
            long v185;
            long v189;
            long v192;
            int v193;
            int v194;
            long v201;
            int v203;
            long v214;
            long v219;
            long v221;
            long v222;
            long v224;
            int v230;
            long v233;
            long v234;
            long v236;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            int v260;
            int v262;
            long v264;
            int v265;
            long v267;
            int v268;
            long v270;
            int v271;
            long v273;
            int v274;
            int v276;
            int v280;
            long v281;
            int v282;
            long v283;
            int v284;
            long v285;
            int v286;
            long v287;
            int v288;
            long v289;
            int v290;
            long v291;
            int v292;
            long v293;
            int v294;
            long v295;
            int v304;
            int v313;
            int v314;
            long v323;
            long v329;
            long v343;
            long v348;
            long v349;
            long v351;
            long v353;
            long v356;
            long v364;
            long v369;
            long v372;
            long v377;
            long v383;
            long v385;
            long v389;
            long v393;
            long v403;
            long v408;
            long v409;
            long v410;
            long v411;
            long v414;
            long v415;
            long v416;
            long v418;
            long v431;
            long v432;
            long v433;
            long v434;
            long v436;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            long v442;
            long v443;
            long v444;
            int v493;
            int v496;
            Object[] v497 = new Object[2];
            Object[] v499 = new Object[2];
            Object[] v501 = new Object[4];
            Object[] v503 = new Object[4];
            Object[] v504 = new Object[6];
            Object[] v505 = new Object[12];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v408 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v408 == 0) {
            // goto LABEL_405;
        }
        v408 = v408.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.dI == 0) {
            // goto LABEL_4;
        }
        v408 = odd.dI(v408);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yJ.class == 0) {
            // goto LABEL_4;
        }
        if (yJ.a == 0) {
            // goto LABEL_4;
        }
        yJ.a = v408;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = yJ.a ^ 0x1DF6FB0D15B2;
        v408 = (int)(((yJ.a ^ 0x1DF6FB0D15B2) >> 32) >>> 32);
        v410.m256i_i64[0] = 0x6AE9765700F4;
        v15 = yJ.a ^ 0x771F8D5A1546;
        v409 = yJ.a ^ 0x771F8D5A1546;
        v408 = 67;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v408 = new Object[(int)v408];
        if (v408 == 0) {
            // goto LABEL_4;
        }
        if (yJ.y == 0) {
            // goto LABEL_4;
        }
        yJ.y = v408;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v408 = 67;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v408 = new String[(int)v408];
        if (v408 == 0) {
            // goto LABEL_4;
        }
        if (yJ.A == 0) {
            // goto LABEL_4;
        }
        yJ.A = v408;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yJ.b == 0) {
            // goto LABEL_4;
        }
        yJ.b();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        v410.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v26 == 0) {
            // goto LABEL_405;
        }
        super.<init>(v410);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yJ.class == 0) {
            // goto LABEL_4;
        }
        if (yJ.j == 0) {
            // goto LABEL_4;
        }
        yJ.j = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(2877, v444))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v444 = v46.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v48 = NewGlobalRef(v444);
            v31 = sub_46EF4360ED20(a1, 2877, v48);
        }
        v408 = Cipher.getInstance(v31);
        v409 = (int)(((int)(v408 >>> 32)) >>> 32);
        v409 = 2;
        if (((int)(NativeSupport.raw(2878, v443))) != 0) {
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v443 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v443);
            v36 = sub_46EF4360ED20(a1, 2878, v51);
        }
        v410.m256i_i64[0] = v36;
        v410.m256i_i64[0] = SecretKeyFactory.getInstance(v410);
        v410.m256i_i32[2] = 8;
        v40 = new byte[8];
        v410.m256i_i64[1] = v40;
        if (v40 != 0) {
            v410.m256i_i64[2] = v40;
            v410.m256i_i32[6] = 0;
            v434 = HIBYTE(yJ.a);
            v418 = SHIBYTE(yJ.a);
            v411 = (int)(SHIBYTE(yJ.a));
            if ((v410.m256i_i32[6] >= v40.length) || (v410.m256i_i32[6] < 0)) {
                // label LABEL_332:
                // goto LABEL_406;
            }
            NativeSupport.setByteArrayRegion(v40, v410.m256i_u32[6], 1, v411);
            while (1) {
                v410.m256i_i64[2] = v410.m256i_i64[1];
                v415 = 1;
                v410.m256i_i32[6] = 1;
                v54 = ((long)(v14 << 8)) >> 56;
                v411 = (int)(((int)(v54 >>> 32)) >>> 32);
                v411 = (byte)v54;
                if (v410.m256i_i64[1] == 0) {
                    break;
                }
                v55 = v410.m256i_i64[1].length;
                if ((v410.m256i_i32[6] >= v55) || (v410.m256i_i32[6] < 0)) {
                    // goto LABEL_332;
                }
                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v411);
                if (0 < 0xFF) {
                    ++v45;
                } else {
                    v496 = *v410.m256i_i8;
                    *v410.m256i_i8 = v496;
                }
                v44 = v415 + 1;
                v410.m256i_i32[4] = v415 + 1;
                v410.m256i_i32[6] = 8;
                v43 = 8 + 8;
                v414 = 0;
                if (v43 == 64) {
                    v410.m256i_i64[2] = new DESKeySpec();
                    if (v410.m256i_i64[2] != 0) {
                        *(v410.m256i_u64[2]) = *(v410.m256i_u64[1]);
                        v410.m256i_i64[1] = v410.m256i_i64[3];
                        v410.m256i_i64[2] = v410.m256i_i64[3];
                        v410.m256i_i64[3] = v410.m256i_i64[2];
                        if (v410.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v410.m256i_u64[3]);
                        if (v410.m256i_i64[0] == 0) {
                            break;
                        }
                        v410.m256i_i64[0] = v410.m256i_i64[0].generateSecret(v410.m256i_u64[1]);
                        v62 = new IvParameterSpec();
                        v410.m256i_i64[1] = v62;
                        if (v62 != 0) {
                            v410.m256i_i64[2] = v62;
                            v410.m256i_i32[6] = 8;
                            v410.m256i_i64[3] = new byte[8];
                            if (v410.m256i_i64[3] != 0) {
                                if (v410.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v410.m256i_u64[3]);
                                if (v408 == 0) {
                                    break;
                                }
                                v408.init(v409);
                                v408 = 2;
                                v69 = env;
                                v70 = NativeSupport.raw(a1, (int)v408, String.class, 0);
                                if (v70 != 0) {
                                    v408 = 0;
                                    if (((int)(NativeSupport.raw(2880, v442))) != 0) {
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
                                        v73 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v442 = v73.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v75 = NewGlobalRef(v442);
                                        v72 = sub_46EF4360ED20(a1, 2880, v75);
                                    }
                                    v408 = sub_46EF4360F510(a1, v72);
                                    v436 = v408;
                                    while (1) {
                                        v431 = v414;
                                        v433 = 0;
                                        v83 = (-1) + 1;
                                        v409 = (-1) + 1;
                                        v84 = (int)(((int)(v409 >>> 32)) >>> 32);
                                        v410.m256i_i32[2] = 24;
                                        v84 = (24 + (-1)) + 1;
                                        v410.m256i_i64[0] = v84;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v72 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v408 = v72.substring(v409);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v409 = -1;
                                        if (((int)(NativeSupport.raw(2884, v441))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v88 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v441 = v88.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v90 = NewGlobalRef(v441);
                                            v87 = sub_46EF4360ED20(a1, 2884, v90);
                                        }
                                        v410.m256i_i64[0] = v87;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v408 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v409 = v408.getBytes(v410);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v410.m256i_i64[0] = v409;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v408 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v409 = v408.doFinal(v410);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (yJ.class == 0) {
                                            break;
                                        }
                                        if (yJ.b == 0) {
                                            break;
                                        }
                                        v409 = yJ.b(v409);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v409 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v409 = v409.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v431) < 0xFF) {
                                            v104 = v431 + 1;
        }
                                        v431 = 0;
                                        v410.m256i_i32[0] = v433;
                                        v410.m256i_i64[0] = v409;
                                        if (v70 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v70[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v408 = 24 + v83;
                                        v409 = __PAIR64__((int)(v408 >>> 32), v436);
                                        if ((24 + v83) >= ((int)v436)) {
                                            yJ.f = v70;
                                            v114 = new ConcurrentHashMap();
                                            if (v114 != 0) {
                                                if (v114 == 0) {
                                                    // goto LABEL_405;
                                                }
                                                super.<init>();
                                                yJ.h = v114;
                                                v408 = 9244;
                                                v410.m256i_i64[0] = v14;
                                                v409 = yJ.a ^ 0x2D7A60AB9D6E6CDD;
                                                if (((int)(NativeSupport.raw(2883, v432))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v119 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v121 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v121[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v121[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v121[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v127 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v433 = v119.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v131 = new Class[2];
                                                    if (Integer.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Integer.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v131[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v131[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v141 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v143 = new Object[3];
                                                    v143[0] = v119;
                                                    v143[1] = aBxes;
                                                    v143[2] = v141;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v432 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v432 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v149 = NewGlobalRef(v432);
                                                    v432 = sub_46EF4360ED20(a1, 2883, v149);
                                                }
                                                v151 = new Object[2];
                                                v155 = Integer.valueOf();
                                                v151[0] = v155;
                                                v159 = Long.valueOf();
                                                v151[1] = v159;
                                                v163 = InternalUtil.invokeSpread();
                                                yJ.e = v163;
                                                v169 = new HashMap();
                                                if (v169 != 0) {
                                                    v410.m256i_i32[0] = 13;
                                                    if (v169 == 0) {
                                                        // goto LABEL_405;
                                                    }
                                                    super.<init>(v410);
                                                    yJ.u = v169;
                                                    if (((int)(NativeSupport.raw(2886, v440))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v175 = NativeSupport.newString(stack);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v440 = v175.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v177 = NewGlobalRef(v440);
                                                        v174 = sub_46EF4360ED20(a1, 2886, v177);
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v408 = Cipher.getInstance(v174);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v409 = (int)(((int)(v408 >>> 32)) >>> 32);
                                                    v409 = 2;
                                                    if (((int)(NativeSupport.raw(2887, v439))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v183 = NativeSupport.newString(&4522052);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v439 = v183.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v185 = NewGlobalRef(v439);
                                                        v182 = sub_46EF4360ED20(a1, 2887, v185);
                                                    }
                                                    v410.m256i_i64[0] = v182;
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v410.m256i_i64[0] = SecretKeyFactory.getInstance(v410);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v410.m256i_i32[2] = 8;
                                                    v189 = new byte[8];
                                                    v410.m256i_i64[1] = v189;
                                                    if (v189 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v410.m256i_i64[2] = v189;
                                                    v410.m256i_i32[6] = 0;
                                                    v411 = __PAIR64__((int)(v434 >>> 32), v418);
                                                    if ((v410.m256i_i32[6] >= v189.length) || (v410.m256i_i32[6] < 0)) {
                                                        // goto LABEL_332;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v189, v410.m256i_u32[6], 1, v411);
                                                    while (1) {
                                                        v410.m256i_i64[2] = v410.m256i_i64[1];
                                                        v416 = 1;
                                                        v410.m256i_i32[6] = 1;
                                                        v201 = ((long)(v14 << 8)) >> 56;
                                                        v411 = (int)(((int)(v201 >>> 32)) >>> 32);
                                                        v411 = (byte)v201;
                                                        if (v410.m256i_i64[1] == 0) {
                                                            // goto LABEL_405;
                                                        }
                                                        v203 = v410.m256i_i64[1].length;
                                                        if ((v410.m256i_i32[6] >= v203) || (v410.m256i_i32[6] < 0)) {
                                                            // goto LABEL_332;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v411);
                                                        if (v431 >= 0xFF) {
                                                            v493 = *v410.m256i_i8;
                                                            *v410.m256i_i8 = v493;
                                                        } else {
                                                            ++v194;
                                                        }
                                                        v193 = v416 + 1;
                                                        v410.m256i_i32[4] = v416 + 1;
                                                        v410.m256i_i32[6] = 8;
                                                        v192 = 8 + 8;
                                                        v418 = 0;
                                                        if (v192 == 64) {
                                                            v410.m256i_i64[2] = new DESKeySpec();
                                                            if (v410.m256i_i64[2] != 0) {
                                                                *(v410.m256i_u64[2]) = *(v410.m256i_u64[1]);
                                                                v410.m256i_i64[1] = v410.m256i_i64[3];
                                                                v410.m256i_i64[2] = v410.m256i_i64[3];
                                                                v410.m256i_i64[3] = v410.m256i_i64[2];
                                                                if (v410.m256i_i64[2] == 0) {
                                                                    // goto LABEL_405;
                                                                }
                                                                super.<init>(v410.m256i_u64[3]);
                                                                if (v410.m256i_i64[0] == 0) {
                                                                    // goto LABEL_405;
                                                                }
                                                                v410.m256i_i64[0] = v410.m256i_i64[0].generateSecret(v410.m256i_u64[1]);
                                                                v214 = new IvParameterSpec();
                                                                v410.m256i_i64[1] = v214;
                                                                if (v214 != 0) {
                                                                    v410.m256i_i64[2] = v214;
                                                                    v410.m256i_i32[6] = 8;
                                                                    v410.m256i_i64[3] = new byte[8];
                                                                    if (v410.m256i_i64[3] != 0) {
                                                                        if (v410.m256i_i64[2] == 0) {
                                                                            // goto LABEL_405;
                                                                        }
                                                                        super.<init>(v410.m256i_u64[3]);
                                                                        if (v408 == 0) {
                                                                            // goto LABEL_405;
                                                                        }
                                                                        v408.init(v409);
                                                                        v408 = 2;
                                                                        v219 = new long[2];
                                                                        if (v219 != 0) {
                                                                            v408 = 0;
                                                                            if (((int)(NativeSupport.raw(2889, v438))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                v222 = NativeSupport.newString(stack);
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.intern == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v438 = v222.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v224 = NewGlobalRef(v438);
                                                                                v221 = sub_46EF4360ED20(a1, 2889, v224);
                                                                            }
                                                                            v408 = sub_46EF4360F510(a1, v221);
                                                                            v436 = v408;
                                                                            v409 = 0;
                                                                            v410.m256i_i32[0] = 8;
                                                                            while (1) {
                                                                                v415 = 0;
                                                                                v434 = 8;
                                                                                if (self.substring == 0) {
                                                                                    break;
                                                                                }
                                                                                if (v221 == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                v408 = v221.substring(v409);
                                                                                if (NativeSupport.hasException()) {
                                                                                    break;
                                                                                }
                                                                                if (((int)(NativeSupport.raw(2891, v437))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v234 = NativeSupport.newString(stack);
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v437 = v234.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v236 = NewGlobalRef(v437);
                                                                                    v233 = sub_46EF4360ED20(a1, 2891, v236);
                                                                                }
                                                                                if (self.getBytes == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v408 == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                v408 = v408.getBytes(v233);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v409 = v415;
                                                                                v410.m256i_i64[0] = v408;
                                                                                v410.m256i_i32[2] = 0;
                                                                                if (v408 == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                if (v410.m256i_i32[2] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[2] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v240 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[0] = *(v240 + v410.m256i_i32[2]);
                                                                                ReleasePrimitiveArrayCritical(v408, v240, 2);
                                                                                v410.m256i_i64[0] = ((long)v410.m256i_u32[0]) << 56;
                                                                                v410.m256i_i64[1] = v408;
                                                                                v410.m256i_i32[4] = 1;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v242 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v242 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v242, 2);
                                                                                v410.m256i_i64[2] = 2;
                                                                                v410.m256i_i64[0] = ((long)v410.m256i_u8[8]) << 48;
                                                                                v410.m256i_i64[1] = v408;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v244 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v244 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v244, 2);
                                                                                v410.m256i_i64[2] = 3;
                                                                                v410.m256i_i64[0] = ((long)v410.m256i_u8[8]) << 40;
                                                                                v410.m256i_i64[1] = v408;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v246 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v246 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v246, 2);
                                                                                v410.m256i_i64[2] = 4;
                                                                                v410.m256i_i64[0] = ((long)v410.m256i_u8[8]) << 32;
                                                                                v410.m256i_i64[1] = v408;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v248 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v248 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v248, 2);
                                                                                v410.m256i_i64[2] = 5;
                                                                                v410.m256i_i64[0] = (int)(v410.m256i_i32[2] << 24);
                                                                                v410.m256i_i64[1] = v408;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v250 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v250 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v250, 2);
                                                                                v410.m256i_i64[2] = 6;
                                                                                v410.m256i_i64[0] = v410.m256i_u8[8] << 16;
                                                                                v410.m256i_i64[1] = v408;
                                                                                if (v410.m256i_i32[4] >= v408.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v252 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v252 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v252, 2);
                                                                                v410.m256i_i64[2] = 7;
                                                                                v410.m256i_i64[0] = (int)(v410.m256i_i16[4] << 8);
                                                                                v410.m256i_i64[1] = v408;
                                                                                if ((v410.m256i_i32[4] >= v408.length) || (v410.m256i_i32[4] < 0)) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v254 = GetPrimitiveArrayCritical(v408, 0);
                                                                                v410.m256i_i32[2] = *(v254 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v408, v254, 2);
                                                                                v410.m256i_i64[0] = v410.m256i_u8[8];
                                                                                v410.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v410.m256i_u64[1]) = *v410.m256i_i8;
                                                                                v410.m256i_i64[0] = v410.m256i_i64[2];
                                                                                v410.m256i_i32[2] = 8;
                                                                                v256 = new byte[8];
                                                                                v410.m256i_i64[1] = v256;
                                                                                if (v256 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v410.m256i_i64[2] = v256;
                                                                                v410.m256i_i32[6] = 0;
                                                                                v411 = (int)(SHIBYTE(v410.m256i_u64[1]));
                                                                                if (v410.m256i_i32[6] >= v256.length) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v256, v410.m256i_u32[6], 1, v411);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 1;
                                                                                v411 = (int)(SBYTE6(v410.m256i_u64[1]));
                                                                                v260 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v260) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v411);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 2;
                                                                                v411 = (int)(SBYTE5(v410.m256i_u64[1]));
                                                                                v262 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v262) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v411);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 3;
                                                                                v264 = (int)(v410.m256i_u64[1] >>> 32);
                                                                                v264 = SBYTE4(v410.m256i_u64[1]);
                                                                                v265 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v265) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v264);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 4;
                                                                                v267 = v410.m256i_u64[1] >> 24;
                                                                                v267 = SBYTE3(v410.m256i_u64[1]);
                                                                                v268 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v268) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v267);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 5;
                                                                                v270 = v410.m256i_u64[1] >> 16;
                                                                                v270 = SBYTE2(v410.m256i_u64[1]);
                                                                                v271 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v271) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v270);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 6;
                                                                                v273 = v410.m256i_u64[1] >> 8;
                                                                                v273 = SBYTE1(v410.m256i_u64[1]);
                                                                                v274 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v274) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v273);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 7;
                                                                                v411 = (int)(((int)(v410.m256i_u64[1] >>> 32)) >>> 32);
                                                                                v411 = (byte)v410.m256i_u64[1];
                                                                                v276 = v410.m256i_i64[1].length;
                                                                                if ((v410.m256i_i32[6] >= v276) || (v410.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v410.m256i_i64[1], v410.m256i_u32[6], 1, v411);
                                                                                v410.m256i_i64[1] = v408;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                if (Cipher.class == 0) {
                                                                                    break;
                                                                                }
                                                                                if (self.doFinal == 0) {
                                                                                    break;
                                                                                }
                                                                                if (v410.m256i_i64[1] == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                v410.m256i_i64[1] = v410.m256i_i64[1].doFinal(v410.m256i_u64[2]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    break;
                                                                                }
                                                                                v410.m256i_i32[4] = 0;
                                                                                if (v410.m256i_i64[1] == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                v280 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[4] >= v280) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v281 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[2] = *(v281 + v410.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v281, 2);
                                                                                v410.m256i_i64[1] = ((long)v410.m256i_u32[2]) << 56;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v410.m256i_i32[6] = 1;
                                                                                v282 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v282) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v283 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v283 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v283, 2);
                                                                                v410.m256i_i64[3] = 2;
                                                                                v410.m256i_i64[1] = ((long)v410.m256i_u8[16]) << 48;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v284 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v284) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v285 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v285 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v285, 2);
                                                                                v410.m256i_i64[3] = 3;
                                                                                v410.m256i_i64[1] = ((long)v410.m256i_u8[16]) << 40;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v286 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v286) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v287 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v287 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v287, 2);
                                                                                v410.m256i_i64[3] = 4;
                                                                                v410.m256i_i64[1] = ((long)v410.m256i_u8[16]) << 32;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v288 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v288) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v289 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v289 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v289, 2);
                                                                                v410.m256i_i64[3] = 5;
                                                                                v410.m256i_i64[1] = (int)(v410.m256i_i32[4] << 24);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v290 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v290) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v291 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v291 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v291, 2);
                                                                                v410.m256i_i64[3] = 6;
                                                                                v410.m256i_i64[1] = v410.m256i_u8[16] << 16;
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v292 = v410.m256i_i64[1].length;
                                                                                if (v410.m256i_i32[6] >= v292) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                if (v410.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v293 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v293 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v293, 2);
                                                                                v410.m256i_i64[3] = 7;
                                                                                v410.m256i_i64[1] = (int)(v410.m256i_i16[8] << 8);
                                                                                v410.m256i_i64[2] = v410.m256i_i64[1];
                                                                                v294 = v410.m256i_i64[1].length;
                                                                                if ((v410.m256i_i32[6] >= v294) || (v410.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                v295 = GetPrimitiveArrayCritical(v410.m256i_i64[1], 0);
                                                                                v410.m256i_i32[4] = *(v295 + v410.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v410.m256i_i64[1], v295, 2);
                                                                                v410.m256i_i64[3] = 255;
                                                                                v410.m256i_i64[1] = v410.m256i_u8[16];
                                                                                *(v410.m256i_u64[1]) = *v410.m256i_i8;
                                                                                v410.m256i_i64[0] = v410.m256i_i64[2];
                                                                                if (v418 < 0xFF) {
                                                                                    v304 = v418 + 1;
        }
                                                                                if (v219 == 0) {
                                                                                    // goto LABEL_405;
                                                                                }
                                                                                if ((((int)v409) >= v219.length) || (((int)v409) < 0)) {
                                                                                    // goto LABEL_332;
                                                                                }
                                                                                SetLongArrayRegion(v219, (int)v409, 1, v410.m256i_i64[0]);
                                                                                v408 = v434;
                                                                                v409 = v436;
                                                                                if (((int)v434) >= ((int)v436)) {
                                                                                    yJ.k = v219;
                                                                                    v323 = new ConcurrentHashMap();
                                                                                    if (v323 != 0) {
                                                                                        if (v323 == 0) {
                                                                                            // goto LABEL_405;
                                                                                        }
                                                                                        super.<init>();
                                                                                        yJ.r = v323;
                                                                                        v329 = new o();
                                                                                        if (v329 != 0) {
                                                                                            v410.m256i_i64[0] = v15;
                                                                                            if (((int)(NativeSupport.raw(2895, v432))) == 0) {
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (lookup == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v415 = Object.lookup();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                new Class[0];
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (MethodType.methodType == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v414 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (yJ.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (MethodHandleNatives.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v343 = new Class[1];
                                                                                                if (Long.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Long.TYPE == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v348 = env;
                                                                                                v349 = NativeSupport.raw(a1, Long.class);
                                                                                                v343[0] = v349;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v403 = (int)(((int)(v343 >>> 32)) >>> 32);
                                                                                                v351 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v403 = 6;
                                                                                                v418 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v353 = new Class[0];
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v416 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356 = new Class[6];
                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356[0] = MethodHandles.Lookup.class;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356[1] = String.class;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356[2] = MethodType.class;
                                                                                                v356[3] = MethodType.class;
                                                                                                if (MethodHandle.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356[4] = MethodHandle.class;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v356[5] = MethodType.class;
                                                                                                v364 = MethodType.methodType();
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
                                                                                                v415 = v415.findStatic();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (Class.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v369 = new Class[1];
                                                                                                v369[0] = Long.TYPE;
                                                                                                if (MethodType.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v372 = MethodType.methodType();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Object.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v377 = new Object[6];
                                                                                                v377[0] = v415;
                                                                                                v377[1] = "get";
                                                                                                v377[2] = v372;
                                                                                                v377[3] = v414;
                                                                                                v377[4] = v418;
                                                                                                v377[5] = v416;
                                                                                                if (InternalUtil.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v432 = InternalUtil.invokeMethodHandle();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v432 = InternalUtil.spreadOf();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v383 = NewGlobalRef(v432);
                                                                                                v432 = sub_46EF4360ED20(a1, 2895, v383);
                                                                                            }
                                                                                            v385 = new Object[1];
                                                                                            v389 = Long.valueOf();
                                                                                            v385[0] = v389;
                                                                                            v393 = InternalUtil.invokeSpread();
                                                                                            v410.m256i_i64[0] = v393;
                                                                                            if (v329 == 0) {
                                                                                                // goto LABEL_405;
                                                                                            }
                                                                                            super.<init>(v410);
                                                                                            yJ.m = v329;
                                                                                        }
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (0 == 255) {
                                                                                } else {
                                                                                    v313 = 0 + 1;
                                                                                }
                                                                                v409 = Long.TYPE;
                                                                                v314 = Long.TYPE + 8;
                                                                                v410.m256i_i32[0] = Long.TYPE + 8;
                                                                                v230 = v415 + 1;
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
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                        v409 = 24 + v83;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v415 == 0) {
                                            // goto LABEL_405;
                                        }
                                        v408 = v415.charAt(v409);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v418) == 255) {
                                        } else {
                                            v78 = v418 + 1;
                                        }
                                        v81 = v408 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_405:
            // label LABEL_406:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
